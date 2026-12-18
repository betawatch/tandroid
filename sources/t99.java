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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class t99 implements wvc, xvc {
    public final /* synthetic */ aa9 a;

    public /* synthetic */ t99(aa9 aa9Var) {
        this.a = aa9Var;
    }

    @Override // xvc
    public final Boolean e(zqc zqcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        aa9 aa9Var;
        final TL_stars.SavedStarGift savedStarGift;
        o75 o75Var;
        final aa9 aa9Var2;
        o75 o75Var2;
        String str;
        boolean z2;
        int i;
        int i2;
        String str2;
        int i3;
        int i4;
        String M0;
        int i5;
        o75 o75Var3;
        boolean z3;
        TL_stars.SavedStarGift savedStarGift2;
        aa9 aa9Var3 = this.a;
        int i6 = aa9Var3.b;
        mxa mxaVar = aa9Var3.a;
        boolean z4 = false;
        int i7 = 0;
        if (aa9Var3.e != null) {
            if (view instanceof o75) {
                Object obj = zqcVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    o75 o75Var4 = (o75) view;
                    TL_stars.SavedStarGift savedStarGift3 = (TL_stars.SavedStarGift) obj;
                    e eVar = mxaVar.a;
                    qeb qebVar = mxaVar.e;
                    y56 L = y56.L(eVar, view);
                    mxaVar.N = L;
                    byte b = 2;
                    if (qebVar.h()) {
                        if (!aa9Var3.d) {
                            qebVar.d().size();
                        }
                        y56 M = L.M();
                        M.b(R.drawable.ic_ab_back, on6.M0(2131753742, null), new aq1(L, b), false);
                        M.k();
                        bo3 bo3Var = new bo3(aa9Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout = new LinearLayout(aa9Var3.getContext());
                        bo3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z5 = true;
                        M.r(bo3Var, zdf.o(-1, -2));
                        if (qebVar.d().size() + 1 < ep7.s1(i6).q4.C.f()) {
                            c8 c8Var = new c8(0, aa9Var3.c, aa9Var3.getContext(), false, false);
                            c8Var.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
                            int i8 = j6c.y8;
                            c8Var.c(i8, j6c.z8);
                            c8Var.i(0.12f, i8);
                            c8Var.k(on6.M0(2131750023, null), R.drawable.menu_folder_add, null);
                            c8Var.setOnClickListener(new i65(aa9Var3, L, savedStarGift3, (byte) 17));
                            linearLayout.addView(c8Var, zdf.o(-1, -2));
                        }
                        ArrayList d = qebVar.d();
                        int size = d.size();
                        int i9 = 0;
                        LinearLayout linearLayout2 = linearLayout;
                        while (i9 < size) {
                            int i10 = i9 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i9);
                            ArrayList arrayList = qebVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = arrayList.size();
                            while (true) {
                                if (i7 >= size2) {
                                    o75Var3 = o75Var4;
                                    z3 = false;
                                    break;
                                }
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                o75Var3 = o75Var4;
                                if (afb.h((TL_stars.SavedStarGift) obj2, savedStarGift3)) {
                                    z3 = z5;
                                    break;
                                }
                                o75Var4 = o75Var3;
                            }
                            c8 c8Var2 = new c8(2, aa9Var3.c, aa9Var3.getContext(), false, false);
                            c8Var2.setChecked(z3);
                            aa9 aa9Var4 = aa9Var3;
                            c8Var2.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
                            int i11 = j6c.y8;
                            c8Var2.c(i11, j6c.z8);
                            c8Var2.i(0.12f, i11);
                            if (tL_starGiftCollection.icon != null) {
                                y99 y99Var = new y99(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = c8Var2.getImageView();
                                savedStarGift2 = savedStarGift3;
                                imageView.addOnAttachStateChangeListener(new jd(y99Var, z5 ? (byte) 1 : (byte) 0));
                                c8Var2.k(tL_starGiftCollection.title, 0, y99Var);
                            } else {
                                savedStarGift2 = savedStarGift3;
                                c8Var2.k(tL_starGiftCollection.title, R.drawable.msg_folders, null);
                            }
                            ArrayList arrayList2 = d;
                            LinearLayout linearLayout3 = linearLayout2;
                            TL_stars.SavedStarGift savedStarGift4 = savedStarGift2;
                            c8Var2.setOnClickListener(new hh7(aa9Var4, z3, tL_starGiftCollection, savedStarGift4, L, (byte) 1));
                            linearLayout3.addView(c8Var2, zdf.o(-1, -2));
                            linearLayout2 = linearLayout3;
                            savedStarGift3 = savedStarGift4;
                            aa9Var3 = aa9Var4;
                            d = arrayList2;
                            size = size;
                            i9 = i10;
                            o75Var4 = o75Var3;
                            z5 = true;
                            i7 = 0;
                        }
                        aa9Var = aa9Var3;
                        savedStarGift = savedStarGift3;
                        o75Var = o75Var4;
                        L.b(R.drawable.msg_addfolder, on6.M0(2131750322, null), new t20(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        aa9Var = aa9Var3;
                        savedStarGift = savedStarGift3;
                        o75Var = o75Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (!mxaVar.c() || aa9Var.d || (savedStarGift.unsaved && savedStarGift.pinned_to_top)) {
                            aa9Var2 = aa9Var;
                            o75Var2 = o75Var;
                            str = null;
                            if (mxaVar.c() && aa9Var2.d) {
                                L.b(R.drawable.tabs_reorder, on6.M0(2131749957, null), new q99(aa9Var2, (byte) 1), false);
                            }
                        } else {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = on6.M0(2131749797, null);
                                i5 = R.drawable.msg_unpin;
                            } else {
                                str = null;
                                M0 = on6.M0(2131750002, null);
                                i5 = R.drawable.msg_pin;
                            }
                            aa9 aa9Var5 = aa9Var;
                            int i12 = i5;
                            aa9Var2 = aa9Var5;
                            o75Var2 = o75Var;
                            L.b(i12, M0, new y49((Object) aa9Var2, (Object) savedStarGift, (Object) o75Var2, (Object) view, (byte) 7), false);
                            L.l(R.drawable.tabs_reorder, on6.M0(2131749957, str), new q99(aa9Var2, (byte) 0), savedStarGift.pinned_to_top);
                        }
                        TL_stars.StarGift starGift = savedStarGift.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = ep7.s1(i6).S2 + "/nft/" + savedStarGift.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (pcb.E1(i6, gl3.n(tL_starGiftUnique.owner_id))) {
                            if (pcb.G1(i6, tL_starGiftUnique)) {
                                i3 = R.drawable.menu_takeoff;
                                i4 = 2131749792;
                            } else {
                                i3 = R.drawable.menu_wear;
                                i4 = 2131749755;
                            }
                            final byte b2 = 0;
                            L.b(i3, on6.M0(i4, str), new Runnable() { // from class: r99
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                    switch (b3) {
                                        case 0:
                                            aa9 aa9Var6 = aa9Var2;
                                            z99 z99Var = new z99(aa9Var6, aa9Var6.getContext(), aa9Var6.b, aa9Var6.a.c, j6c.a1(aa9Var6.c), (byte) 0);
                                            z99Var.k2(savedStarGift5, null);
                                            z99Var.A2(false);
                                            break;
                                        case 1:
                                            aa9 aa9Var7 = aa9Var2;
                                            z99 z99Var2 = new z99(aa9Var7, aa9Var7.getContext(), aa9Var7.b, aa9Var7.a.c, j6c.a1(aa9Var7.c), (byte) 1);
                                            z99Var2.k2(savedStarGift5, null);
                                            z99Var2.L1();
                                            break;
                                        default:
                                            aa9 aa9Var8 = aa9Var2;
                                            z99 z99Var3 = new z99(aa9Var8, aa9Var8.getContext(), aa9Var8.b, aa9Var8.a.c, j6c.a1(aa9Var8.c), (byte) 2);
                                            z99Var3.k2(savedStarGift5, null);
                                            z99Var3.Y1();
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.l(R.drawable.msg_link2, on6.M0(2131751721, str), new k39(aa9Var2, str2, (byte) 20), str2 != null);
                        final byte b3 = 1;
                        L.l(R.drawable.msg_share, on6.M0(2131745057, str), new Runnable() { // from class: r99
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                switch (b32) {
                                    case 0:
                                        aa9 aa9Var6 = aa9Var2;
                                        z99 z99Var = new z99(aa9Var6, aa9Var6.getContext(), aa9Var6.b, aa9Var6.a.c, j6c.a1(aa9Var6.c), (byte) 0);
                                        z99Var.k2(savedStarGift5, null);
                                        z99Var.A2(false);
                                        break;
                                    case 1:
                                        aa9 aa9Var7 = aa9Var2;
                                        z99 z99Var2 = new z99(aa9Var7, aa9Var7.getContext(), aa9Var7.b, aa9Var7.a.c, j6c.a1(aa9Var7.c), (byte) 1);
                                        z99Var2.k2(savedStarGift5, null);
                                        z99Var2.L1();
                                        break;
                                    default:
                                        aa9 aa9Var8 = aa9Var2;
                                        z99 z99Var3 = new z99(aa9Var8, aa9Var8.getContext(), aa9Var8.b, aa9Var8.a.c, j6c.a1(aa9Var8.c), (byte) 2);
                                        z99Var3.k2(savedStarGift5, null);
                                        z99Var3.Y1();
                                        break;
                                }
                            }
                        }, str2 != null);
                    } else {
                        aa9Var2 = aa9Var;
                        o75Var2 = o75Var;
                        str = null;
                        if (mxaVar.c() && aa9Var2.d) {
                            L.b(R.drawable.tabs_reorder, on6.M0(2131749957, null), new q99(aa9Var2, (byte) 3), false);
                        }
                    }
                    if (pcb.E1(i6, mxaVar.c)) {
                        if (savedStarGift.unsaved) {
                            i = R.drawable.msg_message;
                            i2 = 2131749894;
                        } else {
                            i = R.drawable.menu_hide_gift;
                            i2 = 2131750112;
                        }
                        z = false;
                        L.b(i, on6.M0(i2, str), new yf8((Object) aa9Var2, (Object) savedStarGift, (Object) o75Var2, (byte) 23), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        final byte b4 = 2;
                        L.l(R.drawable.menu_transfer, on6.M0(2131749831, str), new Runnable() { // from class: r99
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b4;
                                TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                switch (b32) {
                                    case 0:
                                        aa9 aa9Var6 = aa9Var2;
                                        z99 z99Var = new z99(aa9Var6, aa9Var6.getContext(), aa9Var6.b, aa9Var6.a.c, j6c.a1(aa9Var6.c), (byte) 0);
                                        z99Var.k2(savedStarGift5, null);
                                        z99Var.A2(false);
                                        break;
                                    case 1:
                                        aa9 aa9Var7 = aa9Var2;
                                        z99 z99Var2 = new z99(aa9Var7, aa9Var7.getContext(), aa9Var7.b, aa9Var7.a.c, j6c.a1(aa9Var7.c), (byte) 1);
                                        z99Var2.k2(savedStarGift5, null);
                                        z99Var2.L1();
                                        break;
                                    default:
                                        aa9 aa9Var8 = aa9Var2;
                                        z99 z99Var3 = new z99(aa9Var8, aa9Var8.getContext(), aa9Var8.b, aa9Var8.a.c, j6c.a1(aa9Var8.c), (byte) 2);
                                        z99Var3.k2(savedStarGift5, null);
                                        z99Var3.Y1();
                                        break;
                                }
                            }
                        }, gl3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == ztc.h(i6).e() ? true : z);
                    }
                    if (qebVar.h() && aa9Var2.d) {
                        z2 = true;
                        L.b(R.drawable.msg_removefolder, on6.M0(2131749963, str), new yf8((Object) aa9Var2, (Object) savedStarGift, (Object) L, (byte) 24), true);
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
                        Point point = cm.q;
                        int min = Math.min(point.x, point.y);
                        L.U = min - cm.M(32.0f);
                        L.V = (int) (min * 0.6f);
                        L.g0 = true;
                        L.o0 = true;
                        L.c0();
                        o75Var2.H.getImageReceiver().v0(true);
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

    @Override // wvc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        zqc zqcVar = (zqc) obj;
        aa9 aa9Var = this.a;
        mxa mxaVar = aa9Var.a;
        int i = aa9Var.b;
        if (aa9Var.e != null) {
            Object obj3 = zqcVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (!aa9Var.h) {
                    pcb pcbVar = new pcb(aa9Var.getContext(), aa9Var.b, mxaVar.c, j6c.a1(aa9Var.c), null);
                    pcbVar.m3 = new q99(aa9Var, (byte) 2);
                    pcbVar.O2 = new kk8((Object) aa9Var, (Object) savedStarGift, (byte) 17);
                    pcbVar.k2(savedStarGift, aa9Var.e);
                    pcbVar.show();
                    return;
                }
                if (aa9Var.d || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                boolean z = savedStarGift.pinned_to_top;
                boolean z2 = !z;
                if (!z && savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = aa9Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                }
                if (aa9Var.e.r(savedStarGift, z2, true)) {
                    d51.b0(mxaVar.a).Q(R.raw.chats_infotip, 36, on6.H(',', "GiftsPinLimit", ep7.s1(i).q4.T1.f())).j();
                }
                if (z) {
                    return;
                }
                aa9Var.f.B0(0);
            }
        }
    }
}
