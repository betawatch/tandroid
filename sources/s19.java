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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class s19 implements vkc, wkc {
    public final /* synthetic */ z19 a;

    public /* synthetic */ s19(z19 z19Var) {
        this.a = z19Var;
    }

    @Override // wkc
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        z19 z19Var;
        TL_stars.SavedStarGift savedStarGift;
        u25 u25Var;
        final z19 z19Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        u25 u25Var2;
        boolean z2;
        String str;
        int i;
        int i2;
        String str2;
        int i3;
        int i4;
        String M0;
        int i5;
        u25 u25Var3;
        LinearLayout linearLayout;
        boolean z3;
        TL_stars.SavedStarGift savedStarGift3;
        z19 z19Var3 = this.a;
        int i6 = z19Var3.b;
        aoa aoaVar = z19Var3.a;
        boolean z4 = false;
        int i7 = 0;
        if (z19Var3.e != null) {
            if (view instanceof u25) {
                Object obj = ggcVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    u25 u25Var4 = (u25) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = aoaVar.a;
                    e5b e5bVar = aoaVar.e;
                    uz5 L = uz5.L(eVar, view);
                    aoaVar.K = L;
                    byte b = 6;
                    byte b2 = 2;
                    if (e5bVar.h()) {
                        if (!z19Var3.d) {
                            e5bVar.d().size();
                        }
                        uz5 M = L.M();
                        M.b(R.drawable.ic_ab_back, jh6.M0(2131753742, null), new vo1(L, b2), false);
                        M.k();
                        al3 al3Var = new al3(z19Var3.getContext(), b);
                        LinearLayout linearLayout2 = new LinearLayout(z19Var3.getContext());
                        al3Var.addView(linearLayout2);
                        linearLayout2.setOrientation(1);
                        boolean z5 = true;
                        M.r(al3Var, b1f.o(-1, -2));
                        if (e5bVar.d().size() + 1 < li7.s1(i6).n4.B.f()) {
                            c8 c8Var = new c8(0, z19Var3.c, z19Var3.getContext(), false, false);
                            c8Var.setPadding(am.M(18.0f), 0, am.M(18.0f), 0);
                            int i8 = jwb.E8;
                            c8Var.c(i8, jwb.F8);
                            c8Var.i(0.12f, i8);
                            c8Var.k(jh6.M0(2131750051, null), R.drawable.menu_folder_add, null);
                            c8Var.setOnClickListener(new n15(z19Var3, L, savedStarGift4, (byte) 17));
                            linearLayout2.addView(c8Var, b1f.o(-1, -2));
                        }
                        ArrayList d = e5bVar.d();
                        int size = d.size();
                        int i9 = 0;
                        LinearLayout linearLayout3 = linearLayout2;
                        while (i9 < size) {
                            int i10 = i9 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i9);
                            ArrayList arrayList = e5bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = arrayList.size();
                            while (true) {
                                if (i7 >= size2) {
                                    u25Var3 = u25Var4;
                                    linearLayout = linearLayout3;
                                    z3 = false;
                                    break;
                                }
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                u25Var3 = u25Var4;
                                if (o5b.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                    linearLayout = linearLayout3;
                                    z3 = z5;
                                    break;
                                }
                                u25Var4 = u25Var3;
                            }
                            c8 c8Var2 = new c8(2, z19Var3.c, z19Var3.getContext(), false, false);
                            c8Var2.setChecked(z3);
                            z19 z19Var4 = z19Var3;
                            c8Var2.setPadding(am.M(18.0f), 0, am.M(18.0f), 0);
                            int i11 = jwb.E8;
                            c8Var2.c(i11, jwb.F8);
                            c8Var2.i(0.12f, i11);
                            if (tL_starGiftCollection.icon != null) {
                                x19 x19Var = new x19(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = c8Var2.getImageView();
                                savedStarGift3 = savedStarGift4;
                                imageView.addOnAttachStateChangeListener(new hd(x19Var, z5 ? (byte) 1 : (byte) 0));
                                c8Var2.k(tL_starGiftCollection.title, 0, x19Var);
                            } else {
                                savedStarGift3 = savedStarGift4;
                                c8Var2.k(tL_starGiftCollection.title, R.drawable.msg_folders, null);
                            }
                            ArrayList arrayList2 = d;
                            int i12 = size;
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            c8Var2.setOnClickListener(new pa7(z19Var4, z3, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout.addView(c8Var2, b1f.o(-1, -2));
                            linearLayout3 = linearLayout;
                            z19Var3 = z19Var4;
                            savedStarGift4 = savedStarGift5;
                            d = arrayList2;
                            size = i12;
                            i9 = i10;
                            u25Var4 = u25Var3;
                            z5 = true;
                            i7 = 0;
                        }
                        z19Var = z19Var3;
                        savedStarGift = savedStarGift4;
                        u25Var = u25Var4;
                        L.b(R.drawable.msg_addfolder, jh6.M0(2131750350, null), new j20(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        z19Var = z19Var3;
                        savedStarGift = savedStarGift4;
                        u25Var = u25Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (!aoaVar.c() || z19Var.d || (savedStarGift.unsaved && savedStarGift.pinned_to_top)) {
                            z19Var2 = z19Var;
                            savedStarGift2 = savedStarGift;
                            u25Var2 = u25Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (aoaVar.c() && z19Var2.d) {
                                L.b(R.drawable.tabs_reorder, jh6.M0(2131749985, null), new p19(z19Var2, z2 ? (byte) 1 : (byte) 0), false);
                            }
                        } else {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = jh6.M0(2131749825, null);
                                i5 = R.drawable.msg_unpin;
                            } else {
                                str = null;
                                M0 = jh6.M0(2131750030, null);
                                i5 = R.drawable.msg_pin;
                            }
                            z19 z19Var5 = z19Var;
                            int i13 = i5;
                            z19Var2 = z19Var5;
                            savedStarGift2 = savedStarGift;
                            u25Var2 = u25Var;
                            z2 = true;
                            L.b(i13, M0, new ex8((Object) z19Var2, (Object) savedStarGift2, (Object) u25Var2, (Object) view, (byte) 5), false);
                            L.l(R.drawable.tabs_reorder, jh6.M0(2131749985, str), new p19(z19Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = li7.s1(i6).P2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (d3b.D1(i6, fi3.n(tL_starGiftUnique.owner_id))) {
                            if (d3b.F1(i6, tL_starGiftUnique)) {
                                i3 = R.drawable.menu_takeoff;
                                i4 = 2131749820;
                            } else {
                                i3 = R.drawable.menu_wear;
                                i4 = 2131749783;
                            }
                            final byte b3 = 0;
                            L.b(i3, jh6.M0(i4, str), new Runnable() { // from class: q19
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b4 = b3;
                                    TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                    switch (b4) {
                                        case 0:
                                            z19 z19Var6 = z19Var2;
                                            y19 y19Var = new y19(z19Var6, z19Var6.getContext(), z19Var6.b, z19Var6.a.c, jwb.b1(z19Var6.c), (byte) 0);
                                            y19Var.k2(savedStarGift6, null);
                                            y19Var.y2(false);
                                            break;
                                        case 1:
                                            z19 z19Var7 = z19Var2;
                                            y19 y19Var2 = new y19(z19Var7, z19Var7.getContext(), z19Var7.b, z19Var7.a.c, jwb.b1(z19Var7.c), (byte) 1);
                                            y19Var2.k2(savedStarGift6, null);
                                            y19Var2.K1();
                                            break;
                                        default:
                                            z19 z19Var8 = z19Var2;
                                            y19 y19Var3 = new y19(z19Var8, z19Var8.getContext(), z19Var8.b, z19Var8.a.c, jwb.b1(z19Var8.c), (byte) 2);
                                            y19Var3.k2(savedStarGift6, null);
                                            y19Var3.X1();
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.l(R.drawable.msg_link2, jh6.M0(2131751721, str), new iz8(z19Var2, str2, (byte) 6), str2 != null ? z2 ? 1 : 0 : false);
                        boolean z6 = str2 != null ? z2 ? 1 : 0 : false;
                        String M02 = jh6.M0(2131745109, str);
                        final byte b4 = z2 ? (byte) 1 : (byte) 0;
                        L.l(R.drawable.msg_share, M02, new Runnable() { // from class: q19
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b42) {
                                    case 0:
                                        z19 z19Var6 = z19Var2;
                                        y19 y19Var = new y19(z19Var6, z19Var6.getContext(), z19Var6.b, z19Var6.a.c, jwb.b1(z19Var6.c), (byte) 0);
                                        y19Var.k2(savedStarGift6, null);
                                        y19Var.y2(false);
                                        break;
                                    case 1:
                                        z19 z19Var7 = z19Var2;
                                        y19 y19Var2 = new y19(z19Var7, z19Var7.getContext(), z19Var7.b, z19Var7.a.c, jwb.b1(z19Var7.c), (byte) 1);
                                        y19Var2.k2(savedStarGift6, null);
                                        y19Var2.K1();
                                        break;
                                    default:
                                        z19 z19Var8 = z19Var2;
                                        y19 y19Var3 = new y19(z19Var8, z19Var8.getContext(), z19Var8.b, z19Var8.a.c, jwb.b1(z19Var8.c), (byte) 2);
                                        y19Var3.k2(savedStarGift6, null);
                                        y19Var3.X1();
                                        break;
                                }
                            }
                        }, z6);
                    } else {
                        z19Var2 = z19Var;
                        savedStarGift2 = savedStarGift;
                        u25Var2 = u25Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (aoaVar.c() && z19Var2.d) {
                            L.b(R.drawable.tabs_reorder, jh6.M0(2131749985, null), new p19(z19Var2, (byte) 3), false);
                        }
                    }
                    if (d3b.D1(i6, aoaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = R.drawable.msg_message;
                            i2 = 2131749922;
                        } else {
                            i = R.drawable.menu_hide_gift;
                            i2 = 2131750140;
                        }
                        z = false;
                        L.b(i, jh6.M0(i2, str), new p98((Object) z19Var2, (Object) savedStarGift2, (Object) u25Var2, (byte) 18), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        final byte b5 = 2;
                        L.l(R.drawable.menu_transfer, jh6.M0(2131749859, str), new Runnable() { // from class: q19
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b5;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b42) {
                                    case 0:
                                        z19 z19Var6 = z19Var2;
                                        y19 y19Var = new y19(z19Var6, z19Var6.getContext(), z19Var6.b, z19Var6.a.c, jwb.b1(z19Var6.c), (byte) 0);
                                        y19Var.k2(savedStarGift6, null);
                                        y19Var.y2(false);
                                        break;
                                    case 1:
                                        z19 z19Var7 = z19Var2;
                                        y19 y19Var2 = new y19(z19Var7, z19Var7.getContext(), z19Var7.b, z19Var7.a.c, jwb.b1(z19Var7.c), (byte) 1);
                                        y19Var2.k2(savedStarGift6, null);
                                        y19Var2.K1();
                                        break;
                                    default:
                                        z19 z19Var8 = z19Var2;
                                        y19 y19Var3 = new y19(z19Var8, z19Var8.getContext(), z19Var8.b, z19Var8.a.c, jwb.b1(z19Var8.c), (byte) 2);
                                        y19Var3.k2(savedStarGift6, null);
                                        y19Var3.X1();
                                        break;
                                }
                            }
                        }, fi3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == djc.h(i6).e() ? z2 : z);
                    }
                    if (e5bVar.h() && z19Var2.d) {
                        L.b(R.drawable.msg_removefolder, jh6.M0(2131749991, str), new p98((Object) z19Var2, (Object) savedStarGift2, (Object) L, (byte) 19), z2);
                        L.H();
                        L.u();
                    }
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = z2;
                        L.v = z2;
                        L.S = z2;
                        Point point = am.q;
                        int min = Math.min(point.x, point.y);
                        L.U = min - am.M(32.0f);
                        L.V = (int) (min * 0.6f);
                        L.g0 = z2;
                        L.o0 = z2;
                        L.c0();
                        u25Var2.E.getImageReceiver().w0(z2);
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

    @Override // vkc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ggc ggcVar = (ggc) obj;
        z19 z19Var = this.a;
        aoa aoaVar = z19Var.a;
        int i = z19Var.b;
        if (z19Var.e != null) {
            Object obj3 = ggcVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (!z19Var.h) {
                    d3b d3bVar = new d3b(z19Var.getContext(), z19Var.b, aoaVar.c, jwb.b1(z19Var.c), null);
                    d3bVar.i3 = new p19(z19Var, (byte) 2);
                    d3bVar.L2 = new ld8((Object) z19Var, (Object) savedStarGift, (byte) 15);
                    d3bVar.k2(savedStarGift, z19Var.e);
                    d3bVar.show();
                    return;
                }
                if (z19Var.d || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                boolean z = savedStarGift.pinned_to_top;
                boolean z2 = !z;
                if (!z && savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = z19Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                }
                if (z19Var.e.r(savedStarGift, z2, true)) {
                    m41.b0(aoaVar.a).Q(R.raw.chats_infotip, 36, jh6.H(',', "GiftsPinLimit", li7.s1(i).n4.T1.f())).j();
                }
                if (z) {
                    return;
                }
                z19Var.f.z0(0);
            }
        }
    }
}
