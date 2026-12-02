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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oy8 implements thc, uhc {
    public final /* synthetic */ ty8 a;

    public /* synthetic */ oy8(ty8 ty8Var) {
        this.a = ty8Var;
    }

    @Override // uhc
    public final Boolean e(hdc hdcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        ty8 ty8Var;
        TL_stars.SavedStarGift savedStarGift;
        g05 g05Var;
        final ty8 ty8Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        g05 g05Var2;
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
        g05 g05Var3;
        boolean z3;
        TL_stars.SavedStarGift savedStarGift3;
        ty8 ty8Var3 = this.a;
        int i6 = ty8Var3.b;
        cla claVar = ty8Var3.a;
        boolean z4 = false;
        int i7 = 0;
        if (ty8Var3.e != null) {
            if (view instanceof g05) {
                Object obj = hdcVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    g05 g05Var4 = (g05) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = claVar.a;
                    z1b z1bVar = claVar.e;
                    hx5 L = hx5.L(eVar, view);
                    claVar.J = L;
                    byte b = 5;
                    byte b2 = 2;
                    if (z1bVar.h()) {
                        if (!ty8Var3.d) {
                            z1bVar.d().size();
                        }
                        hx5 M = L.M();
                        M.b(R.drawable.ic_ab_back, ue6.M0(2131753741, null), new jo1(L, b2), false);
                        M.k();
                        yj3 yj3Var = new yj3(ty8Var3.getContext(), b);
                        LinearLayout linearLayout = new LinearLayout(ty8Var3.getContext());
                        yj3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z5 = true;
                        M.r(yj3Var, vxe.o(-1, -2));
                        if (z1bVar.d().size() + 1 < fg7.s1(i6).l4.z.f()) {
                            a8 a8Var = new a8(0, ty8Var3.c, ty8Var3.getContext(), false, false);
                            a8Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
                            int i8 = etb.E8;
                            a8Var.c(i8, etb.F8);
                            a8Var.h(0.12f, i8);
                            a8Var.j(ue6.M0(2131750049, null), R.drawable.menu_folder_add, null);
                            a8Var.setOnClickListener(new zy4(ty8Var3, L, savedStarGift4, (byte) 17));
                            linearLayout.addView(a8Var, vxe.o(-1, -2));
                        }
                        ArrayList d = z1bVar.d();
                        int size = d.size();
                        int i9 = 0;
                        LinearLayout linearLayout2 = linearLayout;
                        while (i9 < size) {
                            int i10 = i9 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i9);
                            ArrayList arrayList = z1bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = arrayList.size();
                            while (true) {
                                if (i7 >= size2) {
                                    g05Var3 = g05Var4;
                                    z3 = false;
                                    break;
                                }
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                g05Var3 = g05Var4;
                                if (j2b.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                    z3 = z5;
                                    break;
                                }
                                g05Var4 = g05Var3;
                            }
                            a8 a8Var2 = new a8(2, ty8Var3.c, ty8Var3.getContext(), false, false);
                            a8Var2.setChecked(z3);
                            ty8 ty8Var4 = ty8Var3;
                            a8Var2.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
                            int i11 = etb.E8;
                            a8Var2.c(i11, etb.F8);
                            a8Var2.h(0.12f, i11);
                            if (tL_starGiftCollection.icon != null) {
                                ry8 ry8Var = new ry8(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = a8Var2.getImageView();
                                savedStarGift3 = savedStarGift4;
                                imageView.addOnAttachStateChangeListener(new wc(ry8Var, z5 ? (byte) 1 : (byte) 0));
                                a8Var2.j(tL_starGiftCollection.title, 0, ry8Var);
                            } else {
                                savedStarGift3 = savedStarGift4;
                                a8Var2.j(tL_starGiftCollection.title, R.drawable.msg_folders, null);
                            }
                            ArrayList arrayList2 = d;
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            boolean z6 = z3;
                            LinearLayout linearLayout3 = linearLayout2;
                            a8Var2.setOnClickListener(new n87(ty8Var4, z6, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout3.addView(a8Var2, vxe.o(-1, -2));
                            savedStarGift4 = savedStarGift5;
                            d = arrayList2;
                            size = size;
                            i9 = i10;
                            z5 = true;
                            i7 = 0;
                            ty8Var3 = ty8Var4;
                            linearLayout2 = linearLayout3;
                            g05Var4 = g05Var3;
                        }
                        ty8Var = ty8Var3;
                        savedStarGift = savedStarGift4;
                        g05Var = g05Var4;
                        L.b(R.drawable.msg_addfolder, ue6.M0(2131750348, null), new m10(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        ty8Var = ty8Var3;
                        savedStarGift = savedStarGift4;
                        g05Var = g05Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (!claVar.c() || ty8Var.d || (savedStarGift.unsaved && savedStarGift.pinned_to_top)) {
                            ty8Var2 = ty8Var;
                            savedStarGift2 = savedStarGift;
                            g05Var2 = g05Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (claVar.c() && ty8Var2.d) {
                                L.b(R.drawable.tabs_reorder, ue6.M0(2131749983, null), new jy8(ty8Var2, z2 ? (byte) 1 : (byte) 0), false);
                            }
                        } else {
                            if (savedStarGift.pinned_to_top) {
                                str3 = null;
                                M0 = ue6.M0(2131749822, null);
                                i5 = R.drawable.msg_unpin;
                            } else {
                                str3 = null;
                                M0 = ue6.M0(2131750028, null);
                                i5 = R.drawable.msg_pin;
                            }
                            int i12 = i5;
                            TL_stars.SavedStarGift savedStarGift6 = savedStarGift;
                            str = str3;
                            savedStarGift2 = savedStarGift6;
                            ty8Var2 = ty8Var;
                            g05Var2 = g05Var;
                            z2 = true;
                            L.b(i12, M0, new eu8((Object) ty8Var2, (Object) savedStarGift2, (Object) g05Var2, (Object) view, (byte) 5), false);
                            L.l(R.drawable.tabs_reorder, ue6.M0(2131749983, str), new jy8(ty8Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = fg7.s1(i6).N2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (xza.B1(i6, bh3.n(tL_starGiftUnique.owner_id))) {
                            if (xza.D1(i6, tL_starGiftUnique)) {
                                i3 = R.drawable.menu_takeoff;
                                i4 = 2131749817;
                            } else {
                                i3 = R.drawable.menu_wear;
                                i4 = 2131749780;
                            }
                            final byte b3 = 0;
                            L.b(i3, ue6.M0(i4, str), new Runnable() { // from class: ky8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b4 = b3;
                                    TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                    switch (b4) {
                                        case 0:
                                            ty8 ty8Var5 = ty8Var2;
                                            sy8 sy8Var = new sy8(ty8Var5, ty8Var5.getContext(), ty8Var5.b, ty8Var5.a.c, ty8Var5.c, (byte) 0);
                                            sy8Var.i2(savedStarGift7, null);
                                            sy8Var.v2(false);
                                            break;
                                        case 1:
                                            ty8 ty8Var6 = ty8Var2;
                                            sy8 sy8Var2 = new sy8(ty8Var6, ty8Var6.getContext(), ty8Var6.b, ty8Var6.a.c, ty8Var6.c, (byte) 1);
                                            sy8Var2.i2(savedStarGift7, null);
                                            sy8Var2.I1();
                                            break;
                                        default:
                                            ty8 ty8Var7 = ty8Var2;
                                            sy8 sy8Var3 = new sy8(ty8Var7, ty8Var7.getContext(), ty8Var7.b, ty8Var7.a.c, ty8Var7.c, (byte) 2);
                                            sy8Var3.i2(savedStarGift7, null);
                                            sy8Var3.V1();
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.l(R.drawable.msg_link2, ue6.M0(2131751719, str), new yr8(ty8Var2, str2, (byte) 23), str2 != null ? z2 ? 1 : 0 : false);
                        boolean z7 = str2 != null ? z2 ? 1 : 0 : false;
                        String M02 = ue6.M0(2131745174, str);
                        final byte b4 = z2 ? (byte) 1 : (byte) 0;
                        L.l(R.drawable.msg_share, M02, new Runnable() { // from class: ky8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                switch (b42) {
                                    case 0:
                                        ty8 ty8Var5 = ty8Var2;
                                        sy8 sy8Var = new sy8(ty8Var5, ty8Var5.getContext(), ty8Var5.b, ty8Var5.a.c, ty8Var5.c, (byte) 0);
                                        sy8Var.i2(savedStarGift7, null);
                                        sy8Var.v2(false);
                                        break;
                                    case 1:
                                        ty8 ty8Var6 = ty8Var2;
                                        sy8 sy8Var2 = new sy8(ty8Var6, ty8Var6.getContext(), ty8Var6.b, ty8Var6.a.c, ty8Var6.c, (byte) 1);
                                        sy8Var2.i2(savedStarGift7, null);
                                        sy8Var2.I1();
                                        break;
                                    default:
                                        ty8 ty8Var7 = ty8Var2;
                                        sy8 sy8Var3 = new sy8(ty8Var7, ty8Var7.getContext(), ty8Var7.b, ty8Var7.a.c, ty8Var7.c, (byte) 2);
                                        sy8Var3.i2(savedStarGift7, null);
                                        sy8Var3.V1();
                                        break;
                                }
                            }
                        }, z7);
                    } else {
                        ty8Var2 = ty8Var;
                        savedStarGift2 = savedStarGift;
                        g05Var2 = g05Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (claVar.c() && ty8Var2.d) {
                            L.b(R.drawable.tabs_reorder, ue6.M0(2131749983, null), new jy8(ty8Var2, (byte) 3), false);
                        }
                    }
                    if (xza.B1(i6, claVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = R.drawable.msg_message;
                            i2 = 2131749919;
                        } else {
                            i = R.drawable.menu_hide_gift;
                            i2 = 2131750138;
                        }
                        z = false;
                        L.b(i, ue6.M0(i2, str), new la8((Object) ty8Var2, (Object) savedStarGift2, (Object) g05Var2, (byte) 17), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        final byte b5 = 2;
                        L.l(R.drawable.menu_transfer, ue6.M0(2131749856, str), new Runnable() { // from class: ky8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b5;
                                TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                switch (b42) {
                                    case 0:
                                        ty8 ty8Var5 = ty8Var2;
                                        sy8 sy8Var = new sy8(ty8Var5, ty8Var5.getContext(), ty8Var5.b, ty8Var5.a.c, ty8Var5.c, (byte) 0);
                                        sy8Var.i2(savedStarGift7, null);
                                        sy8Var.v2(false);
                                        break;
                                    case 1:
                                        ty8 ty8Var6 = ty8Var2;
                                        sy8 sy8Var2 = new sy8(ty8Var6, ty8Var6.getContext(), ty8Var6.b, ty8Var6.a.c, ty8Var6.c, (byte) 1);
                                        sy8Var2.i2(savedStarGift7, null);
                                        sy8Var2.I1();
                                        break;
                                    default:
                                        ty8 ty8Var7 = ty8Var2;
                                        sy8 sy8Var3 = new sy8(ty8Var7, ty8Var7.getContext(), ty8Var7.b, ty8Var7.a.c, ty8Var7.c, (byte) 2);
                                        sy8Var3.i2(savedStarGift7, null);
                                        sy8Var3.V1();
                                        break;
                                }
                            }
                        }, bh3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == dgc.h(i6).e() ? z2 : z);
                    }
                    if (z1bVar.h() && ty8Var2.d) {
                        L.b(R.drawable.msg_removefolder, ue6.M0(2131749989, str), new la8((Object) ty8Var2, (Object) savedStarGift2, (Object) L, (byte) 16), z2);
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
                        g05Var2.E.getImageReceiver().w0(z2);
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

    @Override // thc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        hdc hdcVar = (hdc) obj;
        ty8 ty8Var = this.a;
        cla claVar = ty8Var.a;
        int i = ty8Var.b;
        if (ty8Var.e != null) {
            Object obj3 = hdcVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (!ty8Var.h) {
                    xza xzaVar = new xza(ty8Var.getContext(), ty8Var.b, claVar.c, ty8Var.c, null);
                    xzaVar.e3 = new jy8(ty8Var, (byte) 2);
                    xzaVar.I2 = new wc8((Object) ty8Var, (Object) savedStarGift, (byte) 15);
                    xzaVar.i2(savedStarGift, ty8Var.e);
                    xzaVar.show();
                    return;
                }
                if (ty8Var.d || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                boolean z = savedStarGift.pinned_to_top;
                boolean z2 = !z;
                if (!z && savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = ty8Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                }
                if (ty8Var.e.q(savedStarGift, z2, true)) {
                    p31.b0(claVar.a).Q(R.raw.chats_infotip, 36, ue6.H(',', "GiftsPinLimit", fg7.s1(i).l4.S1.f())).j();
                }
                if (z) {
                    return;
                }
                ty8Var.f.z0(0);
            }
        }
    }
}
