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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hz8 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hz8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        ica icaVar = (ica) this.b;
        icaVar.c = (Bitmap) obj;
        Paint paint = new Paint(1);
        icaVar.e = paint;
        Bitmap bitmap = icaVar.c;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        icaVar.d = bitmapShader;
        paint.setShader(bitmapShader);
        icaVar.f = new Matrix();
        ab5 ab5Var = icaVar.h;
        ab5Var.b((Bitmap) obj2);
        rn0.d(ab5Var, icaVar.s);
        ViewGroup viewGroup = icaVar.H;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    private final void c(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        gka gkaVar = (gka) this.b;
        ArrayList arrayList = (ArrayList) obj;
        fka fkaVar = gkaVar.a2;
        fka fkaVar2 = gkaVar.Z1;
        TLRPC.User user = gkaVar.S1;
        fka fkaVar3 = gkaVar.Y1;
        if (fkaVar3 != null) {
            ArrayList arrayList2 = fkaVar3.d;
            if (fkaVar2 != null) {
                ArrayList arrayList3 = fkaVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(mfe.h(gkaVar.a).e()));
                arrayList.add(lce.G(3, an.M(64.0f)));
                int i = 29;
                if (fkaVar != null && !TextUtils.isEmpty(fkaVar.c.q)) {
                    ArrayList arrayList4 = fkaVar.d;
                    int size = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList4.get(i2);
                        i2++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(dm3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(dm3.d(tLObject)));
                            lce x = lce.x(tLObject);
                            x.N(dm3.d(tLObject) == dm3.d(gkaVar.U1));
                            arrayList.add(x);
                        }
                    }
                    if (fkaVar.f) {
                        arrayList.add(lce.p(29));
                        arrayList.add(lce.p(29));
                        arrayList.add(lce.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(lce.k(gkaVar.X1));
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
                        if (dm3.d((TLObject) obj4) == dm3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(dm3.d(user)))) {
                                arrayList.add(lce.s(qo6.M0(yg2.V(gkaVar.R1) ? 2131752453 : 2131749141, null)));
                                hashSet.add(Long.valueOf(dm3.d(user)));
                                lce x2 = lce.x(user);
                                x2.N(dm3.d(user) == dm3.d(gkaVar.U1));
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
                    if (!hashSet.contains(Long.valueOf(dm3.d(tLObject2)))) {
                        if (z) {
                            arrayList.add(lce.s(qo6.M0(yg2.V(gkaVar.R1) ? 2131752453 : 2131749141, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(dm3.d(tLObject2)));
                        lce x3 = lce.x(tLObject2);
                        x3.N(dm3.d(tLObject2) == dm3.d(gkaVar.U1));
                        arrayList.add(x3);
                    }
                    i = i5;
                }
                int i6 = i;
                if (fkaVar3.f) {
                    arrayList.add(lce.p(i6));
                    arrayList.add(lce.p(i6));
                    arrayList.add(lce.p(i6));
                }
                if (user == null || hashSet.contains(Long.valueOf(dm3.d(user)))) {
                    z2 = true;
                } else {
                    arrayList.add(lce.s(qo6.M0(yg2.V(gkaVar.R1) ? 2131752213 : 2131749070, null)));
                    hashSet.add(Long.valueOf(dm3.d(user)));
                    lce x4 = lce.x(user);
                    x4.N(dm3.d(user) == dm3.d(gkaVar.U1));
                    arrayList.add(x4);
                    z2 = false;
                }
                int size4 = arrayList3.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj6 = arrayList3.get(i7);
                    i7++;
                    TLObject tLObject3 = (TLObject) obj6;
                    if (!hashSet.contains(Long.valueOf(dm3.d(tLObject3)))) {
                        if (z2) {
                            arrayList.add(lce.s(qo6.M0(yg2.V(gkaVar.R1) ? 2131752213 : 2131749070, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(dm3.d(tLObject3)));
                        lce x5 = lce.x(tLObject3);
                        x5.N(dm3.d(tLObject3) == dm3.d(gkaVar.U1));
                        arrayList.add(x5);
                    }
                }
                if (arrayList3.isEmpty() || !fkaVar2.f) {
                    return;
                }
                arrayList.add(lce.p(i6));
                arrayList.add(lce.p(i6));
                arrayList.add(lce.p(i6));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        fka fkaVar = (fka) this.b;
        ArrayList arrayList = fkaVar.e;
        oic oicVar = (oic) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = fkaVar.a;
        ArrayList arrayList2 = fkaVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (fkaVar.r) {
                arrayList2.clear();
                fkaVar.r = false;
            }
            fkaVar.h = true;
            fkaVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        kq7.w1(i).q4(oicVar.users, false);
        kq7.w1(i).j4(oicVar.chats, false);
        if (fkaVar.r) {
            arrayList2.clear();
            fkaVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = oicVar.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject f2 = kq7.w1(i).f2(dm3.n(channelParticipant.peer));
            if (f2 != null) {
                arrayList2.add(f2);
            }
        }
        if (oicVar.participants.size() < 30) {
            fkaVar.h = true;
        }
        fkaVar.f = false;
        int size3 = arrayList.size();
        while (i2 < size3) {
            Object obj4 = arrayList.get(i2);
            i2++;
            ((Runnable) obj4).run();
        }
    }

    private final void e(Object obj, Object obj2) {
        mka mkaVar = (mka) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jgb jgbVar = mkaVar.S1;
        if (jgbVar == null) {
            return;
        }
        ArrayList arrayList2 = jgbVar.l;
        arrayList.add(lce.F(an.M(16.0f)));
        if (jgbVar.i && arrayList2.isEmpty()) {
            lce q = lce.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            lce q2 = lce.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            lce q3 = lce.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            lce q4 = lce.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            lce q5 = lce.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            lce q6 = lce.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            lce q7 = lce.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            lce q8 = lce.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            lce q9 = lce.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(mkaVar.R1))) {
                    lce j = q85.j(savedStarGift, true, false);
                    HashSet hashSet = mkaVar.T1;
                    int i4 = savedStarGift.msg_id;
                    j.N(hashSet.contains(Long.valueOf(i4 == 0 ? savedStarGift.saved_id : i4)));
                    j.v = 1;
                    arrayList.add(j);
                    i2--;
                    if (i2 == 0) {
                        i2 = 3;
                    }
                }
            }
            if (jgbVar.i || !jgbVar.j) {
                while (true) {
                    if (i >= (i2 <= 0 ? 3 : i2)) {
                        break;
                    }
                    i++;
                    lce q10 = lce.q(i, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(lce.F(an.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        TL_stories.StoryItem storyItem;
        pka pkaVar = (pka) this.b;
        ArrayList arrayList = (ArrayList) obj;
        int i = pkaVar.V1;
        fpb fpbVar = pkaVar.T1;
        if (fpbVar == null) {
            return;
        }
        arrayList.add(lce.F(an.M(16.0f)));
        ArrayList arrayList2 = fpbVar.i;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = i;
        int i4 = 0;
        while (i4 < size) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            vh7 vh7Var = (vh7) obj3;
            int i5 = krb.c;
            lce M = lce.M(krb.class);
            M.v = 1;
            M.A = 0;
            M.H = vh7Var;
            M.C = (vh7Var == null || (storyItem = vh7Var.l) == null) ? -1L : storyItem.id;
            M.f = true;
            M.w = i;
            M.N(pkaVar.U1.containsKey(Integer.valueOf(vh7Var.i1())));
            M.v = 1;
            arrayList.add(M);
            i3--;
            if (i3 == 0) {
                i3 = i;
            }
        }
        if (fpbVar.k() || !fpbVar.r) {
            while (true) {
                if (i2 >= (i3 <= 0 ? i : i3)) {
                    break;
                }
                i2++;
                lce q = lce.q(i2, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(lce.F(an.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        ((jua) this.b).j0((ArrayList) obj);
    }

    private final void h(Object obj, Object obj2) {
        u9b u9bVar = (u9b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LinearLayout linearLayout = u9bVar.S1;
        if (linearLayout != null) {
            arrayList.add(lce.k(linearLayout));
        }
        LinearLayout linearLayout2 = u9bVar.T1;
        if (linearLayout2 != null) {
            arrayList.add(lce.k(linearLayout2));
        }
    }

    private final void i(Object obj, Object obj2) {
        iab iabVar = (iab) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = iabVar.X1;
        boolean z = iabVar.o2;
        yg0 yg0Var = iabVar.a2;
        ArrayList arrayList3 = iabVar.V1;
        ArrayList arrayList4 = iabVar.U1;
        yg0 yg0Var2 = iabVar.Z1;
        yg0 yg0Var3 = iabVar.Y1;
        ArrayList arrayList5 = iabVar.W1;
        if (arrayList5 == null || arrayList4 == null || arrayList3 == null) {
            return;
        }
        arrayList.add(lce.F(an.M(315.0f)));
        int i = 0;
        yg0Var3.a = 0;
        yg0Var3.e();
        yg0Var2.a = 0;
        yg0Var2.e();
        yg0Var.a = 0;
        yg0Var.e();
        int i2 = iabVar.d2.s;
        if (i2 == 0) {
            arrayList.add(lce.g(an.X2(qo6.H(',', z ? "GiftPreviewCountModelsCrafting" : "GiftPreviewCountModels", arrayList5.size()))));
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList5.get(i3);
                i3++;
                arrayList.add(fab.i(i2, new eab((TL_stars.starGiftAttributeBackdrop) yg0Var3.e(), (TL_stars.starGiftAttributePattern) yg0Var2.e(), (TL_stars.starGiftAttributeModel) obj3)));
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(lce.g(an.X2(qo6.H(',', z ? "GiftPreviewCountModelsCrafting2" : "GiftPreviewCountModels", arrayList5.size()))));
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                arrayList.add(fab.i(i2, new eab((TL_stars.starGiftAttributeBackdrop) yg0Var3.e(), (TL_stars.starGiftAttributePattern) yg0Var2.e(), (TL_stars.starGiftAttributeModel) obj4)));
            }
            return;
        }
        if (i2 == 1) {
            arrayList.add(lce.g(an.X2(qo6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj5 = arrayList4.get(i);
                i++;
                arrayList.add(fab.i(i2, new eab((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) yg0Var2.e(), (TL_stars.starGiftAttributeModel) yg0Var.e())));
            }
            return;
        }
        if (i2 == 2) {
            arrayList.add(lce.g(an.X2(qo6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj6 = arrayList3.get(i);
                i++;
                arrayList.add(fab.i(i2, new eab((TL_stars.starGiftAttributeBackdrop) yg0Var3.e(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) yg0Var.e())));
            }
        }
    }

    private final void j(Object obj, Object obj2) {
        ((wib) this.b).N0((ArrayList) obj, (wde) obj2);
    }

    private final void k(Object obj, Object obj2) {
        hib hibVar = (hib) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(lce.k(hibVar.R1));
        arrayList.add(lce.v(qo6.M0(2131743663, null)));
        ArrayList r = sgb.v(hibVar.a, false).r();
        if (r == null || r.isEmpty()) {
            arrayList.add(lce.p(31));
            arrayList.add(lce.p(31));
            arrayList.add(lce.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < r.size(); i3++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i3);
                if (hibVar.W1 || !tL_starsGiftOption.extended) {
                    int i4 = i2 + 1;
                    int i5 = iib.b;
                    lce M = lce.M(iib.class);
                    M.d = i3;
                    M.A = i2;
                    long j = tL_starsGiftOption.stars;
                    M.C = j;
                    M.m = qo6.H(' ', "StarsCount", (int) j);
                    M.n = tL_starsGiftOption.loadingStorePrice ? null : vk0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    M.H = tL_starsGiftOption;
                    arrayList.add(M);
                    i2 = i4;
                } else {
                    i++;
                }
            }
            boolean z = hibVar.W1;
            if (!z && i > 0) {
                String M0 = qo6.M0(z ? 2131747410 : 2131747401, null);
                boolean z2 = !hibVar.W1;
                int i6 = eib.b;
                lce M2 = lce.M(eib.class);
                M2.d = -1;
                M2.m = M0;
                M2.f = z2;
                M2.r = true;
                arrayList.add(M2);
            }
        }
        arrayList.add(lce.k(hibVar.S1));
    }

    private final void l(Object obj, Object obj2) {
        lib libVar = (lib) this.b;
        ArrayList arrayList = (ArrayList) obj;
        long j = libVar.R1;
        vt0 vt0Var = libVar.S1;
        arrayList.add(lce.m(vt0Var));
        boolean z = libVar.X1;
        if (z) {
            arrayList.add(lce.v(qo6.M0(2131743663, null)));
        }
        ArrayList w = sgb.v(libVar.a, false).w();
        if (z) {
            if (w == null || w.isEmpty()) {
                arrayList.add(lce.p(31));
                arrayList.add(lce.p(31));
                arrayList.add(lce.p(31));
            } else {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !libVar.Z1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(iib.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(lce.k(vt0Var));
                    arrayList.add(lce.v(qo6.M0(2131743663, null)));
                    int i5 = 0;
                    for (int i6 = 0; i6 < w.size(); i6++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i6);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(iib.i(i6, i3, tL_starsTopupOption2));
                            i5++;
                            i3++;
                        }
                    }
                    if (i5 == 0) {
                        int i7 = 0;
                        while (i7 < w.size()) {
                            arrayList.add(iib.i(i7, i3, (TL_stars.TL_starsTopupOption) w.get(i7)));
                            i7++;
                            i3++;
                        }
                        boolean z3 = libVar.Z1;
                        if (!z3 && i2 > 0) {
                            String M0 = qo6.M0(z3 ? 2131747410 : 2131747401, null);
                            boolean z4 = !libVar.Z1;
                            int i8 = eib.b;
                            lce M = lce.M(eib.class);
                            M.d = -1;
                            M.m = M0;
                            M.f = z4;
                            M.r = true;
                            arrayList.add(M);
                        }
                    } else {
                        libVar.Z1 = true;
                    }
                } else if (i > 0) {
                    boolean z5 = libVar.Z1;
                    if (!z5 && i2 > 0) {
                        String M02 = qo6.M0(z5 ? 2131747410 : 2131747401, null);
                        boolean z6 = !libVar.Z1;
                        int i9 = eib.b;
                        lce M2 = lce.M(eib.class);
                        M2.d = -1;
                        M2.m = M02;
                        M2.f = z6;
                        M2.r = true;
                        arrayList.add(M2);
                    }
                } else {
                    int i10 = 0;
                    while (i10 < w.size()) {
                        arrayList.add(iib.i(i10, i3, (TL_stars.TL_starsTopupOption) w.get(i10)));
                        i10++;
                        i3++;
                    }
                }
            }
        }
        arrayList.add(lce.k(libVar.T1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02b2  */
    @Override // jhe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        float f;
        int i;
        ArrayList arrayList;
        int i2;
        ArrayList arrayList2;
        boolean z;
        int i3;
        iy9 iy9Var;
        int i4 = -1;
        int i5 = 1;
        switch (this.a) {
            case 0:
                ArrayList arrayList3 = (ArrayList) obj;
                rkb rkbVar = ((iz8) this.b).S1;
                if (rkbVar != null) {
                    arrayList3.add(lce.F(an.M(12.0f)));
                    arrayList3.add(lce.h(0, 0, rkbVar));
                    break;
                }
                break;
            case 1:
                ((x0) this.b).a((rpc) obj);
                break;
            case 2:
                g09 g09Var = (g09) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                String M0 = qo6.M0(2131754229, null);
                lce lceVar = new lce(2);
                lceVar.m = M0;
                lceVar.k = R.raw.bubble;
                arrayList4.add(lceVar);
                lce i6 = lce.i(1, qo6.M0(2131754230, null));
                i6.N(g09Var.n);
                arrayList4.add(i6);
                arrayList4.add(lce.D(2, null));
                if (g09Var.n) {
                    arrayList4.add(lce.v(qo6.M0(2131746441, null)));
                    int[] a = g6b.a(new int[]{0, 10, 50, 100, e38.d3, e38.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) g09Var.getMessagesController().r4.Y1.f());
                    lf8 lf8Var = new lf8((byte) 14);
                    f6b f6bVar = new f6b();
                    f6bVar.c = a;
                    f6bVar.d = (byte) 20;
                    f6bVar.e = lf8Var;
                    g09Var.b.d((int) Utilities.k(g09Var.r, 10000L, 0L), f6bVar, new gi7(g09Var, (byte) 18));
                    arrayList4.add(lce.j(3, g09Var.b));
                    arrayList4.add(lce.D(4, g09Var.r > 0 ? g09Var.i0() : null));
                    TLRPC.Chat O0 = g09Var.getMessagesController().O0(Long.valueOf(g09Var.a));
                    if (O0 != null && !TextUtils.isEmpty(yg2.K(O0, false))) {
                        g09Var.c.setLink(g09Var.getMessagesController().S2 + "/" + yg2.K(O0, false) + "?direct");
                        arrayList4.add(lce.v(qo6.M0(2131752318, null)));
                        arrayList4.add(lce.j(5, g09Var.c));
                        break;
                    }
                }
                break;
            case 3:
                k09 k09Var = (k09) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                ArrayList arrayList6 = k09Var.e;
                ArrayList arrayList7 = k09Var.n;
                if (k09Var.d == null) {
                    arrayList5.add(lce.q(-1, 7));
                    arrayList5.add(lce.q(-2, 7));
                    arrayList5.add(lce.q(-3, 7));
                    k09Var.U = false;
                    break;
                } else {
                    boolean isEmpty = TextUtils.isEmpty(k09Var.x);
                    if (isEmpty) {
                        if (!arrayList6.isEmpty()) {
                            arrayList5.add(lce.s(qo6.M0(2131745284, null)));
                        }
                        int size = arrayList6.size();
                        int i7 = 0;
                        while (i7 < size) {
                            Object obj3 = arrayList6.get(i7);
                            i7++;
                            lce lceVar2 = new lce(33);
                            lceVar2.H = (vh7) obj3;
                            arrayList5.add(lceVar2);
                        }
                    } else {
                        if (!arrayList7.isEmpty()) {
                            arrayList5.add(lce.s(qo6.M0(2131745285, null)));
                        }
                        int size2 = arrayList7.size();
                        int i8 = 0;
                        while (i8 < size2) {
                            Object obj4 = arrayList7.get(i8);
                            i8++;
                            lce lceVar3 = new lce(33);
                            lceVar3.H = (vh7) obj4;
                            arrayList5.add(lceVar3);
                        }
                    }
                    if (k09Var.w || ((k09Var.Q && !k09Var.R) || (!isEmpty && !arrayList7.isEmpty() && !k09Var.s))) {
                        arrayList5.add(lce.q(k09Var.P * 3, 7));
                        arrayList5.add(lce.q((k09Var.P * 3) + 1, 7));
                        arrayList5.add(lce.q((k09Var.P * 3) + 2, 7));
                    }
                    k09Var.U = arrayList5.isEmpty();
                    break;
                }
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                ghc ghcVar = (ghc) obj;
                if (ghcVar != null) {
                    privacySettingsActivity.e = ghcVar.passkeys;
                    privacySettingsActivity.N0(true);
                    break;
                }
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                RectF rectF = ProfileActivity.o7;
                ab5 ab5Var = profileActivity.f7;
                ab5Var.b((Bitmap) obj2);
                rn0.d(ab5Var, profileActivity.fragmentView);
                profileActivity.g7.d();
                break;
            case 6:
                kb9 kb9Var = (kb9) this.b;
                ArrayList arrayList8 = (ArrayList) obj;
                krd krdVar = kb9Var.c;
                uya uyaVar = kb9Var.a;
                jgb jgbVar = kb9Var.e;
                if (jgbVar != null) {
                    if ((!jgbVar.e || jgbVar.g != 783) && jgbVar.l.size() <= 0) {
                        jgb jgbVar2 = kb9Var.e;
                        if (jgbVar2.j && !jgbVar2.i) {
                        }
                    }
                    jgb jgbVar3 = kb9Var.e;
                    int max = Math.max(1, (jgbVar3 == null || (i = jgbVar3.n) == 0) ? 3 : Math.min(3, i));
                    jgb jgbVar4 = kb9Var.e;
                    if (jgbVar4 != null) {
                        ArrayList arrayList9 = jgbVar4.l;
                        int size3 = arrayList9.size();
                        int i9 = 3;
                        int i10 = 0;
                        while (i10 < size3) {
                            Object obj5 = arrayList9.get(i10);
                            i10++;
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj5;
                            lce j = q85.j(savedStarGift, false, kb9Var.d);
                            j.h = kb9Var.h && (kb9Var.e != uyaVar.d || savedStarGift.pinned_to_top);
                            arrayList8.add(j);
                            i9--;
                            if (i9 == 0) {
                                i9 = 3;
                            }
                        }
                        f = 12.0f;
                        jgb jgbVar5 = kb9Var.e;
                        if (jgbVar5.i || !jgbVar5.j) {
                            int i11 = 0;
                            while (true) {
                                if (i11 < (i9 <= 0 ? 3 : i9)) {
                                    i11++;
                                    lce q = lce.q(i11, 34);
                                    q.v = 1;
                                    arrayList8.add(q);
                                }
                            }
                        }
                    } else {
                        f = 12.0f;
                    }
                    if (uyaVar.d == kb9Var.e) {
                        arrayList8.add(lce.F(an.M(20.0f)));
                        if (uyaVar.c == mfe.h(kb9Var.b).e()) {
                            int i12 = ord.t6;
                            int u0 = ord.u0(i12, krdVar);
                            String M02 = qo6.M0(2131746235, null);
                            int M = an.M(24.0f);
                            int i13 = lb9.b;
                            lce M2 = lce.M(lb9.class);
                            M2.m = M02;
                            M2.A = 17;
                            M2.C = u0;
                            M2.B = 14.0f;
                            M2.i = M;
                            M2.k = 0;
                            M2.r = false;
                            M2.H = krdVar;
                            M2.I = Integer.valueOf(i12);
                            arrayList8.add(M2);
                        }
                        arrayList8.add(lce.F(an.M(82.0f)));
                    } else if (!arrayList8.isEmpty()) {
                        arrayList8.add(lce.F(an.M(82.0f)));
                    }
                    if (!arrayList8.isEmpty()) {
                        arrayList8.add(0, lce.F(an.M(kb9Var.M ? 42.0f : f)));
                    }
                    if (kb9Var.f.getSpanCount() != max) {
                        an.h3(new wa9(kb9Var, max, (byte) 1));
                    }
                    uyaVar.s();
                    uyaVar.post(new qa9(uyaVar, (byte) 3));
                    break;
                }
                break;
            case 7:
                gd9 gd9Var = (gd9) this.b;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                if (!gd9Var.W && !gd9Var.V) {
                    gd9Var.K = bitmap;
                    gd9Var.n.invalidate();
                    gd9Var.d();
                    gd9Var.I.b(bitmap2);
                    gd9Var.h.post(new cd9(gd9Var, (byte) 1));
                    break;
                } else {
                    bitmap.recycle();
                    bitmap2.recycle();
                    break;
                }
                break;
            case 8:
                eg9 eg9Var = (eg9) this.b;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                ArrayList arrayList10 = eg9Var.e;
                eg9Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    eg9Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        eg9Var.b.serializeToStream(serializedData);
                        kq7.w1(eg9Var.a).d4.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        mk4.g(e, true);
                    }
                }
                eg9Var.d = shareThemeBackdrops != null;
                ArrayList arrayList11 = new ArrayList(arrayList10);
                arrayList10.clear();
                int size4 = arrayList11.size();
                int i14 = 0;
                while (i14 < size4) {
                    Object obj6 = arrayList11.get(i14);
                    i14++;
                    ((Runnable) obj6).run();
                }
                break;
            case 9:
                ys9 ys9Var = (ys9) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                cee ceeVar = ys9Var.f;
                zs9 zs9Var = ys9Var.w;
                ArrayList arrayList13 = zs9Var.q1;
                dr0 dr0Var = ys9Var.h;
                if (dr0Var.getMeasuredHeight() <= 0) {
                    dr0Var.measure(View.MeasureSpec.makeMeasureSpec(an.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(120.0f), TLObject.FLAG_31));
                }
                lce F = lce.F(dr0Var.getMeasuredHeight());
                F.d = -1;
                F.t = true;
                arrayList12.add(F);
                int measuredHeight = (int) ((dr0Var.getMeasuredHeight() / an.p) + 0.0f);
                tic ticVar = ys9Var.b;
                if (ticVar != null || ys9Var.c != null || ys9Var.d != null) {
                    if (ticVar != null || ys9Var.c != null) {
                        Context context = ys9Var.getContext();
                        int i15 = ord.F6;
                        int i16 = zs9.u1;
                        or5 or5Var = new or5(context, i15, 21, 0, 0, false, false, zs9Var.K0);
                        tic ticVar2 = ys9Var.b;
                        if (ticVar2 != null) {
                            or5Var.setText(ticVar2.title);
                        } else {
                            p7c p7cVar = ys9Var.c;
                            if (p7cVar != null) {
                                or5Var.setText(p7cVar.title);
                            }
                        }
                        qsd.h(ord.b5, zs9Var.K0, or5Var);
                        lce k = lce.k(or5Var);
                        k.d = -2;
                        arrayList12.add(k);
                        measuredHeight += 40;
                    }
                    if (ys9Var.b != null) {
                        for (int i17 = 0; i17 < ys9Var.b.options.size(); i17++) {
                            lce lceVar4 = new lce(30);
                            lceVar4.m = ys9Var.b.options.get(i17).text;
                            lceVar4.k = R.drawable.msg_arrowright;
                            lceVar4.d = i17;
                            arrayList12.add(lceVar4);
                            measuredHeight += 50;
                        }
                    } else if (ys9Var.c != null) {
                        for (int i18 = 0; i18 < ys9Var.c.options.size(); i18++) {
                            lce lceVar5 = new lce(30);
                            lceVar5.m = ys9Var.c.options.get(i18).text;
                            lceVar5.k = R.drawable.msg_arrowright;
                            lceVar5.d = i18;
                            arrayList12.add(lceVar5);
                            measuredHeight += 50;
                        }
                    } else if (ys9Var.d != null) {
                        if (ys9Var.n == null) {
                            Context context2 = ys9Var.getContext();
                            int i19 = zs9.u1;
                            hh1 hh1Var = new hh1(ys9Var, context2, zs9Var.K0);
                            ys9Var.n = hh1Var;
                            hh1Var.setShowLimitWhenNear(100);
                        }
                        ys9Var.n.d.setHint(qo6.M0(ys9Var.d.optional ? 2131745798 : 2131745804, null));
                        lce k2 = lce.k(ys9Var.n);
                        k2.d = -3;
                        arrayList12.add(k2);
                        long j2 = zs9Var.s1;
                        if (arrayList13 != null && !arrayList13.isEmpty()) {
                            arrayList12.add(lce.E(qo6.M0(arrayList13.size() > 1 ? 2131745800 : 2131745803, null)));
                        } else if (dm3.D(j2)) {
                            arrayList12.add(lce.E(qo6.M0(2131745799, null)));
                        } else if (yg2.V(kq7.w1(zs9Var.a).O0(Long.valueOf(-j2)))) {
                            arrayList12.add(lce.E(qo6.M0(2131745802, null)));
                        } else {
                            arrayList12.add(lce.E(qo6.M0(2131745801, null)));
                        }
                        if (ys9Var.r == null) {
                            z71 z71Var = new z71(zs9Var.K0, ys9Var.getContext(), true);
                            ys9Var.s = z71Var;
                            z71Var.i(qo6.M0(2131745797, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(ys9Var.getContext());
                            ys9Var.r = frameLayout;
                            qsd.h(ord.b5, zs9Var.K0, frameLayout);
                            ys9Var.r.addView(ys9Var.s, tzg.d(-1, 48.0f, e38.D1, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(ys9Var.getContext());
                            qsd.h(ord.X6, zs9Var.K0, view);
                            ys9Var.r.addView(view, tzg.a(-1.0f, 1.0f / an.p, 48));
                        }
                        ys9Var.s.setEnabled(ys9Var.d.optional || !TextUtils.isEmpty(ys9Var.n.getText()));
                        ys9Var.s.setOnClickListener(new pz8(ys9Var, (byte) 13));
                        lce k3 = lce.k(ys9Var.r);
                        k3.d = -4;
                        arrayList12.add(k3);
                        measuredHeight += e38.w1;
                    }
                    ((lce) w50.g(1, arrayList12)).j = true;
                    if (zs9Var.n1 && ys9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(ys9Var.getContext());
                        Drawable mutate = ys9Var.getContext().getResources().getDrawable(R.drawable.greydivider).mutate();
                        qsd.x(frameLayout2, mutate, ord.V6, zs9Var.K0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        qsd.x(frameLayout2, colorDrawable, ord.U6, zs9Var.K0, PorterDuff.Mode.SRC_IN);
                        kr2 kr2Var = new kr2(colorDrawable, mutate, 0, 0);
                        kr2Var.x = true;
                        frameLayout2.setBackground(kr2Var);
                        pj6 pj6Var = new pj6(ys9Var.getContext(), null);
                        pj6Var.setTextSize(1, 14.0f);
                        pj6Var.setText(an.M2(qo6.M0(2131745795, null), zs9Var.K0, null));
                        qsd.X(pj6Var, ord.u6, zs9Var.K0);
                        pj6Var.setGravity(17);
                        frameLayout2.addView(pj6Var, tzg.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        lce k4 = lce.k(frameLayout2);
                        k4.d = -3;
                        arrayList12.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (ceeVar != null) {
                    int i20 = zs9.u1;
                    if (zs9Var.b.getMeasuredHeight() - an.m < an.M(measuredHeight)) {
                        ceeVar.i3.j1(false);
                        break;
                    } else {
                        Collections.reverse(arrayList12);
                        ceeVar.i3.j1(true);
                        break;
                    }
                }
                break;
            case 10:
                ((uu9) this.b).l0((ArrayList) obj);
                break;
            case 11:
                tu9 tu9Var = (tu9) this.b;
                ArrayList arrayList14 = (ArrayList) obj;
                HashSet hashSet = tu9Var.e2;
                su9 su9Var = tu9Var.S1;
                if (su9Var != null) {
                    ju9 ju9Var = su9Var.d;
                    jgb jgbVar6 = su9Var.c;
                    if (jgbVar6 != null) {
                        ArrayList arrayList15 = jgbVar6.l;
                        if (ju9Var != null) {
                            int currentTime = ConnectionsManager.getInstance(tu9Var.a).getCurrentTime();
                            arrayList14.add(lce.u(-1, qo6.M0(2131749633, null)));
                            ArrayList arrayList16 = new ArrayList();
                            me5 me5Var = su9Var.e;
                            if (me5Var != null) {
                                ArrayList arrayList17 = me5Var.a;
                                int size5 = arrayList17.size();
                                int i21 = 0;
                                while (i21 < size5) {
                                    Object obj7 = arrayList17.get(i21);
                                    i21++;
                                    TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj7;
                                    c[] cVarArr = c.U;
                                    if (nftitem != null) {
                                        TL_stars.StarGift starGift = nftitem.gift;
                                        i2 = i5;
                                        if ((starGift instanceof TL_stars.TL_starGiftUnique) && !starGift.crafted && TLObject.hasFlag(starGift.flags, 65536)) {
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) nftitem.gift;
                                            arrayList = arrayList17;
                                            ArrayList arrayList18 = arrayList15;
                                            if (tL_starGiftUnique.gift_id != su9Var.b || u98.p(tL_starGiftUnique) || su9Var.e.e(nftitem.address)) {
                                                arrayList17 = arrayList;
                                                arrayList15 = arrayList18;
                                                i5 = i2;
                                            } else {
                                                int size6 = arrayList18.size();
                                                int i22 = 0;
                                                while (true) {
                                                    arrayList2 = arrayList18;
                                                    if (i22 < size6) {
                                                        Object obj8 = arrayList2.get(i22);
                                                        i22++;
                                                        TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj8).gift;
                                                        if (starGift2 == null || !TextUtils.equals(starGift2.slug, tL_starGiftUnique.slug)) {
                                                            arrayList18 = arrayList2;
                                                        }
                                                    } else {
                                                        arrayList16.add(tL_starGiftUnique);
                                                    }
                                                }
                                                arrayList15 = arrayList2;
                                                i5 = i2;
                                                arrayList17 = arrayList;
                                            }
                                        } else {
                                            arrayList = arrayList17;
                                        }
                                    } else {
                                        arrayList = arrayList17;
                                        i2 = i5;
                                    }
                                    arrayList2 = arrayList15;
                                    arrayList15 = arrayList2;
                                    i5 = i2;
                                    arrayList17 = arrayList;
                                }
                            }
                            int i23 = i5;
                            ArrayList arrayList19 = arrayList15;
                            int size7 = arrayList16.size();
                            int i24 = i23;
                            int i25 = 0;
                            int i26 = 0;
                            while (i26 < size7) {
                                Object obj9 = arrayList16.get(i26);
                                i26++;
                                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) obj9;
                                if (!hashSet.contains(Long.valueOf(tL_starGiftUnique2.id))) {
                                    arrayList14.add(q85.i(0, tL_starGiftUnique2, false, true, false, false, true));
                                    i25++;
                                    i24 = 0;
                                }
                            }
                            int size8 = arrayList19.size();
                            int i27 = 0;
                            while (i27 < size8) {
                                Object obj10 = arrayList19.get(i27);
                                i27++;
                                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj10;
                                if (!hashSet.contains(Long.valueOf(savedStarGift2.gift.id)) && !u98.p(savedStarGift2.gift)) {
                                    boolean z2 = savedStarGift2.can_craft_at <= currentTime ? i23 : 0;
                                    lce i28 = q85.i(0, savedStarGift2.gift, false, true, false, false, true);
                                    i28.g = z2;
                                    arrayList14.add(i28);
                                    i25++;
                                    i24 = 0;
                                }
                            }
                            if (jgbVar6.i || !jgbVar6.j) {
                                int i29 = i25 % 3;
                                int i30 = 6 - i29;
                                int i31 = 0;
                                while (i31 < i30) {
                                    lce q2 = lce.q((i31 - i29) + 1, 35);
                                    q2.v = i23;
                                    arrayList14.add(q2);
                                    i31++;
                                    i23 = 1;
                                }
                            } else if (i24 != 0) {
                                arrayList14.add(lce.g(qo6.M0(2131749632, null)));
                            }
                            if (ju9Var.f > 0 || tu9Var.h2) {
                                tu9Var.h2 = true;
                                String M03 = qo6.M0(2131749635, null);
                                lce lceVar6 = new lce(42);
                                lceVar6.d = -2;
                                lceVar6.p = M03;
                                arrayList14.add(lceVar6);
                                HorizontalScrollView horizontalScrollView = tu9Var.T1;
                                if (horizontalScrollView != null) {
                                    arrayList14.add(lce.j(-3, horizontalScrollView));
                                }
                                ArrayList arrayList20 = ju9Var.e;
                                int size9 = arrayList20.size();
                                int i32 = 0;
                                while (i32 < size9) {
                                    Object obj11 = arrayList20.get(i32);
                                    i32++;
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = (TL_stars.TL_starGiftUnique) obj11;
                                    if (!tL_starGiftUnique3.my_sale) {
                                        arrayList14.add(q85.i(0, tL_starGiftUnique3, false, true, false, true, true));
                                    }
                                }
                                if (ju9Var.z || !ju9Var.A) {
                                    lce q3 = lce.q(10, 35);
                                    q3.v = 1;
                                    arrayList14.add(q3);
                                    lce q4 = lce.q(11, 35);
                                    q4.v = 1;
                                    arrayList14.add(q4);
                                    lce q5 = lce.q(12, 35);
                                    q5.v = 1;
                                    arrayList14.add(q5);
                                    lce q6 = lce.q(13, 35);
                                    q6.v = 1;
                                    arrayList14.add(q6);
                                    lce q7 = lce.q(14, 35);
                                    q7.v = 1;
                                    arrayList14.add(q7);
                                    lce q8 = lce.q(15, 35);
                                    q8.v = 1;
                                    arrayList14.add(q8);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 12:
                ((ArrayList) obj).add(lce.k(((zp5) this.b).S1));
                break;
            case 13:
                cw9 cw9Var = (cw9) this.b;
                ArrayList arrayList21 = (ArrayList) obj;
                arrayList21.add(lce.j(1, cw9Var.U1));
                arrayList21.add(lce.j(3, cw9Var.X1));
                if (cw9Var.c2 != null) {
                    arrayList21.add(lce.j(2, cw9Var.V1));
                    break;
                }
                break;
            case 14:
                uz9.T3((uz9[]) this.b, (ArrayList) obj, (wde) obj2);
                break;
            case 15:
                uz9 uz9Var = (uz9) this.b;
                ((Integer) obj).getClass();
                ArrayList arrayList22 = (ArrayList) obj2;
                ArrayList arrayList23 = uz9Var.w3;
                ArrayList arrayList24 = new ArrayList(arrayList22.size());
                int size10 = arrayList22.size();
                int i33 = 0;
                while (i33 < size10) {
                    Object obj12 = arrayList22.get(i33);
                    i33++;
                    Object obj13 = ((lce) obj12).H;
                    if (obj13 instanceof jn0) {
                        arrayList24.add((jn0) obj13);
                    }
                }
                if (arrayList24.size() >= 2) {
                    ArrayList arrayList25 = new ArrayList();
                    int size11 = arrayList24.size();
                    int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    int i35 = 0;
                    int i36 = 0;
                    while (i36 < size11) {
                        Object obj14 = arrayList24.get(i36);
                        i36++;
                        jn0 jn0Var = (jn0) obj14;
                        int indexOf = arrayList23.indexOf(jn0Var);
                        if (indexOf < 0) {
                            break;
                        } else {
                            int i37 = indexOf + 1;
                            if (uz9.C3(jn0Var) && !((TL_iv.pageBlockDetails) jn0Var.b).open) {
                                int V3 = uz9Var.V3(indexOf);
                                i37 = V3 >= arrayList23.size() ? arrayList23.size() : V3 + 1;
                            }
                            arrayList25.add(new ArrayList(arrayList23.subList(indexOf, i37)));
                            i34 = Math.min(i34, indexOf);
                            i4 = Math.max(i4, i37);
                            i35 += i37 - indexOf;
                        }
                    }
                    if (i35 == i4 - i34) {
                        ArrayList arrayList26 = new ArrayList(i35);
                        int size12 = arrayList25.size();
                        int i38 = 0;
                        while (i38 < size12) {
                            Object obj15 = arrayList25.get(i38);
                            i38++;
                            arrayList26.addAll((ArrayList) obj15);
                        }
                        for (int i39 = 0; i39 < arrayList26.size(); i39++) {
                            if (arrayList23.get(i34 + i39) != arrayList26.get(i39)) {
                                iy9 iy9Var2 = uz9Var.U3;
                                if (iy9Var2 != null) {
                                    iy9Var2.d();
                                }
                                for (int i40 = 0; i40 < arrayList26.size(); i40++) {
                                    arrayList23.set(i34 + i40, (jn0) arrayList26.get(i40));
                                }
                                jn0 jn0Var2 = uz9Var.d4;
                                ArrayList arrayList27 = uz9.D4;
                                if (jn0Var2 != null) {
                                    ArrayList arrayList28 = jn0Var2.k;
                                    int indexOf2 = arrayList23.indexOf(jn0Var2);
                                    if (indexOf2 >= 0) {
                                        ArrayList arrayList29 = indexOf2 > 0 ? ((jn0) arrayList23.get(indexOf2 - 1)).k : arrayList27;
                                        int i41 = indexOf2 + 1;
                                        if (i41 < arrayList23.size()) {
                                            arrayList27 = ((jn0) arrayList23.get(i41)).k;
                                        }
                                        if (arrayList29.size() < arrayList27.size()) {
                                            arrayList29 = arrayList27;
                                        }
                                        if (!arrayList28.equals(arrayList29)) {
                                            arrayList28.clear();
                                            arrayList28.addAll(arrayList29);
                                            z = true;
                                            boolean C2 = uz9Var.C2();
                                            i3 = 0;
                                            while (i3 < arrayList23.size()) {
                                                jn0 jn0Var3 = (jn0) arrayList23.get(i3);
                                                if (!jn0Var3.i && !uz9.C3(jn0Var3)) {
                                                    jn0 jn0Var4 = i3 > 0 ? (jn0) arrayList23.get(i3 - 1) : null;
                                                    int max2 = jn0Var4 != null ? Math.max(0, jn0Var4.c) : 0;
                                                    if (uz9.J3(jn0Var3.b)) {
                                                        jn0Var3.c = max2;
                                                        if (max2 > 0) {
                                                            jn0Var3.d = jn0Var4.d > 0 ? 1 : 0;
                                                            jn0Var3.e = false;
                                                            jn0Var3.f = false;
                                                        }
                                                    } else {
                                                        int i42 = jn0Var3.c;
                                                        max2++;
                                                        if (i42 > max2) {
                                                            jn0Var3.c = max2;
                                                        } else {
                                                            max2 = i42;
                                                        }
                                                    }
                                                    if (max2 <= 0) {
                                                        jn0Var3.c = 0;
                                                        jn0Var3.d = 0;
                                                        jn0Var3.e = false;
                                                        jn0Var3.f = false;
                                                    }
                                                }
                                                i3++;
                                            }
                                            uz9Var.C4();
                                            uz9Var.e2();
                                            if (!z || C2) {
                                                uz9Var.j3.O(true);
                                                uz9Var.I4();
                                            } else {
                                                uz9Var.I4();
                                            }
                                            iy9Var = uz9Var.U3;
                                            if (iy9Var == null) {
                                                iy9Var.h();
                                                break;
                                            }
                                        }
                                    }
                                }
                                z = false;
                                boolean C22 = uz9Var.C2();
                                i3 = 0;
                                while (i3 < arrayList23.size()) {
                                }
                                uz9Var.C4();
                                uz9Var.e2();
                                if (z) {
                                }
                                uz9Var.j3.O(true);
                                uz9Var.I4();
                                iy9Var = uz9Var.U3;
                                if (iy9Var == null) {
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 16:
                b(obj, obj2);
                break;
            case 17:
                ((ArrayList) obj).add(lce.k(((zp5) this.b).S1));
                break;
            case 18:
                c(obj, obj2);
                break;
            case 19:
                d(obj, obj2);
                break;
            case 20:
                e(obj, obj2);
                break;
            case 21:
                f(obj, obj2);
                break;
            case 22:
                wpa wpaVar = (wpa) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    wpaVar.getMessagesController().f4(updates, false);
                    break;
                }
                break;
            case 23:
                g(obj, obj2);
                break;
            case 24:
                h(obj, obj2);
                break;
            case 25:
                i(obj, obj2);
                break;
            case 26:
                j(obj, obj2);
                break;
            case 27:
                k(obj, obj2);
                break;
            case 28:
                l(obj, obj2);
                break;
            default:
                mib mibVar = (mib) this.b;
                ArrayList arrayList30 = (ArrayList) obj;
                arrayList30.add(lce.v(qo6.M0(2131743663, null)));
                ArrayList w = sgb.v(mibVar.a, false).w();
                if (w == null || w.isEmpty()) {
                    arrayList30.add(lce.p(31));
                    arrayList30.add(lce.p(31));
                    arrayList30.add(lce.p(31));
                    arrayList30.add(lce.p(31));
                    arrayList30.add(lce.p(31));
                } else {
                    int i43 = 0;
                    int i44 = 1;
                    for (int i45 = 0; i45 < w.size(); i45++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i45);
                        if (!tL_starsTopupOption.extended || mibVar.T1) {
                            arrayList30.add(iib.i(i45, i44, tL_starsTopupOption));
                            i44++;
                        } else {
                            i43++;
                        }
                    }
                    boolean z3 = mibVar.T1;
                    if (!z3 && i43 > 0) {
                        String M04 = qo6.M0(z3 ? 2131747410 : 2131747401, null);
                        boolean z4 = !mibVar.T1;
                        int i46 = eib.b;
                        lce M3 = lce.M(eib.class);
                        M3.d = -1;
                        M3.m = M04;
                        M3.f = z4;
                        M3.r = true;
                        arrayList30.add(M3);
                    }
                }
                arrayList30.add(lce.k(mibVar.R1));
                break;
        }
    }
}
