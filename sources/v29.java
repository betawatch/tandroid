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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v29 implements omc, pmc {
    public final /* synthetic */ c39 a;

    public /* synthetic */ v29(c39 c39Var) {
        this.a = c39Var;
    }

    @Override // pmc
    public final Boolean i(zhc zhcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        c39 c39Var;
        TL_stars.SavedStarGift savedStarGift;
        h35 h35Var;
        final c39 c39Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        h35 h35Var2;
        boolean z2;
        String str;
        int i;
        int i2;
        String str2;
        int i3;
        int i4;
        String M0;
        int i5;
        h35 h35Var3;
        LinearLayout linearLayout;
        boolean z3;
        TL_stars.SavedStarGift savedStarGift3;
        c39 c39Var3 = this.a;
        int i6 = c39Var3.b;
        ipa ipaVar = c39Var3.a;
        boolean z4 = false;
        int i7 = 0;
        if (c39Var3.e != null) {
            if (view instanceof h35) {
                Object obj = zhcVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    h35 h35Var4 = (h35) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = ipaVar.a;
                    q6b q6bVar = ipaVar.e;
                    q06 L = q06.L(eVar, view);
                    ipaVar.K = L;
                    byte b = 6;
                    byte b2 = 2;
                    if (q6bVar.h()) {
                        if (!c39Var3.d) {
                            q6bVar.d().size();
                        }
                        q06 M = L.M();
                        M.b(R.drawable.ic_ab_back, fi6.M0(2131753742, null), new uo1(L, b2), false);
                        M.k();
                        nl3 nl3Var = new nl3(c39Var3.getContext(), b);
                        LinearLayout linearLayout2 = new LinearLayout(c39Var3.getContext());
                        nl3Var.addView(linearLayout2);
                        linearLayout2.setOrientation(1);
                        boolean z5 = true;
                        M.r(nl3Var, x2f.o(-1, -2));
                        if (q6bVar.d().size() + 1 < ij7.s1(i6).n4.B.f()) {
                            c8 c8Var = new c8(0, c39Var3.c, c39Var3.getContext(), false, false);
                            c8Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                            int i8 = vxb.y8;
                            c8Var.c(i8, vxb.z8);
                            c8Var.i(0.12f, i8);
                            c8Var.k(fi6.M0(2131750047, null), R.drawable.menu_folder_add, null);
                            c8Var.setOnClickListener(new rx4(c39Var3, L, savedStarGift4, (byte) 18));
                            linearLayout2.addView(c8Var, x2f.o(-1, -2));
                        }
                        ArrayList d = q6bVar.d();
                        int size = d.size();
                        int i9 = 0;
                        LinearLayout linearLayout3 = linearLayout2;
                        while (i9 < size) {
                            int i10 = i9 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i9);
                            ArrayList arrayList = q6bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = arrayList.size();
                            while (true) {
                                if (i7 >= size2) {
                                    h35Var3 = h35Var4;
                                    linearLayout = linearLayout3;
                                    z3 = false;
                                    break;
                                }
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                h35Var3 = h35Var4;
                                if (a7b.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                    linearLayout = linearLayout3;
                                    z3 = z5;
                                    break;
                                }
                                h35Var4 = h35Var3;
                            }
                            c8 c8Var2 = new c8(2, c39Var3.c, c39Var3.getContext(), false, false);
                            c8Var2.setChecked(z3);
                            c39 c39Var4 = c39Var3;
                            c8Var2.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                            int i11 = vxb.y8;
                            c8Var2.c(i11, vxb.z8);
                            c8Var2.i(0.12f, i11);
                            if (tL_starGiftCollection.icon != null) {
                                a39 a39Var = new a39(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = c8Var2.getImageView();
                                savedStarGift3 = savedStarGift4;
                                imageView.addOnAttachStateChangeListener(new id(a39Var, z5 ? (byte) 1 : (byte) 0));
                                c8Var2.k(tL_starGiftCollection.title, 0, a39Var);
                            } else {
                                savedStarGift3 = savedStarGift4;
                                c8Var2.k(tL_starGiftCollection.title, R.drawable.msg_folders, null);
                            }
                            ArrayList arrayList2 = d;
                            int i12 = size;
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            c8Var2.setOnClickListener(new kb7(c39Var4, z3, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout.addView(c8Var2, x2f.o(-1, -2));
                            linearLayout3 = linearLayout;
                            c39Var3 = c39Var4;
                            savedStarGift4 = savedStarGift5;
                            d = arrayList2;
                            size = i12;
                            i9 = i10;
                            h35Var4 = h35Var3;
                            z5 = true;
                            i7 = 0;
                        }
                        c39Var = c39Var3;
                        savedStarGift = savedStarGift4;
                        h35Var = h35Var4;
                        L.b(R.drawable.msg_addfolder, fi6.M0(2131750346, null), new j20(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        c39Var = c39Var3;
                        savedStarGift = savedStarGift4;
                        h35Var = h35Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (!ipaVar.c() || c39Var.d || (savedStarGift.unsaved && savedStarGift.pinned_to_top)) {
                            c39Var2 = c39Var;
                            savedStarGift2 = savedStarGift;
                            h35Var2 = h35Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (ipaVar.c() && c39Var2.d) {
                                L.b(R.drawable.tabs_reorder, fi6.M0(2131749981, null), new s29(c39Var2, z2 ? (byte) 1 : (byte) 0), false);
                            }
                        } else {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = fi6.M0(2131749821, null);
                                i5 = R.drawable.msg_unpin;
                            } else {
                                str = null;
                                M0 = fi6.M0(2131750026, null);
                                i5 = R.drawable.msg_pin;
                            }
                            c39 c39Var5 = c39Var;
                            int i13 = i5;
                            c39Var2 = c39Var5;
                            savedStarGift2 = savedStarGift;
                            h35Var2 = h35Var;
                            z2 = true;
                            L.b(i13, M0, new cy8((Object) c39Var2, (Object) savedStarGift2, (Object) h35Var2, (Object) view, (byte) 6), false);
                            L.l(R.drawable.tabs_reorder, fi6.M0(2131749981, str), new s29(c39Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = ij7.s1(i6).P2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (p4b.D1(i6, ri3.n(tL_starGiftUnique.owner_id))) {
                            if (p4b.F1(i6, tL_starGiftUnique)) {
                                i3 = R.drawable.menu_takeoff;
                                i4 = 2131749816;
                            } else {
                                i3 = R.drawable.menu_wear;
                                i4 = 2131749779;
                            }
                            final byte b3 = 0;
                            L.b(i3, fi6.M0(i4, str), new Runnable() { // from class: t29
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b4 = b3;
                                    TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                    switch (b4) {
                                        case 0:
                                            c39 c39Var6 = c39Var2;
                                            b39 b39Var = new b39(c39Var6, c39Var6.getContext(), c39Var6.b, c39Var6.a.c, vxb.a1(c39Var6.c), (byte) 0);
                                            b39Var.j2(savedStarGift6, null);
                                            b39Var.x2(false);
                                            break;
                                        case 1:
                                            c39 c39Var7 = c39Var2;
                                            b39 b39Var2 = new b39(c39Var7, c39Var7.getContext(), c39Var7.b, c39Var7.a.c, vxb.a1(c39Var7.c), (byte) 1);
                                            b39Var2.j2(savedStarGift6, null);
                                            b39Var2.K1();
                                            break;
                                        default:
                                            c39 c39Var8 = c39Var2;
                                            b39 b39Var3 = new b39(c39Var8, c39Var8.getContext(), c39Var8.b, c39Var8.a.c, vxb.a1(c39Var8.c), (byte) 2);
                                            b39Var3.j2(savedStarGift6, null);
                                            b39Var3.X1();
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.l(R.drawable.msg_link2, fi6.M0(2131751721, str), new j09(c39Var2, str2, (byte) 6), str2 != null ? z2 ? 1 : 0 : false);
                        boolean z6 = str2 != null ? z2 ? 1 : 0 : false;
                        String M02 = fi6.M0(2131745093, str);
                        final byte b4 = z2 ? (byte) 1 : (byte) 0;
                        L.l(R.drawable.msg_share, M02, new Runnable() { // from class: t29
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b42) {
                                    case 0:
                                        c39 c39Var6 = c39Var2;
                                        b39 b39Var = new b39(c39Var6, c39Var6.getContext(), c39Var6.b, c39Var6.a.c, vxb.a1(c39Var6.c), (byte) 0);
                                        b39Var.j2(savedStarGift6, null);
                                        b39Var.x2(false);
                                        break;
                                    case 1:
                                        c39 c39Var7 = c39Var2;
                                        b39 b39Var2 = new b39(c39Var7, c39Var7.getContext(), c39Var7.b, c39Var7.a.c, vxb.a1(c39Var7.c), (byte) 1);
                                        b39Var2.j2(savedStarGift6, null);
                                        b39Var2.K1();
                                        break;
                                    default:
                                        c39 c39Var8 = c39Var2;
                                        b39 b39Var3 = new b39(c39Var8, c39Var8.getContext(), c39Var8.b, c39Var8.a.c, vxb.a1(c39Var8.c), (byte) 2);
                                        b39Var3.j2(savedStarGift6, null);
                                        b39Var3.X1();
                                        break;
                                }
                            }
                        }, z6);
                    } else {
                        c39Var2 = c39Var;
                        savedStarGift2 = savedStarGift;
                        h35Var2 = h35Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (ipaVar.c() && c39Var2.d) {
                            L.b(R.drawable.tabs_reorder, fi6.M0(2131749981, null), new s29(c39Var2, (byte) 3), false);
                        }
                    }
                    if (p4b.D1(i6, ipaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = R.drawable.msg_message;
                            i2 = 2131749918;
                        } else {
                            i = R.drawable.menu_hide_gift;
                            i2 = 2131750136;
                        }
                        z = false;
                        L.b(i, fi6.M0(i2, str), new ra8((Object) c39Var2, (Object) savedStarGift2, (Object) h35Var2, (byte) 20), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        final byte b5 = 2;
                        L.l(R.drawable.menu_transfer, fi6.M0(2131749855, str), new Runnable() { // from class: t29
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b5;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b42) {
                                    case 0:
                                        c39 c39Var6 = c39Var2;
                                        b39 b39Var = new b39(c39Var6, c39Var6.getContext(), c39Var6.b, c39Var6.a.c, vxb.a1(c39Var6.c), (byte) 0);
                                        b39Var.j2(savedStarGift6, null);
                                        b39Var.x2(false);
                                        break;
                                    case 1:
                                        c39 c39Var7 = c39Var2;
                                        b39 b39Var2 = new b39(c39Var7, c39Var7.getContext(), c39Var7.b, c39Var7.a.c, vxb.a1(c39Var7.c), (byte) 1);
                                        b39Var2.j2(savedStarGift6, null);
                                        b39Var2.K1();
                                        break;
                                    default:
                                        c39 c39Var8 = c39Var2;
                                        b39 b39Var3 = new b39(c39Var8, c39Var8.getContext(), c39Var8.b, c39Var8.a.c, vxb.a1(c39Var8.c), (byte) 2);
                                        b39Var3.j2(savedStarGift6, null);
                                        b39Var3.X1();
                                        break;
                                }
                            }
                        }, ri3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == wkc.h(i6).e() ? z2 : z);
                    }
                    if (q6bVar.h() && c39Var2.d) {
                        L.b(R.drawable.msg_removefolder, fi6.M0(2131749987, str), new ra8((Object) c39Var2, (Object) savedStarGift2, (Object) L, (byte) 21), z2);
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
                        h35Var2.E.getImageReceiver().w0(z2);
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

    @Override // omc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        zhc zhcVar = (zhc) obj;
        c39 c39Var = this.a;
        ipa ipaVar = c39Var.a;
        int i = c39Var.b;
        if (c39Var.e != null) {
            Object obj3 = zhcVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (!c39Var.h) {
                    p4b p4bVar = new p4b(c39Var.getContext(), c39Var.b, ipaVar.c, vxb.a1(c39Var.c), null);
                    p4bVar.i3 = new s29(c39Var, (byte) 2);
                    p4bVar.L2 = new me8((Object) c39Var, (Object) savedStarGift, (byte) 16);
                    p4bVar.j2(savedStarGift, c39Var.e);
                    p4bVar.show();
                    return;
                }
                if (c39Var.d || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                boolean z = savedStarGift.pinned_to_top;
                boolean z2 = !z;
                if (!z && savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = c39Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                }
                if (c39Var.e.r(savedStarGift, z2, true)) {
                    m41.b0(ipaVar.a).Q(R.raw.chats_infotip, 36, fi6.H(',', "GiftsPinLimit", ij7.s1(i).n4.S1.f())).j();
                }
                if (z) {
                    return;
                }
                c39Var.f.A0(0);
            }
        }
    }
}
