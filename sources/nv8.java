// default package

import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nv8 implements vjf, wjf {
    public final /* synthetic */ uv8 a;

    public /* synthetic */ nv8(uv8 uv8Var) {
        this.a = uv8Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [org.telegram.messenger.ImageReceiver] */
    /* JADX WARN: Type inference failed for: r0v69, types: [uv5] */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, uv5] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.View, android.widget.ScrollView, gj3] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v3, types: [boolean, byte] */
    @Override // wjf
    public final Boolean f(zef zefVar, View view, Integer num, Float f, Float f2) {
        ?? r6;
        uv8 uv8Var;
        btc btcVar;
        b05 b05Var;
        final uv8 uv8Var2;
        final btc btcVar2;
        b05 b05Var2;
        ?? r9;
        String str;
        byte b;
        int i;
        int i2;
        boolean z;
        String str2;
        int i3;
        int i4;
        String M0;
        int i5;
        b05 b05Var3;
        int i6;
        boolean z2;
        btc btcVar3;
        uv8 uv8Var3 = this.a;
        int i7 = uv8Var3.b;
        cfa cfaVar = uv8Var3.a;
        boolean z3 = false;
        int i8 = 0;
        if (uv8Var3.e != null) {
            if (view instanceof b05) {
                Object obj = zefVar.H;
                if (obj instanceof btc) {
                    b05 b05Var4 = (b05) view;
                    btc btcVar4 = (btc) obj;
                    e eVar = cfaVar.a;
                    dva dvaVar = cfaVar.e;
                    ?? L = uv5.L(eVar, view);
                    cfaVar.N = L;
                    byte b2 = 3;
                    if (dvaVar.h()) {
                        if (!uv8Var3.d) {
                            dvaVar.d().size();
                        }
                        ?? M = L.M();
                        M.b(R.drawable.ic_ab_back, md6.M0(2131753710, null), new io1(L, b2), false);
                        M.k();
                        ?? gj3Var = new gj3(uv8Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout = new LinearLayout(uv8Var3.getContext());
                        gj3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z4 = true;
                        M.r(gj3Var, f2i.o(-1, -2));
                        if (dvaVar.d().size() + 1 < rd7.w1(i7).r4.G.f()) {
                            c8 c8Var = new c8(0, uv8Var3.c, uv8Var3.getContext(), false, false);
                            c8Var.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
                            int i9 = eve.y8;
                            c8Var.c(i9, eve.z8);
                            c8Var.i(0.12f, i9);
                            c8Var.k(md6.M0(2131749976, null), R.drawable.menu_folder_add, null);
                            c8Var.setOnClickListener(new zy4(uv8Var3, L, btcVar4, (byte) 17));
                            linearLayout.addView(c8Var, f2i.o(-1, -2));
                        }
                        ArrayList d = dvaVar.d();
                        int size = d.size();
                        int i10 = 0;
                        LinearLayout linearLayout2 = linearLayout;
                        while (i10 < size) {
                            int i11 = i10 + 1;
                            hxc hxcVar = (hxc) d.get(i10);
                            ArrayList arrayList = dvaVar.e(hxcVar.collection_id).l;
                            int size2 = arrayList.size();
                            while (true) {
                                if (i8 >= size2) {
                                    b05Var3 = b05Var4;
                                    i6 = size;
                                    z2 = false;
                                    break;
                                }
                                Object obj2 = arrayList.get(i8);
                                i8++;
                                b05Var3 = b05Var4;
                                if (nva.h((btc) obj2, btcVar4)) {
                                    i6 = size;
                                    z2 = z4;
                                    break;
                                }
                                b05Var4 = b05Var3;
                            }
                            c8 c8Var2 = new c8(2, uv8Var3.c, uv8Var3.getContext(), false, false);
                            c8Var2.setChecked(z2);
                            uv8 uv8Var4 = uv8Var3;
                            byte b3 = 0;
                            c8Var2.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
                            int i12 = eve.y8;
                            c8Var2.c(i12, eve.z8);
                            c8Var2.i(0.12f, i12);
                            if (hxcVar.icon != null) {
                                btcVar3 = btcVar4;
                                sv8 sv8Var = new sv8(3, i7, hxcVar.icon, b3);
                                c8Var2.getImageView().addOnAttachStateChangeListener(new ie(sv8Var, z4 ? (byte) 1 : (byte) 0));
                                c8Var2.k(hxcVar.title, 0, sv8Var);
                            } else {
                                btcVar3 = btcVar4;
                                c8Var2.k(hxcVar.title, R.drawable.msg_folders, null);
                            }
                            ArrayList arrayList2 = d;
                            int i13 = i6;
                            LinearLayout linearLayout3 = linearLayout2;
                            btc btcVar5 = btcVar3;
                            c8Var2.setOnClickListener(new z57(uv8Var4, z2, hxcVar, btcVar5, L, (byte) 1));
                            linearLayout3.addView(c8Var2, f2i.o(-1, -2));
                            uv8Var3 = uv8Var4;
                            btcVar4 = btcVar5;
                            d = arrayList2;
                            i10 = i11;
                            size = i13;
                            z4 = true;
                            i8 = 0;
                            linearLayout2 = linearLayout3;
                            b05Var4 = b05Var3;
                        }
                        uv8Var = uv8Var3;
                        btcVar = btcVar4;
                        b05Var = b05Var4;
                        L.b(R.drawable.msg_addfolder, md6.M0(2131750275, null), new x20(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        uv8Var = uv8Var3;
                        btcVar = btcVar4;
                        b05Var = b05Var4;
                    }
                    if (btcVar.gift instanceof kxc) {
                        if (!cfaVar.c() || uv8Var.d || (btcVar.unsaved && btcVar.pinned_to_top)) {
                            uv8Var2 = uv8Var;
                            btcVar2 = btcVar;
                            b05Var2 = b05Var;
                            z = true;
                            z = true;
                            z = true;
                            str = null;
                            if (cfaVar.c() && uv8Var2.d) {
                                L.b(R.drawable.tabs_reorder, md6.M0(2131749910, null), new kv8(uv8Var2, z ? (byte) 1 : (byte) 0), false);
                            }
                        } else {
                            if (btcVar.pinned_to_top) {
                                str = null;
                                M0 = md6.M0(2131749750, null);
                                i5 = R.drawable.msg_unpin;
                            } else {
                                str = null;
                                M0 = md6.M0(2131749955, null);
                                i5 = R.drawable.msg_pin;
                            }
                            uv8 uv8Var5 = uv8Var;
                            int i14 = i5;
                            uv8Var2 = uv8Var5;
                            btcVar2 = btcVar;
                            b05Var2 = b05Var;
                            z = true;
                            L.b(i14, M0, new mr8((Object) uv8Var2, (Object) btcVar2, (Object) b05Var2, (Object) view, (byte) 6), false);
                            L.l(R.drawable.tabs_reorder, md6.M0(2131749910, str), new kv8(uv8Var2, (byte) 0), btcVar2.pinned_to_top);
                        }
                        cwc cwcVar = btcVar2.gift;
                        kxc kxcVar = (kxc) cwcVar;
                        if (TextUtils.isEmpty(cwcVar.slug)) {
                            str2 = str;
                        } else {
                            str2 = rd7.w1(i7).S2 + "/nft/" + btcVar2.gift.slug;
                        }
                        if (bta.H1(i7, pth.n(kxcVar.owner_id))) {
                            if (bta.J1(i7, kxcVar)) {
                                i3 = R.drawable.menu_takeoff;
                                i4 = 2131749745;
                            } else {
                                i3 = R.drawable.menu_wear;
                                i4 = 2131749708;
                            }
                            final byte b4 = 0;
                            L.b(i3, md6.M0(i4, str), new Runnable() { // from class: lv8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    btc btcVar6 = btcVar2;
                                    switch (b5) {
                                        case 0:
                                            uv8 uv8Var6 = uv8Var2;
                                            tv8 tv8Var = new tv8(uv8Var6, uv8Var6.getContext(), uv8Var6.b, uv8Var6.a.c, uv8Var6.c, (byte) 0);
                                            tv8Var.n2(btcVar6, null);
                                            tv8Var.F2(false);
                                            break;
                                        case 1:
                                            uv8 uv8Var7 = uv8Var2;
                                            tv8 tv8Var2 = new tv8(uv8Var7, uv8Var7.getContext(), uv8Var7.b, uv8Var7.a.c, uv8Var7.c, (byte) 1);
                                            tv8Var2.n2(btcVar6, null);
                                            tv8Var2.O1();
                                            break;
                                        default:
                                            uv8 uv8Var8 = uv8Var2;
                                            tv8 tv8Var3 = new tv8(uv8Var8, uv8Var8.getContext(), uv8Var8.b, uv8Var8.a.c, uv8Var8.c, (byte) 2);
                                            tv8Var3.n2(btcVar6, null);
                                            tv8Var3.b2();
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.l(R.drawable.msg_link2, md6.M0(2131751685, str), new xo8(uv8Var2, str2, (byte) 26), str2 != null ? z ? 1 : 0 : false);
                        boolean z5 = str2 != null ? z ? 1 : 0 : false;
                        String M02 = md6.M0(2131744982, str);
                        final byte b5 = z ? (byte) 1 : (byte) 0;
                        L.l(R.drawable.msg_share, M02, new Runnable() { // from class: lv8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                btc btcVar6 = btcVar2;
                                switch (b52) {
                                    case 0:
                                        uv8 uv8Var6 = uv8Var2;
                                        tv8 tv8Var = new tv8(uv8Var6, uv8Var6.getContext(), uv8Var6.b, uv8Var6.a.c, uv8Var6.c, (byte) 0);
                                        tv8Var.n2(btcVar6, null);
                                        tv8Var.F2(false);
                                        break;
                                    case 1:
                                        uv8 uv8Var7 = uv8Var2;
                                        tv8 tv8Var2 = new tv8(uv8Var7, uv8Var7.getContext(), uv8Var7.b, uv8Var7.a.c, uv8Var7.c, (byte) 1);
                                        tv8Var2.n2(btcVar6, null);
                                        tv8Var2.O1();
                                        break;
                                    default:
                                        uv8 uv8Var8 = uv8Var2;
                                        tv8 tv8Var3 = new tv8(uv8Var8, uv8Var8.getContext(), uv8Var8.b, uv8Var8.a.c, uv8Var8.c, (byte) 2);
                                        tv8Var3.n2(btcVar6, null);
                                        tv8Var3.b2();
                                        break;
                                }
                            }
                        }, z5);
                        r9 = z;
                    } else {
                        uv8Var2 = uv8Var;
                        btcVar2 = btcVar;
                        b05Var2 = b05Var;
                        r9 = 1;
                        r9 = 1;
                        r9 = 1;
                        str = null;
                        if (cfaVar.c() && uv8Var2.d) {
                            L.b(R.drawable.tabs_reorder, md6.M0(2131749910, null), new kv8(uv8Var2, (byte) 3), false);
                        }
                    }
                    if (bta.H1(i7, cfaVar.c)) {
                        if (btcVar2.unsaved) {
                            i = R.drawable.msg_message;
                            i2 = 2131749847;
                        } else {
                            i = R.drawable.menu_hide_gift;
                            i2 = 2131750065;
                        }
                        b = 0;
                        L.b(i, md6.M0(i2, str), new qv8(uv8Var2, btcVar2, b05Var2, b), false);
                    } else {
                        b = 0;
                    }
                    cwc cwcVar2 = btcVar2.gift;
                    if (cwcVar2 instanceof kxc) {
                        final byte b6 = 2;
                        L.l(R.drawable.menu_transfer, md6.M0(2131749784, str), new Runnable() { // from class: lv8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b6;
                                btc btcVar6 = btcVar2;
                                switch (b52) {
                                    case 0:
                                        uv8 uv8Var6 = uv8Var2;
                                        tv8 tv8Var = new tv8(uv8Var6, uv8Var6.getContext(), uv8Var6.b, uv8Var6.a.c, uv8Var6.c, (byte) 0);
                                        tv8Var.n2(btcVar6, null);
                                        tv8Var.F2(false);
                                        break;
                                    case 1:
                                        uv8 uv8Var7 = uv8Var2;
                                        tv8 tv8Var2 = new tv8(uv8Var7, uv8Var7.getContext(), uv8Var7.b, uv8Var7.a.c, uv8Var7.c, (byte) 1);
                                        tv8Var2.n2(btcVar6, null);
                                        tv8Var2.O1();
                                        break;
                                    default:
                                        uv8 uv8Var8 = uv8Var2;
                                        tv8 tv8Var3 = new tv8(uv8Var8, uv8Var8.getContext(), uv8Var8.b, uv8Var8.a.c, uv8Var8.c, (byte) 2);
                                        tv8Var3.n2(btcVar6, null);
                                        tv8Var3.b2();
                                        break;
                                }
                            }
                        }, pth.n(((kxc) cwcVar2).owner_id) == yhf.h(i7).e() ? r9 : b == true ? 1 : 0);
                    }
                    if (dvaVar.h() && uv8Var2.d) {
                        L.b(R.drawable.msg_removefolder, md6.M0(2131749916, str), new qv8(uv8Var2, btcVar2, L, r9), r9);
                        L.H();
                        L.u();
                    }
                    r6 = b;
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = r9;
                        L.v = r9;
                        L.S = r9;
                        Point point = pm.q;
                        int min = Math.min(point.x, point.y);
                        L.U = min - pm.M(32.0f);
                        L.V = (int) (min * 0.6f);
                        L.g0 = r9;
                        L.o0 = r9;
                        L.c0();
                        b05Var2.H.getImageReceiver().u0(r9);
                        z3 = r9;
                    }
                    z3 = r6;
                }
            }
            r6 = 0;
            z3 = r6;
        }
        return Boolean.valueOf(z3);
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        zef zefVar = (zef) obj;
        uv8 uv8Var = this.a;
        cfa cfaVar = uv8Var.a;
        int i = uv8Var.b;
        if (uv8Var.e != null) {
            Object obj3 = zefVar.H;
            if (obj3 instanceof btc) {
                btc btcVar = (btc) obj3;
                if (!uv8Var.h) {
                    bta btaVar = new bta(uv8Var.getContext(), uv8Var.b, cfaVar.c, uv8Var.c, null);
                    btaVar.o3 = new kv8(uv8Var, (byte) 2);
                    btaVar.O2 = new n78((Object) uv8Var, (Object) btcVar, (byte) 19);
                    btaVar.n2(btcVar, uv8Var.e);
                    btaVar.show();
                    return;
                }
                if (uv8Var.d || !(btcVar.gift instanceof kxc)) {
                    return;
                }
                boolean z = btcVar.pinned_to_top;
                boolean z2 = !z;
                if (!z && btcVar.unsaved) {
                    btcVar.unsaved = false;
                    bje bjeVar = new bje();
                    bjeVar.stargift = uv8Var.e.h(btcVar);
                    bjeVar.unsave = btcVar.unsaved;
                    ConnectionsManager.getInstance(i).sendRequest(bjeVar, null, 64);
                }
                if (uv8Var.e.r(btcVar, z2, true)) {
                    d41.b0(cfaVar.a).Q(R.raw.chats_infotip, 36, md6.H(',', "GiftsPinLimit", rd7.w1(i).r4.b2.f())).j();
                }
                if (z) {
                    return;
                }
                uv8Var.f.B0(0);
            }
        }
    }
}
