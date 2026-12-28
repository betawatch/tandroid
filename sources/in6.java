// default package

import android.app.Activity;
import android.os.Bundle;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class in6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ in6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        boolean z;
        gj7 gj7Var = (gj7) this.b;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = (ArrayList) this.c;
        xo6 xo6Var = gj7Var.b5;
        if (tLObject instanceof Vector) {
            ArrayList<T> arrayList2 = ((Vector) tLObject).objects;
            z = false;
            for (int i = 0; i < Math.min(arrayList.size(), arrayList2.size()); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (arrayList2.get(i) instanceof slc) {
                    slc slcVar = (slc) arrayList2.get(i);
                    if (!n6f.d((slc) xo6Var.f(longValue), slcVar)) {
                        if (slcVar == null || (slcVar instanceof tlc)) {
                            xo6Var.l(longValue);
                        } else {
                            xo6Var.k(longValue, slcVar);
                        }
                        z = true;
                    }
                    rzc c2 = gj7Var.c2(longValue);
                    if (c2 == null) {
                        xl7 messagesStorage = gj7Var.getMessagesStorage();
                        messagesStorage.a.b(new ti6((Object) messagesStorage, longValue, (Object) slcVar, (byte) 12));
                    } else if (n6f.a(c2, slcVar)) {
                        gj7Var.getMessagesStorage().q2(c2, true);
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            gj7Var.getNotificationCenter().k(yv7.o3, new Object[0]);
        }
    }

    private final void b() {
        ze[] zeVarArr = (ze[]) this.b;
        boolean[] zArr = (boolean[]) this.c;
        e eVar = (e) this.d;
        ze zeVar = zeVarArr[0];
        if (zeVar == null) {
            return;
        }
        zeVar.setOnCancelListener(new lp1(zArr, (byte) 4));
        eVar.showDialog(zeVarArr[0]);
    }

    private final void c() {
        ((gj7) this.b).getNotificationCenter().k(yv7.O2, (zie) this.c, (yie) this.d);
    }

    private final void d() {
        boolean z;
        gj7 gj7Var = (gj7) this.b;
        LongSparseIntArray longSparseIntArray = (LongSparseIntArray) this.c;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.d;
        xo6 xo6Var = gj7Var.W;
        ArrayList arrayList = gj7Var.y;
        if (longSparseIntArray != null) {
            z = false;
            for (int i = 0; i < longSparseIntArray.size(); i++) {
                long keyAt = longSparseIntArray.keyAt(i);
                yxb yxbVar = (yxb) xo6Var.f(keyAt);
                if (yxbVar == null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        if (((yxb) arrayList.get(i2)).id == keyAt) {
                            xo6Var.k(keyAt, (yxb) arrayList.get(i2));
                            yxbVar = (yxb) arrayList.get(i2);
                            break;
                        }
                        i2++;
                    }
                }
                if (yxbVar == null) {
                    boolean z2 = y21.a;
                    gj7Var.g0.put(keyAt, longSparseIntArray.valueAt(i));
                } else {
                    int i3 = yxbVar.unread_count;
                    int valueAt = longSparseIntArray.valueAt(i);
                    yxbVar.unread_count = valueAt;
                    boolean z3 = y21.a;
                    if (i3 != 0) {
                        if (valueAt == 0) {
                            gj7Var.t2(keyAt, 0L, null);
                            if (!z) {
                                z = gj7Var.m0();
                            }
                        }
                    } else if (!yxbVar.unread_mark && valueAt != 0) {
                        gj7Var.t2(keyAt, 0L, null);
                        if (!z) {
                            z = gj7Var.m0();
                        }
                    }
                }
            }
        } else {
            z = false;
        }
        if (longSparseIntArray2 != null) {
            for (int i4 = 0; i4 < longSparseIntArray2.size(); i4++) {
                yxb yxbVar2 = (yxb) xo6Var.f(longSparseIntArray2.keyAt(i4));
                if (yxbVar2 != null) {
                    yxbVar2.unread_mentions_count = longSparseIntArray2.valueAt(i4);
                    if (gj7Var.s0.contains(Long.valueOf(yxbVar2.id))) {
                        gj7Var.getNotificationCenter().k(yv7.g1, Long.valueOf(yxbVar2.id), 0L, Integer.valueOf(yxbVar2.unread_mentions_count));
                    }
                    if (!z) {
                        int i5 = 0;
                        while (true) {
                            ni7[] ni7VarArr = gj7Var.Q;
                            if (i5 >= ni7VarArr.length) {
                                break;
                            }
                            ni7 ni7Var = ni7VarArr[i5];
                            if (ni7Var != null && (ni7Var.g & 32) != 0) {
                                z = true;
                                break;
                            }
                            i5++;
                        }
                        if (!z) {
                            z = gj7Var.m0();
                        }
                    }
                }
            }
        }
        if (z) {
            gj7Var.o5(null);
            gj7Var.getNotificationCenter().k(yv7.r, new Object[0]);
        }
        gj7Var.getNotificationCenter().k(2, 256);
        if (longSparseIntArray != null) {
            gj7Var.getNotificationsController().J(longSparseIntArray);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:374:0x086e, code lost:
    
        if (r8 != 3) goto L298;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x087e, code lost:
    
        if (r8 == 16) goto L305;
     */
    /* JADX WARN: Code restructure failed: missing block: B:439:0x0983, code lost:
    
        if (r2 != 3) goto L349;
     */
    /* JADX WARN: Code restructure failed: missing block: B:446:0x0993, code lost:
    
        if (r2 == 16) goto L356;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0887  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x08b8  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0893  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x099c  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x09cd  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x09a8  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        byte b2;
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        byte b3;
        byte b4;
        boolean z2;
        int i7;
        int i8;
        int i9;
        boolean z3;
        int i10;
        boolean z4;
        ArrayList arrayList;
        String str;
        byte b5 = this.a;
        byte b6 = 5;
        b03 b03Var = null;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        byte b7 = 0;
        boolean z5 = true;
        switch (b5) {
            case 0:
                un6 un6Var = (un6) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj;
                byte b8 = un6Var.l0;
                po6 po6Var = un6Var.y0;
                un6Var.z(false);
                un6Var.j0 = false;
                if (tL_error == null) {
                    qzc qzcVar = (qzc) tLObject;
                    un6Var.u();
                    un6Var.t();
                    i2 = ((e) po6Var).currentAccount;
                    b6f.h(i2).v(qzcVar);
                    i3 = ((e) po6Var).currentAccount;
                    b6f.h(i3).u(true);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(qzcVar);
                    i4 = ((e) po6Var).currentAccount;
                    xl7.b0(i4).r1(arrayList2, null, true, true);
                    i5 = ((e) po6Var).currentAccount;
                    gj7.w1(i5).p4(qzcVar, false, false);
                    i6 = ((e) po6Var).currentAccount;
                    yv7.f(i6).k(49, new Object[0]);
                    po6Var.getMessagesController().C4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b8 == 3) {
                        nm.U();
                    }
                    un6Var.o(new fn6(un6Var, b6));
                    break;
                } else {
                    un6Var.k0 = tL_error.text;
                    un6Var.j0 = false;
                    po6Var.b2(false, true);
                    if (b8 != 3 || ((i = un6Var.m0) != 4 && i != 2 && i != 17 && i != 16)) {
                        if (b8 == 2) {
                            int i11 = un6Var.m0;
                            b = 4;
                            if (i11 != 4) {
                                break;
                            }
                        } else {
                            b = 4;
                        }
                        if (b8 == b) {
                            int i12 = un6Var.m0;
                            if (i12 != 2) {
                                if (i12 != 17) {
                                    break;
                                }
                            }
                        }
                        if (b8 != 15) {
                            yv7.e().a(un6Var, yv7.p4);
                            b2 = 3;
                            z = true;
                        } else if (b8 == 2) {
                            z = true;
                            nm.D3(true);
                            yv7.e().a(un6Var, yv7.p4);
                            b2 = 3;
                        } else {
                            b2 = 3;
                            z = true;
                            if (b8 == 3) {
                                nm.C3(true);
                                yv7.e().a(un6Var, yv7.q4);
                            }
                        }
                        un6Var.i0 = z;
                        if (b8 == b2) {
                            if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                                po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131748821, "InvalidPhoneNumber"));
                            } else if (tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                                un6Var.y();
                                break;
                            } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                un6Var.c(true);
                                po6Var.a2(0, true, null, true);
                                po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131751944, "CodeExpired"));
                            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131750605, "FloodWait"));
                            } else {
                                po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error.text);
                            }
                            int i13 = 0;
                            while (true) {
                                ul2 ul2Var = un6Var.f;
                                hm2[] hm2VarArr = ul2Var.f;
                                if (i13 >= hm2VarArr.length) {
                                    ul2Var.e = false;
                                    hm2VarArr[0].requestFocus();
                                    break;
                                } else {
                                    hm2VarArr[i13].setText("");
                                    i13++;
                                }
                            }
                        }
                    }
                    un6Var.s();
                    if (b8 != 15) {
                    }
                    un6Var.i0 = z;
                    if (b8 == b2) {
                    }
                }
                break;
            case 1:
                un6 un6Var2 = (un6) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                xjd xjdVar = (xjd) obj;
                byte b9 = un6Var2.l0;
                po6 po6Var2 = un6Var2.y0;
                un6Var2.z(false);
                un6Var2.j0 = false;
                if (tL_error2 == null) {
                    Activity parentActivity = po6Var2.getParentActivity();
                    if (parentActivity != null) {
                        un6Var2.o(new vm6((Object) un6Var2, (Object) parentActivity, (byte) 4));
                        break;
                    }
                } else {
                    un6Var2.k0 = tL_error2.text;
                    if (b9 != 3 || ((i8 = un6Var2.m0) != 4 && i8 != 2 && i8 != 17 && i8 != 16)) {
                        if (b9 == 2) {
                            int i14 = un6Var2.m0;
                            b3 = 4;
                            if (i14 != 4) {
                                break;
                            }
                        } else {
                            b3 = 4;
                        }
                        if (b9 == b3) {
                            int i15 = un6Var2.m0;
                            if (i15 != 2) {
                                if (i15 != 17) {
                                    break;
                                }
                            }
                        }
                        if (b9 != 15) {
                            yv7.e().a(un6Var2, yv7.p4);
                            b4 = 3;
                            z2 = true;
                        } else if (b9 == 2) {
                            z2 = true;
                            nm.D3(true);
                            yv7.e().a(un6Var2, yv7.p4);
                            b4 = 3;
                        } else {
                            b4 = 3;
                            z2 = true;
                            if (b9 == 3) {
                                nm.C3(true);
                                yv7.e().a(un6Var2, yv7.q4);
                            }
                        }
                        un6Var2.i0 = z2;
                        if (b9 != b4) {
                            i7 = ((e) po6Var2).currentAccount;
                            qk.c0(i7, tL_error2, po6Var2, xjdVar, new Object[0]);
                        }
                        if (!tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                            un6Var2.y();
                            break;
                        } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                            un6Var2.c(true);
                            po6Var2.a2(0, true, null, true);
                            break;
                        }
                    }
                    un6Var2.s();
                    if (b9 != 15) {
                    }
                    un6Var2.i0 = z2;
                    if (b9 != b4) {
                    }
                    if (!tL_error2.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    un6Var2.y();
                }
                break;
            case 2:
                un6 un6Var3 = (un6) obj3;
                Bundle bundle = (Bundle) obj2;
                un6Var3.u0 = bundle;
                e6d e6dVar = (e6d) ((TLObject) obj);
                un6Var3.v0 = e6dVar;
                s5d s5dVar = e6dVar.type;
                if (s5dVar instanceof c6d) {
                    un6Var3.m0 = 17;
                } else if (s5dVar instanceof d6d) {
                    un6Var3.m0 = 16;
                }
                un6Var3.y0.F1(bundle, e6dVar, true);
                break;
            case 3:
                un6 un6Var4 = (un6) obj3;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                yjd yjdVar = (yjd) obj;
                un6Var4.z(false);
                un6Var4.j0 = false;
                po6 po6Var3 = un6Var4.y0;
                if (tL_error3 == null) {
                    un6Var4.o(new fl6(po6Var3, (byte) 3));
                    break;
                } else if (po6Var3.getParentActivity() != null) {
                    un6Var4.k0 = tL_error3.text;
                    if (un6Var4.l0 == 2) {
                        nm.D3(true);
                        yv7.e().a(un6Var4, yv7.p4);
                    }
                    un6Var4.i0 = true;
                    if (!tL_error3.text.contains("PHONE_CODE_EMPTY") && !tL_error3.text.contains("PHONE_CODE_INVALID")) {
                        if (!tL_error3.text.contains("PHONE_CODE_EXPIRED") && !"SIM_BIND_STATUS_INVALID".equals(tL_error3.text)) {
                            if ("SIM_BIND_STRONG_PRIMARY_EXISTS".equals(tL_error3.text)) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(po6Var3.getParentActivity());
                                String M0 = ki6.M0(2131744862, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = M0;
                                zeVar.X = ki6.M0(2131744858, null);
                                alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                                po6Var3.showDialog(zeVar, new qn6(un6Var4, (byte) 1));
                                break;
                            } else {
                                i9 = ((e) po6Var3).currentAccount;
                                qk.c0(i9, tL_error3, po6Var3, yjdVar, new Object[0]);
                                break;
                            }
                        } else {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(po6Var3.getParentActivity());
                            String M02 = ki6.M0(2131744874, null);
                            ze zeVar2 = alertDialog$Builder2.a;
                            zeVar2.V = M02;
                            zeVar2.X = ki6.M0(2131744875, null);
                            alertDialog$Builder2.j(ki6.M0(2131747396, null), null);
                            po6Var3.showDialog(zeVar2, new qn6(un6Var4, b7));
                            break;
                        }
                    } else {
                        un6Var4.y();
                        break;
                    }
                }
                break;
            case 4:
                zn6 zn6Var = (zn6) obj3;
                TLObject tLObject2 = (TLObject) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                v61 v61Var = zn6Var.b;
                po6 po6Var4 = zn6Var.w;
                zn6Var.s = -1;
                if (tLObject2 instanceof r5d) {
                    zn6Var.f = false;
                    v61Var.setLoading(false);
                    jr5 parentLayout = po6Var4.getParentLayout();
                    if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        e eVar = fragmentStack.isEmpty() ? null : (e) mq1.n(1, fragmentStack);
                        ArrayList arrayList3 = new ArrayList(fragmentStack);
                        int size = arrayList3.size();
                        int i16 = 0;
                        while (i16 < size) {
                            Object obj4 = arrayList3.get(i16);
                            i16++;
                            e eVar2 = (e) obj4;
                            if ((eVar2 instanceof m) && eVar2 != eVar) {
                                eVar2.removeSelfFromStack();
                            }
                        }
                        if (eVar instanceof m) {
                            z3 = true;
                            ((ActionBarLayout) parentLayout).k(true, false);
                            po6Var4.F1(zn6Var.d, (r5d) tLObject2, z3);
                            break;
                        }
                    }
                    z3 = true;
                    po6Var4.F1(zn6Var.d, (r5d) tLObject2, z3);
                } else if (tL_error4 != null) {
                    String str2 = tL_error4.text;
                    if (str2 == null || !str2.startsWith("FLOOD_WAIT_")) {
                        String str3 = tL_error4.text;
                        if (str3 == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(str3)) {
                            zn6Var.e = tL_error4.text;
                            zn6Var.f = false;
                            v61Var.setLoading(false);
                            new u41(po6Var4.d0, null).H(R.raw.error, ki6.a0(null, null, 2131743327, tL_error4.text));
                            break;
                        } else {
                            po6Var4.a2(0, true, null, true);
                            po6Var4.P1(ki6.M0(2131745632, null), ki6.M0(2131751944, null));
                            break;
                        }
                    } else {
                        nm.i3(new vn6(zn6Var, b7), Integer.parseInt(tL_error4.text.substring(11)) * 1000);
                        break;
                    }
                }
                break;
            case 5:
                n8c n8cVar = (n8c) obj2;
                yxc yxcVar = (yxc) obj;
                po6 po6Var5 = ((zn6) obj3).w;
                po6Var5.e = true;
                po6 po6Var6 = (po6) LaunchActivity.N();
                if (po6Var6 == null) {
                    i10 = ((e) po6Var5).currentAccount;
                    po6Var6 = new po6(i10);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(po6Var6);
                    }
                }
                po6Var6.W1(n8cVar.phone_number, yxcVar.sent_code);
                break;
            case 6:
                oo6 oo6Var = (oo6) obj3;
                TLObject tLObject3 = (TLObject) obj;
                HashMap hashMap = (HashMap) obj2;
                mo6 mo6Var = oo6Var.a;
                if (tLObject3 != null) {
                    ogc ogcVar = (ogc) tLObject3;
                    if (mo6Var.length() == 0) {
                        String upperCase = ogcVar.country.toUpperCase();
                        ArrayList arrayList4 = oo6Var.K;
                        if (((String) hashMap.get(upperCase)) != null && arrayList4 != null) {
                            int i17 = 0;
                            while (true) {
                                if (i17 < arrayList4.size()) {
                                    if (arrayList4.get(i17) == null || !((b03) arrayList4.get(i17)).a.equals(upperCase)) {
                                        i17++;
                                    } else {
                                        b03Var = (b03) arrayList4.get(i17);
                                    }
                                }
                            }
                            if (b03Var != null) {
                                mo6Var.setText(b03Var.c);
                                oo6Var.I = (byte) 0;
                                break;
                            }
                        }
                    }
                }
                break;
            case 7:
                xq6 xq6Var = (xq6) obj3;
                xzb xzbVar = (xzb) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    xq6Var.getClass();
                    break;
                } else {
                    xq6 xq6Var2 = (xq6) xq6Var.w0.a;
                    while (true) {
                        ArrayList arrayList5 = xq6Var2.n0;
                        if (b7 >= arrayList5.size()) {
                            break;
                        } else if (((xzb) arrayList5.get(b7)).link.equals(xzbVar.link)) {
                            rq6 t0 = xq6Var2.t0();
                            arrayList5.remove(b7);
                            xq6Var2.v0(t0);
                            break;
                        } else {
                            b7++;
                        }
                    }
                }
            case 8:
                sy6 sy6Var = (sy6) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                sy6Var.U.put(str4, tL_messages_stickerSet);
                sy6Var.V.k(tL_messages_stickerSet.set.id, str4);
                sy6Var.getNotificationCenter().k(64, str4);
                break;
            case 9:
                ((sy6) obj3).s2((TLRPC.Message) obj2, (String) obj);
                break;
            case 10:
                sy6 sy6Var2 = (sy6) obj3;
                ArrayList arrayList6 = (ArrayList) obj2;
                bx6 bx6Var = (bx6) obj;
                for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                    xa7 xa7Var = (xa7) arrayList6.get(i18);
                    TLRPC.TL_message f0 = sy6Var2.getMessagesStorage().f0(xa7Var.j1(), xa7.E0(xa7Var.k));
                    TLRPC.Message message = xa7Var.k;
                    message.translatedToLanguage = f0.translatedToLanguage;
                    message.translatedText = f0.translatedText;
                    xa7Var.v6(false);
                }
                bx6Var.run();
                break;
            case 11:
                sy6 sy6Var3 = (sy6) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                wl7 wl7Var = (wl7) obj;
                HashMap hashMap2 = sy6Var3.D1;
                xo6 xo6Var = sy6Var3.E1;
                xo6 xo6Var2 = sy6Var3.C1;
                if (arrayList7 != null) {
                    int i19 = 0;
                    while (i19 < arrayList7.size()) {
                        int intValue = ((Integer) arrayList7.get(i19)).intValue();
                        long j = intValue;
                        wl7 wl7Var2 = (wl7) xo6Var.f(j);
                        if (wl7Var2 != null) {
                            hashMap2.remove(wl7Var2);
                            boolean z6 = z5;
                            ArrayList arrayList8 = (ArrayList) xo6Var2.f(wl7Var2.a);
                            if (arrayList8 != null) {
                                int i20 = 0;
                                z4 = z6;
                                while (i20 < arrayList8.size()) {
                                    TLRPC.Message message2 = (TLRPC.Message) arrayList8.get(i20);
                                    if (message2 == null || message2.id == intValue) {
                                        arrayList8.remove(i20);
                                        i20--;
                                    }
                                    i20++;
                                }
                                if (arrayList8.isEmpty()) {
                                    xo6Var2.l(wl7Var2.a);
                                }
                            } else {
                                z4 = z6;
                            }
                            xo6Var.l(j);
                            yv7 notificationCenter = sy6Var3.getNotificationCenter();
                            Object[] objArr = new Object[2];
                            objArr[0] = null;
                            objArr[z4 ? 1 : 0] = wl7Var2;
                            notificationCenter.k(72, objArr);
                        } else {
                            z4 = z5;
                        }
                        i19++;
                        z5 = z4;
                    }
                    break;
                } else if (wl7Var != null) {
                    hashMap2.remove(wl7Var);
                    xo6Var2.l(wl7Var.a);
                    sy6Var3.getNotificationCenter().k(72, null, wl7Var);
                    break;
                }
                break;
            case 12:
                sy6 sy6Var4 = (sy6) obj3;
                TLObject tLObject4 = (TLObject) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (tLObject4 != null) {
                    boolean z7 = tLObject4 instanceof f4d;
                    uu9 uu9Var = sy6Var4.D0;
                    if (z7) {
                        uu9Var.a(((f4d) tLObject4).document);
                        break;
                    } else {
                        uu9Var.a(document);
                        break;
                    }
                }
                break;
            case 13:
                byte b10 = 4;
                sy6 sy6Var5 = (sy6) obj3;
                hzb hzbVar = (hzb) obj2;
                String str5 = (String) obj;
                try {
                    if (!hzbVar.keywords.isEmpty()) {
                        SQLitePreparedStatement executeFast = sy6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_v2 VALUES(?, ?, ?)");
                        SQLitePreparedStatement executeFast2 = sy6Var5.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_v2 WHERE lang = ? AND keyword = ? AND emoji = ?");
                        sy6Var5.getMessagesStorage().b.beginTransaction();
                        int size2 = hzbVar.keywords.size();
                        for (int i21 = 0; i21 < size2; i21++) {
                            ezb ezbVar = hzbVar.keywords.get(i21);
                            if (ezbVar instanceof fzb) {
                                fzb fzbVar = (fzb) ezbVar;
                                String lowerCase = fzbVar.keyword.toLowerCase();
                                int size3 = fzbVar.emoticons.size();
                                for (int i22 = 0; i22 < size3; i22++) {
                                    executeFast.requery();
                                    executeFast.bindString(1, hzbVar.lang_code);
                                    executeFast.bindString(2, lowerCase);
                                    executeFast.bindString(3, fzbVar.emoticons.get(i22));
                                    executeFast.step();
                                }
                            } else if (ezbVar instanceof gzb) {
                                gzb gzbVar = (gzb) ezbVar;
                                String lowerCase2 = gzbVar.keyword.toLowerCase();
                                int size4 = gzbVar.emoticons.size();
                                for (int i23 = 0; i23 < size4; i23++) {
                                    executeFast2.requery();
                                    executeFast2.bindString(1, hzbVar.lang_code);
                                    executeFast2.bindString(2, lowerCase2);
                                    executeFast2.bindString(3, gzbVar.emoticons.get(i23));
                                    executeFast2.step();
                                }
                            }
                        }
                        sy6Var5.getMessagesStorage().b.commitTransaction();
                        executeFast.dispose();
                        executeFast2.dispose();
                    }
                    SQLitePreparedStatement executeFast3 = sy6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_info_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.bindString(1, str5);
                    executeFast3.bindString(2, hzbVar.lang_code);
                    executeFast3.bindInteger(3, hzbVar.version);
                    executeFast3.bindLong(4, System.currentTimeMillis());
                    executeFast3.step();
                    executeFast3.dispose();
                    nm.h3(new jw6(sy6Var5, str5, b10));
                    break;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 14:
                a67 a67Var = (a67) obj;
                ic3 ic3Var = ((i07) obj3).c;
                oh9 g = ((bv5) obj2).g();
                qq qqVar = ic3Var.d;
                ea4 ea4Var = ic3Var.h;
                ea4Var.getClass();
                qqVar.b = dv5.q(g);
                if (!g.isEmpty()) {
                    qqVar.e = (a67) g.get(0);
                    a67Var.getClass();
                    qqVar.f = a67Var;
                }
                if (((a67) qqVar.d) == null) {
                    qqVar.d = qq.g(ea4Var, (dv5) qqVar.b, (a67) qqVar.e, (zme) qqVar.a);
                }
                qqVar.u(ea4Var.y0());
                break;
            case 15:
                d47 d47Var = (d47) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                r94 r94Var = d47Var.u;
                if (r94Var != null) {
                    d47Var.t.p0(r94Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    d47Var.h.n0();
                    d47Var.g.T();
                }
                countDownLatch.countDown();
                break;
            case 16:
                a47 a47Var = (a47) obj3;
                c37 c37Var = (c37) obj2;
                KeyEvent keyEvent = (KeyEvent) obj;
                d47 d47Var2 = a47Var.b;
                if (d47Var2.h(c37Var)) {
                    d47Var2.a(keyEvent, false, false);
                } else {
                    v47 v47Var = d47Var2.h;
                    w47 w47Var = c37Var.a;
                    w47Var.getClass();
                    v47Var.getClass();
                    v47Var.g0(1, new h47(v47Var, (byte) 9), w47Var, true);
                }
                a47Var.a = null;
                break;
            case 17:
                d47 d47Var3 = (d47) obj3;
                d37 d37Var = (d37) obj;
                if (!d47Var3.i()) {
                    d47Var3.t();
                    dsh.b(d47Var3.t, d37Var);
                    break;
                }
                break;
            case 18:
                Pair pair = (Pair) obj2;
                ((k67) obj3).b.i.x(((Integer) pair.first).intValue(), (a67) pair.second, (gn7) obj);
                break;
            case 19:
                Pair pair2 = (Pair) obj2;
                ((k67) obj3).b.i.a(((Integer) pair2.first).intValue(), (a67) pair2.second, (Exception) obj);
                break;
            case 20:
                x77 x77Var = (x77) obj3;
                String str6 = (String) obj2;
                TLObject tLObject5 = (TLObject) obj;
                x77Var.I0 = 0;
                if (str6.equals(x77Var.H0) && (tLObject5 instanceof eed)) {
                    eed eedVar = (eed) tLObject5;
                    ArrayList arrayList9 = x77Var.E0;
                    int size5 = arrayList9 != null ? arrayList9.size() : 0;
                    x77Var.F("sticker_search_".concat(str6), eedVar.stickers);
                    ArrayList arrayList10 = x77Var.E0;
                    int size6 = arrayList10 != null ? arrayList10.size() : 0;
                    if (!x77Var.s0 && (arrayList = x77Var.E0) != null && !arrayList.isEmpty()) {
                        x77Var.H();
                        x77Var.Z.O(x77Var.K() > 0);
                        x77Var.s0 = true;
                    }
                    if (size5 != size6) {
                        x77Var.f();
                        break;
                    }
                }
                break;
            case 21:
                x77 x77Var2 = (x77) obj3;
                x77Var2.t0 = null;
                x77Var2.W((xo6) obj, (ArrayList) obj2, true);
                break;
            case 22:
                byte b11 = 3;
                yb7 yb7Var = (yb7) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                TLObject tLObject6 = (TLObject) obj;
                wie wieVar = yb7Var.c;
                TextView textView = yb7Var.f;
                TextView textView2 = yb7Var.e;
                if (tL_error5 != null) {
                    if ("USER_PRIVACY_RESTRICTED".equals(tL_error5.text)) {
                        textView2.setText(ki6.M0(2131746757, null));
                        textView.setVisibility(8);
                    } else if ("YOUR_PRIVACY_RESTRICTED".equals(tL_error5.text)) {
                        yb7Var.I = true;
                        textView2.setText(ki6.M0(2131746761, null));
                        textView.setText(ki6.M0(2131746759, null));
                    } else {
                        textView2.setText(ki6.N0("UnknownError"));
                        textView.setVisibility(8);
                        new u41(h31.a(yb7Var.getContext()), wieVar).g0(tL_error5, false);
                    }
                } else if (tLObject6 instanceof ehc) {
                    long j2 = ((ehc) tLObject6).date * 1000;
                    try {
                        Calendar calendar = Calendar.getInstance();
                        int i24 = calendar.get(6);
                        int i25 = calendar.get(1);
                        calendar.setTimeInMillis(j2);
                        int i26 = calendar.get(6);
                        int i27 = calendar.get(1);
                        str = (i26 == i24 && i25 == i27) ? ki6.a0(null, null, 2131746758, ki6.D0().o0().format(new Date(j2))) : (i26 + 1 == i24 && i25 == i27) ? ki6.a0(null, null, 2131746756, ki6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? ki6.a0(null, null, 2131746760, ki6.D0().p0().format(new Date(j2)), ki6.D0().o0().format(new Date(j2))) : ki6.a0(null, null, 2131746760, ki6.D0().B0().format(new Date(j2)), ki6.D0().o0().format(new Date(j2)));
                    } catch (Exception e2) {
                        tg4.g(e2, true);
                        str = "LOC_ERR";
                    }
                    textView2.setText(str);
                    textView.setVisibility(8);
                }
                ViewPropertyAnimator alpha = yb7Var.d.animate().alpha(1.0f);
                h63 h63Var = h63.h;
                vs8.u(alpha, h63Var, 320L);
                yb7Var.h.animate().alpha(0.0f).setInterpolator(h63Var).setDuration(320L).start();
                if (yb7Var.I) {
                    int i28 = aje.c6;
                    wu9 W = aje.W(aje.u0(i28, wieVar), 6, 0);
                    yje M = cke.M(i28);
                    yb7Var.setBackground(W);
                    cke.j(yb7Var, W, null, M, wieVar);
                    yb7Var.setOnClickListener(new hq6(yb7Var, b11));
                    break;
                } else {
                    yb7Var.setBackground(null);
                    yb7Var.setOnClickListener(null);
                    break;
                }
            case 23:
                gj7 gj7Var = (gj7) obj3;
                long[] jArr = (long[]) obj2;
                uvc uvcVar = (uvc) obj;
                int i29 = (int) jArr[1];
                gj7Var.getSendMessagesHelper().c0(i29);
                gj7Var.getSendMessagesHelper().h0(i29, false);
                yv7 notificationCenter2 = gj7Var.getNotificationCenter();
                Integer valueOf = Integer.valueOf(i29);
                Integer valueOf2 = Integer.valueOf(uvcVar.id);
                Long valueOf3 = Long.valueOf(jArr[0]);
                Boolean bool = Boolean.FALSE;
                notificationCenter2.k(21, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
                gj7Var.getNotificationCenter().k(22, Integer.valueOf(i29), Integer.valueOf(uvcVar.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
                break;
            case 24:
                a();
                break;
            case 25:
                b();
                break;
            case 26:
                c();
                break;
            case 27:
                d();
                break;
            case 28:
                ((gj7) obj3).getConnectionsManager().sendRequest((jqd) obj2, (dg7) obj);
                break;
            default:
                ((gj7) obj3).getConnectionsManager().sendRequest((uwd) obj2, (yk3) obj);
                break;
        }
    }

    public /* synthetic */ in6(Object obj, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
    }
}
