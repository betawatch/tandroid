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
import org.telegram.tlgen.TLMethod_payments_saveStarGift;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ia9 implements axc, bxc {
    public final /* synthetic */ pa9 a;

    public /* synthetic */ ia9(pa9 pa9Var) {
        this.a = pa9Var;
    }

    @Override // bxc
    public final Boolean e(yrc yrcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        pa9 pa9Var;
        TL_stars.SavedStarGift savedStarGift;
        u85 u85Var;
        final pa9 pa9Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        u85 u85Var2;
        boolean z2;
        String str;
        int i;
        int i2;
        String str2;
        int i3;
        int i4;
        String M0;
        int i5;
        u85 u85Var3;
        int i6;
        boolean z3;
        TL_stars.SavedStarGift savedStarGift3;
        pa9 pa9Var3 = this.a;
        int i7 = pa9Var3.b;
        dya dyaVar = pa9Var3.a;
        boolean z4 = false;
        int i8 = 0;
        if (pa9Var3.e != null) {
            if (view instanceof u85) {
                Object obj = yrcVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    u85 u85Var4 = (u85) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = dyaVar.a;
                    pfb pfbVar = dyaVar.e;
                    d76 L = d76.L(eVar, view);
                    dyaVar.N = L;
                    byte b = 3;
                    if (pfbVar.h()) {
                        if (!pa9Var3.d) {
                            pfbVar.d().size();
                        }
                        d76 M = L.M();
                        M.b(R.drawable.ic_ab_back, uo6.M0(2131753710, null), new wq1(L, b), false);
                        M.k();
                        ep3 ep3Var = new ep3(pa9Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout = new LinearLayout(pa9Var3.getContext());
                        ep3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z5 = true;
                        M.r(ep3Var, eff.o(-1, -2));
                        if (pfbVar.d().size() + 1 < cq7.w1(i7).r4.G.f()) {
                            c8 c8Var = new c8(0, pa9Var3.c, pa9Var3.getContext(), false, false);
                            c8Var.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
                            int i9 = d7c.y8;
                            c8Var.c(i9, d7c.z8);
                            c8Var.i(0.12f, i9);
                            c8Var.k(uo6.M0(2131749976, null), R.drawable.menu_folder_add, null);
                            c8Var.setOnClickListener(new o75(pa9Var3, L, savedStarGift4, (byte) 17));
                            linearLayout.addView(c8Var, eff.o(-1, -2));
                        }
                        ArrayList d = pfbVar.d();
                        int size = d.size();
                        int i10 = 0;
                        LinearLayout linearLayout2 = linearLayout;
                        while (i10 < size) {
                            int i11 = i10 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i10);
                            ArrayList arrayList = pfbVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = arrayList.size();
                            while (true) {
                                if (i8 >= size2) {
                                    u85Var3 = u85Var4;
                                    i6 = size;
                                    z3 = false;
                                    break;
                                }
                                Object obj2 = arrayList.get(i8);
                                i8++;
                                u85Var3 = u85Var4;
                                if (zfb.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                    i6 = size;
                                    z3 = z5;
                                    break;
                                }
                                u85Var4 = u85Var3;
                            }
                            c8 c8Var2 = new c8(2, pa9Var3.c, pa9Var3.getContext(), false, false);
                            c8Var2.setChecked(z3);
                            pa9 pa9Var4 = pa9Var3;
                            c8Var2.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
                            int i12 = d7c.y8;
                            c8Var2.c(i12, d7c.z8);
                            c8Var2.i(0.12f, i12);
                            if (tL_starGiftCollection.icon != null) {
                                na9 na9Var = new na9(3, i7, tL_starGiftCollection.icon);
                                ImageView imageView = c8Var2.getImageView();
                                savedStarGift3 = savedStarGift4;
                                imageView.addOnAttachStateChangeListener(new ke(na9Var, z5 ? (byte) 1 : (byte) 0));
                                c8Var2.k(tL_starGiftCollection.title, 0, na9Var);
                            } else {
                                savedStarGift3 = savedStarGift4;
                                c8Var2.k(tL_starGiftCollection.title, R.drawable.msg_folders, null);
                            }
                            ArrayList arrayList2 = d;
                            int i13 = i6;
                            LinearLayout linearLayout3 = linearLayout2;
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            c8Var2.setOnClickListener(new ei7(pa9Var4, z3, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout3.addView(c8Var2, eff.o(-1, -2));
                            pa9Var3 = pa9Var4;
                            savedStarGift4 = savedStarGift5;
                            d = arrayList2;
                            i10 = i11;
                            size = i13;
                            z5 = true;
                            i8 = 0;
                            linearLayout2 = linearLayout3;
                            u85Var4 = u85Var3;
                        }
                        pa9Var = pa9Var3;
                        savedStarGift = savedStarGift4;
                        u85Var = u85Var4;
                        L.b(R.drawable.msg_addfolder, uo6.M0(2131750275, null), new u30(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        pa9Var = pa9Var3;
                        savedStarGift = savedStarGift4;
                        u85Var = u85Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (!dyaVar.c() || pa9Var.d || (savedStarGift.unsaved && savedStarGift.pinned_to_top)) {
                            pa9Var2 = pa9Var;
                            savedStarGift2 = savedStarGift;
                            u85Var2 = u85Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (dyaVar.c() && pa9Var2.d) {
                                L.b(R.drawable.tabs_reorder, uo6.M0(2131749910, null), new fa9(pa9Var2, z2 ? (byte) 1 : (byte) 0), false);
                            }
                        } else {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = uo6.M0(2131749750, null);
                                i5 = R.drawable.msg_unpin;
                            } else {
                                str = null;
                                M0 = uo6.M0(2131749955, null);
                                i5 = R.drawable.msg_pin;
                            }
                            pa9 pa9Var5 = pa9Var;
                            int i14 = i5;
                            pa9Var2 = pa9Var5;
                            savedStarGift2 = savedStarGift;
                            u85Var2 = u85Var;
                            z2 = true;
                            L.b(i14, M0, new r59((Object) pa9Var2, (Object) savedStarGift2, (Object) u85Var2, (Object) view, (byte) 5), false);
                            L.l(R.drawable.tabs_reorder, uo6.M0(2131749910, str), new fa9(pa9Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = cq7.w1(i7).S2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (ndb.G1(i7, im3.n(tL_starGiftUnique.owner_id))) {
                            if (ndb.I1(i7, tL_starGiftUnique)) {
                                i3 = R.drawable.menu_takeoff;
                                i4 = 2131749745;
                            } else {
                                i3 = R.drawable.menu_wear;
                                i4 = 2131749708;
                            }
                            final byte b2 = 0;
                            L.b(i3, uo6.M0(i4, str), new Runnable() { // from class: ga9
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                    switch (b3) {
                                        case 0:
                                            pa9 pa9Var6 = pa9Var2;
                                            oa9 oa9Var = new oa9(pa9Var6, pa9Var6.getContext(), pa9Var6.b, pa9Var6.a.c, pa9Var6.c, (byte) 0);
                                            oa9Var.n2(savedStarGift6, null);
                                            oa9Var.E2(false);
                                            break;
                                        case 1:
                                            pa9 pa9Var7 = pa9Var2;
                                            oa9 oa9Var2 = new oa9(pa9Var7, pa9Var7.getContext(), pa9Var7.b, pa9Var7.a.c, pa9Var7.c, (byte) 1);
                                            oa9Var2.n2(savedStarGift6, null);
                                            oa9Var2.N1();
                                            break;
                                        default:
                                            pa9 pa9Var8 = pa9Var2;
                                            oa9 oa9Var3 = new oa9(pa9Var8, pa9Var8.getContext(), pa9Var8.b, pa9Var8.a.c, pa9Var8.c, (byte) 2);
                                            oa9Var3.n2(savedStarGift6, null);
                                            oa9Var3.a2();
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.l(R.drawable.msg_link2, uo6.M0(2131751685, str), new x39(pa9Var2, str2, (byte) 21), str2 != null ? z2 ? 1 : 0 : false);
                        boolean z6 = str2 != null ? z2 ? 1 : 0 : false;
                        String M02 = uo6.M0(2131745015, str);
                        final byte b3 = z2 ? (byte) 1 : (byte) 0;
                        L.l(R.drawable.msg_share, M02, new Runnable() { // from class: ga9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b32) {
                                    case 0:
                                        pa9 pa9Var6 = pa9Var2;
                                        oa9 oa9Var = new oa9(pa9Var6, pa9Var6.getContext(), pa9Var6.b, pa9Var6.a.c, pa9Var6.c, (byte) 0);
                                        oa9Var.n2(savedStarGift6, null);
                                        oa9Var.E2(false);
                                        break;
                                    case 1:
                                        pa9 pa9Var7 = pa9Var2;
                                        oa9 oa9Var2 = new oa9(pa9Var7, pa9Var7.getContext(), pa9Var7.b, pa9Var7.a.c, pa9Var7.c, (byte) 1);
                                        oa9Var2.n2(savedStarGift6, null);
                                        oa9Var2.N1();
                                        break;
                                    default:
                                        pa9 pa9Var8 = pa9Var2;
                                        oa9 oa9Var3 = new oa9(pa9Var8, pa9Var8.getContext(), pa9Var8.b, pa9Var8.a.c, pa9Var8.c, (byte) 2);
                                        oa9Var3.n2(savedStarGift6, null);
                                        oa9Var3.a2();
                                        break;
                                }
                            }
                        }, z6);
                    } else {
                        pa9Var2 = pa9Var;
                        savedStarGift2 = savedStarGift;
                        u85Var2 = u85Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (dyaVar.c() && pa9Var2.d) {
                            L.b(R.drawable.tabs_reorder, uo6.M0(2131749910, null), new fa9(pa9Var2, (byte) 3), false);
                        }
                    }
                    if (ndb.G1(i7, dyaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = R.drawable.msg_message;
                            i2 = 2131749847;
                        } else {
                            i = R.drawable.menu_hide_gift;
                            i2 = 2131750065;
                        }
                        z = false;
                        L.b(i, uo6.M0(i2, str), new m98((Object) pa9Var2, (Object) savedStarGift2, (Object) u85Var2, (byte) 27), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        final byte b4 = 2;
                        L.l(R.drawable.menu_transfer, uo6.M0(2131749784, str), new Runnable() { // from class: ga9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b4;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b32) {
                                    case 0:
                                        pa9 pa9Var6 = pa9Var2;
                                        oa9 oa9Var = new oa9(pa9Var6, pa9Var6.getContext(), pa9Var6.b, pa9Var6.a.c, pa9Var6.c, (byte) 0);
                                        oa9Var.n2(savedStarGift6, null);
                                        oa9Var.E2(false);
                                        break;
                                    case 1:
                                        pa9 pa9Var7 = pa9Var2;
                                        oa9 oa9Var2 = new oa9(pa9Var7, pa9Var7.getContext(), pa9Var7.b, pa9Var7.a.c, pa9Var7.c, (byte) 1);
                                        oa9Var2.n2(savedStarGift6, null);
                                        oa9Var2.N1();
                                        break;
                                    default:
                                        pa9 pa9Var8 = pa9Var2;
                                        oa9 oa9Var3 = new oa9(pa9Var8, pa9Var8.getContext(), pa9Var8.b, pa9Var8.a.c, pa9Var8.c, (byte) 2);
                                        oa9Var3.n2(savedStarGift6, null);
                                        oa9Var3.a2();
                                        break;
                                }
                            }
                        }, im3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == yuc.h(i7).e() ? z2 : z);
                    }
                    if (pfbVar.h() && pa9Var2.d) {
                        L.b(R.drawable.msg_removefolder, uo6.M0(2131749916, str), new m98((Object) pa9Var2, (Object) savedStarGift2, (Object) L, (byte) 28), z2);
                        L.H();
                        L.u();
                    }
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = z2;
                        L.v = z2;
                        L.S = z2;
                        Point point = cn.q;
                        int min = Math.min(point.x, point.y);
                        L.U = min - cn.M(32.0f);
                        L.V = (int) (min * 0.6f);
                        L.g0 = z2;
                        L.o0 = z2;
                        L.c0();
                        u85Var2.H.getImageReceiver().v0(z2);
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

    @Override // axc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        yrc yrcVar = (yrc) obj;
        pa9 pa9Var = this.a;
        dya dyaVar = pa9Var.a;
        int i = pa9Var.b;
        if (pa9Var.e != null) {
            Object obj3 = yrcVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (!pa9Var.h) {
                    ndb ndbVar = new ndb(pa9Var.getContext(), pa9Var.b, dyaVar.c, pa9Var.c, null);
                    ndbVar.o3 = new fa9(pa9Var, (byte) 2);
                    ndbVar.O2 = new nk8((Object) pa9Var, (Object) savedStarGift, (byte) 18);
                    ndbVar.n2(savedStarGift, pa9Var.e);
                    ndbVar.show();
                    return;
                }
                if (pa9Var.d || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                boolean z = savedStarGift.pinned_to_top;
                boolean z2 = !z;
                if (!z && savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    TLMethod_payments_saveStarGift tLMethod_payments_saveStarGift = new TLMethod_payments_saveStarGift();
                    tLMethod_payments_saveStarGift.stargift = pa9Var.e.h(savedStarGift);
                    tLMethod_payments_saveStarGift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_saveStarGift, null, 64);
                }
                if (pa9Var.e.r(savedStarGift, z2, true)) {
                    b61.b0(dyaVar.a).Q(R.raw.chats_infotip, 36, uo6.H(',', "GiftsPinLimit", cq7.w1(i).r4.Y1.f())).j();
                }
                if (z) {
                    return;
                }
                pa9Var.f.B0(0);
            }
        }
    }
}
