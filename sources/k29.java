// default package

import android.graphics.Point;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k29 implements b8f, c8f {
    public final /* synthetic */ q29 a;

    public /* synthetic */ k29(q29 q29Var) {
        this.a = q29Var;
    }

    @Override // c8f
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        q29 q29Var;
        dmc dmcVar;
        p45 p45Var;
        final q29 q29Var2;
        final dmc dmcVar2;
        p45 p45Var2;
        boolean z2;
        String str;
        int i;
        int i2;
        String str2;
        int i3;
        int i4;
        String M0;
        int i5;
        p45 p45Var3;
        int i6;
        boolean z3;
        dmc dmcVar3;
        q29 q29Var3 = this.a;
        int i7 = q29Var3.b;
        loa loaVar = q29Var3.a;
        boolean z4 = false;
        int i8 = 0;
        if (q29Var3.e != null) {
            if (view instanceof p45) {
                Object obj = d3fVar.H;
                if (obj instanceof dmc) {
                    p45 p45Var4 = (p45) view;
                    dmc dmcVar4 = (dmc) obj;
                    e eVar = loaVar.a;
                    e5b e5bVar = loaVar.e;
                    g16 L = g16.L(eVar, view);
                    loaVar.N = L;
                    byte b = 3;
                    if (e5bVar.h()) {
                        if (!q29Var3.d) {
                            e5bVar.d().size();
                        }
                        g16 M = L.M();
                        M.b(R.drawable.ic_ab_back, ki6.M0(2131753710, null), new dp1(L, b), false);
                        M.k();
                        bm3 bm3Var = new bm3(q29Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout = new LinearLayout(q29Var3.getContext());
                        bm3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z5 = true;
                        M.r(bm3Var, nqh.o(-1, -2));
                        if (e5bVar.d().size() + 1 < gj7.w1(i7).r4.F.f()) {
                            a8 a8Var = new a8(0, q29Var3.c, q29Var3.getContext(), false, false);
                            a8Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
                            int i9 = aje.y8;
                            a8Var.c(i9, aje.z8);
                            a8Var.i(0.12f, i9);
                            a8Var.k(ki6.M0(2131749976, null), R.drawable.menu_folder_add, null);
                            a8Var.setOnClickListener(new k35(q29Var3, L, dmcVar4, (byte) 17));
                            linearLayout.addView(a8Var, nqh.o(-1, -2));
                        }
                        ArrayList d = e5bVar.d();
                        int size = d.size();
                        int i10 = 0;
                        LinearLayout linearLayout2 = linearLayout;
                        while (i10 < size) {
                            int i11 = i10 + 1;
                            iqc iqcVar = (iqc) d.get(i10);
                            ArrayList arrayList = e5bVar.e(iqcVar.collection_id).l;
                            int size2 = arrayList.size();
                            while (true) {
                                if (i8 >= size2) {
                                    p45Var3 = p45Var4;
                                    i6 = size;
                                    z3 = false;
                                    break;
                                }
                                Object obj2 = arrayList.get(i8);
                                i8++;
                                p45Var3 = p45Var4;
                                if (o5b.h((dmc) obj2, dmcVar4)) {
                                    i6 = size;
                                    z3 = z5;
                                    break;
                                }
                                p45Var4 = p45Var3;
                            }
                            a8 a8Var2 = new a8(2, q29Var3.c, q29Var3.getContext(), false, false);
                            a8Var2.setChecked(z3);
                            q29 q29Var4 = q29Var3;
                            a8Var2.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
                            int i12 = aje.y8;
                            a8Var2.c(i12, aje.z8);
                            a8Var2.i(0.12f, i12);
                            if (iqcVar.icon != null) {
                                o29 o29Var = new o29(3, i7, iqcVar.icon);
                                ImageView imageView = a8Var2.getImageView();
                                dmcVar3 = dmcVar4;
                                imageView.addOnAttachStateChangeListener(new ge(o29Var, z5 ? (byte) 1 : (byte) 0));
                                a8Var2.k(iqcVar.title, 0, o29Var);
                            } else {
                                dmcVar3 = dmcVar4;
                                a8Var2.k(iqcVar.title, R.drawable.msg_folders, null);
                            }
                            ArrayList arrayList2 = d;
                            int i13 = i6;
                            LinearLayout linearLayout3 = linearLayout2;
                            dmc dmcVar5 = dmcVar3;
                            a8Var2.setOnClickListener(new jb7(q29Var4, z3, iqcVar, dmcVar5, L, (byte) 1));
                            linearLayout3.addView(a8Var2, nqh.o(-1, -2));
                            q29Var3 = q29Var4;
                            dmcVar4 = dmcVar5;
                            d = arrayList2;
                            i10 = i11;
                            size = i13;
                            z5 = true;
                            i8 = 0;
                            linearLayout2 = linearLayout3;
                            p45Var4 = p45Var3;
                        }
                        q29Var = q29Var3;
                        dmcVar = dmcVar4;
                        p45Var = p45Var4;
                        L.b(R.drawable.msg_addfolder, ki6.M0(2131750275, null), new d30(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        q29Var = q29Var3;
                        dmcVar = dmcVar4;
                        p45Var = p45Var4;
                    }
                    if (dmcVar.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (!loaVar.c() || q29Var.d || (dmcVar.unsaved && dmcVar.pinned_to_top)) {
                            q29Var2 = q29Var;
                            dmcVar2 = dmcVar;
                            p45Var2 = p45Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (loaVar.c() && q29Var2.d) {
                                L.b(R.drawable.tabs_reorder, ki6.M0(2131749910, null), new h29(q29Var2, z2 ? (byte) 1 : (byte) 0), false);
                            }
                        } else {
                            if (dmcVar.pinned_to_top) {
                                str = null;
                                M0 = ki6.M0(2131749750, null);
                                i5 = R.drawable.msg_unpin;
                            } else {
                                str = null;
                                M0 = ki6.M0(2131749955, null);
                                i5 = R.drawable.msg_pin;
                            }
                            q29 q29Var5 = q29Var;
                            int i14 = i5;
                            q29Var2 = q29Var5;
                            dmcVar2 = dmcVar;
                            p45Var2 = p45Var;
                            z2 = true;
                            L.b(i14, M0, new xx8((Object) q29Var2, (Object) dmcVar2, (Object) p45Var2, (Object) view, (byte) 5), false);
                            L.l(R.drawable.tabs_reorder, ki6.M0(2131749910, str), new h29(q29Var2, (byte) 0), dmcVar2.pinned_to_top);
                        }
                        TL_stars.StarGift starGift = dmcVar2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = gj7.w1(i7).S2 + "/nft/" + dmcVar2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (c3b.G1(i7, fj3.n(tL_starGiftUnique.owner_id))) {
                            if (c3b.I1(i7, tL_starGiftUnique)) {
                                i3 = R.drawable.menu_takeoff;
                                i4 = 2131749745;
                            } else {
                                i3 = R.drawable.menu_wear;
                                i4 = 2131749708;
                            }
                            final byte b2 = 0;
                            L.b(i3, ki6.M0(i4, str), new Runnable() { // from class: i29
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    dmc dmcVar6 = dmcVar2;
                                    switch (b3) {
                                        case 0:
                                            q29 q29Var6 = q29Var2;
                                            p29 p29Var = new p29(q29Var6, q29Var6.getContext(), q29Var6.b, q29Var6.a.c, q29Var6.c, (byte) 0);
                                            p29Var.m2(dmcVar6, null);
                                            p29Var.E2(false);
                                            break;
                                        case 1:
                                            q29 q29Var7 = q29Var2;
                                            p29 p29Var2 = new p29(q29Var7, q29Var7.getContext(), q29Var7.b, q29Var7.a.c, q29Var7.c, (byte) 1);
                                            p29Var2.m2(dmcVar6, null);
                                            p29Var2.N1();
                                            break;
                                        default:
                                            q29 q29Var8 = q29Var2;
                                            p29 p29Var3 = new p29(q29Var8, q29Var8.getContext(), q29Var8.b, q29Var8.a.c, q29Var8.c, (byte) 2);
                                            p29Var3.m2(dmcVar6, null);
                                            p29Var3.a2();
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.l(R.drawable.msg_link2, ki6.M0(2131751685, str), new fw8(q29Var2, str2, (byte) 21), str2 != null ? z2 ? 1 : 0 : false);
                        boolean z6 = str2 != null ? z2 ? 1 : 0 : false;
                        String M02 = ki6.M0(2131745015, str);
                        final byte b3 = z2 ? (byte) 1 : (byte) 0;
                        L.l(R.drawable.msg_share, M02, new Runnable() { // from class: i29
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                dmc dmcVar6 = dmcVar2;
                                switch (b32) {
                                    case 0:
                                        q29 q29Var6 = q29Var2;
                                        p29 p29Var = new p29(q29Var6, q29Var6.getContext(), q29Var6.b, q29Var6.a.c, q29Var6.c, (byte) 0);
                                        p29Var.m2(dmcVar6, null);
                                        p29Var.E2(false);
                                        break;
                                    case 1:
                                        q29 q29Var7 = q29Var2;
                                        p29 p29Var2 = new p29(q29Var7, q29Var7.getContext(), q29Var7.b, q29Var7.a.c, q29Var7.c, (byte) 1);
                                        p29Var2.m2(dmcVar6, null);
                                        p29Var2.N1();
                                        break;
                                    default:
                                        q29 q29Var8 = q29Var2;
                                        p29 p29Var3 = new p29(q29Var8, q29Var8.getContext(), q29Var8.b, q29Var8.a.c, q29Var8.c, (byte) 2);
                                        p29Var3.m2(dmcVar6, null);
                                        p29Var3.a2();
                                        break;
                                }
                            }
                        }, z6);
                    } else {
                        q29Var2 = q29Var;
                        dmcVar2 = dmcVar;
                        p45Var2 = p45Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (loaVar.c() && q29Var2.d) {
                            L.b(R.drawable.tabs_reorder, ki6.M0(2131749910, null), new h29(q29Var2, (byte) 3), false);
                        }
                    }
                    if (c3b.G1(i7, loaVar.c)) {
                        if (dmcVar2.unsaved) {
                            i = R.drawable.msg_message;
                            i2 = 2131749847;
                        } else {
                            i = R.drawable.menu_hide_gift;
                            i2 = 2131750065;
                        }
                        z = false;
                        L.b(i, ki6.M0(i2, str), new o28((Object) q29Var2, (Object) dmcVar2, (Object) p45Var2, (byte) 27), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = dmcVar2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        final byte b4 = 2;
                        L.l(R.drawable.menu_transfer, ki6.M0(2131749784, str), new Runnable() { // from class: i29
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b4;
                                dmc dmcVar6 = dmcVar2;
                                switch (b32) {
                                    case 0:
                                        q29 q29Var6 = q29Var2;
                                        p29 p29Var = new p29(q29Var6, q29Var6.getContext(), q29Var6.b, q29Var6.a.c, q29Var6.c, (byte) 0);
                                        p29Var.m2(dmcVar6, null);
                                        p29Var.E2(false);
                                        break;
                                    case 1:
                                        q29 q29Var7 = q29Var2;
                                        p29 p29Var2 = new p29(q29Var7, q29Var7.getContext(), q29Var7.b, q29Var7.a.c, q29Var7.c, (byte) 1);
                                        p29Var2.m2(dmcVar6, null);
                                        p29Var2.N1();
                                        break;
                                    default:
                                        q29 q29Var8 = q29Var2;
                                        p29 p29Var3 = new p29(q29Var8, q29Var8.getContext(), q29Var8.b, q29Var8.a.c, q29Var8.c, (byte) 2);
                                        p29Var3.m2(dmcVar6, null);
                                        p29Var3.a2();
                                        break;
                                }
                            }
                        }, fj3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == b6f.h(i7).e() ? z2 : z);
                    }
                    if (e5bVar.h() && q29Var2.d) {
                        L.b(R.drawable.msg_removefolder, ki6.M0(2131749916, str), new o28((Object) q29Var2, (Object) dmcVar2, (Object) L, (byte) 28), z2);
                        L.H();
                        L.u();
                    }
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = z2;
                        L.v = z2;
                        L.S = z2;
                        Point point = nm.q;
                        int min = Math.min(point.x, point.y);
                        L.U = min - nm.M(32.0f);
                        L.V = (int) (min * 0.6f);
                        L.g0 = z2;
                        L.o0 = z2;
                        L.c0();
                        p45Var2.H.getImageReceiver().u0(z2);
                        z4 = z2;
                    }
                    z4 = z;
                }
            }
            z = false;
            z4 = z;
        }
        return Boolean.valueOf(z4);
    }

    @Override // b8f
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        d3f d3fVar = (d3f) obj;
        q29 q29Var = this.a;
        loa loaVar = q29Var.a;
        int i = q29Var.b;
        if (q29Var.e != null) {
            Object obj3 = d3fVar.H;
            if (obj3 instanceof dmc) {
                dmc dmcVar = (dmc) obj3;
                if (!q29Var.h) {
                    c3b c3bVar = new c3b(q29Var.getContext(), q29Var.b, loaVar.c, q29Var.c, null);
                    c3bVar.o3 = new h29(q29Var, (byte) 2);
                    c3bVar.O2 = new ed8((Object) q29Var, (Object) dmcVar, (byte) 19);
                    c3bVar.m2(dmcVar, q29Var.e);
                    c3bVar.show();
                    return;
                }
                if (q29Var.d || !(dmcVar.gift instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                boolean z = dmcVar.pinned_to_top;
                boolean z2 = !z;
                if (!z && dmcVar.unsaved) {
                    dmcVar.unsaved = false;
                    v6e v6eVar = new v6e();
                    v6eVar.stargift = q29Var.e.h(dmcVar);
                    v6eVar.unsave = dmcVar.unsaved;
                    ConnectionsManager.getInstance(i).sendRequest(v6eVar, null, 64);
                }
                if (q29Var.e.r(dmcVar, z2, true)) {
                    u41.b0(loaVar.a).Q(R.raw.chats_infotip, 36, ki6.H(',', "GiftsPinLimit", gj7.w1(i).r4.Z1.f())).j();
                }
                if (z) {
                    return;
                }
                q29Var.f.B0(0);
            }
        }
    }
}
