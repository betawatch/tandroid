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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ea9 implements cge, dge {
    public final /* synthetic */ la9 a;

    public /* synthetic */ ea9(la9 la9Var) {
        this.a = la9Var;
    }

    @Override // dge
    public final Boolean e(zae zaeVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        la9 la9Var;
        TL_stars.SavedStarGift savedStarGift;
        q85 q85Var;
        final la9 la9Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        q85 q85Var2;
        boolean z2;
        String str;
        int i;
        int i2;
        String str2;
        int i3;
        int i4;
        String M0;
        int i5;
        q85 q85Var3;
        int i6;
        boolean z3;
        TL_stars.SavedStarGift savedStarGift3;
        la9 la9Var3 = this.a;
        int i7 = la9Var3.b;
        vxa vxaVar = la9Var3.a;
        boolean z4 = false;
        int i8 = 0;
        if (la9Var3.e != null) {
            if (view instanceof q85) {
                Object obj = zaeVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    q85 q85Var4 = (q85) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = vxaVar.a;
                    jfb jfbVar = vxaVar.e;
                    w66 L = w66.L(eVar, view);
                    vxaVar.N = L;
                    byte b = 3;
                    if (jfbVar.h()) {
                        if (!la9Var3.d) {
                            jfbVar.d().size();
                        }
                        w66 M = L.M();
                        M.b(R.drawable.ic_ab_back, oo6.M0(2131753710, null), new rq1(L, b), false);
                        M.k();
                        yo3 yo3Var = new yo3(la9Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout = new LinearLayout(la9Var3.getContext());
                        yo3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z5 = true;
                        M.r(yo3Var, hyg.o(-1, -2));
                        if (jfbVar.d().size() + 1 < wp7.w1(i7).r4.F.f()) {
                            c8 c8Var = new c8(0, la9Var3.c, la9Var3.getContext(), false, false);
                            c8Var.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
                            int i9 = fqd.y8;
                            c8Var.c(i9, fqd.z8);
                            c8Var.i(0.12f, i9);
                            c8Var.k(oo6.M0(2131749976, null), R.drawable.menu_folder_add, null);
                            c8Var.setOnClickListener(new k75(la9Var3, L, savedStarGift4, (byte) 17));
                            linearLayout.addView(c8Var, hyg.o(-1, -2));
                        }
                        ArrayList d = jfbVar.d();
                        int size = d.size();
                        int i10 = 0;
                        LinearLayout linearLayout2 = linearLayout;
                        while (i10 < size) {
                            int i11 = i10 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i10);
                            ArrayList arrayList = jfbVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = arrayList.size();
                            while (true) {
                                if (i8 >= size2) {
                                    q85Var3 = q85Var4;
                                    i6 = size;
                                    z3 = false;
                                    break;
                                }
                                Object obj2 = arrayList.get(i8);
                                i8++;
                                q85Var3 = q85Var4;
                                if (tfb.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                    i6 = size;
                                    z3 = z5;
                                    break;
                                }
                                q85Var4 = q85Var3;
                            }
                            c8 c8Var2 = new c8(2, la9Var3.c, la9Var3.getContext(), false, false);
                            c8Var2.setChecked(z3);
                            la9 la9Var4 = la9Var3;
                            c8Var2.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
                            int i12 = fqd.y8;
                            c8Var2.c(i12, fqd.z8);
                            c8Var2.i(0.12f, i12);
                            if (tL_starGiftCollection.icon != null) {
                                ja9 ja9Var = new ja9(3, i7, tL_starGiftCollection.icon);
                                ImageView imageView = c8Var2.getImageView();
                                savedStarGift3 = savedStarGift4;
                                imageView.addOnAttachStateChangeListener(new ke(ja9Var, z5 ? (byte) 1 : (byte) 0));
                                c8Var2.k(tL_starGiftCollection.title, 0, ja9Var);
                            } else {
                                savedStarGift3 = savedStarGift4;
                                c8Var2.k(tL_starGiftCollection.title, R.drawable.msg_folders, null);
                            }
                            ArrayList arrayList2 = d;
                            int i13 = i6;
                            LinearLayout linearLayout3 = linearLayout2;
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            c8Var2.setOnClickListener(new vh7(la9Var4, z3, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout3.addView(c8Var2, hyg.o(-1, -2));
                            la9Var3 = la9Var4;
                            savedStarGift4 = savedStarGift5;
                            d = arrayList2;
                            i10 = i11;
                            size = i13;
                            z5 = true;
                            i8 = 0;
                            linearLayout2 = linearLayout3;
                            q85Var4 = q85Var3;
                        }
                        la9Var = la9Var3;
                        savedStarGift = savedStarGift4;
                        q85Var = q85Var4;
                        L.b(R.drawable.msg_addfolder, oo6.M0(2131750275, null), new s30(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        la9Var = la9Var3;
                        savedStarGift = savedStarGift4;
                        q85Var = q85Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (!vxaVar.c() || la9Var.d || (savedStarGift.unsaved && savedStarGift.pinned_to_top)) {
                            la9Var2 = la9Var;
                            savedStarGift2 = savedStarGift;
                            q85Var2 = q85Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (vxaVar.c() && la9Var2.d) {
                                L.b(R.drawable.tabs_reorder, oo6.M0(2131749910, null), new ba9(la9Var2, z2 ? (byte) 1 : (byte) 0), false);
                            }
                        } else {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = oo6.M0(2131749750, null);
                                i5 = R.drawable.msg_unpin;
                            } else {
                                str = null;
                                M0 = oo6.M0(2131749955, null);
                                i5 = R.drawable.msg_pin;
                            }
                            la9 la9Var5 = la9Var;
                            int i14 = i5;
                            la9Var2 = la9Var5;
                            savedStarGift2 = savedStarGift;
                            q85Var2 = q85Var;
                            z2 = true;
                            L.b(i14, M0, new m59((Object) la9Var2, (Object) savedStarGift2, (Object) q85Var2, (Object) view, (byte) 5), false);
                            L.l(R.drawable.tabs_reorder, oo6.M0(2131749910, str), new ba9(la9Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = wp7.w1(i7).S2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (hdb.G1(i7, cm3.n(tL_starGiftUnique.owner_id))) {
                            if (hdb.I1(i7, tL_starGiftUnique)) {
                                i3 = R.drawable.menu_takeoff;
                                i4 = 2131749745;
                            } else {
                                i3 = R.drawable.menu_wear;
                                i4 = 2131749708;
                            }
                            final byte b2 = 0;
                            L.b(i3, oo6.M0(i4, str), new Runnable() { // from class: ca9
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                    switch (b3) {
                                        case 0:
                                            la9 la9Var6 = la9Var2;
                                            ka9 ka9Var = new ka9(la9Var6, la9Var6.getContext(), la9Var6.b, la9Var6.a.c, la9Var6.c, (byte) 0);
                                            ka9Var.n2(savedStarGift6, null);
                                            ka9Var.E2(false);
                                            break;
                                        case 1:
                                            la9 la9Var7 = la9Var2;
                                            ka9 ka9Var2 = new ka9(la9Var7, la9Var7.getContext(), la9Var7.b, la9Var7.a.c, la9Var7.c, (byte) 1);
                                            ka9Var2.n2(savedStarGift6, null);
                                            ka9Var2.N1();
                                            break;
                                        default:
                                            la9 la9Var8 = la9Var2;
                                            ka9 ka9Var3 = new ka9(la9Var8, la9Var8.getContext(), la9Var8.b, la9Var8.a.c, la9Var8.c, (byte) 2);
                                            ka9Var3.n2(savedStarGift6, null);
                                            ka9Var3.a2();
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.l(R.drawable.msg_link2, oo6.M0(2131751685, str), new s39(la9Var2, str2, (byte) 21), str2 != null ? z2 ? 1 : 0 : false);
                        boolean z6 = str2 != null ? z2 ? 1 : 0 : false;
                        String M02 = oo6.M0(2131745015, str);
                        final byte b3 = z2 ? (byte) 1 : (byte) 0;
                        L.l(R.drawable.msg_share, M02, new Runnable() { // from class: ca9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b32) {
                                    case 0:
                                        la9 la9Var6 = la9Var2;
                                        ka9 ka9Var = new ka9(la9Var6, la9Var6.getContext(), la9Var6.b, la9Var6.a.c, la9Var6.c, (byte) 0);
                                        ka9Var.n2(savedStarGift6, null);
                                        ka9Var.E2(false);
                                        break;
                                    case 1:
                                        la9 la9Var7 = la9Var2;
                                        ka9 ka9Var2 = new ka9(la9Var7, la9Var7.getContext(), la9Var7.b, la9Var7.a.c, la9Var7.c, (byte) 1);
                                        ka9Var2.n2(savedStarGift6, null);
                                        ka9Var2.N1();
                                        break;
                                    default:
                                        la9 la9Var8 = la9Var2;
                                        ka9 ka9Var3 = new ka9(la9Var8, la9Var8.getContext(), la9Var8.b, la9Var8.a.c, la9Var8.c, (byte) 2);
                                        ka9Var3.n2(savedStarGift6, null);
                                        ka9Var3.a2();
                                        break;
                                }
                            }
                        }, z6);
                    } else {
                        la9Var2 = la9Var;
                        savedStarGift2 = savedStarGift;
                        q85Var2 = q85Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (vxaVar.c() && la9Var2.d) {
                            L.b(R.drawable.tabs_reorder, oo6.M0(2131749910, null), new ba9(la9Var2, (byte) 3), false);
                        }
                    }
                    if (hdb.G1(i7, vxaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = R.drawable.msg_message;
                            i2 = 2131749847;
                        } else {
                            i = R.drawable.menu_hide_gift;
                            i2 = 2131750065;
                        }
                        z = false;
                        L.b(i, oo6.M0(i2, str), new h98((Object) la9Var2, (Object) savedStarGift2, (Object) q85Var2, (byte) 27), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        final byte b4 = 2;
                        L.l(R.drawable.menu_transfer, oo6.M0(2131749784, str), new Runnable() { // from class: ca9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b4;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b32) {
                                    case 0:
                                        la9 la9Var6 = la9Var2;
                                        ka9 ka9Var = new ka9(la9Var6, la9Var6.getContext(), la9Var6.b, la9Var6.a.c, la9Var6.c, (byte) 0);
                                        ka9Var.n2(savedStarGift6, null);
                                        ka9Var.E2(false);
                                        break;
                                    case 1:
                                        la9 la9Var7 = la9Var2;
                                        ka9 ka9Var2 = new ka9(la9Var7, la9Var7.getContext(), la9Var7.b, la9Var7.a.c, la9Var7.c, (byte) 1);
                                        ka9Var2.n2(savedStarGift6, null);
                                        ka9Var2.N1();
                                        break;
                                    default:
                                        la9 la9Var8 = la9Var2;
                                        ka9 ka9Var3 = new ka9(la9Var8, la9Var8.getContext(), la9Var8.b, la9Var8.a.c, la9Var8.c, (byte) 2);
                                        ka9Var3.n2(savedStarGift6, null);
                                        ka9Var3.a2();
                                        break;
                                }
                            }
                        }, cm3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == aee.h(i7).e() ? z2 : z);
                    }
                    if (jfbVar.h() && la9Var2.d) {
                        L.b(R.drawable.msg_removefolder, oo6.M0(2131749916, str), new h98((Object) la9Var2, (Object) savedStarGift2, (Object) L, (byte) 28), z2);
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
                        q85Var2.H.getImageReceiver().v0(z2);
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

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        zae zaeVar = (zae) obj;
        la9 la9Var = this.a;
        vxa vxaVar = la9Var.a;
        int i = la9Var.b;
        if (la9Var.e != null) {
            Object obj3 = zaeVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (!la9Var.h) {
                    hdb hdbVar = new hdb(la9Var.getContext(), la9Var.b, vxaVar.c, la9Var.c, null);
                    hdbVar.o3 = new ba9(la9Var, (byte) 2);
                    hdbVar.O2 = new hk8((Object) la9Var, (Object) savedStarGift, (byte) 19);
                    hdbVar.n2(savedStarGift, la9Var.e);
                    hdbVar.show();
                    return;
                }
                if (la9Var.d || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                boolean z = savedStarGift.pinned_to_top;
                boolean z2 = !z;
                if (!z && savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    ndd nddVar = new ndd();
                    nddVar.stargift = la9Var.e.h(savedStarGift);
                    nddVar.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(i).sendRequest(nddVar, null, 64);
                }
                if (la9Var.e.r(savedStarGift, z2, true)) {
                    w51.b0(vxaVar.a).Q(R.raw.chats_infotip, 36, oo6.H(',', "GiftsPinLimit", wp7.w1(i).r4.Z1.f())).j();
                }
                if (z) {
                    return;
                }
                la9Var.f.B0(0);
            }
        }
    }
}
