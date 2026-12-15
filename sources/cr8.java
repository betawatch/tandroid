// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cr8 implements jmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cr8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b(Object obj, Object obj2) {
        boolean z;
        int i;
        tp9 tp9Var;
        gr9 gr9Var = (gr9) this.b;
        ((Integer) obj).getClass();
        ArrayList arrayList = (ArrayList) obj2;
        ArrayList arrayList2 = gr9Var.u3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj3 = arrayList.get(i2);
            i2++;
            Object obj4 = ((zhc) obj3).H;
            if (obj4 instanceof wl0) {
                arrayList3.add((wl0) obj4);
            }
        }
        if (arrayList3.size() >= 2) {
            ArrayList arrayList4 = new ArrayList();
            int size2 = arrayList3.size();
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i4 = -1;
            int i5 = 0;
            int i6 = 0;
            while (i6 < size2) {
                Object obj5 = arrayList3.get(i6);
                i6++;
                wl0 wl0Var = (wl0) obj5;
                int indexOf = arrayList2.indexOf(wl0Var);
                if (indexOf < 0) {
                    return;
                }
                int i7 = indexOf + 1;
                if (gr9.A3(wl0Var) && !((TL_iv.pageBlockDetails) wl0Var.b).open) {
                    int T3 = gr9Var.T3(indexOf);
                    i7 = T3 >= arrayList2.size() ? arrayList2.size() : T3 + 1;
                }
                arrayList4.add(new ArrayList(arrayList2.subList(indexOf, i7)));
                i3 = Math.min(i3, indexOf);
                i4 = Math.max(i4, i7);
                i5 += i7 - indexOf;
            }
            if (i5 == i4 - i3) {
                ArrayList arrayList5 = new ArrayList(i5);
                int size3 = arrayList4.size();
                int i8 = 0;
                while (i8 < size3) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    arrayList5.addAll((ArrayList) obj6);
                }
                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                    if (arrayList2.get(i3 + i9) != arrayList5.get(i9)) {
                        tp9 tp9Var2 = gr9Var.S3;
                        if (tp9Var2 != null) {
                            tp9Var2.d();
                        }
                        for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                            arrayList2.set(i3 + i10, (wl0) arrayList5.get(i10));
                        }
                        wl0 wl0Var2 = gr9Var.b4;
                        ArrayList arrayList6 = gr9.B4;
                        if (wl0Var2 != null) {
                            ArrayList arrayList7 = wl0Var2.k;
                            int indexOf2 = arrayList2.indexOf(wl0Var2);
                            if (indexOf2 >= 0) {
                                ArrayList arrayList8 = indexOf2 > 0 ? ((wl0) arrayList2.get(indexOf2 - 1)).k : arrayList6;
                                int i11 = indexOf2 + 1;
                                if (i11 < arrayList2.size()) {
                                    arrayList6 = ((wl0) arrayList2.get(i11)).k;
                                }
                                if (arrayList8.size() < arrayList6.size()) {
                                    arrayList8 = arrayList6;
                                }
                                if (!arrayList7.equals(arrayList8)) {
                                    arrayList7.clear();
                                    arrayList7.addAll(arrayList8);
                                    z = true;
                                    boolean A2 = gr9Var.A2();
                                    i = 0;
                                    while (i < arrayList2.size()) {
                                        wl0 wl0Var3 = (wl0) arrayList2.get(i);
                                        if (!wl0Var3.i && !gr9.A3(wl0Var3)) {
                                            wl0 wl0Var4 = i > 0 ? (wl0) arrayList2.get(i - 1) : null;
                                            int max = wl0Var4 != null ? Math.max(0, wl0Var4.c) : 0;
                                            if (gr9.H3(wl0Var3.b)) {
                                                wl0Var3.c = max;
                                                if (max > 0) {
                                                    wl0Var3.d = wl0Var4.d > 0 ? 1 : 0;
                                                    wl0Var3.e = false;
                                                    wl0Var3.f = false;
                                                }
                                            } else {
                                                int i12 = wl0Var3.c;
                                                max++;
                                                if (i12 > max) {
                                                    wl0Var3.c = max;
                                                } else {
                                                    max = i12;
                                                }
                                            }
                                            if (max <= 0) {
                                                wl0Var3.c = 0;
                                                wl0Var3.d = 0;
                                                wl0Var3.e = false;
                                                wl0Var3.f = false;
                                            }
                                        }
                                        i++;
                                    }
                                    gr9Var.A4();
                                    gr9Var.c2();
                                    if (!z || A2) {
                                        gr9Var.h3.O(true);
                                        gr9Var.G4();
                                    } else {
                                        gr9Var.G4();
                                    }
                                    tp9Var = gr9Var.S3;
                                    if (tp9Var == null) {
                                        tp9Var.h();
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        z = false;
                        boolean A22 = gr9Var.A2();
                        i = 0;
                        while (i < arrayList2.size()) {
                        }
                        gr9Var.A4();
                        gr9Var.c2();
                        if (z) {
                        }
                        gr9Var.h3.O(true);
                        gr9Var.G4();
                        tp9Var = gr9Var.S3;
                        if (tp9Var == null) {
                        }
                    }
                }
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        xaa xaaVar = (xaa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        waa waaVar = xaaVar.X1;
        waa waaVar2 = xaaVar.W1;
        TLRPC.User user = xaaVar.P1;
        waa waaVar3 = xaaVar.V1;
        if (waaVar3 != null) {
            ArrayList arrayList2 = waaVar3.d;
            if (waaVar2 != null) {
                ArrayList arrayList3 = waaVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(wkc.h(xaaVar.a).e()));
                arrayList.add(zhc.G(3, bm.M(64.0f)));
                int i = 29;
                if (waaVar != null && !TextUtils.isEmpty(waaVar.c.q)) {
                    ArrayList arrayList4 = waaVar.d;
                    int size = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList4.get(i2);
                        i2++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(ri3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(ri3.d(tLObject)));
                            zhc x = zhc.x(tLObject);
                            x.N(ri3.d(tLObject) == ri3.d(xaaVar.R1));
                            arrayList.add(x);
                        }
                    }
                    if (waaVar.f) {
                        arrayList.add(zhc.p(29));
                        arrayList.add(zhc.p(29));
                        arrayList.add(zhc.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(zhc.k(xaaVar.U1));
                        return;
                    }
                    return;
                }
                if (user != null) {
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        if (ri3.d((TLObject) obj4) == ri3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(ri3.d(user)))) {
                                arrayList.add(zhc.s(fi6.M0(bf2.V(xaaVar.O1) ? 2131752485 : 2131749220, null)));
                                hashSet.add(Long.valueOf(ri3.d(user)));
                                zhc x2 = zhc.x(user);
                                x2.N(ri3.d(user) == ri3.d(xaaVar.R1));
                                arrayList.add(x2);
                                z = false;
                            }
                        }
                    }
                }
                z = true;
                int size3 = arrayList2.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj5 = arrayList2.get(i4);
                    i4++;
                    TLObject tLObject2 = (TLObject) obj5;
                    int i5 = i;
                    if (!hashSet.contains(Long.valueOf(ri3.d(tLObject2)))) {
                        if (z) {
                            arrayList.add(zhc.s(fi6.M0(bf2.V(xaaVar.O1) ? 2131752485 : 2131749220, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(ri3.d(tLObject2)));
                        zhc x3 = zhc.x(tLObject2);
                        x3.N(ri3.d(tLObject2) == ri3.d(xaaVar.R1));
                        arrayList.add(x3);
                    }
                    i = i5;
                }
                int i6 = i;
                if (waaVar3.f) {
                    arrayList.add(zhc.p(i6));
                    arrayList.add(zhc.p(i6));
                    arrayList.add(zhc.p(i6));
                }
                if (user == null || hashSet.contains(Long.valueOf(ri3.d(user)))) {
                    z2 = true;
                } else {
                    arrayList.add(zhc.s(fi6.M0(bf2.V(xaaVar.O1) ? 2131752248 : 2131749149, null)));
                    hashSet.add(Long.valueOf(ri3.d(user)));
                    zhc x4 = zhc.x(user);
                    x4.N(ri3.d(user) == ri3.d(xaaVar.R1));
                    arrayList.add(x4);
                    z2 = false;
                }
                int size4 = arrayList3.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj6 = arrayList3.get(i7);
                    i7++;
                    TLObject tLObject3 = (TLObject) obj6;
                    if (!hashSet.contains(Long.valueOf(ri3.d(tLObject3)))) {
                        if (z2) {
                            arrayList.add(zhc.s(fi6.M0(bf2.V(xaaVar.O1) ? 2131752248 : 2131749149, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(ri3.d(tLObject3)));
                        zhc x5 = zhc.x(tLObject3);
                        x5.N(ri3.d(tLObject3) == ri3.d(xaaVar.R1));
                        arrayList.add(x5);
                    }
                }
                if (arrayList3.isEmpty() || !waaVar2.f) {
                    return;
                }
                arrayList.add(zhc.p(i6));
                arrayList.add(zhc.p(i6));
                arrayList.add(zhc.p(i6));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        cba cbaVar = (cba) this.b;
        ArrayList arrayList = (ArrayList) obj;
        r6b r6bVar = cbaVar.P1;
        if (r6bVar == null) {
            return;
        }
        ArrayList arrayList2 = r6bVar.l;
        arrayList.add(zhc.F(bm.M(16.0f)));
        if (r6bVar.i && arrayList2.isEmpty()) {
            zhc q = zhc.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            zhc q2 = zhc.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            zhc q3 = zhc.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            zhc q4 = zhc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            zhc q5 = zhc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            zhc q6 = zhc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            zhc q7 = zhc.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            zhc q8 = zhc.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            zhc q9 = zhc.q(9, 34);
            q9.v = 1;
            arrayList.add(q9);
        } else {
            int size = arrayList2.size();
            int i = 0;
            int i2 = 3;
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (!savedStarGift.collection_id.contains(Integer.valueOf(cbaVar.O1))) {
                    int i4 = g35.b;
                    zhc M = zhc.M(g35.class);
                    M.v = 1;
                    M.A = 0;
                    M.H = savedStarGift;
                    M.r = true;
                    M.f = true;
                    M.s = false;
                    HashSet hashSet = cbaVar.Q1;
                    int i5 = savedStarGift.msg_id;
                    M.N(hashSet.contains(Long.valueOf(i5 == 0 ? savedStarGift.saved_id : i5)));
                    M.v = 1;
                    arrayList.add(M);
                    i2--;
                    if (i2 == 0) {
                        i2 = 3;
                    }
                }
            }
            if (r6bVar.i || !r6bVar.j) {
                while (true) {
                    if (i >= (i2 <= 0 ? 3 : i2)) {
                        break;
                    }
                    i++;
                    zhc q10 = zhc.q(i, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(zhc.F(bm.M(68.0f)));
    }

    private final void e(Object obj, Object obj2) {
        g0b g0bVar = (g0b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LinearLayout linearLayout = g0bVar.P1;
        if (linearLayout != null) {
            arrayList.add(zhc.k(linearLayout));
        }
        LinearLayout linearLayout2 = g0bVar.Q1;
        if (linearLayout2 != null) {
            arrayList.add(zhc.k(linearLayout2));
        }
    }

    private final void f(Object obj, Object obj2) {
        u0b u0bVar = (u0b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = u0bVar.U1;
        boolean z = u0bVar.l2;
        pf0 pf0Var = u0bVar.X1;
        ArrayList arrayList3 = u0bVar.S1;
        ArrayList arrayList4 = u0bVar.R1;
        pf0 pf0Var2 = u0bVar.W1;
        pf0 pf0Var3 = u0bVar.V1;
        ArrayList arrayList5 = u0bVar.T1;
        if (arrayList5 == null || arrayList4 == null || arrayList3 == null) {
            return;
        }
        arrayList.add(zhc.F(bm.M(315.0f)));
        int i = 0;
        pf0Var3.a = 0;
        pf0Var3.b();
        pf0Var2.a = 0;
        pf0Var2.b();
        pf0Var.a = 0;
        pf0Var.b();
        int i2 = u0bVar.a2.s;
        if (i2 == 0) {
            arrayList.add(zhc.g(bm.V2(fi6.H(',', z ? "GiftPreviewCountModelsCrafting" : "GiftPreviewCountModels", arrayList5.size()))));
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList5.get(i3);
                i3++;
                arrayList.add(r0b.i(i2, new q0b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(zhc.g(bm.V2(fi6.H(',', z ? "GiftPreviewCountModelsCrafting2" : "GiftPreviewCountModels", arrayList5.size()))));
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                arrayList.add(r0b.i(i2, new q0b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
            }
            return;
        }
        if (i2 == 1) {
            arrayList.add(zhc.g(bm.V2(fi6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj5 = arrayList4.get(i);
                i++;
                arrayList.add(r0b.i(i2, new q0b((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) pf0Var.b())));
            }
            return;
        }
        if (i2 == 2) {
            arrayList.add(zhc.g(bm.V2(fi6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj6 = arrayList3.get(i);
                i++;
                arrayList.add(r0b.i(i2, new q0b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) pf0Var.b())));
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        q8b q8bVar = (q8b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(zhc.k(q8bVar.O1));
        arrayList.add(zhc.v(fi6.M0(2131743770, null)));
        ArrayList r = a7b.v(q8bVar.a, false).r();
        if (r == null || r.isEmpty()) {
            arrayList.add(zhc.p(31));
            arrayList.add(zhc.p(31));
            arrayList.add(zhc.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < r.size(); i3++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i3);
                if (q8bVar.T1 || !tL_starsGiftOption.extended) {
                    int i4 = i2 + 1;
                    int i5 = r8b.b;
                    zhc M = zhc.M(r8b.class);
                    M.d = i3;
                    M.A = i2;
                    long j = tL_starsGiftOption.stars;
                    M.C = j;
                    M.m = fi6.H(' ', "StarsCount", (int) j);
                    M.n = tL_starsGiftOption.loadingStorePrice ? null : mj0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    M.H = tL_starsGiftOption;
                    arrayList.add(M);
                    i2 = i4;
                } else {
                    i++;
                }
            }
            boolean z = q8bVar.T1;
            if (!z && i > 0) {
                String M0 = fi6.M0(z ? 2131747487 : 2131747478, null);
                boolean z2 = !q8bVar.T1;
                int i6 = n8b.b;
                zhc M2 = zhc.M(n8b.class);
                M2.d = -1;
                M2.m = M0;
                M2.f = z2;
                M2.r = true;
                arrayList.add(M2);
            }
        }
        arrayList.add(zhc.k(q8bVar.P1));
    }

    private final void h(Object obj, Object obj2) {
        v8b v8bVar = (v8b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        long j = v8bVar.O1;
        ms0 ms0Var = v8bVar.P1;
        arrayList.add(zhc.m(ms0Var));
        boolean z = v8bVar.U1;
        if (z) {
            arrayList.add(zhc.v(fi6.M0(2131743770, null)));
        }
        ArrayList w = a7b.v(v8bVar.a, false).w();
        if (z) {
            if (w == null || w.isEmpty()) {
                arrayList.add(zhc.p(31));
                arrayList.add(zhc.p(31));
                arrayList.add(zhc.p(31));
            } else {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !v8bVar.W1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(r8b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(zhc.k(ms0Var));
                    arrayList.add(zhc.v(fi6.M0(2131743770, null)));
                    int i5 = 0;
                    for (int i6 = 0; i6 < w.size(); i6++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i6);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(r8b.i(i6, i3, tL_starsTopupOption2));
                            i5++;
                            i3++;
                        }
                    }
                    if (i5 == 0) {
                        int i7 = 0;
                        while (i7 < w.size()) {
                            arrayList.add(r8b.i(i7, i3, (TL_stars.TL_starsTopupOption) w.get(i7)));
                            i7++;
                            i3++;
                        }
                        boolean z3 = v8bVar.W1;
                        if (!z3 && i2 > 0) {
                            String M0 = fi6.M0(z3 ? 2131747487 : 2131747478, null);
                            boolean z4 = !v8bVar.W1;
                            int i8 = n8b.b;
                            zhc M = zhc.M(n8b.class);
                            M.d = -1;
                            M.m = M0;
                            M.f = z4;
                            M.r = true;
                            arrayList.add(M);
                        }
                    } else {
                        v8bVar.W1 = true;
                    }
                } else if (i > 0) {
                    boolean z5 = v8bVar.W1;
                    if (!z5 && i2 > 0) {
                        String M02 = fi6.M0(z5 ? 2131747487 : 2131747478, null);
                        boolean z6 = !v8bVar.W1;
                        int i9 = n8b.b;
                        zhc M2 = zhc.M(n8b.class);
                        M2.d = -1;
                        M2.m = M02;
                        M2.f = z6;
                        M2.r = true;
                        arrayList.add(M2);
                    }
                } else {
                    int i10 = 0;
                    while (i10 < w.size()) {
                        arrayList.add(r8b.i(i10, i3, (TL_stars.TL_starsTopupOption) w.get(i10)));
                        i10++;
                        i3++;
                    }
                }
            }
        }
        arrayList.add(zhc.k(v8bVar.Q1));
    }

    @Override // jmc
    public final void a(Object obj, Object obj2) {
        int i;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        int i2 = 0;
        char c = 1;
        char c2 = 1;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                bbb bbbVar = ((dr8) obj3).P1;
                if (bbbVar != null) {
                    arrayList.add(zhc.F(bm.M(12.0f)));
                    arrayList.add(zhc.h(0, 0, bbbVar));
                    break;
                }
                break;
            case 1:
                ((y0) obj3).a((TL_stats.TL_statsPollStats) obj);
                break;
            case 2:
                zr8 zr8Var = (zr8) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                String M0 = fi6.M0(2131754261, null);
                zhc zhcVar = new zhc(2);
                zhcVar.m = M0;
                zhcVar.k = R.raw.bubble;
                arrayList2.add(zhcVar);
                zhc i3 = zhc.i(1, fi6.M0(2131754262, null));
                i3.N(zr8Var.n);
                arrayList2.add(i3);
                arrayList2.add(zhc.D(2, null));
                if (zr8Var.n) {
                    arrayList2.add(zhc.v(fi6.M0(2131746519, null)));
                    int[] a = owa.a(new int[]{0, 10, 50, 100, ov7.d3, ov7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) zr8Var.getMessagesController().n4.Q1.f());
                    fd8 fd8Var = new fd8((byte) 9);
                    nwa nwaVar = new nwa();
                    nwaVar.c = a;
                    nwaVar.d = (byte) 20;
                    nwaVar.e = fd8Var;
                    zr8Var.b.d((int) Utilities.k(zr8Var.r, 10000L, 0L), nwaVar, new lc7(zr8Var, (byte) 17));
                    arrayList2.add(zhc.j(3, zr8Var.b));
                    arrayList2.add(zhc.D(4, zr8Var.r > 0 ? zr8Var.b0() : null));
                    TLRPC.Chat M02 = zr8Var.getMessagesController().M0(Long.valueOf(zr8Var.a));
                    if (M02 != null && !TextUtils.isEmpty(bf2.K(M02, false))) {
                        zr8Var.c.setLink(zr8Var.getMessagesController().P2 + "/" + bf2.K(M02, false) + "?direct");
                        arrayList2.add(zhc.v(fi6.M0(2131752353, null)));
                        arrayList2.add(zhc.j(5, zr8Var.c));
                        break;
                    }
                }
                break;
            case 3:
                ds8 ds8Var = (ds8) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                ArrayList arrayList4 = ds8Var.e;
                ArrayList arrayList5 = ds8Var.n;
                if (ds8Var.d == null) {
                    arrayList3.add(zhc.q(-1, 7));
                    arrayList3.add(zhc.q(-2, 7));
                    arrayList3.add(zhc.q(-3, 7));
                    ds8Var.R = false;
                    break;
                } else {
                    boolean isEmpty = TextUtils.isEmpty(ds8Var.x);
                    if (isEmpty) {
                        if (!arrayList4.isEmpty()) {
                            arrayList3.add(zhc.s(fi6.M0(2131745362, null)));
                        }
                        int size = arrayList4.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj4 = arrayList4.get(i4);
                            i4++;
                            zhc zhcVar2 = new zhc(33);
                            zhcVar2.H = (xa7) obj4;
                            arrayList3.add(zhcVar2);
                        }
                    } else {
                        if (!arrayList5.isEmpty()) {
                            arrayList3.add(zhc.s(fi6.M0(2131745363, null)));
                        }
                        int size2 = arrayList5.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj5 = arrayList5.get(i5);
                            i5++;
                            zhc zhcVar3 = new zhc(33);
                            zhcVar3.H = (xa7) obj5;
                            arrayList3.add(zhcVar3);
                        }
                    }
                    if (ds8Var.w || ((ds8Var.N && !ds8Var.O) || (!isEmpty && !arrayList5.isEmpty() && !ds8Var.s))) {
                        arrayList3.add(zhc.q(ds8Var.M * 3, 7));
                        arrayList3.add(zhc.q((ds8Var.M * 3) + 1, 7));
                        arrayList3.add(zhc.q((ds8Var.M * 3) + 2, 7));
                    }
                    ds8Var.R = arrayList3.isEmpty();
                    break;
                }
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj3;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                if (passkeys != null) {
                    privacySettingsActivity.e = passkeys.passkeys;
                    privacySettingsActivity.G0(true);
                    break;
                }
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                RectF rectF = ProfileActivity.s7;
                f55 f55Var = profileActivity.j7;
                f55Var.c((Bitmap) obj2);
                em0.d(f55Var, profileActivity.fragmentView);
                profileActivity.k7.d();
                break;
            case 6:
                c39 c39Var = (c39) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                rxb rxbVar = c39Var.c;
                ipa ipaVar = c39Var.a;
                r6b r6bVar = c39Var.e;
                if (r6bVar != null) {
                    if ((!r6bVar.e || r6bVar.g != 783) && r6bVar.l.size() <= 0) {
                        r6b r6bVar2 = c39Var.e;
                        if (r6bVar2.j && !r6bVar2.i) {
                        }
                    }
                    r6b r6bVar3 = c39Var.e;
                    int max = Math.max(1, (r6bVar3 == null || (i = r6bVar3.n) == 0) ? 3 : Math.min(3, i));
                    r6b r6bVar4 = c39Var.e;
                    if (r6bVar4 != null) {
                        ArrayList arrayList7 = r6bVar4.l;
                        int size3 = arrayList7.size();
                        int i6 = 3;
                        int i7 = 0;
                        while (i7 < size3) {
                            Object obj6 = arrayList7.get(i7);
                            i7++;
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj6;
                            boolean z = c39Var.d;
                            int i8 = g35.b;
                            zhc M = zhc.M(g35.class);
                            M.v = 1;
                            M.A = 0;
                            M.H = savedStarGift;
                            M.r = true;
                            M.f = false;
                            M.s = z;
                            M.h = c39Var.h && (c39Var.e != ipaVar.d || savedStarGift.pinned_to_top);
                            arrayList6.add(M);
                            i6--;
                            if (i6 == 0) {
                                i6 = 3;
                            }
                        }
                        r6b r6bVar5 = c39Var.e;
                        if (r6bVar5.i || !r6bVar5.j) {
                            int i9 = 0;
                            while (true) {
                                if (i9 < (i6 <= 0 ? 3 : i6)) {
                                    i9++;
                                    zhc q = zhc.q(i9, 34);
                                    q.v = 1;
                                    arrayList6.add(q);
                                }
                            }
                        }
                    }
                    if (ipaVar.d == c39Var.e) {
                        arrayList6.add(zhc.F(bm.M(20.0f)));
                        if (ipaVar.c == wkc.h(c39Var.b).e()) {
                            int i10 = vxb.t6;
                            int u0 = vxb.u0(i10, rxbVar);
                            String M03 = fi6.M0(2131746313, null);
                            int M2 = bm.M(24.0f);
                            int i11 = d39.b;
                            zhc M3 = zhc.M(d39.class);
                            M3.m = M03;
                            M3.A = 17;
                            M3.C = u0;
                            M3.B = 14.0f;
                            M3.i = M2;
                            M3.k = 0;
                            M3.r = false;
                            M3.H = rxbVar;
                            M3.I = Integer.valueOf(i10);
                            arrayList6.add(M3);
                        }
                        arrayList6.add(zhc.F(bm.M(82.0f)));
                    } else if (!arrayList6.isEmpty()) {
                        arrayList6.add(zhc.F(bm.M(82.0f)));
                    }
                    if (!arrayList6.isEmpty()) {
                        arrayList6.add(0, zhc.F(bm.M(c39Var.J ? 42.0f : 12.0f)));
                    }
                    if (c39Var.f.getSpanCount() != max) {
                        bm.f3(new o29(c39Var, max, c == true ? 1 : 0));
                    }
                    ipaVar.s();
                    ipaVar.post(new i29(ipaVar, (byte) 3));
                    break;
                }
                break;
            case 7:
                u49 u49Var = (u49) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                if (!u49Var.T && !u49Var.S) {
                    u49Var.H = bitmap;
                    u49Var.n.invalidate();
                    u49Var.d();
                    u49Var.F.c(bitmap2);
                    u49Var.h.post(new q49(u49Var, c2 == true ? 1 : 0));
                    break;
                } else {
                    bitmap.recycle();
                    bitmap2.recycle();
                    break;
                }
                break;
            case 8:
                q79 q79Var = (q79) obj3;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                ArrayList arrayList8 = q79Var.e;
                q79Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    q79Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        q79Var.b.serializeToStream(serializedData);
                        ij7.s1(q79Var.a).a4.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                }
                q79Var.d = shareThemeBackdrops != null;
                ArrayList arrayList9 = new ArrayList(arrayList8);
                arrayList8.clear();
                int size4 = arrayList9.size();
                int i12 = 0;
                while (i12 < size4) {
                    Object obj7 = arrayList9.get(i12);
                    i12++;
                    ((Runnable) obj7).run();
                }
                break;
            case 9:
                kk9 kk9Var = (kk9) obj3;
                ArrayList arrayList10 = (ArrayList) obj;
                pjc pjcVar = kk9Var.f;
                lk9 lk9Var = kk9Var.w;
                ArrayList arrayList11 = lk9Var.n1;
                sp0 sp0Var = kk9Var.h;
                if (sp0Var.getMeasuredHeight() <= 0) {
                    sp0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(120.0f), TLObject.FLAG_31));
                }
                zhc F = zhc.F(sp0Var.getMeasuredHeight());
                F.d = -1;
                F.t = true;
                arrayList10.add(F);
                int measuredHeight = (int) ((sp0Var.getMeasuredHeight() / bm.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = kk9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || kk9Var.c != null || kk9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || kk9Var.c != null) {
                        Context context = kk9Var.getContext();
                        int i13 = vxb.F6;
                        int i14 = lk9.r1;
                        tl5 tl5Var = new tl5(context, i13, 21, 0, 0, false, false, lk9Var.H0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = kk9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            tl5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = kk9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                tl5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        xyb.h(vxb.b5, lk9Var.H0, tl5Var);
                        zhc k = zhc.k(tl5Var);
                        k.d = -2;
                        arrayList10.add(k);
                        measuredHeight += 40;
                    }
                    if (kk9Var.b != null) {
                        for (int i15 = 0; i15 < kk9Var.b.options.size(); i15++) {
                            zhc zhcVar4 = new zhc(30);
                            zhcVar4.m = kk9Var.b.options.get(i15).text;
                            zhcVar4.k = R.drawable.msg_arrowright;
                            zhcVar4.d = i15;
                            arrayList10.add(zhcVar4);
                            measuredHeight += 50;
                        }
                    } else if (kk9Var.c != null) {
                        for (int i16 = 0; i16 < kk9Var.c.options.size(); i16++) {
                            zhc zhcVar5 = new zhc(30);
                            zhcVar5.m = kk9Var.c.options.get(i16).text;
                            zhcVar5.k = R.drawable.msg_arrowright;
                            zhcVar5.d = i16;
                            arrayList10.add(zhcVar5);
                            measuredHeight += 50;
                        }
                    } else if (kk9Var.d != null) {
                        if (kk9Var.n == null) {
                            Context context2 = kk9Var.getContext();
                            int i17 = lk9.r1;
                            jk9 jk9Var = new jk9(kk9Var, context2, lk9Var.H0);
                            kk9Var.n = jk9Var;
                            jk9Var.setShowLimitWhenNear(100);
                        }
                        kk9Var.n.d.setHint(fi6.M0(kk9Var.d.optional ? 2131745876 : 2131745882, null));
                        zhc k2 = zhc.k(kk9Var.n);
                        k2.d = -3;
                        arrayList10.add(k2);
                        long j = lk9Var.p1;
                        if (arrayList11 != null && !arrayList11.isEmpty()) {
                            arrayList10.add(zhc.E(fi6.M0(arrayList11.size() > 1 ? 2131745878 : 2131745881, null)));
                        } else if (ri3.D(j)) {
                            arrayList10.add(zhc.E(fi6.M0(2131745877, null)));
                        } else if (bf2.V(ij7.s1(lk9Var.a).M0(Long.valueOf(-j)))) {
                            arrayList10.add(zhc.E(fi6.M0(2131745880, null)));
                        } else {
                            arrayList10.add(zhc.E(fi6.M0(2131745879, null)));
                        }
                        if (kk9Var.r == null) {
                            o61 o61Var = new o61(lk9Var.H0, kk9Var.getContext(), true);
                            kk9Var.s = o61Var;
                            o61Var.i(fi6.M0(2131745875, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(kk9Var.getContext());
                            kk9Var.r = frameLayout;
                            xyb.h(vxb.b5, lk9Var.H0, frameLayout);
                            kk9Var.r.addView(kk9Var.s, x2f.d(-1, 48.0f, ov7.D1, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(kk9Var.getContext());
                            xyb.h(vxb.X6, lk9Var.H0, view);
                            kk9Var.r.addView(view, x2f.a(-1.0f, 1.0f / bm.p, 48));
                        }
                        kk9Var.s.setEnabled(kk9Var.d.optional || !TextUtils.isEmpty(kk9Var.n.getText()));
                        kk9Var.s.setOnClickListener(new mu8(kk9Var, (byte) 10));
                        zhc k3 = zhc.k(kk9Var.r);
                        k3.d = -4;
                        arrayList10.add(k3);
                        measuredHeight += ov7.w1;
                    }
                    ((zhc) o40.h(1, arrayList10)).j = true;
                    if (lk9Var.k1 && kk9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(kk9Var.getContext());
                        Drawable mutate = kk9Var.getContext().getResources().getDrawable(R.drawable.greydivider).mutate();
                        xyb.x(frameLayout2, mutate, vxb.V6, lk9Var.H0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        xyb.x(frameLayout2, colorDrawable, vxb.U6, lk9Var.H0, PorterDuff.Mode.SRC_IN);
                        lp2 lp2Var = new lp2(colorDrawable, mutate, 0, 0);
                        lp2Var.x = true;
                        frameLayout2.setBackground(lp2Var);
                        dd6 dd6Var = new dd6(kk9Var.getContext(), null);
                        dd6Var.setTextSize(1, 14.0f);
                        dd6Var.setText(bm.K2(fi6.M0(2131745873, null), lk9Var.H0, null));
                        xyb.X(dd6Var, vxb.u6, lk9Var.H0);
                        dd6Var.setGravity(17);
                        frameLayout2.addView(dd6Var, x2f.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        zhc k4 = zhc.k(frameLayout2);
                        k4.d = -3;
                        arrayList10.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (pjcVar != null) {
                    int i18 = lk9.r1;
                    if (lk9Var.b.getMeasuredHeight() - bm.m < bm.M(measuredHeight)) {
                        pjcVar.g3.j1(false);
                        break;
                    } else {
                        Collections.reverse(arrayList10);
                        pjcVar.g3.j1(true);
                        break;
                    }
                }
                break;
            case 10:
                em9 em9Var = (em9) obj3;
                ArrayList arrayList12 = (ArrayList) obj;
                ul9 ul9Var = em9Var.d;
                ArrayList arrayList13 = ul9Var.e;
                int size5 = arrayList13.size();
                int i19 = 0;
                while (i19 < size5) {
                    Object obj8 = arrayList13.get(i19);
                    i19++;
                    arrayList12.add(g35.i(0, (TL_stars.TL_starGiftUnique) obj8, false, false, false, true, false));
                }
                if (ul9Var.y || !ul9Var.z) {
                    zhc q2 = zhc.q(-1, 34);
                    q2.v = 1;
                    arrayList12.add(q2);
                    zhc q3 = zhc.q(-2, 34);
                    q3.v = 1;
                    arrayList12.add(q3);
                    zhc q4 = zhc.q(-3, 34);
                    q4.v = 1;
                    arrayList12.add(q4);
                    if (ul9Var.e.isEmpty()) {
                        zhc q5 = zhc.q(-4, 34);
                        q5.v = 1;
                        arrayList12.add(q5);
                        zhc q6 = zhc.q(-5, 34);
                        q6.v = 1;
                        arrayList12.add(q6);
                        zhc q7 = zhc.q(-6, 34);
                        q7.v = 1;
                        arrayList12.add(q7);
                        zhc q8 = zhc.q(-7, 34);
                        q8.v = 1;
                        arrayList12.add(q8);
                        zhc q9 = zhc.q(-8, 34);
                        q9.v = 1;
                        arrayList12.add(q9);
                        zhc q10 = zhc.q(-9, 34);
                        q10.v = 1;
                        arrayList12.add(q10);
                        zhc q11 = zhc.q(-10, 34);
                        q11.v = 1;
                        arrayList12.add(q11);
                        zhc q12 = zhc.q(-11, 34);
                        q12.v = 1;
                        arrayList12.add(q12);
                        zhc q13 = zhc.q(-12, 34);
                        q13.v = 1;
                        arrayList12.add(q13);
                        zhc q14 = zhc.q(-13, 34);
                        q14.v = 1;
                        arrayList12.add(q14);
                        zhc q15 = zhc.q(-14, 34);
                        q15.v = 1;
                        arrayList12.add(q15);
                        zhc q16 = zhc.q(-15, 34);
                        q16.v = 1;
                        arrayList12.add(q16);
                    }
                }
                em9Var.A0(arrayList12.isEmpty() && !ul9Var.y);
                break;
            case 11:
                dm9 dm9Var = (dm9) obj3;
                ArrayList arrayList14 = (ArrayList) obj;
                cm9 cm9Var = dm9Var.P1;
                if (cm9Var != null) {
                    r6b r6bVar6 = cm9Var.b;
                    ul9 ul9Var2 = cm9Var.c;
                    if (r6bVar6 != null && ul9Var2 != null) {
                        int currentTime = ConnectionsManager.getInstance(dm9Var.a).getCurrentTime();
                        arrayList14.add(zhc.u(-1, fi6.M0(2131749704, null)));
                        ArrayList arrayList15 = r6bVar6.l;
                        int size6 = arrayList15.size();
                        int i20 = 0;
                        boolean z2 = true;
                        int i21 = 0;
                        while (i21 < size6) {
                            Object obj9 = arrayList15.get(i21);
                            i21++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj9;
                            if (!dm9Var.b2.contains(Long.valueOf(savedStarGift2.gift.id)) && !s18.p(savedStarGift2.gift)) {
                                boolean z3 = savedStarGift2.can_craft_at <= currentTime;
                                zhc i22 = g35.i(0, savedStarGift2.gift, false, true, false, false, true);
                                i22.g = z3;
                                arrayList14.add(i22);
                                i20++;
                                z2 = false;
                            }
                        }
                        if (r6bVar6.i || !r6bVar6.j) {
                            int i23 = i20 % 3;
                            int i24 = 6 - i23;
                            for (int i25 = 0; i25 < i24; i25++) {
                                zhc q17 = zhc.q((i25 - i23) + 1, 35);
                                q17.v = 1;
                                arrayList14.add(q17);
                            }
                        } else if (z2) {
                            arrayList14.add(zhc.g(fi6.M0(2131749703, null)));
                        }
                        if (ul9Var2.f > 0 || dm9Var.e2) {
                            dm9Var.e2 = true;
                            String M04 = fi6.M0(2131749706, null);
                            zhc zhcVar6 = new zhc(42);
                            zhcVar6.d = -2;
                            zhcVar6.p = M04;
                            arrayList14.add(zhcVar6);
                            HorizontalScrollView horizontalScrollView = dm9Var.Q1;
                            if (horizontalScrollView != null) {
                                arrayList14.add(zhc.j(-3, horizontalScrollView));
                            }
                            ArrayList arrayList16 = ul9Var2.e;
                            int size7 = arrayList16.size();
                            int i26 = 0;
                            while (i26 < size7) {
                                Object obj10 = arrayList16.get(i26);
                                i26++;
                                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj10;
                                if (!tL_starGiftUnique.my_sale) {
                                    arrayList14.add(g35.i(0, tL_starGiftUnique, false, true, false, true, true));
                                }
                            }
                            if (ul9Var2.y || !ul9Var2.z) {
                                zhc q18 = zhc.q(10, 35);
                                q18.v = 1;
                                arrayList14.add(q18);
                                zhc q19 = zhc.q(11, 35);
                                q19.v = 1;
                                arrayList14.add(q19);
                                zhc q20 = zhc.q(12, 35);
                                q20.v = 1;
                                arrayList14.add(q20);
                                zhc q21 = zhc.q(13, 35);
                                q21.v = 1;
                                arrayList14.add(q21);
                                zhc q22 = zhc.q(14, 35);
                                q22.v = 1;
                                arrayList14.add(q22);
                                zhc q23 = zhc.q(15, 35);
                                q23.v = 1;
                                arrayList14.add(q23);
                                break;
                            }
                        }
                    }
                }
                break;
            case 12:
                ((ArrayList) obj).add(zhc.k(((ek5) obj3).P1));
                break;
            case 13:
                nn9 nn9Var = (nn9) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                arrayList17.add(zhc.j(1, nn9Var.R1));
                arrayList17.add(zhc.j(3, nn9Var.U1));
                if (nn9Var.Z1 != null) {
                    arrayList17.add(zhc.j(2, nn9Var.S1));
                    break;
                }
                break;
            case 14:
                gr9.R3((gr9[]) obj3, (ArrayList) obj, (kjc) obj2);
                break;
            case 15:
                b(obj, obj2);
                break;
            case 16:
                g3a g3aVar = (g3a) obj3;
                g3aVar.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                g3aVar.e = paint;
                Bitmap bitmap3 = g3aVar.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                g3aVar.d = bitmapShader;
                paint.setShader(bitmapShader);
                g3aVar.f = new Matrix();
                f55 f55Var2 = g3aVar.h;
                f55Var2.c((Bitmap) obj2);
                em0.d(f55Var2, g3aVar.s);
                ViewGroup viewGroup = g3aVar.E;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    break;
                }
                break;
            case 17:
                ((ArrayList) obj).add(zhc.k(((ek5) obj3).P1));
                break;
            case 18:
                c(obj, obj2);
                break;
            case 19:
                waa waaVar = (waa) obj3;
                ArrayList arrayList18 = waaVar.e;
                TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i27 = waaVar.a;
                ArrayList arrayList19 = waaVar.d;
                if (tL_error != null) {
                    if (waaVar.r) {
                        arrayList19.clear();
                        waaVar.r = false;
                    }
                    waaVar.h = true;
                    waaVar.f = false;
                    int size8 = arrayList18.size();
                    while (i2 < size8) {
                        Object obj11 = arrayList18.get(i2);
                        i2++;
                        ((Runnable) obj11).run();
                    }
                    break;
                } else {
                    ij7.s1(i27).k4(channels_channelparticipants.users, false);
                    ij7.s1(i27).d4(channels_channelparticipants.chats, false);
                    if (waaVar.r) {
                        arrayList19.clear();
                        waaVar.r = false;
                    }
                    ArrayList<TLRPC.ChannelParticipant> arrayList20 = channels_channelparticipants.participants;
                    int size9 = arrayList20.size();
                    int i28 = 0;
                    while (i28 < size9) {
                        TLRPC.ChannelParticipant channelParticipant = arrayList20.get(i28);
                        i28++;
                        TLObject b2 = ij7.s1(i27).b2(ri3.n(channelParticipant.peer));
                        if (b2 != null) {
                            arrayList19.add(b2);
                        }
                    }
                    if (channels_channelparticipants.participants.size() < 30) {
                        waaVar.h = true;
                    }
                    waaVar.f = false;
                    int size10 = arrayList18.size();
                    while (i2 < size10) {
                        Object obj12 = arrayList18.get(i2);
                        i2++;
                        ((Runnable) obj12).run();
                    }
                    break;
                }
            case 20:
                d(obj, obj2);
                break;
            case 21:
                fba fbaVar = (fba) obj3;
                ArrayList arrayList21 = (ArrayList) obj;
                int i29 = fbaVar.S1;
                rfb rfbVar = fbaVar.Q1;
                if (rfbVar != null) {
                    arrayList21.add(zhc.F(bm.M(16.0f)));
                    ArrayList arrayList22 = rfbVar.i;
                    int size11 = arrayList22.size();
                    int i30 = i29;
                    int i31 = 0;
                    while (i31 < size11) {
                        Object obj13 = arrayList22.get(i31);
                        i31++;
                        xa7 xa7Var = (xa7) obj13;
                        int i32 = mhb.c;
                        zhc M4 = zhc.M(mhb.class);
                        M4.v = 1;
                        M4.A = 0;
                        M4.H = xa7Var;
                        M4.C = (xa7Var == null || (storyItem = xa7Var.l) == null) ? -1L : storyItem.id;
                        M4.f = true;
                        M4.w = i29;
                        M4.N(fbaVar.R1.containsKey(Integer.valueOf(xa7Var.f1())));
                        M4.v = 1;
                        arrayList21.add(M4);
                        i30--;
                        if (i30 == 0) {
                            i30 = i29;
                        }
                    }
                    if (rfbVar.k() || !rfbVar.r) {
                        while (true) {
                            if (i2 < (i30 <= 0 ? i29 : i30)) {
                                i2++;
                                zhc q24 = zhc.q(i2, 34);
                                q24.v = 1;
                                arrayList21.add(q24);
                            }
                        }
                    }
                    arrayList21.add(zhc.F(bm.M(68.0f)));
                    break;
                }
                break;
            case 22:
                nga ngaVar = (nga) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    ngaVar.getMessagesController().Z3(updates, false);
                    break;
                }
                break;
            case 23:
                ((wka) obj3).c0((ArrayList) obj);
                break;
            case 24:
                e(obj, obj2);
                break;
            case 25:
                f(obj, obj2);
                break;
            case 26:
                ((g9b) obj3).G0((ArrayList) obj, (kjc) obj2);
                break;
            case 27:
                g(obj, obj2);
                break;
            case 28:
                h(obj, obj2);
                break;
            default:
                w8b w8bVar = (w8b) obj3;
                ArrayList arrayList23 = (ArrayList) obj;
                arrayList23.add(zhc.v(fi6.M0(2131743770, null)));
                ArrayList w = a7b.v(w8bVar.a, false).w();
                if (w == null || w.isEmpty()) {
                    arrayList23.add(zhc.p(31));
                    arrayList23.add(zhc.p(31));
                    arrayList23.add(zhc.p(31));
                    arrayList23.add(zhc.p(31));
                    arrayList23.add(zhc.p(31));
                } else {
                    int i33 = 0;
                    int i34 = 1;
                    while (i2 < w.size()) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i2);
                        if (!tL_starsTopupOption.extended || w8bVar.Q1) {
                            arrayList23.add(r8b.i(i2, i34, tL_starsTopupOption));
                            i34++;
                        } else {
                            i33++;
                        }
                        i2++;
                    }
                    boolean z4 = w8bVar.Q1;
                    if (!z4 && i33 > 0) {
                        String M05 = fi6.M0(z4 ? 2131747487 : 2131747478, null);
                        boolean z5 = !w8bVar.Q1;
                        int i35 = n8b.b;
                        zhc M5 = zhc.M(n8b.class);
                        M5.d = -1;
                        M5.m = M05;
                        M5.f = z5;
                        M5.r = true;
                        arrayList23.add(M5);
                    }
                }
                arrayList23.add(zhc.k(w8bVar.O1));
                break;
        }
    }
}
