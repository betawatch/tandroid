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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ny8 implements qhc, rhc {
    public final /* synthetic */ sy8 a;

    public /* synthetic */ ny8(sy8 sy8Var) {
        this.a = sy8Var;
    }

    @Override // rhc
    public final Boolean e(fdc fdcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        sy8 sy8Var;
        TL_stars.SavedStarGift savedStarGift;
        h05 h05Var;
        final sy8 sy8Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        h05 h05Var2;
        boolean z2;
        String str;
        int i;
        int i2;
        String str2;
        int i3;
        int i4;
        String M0;
        int i5;
        h05 h05Var3;
        LinearLayout linearLayout;
        boolean z3;
        TL_stars.SavedStarGift savedStarGift3;
        sy8 sy8Var3 = this.a;
        int i6 = sy8Var3.b;
        bla blaVar = sy8Var3.a;
        boolean z4 = false;
        int i7 = 0;
        if (sy8Var3.e != null) {
            if (view instanceof h05) {
                Object obj = fdcVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    h05 h05Var4 = (h05) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = blaVar.a;
                    x1b x1bVar = blaVar.e;
                    ix5 L = ix5.L(eVar, view);
                    blaVar.J = L;
                    byte b = 5;
                    byte b2 = 2;
                    if (x1bVar.h()) {
                        if (!sy8Var3.d) {
                            x1bVar.d().size();
                        }
                        ix5 M = L.M();
                        M.b(R.drawable.ic_ab_back, ve6.M0(2131753741, null), new jo1(L, b2), false);
                        M.k();
                        yj3 yj3Var = new yj3(sy8Var3.getContext(), b);
                        LinearLayout linearLayout2 = new LinearLayout(sy8Var3.getContext());
                        yj3Var.addView(linearLayout2);
                        linearLayout2.setOrientation(1);
                        boolean z5 = true;
                        M.r(yj3Var, uxe.o(-1, -2));
                        if (x1bVar.d().size() + 1 < fg7.s1(i6).l4.z.f()) {
                            a8 a8Var = new a8(0, sy8Var3.c, sy8Var3.getContext(), false, false);
                            a8Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
                            int i8 = ctb.E8;
                            a8Var.c(i8, ctb.F8);
                            a8Var.h(0.12f, i8);
                            a8Var.j(ve6.M0(2131750049, null), R.drawable.menu_folder_add, null);
                            a8Var.setOnClickListener(new az4(sy8Var3, L, savedStarGift4, (byte) 17));
                            linearLayout2.addView(a8Var, uxe.o(-1, -2));
                        }
                        ArrayList d = x1bVar.d();
                        int size = d.size();
                        int i9 = 0;
                        LinearLayout linearLayout3 = linearLayout2;
                        while (i9 < size) {
                            int i10 = i9 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i9);
                            ArrayList arrayList = x1bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = arrayList.size();
                            while (true) {
                                if (i7 >= size2) {
                                    h05Var3 = h05Var4;
                                    linearLayout = linearLayout3;
                                    z3 = false;
                                    break;
                                }
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                h05Var3 = h05Var4;
                                if (i2b.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                    linearLayout = linearLayout3;
                                    z3 = z5;
                                    break;
                                }
                                h05Var4 = h05Var3;
                            }
                            a8 a8Var2 = new a8(2, sy8Var3.c, sy8Var3.getContext(), false, false);
                            a8Var2.setChecked(z3);
                            sy8 sy8Var4 = sy8Var3;
                            a8Var2.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
                            int i11 = ctb.E8;
                            a8Var2.c(i11, ctb.F8);
                            a8Var2.h(0.12f, i11);
                            if (tL_starGiftCollection.icon != null) {
                                qy8 qy8Var = new qy8(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = a8Var2.getImageView();
                                savedStarGift3 = savedStarGift4;
                                imageView.addOnAttachStateChangeListener(new wc(qy8Var, z5 ? (byte) 1 : (byte) 0));
                                a8Var2.j(tL_starGiftCollection.title, 0, qy8Var);
                            } else {
                                savedStarGift3 = savedStarGift4;
                                a8Var2.j(tL_starGiftCollection.title, R.drawable.msg_folders, null);
                            }
                            ArrayList arrayList2 = d;
                            int i12 = size;
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            a8Var2.setOnClickListener(new o87(sy8Var4, z3, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout.addView(a8Var2, uxe.o(-1, -2));
                            linearLayout3 = linearLayout;
                            sy8Var3 = sy8Var4;
                            savedStarGift4 = savedStarGift5;
                            d = arrayList2;
                            size = i12;
                            i9 = i10;
                            h05Var4 = h05Var3;
                            z5 = true;
                            i7 = 0;
                        }
                        sy8Var = sy8Var3;
                        savedStarGift = savedStarGift4;
                        h05Var = h05Var4;
                        L.b(R.drawable.msg_addfolder, ve6.M0(2131750348, null), new m10(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        sy8Var = sy8Var3;
                        savedStarGift = savedStarGift4;
                        h05Var = h05Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (!blaVar.c() || sy8Var.d || (savedStarGift.unsaved && savedStarGift.pinned_to_top)) {
                            sy8Var2 = sy8Var;
                            savedStarGift2 = savedStarGift;
                            h05Var2 = h05Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (blaVar.c() && sy8Var2.d) {
                                L.b(R.drawable.tabs_reorder, ve6.M0(2131749983, null), new iy8(sy8Var2, z2 ? (byte) 1 : (byte) 0), false);
                            }
                        } else {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = ve6.M0(2131749822, null);
                                i5 = R.drawable.msg_unpin;
                            } else {
                                str = null;
                                M0 = ve6.M0(2131750028, null);
                                i5 = R.drawable.msg_pin;
                            }
                            sy8 sy8Var5 = sy8Var;
                            int i13 = i5;
                            sy8Var2 = sy8Var5;
                            savedStarGift2 = savedStarGift;
                            h05Var2 = h05Var;
                            z2 = true;
                            L.b(i13, M0, new du8((Object) sy8Var2, (Object) savedStarGift2, (Object) h05Var2, (Object) view, (byte) 5), false);
                            L.l(R.drawable.tabs_reorder, ve6.M0(2131749983, str), new iy8(sy8Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = fg7.s1(i6).N2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (wza.B1(i6, bh3.n(tL_starGiftUnique.owner_id))) {
                            if (wza.D1(i6, tL_starGiftUnique)) {
                                i3 = R.drawable.menu_takeoff;
                                i4 = 2131749817;
                            } else {
                                i3 = R.drawable.menu_wear;
                                i4 = 2131749780;
                            }
                            final byte b3 = 0;
                            L.b(i3, ve6.M0(i4, str), new Runnable() { // from class: jy8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b4 = b3;
                                    TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                    switch (b4) {
                                        case 0:
                                            sy8 sy8Var6 = sy8Var2;
                                            ry8 ry8Var = new ry8(sy8Var6, sy8Var6.getContext(), sy8Var6.b, sy8Var6.a.c, sy8Var6.c, (byte) 0);
                                            ry8Var.i2(savedStarGift6, null);
                                            ry8Var.v2(false);
                                            break;
                                        case 1:
                                            sy8 sy8Var7 = sy8Var2;
                                            ry8 ry8Var2 = new ry8(sy8Var7, sy8Var7.getContext(), sy8Var7.b, sy8Var7.a.c, sy8Var7.c, (byte) 1);
                                            ry8Var2.i2(savedStarGift6, null);
                                            ry8Var2.I1();
                                            break;
                                        default:
                                            sy8 sy8Var8 = sy8Var2;
                                            ry8 ry8Var3 = new ry8(sy8Var8, sy8Var8.getContext(), sy8Var8.b, sy8Var8.a.c, sy8Var8.c, (byte) 2);
                                            ry8Var3.i2(savedStarGift6, null);
                                            ry8Var3.V1();
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.l(R.drawable.msg_link2, ve6.M0(2131751719, str), new is8(sy8Var2, str2, (byte) 22), str2 != null ? z2 ? 1 : 0 : false);
                        boolean z6 = str2 != null ? z2 ? 1 : 0 : false;
                        String M02 = ve6.M0(2131745179, str);
                        final byte b4 = z2 ? (byte) 1 : (byte) 0;
                        L.l(R.drawable.msg_share, M02, new Runnable() { // from class: jy8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b42) {
                                    case 0:
                                        sy8 sy8Var6 = sy8Var2;
                                        ry8 ry8Var = new ry8(sy8Var6, sy8Var6.getContext(), sy8Var6.b, sy8Var6.a.c, sy8Var6.c, (byte) 0);
                                        ry8Var.i2(savedStarGift6, null);
                                        ry8Var.v2(false);
                                        break;
                                    case 1:
                                        sy8 sy8Var7 = sy8Var2;
                                        ry8 ry8Var2 = new ry8(sy8Var7, sy8Var7.getContext(), sy8Var7.b, sy8Var7.a.c, sy8Var7.c, (byte) 1);
                                        ry8Var2.i2(savedStarGift6, null);
                                        ry8Var2.I1();
                                        break;
                                    default:
                                        sy8 sy8Var8 = sy8Var2;
                                        ry8 ry8Var3 = new ry8(sy8Var8, sy8Var8.getContext(), sy8Var8.b, sy8Var8.a.c, sy8Var8.c, (byte) 2);
                                        ry8Var3.i2(savedStarGift6, null);
                                        ry8Var3.V1();
                                        break;
                                }
                            }
                        }, z6);
                    } else {
                        sy8Var2 = sy8Var;
                        savedStarGift2 = savedStarGift;
                        h05Var2 = h05Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (blaVar.c() && sy8Var2.d) {
                            L.b(R.drawable.tabs_reorder, ve6.M0(2131749983, null), new iy8(sy8Var2, (byte) 3), false);
                        }
                    }
                    if (wza.B1(i6, blaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = R.drawable.msg_message;
                            i2 = 2131749919;
                        } else {
                            i = R.drawable.menu_hide_gift;
                            i2 = 2131750138;
                        }
                        z = false;
                        L.b(i, ve6.M0(i2, str), new pa8((Object) sy8Var2, (Object) savedStarGift2, (Object) h05Var2, (byte) 16), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        final byte b5 = 2;
                        L.l(R.drawable.menu_transfer, ve6.M0(2131749856, str), new Runnable() { // from class: jy8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b5;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b42) {
                                    case 0:
                                        sy8 sy8Var6 = sy8Var2;
                                        ry8 ry8Var = new ry8(sy8Var6, sy8Var6.getContext(), sy8Var6.b, sy8Var6.a.c, sy8Var6.c, (byte) 0);
                                        ry8Var.i2(savedStarGift6, null);
                                        ry8Var.v2(false);
                                        break;
                                    case 1:
                                        sy8 sy8Var7 = sy8Var2;
                                        ry8 ry8Var2 = new ry8(sy8Var7, sy8Var7.getContext(), sy8Var7.b, sy8Var7.a.c, sy8Var7.c, (byte) 1);
                                        ry8Var2.i2(savedStarGift6, null);
                                        ry8Var2.I1();
                                        break;
                                    default:
                                        sy8 sy8Var8 = sy8Var2;
                                        ry8 ry8Var3 = new ry8(sy8Var8, sy8Var8.getContext(), sy8Var8.b, sy8Var8.a.c, sy8Var8.c, (byte) 2);
                                        ry8Var3.i2(savedStarGift6, null);
                                        ry8Var3.V1();
                                        break;
                                }
                            }
                        }, bh3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == bgc.h(i6).e() ? z2 : z);
                    }
                    if (x1bVar.h() && sy8Var2.d) {
                        L.b(R.drawable.msg_removefolder, ve6.M0(2131749989, str), new pa8((Object) sy8Var2, (Object) savedStarGift2, (Object) L, (byte) 15), z2);
                        L.H();
                        L.u();
                    }
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = z2;
                        L.v = z2;
                        L.Q = z2;
                        Point point = gl.q;
                        int min = Math.min(point.x, point.y);
                        L.S = min - gl.M(32.0f);
                        L.T = (int) (min * 0.6f);
                        L.a0 = z2;
                        L.h0 = z2;
                        L.c0();
                        h05Var2.E.getImageReceiver().w0(z2);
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

    @Override // qhc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        fdc fdcVar = (fdc) obj;
        sy8 sy8Var = this.a;
        bla blaVar = sy8Var.a;
        int i = sy8Var.b;
        if (sy8Var.e != null) {
            Object obj3 = fdcVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (!sy8Var.h) {
                    wza wzaVar = new wza(sy8Var.getContext(), sy8Var.b, blaVar.c, sy8Var.c, null);
                    wzaVar.e3 = new iy8(sy8Var, (byte) 2);
                    wzaVar.I2 = new vc8((Object) sy8Var, (Object) savedStarGift, (byte) 15);
                    wzaVar.i2(savedStarGift, sy8Var.e);
                    wzaVar.show();
                    return;
                }
                if (sy8Var.d || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                boolean z = savedStarGift.pinned_to_top;
                boolean z2 = !z;
                if (!z && savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = sy8Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                }
                if (sy8Var.e.q(savedStarGift, z2, true)) {
                    p31.b0(blaVar.a).Q(R.raw.chats_infotip, 36, ve6.H(',', "GiftsPinLimit", fg7.s1(i).l4.S1.f())).j();
                }
                if (z) {
                    return;
                }
                sy8Var.f.z0(0);
            }
        }
    }
}
