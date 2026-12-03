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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn8 implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qn8(Object obj, byte b) {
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
        km9 km9Var;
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
            Object obj4 = ((bec) obj3).H;
            if (obj4 instanceof jl0) {
                arrayList3.add((jl0) obj4);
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
                jl0 jl0Var = (jl0) obj5;
                int indexOf = arrayList2.indexOf(jl0Var);
                if (indexOf < 0) {
                    return;
                }
                int i7 = indexOf + 1;
                if (xn9.A3(jl0Var) && !((TL_iv.pageBlockDetails) jl0Var.b).open) {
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
                        km9 km9Var2 = xn9Var.R3;
                        if (km9Var2 != null) {
                            km9Var2.d();
                        }
                        for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                            arrayList2.set(i3 + i10, (jl0) arrayList5.get(i10));
                        }
                        jl0 jl0Var2 = xn9Var.a4;
                        ArrayList arrayList6 = xn9.A4;
                        if (jl0Var2 != null) {
                            ArrayList arrayList7 = jl0Var2.k;
                            int indexOf2 = arrayList2.indexOf(jl0Var2);
                            if (indexOf2 >= 0) {
                                ArrayList arrayList8 = indexOf2 > 0 ? ((jl0) arrayList2.get(indexOf2 - 1)).k : arrayList6;
                                int i11 = indexOf2 + 1;
                                if (i11 < arrayList2.size()) {
                                    arrayList6 = ((jl0) arrayList2.get(i11)).k;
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
                                        jl0 jl0Var3 = (jl0) arrayList2.get(i);
                                        if (!jl0Var3.i && !xn9.A3(jl0Var3)) {
                                            jl0 jl0Var4 = i > 0 ? (jl0) arrayList2.get(i - 1) : null;
                                            int max = jl0Var4 != null ? Math.max(0, jl0Var4.c) : 0;
                                            if (xn9.H3(jl0Var3.b)) {
                                                jl0Var3.c = max;
                                                if (max > 0) {
                                                    jl0Var3.d = jl0Var4.d > 0 ? 1 : 0;
                                                    jl0Var3.e = false;
                                                    jl0Var3.f = false;
                                                }
                                            } else {
                                                int i12 = jl0Var3.c;
                                                max++;
                                                if (i12 > max) {
                                                    jl0Var3.c = max;
                                                } else {
                                                    max = i12;
                                                }
                                            }
                                            if (max <= 0) {
                                                jl0Var3.c = 0;
                                                jl0Var3.d = 0;
                                                jl0Var3.e = false;
                                                jl0Var3.f = false;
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
                                    km9Var = xn9Var.R3;
                                    if (km9Var == null) {
                                        km9Var.h();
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
                        km9Var = xn9Var.R3;
                        if (km9Var == null) {
                        }
                    }
                }
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        m7a m7aVar = (m7a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        l7a l7aVar = m7aVar.X1;
        l7a l7aVar2 = m7aVar.W1;
        TLRPC.User user = m7aVar.P1;
        l7a l7aVar3 = m7aVar.V1;
        if (l7aVar3 != null) {
            ArrayList arrayList2 = l7aVar3.d;
            if (l7aVar2 != null) {
                ArrayList arrayList3 = l7aVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(xgc.h(m7aVar.a).e()));
                arrayList.add(bec.F(3, ol.M(64.0f)));
                int i = 29;
                if (l7aVar != null && !TextUtils.isEmpty(l7aVar.c.q)) {
                    ArrayList arrayList4 = l7aVar.d;
                    int size = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList4.get(i2);
                        i2++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(uh3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(uh3.d(tLObject)));
                            bec x = bec.x(tLObject);
                            x.M(uh3.d(tLObject) == uh3.d(m7aVar.R1));
                            arrayList.add(x);
                        }
                    }
                    if (l7aVar.f) {
                        arrayList.add(bec.p(29));
                        arrayList.add(bec.p(29));
                        arrayList.add(bec.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(bec.k(m7aVar.U1));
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
                        if (uh3.d((TLObject) obj4) == uh3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(uh3.d(user)))) {
                                arrayList.add(bec.s(of6.M0(ne2.V(m7aVar.O1) ? 2131752483 : 2131749245, null)));
                                hashSet.add(Long.valueOf(uh3.d(user)));
                                bec x2 = bec.x(user);
                                x2.M(uh3.d(user) == uh3.d(m7aVar.R1));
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
                    if (!hashSet.contains(Long.valueOf(uh3.d(tLObject2)))) {
                        if (z) {
                            arrayList.add(bec.s(of6.M0(ne2.V(m7aVar.O1) ? 2131752483 : 2131749245, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(uh3.d(tLObject2)));
                        bec x3 = bec.x(tLObject2);
                        x3.M(uh3.d(tLObject2) == uh3.d(m7aVar.R1));
                        arrayList.add(x3);
                    }
                    i = i5;
                }
                int i6 = i;
                if (l7aVar3.f) {
                    arrayList.add(bec.p(i6));
                    arrayList.add(bec.p(i6));
                    arrayList.add(bec.p(i6));
                }
                if (user == null || hashSet.contains(Long.valueOf(uh3.d(user)))) {
                    z2 = true;
                } else {
                    arrayList.add(bec.s(of6.M0(ne2.V(m7aVar.O1) ? 2131752246 : 2131749174, null)));
                    hashSet.add(Long.valueOf(uh3.d(user)));
                    bec x4 = bec.x(user);
                    x4.M(uh3.d(user) == uh3.d(m7aVar.R1));
                    arrayList.add(x4);
                    z2 = false;
                }
                int size4 = arrayList3.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj6 = arrayList3.get(i7);
                    i7++;
                    TLObject tLObject3 = (TLObject) obj6;
                    if (!hashSet.contains(Long.valueOf(uh3.d(tLObject3)))) {
                        if (z2) {
                            arrayList.add(bec.s(of6.M0(ne2.V(m7aVar.O1) ? 2131752246 : 2131749174, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(uh3.d(tLObject3)));
                        bec x5 = bec.x(tLObject3);
                        x5.M(uh3.d(tLObject3) == uh3.d(m7aVar.R1));
                        arrayList.add(x5);
                    }
                }
                if (arrayList3.isEmpty() || !l7aVar2.f) {
                    return;
                }
                arrayList.add(bec.p(i6));
                arrayList.add(bec.p(i6));
                arrayList.add(bec.p(i6));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        l7a l7aVar = (l7a) this.b;
        ArrayList arrayList = l7aVar.e;
        TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = l7aVar.a;
        ArrayList arrayList2 = l7aVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (l7aVar.r) {
                arrayList2.clear();
                l7aVar.r = false;
            }
            l7aVar.h = true;
            l7aVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        yg7.s1(i).i4(channels_channelparticipants.users, false);
        yg7.s1(i).b4(channels_channelparticipants.chats, false);
        if (l7aVar.r) {
            arrayList2.clear();
            l7aVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = channels_channelparticipants.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject b2 = yg7.s1(i).b2(uh3.n(channelParticipant.peer));
            if (b2 != null) {
                arrayList2.add(b2);
            }
        }
        if (channels_channelparticipants.participants.size() < 30) {
            l7aVar.h = true;
        }
        l7aVar.f = false;
        int size3 = arrayList.size();
        while (i2 < size3) {
            Object obj4 = arrayList.get(i2);
            i2++;
            ((Runnable) obj4).run();
        }
    }

    private final void e(Object obj, Object obj2) {
        r7a r7aVar = (r7a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        s2b s2bVar = r7aVar.P1;
        if (s2bVar == null) {
            return;
        }
        ArrayList arrayList2 = s2bVar.l;
        arrayList.add(bec.E(ol.M(16.0f)));
        if (s2bVar.i && arrayList2.isEmpty()) {
            bec q = bec.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            bec q2 = bec.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            bec q3 = bec.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            bec q4 = bec.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            bec q5 = bec.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            bec q6 = bec.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            bec q7 = bec.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            bec q8 = bec.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            bec q9 = bec.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(r7aVar.O1))) {
                    int i4 = z05.b;
                    bec L = bec.L(z05.class);
                    L.v = 1;
                    L.A = 0;
                    L.H = savedStarGift;
                    L.r = true;
                    L.f = true;
                    L.s = false;
                    HashSet hashSet = r7aVar.Q1;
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
            if (s2bVar.i || !s2bVar.j) {
                while (true) {
                    if (i >= (i2 <= 0 ? 3 : i2)) {
                        break;
                    }
                    i++;
                    bec q10 = bec.q(i, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(bec.E(ol.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        TL_stories.StoryItem storyItem;
        u7a u7aVar = (u7a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        int i = u7aVar.S1;
        pbb pbbVar = u7aVar.Q1;
        if (pbbVar == null) {
            return;
        }
        arrayList.add(bec.E(ol.M(16.0f)));
        ArrayList arrayList2 = pbbVar.i;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = i;
        int i4 = 0;
        while (i4 < size) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            s87 s87Var = (s87) obj3;
            int i5 = ldb.c;
            bec L = bec.L(ldb.class);
            L.v = 1;
            L.A = 0;
            L.H = s87Var;
            L.C = (s87Var == null || (storyItem = s87Var.l) == null) ? -1L : storyItem.id;
            L.f = true;
            L.w = i;
            L.M(u7aVar.R1.containsKey(Integer.valueOf(s87Var.e1())));
            L.v = 1;
            arrayList.add(L);
            i3--;
            if (i3 == 0) {
                i3 = i;
            }
        }
        if (pbbVar.k() || !pbbVar.r) {
            while (true) {
                if (i2 >= (i3 <= 0 ? i : i3)) {
                    break;
                }
                i2++;
                bec q = bec.q(i2, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(bec.E(ol.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        xwa xwaVar = (xwa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = xwaVar.U1;
        boolean z = xwaVar.l2;
        df0 df0Var = xwaVar.X1;
        ArrayList arrayList3 = xwaVar.S1;
        ArrayList arrayList4 = xwaVar.R1;
        df0 df0Var2 = xwaVar.W1;
        df0 df0Var3 = xwaVar.V1;
        ArrayList arrayList5 = xwaVar.T1;
        if (arrayList5 == null || arrayList4 == null || arrayList3 == null) {
            return;
        }
        arrayList.add(bec.E(ol.M(315.0f)));
        int i = 0;
        df0Var3.a = 0;
        df0Var3.b();
        df0Var2.a = 0;
        df0Var2.b();
        df0Var.a = 0;
        df0Var.b();
        int i2 = xwaVar.a2.s;
        if (i2 == 0) {
            arrayList.add(bec.g(ol.T2(of6.H(',', z ? "GiftPreviewCountModelsCrafting" : "GiftPreviewCountModels", arrayList5.size()))));
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList5.get(i3);
                i3++;
                arrayList.add(uwa.i(i2, new twa((TL_stars.starGiftAttributeBackdrop) df0Var3.b(), (TL_stars.starGiftAttributePattern) df0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(bec.g(ol.T2(of6.H(',', z ? "GiftPreviewCountModelsCrafting2" : "GiftPreviewCountModels", arrayList5.size()))));
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                arrayList.add(uwa.i(i2, new twa((TL_stars.starGiftAttributeBackdrop) df0Var3.b(), (TL_stars.starGiftAttributePattern) df0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
            }
            return;
        }
        if (i2 == 1) {
            arrayList.add(bec.g(ol.T2(of6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj5 = arrayList4.get(i);
                i++;
                arrayList.add(uwa.i(i2, new twa((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) df0Var2.b(), (TL_stars.starGiftAttributeModel) df0Var.b())));
            }
            return;
        }
        if (i2 == 2) {
            arrayList.add(bec.g(ol.T2(of6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj6 = arrayList3.get(i);
                i++;
                arrayList.add(uwa.i(i2, new twa((TL_stars.starGiftAttributeBackdrop) df0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) df0Var.b())));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        q4b q4bVar = (q4b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(bec.k(q4bVar.O1));
        arrayList.add(bec.v(of6.M0(2131743853, null)));
        ArrayList r = b3b.v(q4bVar.a, false).r();
        if (r == null || r.isEmpty()) {
            arrayList.add(bec.p(31));
            arrayList.add(bec.p(31));
            arrayList.add(bec.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < r.size(); i3++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i3);
                if (q4bVar.T1 || !tL_starsGiftOption.extended) {
                    int i4 = i2 + 1;
                    int i5 = r4b.b;
                    bec L = bec.L(r4b.class);
                    L.d = i3;
                    L.A = i2;
                    long j = tL_starsGiftOption.stars;
                    L.C = j;
                    L.m = of6.H(' ', "StarsCount", (int) j);
                    L.n = tL_starsGiftOption.loadingStorePrice ? null : aj0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    L.H = tL_starsGiftOption;
                    arrayList.add(L);
                    i2 = i4;
                } else {
                    i++;
                }
            }
            boolean z = q4bVar.T1;
            if (!z && i > 0) {
                String M0 = of6.M0(z ? 2131747559 : 2131747550, null);
                boolean z2 = !q4bVar.T1;
                int i6 = n4b.b;
                bec L2 = bec.L(n4b.class);
                L2.d = -1;
                L2.m = M0;
                L2.f = z2;
                L2.r = true;
                arrayList.add(L2);
            }
        }
        arrayList.add(bec.k(q4bVar.P1));
    }

    private final void i(Object obj, Object obj2) {
        u4b u4bVar = (u4b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        long j = u4bVar.O1;
        as0 as0Var = u4bVar.P1;
        arrayList.add(bec.m(as0Var));
        boolean z = u4bVar.U1;
        if (z) {
            cq1.o(2131743853, null, arrayList);
        }
        ArrayList w = b3b.v(u4bVar.a, false).w();
        if (z) {
            if (w == null || w.isEmpty()) {
                arrayList.add(bec.p(31));
                arrayList.add(bec.p(31));
                arrayList.add(bec.p(31));
            } else {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !u4bVar.W1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(r4b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(bec.k(as0Var));
                    arrayList.add(bec.v(of6.M0(2131743853, null)));
                    int i5 = 0;
                    for (int i6 = 0; i6 < w.size(); i6++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i6);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(r4b.i(i6, i3, tL_starsTopupOption2));
                            i5++;
                            i3++;
                        }
                    }
                    if (i5 == 0) {
                        int i7 = 0;
                        while (i7 < w.size()) {
                            arrayList.add(r4b.i(i7, i3, (TL_stars.TL_starsTopupOption) w.get(i7)));
                            i7++;
                            i3++;
                        }
                        boolean z3 = u4bVar.W1;
                        if (!z3 && i2 > 0) {
                            String M0 = of6.M0(z3 ? 2131747559 : 2131747550, null);
                            boolean z4 = !u4bVar.W1;
                            int i8 = n4b.b;
                            bec L = bec.L(n4b.class);
                            L.d = -1;
                            L.m = M0;
                            L.f = z4;
                            L.r = true;
                            arrayList.add(L);
                        }
                    } else {
                        u4bVar.W1 = true;
                    }
                } else if (i > 0) {
                    boolean z5 = u4bVar.W1;
                    if (!z5 && i2 > 0) {
                        String M02 = of6.M0(z5 ? 2131747559 : 2131747550, null);
                        boolean z6 = !u4bVar.W1;
                        int i9 = n4b.b;
                        bec L2 = bec.L(n4b.class);
                        L2.d = -1;
                        L2.m = M02;
                        L2.f = z6;
                        L2.r = true;
                        arrayList.add(L2);
                    }
                } else {
                    int i10 = 0;
                    while (i10 < w.size()) {
                        arrayList.add(r4b.i(i10, i3, (TL_stars.TL_starsTopupOption) w.get(i10)));
                        i10++;
                        i3++;
                    }
                }
            }
        }
        arrayList.add(bec.k(u4bVar.Q1));
    }

    private final void j(Object obj, Object obj2) {
        v4b v4bVar = (v4b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        cq1.o(2131743853, null, arrayList);
        ArrayList w = b3b.v(v4bVar.a, false).w();
        if (w == null || w.isEmpty()) {
            arrayList.add(bec.p(31));
            arrayList.add(bec.p(31));
            arrayList.add(bec.p(31));
            arrayList.add(bec.p(31));
            arrayList.add(bec.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < w.size(); i3++) {
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i3);
                if (!tL_starsTopupOption.extended || v4bVar.Q1) {
                    arrayList.add(r4b.i(i3, i2, tL_starsTopupOption));
                    i2++;
                } else {
                    i++;
                }
            }
            boolean z = v4bVar.Q1;
            if (!z && i > 0) {
                String M0 = of6.M0(z ? 2131747559 : 2131747550, null);
                boolean z2 = !v4bVar.Q1;
                int i4 = n4b.b;
                bec L = bec.L(n4b.class);
                L.d = -1;
                L.m = M0;
                L.f = z2;
                L.r = true;
                arrayList.add(L);
            }
        }
        arrayList.add(bec.k(v4bVar.O1));
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        int i;
        ArrayList arrayList;
        h55 h55Var;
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
                no8 no8Var = (no8) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                String M0 = of6.M0(2131754261, null);
                bec becVar = new bec(2);
                becVar.m = M0;
                becVar.k = R.raw.bubble;
                arrayList2.add(becVar);
                bec i2 = bec.i(1, of6.M0(2131754262, null));
                i2.M(no8Var.n);
                arrayList2.add(i2);
                arrayList2.add(bec.C(2, null));
                if (no8Var.n) {
                    cq1.o(2131746591, null, arrayList2);
                    int[] a = tsa.a(new int[]{0, 10, 50, 100, ds7.d3, ds7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) no8Var.getMessagesController().l4.R1.f());
                    yf8 yf8Var = new yf8((byte) 3);
                    ssa ssaVar = new ssa();
                    ssaVar.c = a;
                    ssaVar.d = (byte) 20;
                    ssaVar.e = yf8Var;
                    no8Var.b.d((int) Utilities.k(no8Var.r, 10000L, 0L), ssaVar, new km7(no8Var, (byte) 17));
                    arrayList2.add(bec.j(3, no8Var.b));
                    arrayList2.add(bec.C(4, no8Var.r > 0 ? no8Var.a0() : null));
                    TLRPC.Chat M02 = no8Var.getMessagesController().M0(Long.valueOf(no8Var.a));
                    if (M02 != null && !TextUtils.isEmpty(ne2.K(M02, false))) {
                        no8Var.c.setLink(no8Var.getMessagesController().N2 + "/" + ne2.K(M02, false) + "?direct");
                        arrayList2.add(bec.v(of6.M0(2131752351, null)));
                        arrayList2.add(bec.j(5, no8Var.c));
                        break;
                    }
                }
                break;
            case 2:
                ro8 ro8Var = (ro8) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                ArrayList arrayList4 = ro8Var.e;
                ArrayList arrayList5 = ro8Var.n;
                if (ro8Var.d == null) {
                    arrayList3.add(bec.q(-1, 7));
                    arrayList3.add(bec.q(-2, 7));
                    arrayList3.add(bec.q(-3, 7));
                    ro8Var.R = false;
                    break;
                } else {
                    boolean isEmpty = TextUtils.isEmpty(ro8Var.x);
                    if (isEmpty) {
                        if (!arrayList4.isEmpty()) {
                            arrayList3.add(bec.s(of6.M0(2131745437, null)));
                        }
                        int size = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj4 = arrayList4.get(i3);
                            i3++;
                            bec becVar2 = new bec(33);
                            becVar2.H = (s87) obj4;
                            arrayList3.add(becVar2);
                        }
                    } else {
                        if (!arrayList5.isEmpty()) {
                            arrayList3.add(bec.s(of6.M0(2131745438, null)));
                        }
                        int size2 = arrayList5.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj5 = arrayList5.get(i4);
                            i4++;
                            bec becVar3 = new bec(33);
                            becVar3.H = (s87) obj5;
                            arrayList3.add(becVar3);
                        }
                    }
                    if (ro8Var.w || ((ro8Var.N && !ro8Var.O) || (!isEmpty && !arrayList5.isEmpty() && !ro8Var.s))) {
                        arrayList3.add(bec.q(ro8Var.M * 3, 7));
                        arrayList3.add(bec.q((ro8Var.M * 3) + 1, 7));
                        arrayList3.add(bec.q((ro8Var.M * 3) + 2, 7));
                    }
                    ro8Var.R = arrayList3.isEmpty();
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
                RectF rectF = ProfileActivity.Z6;
                w25 w25Var = profileActivity.Q6;
                w25Var.a((Bitmap) obj2);
                rl0.d(w25Var, profileActivity.fragmentView);
                profileActivity.R6.d();
                break;
            case 5:
                jz8 jz8Var = (jz8) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                rtb rtbVar = jz8Var.c;
                qla qlaVar = jz8Var.a;
                s2b s2bVar = jz8Var.e;
                if (s2bVar != null) {
                    if ((!s2bVar.e || s2bVar.g != 783) && s2bVar.l.size() <= 0) {
                        s2b s2bVar2 = jz8Var.e;
                        if (s2bVar2.j && !s2bVar2.i) {
                        }
                    }
                    s2b s2bVar3 = jz8Var.e;
                    int max = Math.max(1, (s2bVar3 == null || (i = s2bVar3.n) == 0) ? 3 : Math.min(3, i));
                    s2b s2bVar4 = jz8Var.e;
                    if (s2bVar4 != null) {
                        ArrayList arrayList7 = s2bVar4.l;
                        int size3 = arrayList7.size();
                        int i5 = 0;
                        while (true) {
                            int i6 = 3;
                            while (i5 < size3) {
                                Object obj6 = arrayList7.get(i5);
                                i5++;
                                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj6;
                                boolean z = jz8Var.d;
                                int i7 = z05.b;
                                bec L = bec.L(z05.class);
                                L.v = 1;
                                L.A = 0;
                                L.H = savedStarGift;
                                L.r = true;
                                L.f = false;
                                L.s = z;
                                L.h = jz8Var.h && (jz8Var.e != qlaVar.d || savedStarGift.pinned_to_top);
                                arrayList6.add(L);
                                i6--;
                                if (i6 == 0) {
                                    break;
                                }
                            }
                            s2b s2bVar5 = jz8Var.e;
                            if (s2bVar5.i || !s2bVar5.j) {
                                int i8 = 0;
                                while (true) {
                                    if (i8 < (i6 <= 0 ? 3 : i6)) {
                                        i8++;
                                        bec q = bec.q(i8, 34);
                                        q.v = 1;
                                        arrayList6.add(q);
                                    }
                                }
                            }
                        }
                    }
                    if (qlaVar.d == jz8Var.e) {
                        arrayList6.add(bec.E(ol.M(20.0f)));
                        if (qlaVar.c == xgc.h(jz8Var.b).e()) {
                            int i9 = wtb.z6;
                            int v0 = wtb.v0(i9, rtbVar);
                            String M03 = of6.M0(2131746385, null);
                            int M = ol.M(24.0f);
                            int i10 = kz8.b;
                            bec L2 = bec.L(kz8.class);
                            L2.m = M03;
                            L2.A = 17;
                            L2.C = v0;
                            L2.B = 14.0f;
                            L2.i = M;
                            L2.k = 0;
                            L2.r = false;
                            L2.H = rtbVar;
                            L2.I = Integer.valueOf(i9);
                            arrayList6.add(L2);
                        }
                        arrayList6.add(bec.E(ol.M(82.0f)));
                    } else if (!arrayList6.isEmpty()) {
                        arrayList6.add(bec.E(ol.M(82.0f)));
                    }
                    if (!arrayList6.isEmpty()) {
                        arrayList6.add(0, bec.E(ol.M(jz8Var.I ? 42.0f : 12.0f)));
                    }
                    if (jz8Var.f.getSpanCount() != max) {
                        ol.d3(new uy8(jz8Var, max, (byte) 1));
                    }
                    qlaVar.p();
                    qlaVar.post(new oy8(qlaVar, (byte) 3));
                    break;
                }
                break;
            case 6:
                b19 b19Var = (b19) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                if (!b19Var.T && !b19Var.S) {
                    b19Var.H = bitmap;
                    b19Var.n.invalidate();
                    b19Var.d();
                    b19Var.F.a(bitmap2);
                    b19Var.h.post(new x09(b19Var, (byte) 1));
                    break;
                } else {
                    bitmap.recycle();
                    bitmap2.recycle();
                    break;
                }
                break;
            case 7:
                y39 y39Var = (y39) obj3;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                ArrayList arrayList8 = y39Var.e;
                y39Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    y39Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        y39Var.b.serializeToStream(serializedData);
                        yg7.s1(y39Var.a).Y3.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        ue4.g(e, true);
                    }
                }
                y39Var.d = shareThemeBackdrops != null;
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
                wg9 wg9Var = (wg9) obj3;
                ArrayList arrayList10 = (ArrayList) obj;
                pfc pfcVar = wg9Var.f;
                xg9 xg9Var = wg9Var.w;
                ArrayList arrayList11 = xg9Var.n1;
                gp0 gp0Var = wg9Var.h;
                if (gp0Var.getMeasuredHeight() <= 0) {
                    gp0Var.measure(View.MeasureSpec.makeMeasureSpec(ol.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(120.0f), TLObject.FLAG_31));
                }
                bec E = bec.E(gp0Var.getMeasuredHeight());
                E.d = -1;
                E.t = true;
                arrayList10.add(E);
                int measuredHeight = (int) ((gp0Var.getMeasuredHeight() / ol.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = wg9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || wg9Var.c != null || wg9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || wg9Var.c != null) {
                        Context context = wg9Var.getContext();
                        int i12 = wtb.L6;
                        int i13 = xg9.r1;
                        fj5 fj5Var = new fj5(context, i12, 21, 0, 0, false, false, xg9Var.H0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = wg9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            fj5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = wg9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                fj5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        uub.h(wtb.h5, xg9Var.H0, fj5Var);
                        bec k = bec.k(fj5Var);
                        k.d = -2;
                        arrayList10.add(k);
                        measuredHeight += 40;
                    }
                    if (wg9Var.b != null) {
                        for (int i14 = 0; i14 < wg9Var.b.options.size(); i14++) {
                            bec becVar4 = new bec(30);
                            becVar4.m = wg9Var.b.options.get(i14).text;
                            becVar4.k = R.drawable.msg_arrowright;
                            becVar4.d = i14;
                            arrayList10.add(becVar4);
                            measuredHeight += 50;
                        }
                    } else if (wg9Var.c != null) {
                        for (int i15 = 0; i15 < wg9Var.c.options.size(); i15++) {
                            bec becVar5 = new bec(30);
                            becVar5.m = wg9Var.c.options.get(i15).text;
                            becVar5.k = R.drawable.msg_arrowright;
                            becVar5.d = i15;
                            arrayList10.add(becVar5);
                            measuredHeight += 50;
                        }
                    } else if (wg9Var.d != null) {
                        if (wg9Var.n == null) {
                            Context context2 = wg9Var.getContext();
                            int i16 = xg9.r1;
                            vg9 vg9Var = new vg9(wg9Var, context2, xg9Var.H0);
                            wg9Var.n = vg9Var;
                            vg9Var.setShowLimitWhenNear(100);
                        }
                        wg9Var.n.d.setHint(of6.M0(wg9Var.d.optional ? 2131745950 : 2131745956, null));
                        bec k2 = bec.k(wg9Var.n);
                        k2.d = -3;
                        arrayList10.add(k2);
                        long j = xg9Var.p1;
                        if (arrayList11 != null && !arrayList11.isEmpty()) {
                            arrayList10.add(bec.D(of6.M0(arrayList11.size() > 1 ? 2131745952 : 2131745955, null)));
                        } else if (uh3.D(j)) {
                            arrayList10.add(bec.D(of6.M0(2131745951, null)));
                        } else if (ne2.V(yg7.s1(xg9Var.a).M0(Long.valueOf(-j)))) {
                            arrayList10.add(bec.D(of6.M0(2131745954, null)));
                        } else {
                            arrayList10.add(bec.D(of6.M0(2131745953, null)));
                        }
                        if (wg9Var.r == null) {
                            a61 a61Var = new a61(xg9Var.H0, wg9Var.getContext(), true);
                            wg9Var.s = a61Var;
                            a61Var.i(of6.M0(2131745949, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(wg9Var.getContext());
                            wg9Var.r = frameLayout;
                            uub.h(wtb.h5, xg9Var.H0, frameLayout);
                            wg9Var.r.addView(wg9Var.s, sye.d(-1, 48.0f, ds7.D1, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(wg9Var.getContext());
                            uub.h(wtb.d7, xg9Var.H0, view);
                            wg9Var.r.addView(view, sye.a(-1.0f, 1.0f / ol.p, 48));
                        }
                        wg9Var.s.setEnabled(wg9Var.d.optional || !TextUtils.isEmpty(wg9Var.n.getText()));
                        wg9Var.s.setOnClickListener(new ws8(wg9Var, (byte) 6));
                        bec k3 = bec.k(wg9Var.r);
                        k3.d = -4;
                        arrayList10.add(k3);
                        measuredHeight += ds7.w1;
                    }
                    ((bec) z00.g(1, arrayList10)).j = true;
                    if (xg9Var.k1 && wg9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(wg9Var.getContext());
                        Drawable mutate = wg9Var.getContext().getResources().getDrawable(R.drawable.greydivider).mutate();
                        uub.x(frameLayout2, mutate, wtb.b7, xg9Var.H0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        uub.x(frameLayout2, colorDrawable, wtb.a7, xg9Var.H0, PorterDuff.Mode.SRC_IN);
                        po2 po2Var = new po2(colorDrawable, mutate, 0, 0);
                        po2Var.x = true;
                        frameLayout2.setBackground(po2Var);
                        ma6 ma6Var = new ma6(wg9Var.getContext(), null);
                        ma6Var.setTextSize(1, 14.0f);
                        ma6Var.setText(ol.I2(of6.M0(2131745947, null), xg9Var.H0, null));
                        uub.X(ma6Var, wtb.A6, xg9Var.H0);
                        ma6Var.setGravity(17);
                        frameLayout2.addView(ma6Var, sye.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        bec k4 = bec.k(frameLayout2);
                        k4.d = -3;
                        arrayList10.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (pfcVar != null) {
                    int i17 = xg9.r1;
                    if (xg9Var.b.getMeasuredHeight() - ol.m < ol.M(measuredHeight)) {
                        pfcVar.f3.j1(false);
                        break;
                    } else {
                        Collections.reverse(arrayList10);
                        pfcVar.f3.j1(true);
                        break;
                    }
                }
                break;
            case 9:
                xi9 xi9Var = (xi9) obj3;
                ArrayList arrayList12 = (ArrayList) obj;
                oi9 oi9Var = xi9Var.e;
                ArrayList arrayList13 = oi9Var.e;
                int size5 = arrayList13.size();
                int i18 = 0;
                while (i18 < size5) {
                    Object obj8 = arrayList13.get(i18);
                    i18++;
                    arrayList12.add(z05.i(0, (TL_stars.TL_starGiftUnique) obj8, false, false, false, true, false));
                }
                if (oi9Var.z || !oi9Var.A) {
                    bec q2 = bec.q(-1, 34);
                    q2.v = 1;
                    arrayList12.add(q2);
                    bec q3 = bec.q(-2, 34);
                    q3.v = 1;
                    arrayList12.add(q3);
                    bec q4 = bec.q(-3, 34);
                    q4.v = 1;
                    arrayList12.add(q4);
                    if (oi9Var.e.isEmpty()) {
                        bec q5 = bec.q(-4, 34);
                        q5.v = 1;
                        arrayList12.add(q5);
                        bec q6 = bec.q(-5, 34);
                        q6.v = 1;
                        arrayList12.add(q6);
                        bec q7 = bec.q(-6, 34);
                        q7.v = 1;
                        arrayList12.add(q7);
                        bec q8 = bec.q(-7, 34);
                        q8.v = 1;
                        arrayList12.add(q8);
                        bec q9 = bec.q(-8, 34);
                        q9.v = 1;
                        arrayList12.add(q9);
                        bec q10 = bec.q(-9, 34);
                        q10.v = 1;
                        arrayList12.add(q10);
                        bec q11 = bec.q(-10, 34);
                        q11.v = 1;
                        arrayList12.add(q11);
                        bec q12 = bec.q(-11, 34);
                        q12.v = 1;
                        arrayList12.add(q12);
                        bec q13 = bec.q(-12, 34);
                        q13.v = 1;
                        arrayList12.add(q13);
                        bec q14 = bec.q(-13, 34);
                        q14.v = 1;
                        arrayList12.add(q14);
                        bec q15 = bec.q(-14, 34);
                        q15.v = 1;
                        arrayList12.add(q15);
                        bec q16 = bec.q(-15, 34);
                        q16.v = 1;
                        arrayList12.add(q16);
                    }
                }
                xi9Var.t0(arrayList12.isEmpty() && !oi9Var.z);
                break;
            case 10:
                wi9 wi9Var = (wi9) obj3;
                ArrayList arrayList14 = (ArrayList) obj;
                vi9 vi9Var = wi9Var.P1;
                if (vi9Var != null) {
                    s2b s2bVar6 = vi9Var.b;
                    oi9 oi9Var2 = vi9Var.c;
                    if (s2bVar6 != null && oi9Var2 != null) {
                        int currentTime = ConnectionsManager.getInstance(wi9Var.a).getCurrentTime();
                        arrayList14.add(bec.u(-1, of6.M0(2131749708, null)));
                        ArrayList arrayList15 = s2bVar6.l;
                        int size6 = arrayList15.size();
                        boolean z2 = true;
                        int i19 = 0;
                        int i20 = 0;
                        while (i20 < size6) {
                            Object obj9 = arrayList15.get(i20);
                            i20++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj9;
                            char c2 = c;
                            if (wi9Var.X1.contains(Long.valueOf(savedStarGift2.gift.id)) || fy7.n(savedStarGift2.gift)) {
                                c = c2;
                            } else {
                                boolean z3 = savedStarGift2.can_craft_at <= currentTime;
                                bec i21 = z05.i(0, savedStarGift2.gift, false, true, false, false, true);
                                i21.g = z3;
                                arrayList14.add(i21);
                                i19++;
                                c = c2;
                                z2 = false;
                            }
                        }
                        if (s2bVar6.i || !s2bVar6.j) {
                            int i22 = i19 % 3;
                            int i23 = 6 - i22;
                            for (int i24 = 0; i24 < i23; i24++) {
                                bec q17 = bec.q((i24 - i22) + 1, 35);
                                q17.v = 1;
                                arrayList14.add(q17);
                            }
                        } else if (z2) {
                            arrayList14.add(bec.g(of6.M0(2131749707, null)));
                        }
                        if (oi9Var2.f > 0 || wi9Var.a2) {
                            wi9Var.a2 = true;
                            String M04 = of6.M0(2131749710, null);
                            bec becVar6 = new bec(42);
                            becVar6.d = -2;
                            becVar6.p = M04;
                            arrayList14.add(becVar6);
                            HorizontalScrollView horizontalScrollView = wi9Var.Q1;
                            if (horizontalScrollView != null) {
                                arrayList14.add(bec.j(-3, horizontalScrollView));
                            }
                            ArrayList arrayList16 = oi9Var2.e;
                            int size7 = arrayList16.size();
                            int i25 = 0;
                            while (i25 < size7) {
                                Object obj10 = arrayList16.get(i25);
                                i25++;
                                arrayList14.add(z05.i(0, (TL_stars.TL_starGiftUnique) obj10, false, true, false, true, true));
                            }
                            if (oi9Var2.z || !oi9Var2.A) {
                                bec q18 = bec.q(10, 35);
                                q18.v = 1;
                                arrayList14.add(q18);
                                bec q19 = bec.q(11, 35);
                                q19.v = 1;
                                arrayList14.add(q19);
                                bec q20 = bec.q(12, 35);
                                q20.v = 1;
                                arrayList14.add(q20);
                                bec q21 = bec.q(13, 35);
                                q21.v = 1;
                                arrayList14.add(q21);
                                bec q22 = bec.q(14, 35);
                                q22.v = 1;
                                arrayList14.add(q22);
                                bec q23 = bec.q(15, 35);
                                q23.v = 1;
                                arrayList14.add(q23);
                                break;
                            }
                        }
                    }
                }
                break;
            case 11:
                ((ArrayList) obj).add(bec.k(((qh5) obj3).P1));
                break;
            case 12:
                fk9 fk9Var = (fk9) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                arrayList17.add(bec.j(1, fk9Var.R1));
                arrayList17.add(bec.j(3, fk9Var.U1));
                if (fk9Var.Z1 != null) {
                    arrayList17.add(bec.j(2, fk9Var.S1));
                    break;
                }
                break;
            case 13:
                xn9.R3((xn9[]) obj3, (ArrayList) obj, (kfc) obj2);
                break;
            case 14:
                b(obj, obj2);
                break;
            case 15:
                vz9 vz9Var = (vz9) obj3;
                vz9Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                vz9Var.e = paint;
                Bitmap bitmap3 = vz9Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                vz9Var.d = bitmapShader;
                paint.setShader(bitmapShader);
                vz9Var.f = new Matrix();
                w25 w25Var2 = vz9Var.h;
                w25Var2.a((Bitmap) obj2);
                rl0.d(w25Var2, vz9Var.s);
                ViewGroup viewGroup = vz9Var.E;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    break;
                }
                break;
            case 16:
                ((ArrayList) obj).add(bec.k(((qh5) obj3).P1));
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
                cda cdaVar = (cda) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    cdaVar.getMessagesController().X3(updates, false);
                    break;
                }
                break;
            case 22:
                ((fha) obj3).b0((ArrayList) obj);
                break;
            case 23:
                jwa jwaVar = (jwa) obj3;
                ArrayList arrayList18 = (ArrayList) obj;
                LinearLayout linearLayout = jwaVar.P1;
                if (linearLayout != null) {
                    arrayList18.add(bec.k(linearLayout));
                }
                LinearLayout linearLayout2 = jwaVar.Q1;
                if (linearLayout2 != null) {
                    arrayList18.add(bec.k(linearLayout2));
                    break;
                }
                break;
            case 24:
                g(obj, obj2);
                break;
            case 25:
                ((e5b) obj3).F0((ArrayList) obj, (kfc) obj2);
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
                b5b b5bVar = (b5b) obj3;
                ArrayList arrayList19 = (ArrayList) obj;
                boolean z4 = b5bVar.e;
                int i26 = b5bVar.d;
                long j2 = b5bVar.f;
                int i27 = b5bVar.c;
                if (j2 != 0) {
                    iu0 g = iu0.g(i27);
                    ArrayList arrayList20 = g.k(j2).a[i26];
                    int size8 = arrayList20.size();
                    int i28 = 0;
                    while (i28 < size8) {
                        Object obj11 = arrayList20.get(i28);
                        i28++;
                        int i29 = y4b.b;
                        bec L3 = bec.L(y4b.class);
                        L3.H = (TL_stars.StarsTransaction) obj11;
                        L3.r = true;
                        arrayList19.add(L3);
                    }
                    if (!g.k(j2).e[i26]) {
                        arrayList19.add(bec.q(arrayList19.size(), 7));
                        arrayList19.add(bec.q(arrayList19.size(), 7));
                        arrayList19.add(bec.q(arrayList19.size(), 7));
                        break;
                    }
                } else {
                    b3b v = b3b.v(i27, z4);
                    ArrayList[] arrayListArr = v.q;
                    if (z4 && i55.c(i27)) {
                        if (b5bVar.n == null) {
                            b5bVar.n = new h8c();
                        }
                        b5bVar.r = c.D(i27).y();
                        ArrayList arrayList21 = arrayListArr[i26];
                        h8c h8cVar = b5bVar.n;
                        h55 h55Var2 = i55.b[i27];
                        String y = c.D(i27).y();
                        HashSet hashSet = h8cVar.a;
                        HashSet hashSet2 = h8cVar.a;
                        HashMap hashMap = h8cVar.b;
                        hashSet.clear();
                        hashMap.clear();
                        if (y != null && !y.isEmpty()) {
                            hashSet2.add(y);
                        }
                        hashMap.clear();
                        h8cVar.b(4, new ArrayList(hashSet2));
                        String str3 = "earnings:";
                        if (h55Var2 != null && h55Var2.g == null && System.currentTimeMillis() - h55Var2.e <= 600000 && i26 != 1) {
                            TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                            wallettransaction.id = "earnings:" + h55Var2.b;
                            wallettransaction.pending = true;
                            wallettransaction.amount = h55Var2.c;
                            wallettransaction.date = h55Var2.d;
                            wallettransaction.peer = new e8c(y);
                            arrayList19.add(g8c.i(wallettransaction, h8cVar));
                        }
                        HashSet e2 = i55.e(i27);
                        int size9 = arrayList21.size();
                        int i30 = 0;
                        while (i30 < size9) {
                            Object obj12 = arrayList21.get(i30);
                            i30++;
                            TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj12;
                            String str4 = starsTransaction.id;
                            if (str4 == null || ((!e2.contains(str4) && (h55Var2 == null || !starsTransaction.id.equals(h55Var2.g))) || starsTransaction.amount == null)) {
                                arrayList = arrayList21;
                                h55Var = h55Var2;
                                str = str3;
                                int i31 = y4b.b;
                                bec L4 = bec.L(y4b.class);
                                L4.H = starsTransaction;
                                L4.r = false;
                                arrayList19.add(L4);
                            } else {
                                TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                                StringBuilder sb = new StringBuilder(str3);
                                if (h55Var2 != null) {
                                    arrayList = arrayList21;
                                    if (starsTransaction.id.equals(h55Var2.g)) {
                                        str2 = h55Var2.b;
                                        sb.append(str2);
                                        wallettransaction2.id = sb.toString();
                                        wallettransaction2.pending = (starsTransaction.pending || starsTransaction.failed) ? false : true;
                                        wallettransaction2.failed = starsTransaction.failed;
                                        h55Var = h55Var2;
                                        str = str3;
                                        wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                        wallettransaction2.date = starsTransaction.date;
                                        wallettransaction2.peer = new e8c(y);
                                        arrayList19.add(g8c.i(wallettransaction2, h8cVar));
                                    }
                                } else {
                                    arrayList = arrayList21;
                                }
                                str2 = starsTransaction.id;
                                sb.append(str2);
                                wallettransaction2.id = sb.toString();
                                wallettransaction2.pending = (starsTransaction.pending || starsTransaction.failed) ? false : true;
                                wallettransaction2.failed = starsTransaction.failed;
                                h55Var = h55Var2;
                                str = str3;
                                wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                wallettransaction2.date = starsTransaction.date;
                                wallettransaction2.peer = new e8c(y);
                                arrayList19.add(g8c.i(wallettransaction2, h8cVar));
                            }
                            arrayList21 = arrayList;
                            h55Var2 = h55Var;
                            str3 = str;
                        }
                    } else {
                        ArrayList arrayList22 = arrayListArr[i26];
                        int size10 = arrayList22.size();
                        int i32 = 0;
                        while (i32 < size10) {
                            Object obj13 = arrayList22.get(i32);
                            i32++;
                            int i33 = y4b.b;
                            bec L5 = bec.L(y4b.class);
                            L5.H = (TL_stars.StarsTransaction) obj13;
                            L5.r = false;
                            arrayList19.add(L5);
                        }
                    }
                    if (!v.u[i26]) {
                        arrayList19.add(bec.q(arrayList19.size(), 7));
                        arrayList19.add(bec.q(arrayList19.size(), 7));
                        arrayList19.add(bec.q(arrayList19.size(), 7));
                        break;
                    }
                }
                break;
        }
    }
}
