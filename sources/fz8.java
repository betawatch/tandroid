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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fz8 implements oic, pic {
    public final /* synthetic */ kz8 a;

    public /* synthetic */ fz8(kz8 kz8Var) {
        this.a = kz8Var;
    }

    @Override // pic
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        kz8 kz8Var;
        TL_stars.SavedStarGift savedStarGift;
        b15 b15Var;
        final kz8 kz8Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        b15 b15Var2;
        boolean z2;
        String str;
        int i;
        int i2;
        String str2;
        int i3;
        int i4;
        String str3;
        String M0;
        int i5;
        b15 b15Var3;
        boolean z3;
        TL_stars.SavedStarGift savedStarGift3;
        kz8 kz8Var3 = this.a;
        int i6 = kz8Var3.b;
        rla rlaVar = kz8Var3.a;
        boolean z4 = false;
        int i7 = 0;
        if (kz8Var3.e != null) {
            if (view instanceof b15) {
                Object obj = cecVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    b15 b15Var4 = (b15) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = rlaVar.a;
                    s2b s2bVar = rlaVar.e;
                    cy5 L = cy5.L(eVar, view);
                    rlaVar.J = L;
                    byte b = 5;
                    byte b2 = 2;
                    if (s2bVar.h()) {
                        if (!kz8Var3.d) {
                            s2bVar.d().size();
                        }
                        cy5 M = L.M();
                        M.b(R.drawable.ic_ab_back, pf6.M0(2131753741, null), new wo1(L, b2), false);
                        M.k();
                        rk3 rk3Var = new rk3(kz8Var3.getContext(), b);
                        LinearLayout linearLayout = new LinearLayout(kz8Var3.getContext());
                        rk3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z5 = true;
                        M.r(rk3Var, tye.o(-1, -2));
                        if (s2bVar.d().size() + 1 < zg7.s1(i6).l4.z.f()) {
                            a8 a8Var = new a8(0, kz8Var3.c, kz8Var3.getContext(), false, false);
                            a8Var.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
                            int i8 = xtb.E8;
                            a8Var.c(i8, xtb.F8);
                            a8Var.h(0.12f, i8);
                            a8Var.j(pf6.M0(2131750049, null), R.drawable.menu_folder_add, null);
                            a8Var.setOnClickListener(new uz4(kz8Var3, L, savedStarGift4, (byte) 17));
                            linearLayout.addView(a8Var, tye.o(-1, -2));
                        }
                        ArrayList d = s2bVar.d();
                        int size = d.size();
                        int i9 = 0;
                        LinearLayout linearLayout2 = linearLayout;
                        while (i9 < size) {
                            int i10 = i9 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i9);
                            ArrayList arrayList = s2bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = arrayList.size();
                            while (true) {
                                if (i7 >= size2) {
                                    b15Var3 = b15Var4;
                                    z3 = false;
                                    break;
                                }
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                b15Var3 = b15Var4;
                                if (c3b.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                    z3 = z5;
                                    break;
                                }
                                b15Var4 = b15Var3;
                            }
                            a8 a8Var2 = new a8(2, kz8Var3.c, kz8Var3.getContext(), false, false);
                            a8Var2.setChecked(z3);
                            kz8 kz8Var4 = kz8Var3;
                            a8Var2.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
                            int i11 = xtb.E8;
                            a8Var2.c(i11, xtb.F8);
                            a8Var2.h(0.12f, i11);
                            if (tL_starGiftCollection.icon != null) {
                                iz8 iz8Var = new iz8(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = a8Var2.getImageView();
                                savedStarGift3 = savedStarGift4;
                                imageView.addOnAttachStateChangeListener(new ed(iz8Var, z5 ? (byte) 1 : (byte) 0));
                                a8Var2.j(tL_starGiftCollection.title, 0, iz8Var);
                            } else {
                                savedStarGift3 = savedStarGift4;
                                a8Var2.j(tL_starGiftCollection.title, R.drawable.msg_folders, null);
                            }
                            ArrayList arrayList2 = d;
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            boolean z6 = z3;
                            LinearLayout linearLayout3 = linearLayout2;
                            a8Var2.setOnClickListener(new h97(kz8Var4, z6, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout3.addView(a8Var2, tye.o(-1, -2));
                            savedStarGift4 = savedStarGift5;
                            d = arrayList2;
                            size = size;
                            i9 = i10;
                            z5 = true;
                            i7 = 0;
                            kz8Var3 = kz8Var4;
                            linearLayout2 = linearLayout3;
                            b15Var4 = b15Var3;
                        }
                        kz8Var = kz8Var3;
                        savedStarGift = savedStarGift4;
                        b15Var = b15Var4;
                        L.b(R.drawable.msg_addfolder, pf6.M0(2131750348, null), new z10(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        kz8Var = kz8Var3;
                        savedStarGift = savedStarGift4;
                        b15Var = b15Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (!rlaVar.c() || kz8Var.d || (savedStarGift.unsaved && savedStarGift.pinned_to_top)) {
                            kz8Var2 = kz8Var;
                            savedStarGift2 = savedStarGift;
                            b15Var2 = b15Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (rlaVar.c() && kz8Var2.d) {
                                L.b(R.drawable.tabs_reorder, pf6.M0(2131749983, null), new az8(kz8Var2, z2 ? (byte) 1 : (byte) 0), false);
                            }
                        } else {
                            if (savedStarGift.pinned_to_top) {
                                str3 = null;
                                M0 = pf6.M0(2131749822, null);
                                i5 = R.drawable.msg_unpin;
                            } else {
                                str3 = null;
                                M0 = pf6.M0(2131750028, null);
                                i5 = R.drawable.msg_pin;
                            }
                            int i12 = i5;
                            TL_stars.SavedStarGift savedStarGift6 = savedStarGift;
                            str = str3;
                            savedStarGift2 = savedStarGift6;
                            kz8Var2 = kz8Var;
                            b15Var2 = b15Var;
                            z2 = true;
                            L.b(i12, M0, new vu8((Object) kz8Var2, (Object) savedStarGift2, (Object) b15Var2, (Object) view, (byte) 5), false);
                            L.l(R.drawable.tabs_reorder, pf6.M0(2131749983, str), new az8(kz8Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = zg7.s1(i6).N2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (q0b.B1(i6, uh3.n(tL_starGiftUnique.owner_id))) {
                            if (q0b.D1(i6, tL_starGiftUnique)) {
                                i3 = R.drawable.menu_takeoff;
                                i4 = 2131749817;
                            } else {
                                i3 = R.drawable.menu_wear;
                                i4 = 2131749780;
                            }
                            final byte b3 = 0;
                            L.b(i3, pf6.M0(i4, str), new Runnable() { // from class: bz8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b4 = b3;
                                    TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                    switch (b4) {
                                        case 0:
                                            kz8 kz8Var5 = kz8Var2;
                                            jz8 jz8Var = new jz8(kz8Var5, kz8Var5.getContext(), kz8Var5.b, kz8Var5.a.c, kz8Var5.c, (byte) 0);
                                            jz8Var.i2(savedStarGift7, null);
                                            jz8Var.v2(false);
                                            break;
                                        case 1:
                                            kz8 kz8Var6 = kz8Var2;
                                            jz8 jz8Var2 = new jz8(kz8Var6, kz8Var6.getContext(), kz8Var6.b, kz8Var6.a.c, kz8Var6.c, (byte) 1);
                                            jz8Var2.i2(savedStarGift7, null);
                                            jz8Var2.I1();
                                            break;
                                        default:
                                            kz8 kz8Var7 = kz8Var2;
                                            jz8 jz8Var3 = new jz8(kz8Var7, kz8Var7.getContext(), kz8Var7.b, kz8Var7.a.c, kz8Var7.c, (byte) 2);
                                            jz8Var3.i2(savedStarGift7, null);
                                            jz8Var3.V1();
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.l(R.drawable.msg_link2, pf6.M0(2131751719, str), new ns8(kz8Var2, str2, (byte) 23), str2 != null ? z2 ? 1 : 0 : false);
                        boolean z7 = str2 != null ? z2 ? 1 : 0 : false;
                        String M02 = pf6.M0(2131745174, str);
                        final byte b4 = z2 ? (byte) 1 : (byte) 0;
                        L.l(R.drawable.msg_share, M02, new Runnable() { // from class: bz8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                switch (b42) {
                                    case 0:
                                        kz8 kz8Var5 = kz8Var2;
                                        jz8 jz8Var = new jz8(kz8Var5, kz8Var5.getContext(), kz8Var5.b, kz8Var5.a.c, kz8Var5.c, (byte) 0);
                                        jz8Var.i2(savedStarGift7, null);
                                        jz8Var.v2(false);
                                        break;
                                    case 1:
                                        kz8 kz8Var6 = kz8Var2;
                                        jz8 jz8Var2 = new jz8(kz8Var6, kz8Var6.getContext(), kz8Var6.b, kz8Var6.a.c, kz8Var6.c, (byte) 1);
                                        jz8Var2.i2(savedStarGift7, null);
                                        jz8Var2.I1();
                                        break;
                                    default:
                                        kz8 kz8Var7 = kz8Var2;
                                        jz8 jz8Var3 = new jz8(kz8Var7, kz8Var7.getContext(), kz8Var7.b, kz8Var7.a.c, kz8Var7.c, (byte) 2);
                                        jz8Var3.i2(savedStarGift7, null);
                                        jz8Var3.V1();
                                        break;
                                }
                            }
                        }, z7);
                    } else {
                        kz8Var2 = kz8Var;
                        savedStarGift2 = savedStarGift;
                        b15Var2 = b15Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (rlaVar.c() && kz8Var2.d) {
                            L.b(R.drawable.tabs_reorder, pf6.M0(2131749983, null), new az8(kz8Var2, (byte) 3), false);
                        }
                    }
                    if (q0b.B1(i6, rlaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = R.drawable.msg_message;
                            i2 = 2131749919;
                        } else {
                            i = R.drawable.menu_hide_gift;
                            i2 = 2131750138;
                        }
                        z = false;
                        L.b(i, pf6.M0(i2, str), new bb8((Object) kz8Var2, (Object) savedStarGift2, (Object) b15Var2, (byte) 17), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        final byte b5 = 2;
                        L.l(R.drawable.menu_transfer, pf6.M0(2131749856, str), new Runnable() { // from class: bz8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b5;
                                TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                switch (b42) {
                                    case 0:
                                        kz8 kz8Var5 = kz8Var2;
                                        jz8 jz8Var = new jz8(kz8Var5, kz8Var5.getContext(), kz8Var5.b, kz8Var5.a.c, kz8Var5.c, (byte) 0);
                                        jz8Var.i2(savedStarGift7, null);
                                        jz8Var.v2(false);
                                        break;
                                    case 1:
                                        kz8 kz8Var6 = kz8Var2;
                                        jz8 jz8Var2 = new jz8(kz8Var6, kz8Var6.getContext(), kz8Var6.b, kz8Var6.a.c, kz8Var6.c, (byte) 1);
                                        jz8Var2.i2(savedStarGift7, null);
                                        jz8Var2.I1();
                                        break;
                                    default:
                                        kz8 kz8Var7 = kz8Var2;
                                        jz8 jz8Var3 = new jz8(kz8Var7, kz8Var7.getContext(), kz8Var7.b, kz8Var7.a.c, kz8Var7.c, (byte) 2);
                                        jz8Var3.i2(savedStarGift7, null);
                                        jz8Var3.V1();
                                        break;
                                }
                            }
                        }, uh3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == ygc.h(i6).e() ? z2 : z);
                    }
                    if (s2bVar.h() && kz8Var2.d) {
                        L.b(R.drawable.msg_removefolder, pf6.M0(2131749989, str), new bb8((Object) kz8Var2, (Object) savedStarGift2, (Object) L, (byte) 16), z2);
                        L.H();
                        L.u();
                    }
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = z2;
                        L.v = z2;
                        L.Q = z2;
                        Point point = ol.q;
                        int min = Math.min(point.x, point.y);
                        L.S = min - ol.M(32.0f);
                        L.T = (int) (min * 0.6f);
                        L.a0 = z2;
                        L.h0 = z2;
                        L.c0();
                        b15Var2.E.getImageReceiver().w0(z2);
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

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        cec cecVar = (cec) obj;
        kz8 kz8Var = this.a;
        rla rlaVar = kz8Var.a;
        int i = kz8Var.b;
        if (kz8Var.e != null) {
            Object obj3 = cecVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (!kz8Var.h) {
                    q0b q0bVar = new q0b(kz8Var.getContext(), kz8Var.b, rlaVar.c, kz8Var.c, null);
                    q0bVar.e3 = new az8(kz8Var, (byte) 2);
                    q0bVar.I2 = new md8((Object) kz8Var, (Object) savedStarGift, (byte) 15);
                    q0bVar.i2(savedStarGift, kz8Var.e);
                    q0bVar.show();
                    return;
                }
                if (kz8Var.d || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                boolean z = savedStarGift.pinned_to_top;
                boolean z2 = !z;
                if (!z && savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = kz8Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                }
                if (kz8Var.e.q(savedStarGift, z2, true)) {
                    b41.b0(rlaVar.a).Q(R.raw.chats_infotip, 36, pf6.H(',', "GiftsPinLimit", zg7.s1(i).l4.S1.f())).j();
                }
                if (z) {
                    return;
                }
                kz8Var.f.z0(0);
            }
        }
    }
}
