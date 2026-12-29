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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class un6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ un6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        mk7 mk7Var = (mk7) this.b;
        long[] jArr = (long[]) this.c;
        nyc nycVar = (nyc) this.d;
        int i = (int) jArr[1];
        mk7Var.getSendMessagesHelper().c0(i);
        mk7Var.getSendMessagesHelper().h0(i, false);
        ex7 notificationCenter = mk7Var.getNotificationCenter();
        Integer valueOf = Integer.valueOf(i);
        Integer valueOf2 = Integer.valueOf(nycVar.id);
        Long valueOf3 = Long.valueOf(jArr[0]);
        Boolean bool = Boolean.FALSE;
        notificationCenter.k(ex7.J, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
        mk7Var.getNotificationCenter().k(ex7.K, Integer.valueOf(i), Integer.valueOf(nycVar.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
    }

    private final void b() {
        boolean z;
        mk7 mk7Var = (mk7) this.b;
        TLObject tLObject = (TLObject) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        sp6 sp6Var = mk7Var.b5;
        if (tLObject instanceof Vector) {
            ArrayList<T> arrayList2 = ((Vector) tLObject).objects;
            z = false;
            for (int i = 0; i < Math.min(arrayList.size(), arrayList2.size()); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (arrayList2.get(i) instanceof koc) {
                    koc kocVar = (koc) arrayList2.get(i);
                    if (!faf.d((koc) sp6Var.f(longValue), kocVar)) {
                        if (kocVar == null || (kocVar instanceof loc)) {
                            sp6Var.l(longValue);
                        } else {
                            sp6Var.k(longValue, kocVar);
                        }
                        z = true;
                    }
                    l2d c2 = mk7Var.c2(longValue);
                    if (c2 == null) {
                        cn7 messagesStorage = mk7Var.getMessagesStorage();
                        messagesStorage.a.b(new oj6((Object) messagesStorage, longValue, (Object) kocVar, (byte) 12));
                    } else if (faf.a(c2, kocVar)) {
                        mk7Var.getMessagesStorage().r2(c2, true);
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            mk7Var.getNotificationCenter().k(ex7.o3, new Object[0]);
        }
    }

    private final void c() {
        boolean z;
        mk7 mk7Var = (mk7) this.b;
        LongSparseIntArray longSparseIntArray = (LongSparseIntArray) this.c;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.d;
        sp6 sp6Var = mk7Var.W;
        ArrayList arrayList = mk7Var.y;
        if (longSparseIntArray != null) {
            z = false;
            for (int i = 0; i < longSparseIntArray.size(); i++) {
                long keyAt = longSparseIntArray.keyAt(i);
                g0c g0cVar = (g0c) sp6Var.f(keyAt);
                if (g0cVar == null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        if (((g0c) arrayList.get(i2)).id == keyAt) {
                            sp6Var.k(keyAt, (g0c) arrayList.get(i2));
                            g0cVar = (g0c) arrayList.get(i2);
                            break;
                        }
                        i2++;
                    }
                }
                if (g0cVar == null) {
                    boolean z2 = z21.a;
                    mk7Var.g0.put(keyAt, longSparseIntArray.valueAt(i));
                } else {
                    int i3 = g0cVar.unread_count;
                    int valueAt = longSparseIntArray.valueAt(i);
                    g0cVar.unread_count = valueAt;
                    boolean z3 = z21.a;
                    if (i3 != 0) {
                        if (valueAt == 0) {
                            mk7Var.t2(keyAt, 0L, null);
                            if (!z) {
                                z = mk7Var.m0();
                            }
                        }
                    } else if (!g0cVar.unread_mark && valueAt != 0) {
                        mk7Var.t2(keyAt, 0L, null);
                        if (!z) {
                            z = mk7Var.m0();
                        }
                    }
                }
            }
        } else {
            z = false;
        }
        if (longSparseIntArray2 != null) {
            for (int i4 = 0; i4 < longSparseIntArray2.size(); i4++) {
                g0c g0cVar2 = (g0c) sp6Var.f(longSparseIntArray2.keyAt(i4));
                if (g0cVar2 != null) {
                    g0cVar2.unread_mentions_count = longSparseIntArray2.valueAt(i4);
                    if (mk7Var.s0.contains(Long.valueOf(g0cVar2.id))) {
                        mk7Var.getNotificationCenter().k(ex7.g1, Long.valueOf(g0cVar2.id), 0L, Integer.valueOf(g0cVar2.unread_mentions_count));
                    }
                    if (!z) {
                        int i5 = 0;
                        while (true) {
                            sj7[] sj7VarArr = mk7Var.Q;
                            if (i5 >= sj7VarArr.length) {
                                break;
                            }
                            sj7 sj7Var = sj7VarArr[i5];
                            if (sj7Var != null && (sj7Var.g & 32) != 0) {
                                z = true;
                                break;
                            }
                            i5++;
                        }
                        if (!z) {
                            z = mk7Var.m0();
                        }
                    }
                }
            }
        }
        if (z) {
            mk7Var.m5(null);
            mk7Var.getNotificationCenter().k(ex7.r, new Object[0]);
        }
        mk7Var.getNotificationCenter().k(2, 256);
        if (longSparseIntArray != null) {
            mk7Var.getNotificationsController().J(longSparseIntArray);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0866  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0976  */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [int] */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        byte b;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        byte b2;
        int i11;
        int i12;
        int i13;
        int i14;
        d03 d03Var;
        Object obj;
        boolean z;
        ArrayList arrayList;
        String str;
        byte b3 = this.a;
        byte b4 = 6;
        byte b5 = 4;
        Object obj2 = null;
        byte b6 = 1;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b3) {
            case 0:
                xn6 xn6Var = (xn6) obj5;
                TLRPC.FileLocation fileLocation = ((TLRPC.PhotoSize) obj4).location;
                xn6Var.S = fileLocation;
                xn6Var.T = ((TLRPC.PhotoSize) obj3).location;
                xn6Var.e.m(au5.e(fileLocation), "50_50", xn6Var.f, null);
                break;
            case 1:
                po6 po6Var = (po6) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                TLObject tLObject = (TLObject) obj3;
                byte b7 = po6Var.l0;
                kp6 kp6Var = po6Var.y0;
                po6Var.z(false);
                po6Var.j0 = false;
                if (tL_error == null) {
                    k2d k2dVar = (k2d) tLObject;
                    po6Var.u();
                    po6Var.t();
                    i4 = ((e) kp6Var).currentAccount;
                    t9f.h(i4).v(k2dVar);
                    i5 = ((e) kp6Var).currentAccount;
                    t9f.h(i5).u(true);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(k2dVar);
                    i6 = ((e) kp6Var).currentAccount;
                    cn7.c0(i6).s1(arrayList2, null, true, true);
                    i7 = ((e) kp6Var).currentAccount;
                    mk7.w1(i7).n4(k2dVar, false, false);
                    i8 = ((e) kp6Var).currentAccount;
                    ex7.f(i8).k(49, new Object[0]);
                    kp6Var.getMessagesController().A4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b7 == 3) {
                        nm.U();
                    }
                    po6Var.o(new co6(po6Var, (byte) 5));
                    break;
                } else {
                    po6Var.k0 = tL_error.text;
                    po6Var.j0 = false;
                    kp6Var.b2(false, true);
                    if ((b7 == 3 && ((i3 = po6Var.m0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b7 == 2 && ((i2 = po6Var.m0) == 4 || i2 == 3)) || (b7 == 4 && ((i = po6Var.m0) == 2 || i == 17 || i == 16)))) {
                        po6Var.s();
                    }
                    if (b7 == 15) {
                        ex7.e().a(po6Var, ex7.p4);
                    } else if (b7 != 2) {
                        b = 3;
                        if (b7 == 3) {
                            nm.C3(true);
                            ex7.e().a(po6Var, ex7.q4);
                        }
                        po6Var.i0 = true;
                        if (b7 == b) {
                            if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                                kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131748821, "InvalidPhoneNumber"));
                            } else if (tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                                po6Var.y();
                                break;
                            } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                po6Var.c(true);
                                kp6Var.a2(0, true, null, true);
                                kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131751944, "CodeExpired"));
                            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131750605, "FloodWait"));
                            } else {
                                kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error.text);
                            }
                            int i15 = 0;
                            while (true) {
                                vl2 vl2Var = po6Var.f;
                                im2[] im2VarArr = vl2Var.f;
                                if (i15 >= im2VarArr.length) {
                                    vl2Var.e = false;
                                    im2VarArr[0].requestFocus();
                                    break;
                                } else {
                                    im2VarArr[i15].setText("");
                                    i15++;
                                }
                            }
                        }
                    } else {
                        nm.D3(true);
                        ex7.e().a(po6Var, ex7.p4);
                    }
                    b = 3;
                    po6Var.i0 = true;
                    if (b7 == b) {
                    }
                }
                break;
            case 2:
                po6 po6Var2 = (po6) obj5;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj4;
                smd smdVar = (smd) obj3;
                byte b8 = po6Var2.l0;
                kp6 kp6Var2 = po6Var2.y0;
                po6Var2.z(false);
                po6Var2.j0 = false;
                if (tL_error2 == null) {
                    Activity parentActivity = kp6Var2.getParentActivity();
                    if (parentActivity != null) {
                        po6Var2.o(new dn6(po6Var2, parentActivity, b4));
                        break;
                    }
                } else {
                    po6Var2.k0 = tL_error2.text;
                    if ((b8 == 3 && ((i12 = po6Var2.m0) == 4 || i12 == 2 || i12 == 17 || i12 == 16)) || ((b8 == 2 && ((i10 = po6Var2.m0) == 4 || i10 == 3)) || (b8 == 4 && ((i9 = po6Var2.m0) == 2 || i9 == 17 || i9 == 16)))) {
                        po6Var2.s();
                    }
                    if (b8 == 15) {
                        ex7.e().a(po6Var2, ex7.p4);
                    } else if (b8 != 2) {
                        b2 = 3;
                        if (b8 == 3) {
                            nm.C3(true);
                            ex7.e().a(po6Var2, ex7.q4);
                        }
                        po6Var2.i0 = true;
                        if (b8 != b2) {
                            i11 = ((e) kp6Var2).currentAccount;
                            qk.c0(i11, tL_error2, kp6Var2, smdVar, new Object[0]);
                        }
                        if (!tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                            po6Var2.y();
                            break;
                        } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                            po6Var2.c(true);
                            kp6Var2.a2(0, true, null, true);
                            break;
                        }
                    } else {
                        nm.D3(true);
                        ex7.e().a(po6Var2, ex7.p4);
                    }
                    b2 = 3;
                    po6Var2.i0 = true;
                    if (b8 != b2) {
                    }
                    if (!tL_error2.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    po6Var2.y();
                }
                break;
            case 3:
                po6 po6Var3 = (po6) obj5;
                Bundle bundle = (Bundle) obj4;
                po6Var3.u0 = bundle;
                y8d y8dVar = (y8d) ((TLObject) obj3);
                po6Var3.v0 = y8dVar;
                m8d m8dVar = y8dVar.type;
                if (m8dVar instanceof w8d) {
                    po6Var3.m0 = 17;
                } else if (m8dVar instanceof x8d) {
                    po6Var3.m0 = 16;
                }
                po6Var3.y0.F1(bundle, y8dVar, true);
                break;
            case 4:
                po6 po6Var4 = (po6) obj5;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj4;
                tmd tmdVar = (tmd) obj3;
                po6Var4.z(false);
                po6Var4.j0 = false;
                kp6 kp6Var3 = po6Var4.y0;
                if (tL_error3 == null) {
                    po6Var4.o(new am6(kp6Var3, (byte) 3));
                    break;
                } else if (kp6Var3.getParentActivity() != null) {
                    po6Var4.k0 = tL_error3.text;
                    if (po6Var4.l0 == 2) {
                        nm.D3(true);
                        ex7.e().a(po6Var4, ex7.p4);
                    }
                    po6Var4.i0 = true;
                    if (!tL_error3.text.contains("PHONE_CODE_EMPTY") && !tL_error3.text.contains("PHONE_CODE_INVALID")) {
                        if (!tL_error3.text.contains("PHONE_CODE_EXPIRED") && !"SIM_BIND_STATUS_INVALID".equals(tL_error3.text)) {
                            if ("SIM_BIND_STRONG_PRIMARY_EXISTS".equals(tL_error3.text)) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kp6Var3.getParentActivity());
                                String M0 = fj6.M0(2131744829, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = M0;
                                zeVar.X = fj6.M0(2131744825, null);
                                alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                                kp6Var3.showDialog(zeVar, new lo6(po6Var4, b6));
                                break;
                            } else {
                                i13 = ((e) kp6Var3).currentAccount;
                                qk.c0(i13, tL_error3, kp6Var3, tmdVar, new Object[0]);
                                break;
                            }
                        } else {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(kp6Var3.getParentActivity());
                            String M02 = fj6.M0(2131744841, null);
                            ze zeVar2 = alertDialog$Builder2.a;
                            zeVar2.V = M02;
                            zeVar2.X = fj6.M0(2131744842, null);
                            alertDialog$Builder2.j(fj6.M0(2131747363, null), null);
                            kp6Var3.showDialog(zeVar2, new lo6(po6Var4, (byte) 0));
                            break;
                        }
                    } else {
                        po6Var4.y();
                        break;
                    }
                }
                break;
            case 5:
                uo6 uo6Var = (uo6) obj5;
                TLObject tLObject2 = (TLObject) obj4;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj3;
                w61 w61Var = uo6Var.b;
                kp6 kp6Var4 = uo6Var.w;
                uo6Var.s = -1;
                if (tLObject2 instanceof l8d) {
                    uo6Var.f = false;
                    w61Var.setLoading(false);
                    lr5 parentLayout = kp6Var4.getParentLayout();
                    if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        e eVar = fragmentStack.isEmpty() ? null : (e) oq1.n(1, fragmentStack);
                        ArrayList arrayList3 = new ArrayList(fragmentStack);
                        int size = arrayList3.size();
                        int i16 = 0;
                        while (i16 < size) {
                            Object obj6 = arrayList3.get(i16);
                            i16++;
                            e eVar2 = (e) obj6;
                            if ((eVar2 instanceof m) && eVar2 != eVar) {
                                eVar2.removeSelfFromStack();
                            }
                        }
                        if (eVar instanceof m) {
                            ((ActionBarLayout) parentLayout).k(true, false);
                        }
                    }
                    kp6Var4.F1(uo6Var.d, (l8d) tLObject2, true);
                    break;
                } else if (tL_error4 != null) {
                    String str2 = tL_error4.text;
                    if (str2 == null || !str2.startsWith("FLOOD_WAIT_")) {
                        String str3 = tL_error4.text;
                        if (str3 == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(str3)) {
                            uo6Var.e = tL_error4.text;
                            uo6Var.f = false;
                            w61Var.setLoading(false);
                            new v41(kp6Var4.d0, null).H(R.raw.error, fj6.a0(null, null, 2131743293, tL_error4.text));
                            break;
                        } else {
                            kp6Var4.a2(0, true, null, true);
                            kp6Var4.P1(fj6.M0(2131745599, null), fj6.M0(2131751944, null));
                            break;
                        }
                    } else {
                        nm.i3(new qo6(uo6Var, (byte) 0), Integer.parseInt(tL_error4.text.substring(11)) * 1000);
                        break;
                    }
                }
                break;
            case 6:
                ebc ebcVar = (ebc) obj4;
                r0d r0dVar = (r0d) obj3;
                kp6 kp6Var5 = ((uo6) obj5).w;
                kp6Var5.e = true;
                kp6 kp6Var6 = (kp6) LaunchActivity.N();
                if (kp6Var6 == null) {
                    i14 = ((e) kp6Var5).currentAccount;
                    kp6Var6 = new kp6(i14);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(kp6Var6);
                    }
                }
                kp6Var6.W1(ebcVar.phone_number, r0dVar.sent_code);
                break;
            case 7:
                jp6 jp6Var = (jp6) obj5;
                TLObject tLObject3 = (TLObject) obj4;
                HashMap hashMap = (HashMap) obj3;
                hp6 hp6Var = jp6Var.a;
                if (tLObject3 != null) {
                    gjc gjcVar = (gjc) tLObject3;
                    if (hp6Var.length() == 0) {
                        String upperCase = gjcVar.country.toUpperCase();
                        ArrayList arrayList4 = jp6Var.K;
                        if (((String) hashMap.get(upperCase)) != null && arrayList4 != null) {
                            int i17 = 0;
                            while (true) {
                                if (i17 >= arrayList4.size()) {
                                    d03Var = null;
                                } else if (arrayList4.get(i17) == null || !((d03) arrayList4.get(i17)).a.equals(upperCase)) {
                                    i17++;
                                } else {
                                    d03Var = (d03) arrayList4.get(i17);
                                }
                            }
                            if (d03Var != null) {
                                hp6Var.setText(d03Var.c);
                                jp6Var.I = (byte) 0;
                                break;
                            }
                        }
                    }
                }
                break;
            case 8:
                sr6 sr6Var = (sr6) obj5;
                o2c o2cVar = (o2c) obj3;
                if (((TLRPC.TL_error) obj4) != null) {
                    sr6Var.getClass();
                    break;
                } else {
                    sr6 sr6Var2 = (sr6) sr6Var.w0.a;
                    int i18 = 0;
                    while (true) {
                        ArrayList arrayList5 = sr6Var2.n0;
                        if (i18 >= arrayList5.size()) {
                            break;
                        } else if (((o2c) arrayList5.get(i18)).link.equals(o2cVar.link)) {
                            mr6 t0 = sr6Var2.t0();
                            arrayList5.remove(i18);
                            sr6Var2.v0(t0);
                            break;
                        } else {
                            i18++;
                        }
                    }
                }
            case 9:
                zz6 zz6Var = (zz6) obj5;
                String str4 = (String) obj4;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj3;
                zz6Var.U.put(str4, tL_messages_stickerSet);
                zz6Var.V.k(tL_messages_stickerSet.set.id, str4);
                zz6Var.getNotificationCenter().k(64, str4);
                break;
            case 10:
                ((zz6) obj5).s2((TLRPC.Message) obj4, (String) obj3);
                break;
            case 11:
                boolean z2 = false;
                zz6 zz6Var2 = (zz6) obj5;
                ArrayList arrayList6 = (ArrayList) obj4;
                hy6 hy6Var = (hy6) obj3;
                int i19 = 0;
                while (i19 < arrayList6.size()) {
                    dc7 dc7Var = (dc7) arrayList6.get(i19);
                    TLRPC.TL_message g0 = zz6Var2.getMessagesStorage().g0(dc7Var.j1(), dc7.E0(dc7Var.k));
                    TLRPC.Message message = dc7Var.k;
                    message.translatedToLanguage = g0.translatedToLanguage;
                    message.translatedText = g0.translatedText;
                    dc7Var.w6(z2);
                    i19++;
                    z2 = false;
                }
                hy6Var.run();
                break;
            case 12:
                zz6 zz6Var3 = (zz6) obj5;
                ArrayList arrayList7 = (ArrayList) obj4;
                bn7 bn7Var = (bn7) obj3;
                HashMap hashMap2 = zz6Var3.D1;
                sp6 sp6Var = zz6Var3.E1;
                sp6 sp6Var2 = zz6Var3.C1;
                if (arrayList7 != null) {
                    int i20 = 0;
                    while (i20 < arrayList7.size()) {
                        int intValue = ((Integer) arrayList7.get(i20)).intValue();
                        long j = intValue;
                        bn7 bn7Var2 = (bn7) sp6Var.f(j);
                        if (bn7Var2 != null) {
                            hashMap2.remove(bn7Var2);
                            ArrayList arrayList8 = (ArrayList) sp6Var2.f(bn7Var2.a);
                            obj = obj2;
                            if (arrayList8 != null) {
                                int i21 = 0;
                                while (i21 < arrayList8.size()) {
                                    TLRPC.Message message2 = (TLRPC.Message) arrayList8.get(i21);
                                    if (message2 == null || message2.id == intValue) {
                                        arrayList8.remove(i21);
                                        i21--;
                                    }
                                    i21++;
                                }
                                if (arrayList8.isEmpty()) {
                                    sp6Var2.l(bn7Var2.a);
                                }
                            }
                            sp6Var.l(j);
                            zz6Var3.getNotificationCenter().k(72, obj, bn7Var2);
                        } else {
                            obj = obj2;
                        }
                        i20++;
                        obj2 = obj;
                    }
                    break;
                } else if (bn7Var != null) {
                    hashMap2.remove(bn7Var);
                    sp6Var2.l(bn7Var.a);
                    zz6Var3.getNotificationCenter().k(72, null, bn7Var);
                    break;
                }
                break;
            case 13:
                zz6 zz6Var4 = (zz6) obj5;
                TLObject tLObject4 = (TLObject) obj4;
                TLRPC.Document document = (TLRPC.Document) obj3;
                if (tLObject4 != null) {
                    boolean z3 = tLObject4 instanceof z6d;
                    ow9 ow9Var = zz6Var4.D0;
                    if (z3) {
                        ow9Var.a(((z6d) tLObject4).document);
                        break;
                    } else {
                        ow9Var.a(document);
                        break;
                    }
                }
                break;
            case 14:
                zz6 zz6Var5 = (zz6) obj5;
                y1c y1cVar = (y1c) obj4;
                String str5 = (String) obj3;
                try {
                    if (!y1cVar.keywords.isEmpty()) {
                        SQLitePreparedStatement executeFast = zz6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_v2 VALUES(?, ?, ?)");
                        SQLitePreparedStatement executeFast2 = zz6Var5.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_v2 WHERE lang = ? AND keyword = ? AND emoji = ?");
                        zz6Var5.getMessagesStorage().b.beginTransaction();
                        int size2 = y1cVar.keywords.size();
                        int i22 = 0;
                        while (i22 < size2) {
                            v1c v1cVar = y1cVar.keywords.get(i22);
                            if (v1cVar instanceof w1c) {
                                w1c w1cVar = (w1c) v1cVar;
                                String lowerCase = w1cVar.keyword.toLowerCase();
                                int size3 = w1cVar.emoticons.size();
                                for (?? r12 = r6; r12 < size3; r12++) {
                                    executeFast.requery();
                                    executeFast.bindString(1, y1cVar.lang_code);
                                    executeFast.bindString(2, lowerCase);
                                    executeFast.bindString(3, w1cVar.emoticons.get(r12));
                                    executeFast.step();
                                    r6 = r6;
                                }
                                z = r6;
                            } else {
                                z = r6;
                                if (v1cVar instanceof x1c) {
                                    x1c x1cVar = (x1c) v1cVar;
                                    String lowerCase2 = x1cVar.keyword.toLowerCase();
                                    int size4 = x1cVar.emoticons.size();
                                    for (?? r11 = z; r11 < size4; r11++) {
                                        executeFast2.requery();
                                        executeFast2.bindString(1, y1cVar.lang_code);
                                        executeFast2.bindString(2, lowerCase2);
                                        executeFast2.bindString(3, x1cVar.emoticons.get(r11));
                                        executeFast2.step();
                                    }
                                }
                            }
                            i22++;
                            r6 = z;
                        }
                        zz6Var5.getMessagesStorage().b.commitTransaction();
                        executeFast.dispose();
                        executeFast2.dispose();
                    }
                    SQLitePreparedStatement executeFast3 = zz6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_info_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.bindString(1, str5);
                    executeFast3.bindString(2, y1cVar.lang_code);
                    executeFast3.bindInteger(3, y1cVar.version);
                    executeFast3.bindLong(4, System.currentTimeMillis());
                    executeFast3.step();
                    executeFast3.dispose();
                    nm.h3(new px6(zz6Var5, str5, b5));
                    break;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 15:
                h77 h77Var = (h77) obj3;
                jc3 jc3Var = ((p17) obj5).c;
                gj9 g = ((dv5) obj4).g();
                qq qqVar = jc3Var.d;
                fa4 fa4Var = jc3Var.h;
                fa4Var.getClass();
                qqVar.b = fv5.q(g);
                if (!g.isEmpty()) {
                    qqVar.e = (h77) g.get(0);
                    h77Var.getClass();
                    qqVar.f = h77Var;
                }
                if (((h77) qqVar.d) == null) {
                    qqVar.d = qq.g(fa4Var, (fv5) qqVar.b, (h77) qqVar.e, (aqe) qqVar.a);
                }
                qqVar.u(fa4Var.y0());
                break;
            case 16:
                l57 l57Var = (l57) obj5;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj4;
                CountDownLatch countDownLatch = (CountDownLatch) obj3;
                s94 s94Var = l57Var.u;
                if (s94Var != null) {
                    l57Var.t.p0(s94Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    l57Var.h.n0();
                    l57Var.g.T();
                }
                countDownLatch.countDown();
                break;
            case 17:
                i57 i57Var = (i57) obj5;
                j47 j47Var = (j47) obj4;
                KeyEvent keyEvent = (KeyEvent) obj3;
                l57 l57Var2 = i57Var.b;
                if (l57Var2.h(j47Var)) {
                    l57Var2.a(keyEvent, false, false);
                } else {
                    d67 d67Var = l57Var2.h;
                    e67 e67Var = j47Var.a;
                    e67Var.getClass();
                    d67Var.getClass();
                    d67Var.g0(1, new p57(d67Var, (byte) 9), e67Var, true);
                }
                i57Var.a = null;
                break;
            case 18:
                l57 l57Var3 = (l57) obj5;
                k47 k47Var = (k47) obj3;
                if (!l57Var3.i()) {
                    l57Var3.t();
                    wvh.b(l57Var3.t, k47Var);
                    break;
                }
                break;
            case 19:
                Pair pair = (Pair) obj4;
                ((r77) obj5).b.i.x(((Integer) pair.first).intValue(), (h77) pair.second, (lo7) obj3);
                break;
            case 20:
                Pair pair2 = (Pair) obj4;
                ((r77) obj5).b.i.a(((Integer) pair2.first).intValue(), (h77) pair2.second, (Exception) obj3);
                break;
            case 21:
                d97 d97Var = (d97) obj5;
                String str6 = (String) obj4;
                TLObject tLObject5 = (TLObject) obj3;
                d97Var.I0 = 0;
                if (str6.equals(d97Var.H0) && (tLObject5 instanceof ygd)) {
                    ygd ygdVar = (ygd) tLObject5;
                    ArrayList arrayList9 = d97Var.E0;
                    int size5 = arrayList9 != null ? arrayList9.size() : 0;
                    d97Var.F("sticker_search_".concat(str6), ygdVar.stickers);
                    ArrayList arrayList10 = d97Var.E0;
                    int size6 = arrayList10 != null ? arrayList10.size() : 0;
                    if (!d97Var.s0 && (arrayList = d97Var.E0) != null && !arrayList.isEmpty()) {
                        d97Var.H();
                        d97Var.Z.O(d97Var.K() > 0);
                        d97Var.s0 = true;
                    }
                    if (size5 != size6) {
                        d97Var.f();
                        break;
                    }
                }
                break;
            case 22:
                d97 d97Var2 = (d97) obj5;
                d97Var2.t0 = null;
                d97Var2.W((sp6) obj3, (ArrayList) obj4, true);
                break;
            case 23:
                ed7 ed7Var = (ed7) obj5;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj4;
                TLObject tLObject6 = (TLObject) obj3;
                ule uleVar = ed7Var.c;
                TextView textView = ed7Var.f;
                TextView textView2 = ed7Var.e;
                if (tL_error5 != null) {
                    if ("USER_PRIVACY_RESTRICTED".equals(tL_error5.text)) {
                        textView2.setText(fj6.M0(2131746724, null));
                        textView.setVisibility(8);
                    } else if ("YOUR_PRIVACY_RESTRICTED".equals(tL_error5.text)) {
                        ed7Var.I = true;
                        textView2.setText(fj6.M0(2131746728, null));
                        textView.setText(fj6.M0(2131746726, null));
                    } else {
                        textView2.setText(fj6.N0("UnknownError"));
                        textView.setVisibility(8);
                        new v41(i31.a(ed7Var.getContext()), uleVar).g0(tL_error5, false);
                    }
                } else if (tLObject6 instanceof wjc) {
                    long j2 = ((wjc) tLObject6).date * 1000;
                    try {
                        Calendar calendar = Calendar.getInstance();
                        int i23 = calendar.get(6);
                        int i24 = calendar.get(1);
                        calendar.setTimeInMillis(j2);
                        int i25 = calendar.get(6);
                        int i26 = calendar.get(1);
                        str = (i25 == i23 && i24 == i26) ? fj6.a0(null, null, 2131746725, fj6.D0().o0().format(new Date(j2))) : (i25 + 1 == i23 && i24 == i26) ? fj6.a0(null, null, 2131746723, fj6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? fj6.a0(null, null, 2131746727, fj6.D0().p0().format(new Date(j2)), fj6.D0().o0().format(new Date(j2))) : fj6.a0(null, null, 2131746727, fj6.D0().B0().format(new Date(j2)), fj6.D0().o0().format(new Date(j2)));
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                        str = "LOC_ERR";
                    }
                    textView2.setText(str);
                    textView.setVisibility(8);
                }
                ViewPropertyAnimator alpha = ed7Var.d.animate().alpha(1.0f);
                i63 i63Var = i63.h;
                nu8.u(alpha, i63Var, 320L);
                ed7Var.h.animate().alpha(0.0f).setInterpolator(i63Var).setDuration(320L).start();
                if (ed7Var.I) {
                    int i27 = yle.c6;
                    qw9 W = yle.W(yle.u0(i27, uleVar), 6, 0);
                    wme M = ane.M(i27);
                    ed7Var.setBackground(W);
                    ane.j(ed7Var, W, null, M, uleVar);
                    ed7Var.setOnClickListener(new cr6(ed7Var, (byte) 3));
                    break;
                } else {
                    ed7Var.setBackground(null);
                    ed7Var.setOnClickListener(null);
                    break;
                }
            case 24:
                a();
                break;
            case 25:
                b();
                break;
            case 26:
                ze[] zeVarArr = (ze[]) obj5;
                boolean[] zArr = (boolean[]) obj4;
                e eVar3 = (e) obj3;
                ze zeVar3 = zeVarArr[0];
                if (zeVar3 != null) {
                    zeVar3.setOnCancelListener(new op1(zArr, b5));
                    eVar3.showDialog(zeVarArr[0]);
                    break;
                }
                break;
            case 27:
                ((mk7) obj5).getNotificationCenter().k(ex7.O2, (xle) obj4, (wle) obj3);
                break;
            case 28:
                c();
                break;
            default:
                ((mk7) obj5).getConnectionsManager().sendRequest((etd) obj4, (jh7) obj3);
                break;
        }
    }
}
