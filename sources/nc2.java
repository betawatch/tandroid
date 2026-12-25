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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class nc2 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nc2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void b(Object obj, Object obj2) {
        final nea neaVar = (nea) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = neaVar.V;
        ArrayList arrayList3 = neaVar.b0;
        int i = neaVar.T;
        final byte b = 0;
        int i2 = 0;
        final byte b2 = 1;
        if (TextUtils.isEmpty(neaVar.h0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    arrayList.add(yrc.t(uo6.M0(2131745301, null), uo6.M0(neaVar.a0 ? 2131744896 : 2131744895, null), new View.OnClickListener() { // from class: xq3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b;
                            nea neaVar2 = neaVar;
                            switch (b3) {
                                case 0:
                                    neaVar2.a0 = !neaVar2.a0;
                                    neaVar2.O(true);
                                    if (neaVar2.a0) {
                                        cn.x1(neaVar2.j0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                                default:
                                    neaVar2.Z = !neaVar2.Z;
                                    neaVar2.O(true);
                                    if (neaVar2.Z) {
                                        cn.x1(neaVar2.j0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                            }
                        }
                    }));
                } else {
                    arrayList.add(yrc.s(uo6.M0(2131745301, null)));
                }
                int size = arrayList3.size();
                if (!neaVar.a0) {
                    size = Math.min(5, size);
                }
                for (int i3 = 0; i3 < size; i3++) {
                    yrc x = yrc.x((TLObject) arrayList3.get(i3));
                    x.J = true;
                    arrayList.add(x);
                }
            }
            HashMap hashMap = cq7.w1(i).W4;
            dp7 dp7Var = hashMap == null ? null : (dp7) hashMap.get(0L);
            if (dp7Var == null) {
                arrayList.add(yrc.p(30));
                arrayList.add(yrc.p(29));
                arrayList.add(yrc.p(29));
                arrayList.add(yrc.p(29));
                arrayList.add(yrc.p(29));
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = dp7Var.b;
            int size2 = arrayList5.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj3 = arrayList5.get(i4);
                i4++;
                TLObject tLObject = (TLObject) obj3;
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(chat.id));
                    if (fh2.r0(chat) && (O0 == null || fh2.r0(O0))) {
                        arrayList4.add(chat);
                    }
                }
            }
            if (!arrayList4.isEmpty()) {
                arrayList.add(yrc.s(uo6.M0(2131745273, null)));
            }
            int size3 = arrayList4.size();
            while (i2 < size3) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                arrayList.add(yrc.x((TLRPC.Chat) obj4));
            }
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = neaVar.W;
        int size4 = arrayList7.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj5 = arrayList7.get(i5);
            i5++;
            TLRPC.Chat chat2 = (TLRPC.Chat) obj5;
            TLRPC.Chat O02 = cq7.w1(i).O0(Long.valueOf(chat2.id));
            if (fh2.r0(chat2) && (O02 == null || fh2.r0(O02))) {
                arrayList6.add(chat2);
            }
        }
        ArrayList arrayList8 = neaVar.X;
        int size5 = arrayList8.size();
        int i6 = 0;
        while (i6 < size5) {
            Object obj6 = arrayList8.get(i6);
            i6++;
            TLRPC.Chat chat3 = (TLRPC.Chat) obj6;
            TLRPC.Chat O03 = cq7.w1(i).O0(Long.valueOf(chat3.id));
            if (fh2.r0(chat3) && (O03 == null || fh2.r0(O03))) {
                arrayList6.add(chat3);
            }
        }
        ArrayList arrayList9 = neaVar.Y;
        int size6 = arrayList9.size();
        int i7 = 0;
        while (i7 < size6) {
            Object obj7 = arrayList9.get(i7);
            i7++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj7;
            TLRPC.Chat O04 = cq7.w1(i).O0(Long.valueOf(chat4.id));
            if (fh2.r0(chat4) && (O04 == null || fh2.r0(O04))) {
                arrayList6.add(chat4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() <= 5 || arrayList2.isEmpty()) {
                arrayList.add(yrc.s(uo6.M0(2131745376, null)));
            } else {
                arrayList.add(yrc.t(uo6.M0(2131745376, null), uo6.M0(neaVar.Z ? 2131744896 : 2131744895, null), new View.OnClickListener() { // from class: xq3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        nea neaVar2 = neaVar;
                        switch (b3) {
                            case 0:
                                neaVar2.a0 = !neaVar2.a0;
                                neaVar2.O(true);
                                if (neaVar2.a0) {
                                    cn.x1(neaVar2.j0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                            default:
                                neaVar2.Z = !neaVar2.Z;
                                neaVar2.O(true);
                                if (neaVar2.Z) {
                                    cn.x1(neaVar2.j0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                        }
                    }
                }));
            }
            int size7 = arrayList6.size();
            if (!neaVar.Z && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i8 = 0; i8 < size7; i8++) {
                arrayList.add(yrc.x((TLObject) arrayList6.get(i8)));
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.add(yrc.s(uo6.M0(2131745318, null)));
        int size8 = arrayList2.size();
        while (b < size8) {
            Object obj8 = arrayList2.get(b);
            yrc yrcVar = new yrc(33);
            yrcVar.H = (qh7) obj8;
            arrayList.add(yrcVar);
            b++;
        }
        if (neaVar.e0) {
            arrayList.add(yrc.p(1));
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) obj2;
        lea leaVar = (lea) ((cs3) this.b);
        eq3 eq3Var = leaVar.M0;
        cn.x1(eq3Var.getParentActivity().getCurrentFocus());
        d76 L = d76.L(eq3Var, (ub9) obj);
        if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info) || !TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
            d76 M = L.M();
            M.b(R.drawable.ic_ab_back, uo6.M0(2131753710, null), new wq1(L, (byte) 8), false);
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
            L.b(R.drawable.msg_channel, uo6.M0(2131744701, null), new u30(L, M, (byte) 11), false);
        }
        L.b(R.drawable.msg_info, uo6.M0(2131754939, null), new r59((Object) leaVar, (Object) eq3Var, (Object) leaVar.N0, (Object) L, (byte) 14), false);
        L.b(R.drawable.msg_block2, uo6.M0(2131745796, null), new r59((Object) leaVar, (Object) eq3Var, (Object) tL_sponsoredPeer, (Object) L, (byte) 15), false);
        L.k();
        L.b(R.drawable.msg_cancel, uo6.M0(2131745884, null), new ig9((Object) leaVar, (Object) eq3Var, (Object) L, (byte) 21), false);
        L.Y(uo6.a0 ? 3 : 5);
        L.q0 = true;
        L.t = false;
        L.c0();
    }

    private final void d(Object obj, Object obj2) {
        q34 q34Var = (q34) this.b;
        String str = (String) obj;
        b44 b44Var = q34Var.s;
        b44Var.k1 = str;
        b44Var.l1 = ((Integer) obj2).intValue();
        q34Var.c.D(str);
    }

    private final void e(Object obj, Object obj2) {
        n94 n94Var = (n94) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        w84 w84Var = n94Var.V1;
        if (w84Var == null || !(w84Var.getDrawable() instanceof ew2)) {
            return;
        }
        ew2 ew2Var = (ew2) n94Var.V1.getDrawable();
        int intValue = num.intValue();
        int intValue2 = num2.intValue();
        fw2 fw2Var = ew2Var.c;
        if (fw2Var.a != intValue) {
            fw2 fw2Var2 = ew2Var.g;
            if (fw2Var2 != null) {
                ew2Var.c = fw2Var2;
                fw2Var = fw2Var2;
            }
            if (fw2Var.a != intValue) {
                fw2Var = new fw2(intValue, fw2Var.b ? 1 : 0);
            }
            ew2Var.g = fw2Var;
            io ioVar = ew2Var.e;
            if (ioVar != null) {
                ioVar.f(true, 0.0f);
            }
        }
        fw2 fw2Var3 = ew2Var.d;
        if (fw2Var3.a != intValue2) {
            fw2 fw2Var4 = ew2Var.h;
            if (fw2Var4 != null) {
                ew2Var.d = fw2Var4;
                fw2Var3 = fw2Var4;
            }
            if (fw2Var3.a != intValue2) {
                fw2Var3 = new fw2(intValue2, fw2Var3.b ? 1 : 0);
            }
            ew2Var.h = fw2Var3;
            io ioVar2 = ew2Var.f;
            if (ioVar2 != null) {
                ioVar2.f(true, 0.0f);
            }
        }
        ew2Var.invalidateSelf();
        String str = (String) n94Var.V1.getTag();
        if (num.intValue() == -1 && num2.intValue() == -1) {
            s24.j.remove(str);
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(num.intValue() >= 0 ? (String) gw2.a.get(num.intValue()) : "");
            sb.append("\u200d");
            sb.append(num2.intValue() >= 0 ? (String) gw2.a.get(num2.intValue()) : "");
            s24.j.put(str, sb.toString());
        }
        s24.r();
    }

    private final void f(Object obj, Object obj2) {
        n84 n84Var = (n84) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = n84Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            g84 g84Var = (g84) obj3;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = g84Var.b;
            if (tL_messages_stickerSet != null) {
                boolean z = tL_messages_stickerSet.set.id == n84Var.d;
                int i2 = p84.b;
                yrc M = yrc.M(p84.class);
                long j = tL_messages_stickerSet.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = tL_messages_stickerSet;
                M.e = z;
                arrayList.add(M);
            } else {
                TLRPC.StickerSetCovered stickerSetCovered = g84Var.a;
                if (stickerSetCovered != null) {
                    arrayList.add(p84.i(stickerSetCovered, g84Var, stickerSetCovered.set.id == n84Var.d));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        i94 i94Var = (i94) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = i94Var.I;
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
                boolean z = tL_messages_stickerSet.set.id == i94Var.d;
                int i2 = p84.b;
                yrc M = yrc.M(p84.class);
                long j = tL_messages_stickerSet.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = tL_messages_stickerSet;
                M.e = z;
                arrayList.add(M);
            }
        }
        ArrayList arrayList3 = i94Var.N;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            g84 g84Var = (g84) obj4;
            TLRPC.StickerSet stickerSet = g84Var.c;
            if (longSparseIntArray.indexOfKey(stickerSet.id) < 0) {
                longSparseIntArray.append(stickerSet.id, 1);
                arrayList.add(p84.i(g84Var.a, g84Var, stickerSet.id == i94Var.d));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        ga4 ga4Var = (ga4) this.b;
        ArrayList arrayList = (ArrayList) obj;
        String M0 = uo6.M0(2131743438, null);
        yrc yrcVar = new yrc(2);
        yrcVar.m = M0;
        yrcVar.k = R.raw.topics_top;
        arrayList.add(yrcVar);
        yrc i = yrc.i(1, uo6.M0(2131743441, null));
        i.N(ga4Var.c);
        arrayList.add(i);
        if (ga4Var.c) {
            arrayList.add(yrc.E(null));
            arrayList.add(yrc.v(uo6.M0(2131743437, null)));
            jq3 jq3Var = new jq3(ga4Var, (byte) 7);
            int i2 = ea4.b;
            yrc M = yrc.M(ea4.class);
            M.d = 2;
            M.H = jq3Var;
            M.A = ga4Var.e ? 2 : ga4Var.d ? 0 : 1;
            arrayList.add(M);
            arrayList.add(yrc.E(uo6.M0(2131743436, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        eq5 eq5Var = (eq5) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(yrc.k(eq5Var.S1));
        arrayList.add(qe4.i(uo6.M0(2131750790, null), uo6.M0(2131750791, null), R.drawable.msg_gift_premium));
        arrayList.add(qe4.i(uo6.M0(2131750788, null), cn.H2(cn.R2(uo6.M0(2131750789, null), -1, 0, new b24((Object) eq5Var, (byte) 17), null), true), R.drawable.msg_bot));
        arrayList.add(qe4.i(uo6.M0(2131750786, null), uo6.M0(2131750787, null), R.drawable.menu_unlock));
        arrayList.add(qe4.i(uo6.M0(2131750784, null), uo6.M0(2131750785, null), R.drawable.menu_feature_paid));
        arrayList.add(yrc.F(cn.M(68.0f)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vwc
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
                tc2 tc2Var = (tc2) this.b;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = tc2Var.J;
                a4c a4cVar = tc2Var.e;
                if (a4cVar != null && tc2Var.f != null) {
                    arrayList.add(yrc.j(1, a4cVar));
                    arrayList.add(yrc.l(2, tc2Var.f));
                    int i4 = tc2Var.c0;
                    if (i4 == 1 || i4 == 0 || tc2Var.a) {
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            View view = (View) arrayList2.get(i5);
                            arrayList.add(((Boolean) tc2Var.K.get(i5)).booleanValue() ? yrc.l(i5 + 100, view) : yrc.j(i5 + 100, view));
                        }
                        break;
                    }
                }
                break;
            case 1:
                id2 id2Var = (id2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    b61.b0(id2Var).g0(tL_error, false);
                }
                cn.F2(id2Var.o0);
                cn.F2(id2Var.l0);
                cn.F2(id2Var.n0);
                break;
            case 2:
                mj2 mj2Var = (mj2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    mj2Var.getMessagesController().e4(updates, false);
                    break;
                }
                break;
            case 3:
                cn.h3(new pj2((ok2) this.b, (byte) 1), 1000L);
                break;
            case 4:
                sk2 sk2Var = (sk2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                jtc jtcVar = (jtc) obj2;
                jtcVar.J = true;
                arrayList3.add(yrc.l(-5, sk2Var.U1));
                TL_account.TL_connectedBot tL_connectedBot = sk2Var.R1;
                if (tL_connectedBot != null) {
                    if (TLObject.hasFlag(tL_connectedBot.flags, 1) || TLObject.hasFlag(tL_connectedBot.flags, 2) || TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                        arrayList3.add(yrc.v(uo6.M0(2131745115, null)));
                        if (TLObject.hasFlag(tL_connectedBot.flags, 1)) {
                            arrayList3.add(yrc.f(uo6.M0(2131745112, null), tL_connectedBot.device, 1));
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                            i = 2;
                            arrayList3.add(yrc.f(uo6.M0(2131745111, null), tL_connectedBot.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, i)) {
                            arrayList3.add(yrc.f(uo6.M0(2131745113, null), uo6.x(tL_connectedBot.date, false), 3));
                        }
                        arrayList3.add(yrc.E(null));
                    }
                    jtcVar.V();
                    arrayList3.add(yrc.v(uo6.M0(2131752762, null)));
                    yrc y = yrc.y(-1, uo6.M0(2131752724, null));
                    y.N(sk2Var.Z1);
                    arrayList3.add(y);
                    int i6 = sk2.e2;
                    yrc y2 = yrc.y(-2, uo6.M0(2131752719, null));
                    y2.N(!sk2Var.Z1);
                    arrayList3.add(y2);
                    jtcVar.U();
                    arrayList3.add(yrc.E(null));
                    s71 s71Var = sk2Var.T1;
                    if (s71Var != null) {
                        s71Var.a(arrayList3, jtcVar, true);
                    }
                    arrayList3.add(yrc.E(uo6.M0(2131752761, null)));
                    break;
                }
                break;
            case 5:
                final bl2 bl2Var = (bl2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                jtc jtcVar2 = (jtc) obj2;
                LongSparseArray longSparseArray = bl2Var.R;
                String M0 = uo6.M0(2131752726, null);
                String M02 = uo6.M0(2131752725, null);
                yrc yrcVar = new yrc(2);
                yrcVar.m = M0;
                yrcVar.p = M02;
                yrcVar.n = "tg_superplaceholders_android_2";
                yrcVar.o = "🤖🏝️";
                yrcVar.A = v28.E1;
                arrayList4.add(yrcVar);
                if (bl2Var.Q != null) {
                    jtcVar2.V();
                    long j = bl2Var.Q.id;
                    yrc yrcVar2 = new yrc(13);
                    yrcVar2.y = j;
                    yrcVar2.N(true);
                    yrcVar2.E = new View.OnClickListener() { // from class: wk2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b6 = b5;
                            bl2 bl2Var2 = bl2Var;
                            switch (b6) {
                                case 0:
                                    bl2Var2.Q = null;
                                    bl2Var2.c.j3.O(true);
                                    bl2Var2.h0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights = bl2Var2.N;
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
                                    bl2Var2.c.j3.O(true);
                                    bl2Var2.h0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights2 = bl2Var2.N;
                                    if (!tL_businessBotRights2.edit_name || !tL_businessBotRights2.edit_bio || !tL_businessBotRights2.edit_profile_photo || !tL_businessBotRights2.edit_username) {
                                        bl2Var2.g0(-14, true, new uk2(bl2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights2.edit_username = false;
                                        tL_businessBotRights2.edit_profile_photo = false;
                                        tL_businessBotRights2.edit_bio = false;
                                        tL_businessBotRights2.edit_name = false;
                                        bl2Var2.c.j3.O(true);
                                        bl2Var2.h0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = bl2Var2.N;
                                    if (!tL_businessBotRights3.view_gifts || !tL_businessBotRights3.sell_gifts || !tL_businessBotRights3.change_gift_settings || !tL_businessBotRights3.transfer_and_upgrade_gifts || !tL_businessBotRights3.transfer_stars) {
                                        bl2Var2.g0(-17, true, new uk2(bl2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights3.transfer_stars = false;
                                        tL_businessBotRights3.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights3.change_gift_settings = false;
                                        tL_businessBotRights3.sell_gifts = false;
                                        tL_businessBotRights3.view_gifts = false;
                                        bl2Var2.c.j3.O(true);
                                        bl2Var2.h0(true);
                                        break;
                                    }
                                default:
                                    bl2Var2.N.manage_stories = !r4.manage_stories;
                                    bl2Var2.c.j3.O(true);
                                    bl2Var2.h0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(yrcVar2);
                    jtcVar2.U();
                    b = 1;
                } else {
                    jtcVar2.V();
                    arrayList4.add(yrc.k(bl2Var.e));
                    longSparseArray.clear();
                    int i7 = 0;
                    byte b6 = 0;
                    while (i7 < bl2Var.d.d.size()) {
                        TLObject tLObject = (TLObject) bl2Var.d.d.get(i7);
                        if (tLObject instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) tLObject;
                            if (user.bot) {
                                byte b7 = b4;
                                long j2 = user.id;
                                b3 = b7;
                                String str = bl2Var.H;
                                yrc yrcVar3 = new yrc(13);
                                yrcVar3.y = j2;
                                yrcVar3.o = str;
                                arrayList4.add(yrcVar3);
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
                    for (int i8 = 0; i8 < bl2Var.d.e.size(); i8++) {
                        TLObject tLObject2 = (TLObject) bl2Var.d.e.get(i8);
                        if (tLObject2 instanceof TLRPC.User) {
                            TLRPC.User user2 = (TLRPC.User) tLObject2;
                            if (user2.bot) {
                                long j3 = user2.id;
                                String str2 = bl2Var.H;
                                yrc yrcVar4 = new yrc(13);
                                yrcVar4.y = j3;
                                yrcVar4.o = str2;
                                arrayList4.add(yrcVar4);
                                longSparseArray.put(user2.id, user2);
                                b6 = b;
                            }
                        }
                    }
                    if (longSparseArray.size() > 0 || !(!TextUtils.isEmpty(bl2Var.f.getText().toString()) || bl2Var.d.e() || bl2Var.y)) {
                        b2 = b6;
                    } else {
                        arrayList4.add(yrc.k(bl2Var.n));
                        b2 = b;
                    }
                    bl2Var.h.setVisibility(b2 != 0 ? 0 : 8);
                    jtcVar2.U();
                }
                arrayList4.add(yrc.E(uo6.M0(2131752758, null)));
                jtcVar2.V();
                yrc v = yrc.v(uo6.M0(2131752762, null));
                v.g = bl2Var.Q != null ? b : 0;
                arrayList4.add(v);
                yrc y3 = yrc.y(-1, uo6.M0(2131752724, null));
                y3.N(bl2Var.M);
                y3.g = bl2Var.Q != null ? b : 0;
                arrayList4.add(y3);
                yrc y4 = yrc.y(-2, uo6.M0(2131752719, null));
                y4.N(!bl2Var.M);
                y4.g = bl2Var.Q != null ? b : 0;
                arrayList4.add(y4);
                jtcVar2.U();
                arrayList4.add(yrc.E(null));
                bl2Var.w.a(arrayList4, jtcVar2, bl2Var.Q != null ? b : 0);
                arrayList4.add(yrc.E(uo6.M0(2131752761, null)));
                if (bl2Var.Q != null) {
                    jtcVar2.V();
                    arrayList4.add(yrc.v(uo6.M0(2131752751, null)));
                    String M03 = uo6.M0(2131752738, null);
                    StringBuilder sb = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights = bl2Var.N;
                    sb.append((tL_businessBotRights.reply ? 1 : 0) + 1 + (tL_businessBotRights.read_messages ? 1 : 0) + (tL_businessBotRights.delete_sent_messages ? 1 : 0) + (tL_businessBotRights.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    yrc o = yrc.o(-4, M03, sb.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights2 = bl2Var.N;
                    o.N((tL_businessBotRights2.reply && tL_businessBotRights2.read_messages && tL_businessBotRights2.delete_received_messages && tL_businessBotRights2.delete_sent_messages) ? b : 0);
                    o.f = !bl2Var.T;
                    boolean z2 = b;
                    final byte b8 = z2 ? (byte) 1 : (byte) 0;
                    o.E = new View.OnClickListener() { // from class: wk2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b8;
                            bl2 bl2Var2 = bl2Var;
                            switch (b62) {
                                case 0:
                                    bl2Var2.Q = null;
                                    bl2Var2.c.j3.O(true);
                                    bl2Var2.h0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = bl2Var2.N;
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
                                    bl2Var2.c.j3.O(true);
                                    bl2Var2.h0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = bl2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        bl2Var2.g0(-14, true, new uk2(bl2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        bl2Var2.c.j3.O(true);
                                        bl2Var2.h0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = bl2Var2.N;
                                    if (!tL_businessBotRights32.view_gifts || !tL_businessBotRights32.sell_gifts || !tL_businessBotRights32.change_gift_settings || !tL_businessBotRights32.transfer_and_upgrade_gifts || !tL_businessBotRights32.transfer_stars) {
                                        bl2Var2.g0(-17, true, new uk2(bl2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights32.transfer_stars = false;
                                        tL_businessBotRights32.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights32.change_gift_settings = false;
                                        tL_businessBotRights32.sell_gifts = false;
                                        tL_businessBotRights32.view_gifts = false;
                                        bl2Var2.c.j3.O(true);
                                        bl2Var2.h0(true);
                                        break;
                                    }
                                default:
                                    bl2Var2.N.manage_stories = !r4.manage_stories;
                                    bl2Var2.c.j3.O(true);
                                    bl2Var2.h0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o);
                    if (bl2Var.T) {
                        yrc A = yrc.A(-5, uo6.M0(2131752740, null));
                        A.N(z2);
                        A.g = false;
                        A.i = z2 ? 1 : 0;
                        arrayList4.add(A);
                        yrc A2 = yrc.A(-6, uo6.M0(2131752739, null));
                        A2.N(bl2Var.N.reply);
                        A2.i = z2 ? 1 : 0;
                        arrayList4.add(A2);
                        yrc A3 = yrc.A(-7, uo6.M0(2131752741, null));
                        A3.N(bl2Var.N.read_messages);
                        A3.i = z2 ? 1 : 0;
                        arrayList4.add(A3);
                        yrc A4 = yrc.A(-8, uo6.M0(2131752742, null));
                        A4.N(bl2Var.N.delete_sent_messages);
                        A4.i = z2 ? 1 : 0;
                        arrayList4.add(A4);
                        yrc A5 = yrc.A(-9, uo6.M0(2131752743, null));
                        A5.N(bl2Var.N.delete_received_messages);
                        A5.i = z2 ? 1 : 0;
                        arrayList4.add(A5);
                    }
                    String M04 = uo6.M0(2131752734, null);
                    StringBuilder sb2 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights3 = bl2Var.N;
                    sb2.append((tL_businessBotRights3.edit_name ? 1 : 0) + (tL_businessBotRights3.edit_bio ? 1 : 0) + (tL_businessBotRights3.edit_profile_photo ? 1 : 0) + (tL_businessBotRights3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    yrc o2 = yrc.o(-10, M04, sb2.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights4 = bl2Var.N;
                    o2.N(tL_businessBotRights4.edit_name && tL_businessBotRights4.edit_bio && tL_businessBotRights4.edit_profile_photo && tL_businessBotRights4.edit_username);
                    o2.f = !bl2Var.U;
                    final byte b9 = 2;
                    o2.E = new View.OnClickListener() { // from class: wk2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b9;
                            bl2 bl2Var2 = bl2Var;
                            switch (b62) {
                                case 0:
                                    bl2Var2.Q = null;
                                    bl2Var2.c.j3.O(true);
                                    bl2Var2.h0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = bl2Var2.N;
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
                                    bl2Var2.c.j3.O(true);
                                    bl2Var2.h0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = bl2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        bl2Var2.g0(-14, true, new uk2(bl2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        bl2Var2.c.j3.O(true);
                                        bl2Var2.h0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = bl2Var2.N;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        bl2Var2.g0(-17, true, new uk2(bl2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        bl2Var2.c.j3.O(true);
                                        bl2Var2.h0(true);
                                        break;
                                    }
                                default:
                                    bl2Var2.N.manage_stories = !r4.manage_stories;
                                    bl2Var2.c.j3.O(true);
                                    bl2Var2.h0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o2);
                    if (bl2Var.U) {
                        yrc A6 = yrc.A(-11, uo6.M0(2131752736, null));
                        A6.N(bl2Var.N.edit_name);
                        A6.i = 1;
                        arrayList4.add(A6);
                        yrc A7 = yrc.A(-12, uo6.M0(2131752737, null));
                        A7.N(bl2Var.N.edit_bio);
                        A7.i = 1;
                        arrayList4.add(A7);
                        yrc A8 = yrc.A(-13, uo6.M0(2131752735, null));
                        A8.N(bl2Var.N.edit_profile_photo);
                        A8.i = 1;
                        arrayList4.add(A8);
                        yrc A9 = yrc.A(-14, uo6.M0(2131752733, null));
                        A9.N(bl2Var.N.edit_username);
                        A9.i = 1;
                        arrayList4.add(A9);
                    }
                    String M05 = uo6.M0(2131752750, null);
                    StringBuilder sb3 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights5 = bl2Var.N;
                    sb3.append((tL_businessBotRights5.view_gifts ? 1 : 0) + (tL_businessBotRights5.sell_gifts ? 1 : 0) + (tL_businessBotRights5.change_gift_settings ? 1 : 0) + (tL_businessBotRights5.transfer_and_upgrade_gifts ? 1 : 0) + (tL_businessBotRights5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    yrc o3 = yrc.o(-15, M05, sb3.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights6 = bl2Var.N;
                    o3.N(tL_businessBotRights6.view_gifts && tL_businessBotRights6.sell_gifts && tL_businessBotRights6.change_gift_settings && tL_businessBotRights6.transfer_and_upgrade_gifts && tL_businessBotRights6.transfer_stars);
                    o3.f = !bl2Var.V;
                    final byte b10 = 3;
                    o3.E = new View.OnClickListener() { // from class: wk2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b10;
                            bl2 bl2Var2 = bl2Var;
                            switch (b62) {
                                case 0:
                                    bl2Var2.Q = null;
                                    bl2Var2.c.j3.O(true);
                                    bl2Var2.h0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = bl2Var2.N;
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
                                    bl2Var2.c.j3.O(true);
                                    bl2Var2.h0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = bl2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        bl2Var2.g0(-14, true, new uk2(bl2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        bl2Var2.c.j3.O(true);
                                        bl2Var2.h0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = bl2Var2.N;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        bl2Var2.g0(-17, true, new uk2(bl2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        bl2Var2.c.j3.O(true);
                                        bl2Var2.h0(true);
                                        break;
                                    }
                                default:
                                    bl2Var2.N.manage_stories = !r4.manage_stories;
                                    bl2Var2.c.j3.O(true);
                                    bl2Var2.h0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o3);
                    if (bl2Var.V) {
                        yrc A10 = yrc.A(-16, uo6.M0(2131752745, null));
                        A10.N(bl2Var.N.view_gifts);
                        A10.i = 1;
                        arrayList4.add(A10);
                        yrc A11 = yrc.A(-17, uo6.M0(2131752749, null));
                        A11.N(bl2Var.N.sell_gifts);
                        A11.i = 1;
                        arrayList4.add(A11);
                        yrc A12 = yrc.A(-18, uo6.M0(2131752748, null));
                        A12.N(bl2Var.N.change_gift_settings);
                        A12.i = 1;
                        arrayList4.add(A12);
                        yrc A13 = yrc.A(-19, uo6.M0(2131752747, null));
                        A13.N(bl2Var.N.transfer_and_upgrade_gifts);
                        A13.i = 1;
                        arrayList4.add(A13);
                        yrc A14 = yrc.A(-20, uo6.M0(2131752746, null));
                        A14.N(bl2Var.N.transfer_stars);
                        A14.i = 1;
                        arrayList4.add(A14);
                    }
                    yrc o4 = yrc.o(-21, uo6.M0(2131752732, null), "");
                    o4.N(bl2Var.N.manage_stories);
                    final byte b11 = 4;
                    o4.E = new View.OnClickListener() { // from class: wk2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b11;
                            bl2 bl2Var2 = bl2Var;
                            switch (b62) {
                                case 0:
                                    bl2Var2.Q = null;
                                    bl2Var2.c.j3.O(true);
                                    bl2Var2.h0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = bl2Var2.N;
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
                                    bl2Var2.c.j3.O(true);
                                    bl2Var2.h0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = bl2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        bl2Var2.g0(-14, true, new uk2(bl2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        bl2Var2.c.j3.O(true);
                                        bl2Var2.h0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = bl2Var2.N;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        bl2Var2.g0(-17, true, new uk2(bl2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        bl2Var2.c.j3.O(true);
                                        bl2Var2.h0(true);
                                        break;
                                    }
                                default:
                                    bl2Var2.N.manage_stories = !r4.manage_stories;
                                    bl2Var2.c.j3.O(true);
                                    bl2Var2.h0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o4);
                    jtcVar2.U();
                    arrayList4.add(yrc.D(-4, null));
                    arrayList4.add(yrc.D(-5, null));
                    arrayList4.add(yrc.D(-6, null));
                    arrayList4.add(yrc.D(-7, null));
                    break;
                }
                break;
            case 6:
                ((at4) this.b).k0(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                break;
            case 7:
                as2 as2Var = (as2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                arrayList5.add(yrc.G(0, cn.M(12.0f)));
                arrayList5.add(yrc.j(1, as2Var.T1));
                arrayList5.add(yrc.G(2, cn.M(12.0f)));
                arrayList5.add(yrc.u(3, uo6.M0(2131751870, null)));
                as2Var.W1 = arrayList5.size();
                String M06 = uo6.M0(2131751869, null);
                boolean z3 = as2Var.V1;
                yrc z4 = yrc.z(v28.g2, M06, uo6.M0(z3 ? 2131751868 : 2131751867, null));
                z4.N(!as2Var.S1);
                arrayList5.add(z4);
                yrc z5 = yrc.z(v28.f2, uo6.M0(2131751873, null), uo6.M0(z3 ? 2131751872 : 2131751871, null));
                z5.N(as2Var.S1);
                arrayList5.add(z5);
                arrayList5.add(yrc.D(6, uo6.M0(2131751874, null)));
                break;
            case 8:
                ((ArrayList) obj).add(yrc.j(0, ((ps2) this.b).R1));
                break;
            case 9:
                ((at2) this.b).w.c((ArrayList) obj);
                break;
            case 10:
                zy2 zy2Var = (zy2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                TLRPC.User b22 = zy2Var.getMessagesController().b2(Long.valueOf(zy2Var.L));
                arrayList6.add(yrc.k(zy2Var.Z));
                arrayList6.add(yrc.k(zy2Var.b));
                arrayList6.add(yrc.k(zy2Var.c));
                if (TextUtils.isEmpty(zy2Var.i0())) {
                    arrayList6.add(yrc.E(cn.K2(cn.W2(uo6.M0(2131748043, null)), lvc.k(b22, true), "%1$s")));
                } else if (zy2Var.O) {
                    arrayList6.add(yrc.E(cn.W2(uo6.a0("MobileVisibleInfo", null, 2131748042, lvc.k(b22, true)))));
                } else {
                    arrayList6.add(yrc.E(null));
                }
                if (zy2Var.M && zy2Var.O) {
                    yrc i9 = yrc.i(2, uo6.M0(2131754440, null));
                    i9.N(zy2Var.b0);
                    arrayList6.add(i9);
                    arrayList6.add(yrc.E(uo6.a0(null, null, 2131754439, lvc.k(b22, true))));
                }
                arrayList6.add(yrc.k(zy2Var.d));
                arrayList6.add(yrc.E(uo6.M0(2131754387, null)));
                if (!zy2Var.M) {
                    TLRPC.UserFull c2 = zy2Var.getMessagesController().c2(zy2Var.L);
                    if (c2 != null && c2.birthday == null) {
                        arrayList6.add(yrc.k(zy2Var.J));
                    }
                    arrayList6.add(yrc.k(zy2Var.y));
                    arrayList6.add(yrc.k(zy2Var.H));
                    if (b22 != null && (userProfilePhoto = b22.photo) != null && userProfilePhoto.personal) {
                        arrayList6.add(yrc.k(zy2Var.I));
                    }
                    arrayList6.add(yrc.E(null));
                    yrc e = yrc.e(1, uo6.M0(2131751475, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(yrc.E(null));
                if (zy2Var.c0) {
                    cn.g3(new py2(zy2Var, b22, b5));
                    zy2Var.c0 = false;
                    cn.h3(new ny2(zy2Var, b4), 200L);
                    break;
                }
                break;
            case 11:
                ((n13) this.b).f((Bitmap) obj, (Bitmap) obj2);
                break;
            case 12:
                j13 j13Var = (j13) this.b;
                CharSequence charSequence = (CharSequence) obj;
                cxc cxcVar = (cxc) obj2;
                n13 n13Var = j13Var.a;
                l13 l13Var = n13Var.l;
                if (l13Var != null) {
                    l13Var.m(charSequence, TextUtils.join("", n13Var.o), cxcVar != null ? new uw1(j13Var, cxcVar, (byte) 14) : null);
                    if (cxcVar == null) {
                        n13Var.d();
                        break;
                    }
                }
                break;
            case 13:
                n33 n33Var = (n33) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                ArrayList arrayList8 = n33Var.U1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int M = cn.M(13.0f) + ((cn.q.y - a.getCurrentActionBarHeight()) - cn.M(68.0f));
                    int M2 = cn.M(88.0f) + n33Var.f2;
                    arrayList7.add(yrc.G(0, M2));
                    int i10 = M - M2;
                    int size = arrayList8.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj3 = arrayList8.get(i11);
                        i11++;
                        for (TLRPC.TL_help_country tL_help_country : (List) n33Var.T1.get((String) obj3)) {
                            if (TextUtils.isEmpty(n33Var.W1) || fka.X0(tL_help_country, cn.M3(n33Var.W1).toLowerCase())) {
                                i10 -= cn.M(44.0f);
                                boolean containsKey = n33Var.d2.containsKey(tL_help_country.iso2);
                                int i12 = m33.b;
                                yrc M3 = yrc.M(m33.class);
                                M3.m = tL_help_country.iso2;
                                M3.H = tL_help_country;
                                M3.e = containsKey;
                                arrayList7.add(M3);
                            }
                        }
                    }
                    arrayList7.add(yrc.G(1, Math.max(0, i10)));
                    break;
                }
                break;
            case 14:
                h63 h63Var = (h63) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                arrayList9.add(yrc.k(h63Var.R1));
                arrayList9.add(yrc.E(null));
                ArrayList arrayList10 = h63Var.U1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    arrayList9.add(yrc.v(uo6.M0(2131749131, null)));
                    while (b5 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(b5);
                        l.getClass();
                        TLRPC.User b23 = cq7.w1(h63Var.a).b2(l);
                        if (b23 == null) {
                            break;
                        } else {
                            int i13 = pka.b;
                            yrc M4 = yrc.M(pka.class);
                            M4.H = b23;
                            M4.N(h63Var.V1.contains(l));
                            arrayList9.add(M4);
                            b5++;
                        }
                    }
                    break;
                }
                break;
            case 15:
                w63 w63Var = (w63) this.b;
                ArrayList arrayList11 = (ArrayList) obj;
                t1 t1Var = w63Var.a2;
                t1 t1Var2 = t1Var;
                if (t1Var == null) {
                    Context context = w63Var.getContext();
                    z6c z6cVar = w63Var.K0;
                    t1 t1Var3 = new t1((byte) 6, context, false);
                    t1Var3.setOrientation(1);
                    yi9 yi9Var = new yi9(context);
                    yi9Var.setAutoRepeat(true);
                    yi9Var.f(R.raw.utyan_streaming, v28.w1, v28.w1, null);
                    yi9Var.d();
                    t1Var3.addView(yi9Var, eff.t(v28.w1, v28.w1, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(cn.o());
                    textView.setText(uo6.a0(null, null, 2131743887, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    f8c.X(textView, d7c.A6, z6cVar);
                    t1Var3.addView(textView, eff.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    f8c.X(textView2, d7c.d5, z6cVar);
                    textView2.setText(uo6.a0(null, null, 2131742681, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    t1Var3.addView(textView2, eff.t(-2, -2, 1, 28, 0, 28, 17));
                    w63Var.a2 = t1Var3;
                    t1Var2 = t1Var3;
                }
                arrayList11.add(yrc.k(t1Var2));
                arrayList11.add(yrc.E(null));
                arrayList11.add(yrc.v(uo6.M0(2131742876, null)));
                String str3 = w63Var.V1;
                String M07 = uo6.M0(2131742877, null);
                int i14 = v63.b;
                yrc M5 = yrc.M(v63.class);
                M5.m = str3;
                M5.o = M07;
                M5.j = false;
                M5.g = false;
                arrayList11.add(M5);
                SpannableStringBuilder spannableStringBuilder = w63Var.X1;
                String M08 = uo6.M0(2131742878, null);
                yrc M6 = yrc.M(v63.class);
                M6.m = spannableStringBuilder;
                M6.o = M08;
                M6.j = true;
                M6.g = false;
                arrayList11.add(M6);
                arrayList11.add(yrc.E(w63Var.Z1 ? uo6.M0(w63Var.R1 ? 2131742873 : 2131742874, null) : null));
                break;
            case 16:
                s93 s93Var = (s93) this.b;
                TL_wallet.currencyRates currencyrates = (TL_wallet.currencyRates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    hd9.r(tL_error2.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    break;
                } else {
                    Utilities.d.b(new r93(s93Var, currencyrates, b5));
                    break;
                }
            case 17:
                eq3 eq3Var = (eq3) this.b;
                eq3Var.U1 = (Long) obj;
                eq3Var.y5();
                break;
            case 18:
                ((Runnable) this.b).run();
                break;
            case 19:
                final wq3 wq3Var = (wq3) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                int i15 = wq3Var.T;
                jq3 jq3Var = wq3Var.n0;
                vq3 vq3Var = wq3Var.W;
                ArrayList arrayList13 = wq3Var.Z;
                boolean z6 = wq3Var.V;
                HashSet hashSet = new HashSet();
                if (TextUtils.isEmpty(wq3Var.k0)) {
                    ArrayList arrayList14 = i57.e0(i15).p1;
                    ArrayList arrayList15 = new ArrayList();
                    if (arrayList14 != null) {
                        for (int i16 = 0; i16 < arrayList14.size(); i16++) {
                            TLRPC.User b24 = cq7.w1(i15).b2(Long.valueOf(im3.n(((TLRPC.TL_topPeer) arrayList14.get(i16)).peer)));
                            if (b24 != null && b24.bot) {
                                arrayList15.add(b24);
                            }
                        }
                    }
                    wq3Var.d0 = arrayList12.size();
                    if (!arrayList15.isEmpty() && !z6) {
                        if (arrayList15.size() > 5) {
                            arrayList12.add(yrc.t(uo6.M0(2131745382, null), uo6.M0(wq3Var.a0 ? 2131744896 : 2131744895, null), new View.OnClickListener() { // from class: tq3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b12 = b4;
                                    wq3 wq3Var2 = wq3Var;
                                    switch (b12) {
                                        case 0:
                                            wq3Var2.b0 = !wq3Var2.b0;
                                            wq3Var2.O(true);
                                            break;
                                        default:
                                            wq3Var2.a0 = !wq3Var2.a0;
                                            wq3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        } else {
                            arrayList12.add(yrc.s(uo6.M0(2131745382, null)));
                        }
                        int i17 = 0;
                        for (int i18 = 5; i17 < arrayList15.size() && (i17 < i18 || wq3Var.a0); i18 = 5) {
                            TLRPC.User user3 = (TLRPC.User) arrayList15.get(i17);
                            if (!hashSet.contains(Long.valueOf(user3.id))) {
                                hashSet.add(Long.valueOf(user3.id));
                                yrc x = yrc.x(user3);
                                x.r = true;
                                x.u = true;
                                x.I = jq3Var;
                                arrayList12.add(x);
                            }
                            i17++;
                        }
                    }
                    hashSet.clear();
                    wq3Var.e0 = arrayList12.size();
                    ArrayList arrayList16 = vq3Var.h;
                    if (!arrayList16.isEmpty()) {
                        if (!z6) {
                            arrayList12.add(yrc.s(uo6.M0(2131745381, null)));
                        }
                        boolean z7 = false;
                        while (i3 < arrayList16.size()) {
                            TLRPC.User user4 = (TLRPC.User) arrayList16.get(i3);
                            if (!hashSet.contains(Long.valueOf(user4.id))) {
                                hashSet.add(Long.valueOf(user4.id));
                                yrc x2 = yrc.x(user4);
                                x2.r = true;
                                x2.s = true;
                                x2.u = true;
                                x2.I = jq3Var;
                                arrayList12.add(x2);
                                z7 = true;
                            }
                            i3++;
                            z7 = z7;
                        }
                        if (vq3Var.c || !vq3Var.e) {
                            arrayList12.add(yrc.p(29));
                            arrayList12.add(yrc.p(29));
                            arrayList12.add(yrc.p(29));
                        }
                        z = z7 ? 1 : 0;
                    } else if (vq3Var.c || !vq3Var.e) {
                        if (!z6) {
                            arrayList12.add(yrc.p(30));
                        }
                        arrayList12.add(yrc.p(29));
                        arrayList12.add(yrc.p(29));
                        arrayList12.add(yrc.p(29));
                        arrayList12.add(yrc.p(29));
                    }
                    if (z) {
                        arrayList12.add(yrc.E(wq3Var.c0));
                        break;
                    }
                } else {
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.addAll(wq3Var.X);
                    arrayList17.addAll(wq3Var.Y);
                    if (!arrayList17.isEmpty()) {
                        if (arrayList17.size() <= 5 || arrayList13.isEmpty() || z6) {
                            arrayList12.add(yrc.s(uo6.M0(2131745384, null)));
                        } else {
                            arrayList12.add(yrc.t(uo6.M0(2131745384, null), uo6.M0(wq3Var.b0 ? 2131744896 : 2131744895, null), new View.OnClickListener() { // from class: tq3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b12 = b5;
                                    wq3 wq3Var2 = wq3Var;
                                    switch (b12) {
                                        case 0:
                                            wq3Var2.b0 = !wq3Var2.b0;
                                            wq3Var2.O(true);
                                            break;
                                        default:
                                            wq3Var2.a0 = !wq3Var2.a0;
                                            wq3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        }
                        int size2 = arrayList17.size();
                        if (!wq3Var.b0 && !arrayList13.isEmpty() && !z6) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i19 = 0; i19 < size2; i19++) {
                            yrc x3 = yrc.x((TLObject) arrayList17.get(i19));
                            x3.u = true;
                            x3.I = jq3Var;
                            arrayList12.add(x3);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z6) {
                        arrayList12.add(yrc.s(uo6.M0(2131745318, null)));
                        int size3 = arrayList13.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList13.get(i2);
                            i2++;
                            yrc yrcVar5 = new yrc(33);
                            yrcVar5.H = (qh7) obj4;
                            arrayList12.add(yrcVar5);
                        }
                        if (wq3Var.h0) {
                            arrayList12.add(yrc.p(1));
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
                k34 k34Var = (k34) this.b;
                String str4 = (String) obj;
                b44 b44Var = k34Var.r;
                b44Var.k1 = str4;
                b44Var.l1 = ((Integer) obj2).intValue();
                k34Var.c.G(str4);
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
