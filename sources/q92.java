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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q92 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q92(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void b(Object obj, Object obj2) {
        final c0a c0aVar = (c0a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = c0aVar.S;
        ArrayList arrayList3 = c0aVar.Y;
        int i = c0aVar.Q;
        final byte b = 0;
        int i2 = 0;
        final byte b2 = 1;
        if (TextUtils.isEmpty(c0aVar.e0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    arrayList.add(ebc.s(nd6.M0(2131745435, null), nd6.M0(c0aVar.X ? 2131745036 : 2131745035, null), new View.OnClickListener() { // from class: ul3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b;
                            c0a c0aVar2 = c0aVar;
                            switch (b3) {
                                case 0:
                                    c0aVar2.X = !c0aVar2.X;
                                    c0aVar2.O(true);
                                    if (c0aVar2.X) {
                                        hm.t1(c0aVar2.g0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                                default:
                                    c0aVar2.W = !c0aVar2.W;
                                    c0aVar2.O(true);
                                    if (c0aVar2.W) {
                                        hm.t1(c0aVar2.g0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                            }
                        }
                    }));
                } else {
                    arrayList.add(ebc.r(nd6.M0(2131745435, null)));
                }
                int size = arrayList3.size();
                if (!c0aVar.X) {
                    size = Math.min(5, size);
                }
                for (int i3 = 0; i3 < size; i3++) {
                    ebc w = ebc.w((TLObject) arrayList3.get(i3));
                    w.J = true;
                    arrayList.add(w);
                }
            }
            HashMap hashMap = ye7.t1(i).P4;
            ae7 ae7Var = hashMap == null ? null : (ae7) hashMap.get(0L);
            if (ae7Var == null) {
                arrayList.add(ebc.p(30));
                arrayList.add(ebc.p(29));
                arrayList.add(ebc.p(29));
                arrayList.add(ebc.p(29));
                arrayList.add(ebc.p(29));
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = ae7Var.b;
            int size2 = arrayList5.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj3 = arrayList5.get(i4);
                i4++;
                TLObject tLObject = (TLObject) obj3;
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(chat.id));
                    if (de2.r0(chat) && (N0 == null || de2.r0(N0))) {
                        arrayList4.add(chat);
                    }
                }
            }
            if (!arrayList4.isEmpty()) {
                arrayList.add(ebc.r(nd6.M0(2131745407, null)));
            }
            int size3 = arrayList4.size();
            while (i2 < size3) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                arrayList.add(ebc.w((TLRPC.Chat) obj4));
            }
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = c0aVar.T;
        int size4 = arrayList7.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj5 = arrayList7.get(i5);
            i5++;
            TLRPC.Chat chat2 = (TLRPC.Chat) obj5;
            TLRPC.Chat N02 = ye7.t1(i).N0(Long.valueOf(chat2.id));
            if (de2.r0(chat2) && (N02 == null || de2.r0(N02))) {
                arrayList6.add(chat2);
            }
        }
        ArrayList arrayList8 = c0aVar.U;
        int size5 = arrayList8.size();
        int i6 = 0;
        while (i6 < size5) {
            Object obj6 = arrayList8.get(i6);
            i6++;
            TLRPC.Chat chat3 = (TLRPC.Chat) obj6;
            TLRPC.Chat N03 = ye7.t1(i).N0(Long.valueOf(chat3.id));
            if (de2.r0(chat3) && (N03 == null || de2.r0(N03))) {
                arrayList6.add(chat3);
            }
        }
        ArrayList arrayList9 = c0aVar.V;
        int size6 = arrayList9.size();
        int i7 = 0;
        while (i7 < size6) {
            Object obj7 = arrayList9.get(i7);
            i7++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj7;
            TLRPC.Chat N04 = ye7.t1(i).N0(Long.valueOf(chat4.id));
            if (de2.r0(chat4) && (N04 == null || de2.r0(N04))) {
                arrayList6.add(chat4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() <= 5 || arrayList2.isEmpty()) {
                arrayList.add(ebc.r(nd6.M0(2131745510, null)));
            } else {
                arrayList.add(ebc.s(nd6.M0(2131745510, null), nd6.M0(c0aVar.W ? 2131745036 : 2131745035, null), new View.OnClickListener() { // from class: ul3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        c0a c0aVar2 = c0aVar;
                        switch (b3) {
                            case 0:
                                c0aVar2.X = !c0aVar2.X;
                                c0aVar2.O(true);
                                if (c0aVar2.X) {
                                    hm.t1(c0aVar2.g0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                            default:
                                c0aVar2.W = !c0aVar2.W;
                                c0aVar2.O(true);
                                if (c0aVar2.W) {
                                    hm.t1(c0aVar2.g0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                        }
                    }
                }));
            }
            int size7 = arrayList6.size();
            if (!c0aVar.W && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i8 = 0; i8 < size7; i8++) {
                arrayList.add(ebc.w((TLObject) arrayList6.get(i8)));
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.add(ebc.r(nd6.M0(2131745452, null)));
        int size8 = arrayList2.size();
        while (b < size8) {
            Object obj8 = arrayList2.get(b);
            ebc ebcVar = new ebc(33);
            ebcVar.H = (s67) obj8;
            arrayList.add(ebcVar);
            b++;
        }
        if (c0aVar.b0) {
            arrayList.add(ebc.p(1));
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) obj2;
        a0a a0aVar = (a0a) ((an3) this.b);
        bl3 bl3Var = a0aVar.J0;
        hm.t1(bl3Var.getParentActivity().getCurrentFocus());
        bw5 J = bw5.J(bl3Var, (rx8) obj);
        if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info) || !TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
            bw5 K = J.K();
            K.b(R.drawable.ic_ab_back, nd6.M0(2131753717, null), new vo1(J, (byte) 11), false);
            K.j();
            if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info)) {
                K.o(13, -1, tL_sponsoredPeer.sponsor_info);
            }
            if (!TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
                if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info)) {
                    K.j();
                }
                K.o(13, -1, tL_sponsoredPeer.additional_info);
            }
            J.b(R.drawable.msg_channel, nd6.M0(2131744873, null), new b20(J, K, (byte) 9), false);
        }
        J.b(R.drawable.msg_info, nd6.M0(2131754939, null), new as8((Object) a0aVar, (Object) bl3Var, (Object) a0aVar.K0, (Object) J, (byte) 13), false);
        J.b(R.drawable.msg_block2, nd6.M0(2131745929, null), new as8((Object) a0aVar, (Object) bl3Var, (Object) tL_sponsoredPeer, (Object) J, (byte) 14), false);
        J.j();
        J.b(R.drawable.msg_cancel, nd6.M0(2131746015, null), new cu9((Object) a0aVar, (Object) bl3Var, (Object) J, (byte) 4), false);
        J.W(nd6.a0 ? 3 : 5);
        J.e0 = true;
        J.t = false;
        J.a0();
    }

    private final void d(Object obj, Object obj2) {
        ux3 ux3Var = (ux3) this.b;
        String str = (String) obj;
        fy3 fy3Var = ux3Var.s;
        fy3Var.l1 = str;
        fy3Var.m1 = ((Integer) obj2).intValue();
        ux3Var.c.D(str);
    }

    private final void e(Object obj, Object obj2) {
        t34 t34Var = (t34) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        c34 c34Var = t34Var.S1;
        if (c34Var == null || !(c34Var.getDrawable() instanceof ns2)) {
            return;
        }
        ns2 ns2Var = (ns2) t34Var.S1.getDrawable();
        int intValue = num.intValue();
        int intValue2 = num2.intValue();
        os2 os2Var = ns2Var.c;
        if (os2Var.a != intValue) {
            os2 os2Var2 = ns2Var.g;
            if (os2Var2 != null) {
                ns2Var.c = os2Var2;
                os2Var = os2Var2;
            }
            if (os2Var.a != intValue) {
                os2Var = new os2(intValue, os2Var.b ? 1 : 0);
            }
            ns2Var.g = os2Var;
            mn mnVar = ns2Var.e;
            if (mnVar != null) {
                mnVar.e(true, 0.0f);
            }
        }
        os2 os2Var3 = ns2Var.d;
        if (os2Var3.a != intValue2) {
            os2 os2Var4 = ns2Var.h;
            if (os2Var4 != null) {
                ns2Var.d = os2Var4;
                os2Var3 = os2Var4;
            }
            if (os2Var3.a != intValue2) {
                os2Var3 = new os2(intValue2, os2Var3.b ? 1 : 0);
            }
            ns2Var.h = os2Var3;
            mn mnVar2 = ns2Var.f;
            if (mnVar2 != null) {
                mnVar2.e(true, 0.0f);
            }
        }
        ns2Var.invalidateSelf();
        String str = (String) t34Var.S1.getTag();
        if (num.intValue() == -1 && num2.intValue() == -1) {
            uw3.j.remove(str);
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(num.intValue() >= 0 ? (String) ps2.a.get(num.intValue()) : "");
            sb.append("\u200d");
            sb.append(num2.intValue() >= 0 ? (String) ps2.a.get(num2.intValue()) : "");
            uw3.j.put(str, sb.toString());
        }
        uw3.q();
    }

    private final void f(Object obj, Object obj2) {
        t24 t24Var = (t24) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = t24Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            m24 m24Var = (m24) obj3;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = m24Var.b;
            if (tL_messages_stickerSet != null) {
                boolean z = tL_messages_stickerSet.set.id == t24Var.d;
                int i2 = v24.b;
                ebc K = ebc.K(v24.class);
                long j = tL_messages_stickerSet.set.id;
                K.d = (int) ((j >>> 32) ^ j);
                K.C = j;
                K.H = tL_messages_stickerSet;
                K.e = z;
                arrayList.add(K);
            } else {
                TLRPC.StickerSetCovered stickerSetCovered = m24Var.a;
                if (stickerSetCovered != null) {
                    arrayList.add(v24.i(stickerSetCovered, m24Var, stickerSetCovered.set.id == t24Var.d));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        o34 o34Var = (o34) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = o34Var.F;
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
                boolean z = tL_messages_stickerSet.set.id == o34Var.d;
                int i2 = v24.b;
                ebc K = ebc.K(v24.class);
                long j = tL_messages_stickerSet.set.id;
                K.d = (int) ((j >>> 32) ^ j);
                K.C = j;
                K.H = tL_messages_stickerSet;
                K.e = z;
                arrayList.add(K);
            }
        }
        ArrayList arrayList3 = o34Var.K;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            m24 m24Var = (m24) obj4;
            TLRPC.StickerSet stickerSet = m24Var.c;
            if (longSparseIntArray.indexOfKey(stickerSet.id) < 0) {
                longSparseIntArray.append(stickerSet.id, 1);
                arrayList.add(v24.i(m24Var.a, m24Var, stickerSet.id == o34Var.d));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        m44 m44Var = (m44) this.b;
        ArrayList arrayList = (ArrayList) obj;
        String M0 = nd6.M0(2131743612, null);
        ebc ebcVar = new ebc(2);
        ebcVar.m = M0;
        ebcVar.k = R.raw.topics_top;
        arrayList.add(ebcVar);
        ebc i = ebc.i(1, nd6.M0(2131743615, null));
        i.L(m44Var.c);
        arrayList.add(i);
        if (m44Var.c) {
            arrayList.add(ebc.C(null));
            arrayList.add(ebc.u(nd6.M0(2131743611, null)));
            gl3 gl3Var = new gl3(m44Var, (byte) 7);
            int i2 = k44.b;
            ebc K = ebc.K(k44.class);
            K.d = 2;
            K.H = gl3Var;
            K.A = m44Var.e ? 2 : m44Var.d ? 0 : 1;
            arrayList.add(K);
            arrayList.add(ebc.C(nd6.M0(2131743610, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        qf5 qf5Var = (qf5) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(ebc.k(qf5Var.T1));
        arrayList.add(m84.i(nd6.M0(2131750800, null), nd6.M0(2131750801, null), R.drawable.msg_gift_premium));
        arrayList.add(m84.i(nd6.M0(2131750798, null), hm.D2(hm.N2(nd6.M0(2131750799, null), -1, 0, new zw3((Object) qf5Var, (byte) 13), null), true), R.drawable.msg_bot));
        arrayList.add(m84.i(nd6.M0(2131750796, null), nd6.M0(2131750797, null), R.drawable.menu_unlock));
        arrayList.add(m84.i(nd6.M0(2131750794, null), nd6.M0(2131750795, null), R.drawable.menu_feature_paid));
        arrayList.add(ebc.D(hm.L(68.0f)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kfc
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
                w92 w92Var = (w92) this.b;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = w92Var.G;
                xnb xnbVar = w92Var.e;
                if (xnbVar != null && w92Var.f != null) {
                    arrayList.add(ebc.j(1, xnbVar));
                    arrayList.add(ebc.l(2, w92Var.f));
                    int i5 = w92Var.Z;
                    if (i5 == 1 || i5 == 0 || w92Var.a) {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            View view = (View) arrayList2.get(i6);
                            arrayList.add(((Boolean) w92Var.H.get(i6)).booleanValue() ? ebc.l(i6 + 100, view) : ebc.j(i6 + 100, view));
                        }
                        break;
                    }
                }
                break;
            case 1:
                ja2 ja2Var = (ja2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    d41.b0(ja2Var).g0(tL_error, false);
                }
                hm.B2(ja2Var.k0);
                hm.B2(ja2Var.h0);
                hm.B2(ja2Var.j0);
                break;
            case 2:
                gg2 gg2Var = (gg2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    gg2Var.getMessagesController().Z3(updates, false);
                    break;
                }
                break;
            case 3:
                hm.d3(new ig2((hh2) this.b, (byte) 1), 1000L);
                break;
            case 4:
                jh2 jh2Var = (jh2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                ncc nccVar = (ncc) obj2;
                nccVar.G = true;
                arrayList3.add(ebc.l(-5, jh2Var.V1));
                TL_account.TL_connectedBot tL_connectedBot = jh2Var.S1;
                if (tL_connectedBot != null) {
                    if (TLObject.hasFlag(tL_connectedBot.flags, 1) || TLObject.hasFlag(tL_connectedBot.flags, 2) || TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                        bq1.o(2131745255, null, arrayList3);
                        if (TLObject.hasFlag(tL_connectedBot.flags, 1)) {
                            arrayList3.add(ebc.f(nd6.M0(2131745252, null), tL_connectedBot.device, 1));
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                            i = 2;
                            arrayList3.add(ebc.f(nd6.M0(2131745251, null), tL_connectedBot.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, i)) {
                            arrayList3.add(ebc.f(nd6.M0(2131745253, null), nd6.x(tL_connectedBot.date, false), 3));
                        }
                        arrayList3.add(ebc.C(null));
                    }
                    nccVar.V();
                    arrayList3.add(ebc.u(nd6.M0(2131752768, null)));
                    ebc x = ebc.x(-1, nd6.M0(2131752730, null));
                    x.L(jh2Var.a2);
                    arrayList3.add(x);
                    int i7 = jh2.f2;
                    ebc x2 = ebc.x(-2, nd6.M0(2131752725, null));
                    x2.L(!jh2Var.a2);
                    arrayList3.add(x2);
                    nccVar.U();
                    arrayList3.add(ebc.C(null));
                    u51 u51Var = jh2Var.U1;
                    if (u51Var != null) {
                        u51Var.a(arrayList3, nccVar, true);
                    }
                    arrayList3.add(ebc.C(nd6.M0(2131752767, null)));
                    break;
                }
                break;
            case 5:
                final sh2 sh2Var = (sh2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                ncc nccVar2 = (ncc) obj2;
                LongSparseArray longSparseArray = sh2Var.O;
                String M0 = nd6.M0(2131752732, null);
                String M02 = nd6.M0(2131752731, null);
                ebc ebcVar = new ebc(2);
                ebcVar.m = M0;
                ebcVar.p = M02;
                ebcVar.n = "tg_superplaceholders_android_2";
                ebcVar.o = "🤖🏝️";
                ebcVar.A = op7.E1;
                arrayList4.add(ebcVar);
                if (sh2Var.N != null) {
                    nccVar2.V();
                    long j = sh2Var.N.id;
                    ebc ebcVar2 = new ebc(13);
                    ebcVar2.y = j;
                    ebcVar2.L(true);
                    ebcVar2.E = new View.OnClickListener() { // from class: nh2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b7 = b6;
                            sh2 sh2Var2 = sh2Var;
                            switch (b7) {
                                case 0:
                                    sh2Var2.N = null;
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights = sh2Var2.K;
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
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights2 = sh2Var2.K;
                                    if (!tL_businessBotRights2.edit_name || !tL_businessBotRights2.edit_bio || !tL_businessBotRights2.edit_profile_photo || !tL_businessBotRights2.edit_username) {
                                        sh2Var2.Z(-14, true, new lh2(sh2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights2.edit_username = false;
                                        tL_businessBotRights2.edit_profile_photo = false;
                                        tL_businessBotRights2.edit_bio = false;
                                        tL_businessBotRights2.edit_name = false;
                                        sh2Var2.c.g3.O(true);
                                        sh2Var2.a0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = sh2Var2.K;
                                    if (!tL_businessBotRights3.view_gifts || !tL_businessBotRights3.sell_gifts || !tL_businessBotRights3.change_gift_settings || !tL_businessBotRights3.transfer_and_upgrade_gifts || !tL_businessBotRights3.transfer_stars) {
                                        sh2Var2.Z(-17, true, new lh2(sh2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights3.transfer_stars = false;
                                        tL_businessBotRights3.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights3.change_gift_settings = false;
                                        tL_businessBotRights3.sell_gifts = false;
                                        tL_businessBotRights3.view_gifts = false;
                                        sh2Var2.c.g3.O(true);
                                        sh2Var2.a0(true);
                                        break;
                                    }
                                default:
                                    sh2Var2.K.manage_stories = !r4.manage_stories;
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(ebcVar2);
                    nccVar2.U();
                    b = 1;
                } else {
                    nccVar2.V();
                    arrayList4.add(ebc.k(sh2Var.e));
                    longSparseArray.clear();
                    int i8 = 0;
                    byte b7 = 0;
                    while (i8 < sh2Var.d.d.size()) {
                        TLObject tLObject = (TLObject) sh2Var.d.d.get(i8);
                        if (tLObject instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) tLObject;
                            if (user.bot) {
                                byte b8 = b5;
                                i2 = i8;
                                long j2 = user.id;
                                String str = sh2Var.E;
                                b3 = b8;
                                ebc ebcVar3 = new ebc(13);
                                ebcVar3.y = j2;
                                ebcVar3.o = str;
                                arrayList4.add(ebcVar3);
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
                    for (int i9 = 0; i9 < sh2Var.d.e.size(); i9++) {
                        TLObject tLObject2 = (TLObject) sh2Var.d.e.get(i9);
                        if (tLObject2 instanceof TLRPC.User) {
                            TLRPC.User user2 = (TLRPC.User) tLObject2;
                            if (user2.bot) {
                                long j3 = user2.id;
                                String str2 = sh2Var.E;
                                ebc ebcVar4 = new ebc(13);
                                ebcVar4.y = j3;
                                ebcVar4.o = str2;
                                arrayList4.add(ebcVar4);
                                longSparseArray.put(user2.id, user2);
                                b7 = b;
                            }
                        }
                    }
                    if (longSparseArray.size() > 0 || !(!TextUtils.isEmpty(sh2Var.f.getText().toString()) || sh2Var.d.e() || sh2Var.y)) {
                        b2 = b7;
                    } else {
                        arrayList4.add(ebc.k(sh2Var.n));
                        b2 = b;
                    }
                    sh2Var.h.setVisibility(b2 != 0 ? 0 : 8);
                    nccVar2.U();
                }
                arrayList4.add(ebc.C(nd6.M0(2131752764, null)));
                nccVar2.V();
                ebc u = ebc.u(nd6.M0(2131752768, null));
                u.g = sh2Var.N != null ? b : 0;
                arrayList4.add(u);
                ebc x3 = ebc.x(-1, nd6.M0(2131752730, null));
                x3.L(sh2Var.J);
                x3.g = sh2Var.N != null ? b : 0;
                arrayList4.add(x3);
                ebc x4 = ebc.x(-2, nd6.M0(2131752725, null));
                x4.L(!sh2Var.J);
                x4.g = sh2Var.N != null ? b : 0;
                arrayList4.add(x4);
                nccVar2.U();
                arrayList4.add(ebc.C(null));
                sh2Var.w.a(arrayList4, nccVar2, sh2Var.N != null ? b : 0);
                arrayList4.add(ebc.C(nd6.M0(2131752767, null)));
                if (sh2Var.N != null) {
                    nccVar2.V();
                    arrayList4.add(ebc.u(nd6.M0(2131752757, null)));
                    String M03 = nd6.M0(2131752744, null);
                    StringBuilder sb = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights = sh2Var.K;
                    sb.append((tL_businessBotRights.reply ? 1 : 0) + 1 + (tL_businessBotRights.read_messages ? 1 : 0) + (tL_businessBotRights.delete_sent_messages ? 1 : 0) + (tL_businessBotRights.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    ebc o = ebc.o(-4, M03, sb.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights2 = sh2Var.K;
                    o.L((tL_businessBotRights2.reply && tL_businessBotRights2.read_messages && tL_businessBotRights2.delete_received_messages && tL_businessBotRights2.delete_sent_messages) ? b : 0);
                    o.f = !sh2Var.Q;
                    boolean z2 = b;
                    final byte b9 = z2 ? (byte) 1 : (byte) 0;
                    o.E = new View.OnClickListener() { // from class: nh2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b9;
                            sh2 sh2Var2 = sh2Var;
                            switch (b72) {
                                case 0:
                                    sh2Var2.N = null;
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = sh2Var2.K;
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
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = sh2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        sh2Var2.Z(-14, true, new lh2(sh2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        sh2Var2.c.g3.O(true);
                                        sh2Var2.a0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = sh2Var2.K;
                                    if (!tL_businessBotRights32.view_gifts || !tL_businessBotRights32.sell_gifts || !tL_businessBotRights32.change_gift_settings || !tL_businessBotRights32.transfer_and_upgrade_gifts || !tL_businessBotRights32.transfer_stars) {
                                        sh2Var2.Z(-17, true, new lh2(sh2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights32.transfer_stars = false;
                                        tL_businessBotRights32.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights32.change_gift_settings = false;
                                        tL_businessBotRights32.sell_gifts = false;
                                        tL_businessBotRights32.view_gifts = false;
                                        sh2Var2.c.g3.O(true);
                                        sh2Var2.a0(true);
                                        break;
                                    }
                                default:
                                    sh2Var2.K.manage_stories = !r4.manage_stories;
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o);
                    if (sh2Var.Q) {
                        ebc z3 = ebc.z(-5, nd6.M0(2131752746, null));
                        z3.L(z2);
                        z3.g = false;
                        z3.i = z2 ? 1 : 0;
                        arrayList4.add(z3);
                        ebc z4 = ebc.z(-6, nd6.M0(2131752745, null));
                        z4.L(sh2Var.K.reply);
                        z4.i = z2 ? 1 : 0;
                        arrayList4.add(z4);
                        ebc z5 = ebc.z(-7, nd6.M0(2131752747, null));
                        z5.L(sh2Var.K.read_messages);
                        z5.i = z2 ? 1 : 0;
                        arrayList4.add(z5);
                        ebc z6 = ebc.z(-8, nd6.M0(2131752748, null));
                        z6.L(sh2Var.K.delete_sent_messages);
                        z6.i = z2 ? 1 : 0;
                        arrayList4.add(z6);
                        ebc z7 = ebc.z(-9, nd6.M0(2131752749, null));
                        z7.L(sh2Var.K.delete_received_messages);
                        z7.i = z2 ? 1 : 0;
                        arrayList4.add(z7);
                    }
                    String M04 = nd6.M0(2131752740, null);
                    StringBuilder sb2 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights3 = sh2Var.K;
                    sb2.append((tL_businessBotRights3.edit_name ? 1 : 0) + (tL_businessBotRights3.edit_bio ? 1 : 0) + (tL_businessBotRights3.edit_profile_photo ? 1 : 0) + (tL_businessBotRights3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    ebc o2 = ebc.o(-10, M04, sb2.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights4 = sh2Var.K;
                    o2.L(tL_businessBotRights4.edit_name && tL_businessBotRights4.edit_bio && tL_businessBotRights4.edit_profile_photo && tL_businessBotRights4.edit_username);
                    o2.f = !sh2Var.R;
                    final byte b10 = 2;
                    o2.E = new View.OnClickListener() { // from class: nh2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b10;
                            sh2 sh2Var2 = sh2Var;
                            switch (b72) {
                                case 0:
                                    sh2Var2.N = null;
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = sh2Var2.K;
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
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = sh2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        sh2Var2.Z(-14, true, new lh2(sh2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        sh2Var2.c.g3.O(true);
                                        sh2Var2.a0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = sh2Var2.K;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        sh2Var2.Z(-17, true, new lh2(sh2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        sh2Var2.c.g3.O(true);
                                        sh2Var2.a0(true);
                                        break;
                                    }
                                default:
                                    sh2Var2.K.manage_stories = !r4.manage_stories;
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o2);
                    if (sh2Var.R) {
                        ebc z8 = ebc.z(-11, nd6.M0(2131752742, null));
                        z8.L(sh2Var.K.edit_name);
                        z8.i = 1;
                        arrayList4.add(z8);
                        ebc z9 = ebc.z(-12, nd6.M0(2131752743, null));
                        z9.L(sh2Var.K.edit_bio);
                        z9.i = 1;
                        arrayList4.add(z9);
                        ebc z10 = ebc.z(-13, nd6.M0(2131752741, null));
                        z10.L(sh2Var.K.edit_profile_photo);
                        z10.i = 1;
                        arrayList4.add(z10);
                        ebc z11 = ebc.z(-14, nd6.M0(2131752739, null));
                        z11.L(sh2Var.K.edit_username);
                        z11.i = 1;
                        arrayList4.add(z11);
                    }
                    String M05 = nd6.M0(2131752756, null);
                    StringBuilder sb3 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights5 = sh2Var.K;
                    sb3.append((tL_businessBotRights5.view_gifts ? 1 : 0) + (tL_businessBotRights5.sell_gifts ? 1 : 0) + (tL_businessBotRights5.change_gift_settings ? 1 : 0) + (tL_businessBotRights5.transfer_and_upgrade_gifts ? 1 : 0) + (tL_businessBotRights5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    ebc o3 = ebc.o(-15, M05, sb3.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights6 = sh2Var.K;
                    o3.L(tL_businessBotRights6.view_gifts && tL_businessBotRights6.sell_gifts && tL_businessBotRights6.change_gift_settings && tL_businessBotRights6.transfer_and_upgrade_gifts && tL_businessBotRights6.transfer_stars);
                    o3.f = !sh2Var.S;
                    final byte b11 = 3;
                    o3.E = new View.OnClickListener() { // from class: nh2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b11;
                            sh2 sh2Var2 = sh2Var;
                            switch (b72) {
                                case 0:
                                    sh2Var2.N = null;
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = sh2Var2.K;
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
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = sh2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        sh2Var2.Z(-14, true, new lh2(sh2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        sh2Var2.c.g3.O(true);
                                        sh2Var2.a0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = sh2Var2.K;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        sh2Var2.Z(-17, true, new lh2(sh2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        sh2Var2.c.g3.O(true);
                                        sh2Var2.a0(true);
                                        break;
                                    }
                                default:
                                    sh2Var2.K.manage_stories = !r4.manage_stories;
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o3);
                    if (sh2Var.S) {
                        ebc z12 = ebc.z(-16, nd6.M0(2131752751, null));
                        z12.L(sh2Var.K.view_gifts);
                        z12.i = 1;
                        arrayList4.add(z12);
                        ebc z13 = ebc.z(-17, nd6.M0(2131752755, null));
                        z13.L(sh2Var.K.sell_gifts);
                        z13.i = 1;
                        arrayList4.add(z13);
                        ebc z14 = ebc.z(-18, nd6.M0(2131752754, null));
                        z14.L(sh2Var.K.change_gift_settings);
                        z14.i = 1;
                        arrayList4.add(z14);
                        ebc z15 = ebc.z(-19, nd6.M0(2131752753, null));
                        z15.L(sh2Var.K.transfer_and_upgrade_gifts);
                        z15.i = 1;
                        arrayList4.add(z15);
                        ebc z16 = ebc.z(-20, nd6.M0(2131752752, null));
                        z16.L(sh2Var.K.transfer_stars);
                        z16.i = 1;
                        arrayList4.add(z16);
                    }
                    ebc o4 = ebc.o(-21, nd6.M0(2131752738, null), "");
                    o4.L(sh2Var.K.manage_stories);
                    final byte b12 = 4;
                    o4.E = new View.OnClickListener() { // from class: nh2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b12;
                            sh2 sh2Var2 = sh2Var;
                            switch (b72) {
                                case 0:
                                    sh2Var2.N = null;
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = sh2Var2.K;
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
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = sh2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        sh2Var2.Z(-14, true, new lh2(sh2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        sh2Var2.c.g3.O(true);
                                        sh2Var2.a0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = sh2Var2.K;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        sh2Var2.Z(-17, true, new lh2(sh2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        sh2Var2.c.g3.O(true);
                                        sh2Var2.a0(true);
                                        break;
                                    }
                                default:
                                    sh2Var2.K.manage_stories = !r4.manage_stories;
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o4);
                    nccVar2.U();
                    arrayList4.add(ebc.B(-4, null));
                    arrayList4.add(ebc.B(-5, null));
                    arrayList4.add(ebc.B(-6, null));
                    arrayList4.add(ebc.B(-7, null));
                    break;
                }
                break;
            case 6:
                ((do4) this.b).c0(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                break;
            case 7:
                qo2 qo2Var = (qo2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                arrayList5.add(ebc.E(0, hm.L(12.0f)));
                arrayList5.add(ebc.j(1, qo2Var.U1));
                arrayList5.add(ebc.E(2, hm.L(12.0f)));
                arrayList5.add(ebc.t(3, nd6.M0(2131751880, null)));
                qo2Var.X1 = arrayList5.size();
                String M06 = nd6.M0(2131751879, null);
                boolean z17 = qo2Var.W1;
                ebc y = ebc.y(op7.g2, M06, nd6.M0(z17 ? 2131751878 : 2131751877, null));
                y.L(!qo2Var.T1);
                arrayList5.add(y);
                ebc y2 = ebc.y(op7.f2, nd6.M0(2131751883, null), nd6.M0(z17 ? 2131751882 : 2131751881, null));
                y2.L(qo2Var.T1);
                arrayList5.add(y2);
                arrayList5.add(ebc.B(6, nd6.M0(2131751884, null)));
                break;
            case 8:
                ((ArrayList) obj).add(ebc.j(0, ((ep2) this.b).S1));
                break;
            case 9:
                ((op2) this.b).w.c((ArrayList) obj);
                break;
            case 10:
                hv2 hv2Var = (hv2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                TLRPC.User Y1 = hv2Var.getMessagesController().Y1(Long.valueOf(hv2Var.I));
                arrayList6.add(ebc.k(hv2Var.W));
                arrayList6.add(ebc.k(hv2Var.b));
                arrayList6.add(ebc.k(hv2Var.c));
                if (TextUtils.isEmpty(hv2Var.b0())) {
                    arrayList6.add(ebc.C(hm.G2(hm.S2(nd6.M0(2131748131, null)), nec.k(Y1, true), "%1$s")));
                } else if (hv2Var.L) {
                    arrayList6.add(ebc.C(hm.S2(nd6.a0("MobileVisibleInfo", null, 2131748130, nec.k(Y1, true)))));
                } else {
                    arrayList6.add(ebc.C(null));
                }
                if (hv2Var.J && hv2Var.L) {
                    ebc i10 = ebc.i(2, nd6.M0(2131754440, null));
                    i10.L(hv2Var.Y);
                    arrayList6.add(i10);
                    arrayList6.add(ebc.C(nd6.a0(null, null, 2131754439, nec.k(Y1, true))));
                }
                arrayList6.add(ebc.k(hv2Var.d));
                arrayList6.add(ebc.C(nd6.M0(2131754387, null)));
                if (!hv2Var.J) {
                    TLRPC.UserFull Z1 = hv2Var.getMessagesController().Z1(hv2Var.I);
                    if (Z1 != null && Z1.birthday == null) {
                        arrayList6.add(ebc.k(hv2Var.G));
                    }
                    arrayList6.add(ebc.k(hv2Var.y));
                    arrayList6.add(ebc.k(hv2Var.E));
                    if (Y1 != null && (userProfilePhoto = Y1.photo) != null && userProfilePhoto.personal) {
                        arrayList6.add(ebc.k(hv2Var.F));
                    }
                    arrayList6.add(ebc.C(null));
                    ebc e = ebc.e(1, nd6.M0(2131751485, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(ebc.C(null));
                if (hv2Var.Z) {
                    hm.c3(new xu2(hv2Var, Y1, b6));
                    hv2Var.Z = false;
                    hm.d3(new vu2(hv2Var, b5), 200L);
                    break;
                }
                break;
            case 11:
                ((xx2) this.b).f((Bitmap) obj, (Bitmap) obj2);
                break;
            case 12:
                tx2 tx2Var = (tx2) this.b;
                CharSequence charSequence = (CharSequence) obj;
                rfc rfcVar = (rfc) obj2;
                xx2 xx2Var = tx2Var.a;
                vx2 vx2Var = xx2Var.l;
                if (vx2Var != null) {
                    vx2Var.m(charSequence, TextUtils.join("", xx2Var.o), rfcVar != null ? new ox1(tx2Var, rfcVar, b4) : null);
                    if (rfcVar == null) {
                        xx2Var.d();
                        break;
                    }
                }
                break;
            case 13:
                xz2 xz2Var = (xz2) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                ArrayList arrayList8 = xz2Var.V1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int L = hm.L(13.0f) + ((hm.q.y - a.getCurrentActionBarHeight()) - hm.L(68.0f));
                    int L2 = hm.L(88.0f) + xz2Var.g2;
                    arrayList7.add(ebc.E(0, L2));
                    int i11 = L - L2;
                    int size = arrayList8.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj3 = arrayList8.get(i12);
                        i12++;
                        for (TLRPC.TL_help_country tL_help_country : (List) xz2Var.U1.get((String) obj3)) {
                            if (TextUtils.isEmpty(xz2Var.X1) || l5a.c1(tL_help_country, hm.I3(xz2Var.X1).toLowerCase())) {
                                i11 -= hm.L(44.0f);
                                boolean containsKey = xz2Var.e2.containsKey(tL_help_country.iso2);
                                int i13 = wz2.b;
                                ebc K = ebc.K(wz2.class);
                                K.m = tL_help_country.iso2;
                                K.H = tL_help_country;
                                K.e = containsKey;
                                arrayList7.add(K);
                            }
                        }
                    }
                    arrayList7.add(ebc.E(1, Math.max(0, i11)));
                    break;
                }
                break;
            case 14:
                p23 p23Var = (p23) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                arrayList9.add(ebc.k(p23Var.S1));
                arrayList9.add(ebc.C(null));
                ArrayList arrayList10 = p23Var.V1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    bq1.o(2131749211, null, arrayList9);
                    while (b6 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(b6);
                        l.getClass();
                        TLRPC.User Y12 = ye7.t1(p23Var.a).Y1(l);
                        if (Y12 == null) {
                            break;
                        } else {
                            int i14 = v5a.b;
                            ebc K2 = ebc.K(v5a.class);
                            K2.H = Y12;
                            K2.L(p23Var.W1.contains(l));
                            arrayList9.add(K2);
                            b6++;
                        }
                    }
                    break;
                }
                break;
            case 15:
                e33 e33Var = (e33) this.b;
                ArrayList arrayList11 = (ArrayList) obj;
                u1 u1Var = e33Var.b2;
                u1 u1Var2 = u1Var;
                if (u1Var == null) {
                    Context context = e33Var.getContext();
                    wqb wqbVar = e33Var.J0;
                    u1 u1Var3 = new u1((byte) 6, context, false);
                    u1Var3.setOrientation(1);
                    t49 t49Var = new t49(context);
                    t49Var.setAutoRepeat(true);
                    t49Var.f(R.raw.utyan_streaming, op7.w1, op7.w1, null);
                    t49Var.d();
                    u1Var3.addView(t49Var, dve.t(op7.w1, op7.w1, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(hm.o());
                    textView.setText(nd6.a0(null, null, 2131744059, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    asb.X(textView, brb.G6, wqbVar);
                    u1Var3.addView(textView, dve.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    asb.X(textView2, brb.j5, wqbVar);
                    textView2.setText(nd6.a0(null, null, 2131742856, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var3.addView(textView2, dve.t(-2, -2, 1, 28, 0, 28, 17));
                    e33Var.b2 = u1Var3;
                    u1Var2 = u1Var3;
                }
                arrayList11.add(ebc.k(u1Var2));
                arrayList11.add(ebc.C(null));
                arrayList11.add(ebc.u(nd6.M0(2131743051, null)));
                String str3 = e33Var.W1;
                String M07 = nd6.M0(2131743052, null);
                int i15 = d33.b;
                ebc K3 = ebc.K(d33.class);
                K3.m = str3;
                K3.o = M07;
                K3.j = false;
                K3.g = false;
                arrayList11.add(K3);
                SpannableStringBuilder spannableStringBuilder = e33Var.Y1;
                String M08 = nd6.M0(2131743053, null);
                ebc K4 = ebc.K(d33.class);
                K4.m = spannableStringBuilder;
                K4.o = M08;
                K4.j = true;
                K4.g = false;
                arrayList11.add(K4);
                arrayList11.add(ebc.C(e33Var.a2 ? nd6.M0(e33Var.S1 ? 2131743048 : 2131743049, null) : null));
                break;
            case 16:
                z53 z53Var = (z53) this.b;
                TL_wallet.currencyRates currencyrates = (TL_wallet.currencyRates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    mk9.s(tL_error2.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    break;
                } else {
                    Utilities.d.c(new y53(z53Var, currencyrates, b6));
                    break;
                }
            case 17:
                bl3 bl3Var = (bl3) this.b;
                bl3Var.R1 = (Long) obj;
                bl3Var.q5();
                break;
            case 18:
                ((Runnable) this.b).run();
                break;
            case 19:
                final tl3 tl3Var = (tl3) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                int i16 = tl3Var.Q;
                gl3 gl3Var = tl3Var.k0;
                sl3 sl3Var = tl3Var.T;
                ArrayList arrayList13 = tl3Var.W;
                boolean z18 = tl3Var.S;
                HashSet hashSet = new HashSet();
                if (TextUtils.isEmpty(tl3Var.h0)) {
                    ArrayList arrayList14 = iu6.d0(i16).m1;
                    ArrayList arrayList15 = new ArrayList();
                    if (arrayList14 != null) {
                        for (int i17 = 0; i17 < arrayList14.size(); i17++) {
                            TLRPC.User Y13 = ye7.t1(i16).Y1(Long.valueOf(fh3.n(((TLRPC.TL_topPeer) arrayList14.get(i17)).peer)));
                            if (Y13 != null && Y13.bot) {
                                arrayList15.add(Y13);
                            }
                        }
                    }
                    tl3Var.a0 = arrayList12.size();
                    if (!arrayList15.isEmpty() && !z18) {
                        if (arrayList15.size() > 5) {
                            arrayList12.add(ebc.s(nd6.M0(2131745516, null), nd6.M0(tl3Var.X ? 2131745036 : 2131745035, null), new View.OnClickListener() { // from class: ql3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b13 = b5;
                                    tl3 tl3Var2 = tl3Var;
                                    switch (b13) {
                                        case 0:
                                            tl3Var2.Y = !tl3Var2.Y;
                                            tl3Var2.O(true);
                                            break;
                                        default:
                                            tl3Var2.X = !tl3Var2.X;
                                            tl3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        } else {
                            arrayList12.add(ebc.r(nd6.M0(2131745516, null)));
                        }
                        for (int i18 = 0; i18 < arrayList15.size() && (i18 < 5 || tl3Var.X); i18++) {
                            TLRPC.User user3 = (TLRPC.User) arrayList15.get(i18);
                            if (!hashSet.contains(Long.valueOf(user3.id))) {
                                hashSet.add(Long.valueOf(user3.id));
                                ebc w = ebc.w(user3);
                                w.r = true;
                                w.u = true;
                                w.I = gl3Var;
                                arrayList12.add(w);
                            }
                        }
                    }
                    hashSet.clear();
                    tl3Var.b0 = arrayList12.size();
                    ArrayList arrayList16 = sl3Var.h;
                    if (!arrayList16.isEmpty()) {
                        if (!z18) {
                            arrayList12.add(ebc.r(nd6.M0(2131745515, null)));
                        }
                        boolean z19 = false;
                        while (i4 < arrayList16.size()) {
                            TLRPC.User user4 = (TLRPC.User) arrayList16.get(i4);
                            if (!hashSet.contains(Long.valueOf(user4.id))) {
                                hashSet.add(Long.valueOf(user4.id));
                                ebc w2 = ebc.w(user4);
                                w2.r = true;
                                w2.s = true;
                                w2.u = true;
                                w2.I = gl3Var;
                                arrayList12.add(w2);
                                z19 = true;
                            }
                            i4++;
                            z19 = z19;
                        }
                        if (sl3Var.c || !sl3Var.e) {
                            arrayList12.add(ebc.p(29));
                            arrayList12.add(ebc.p(29));
                            arrayList12.add(ebc.p(29));
                        }
                        z = z19 ? 1 : 0;
                    } else if (sl3Var.c || !sl3Var.e) {
                        if (!z18) {
                            arrayList12.add(ebc.p(30));
                        }
                        arrayList12.add(ebc.p(29));
                        arrayList12.add(ebc.p(29));
                        arrayList12.add(ebc.p(29));
                        arrayList12.add(ebc.p(29));
                    }
                    if (z) {
                        arrayList12.add(ebc.C(tl3Var.Z));
                        break;
                    }
                } else {
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.addAll(tl3Var.U);
                    arrayList17.addAll(tl3Var.V);
                    if (!arrayList17.isEmpty()) {
                        if (arrayList17.size() <= 5 || arrayList13.isEmpty() || z18) {
                            arrayList12.add(ebc.r(nd6.M0(2131745518, null)));
                        } else {
                            arrayList12.add(ebc.s(nd6.M0(2131745518, null), nd6.M0(tl3Var.Y ? 2131745036 : 2131745035, null), new View.OnClickListener() { // from class: ql3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b13 = b6;
                                    tl3 tl3Var2 = tl3Var;
                                    switch (b13) {
                                        case 0:
                                            tl3Var2.Y = !tl3Var2.Y;
                                            tl3Var2.O(true);
                                            break;
                                        default:
                                            tl3Var2.X = !tl3Var2.X;
                                            tl3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        }
                        int size2 = arrayList17.size();
                        if (!tl3Var.Y && !arrayList13.isEmpty() && !z18) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i19 = 0; i19 < size2; i19++) {
                            ebc w3 = ebc.w((TLObject) arrayList17.get(i19));
                            w3.u = true;
                            w3.I = gl3Var;
                            arrayList12.add(w3);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z18) {
                        arrayList12.add(ebc.r(nd6.M0(2131745452, null)));
                        int size3 = arrayList13.size();
                        while (i3 < size3) {
                            Object obj4 = arrayList13.get(i3);
                            i3++;
                            ebc ebcVar5 = new ebc(33);
                            ebcVar5.H = (s67) obj4;
                            arrayList12.add(ebcVar5);
                        }
                        if (tl3Var.e0) {
                            arrayList12.add(ebc.p(1));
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
                ox3 ox3Var = (ox3) this.b;
                String str4 = (String) obj;
                fy3 fy3Var = ox3Var.r;
                fy3Var.l1 = str4;
                fy3Var.m1 = ((Integer) obj2).intValue();
                ox3Var.c.G(str4);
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
                z20.o0(z21, (floatValue * 2.8f) + 0.2f);
                break;
        }
    }
}
