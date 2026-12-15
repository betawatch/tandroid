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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b39 implements anc, bnc {
    public final /* synthetic */ i39 a;

    public /* synthetic */ b39(i39 i39Var) {
        this.a = i39Var;
    }

    @Override // bnc
    public final Boolean i(kic kicVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        i39 i39Var;
        final TL_stars.SavedStarGift savedStarGift;
        m35 m35Var;
        final i39 i39Var2;
        m35 m35Var2;
        String str;
        boolean z2;
        int i;
        int i2;
        String str2;
        int i3;
        int i4;
        String M0;
        int i5;
        m35 m35Var3;
        boolean z3;
        TL_stars.SavedStarGift savedStarGift2;
        i39 i39Var3 = this.a;
        int i6 = i39Var3.b;
        opa opaVar = i39Var3.a;
        boolean z4 = false;
        int i7 = 0;
        if (i39Var3.e != null) {
            if (view instanceof m35) {
                Object obj = kicVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    m35 m35Var4 = (m35) view;
                    TL_stars.SavedStarGift savedStarGift3 = (TL_stars.SavedStarGift) obj;
                    e eVar = opaVar.a;
                    w6b w6bVar = opaVar.e;
                    v06 L = v06.L(eVar, view);
                    opaVar.K = L;
                    byte b = 2;
                    if (w6bVar.h()) {
                        if (!i39Var3.d) {
                            w6bVar.d().size();
                        }
                        v06 M = L.M();
                        M.b(R.drawable.ic_ab_back, ki6.M0(2131753742, null), new uo1(L, b), false);
                        M.k();
                        ol3 ol3Var = new ol3(i39Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout = new LinearLayout(i39Var3.getContext());
                        ol3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z5 = true;
                        M.r(ol3Var, l3f.o(-1, -2));
                        if (w6bVar.d().size() + 1 < oj7.s1(i6).n4.B.f()) {
                            c8 c8Var = new c8(0, i39Var3.c, i39Var3.getContext(), false, false);
                            c8Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                            int i8 = gyb.y8;
                            c8Var.c(i8, gyb.z8);
                            c8Var.i(0.12f, i8);
                            c8Var.k(ki6.M0(2131750047, null), R.drawable.menu_folder_add, null);
                            c8Var.setOnClickListener(new wx4(i39Var3, L, savedStarGift3, (byte) 18));
                            linearLayout.addView(c8Var, l3f.o(-1, -2));
                        }
                        ArrayList d = w6bVar.d();
                        int size = d.size();
                        int i9 = 0;
                        LinearLayout linearLayout2 = linearLayout;
                        while (i9 < size) {
                            int i10 = i9 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i9);
                            ArrayList arrayList = w6bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = arrayList.size();
                            while (true) {
                                if (i7 >= size2) {
                                    m35Var3 = m35Var4;
                                    z3 = false;
                                    break;
                                }
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                m35Var3 = m35Var4;
                                if (g7b.h((TL_stars.SavedStarGift) obj2, savedStarGift3)) {
                                    z3 = z5;
                                    break;
                                }
                                m35Var4 = m35Var3;
                            }
                            c8 c8Var2 = new c8(2, i39Var3.c, i39Var3.getContext(), false, false);
                            c8Var2.setChecked(z3);
                            i39 i39Var4 = i39Var3;
                            c8Var2.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                            int i11 = gyb.y8;
                            c8Var2.c(i11, gyb.z8);
                            c8Var2.i(0.12f, i11);
                            if (tL_starGiftCollection.icon != null) {
                                g39 g39Var = new g39(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = c8Var2.getImageView();
                                savedStarGift2 = savedStarGift3;
                                imageView.addOnAttachStateChangeListener(new id(g39Var, z5 ? (byte) 1 : (byte) 0));
                                c8Var2.k(tL_starGiftCollection.title, 0, g39Var);
                            } else {
                                savedStarGift2 = savedStarGift3;
                                c8Var2.k(tL_starGiftCollection.title, R.drawable.msg_folders, null);
                            }
                            ArrayList arrayList2 = d;
                            LinearLayout linearLayout3 = linearLayout2;
                            TL_stars.SavedStarGift savedStarGift4 = savedStarGift2;
                            c8Var2.setOnClickListener(new rb7(i39Var4, z3, tL_starGiftCollection, savedStarGift4, L, (byte) 1));
                            linearLayout3.addView(c8Var2, l3f.o(-1, -2));
                            linearLayout2 = linearLayout3;
                            savedStarGift3 = savedStarGift4;
                            i39Var3 = i39Var4;
                            d = arrayList2;
                            size = size;
                            i9 = i10;
                            m35Var4 = m35Var3;
                            z5 = true;
                            i7 = 0;
                        }
                        i39Var = i39Var3;
                        savedStarGift = savedStarGift3;
                        m35Var = m35Var4;
                        L.b(R.drawable.msg_addfolder, ki6.M0(2131750346, null), new j20(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        i39Var = i39Var3;
                        savedStarGift = savedStarGift3;
                        m35Var = m35Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (!opaVar.c() || i39Var.d || (savedStarGift.unsaved && savedStarGift.pinned_to_top)) {
                            i39Var2 = i39Var;
                            m35Var2 = m35Var;
                            str = null;
                            if (opaVar.c() && i39Var2.d) {
                                L.b(R.drawable.tabs_reorder, ki6.M0(2131749981, null), new y29(i39Var2, (byte) 1), false);
                            }
                        } else {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = ki6.M0(2131749821, null);
                                i5 = R.drawable.msg_unpin;
                            } else {
                                str = null;
                                M0 = ki6.M0(2131750026, null);
                                i5 = R.drawable.msg_pin;
                            }
                            i39 i39Var5 = i39Var;
                            int i12 = i5;
                            i39Var2 = i39Var5;
                            m35Var2 = m35Var;
                            L.b(i12, M0, new iy8((Object) i39Var2, (Object) savedStarGift, (Object) m35Var2, (Object) view, (byte) 6), false);
                            L.l(R.drawable.tabs_reorder, ki6.M0(2131749981, str), new y29(i39Var2, (byte) 0), savedStarGift.pinned_to_top);
                        }
                        TL_stars.StarGift starGift = savedStarGift.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = oj7.s1(i6).P2 + "/nft/" + savedStarGift.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (v4b.D1(i6, si3.n(tL_starGiftUnique.owner_id))) {
                            if (v4b.F1(i6, tL_starGiftUnique)) {
                                i3 = R.drawable.menu_takeoff;
                                i4 = 2131749816;
                            } else {
                                i3 = R.drawable.menu_wear;
                                i4 = 2131749779;
                            }
                            final byte b2 = 0;
                            L.b(i3, ki6.M0(i4, str), new Runnable() { // from class: z29
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                    switch (b3) {
                                        case 0:
                                            i39 i39Var6 = i39Var2;
                                            h39 h39Var = new h39(i39Var6, i39Var6.getContext(), i39Var6.b, i39Var6.a.c, gyb.a1(i39Var6.c), (byte) 0);
                                            h39Var.j2(savedStarGift5, null);
                                            h39Var.x2(false);
                                            break;
                                        case 1:
                                            i39 i39Var7 = i39Var2;
                                            h39 h39Var2 = new h39(i39Var7, i39Var7.getContext(), i39Var7.b, i39Var7.a.c, gyb.a1(i39Var7.c), (byte) 1);
                                            h39Var2.j2(savedStarGift5, null);
                                            h39Var2.K1();
                                            break;
                                        default:
                                            i39 i39Var8 = i39Var2;
                                            h39 h39Var3 = new h39(i39Var8, i39Var8.getContext(), i39Var8.b, i39Var8.a.c, gyb.a1(i39Var8.c), (byte) 2);
                                            h39Var3.j2(savedStarGift5, null);
                                            h39Var3.X1();
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.l(R.drawable.msg_link2, ki6.M0(2131751721, str), new zz8((Object) i39Var2, (Object) str2, (byte) 7), str2 != null);
                        final byte b3 = 1;
                        L.l(R.drawable.msg_share, ki6.M0(2131745093, str), new Runnable() { // from class: z29
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                switch (b32) {
                                    case 0:
                                        i39 i39Var6 = i39Var2;
                                        h39 h39Var = new h39(i39Var6, i39Var6.getContext(), i39Var6.b, i39Var6.a.c, gyb.a1(i39Var6.c), (byte) 0);
                                        h39Var.j2(savedStarGift5, null);
                                        h39Var.x2(false);
                                        break;
                                    case 1:
                                        i39 i39Var7 = i39Var2;
                                        h39 h39Var2 = new h39(i39Var7, i39Var7.getContext(), i39Var7.b, i39Var7.a.c, gyb.a1(i39Var7.c), (byte) 1);
                                        h39Var2.j2(savedStarGift5, null);
                                        h39Var2.K1();
                                        break;
                                    default:
                                        i39 i39Var8 = i39Var2;
                                        h39 h39Var3 = new h39(i39Var8, i39Var8.getContext(), i39Var8.b, i39Var8.a.c, gyb.a1(i39Var8.c), (byte) 2);
                                        h39Var3.j2(savedStarGift5, null);
                                        h39Var3.X1();
                                        break;
                                }
                            }
                        }, str2 != null);
                    } else {
                        i39Var2 = i39Var;
                        m35Var2 = m35Var;
                        str = null;
                        if (opaVar.c() && i39Var2.d) {
                            L.b(R.drawable.tabs_reorder, ki6.M0(2131749981, null), new y29(i39Var2, (byte) 3), false);
                        }
                    }
                    if (v4b.D1(i6, opaVar.c)) {
                        if (savedStarGift.unsaved) {
                            i = R.drawable.msg_message;
                            i2 = 2131749918;
                        } else {
                            i = R.drawable.menu_hide_gift;
                            i2 = 2131750136;
                        }
                        z = false;
                        L.b(i, ki6.M0(i2, str), new xa8((Object) i39Var2, (Object) savedStarGift, (Object) m35Var2, (byte) 20), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        final byte b4 = 2;
                        L.l(R.drawable.menu_transfer, ki6.M0(2131749855, str), new Runnable() { // from class: z29
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b4;
                                TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                switch (b32) {
                                    case 0:
                                        i39 i39Var6 = i39Var2;
                                        h39 h39Var = new h39(i39Var6, i39Var6.getContext(), i39Var6.b, i39Var6.a.c, gyb.a1(i39Var6.c), (byte) 0);
                                        h39Var.j2(savedStarGift5, null);
                                        h39Var.x2(false);
                                        break;
                                    case 1:
                                        i39 i39Var7 = i39Var2;
                                        h39 h39Var2 = new h39(i39Var7, i39Var7.getContext(), i39Var7.b, i39Var7.a.c, gyb.a1(i39Var7.c), (byte) 1);
                                        h39Var2.j2(savedStarGift5, null);
                                        h39Var2.K1();
                                        break;
                                    default:
                                        i39 i39Var8 = i39Var2;
                                        h39 h39Var3 = new h39(i39Var8, i39Var8.getContext(), i39Var8.b, i39Var8.a.c, gyb.a1(i39Var8.c), (byte) 2);
                                        h39Var3.j2(savedStarGift5, null);
                                        h39Var3.X1();
                                        break;
                                }
                            }
                        }, si3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == ilc.h(i6).e() ? true : z);
                    }
                    if (w6bVar.h() && i39Var2.d) {
                        z2 = true;
                        L.b(R.drawable.msg_removefolder, ki6.M0(2131749987, str), new xa8((Object) i39Var2, (Object) savedStarGift, (Object) L, (byte) 21), true);
                        L.H();
                        L.u();
                    } else {
                        z2 = true;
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
                        L.g0 = true;
                        L.o0 = true;
                        L.c0();
                        m35Var2.E.getImageReceiver().w0(true);
                        z4 = true;
                    }
                    z4 = z;
                }
            }
            z = false;
            z4 = z;
        }
        return Boolean.valueOf(z4);
    }

    @Override // anc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        kic kicVar = (kic) obj;
        i39 i39Var = this.a;
        opa opaVar = i39Var.a;
        int i = i39Var.b;
        if (i39Var.e != null) {
            Object obj3 = kicVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (!i39Var.h) {
                    v4b v4bVar = new v4b(i39Var.getContext(), i39Var.b, opaVar.c, gyb.a1(i39Var.c), null);
                    v4bVar.i3 = new y29(i39Var, (byte) 2);
                    v4bVar.L2 = new se8((Object) i39Var, (Object) savedStarGift, (byte) 16);
                    v4bVar.j2(savedStarGift, i39Var.e);
                    v4bVar.show();
                    return;
                }
                if (i39Var.d || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                boolean z = savedStarGift.pinned_to_top;
                boolean z2 = !z;
                if (!z && savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = i39Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                }
                if (i39Var.e.r(savedStarGift, z2, true)) {
                    m41.b0(opaVar.a).Q(R.raw.chats_infotip, 36, ki6.H(',', "GiftsPinLimit", oj7.s1(i).n4.S1.f())).j();
                }
                if (z) {
                    return;
                }
                i39Var.f.A0(0);
            }
        }
    }
}
