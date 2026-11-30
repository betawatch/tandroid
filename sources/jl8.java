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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jl8 implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jl8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        m4a m4aVar = (m4a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        l4a l4aVar = m4aVar.b2;
        l4a l4aVar2 = m4aVar.a2;
        TLRPC.User user = m4aVar.T1;
        l4a l4aVar3 = m4aVar.Z1;
        if (l4aVar3 != null) {
            ArrayList arrayList2 = l4aVar3.d;
            if (l4aVar2 != null) {
                ArrayList arrayList3 = l4aVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(pdc.h(m4aVar.a).e()));
                arrayList.add(tac.E(3, gl.M(64.0f)));
                int i = 29;
                if (l4aVar != null && !TextUtils.isEmpty(l4aVar.c.q)) {
                    ArrayList arrayList4 = l4aVar.d;
                    int size = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList4.get(i2);
                        i2++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(fg3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(fg3.d(tLObject)));
                            tac w = tac.w(tLObject);
                            w.L(fg3.d(tLObject) == fg3.d(m4aVar.V1));
                            arrayList.add(w);
                        }
                    }
                    if (l4aVar.f) {
                        arrayList.add(tac.p(29));
                        arrayList.add(tac.p(29));
                        arrayList.add(tac.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(tac.k(m4aVar.Y1));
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
                        if (fg3.d((TLObject) obj4) == fg3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(fg3.d(user)))) {
                                arrayList.add(tac.r(sc6.M0(fd2.V(m4aVar.S1) ? 2131752483 : 2131749245, null)));
                                hashSet.add(Long.valueOf(fg3.d(user)));
                                tac w2 = tac.w(user);
                                w2.L(fg3.d(user) == fg3.d(m4aVar.V1));
                                arrayList.add(w2);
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
                    if (!hashSet.contains(Long.valueOf(fg3.d(tLObject2)))) {
                        if (z) {
                            arrayList.add(tac.r(sc6.M0(fd2.V(m4aVar.S1) ? 2131752483 : 2131749245, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(fg3.d(tLObject2)));
                        tac w3 = tac.w(tLObject2);
                        w3.L(fg3.d(tLObject2) == fg3.d(m4aVar.V1));
                        arrayList.add(w3);
                    }
                    i = i5;
                }
                int i6 = i;
                if (l4aVar3.f) {
                    arrayList.add(tac.p(i6));
                    arrayList.add(tac.p(i6));
                    arrayList.add(tac.p(i6));
                }
                if (user == null || hashSet.contains(Long.valueOf(fg3.d(user)))) {
                    z2 = true;
                } else {
                    arrayList.add(tac.r(sc6.M0(fd2.V(m4aVar.S1) ? 2131752246 : 2131749174, null)));
                    hashSet.add(Long.valueOf(fg3.d(user)));
                    tac w4 = tac.w(user);
                    w4.L(fg3.d(user) == fg3.d(m4aVar.V1));
                    arrayList.add(w4);
                    z2 = false;
                }
                int size4 = arrayList3.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj6 = arrayList3.get(i7);
                    i7++;
                    TLObject tLObject3 = (TLObject) obj6;
                    if (!hashSet.contains(Long.valueOf(fg3.d(tLObject3)))) {
                        if (z2) {
                            arrayList.add(tac.r(sc6.M0(fd2.V(m4aVar.S1) ? 2131752246 : 2131749174, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(fg3.d(tLObject3)));
                        tac w5 = tac.w(tLObject3);
                        w5.L(fg3.d(tLObject3) == fg3.d(m4aVar.V1));
                        arrayList.add(w5);
                    }
                }
                if (arrayList3.isEmpty() || !l4aVar2.f) {
                    return;
                }
                arrayList.add(tac.p(i6));
                arrayList.add(tac.p(i6));
                arrayList.add(tac.p(i6));
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        l4a l4aVar = (l4a) this.b;
        ArrayList arrayList = l4aVar.e;
        TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = l4aVar.a;
        ArrayList arrayList2 = l4aVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (l4aVar.r) {
                arrayList2.clear();
                l4aVar.r = false;
            }
            l4aVar.h = true;
            l4aVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        ce7.s1(i).j4(channels_channelparticipants.users, false);
        ce7.s1(i).c4(channels_channelparticipants.chats, false);
        if (l4aVar.r) {
            arrayList2.clear();
            l4aVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = channels_channelparticipants.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject b2 = ce7.s1(i).b2(fg3.n(channelParticipant.peer));
            if (b2 != null) {
                arrayList2.add(b2);
            }
        }
        if (channels_channelparticipants.participants.size() < 30) {
            l4aVar.h = true;
        }
        l4aVar.f = false;
        int size3 = arrayList.size();
        while (i2 < size3) {
            Object obj4 = arrayList.get(i2);
            i2++;
            ((Runnable) obj4).run();
        }
    }

    private final void d(Object obj, Object obj2) {
        s4a s4aVar = (s4a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        nza nzaVar = s4aVar.T1;
        if (nzaVar == null) {
            return;
        }
        ArrayList arrayList2 = nzaVar.l;
        arrayList.add(tac.D(gl.M(16.0f)));
        if (nzaVar.i && arrayList2.isEmpty()) {
            tac q = tac.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            tac q2 = tac.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            tac q3 = tac.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            tac q4 = tac.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            tac q5 = tac.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            tac q6 = tac.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            tac q7 = tac.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            tac q8 = tac.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            tac q9 = tac.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(s4aVar.S1))) {
                    int i4 = oy4.b;
                    tac K = tac.K(oy4.class);
                    K.v = 1;
                    K.A = 0;
                    K.H = savedStarGift;
                    K.r = true;
                    K.f = true;
                    K.s = false;
                    HashSet hashSet = s4aVar.U1;
                    int i5 = savedStarGift.msg_id;
                    K.L(hashSet.contains(Long.valueOf(i5 == 0 ? savedStarGift.saved_id : i5)));
                    K.v = 1;
                    arrayList.add(K);
                    i2--;
                    if (i2 == 0) {
                        i2 = 3;
                    }
                }
            }
            if (nzaVar.i || !nzaVar.j) {
                while (true) {
                    if (i >= (i2 <= 0 ? 3 : i2)) {
                        break;
                    }
                    i++;
                    tac q10 = tac.q(i, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(tac.D(gl.M(68.0f)));
    }

    private final void e(Object obj, Object obj2) {
        TL_stories.StoryItem storyItem;
        v4a v4aVar = (v4a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        int i = v4aVar.W1;
        l8b l8bVar = v4aVar.U1;
        if (l8bVar == null) {
            return;
        }
        arrayList.add(tac.D(gl.M(16.0f)));
        ArrayList arrayList2 = l8bVar.i;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = i;
        int i4 = 0;
        while (i4 < size) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            y57 y57Var = (y57) obj3;
            int i5 = hab.c;
            tac K = tac.K(hab.class);
            K.v = 1;
            K.A = 0;
            K.H = y57Var;
            K.C = (y57Var == null || (storyItem = y57Var.l) == null) ? -1L : storyItem.id;
            K.f = true;
            K.w = i;
            K.L(v4aVar.V1.containsKey(Integer.valueOf(y57Var.e1())));
            K.v = 1;
            arrayList.add(K);
            i3--;
            if (i3 == 0) {
                i3 = i;
            }
        }
        if (l8bVar.k() || !l8bVar.r) {
            while (true) {
                if (i2 >= (i3 <= 0 ? i : i3)) {
                    break;
                }
                i2++;
                tac q = tac.q(i2, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(tac.D(gl.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        sta staVar = (sta) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = staVar.Y1;
        boolean z = staVar.p2;
        ge0 ge0Var = staVar.b2;
        ArrayList arrayList3 = staVar.W1;
        ArrayList arrayList4 = staVar.V1;
        ge0 ge0Var2 = staVar.a2;
        ge0 ge0Var3 = staVar.Z1;
        ArrayList arrayList5 = staVar.X1;
        if (arrayList5 == null || arrayList4 == null || arrayList3 == null) {
            return;
        }
        arrayList.add(tac.D(gl.M(315.0f)));
        int i = 0;
        ge0Var3.a = 0;
        ge0Var3.b();
        ge0Var2.a = 0;
        ge0Var2.b();
        ge0Var.a = 0;
        ge0Var.b();
        int i2 = staVar.e2.s;
        if (i2 == 0) {
            arrayList.add(tac.g(gl.T2(sc6.H(',', z ? "GiftPreviewCountModelsCrafting" : "GiftPreviewCountModels", arrayList5.size()))));
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList5.get(i3);
                i3++;
                arrayList.add(pta.i(i2, new ota((TL_stars.starGiftAttributeBackdrop) ge0Var3.b(), (TL_stars.starGiftAttributePattern) ge0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(tac.g(gl.T2(sc6.H(',', z ? "GiftPreviewCountModelsCrafting2" : "GiftPreviewCountModels", arrayList5.size()))));
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                arrayList.add(pta.i(i2, new ota((TL_stars.starGiftAttributeBackdrop) ge0Var3.b(), (TL_stars.starGiftAttributePattern) ge0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
            }
            return;
        }
        if (i2 == 1) {
            arrayList.add(tac.g(gl.T2(sc6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj5 = arrayList4.get(i);
                i++;
                arrayList.add(pta.i(i2, new ota((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) ge0Var2.b(), (TL_stars.starGiftAttributeModel) ge0Var.b())));
            }
            return;
        }
        if (i2 == 2) {
            arrayList.add(tac.g(gl.T2(sc6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj6 = arrayList3.get(i);
                i++;
                arrayList.add(pta.i(i2, new ota((TL_stars.starGiftAttributeBackdrop) ge0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) ge0Var.b())));
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        n1b n1bVar = (n1b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(tac.k(n1bVar.S1));
        arrayList.add(tac.u(sc6.M0(2131743859, null)));
        ArrayList r = wza.v(n1bVar.a, false).r();
        if (r == null || r.isEmpty()) {
            arrayList.add(tac.p(31));
            arrayList.add(tac.p(31));
            arrayList.add(tac.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < r.size(); i3++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i3);
                if (n1bVar.X1 || !tL_starsGiftOption.extended) {
                    int i4 = i2 + 1;
                    int i5 = o1b.b;
                    tac K = tac.K(o1b.class);
                    K.d = i3;
                    K.A = i2;
                    long j = tL_starsGiftOption.stars;
                    K.C = j;
                    K.m = sc6.H(' ', "StarsCount", (int) j);
                    K.n = tL_starsGiftOption.loadingStorePrice ? null : di0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    K.H = tL_starsGiftOption;
                    arrayList.add(K);
                    i2 = i4;
                } else {
                    i++;
                }
            }
            boolean z = n1bVar.X1;
            if (!z && i > 0) {
                String M0 = sc6.M0(z ? 2131747564 : 2131747555, null);
                boolean z2 = !n1bVar.X1;
                int i6 = k1b.b;
                tac K2 = tac.K(k1b.class);
                K2.d = -1;
                K2.m = M0;
                K2.f = z2;
                K2.r = true;
                arrayList.add(K2);
            }
        }
        arrayList.add(tac.k(n1bVar.T1));
    }

    private final void h(Object obj, Object obj2) {
        r1b r1bVar = (r1b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        long j = r1bVar.S1;
        dr0 dr0Var = r1bVar.T1;
        arrayList.add(tac.m(dr0Var));
        boolean z = r1bVar.Y1;
        if (z) {
            dp1.o(2131743859, null, arrayList);
        }
        ArrayList w = wza.v(r1bVar.a, false).w();
        if (z) {
            if (w == null || w.isEmpty()) {
                arrayList.add(tac.p(31));
                arrayList.add(tac.p(31));
                arrayList.add(tac.p(31));
            } else {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !r1bVar.a2 && z2) {
                            i2++;
                        } else {
                            arrayList.add(o1b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(tac.k(dr0Var));
                    arrayList.add(tac.u(sc6.M0(2131743859, null)));
                    int i5 = 0;
                    for (int i6 = 0; i6 < w.size(); i6++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i6);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(o1b.i(i6, i3, tL_starsTopupOption2));
                            i5++;
                            i3++;
                        }
                    }
                    if (i5 == 0) {
                        int i7 = 0;
                        while (i7 < w.size()) {
                            arrayList.add(o1b.i(i7, i3, (TL_stars.TL_starsTopupOption) w.get(i7)));
                            i7++;
                            i3++;
                        }
                        boolean z3 = r1bVar.a2;
                        if (!z3 && i2 > 0) {
                            String M0 = sc6.M0(z3 ? 2131747564 : 2131747555, null);
                            boolean z4 = !r1bVar.a2;
                            int i8 = k1b.b;
                            tac K = tac.K(k1b.class);
                            K.d = -1;
                            K.m = M0;
                            K.f = z4;
                            K.r = true;
                            arrayList.add(K);
                        }
                    } else {
                        r1bVar.a2 = true;
                    }
                } else if (i > 0) {
                    boolean z5 = r1bVar.a2;
                    if (!z5 && i2 > 0) {
                        String M02 = sc6.M0(z5 ? 2131747564 : 2131747555, null);
                        boolean z6 = !r1bVar.a2;
                        int i9 = k1b.b;
                        tac K2 = tac.K(k1b.class);
                        K2.d = -1;
                        K2.m = M02;
                        K2.f = z6;
                        K2.r = true;
                        arrayList.add(K2);
                    }
                } else {
                    int i10 = 0;
                    while (i10 < w.size()) {
                        arrayList.add(o1b.i(i10, i3, (TL_stars.TL_starsTopupOption) w.get(i10)));
                        i10++;
                        i3++;
                    }
                }
            }
        }
        arrayList.add(tac.k(r1bVar.U1));
    }

    private final void i(Object obj, Object obj2) {
        s1b s1bVar = (s1b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        dp1.o(2131743859, null, arrayList);
        ArrayList w = wza.v(s1bVar.a, false).w();
        if (w == null || w.isEmpty()) {
            arrayList.add(tac.p(31));
            arrayList.add(tac.p(31));
            arrayList.add(tac.p(31));
            arrayList.add(tac.p(31));
            arrayList.add(tac.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < w.size(); i3++) {
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i3);
                if (!tL_starsTopupOption.extended || s1bVar.U1) {
                    arrayList.add(o1b.i(i3, i2, tL_starsTopupOption));
                    i2++;
                } else {
                    i++;
                }
            }
            boolean z = s1bVar.U1;
            if (!z && i > 0) {
                String M0 = sc6.M0(z ? 2131747564 : 2131747555, null);
                boolean z2 = !s1bVar.U1;
                int i4 = k1b.b;
                tac K = tac.K(k1b.class);
                K.d = -1;
                K.m = M0;
                K.f = z2;
                K.r = true;
                arrayList.add(K);
            }
        }
        arrayList.add(tac.k(s1bVar.S1));
    }

    private final void j(Object obj, Object obj2) {
        int i;
        ArrayList arrayList;
        int i2;
        String str;
        y1b y1bVar = (y1b) this.b;
        ArrayList arrayList2 = (ArrayList) obj;
        boolean z = y1bVar.e;
        int i3 = y1bVar.d;
        long j = y1bVar.f;
        int i4 = y1bVar.c;
        if (j != 0) {
            kt0 g = kt0.g(i4);
            ArrayList arrayList3 = g.k(j).a[i3];
            int size = arrayList3.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                int i6 = v1b.b;
                tac K = tac.K(v1b.class);
                K.H = (TL_stars.StarsTransaction) obj3;
                K.r = true;
                arrayList2.add(K);
            }
            if (g.k(j).e[i3]) {
                return;
            }
            arrayList2.add(tac.q(arrayList2.size(), 7));
            arrayList2.add(tac.q(arrayList2.size(), 7));
            arrayList2.add(tac.q(arrayList2.size(), 7));
            return;
        }
        wza v = wza.v(i4, z);
        ArrayList[] arrayListArr = v.q;
        if (z && w25.c(i4)) {
            if (y1bVar.n == null) {
                y1bVar.n = new b5c();
            }
            y1bVar.r = c.C(i4).x();
            ArrayList arrayList4 = arrayListArr[i3];
            b5c b5cVar = y1bVar.n;
            v25 v25Var = w25.b[i4];
            String x = c.C(i4).x();
            HashSet hashSet = b5cVar.a;
            HashSet hashSet2 = b5cVar.a;
            HashMap hashMap = b5cVar.b;
            hashSet.clear();
            hashMap.clear();
            if (x != null && !x.isEmpty()) {
                hashSet2.add(x);
            }
            hashMap.clear();
            b5cVar.b(4, new ArrayList(hashSet2));
            if (v25Var != null && v25Var.g == null && System.currentTimeMillis() - v25Var.e <= 600000 && i3 != 1) {
                TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                wallettransaction.id = "earnings:" + v25Var.b;
                wallettransaction.pending = true;
                wallettransaction.amount = v25Var.c;
                wallettransaction.date = v25Var.d;
                wallettransaction.peer = new y4c(x);
                arrayList2.add(a5c.i(wallettransaction, b5cVar));
            }
            HashSet e = w25.e(i4);
            int size2 = arrayList4.size();
            int i7 = 0;
            while (i7 < size2) {
                Object obj4 = arrayList4.get(i7);
                i7++;
                TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj4;
                String str2 = starsTransaction.id;
                if (str2 == null || ((!e.contains(str2) && (v25Var == null || !starsTransaction.id.equals(v25Var.g))) || starsTransaction.amount == null)) {
                    arrayList = arrayList4;
                    i2 = i3;
                    int i8 = v1b.b;
                    tac K2 = tac.K(v1b.class);
                    K2.H = starsTransaction;
                    K2.r = false;
                    arrayList2.add(K2);
                } else {
                    TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                    StringBuilder sb = new StringBuilder("earnings:");
                    if (v25Var != null) {
                        arrayList = arrayList4;
                        if (starsTransaction.id.equals(v25Var.g)) {
                            str = v25Var.b;
                            sb.append(str);
                            wallettransaction2.id = sb.toString();
                            wallettransaction2.pending = (starsTransaction.pending || starsTransaction.failed) ? false : true;
                            wallettransaction2.failed = starsTransaction.failed;
                            i2 = i3;
                            wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                            wallettransaction2.date = starsTransaction.date;
                            wallettransaction2.peer = new y4c(x);
                            arrayList2.add(a5c.i(wallettransaction2, b5cVar));
                        }
                    } else {
                        arrayList = arrayList4;
                    }
                    str = starsTransaction.id;
                    sb.append(str);
                    wallettransaction2.id = sb.toString();
                    wallettransaction2.pending = (starsTransaction.pending || starsTransaction.failed) ? false : true;
                    wallettransaction2.failed = starsTransaction.failed;
                    i2 = i3;
                    wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                    wallettransaction2.date = starsTransaction.date;
                    wallettransaction2.peer = new y4c(x);
                    arrayList2.add(a5c.i(wallettransaction2, b5cVar));
                }
                i3 = i2;
                arrayList4 = arrayList;
            }
            i = i3;
        } else {
            i = i3;
            ArrayList arrayList5 = arrayListArr[i];
            int size3 = arrayList5.size();
            int i9 = 0;
            while (i9 < size3) {
                Object obj5 = arrayList5.get(i9);
                i9++;
                int i10 = v1b.b;
                tac K3 = tac.K(v1b.class);
                K3.H = (TL_stars.StarsTransaction) obj5;
                K3.r = false;
                arrayList2.add(K3);
            }
        }
        if (v.u[i]) {
            return;
        }
        arrayList2.add(tac.q(arrayList2.size(), 7));
        arrayList2.add(tac.q(arrayList2.size(), 7));
        arrayList2.add(tac.q(arrayList2.size(), 7));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02a8  */
    @Override // zec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        int i;
        Object[] objArr;
        int i2;
        kj9 kj9Var;
        byte b = this.a;
        int i3 = -1;
        byte b2 = 3;
        char c = 1;
        char c2 = 1;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                kl8 kl8Var = (kl8) obj3;
                ArrayList arrayList = (ArrayList) obj;
                String M0 = sc6.M0(2131754261, null);
                tac tacVar = new tac(2);
                tacVar.m = M0;
                tacVar.k = R.raw.bubble;
                arrayList.add(tacVar);
                tac i4 = tac.i(1, sc6.M0(2131754262, null));
                i4.L(kl8Var.n);
                arrayList.add(i4);
                arrayList.add(tac.B(2, null));
                if (kl8Var.n) {
                    dp1.o(2131746596, null, arrayList);
                    int[] a = opa.a(new int[]{0, 10, 50, 100, ep7.d3, ep7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) kl8Var.getMessagesController().l4.P1.f());
                    gw7 gw7Var = new gw7((byte) 23);
                    npa npaVar = new npa();
                    npaVar.c = a;
                    npaVar.d = (byte) 20;
                    npaVar.e = gw7Var;
                    kl8Var.b.d((int) Utilities.k(kl8Var.r, 10000L, 0L), npaVar, new sj7(kl8Var, (byte) 17));
                    arrayList.add(tac.j(3, kl8Var.b));
                    arrayList.add(tac.B(4, kl8Var.r > 0 ? kl8Var.Y() : null));
                    TLRPC.Chat M02 = kl8Var.getMessagesController().M0(Long.valueOf(kl8Var.a));
                    if (M02 != null && !TextUtils.isEmpty(fd2.K(M02, false))) {
                        kl8Var.c.setLink(kl8Var.getMessagesController().N2 + "/" + fd2.K(M02, false) + "?direct");
                        arrayList.add(tac.u(sc6.M0(2131752351, null)));
                        arrayList.add(tac.j(5, kl8Var.c));
                        break;
                    }
                }
                break;
            case 1:
                ol8 ol8Var = (ol8) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                ArrayList arrayList3 = ol8Var.e;
                ArrayList arrayList4 = ol8Var.n;
                if (ol8Var.d == null) {
                    arrayList2.add(tac.q(-1, 7));
                    arrayList2.add(tac.q(-2, 7));
                    arrayList2.add(tac.q(-3, 7));
                    ol8Var.R = false;
                    break;
                } else {
                    boolean isEmpty = TextUtils.isEmpty(ol8Var.x);
                    if (isEmpty) {
                        if (!arrayList3.isEmpty()) {
                            arrayList2.add(tac.r(sc6.M0(2131745442, null)));
                        }
                        int size = arrayList3.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj4 = arrayList3.get(i5);
                            i5++;
                            tac tacVar2 = new tac(33);
                            tacVar2.H = (y57) obj4;
                            arrayList2.add(tacVar2);
                        }
                    } else {
                        if (!arrayList4.isEmpty()) {
                            arrayList2.add(tac.r(sc6.M0(2131745443, null)));
                        }
                        int size2 = arrayList4.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj5 = arrayList4.get(i6);
                            i6++;
                            tac tacVar3 = new tac(33);
                            tacVar3.H = (y57) obj5;
                            arrayList2.add(tacVar3);
                        }
                    }
                    if (ol8Var.w || ((ol8Var.N && !ol8Var.O) || (!isEmpty && !arrayList4.isEmpty() && !ol8Var.s))) {
                        arrayList2.add(tac.q(ol8Var.M * 3, 7));
                        arrayList2.add(tac.q((ol8Var.M * 3) + 1, 7));
                        arrayList2.add(tac.q((ol8Var.M * 3) + 2, 7));
                    }
                    ol8Var.R = arrayList2.isEmpty();
                    break;
                }
                break;
            case 2:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj3;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                if (passkeys != null) {
                    privacySettingsActivity.e = passkeys.passkeys;
                    privacySettingsActivity.E0(true);
                    break;
                }
                break;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                RectF rectF = ProfileActivity.Z6;
                k05 k05Var = profileActivity.Q6;
                k05Var.a((Bitmap) obj2);
                uk0.c(k05Var, profileActivity.fragmentView);
                profileActivity.R6.d();
                break;
            case 4:
                gw8 gw8Var = (gw8) obj3;
                ArrayList arrayList5 = (ArrayList) obj;
                kqb kqbVar = gw8Var.c;
                pia piaVar = gw8Var.a;
                nza nzaVar = gw8Var.e;
                if (nzaVar != null) {
                    if ((!nzaVar.e || nzaVar.g != 783) && nzaVar.l.size() <= 0) {
                        nza nzaVar2 = gw8Var.e;
                        if (nzaVar2.j && !nzaVar2.i) {
                        }
                    }
                    nza nzaVar3 = gw8Var.e;
                    int max = Math.max(1, (nzaVar3 == null || (i = nzaVar3.n) == 0) ? 3 : Math.min(3, i));
                    nza nzaVar4 = gw8Var.e;
                    if (nzaVar4 != null) {
                        ArrayList arrayList6 = nzaVar4.l;
                        int size3 = arrayList6.size();
                        int i7 = 3;
                        int i8 = 0;
                        while (i8 < size3) {
                            Object obj6 = arrayList6.get(i8);
                            i8++;
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj6;
                            boolean z = gw8Var.d;
                            int i9 = oy4.b;
                            tac K = tac.K(oy4.class);
                            K.v = 1;
                            K.A = 0;
                            K.H = savedStarGift;
                            K.r = true;
                            K.f = false;
                            K.s = z;
                            K.h = gw8Var.h && (gw8Var.e != piaVar.d || savedStarGift.pinned_to_top);
                            arrayList5.add(K);
                            i7--;
                            if (i7 == 0) {
                                i7 = 3;
                            }
                        }
                        nza nzaVar5 = gw8Var.e;
                        if (nzaVar5.i || !nzaVar5.j) {
                            int i10 = 0;
                            while (true) {
                                if (i10 < (i7 <= 0 ? 3 : i7)) {
                                    i10++;
                                    tac q = tac.q(i10, 34);
                                    q.v = 1;
                                    arrayList5.add(q);
                                }
                            }
                        }
                    }
                    if (piaVar.d == gw8Var.e) {
                        arrayList5.add(tac.D(gl.M(20.0f)));
                        if (piaVar.c == pdc.h(gw8Var.b).e()) {
                            int i11 = pqb.z6;
                            int v0 = pqb.v0(i11, kqbVar);
                            String M03 = sc6.M0(2131746390, null);
                            int M = gl.M(24.0f);
                            int i12 = hw8.b;
                            tac K2 = tac.K(hw8.class);
                            K2.m = M03;
                            K2.A = 17;
                            K2.C = v0;
                            K2.B = 14.0f;
                            K2.i = M;
                            K2.k = 0;
                            K2.r = false;
                            K2.H = kqbVar;
                            K2.I = Integer.valueOf(i11);
                            arrayList5.add(K2);
                        }
                        arrayList5.add(tac.D(gl.M(82.0f)));
                    } else if (!arrayList5.isEmpty()) {
                        arrayList5.add(tac.D(gl.M(82.0f)));
                    }
                    if (!arrayList5.isEmpty()) {
                        arrayList5.add(0, tac.D(gl.M(gw8Var.I ? 42.0f : 12.0f)));
                    }
                    if (gw8Var.f.getSpanCount() != max) {
                        gl.d3(new rv8(gw8Var, max, c == true ? 1 : 0));
                    }
                    piaVar.p();
                    piaVar.post(new lv8(piaVar, (byte) 3));
                    break;
                }
                break;
            case 5:
                yx8 yx8Var = (yx8) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                if (!yx8Var.T && !yx8Var.S) {
                    yx8Var.H = bitmap;
                    yx8Var.n.invalidate();
                    yx8Var.d();
                    yx8Var.F.a(bitmap2);
                    yx8Var.h.post(new ux8(yx8Var, c2 == true ? 1 : 0));
                    break;
                } else {
                    bitmap.recycle();
                    bitmap2.recycle();
                    break;
                }
                break;
            case 6:
                x09 x09Var = (x09) obj3;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                ArrayList arrayList7 = x09Var.e;
                x09Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    x09Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        x09Var.b.serializeToStream(serializedData);
                        ce7.s1(x09Var.a).Y3.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        yc4.g(e, true);
                    }
                }
                x09Var.d = shareThemeBackdrops != null;
                ArrayList arrayList8 = new ArrayList(arrayList7);
                arrayList7.clear();
                int size4 = arrayList8.size();
                int i13 = 0;
                while (i13 < size4) {
                    Object obj7 = arrayList8.get(i13);
                    i13++;
                    ((Runnable) obj7).run();
                }
                break;
            case 7:
                wd9 wd9Var = (wd9) obj3;
                ArrayList arrayList9 = (ArrayList) obj;
                hcc hccVar = wd9Var.f;
                xd9 xd9Var = wd9Var.w;
                ArrayList arrayList10 = xd9Var.r1;
                jo0 jo0Var = wd9Var.h;
                if (jo0Var.getMeasuredHeight() <= 0) {
                    jo0Var.measure(View.MeasureSpec.makeMeasureSpec(gl.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(120.0f), TLObject.FLAG_31));
                }
                tac D = tac.D(jo0Var.getMeasuredHeight());
                D.d = -1;
                D.t = true;
                arrayList9.add(D);
                int measuredHeight = (int) ((jo0Var.getMeasuredHeight() / gl.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = wd9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || wd9Var.c != null || wd9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || wd9Var.c != null) {
                        Context context = wd9Var.getContext();
                        int i14 = pqb.L6;
                        int i15 = xd9.v1;
                        kg5 kg5Var = new kg5(context, i14, 21, 0, 0, false, false, xd9Var.J0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = wd9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            kg5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = wd9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                kg5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        nrb.h(pqb.h5, xd9Var.J0, kg5Var);
                        tac k = tac.k(kg5Var);
                        k.d = -2;
                        arrayList9.add(k);
                        measuredHeight += 40;
                    }
                    if (wd9Var.b != null) {
                        for (int i16 = 0; i16 < wd9Var.b.options.size(); i16++) {
                            tac tacVar4 = new tac(30);
                            tacVar4.m = wd9Var.b.options.get(i16).text;
                            tacVar4.k = R.drawable.msg_arrowright;
                            tacVar4.d = i16;
                            arrayList9.add(tacVar4);
                            measuredHeight += 50;
                        }
                    } else if (wd9Var.c != null) {
                        for (int i17 = 0; i17 < wd9Var.c.options.size(); i17++) {
                            tac tacVar5 = new tac(30);
                            tacVar5.m = wd9Var.c.options.get(i17).text;
                            tacVar5.k = R.drawable.msg_arrowright;
                            tacVar5.d = i17;
                            arrayList9.add(tacVar5);
                            measuredHeight += 50;
                        }
                    } else if (wd9Var.d != null) {
                        if (wd9Var.n == null) {
                            Context context2 = wd9Var.getContext();
                            int i18 = xd9.v1;
                            vd9 vd9Var = new vd9(wd9Var, context2, xd9Var.J0);
                            wd9Var.n = vd9Var;
                            vd9Var.setShowLimitWhenNear(100);
                        }
                        wd9Var.n.d.setHint(sc6.M0(wd9Var.d.optional ? 2131745955 : 2131745961, null));
                        tac k2 = tac.k(wd9Var.n);
                        k2.d = -3;
                        arrayList9.add(k2);
                        long j = xd9Var.t1;
                        if (arrayList10 != null && !arrayList10.isEmpty()) {
                            arrayList9.add(tac.C(sc6.M0(arrayList10.size() > 1 ? 2131745957 : 2131745960, null)));
                        } else if (fg3.D(j)) {
                            arrayList9.add(tac.C(sc6.M0(2131745956, null)));
                        } else if (fd2.V(ce7.s1(xd9Var.a).M0(Long.valueOf(-j)))) {
                            arrayList9.add(tac.C(sc6.M0(2131745959, null)));
                        } else {
                            arrayList9.add(tac.C(sc6.M0(2131745958, null)));
                        }
                        if (wd9Var.r == null) {
                            d51 d51Var = new d51(xd9Var.J0, wd9Var.getContext(), true);
                            wd9Var.s = d51Var;
                            d51Var.i(sc6.M0(2131745954, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(wd9Var.getContext());
                            wd9Var.r = frameLayout;
                            nrb.h(pqb.h5, xd9Var.J0, frameLayout);
                            wd9Var.r.addView(wd9Var.s, que.d(-1, 48.0f, ep7.D1, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(wd9Var.getContext());
                            nrb.h(pqb.d7, xd9Var.J0, view);
                            wd9Var.r.addView(view, que.a(-1.0f, 1.0f / gl.p, 48));
                        }
                        wd9Var.s.setEnabled(wd9Var.d.optional || !TextUtils.isEmpty(wd9Var.n.getText()));
                        wd9Var.s.setOnClickListener(new up8(wd9Var, (byte) 6));
                        tac k3 = tac.k(wd9Var.r);
                        k3.d = -4;
                        arrayList9.add(k3);
                        measuredHeight += ep7.w1;
                    }
                    ((tac) b00.g(1, arrayList9)).j = true;
                    if (xd9Var.o1 && wd9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(wd9Var.getContext());
                        Drawable mutate = wd9Var.getContext().getResources().getDrawable(R.drawable.greydivider).mutate();
                        nrb.x(frameLayout2, mutate, pqb.b7, xd9Var.J0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        nrb.x(frameLayout2, colorDrawable, pqb.a7, xd9Var.J0, PorterDuff.Mode.SRC_IN);
                        in2 in2Var = new in2(colorDrawable, mutate, 0, 0);
                        in2Var.x = true;
                        frameLayout2.setBackground(in2Var);
                        s76 s76Var = new s76(wd9Var.getContext(), null);
                        s76Var.setTextSize(1, 14.0f);
                        s76Var.setText(gl.I2(sc6.M0(2131745952, null), xd9Var.J0, null));
                        nrb.X(s76Var, pqb.A6, xd9Var.J0);
                        s76Var.setGravity(17);
                        frameLayout2.addView(s76Var, que.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        tac k4 = tac.k(frameLayout2);
                        k4.d = -3;
                        arrayList9.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (hccVar != null) {
                    int i19 = xd9.v1;
                    if (xd9Var.b.getMeasuredHeight() - gl.m < gl.M(measuredHeight)) {
                        hccVar.f3.j1(false);
                        break;
                    } else {
                        Collections.reverse(arrayList9);
                        hccVar.f3.j1(true);
                        break;
                    }
                }
                break;
            case 8:
                xf9 xf9Var = (xf9) obj3;
                ArrayList arrayList11 = (ArrayList) obj;
                of9 of9Var = xf9Var.e;
                ArrayList arrayList12 = of9Var.e;
                int size5 = arrayList12.size();
                int i20 = 0;
                while (i20 < size5) {
                    Object obj8 = arrayList12.get(i20);
                    i20++;
                    arrayList11.add(oy4.i(0, (TL_stars.TL_starGiftUnique) obj8, false, false, false, true, false));
                }
                if (of9Var.z || !of9Var.A) {
                    tac q2 = tac.q(-1, 34);
                    q2.v = 1;
                    arrayList11.add(q2);
                    tac q3 = tac.q(-2, 34);
                    q3.v = 1;
                    arrayList11.add(q3);
                    tac q4 = tac.q(-3, 34);
                    q4.v = 1;
                    arrayList11.add(q4);
                    if (of9Var.e.isEmpty()) {
                        tac q5 = tac.q(-4, 34);
                        q5.v = 1;
                        arrayList11.add(q5);
                        tac q6 = tac.q(-5, 34);
                        q6.v = 1;
                        arrayList11.add(q6);
                        tac q7 = tac.q(-6, 34);
                        q7.v = 1;
                        arrayList11.add(q7);
                        tac q8 = tac.q(-7, 34);
                        q8.v = 1;
                        arrayList11.add(q8);
                        tac q9 = tac.q(-8, 34);
                        q9.v = 1;
                        arrayList11.add(q9);
                        tac q10 = tac.q(-9, 34);
                        q10.v = 1;
                        arrayList11.add(q10);
                        tac q11 = tac.q(-10, 34);
                        q11.v = 1;
                        arrayList11.add(q11);
                        tac q12 = tac.q(-11, 34);
                        q12.v = 1;
                        arrayList11.add(q12);
                        tac q13 = tac.q(-12, 34);
                        q13.v = 1;
                        arrayList11.add(q13);
                        tac q14 = tac.q(-13, 34);
                        q14.v = 1;
                        arrayList11.add(q14);
                        tac q15 = tac.q(-14, 34);
                        q15.v = 1;
                        arrayList11.add(q15);
                        tac q16 = tac.q(-15, 34);
                        q16.v = 1;
                        arrayList11.add(q16);
                    }
                }
                xf9Var.r0(arrayList11.isEmpty() && !of9Var.z);
                break;
            case 9:
                wf9 wf9Var = (wf9) obj3;
                ArrayList arrayList13 = (ArrayList) obj;
                vf9 vf9Var = wf9Var.T1;
                if (vf9Var != null) {
                    nza nzaVar6 = vf9Var.b;
                    of9 of9Var2 = vf9Var.c;
                    if (nzaVar6 != null && of9Var2 != null) {
                        int currentTime = ConnectionsManager.getInstance(wf9Var.a).getCurrentTime();
                        arrayList13.add(tac.t(-1, sc6.M0(2131749708, null)));
                        ArrayList arrayList14 = nzaVar6.l;
                        int size6 = arrayList14.size();
                        int i21 = 0;
                        int i22 = 0;
                        boolean z2 = true;
                        while (i22 < size6) {
                            Object obj9 = arrayList14.get(i22);
                            i22++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj9;
                            boolean z3 = z2;
                            if (wf9Var.b2.contains(Long.valueOf(savedStarGift2.gift.id)) || ev7.n(savedStarGift2.gift)) {
                                z2 = z3;
                            } else {
                                boolean z4 = savedStarGift2.can_craft_at <= currentTime;
                                tac i23 = oy4.i(0, savedStarGift2.gift, false, true, false, false, true);
                                i23.g = z4;
                                arrayList13.add(i23);
                                i21++;
                                z2 = false;
                            }
                        }
                        boolean z5 = z2;
                        if (nzaVar6.i || !nzaVar6.j) {
                            int i24 = i21 % 3;
                            int i25 = 6 - i24;
                            for (int i26 = 0; i26 < i25; i26++) {
                                tac q17 = tac.q((i26 - i24) + 1, 35);
                                q17.v = 1;
                                arrayList13.add(q17);
                            }
                        } else if (z5) {
                            arrayList13.add(tac.g(sc6.M0(2131749707, null)));
                        }
                        if (of9Var2.f > 0 || wf9Var.e2) {
                            wf9Var.e2 = true;
                            String M04 = sc6.M0(2131749710, null);
                            tac tacVar6 = new tac(42);
                            tacVar6.d = -2;
                            tacVar6.p = M04;
                            arrayList13.add(tacVar6);
                            HorizontalScrollView horizontalScrollView = wf9Var.U1;
                            if (horizontalScrollView != null) {
                                arrayList13.add(tac.j(-3, horizontalScrollView));
                            }
                            ArrayList arrayList15 = of9Var2.e;
                            int size7 = arrayList15.size();
                            int i27 = 0;
                            while (i27 < size7) {
                                Object obj10 = arrayList15.get(i27);
                                i27++;
                                arrayList13.add(oy4.i(0, (TL_stars.TL_starGiftUnique) obj10, false, true, false, true, true));
                            }
                            if (of9Var2.z || !of9Var2.A) {
                                tac q18 = tac.q(10, 35);
                                q18.v = 1;
                                arrayList13.add(q18);
                                tac q19 = tac.q(11, 35);
                                q19.v = 1;
                                arrayList13.add(q19);
                                tac q20 = tac.q(12, 35);
                                q20.v = 1;
                                arrayList13.add(q20);
                                tac q21 = tac.q(13, 35);
                                q21.v = 1;
                                arrayList13.add(q21);
                                tac q22 = tac.q(14, 35);
                                q22.v = 1;
                                arrayList13.add(q22);
                                tac q23 = tac.q(15, 35);
                                q23.v = 1;
                                arrayList13.add(q23);
                                break;
                            }
                        }
                    }
                }
                break;
            case 10:
                ((ArrayList) obj).add(tac.k(((ve5) obj3).T1));
                break;
            case 11:
                fh9 fh9Var = (fh9) obj3;
                ArrayList arrayList16 = (ArrayList) obj;
                arrayList16.add(tac.j(1, fh9Var.V1));
                arrayList16.add(tac.j(3, fh9Var.Y1));
                if (fh9Var.d2 != null) {
                    arrayList16.add(tac.j(2, fh9Var.W1));
                    break;
                }
                break;
            case 12:
                xk9.N3((xk9[]) obj3, (ArrayList) obj, (ccc) obj2);
                break;
            case 13:
                xk9 xk9Var = (xk9) obj3;
                ((Integer) obj).getClass();
                ArrayList arrayList17 = (ArrayList) obj2;
                ArrayList arrayList18 = xk9Var.t3;
                ArrayList arrayList19 = new ArrayList(arrayList17.size());
                int size8 = arrayList17.size();
                int i28 = 0;
                while (i28 < size8) {
                    Object obj11 = arrayList17.get(i28);
                    i28++;
                    Object obj12 = ((tac) obj11).H;
                    if (obj12 instanceof mk0) {
                        arrayList19.add((mk0) obj12);
                    }
                }
                if (arrayList19.size() >= 2) {
                    ArrayList arrayList20 = new ArrayList();
                    int size9 = arrayList19.size();
                    int i29 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    int i30 = 0;
                    int i31 = 0;
                    while (i31 < size9) {
                        Object obj13 = arrayList19.get(i31);
                        i31++;
                        mk0 mk0Var = (mk0) obj13;
                        int indexOf = arrayList18.indexOf(mk0Var);
                        if (indexOf < 0) {
                            break;
                        } else {
                            int i32 = indexOf + 1;
                            if (xk9.w3(mk0Var) && !((TL_iv.pageBlockDetails) mk0Var.b).open) {
                                int P3 = xk9Var.P3(indexOf);
                                i32 = P3 >= arrayList18.size() ? arrayList18.size() : P3 + 1;
                            }
                            arrayList20.add(new ArrayList(arrayList18.subList(indexOf, i32)));
                            i29 = Math.min(i29, indexOf);
                            i3 = Math.max(i3, i32);
                            i30 += i32 - indexOf;
                        }
                    }
                    if (i30 == i3 - i29) {
                        ArrayList arrayList21 = new ArrayList(i30);
                        int size10 = arrayList20.size();
                        int i33 = 0;
                        while (i33 < size10) {
                            Object obj14 = arrayList20.get(i33);
                            i33++;
                            arrayList21.addAll((ArrayList) obj14);
                        }
                        for (int i34 = 0; i34 < arrayList21.size(); i34++) {
                            if (arrayList18.get(i29 + i34) != arrayList21.get(i34)) {
                                kj9 kj9Var2 = xk9Var.R3;
                                if (kj9Var2 != null) {
                                    kj9Var2.d();
                                }
                                for (int i35 = 0; i35 < arrayList21.size(); i35++) {
                                    arrayList18.set(i29 + i35, (mk0) arrayList21.get(i35));
                                }
                                mk0 mk0Var2 = xk9Var.a4;
                                ArrayList arrayList22 = xk9.A4;
                                if (mk0Var2 != null) {
                                    ArrayList arrayList23 = mk0Var2.k;
                                    int indexOf2 = arrayList18.indexOf(mk0Var2);
                                    if (indexOf2 >= 0) {
                                        ArrayList arrayList24 = indexOf2 > 0 ? ((mk0) arrayList18.get(indexOf2 - 1)).k : arrayList22;
                                        int i36 = indexOf2 + 1;
                                        if (i36 < arrayList18.size()) {
                                            arrayList22 = ((mk0) arrayList18.get(i36)).k;
                                        }
                                        if (arrayList24.size() < arrayList22.size()) {
                                            arrayList24 = arrayList22;
                                        }
                                        if (!arrayList23.equals(arrayList24)) {
                                            arrayList23.clear();
                                            arrayList23.addAll(arrayList24);
                                            objArr = true;
                                            boolean w2 = xk9Var.w2();
                                            i2 = 0;
                                            while (i2 < arrayList18.size()) {
                                                mk0 mk0Var3 = (mk0) arrayList18.get(i2);
                                                if (!mk0Var3.i && !xk9.w3(mk0Var3)) {
                                                    mk0 mk0Var4 = i2 > 0 ? (mk0) arrayList18.get(i2 - 1) : null;
                                                    int max2 = mk0Var4 != null ? Math.max(0, mk0Var4.c) : 0;
                                                    if (xk9.D3(mk0Var3.b)) {
                                                        mk0Var3.c = max2;
                                                        if (max2 > 0) {
                                                            mk0Var3.d = mk0Var4.d > 0 ? 1 : 0;
                                                            mk0Var3.e = false;
                                                            mk0Var3.f = false;
                                                        }
                                                    } else {
                                                        int i37 = mk0Var3.c;
                                                        max2++;
                                                        if (i37 > max2) {
                                                            mk0Var3.c = max2;
                                                        } else {
                                                            max2 = i37;
                                                        }
                                                    }
                                                    if (max2 <= 0) {
                                                        mk0Var3.c = 0;
                                                        mk0Var3.d = 0;
                                                        mk0Var3.e = false;
                                                        mk0Var3.f = false;
                                                    }
                                                }
                                                i2++;
                                            }
                                            xk9Var.w4();
                                            xk9Var.Y1();
                                            if (!objArr == true || w2) {
                                                xk9Var.g3.O(true);
                                                xk9Var.C4();
                                            } else {
                                                xk9Var.C4();
                                            }
                                            kj9Var = xk9Var.R3;
                                            if (kj9Var == null) {
                                                kj9Var.h();
                                                break;
                                            }
                                        }
                                    }
                                }
                                objArr = false;
                                boolean w22 = xk9Var.w2();
                                i2 = 0;
                                while (i2 < arrayList18.size()) {
                                }
                                xk9Var.w4();
                                xk9Var.Y1();
                                if (objArr == true) {
                                }
                                xk9Var.g3.O(true);
                                xk9Var.C4();
                                kj9Var = xk9Var.R3;
                                if (kj9Var == null) {
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 14:
                ww9 ww9Var = (ww9) obj3;
                ww9Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                ww9Var.e = paint;
                Bitmap bitmap3 = ww9Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                ww9Var.d = bitmapShader;
                paint.setShader(bitmapShader);
                ww9Var.f = new Matrix();
                k05 k05Var2 = ww9Var.h;
                k05Var2.a((Bitmap) obj2);
                uk0.c(k05Var2, ww9Var.s);
                ViewGroup viewGroup = ww9Var.E;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    break;
                }
                break;
            case 15:
                ((ArrayList) obj).add(tac.k(((ve5) obj3).T1));
                break;
            case 16:
                b(obj, obj2);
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
                eaa eaaVar = (eaa) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    eaaVar.getMessagesController().Y3(updates, false);
                    break;
                }
                break;
            case 21:
                ((gea) obj3).Z((ArrayList) obj);
                break;
            case 22:
                eta etaVar = (eta) obj3;
                ArrayList arrayList25 = (ArrayList) obj;
                LinearLayout linearLayout = etaVar.T1;
                if (linearLayout != null) {
                    arrayList25.add(tac.k(linearLayout));
                }
                LinearLayout linearLayout2 = etaVar.U1;
                if (linearLayout2 != null) {
                    arrayList25.add(tac.k(linearLayout2));
                    break;
                }
                break;
            case 23:
                f(obj, obj2);
                break;
            case 24:
                ((b2b) obj3).E0((ArrayList) obj, (ccc) obj2);
                break;
            case 25:
                g(obj, obj2);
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
                i7b i7bVar = (i7b) obj3;
                CharSequence charSequence = (CharSequence) obj;
                i7bVar.q1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = ot6.b0(i7bVar.M1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(pdc.t0).sendRequest(tL_stickers_renameStickerSet, new wg1((gfc) obj2, b2));
                break;
        }
    }
}
