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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t82 implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t82(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void b(Object obj, Object obj2) {
        final uz9 uz9Var = (uz9) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = uz9Var.S;
        ArrayList arrayList3 = uz9Var.Y;
        int i = uz9Var.Q;
        final byte b = 0;
        int i2 = 0;
        final byte b2 = 1;
        if (TextUtils.isEmpty(uz9Var.e0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    arrayList.add(tac.s(sc6.M0(2131745459, null), sc6.M0(uz9Var.X ? 2131745060 : 2131745059, null), new View.OnClickListener() { // from class: xk3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b;
                            uz9 uz9Var2 = uz9Var;
                            switch (b3) {
                                case 0:
                                    uz9Var2.X = !uz9Var2.X;
                                    uz9Var2.O(true);
                                    if (uz9Var2.X) {
                                        gl.u1(uz9Var2.g0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                                default:
                                    uz9Var2.W = !uz9Var2.W;
                                    uz9Var2.O(true);
                                    if (uz9Var2.W) {
                                        gl.u1(uz9Var2.g0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                            }
                        }
                    }));
                } else {
                    arrayList.add(tac.r(sc6.M0(2131745459, null)));
                }
                int size = arrayList3.size();
                if (!uz9Var.X) {
                    size = Math.min(5, size);
                }
                for (int i3 = 0; i3 < size; i3++) {
                    tac w = tac.w((TLObject) arrayList3.get(i3));
                    w.J = true;
                    arrayList.add(w);
                }
            }
            HashMap hashMap = ce7.s1(i).O4;
            ed7 ed7Var = hashMap == null ? null : (ed7) hashMap.get(0L);
            if (ed7Var == null) {
                arrayList.add(tac.p(30));
                arrayList.add(tac.p(29));
                arrayList.add(tac.p(29));
                arrayList.add(tac.p(29));
                arrayList.add(tac.p(29));
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = ed7Var.b;
            int size2 = arrayList5.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj3 = arrayList5.get(i4);
                i4++;
                TLObject tLObject = (TLObject) obj3;
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(chat.id));
                    if (fd2.r0(chat) && (M0 == null || fd2.r0(M0))) {
                        arrayList4.add(chat);
                    }
                }
            }
            if (!arrayList4.isEmpty()) {
                arrayList.add(tac.r(sc6.M0(2131745431, null)));
            }
            int size3 = arrayList4.size();
            while (i2 < size3) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                arrayList.add(tac.w((TLRPC.Chat) obj4));
            }
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = uz9Var.T;
        int size4 = arrayList7.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj5 = arrayList7.get(i5);
            i5++;
            TLRPC.Chat chat2 = (TLRPC.Chat) obj5;
            TLRPC.Chat M02 = ce7.s1(i).M0(Long.valueOf(chat2.id));
            if (fd2.r0(chat2) && (M02 == null || fd2.r0(M02))) {
                arrayList6.add(chat2);
            }
        }
        ArrayList arrayList8 = uz9Var.U;
        int size5 = arrayList8.size();
        int i6 = 0;
        while (i6 < size5) {
            Object obj6 = arrayList8.get(i6);
            i6++;
            TLRPC.Chat chat3 = (TLRPC.Chat) obj6;
            TLRPC.Chat M03 = ce7.s1(i).M0(Long.valueOf(chat3.id));
            if (fd2.r0(chat3) && (M03 == null || fd2.r0(M03))) {
                arrayList6.add(chat3);
            }
        }
        ArrayList arrayList9 = uz9Var.V;
        int size6 = arrayList9.size();
        int i7 = 0;
        while (i7 < size6) {
            Object obj7 = arrayList9.get(i7);
            i7++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj7;
            TLRPC.Chat M04 = ce7.s1(i).M0(Long.valueOf(chat4.id));
            if (fd2.r0(chat4) && (M04 == null || fd2.r0(M04))) {
                arrayList6.add(chat4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() <= 5 || arrayList2.isEmpty()) {
                arrayList.add(tac.r(sc6.M0(2131745534, null)));
            } else {
                arrayList.add(tac.s(sc6.M0(2131745534, null), sc6.M0(uz9Var.W ? 2131745060 : 2131745059, null), new View.OnClickListener() { // from class: xk3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        uz9 uz9Var2 = uz9Var;
                        switch (b3) {
                            case 0:
                                uz9Var2.X = !uz9Var2.X;
                                uz9Var2.O(true);
                                if (uz9Var2.X) {
                                    gl.u1(uz9Var2.g0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                            default:
                                uz9Var2.W = !uz9Var2.W;
                                uz9Var2.O(true);
                                if (uz9Var2.W) {
                                    gl.u1(uz9Var2.g0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                        }
                    }
                }));
            }
            int size7 = arrayList6.size();
            if (!uz9Var.W && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i8 = 0; i8 < size7; i8++) {
                arrayList.add(tac.w((TLObject) arrayList6.get(i8)));
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.add(tac.r(sc6.M0(2131745476, null)));
        int size8 = arrayList2.size();
        while (b < size8) {
            Object obj8 = arrayList2.get(b);
            tac tacVar = new tac(33);
            tacVar.H = (y57) obj8;
            arrayList.add(tacVar);
            b++;
        }
        if (uz9Var.b0) {
            arrayList.add(tac.p(1));
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) obj2;
        sz9 sz9Var = (sz9) ((dm3) this.b);
        dk3 dk3Var = sz9Var.J0;
        gl.u1(dk3Var.getParentActivity().getCurrentFocus());
        gv5 L = gv5.L(dk3Var, (hx8) obj);
        byte b = 10;
        if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info) || !TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
            gv5 M = L.M();
            M.b(R.drawable.ic_ab_back, sc6.M0(2131753741, null), new xn1(L, (byte) 11), false);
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
            L.b(R.drawable.msg_channel, sc6.M0(2131744897, null), new b10(L, M, b), false);
        }
        L.b(R.drawable.msg_info, sc6.M0(2131754939, null), new rr8((Object) sz9Var, (Object) dk3Var, (Object) sz9Var.K0, (Object) L, (byte) 14), false);
        L.b(R.drawable.msg_block2, sc6.M0(2131745953, null), new rr8((Object) sz9Var, (Object) dk3Var, (Object) tL_sponsoredPeer, (Object) L, (byte) 15), false);
        L.k();
        L.b(R.drawable.msg_cancel, sc6.M0(2131746039, null), new hp9(sz9Var, dk3Var, L, b), false);
        L.Y(sc6.a0 ? 3 : 5);
        L.j0 = true;
        L.t = false;
        L.c0();
    }

    private final void d(Object obj, Object obj2) {
        xw3 xw3Var = (xw3) this.b;
        String str = (String) obj;
        ix3 ix3Var = xw3Var.s;
        ix3Var.l1 = str;
        ix3Var.m1 = ((Integer) obj2).intValue();
        xw3Var.c.D(str);
    }

    private final void e(Object obj, Object obj2) {
        x24 x24Var = (x24) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        g24 g24Var = x24Var.S1;
        if (g24Var == null || !(g24Var.getDrawable() instanceof qr2)) {
            return;
        }
        qr2 qr2Var = (qr2) x24Var.S1.getDrawable();
        int intValue = num.intValue();
        int intValue2 = num2.intValue();
        rr2 rr2Var = qr2Var.c;
        if (rr2Var.a != intValue) {
            rr2 rr2Var2 = qr2Var.g;
            if (rr2Var2 != null) {
                qr2Var.c = rr2Var2;
                rr2Var = rr2Var2;
            }
            if (rr2Var.a != intValue) {
                rr2Var = new rr2(intValue, rr2Var.b ? 1 : 0);
            }
            qr2Var.g = rr2Var;
            lm lmVar = qr2Var.e;
            if (lmVar != null) {
                lmVar.e(true, 0.0f);
            }
        }
        rr2 rr2Var3 = qr2Var.d;
        if (rr2Var3.a != intValue2) {
            rr2 rr2Var4 = qr2Var.h;
            if (rr2Var4 != null) {
                qr2Var.d = rr2Var4;
                rr2Var3 = rr2Var4;
            }
            if (rr2Var3.a != intValue2) {
                rr2Var3 = new rr2(intValue2, rr2Var3.b ? 1 : 0);
            }
            qr2Var.h = rr2Var3;
            lm lmVar2 = qr2Var.f;
            if (lmVar2 != null) {
                lmVar2.e(true, 0.0f);
            }
        }
        qr2Var.invalidateSelf();
        String str = (String) x24Var.S1.getTag();
        if (num.intValue() == -1 && num2.intValue() == -1) {
            yv3.j.remove(str);
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(num.intValue() >= 0 ? (String) sr2.a.get(num.intValue()) : "");
            sb.append("\u200d");
            sb.append(num2.intValue() >= 0 ? (String) sr2.a.get(num2.intValue()) : "");
            yv3.j.put(str, sb.toString());
        }
        yv3.q();
    }

    private final void f(Object obj, Object obj2) {
        x14 x14Var = (x14) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = x14Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            q14 q14Var = (q14) obj3;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q14Var.b;
            if (tL_messages_stickerSet != null) {
                boolean z = tL_messages_stickerSet.set.id == x14Var.d;
                int i2 = z14.b;
                tac K = tac.K(z14.class);
                long j = tL_messages_stickerSet.set.id;
                K.d = (int) ((j >>> 32) ^ j);
                K.C = j;
                K.H = tL_messages_stickerSet;
                K.e = z;
                arrayList.add(K);
            } else {
                TLRPC.StickerSetCovered stickerSetCovered = q14Var.a;
                if (stickerSetCovered != null) {
                    arrayList.add(z14.i(stickerSetCovered, q14Var, stickerSetCovered.set.id == x14Var.d));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        s24 s24Var = (s24) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = s24Var.F;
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
                boolean z = tL_messages_stickerSet.set.id == s24Var.d;
                int i2 = z14.b;
                tac K = tac.K(z14.class);
                long j = tL_messages_stickerSet.set.id;
                K.d = (int) ((j >>> 32) ^ j);
                K.C = j;
                K.H = tL_messages_stickerSet;
                K.e = z;
                arrayList.add(K);
            }
        }
        ArrayList arrayList3 = s24Var.K;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            q14 q14Var = (q14) obj4;
            TLRPC.StickerSet stickerSet = q14Var.c;
            if (longSparseIntArray.indexOfKey(stickerSet.id) < 0) {
                longSparseIntArray.append(stickerSet.id, 1);
                arrayList.add(z14.i(q14Var.a, q14Var, stickerSet.id == s24Var.d));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        q34 q34Var = (q34) this.b;
        ArrayList arrayList = (ArrayList) obj;
        String M0 = sc6.M0(2131743636, null);
        tac tacVar = new tac(2);
        tacVar.m = M0;
        tacVar.k = R.raw.topics_top;
        arrayList.add(tacVar);
        tac i = tac.i(1, sc6.M0(2131743639, null));
        i.L(q34Var.c);
        arrayList.add(i);
        if (q34Var.c) {
            arrayList.add(tac.C(null));
            arrayList.add(tac.u(sc6.M0(2131743635, null)));
            ik3 ik3Var = new ik3(q34Var, (byte) 7);
            int i2 = o34.b;
            tac K = tac.K(o34.class);
            K.d = 2;
            K.H = ik3Var;
            K.A = q34Var.e ? 2 : q34Var.d ? 0 : 1;
            arrayList.add(K);
            arrayList.add(tac.C(sc6.M0(2131743634, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        ve5 ve5Var = (ve5) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(tac.k(ve5Var.T1));
        arrayList.add(s74.i(sc6.M0(2131750824, null), sc6.M0(2131750825, null), R.drawable.msg_gift_premium));
        arrayList.add(s74.i(sc6.M0(2131750822, null), gl.E2(gl.O2(sc6.M0(2131750823, null), -1, 0, new uw3((Object) ve5Var, (byte) 11), null), true), R.drawable.msg_bot));
        arrayList.add(s74.i(sc6.M0(2131750820, null), sc6.M0(2131750821, null), R.drawable.menu_unlock));
        arrayList.add(s74.i(sc6.M0(2131750818, null), sc6.M0(2131750819, null), R.drawable.menu_feature_paid));
        arrayList.add(tac.D(gl.M(68.0f)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zec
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
                z82 z82Var = (z82) this.b;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = z82Var.G;
                lnb lnbVar = z82Var.e;
                if (lnbVar != null && z82Var.f != null) {
                    arrayList.add(tac.j(1, lnbVar));
                    arrayList.add(tac.l(2, z82Var.f));
                    int i4 = z82Var.Z;
                    if (i4 == 1 || i4 == 0 || z82Var.a) {
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            View view = (View) arrayList2.get(i5);
                            arrayList.add(((Boolean) z82Var.H.get(i5)).booleanValue() ? tac.l(i5 + 100, view) : tac.j(i5 + 100, view));
                        }
                        break;
                    }
                }
                break;
            case 1:
                m92 m92Var = (m92) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    e31.b0(m92Var).g0(tL_error, false);
                }
                gl.C2(m92Var.k0);
                gl.C2(m92Var.h0);
                gl.C2(m92Var.j0);
                break;
            case 2:
                jf2 jf2Var = (jf2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    jf2Var.getMessagesController().Y3(updates, false);
                    break;
                }
                break;
            case 3:
                gl.e3(new lf2((kg2) this.b, (byte) 1), 1000L);
                break;
            case 4:
                mg2 mg2Var = (mg2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                ccc cccVar = (ccc) obj2;
                cccVar.G = true;
                arrayList3.add(tac.l(-5, mg2Var.V1));
                TL_account.TL_connectedBot tL_connectedBot = mg2Var.S1;
                if (tL_connectedBot != null) {
                    if (TLObject.hasFlag(tL_connectedBot.flags, 1) || TLObject.hasFlag(tL_connectedBot.flags, 2) || TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                        dp1.o(2131745279, null, arrayList3);
                        if (TLObject.hasFlag(tL_connectedBot.flags, 1)) {
                            arrayList3.add(tac.f(sc6.M0(2131745276, null), tL_connectedBot.device, 1));
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                            i = 2;
                            arrayList3.add(tac.f(sc6.M0(2131745275, null), tL_connectedBot.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, i)) {
                            arrayList3.add(tac.f(sc6.M0(2131745277, null), sc6.x(tL_connectedBot.date, false), 3));
                        }
                        arrayList3.add(tac.C(null));
                    }
                    cccVar.V();
                    arrayList3.add(tac.u(sc6.M0(2131752792, null)));
                    tac x = tac.x(-1, sc6.M0(2131752754, null));
                    x.L(mg2Var.a2);
                    arrayList3.add(x);
                    int i6 = mg2.f2;
                    tac x2 = tac.x(-2, sc6.M0(2131752749, null));
                    x2.L(!mg2Var.a2);
                    arrayList3.add(x2);
                    cccVar.U();
                    arrayList3.add(tac.C(null));
                    v41 v41Var = mg2Var.U1;
                    if (v41Var != null) {
                        v41Var.a(arrayList3, cccVar, true);
                    }
                    arrayList3.add(tac.C(sc6.M0(2131752791, null)));
                    break;
                }
                break;
            case 5:
                final vg2 vg2Var = (vg2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                ccc cccVar2 = (ccc) obj2;
                LongSparseArray longSparseArray = vg2Var.O;
                String M0 = sc6.M0(2131752756, null);
                String M02 = sc6.M0(2131752755, null);
                tac tacVar = new tac(2);
                tacVar.m = M0;
                tacVar.p = M02;
                tacVar.n = "tg_superplaceholders_android_2";
                tacVar.o = "🤖🏝️";
                tacVar.A = ep7.E1;
                arrayList4.add(tacVar);
                if (vg2Var.N != null) {
                    cccVar2.V();
                    long j = vg2Var.N.id;
                    tac tacVar2 = new tac(13);
                    tacVar2.y = j;
                    tacVar2.L(true);
                    tacVar2.E = new View.OnClickListener() { // from class: qg2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b6 = b5;
                            vg2 vg2Var2 = vg2Var;
                            switch (b6) {
                                case 0:
                                    vg2Var2.N = null;
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights = vg2Var2.K;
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
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights2 = vg2Var2.K;
                                    if (!tL_businessBotRights2.edit_name || !tL_businessBotRights2.edit_bio || !tL_businessBotRights2.edit_profile_photo || !tL_businessBotRights2.edit_username) {
                                        vg2Var2.X(-14, true, new og2(vg2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights2.edit_username = false;
                                        tL_businessBotRights2.edit_profile_photo = false;
                                        tL_businessBotRights2.edit_bio = false;
                                        tL_businessBotRights2.edit_name = false;
                                        vg2Var2.c.g3.O(true);
                                        vg2Var2.Y(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = vg2Var2.K;
                                    if (!tL_businessBotRights3.view_gifts || !tL_businessBotRights3.sell_gifts || !tL_businessBotRights3.change_gift_settings || !tL_businessBotRights3.transfer_and_upgrade_gifts || !tL_businessBotRights3.transfer_stars) {
                                        vg2Var2.X(-17, true, new og2(vg2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights3.transfer_stars = false;
                                        tL_businessBotRights3.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights3.change_gift_settings = false;
                                        tL_businessBotRights3.sell_gifts = false;
                                        tL_businessBotRights3.view_gifts = false;
                                        vg2Var2.c.g3.O(true);
                                        vg2Var2.Y(true);
                                        break;
                                    }
                                default:
                                    vg2Var2.K.manage_stories = !r4.manage_stories;
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(tacVar2);
                    cccVar2.U();
                    b = 1;
                } else {
                    cccVar2.V();
                    arrayList4.add(tac.k(vg2Var.e));
                    longSparseArray.clear();
                    int i7 = 0;
                    byte b6 = 0;
                    while (i7 < vg2Var.d.d.size()) {
                        TLObject tLObject = (TLObject) vg2Var.d.d.get(i7);
                        if (tLObject instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) tLObject;
                            if (user.bot) {
                                byte b7 = b4;
                                long j2 = user.id;
                                b3 = b7;
                                String str = vg2Var.E;
                                tac tacVar3 = new tac(13);
                                tacVar3.y = j2;
                                tacVar3.o = str;
                                arrayList4.add(tacVar3);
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
                    for (int i8 = 0; i8 < vg2Var.d.e.size(); i8++) {
                        TLObject tLObject2 = (TLObject) vg2Var.d.e.get(i8);
                        if (tLObject2 instanceof TLRPC.User) {
                            TLRPC.User user2 = (TLRPC.User) tLObject2;
                            if (user2.bot) {
                                long j3 = user2.id;
                                String str2 = vg2Var.E;
                                tac tacVar4 = new tac(13);
                                tacVar4.y = j3;
                                tacVar4.o = str2;
                                arrayList4.add(tacVar4);
                                longSparseArray.put(user2.id, user2);
                                b6 = b;
                            }
                        }
                    }
                    if (longSparseArray.size() > 0 || !(!TextUtils.isEmpty(vg2Var.f.getText().toString()) || vg2Var.d.e() || vg2Var.y)) {
                        b2 = b6;
                    } else {
                        arrayList4.add(tac.k(vg2Var.n));
                        b2 = b;
                    }
                    vg2Var.h.setVisibility(b2 != 0 ? 0 : 8);
                    cccVar2.U();
                }
                arrayList4.add(tac.C(sc6.M0(2131752788, null)));
                cccVar2.V();
                tac u = tac.u(sc6.M0(2131752792, null));
                u.g = vg2Var.N != null ? b : 0;
                arrayList4.add(u);
                tac x3 = tac.x(-1, sc6.M0(2131752754, null));
                x3.L(vg2Var.J);
                x3.g = vg2Var.N != null ? b : 0;
                arrayList4.add(x3);
                tac x4 = tac.x(-2, sc6.M0(2131752749, null));
                x4.L(!vg2Var.J);
                x4.g = vg2Var.N != null ? b : 0;
                arrayList4.add(x4);
                cccVar2.U();
                arrayList4.add(tac.C(null));
                vg2Var.w.a(arrayList4, cccVar2, vg2Var.N != null ? b : 0);
                arrayList4.add(tac.C(sc6.M0(2131752791, null)));
                if (vg2Var.N != null) {
                    cccVar2.V();
                    arrayList4.add(tac.u(sc6.M0(2131752781, null)));
                    String M03 = sc6.M0(2131752768, null);
                    StringBuilder sb = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights = vg2Var.K;
                    sb.append((tL_businessBotRights.reply ? 1 : 0) + 1 + (tL_businessBotRights.read_messages ? 1 : 0) + (tL_businessBotRights.delete_sent_messages ? 1 : 0) + (tL_businessBotRights.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    tac o = tac.o(-4, M03, sb.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights2 = vg2Var.K;
                    o.L((tL_businessBotRights2.reply && tL_businessBotRights2.read_messages && tL_businessBotRights2.delete_received_messages && tL_businessBotRights2.delete_sent_messages) ? b : 0);
                    o.f = !vg2Var.Q;
                    boolean z2 = b;
                    final byte b8 = z2 ? (byte) 1 : (byte) 0;
                    o.E = new View.OnClickListener() { // from class: qg2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b8;
                            vg2 vg2Var2 = vg2Var;
                            switch (b62) {
                                case 0:
                                    vg2Var2.N = null;
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = vg2Var2.K;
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
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = vg2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        vg2Var2.X(-14, true, new og2(vg2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        vg2Var2.c.g3.O(true);
                                        vg2Var2.Y(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = vg2Var2.K;
                                    if (!tL_businessBotRights32.view_gifts || !tL_businessBotRights32.sell_gifts || !tL_businessBotRights32.change_gift_settings || !tL_businessBotRights32.transfer_and_upgrade_gifts || !tL_businessBotRights32.transfer_stars) {
                                        vg2Var2.X(-17, true, new og2(vg2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights32.transfer_stars = false;
                                        tL_businessBotRights32.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights32.change_gift_settings = false;
                                        tL_businessBotRights32.sell_gifts = false;
                                        tL_businessBotRights32.view_gifts = false;
                                        vg2Var2.c.g3.O(true);
                                        vg2Var2.Y(true);
                                        break;
                                    }
                                default:
                                    vg2Var2.K.manage_stories = !r4.manage_stories;
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o);
                    if (vg2Var.Q) {
                        tac z3 = tac.z(-5, sc6.M0(2131752770, null));
                        z3.L(z2);
                        z3.g = false;
                        z3.i = z2 ? 1 : 0;
                        arrayList4.add(z3);
                        tac z4 = tac.z(-6, sc6.M0(2131752769, null));
                        z4.L(vg2Var.K.reply);
                        z4.i = z2 ? 1 : 0;
                        arrayList4.add(z4);
                        tac z5 = tac.z(-7, sc6.M0(2131752771, null));
                        z5.L(vg2Var.K.read_messages);
                        z5.i = z2 ? 1 : 0;
                        arrayList4.add(z5);
                        tac z6 = tac.z(-8, sc6.M0(2131752772, null));
                        z6.L(vg2Var.K.delete_sent_messages);
                        z6.i = z2 ? 1 : 0;
                        arrayList4.add(z6);
                        tac z7 = tac.z(-9, sc6.M0(2131752773, null));
                        z7.L(vg2Var.K.delete_received_messages);
                        z7.i = z2 ? 1 : 0;
                        arrayList4.add(z7);
                    }
                    String M04 = sc6.M0(2131752764, null);
                    StringBuilder sb2 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights3 = vg2Var.K;
                    sb2.append((tL_businessBotRights3.edit_name ? 1 : 0) + (tL_businessBotRights3.edit_bio ? 1 : 0) + (tL_businessBotRights3.edit_profile_photo ? 1 : 0) + (tL_businessBotRights3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    tac o2 = tac.o(-10, M04, sb2.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights4 = vg2Var.K;
                    o2.L(tL_businessBotRights4.edit_name && tL_businessBotRights4.edit_bio && tL_businessBotRights4.edit_profile_photo && tL_businessBotRights4.edit_username);
                    o2.f = !vg2Var.R;
                    final byte b9 = 2;
                    o2.E = new View.OnClickListener() { // from class: qg2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b9;
                            vg2 vg2Var2 = vg2Var;
                            switch (b62) {
                                case 0:
                                    vg2Var2.N = null;
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = vg2Var2.K;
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
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = vg2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        vg2Var2.X(-14, true, new og2(vg2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        vg2Var2.c.g3.O(true);
                                        vg2Var2.Y(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = vg2Var2.K;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        vg2Var2.X(-17, true, new og2(vg2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        vg2Var2.c.g3.O(true);
                                        vg2Var2.Y(true);
                                        break;
                                    }
                                default:
                                    vg2Var2.K.manage_stories = !r4.manage_stories;
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o2);
                    if (vg2Var.R) {
                        tac z8 = tac.z(-11, sc6.M0(2131752766, null));
                        z8.L(vg2Var.K.edit_name);
                        z8.i = 1;
                        arrayList4.add(z8);
                        tac z9 = tac.z(-12, sc6.M0(2131752767, null));
                        z9.L(vg2Var.K.edit_bio);
                        z9.i = 1;
                        arrayList4.add(z9);
                        tac z10 = tac.z(-13, sc6.M0(2131752765, null));
                        z10.L(vg2Var.K.edit_profile_photo);
                        z10.i = 1;
                        arrayList4.add(z10);
                        tac z11 = tac.z(-14, sc6.M0(2131752763, null));
                        z11.L(vg2Var.K.edit_username);
                        z11.i = 1;
                        arrayList4.add(z11);
                    }
                    String M05 = sc6.M0(2131752780, null);
                    StringBuilder sb3 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights5 = vg2Var.K;
                    sb3.append((tL_businessBotRights5.view_gifts ? 1 : 0) + (tL_businessBotRights5.sell_gifts ? 1 : 0) + (tL_businessBotRights5.change_gift_settings ? 1 : 0) + (tL_businessBotRights5.transfer_and_upgrade_gifts ? 1 : 0) + (tL_businessBotRights5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    tac o3 = tac.o(-15, M05, sb3.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights6 = vg2Var.K;
                    o3.L(tL_businessBotRights6.view_gifts && tL_businessBotRights6.sell_gifts && tL_businessBotRights6.change_gift_settings && tL_businessBotRights6.transfer_and_upgrade_gifts && tL_businessBotRights6.transfer_stars);
                    o3.f = !vg2Var.S;
                    final byte b10 = 3;
                    o3.E = new View.OnClickListener() { // from class: qg2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b10;
                            vg2 vg2Var2 = vg2Var;
                            switch (b62) {
                                case 0:
                                    vg2Var2.N = null;
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = vg2Var2.K;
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
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = vg2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        vg2Var2.X(-14, true, new og2(vg2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        vg2Var2.c.g3.O(true);
                                        vg2Var2.Y(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = vg2Var2.K;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        vg2Var2.X(-17, true, new og2(vg2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        vg2Var2.c.g3.O(true);
                                        vg2Var2.Y(true);
                                        break;
                                    }
                                default:
                                    vg2Var2.K.manage_stories = !r4.manage_stories;
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o3);
                    if (vg2Var.S) {
                        tac z12 = tac.z(-16, sc6.M0(2131752775, null));
                        z12.L(vg2Var.K.view_gifts);
                        z12.i = 1;
                        arrayList4.add(z12);
                        tac z13 = tac.z(-17, sc6.M0(2131752779, null));
                        z13.L(vg2Var.K.sell_gifts);
                        z13.i = 1;
                        arrayList4.add(z13);
                        tac z14 = tac.z(-18, sc6.M0(2131752778, null));
                        z14.L(vg2Var.K.change_gift_settings);
                        z14.i = 1;
                        arrayList4.add(z14);
                        tac z15 = tac.z(-19, sc6.M0(2131752777, null));
                        z15.L(vg2Var.K.transfer_and_upgrade_gifts);
                        z15.i = 1;
                        arrayList4.add(z15);
                        tac z16 = tac.z(-20, sc6.M0(2131752776, null));
                        z16.L(vg2Var.K.transfer_stars);
                        z16.i = 1;
                        arrayList4.add(z16);
                    }
                    tac o4 = tac.o(-21, sc6.M0(2131752762, null), "");
                    o4.L(vg2Var.K.manage_stories);
                    final byte b11 = 4;
                    o4.E = new View.OnClickListener() { // from class: qg2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b11;
                            vg2 vg2Var2 = vg2Var;
                            switch (b62) {
                                case 0:
                                    vg2Var2.N = null;
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = vg2Var2.K;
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
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = vg2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        vg2Var2.X(-14, true, new og2(vg2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        vg2Var2.c.g3.O(true);
                                        vg2Var2.Y(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = vg2Var2.K;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        vg2Var2.X(-17, true, new og2(vg2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        vg2Var2.c.g3.O(true);
                                        vg2Var2.Y(true);
                                        break;
                                    }
                                default:
                                    vg2Var2.K.manage_stories = !r4.manage_stories;
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o4);
                    cccVar2.U();
                    arrayList4.add(tac.B(-4, null));
                    arrayList4.add(tac.B(-5, null));
                    arrayList4.add(tac.B(-6, null));
                    arrayList4.add(tac.B(-7, null));
                    break;
                }
                break;
            case 6:
                ((rn4) this.b).a0(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                break;
            case 7:
                tn2 tn2Var = (tn2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                arrayList5.add(tac.E(0, gl.M(12.0f)));
                arrayList5.add(tac.j(1, tn2Var.U1));
                arrayList5.add(tac.E(2, gl.M(12.0f)));
                arrayList5.add(tac.t(3, sc6.M0(2131751904, null)));
                tn2Var.X1 = arrayList5.size();
                String M06 = sc6.M0(2131751903, null);
                boolean z17 = tn2Var.W1;
                tac y = tac.y(ep7.g2, M06, sc6.M0(z17 ? 2131751902 : 2131751901, null));
                y.L(!tn2Var.T1);
                arrayList5.add(y);
                tac y2 = tac.y(ep7.f2, sc6.M0(2131751907, null), sc6.M0(z17 ? 2131751906 : 2131751905, null));
                y2.L(tn2Var.T1);
                arrayList5.add(y2);
                arrayList5.add(tac.B(6, sc6.M0(2131751908, null)));
                break;
            case 8:
                ((ArrayList) obj).add(tac.j(0, ((ho2) this.b).S1));
                break;
            case 9:
                ((ro2) this.b).w.c((ArrayList) obj);
                break;
            case 10:
                lu2 lu2Var = (lu2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                TLRPC.User X1 = lu2Var.getMessagesController().X1(Long.valueOf(lu2Var.I));
                arrayList6.add(tac.k(lu2Var.W));
                arrayList6.add(tac.k(lu2Var.b));
                arrayList6.add(tac.k(lu2Var.c));
                if (TextUtils.isEmpty(lu2Var.Z())) {
                    arrayList6.add(tac.C(gl.H2(gl.T2(sc6.M0(2131748155, null)), cec.k(X1, true), "%1$s")));
                } else if (lu2Var.L) {
                    arrayList6.add(tac.C(gl.T2(sc6.a0("MobileVisibleInfo", null, 2131748154, cec.k(X1, true)))));
                } else {
                    arrayList6.add(tac.C(null));
                }
                if (lu2Var.J && lu2Var.L) {
                    tac i9 = tac.i(2, sc6.M0(2131754440, null));
                    i9.L(lu2Var.Y);
                    arrayList6.add(i9);
                    arrayList6.add(tac.C(sc6.a0(null, null, 2131754439, cec.k(X1, true))));
                }
                arrayList6.add(tac.k(lu2Var.d));
                arrayList6.add(tac.C(sc6.M0(2131754387, null)));
                if (!lu2Var.J) {
                    TLRPC.UserFull Y1 = lu2Var.getMessagesController().Y1(lu2Var.I);
                    if (Y1 != null && Y1.birthday == null) {
                        arrayList6.add(tac.k(lu2Var.G));
                    }
                    arrayList6.add(tac.k(lu2Var.y));
                    arrayList6.add(tac.k(lu2Var.E));
                    if (X1 != null && (userProfilePhoto = X1.photo) != null && userProfilePhoto.personal) {
                        arrayList6.add(tac.k(lu2Var.F));
                    }
                    arrayList6.add(tac.C(null));
                    tac e = tac.e(1, sc6.M0(2131751509, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(tac.C(null));
                if (lu2Var.Z) {
                    gl.d3(new bu2(lu2Var, X1, b5));
                    lu2Var.Z = false;
                    gl.e3(new zt2(lu2Var, b4), 200L);
                    break;
                }
                break;
            case 11:
                ((ax2) this.b).f((Bitmap) obj, (Bitmap) obj2);
                break;
            case 12:
                ww2 ww2Var = (ww2) this.b;
                CharSequence charSequence = (CharSequence) obj;
                gfc gfcVar = (gfc) obj2;
                ax2 ax2Var = ww2Var.a;
                yw2 yw2Var = ax2Var.l;
                if (yw2Var != null) {
                    yw2Var.F(charSequence, TextUtils.join("", ax2Var.o), gfcVar != null ? new ux1((Object) ww2Var, (Object) gfcVar, (byte) 12) : null);
                    if (gfcVar == null) {
                        ax2Var.d();
                        break;
                    }
                }
                break;
            case 13:
                az2 az2Var = (az2) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                ArrayList arrayList8 = az2Var.V1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int M = gl.M(13.0f) + ((gl.q.y - a.getCurrentActionBarHeight()) - gl.M(68.0f));
                    int M2 = gl.M(88.0f) + az2Var.g2;
                    arrayList7.add(tac.E(0, M2));
                    int i10 = M - M2;
                    int size = arrayList8.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj3 = arrayList8.get(i11);
                        i11++;
                        for (TLRPC.TL_help_country tL_help_country : (List) az2Var.U1.get((String) obj3)) {
                            if (TextUtils.isEmpty(az2Var.X1) || e5a.c1(tL_help_country, gl.J3(az2Var.X1).toLowerCase())) {
                                i10 -= gl.M(44.0f);
                                boolean containsKey = az2Var.e2.containsKey(tL_help_country.iso2);
                                int i12 = zy2.b;
                                tac K = tac.K(zy2.class);
                                K.m = tL_help_country.iso2;
                                K.H = tL_help_country;
                                K.e = containsKey;
                                arrayList7.add(K);
                            }
                        }
                    }
                    arrayList7.add(tac.E(1, Math.max(0, i10)));
                    break;
                }
                break;
            case 14:
                s13 s13Var = (s13) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                arrayList9.add(tac.k(s13Var.S1));
                arrayList9.add(tac.C(null));
                ArrayList arrayList10 = s13Var.V1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    dp1.o(2131749235, null, arrayList9);
                    while (b5 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(b5);
                        l.getClass();
                        TLRPC.User X12 = ce7.s1(s13Var.a).X1(l);
                        if (X12 == null) {
                            break;
                        } else {
                            int i13 = o5a.b;
                            tac K2 = tac.K(o5a.class);
                            K2.H = X12;
                            K2.L(s13Var.W1.contains(l));
                            arrayList9.add(K2);
                            b5++;
                        }
                    }
                    break;
                }
                break;
            case 15:
                h23 h23Var = (h23) this.b;
                ArrayList arrayList11 = (ArrayList) obj;
                u1 u1Var = h23Var.b2;
                u1 u1Var2 = u1Var;
                if (u1Var == null) {
                    Context context = h23Var.getContext();
                    kqb kqbVar = h23Var.J0;
                    u1 u1Var3 = new u1((byte) 6, context, false);
                    u1Var3.setOrientation(1);
                    m49 m49Var = new m49(context);
                    m49Var.setAutoRepeat(true);
                    m49Var.f(R.raw.utyan_streaming, ep7.w1, ep7.w1, null);
                    m49Var.d();
                    u1Var3.addView(m49Var, que.t(ep7.w1, ep7.w1, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(gl.o());
                    textView.setText(sc6.a0(null, null, 2131744083, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    nrb.X(textView, pqb.G6, kqbVar);
                    u1Var3.addView(textView, que.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    nrb.X(textView2, pqb.j5, kqbVar);
                    textView2.setText(sc6.a0(null, null, 2131742880, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var3.addView(textView2, que.t(-2, -2, 1, 28, 0, 28, 17));
                    h23Var.b2 = u1Var3;
                    u1Var2 = u1Var3;
                }
                arrayList11.add(tac.k(u1Var2));
                arrayList11.add(tac.C(null));
                arrayList11.add(tac.u(sc6.M0(2131743075, null)));
                String str3 = h23Var.W1;
                String M07 = sc6.M0(2131743076, null);
                int i14 = g23.b;
                tac K3 = tac.K(g23.class);
                K3.m = str3;
                K3.o = M07;
                K3.j = false;
                K3.g = false;
                arrayList11.add(K3);
                SpannableStringBuilder spannableStringBuilder = h23Var.Y1;
                String M08 = sc6.M0(2131743077, null);
                tac K4 = tac.K(g23.class);
                K4.m = spannableStringBuilder;
                K4.o = M08;
                K4.j = true;
                K4.g = false;
                arrayList11.add(K4);
                arrayList11.add(tac.C(h23Var.a2 ? sc6.M0(h23Var.S1 ? 2131743072 : 2131743073, null) : null));
                break;
            case 16:
                b53 b53Var = (b53) this.b;
                TL_wallet.currencyRates currencyrates = (TL_wallet.currencyRates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    ck9.s(tL_error2.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    break;
                } else {
                    Utilities.d.c(new a53(b53Var, currencyrates, b5));
                    break;
                }
            case 17:
                dk3 dk3Var = (dk3) this.b;
                dk3Var.R1 = (Long) obj;
                dk3Var.p5();
                break;
            case 18:
                ((Runnable) this.b).run();
                break;
            case 19:
                final wk3 wk3Var = (wk3) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                int i15 = wk3Var.Q;
                ik3 ik3Var = wk3Var.k0;
                vk3 vk3Var = wk3Var.T;
                ArrayList arrayList13 = wk3Var.W;
                boolean z18 = wk3Var.S;
                HashSet hashSet = new HashSet();
                if (TextUtils.isEmpty(wk3Var.h0)) {
                    ArrayList arrayList14 = ot6.d0(i15).m1;
                    ArrayList arrayList15 = new ArrayList();
                    if (arrayList14 != null) {
                        for (int i16 = 0; i16 < arrayList14.size(); i16++) {
                            TLRPC.User X13 = ce7.s1(i15).X1(Long.valueOf(fg3.n(((TLRPC.TL_topPeer) arrayList14.get(i16)).peer)));
                            if (X13 != null && X13.bot) {
                                arrayList15.add(X13);
                            }
                        }
                    }
                    wk3Var.a0 = arrayList12.size();
                    if (!arrayList15.isEmpty() && !z18) {
                        if (arrayList15.size() > 5) {
                            arrayList12.add(tac.s(sc6.M0(2131745540, null), sc6.M0(wk3Var.X ? 2131745060 : 2131745059, null), new View.OnClickListener() { // from class: tk3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b12 = b4;
                                    wk3 wk3Var2 = wk3Var;
                                    switch (b12) {
                                        case 0:
                                            wk3Var2.Y = !wk3Var2.Y;
                                            wk3Var2.O(true);
                                            break;
                                        default:
                                            wk3Var2.X = !wk3Var2.X;
                                            wk3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        } else {
                            arrayList12.add(tac.r(sc6.M0(2131745540, null)));
                        }
                        int i17 = 0;
                        for (int i18 = 5; i17 < arrayList15.size() && (i17 < i18 || wk3Var.X); i18 = 5) {
                            TLRPC.User user3 = (TLRPC.User) arrayList15.get(i17);
                            if (!hashSet.contains(Long.valueOf(user3.id))) {
                                hashSet.add(Long.valueOf(user3.id));
                                tac w = tac.w(user3);
                                w.r = true;
                                w.u = true;
                                w.I = ik3Var;
                                arrayList12.add(w);
                            }
                            i17++;
                        }
                    }
                    hashSet.clear();
                    wk3Var.b0 = arrayList12.size();
                    ArrayList arrayList16 = vk3Var.h;
                    if (!arrayList16.isEmpty()) {
                        if (!z18) {
                            arrayList12.add(tac.r(sc6.M0(2131745539, null)));
                        }
                        boolean z19 = false;
                        while (i3 < arrayList16.size()) {
                            TLRPC.User user4 = (TLRPC.User) arrayList16.get(i3);
                            if (!hashSet.contains(Long.valueOf(user4.id))) {
                                hashSet.add(Long.valueOf(user4.id));
                                tac w2 = tac.w(user4);
                                w2.r = true;
                                w2.s = true;
                                w2.u = true;
                                w2.I = ik3Var;
                                arrayList12.add(w2);
                                z19 = true;
                            }
                            i3++;
                            z19 = z19;
                        }
                        if (vk3Var.c || !vk3Var.e) {
                            arrayList12.add(tac.p(29));
                            arrayList12.add(tac.p(29));
                            arrayList12.add(tac.p(29));
                        }
                        z = z19 ? 1 : 0;
                    } else if (vk3Var.c || !vk3Var.e) {
                        if (!z18) {
                            arrayList12.add(tac.p(30));
                        }
                        arrayList12.add(tac.p(29));
                        arrayList12.add(tac.p(29));
                        arrayList12.add(tac.p(29));
                        arrayList12.add(tac.p(29));
                    }
                    if (z) {
                        arrayList12.add(tac.C(wk3Var.Z));
                        break;
                    }
                } else {
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.addAll(wk3Var.U);
                    arrayList17.addAll(wk3Var.V);
                    if (!arrayList17.isEmpty()) {
                        if (arrayList17.size() <= 5 || arrayList13.isEmpty() || z18) {
                            arrayList12.add(tac.r(sc6.M0(2131745542, null)));
                        } else {
                            arrayList12.add(tac.s(sc6.M0(2131745542, null), sc6.M0(wk3Var.Y ? 2131745060 : 2131745059, null), new View.OnClickListener() { // from class: tk3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b12 = b5;
                                    wk3 wk3Var2 = wk3Var;
                                    switch (b12) {
                                        case 0:
                                            wk3Var2.Y = !wk3Var2.Y;
                                            wk3Var2.O(true);
                                            break;
                                        default:
                                            wk3Var2.X = !wk3Var2.X;
                                            wk3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        }
                        int size2 = arrayList17.size();
                        if (!wk3Var.Y && !arrayList13.isEmpty() && !z18) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i19 = 0; i19 < size2; i19++) {
                            tac w3 = tac.w((TLObject) arrayList17.get(i19));
                            w3.u = true;
                            w3.I = ik3Var;
                            arrayList12.add(w3);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z18) {
                        arrayList12.add(tac.r(sc6.M0(2131745476, null)));
                        int size3 = arrayList13.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList13.get(i2);
                            i2++;
                            tac tacVar5 = new tac(33);
                            tacVar5.H = (y57) obj4;
                            arrayList12.add(tacVar5);
                        }
                        if (wk3Var.e0) {
                            arrayList12.add(tac.p(1));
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
                qw3 qw3Var = (qw3) this.b;
                String str4 = (String) obj;
                ix3 ix3Var = qw3Var.r;
                ix3Var.l1 = str4;
                ix3Var.m1 = ((Integer) obj2).intValue();
                qw3Var.c.G(str4);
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
                MediaController z20 = MediaController.z();
                boolean z21 = fragmentContextView.W;
                v7 v7Var = fragmentContextView.I;
                float floatValue = ((Float) obj).floatValue();
                v7Var.getClass();
                z20.p0(z21, (floatValue * 2.8f) + 0.2f);
                break;
        }
    }
}
