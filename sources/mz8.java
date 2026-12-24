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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mz8 implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mz8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        qca qcaVar = (qca) this.b;
        qcaVar.c = (Bitmap) obj;
        Paint paint = new Paint(1);
        qcaVar.e = paint;
        Bitmap bitmap = qcaVar.c;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        qcaVar.d = bitmapShader;
        paint.setShader(bitmapShader);
        qcaVar.f = new Matrix();
        gb5 gb5Var = qcaVar.h;
        gb5Var.b((Bitmap) obj2);
        vn0.d(gb5Var, qcaVar.s);
        ViewGroup viewGroup = qcaVar.H;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    private final void c(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        nka nkaVar = (nka) this.b;
        ArrayList arrayList = (ArrayList) obj;
        mka mkaVar = nkaVar.a2;
        mka mkaVar2 = nkaVar.Z1;
        TLRPC.User user = nkaVar.S1;
        mka mkaVar3 = nkaVar.Y1;
        if (mkaVar3 != null) {
            ArrayList arrayList2 = mkaVar3.d;
            if (mkaVar2 != null) {
                ArrayList arrayList3 = mkaVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(hwc.h(nkaVar.a).e()));
                arrayList.add(htc.G(3, cn.M(64.0f)));
                int i = 29;
                if (mkaVar != null && !TextUtils.isEmpty(mkaVar.c.q)) {
                    ArrayList arrayList4 = mkaVar.d;
                    int size = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList4.get(i2);
                        i2++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(km3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(km3.d(tLObject)));
                            htc x = htc.x(tLObject);
                            x.N(km3.d(tLObject) == km3.d(nkaVar.U1));
                            arrayList.add(x);
                        }
                    }
                    if (mkaVar.f) {
                        arrayList.add(htc.p(29));
                        arrayList.add(htc.p(29));
                        arrayList.add(htc.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(htc.k(nkaVar.X1));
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
                        if (km3.d((TLObject) obj4) == km3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(km3.d(user)))) {
                                arrayList.add(htc.s(xo6.M0(hh2.V(nkaVar.R1) ? 2131752453 : 2131749138, null)));
                                hashSet.add(Long.valueOf(km3.d(user)));
                                htc x2 = htc.x(user);
                                x2.N(km3.d(user) == km3.d(nkaVar.U1));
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
                    if (!hashSet.contains(Long.valueOf(km3.d(tLObject2)))) {
                        if (z) {
                            arrayList.add(htc.s(xo6.M0(hh2.V(nkaVar.R1) ? 2131752453 : 2131749138, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(km3.d(tLObject2)));
                        htc x3 = htc.x(tLObject2);
                        x3.N(km3.d(tLObject2) == km3.d(nkaVar.U1));
                        arrayList.add(x3);
                    }
                    i = i5;
                }
                int i6 = i;
                if (mkaVar3.f) {
                    arrayList.add(htc.p(i6));
                    arrayList.add(htc.p(i6));
                    arrayList.add(htc.p(i6));
                }
                if (user == null || hashSet.contains(Long.valueOf(km3.d(user)))) {
                    z2 = true;
                } else {
                    arrayList.add(htc.s(xo6.M0(hh2.V(nkaVar.R1) ? 2131752213 : 2131749067, null)));
                    hashSet.add(Long.valueOf(km3.d(user)));
                    htc x4 = htc.x(user);
                    x4.N(km3.d(user) == km3.d(nkaVar.U1));
                    arrayList.add(x4);
                    z2 = false;
                }
                int size4 = arrayList3.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj6 = arrayList3.get(i7);
                    i7++;
                    TLObject tLObject3 = (TLObject) obj6;
                    if (!hashSet.contains(Long.valueOf(km3.d(tLObject3)))) {
                        if (z2) {
                            arrayList.add(htc.s(xo6.M0(hh2.V(nkaVar.R1) ? 2131752213 : 2131749067, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(km3.d(tLObject3)));
                        htc x5 = htc.x(tLObject3);
                        x5.N(km3.d(tLObject3) == km3.d(nkaVar.U1));
                        arrayList.add(x5);
                    }
                }
                if (arrayList3.isEmpty() || !mkaVar2.f) {
                    return;
                }
                arrayList.add(htc.p(i6));
                arrayList.add(htc.p(i6));
                arrayList.add(htc.p(i6));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        mka mkaVar = (mka) this.b;
        ArrayList arrayList = mkaVar.e;
        TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = mkaVar.a;
        ArrayList arrayList2 = mkaVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (mkaVar.r) {
                arrayList2.clear();
                mkaVar.r = false;
            }
            mkaVar.h = true;
            mkaVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        pq7.v1(i).o4(channels_channelparticipants.users, false);
        pq7.v1(i).h4(channels_channelparticipants.chats, false);
        if (mkaVar.r) {
            arrayList2.clear();
            mkaVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = channels_channelparticipants.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject e2 = pq7.v1(i).e2(km3.n(channelParticipant.peer));
            if (e2 != null) {
                arrayList2.add(e2);
            }
        }
        if (channels_channelparticipants.participants.size() < 30) {
            mkaVar.h = true;
        }
        mkaVar.f = false;
        int size3 = arrayList.size();
        while (i2 < size3) {
            Object obj4 = arrayList.get(i2);
            i2++;
            ((Runnable) obj4).run();
        }
    }

    private final void e(Object obj, Object obj2) {
        tka tkaVar = (tka) this.b;
        ArrayList arrayList = (ArrayList) obj;
        pgb pgbVar = tkaVar.S1;
        if (pgbVar == null) {
            return;
        }
        ArrayList arrayList2 = pgbVar.l;
        arrayList.add(htc.F(cn.M(16.0f)));
        if (pgbVar.i && arrayList2.isEmpty()) {
            htc q = htc.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            htc q2 = htc.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            htc q3 = htc.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            htc q4 = htc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            htc q5 = htc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            htc q6 = htc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            htc q7 = htc.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            htc q8 = htc.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            htc q9 = htc.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(tkaVar.R1))) {
                    htc j = v85.j(savedStarGift, true, false);
                    HashSet hashSet = tkaVar.T1;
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
            if (pgbVar.i || !pgbVar.j) {
                while (true) {
                    if (i >= (i2 <= 0 ? 3 : i2)) {
                        break;
                    }
                    i++;
                    htc q10 = htc.q(i, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(htc.F(cn.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        TL_stories.StoryItem storyItem;
        xka xkaVar = (xka) this.b;
        ArrayList arrayList = (ArrayList) obj;
        int i = xkaVar.V1;
        mpb mpbVar = xkaVar.T1;
        if (mpbVar == null) {
            return;
        }
        arrayList.add(htc.F(cn.M(16.0f)));
        ArrayList arrayList2 = mpbVar.i;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = i;
        int i4 = 0;
        while (i4 < size) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            fi7 fi7Var = (fi7) obj3;
            int i5 = rrb.c;
            htc M = htc.M(rrb.class);
            M.v = 1;
            M.A = 0;
            M.H = fi7Var;
            M.C = (fi7Var == null || (storyItem = fi7Var.l) == null) ? -1L : storyItem.id;
            M.f = true;
            M.w = i;
            M.N(xkaVar.U1.containsKey(Integer.valueOf(fi7Var.i1())));
            M.v = 1;
            arrayList.add(M);
            i3--;
            if (i3 == 0) {
                i3 = i;
            }
        }
        if (mpbVar.k() || !mpbVar.r) {
            while (true) {
                if (i2 >= (i3 <= 0 ? i : i3)) {
                    break;
                }
                i2++;
                htc q = htc.q(i2, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(htc.F(cn.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        ((rua) this.b).i0((ArrayList) obj);
    }

    private final void h(Object obj, Object obj2) {
        bab babVar = (bab) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LinearLayout linearLayout = babVar.S1;
        if (linearLayout != null) {
            arrayList.add(htc.k(linearLayout));
        }
        LinearLayout linearLayout2 = babVar.T1;
        if (linearLayout2 != null) {
            arrayList.add(htc.k(linearLayout2));
        }
    }

    private final void i(Object obj, Object obj2) {
        pab pabVar = (pab) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = pabVar.X1;
        boolean z = pabVar.o2;
        bh0 bh0Var = pabVar.a2;
        ArrayList arrayList3 = pabVar.V1;
        ArrayList arrayList4 = pabVar.U1;
        bh0 bh0Var2 = pabVar.Z1;
        bh0 bh0Var3 = pabVar.Y1;
        ArrayList arrayList5 = pabVar.W1;
        if (arrayList5 == null || arrayList4 == null || arrayList3 == null) {
            return;
        }
        arrayList.add(htc.F(cn.M(315.0f)));
        int i = 0;
        bh0Var3.a = 0;
        bh0Var3.e();
        bh0Var2.a = 0;
        bh0Var2.e();
        bh0Var.a = 0;
        bh0Var.e();
        int i2 = pabVar.d2.s;
        if (i2 == 0) {
            arrayList.add(htc.g(cn.W2(xo6.H(',', z ? "GiftPreviewCountModelsCrafting" : "GiftPreviewCountModels", arrayList5.size()))));
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList5.get(i3);
                i3++;
                arrayList.add(mab.i(i2, new lab((TL_stars.starGiftAttributeBackdrop) bh0Var3.e(), (TL_stars.starGiftAttributePattern) bh0Var2.e(), (TL_stars.starGiftAttributeModel) obj3)));
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(htc.g(cn.W2(xo6.H(',', z ? "GiftPreviewCountModelsCrafting2" : "GiftPreviewCountModels", arrayList5.size()))));
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                arrayList.add(mab.i(i2, new lab((TL_stars.starGiftAttributeBackdrop) bh0Var3.e(), (TL_stars.starGiftAttributePattern) bh0Var2.e(), (TL_stars.starGiftAttributeModel) obj4)));
            }
            return;
        }
        if (i2 == 1) {
            arrayList.add(htc.g(cn.W2(xo6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj5 = arrayList4.get(i);
                i++;
                arrayList.add(mab.i(i2, new lab((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) bh0Var2.e(), (TL_stars.starGiftAttributeModel) bh0Var.e())));
            }
            return;
        }
        if (i2 == 2) {
            arrayList.add(htc.g(cn.W2(xo6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj6 = arrayList3.get(i);
                i++;
                arrayList.add(mab.i(i2, new lab((TL_stars.starGiftAttributeBackdrop) bh0Var3.e(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) bh0Var.e())));
            }
        }
    }

    private final void j(Object obj, Object obj2) {
        ((djb) this.b).N0((ArrayList) obj, (suc) obj2);
    }

    private final void k(Object obj, Object obj2) {
        nib nibVar = (nib) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(htc.k(nibVar.R1));
        arrayList.add(htc.v(xo6.M0(2131743660, null)));
        ArrayList r = ygb.v(nibVar.a, false).r();
        if (r == null || r.isEmpty()) {
            arrayList.add(htc.p(31));
            arrayList.add(htc.p(31));
            arrayList.add(htc.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < r.size(); i3++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i3);
                if (nibVar.W1 || !tL_starsGiftOption.extended) {
                    int i4 = i2 + 1;
                    int i5 = oib.b;
                    htc M = htc.M(oib.class);
                    M.d = i3;
                    M.A = i2;
                    long j = tL_starsGiftOption.stars;
                    M.C = j;
                    M.m = xo6.H(' ', "StarsCount", (int) j);
                    M.n = tL_starsGiftOption.loadingStorePrice ? null : yk0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    M.H = tL_starsGiftOption;
                    arrayList.add(M);
                    i2 = i4;
                } else {
                    i++;
                }
            }
            boolean z = nibVar.W1;
            if (!z && i > 0) {
                String M0 = xo6.M0(z ? 2131747407 : 2131747398, null);
                boolean z2 = !nibVar.W1;
                int i6 = kib.b;
                htc M2 = htc.M(kib.class);
                M2.d = -1;
                M2.m = M0;
                M2.f = z2;
                M2.r = true;
                arrayList.add(M2);
            }
        }
        arrayList.add(htc.k(nibVar.S1));
    }

    private final void l(Object obj, Object obj2) {
        sib sibVar = (sib) this.b;
        ArrayList arrayList = (ArrayList) obj;
        long j = sibVar.R1;
        au0 au0Var = sibVar.S1;
        arrayList.add(htc.m(au0Var));
        boolean z = sibVar.X1;
        if (z) {
            arrayList.add(htc.v(xo6.M0(2131743660, null)));
        }
        ArrayList w = ygb.v(sibVar.a, false).w();
        if (z) {
            if (w == null || w.isEmpty()) {
                arrayList.add(htc.p(31));
                arrayList.add(htc.p(31));
                arrayList.add(htc.p(31));
            } else {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !sibVar.Z1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(oib.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(htc.k(au0Var));
                    arrayList.add(htc.v(xo6.M0(2131743660, null)));
                    int i5 = 0;
                    for (int i6 = 0; i6 < w.size(); i6++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i6);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(oib.i(i6, i3, tL_starsTopupOption2));
                            i5++;
                            i3++;
                        }
                    }
                    if (i5 == 0) {
                        int i7 = 0;
                        while (i7 < w.size()) {
                            arrayList.add(oib.i(i7, i3, (TL_stars.TL_starsTopupOption) w.get(i7)));
                            i7++;
                            i3++;
                        }
                        boolean z3 = sibVar.Z1;
                        if (!z3 && i2 > 0) {
                            String M0 = xo6.M0(z3 ? 2131747407 : 2131747398, null);
                            boolean z4 = !sibVar.Z1;
                            int i8 = kib.b;
                            htc M = htc.M(kib.class);
                            M.d = -1;
                            M.m = M0;
                            M.f = z4;
                            M.r = true;
                            arrayList.add(M);
                        }
                    } else {
                        sibVar.Z1 = true;
                    }
                } else if (i > 0) {
                    boolean z5 = sibVar.Z1;
                    if (!z5 && i2 > 0) {
                        String M02 = xo6.M0(z5 ? 2131747407 : 2131747398, null);
                        boolean z6 = !sibVar.Z1;
                        int i9 = kib.b;
                        htc M2 = htc.M(kib.class);
                        M2.d = -1;
                        M2.m = M02;
                        M2.f = z6;
                        M2.r = true;
                        arrayList.add(M2);
                    }
                } else {
                    int i10 = 0;
                    while (i10 < w.size()) {
                        arrayList.add(oib.i(i10, i3, (TL_stars.TL_starsTopupOption) w.get(i10)));
                        i10++;
                        i3++;
                    }
                }
            }
        }
        arrayList.add(htc.k(sibVar.T1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02b2  */
    @Override // dyc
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
        py9 py9Var;
        byte b = 17;
        int i4 = -1;
        int i5 = 1;
        switch (this.a) {
            case 0:
                ArrayList arrayList3 = (ArrayList) obj;
                ykb ykbVar = ((nz8) this.b).S1;
                if (ykbVar != null) {
                    arrayList3.add(htc.F(cn.M(12.0f)));
                    arrayList3.add(htc.h(0, 0, ykbVar));
                    break;
                }
                break;
            case 1:
                ((x0) this.b).a((TL_stats.TL_statsPollStats) obj);
                break;
            case 2:
                j09 j09Var = (j09) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                String M0 = xo6.M0(2131754229, null);
                htc htcVar = new htc(2);
                htcVar.m = M0;
                htcVar.k = R.raw.bubble;
                arrayList4.add(htcVar);
                htc i6 = htc.i(1, xo6.M0(2131754230, null));
                i6.N(j09Var.n);
                arrayList4.add(i6);
                arrayList4.add(htc.D(2, null));
                if (j09Var.n) {
                    arrayList4.add(htc.v(xo6.M0(2131746438, null)));
                    int[] a = n6b.a(new int[]{0, 10, 50, 100, j38.d3, j38.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) j09Var.getMessagesController().r4.W1.f());
                    qf8 qf8Var = new qf8((byte) 14);
                    m6b m6bVar = new m6b();
                    m6bVar.c = a;
                    m6bVar.d = (byte) 20;
                    m6bVar.e = qf8Var;
                    j09Var.b.d((int) Utilities.k(j09Var.r, 10000L, 0L), m6bVar, new sj7(j09Var, b));
                    arrayList4.add(htc.j(3, j09Var.b));
                    arrayList4.add(htc.D(4, j09Var.r > 0 ? j09Var.h0() : null));
                    TLRPC.Chat N0 = j09Var.getMessagesController().N0(Long.valueOf(j09Var.a));
                    if (N0 != null && !TextUtils.isEmpty(hh2.K(N0, false))) {
                        j09Var.c.setLink(j09Var.getMessagesController().S2 + "/" + hh2.K(N0, false) + "?direct");
                        arrayList4.add(htc.v(xo6.M0(2131752318, null)));
                        arrayList4.add(htc.j(5, j09Var.c));
                        break;
                    }
                }
                break;
            case 3:
                n09 n09Var = (n09) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                ArrayList arrayList6 = n09Var.e;
                ArrayList arrayList7 = n09Var.n;
                if (n09Var.d == null) {
                    arrayList5.add(htc.q(-1, 7));
                    arrayList5.add(htc.q(-2, 7));
                    arrayList5.add(htc.q(-3, 7));
                    n09Var.U = false;
                    break;
                } else {
                    boolean isEmpty = TextUtils.isEmpty(n09Var.x);
                    if (isEmpty) {
                        if (!arrayList6.isEmpty()) {
                            arrayList5.add(htc.s(xo6.M0(2131745281, null)));
                        }
                        int size = arrayList6.size();
                        int i7 = 0;
                        while (i7 < size) {
                            Object obj3 = arrayList6.get(i7);
                            i7++;
                            htc htcVar2 = new htc(33);
                            htcVar2.H = (fi7) obj3;
                            arrayList5.add(htcVar2);
                        }
                    } else {
                        if (!arrayList7.isEmpty()) {
                            arrayList5.add(htc.s(xo6.M0(2131745282, null)));
                        }
                        int size2 = arrayList7.size();
                        int i8 = 0;
                        while (i8 < size2) {
                            Object obj4 = arrayList7.get(i8);
                            i8++;
                            htc htcVar3 = new htc(33);
                            htcVar3.H = (fi7) obj4;
                            arrayList5.add(htcVar3);
                        }
                    }
                    if (n09Var.w || ((n09Var.Q && !n09Var.R) || (!isEmpty && !arrayList7.isEmpty() && !n09Var.s))) {
                        arrayList5.add(htc.q(n09Var.P * 3, 7));
                        arrayList5.add(htc.q((n09Var.P * 3) + 1, 7));
                        arrayList5.add(htc.q((n09Var.P * 3) + 2, 7));
                    }
                    n09Var.U = arrayList5.isEmpty();
                    break;
                }
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                if (passkeys != null) {
                    privacySettingsActivity.e = passkeys.passkeys;
                    privacySettingsActivity.N0(true);
                    break;
                }
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                RectF rectF = ProfileActivity.o7;
                gb5 gb5Var = profileActivity.f7;
                gb5Var.b((Bitmap) obj2);
                vn0.d(gb5Var, profileActivity.fragmentView);
                profileActivity.g7.d();
                break;
            case 6:
                ob9 ob9Var = (ob9) this.b;
                ArrayList arrayList8 = (ArrayList) obj;
                h8c h8cVar = ob9Var.c;
                dza dzaVar = ob9Var.a;
                pgb pgbVar = ob9Var.e;
                if (pgbVar != null) {
                    if ((!pgbVar.e || pgbVar.g != 783) && pgbVar.l.size() <= 0) {
                        pgb pgbVar2 = ob9Var.e;
                        if (pgbVar2.j && !pgbVar2.i) {
                        }
                    }
                    pgb pgbVar3 = ob9Var.e;
                    int max = Math.max(1, (pgbVar3 == null || (i = pgbVar3.n) == 0) ? 3 : Math.min(3, i));
                    pgb pgbVar4 = ob9Var.e;
                    if (pgbVar4 != null) {
                        ArrayList arrayList9 = pgbVar4.l;
                        int size3 = arrayList9.size();
                        int i9 = 3;
                        int i10 = 0;
                        while (i10 < size3) {
                            Object obj5 = arrayList9.get(i10);
                            i10++;
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj5;
                            htc j = v85.j(savedStarGift, false, ob9Var.d);
                            j.h = ob9Var.h && (ob9Var.e != dzaVar.d || savedStarGift.pinned_to_top);
                            arrayList8.add(j);
                            i9--;
                            if (i9 == 0) {
                                i9 = 3;
                            }
                        }
                        f = 12.0f;
                        pgb pgbVar5 = ob9Var.e;
                        if (pgbVar5.i || !pgbVar5.j) {
                            int i11 = 0;
                            while (true) {
                                if (i11 < (i9 <= 0 ? 3 : i9)) {
                                    i11++;
                                    htc q = htc.q(i11, 34);
                                    q.v = 1;
                                    arrayList8.add(q);
                                }
                            }
                        }
                    } else {
                        f = 12.0f;
                    }
                    if (dzaVar.d == ob9Var.e) {
                        arrayList8.add(htc.F(cn.M(20.0f)));
                        if (dzaVar.c == hwc.h(ob9Var.b).e()) {
                            int i12 = l8c.t6;
                            int u0 = l8c.u0(i12, h8cVar);
                            String M02 = xo6.M0(2131746232, null);
                            int M = cn.M(24.0f);
                            int i13 = pb9.b;
                            htc M2 = htc.M(pb9.class);
                            M2.m = M02;
                            M2.A = 17;
                            M2.C = u0;
                            M2.B = 14.0f;
                            M2.i = M;
                            M2.k = 0;
                            M2.r = false;
                            M2.H = h8cVar;
                            M2.I = Integer.valueOf(i12);
                            arrayList8.add(M2);
                        }
                        arrayList8.add(htc.F(cn.M(82.0f)));
                    } else if (!arrayList8.isEmpty()) {
                        arrayList8.add(htc.F(cn.M(82.0f)));
                    }
                    if (!arrayList8.isEmpty()) {
                        arrayList8.add(0, htc.F(cn.M(ob9Var.M ? 42.0f : f)));
                    }
                    if (ob9Var.f.getSpanCount() != max) {
                        cn.g3(new ab9(ob9Var, max, (byte) 1));
                    }
                    dzaVar.s();
                    dzaVar.post(new ua9(dzaVar, (byte) 3));
                    break;
                }
                break;
            case 7:
                kd9 kd9Var = (kd9) this.b;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                if (!kd9Var.W && !kd9Var.V) {
                    kd9Var.K = bitmap;
                    kd9Var.n.invalidate();
                    kd9Var.d();
                    kd9Var.I.b(bitmap2);
                    kd9Var.h.post(new gd9(kd9Var, (byte) 1));
                    break;
                } else {
                    bitmap.recycle();
                    bitmap2.recycle();
                    break;
                }
                break;
            case 8:
                jg9 jg9Var = (jg9) this.b;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                ArrayList arrayList10 = jg9Var.e;
                jg9Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    jg9Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        jg9Var.b.serializeToStream(serializedData);
                        pq7.v1(jg9Var.a).d4.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                }
                jg9Var.d = shareThemeBackdrops != null;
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
                ft9 ft9Var = (ft9) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                yuc yucVar = ft9Var.f;
                gt9 gt9Var = ft9Var.w;
                ArrayList arrayList13 = gt9Var.q1;
                ir0 ir0Var = ft9Var.h;
                if (ir0Var.getMeasuredHeight() <= 0) {
                    ir0Var.measure(View.MeasureSpec.makeMeasureSpec(cn.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(120.0f), TLObject.FLAG_31));
                }
                htc F = htc.F(ir0Var.getMeasuredHeight());
                F.d = -1;
                F.t = true;
                arrayList12.add(F);
                int measuredHeight = (int) ((ir0Var.getMeasuredHeight() / cn.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = ft9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || ft9Var.c != null || ft9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || ft9Var.c != null) {
                        Context context = ft9Var.getContext();
                        int i15 = l8c.F6;
                        int i16 = gt9.u1;
                        xr5 xr5Var = new xr5(context, i15, 21, 0, 0, false, false, gt9Var.K0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = ft9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            xr5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = ft9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                xr5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        n9c.h(l8c.b5, gt9Var.K0, xr5Var);
                        htc k = htc.k(xr5Var);
                        k.d = -2;
                        arrayList12.add(k);
                        measuredHeight += 40;
                    }
                    if (ft9Var.b != null) {
                        for (int i17 = 0; i17 < ft9Var.b.options.size(); i17++) {
                            htc htcVar4 = new htc(30);
                            htcVar4.m = ft9Var.b.options.get(i17).text;
                            htcVar4.k = R.drawable.msg_arrowright;
                            htcVar4.d = i17;
                            arrayList12.add(htcVar4);
                            measuredHeight += 50;
                        }
                    } else if (ft9Var.c != null) {
                        for (int i18 = 0; i18 < ft9Var.c.options.size(); i18++) {
                            htc htcVar5 = new htc(30);
                            htcVar5.m = ft9Var.c.options.get(i18).text;
                            htcVar5.k = R.drawable.msg_arrowright;
                            htcVar5.d = i18;
                            arrayList12.add(htcVar5);
                            measuredHeight += 50;
                        }
                    } else if (ft9Var.d != null) {
                        if (ft9Var.n == null) {
                            Context context2 = ft9Var.getContext();
                            int i19 = gt9.u1;
                            et9 et9Var = new et9(ft9Var, context2, gt9Var.K0);
                            ft9Var.n = et9Var;
                            et9Var.setShowLimitWhenNear(100);
                        }
                        ft9Var.n.d.setHint(xo6.M0(ft9Var.d.optional ? 2131745795 : 2131745801, null));
                        htc k2 = htc.k(ft9Var.n);
                        k2.d = -3;
                        arrayList12.add(k2);
                        long j2 = gt9Var.s1;
                        if (arrayList13 != null && !arrayList13.isEmpty()) {
                            arrayList12.add(htc.E(xo6.M0(arrayList13.size() > 1 ? 2131745797 : 2131745800, null)));
                        } else if (km3.D(j2)) {
                            arrayList12.add(htc.E(xo6.M0(2131745796, null)));
                        } else if (hh2.V(pq7.v1(gt9Var.a).N0(Long.valueOf(-j2)))) {
                            arrayList12.add(htc.E(xo6.M0(2131745799, null)));
                        } else {
                            arrayList12.add(htc.E(xo6.M0(2131745798, null)));
                        }
                        if (ft9Var.r == null) {
                            f81 f81Var = new f81(gt9Var.K0, ft9Var.getContext(), true);
                            ft9Var.s = f81Var;
                            f81Var.i(xo6.M0(2131745794, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(ft9Var.getContext());
                            ft9Var.r = frameLayout;
                            n9c.h(l8c.b5, gt9Var.K0, frameLayout);
                            ft9Var.r.addView(ft9Var.s, mgf.d(-1, 48.0f, j38.D1, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(ft9Var.getContext());
                            n9c.h(l8c.X6, gt9Var.K0, view);
                            ft9Var.r.addView(view, mgf.a(-1.0f, 1.0f / cn.p, 48));
                        }
                        ft9Var.s.setEnabled(ft9Var.d.optional || !TextUtils.isEmpty(ft9Var.n.getText()));
                        ft9Var.s.setOnClickListener(new h29(ft9Var, (byte) 12));
                        htc k3 = htc.k(ft9Var.r);
                        k3.d = -4;
                        arrayList12.add(k3);
                        measuredHeight += j38.w1;
                    }
                    ((htc) y50.g(1, arrayList12)).j = true;
                    if (gt9Var.n1 && ft9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(ft9Var.getContext());
                        Drawable mutate = ft9Var.getContext().getResources().getDrawable(R.drawable.greydivider).mutate();
                        n9c.x(frameLayout2, mutate, l8c.V6, gt9Var.K0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        n9c.x(frameLayout2, colorDrawable, l8c.U6, gt9Var.K0, PorterDuff.Mode.SRC_IN);
                        sr2 sr2Var = new sr2(colorDrawable, mutate, 0, 0);
                        sr2Var.x = true;
                        frameLayout2.setBackground(sr2Var);
                        vj6 vj6Var = new vj6(ft9Var.getContext(), null);
                        vj6Var.setTextSize(1, 14.0f);
                        vj6Var.setText(cn.L2(xo6.M0(2131745792, null), gt9Var.K0, null));
                        n9c.X(vj6Var, l8c.u6, gt9Var.K0);
                        vj6Var.setGravity(17);
                        frameLayout2.addView(vj6Var, mgf.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        htc k4 = htc.k(frameLayout2);
                        k4.d = -3;
                        arrayList12.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (yucVar != null) {
                    int i20 = gt9.u1;
                    if (gt9Var.b.getMeasuredHeight() - cn.m < cn.M(measuredHeight)) {
                        yucVar.i3.j1(false);
                        break;
                    } else {
                        Collections.reverse(arrayList12);
                        yucVar.i3.j1(true);
                        break;
                    }
                }
                break;
            case 10:
                ((zu9) this.b).m0((ArrayList) obj);
                break;
            case 11:
                yu9 yu9Var = (yu9) this.b;
                ArrayList arrayList14 = (ArrayList) obj;
                HashSet hashSet = yu9Var.e2;
                xu9 xu9Var = yu9Var.S1;
                if (xu9Var != null) {
                    pu9 pu9Var = xu9Var.d;
                    pgb pgbVar6 = xu9Var.c;
                    if (pgbVar6 != null) {
                        ArrayList arrayList15 = pgbVar6.l;
                        if (pu9Var != null) {
                            int currentTime = ConnectionsManager.getInstance(yu9Var.a).getCurrentTime();
                            arrayList14.add(htc.u(-1, xo6.M0(2131749634, null)));
                            ArrayList arrayList16 = new ArrayList();
                            te5 te5Var = xu9Var.e;
                            if (te5Var != null) {
                                ArrayList arrayList17 = te5Var.a;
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
                                            if (tL_starGiftUnique.gift_id != xu9Var.b || z98.p(tL_starGiftUnique) || xu9Var.e.e(nftitem.address)) {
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
                                    arrayList14.add(v85.i(0, tL_starGiftUnique2, false, true, false, false, true));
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
                                if (!hashSet.contains(Long.valueOf(savedStarGift2.gift.id)) && !z98.p(savedStarGift2.gift)) {
                                    boolean z2 = savedStarGift2.can_craft_at <= currentTime ? i23 : 0;
                                    htc i28 = v85.i(0, savedStarGift2.gift, false, true, false, false, true);
                                    i28.g = z2;
                                    arrayList14.add(i28);
                                    i25++;
                                    i24 = 0;
                                }
                            }
                            if (pgbVar6.i || !pgbVar6.j) {
                                int i29 = i25 % 3;
                                int i30 = 6 - i29;
                                int i31 = 0;
                                while (i31 < i30) {
                                    htc q2 = htc.q((i31 - i29) + 1, 35);
                                    q2.v = i23;
                                    arrayList14.add(q2);
                                    i31++;
                                    i23 = 1;
                                }
                            } else if (i24 != 0) {
                                arrayList14.add(htc.g(xo6.M0(2131749633, null)));
                            }
                            if (pu9Var.f > 0 || yu9Var.h2) {
                                yu9Var.h2 = true;
                                String M03 = xo6.M0(2131749636, null);
                                htc htcVar6 = new htc(42);
                                htcVar6.d = -2;
                                htcVar6.p = M03;
                                arrayList14.add(htcVar6);
                                HorizontalScrollView horizontalScrollView = yu9Var.T1;
                                if (horizontalScrollView != null) {
                                    arrayList14.add(htc.j(-3, horizontalScrollView));
                                }
                                ArrayList arrayList20 = pu9Var.e;
                                int size9 = arrayList20.size();
                                int i32 = 0;
                                while (i32 < size9) {
                                    Object obj11 = arrayList20.get(i32);
                                    i32++;
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = (TL_stars.TL_starGiftUnique) obj11;
                                    if (!tL_starGiftUnique3.my_sale) {
                                        arrayList14.add(v85.i(0, tL_starGiftUnique3, false, true, false, true, true));
                                    }
                                }
                                if (pu9Var.z || !pu9Var.A) {
                                    htc q3 = htc.q(10, 35);
                                    q3.v = 1;
                                    arrayList14.add(q3);
                                    htc q4 = htc.q(11, 35);
                                    q4.v = 1;
                                    arrayList14.add(q4);
                                    htc q5 = htc.q(12, 35);
                                    q5.v = 1;
                                    arrayList14.add(q5);
                                    htc q6 = htc.q(13, 35);
                                    q6.v = 1;
                                    arrayList14.add(q6);
                                    htc q7 = htc.q(14, 35);
                                    q7.v = 1;
                                    arrayList14.add(q7);
                                    htc q8 = htc.q(15, 35);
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
                ((ArrayList) obj).add(htc.k(((iq5) this.b).S1));
                break;
            case 13:
                jw9 jw9Var = (jw9) this.b;
                ArrayList arrayList21 = (ArrayList) obj;
                arrayList21.add(htc.j(1, jw9Var.U1));
                arrayList21.add(htc.j(3, jw9Var.X1));
                if (jw9Var.c2 != null) {
                    arrayList21.add(htc.j(2, jw9Var.V1));
                    break;
                }
                break;
            case 14:
                b0a.S3((b0a[]) this.b, (ArrayList) obj, (suc) obj2);
                break;
            case 15:
                b0a b0aVar = (b0a) this.b;
                ((Integer) obj).getClass();
                ArrayList arrayList22 = (ArrayList) obj2;
                ArrayList arrayList23 = b0aVar.w3;
                ArrayList arrayList24 = new ArrayList(arrayList22.size());
                int size10 = arrayList22.size();
                int i33 = 0;
                while (i33 < size10) {
                    Object obj12 = arrayList22.get(i33);
                    i33++;
                    Object obj13 = ((htc) obj12).H;
                    if (obj13 instanceof nn0) {
                        arrayList24.add((nn0) obj13);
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
                        nn0 nn0Var = (nn0) obj14;
                        int indexOf = arrayList23.indexOf(nn0Var);
                        if (indexOf < 0) {
                            break;
                        } else {
                            int i37 = indexOf + 1;
                            if (b0a.B3(nn0Var) && !((TL_iv.pageBlockDetails) nn0Var.b).open) {
                                int U3 = b0aVar.U3(indexOf);
                                i37 = U3 >= arrayList23.size() ? arrayList23.size() : U3 + 1;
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
                                py9 py9Var2 = b0aVar.U3;
                                if (py9Var2 != null) {
                                    py9Var2.d();
                                }
                                for (int i40 = 0; i40 < arrayList26.size(); i40++) {
                                    arrayList23.set(i34 + i40, (nn0) arrayList26.get(i40));
                                }
                                nn0 nn0Var2 = b0aVar.d4;
                                ArrayList arrayList27 = b0a.D4;
                                if (nn0Var2 != null) {
                                    ArrayList arrayList28 = nn0Var2.k;
                                    int indexOf2 = arrayList23.indexOf(nn0Var2);
                                    if (indexOf2 >= 0) {
                                        ArrayList arrayList29 = indexOf2 > 0 ? ((nn0) arrayList23.get(indexOf2 - 1)).k : arrayList27;
                                        int i41 = indexOf2 + 1;
                                        if (i41 < arrayList23.size()) {
                                            arrayList27 = ((nn0) arrayList23.get(i41)).k;
                                        }
                                        if (arrayList29.size() < arrayList27.size()) {
                                            arrayList29 = arrayList27;
                                        }
                                        if (!arrayList28.equals(arrayList29)) {
                                            arrayList28.clear();
                                            arrayList28.addAll(arrayList29);
                                            z = true;
                                            boolean B2 = b0aVar.B2();
                                            i3 = 0;
                                            while (i3 < arrayList23.size()) {
                                                nn0 nn0Var3 = (nn0) arrayList23.get(i3);
                                                if (!nn0Var3.i && !b0a.B3(nn0Var3)) {
                                                    nn0 nn0Var4 = i3 > 0 ? (nn0) arrayList23.get(i3 - 1) : null;
                                                    int max2 = nn0Var4 != null ? Math.max(0, nn0Var4.c) : 0;
                                                    if (b0a.I3(nn0Var3.b)) {
                                                        nn0Var3.c = max2;
                                                        if (max2 > 0) {
                                                            nn0Var3.d = nn0Var4.d > 0 ? 1 : 0;
                                                            nn0Var3.e = false;
                                                            nn0Var3.f = false;
                                                        }
                                                    } else {
                                                        int i42 = nn0Var3.c;
                                                        max2++;
                                                        if (i42 > max2) {
                                                            nn0Var3.c = max2;
                                                        } else {
                                                            max2 = i42;
                                                        }
                                                    }
                                                    if (max2 <= 0) {
                                                        nn0Var3.c = 0;
                                                        nn0Var3.d = 0;
                                                        nn0Var3.e = false;
                                                        nn0Var3.f = false;
                                                    }
                                                }
                                                i3++;
                                            }
                                            b0aVar.B4();
                                            b0aVar.d2();
                                            if (!z || B2) {
                                                b0aVar.j3.O(true);
                                                b0aVar.H4();
                                            } else {
                                                b0aVar.H4();
                                            }
                                            py9Var = b0aVar.U3;
                                            if (py9Var == null) {
                                                py9Var.h();
                                                break;
                                            }
                                        }
                                    }
                                }
                                z = false;
                                boolean B22 = b0aVar.B2();
                                i3 = 0;
                                while (i3 < arrayList23.size()) {
                                }
                                b0aVar.B4();
                                b0aVar.d2();
                                if (z) {
                                }
                                b0aVar.j3.O(true);
                                b0aVar.H4();
                                py9Var = b0aVar.U3;
                                if (py9Var == null) {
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
                ((ArrayList) obj).add(htc.k(((iq5) this.b).S1));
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
                eqa eqaVar = (eqa) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    eqaVar.getMessagesController().d4(updates, false);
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
                tib tibVar = (tib) this.b;
                ArrayList arrayList30 = (ArrayList) obj;
                arrayList30.add(htc.v(xo6.M0(2131743660, null)));
                ArrayList w = ygb.v(tibVar.a, false).w();
                if (w == null || w.isEmpty()) {
                    arrayList30.add(htc.p(31));
                    arrayList30.add(htc.p(31));
                    arrayList30.add(htc.p(31));
                    arrayList30.add(htc.p(31));
                    arrayList30.add(htc.p(31));
                } else {
                    int i43 = 0;
                    int i44 = 1;
                    for (int i45 = 0; i45 < w.size(); i45++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i45);
                        if (!tL_starsTopupOption.extended || tibVar.T1) {
                            arrayList30.add(oib.i(i45, i44, tL_starsTopupOption));
                            i44++;
                        } else {
                            i43++;
                        }
                    }
                    boolean z3 = tibVar.T1;
                    if (!z3 && i43 > 0) {
                        String M04 = xo6.M0(z3 ? 2131747407 : 2131747398, null);
                        boolean z4 = !tibVar.T1;
                        int i46 = kib.b;
                        htc M3 = htc.M(kib.class);
                        M3.d = -1;
                        M3.m = M04;
                        M3.f = z4;
                        M3.r = true;
                        arrayList30.add(M3);
                    }
                }
                arrayList30.add(htc.k(tibVar.R1));
                break;
        }
    }
}
