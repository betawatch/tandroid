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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ca2 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ca2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void b(Object obj, Object obj2) {
        final u2a u2aVar = (u2a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = u2aVar.S;
        ArrayList arrayList3 = u2aVar.Y;
        int i = u2aVar.Q;
        final byte b = 0;
        int i2 = 0;
        final byte b2 = 1;
        if (TextUtils.isEmpty(u2aVar.e0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    arrayList.add(cec.t(qf6.M0(2131745451, null), qf6.M0(u2aVar.X ? 2131745052 : 2131745051, null), new View.OnClickListener() { // from class: lm3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b;
                            u2a u2aVar2 = u2aVar;
                            switch (b3) {
                                case 0:
                                    u2aVar2.X = !u2aVar2.X;
                                    u2aVar2.O(true);
                                    if (u2aVar2.X) {
                                        pl.v1(u2aVar2.g0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                                default:
                                    u2aVar2.W = !u2aVar2.W;
                                    u2aVar2.O(true);
                                    if (u2aVar2.W) {
                                        pl.v1(u2aVar2.g0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                            }
                        }
                    }));
                } else {
                    arrayList.add(cec.s(qf6.M0(2131745451, null)));
                }
                int size = arrayList3.size();
                if (!u2aVar.X) {
                    size = Math.min(5, size);
                }
                for (int i3 = 0; i3 < size; i3++) {
                    cec x = cec.x((TLObject) arrayList3.get(i3));
                    x.J = true;
                    arrayList.add(x);
                }
            }
            HashMap hashMap = ah7.s1(i).Q4;
            cg7 cg7Var = hashMap == null ? null : (cg7) hashMap.get(0L);
            if (cg7Var == null) {
                arrayList.add(cec.p(30));
                arrayList.add(cec.p(29));
                arrayList.add(cec.p(29));
                arrayList.add(cec.p(29));
                arrayList.add(cec.p(29));
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = cg7Var.b;
            int size2 = arrayList5.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj3 = arrayList5.get(i4);
                i4++;
                TLObject tLObject = (TLObject) obj3;
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(chat.id));
                    if (oe2.r0(chat) && (M0 == null || oe2.r0(M0))) {
                        arrayList4.add(chat);
                    }
                }
            }
            if (!arrayList4.isEmpty()) {
                arrayList.add(cec.s(qf6.M0(2131745423, null)));
            }
            int size3 = arrayList4.size();
            while (i2 < size3) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                arrayList.add(cec.x((TLRPC.Chat) obj4));
            }
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = u2aVar.T;
        int size4 = arrayList7.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj5 = arrayList7.get(i5);
            i5++;
            TLRPC.Chat chat2 = (TLRPC.Chat) obj5;
            TLRPC.Chat M02 = ah7.s1(i).M0(Long.valueOf(chat2.id));
            if (oe2.r0(chat2) && (M02 == null || oe2.r0(M02))) {
                arrayList6.add(chat2);
            }
        }
        ArrayList arrayList8 = u2aVar.U;
        int size5 = arrayList8.size();
        int i6 = 0;
        while (i6 < size5) {
            Object obj6 = arrayList8.get(i6);
            i6++;
            TLRPC.Chat chat3 = (TLRPC.Chat) obj6;
            TLRPC.Chat M03 = ah7.s1(i).M0(Long.valueOf(chat3.id));
            if (oe2.r0(chat3) && (M03 == null || oe2.r0(M03))) {
                arrayList6.add(chat3);
            }
        }
        ArrayList arrayList9 = u2aVar.V;
        int size6 = arrayList9.size();
        int i7 = 0;
        while (i7 < size6) {
            Object obj7 = arrayList9.get(i7);
            i7++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj7;
            TLRPC.Chat M04 = ah7.s1(i).M0(Long.valueOf(chat4.id));
            if (oe2.r0(chat4) && (M04 == null || oe2.r0(M04))) {
                arrayList6.add(chat4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() <= 5 || arrayList2.isEmpty()) {
                arrayList.add(cec.s(qf6.M0(2131745526, null)));
            } else {
                arrayList.add(cec.t(qf6.M0(2131745526, null), qf6.M0(u2aVar.W ? 2131745052 : 2131745051, null), new View.OnClickListener() { // from class: lm3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        u2a u2aVar2 = u2aVar;
                        switch (b3) {
                            case 0:
                                u2aVar2.X = !u2aVar2.X;
                                u2aVar2.O(true);
                                if (u2aVar2.X) {
                                    pl.v1(u2aVar2.g0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                            default:
                                u2aVar2.W = !u2aVar2.W;
                                u2aVar2.O(true);
                                if (u2aVar2.W) {
                                    pl.v1(u2aVar2.g0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                        }
                    }
                }));
            }
            int size7 = arrayList6.size();
            if (!u2aVar.W && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i8 = 0; i8 < size7; i8++) {
                arrayList.add(cec.x((TLObject) arrayList6.get(i8)));
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.add(cec.s(qf6.M0(2131745468, null)));
        int size8 = arrayList2.size();
        while (b < size8) {
            Object obj8 = arrayList2.get(b);
            cec cecVar = new cec(33);
            cecVar.H = (u87) obj8;
            arrayList.add(cecVar);
            b++;
        }
        if (u2aVar.b0) {
            arrayList.add(cec.p(1));
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) obj2;
        s2a s2aVar = (s2a) ((rn3) this.b);
        sl3 sl3Var = s2aVar.J0;
        pl.v1(sl3Var.getParentActivity().getCurrentFocus());
        dy5 L = dy5.L(sl3Var, (m09) obj);
        if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info) || !TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
            dy5 M = L.M();
            byte b = 11;
            M.b(R.drawable.ic_ab_back, qf6.M0(2131753741, null), new jo1(L, b), false);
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
            L.b(R.drawable.msg_channel, qf6.M0(2131744888, null), new a20(L, M, b), false);
        }
        L.b(R.drawable.msg_info, qf6.M0(2131754939, null), new uu8((Object) s2aVar, (Object) sl3Var, (Object) s2aVar.K0, (Object) L, (byte) 14), false);
        L.b(R.drawable.msg_block2, qf6.M0(2131745946, null), new uu8((Object) s2aVar, (Object) sl3Var, (Object) tL_sponsoredPeer, (Object) L, (byte) 15), false);
        L.k();
        L.b(R.drawable.msg_cancel, qf6.M0(2131746034, null), new is9((Object) s2aVar, (Object) sl3Var, (Object) L, (byte) 10), false);
        L.Y(qf6.a0 ? 3 : 5);
        L.j0 = true;
        L.t = false;
        L.c0();
    }

    private final void d(Object obj, Object obj2) {
        sy3 sy3Var = (sy3) this.b;
        String str = (String) obj;
        dz3 dz3Var = sy3Var.s;
        dz3Var.h1 = str;
        dz3Var.i1 = ((Integer) obj2).intValue();
        sy3Var.c.D(str);
    }

    private final void e(Object obj, Object obj2) {
        s44 s44Var = (s44) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        b44 b44Var = s44Var.S1;
        if (b44Var == null || !(b44Var.getDrawable() instanceof dt2)) {
            return;
        }
        dt2 dt2Var = (dt2) s44Var.S1.getDrawable();
        int intValue = num.intValue();
        int intValue2 = num2.intValue();
        et2 et2Var = dt2Var.c;
        if (et2Var.a != intValue) {
            et2 et2Var2 = dt2Var.g;
            if (et2Var2 != null) {
                dt2Var.c = et2Var2;
                et2Var = et2Var2;
            }
            if (et2Var.a != intValue) {
                et2Var = new et2(intValue, et2Var.b ? 1 : 0);
            }
            dt2Var.g = et2Var;
            um umVar = dt2Var.e;
            if (umVar != null) {
                umVar.e(true, 0.0f);
            }
        }
        et2 et2Var3 = dt2Var.d;
        if (et2Var3.a != intValue2) {
            et2 et2Var4 = dt2Var.h;
            if (et2Var4 != null) {
                dt2Var.d = et2Var4;
                et2Var3 = et2Var4;
            }
            if (et2Var3.a != intValue2) {
                et2Var3 = new et2(intValue2, et2Var3.b ? 1 : 0);
            }
            dt2Var.h = et2Var3;
            um umVar2 = dt2Var.f;
            if (umVar2 != null) {
                umVar2.e(true, 0.0f);
            }
        }
        dt2Var.invalidateSelf();
        String str = (String) s44Var.S1.getTag();
        if (num.intValue() == -1 && num2.intValue() == -1) {
            tx3.j.remove(str);
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(num.intValue() >= 0 ? (String) ft2.a.get(num.intValue()) : "");
            sb.append("\u200d");
            sb.append(num2.intValue() >= 0 ? (String) ft2.a.get(num2.intValue()) : "");
            tx3.j.put(str, sb.toString());
        }
        tx3.q();
    }

    private final void f(Object obj, Object obj2) {
        s34 s34Var = (s34) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = s34Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            l34 l34Var = (l34) obj3;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = l34Var.b;
            if (tL_messages_stickerSet != null) {
                boolean z = tL_messages_stickerSet.set.id == s34Var.d;
                int i2 = u34.b;
                cec L = cec.L(u34.class);
                long j = tL_messages_stickerSet.set.id;
                L.d = (int) ((j >>> 32) ^ j);
                L.C = j;
                L.H = tL_messages_stickerSet;
                L.e = z;
                arrayList.add(L);
            } else {
                TLRPC.StickerSetCovered stickerSetCovered = l34Var.a;
                if (stickerSetCovered != null) {
                    arrayList.add(u34.i(stickerSetCovered, l34Var, stickerSetCovered.set.id == s34Var.d));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        n44 n44Var = (n44) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = n44Var.F;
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
                boolean z = tL_messages_stickerSet.set.id == n44Var.d;
                int i2 = u34.b;
                cec L = cec.L(u34.class);
                long j = tL_messages_stickerSet.set.id;
                L.d = (int) ((j >>> 32) ^ j);
                L.C = j;
                L.H = tL_messages_stickerSet;
                L.e = z;
                arrayList.add(L);
            }
        }
        ArrayList arrayList3 = n44Var.K;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            l34 l34Var = (l34) obj4;
            TLRPC.StickerSet stickerSet = l34Var.c;
            if (longSparseIntArray.indexOfKey(stickerSet.id) < 0) {
                longSparseIntArray.append(stickerSet.id, 1);
                arrayList.add(u34.i(l34Var.a, l34Var, stickerSet.id == n44Var.d));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        l54 l54Var = (l54) this.b;
        ArrayList arrayList = (ArrayList) obj;
        String M0 = qf6.M0(2131743627, null);
        cec cecVar = new cec(2);
        cecVar.m = M0;
        cecVar.k = R.raw.topics_top;
        arrayList.add(cecVar);
        cec i = cec.i(1, qf6.M0(2131743630, null));
        i.M(l54Var.c);
        arrayList.add(i);
        if (l54Var.c) {
            arrayList.add(cec.D(null));
            arrayList.add(cec.v(qf6.M0(2131743626, null)));
            xl3 xl3Var = new xl3(l54Var, (byte) 7);
            int i2 = j54.b;
            cec L = cec.L(j54.class);
            L.d = 2;
            L.H = xl3Var;
            L.A = l54Var.e ? 2 : l54Var.d ? 0 : 1;
            arrayList.add(L);
            arrayList.add(cec.D(qf6.M0(2131743625, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        sh5 sh5Var = (sh5) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(cec.k(sh5Var.P1));
        arrayList.add(l94.i(qf6.M0(2131750824, null), qf6.M0(2131750825, null), R.drawable.msg_gift_premium));
        arrayList.add(l94.i(qf6.M0(2131750822, null), pl.F2(pl.P2(qf6.M0(2131750823, null), -1, 0, new yx3((Object) sh5Var, (byte) 13), null), true), R.drawable.msg_bot));
        arrayList.add(l94.i(qf6.M0(2131750820, null), qf6.M0(2131750821, null), R.drawable.menu_unlock));
        arrayList.add(l94.i(qf6.M0(2131750818, null), qf6.M0(2131750819, null), R.drawable.menu_feature_paid));
        arrayList.add(cec.E(pl.M(68.0f)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jic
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
                ia2 ia2Var = (ia2) this.b;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = ia2Var.G;
                uqb uqbVar = ia2Var.e;
                if (uqbVar != null && ia2Var.f != null) {
                    arrayList.add(cec.j(1, uqbVar));
                    arrayList.add(cec.l(2, ia2Var.f));
                    int i4 = ia2Var.Z;
                    if (i4 == 1 || i4 == 0 || ia2Var.a) {
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            View view = (View) arrayList2.get(i5);
                            arrayList.add(((Boolean) ia2Var.H.get(i5)).booleanValue() ? cec.l(i5 + 100, view) : cec.j(i5 + 100, view));
                        }
                        break;
                    }
                }
                break;
            case 1:
                va2 va2Var = (va2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    c41.b0(va2Var).g0(tL_error, false);
                }
                pl.D2(va2Var.k0);
                pl.D2(va2Var.h0);
                pl.D2(va2Var.j0);
                break;
            case 2:
                rg2 rg2Var = (rg2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    rg2Var.getMessagesController().Z3(updates, false);
                    break;
                }
                break;
            case 3:
                pl.f3(new tg2((sh2) this.b, (byte) 1), 1000L);
                break;
            case 4:
                uh2 uh2Var = (uh2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                lfc lfcVar = (lfc) obj2;
                lfcVar.G = true;
                arrayList3.add(cec.l(-5, uh2Var.R1));
                TL_account.TL_connectedBot tL_connectedBot = uh2Var.O1;
                if (tL_connectedBot != null) {
                    if (TLObject.hasFlag(tL_connectedBot.flags, 1) || TLObject.hasFlag(tL_connectedBot.flags, 2) || TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                        arrayList3.add(cec.v(qf6.M0(2131745271, null)));
                        if (TLObject.hasFlag(tL_connectedBot.flags, 1)) {
                            arrayList3.add(cec.f(qf6.M0(2131745268, null), tL_connectedBot.device, 1));
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                            i = 2;
                            arrayList3.add(cec.f(qf6.M0(2131745267, null), tL_connectedBot.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, i)) {
                            arrayList3.add(cec.f(qf6.M0(2131745269, null), qf6.x(tL_connectedBot.date, false), 3));
                        }
                        arrayList3.add(cec.D(null));
                    }
                    lfcVar.V();
                    arrayList3.add(cec.v(qf6.M0(2131752792, null)));
                    cec y = cec.y(-1, qf6.M0(2131752754, null));
                    y.M(uh2Var.W1);
                    arrayList3.add(y);
                    int i6 = uh2.b2;
                    cec y2 = cec.y(-2, qf6.M0(2131752749, null));
                    y2.M(!uh2Var.W1);
                    arrayList3.add(y2);
                    lfcVar.U();
                    arrayList3.add(cec.D(null));
                    t51 t51Var = uh2Var.Q1;
                    if (t51Var != null) {
                        t51Var.a(arrayList3, lfcVar, true);
                    }
                    arrayList3.add(cec.D(qf6.M0(2131752791, null)));
                    break;
                }
                break;
            case 5:
                final ci2 ci2Var = (ci2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                lfc lfcVar2 = (lfc) obj2;
                LongSparseArray longSparseArray = ci2Var.O;
                String M0 = qf6.M0(2131752756, null);
                String M02 = qf6.M0(2131752755, null);
                cec cecVar = new cec(2);
                cecVar.m = M0;
                cecVar.p = M02;
                cecVar.n = "tg_superplaceholders_android_2";
                cecVar.o = "🤖🏝️";
                cecVar.A = es7.E1;
                arrayList4.add(cecVar);
                if (ci2Var.N != null) {
                    lfcVar2.V();
                    long j = ci2Var.N.id;
                    cec cecVar2 = new cec(13);
                    cecVar2.y = j;
                    cecVar2.M(true);
                    cecVar2.E = new View.OnClickListener() { // from class: yh2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b6 = b5;
                            ci2 ci2Var2 = ci2Var;
                            switch (b6) {
                                case 0:
                                    ci2Var2.N = null;
                                    ci2Var2.c.g3.O(true);
                                    ci2Var2.a0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights = ci2Var2.K;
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
                                    ci2Var2.c.g3.O(true);
                                    ci2Var2.a0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights2 = ci2Var2.K;
                                    if (!tL_businessBotRights2.edit_name || !tL_businessBotRights2.edit_bio || !tL_businessBotRights2.edit_profile_photo || !tL_businessBotRights2.edit_username) {
                                        ci2Var2.Z(-14, true, new wh2(ci2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights2.edit_username = false;
                                        tL_businessBotRights2.edit_profile_photo = false;
                                        tL_businessBotRights2.edit_bio = false;
                                        tL_businessBotRights2.edit_name = false;
                                        ci2Var2.c.g3.O(true);
                                        ci2Var2.a0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = ci2Var2.K;
                                    if (!tL_businessBotRights3.view_gifts || !tL_businessBotRights3.sell_gifts || !tL_businessBotRights3.change_gift_settings || !tL_businessBotRights3.transfer_and_upgrade_gifts || !tL_businessBotRights3.transfer_stars) {
                                        ci2Var2.Z(-17, true, new wh2(ci2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights3.transfer_stars = false;
                                        tL_businessBotRights3.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights3.change_gift_settings = false;
                                        tL_businessBotRights3.sell_gifts = false;
                                        tL_businessBotRights3.view_gifts = false;
                                        ci2Var2.c.g3.O(true);
                                        ci2Var2.a0(true);
                                        break;
                                    }
                                default:
                                    ci2Var2.K.manage_stories = !r4.manage_stories;
                                    ci2Var2.c.g3.O(true);
                                    ci2Var2.a0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(cecVar2);
                    lfcVar2.U();
                    b = 1;
                } else {
                    lfcVar2.V();
                    arrayList4.add(cec.k(ci2Var.e));
                    longSparseArray.clear();
                    int i7 = 0;
                    byte b6 = 0;
                    while (i7 < ci2Var.d.d.size()) {
                        TLObject tLObject = (TLObject) ci2Var.d.d.get(i7);
                        if (tLObject instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) tLObject;
                            if (user.bot) {
                                byte b7 = b4;
                                long j2 = user.id;
                                b3 = b7;
                                String str = ci2Var.E;
                                cec cecVar3 = new cec(13);
                                cecVar3.y = j2;
                                cecVar3.o = str;
                                arrayList4.add(cecVar3);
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
                    for (int i8 = 0; i8 < ci2Var.d.e.size(); i8++) {
                        TLObject tLObject2 = (TLObject) ci2Var.d.e.get(i8);
                        if (tLObject2 instanceof TLRPC.User) {
                            TLRPC.User user2 = (TLRPC.User) tLObject2;
                            if (user2.bot) {
                                long j3 = user2.id;
                                String str2 = ci2Var.E;
                                cec cecVar4 = new cec(13);
                                cecVar4.y = j3;
                                cecVar4.o = str2;
                                arrayList4.add(cecVar4);
                                longSparseArray.put(user2.id, user2);
                                b6 = b;
                            }
                        }
                    }
                    if (longSparseArray.size() > 0 || !(!TextUtils.isEmpty(ci2Var.f.getText().toString()) || ci2Var.d.e() || ci2Var.y)) {
                        b2 = b6;
                    } else {
                        arrayList4.add(cec.k(ci2Var.n));
                        b2 = b;
                    }
                    ci2Var.h.setVisibility(b2 != 0 ? 0 : 8);
                    lfcVar2.U();
                }
                arrayList4.add(cec.D(qf6.M0(2131752788, null)));
                lfcVar2.V();
                cec v = cec.v(qf6.M0(2131752792, null));
                v.g = ci2Var.N != null ? b : 0;
                arrayList4.add(v);
                cec y3 = cec.y(-1, qf6.M0(2131752754, null));
                y3.M(ci2Var.J);
                y3.g = ci2Var.N != null ? b : 0;
                arrayList4.add(y3);
                cec y4 = cec.y(-2, qf6.M0(2131752749, null));
                y4.M(!ci2Var.J);
                y4.g = ci2Var.N != null ? b : 0;
                arrayList4.add(y4);
                lfcVar2.U();
                arrayList4.add(cec.D(null));
                ci2Var.w.a(arrayList4, lfcVar2, ci2Var.N != null ? b : 0);
                arrayList4.add(cec.D(qf6.M0(2131752791, null)));
                if (ci2Var.N != null) {
                    lfcVar2.V();
                    arrayList4.add(cec.v(qf6.M0(2131752781, null)));
                    String M03 = qf6.M0(2131752768, null);
                    StringBuilder sb = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights = ci2Var.K;
                    sb.append((tL_businessBotRights.reply ? 1 : 0) + 1 + (tL_businessBotRights.read_messages ? 1 : 0) + (tL_businessBotRights.delete_sent_messages ? 1 : 0) + (tL_businessBotRights.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    cec o = cec.o(-4, M03, sb.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights2 = ci2Var.K;
                    o.M((tL_businessBotRights2.reply && tL_businessBotRights2.read_messages && tL_businessBotRights2.delete_received_messages && tL_businessBotRights2.delete_sent_messages) ? b : 0);
                    o.f = !ci2Var.Q;
                    boolean z2 = b;
                    final byte b8 = z2 ? (byte) 1 : (byte) 0;
                    o.E = new View.OnClickListener() { // from class: yh2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b8;
                            ci2 ci2Var2 = ci2Var;
                            switch (b62) {
                                case 0:
                                    ci2Var2.N = null;
                                    ci2Var2.c.g3.O(true);
                                    ci2Var2.a0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = ci2Var2.K;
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
                                    ci2Var2.c.g3.O(true);
                                    ci2Var2.a0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = ci2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        ci2Var2.Z(-14, true, new wh2(ci2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        ci2Var2.c.g3.O(true);
                                        ci2Var2.a0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = ci2Var2.K;
                                    if (!tL_businessBotRights32.view_gifts || !tL_businessBotRights32.sell_gifts || !tL_businessBotRights32.change_gift_settings || !tL_businessBotRights32.transfer_and_upgrade_gifts || !tL_businessBotRights32.transfer_stars) {
                                        ci2Var2.Z(-17, true, new wh2(ci2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights32.transfer_stars = false;
                                        tL_businessBotRights32.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights32.change_gift_settings = false;
                                        tL_businessBotRights32.sell_gifts = false;
                                        tL_businessBotRights32.view_gifts = false;
                                        ci2Var2.c.g3.O(true);
                                        ci2Var2.a0(true);
                                        break;
                                    }
                                default:
                                    ci2Var2.K.manage_stories = !r4.manage_stories;
                                    ci2Var2.c.g3.O(true);
                                    ci2Var2.a0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o);
                    if (ci2Var.Q) {
                        cec A = cec.A(-5, qf6.M0(2131752770, null));
                        A.M(z2);
                        A.g = false;
                        A.i = z2 ? 1 : 0;
                        arrayList4.add(A);
                        cec A2 = cec.A(-6, qf6.M0(2131752769, null));
                        A2.M(ci2Var.K.reply);
                        A2.i = z2 ? 1 : 0;
                        arrayList4.add(A2);
                        cec A3 = cec.A(-7, qf6.M0(2131752771, null));
                        A3.M(ci2Var.K.read_messages);
                        A3.i = z2 ? 1 : 0;
                        arrayList4.add(A3);
                        cec A4 = cec.A(-8, qf6.M0(2131752772, null));
                        A4.M(ci2Var.K.delete_sent_messages);
                        A4.i = z2 ? 1 : 0;
                        arrayList4.add(A4);
                        cec A5 = cec.A(-9, qf6.M0(2131752773, null));
                        A5.M(ci2Var.K.delete_received_messages);
                        A5.i = z2 ? 1 : 0;
                        arrayList4.add(A5);
                    }
                    String M04 = qf6.M0(2131752764, null);
                    StringBuilder sb2 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights3 = ci2Var.K;
                    sb2.append((tL_businessBotRights3.edit_name ? 1 : 0) + (tL_businessBotRights3.edit_bio ? 1 : 0) + (tL_businessBotRights3.edit_profile_photo ? 1 : 0) + (tL_businessBotRights3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    cec o2 = cec.o(-10, M04, sb2.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights4 = ci2Var.K;
                    o2.M(tL_businessBotRights4.edit_name && tL_businessBotRights4.edit_bio && tL_businessBotRights4.edit_profile_photo && tL_businessBotRights4.edit_username);
                    o2.f = !ci2Var.R;
                    final byte b9 = 2;
                    o2.E = new View.OnClickListener() { // from class: yh2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b9;
                            ci2 ci2Var2 = ci2Var;
                            switch (b62) {
                                case 0:
                                    ci2Var2.N = null;
                                    ci2Var2.c.g3.O(true);
                                    ci2Var2.a0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = ci2Var2.K;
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
                                    ci2Var2.c.g3.O(true);
                                    ci2Var2.a0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = ci2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        ci2Var2.Z(-14, true, new wh2(ci2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        ci2Var2.c.g3.O(true);
                                        ci2Var2.a0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = ci2Var2.K;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        ci2Var2.Z(-17, true, new wh2(ci2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        ci2Var2.c.g3.O(true);
                                        ci2Var2.a0(true);
                                        break;
                                    }
                                default:
                                    ci2Var2.K.manage_stories = !r4.manage_stories;
                                    ci2Var2.c.g3.O(true);
                                    ci2Var2.a0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o2);
                    if (ci2Var.R) {
                        cec A6 = cec.A(-11, qf6.M0(2131752766, null));
                        A6.M(ci2Var.K.edit_name);
                        A6.i = 1;
                        arrayList4.add(A6);
                        cec A7 = cec.A(-12, qf6.M0(2131752767, null));
                        A7.M(ci2Var.K.edit_bio);
                        A7.i = 1;
                        arrayList4.add(A7);
                        cec A8 = cec.A(-13, qf6.M0(2131752765, null));
                        A8.M(ci2Var.K.edit_profile_photo);
                        A8.i = 1;
                        arrayList4.add(A8);
                        cec A9 = cec.A(-14, qf6.M0(2131752763, null));
                        A9.M(ci2Var.K.edit_username);
                        A9.i = 1;
                        arrayList4.add(A9);
                    }
                    String M05 = qf6.M0(2131752780, null);
                    StringBuilder sb3 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights5 = ci2Var.K;
                    sb3.append((tL_businessBotRights5.view_gifts ? 1 : 0) + (tL_businessBotRights5.sell_gifts ? 1 : 0) + (tL_businessBotRights5.change_gift_settings ? 1 : 0) + (tL_businessBotRights5.transfer_and_upgrade_gifts ? 1 : 0) + (tL_businessBotRights5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    cec o3 = cec.o(-15, M05, sb3.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights6 = ci2Var.K;
                    o3.M(tL_businessBotRights6.view_gifts && tL_businessBotRights6.sell_gifts && tL_businessBotRights6.change_gift_settings && tL_businessBotRights6.transfer_and_upgrade_gifts && tL_businessBotRights6.transfer_stars);
                    o3.f = !ci2Var.S;
                    final byte b10 = 3;
                    o3.E = new View.OnClickListener() { // from class: yh2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b10;
                            ci2 ci2Var2 = ci2Var;
                            switch (b62) {
                                case 0:
                                    ci2Var2.N = null;
                                    ci2Var2.c.g3.O(true);
                                    ci2Var2.a0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = ci2Var2.K;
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
                                    ci2Var2.c.g3.O(true);
                                    ci2Var2.a0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = ci2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        ci2Var2.Z(-14, true, new wh2(ci2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        ci2Var2.c.g3.O(true);
                                        ci2Var2.a0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = ci2Var2.K;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        ci2Var2.Z(-17, true, new wh2(ci2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        ci2Var2.c.g3.O(true);
                                        ci2Var2.a0(true);
                                        break;
                                    }
                                default:
                                    ci2Var2.K.manage_stories = !r4.manage_stories;
                                    ci2Var2.c.g3.O(true);
                                    ci2Var2.a0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o3);
                    if (ci2Var.S) {
                        cec A10 = cec.A(-16, qf6.M0(2131752775, null));
                        A10.M(ci2Var.K.view_gifts);
                        A10.i = 1;
                        arrayList4.add(A10);
                        cec A11 = cec.A(-17, qf6.M0(2131752779, null));
                        A11.M(ci2Var.K.sell_gifts);
                        A11.i = 1;
                        arrayList4.add(A11);
                        cec A12 = cec.A(-18, qf6.M0(2131752778, null));
                        A12.M(ci2Var.K.change_gift_settings);
                        A12.i = 1;
                        arrayList4.add(A12);
                        cec A13 = cec.A(-19, qf6.M0(2131752777, null));
                        A13.M(ci2Var.K.transfer_and_upgrade_gifts);
                        A13.i = 1;
                        arrayList4.add(A13);
                        cec A14 = cec.A(-20, qf6.M0(2131752776, null));
                        A14.M(ci2Var.K.transfer_stars);
                        A14.i = 1;
                        arrayList4.add(A14);
                    }
                    cec o4 = cec.o(-21, qf6.M0(2131752762, null), "");
                    o4.M(ci2Var.K.manage_stories);
                    final byte b11 = 4;
                    o4.E = new View.OnClickListener() { // from class: yh2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b11;
                            ci2 ci2Var2 = ci2Var;
                            switch (b62) {
                                case 0:
                                    ci2Var2.N = null;
                                    ci2Var2.c.g3.O(true);
                                    ci2Var2.a0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = ci2Var2.K;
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
                                    ci2Var2.c.g3.O(true);
                                    ci2Var2.a0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = ci2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        ci2Var2.Z(-14, true, new wh2(ci2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        ci2Var2.c.g3.O(true);
                                        ci2Var2.a0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = ci2Var2.K;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        ci2Var2.Z(-17, true, new wh2(ci2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        ci2Var2.c.g3.O(true);
                                        ci2Var2.a0(true);
                                        break;
                                    }
                                default:
                                    ci2Var2.K.manage_stories = !r4.manage_stories;
                                    ci2Var2.c.g3.O(true);
                                    ci2Var2.a0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o4);
                    lfcVar2.U();
                    arrayList4.add(cec.C(-4, null));
                    arrayList4.add(cec.C(-5, null));
                    arrayList4.add(cec.C(-6, null));
                    arrayList4.add(cec.C(-7, null));
                    break;
                }
                break;
            case 6:
                ((up4) this.b).c0(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                break;
            case 7:
                ap2 ap2Var = (ap2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                arrayList5.add(cec.F(0, pl.M(12.0f)));
                arrayList5.add(cec.j(1, ap2Var.Q1));
                arrayList5.add(cec.F(2, pl.M(12.0f)));
                arrayList5.add(cec.u(3, qf6.M0(2131751904, null)));
                ap2Var.T1 = arrayList5.size();
                String M06 = qf6.M0(2131751903, null);
                boolean z3 = ap2Var.S1;
                cec z4 = cec.z(es7.g2, M06, qf6.M0(z3 ? 2131751902 : 2131751901, null));
                z4.M(!ap2Var.P1);
                arrayList5.add(z4);
                cec z5 = cec.z(es7.f2, qf6.M0(2131751907, null), qf6.M0(z3 ? 2131751906 : 2131751905, null));
                z5.M(ap2Var.P1);
                arrayList5.add(z5);
                arrayList5.add(cec.C(6, qf6.M0(2131751908, null)));
                break;
            case 8:
                ((ArrayList) obj).add(cec.j(0, ((pp2) this.b).O1));
                break;
            case 9:
                ((zp2) this.b).w.c((ArrayList) obj);
                break;
            case 10:
                zv2 zv2Var = (zv2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                TLRPC.User X1 = zv2Var.getMessagesController().X1(Long.valueOf(zv2Var.I));
                arrayList6.add(cec.k(zv2Var.W));
                arrayList6.add(cec.k(zv2Var.b));
                arrayList6.add(cec.k(zv2Var.c));
                if (TextUtils.isEmpty(zv2Var.b0())) {
                    arrayList6.add(cec.D(pl.I2(pl.U2(qf6.M0(2131748152, null)), mhc.k(X1, true), "%1$s")));
                } else if (zv2Var.L) {
                    arrayList6.add(cec.D(pl.U2(qf6.a0("MobileVisibleInfo", null, 2131748151, mhc.k(X1, true)))));
                } else {
                    arrayList6.add(cec.D(null));
                }
                if (zv2Var.J && zv2Var.L) {
                    cec i9 = cec.i(2, qf6.M0(2131754440, null));
                    i9.M(zv2Var.Y);
                    arrayList6.add(i9);
                    arrayList6.add(cec.D(qf6.a0(null, null, 2131754439, mhc.k(X1, true))));
                }
                arrayList6.add(cec.k(zv2Var.d));
                arrayList6.add(cec.D(qf6.M0(2131754387, null)));
                if (!zv2Var.J) {
                    TLRPC.UserFull Y1 = zv2Var.getMessagesController().Y1(zv2Var.I);
                    if (Y1 != null && Y1.birthday == null) {
                        arrayList6.add(cec.k(zv2Var.G));
                    }
                    arrayList6.add(cec.k(zv2Var.y));
                    arrayList6.add(cec.k(zv2Var.E));
                    if (X1 != null && (userProfilePhoto = X1.photo) != null && userProfilePhoto.personal) {
                        arrayList6.add(cec.k(zv2Var.F));
                    }
                    arrayList6.add(cec.D(null));
                    cec e = cec.e(1, qf6.M0(2131751509, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(cec.D(null));
                if (zv2Var.Z) {
                    pl.e3(new pv2(zv2Var, X1, b5));
                    zv2Var.Z = false;
                    pl.f3(new nv2(zv2Var, b4), 200L);
                    break;
                }
                break;
            case 11:
                ((py2) this.b).f((Bitmap) obj, (Bitmap) obj2);
                break;
            case 12:
                ly2 ly2Var = (ly2) this.b;
                CharSequence charSequence = (CharSequence) obj;
                qic qicVar = (qic) obj2;
                py2 py2Var = ly2Var.a;
                ny2 ny2Var = py2Var.l;
                if (ny2Var != null) {
                    ny2Var.E(charSequence, TextUtils.join("", py2Var.o), qicVar != null ? new uy1((Object) ly2Var, (Object) qicVar, (byte) 12) : null);
                    if (qicVar == null) {
                        py2Var.d();
                        break;
                    }
                }
                break;
            case 13:
                p03 p03Var = (p03) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                ArrayList arrayList8 = p03Var.R1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int M = pl.M(13.0f) + ((pl.q.y - a.getCurrentActionBarHeight()) - pl.M(68.0f));
                    int M2 = pl.M(88.0f) + p03Var.c2;
                    arrayList7.add(cec.F(0, M2));
                    int i10 = M - M2;
                    int size = arrayList8.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj3 = arrayList8.get(i11);
                        i11++;
                        for (TLRPC.TL_help_country tL_help_country : (List) p03Var.Q1.get((String) obj3)) {
                            if (TextUtils.isEmpty(p03Var.T1) || e8a.W0(tL_help_country, pl.K3(p03Var.T1).toLowerCase())) {
                                i10 -= pl.M(44.0f);
                                boolean containsKey = p03Var.a2.containsKey(tL_help_country.iso2);
                                int i12 = o03.b;
                                cec L = cec.L(o03.class);
                                L.m = tL_help_country.iso2;
                                L.H = tL_help_country;
                                L.e = containsKey;
                                arrayList7.add(L);
                            }
                        }
                    }
                    arrayList7.add(cec.F(1, Math.max(0, i10)));
                    break;
                }
                break;
            case 14:
                h33 h33Var = (h33) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                arrayList9.add(cec.k(h33Var.O1));
                arrayList9.add(cec.D(null));
                ArrayList arrayList10 = h33Var.R1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    arrayList9.add(cec.v(qf6.M0(2131749235, null)));
                    while (b5 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(b5);
                        l.getClass();
                        TLRPC.User X12 = ah7.s1(h33Var.a).X1(l);
                        if (X12 == null) {
                            break;
                        } else {
                            int i13 = o8a.b;
                            cec L2 = cec.L(o8a.class);
                            L2.H = X12;
                            L2.M(h33Var.S1.contains(l));
                            arrayList9.add(L2);
                            b5++;
                        }
                    }
                    break;
                }
                break;
            case 15:
                w33 w33Var = (w33) this.b;
                ArrayList arrayList11 = (ArrayList) obj;
                u1 u1Var = w33Var.X1;
                u1 u1Var2 = u1Var;
                if (u1Var == null) {
                    Context context = w33Var.getContext();
                    stb stbVar = w33Var.H0;
                    u1 u1Var3 = new u1((byte) 6, context, false);
                    u1Var3.setOrientation(1);
                    o79 o79Var = new o79(context);
                    o79Var.setAutoRepeat(true);
                    o79Var.f(R.raw.utyan_streaming, es7.w1, es7.w1, null);
                    o79Var.d();
                    u1Var3.addView(o79Var, sye.t(es7.w1, es7.w1, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(pl.o());
                    textView.setText(qf6.a0(null, null, 2131744074, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    uub.X(textView, wtb.G6, stbVar);
                    u1Var3.addView(textView, sye.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    uub.X(textView2, wtb.j5, stbVar);
                    textView2.setText(qf6.a0(null, null, 2131742871, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var3.addView(textView2, sye.t(-2, -2, 1, 28, 0, 28, 17));
                    w33Var.X1 = u1Var3;
                    u1Var2 = u1Var3;
                }
                arrayList11.add(cec.k(u1Var2));
                arrayList11.add(cec.D(null));
                arrayList11.add(cec.v(qf6.M0(2131743066, null)));
                String str3 = w33Var.S1;
                String M07 = qf6.M0(2131743067, null);
                int i14 = v33.b;
                cec L3 = cec.L(v33.class);
                L3.m = str3;
                L3.o = M07;
                L3.j = false;
                L3.g = false;
                arrayList11.add(L3);
                SpannableStringBuilder spannableStringBuilder = w33Var.U1;
                String M08 = qf6.M0(2131743068, null);
                cec L4 = cec.L(v33.class);
                L4.m = spannableStringBuilder;
                L4.o = M08;
                L4.j = true;
                L4.g = false;
                arrayList11.add(L4);
                arrayList11.add(cec.D(w33Var.W1 ? qf6.M0(w33Var.O1 ? 2131743063 : 2131743064, null) : null));
                break;
            case 16:
                s63 s63Var = (s63) this.b;
                TL_wallet.currencyRates currencyrates = (TL_wallet.currencyRates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    ep9.r(tL_error2.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    break;
                } else {
                    Utilities.d.b(new r63(s63Var, currencyrates, b5));
                    break;
                }
            case 17:
                sl3 sl3Var = (sl3) this.b;
                sl3Var.R1 = (Long) obj;
                sl3Var.q5();
                break;
            case 18:
                ((Runnable) this.b).run();
                break;
            case 19:
                final km3 km3Var = (km3) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                int i15 = km3Var.Q;
                xl3 xl3Var = km3Var.k0;
                jm3 jm3Var = km3Var.T;
                ArrayList arrayList13 = km3Var.W;
                boolean z6 = km3Var.S;
                HashSet hashSet = new HashSet();
                if (TextUtils.isEmpty(km3Var.h0)) {
                    ArrayList arrayList14 = iw6.d0(i15).m1;
                    ArrayList arrayList15 = new ArrayList();
                    if (arrayList14 != null) {
                        for (int i16 = 0; i16 < arrayList14.size(); i16++) {
                            TLRPC.User X13 = ah7.s1(i15).X1(Long.valueOf(vh3.n(((TLRPC.TL_topPeer) arrayList14.get(i16)).peer)));
                            if (X13 != null && X13.bot) {
                                arrayList15.add(X13);
                            }
                        }
                    }
                    km3Var.a0 = arrayList12.size();
                    if (!arrayList15.isEmpty() && !z6) {
                        if (arrayList15.size() > 5) {
                            arrayList12.add(cec.t(qf6.M0(2131745532, null), qf6.M0(km3Var.X ? 2131745052 : 2131745051, null), new View.OnClickListener() { // from class: hm3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b12 = b4;
                                    km3 km3Var2 = km3Var;
                                    switch (b12) {
                                        case 0:
                                            km3Var2.Y = !km3Var2.Y;
                                            km3Var2.O(true);
                                            break;
                                        default:
                                            km3Var2.X = !km3Var2.X;
                                            km3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        } else {
                            arrayList12.add(cec.s(qf6.M0(2131745532, null)));
                        }
                        int i17 = 0;
                        for (int i18 = 5; i17 < arrayList15.size() && (i17 < i18 || km3Var.X); i18 = 5) {
                            TLRPC.User user3 = (TLRPC.User) arrayList15.get(i17);
                            if (!hashSet.contains(Long.valueOf(user3.id))) {
                                hashSet.add(Long.valueOf(user3.id));
                                cec x = cec.x(user3);
                                x.r = true;
                                x.u = true;
                                x.I = xl3Var;
                                arrayList12.add(x);
                            }
                            i17++;
                        }
                    }
                    hashSet.clear();
                    km3Var.b0 = arrayList12.size();
                    ArrayList arrayList16 = jm3Var.h;
                    if (!arrayList16.isEmpty()) {
                        if (!z6) {
                            arrayList12.add(cec.s(qf6.M0(2131745531, null)));
                        }
                        boolean z7 = false;
                        while (i3 < arrayList16.size()) {
                            TLRPC.User user4 = (TLRPC.User) arrayList16.get(i3);
                            if (!hashSet.contains(Long.valueOf(user4.id))) {
                                hashSet.add(Long.valueOf(user4.id));
                                cec x2 = cec.x(user4);
                                x2.r = true;
                                x2.s = true;
                                x2.u = true;
                                x2.I = xl3Var;
                                arrayList12.add(x2);
                                z7 = true;
                            }
                            i3++;
                            z7 = z7;
                        }
                        if (jm3Var.c || !jm3Var.e) {
                            arrayList12.add(cec.p(29));
                            arrayList12.add(cec.p(29));
                            arrayList12.add(cec.p(29));
                        }
                        z = z7 ? 1 : 0;
                    } else if (jm3Var.c || !jm3Var.e) {
                        if (!z6) {
                            arrayList12.add(cec.p(30));
                        }
                        arrayList12.add(cec.p(29));
                        arrayList12.add(cec.p(29));
                        arrayList12.add(cec.p(29));
                        arrayList12.add(cec.p(29));
                    }
                    if (z) {
                        arrayList12.add(cec.D(km3Var.Z));
                        break;
                    }
                } else {
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.addAll(km3Var.U);
                    arrayList17.addAll(km3Var.V);
                    if (!arrayList17.isEmpty()) {
                        if (arrayList17.size() <= 5 || arrayList13.isEmpty() || z6) {
                            arrayList12.add(cec.s(qf6.M0(2131745534, null)));
                        } else {
                            arrayList12.add(cec.t(qf6.M0(2131745534, null), qf6.M0(km3Var.Y ? 2131745052 : 2131745051, null), new View.OnClickListener() { // from class: hm3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b12 = b5;
                                    km3 km3Var2 = km3Var;
                                    switch (b12) {
                                        case 0:
                                            km3Var2.Y = !km3Var2.Y;
                                            km3Var2.O(true);
                                            break;
                                        default:
                                            km3Var2.X = !km3Var2.X;
                                            km3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        }
                        int size2 = arrayList17.size();
                        if (!km3Var.Y && !arrayList13.isEmpty() && !z6) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i19 = 0; i19 < size2; i19++) {
                            cec x3 = cec.x((TLObject) arrayList17.get(i19));
                            x3.u = true;
                            x3.I = xl3Var;
                            arrayList12.add(x3);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z6) {
                        arrayList12.add(cec.s(qf6.M0(2131745468, null)));
                        int size3 = arrayList13.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList13.get(i2);
                            i2++;
                            cec cecVar5 = new cec(33);
                            cecVar5.H = (u87) obj4;
                            arrayList12.add(cecVar5);
                        }
                        if (km3Var.e0) {
                            arrayList12.add(cec.p(1));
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
                my3 my3Var = (my3) this.b;
                String str4 = (String) obj;
                dz3 dz3Var = my3Var.r;
                dz3Var.h1 = str4;
                dz3Var.i1 = ((Integer) obj2).intValue();
                my3Var.c.G(str4);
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
                MediaController z8 = MediaController.z();
                boolean z9 = fragmentContextView.W;
                v7 v7Var = fragmentContextView.I;
                float floatValue = ((Float) obj).floatValue();
                v7Var.getClass();
                z8.o0(z9, (floatValue * 2.8f) + 0.2f);
                break;
        }
    }
}
