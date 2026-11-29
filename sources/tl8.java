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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tl8 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tl8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        u4a u4aVar = (u4a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        t4a t4aVar = u4aVar.b2;
        t4a t4aVar2 = u4aVar.a2;
        TLRPC.User user = u4aVar.T1;
        t4a t4aVar3 = u4aVar.Z1;
        if (t4aVar3 != null) {
            ArrayList arrayList2 = t4aVar3.d;
            if (t4aVar2 != null) {
                ArrayList arrayList3 = t4aVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(aec.h(u4aVar.a).e()));
                arrayList.add(ebc.E(3, hm.L(64.0f)));
                int i = 29;
                if (t4aVar != null && !TextUtils.isEmpty(t4aVar.c.q)) {
                    ArrayList arrayList4 = t4aVar.d;
                    int size = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList4.get(i2);
                        i2++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(fh3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(fh3.d(tLObject)));
                            ebc w = ebc.w(tLObject);
                            w.L(fh3.d(tLObject) == fh3.d(u4aVar.V1));
                            arrayList.add(w);
                        }
                    }
                    if (t4aVar.f) {
                        arrayList.add(ebc.p(29));
                        arrayList.add(ebc.p(29));
                        arrayList.add(ebc.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(ebc.k(u4aVar.Y1));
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
                        if (fh3.d((TLObject) obj4) == fh3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(fh3.d(user)))) {
                                arrayList.add(ebc.r(nd6.M0(de2.V(u4aVar.S1) ? 2131752459 : 2131749221, null)));
                                hashSet.add(Long.valueOf(fh3.d(user)));
                                ebc w2 = ebc.w(user);
                                w2.L(fh3.d(user) == fh3.d(u4aVar.V1));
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
                    if (!hashSet.contains(Long.valueOf(fh3.d(tLObject2)))) {
                        if (z) {
                            arrayList.add(ebc.r(nd6.M0(de2.V(u4aVar.S1) ? 2131752459 : 2131749221, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(fh3.d(tLObject2)));
                        ebc w3 = ebc.w(tLObject2);
                        w3.L(fh3.d(tLObject2) == fh3.d(u4aVar.V1));
                        arrayList.add(w3);
                    }
                    i = i5;
                }
                int i6 = i;
                if (t4aVar3.f) {
                    arrayList.add(ebc.p(i6));
                    arrayList.add(ebc.p(i6));
                    arrayList.add(ebc.p(i6));
                }
                if (user == null || hashSet.contains(Long.valueOf(fh3.d(user)))) {
                    z2 = true;
                } else {
                    arrayList.add(ebc.r(nd6.M0(de2.V(u4aVar.S1) ? 2131752222 : 2131749150, null)));
                    hashSet.add(Long.valueOf(fh3.d(user)));
                    ebc w4 = ebc.w(user);
                    w4.L(fh3.d(user) == fh3.d(u4aVar.V1));
                    arrayList.add(w4);
                    z2 = false;
                }
                int size4 = arrayList3.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj6 = arrayList3.get(i7);
                    i7++;
                    TLObject tLObject3 = (TLObject) obj6;
                    if (!hashSet.contains(Long.valueOf(fh3.d(tLObject3)))) {
                        if (z2) {
                            arrayList.add(ebc.r(nd6.M0(de2.V(u4aVar.S1) ? 2131752222 : 2131749150, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(fh3.d(tLObject3)));
                        ebc w5 = ebc.w(tLObject3);
                        w5.L(fh3.d(tLObject3) == fh3.d(u4aVar.V1));
                        arrayList.add(w5);
                    }
                }
                if (arrayList3.isEmpty() || !t4aVar2.f) {
                    return;
                }
                arrayList.add(ebc.p(i6));
                arrayList.add(ebc.p(i6));
                arrayList.add(ebc.p(i6));
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        t4a t4aVar = (t4a) this.b;
        ArrayList arrayList = t4aVar.e;
        TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = t4aVar.a;
        ArrayList arrayList2 = t4aVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (t4aVar.r) {
                arrayList2.clear();
                t4aVar.r = false;
            }
            t4aVar.h = true;
            t4aVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        ye7.t1(i).k4(channels_channelparticipants.users, false);
        ye7.t1(i).d4(channels_channelparticipants.chats, false);
        if (t4aVar.r) {
            arrayList2.clear();
            t4aVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = channels_channelparticipants.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject c2 = ye7.t1(i).c2(fh3.n(channelParticipant.peer));
            if (c2 != null) {
                arrayList2.add(c2);
            }
        }
        if (channels_channelparticipants.participants.size() < 30) {
            t4aVar.h = true;
        }
        t4aVar.f = false;
        int size3 = arrayList.size();
        while (i2 < size3) {
            Object obj4 = arrayList.get(i2);
            i2++;
            ((Runnable) obj4).run();
        }
    }

    private final void d(Object obj, Object obj2) {
        z4a z4aVar = (z4a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        vza vzaVar = z4aVar.T1;
        if (vzaVar == null) {
            return;
        }
        ArrayList arrayList2 = vzaVar.l;
        arrayList.add(ebc.D(hm.L(16.0f)));
        if (vzaVar.i && arrayList2.isEmpty()) {
            ebc q = ebc.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            ebc q2 = ebc.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            ebc q3 = ebc.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            ebc q4 = ebc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            ebc q5 = ebc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            ebc q6 = ebc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            ebc q7 = ebc.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            ebc q8 = ebc.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            ebc q9 = ebc.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(z4aVar.S1))) {
                    int i4 = kz4.b;
                    ebc K = ebc.K(kz4.class);
                    K.v = 1;
                    K.A = 0;
                    K.H = savedStarGift;
                    K.r = true;
                    K.f = true;
                    K.s = false;
                    HashSet hashSet = z4aVar.U1;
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
            if (vzaVar.i || !vzaVar.j) {
                while (true) {
                    if (i >= (i2 <= 0 ? 3 : i2)) {
                        break;
                    }
                    i++;
                    ebc q10 = ebc.q(i, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(ebc.D(hm.L(68.0f)));
    }

    private final void e(Object obj, Object obj2) {
        TL_stories.StoryItem storyItem;
        c5a c5aVar = (c5a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        int i = c5aVar.W1;
        s8b s8bVar = c5aVar.U1;
        if (s8bVar == null) {
            return;
        }
        arrayList.add(ebc.D(hm.L(16.0f)));
        ArrayList arrayList2 = s8bVar.i;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = i;
        int i4 = 0;
        while (i4 < size) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            s67 s67Var = (s67) obj3;
            int i5 = pab.c;
            ebc K = ebc.K(pab.class);
            K.v = 1;
            K.A = 0;
            K.H = s67Var;
            K.C = (s67Var == null || (storyItem = s67Var.l) == null) ? -1L : storyItem.id;
            K.f = true;
            K.w = i;
            K.L(c5aVar.V1.containsKey(Integer.valueOf(s67Var.e1())));
            K.v = 1;
            arrayList.add(K);
            i3--;
            if (i3 == 0) {
                i3 = i;
            }
        }
        if (s8bVar.k() || !s8bVar.r) {
            while (true) {
                if (i2 >= (i3 <= 0 ? i : i3)) {
                    break;
                }
                i2++;
                ebc q = ebc.q(i2, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(ebc.D(hm.L(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        bua buaVar = (bua) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = buaVar.Y1;
        boolean z = buaVar.p2;
        gf0 gf0Var = buaVar.b2;
        ArrayList arrayList3 = buaVar.W1;
        ArrayList arrayList4 = buaVar.V1;
        gf0 gf0Var2 = buaVar.a2;
        gf0 gf0Var3 = buaVar.Z1;
        ArrayList arrayList5 = buaVar.X1;
        if (arrayList5 == null || arrayList4 == null || arrayList3 == null) {
            return;
        }
        arrayList.add(ebc.D(hm.L(315.0f)));
        int i = 0;
        gf0Var3.a = 0;
        gf0Var3.b();
        gf0Var2.a = 0;
        gf0Var2.b();
        gf0Var.a = 0;
        gf0Var.b();
        int i2 = buaVar.e2.s;
        if (i2 == 0) {
            arrayList.add(ebc.g(hm.S2(nd6.H(',', z ? "GiftPreviewCountModelsCrafting" : "GiftPreviewCountModels", arrayList5.size()))));
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList5.get(i3);
                i3++;
                arrayList.add(yta.i(i2, new xta((TL_stars.starGiftAttributeBackdrop) gf0Var3.b(), (TL_stars.starGiftAttributePattern) gf0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(ebc.g(hm.S2(nd6.H(',', z ? "GiftPreviewCountModelsCrafting2" : "GiftPreviewCountModels", arrayList5.size()))));
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                arrayList.add(yta.i(i2, new xta((TL_stars.starGiftAttributeBackdrop) gf0Var3.b(), (TL_stars.starGiftAttributePattern) gf0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
            }
            return;
        }
        if (i2 == 1) {
            arrayList.add(ebc.g(hm.S2(nd6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj5 = arrayList4.get(i);
                i++;
                arrayList.add(yta.i(i2, new xta((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) gf0Var2.b(), (TL_stars.starGiftAttributeModel) gf0Var.b())));
            }
            return;
        }
        if (i2 == 2) {
            arrayList.add(ebc.g(hm.S2(nd6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj6 = arrayList3.get(i);
                i++;
                arrayList.add(yta.i(i2, new xta((TL_stars.starGiftAttributeBackdrop) gf0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) gf0Var.b())));
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        t1b t1bVar = (t1b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(ebc.k(t1bVar.S1));
        arrayList.add(ebc.u(nd6.M0(2131743835, null)));
        ArrayList r = e0b.v(t1bVar.a, false).r();
        if (r == null || r.isEmpty()) {
            arrayList.add(ebc.p(31));
            arrayList.add(ebc.p(31));
            arrayList.add(ebc.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < r.size(); i3++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i3);
                if (t1bVar.X1 || !tL_starsGiftOption.extended) {
                    int i4 = i2 + 1;
                    int i5 = u1b.b;
                    ebc K = ebc.K(u1b.class);
                    K.d = i3;
                    K.A = i2;
                    long j = tL_starsGiftOption.stars;
                    K.C = j;
                    K.m = nd6.H(' ', "StarsCount", (int) j);
                    K.n = tL_starsGiftOption.loadingStorePrice ? null : dj0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    K.H = tL_starsGiftOption;
                    arrayList.add(K);
                    i2 = i4;
                } else {
                    i++;
                }
            }
            boolean z = t1bVar.X1;
            if (!z && i > 0) {
                String M0 = nd6.M0(z ? 2131747540 : 2131747531, null);
                boolean z2 = !t1bVar.X1;
                int i6 = q1b.b;
                ebc K2 = ebc.K(q1b.class);
                K2.d = -1;
                K2.m = M0;
                K2.f = z2;
                K2.r = true;
                arrayList.add(K2);
            }
        }
        arrayList.add(ebc.k(t1bVar.T1));
    }

    private final void h(Object obj, Object obj2) {
        x1b x1bVar = (x1b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        long j = x1bVar.S1;
        ds0 ds0Var = x1bVar.T1;
        arrayList.add(ebc.m(ds0Var));
        boolean z = x1bVar.Y1;
        if (z) {
            bq1.o(2131743835, null, arrayList);
        }
        ArrayList w = e0b.v(x1bVar.a, false).w();
        if (z) {
            if (w == null || w.isEmpty()) {
                arrayList.add(ebc.p(31));
                arrayList.add(ebc.p(31));
                arrayList.add(ebc.p(31));
            } else {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !x1bVar.a2 && z2) {
                            i2++;
                        } else {
                            arrayList.add(u1b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(ebc.k(ds0Var));
                    arrayList.add(ebc.u(nd6.M0(2131743835, null)));
                    int i5 = 0;
                    for (int i6 = 0; i6 < w.size(); i6++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i6);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(u1b.i(i6, i3, tL_starsTopupOption2));
                            i5++;
                            i3++;
                        }
                    }
                    if (i5 == 0) {
                        int i7 = 0;
                        while (i7 < w.size()) {
                            arrayList.add(u1b.i(i7, i3, (TL_stars.TL_starsTopupOption) w.get(i7)));
                            i7++;
                            i3++;
                        }
                        boolean z3 = x1bVar.a2;
                        if (!z3 && i2 > 0) {
                            String M0 = nd6.M0(z3 ? 2131747540 : 2131747531, null);
                            boolean z4 = !x1bVar.a2;
                            int i8 = q1b.b;
                            ebc K = ebc.K(q1b.class);
                            K.d = -1;
                            K.m = M0;
                            K.f = z4;
                            K.r = true;
                            arrayList.add(K);
                        }
                    } else {
                        x1bVar.a2 = true;
                    }
                } else if (i > 0) {
                    boolean z5 = x1bVar.a2;
                    if (!z5 && i2 > 0) {
                        String M02 = nd6.M0(z5 ? 2131747540 : 2131747531, null);
                        boolean z6 = !x1bVar.a2;
                        int i9 = q1b.b;
                        ebc K2 = ebc.K(q1b.class);
                        K2.d = -1;
                        K2.m = M02;
                        K2.f = z6;
                        K2.r = true;
                        arrayList.add(K2);
                    }
                } else {
                    int i10 = 0;
                    while (i10 < w.size()) {
                        arrayList.add(u1b.i(i10, i3, (TL_stars.TL_starsTopupOption) w.get(i10)));
                        i10++;
                        i3++;
                    }
                }
            }
        }
        arrayList.add(ebc.k(x1bVar.U1));
    }

    private final void i(Object obj, Object obj2) {
        y1b y1bVar = (y1b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        bq1.o(2131743835, null, arrayList);
        ArrayList w = e0b.v(y1bVar.a, false).w();
        if (w == null || w.isEmpty()) {
            arrayList.add(ebc.p(31));
            arrayList.add(ebc.p(31));
            arrayList.add(ebc.p(31));
            arrayList.add(ebc.p(31));
            arrayList.add(ebc.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < w.size(); i3++) {
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i3);
                if (!tL_starsTopupOption.extended || y1bVar.U1) {
                    arrayList.add(u1b.i(i3, i2, tL_starsTopupOption));
                    i2++;
                } else {
                    i++;
                }
            }
            boolean z = y1bVar.U1;
            if (!z && i > 0) {
                String M0 = nd6.M0(z ? 2131747540 : 2131747531, null);
                boolean z2 = !y1bVar.U1;
                int i4 = q1b.b;
                ebc K = ebc.K(q1b.class);
                K.d = -1;
                K.m = M0;
                K.f = z2;
                K.r = true;
                arrayList.add(K);
            }
        }
        arrayList.add(ebc.k(y1bVar.S1));
    }

    private final void j(Object obj, Object obj2) {
        int i;
        ArrayList arrayList;
        int i2;
        String str;
        e2b e2bVar = (e2b) this.b;
        ArrayList arrayList2 = (ArrayList) obj;
        boolean z = e2bVar.e;
        int i3 = e2bVar.d;
        long j = e2bVar.f;
        int i4 = e2bVar.c;
        if (j != 0) {
            ku0 g = ku0.g(i4);
            ArrayList arrayList3 = g.k(j).a[i3];
            int size = arrayList3.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                int i6 = b2b.b;
                ebc K = ebc.K(b2b.class);
                K.H = (TL_stars.StarsTransaction) obj3;
                K.r = true;
                arrayList2.add(K);
            }
            if (g.k(j).e[i3]) {
                return;
            }
            arrayList2.add(ebc.q(arrayList2.size(), 7));
            arrayList2.add(ebc.q(arrayList2.size(), 7));
            arrayList2.add(ebc.q(arrayList2.size(), 7));
            return;
        }
        e0b v = e0b.v(i4, z);
        ArrayList[] arrayListArr = v.q;
        if (z && r35.c(i4)) {
            if (e2bVar.n == null) {
                e2bVar.n = new l5c();
            }
            e2bVar.r = c.C(i4).x();
            ArrayList arrayList4 = arrayListArr[i3];
            l5c l5cVar = e2bVar.n;
            q35 q35Var = r35.b[i4];
            String x = c.C(i4).x();
            HashSet hashSet = l5cVar.a;
            HashSet hashSet2 = l5cVar.a;
            HashMap hashMap = l5cVar.b;
            hashSet.clear();
            hashMap.clear();
            if (x != null && !x.isEmpty()) {
                hashSet2.add(x);
            }
            hashMap.clear();
            l5cVar.b(4, new ArrayList(hashSet2));
            if (q35Var != null && q35Var.g == null && System.currentTimeMillis() - q35Var.e <= 600000 && i3 != 1) {
                TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                wallettransaction.id = "earnings:" + q35Var.b;
                wallettransaction.pending = true;
                wallettransaction.amount = q35Var.c;
                wallettransaction.date = q35Var.d;
                wallettransaction.peer = new i5c(x);
                arrayList2.add(k5c.i(wallettransaction, l5cVar));
            }
            HashSet e = r35.e(i4);
            int size2 = arrayList4.size();
            int i7 = 0;
            while (i7 < size2) {
                Object obj4 = arrayList4.get(i7);
                i7++;
                TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj4;
                String str2 = starsTransaction.id;
                if (str2 == null || ((!e.contains(str2) && (q35Var == null || !starsTransaction.id.equals(q35Var.g))) || starsTransaction.amount == null)) {
                    arrayList = arrayList4;
                    i2 = i3;
                    int i8 = b2b.b;
                    ebc K2 = ebc.K(b2b.class);
                    K2.H = starsTransaction;
                    K2.r = false;
                    arrayList2.add(K2);
                } else {
                    TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                    StringBuilder sb = new StringBuilder("earnings:");
                    if (q35Var != null) {
                        arrayList = arrayList4;
                        if (starsTransaction.id.equals(q35Var.g)) {
                            str = q35Var.b;
                            sb.append(str);
                            wallettransaction2.id = sb.toString();
                            wallettransaction2.pending = (starsTransaction.pending || starsTransaction.failed) ? false : true;
                            wallettransaction2.failed = starsTransaction.failed;
                            i2 = i3;
                            wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                            wallettransaction2.date = starsTransaction.date;
                            wallettransaction2.peer = new i5c(x);
                            arrayList2.add(k5c.i(wallettransaction2, l5cVar));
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
                    wallettransaction2.peer = new i5c(x);
                    arrayList2.add(k5c.i(wallettransaction2, l5cVar));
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
                int i10 = b2b.b;
                ebc K3 = ebc.K(b2b.class);
                K3.H = (TL_stars.StarsTransaction) obj5;
                K3.r = false;
                arrayList2.add(K3);
            }
        }
        if (v.u[i]) {
            return;
        }
        arrayList2.add(ebc.q(arrayList2.size(), 7));
        arrayList2.add(ebc.q(arrayList2.size(), 7));
        arrayList2.add(ebc.q(arrayList2.size(), 7));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02a8  */
    @Override // kfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        int i;
        Object[] objArr;
        int i2;
        uj9 uj9Var;
        byte b = this.a;
        int i3 = -1;
        byte b2 = 3;
        char c = 1;
        char c2 = 1;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ul8 ul8Var = (ul8) obj3;
                ArrayList arrayList = (ArrayList) obj;
                String M0 = nd6.M0(2131754237, null);
                ebc ebcVar = new ebc(2);
                ebcVar.m = M0;
                ebcVar.k = R.raw.bubble;
                arrayList.add(ebcVar);
                ebc i4 = ebc.i(1, nd6.M0(2131754238, null));
                i4.L(ul8Var.n);
                arrayList.add(i4);
                arrayList.add(ebc.B(2, null));
                if (ul8Var.n) {
                    bq1.o(2131746572, null, arrayList);
                    int[] a = xpa.a(new int[]{0, 10, 50, 100, op7.d3, op7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) ul8Var.getMessagesController().m4.P1.f());
                    pw7 pw7Var = new pw7((byte) 29);
                    wpa wpaVar = new wpa();
                    wpaVar.c = a;
                    wpaVar.d = (byte) 20;
                    wpaVar.e = pw7Var;
                    ul8Var.b.d((int) Utilities.k(ul8Var.r, 10000L, 0L), wpaVar, new nk7(ul8Var, (byte) 17));
                    arrayList.add(ebc.j(3, ul8Var.b));
                    arrayList.add(ebc.B(4, ul8Var.r > 0 ? ul8Var.a0() : null));
                    TLRPC.Chat N0 = ul8Var.getMessagesController().N0(Long.valueOf(ul8Var.a));
                    if (N0 != null && !TextUtils.isEmpty(de2.K(N0, false))) {
                        ul8Var.c.setLink(ul8Var.getMessagesController().N2 + "/" + de2.K(N0, false) + "?direct");
                        arrayList.add(ebc.u(nd6.M0(2131752327, null)));
                        arrayList.add(ebc.j(5, ul8Var.c));
                        break;
                    }
                }
                break;
            case 1:
                yl8 yl8Var = (yl8) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                ArrayList arrayList3 = yl8Var.e;
                ArrayList arrayList4 = yl8Var.n;
                if (yl8Var.d == null) {
                    arrayList2.add(ebc.q(-1, 7));
                    arrayList2.add(ebc.q(-2, 7));
                    arrayList2.add(ebc.q(-3, 7));
                    yl8Var.R = false;
                    break;
                } else {
                    boolean isEmpty = TextUtils.isEmpty(yl8Var.x);
                    if (isEmpty) {
                        if (!arrayList3.isEmpty()) {
                            arrayList2.add(ebc.r(nd6.M0(2131745418, null)));
                        }
                        int size = arrayList3.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj4 = arrayList3.get(i5);
                            i5++;
                            ebc ebcVar2 = new ebc(33);
                            ebcVar2.H = (s67) obj4;
                            arrayList2.add(ebcVar2);
                        }
                    } else {
                        if (!arrayList4.isEmpty()) {
                            arrayList2.add(ebc.r(nd6.M0(2131745419, null)));
                        }
                        int size2 = arrayList4.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj5 = arrayList4.get(i6);
                            i6++;
                            ebc ebcVar3 = new ebc(33);
                            ebcVar3.H = (s67) obj5;
                            arrayList2.add(ebcVar3);
                        }
                    }
                    if (yl8Var.w || ((yl8Var.N && !yl8Var.O) || (!isEmpty && !arrayList4.isEmpty() && !yl8Var.s))) {
                        arrayList2.add(ebc.q(yl8Var.M * 3, 7));
                        arrayList2.add(ebc.q((yl8Var.M * 3) + 1, 7));
                        arrayList2.add(ebc.q((yl8Var.M * 3) + 2, 7));
                    }
                    yl8Var.R = arrayList2.isEmpty();
                    break;
                }
                break;
            case 2:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj3;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                if (passkeys != null) {
                    privacySettingsActivity.e = passkeys.passkeys;
                    privacySettingsActivity.F0(true);
                    break;
                }
                break;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                RectF rectF = ProfileActivity.e7;
                g15 g15Var = profileActivity.V6;
                g15Var.a((Bitmap) obj2);
                ul0.c(g15Var, profileActivity.fragmentView);
                profileActivity.W6.d();
                break;
            case 4:
                qw8 qw8Var = (qw8) obj3;
                ArrayList arrayList5 = (ArrayList) obj;
                wqb wqbVar = qw8Var.c;
                xia xiaVar = qw8Var.a;
                vza vzaVar = qw8Var.e;
                if (vzaVar != null) {
                    if ((!vzaVar.e || vzaVar.g != 783) && vzaVar.l.size() <= 0) {
                        vza vzaVar2 = qw8Var.e;
                        if (vzaVar2.j && !vzaVar2.i) {
                        }
                    }
                    vza vzaVar3 = qw8Var.e;
                    int max = Math.max(1, (vzaVar3 == null || (i = vzaVar3.n) == 0) ? 3 : Math.min(3, i));
                    vza vzaVar4 = qw8Var.e;
                    if (vzaVar4 != null) {
                        ArrayList arrayList6 = vzaVar4.l;
                        int size3 = arrayList6.size();
                        int i7 = 3;
                        int i8 = 0;
                        while (i8 < size3) {
                            Object obj6 = arrayList6.get(i8);
                            i8++;
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj6;
                            boolean z = qw8Var.d;
                            int i9 = kz4.b;
                            ebc K = ebc.K(kz4.class);
                            K.v = 1;
                            K.A = 0;
                            K.H = savedStarGift;
                            K.r = true;
                            K.f = false;
                            K.s = z;
                            K.h = qw8Var.h && (qw8Var.e != xiaVar.d || savedStarGift.pinned_to_top);
                            arrayList5.add(K);
                            i7--;
                            if (i7 == 0) {
                                i7 = 3;
                            }
                        }
                        vza vzaVar5 = qw8Var.e;
                        if (vzaVar5.i || !vzaVar5.j) {
                            int i10 = 0;
                            while (true) {
                                if (i10 < (i7 <= 0 ? 3 : i7)) {
                                    i10++;
                                    ebc q = ebc.q(i10, 34);
                                    q.v = 1;
                                    arrayList5.add(q);
                                }
                            }
                        }
                    }
                    if (xiaVar.d == qw8Var.e) {
                        arrayList5.add(ebc.D(hm.L(20.0f)));
                        if (xiaVar.c == aec.h(qw8Var.b).e()) {
                            int i11 = brb.z6;
                            int v0 = brb.v0(i11, wqbVar);
                            String M02 = nd6.M0(2131746366, null);
                            int L = hm.L(24.0f);
                            int i12 = rw8.b;
                            ebc K2 = ebc.K(rw8.class);
                            K2.m = M02;
                            K2.A = 17;
                            K2.C = v0;
                            K2.B = 14.0f;
                            K2.i = L;
                            K2.k = 0;
                            K2.r = false;
                            K2.H = wqbVar;
                            K2.I = Integer.valueOf(i11);
                            arrayList5.add(K2);
                        }
                        arrayList5.add(ebc.D(hm.L(82.0f)));
                    } else if (!arrayList5.isEmpty()) {
                        arrayList5.add(ebc.D(hm.L(82.0f)));
                    }
                    if (!arrayList5.isEmpty()) {
                        arrayList5.add(0, ebc.D(hm.L(qw8Var.I ? 42.0f : 12.0f)));
                    }
                    if (qw8Var.f.getSpanCount() != max) {
                        hm.c3(new aw8(qw8Var, max, c == true ? 1 : 0));
                    }
                    xiaVar.p();
                    xiaVar.post(new uv8(xiaVar, (byte) 3));
                    break;
                }
                break;
            case 5:
                hy8 hy8Var = (hy8) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                if (!hy8Var.T && !hy8Var.S) {
                    hy8Var.H = bitmap;
                    hy8Var.n.invalidate();
                    hy8Var.d();
                    hy8Var.F.a(bitmap2);
                    hy8Var.h.post(new dy8(hy8Var, c2 == true ? 1 : 0));
                    break;
                } else {
                    bitmap.recycle();
                    bitmap2.recycle();
                    break;
                }
                break;
            case 6:
                f19 f19Var = (f19) obj3;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                ArrayList arrayList7 = f19Var.e;
                f19Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    f19Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        f19Var.b.serializeToStream(serializedData);
                        ye7.t1(f19Var.a).Y3.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        fd4.g(e, true);
                    }
                }
                f19Var.d = shareThemeBackdrops != null;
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
                ge9 ge9Var = (ge9) obj3;
                ArrayList arrayList9 = (ArrayList) obj;
                scc sccVar = ge9Var.f;
                he9 he9Var = ge9Var.w;
                ArrayList arrayList10 = he9Var.r1;
                jp0 jp0Var = ge9Var.h;
                if (jp0Var.getMeasuredHeight() <= 0) {
                    jp0Var.measure(View.MeasureSpec.makeMeasureSpec(hm.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(120.0f), TLObject.FLAG_31));
                }
                ebc D = ebc.D(jp0Var.getMeasuredHeight());
                D.d = -1;
                D.t = true;
                arrayList9.add(D);
                int measuredHeight = (int) ((jp0Var.getMeasuredHeight() / hm.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = ge9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || ge9Var.c != null || ge9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || ge9Var.c != null) {
                        Context context = ge9Var.getContext();
                        int i14 = brb.L6;
                        int i15 = he9.v1;
                        fh5 fh5Var = new fh5(context, i14, 21, 0, 0, false, false, he9Var.J0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = ge9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            fh5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = ge9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                fh5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        asb.h(brb.h5, he9Var.J0, fh5Var);
                        ebc k = ebc.k(fh5Var);
                        k.d = -2;
                        arrayList9.add(k);
                        measuredHeight += 40;
                    }
                    if (ge9Var.b != null) {
                        for (int i16 = 0; i16 < ge9Var.b.options.size(); i16++) {
                            ebc ebcVar4 = new ebc(30);
                            ebcVar4.m = ge9Var.b.options.get(i16).text;
                            ebcVar4.k = R.drawable.msg_arrowright;
                            ebcVar4.d = i16;
                            arrayList9.add(ebcVar4);
                            measuredHeight += 50;
                        }
                    } else if (ge9Var.c != null) {
                        for (int i17 = 0; i17 < ge9Var.c.options.size(); i17++) {
                            ebc ebcVar5 = new ebc(30);
                            ebcVar5.m = ge9Var.c.options.get(i17).text;
                            ebcVar5.k = R.drawable.msg_arrowright;
                            ebcVar5.d = i17;
                            arrayList9.add(ebcVar5);
                            measuredHeight += 50;
                        }
                    } else if (ge9Var.d != null) {
                        if (ge9Var.n == null) {
                            Context context2 = ge9Var.getContext();
                            int i18 = he9.v1;
                            fe9 fe9Var = new fe9(ge9Var, context2, he9Var.J0);
                            ge9Var.n = fe9Var;
                            fe9Var.setShowLimitWhenNear(100);
                        }
                        ge9Var.n.d.setHint(nd6.M0(ge9Var.d.optional ? 2131745931 : 2131745937, null));
                        ebc k2 = ebc.k(ge9Var.n);
                        k2.d = -3;
                        arrayList9.add(k2);
                        long j = he9Var.t1;
                        if (arrayList10 != null && !arrayList10.isEmpty()) {
                            arrayList9.add(ebc.C(nd6.M0(arrayList10.size() > 1 ? 2131745933 : 2131745936, null)));
                        } else if (fh3.D(j)) {
                            arrayList9.add(ebc.C(nd6.M0(2131745932, null)));
                        } else if (de2.V(ye7.t1(he9Var.a).N0(Long.valueOf(-j)))) {
                            arrayList9.add(ebc.C(nd6.M0(2131745935, null)));
                        } else {
                            arrayList9.add(ebc.C(nd6.M0(2131745934, null)));
                        }
                        if (ge9Var.r == null) {
                            c61 c61Var = new c61(he9Var.J0, ge9Var.getContext(), true);
                            ge9Var.s = c61Var;
                            c61Var.i(nd6.M0(2131745930, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(ge9Var.getContext());
                            ge9Var.r = frameLayout;
                            asb.h(brb.h5, he9Var.J0, frameLayout);
                            ge9Var.r.addView(ge9Var.s, dve.d(-1, 48.0f, op7.D1, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(ge9Var.getContext());
                            asb.h(brb.d7, he9Var.J0, view);
                            ge9Var.r.addView(view, dve.a(-1.0f, 1.0f / hm.p, 48));
                        }
                        ge9Var.s.setEnabled(ge9Var.d.optional || !TextUtils.isEmpty(ge9Var.n.getText()));
                        ge9Var.s.setOnClickListener(new uo8(ge9Var, (byte) 8));
                        ebc k3 = ebc.k(ge9Var.r);
                        k3.d = -4;
                        arrayList9.add(k3);
                        measuredHeight += op7.w1;
                    }
                    ((ebc) b10.g(1, arrayList9)).j = true;
                    if (he9Var.o1 && ge9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(ge9Var.getContext());
                        Drawable mutate = ge9Var.getContext().getResources().getDrawable(R.drawable.greydivider).mutate();
                        asb.x(frameLayout2, mutate, brb.b7, he9Var.J0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        asb.x(frameLayout2, colorDrawable, brb.a7, he9Var.J0, PorterDuff.Mode.SRC_IN);
                        go2 go2Var = new go2(colorDrawable, mutate, 0, 0);
                        go2Var.x = true;
                        frameLayout2.setBackground(go2Var);
                        n86 n86Var = new n86(ge9Var.getContext(), null);
                        n86Var.setTextSize(1, 14.0f);
                        n86Var.setText(hm.H2(nd6.M0(2131745928, null), he9Var.J0, null));
                        asb.X(n86Var, brb.A6, he9Var.J0);
                        n86Var.setGravity(17);
                        frameLayout2.addView(n86Var, dve.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        ebc k4 = ebc.k(frameLayout2);
                        k4.d = -3;
                        arrayList9.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (sccVar != null) {
                    int i19 = he9.v1;
                    if (he9Var.b.getMeasuredHeight() - hm.m < hm.L(measuredHeight)) {
                        sccVar.f3.j1(false);
                        break;
                    } else {
                        Collections.reverse(arrayList9);
                        sccVar.f3.j1(true);
                        break;
                    }
                }
                break;
            case 8:
                hg9 hg9Var = (hg9) obj3;
                ArrayList arrayList11 = (ArrayList) obj;
                yf9 yf9Var = hg9Var.e;
                ArrayList arrayList12 = yf9Var.e;
                int size5 = arrayList12.size();
                int i20 = 0;
                while (i20 < size5) {
                    Object obj8 = arrayList12.get(i20);
                    i20++;
                    arrayList11.add(kz4.i(0, (TL_stars.TL_starGiftUnique) obj8, false, false, false, true, false));
                }
                if (yf9Var.z || !yf9Var.A) {
                    ebc q2 = ebc.q(-1, 34);
                    q2.v = 1;
                    arrayList11.add(q2);
                    ebc q3 = ebc.q(-2, 34);
                    q3.v = 1;
                    arrayList11.add(q3);
                    ebc q4 = ebc.q(-3, 34);
                    q4.v = 1;
                    arrayList11.add(q4);
                    if (yf9Var.e.isEmpty()) {
                        ebc q5 = ebc.q(-4, 34);
                        q5.v = 1;
                        arrayList11.add(q5);
                        ebc q6 = ebc.q(-5, 34);
                        q6.v = 1;
                        arrayList11.add(q6);
                        ebc q7 = ebc.q(-6, 34);
                        q7.v = 1;
                        arrayList11.add(q7);
                        ebc q8 = ebc.q(-7, 34);
                        q8.v = 1;
                        arrayList11.add(q8);
                        ebc q9 = ebc.q(-8, 34);
                        q9.v = 1;
                        arrayList11.add(q9);
                        ebc q10 = ebc.q(-9, 34);
                        q10.v = 1;
                        arrayList11.add(q10);
                        ebc q11 = ebc.q(-10, 34);
                        q11.v = 1;
                        arrayList11.add(q11);
                        ebc q12 = ebc.q(-11, 34);
                        q12.v = 1;
                        arrayList11.add(q12);
                        ebc q13 = ebc.q(-12, 34);
                        q13.v = 1;
                        arrayList11.add(q13);
                        ebc q14 = ebc.q(-13, 34);
                        q14.v = 1;
                        arrayList11.add(q14);
                        ebc q15 = ebc.q(-14, 34);
                        q15.v = 1;
                        arrayList11.add(q15);
                        ebc q16 = ebc.q(-15, 34);
                        q16.v = 1;
                        arrayList11.add(q16);
                    }
                }
                hg9Var.t0(arrayList11.isEmpty() && !yf9Var.z);
                break;
            case 9:
                gg9 gg9Var = (gg9) obj3;
                ArrayList arrayList13 = (ArrayList) obj;
                fg9 fg9Var = gg9Var.T1;
                if (fg9Var != null) {
                    vza vzaVar6 = fg9Var.b;
                    yf9 yf9Var2 = fg9Var.c;
                    if (vzaVar6 != null && yf9Var2 != null) {
                        int currentTime = ConnectionsManager.getInstance(gg9Var.a).getCurrentTime();
                        arrayList13.add(ebc.t(-1, nd6.M0(2131749684, null)));
                        ArrayList arrayList14 = vzaVar6.l;
                        int size6 = arrayList14.size();
                        int i21 = 0;
                        int i22 = 0;
                        boolean z2 = true;
                        while (i22 < size6) {
                            Object obj9 = arrayList14.get(i22);
                            i22++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj9;
                            boolean z3 = z2;
                            if (gg9Var.b2.contains(Long.valueOf(savedStarGift2.gift.id)) || nv7.n(savedStarGift2.gift)) {
                                z2 = z3;
                            } else {
                                boolean z4 = savedStarGift2.can_craft_at <= currentTime;
                                ebc i23 = kz4.i(0, savedStarGift2.gift, false, true, false, false, true);
                                i23.g = z4;
                                arrayList13.add(i23);
                                i21++;
                                z2 = false;
                            }
                        }
                        boolean z5 = z2;
                        if (vzaVar6.i || !vzaVar6.j) {
                            int i24 = i21 % 3;
                            int i25 = 6 - i24;
                            for (int i26 = 0; i26 < i25; i26++) {
                                ebc q17 = ebc.q((i26 - i24) + 1, 35);
                                q17.v = 1;
                                arrayList13.add(q17);
                            }
                        } else if (z5) {
                            arrayList13.add(ebc.g(nd6.M0(2131749683, null)));
                        }
                        if (yf9Var2.f > 0 || gg9Var.e2) {
                            gg9Var.e2 = true;
                            String M03 = nd6.M0(2131749686, null);
                            ebc ebcVar6 = new ebc(42);
                            ebcVar6.d = -2;
                            ebcVar6.p = M03;
                            arrayList13.add(ebcVar6);
                            HorizontalScrollView horizontalScrollView = gg9Var.U1;
                            if (horizontalScrollView != null) {
                                arrayList13.add(ebc.j(-3, horizontalScrollView));
                            }
                            ArrayList arrayList15 = yf9Var2.e;
                            int size7 = arrayList15.size();
                            int i27 = 0;
                            while (i27 < size7) {
                                Object obj10 = arrayList15.get(i27);
                                i27++;
                                arrayList13.add(kz4.i(0, (TL_stars.TL_starGiftUnique) obj10, false, true, false, true, true));
                            }
                            if (yf9Var2.z || !yf9Var2.A) {
                                ebc q18 = ebc.q(10, 35);
                                q18.v = 1;
                                arrayList13.add(q18);
                                ebc q19 = ebc.q(11, 35);
                                q19.v = 1;
                                arrayList13.add(q19);
                                ebc q20 = ebc.q(12, 35);
                                q20.v = 1;
                                arrayList13.add(q20);
                                ebc q21 = ebc.q(13, 35);
                                q21.v = 1;
                                arrayList13.add(q21);
                                ebc q22 = ebc.q(14, 35);
                                q22.v = 1;
                                arrayList13.add(q22);
                                ebc q23 = ebc.q(15, 35);
                                q23.v = 1;
                                arrayList13.add(q23);
                                break;
                            }
                        }
                    }
                }
                break;
            case 10:
                ((ArrayList) obj).add(ebc.k(((kh9) obj3).S1));
                break;
            case 11:
                oh9 oh9Var = (oh9) obj3;
                ArrayList arrayList16 = (ArrayList) obj;
                arrayList16.add(ebc.j(1, oh9Var.V1));
                arrayList16.add(ebc.j(3, oh9Var.Y1));
                if (oh9Var.d2 != null) {
                    arrayList16.add(ebc.j(2, oh9Var.W1));
                    break;
                }
                break;
            case 12:
                hl9.M3((hl9[]) obj3, (ArrayList) obj, (ncc) obj2);
                break;
            case 13:
                hl9 hl9Var = (hl9) obj3;
                ((Integer) obj).getClass();
                ArrayList arrayList17 = (ArrayList) obj2;
                ArrayList arrayList18 = hl9Var.t3;
                ArrayList arrayList19 = new ArrayList(arrayList17.size());
                int size8 = arrayList17.size();
                int i28 = 0;
                while (i28 < size8) {
                    Object obj11 = arrayList17.get(i28);
                    i28++;
                    Object obj12 = ((ebc) obj11).H;
                    if (obj12 instanceof ml0) {
                        arrayList19.add((ml0) obj12);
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
                        ml0 ml0Var = (ml0) obj13;
                        int indexOf = arrayList18.indexOf(ml0Var);
                        if (indexOf < 0) {
                            break;
                        } else {
                            int i32 = indexOf + 1;
                            if (hl9.v3(ml0Var) && !((TL_iv.pageBlockDetails) ml0Var.b).open) {
                                int O3 = hl9Var.O3(indexOf);
                                i32 = O3 >= arrayList18.size() ? arrayList18.size() : O3 + 1;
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
                                uj9 uj9Var2 = hl9Var.R3;
                                if (uj9Var2 != null) {
                                    uj9Var2.d();
                                }
                                for (int i35 = 0; i35 < arrayList21.size(); i35++) {
                                    arrayList18.set(i29 + i35, (ml0) arrayList21.get(i35));
                                }
                                ml0 ml0Var2 = hl9Var.a4;
                                ArrayList arrayList22 = hl9.A4;
                                if (ml0Var2 != null) {
                                    ArrayList arrayList23 = ml0Var2.k;
                                    int indexOf2 = arrayList18.indexOf(ml0Var2);
                                    if (indexOf2 >= 0) {
                                        ArrayList arrayList24 = indexOf2 > 0 ? ((ml0) arrayList18.get(indexOf2 - 1)).k : arrayList22;
                                        int i36 = indexOf2 + 1;
                                        if (i36 < arrayList18.size()) {
                                            arrayList22 = ((ml0) arrayList18.get(i36)).k;
                                        }
                                        if (arrayList24.size() < arrayList22.size()) {
                                            arrayList24 = arrayList22;
                                        }
                                        if (!arrayList23.equals(arrayList24)) {
                                            arrayList23.clear();
                                            arrayList23.addAll(arrayList24);
                                            objArr = true;
                                            boolean v2 = hl9Var.v2();
                                            i2 = 0;
                                            while (i2 < arrayList18.size()) {
                                                ml0 ml0Var3 = (ml0) arrayList18.get(i2);
                                                if (!ml0Var3.i && !hl9.v3(ml0Var3)) {
                                                    ml0 ml0Var4 = i2 > 0 ? (ml0) arrayList18.get(i2 - 1) : null;
                                                    int max2 = ml0Var4 != null ? Math.max(0, ml0Var4.c) : 0;
                                                    if (hl9.C3(ml0Var3.b)) {
                                                        ml0Var3.c = max2;
                                                        if (max2 > 0) {
                                                            ml0Var3.d = ml0Var4.d > 0 ? 1 : 0;
                                                            ml0Var3.e = false;
                                                            ml0Var3.f = false;
                                                        }
                                                    } else {
                                                        int i37 = ml0Var3.c;
                                                        max2++;
                                                        if (i37 > max2) {
                                                            ml0Var3.c = max2;
                                                        } else {
                                                            max2 = i37;
                                                        }
                                                    }
                                                    if (max2 <= 0) {
                                                        ml0Var3.c = 0;
                                                        ml0Var3.d = 0;
                                                        ml0Var3.e = false;
                                                        ml0Var3.f = false;
                                                    }
                                                }
                                                i2++;
                                            }
                                            hl9Var.v4();
                                            hl9Var.X1();
                                            if (!objArr == true || v2) {
                                                hl9Var.g3.O(true);
                                                hl9Var.B4();
                                            } else {
                                                hl9Var.B4();
                                            }
                                            uj9Var = hl9Var.R3;
                                            if (uj9Var == null) {
                                                uj9Var.h();
                                                break;
                                            }
                                        }
                                    }
                                }
                                objArr = false;
                                boolean v22 = hl9Var.v2();
                                i2 = 0;
                                while (i2 < arrayList18.size()) {
                                }
                                hl9Var.v4();
                                hl9Var.X1();
                                if (objArr == true) {
                                }
                                hl9Var.g3.O(true);
                                hl9Var.B4();
                                uj9Var = hl9Var.R3;
                                if (uj9Var == null) {
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 14:
                ex9 ex9Var = (ex9) obj3;
                ex9Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                ex9Var.e = paint;
                Bitmap bitmap3 = ex9Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                ex9Var.d = bitmapShader;
                paint.setShader(bitmapShader);
                ex9Var.f = new Matrix();
                g15 g15Var2 = ex9Var.h;
                g15Var2.a((Bitmap) obj2);
                ul0.c(g15Var2, ex9Var.s);
                ViewGroup viewGroup = ex9Var.E;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    break;
                }
                break;
            case 15:
                ((ArrayList) obj).add(ebc.k(((qf5) obj3).T1));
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
                jaa jaaVar = (jaa) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    jaaVar.getMessagesController().Z3(updates, false);
                    break;
                }
                break;
            case 21:
                ((mea) obj3).b0((ArrayList) obj);
                break;
            case 22:
                nta ntaVar = (nta) obj3;
                ArrayList arrayList25 = (ArrayList) obj;
                LinearLayout linearLayout = ntaVar.T1;
                if (linearLayout != null) {
                    arrayList25.add(ebc.k(linearLayout));
                }
                LinearLayout linearLayout2 = ntaVar.U1;
                if (linearLayout2 != null) {
                    arrayList25.add(ebc.k(linearLayout2));
                    break;
                }
                break;
            case 23:
                f(obj, obj2);
                break;
            case 24:
                ((h2b) obj3).F0((ArrayList) obj, (ncc) obj2);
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
                p7b p7bVar = (p7b) obj3;
                CharSequence charSequence = (CharSequence) obj;
                p7bVar.q1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = iu6.b0(p7bVar.M1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(aec.t0).sendRequest(tL_stickers_renameStickerSet, new uh1((rfc) obj2, b2));
                break;
        }
    }
}
