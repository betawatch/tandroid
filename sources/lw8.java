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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lw8 implements pfc, qfc {
    public final /* synthetic */ qw8 a;

    public /* synthetic */ lw8(qw8 qw8Var) {
        this.a = qw8Var;
    }

    @Override // qfc
    public final Boolean d(ebc ebcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        qw8 qw8Var;
        TL_stars.SavedStarGift savedStarGift;
        lz4 lz4Var;
        final qw8 qw8Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        lz4 lz4Var2;
        boolean z2;
        String str;
        int i;
        int i2;
        String str2;
        int i3;
        int i4;
        String M0;
        int i5;
        lz4 lz4Var3;
        LinearLayout linearLayout;
        boolean z3;
        TL_stars.SavedStarGift savedStarGift3;
        qw8 qw8Var3 = this.a;
        int i6 = qw8Var3.b;
        xia xiaVar = qw8Var3.a;
        boolean z4 = false;
        int i7 = 0;
        if (qw8Var3.e != null) {
            if (view instanceof lz4) {
                Object obj = ebcVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    lz4 lz4Var4 = (lz4) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = xiaVar.a;
                    uza uzaVar = xiaVar.e;
                    bw5 J = bw5.J(eVar, view);
                    xiaVar.J = J;
                    byte b = 5;
                    byte b2 = 2;
                    if (uzaVar.h()) {
                        if (!qw8Var3.d) {
                            uzaVar.d().size();
                        }
                        bw5 K = J.K();
                        K.b(R.drawable.ic_ab_back, nd6.M0(2131753717, null), new vo1(J, b2), false);
                        K.j();
                        ak3 ak3Var = new ak3(qw8Var3.getContext(), b);
                        LinearLayout linearLayout2 = new LinearLayout(qw8Var3.getContext());
                        ak3Var.addView(linearLayout2);
                        linearLayout2.setOrientation(1);
                        boolean z5 = true;
                        K.q(ak3Var, dve.o(-1, -2));
                        if (uzaVar.d().size() + 1 < ye7.t1(i6).m4.z.f()) {
                            a8 a8Var = new a8(0, qw8Var3.c, qw8Var3.getContext(), false, false);
                            a8Var.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
                            int i8 = brb.E8;
                            a8Var.c(i8, brb.F8);
                            a8Var.h(0.12f, i8);
                            a8Var.j(nd6.M0(2131750025, null), R.drawable.menu_folder_add, null);
                            a8Var.setOnClickListener(new ey4(qw8Var3, J, savedStarGift4, (byte) 17));
                            linearLayout2.addView(a8Var, dve.o(-1, -2));
                        }
                        ArrayList d = uzaVar.d();
                        int size = d.size();
                        int i9 = 0;
                        LinearLayout linearLayout3 = linearLayout2;
                        while (i9 < size) {
                            int i10 = i9 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i9);
                            ArrayList arrayList = uzaVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = arrayList.size();
                            while (true) {
                                if (i7 >= size2) {
                                    lz4Var3 = lz4Var4;
                                    linearLayout = linearLayout3;
                                    z3 = false;
                                    break;
                                }
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                lz4Var3 = lz4Var4;
                                if (e0b.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                    linearLayout = linearLayout3;
                                    z3 = z5;
                                    break;
                                }
                                lz4Var4 = lz4Var3;
                            }
                            a8 a8Var2 = new a8(2, qw8Var3.c, qw8Var3.getContext(), false, false);
                            a8Var2.setChecked(z3);
                            qw8 qw8Var4 = qw8Var3;
                            a8Var2.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
                            int i11 = brb.E8;
                            a8Var2.c(i11, brb.F8);
                            a8Var2.h(0.12f, i11);
                            if (tL_starGiftCollection.icon != null) {
                                ow8 ow8Var = new ow8(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = a8Var2.getImageView();
                                savedStarGift3 = savedStarGift4;
                                imageView.addOnAttachStateChangeListener(new xd(ow8Var, z5 ? (byte) 1 : (byte) 0));
                                a8Var2.j(tL_starGiftCollection.title, 0, ow8Var);
                            } else {
                                savedStarGift3 = savedStarGift4;
                                a8Var2.j(tL_starGiftCollection.title, R.drawable.msg_folders, null);
                            }
                            ArrayList arrayList2 = d;
                            int i12 = size;
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            a8Var2.setOnClickListener(new f77(qw8Var4, z3, tL_starGiftCollection, savedStarGift5, J, (byte) 1));
                            linearLayout.addView(a8Var2, dve.o(-1, -2));
                            linearLayout3 = linearLayout;
                            qw8Var3 = qw8Var4;
                            savedStarGift4 = savedStarGift5;
                            d = arrayList2;
                            size = i12;
                            i9 = i10;
                            lz4Var4 = lz4Var3;
                            z5 = true;
                            i7 = 0;
                        }
                        qw8Var = qw8Var3;
                        savedStarGift = savedStarGift4;
                        lz4Var = lz4Var4;
                        J.b(R.drawable.msg_addfolder, nd6.M0(2131750324, null), new b20(J, K, (byte) 7), false);
                        J.j();
                    } else {
                        qw8Var = qw8Var3;
                        savedStarGift = savedStarGift4;
                        lz4Var = lz4Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (!xiaVar.c() || qw8Var.d || (savedStarGift.unsaved && savedStarGift.pinned_to_top)) {
                            qw8Var2 = qw8Var;
                            savedStarGift2 = savedStarGift;
                            lz4Var2 = lz4Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (xiaVar.c() && qw8Var2.d) {
                                J.b(R.drawable.tabs_reorder, nd6.M0(2131749959, null), new gw8(qw8Var2, z2 ? (byte) 1 : (byte) 0), false);
                            }
                        } else {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = nd6.M0(2131749798, null);
                                i5 = R.drawable.msg_unpin;
                            } else {
                                str = null;
                                M0 = nd6.M0(2131750004, null);
                                i5 = R.drawable.msg_pin;
                            }
                            qw8 qw8Var5 = qw8Var;
                            int i13 = i5;
                            qw8Var2 = qw8Var5;
                            savedStarGift2 = savedStarGift;
                            lz4Var2 = lz4Var;
                            z2 = true;
                            J.b(i13, M0, new as8((Object) qw8Var2, (Object) savedStarGift2, (Object) lz4Var2, (Object) view, (byte) 4), false);
                            J.k(R.drawable.tabs_reorder, nd6.M0(2131749959, str), new gw8(qw8Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = ye7.t1(i6).N2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (sxa.H1(i6, fh3.n(tL_starGiftUnique.owner_id))) {
                            if (sxa.J1(i6, tL_starGiftUnique)) {
                                i3 = R.drawable.menu_takeoff;
                                i4 = 2131749793;
                            } else {
                                i3 = R.drawable.menu_wear;
                                i4 = 2131749756;
                            }
                            final byte b3 = 0;
                            J.b(i3, nd6.M0(i4, str), new Runnable() { // from class: hw8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b4 = b3;
                                    TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                    switch (b4) {
                                        case 0:
                                            qw8 qw8Var6 = qw8Var2;
                                            pw8 pw8Var = new pw8(qw8Var6, qw8Var6.getContext(), qw8Var6.b, qw8Var6.a.c, qw8Var6.c, (byte) 0);
                                            pw8Var.o2(savedStarGift6, null);
                                            pw8Var.B2(false);
                                            break;
                                        case 1:
                                            qw8 qw8Var7 = qw8Var2;
                                            pw8 pw8Var2 = new pw8(qw8Var7, qw8Var7.getContext(), qw8Var7.b, qw8Var7.a.c, qw8Var7.c, (byte) 1);
                                            pw8Var2.o2(savedStarGift6, null);
                                            pw8Var2.O1();
                                            break;
                                        default:
                                            qw8 qw8Var8 = qw8Var2;
                                            pw8 pw8Var3 = new pw8(qw8Var8, qw8Var8.getContext(), qw8Var8.b, qw8Var8.a.c, qw8Var8.c, (byte) 2);
                                            pw8Var3.o2(savedStarGift6, null);
                                            pw8Var3.b2();
                                            break;
                                    }
                                }
                            }, false);
                        }
                        J.k(R.drawable.msg_link2, nd6.M0(2131751695, str), new lr8(qw8Var2, str2, (byte) 19), str2 != null ? z2 ? 1 : 0 : false);
                        boolean z6 = str2 != null ? z2 ? 1 : 0 : false;
                        String M02 = nd6.M0(2131745155, str);
                        final byte b4 = z2 ? (byte) 1 : (byte) 0;
                        J.k(R.drawable.msg_share, M02, new Runnable() { // from class: hw8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b42) {
                                    case 0:
                                        qw8 qw8Var6 = qw8Var2;
                                        pw8 pw8Var = new pw8(qw8Var6, qw8Var6.getContext(), qw8Var6.b, qw8Var6.a.c, qw8Var6.c, (byte) 0);
                                        pw8Var.o2(savedStarGift6, null);
                                        pw8Var.B2(false);
                                        break;
                                    case 1:
                                        qw8 qw8Var7 = qw8Var2;
                                        pw8 pw8Var2 = new pw8(qw8Var7, qw8Var7.getContext(), qw8Var7.b, qw8Var7.a.c, qw8Var7.c, (byte) 1);
                                        pw8Var2.o2(savedStarGift6, null);
                                        pw8Var2.O1();
                                        break;
                                    default:
                                        qw8 qw8Var8 = qw8Var2;
                                        pw8 pw8Var3 = new pw8(qw8Var8, qw8Var8.getContext(), qw8Var8.b, qw8Var8.a.c, qw8Var8.c, (byte) 2);
                                        pw8Var3.o2(savedStarGift6, null);
                                        pw8Var3.b2();
                                        break;
                                }
                            }
                        }, z6);
                    } else {
                        qw8Var2 = qw8Var;
                        savedStarGift2 = savedStarGift;
                        lz4Var2 = lz4Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (xiaVar.c() && qw8Var2.d) {
                            J.b(R.drawable.tabs_reorder, nd6.M0(2131749959, null), new gw8(qw8Var2, (byte) 3), false);
                        }
                    }
                    if (sxa.H1(i6, xiaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = R.drawable.msg_message;
                            i2 = 2131749895;
                        } else {
                            i = R.drawable.menu_hide_gift;
                            i2 = 2131750114;
                        }
                        z = false;
                        J.b(i, nd6.M0(i2, str), new bd8(qw8Var2, savedStarGift2, lz4Var2, (byte) 12), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        final byte b5 = 2;
                        J.k(R.drawable.menu_transfer, nd6.M0(2131749832, str), new Runnable() { // from class: hw8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b5;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b42) {
                                    case 0:
                                        qw8 qw8Var6 = qw8Var2;
                                        pw8 pw8Var = new pw8(qw8Var6, qw8Var6.getContext(), qw8Var6.b, qw8Var6.a.c, qw8Var6.c, (byte) 0);
                                        pw8Var.o2(savedStarGift6, null);
                                        pw8Var.B2(false);
                                        break;
                                    case 1:
                                        qw8 qw8Var7 = qw8Var2;
                                        pw8 pw8Var2 = new pw8(qw8Var7, qw8Var7.getContext(), qw8Var7.b, qw8Var7.a.c, qw8Var7.c, (byte) 1);
                                        pw8Var2.o2(savedStarGift6, null);
                                        pw8Var2.O1();
                                        break;
                                    default:
                                        qw8 qw8Var8 = qw8Var2;
                                        pw8 pw8Var3 = new pw8(qw8Var8, qw8Var8.getContext(), qw8Var8.b, qw8Var8.a.c, qw8Var8.c, (byte) 2);
                                        pw8Var3.o2(savedStarGift6, null);
                                        pw8Var3.b2();
                                        break;
                                }
                            }
                        }, fh3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == aec.h(i6).e() ? z2 : z);
                    }
                    if (uzaVar.h() && qw8Var2.d) {
                        J.b(R.drawable.msg_removefolder, nd6.M0(2131749965, str), new bd8(qw8Var2, savedStarGift2, J, (byte) 11), z2);
                        J.F();
                        J.t();
                    }
                    if (J.y() > 0) {
                        J.W(5);
                        J.u = z2;
                        J.v = z2;
                        J.L = z2;
                        Point point = hm.q;
                        int min = Math.min(point.x, point.y);
                        J.N = min - hm.L(32.0f);
                        J.O = (int) (min * 0.6f);
                        J.V = z2;
                        J.c0 = z2;
                        J.a0();
                        lz4Var2.E.getImageReceiver().w0(z2);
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

    @Override // pfc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ebc ebcVar = (ebc) obj;
        qw8 qw8Var = this.a;
        xia xiaVar = qw8Var.a;
        int i = qw8Var.b;
        if (qw8Var.e != null) {
            Object obj3 = ebcVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (!qw8Var.h) {
                    sxa sxaVar = new sxa(qw8Var.getContext(), qw8Var.b, xiaVar.c, qw8Var.c, null);
                    sxaVar.i3 = new gw8(qw8Var, (byte) 2);
                    sxaVar.M2 = new va8((Object) qw8Var, (Object) savedStarGift, (byte) 15);
                    sxaVar.o2(savedStarGift, qw8Var.e);
                    sxaVar.show();
                    return;
                }
                if (qw8Var.d || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                boolean z = savedStarGift.pinned_to_top;
                boolean z2 = !z;
                if (!z && savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = qw8Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                }
                if (qw8Var.e.q(savedStarGift, z2, true)) {
                    d41.b0(xiaVar.a).Q(R.raw.chats_infotip, 36, nd6.H(',', "GiftsPinLimit", ye7.t1(i).m4.R1.f())).j();
                }
                if (z) {
                    return;
                }
                qw8Var.f.x0(0);
            }
        }
    }
}
