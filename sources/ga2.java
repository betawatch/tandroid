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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ga2 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ga2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void b(Object obj, Object obj2) {
        final l4a l4aVar = (l4a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = l4aVar.S;
        ArrayList arrayList3 = l4aVar.Y;
        int i = l4aVar.Q;
        final byte b = 0;
        int i2 = 0;
        final byte b2 = 1;
        if (TextUtils.isEmpty(l4aVar.e0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    arrayList.add(yfc.t(fg6.M0(2131745412, null), fg6.M0(l4aVar.X ? 2131745013 : 2131745012, null), new View.OnClickListener() { // from class: qm3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b;
                            l4a l4aVar2 = l4aVar;
                            switch (b3) {
                                case 0:
                                    l4aVar2.X = !l4aVar2.X;
                                    l4aVar2.O(true);
                                    if (l4aVar2.X) {
                                        ul.v1(l4aVar2.g0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                                default:
                                    l4aVar2.W = !l4aVar2.W;
                                    l4aVar2.O(true);
                                    if (l4aVar2.W) {
                                        ul.v1(l4aVar2.g0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                            }
                        }
                    }));
                } else {
                    arrayList.add(yfc.s(fg6.M0(2131745412, null)));
                }
                int size = arrayList3.size();
                if (!l4aVar.X) {
                    size = Math.min(5, size);
                }
                for (int i3 = 0; i3 < size; i3++) {
                    yfc x = yfc.x((TLObject) arrayList3.get(i3));
                    x.J = true;
                    arrayList.add(x);
                }
            }
            HashMap hashMap = qh7.s1(i).S4;
            sg7 sg7Var = hashMap == null ? null : (sg7) hashMap.get(0L);
            if (sg7Var == null) {
                arrayList.add(yfc.p(30));
                arrayList.add(yfc.p(29));
                arrayList.add(yfc.p(29));
                arrayList.add(yfc.p(29));
                arrayList.add(yfc.p(29));
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = sg7Var.b;
            int size2 = arrayList5.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj3 = arrayList5.get(i4);
                i4++;
                TLObject tLObject = (TLObject) obj3;
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(chat.id));
                    if (se2.r0(chat) && (M0 == null || se2.r0(M0))) {
                        arrayList4.add(chat);
                    }
                }
            }
            if (!arrayList4.isEmpty()) {
                arrayList.add(yfc.s(fg6.M0(2131745384, null)));
            }
            int size3 = arrayList4.size();
            while (i2 < size3) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                arrayList.add(yfc.x((TLRPC.Chat) obj4));
            }
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = l4aVar.T;
        int size4 = arrayList7.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj5 = arrayList7.get(i5);
            i5++;
            TLRPC.Chat chat2 = (TLRPC.Chat) obj5;
            TLRPC.Chat M02 = qh7.s1(i).M0(Long.valueOf(chat2.id));
            if (se2.r0(chat2) && (M02 == null || se2.r0(M02))) {
                arrayList6.add(chat2);
            }
        }
        ArrayList arrayList8 = l4aVar.U;
        int size5 = arrayList8.size();
        int i6 = 0;
        while (i6 < size5) {
            Object obj6 = arrayList8.get(i6);
            i6++;
            TLRPC.Chat chat3 = (TLRPC.Chat) obj6;
            TLRPC.Chat M03 = qh7.s1(i).M0(Long.valueOf(chat3.id));
            if (se2.r0(chat3) && (M03 == null || se2.r0(M03))) {
                arrayList6.add(chat3);
            }
        }
        ArrayList arrayList9 = l4aVar.V;
        int size6 = arrayList9.size();
        int i7 = 0;
        while (i7 < size6) {
            Object obj7 = arrayList9.get(i7);
            i7++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj7;
            TLRPC.Chat M04 = qh7.s1(i).M0(Long.valueOf(chat4.id));
            if (se2.r0(chat4) && (M04 == null || se2.r0(M04))) {
                arrayList6.add(chat4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() <= 5 || arrayList2.isEmpty()) {
                arrayList.add(yfc.s(fg6.M0(2131745487, null)));
            } else {
                arrayList.add(yfc.t(fg6.M0(2131745487, null), fg6.M0(l4aVar.W ? 2131745013 : 2131745012, null), new View.OnClickListener() { // from class: qm3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        l4a l4aVar2 = l4aVar;
                        switch (b3) {
                            case 0:
                                l4aVar2.X = !l4aVar2.X;
                                l4aVar2.O(true);
                                if (l4aVar2.X) {
                                    ul.v1(l4aVar2.g0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                            default:
                                l4aVar2.W = !l4aVar2.W;
                                l4aVar2.O(true);
                                if (l4aVar2.W) {
                                    ul.v1(l4aVar2.g0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                        }
                    }
                }));
            }
            int size7 = arrayList6.size();
            if (!l4aVar.W && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i8 = 0; i8 < size7; i8++) {
                arrayList.add(yfc.x((TLObject) arrayList6.get(i8)));
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.add(yfc.s(fg6.M0(2131745429, null)));
        int size8 = arrayList2.size();
        while (b < size8) {
            Object obj8 = arrayList2.get(b);
            yfc yfcVar = new yfc(33);
            yfcVar.H = (k97) obj8;
            arrayList.add(yfcVar);
            b++;
        }
        if (l4aVar.b0) {
            arrayList.add(yfc.p(1));
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) obj2;
        j4a j4aVar = (j4a) ((wn3) this.b);
        xl3 xl3Var = j4aVar.J0;
        ul.v1(xl3Var.getParentActivity().getCurrentFocus());
        sy5 L = sy5.L(xl3Var, (c29) obj);
        byte b = 11;
        if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info) || !TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
            sy5 M = L.M();
            M.b(R.drawable.ic_ab_back, fg6.M0(2131753741, null), new uo1(L, b), false);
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
            L.b(R.drawable.msg_channel, fg6.M0(2131744847, null), new f20(L, M, b), false);
        }
        L.b(R.drawable.msg_info, fg6.M0(2131754939, null), new iw8((Object) j4aVar, (Object) xl3Var, (Object) j4aVar.K0, (Object) L, (byte) 14), false);
        L.b(R.drawable.msg_block2, fg6.M0(2131745907, null), new iw8((Object) j4aVar, (Object) xl3Var, (Object) tL_sponsoredPeer, (Object) L, (byte) 15), false);
        L.k();
        L.b(R.drawable.msg_cancel, fg6.M0(2131745995, null), new et9(j4aVar, xl3Var, L, b), false);
        L.Y(fg6.a0 ? 3 : 5);
        L.q0 = true;
        L.t = false;
        L.c0();
    }

    private final void d(Object obj, Object obj2) {
        xy3 xy3Var = (xy3) this.b;
        String str = (String) obj;
        iz3 iz3Var = xy3Var.s;
        iz3Var.h1 = str;
        iz3Var.i1 = ((Integer) obj2).intValue();
        xy3Var.c.D(str);
    }

    private final void e(Object obj, Object obj2) {
        w44 w44Var = (w44) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        f44 f44Var = w44Var.S1;
        if (f44Var == null || !(f44Var.getDrawable() instanceof ht2)) {
            return;
        }
        ht2 ht2Var = (ht2) w44Var.S1.getDrawable();
        int intValue = num.intValue();
        int intValue2 = num2.intValue();
        it2 it2Var = ht2Var.c;
        if (it2Var.a != intValue) {
            it2 it2Var2 = ht2Var.g;
            if (it2Var2 != null) {
                ht2Var.c = it2Var2;
                it2Var = it2Var2;
            }
            if (it2Var.a != intValue) {
                it2Var = new it2(intValue, it2Var.b ? 1 : 0);
            }
            ht2Var.g = it2Var;
            zm zmVar = ht2Var.e;
            if (zmVar != null) {
                zmVar.e(true, 0.0f);
            }
        }
        it2 it2Var3 = ht2Var.d;
        if (it2Var3.a != intValue2) {
            it2 it2Var4 = ht2Var.h;
            if (it2Var4 != null) {
                ht2Var.d = it2Var4;
                it2Var3 = it2Var4;
            }
            if (it2Var3.a != intValue2) {
                it2Var3 = new it2(intValue2, it2Var3.b ? 1 : 0);
            }
            ht2Var.h = it2Var3;
            zm zmVar2 = ht2Var.f;
            if (zmVar2 != null) {
                zmVar2.e(true, 0.0f);
            }
        }
        ht2Var.invalidateSelf();
        String str = (String) w44Var.S1.getTag();
        if (num.intValue() == -1 && num2.intValue() == -1) {
            yx3.j.remove(str);
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(num.intValue() >= 0 ? (String) jt2.a.get(num.intValue()) : "");
            sb.append("\u200d");
            sb.append(num2.intValue() >= 0 ? (String) jt2.a.get(num2.intValue()) : "");
            yx3.j.put(str, sb.toString());
        }
        yx3.q();
    }

    private final void f(Object obj, Object obj2) {
        w34 w34Var = (w34) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = w34Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            p34 p34Var = (p34) obj3;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = p34Var.b;
            if (tL_messages_stickerSet != null) {
                boolean z = tL_messages_stickerSet.set.id == w34Var.d;
                int i2 = y34.b;
                yfc L = yfc.L(y34.class);
                long j = tL_messages_stickerSet.set.id;
                L.d = (int) ((j >>> 32) ^ j);
                L.C = j;
                L.H = tL_messages_stickerSet;
                L.e = z;
                arrayList.add(L);
            } else {
                TLRPC.StickerSetCovered stickerSetCovered = p34Var.a;
                if (stickerSetCovered != null) {
                    arrayList.add(y34.i(stickerSetCovered, p34Var, stickerSetCovered.set.id == w34Var.d));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        r44 r44Var = (r44) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = r44Var.F;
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
                boolean z = tL_messages_stickerSet.set.id == r44Var.d;
                int i2 = y34.b;
                yfc L = yfc.L(y34.class);
                long j = tL_messages_stickerSet.set.id;
                L.d = (int) ((j >>> 32) ^ j);
                L.C = j;
                L.H = tL_messages_stickerSet;
                L.e = z;
                arrayList.add(L);
            }
        }
        ArrayList arrayList3 = r44Var.K;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            p34 p34Var = (p34) obj4;
            TLRPC.StickerSet stickerSet = p34Var.c;
            if (longSparseIntArray.indexOfKey(stickerSet.id) < 0) {
                longSparseIntArray.append(stickerSet.id, 1);
                arrayList.add(y34.i(p34Var.a, p34Var, stickerSet.id == r44Var.d));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        p54 p54Var = (p54) this.b;
        ArrayList arrayList = (ArrayList) obj;
        String M0 = fg6.M0(2131743586, null);
        yfc yfcVar = new yfc(2);
        yfcVar.m = M0;
        yfcVar.k = R.raw.topics_top;
        arrayList.add(yfcVar);
        yfc i = yfc.i(1, fg6.M0(2131743589, null));
        i.M(p54Var.c);
        arrayList.add(i);
        if (p54Var.c) {
            arrayList.add(yfc.D(null));
            arrayList.add(yfc.v(fg6.M0(2131743585, null)));
            cm3 cm3Var = new cm3(p54Var, (byte) 7);
            int i2 = n54.b;
            yfc L = yfc.L(n54.class);
            L.d = 2;
            L.H = cm3Var;
            L.A = p54Var.e ? 2 : p54Var.d ? 0 : 1;
            arrayList.add(L);
            arrayList.add(yfc.D(fg6.M0(2131743584, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        gi5 gi5Var = (gi5) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(yfc.k(gi5Var.P1));
        arrayList.add(o94.i(fg6.M0(2131750825, null), fg6.M0(2131750826, null), R.drawable.msg_gift_premium));
        arrayList.add(o94.i(fg6.M0(2131750823, null), ul.F2(ul.P2(fg6.M0(2131750824, null), -1, 0, new dy3((Object) gi5Var, (byte) 13), null), true), R.drawable.msg_bot));
        arrayList.add(o94.i(fg6.M0(2131750821, null), fg6.M0(2131750822, null), R.drawable.menu_unlock));
        arrayList.add(o94.i(fg6.M0(2131750819, null), fg6.M0(2131750820, null), R.drawable.menu_feature_paid));
        arrayList.add(yfc.E(ul.M(68.0f)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fkc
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
                ma2 ma2Var = (ma2) this.b;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = ma2Var.G;
                osb osbVar = ma2Var.e;
                if (osbVar != null && ma2Var.f != null) {
                    arrayList.add(yfc.j(1, osbVar));
                    arrayList.add(yfc.l(2, ma2Var.f));
                    int i4 = ma2Var.Z;
                    if (i4 == 1 || i4 == 0 || ma2Var.a) {
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            View view = (View) arrayList2.get(i5);
                            arrayList.add(((Boolean) ma2Var.H.get(i5)).booleanValue() ? yfc.l(i5 + 100, view) : yfc.j(i5 + 100, view));
                        }
                        break;
                    }
                }
                break;
            case 1:
                za2 za2Var = (za2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    h41.b0(za2Var).g0(tL_error, false);
                }
                ul.D2(za2Var.k0);
                ul.D2(za2Var.h0);
                ul.D2(za2Var.j0);
                break;
            case 2:
                vg2 vg2Var = (vg2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    vg2Var.getMessagesController().Z3(updates, false);
                    break;
                }
                break;
            case 3:
                ul.f3(new xg2((wh2) this.b, (byte) 1), 1000L);
                break;
            case 4:
                yh2 yh2Var = (yh2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                hhc hhcVar = (hhc) obj2;
                hhcVar.G = true;
                arrayList3.add(yfc.l(-5, yh2Var.R1));
                TL_account.TL_connectedBot tL_connectedBot = yh2Var.O1;
                if (tL_connectedBot != null) {
                    if (TLObject.hasFlag(tL_connectedBot.flags, 1) || TLObject.hasFlag(tL_connectedBot.flags, 2) || TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                        arrayList3.add(yfc.v(fg6.M0(2131745232, null)));
                        if (TLObject.hasFlag(tL_connectedBot.flags, 1)) {
                            arrayList3.add(yfc.f(fg6.M0(2131745229, null), tL_connectedBot.device, 1));
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                            i = 2;
                            arrayList3.add(yfc.f(fg6.M0(2131745228, null), tL_connectedBot.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, i)) {
                            arrayList3.add(yfc.f(fg6.M0(2131745230, null), fg6.x(tL_connectedBot.date, false), 3));
                        }
                        arrayList3.add(yfc.D(null));
                    }
                    hhcVar.V();
                    arrayList3.add(yfc.v(fg6.M0(2131752793, null)));
                    yfc y = yfc.y(-1, fg6.M0(2131752755, null));
                    y.M(yh2Var.W1);
                    arrayList3.add(y);
                    int i6 = yh2.b2;
                    yfc y2 = yfc.y(-2, fg6.M0(2131752750, null));
                    y2.M(!yh2Var.W1);
                    arrayList3.add(y2);
                    hhcVar.U();
                    arrayList3.add(yfc.D(null));
                    y51 y51Var = yh2Var.Q1;
                    if (y51Var != null) {
                        y51Var.a(arrayList3, hhcVar, true);
                    }
                    arrayList3.add(yfc.D(fg6.M0(2131752792, null)));
                    break;
                }
                break;
            case 5:
                final gi2 gi2Var = (gi2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                hhc hhcVar2 = (hhc) obj2;
                LongSparseArray longSparseArray = gi2Var.O;
                String M0 = fg6.M0(2131752757, null);
                String M02 = fg6.M0(2131752756, null);
                yfc yfcVar = new yfc(2);
                yfcVar.m = M0;
                yfcVar.p = M02;
                yfcVar.n = "tg_superplaceholders_android_2";
                yfcVar.o = "🤖🏝️";
                yfcVar.A = yt7.E1;
                arrayList4.add(yfcVar);
                if (gi2Var.N != null) {
                    hhcVar2.V();
                    long j = gi2Var.N.id;
                    yfc yfcVar2 = new yfc(13);
                    yfcVar2.y = j;
                    yfcVar2.M(true);
                    yfcVar2.E = new View.OnClickListener() { // from class: ci2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b6 = b5;
                            gi2 gi2Var2 = gi2Var;
                            switch (b6) {
                                case 0:
                                    gi2Var2.N = null;
                                    gi2Var2.c.h3.O(true);
                                    gi2Var2.a0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights = gi2Var2.K;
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
                                    gi2Var2.c.h3.O(true);
                                    gi2Var2.a0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights2 = gi2Var2.K;
                                    if (!tL_businessBotRights2.edit_name || !tL_businessBotRights2.edit_bio || !tL_businessBotRights2.edit_profile_photo || !tL_businessBotRights2.edit_username) {
                                        gi2Var2.Z(-14, true, new ai2(gi2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights2.edit_username = false;
                                        tL_businessBotRights2.edit_profile_photo = false;
                                        tL_businessBotRights2.edit_bio = false;
                                        tL_businessBotRights2.edit_name = false;
                                        gi2Var2.c.h3.O(true);
                                        gi2Var2.a0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = gi2Var2.K;
                                    if (!tL_businessBotRights3.view_gifts || !tL_businessBotRights3.sell_gifts || !tL_businessBotRights3.change_gift_settings || !tL_businessBotRights3.transfer_and_upgrade_gifts || !tL_businessBotRights3.transfer_stars) {
                                        gi2Var2.Z(-17, true, new ai2(gi2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights3.transfer_stars = false;
                                        tL_businessBotRights3.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights3.change_gift_settings = false;
                                        tL_businessBotRights3.sell_gifts = false;
                                        tL_businessBotRights3.view_gifts = false;
                                        gi2Var2.c.h3.O(true);
                                        gi2Var2.a0(true);
                                        break;
                                    }
                                default:
                                    gi2Var2.K.manage_stories = !r4.manage_stories;
                                    gi2Var2.c.h3.O(true);
                                    gi2Var2.a0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(yfcVar2);
                    hhcVar2.U();
                    b = 1;
                } else {
                    hhcVar2.V();
                    arrayList4.add(yfc.k(gi2Var.e));
                    longSparseArray.clear();
                    int i7 = 0;
                    byte b6 = 0;
                    while (i7 < gi2Var.d.d.size()) {
                        TLObject tLObject = (TLObject) gi2Var.d.d.get(i7);
                        if (tLObject instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) tLObject;
                            if (user.bot) {
                                byte b7 = b4;
                                long j2 = user.id;
                                b3 = b7;
                                String str = gi2Var.E;
                                yfc yfcVar3 = new yfc(13);
                                yfcVar3.y = j2;
                                yfcVar3.o = str;
                                arrayList4.add(yfcVar3);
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
                    for (int i8 = 0; i8 < gi2Var.d.e.size(); i8++) {
                        TLObject tLObject2 = (TLObject) gi2Var.d.e.get(i8);
                        if (tLObject2 instanceof TLRPC.User) {
                            TLRPC.User user2 = (TLRPC.User) tLObject2;
                            if (user2.bot) {
                                long j3 = user2.id;
                                String str2 = gi2Var.E;
                                yfc yfcVar4 = new yfc(13);
                                yfcVar4.y = j3;
                                yfcVar4.o = str2;
                                arrayList4.add(yfcVar4);
                                longSparseArray.put(user2.id, user2);
                                b6 = b;
                            }
                        }
                    }
                    if (longSparseArray.size() > 0 || !(!TextUtils.isEmpty(gi2Var.f.getText().toString()) || gi2Var.d.e() || gi2Var.y)) {
                        b2 = b6;
                    } else {
                        arrayList4.add(yfc.k(gi2Var.n));
                        b2 = b;
                    }
                    gi2Var.h.setVisibility(b2 != 0 ? 0 : 8);
                    hhcVar2.U();
                }
                arrayList4.add(yfc.D(fg6.M0(2131752789, null)));
                hhcVar2.V();
                yfc v = yfc.v(fg6.M0(2131752793, null));
                v.g = gi2Var.N != null ? b : 0;
                arrayList4.add(v);
                yfc y3 = yfc.y(-1, fg6.M0(2131752755, null));
                y3.M(gi2Var.J);
                y3.g = gi2Var.N != null ? b : 0;
                arrayList4.add(y3);
                yfc y4 = yfc.y(-2, fg6.M0(2131752750, null));
                y4.M(!gi2Var.J);
                y4.g = gi2Var.N != null ? b : 0;
                arrayList4.add(y4);
                hhcVar2.U();
                arrayList4.add(yfc.D(null));
                gi2Var.w.a(arrayList4, hhcVar2, gi2Var.N != null ? b : 0);
                arrayList4.add(yfc.D(fg6.M0(2131752792, null)));
                if (gi2Var.N != null) {
                    hhcVar2.V();
                    arrayList4.add(yfc.v(fg6.M0(2131752782, null)));
                    String M03 = fg6.M0(2131752769, null);
                    StringBuilder sb = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights = gi2Var.K;
                    sb.append((tL_businessBotRights.reply ? 1 : 0) + 1 + (tL_businessBotRights.read_messages ? 1 : 0) + (tL_businessBotRights.delete_sent_messages ? 1 : 0) + (tL_businessBotRights.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    yfc o = yfc.o(-4, M03, sb.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights2 = gi2Var.K;
                    o.M((tL_businessBotRights2.reply && tL_businessBotRights2.read_messages && tL_businessBotRights2.delete_received_messages && tL_businessBotRights2.delete_sent_messages) ? b : 0);
                    o.f = !gi2Var.Q;
                    boolean z2 = b;
                    final byte b8 = z2 ? (byte) 1 : (byte) 0;
                    o.E = new View.OnClickListener() { // from class: ci2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b8;
                            gi2 gi2Var2 = gi2Var;
                            switch (b62) {
                                case 0:
                                    gi2Var2.N = null;
                                    gi2Var2.c.h3.O(true);
                                    gi2Var2.a0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = gi2Var2.K;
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
                                    gi2Var2.c.h3.O(true);
                                    gi2Var2.a0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = gi2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        gi2Var2.Z(-14, true, new ai2(gi2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        gi2Var2.c.h3.O(true);
                                        gi2Var2.a0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = gi2Var2.K;
                                    if (!tL_businessBotRights32.view_gifts || !tL_businessBotRights32.sell_gifts || !tL_businessBotRights32.change_gift_settings || !tL_businessBotRights32.transfer_and_upgrade_gifts || !tL_businessBotRights32.transfer_stars) {
                                        gi2Var2.Z(-17, true, new ai2(gi2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights32.transfer_stars = false;
                                        tL_businessBotRights32.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights32.change_gift_settings = false;
                                        tL_businessBotRights32.sell_gifts = false;
                                        tL_businessBotRights32.view_gifts = false;
                                        gi2Var2.c.h3.O(true);
                                        gi2Var2.a0(true);
                                        break;
                                    }
                                default:
                                    gi2Var2.K.manage_stories = !r4.manage_stories;
                                    gi2Var2.c.h3.O(true);
                                    gi2Var2.a0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o);
                    if (gi2Var.Q) {
                        yfc A = yfc.A(-5, fg6.M0(2131752771, null));
                        A.M(z2);
                        A.g = false;
                        A.i = z2 ? 1 : 0;
                        arrayList4.add(A);
                        yfc A2 = yfc.A(-6, fg6.M0(2131752770, null));
                        A2.M(gi2Var.K.reply);
                        A2.i = z2 ? 1 : 0;
                        arrayList4.add(A2);
                        yfc A3 = yfc.A(-7, fg6.M0(2131752772, null));
                        A3.M(gi2Var.K.read_messages);
                        A3.i = z2 ? 1 : 0;
                        arrayList4.add(A3);
                        yfc A4 = yfc.A(-8, fg6.M0(2131752773, null));
                        A4.M(gi2Var.K.delete_sent_messages);
                        A4.i = z2 ? 1 : 0;
                        arrayList4.add(A4);
                        yfc A5 = yfc.A(-9, fg6.M0(2131752774, null));
                        A5.M(gi2Var.K.delete_received_messages);
                        A5.i = z2 ? 1 : 0;
                        arrayList4.add(A5);
                    }
                    String M04 = fg6.M0(2131752765, null);
                    StringBuilder sb2 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights3 = gi2Var.K;
                    sb2.append((tL_businessBotRights3.edit_name ? 1 : 0) + (tL_businessBotRights3.edit_bio ? 1 : 0) + (tL_businessBotRights3.edit_profile_photo ? 1 : 0) + (tL_businessBotRights3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    yfc o2 = yfc.o(-10, M04, sb2.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights4 = gi2Var.K;
                    o2.M(tL_businessBotRights4.edit_name && tL_businessBotRights4.edit_bio && tL_businessBotRights4.edit_profile_photo && tL_businessBotRights4.edit_username);
                    o2.f = !gi2Var.R;
                    final byte b9 = 2;
                    o2.E = new View.OnClickListener() { // from class: ci2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b9;
                            gi2 gi2Var2 = gi2Var;
                            switch (b62) {
                                case 0:
                                    gi2Var2.N = null;
                                    gi2Var2.c.h3.O(true);
                                    gi2Var2.a0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = gi2Var2.K;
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
                                    gi2Var2.c.h3.O(true);
                                    gi2Var2.a0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = gi2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        gi2Var2.Z(-14, true, new ai2(gi2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        gi2Var2.c.h3.O(true);
                                        gi2Var2.a0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = gi2Var2.K;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        gi2Var2.Z(-17, true, new ai2(gi2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        gi2Var2.c.h3.O(true);
                                        gi2Var2.a0(true);
                                        break;
                                    }
                                default:
                                    gi2Var2.K.manage_stories = !r4.manage_stories;
                                    gi2Var2.c.h3.O(true);
                                    gi2Var2.a0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o2);
                    if (gi2Var.R) {
                        yfc A6 = yfc.A(-11, fg6.M0(2131752767, null));
                        A6.M(gi2Var.K.edit_name);
                        A6.i = 1;
                        arrayList4.add(A6);
                        yfc A7 = yfc.A(-12, fg6.M0(2131752768, null));
                        A7.M(gi2Var.K.edit_bio);
                        A7.i = 1;
                        arrayList4.add(A7);
                        yfc A8 = yfc.A(-13, fg6.M0(2131752766, null));
                        A8.M(gi2Var.K.edit_profile_photo);
                        A8.i = 1;
                        arrayList4.add(A8);
                        yfc A9 = yfc.A(-14, fg6.M0(2131752764, null));
                        A9.M(gi2Var.K.edit_username);
                        A9.i = 1;
                        arrayList4.add(A9);
                    }
                    String M05 = fg6.M0(2131752781, null);
                    StringBuilder sb3 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights5 = gi2Var.K;
                    sb3.append((tL_businessBotRights5.view_gifts ? 1 : 0) + (tL_businessBotRights5.sell_gifts ? 1 : 0) + (tL_businessBotRights5.change_gift_settings ? 1 : 0) + (tL_businessBotRights5.transfer_and_upgrade_gifts ? 1 : 0) + (tL_businessBotRights5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    yfc o3 = yfc.o(-15, M05, sb3.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights6 = gi2Var.K;
                    o3.M(tL_businessBotRights6.view_gifts && tL_businessBotRights6.sell_gifts && tL_businessBotRights6.change_gift_settings && tL_businessBotRights6.transfer_and_upgrade_gifts && tL_businessBotRights6.transfer_stars);
                    o3.f = !gi2Var.S;
                    final byte b10 = 3;
                    o3.E = new View.OnClickListener() { // from class: ci2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b10;
                            gi2 gi2Var2 = gi2Var;
                            switch (b62) {
                                case 0:
                                    gi2Var2.N = null;
                                    gi2Var2.c.h3.O(true);
                                    gi2Var2.a0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = gi2Var2.K;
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
                                    gi2Var2.c.h3.O(true);
                                    gi2Var2.a0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = gi2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        gi2Var2.Z(-14, true, new ai2(gi2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        gi2Var2.c.h3.O(true);
                                        gi2Var2.a0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = gi2Var2.K;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        gi2Var2.Z(-17, true, new ai2(gi2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        gi2Var2.c.h3.O(true);
                                        gi2Var2.a0(true);
                                        break;
                                    }
                                default:
                                    gi2Var2.K.manage_stories = !r4.manage_stories;
                                    gi2Var2.c.h3.O(true);
                                    gi2Var2.a0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o3);
                    if (gi2Var.S) {
                        yfc A10 = yfc.A(-16, fg6.M0(2131752776, null));
                        A10.M(gi2Var.K.view_gifts);
                        A10.i = 1;
                        arrayList4.add(A10);
                        yfc A11 = yfc.A(-17, fg6.M0(2131752780, null));
                        A11.M(gi2Var.K.sell_gifts);
                        A11.i = 1;
                        arrayList4.add(A11);
                        yfc A12 = yfc.A(-18, fg6.M0(2131752779, null));
                        A12.M(gi2Var.K.change_gift_settings);
                        A12.i = 1;
                        arrayList4.add(A12);
                        yfc A13 = yfc.A(-19, fg6.M0(2131752778, null));
                        A13.M(gi2Var.K.transfer_and_upgrade_gifts);
                        A13.i = 1;
                        arrayList4.add(A13);
                        yfc A14 = yfc.A(-20, fg6.M0(2131752777, null));
                        A14.M(gi2Var.K.transfer_stars);
                        A14.i = 1;
                        arrayList4.add(A14);
                    }
                    yfc o4 = yfc.o(-21, fg6.M0(2131752763, null), "");
                    o4.M(gi2Var.K.manage_stories);
                    final byte b11 = 4;
                    o4.E = new View.OnClickListener() { // from class: ci2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b11;
                            gi2 gi2Var2 = gi2Var;
                            switch (b62) {
                                case 0:
                                    gi2Var2.N = null;
                                    gi2Var2.c.h3.O(true);
                                    gi2Var2.a0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = gi2Var2.K;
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
                                    gi2Var2.c.h3.O(true);
                                    gi2Var2.a0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = gi2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        gi2Var2.Z(-14, true, new ai2(gi2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        gi2Var2.c.h3.O(true);
                                        gi2Var2.a0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = gi2Var2.K;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        gi2Var2.Z(-17, true, new ai2(gi2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        gi2Var2.c.h3.O(true);
                                        gi2Var2.a0(true);
                                        break;
                                    }
                                default:
                                    gi2Var2.K.manage_stories = !r4.manage_stories;
                                    gi2Var2.c.h3.O(true);
                                    gi2Var2.a0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o4);
                    hhcVar2.U();
                    arrayList4.add(yfc.C(-4, null));
                    arrayList4.add(yfc.C(-5, null));
                    arrayList4.add(yfc.C(-6, null));
                    arrayList4.add(yfc.C(-7, null));
                    break;
                }
                break;
            case 6:
                ((et4) this.b).I(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                break;
            case 7:
                ep2 ep2Var = (ep2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                arrayList5.add(yfc.F(0, ul.M(12.0f)));
                arrayList5.add(yfc.j(1, ep2Var.Q1));
                arrayList5.add(yfc.F(2, ul.M(12.0f)));
                arrayList5.add(yfc.u(3, fg6.M0(2131751905, null)));
                ep2Var.T1 = arrayList5.size();
                String M06 = fg6.M0(2131751904, null);
                boolean z3 = ep2Var.S1;
                yfc z4 = yfc.z(yt7.g2, M06, fg6.M0(z3 ? 2131751903 : 2131751902, null));
                z4.M(!ep2Var.P1);
                arrayList5.add(z4);
                yfc z5 = yfc.z(yt7.f2, fg6.M0(2131751908, null), fg6.M0(z3 ? 2131751907 : 2131751906, null));
                z5.M(ep2Var.P1);
                arrayList5.add(z5);
                arrayList5.add(yfc.C(6, fg6.M0(2131751909, null)));
                break;
            case 8:
                ((ArrayList) obj).add(yfc.j(0, ((tp2) this.b).O1));
                break;
            case 9:
                ((dq2) this.b).w.c((ArrayList) obj);
                break;
            case 10:
                dw2 dw2Var = (dw2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                TLRPC.User X1 = dw2Var.getMessagesController().X1(Long.valueOf(dw2Var.I));
                arrayList6.add(yfc.k(dw2Var.W));
                arrayList6.add(yfc.k(dw2Var.b));
                arrayList6.add(yfc.k(dw2Var.c));
                if (TextUtils.isEmpty(dw2Var.b0())) {
                    arrayList6.add(yfc.D(ul.I2(ul.U2(fg6.M0(2131748153, null)), ijc.k(X1, true), "%1$s")));
                } else if (dw2Var.L) {
                    arrayList6.add(yfc.D(ul.U2(fg6.a0("MobileVisibleInfo", null, 2131748152, ijc.k(X1, true)))));
                } else {
                    arrayList6.add(yfc.D(null));
                }
                if (dw2Var.J && dw2Var.L) {
                    yfc i9 = yfc.i(2, fg6.M0(2131754440, null));
                    i9.M(dw2Var.Y);
                    arrayList6.add(i9);
                    arrayList6.add(yfc.D(fg6.a0(null, null, 2131754439, ijc.k(X1, true))));
                }
                arrayList6.add(yfc.k(dw2Var.d));
                arrayList6.add(yfc.D(fg6.M0(2131754387, null)));
                if (!dw2Var.J) {
                    TLRPC.UserFull Y1 = dw2Var.getMessagesController().Y1(dw2Var.I);
                    if (Y1 != null && Y1.birthday == null) {
                        arrayList6.add(yfc.k(dw2Var.G));
                    }
                    arrayList6.add(yfc.k(dw2Var.y));
                    arrayList6.add(yfc.k(dw2Var.E));
                    if (X1 != null && (userProfilePhoto = X1.photo) != null && userProfilePhoto.personal) {
                        arrayList6.add(yfc.k(dw2Var.F));
                    }
                    arrayList6.add(yfc.D(null));
                    yfc e = yfc.e(1, fg6.M0(2131751510, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(yfc.D(null));
                if (dw2Var.Z) {
                    ul.e3(new sv2(dw2Var, X1, b5));
                    dw2Var.Z = false;
                    ul.f3(new qv2(dw2Var, b4), 200L);
                    break;
                }
                break;
            case 11:
                ((ty2) this.b).f((Bitmap) obj, (Bitmap) obj2);
                break;
            case 12:
                py2 py2Var = (py2) this.b;
                CharSequence charSequence = (CharSequence) obj;
                mkc mkcVar = (mkc) obj2;
                ty2 ty2Var = py2Var.a;
                ry2 ry2Var = ty2Var.l;
                if (ry2Var != null) {
                    ry2Var.E(charSequence, TextUtils.join("", ty2Var.o), mkcVar != null ? new yy1((Object) py2Var, (Object) mkcVar, (byte) 12) : null);
                    if (mkcVar == null) {
                        ty2Var.d();
                        break;
                    }
                }
                break;
            case 13:
                t03 t03Var = (t03) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                ArrayList arrayList8 = t03Var.R1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int M = ul.M(13.0f) + ((ul.q.y - a.getCurrentActionBarHeight()) - ul.M(68.0f));
                    int M2 = ul.M(88.0f) + t03Var.c2;
                    arrayList7.add(yfc.F(0, M2));
                    int i10 = M - M2;
                    int size = arrayList8.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj3 = arrayList8.get(i11);
                        i11++;
                        for (TLRPC.TL_help_country tL_help_country : (List) t03Var.Q1.get((String) obj3)) {
                            if (TextUtils.isEmpty(t03Var.T1) || w9a.W0(tL_help_country, ul.K3(t03Var.T1).toLowerCase())) {
                                i10 -= ul.M(44.0f);
                                boolean containsKey = t03Var.a2.containsKey(tL_help_country.iso2);
                                int i12 = s03.b;
                                yfc L = yfc.L(s03.class);
                                L.m = tL_help_country.iso2;
                                L.H = tL_help_country;
                                L.e = containsKey;
                                arrayList7.add(L);
                            }
                        }
                    }
                    arrayList7.add(yfc.F(1, Math.max(0, i10)));
                    break;
                }
                break;
            case 14:
                l33 l33Var = (l33) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                arrayList9.add(yfc.k(l33Var.O1));
                arrayList9.add(yfc.D(null));
                ArrayList arrayList10 = l33Var.R1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    arrayList9.add(yfc.v(fg6.M0(2131749236, null)));
                    while (b5 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(b5);
                        l.getClass();
                        TLRPC.User X12 = qh7.s1(l33Var.a).X1(l);
                        if (X12 == null) {
                            break;
                        } else {
                            int i13 = gaa.b;
                            yfc L2 = yfc.L(gaa.class);
                            L2.H = X12;
                            L2.M(l33Var.S1.contains(l));
                            arrayList9.add(L2);
                            b5++;
                        }
                    }
                    break;
                }
                break;
            case 15:
                a43 a43Var = (a43) this.b;
                ArrayList arrayList11 = (ArrayList) obj;
                u1 u1Var = a43Var.X1;
                u1 u1Var2 = u1Var;
                if (u1Var == null) {
                    Context context = a43Var.getContext();
                    nvb nvbVar = a43Var.H0;
                    u1 u1Var3 = new u1((byte) 6, context, false);
                    u1Var3.setOrientation(1);
                    g99 g99Var = new g99(context);
                    g99Var.setAutoRepeat(true);
                    g99Var.f(R.raw.utyan_streaming, yt7.w1, yt7.w1, null);
                    g99Var.d();
                    u1Var3.addView(g99Var, n0f.t(yt7.w1, yt7.w1, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(ul.o());
                    textView.setText(fg6.a0(null, null, 2131744033, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    qwb.X(textView, svb.G6, nvbVar);
                    u1Var3.addView(textView, n0f.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    qwb.X(textView2, svb.j5, nvbVar);
                    textView2.setText(fg6.a0(null, null, 2131742830, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var3.addView(textView2, n0f.t(-2, -2, 1, 28, 0, 28, 17));
                    a43Var.X1 = u1Var3;
                    u1Var2 = u1Var3;
                }
                arrayList11.add(yfc.k(u1Var2));
                arrayList11.add(yfc.D(null));
                arrayList11.add(yfc.v(fg6.M0(2131743025, null)));
                String str3 = a43Var.S1;
                String M07 = fg6.M0(2131743026, null);
                int i14 = z33.b;
                yfc L3 = yfc.L(z33.class);
                L3.m = str3;
                L3.o = M07;
                L3.j = false;
                L3.g = false;
                arrayList11.add(L3);
                SpannableStringBuilder spannableStringBuilder = a43Var.U1;
                String M08 = fg6.M0(2131743027, null);
                yfc L4 = yfc.L(z33.class);
                L4.m = spannableStringBuilder;
                L4.o = M08;
                L4.j = true;
                L4.g = false;
                arrayList11.add(L4);
                arrayList11.add(yfc.D(a43Var.W1 ? fg6.M0(a43Var.O1 ? 2131743022 : 2131743023, null) : null));
                break;
            case 16:
                v63 v63Var = (v63) this.b;
                TL_wallet.currencyRates currencyrates = (TL_wallet.currencyRates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    to9.s(tL_error2.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    break;
                } else {
                    Utilities.d.b(new u63(v63Var, currencyrates, b5));
                    break;
                }
            case 17:
                xl3 xl3Var = (xl3) this.b;
                xl3Var.R1 = (Long) obj;
                xl3Var.q5();
                break;
            case 18:
                ((Runnable) this.b).run();
                break;
            case 19:
                final pm3 pm3Var = (pm3) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                int i15 = pm3Var.Q;
                cm3 cm3Var = pm3Var.k0;
                om3 om3Var = pm3Var.T;
                ArrayList arrayList13 = pm3Var.W;
                boolean z6 = pm3Var.S;
                HashSet hashSet = new HashSet();
                if (TextUtils.isEmpty(pm3Var.h0)) {
                    ArrayList arrayList14 = yw6.d0(i15).m1;
                    ArrayList arrayList15 = new ArrayList();
                    if (arrayList14 != null) {
                        for (int i16 = 0; i16 < arrayList14.size(); i16++) {
                            TLRPC.User X13 = qh7.s1(i15).X1(Long.valueOf(ai3.n(((TLRPC.TL_topPeer) arrayList14.get(i16)).peer)));
                            if (X13 != null && X13.bot) {
                                arrayList15.add(X13);
                            }
                        }
                    }
                    pm3Var.a0 = arrayList12.size();
                    if (!arrayList15.isEmpty() && !z6) {
                        if (arrayList15.size() > 5) {
                            arrayList12.add(yfc.t(fg6.M0(2131745493, null), fg6.M0(pm3Var.X ? 2131745013 : 2131745012, null), new View.OnClickListener() { // from class: mm3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b12 = b4;
                                    pm3 pm3Var2 = pm3Var;
                                    switch (b12) {
                                        case 0:
                                            pm3Var2.Y = !pm3Var2.Y;
                                            pm3Var2.O(true);
                                            break;
                                        default:
                                            pm3Var2.X = !pm3Var2.X;
                                            pm3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        } else {
                            arrayList12.add(yfc.s(fg6.M0(2131745493, null)));
                        }
                        int i17 = 0;
                        for (int i18 = 5; i17 < arrayList15.size() && (i17 < i18 || pm3Var.X); i18 = 5) {
                            TLRPC.User user3 = (TLRPC.User) arrayList15.get(i17);
                            if (!hashSet.contains(Long.valueOf(user3.id))) {
                                hashSet.add(Long.valueOf(user3.id));
                                yfc x = yfc.x(user3);
                                x.r = true;
                                x.u = true;
                                x.I = cm3Var;
                                arrayList12.add(x);
                            }
                            i17++;
                        }
                    }
                    hashSet.clear();
                    pm3Var.b0 = arrayList12.size();
                    ArrayList arrayList16 = om3Var.h;
                    if (!arrayList16.isEmpty()) {
                        if (!z6) {
                            arrayList12.add(yfc.s(fg6.M0(2131745492, null)));
                        }
                        boolean z7 = false;
                        while (i3 < arrayList16.size()) {
                            TLRPC.User user4 = (TLRPC.User) arrayList16.get(i3);
                            if (!hashSet.contains(Long.valueOf(user4.id))) {
                                hashSet.add(Long.valueOf(user4.id));
                                yfc x2 = yfc.x(user4);
                                x2.r = true;
                                x2.s = true;
                                x2.u = true;
                                x2.I = cm3Var;
                                arrayList12.add(x2);
                                z7 = true;
                            }
                            i3++;
                            z7 = z7;
                        }
                        if (om3Var.c || !om3Var.e) {
                            arrayList12.add(yfc.p(29));
                            arrayList12.add(yfc.p(29));
                            arrayList12.add(yfc.p(29));
                        }
                        z = z7 ? 1 : 0;
                    } else if (om3Var.c || !om3Var.e) {
                        if (!z6) {
                            arrayList12.add(yfc.p(30));
                        }
                        arrayList12.add(yfc.p(29));
                        arrayList12.add(yfc.p(29));
                        arrayList12.add(yfc.p(29));
                        arrayList12.add(yfc.p(29));
                    }
                    if (z) {
                        arrayList12.add(yfc.D(pm3Var.Z));
                        break;
                    }
                } else {
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.addAll(pm3Var.U);
                    arrayList17.addAll(pm3Var.V);
                    if (!arrayList17.isEmpty()) {
                        if (arrayList17.size() <= 5 || arrayList13.isEmpty() || z6) {
                            arrayList12.add(yfc.s(fg6.M0(2131745495, null)));
                        } else {
                            arrayList12.add(yfc.t(fg6.M0(2131745495, null), fg6.M0(pm3Var.Y ? 2131745013 : 2131745012, null), new View.OnClickListener() { // from class: mm3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b12 = b5;
                                    pm3 pm3Var2 = pm3Var;
                                    switch (b12) {
                                        case 0:
                                            pm3Var2.Y = !pm3Var2.Y;
                                            pm3Var2.O(true);
                                            break;
                                        default:
                                            pm3Var2.X = !pm3Var2.X;
                                            pm3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        }
                        int size2 = arrayList17.size();
                        if (!pm3Var.Y && !arrayList13.isEmpty() && !z6) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i19 = 0; i19 < size2; i19++) {
                            yfc x3 = yfc.x((TLObject) arrayList17.get(i19));
                            x3.u = true;
                            x3.I = cm3Var;
                            arrayList12.add(x3);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z6) {
                        arrayList12.add(yfc.s(fg6.M0(2131745429, null)));
                        int size3 = arrayList13.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList13.get(i2);
                            i2++;
                            yfc yfcVar5 = new yfc(33);
                            yfcVar5.H = (k97) obj4;
                            arrayList12.add(yfcVar5);
                        }
                        if (pm3Var.e0) {
                            arrayList12.add(yfc.p(1));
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
                ry3 ry3Var = (ry3) this.b;
                String str4 = (String) obj;
                iz3 iz3Var = ry3Var.r;
                iz3Var.h1 = str4;
                iz3Var.i1 = ((Integer) obj2).intValue();
                ry3Var.c.G(str4);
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
                x7 x7Var = fragmentContextView.I;
                float floatValue = ((Float) obj).floatValue();
                x7Var.getClass();
                z8.o0(z9, (floatValue * 2.8f) + 0.2f);
                break;
        }
    }
}
