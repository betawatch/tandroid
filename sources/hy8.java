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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hy8 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hy8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        jba jbaVar = (jba) this.b;
        jbaVar.c = (Bitmap) obj;
        Paint paint = new Paint(1);
        jbaVar.e = paint;
        Bitmap bitmap = jbaVar.c;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        jbaVar.d = bitmapShader;
        paint.setShader(bitmapShader);
        jbaVar.f = new Matrix();
        za5 za5Var = jbaVar.h;
        za5Var.b((Bitmap) obj2);
        rn0.d(za5Var, jbaVar.s);
        ViewGroup viewGroup = jbaVar.H;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    private final void c(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        fja fjaVar = (fja) this.b;
        ArrayList arrayList = (ArrayList) obj;
        eja ejaVar = fjaVar.a2;
        eja ejaVar2 = fjaVar.Z1;
        TLRPC.User user = fjaVar.S1;
        eja ejaVar3 = fjaVar.Y1;
        if (ejaVar3 != null) {
            ArrayList arrayList2 = ejaVar3.d;
            if (ejaVar2 != null) {
                ArrayList arrayList3 = ejaVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(aee.h(fjaVar.a).e()));
                arrayList.add(zae.G(3, an.M(64.0f)));
                int i = 29;
                if (ejaVar != null && !TextUtils.isEmpty(ejaVar.c.q)) {
                    ArrayList arrayList4 = ejaVar.d;
                    int size = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList4.get(i2);
                        i2++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(cm3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(cm3.d(tLObject)));
                            zae x = zae.x(tLObject);
                            x.N(cm3.d(tLObject) == cm3.d(fjaVar.U1));
                            arrayList.add(x);
                        }
                    }
                    if (ejaVar.f) {
                        arrayList.add(zae.p(29));
                        arrayList.add(zae.p(29));
                        arrayList.add(zae.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(zae.k(fjaVar.X1));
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
                        if (cm3.d((TLObject) obj4) == cm3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(cm3.d(user)))) {
                                arrayList.add(zae.s(oo6.M0(xg2.V(fjaVar.R1) ? 2131752453 : 2131749141, null)));
                                hashSet.add(Long.valueOf(cm3.d(user)));
                                zae x2 = zae.x(user);
                                x2.N(cm3.d(user) == cm3.d(fjaVar.U1));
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
                    if (!hashSet.contains(Long.valueOf(cm3.d(tLObject2)))) {
                        if (z) {
                            arrayList.add(zae.s(oo6.M0(xg2.V(fjaVar.R1) ? 2131752453 : 2131749141, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(cm3.d(tLObject2)));
                        zae x3 = zae.x(tLObject2);
                        x3.N(cm3.d(tLObject2) == cm3.d(fjaVar.U1));
                        arrayList.add(x3);
                    }
                    i = i5;
                }
                int i6 = i;
                if (ejaVar3.f) {
                    arrayList.add(zae.p(i6));
                    arrayList.add(zae.p(i6));
                    arrayList.add(zae.p(i6));
                }
                if (user == null || hashSet.contains(Long.valueOf(cm3.d(user)))) {
                    z2 = true;
                } else {
                    arrayList.add(zae.s(oo6.M0(xg2.V(fjaVar.R1) ? 2131752213 : 2131749070, null)));
                    hashSet.add(Long.valueOf(cm3.d(user)));
                    zae x4 = zae.x(user);
                    x4.N(cm3.d(user) == cm3.d(fjaVar.U1));
                    arrayList.add(x4);
                    z2 = false;
                }
                int size4 = arrayList3.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj6 = arrayList3.get(i7);
                    i7++;
                    TLObject tLObject3 = (TLObject) obj6;
                    if (!hashSet.contains(Long.valueOf(cm3.d(tLObject3)))) {
                        if (z2) {
                            arrayList.add(zae.s(oo6.M0(xg2.V(fjaVar.R1) ? 2131752213 : 2131749070, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(cm3.d(tLObject3)));
                        zae x5 = zae.x(tLObject3);
                        x5.N(cm3.d(tLObject3) == cm3.d(fjaVar.U1));
                        arrayList.add(x5);
                    }
                }
                if (arrayList3.isEmpty() || !ejaVar2.f) {
                    return;
                }
                arrayList.add(zae.p(i6));
                arrayList.add(zae.p(i6));
                arrayList.add(zae.p(i6));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        eja ejaVar = (eja) this.b;
        ArrayList arrayList = ejaVar.e;
        ghc ghcVar = (ghc) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = ejaVar.a;
        ArrayList arrayList2 = ejaVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (ejaVar.r) {
                arrayList2.clear();
                ejaVar.r = false;
            }
            ejaVar.h = true;
            ejaVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        wp7.w1(i).q4(ghcVar.users, false);
        wp7.w1(i).j4(ghcVar.chats, false);
        if (ejaVar.r) {
            arrayList2.clear();
            ejaVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = ghcVar.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject f2 = wp7.w1(i).f2(cm3.n(channelParticipant.peer));
            if (f2 != null) {
                arrayList2.add(f2);
            }
        }
        if (ghcVar.participants.size() < 30) {
            ejaVar.h = true;
        }
        ejaVar.f = false;
        int size3 = arrayList.size();
        while (i2 < size3) {
            Object obj4 = arrayList.get(i2);
            i2++;
            ((Runnable) obj4).run();
        }
    }

    private final void e(Object obj, Object obj2) {
        lja ljaVar = (lja) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kfb kfbVar = ljaVar.S1;
        if (kfbVar == null) {
            return;
        }
        ArrayList arrayList2 = kfbVar.l;
        arrayList.add(zae.F(an.M(16.0f)));
        if (kfbVar.i && arrayList2.isEmpty()) {
            zae q = zae.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            zae q2 = zae.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            zae q3 = zae.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            zae q4 = zae.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            zae q5 = zae.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            zae q6 = zae.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            zae q7 = zae.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            zae q8 = zae.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            zae q9 = zae.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(ljaVar.R1))) {
                    zae j = p85.j(savedStarGift, true, false);
                    HashSet hashSet = ljaVar.T1;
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
            if (kfbVar.i || !kfbVar.j) {
                while (true) {
                    if (i >= (i2 <= 0 ? 3 : i2)) {
                        break;
                    }
                    i++;
                    zae q10 = zae.q(i, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(zae.F(an.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        TL_stories.StoryItem storyItem;
        oja ojaVar = (oja) this.b;
        ArrayList arrayList = (ArrayList) obj;
        int i = ojaVar.V1;
        gob gobVar = ojaVar.T1;
        if (gobVar == null) {
            return;
        }
        arrayList.add(zae.F(an.M(16.0f)));
        ArrayList arrayList2 = gobVar.i;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = i;
        int i4 = 0;
        while (i4 < size) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            hh7 hh7Var = (hh7) obj3;
            int i5 = lqb.c;
            zae M = zae.M(lqb.class);
            M.v = 1;
            M.A = 0;
            M.H = hh7Var;
            M.C = (hh7Var == null || (storyItem = hh7Var.l) == null) ? -1L : storyItem.id;
            M.f = true;
            M.w = i;
            M.N(ojaVar.U1.containsKey(Integer.valueOf(hh7Var.i1())));
            M.v = 1;
            arrayList.add(M);
            i3--;
            if (i3 == 0) {
                i3 = i;
            }
        }
        if (gobVar.k() || !gobVar.r) {
            while (true) {
                if (i2 >= (i3 <= 0 ? i : i3)) {
                    break;
                }
                i2++;
                zae q = zae.q(i2, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(zae.F(an.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        ((jta) this.b).j0((ArrayList) obj);
    }

    private final void h(Object obj, Object obj2) {
        v8b v8bVar = (v8b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LinearLayout linearLayout = v8bVar.S1;
        if (linearLayout != null) {
            arrayList.add(zae.k(linearLayout));
        }
        LinearLayout linearLayout2 = v8bVar.T1;
        if (linearLayout2 != null) {
            arrayList.add(zae.k(linearLayout2));
        }
    }

    private final void i(Object obj, Object obj2) {
        j9b j9bVar = (j9b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = j9bVar.X1;
        boolean z = j9bVar.o2;
        yg0 yg0Var = j9bVar.a2;
        ArrayList arrayList3 = j9bVar.V1;
        ArrayList arrayList4 = j9bVar.U1;
        yg0 yg0Var2 = j9bVar.Z1;
        yg0 yg0Var3 = j9bVar.Y1;
        ArrayList arrayList5 = j9bVar.W1;
        if (arrayList5 == null || arrayList4 == null || arrayList3 == null) {
            return;
        }
        arrayList.add(zae.F(an.M(315.0f)));
        int i = 0;
        yg0Var3.a = 0;
        yg0Var3.e();
        yg0Var2.a = 0;
        yg0Var2.e();
        yg0Var.a = 0;
        yg0Var.e();
        int i2 = j9bVar.d2.s;
        if (i2 == 0) {
            arrayList.add(zae.g(an.X2(oo6.H(',', z ? "GiftPreviewCountModelsCrafting" : "GiftPreviewCountModels", arrayList5.size()))));
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList5.get(i3);
                i3++;
                arrayList.add(g9b.i(i2, new f9b((TL_stars.starGiftAttributeBackdrop) yg0Var3.e(), (TL_stars.starGiftAttributePattern) yg0Var2.e(), (TL_stars.starGiftAttributeModel) obj3)));
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(zae.g(an.X2(oo6.H(',', z ? "GiftPreviewCountModelsCrafting2" : "GiftPreviewCountModels", arrayList5.size()))));
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                arrayList.add(g9b.i(i2, new f9b((TL_stars.starGiftAttributeBackdrop) yg0Var3.e(), (TL_stars.starGiftAttributePattern) yg0Var2.e(), (TL_stars.starGiftAttributeModel) obj4)));
            }
            return;
        }
        if (i2 == 1) {
            arrayList.add(zae.g(an.X2(oo6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj5 = arrayList4.get(i);
                i++;
                arrayList.add(g9b.i(i2, new f9b((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) yg0Var2.e(), (TL_stars.starGiftAttributeModel) yg0Var.e())));
            }
            return;
        }
        if (i2 == 2) {
            arrayList.add(zae.g(an.X2(oo6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj6 = arrayList3.get(i);
                i++;
                arrayList.add(g9b.i(i2, new f9b((TL_stars.starGiftAttributeBackdrop) yg0Var3.e(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) yg0Var.e())));
            }
        }
    }

    private final void j(Object obj, Object obj2) {
        ((xhb) this.b).N0((ArrayList) obj, (kce) obj2);
    }

    private final void k(Object obj, Object obj2) {
        ihb ihbVar = (ihb) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(zae.k(ihbVar.R1));
        arrayList.add(zae.v(oo6.M0(2131743663, null)));
        ArrayList r = tfb.v(ihbVar.a, false).r();
        if (r == null || r.isEmpty()) {
            arrayList.add(zae.p(31));
            arrayList.add(zae.p(31));
            arrayList.add(zae.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < r.size(); i3++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i3);
                if (ihbVar.W1 || !tL_starsGiftOption.extended) {
                    int i4 = i2 + 1;
                    int i5 = jhb.b;
                    zae M = zae.M(jhb.class);
                    M.d = i3;
                    M.A = i2;
                    long j = tL_starsGiftOption.stars;
                    M.C = j;
                    M.m = oo6.H(' ', "StarsCount", (int) j);
                    M.n = tL_starsGiftOption.loadingStorePrice ? null : vk0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    M.H = tL_starsGiftOption;
                    arrayList.add(M);
                    i2 = i4;
                } else {
                    i++;
                }
            }
            boolean z = ihbVar.W1;
            if (!z && i > 0) {
                String M0 = oo6.M0(z ? 2131747410 : 2131747401, null);
                boolean z2 = !ihbVar.W1;
                int i6 = fhb.b;
                zae M2 = zae.M(fhb.class);
                M2.d = -1;
                M2.m = M0;
                M2.f = z2;
                M2.r = true;
                arrayList.add(M2);
            }
        }
        arrayList.add(zae.k(ihbVar.S1));
    }

    private final void l(Object obj, Object obj2) {
        mhb mhbVar = (mhb) this.b;
        ArrayList arrayList = (ArrayList) obj;
        long j = mhbVar.R1;
        vt0 vt0Var = mhbVar.S1;
        arrayList.add(zae.m(vt0Var));
        boolean z = mhbVar.X1;
        if (z) {
            arrayList.add(zae.v(oo6.M0(2131743663, null)));
        }
        ArrayList w = tfb.v(mhbVar.a, false).w();
        if (z) {
            if (w == null || w.isEmpty()) {
                arrayList.add(zae.p(31));
                arrayList.add(zae.p(31));
                arrayList.add(zae.p(31));
            } else {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !mhbVar.Z1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(jhb.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(zae.k(vt0Var));
                    arrayList.add(zae.v(oo6.M0(2131743663, null)));
                    int i5 = 0;
                    for (int i6 = 0; i6 < w.size(); i6++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i6);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(jhb.i(i6, i3, tL_starsTopupOption2));
                            i5++;
                            i3++;
                        }
                    }
                    if (i5 == 0) {
                        int i7 = 0;
                        while (i7 < w.size()) {
                            arrayList.add(jhb.i(i7, i3, (TL_stars.TL_starsTopupOption) w.get(i7)));
                            i7++;
                            i3++;
                        }
                        boolean z3 = mhbVar.Z1;
                        if (!z3 && i2 > 0) {
                            String M0 = oo6.M0(z3 ? 2131747410 : 2131747401, null);
                            boolean z4 = !mhbVar.Z1;
                            int i8 = fhb.b;
                            zae M = zae.M(fhb.class);
                            M.d = -1;
                            M.m = M0;
                            M.f = z4;
                            M.r = true;
                            arrayList.add(M);
                        }
                    } else {
                        mhbVar.Z1 = true;
                    }
                } else if (i > 0) {
                    boolean z5 = mhbVar.Z1;
                    if (!z5 && i2 > 0) {
                        String M02 = oo6.M0(z5 ? 2131747410 : 2131747401, null);
                        boolean z6 = !mhbVar.Z1;
                        int i9 = fhb.b;
                        zae M2 = zae.M(fhb.class);
                        M2.d = -1;
                        M2.m = M02;
                        M2.f = z6;
                        M2.r = true;
                        arrayList.add(M2);
                    }
                } else {
                    int i10 = 0;
                    while (i10 < w.size()) {
                        arrayList.add(jhb.i(i10, i3, (TL_stars.TL_starsTopupOption) w.get(i10)));
                        i10++;
                        i3++;
                    }
                }
            }
        }
        arrayList.add(zae.k(mhbVar.T1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02b2  */
    @Override // xfe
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
        jx9 jx9Var;
        int i4 = -1;
        int i5 = 1;
        switch (this.a) {
            case 0:
                ArrayList arrayList3 = (ArrayList) obj;
                sjb sjbVar = ((iy8) this.b).S1;
                if (sjbVar != null) {
                    arrayList3.add(zae.F(an.M(12.0f)));
                    arrayList3.add(zae.h(0, 0, sjbVar));
                    break;
                }
                break;
            case 1:
                ((x0) this.b).a((joc) obj);
                break;
            case 2:
                gz8 gz8Var = (gz8) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                String M0 = oo6.M0(2131754229, null);
                zae zaeVar = new zae(2);
                zaeVar.m = M0;
                zaeVar.k = R.raw.bubble;
                arrayList4.add(zaeVar);
                zae i6 = zae.i(1, oo6.M0(2131754230, null));
                i6.N(gz8Var.n);
                arrayList4.add(i6);
                arrayList4.add(zae.D(2, null));
                if (gz8Var.n) {
                    arrayList4.add(zae.v(oo6.M0(2131746441, null)));
                    int[] a = h5b.a(new int[]{0, 10, 50, 100, q28.d3, q28.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) gz8Var.getMessagesController().r4.X1.f());
                    le8 le8Var = new le8((byte) 14);
                    g5b g5bVar = new g5b();
                    g5bVar.c = a;
                    g5bVar.d = (byte) 20;
                    g5bVar.e = le8Var;
                    gz8Var.b.d((int) Utilities.k(gz8Var.r, 10000L, 0L), g5bVar, new sh7(gz8Var, (byte) 18));
                    arrayList4.add(zae.j(3, gz8Var.b));
                    arrayList4.add(zae.D(4, gz8Var.r > 0 ? gz8Var.i0() : null));
                    TLRPC.Chat O0 = gz8Var.getMessagesController().O0(Long.valueOf(gz8Var.a));
                    if (O0 != null && !TextUtils.isEmpty(xg2.K(O0, false))) {
                        gz8Var.c.setLink(gz8Var.getMessagesController().S2 + "/" + xg2.K(O0, false) + "?direct");
                        arrayList4.add(zae.v(oo6.M0(2131752318, null)));
                        arrayList4.add(zae.j(5, gz8Var.c));
                        break;
                    }
                }
                break;
            case 3:
                kz8 kz8Var = (kz8) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                ArrayList arrayList6 = kz8Var.e;
                ArrayList arrayList7 = kz8Var.n;
                if (kz8Var.d == null) {
                    arrayList5.add(zae.q(-1, 7));
                    arrayList5.add(zae.q(-2, 7));
                    arrayList5.add(zae.q(-3, 7));
                    kz8Var.U = false;
                    break;
                } else {
                    boolean isEmpty = TextUtils.isEmpty(kz8Var.x);
                    if (isEmpty) {
                        if (!arrayList6.isEmpty()) {
                            arrayList5.add(zae.s(oo6.M0(2131745284, null)));
                        }
                        int size = arrayList6.size();
                        int i7 = 0;
                        while (i7 < size) {
                            Object obj3 = arrayList6.get(i7);
                            i7++;
                            zae zaeVar2 = new zae(33);
                            zaeVar2.H = (hh7) obj3;
                            arrayList5.add(zaeVar2);
                        }
                    } else {
                        if (!arrayList7.isEmpty()) {
                            arrayList5.add(zae.s(oo6.M0(2131745285, null)));
                        }
                        int size2 = arrayList7.size();
                        int i8 = 0;
                        while (i8 < size2) {
                            Object obj4 = arrayList7.get(i8);
                            i8++;
                            zae zaeVar3 = new zae(33);
                            zaeVar3.H = (hh7) obj4;
                            arrayList5.add(zaeVar3);
                        }
                    }
                    if (kz8Var.w || ((kz8Var.Q && !kz8Var.R) || (!isEmpty && !arrayList7.isEmpty() && !kz8Var.s))) {
                        arrayList5.add(zae.q(kz8Var.P * 3, 7));
                        arrayList5.add(zae.q((kz8Var.P * 3) + 1, 7));
                        arrayList5.add(zae.q((kz8Var.P * 3) + 2, 7));
                    }
                    kz8Var.U = arrayList5.isEmpty();
                    break;
                }
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                yfc yfcVar = (yfc) obj;
                if (yfcVar != null) {
                    privacySettingsActivity.e = yfcVar.passkeys;
                    privacySettingsActivity.N0(true);
                    break;
                }
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                RectF rectF = ProfileActivity.o7;
                za5 za5Var = profileActivity.f7;
                za5Var.b((Bitmap) obj2);
                rn0.d(za5Var, profileActivity.fragmentView);
                profileActivity.g7.d();
                break;
            case 6:
                la9 la9Var = (la9) this.b;
                ArrayList arrayList8 = (ArrayList) obj;
                bqd bqdVar = la9Var.c;
                vxa vxaVar = la9Var.a;
                kfb kfbVar = la9Var.e;
                if (kfbVar != null) {
                    if ((!kfbVar.e || kfbVar.g != 783) && kfbVar.l.size() <= 0) {
                        kfb kfbVar2 = la9Var.e;
                        if (kfbVar2.j && !kfbVar2.i) {
                        }
                    }
                    kfb kfbVar3 = la9Var.e;
                    int max = Math.max(1, (kfbVar3 == null || (i = kfbVar3.n) == 0) ? 3 : Math.min(3, i));
                    kfb kfbVar4 = la9Var.e;
                    if (kfbVar4 != null) {
                        ArrayList arrayList9 = kfbVar4.l;
                        int size3 = arrayList9.size();
                        int i9 = 3;
                        int i10 = 0;
                        while (i10 < size3) {
                            Object obj5 = arrayList9.get(i10);
                            i10++;
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj5;
                            zae j = p85.j(savedStarGift, false, la9Var.d);
                            j.h = la9Var.h && (la9Var.e != vxaVar.d || savedStarGift.pinned_to_top);
                            arrayList8.add(j);
                            i9--;
                            if (i9 == 0) {
                                i9 = 3;
                            }
                        }
                        f = 12.0f;
                        kfb kfbVar5 = la9Var.e;
                        if (kfbVar5.i || !kfbVar5.j) {
                            int i11 = 0;
                            while (true) {
                                if (i11 < (i9 <= 0 ? 3 : i9)) {
                                    i11++;
                                    zae q = zae.q(i11, 34);
                                    q.v = 1;
                                    arrayList8.add(q);
                                }
                            }
                        }
                    } else {
                        f = 12.0f;
                    }
                    if (vxaVar.d == la9Var.e) {
                        arrayList8.add(zae.F(an.M(20.0f)));
                        if (vxaVar.c == aee.h(la9Var.b).e()) {
                            int i12 = fqd.t6;
                            int u0 = fqd.u0(i12, bqdVar);
                            String M02 = oo6.M0(2131746235, null);
                            int M = an.M(24.0f);
                            int i13 = ma9.b;
                            zae M2 = zae.M(ma9.class);
                            M2.m = M02;
                            M2.A = 17;
                            M2.C = u0;
                            M2.B = 14.0f;
                            M2.i = M;
                            M2.k = 0;
                            M2.r = false;
                            M2.H = bqdVar;
                            M2.I = Integer.valueOf(i12);
                            arrayList8.add(M2);
                        }
                        arrayList8.add(zae.F(an.M(82.0f)));
                    } else if (!arrayList8.isEmpty()) {
                        arrayList8.add(zae.F(an.M(82.0f)));
                    }
                    if (!arrayList8.isEmpty()) {
                        arrayList8.add(0, zae.F(an.M(la9Var.M ? 42.0f : f)));
                    }
                    if (la9Var.f.getSpanCount() != max) {
                        an.h3(new x99(la9Var, max, (byte) 1));
                    }
                    vxaVar.s();
                    vxaVar.post(new r99(vxaVar, (byte) 3));
                    break;
                }
                break;
            case 7:
                gc9 gc9Var = (gc9) this.b;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                if (!gc9Var.W && !gc9Var.V) {
                    gc9Var.K = bitmap;
                    gc9Var.n.invalidate();
                    gc9Var.d();
                    gc9Var.I.b(bitmap2);
                    gc9Var.h.post(new cc9(gc9Var, (byte) 1));
                    break;
                } else {
                    bitmap.recycle();
                    bitmap2.recycle();
                    break;
                }
                break;
            case 8:
                ef9 ef9Var = (ef9) this.b;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                ArrayList arrayList10 = ef9Var.e;
                ef9Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    ef9Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        ef9Var.b.serializeToStream(serializedData);
                        wp7.w1(ef9Var.a).d4.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        lk4.g(e, true);
                    }
                }
                ef9Var.d = shareThemeBackdrops != null;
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
                zr9 zr9Var = (zr9) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                qce qceVar = zr9Var.f;
                as9 as9Var = zr9Var.w;
                ArrayList arrayList13 = as9Var.q1;
                dr0 dr0Var = zr9Var.h;
                if (dr0Var.getMeasuredHeight() <= 0) {
                    dr0Var.measure(View.MeasureSpec.makeMeasureSpec(an.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(120.0f), TLObject.FLAG_31));
                }
                zae F = zae.F(dr0Var.getMeasuredHeight());
                F.d = -1;
                F.t = true;
                arrayList12.add(F);
                int measuredHeight = (int) ((dr0Var.getMeasuredHeight() / an.p) + 0.0f);
                lhc lhcVar = zr9Var.b;
                if (lhcVar != null || zr9Var.c != null || zr9Var.d != null) {
                    if (lhcVar != null || zr9Var.c != null) {
                        Context context = zr9Var.getContext();
                        int i15 = fqd.F6;
                        int i16 = as9.u1;
                        mr5 mr5Var = new mr5(context, i15, 21, 0, 0, false, false, as9Var.K0);
                        lhc lhcVar2 = zr9Var.b;
                        if (lhcVar2 != null) {
                            mr5Var.setText(lhcVar2.title);
                        } else {
                            h6c h6cVar = zr9Var.c;
                            if (h6cVar != null) {
                                mr5Var.setText(h6cVar.title);
                            }
                        }
                        hrd.h(fqd.b5, as9Var.K0, mr5Var);
                        zae k = zae.k(mr5Var);
                        k.d = -2;
                        arrayList12.add(k);
                        measuredHeight += 40;
                    }
                    if (zr9Var.b != null) {
                        for (int i17 = 0; i17 < zr9Var.b.options.size(); i17++) {
                            zae zaeVar4 = new zae(30);
                            zaeVar4.m = zr9Var.b.options.get(i17).text;
                            zaeVar4.k = R.drawable.msg_arrowright;
                            zaeVar4.d = i17;
                            arrayList12.add(zaeVar4);
                            measuredHeight += 50;
                        }
                    } else if (zr9Var.c != null) {
                        for (int i18 = 0; i18 < zr9Var.c.options.size(); i18++) {
                            zae zaeVar5 = new zae(30);
                            zaeVar5.m = zr9Var.c.options.get(i18).text;
                            zaeVar5.k = R.drawable.msg_arrowright;
                            zaeVar5.d = i18;
                            arrayList12.add(zaeVar5);
                            measuredHeight += 50;
                        }
                    } else if (zr9Var.d != null) {
                        if (zr9Var.n == null) {
                            Context context2 = zr9Var.getContext();
                            int i19 = as9.u1;
                            gh1 gh1Var = new gh1(zr9Var, context2, as9Var.K0);
                            zr9Var.n = gh1Var;
                            gh1Var.setShowLimitWhenNear(100);
                        }
                        zr9Var.n.d.setHint(oo6.M0(zr9Var.d.optional ? 2131745798 : 2131745804, null));
                        zae k2 = zae.k(zr9Var.n);
                        k2.d = -3;
                        arrayList12.add(k2);
                        long j2 = as9Var.s1;
                        if (arrayList13 != null && !arrayList13.isEmpty()) {
                            arrayList12.add(zae.E(oo6.M0(arrayList13.size() > 1 ? 2131745800 : 2131745803, null)));
                        } else if (cm3.D(j2)) {
                            arrayList12.add(zae.E(oo6.M0(2131745799, null)));
                        } else if (xg2.V(wp7.w1(as9Var.a).O0(Long.valueOf(-j2)))) {
                            arrayList12.add(zae.E(oo6.M0(2131745802, null)));
                        } else {
                            arrayList12.add(zae.E(oo6.M0(2131745801, null)));
                        }
                        if (zr9Var.r == null) {
                            y71 y71Var = new y71(as9Var.K0, zr9Var.getContext(), true);
                            zr9Var.s = y71Var;
                            y71Var.i(oo6.M0(2131745797, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(zr9Var.getContext());
                            zr9Var.r = frameLayout;
                            hrd.h(fqd.b5, as9Var.K0, frameLayout);
                            zr9Var.r.addView(zr9Var.s, hyg.d(-1, 48.0f, q28.D1, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(zr9Var.getContext());
                            hrd.h(fqd.X6, as9Var.K0, view);
                            zr9Var.r.addView(view, hyg.a(-1.0f, 1.0f / an.p, 48));
                        }
                        zr9Var.s.setEnabled(zr9Var.d.optional || !TextUtils.isEmpty(zr9Var.n.getText()));
                        zr9Var.s.setOnClickListener(new py8(zr9Var, (byte) 13));
                        zae k3 = zae.k(zr9Var.r);
                        k3.d = -4;
                        arrayList12.add(k3);
                        measuredHeight += q28.w1;
                    }
                    ((zae) w50.g(1, arrayList12)).j = true;
                    if (as9Var.n1 && zr9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(zr9Var.getContext());
                        Drawable mutate = zr9Var.getContext().getResources().getDrawable(R.drawable.greydivider).mutate();
                        hrd.x(frameLayout2, mutate, fqd.V6, as9Var.K0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        hrd.x(frameLayout2, colorDrawable, fqd.U6, as9Var.K0, PorterDuff.Mode.SRC_IN);
                        jr2 jr2Var = new jr2(colorDrawable, mutate, 0, 0);
                        jr2Var.x = true;
                        frameLayout2.setBackground(jr2Var);
                        nj6 nj6Var = new nj6(zr9Var.getContext(), null);
                        nj6Var.setTextSize(1, 14.0f);
                        nj6Var.setText(an.M2(oo6.M0(2131745795, null), as9Var.K0, null));
                        hrd.X(nj6Var, fqd.u6, as9Var.K0);
                        nj6Var.setGravity(17);
                        frameLayout2.addView(nj6Var, hyg.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        zae k4 = zae.k(frameLayout2);
                        k4.d = -3;
                        arrayList12.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (qceVar != null) {
                    int i20 = as9.u1;
                    if (as9Var.b.getMeasuredHeight() - an.m < an.M(measuredHeight)) {
                        qceVar.i3.j1(false);
                        break;
                    } else {
                        Collections.reverse(arrayList12);
                        qceVar.i3.j1(true);
                        break;
                    }
                }
                break;
            case 10:
                ((vt9) this.b).l0((ArrayList) obj);
                break;
            case 11:
                ut9 ut9Var = (ut9) this.b;
                ArrayList arrayList14 = (ArrayList) obj;
                HashSet hashSet = ut9Var.e2;
                tt9 tt9Var = ut9Var.S1;
                if (tt9Var != null) {
                    kt9 kt9Var = tt9Var.d;
                    kfb kfbVar6 = tt9Var.c;
                    if (kfbVar6 != null) {
                        ArrayList arrayList15 = kfbVar6.l;
                        if (kt9Var != null) {
                            int currentTime = ConnectionsManager.getInstance(ut9Var.a).getCurrentTime();
                            arrayList14.add(zae.u(-1, oo6.M0(2131749633, null)));
                            ArrayList arrayList16 = new ArrayList();
                            le5 le5Var = tt9Var.e;
                            if (le5Var != null) {
                                ArrayList arrayList17 = le5Var.a;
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
                                            if (tL_starGiftUnique.gift_id != tt9Var.b || w88.p(tL_starGiftUnique) || tt9Var.e.e(nftitem.address)) {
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
                                    arrayList14.add(p85.i(0, tL_starGiftUnique2, false, true, false, false, true));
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
                                if (!hashSet.contains(Long.valueOf(savedStarGift2.gift.id)) && !w88.p(savedStarGift2.gift)) {
                                    boolean z2 = savedStarGift2.can_craft_at <= currentTime ? i23 : 0;
                                    zae i28 = p85.i(0, savedStarGift2.gift, false, true, false, false, true);
                                    i28.g = z2;
                                    arrayList14.add(i28);
                                    i25++;
                                    i24 = 0;
                                }
                            }
                            if (kfbVar6.i || !kfbVar6.j) {
                                int i29 = i25 % 3;
                                int i30 = 6 - i29;
                                int i31 = 0;
                                while (i31 < i30) {
                                    zae q2 = zae.q((i31 - i29) + 1, 35);
                                    q2.v = i23;
                                    arrayList14.add(q2);
                                    i31++;
                                    i23 = 1;
                                }
                            } else if (i24 != 0) {
                                arrayList14.add(zae.g(oo6.M0(2131749632, null)));
                            }
                            if (kt9Var.f > 0 || ut9Var.h2) {
                                ut9Var.h2 = true;
                                String M03 = oo6.M0(2131749635, null);
                                zae zaeVar6 = new zae(42);
                                zaeVar6.d = -2;
                                zaeVar6.p = M03;
                                arrayList14.add(zaeVar6);
                                HorizontalScrollView horizontalScrollView = ut9Var.T1;
                                if (horizontalScrollView != null) {
                                    arrayList14.add(zae.j(-3, horizontalScrollView));
                                }
                                ArrayList arrayList20 = kt9Var.e;
                                int size9 = arrayList20.size();
                                int i32 = 0;
                                while (i32 < size9) {
                                    Object obj11 = arrayList20.get(i32);
                                    i32++;
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = (TL_stars.TL_starGiftUnique) obj11;
                                    if (!tL_starGiftUnique3.my_sale) {
                                        arrayList14.add(p85.i(0, tL_starGiftUnique3, false, true, false, true, true));
                                    }
                                }
                                if (kt9Var.z || !kt9Var.A) {
                                    zae q3 = zae.q(10, 35);
                                    q3.v = 1;
                                    arrayList14.add(q3);
                                    zae q4 = zae.q(11, 35);
                                    q4.v = 1;
                                    arrayList14.add(q4);
                                    zae q5 = zae.q(12, 35);
                                    q5.v = 1;
                                    arrayList14.add(q5);
                                    zae q6 = zae.q(13, 35);
                                    q6.v = 1;
                                    arrayList14.add(q6);
                                    zae q7 = zae.q(14, 35);
                                    q7.v = 1;
                                    arrayList14.add(q7);
                                    zae q8 = zae.q(15, 35);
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
                ((ArrayList) obj).add(zae.k(((xp5) this.b).S1));
                break;
            case 13:
                dv9 dv9Var = (dv9) this.b;
                ArrayList arrayList21 = (ArrayList) obj;
                arrayList21.add(zae.j(1, dv9Var.U1));
                arrayList21.add(zae.j(3, dv9Var.X1));
                if (dv9Var.c2 != null) {
                    arrayList21.add(zae.j(2, dv9Var.V1));
                    break;
                }
                break;
            case 14:
                uy9.T3((uy9[]) this.b, (ArrayList) obj, (kce) obj2);
                break;
            case 15:
                uy9 uy9Var = (uy9) this.b;
                ((Integer) obj).getClass();
                ArrayList arrayList22 = (ArrayList) obj2;
                ArrayList arrayList23 = uy9Var.w3;
                ArrayList arrayList24 = new ArrayList(arrayList22.size());
                int size10 = arrayList22.size();
                int i33 = 0;
                while (i33 < size10) {
                    Object obj12 = arrayList22.get(i33);
                    i33++;
                    Object obj13 = ((zae) obj12).H;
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
                            if (uy9.C3(jn0Var) && !((TL_iv.pageBlockDetails) jn0Var.b).open) {
                                int V3 = uy9Var.V3(indexOf);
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
                                jx9 jx9Var2 = uy9Var.U3;
                                if (jx9Var2 != null) {
                                    jx9Var2.d();
                                }
                                for (int i40 = 0; i40 < arrayList26.size(); i40++) {
                                    arrayList23.set(i34 + i40, (jn0) arrayList26.get(i40));
                                }
                                jn0 jn0Var2 = uy9Var.d4;
                                ArrayList arrayList27 = uy9.D4;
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
                                            boolean C2 = uy9Var.C2();
                                            i3 = 0;
                                            while (i3 < arrayList23.size()) {
                                                jn0 jn0Var3 = (jn0) arrayList23.get(i3);
                                                if (!jn0Var3.i && !uy9.C3(jn0Var3)) {
                                                    jn0 jn0Var4 = i3 > 0 ? (jn0) arrayList23.get(i3 - 1) : null;
                                                    int max2 = jn0Var4 != null ? Math.max(0, jn0Var4.c) : 0;
                                                    if (uy9.J3(jn0Var3.b)) {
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
                                            uy9Var.C4();
                                            uy9Var.e2();
                                            if (!z || C2) {
                                                uy9Var.j3.O(true);
                                                uy9Var.I4();
                                            } else {
                                                uy9Var.I4();
                                            }
                                            jx9Var = uy9Var.U3;
                                            if (jx9Var == null) {
                                                jx9Var.h();
                                                break;
                                            }
                                        }
                                    }
                                }
                                z = false;
                                boolean C22 = uy9Var.C2();
                                i3 = 0;
                                while (i3 < arrayList23.size()) {
                                }
                                uy9Var.C4();
                                uy9Var.e2();
                                if (z) {
                                }
                                uy9Var.j3.O(true);
                                uy9Var.I4();
                                jx9Var = uy9Var.U3;
                                if (jx9Var == null) {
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
                ((ArrayList) obj).add(zae.k(((xp5) this.b).S1));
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
                xoa xoaVar = (xoa) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    xoaVar.getMessagesController().f4(updates, false);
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
                nhb nhbVar = (nhb) this.b;
                ArrayList arrayList30 = (ArrayList) obj;
                arrayList30.add(zae.v(oo6.M0(2131743663, null)));
                ArrayList w = tfb.v(nhbVar.a, false).w();
                if (w == null || w.isEmpty()) {
                    arrayList30.add(zae.p(31));
                    arrayList30.add(zae.p(31));
                    arrayList30.add(zae.p(31));
                    arrayList30.add(zae.p(31));
                    arrayList30.add(zae.p(31));
                } else {
                    int i43 = 0;
                    int i44 = 1;
                    for (int i45 = 0; i45 < w.size(); i45++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i45);
                        if (!tL_starsTopupOption.extended || nhbVar.T1) {
                            arrayList30.add(jhb.i(i45, i44, tL_starsTopupOption));
                            i44++;
                        } else {
                            i43++;
                        }
                    }
                    boolean z3 = nhbVar.T1;
                    if (!z3 && i43 > 0) {
                        String M04 = oo6.M0(z3 ? 2131747410 : 2131747401, null);
                        boolean z4 = !nhbVar.T1;
                        int i46 = fhb.b;
                        zae M3 = zae.M(fhb.class);
                        M3.d = -1;
                        M3.m = M04;
                        M3.f = z4;
                        M3.r = true;
                        arrayList30.add(M3);
                    }
                }
                arrayList30.add(zae.k(nhbVar.R1));
                break;
        }
    }
}
