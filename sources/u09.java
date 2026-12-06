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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class u09 implements kkc, lkc {
    public final /* synthetic */ b19 a;

    public /* synthetic */ u09(b19 b19Var) {
        this.a = b19Var;
    }

    @Override // lkc
    public final Boolean h(yfc yfcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        b19 b19Var;
        TL_stars.SavedStarGift savedStarGift;
        q15 q15Var;
        final b19 b19Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        q15 q15Var2;
        boolean z2;
        String str;
        int i;
        int i2;
        String str2;
        int i3;
        int i4;
        String M0;
        int i5;
        q15 q15Var3;
        LinearLayout linearLayout;
        boolean z3;
        TL_stars.SavedStarGift savedStarGift3;
        b19 b19Var3 = this.a;
        int i6 = b19Var3.b;
        mna mnaVar = b19Var3.a;
        boolean z4 = false;
        int i7 = 0;
        if (b19Var3.e != null) {
            if (view instanceof q15) {
                Object obj = yfcVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    q15 q15Var4 = (q15) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = mnaVar.a;
                    n4b n4bVar = mnaVar.e;
                    sy5 L = sy5.L(eVar, view);
                    mnaVar.K = L;
                    byte b = 2;
                    if (n4bVar.h()) {
                        if (!b19Var3.d) {
                            n4bVar.d().size();
                        }
                        sy5 M = L.M();
                        M.b(R.drawable.ic_ab_back, fg6.M0(2131753741, null), new uo1(L, b), false);
                        M.k();
                        xk3 xk3Var = new xk3(b19Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout2 = new LinearLayout(b19Var3.getContext());
                        xk3Var.addView(linearLayout2);
                        linearLayout2.setOrientation(1);
                        boolean z5 = true;
                        M.r(xk3Var, n0f.o(-1, -2));
                        if (n4bVar.d().size() + 1 < qh7.s1(i6).n4.B.f()) {
                            c8 c8Var = new c8(0, b19Var3.c, b19Var3.getContext(), false, false);
                            c8Var.setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
                            int i8 = svb.E8;
                            c8Var.c(i8, svb.F8);
                            c8Var.i(0.12f, i8);
                            c8Var.k(fg6.M0(2131750050, null), R.drawable.menu_folder_add, null);
                            c8Var.setOnClickListener(new j05(b19Var3, L, savedStarGift4, (byte) 17));
                            linearLayout2.addView(c8Var, n0f.o(-1, -2));
                        }
                        ArrayList d = n4bVar.d();
                        int size = d.size();
                        int i9 = 0;
                        LinearLayout linearLayout3 = linearLayout2;
                        while (i9 < size) {
                            int i10 = i9 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i9);
                            ArrayList arrayList = n4bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = arrayList.size();
                            while (true) {
                                if (i7 >= size2) {
                                    q15Var3 = q15Var4;
                                    linearLayout = linearLayout3;
                                    z3 = false;
                                    break;
                                }
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                q15Var3 = q15Var4;
                                if (x4b.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                    linearLayout = linearLayout3;
                                    z3 = z5;
                                    break;
                                }
                                q15Var4 = q15Var3;
                            }
                            c8 c8Var2 = new c8(2, b19Var3.c, b19Var3.getContext(), false, false);
                            c8Var2.setChecked(z3);
                            b19 b19Var4 = b19Var3;
                            c8Var2.setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
                            int i11 = svb.E8;
                            c8Var2.c(i11, svb.F8);
                            c8Var2.i(0.12f, i11);
                            if (tL_starGiftCollection.icon != null) {
                                z09 z09Var = new z09(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = c8Var2.getImageView();
                                savedStarGift3 = savedStarGift4;
                                imageView.addOnAttachStateChangeListener(new jd(z09Var, z5 ? (byte) 1 : (byte) 0));
                                c8Var2.k(tL_starGiftCollection.title, 0, z09Var);
                            } else {
                                savedStarGift3 = savedStarGift4;
                                c8Var2.k(tL_starGiftCollection.title, R.drawable.msg_folders, null);
                            }
                            ArrayList arrayList2 = d;
                            int i12 = size;
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            c8Var2.setOnClickListener(new y97(b19Var4, z3, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout.addView(c8Var2, n0f.o(-1, -2));
                            linearLayout3 = linearLayout;
                            b19Var3 = b19Var4;
                            savedStarGift4 = savedStarGift5;
                            d = arrayList2;
                            size = i12;
                            i9 = i10;
                            q15Var4 = q15Var3;
                            z5 = true;
                            i7 = 0;
                        }
                        b19Var = b19Var3;
                        savedStarGift = savedStarGift4;
                        q15Var = q15Var4;
                        L.b(R.drawable.msg_addfolder, fg6.M0(2131750349, null), new f20(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        b19Var = b19Var3;
                        savedStarGift = savedStarGift4;
                        q15Var = q15Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (!mnaVar.c() || b19Var.d || (savedStarGift.unsaved && savedStarGift.pinned_to_top)) {
                            b19Var2 = b19Var;
                            savedStarGift2 = savedStarGift;
                            q15Var2 = q15Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (mnaVar.c() && b19Var2.d) {
                                L.b(R.drawable.tabs_reorder, fg6.M0(2131749984, null), new r09(b19Var2, z2 ? (byte) 1 : (byte) 0), false);
                            }
                        } else {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = fg6.M0(2131749823, null);
                                i5 = R.drawable.msg_unpin;
                            } else {
                                str = null;
                                M0 = fg6.M0(2131750029, null);
                                i5 = R.drawable.msg_pin;
                            }
                            b19 b19Var5 = b19Var;
                            int i13 = i5;
                            b19Var2 = b19Var5;
                            savedStarGift2 = savedStarGift;
                            q15Var2 = q15Var;
                            z2 = true;
                            L.b(i13, M0, new iw8((Object) b19Var2, (Object) savedStarGift2, (Object) q15Var2, (Object) view, (byte) 5), false);
                            L.l(R.drawable.tabs_reorder, fg6.M0(2131749984, str), new r09(b19Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = qh7.s1(i6).P2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (m2b.B1(i6, ai3.n(tL_starGiftUnique.owner_id))) {
                            if (m2b.D1(i6, tL_starGiftUnique)) {
                                i3 = R.drawable.menu_takeoff;
                                i4 = 2131749818;
                            } else {
                                i3 = R.drawable.menu_wear;
                                i4 = 2131749781;
                            }
                            final byte b2 = 0;
                            L.b(i3, fg6.M0(i4, str), new Runnable() { // from class: s09
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                    switch (b3) {
                                        case 0:
                                            b19 b19Var6 = b19Var2;
                                            a19 a19Var = new a19(b19Var6, b19Var6.getContext(), b19Var6.b, b19Var6.a.c, svb.b1(b19Var6.c), (byte) 0);
                                            a19Var.i2(savedStarGift6, null);
                                            a19Var.v2(false);
                                            break;
                                        case 1:
                                            b19 b19Var7 = b19Var2;
                                            a19 a19Var2 = new a19(b19Var7, b19Var7.getContext(), b19Var7.b, b19Var7.a.c, svb.b1(b19Var7.c), (byte) 1);
                                            a19Var2.i2(savedStarGift6, null);
                                            a19Var2.I1();
                                            break;
                                        default:
                                            b19 b19Var8 = b19Var2;
                                            a19 a19Var3 = new a19(b19Var8, b19Var8.getContext(), b19Var8.b, b19Var8.a.c, svb.b1(b19Var8.c), (byte) 2);
                                            a19Var3.i2(savedStarGift6, null);
                                            a19Var3.V1();
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.l(R.drawable.msg_link2, fg6.M0(2131751720, str), new zy8(b19Var2, str2, (byte) 3), str2 != null ? z2 ? 1 : 0 : false);
                        boolean z6 = str2 != null ? z2 ? 1 : 0 : false;
                        String M02 = fg6.M0(2131745132, str);
                        final byte b3 = z2 ? (byte) 1 : (byte) 0;
                        L.l(R.drawable.msg_share, M02, new Runnable() { // from class: s09
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b32) {
                                    case 0:
                                        b19 b19Var6 = b19Var2;
                                        a19 a19Var = new a19(b19Var6, b19Var6.getContext(), b19Var6.b, b19Var6.a.c, svb.b1(b19Var6.c), (byte) 0);
                                        a19Var.i2(savedStarGift6, null);
                                        a19Var.v2(false);
                                        break;
                                    case 1:
                                        b19 b19Var7 = b19Var2;
                                        a19 a19Var2 = new a19(b19Var7, b19Var7.getContext(), b19Var7.b, b19Var7.a.c, svb.b1(b19Var7.c), (byte) 1);
                                        a19Var2.i2(savedStarGift6, null);
                                        a19Var2.I1();
                                        break;
                                    default:
                                        b19 b19Var8 = b19Var2;
                                        a19 a19Var3 = new a19(b19Var8, b19Var8.getContext(), b19Var8.b, b19Var8.a.c, svb.b1(b19Var8.c), (byte) 2);
                                        a19Var3.i2(savedStarGift6, null);
                                        a19Var3.V1();
                                        break;
                                }
                            }
                        }, z6);
                    } else {
                        b19Var2 = b19Var;
                        savedStarGift2 = savedStarGift;
                        q15Var2 = q15Var;
                        byte b4 = 3;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (mnaVar.c() && b19Var2.d) {
                            L.b(R.drawable.tabs_reorder, fg6.M0(2131749984, null), new r09(b19Var2, b4), false);
                        }
                    }
                    if (m2b.B1(i6, mnaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = R.drawable.msg_message;
                            i2 = 2131749920;
                        } else {
                            i = R.drawable.menu_hide_gift;
                            i2 = 2131750139;
                        }
                        z = false;
                        L.b(i, fg6.M0(i2, str), new ic8((Object) b19Var2, (Object) savedStarGift2, (Object) q15Var2, (byte) 17), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        final byte b5 = 2;
                        L.l(R.drawable.menu_transfer, fg6.M0(2131749857, str), new Runnable() { // from class: s09
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b5;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b32) {
                                    case 0:
                                        b19 b19Var6 = b19Var2;
                                        a19 a19Var = new a19(b19Var6, b19Var6.getContext(), b19Var6.b, b19Var6.a.c, svb.b1(b19Var6.c), (byte) 0);
                                        a19Var.i2(savedStarGift6, null);
                                        a19Var.v2(false);
                                        break;
                                    case 1:
                                        b19 b19Var7 = b19Var2;
                                        a19 a19Var2 = new a19(b19Var7, b19Var7.getContext(), b19Var7.b, b19Var7.a.c, svb.b1(b19Var7.c), (byte) 1);
                                        a19Var2.i2(savedStarGift6, null);
                                        a19Var2.I1();
                                        break;
                                    default:
                                        b19 b19Var8 = b19Var2;
                                        a19 a19Var3 = new a19(b19Var8, b19Var8.getContext(), b19Var8.b, b19Var8.a.c, svb.b1(b19Var8.c), (byte) 2);
                                        a19Var3.i2(savedStarGift6, null);
                                        a19Var3.V1();
                                        break;
                                }
                            }
                        }, ai3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == uic.h(i6).e() ? z2 : z);
                    }
                    if (n4bVar.h() && b19Var2.d) {
                        L.b(R.drawable.msg_removefolder, fg6.M0(2131749990, str), new ic8((Object) b19Var2, (Object) savedStarGift2, (Object) L, (byte) 18), z2);
                        L.H();
                        L.u();
                    }
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = z2;
                        L.v = z2;
                        L.S = z2;
                        Point point = ul.q;
                        int min = Math.min(point.x, point.y);
                        L.U = min - ul.M(32.0f);
                        L.V = (int) (min * 0.6f);
                        L.g0 = z2;
                        L.o0 = z2;
                        L.c0();
                        q15Var2.E.getImageReceiver().w0(z2);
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

    @Override // kkc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        yfc yfcVar = (yfc) obj;
        b19 b19Var = this.a;
        mna mnaVar = b19Var.a;
        int i = b19Var.b;
        if (b19Var.e != null) {
            Object obj3 = yfcVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (!b19Var.h) {
                    m2b m2bVar = new m2b(b19Var.getContext(), b19Var.b, mnaVar.c, svb.b1(b19Var.c), null);
                    m2bVar.e3 = new r09(b19Var, (byte) 2);
                    m2bVar.I2 = new bf8((Object) b19Var, (Object) savedStarGift, (byte) 14);
                    m2bVar.i2(savedStarGift, b19Var.e);
                    m2bVar.show();
                    return;
                }
                if (b19Var.d || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                boolean z = savedStarGift.pinned_to_top;
                boolean z2 = !z;
                if (!z && savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = b19Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                }
                if (b19Var.e.r(savedStarGift, z2, true)) {
                    h41.b0(mnaVar.a).Q(R.raw.chats_infotip, 36, fg6.H(',', "GiftsPinLimit", qh7.s1(i).n4.U1.f())).j();
                }
                if (z) {
                    return;
                }
                b19Var.f.z0(0);
            }
        }
    }
}
