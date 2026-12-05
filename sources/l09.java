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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l09 implements dkc, ekc {
    public final /* synthetic */ s09 a;

    public /* synthetic */ l09(s09 s09Var) {
        this.a = s09Var;
    }

    @Override // ekc
    public final Boolean e(rfc rfcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        s09 s09Var;
        TL_stars.SavedStarGift savedStarGift;
        k15 k15Var;
        final s09 s09Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        k15 k15Var2;
        boolean z2;
        String str;
        int i;
        int i2;
        String str2;
        int i3;
        int i4;
        String M0;
        int i5;
        k15 k15Var3;
        LinearLayout linearLayout;
        boolean z3;
        TL_stars.SavedStarGift savedStarGift3;
        s09 s09Var3 = this.a;
        int i6 = s09Var3.b;
        ana anaVar = s09Var3.a;
        boolean z4 = false;
        int i7 = 0;
        if (s09Var3.e != null) {
            if (view instanceof k15) {
                Object obj = rfcVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    k15 k15Var4 = (k15) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = anaVar.a;
                    e4b e4bVar = anaVar.e;
                    ny5 L = ny5.L(eVar, view);
                    anaVar.J = L;
                    byte b = 2;
                    if (e4bVar.h()) {
                        if (!s09Var3.d) {
                            e4bVar.d().size();
                        }
                        ny5 M = L.M();
                        M.b(R.drawable.ic_ab_back, ag6.M0(2131753741, null), new oo1(L, b), false);
                        M.k();
                        rk3 rk3Var = new rk3(s09Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout2 = new LinearLayout(s09Var3.getContext());
                        rk3Var.addView(linearLayout2);
                        linearLayout2.setOrientation(1);
                        boolean z5 = true;
                        M.r(rk3Var, j0f.o(-1, -2));
                        if (e4bVar.d().size() + 1 < kh7.s1(i6).n4.B.f()) {
                            b8 b8Var = new b8(0, s09Var3.c, s09Var3.getContext(), false, false);
                            b8Var.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
                            int i8 = lvb.E8;
                            b8Var.c(i8, lvb.F8);
                            b8Var.h(0.12f, i8);
                            b8Var.j(ag6.M0(2131750049, null), R.drawable.menu_folder_add, null);
                            b8Var.setOnClickListener(new d05(s09Var3, L, savedStarGift4, (byte) 17));
                            linearLayout2.addView(b8Var, j0f.o(-1, -2));
                        }
                        ArrayList d = e4bVar.d();
                        int size = d.size();
                        int i9 = 0;
                        LinearLayout linearLayout3 = linearLayout2;
                        while (i9 < size) {
                            int i10 = i9 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i9);
                            ArrayList arrayList = e4bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = arrayList.size();
                            while (true) {
                                if (i7 >= size2) {
                                    k15Var3 = k15Var4;
                                    linearLayout = linearLayout3;
                                    z3 = false;
                                    break;
                                }
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                k15Var3 = k15Var4;
                                if (o4b.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                    linearLayout = linearLayout3;
                                    z3 = z5;
                                    break;
                                }
                                k15Var4 = k15Var3;
                            }
                            b8 b8Var2 = new b8(2, s09Var3.c, s09Var3.getContext(), false, false);
                            b8Var2.setChecked(z3);
                            s09 s09Var4 = s09Var3;
                            b8Var2.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
                            int i11 = lvb.E8;
                            b8Var2.c(i11, lvb.F8);
                            b8Var2.h(0.12f, i11);
                            if (tL_starGiftCollection.icon != null) {
                                q09 q09Var = new q09(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = b8Var2.getImageView();
                                savedStarGift3 = savedStarGift4;
                                imageView.addOnAttachStateChangeListener(new fd(q09Var, z5 ? (byte) 1 : (byte) 0));
                                b8Var2.j(tL_starGiftCollection.title, 0, q09Var);
                            } else {
                                savedStarGift3 = savedStarGift4;
                                b8Var2.j(tL_starGiftCollection.title, R.drawable.msg_folders, null);
                            }
                            ArrayList arrayList2 = d;
                            int i12 = size;
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            b8Var2.setOnClickListener(new s97(s09Var4, z3, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout.addView(b8Var2, j0f.o(-1, -2));
                            linearLayout3 = linearLayout;
                            s09Var3 = s09Var4;
                            savedStarGift4 = savedStarGift5;
                            d = arrayList2;
                            size = i12;
                            i9 = i10;
                            k15Var4 = k15Var3;
                            z5 = true;
                            i7 = 0;
                        }
                        s09Var = s09Var3;
                        savedStarGift = savedStarGift4;
                        k15Var = k15Var4;
                        L.b(R.drawable.msg_addfolder, ag6.M0(2131750348, null), new a20(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        s09Var = s09Var3;
                        savedStarGift = savedStarGift4;
                        k15Var = k15Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (!anaVar.c() || s09Var.d || (savedStarGift.unsaved && savedStarGift.pinned_to_top)) {
                            s09Var2 = s09Var;
                            savedStarGift2 = savedStarGift;
                            k15Var2 = k15Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (anaVar.c() && s09Var2.d) {
                                L.b(R.drawable.tabs_reorder, ag6.M0(2131749983, null), new i09(s09Var2, z2 ? (byte) 1 : (byte) 0), false);
                            }
                        } else {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = ag6.M0(2131749822, null);
                                i5 = R.drawable.msg_unpin;
                            } else {
                                str = null;
                                M0 = ag6.M0(2131750028, null);
                                i5 = R.drawable.msg_pin;
                            }
                            s09 s09Var5 = s09Var;
                            int i13 = i5;
                            s09Var2 = s09Var5;
                            savedStarGift2 = savedStarGift;
                            k15Var2 = k15Var;
                            z2 = true;
                            L.b(i13, M0, new bw8((Object) s09Var2, (Object) savedStarGift2, (Object) k15Var2, (Object) view, (byte) 5), false);
                            L.l(R.drawable.tabs_reorder, ag6.M0(2131749983, str), new i09(s09Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = kh7.s1(i6).P2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (d2b.B1(i6, uh3.n(tL_starGiftUnique.owner_id))) {
                            if (d2b.D1(i6, tL_starGiftUnique)) {
                                i3 = R.drawable.menu_takeoff;
                                i4 = 2131749817;
                            } else {
                                i3 = R.drawable.menu_wear;
                                i4 = 2131749780;
                            }
                            final byte b2 = 0;
                            L.b(i3, ag6.M0(i4, str), new Runnable() { // from class: j09
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                    switch (b3) {
                                        case 0:
                                            s09 s09Var6 = s09Var2;
                                            r09 r09Var = new r09(s09Var6, s09Var6.getContext(), s09Var6.b, s09Var6.a.c, s09Var6.c, (byte) 0);
                                            r09Var.i2(savedStarGift6, null);
                                            r09Var.v2(false);
                                            break;
                                        case 1:
                                            s09 s09Var7 = s09Var2;
                                            r09 r09Var2 = new r09(s09Var7, s09Var7.getContext(), s09Var7.b, s09Var7.a.c, s09Var7.c, (byte) 1);
                                            r09Var2.i2(savedStarGift6, null);
                                            r09Var2.I1();
                                            break;
                                        default:
                                            s09 s09Var8 = s09Var2;
                                            r09 r09Var3 = new r09(s09Var8, s09Var8.getContext(), s09Var8.b, s09Var8.a.c, s09Var8.c, (byte) 2);
                                            r09Var3.i2(savedStarGift6, null);
                                            r09Var3.V1();
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.l(R.drawable.msg_link2, ag6.M0(2131751719, str), new qy8(s09Var2, str2, (byte) 3), str2 != null ? z2 ? 1 : 0 : false);
                        boolean z6 = str2 != null ? z2 ? 1 : 0 : false;
                        String M02 = ag6.M0(2131745131, str);
                        final byte b3 = z2 ? (byte) 1 : (byte) 0;
                        L.l(R.drawable.msg_share, M02, new Runnable() { // from class: j09
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b32) {
                                    case 0:
                                        s09 s09Var6 = s09Var2;
                                        r09 r09Var = new r09(s09Var6, s09Var6.getContext(), s09Var6.b, s09Var6.a.c, s09Var6.c, (byte) 0);
                                        r09Var.i2(savedStarGift6, null);
                                        r09Var.v2(false);
                                        break;
                                    case 1:
                                        s09 s09Var7 = s09Var2;
                                        r09 r09Var2 = new r09(s09Var7, s09Var7.getContext(), s09Var7.b, s09Var7.a.c, s09Var7.c, (byte) 1);
                                        r09Var2.i2(savedStarGift6, null);
                                        r09Var2.I1();
                                        break;
                                    default:
                                        s09 s09Var8 = s09Var2;
                                        r09 r09Var3 = new r09(s09Var8, s09Var8.getContext(), s09Var8.b, s09Var8.a.c, s09Var8.c, (byte) 2);
                                        r09Var3.i2(savedStarGift6, null);
                                        r09Var3.V1();
                                        break;
                                }
                            }
                        }, z6);
                    } else {
                        s09Var2 = s09Var;
                        savedStarGift2 = savedStarGift;
                        k15Var2 = k15Var;
                        byte b4 = 3;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (anaVar.c() && s09Var2.d) {
                            L.b(R.drawable.tabs_reorder, ag6.M0(2131749983, null), new i09(s09Var2, b4), false);
                        }
                    }
                    if (d2b.B1(i6, anaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = R.drawable.msg_message;
                            i2 = 2131749919;
                        } else {
                            i = R.drawable.menu_hide_gift;
                            i2 = 2131750138;
                        }
                        z = false;
                        L.b(i, ag6.M0(i2, str), new bc8((Object) s09Var2, (Object) savedStarGift2, (Object) k15Var2, (byte) 17), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        final byte b5 = 2;
                        L.l(R.drawable.menu_transfer, ag6.M0(2131749856, str), new Runnable() { // from class: j09
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b5;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b32) {
                                    case 0:
                                        s09 s09Var6 = s09Var2;
                                        r09 r09Var = new r09(s09Var6, s09Var6.getContext(), s09Var6.b, s09Var6.a.c, s09Var6.c, (byte) 0);
                                        r09Var.i2(savedStarGift6, null);
                                        r09Var.v2(false);
                                        break;
                                    case 1:
                                        s09 s09Var7 = s09Var2;
                                        r09 r09Var2 = new r09(s09Var7, s09Var7.getContext(), s09Var7.b, s09Var7.a.c, s09Var7.c, (byte) 1);
                                        r09Var2.i2(savedStarGift6, null);
                                        r09Var2.I1();
                                        break;
                                    default:
                                        s09 s09Var8 = s09Var2;
                                        r09 r09Var3 = new r09(s09Var8, s09Var8.getContext(), s09Var8.b, s09Var8.a.c, s09Var8.c, (byte) 2);
                                        r09Var3.i2(savedStarGift6, null);
                                        r09Var3.V1();
                                        break;
                                }
                            }
                        }, uh3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == nic.h(i6).e() ? z2 : z);
                    }
                    if (e4bVar.h() && s09Var2.d) {
                        L.b(R.drawable.msg_removefolder, ag6.M0(2131749989, str), new bc8((Object) s09Var2, (Object) savedStarGift2, (Object) L, (byte) 18), z2);
                        L.H();
                        L.u();
                    }
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = z2;
                        L.v = z2;
                        L.R = z2;
                        Point point = pl.q;
                        int min = Math.min(point.x, point.y);
                        L.T = min - pl.M(32.0f);
                        L.U = (int) (min * 0.6f);
                        L.f0 = z2;
                        L.n0 = z2;
                        L.c0();
                        k15Var2.E.getImageReceiver().w0(z2);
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

    @Override // dkc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        rfc rfcVar = (rfc) obj;
        s09 s09Var = this.a;
        ana anaVar = s09Var.a;
        int i = s09Var.b;
        if (s09Var.e != null) {
            Object obj3 = rfcVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (!s09Var.h) {
                    d2b d2bVar = new d2b(s09Var.getContext(), s09Var.b, anaVar.c, s09Var.c, null);
                    d2bVar.e3 = new i09(s09Var, (byte) 2);
                    d2bVar.I2 = new ue8((Object) s09Var, (Object) savedStarGift, (byte) 15);
                    d2bVar.i2(savedStarGift, s09Var.e);
                    d2bVar.show();
                    return;
                }
                if (s09Var.d || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                boolean z = savedStarGift.pinned_to_top;
                boolean z2 = !z;
                if (!z && savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = s09Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                }
                if (s09Var.e.r(savedStarGift, z2, true)) {
                    c41.b0(anaVar.a).Q(R.raw.chats_infotip, 36, ag6.H(',', "GiftsPinLimit", kh7.s1(i).n4.U1.f())).j();
                }
                if (z) {
                    return;
                }
                s09Var.f.z0(0);
            }
        }
    }
}
