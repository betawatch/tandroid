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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d29 implements elc, flc {
    public final /* synthetic */ k29 a;

    public /* synthetic */ d29(k29 k29Var) {
        this.a = k29Var;
    }

    @Override // elc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        sgc sgcVar = (sgc) obj;
        k29 k29Var = this.a;
        goa goaVar = k29Var.a;
        int i = k29Var.b;
        if (k29Var.e != null) {
            Object obj3 = sgcVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (!k29Var.h) {
                    h3b h3bVar = new h3b(k29Var.getContext(), k29Var.b, goaVar.c, nwb.b1(k29Var.c), null);
                    h3bVar.f3 = new a29(k29Var, (byte) 2);
                    h3bVar.I2 = new gg8((Object) k29Var, (Object) savedStarGift, (byte) 14);
                    h3bVar.i2(savedStarGift, k29Var.e);
                    h3bVar.show();
                    return;
                }
                if (k29Var.d || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                boolean z = savedStarGift.pinned_to_top;
                boolean z2 = !z;
                if (!z && savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = k29Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                }
                if (k29Var.e.r(savedStarGift, z2, true)) {
                    m41.b0(goaVar.a).Q(R.raw.chats_infotip, 36, kh6.H(',', "GiftsPinLimit", xi7.s1(i).n4.U1.f())).j();
                }
                if (z) {
                    return;
                }
                k29Var.f.z0(0);
            }
        }
    }

    @Override // flc
    public final Boolean j(sgc sgcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        k29 k29Var;
        TL_stars.SavedStarGift savedStarGift;
        u25 u25Var;
        final k29 k29Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        u25 u25Var2;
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
        u25 u25Var3;
        boolean z3;
        TL_stars.SavedStarGift savedStarGift3;
        k29 k29Var3 = this.a;
        int i6 = k29Var3.b;
        goa goaVar = k29Var3.a;
        boolean z4 = false;
        int i7 = 0;
        if (k29Var3.e != null) {
            if (view instanceof u25) {
                Object obj = sgcVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    u25 u25Var4 = (u25) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = goaVar.a;
                    i5b i5bVar = goaVar.e;
                    wz5 L = wz5.L(eVar, view);
                    goaVar.K = L;
                    byte b = 6;
                    byte b2 = 2;
                    if (i5bVar.h()) {
                        if (!k29Var3.d) {
                            i5bVar.d().size();
                        }
                        wz5 M = L.M();
                        M.b(R.drawable.ic_ab_back, kh6.M0(2131753741, null), new zo1(L, b2), false);
                        M.k();
                        bl3 bl3Var = new bl3(k29Var3.getContext(), b);
                        LinearLayout linearLayout = new LinearLayout(k29Var3.getContext());
                        bl3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z5 = true;
                        M.r(bl3Var, k1f.o(-1, -2));
                        if (i5bVar.d().size() + 1 < xi7.s1(i6).n4.B.f()) {
                            c8 c8Var = new c8(0, k29Var3.c, k29Var3.getContext(), false, false);
                            c8Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                            int i8 = nwb.E8;
                            c8Var.c(i8, nwb.F8);
                            c8Var.i(0.12f, i8);
                            c8Var.k(kh6.M0(2131750050, null), R.drawable.menu_folder_add, null);
                            c8Var.setOnClickListener(new n15(k29Var3, L, savedStarGift4, (byte) 17));
                            linearLayout.addView(c8Var, k1f.o(-1, -2));
                        }
                        ArrayList d = i5bVar.d();
                        int size = d.size();
                        int i9 = 0;
                        LinearLayout linearLayout2 = linearLayout;
                        while (i9 < size) {
                            int i10 = i9 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i9);
                            ArrayList arrayList = i5bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = arrayList.size();
                            while (true) {
                                if (i7 >= size2) {
                                    u25Var3 = u25Var4;
                                    z3 = false;
                                    break;
                                }
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                u25Var3 = u25Var4;
                                if (s5b.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                    z3 = z5;
                                    break;
                                }
                                u25Var4 = u25Var3;
                            }
                            c8 c8Var2 = new c8(2, k29Var3.c, k29Var3.getContext(), false, false);
                            c8Var2.setChecked(z3);
                            k29 k29Var4 = k29Var3;
                            c8Var2.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                            int i11 = nwb.E8;
                            c8Var2.c(i11, nwb.F8);
                            c8Var2.i(0.12f, i11);
                            if (tL_starGiftCollection.icon != null) {
                                i29 i29Var = new i29(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = c8Var2.getImageView();
                                savedStarGift3 = savedStarGift4;
                                imageView.addOnAttachStateChangeListener(new id(i29Var, z5 ? (byte) 1 : (byte) 0));
                                c8Var2.k(tL_starGiftCollection.title, 0, i29Var);
                            } else {
                                savedStarGift3 = savedStarGift4;
                                c8Var2.k(tL_starGiftCollection.title, R.drawable.msg_folders, null);
                            }
                            ArrayList arrayList2 = d;
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            boolean z6 = z3;
                            LinearLayout linearLayout3 = linearLayout2;
                            c8Var2.setOnClickListener(new db7(k29Var4, z6, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout3.addView(c8Var2, k1f.o(-1, -2));
                            savedStarGift4 = savedStarGift5;
                            d = arrayList2;
                            size = size;
                            i9 = i10;
                            z5 = true;
                            i7 = 0;
                            k29Var3 = k29Var4;
                            linearLayout2 = linearLayout3;
                            u25Var4 = u25Var3;
                        }
                        k29Var = k29Var3;
                        savedStarGift = savedStarGift4;
                        u25Var = u25Var4;
                        L.b(R.drawable.msg_addfolder, kh6.M0(2131750349, null), new k20(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        k29Var = k29Var3;
                        savedStarGift = savedStarGift4;
                        u25Var = u25Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (!goaVar.c() || k29Var.d || (savedStarGift.unsaved && savedStarGift.pinned_to_top)) {
                            k29Var2 = k29Var;
                            savedStarGift2 = savedStarGift;
                            u25Var2 = u25Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (goaVar.c() && k29Var2.d) {
                                L.b(R.drawable.tabs_reorder, kh6.M0(2131749984, null), new a29(k29Var2, z2 ? (byte) 1 : (byte) 0), false);
                            }
                        } else {
                            if (savedStarGift.pinned_to_top) {
                                str3 = null;
                                M0 = kh6.M0(2131749824, null);
                                i5 = R.drawable.msg_unpin;
                            } else {
                                str3 = null;
                                M0 = kh6.M0(2131750029, null);
                                i5 = R.drawable.msg_pin;
                            }
                            int i12 = i5;
                            TL_stars.SavedStarGift savedStarGift6 = savedStarGift;
                            str = str3;
                            savedStarGift2 = savedStarGift6;
                            k29Var2 = k29Var;
                            u25Var2 = u25Var;
                            z2 = true;
                            L.b(i12, M0, new nx8((Object) k29Var2, (Object) savedStarGift2, (Object) u25Var2, (Object) view, (byte) 5), false);
                            L.l(R.drawable.tabs_reorder, kh6.M0(2131749984, str), new a29(k29Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = xi7.s1(i6).P2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (h3b.B1(i6, gi3.n(tL_starGiftUnique.owner_id))) {
                            if (h3b.D1(i6, tL_starGiftUnique)) {
                                i3 = R.drawable.menu_takeoff;
                                i4 = 2131749819;
                            } else {
                                i3 = R.drawable.menu_wear;
                                i4 = 2131749782;
                            }
                            final byte b3 = 0;
                            L.b(i3, kh6.M0(i4, str), new Runnable() { // from class: b29
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b4 = b3;
                                    TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                    switch (b4) {
                                        case 0:
                                            k29 k29Var5 = k29Var2;
                                            j29 j29Var = new j29(k29Var5, k29Var5.getContext(), k29Var5.b, k29Var5.a.c, nwb.b1(k29Var5.c), (byte) 0);
                                            j29Var.i2(savedStarGift7, null);
                                            j29Var.w2(false);
                                            break;
                                        case 1:
                                            k29 k29Var6 = k29Var2;
                                            j29 j29Var2 = new j29(k29Var6, k29Var6.getContext(), k29Var6.b, k29Var6.a.c, nwb.b1(k29Var6.c), (byte) 1);
                                            j29Var2.i2(savedStarGift7, null);
                                            j29Var2.I1();
                                            break;
                                        default:
                                            k29 k29Var7 = k29Var2;
                                            j29 j29Var3 = new j29(k29Var7, k29Var7.getContext(), k29Var7.b, k29Var7.a.c, nwb.b1(k29Var7.c), (byte) 2);
                                            j29Var3.i2(savedStarGift7, null);
                                            j29Var3.V1();
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.l(R.drawable.msg_link2, kh6.M0(2131751720, str), new rz8(k29Var2, str2, (byte) 6), str2 != null ? z2 ? 1 : 0 : false);
                        boolean z7 = str2 != null ? z2 ? 1 : 0 : false;
                        String M02 = kh6.M0(2131745123, str);
                        final byte b4 = z2 ? (byte) 1 : (byte) 0;
                        L.l(R.drawable.msg_share, M02, new Runnable() { // from class: b29
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                switch (b42) {
                                    case 0:
                                        k29 k29Var5 = k29Var2;
                                        j29 j29Var = new j29(k29Var5, k29Var5.getContext(), k29Var5.b, k29Var5.a.c, nwb.b1(k29Var5.c), (byte) 0);
                                        j29Var.i2(savedStarGift7, null);
                                        j29Var.w2(false);
                                        break;
                                    case 1:
                                        k29 k29Var6 = k29Var2;
                                        j29 j29Var2 = new j29(k29Var6, k29Var6.getContext(), k29Var6.b, k29Var6.a.c, nwb.b1(k29Var6.c), (byte) 1);
                                        j29Var2.i2(savedStarGift7, null);
                                        j29Var2.I1();
                                        break;
                                    default:
                                        k29 k29Var7 = k29Var2;
                                        j29 j29Var3 = new j29(k29Var7, k29Var7.getContext(), k29Var7.b, k29Var7.a.c, nwb.b1(k29Var7.c), (byte) 2);
                                        j29Var3.i2(savedStarGift7, null);
                                        j29Var3.V1();
                                        break;
                                }
                            }
                        }, z7);
                    } else {
                        k29Var2 = k29Var;
                        savedStarGift2 = savedStarGift;
                        u25Var2 = u25Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (goaVar.c() && k29Var2.d) {
                            L.b(R.drawable.tabs_reorder, kh6.M0(2131749984, null), new a29(k29Var2, (byte) 3), false);
                        }
                    }
                    if (h3b.B1(i6, goaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = R.drawable.msg_message;
                            i2 = 2131749921;
                        } else {
                            i = R.drawable.menu_hide_gift;
                            i2 = 2131750139;
                        }
                        z = false;
                        L.b(i, kh6.M0(i2, str), new wd8((Object) k29Var2, (Object) savedStarGift2, (Object) u25Var2, (byte) 16), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        final byte b5 = 2;
                        L.l(R.drawable.menu_transfer, kh6.M0(2131749858, str), new Runnable() { // from class: b29
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b5;
                                TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                switch (b42) {
                                    case 0:
                                        k29 k29Var5 = k29Var2;
                                        j29 j29Var = new j29(k29Var5, k29Var5.getContext(), k29Var5.b, k29Var5.a.c, nwb.b1(k29Var5.c), (byte) 0);
                                        j29Var.i2(savedStarGift7, null);
                                        j29Var.w2(false);
                                        break;
                                    case 1:
                                        k29 k29Var6 = k29Var2;
                                        j29 j29Var2 = new j29(k29Var6, k29Var6.getContext(), k29Var6.b, k29Var6.a.c, nwb.b1(k29Var6.c), (byte) 1);
                                        j29Var2.i2(savedStarGift7, null);
                                        j29Var2.I1();
                                        break;
                                    default:
                                        k29 k29Var7 = k29Var2;
                                        j29 j29Var3 = new j29(k29Var7, k29Var7.getContext(), k29Var7.b, k29Var7.a.c, nwb.b1(k29Var7.c), (byte) 2);
                                        j29Var3.i2(savedStarGift7, null);
                                        j29Var3.V1();
                                        break;
                                }
                            }
                        }, gi3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == njc.h(i6).e() ? z2 : z);
                    }
                    if (i5bVar.h() && k29Var2.d) {
                        L.b(R.drawable.msg_removefolder, kh6.M0(2131749990, str), new wd8((Object) k29Var2, (Object) savedStarGift2, (Object) L, (byte) 17), z2);
                        L.H();
                        L.u();
                    }
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = z2;
                        L.v = z2;
                        L.S = z2;
                        Point point = bm.q;
                        int min = Math.min(point.x, point.y);
                        L.U = min - bm.M(32.0f);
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
}
