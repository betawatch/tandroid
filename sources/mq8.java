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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mq8 implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mq8(Object obj, byte b) {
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
        wo9 wo9Var;
        jq9 jq9Var = (jq9) this.b;
        ((Integer) obj).getClass();
        ArrayList arrayList = (ArrayList) obj2;
        ArrayList arrayList2 = jq9Var.u3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj3 = arrayList.get(i2);
            i2++;
            Object obj4 = ((sgc) obj3).H;
            if (obj4 instanceof vl0) {
                arrayList3.add((vl0) obj4);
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
                vl0 vl0Var = (vl0) obj5;
                int indexOf = arrayList2.indexOf(vl0Var);
                if (indexOf < 0) {
                    return;
                }
                int i7 = indexOf + 1;
                if (jq9.A3(vl0Var) && !((TL_iv.pageBlockDetails) vl0Var.b).open) {
                    int T3 = jq9Var.T3(indexOf);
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
                        wo9 wo9Var2 = jq9Var.S3;
                        if (wo9Var2 != null) {
                            wo9Var2.d();
                        }
                        for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                            arrayList2.set(i3 + i10, (vl0) arrayList5.get(i10));
                        }
                        vl0 vl0Var2 = jq9Var.b4;
                        ArrayList arrayList6 = jq9.B4;
                        if (vl0Var2 != null) {
                            ArrayList arrayList7 = vl0Var2.k;
                            int indexOf2 = arrayList2.indexOf(vl0Var2);
                            if (indexOf2 >= 0) {
                                ArrayList arrayList8 = indexOf2 > 0 ? ((vl0) arrayList2.get(indexOf2 - 1)).k : arrayList6;
                                int i11 = indexOf2 + 1;
                                if (i11 < arrayList2.size()) {
                                    arrayList6 = ((vl0) arrayList2.get(i11)).k;
                                }
                                if (arrayList8.size() < arrayList6.size()) {
                                    arrayList8 = arrayList6;
                                }
                                if (!arrayList7.equals(arrayList8)) {
                                    arrayList7.clear();
                                    arrayList7.addAll(arrayList8);
                                    z = true;
                                    boolean A2 = jq9Var.A2();
                                    i = 0;
                                    while (i < arrayList2.size()) {
                                        vl0 vl0Var3 = (vl0) arrayList2.get(i);
                                        if (!vl0Var3.i && !jq9.A3(vl0Var3)) {
                                            vl0 vl0Var4 = i > 0 ? (vl0) arrayList2.get(i - 1) : null;
                                            int max = vl0Var4 != null ? Math.max(0, vl0Var4.c) : 0;
                                            if (jq9.H3(vl0Var3.b)) {
                                                vl0Var3.c = max;
                                                if (max > 0) {
                                                    vl0Var3.d = vl0Var4.d > 0 ? 1 : 0;
                                                    vl0Var3.e = false;
                                                    vl0Var3.f = false;
                                                }
                                            } else {
                                                int i12 = vl0Var3.c;
                                                max++;
                                                if (i12 > max) {
                                                    vl0Var3.c = max;
                                                } else {
                                                    max = i12;
                                                }
                                            }
                                            if (max <= 0) {
                                                vl0Var3.c = 0;
                                                vl0Var3.d = 0;
                                                vl0Var3.e = false;
                                                vl0Var3.f = false;
                                            }
                                        }
                                        i++;
                                    }
                                    jq9Var.A4();
                                    jq9Var.c2();
                                    if (!z || A2) {
                                        jq9Var.h3.O(true);
                                        jq9Var.G4();
                                    } else {
                                        jq9Var.G4();
                                    }
                                    wo9Var = jq9Var.S3;
                                    if (wo9Var == null) {
                                        wo9Var.h();
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        z = false;
                        boolean A22 = jq9Var.A2();
                        i = 0;
                        while (i < arrayList2.size()) {
                        }
                        jq9Var.A4();
                        jq9Var.c2();
                        if (z) {
                        }
                        jq9Var.h3.O(true);
                        jq9Var.G4();
                        wo9Var = jq9Var.S3;
                        if (wo9Var == null) {
                        }
                    }
                }
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        aaa aaaVar = (aaa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        z9a z9aVar = aaaVar.X1;
        z9a z9aVar2 = aaaVar.W1;
        TLRPC.User user = aaaVar.P1;
        z9a z9aVar3 = aaaVar.V1;
        if (z9aVar3 != null) {
            ArrayList arrayList2 = z9aVar3.d;
            if (z9aVar2 != null) {
                ArrayList arrayList3 = z9aVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(njc.h(aaaVar.a).e()));
                arrayList.add(sgc.F(3, bm.M(64.0f)));
                int i = 29;
                if (z9aVar != null && !TextUtils.isEmpty(z9aVar.c.q)) {
                    ArrayList arrayList4 = z9aVar.d;
                    int size = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList4.get(i2);
                        i2++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(gi3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(gi3.d(tLObject)));
                            sgc x = sgc.x(tLObject);
                            x.M(gi3.d(tLObject) == gi3.d(aaaVar.R1));
                            arrayList.add(x);
                        }
                    }
                    if (z9aVar.f) {
                        arrayList.add(sgc.p(29));
                        arrayList.add(sgc.p(29));
                        arrayList.add(sgc.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(sgc.k(aaaVar.U1));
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
                        if (gi3.d((TLObject) obj4) == gi3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(gi3.d(user)))) {
                                arrayList.add(sgc.s(kh6.M0(we2.V(aaaVar.O1) ? 2131752484 : 2131749237, null)));
                                hashSet.add(Long.valueOf(gi3.d(user)));
                                sgc x2 = sgc.x(user);
                                x2.M(gi3.d(user) == gi3.d(aaaVar.R1));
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
                    if (!hashSet.contains(Long.valueOf(gi3.d(tLObject2)))) {
                        if (z) {
                            arrayList.add(sgc.s(kh6.M0(we2.V(aaaVar.O1) ? 2131752484 : 2131749237, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(gi3.d(tLObject2)));
                        sgc x3 = sgc.x(tLObject2);
                        x3.M(gi3.d(tLObject2) == gi3.d(aaaVar.R1));
                        arrayList.add(x3);
                    }
                    i = i5;
                }
                int i6 = i;
                if (z9aVar3.f) {
                    arrayList.add(sgc.p(i6));
                    arrayList.add(sgc.p(i6));
                    arrayList.add(sgc.p(i6));
                }
                if (user == null || hashSet.contains(Long.valueOf(gi3.d(user)))) {
                    z2 = true;
                } else {
                    arrayList.add(sgc.s(kh6.M0(we2.V(aaaVar.O1) ? 2131752247 : 2131749166, null)));
                    hashSet.add(Long.valueOf(gi3.d(user)));
                    sgc x4 = sgc.x(user);
                    x4.M(gi3.d(user) == gi3.d(aaaVar.R1));
                    arrayList.add(x4);
                    z2 = false;
                }
                int size4 = arrayList3.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj6 = arrayList3.get(i7);
                    i7++;
                    TLObject tLObject3 = (TLObject) obj6;
                    if (!hashSet.contains(Long.valueOf(gi3.d(tLObject3)))) {
                        if (z2) {
                            arrayList.add(sgc.s(kh6.M0(we2.V(aaaVar.O1) ? 2131752247 : 2131749166, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(gi3.d(tLObject3)));
                        sgc x5 = sgc.x(tLObject3);
                        x5.M(gi3.d(tLObject3) == gi3.d(aaaVar.R1));
                        arrayList.add(x5);
                    }
                }
                if (arrayList3.isEmpty() || !z9aVar2.f) {
                    return;
                }
                arrayList.add(sgc.p(i6));
                arrayList.add(sgc.p(i6));
                arrayList.add(sgc.p(i6));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        faa faaVar = (faa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        j5b j5bVar = faaVar.P1;
        if (j5bVar == null) {
            return;
        }
        ArrayList arrayList2 = j5bVar.l;
        arrayList.add(sgc.E(bm.M(16.0f)));
        if (j5bVar.i && arrayList2.isEmpty()) {
            sgc q = sgc.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            sgc q2 = sgc.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            sgc q3 = sgc.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            sgc q4 = sgc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            sgc q5 = sgc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            sgc q6 = sgc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            sgc q7 = sgc.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            sgc q8 = sgc.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            sgc q9 = sgc.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(faaVar.O1))) {
                    int i4 = t25.b;
                    sgc L = sgc.L(t25.class);
                    L.v = 1;
                    L.A = 0;
                    L.H = savedStarGift;
                    L.r = true;
                    L.f = true;
                    L.s = false;
                    HashSet hashSet = faaVar.Q1;
                    int i5 = savedStarGift.msg_id;
                    L.M(hashSet.contains(Long.valueOf(i5 == 0 ? savedStarGift.saved_id : i5)));
                    L.v = 1;
                    arrayList.add(L);
                    i2--;
                    if (i2 == 0) {
                        i2 = 3;
                    }
                }
            }
            if (j5bVar.i || !j5bVar.j) {
                while (true) {
                    if (i >= (i2 <= 0 ? 3 : i2)) {
                        break;
                    }
                    i++;
                    sgc q10 = sgc.q(i, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(sgc.E(bm.M(68.0f)));
    }

    private final void e(Object obj, Object obj2) {
        qza qzaVar = (qza) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = qzaVar.U1;
        boolean z = qzaVar.l2;
        of0 of0Var = qzaVar.X1;
        ArrayList arrayList3 = qzaVar.S1;
        ArrayList arrayList4 = qzaVar.R1;
        of0 of0Var2 = qzaVar.W1;
        of0 of0Var3 = qzaVar.V1;
        ArrayList arrayList5 = qzaVar.T1;
        if (arrayList5 == null || arrayList4 == null || arrayList3 == null) {
            return;
        }
        arrayList.add(sgc.E(bm.M(315.0f)));
        int i = 0;
        of0Var3.a = 0;
        of0Var3.b();
        of0Var2.a = 0;
        of0Var2.b();
        of0Var.a = 0;
        of0Var.b();
        int i2 = qzaVar.a2.s;
        if (i2 == 0) {
            arrayList.add(sgc.g(bm.V2(kh6.H(',', z ? "GiftPreviewCountModelsCrafting" : "GiftPreviewCountModels", arrayList5.size()))));
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList5.get(i3);
                i3++;
                arrayList.add(nza.i(i2, new mza((TL_stars.starGiftAttributeBackdrop) of0Var3.b(), (TL_stars.starGiftAttributePattern) of0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(sgc.g(bm.V2(kh6.H(',', z ? "GiftPreviewCountModelsCrafting2" : "GiftPreviewCountModels", arrayList5.size()))));
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                arrayList.add(nza.i(i2, new mza((TL_stars.starGiftAttributeBackdrop) of0Var3.b(), (TL_stars.starGiftAttributePattern) of0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
            }
            return;
        }
        if (i2 == 1) {
            arrayList.add(sgc.g(bm.V2(kh6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj5 = arrayList4.get(i);
                i++;
                arrayList.add(nza.i(i2, new mza((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) of0Var2.b(), (TL_stars.starGiftAttributeModel) of0Var.b())));
            }
            return;
        }
        if (i2 == 2) {
            arrayList.add(sgc.g(bm.V2(kh6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj6 = arrayList3.get(i);
                i++;
                arrayList.add(nza.i(i2, new mza((TL_stars.starGiftAttributeBackdrop) of0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) of0Var.b())));
            }
        }
    }

    private final void f(Object obj, Object obj2) {
        ((y7b) this.b).F0((ArrayList) obj, (bic) obj2);
    }

    private final void g(Object obj, Object obj2) {
        i7b i7bVar = (i7b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(sgc.k(i7bVar.O1));
        arrayList.add(sgc.v(kh6.M0(2131743800, null)));
        ArrayList r = s5b.v(i7bVar.a, false).r();
        if (r == null || r.isEmpty()) {
            arrayList.add(sgc.p(31));
            arrayList.add(sgc.p(31));
            arrayList.add(sgc.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < r.size(); i3++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i3);
                if (i7bVar.T1 || !tL_starsGiftOption.extended) {
                    int i4 = i2 + 1;
                    int i5 = j7b.b;
                    sgc L = sgc.L(j7b.class);
                    L.d = i3;
                    L.A = i2;
                    long j = tL_starsGiftOption.stars;
                    L.C = j;
                    L.m = kh6.H(' ', "StarsCount", (int) j);
                    L.n = tL_starsGiftOption.loadingStorePrice ? null : lj0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    L.H = tL_starsGiftOption;
                    arrayList.add(L);
                    i2 = i4;
                } else {
                    i++;
                }
            }
            boolean z = i7bVar.T1;
            if (!z && i > 0) {
                String M0 = kh6.M0(z ? 2131747511 : 2131747502, null);
                boolean z2 = !i7bVar.T1;
                int i6 = f7b.b;
                sgc L2 = sgc.L(f7b.class);
                L2.d = -1;
                L2.m = M0;
                L2.f = z2;
                L2.r = true;
                arrayList.add(L2);
            }
        }
        arrayList.add(sgc.k(i7bVar.P1));
    }

    private final void h(Object obj, Object obj2) {
        m7b m7bVar = (m7b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        long j = m7bVar.O1;
        ls0 ls0Var = m7bVar.P1;
        arrayList.add(sgc.m(ls0Var));
        boolean z = m7bVar.U1;
        if (z) {
            arrayList.add(sgc.v(kh6.M0(2131743800, null)));
        }
        ArrayList w = s5b.v(m7bVar.a, false).w();
        if (z) {
            if (w == null || w.isEmpty()) {
                arrayList.add(sgc.p(31));
                arrayList.add(sgc.p(31));
                arrayList.add(sgc.p(31));
            } else {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !m7bVar.W1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(j7b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(sgc.k(ls0Var));
                    arrayList.add(sgc.v(kh6.M0(2131743800, null)));
                    int i5 = 0;
                    for (int i6 = 0; i6 < w.size(); i6++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i6);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(j7b.i(i6, i3, tL_starsTopupOption2));
                            i5++;
                            i3++;
                        }
                    }
                    if (i5 == 0) {
                        int i7 = 0;
                        while (i7 < w.size()) {
                            arrayList.add(j7b.i(i7, i3, (TL_stars.TL_starsTopupOption) w.get(i7)));
                            i7++;
                            i3++;
                        }
                        boolean z3 = m7bVar.W1;
                        if (!z3 && i2 > 0) {
                            String M0 = kh6.M0(z3 ? 2131747511 : 2131747502, null);
                            boolean z4 = !m7bVar.W1;
                            int i8 = f7b.b;
                            sgc L = sgc.L(f7b.class);
                            L.d = -1;
                            L.m = M0;
                            L.f = z4;
                            L.r = true;
                            arrayList.add(L);
                        }
                    } else {
                        m7bVar.W1 = true;
                    }
                } else if (i > 0) {
                    boolean z5 = m7bVar.W1;
                    if (!z5 && i2 > 0) {
                        String M02 = kh6.M0(z5 ? 2131747511 : 2131747502, null);
                        boolean z6 = !m7bVar.W1;
                        int i9 = f7b.b;
                        sgc L2 = sgc.L(f7b.class);
                        L2.d = -1;
                        L2.m = M02;
                        L2.f = z6;
                        L2.r = true;
                        arrayList.add(L2);
                    }
                } else {
                    int i10 = 0;
                    while (i10 < w.size()) {
                        arrayList.add(j7b.i(i10, i3, (TL_stars.TL_starsTopupOption) w.get(i10)));
                        i10++;
                        i3++;
                    }
                }
            }
        }
        arrayList.add(sgc.k(m7bVar.Q1));
    }

    @Override // zkc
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
                t9b t9bVar = ((nq8) obj3).P1;
                if (t9bVar != null) {
                    arrayList.add(sgc.E(bm.M(12.0f)));
                    arrayList.add(sgc.h(0, 0, t9bVar));
                    break;
                }
                break;
            case 1:
                ((y0) obj3).a((TL_stats.TL_statsPollStats) obj);
                break;
            case 2:
                jr8 jr8Var = (jr8) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                String M0 = kh6.M0(2131754261, null);
                sgc sgcVar = new sgc(2);
                sgcVar.m = M0;
                sgcVar.k = R.raw.bubble;
                arrayList2.add(sgcVar);
                sgc i3 = sgc.i(1, kh6.M0(2131754262, null));
                i3.M(jr8Var.n);
                arrayList2.add(i3);
                arrayList2.add(sgc.C(2, null));
                if (jr8Var.n) {
                    arrayList2.add(sgc.v(kh6.M0(2131746543, null)));
                    int[] a = mva.a(new int[]{0, 10, 50, 100, dv7.d3, dv7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) jr8Var.getMessagesController().n4.S1.f());
                    mc8 mc8Var = new mc8((byte) 8);
                    lva lvaVar = new lva();
                    lvaVar.c = a;
                    lvaVar.d = (byte) 20;
                    lvaVar.e = mc8Var;
                    jr8Var.b.d((int) Utilities.k(jr8Var.r, 10000L, 0L), lvaVar, new io7(jr8Var, (byte) 16));
                    arrayList2.add(sgc.j(3, jr8Var.b));
                    arrayList2.add(sgc.C(4, jr8Var.r > 0 ? jr8Var.a0() : null));
                    TLRPC.Chat M02 = jr8Var.getMessagesController().M0(Long.valueOf(jr8Var.a));
                    if (M02 != null && !TextUtils.isEmpty(we2.K(M02, false))) {
                        jr8Var.c.setLink(jr8Var.getMessagesController().P2 + "/" + we2.K(M02, false) + "?direct");
                        arrayList2.add(sgc.v(kh6.M0(2131752352, null)));
                        arrayList2.add(sgc.j(5, jr8Var.c));
                        break;
                    }
                }
                break;
            case 3:
                nr8 nr8Var = (nr8) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                ArrayList arrayList4 = nr8Var.e;
                ArrayList arrayList5 = nr8Var.n;
                if (nr8Var.d == null) {
                    arrayList3.add(sgc.q(-1, 7));
                    arrayList3.add(sgc.q(-2, 7));
                    arrayList3.add(sgc.q(-3, 7));
                    nr8Var.R = false;
                    break;
                } else {
                    boolean isEmpty = TextUtils.isEmpty(nr8Var.x);
                    if (isEmpty) {
                        if (!arrayList4.isEmpty()) {
                            arrayList3.add(sgc.s(kh6.M0(2131745386, null)));
                        }
                        int size = arrayList4.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj4 = arrayList4.get(i4);
                            i4++;
                            sgc sgcVar2 = new sgc(33);
                            sgcVar2.H = (pa7) obj4;
                            arrayList3.add(sgcVar2);
                        }
                    } else {
                        if (!arrayList5.isEmpty()) {
                            arrayList3.add(sgc.s(kh6.M0(2131745387, null)));
                        }
                        int size2 = arrayList5.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj5 = arrayList5.get(i5);
                            i5++;
                            sgc sgcVar3 = new sgc(33);
                            sgcVar3.H = (pa7) obj5;
                            arrayList3.add(sgcVar3);
                        }
                    }
                    if (nr8Var.w || ((nr8Var.N && !nr8Var.O) || (!isEmpty && !arrayList5.isEmpty() && !nr8Var.s))) {
                        arrayList3.add(sgc.q(nr8Var.M * 3, 7));
                        arrayList3.add(sgc.q((nr8Var.M * 3) + 1, 7));
                        arrayList3.add(sgc.q((nr8Var.M * 3) + 2, 7));
                    }
                    nr8Var.R = arrayList3.isEmpty();
                    break;
                }
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj3;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                if (passkeys != null) {
                    privacySettingsActivity.e = passkeys.passkeys;
                    privacySettingsActivity.F0(true);
                    break;
                }
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                RectF rectF = ProfileActivity.s7;
                r45 r45Var = profileActivity.j7;
                r45Var.b((Bitmap) obj2);
                dm0.d(r45Var, profileActivity.fragmentView);
                profileActivity.k7.d();
                break;
            case 6:
                k29 k29Var = (k29) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                iwb iwbVar = k29Var.c;
                goa goaVar = k29Var.a;
                j5b j5bVar = k29Var.e;
                if (j5bVar != null) {
                    if ((!j5bVar.e || j5bVar.g != 783) && j5bVar.l.size() <= 0) {
                        j5b j5bVar2 = k29Var.e;
                        if (j5bVar2.j && !j5bVar2.i) {
                        }
                    }
                    j5b j5bVar3 = k29Var.e;
                    int max = Math.max(1, (j5bVar3 == null || (i = j5bVar3.n) == 0) ? 3 : Math.min(3, i));
                    j5b j5bVar4 = k29Var.e;
                    if (j5bVar4 != null) {
                        ArrayList arrayList7 = j5bVar4.l;
                        int size3 = arrayList7.size();
                        int i6 = 3;
                        int i7 = 0;
                        while (i7 < size3) {
                            Object obj6 = arrayList7.get(i7);
                            i7++;
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj6;
                            boolean z = k29Var.d;
                            int i8 = t25.b;
                            sgc L = sgc.L(t25.class);
                            L.v = 1;
                            L.A = 0;
                            L.H = savedStarGift;
                            L.r = true;
                            L.f = false;
                            L.s = z;
                            L.h = k29Var.h && (k29Var.e != goaVar.d || savedStarGift.pinned_to_top);
                            arrayList6.add(L);
                            i6--;
                            if (i6 == 0) {
                                i6 = 3;
                            }
                        }
                        j5b j5bVar5 = k29Var.e;
                        if (j5bVar5.i || !j5bVar5.j) {
                            int i9 = 0;
                            while (true) {
                                if (i9 < (i6 <= 0 ? 3 : i6)) {
                                    i9++;
                                    sgc q = sgc.q(i9, 34);
                                    q.v = 1;
                                    arrayList6.add(q);
                                }
                            }
                        }
                    }
                    if (goaVar.d == k29Var.e) {
                        arrayList6.add(sgc.E(bm.M(20.0f)));
                        if (goaVar.c == njc.h(k29Var.b).e()) {
                            int i10 = nwb.z6;
                            int w0 = nwb.w0(i10, iwbVar);
                            String M03 = kh6.M0(2131746337, null);
                            int M = bm.M(24.0f);
                            int i11 = l29.b;
                            sgc L2 = sgc.L(l29.class);
                            L2.m = M03;
                            L2.A = 17;
                            L2.C = w0;
                            L2.B = 14.0f;
                            L2.i = M;
                            L2.k = 0;
                            L2.r = false;
                            L2.H = iwbVar;
                            L2.I = Integer.valueOf(i10);
                            arrayList6.add(L2);
                        }
                        arrayList6.add(sgc.E(bm.M(82.0f)));
                    } else if (!arrayList6.isEmpty()) {
                        arrayList6.add(sgc.E(bm.M(82.0f)));
                    }
                    if (!arrayList6.isEmpty()) {
                        arrayList6.add(0, sgc.E(bm.M(k29Var.J ? 42.0f : 12.0f)));
                    }
                    if (k29Var.f.getSpanCount() != max) {
                        bm.f3(new w19(k29Var, max, c == true ? 1 : 0));
                    }
                    goaVar.s();
                    goaVar.post(new q19(goaVar, (byte) 3));
                    break;
                }
                break;
            case 7:
                d49 d49Var = (d49) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                if (!d49Var.T && !d49Var.S) {
                    d49Var.H = bitmap;
                    d49Var.n.invalidate();
                    d49Var.d();
                    d49Var.F.b(bitmap2);
                    d49Var.h.post(new z39(d49Var, c2 == true ? 1 : 0));
                    break;
                } else {
                    bitmap.recycle();
                    bitmap2.recycle();
                    break;
                }
                break;
            case 8:
                z69 z69Var = (z69) obj3;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                ArrayList arrayList8 = z69Var.e;
                z69Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    z69Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        z69Var.b.serializeToStream(serializedData);
                        xi7.s1(z69Var.a).a4.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        mf4.g(e, true);
                    }
                }
                z69Var.d = shareThemeBackdrops != null;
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
                sj9 sj9Var = (sj9) obj3;
                ArrayList arrayList10 = (ArrayList) obj;
                gic gicVar = sj9Var.f;
                tj9 tj9Var = sj9Var.w;
                ArrayList arrayList11 = tj9Var.n1;
                rp0 rp0Var = sj9Var.h;
                if (rp0Var.getMeasuredHeight() <= 0) {
                    rp0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(120.0f), TLObject.FLAG_31));
                }
                sgc E = sgc.E(rp0Var.getMeasuredHeight());
                E.d = -1;
                E.t = true;
                arrayList10.add(E);
                int measuredHeight = (int) ((rp0Var.getMeasuredHeight() / bm.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = sj9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || sj9Var.c != null || sj9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || sj9Var.c != null) {
                        Context context = sj9Var.getContext();
                        int i13 = nwb.L6;
                        int i14 = tj9.r1;
                        zk5 zk5Var = new zk5(context, i13, 21, 0, 0, false, false, tj9Var.H0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = sj9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            zk5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = sj9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                zk5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        lxb.h(nwb.h5, tj9Var.H0, zk5Var);
                        sgc k = sgc.k(zk5Var);
                        k.d = -2;
                        arrayList10.add(k);
                        measuredHeight += 40;
                    }
                    if (sj9Var.b != null) {
                        for (int i15 = 0; i15 < sj9Var.b.options.size(); i15++) {
                            sgc sgcVar4 = new sgc(30);
                            sgcVar4.m = sj9Var.b.options.get(i15).text;
                            sgcVar4.k = R.drawable.msg_arrowright;
                            sgcVar4.d = i15;
                            arrayList10.add(sgcVar4);
                            measuredHeight += 50;
                        }
                    } else if (sj9Var.c != null) {
                        for (int i16 = 0; i16 < sj9Var.c.options.size(); i16++) {
                            sgc sgcVar5 = new sgc(30);
                            sgcVar5.m = sj9Var.c.options.get(i16).text;
                            sgcVar5.k = R.drawable.msg_arrowright;
                            sgcVar5.d = i16;
                            arrayList10.add(sgcVar5);
                            measuredHeight += 50;
                        }
                    } else if (sj9Var.d != null) {
                        if (sj9Var.n == null) {
                            Context context2 = sj9Var.getContext();
                            int i17 = tj9.r1;
                            rj9 rj9Var = new rj9(sj9Var, context2, tj9Var.H0);
                            sj9Var.n = rj9Var;
                            rj9Var.setShowLimitWhenNear(100);
                        }
                        sj9Var.n.d.setHint(kh6.M0(sj9Var.d.optional ? 2131745900 : 2131745906, null));
                        sgc k2 = sgc.k(sj9Var.n);
                        k2.d = -3;
                        arrayList10.add(k2);
                        long j = tj9Var.p1;
                        if (arrayList11 != null && !arrayList11.isEmpty()) {
                            arrayList10.add(sgc.D(kh6.M0(arrayList11.size() > 1 ? 2131745902 : 2131745905, null)));
                        } else if (gi3.D(j)) {
                            arrayList10.add(sgc.D(kh6.M0(2131745901, null)));
                        } else if (we2.V(xi7.s1(tj9Var.a).M0(Long.valueOf(-j)))) {
                            arrayList10.add(sgc.D(kh6.M0(2131745904, null)));
                        } else {
                            arrayList10.add(sgc.D(kh6.M0(2131745903, null)));
                        }
                        if (sj9Var.r == null) {
                            l61 l61Var = new l61(tj9Var.H0, sj9Var.getContext(), true);
                            sj9Var.s = l61Var;
                            l61Var.i(kh6.M0(2131745899, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(sj9Var.getContext());
                            sj9Var.r = frameLayout;
                            lxb.h(nwb.h5, tj9Var.H0, frameLayout);
                            sj9Var.r.addView(sj9Var.s, k1f.d(-1, 48.0f, dv7.D1, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(sj9Var.getContext());
                            lxb.h(nwb.d7, tj9Var.H0, view);
                            sj9Var.r.addView(view, k1f.a(-1.0f, 1.0f / bm.p, 48));
                        }
                        sj9Var.s.setEnabled(sj9Var.d.optional || !TextUtils.isEmpty(sj9Var.n.getText()));
                        sj9Var.s.setOnClickListener(new zt8(sj9Var, (byte) 9));
                        sgc k3 = sgc.k(sj9Var.r);
                        k3.d = -4;
                        arrayList10.add(k3);
                        measuredHeight += dv7.w1;
                    }
                    ((sgc) k10.g(1, arrayList10)).j = true;
                    if (tj9Var.k1 && sj9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(sj9Var.getContext());
                        Drawable mutate = sj9Var.getContext().getResources().getDrawable(R.drawable.greydivider).mutate();
                        lxb.x(frameLayout2, mutate, nwb.b7, tj9Var.H0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        lxb.x(frameLayout2, colorDrawable, nwb.a7, tj9Var.H0, PorterDuff.Mode.SRC_IN);
                        zo2 zo2Var = new zo2(colorDrawable, mutate, 0, 0);
                        zo2Var.x = true;
                        frameLayout2.setBackground(zo2Var);
                        ic6 ic6Var = new ic6(sj9Var.getContext(), null);
                        ic6Var.setTextSize(1, 14.0f);
                        ic6Var.setText(bm.K2(kh6.M0(2131745897, null), tj9Var.H0, null));
                        lxb.X(ic6Var, nwb.A6, tj9Var.H0);
                        ic6Var.setGravity(17);
                        frameLayout2.addView(ic6Var, k1f.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        sgc k4 = sgc.k(frameLayout2);
                        k4.d = -3;
                        arrayList10.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (gicVar != null) {
                    int i18 = tj9.r1;
                    if (tj9Var.b.getMeasuredHeight() - bm.m < bm.M(measuredHeight)) {
                        gicVar.g3.j1(false);
                        break;
                    } else {
                        Collections.reverse(arrayList10);
                        gicVar.g3.j1(true);
                        break;
                    }
                }
                break;
            case 10:
                jl9 jl9Var = (jl9) obj3;
                ArrayList arrayList12 = (ArrayList) obj;
                al9 al9Var = jl9Var.d;
                ArrayList arrayList13 = al9Var.e;
                int size5 = arrayList13.size();
                int i19 = 0;
                while (i19 < size5) {
                    Object obj8 = arrayList13.get(i19);
                    i19++;
                    arrayList12.add(t25.i(0, (TL_stars.TL_starGiftUnique) obj8, false, false, false, true, false));
                }
                if (al9Var.z || !al9Var.A) {
                    sgc q2 = sgc.q(-1, 34);
                    q2.v = 1;
                    arrayList12.add(q2);
                    sgc q3 = sgc.q(-2, 34);
                    q3.v = 1;
                    arrayList12.add(q3);
                    sgc q4 = sgc.q(-3, 34);
                    q4.v = 1;
                    arrayList12.add(q4);
                    if (al9Var.e.isEmpty()) {
                        sgc q5 = sgc.q(-4, 34);
                        q5.v = 1;
                        arrayList12.add(q5);
                        sgc q6 = sgc.q(-5, 34);
                        q6.v = 1;
                        arrayList12.add(q6);
                        sgc q7 = sgc.q(-6, 34);
                        q7.v = 1;
                        arrayList12.add(q7);
                        sgc q8 = sgc.q(-7, 34);
                        q8.v = 1;
                        arrayList12.add(q8);
                        sgc q9 = sgc.q(-8, 34);
                        q9.v = 1;
                        arrayList12.add(q9);
                        sgc q10 = sgc.q(-9, 34);
                        q10.v = 1;
                        arrayList12.add(q10);
                        sgc q11 = sgc.q(-10, 34);
                        q11.v = 1;
                        arrayList12.add(q11);
                        sgc q12 = sgc.q(-11, 34);
                        q12.v = 1;
                        arrayList12.add(q12);
                        sgc q13 = sgc.q(-12, 34);
                        q13.v = 1;
                        arrayList12.add(q13);
                        sgc q14 = sgc.q(-13, 34);
                        q14.v = 1;
                        arrayList12.add(q14);
                        sgc q15 = sgc.q(-14, 34);
                        q15.v = 1;
                        arrayList12.add(q15);
                        sgc q16 = sgc.q(-15, 34);
                        q16.v = 1;
                        arrayList12.add(q16);
                    }
                }
                jl9Var.v0(arrayList12.isEmpty() && !al9Var.z);
                break;
            case 11:
                il9 il9Var = (il9) obj3;
                ArrayList arrayList14 = (ArrayList) obj;
                hl9 hl9Var = il9Var.P1;
                if (hl9Var != null) {
                    j5b j5bVar6 = hl9Var.b;
                    al9 al9Var2 = hl9Var.c;
                    if (j5bVar6 != null && al9Var2 != null) {
                        int currentTime = ConnectionsManager.getInstance(il9Var.a).getCurrentTime();
                        arrayList14.add(sgc.u(-1, kh6.M0(2131749710, null)));
                        ArrayList arrayList15 = j5bVar6.l;
                        int size6 = arrayList15.size();
                        boolean z2 = true;
                        int i20 = 0;
                        int i21 = 0;
                        while (i20 < size6) {
                            Object obj9 = arrayList15.get(i20);
                            int i22 = i20 + 1;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj9;
                            if (il9Var.X1.contains(Long.valueOf(savedStarGift2.gift.id)) || b18.o(savedStarGift2.gift)) {
                                i20 = i22;
                            } else {
                                boolean z3 = savedStarGift2.can_craft_at <= currentTime;
                                sgc i23 = t25.i(0, savedStarGift2.gift, false, true, false, false, true);
                                i23.g = z3;
                                arrayList14.add(i23);
                                i21++;
                                i20 = i22;
                                z2 = false;
                            }
                        }
                        if (j5bVar6.i || !j5bVar6.j) {
                            int i24 = i21 % 3;
                            int i25 = 6 - i24;
                            for (int i26 = 0; i26 < i25; i26++) {
                                sgc q17 = sgc.q((i26 - i24) + 1, 35);
                                q17.v = 1;
                                arrayList14.add(q17);
                            }
                        } else if (z2) {
                            arrayList14.add(sgc.g(kh6.M0(2131749709, null)));
                        }
                        if (al9Var2.f > 0 || il9Var.a2) {
                            il9Var.a2 = true;
                            String M04 = kh6.M0(2131749712, null);
                            sgc sgcVar6 = new sgc(42);
                            sgcVar6.d = -2;
                            sgcVar6.p = M04;
                            arrayList14.add(sgcVar6);
                            HorizontalScrollView horizontalScrollView = il9Var.Q1;
                            if (horizontalScrollView != null) {
                                arrayList14.add(sgc.j(-3, horizontalScrollView));
                            }
                            ArrayList arrayList16 = al9Var2.e;
                            int size7 = arrayList16.size();
                            int i27 = 0;
                            while (i27 < size7) {
                                Object obj10 = arrayList16.get(i27);
                                i27++;
                                arrayList14.add(t25.i(0, (TL_stars.TL_starGiftUnique) obj10, false, true, false, true, true));
                            }
                            if (al9Var2.z || !al9Var2.A) {
                                sgc q18 = sgc.q(10, 35);
                                q18.v = 1;
                                arrayList14.add(q18);
                                sgc q19 = sgc.q(11, 35);
                                q19.v = 1;
                                arrayList14.add(q19);
                                sgc q20 = sgc.q(12, 35);
                                q20.v = 1;
                                arrayList14.add(q20);
                                sgc q21 = sgc.q(13, 35);
                                q21.v = 1;
                                arrayList14.add(q21);
                                sgc q22 = sgc.q(14, 35);
                                q22.v = 1;
                                arrayList14.add(q22);
                                sgc q23 = sgc.q(15, 35);
                                q23.v = 1;
                                arrayList14.add(q23);
                                break;
                            }
                        }
                    }
                }
                break;
            case 12:
                ((ArrayList) obj).add(sgc.k(((kj5) obj3).P1));
                break;
            case 13:
                rm9 rm9Var = (rm9) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                arrayList17.add(sgc.j(1, rm9Var.R1));
                arrayList17.add(sgc.j(3, rm9Var.U1));
                if (rm9Var.Z1 != null) {
                    arrayList17.add(sgc.j(2, rm9Var.S1));
                    break;
                }
                break;
            case 14:
                jq9.R3((jq9[]) obj3, (ArrayList) obj, (bic) obj2);
                break;
            case 15:
                b(obj, obj2);
                break;
            case 16:
                j2a j2aVar = (j2a) obj3;
                j2aVar.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                j2aVar.e = paint;
                Bitmap bitmap3 = j2aVar.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                j2aVar.d = bitmapShader;
                paint.setShader(bitmapShader);
                j2aVar.f = new Matrix();
                r45 r45Var2 = j2aVar.h;
                r45Var2.b((Bitmap) obj2);
                dm0.d(r45Var2, j2aVar.s);
                ViewGroup viewGroup = j2aVar.E;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    break;
                }
                break;
            case 17:
                ((ArrayList) obj).add(sgc.k(((kj5) obj3).P1));
                break;
            case 18:
                c(obj, obj2);
                break;
            case 19:
                z9a z9aVar = (z9a) obj3;
                ArrayList arrayList18 = z9aVar.e;
                TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i28 = z9aVar.a;
                ArrayList arrayList19 = z9aVar.d;
                if (tL_error != null) {
                    if (z9aVar.r) {
                        arrayList19.clear();
                        z9aVar.r = false;
                    }
                    z9aVar.h = true;
                    z9aVar.f = false;
                    int size8 = arrayList18.size();
                    while (i2 < size8) {
                        Object obj11 = arrayList18.get(i2);
                        i2++;
                        ((Runnable) obj11).run();
                    }
                    break;
                } else {
                    xi7.s1(i28).k4(channels_channelparticipants.users, false);
                    xi7.s1(i28).d4(channels_channelparticipants.chats, false);
                    if (z9aVar.r) {
                        arrayList19.clear();
                        z9aVar.r = false;
                    }
                    ArrayList<TLRPC.ChannelParticipant> arrayList20 = channels_channelparticipants.participants;
                    int size9 = arrayList20.size();
                    int i29 = 0;
                    while (i29 < size9) {
                        TLRPC.ChannelParticipant channelParticipant = arrayList20.get(i29);
                        i29++;
                        TLObject b2 = xi7.s1(i28).b2(gi3.n(channelParticipant.peer));
                        if (b2 != null) {
                            arrayList19.add(b2);
                        }
                    }
                    if (channels_channelparticipants.participants.size() < 30) {
                        z9aVar.h = true;
                    }
                    z9aVar.f = false;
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
                iaa iaaVar = (iaa) obj3;
                ArrayList arrayList21 = (ArrayList) obj;
                int i30 = iaaVar.S1;
                keb kebVar = iaaVar.Q1;
                if (kebVar != null) {
                    arrayList21.add(sgc.E(bm.M(16.0f)));
                    ArrayList arrayList22 = kebVar.i;
                    int size11 = arrayList22.size();
                    int i31 = i30;
                    int i32 = 0;
                    while (i32 < size11) {
                        Object obj13 = arrayList22.get(i32);
                        i32++;
                        pa7 pa7Var = (pa7) obj13;
                        int i33 = fgb.c;
                        sgc L3 = sgc.L(fgb.class);
                        L3.v = 1;
                        L3.A = 0;
                        L3.H = pa7Var;
                        L3.C = (pa7Var == null || (storyItem = pa7Var.l) == null) ? -1L : storyItem.id;
                        L3.f = true;
                        L3.w = i30;
                        L3.M(iaaVar.R1.containsKey(Integer.valueOf(pa7Var.f1())));
                        L3.v = 1;
                        arrayList21.add(L3);
                        i31--;
                        if (i31 == 0) {
                            i31 = i30;
                        }
                    }
                    if (kebVar.k() || !kebVar.r) {
                        while (true) {
                            if (i2 < (i31 <= 0 ? i30 : i31)) {
                                i2++;
                                sgc q24 = sgc.q(i2, 34);
                                q24.v = 1;
                                arrayList21.add(q24);
                            }
                        }
                    }
                    arrayList21.add(sgc.E(bm.M(68.0f)));
                    break;
                }
                break;
            case 22:
                qfa qfaVar = (qfa) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    qfaVar.getMessagesController().Z3(updates, false);
                    break;
                }
                break;
            case 23:
                ((tja) obj3).b0((ArrayList) obj);
                break;
            case 24:
                cza czaVar = (cza) obj3;
                ArrayList arrayList23 = (ArrayList) obj;
                LinearLayout linearLayout = czaVar.P1;
                if (linearLayout != null) {
                    arrayList23.add(sgc.k(linearLayout));
                }
                LinearLayout linearLayout2 = czaVar.Q1;
                if (linearLayout2 != null) {
                    arrayList23.add(sgc.k(linearLayout2));
                    break;
                }
                break;
            case 25:
                e(obj, obj2);
                break;
            case 26:
                f(obj, obj2);
                break;
            case 27:
                g(obj, obj2);
                break;
            case 28:
                h(obj, obj2);
                break;
            default:
                o7b o7bVar = (o7b) obj3;
                ArrayList arrayList24 = (ArrayList) obj;
                arrayList24.add(sgc.v(kh6.M0(2131743800, null)));
                ArrayList w = s5b.v(o7bVar.a, false).w();
                if (w == null || w.isEmpty()) {
                    arrayList24.add(sgc.p(31));
                    arrayList24.add(sgc.p(31));
                    arrayList24.add(sgc.p(31));
                    arrayList24.add(sgc.p(31));
                    arrayList24.add(sgc.p(31));
                } else {
                    int i34 = 1;
                    int i35 = 0;
                    while (i2 < w.size()) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i2);
                        if (!tL_starsTopupOption.extended || o7bVar.Q1) {
                            arrayList24.add(j7b.i(i2, i34, tL_starsTopupOption));
                            i34++;
                        } else {
                            i35++;
                        }
                        i2++;
                    }
                    boolean z4 = o7bVar.Q1;
                    if (!z4 && i35 > 0) {
                        String M05 = kh6.M0(z4 ? 2131747511 : 2131747502, null);
                        boolean z5 = !o7bVar.Q1;
                        int i36 = f7b.b;
                        sgc L4 = sgc.L(f7b.class);
                        L4.d = -1;
                        L4.m = M05;
                        L4.f = z5;
                        L4.r = true;
                        arrayList24.add(L4);
                    }
                }
                arrayList24.add(sgc.k(o7bVar.O1));
                break;
        }
    }
}
