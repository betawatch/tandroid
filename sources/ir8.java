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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ir8 implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ir8(Object obj, byte b) {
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
        aq9 aq9Var;
        mr9 mr9Var = (mr9) this.b;
        ((Integer) obj).getClass();
        ArrayList arrayList = (ArrayList) obj2;
        ArrayList arrayList2 = mr9Var.u3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj3 = arrayList.get(i2);
            i2++;
            Object obj4 = ((kic) obj3).H;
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
                if (mr9.A3(wl0Var) && !((TL_iv.pageBlockDetails) wl0Var.b).open) {
                    int T3 = mr9Var.T3(indexOf);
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
                        aq9 aq9Var2 = mr9Var.S3;
                        if (aq9Var2 != null) {
                            aq9Var2.d();
                        }
                        for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                            arrayList2.set(i3 + i10, (wl0) arrayList5.get(i10));
                        }
                        wl0 wl0Var2 = mr9Var.b4;
                        ArrayList arrayList6 = mr9.B4;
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
                                    boolean A2 = mr9Var.A2();
                                    i = 0;
                                    while (i < arrayList2.size()) {
                                        wl0 wl0Var3 = (wl0) arrayList2.get(i);
                                        if (!wl0Var3.i && !mr9.A3(wl0Var3)) {
                                            wl0 wl0Var4 = i > 0 ? (wl0) arrayList2.get(i - 1) : null;
                                            int max = wl0Var4 != null ? Math.max(0, wl0Var4.c) : 0;
                                            if (mr9.H3(wl0Var3.b)) {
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
                                    mr9Var.A4();
                                    mr9Var.c2();
                                    if (!z || A2) {
                                        mr9Var.h3.O(true);
                                        mr9Var.G4();
                                    } else {
                                        mr9Var.G4();
                                    }
                                    aq9Var = mr9Var.S3;
                                    if (aq9Var == null) {
                                        aq9Var.h();
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        z = false;
                        boolean A22 = mr9Var.A2();
                        i = 0;
                        while (i < arrayList2.size()) {
                        }
                        mr9Var.A4();
                        mr9Var.c2();
                        if (z) {
                        }
                        mr9Var.h3.O(true);
                        mr9Var.G4();
                        aq9Var = mr9Var.S3;
                        if (aq9Var == null) {
                        }
                    }
                }
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        dba dbaVar = (dba) this.b;
        ArrayList arrayList = (ArrayList) obj;
        cba cbaVar = dbaVar.X1;
        cba cbaVar2 = dbaVar.W1;
        TLRPC.User user = dbaVar.P1;
        cba cbaVar3 = dbaVar.V1;
        if (cbaVar3 != null) {
            ArrayList arrayList2 = cbaVar3.d;
            if (cbaVar2 != null) {
                ArrayList arrayList3 = cbaVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(ilc.h(dbaVar.a).e()));
                arrayList.add(kic.G(3, bm.M(64.0f)));
                int i = 29;
                if (cbaVar != null && !TextUtils.isEmpty(cbaVar.c.q)) {
                    ArrayList arrayList4 = cbaVar.d;
                    int size = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList4.get(i2);
                        i2++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(si3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(si3.d(tLObject)));
                            kic x = kic.x(tLObject);
                            x.N(si3.d(tLObject) == si3.d(dbaVar.R1));
                            arrayList.add(x);
                        }
                    }
                    if (cbaVar.f) {
                        arrayList.add(kic.p(29));
                        arrayList.add(kic.p(29));
                        arrayList.add(kic.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(kic.k(dbaVar.U1));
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
                                arrayList.add(kic.s(ki6.M0(bf2.V(dbaVar.O1) ? 2131752485 : 2131749220, null)));
                                hashSet.add(Long.valueOf(si3.d(user)));
                                kic x2 = kic.x(user);
                                x2.N(si3.d(user) == si3.d(dbaVar.R1));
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
                            arrayList.add(kic.s(ki6.M0(bf2.V(dbaVar.O1) ? 2131752485 : 2131749220, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(si3.d(tLObject2)));
                        kic x3 = kic.x(tLObject2);
                        x3.N(si3.d(tLObject2) == si3.d(dbaVar.R1));
                        arrayList.add(x3);
                    }
                    i = i5;
                }
                int i6 = i;
                if (cbaVar3.f) {
                    arrayList.add(kic.p(i6));
                    arrayList.add(kic.p(i6));
                    arrayList.add(kic.p(i6));
                }
                if (user == null || hashSet.contains(Long.valueOf(si3.d(user)))) {
                    z2 = true;
                } else {
                    arrayList.add(kic.s(ki6.M0(bf2.V(dbaVar.O1) ? 2131752248 : 2131749149, null)));
                    hashSet.add(Long.valueOf(si3.d(user)));
                    kic x4 = kic.x(user);
                    x4.N(si3.d(user) == si3.d(dbaVar.R1));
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
                            arrayList.add(kic.s(ki6.M0(bf2.V(dbaVar.O1) ? 2131752248 : 2131749149, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(si3.d(tLObject3)));
                        kic x5 = kic.x(tLObject3);
                        x5.N(si3.d(tLObject3) == si3.d(dbaVar.R1));
                        arrayList.add(x5);
                    }
                }
                if (arrayList3.isEmpty() || !cbaVar2.f) {
                    return;
                }
                arrayList.add(kic.p(i6));
                arrayList.add(kic.p(i6));
                arrayList.add(kic.p(i6));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        iba ibaVar = (iba) this.b;
        ArrayList arrayList = (ArrayList) obj;
        x6b x6bVar = ibaVar.P1;
        if (x6bVar == null) {
            return;
        }
        ArrayList arrayList2 = x6bVar.l;
        arrayList.add(kic.F(bm.M(16.0f)));
        if (x6bVar.i && arrayList2.isEmpty()) {
            kic q = kic.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            kic q2 = kic.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            kic q3 = kic.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            kic q4 = kic.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            kic q5 = kic.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            kic q6 = kic.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            kic q7 = kic.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            kic q8 = kic.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            kic q9 = kic.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(ibaVar.O1))) {
                    int i4 = l35.b;
                    kic M = kic.M(l35.class);
                    M.v = 1;
                    M.A = 0;
                    M.H = savedStarGift;
                    M.r = true;
                    M.f = true;
                    M.s = false;
                    HashSet hashSet = ibaVar.Q1;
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
            if (x6bVar.i || !x6bVar.j) {
                while (true) {
                    if (i >= (i2 <= 0 ? 3 : i2)) {
                        break;
                    }
                    i++;
                    kic q10 = kic.q(i, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(kic.F(bm.M(68.0f)));
    }

    private final void e(Object obj, Object obj2) {
        m0b m0bVar = (m0b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LinearLayout linearLayout = m0bVar.P1;
        if (linearLayout != null) {
            arrayList.add(kic.k(linearLayout));
        }
        LinearLayout linearLayout2 = m0bVar.Q1;
        if (linearLayout2 != null) {
            arrayList.add(kic.k(linearLayout2));
        }
    }

    private final void f(Object obj, Object obj2) {
        a1b a1bVar = (a1b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = a1bVar.U1;
        boolean z = a1bVar.l2;
        pf0 pf0Var = a1bVar.X1;
        ArrayList arrayList3 = a1bVar.S1;
        ArrayList arrayList4 = a1bVar.R1;
        pf0 pf0Var2 = a1bVar.W1;
        pf0 pf0Var3 = a1bVar.V1;
        ArrayList arrayList5 = a1bVar.T1;
        if (arrayList5 == null || arrayList4 == null || arrayList3 == null) {
            return;
        }
        arrayList.add(kic.F(bm.M(315.0f)));
        int i = 0;
        pf0Var3.a = 0;
        pf0Var3.b();
        pf0Var2.a = 0;
        pf0Var2.b();
        pf0Var.a = 0;
        pf0Var.b();
        int i2 = a1bVar.a2.s;
        if (i2 == 0) {
            arrayList.add(kic.g(bm.V2(ki6.H(',', z ? "GiftPreviewCountModelsCrafting" : "GiftPreviewCountModels", arrayList5.size()))));
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList5.get(i3);
                i3++;
                arrayList.add(x0b.i(i2, new w0b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(kic.g(bm.V2(ki6.H(',', z ? "GiftPreviewCountModelsCrafting2" : "GiftPreviewCountModels", arrayList5.size()))));
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                arrayList.add(x0b.i(i2, new w0b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
            }
            return;
        }
        if (i2 == 1) {
            arrayList.add(kic.g(bm.V2(ki6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj5 = arrayList4.get(i);
                i++;
                arrayList.add(x0b.i(i2, new w0b((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) pf0Var.b())));
            }
            return;
        }
        if (i2 == 2) {
            arrayList.add(kic.g(bm.V2(ki6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj6 = arrayList3.get(i);
                i++;
                arrayList.add(x0b.i(i2, new w0b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) pf0Var.b())));
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        x8b x8bVar = (x8b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(kic.k(x8bVar.O1));
        arrayList.add(kic.v(ki6.M0(2131743770, null)));
        ArrayList r = g7b.v(x8bVar.a, false).r();
        if (r == null || r.isEmpty()) {
            arrayList.add(kic.p(31));
            arrayList.add(kic.p(31));
            arrayList.add(kic.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < r.size(); i3++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i3);
                if (x8bVar.T1 || !tL_starsGiftOption.extended) {
                    int i4 = i2 + 1;
                    int i5 = y8b.b;
                    kic M = kic.M(y8b.class);
                    M.d = i3;
                    M.A = i2;
                    long j = tL_starsGiftOption.stars;
                    M.C = j;
                    M.m = ki6.H(' ', "StarsCount", (int) j);
                    M.n = tL_starsGiftOption.loadingStorePrice ? null : mj0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    M.H = tL_starsGiftOption;
                    arrayList.add(M);
                    i2 = i4;
                } else {
                    i++;
                }
            }
            boolean z = x8bVar.T1;
            if (!z && i > 0) {
                String M0 = ki6.M0(z ? 2131747487 : 2131747478, null);
                boolean z2 = !x8bVar.T1;
                int i6 = u8b.b;
                kic M2 = kic.M(u8b.class);
                M2.d = -1;
                M2.m = M0;
                M2.f = z2;
                M2.r = true;
                arrayList.add(M2);
            }
        }
        arrayList.add(kic.k(x8bVar.P1));
    }

    private final void h(Object obj, Object obj2) {
        b9b b9bVar = (b9b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        long j = b9bVar.O1;
        ms0 ms0Var = b9bVar.P1;
        arrayList.add(kic.m(ms0Var));
        boolean z = b9bVar.U1;
        if (z) {
            arrayList.add(kic.v(ki6.M0(2131743770, null)));
        }
        ArrayList w = g7b.v(b9bVar.a, false).w();
        if (z) {
            if (w == null || w.isEmpty()) {
                arrayList.add(kic.p(31));
                arrayList.add(kic.p(31));
                arrayList.add(kic.p(31));
            } else {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !b9bVar.W1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(y8b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(kic.k(ms0Var));
                    arrayList.add(kic.v(ki6.M0(2131743770, null)));
                    int i5 = 0;
                    for (int i6 = 0; i6 < w.size(); i6++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i6);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(y8b.i(i6, i3, tL_starsTopupOption2));
                            i5++;
                            i3++;
                        }
                    }
                    if (i5 == 0) {
                        int i7 = 0;
                        while (i7 < w.size()) {
                            arrayList.add(y8b.i(i7, i3, (TL_stars.TL_starsTopupOption) w.get(i7)));
                            i7++;
                            i3++;
                        }
                        boolean z3 = b9bVar.W1;
                        if (!z3 && i2 > 0) {
                            String M0 = ki6.M0(z3 ? 2131747487 : 2131747478, null);
                            boolean z4 = !b9bVar.W1;
                            int i8 = u8b.b;
                            kic M = kic.M(u8b.class);
                            M.d = -1;
                            M.m = M0;
                            M.f = z4;
                            M.r = true;
                            arrayList.add(M);
                        }
                    } else {
                        b9bVar.W1 = true;
                    }
                } else if (i > 0) {
                    boolean z5 = b9bVar.W1;
                    if (!z5 && i2 > 0) {
                        String M02 = ki6.M0(z5 ? 2131747487 : 2131747478, null);
                        boolean z6 = !b9bVar.W1;
                        int i9 = u8b.b;
                        kic M2 = kic.M(u8b.class);
                        M2.d = -1;
                        M2.m = M02;
                        M2.f = z6;
                        M2.r = true;
                        arrayList.add(M2);
                    }
                } else {
                    int i10 = 0;
                    while (i10 < w.size()) {
                        arrayList.add(y8b.i(i10, i3, (TL_stars.TL_starsTopupOption) w.get(i10)));
                        i10++;
                        i3++;
                    }
                }
            }
        }
        arrayList.add(kic.k(b9bVar.Q1));
    }

    @Override // vmc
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
                hbb hbbVar = ((jr8) obj3).P1;
                if (hbbVar != null) {
                    arrayList.add(kic.F(bm.M(12.0f)));
                    arrayList.add(kic.h(0, 0, hbbVar));
                    break;
                }
                break;
            case 1:
                ((y0) obj3).a((TL_stats.TL_statsPollStats) obj);
                break;
            case 2:
                fs8 fs8Var = (fs8) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                String M0 = ki6.M0(2131754261, null);
                kic kicVar = new kic(2);
                kicVar.m = M0;
                kicVar.k = R.raw.bubble;
                arrayList2.add(kicVar);
                kic i3 = kic.i(1, ki6.M0(2131754262, null));
                i3.N(fs8Var.n);
                arrayList2.add(i3);
                arrayList2.add(kic.D(2, null));
                if (fs8Var.n) {
                    arrayList2.add(kic.v(ki6.M0(2131746519, null)));
                    int[] a = uwa.a(new int[]{0, 10, 50, 100, uv7.d3, uv7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) fs8Var.getMessagesController().n4.Q1.f());
                    ld8 ld8Var = new ld8((byte) 9);
                    twa twaVar = new twa();
                    twaVar.c = a;
                    twaVar.d = (byte) 20;
                    twaVar.e = ld8Var;
                    fs8Var.b.d((int) Utilities.k(fs8Var.r, 10000L, 0L), twaVar, new ob7(fs8Var, (byte) 18));
                    arrayList2.add(kic.j(3, fs8Var.b));
                    arrayList2.add(kic.D(4, fs8Var.r > 0 ? fs8Var.b0() : null));
                    TLRPC.Chat M02 = fs8Var.getMessagesController().M0(Long.valueOf(fs8Var.a));
                    if (M02 != null && !TextUtils.isEmpty(bf2.K(M02, false))) {
                        fs8Var.c.setLink(fs8Var.getMessagesController().P2 + "/" + bf2.K(M02, false) + "?direct");
                        arrayList2.add(kic.v(ki6.M0(2131752353, null)));
                        arrayList2.add(kic.j(5, fs8Var.c));
                        break;
                    }
                }
                break;
            case 3:
                js8 js8Var = (js8) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                ArrayList arrayList4 = js8Var.e;
                ArrayList arrayList5 = js8Var.n;
                if (js8Var.d == null) {
                    arrayList3.add(kic.q(-1, 7));
                    arrayList3.add(kic.q(-2, 7));
                    arrayList3.add(kic.q(-3, 7));
                    js8Var.R = false;
                    break;
                } else {
                    boolean isEmpty = TextUtils.isEmpty(js8Var.x);
                    if (isEmpty) {
                        if (!arrayList4.isEmpty()) {
                            arrayList3.add(kic.s(ki6.M0(2131745362, null)));
                        }
                        int size = arrayList4.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj4 = arrayList4.get(i4);
                            i4++;
                            kic kicVar2 = new kic(33);
                            kicVar2.H = (db7) obj4;
                            arrayList3.add(kicVar2);
                        }
                    } else {
                        if (!arrayList5.isEmpty()) {
                            arrayList3.add(kic.s(ki6.M0(2131745363, null)));
                        }
                        int size2 = arrayList5.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj5 = arrayList5.get(i5);
                            i5++;
                            kic kicVar3 = new kic(33);
                            kicVar3.H = (db7) obj5;
                            arrayList3.add(kicVar3);
                        }
                    }
                    if (js8Var.w || ((js8Var.N && !js8Var.O) || (!isEmpty && !arrayList5.isEmpty() && !js8Var.s))) {
                        arrayList3.add(kic.q(js8Var.M * 3, 7));
                        arrayList3.add(kic.q((js8Var.M * 3) + 1, 7));
                        arrayList3.add(kic.q((js8Var.M * 3) + 2, 7));
                    }
                    js8Var.R = arrayList3.isEmpty();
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
                k55 k55Var = profileActivity.j7;
                k55Var.c((Bitmap) obj2);
                em0.d(k55Var, profileActivity.fragmentView);
                profileActivity.k7.d();
                break;
            case 6:
                i39 i39Var = (i39) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                cyb cybVar = i39Var.c;
                opa opaVar = i39Var.a;
                x6b x6bVar = i39Var.e;
                if (x6bVar != null) {
                    if ((!x6bVar.e || x6bVar.g != 783) && x6bVar.l.size() <= 0) {
                        x6b x6bVar2 = i39Var.e;
                        if (x6bVar2.j && !x6bVar2.i) {
                        }
                    }
                    x6b x6bVar3 = i39Var.e;
                    int max = Math.max(1, (x6bVar3 == null || (i = x6bVar3.n) == 0) ? 3 : Math.min(3, i));
                    x6b x6bVar4 = i39Var.e;
                    if (x6bVar4 != null) {
                        ArrayList arrayList7 = x6bVar4.l;
                        int size3 = arrayList7.size();
                        int i6 = 3;
                        int i7 = 0;
                        while (i7 < size3) {
                            Object obj6 = arrayList7.get(i7);
                            i7++;
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj6;
                            boolean z = i39Var.d;
                            int i8 = l35.b;
                            kic M = kic.M(l35.class);
                            M.v = 1;
                            M.A = 0;
                            M.H = savedStarGift;
                            M.r = true;
                            M.f = false;
                            M.s = z;
                            M.h = i39Var.h && (i39Var.e != opaVar.d || savedStarGift.pinned_to_top);
                            arrayList6.add(M);
                            i6--;
                            if (i6 == 0) {
                                i6 = 3;
                            }
                        }
                        x6b x6bVar5 = i39Var.e;
                        if (x6bVar5.i || !x6bVar5.j) {
                            int i9 = 0;
                            while (true) {
                                if (i9 < (i6 <= 0 ? 3 : i6)) {
                                    i9++;
                                    kic q = kic.q(i9, 34);
                                    q.v = 1;
                                    arrayList6.add(q);
                                }
                            }
                        }
                    }
                    if (opaVar.d == i39Var.e) {
                        arrayList6.add(kic.F(bm.M(20.0f)));
                        if (opaVar.c == ilc.h(i39Var.b).e()) {
                            int i10 = gyb.t6;
                            int u0 = gyb.u0(i10, cybVar);
                            String M03 = ki6.M0(2131746313, null);
                            int M2 = bm.M(24.0f);
                            int i11 = j39.b;
                            kic M3 = kic.M(j39.class);
                            M3.m = M03;
                            M3.A = 17;
                            M3.C = u0;
                            M3.B = 14.0f;
                            M3.i = M2;
                            M3.k = 0;
                            M3.r = false;
                            M3.H = cybVar;
                            M3.I = Integer.valueOf(i10);
                            arrayList6.add(M3);
                        }
                        arrayList6.add(kic.F(bm.M(82.0f)));
                    } else if (!arrayList6.isEmpty()) {
                        arrayList6.add(kic.F(bm.M(82.0f)));
                    }
                    if (!arrayList6.isEmpty()) {
                        arrayList6.add(0, kic.F(bm.M(i39Var.J ? 42.0f : 12.0f)));
                    }
                    if (i39Var.f.getSpanCount() != max) {
                        bm.f3(new u29(i39Var, max, c == true ? 1 : 0));
                    }
                    opaVar.s();
                    opaVar.post(new o29(opaVar, (byte) 3));
                    break;
                }
                break;
            case 7:
                a59 a59Var = (a59) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                if (!a59Var.T && !a59Var.S) {
                    a59Var.H = bitmap;
                    a59Var.n.invalidate();
                    a59Var.d();
                    a59Var.F.c(bitmap2);
                    a59Var.h.post(new w49(a59Var, c2 == true ? 1 : 0));
                    break;
                } else {
                    bitmap.recycle();
                    bitmap2.recycle();
                    break;
                }
                break;
            case 8:
                w79 w79Var = (w79) obj3;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                ArrayList arrayList8 = w79Var.e;
                w79Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    w79Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        w79Var.b.serializeToStream(serializedData);
                        oj7.s1(w79Var.a).a4.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                }
                w79Var.d = shareThemeBackdrops != null;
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
                qk9 qk9Var = (qk9) obj3;
                ArrayList arrayList10 = (ArrayList) obj;
                akc akcVar = qk9Var.f;
                rk9 rk9Var = qk9Var.w;
                ArrayList arrayList11 = rk9Var.n1;
                sp0 sp0Var = qk9Var.h;
                if (sp0Var.getMeasuredHeight() <= 0) {
                    sp0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(120.0f), TLObject.FLAG_31));
                }
                kic F = kic.F(sp0Var.getMeasuredHeight());
                F.d = -1;
                F.t = true;
                arrayList10.add(F);
                int measuredHeight = (int) ((sp0Var.getMeasuredHeight() / bm.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = qk9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || qk9Var.c != null || qk9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || qk9Var.c != null) {
                        Context context = qk9Var.getContext();
                        int i13 = gyb.F6;
                        int i14 = rk9.r1;
                        yl5 yl5Var = new yl5(context, i13, 21, 0, 0, false, false, rk9Var.H0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = qk9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            yl5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = qk9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                yl5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        izb.h(gyb.b5, rk9Var.H0, yl5Var);
                        kic k = kic.k(yl5Var);
                        k.d = -2;
                        arrayList10.add(k);
                        measuredHeight += 40;
                    }
                    if (qk9Var.b != null) {
                        for (int i15 = 0; i15 < qk9Var.b.options.size(); i15++) {
                            kic kicVar4 = new kic(30);
                            kicVar4.m = qk9Var.b.options.get(i15).text;
                            kicVar4.k = R.drawable.msg_arrowright;
                            kicVar4.d = i15;
                            arrayList10.add(kicVar4);
                            measuredHeight += 50;
                        }
                    } else if (qk9Var.c != null) {
                        for (int i16 = 0; i16 < qk9Var.c.options.size(); i16++) {
                            kic kicVar5 = new kic(30);
                            kicVar5.m = qk9Var.c.options.get(i16).text;
                            kicVar5.k = R.drawable.msg_arrowright;
                            kicVar5.d = i16;
                            arrayList10.add(kicVar5);
                            measuredHeight += 50;
                        }
                    } else if (qk9Var.d != null) {
                        if (qk9Var.n == null) {
                            Context context2 = qk9Var.getContext();
                            int i17 = rk9.r1;
                            pk9 pk9Var = new pk9(qk9Var, context2, rk9Var.H0);
                            qk9Var.n = pk9Var;
                            pk9Var.setShowLimitWhenNear(100);
                        }
                        qk9Var.n.d.setHint(ki6.M0(qk9Var.d.optional ? 2131745876 : 2131745882, null));
                        kic k2 = kic.k(qk9Var.n);
                        k2.d = -3;
                        arrayList10.add(k2);
                        long j = rk9Var.p1;
                        if (arrayList11 != null && !arrayList11.isEmpty()) {
                            arrayList10.add(kic.E(ki6.M0(arrayList11.size() > 1 ? 2131745878 : 2131745881, null)));
                        } else if (si3.D(j)) {
                            arrayList10.add(kic.E(ki6.M0(2131745877, null)));
                        } else if (bf2.V(oj7.s1(rk9Var.a).M0(Long.valueOf(-j)))) {
                            arrayList10.add(kic.E(ki6.M0(2131745880, null)));
                        } else {
                            arrayList10.add(kic.E(ki6.M0(2131745879, null)));
                        }
                        if (qk9Var.r == null) {
                            o61 o61Var = new o61(rk9Var.H0, qk9Var.getContext(), true);
                            qk9Var.s = o61Var;
                            o61Var.i(ki6.M0(2131745875, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(qk9Var.getContext());
                            qk9Var.r = frameLayout;
                            izb.h(gyb.b5, rk9Var.H0, frameLayout);
                            qk9Var.r.addView(qk9Var.s, l3f.d(-1, 48.0f, uv7.D1, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(qk9Var.getContext());
                            izb.h(gyb.X6, rk9Var.H0, view);
                            qk9Var.r.addView(view, l3f.a(-1.0f, 1.0f / bm.p, 48));
                        }
                        qk9Var.s.setEnabled(qk9Var.d.optional || !TextUtils.isEmpty(qk9Var.n.getText()));
                        qk9Var.s.setOnClickListener(new su8(qk9Var, (byte) 10));
                        kic k3 = kic.k(qk9Var.r);
                        k3.d = -4;
                        arrayList10.add(k3);
                        measuredHeight += uv7.w1;
                    }
                    ((kic) o40.h(1, arrayList10)).j = true;
                    if (rk9Var.k1 && qk9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(qk9Var.getContext());
                        Drawable mutate = qk9Var.getContext().getResources().getDrawable(R.drawable.greydivider).mutate();
                        izb.x(frameLayout2, mutate, gyb.V6, rk9Var.H0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        izb.x(frameLayout2, colorDrawable, gyb.U6, rk9Var.H0, PorterDuff.Mode.SRC_IN);
                        lp2 lp2Var = new lp2(colorDrawable, mutate, 0, 0);
                        lp2Var.x = true;
                        frameLayout2.setBackground(lp2Var);
                        id6 id6Var = new id6(qk9Var.getContext(), null);
                        id6Var.setTextSize(1, 14.0f);
                        id6Var.setText(bm.K2(ki6.M0(2131745873, null), rk9Var.H0, null));
                        izb.X(id6Var, gyb.u6, rk9Var.H0);
                        id6Var.setGravity(17);
                        frameLayout2.addView(id6Var, l3f.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        kic k4 = kic.k(frameLayout2);
                        k4.d = -3;
                        arrayList10.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (akcVar != null) {
                    int i18 = rk9.r1;
                    if (rk9Var.b.getMeasuredHeight() - bm.m < bm.M(measuredHeight)) {
                        akcVar.g3.j1(false);
                        break;
                    } else {
                        Collections.reverse(arrayList10);
                        akcVar.g3.j1(true);
                        break;
                    }
                }
                break;
            case 10:
                km9 km9Var = (km9) obj3;
                ArrayList arrayList12 = (ArrayList) obj;
                am9 am9Var = km9Var.d;
                ArrayList arrayList13 = am9Var.e;
                int size5 = arrayList13.size();
                int i19 = 0;
                while (i19 < size5) {
                    Object obj8 = arrayList13.get(i19);
                    i19++;
                    arrayList12.add(l35.i(0, (TL_stars.TL_starGiftUnique) obj8, false, false, false, true, false));
                }
                if (am9Var.y || !am9Var.z) {
                    kic q2 = kic.q(-1, 34);
                    q2.v = 1;
                    arrayList12.add(q2);
                    kic q3 = kic.q(-2, 34);
                    q3.v = 1;
                    arrayList12.add(q3);
                    kic q4 = kic.q(-3, 34);
                    q4.v = 1;
                    arrayList12.add(q4);
                    if (am9Var.e.isEmpty()) {
                        kic q5 = kic.q(-4, 34);
                        q5.v = 1;
                        arrayList12.add(q5);
                        kic q6 = kic.q(-5, 34);
                        q6.v = 1;
                        arrayList12.add(q6);
                        kic q7 = kic.q(-6, 34);
                        q7.v = 1;
                        arrayList12.add(q7);
                        kic q8 = kic.q(-7, 34);
                        q8.v = 1;
                        arrayList12.add(q8);
                        kic q9 = kic.q(-8, 34);
                        q9.v = 1;
                        arrayList12.add(q9);
                        kic q10 = kic.q(-9, 34);
                        q10.v = 1;
                        arrayList12.add(q10);
                        kic q11 = kic.q(-10, 34);
                        q11.v = 1;
                        arrayList12.add(q11);
                        kic q12 = kic.q(-11, 34);
                        q12.v = 1;
                        arrayList12.add(q12);
                        kic q13 = kic.q(-12, 34);
                        q13.v = 1;
                        arrayList12.add(q13);
                        kic q14 = kic.q(-13, 34);
                        q14.v = 1;
                        arrayList12.add(q14);
                        kic q15 = kic.q(-14, 34);
                        q15.v = 1;
                        arrayList12.add(q15);
                        kic q16 = kic.q(-15, 34);
                        q16.v = 1;
                        arrayList12.add(q16);
                    }
                }
                km9Var.A0(arrayList12.isEmpty() && !am9Var.y);
                break;
            case 11:
                jm9 jm9Var = (jm9) obj3;
                ArrayList arrayList14 = (ArrayList) obj;
                im9 im9Var = jm9Var.P1;
                if (im9Var != null) {
                    x6b x6bVar6 = im9Var.b;
                    am9 am9Var2 = im9Var.c;
                    if (x6bVar6 != null && am9Var2 != null) {
                        int currentTime = ConnectionsManager.getInstance(jm9Var.a).getCurrentTime();
                        arrayList14.add(kic.u(-1, ki6.M0(2131749704, null)));
                        ArrayList arrayList15 = x6bVar6.l;
                        int size6 = arrayList15.size();
                        int i20 = 0;
                        boolean z2 = true;
                        int i21 = 0;
                        while (i21 < size6) {
                            Object obj9 = arrayList15.get(i21);
                            i21++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj9;
                            if (!jm9Var.b2.contains(Long.valueOf(savedStarGift2.gift.id)) && !y18.p(savedStarGift2.gift)) {
                                boolean z3 = savedStarGift2.can_craft_at <= currentTime;
                                kic i22 = l35.i(0, savedStarGift2.gift, false, true, false, false, true);
                                i22.g = z3;
                                arrayList14.add(i22);
                                i20++;
                                z2 = false;
                            }
                        }
                        if (x6bVar6.i || !x6bVar6.j) {
                            int i23 = i20 % 3;
                            int i24 = 6 - i23;
                            for (int i25 = 0; i25 < i24; i25++) {
                                kic q17 = kic.q((i25 - i23) + 1, 35);
                                q17.v = 1;
                                arrayList14.add(q17);
                            }
                        } else if (z2) {
                            arrayList14.add(kic.g(ki6.M0(2131749703, null)));
                        }
                        if (am9Var2.f > 0 || jm9Var.e2) {
                            jm9Var.e2 = true;
                            String M04 = ki6.M0(2131749706, null);
                            kic kicVar6 = new kic(42);
                            kicVar6.d = -2;
                            kicVar6.p = M04;
                            arrayList14.add(kicVar6);
                            HorizontalScrollView horizontalScrollView = jm9Var.Q1;
                            if (horizontalScrollView != null) {
                                arrayList14.add(kic.j(-3, horizontalScrollView));
                            }
                            ArrayList arrayList16 = am9Var2.e;
                            int size7 = arrayList16.size();
                            int i26 = 0;
                            while (i26 < size7) {
                                Object obj10 = arrayList16.get(i26);
                                i26++;
                                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj10;
                                if (!tL_starGiftUnique.my_sale) {
                                    arrayList14.add(l35.i(0, tL_starGiftUnique, false, true, false, true, true));
                                }
                            }
                            if (am9Var2.y || !am9Var2.z) {
                                kic q18 = kic.q(10, 35);
                                q18.v = 1;
                                arrayList14.add(q18);
                                kic q19 = kic.q(11, 35);
                                q19.v = 1;
                                arrayList14.add(q19);
                                kic q20 = kic.q(12, 35);
                                q20.v = 1;
                                arrayList14.add(q20);
                                kic q21 = kic.q(13, 35);
                                q21.v = 1;
                                arrayList14.add(q21);
                                kic q22 = kic.q(14, 35);
                                q22.v = 1;
                                arrayList14.add(q22);
                                kic q23 = kic.q(15, 35);
                                q23.v = 1;
                                arrayList14.add(q23);
                                break;
                            }
                        }
                    }
                }
                break;
            case 12:
                ((ArrayList) obj).add(kic.k(((jk5) obj3).P1));
                break;
            case 13:
                tn9 tn9Var = (tn9) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                arrayList17.add(kic.j(1, tn9Var.R1));
                arrayList17.add(kic.j(3, tn9Var.U1));
                if (tn9Var.Z1 != null) {
                    arrayList17.add(kic.j(2, tn9Var.S1));
                    break;
                }
                break;
            case 14:
                mr9.R3((mr9[]) obj3, (ArrayList) obj, (vjc) obj2);
                break;
            case 15:
                b(obj, obj2);
                break;
            case 16:
                m3a m3aVar = (m3a) obj3;
                m3aVar.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                m3aVar.e = paint;
                Bitmap bitmap3 = m3aVar.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                m3aVar.d = bitmapShader;
                paint.setShader(bitmapShader);
                m3aVar.f = new Matrix();
                k55 k55Var2 = m3aVar.h;
                k55Var2.c((Bitmap) obj2);
                em0.d(k55Var2, m3aVar.s);
                ViewGroup viewGroup = m3aVar.E;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    break;
                }
                break;
            case 17:
                ((ArrayList) obj).add(kic.k(((jk5) obj3).P1));
                break;
            case 18:
                c(obj, obj2);
                break;
            case 19:
                cba cbaVar = (cba) obj3;
                ArrayList arrayList18 = cbaVar.e;
                TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i27 = cbaVar.a;
                ArrayList arrayList19 = cbaVar.d;
                if (tL_error != null) {
                    if (cbaVar.r) {
                        arrayList19.clear();
                        cbaVar.r = false;
                    }
                    cbaVar.h = true;
                    cbaVar.f = false;
                    int size8 = arrayList18.size();
                    while (i2 < size8) {
                        Object obj11 = arrayList18.get(i2);
                        i2++;
                        ((Runnable) obj11).run();
                    }
                    break;
                } else {
                    oj7.s1(i27).k4(channels_channelparticipants.users, false);
                    oj7.s1(i27).d4(channels_channelparticipants.chats, false);
                    if (cbaVar.r) {
                        arrayList19.clear();
                        cbaVar.r = false;
                    }
                    ArrayList<TLRPC.ChannelParticipant> arrayList20 = channels_channelparticipants.participants;
                    int size9 = arrayList20.size();
                    int i28 = 0;
                    while (i28 < size9) {
                        TLRPC.ChannelParticipant channelParticipant = arrayList20.get(i28);
                        i28++;
                        TLObject b2 = oj7.s1(i27).b2(si3.n(channelParticipant.peer));
                        if (b2 != null) {
                            arrayList19.add(b2);
                        }
                    }
                    if (channels_channelparticipants.participants.size() < 30) {
                        cbaVar.h = true;
                    }
                    cbaVar.f = false;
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
                lba lbaVar = (lba) obj3;
                ArrayList arrayList21 = (ArrayList) obj;
                int i29 = lbaVar.S1;
                xfb xfbVar = lbaVar.Q1;
                if (xfbVar != null) {
                    arrayList21.add(kic.F(bm.M(16.0f)));
                    ArrayList arrayList22 = xfbVar.i;
                    int size11 = arrayList22.size();
                    int i30 = i29;
                    int i31 = 0;
                    while (i31 < size11) {
                        Object obj13 = arrayList22.get(i31);
                        i31++;
                        db7 db7Var = (db7) obj13;
                        int i32 = yhb.c;
                        kic M4 = kic.M(yhb.class);
                        M4.v = 1;
                        M4.A = 0;
                        M4.H = db7Var;
                        M4.C = (db7Var == null || (storyItem = db7Var.l) == null) ? -1L : storyItem.id;
                        M4.f = true;
                        M4.w = i29;
                        M4.N(lbaVar.R1.containsKey(Integer.valueOf(db7Var.f1())));
                        M4.v = 1;
                        arrayList21.add(M4);
                        i30--;
                        if (i30 == 0) {
                            i30 = i29;
                        }
                    }
                    if (xfbVar.k() || !xfbVar.r) {
                        while (true) {
                            if (i2 < (i30 <= 0 ? i29 : i30)) {
                                i2++;
                                kic q24 = kic.q(i2, 34);
                                q24.v = 1;
                                arrayList21.add(q24);
                            }
                        }
                    }
                    arrayList21.add(kic.F(bm.M(68.0f)));
                    break;
                }
                break;
            case 22:
                tga tgaVar = (tga) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    tgaVar.getMessagesController().Z3(updates, false);
                    break;
                }
                break;
            case 23:
                ((cla) obj3).c0((ArrayList) obj);
                break;
            case 24:
                e(obj, obj2);
                break;
            case 25:
                f(obj, obj2);
                break;
            case 26:
                ((m9b) obj3).G0((ArrayList) obj, (vjc) obj2);
                break;
            case 27:
                g(obj, obj2);
                break;
            case 28:
                h(obj, obj2);
                break;
            default:
                c9b c9bVar = (c9b) obj3;
                ArrayList arrayList23 = (ArrayList) obj;
                arrayList23.add(kic.v(ki6.M0(2131743770, null)));
                ArrayList w = g7b.v(c9bVar.a, false).w();
                if (w == null || w.isEmpty()) {
                    arrayList23.add(kic.p(31));
                    arrayList23.add(kic.p(31));
                    arrayList23.add(kic.p(31));
                    arrayList23.add(kic.p(31));
                    arrayList23.add(kic.p(31));
                } else {
                    int i33 = 0;
                    int i34 = 1;
                    while (i2 < w.size()) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i2);
                        if (!tL_starsTopupOption.extended || c9bVar.Q1) {
                            arrayList23.add(y8b.i(i2, i34, tL_starsTopupOption));
                            i34++;
                        } else {
                            i33++;
                        }
                        i2++;
                    }
                    boolean z4 = c9bVar.Q1;
                    if (!z4 && i33 > 0) {
                        String M05 = ki6.M0(z4 ? 2131747487 : 2131747478, null);
                        boolean z5 = !c9bVar.Q1;
                        int i35 = u8b.b;
                        kic M5 = kic.M(u8b.class);
                        M5.d = -1;
                        M5.m = M05;
                        M5.f = z5;
                        M5.r = true;
                        arrayList23.add(M5);
                    }
                }
                arrayList23.add(kic.k(c9bVar.O1));
                break;
        }
    }
}
