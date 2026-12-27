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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hc2 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hc2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void b(Object obj, Object obj2) {
        final ffa ffaVar = (ffa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = ffaVar.V;
        ArrayList arrayList3 = ffaVar.b0;
        int i = ffaVar.T;
        final byte b = 0;
        int i2 = 0;
        final byte b2 = 1;
        if (TextUtils.isEmpty(ffaVar.h0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    arrayList.add(lce.t(qo6.M0(2131745301, null), qo6.M0(ffaVar.a0 ? 2131744896 : 2131744895, null), new View.OnClickListener() { // from class: sq3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b;
                            ffa ffaVar2 = ffaVar;
                            switch (b3) {
                                case 0:
                                    ffaVar2.a0 = !ffaVar2.a0;
                                    ffaVar2.O(true);
                                    if (ffaVar2.a0) {
                                        an.x1(ffaVar2.j0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                                default:
                                    ffaVar2.Z = !ffaVar2.Z;
                                    ffaVar2.O(true);
                                    if (ffaVar2.Z) {
                                        an.x1(ffaVar2.j0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                            }
                        }
                    }));
                } else {
                    arrayList.add(lce.s(qo6.M0(2131745301, null)));
                }
                int size = arrayList3.size();
                if (!ffaVar.a0) {
                    size = Math.min(5, size);
                }
                for (int i3 = 0; i3 < size; i3++) {
                    lce x = lce.x((TLObject) arrayList3.get(i3));
                    x.J = true;
                    arrayList.add(x);
                }
            }
            HashMap hashMap = kq7.w1(i).W4;
            lp7 lp7Var = hashMap == null ? null : (lp7) hashMap.get(0L);
            if (lp7Var == null) {
                arrayList.add(lce.p(30));
                arrayList.add(lce.p(29));
                arrayList.add(lce.p(29));
                arrayList.add(lce.p(29));
                arrayList.add(lce.p(29));
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = lp7Var.b;
            int size2 = arrayList5.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj3 = arrayList5.get(i4);
                i4++;
                TLObject tLObject = (TLObject) obj3;
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(chat.id));
                    if (yg2.r0(chat) && (O0 == null || yg2.r0(O0))) {
                        arrayList4.add(chat);
                    }
                }
            }
            if (!arrayList4.isEmpty()) {
                arrayList.add(lce.s(qo6.M0(2131745273, null)));
            }
            int size3 = arrayList4.size();
            while (i2 < size3) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                arrayList.add(lce.x((TLRPC.Chat) obj4));
            }
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = ffaVar.W;
        int size4 = arrayList7.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj5 = arrayList7.get(i5);
            i5++;
            TLRPC.Chat chat2 = (TLRPC.Chat) obj5;
            TLRPC.Chat O02 = kq7.w1(i).O0(Long.valueOf(chat2.id));
            if (yg2.r0(chat2) && (O02 == null || yg2.r0(O02))) {
                arrayList6.add(chat2);
            }
        }
        ArrayList arrayList8 = ffaVar.X;
        int size5 = arrayList8.size();
        int i6 = 0;
        while (i6 < size5) {
            Object obj6 = arrayList8.get(i6);
            i6++;
            TLRPC.Chat chat3 = (TLRPC.Chat) obj6;
            TLRPC.Chat O03 = kq7.w1(i).O0(Long.valueOf(chat3.id));
            if (yg2.r0(chat3) && (O03 == null || yg2.r0(O03))) {
                arrayList6.add(chat3);
            }
        }
        ArrayList arrayList9 = ffaVar.Y;
        int size6 = arrayList9.size();
        int i7 = 0;
        while (i7 < size6) {
            Object obj7 = arrayList9.get(i7);
            i7++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj7;
            TLRPC.Chat O04 = kq7.w1(i).O0(Long.valueOf(chat4.id));
            if (yg2.r0(chat4) && (O04 == null || yg2.r0(O04))) {
                arrayList6.add(chat4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() <= 5 || arrayList2.isEmpty()) {
                arrayList.add(lce.s(qo6.M0(2131745376, null)));
            } else {
                arrayList.add(lce.t(qo6.M0(2131745376, null), qo6.M0(ffaVar.Z ? 2131744896 : 2131744895, null), new View.OnClickListener() { // from class: sq3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        ffa ffaVar2 = ffaVar;
                        switch (b3) {
                            case 0:
                                ffaVar2.a0 = !ffaVar2.a0;
                                ffaVar2.O(true);
                                if (ffaVar2.a0) {
                                    an.x1(ffaVar2.j0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                            default:
                                ffaVar2.Z = !ffaVar2.Z;
                                ffaVar2.O(true);
                                if (ffaVar2.Z) {
                                    an.x1(ffaVar2.j0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                        }
                    }
                }));
            }
            int size7 = arrayList6.size();
            if (!ffaVar.Z && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i8 = 0; i8 < size7; i8++) {
                arrayList.add(lce.x((TLObject) arrayList6.get(i8)));
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.add(lce.s(qo6.M0(2131745318, null)));
        int size8 = arrayList2.size();
        while (b < size8) {
            Object obj8 = arrayList2.get(b);
            lce lceVar = new lce(33);
            lceVar.H = (vh7) obj8;
            arrayList.add(lceVar);
            b++;
        }
        if (ffaVar.e0) {
            arrayList.add(lce.p(1));
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) obj2;
        dfa dfaVar = (dfa) ((yr3) this.b);
        zp3 zp3Var = dfaVar.M0;
        an.x1(zp3Var.getParentActivity().getCurrentFocus());
        y66 L = y66.L(zp3Var, (pc9) obj);
        if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info) || !TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
            y66 M = L.M();
            M.b(R.drawable.ic_ab_back, qo6.M0(2131753710, null), new sq1(L, (byte) 8), false);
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
            L.b(R.drawable.msg_channel, qo6.M0(2131744701, null), new s30(L, M, (byte) 11), false);
        }
        L.b(R.drawable.msg_info, qo6.M0(2131754939, null), new l69((Object) dfaVar, (Object) zp3Var, (Object) dfaVar.N0, (Object) L, (byte) 13), false);
        L.b(R.drawable.msg_block2, qo6.M0(2131745796, null), new l69((Object) dfaVar, (Object) zp3Var, (Object) tL_sponsoredPeer, (Object) L, (byte) 14), false);
        L.k();
        L.b(R.drawable.msg_cancel, qo6.M0(2131745884, null), new zc9(dfaVar, zp3Var, L, (byte) 22), false);
        L.Y(qo6.a0 ? 3 : 5);
        L.q0 = true;
        L.t = false;
        L.c0();
    }

    private final void d(Object obj, Object obj2) {
        n34 n34Var = (n34) this.b;
        String str = (String) obj;
        y34 y34Var = n34Var.s;
        y34Var.k1 = str;
        y34Var.l1 = ((Integer) obj2).intValue();
        n34Var.c.D(str);
    }

    private final void e(Object obj, Object obj2) {
        j94 j94Var = (j94) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        s84 s84Var = j94Var.V1;
        if (s84Var == null || !(s84Var.getDrawable() instanceof yv2)) {
            return;
        }
        yv2 yv2Var = (yv2) j94Var.V1.getDrawable();
        int intValue = num.intValue();
        int intValue2 = num2.intValue();
        zv2 zv2Var = yv2Var.c;
        if (zv2Var.a != intValue) {
            zv2 zv2Var2 = yv2Var.g;
            if (zv2Var2 != null) {
                yv2Var.c = zv2Var2;
                zv2Var = zv2Var2;
            }
            if (zv2Var.a != intValue) {
                zv2Var = new zv2(intValue, zv2Var.b ? 1 : 0);
            }
            yv2Var.g = zv2Var;
            go goVar = yv2Var.e;
            if (goVar != null) {
                goVar.f(true, 0.0f);
            }
        }
        zv2 zv2Var3 = yv2Var.d;
        if (zv2Var3.a != intValue2) {
            zv2 zv2Var4 = yv2Var.h;
            if (zv2Var4 != null) {
                yv2Var.d = zv2Var4;
                zv2Var3 = zv2Var4;
            }
            if (zv2Var3.a != intValue2) {
                zv2Var3 = new zv2(intValue2, zv2Var3.b ? 1 : 0);
            }
            yv2Var.h = zv2Var3;
            go goVar2 = yv2Var.f;
            if (goVar2 != null) {
                goVar2.f(true, 0.0f);
            }
        }
        yv2Var.invalidateSelf();
        String str = (String) j94Var.V1.getTag();
        if (num.intValue() == -1 && num2.intValue() == -1) {
            p24.j.remove(str);
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(num.intValue() >= 0 ? (String) aw2.a.get(num.intValue()) : "");
            sb.append("\u200d");
            sb.append(num2.intValue() >= 0 ? (String) aw2.a.get(num2.intValue()) : "");
            p24.j.put(str, sb.toString());
        }
        p24.r();
    }

    private final void f(Object obj, Object obj2) {
        j84 j84Var = (j84) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = j84Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            c84 c84Var = (c84) obj3;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = c84Var.b;
            if (tL_messages_stickerSet != null) {
                boolean z = tL_messages_stickerSet.set.id == j84Var.d;
                int i2 = l84.b;
                lce M = lce.M(l84.class);
                long j = tL_messages_stickerSet.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = tL_messages_stickerSet;
                M.e = z;
                arrayList.add(M);
            } else {
                TLRPC.StickerSetCovered stickerSetCovered = c84Var.a;
                if (stickerSetCovered != null) {
                    arrayList.add(l84.i(stickerSetCovered, c84Var, stickerSetCovered.set.id == j84Var.d));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        e94 e94Var = (e94) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = e94Var.I;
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
                boolean z = tL_messages_stickerSet.set.id == e94Var.d;
                int i2 = l84.b;
                lce M = lce.M(l84.class);
                long j = tL_messages_stickerSet.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = tL_messages_stickerSet;
                M.e = z;
                arrayList.add(M);
            }
        }
        ArrayList arrayList3 = e94Var.N;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            c84 c84Var = (c84) obj4;
            TLRPC.StickerSet stickerSet = c84Var.c;
            if (longSparseIntArray.indexOfKey(stickerSet.id) < 0) {
                longSparseIntArray.append(stickerSet.id, 1);
                arrayList.add(l84.i(c84Var.a, c84Var, stickerSet.id == e94Var.d));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        ca4 ca4Var = (ca4) this.b;
        ArrayList arrayList = (ArrayList) obj;
        String M0 = qo6.M0(2131743438, null);
        lce lceVar = new lce(2);
        lceVar.m = M0;
        lceVar.k = R.raw.topics_top;
        arrayList.add(lceVar);
        lce i = lce.i(1, qo6.M0(2131743441, null));
        i.N(ca4Var.c);
        arrayList.add(i);
        if (ca4Var.c) {
            arrayList.add(lce.E(null));
            arrayList.add(lce.v(qo6.M0(2131743437, null)));
            eq3 eq3Var = new eq3(ca4Var, (byte) 7);
            int i2 = aa4.b;
            lce M = lce.M(aa4.class);
            M.d = 2;
            M.H = eq3Var;
            M.A = ca4Var.e ? 2 : ca4Var.d ? 0 : 1;
            arrayList.add(M);
            arrayList.add(lce.E(qo6.M0(2131743436, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        zp5 zp5Var = (zp5) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(lce.k(zp5Var.S1));
        arrayList.add(le4.i(qo6.M0(2131750790, null), qo6.M0(2131750791, null), R.drawable.msg_gift_premium));
        arrayList.add(le4.i(qo6.M0(2131750788, null), an.I2(an.S2(qo6.M0(2131750789, null), -1, 0, new g24((Object) zp5Var, (byte) 15), null), true), R.drawable.msg_bot));
        arrayList.add(le4.i(qo6.M0(2131750786, null), qo6.M0(2131750787, null), R.drawable.menu_unlock));
        arrayList.add(le4.i(qo6.M0(2131750784, null), qo6.M0(2131750785, null), R.drawable.menu_feature_paid));
        arrayList.add(lce.F(an.M(68.0f)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jhe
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
                nc2 nc2Var = (nc2) this.b;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = nc2Var.J;
                lod lodVar = nc2Var.e;
                if (lodVar != null && nc2Var.f != null) {
                    arrayList.add(lce.j(1, lodVar));
                    arrayList.add(lce.l(2, nc2Var.f));
                    int i4 = nc2Var.c0;
                    if (i4 == 1 || i4 == 0 || nc2Var.a) {
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            View view = (View) arrayList2.get(i5);
                            arrayList.add(((Boolean) nc2Var.K.get(i5)).booleanValue() ? lce.l(i5 + 100, view) : lce.j(i5 + 100, view));
                        }
                        break;
                    }
                }
                break;
            case 1:
                cd2 cd2Var = (cd2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    x51.b0(cd2Var).g0(tL_error, false);
                }
                an.F2(cd2Var.o0);
                an.F2(cd2Var.l0);
                an.F2(cd2Var.n0);
                break;
            case 2:
                fj2 fj2Var = (fj2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    fj2Var.getMessagesController().f4(updates, false);
                    break;
                }
                break;
            case 3:
                an.i3(new ij2((hk2) this.b, (byte) 1), 1000L);
                break;
            case 4:
                lk2 lk2Var = (lk2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                wde wdeVar = (wde) obj2;
                wdeVar.J = true;
                arrayList3.add(lce.l(-5, lk2Var.U1));
                TL_account.TL_connectedBot tL_connectedBot = lk2Var.R1;
                if (tL_connectedBot != null) {
                    if (TLObject.hasFlag(tL_connectedBot.flags, 1) || TLObject.hasFlag(tL_connectedBot.flags, 2) || TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                        arrayList3.add(lce.v(qo6.M0(2131745115, null)));
                        if (TLObject.hasFlag(tL_connectedBot.flags, 1)) {
                            arrayList3.add(lce.f(qo6.M0(2131745112, null), tL_connectedBot.device, 1));
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                            i = 2;
                            arrayList3.add(lce.f(qo6.M0(2131745111, null), tL_connectedBot.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, i)) {
                            arrayList3.add(lce.f(qo6.M0(2131745113, null), qo6.x(tL_connectedBot.date, false), 3));
                        }
                        arrayList3.add(lce.E(null));
                    }
                    wdeVar.V();
                    arrayList3.add(lce.v(qo6.M0(2131752762, null)));
                    lce y = lce.y(-1, qo6.M0(2131752724, null));
                    y.N(lk2Var.Z1);
                    arrayList3.add(y);
                    int i6 = lk2.e2;
                    lce y2 = lce.y(-2, qo6.M0(2131752719, null));
                    y2.N(!lk2Var.Z1);
                    arrayList3.add(y2);
                    wdeVar.U();
                    arrayList3.add(lce.E(null));
                    o71 o71Var = lk2Var.T1;
                    if (o71Var != null) {
                        o71Var.a(arrayList3, wdeVar, true);
                    }
                    arrayList3.add(lce.E(qo6.M0(2131752761, null)));
                    break;
                }
                break;
            case 5:
                final uk2 uk2Var = (uk2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                wde wdeVar2 = (wde) obj2;
                LongSparseArray longSparseArray = uk2Var.R;
                String M0 = qo6.M0(2131752726, null);
                String M02 = qo6.M0(2131752725, null);
                lce lceVar = new lce(2);
                lceVar.m = M0;
                lceVar.p = M02;
                lceVar.n = "tg_superplaceholders_android_2";
                lceVar.o = "🤖🏝️";
                lceVar.A = e38.E1;
                arrayList4.add(lceVar);
                if (uk2Var.Q != null) {
                    wdeVar2.V();
                    long j = uk2Var.Q.id;
                    lce lceVar2 = new lce(13);
                    lceVar2.y = j;
                    lceVar2.N(true);
                    lceVar2.E = new View.OnClickListener() { // from class: pk2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b6 = b5;
                            uk2 uk2Var2 = uk2Var;
                            switch (b6) {
                                case 0:
                                    uk2Var2.Q = null;
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights = uk2Var2.N;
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
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights2 = uk2Var2.N;
                                    if (!tL_businessBotRights2.edit_name || !tL_businessBotRights2.edit_bio || !tL_businessBotRights2.edit_profile_photo || !tL_businessBotRights2.edit_username) {
                                        uk2Var2.h0(-14, true, new nk2(uk2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights2.edit_username = false;
                                        tL_businessBotRights2.edit_profile_photo = false;
                                        tL_businessBotRights2.edit_bio = false;
                                        tL_businessBotRights2.edit_name = false;
                                        uk2Var2.c.j3.O(true);
                                        uk2Var2.i0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = uk2Var2.N;
                                    if (!tL_businessBotRights3.view_gifts || !tL_businessBotRights3.sell_gifts || !tL_businessBotRights3.change_gift_settings || !tL_businessBotRights3.transfer_and_upgrade_gifts || !tL_businessBotRights3.transfer_stars) {
                                        uk2Var2.h0(-17, true, new nk2(uk2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights3.transfer_stars = false;
                                        tL_businessBotRights3.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights3.change_gift_settings = false;
                                        tL_businessBotRights3.sell_gifts = false;
                                        tL_businessBotRights3.view_gifts = false;
                                        uk2Var2.c.j3.O(true);
                                        uk2Var2.i0(true);
                                        break;
                                    }
                                default:
                                    uk2Var2.N.manage_stories = !r4.manage_stories;
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(lceVar2);
                    wdeVar2.U();
                    b = 1;
                } else {
                    wdeVar2.V();
                    arrayList4.add(lce.k(uk2Var.e));
                    longSparseArray.clear();
                    int i7 = 0;
                    byte b6 = 0;
                    while (i7 < uk2Var.d.d.size()) {
                        TLObject tLObject = (TLObject) uk2Var.d.d.get(i7);
                        if (tLObject instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) tLObject;
                            if (user.bot) {
                                byte b7 = b4;
                                long j2 = user.id;
                                b3 = b7;
                                String str = uk2Var.H;
                                lce lceVar3 = new lce(13);
                                lceVar3.y = j2;
                                lceVar3.o = str;
                                arrayList4.add(lceVar3);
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
                    for (int i8 = 0; i8 < uk2Var.d.e.size(); i8++) {
                        TLObject tLObject2 = (TLObject) uk2Var.d.e.get(i8);
                        if (tLObject2 instanceof TLRPC.User) {
                            TLRPC.User user2 = (TLRPC.User) tLObject2;
                            if (user2.bot) {
                                long j3 = user2.id;
                                String str2 = uk2Var.H;
                                lce lceVar4 = new lce(13);
                                lceVar4.y = j3;
                                lceVar4.o = str2;
                                arrayList4.add(lceVar4);
                                longSparseArray.put(user2.id, user2);
                                b6 = b;
                            }
                        }
                    }
                    if (longSparseArray.size() > 0 || !(!TextUtils.isEmpty(uk2Var.f.getText().toString()) || uk2Var.d.e() || uk2Var.y)) {
                        b2 = b6;
                    } else {
                        arrayList4.add(lce.k(uk2Var.n));
                        b2 = b;
                    }
                    uk2Var.h.setVisibility(b2 != 0 ? 0 : 8);
                    wdeVar2.U();
                }
                arrayList4.add(lce.E(qo6.M0(2131752758, null)));
                wdeVar2.V();
                lce v = lce.v(qo6.M0(2131752762, null));
                v.g = uk2Var.Q != null ? b : 0;
                arrayList4.add(v);
                lce y3 = lce.y(-1, qo6.M0(2131752724, null));
                y3.N(uk2Var.M);
                y3.g = uk2Var.Q != null ? b : 0;
                arrayList4.add(y3);
                lce y4 = lce.y(-2, qo6.M0(2131752719, null));
                y4.N(!uk2Var.M);
                y4.g = uk2Var.Q != null ? b : 0;
                arrayList4.add(y4);
                wdeVar2.U();
                arrayList4.add(lce.E(null));
                uk2Var.w.a(arrayList4, wdeVar2, uk2Var.Q != null ? b : 0);
                arrayList4.add(lce.E(qo6.M0(2131752761, null)));
                if (uk2Var.Q != null) {
                    wdeVar2.V();
                    arrayList4.add(lce.v(qo6.M0(2131752751, null)));
                    String M03 = qo6.M0(2131752738, null);
                    StringBuilder sb = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights = uk2Var.N;
                    sb.append((tL_businessBotRights.reply ? 1 : 0) + 1 + (tL_businessBotRights.read_messages ? 1 : 0) + (tL_businessBotRights.delete_sent_messages ? 1 : 0) + (tL_businessBotRights.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    lce o = lce.o(-4, M03, sb.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights2 = uk2Var.N;
                    o.N((tL_businessBotRights2.reply && tL_businessBotRights2.read_messages && tL_businessBotRights2.delete_received_messages && tL_businessBotRights2.delete_sent_messages) ? b : 0);
                    o.f = !uk2Var.T;
                    boolean z2 = b;
                    final byte b8 = z2 ? (byte) 1 : (byte) 0;
                    o.E = new View.OnClickListener() { // from class: pk2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b8;
                            uk2 uk2Var2 = uk2Var;
                            switch (b62) {
                                case 0:
                                    uk2Var2.Q = null;
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = uk2Var2.N;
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
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = uk2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        uk2Var2.h0(-14, true, new nk2(uk2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        uk2Var2.c.j3.O(true);
                                        uk2Var2.i0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = uk2Var2.N;
                                    if (!tL_businessBotRights32.view_gifts || !tL_businessBotRights32.sell_gifts || !tL_businessBotRights32.change_gift_settings || !tL_businessBotRights32.transfer_and_upgrade_gifts || !tL_businessBotRights32.transfer_stars) {
                                        uk2Var2.h0(-17, true, new nk2(uk2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights32.transfer_stars = false;
                                        tL_businessBotRights32.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights32.change_gift_settings = false;
                                        tL_businessBotRights32.sell_gifts = false;
                                        tL_businessBotRights32.view_gifts = false;
                                        uk2Var2.c.j3.O(true);
                                        uk2Var2.i0(true);
                                        break;
                                    }
                                default:
                                    uk2Var2.N.manage_stories = !r4.manage_stories;
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o);
                    if (uk2Var.T) {
                        lce A = lce.A(-5, qo6.M0(2131752740, null));
                        A.N(z2);
                        A.g = false;
                        A.i = z2 ? 1 : 0;
                        arrayList4.add(A);
                        lce A2 = lce.A(-6, qo6.M0(2131752739, null));
                        A2.N(uk2Var.N.reply);
                        A2.i = z2 ? 1 : 0;
                        arrayList4.add(A2);
                        lce A3 = lce.A(-7, qo6.M0(2131752741, null));
                        A3.N(uk2Var.N.read_messages);
                        A3.i = z2 ? 1 : 0;
                        arrayList4.add(A3);
                        lce A4 = lce.A(-8, qo6.M0(2131752742, null));
                        A4.N(uk2Var.N.delete_sent_messages);
                        A4.i = z2 ? 1 : 0;
                        arrayList4.add(A4);
                        lce A5 = lce.A(-9, qo6.M0(2131752743, null));
                        A5.N(uk2Var.N.delete_received_messages);
                        A5.i = z2 ? 1 : 0;
                        arrayList4.add(A5);
                    }
                    String M04 = qo6.M0(2131752734, null);
                    StringBuilder sb2 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights3 = uk2Var.N;
                    sb2.append((tL_businessBotRights3.edit_name ? 1 : 0) + (tL_businessBotRights3.edit_bio ? 1 : 0) + (tL_businessBotRights3.edit_profile_photo ? 1 : 0) + (tL_businessBotRights3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    lce o2 = lce.o(-10, M04, sb2.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights4 = uk2Var.N;
                    o2.N(tL_businessBotRights4.edit_name && tL_businessBotRights4.edit_bio && tL_businessBotRights4.edit_profile_photo && tL_businessBotRights4.edit_username);
                    o2.f = !uk2Var.U;
                    final byte b9 = 2;
                    o2.E = new View.OnClickListener() { // from class: pk2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b9;
                            uk2 uk2Var2 = uk2Var;
                            switch (b62) {
                                case 0:
                                    uk2Var2.Q = null;
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = uk2Var2.N;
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
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = uk2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        uk2Var2.h0(-14, true, new nk2(uk2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        uk2Var2.c.j3.O(true);
                                        uk2Var2.i0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = uk2Var2.N;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        uk2Var2.h0(-17, true, new nk2(uk2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        uk2Var2.c.j3.O(true);
                                        uk2Var2.i0(true);
                                        break;
                                    }
                                default:
                                    uk2Var2.N.manage_stories = !r4.manage_stories;
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o2);
                    if (uk2Var.U) {
                        lce A6 = lce.A(-11, qo6.M0(2131752736, null));
                        A6.N(uk2Var.N.edit_name);
                        A6.i = 1;
                        arrayList4.add(A6);
                        lce A7 = lce.A(-12, qo6.M0(2131752737, null));
                        A7.N(uk2Var.N.edit_bio);
                        A7.i = 1;
                        arrayList4.add(A7);
                        lce A8 = lce.A(-13, qo6.M0(2131752735, null));
                        A8.N(uk2Var.N.edit_profile_photo);
                        A8.i = 1;
                        arrayList4.add(A8);
                        lce A9 = lce.A(-14, qo6.M0(2131752733, null));
                        A9.N(uk2Var.N.edit_username);
                        A9.i = 1;
                        arrayList4.add(A9);
                    }
                    String M05 = qo6.M0(2131752750, null);
                    StringBuilder sb3 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights5 = uk2Var.N;
                    sb3.append((tL_businessBotRights5.view_gifts ? 1 : 0) + (tL_businessBotRights5.sell_gifts ? 1 : 0) + (tL_businessBotRights5.change_gift_settings ? 1 : 0) + (tL_businessBotRights5.transfer_and_upgrade_gifts ? 1 : 0) + (tL_businessBotRights5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    lce o3 = lce.o(-15, M05, sb3.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights6 = uk2Var.N;
                    o3.N(tL_businessBotRights6.view_gifts && tL_businessBotRights6.sell_gifts && tL_businessBotRights6.change_gift_settings && tL_businessBotRights6.transfer_and_upgrade_gifts && tL_businessBotRights6.transfer_stars);
                    o3.f = !uk2Var.V;
                    final byte b10 = 3;
                    o3.E = new View.OnClickListener() { // from class: pk2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b10;
                            uk2 uk2Var2 = uk2Var;
                            switch (b62) {
                                case 0:
                                    uk2Var2.Q = null;
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = uk2Var2.N;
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
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = uk2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        uk2Var2.h0(-14, true, new nk2(uk2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        uk2Var2.c.j3.O(true);
                                        uk2Var2.i0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = uk2Var2.N;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        uk2Var2.h0(-17, true, new nk2(uk2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        uk2Var2.c.j3.O(true);
                                        uk2Var2.i0(true);
                                        break;
                                    }
                                default:
                                    uk2Var2.N.manage_stories = !r4.manage_stories;
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o3);
                    if (uk2Var.V) {
                        lce A10 = lce.A(-16, qo6.M0(2131752745, null));
                        A10.N(uk2Var.N.view_gifts);
                        A10.i = 1;
                        arrayList4.add(A10);
                        lce A11 = lce.A(-17, qo6.M0(2131752749, null));
                        A11.N(uk2Var.N.sell_gifts);
                        A11.i = 1;
                        arrayList4.add(A11);
                        lce A12 = lce.A(-18, qo6.M0(2131752748, null));
                        A12.N(uk2Var.N.change_gift_settings);
                        A12.i = 1;
                        arrayList4.add(A12);
                        lce A13 = lce.A(-19, qo6.M0(2131752747, null));
                        A13.N(uk2Var.N.transfer_and_upgrade_gifts);
                        A13.i = 1;
                        arrayList4.add(A13);
                        lce A14 = lce.A(-20, qo6.M0(2131752746, null));
                        A14.N(uk2Var.N.transfer_stars);
                        A14.i = 1;
                        arrayList4.add(A14);
                    }
                    lce o4 = lce.o(-21, qo6.M0(2131752732, null), "");
                    o4.N(uk2Var.N.manage_stories);
                    final byte b11 = 4;
                    o4.E = new View.OnClickListener() { // from class: pk2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b11;
                            uk2 uk2Var2 = uk2Var;
                            switch (b62) {
                                case 0:
                                    uk2Var2.Q = null;
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = uk2Var2.N;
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
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = uk2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        uk2Var2.h0(-14, true, new nk2(uk2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        uk2Var2.c.j3.O(true);
                                        uk2Var2.i0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = uk2Var2.N;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        uk2Var2.h0(-17, true, new nk2(uk2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        uk2Var2.c.j3.O(true);
                                        uk2Var2.i0(true);
                                        break;
                                    }
                                default:
                                    uk2Var2.N.manage_stories = !r4.manage_stories;
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o4);
                    wdeVar2.U();
                    arrayList4.add(lce.D(-4, null));
                    arrayList4.add(lce.D(-5, null));
                    arrayList4.add(lce.D(-6, null));
                    arrayList4.add(lce.D(-7, null));
                    break;
                }
                break;
            case 6:
                ((us4) this.b).Z(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                break;
            case 7:
                ur2 ur2Var = (ur2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                arrayList5.add(lce.G(0, an.M(12.0f)));
                arrayList5.add(lce.j(1, ur2Var.T1));
                arrayList5.add(lce.G(2, an.M(12.0f)));
                arrayList5.add(lce.u(3, qo6.M0(2131751870, null)));
                ur2Var.W1 = arrayList5.size();
                String M06 = qo6.M0(2131751869, null);
                boolean z3 = ur2Var.V1;
                lce z4 = lce.z(e38.g2, M06, qo6.M0(z3 ? 2131751868 : 2131751867, null));
                z4.N(!ur2Var.S1);
                arrayList5.add(z4);
                lce z5 = lce.z(e38.f2, qo6.M0(2131751873, null), qo6.M0(z3 ? 2131751872 : 2131751871, null));
                z5.N(ur2Var.S1);
                arrayList5.add(z5);
                arrayList5.add(lce.D(6, qo6.M0(2131751874, null)));
                break;
            case 8:
                ((ArrayList) obj).add(lce.j(0, ((js2) this.b).R1));
                break;
            case 9:
                ((us2) this.b).w.c((ArrayList) obj);
                break;
            case 10:
                ty2 ty2Var = (ty2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                TLRPC.User b22 = ty2Var.getMessagesController().b2(Long.valueOf(ty2Var.L));
                arrayList6.add(lce.k(ty2Var.Z));
                arrayList6.add(lce.k(ty2Var.b));
                arrayList6.add(lce.k(ty2Var.c));
                if (TextUtils.isEmpty(ty2Var.j0())) {
                    arrayList6.add(lce.E(an.L2(an.X2(qo6.M0(2131748043, null)), zfe.k(b22, true), "%1$s")));
                } else if (ty2Var.O) {
                    arrayList6.add(lce.E(an.X2(qo6.a0("MobileVisibleInfo", null, 2131748042, zfe.k(b22, true)))));
                } else {
                    arrayList6.add(lce.E(null));
                }
                if (ty2Var.M && ty2Var.O) {
                    lce i9 = lce.i(2, qo6.M0(2131754440, null));
                    i9.N(ty2Var.b0);
                    arrayList6.add(i9);
                    arrayList6.add(lce.E(qo6.a0(null, null, 2131754439, zfe.k(b22, true))));
                }
                arrayList6.add(lce.k(ty2Var.d));
                arrayList6.add(lce.E(qo6.M0(2131754387, null)));
                if (!ty2Var.M) {
                    TLRPC.UserFull c2 = ty2Var.getMessagesController().c2(ty2Var.L);
                    if (c2 != null && c2.birthday == null) {
                        arrayList6.add(lce.k(ty2Var.J));
                    }
                    arrayList6.add(lce.k(ty2Var.y));
                    arrayList6.add(lce.k(ty2Var.H));
                    if (b22 != null && (userProfilePhoto = b22.photo) != null && userProfilePhoto.personal) {
                        arrayList6.add(lce.k(ty2Var.I));
                    }
                    arrayList6.add(lce.E(null));
                    lce e = lce.e(1, qo6.M0(2131751475, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(lce.E(null));
                if (ty2Var.c0) {
                    an.h3(new jy2(ty2Var, b22, b5));
                    ty2Var.c0 = false;
                    an.i3(new hy2(ty2Var, b4), 200L);
                    break;
                }
                break;
            case 11:
                ((h13) this.b).f((Bitmap) obj, (Bitmap) obj2);
                break;
            case 12:
                d13 d13Var = (d13) this.b;
                CharSequence charSequence = (CharSequence) obj;
                qhe qheVar = (qhe) obj2;
                h13 h13Var = d13Var.a;
                f13 f13Var = h13Var.l;
                if (f13Var != null) {
                    f13Var.q(charSequence, TextUtils.join("", h13Var.o), qheVar != null ? new pw1(d13Var, qheVar, (byte) 14) : null);
                    if (qheVar == null) {
                        h13Var.d();
                        break;
                    }
                }
                break;
            case 13:
                h33 h33Var = (h33) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                ArrayList arrayList8 = h33Var.U1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int M = an.M(13.0f) + ((an.q.y - a.getCurrentActionBarHeight()) - an.M(68.0f));
                    int M2 = an.M(88.0f) + h33Var.f2;
                    arrayList7.add(lce.G(0, M2));
                    int i10 = M - M2;
                    int size = arrayList8.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj3 = arrayList8.get(i11);
                        i11++;
                        for (TLRPC.TL_help_country tL_help_country : (List) h33Var.T1.get((String) obj3)) {
                            if (TextUtils.isEmpty(h33Var.W1) || yka.X0(tL_help_country, an.N3(h33Var.W1).toLowerCase())) {
                                i10 -= an.M(44.0f);
                                boolean containsKey = h33Var.d2.containsKey(tL_help_country.iso2);
                                int i12 = g33.b;
                                lce M3 = lce.M(g33.class);
                                M3.m = tL_help_country.iso2;
                                M3.H = tL_help_country;
                                M3.e = containsKey;
                                arrayList7.add(M3);
                            }
                        }
                    }
                    arrayList7.add(lce.G(1, Math.max(0, i10)));
                    break;
                }
                break;
            case 14:
                b63 b63Var = (b63) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                arrayList9.add(lce.k(b63Var.R1));
                arrayList9.add(lce.E(null));
                ArrayList arrayList10 = b63Var.U1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    arrayList9.add(lce.v(qo6.M0(2131749131, null)));
                    while (b5 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(b5);
                        l.getClass();
                        TLRPC.User b23 = kq7.w1(b63Var.a).b2(l);
                        if (b23 == null) {
                            break;
                        } else {
                            int i13 = ila.b;
                            lce M4 = lce.M(ila.class);
                            M4.H = b23;
                            M4.N(b63Var.V1.contains(l));
                            arrayList9.add(M4);
                            b5++;
                        }
                    }
                    break;
                }
                break;
            case 15:
                q63 q63Var = (q63) this.b;
                ArrayList arrayList11 = (ArrayList) obj;
                t1 t1Var = q63Var.a2;
                t1 t1Var2 = t1Var;
                if (t1Var == null) {
                    Context context = q63Var.getContext();
                    krd krdVar = q63Var.K0;
                    t1 t1Var3 = new t1((byte) 6, context, false);
                    t1Var3.setOrientation(1);
                    tj9 tj9Var = new tj9(context);
                    tj9Var.setAutoRepeat(true);
                    tj9Var.f(R.raw.utyan_streaming, e38.w1, e38.w1, null);
                    tj9Var.d();
                    t1Var3.addView(tj9Var, tzg.t(e38.w1, e38.w1, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(an.o());
                    textView.setText(qo6.a0(null, null, 2131743887, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    qsd.X(textView, ord.A6, krdVar);
                    t1Var3.addView(textView, tzg.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    qsd.X(textView2, ord.d5, krdVar);
                    textView2.setText(qo6.a0(null, null, 2131742681, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    t1Var3.addView(textView2, tzg.t(-2, -2, 1, 28, 0, 28, 17));
                    q63Var.a2 = t1Var3;
                    t1Var2 = t1Var3;
                }
                arrayList11.add(lce.k(t1Var2));
                arrayList11.add(lce.E(null));
                arrayList11.add(lce.v(qo6.M0(2131742876, null)));
                String str3 = q63Var.V1;
                String M07 = qo6.M0(2131742877, null);
                int i14 = p63.b;
                lce M5 = lce.M(p63.class);
                M5.m = str3;
                M5.o = M07;
                M5.j = false;
                M5.g = false;
                arrayList11.add(M5);
                SpannableStringBuilder spannableStringBuilder = q63Var.X1;
                String M08 = qo6.M0(2131742878, null);
                lce M6 = lce.M(p63.class);
                M6.m = spannableStringBuilder;
                M6.o = M08;
                M6.j = true;
                M6.g = false;
                arrayList11.add(M6);
                arrayList11.add(lce.E(q63Var.Z1 ? qo6.M0(q63Var.R1 ? 2131742873 : 2131742874, null) : null));
                break;
            case 16:
                l93 l93Var = (l93) this.b;
                coc cocVar = (coc) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    de9.r(tL_error2.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    break;
                } else {
                    Utilities.d.b(new k93(l93Var, cocVar, b5));
                    break;
                }
            case 17:
                zp3 zp3Var = (zp3) this.b;
                zp3Var.U1 = (Long) obj;
                zp3Var.y5();
                break;
            case 18:
                ((Runnable) this.b).run();
                break;
            case 19:
                final rq3 rq3Var = (rq3) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                int i15 = rq3Var.T;
                eq3 eq3Var = rq3Var.n0;
                qq3 qq3Var = rq3Var.W;
                ArrayList arrayList13 = rq3Var.Z;
                boolean z6 = rq3Var.V;
                HashSet hashSet = new HashSet();
                if (TextUtils.isEmpty(rq3Var.k0)) {
                    ArrayList arrayList14 = q57.e0(i15).p1;
                    ArrayList arrayList15 = new ArrayList();
                    if (arrayList14 != null) {
                        for (int i16 = 0; i16 < arrayList14.size(); i16++) {
                            TLRPC.User b24 = kq7.w1(i15).b2(Long.valueOf(dm3.n(((t9c) arrayList14.get(i16)).peer)));
                            if (b24 != null && b24.bot) {
                                arrayList15.add(b24);
                            }
                        }
                    }
                    rq3Var.d0 = arrayList12.size();
                    if (!arrayList15.isEmpty() && !z6) {
                        if (arrayList15.size() > 5) {
                            arrayList12.add(lce.t(qo6.M0(2131745382, null), qo6.M0(rq3Var.a0 ? 2131744896 : 2131744895, null), new View.OnClickListener() { // from class: oq3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b12 = b4;
                                    rq3 rq3Var2 = rq3Var;
                                    switch (b12) {
                                        case 0:
                                            rq3Var2.b0 = !rq3Var2.b0;
                                            rq3Var2.O(true);
                                            break;
                                        default:
                                            rq3Var2.a0 = !rq3Var2.a0;
                                            rq3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        } else {
                            arrayList12.add(lce.s(qo6.M0(2131745382, null)));
                        }
                        int i17 = 0;
                        for (int i18 = 5; i17 < arrayList15.size() && (i17 < i18 || rq3Var.a0); i18 = 5) {
                            TLRPC.User user3 = (TLRPC.User) arrayList15.get(i17);
                            if (!hashSet.contains(Long.valueOf(user3.id))) {
                                hashSet.add(Long.valueOf(user3.id));
                                lce x = lce.x(user3);
                                x.r = true;
                                x.u = true;
                                x.I = eq3Var;
                                arrayList12.add(x);
                            }
                            i17++;
                        }
                    }
                    hashSet.clear();
                    rq3Var.e0 = arrayList12.size();
                    ArrayList arrayList16 = qq3Var.h;
                    if (!arrayList16.isEmpty()) {
                        if (!z6) {
                            arrayList12.add(lce.s(qo6.M0(2131745381, null)));
                        }
                        boolean z7 = false;
                        while (i3 < arrayList16.size()) {
                            TLRPC.User user4 = (TLRPC.User) arrayList16.get(i3);
                            if (!hashSet.contains(Long.valueOf(user4.id))) {
                                hashSet.add(Long.valueOf(user4.id));
                                lce x2 = lce.x(user4);
                                x2.r = true;
                                x2.s = true;
                                x2.u = true;
                                x2.I = eq3Var;
                                arrayList12.add(x2);
                                z7 = true;
                            }
                            i3++;
                            z7 = z7;
                        }
                        if (qq3Var.c || !qq3Var.e) {
                            arrayList12.add(lce.p(29));
                            arrayList12.add(lce.p(29));
                            arrayList12.add(lce.p(29));
                        }
                        z = z7 ? 1 : 0;
                    } else if (qq3Var.c || !qq3Var.e) {
                        if (!z6) {
                            arrayList12.add(lce.p(30));
                        }
                        arrayList12.add(lce.p(29));
                        arrayList12.add(lce.p(29));
                        arrayList12.add(lce.p(29));
                        arrayList12.add(lce.p(29));
                    }
                    if (z) {
                        arrayList12.add(lce.E(rq3Var.c0));
                        break;
                    }
                } else {
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.addAll(rq3Var.X);
                    arrayList17.addAll(rq3Var.Y);
                    if (!arrayList17.isEmpty()) {
                        if (arrayList17.size() <= 5 || arrayList13.isEmpty() || z6) {
                            arrayList12.add(lce.s(qo6.M0(2131745384, null)));
                        } else {
                            arrayList12.add(lce.t(qo6.M0(2131745384, null), qo6.M0(rq3Var.b0 ? 2131744896 : 2131744895, null), new View.OnClickListener() { // from class: oq3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b12 = b5;
                                    rq3 rq3Var2 = rq3Var;
                                    switch (b12) {
                                        case 0:
                                            rq3Var2.b0 = !rq3Var2.b0;
                                            rq3Var2.O(true);
                                            break;
                                        default:
                                            rq3Var2.a0 = !rq3Var2.a0;
                                            rq3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        }
                        int size2 = arrayList17.size();
                        if (!rq3Var.b0 && !arrayList13.isEmpty() && !z6) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i19 = 0; i19 < size2; i19++) {
                            lce x3 = lce.x((TLObject) arrayList17.get(i19));
                            x3.u = true;
                            x3.I = eq3Var;
                            arrayList12.add(x3);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z6) {
                        arrayList12.add(lce.s(qo6.M0(2131745318, null)));
                        int size3 = arrayList13.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList13.get(i2);
                            i2++;
                            lce lceVar5 = new lce(33);
                            lceVar5.H = (vh7) obj4;
                            arrayList12.add(lceVar5);
                        }
                        if (rq3Var.h0) {
                            arrayList12.add(lce.p(1));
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
                h34 h34Var = (h34) this.b;
                String str4 = (String) obj;
                y34 y34Var = h34Var.r;
                y34Var.k1 = str4;
                y34Var.l1 = ((Integer) obj2).intValue();
                h34Var.c.G(str4);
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
