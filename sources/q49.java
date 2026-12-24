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
import org.telegram.tlgen.TLMethod_payments_saveStarGift;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q49 implements aqc, bqc {
    public final /* synthetic */ x49 a;

    public /* synthetic */ q49(x49 x49Var) {
        this.a = x49Var;
    }

    @Override // bqc
    public final Boolean d(ykc ykcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        x49 x49Var;
        final TL_stars.SavedStarGift savedStarGift;
        u35 u35Var;
        final x49 x49Var2;
        u35 u35Var2;
        String str;
        boolean z2;
        int i;
        int i2;
        String str2;
        int i3;
        int i4;
        String M0;
        int i5;
        u35 u35Var3;
        boolean z3;
        TL_stars.SavedStarGift savedStarGift2;
        x49 x49Var3 = this.a;
        int i6 = x49Var3.b;
        mra mraVar = x49Var3.a;
        boolean z4 = false;
        int i7 = 0;
        if (x49Var3.e != null) {
            if (view instanceof u35) {
                Object obj = ykcVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    u35 u35Var4 = (u35) view;
                    TL_stars.SavedStarGift savedStarGift3 = (TL_stars.SavedStarGift) obj;
                    e eVar = mraVar.a;
                    q8b q8bVar = mraVar.e;
                    g16 L = g16.L(eVar, view);
                    mraVar.K = L;
                    byte b = 2;
                    if (q8bVar.h()) {
                        if (!x49Var3.d) {
                            q8bVar.d().size();
                        }
                        g16 M = L.M();
                        M.b(R.drawable.ic_ab_back, wi6.M0(2131753742, null), new mo1(L, b), false);
                        M.k();
                        nl3 nl3Var = new nl3(x49Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout = new LinearLayout(x49Var3.getContext());
                        nl3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z5 = true;
                        M.r(nl3Var, n6f.o(-1, -2));
                        if (q8bVar.d().size() + 1 < pk7.u1(i6).n4.G.f()) {
                            c8 c8Var = new c8(0, x49Var3.c, x49Var3.getContext(), false, false);
                            c8Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                            int i8 = p0c.y8;
                            c8Var.c(i8, p0c.z8);
                            c8Var.i(0.12f, i8);
                            c8Var.k(wi6.M0(2131750010, null), R.drawable.menu_folder_add, null);
                            c8Var.setOnClickListener(new p25(x49Var3, L, savedStarGift3, (byte) 17));
                            linearLayout.addView(c8Var, n6f.o(-1, -2));
                        }
                        ArrayList d = q8bVar.d();
                        int size = d.size();
                        int i9 = 0;
                        LinearLayout linearLayout2 = linearLayout;
                        while (i9 < size) {
                            int i10 = i9 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i9);
                            ArrayList arrayList = q8bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = arrayList.size();
                            while (true) {
                                if (i7 >= size2) {
                                    u35Var3 = u35Var4;
                                    z3 = false;
                                    break;
                                }
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                u35Var3 = u35Var4;
                                if (a9b.h((TL_stars.SavedStarGift) obj2, savedStarGift3)) {
                                    z3 = z5;
                                    break;
                                }
                                u35Var4 = u35Var3;
                            }
                            c8 c8Var2 = new c8(2, x49Var3.c, x49Var3.getContext(), false, false);
                            c8Var2.setChecked(z3);
                            x49 x49Var4 = x49Var3;
                            c8Var2.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                            int i11 = p0c.y8;
                            c8Var2.c(i11, p0c.z8);
                            c8Var2.i(0.12f, i11);
                            if (tL_starGiftCollection.icon != null) {
                                v49 v49Var = new v49(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = c8Var2.getImageView();
                                savedStarGift2 = savedStarGift3;
                                imageView.addOnAttachStateChangeListener(new id(v49Var, z5 ? (byte) 1 : (byte) 0));
                                c8Var2.k(tL_starGiftCollection.title, 0, v49Var);
                            } else {
                                savedStarGift2 = savedStarGift3;
                                c8Var2.k(tL_starGiftCollection.title, R.drawable.msg_folders, null);
                            }
                            ArrayList arrayList2 = d;
                            LinearLayout linearLayout3 = linearLayout2;
                            TL_stars.SavedStarGift savedStarGift4 = savedStarGift2;
                            c8Var2.setOnClickListener(new tc7(x49Var4, z3, tL_starGiftCollection, savedStarGift4, L, (byte) 1));
                            linearLayout3.addView(c8Var2, n6f.o(-1, -2));
                            linearLayout2 = linearLayout3;
                            savedStarGift3 = savedStarGift4;
                            x49Var3 = x49Var4;
                            d = arrayList2;
                            size = size;
                            i9 = i10;
                            u35Var4 = u35Var3;
                            z5 = true;
                            i7 = 0;
                        }
                        x49Var = x49Var3;
                        savedStarGift = savedStarGift3;
                        u35Var = u35Var4;
                        L.b(R.drawable.msg_addfolder, wi6.M0(2131750309, null), new j20(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        x49Var = x49Var3;
                        savedStarGift = savedStarGift3;
                        u35Var = u35Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (!mraVar.c() || x49Var.d || (savedStarGift.unsaved && savedStarGift.pinned_to_top)) {
                            x49Var2 = x49Var;
                            u35Var2 = u35Var;
                            str = null;
                            if (mraVar.c() && x49Var2.d) {
                                L.b(R.drawable.tabs_reorder, wi6.M0(2131749944, null), new n49(x49Var2, (byte) 1), false);
                            }
                        } else {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = wi6.M0(2131749784, null);
                                i5 = R.drawable.msg_unpin;
                            } else {
                                str = null;
                                M0 = wi6.M0(2131749989, null);
                                i5 = R.drawable.msg_pin;
                            }
                            x49 x49Var5 = x49Var;
                            int i12 = i5;
                            x49Var2 = x49Var5;
                            u35Var2 = u35Var;
                            L.b(i12, M0, new zz8((Object) x49Var2, (Object) savedStarGift, (Object) u35Var2, (Object) view, (byte) 4), false);
                            L.l(R.drawable.tabs_reorder, wi6.M0(2131749944, str), new n49(x49Var2, (byte) 0), savedStarGift.pinned_to_top);
                        }
                        TL_stars.StarGift starGift = savedStarGift.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = pk7.u1(i6).P2 + "/nft/" + savedStarGift.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (o6b.G1(i6, qi3.n(tL_starGiftUnique.owner_id))) {
                            if (o6b.I1(i6, tL_starGiftUnique)) {
                                i3 = R.drawable.menu_takeoff;
                                i4 = 2131749779;
                            } else {
                                i3 = R.drawable.menu_wear;
                                i4 = 2131749742;
                            }
                            final byte b2 = 0;
                            L.b(i3, wi6.M0(i4, str), new Runnable() { // from class: o49
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                    switch (b3) {
                                        case 0:
                                            x49 x49Var6 = x49Var2;
                                            w49 w49Var = new w49(x49Var6, x49Var6.getContext(), x49Var6.b, x49Var6.a.c, x49Var6.c, (byte) 0);
                                            w49Var.n2(savedStarGift5, null);
                                            w49Var.E2(false);
                                            break;
                                        case 1:
                                            x49 x49Var7 = x49Var2;
                                            w49 w49Var2 = new w49(x49Var7, x49Var7.getContext(), x49Var7.b, x49Var7.a.c, x49Var7.c, (byte) 1);
                                            w49Var2.n2(savedStarGift5, null);
                                            w49Var2.N1();
                                            break;
                                        default:
                                            x49 x49Var8 = x49Var2;
                                            w49 w49Var3 = new w49(x49Var8, x49Var8.getContext(), x49Var8.b, x49Var8.a.c, x49Var8.c, (byte) 2);
                                            w49Var3.n2(savedStarGift5, null);
                                            w49Var3.a2();
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.l(R.drawable.msg_link2, wi6.M0(2131751718, str), new d09(x49Var2, str2, (byte) 12), str2 != null);
                        final byte b3 = 1;
                        L.l(R.drawable.msg_share, wi6.M0(2131745043, str), new Runnable() { // from class: o49
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                switch (b32) {
                                    case 0:
                                        x49 x49Var6 = x49Var2;
                                        w49 w49Var = new w49(x49Var6, x49Var6.getContext(), x49Var6.b, x49Var6.a.c, x49Var6.c, (byte) 0);
                                        w49Var.n2(savedStarGift5, null);
                                        w49Var.E2(false);
                                        break;
                                    case 1:
                                        x49 x49Var7 = x49Var2;
                                        w49 w49Var2 = new w49(x49Var7, x49Var7.getContext(), x49Var7.b, x49Var7.a.c, x49Var7.c, (byte) 1);
                                        w49Var2.n2(savedStarGift5, null);
                                        w49Var2.N1();
                                        break;
                                    default:
                                        x49 x49Var8 = x49Var2;
                                        w49 w49Var3 = new w49(x49Var8, x49Var8.getContext(), x49Var8.b, x49Var8.a.c, x49Var8.c, (byte) 2);
                                        w49Var3.n2(savedStarGift5, null);
                                        w49Var3.a2();
                                        break;
                                }
                            }
                        }, str2 != null);
                    } else {
                        x49Var2 = x49Var;
                        u35Var2 = u35Var;
                        str = null;
                        if (mraVar.c() && x49Var2.d) {
                            L.b(R.drawable.tabs_reorder, wi6.M0(2131749944, null), new n49(x49Var2, (byte) 3), false);
                        }
                    }
                    if (o6b.G1(i6, mraVar.c)) {
                        if (savedStarGift.unsaved) {
                            i = R.drawable.msg_message;
                            i2 = 2131749881;
                        } else {
                            i = R.drawable.menu_hide_gift;
                            i2 = 2131750099;
                        }
                        z = false;
                        L.b(i, wi6.M0(i2, str), new w38((Object) x49Var2, (Object) savedStarGift, (Object) u35Var2, (byte) 26), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        final byte b4 = 2;
                        L.l(R.drawable.menu_transfer, wi6.M0(2131749818, str), new Runnable() { // from class: o49
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b4;
                                TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                switch (b32) {
                                    case 0:
                                        x49 x49Var6 = x49Var2;
                                        w49 w49Var = new w49(x49Var6, x49Var6.getContext(), x49Var6.b, x49Var6.a.c, x49Var6.c, (byte) 0);
                                        w49Var.n2(savedStarGift5, null);
                                        w49Var.E2(false);
                                        break;
                                    case 1:
                                        x49 x49Var7 = x49Var2;
                                        w49 w49Var2 = new w49(x49Var7, x49Var7.getContext(), x49Var7.b, x49Var7.a.c, x49Var7.c, (byte) 1);
                                        w49Var2.n2(savedStarGift5, null);
                                        w49Var2.N1();
                                        break;
                                    default:
                                        x49 x49Var8 = x49Var2;
                                        w49 w49Var3 = new w49(x49Var8, x49Var8.getContext(), x49Var8.b, x49Var8.a.c, x49Var8.c, (byte) 2);
                                        w49Var3.n2(savedStarGift5, null);
                                        w49Var3.a2();
                                        break;
                                }
                            }
                        }, qi3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == znc.h(i6).e() ? true : z);
                    }
                    if (q8bVar.h() && x49Var2.d) {
                        z2 = true;
                        L.b(R.drawable.msg_removefolder, wi6.M0(2131749950, str), new w38((Object) x49Var2, (Object) savedStarGift, (Object) L, (byte) 27), true);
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
                        u35Var2.E.getImageReceiver().u0(true);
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

    @Override // aqc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ykc ykcVar = (ykc) obj;
        x49 x49Var = this.a;
        mra mraVar = x49Var.a;
        int i = x49Var.b;
        if (x49Var.e != null) {
            Object obj3 = ykcVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (!x49Var.h) {
                    o6b o6bVar = new o6b(x49Var.getContext(), x49Var.b, mraVar.c, x49Var.c, null);
                    o6bVar.l3 = new n49(x49Var, (byte) 2);
                    o6bVar.L2 = new if8((Object) x49Var, (Object) savedStarGift, (byte) 17);
                    o6bVar.n2(savedStarGift, x49Var.e);
                    o6bVar.show();
                    return;
                }
                if (x49Var.d || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                boolean z = savedStarGift.pinned_to_top;
                boolean z2 = !z;
                if (!z && savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    TLMethod_payments_saveStarGift tLMethod_payments_saveStarGift = new TLMethod_payments_saveStarGift();
                    tLMethod_payments_saveStarGift.stargift = x49Var.e.h(savedStarGift);
                    tLMethod_payments_saveStarGift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_saveStarGift, null, 64);
                }
                if (x49Var.e.r(savedStarGift, z2, true)) {
                    j41.b0(mraVar.a).Q(R.raw.chats_infotip, 36, wi6.H(',', "GiftsPinLimit", pk7.u1(i).n4.Y1.f())).j();
                }
                if (z) {
                    return;
                }
                x49Var.f.B0(0);
            }
        }
    }
}
