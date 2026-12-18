// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.LinearLayout;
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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ob2 implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ob2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void b(Object obj, Object obj2) {
        final yda ydaVar = (yda) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = ydaVar.V;
        ArrayList arrayList3 = ydaVar.b0;
        int i = ydaVar.T;
        final byte b = 0;
        int i2 = 0;
        final byte b2 = 1;
        if (TextUtils.isEmpty(ydaVar.h0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    arrayList.add(zqc.t(on6.M0(2131745343, null), on6.M0(ydaVar.a0 ? 2131744938 : 2131744937, null), new View.OnClickListener() { // from class: up3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b;
                            yda ydaVar2 = ydaVar;
                            switch (b3) {
                                case 0:
                                    ydaVar2.a0 = !ydaVar2.a0;
                                    ydaVar2.O(true);
                                    if (ydaVar2.a0) {
                                        cm.w1(ydaVar2.j0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                                default:
                                    ydaVar2.Z = !ydaVar2.Z;
                                    ydaVar2.O(true);
                                    if (ydaVar2.Z) {
                                        cm.w1(ydaVar2.j0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                            }
                        }
                    }));
                } else {
                    arrayList.add(zqc.s(on6.M0(2131745343, null)));
                }
                int size = arrayList3.size();
                if (!ydaVar.a0) {
                    size = Math.min(5, size);
                }
                for (int i3 = 0; i3 < size; i3++) {
                    zqc x = zqc.x((TLObject) arrayList3.get(i3));
                    x.J = true;
                    arrayList.add(x);
                }
            }
            HashMap hashMap = ep7.s1(i).V4;
            fo7 fo7Var = hashMap == null ? null : (fo7) hashMap.get(0L);
            if (fo7Var == null) {
                arrayList.add(zqc.p(30));
                arrayList.add(zqc.p(29));
                arrayList.add(zqc.p(29));
                arrayList.add(zqc.p(29));
                arrayList.add(zqc.p(29));
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = fo7Var.b;
            int size2 = arrayList5.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj3 = arrayList5.get(i4);
                i4++;
                TLObject tLObject = (TLObject) obj3;
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(chat.id));
                    if (dg2.r0(chat) && (M0 == null || dg2.r0(M0))) {
                        arrayList4.add(chat);
                    }
                }
            }
            if (!arrayList4.isEmpty()) {
                arrayList.add(zqc.s(on6.M0(2131745315, null)));
            }
            int size3 = arrayList4.size();
            while (i2 < size3) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                arrayList.add(zqc.x((TLRPC.Chat) obj4));
            }
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = ydaVar.W;
        int size4 = arrayList7.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj5 = arrayList7.get(i5);
            i5++;
            TLRPC.Chat chat2 = (TLRPC.Chat) obj5;
            TLRPC.Chat M02 = ep7.s1(i).M0(Long.valueOf(chat2.id));
            if (dg2.r0(chat2) && (M02 == null || dg2.r0(M02))) {
                arrayList6.add(chat2);
            }
        }
        ArrayList arrayList8 = ydaVar.X;
        int size5 = arrayList8.size();
        int i6 = 0;
        while (i6 < size5) {
            Object obj6 = arrayList8.get(i6);
            i6++;
            TLRPC.Chat chat3 = (TLRPC.Chat) obj6;
            TLRPC.Chat M03 = ep7.s1(i).M0(Long.valueOf(chat3.id));
            if (dg2.r0(chat3) && (M03 == null || dg2.r0(M03))) {
                arrayList6.add(chat3);
            }
        }
        ArrayList arrayList9 = ydaVar.Y;
        int size6 = arrayList9.size();
        int i7 = 0;
        while (i7 < size6) {
            Object obj7 = arrayList9.get(i7);
            i7++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj7;
            TLRPC.Chat M04 = ep7.s1(i).M0(Long.valueOf(chat4.id));
            if (dg2.r0(chat4) && (M04 == null || dg2.r0(M04))) {
                arrayList6.add(chat4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() <= 5 || arrayList2.isEmpty()) {
                arrayList.add(zqc.s(on6.M0(2131745418, null)));
            } else {
                arrayList.add(zqc.t(on6.M0(2131745418, null), on6.M0(ydaVar.Z ? 2131744938 : 2131744937, null), new View.OnClickListener() { // from class: up3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        yda ydaVar2 = ydaVar;
                        switch (b3) {
                            case 0:
                                ydaVar2.a0 = !ydaVar2.a0;
                                ydaVar2.O(true);
                                if (ydaVar2.a0) {
                                    cm.w1(ydaVar2.j0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                            default:
                                ydaVar2.Z = !ydaVar2.Z;
                                ydaVar2.O(true);
                                if (ydaVar2.Z) {
                                    cm.w1(ydaVar2.j0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                        }
                    }
                }));
            }
            int size7 = arrayList6.size();
            if (!ydaVar.Z && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i8 = 0; i8 < size7; i8++) {
                arrayList.add(zqc.x((TLObject) arrayList6.get(i8)));
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.add(zqc.s(on6.M0(2131745360, null)));
        int size8 = arrayList2.size();
        while (b < size8) {
            Object obj8 = arrayList2.get(b);
            zqc zqcVar = new zqc(33);
            zqcVar.H = (ug7) obj8;
            arrayList.add(zqcVar);
            b++;
        }
        if (ydaVar.e0) {
            arrayList.add(zqc.p(1));
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) obj2;
        wda wdaVar = (wda) ((ar3) this.b);
        bp3 bp3Var = wdaVar.M0;
        cm.w1(bp3Var.getParentActivity().getCurrentFocus());
        y56 L = y56.L(bp3Var, (cb9) obj);
        if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info) || !TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
            y56 M = L.M();
            M.b(R.drawable.ic_ab_back, on6.M0(2131753742, null), new aq1(L, (byte) 7), false);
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
            L.b(R.drawable.msg_channel, on6.M0(2131744772, null), new t20(L, M, (byte) 11), false);
        }
        L.b(R.drawable.msg_info, on6.M0(2131754939, null), new y49((Object) wdaVar, (Object) bp3Var, (Object) wdaVar.N0, (Object) L, (byte) 16), false);
        L.b(R.drawable.msg_block2, on6.M0(2131745838, null), new y49((Object) wdaVar, (Object) bp3Var, (Object) tL_sponsoredPeer, (Object) L, (byte) 17), false);
        L.k();
        L.b(R.drawable.msg_cancel, on6.M0(2131745926, null), new es9(wdaVar, bp3Var, L, (byte) 17), false);
        L.Y(on6.a0 ? 3 : 5);
        L.q0 = true;
        L.t = false;
        L.c0();
    }

    private final void d(Object obj, Object obj2) {
        k24 k24Var = (k24) this.b;
        String str = (String) obj;
        v24 v24Var = k24Var.s;
        v24Var.k1 = str;
        v24Var.l1 = ((Integer) obj2).intValue();
        k24Var.c.D(str);
    }

    private final void e(Object obj, Object obj2) {
        i84 i84Var = (i84) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        r74 r74Var = i84Var.V1;
        if (r74Var == null || !(r74Var.getDrawable() instanceof dv2)) {
            return;
        }
        dv2 dv2Var = (dv2) i84Var.V1.getDrawable();
        int intValue = num.intValue();
        int intValue2 = num2.intValue();
        ev2 ev2Var = dv2Var.c;
        if (ev2Var.a != intValue) {
            ev2 ev2Var2 = dv2Var.g;
            if (ev2Var2 != null) {
                dv2Var.c = ev2Var2;
                ev2Var = ev2Var2;
            }
            if (ev2Var.a != intValue) {
                ev2Var = new ev2(intValue, ev2Var.b ? 1 : 0);
            }
            dv2Var.g = ev2Var;
            hn hnVar = dv2Var.e;
            if (hnVar != null) {
                hnVar.e(true, 0.0f);
            }
        }
        ev2 ev2Var3 = dv2Var.d;
        if (ev2Var3.a != intValue2) {
            ev2 ev2Var4 = dv2Var.h;
            if (ev2Var4 != null) {
                dv2Var.d = ev2Var4;
                ev2Var3 = ev2Var4;
            }
            if (ev2Var3.a != intValue2) {
                ev2Var3 = new ev2(intValue2, ev2Var3.b ? 1 : 0);
            }
            dv2Var.h = ev2Var3;
            hn hnVar2 = dv2Var.f;
            if (hnVar2 != null) {
                hnVar2.e(true, 0.0f);
            }
        }
        dv2Var.invalidateSelf();
        String str = (String) i84Var.V1.getTag();
        if (num.intValue() == -1 && num2.intValue() == -1) {
            m14.j.remove(str);
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(num.intValue() >= 0 ? (String) fv2.a.get(num.intValue()) : "");
            sb.append("\u200d");
            sb.append(num2.intValue() >= 0 ? (String) fv2.a.get(num2.intValue()) : "");
            m14.j.put(str, sb.toString());
        }
        m14.r();
    }

    private final void f(Object obj, Object obj2) {
        i74 i74Var = (i74) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = i74Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            b74 b74Var = (b74) obj3;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = b74Var.b;
            if (tL_messages_stickerSet != null) {
                boolean z = tL_messages_stickerSet.set.id == i74Var.d;
                int i2 = k74.b;
                zqc M = zqc.M(k74.class);
                long j = tL_messages_stickerSet.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = tL_messages_stickerSet;
                M.e = z;
                arrayList.add(M);
            } else {
                TLRPC.StickerSetCovered stickerSetCovered = b74Var.a;
                if (stickerSetCovered != null) {
                    arrayList.add(k74.i(stickerSetCovered, b74Var, stickerSetCovered.set.id == i74Var.d));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        d84 d84Var = (d84) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = d84Var.I;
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
                boolean z = tL_messages_stickerSet.set.id == d84Var.d;
                int i2 = k74.b;
                zqc M = zqc.M(k74.class);
                long j = tL_messages_stickerSet.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = tL_messages_stickerSet;
                M.e = z;
                arrayList.add(M);
            }
        }
        ArrayList arrayList3 = d84Var.N;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            b74 b74Var = (b74) obj4;
            TLRPC.StickerSet stickerSet = b74Var.c;
            if (longSparseIntArray.indexOfKey(stickerSet.id) < 0) {
                longSparseIntArray.append(stickerSet.id, 1);
                arrayList.add(k74.i(b74Var.a, b74Var, stickerSet.id == d84Var.d));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        b94 b94Var = (b94) this.b;
        ArrayList arrayList = (ArrayList) obj;
        String M0 = on6.M0(2131743511, null);
        zqc zqcVar = new zqc(2);
        zqcVar.m = M0;
        zqcVar.k = R.raw.topics_top;
        arrayList.add(zqcVar);
        zqc i = zqc.i(1, on6.M0(2131743514, null));
        i.N(b94Var.c);
        arrayList.add(i);
        if (b94Var.c) {
            arrayList.add(zqc.E(null));
            arrayList.add(zqc.v(on6.M0(2131743510, null)));
            gp3 gp3Var = new gp3(b94Var, (byte) 7);
            int i2 = z84.b;
            zqc M = zqc.M(z84.class);
            M.d = 2;
            M.H = gp3Var;
            M.A = b94Var.e ? 2 : b94Var.d ? 0 : 1;
            arrayList.add(M);
            arrayList.add(zqc.E(on6.M0(2131743509, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        pd4 pd4Var = (pd4) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(zqc.k((LinearLayout) pd4Var.T1));
        arrayList.add(nd4.i(on6.M0(2131750826, null), on6.M0(2131750827, null), R.drawable.msg_gift_premium));
        arrayList.add(nd4.i(on6.M0(2131750824, null), cm.G2(cm.Q2(on6.M0(2131750825, null), -1, 0, new b24((Object) pd4Var, (byte) 12), null), true), R.drawable.msg_bot));
        arrayList.add(nd4.i(on6.M0(2131750822, null), on6.M0(2131750823, null), R.drawable.menu_unlock));
        arrayList.add(nd4.i(on6.M0(2131750820, null), on6.M0(2131750821, null), R.drawable.menu_feature_paid));
        arrayList.add(zqc.F(cm.M(68.0f)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rvc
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
                ub2 ub2Var = (ub2) this.b;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = ub2Var.J;
                f3c f3cVar = ub2Var.e;
                if (f3cVar != null && ub2Var.f != null) {
                    arrayList.add(zqc.j(1, f3cVar));
                    arrayList.add(zqc.l(2, ub2Var.f));
                    int i5 = ub2Var.c0;
                    if (i5 == 1 || i5 == 0 || ub2Var.a) {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            View view = (View) arrayList2.get(i6);
                            arrayList.add(((Boolean) ub2Var.K.get(i6)).booleanValue() ? zqc.l(i6 + 100, view) : zqc.j(i6 + 100, view));
                        }
                        break;
                    }
                }
                break;
            case 1:
                ic2 ic2Var = (ic2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    d51.b0(ic2Var).g0(tL_error, false);
                }
                cm.E2(ic2Var.n0);
                cm.E2(ic2Var.k0);
                cm.E2(ic2Var.m0);
                break;
            case 2:
                ki2 ki2Var = (ki2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    ki2Var.getMessagesController().Z3(updates, false);
                    break;
                }
                break;
            case 3:
                cm.g3(new ni2((mj2) this.b, (byte) 1), 1000L);
                break;
            case 4:
                qj2 qj2Var = (qj2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                ksc kscVar = (ksc) obj2;
                kscVar.J = true;
                arrayList3.add(zqc.l(-5, qj2Var.U1));
                TL_account.TL_connectedBot tL_connectedBot = qj2Var.R1;
                if (tL_connectedBot != null) {
                    if (TLObject.hasFlag(tL_connectedBot.flags, 1) || TLObject.hasFlag(tL_connectedBot.flags, 2) || TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                        arrayList3.add(zqc.v(on6.M0(2131745157, null)));
                        if (TLObject.hasFlag(tL_connectedBot.flags, 1)) {
                            arrayList3.add(zqc.f(on6.M0(2131745154, null), tL_connectedBot.device, 1));
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                            i = 2;
                            arrayList3.add(zqc.f(on6.M0(2131745153, null), tL_connectedBot.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, i)) {
                            arrayList3.add(zqc.f(on6.M0(2131745155, null), on6.x(tL_connectedBot.date, false), 3));
                        }
                        arrayList3.add(zqc.E(null));
                    }
                    kscVar.V();
                    arrayList3.add(zqc.v(on6.M0(2131752794, null)));
                    zqc y = zqc.y(-1, on6.M0(2131752756, null));
                    y.N(qj2Var.Z1);
                    arrayList3.add(y);
                    int i7 = qj2.e2;
                    zqc y2 = zqc.y(-2, on6.M0(2131752751, null));
                    y2.N(!qj2Var.Z1);
                    arrayList3.add(y2);
                    kscVar.U();
                    arrayList3.add(zqc.E(null));
                    u61 u61Var = qj2Var.T1;
                    if (u61Var != null) {
                        u61Var.a(arrayList3, kscVar, true);
                    }
                    arrayList3.add(zqc.E(on6.M0(2131752793, null)));
                    break;
                }
                break;
            case 5:
                final zj2 zj2Var = (zj2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                ksc kscVar2 = (ksc) obj2;
                LongSparseArray longSparseArray = zj2Var.R;
                String M0 = on6.M0(2131752758, null);
                String M02 = on6.M0(2131752757, null);
                zqc zqcVar = new zqc(2);
                zqcVar.m = M0;
                zqcVar.p = M02;
                zqcVar.n = "tg_superplaceholders_android_2";
                zqcVar.o = "🤖🏝️";
                zqcVar.A = v18.E1;
                arrayList4.add(zqcVar);
                if (zj2Var.Q != null) {
                    kscVar2.V();
                    long j = zj2Var.Q.id;
                    zqc zqcVar2 = new zqc(13);
                    zqcVar2.y = j;
                    zqcVar2.N(true);
                    zqcVar2.E = new View.OnClickListener() { // from class: uj2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b7 = b6;
                            zj2 zj2Var2 = zj2Var;
                            switch (b7) {
                                case 0:
                                    zj2Var2.Q = null;
                                    zj2Var2.c.k3.O(true);
                                    zj2Var2.h0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights = zj2Var2.N;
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
                                    zj2Var2.c.k3.O(true);
                                    zj2Var2.h0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights2 = zj2Var2.N;
                                    if (!tL_businessBotRights2.edit_name || !tL_businessBotRights2.edit_bio || !tL_businessBotRights2.edit_profile_photo || !tL_businessBotRights2.edit_username) {
                                        zj2Var2.g0(-14, true, new sj2(zj2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights2.edit_username = false;
                                        tL_businessBotRights2.edit_profile_photo = false;
                                        tL_businessBotRights2.edit_bio = false;
                                        tL_businessBotRights2.edit_name = false;
                                        zj2Var2.c.k3.O(true);
                                        zj2Var2.h0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = zj2Var2.N;
                                    if (!tL_businessBotRights3.view_gifts || !tL_businessBotRights3.sell_gifts || !tL_businessBotRights3.change_gift_settings || !tL_businessBotRights3.transfer_and_upgrade_gifts || !tL_businessBotRights3.transfer_stars) {
                                        zj2Var2.g0(-17, true, new sj2(zj2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights3.transfer_stars = false;
                                        tL_businessBotRights3.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights3.change_gift_settings = false;
                                        tL_businessBotRights3.sell_gifts = false;
                                        tL_businessBotRights3.view_gifts = false;
                                        zj2Var2.c.k3.O(true);
                                        zj2Var2.h0(true);
                                        break;
                                    }
                                default:
                                    zj2Var2.N.manage_stories = !r4.manage_stories;
                                    zj2Var2.c.k3.O(true);
                                    zj2Var2.h0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(zqcVar2);
                    kscVar2.U();
                    b = 1;
                } else {
                    kscVar2.V();
                    arrayList4.add(zqc.k(zj2Var.e));
                    longSparseArray.clear();
                    int i8 = 0;
                    byte b7 = 0;
                    while (i8 < zj2Var.d.d.size()) {
                        TLObject tLObject = (TLObject) zj2Var.d.d.get(i8);
                        if (tLObject instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) tLObject;
                            if (user.bot) {
                                byte b8 = b5;
                                i2 = i8;
                                long j2 = user.id;
                                String str = zj2Var.H;
                                b3 = b8;
                                zqc zqcVar3 = new zqc(13);
                                zqcVar3.y = j2;
                                zqcVar3.o = str;
                                arrayList4.add(zqcVar3);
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
                    for (int i9 = 0; i9 < zj2Var.d.e.size(); i9++) {
                        TLObject tLObject2 = (TLObject) zj2Var.d.e.get(i9);
                        if (tLObject2 instanceof TLRPC.User) {
                            TLRPC.User user2 = (TLRPC.User) tLObject2;
                            if (user2.bot) {
                                long j3 = user2.id;
                                String str2 = zj2Var.H;
                                zqc zqcVar4 = new zqc(13);
                                zqcVar4.y = j3;
                                zqcVar4.o = str2;
                                arrayList4.add(zqcVar4);
                                longSparseArray.put(user2.id, user2);
                                b7 = b;
                            }
                        }
                    }
                    if (longSparseArray.size() > 0 || !(!TextUtils.isEmpty(zj2Var.f.getText().toString()) || zj2Var.d.e() || zj2Var.y)) {
                        b2 = b7;
                    } else {
                        arrayList4.add(zqc.k(zj2Var.n));
                        b2 = b;
                    }
                    zj2Var.h.setVisibility(b2 != 0 ? 0 : 8);
                    kscVar2.U();
                }
                arrayList4.add(zqc.E(on6.M0(2131752790, null)));
                kscVar2.V();
                zqc v = zqc.v(on6.M0(2131752794, null));
                v.g = zj2Var.Q != null ? b : 0;
                arrayList4.add(v);
                zqc y3 = zqc.y(-1, on6.M0(2131752756, null));
                y3.N(zj2Var.M);
                y3.g = zj2Var.Q != null ? b : 0;
                arrayList4.add(y3);
                zqc y4 = zqc.y(-2, on6.M0(2131752751, null));
                y4.N(!zj2Var.M);
                y4.g = zj2Var.Q != null ? b : 0;
                arrayList4.add(y4);
                kscVar2.U();
                arrayList4.add(zqc.E(null));
                zj2Var.w.a(arrayList4, kscVar2, zj2Var.Q != null ? b : 0);
                arrayList4.add(zqc.E(on6.M0(2131752793, null)));
                if (zj2Var.Q != null) {
                    kscVar2.V();
                    arrayList4.add(zqc.v(on6.M0(2131752783, null)));
                    String M03 = on6.M0(2131752770, null);
                    StringBuilder sb = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights = zj2Var.N;
                    sb.append((tL_businessBotRights.reply ? 1 : 0) + 1 + (tL_businessBotRights.read_messages ? 1 : 0) + (tL_businessBotRights.delete_sent_messages ? 1 : 0) + (tL_businessBotRights.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    zqc o = zqc.o(-4, M03, sb.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights2 = zj2Var.N;
                    o.N((tL_businessBotRights2.reply && tL_businessBotRights2.read_messages && tL_businessBotRights2.delete_received_messages && tL_businessBotRights2.delete_sent_messages) ? b : 0);
                    o.f = !zj2Var.T;
                    boolean z2 = b;
                    final byte b9 = z2 ? (byte) 1 : (byte) 0;
                    o.E = new View.OnClickListener() { // from class: uj2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b9;
                            zj2 zj2Var2 = zj2Var;
                            switch (b72) {
                                case 0:
                                    zj2Var2.Q = null;
                                    zj2Var2.c.k3.O(true);
                                    zj2Var2.h0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = zj2Var2.N;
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
                                    zj2Var2.c.k3.O(true);
                                    zj2Var2.h0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = zj2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        zj2Var2.g0(-14, true, new sj2(zj2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        zj2Var2.c.k3.O(true);
                                        zj2Var2.h0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = zj2Var2.N;
                                    if (!tL_businessBotRights32.view_gifts || !tL_businessBotRights32.sell_gifts || !tL_businessBotRights32.change_gift_settings || !tL_businessBotRights32.transfer_and_upgrade_gifts || !tL_businessBotRights32.transfer_stars) {
                                        zj2Var2.g0(-17, true, new sj2(zj2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights32.transfer_stars = false;
                                        tL_businessBotRights32.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights32.change_gift_settings = false;
                                        tL_businessBotRights32.sell_gifts = false;
                                        tL_businessBotRights32.view_gifts = false;
                                        zj2Var2.c.k3.O(true);
                                        zj2Var2.h0(true);
                                        break;
                                    }
                                default:
                                    zj2Var2.N.manage_stories = !r4.manage_stories;
                                    zj2Var2.c.k3.O(true);
                                    zj2Var2.h0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o);
                    if (zj2Var.T) {
                        zqc A = zqc.A(-5, on6.M0(2131752772, null));
                        A.N(z2);
                        A.g = false;
                        A.i = z2 ? 1 : 0;
                        arrayList4.add(A);
                        zqc A2 = zqc.A(-6, on6.M0(2131752771, null));
                        A2.N(zj2Var.N.reply);
                        A2.i = z2 ? 1 : 0;
                        arrayList4.add(A2);
                        zqc A3 = zqc.A(-7, on6.M0(2131752773, null));
                        A3.N(zj2Var.N.read_messages);
                        A3.i = z2 ? 1 : 0;
                        arrayList4.add(A3);
                        zqc A4 = zqc.A(-8, on6.M0(2131752774, null));
                        A4.N(zj2Var.N.delete_sent_messages);
                        A4.i = z2 ? 1 : 0;
                        arrayList4.add(A4);
                        zqc A5 = zqc.A(-9, on6.M0(2131752775, null));
                        A5.N(zj2Var.N.delete_received_messages);
                        A5.i = z2 ? 1 : 0;
                        arrayList4.add(A5);
                    }
                    String M04 = on6.M0(2131752766, null);
                    StringBuilder sb2 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights3 = zj2Var.N;
                    sb2.append((tL_businessBotRights3.edit_name ? 1 : 0) + (tL_businessBotRights3.edit_bio ? 1 : 0) + (tL_businessBotRights3.edit_profile_photo ? 1 : 0) + (tL_businessBotRights3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    zqc o2 = zqc.o(-10, M04, sb2.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights4 = zj2Var.N;
                    o2.N(tL_businessBotRights4.edit_name && tL_businessBotRights4.edit_bio && tL_businessBotRights4.edit_profile_photo && tL_businessBotRights4.edit_username);
                    o2.f = !zj2Var.U;
                    final byte b10 = 2;
                    o2.E = new View.OnClickListener() { // from class: uj2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b10;
                            zj2 zj2Var2 = zj2Var;
                            switch (b72) {
                                case 0:
                                    zj2Var2.Q = null;
                                    zj2Var2.c.k3.O(true);
                                    zj2Var2.h0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = zj2Var2.N;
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
                                    zj2Var2.c.k3.O(true);
                                    zj2Var2.h0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = zj2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        zj2Var2.g0(-14, true, new sj2(zj2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        zj2Var2.c.k3.O(true);
                                        zj2Var2.h0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = zj2Var2.N;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        zj2Var2.g0(-17, true, new sj2(zj2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        zj2Var2.c.k3.O(true);
                                        zj2Var2.h0(true);
                                        break;
                                    }
                                default:
                                    zj2Var2.N.manage_stories = !r4.manage_stories;
                                    zj2Var2.c.k3.O(true);
                                    zj2Var2.h0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o2);
                    if (zj2Var.U) {
                        zqc A6 = zqc.A(-11, on6.M0(2131752768, null));
                        A6.N(zj2Var.N.edit_name);
                        A6.i = 1;
                        arrayList4.add(A6);
                        zqc A7 = zqc.A(-12, on6.M0(2131752769, null));
                        A7.N(zj2Var.N.edit_bio);
                        A7.i = 1;
                        arrayList4.add(A7);
                        zqc A8 = zqc.A(-13, on6.M0(2131752767, null));
                        A8.N(zj2Var.N.edit_profile_photo);
                        A8.i = 1;
                        arrayList4.add(A8);
                        zqc A9 = zqc.A(-14, on6.M0(2131752765, null));
                        A9.N(zj2Var.N.edit_username);
                        A9.i = 1;
                        arrayList4.add(A9);
                    }
                    String M05 = on6.M0(2131752782, null);
                    StringBuilder sb3 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights5 = zj2Var.N;
                    sb3.append((tL_businessBotRights5.view_gifts ? 1 : 0) + (tL_businessBotRights5.sell_gifts ? 1 : 0) + (tL_businessBotRights5.change_gift_settings ? 1 : 0) + (tL_businessBotRights5.transfer_and_upgrade_gifts ? 1 : 0) + (tL_businessBotRights5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    zqc o3 = zqc.o(-15, M05, sb3.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights6 = zj2Var.N;
                    o3.N(tL_businessBotRights6.view_gifts && tL_businessBotRights6.sell_gifts && tL_businessBotRights6.change_gift_settings && tL_businessBotRights6.transfer_and_upgrade_gifts && tL_businessBotRights6.transfer_stars);
                    o3.f = !zj2Var.V;
                    final byte b11 = 3;
                    o3.E = new View.OnClickListener() { // from class: uj2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b11;
                            zj2 zj2Var2 = zj2Var;
                            switch (b72) {
                                case 0:
                                    zj2Var2.Q = null;
                                    zj2Var2.c.k3.O(true);
                                    zj2Var2.h0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = zj2Var2.N;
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
                                    zj2Var2.c.k3.O(true);
                                    zj2Var2.h0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = zj2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        zj2Var2.g0(-14, true, new sj2(zj2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        zj2Var2.c.k3.O(true);
                                        zj2Var2.h0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = zj2Var2.N;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        zj2Var2.g0(-17, true, new sj2(zj2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        zj2Var2.c.k3.O(true);
                                        zj2Var2.h0(true);
                                        break;
                                    }
                                default:
                                    zj2Var2.N.manage_stories = !r4.manage_stories;
                                    zj2Var2.c.k3.O(true);
                                    zj2Var2.h0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o3);
                    if (zj2Var.V) {
                        zqc A10 = zqc.A(-16, on6.M0(2131752777, null));
                        A10.N(zj2Var.N.view_gifts);
                        A10.i = 1;
                        arrayList4.add(A10);
                        zqc A11 = zqc.A(-17, on6.M0(2131752781, null));
                        A11.N(zj2Var.N.sell_gifts);
                        A11.i = 1;
                        arrayList4.add(A11);
                        zqc A12 = zqc.A(-18, on6.M0(2131752780, null));
                        A12.N(zj2Var.N.change_gift_settings);
                        A12.i = 1;
                        arrayList4.add(A12);
                        zqc A13 = zqc.A(-19, on6.M0(2131752779, null));
                        A13.N(zj2Var.N.transfer_and_upgrade_gifts);
                        A13.i = 1;
                        arrayList4.add(A13);
                        zqc A14 = zqc.A(-20, on6.M0(2131752778, null));
                        A14.N(zj2Var.N.transfer_stars);
                        A14.i = 1;
                        arrayList4.add(A14);
                    }
                    zqc o4 = zqc.o(-21, on6.M0(2131752764, null), "");
                    o4.N(zj2Var.N.manage_stories);
                    final byte b12 = 4;
                    o4.E = new View.OnClickListener() { // from class: uj2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b12;
                            zj2 zj2Var2 = zj2Var;
                            switch (b72) {
                                case 0:
                                    zj2Var2.Q = null;
                                    zj2Var2.c.k3.O(true);
                                    zj2Var2.h0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = zj2Var2.N;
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
                                    zj2Var2.c.k3.O(true);
                                    zj2Var2.h0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = zj2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        zj2Var2.g0(-14, true, new sj2(zj2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        zj2Var2.c.k3.O(true);
                                        zj2Var2.h0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = zj2Var2.N;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        zj2Var2.g0(-17, true, new sj2(zj2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        zj2Var2.c.k3.O(true);
                                        zj2Var2.h0(true);
                                        break;
                                    }
                                default:
                                    zj2Var2.N.manage_stories = !r4.manage_stories;
                                    zj2Var2.c.k3.O(true);
                                    zj2Var2.h0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o4);
                    kscVar2.U();
                    arrayList4.add(zqc.D(-4, null));
                    arrayList4.add(zqc.D(-5, null));
                    arrayList4.add(zqc.D(-6, null));
                    arrayList4.add(zqc.D(-7, null));
                    break;
                }
                break;
            case 6:
                ((lu4) this.b).T(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                break;
            case 7:
                zq2 zq2Var = (zq2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                arrayList5.add(zqc.G(0, cm.M(12.0f)));
                arrayList5.add(zqc.j(1, zq2Var.T1));
                arrayList5.add(zqc.G(2, cm.M(12.0f)));
                arrayList5.add(zqc.u(3, on6.M0(2131751906, null)));
                zq2Var.W1 = arrayList5.size();
                String M06 = on6.M0(2131751905, null);
                boolean z3 = zq2Var.V1;
                zqc z4 = zqc.z(v18.g2, M06, on6.M0(z3 ? 2131751904 : 2131751903, null));
                z4.N(!zq2Var.S1);
                arrayList5.add(z4);
                zqc z5 = zqc.z(v18.f2, on6.M0(2131751909, null), on6.M0(z3 ? 2131751908 : 2131751907, null));
                z5.N(zq2Var.S1);
                arrayList5.add(z5);
                arrayList5.add(zqc.D(6, on6.M0(2131751910, null)));
                break;
            case 8:
                ((ArrayList) obj).add(zqc.j(0, ((or2) this.b).R1));
                break;
            case 9:
                ((yr2) this.b).w.c((ArrayList) obj);
                break;
            case 10:
                yx2 yx2Var = (yx2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                TLRPC.User X1 = yx2Var.getMessagesController().X1(Long.valueOf(yx2Var.L));
                arrayList6.add(zqc.k(yx2Var.Z));
                arrayList6.add(zqc.k(yx2Var.b));
                arrayList6.add(zqc.k(yx2Var.c));
                if (TextUtils.isEmpty(yx2Var.i0())) {
                    arrayList6.add(zqc.E(cm.J2(cm.V2(on6.M0(2131748084, null)), muc.k(X1, true), "%1$s")));
                } else if (yx2Var.O) {
                    arrayList6.add(zqc.E(cm.V2(on6.a0("MobileVisibleInfo", null, 2131748083, muc.k(X1, true)))));
                } else {
                    arrayList6.add(zqc.E(null));
                }
                if (yx2Var.M && yx2Var.O) {
                    zqc i10 = zqc.i(2, on6.M0(2131754440, null));
                    i10.N(yx2Var.b0);
                    arrayList6.add(i10);
                    arrayList6.add(zqc.E(on6.a0(null, null, 2131754439, muc.k(X1, true))));
                }
                arrayList6.add(zqc.k(yx2Var.d));
                arrayList6.add(zqc.E(on6.M0(2131754387, null)));
                if (!yx2Var.M) {
                    TLRPC.UserFull Y1 = yx2Var.getMessagesController().Y1(yx2Var.L);
                    if (Y1 != null && Y1.birthday == null) {
                        arrayList6.add(zqc.k(yx2Var.J));
                    }
                    arrayList6.add(zqc.k(yx2Var.y));
                    arrayList6.add(zqc.k(yx2Var.H));
                    if (X1 != null && (userProfilePhoto = X1.photo) != null && userProfilePhoto.personal) {
                        arrayList6.add(zqc.k(yx2Var.I));
                    }
                    arrayList6.add(zqc.E(null));
                    zqc e = zqc.e(1, on6.M0(2131751511, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(zqc.E(null));
                if (yx2Var.c0) {
                    cm.f3(new ox2(yx2Var, X1, b6));
                    yx2Var.c0 = false;
                    cm.g3(new mx2(yx2Var, b5), 200L);
                    break;
                }
                break;
            case 11:
                ((n03) this.b).f((Bitmap) obj, (Bitmap) obj2);
                break;
            case 12:
                j03 j03Var = (j03) this.b;
                CharSequence charSequence = (CharSequence) obj;
                yvc yvcVar = (yvc) obj2;
                n03 n03Var = j03Var.a;
                l03 l03Var = n03Var.l;
                if (l03Var != null) {
                    l03Var.m(charSequence, TextUtils.join("", n03Var.o), yvcVar != null ? new py1(j03Var, yvcVar, b4) : null);
                    if (yvcVar == null) {
                        n03Var.d();
                        break;
                    }
                }
                break;
            case 13:
                n23 n23Var = (n23) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                ArrayList arrayList8 = n23Var.U1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int M = cm.M(13.0f) + ((cm.q.y - a.getCurrentActionBarHeight()) - cm.M(68.0f));
                    int M2 = cm.M(88.0f) + n23Var.f2;
                    arrayList7.add(zqc.G(0, M2));
                    int i11 = M - M2;
                    int size = arrayList8.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj3 = arrayList8.get(i12);
                        i12++;
                        for (TLRPC.TL_help_country tL_help_country : (List) n23Var.T1.get((String) obj3)) {
                            if (TextUtils.isEmpty(n23Var.W1) || nja.W0(tL_help_country, cm.L3(n23Var.W1).toLowerCase())) {
                                i11 -= cm.M(44.0f);
                                boolean containsKey = n23Var.d2.containsKey(tL_help_country.iso2);
                                int i13 = m23.b;
                                zqc M3 = zqc.M(m23.class);
                                M3.m = tL_help_country.iso2;
                                M3.H = tL_help_country;
                                M3.e = containsKey;
                                arrayList7.add(M3);
                            }
                        }
                    }
                    arrayList7.add(zqc.G(1, Math.max(0, i11)));
                    break;
                }
                break;
            case 14:
                g53 g53Var = (g53) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                arrayList9.add(zqc.k(g53Var.R1));
                arrayList9.add(zqc.E(null));
                ArrayList arrayList10 = g53Var.U1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    arrayList9.add(zqc.v(on6.M0(2131749174, null)));
                    while (b6 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(b6);
                        l.getClass();
                        TLRPC.User X12 = ep7.s1(g53Var.a).X1(l);
                        if (X12 == null) {
                            break;
                        } else {
                            int i14 = xja.b;
                            zqc M4 = zqc.M(xja.class);
                            M4.H = X12;
                            M4.N(g53Var.V1.contains(l));
                            arrayList9.add(M4);
                            b6++;
                        }
                    }
                    break;
                }
                break;
            case 15:
                v53 v53Var = (v53) this.b;
                ArrayList arrayList11 = (ArrayList) obj;
                t1 t1Var = v53Var.a2;
                t1 t1Var2 = t1Var;
                if (t1Var == null) {
                    Context context = v53Var.getContext();
                    f6c f6cVar = v53Var.K0;
                    t1 t1Var3 = new t1((byte) 6, context, false);
                    t1Var3.setOrientation(1);
                    ei9 ei9Var = new ei9(context);
                    ei9Var.setAutoRepeat(true);
                    ei9Var.f(R.raw.utyan_streaming, v18.w1, v18.w1, null);
                    ei9Var.d();
                    t1Var3.addView(ei9Var, zdf.t(v18.w1, v18.w1, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(cm.o());
                    textView.setText(on6.a0(null, null, 2131743958, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    m7c.X(textView, j6c.A6, f6cVar);
                    t1Var3.addView(textView, zdf.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    m7c.X(textView2, j6c.d5, f6cVar);
                    textView2.setText(on6.a0(null, null, 2131742754, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    t1Var3.addView(textView2, zdf.t(-2, -2, 1, 28, 0, 28, 17));
                    v53Var.a2 = t1Var3;
                    t1Var2 = t1Var3;
                }
                arrayList11.add(zqc.k(t1Var2));
                arrayList11.add(zqc.E(null));
                arrayList11.add(zqc.v(on6.M0(2131742949, null)));
                String str3 = v53Var.V1;
                String M07 = on6.M0(2131742950, null);
                int i15 = u53.b;
                zqc M5 = zqc.M(u53.class);
                M5.m = str3;
                M5.o = M07;
                M5.j = false;
                M5.g = false;
                arrayList11.add(M5);
                SpannableStringBuilder spannableStringBuilder = v53Var.X1;
                String M08 = on6.M0(2131742951, null);
                zqc M6 = zqc.M(u53.class);
                M6.m = spannableStringBuilder;
                M6.o = M08;
                M6.j = true;
                M6.g = false;
                arrayList11.add(M6);
                arrayList11.add(zqc.E(v53Var.Z1 ? on6.M0(v53Var.R1 ? 2131742946 : 2131742947, null) : null));
                break;
            case 16:
                q83 q83Var = (q83) this.b;
                TL_wallet.currencyRates currencyrates = (TL_wallet.currencyRates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    le9.s(tL_error2.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    break;
                } else {
                    Utilities.d.b(new p83(q83Var, currencyrates, b6));
                    break;
                }
            case 17:
                bp3 bp3Var = (bp3) this.b;
                bp3Var.U1 = (Long) obj;
                bp3Var.z5();
                break;
            case 18:
                ((Runnable) this.b).run();
                break;
            case 19:
                final tp3 tp3Var = (tp3) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                int i16 = tp3Var.T;
                gp3 gp3Var = tp3Var.n0;
                sp3 sp3Var = tp3Var.W;
                ArrayList arrayList13 = tp3Var.Z;
                boolean z6 = tp3Var.V;
                HashSet hashSet = new HashSet();
                if (TextUtils.isEmpty(tp3Var.k0)) {
                    ArrayList arrayList14 = l47.d0(i16).p1;
                    ArrayList arrayList15 = new ArrayList();
                    if (arrayList14 != null) {
                        for (int i17 = 0; i17 < arrayList14.size(); i17++) {
                            TLRPC.User X13 = ep7.s1(i16).X1(Long.valueOf(gl3.n(((TLRPC.TL_topPeer) arrayList14.get(i17)).peer)));
                            if (X13 != null && X13.bot) {
                                arrayList15.add(X13);
                            }
                        }
                    }
                    tp3Var.d0 = arrayList12.size();
                    if (!arrayList15.isEmpty() && !z6) {
                        if (arrayList15.size() > 5) {
                            arrayList12.add(zqc.t(on6.M0(2131745424, null), on6.M0(tp3Var.a0 ? 2131744938 : 2131744937, null), new View.OnClickListener() { // from class: qp3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b13 = b5;
                                    tp3 tp3Var2 = tp3Var;
                                    switch (b13) {
                                        case 0:
                                            tp3Var2.b0 = !tp3Var2.b0;
                                            tp3Var2.O(true);
                                            break;
                                        default:
                                            tp3Var2.a0 = !tp3Var2.a0;
                                            tp3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        } else {
                            arrayList12.add(zqc.s(on6.M0(2131745424, null)));
                        }
                        for (int i18 = 0; i18 < arrayList15.size() && (i18 < 5 || tp3Var.a0); i18++) {
                            TLRPC.User user3 = (TLRPC.User) arrayList15.get(i18);
                            if (!hashSet.contains(Long.valueOf(user3.id))) {
                                hashSet.add(Long.valueOf(user3.id));
                                zqc x = zqc.x(user3);
                                x.r = true;
                                x.u = true;
                                x.I = gp3Var;
                                arrayList12.add(x);
                            }
                        }
                    }
                    hashSet.clear();
                    tp3Var.e0 = arrayList12.size();
                    ArrayList arrayList16 = sp3Var.h;
                    if (!arrayList16.isEmpty()) {
                        if (!z6) {
                            arrayList12.add(zqc.s(on6.M0(2131745423, null)));
                        }
                        boolean z7 = false;
                        while (i4 < arrayList16.size()) {
                            TLRPC.User user4 = (TLRPC.User) arrayList16.get(i4);
                            if (!hashSet.contains(Long.valueOf(user4.id))) {
                                hashSet.add(Long.valueOf(user4.id));
                                zqc x2 = zqc.x(user4);
                                x2.r = true;
                                x2.s = true;
                                x2.u = true;
                                x2.I = gp3Var;
                                arrayList12.add(x2);
                                z7 = true;
                            }
                            i4++;
                            z7 = z7;
                        }
                        if (sp3Var.c || !sp3Var.e) {
                            arrayList12.add(zqc.p(29));
                            arrayList12.add(zqc.p(29));
                            arrayList12.add(zqc.p(29));
                        }
                        z = z7 ? 1 : 0;
                    } else if (sp3Var.c || !sp3Var.e) {
                        if (!z6) {
                            arrayList12.add(zqc.p(30));
                        }
                        arrayList12.add(zqc.p(29));
                        arrayList12.add(zqc.p(29));
                        arrayList12.add(zqc.p(29));
                        arrayList12.add(zqc.p(29));
                    }
                    if (z) {
                        arrayList12.add(zqc.E(tp3Var.c0));
                        break;
                    }
                } else {
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.addAll(tp3Var.X);
                    arrayList17.addAll(tp3Var.Y);
                    if (!arrayList17.isEmpty()) {
                        if (arrayList17.size() <= 5 || arrayList13.isEmpty() || z6) {
                            arrayList12.add(zqc.s(on6.M0(2131745426, null)));
                        } else {
                            arrayList12.add(zqc.t(on6.M0(2131745426, null), on6.M0(tp3Var.b0 ? 2131744938 : 2131744937, null), new View.OnClickListener() { // from class: qp3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b13 = b6;
                                    tp3 tp3Var2 = tp3Var;
                                    switch (b13) {
                                        case 0:
                                            tp3Var2.b0 = !tp3Var2.b0;
                                            tp3Var2.O(true);
                                            break;
                                        default:
                                            tp3Var2.a0 = !tp3Var2.a0;
                                            tp3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        }
                        int size2 = arrayList17.size();
                        if (!tp3Var.b0 && !arrayList13.isEmpty() && !z6) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i19 = 0; i19 < size2; i19++) {
                            zqc x3 = zqc.x((TLObject) arrayList17.get(i19));
                            x3.u = true;
                            x3.I = gp3Var;
                            arrayList12.add(x3);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z6) {
                        arrayList12.add(zqc.s(on6.M0(2131745360, null)));
                        int size3 = arrayList13.size();
                        while (i3 < size3) {
                            Object obj4 = arrayList13.get(i3);
                            i3++;
                            zqc zqcVar5 = new zqc(33);
                            zqcVar5.H = (ug7) obj4;
                            arrayList12.add(zqcVar5);
                        }
                        if (tp3Var.h0) {
                            arrayList12.add(zqc.p(1));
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
                e24 e24Var = (e24) this.b;
                String str4 = (String) obj;
                v24 v24Var = e24Var.r;
                v24Var.k1 = str4;
                v24Var.l1 = ((Integer) obj2).intValue();
                e24Var.c.G(str4);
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
