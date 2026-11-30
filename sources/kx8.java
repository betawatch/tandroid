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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kx8 implements lgc, mgc {
    public final /* synthetic */ px8 a;

    public /* synthetic */ kx8(px8 px8Var) {
        this.a = px8Var;
    }

    @Override // mgc
    public final Boolean e(acc accVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        px8 px8Var;
        TL_stars.SavedStarGift savedStarGift;
        kz4 kz4Var;
        final px8 px8Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        kz4 kz4Var2;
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
        kz4 kz4Var3;
        boolean z3;
        TL_stars.SavedStarGift savedStarGift3;
        px8 px8Var3 = this.a;
        int i6 = px8Var3.b;
        wja wjaVar = px8Var3.a;
        boolean z4 = false;
        int i7 = 0;
        if (px8Var3.e != null) {
            if (view instanceof kz4) {
                Object obj = accVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    kz4 kz4Var4 = (kz4) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = wjaVar.a;
                    t0b t0bVar = wjaVar.e;
                    jw5 L = jw5.L(eVar, view);
                    wjaVar.J = L;
                    byte b = 5;
                    byte b2 = 2;
                    if (t0bVar.h()) {
                        if (!px8Var3.d) {
                            t0bVar.d().size();
                        }
                        jw5 M = L.M();
                        M.b(R.drawable.ic_ab_back, xd6.M0(2131753741, null), new xn1(L, b2), false);
                        M.k();
                        fj3 fj3Var = new fj3(px8Var3.getContext(), b);
                        LinearLayout linearLayout = new LinearLayout(px8Var3.getContext());
                        fj3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z5 = true;
                        M.r(fj3Var, rwe.o(-1, -2));
                        if (t0bVar.d().size() + 1 < ef7.s1(i6).l4.z.f()) {
                            a8 a8Var = new a8(0, px8Var3.c, px8Var3.getContext(), false, false);
                            a8Var.setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
                            int i8 = xrb.E8;
                            a8Var.c(i8, xrb.F8);
                            a8Var.h(0.12f, i8);
                            a8Var.j(xd6.M0(2131750049, null), R.drawable.menu_folder_add, null);
                            a8Var.setOnClickListener(new dy4(px8Var3, L, savedStarGift4, (byte) 17));
                            linearLayout.addView(a8Var, rwe.o(-1, -2));
                        }
                        ArrayList d = t0bVar.d();
                        int size = d.size();
                        int i9 = 0;
                        LinearLayout linearLayout2 = linearLayout;
                        while (i9 < size) {
                            int i10 = i9 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i9);
                            ArrayList arrayList = t0bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = arrayList.size();
                            while (true) {
                                if (i7 >= size2) {
                                    kz4Var3 = kz4Var4;
                                    z3 = false;
                                    break;
                                }
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                kz4Var3 = kz4Var4;
                                if (e1b.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                    z3 = z5;
                                    break;
                                }
                                kz4Var4 = kz4Var3;
                            }
                            a8 a8Var2 = new a8(2, px8Var3.c, px8Var3.getContext(), false, false);
                            a8Var2.setChecked(z3);
                            px8 px8Var4 = px8Var3;
                            a8Var2.setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
                            int i11 = xrb.E8;
                            a8Var2.c(i11, xrb.F8);
                            a8Var2.h(0.12f, i11);
                            if (tL_starGiftCollection.icon != null) {
                                nx8 nx8Var = new nx8(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = a8Var2.getImageView();
                                savedStarGift3 = savedStarGift4;
                                imageView.addOnAttachStateChangeListener(new xc(nx8Var, z5 ? (byte) 1 : (byte) 0));
                                a8Var2.j(tL_starGiftCollection.title, 0, nx8Var);
                            } else {
                                savedStarGift3 = savedStarGift4;
                                a8Var2.j(tL_starGiftCollection.title, R.drawable.msg_folders, null);
                            }
                            ArrayList arrayList2 = d;
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            boolean z6 = z3;
                            LinearLayout linearLayout3 = linearLayout2;
                            a8Var2.setOnClickListener(new n77(px8Var4, z6, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout3.addView(a8Var2, rwe.o(-1, -2));
                            savedStarGift4 = savedStarGift5;
                            d = arrayList2;
                            size = size;
                            i9 = i10;
                            z5 = true;
                            i7 = 0;
                            px8Var3 = px8Var4;
                            linearLayout2 = linearLayout3;
                            kz4Var4 = kz4Var3;
                        }
                        px8Var = px8Var3;
                        savedStarGift = savedStarGift4;
                        kz4Var = kz4Var4;
                        L.b(R.drawable.msg_addfolder, xd6.M0(2131750348, null), new b10(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        px8Var = px8Var3;
                        savedStarGift = savedStarGift4;
                        kz4Var = kz4Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (!wjaVar.c() || px8Var.d || (savedStarGift.unsaved && savedStarGift.pinned_to_top)) {
                            px8Var2 = px8Var;
                            savedStarGift2 = savedStarGift;
                            kz4Var2 = kz4Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (wjaVar.c() && px8Var2.d) {
                                L.b(R.drawable.tabs_reorder, xd6.M0(2131749983, null), new fx8(px8Var2, z2 ? (byte) 1 : (byte) 0), false);
                            }
                        } else {
                            if (savedStarGift.pinned_to_top) {
                                str3 = null;
                                M0 = xd6.M0(2131749822, null);
                                i5 = R.drawable.msg_unpin;
                            } else {
                                str3 = null;
                                M0 = xd6.M0(2131750028, null);
                                i5 = R.drawable.msg_pin;
                            }
                            int i12 = i5;
                            TL_stars.SavedStarGift savedStarGift6 = savedStarGift;
                            str = str3;
                            savedStarGift2 = savedStarGift6;
                            px8Var2 = px8Var;
                            kz4Var2 = kz4Var;
                            z2 = true;
                            L.b(i12, M0, new at8((Object) px8Var2, (Object) savedStarGift2, (Object) kz4Var2, (Object) view, (byte) 5), false);
                            L.l(R.drawable.tabs_reorder, xd6.M0(2131749983, str), new fx8(px8Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = ef7.s1(i6).N2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (sya.H1(i6, ig3.n(tL_starGiftUnique.owner_id))) {
                            if (sya.J1(i6, tL_starGiftUnique)) {
                                i3 = R.drawable.menu_takeoff;
                                i4 = 2131749817;
                            } else {
                                i3 = R.drawable.menu_wear;
                                i4 = 2131749780;
                            }
                            final byte b3 = 0;
                            L.b(i3, xd6.M0(i4, str), new Runnable() { // from class: gx8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b4 = b3;
                                    TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                    switch (b4) {
                                        case 0:
                                            px8 px8Var5 = px8Var2;
                                            ox8 ox8Var = new ox8(px8Var5, px8Var5.getContext(), px8Var5.b, px8Var5.a.c, px8Var5.c, (byte) 0);
                                            ox8Var.o2(savedStarGift7, null);
                                            ox8Var.B2(false);
                                            break;
                                        case 1:
                                            px8 px8Var6 = px8Var2;
                                            ox8 ox8Var2 = new ox8(px8Var6, px8Var6.getContext(), px8Var6.b, px8Var6.a.c, px8Var6.c, (byte) 1);
                                            ox8Var2.o2(savedStarGift7, null);
                                            ox8Var2.O1();
                                            break;
                                        default:
                                            px8 px8Var7 = px8Var2;
                                            ox8 ox8Var3 = new ox8(px8Var7, px8Var7.getContext(), px8Var7.b, px8Var7.a.c, px8Var7.c, (byte) 2);
                                            ox8Var3.o2(savedStarGift7, null);
                                            ox8Var3.b2();
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.l(R.drawable.msg_link2, xd6.M0(2131751719, str), new er8(px8Var2, str2, (byte) 22), str2 != null ? z2 ? 1 : 0 : false);
                        boolean z7 = str2 != null ? z2 ? 1 : 0 : false;
                        String M02 = xd6.M0(2131745179, str);
                        final byte b4 = z2 ? (byte) 1 : (byte) 0;
                        L.l(R.drawable.msg_share, M02, new Runnable() { // from class: gx8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                switch (b42) {
                                    case 0:
                                        px8 px8Var5 = px8Var2;
                                        ox8 ox8Var = new ox8(px8Var5, px8Var5.getContext(), px8Var5.b, px8Var5.a.c, px8Var5.c, (byte) 0);
                                        ox8Var.o2(savedStarGift7, null);
                                        ox8Var.B2(false);
                                        break;
                                    case 1:
                                        px8 px8Var6 = px8Var2;
                                        ox8 ox8Var2 = new ox8(px8Var6, px8Var6.getContext(), px8Var6.b, px8Var6.a.c, px8Var6.c, (byte) 1);
                                        ox8Var2.o2(savedStarGift7, null);
                                        ox8Var2.O1();
                                        break;
                                    default:
                                        px8 px8Var7 = px8Var2;
                                        ox8 ox8Var3 = new ox8(px8Var7, px8Var7.getContext(), px8Var7.b, px8Var7.a.c, px8Var7.c, (byte) 2);
                                        ox8Var3.o2(savedStarGift7, null);
                                        ox8Var3.b2();
                                        break;
                                }
                            }
                        }, z7);
                    } else {
                        px8Var2 = px8Var;
                        savedStarGift2 = savedStarGift;
                        kz4Var2 = kz4Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (wjaVar.c() && px8Var2.d) {
                            L.b(R.drawable.tabs_reorder, xd6.M0(2131749983, null), new fx8(px8Var2, (byte) 3), false);
                        }
                    }
                    if (sya.H1(i6, wjaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = R.drawable.msg_message;
                            i2 = 2131749919;
                        } else {
                            i = R.drawable.menu_hide_gift;
                            i2 = 2131750138;
                        }
                        z = false;
                        L.b(i, xd6.M0(i2, str), new h98((Object) px8Var2, (Object) savedStarGift2, (Object) kz4Var2, (byte) 17), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        final byte b5 = 2;
                        L.l(R.drawable.menu_transfer, xd6.M0(2131749856, str), new Runnable() { // from class: gx8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b5;
                                TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                switch (b42) {
                                    case 0:
                                        px8 px8Var5 = px8Var2;
                                        ox8 ox8Var = new ox8(px8Var5, px8Var5.getContext(), px8Var5.b, px8Var5.a.c, px8Var5.c, (byte) 0);
                                        ox8Var.o2(savedStarGift7, null);
                                        ox8Var.B2(false);
                                        break;
                                    case 1:
                                        px8 px8Var6 = px8Var2;
                                        ox8 ox8Var2 = new ox8(px8Var6, px8Var6.getContext(), px8Var6.b, px8Var6.a.c, px8Var6.c, (byte) 1);
                                        ox8Var2.o2(savedStarGift7, null);
                                        ox8Var2.O1();
                                        break;
                                    default:
                                        px8 px8Var7 = px8Var2;
                                        ox8 ox8Var3 = new ox8(px8Var7, px8Var7.getContext(), px8Var7.b, px8Var7.a.c, px8Var7.c, (byte) 2);
                                        ox8Var3.o2(savedStarGift7, null);
                                        ox8Var3.b2();
                                        break;
                                }
                            }
                        }, ig3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == wec.h(i6).e() ? z2 : z);
                    }
                    if (t0bVar.h() && px8Var2.d) {
                        L.b(R.drawable.msg_removefolder, xd6.M0(2131749989, str), new h98((Object) px8Var2, (Object) savedStarGift2, (Object) L, (byte) 16), z2);
                        L.H();
                        L.u();
                    }
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = z2;
                        L.v = z2;
                        L.Q = z2;
                        Point point = hl.q;
                        int min = Math.min(point.x, point.y);
                        L.S = min - hl.M(32.0f);
                        L.T = (int) (min * 0.6f);
                        L.a0 = z2;
                        L.h0 = z2;
                        L.c0();
                        kz4Var2.E.getImageReceiver().w0(z2);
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

    @Override // lgc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        acc accVar = (acc) obj;
        px8 px8Var = this.a;
        wja wjaVar = px8Var.a;
        int i = px8Var.b;
        if (px8Var.e != null) {
            Object obj3 = accVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (!px8Var.h) {
                    sya syaVar = new sya(px8Var.getContext(), px8Var.b, wjaVar.c, px8Var.c, null);
                    syaVar.i3 = new fx8(px8Var, (byte) 2);
                    syaVar.M2 = new rb8((Object) px8Var, (Object) savedStarGift, (byte) 15);
                    syaVar.o2(savedStarGift, px8Var.e);
                    syaVar.show();
                    return;
                }
                if (px8Var.d || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                boolean z = savedStarGift.pinned_to_top;
                boolean z2 = !z;
                if (!z && savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = px8Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                }
                if (px8Var.e.q(savedStarGift, z2, true)) {
                    e31.b0(wjaVar.a).Q(R.raw.chats_infotip, 36, xd6.H(',', "GiftsPinLimit", ef7.s1(i).l4.S1.f())).j();
                }
                if (z) {
                    return;
                }
                px8Var.f.y0(0);
            }
        }
    }
}
