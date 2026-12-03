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
import java.util.HashMap;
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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn8 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rn8(Object obj, byte b) {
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
        lm9 lm9Var;
        xn9 xn9Var = (xn9) this.b;
        ((Integer) obj).getClass();
        ArrayList arrayList = (ArrayList) obj2;
        ArrayList arrayList2 = xn9Var.t3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj3 = arrayList.get(i2);
            i2++;
            Object obj4 = ((cec) obj3).H;
            if (obj4 instanceof kl0) {
                arrayList3.add((kl0) obj4);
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
                kl0 kl0Var = (kl0) obj5;
                int indexOf = arrayList2.indexOf(kl0Var);
                if (indexOf < 0) {
                    return;
                }
                int i7 = indexOf + 1;
                if (xn9.A3(kl0Var) && !((TL_iv.pageBlockDetails) kl0Var.b).open) {
                    int T3 = xn9Var.T3(indexOf);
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
                        lm9 lm9Var2 = xn9Var.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.d();
                        }
                        for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                            arrayList2.set(i3 + i10, (kl0) arrayList5.get(i10));
                        }
                        kl0 kl0Var2 = xn9Var.a4;
                        ArrayList arrayList6 = xn9.A4;
                        if (kl0Var2 != null) {
                            ArrayList arrayList7 = kl0Var2.k;
                            int indexOf2 = arrayList2.indexOf(kl0Var2);
                            if (indexOf2 >= 0) {
                                ArrayList arrayList8 = indexOf2 > 0 ? ((kl0) arrayList2.get(indexOf2 - 1)).k : arrayList6;
                                int i11 = indexOf2 + 1;
                                if (i11 < arrayList2.size()) {
                                    arrayList6 = ((kl0) arrayList2.get(i11)).k;
                                }
                                if (arrayList8.size() < arrayList6.size()) {
                                    arrayList8 = arrayList6;
                                }
                                if (!arrayList7.equals(arrayList8)) {
                                    arrayList7.clear();
                                    arrayList7.addAll(arrayList8);
                                    z = true;
                                    boolean A2 = xn9Var.A2();
                                    i = 0;
                                    while (i < arrayList2.size()) {
                                        kl0 kl0Var3 = (kl0) arrayList2.get(i);
                                        if (!kl0Var3.i && !xn9.A3(kl0Var3)) {
                                            kl0 kl0Var4 = i > 0 ? (kl0) arrayList2.get(i - 1) : null;
                                            int max = kl0Var4 != null ? Math.max(0, kl0Var4.c) : 0;
                                            if (xn9.H3(kl0Var3.b)) {
                                                kl0Var3.c = max;
                                                if (max > 0) {
                                                    kl0Var3.d = kl0Var4.d > 0 ? 1 : 0;
                                                    kl0Var3.e = false;
                                                    kl0Var3.f = false;
                                                }
                                            } else {
                                                int i12 = kl0Var3.c;
                                                max++;
                                                if (i12 > max) {
                                                    kl0Var3.c = max;
                                                } else {
                                                    max = i12;
                                                }
                                            }
                                            if (max <= 0) {
                                                kl0Var3.c = 0;
                                                kl0Var3.d = 0;
                                                kl0Var3.e = false;
                                                kl0Var3.f = false;
                                            }
                                        }
                                        i++;
                                    }
                                    xn9Var.A4();
                                    xn9Var.c2();
                                    if (!z || A2) {
                                        xn9Var.g3.O(true);
                                        xn9Var.G4();
                                    } else {
                                        xn9Var.G4();
                                    }
                                    lm9Var = xn9Var.R3;
                                    if (lm9Var == null) {
                                        lm9Var.h();
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        z = false;
                        boolean A22 = xn9Var.A2();
                        i = 0;
                        while (i < arrayList2.size()) {
                        }
                        xn9Var.A4();
                        xn9Var.c2();
                        if (z) {
                        }
                        xn9Var.g3.O(true);
                        xn9Var.G4();
                        lm9Var = xn9Var.R3;
                        if (lm9Var == null) {
                        }
                    }
                }
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        n7a n7aVar = (n7a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        m7a m7aVar = n7aVar.X1;
        m7a m7aVar2 = n7aVar.W1;
        TLRPC.User user = n7aVar.P1;
        m7a m7aVar3 = n7aVar.V1;
        if (m7aVar3 != null) {
            ArrayList arrayList2 = m7aVar3.d;
            if (m7aVar2 != null) {
                ArrayList arrayList3 = m7aVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(ygc.h(n7aVar.a).e()));
                arrayList.add(cec.F(3, pl.M(64.0f)));
                int i = 29;
                if (m7aVar != null && !TextUtils.isEmpty(m7aVar.c.q)) {
                    ArrayList arrayList4 = m7aVar.d;
                    int size = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList4.get(i2);
                        i2++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(vh3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(vh3.d(tLObject)));
                            cec x = cec.x(tLObject);
                            x.M(vh3.d(tLObject) == vh3.d(n7aVar.R1));
                            arrayList.add(x);
                        }
                    }
                    if (m7aVar.f) {
                        arrayList.add(cec.p(29));
                        arrayList.add(cec.p(29));
                        arrayList.add(cec.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(cec.k(n7aVar.U1));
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
                        if (vh3.d((TLObject) obj4) == vh3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(vh3.d(user)))) {
                                arrayList.add(cec.s(qf6.M0(oe2.V(n7aVar.O1) ? 2131752483 : 2131749245, null)));
                                hashSet.add(Long.valueOf(vh3.d(user)));
                                cec x2 = cec.x(user);
                                x2.M(vh3.d(user) == vh3.d(n7aVar.R1));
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
                    if (!hashSet.contains(Long.valueOf(vh3.d(tLObject2)))) {
                        if (z) {
                            arrayList.add(cec.s(qf6.M0(oe2.V(n7aVar.O1) ? 2131752483 : 2131749245, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(vh3.d(tLObject2)));
                        cec x3 = cec.x(tLObject2);
                        x3.M(vh3.d(tLObject2) == vh3.d(n7aVar.R1));
                        arrayList.add(x3);
                    }
                    i = i5;
                }
                int i6 = i;
                if (m7aVar3.f) {
                    arrayList.add(cec.p(i6));
                    arrayList.add(cec.p(i6));
                    arrayList.add(cec.p(i6));
                }
                if (user == null || hashSet.contains(Long.valueOf(vh3.d(user)))) {
                    z2 = true;
                } else {
                    arrayList.add(cec.s(qf6.M0(oe2.V(n7aVar.O1) ? 2131752246 : 2131749174, null)));
                    hashSet.add(Long.valueOf(vh3.d(user)));
                    cec x4 = cec.x(user);
                    x4.M(vh3.d(user) == vh3.d(n7aVar.R1));
                    arrayList.add(x4);
                    z2 = false;
                }
                int size4 = arrayList3.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj6 = arrayList3.get(i7);
                    i7++;
                    TLObject tLObject3 = (TLObject) obj6;
                    if (!hashSet.contains(Long.valueOf(vh3.d(tLObject3)))) {
                        if (z2) {
                            arrayList.add(cec.s(qf6.M0(oe2.V(n7aVar.O1) ? 2131752246 : 2131749174, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(vh3.d(tLObject3)));
                        cec x5 = cec.x(tLObject3);
                        x5.M(vh3.d(tLObject3) == vh3.d(n7aVar.R1));
                        arrayList.add(x5);
                    }
                }
                if (arrayList3.isEmpty() || !m7aVar2.f) {
                    return;
                }
                arrayList.add(cec.p(i6));
                arrayList.add(cec.p(i6));
                arrayList.add(cec.p(i6));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        m7a m7aVar = (m7a) this.b;
        ArrayList arrayList = m7aVar.e;
        TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = m7aVar.a;
        ArrayList arrayList2 = m7aVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (m7aVar.r) {
                arrayList2.clear();
                m7aVar.r = false;
            }
            m7aVar.h = true;
            m7aVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        ah7.s1(i).k4(channels_channelparticipants.users, false);
        ah7.s1(i).d4(channels_channelparticipants.chats, false);
        if (m7aVar.r) {
            arrayList2.clear();
            m7aVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = channels_channelparticipants.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject b2 = ah7.s1(i).b2(vh3.n(channelParticipant.peer));
            if (b2 != null) {
                arrayList2.add(b2);
            }
        }
        if (channels_channelparticipants.participants.size() < 30) {
            m7aVar.h = true;
        }
        m7aVar.f = false;
        int size3 = arrayList.size();
        while (i2 < size3) {
            Object obj4 = arrayList.get(i2);
            i2++;
            ((Runnable) obj4).run();
        }
    }

    private final void e(Object obj, Object obj2) {
        s7a s7aVar = (s7a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        t2b t2bVar = s7aVar.P1;
        if (t2bVar == null) {
            return;
        }
        ArrayList arrayList2 = t2bVar.l;
        arrayList.add(cec.E(pl.M(16.0f)));
        if (t2bVar.i && arrayList2.isEmpty()) {
            cec q = cec.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            cec q2 = cec.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            cec q3 = cec.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            cec q4 = cec.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            cec q5 = cec.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            cec q6 = cec.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            cec q7 = cec.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            cec q8 = cec.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            cec q9 = cec.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(s7aVar.O1))) {
                    int i4 = b15.b;
                    cec L = cec.L(b15.class);
                    L.v = 1;
                    L.A = 0;
                    L.H = savedStarGift;
                    L.r = true;
                    L.f = true;
                    L.s = false;
                    HashSet hashSet = s7aVar.Q1;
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
            if (t2bVar.i || !t2bVar.j) {
                while (true) {
                    if (i >= (i2 <= 0 ? 3 : i2)) {
                        break;
                    }
                    i++;
                    cec q10 = cec.q(i, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(cec.E(pl.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        TL_stories.StoryItem storyItem;
        v7a v7aVar = (v7a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        int i = v7aVar.S1;
        qbb qbbVar = v7aVar.Q1;
        if (qbbVar == null) {
            return;
        }
        arrayList.add(cec.E(pl.M(16.0f)));
        ArrayList arrayList2 = qbbVar.i;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = i;
        int i4 = 0;
        while (i4 < size) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            u87 u87Var = (u87) obj3;
            int i5 = mdb.c;
            cec L = cec.L(mdb.class);
            L.v = 1;
            L.A = 0;
            L.H = u87Var;
            L.C = (u87Var == null || (storyItem = u87Var.l) == null) ? -1L : storyItem.id;
            L.f = true;
            L.w = i;
            L.M(v7aVar.R1.containsKey(Integer.valueOf(u87Var.f1())));
            L.v = 1;
            arrayList.add(L);
            i3--;
            if (i3 == 0) {
                i3 = i;
            }
        }
        if (qbbVar.k() || !qbbVar.r) {
            while (true) {
                if (i2 >= (i3 <= 0 ? i : i3)) {
                    break;
                }
                i2++;
                cec q = cec.q(i2, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(cec.E(pl.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        ywa ywaVar = (ywa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = ywaVar.U1;
        boolean z = ywaVar.l2;
        ef0 ef0Var = ywaVar.X1;
        ArrayList arrayList3 = ywaVar.S1;
        ArrayList arrayList4 = ywaVar.R1;
        ef0 ef0Var2 = ywaVar.W1;
        ef0 ef0Var3 = ywaVar.V1;
        ArrayList arrayList5 = ywaVar.T1;
        if (arrayList5 == null || arrayList4 == null || arrayList3 == null) {
            return;
        }
        arrayList.add(cec.E(pl.M(315.0f)));
        int i = 0;
        ef0Var3.a = 0;
        ef0Var3.b();
        ef0Var2.a = 0;
        ef0Var2.b();
        ef0Var.a = 0;
        ef0Var.b();
        int i2 = ywaVar.a2.s;
        if (i2 == 0) {
            arrayList.add(cec.g(pl.U2(qf6.H(',', z ? "GiftPreviewCountModelsCrafting" : "GiftPreviewCountModels", arrayList5.size()))));
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList5.get(i3);
                i3++;
                arrayList.add(vwa.i(i2, new uwa((TL_stars.starGiftAttributeBackdrop) ef0Var3.b(), (TL_stars.starGiftAttributePattern) ef0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(cec.g(pl.U2(qf6.H(',', z ? "GiftPreviewCountModelsCrafting2" : "GiftPreviewCountModels", arrayList5.size()))));
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                arrayList.add(vwa.i(i2, new uwa((TL_stars.starGiftAttributeBackdrop) ef0Var3.b(), (TL_stars.starGiftAttributePattern) ef0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
            }
            return;
        }
        if (i2 == 1) {
            arrayList.add(cec.g(pl.U2(qf6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj5 = arrayList4.get(i);
                i++;
                arrayList.add(vwa.i(i2, new uwa((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) ef0Var2.b(), (TL_stars.starGiftAttributeModel) ef0Var.b())));
            }
            return;
        }
        if (i2 == 2) {
            arrayList.add(cec.g(pl.U2(qf6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj6 = arrayList3.get(i);
                i++;
                arrayList.add(vwa.i(i2, new uwa((TL_stars.starGiftAttributeBackdrop) ef0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) ef0Var.b())));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        r4b r4bVar = (r4b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(cec.k(r4bVar.O1));
        arrayList.add(cec.v(qf6.M0(2131743850, null)));
        ArrayList r = c3b.v(r4bVar.a, false).r();
        if (r == null || r.isEmpty()) {
            arrayList.add(cec.p(31));
            arrayList.add(cec.p(31));
            arrayList.add(cec.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < r.size(); i3++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i3);
                if (r4bVar.T1 || !tL_starsGiftOption.extended) {
                    int i4 = i2 + 1;
                    int i5 = s4b.b;
                    cec L = cec.L(s4b.class);
                    L.d = i3;
                    L.A = i2;
                    long j = tL_starsGiftOption.stars;
                    L.C = j;
                    L.m = qf6.H(' ', "StarsCount", (int) j);
                    L.n = tL_starsGiftOption.loadingStorePrice ? null : bj0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    L.H = tL_starsGiftOption;
                    arrayList.add(L);
                    i2 = i4;
                } else {
                    i++;
                }
            }
            boolean z = r4bVar.T1;
            if (!z && i > 0) {
                String M0 = qf6.M0(z ? 2131747559 : 2131747550, null);
                boolean z2 = !r4bVar.T1;
                int i6 = o4b.b;
                cec L2 = cec.L(o4b.class);
                L2.d = -1;
                L2.m = M0;
                L2.f = z2;
                L2.r = true;
                arrayList.add(L2);
            }
        }
        arrayList.add(cec.k(r4bVar.P1));
    }

    private final void i(Object obj, Object obj2) {
        v4b v4bVar = (v4b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        long j = v4bVar.O1;
        bs0 bs0Var = v4bVar.P1;
        arrayList.add(cec.m(bs0Var));
        boolean z = v4bVar.U1;
        if (z) {
            arrayList.add(cec.v(qf6.M0(2131743850, null)));
        }
        ArrayList w = c3b.v(v4bVar.a, false).w();
        if (z) {
            if (w == null || w.isEmpty()) {
                arrayList.add(cec.p(31));
                arrayList.add(cec.p(31));
                arrayList.add(cec.p(31));
            } else {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !v4bVar.W1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(s4b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(cec.k(bs0Var));
                    arrayList.add(cec.v(qf6.M0(2131743850, null)));
                    int i5 = 0;
                    for (int i6 = 0; i6 < w.size(); i6++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i6);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(s4b.i(i6, i3, tL_starsTopupOption2));
                            i5++;
                            i3++;
                        }
                    }
                    if (i5 == 0) {
                        int i7 = 0;
                        while (i7 < w.size()) {
                            arrayList.add(s4b.i(i7, i3, (TL_stars.TL_starsTopupOption) w.get(i7)));
                            i7++;
                            i3++;
                        }
                        boolean z3 = v4bVar.W1;
                        if (!z3 && i2 > 0) {
                            String M0 = qf6.M0(z3 ? 2131747559 : 2131747550, null);
                            boolean z4 = !v4bVar.W1;
                            int i8 = o4b.b;
                            cec L = cec.L(o4b.class);
                            L.d = -1;
                            L.m = M0;
                            L.f = z4;
                            L.r = true;
                            arrayList.add(L);
                        }
                    } else {
                        v4bVar.W1 = true;
                    }
                } else if (i > 0) {
                    boolean z5 = v4bVar.W1;
                    if (!z5 && i2 > 0) {
                        String M02 = qf6.M0(z5 ? 2131747559 : 2131747550, null);
                        boolean z6 = !v4bVar.W1;
                        int i9 = o4b.b;
                        cec L2 = cec.L(o4b.class);
                        L2.d = -1;
                        L2.m = M02;
                        L2.f = z6;
                        L2.r = true;
                        arrayList.add(L2);
                    }
                } else {
                    int i10 = 0;
                    while (i10 < w.size()) {
                        arrayList.add(s4b.i(i10, i3, (TL_stars.TL_starsTopupOption) w.get(i10)));
                        i10++;
                        i3++;
                    }
                }
            }
        }
        arrayList.add(cec.k(v4bVar.Q1));
    }

    private final void j(Object obj, Object obj2) {
        w4b w4bVar = (w4b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(cec.v(qf6.M0(2131743850, null)));
        ArrayList w = c3b.v(w4bVar.a, false).w();
        if (w == null || w.isEmpty()) {
            arrayList.add(cec.p(31));
            arrayList.add(cec.p(31));
            arrayList.add(cec.p(31));
            arrayList.add(cec.p(31));
            arrayList.add(cec.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < w.size(); i3++) {
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i3);
                if (!tL_starsTopupOption.extended || w4bVar.Q1) {
                    arrayList.add(s4b.i(i3, i2, tL_starsTopupOption));
                    i2++;
                } else {
                    i++;
                }
            }
            boolean z = w4bVar.Q1;
            if (!z && i > 0) {
                String M0 = qf6.M0(z ? 2131747559 : 2131747550, null);
                boolean z2 = !w4bVar.Q1;
                int i4 = o4b.b;
                cec L = cec.L(o4b.class);
                L.d = -1;
                L.m = M0;
                L.f = z2;
                L.r = true;
                arrayList.add(L);
            }
        }
        arrayList.add(cec.k(w4bVar.O1));
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        int i;
        ArrayList arrayList;
        j55 j55Var;
        String str;
        String str2;
        byte b = this.a;
        char c = 3;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((y0) obj3).a((TL_stats.TL_statsPollStats) obj);
                break;
            case 1:
                oo8 oo8Var = (oo8) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                String M0 = qf6.M0(2131754261, null);
                cec cecVar = new cec(2);
                cecVar.m = M0;
                cecVar.k = R.raw.bubble;
                arrayList2.add(cecVar);
                cec i2 = cec.i(1, qf6.M0(2131754262, null));
                i2.M(oo8Var.n);
                arrayList2.add(i2);
                arrayList2.add(cec.C(2, null));
                if (oo8Var.n) {
                    arrayList2.add(cec.v(qf6.M0(2131746591, null)));
                    int[] a = usa.a(new int[]{0, 10, 50, 100, es7.d3, es7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) oo8Var.getMessagesController().n4.R1.f());
                    zf8 zf8Var = new zf8((byte) 3);
                    tsa tsaVar = new tsa();
                    tsaVar.c = a;
                    tsaVar.d = (byte) 20;
                    tsaVar.e = zf8Var;
                    oo8Var.b.d((int) Utilities.k(oo8Var.r, 10000L, 0L), tsaVar, new lm7(oo8Var, (byte) 17));
                    arrayList2.add(cec.j(3, oo8Var.b));
                    arrayList2.add(cec.C(4, oo8Var.r > 0 ? oo8Var.a0() : null));
                    TLRPC.Chat M02 = oo8Var.getMessagesController().M0(Long.valueOf(oo8Var.a));
                    if (M02 != null && !TextUtils.isEmpty(oe2.K(M02, false))) {
                        oo8Var.c.setLink(oo8Var.getMessagesController().P2 + "/" + oe2.K(M02, false) + "?direct");
                        arrayList2.add(cec.v(qf6.M0(2131752351, null)));
                        arrayList2.add(cec.j(5, oo8Var.c));
                        break;
                    }
                }
                break;
            case 2:
                so8 so8Var = (so8) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                ArrayList arrayList4 = so8Var.e;
                ArrayList arrayList5 = so8Var.n;
                if (so8Var.d == null) {
                    arrayList3.add(cec.q(-1, 7));
                    arrayList3.add(cec.q(-2, 7));
                    arrayList3.add(cec.q(-3, 7));
                    so8Var.R = false;
                    break;
                } else {
                    boolean isEmpty = TextUtils.isEmpty(so8Var.x);
                    if (isEmpty) {
                        if (!arrayList4.isEmpty()) {
                            arrayList3.add(cec.s(qf6.M0(2131745434, null)));
                        }
                        int size = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj4 = arrayList4.get(i3);
                            i3++;
                            cec cecVar2 = new cec(33);
                            cecVar2.H = (u87) obj4;
                            arrayList3.add(cecVar2);
                        }
                    } else {
                        if (!arrayList5.isEmpty()) {
                            arrayList3.add(cec.s(qf6.M0(2131745435, null)));
                        }
                        int size2 = arrayList5.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj5 = arrayList5.get(i4);
                            i4++;
                            cec cecVar3 = new cec(33);
                            cecVar3.H = (u87) obj5;
                            arrayList3.add(cecVar3);
                        }
                    }
                    if (so8Var.w || ((so8Var.N && !so8Var.O) || (!isEmpty && !arrayList5.isEmpty() && !so8Var.s))) {
                        arrayList3.add(cec.q(so8Var.M * 3, 7));
                        arrayList3.add(cec.q((so8Var.M * 3) + 1, 7));
                        arrayList3.add(cec.q((so8Var.M * 3) + 2, 7));
                    }
                    so8Var.R = arrayList3.isEmpty();
                    break;
                }
            case 3:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj3;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                if (passkeys != null) {
                    privacySettingsActivity.e = passkeys.passkeys;
                    privacySettingsActivity.F0(true);
                    break;
                }
                break;
            case 4:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                RectF rectF = ProfileActivity.a7;
                y25 y25Var = profileActivity.R6;
                y25Var.a((Bitmap) obj2);
                sl0.d(y25Var, profileActivity.fragmentView);
                profileActivity.S6.d();
                break;
            case 5:
                lz8 lz8Var = (lz8) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                stb stbVar = lz8Var.c;
                sla slaVar = lz8Var.a;
                t2b t2bVar = lz8Var.e;
                if (t2bVar != null) {
                    if ((!t2bVar.e || t2bVar.g != 783) && t2bVar.l.size() <= 0) {
                        t2b t2bVar2 = lz8Var.e;
                        if (t2bVar2.j && !t2bVar2.i) {
                        }
                    }
                    t2b t2bVar3 = lz8Var.e;
                    int max = Math.max(1, (t2bVar3 == null || (i = t2bVar3.n) == 0) ? 3 : Math.min(3, i));
                    t2b t2bVar4 = lz8Var.e;
                    if (t2bVar4 != null) {
                        ArrayList arrayList7 = t2bVar4.l;
                        int size3 = arrayList7.size();
                        int i5 = 0;
                        while (true) {
                            int i6 = 3;
                            while (i5 < size3) {
                                Object obj6 = arrayList7.get(i5);
                                i5++;
                                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj6;
                                boolean z = lz8Var.d;
                                int i7 = b15.b;
                                cec L = cec.L(b15.class);
                                L.v = 1;
                                L.A = 0;
                                L.H = savedStarGift;
                                L.r = true;
                                L.f = false;
                                L.s = z;
                                L.h = lz8Var.h && (lz8Var.e != slaVar.d || savedStarGift.pinned_to_top);
                                arrayList6.add(L);
                                i6--;
                                if (i6 == 0) {
                                    break;
                                }
                            }
                            t2b t2bVar5 = lz8Var.e;
                            if (t2bVar5.i || !t2bVar5.j) {
                                int i8 = 0;
                                while (true) {
                                    if (i8 < (i6 <= 0 ? 3 : i6)) {
                                        i8++;
                                        cec q = cec.q(i8, 34);
                                        q.v = 1;
                                        arrayList6.add(q);
                                    }
                                }
                            }
                        }
                    }
                    if (slaVar.d == lz8Var.e) {
                        arrayList6.add(cec.E(pl.M(20.0f)));
                        if (slaVar.c == ygc.h(lz8Var.b).e()) {
                            int i9 = wtb.z6;
                            int v0 = wtb.v0(i9, stbVar);
                            String M03 = qf6.M0(2131746385, null);
                            int M = pl.M(24.0f);
                            int i10 = mz8.b;
                            cec L2 = cec.L(mz8.class);
                            L2.m = M03;
                            L2.A = 17;
                            L2.C = v0;
                            L2.B = 14.0f;
                            L2.i = M;
                            L2.k = 0;
                            L2.r = false;
                            L2.H = stbVar;
                            L2.I = Integer.valueOf(i9);
                            arrayList6.add(L2);
                        }
                        arrayList6.add(cec.E(pl.M(82.0f)));
                    } else if (!arrayList6.isEmpty()) {
                        arrayList6.add(cec.E(pl.M(82.0f)));
                    }
                    if (!arrayList6.isEmpty()) {
                        arrayList6.add(0, cec.E(pl.M(lz8Var.J ? 42.0f : 12.0f)));
                    }
                    if (lz8Var.f.getSpanCount() != max) {
                        pl.e3(new wy8(lz8Var, max, (byte) 1));
                    }
                    slaVar.r();
                    slaVar.post(new qy8(slaVar, (byte) 3));
                    break;
                }
                break;
            case 6:
                c19 c19Var = (c19) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                if (!c19Var.T && !c19Var.S) {
                    c19Var.H = bitmap;
                    c19Var.n.invalidate();
                    c19Var.d();
                    c19Var.F.a(bitmap2);
                    c19Var.h.post(new y09(c19Var, (byte) 1));
                    break;
                } else {
                    bitmap.recycle();
                    bitmap2.recycle();
                    break;
                }
                break;
            case 7:
                z39 z39Var = (z39) obj3;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                ArrayList arrayList8 = z39Var.e;
                z39Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    z39Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        z39Var.b.serializeToStream(serializedData);
                        ah7.s1(z39Var.a).a4.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                }
                z39Var.d = shareThemeBackdrops != null;
                ArrayList arrayList9 = new ArrayList(arrayList8);
                arrayList8.clear();
                int size4 = arrayList9.size();
                int i11 = 0;
                while (i11 < size4) {
                    Object obj7 = arrayList9.get(i11);
                    i11++;
                    ((Runnable) obj7).run();
                }
                break;
            case 8:
                xg9 xg9Var = (xg9) obj3;
                ArrayList arrayList10 = (ArrayList) obj;
                qfc qfcVar = xg9Var.f;
                yg9 yg9Var = xg9Var.w;
                ArrayList arrayList11 = yg9Var.n1;
                hp0 hp0Var = xg9Var.h;
                if (hp0Var.getMeasuredHeight() <= 0) {
                    hp0Var.measure(View.MeasureSpec.makeMeasureSpec(pl.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(120.0f), TLObject.FLAG_31));
                }
                cec E = cec.E(hp0Var.getMeasuredHeight());
                E.d = -1;
                E.t = true;
                arrayList10.add(E);
                int measuredHeight = (int) ((hp0Var.getMeasuredHeight() / pl.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = xg9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || xg9Var.c != null || xg9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || xg9Var.c != null) {
                        Context context = xg9Var.getContext();
                        int i12 = wtb.L6;
                        int i13 = yg9.r1;
                        hj5 hj5Var = new hj5(context, i12, 21, 0, 0, false, false, yg9Var.H0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = xg9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            hj5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = xg9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                hj5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        uub.h(wtb.h5, yg9Var.H0, hj5Var);
                        cec k = cec.k(hj5Var);
                        k.d = -2;
                        arrayList10.add(k);
                        measuredHeight += 40;
                    }
                    if (xg9Var.b != null) {
                        for (int i14 = 0; i14 < xg9Var.b.options.size(); i14++) {
                            cec cecVar4 = new cec(30);
                            cecVar4.m = xg9Var.b.options.get(i14).text;
                            cecVar4.k = R.drawable.msg_arrowright;
                            cecVar4.d = i14;
                            arrayList10.add(cecVar4);
                            measuredHeight += 50;
                        }
                    } else if (xg9Var.c != null) {
                        for (int i15 = 0; i15 < xg9Var.c.options.size(); i15++) {
                            cec cecVar5 = new cec(30);
                            cecVar5.m = xg9Var.c.options.get(i15).text;
                            cecVar5.k = R.drawable.msg_arrowright;
                            cecVar5.d = i15;
                            arrayList10.add(cecVar5);
                            measuredHeight += 50;
                        }
                    } else if (xg9Var.d != null) {
                        if (xg9Var.n == null) {
                            Context context2 = xg9Var.getContext();
                            int i16 = yg9.r1;
                            wg9 wg9Var = new wg9(xg9Var, context2, yg9Var.H0);
                            xg9Var.n = wg9Var;
                            wg9Var.setShowLimitWhenNear(100);
                        }
                        xg9Var.n.d.setHint(qf6.M0(xg9Var.d.optional ? 2131745948 : 2131745954, null));
                        cec k2 = cec.k(xg9Var.n);
                        k2.d = -3;
                        arrayList10.add(k2);
                        long j = yg9Var.p1;
                        if (arrayList11 != null && !arrayList11.isEmpty()) {
                            arrayList10.add(cec.D(qf6.M0(arrayList11.size() > 1 ? 2131745950 : 2131745953, null)));
                        } else if (vh3.D(j)) {
                            arrayList10.add(cec.D(qf6.M0(2131745949, null)));
                        } else if (oe2.V(ah7.s1(yg9Var.a).M0(Long.valueOf(-j)))) {
                            arrayList10.add(cec.D(qf6.M0(2131745952, null)));
                        } else {
                            arrayList10.add(cec.D(qf6.M0(2131745951, null)));
                        }
                        if (xg9Var.r == null) {
                            b61 b61Var = new b61(yg9Var.H0, xg9Var.getContext(), true);
                            xg9Var.s = b61Var;
                            b61Var.i(qf6.M0(2131745947, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(xg9Var.getContext());
                            xg9Var.r = frameLayout;
                            uub.h(wtb.h5, yg9Var.H0, frameLayout);
                            xg9Var.r.addView(xg9Var.s, sye.d(-1, 48.0f, es7.D1, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(xg9Var.getContext());
                            uub.h(wtb.d7, yg9Var.H0, view);
                            xg9Var.r.addView(view, sye.a(-1.0f, 1.0f / pl.p, 48));
                        }
                        xg9Var.s.setEnabled(xg9Var.d.optional || !TextUtils.isEmpty(xg9Var.n.getText()));
                        xg9Var.s.setOnClickListener(new xs8(xg9Var, (byte) 6));
                        cec k3 = cec.k(xg9Var.r);
                        k3.d = -4;
                        arrayList10.add(k3);
                        measuredHeight += es7.w1;
                    }
                    ((cec) a10.g(1, arrayList10)).j = true;
                    if (yg9Var.k1 && xg9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(xg9Var.getContext());
                        Drawable mutate = xg9Var.getContext().getResources().getDrawable(R.drawable.greydivider).mutate();
                        uub.x(frameLayout2, mutate, wtb.b7, yg9Var.H0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        uub.x(frameLayout2, colorDrawable, wtb.a7, yg9Var.H0, PorterDuff.Mode.SRC_IN);
                        qo2 qo2Var = new qo2(colorDrawable, mutate, 0, 0);
                        qo2Var.x = true;
                        frameLayout2.setBackground(qo2Var);
                        oa6 oa6Var = new oa6(xg9Var.getContext(), null);
                        oa6Var.setTextSize(1, 14.0f);
                        oa6Var.setText(pl.J2(qf6.M0(2131745945, null), yg9Var.H0, null));
                        uub.X(oa6Var, wtb.A6, yg9Var.H0);
                        oa6Var.setGravity(17);
                        frameLayout2.addView(oa6Var, sye.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        cec k4 = cec.k(frameLayout2);
                        k4.d = -3;
                        arrayList10.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (qfcVar != null) {
                    int i17 = yg9.r1;
                    if (yg9Var.b.getMeasuredHeight() - pl.m < pl.M(measuredHeight)) {
                        qfcVar.f3.j1(false);
                        break;
                    } else {
                        Collections.reverse(arrayList10);
                        qfcVar.f3.j1(true);
                        break;
                    }
                }
                break;
            case 9:
                yi9 yi9Var = (yi9) obj3;
                ArrayList arrayList12 = (ArrayList) obj;
                pi9 pi9Var = yi9Var.e;
                ArrayList arrayList13 = pi9Var.e;
                int size5 = arrayList13.size();
                int i18 = 0;
                while (i18 < size5) {
                    Object obj8 = arrayList13.get(i18);
                    i18++;
                    arrayList12.add(b15.i(0, (TL_stars.TL_starGiftUnique) obj8, false, false, false, true, false));
                }
                if (pi9Var.z || !pi9Var.A) {
                    cec q2 = cec.q(-1, 34);
                    q2.v = 1;
                    arrayList12.add(q2);
                    cec q3 = cec.q(-2, 34);
                    q3.v = 1;
                    arrayList12.add(q3);
                    cec q4 = cec.q(-3, 34);
                    q4.v = 1;
                    arrayList12.add(q4);
                    if (pi9Var.e.isEmpty()) {
                        cec q5 = cec.q(-4, 34);
                        q5.v = 1;
                        arrayList12.add(q5);
                        cec q6 = cec.q(-5, 34);
                        q6.v = 1;
                        arrayList12.add(q6);
                        cec q7 = cec.q(-6, 34);
                        q7.v = 1;
                        arrayList12.add(q7);
                        cec q8 = cec.q(-7, 34);
                        q8.v = 1;
                        arrayList12.add(q8);
                        cec q9 = cec.q(-8, 34);
                        q9.v = 1;
                        arrayList12.add(q9);
                        cec q10 = cec.q(-9, 34);
                        q10.v = 1;
                        arrayList12.add(q10);
                        cec q11 = cec.q(-10, 34);
                        q11.v = 1;
                        arrayList12.add(q11);
                        cec q12 = cec.q(-11, 34);
                        q12.v = 1;
                        arrayList12.add(q12);
                        cec q13 = cec.q(-12, 34);
                        q13.v = 1;
                        arrayList12.add(q13);
                        cec q14 = cec.q(-13, 34);
                        q14.v = 1;
                        arrayList12.add(q14);
                        cec q15 = cec.q(-14, 34);
                        q15.v = 1;
                        arrayList12.add(q15);
                        cec q16 = cec.q(-15, 34);
                        q16.v = 1;
                        arrayList12.add(q16);
                    }
                }
                yi9Var.t0(arrayList12.isEmpty() && !pi9Var.z);
                break;
            case 10:
                xi9 xi9Var = (xi9) obj3;
                ArrayList arrayList14 = (ArrayList) obj;
                wi9 wi9Var = xi9Var.P1;
                if (wi9Var != null) {
                    t2b t2bVar6 = wi9Var.b;
                    pi9 pi9Var2 = wi9Var.c;
                    if (t2bVar6 != null && pi9Var2 != null) {
                        int currentTime = ConnectionsManager.getInstance(xi9Var.a).getCurrentTime();
                        arrayList14.add(cec.u(-1, qf6.M0(2131749708, null)));
                        ArrayList arrayList15 = t2bVar6.l;
                        int size6 = arrayList15.size();
                        boolean z2 = true;
                        int i19 = 0;
                        int i20 = 0;
                        while (i20 < size6) {
                            Object obj9 = arrayList15.get(i20);
                            i20++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj9;
                            char c2 = c;
                            if (xi9Var.X1.contains(Long.valueOf(savedStarGift2.gift.id)) || gy7.o(savedStarGift2.gift)) {
                                c = c2;
                            } else {
                                boolean z3 = savedStarGift2.can_craft_at <= currentTime;
                                cec i21 = b15.i(0, savedStarGift2.gift, false, true, false, false, true);
                                i21.g = z3;
                                arrayList14.add(i21);
                                i19++;
                                c = c2;
                                z2 = false;
                            }
                        }
                        if (t2bVar6.i || !t2bVar6.j) {
                            int i22 = i19 % 3;
                            int i23 = 6 - i22;
                            for (int i24 = 0; i24 < i23; i24++) {
                                cec q17 = cec.q((i24 - i22) + 1, 35);
                                q17.v = 1;
                                arrayList14.add(q17);
                            }
                        } else if (z2) {
                            arrayList14.add(cec.g(qf6.M0(2131749707, null)));
                        }
                        if (pi9Var2.f > 0 || xi9Var.a2) {
                            xi9Var.a2 = true;
                            String M04 = qf6.M0(2131749710, null);
                            cec cecVar6 = new cec(42);
                            cecVar6.d = -2;
                            cecVar6.p = M04;
                            arrayList14.add(cecVar6);
                            HorizontalScrollView horizontalScrollView = xi9Var.Q1;
                            if (horizontalScrollView != null) {
                                arrayList14.add(cec.j(-3, horizontalScrollView));
                            }
                            ArrayList arrayList16 = pi9Var2.e;
                            int size7 = arrayList16.size();
                            int i25 = 0;
                            while (i25 < size7) {
                                Object obj10 = arrayList16.get(i25);
                                i25++;
                                arrayList14.add(b15.i(0, (TL_stars.TL_starGiftUnique) obj10, false, true, false, true, true));
                            }
                            if (pi9Var2.z || !pi9Var2.A) {
                                cec q18 = cec.q(10, 35);
                                q18.v = 1;
                                arrayList14.add(q18);
                                cec q19 = cec.q(11, 35);
                                q19.v = 1;
                                arrayList14.add(q19);
                                cec q20 = cec.q(12, 35);
                                q20.v = 1;
                                arrayList14.add(q20);
                                cec q21 = cec.q(13, 35);
                                q21.v = 1;
                                arrayList14.add(q21);
                                cec q22 = cec.q(14, 35);
                                q22.v = 1;
                                arrayList14.add(q22);
                                cec q23 = cec.q(15, 35);
                                q23.v = 1;
                                arrayList14.add(q23);
                                break;
                            }
                        }
                    }
                }
                break;
            case 11:
                ((ArrayList) obj).add(cec.k(((sh5) obj3).P1));
                break;
            case 12:
                gk9 gk9Var = (gk9) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                arrayList17.add(cec.j(1, gk9Var.R1));
                arrayList17.add(cec.j(3, gk9Var.U1));
                if (gk9Var.Z1 != null) {
                    arrayList17.add(cec.j(2, gk9Var.S1));
                    break;
                }
                break;
            case 13:
                xn9.R3((xn9[]) obj3, (ArrayList) obj, (lfc) obj2);
                break;
            case 14:
                b(obj, obj2);
                break;
            case 15:
                wz9 wz9Var = (wz9) obj3;
                wz9Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                wz9Var.e = paint;
                Bitmap bitmap3 = wz9Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                wz9Var.d = bitmapShader;
                paint.setShader(bitmapShader);
                wz9Var.f = new Matrix();
                y25 y25Var2 = wz9Var.h;
                y25Var2.a((Bitmap) obj2);
                sl0.d(y25Var2, wz9Var.s);
                ViewGroup viewGroup = wz9Var.E;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    break;
                }
                break;
            case 16:
                ((ArrayList) obj).add(cec.k(((sh5) obj3).P1));
                break;
            case 17:
                c(obj, obj2);
                break;
            case 18:
                d(obj, obj2);
                break;
            case 19:
                e(obj, obj2);
                break;
            case 20:
                f(obj, obj2);
                break;
            case 21:
                dda ddaVar = (dda) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    ddaVar.getMessagesController().Z3(updates, false);
                    break;
                }
                break;
            case 22:
                ((gha) obj3).b0((ArrayList) obj);
                break;
            case 23:
                kwa kwaVar = (kwa) obj3;
                ArrayList arrayList18 = (ArrayList) obj;
                LinearLayout linearLayout = kwaVar.P1;
                if (linearLayout != null) {
                    arrayList18.add(cec.k(linearLayout));
                }
                LinearLayout linearLayout2 = kwaVar.Q1;
                if (linearLayout2 != null) {
                    arrayList18.add(cec.k(linearLayout2));
                    break;
                }
                break;
            case 24:
                g(obj, obj2);
                break;
            case 25:
                ((f5b) obj3).F0((ArrayList) obj, (lfc) obj2);
                break;
            case 26:
                h(obj, obj2);
                break;
            case 27:
                i(obj, obj2);
                break;
            case 28:
                j(obj, obj2);
                break;
            default:
                c5b c5bVar = (c5b) obj3;
                ArrayList arrayList19 = (ArrayList) obj;
                boolean z4 = c5bVar.e;
                int i26 = c5bVar.d;
                long j2 = c5bVar.f;
                int i27 = c5bVar.c;
                if (j2 != 0) {
                    ju0 g = ju0.g(i27);
                    ArrayList arrayList20 = g.k(j2).a[i26];
                    int size8 = arrayList20.size();
                    int i28 = 0;
                    while (i28 < size8) {
                        Object obj11 = arrayList20.get(i28);
                        i28++;
                        int i29 = z4b.b;
                        cec L3 = cec.L(z4b.class);
                        L3.H = (TL_stars.StarsTransaction) obj11;
                        L3.r = true;
                        arrayList19.add(L3);
                    }
                    if (!g.k(j2).e[i26]) {
                        arrayList19.add(cec.q(arrayList19.size(), 7));
                        arrayList19.add(cec.q(arrayList19.size(), 7));
                        arrayList19.add(cec.q(arrayList19.size(), 7));
                        break;
                    }
                } else {
                    c3b v = c3b.v(i27, z4);
                    ArrayList[] arrayListArr = v.q;
                    if (z4 && k55.c(i27)) {
                        if (c5bVar.n == null) {
                            c5bVar.n = new i8c();
                        }
                        c5bVar.r = c.D(i27).y();
                        ArrayList arrayList21 = arrayListArr[i26];
                        i8c i8cVar = c5bVar.n;
                        j55 j55Var2 = k55.b[i27];
                        String y = c.D(i27).y();
                        HashSet hashSet = i8cVar.a;
                        HashSet hashSet2 = i8cVar.a;
                        HashMap hashMap = i8cVar.b;
                        hashSet.clear();
                        hashMap.clear();
                        if (y != null && !y.isEmpty()) {
                            hashSet2.add(y);
                        }
                        hashMap.clear();
                        i8cVar.b(4, new ArrayList(hashSet2));
                        String str3 = "earnings:";
                        if (j55Var2 != null && j55Var2.g == null && System.currentTimeMillis() - j55Var2.e <= 600000 && i26 != 1) {
                            TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                            wallettransaction.id = "earnings:" + j55Var2.b;
                            wallettransaction.pending = true;
                            wallettransaction.amount = j55Var2.c;
                            wallettransaction.date = j55Var2.d;
                            wallettransaction.peer = new f8c(y);
                            arrayList19.add(h8c.i(wallettransaction, i8cVar));
                        }
                        HashSet e2 = k55.e(i27);
                        int size9 = arrayList21.size();
                        int i30 = 0;
                        while (i30 < size9) {
                            Object obj12 = arrayList21.get(i30);
                            i30++;
                            TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj12;
                            String str4 = starsTransaction.id;
                            if (str4 == null || ((!e2.contains(str4) && (j55Var2 == null || !starsTransaction.id.equals(j55Var2.g))) || starsTransaction.amount == null)) {
                                arrayList = arrayList21;
                                j55Var = j55Var2;
                                str = str3;
                                int i31 = z4b.b;
                                cec L4 = cec.L(z4b.class);
                                L4.H = starsTransaction;
                                L4.r = false;
                                arrayList19.add(L4);
                            } else {
                                TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                                StringBuilder sb = new StringBuilder(str3);
                                if (j55Var2 != null) {
                                    arrayList = arrayList21;
                                    if (starsTransaction.id.equals(j55Var2.g)) {
                                        str2 = j55Var2.b;
                                        sb.append(str2);
                                        wallettransaction2.id = sb.toString();
                                        wallettransaction2.pending = (starsTransaction.pending || starsTransaction.failed) ? false : true;
                                        wallettransaction2.failed = starsTransaction.failed;
                                        j55Var = j55Var2;
                                        str = str3;
                                        wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                        wallettransaction2.date = starsTransaction.date;
                                        wallettransaction2.peer = new f8c(y);
                                        arrayList19.add(h8c.i(wallettransaction2, i8cVar));
                                    }
                                } else {
                                    arrayList = arrayList21;
                                }
                                str2 = starsTransaction.id;
                                sb.append(str2);
                                wallettransaction2.id = sb.toString();
                                wallettransaction2.pending = (starsTransaction.pending || starsTransaction.failed) ? false : true;
                                wallettransaction2.failed = starsTransaction.failed;
                                j55Var = j55Var2;
                                str = str3;
                                wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                wallettransaction2.date = starsTransaction.date;
                                wallettransaction2.peer = new f8c(y);
                                arrayList19.add(h8c.i(wallettransaction2, i8cVar));
                            }
                            arrayList21 = arrayList;
                            j55Var2 = j55Var;
                            str3 = str;
                        }
                    } else {
                        ArrayList arrayList22 = arrayListArr[i26];
                        int size10 = arrayList22.size();
                        int i32 = 0;
                        while (i32 < size10) {
                            Object obj13 = arrayList22.get(i32);
                            i32++;
                            int i33 = z4b.b;
                            cec L5 = cec.L(z4b.class);
                            L5.H = (TL_stars.StarsTransaction) obj13;
                            L5.r = false;
                            arrayList19.add(L5);
                        }
                    }
                    if (!v.u[i26]) {
                        arrayList19.add(cec.q(arrayList19.size(), 7));
                        arrayList19.add(cec.q(arrayList19.size(), 7));
                        arrayList19.add(cec.q(arrayList19.size(), 7));
                        break;
                    }
                }
                break;
        }
    }
}
