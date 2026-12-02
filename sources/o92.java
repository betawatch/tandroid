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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o92 implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o92(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void b(Object obj, Object obj2) {
        final e2a e2aVar = (e2a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = e2aVar.S;
        ArrayList arrayList3 = e2aVar.Y;
        int i = e2aVar.Q;
        final byte b = 0;
        int i2 = 0;
        final byte b2 = 1;
        if (TextUtils.isEmpty(e2aVar.e0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    arrayList.add(hdc.t(ue6.M0(2131745454, null), ue6.M0(e2aVar.X ? 2131745055 : 2131745054, null), new View.OnClickListener() { // from class: rl3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b;
                            e2a e2aVar2 = e2aVar;
                            switch (b3) {
                                case 0:
                                    e2aVar2.X = !e2aVar2.X;
                                    e2aVar2.O(true);
                                    if (e2aVar2.X) {
                                        gl.u1(e2aVar2.g0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                                default:
                                    e2aVar2.W = !e2aVar2.W;
                                    e2aVar2.O(true);
                                    if (e2aVar2.W) {
                                        gl.u1(e2aVar2.g0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                            }
                        }
                    }));
                } else {
                    arrayList.add(hdc.s(ue6.M0(2131745454, null)));
                }
                int size = arrayList3.size();
                if (!e2aVar.X) {
                    size = Math.min(5, size);
                }
                for (int i3 = 0; i3 < size; i3++) {
                    hdc x = hdc.x((TLObject) arrayList3.get(i3));
                    x.J = true;
                    arrayList.add(x);
                }
            }
            HashMap hashMap = fg7.s1(i).O4;
            hf7 hf7Var = hashMap == null ? null : (hf7) hashMap.get(0L);
            if (hf7Var == null) {
                arrayList.add(hdc.p(30));
                arrayList.add(hdc.p(29));
                arrayList.add(hdc.p(29));
                arrayList.add(hdc.p(29));
                arrayList.add(hdc.p(29));
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = hf7Var.b;
            int size2 = arrayList5.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj3 = arrayList5.get(i4);
                i4++;
                TLObject tLObject = (TLObject) obj3;
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(chat.id));
                    if (ae2.r0(chat) && (M0 == null || ae2.r0(M0))) {
                        arrayList4.add(chat);
                    }
                }
            }
            if (!arrayList4.isEmpty()) {
                arrayList.add(hdc.s(ue6.M0(2131745426, null)));
            }
            int size3 = arrayList4.size();
            while (i2 < size3) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                arrayList.add(hdc.x((TLRPC.Chat) obj4));
            }
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = e2aVar.T;
        int size4 = arrayList7.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj5 = arrayList7.get(i5);
            i5++;
            TLRPC.Chat chat2 = (TLRPC.Chat) obj5;
            TLRPC.Chat M02 = fg7.s1(i).M0(Long.valueOf(chat2.id));
            if (ae2.r0(chat2) && (M02 == null || ae2.r0(M02))) {
                arrayList6.add(chat2);
            }
        }
        ArrayList arrayList8 = e2aVar.U;
        int size5 = arrayList8.size();
        int i6 = 0;
        while (i6 < size5) {
            Object obj6 = arrayList8.get(i6);
            i6++;
            TLRPC.Chat chat3 = (TLRPC.Chat) obj6;
            TLRPC.Chat M03 = fg7.s1(i).M0(Long.valueOf(chat3.id));
            if (ae2.r0(chat3) && (M03 == null || ae2.r0(M03))) {
                arrayList6.add(chat3);
            }
        }
        ArrayList arrayList9 = e2aVar.V;
        int size6 = arrayList9.size();
        int i7 = 0;
        while (i7 < size6) {
            Object obj7 = arrayList9.get(i7);
            i7++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj7;
            TLRPC.Chat M04 = fg7.s1(i).M0(Long.valueOf(chat4.id));
            if (ae2.r0(chat4) && (M04 == null || ae2.r0(M04))) {
                arrayList6.add(chat4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() <= 5 || arrayList2.isEmpty()) {
                arrayList.add(hdc.s(ue6.M0(2131745529, null)));
            } else {
                arrayList.add(hdc.t(ue6.M0(2131745529, null), ue6.M0(e2aVar.W ? 2131745055 : 2131745054, null), new View.OnClickListener() { // from class: rl3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        e2a e2aVar2 = e2aVar;
                        switch (b3) {
                            case 0:
                                e2aVar2.X = !e2aVar2.X;
                                e2aVar2.O(true);
                                if (e2aVar2.X) {
                                    gl.u1(e2aVar2.g0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                            default:
                                e2aVar2.W = !e2aVar2.W;
                                e2aVar2.O(true);
                                if (e2aVar2.W) {
                                    gl.u1(e2aVar2.g0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                        }
                    }
                }));
            }
            int size7 = arrayList6.size();
            if (!e2aVar.W && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i8 = 0; i8 < size7; i8++) {
                arrayList.add(hdc.x((TLObject) arrayList6.get(i8)));
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.add(hdc.s(ue6.M0(2131745471, null)));
        int size8 = arrayList2.size();
        while (b < size8) {
            Object obj8 = arrayList2.get(b);
            hdc hdcVar = new hdc(33);
            hdcVar.H = (z77) obj8;
            arrayList.add(hdcVar);
            b++;
        }
        if (e2aVar.b0) {
            arrayList.add(hdc.p(1));
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) obj2;
        c2a c2aVar = (c2a) ((xm3) this.b);
        yk3 yk3Var = c2aVar.J0;
        gl.u1(yk3Var.getParentActivity().getCurrentFocus());
        hx5 L = hx5.L(yk3Var, (uz8) obj);
        if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info) || !TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
            hx5 M = L.M();
            byte b = 11;
            M.b(R.drawable.ic_ab_back, ue6.M0(2131753741, null), new jo1(L, b), false);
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
            L.b(R.drawable.msg_channel, ue6.M0(2131744892, null), new m10(L, M, b), false);
        }
        L.b(R.drawable.msg_info, ue6.M0(2131754939, null), new eu8((Object) c2aVar, (Object) yk3Var, (Object) c2aVar.K0, (Object) L, (byte) 14), false);
        L.b(R.drawable.msg_block2, ue6.M0(2131745948, null), new eu8((Object) c2aVar, (Object) yk3Var, (Object) tL_sponsoredPeer, (Object) L, (byte) 15), false);
        L.k();
        L.b(R.drawable.msg_cancel, ue6.M0(2131746034, null), new sr9((Object) c2aVar, (Object) yk3Var, (Object) L, (byte) 10), false);
        L.Y(ue6.a0 ? 3 : 5);
        L.j0 = true;
        L.t = false;
        L.c0();
    }

    private final void d(Object obj, Object obj2) {
        xx3 xx3Var = (xx3) this.b;
        String str = (String) obj;
        iy3 iy3Var = xx3Var.s;
        iy3Var.h1 = str;
        iy3Var.i1 = ((Integer) obj2).intValue();
        xx3Var.c.D(str);
    }

    private final void e(Object obj, Object obj2) {
        w34 w34Var = (w34) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        f34 f34Var = w34Var.S1;
        if (f34Var == null || !(f34Var.getDrawable() instanceof ks2)) {
            return;
        }
        ks2 ks2Var = (ks2) w34Var.S1.getDrawable();
        int intValue = num.intValue();
        int intValue2 = num2.intValue();
        ls2 ls2Var = ks2Var.c;
        if (ls2Var.a != intValue) {
            ls2 ls2Var2 = ks2Var.g;
            if (ls2Var2 != null) {
                ks2Var.c = ls2Var2;
                ls2Var = ls2Var2;
            }
            if (ls2Var.a != intValue) {
                ls2Var = new ls2(intValue, ls2Var.b ? 1 : 0);
            }
            ks2Var.g = ls2Var;
            lm lmVar = ks2Var.e;
            if (lmVar != null) {
                lmVar.e(true, 0.0f);
            }
        }
        ls2 ls2Var3 = ks2Var.d;
        if (ls2Var3.a != intValue2) {
            ls2 ls2Var4 = ks2Var.h;
            if (ls2Var4 != null) {
                ks2Var.d = ls2Var4;
                ls2Var3 = ls2Var4;
            }
            if (ls2Var3.a != intValue2) {
                ls2Var3 = new ls2(intValue2, ls2Var3.b ? 1 : 0);
            }
            ks2Var.h = ls2Var3;
            lm lmVar2 = ks2Var.f;
            if (lmVar2 != null) {
                lmVar2.e(true, 0.0f);
            }
        }
        ks2Var.invalidateSelf();
        String str = (String) w34Var.S1.getTag();
        if (num.intValue() == -1 && num2.intValue() == -1) {
            yw3.j.remove(str);
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(num.intValue() >= 0 ? (String) ms2.a.get(num.intValue()) : "");
            sb.append("\u200d");
            sb.append(num2.intValue() >= 0 ? (String) ms2.a.get(num2.intValue()) : "");
            yw3.j.put(str, sb.toString());
        }
        yw3.q();
    }

    private final void f(Object obj, Object obj2) {
        w24 w24Var = (w24) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = w24Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            p24 p24Var = (p24) obj3;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = p24Var.b;
            if (tL_messages_stickerSet != null) {
                boolean z = tL_messages_stickerSet.set.id == w24Var.d;
                int i2 = y24.b;
                hdc L = hdc.L(y24.class);
                long j = tL_messages_stickerSet.set.id;
                L.d = (int) ((j >>> 32) ^ j);
                L.C = j;
                L.H = tL_messages_stickerSet;
                L.e = z;
                arrayList.add(L);
            } else {
                TLRPC.StickerSetCovered stickerSetCovered = p24Var.a;
                if (stickerSetCovered != null) {
                    arrayList.add(y24.i(stickerSetCovered, p24Var, stickerSetCovered.set.id == w24Var.d));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        r34 r34Var = (r34) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = r34Var.F;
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
                boolean z = tL_messages_stickerSet.set.id == r34Var.d;
                int i2 = y24.b;
                hdc L = hdc.L(y24.class);
                long j = tL_messages_stickerSet.set.id;
                L.d = (int) ((j >>> 32) ^ j);
                L.C = j;
                L.H = tL_messages_stickerSet;
                L.e = z;
                arrayList.add(L);
            }
        }
        ArrayList arrayList3 = r34Var.K;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            p24 p24Var = (p24) obj4;
            TLRPC.StickerSet stickerSet = p24Var.c;
            if (longSparseIntArray.indexOfKey(stickerSet.id) < 0) {
                longSparseIntArray.append(stickerSet.id, 1);
                arrayList.add(y24.i(p24Var.a, p24Var, stickerSet.id == r34Var.d));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        p44 p44Var = (p44) this.b;
        ArrayList arrayList = (ArrayList) obj;
        String M0 = ue6.M0(2131743631, null);
        hdc hdcVar = new hdc(2);
        hdcVar.m = M0;
        hdcVar.k = R.raw.topics_top;
        arrayList.add(hdcVar);
        hdc i = hdc.i(1, ue6.M0(2131743634, null));
        i.M(p44Var.c);
        arrayList.add(i);
        if (p44Var.c) {
            arrayList.add(hdc.D(null));
            arrayList.add(hdc.v(ue6.M0(2131743630, null)));
            dl3 dl3Var = new dl3(p44Var, (byte) 7);
            int i2 = n44.b;
            hdc L = hdc.L(n44.class);
            L.d = 2;
            L.H = dl3Var;
            L.A = p44Var.e ? 2 : p44Var.d ? 0 : 1;
            arrayList.add(L);
            arrayList.add(hdc.D(ue6.M0(2131743629, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        wg5 wg5Var = (wg5) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(hdc.k(wg5Var.P1));
        arrayList.add(p84.i(ue6.M0(2131750824, null), ue6.M0(2131750825, null), R.drawable.msg_gift_premium));
        arrayList.add(p84.i(ue6.M0(2131750822, null), gl.E2(gl.O2(ue6.M0(2131750823, null), -1, 0, new zw3((Object) wg5Var, (byte) 14), null), true), R.drawable.msg_bot));
        arrayList.add(p84.i(ue6.M0(2131750820, null), ue6.M0(2131750821, null), R.drawable.menu_unlock));
        arrayList.add(p84.i(ue6.M0(2131750818, null), ue6.M0(2131750819, null), R.drawable.menu_feature_paid));
        arrayList.add(hdc.E(gl.M(68.0f)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ohc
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
                u92 u92Var = (u92) this.b;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = u92Var.G;
                bqb bqbVar = u92Var.e;
                if (bqbVar != null && u92Var.f != null) {
                    arrayList.add(hdc.j(1, bqbVar));
                    arrayList.add(hdc.l(2, u92Var.f));
                    int i4 = u92Var.Z;
                    if (i4 == 1 || i4 == 0 || u92Var.a) {
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            View view = (View) arrayList2.get(i5);
                            arrayList.add(((Boolean) u92Var.H.get(i5)).booleanValue() ? hdc.l(i5 + 100, view) : hdc.j(i5 + 100, view));
                        }
                        break;
                    }
                }
                break;
            case 1:
                ha2 ha2Var = (ha2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    p31.b0(ha2Var).g0(tL_error, false);
                }
                gl.C2(ha2Var.k0);
                gl.C2(ha2Var.h0);
                gl.C2(ha2Var.j0);
                break;
            case 2:
                dg2 dg2Var = (dg2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    dg2Var.getMessagesController().Y3(updates, false);
                    break;
                }
                break;
            case 3:
                gl.e3(new fg2((eh2) this.b, (byte) 1), 1000L);
                break;
            case 4:
                gh2 gh2Var = (gh2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                qec qecVar = (qec) obj2;
                qecVar.G = true;
                arrayList3.add(hdc.l(-5, gh2Var.R1));
                TL_account.TL_connectedBot tL_connectedBot = gh2Var.O1;
                if (tL_connectedBot != null) {
                    if (TLObject.hasFlag(tL_connectedBot.flags, 1) || TLObject.hasFlag(tL_connectedBot.flags, 2) || TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                        pp1.o(2131745274, null, arrayList3);
                        if (TLObject.hasFlag(tL_connectedBot.flags, 1)) {
                            arrayList3.add(hdc.f(ue6.M0(2131745271, null), tL_connectedBot.device, 1));
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                            i = 2;
                            arrayList3.add(hdc.f(ue6.M0(2131745270, null), tL_connectedBot.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, i)) {
                            arrayList3.add(hdc.f(ue6.M0(2131745272, null), ue6.x(tL_connectedBot.date, false), 3));
                        }
                        arrayList3.add(hdc.D(null));
                    }
                    qecVar.V();
                    arrayList3.add(hdc.v(ue6.M0(2131752792, null)));
                    hdc y = hdc.y(-1, ue6.M0(2131752754, null));
                    y.M(gh2Var.W1);
                    arrayList3.add(y);
                    int i6 = gh2.b2;
                    hdc y2 = hdc.y(-2, ue6.M0(2131752749, null));
                    y2.M(!gh2Var.W1);
                    arrayList3.add(y2);
                    qecVar.U();
                    arrayList3.add(hdc.D(null));
                    g51 g51Var = gh2Var.Q1;
                    if (g51Var != null) {
                        g51Var.a(arrayList3, qecVar, true);
                    }
                    arrayList3.add(hdc.D(ue6.M0(2131752791, null)));
                    break;
                }
                break;
            case 5:
                final oh2 oh2Var = (oh2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                qec qecVar2 = (qec) obj2;
                LongSparseArray longSparseArray = oh2Var.O;
                String M0 = ue6.M0(2131752756, null);
                String M02 = ue6.M0(2131752755, null);
                hdc hdcVar = new hdc(2);
                hdcVar.m = M0;
                hdcVar.p = M02;
                hdcVar.n = "tg_superplaceholders_android_2";
                hdcVar.o = "🤖🏝️";
                hdcVar.A = or7.E1;
                arrayList4.add(hdcVar);
                if (oh2Var.N != null) {
                    qecVar2.V();
                    long j = oh2Var.N.id;
                    hdc hdcVar2 = new hdc(13);
                    hdcVar2.y = j;
                    hdcVar2.M(true);
                    hdcVar2.E = new View.OnClickListener() { // from class: kh2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b6 = b5;
                            oh2 oh2Var2 = oh2Var;
                            switch (b6) {
                                case 0:
                                    oh2Var2.N = null;
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.a0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights = oh2Var2.K;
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
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.a0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights2 = oh2Var2.K;
                                    if (!tL_businessBotRights2.edit_name || !tL_businessBotRights2.edit_bio || !tL_businessBotRights2.edit_profile_photo || !tL_businessBotRights2.edit_username) {
                                        oh2Var2.Z(-14, true, new ih2(oh2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights2.edit_username = false;
                                        tL_businessBotRights2.edit_profile_photo = false;
                                        tL_businessBotRights2.edit_bio = false;
                                        tL_businessBotRights2.edit_name = false;
                                        oh2Var2.c.g3.O(true);
                                        oh2Var2.a0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = oh2Var2.K;
                                    if (!tL_businessBotRights3.view_gifts || !tL_businessBotRights3.sell_gifts || !tL_businessBotRights3.change_gift_settings || !tL_businessBotRights3.transfer_and_upgrade_gifts || !tL_businessBotRights3.transfer_stars) {
                                        oh2Var2.Z(-17, true, new ih2(oh2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights3.transfer_stars = false;
                                        tL_businessBotRights3.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights3.change_gift_settings = false;
                                        tL_businessBotRights3.sell_gifts = false;
                                        tL_businessBotRights3.view_gifts = false;
                                        oh2Var2.c.g3.O(true);
                                        oh2Var2.a0(true);
                                        break;
                                    }
                                default:
                                    oh2Var2.K.manage_stories = !r4.manage_stories;
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.a0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(hdcVar2);
                    qecVar2.U();
                    b = 1;
                } else {
                    qecVar2.V();
                    arrayList4.add(hdc.k(oh2Var.e));
                    longSparseArray.clear();
                    int i7 = 0;
                    byte b6 = 0;
                    while (i7 < oh2Var.d.d.size()) {
                        TLObject tLObject = (TLObject) oh2Var.d.d.get(i7);
                        if (tLObject instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) tLObject;
                            if (user.bot) {
                                byte b7 = b4;
                                long j2 = user.id;
                                b3 = b7;
                                String str = oh2Var.E;
                                hdc hdcVar3 = new hdc(13);
                                hdcVar3.y = j2;
                                hdcVar3.o = str;
                                arrayList4.add(hdcVar3);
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
                    for (int i8 = 0; i8 < oh2Var.d.e.size(); i8++) {
                        TLObject tLObject2 = (TLObject) oh2Var.d.e.get(i8);
                        if (tLObject2 instanceof TLRPC.User) {
                            TLRPC.User user2 = (TLRPC.User) tLObject2;
                            if (user2.bot) {
                                long j3 = user2.id;
                                String str2 = oh2Var.E;
                                hdc hdcVar4 = new hdc(13);
                                hdcVar4.y = j3;
                                hdcVar4.o = str2;
                                arrayList4.add(hdcVar4);
                                longSparseArray.put(user2.id, user2);
                                b6 = b;
                            }
                        }
                    }
                    if (longSparseArray.size() > 0 || !(!TextUtils.isEmpty(oh2Var.f.getText().toString()) || oh2Var.d.e() || oh2Var.y)) {
                        b2 = b6;
                    } else {
                        arrayList4.add(hdc.k(oh2Var.n));
                        b2 = b;
                    }
                    oh2Var.h.setVisibility(b2 != 0 ? 0 : 8);
                    qecVar2.U();
                }
                arrayList4.add(hdc.D(ue6.M0(2131752788, null)));
                qecVar2.V();
                hdc v = hdc.v(ue6.M0(2131752792, null));
                v.g = oh2Var.N != null ? b : 0;
                arrayList4.add(v);
                hdc y3 = hdc.y(-1, ue6.M0(2131752754, null));
                y3.M(oh2Var.J);
                y3.g = oh2Var.N != null ? b : 0;
                arrayList4.add(y3);
                hdc y4 = hdc.y(-2, ue6.M0(2131752749, null));
                y4.M(!oh2Var.J);
                y4.g = oh2Var.N != null ? b : 0;
                arrayList4.add(y4);
                qecVar2.U();
                arrayList4.add(hdc.D(null));
                oh2Var.w.a(arrayList4, qecVar2, oh2Var.N != null ? b : 0);
                arrayList4.add(hdc.D(ue6.M0(2131752791, null)));
                if (oh2Var.N != null) {
                    qecVar2.V();
                    arrayList4.add(hdc.v(ue6.M0(2131752781, null)));
                    String M03 = ue6.M0(2131752768, null);
                    StringBuilder sb = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights = oh2Var.K;
                    sb.append((tL_businessBotRights.reply ? 1 : 0) + 1 + (tL_businessBotRights.read_messages ? 1 : 0) + (tL_businessBotRights.delete_sent_messages ? 1 : 0) + (tL_businessBotRights.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    hdc o = hdc.o(-4, M03, sb.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights2 = oh2Var.K;
                    o.M((tL_businessBotRights2.reply && tL_businessBotRights2.read_messages && tL_businessBotRights2.delete_received_messages && tL_businessBotRights2.delete_sent_messages) ? b : 0);
                    o.f = !oh2Var.Q;
                    boolean z2 = b;
                    final byte b8 = z2 ? (byte) 1 : (byte) 0;
                    o.E = new View.OnClickListener() { // from class: kh2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b8;
                            oh2 oh2Var2 = oh2Var;
                            switch (b62) {
                                case 0:
                                    oh2Var2.N = null;
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.a0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = oh2Var2.K;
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
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.a0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = oh2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        oh2Var2.Z(-14, true, new ih2(oh2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        oh2Var2.c.g3.O(true);
                                        oh2Var2.a0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = oh2Var2.K;
                                    if (!tL_businessBotRights32.view_gifts || !tL_businessBotRights32.sell_gifts || !tL_businessBotRights32.change_gift_settings || !tL_businessBotRights32.transfer_and_upgrade_gifts || !tL_businessBotRights32.transfer_stars) {
                                        oh2Var2.Z(-17, true, new ih2(oh2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights32.transfer_stars = false;
                                        tL_businessBotRights32.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights32.change_gift_settings = false;
                                        tL_businessBotRights32.sell_gifts = false;
                                        tL_businessBotRights32.view_gifts = false;
                                        oh2Var2.c.g3.O(true);
                                        oh2Var2.a0(true);
                                        break;
                                    }
                                default:
                                    oh2Var2.K.manage_stories = !r4.manage_stories;
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.a0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o);
                    if (oh2Var.Q) {
                        hdc A = hdc.A(-5, ue6.M0(2131752770, null));
                        A.M(z2);
                        A.g = false;
                        A.i = z2 ? 1 : 0;
                        arrayList4.add(A);
                        hdc A2 = hdc.A(-6, ue6.M0(2131752769, null));
                        A2.M(oh2Var.K.reply);
                        A2.i = z2 ? 1 : 0;
                        arrayList4.add(A2);
                        hdc A3 = hdc.A(-7, ue6.M0(2131752771, null));
                        A3.M(oh2Var.K.read_messages);
                        A3.i = z2 ? 1 : 0;
                        arrayList4.add(A3);
                        hdc A4 = hdc.A(-8, ue6.M0(2131752772, null));
                        A4.M(oh2Var.K.delete_sent_messages);
                        A4.i = z2 ? 1 : 0;
                        arrayList4.add(A4);
                        hdc A5 = hdc.A(-9, ue6.M0(2131752773, null));
                        A5.M(oh2Var.K.delete_received_messages);
                        A5.i = z2 ? 1 : 0;
                        arrayList4.add(A5);
                    }
                    String M04 = ue6.M0(2131752764, null);
                    StringBuilder sb2 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights3 = oh2Var.K;
                    sb2.append((tL_businessBotRights3.edit_name ? 1 : 0) + (tL_businessBotRights3.edit_bio ? 1 : 0) + (tL_businessBotRights3.edit_profile_photo ? 1 : 0) + (tL_businessBotRights3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    hdc o2 = hdc.o(-10, M04, sb2.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights4 = oh2Var.K;
                    o2.M(tL_businessBotRights4.edit_name && tL_businessBotRights4.edit_bio && tL_businessBotRights4.edit_profile_photo && tL_businessBotRights4.edit_username);
                    o2.f = !oh2Var.R;
                    final byte b9 = 2;
                    o2.E = new View.OnClickListener() { // from class: kh2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b9;
                            oh2 oh2Var2 = oh2Var;
                            switch (b62) {
                                case 0:
                                    oh2Var2.N = null;
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.a0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = oh2Var2.K;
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
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.a0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = oh2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        oh2Var2.Z(-14, true, new ih2(oh2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        oh2Var2.c.g3.O(true);
                                        oh2Var2.a0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = oh2Var2.K;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        oh2Var2.Z(-17, true, new ih2(oh2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        oh2Var2.c.g3.O(true);
                                        oh2Var2.a0(true);
                                        break;
                                    }
                                default:
                                    oh2Var2.K.manage_stories = !r4.manage_stories;
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.a0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o2);
                    if (oh2Var.R) {
                        hdc A6 = hdc.A(-11, ue6.M0(2131752766, null));
                        A6.M(oh2Var.K.edit_name);
                        A6.i = 1;
                        arrayList4.add(A6);
                        hdc A7 = hdc.A(-12, ue6.M0(2131752767, null));
                        A7.M(oh2Var.K.edit_bio);
                        A7.i = 1;
                        arrayList4.add(A7);
                        hdc A8 = hdc.A(-13, ue6.M0(2131752765, null));
                        A8.M(oh2Var.K.edit_profile_photo);
                        A8.i = 1;
                        arrayList4.add(A8);
                        hdc A9 = hdc.A(-14, ue6.M0(2131752763, null));
                        A9.M(oh2Var.K.edit_username);
                        A9.i = 1;
                        arrayList4.add(A9);
                    }
                    String M05 = ue6.M0(2131752780, null);
                    StringBuilder sb3 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights5 = oh2Var.K;
                    sb3.append((tL_businessBotRights5.view_gifts ? 1 : 0) + (tL_businessBotRights5.sell_gifts ? 1 : 0) + (tL_businessBotRights5.change_gift_settings ? 1 : 0) + (tL_businessBotRights5.transfer_and_upgrade_gifts ? 1 : 0) + (tL_businessBotRights5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    hdc o3 = hdc.o(-15, M05, sb3.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights6 = oh2Var.K;
                    o3.M(tL_businessBotRights6.view_gifts && tL_businessBotRights6.sell_gifts && tL_businessBotRights6.change_gift_settings && tL_businessBotRights6.transfer_and_upgrade_gifts && tL_businessBotRights6.transfer_stars);
                    o3.f = !oh2Var.S;
                    final byte b10 = 3;
                    o3.E = new View.OnClickListener() { // from class: kh2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b10;
                            oh2 oh2Var2 = oh2Var;
                            switch (b62) {
                                case 0:
                                    oh2Var2.N = null;
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.a0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = oh2Var2.K;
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
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.a0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = oh2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        oh2Var2.Z(-14, true, new ih2(oh2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        oh2Var2.c.g3.O(true);
                                        oh2Var2.a0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = oh2Var2.K;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        oh2Var2.Z(-17, true, new ih2(oh2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        oh2Var2.c.g3.O(true);
                                        oh2Var2.a0(true);
                                        break;
                                    }
                                default:
                                    oh2Var2.K.manage_stories = !r4.manage_stories;
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.a0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o3);
                    if (oh2Var.S) {
                        hdc A10 = hdc.A(-16, ue6.M0(2131752775, null));
                        A10.M(oh2Var.K.view_gifts);
                        A10.i = 1;
                        arrayList4.add(A10);
                        hdc A11 = hdc.A(-17, ue6.M0(2131752779, null));
                        A11.M(oh2Var.K.sell_gifts);
                        A11.i = 1;
                        arrayList4.add(A11);
                        hdc A12 = hdc.A(-18, ue6.M0(2131752778, null));
                        A12.M(oh2Var.K.change_gift_settings);
                        A12.i = 1;
                        arrayList4.add(A12);
                        hdc A13 = hdc.A(-19, ue6.M0(2131752777, null));
                        A13.M(oh2Var.K.transfer_and_upgrade_gifts);
                        A13.i = 1;
                        arrayList4.add(A13);
                        hdc A14 = hdc.A(-20, ue6.M0(2131752776, null));
                        A14.M(oh2Var.K.transfer_stars);
                        A14.i = 1;
                        arrayList4.add(A14);
                    }
                    hdc o4 = hdc.o(-21, ue6.M0(2131752762, null), "");
                    o4.M(oh2Var.K.manage_stories);
                    final byte b11 = 4;
                    o4.E = new View.OnClickListener() { // from class: kh2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b11;
                            oh2 oh2Var2 = oh2Var;
                            switch (b62) {
                                case 0:
                                    oh2Var2.N = null;
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.a0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = oh2Var2.K;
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
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.a0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = oh2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        oh2Var2.Z(-14, true, new ih2(oh2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        oh2Var2.c.g3.O(true);
                                        oh2Var2.a0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = oh2Var2.K;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        oh2Var2.Z(-17, true, new ih2(oh2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        oh2Var2.c.g3.O(true);
                                        oh2Var2.a0(true);
                                        break;
                                    }
                                default:
                                    oh2Var2.K.manage_stories = !r4.manage_stories;
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.a0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o4);
                    qecVar2.U();
                    arrayList4.add(hdc.C(-4, null));
                    arrayList4.add(hdc.C(-5, null));
                    arrayList4.add(hdc.C(-6, null));
                    arrayList4.add(hdc.C(-7, null));
                    break;
                }
                break;
            case 6:
                ((zo4) this.b).c0(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                break;
            case 7:
                mo2 mo2Var = (mo2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                arrayList5.add(hdc.F(0, gl.M(12.0f)));
                arrayList5.add(hdc.j(1, mo2Var.Q1));
                arrayList5.add(hdc.F(2, gl.M(12.0f)));
                arrayList5.add(hdc.u(3, ue6.M0(2131751904, null)));
                mo2Var.T1 = arrayList5.size();
                String M06 = ue6.M0(2131751903, null);
                boolean z3 = mo2Var.S1;
                hdc z4 = hdc.z(or7.g2, M06, ue6.M0(z3 ? 2131751902 : 2131751901, null));
                z4.M(!mo2Var.P1);
                arrayList5.add(z4);
                hdc z5 = hdc.z(or7.f2, ue6.M0(2131751907, null), ue6.M0(z3 ? 2131751906 : 2131751905, null));
                z5.M(mo2Var.P1);
                arrayList5.add(z5);
                arrayList5.add(hdc.C(6, ue6.M0(2131751908, null)));
                break;
            case 8:
                ((ArrayList) obj).add(hdc.j(0, ((bp2) this.b).O1));
                break;
            case 9:
                ((lp2) this.b).w.c((ArrayList) obj);
                break;
            case 10:
                fv2 fv2Var = (fv2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                TLRPC.User X1 = fv2Var.getMessagesController().X1(Long.valueOf(fv2Var.I));
                arrayList6.add(hdc.k(fv2Var.W));
                arrayList6.add(hdc.k(fv2Var.b));
                arrayList6.add(hdc.k(fv2Var.c));
                if (TextUtils.isEmpty(fv2Var.b0())) {
                    arrayList6.add(hdc.D(gl.H2(gl.T2(ue6.M0(2131748152, null)), rgc.k(X1, true), "%1$s")));
                } else if (fv2Var.L) {
                    arrayList6.add(hdc.D(gl.T2(ue6.a0("MobileVisibleInfo", null, 2131748151, rgc.k(X1, true)))));
                } else {
                    arrayList6.add(hdc.D(null));
                }
                if (fv2Var.J && fv2Var.L) {
                    hdc i9 = hdc.i(2, ue6.M0(2131754440, null));
                    i9.M(fv2Var.Y);
                    arrayList6.add(i9);
                    arrayList6.add(hdc.D(ue6.a0(null, null, 2131754439, rgc.k(X1, true))));
                }
                arrayList6.add(hdc.k(fv2Var.d));
                arrayList6.add(hdc.D(ue6.M0(2131754387, null)));
                if (!fv2Var.J) {
                    TLRPC.UserFull Y1 = fv2Var.getMessagesController().Y1(fv2Var.I);
                    if (Y1 != null && Y1.birthday == null) {
                        arrayList6.add(hdc.k(fv2Var.G));
                    }
                    arrayList6.add(hdc.k(fv2Var.y));
                    arrayList6.add(hdc.k(fv2Var.E));
                    if (X1 != null && (userProfilePhoto = X1.photo) != null && userProfilePhoto.personal) {
                        arrayList6.add(hdc.k(fv2Var.F));
                    }
                    arrayList6.add(hdc.D(null));
                    hdc e = hdc.e(1, ue6.M0(2131751509, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(hdc.D(null));
                if (fv2Var.Z) {
                    gl.d3(new vu2(fv2Var, X1, b5));
                    fv2Var.Z = false;
                    gl.e3(new tu2(fv2Var, b4), 200L);
                    break;
                }
                break;
            case 11:
                ((vx2) this.b).f((Bitmap) obj, (Bitmap) obj2);
                break;
            case 12:
                rx2 rx2Var = (rx2) this.b;
                CharSequence charSequence = (CharSequence) obj;
                vhc vhcVar = (vhc) obj2;
                vx2 vx2Var = rx2Var.a;
                tx2 tx2Var = vx2Var.l;
                if (tx2Var != null) {
                    tx2Var.E(charSequence, TextUtils.join("", vx2Var.o), vhcVar != null ? new gy1((Object) rx2Var, (Object) vhcVar, (byte) 12) : null);
                    if (vhcVar == null) {
                        vx2Var.d();
                        break;
                    }
                }
                break;
            case 13:
                vz2 vz2Var = (vz2) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                ArrayList arrayList8 = vz2Var.R1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int M = gl.M(13.0f) + ((gl.q.y - a.getCurrentActionBarHeight()) - gl.M(68.0f));
                    int M2 = gl.M(88.0f) + vz2Var.c2;
                    arrayList7.add(hdc.F(0, M2));
                    int i10 = M - M2;
                    int size = arrayList8.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj3 = arrayList8.get(i11);
                        i11++;
                        for (TLRPC.TL_help_country tL_help_country : (List) vz2Var.Q1.get((String) obj3)) {
                            if (TextUtils.isEmpty(vz2Var.T1) || p7a.W0(tL_help_country, gl.J3(vz2Var.T1).toLowerCase())) {
                                i10 -= gl.M(44.0f);
                                boolean containsKey = vz2Var.a2.containsKey(tL_help_country.iso2);
                                int i12 = uz2.b;
                                hdc L = hdc.L(uz2.class);
                                L.m = tL_help_country.iso2;
                                L.H = tL_help_country;
                                L.e = containsKey;
                                arrayList7.add(L);
                            }
                        }
                    }
                    arrayList7.add(hdc.F(1, Math.max(0, i10)));
                    break;
                }
                break;
            case 14:
                n23 n23Var = (n23) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                arrayList9.add(hdc.k(n23Var.O1));
                arrayList9.add(hdc.D(null));
                ArrayList arrayList10 = n23Var.R1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    pp1.o(2131749235, null, arrayList9);
                    while (b5 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(b5);
                        l.getClass();
                        TLRPC.User X12 = fg7.s1(n23Var.a).X1(l);
                        if (X12 == null) {
                            break;
                        } else {
                            int i13 = z7a.b;
                            hdc L2 = hdc.L(z7a.class);
                            L2.H = X12;
                            L2.M(n23Var.S1.contains(l));
                            arrayList9.add(L2);
                            b5++;
                        }
                    }
                    break;
                }
                break;
            case 15:
                c33 c33Var = (c33) this.b;
                ArrayList arrayList11 = (ArrayList) obj;
                u1 u1Var = c33Var.X1;
                u1 u1Var2 = u1Var;
                if (u1Var == null) {
                    Context context = c33Var.getContext();
                    atb atbVar = c33Var.H0;
                    u1 u1Var3 = new u1((byte) 6, context, false);
                    u1Var3.setOrientation(1);
                    w69 w69Var = new w69(context);
                    w69Var.setAutoRepeat(true);
                    w69Var.f(R.raw.utyan_streaming, or7.w1, or7.w1, null);
                    w69Var.d();
                    u1Var3.addView(w69Var, vxe.t(or7.w1, or7.w1, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(gl.o());
                    textView.setText(ue6.a0(null, null, 2131744078, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    cub.X(textView, etb.G6, atbVar);
                    u1Var3.addView(textView, vxe.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    cub.X(textView2, etb.j5, atbVar);
                    textView2.setText(ue6.a0(null, null, 2131742875, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var3.addView(textView2, vxe.t(-2, -2, 1, 28, 0, 28, 17));
                    c33Var.X1 = u1Var3;
                    u1Var2 = u1Var3;
                }
                arrayList11.add(hdc.k(u1Var2));
                arrayList11.add(hdc.D(null));
                arrayList11.add(hdc.v(ue6.M0(2131743070, null)));
                String str3 = c33Var.S1;
                String M07 = ue6.M0(2131743071, null);
                int i14 = b33.b;
                hdc L3 = hdc.L(b33.class);
                L3.m = str3;
                L3.o = M07;
                L3.j = false;
                L3.g = false;
                arrayList11.add(L3);
                SpannableStringBuilder spannableStringBuilder = c33Var.U1;
                String M08 = ue6.M0(2131743072, null);
                hdc L4 = hdc.L(b33.class);
                L4.m = spannableStringBuilder;
                L4.o = M08;
                L4.j = true;
                L4.g = false;
                arrayList11.add(L4);
                arrayList11.add(hdc.D(c33Var.W1 ? ue6.M0(c33Var.O1 ? 2131743067 : 2131743068, null) : null));
                break;
            case 16:
                y53 y53Var = (y53) this.b;
                TL_wallet.currencyRates currencyrates = (TL_wallet.currencyRates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    nm9.r(tL_error2.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    break;
                } else {
                    Utilities.d.c(new x53(y53Var, currencyrates, b5));
                    break;
                }
            case 17:
                yk3 yk3Var = (yk3) this.b;
                yk3Var.R1 = (Long) obj;
                yk3Var.q5();
                break;
            case 18:
                ((Runnable) this.b).run();
                break;
            case 19:
                final ql3 ql3Var = (ql3) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                int i15 = ql3Var.Q;
                dl3 dl3Var = ql3Var.k0;
                pl3 pl3Var = ql3Var.T;
                ArrayList arrayList13 = ql3Var.W;
                boolean z6 = ql3Var.S;
                HashSet hashSet = new HashSet();
                if (TextUtils.isEmpty(ql3Var.h0)) {
                    ArrayList arrayList14 = nv6.d0(i15).m1;
                    ArrayList arrayList15 = new ArrayList();
                    if (arrayList14 != null) {
                        for (int i16 = 0; i16 < arrayList14.size(); i16++) {
                            TLRPC.User X13 = fg7.s1(i15).X1(Long.valueOf(bh3.n(((TLRPC.TL_topPeer) arrayList14.get(i16)).peer)));
                            if (X13 != null && X13.bot) {
                                arrayList15.add(X13);
                            }
                        }
                    }
                    ql3Var.a0 = arrayList12.size();
                    if (!arrayList15.isEmpty() && !z6) {
                        if (arrayList15.size() > 5) {
                            arrayList12.add(hdc.t(ue6.M0(2131745535, null), ue6.M0(ql3Var.X ? 2131745055 : 2131745054, null), new View.OnClickListener() { // from class: nl3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b12 = b4;
                                    ql3 ql3Var2 = ql3Var;
                                    switch (b12) {
                                        case 0:
                                            ql3Var2.Y = !ql3Var2.Y;
                                            ql3Var2.O(true);
                                            break;
                                        default:
                                            ql3Var2.X = !ql3Var2.X;
                                            ql3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        } else {
                            arrayList12.add(hdc.s(ue6.M0(2131745535, null)));
                        }
                        int i17 = 0;
                        for (int i18 = 5; i17 < arrayList15.size() && (i17 < i18 || ql3Var.X); i18 = 5) {
                            TLRPC.User user3 = (TLRPC.User) arrayList15.get(i17);
                            if (!hashSet.contains(Long.valueOf(user3.id))) {
                                hashSet.add(Long.valueOf(user3.id));
                                hdc x = hdc.x(user3);
                                x.r = true;
                                x.u = true;
                                x.I = dl3Var;
                                arrayList12.add(x);
                            }
                            i17++;
                        }
                    }
                    hashSet.clear();
                    ql3Var.b0 = arrayList12.size();
                    ArrayList arrayList16 = pl3Var.h;
                    if (!arrayList16.isEmpty()) {
                        if (!z6) {
                            arrayList12.add(hdc.s(ue6.M0(2131745534, null)));
                        }
                        boolean z7 = false;
                        while (i3 < arrayList16.size()) {
                            TLRPC.User user4 = (TLRPC.User) arrayList16.get(i3);
                            if (!hashSet.contains(Long.valueOf(user4.id))) {
                                hashSet.add(Long.valueOf(user4.id));
                                hdc x2 = hdc.x(user4);
                                x2.r = true;
                                x2.s = true;
                                x2.u = true;
                                x2.I = dl3Var;
                                arrayList12.add(x2);
                                z7 = true;
                            }
                            i3++;
                            z7 = z7;
                        }
                        if (pl3Var.c || !pl3Var.e) {
                            arrayList12.add(hdc.p(29));
                            arrayList12.add(hdc.p(29));
                            arrayList12.add(hdc.p(29));
                        }
                        z = z7 ? 1 : 0;
                    } else if (pl3Var.c || !pl3Var.e) {
                        if (!z6) {
                            arrayList12.add(hdc.p(30));
                        }
                        arrayList12.add(hdc.p(29));
                        arrayList12.add(hdc.p(29));
                        arrayList12.add(hdc.p(29));
                        arrayList12.add(hdc.p(29));
                    }
                    if (z) {
                        arrayList12.add(hdc.D(ql3Var.Z));
                        break;
                    }
                } else {
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.addAll(ql3Var.U);
                    arrayList17.addAll(ql3Var.V);
                    if (!arrayList17.isEmpty()) {
                        if (arrayList17.size() <= 5 || arrayList13.isEmpty() || z6) {
                            arrayList12.add(hdc.s(ue6.M0(2131745537, null)));
                        } else {
                            arrayList12.add(hdc.t(ue6.M0(2131745537, null), ue6.M0(ql3Var.Y ? 2131745055 : 2131745054, null), new View.OnClickListener() { // from class: nl3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b12 = b5;
                                    ql3 ql3Var2 = ql3Var;
                                    switch (b12) {
                                        case 0:
                                            ql3Var2.Y = !ql3Var2.Y;
                                            ql3Var2.O(true);
                                            break;
                                        default:
                                            ql3Var2.X = !ql3Var2.X;
                                            ql3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        }
                        int size2 = arrayList17.size();
                        if (!ql3Var.Y && !arrayList13.isEmpty() && !z6) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i19 = 0; i19 < size2; i19++) {
                            hdc x3 = hdc.x((TLObject) arrayList17.get(i19));
                            x3.u = true;
                            x3.I = dl3Var;
                            arrayList12.add(x3);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z6) {
                        arrayList12.add(hdc.s(ue6.M0(2131745471, null)));
                        int size3 = arrayList13.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList13.get(i2);
                            i2++;
                            hdc hdcVar5 = new hdc(33);
                            hdcVar5.H = (z77) obj4;
                            arrayList12.add(hdcVar5);
                        }
                        if (ql3Var.e0) {
                            arrayList12.add(hdc.p(1));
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
                rx3 rx3Var = (rx3) this.b;
                String str4 = (String) obj;
                iy3 iy3Var = rx3Var.r;
                iy3Var.h1 = str4;
                iy3Var.i1 = ((Integer) obj2).intValue();
                rx3Var.c.G(str4);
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
