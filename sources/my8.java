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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class my8 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ my8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        qba qbaVar = (qba) this.b;
        qbaVar.c = (Bitmap) obj;
        Paint paint = new Paint(1);
        qbaVar.e = paint;
        Bitmap bitmap = qbaVar.c;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        qbaVar.d = bitmapShader;
        paint.setShader(bitmapShader);
        qbaVar.f = new Matrix();
        eb5 eb5Var = qbaVar.h;
        eb5Var.b((Bitmap) obj2);
        un0.d(eb5Var, qbaVar.s);
        ViewGroup viewGroup = qbaVar.H;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    private final void c(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        mja mjaVar = (mja) this.b;
        ArrayList arrayList = (ArrayList) obj;
        lja ljaVar = mjaVar.a2;
        lja ljaVar2 = mjaVar.Z1;
        TLRPC.User user = mjaVar.S1;
        lja ljaVar3 = mjaVar.Y1;
        if (ljaVar3 != null) {
            ArrayList arrayList2 = ljaVar3.d;
            if (ljaVar2 != null) {
                ArrayList arrayList3 = ljaVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(yuc.h(mjaVar.a).e()));
                arrayList.add(yrc.G(3, cn.M(64.0f)));
                int i = 29;
                if (ljaVar != null && !TextUtils.isEmpty(ljaVar.c.q)) {
                    ArrayList arrayList4 = ljaVar.d;
                    int size = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList4.get(i2);
                        i2++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(im3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(im3.d(tLObject)));
                            yrc x = yrc.x(tLObject);
                            x.N(im3.d(tLObject) == im3.d(mjaVar.U1));
                            arrayList.add(x);
                        }
                    }
                    if (ljaVar.f) {
                        arrayList.add(yrc.p(29));
                        arrayList.add(yrc.p(29));
                        arrayList.add(yrc.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(yrc.k(mjaVar.X1));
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
                        if (im3.d((TLObject) obj4) == im3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(im3.d(user)))) {
                                arrayList.add(yrc.s(uo6.M0(fh2.V(mjaVar.R1) ? 2131752453 : 2131749141, null)));
                                hashSet.add(Long.valueOf(im3.d(user)));
                                yrc x2 = yrc.x(user);
                                x2.N(im3.d(user) == im3.d(mjaVar.U1));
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
                    if (!hashSet.contains(Long.valueOf(im3.d(tLObject2)))) {
                        if (z) {
                            arrayList.add(yrc.s(uo6.M0(fh2.V(mjaVar.R1) ? 2131752453 : 2131749141, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(im3.d(tLObject2)));
                        yrc x3 = yrc.x(tLObject2);
                        x3.N(im3.d(tLObject2) == im3.d(mjaVar.U1));
                        arrayList.add(x3);
                    }
                    i = i5;
                }
                int i6 = i;
                if (ljaVar3.f) {
                    arrayList.add(yrc.p(i6));
                    arrayList.add(yrc.p(i6));
                    arrayList.add(yrc.p(i6));
                }
                if (user == null || hashSet.contains(Long.valueOf(im3.d(user)))) {
                    z2 = true;
                } else {
                    arrayList.add(yrc.s(uo6.M0(fh2.V(mjaVar.R1) ? 2131752213 : 2131749070, null)));
                    hashSet.add(Long.valueOf(im3.d(user)));
                    yrc x4 = yrc.x(user);
                    x4.N(im3.d(user) == im3.d(mjaVar.U1));
                    arrayList.add(x4);
                    z2 = false;
                }
                int size4 = arrayList3.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj6 = arrayList3.get(i7);
                    i7++;
                    TLObject tLObject3 = (TLObject) obj6;
                    if (!hashSet.contains(Long.valueOf(im3.d(tLObject3)))) {
                        if (z2) {
                            arrayList.add(yrc.s(uo6.M0(fh2.V(mjaVar.R1) ? 2131752213 : 2131749070, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(im3.d(tLObject3)));
                        yrc x5 = yrc.x(tLObject3);
                        x5.N(im3.d(tLObject3) == im3.d(mjaVar.U1));
                        arrayList.add(x5);
                    }
                }
                if (arrayList3.isEmpty() || !ljaVar2.f) {
                    return;
                }
                arrayList.add(yrc.p(i6));
                arrayList.add(yrc.p(i6));
                arrayList.add(yrc.p(i6));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        lja ljaVar = (lja) this.b;
        ArrayList arrayList = ljaVar.e;
        TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = ljaVar.a;
        ArrayList arrayList2 = ljaVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (ljaVar.r) {
                arrayList2.clear();
                ljaVar.r = false;
            }
            ljaVar.h = true;
            ljaVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        cq7.w1(i).p4(channels_channelparticipants.users, false);
        cq7.w1(i).i4(channels_channelparticipants.chats, false);
        if (ljaVar.r) {
            arrayList2.clear();
            ljaVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = channels_channelparticipants.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject f2 = cq7.w1(i).f2(im3.n(channelParticipant.peer));
            if (f2 != null) {
                arrayList2.add(f2);
            }
        }
        if (channels_channelparticipants.participants.size() < 30) {
            ljaVar.h = true;
        }
        ljaVar.f = false;
        int size3 = arrayList.size();
        while (i2 < size3) {
            Object obj4 = arrayList.get(i2);
            i2++;
            ((Runnable) obj4).run();
        }
    }

    private final void e(Object obj, Object obj2) {
        sja sjaVar = (sja) this.b;
        ArrayList arrayList = (ArrayList) obj;
        qfb qfbVar = sjaVar.S1;
        if (qfbVar == null) {
            return;
        }
        ArrayList arrayList2 = qfbVar.l;
        arrayList.add(yrc.F(cn.M(16.0f)));
        if (qfbVar.i && arrayList2.isEmpty()) {
            yrc q = yrc.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            yrc q2 = yrc.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            yrc q3 = yrc.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            yrc q4 = yrc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            yrc q5 = yrc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            yrc q6 = yrc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            yrc q7 = yrc.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            yrc q8 = yrc.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            yrc q9 = yrc.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(sjaVar.R1))) {
                    yrc j = t85.j(savedStarGift, true, false);
                    HashSet hashSet = sjaVar.T1;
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
            if (qfbVar.i || !qfbVar.j) {
                while (true) {
                    if (i >= (i2 <= 0 ? 3 : i2)) {
                        break;
                    }
                    i++;
                    yrc q10 = yrc.q(i, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(yrc.F(cn.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        TL_stories.StoryItem storyItem;
        vja vjaVar = (vja) this.b;
        ArrayList arrayList = (ArrayList) obj;
        int i = vjaVar.V1;
        nob nobVar = vjaVar.T1;
        if (nobVar == null) {
            return;
        }
        arrayList.add(yrc.F(cn.M(16.0f)));
        ArrayList arrayList2 = nobVar.i;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = i;
        int i4 = 0;
        while (i4 < size) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            qh7 qh7Var = (qh7) obj3;
            int i5 = sqb.c;
            yrc M = yrc.M(sqb.class);
            M.v = 1;
            M.A = 0;
            M.H = qh7Var;
            M.C = (qh7Var == null || (storyItem = qh7Var.l) == null) ? -1L : storyItem.id;
            M.f = true;
            M.w = i;
            M.N(vjaVar.U1.containsKey(Integer.valueOf(qh7Var.i1())));
            M.v = 1;
            arrayList.add(M);
            i3--;
            if (i3 == 0) {
                i3 = i;
            }
        }
        if (nobVar.k() || !nobVar.r) {
            while (true) {
                if (i2 >= (i3 <= 0 ? i : i3)) {
                    break;
                }
                i2++;
                yrc q = yrc.q(i2, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(yrc.F(cn.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        ((rta) this.b).i0((ArrayList) obj);
    }

    private final void h(Object obj, Object obj2) {
        c9b c9bVar = (c9b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LinearLayout linearLayout = c9bVar.S1;
        if (linearLayout != null) {
            arrayList.add(yrc.k(linearLayout));
        }
        LinearLayout linearLayout2 = c9bVar.T1;
        if (linearLayout2 != null) {
            arrayList.add(yrc.k(linearLayout2));
        }
    }

    private final void i(Object obj, Object obj2) {
        q9b q9bVar = (q9b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = q9bVar.X1;
        boolean z = q9bVar.o2;
        bh0 bh0Var = q9bVar.a2;
        ArrayList arrayList3 = q9bVar.V1;
        ArrayList arrayList4 = q9bVar.U1;
        bh0 bh0Var2 = q9bVar.Z1;
        bh0 bh0Var3 = q9bVar.Y1;
        ArrayList arrayList5 = q9bVar.W1;
        if (arrayList5 == null || arrayList4 == null || arrayList3 == null) {
            return;
        }
        arrayList.add(yrc.F(cn.M(315.0f)));
        int i = 0;
        bh0Var3.a = 0;
        bh0Var3.e();
        bh0Var2.a = 0;
        bh0Var2.e();
        bh0Var.a = 0;
        bh0Var.e();
        int i2 = q9bVar.d2.s;
        if (i2 == 0) {
            arrayList.add(yrc.g(cn.W2(uo6.H(',', z ? "GiftPreviewCountModelsCrafting" : "GiftPreviewCountModels", arrayList5.size()))));
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList5.get(i3);
                i3++;
                arrayList.add(n9b.i(i2, new m9b((TL_stars.starGiftAttributeBackdrop) bh0Var3.e(), (TL_stars.starGiftAttributePattern) bh0Var2.e(), (TL_stars.starGiftAttributeModel) obj3)));
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(yrc.g(cn.W2(uo6.H(',', z ? "GiftPreviewCountModelsCrafting2" : "GiftPreviewCountModels", arrayList5.size()))));
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                arrayList.add(n9b.i(i2, new m9b((TL_stars.starGiftAttributeBackdrop) bh0Var3.e(), (TL_stars.starGiftAttributePattern) bh0Var2.e(), (TL_stars.starGiftAttributeModel) obj4)));
            }
            return;
        }
        if (i2 == 1) {
            arrayList.add(yrc.g(cn.W2(uo6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj5 = arrayList4.get(i);
                i++;
                arrayList.add(n9b.i(i2, new m9b((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) bh0Var2.e(), (TL_stars.starGiftAttributeModel) bh0Var.e())));
            }
            return;
        }
        if (i2 == 2) {
            arrayList.add(yrc.g(cn.W2(uo6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj6 = arrayList3.get(i);
                i++;
                arrayList.add(n9b.i(i2, new m9b((TL_stars.starGiftAttributeBackdrop) bh0Var3.e(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) bh0Var.e())));
            }
        }
    }

    private final void j(Object obj, Object obj2) {
        ((eib) this.b).N0((ArrayList) obj, (jtc) obj2);
    }

    private final void k(Object obj, Object obj2) {
        ohb ohbVar = (ohb) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(yrc.k(ohbVar.R1));
        arrayList.add(yrc.v(uo6.M0(2131743663, null)));
        ArrayList r = zfb.v(ohbVar.a, false).r();
        if (r == null || r.isEmpty()) {
            arrayList.add(yrc.p(31));
            arrayList.add(yrc.p(31));
            arrayList.add(yrc.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < r.size(); i3++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i3);
                if (ohbVar.W1 || !tL_starsGiftOption.extended) {
                    int i4 = i2 + 1;
                    int i5 = phb.b;
                    yrc M = yrc.M(phb.class);
                    M.d = i3;
                    M.A = i2;
                    long j = tL_starsGiftOption.stars;
                    M.C = j;
                    M.m = uo6.H(' ', "StarsCount", (int) j);
                    M.n = tL_starsGiftOption.loadingStorePrice ? null : yk0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    M.H = tL_starsGiftOption;
                    arrayList.add(M);
                    i2 = i4;
                } else {
                    i++;
                }
            }
            boolean z = ohbVar.W1;
            if (!z && i > 0) {
                String M0 = uo6.M0(z ? 2131747410 : 2131747401, null);
                boolean z2 = !ohbVar.W1;
                int i6 = lhb.b;
                yrc M2 = yrc.M(lhb.class);
                M2.d = -1;
                M2.m = M0;
                M2.f = z2;
                M2.r = true;
                arrayList.add(M2);
            }
        }
        arrayList.add(yrc.k(ohbVar.S1));
    }

    private final void l(Object obj, Object obj2) {
        thb thbVar = (thb) this.b;
        ArrayList arrayList = (ArrayList) obj;
        long j = thbVar.R1;
        zt0 zt0Var = thbVar.S1;
        arrayList.add(yrc.m(zt0Var));
        boolean z = thbVar.X1;
        if (z) {
            arrayList.add(yrc.v(uo6.M0(2131743663, null)));
        }
        ArrayList w = zfb.v(thbVar.a, false).w();
        if (z) {
            if (w == null || w.isEmpty()) {
                arrayList.add(yrc.p(31));
                arrayList.add(yrc.p(31));
                arrayList.add(yrc.p(31));
            } else {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !thbVar.Z1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(phb.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(yrc.k(zt0Var));
                    arrayList.add(yrc.v(uo6.M0(2131743663, null)));
                    int i5 = 0;
                    for (int i6 = 0; i6 < w.size(); i6++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i6);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(phb.i(i6, i3, tL_starsTopupOption2));
                            i5++;
                            i3++;
                        }
                    }
                    if (i5 == 0) {
                        int i7 = 0;
                        while (i7 < w.size()) {
                            arrayList.add(phb.i(i7, i3, (TL_stars.TL_starsTopupOption) w.get(i7)));
                            i7++;
                            i3++;
                        }
                        boolean z3 = thbVar.Z1;
                        if (!z3 && i2 > 0) {
                            String M0 = uo6.M0(z3 ? 2131747410 : 2131747401, null);
                            boolean z4 = !thbVar.Z1;
                            int i8 = lhb.b;
                            yrc M = yrc.M(lhb.class);
                            M.d = -1;
                            M.m = M0;
                            M.f = z4;
                            M.r = true;
                            arrayList.add(M);
                        }
                    } else {
                        thbVar.Z1 = true;
                    }
                } else if (i > 0) {
                    boolean z5 = thbVar.Z1;
                    if (!z5 && i2 > 0) {
                        String M02 = uo6.M0(z5 ? 2131747410 : 2131747401, null);
                        boolean z6 = !thbVar.Z1;
                        int i9 = lhb.b;
                        yrc M2 = yrc.M(lhb.class);
                        M2.d = -1;
                        M2.m = M02;
                        M2.f = z6;
                        M2.r = true;
                        arrayList.add(M2);
                    }
                } else {
                    int i10 = 0;
                    while (i10 < w.size()) {
                        arrayList.add(phb.i(i10, i3, (TL_stars.TL_starsTopupOption) w.get(i10)));
                        i10++;
                        i3++;
                    }
                }
            }
        }
        arrayList.add(yrc.k(thbVar.T1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02b2  */
    @Override // vwc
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
        ox9 ox9Var;
        int i4 = -1;
        int i5 = 1;
        switch (this.a) {
            case 0:
                ArrayList arrayList3 = (ArrayList) obj;
                zjb zjbVar = ((ny8) this.b).S1;
                if (zjbVar != null) {
                    arrayList3.add(yrc.F(cn.M(12.0f)));
                    arrayList3.add(yrc.h(0, 0, zjbVar));
                    break;
                }
                break;
            case 1:
                ((x0) this.b).a((TL_stats.TL_statsPollStats) obj);
                break;
            case 2:
                kz8 kz8Var = (kz8) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                String M0 = uo6.M0(2131754229, null);
                yrc yrcVar = new yrc(2);
                yrcVar.m = M0;
                yrcVar.k = R.raw.bubble;
                arrayList4.add(yrcVar);
                yrc i6 = yrc.i(1, uo6.M0(2131754230, null));
                i6.N(kz8Var.n);
                arrayList4.add(i6);
                arrayList4.add(yrc.D(2, null));
                if (kz8Var.n) {
                    arrayList4.add(yrc.v(uo6.M0(2131746441, null)));
                    int[] a = o5b.a(new int[]{0, 10, 50, 100, v28.d3, v28.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) kz8Var.getMessagesController().r4.W1.f());
                    qe8 qe8Var = new qe8((byte) 14);
                    n5b n5bVar = new n5b();
                    n5bVar.c = a;
                    n5bVar.d = (byte) 20;
                    n5bVar.e = qe8Var;
                    kz8Var.b.d((int) Utilities.k(kz8Var.r, 10000L, 0L), n5bVar, new bi7(kz8Var, (byte) 18));
                    arrayList4.add(yrc.j(3, kz8Var.b));
                    arrayList4.add(yrc.D(4, kz8Var.r > 0 ? kz8Var.h0() : null));
                    TLRPC.Chat O0 = kz8Var.getMessagesController().O0(Long.valueOf(kz8Var.a));
                    if (O0 != null && !TextUtils.isEmpty(fh2.K(O0, false))) {
                        kz8Var.c.setLink(kz8Var.getMessagesController().S2 + "/" + fh2.K(O0, false) + "?direct");
                        arrayList4.add(yrc.v(uo6.M0(2131752318, null)));
                        arrayList4.add(yrc.j(5, kz8Var.c));
                        break;
                    }
                }
                break;
            case 3:
                oz8 oz8Var = (oz8) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                ArrayList arrayList6 = oz8Var.e;
                ArrayList arrayList7 = oz8Var.n;
                if (oz8Var.d == null) {
                    arrayList5.add(yrc.q(-1, 7));
                    arrayList5.add(yrc.q(-2, 7));
                    arrayList5.add(yrc.q(-3, 7));
                    oz8Var.U = false;
                    break;
                } else {
                    boolean isEmpty = TextUtils.isEmpty(oz8Var.x);
                    if (isEmpty) {
                        if (!arrayList6.isEmpty()) {
                            arrayList5.add(yrc.s(uo6.M0(2131745284, null)));
                        }
                        int size = arrayList6.size();
                        int i7 = 0;
                        while (i7 < size) {
                            Object obj3 = arrayList6.get(i7);
                            i7++;
                            yrc yrcVar2 = new yrc(33);
                            yrcVar2.H = (qh7) obj3;
                            arrayList5.add(yrcVar2);
                        }
                    } else {
                        if (!arrayList7.isEmpty()) {
                            arrayList5.add(yrc.s(uo6.M0(2131745285, null)));
                        }
                        int size2 = arrayList7.size();
                        int i8 = 0;
                        while (i8 < size2) {
                            Object obj4 = arrayList7.get(i8);
                            i8++;
                            yrc yrcVar3 = new yrc(33);
                            yrcVar3.H = (qh7) obj4;
                            arrayList5.add(yrcVar3);
                        }
                    }
                    if (oz8Var.w || ((oz8Var.Q && !oz8Var.R) || (!isEmpty && !arrayList7.isEmpty() && !oz8Var.s))) {
                        arrayList5.add(yrc.q(oz8Var.P * 3, 7));
                        arrayList5.add(yrc.q((oz8Var.P * 3) + 1, 7));
                        arrayList5.add(yrc.q((oz8Var.P * 3) + 2, 7));
                    }
                    oz8Var.U = arrayList5.isEmpty();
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
                eb5 eb5Var = profileActivity.f7;
                eb5Var.b((Bitmap) obj2);
                un0.d(eb5Var, profileActivity.fragmentView);
                profileActivity.g7.d();
                break;
            case 6:
                pa9 pa9Var = (pa9) this.b;
                ArrayList arrayList8 = (ArrayList) obj;
                z6c z6cVar = pa9Var.c;
                dya dyaVar = pa9Var.a;
                qfb qfbVar = pa9Var.e;
                if (qfbVar != null) {
                    if ((!qfbVar.e || qfbVar.g != 783) && qfbVar.l.size() <= 0) {
                        qfb qfbVar2 = pa9Var.e;
                        if (qfbVar2.j && !qfbVar2.i) {
                        }
                    }
                    qfb qfbVar3 = pa9Var.e;
                    int max = Math.max(1, (qfbVar3 == null || (i = qfbVar3.n) == 0) ? 3 : Math.min(3, i));
                    qfb qfbVar4 = pa9Var.e;
                    if (qfbVar4 != null) {
                        ArrayList arrayList9 = qfbVar4.l;
                        int size3 = arrayList9.size();
                        int i9 = 3;
                        int i10 = 0;
                        while (i10 < size3) {
                            Object obj5 = arrayList9.get(i10);
                            i10++;
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj5;
                            yrc j = t85.j(savedStarGift, false, pa9Var.d);
                            j.h = pa9Var.h && (pa9Var.e != dyaVar.d || savedStarGift.pinned_to_top);
                            arrayList8.add(j);
                            i9--;
                            if (i9 == 0) {
                                i9 = 3;
                            }
                        }
                        f = 12.0f;
                        qfb qfbVar5 = pa9Var.e;
                        if (qfbVar5.i || !qfbVar5.j) {
                            int i11 = 0;
                            while (true) {
                                if (i11 < (i9 <= 0 ? 3 : i9)) {
                                    i11++;
                                    yrc q = yrc.q(i11, 34);
                                    q.v = 1;
                                    arrayList8.add(q);
                                }
                            }
                        }
                    } else {
                        f = 12.0f;
                    }
                    if (dyaVar.d == pa9Var.e) {
                        arrayList8.add(yrc.F(cn.M(20.0f)));
                        if (dyaVar.c == yuc.h(pa9Var.b).e()) {
                            int i12 = d7c.t6;
                            int u0 = d7c.u0(i12, z6cVar);
                            String M02 = uo6.M0(2131746235, null);
                            int M = cn.M(24.0f);
                            int i13 = qa9.b;
                            yrc M2 = yrc.M(qa9.class);
                            M2.m = M02;
                            M2.A = 17;
                            M2.C = u0;
                            M2.B = 14.0f;
                            M2.i = M;
                            M2.k = 0;
                            M2.r = false;
                            M2.H = z6cVar;
                            M2.I = Integer.valueOf(i12);
                            arrayList8.add(M2);
                        }
                        arrayList8.add(yrc.F(cn.M(82.0f)));
                    } else if (!arrayList8.isEmpty()) {
                        arrayList8.add(yrc.F(cn.M(82.0f)));
                    }
                    if (!arrayList8.isEmpty()) {
                        arrayList8.add(0, yrc.F(cn.M(pa9Var.M ? 42.0f : f)));
                    }
                    if (pa9Var.f.getSpanCount() != max) {
                        cn.g3(new ba9(pa9Var, max, (byte) 1));
                    }
                    dyaVar.s();
                    dyaVar.post(new v99(dyaVar, (byte) 3));
                    break;
                }
                break;
            case 7:
                kc9 kc9Var = (kc9) this.b;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                if (!kc9Var.W && !kc9Var.V) {
                    kc9Var.K = bitmap;
                    kc9Var.n.invalidate();
                    kc9Var.d();
                    kc9Var.I.b(bitmap2);
                    kc9Var.h.post(new gc9(kc9Var, (byte) 1));
                    break;
                } else {
                    bitmap.recycle();
                    bitmap2.recycle();
                    break;
                }
                break;
            case 8:
                jf9 jf9Var = (jf9) this.b;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                ArrayList arrayList10 = jf9Var.e;
                jf9Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    jf9Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        jf9Var.b.serializeToStream(serializedData);
                        cq7.w1(jf9Var.a).d4.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                }
                jf9Var.d = shareThemeBackdrops != null;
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
                fs9 fs9Var = (fs9) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                ptc ptcVar = fs9Var.f;
                gs9 gs9Var = fs9Var.w;
                ArrayList arrayList13 = gs9Var.q1;
                hr0 hr0Var = fs9Var.h;
                if (hr0Var.getMeasuredHeight() <= 0) {
                    hr0Var.measure(View.MeasureSpec.makeMeasureSpec(cn.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(120.0f), TLObject.FLAG_31));
                }
                yrc F = yrc.F(hr0Var.getMeasuredHeight());
                F.d = -1;
                F.t = true;
                arrayList12.add(F);
                int measuredHeight = (int) ((hr0Var.getMeasuredHeight() / cn.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = fs9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || fs9Var.c != null || fs9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || fs9Var.c != null) {
                        Context context = fs9Var.getContext();
                        int i15 = d7c.F6;
                        int i16 = gs9.u1;
                        tr5 tr5Var = new tr5(context, i15, 21, 0, 0, false, false, gs9Var.K0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = fs9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            tr5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = fs9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                tr5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        f8c.h(d7c.b5, gs9Var.K0, tr5Var);
                        yrc k = yrc.k(tr5Var);
                        k.d = -2;
                        arrayList12.add(k);
                        measuredHeight += 40;
                    }
                    if (fs9Var.b != null) {
                        for (int i17 = 0; i17 < fs9Var.b.options.size(); i17++) {
                            yrc yrcVar4 = new yrc(30);
                            yrcVar4.m = fs9Var.b.options.get(i17).text;
                            yrcVar4.k = R.drawable.msg_arrowright;
                            yrcVar4.d = i17;
                            arrayList12.add(yrcVar4);
                            measuredHeight += 50;
                        }
                    } else if (fs9Var.c != null) {
                        for (int i18 = 0; i18 < fs9Var.c.options.size(); i18++) {
                            yrc yrcVar5 = new yrc(30);
                            yrcVar5.m = fs9Var.c.options.get(i18).text;
                            yrcVar5.k = R.drawable.msg_arrowright;
                            yrcVar5.d = i18;
                            arrayList12.add(yrcVar5);
                            measuredHeight += 50;
                        }
                    } else if (fs9Var.d != null) {
                        if (fs9Var.n == null) {
                            Context context2 = fs9Var.getContext();
                            int i19 = gs9.u1;
                            es9 es9Var = new es9(fs9Var, context2, gs9Var.K0);
                            fs9Var.n = es9Var;
                            es9Var.setShowLimitWhenNear(100);
                        }
                        fs9Var.n.d.setHint(uo6.M0(fs9Var.d.optional ? 2131745798 : 2131745804, null));
                        yrc k2 = yrc.k(fs9Var.n);
                        k2.d = -3;
                        arrayList12.add(k2);
                        long j2 = gs9Var.s1;
                        if (arrayList13 != null && !arrayList13.isEmpty()) {
                            arrayList12.add(yrc.E(uo6.M0(arrayList13.size() > 1 ? 2131745800 : 2131745803, null)));
                        } else if (im3.D(j2)) {
                            arrayList12.add(yrc.E(uo6.M0(2131745799, null)));
                        } else if (fh2.V(cq7.w1(gs9Var.a).O0(Long.valueOf(-j2)))) {
                            arrayList12.add(yrc.E(uo6.M0(2131745802, null)));
                        } else {
                            arrayList12.add(yrc.E(uo6.M0(2131745801, null)));
                        }
                        if (fs9Var.r == null) {
                            d81 d81Var = new d81(gs9Var.K0, fs9Var.getContext(), true);
                            fs9Var.s = d81Var;
                            d81Var.i(uo6.M0(2131745797, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(fs9Var.getContext());
                            fs9Var.r = frameLayout;
                            f8c.h(d7c.b5, gs9Var.K0, frameLayout);
                            fs9Var.r.addView(fs9Var.s, eff.d(-1, 48.0f, v28.D1, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(fs9Var.getContext());
                            f8c.h(d7c.X6, gs9Var.K0, view);
                            fs9Var.r.addView(view, eff.a(-1.0f, 1.0f / cn.p, 48));
                        }
                        fs9Var.s.setEnabled(fs9Var.d.optional || !TextUtils.isEmpty(fs9Var.n.getText()));
                        fs9Var.s.setOnClickListener(new uy8(fs9Var, (byte) 13));
                        yrc k3 = yrc.k(fs9Var.r);
                        k3.d = -4;
                        arrayList12.add(k3);
                        measuredHeight += v28.w1;
                    }
                    ((yrc) y50.g(1, arrayList12)).j = true;
                    if (gs9Var.n1 && fs9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(fs9Var.getContext());
                        Drawable mutate = fs9Var.getContext().getResources().getDrawable(R.drawable.greydivider).mutate();
                        f8c.x(frameLayout2, mutate, d7c.V6, gs9Var.K0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        f8c.x(frameLayout2, colorDrawable, d7c.U6, gs9Var.K0, PorterDuff.Mode.SRC_IN);
                        qr2 qr2Var = new qr2(colorDrawable, mutate, 0, 0);
                        qr2Var.x = true;
                        frameLayout2.setBackground(qr2Var);
                        tj6 tj6Var = new tj6(fs9Var.getContext(), null);
                        tj6Var.setTextSize(1, 14.0f);
                        tj6Var.setText(cn.L2(uo6.M0(2131745795, null), gs9Var.K0, null));
                        f8c.X(tj6Var, d7c.u6, gs9Var.K0);
                        tj6Var.setGravity(17);
                        frameLayout2.addView(tj6Var, eff.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        yrc k4 = yrc.k(frameLayout2);
                        k4.d = -3;
                        arrayList12.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (ptcVar != null) {
                    int i20 = gs9.u1;
                    if (gs9Var.b.getMeasuredHeight() - cn.m < cn.M(measuredHeight)) {
                        ptcVar.i3.j1(false);
                        break;
                    } else {
                        Collections.reverse(arrayList12);
                        ptcVar.i3.j1(true);
                        break;
                    }
                }
                break;
            case 10:
                ((zt9) this.b).l0((ArrayList) obj);
                break;
            case 11:
                yt9 yt9Var = (yt9) this.b;
                ArrayList arrayList14 = (ArrayList) obj;
                HashSet hashSet = yt9Var.e2;
                xt9 xt9Var = yt9Var.S1;
                if (xt9Var != null) {
                    ot9 ot9Var = xt9Var.d;
                    qfb qfbVar6 = xt9Var.c;
                    if (qfbVar6 != null) {
                        ArrayList arrayList15 = qfbVar6.l;
                        if (ot9Var != null) {
                            int currentTime = ConnectionsManager.getInstance(yt9Var.a).getCurrentTime();
                            arrayList14.add(yrc.u(-1, uo6.M0(2131749633, null)));
                            ArrayList arrayList16 = new ArrayList();
                            pe5 pe5Var = xt9Var.e;
                            if (pe5Var != null) {
                                ArrayList arrayList17 = pe5Var.a;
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
                                            if (tL_starGiftUnique.gift_id != xt9Var.b || b98.p(tL_starGiftUnique) || xt9Var.e.e(nftitem.address)) {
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
                                    arrayList14.add(t85.i(0, tL_starGiftUnique2, false, true, false, false, true));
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
                                if (!hashSet.contains(Long.valueOf(savedStarGift2.gift.id)) && !b98.p(savedStarGift2.gift)) {
                                    boolean z2 = savedStarGift2.can_craft_at <= currentTime ? i23 : 0;
                                    yrc i28 = t85.i(0, savedStarGift2.gift, false, true, false, false, true);
                                    i28.g = z2;
                                    arrayList14.add(i28);
                                    i25++;
                                    i24 = 0;
                                }
                            }
                            if (qfbVar6.i || !qfbVar6.j) {
                                int i29 = i25 % 3;
                                int i30 = 6 - i29;
                                int i31 = 0;
                                while (i31 < i30) {
                                    yrc q2 = yrc.q((i31 - i29) + 1, 35);
                                    q2.v = i23;
                                    arrayList14.add(q2);
                                    i31++;
                                    i23 = 1;
                                }
                            } else if (i24 != 0) {
                                arrayList14.add(yrc.g(uo6.M0(2131749632, null)));
                            }
                            if (ot9Var.f > 0 || yt9Var.h2) {
                                yt9Var.h2 = true;
                                String M03 = uo6.M0(2131749635, null);
                                yrc yrcVar6 = new yrc(42);
                                yrcVar6.d = -2;
                                yrcVar6.p = M03;
                                arrayList14.add(yrcVar6);
                                HorizontalScrollView horizontalScrollView = yt9Var.T1;
                                if (horizontalScrollView != null) {
                                    arrayList14.add(yrc.j(-3, horizontalScrollView));
                                }
                                ArrayList arrayList20 = ot9Var.e;
                                int size9 = arrayList20.size();
                                int i32 = 0;
                                while (i32 < size9) {
                                    Object obj11 = arrayList20.get(i32);
                                    i32++;
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = (TL_stars.TL_starGiftUnique) obj11;
                                    if (!tL_starGiftUnique3.my_sale) {
                                        arrayList14.add(t85.i(0, tL_starGiftUnique3, false, true, false, true, true));
                                    }
                                }
                                if (ot9Var.z || !ot9Var.A) {
                                    yrc q3 = yrc.q(10, 35);
                                    q3.v = 1;
                                    arrayList14.add(q3);
                                    yrc q4 = yrc.q(11, 35);
                                    q4.v = 1;
                                    arrayList14.add(q4);
                                    yrc q5 = yrc.q(12, 35);
                                    q5.v = 1;
                                    arrayList14.add(q5);
                                    yrc q6 = yrc.q(13, 35);
                                    q6.v = 1;
                                    arrayList14.add(q6);
                                    yrc q7 = yrc.q(14, 35);
                                    q7.v = 1;
                                    arrayList14.add(q7);
                                    yrc q8 = yrc.q(15, 35);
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
                ((ArrayList) obj).add(yrc.k(((eq5) this.b).S1));
                break;
            case 13:
                iv9 iv9Var = (iv9) this.b;
                ArrayList arrayList21 = (ArrayList) obj;
                arrayList21.add(yrc.j(1, iv9Var.U1));
                arrayList21.add(yrc.j(3, iv9Var.X1));
                if (iv9Var.c2 != null) {
                    arrayList21.add(yrc.j(2, iv9Var.V1));
                    break;
                }
                break;
            case 14:
                az9.T3((az9[]) this.b, (ArrayList) obj, (jtc) obj2);
                break;
            case 15:
                az9 az9Var = (az9) this.b;
                ((Integer) obj).getClass();
                ArrayList arrayList22 = (ArrayList) obj2;
                ArrayList arrayList23 = az9Var.w3;
                ArrayList arrayList24 = new ArrayList(arrayList22.size());
                int size10 = arrayList22.size();
                int i33 = 0;
                while (i33 < size10) {
                    Object obj12 = arrayList22.get(i33);
                    i33++;
                    Object obj13 = ((yrc) obj12).H;
                    if (obj13 instanceof mn0) {
                        arrayList24.add((mn0) obj13);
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
                        mn0 mn0Var = (mn0) obj14;
                        int indexOf = arrayList23.indexOf(mn0Var);
                        if (indexOf < 0) {
                            break;
                        } else {
                            int i37 = indexOf + 1;
                            if (az9.C3(mn0Var) && !((TL_iv.pageBlockDetails) mn0Var.b).open) {
                                int V3 = az9Var.V3(indexOf);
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
                                ox9 ox9Var2 = az9Var.U3;
                                if (ox9Var2 != null) {
                                    ox9Var2.d();
                                }
                                for (int i40 = 0; i40 < arrayList26.size(); i40++) {
                                    arrayList23.set(i34 + i40, (mn0) arrayList26.get(i40));
                                }
                                mn0 mn0Var2 = az9Var.d4;
                                ArrayList arrayList27 = az9.D4;
                                if (mn0Var2 != null) {
                                    ArrayList arrayList28 = mn0Var2.k;
                                    int indexOf2 = arrayList23.indexOf(mn0Var2);
                                    if (indexOf2 >= 0) {
                                        ArrayList arrayList29 = indexOf2 > 0 ? ((mn0) arrayList23.get(indexOf2 - 1)).k : arrayList27;
                                        int i41 = indexOf2 + 1;
                                        if (i41 < arrayList23.size()) {
                                            arrayList27 = ((mn0) arrayList23.get(i41)).k;
                                        }
                                        if (arrayList29.size() < arrayList27.size()) {
                                            arrayList29 = arrayList27;
                                        }
                                        if (!arrayList28.equals(arrayList29)) {
                                            arrayList28.clear();
                                            arrayList28.addAll(arrayList29);
                                            z = true;
                                            boolean C2 = az9Var.C2();
                                            i3 = 0;
                                            while (i3 < arrayList23.size()) {
                                                mn0 mn0Var3 = (mn0) arrayList23.get(i3);
                                                if (!mn0Var3.i && !az9.C3(mn0Var3)) {
                                                    mn0 mn0Var4 = i3 > 0 ? (mn0) arrayList23.get(i3 - 1) : null;
                                                    int max2 = mn0Var4 != null ? Math.max(0, mn0Var4.c) : 0;
                                                    if (az9.J3(mn0Var3.b)) {
                                                        mn0Var3.c = max2;
                                                        if (max2 > 0) {
                                                            mn0Var3.d = mn0Var4.d > 0 ? 1 : 0;
                                                            mn0Var3.e = false;
                                                            mn0Var3.f = false;
                                                        }
                                                    } else {
                                                        int i42 = mn0Var3.c;
                                                        max2++;
                                                        if (i42 > max2) {
                                                            mn0Var3.c = max2;
                                                        } else {
                                                            max2 = i42;
                                                        }
                                                    }
                                                    if (max2 <= 0) {
                                                        mn0Var3.c = 0;
                                                        mn0Var3.d = 0;
                                                        mn0Var3.e = false;
                                                        mn0Var3.f = false;
                                                    }
                                                }
                                                i3++;
                                            }
                                            az9Var.C4();
                                            az9Var.e2();
                                            if (!z || C2) {
                                                az9Var.j3.O(true);
                                                az9Var.I4();
                                            } else {
                                                az9Var.I4();
                                            }
                                            ox9Var = az9Var.U3;
                                            if (ox9Var == null) {
                                                ox9Var.h();
                                                break;
                                            }
                                        }
                                    }
                                }
                                z = false;
                                boolean C22 = az9Var.C2();
                                i3 = 0;
                                while (i3 < arrayList23.size()) {
                                }
                                az9Var.C4();
                                az9Var.e2();
                                if (z) {
                                }
                                az9Var.j3.O(true);
                                az9Var.I4();
                                ox9Var = az9Var.U3;
                                if (ox9Var == null) {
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
                ((ArrayList) obj).add(yrc.k(((eq5) this.b).S1));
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
                epa epaVar = (epa) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    epaVar.getMessagesController().e4(updates, false);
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
                uhb uhbVar = (uhb) this.b;
                ArrayList arrayList30 = (ArrayList) obj;
                arrayList30.add(yrc.v(uo6.M0(2131743663, null)));
                ArrayList w = zfb.v(uhbVar.a, false).w();
                if (w == null || w.isEmpty()) {
                    arrayList30.add(yrc.p(31));
                    arrayList30.add(yrc.p(31));
                    arrayList30.add(yrc.p(31));
                    arrayList30.add(yrc.p(31));
                    arrayList30.add(yrc.p(31));
                } else {
                    int i43 = 0;
                    int i44 = 1;
                    for (int i45 = 0; i45 < w.size(); i45++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i45);
                        if (!tL_starsTopupOption.extended || uhbVar.T1) {
                            arrayList30.add(phb.i(i45, i44, tL_starsTopupOption));
                            i44++;
                        } else {
                            i43++;
                        }
                    }
                    boolean z3 = uhbVar.T1;
                    if (!z3 && i43 > 0) {
                        String M04 = uo6.M0(z3 ? 2131747410 : 2131747401, null);
                        boolean z4 = !uhbVar.T1;
                        int i46 = lhb.b;
                        yrc M3 = yrc.M(lhb.class);
                        M3.d = -1;
                        M3.m = M04;
                        M3.f = z4;
                        M3.r = true;
                        arrayList30.add(M3);
                    }
                }
                arrayList30.add(yrc.k(uhbVar.R1));
                break;
        }
    }
}
