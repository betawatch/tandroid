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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pc2 implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pc2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void b(Object obj, Object obj2) {
        final nfa nfaVar = (nfa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = nfaVar.V;
        ArrayList arrayList3 = nfaVar.b0;
        int i = nfaVar.T;
        final byte b = 0;
        int i2 = 0;
        final byte b2 = 1;
        if (TextUtils.isEmpty(nfaVar.h0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    arrayList.add(htc.t(xo6.M0(2131745298, null), xo6.M0(nfaVar.a0 ? 2131744893 : 2131744892, null), new View.OnClickListener() { // from class: zq3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b;
                            nfa nfaVar2 = nfaVar;
                            switch (b3) {
                                case 0:
                                    nfaVar2.a0 = !nfaVar2.a0;
                                    nfaVar2.O(true);
                                    if (nfaVar2.a0) {
                                        cn.x1(nfaVar2.j0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                                default:
                                    nfaVar2.Z = !nfaVar2.Z;
                                    nfaVar2.O(true);
                                    if (nfaVar2.Z) {
                                        cn.x1(nfaVar2.j0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                            }
                        }
                    }));
                } else {
                    arrayList.add(htc.s(xo6.M0(2131745298, null)));
                }
                int size = arrayList3.size();
                if (!nfaVar.a0) {
                    size = Math.min(5, size);
                }
                for (int i3 = 0; i3 < size; i3++) {
                    htc x = htc.x((TLObject) arrayList3.get(i3));
                    x.J = true;
                    arrayList.add(x);
                }
            }
            HashMap hashMap = pq7.v1(i).W4;
            qp7 qp7Var = hashMap == null ? null : (qp7) hashMap.get(0L);
            if (qp7Var == null) {
                arrayList.add(htc.p(30));
                arrayList.add(htc.p(29));
                arrayList.add(htc.p(29));
                arrayList.add(htc.p(29));
                arrayList.add(htc.p(29));
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = qp7Var.b;
            int size2 = arrayList5.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj3 = arrayList5.get(i4);
                i4++;
                TLObject tLObject = (TLObject) obj3;
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(chat.id));
                    if (hh2.r0(chat) && (N0 == null || hh2.r0(N0))) {
                        arrayList4.add(chat);
                    }
                }
            }
            if (!arrayList4.isEmpty()) {
                arrayList.add(htc.s(xo6.M0(2131745270, null)));
            }
            int size3 = arrayList4.size();
            while (i2 < size3) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                arrayList.add(htc.x((TLRPC.Chat) obj4));
            }
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = nfaVar.W;
        int size4 = arrayList7.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj5 = arrayList7.get(i5);
            i5++;
            TLRPC.Chat chat2 = (TLRPC.Chat) obj5;
            TLRPC.Chat N02 = pq7.v1(i).N0(Long.valueOf(chat2.id));
            if (hh2.r0(chat2) && (N02 == null || hh2.r0(N02))) {
                arrayList6.add(chat2);
            }
        }
        ArrayList arrayList8 = nfaVar.X;
        int size5 = arrayList8.size();
        int i6 = 0;
        while (i6 < size5) {
            Object obj6 = arrayList8.get(i6);
            i6++;
            TLRPC.Chat chat3 = (TLRPC.Chat) obj6;
            TLRPC.Chat N03 = pq7.v1(i).N0(Long.valueOf(chat3.id));
            if (hh2.r0(chat3) && (N03 == null || hh2.r0(N03))) {
                arrayList6.add(chat3);
            }
        }
        ArrayList arrayList9 = nfaVar.Y;
        int size6 = arrayList9.size();
        int i7 = 0;
        while (i7 < size6) {
            Object obj7 = arrayList9.get(i7);
            i7++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj7;
            TLRPC.Chat N04 = pq7.v1(i).N0(Long.valueOf(chat4.id));
            if (hh2.r0(chat4) && (N04 == null || hh2.r0(N04))) {
                arrayList6.add(chat4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() <= 5 || arrayList2.isEmpty()) {
                arrayList.add(htc.s(xo6.M0(2131745373, null)));
            } else {
                arrayList.add(htc.t(xo6.M0(2131745373, null), xo6.M0(nfaVar.Z ? 2131744893 : 2131744892, null), new View.OnClickListener() { // from class: zq3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        nfa nfaVar2 = nfaVar;
                        switch (b3) {
                            case 0:
                                nfaVar2.a0 = !nfaVar2.a0;
                                nfaVar2.O(true);
                                if (nfaVar2.a0) {
                                    cn.x1(nfaVar2.j0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                            default:
                                nfaVar2.Z = !nfaVar2.Z;
                                nfaVar2.O(true);
                                if (nfaVar2.Z) {
                                    cn.x1(nfaVar2.j0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                        }
                    }
                }));
            }
            int size7 = arrayList6.size();
            if (!nfaVar.Z && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i8 = 0; i8 < size7; i8++) {
                arrayList.add(htc.x((TLObject) arrayList6.get(i8)));
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.add(htc.s(xo6.M0(2131745315, null)));
        int size8 = arrayList2.size();
        while (b < size8) {
            Object obj8 = arrayList2.get(b);
            htc htcVar = new htc(33);
            htcVar.H = (fi7) obj8;
            arrayList.add(htcVar);
            b++;
        }
        if (nfaVar.e0) {
            arrayList.add(htc.p(1));
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) obj2;
        lfa lfaVar = (lfa) ((es3) this.b);
        gq3 gq3Var = lfaVar.M0;
        cn.x1(gq3Var.getParentActivity().getCurrentFocus());
        g76 L = g76.L(gq3Var, (tc9) obj);
        if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info) || !TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
            g76 M = L.M();
            M.b(R.drawable.ic_ab_back, xo6.M0(2131753710, null), new yq1(L, (byte) 7), false);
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
            L.b(R.drawable.msg_channel, xo6.M0(2131744698, null), new u30(L, M, (byte) 11), false);
        }
        L.b(R.drawable.msg_info, xo6.M0(2131754939, null), new q69((Object) lfaVar, (Object) gq3Var, (Object) lfaVar.N0, (Object) L, (byte) 14), false);
        L.b(R.drawable.msg_block2, xo6.M0(2131745793, null), new q69((Object) lfaVar, (Object) gq3Var, (Object) tL_sponsoredPeer, (Object) L, (byte) 15), false);
        L.k();
        L.b(R.drawable.msg_cancel, xo6.M0(2131745881, null), new dd9(lfaVar, gq3Var, L, (byte) 22), false);
        L.Y(xo6.a0 ? 3 : 5);
        L.q0 = true;
        L.t = false;
        L.c0();
    }

    private final void d(Object obj, Object obj2) {
        s34 s34Var = (s34) this.b;
        String str = (String) obj;
        d44 d44Var = s34Var.s;
        d44Var.k1 = str;
        d44Var.l1 = ((Integer) obj2).intValue();
        s34Var.c.D(str);
    }

    private final void e(Object obj, Object obj2) {
        p94 p94Var = (p94) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        y84 y84Var = p94Var.V1;
        if (y84Var == null || !(y84Var.getDrawable() instanceof gw2)) {
            return;
        }
        gw2 gw2Var = (gw2) p94Var.V1.getDrawable();
        int intValue = num.intValue();
        int intValue2 = num2.intValue();
        hw2 hw2Var = gw2Var.c;
        if (hw2Var.a != intValue) {
            hw2 hw2Var2 = gw2Var.g;
            if (hw2Var2 != null) {
                gw2Var.c = hw2Var2;
                hw2Var = hw2Var2;
            }
            if (hw2Var.a != intValue) {
                hw2Var = new hw2(intValue, hw2Var.b ? 1 : 0);
            }
            gw2Var.g = hw2Var;
            io ioVar = gw2Var.e;
            if (ioVar != null) {
                ioVar.f(true, 0.0f);
            }
        }
        hw2 hw2Var3 = gw2Var.d;
        if (hw2Var3.a != intValue2) {
            hw2 hw2Var4 = gw2Var.h;
            if (hw2Var4 != null) {
                gw2Var.d = hw2Var4;
                hw2Var3 = hw2Var4;
            }
            if (hw2Var3.a != intValue2) {
                hw2Var3 = new hw2(intValue2, hw2Var3.b ? 1 : 0);
            }
            gw2Var.h = hw2Var3;
            io ioVar2 = gw2Var.f;
            if (ioVar2 != null) {
                ioVar2.f(true, 0.0f);
            }
        }
        gw2Var.invalidateSelf();
        String str = (String) p94Var.V1.getTag();
        if (num.intValue() == -1 && num2.intValue() == -1) {
            u24.j.remove(str);
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(num.intValue() >= 0 ? (String) iw2.a.get(num.intValue()) : "");
            sb.append("\u200d");
            sb.append(num2.intValue() >= 0 ? (String) iw2.a.get(num2.intValue()) : "");
            u24.j.put(str, sb.toString());
        }
        u24.r();
    }

    private final void f(Object obj, Object obj2) {
        p84 p84Var = (p84) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = p84Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            i84 i84Var = (i84) obj3;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = i84Var.b;
            if (tL_messages_stickerSet != null) {
                boolean z = tL_messages_stickerSet.set.id == p84Var.d;
                int i2 = r84.b;
                htc M = htc.M(r84.class);
                long j = tL_messages_stickerSet.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = tL_messages_stickerSet;
                M.e = z;
                arrayList.add(M);
            } else {
                TLRPC.StickerSetCovered stickerSetCovered = i84Var.a;
                if (stickerSetCovered != null) {
                    arrayList.add(r84.i(stickerSetCovered, i84Var, stickerSetCovered.set.id == p84Var.d));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        k94 k94Var = (k94) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = k94Var.I;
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
                boolean z = tL_messages_stickerSet.set.id == k94Var.d;
                int i2 = r84.b;
                htc M = htc.M(r84.class);
                long j = tL_messages_stickerSet.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = tL_messages_stickerSet;
                M.e = z;
                arrayList.add(M);
            }
        }
        ArrayList arrayList3 = k94Var.N;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            i84 i84Var = (i84) obj4;
            TLRPC.StickerSet stickerSet = i84Var.c;
            if (longSparseIntArray.indexOfKey(stickerSet.id) < 0) {
                longSparseIntArray.append(stickerSet.id, 1);
                arrayList.add(r84.i(i84Var.a, i84Var, stickerSet.id == k94Var.d));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        ia4 ia4Var = (ia4) this.b;
        ArrayList arrayList = (ArrayList) obj;
        String M0 = xo6.M0(2131743435, null);
        htc htcVar = new htc(2);
        htcVar.m = M0;
        htcVar.k = R.raw.topics_top;
        arrayList.add(htcVar);
        htc i = htc.i(1, xo6.M0(2131743438, null));
        i.N(ia4Var.c);
        arrayList.add(i);
        if (ia4Var.c) {
            arrayList.add(htc.E(null));
            arrayList.add(htc.v(xo6.M0(2131743434, null)));
            lq3 lq3Var = new lq3(ia4Var, (byte) 7);
            int i2 = ga4.b;
            htc M = htc.M(ga4.class);
            M.d = 2;
            M.H = lq3Var;
            M.A = ia4Var.e ? 2 : ia4Var.d ? 0 : 1;
            arrayList.add(M);
            arrayList.add(htc.E(xo6.M0(2131743433, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        iq5 iq5Var = (iq5) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(htc.k(iq5Var.S1));
        arrayList.add(se4.i(xo6.M0(2131750790, null), xo6.M0(2131750791, null), R.drawable.msg_gift_premium));
        arrayList.add(se4.i(xo6.M0(2131750788, null), cn.H2(cn.R2(xo6.M0(2131750789, null), -1, 0, new j24((Object) iq5Var, (byte) 16), null), true), R.drawable.msg_bot));
        arrayList.add(se4.i(xo6.M0(2131750786, null), xo6.M0(2131750787, null), R.drawable.menu_unlock));
        arrayList.add(se4.i(xo6.M0(2131750784, null), xo6.M0(2131750785, null), R.drawable.menu_feature_paid));
        arrayList.add(htc.F(cn.M(68.0f)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dyc
    public final void a(Object obj, Object obj2) {
        int i;
        byte b;
        byte b2;
        byte b3;
        TLRPC.UserProfilePhoto userProfilePhoto;
        final byte b4 = 1;
        final byte b5 = 0;
        int i2 = 0;
        int i3 = 0;
        r2 = false;
        boolean z = false;
        switch (this.a) {
            case 0:
                vc2 vc2Var = (vc2) this.b;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = vc2Var.J;
                g5c g5cVar = vc2Var.e;
                if (g5cVar != null && vc2Var.f != null) {
                    arrayList.add(htc.j(1, g5cVar));
                    arrayList.add(htc.l(2, vc2Var.f));
                    int i4 = vc2Var.c0;
                    if (i4 == 1 || i4 == 0 || vc2Var.a) {
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            View view = (View) arrayList2.get(i5);
                            arrayList.add(((Boolean) vc2Var.K.get(i5)).booleanValue() ? htc.l(i5 + 100, view) : htc.j(i5 + 100, view));
                        }
                        break;
                    }
                }
                break;
            case 1:
                jd2 jd2Var = (jd2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    d61.b0(jd2Var).g0(tL_error, false);
                }
                cn.F2(jd2Var.o0);
                cn.F2(jd2Var.l0);
                cn.F2(jd2Var.n0);
                break;
            case 2:
                oj2 oj2Var = (oj2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    oj2Var.getMessagesController().d4(updates, false);
                    break;
                }
                break;
            case 3:
                cn.h3(new rj2((qk2) this.b, (byte) 1), 1000L);
                break;
            case 4:
                uk2 uk2Var = (uk2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                suc sucVar = (suc) obj2;
                sucVar.J = true;
                arrayList3.add(htc.l(-5, uk2Var.U1));
                TL_account.TL_connectedBot tL_connectedBot = uk2Var.R1;
                if (tL_connectedBot != null) {
                    if (TLObject.hasFlag(tL_connectedBot.flags, 1) || TLObject.hasFlag(tL_connectedBot.flags, 2) || TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                        arrayList3.add(htc.v(xo6.M0(2131745112, null)));
                        if (TLObject.hasFlag(tL_connectedBot.flags, 1)) {
                            arrayList3.add(htc.f(xo6.M0(2131745109, null), tL_connectedBot.device, 1));
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                            i = 2;
                            arrayList3.add(htc.f(xo6.M0(2131745108, null), tL_connectedBot.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, i)) {
                            arrayList3.add(htc.f(xo6.M0(2131745110, null), xo6.x(tL_connectedBot.date, false), 3));
                        }
                        arrayList3.add(htc.E(null));
                    }
                    sucVar.V();
                    arrayList3.add(htc.v(xo6.M0(2131752762, null)));
                    htc y = htc.y(-1, xo6.M0(2131752724, null));
                    y.N(uk2Var.Z1);
                    arrayList3.add(y);
                    int i6 = uk2.e2;
                    htc y2 = htc.y(-2, xo6.M0(2131752719, null));
                    y2.N(!uk2Var.Z1);
                    arrayList3.add(y2);
                    sucVar.U();
                    arrayList3.add(htc.E(null));
                    u71 u71Var = uk2Var.T1;
                    if (u71Var != null) {
                        u71Var.a(arrayList3, sucVar, true);
                    }
                    arrayList3.add(htc.E(xo6.M0(2131752761, null)));
                    break;
                }
                break;
            case 5:
                final dl2 dl2Var = (dl2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                suc sucVar2 = (suc) obj2;
                LongSparseArray longSparseArray = dl2Var.R;
                String M0 = xo6.M0(2131752726, null);
                String M02 = xo6.M0(2131752725, null);
                htc htcVar = new htc(2);
                htcVar.m = M0;
                htcVar.p = M02;
                htcVar.n = "tg_superplaceholders_android_2";
                htcVar.o = "🤖🏝️";
                htcVar.A = j38.E1;
                arrayList4.add(htcVar);
                if (dl2Var.Q != null) {
                    sucVar2.V();
                    long j = dl2Var.Q.id;
                    htc htcVar2 = new htc(13);
                    htcVar2.y = j;
                    htcVar2.N(true);
                    htcVar2.E = new View.OnClickListener() { // from class: yk2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b6 = b5;
                            dl2 dl2Var2 = dl2Var;
                            switch (b6) {
                                case 0:
                                    dl2Var2.Q = null;
                                    dl2Var2.c.j3.O(true);
                                    dl2Var2.h0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights = dl2Var2.N;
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
                                    dl2Var2.c.j3.O(true);
                                    dl2Var2.h0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights2 = dl2Var2.N;
                                    if (!tL_businessBotRights2.edit_name || !tL_businessBotRights2.edit_bio || !tL_businessBotRights2.edit_profile_photo || !tL_businessBotRights2.edit_username) {
                                        dl2Var2.g0(-14, true, new wk2(dl2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights2.edit_username = false;
                                        tL_businessBotRights2.edit_profile_photo = false;
                                        tL_businessBotRights2.edit_bio = false;
                                        tL_businessBotRights2.edit_name = false;
                                        dl2Var2.c.j3.O(true);
                                        dl2Var2.h0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = dl2Var2.N;
                                    if (!tL_businessBotRights3.view_gifts || !tL_businessBotRights3.sell_gifts || !tL_businessBotRights3.change_gift_settings || !tL_businessBotRights3.transfer_and_upgrade_gifts || !tL_businessBotRights3.transfer_stars) {
                                        dl2Var2.g0(-17, true, new wk2(dl2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights3.transfer_stars = false;
                                        tL_businessBotRights3.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights3.change_gift_settings = false;
                                        tL_businessBotRights3.sell_gifts = false;
                                        tL_businessBotRights3.view_gifts = false;
                                        dl2Var2.c.j3.O(true);
                                        dl2Var2.h0(true);
                                        break;
                                    }
                                default:
                                    dl2Var2.N.manage_stories = !r4.manage_stories;
                                    dl2Var2.c.j3.O(true);
                                    dl2Var2.h0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(htcVar2);
                    sucVar2.U();
                    b = 1;
                } else {
                    sucVar2.V();
                    arrayList4.add(htc.k(dl2Var.e));
                    longSparseArray.clear();
                    int i7 = 0;
                    byte b6 = 0;
                    while (i7 < dl2Var.d.d.size()) {
                        TLObject tLObject = (TLObject) dl2Var.d.d.get(i7);
                        if (tLObject instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) tLObject;
                            if (user.bot) {
                                byte b7 = b4;
                                long j2 = user.id;
                                b3 = b7;
                                String str = dl2Var.H;
                                htc htcVar3 = new htc(13);
                                htcVar3.y = j2;
                                htcVar3.o = str;
                                arrayList4.add(htcVar3);
                                longSparseArray.put(user.id, user);
                                b6 = b3;
                                i7++;
                                b4 = b3;
                            }
                        }
                        b3 = b4;
                        i7++;
                        b4 = b3;
                    }
                    b = b4;
                    for (int i8 = 0; i8 < dl2Var.d.e.size(); i8++) {
                        TLObject tLObject2 = (TLObject) dl2Var.d.e.get(i8);
                        if (tLObject2 instanceof TLRPC.User) {
                            TLRPC.User user2 = (TLRPC.User) tLObject2;
                            if (user2.bot) {
                                long j3 = user2.id;
                                String str2 = dl2Var.H;
                                htc htcVar4 = new htc(13);
                                htcVar4.y = j3;
                                htcVar4.o = str2;
                                arrayList4.add(htcVar4);
                                longSparseArray.put(user2.id, user2);
                                b6 = b;
                            }
                        }
                    }
                    if (longSparseArray.size() > 0 || !(!TextUtils.isEmpty(dl2Var.f.getText().toString()) || dl2Var.d.e() || dl2Var.y)) {
                        b2 = b6;
                    } else {
                        arrayList4.add(htc.k(dl2Var.n));
                        b2 = b;
                    }
                    dl2Var.h.setVisibility(b2 != 0 ? 0 : 8);
                    sucVar2.U();
                }
                arrayList4.add(htc.E(xo6.M0(2131752758, null)));
                sucVar2.V();
                htc v = htc.v(xo6.M0(2131752762, null));
                v.g = dl2Var.Q != null ? b : 0;
                arrayList4.add(v);
                htc y3 = htc.y(-1, xo6.M0(2131752724, null));
                y3.N(dl2Var.M);
                y3.g = dl2Var.Q != null ? b : 0;
                arrayList4.add(y3);
                htc y4 = htc.y(-2, xo6.M0(2131752719, null));
                y4.N(!dl2Var.M);
                y4.g = dl2Var.Q != null ? b : 0;
                arrayList4.add(y4);
                sucVar2.U();
                arrayList4.add(htc.E(null));
                dl2Var.w.a(arrayList4, sucVar2, dl2Var.Q != null ? b : 0);
                arrayList4.add(htc.E(xo6.M0(2131752761, null)));
                if (dl2Var.Q != null) {
                    sucVar2.V();
                    arrayList4.add(htc.v(xo6.M0(2131752751, null)));
                    String M03 = xo6.M0(2131752738, null);
                    StringBuilder sb = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights = dl2Var.N;
                    sb.append((tL_businessBotRights.reply ? 1 : 0) + 1 + (tL_businessBotRights.read_messages ? 1 : 0) + (tL_businessBotRights.delete_sent_messages ? 1 : 0) + (tL_businessBotRights.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    htc o = htc.o(-4, M03, sb.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights2 = dl2Var.N;
                    o.N((tL_businessBotRights2.reply && tL_businessBotRights2.read_messages && tL_businessBotRights2.delete_received_messages && tL_businessBotRights2.delete_sent_messages) ? b : 0);
                    o.f = !dl2Var.T;
                    boolean z2 = b;
                    final byte b8 = z2 ? (byte) 1 : (byte) 0;
                    o.E = new View.OnClickListener() { // from class: yk2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b8;
                            dl2 dl2Var2 = dl2Var;
                            switch (b62) {
                                case 0:
                                    dl2Var2.Q = null;
                                    dl2Var2.c.j3.O(true);
                                    dl2Var2.h0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = dl2Var2.N;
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
                                    dl2Var2.c.j3.O(true);
                                    dl2Var2.h0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = dl2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        dl2Var2.g0(-14, true, new wk2(dl2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        dl2Var2.c.j3.O(true);
                                        dl2Var2.h0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = dl2Var2.N;
                                    if (!tL_businessBotRights32.view_gifts || !tL_businessBotRights32.sell_gifts || !tL_businessBotRights32.change_gift_settings || !tL_businessBotRights32.transfer_and_upgrade_gifts || !tL_businessBotRights32.transfer_stars) {
                                        dl2Var2.g0(-17, true, new wk2(dl2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights32.transfer_stars = false;
                                        tL_businessBotRights32.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights32.change_gift_settings = false;
                                        tL_businessBotRights32.sell_gifts = false;
                                        tL_businessBotRights32.view_gifts = false;
                                        dl2Var2.c.j3.O(true);
                                        dl2Var2.h0(true);
                                        break;
                                    }
                                default:
                                    dl2Var2.N.manage_stories = !r4.manage_stories;
                                    dl2Var2.c.j3.O(true);
                                    dl2Var2.h0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o);
                    if (dl2Var.T) {
                        htc A = htc.A(-5, xo6.M0(2131752740, null));
                        A.N(z2);
                        A.g = false;
                        A.i = z2 ? 1 : 0;
                        arrayList4.add(A);
                        htc A2 = htc.A(-6, xo6.M0(2131752739, null));
                        A2.N(dl2Var.N.reply);
                        A2.i = z2 ? 1 : 0;
                        arrayList4.add(A2);
                        htc A3 = htc.A(-7, xo6.M0(2131752741, null));
                        A3.N(dl2Var.N.read_messages);
                        A3.i = z2 ? 1 : 0;
                        arrayList4.add(A3);
                        htc A4 = htc.A(-8, xo6.M0(2131752742, null));
                        A4.N(dl2Var.N.delete_sent_messages);
                        A4.i = z2 ? 1 : 0;
                        arrayList4.add(A4);
                        htc A5 = htc.A(-9, xo6.M0(2131752743, null));
                        A5.N(dl2Var.N.delete_received_messages);
                        A5.i = z2 ? 1 : 0;
                        arrayList4.add(A5);
                    }
                    String M04 = xo6.M0(2131752734, null);
                    StringBuilder sb2 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights3 = dl2Var.N;
                    sb2.append((tL_businessBotRights3.edit_name ? 1 : 0) + (tL_businessBotRights3.edit_bio ? 1 : 0) + (tL_businessBotRights3.edit_profile_photo ? 1 : 0) + (tL_businessBotRights3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    htc o2 = htc.o(-10, M04, sb2.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights4 = dl2Var.N;
                    o2.N(tL_businessBotRights4.edit_name && tL_businessBotRights4.edit_bio && tL_businessBotRights4.edit_profile_photo && tL_businessBotRights4.edit_username);
                    o2.f = !dl2Var.U;
                    final byte b9 = 2;
                    o2.E = new View.OnClickListener() { // from class: yk2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b9;
                            dl2 dl2Var2 = dl2Var;
                            switch (b62) {
                                case 0:
                                    dl2Var2.Q = null;
                                    dl2Var2.c.j3.O(true);
                                    dl2Var2.h0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = dl2Var2.N;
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
                                    dl2Var2.c.j3.O(true);
                                    dl2Var2.h0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = dl2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        dl2Var2.g0(-14, true, new wk2(dl2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        dl2Var2.c.j3.O(true);
                                        dl2Var2.h0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = dl2Var2.N;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        dl2Var2.g0(-17, true, new wk2(dl2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        dl2Var2.c.j3.O(true);
                                        dl2Var2.h0(true);
                                        break;
                                    }
                                default:
                                    dl2Var2.N.manage_stories = !r4.manage_stories;
                                    dl2Var2.c.j3.O(true);
                                    dl2Var2.h0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o2);
                    if (dl2Var.U) {
                        htc A6 = htc.A(-11, xo6.M0(2131752736, null));
                        A6.N(dl2Var.N.edit_name);
                        A6.i = 1;
                        arrayList4.add(A6);
                        htc A7 = htc.A(-12, xo6.M0(2131752737, null));
                        A7.N(dl2Var.N.edit_bio);
                        A7.i = 1;
                        arrayList4.add(A7);
                        htc A8 = htc.A(-13, xo6.M0(2131752735, null));
                        A8.N(dl2Var.N.edit_profile_photo);
                        A8.i = 1;
                        arrayList4.add(A8);
                        htc A9 = htc.A(-14, xo6.M0(2131752733, null));
                        A9.N(dl2Var.N.edit_username);
                        A9.i = 1;
                        arrayList4.add(A9);
                    }
                    String M05 = xo6.M0(2131752750, null);
                    StringBuilder sb3 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights5 = dl2Var.N;
                    sb3.append((tL_businessBotRights5.view_gifts ? 1 : 0) + (tL_businessBotRights5.sell_gifts ? 1 : 0) + (tL_businessBotRights5.change_gift_settings ? 1 : 0) + (tL_businessBotRights5.transfer_and_upgrade_gifts ? 1 : 0) + (tL_businessBotRights5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    htc o3 = htc.o(-15, M05, sb3.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights6 = dl2Var.N;
                    o3.N(tL_businessBotRights6.view_gifts && tL_businessBotRights6.sell_gifts && tL_businessBotRights6.change_gift_settings && tL_businessBotRights6.transfer_and_upgrade_gifts && tL_businessBotRights6.transfer_stars);
                    o3.f = !dl2Var.V;
                    final byte b10 = 3;
                    o3.E = new View.OnClickListener() { // from class: yk2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b10;
                            dl2 dl2Var2 = dl2Var;
                            switch (b62) {
                                case 0:
                                    dl2Var2.Q = null;
                                    dl2Var2.c.j3.O(true);
                                    dl2Var2.h0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = dl2Var2.N;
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
                                    dl2Var2.c.j3.O(true);
                                    dl2Var2.h0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = dl2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        dl2Var2.g0(-14, true, new wk2(dl2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        dl2Var2.c.j3.O(true);
                                        dl2Var2.h0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = dl2Var2.N;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        dl2Var2.g0(-17, true, new wk2(dl2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        dl2Var2.c.j3.O(true);
                                        dl2Var2.h0(true);
                                        break;
                                    }
                                default:
                                    dl2Var2.N.manage_stories = !r4.manage_stories;
                                    dl2Var2.c.j3.O(true);
                                    dl2Var2.h0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o3);
                    if (dl2Var.V) {
                        htc A10 = htc.A(-16, xo6.M0(2131752745, null));
                        A10.N(dl2Var.N.view_gifts);
                        A10.i = 1;
                        arrayList4.add(A10);
                        htc A11 = htc.A(-17, xo6.M0(2131752749, null));
                        A11.N(dl2Var.N.sell_gifts);
                        A11.i = 1;
                        arrayList4.add(A11);
                        htc A12 = htc.A(-18, xo6.M0(2131752748, null));
                        A12.N(dl2Var.N.change_gift_settings);
                        A12.i = 1;
                        arrayList4.add(A12);
                        htc A13 = htc.A(-19, xo6.M0(2131752747, null));
                        A13.N(dl2Var.N.transfer_and_upgrade_gifts);
                        A13.i = 1;
                        arrayList4.add(A13);
                        htc A14 = htc.A(-20, xo6.M0(2131752746, null));
                        A14.N(dl2Var.N.transfer_stars);
                        A14.i = 1;
                        arrayList4.add(A14);
                    }
                    htc o4 = htc.o(-21, xo6.M0(2131752732, null), "");
                    o4.N(dl2Var.N.manage_stories);
                    final byte b11 = 4;
                    o4.E = new View.OnClickListener() { // from class: yk2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b11;
                            dl2 dl2Var2 = dl2Var;
                            switch (b62) {
                                case 0:
                                    dl2Var2.Q = null;
                                    dl2Var2.c.j3.O(true);
                                    dl2Var2.h0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = dl2Var2.N;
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
                                    dl2Var2.c.j3.O(true);
                                    dl2Var2.h0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = dl2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        dl2Var2.g0(-14, true, new wk2(dl2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        dl2Var2.c.j3.O(true);
                                        dl2Var2.h0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = dl2Var2.N;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        dl2Var2.g0(-17, true, new wk2(dl2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        dl2Var2.c.j3.O(true);
                                        dl2Var2.h0(true);
                                        break;
                                    }
                                default:
                                    dl2Var2.N.manage_stories = !r4.manage_stories;
                                    dl2Var2.c.j3.O(true);
                                    dl2Var2.h0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o4);
                    sucVar2.U();
                    arrayList4.add(htc.D(-4, null));
                    arrayList4.add(htc.D(-5, null));
                    arrayList4.add(htc.D(-6, null));
                    arrayList4.add(htc.D(-7, null));
                    break;
                }
                break;
            case 6:
                ((ct4) this.b).j0(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                break;
            case 7:
                cs2 cs2Var = (cs2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                arrayList5.add(htc.G(0, cn.M(12.0f)));
                arrayList5.add(htc.j(1, cs2Var.T1));
                arrayList5.add(htc.G(2, cn.M(12.0f)));
                arrayList5.add(htc.u(3, xo6.M0(2131751870, null)));
                cs2Var.W1 = arrayList5.size();
                String M06 = xo6.M0(2131751869, null);
                boolean z3 = cs2Var.V1;
                htc z4 = htc.z(j38.g2, M06, xo6.M0(z3 ? 2131751868 : 2131751867, null));
                z4.N(!cs2Var.S1);
                arrayList5.add(z4);
                htc z5 = htc.z(j38.f2, xo6.M0(2131751873, null), xo6.M0(z3 ? 2131751872 : 2131751871, null));
                z5.N(cs2Var.S1);
                arrayList5.add(z5);
                arrayList5.add(htc.D(6, xo6.M0(2131751874, null)));
                break;
            case 8:
                ((ArrayList) obj).add(htc.j(0, ((rs2) this.b).R1));
                break;
            case 9:
                ((ct2) this.b).w.c((ArrayList) obj);
                break;
            case 10:
                bz2 bz2Var = (bz2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                TLRPC.User a2 = bz2Var.getMessagesController().a2(Long.valueOf(bz2Var.L));
                arrayList6.add(htc.k(bz2Var.Z));
                arrayList6.add(htc.k(bz2Var.b));
                arrayList6.add(htc.k(bz2Var.c));
                if (TextUtils.isEmpty(bz2Var.i0())) {
                    arrayList6.add(htc.E(cn.K2(cn.W2(xo6.M0(2131748040, null)), uwc.k(a2, true), "%1$s")));
                } else if (bz2Var.O) {
                    arrayList6.add(htc.E(cn.W2(xo6.a0("MobileVisibleInfo", null, 2131748039, uwc.k(a2, true)))));
                } else {
                    arrayList6.add(htc.E(null));
                }
                if (bz2Var.M && bz2Var.O) {
                    htc i9 = htc.i(2, xo6.M0(2131754440, null));
                    i9.N(bz2Var.b0);
                    arrayList6.add(i9);
                    arrayList6.add(htc.E(xo6.a0(null, null, 2131754439, uwc.k(a2, true))));
                }
                arrayList6.add(htc.k(bz2Var.d));
                arrayList6.add(htc.E(xo6.M0(2131754387, null)));
                if (!bz2Var.M) {
                    TLRPC.UserFull b22 = bz2Var.getMessagesController().b2(bz2Var.L);
                    if (b22 != null && b22.birthday == null) {
                        arrayList6.add(htc.k(bz2Var.J));
                    }
                    arrayList6.add(htc.k(bz2Var.y));
                    arrayList6.add(htc.k(bz2Var.H));
                    if (a2 != null && (userProfilePhoto = a2.photo) != null && userProfilePhoto.personal) {
                        arrayList6.add(htc.k(bz2Var.I));
                    }
                    arrayList6.add(htc.E(null));
                    htc e = htc.e(1, xo6.M0(2131751475, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(htc.E(null));
                if (bz2Var.c0) {
                    cn.g3(new ry2(bz2Var, a2, b5));
                    bz2Var.c0 = false;
                    cn.h3(new py2(bz2Var, b4), 200L);
                    break;
                }
                break;
            case 11:
                ((p13) this.b).f((Bitmap) obj, (Bitmap) obj2);
                break;
            case 12:
                l13 l13Var = (l13) this.b;
                CharSequence charSequence = (CharSequence) obj;
                kyc kycVar = (kyc) obj2;
                p13 p13Var = l13Var.a;
                n13 n13Var = p13Var.l;
                if (n13Var != null) {
                    n13Var.m(charSequence, TextUtils.join("", p13Var.o), kycVar != null ? new ww1(l13Var, kycVar, (byte) 14) : null);
                    if (kycVar == null) {
                        p13Var.d();
                        break;
                    }
                }
                break;
            case 13:
                p33 p33Var = (p33) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                ArrayList arrayList8 = p33Var.U1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int M = cn.M(13.0f) + ((cn.q.y - a.getCurrentActionBarHeight()) - cn.M(68.0f));
                    int M2 = cn.M(88.0f) + p33Var.f2;
                    arrayList7.add(htc.G(0, M2));
                    int i10 = M - M2;
                    int size = arrayList8.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj3 = arrayList8.get(i11);
                        i11++;
                        for (TLRPC.TL_help_country tL_help_country : (List) p33Var.T1.get((String) obj3)) {
                            if (TextUtils.isEmpty(p33Var.W1) || gla.X0(tL_help_country, cn.M3(p33Var.W1).toLowerCase())) {
                                i10 -= cn.M(44.0f);
                                boolean containsKey = p33Var.d2.containsKey(tL_help_country.iso2);
                                int i12 = o33.b;
                                htc M3 = htc.M(o33.class);
                                M3.m = tL_help_country.iso2;
                                M3.H = tL_help_country;
                                M3.e = containsKey;
                                arrayList7.add(M3);
                            }
                        }
                    }
                    arrayList7.add(htc.G(1, Math.max(0, i10)));
                    break;
                }
                break;
            case 14:
                j63 j63Var = (j63) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                arrayList9.add(htc.k(j63Var.R1));
                arrayList9.add(htc.E(null));
                ArrayList arrayList10 = j63Var.U1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    arrayList9.add(htc.v(xo6.M0(2131749128, null)));
                    while (b5 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(b5);
                        l.getClass();
                        TLRPC.User a22 = pq7.v1(j63Var.a).a2(l);
                        if (a22 == null) {
                            break;
                        } else {
                            int i13 = qla.b;
                            htc M4 = htc.M(qla.class);
                            M4.H = a22;
                            M4.N(j63Var.V1.contains(l));
                            arrayList9.add(M4);
                            b5++;
                        }
                    }
                    break;
                }
                break;
            case 15:
                y63 y63Var = (y63) this.b;
                ArrayList arrayList11 = (ArrayList) obj;
                t1 t1Var = y63Var.a2;
                t1 t1Var2 = t1Var;
                if (t1Var == null) {
                    Context context = y63Var.getContext();
                    h8c h8cVar = y63Var.K0;
                    t1 t1Var3 = new t1((byte) 6, context, false);
                    t1Var3.setOrientation(1);
                    yj9 yj9Var = new yj9(context);
                    yj9Var.setAutoRepeat(true);
                    yj9Var.f(R.raw.utyan_streaming, j38.w1, j38.w1, null);
                    yj9Var.d();
                    t1Var3.addView(yj9Var, mgf.t(j38.w1, j38.w1, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(cn.o());
                    textView.setText(xo6.a0(null, null, 2131743884, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    n9c.X(textView, l8c.A6, h8cVar);
                    t1Var3.addView(textView, mgf.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    n9c.X(textView2, l8c.d5, h8cVar);
                    textView2.setText(xo6.a0(null, null, 2131742678, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    t1Var3.addView(textView2, mgf.t(-2, -2, 1, 28, 0, 28, 17));
                    y63Var.a2 = t1Var3;
                    t1Var2 = t1Var3;
                }
                arrayList11.add(htc.k(t1Var2));
                arrayList11.add(htc.E(null));
                arrayList11.add(htc.v(xo6.M0(2131742873, null)));
                String str3 = y63Var.V1;
                String M07 = xo6.M0(2131742874, null);
                int i14 = x63.b;
                htc M5 = htc.M(x63.class);
                M5.m = str3;
                M5.o = M07;
                M5.j = false;
                M5.g = false;
                arrayList11.add(M5);
                SpannableStringBuilder spannableStringBuilder = y63Var.X1;
                String M08 = xo6.M0(2131742875, null);
                htc M6 = htc.M(x63.class);
                M6.m = spannableStringBuilder;
                M6.o = M08;
                M6.j = true;
                M6.g = false;
                arrayList11.add(M6);
                arrayList11.add(htc.E(y63Var.Z1 ? xo6.M0(y63Var.R1 ? 2131742870 : 2131742871, null) : null));
                break;
            case 16:
                u93 u93Var = (u93) this.b;
                TL_wallet.currencyRates currencyrates = (TL_wallet.currencyRates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    dg9.s(tL_error2.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    break;
                } else {
                    Utilities.d.b(new t93(u93Var, currencyrates, b5));
                    break;
                }
            case 17:
                gq3 gq3Var = (gq3) this.b;
                gq3Var.U1 = (Long) obj;
                gq3Var.y5();
                break;
            case 18:
                ((Runnable) this.b).run();
                break;
            case 19:
                final yq3 yq3Var = (yq3) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                int i15 = yq3Var.T;
                lq3 lq3Var = yq3Var.n0;
                xq3 xq3Var = yq3Var.W;
                ArrayList arrayList13 = yq3Var.Z;
                boolean z6 = yq3Var.V;
                HashSet hashSet = new HashSet();
                if (TextUtils.isEmpty(yq3Var.k0)) {
                    ArrayList arrayList14 = x57.e0(i15).p1;
                    ArrayList arrayList15 = new ArrayList();
                    if (arrayList14 != null) {
                        for (int i16 = 0; i16 < arrayList14.size(); i16++) {
                            TLRPC.User a23 = pq7.v1(i15).a2(Long.valueOf(km3.n(((TLRPC.TL_topPeer) arrayList14.get(i16)).peer)));
                            if (a23 != null && a23.bot) {
                                arrayList15.add(a23);
                            }
                        }
                    }
                    yq3Var.d0 = arrayList12.size();
                    if (!arrayList15.isEmpty() && !z6) {
                        if (arrayList15.size() > 5) {
                            arrayList12.add(htc.t(xo6.M0(2131745379, null), xo6.M0(yq3Var.a0 ? 2131744893 : 2131744892, null), new View.OnClickListener() { // from class: vq3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b12 = b4;
                                    yq3 yq3Var2 = yq3Var;
                                    switch (b12) {
                                        case 0:
                                            yq3Var2.b0 = !yq3Var2.b0;
                                            yq3Var2.O(true);
                                            break;
                                        default:
                                            yq3Var2.a0 = !yq3Var2.a0;
                                            yq3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        } else {
                            arrayList12.add(htc.s(xo6.M0(2131745379, null)));
                        }
                        int i17 = 0;
                        for (int i18 = 5; i17 < arrayList15.size() && (i17 < i18 || yq3Var.a0); i18 = 5) {
                            TLRPC.User user3 = (TLRPC.User) arrayList15.get(i17);
                            if (!hashSet.contains(Long.valueOf(user3.id))) {
                                hashSet.add(Long.valueOf(user3.id));
                                htc x = htc.x(user3);
                                x.r = true;
                                x.u = true;
                                x.I = lq3Var;
                                arrayList12.add(x);
                            }
                            i17++;
                        }
                    }
                    hashSet.clear();
                    yq3Var.e0 = arrayList12.size();
                    ArrayList arrayList16 = xq3Var.h;
                    if (!arrayList16.isEmpty()) {
                        if (!z6) {
                            arrayList12.add(htc.s(xo6.M0(2131745378, null)));
                        }
                        boolean z7 = false;
                        while (i3 < arrayList16.size()) {
                            TLRPC.User user4 = (TLRPC.User) arrayList16.get(i3);
                            if (!hashSet.contains(Long.valueOf(user4.id))) {
                                hashSet.add(Long.valueOf(user4.id));
                                htc x2 = htc.x(user4);
                                x2.r = true;
                                x2.s = true;
                                x2.u = true;
                                x2.I = lq3Var;
                                arrayList12.add(x2);
                                z7 = true;
                            }
                            i3++;
                            z7 = z7;
                        }
                        if (xq3Var.c || !xq3Var.e) {
                            arrayList12.add(htc.p(29));
                            arrayList12.add(htc.p(29));
                            arrayList12.add(htc.p(29));
                        }
                        z = z7 ? 1 : 0;
                    } else if (xq3Var.c || !xq3Var.e) {
                        if (!z6) {
                            arrayList12.add(htc.p(30));
                        }
                        arrayList12.add(htc.p(29));
                        arrayList12.add(htc.p(29));
                        arrayList12.add(htc.p(29));
                        arrayList12.add(htc.p(29));
                    }
                    if (z) {
                        arrayList12.add(htc.E(yq3Var.c0));
                        break;
                    }
                } else {
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.addAll(yq3Var.X);
                    arrayList17.addAll(yq3Var.Y);
                    if (!arrayList17.isEmpty()) {
                        if (arrayList17.size() <= 5 || arrayList13.isEmpty() || z6) {
                            arrayList12.add(htc.s(xo6.M0(2131745381, null)));
                        } else {
                            arrayList12.add(htc.t(xo6.M0(2131745381, null), xo6.M0(yq3Var.b0 ? 2131744893 : 2131744892, null), new View.OnClickListener() { // from class: vq3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b12 = b5;
                                    yq3 yq3Var2 = yq3Var;
                                    switch (b12) {
                                        case 0:
                                            yq3Var2.b0 = !yq3Var2.b0;
                                            yq3Var2.O(true);
                                            break;
                                        default:
                                            yq3Var2.a0 = !yq3Var2.a0;
                                            yq3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        }
                        int size2 = arrayList17.size();
                        if (!yq3Var.b0 && !arrayList13.isEmpty() && !z6) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i19 = 0; i19 < size2; i19++) {
                            htc x3 = htc.x((TLObject) arrayList17.get(i19));
                            x3.u = true;
                            x3.I = lq3Var;
                            arrayList12.add(x3);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z6) {
                        arrayList12.add(htc.s(xo6.M0(2131745315, null)));
                        int size3 = arrayList13.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList13.get(i2);
                            i2++;
                            htc htcVar5 = new htc(33);
                            htcVar5.H = (fi7) obj4;
                            arrayList12.add(htcVar5);
                        }
                        if (yq3Var.h0) {
                            arrayList12.add(htc.p(1));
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
                m34 m34Var = (m34) this.b;
                String str4 = (String) obj;
                d44 d44Var = m34Var.r;
                d44Var.k1 = str4;
                d44Var.l1 = ((Integer) obj2).intValue();
                m34Var.c.G(str4);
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
                float[] fArr = FragmentContextView.Z0;
                fragmentContextView.D0 = !((Boolean) obj2).booleanValue();
                MediaController x4 = MediaController.x();
                boolean z8 = fragmentContextView.c0;
                x7 x7Var = fragmentContextView.L;
                float floatValue = ((Float) obj).floatValue();
                x7Var.getClass();
                x4.k0(z8, (floatValue * 2.8f) + 0.2f);
                break;
        }
    }
}
