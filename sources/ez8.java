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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ez8 implements nic, oic {
    public final /* synthetic */ jz8 a;

    public /* synthetic */ ez8(jz8 jz8Var) {
        this.a = jz8Var;
    }

    @Override // oic
    public final Boolean e(bec becVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        jz8 jz8Var;
        TL_stars.SavedStarGift savedStarGift;
        a15 a15Var;
        final jz8 jz8Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        a15 a15Var2;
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
        a15 a15Var3;
        boolean z3;
        TL_stars.SavedStarGift savedStarGift3;
        jz8 jz8Var3 = this.a;
        int i6 = jz8Var3.b;
        qla qlaVar = jz8Var3.a;
        boolean z4 = false;
        int i7 = 0;
        if (jz8Var3.e != null) {
            if (view instanceof a15) {
                Object obj = becVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    a15 a15Var4 = (a15) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = qlaVar.a;
                    r2b r2bVar = qlaVar.e;
                    by5 L = by5.L(eVar, view);
                    qlaVar.J = L;
                    byte b = 5;
                    byte b2 = 2;
                    if (r2bVar.h()) {
                        if (!jz8Var3.d) {
                            r2bVar.d().size();
                        }
                        by5 M = L.M();
                        M.b(R.drawable.ic_ab_back, of6.M0(2131753741, null), new wo1(L, b2), false);
                        M.k();
                        rk3 rk3Var = new rk3(jz8Var3.getContext(), b);
                        LinearLayout linearLayout = new LinearLayout(jz8Var3.getContext());
                        rk3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z5 = true;
                        M.r(rk3Var, sye.o(-1, -2));
                        if (r2bVar.d().size() + 1 < yg7.s1(i6).l4.A.f()) {
                            a8 a8Var = new a8(0, jz8Var3.c, jz8Var3.getContext(), false, false);
                            a8Var.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
                            int i8 = wtb.E8;
                            a8Var.c(i8, wtb.F8);
                            a8Var.h(0.12f, i8);
                            a8Var.j(of6.M0(2131750049, null), R.drawable.menu_folder_add, null);
                            a8Var.setOnClickListener(new tz4(jz8Var3, L, savedStarGift4, (byte) 17));
                            linearLayout.addView(a8Var, sye.o(-1, -2));
                        }
                        ArrayList d = r2bVar.d();
                        int size = d.size();
                        int i9 = 0;
                        LinearLayout linearLayout2 = linearLayout;
                        while (i9 < size) {
                            int i10 = i9 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i9);
                            ArrayList arrayList = r2bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = arrayList.size();
                            while (true) {
                                if (i7 >= size2) {
                                    a15Var3 = a15Var4;
                                    z3 = false;
                                    break;
                                }
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                a15Var3 = a15Var4;
                                if (b3b.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                    z3 = z5;
                                    break;
                                }
                                a15Var4 = a15Var3;
                            }
                            a8 a8Var2 = new a8(2, jz8Var3.c, jz8Var3.getContext(), false, false);
                            a8Var2.setChecked(z3);
                            jz8 jz8Var4 = jz8Var3;
                            a8Var2.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
                            int i11 = wtb.E8;
                            a8Var2.c(i11, wtb.F8);
                            a8Var2.h(0.12f, i11);
                            if (tL_starGiftCollection.icon != null) {
                                hz8 hz8Var = new hz8(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = a8Var2.getImageView();
                                savedStarGift3 = savedStarGift4;
                                imageView.addOnAttachStateChangeListener(new ed(hz8Var, z5 ? (byte) 1 : (byte) 0));
                                a8Var2.j(tL_starGiftCollection.title, 0, hz8Var);
                            } else {
                                savedStarGift3 = savedStarGift4;
                                a8Var2.j(tL_starGiftCollection.title, R.drawable.msg_folders, null);
                            }
                            ArrayList arrayList2 = d;
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            boolean z6 = z3;
                            LinearLayout linearLayout3 = linearLayout2;
                            a8Var2.setOnClickListener(new g97(jz8Var4, z6, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout3.addView(a8Var2, sye.o(-1, -2));
                            savedStarGift4 = savedStarGift5;
                            d = arrayList2;
                            size = size;
                            i9 = i10;
                            z5 = true;
                            i7 = 0;
                            jz8Var3 = jz8Var4;
                            linearLayout2 = linearLayout3;
                            a15Var4 = a15Var3;
                        }
                        jz8Var = jz8Var3;
                        savedStarGift = savedStarGift4;
                        a15Var = a15Var4;
                        L.b(R.drawable.msg_addfolder, of6.M0(2131750348, null), new z10(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        jz8Var = jz8Var3;
                        savedStarGift = savedStarGift4;
                        a15Var = a15Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (!qlaVar.c() || jz8Var.d || (savedStarGift.unsaved && savedStarGift.pinned_to_top)) {
                            jz8Var2 = jz8Var;
                            savedStarGift2 = savedStarGift;
                            a15Var2 = a15Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (qlaVar.c() && jz8Var2.d) {
                                L.b(R.drawable.tabs_reorder, of6.M0(2131749983, null), new zy8(jz8Var2, z2 ? (byte) 1 : (byte) 0), false);
                            }
                        } else {
                            if (savedStarGift.pinned_to_top) {
                                str3 = null;
                                M0 = of6.M0(2131749822, null);
                                i5 = R.drawable.msg_unpin;
                            } else {
                                str3 = null;
                                M0 = of6.M0(2131750028, null);
                                i5 = R.drawable.msg_pin;
                            }
                            int i12 = i5;
                            TL_stars.SavedStarGift savedStarGift6 = savedStarGift;
                            str = str3;
                            savedStarGift2 = savedStarGift6;
                            jz8Var2 = jz8Var;
                            a15Var2 = a15Var;
                            z2 = true;
                            L.b(i12, M0, new uu8((Object) jz8Var2, (Object) savedStarGift2, (Object) a15Var2, (Object) view, (byte) 5), false);
                            L.l(R.drawable.tabs_reorder, of6.M0(2131749983, str), new zy8(jz8Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = yg7.s1(i6).N2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (p0b.B1(i6, uh3.n(tL_starGiftUnique.owner_id))) {
                            if (p0b.D1(i6, tL_starGiftUnique)) {
                                i3 = R.drawable.menu_takeoff;
                                i4 = 2131749817;
                            } else {
                                i3 = R.drawable.menu_wear;
                                i4 = 2131749780;
                            }
                            final byte b3 = 0;
                            L.b(i3, of6.M0(i4, str), new Runnable() { // from class: az8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b4 = b3;
                                    TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                    switch (b4) {
                                        case 0:
                                            jz8 jz8Var5 = jz8Var2;
                                            iz8 iz8Var = new iz8(jz8Var5, jz8Var5.getContext(), jz8Var5.b, jz8Var5.a.c, jz8Var5.c, (byte) 0);
                                            iz8Var.i2(savedStarGift7, null);
                                            iz8Var.v2(false);
                                            break;
                                        case 1:
                                            jz8 jz8Var6 = jz8Var2;
                                            iz8 iz8Var2 = new iz8(jz8Var6, jz8Var6.getContext(), jz8Var6.b, jz8Var6.a.c, jz8Var6.c, (byte) 1);
                                            iz8Var2.i2(savedStarGift7, null);
                                            iz8Var2.I1();
                                            break;
                                        default:
                                            jz8 jz8Var7 = jz8Var2;
                                            iz8 iz8Var3 = new iz8(jz8Var7, jz8Var7.getContext(), jz8Var7.b, jz8Var7.a.c, jz8Var7.c, (byte) 2);
                                            iz8Var3.i2(savedStarGift7, null);
                                            iz8Var3.V1();
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.l(R.drawable.msg_link2, of6.M0(2131751719, str), new ms8(jz8Var2, str2, (byte) 23), str2 != null ? z2 ? 1 : 0 : false);
                        boolean z7 = str2 != null ? z2 ? 1 : 0 : false;
                        String M02 = of6.M0(2131745174, str);
                        final byte b4 = z2 ? (byte) 1 : (byte) 0;
                        L.l(R.drawable.msg_share, M02, new Runnable() { // from class: az8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                switch (b42) {
                                    case 0:
                                        jz8 jz8Var5 = jz8Var2;
                                        iz8 iz8Var = new iz8(jz8Var5, jz8Var5.getContext(), jz8Var5.b, jz8Var5.a.c, jz8Var5.c, (byte) 0);
                                        iz8Var.i2(savedStarGift7, null);
                                        iz8Var.v2(false);
                                        break;
                                    case 1:
                                        jz8 jz8Var6 = jz8Var2;
                                        iz8 iz8Var2 = new iz8(jz8Var6, jz8Var6.getContext(), jz8Var6.b, jz8Var6.a.c, jz8Var6.c, (byte) 1);
                                        iz8Var2.i2(savedStarGift7, null);
                                        iz8Var2.I1();
                                        break;
                                    default:
                                        jz8 jz8Var7 = jz8Var2;
                                        iz8 iz8Var3 = new iz8(jz8Var7, jz8Var7.getContext(), jz8Var7.b, jz8Var7.a.c, jz8Var7.c, (byte) 2);
                                        iz8Var3.i2(savedStarGift7, null);
                                        iz8Var3.V1();
                                        break;
                                }
                            }
                        }, z7);
                    } else {
                        jz8Var2 = jz8Var;
                        savedStarGift2 = savedStarGift;
                        a15Var2 = a15Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (qlaVar.c() && jz8Var2.d) {
                            L.b(R.drawable.tabs_reorder, of6.M0(2131749983, null), new zy8(jz8Var2, (byte) 3), false);
                        }
                    }
                    if (p0b.B1(i6, qlaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = R.drawable.msg_message;
                            i2 = 2131749919;
                        } else {
                            i = R.drawable.menu_hide_gift;
                            i2 = 2131750138;
                        }
                        z = false;
                        L.b(i, of6.M0(i2, str), new ab8((Object) jz8Var2, (Object) savedStarGift2, (Object) a15Var2, (byte) 17), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        final byte b5 = 2;
                        L.l(R.drawable.menu_transfer, of6.M0(2131749856, str), new Runnable() { // from class: az8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b5;
                                TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                switch (b42) {
                                    case 0:
                                        jz8 jz8Var5 = jz8Var2;
                                        iz8 iz8Var = new iz8(jz8Var5, jz8Var5.getContext(), jz8Var5.b, jz8Var5.a.c, jz8Var5.c, (byte) 0);
                                        iz8Var.i2(savedStarGift7, null);
                                        iz8Var.v2(false);
                                        break;
                                    case 1:
                                        jz8 jz8Var6 = jz8Var2;
                                        iz8 iz8Var2 = new iz8(jz8Var6, jz8Var6.getContext(), jz8Var6.b, jz8Var6.a.c, jz8Var6.c, (byte) 1);
                                        iz8Var2.i2(savedStarGift7, null);
                                        iz8Var2.I1();
                                        break;
                                    default:
                                        jz8 jz8Var7 = jz8Var2;
                                        iz8 iz8Var3 = new iz8(jz8Var7, jz8Var7.getContext(), jz8Var7.b, jz8Var7.a.c, jz8Var7.c, (byte) 2);
                                        iz8Var3.i2(savedStarGift7, null);
                                        iz8Var3.V1();
                                        break;
                                }
                            }
                        }, uh3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == xgc.h(i6).e() ? z2 : z);
                    }
                    if (r2bVar.h() && jz8Var2.d) {
                        L.b(R.drawable.msg_removefolder, of6.M0(2131749989, str), new ab8((Object) jz8Var2, (Object) savedStarGift2, (Object) L, (byte) 16), z2);
                        L.H();
                        L.u();
                    }
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = z2;
                        L.v = z2;
                        L.Q = z2;
                        Point point = ol.q;
                        int min = Math.min(point.x, point.y);
                        L.S = min - ol.M(32.0f);
                        L.T = (int) (min * 0.6f);
                        L.a0 = z2;
                        L.h0 = z2;
                        L.c0();
                        a15Var2.E.getImageReceiver().w0(z2);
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

    @Override // nic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        bec becVar = (bec) obj;
        jz8 jz8Var = this.a;
        qla qlaVar = jz8Var.a;
        int i = jz8Var.b;
        if (jz8Var.e != null) {
            Object obj3 = becVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (!jz8Var.h) {
                    p0b p0bVar = new p0b(jz8Var.getContext(), jz8Var.b, qlaVar.c, jz8Var.c, null);
                    p0bVar.e3 = new zy8(jz8Var, (byte) 2);
                    p0bVar.I2 = new ld8((Object) jz8Var, (Object) savedStarGift, (byte) 15);
                    p0bVar.i2(savedStarGift, jz8Var.e);
                    p0bVar.show();
                    return;
                }
                if (jz8Var.d || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                boolean z = savedStarGift.pinned_to_top;
                boolean z2 = !z;
                if (!z && savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = jz8Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                }
                if (jz8Var.e.q(savedStarGift, z2, true)) {
                    b41.b0(qlaVar.a).Q(R.raw.chats_infotip, 36, of6.H(',', "GiftsPinLimit", yg7.s1(i).l4.T1.f())).j();
                }
                if (z) {
                    return;
                }
                jz8Var.f.z0(0);
            }
        }
    }
}
