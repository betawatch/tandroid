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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ez8 implements oic, pic {
    public final /* synthetic */ lz8 a;

    public /* synthetic */ ez8(lz8 lz8Var) {
        this.a = lz8Var;
    }

    @Override // pic
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        lz8 lz8Var;
        TL_stars.SavedStarGift savedStarGift;
        c15 c15Var;
        final lz8 lz8Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        c15 c15Var2;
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
        c15 c15Var3;
        boolean z3;
        TL_stars.SavedStarGift savedStarGift3;
        lz8 lz8Var3 = this.a;
        int i6 = lz8Var3.b;
        sla slaVar = lz8Var3.a;
        boolean z4 = false;
        int i7 = 0;
        if (lz8Var3.e != null) {
            if (view instanceof c15) {
                Object obj = cecVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    c15 c15Var4 = (c15) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = slaVar.a;
                    s2b s2bVar = slaVar.e;
                    dy5 L = dy5.L(eVar, view);
                    slaVar.J = L;
                    byte b = 5;
                    byte b2 = 2;
                    if (s2bVar.h()) {
                        if (!lz8Var3.d) {
                            s2bVar.d().size();
                        }
                        dy5 M = L.M();
                        M.b(R.drawable.ic_ab_back, qf6.M0(2131753741, null), new jo1(L, b2), false);
                        M.k();
                        sk3 sk3Var = new sk3(lz8Var3.getContext(), b);
                        LinearLayout linearLayout = new LinearLayout(lz8Var3.getContext());
                        sk3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z5 = true;
                        M.r(sk3Var, sye.o(-1, -2));
                        if (s2bVar.d().size() + 1 < ah7.s1(i6).n4.A.f()) {
                            a8 a8Var = new a8(0, lz8Var3.c, lz8Var3.getContext(), false, false);
                            a8Var.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
                            int i8 = wtb.E8;
                            a8Var.c(i8, wtb.F8);
                            a8Var.h(0.12f, i8);
                            a8Var.j(qf6.M0(2131750049, null), R.drawable.menu_folder_add, null);
                            a8Var.setOnClickListener(new vz4(lz8Var3, L, savedStarGift4, (byte) 17));
                            linearLayout.addView(a8Var, sye.o(-1, -2));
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
                                    c15Var3 = c15Var4;
                                    z3 = false;
                                    break;
                                }
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                c15Var3 = c15Var4;
                                if (c3b.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                    z3 = z5;
                                    break;
                                }
                                c15Var4 = c15Var3;
                            }
                            a8 a8Var2 = new a8(2, lz8Var3.c, lz8Var3.getContext(), false, false);
                            a8Var2.setChecked(z3);
                            lz8 lz8Var4 = lz8Var3;
                            a8Var2.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
                            int i11 = wtb.E8;
                            a8Var2.c(i11, wtb.F8);
                            a8Var2.h(0.12f, i11);
                            if (tL_starGiftCollection.icon != null) {
                                jz8 jz8Var = new jz8(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = a8Var2.getImageView();
                                savedStarGift3 = savedStarGift4;
                                imageView.addOnAttachStateChangeListener(new fd(jz8Var, z5 ? (byte) 1 : (byte) 0));
                                a8Var2.j(tL_starGiftCollection.title, 0, jz8Var);
                            } else {
                                savedStarGift3 = savedStarGift4;
                                a8Var2.j(tL_starGiftCollection.title, R.drawable.msg_folders, null);
                            }
                            ArrayList arrayList2 = d;
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            boolean z6 = z3;
                            LinearLayout linearLayout3 = linearLayout2;
                            a8Var2.setOnClickListener(new i97(lz8Var4, z6, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout3.addView(a8Var2, sye.o(-1, -2));
                            savedStarGift4 = savedStarGift5;
                            d = arrayList2;
                            size = size;
                            i9 = i10;
                            z5 = true;
                            i7 = 0;
                            lz8Var3 = lz8Var4;
                            linearLayout2 = linearLayout3;
                            c15Var4 = c15Var3;
                        }
                        lz8Var = lz8Var3;
                        savedStarGift = savedStarGift4;
                        c15Var = c15Var4;
                        L.b(R.drawable.msg_addfolder, qf6.M0(2131750348, null), new a20(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        lz8Var = lz8Var3;
                        savedStarGift = savedStarGift4;
                        c15Var = c15Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (!slaVar.c() || lz8Var.d || (savedStarGift.unsaved && savedStarGift.pinned_to_top)) {
                            lz8Var2 = lz8Var;
                            savedStarGift2 = savedStarGift;
                            c15Var2 = c15Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (slaVar.c() && lz8Var2.d) {
                                L.b(R.drawable.tabs_reorder, qf6.M0(2131749983, null), new bz8(lz8Var2, z2 ? (byte) 1 : (byte) 0), false);
                            }
                        } else {
                            if (savedStarGift.pinned_to_top) {
                                str3 = null;
                                M0 = qf6.M0(2131749822, null);
                                i5 = R.drawable.msg_unpin;
                            } else {
                                str3 = null;
                                M0 = qf6.M0(2131750028, null);
                                i5 = R.drawable.msg_pin;
                            }
                            int i12 = i5;
                            TL_stars.SavedStarGift savedStarGift6 = savedStarGift;
                            str = str3;
                            savedStarGift2 = savedStarGift6;
                            lz8Var2 = lz8Var;
                            c15Var2 = c15Var;
                            z2 = true;
                            L.b(i12, M0, new uu8((Object) lz8Var2, (Object) savedStarGift2, (Object) c15Var2, (Object) view, (byte) 5), false);
                            L.l(R.drawable.tabs_reorder, qf6.M0(2131749983, str), new bz8(lz8Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = ah7.s1(i6).P2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (q0b.B1(i6, vh3.n(tL_starGiftUnique.owner_id))) {
                            if (q0b.D1(i6, tL_starGiftUnique)) {
                                i3 = R.drawable.menu_takeoff;
                                i4 = 2131749817;
                            } else {
                                i3 = R.drawable.menu_wear;
                                i4 = 2131749780;
                            }
                            final byte b3 = 0;
                            L.b(i3, qf6.M0(i4, str), new Runnable() { // from class: cz8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b4 = b3;
                                    TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                    switch (b4) {
                                        case 0:
                                            lz8 lz8Var5 = lz8Var2;
                                            kz8 kz8Var = new kz8(lz8Var5, lz8Var5.getContext(), lz8Var5.b, lz8Var5.a.c, lz8Var5.c, (byte) 0);
                                            kz8Var.i2(savedStarGift7, null);
                                            kz8Var.v2(false);
                                            break;
                                        case 1:
                                            lz8 lz8Var6 = lz8Var2;
                                            kz8 kz8Var2 = new kz8(lz8Var6, lz8Var6.getContext(), lz8Var6.b, lz8Var6.a.c, lz8Var6.c, (byte) 1);
                                            kz8Var2.i2(savedStarGift7, null);
                                            kz8Var2.I1();
                                            break;
                                        default:
                                            lz8 lz8Var7 = lz8Var2;
                                            kz8 kz8Var3 = new kz8(lz8Var7, lz8Var7.getContext(), lz8Var7.b, lz8Var7.a.c, lz8Var7.c, (byte) 2);
                                            kz8Var3.i2(savedStarGift7, null);
                                            kz8Var3.V1();
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.l(R.drawable.msg_link2, qf6.M0(2131751719, str), new ns8(lz8Var2, str2, (byte) 23), str2 != null ? z2 ? 1 : 0 : false);
                        boolean z7 = str2 != null ? z2 ? 1 : 0 : false;
                        String M02 = qf6.M0(2131745172, str);
                        final byte b4 = z2 ? (byte) 1 : (byte) 0;
                        L.l(R.drawable.msg_share, M02, new Runnable() { // from class: cz8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                switch (b42) {
                                    case 0:
                                        lz8 lz8Var5 = lz8Var2;
                                        kz8 kz8Var = new kz8(lz8Var5, lz8Var5.getContext(), lz8Var5.b, lz8Var5.a.c, lz8Var5.c, (byte) 0);
                                        kz8Var.i2(savedStarGift7, null);
                                        kz8Var.v2(false);
                                        break;
                                    case 1:
                                        lz8 lz8Var6 = lz8Var2;
                                        kz8 kz8Var2 = new kz8(lz8Var6, lz8Var6.getContext(), lz8Var6.b, lz8Var6.a.c, lz8Var6.c, (byte) 1);
                                        kz8Var2.i2(savedStarGift7, null);
                                        kz8Var2.I1();
                                        break;
                                    default:
                                        lz8 lz8Var7 = lz8Var2;
                                        kz8 kz8Var3 = new kz8(lz8Var7, lz8Var7.getContext(), lz8Var7.b, lz8Var7.a.c, lz8Var7.c, (byte) 2);
                                        kz8Var3.i2(savedStarGift7, null);
                                        kz8Var3.V1();
                                        break;
                                }
                            }
                        }, z7);
                    } else {
                        lz8Var2 = lz8Var;
                        savedStarGift2 = savedStarGift;
                        c15Var2 = c15Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (slaVar.c() && lz8Var2.d) {
                            L.b(R.drawable.tabs_reorder, qf6.M0(2131749983, null), new bz8(lz8Var2, (byte) 3), false);
                        }
                    }
                    if (q0b.B1(i6, slaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = R.drawable.msg_message;
                            i2 = 2131749919;
                        } else {
                            i = R.drawable.menu_hide_gift;
                            i2 = 2131750138;
                        }
                        z = false;
                        L.b(i, qf6.M0(i2, str), new bb8((Object) lz8Var2, (Object) savedStarGift2, (Object) c15Var2, (byte) 16), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        final byte b5 = 2;
                        L.l(R.drawable.menu_transfer, qf6.M0(2131749856, str), new Runnable() { // from class: cz8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b5;
                                TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                switch (b42) {
                                    case 0:
                                        lz8 lz8Var5 = lz8Var2;
                                        kz8 kz8Var = new kz8(lz8Var5, lz8Var5.getContext(), lz8Var5.b, lz8Var5.a.c, lz8Var5.c, (byte) 0);
                                        kz8Var.i2(savedStarGift7, null);
                                        kz8Var.v2(false);
                                        break;
                                    case 1:
                                        lz8 lz8Var6 = lz8Var2;
                                        kz8 kz8Var2 = new kz8(lz8Var6, lz8Var6.getContext(), lz8Var6.b, lz8Var6.a.c, lz8Var6.c, (byte) 1);
                                        kz8Var2.i2(savedStarGift7, null);
                                        kz8Var2.I1();
                                        break;
                                    default:
                                        lz8 lz8Var7 = lz8Var2;
                                        kz8 kz8Var3 = new kz8(lz8Var7, lz8Var7.getContext(), lz8Var7.b, lz8Var7.a.c, lz8Var7.c, (byte) 2);
                                        kz8Var3.i2(savedStarGift7, null);
                                        kz8Var3.V1();
                                        break;
                                }
                            }
                        }, vh3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == ygc.h(i6).e() ? z2 : z);
                    }
                    if (s2bVar.h() && lz8Var2.d) {
                        L.b(R.drawable.msg_removefolder, qf6.M0(2131749989, str), new bb8((Object) lz8Var2, (Object) savedStarGift2, (Object) L, (byte) 17), z2);
                        L.H();
                        L.u();
                    }
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = z2;
                        L.v = z2;
                        L.Q = z2;
                        Point point = pl.q;
                        int min = Math.min(point.x, point.y);
                        L.S = min - pl.M(32.0f);
                        L.T = (int) (min * 0.6f);
                        L.a0 = z2;
                        L.h0 = z2;
                        L.c0();
                        c15Var2.E.getImageReceiver().w0(z2);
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
        lz8 lz8Var = this.a;
        sla slaVar = lz8Var.a;
        int i = lz8Var.b;
        if (lz8Var.e != null) {
            Object obj3 = cecVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (!lz8Var.h) {
                    q0b q0bVar = new q0b(lz8Var.getContext(), lz8Var.b, slaVar.c, lz8Var.c, null);
                    q0bVar.e3 = new bz8(lz8Var, (byte) 2);
                    q0bVar.I2 = new md8((Object) lz8Var, (Object) savedStarGift, (byte) 15);
                    q0bVar.i2(savedStarGift, lz8Var.e);
                    q0bVar.show();
                    return;
                }
                if (lz8Var.d || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                boolean z = savedStarGift.pinned_to_top;
                boolean z2 = !z;
                if (!z && savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = lz8Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                }
                if (lz8Var.e.r(savedStarGift, z2, true)) {
                    c41.b0(slaVar.a).Q(R.raw.chats_infotip, 36, qf6.H(',', "GiftsPinLimit", ah7.s1(i).n4.T1.f())).j();
                }
                if (z) {
                    return;
                }
                lz8Var.f.z0(0);
            }
        }
    }
}
