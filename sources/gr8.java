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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gr8 implements smc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gr8(Object obj, byte b) {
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
        yp9 yp9Var;
        kr9 kr9Var = (kr9) this.b;
        ((Integer) obj).getClass();
        ArrayList arrayList = (ArrayList) obj2;
        ArrayList arrayList2 = kr9Var.u3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj3 = arrayList.get(i2);
            i2++;
            Object obj4 = ((iic) obj3).H;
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
                if (kr9.A3(wl0Var) && !((TL_iv.pageBlockDetails) wl0Var.b).open) {
                    int T3 = kr9Var.T3(indexOf);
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
                        yp9 yp9Var2 = kr9Var.S3;
                        if (yp9Var2 != null) {
                            yp9Var2.d();
                        }
                        for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                            arrayList2.set(i3 + i10, (wl0) arrayList5.get(i10));
                        }
                        wl0 wl0Var2 = kr9Var.b4;
                        ArrayList arrayList6 = kr9.B4;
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
                                    boolean A2 = kr9Var.A2();
                                    i = 0;
                                    while (i < arrayList2.size()) {
                                        wl0 wl0Var3 = (wl0) arrayList2.get(i);
                                        if (!wl0Var3.i && !kr9.A3(wl0Var3)) {
                                            wl0 wl0Var4 = i > 0 ? (wl0) arrayList2.get(i - 1) : null;
                                            int max = wl0Var4 != null ? Math.max(0, wl0Var4.c) : 0;
                                            if (kr9.H3(wl0Var3.b)) {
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
                                    kr9Var.A4();
                                    kr9Var.c2();
                                    if (!z || A2) {
                                        kr9Var.h3.O(true);
                                        kr9Var.G4();
                                    } else {
                                        kr9Var.G4();
                                    }
                                    yp9Var = kr9Var.S3;
                                    if (yp9Var == null) {
                                        yp9Var.h();
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        z = false;
                        boolean A22 = kr9Var.A2();
                        i = 0;
                        while (i < arrayList2.size()) {
                        }
                        kr9Var.A4();
                        kr9Var.c2();
                        if (z) {
                        }
                        kr9Var.h3.O(true);
                        kr9Var.G4();
                        yp9Var = kr9Var.S3;
                        if (yp9Var == null) {
                        }
                    }
                }
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        bba bbaVar = (bba) this.b;
        ArrayList arrayList = (ArrayList) obj;
        aba abaVar = bbaVar.X1;
        aba abaVar2 = bbaVar.W1;
        TLRPC.User user = bbaVar.P1;
        aba abaVar3 = bbaVar.V1;
        if (abaVar3 != null) {
            ArrayList arrayList2 = abaVar3.d;
            if (abaVar2 != null) {
                ArrayList arrayList3 = abaVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(glc.h(bbaVar.a).e()));
                arrayList.add(iic.G(3, bm.M(64.0f)));
                int i = 29;
                if (abaVar != null && !TextUtils.isEmpty(abaVar.c.q)) {
                    ArrayList arrayList4 = abaVar.d;
                    int size = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList4.get(i2);
                        i2++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(si3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(si3.d(tLObject)));
                            iic x = iic.x(tLObject);
                            x.N(si3.d(tLObject) == si3.d(bbaVar.R1));
                            arrayList.add(x);
                        }
                    }
                    if (abaVar.f) {
                        arrayList.add(iic.p(29));
                        arrayList.add(iic.p(29));
                        arrayList.add(iic.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(iic.k(bbaVar.U1));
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
                        if (si3.d((TLObject) obj4) == si3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(si3.d(user)))) {
                                arrayList.add(iic.s(ii6.M0(bf2.V(bbaVar.O1) ? 2131752485 : 2131749220, null)));
                                hashSet.add(Long.valueOf(si3.d(user)));
                                iic x2 = iic.x(user);
                                x2.N(si3.d(user) == si3.d(bbaVar.R1));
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
                    if (!hashSet.contains(Long.valueOf(si3.d(tLObject2)))) {
                        if (z) {
                            arrayList.add(iic.s(ii6.M0(bf2.V(bbaVar.O1) ? 2131752485 : 2131749220, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(si3.d(tLObject2)));
                        iic x3 = iic.x(tLObject2);
                        x3.N(si3.d(tLObject2) == si3.d(bbaVar.R1));
                        arrayList.add(x3);
                    }
                    i = i5;
                }
                int i6 = i;
                if (abaVar3.f) {
                    arrayList.add(iic.p(i6));
                    arrayList.add(iic.p(i6));
                    arrayList.add(iic.p(i6));
                }
                if (user == null || hashSet.contains(Long.valueOf(si3.d(user)))) {
                    z2 = true;
                } else {
                    arrayList.add(iic.s(ii6.M0(bf2.V(bbaVar.O1) ? 2131752248 : 2131749149, null)));
                    hashSet.add(Long.valueOf(si3.d(user)));
                    iic x4 = iic.x(user);
                    x4.N(si3.d(user) == si3.d(bbaVar.R1));
                    arrayList.add(x4);
                    z2 = false;
                }
                int size4 = arrayList3.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj6 = arrayList3.get(i7);
                    i7++;
                    TLObject tLObject3 = (TLObject) obj6;
                    if (!hashSet.contains(Long.valueOf(si3.d(tLObject3)))) {
                        if (z2) {
                            arrayList.add(iic.s(ii6.M0(bf2.V(bbaVar.O1) ? 2131752248 : 2131749149, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(si3.d(tLObject3)));
                        iic x5 = iic.x(tLObject3);
                        x5.N(si3.d(tLObject3) == si3.d(bbaVar.R1));
                        arrayList.add(x5);
                    }
                }
                if (arrayList3.isEmpty() || !abaVar2.f) {
                    return;
                }
                arrayList.add(iic.p(i6));
                arrayList.add(iic.p(i6));
                arrayList.add(iic.p(i6));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        gba gbaVar = (gba) this.b;
        ArrayList arrayList = (ArrayList) obj;
        v6b v6bVar = gbaVar.P1;
        if (v6bVar == null) {
            return;
        }
        ArrayList arrayList2 = v6bVar.l;
        arrayList.add(iic.F(bm.M(16.0f)));
        if (v6bVar.i && arrayList2.isEmpty()) {
            iic q = iic.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            iic q2 = iic.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            iic q3 = iic.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            iic q4 = iic.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            iic q5 = iic.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            iic q6 = iic.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            iic q7 = iic.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            iic q8 = iic.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            iic q9 = iic.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(gbaVar.O1))) {
                    int i4 = j35.b;
                    iic M = iic.M(j35.class);
                    M.v = 1;
                    M.A = 0;
                    M.H = savedStarGift;
                    M.r = true;
                    M.f = true;
                    M.s = false;
                    HashSet hashSet = gbaVar.Q1;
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
            if (v6bVar.i || !v6bVar.j) {
                while (true) {
                    if (i >= (i2 <= 0 ? 3 : i2)) {
                        break;
                    }
                    i++;
                    iic q10 = iic.q(i, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(iic.F(bm.M(68.0f)));
    }

    private final void e(Object obj, Object obj2) {
        k0b k0bVar = (k0b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LinearLayout linearLayout = k0bVar.P1;
        if (linearLayout != null) {
            arrayList.add(iic.k(linearLayout));
        }
        LinearLayout linearLayout2 = k0bVar.Q1;
        if (linearLayout2 != null) {
            arrayList.add(iic.k(linearLayout2));
        }
    }

    private final void f(Object obj, Object obj2) {
        y0b y0bVar = (y0b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = y0bVar.U1;
        boolean z = y0bVar.l2;
        pf0 pf0Var = y0bVar.X1;
        ArrayList arrayList3 = y0bVar.S1;
        ArrayList arrayList4 = y0bVar.R1;
        pf0 pf0Var2 = y0bVar.W1;
        pf0 pf0Var3 = y0bVar.V1;
        ArrayList arrayList5 = y0bVar.T1;
        if (arrayList5 == null || arrayList4 == null || arrayList3 == null) {
            return;
        }
        arrayList.add(iic.F(bm.M(315.0f)));
        int i = 0;
        pf0Var3.a = 0;
        pf0Var3.b();
        pf0Var2.a = 0;
        pf0Var2.b();
        pf0Var.a = 0;
        pf0Var.b();
        int i2 = y0bVar.a2.s;
        if (i2 == 0) {
            arrayList.add(iic.g(bm.V2(ii6.H(',', z ? "GiftPreviewCountModelsCrafting" : "GiftPreviewCountModels", arrayList5.size()))));
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList5.get(i3);
                i3++;
                arrayList.add(v0b.i(i2, new u0b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(iic.g(bm.V2(ii6.H(',', z ? "GiftPreviewCountModelsCrafting2" : "GiftPreviewCountModels", arrayList5.size()))));
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                arrayList.add(v0b.i(i2, new u0b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
            }
            return;
        }
        if (i2 == 1) {
            arrayList.add(iic.g(bm.V2(ii6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj5 = arrayList4.get(i);
                i++;
                arrayList.add(v0b.i(i2, new u0b((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) pf0Var.b())));
            }
            return;
        }
        if (i2 == 2) {
            arrayList.add(iic.g(bm.V2(ii6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj6 = arrayList3.get(i);
                i++;
                arrayList.add(v0b.i(i2, new u0b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) pf0Var.b())));
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        u8b u8bVar = (u8b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(iic.k(u8bVar.O1));
        arrayList.add(iic.v(ii6.M0(2131743770, null)));
        ArrayList r = e7b.v(u8bVar.a, false).r();
        if (r == null || r.isEmpty()) {
            arrayList.add(iic.p(31));
            arrayList.add(iic.p(31));
            arrayList.add(iic.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < r.size(); i3++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i3);
                if (u8bVar.T1 || !tL_starsGiftOption.extended) {
                    int i4 = i2 + 1;
                    int i5 = v8b.b;
                    iic M = iic.M(v8b.class);
                    M.d = i3;
                    M.A = i2;
                    long j = tL_starsGiftOption.stars;
                    M.C = j;
                    M.m = ii6.H(' ', "StarsCount", (int) j);
                    M.n = tL_starsGiftOption.loadingStorePrice ? null : mj0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    M.H = tL_starsGiftOption;
                    arrayList.add(M);
                    i2 = i4;
                } else {
                    i++;
                }
            }
            boolean z = u8bVar.T1;
            if (!z && i > 0) {
                String M0 = ii6.M0(z ? 2131747487 : 2131747478, null);
                boolean z2 = !u8bVar.T1;
                int i6 = r8b.b;
                iic M2 = iic.M(r8b.class);
                M2.d = -1;
                M2.m = M0;
                M2.f = z2;
                M2.r = true;
                arrayList.add(M2);
            }
        }
        arrayList.add(iic.k(u8bVar.P1));
    }

    private final void h(Object obj, Object obj2) {
        z8b z8bVar = (z8b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        long j = z8bVar.O1;
        ms0 ms0Var = z8bVar.P1;
        arrayList.add(iic.m(ms0Var));
        boolean z = z8bVar.U1;
        if (z) {
            arrayList.add(iic.v(ii6.M0(2131743770, null)));
        }
        ArrayList w = e7b.v(z8bVar.a, false).w();
        if (z) {
            if (w == null || w.isEmpty()) {
                arrayList.add(iic.p(31));
                arrayList.add(iic.p(31));
                arrayList.add(iic.p(31));
            } else {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !z8bVar.W1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(v8b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(iic.k(ms0Var));
                    arrayList.add(iic.v(ii6.M0(2131743770, null)));
                    int i5 = 0;
                    for (int i6 = 0; i6 < w.size(); i6++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i6);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(v8b.i(i6, i3, tL_starsTopupOption2));
                            i5++;
                            i3++;
                        }
                    }
                    if (i5 == 0) {
                        int i7 = 0;
                        while (i7 < w.size()) {
                            arrayList.add(v8b.i(i7, i3, (TL_stars.TL_starsTopupOption) w.get(i7)));
                            i7++;
                            i3++;
                        }
                        boolean z3 = z8bVar.W1;
                        if (!z3 && i2 > 0) {
                            String M0 = ii6.M0(z3 ? 2131747487 : 2131747478, null);
                            boolean z4 = !z8bVar.W1;
                            int i8 = r8b.b;
                            iic M = iic.M(r8b.class);
                            M.d = -1;
                            M.m = M0;
                            M.f = z4;
                            M.r = true;
                            arrayList.add(M);
                        }
                    } else {
                        z8bVar.W1 = true;
                    }
                } else if (i > 0) {
                    boolean z5 = z8bVar.W1;
                    if (!z5 && i2 > 0) {
                        String M02 = ii6.M0(z5 ? 2131747487 : 2131747478, null);
                        boolean z6 = !z8bVar.W1;
                        int i9 = r8b.b;
                        iic M2 = iic.M(r8b.class);
                        M2.d = -1;
                        M2.m = M02;
                        M2.f = z6;
                        M2.r = true;
                        arrayList.add(M2);
                    }
                } else {
                    int i10 = 0;
                    while (i10 < w.size()) {
                        arrayList.add(v8b.i(i10, i3, (TL_stars.TL_starsTopupOption) w.get(i10)));
                        i10++;
                        i3++;
                    }
                }
            }
        }
        arrayList.add(iic.k(z8bVar.Q1));
    }

    @Override // smc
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
                fbb fbbVar = ((hr8) obj3).P1;
                if (fbbVar != null) {
                    arrayList.add(iic.F(bm.M(12.0f)));
                    arrayList.add(iic.h(0, 0, fbbVar));
                    break;
                }
                break;
            case 1:
                ((y0) obj3).a((TL_stats.TL_statsPollStats) obj);
                break;
            case 2:
                ds8 ds8Var = (ds8) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                String M0 = ii6.M0(2131754261, null);
                iic iicVar = new iic(2);
                iicVar.m = M0;
                iicVar.k = R.raw.bubble;
                arrayList2.add(iicVar);
                iic i3 = iic.i(1, ii6.M0(2131754262, null));
                i3.N(ds8Var.n);
                arrayList2.add(i3);
                arrayList2.add(iic.D(2, null));
                if (ds8Var.n) {
                    arrayList2.add(iic.v(ii6.M0(2131746519, null)));
                    int[] a = swa.a(new int[]{0, 10, 50, 100, sv7.d3, sv7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) ds8Var.getMessagesController().n4.Q1.f());
                    jd8 jd8Var = new jd8((byte) 9);
                    rwa rwaVar = new rwa();
                    rwaVar.c = a;
                    rwaVar.d = (byte) 20;
                    rwaVar.e = jd8Var;
                    ds8Var.b.d((int) Utilities.k(ds8Var.r, 10000L, 0L), rwaVar, new mb7(ds8Var, (byte) 18));
                    arrayList2.add(iic.j(3, ds8Var.b));
                    arrayList2.add(iic.D(4, ds8Var.r > 0 ? ds8Var.b0() : null));
                    TLRPC.Chat M02 = ds8Var.getMessagesController().M0(Long.valueOf(ds8Var.a));
                    if (M02 != null && !TextUtils.isEmpty(bf2.K(M02, false))) {
                        ds8Var.c.setLink(ds8Var.getMessagesController().P2 + "/" + bf2.K(M02, false) + "?direct");
                        arrayList2.add(iic.v(ii6.M0(2131752353, null)));
                        arrayList2.add(iic.j(5, ds8Var.c));
                        break;
                    }
                }
                break;
            case 3:
                hs8 hs8Var = (hs8) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                ArrayList arrayList4 = hs8Var.e;
                ArrayList arrayList5 = hs8Var.n;
                if (hs8Var.d == null) {
                    arrayList3.add(iic.q(-1, 7));
                    arrayList3.add(iic.q(-2, 7));
                    arrayList3.add(iic.q(-3, 7));
                    hs8Var.R = false;
                    break;
                } else {
                    boolean isEmpty = TextUtils.isEmpty(hs8Var.x);
                    if (isEmpty) {
                        if (!arrayList4.isEmpty()) {
                            arrayList3.add(iic.s(ii6.M0(2131745362, null)));
                        }
                        int size = arrayList4.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj4 = arrayList4.get(i4);
                            i4++;
                            iic iicVar2 = new iic(33);
                            iicVar2.H = (bb7) obj4;
                            arrayList3.add(iicVar2);
                        }
                    } else {
                        if (!arrayList5.isEmpty()) {
                            arrayList3.add(iic.s(ii6.M0(2131745363, null)));
                        }
                        int size2 = arrayList5.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj5 = arrayList5.get(i5);
                            i5++;
                            iic iicVar3 = new iic(33);
                            iicVar3.H = (bb7) obj5;
                            arrayList3.add(iicVar3);
                        }
                    }
                    if (hs8Var.w || ((hs8Var.N && !hs8Var.O) || (!isEmpty && !arrayList5.isEmpty() && !hs8Var.s))) {
                        arrayList3.add(iic.q(hs8Var.M * 3, 7));
                        arrayList3.add(iic.q((hs8Var.M * 3) + 1, 7));
                        arrayList3.add(iic.q((hs8Var.M * 3) + 2, 7));
                    }
                    hs8Var.R = arrayList3.isEmpty();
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
                i55 i55Var = profileActivity.j7;
                i55Var.c((Bitmap) obj2);
                em0.d(i55Var, profileActivity.fragmentView);
                profileActivity.k7.d();
                break;
            case 6:
                g39 g39Var = (g39) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                ayb aybVar = g39Var.c;
                mpa mpaVar = g39Var.a;
                v6b v6bVar = g39Var.e;
                if (v6bVar != null) {
                    if ((!v6bVar.e || v6bVar.g != 783) && v6bVar.l.size() <= 0) {
                        v6b v6bVar2 = g39Var.e;
                        if (v6bVar2.j && !v6bVar2.i) {
                        }
                    }
                    v6b v6bVar3 = g39Var.e;
                    int max = Math.max(1, (v6bVar3 == null || (i = v6bVar3.n) == 0) ? 3 : Math.min(3, i));
                    v6b v6bVar4 = g39Var.e;
                    if (v6bVar4 != null) {
                        ArrayList arrayList7 = v6bVar4.l;
                        int size3 = arrayList7.size();
                        int i6 = 3;
                        int i7 = 0;
                        while (i7 < size3) {
                            Object obj6 = arrayList7.get(i7);
                            i7++;
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj6;
                            boolean z = g39Var.d;
                            int i8 = j35.b;
                            iic M = iic.M(j35.class);
                            M.v = 1;
                            M.A = 0;
                            M.H = savedStarGift;
                            M.r = true;
                            M.f = false;
                            M.s = z;
                            M.h = g39Var.h && (g39Var.e != mpaVar.d || savedStarGift.pinned_to_top);
                            arrayList6.add(M);
                            i6--;
                            if (i6 == 0) {
                                i6 = 3;
                            }
                        }
                        v6b v6bVar5 = g39Var.e;
                        if (v6bVar5.i || !v6bVar5.j) {
                            int i9 = 0;
                            while (true) {
                                if (i9 < (i6 <= 0 ? 3 : i6)) {
                                    i9++;
                                    iic q = iic.q(i9, 34);
                                    q.v = 1;
                                    arrayList6.add(q);
                                }
                            }
                        }
                    }
                    if (mpaVar.d == g39Var.e) {
                        arrayList6.add(iic.F(bm.M(20.0f)));
                        if (mpaVar.c == glc.h(g39Var.b).e()) {
                            int i10 = eyb.t6;
                            int u0 = eyb.u0(i10, aybVar);
                            String M03 = ii6.M0(2131746313, null);
                            int M2 = bm.M(24.0f);
                            int i11 = h39.b;
                            iic M3 = iic.M(h39.class);
                            M3.m = M03;
                            M3.A = 17;
                            M3.C = u0;
                            M3.B = 14.0f;
                            M3.i = M2;
                            M3.k = 0;
                            M3.r = false;
                            M3.H = aybVar;
                            M3.I = Integer.valueOf(i10);
                            arrayList6.add(M3);
                        }
                        arrayList6.add(iic.F(bm.M(82.0f)));
                    } else if (!arrayList6.isEmpty()) {
                        arrayList6.add(iic.F(bm.M(82.0f)));
                    }
                    if (!arrayList6.isEmpty()) {
                        arrayList6.add(0, iic.F(bm.M(g39Var.J ? 42.0f : 12.0f)));
                    }
                    if (g39Var.f.getSpanCount() != max) {
                        bm.f3(new s29(g39Var, max, c == true ? 1 : 0));
                    }
                    mpaVar.s();
                    mpaVar.post(new m29(mpaVar, (byte) 3));
                    break;
                }
                break;
            case 7:
                y49 y49Var = (y49) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                if (!y49Var.T && !y49Var.S) {
                    y49Var.H = bitmap;
                    y49Var.n.invalidate();
                    y49Var.d();
                    y49Var.F.c(bitmap2);
                    y49Var.h.post(new u49(y49Var, c2 == true ? 1 : 0));
                    break;
                } else {
                    bitmap.recycle();
                    bitmap2.recycle();
                    break;
                }
                break;
            case 8:
                u79 u79Var = (u79) obj3;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                ArrayList arrayList8 = u79Var.e;
                u79Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    u79Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        u79Var.b.serializeToStream(serializedData);
                        mj7.s1(u79Var.a).a4.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                }
                u79Var.d = shareThemeBackdrops != null;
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
                ok9 ok9Var = (ok9) obj3;
                ArrayList arrayList10 = (ArrayList) obj;
                yjc yjcVar = ok9Var.f;
                pk9 pk9Var = ok9Var.w;
                ArrayList arrayList11 = pk9Var.n1;
                sp0 sp0Var = ok9Var.h;
                if (sp0Var.getMeasuredHeight() <= 0) {
                    sp0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(120.0f), TLObject.FLAG_31));
                }
                iic F = iic.F(sp0Var.getMeasuredHeight());
                F.d = -1;
                F.t = true;
                arrayList10.add(F);
                int measuredHeight = (int) ((sp0Var.getMeasuredHeight() / bm.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = ok9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || ok9Var.c != null || ok9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || ok9Var.c != null) {
                        Context context = ok9Var.getContext();
                        int i13 = eyb.F6;
                        int i14 = pk9.r1;
                        wl5 wl5Var = new wl5(context, i13, 21, 0, 0, false, false, pk9Var.H0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = ok9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            wl5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = ok9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                wl5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        gzb.h(eyb.b5, pk9Var.H0, wl5Var);
                        iic k = iic.k(wl5Var);
                        k.d = -2;
                        arrayList10.add(k);
                        measuredHeight += 40;
                    }
                    if (ok9Var.b != null) {
                        for (int i15 = 0; i15 < ok9Var.b.options.size(); i15++) {
                            iic iicVar4 = new iic(30);
                            iicVar4.m = ok9Var.b.options.get(i15).text;
                            iicVar4.k = R.drawable.msg_arrowright;
                            iicVar4.d = i15;
                            arrayList10.add(iicVar4);
                            measuredHeight += 50;
                        }
                    } else if (ok9Var.c != null) {
                        for (int i16 = 0; i16 < ok9Var.c.options.size(); i16++) {
                            iic iicVar5 = new iic(30);
                            iicVar5.m = ok9Var.c.options.get(i16).text;
                            iicVar5.k = R.drawable.msg_arrowright;
                            iicVar5.d = i16;
                            arrayList10.add(iicVar5);
                            measuredHeight += 50;
                        }
                    } else if (ok9Var.d != null) {
                        if (ok9Var.n == null) {
                            Context context2 = ok9Var.getContext();
                            int i17 = pk9.r1;
                            nk9 nk9Var = new nk9(ok9Var, context2, pk9Var.H0);
                            ok9Var.n = nk9Var;
                            nk9Var.setShowLimitWhenNear(100);
                        }
                        ok9Var.n.d.setHint(ii6.M0(ok9Var.d.optional ? 2131745876 : 2131745882, null));
                        iic k2 = iic.k(ok9Var.n);
                        k2.d = -3;
                        arrayList10.add(k2);
                        long j = pk9Var.p1;
                        if (arrayList11 != null && !arrayList11.isEmpty()) {
                            arrayList10.add(iic.E(ii6.M0(arrayList11.size() > 1 ? 2131745878 : 2131745881, null)));
                        } else if (si3.D(j)) {
                            arrayList10.add(iic.E(ii6.M0(2131745877, null)));
                        } else if (bf2.V(mj7.s1(pk9Var.a).M0(Long.valueOf(-j)))) {
                            arrayList10.add(iic.E(ii6.M0(2131745880, null)));
                        } else {
                            arrayList10.add(iic.E(ii6.M0(2131745879, null)));
                        }
                        if (ok9Var.r == null) {
                            o61 o61Var = new o61(pk9Var.H0, ok9Var.getContext(), true);
                            ok9Var.s = o61Var;
                            o61Var.i(ii6.M0(2131745875, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(ok9Var.getContext());
                            ok9Var.r = frameLayout;
                            gzb.h(eyb.b5, pk9Var.H0, frameLayout);
                            ok9Var.r.addView(ok9Var.s, j3f.d(-1, 48.0f, sv7.D1, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(ok9Var.getContext());
                            gzb.h(eyb.X6, pk9Var.H0, view);
                            ok9Var.r.addView(view, j3f.a(-1.0f, 1.0f / bm.p, 48));
                        }
                        ok9Var.s.setEnabled(ok9Var.d.optional || !TextUtils.isEmpty(ok9Var.n.getText()));
                        ok9Var.s.setOnClickListener(new qu8(ok9Var, (byte) 10));
                        iic k3 = iic.k(ok9Var.r);
                        k3.d = -4;
                        arrayList10.add(k3);
                        measuredHeight += sv7.w1;
                    }
                    ((iic) o40.h(1, arrayList10)).j = true;
                    if (pk9Var.k1 && ok9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(ok9Var.getContext());
                        Drawable mutate = ok9Var.getContext().getResources().getDrawable(R.drawable.greydivider).mutate();
                        gzb.x(frameLayout2, mutate, eyb.V6, pk9Var.H0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        gzb.x(frameLayout2, colorDrawable, eyb.U6, pk9Var.H0, PorterDuff.Mode.SRC_IN);
                        lp2 lp2Var = new lp2(colorDrawable, mutate, 0, 0);
                        lp2Var.x = true;
                        frameLayout2.setBackground(lp2Var);
                        gd6 gd6Var = new gd6(ok9Var.getContext(), null);
                        gd6Var.setTextSize(1, 14.0f);
                        gd6Var.setText(bm.K2(ii6.M0(2131745873, null), pk9Var.H0, null));
                        gzb.X(gd6Var, eyb.u6, pk9Var.H0);
                        gd6Var.setGravity(17);
                        frameLayout2.addView(gd6Var, j3f.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        iic k4 = iic.k(frameLayout2);
                        k4.d = -3;
                        arrayList10.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (yjcVar != null) {
                    int i18 = pk9.r1;
                    if (pk9Var.b.getMeasuredHeight() - bm.m < bm.M(measuredHeight)) {
                        yjcVar.g3.j1(false);
                        break;
                    } else {
                        Collections.reverse(arrayList10);
                        yjcVar.g3.j1(true);
                        break;
                    }
                }
                break;
            case 10:
                im9 im9Var = (im9) obj3;
                ArrayList arrayList12 = (ArrayList) obj;
                yl9 yl9Var = im9Var.d;
                ArrayList arrayList13 = yl9Var.e;
                int size5 = arrayList13.size();
                int i19 = 0;
                while (i19 < size5) {
                    Object obj8 = arrayList13.get(i19);
                    i19++;
                    arrayList12.add(j35.i(0, (TL_stars.TL_starGiftUnique) obj8, false, false, false, true, false));
                }
                if (yl9Var.y || !yl9Var.z) {
                    iic q2 = iic.q(-1, 34);
                    q2.v = 1;
                    arrayList12.add(q2);
                    iic q3 = iic.q(-2, 34);
                    q3.v = 1;
                    arrayList12.add(q3);
                    iic q4 = iic.q(-3, 34);
                    q4.v = 1;
                    arrayList12.add(q4);
                    if (yl9Var.e.isEmpty()) {
                        iic q5 = iic.q(-4, 34);
                        q5.v = 1;
                        arrayList12.add(q5);
                        iic q6 = iic.q(-5, 34);
                        q6.v = 1;
                        arrayList12.add(q6);
                        iic q7 = iic.q(-6, 34);
                        q7.v = 1;
                        arrayList12.add(q7);
                        iic q8 = iic.q(-7, 34);
                        q8.v = 1;
                        arrayList12.add(q8);
                        iic q9 = iic.q(-8, 34);
                        q9.v = 1;
                        arrayList12.add(q9);
                        iic q10 = iic.q(-9, 34);
                        q10.v = 1;
                        arrayList12.add(q10);
                        iic q11 = iic.q(-10, 34);
                        q11.v = 1;
                        arrayList12.add(q11);
                        iic q12 = iic.q(-11, 34);
                        q12.v = 1;
                        arrayList12.add(q12);
                        iic q13 = iic.q(-12, 34);
                        q13.v = 1;
                        arrayList12.add(q13);
                        iic q14 = iic.q(-13, 34);
                        q14.v = 1;
                        arrayList12.add(q14);
                        iic q15 = iic.q(-14, 34);
                        q15.v = 1;
                        arrayList12.add(q15);
                        iic q16 = iic.q(-15, 34);
                        q16.v = 1;
                        arrayList12.add(q16);
                    }
                }
                im9Var.A0(arrayList12.isEmpty() && !yl9Var.y);
                break;
            case 11:
                hm9 hm9Var = (hm9) obj3;
                ArrayList arrayList14 = (ArrayList) obj;
                gm9 gm9Var = hm9Var.P1;
                if (gm9Var != null) {
                    v6b v6bVar6 = gm9Var.b;
                    yl9 yl9Var2 = gm9Var.c;
                    if (v6bVar6 != null && yl9Var2 != null) {
                        int currentTime = ConnectionsManager.getInstance(hm9Var.a).getCurrentTime();
                        arrayList14.add(iic.u(-1, ii6.M0(2131749704, null)));
                        ArrayList arrayList15 = v6bVar6.l;
                        int size6 = arrayList15.size();
                        int i20 = 0;
                        boolean z2 = true;
                        int i21 = 0;
                        while (i21 < size6) {
                            Object obj9 = arrayList15.get(i21);
                            i21++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj9;
                            if (!hm9Var.b2.contains(Long.valueOf(savedStarGift2.gift.id)) && !w18.p(savedStarGift2.gift)) {
                                boolean z3 = savedStarGift2.can_craft_at <= currentTime;
                                iic i22 = j35.i(0, savedStarGift2.gift, false, true, false, false, true);
                                i22.g = z3;
                                arrayList14.add(i22);
                                i20++;
                                z2 = false;
                            }
                        }
                        if (v6bVar6.i || !v6bVar6.j) {
                            int i23 = i20 % 3;
                            int i24 = 6 - i23;
                            for (int i25 = 0; i25 < i24; i25++) {
                                iic q17 = iic.q((i25 - i23) + 1, 35);
                                q17.v = 1;
                                arrayList14.add(q17);
                            }
                        } else if (z2) {
                            arrayList14.add(iic.g(ii6.M0(2131749703, null)));
                        }
                        if (yl9Var2.f > 0 || hm9Var.e2) {
                            hm9Var.e2 = true;
                            String M04 = ii6.M0(2131749706, null);
                            iic iicVar6 = new iic(42);
                            iicVar6.d = -2;
                            iicVar6.p = M04;
                            arrayList14.add(iicVar6);
                            HorizontalScrollView horizontalScrollView = hm9Var.Q1;
                            if (horizontalScrollView != null) {
                                arrayList14.add(iic.j(-3, horizontalScrollView));
                            }
                            ArrayList arrayList16 = yl9Var2.e;
                            int size7 = arrayList16.size();
                            int i26 = 0;
                            while (i26 < size7) {
                                Object obj10 = arrayList16.get(i26);
                                i26++;
                                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj10;
                                if (!tL_starGiftUnique.my_sale) {
                                    arrayList14.add(j35.i(0, tL_starGiftUnique, false, true, false, true, true));
                                }
                            }
                            if (yl9Var2.y || !yl9Var2.z) {
                                iic q18 = iic.q(10, 35);
                                q18.v = 1;
                                arrayList14.add(q18);
                                iic q19 = iic.q(11, 35);
                                q19.v = 1;
                                arrayList14.add(q19);
                                iic q20 = iic.q(12, 35);
                                q20.v = 1;
                                arrayList14.add(q20);
                                iic q21 = iic.q(13, 35);
                                q21.v = 1;
                                arrayList14.add(q21);
                                iic q22 = iic.q(14, 35);
                                q22.v = 1;
                                arrayList14.add(q22);
                                iic q23 = iic.q(15, 35);
                                q23.v = 1;
                                arrayList14.add(q23);
                                break;
                            }
                        }
                    }
                }
                break;
            case 12:
                ((ArrayList) obj).add(iic.k(((hk5) obj3).P1));
                break;
            case 13:
                rn9 rn9Var = (rn9) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                arrayList17.add(iic.j(1, rn9Var.R1));
                arrayList17.add(iic.j(3, rn9Var.U1));
                if (rn9Var.Z1 != null) {
                    arrayList17.add(iic.j(2, rn9Var.S1));
                    break;
                }
                break;
            case 14:
                kr9.R3((kr9[]) obj3, (ArrayList) obj, (tjc) obj2);
                break;
            case 15:
                b(obj, obj2);
                break;
            case 16:
                k3a k3aVar = (k3a) obj3;
                k3aVar.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                k3aVar.e = paint;
                Bitmap bitmap3 = k3aVar.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                k3aVar.d = bitmapShader;
                paint.setShader(bitmapShader);
                k3aVar.f = new Matrix();
                i55 i55Var2 = k3aVar.h;
                i55Var2.c((Bitmap) obj2);
                em0.d(i55Var2, k3aVar.s);
                ViewGroup viewGroup = k3aVar.E;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    break;
                }
                break;
            case 17:
                ((ArrayList) obj).add(iic.k(((hk5) obj3).P1));
                break;
            case 18:
                c(obj, obj2);
                break;
            case 19:
                aba abaVar = (aba) obj3;
                ArrayList arrayList18 = abaVar.e;
                TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i27 = abaVar.a;
                ArrayList arrayList19 = abaVar.d;
                if (tL_error != null) {
                    if (abaVar.r) {
                        arrayList19.clear();
                        abaVar.r = false;
                    }
                    abaVar.h = true;
                    abaVar.f = false;
                    int size8 = arrayList18.size();
                    while (i2 < size8) {
                        Object obj11 = arrayList18.get(i2);
                        i2++;
                        ((Runnable) obj11).run();
                    }
                    break;
                } else {
                    mj7.s1(i27).k4(channels_channelparticipants.users, false);
                    mj7.s1(i27).d4(channels_channelparticipants.chats, false);
                    if (abaVar.r) {
                        arrayList19.clear();
                        abaVar.r = false;
                    }
                    ArrayList<TLRPC.ChannelParticipant> arrayList20 = channels_channelparticipants.participants;
                    int size9 = arrayList20.size();
                    int i28 = 0;
                    while (i28 < size9) {
                        TLRPC.ChannelParticipant channelParticipant = arrayList20.get(i28);
                        i28++;
                        TLObject b2 = mj7.s1(i27).b2(si3.n(channelParticipant.peer));
                        if (b2 != null) {
                            arrayList19.add(b2);
                        }
                    }
                    if (channels_channelparticipants.participants.size() < 30) {
                        abaVar.h = true;
                    }
                    abaVar.f = false;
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
                jba jbaVar = (jba) obj3;
                ArrayList arrayList21 = (ArrayList) obj;
                int i29 = jbaVar.S1;
                vfb vfbVar = jbaVar.Q1;
                if (vfbVar != null) {
                    arrayList21.add(iic.F(bm.M(16.0f)));
                    ArrayList arrayList22 = vfbVar.i;
                    int size11 = arrayList22.size();
                    int i30 = i29;
                    int i31 = 0;
                    while (i31 < size11) {
                        Object obj13 = arrayList22.get(i31);
                        i31++;
                        bb7 bb7Var = (bb7) obj13;
                        int i32 = whb.c;
                        iic M4 = iic.M(whb.class);
                        M4.v = 1;
                        M4.A = 0;
                        M4.H = bb7Var;
                        M4.C = (bb7Var == null || (storyItem = bb7Var.l) == null) ? -1L : storyItem.id;
                        M4.f = true;
                        M4.w = i29;
                        M4.N(jbaVar.R1.containsKey(Integer.valueOf(bb7Var.f1())));
                        M4.v = 1;
                        arrayList21.add(M4);
                        i30--;
                        if (i30 == 0) {
                            i30 = i29;
                        }
                    }
                    if (vfbVar.k() || !vfbVar.r) {
                        while (true) {
                            if (i2 < (i30 <= 0 ? i29 : i30)) {
                                i2++;
                                iic q24 = iic.q(i2, 34);
                                q24.v = 1;
                                arrayList21.add(q24);
                            }
                        }
                    }
                    arrayList21.add(iic.F(bm.M(68.0f)));
                    break;
                }
                break;
            case 22:
                rga rgaVar = (rga) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    rgaVar.getMessagesController().Z3(updates, false);
                    break;
                }
                break;
            case 23:
                ((ala) obj3).c0((ArrayList) obj);
                break;
            case 24:
                e(obj, obj2);
                break;
            case 25:
                f(obj, obj2);
                break;
            case 26:
                ((k9b) obj3).G0((ArrayList) obj, (tjc) obj2);
                break;
            case 27:
                g(obj, obj2);
                break;
            case 28:
                h(obj, obj2);
                break;
            default:
                a9b a9bVar = (a9b) obj3;
                ArrayList arrayList23 = (ArrayList) obj;
                arrayList23.add(iic.v(ii6.M0(2131743770, null)));
                ArrayList w = e7b.v(a9bVar.a, false).w();
                if (w == null || w.isEmpty()) {
                    arrayList23.add(iic.p(31));
                    arrayList23.add(iic.p(31));
                    arrayList23.add(iic.p(31));
                    arrayList23.add(iic.p(31));
                    arrayList23.add(iic.p(31));
                } else {
                    int i33 = 0;
                    int i34 = 1;
                    while (i2 < w.size()) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i2);
                        if (!tL_starsTopupOption.extended || a9bVar.Q1) {
                            arrayList23.add(v8b.i(i2, i34, tL_starsTopupOption));
                            i34++;
                        } else {
                            i33++;
                        }
                        i2++;
                    }
                    boolean z4 = a9bVar.Q1;
                    if (!z4 && i33 > 0) {
                        String M05 = ii6.M0(z4 ? 2131747487 : 2131747478, null);
                        boolean z5 = !a9bVar.Q1;
                        int i35 = r8b.b;
                        iic M5 = iic.M(r8b.class);
                        M5.d = -1;
                        M5.m = M05;
                        M5.f = z5;
                        M5.r = true;
                        arrayList23.add(M5);
                    }
                }
                arrayList23.add(iic.k(a9bVar.O1));
                break;
        }
    }
}
