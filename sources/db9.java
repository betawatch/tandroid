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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class db9 implements ohe, phe {
    public final /* synthetic */ kb9 a;

    public /* synthetic */ db9(kb9 kb9Var) {
        this.a = kb9Var;
    }

    @Override // phe
    public final Boolean e(lce lceVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        kb9 kb9Var;
        TL_stars.SavedStarGift savedStarGift;
        r85 r85Var;
        final kb9 kb9Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        r85 r85Var2;
        boolean z2;
        String str;
        int i;
        int i2;
        String str2;
        int i3;
        int i4;
        String M0;
        int i5;
        r85 r85Var3;
        int i6;
        boolean z3;
        TL_stars.SavedStarGift savedStarGift3;
        kb9 kb9Var3 = this.a;
        int i7 = kb9Var3.b;
        uya uyaVar = kb9Var3.a;
        boolean z4 = false;
        int i8 = 0;
        if (kb9Var3.e != null) {
            if (view instanceof r85) {
                Object obj = lceVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    r85 r85Var4 = (r85) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = uyaVar.a;
                    igb igbVar = uyaVar.e;
                    y66 L = y66.L(eVar, view);
                    uyaVar.N = L;
                    byte b = 3;
                    if (igbVar.h()) {
                        if (!kb9Var3.d) {
                            igbVar.d().size();
                        }
                        y66 M = L.M();
                        M.b(R.drawable.ic_ab_back, qo6.M0(2131753710, null), new sq1(L, b), false);
                        M.k();
                        zo3 zo3Var = new zo3(kb9Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout = new LinearLayout(kb9Var3.getContext());
                        zo3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z5 = true;
                        M.r(zo3Var, tzg.o(-1, -2));
                        if (igbVar.d().size() + 1 < kq7.w1(i7).r4.G.f()) {
                            c8 c8Var = new c8(0, kb9Var3.c, kb9Var3.getContext(), false, false);
                            c8Var.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
                            int i9 = ord.y8;
                            c8Var.c(i9, ord.z8);
                            c8Var.i(0.12f, i9);
                            c8Var.k(qo6.M0(2131749976, null), R.drawable.menu_folder_add, null);
                            c8Var.setOnClickListener(new l75(kb9Var3, L, savedStarGift4, (byte) 17));
                            linearLayout.addView(c8Var, tzg.o(-1, -2));
                        }
                        ArrayList d = igbVar.d();
                        int size = d.size();
                        int i10 = 0;
                        LinearLayout linearLayout2 = linearLayout;
                        while (i10 < size) {
                            int i11 = i10 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i10);
                            ArrayList arrayList = igbVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = arrayList.size();
                            while (true) {
                                if (i8 >= size2) {
                                    r85Var3 = r85Var4;
                                    i6 = size;
                                    z3 = false;
                                    break;
                                }
                                Object obj2 = arrayList.get(i8);
                                i8++;
                                r85Var3 = r85Var4;
                                if (sgb.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                    i6 = size;
                                    z3 = z5;
                                    break;
                                }
                                r85Var4 = r85Var3;
                            }
                            c8 c8Var2 = new c8(2, kb9Var3.c, kb9Var3.getContext(), false, false);
                            c8Var2.setChecked(z3);
                            kb9 kb9Var4 = kb9Var3;
                            c8Var2.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
                            int i12 = ord.y8;
                            c8Var2.c(i12, ord.z8);
                            c8Var2.i(0.12f, i12);
                            if (tL_starGiftCollection.icon != null) {
                                ib9 ib9Var = new ib9(3, i7, tL_starGiftCollection.icon);
                                ImageView imageView = c8Var2.getImageView();
                                savedStarGift3 = savedStarGift4;
                                imageView.addOnAttachStateChangeListener(new ke(ib9Var, z5 ? (byte) 1 : (byte) 0));
                                c8Var2.k(tL_starGiftCollection.title, 0, ib9Var);
                            } else {
                                savedStarGift3 = savedStarGift4;
                                c8Var2.k(tL_starGiftCollection.title, R.drawable.msg_folders, null);
                            }
                            ArrayList arrayList2 = d;
                            int i13 = i6;
                            LinearLayout linearLayout3 = linearLayout2;
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            c8Var2.setOnClickListener(new ji7(kb9Var4, z3, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout3.addView(c8Var2, tzg.o(-1, -2));
                            kb9Var3 = kb9Var4;
                            savedStarGift4 = savedStarGift5;
                            d = arrayList2;
                            i10 = i11;
                            size = i13;
                            z5 = true;
                            i8 = 0;
                            linearLayout2 = linearLayout3;
                            r85Var4 = r85Var3;
                        }
                        kb9Var = kb9Var3;
                        savedStarGift = savedStarGift4;
                        r85Var = r85Var4;
                        L.b(R.drawable.msg_addfolder, qo6.M0(2131750275, null), new s30(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        kb9Var = kb9Var3;
                        savedStarGift = savedStarGift4;
                        r85Var = r85Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (!uyaVar.c() || kb9Var.d || (savedStarGift.unsaved && savedStarGift.pinned_to_top)) {
                            kb9Var2 = kb9Var;
                            savedStarGift2 = savedStarGift;
                            r85Var2 = r85Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (uyaVar.c() && kb9Var2.d) {
                                L.b(R.drawable.tabs_reorder, qo6.M0(2131749910, null), new ab9(kb9Var2, z2 ? (byte) 1 : (byte) 0), false);
                            }
                        } else {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = qo6.M0(2131749750, null);
                                i5 = R.drawable.msg_unpin;
                            } else {
                                str = null;
                                M0 = qo6.M0(2131749955, null);
                                i5 = R.drawable.msg_pin;
                            }
                            kb9 kb9Var5 = kb9Var;
                            int i14 = i5;
                            kb9Var2 = kb9Var5;
                            savedStarGift2 = savedStarGift;
                            r85Var2 = r85Var;
                            z2 = true;
                            L.b(i14, M0, new l69((Object) kb9Var2, (Object) savedStarGift2, (Object) r85Var2, (Object) view, (byte) 5), false);
                            L.l(R.drawable.tabs_reorder, qo6.M0(2131749910, str), new ab9(kb9Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = kq7.w1(i7).S2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (geb.G1(i7, dm3.n(tL_starGiftUnique.owner_id))) {
                            if (geb.I1(i7, tL_starGiftUnique)) {
                                i3 = R.drawable.menu_takeoff;
                                i4 = 2131749745;
                            } else {
                                i3 = R.drawable.menu_wear;
                                i4 = 2131749708;
                            }
                            final byte b2 = 0;
                            L.b(i3, qo6.M0(i4, str), new Runnable() { // from class: bb9
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                    switch (b3) {
                                        case 0:
                                            kb9 kb9Var6 = kb9Var2;
                                            jb9 jb9Var = new jb9(kb9Var6, kb9Var6.getContext(), kb9Var6.b, kb9Var6.a.c, kb9Var6.c, (byte) 0);
                                            jb9Var.n2(savedStarGift6, null);
                                            jb9Var.E2(false);
                                            break;
                                        case 1:
                                            kb9 kb9Var7 = kb9Var2;
                                            jb9 jb9Var2 = new jb9(kb9Var7, kb9Var7.getContext(), kb9Var7.b, kb9Var7.a.c, kb9Var7.c, (byte) 1);
                                            jb9Var2.n2(savedStarGift6, null);
                                            jb9Var2.N1();
                                            break;
                                        default:
                                            kb9 kb9Var8 = kb9Var2;
                                            jb9 jb9Var3 = new jb9(kb9Var8, kb9Var8.getContext(), kb9Var8.b, kb9Var8.a.c, kb9Var8.c, (byte) 2);
                                            jb9Var3.n2(savedStarGift6, null);
                                            jb9Var3.a2();
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.l(R.drawable.msg_link2, qo6.M0(2131751685, str), new g49(kb9Var2, str2, (byte) 24), str2 != null ? z2 ? 1 : 0 : false);
                        boolean z6 = str2 != null ? z2 ? 1 : 0 : false;
                        String M02 = qo6.M0(2131745015, str);
                        final byte b3 = z2 ? (byte) 1 : (byte) 0;
                        L.l(R.drawable.msg_share, M02, new Runnable() { // from class: bb9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b32) {
                                    case 0:
                                        kb9 kb9Var6 = kb9Var2;
                                        jb9 jb9Var = new jb9(kb9Var6, kb9Var6.getContext(), kb9Var6.b, kb9Var6.a.c, kb9Var6.c, (byte) 0);
                                        jb9Var.n2(savedStarGift6, null);
                                        jb9Var.E2(false);
                                        break;
                                    case 1:
                                        kb9 kb9Var7 = kb9Var2;
                                        jb9 jb9Var2 = new jb9(kb9Var7, kb9Var7.getContext(), kb9Var7.b, kb9Var7.a.c, kb9Var7.c, (byte) 1);
                                        jb9Var2.n2(savedStarGift6, null);
                                        jb9Var2.N1();
                                        break;
                                    default:
                                        kb9 kb9Var8 = kb9Var2;
                                        jb9 jb9Var3 = new jb9(kb9Var8, kb9Var8.getContext(), kb9Var8.b, kb9Var8.a.c, kb9Var8.c, (byte) 2);
                                        jb9Var3.n2(savedStarGift6, null);
                                        jb9Var3.a2();
                                        break;
                                }
                            }
                        }, z6);
                    } else {
                        kb9Var2 = kb9Var;
                        savedStarGift2 = savedStarGift;
                        r85Var2 = r85Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (uyaVar.c() && kb9Var2.d) {
                            L.b(R.drawable.tabs_reorder, qo6.M0(2131749910, null), new ab9(kb9Var2, (byte) 3), false);
                        }
                    }
                    if (geb.G1(i7, uyaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = R.drawable.msg_message;
                            i2 = 2131749847;
                        } else {
                            i = R.drawable.menu_hide_gift;
                            i2 = 2131750065;
                        }
                        z = false;
                        L.b(i, qo6.M0(i2, str), new m98((Object) kb9Var2, (Object) savedStarGift2, (Object) r85Var2, (byte) 28), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        final byte b4 = 2;
                        L.l(R.drawable.menu_transfer, qo6.M0(2131749784, str), new Runnable() { // from class: bb9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b4;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b32) {
                                    case 0:
                                        kb9 kb9Var6 = kb9Var2;
                                        jb9 jb9Var = new jb9(kb9Var6, kb9Var6.getContext(), kb9Var6.b, kb9Var6.a.c, kb9Var6.c, (byte) 0);
                                        jb9Var.n2(savedStarGift6, null);
                                        jb9Var.E2(false);
                                        break;
                                    case 1:
                                        kb9 kb9Var7 = kb9Var2;
                                        jb9 jb9Var2 = new jb9(kb9Var7, kb9Var7.getContext(), kb9Var7.b, kb9Var7.a.c, kb9Var7.c, (byte) 1);
                                        jb9Var2.n2(savedStarGift6, null);
                                        jb9Var2.N1();
                                        break;
                                    default:
                                        kb9 kb9Var8 = kb9Var2;
                                        jb9 jb9Var3 = new jb9(kb9Var8, kb9Var8.getContext(), kb9Var8.b, kb9Var8.a.c, kb9Var8.c, (byte) 2);
                                        jb9Var3.n2(savedStarGift6, null);
                                        jb9Var3.a2();
                                        break;
                                }
                            }
                        }, dm3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == mfe.h(i7).e() ? z2 : z);
                    }
                    if (igbVar.h() && kb9Var2.d) {
                        L.b(R.drawable.msg_removefolder, qo6.M0(2131749916, str), new m98((Object) kb9Var2, (Object) savedStarGift2, (Object) L, (byte) 29), z2);
                        L.H();
                        L.u();
                    }
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = z2;
                        L.v = z2;
                        L.S = z2;
                        Point point = an.q;
                        int min = Math.min(point.x, point.y);
                        L.U = min - an.M(32.0f);
                        L.V = (int) (min * 0.6f);
                        L.g0 = z2;
                        L.o0 = z2;
                        L.c0();
                        r85Var2.H.getImageReceiver().v0(z2);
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

    @Override // ohe
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        lce lceVar = (lce) obj;
        kb9 kb9Var = this.a;
        uya uyaVar = kb9Var.a;
        int i = kb9Var.b;
        if (kb9Var.e != null) {
            Object obj3 = lceVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (!kb9Var.h) {
                    geb gebVar = new geb(kb9Var.getContext(), kb9Var.b, uyaVar.c, kb9Var.c, null);
                    gebVar.o3 = new ab9(kb9Var, (byte) 2);
                    gebVar.O2 = new il8((Object) kb9Var, (Object) savedStarGift, (byte) 19);
                    gebVar.n2(savedStarGift, kb9Var.e);
                    gebVar.show();
                    return;
                }
                if (kb9Var.d || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                boolean z = savedStarGift.pinned_to_top;
                boolean z2 = !z;
                if (!z && savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    xed xedVar = new xed();
                    xedVar.stargift = kb9Var.e.h(savedStarGift);
                    xedVar.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(i).sendRequest(xedVar, null, 64);
                }
                if (kb9Var.e.r(savedStarGift, z2, true)) {
                    x51.b0(uyaVar.a).Q(R.raw.chats_infotip, 36, qo6.H(',', "GiftsPinLimit", kq7.w1(i).r4.a2.f())).j();
                }
                if (z) {
                    return;
                }
                kb9Var.f.B0(0);
            }
        }
    }
}
