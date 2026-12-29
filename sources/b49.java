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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class b49 implements sbf, tbf {
    public final /* synthetic */ i49 a;

    public /* synthetic */ b49(i49 i49Var) {
        this.a = i49Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [org.telegram.messenger.ImageReceiver] */
    /* JADX WARN: Type inference failed for: r0v68, types: [h16] */
    /* JADX WARN: Type inference failed for: r10v0, types: [h16, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.View, android.widget.ScrollView, cm3] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v3, types: [boolean, byte] */
    @Override // tbf
    public final Boolean f(v6f v6fVar, View view, Integer num, Float f, Float f2) {
        ?? r6;
        i49 i49Var;
        voc vocVar;
        q45 q45Var;
        final i49 i49Var2;
        final voc vocVar2;
        q45 q45Var2;
        ?? r9;
        String str;
        byte b;
        int i;
        int i2;
        boolean z;
        String str2;
        int i3;
        int i4;
        String M0;
        int i5;
        q45 q45Var3;
        int i6;
        boolean z2;
        voc vocVar3;
        i49 i49Var3 = this.a;
        int i7 = i49Var3.b;
        eqa eqaVar = i49Var3.a;
        boolean z3 = false;
        int i8 = 0;
        if (i49Var3.e != null) {
            if (view instanceof q45) {
                Object obj = v6fVar.H;
                if (obj instanceof voc) {
                    q45 q45Var4 = (q45) view;
                    voc vocVar4 = (voc) obj;
                    e eVar = eqaVar.a;
                    x6b x6bVar = eqaVar.e;
                    ?? L = h16.L(eVar, view);
                    eqaVar.N = L;
                    byte b2 = 3;
                    if (x6bVar.h()) {
                        if (!i49Var3.d) {
                            x6bVar.d().size();
                        }
                        ?? M = L.M();
                        M.b(R.drawable.ic_ab_back, fj6.M0(2131753710, null), new hp1(L, b2), false);
                        M.k();
                        ?? cm3Var = new cm3(i49Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout = new LinearLayout(i49Var3.getContext());
                        cm3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z4 = true;
                        M.r(cm3Var, euh.o(-1, -2));
                        if (x6bVar.d().size() + 1 < mk7.w1(i7).r4.G.f()) {
                            a8 a8Var = new a8(0, i49Var3.c, i49Var3.getContext(), false, false);
                            a8Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
                            int i9 = yle.y8;
                            a8Var.c(i9, yle.z8);
                            a8Var.i(0.12f, i9);
                            a8Var.k(fj6.M0(2131749976, null), R.drawable.menu_folder_add, null);
                            a8Var.setOnClickListener(new l35(i49Var3, L, vocVar4, (byte) 17));
                            linearLayout.addView(a8Var, euh.o(-1, -2));
                        }
                        ArrayList d = x6bVar.d();
                        int size = d.size();
                        int i10 = 0;
                        LinearLayout linearLayout2 = linearLayout;
                        while (i10 < size) {
                            int i11 = i10 + 1;
                            atc atcVar = (atc) d.get(i10);
                            ArrayList arrayList = x6bVar.e(atcVar.collection_id).l;
                            int size2 = arrayList.size();
                            while (true) {
                                if (i8 >= size2) {
                                    q45Var3 = q45Var4;
                                    i6 = size;
                                    z2 = false;
                                    break;
                                }
                                Object obj2 = arrayList.get(i8);
                                i8++;
                                q45Var3 = q45Var4;
                                if (h7b.h((voc) obj2, vocVar4)) {
                                    i6 = size;
                                    z2 = z4;
                                    break;
                                }
                                q45Var4 = q45Var3;
                            }
                            a8 a8Var2 = new a8(2, i49Var3.c, i49Var3.getContext(), false, false);
                            a8Var2.setChecked(z2);
                            i49 i49Var4 = i49Var3;
                            a8Var2.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
                            int i12 = yle.y8;
                            a8Var2.c(i12, yle.z8);
                            a8Var2.i(0.12f, i12);
                            if (atcVar.icon != null) {
                                g49 g49Var = new g49(3, i7, atcVar.icon);
                                ImageView imageView = a8Var2.getImageView();
                                vocVar3 = vocVar4;
                                imageView.addOnAttachStateChangeListener(new ge(g49Var, z4 ? (byte) 1 : (byte) 0));
                                a8Var2.k(atcVar.title, 0, g49Var);
                            } else {
                                vocVar3 = vocVar4;
                                a8Var2.k(atcVar.title, R.drawable.msg_folders, null);
                            }
                            ArrayList arrayList2 = d;
                            int i13 = i6;
                            LinearLayout linearLayout3 = linearLayout2;
                            voc vocVar5 = vocVar3;
                            a8Var2.setOnClickListener(new pc7(i49Var4, z2, atcVar, vocVar5, L, (byte) 1));
                            linearLayout3.addView(a8Var2, euh.o(-1, -2));
                            i49Var3 = i49Var4;
                            vocVar4 = vocVar5;
                            d = arrayList2;
                            i10 = i11;
                            size = i13;
                            z4 = true;
                            i8 = 0;
                            linearLayout2 = linearLayout3;
                            q45Var4 = q45Var3;
                        }
                        i49Var = i49Var3;
                        vocVar = vocVar4;
                        q45Var = q45Var4;
                        L.b(R.drawable.msg_addfolder, fj6.M0(2131750275, null), new d30(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        i49Var = i49Var3;
                        vocVar = vocVar4;
                        q45Var = q45Var4;
                    }
                    if (vocVar.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (!eqaVar.c() || i49Var.d || (vocVar.unsaved && vocVar.pinned_to_top)) {
                            i49Var2 = i49Var;
                            vocVar2 = vocVar;
                            q45Var2 = q45Var;
                            z = true;
                            z = true;
                            z = true;
                            str = null;
                            if (eqaVar.c() && i49Var2.d) {
                                L.b(R.drawable.tabs_reorder, fj6.M0(2131749910, null), new y39(i49Var2, z ? (byte) 1 : (byte) 0), false);
                            }
                        } else {
                            if (vocVar.pinned_to_top) {
                                str = null;
                                M0 = fj6.M0(2131749750, null);
                                i5 = R.drawable.msg_unpin;
                            } else {
                                str = null;
                                M0 = fj6.M0(2131749955, null);
                                i5 = R.drawable.msg_pin;
                            }
                            i49 i49Var5 = i49Var;
                            int i14 = i5;
                            i49Var2 = i49Var5;
                            vocVar2 = vocVar;
                            q45Var2 = q45Var;
                            z = true;
                            L.b(i14, M0, new pz8((Object) i49Var2, (Object) vocVar2, (Object) q45Var2, (Object) view, (byte) 6), false);
                            L.l(R.drawable.tabs_reorder, fj6.M0(2131749910, str), new y39(i49Var2, (byte) 0), vocVar2.pinned_to_top);
                        }
                        TL_stars.StarGift starGift = vocVar2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = mk7.w1(i7).S2 + "/nft/" + vocVar2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (v4b.G1(i7, gj3.n(tL_starGiftUnique.owner_id))) {
                            if (v4b.I1(i7, tL_starGiftUnique)) {
                                i3 = R.drawable.menu_takeoff;
                                i4 = 2131749745;
                            } else {
                                i3 = R.drawable.menu_wear;
                                i4 = 2131749708;
                            }
                            final byte b3 = 0;
                            L.b(i3, fj6.M0(i4, str), new Runnable() { // from class: z39
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b4 = b3;
                                    voc vocVar6 = vocVar2;
                                    switch (b4) {
                                        case 0:
                                            i49 i49Var6 = i49Var2;
                                            h49 h49Var = new h49(i49Var6, i49Var6.getContext(), i49Var6.b, i49Var6.a.c, i49Var6.c, (byte) 0);
                                            h49Var.m2(vocVar6, null);
                                            h49Var.E2(false);
                                            break;
                                        case 1:
                                            i49 i49Var7 = i49Var2;
                                            h49 h49Var2 = new h49(i49Var7, i49Var7.getContext(), i49Var7.b, i49Var7.a.c, i49Var7.c, (byte) 1);
                                            h49Var2.m2(vocVar6, null);
                                            h49Var2.N1();
                                            break;
                                        default:
                                            i49 i49Var8 = i49Var2;
                                            h49 h49Var3 = new h49(i49Var8, i49Var8.getContext(), i49Var8.b, i49Var8.a.c, i49Var8.c, (byte) 2);
                                            h49Var3.m2(vocVar6, null);
                                            h49Var3.a2();
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.l(R.drawable.msg_link2, fj6.M0(2131751685, str), new zw8(i49Var2, str2, (byte) 26), str2 != null ? z ? 1 : 0 : false);
                        boolean z5 = str2 != null ? z ? 1 : 0 : false;
                        String M02 = fj6.M0(2131744982, str);
                        final byte b4 = z ? (byte) 1 : (byte) 0;
                        L.l(R.drawable.msg_share, M02, new Runnable() { // from class: z39
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                voc vocVar6 = vocVar2;
                                switch (b42) {
                                    case 0:
                                        i49 i49Var6 = i49Var2;
                                        h49 h49Var = new h49(i49Var6, i49Var6.getContext(), i49Var6.b, i49Var6.a.c, i49Var6.c, (byte) 0);
                                        h49Var.m2(vocVar6, null);
                                        h49Var.E2(false);
                                        break;
                                    case 1:
                                        i49 i49Var7 = i49Var2;
                                        h49 h49Var2 = new h49(i49Var7, i49Var7.getContext(), i49Var7.b, i49Var7.a.c, i49Var7.c, (byte) 1);
                                        h49Var2.m2(vocVar6, null);
                                        h49Var2.N1();
                                        break;
                                    default:
                                        i49 i49Var8 = i49Var2;
                                        h49 h49Var3 = new h49(i49Var8, i49Var8.getContext(), i49Var8.b, i49Var8.a.c, i49Var8.c, (byte) 2);
                                        h49Var3.m2(vocVar6, null);
                                        h49Var3.a2();
                                        break;
                                }
                            }
                        }, z5);
                        r9 = z;
                    } else {
                        i49Var2 = i49Var;
                        vocVar2 = vocVar;
                        q45Var2 = q45Var;
                        r9 = 1;
                        r9 = 1;
                        r9 = 1;
                        str = null;
                        if (eqaVar.c() && i49Var2.d) {
                            L.b(R.drawable.tabs_reorder, fj6.M0(2131749910, null), new y39(i49Var2, (byte) 3), false);
                        }
                    }
                    if (v4b.G1(i7, eqaVar.c)) {
                        if (vocVar2.unsaved) {
                            i = R.drawable.msg_message;
                            i2 = 2131749847;
                        } else {
                            i = R.drawable.menu_hide_gift;
                            i2 = 2131750065;
                        }
                        b = 0;
                        L.b(i, fj6.M0(i2, str), new e49(i49Var2, vocVar2, q45Var2, b), false);
                    } else {
                        b = 0;
                    }
                    TL_stars.StarGift starGift2 = vocVar2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        final byte b5 = 2;
                        L.l(R.drawable.menu_transfer, fj6.M0(2131749784, str), new Runnable() { // from class: z39
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b5;
                                voc vocVar6 = vocVar2;
                                switch (b42) {
                                    case 0:
                                        i49 i49Var6 = i49Var2;
                                        h49 h49Var = new h49(i49Var6, i49Var6.getContext(), i49Var6.b, i49Var6.a.c, i49Var6.c, (byte) 0);
                                        h49Var.m2(vocVar6, null);
                                        h49Var.E2(false);
                                        break;
                                    case 1:
                                        i49 i49Var7 = i49Var2;
                                        h49 h49Var2 = new h49(i49Var7, i49Var7.getContext(), i49Var7.b, i49Var7.a.c, i49Var7.c, (byte) 1);
                                        h49Var2.m2(vocVar6, null);
                                        h49Var2.N1();
                                        break;
                                    default:
                                        i49 i49Var8 = i49Var2;
                                        h49 h49Var3 = new h49(i49Var8, i49Var8.getContext(), i49Var8.b, i49Var8.a.c, i49Var8.c, (byte) 2);
                                        h49Var3.m2(vocVar6, null);
                                        h49Var3.a2();
                                        break;
                                }
                            }
                        }, gj3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == t9f.h(i7).e() ? r9 : b == true ? 1 : 0);
                    }
                    if (x6bVar.h() && i49Var2.d) {
                        L.b(R.drawable.msg_removefolder, fj6.M0(2131749916, str), new e49(i49Var2, vocVar2, L, r9), r9);
                        L.H();
                        L.u();
                    }
                    r6 = b;
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = r9;
                        L.v = r9;
                        L.S = r9;
                        Point point = nm.q;
                        int min = Math.min(point.x, point.y);
                        L.U = min - nm.M(32.0f);
                        L.V = (int) (min * 0.6f);
                        L.g0 = r9;
                        L.o0 = r9;
                        L.c0();
                        q45Var2.H.getImageReceiver().u0(r9);
                        z3 = r9;
                    }
                    z3 = r6;
                }
            }
            r6 = 0;
            z3 = r6;
        }
        return Boolean.valueOf(z3);
    }

    @Override // sbf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        v6f v6fVar = (v6f) obj;
        i49 i49Var = this.a;
        eqa eqaVar = i49Var.a;
        int i = i49Var.b;
        if (i49Var.e != null) {
            Object obj3 = v6fVar.H;
            if (obj3 instanceof voc) {
                voc vocVar = (voc) obj3;
                if (!i49Var.h) {
                    v4b v4bVar = new v4b(i49Var.getContext(), i49Var.b, eqaVar.c, i49Var.c, null);
                    v4bVar.o3 = new y39(i49Var, (byte) 2);
                    v4bVar.O2 = new ve8((Object) i49Var, (Object) vocVar, (byte) 20);
                    v4bVar.m2(vocVar, i49Var.e);
                    v4bVar.show();
                    return;
                }
                if (i49Var.d || !(vocVar.gift instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                boolean z = vocVar.pinned_to_top;
                boolean z2 = !z;
                if (!z && vocVar.unsaved) {
                    vocVar.unsaved = false;
                    s9e s9eVar = new s9e();
                    s9eVar.stargift = i49Var.e.h(vocVar);
                    s9eVar.unsave = vocVar.unsaved;
                    ConnectionsManager.getInstance(i).sendRequest(s9eVar, null, 64);
                }
                if (i49Var.e.r(vocVar, z2, true)) {
                    v41.b0(eqaVar.a).Q(R.raw.chats_infotip, 36, fj6.H(',', "GiftsPinLimit", mk7.w1(i).r4.b2.f())).j();
                }
                if (z) {
                    return;
                }
                i49Var.f.B0(0);
            }
        }
    }
}
