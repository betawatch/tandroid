// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class la2 implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ la2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void b(Object obj, Object obj2) {
        final h6a h6aVar = (h6a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = h6aVar.S;
        ArrayList arrayList3 = h6aVar.Y;
        int i = h6aVar.Q;
        final byte b = 0;
        int i2 = 0;
        final byte b2 = 1;
        if (TextUtils.isEmpty(h6aVar.e0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    arrayList.add(kic.t(ki6.M0(2131745379, null), ki6.M0(h6aVar.X ? 2131744974 : 2131744973, null), new View.OnClickListener() { // from class: gn3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b;
                            h6a h6aVar2 = h6aVar;
                            switch (b3) {
                                case 0:
                                    h6aVar2.X = !h6aVar2.X;
                                    h6aVar2.O(true);
                                    if (h6aVar2.X) {
                                        bm.w1(h6aVar2.g0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                                default:
                                    h6aVar2.W = !h6aVar2.W;
                                    h6aVar2.O(true);
                                    if (h6aVar2.W) {
                                        bm.w1(h6aVar2.g0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                            }
                        }
                    }));
                } else {
                    arrayList.add(kic.s(ki6.M0(2131745379, null)));
                }
                int size = arrayList3.size();
                if (!h6aVar.X) {
                    size = Math.min(5, size);
                }
                for (int i3 = 0; i3 < size; i3++) {
                    kic x = kic.x((TLObject) arrayList3.get(i3));
                    x.J = true;
                    arrayList.add(x);
                }
            }
            HashMap hashMap = oj7.s1(i).S4;
            oi7 oi7Var = hashMap == null ? null : (oi7) hashMap.get(0L);
            if (oi7Var == null) {
                arrayList.add(kic.p(30));
                arrayList.add(kic.p(29));
                arrayList.add(kic.p(29));
                arrayList.add(kic.p(29));
                arrayList.add(kic.p(29));
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = oi7Var.b;
            int size2 = arrayList5.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj3 = arrayList5.get(i4);
                i4++;
                TLObject tLObject = (TLObject) obj3;
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.Chat M0 = oj7.s1(i).M0(Long.valueOf(chat.id));
                    if (bf2.r0(chat) && (M0 == null || bf2.r0(M0))) {
                        arrayList4.add(chat);
                    }
                }
            }
            if (!arrayList4.isEmpty()) {
                arrayList.add(kic.s(ki6.M0(2131745351, null)));
            }
            int size3 = arrayList4.size();
            while (i2 < size3) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                arrayList.add(kic.x((TLRPC.Chat) obj4));
            }
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = h6aVar.T;
        int size4 = arrayList7.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj5 = arrayList7.get(i5);
            i5++;
            TLRPC.Chat chat2 = (TLRPC.Chat) obj5;
            TLRPC.Chat M02 = oj7.s1(i).M0(Long.valueOf(chat2.id));
            if (bf2.r0(chat2) && (M02 == null || bf2.r0(M02))) {
                arrayList6.add(chat2);
            }
        }
        ArrayList arrayList8 = h6aVar.U;
        int size5 = arrayList8.size();
        int i6 = 0;
        while (i6 < size5) {
            Object obj6 = arrayList8.get(i6);
            i6++;
            TLRPC.Chat chat3 = (TLRPC.Chat) obj6;
            TLRPC.Chat M03 = oj7.s1(i).M0(Long.valueOf(chat3.id));
            if (bf2.r0(chat3) && (M03 == null || bf2.r0(M03))) {
                arrayList6.add(chat3);
            }
        }
        ArrayList arrayList9 = h6aVar.V;
        int size6 = arrayList9.size();
        int i7 = 0;
        while (i7 < size6) {
            Object obj7 = arrayList9.get(i7);
            i7++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj7;
            TLRPC.Chat M04 = oj7.s1(i).M0(Long.valueOf(chat4.id));
            if (bf2.r0(chat4) && (M04 == null || bf2.r0(M04))) {
                arrayList6.add(chat4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() <= 5 || arrayList2.isEmpty()) {
                arrayList.add(kic.s(ki6.M0(2131745454, null)));
            } else {
                arrayList.add(kic.t(ki6.M0(2131745454, null), ki6.M0(h6aVar.W ? 2131744974 : 2131744973, null), new View.OnClickListener() { // from class: gn3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        h6a h6aVar2 = h6aVar;
                        switch (b3) {
                            case 0:
                                h6aVar2.X = !h6aVar2.X;
                                h6aVar2.O(true);
                                if (h6aVar2.X) {
                                    bm.w1(h6aVar2.g0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                            default:
                                h6aVar2.W = !h6aVar2.W;
                                h6aVar2.O(true);
                                if (h6aVar2.W) {
                                    bm.w1(h6aVar2.g0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                        }
                    }
                }));
            }
            int size7 = arrayList6.size();
            if (!h6aVar.W && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i8 = 0; i8 < size7; i8++) {
                arrayList.add(kic.x((TLObject) arrayList6.get(i8)));
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.add(kic.s(ki6.M0(2131745396, null)));
        int size8 = arrayList2.size();
        while (b < size8) {
            Object obj8 = arrayList2.get(b);
            kic kicVar = new kic(33);
            kicVar.H = (db7) obj8;
            arrayList.add(kicVar);
            b++;
        }
        if (h6aVar.b0) {
            arrayList.add(kic.p(1));
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) obj2;
        f6a f6aVar = (f6a) ((lo3) this.b);
        om3 om3Var = f6aVar.J0;
        bm.w1(om3Var.getParentActivity().getCurrentFocus());
        v06 L = v06.L(om3Var, (k49) obj);
        if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info) || !TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
            v06 M = L.M();
            M.b(R.drawable.ic_ab_back, ki6.M0(2131753742, null), new uo1(L, (byte) 7), false);
            M.k();
            if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info)) {
                M.p(13, -1, tL_sponsoredPeer.sponsor_info);
            }
            if (!TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
                if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info)) {
                    M.k();
                }
                M.p(13, -1, tL_sponsoredPeer.additional_info);
            }
            L.b(R.drawable.msg_channel, ki6.M0(2131744808, null), new j20(L, M, (byte) 11), false);
        }
        L.b(R.drawable.msg_info, ki6.M0(2131754939, null), new iy8((Object) f6aVar, (Object) om3Var, (Object) f6aVar.K0, (Object) L, (byte) 15), false);
        L.b(R.drawable.msg_block2, ki6.M0(2131745874, null), new iy8((Object) f6aVar, (Object) om3Var, (Object) tL_sponsoredPeer, (Object) L, (byte) 16), false);
        L.k();
        L.b(R.drawable.msg_cancel, ki6.M0(2131745962, null), new hq9((Object) f6aVar, (Object) om3Var, L, (byte) 14), false);
        L.Y(ki6.a0 ? 3 : 5);
        L.q0 = true;
        L.t = false;
        L.c0();
    }

    private final void d(Object obj, Object obj2) {
        qz3 qz3Var = (qz3) this.b;
        String str = (String) obj;
        b04 b04Var = qz3Var.s;
        b04Var.h1 = str;
        b04Var.i1 = ((Integer) obj2).intValue();
        qz3Var.c.D(str);
    }

    private final void e(Object obj, Object obj2) {
        p54 p54Var = (p54) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        y44 y44Var = p54Var.S1;
        if (y44Var == null || !(y44Var.getDrawable() instanceof xt2)) {
            return;
        }
        xt2 xt2Var = (xt2) p54Var.S1.getDrawable();
        int intValue = num.intValue();
        int intValue2 = num2.intValue();
        yt2 yt2Var = xt2Var.c;
        if (yt2Var.a != intValue) {
            yt2 yt2Var2 = xt2Var.g;
            if (yt2Var2 != null) {
                xt2Var.c = yt2Var2;
                yt2Var = yt2Var2;
            }
            if (yt2Var.a != intValue) {
                yt2Var = new yt2(intValue, yt2Var.b ? 1 : 0);
            }
            xt2Var.g = yt2Var;
            gn gnVar = xt2Var.e;
            if (gnVar != null) {
                gnVar.e(true, 0.0f);
            }
        }
        yt2 yt2Var3 = xt2Var.d;
        if (yt2Var3.a != intValue2) {
            yt2 yt2Var4 = xt2Var.h;
            if (yt2Var4 != null) {
                xt2Var.d = yt2Var4;
                yt2Var3 = yt2Var4;
            }
            if (yt2Var3.a != intValue2) {
                yt2Var3 = new yt2(intValue2, yt2Var3.b ? 1 : 0);
            }
            xt2Var.h = yt2Var3;
            gn gnVar2 = xt2Var.f;
            if (gnVar2 != null) {
                gnVar2.e(true, 0.0f);
            }
        }
        xt2Var.invalidateSelf();
        String str = (String) p54Var.S1.getTag();
        if (num.intValue() == -1 && num2.intValue() == -1) {
            ry3.j.remove(str);
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(num.intValue() >= 0 ? (String) zt2.a.get(num.intValue()) : "");
            sb.append("\u200d");
            sb.append(num2.intValue() >= 0 ? (String) zt2.a.get(num2.intValue()) : "");
            ry3.j.put(str, sb.toString());
        }
        ry3.r();
    }

    private final void f(Object obj, Object obj2) {
        p44 p44Var = (p44) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = p44Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            i44 i44Var = (i44) obj3;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = i44Var.b;
            if (tL_messages_stickerSet != null) {
                boolean z = tL_messages_stickerSet.set.id == p44Var.d;
                int i2 = r44.b;
                kic M = kic.M(r44.class);
                long j = tL_messages_stickerSet.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = tL_messages_stickerSet;
                M.e = z;
                arrayList.add(M);
            } else {
                TLRPC.StickerSetCovered stickerSetCovered = i44Var.a;
                if (stickerSetCovered != null) {
                    arrayList.add(r44.i(stickerSetCovered, i44Var, stickerSetCovered.set.id == p44Var.d));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        k54 k54Var = (k54) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = k54Var.F;
        int size = arrayList2.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            Object obj3 = arrayList2.get(i);
            i++;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj3;
            if (longSparseIntArray.indexOfKey(tL_messages_stickerSet.set.id) < 0) {
                longSparseIntArray.append(tL_messages_stickerSet.set.id, 1);
                boolean z = tL_messages_stickerSet.set.id == k54Var.d;
                int i2 = r44.b;
                kic M = kic.M(r44.class);
                long j = tL_messages_stickerSet.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = tL_messages_stickerSet;
                M.e = z;
                arrayList.add(M);
            }
        }
        ArrayList arrayList3 = k54Var.K;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            i44 i44Var = (i44) obj4;
            TLRPC.StickerSet stickerSet = i44Var.c;
            if (longSparseIntArray.indexOfKey(stickerSet.id) < 0) {
                longSparseIntArray.append(stickerSet.id, 1);
                arrayList.add(r44.i(i44Var.a, i44Var, stickerSet.id == k54Var.d));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        i64 i64Var = (i64) this.b;
        ArrayList arrayList = (ArrayList) obj;
        String M0 = ki6.M0(2131743547, null);
        kic kicVar = new kic(2);
        kicVar.m = M0;
        kicVar.k = R.raw.topics_top;
        arrayList.add(kicVar);
        kic i = kic.i(1, ki6.M0(2131743550, null));
        i.N(i64Var.c);
        arrayList.add(i);
        if (i64Var.c) {
            arrayList.add(kic.E(null));
            arrayList.add(kic.v(ki6.M0(2131743546, null)));
            bi3 bi3Var = new bi3(i64Var, (byte) 8);
            int i2 = g64.b;
            kic M = kic.M(g64.class);
            M.d = 2;
            M.H = bi3Var;
            M.A = i64Var.e ? 2 : i64Var.d ? 0 : 1;
            arrayList.add(M);
            arrayList.add(kic.E(ki6.M0(2131743545, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        jk5 jk5Var = (jk5) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(kic.k(jk5Var.P1));
        arrayList.add(ia4.i(ki6.M0(2131750826, null), ki6.M0(2131750827, null), R.drawable.msg_gift_premium));
        arrayList.add(ia4.i(ki6.M0(2131750824, null), bm.G2(bm.Q2(ki6.M0(2131750825, null), -1, 0, new wy3((Object) jk5Var, (byte) 13), null), true), R.drawable.msg_bot));
        arrayList.add(ia4.i(ki6.M0(2131750822, null), ki6.M0(2131750823, null), R.drawable.menu_unlock));
        arrayList.add(ia4.i(ki6.M0(2131750820, null), ki6.M0(2131750821, null), R.drawable.menu_feature_paid));
        arrayList.add(kic.F(bm.M(68.0f)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vmc
    public final void a(Object obj, Object obj2) {
        int i;
        byte b;
        byte b2;
        byte b3;
        int i2;
        TLRPC.UserProfilePhoto userProfilePhoto;
        byte b4 = 13;
        final byte b5 = 1;
        final byte b6 = 0;
        int i3 = 0;
        int i4 = 0;
        r13 = false;
        boolean z = false;
        switch (this.a) {
            case 0:
                ra2 ra2Var = (ra2) this.b;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = ra2Var.G;
                evb evbVar = ra2Var.e;
                if (evbVar != null && ra2Var.f != null) {
                    arrayList.add(kic.j(1, evbVar));
                    arrayList.add(kic.l(2, ra2Var.f));
                    int i5 = ra2Var.Z;
                    if (i5 == 1 || i5 == 0 || ra2Var.a) {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            View view = (View) arrayList2.get(i6);
                            arrayList.add(((Boolean) ra2Var.H.get(i6)).booleanValue() ? kic.l(i6 + 100, view) : kic.j(i6 + 100, view));
                        }
                        break;
                    }
                }
                break;
            case 1:
                fb2 fb2Var = (fb2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    m41.b0(fb2Var).g0(tL_error, false);
                }
                bm.E2(fb2Var.k0);
                bm.E2(fb2Var.h0);
                bm.E2(fb2Var.j0);
                break;
            case 2:
                hh2 hh2Var = (hh2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    hh2Var.getMessagesController().Z3(updates, false);
                    break;
                }
                break;
            case 3:
                bm.g3(new kh2((ji2) this.b, (byte) 1), 1000L);
                break;
            case 4:
                ni2 ni2Var = (ni2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                vjc vjcVar = (vjc) obj2;
                vjcVar.G = true;
                arrayList3.add(kic.l(-5, ni2Var.R1));
                TL_account.TL_connectedBot tL_connectedBot = ni2Var.O1;
                if (tL_connectedBot != null) {
                    if (TLObject.hasFlag(tL_connectedBot.flags, 1) || TLObject.hasFlag(tL_connectedBot.flags, 2) || TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                        arrayList3.add(kic.v(ki6.M0(2131745193, null)));
                        if (TLObject.hasFlag(tL_connectedBot.flags, 1)) {
                            arrayList3.add(kic.f(ki6.M0(2131745190, null), tL_connectedBot.device, 1));
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                            i = 2;
                            arrayList3.add(kic.f(ki6.M0(2131745189, null), tL_connectedBot.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, i)) {
                            arrayList3.add(kic.f(ki6.M0(2131745191, null), ki6.x(tL_connectedBot.date, false), 3));
                        }
                        arrayList3.add(kic.E(null));
                    }
                    vjcVar.V();
                    arrayList3.add(kic.v(ki6.M0(2131752794, null)));
                    kic y = kic.y(-1, ki6.M0(2131752756, null));
                    y.N(ni2Var.W1);
                    arrayList3.add(y);
                    int i7 = ni2.b2;
                    kic y2 = kic.y(-2, ki6.M0(2131752751, null));
                    y2.N(!ni2Var.W1);
                    arrayList3.add(y2);
                    vjcVar.U();
                    arrayList3.add(kic.E(null));
                    d61 d61Var = ni2Var.Q1;
                    if (d61Var != null) {
                        d61Var.a(arrayList3, vjcVar, true);
                    }
                    arrayList3.add(kic.E(ki6.M0(2131752793, null)));
                    break;
                }
                break;
            case 5:
                final wi2 wi2Var = (wi2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                vjc vjcVar2 = (vjc) obj2;
                LongSparseArray longSparseArray = wi2Var.O;
                String M0 = ki6.M0(2131752758, null);
                String M02 = ki6.M0(2131752757, null);
                kic kicVar = new kic(2);
                kicVar.m = M0;
                kicVar.p = M02;
                kicVar.n = "tg_superplaceholders_android_2";
                kicVar.o = "🤖🏝️";
                kicVar.A = uv7.E1;
                arrayList4.add(kicVar);
                if (wi2Var.N != null) {
                    vjcVar2.V();
                    long j = wi2Var.N.id;
                    kic kicVar2 = new kic(13);
                    kicVar2.y = j;
                    kicVar2.N(true);
                    kicVar2.E = new View.OnClickListener() { // from class: ri2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b7 = b6;
                            wi2 wi2Var2 = wi2Var;
                            switch (b7) {
                                case 0:
                                    wi2Var2.N = null;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights = wi2Var2.K;
                                    if (tL_businessBotRights.reply && tL_businessBotRights.read_messages && tL_businessBotRights.delete_received_messages && tL_businessBotRights.delete_sent_messages) {
                                        tL_businessBotRights.delete_sent_messages = false;
                                        tL_businessBotRights.delete_received_messages = false;
                                        tL_businessBotRights.read_messages = false;
                                        tL_businessBotRights.reply = false;
                                    } else {
                                        tL_businessBotRights.delete_sent_messages = true;
                                        tL_businessBotRights.delete_received_messages = true;
                                        tL_businessBotRights.read_messages = true;
                                        tL_businessBotRights.reply = true;
                                    }
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights2 = wi2Var2.K;
                                    if (!tL_businessBotRights2.edit_name || !tL_businessBotRights2.edit_bio || !tL_businessBotRights2.edit_profile_photo || !tL_businessBotRights2.edit_username) {
                                        wi2Var2.a0(-14, true, new pi2(wi2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights2.edit_username = false;
                                        tL_businessBotRights2.edit_profile_photo = false;
                                        tL_businessBotRights2.edit_bio = false;
                                        tL_businessBotRights2.edit_name = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = wi2Var2.K;
                                    if (!tL_businessBotRights3.view_gifts || !tL_businessBotRights3.sell_gifts || !tL_businessBotRights3.change_gift_settings || !tL_businessBotRights3.transfer_and_upgrade_gifts || !tL_businessBotRights3.transfer_stars) {
                                        wi2Var2.a0(-17, true, new pi2(wi2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights3.transfer_stars = false;
                                        tL_businessBotRights3.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights3.change_gift_settings = false;
                                        tL_businessBotRights3.sell_gifts = false;
                                        tL_businessBotRights3.view_gifts = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        break;
                                    }
                                default:
                                    wi2Var2.K.manage_stories = !r4.manage_stories;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(kicVar2);
                    vjcVar2.U();
                    b = 1;
                } else {
                    vjcVar2.V();
                    arrayList4.add(kic.k(wi2Var.e));
                    longSparseArray.clear();
                    int i8 = 0;
                    byte b7 = 0;
                    while (i8 < wi2Var.d.d.size()) {
                        TLObject tLObject = (TLObject) wi2Var.d.d.get(i8);
                        if (tLObject instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) tLObject;
                            if (user.bot) {
                                byte b8 = b5;
                                i2 = i8;
                                long j2 = user.id;
                                String str = wi2Var.E;
                                b3 = b8;
                                kic kicVar3 = new kic(13);
                                kicVar3.y = j2;
                                kicVar3.o = str;
                                arrayList4.add(kicVar3);
                                longSparseArray.put(user.id, user);
                                b7 = b3;
                                i8 = i2 + 1;
                                b5 = b3;
                            }
                        }
                        b3 = b5;
                        i2 = i8;
                        i8 = i2 + 1;
                        b5 = b3;
                    }
                    b = b5;
                    for (int i9 = 0; i9 < wi2Var.d.e.size(); i9++) {
                        TLObject tLObject2 = (TLObject) wi2Var.d.e.get(i9);
                        if (tLObject2 instanceof TLRPC.User) {
                            TLRPC.User user2 = (TLRPC.User) tLObject2;
                            if (user2.bot) {
                                long j3 = user2.id;
                                String str2 = wi2Var.E;
                                kic kicVar4 = new kic(13);
                                kicVar4.y = j3;
                                kicVar4.o = str2;
                                arrayList4.add(kicVar4);
                                longSparseArray.put(user2.id, user2);
                                b7 = b;
                            }
                        }
                    }
                    if (longSparseArray.size() > 0 || !(!TextUtils.isEmpty(wi2Var.f.getText().toString()) || wi2Var.d.e() || wi2Var.y)) {
                        b2 = b7;
                    } else {
                        arrayList4.add(kic.k(wi2Var.n));
                        b2 = b;
                    }
                    wi2Var.h.setVisibility(b2 != 0 ? 0 : 8);
                    vjcVar2.U();
                }
                arrayList4.add(kic.E(ki6.M0(2131752790, null)));
                vjcVar2.V();
                kic v = kic.v(ki6.M0(2131752794, null));
                v.g = wi2Var.N != null ? b : 0;
                arrayList4.add(v);
                kic y3 = kic.y(-1, ki6.M0(2131752756, null));
                y3.N(wi2Var.J);
                y3.g = wi2Var.N != null ? b : 0;
                arrayList4.add(y3);
                kic y4 = kic.y(-2, ki6.M0(2131752751, null));
                y4.N(!wi2Var.J);
                y4.g = wi2Var.N != null ? b : 0;
                arrayList4.add(y4);
                vjcVar2.U();
                arrayList4.add(kic.E(null));
                wi2Var.w.a(arrayList4, vjcVar2, wi2Var.N != null ? b : 0);
                arrayList4.add(kic.E(ki6.M0(2131752793, null)));
                if (wi2Var.N != null) {
                    vjcVar2.V();
                    arrayList4.add(kic.v(ki6.M0(2131752783, null)));
                    String M03 = ki6.M0(2131752770, null);
                    StringBuilder sb = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights = wi2Var.K;
                    sb.append((tL_businessBotRights.reply ? 1 : 0) + 1 + (tL_businessBotRights.read_messages ? 1 : 0) + (tL_businessBotRights.delete_sent_messages ? 1 : 0) + (tL_businessBotRights.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    kic o = kic.o(-4, M03, sb.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights2 = wi2Var.K;
                    o.N((tL_businessBotRights2.reply && tL_businessBotRights2.read_messages && tL_businessBotRights2.delete_received_messages && tL_businessBotRights2.delete_sent_messages) ? b : 0);
                    o.f = !wi2Var.Q;
                    boolean z2 = b;
                    final byte b9 = z2 ? (byte) 1 : (byte) 0;
                    o.E = new View.OnClickListener() { // from class: ri2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b9;
                            wi2 wi2Var2 = wi2Var;
                            switch (b72) {
                                case 0:
                                    wi2Var2.N = null;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = wi2Var2.K;
                                    if (tL_businessBotRights3.reply && tL_businessBotRights3.read_messages && tL_businessBotRights3.delete_received_messages && tL_businessBotRights3.delete_sent_messages) {
                                        tL_businessBotRights3.delete_sent_messages = false;
                                        tL_businessBotRights3.delete_received_messages = false;
                                        tL_businessBotRights3.read_messages = false;
                                        tL_businessBotRights3.reply = false;
                                    } else {
                                        tL_businessBotRights3.delete_sent_messages = true;
                                        tL_businessBotRights3.delete_received_messages = true;
                                        tL_businessBotRights3.read_messages = true;
                                        tL_businessBotRights3.reply = true;
                                    }
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = wi2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        wi2Var2.a0(-14, true, new pi2(wi2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = wi2Var2.K;
                                    if (!tL_businessBotRights32.view_gifts || !tL_businessBotRights32.sell_gifts || !tL_businessBotRights32.change_gift_settings || !tL_businessBotRights32.transfer_and_upgrade_gifts || !tL_businessBotRights32.transfer_stars) {
                                        wi2Var2.a0(-17, true, new pi2(wi2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights32.transfer_stars = false;
                                        tL_businessBotRights32.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights32.change_gift_settings = false;
                                        tL_businessBotRights32.sell_gifts = false;
                                        tL_businessBotRights32.view_gifts = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        break;
                                    }
                                default:
                                    wi2Var2.K.manage_stories = !r4.manage_stories;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o);
                    if (wi2Var.Q) {
                        kic A = kic.A(-5, ki6.M0(2131752772, null));
                        A.N(z2);
                        A.g = false;
                        A.i = z2 ? 1 : 0;
                        arrayList4.add(A);
                        kic A2 = kic.A(-6, ki6.M0(2131752771, null));
                        A2.N(wi2Var.K.reply);
                        A2.i = z2 ? 1 : 0;
                        arrayList4.add(A2);
                        kic A3 = kic.A(-7, ki6.M0(2131752773, null));
                        A3.N(wi2Var.K.read_messages);
                        A3.i = z2 ? 1 : 0;
                        arrayList4.add(A3);
                        kic A4 = kic.A(-8, ki6.M0(2131752774, null));
                        A4.N(wi2Var.K.delete_sent_messages);
                        A4.i = z2 ? 1 : 0;
                        arrayList4.add(A4);
                        kic A5 = kic.A(-9, ki6.M0(2131752775, null));
                        A5.N(wi2Var.K.delete_received_messages);
                        A5.i = z2 ? 1 : 0;
                        arrayList4.add(A5);
                    }
                    String M04 = ki6.M0(2131752766, null);
                    StringBuilder sb2 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights3 = wi2Var.K;
                    sb2.append((tL_businessBotRights3.edit_name ? 1 : 0) + (tL_businessBotRights3.edit_bio ? 1 : 0) + (tL_businessBotRights3.edit_profile_photo ? 1 : 0) + (tL_businessBotRights3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    kic o2 = kic.o(-10, M04, sb2.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights4 = wi2Var.K;
                    o2.N(tL_businessBotRights4.edit_name && tL_businessBotRights4.edit_bio && tL_businessBotRights4.edit_profile_photo && tL_businessBotRights4.edit_username);
                    o2.f = !wi2Var.R;
                    final byte b10 = 2;
                    o2.E = new View.OnClickListener() { // from class: ri2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b10;
                            wi2 wi2Var2 = wi2Var;
                            switch (b72) {
                                case 0:
                                    wi2Var2.N = null;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = wi2Var2.K;
                                    if (tL_businessBotRights32.reply && tL_businessBotRights32.read_messages && tL_businessBotRights32.delete_received_messages && tL_businessBotRights32.delete_sent_messages) {
                                        tL_businessBotRights32.delete_sent_messages = false;
                                        tL_businessBotRights32.delete_received_messages = false;
                                        tL_businessBotRights32.read_messages = false;
                                        tL_businessBotRights32.reply = false;
                                    } else {
                                        tL_businessBotRights32.delete_sent_messages = true;
                                        tL_businessBotRights32.delete_received_messages = true;
                                        tL_businessBotRights32.read_messages = true;
                                        tL_businessBotRights32.reply = true;
                                    }
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = wi2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        wi2Var2.a0(-14, true, new pi2(wi2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = wi2Var2.K;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        wi2Var2.a0(-17, true, new pi2(wi2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        break;
                                    }
                                default:
                                    wi2Var2.K.manage_stories = !r4.manage_stories;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o2);
                    if (wi2Var.R) {
                        kic A6 = kic.A(-11, ki6.M0(2131752768, null));
                        A6.N(wi2Var.K.edit_name);
                        A6.i = 1;
                        arrayList4.add(A6);
                        kic A7 = kic.A(-12, ki6.M0(2131752769, null));
                        A7.N(wi2Var.K.edit_bio);
                        A7.i = 1;
                        arrayList4.add(A7);
                        kic A8 = kic.A(-13, ki6.M0(2131752767, null));
                        A8.N(wi2Var.K.edit_profile_photo);
                        A8.i = 1;
                        arrayList4.add(A8);
                        kic A9 = kic.A(-14, ki6.M0(2131752765, null));
                        A9.N(wi2Var.K.edit_username);
                        A9.i = 1;
                        arrayList4.add(A9);
                    }
                    String M05 = ki6.M0(2131752782, null);
                    StringBuilder sb3 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights5 = wi2Var.K;
                    sb3.append((tL_businessBotRights5.view_gifts ? 1 : 0) + (tL_businessBotRights5.sell_gifts ? 1 : 0) + (tL_businessBotRights5.change_gift_settings ? 1 : 0) + (tL_businessBotRights5.transfer_and_upgrade_gifts ? 1 : 0) + (tL_businessBotRights5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    kic o3 = kic.o(-15, M05, sb3.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights6 = wi2Var.K;
                    o3.N(tL_businessBotRights6.view_gifts && tL_businessBotRights6.sell_gifts && tL_businessBotRights6.change_gift_settings && tL_businessBotRights6.transfer_and_upgrade_gifts && tL_businessBotRights6.transfer_stars);
                    o3.f = !wi2Var.S;
                    final byte b11 = 3;
                    o3.E = new View.OnClickListener() { // from class: ri2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b11;
                            wi2 wi2Var2 = wi2Var;
                            switch (b72) {
                                case 0:
                                    wi2Var2.N = null;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = wi2Var2.K;
                                    if (tL_businessBotRights32.reply && tL_businessBotRights32.read_messages && tL_businessBotRights32.delete_received_messages && tL_businessBotRights32.delete_sent_messages) {
                                        tL_businessBotRights32.delete_sent_messages = false;
                                        tL_businessBotRights32.delete_received_messages = false;
                                        tL_businessBotRights32.read_messages = false;
                                        tL_businessBotRights32.reply = false;
                                    } else {
                                        tL_businessBotRights32.delete_sent_messages = true;
                                        tL_businessBotRights32.delete_received_messages = true;
                                        tL_businessBotRights32.read_messages = true;
                                        tL_businessBotRights32.reply = true;
                                    }
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = wi2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        wi2Var2.a0(-14, true, new pi2(wi2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = wi2Var2.K;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        wi2Var2.a0(-17, true, new pi2(wi2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        break;
                                    }
                                default:
                                    wi2Var2.K.manage_stories = !r4.manage_stories;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o3);
                    if (wi2Var.S) {
                        kic A10 = kic.A(-16, ki6.M0(2131752777, null));
                        A10.N(wi2Var.K.view_gifts);
                        A10.i = 1;
                        arrayList4.add(A10);
                        kic A11 = kic.A(-17, ki6.M0(2131752781, null));
                        A11.N(wi2Var.K.sell_gifts);
                        A11.i = 1;
                        arrayList4.add(A11);
                        kic A12 = kic.A(-18, ki6.M0(2131752780, null));
                        A12.N(wi2Var.K.change_gift_settings);
                        A12.i = 1;
                        arrayList4.add(A12);
                        kic A13 = kic.A(-19, ki6.M0(2131752779, null));
                        A13.N(wi2Var.K.transfer_and_upgrade_gifts);
                        A13.i = 1;
                        arrayList4.add(A13);
                        kic A14 = kic.A(-20, ki6.M0(2131752778, null));
                        A14.N(wi2Var.K.transfer_stars);
                        A14.i = 1;
                        arrayList4.add(A14);
                    }
                    kic o4 = kic.o(-21, ki6.M0(2131752764, null), "");
                    o4.N(wi2Var.K.manage_stories);
                    final byte b12 = 4;
                    o4.E = new View.OnClickListener() { // from class: ri2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b12;
                            wi2 wi2Var2 = wi2Var;
                            switch (b72) {
                                case 0:
                                    wi2Var2.N = null;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = wi2Var2.K;
                                    if (tL_businessBotRights32.reply && tL_businessBotRights32.read_messages && tL_businessBotRights32.delete_received_messages && tL_businessBotRights32.delete_sent_messages) {
                                        tL_businessBotRights32.delete_sent_messages = false;
                                        tL_businessBotRights32.delete_received_messages = false;
                                        tL_businessBotRights32.read_messages = false;
                                        tL_businessBotRights32.reply = false;
                                    } else {
                                        tL_businessBotRights32.delete_sent_messages = true;
                                        tL_businessBotRights32.delete_received_messages = true;
                                        tL_businessBotRights32.read_messages = true;
                                        tL_businessBotRights32.reply = true;
                                    }
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = wi2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        wi2Var2.a0(-14, true, new pi2(wi2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = wi2Var2.K;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        wi2Var2.a0(-17, true, new pi2(wi2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        break;
                                    }
                                default:
                                    wi2Var2.K.manage_stories = !r4.manage_stories;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o4);
                    vjcVar2.U();
                    arrayList4.add(kic.D(-4, null));
                    arrayList4.add(kic.D(-5, null));
                    arrayList4.add(kic.D(-6, null));
                    arrayList4.add(kic.D(-7, null));
                    break;
                }
                break;
            case 6:
                ((yt4) this.b).T(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                break;
            case 7:
                vp2 vp2Var = (vp2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                arrayList5.add(kic.G(0, bm.M(12.0f)));
                arrayList5.add(kic.j(1, vp2Var.Q1));
                arrayList5.add(kic.G(2, bm.M(12.0f)));
                arrayList5.add(kic.u(3, ki6.M0(2131751906, null)));
                vp2Var.T1 = arrayList5.size();
                String M06 = ki6.M0(2131751905, null);
                boolean z3 = vp2Var.S1;
                kic z4 = kic.z(uv7.g2, M06, ki6.M0(z3 ? 2131751904 : 2131751903, null));
                z4.N(!vp2Var.P1);
                arrayList5.add(z4);
                kic z5 = kic.z(uv7.f2, ki6.M0(2131751909, null), ki6.M0(z3 ? 2131751908 : 2131751907, null));
                z5.N(vp2Var.P1);
                arrayList5.add(z5);
                arrayList5.add(kic.D(6, ki6.M0(2131751910, null)));
                break;
            case 8:
                ((ArrayList) obj).add(kic.j(0, ((jq2) this.b).O1));
                break;
            case 9:
                ((tq2) this.b).w.c((ArrayList) obj);
                break;
            case 10:
                tw2 tw2Var = (tw2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                TLRPC.User X1 = tw2Var.getMessagesController().X1(Long.valueOf(tw2Var.I));
                arrayList6.add(kic.k(tw2Var.W));
                arrayList6.add(kic.k(tw2Var.b));
                arrayList6.add(kic.k(tw2Var.c));
                if (TextUtils.isEmpty(tw2Var.c0())) {
                    arrayList6.add(kic.E(bm.J2(bm.V2(ki6.M0(2131748120, null)), wlc.k(X1, true), "%1$s")));
                } else if (tw2Var.L) {
                    arrayList6.add(kic.E(bm.V2(ki6.a0("MobileVisibleInfo", null, 2131748119, wlc.k(X1, true)))));
                } else {
                    arrayList6.add(kic.E(null));
                }
                if (tw2Var.J && tw2Var.L) {
                    kic i10 = kic.i(2, ki6.M0(2131754440, null));
                    i10.N(tw2Var.Y);
                    arrayList6.add(i10);
                    arrayList6.add(kic.E(ki6.a0(null, null, 2131754439, wlc.k(X1, true))));
                }
                arrayList6.add(kic.k(tw2Var.d));
                arrayList6.add(kic.E(ki6.M0(2131754387, null)));
                if (!tw2Var.J) {
                    TLRPC.UserFull Y1 = tw2Var.getMessagesController().Y1(tw2Var.I);
                    if (Y1 != null && Y1.birthday == null) {
                        arrayList6.add(kic.k(tw2Var.G));
                    }
                    arrayList6.add(kic.k(tw2Var.y));
                    arrayList6.add(kic.k(tw2Var.E));
                    if (X1 != null && (userProfilePhoto = X1.photo) != null && userProfilePhoto.personal) {
                        arrayList6.add(kic.k(tw2Var.F));
                    }
                    arrayList6.add(kic.E(null));
                    kic e = kic.e(1, ki6.M0(2131751511, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(kic.E(null));
                if (tw2Var.Z) {
                    bm.f3(new iw2(tw2Var, X1, b6));
                    tw2Var.Z = false;
                    bm.g3(new gw2(tw2Var, b5), 200L);
                    break;
                }
                break;
            case 11:
                ((iz2) this.b).f((Bitmap) obj, (Bitmap) obj2);
                break;
            case 12:
                ez2 ez2Var = (ez2) this.b;
                CharSequence charSequence = (CharSequence) obj;
                cnc cncVar = (cnc) obj2;
                iz2 iz2Var = ez2Var.a;
                gz2 gz2Var = iz2Var.l;
                if (gz2Var != null) {
                    gz2Var.i(charSequence, TextUtils.join("", iz2Var.o), cncVar != null ? new ux1(ez2Var, cncVar, b4) : null);
                    if (cncVar == null) {
                        iz2Var.d();
                        break;
                    }
                }
                break;
            case 13:
                i13 i13Var = (i13) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                ArrayList arrayList8 = i13Var.R1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int M = bm.M(13.0f) + ((bm.q.y - a.getCurrentActionBarHeight()) - bm.M(68.0f));
                    int M2 = bm.M(88.0f) + i13Var.c2;
                    arrayList7.add(kic.G(0, M2));
                    int i11 = M - M2;
                    int size = arrayList8.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj3 = arrayList8.get(i12);
                        i12++;
                        for (TLRPC.TL_help_country tL_help_country : (List) i13Var.Q1.get((String) obj3)) {
                            if (TextUtils.isEmpty(i13Var.T1) || uba.W0(tL_help_country, bm.L3(i13Var.T1).toLowerCase())) {
                                i11 -= bm.M(44.0f);
                                boolean containsKey = i13Var.a2.containsKey(tL_help_country.iso2);
                                int i13 = h13.b;
                                kic M3 = kic.M(h13.class);
                                M3.m = tL_help_country.iso2;
                                M3.H = tL_help_country;
                                M3.e = containsKey;
                                arrayList7.add(M3);
                            }
                        }
                    }
                    arrayList7.add(kic.G(1, Math.max(0, i11)));
                    break;
                }
                break;
            case 14:
                c43 c43Var = (c43) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                arrayList9.add(kic.k(c43Var.O1));
                arrayList9.add(kic.E(null));
                ArrayList arrayList10 = c43Var.R1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    arrayList9.add(kic.v(ki6.M0(2131749210, null)));
                    while (b6 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(b6);
                        l.getClass();
                        TLRPC.User X12 = oj7.s1(c43Var.a).X1(l);
                        if (X12 == null) {
                            break;
                        } else {
                            int i14 = eca.b;
                            kic M4 = kic.M(eca.class);
                            M4.H = X12;
                            M4.N(c43Var.S1.contains(l));
                            arrayList9.add(M4);
                            b6++;
                        }
                    }
                    break;
                }
                break;
            case 15:
                r43 r43Var = (r43) this.b;
                ArrayList arrayList11 = (ArrayList) obj;
                u1 u1Var = r43Var.X1;
                u1 u1Var2 = u1Var;
                if (u1Var == null) {
                    Context context = r43Var.getContext();
                    cyb cybVar = r43Var.H0;
                    u1 u1Var3 = new u1((byte) 6, context, false);
                    u1Var3.setOrientation(1);
                    jb9 jb9Var = new jb9(context);
                    jb9Var.setAutoRepeat(true);
                    jb9Var.f(R.raw.utyan_streaming, uv7.w1, uv7.w1, null);
                    jb9Var.d();
                    u1Var3.addView(jb9Var, l3f.t(uv7.w1, uv7.w1, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(bm.o());
                    textView.setText(ki6.a0(null, null, 2131743994, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    izb.X(textView, gyb.A6, cybVar);
                    u1Var3.addView(textView, l3f.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    izb.X(textView2, gyb.d5, cybVar);
                    textView2.setText(ki6.a0(null, null, 2131742790, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var3.addView(textView2, l3f.t(-2, -2, 1, 28, 0, 28, 17));
                    r43Var.X1 = u1Var3;
                    u1Var2 = u1Var3;
                }
                arrayList11.add(kic.k(u1Var2));
                arrayList11.add(kic.E(null));
                arrayList11.add(kic.v(ki6.M0(2131742985, null)));
                String str3 = r43Var.S1;
                String M07 = ki6.M0(2131742986, null);
                int i15 = q43.b;
                kic M5 = kic.M(q43.class);
                M5.m = str3;
                M5.o = M07;
                M5.j = false;
                M5.g = false;
                arrayList11.add(M5);
                SpannableStringBuilder spannableStringBuilder = r43Var.U1;
                String M08 = ki6.M0(2131742987, null);
                kic M6 = kic.M(q43.class);
                M6.m = spannableStringBuilder;
                M6.o = M08;
                M6.j = true;
                M6.g = false;
                arrayList11.add(M6);
                arrayList11.add(kic.E(r43Var.W1 ? ki6.M0(r43Var.O1 ? 2131742982 : 2131742983, null) : null));
                break;
            case 16:
                n73 n73Var = (n73) this.b;
                TL_wallet.currencyRates currencyrates = (TL_wallet.currencyRates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    ss9.r(tL_error2.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    break;
                } else {
                    Utilities.d.b(new m73(n73Var, currencyrates, b6));
                    break;
                }
            case 17:
                om3 om3Var = (om3) this.b;
                om3Var.R1 = (Long) obj;
                om3Var.r5();
                break;
            case 18:
                ((Runnable) this.b).run();
                break;
            case 19:
                final fn3 fn3Var = (fn3) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                int i16 = fn3Var.Q;
                bi3 bi3Var = fn3Var.k0;
                en3 en3Var = fn3Var.T;
                ArrayList arrayList13 = fn3Var.W;
                boolean z6 = fn3Var.S;
                HashSet hashSet = new HashSet();
                if (TextUtils.isEmpty(fn3Var.h0)) {
                    ArrayList arrayList14 = sy6.d0(i16).m1;
                    ArrayList arrayList15 = new ArrayList();
                    if (arrayList14 != null) {
                        for (int i17 = 0; i17 < arrayList14.size(); i17++) {
                            TLRPC.User X13 = oj7.s1(i16).X1(Long.valueOf(si3.n(((TLRPC.TL_topPeer) arrayList14.get(i17)).peer)));
                            if (X13 != null && X13.bot) {
                                arrayList15.add(X13);
                            }
                        }
                    }
                    fn3Var.a0 = arrayList12.size();
                    if (!arrayList15.isEmpty() && !z6) {
                        if (arrayList15.size() > 5) {
                            arrayList12.add(kic.t(ki6.M0(2131745460, null), ki6.M0(fn3Var.X ? 2131744974 : 2131744973, null), new View.OnClickListener() { // from class: cn3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b13 = b5;
                                    fn3 fn3Var2 = fn3Var;
                                    switch (b13) {
                                        case 0:
                                            fn3Var2.Y = !fn3Var2.Y;
                                            fn3Var2.O(true);
                                            break;
                                        default:
                                            fn3Var2.X = !fn3Var2.X;
                                            fn3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        } else {
                            arrayList12.add(kic.s(ki6.M0(2131745460, null)));
                        }
                        for (int i18 = 0; i18 < arrayList15.size() && (i18 < 5 || fn3Var.X); i18++) {
                            TLRPC.User user3 = (TLRPC.User) arrayList15.get(i18);
                            if (!hashSet.contains(Long.valueOf(user3.id))) {
                                hashSet.add(Long.valueOf(user3.id));
                                kic x = kic.x(user3);
                                x.r = true;
                                x.u = true;
                                x.I = bi3Var;
                                arrayList12.add(x);
                            }
                        }
                    }
                    hashSet.clear();
                    fn3Var.b0 = arrayList12.size();
                    ArrayList arrayList16 = en3Var.h;
                    if (!arrayList16.isEmpty()) {
                        if (!z6) {
                            arrayList12.add(kic.s(ki6.M0(2131745459, null)));
                        }
                        boolean z7 = false;
                        while (i4 < arrayList16.size()) {
                            TLRPC.User user4 = (TLRPC.User) arrayList16.get(i4);
                            if (!hashSet.contains(Long.valueOf(user4.id))) {
                                hashSet.add(Long.valueOf(user4.id));
                                kic x2 = kic.x(user4);
                                x2.r = true;
                                x2.s = true;
                                x2.u = true;
                                x2.I = bi3Var;
                                arrayList12.add(x2);
                                z7 = true;
                            }
                            i4++;
                            z7 = z7;
                        }
                        if (en3Var.c || !en3Var.e) {
                            arrayList12.add(kic.p(29));
                            arrayList12.add(kic.p(29));
                            arrayList12.add(kic.p(29));
                        }
                        z = z7 ? 1 : 0;
                    } else if (en3Var.c || !en3Var.e) {
                        if (!z6) {
                            arrayList12.add(kic.p(30));
                        }
                        arrayList12.add(kic.p(29));
                        arrayList12.add(kic.p(29));
                        arrayList12.add(kic.p(29));
                        arrayList12.add(kic.p(29));
                    }
                    if (z) {
                        arrayList12.add(kic.E(fn3Var.Z));
                        break;
                    }
                } else {
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.addAll(fn3Var.U);
                    arrayList17.addAll(fn3Var.V);
                    if (!arrayList17.isEmpty()) {
                        if (arrayList17.size() <= 5 || arrayList13.isEmpty() || z6) {
                            arrayList12.add(kic.s(ki6.M0(2131745462, null)));
                        } else {
                            arrayList12.add(kic.t(ki6.M0(2131745462, null), ki6.M0(fn3Var.Y ? 2131744974 : 2131744973, null), new View.OnClickListener() { // from class: cn3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b13 = b6;
                                    fn3 fn3Var2 = fn3Var;
                                    switch (b13) {
                                        case 0:
                                            fn3Var2.Y = !fn3Var2.Y;
                                            fn3Var2.O(true);
                                            break;
                                        default:
                                            fn3Var2.X = !fn3Var2.X;
                                            fn3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        }
                        int size2 = arrayList17.size();
                        if (!fn3Var.Y && !arrayList13.isEmpty() && !z6) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i19 = 0; i19 < size2; i19++) {
                            kic x3 = kic.x((TLObject) arrayList17.get(i19));
                            x3.u = true;
                            x3.I = bi3Var;
                            arrayList12.add(x3);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z6) {
                        arrayList12.add(kic.s(ki6.M0(2131745396, null)));
                        int size3 = arrayList13.size();
                        while (i3 < size3) {
                            Object obj4 = arrayList13.get(i3);
                            i3++;
                            kic kicVar5 = new kic(33);
                            kicVar5.H = (db7) obj4;
                            arrayList12.add(kicVar5);
                        }
                        if (fn3Var.e0) {
                            arrayList12.add(kic.p(1));
                            break;
                        }
                    }
                }
                break;
            case 20:
                b(obj, obj2);
                break;
            case 21:
                c(obj, obj2);
                break;
            case 22:
                kz3 kz3Var = (kz3) this.b;
                String str4 = (String) obj;
                b04 b04Var = kz3Var.r;
                b04Var.h1 = str4;
                b04Var.i1 = ((Integer) obj2).intValue();
                kz3Var.c.G(str4);
                break;
            case 23:
                d(obj, obj2);
                break;
            case 24:
                e(obj, obj2);
                break;
            case 25:
                f(obj, obj2);
                break;
            case 26:
                g(obj, obj2);
                break;
            case 27:
                h(obj, obj2);
                break;
            case 28:
                i(obj, obj2);
                break;
            default:
                FragmentContextView fragmentContextView = (FragmentContextView) this.b;
                float[] fArr = FragmentContextView.W0;
                fragmentContextView.A0 = !((Boolean) obj2).booleanValue();
                MediaController y5 = MediaController.y();
                boolean z8 = fragmentContextView.W;
                x7 x7Var = fragmentContextView.I;
                float floatValue = ((Float) obj).floatValue();
                x7Var.getClass();
                y5.k0(z8, (floatValue * 2.8f) + 0.2f);
                break;
        }
    }
}
