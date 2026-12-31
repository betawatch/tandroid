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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class dk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dk6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        gg7 gg7Var = (gg7) this.b;
        long[] jArr = (long[]) this.c;
        v4d v4dVar = (v4d) this.d;
        int i = (int) jArr[1];
        gg7Var.getSendMessagesHelper().c0(i);
        gg7Var.getSendMessagesHelper().h0(i, false);
        ws7 notificationCenter = gg7Var.getNotificationCenter();
        Integer valueOf = Integer.valueOf(i);
        Integer valueOf2 = Integer.valueOf(v4dVar.id);
        Long valueOf3 = Long.valueOf(jArr[0]);
        Boolean bool = Boolean.FALSE;
        notificationCenter.k(ws7.J, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
        gg7Var.getNotificationCenter().k(ws7.K, Integer.valueOf(i), Integer.valueOf(v4dVar.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
    }

    private final void b() {
        boolean z;
        gg7 gg7Var = (gg7) this.b;
        TLObject tLObject = (TLObject) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        bm6 bm6Var = gg7Var.b5;
        if (tLObject instanceof Vector) {
            ArrayList<T> arrayList2 = ((Vector) tLObject).objects;
            z = false;
            for (int i = 0; i < Math.min(arrayList.size(), arrayList2.size()); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (arrayList2.get(i) instanceof nrc) {
                    nrc nrcVar = (nrc) arrayList2.get(i);
                    if (!iif.d((nrc) bm6Var.f(longValue), nrcVar)) {
                        if (nrcVar == null || (nrcVar instanceof orc)) {
                            bm6Var.l(longValue);
                        } else {
                            bm6Var.k(longValue, nrcVar);
                        }
                        z = true;
                    }
                    t8d c2 = gg7Var.c2(longValue);
                    if (c2 == null) {
                        wi7 messagesStorage = gg7Var.getMessagesStorage();
                        messagesStorage.a.b(new ag6((Object) messagesStorage, longValue, (Object) nrcVar, (byte) 12));
                    } else if (iif.a(c2, nrcVar)) {
                        gg7Var.getMessagesStorage().r2(c2, true);
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            gg7Var.getNotificationCenter().k(ws7.o3, new Object[0]);
        }
    }

    private final void c() {
        boolean z;
        gg7 gg7Var = (gg7) this.b;
        LongSparseIntArray longSparseIntArray = (LongSparseIntArray) this.c;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.d;
        bm6 bm6Var = gg7Var.W;
        ArrayList arrayList = gg7Var.y;
        if (longSparseIntArray != null) {
            z = false;
            for (int i = 0; i < longSparseIntArray.size(); i++) {
                long keyAt = longSparseIntArray.keyAt(i);
                qub qubVar = (qub) bm6Var.f(keyAt);
                if (qubVar == null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        if (((qub) arrayList.get(i2)).id == keyAt) {
                            bm6Var.k(keyAt, (qub) arrayList.get(i2));
                            qubVar = (qub) arrayList.get(i2);
                            break;
                        }
                        i2++;
                    }
                }
                if (qubVar == null) {
                    boolean z2 = n21.a;
                    gg7Var.g0.put(keyAt, longSparseIntArray.valueAt(i));
                } else {
                    int i3 = qubVar.unread_count;
                    int valueAt = longSparseIntArray.valueAt(i);
                    qubVar.unread_count = valueAt;
                    boolean z3 = n21.a;
                    if (i3 != 0) {
                        if (valueAt == 0) {
                            gg7Var.t2(keyAt, 0L, null);
                            if (!z) {
                                z = gg7Var.m0();
                            }
                        }
                    } else if (!qubVar.unread_mark && valueAt != 0) {
                        gg7Var.t2(keyAt, 0L, null);
                        if (!z) {
                            z = gg7Var.m0();
                        }
                    }
                }
            }
        } else {
            z = false;
        }
        if (longSparseIntArray2 != null) {
            for (int i4 = 0; i4 < longSparseIntArray2.size(); i4++) {
                qub qubVar2 = (qub) bm6Var.f(longSparseIntArray2.keyAt(i4));
                if (qubVar2 != null) {
                    qubVar2.unread_mentions_count = longSparseIntArray2.valueAt(i4);
                    if (gg7Var.s0.contains(Long.valueOf(qubVar2.id))) {
                        gg7Var.getNotificationCenter().k(ws7.g1, Long.valueOf(qubVar2.id), 0L, Integer.valueOf(qubVar2.unread_mentions_count));
                    }
                    if (!z) {
                        int i5 = 0;
                        while (true) {
                            mf7[] mf7VarArr = gg7Var.Q;
                            if (i5 >= mf7VarArr.length) {
                                break;
                            }
                            mf7 mf7Var = mf7VarArr[i5];
                            if (mf7Var != null && (mf7Var.g & 32) != 0) {
                                z = true;
                                break;
                            }
                            i5++;
                        }
                        if (!z) {
                            z = gg7Var.m0();
                        }
                    }
                }
            }
        }
        if (z) {
            gg7Var.m5(null);
            gg7Var.getNotificationCenter().k(ws7.r, new Object[0]);
        }
        gg7Var.getNotificationCenter().k(2, 256);
        if (longSparseIntArray != null) {
            gg7Var.getNotificationsController().M(longSparseIntArray);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0865  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0974  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v2, types: [int] */
    /* JADX WARN: Type inference failed for: r12v19 */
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
        oy2 oy2Var;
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
                gk6 gk6Var = (gk6) obj5;
                TLRPC.FileLocation fileLocation = ((TLRPC.PhotoSize) obj4).location;
                gk6Var.S = fileLocation;
                gk6Var.T = ((TLRPC.PhotoSize) obj3).location;
                gk6Var.e.n(tq5.e(fileLocation), "50_50", gk6Var.f, null);
                break;
            case 1:
                yk6 yk6Var = (yk6) obj5;
                jxb jxbVar = (jxb) obj4;
                TLObject tLObject = (TLObject) obj3;
                byte b7 = yk6Var.l0;
                tl6 tl6Var = yk6Var.y0;
                yk6Var.y(false);
                yk6Var.j0 = false;
                if (jxbVar == null) {
                    s8d s8dVar = (s8d) tLObject;
                    yk6Var.t();
                    yk6Var.s();
                    i4 = ((e) tl6Var).currentAccount;
                    zhf.h(i4).v(s8dVar);
                    i5 = ((e) tl6Var).currentAccount;
                    zhf.h(i5).u(true);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(s8dVar);
                    i6 = ((e) tl6Var).currentAccount;
                    wi7.c0(i6).s1(arrayList2, null, true, true);
                    i7 = ((e) tl6Var).currentAccount;
                    gg7.w1(i7).n4(s8dVar, false, false);
                    i8 = ((e) tl6Var).currentAccount;
                    ws7.f(i8).k(49, new Object[0]);
                    tl6Var.getMessagesController().A4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b7 == 3) {
                        pm.U();
                    }
                    yk6Var.o(new lk6(yk6Var, b4));
                    break;
                } else {
                    yk6Var.k0 = jxbVar.text;
                    yk6Var.j0 = false;
                    tl6Var.b2(false, true);
                    if ((b7 == 3 && ((i3 = yk6Var.m0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b7 == 2 && ((i2 = yk6Var.m0) == 4 || i2 == 3)) || (b7 == 4 && ((i = yk6Var.m0) == 2 || i == 17 || i == 16)))) {
                        yk6Var.r();
                    }
                    if (b7 == 15) {
                        ws7.e().a(yk6Var, ws7.p4);
                    } else if (b7 != 2) {
                        b = 3;
                        if (b7 == 3) {
                            pm.C3(true);
                            ws7.e().a(yk6Var, ws7.q4);
                        }
                        yk6Var.i0 = true;
                        if (b7 == b) {
                            if (jxbVar.text.contains("PHONE_NUMBER_INVALID")) {
                                tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131748821, "InvalidPhoneNumber"));
                            } else if (jxbVar.text.contains("PHONE_CODE_EMPTY") || jxbVar.text.contains("PHONE_CODE_INVALID")) {
                                yk6Var.x();
                                break;
                            } else if (jxbVar.text.contains("PHONE_CODE_EXPIRED")) {
                                yk6Var.c(true);
                                tl6Var.a2(0, true, null, true);
                                tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131751944, "CodeExpired"));
                            } else if (jxbVar.text.startsWith("FLOOD_WAIT")) {
                                tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131750605, "FloodWait"));
                            } else {
                                tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131751028, "ErrorOccurred") + "\n" + jxbVar.text);
                            }
                            int i15 = 0;
                            while (true) {
                                ik2 ik2Var = yk6Var.f;
                                vk2[] vk2VarArr = ik2Var.f;
                                if (i15 >= vk2VarArr.length) {
                                    ik2Var.e = false;
                                    vk2VarArr[0].requestFocus();
                                    break;
                                } else {
                                    vk2VarArr[i15].setText("");
                                    i15++;
                                }
                            }
                        }
                    } else {
                        pm.D3(true);
                        ws7.e().a(yk6Var, ws7.p4);
                    }
                    b = 3;
                    yk6Var.i0 = true;
                    if (b7 == b) {
                    }
                }
                break;
            case 2:
                yk6 yk6Var2 = (yk6) obj5;
                jxb jxbVar2 = (jxb) obj4;
                uvd uvdVar = (uvd) obj3;
                byte b8 = yk6Var2.l0;
                tl6 tl6Var2 = yk6Var2.y0;
                yk6Var2.y(false);
                yk6Var2.j0 = false;
                if (jxbVar2 == null) {
                    Activity parentActivity = tl6Var2.getParentActivity();
                    if (parentActivity != null) {
                        yk6Var2.o(new mj6(yk6Var2, parentActivity, b4));
                        break;
                    }
                } else {
                    yk6Var2.k0 = jxbVar2.text;
                    if ((b8 == 3 && ((i12 = yk6Var2.m0) == 4 || i12 == 2 || i12 == 17 || i12 == 16)) || ((b8 == 2 && ((i10 = yk6Var2.m0) == 4 || i10 == 3)) || (b8 == 4 && ((i9 = yk6Var2.m0) == 2 || i9 == 17 || i9 == 16)))) {
                        yk6Var2.r();
                    }
                    if (b8 == 15) {
                        ws7.e().a(yk6Var2, ws7.p4);
                    } else if (b8 != 2) {
                        b2 = 3;
                        if (b8 == 3) {
                            pm.C3(true);
                            ws7.e().a(yk6Var2, ws7.q4);
                        }
                        yk6Var2.i0 = true;
                        if (b8 != b2) {
                            i11 = ((e) tl6Var2).currentAccount;
                            sk.c0(i11, jxbVar2, tl6Var2, uvdVar, new Object[0]);
                        }
                        if (!jxbVar2.text.contains("PHONE_CODE_EMPTY") || jxbVar2.text.contains("PHONE_CODE_INVALID")) {
                            yk6Var2.x();
                            break;
                        } else if (jxbVar2.text.contains("PHONE_CODE_EXPIRED")) {
                            yk6Var2.c(true);
                            tl6Var2.a2(0, true, null, true);
                            break;
                        }
                    } else {
                        pm.D3(true);
                        ws7.e().a(yk6Var2, ws7.p4);
                    }
                    b2 = 3;
                    yk6Var2.i0 = true;
                    if (b8 != b2) {
                    }
                    if (!jxbVar2.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    yk6Var2.x();
                }
                break;
            case 3:
                yk6 yk6Var3 = (yk6) obj5;
                jxb jxbVar3 = (jxb) obj4;
                vvd vvdVar = (vvd) obj3;
                yk6Var3.y(false);
                yk6Var3.j0 = false;
                tl6 tl6Var3 = yk6Var3.y0;
                if (jxbVar3 == null) {
                    yk6Var3.o(new ji6(tl6Var3, (byte) 3));
                    break;
                } else if (tl6Var3.getParentActivity() != null) {
                    yk6Var3.k0 = jxbVar3.text;
                    if (yk6Var3.l0 == 2) {
                        pm.D3(true);
                        ws7.e().a(yk6Var3, ws7.p4);
                    }
                    yk6Var3.i0 = true;
                    if (!jxbVar3.text.contains("PHONE_CODE_EMPTY") && !jxbVar3.text.contains("PHONE_CODE_INVALID")) {
                        if (!jxbVar3.text.contains("PHONE_CODE_EXPIRED") && !"SIM_BIND_STATUS_INVALID".equals(jxbVar3.text)) {
                            if ("SIM_BIND_STRONG_PRIMARY_EXISTS".equals(jxbVar3.text)) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var3.getParentActivity());
                                String M0 = rf6.M0(2131744829, null);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = M0;
                                bfVar.X = rf6.M0(2131744825, null);
                                alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                                tl6Var3.showDialog(bfVar, new uk6(yk6Var3, b6));
                                break;
                            } else {
                                i13 = ((e) tl6Var3).currentAccount;
                                sk.c0(i13, jxbVar3, tl6Var3, vvdVar, new Object[0]);
                                break;
                            }
                        } else {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(tl6Var3.getParentActivity());
                            String M02 = rf6.M0(2131744841, null);
                            bf bfVar2 = alertDialog$Builder2.a;
                            bfVar2.V = M02;
                            bfVar2.X = rf6.M0(2131744842, null);
                            alertDialog$Builder2.j(rf6.M0(2131747363, null), null);
                            tl6Var3.showDialog(bfVar2, new uk6(yk6Var3, (byte) 0));
                            break;
                        }
                    } else {
                        yk6Var3.x();
                        break;
                    }
                }
                break;
            case 4:
                yk6 yk6Var4 = (yk6) obj5;
                Bundle bundle = (Bundle) obj4;
                yk6Var4.u0 = bundle;
                ahd ahdVar = (ahd) ((TLObject) obj3);
                yk6Var4.v0 = ahdVar;
                ogd ogdVar = ahdVar.type;
                if (ogdVar instanceof ygd) {
                    yk6Var4.m0 = 17;
                } else if (ogdVar instanceof zgd) {
                    yk6Var4.m0 = 16;
                }
                yk6Var4.y0.F1(bundle, ahdVar, true);
                break;
            case 5:
                dl6 dl6Var = (dl6) obj5;
                TLObject tLObject2 = (TLObject) obj4;
                jxb jxbVar4 = (jxb) obj3;
                k61 k61Var = dl6Var.b;
                tl6 tl6Var4 = dl6Var.w;
                dl6Var.s = -1;
                if (tLObject2 instanceof ngd) {
                    dl6Var.f = false;
                    k61Var.setLoading(false);
                    fo5 parentLayout = tl6Var4.getParentLayout();
                    if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        e eVar = fragmentStack.isEmpty() ? null : (e) vp1.n(1, fragmentStack);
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
                    tl6Var4.F1(dl6Var.d, (ngd) tLObject2, true);
                    break;
                } else if (jxbVar4 != null) {
                    String str2 = jxbVar4.text;
                    if (str2 == null || !str2.startsWith("FLOOD_WAIT_")) {
                        String str3 = jxbVar4.text;
                        if (str3 == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(str3)) {
                            dl6Var.e = jxbVar4.text;
                            dl6Var.f = false;
                            k61Var.setLoading(false);
                            new j41(tl6Var4.d0, null).H(R.raw.error, rf6.a0(null, null, 2131743291, jxbVar4.text));
                            break;
                        } else {
                            tl6Var4.a2(0, true, null, true);
                            tl6Var4.P1(rf6.M0(2131745599, null), rf6.M0(2131751944, null));
                            break;
                        }
                    } else {
                        pm.i3(new zk6(dl6Var, (byte) 0), Integer.parseInt(jxbVar4.text.substring(11)) * 1000);
                        break;
                    }
                }
                break;
            case 6:
                i7c i7cVar = (i7c) obj4;
                z6d z6dVar = (z6d) obj3;
                tl6 tl6Var5 = ((dl6) obj5).w;
                tl6Var5.e = true;
                tl6 tl6Var6 = (tl6) LaunchActivity.N();
                if (tl6Var6 == null) {
                    i14 = ((e) tl6Var5).currentAccount;
                    tl6Var6 = new tl6(i14);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(tl6Var6);
                    }
                }
                tl6Var6.W1(i7cVar.phone_number, z6dVar.sent_code);
                break;
            case 7:
                sl6 sl6Var = (sl6) obj5;
                TLObject tLObject3 = (TLObject) obj4;
                HashMap hashMap = (HashMap) obj3;
                ql6 ql6Var = sl6Var.a;
                if (tLObject3 != null) {
                    ejc ejcVar = (ejc) tLObject3;
                    if (ql6Var.length() == 0) {
                        String upperCase = ejcVar.country.toUpperCase();
                        ArrayList arrayList4 = sl6Var.K;
                        if (((String) hashMap.get(upperCase)) != null && arrayList4 != null) {
                            int i17 = 0;
                            while (true) {
                                if (i17 >= arrayList4.size()) {
                                    oy2Var = null;
                                } else if (arrayList4.get(i17) == null || !((oy2) arrayList4.get(i17)).a.equals(upperCase)) {
                                    i17++;
                                } else {
                                    oy2Var = (oy2) arrayList4.get(i17);
                                }
                            }
                            if (oy2Var != null) {
                                ql6Var.setText(oy2Var.c);
                                sl6Var.I = (byte) 0;
                                break;
                            }
                        }
                    }
                }
                break;
            case 8:
                zn6 zn6Var = (zn6) obj5;
                kxb kxbVar = (kxb) obj3;
                if (((jxb) obj4) != null) {
                    zn6Var.getClass();
                    break;
                } else {
                    zn6 zn6Var2 = (zn6) zn6Var.w0.b;
                    int i18 = 0;
                    while (true) {
                        ArrayList arrayList5 = zn6Var2.n0;
                        if (i18 >= arrayList5.size()) {
                            break;
                        } else if (((kxb) arrayList5.get(i18)).link.equals(kxbVar.link)) {
                            un6 s0 = zn6Var2.s0();
                            arrayList5.remove(i18);
                            zn6Var2.u0(s0);
                            break;
                        } else {
                            i18++;
                        }
                    }
                }
            case 9:
                boolean z2 = false;
                cw6 cw6Var = (cw6) obj5;
                ArrayList arrayList6 = (ArrayList) obj4;
                ku6 ku6Var = (ku6) obj3;
                int i19 = 0;
                while (i19 < arrayList6.size()) {
                    z77 z77Var = (z77) arrayList6.get(i19);
                    thc g0 = cw6Var.getMessagesStorage().g0(z77Var.j1(), z77.E0(z77Var.k));
                    fac facVar = z77Var.k;
                    facVar.translatedToLanguage = g0.translatedToLanguage;
                    facVar.translatedText = g0.translatedText;
                    z77Var.w6(z2);
                    i19++;
                    z2 = false;
                }
                ku6Var.run();
                break;
            case 10:
                cw6 cw6Var2 = (cw6) obj5;
                ArrayList arrayList7 = (ArrayList) obj4;
                vi7 vi7Var = (vi7) obj3;
                HashMap hashMap2 = cw6Var2.D1;
                bm6 bm6Var = cw6Var2.E1;
                bm6 bm6Var2 = cw6Var2.C1;
                if (arrayList7 != null) {
                    int i20 = 0;
                    while (i20 < arrayList7.size()) {
                        int intValue = ((Integer) arrayList7.get(i20)).intValue();
                        long j = intValue;
                        vi7 vi7Var2 = (vi7) bm6Var.f(j);
                        if (vi7Var2 != null) {
                            hashMap2.remove(vi7Var2);
                            ArrayList arrayList8 = (ArrayList) bm6Var2.f(vi7Var2.a);
                            obj = obj2;
                            if (arrayList8 != null) {
                                int i21 = 0;
                                while (i21 < arrayList8.size()) {
                                    fac facVar2 = (fac) arrayList8.get(i21);
                                    if (facVar2 == null || facVar2.id == intValue) {
                                        arrayList8.remove(i21);
                                        i21--;
                                    }
                                    i21++;
                                }
                                if (arrayList8.isEmpty()) {
                                    bm6Var2.l(vi7Var2.a);
                                }
                            }
                            bm6Var.l(j);
                            cw6Var2.getNotificationCenter().k(72, obj, vi7Var2);
                        } else {
                            obj = obj2;
                        }
                        i20++;
                        obj2 = obj;
                    }
                    break;
                } else if (vi7Var != null) {
                    hashMap2.remove(vi7Var);
                    bm6Var2.l(vi7Var.a);
                    cw6Var2.getNotificationCenter().k(72, null, vi7Var);
                    break;
                }
                break;
            case 11:
                cw6 cw6Var3 = (cw6) obj5;
                TLObject tLObject4 = (TLObject) obj4;
                TLRPC.Document document = (TLRPC.Document) obj3;
                if (tLObject4 != null) {
                    boolean z3 = tLObject4 instanceof bfd;
                    pq9 pq9Var = cw6Var3.D0;
                    if (z3) {
                        pq9Var.a(((bfd) tLObject4).document);
                        break;
                    } else {
                        pq9Var.a(document);
                        break;
                    }
                }
                break;
            case 12:
                cw6 cw6Var4 = (cw6) obj5;
                nwb nwbVar = (nwb) obj4;
                String str4 = (String) obj3;
                try {
                    if (!nwbVar.keywords.isEmpty()) {
                        SQLitePreparedStatement executeFast = cw6Var4.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_v2 VALUES(?, ?, ?)");
                        SQLitePreparedStatement executeFast2 = cw6Var4.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_v2 WHERE lang = ? AND keyword = ? AND emoji = ?");
                        cw6Var4.getMessagesStorage().b.beginTransaction();
                        int size2 = nwbVar.keywords.size();
                        int i22 = 0;
                        while (i22 < size2) {
                            kwb kwbVar = nwbVar.keywords.get(i22);
                            if (kwbVar instanceof lwb) {
                                lwb lwbVar = (lwb) kwbVar;
                                String lowerCase = lwbVar.keyword.toLowerCase();
                                int size3 = lwbVar.emoticons.size();
                                for (?? r12 = r7; r12 < size3; r12++) {
                                    executeFast.requery();
                                    executeFast.bindString(1, nwbVar.lang_code);
                                    executeFast.bindString(2, lowerCase);
                                    executeFast.bindString(3, lwbVar.emoticons.get(r12));
                                    executeFast.step();
                                    r7 = r7;
                                }
                                z = r7;
                            } else {
                                z = r7;
                                if (kwbVar instanceof mwb) {
                                    mwb mwbVar = (mwb) kwbVar;
                                    String lowerCase2 = mwbVar.keyword.toLowerCase();
                                    int size4 = mwbVar.emoticons.size();
                                    for (?? r11 = z; r11 < size4; r11++) {
                                        executeFast2.requery();
                                        executeFast2.bindString(1, nwbVar.lang_code);
                                        executeFast2.bindString(2, lowerCase2);
                                        executeFast2.bindString(3, mwbVar.emoticons.get(r11));
                                        executeFast2.step();
                                    }
                                }
                            }
                            i22++;
                            r7 = z;
                        }
                        cw6Var4.getMessagesStorage().b.commitTransaction();
                        executeFast.dispose();
                        executeFast2.dispose();
                    }
                    SQLitePreparedStatement executeFast3 = cw6Var4.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_info_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.bindString(1, str4);
                    executeFast3.bindString(2, nwbVar.lang_code);
                    executeFast3.bindInteger(3, nwbVar.version);
                    executeFast3.bindLong(4, System.currentTimeMillis());
                    executeFast3.step();
                    executeFast3.dispose();
                    pm.h3(new ut6(cw6Var4, str4, b5));
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 13:
                ((cw6) obj5).s2((fac) obj4, (String) obj3);
                break;
            case 14:
                cw6 cw6Var5 = (cw6) obj5;
                String str5 = (String) obj4;
                dpd dpdVar = (dpd) obj3;
                cw6Var5.U.put(str5, dpdVar);
                cw6Var5.V.k(dpdVar.set.id, str5);
                cw6Var5.getNotificationCenter().k(64, str5);
                break;
            case 15:
                k37 k37Var = (k37) obj3;
                ua3 ua3Var = ((sx6) obj5).c;
                wd9 g = ((tr5) obj4).g();
                sq sqVar = ua3Var.d;
                e84 e84Var = ua3Var.h;
                e84Var.getClass();
                sqVar.b = vr5.q(g);
                if (!g.isEmpty()) {
                    sqVar.e = (k37) g.get(0);
                    k37Var.getClass();
                    sqVar.f = k37Var;
                }
                if (((k37) sqVar.d) == null) {
                    sqVar.d = sq.h(e84Var, (vr5) sqVar.b, (k37) sqVar.e, (wye) sqVar.a);
                }
                sqVar.v(e84Var.y0());
                break;
            case 16:
                n17 n17Var = (n17) obj5;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj4;
                CountDownLatch countDownLatch = (CountDownLatch) obj3;
                r74 r74Var = n17Var.u;
                if (r74Var != null) {
                    n17Var.t.p0(r74Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    n17Var.h.n0();
                    n17Var.g.T();
                }
                countDownLatch.countDown();
                break;
            case 17:
                k17 k17Var = (k17) obj5;
                l07 l07Var = (l07) obj4;
                KeyEvent keyEvent = (KeyEvent) obj3;
                n17 n17Var2 = k17Var.b;
                if (n17Var2.h(l07Var)) {
                    n17Var2.a(keyEvent, false, false);
                } else {
                    g27 g27Var = n17Var2.h;
                    h27 h27Var = l07Var.a;
                    h27Var.getClass();
                    g27Var.getClass();
                    g27Var.g0(1, new r17(g27Var, (byte) 9), h27Var, true);
                }
                k17Var.a = null;
                break;
            case 18:
                n17 n17Var3 = (n17) obj5;
                m07 m07Var = (m07) obj3;
                if (!n17Var3.i()) {
                    n17Var3.t();
                    z3i.b(n17Var3.t, m07Var);
                    break;
                }
                break;
            case 19:
                Pair pair = (Pair) obj4;
                ((u37) obj5).b.i.H(((Integer) pair.first).intValue(), (k37) pair.second, (ojh) obj3);
                break;
            case 20:
                Pair pair2 = (Pair) obj4;
                ((u37) obj5).b.i.a(((Integer) pair2.first).intValue(), (k37) pair2.second, (Exception) obj3);
                break;
            case 21:
                d57 d57Var = (d57) obj5;
                String str6 = (String) obj4;
                TLObject tLObject5 = (TLObject) obj3;
                d57Var.I0 = 0;
                if (str6.equals(d57Var.H0) && (tLObject5 instanceof lpd)) {
                    lpd lpdVar = (lpd) tLObject5;
                    ArrayList arrayList9 = d57Var.E0;
                    int size5 = arrayList9 != null ? arrayList9.size() : 0;
                    d57Var.F("sticker_search_".concat(str6), lpdVar.stickers);
                    ArrayList arrayList10 = d57Var.E0;
                    int size6 = arrayList10 != null ? arrayList10.size() : 0;
                    if (!d57Var.s0 && (arrayList = d57Var.E0) != null && !arrayList.isEmpty()) {
                        d57Var.H();
                        d57Var.Z.T(d57Var.K() > 0);
                        d57Var.s0 = true;
                    }
                    if (size5 != size6) {
                        d57Var.f();
                        break;
                    }
                }
                break;
            case 22:
                d57 d57Var2 = (d57) obj5;
                d57Var2.t0 = null;
                d57Var2.W((bm6) obj3, (ArrayList) obj4, true);
                break;
            case 23:
                a97 a97Var = (a97) obj5;
                jxb jxbVar5 = (jxb) obj4;
                TLObject tLObject6 = (TLObject) obj3;
                wue wueVar = a97Var.c;
                TextView textView = a97Var.f;
                TextView textView2 = a97Var.e;
                if (jxbVar5 != null) {
                    if ("USER_PRIVACY_RESTRICTED".equals(jxbVar5.text)) {
                        textView2.setText(rf6.M0(2131746724, null));
                        textView.setVisibility(8);
                    } else if ("YOUR_PRIVACY_RESTRICTED".equals(jxbVar5.text)) {
                        a97Var.I = true;
                        textView2.setText(rf6.M0(2131746728, null));
                        textView.setText(rf6.M0(2131746726, null));
                    } else {
                        textView2.setText(rf6.N0("UnknownError"));
                        textView.setVisibility(8);
                        new j41(w21.a(a97Var.getContext()), wueVar).f0(jxbVar5, false);
                    }
                } else if (tLObject6 instanceof ujc) {
                    long j2 = ((ujc) tLObject6).date * 1000;
                    try {
                        Calendar calendar = Calendar.getInstance();
                        int i23 = calendar.get(6);
                        int i24 = calendar.get(1);
                        calendar.setTimeInMillis(j2);
                        int i25 = calendar.get(6);
                        int i26 = calendar.get(1);
                        str = (i25 == i23 && i24 == i26) ? rf6.a0(null, null, 2131746725, rf6.D0().o0().format(new Date(j2))) : (i25 + 1 == i23 && i24 == i26) ? rf6.a0(null, null, 2131746723, rf6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? rf6.a0(null, null, 2131746727, rf6.D0().p0().format(new Date(j2)), rf6.D0().o0().format(new Date(j2))) : rf6.a0(null, null, 2131746727, rf6.D0().B0().format(new Date(j2)), rf6.D0().o0().format(new Date(j2)));
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                        str = "LOC_ERR";
                    }
                    textView2.setText(str);
                    textView.setVisibility(8);
                }
                ViewPropertyAnimator alpha = a97Var.d.animate().alpha(1.0f);
                t43 t43Var = t43.h;
                qp8.u(alpha, t43Var, 320L);
                a97Var.h.animate().alpha(0.0f).setInterpolator(t43Var).setDuration(320L).start();
                if (a97Var.I) {
                    int i27 = ave.c6;
                    rq9 W = ave.W(ave.u0(i27, wueVar), 6, 0);
                    xve M = bwe.M(i27);
                    a97Var.setBackground(W);
                    bwe.j(a97Var, W, null, M, wueVar);
                    a97Var.setOnClickListener(new ln6(a97Var, (byte) 3));
                    break;
                } else {
                    a97Var.setBackground(null);
                    a97Var.setOnClickListener(null);
                    break;
                }
            case 24:
                a();
                break;
            case 25:
                b();
                break;
            case 26:
                ((gg7) obj5).getNotificationCenter().k(ws7.O2, (zue) obj4, (yue) obj3);
                break;
            case 27:
                bf[] bfVarArr = (bf[]) obj5;
                boolean[] zArr = (boolean[]) obj4;
                e eVar3 = (e) obj3;
                bf bfVar3 = bfVarArr[0];
                if (bfVar3 != null) {
                    bfVar3.setOnCancelListener(new vo1(zArr, b5));
                    eVar3.showDialog(bfVarArr[0]);
                    break;
                }
                break;
            case 28:
                c();
                break;
            default:
                ((gg7) obj5).getConnectionsManager().sendRequest((g2e) obj4, (wc7) obj3);
                break;
        }
    }
}
