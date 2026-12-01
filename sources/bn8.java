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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bn8 implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bn8(Object obj, byte b) {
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
        ul9 ul9Var;
        hn9 hn9Var = (hn9) this.b;
        ((Integer) obj).getClass();
        ArrayList arrayList = (ArrayList) obj2;
        ArrayList arrayList2 = hn9Var.t3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj3 = arrayList.get(i2);
            i2++;
            Object obj4 = ((fdc) obj3).H;
            if (obj4 instanceof xk0) {
                arrayList3.add((xk0) obj4);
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
                xk0 xk0Var = (xk0) obj5;
                int indexOf = arrayList2.indexOf(xk0Var);
                if (indexOf < 0) {
                    return;
                }
                int i7 = indexOf + 1;
                if (hn9.z3(xk0Var) && !((TL_iv.pageBlockDetails) xk0Var.b).open) {
                    int S3 = hn9Var.S3(indexOf);
                    i7 = S3 >= arrayList2.size() ? arrayList2.size() : S3 + 1;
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
                        ul9 ul9Var2 = hn9Var.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.d();
                        }
                        for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                            arrayList2.set(i3 + i10, (xk0) arrayList5.get(i10));
                        }
                        xk0 xk0Var2 = hn9Var.a4;
                        ArrayList arrayList6 = hn9.A4;
                        if (xk0Var2 != null) {
                            ArrayList arrayList7 = xk0Var2.k;
                            int indexOf2 = arrayList2.indexOf(xk0Var2);
                            if (indexOf2 >= 0) {
                                ArrayList arrayList8 = indexOf2 > 0 ? ((xk0) arrayList2.get(indexOf2 - 1)).k : arrayList6;
                                int i11 = indexOf2 + 1;
                                if (i11 < arrayList2.size()) {
                                    arrayList6 = ((xk0) arrayList2.get(i11)).k;
                                }
                                if (arrayList8.size() < arrayList6.size()) {
                                    arrayList8 = arrayList6;
                                }
                                if (!arrayList7.equals(arrayList8)) {
                                    arrayList7.clear();
                                    arrayList7.addAll(arrayList8);
                                    z = true;
                                    boolean z2 = hn9Var.z2();
                                    i = 0;
                                    while (i < arrayList2.size()) {
                                        xk0 xk0Var3 = (xk0) arrayList2.get(i);
                                        if (!xk0Var3.i && !hn9.z3(xk0Var3)) {
                                            xk0 xk0Var4 = i > 0 ? (xk0) arrayList2.get(i - 1) : null;
                                            int max = xk0Var4 != null ? Math.max(0, xk0Var4.c) : 0;
                                            if (hn9.G3(xk0Var3.b)) {
                                                xk0Var3.c = max;
                                                if (max > 0) {
                                                    xk0Var3.d = xk0Var4.d > 0 ? 1 : 0;
                                                    xk0Var3.e = false;
                                                    xk0Var3.f = false;
                                                }
                                            } else {
                                                int i12 = xk0Var3.c;
                                                max++;
                                                if (i12 > max) {
                                                    xk0Var3.c = max;
                                                } else {
                                                    max = i12;
                                                }
                                            }
                                            if (max <= 0) {
                                                xk0Var3.c = 0;
                                                xk0Var3.d = 0;
                                                xk0Var3.e = false;
                                                xk0Var3.f = false;
                                            }
                                        }
                                        i++;
                                    }
                                    hn9Var.z4();
                                    hn9Var.b2();
                                    if (!z || z2) {
                                        hn9Var.g3.O(true);
                                        hn9Var.F4();
                                    } else {
                                        hn9Var.F4();
                                    }
                                    ul9Var = hn9Var.R3;
                                    if (ul9Var == null) {
                                        ul9Var.h();
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        z = false;
                        boolean z22 = hn9Var.z2();
                        i = 0;
                        while (i < arrayList2.size()) {
                        }
                        hn9Var.z4();
                        hn9Var.b2();
                        if (z) {
                        }
                        hn9Var.g3.O(true);
                        hn9Var.F4();
                        ul9Var = hn9Var.R3;
                        if (ul9Var == null) {
                        }
                    }
                }
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        w6a w6aVar = (w6a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        v6a v6aVar = w6aVar.X1;
        v6a v6aVar2 = w6aVar.W1;
        TLRPC.User user = w6aVar.P1;
        v6a v6aVar3 = w6aVar.V1;
        if (v6aVar3 != null) {
            ArrayList arrayList2 = v6aVar3.d;
            if (v6aVar2 != null) {
                ArrayList arrayList3 = v6aVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(bgc.h(w6aVar.a).e()));
                arrayList.add(fdc.F(3, gl.M(64.0f)));
                int i = 29;
                if (v6aVar != null && !TextUtils.isEmpty(v6aVar.c.q)) {
                    ArrayList arrayList4 = v6aVar.d;
                    int size = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList4.get(i2);
                        i2++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(bh3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(bh3.d(tLObject)));
                            fdc x = fdc.x(tLObject);
                            x.M(bh3.d(tLObject) == bh3.d(w6aVar.R1));
                            arrayList.add(x);
                        }
                    }
                    if (v6aVar.f) {
                        arrayList.add(fdc.p(29));
                        arrayList.add(fdc.p(29));
                        arrayList.add(fdc.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(fdc.k(w6aVar.U1));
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
                        if (bh3.d((TLObject) obj4) == bh3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(bh3.d(user)))) {
                                arrayList.add(fdc.s(ve6.M0(ae2.V(w6aVar.O1) ? 2131752483 : 2131749245, null)));
                                hashSet.add(Long.valueOf(bh3.d(user)));
                                fdc x2 = fdc.x(user);
                                x2.M(bh3.d(user) == bh3.d(w6aVar.R1));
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
                    if (!hashSet.contains(Long.valueOf(bh3.d(tLObject2)))) {
                        if (z) {
                            arrayList.add(fdc.s(ve6.M0(ae2.V(w6aVar.O1) ? 2131752483 : 2131749245, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(bh3.d(tLObject2)));
                        fdc x3 = fdc.x(tLObject2);
                        x3.M(bh3.d(tLObject2) == bh3.d(w6aVar.R1));
                        arrayList.add(x3);
                    }
                    i = i5;
                }
                int i6 = i;
                if (v6aVar3.f) {
                    arrayList.add(fdc.p(i6));
                    arrayList.add(fdc.p(i6));
                    arrayList.add(fdc.p(i6));
                }
                if (user == null || hashSet.contains(Long.valueOf(bh3.d(user)))) {
                    z2 = true;
                } else {
                    arrayList.add(fdc.s(ve6.M0(ae2.V(w6aVar.O1) ? 2131752246 : 2131749174, null)));
                    hashSet.add(Long.valueOf(bh3.d(user)));
                    fdc x4 = fdc.x(user);
                    x4.M(bh3.d(user) == bh3.d(w6aVar.R1));
                    arrayList.add(x4);
                    z2 = false;
                }
                int size4 = arrayList3.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj6 = arrayList3.get(i7);
                    i7++;
                    TLObject tLObject3 = (TLObject) obj6;
                    if (!hashSet.contains(Long.valueOf(bh3.d(tLObject3)))) {
                        if (z2) {
                            arrayList.add(fdc.s(ve6.M0(ae2.V(w6aVar.O1) ? 2131752246 : 2131749174, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(bh3.d(tLObject3)));
                        fdc x5 = fdc.x(tLObject3);
                        x5.M(bh3.d(tLObject3) == bh3.d(w6aVar.R1));
                        arrayList.add(x5);
                    }
                }
                if (arrayList3.isEmpty() || !v6aVar2.f) {
                    return;
                }
                arrayList.add(fdc.p(i6));
                arrayList.add(fdc.p(i6));
                arrayList.add(fdc.p(i6));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        v6a v6aVar = (v6a) this.b;
        ArrayList arrayList = v6aVar.e;
        TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = v6aVar.a;
        ArrayList arrayList2 = v6aVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (v6aVar.r) {
                arrayList2.clear();
                v6aVar.r = false;
            }
            v6aVar.h = true;
            v6aVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        fg7.s1(i).j4(channels_channelparticipants.users, false);
        fg7.s1(i).c4(channels_channelparticipants.chats, false);
        if (v6aVar.r) {
            arrayList2.clear();
            v6aVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = channels_channelparticipants.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject b2 = fg7.s1(i).b2(bh3.n(channelParticipant.peer));
            if (b2 != null) {
                arrayList2.add(b2);
            }
        }
        if (channels_channelparticipants.participants.size() < 30) {
            v6aVar.h = true;
        }
        v6aVar.f = false;
        int size3 = arrayList.size();
        while (i2 < size3) {
            Object obj4 = arrayList.get(i2);
            i2++;
            ((Runnable) obj4).run();
        }
    }

    private final void e(Object obj, Object obj2) {
        c7a c7aVar = (c7a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        z1b z1bVar = c7aVar.P1;
        if (z1bVar == null) {
            return;
        }
        ArrayList arrayList2 = z1bVar.l;
        arrayList.add(fdc.E(gl.M(16.0f)));
        if (z1bVar.i && arrayList2.isEmpty()) {
            fdc q = fdc.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            fdc q2 = fdc.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            fdc q3 = fdc.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            fdc q4 = fdc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            fdc q5 = fdc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            fdc q6 = fdc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            fdc q7 = fdc.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            fdc q8 = fdc.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            fdc q9 = fdc.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(c7aVar.O1))) {
                    int i4 = g05.b;
                    fdc L = fdc.L(g05.class);
                    L.v = 1;
                    L.A = 0;
                    L.H = savedStarGift;
                    L.r = true;
                    L.f = true;
                    L.s = false;
                    HashSet hashSet = c7aVar.Q1;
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
            if (z1bVar.i || !z1bVar.j) {
                while (true) {
                    if (i >= (i2 <= 0 ? 3 : i2)) {
                        break;
                    }
                    i++;
                    fdc q10 = fdc.q(i, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(fdc.E(gl.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        TL_stories.StoryItem storyItem;
        f7a f7aVar = (f7a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        int i = f7aVar.S1;
        wab wabVar = f7aVar.Q1;
        if (wabVar == null) {
            return;
        }
        arrayList.add(fdc.E(gl.M(16.0f)));
        ArrayList arrayList2 = wabVar.i;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = i;
        int i4 = 0;
        while (i4 < size) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            a87 a87Var = (a87) obj3;
            int i5 = scb.c;
            fdc L = fdc.L(scb.class);
            L.v = 1;
            L.A = 0;
            L.H = a87Var;
            L.C = (a87Var == null || (storyItem = a87Var.l) == null) ? -1L : storyItem.id;
            L.f = true;
            L.w = i;
            L.M(f7aVar.R1.containsKey(Integer.valueOf(a87Var.e1())));
            L.v = 1;
            arrayList.add(L);
            i3--;
            if (i3 == 0) {
                i3 = i;
            }
        }
        if (wabVar.k() || !wabVar.r) {
            while (true) {
                if (i2 >= (i3 <= 0 ? i : i3)) {
                    break;
                }
                i2++;
                fdc q = fdc.q(i2, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(fdc.E(gl.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        ewa ewaVar = (ewa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = ewaVar.U1;
        boolean z = ewaVar.l2;
        qe0 qe0Var = ewaVar.X1;
        ArrayList arrayList3 = ewaVar.S1;
        ArrayList arrayList4 = ewaVar.R1;
        qe0 qe0Var2 = ewaVar.W1;
        qe0 qe0Var3 = ewaVar.V1;
        ArrayList arrayList5 = ewaVar.T1;
        if (arrayList5 == null || arrayList4 == null || arrayList3 == null) {
            return;
        }
        arrayList.add(fdc.E(gl.M(315.0f)));
        int i = 0;
        qe0Var3.a = 0;
        qe0Var3.b();
        qe0Var2.a = 0;
        qe0Var2.b();
        qe0Var.a = 0;
        qe0Var.b();
        int i2 = ewaVar.a2.s;
        if (i2 == 0) {
            arrayList.add(fdc.g(gl.T2(ve6.H(',', z ? "GiftPreviewCountModelsCrafting" : "GiftPreviewCountModels", arrayList5.size()))));
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList5.get(i3);
                i3++;
                arrayList.add(bwa.i(i2, new awa((TL_stars.starGiftAttributeBackdrop) qe0Var3.b(), (TL_stars.starGiftAttributePattern) qe0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(fdc.g(gl.T2(ve6.H(',', z ? "GiftPreviewCountModelsCrafting2" : "GiftPreviewCountModels", arrayList5.size()))));
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                arrayList.add(bwa.i(i2, new awa((TL_stars.starGiftAttributeBackdrop) qe0Var3.b(), (TL_stars.starGiftAttributePattern) qe0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
            }
            return;
        }
        if (i2 == 1) {
            arrayList.add(fdc.g(gl.T2(ve6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj5 = arrayList4.get(i);
                i++;
                arrayList.add(bwa.i(i2, new awa((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) qe0Var2.b(), (TL_stars.starGiftAttributeModel) qe0Var.b())));
            }
            return;
        }
        if (i2 == 2) {
            arrayList.add(fdc.g(gl.T2(ve6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj6 = arrayList3.get(i);
                i++;
                arrayList.add(bwa.i(i2, new awa((TL_stars.starGiftAttributeBackdrop) qe0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) qe0Var.b())));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        x3b x3bVar = (x3b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(fdc.k(x3bVar.O1));
        arrayList.add(fdc.v(ve6.M0(2131743859, null)));
        ArrayList r = i2b.v(x3bVar.a, false).r();
        if (r == null || r.isEmpty()) {
            arrayList.add(fdc.p(31));
            arrayList.add(fdc.p(31));
            arrayList.add(fdc.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < r.size(); i3++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i3);
                if (x3bVar.T1 || !tL_starsGiftOption.extended) {
                    int i4 = i2 + 1;
                    int i5 = y3b.b;
                    fdc L = fdc.L(y3b.class);
                    L.d = i3;
                    L.A = i2;
                    long j = tL_starsGiftOption.stars;
                    L.C = j;
                    L.m = ve6.H(' ', "StarsCount", (int) j);
                    L.n = tL_starsGiftOption.loadingStorePrice ? null : ni0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    L.H = tL_starsGiftOption;
                    arrayList.add(L);
                    i2 = i4;
                } else {
                    i++;
                }
            }
            boolean z = x3bVar.T1;
            if (!z && i > 0) {
                String M0 = ve6.M0(z ? 2131747564 : 2131747555, null);
                boolean z2 = !x3bVar.T1;
                int i6 = u3b.b;
                fdc L2 = fdc.L(u3b.class);
                L2.d = -1;
                L2.m = M0;
                L2.f = z2;
                L2.r = true;
                arrayList.add(L2);
            }
        }
        arrayList.add(fdc.k(x3bVar.P1));
    }

    private final void i(Object obj, Object obj2) {
        b4b b4bVar = (b4b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        long j = b4bVar.O1;
        or0 or0Var = b4bVar.P1;
        arrayList.add(fdc.m(or0Var));
        boolean z = b4bVar.U1;
        if (z) {
            pp1.o(2131743859, null, arrayList);
        }
        ArrayList w = i2b.v(b4bVar.a, false).w();
        if (z) {
            if (w == null || w.isEmpty()) {
                arrayList.add(fdc.p(31));
                arrayList.add(fdc.p(31));
                arrayList.add(fdc.p(31));
            } else {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !b4bVar.W1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(y3b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(fdc.k(or0Var));
                    arrayList.add(fdc.v(ve6.M0(2131743859, null)));
                    int i5 = 0;
                    for (int i6 = 0; i6 < w.size(); i6++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i6);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(y3b.i(i6, i3, tL_starsTopupOption2));
                            i5++;
                            i3++;
                        }
                    }
                    if (i5 == 0) {
                        int i7 = 0;
                        while (i7 < w.size()) {
                            arrayList.add(y3b.i(i7, i3, (TL_stars.TL_starsTopupOption) w.get(i7)));
                            i7++;
                            i3++;
                        }
                        boolean z3 = b4bVar.W1;
                        if (!z3 && i2 > 0) {
                            String M0 = ve6.M0(z3 ? 2131747564 : 2131747555, null);
                            boolean z4 = !b4bVar.W1;
                            int i8 = u3b.b;
                            fdc L = fdc.L(u3b.class);
                            L.d = -1;
                            L.m = M0;
                            L.f = z4;
                            L.r = true;
                            arrayList.add(L);
                        }
                    } else {
                        b4bVar.W1 = true;
                    }
                } else if (i > 0) {
                    boolean z5 = b4bVar.W1;
                    if (!z5 && i2 > 0) {
                        String M02 = ve6.M0(z5 ? 2131747564 : 2131747555, null);
                        boolean z6 = !b4bVar.W1;
                        int i9 = u3b.b;
                        fdc L2 = fdc.L(u3b.class);
                        L2.d = -1;
                        L2.m = M02;
                        L2.f = z6;
                        L2.r = true;
                        arrayList.add(L2);
                    }
                } else {
                    int i10 = 0;
                    while (i10 < w.size()) {
                        arrayList.add(y3b.i(i10, i3, (TL_stars.TL_starsTopupOption) w.get(i10)));
                        i10++;
                        i3++;
                    }
                }
            }
        }
        arrayList.add(fdc.k(b4bVar.Q1));
    }

    private final void j(Object obj, Object obj2) {
        c4b c4bVar = (c4b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        pp1.o(2131743859, null, arrayList);
        ArrayList w = i2b.v(c4bVar.a, false).w();
        if (w == null || w.isEmpty()) {
            arrayList.add(fdc.p(31));
            arrayList.add(fdc.p(31));
            arrayList.add(fdc.p(31));
            arrayList.add(fdc.p(31));
            arrayList.add(fdc.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < w.size(); i3++) {
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i3);
                if (!tL_starsTopupOption.extended || c4bVar.Q1) {
                    arrayList.add(y3b.i(i3, i2, tL_starsTopupOption));
                    i2++;
                } else {
                    i++;
                }
            }
            boolean z = c4bVar.Q1;
            if (!z && i > 0) {
                String M0 = ve6.M0(z ? 2131747564 : 2131747555, null);
                boolean z2 = !c4bVar.Q1;
                int i4 = u3b.b;
                fdc L = fdc.L(u3b.class);
                L.d = -1;
                L.m = M0;
                L.f = z2;
                L.r = true;
                arrayList.add(L);
            }
        }
        arrayList.add(fdc.k(c4bVar.O1));
    }

    @Override // lhc
    public final void a(Object obj, Object obj2) {
        int i;
        ArrayList arrayList;
        HashSet hashSet;
        int i2;
        String str;
        byte b = this.a;
        char c = 3;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((y0) obj3).a((TL_stats.TL_statsPollStats) obj);
                break;
            case 1:
                yn8 yn8Var = (yn8) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                String M0 = ve6.M0(2131754261, null);
                fdc fdcVar = new fdc(2);
                fdcVar.m = M0;
                fdcVar.k = R.raw.bubble;
                arrayList2.add(fdcVar);
                fdc i3 = fdc.i(1, ve6.M0(2131754262, null));
                i3.M(yn8Var.n);
                arrayList2.add(i3);
                arrayList2.add(fdc.C(2, null));
                if (yn8Var.n) {
                    pp1.o(2131746596, null, arrayList2);
                    int[] a = asa.a(new int[]{0, 10, 50, 100, nr7.d3, nr7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) yn8Var.getMessagesController().l4.Q1.f());
                    ze8 ze8Var = new ze8((byte) 4);
                    zra zraVar = new zra();
                    zraVar.c = a;
                    zraVar.d = (byte) 20;
                    zraVar.e = ze8Var;
                    yn8Var.b.d((int) Utilities.k(yn8Var.r, 10000L, 0L), zraVar, new vl7(yn8Var, (byte) 17));
                    arrayList2.add(fdc.j(3, yn8Var.b));
                    arrayList2.add(fdc.C(4, yn8Var.r > 0 ? yn8Var.Z() : null));
                    TLRPC.Chat M02 = yn8Var.getMessagesController().M0(Long.valueOf(yn8Var.a));
                    if (M02 != null && !TextUtils.isEmpty(ae2.K(M02, false))) {
                        yn8Var.c.setLink(yn8Var.getMessagesController().N2 + "/" + ae2.K(M02, false) + "?direct");
                        arrayList2.add(fdc.v(ve6.M0(2131752351, null)));
                        arrayList2.add(fdc.j(5, yn8Var.c));
                        break;
                    }
                }
                break;
            case 2:
                co8 co8Var = (co8) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                ArrayList arrayList4 = co8Var.e;
                ArrayList arrayList5 = co8Var.n;
                if (co8Var.d == null) {
                    arrayList3.add(fdc.q(-1, 7));
                    arrayList3.add(fdc.q(-2, 7));
                    arrayList3.add(fdc.q(-3, 7));
                    co8Var.R = false;
                    break;
                } else {
                    boolean isEmpty = TextUtils.isEmpty(co8Var.x);
                    if (isEmpty) {
                        if (!arrayList4.isEmpty()) {
                            arrayList3.add(fdc.s(ve6.M0(2131745442, null)));
                        }
                        int size = arrayList4.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj4 = arrayList4.get(i4);
                            i4++;
                            fdc fdcVar2 = new fdc(33);
                            fdcVar2.H = (a87) obj4;
                            arrayList3.add(fdcVar2);
                        }
                    } else {
                        if (!arrayList5.isEmpty()) {
                            arrayList3.add(fdc.s(ve6.M0(2131745443, null)));
                        }
                        int size2 = arrayList5.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj5 = arrayList5.get(i5);
                            i5++;
                            fdc fdcVar3 = new fdc(33);
                            fdcVar3.H = (a87) obj5;
                            arrayList3.add(fdcVar3);
                        }
                    }
                    if (co8Var.w || ((co8Var.N && !co8Var.O) || (!isEmpty && !arrayList5.isEmpty() && !co8Var.s))) {
                        arrayList3.add(fdc.q(co8Var.M * 3, 7));
                        arrayList3.add(fdc.q((co8Var.M * 3) + 1, 7));
                        arrayList3.add(fdc.q((co8Var.M * 3) + 2, 7));
                    }
                    co8Var.R = arrayList3.isEmpty();
                    break;
                }
            case 3:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj3;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                if (passkeys != null) {
                    privacySettingsActivity.e = passkeys.passkeys;
                    privacySettingsActivity.E0(true);
                    break;
                }
                break;
            case 4:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                RectF rectF = ProfileActivity.Z6;
                d25 d25Var = profileActivity.Q6;
                d25Var.a((Bitmap) obj2);
                fl0.d(d25Var, profileActivity.fragmentView);
                profileActivity.R6.d();
                break;
            case 5:
                sy8 sy8Var = (sy8) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                ysb ysbVar = sy8Var.c;
                bla blaVar = sy8Var.a;
                z1b z1bVar = sy8Var.e;
                if (z1bVar != null) {
                    if ((!z1bVar.e || z1bVar.g != 783) && z1bVar.l.size() <= 0) {
                        z1b z1bVar2 = sy8Var.e;
                        if (z1bVar2.j && !z1bVar2.i) {
                        }
                    }
                    z1b z1bVar3 = sy8Var.e;
                    int max = Math.max(1, (z1bVar3 == null || (i = z1bVar3.n) == 0) ? 3 : Math.min(3, i));
                    z1b z1bVar4 = sy8Var.e;
                    if (z1bVar4 != null) {
                        ArrayList arrayList7 = z1bVar4.l;
                        int size3 = arrayList7.size();
                        int i6 = 0;
                        while (true) {
                            int i7 = 3;
                            while (i6 < size3) {
                                Object obj6 = arrayList7.get(i6);
                                i6++;
                                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj6;
                                boolean z = sy8Var.d;
                                int i8 = g05.b;
                                fdc L = fdc.L(g05.class);
                                L.v = 1;
                                L.A = 0;
                                L.H = savedStarGift;
                                L.r = true;
                                L.f = false;
                                L.s = z;
                                L.h = sy8Var.h && (sy8Var.e != blaVar.d || savedStarGift.pinned_to_top);
                                arrayList6.add(L);
                                i7--;
                                if (i7 == 0) {
                                    break;
                                }
                            }
                            z1b z1bVar5 = sy8Var.e;
                            if (z1bVar5.i || !z1bVar5.j) {
                                int i9 = 0;
                                while (true) {
                                    if (i9 < (i7 <= 0 ? 3 : i7)) {
                                        i9++;
                                        fdc q = fdc.q(i9, 34);
                                        q.v = 1;
                                        arrayList6.add(q);
                                    }
                                }
                            }
                        }
                    }
                    if (blaVar.d == sy8Var.e) {
                        arrayList6.add(fdc.E(gl.M(20.0f)));
                        if (blaVar.c == bgc.h(sy8Var.b).e()) {
                            int i10 = ctb.z6;
                            int v0 = ctb.v0(i10, ysbVar);
                            String M03 = ve6.M0(2131746390, null);
                            int M = gl.M(24.0f);
                            int i11 = ty8.b;
                            fdc L2 = fdc.L(ty8.class);
                            L2.m = M03;
                            L2.A = 17;
                            L2.C = v0;
                            L2.B = 14.0f;
                            L2.i = M;
                            L2.k = 0;
                            L2.r = false;
                            L2.H = ysbVar;
                            L2.I = Integer.valueOf(i10);
                            arrayList6.add(L2);
                        }
                        arrayList6.add(fdc.E(gl.M(82.0f)));
                    } else if (!arrayList6.isEmpty()) {
                        arrayList6.add(fdc.E(gl.M(82.0f)));
                    }
                    if (!arrayList6.isEmpty()) {
                        arrayList6.add(0, fdc.E(gl.M(sy8Var.I ? 42.0f : 12.0f)));
                    }
                    if (sy8Var.f.getSpanCount() != max) {
                        gl.d3(new dy8(sy8Var, max, (byte) 1));
                    }
                    blaVar.p();
                    blaVar.post(new xx8(blaVar, (byte) 3));
                    break;
                }
                break;
            case 6:
                k09 k09Var = (k09) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                if (!k09Var.T && !k09Var.S) {
                    k09Var.H = bitmap;
                    k09Var.n.invalidate();
                    k09Var.d();
                    k09Var.F.a(bitmap2);
                    k09Var.h.post(new g09(k09Var, (byte) 1));
                    break;
                } else {
                    bitmap.recycle();
                    bitmap2.recycle();
                    break;
                }
                break;
            case 7:
                h39 h39Var = (h39) obj3;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                ArrayList arrayList8 = h39Var.e;
                h39Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    h39Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        h39Var.b.serializeToStream(serializedData);
                        fg7.s1(h39Var.a).Y3.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        ae4.g(e, true);
                    }
                }
                h39Var.d = shareThemeBackdrops != null;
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
            case 8:
                hg9 hg9Var = (hg9) obj3;
                ArrayList arrayList10 = (ArrayList) obj;
                tec tecVar = hg9Var.f;
                ig9 ig9Var = hg9Var.w;
                ArrayList arrayList11 = ig9Var.n1;
                uo0 uo0Var = hg9Var.h;
                if (uo0Var.getMeasuredHeight() <= 0) {
                    uo0Var.measure(View.MeasureSpec.makeMeasureSpec(gl.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(120.0f), TLObject.FLAG_31));
                }
                fdc E = fdc.E(uo0Var.getMeasuredHeight());
                E.d = -1;
                E.t = true;
                arrayList10.add(E);
                int measuredHeight = (int) ((uo0Var.getMeasuredHeight() / gl.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = hg9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || hg9Var.c != null || hg9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || hg9Var.c != null) {
                        Context context = hg9Var.getContext();
                        int i13 = ctb.L6;
                        int i14 = ig9.r1;
                        mi5 mi5Var = new mi5(context, i13, 21, 0, 0, false, false, ig9Var.H0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = hg9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            mi5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = hg9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                mi5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        aub.h(ctb.h5, ig9Var.H0, mi5Var);
                        fdc k = fdc.k(mi5Var);
                        k.d = -2;
                        arrayList10.add(k);
                        measuredHeight += 40;
                    }
                    if (hg9Var.b != null) {
                        for (int i15 = 0; i15 < hg9Var.b.options.size(); i15++) {
                            fdc fdcVar4 = new fdc(30);
                            fdcVar4.m = hg9Var.b.options.get(i15).text;
                            fdcVar4.k = R.drawable.msg_arrowright;
                            fdcVar4.d = i15;
                            arrayList10.add(fdcVar4);
                            measuredHeight += 50;
                        }
                    } else if (hg9Var.c != null) {
                        for (int i16 = 0; i16 < hg9Var.c.options.size(); i16++) {
                            fdc fdcVar5 = new fdc(30);
                            fdcVar5.m = hg9Var.c.options.get(i16).text;
                            fdcVar5.k = R.drawable.msg_arrowright;
                            fdcVar5.d = i16;
                            arrayList10.add(fdcVar5);
                            measuredHeight += 50;
                        }
                    } else if (hg9Var.d != null) {
                        if (hg9Var.n == null) {
                            Context context2 = hg9Var.getContext();
                            int i17 = ig9.r1;
                            gg9 gg9Var = new gg9(hg9Var, context2, ig9Var.H0);
                            hg9Var.n = gg9Var;
                            gg9Var.setShowLimitWhenNear(100);
                        }
                        hg9Var.n.d.setHint(ve6.M0(hg9Var.d.optional ? 2131745955 : 2131745961, null));
                        fdc k2 = fdc.k(hg9Var.n);
                        k2.d = -3;
                        arrayList10.add(k2);
                        long j = ig9Var.p1;
                        if (arrayList11 != null && !arrayList11.isEmpty()) {
                            arrayList10.add(fdc.D(ve6.M0(arrayList11.size() > 1 ? 2131745957 : 2131745960, null)));
                        } else if (bh3.D(j)) {
                            arrayList10.add(fdc.D(ve6.M0(2131745956, null)));
                        } else if (ae2.V(fg7.s1(ig9Var.a).M0(Long.valueOf(-j)))) {
                            arrayList10.add(fdc.D(ve6.M0(2131745959, null)));
                        } else {
                            arrayList10.add(fdc.D(ve6.M0(2131745958, null)));
                        }
                        if (hg9Var.r == null) {
                            o51 o51Var = new o51(ig9Var.H0, hg9Var.getContext(), true);
                            hg9Var.s = o51Var;
                            o51Var.i(ve6.M0(2131745954, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(hg9Var.getContext());
                            hg9Var.r = frameLayout;
                            aub.h(ctb.h5, ig9Var.H0, frameLayout);
                            hg9Var.r.addView(hg9Var.s, uxe.d(-1, 48.0f, nr7.D1, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(hg9Var.getContext());
                            aub.h(ctb.d7, ig9Var.H0, view);
                            hg9Var.r.addView(view, uxe.a(-1.0f, 1.0f / gl.p, 48));
                        }
                        hg9Var.s.setEnabled(hg9Var.d.optional || !TextUtils.isEmpty(hg9Var.n.getText()));
                        hg9Var.s.setOnClickListener(new gs8(hg9Var, (byte) 6));
                        fdc k3 = fdc.k(hg9Var.r);
                        k3.d = -4;
                        arrayList10.add(k3);
                        measuredHeight += nr7.w1;
                    }
                    ((fdc) m00.g(1, arrayList10)).j = true;
                    if (ig9Var.k1 && hg9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(hg9Var.getContext());
                        Drawable mutate = hg9Var.getContext().getResources().getDrawable(R.drawable.greydivider).mutate();
                        aub.x(frameLayout2, mutate, ctb.b7, ig9Var.H0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        aub.x(frameLayout2, colorDrawable, ctb.a7, ig9Var.H0, PorterDuff.Mode.SRC_IN);
                        co2 co2Var = new co2(colorDrawable, mutate, 0, 0);
                        co2Var.x = true;
                        frameLayout2.setBackground(co2Var);
                        t96 t96Var = new t96(hg9Var.getContext(), null);
                        t96Var.setTextSize(1, 14.0f);
                        t96Var.setText(gl.I2(ve6.M0(2131745952, null), ig9Var.H0, null));
                        aub.X(t96Var, ctb.A6, ig9Var.H0);
                        t96Var.setGravity(17);
                        frameLayout2.addView(t96Var, uxe.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        fdc k4 = fdc.k(frameLayout2);
                        k4.d = -3;
                        arrayList10.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (tecVar != null) {
                    int i18 = ig9.r1;
                    if (ig9Var.b.getMeasuredHeight() - gl.m < gl.M(measuredHeight)) {
                        tecVar.f3.j1(false);
                        break;
                    } else {
                        Collections.reverse(arrayList10);
                        tecVar.f3.j1(true);
                        break;
                    }
                }
                break;
            case 9:
                ii9 ii9Var = (ii9) obj3;
                ArrayList arrayList12 = (ArrayList) obj;
                zh9 zh9Var = ii9Var.e;
                ArrayList arrayList13 = zh9Var.e;
                int size5 = arrayList13.size();
                int i19 = 0;
                while (i19 < size5) {
                    Object obj8 = arrayList13.get(i19);
                    i19++;
                    arrayList12.add(g05.i(0, (TL_stars.TL_starGiftUnique) obj8, false, false, false, true, false));
                }
                if (zh9Var.z || !zh9Var.A) {
                    fdc q2 = fdc.q(-1, 34);
                    q2.v = 1;
                    arrayList12.add(q2);
                    fdc q3 = fdc.q(-2, 34);
                    q3.v = 1;
                    arrayList12.add(q3);
                    fdc q4 = fdc.q(-3, 34);
                    q4.v = 1;
                    arrayList12.add(q4);
                    if (zh9Var.e.isEmpty()) {
                        fdc q5 = fdc.q(-4, 34);
                        q5.v = 1;
                        arrayList12.add(q5);
                        fdc q6 = fdc.q(-5, 34);
                        q6.v = 1;
                        arrayList12.add(q6);
                        fdc q7 = fdc.q(-6, 34);
                        q7.v = 1;
                        arrayList12.add(q7);
                        fdc q8 = fdc.q(-7, 34);
                        q8.v = 1;
                        arrayList12.add(q8);
                        fdc q9 = fdc.q(-8, 34);
                        q9.v = 1;
                        arrayList12.add(q9);
                        fdc q10 = fdc.q(-9, 34);
                        q10.v = 1;
                        arrayList12.add(q10);
                        fdc q11 = fdc.q(-10, 34);
                        q11.v = 1;
                        arrayList12.add(q11);
                        fdc q12 = fdc.q(-11, 34);
                        q12.v = 1;
                        arrayList12.add(q12);
                        fdc q13 = fdc.q(-12, 34);
                        q13.v = 1;
                        arrayList12.add(q13);
                        fdc q14 = fdc.q(-13, 34);
                        q14.v = 1;
                        arrayList12.add(q14);
                        fdc q15 = fdc.q(-14, 34);
                        q15.v = 1;
                        arrayList12.add(q15);
                        fdc q16 = fdc.q(-15, 34);
                        q16.v = 1;
                        arrayList12.add(q16);
                    }
                }
                ii9Var.s0(arrayList12.isEmpty() && !zh9Var.z);
                break;
            case 10:
                hi9 hi9Var = (hi9) obj3;
                ArrayList arrayList14 = (ArrayList) obj;
                gi9 gi9Var = hi9Var.P1;
                if (gi9Var != null) {
                    z1b z1bVar6 = gi9Var.b;
                    zh9 zh9Var2 = gi9Var.c;
                    if (z1bVar6 != null && zh9Var2 != null) {
                        int currentTime = ConnectionsManager.getInstance(hi9Var.a).getCurrentTime();
                        arrayList14.add(fdc.u(-1, ve6.M0(2131749708, null)));
                        ArrayList arrayList15 = z1bVar6.l;
                        int size6 = arrayList15.size();
                        boolean z2 = true;
                        int i20 = 0;
                        int i21 = 0;
                        while (i21 < size6) {
                            Object obj9 = arrayList15.get(i21);
                            i21++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj9;
                            char c2 = c;
                            if (hi9Var.X1.contains(Long.valueOf(savedStarGift2.gift.id)) || px7.n(savedStarGift2.gift)) {
                                c = c2;
                            } else {
                                boolean z3 = savedStarGift2.can_craft_at <= currentTime;
                                fdc i22 = g05.i(0, savedStarGift2.gift, false, true, false, false, true);
                                i22.g = z3;
                                arrayList14.add(i22);
                                i20++;
                                c = c2;
                                z2 = false;
                            }
                        }
                        if (z1bVar6.i || !z1bVar6.j) {
                            int i23 = i20 % 3;
                            int i24 = 6 - i23;
                            for (int i25 = 0; i25 < i24; i25++) {
                                fdc q17 = fdc.q((i25 - i23) + 1, 35);
                                q17.v = 1;
                                arrayList14.add(q17);
                            }
                        } else if (z2) {
                            arrayList14.add(fdc.g(ve6.M0(2131749707, null)));
                        }
                        if (zh9Var2.f > 0 || hi9Var.a2) {
                            hi9Var.a2 = true;
                            String M04 = ve6.M0(2131749710, null);
                            fdc fdcVar6 = new fdc(42);
                            fdcVar6.d = -2;
                            fdcVar6.p = M04;
                            arrayList14.add(fdcVar6);
                            HorizontalScrollView horizontalScrollView = hi9Var.Q1;
                            if (horizontalScrollView != null) {
                                arrayList14.add(fdc.j(-3, horizontalScrollView));
                            }
                            ArrayList arrayList16 = zh9Var2.e;
                            int size7 = arrayList16.size();
                            int i26 = 0;
                            while (i26 < size7) {
                                Object obj10 = arrayList16.get(i26);
                                i26++;
                                arrayList14.add(g05.i(0, (TL_stars.TL_starGiftUnique) obj10, false, true, false, true, true));
                            }
                            if (zh9Var2.z || !zh9Var2.A) {
                                fdc q18 = fdc.q(10, 35);
                                q18.v = 1;
                                arrayList14.add(q18);
                                fdc q19 = fdc.q(11, 35);
                                q19.v = 1;
                                arrayList14.add(q19);
                                fdc q20 = fdc.q(12, 35);
                                q20.v = 1;
                                arrayList14.add(q20);
                                fdc q21 = fdc.q(13, 35);
                                q21.v = 1;
                                arrayList14.add(q21);
                                fdc q22 = fdc.q(14, 35);
                                q22.v = 1;
                                arrayList14.add(q22);
                                fdc q23 = fdc.q(15, 35);
                                q23.v = 1;
                                arrayList14.add(q23);
                                break;
                            }
                        }
                    }
                }
                break;
            case 11:
                ((ArrayList) obj).add(fdc.k(((xg5) obj3).P1));
                break;
            case 12:
                qj9 qj9Var = (qj9) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                arrayList17.add(fdc.j(1, qj9Var.R1));
                arrayList17.add(fdc.j(3, qj9Var.U1));
                if (qj9Var.Z1 != null) {
                    arrayList17.add(fdc.j(2, qj9Var.S1));
                    break;
                }
                break;
            case 13:
                hn9.Q3((hn9[]) obj3, (ArrayList) obj, (oec) obj2);
                break;
            case 14:
                b(obj, obj2);
                break;
            case 15:
                fz9 fz9Var = (fz9) obj3;
                fz9Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                fz9Var.e = paint;
                Bitmap bitmap3 = fz9Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                fz9Var.d = bitmapShader;
                paint.setShader(bitmapShader);
                fz9Var.f = new Matrix();
                d25 d25Var2 = fz9Var.h;
                d25Var2.a((Bitmap) obj2);
                fl0.d(d25Var2, fz9Var.s);
                ViewGroup viewGroup = fz9Var.E;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    break;
                }
                break;
            case 16:
                ((ArrayList) obj).add(fdc.k(((xg5) obj3).P1));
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
                nca ncaVar = (nca) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    ncaVar.getMessagesController().Y3(updates, false);
                    break;
                }
                break;
            case 22:
                ((qga) obj3).a0((ArrayList) obj);
                break;
            case 23:
                qva qvaVar = (qva) obj3;
                ArrayList arrayList18 = (ArrayList) obj;
                LinearLayout linearLayout = qvaVar.P1;
                if (linearLayout != null) {
                    arrayList18.add(fdc.k(linearLayout));
                }
                LinearLayout linearLayout2 = qvaVar.Q1;
                if (linearLayout2 != null) {
                    arrayList18.add(fdc.k(linearLayout2));
                    break;
                }
                break;
            case 24:
                g(obj, obj2);
                break;
            case 25:
                ((l4b) obj3).E0((ArrayList) obj, (oec) obj2);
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
                i4b i4bVar = (i4b) obj3;
                ArrayList arrayList19 = (ArrayList) obj;
                boolean z4 = i4bVar.e;
                int i27 = i4bVar.d;
                long j2 = i4bVar.f;
                int i28 = i4bVar.c;
                if (j2 != 0) {
                    wt0 g = wt0.g(i28);
                    ArrayList arrayList20 = g.k(j2).a[i27];
                    int size8 = arrayList20.size();
                    int i29 = 0;
                    while (i29 < size8) {
                        Object obj11 = arrayList20.get(i29);
                        i29++;
                        int i30 = f4b.b;
                        fdc L3 = fdc.L(f4b.class);
                        L3.H = (TL_stars.StarsTransaction) obj11;
                        L3.r = true;
                        arrayList19.add(L3);
                    }
                    if (!g.k(j2).e[i27]) {
                        arrayList19.add(fdc.q(arrayList19.size(), 7));
                        arrayList19.add(fdc.q(arrayList19.size(), 7));
                        arrayList19.add(fdc.q(arrayList19.size(), 7));
                        break;
                    }
                } else {
                    i2b v = i2b.v(i28, z4);
                    ArrayList[] arrayListArr = v.q;
                    if (z4 && p45.c(i28)) {
                        if (i4bVar.n == null) {
                            i4bVar.n = new n7c();
                        }
                        i4bVar.r = c.D(i28).y();
                        ArrayList arrayList21 = arrayListArr[i27];
                        n7c n7cVar = i4bVar.n;
                        o45 o45Var = p45.b[i28];
                        String y = c.D(i28).y();
                        HashSet hashSet2 = n7cVar.a;
                        HashSet hashSet3 = n7cVar.a;
                        HashMap hashMap = n7cVar.b;
                        hashSet2.clear();
                        hashMap.clear();
                        if (y != null && !y.isEmpty()) {
                            hashSet3.add(y);
                        }
                        hashMap.clear();
                        n7cVar.b(4, new ArrayList(hashSet3));
                        if (o45Var != null && o45Var.g == null && System.currentTimeMillis() - o45Var.e <= 600000 && i27 != 1) {
                            TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                            wallettransaction.id = "earnings:" + o45Var.b;
                            wallettransaction.pending = true;
                            wallettransaction.amount = o45Var.c;
                            wallettransaction.date = o45Var.d;
                            wallettransaction.peer = new k7c(y);
                            arrayList19.add(m7c.i(wallettransaction, n7cVar));
                        }
                        HashSet e2 = p45.e(i28);
                        int size9 = arrayList21.size();
                        int i31 = 0;
                        while (i31 < size9) {
                            Object obj12 = arrayList21.get(i31);
                            i31++;
                            TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj12;
                            String str2 = starsTransaction.id;
                            if (str2 == null || ((!e2.contains(str2) && (o45Var == null || !starsTransaction.id.equals(o45Var.g))) || starsTransaction.amount == null)) {
                                arrayList = arrayList21;
                                hashSet = e2;
                                i2 = size9;
                                int i32 = f4b.b;
                                fdc L4 = fdc.L(f4b.class);
                                L4.H = starsTransaction;
                                L4.r = false;
                                arrayList19.add(L4);
                            } else {
                                TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                                StringBuilder sb = new StringBuilder("earnings:");
                                if (o45Var != null) {
                                    arrayList = arrayList21;
                                    if (starsTransaction.id.equals(o45Var.g)) {
                                        str = o45Var.b;
                                        sb.append(str);
                                        wallettransaction2.id = sb.toString();
                                        wallettransaction2.pending = (starsTransaction.pending || starsTransaction.failed) ? false : true;
                                        wallettransaction2.failed = starsTransaction.failed;
                                        hashSet = e2;
                                        i2 = size9;
                                        wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                        wallettransaction2.date = starsTransaction.date;
                                        wallettransaction2.peer = new k7c(y);
                                        arrayList19.add(m7c.i(wallettransaction2, n7cVar));
                                    }
                                } else {
                                    arrayList = arrayList21;
                                }
                                str = starsTransaction.id;
                                sb.append(str);
                                wallettransaction2.id = sb.toString();
                                wallettransaction2.pending = (starsTransaction.pending || starsTransaction.failed) ? false : true;
                                wallettransaction2.failed = starsTransaction.failed;
                                hashSet = e2;
                                i2 = size9;
                                wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                wallettransaction2.date = starsTransaction.date;
                                wallettransaction2.peer = new k7c(y);
                                arrayList19.add(m7c.i(wallettransaction2, n7cVar));
                            }
                            arrayList21 = arrayList;
                            e2 = hashSet;
                            size9 = i2;
                        }
                    } else {
                        ArrayList arrayList22 = arrayListArr[i27];
                        int size10 = arrayList22.size();
                        int i33 = 0;
                        while (i33 < size10) {
                            Object obj13 = arrayList22.get(i33);
                            i33++;
                            int i34 = f4b.b;
                            fdc L5 = fdc.L(f4b.class);
                            L5.H = (TL_stars.StarsTransaction) obj13;
                            L5.r = false;
                            arrayList19.add(L5);
                        }
                    }
                    if (!v.u[i27]) {
                        arrayList19.add(fdc.q(arrayList19.size(), 7));
                        arrayList19.add(fdc.q(arrayList19.size(), 7));
                        arrayList19.add(fdc.q(arrayList19.size(), 7));
                        break;
                    }
                }
                break;
        }
    }
}
