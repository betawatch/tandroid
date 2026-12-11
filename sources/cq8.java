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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cq8 implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cq8(Object obj, byte b) {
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
        oo9 oo9Var;
        cq9 cq9Var = (cq9) this.b;
        ((Integer) obj).getClass();
        ArrayList arrayList = (ArrayList) obj2;
        ArrayList arrayList2 = cq9Var.u3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj3 = arrayList.get(i2);
            i2++;
            Object obj4 = ((ggc) obj3).H;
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
                if (cq9.A3(wl0Var) && !((TL_iv.pageBlockDetails) wl0Var.b).open) {
                    int T3 = cq9Var.T3(indexOf);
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
                        oo9 oo9Var2 = cq9Var.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.d();
                        }
                        for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                            arrayList2.set(i3 + i10, (wl0) arrayList5.get(i10));
                        }
                        wl0 wl0Var2 = cq9Var.b4;
                        ArrayList arrayList6 = cq9.B4;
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
                                    boolean A2 = cq9Var.A2();
                                    i = 0;
                                    while (i < arrayList2.size()) {
                                        wl0 wl0Var3 = (wl0) arrayList2.get(i);
                                        if (!wl0Var3.i && !cq9.A3(wl0Var3)) {
                                            wl0 wl0Var4 = i > 0 ? (wl0) arrayList2.get(i - 1) : null;
                                            int max = wl0Var4 != null ? Math.max(0, wl0Var4.c) : 0;
                                            if (cq9.H3(wl0Var3.b)) {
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
                                    cq9Var.A4();
                                    cq9Var.c2();
                                    if (!z || A2) {
                                        cq9Var.h3.O(true);
                                        cq9Var.G4();
                                    } else {
                                        cq9Var.G4();
                                    }
                                    oo9Var = cq9Var.S3;
                                    if (oo9Var == null) {
                                        oo9Var.h();
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        z = false;
                        boolean A22 = cq9Var.A2();
                        i = 0;
                        while (i < arrayList2.size()) {
                        }
                        cq9Var.A4();
                        cq9Var.c2();
                        if (z) {
                        }
                        cq9Var.h3.O(true);
                        cq9Var.G4();
                        oo9Var = cq9Var.S3;
                        if (oo9Var == null) {
                        }
                    }
                }
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        s9a s9aVar = (s9a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        r9a r9aVar = s9aVar.X1;
        r9a r9aVar2 = s9aVar.W1;
        TLRPC.User user = s9aVar.P1;
        r9a r9aVar3 = s9aVar.V1;
        if (r9aVar3 != null) {
            ArrayList arrayList2 = r9aVar3.d;
            if (r9aVar2 != null) {
                ArrayList arrayList3 = r9aVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(djc.h(s9aVar.a).e()));
                arrayList.add(ggc.F(3, am.M(64.0f)));
                int i = 29;
                if (r9aVar != null && !TextUtils.isEmpty(r9aVar.c.q)) {
                    ArrayList arrayList4 = r9aVar.d;
                    int size = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList4.get(i2);
                        i2++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(fi3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(fi3.d(tLObject)));
                            ggc x = ggc.x(tLObject);
                            x.M(fi3.d(tLObject) == fi3.d(s9aVar.R1));
                            arrayList.add(x);
                        }
                    }
                    if (r9aVar.f) {
                        arrayList.add(ggc.p(29));
                        arrayList.add(ggc.p(29));
                        arrayList.add(ggc.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(ggc.k(s9aVar.U1));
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
                        if (fi3.d((TLObject) obj4) == fi3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(fi3.d(user)))) {
                                arrayList.add(ggc.s(jh6.M0(ve2.V(s9aVar.O1) ? 2131752485 : 2131749229, null)));
                                hashSet.add(Long.valueOf(fi3.d(user)));
                                ggc x2 = ggc.x(user);
                                x2.M(fi3.d(user) == fi3.d(s9aVar.R1));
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
                    if (!hashSet.contains(Long.valueOf(fi3.d(tLObject2)))) {
                        if (z) {
                            arrayList.add(ggc.s(jh6.M0(ve2.V(s9aVar.O1) ? 2131752485 : 2131749229, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(fi3.d(tLObject2)));
                        ggc x3 = ggc.x(tLObject2);
                        x3.M(fi3.d(tLObject2) == fi3.d(s9aVar.R1));
                        arrayList.add(x3);
                    }
                    i = i5;
                }
                int i6 = i;
                if (r9aVar3.f) {
                    arrayList.add(ggc.p(i6));
                    arrayList.add(ggc.p(i6));
                    arrayList.add(ggc.p(i6));
                }
                if (user == null || hashSet.contains(Long.valueOf(fi3.d(user)))) {
                    z2 = true;
                } else {
                    arrayList.add(ggc.s(jh6.M0(ve2.V(s9aVar.O1) ? 2131752248 : 2131749158, null)));
                    hashSet.add(Long.valueOf(fi3.d(user)));
                    ggc x4 = ggc.x(user);
                    x4.M(fi3.d(user) == fi3.d(s9aVar.R1));
                    arrayList.add(x4);
                    z2 = false;
                }
                int size4 = arrayList3.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj6 = arrayList3.get(i7);
                    i7++;
                    TLObject tLObject3 = (TLObject) obj6;
                    if (!hashSet.contains(Long.valueOf(fi3.d(tLObject3)))) {
                        if (z2) {
                            arrayList.add(ggc.s(jh6.M0(ve2.V(s9aVar.O1) ? 2131752248 : 2131749158, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(fi3.d(tLObject3)));
                        ggc x5 = ggc.x(tLObject3);
                        x5.M(fi3.d(tLObject3) == fi3.d(s9aVar.R1));
                        arrayList.add(x5);
                    }
                }
                if (arrayList3.isEmpty() || !r9aVar2.f) {
                    return;
                }
                arrayList.add(ggc.p(i6));
                arrayList.add(ggc.p(i6));
                arrayList.add(ggc.p(i6));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        x9a x9aVar = (x9a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        f5b f5bVar = x9aVar.P1;
        if (f5bVar == null) {
            return;
        }
        ArrayList arrayList2 = f5bVar.l;
        arrayList.add(ggc.E(am.M(16.0f)));
        if (f5bVar.i && arrayList2.isEmpty()) {
            ggc q = ggc.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            ggc q2 = ggc.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            ggc q3 = ggc.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            ggc q4 = ggc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            ggc q5 = ggc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            ggc q6 = ggc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            ggc q7 = ggc.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            ggc q8 = ggc.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            ggc q9 = ggc.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(x9aVar.O1))) {
                    int i4 = t25.b;
                    ggc L = ggc.L(t25.class);
                    L.v = 1;
                    L.A = 0;
                    L.H = savedStarGift;
                    L.r = true;
                    L.f = true;
                    L.s = false;
                    HashSet hashSet = x9aVar.Q1;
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
            if (f5bVar.i || !f5bVar.j) {
                while (true) {
                    if (i >= (i2 <= 0 ? 3 : i2)) {
                        break;
                    }
                    i++;
                    ggc q10 = ggc.q(i, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(ggc.E(am.M(68.0f)));
    }

    private final void e(Object obj, Object obj2) {
        kza kzaVar = (kza) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = kzaVar.U1;
        boolean z = kzaVar.l2;
        of0 of0Var = kzaVar.X1;
        ArrayList arrayList3 = kzaVar.S1;
        ArrayList arrayList4 = kzaVar.R1;
        of0 of0Var2 = kzaVar.W1;
        of0 of0Var3 = kzaVar.V1;
        ArrayList arrayList5 = kzaVar.T1;
        if (arrayList5 == null || arrayList4 == null || arrayList3 == null) {
            return;
        }
        arrayList.add(ggc.E(am.M(315.0f)));
        int i = 0;
        of0Var3.a = 0;
        of0Var3.b();
        of0Var2.a = 0;
        of0Var2.b();
        of0Var.a = 0;
        of0Var.b();
        int i2 = kzaVar.a2.s;
        if (i2 == 0) {
            arrayList.add(ggc.g(am.V2(jh6.H(',', z ? "GiftPreviewCountModelsCrafting" : "GiftPreviewCountModels", arrayList5.size()))));
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList5.get(i3);
                i3++;
                arrayList.add(hza.i(i2, new gza((TL_stars.starGiftAttributeBackdrop) of0Var3.b(), (TL_stars.starGiftAttributePattern) of0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(ggc.g(am.V2(jh6.H(',', z ? "GiftPreviewCountModelsCrafting2" : "GiftPreviewCountModels", arrayList5.size()))));
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                arrayList.add(hza.i(i2, new gza((TL_stars.starGiftAttributeBackdrop) of0Var3.b(), (TL_stars.starGiftAttributePattern) of0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
            }
            return;
        }
        if (i2 == 1) {
            arrayList.add(ggc.g(am.V2(jh6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj5 = arrayList4.get(i);
                i++;
                arrayList.add(hza.i(i2, new gza((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) of0Var2.b(), (TL_stars.starGiftAttributeModel) of0Var.b())));
            }
            return;
        }
        if (i2 == 2) {
            arrayList.add(ggc.g(am.V2(jh6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj6 = arrayList3.get(i);
                i++;
                arrayList.add(hza.i(i2, new gza((TL_stars.starGiftAttributeBackdrop) of0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) of0Var.b())));
            }
        }
    }

    private final void f(Object obj, Object obj2) {
        ((t7b) this.b).G0((ArrayList) obj, (rhc) obj2);
    }

    private final void g(Object obj, Object obj2) {
        e7b e7bVar = (e7b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(ggc.k(e7bVar.O1));
        arrayList.add(ggc.v(jh6.M0(2131743786, null)));
        ArrayList r = o5b.v(e7bVar.a, false).r();
        if (r == null || r.isEmpty()) {
            arrayList.add(ggc.p(31));
            arrayList.add(ggc.p(31));
            arrayList.add(ggc.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < r.size(); i3++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i3);
                if (e7bVar.T1 || !tL_starsGiftOption.extended) {
                    int i4 = i2 + 1;
                    int i5 = f7b.b;
                    ggc L = ggc.L(f7b.class);
                    L.d = i3;
                    L.A = i2;
                    long j = tL_starsGiftOption.stars;
                    L.C = j;
                    L.m = jh6.H(' ', "StarsCount", (int) j);
                    L.n = tL_starsGiftOption.loadingStorePrice ? null : mj0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    L.H = tL_starsGiftOption;
                    arrayList.add(L);
                    i2 = i4;
                } else {
                    i++;
                }
            }
            boolean z = e7bVar.T1;
            if (!z && i > 0) {
                String M0 = jh6.M0(z ? 2131747503 : 2131747494, null);
                boolean z2 = !e7bVar.T1;
                int i6 = b7b.b;
                ggc L2 = ggc.L(b7b.class);
                L2.d = -1;
                L2.m = M0;
                L2.f = z2;
                L2.r = true;
                arrayList.add(L2);
            }
        }
        arrayList.add(ggc.k(e7bVar.P1));
    }

    private final void h(Object obj, Object obj2) {
        i7b i7bVar = (i7b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        long j = i7bVar.O1;
        ms0 ms0Var = i7bVar.P1;
        arrayList.add(ggc.m(ms0Var));
        boolean z = i7bVar.U1;
        if (z) {
            arrayList.add(ggc.v(jh6.M0(2131743786, null)));
        }
        ArrayList w = o5b.v(i7bVar.a, false).w();
        if (z) {
            if (w == null || w.isEmpty()) {
                arrayList.add(ggc.p(31));
                arrayList.add(ggc.p(31));
                arrayList.add(ggc.p(31));
            } else {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !i7bVar.W1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(f7b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(ggc.k(ms0Var));
                    arrayList.add(ggc.v(jh6.M0(2131743786, null)));
                    int i5 = 0;
                    for (int i6 = 0; i6 < w.size(); i6++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i6);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(f7b.i(i6, i3, tL_starsTopupOption2));
                            i5++;
                            i3++;
                        }
                    }
                    if (i5 == 0) {
                        int i7 = 0;
                        while (i7 < w.size()) {
                            arrayList.add(f7b.i(i7, i3, (TL_stars.TL_starsTopupOption) w.get(i7)));
                            i7++;
                            i3++;
                        }
                        boolean z3 = i7bVar.W1;
                        if (!z3 && i2 > 0) {
                            String M0 = jh6.M0(z3 ? 2131747503 : 2131747494, null);
                            boolean z4 = !i7bVar.W1;
                            int i8 = b7b.b;
                            ggc L = ggc.L(b7b.class);
                            L.d = -1;
                            L.m = M0;
                            L.f = z4;
                            L.r = true;
                            arrayList.add(L);
                        }
                    } else {
                        i7bVar.W1 = true;
                    }
                } else if (i > 0) {
                    boolean z5 = i7bVar.W1;
                    if (!z5 && i2 > 0) {
                        String M02 = jh6.M0(z5 ? 2131747503 : 2131747494, null);
                        boolean z6 = !i7bVar.W1;
                        int i9 = b7b.b;
                        ggc L2 = ggc.L(b7b.class);
                        L2.d = -1;
                        L2.m = M02;
                        L2.f = z6;
                        L2.r = true;
                        arrayList.add(L2);
                    }
                } else {
                    int i10 = 0;
                    while (i10 < w.size()) {
                        arrayList.add(f7b.i(i10, i3, (TL_stars.TL_starsTopupOption) w.get(i10)));
                        i10++;
                        i3++;
                    }
                }
            }
        }
        arrayList.add(ggc.k(i7bVar.Q1));
    }

    @Override // qkc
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
                o9b o9bVar = ((dq8) obj3).P1;
                if (o9bVar != null) {
                    arrayList.add(ggc.E(am.M(12.0f)));
                    arrayList.add(ggc.h(0, 0, o9bVar));
                    break;
                }
                break;
            case 1:
                ((y0) obj3).a((TL_stats.TL_statsPollStats) obj);
                break;
            case 2:
                zq8 zq8Var = (zq8) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                String M0 = jh6.M0(2131754261, null);
                ggc ggcVar = new ggc(2);
                ggcVar.m = M0;
                ggcVar.k = R.raw.bubble;
                arrayList2.add(ggcVar);
                ggc i3 = ggc.i(1, jh6.M0(2131754262, null));
                i3.M(zq8Var.n);
                arrayList2.add(i3);
                arrayList2.add(ggc.C(2, null));
                if (zq8Var.n) {
                    arrayList2.add(ggc.v(jh6.M0(2131746535, null)));
                    int[] a = gva.a(new int[]{0, 10, 50, 100, ru7.d3, ru7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) zq8Var.getMessagesController().n4.R1.f());
                    dc8 dc8Var = new dc8((byte) 8);
                    fva fvaVar = new fva();
                    fvaVar.c = a;
                    fvaVar.d = (byte) 20;
                    fvaVar.e = dc8Var;
                    zq8Var.b.d((int) Utilities.k(zq8Var.r, 10000L, 0L), fvaVar, new vn7(zq8Var, (byte) 16));
                    arrayList2.add(ggc.j(3, zq8Var.b));
                    arrayList2.add(ggc.C(4, zq8Var.r > 0 ? zq8Var.b0() : null));
                    TLRPC.Chat M02 = zq8Var.getMessagesController().M0(Long.valueOf(zq8Var.a));
                    if (M02 != null && !TextUtils.isEmpty(ve2.K(M02, false))) {
                        zq8Var.c.setLink(zq8Var.getMessagesController().P2 + "/" + ve2.K(M02, false) + "?direct");
                        arrayList2.add(ggc.v(jh6.M0(2131752353, null)));
                        arrayList2.add(ggc.j(5, zq8Var.c));
                        break;
                    }
                }
                break;
            case 3:
                dr8 dr8Var = (dr8) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                ArrayList arrayList4 = dr8Var.e;
                ArrayList arrayList5 = dr8Var.n;
                if (dr8Var.d == null) {
                    arrayList3.add(ggc.q(-1, 7));
                    arrayList3.add(ggc.q(-2, 7));
                    arrayList3.add(ggc.q(-3, 7));
                    dr8Var.R = false;
                    break;
                } else {
                    boolean isEmpty = TextUtils.isEmpty(dr8Var.x);
                    if (isEmpty) {
                        if (!arrayList4.isEmpty()) {
                            arrayList3.add(ggc.s(jh6.M0(2131745378, null)));
                        }
                        int size = arrayList4.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj4 = arrayList4.get(i4);
                            i4++;
                            ggc ggcVar2 = new ggc(33);
                            ggcVar2.H = (ca7) obj4;
                            arrayList3.add(ggcVar2);
                        }
                    } else {
                        if (!arrayList5.isEmpty()) {
                            arrayList3.add(ggc.s(jh6.M0(2131745379, null)));
                        }
                        int size2 = arrayList5.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj5 = arrayList5.get(i5);
                            i5++;
                            ggc ggcVar3 = new ggc(33);
                            ggcVar3.H = (ca7) obj5;
                            arrayList3.add(ggcVar3);
                        }
                    }
                    if (dr8Var.w || ((dr8Var.N && !dr8Var.O) || (!isEmpty && !arrayList5.isEmpty() && !dr8Var.s))) {
                        arrayList3.add(ggc.q(dr8Var.M * 3, 7));
                        arrayList3.add(ggc.q((dr8Var.M * 3) + 1, 7));
                        arrayList3.add(ggc.q((dr8Var.M * 3) + 2, 7));
                    }
                    dr8Var.R = arrayList3.isEmpty();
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
                r45 r45Var = profileActivity.j7;
                r45Var.b((Bitmap) obj2);
                em0.d(r45Var, profileActivity.fragmentView);
                profileActivity.k7.d();
                break;
            case 6:
                z19 z19Var = (z19) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                ewb ewbVar = z19Var.c;
                aoa aoaVar = z19Var.a;
                f5b f5bVar = z19Var.e;
                if (f5bVar != null) {
                    if ((!f5bVar.e || f5bVar.g != 783) && f5bVar.l.size() <= 0) {
                        f5b f5bVar2 = z19Var.e;
                        if (f5bVar2.j && !f5bVar2.i) {
                        }
                    }
                    f5b f5bVar3 = z19Var.e;
                    int max = Math.max(1, (f5bVar3 == null || (i = f5bVar3.n) == 0) ? 3 : Math.min(3, i));
                    f5b f5bVar4 = z19Var.e;
                    if (f5bVar4 != null) {
                        ArrayList arrayList7 = f5bVar4.l;
                        int size3 = arrayList7.size();
                        int i6 = 3;
                        int i7 = 0;
                        while (i7 < size3) {
                            Object obj6 = arrayList7.get(i7);
                            i7++;
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj6;
                            boolean z = z19Var.d;
                            int i8 = t25.b;
                            ggc L = ggc.L(t25.class);
                            L.v = 1;
                            L.A = 0;
                            L.H = savedStarGift;
                            L.r = true;
                            L.f = false;
                            L.s = z;
                            L.h = z19Var.h && (z19Var.e != aoaVar.d || savedStarGift.pinned_to_top);
                            arrayList6.add(L);
                            i6--;
                            if (i6 == 0) {
                                i6 = 3;
                            }
                        }
                        f5b f5bVar5 = z19Var.e;
                        if (f5bVar5.i || !f5bVar5.j) {
                            int i9 = 0;
                            while (true) {
                                if (i9 < (i6 <= 0 ? 3 : i6)) {
                                    i9++;
                                    ggc q = ggc.q(i9, 34);
                                    q.v = 1;
                                    arrayList6.add(q);
                                }
                            }
                        }
                    }
                    if (aoaVar.d == z19Var.e) {
                        arrayList6.add(ggc.E(am.M(20.0f)));
                        if (aoaVar.c == djc.h(z19Var.b).e()) {
                            int i10 = jwb.z6;
                            int w0 = jwb.w0(i10, ewbVar);
                            String M03 = jh6.M0(2131746329, null);
                            int M = am.M(24.0f);
                            int i11 = a29.b;
                            ggc L2 = ggc.L(a29.class);
                            L2.m = M03;
                            L2.A = 17;
                            L2.C = w0;
                            L2.B = 14.0f;
                            L2.i = M;
                            L2.k = 0;
                            L2.r = false;
                            L2.H = ewbVar;
                            L2.I = Integer.valueOf(i10);
                            arrayList6.add(L2);
                        }
                        arrayList6.add(ggc.E(am.M(82.0f)));
                    } else if (!arrayList6.isEmpty()) {
                        arrayList6.add(ggc.E(am.M(82.0f)));
                    }
                    if (!arrayList6.isEmpty()) {
                        arrayList6.add(0, ggc.E(am.M(z19Var.J ? 42.0f : 12.0f)));
                    }
                    if (z19Var.f.getSpanCount() != max) {
                        am.f3(new l19(z19Var, max, c == true ? 1 : 0));
                    }
                    aoaVar.s();
                    aoaVar.post(new f19(aoaVar, (byte) 3));
                    break;
                }
                break;
            case 7:
                s39 s39Var = (s39) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                if (!s39Var.T && !s39Var.S) {
                    s39Var.H = bitmap;
                    s39Var.n.invalidate();
                    s39Var.d();
                    s39Var.F.b(bitmap2);
                    s39Var.h.post(new o39(s39Var, c2 == true ? 1 : 0));
                    break;
                } else {
                    bitmap.recycle();
                    bitmap2.recycle();
                    break;
                }
                break;
            case 8:
                p69 p69Var = (p69) obj3;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                ArrayList arrayList8 = p69Var.e;
                p69Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    p69Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        p69Var.b.serializeToStream(serializedData);
                        li7.s1(p69Var.a).a4.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        lf4.g(e, true);
                    }
                }
                p69Var.d = shareThemeBackdrops != null;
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
                jj9 jj9Var = (jj9) obj3;
                ArrayList arrayList10 = (ArrayList) obj;
                whc whcVar = jj9Var.f;
                kj9 kj9Var = jj9Var.w;
                ArrayList arrayList11 = kj9Var.n1;
                sp0 sp0Var = jj9Var.h;
                if (sp0Var.getMeasuredHeight() <= 0) {
                    sp0Var.measure(View.MeasureSpec.makeMeasureSpec(am.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(120.0f), TLObject.FLAG_31));
                }
                ggc E = ggc.E(sp0Var.getMeasuredHeight());
                E.d = -1;
                E.t = true;
                arrayList10.add(E);
                int measuredHeight = (int) ((sp0Var.getMeasuredHeight() / am.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = jj9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || jj9Var.c != null || jj9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || jj9Var.c != null) {
                        Context context = jj9Var.getContext();
                        int i13 = jwb.L6;
                        int i14 = kj9.r1;
                        yk5 yk5Var = new yk5(context, i13, 21, 0, 0, false, false, kj9Var.H0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = jj9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            yk5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = jj9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                yk5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        hxb.h(jwb.h5, kj9Var.H0, yk5Var);
                        ggc k = ggc.k(yk5Var);
                        k.d = -2;
                        arrayList10.add(k);
                        measuredHeight += 40;
                    }
                    if (jj9Var.b != null) {
                        for (int i15 = 0; i15 < jj9Var.b.options.size(); i15++) {
                            ggc ggcVar4 = new ggc(30);
                            ggcVar4.m = jj9Var.b.options.get(i15).text;
                            ggcVar4.k = R.drawable.msg_arrowright;
                            ggcVar4.d = i15;
                            arrayList10.add(ggcVar4);
                            measuredHeight += 50;
                        }
                    } else if (jj9Var.c != null) {
                        for (int i16 = 0; i16 < jj9Var.c.options.size(); i16++) {
                            ggc ggcVar5 = new ggc(30);
                            ggcVar5.m = jj9Var.c.options.get(i16).text;
                            ggcVar5.k = R.drawable.msg_arrowright;
                            ggcVar5.d = i16;
                            arrayList10.add(ggcVar5);
                            measuredHeight += 50;
                        }
                    } else if (jj9Var.d != null) {
                        if (jj9Var.n == null) {
                            Context context2 = jj9Var.getContext();
                            int i17 = kj9.r1;
                            ij9 ij9Var = new ij9(jj9Var, context2, kj9Var.H0);
                            jj9Var.n = ij9Var;
                            ij9Var.setShowLimitWhenNear(100);
                        }
                        jj9Var.n.d.setHint(jh6.M0(jj9Var.d.optional ? 2131745892 : 2131745898, null));
                        ggc k2 = ggc.k(jj9Var.n);
                        k2.d = -3;
                        arrayList10.add(k2);
                        long j = kj9Var.p1;
                        if (arrayList11 != null && !arrayList11.isEmpty()) {
                            arrayList10.add(ggc.D(jh6.M0(arrayList11.size() > 1 ? 2131745894 : 2131745897, null)));
                        } else if (fi3.D(j)) {
                            arrayList10.add(ggc.D(jh6.M0(2131745893, null)));
                        } else if (ve2.V(li7.s1(kj9Var.a).M0(Long.valueOf(-j)))) {
                            arrayList10.add(ggc.D(jh6.M0(2131745896, null)));
                        } else {
                            arrayList10.add(ggc.D(jh6.M0(2131745895, null)));
                        }
                        if (jj9Var.r == null) {
                            l61 l61Var = new l61(kj9Var.H0, jj9Var.getContext(), true);
                            jj9Var.s = l61Var;
                            l61Var.i(jh6.M0(2131745891, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(jj9Var.getContext());
                            jj9Var.r = frameLayout;
                            hxb.h(jwb.h5, kj9Var.H0, frameLayout);
                            jj9Var.r.addView(jj9Var.s, b1f.d(-1, 48.0f, ru7.D1, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(jj9Var.getContext());
                            hxb.h(jwb.d7, kj9Var.H0, view);
                            jj9Var.r.addView(view, b1f.a(-1.0f, 1.0f / am.p, 48));
                        }
                        jj9Var.s.setEnabled(jj9Var.d.optional || !TextUtils.isEmpty(jj9Var.n.getText()));
                        jj9Var.s.setOnClickListener(new mt8(jj9Var, (byte) 10));
                        ggc k3 = ggc.k(jj9Var.r);
                        k3.d = -4;
                        arrayList10.add(k3);
                        measuredHeight += ru7.w1;
                    }
                    ((ggc) j10.g(1, arrayList10)).j = true;
                    if (kj9Var.k1 && jj9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(jj9Var.getContext());
                        Drawable mutate = jj9Var.getContext().getResources().getDrawable(R.drawable.greydivider).mutate();
                        hxb.x(frameLayout2, mutate, jwb.b7, kj9Var.H0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        hxb.x(frameLayout2, colorDrawable, jwb.a7, kj9Var.H0, PorterDuff.Mode.SRC_IN);
                        zo2 zo2Var = new zo2(colorDrawable, mutate, 0, 0);
                        zo2Var.x = true;
                        frameLayout2.setBackground(zo2Var);
                        hc6 hc6Var = new hc6(jj9Var.getContext(), null);
                        hc6Var.setTextSize(1, 14.0f);
                        hc6Var.setText(am.K2(jh6.M0(2131745889, null), kj9Var.H0, null));
                        hxb.X(hc6Var, jwb.A6, kj9Var.H0);
                        hc6Var.setGravity(17);
                        frameLayout2.addView(hc6Var, b1f.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        ggc k4 = ggc.k(frameLayout2);
                        k4.d = -3;
                        arrayList10.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (whcVar != null) {
                    int i18 = kj9.r1;
                    if (kj9Var.b.getMeasuredHeight() - am.m < am.M(measuredHeight)) {
                        whcVar.g3.j1(false);
                        break;
                    } else {
                        Collections.reverse(arrayList10);
                        whcVar.g3.j1(true);
                        break;
                    }
                }
                break;
            case 10:
                bl9 bl9Var = (bl9) obj3;
                ArrayList arrayList12 = (ArrayList) obj;
                sk9 sk9Var = bl9Var.d;
                ArrayList arrayList13 = sk9Var.e;
                int size5 = arrayList13.size();
                int i19 = 0;
                while (i19 < size5) {
                    Object obj8 = arrayList13.get(i19);
                    i19++;
                    arrayList12.add(t25.i(0, (TL_stars.TL_starGiftUnique) obj8, false, false, false, true, false));
                }
                if (sk9Var.y || !sk9Var.z) {
                    ggc q2 = ggc.q(-1, 34);
                    q2.v = 1;
                    arrayList12.add(q2);
                    ggc q3 = ggc.q(-2, 34);
                    q3.v = 1;
                    arrayList12.add(q3);
                    ggc q4 = ggc.q(-3, 34);
                    q4.v = 1;
                    arrayList12.add(q4);
                    if (sk9Var.e.isEmpty()) {
                        ggc q5 = ggc.q(-4, 34);
                        q5.v = 1;
                        arrayList12.add(q5);
                        ggc q6 = ggc.q(-5, 34);
                        q6.v = 1;
                        arrayList12.add(q6);
                        ggc q7 = ggc.q(-6, 34);
                        q7.v = 1;
                        arrayList12.add(q7);
                        ggc q8 = ggc.q(-7, 34);
                        q8.v = 1;
                        arrayList12.add(q8);
                        ggc q9 = ggc.q(-8, 34);
                        q9.v = 1;
                        arrayList12.add(q9);
                        ggc q10 = ggc.q(-9, 34);
                        q10.v = 1;
                        arrayList12.add(q10);
                        ggc q11 = ggc.q(-10, 34);
                        q11.v = 1;
                        arrayList12.add(q11);
                        ggc q12 = ggc.q(-11, 34);
                        q12.v = 1;
                        arrayList12.add(q12);
                        ggc q13 = ggc.q(-12, 34);
                        q13.v = 1;
                        arrayList12.add(q13);
                        ggc q14 = ggc.q(-13, 34);
                        q14.v = 1;
                        arrayList12.add(q14);
                        ggc q15 = ggc.q(-14, 34);
                        q15.v = 1;
                        arrayList12.add(q15);
                        ggc q16 = ggc.q(-15, 34);
                        q16.v = 1;
                        arrayList12.add(q16);
                    }
                }
                bl9Var.B0(arrayList12.isEmpty() && !sk9Var.y);
                break;
            case 11:
                al9 al9Var = (al9) obj3;
                ArrayList arrayList14 = (ArrayList) obj;
                zk9 zk9Var = al9Var.P1;
                if (zk9Var != null) {
                    f5b f5bVar6 = zk9Var.b;
                    sk9 sk9Var2 = zk9Var.c;
                    if (f5bVar6 != null && sk9Var2 != null) {
                        int currentTime = ConnectionsManager.getInstance(al9Var.a).getCurrentTime();
                        arrayList14.add(ggc.u(-1, jh6.M0(2131749711, null)));
                        ArrayList arrayList15 = f5bVar6.l;
                        int size6 = arrayList15.size();
                        int i20 = 0;
                        boolean z2 = true;
                        int i21 = 0;
                        while (i21 < size6) {
                            Object obj9 = arrayList15.get(i21);
                            i21++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj9;
                            if (!al9Var.X1.contains(Long.valueOf(savedStarGift2.gift.id)) && !q08.p(savedStarGift2.gift)) {
                                boolean z3 = savedStarGift2.can_craft_at <= currentTime;
                                ggc i22 = t25.i(0, savedStarGift2.gift, false, true, false, false, true);
                                i22.g = z3;
                                arrayList14.add(i22);
                                i20++;
                                z2 = false;
                            }
                        }
                        if (f5bVar6.i || !f5bVar6.j) {
                            int i23 = i20 % 3;
                            int i24 = 6 - i23;
                            for (int i25 = 0; i25 < i24; i25++) {
                                ggc q17 = ggc.q((i25 - i23) + 1, 35);
                                q17.v = 1;
                                arrayList14.add(q17);
                            }
                        } else if (z2) {
                            arrayList14.add(ggc.g(jh6.M0(2131749710, null)));
                        }
                        if (sk9Var2.f > 0 || al9Var.a2) {
                            al9Var.a2 = true;
                            String M04 = jh6.M0(2131749713, null);
                            ggc ggcVar6 = new ggc(42);
                            ggcVar6.d = -2;
                            ggcVar6.p = M04;
                            arrayList14.add(ggcVar6);
                            HorizontalScrollView horizontalScrollView = al9Var.Q1;
                            if (horizontalScrollView != null) {
                                arrayList14.add(ggc.j(-3, horizontalScrollView));
                            }
                            ArrayList arrayList16 = sk9Var2.e;
                            int size7 = arrayList16.size();
                            int i26 = 0;
                            while (i26 < size7) {
                                Object obj10 = arrayList16.get(i26);
                                i26++;
                                arrayList14.add(t25.i(0, (TL_stars.TL_starGiftUnique) obj10, false, true, false, true, true));
                            }
                            if (sk9Var2.y || !sk9Var2.z) {
                                ggc q18 = ggc.q(10, 35);
                                q18.v = 1;
                                arrayList14.add(q18);
                                ggc q19 = ggc.q(11, 35);
                                q19.v = 1;
                                arrayList14.add(q19);
                                ggc q20 = ggc.q(12, 35);
                                q20.v = 1;
                                arrayList14.add(q20);
                                ggc q21 = ggc.q(13, 35);
                                q21.v = 1;
                                arrayList14.add(q21);
                                ggc q22 = ggc.q(14, 35);
                                q22.v = 1;
                                arrayList14.add(q22);
                                ggc q23 = ggc.q(15, 35);
                                q23.v = 1;
                                arrayList14.add(q23);
                                break;
                            }
                        }
                    }
                }
                break;
            case 12:
                ((ArrayList) obj).add(ggc.k(((jj5) obj3).P1));
                break;
            case 13:
                jm9 jm9Var = (jm9) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                arrayList17.add(ggc.j(1, jm9Var.R1));
                arrayList17.add(ggc.j(3, jm9Var.U1));
                if (jm9Var.Z1 != null) {
                    arrayList17.add(ggc.j(2, jm9Var.S1));
                    break;
                }
                break;
            case 14:
                cq9.R3((cq9[]) obj3, (ArrayList) obj, (rhc) obj2);
                break;
            case 15:
                b(obj, obj2);
                break;
            case 16:
                a2a a2aVar = (a2a) obj3;
                a2aVar.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                a2aVar.e = paint;
                Bitmap bitmap3 = a2aVar.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                a2aVar.d = bitmapShader;
                paint.setShader(bitmapShader);
                a2aVar.f = new Matrix();
                r45 r45Var2 = a2aVar.h;
                r45Var2.b((Bitmap) obj2);
                em0.d(r45Var2, a2aVar.s);
                ViewGroup viewGroup = a2aVar.E;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    break;
                }
                break;
            case 17:
                ((ArrayList) obj).add(ggc.k(((jj5) obj3).P1));
                break;
            case 18:
                c(obj, obj2);
                break;
            case 19:
                r9a r9aVar = (r9a) obj3;
                ArrayList arrayList18 = r9aVar.e;
                TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i27 = r9aVar.a;
                ArrayList arrayList19 = r9aVar.d;
                if (tL_error != null) {
                    if (r9aVar.r) {
                        arrayList19.clear();
                        r9aVar.r = false;
                    }
                    r9aVar.h = true;
                    r9aVar.f = false;
                    int size8 = arrayList18.size();
                    while (i2 < size8) {
                        Object obj11 = arrayList18.get(i2);
                        i2++;
                        ((Runnable) obj11).run();
                    }
                    break;
                } else {
                    li7.s1(i27).k4(channels_channelparticipants.users, false);
                    li7.s1(i27).d4(channels_channelparticipants.chats, false);
                    if (r9aVar.r) {
                        arrayList19.clear();
                        r9aVar.r = false;
                    }
                    ArrayList<TLRPC.ChannelParticipant> arrayList20 = channels_channelparticipants.participants;
                    int size9 = arrayList20.size();
                    int i28 = 0;
                    while (i28 < size9) {
                        TLRPC.ChannelParticipant channelParticipant = arrayList20.get(i28);
                        i28++;
                        TLObject b2 = li7.s1(i27).b2(fi3.n(channelParticipant.peer));
                        if (b2 != null) {
                            arrayList19.add(b2);
                        }
                    }
                    if (channels_channelparticipants.participants.size() < 30) {
                        r9aVar.h = true;
                    }
                    r9aVar.f = false;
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
                aaa aaaVar = (aaa) obj3;
                ArrayList arrayList21 = (ArrayList) obj;
                int i29 = aaaVar.S1;
                feb febVar = aaaVar.Q1;
                if (febVar != null) {
                    arrayList21.add(ggc.E(am.M(16.0f)));
                    ArrayList arrayList22 = febVar.i;
                    int size11 = arrayList22.size();
                    int i30 = i29;
                    int i31 = 0;
                    while (i31 < size11) {
                        Object obj13 = arrayList22.get(i31);
                        i31++;
                        ca7 ca7Var = (ca7) obj13;
                        int i32 = agb.c;
                        ggc L3 = ggc.L(agb.class);
                        L3.v = 1;
                        L3.A = 0;
                        L3.H = ca7Var;
                        L3.C = (ca7Var == null || (storyItem = ca7Var.l) == null) ? -1L : storyItem.id;
                        L3.f = true;
                        L3.w = i29;
                        L3.M(aaaVar.R1.containsKey(Integer.valueOf(ca7Var.f1())));
                        L3.v = 1;
                        arrayList21.add(L3);
                        i30--;
                        if (i30 == 0) {
                            i30 = i29;
                        }
                    }
                    if (febVar.k() || !febVar.r) {
                        while (true) {
                            if (i2 < (i30 <= 0 ? i29 : i30)) {
                                i2++;
                                ggc q24 = ggc.q(i2, 34);
                                q24.v = 1;
                                arrayList21.add(q24);
                            }
                        }
                    }
                    arrayList21.add(ggc.E(am.M(68.0f)));
                    break;
                }
                break;
            case 22:
                ifa ifaVar = (ifa) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    ifaVar.getMessagesController().Z3(updates, false);
                    break;
                }
                break;
            case 23:
                ((mja) obj3).c0((ArrayList) obj);
                break;
            case 24:
                wya wyaVar = (wya) obj3;
                ArrayList arrayList23 = (ArrayList) obj;
                LinearLayout linearLayout = wyaVar.P1;
                if (linearLayout != null) {
                    arrayList23.add(ggc.k(linearLayout));
                }
                LinearLayout linearLayout2 = wyaVar.Q1;
                if (linearLayout2 != null) {
                    arrayList23.add(ggc.k(linearLayout2));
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
                j7b j7bVar = (j7b) obj3;
                ArrayList arrayList24 = (ArrayList) obj;
                arrayList24.add(ggc.v(jh6.M0(2131743786, null)));
                ArrayList w = o5b.v(j7bVar.a, false).w();
                if (w == null || w.isEmpty()) {
                    arrayList24.add(ggc.p(31));
                    arrayList24.add(ggc.p(31));
                    arrayList24.add(ggc.p(31));
                    arrayList24.add(ggc.p(31));
                    arrayList24.add(ggc.p(31));
                } else {
                    int i33 = 0;
                    int i34 = 1;
                    while (i2 < w.size()) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i2);
                        if (!tL_starsTopupOption.extended || j7bVar.Q1) {
                            arrayList24.add(f7b.i(i2, i34, tL_starsTopupOption));
                            i34++;
                        } else {
                            i33++;
                        }
                        i2++;
                    }
                    boolean z4 = j7bVar.Q1;
                    if (!z4 && i33 > 0) {
                        String M05 = jh6.M0(z4 ? 2131747503 : 2131747494, null);
                        boolean z5 = !j7bVar.Q1;
                        int i35 = b7b.b;
                        ggc L4 = ggc.L(b7b.class);
                        L4.d = -1;
                        L4.m = M05;
                        L4.f = z5;
                        L4.r = true;
                        arrayList24.add(L4);
                    }
                }
                arrayList24.add(ggc.k(j7bVar.O1));
                break;
        }
    }
}
