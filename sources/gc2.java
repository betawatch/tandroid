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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gc2 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gc2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void b(Object obj, Object obj2) {
        final gea geaVar = (gea) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = geaVar.V;
        ArrayList arrayList3 = geaVar.b0;
        int i = geaVar.T;
        final byte b = 0;
        int i2 = 0;
        final byte b2 = 1;
        if (TextUtils.isEmpty(geaVar.h0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    arrayList.add(zae.t(oo6.M0(2131745301, null), oo6.M0(geaVar.a0 ? 2131744896 : 2131744895, null), new View.OnClickListener() { // from class: rq3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b;
                            gea geaVar2 = geaVar;
                            switch (b3) {
                                case 0:
                                    geaVar2.a0 = !geaVar2.a0;
                                    geaVar2.O(true);
                                    if (geaVar2.a0) {
                                        an.x1(geaVar2.j0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                                default:
                                    geaVar2.Z = !geaVar2.Z;
                                    geaVar2.O(true);
                                    if (geaVar2.Z) {
                                        an.x1(geaVar2.j0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                            }
                        }
                    }));
                } else {
                    arrayList.add(zae.s(oo6.M0(2131745301, null)));
                }
                int size = arrayList3.size();
                if (!geaVar.a0) {
                    size = Math.min(5, size);
                }
                for (int i3 = 0; i3 < size; i3++) {
                    zae x = zae.x((TLObject) arrayList3.get(i3));
                    x.J = true;
                    arrayList.add(x);
                }
            }
            HashMap hashMap = wp7.w1(i).W4;
            xo7 xo7Var = hashMap == null ? null : (xo7) hashMap.get(0L);
            if (xo7Var == null) {
                arrayList.add(zae.p(30));
                arrayList.add(zae.p(29));
                arrayList.add(zae.p(29));
                arrayList.add(zae.p(29));
                arrayList.add(zae.p(29));
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = xo7Var.b;
            int size2 = arrayList5.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj3 = arrayList5.get(i4);
                i4++;
                TLObject tLObject = (TLObject) obj3;
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(chat.id));
                    if (xg2.r0(chat) && (O0 == null || xg2.r0(O0))) {
                        arrayList4.add(chat);
                    }
                }
            }
            if (!arrayList4.isEmpty()) {
                arrayList.add(zae.s(oo6.M0(2131745273, null)));
            }
            int size3 = arrayList4.size();
            while (i2 < size3) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                arrayList.add(zae.x((TLRPC.Chat) obj4));
            }
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = geaVar.W;
        int size4 = arrayList7.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj5 = arrayList7.get(i5);
            i5++;
            TLRPC.Chat chat2 = (TLRPC.Chat) obj5;
            TLRPC.Chat O02 = wp7.w1(i).O0(Long.valueOf(chat2.id));
            if (xg2.r0(chat2) && (O02 == null || xg2.r0(O02))) {
                arrayList6.add(chat2);
            }
        }
        ArrayList arrayList8 = geaVar.X;
        int size5 = arrayList8.size();
        int i6 = 0;
        while (i6 < size5) {
            Object obj6 = arrayList8.get(i6);
            i6++;
            TLRPC.Chat chat3 = (TLRPC.Chat) obj6;
            TLRPC.Chat O03 = wp7.w1(i).O0(Long.valueOf(chat3.id));
            if (xg2.r0(chat3) && (O03 == null || xg2.r0(O03))) {
                arrayList6.add(chat3);
            }
        }
        ArrayList arrayList9 = geaVar.Y;
        int size6 = arrayList9.size();
        int i7 = 0;
        while (i7 < size6) {
            Object obj7 = arrayList9.get(i7);
            i7++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj7;
            TLRPC.Chat O04 = wp7.w1(i).O0(Long.valueOf(chat4.id));
            if (xg2.r0(chat4) && (O04 == null || xg2.r0(O04))) {
                arrayList6.add(chat4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() <= 5 || arrayList2.isEmpty()) {
                arrayList.add(zae.s(oo6.M0(2131745376, null)));
            } else {
                arrayList.add(zae.t(oo6.M0(2131745376, null), oo6.M0(geaVar.Z ? 2131744896 : 2131744895, null), new View.OnClickListener() { // from class: rq3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        gea geaVar2 = geaVar;
                        switch (b3) {
                            case 0:
                                geaVar2.a0 = !geaVar2.a0;
                                geaVar2.O(true);
                                if (geaVar2.a0) {
                                    an.x1(geaVar2.j0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                            default:
                                geaVar2.Z = !geaVar2.Z;
                                geaVar2.O(true);
                                if (geaVar2.Z) {
                                    an.x1(geaVar2.j0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                        }
                    }
                }));
            }
            int size7 = arrayList6.size();
            if (!geaVar.Z && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i8 = 0; i8 < size7; i8++) {
                arrayList.add(zae.x((TLObject) arrayList6.get(i8)));
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.add(zae.s(oo6.M0(2131745318, null)));
        int size8 = arrayList2.size();
        while (b < size8) {
            Object obj8 = arrayList2.get(b);
            zae zaeVar = new zae(33);
            zaeVar.H = (hh7) obj8;
            arrayList.add(zaeVar);
            b++;
        }
        if (geaVar.e0) {
            arrayList.add(zae.p(1));
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) obj2;
        eea eeaVar = (eea) ((xr3) this.b);
        yp3 yp3Var = eeaVar.M0;
        an.x1(yp3Var.getParentActivity().getCurrentFocus());
        w66 L = w66.L(yp3Var, (qb9) obj);
        if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info) || !TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
            w66 M = L.M();
            M.b(R.drawable.ic_ab_back, oo6.M0(2131753710, null), new rq1(L, (byte) 8), false);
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
            L.b(R.drawable.msg_channel, oo6.M0(2131744701, null), new s30(L, M, (byte) 11), false);
        }
        L.b(R.drawable.msg_info, oo6.M0(2131754939, null), new m59((Object) eeaVar, (Object) yp3Var, (Object) eeaVar.N0, (Object) L, (byte) 13), false);
        L.b(R.drawable.msg_block2, oo6.M0(2131745796, null), new m59((Object) eeaVar, (Object) yp3Var, (Object) tL_sponsoredPeer, (Object) L, (byte) 14), false);
        L.k();
        L.b(R.drawable.msg_cancel, oo6.M0(2131745884, null), new dg9((Object) eeaVar, (Object) yp3Var, (Object) L, (byte) 21), false);
        L.Y(oo6.a0 ? 3 : 5);
        L.q0 = true;
        L.t = false;
        L.c0();
    }

    private final void d(Object obj, Object obj2) {
        m34 m34Var = (m34) this.b;
        String str = (String) obj;
        x34 x34Var = m34Var.s;
        x34Var.k1 = str;
        x34Var.l1 = ((Integer) obj2).intValue();
        m34Var.c.D(str);
    }

    private final void e(Object obj, Object obj2) {
        i94 i94Var = (i94) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        r84 r84Var = i94Var.V1;
        if (r84Var == null || !(r84Var.getDrawable() instanceof xv2)) {
            return;
        }
        xv2 xv2Var = (xv2) i94Var.V1.getDrawable();
        int intValue = num.intValue();
        int intValue2 = num2.intValue();
        yv2 yv2Var = xv2Var.c;
        if (yv2Var.a != intValue) {
            yv2 yv2Var2 = xv2Var.g;
            if (yv2Var2 != null) {
                xv2Var.c = yv2Var2;
                yv2Var = yv2Var2;
            }
            if (yv2Var.a != intValue) {
                yv2Var = new yv2(intValue, yv2Var.b ? 1 : 0);
            }
            xv2Var.g = yv2Var;
            go goVar = xv2Var.e;
            if (goVar != null) {
                goVar.f(true, 0.0f);
            }
        }
        yv2 yv2Var3 = xv2Var.d;
        if (yv2Var3.a != intValue2) {
            yv2 yv2Var4 = xv2Var.h;
            if (yv2Var4 != null) {
                xv2Var.d = yv2Var4;
                yv2Var3 = yv2Var4;
            }
            if (yv2Var3.a != intValue2) {
                yv2Var3 = new yv2(intValue2, yv2Var3.b ? 1 : 0);
            }
            xv2Var.h = yv2Var3;
            go goVar2 = xv2Var.f;
            if (goVar2 != null) {
                goVar2.f(true, 0.0f);
            }
        }
        xv2Var.invalidateSelf();
        String str = (String) i94Var.V1.getTag();
        if (num.intValue() == -1 && num2.intValue() == -1) {
            o24.j.remove(str);
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(num.intValue() >= 0 ? (String) zv2.a.get(num.intValue()) : "");
            sb.append("\u200d");
            sb.append(num2.intValue() >= 0 ? (String) zv2.a.get(num2.intValue()) : "");
            o24.j.put(str, sb.toString());
        }
        o24.r();
    }

    private final void f(Object obj, Object obj2) {
        i84 i84Var = (i84) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = i84Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            b84 b84Var = (b84) obj3;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = b84Var.b;
            if (tL_messages_stickerSet != null) {
                boolean z = tL_messages_stickerSet.set.id == i84Var.d;
                int i2 = k84.b;
                zae M = zae.M(k84.class);
                long j = tL_messages_stickerSet.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = tL_messages_stickerSet;
                M.e = z;
                arrayList.add(M);
            } else {
                TLRPC.StickerSetCovered stickerSetCovered = b84Var.a;
                if (stickerSetCovered != null) {
                    arrayList.add(k84.i(stickerSetCovered, b84Var, stickerSetCovered.set.id == i84Var.d));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        d94 d94Var = (d94) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = d94Var.I;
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
                boolean z = tL_messages_stickerSet.set.id == d94Var.d;
                int i2 = k84.b;
                zae M = zae.M(k84.class);
                long j = tL_messages_stickerSet.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = tL_messages_stickerSet;
                M.e = z;
                arrayList.add(M);
            }
        }
        ArrayList arrayList3 = d94Var.N;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            b84 b84Var = (b84) obj4;
            TLRPC.StickerSet stickerSet = b84Var.c;
            if (longSparseIntArray.indexOfKey(stickerSet.id) < 0) {
                longSparseIntArray.append(stickerSet.id, 1);
                arrayList.add(k84.i(b84Var.a, b84Var, stickerSet.id == d94Var.d));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        ba4 ba4Var = (ba4) this.b;
        ArrayList arrayList = (ArrayList) obj;
        String M0 = oo6.M0(2131743438, null);
        zae zaeVar = new zae(2);
        zaeVar.m = M0;
        zaeVar.k = R.raw.topics_top;
        arrayList.add(zaeVar);
        zae i = zae.i(1, oo6.M0(2131743441, null));
        i.N(ba4Var.c);
        arrayList.add(i);
        if (ba4Var.c) {
            arrayList.add(zae.E(null));
            arrayList.add(zae.v(oo6.M0(2131743437, null)));
            dq3 dq3Var = new dq3(ba4Var, (byte) 7);
            int i2 = z94.b;
            zae M = zae.M(z94.class);
            M.d = 2;
            M.H = dq3Var;
            M.A = ba4Var.e ? 2 : ba4Var.d ? 0 : 1;
            arrayList.add(M);
            arrayList.add(zae.E(oo6.M0(2131743436, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        xp5 xp5Var = (xp5) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(zae.k(xp5Var.S1));
        arrayList.add(ke4.i(oo6.M0(2131750790, null), oo6.M0(2131750791, null), R.drawable.msg_gift_premium));
        arrayList.add(ke4.i(oo6.M0(2131750788, null), an.I2(an.S2(oo6.M0(2131750789, null), -1, 0, new f24((Object) xp5Var, (byte) 15), null), true), R.drawable.msg_bot));
        arrayList.add(ke4.i(oo6.M0(2131750786, null), oo6.M0(2131750787, null), R.drawable.menu_unlock));
        arrayList.add(ke4.i(oo6.M0(2131750784, null), oo6.M0(2131750785, null), R.drawable.menu_feature_paid));
        arrayList.add(zae.F(an.M(68.0f)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xfe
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
                mc2 mc2Var = (mc2) this.b;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = mc2Var.J;
                cnd cndVar = mc2Var.e;
                if (cndVar != null && mc2Var.f != null) {
                    arrayList.add(zae.j(1, cndVar));
                    arrayList.add(zae.l(2, mc2Var.f));
                    int i4 = mc2Var.c0;
                    if (i4 == 1 || i4 == 0 || mc2Var.a) {
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            View view = (View) arrayList2.get(i5);
                            arrayList.add(((Boolean) mc2Var.K.get(i5)).booleanValue() ? zae.l(i5 + 100, view) : zae.j(i5 + 100, view));
                        }
                        break;
                    }
                }
                break;
            case 1:
                bd2 bd2Var = (bd2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    w51.b0(bd2Var).g0(tL_error, false);
                }
                an.F2(bd2Var.o0);
                an.F2(bd2Var.l0);
                an.F2(bd2Var.n0);
                break;
            case 2:
                ej2 ej2Var = (ej2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    ej2Var.getMessagesController().f4(updates, false);
                    break;
                }
                break;
            case 3:
                an.i3(new hj2((gk2) this.b, (byte) 1), 1000L);
                break;
            case 4:
                kk2 kk2Var = (kk2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                kce kceVar = (kce) obj2;
                kceVar.J = true;
                arrayList3.add(zae.l(-5, kk2Var.U1));
                TL_account.TL_connectedBot tL_connectedBot = kk2Var.R1;
                if (tL_connectedBot != null) {
                    if (TLObject.hasFlag(tL_connectedBot.flags, 1) || TLObject.hasFlag(tL_connectedBot.flags, 2) || TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                        arrayList3.add(zae.v(oo6.M0(2131745115, null)));
                        if (TLObject.hasFlag(tL_connectedBot.flags, 1)) {
                            arrayList3.add(zae.f(oo6.M0(2131745112, null), tL_connectedBot.device, 1));
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                            i = 2;
                            arrayList3.add(zae.f(oo6.M0(2131745111, null), tL_connectedBot.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, i)) {
                            arrayList3.add(zae.f(oo6.M0(2131745113, null), oo6.x(tL_connectedBot.date, false), 3));
                        }
                        arrayList3.add(zae.E(null));
                    }
                    kceVar.V();
                    arrayList3.add(zae.v(oo6.M0(2131752762, null)));
                    zae y = zae.y(-1, oo6.M0(2131752724, null));
                    y.N(kk2Var.Z1);
                    arrayList3.add(y);
                    int i6 = kk2.e2;
                    zae y2 = zae.y(-2, oo6.M0(2131752719, null));
                    y2.N(!kk2Var.Z1);
                    arrayList3.add(y2);
                    kceVar.U();
                    arrayList3.add(zae.E(null));
                    n71 n71Var = kk2Var.T1;
                    if (n71Var != null) {
                        n71Var.a(arrayList3, kceVar, true);
                    }
                    arrayList3.add(zae.E(oo6.M0(2131752761, null)));
                    break;
                }
                break;
            case 5:
                final tk2 tk2Var = (tk2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                kce kceVar2 = (kce) obj2;
                LongSparseArray longSparseArray = tk2Var.R;
                String M0 = oo6.M0(2131752726, null);
                String M02 = oo6.M0(2131752725, null);
                zae zaeVar = new zae(2);
                zaeVar.m = M0;
                zaeVar.p = M02;
                zaeVar.n = "tg_superplaceholders_android_2";
                zaeVar.o = "🤖🏝️";
                zaeVar.A = q28.E1;
                arrayList4.add(zaeVar);
                if (tk2Var.Q != null) {
                    kceVar2.V();
                    long j = tk2Var.Q.id;
                    zae zaeVar2 = new zae(13);
                    zaeVar2.y = j;
                    zaeVar2.N(true);
                    zaeVar2.E = new View.OnClickListener() { // from class: ok2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b6 = b5;
                            tk2 tk2Var2 = tk2Var;
                            switch (b6) {
                                case 0:
                                    tk2Var2.Q = null;
                                    tk2Var2.c.j3.O(true);
                                    tk2Var2.i0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights = tk2Var2.N;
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
                                    tk2Var2.c.j3.O(true);
                                    tk2Var2.i0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights2 = tk2Var2.N;
                                    if (!tL_businessBotRights2.edit_name || !tL_businessBotRights2.edit_bio || !tL_businessBotRights2.edit_profile_photo || !tL_businessBotRights2.edit_username) {
                                        tk2Var2.h0(-14, true, new mk2(tk2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights2.edit_username = false;
                                        tL_businessBotRights2.edit_profile_photo = false;
                                        tL_businessBotRights2.edit_bio = false;
                                        tL_businessBotRights2.edit_name = false;
                                        tk2Var2.c.j3.O(true);
                                        tk2Var2.i0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = tk2Var2.N;
                                    if (!tL_businessBotRights3.view_gifts || !tL_businessBotRights3.sell_gifts || !tL_businessBotRights3.change_gift_settings || !tL_businessBotRights3.transfer_and_upgrade_gifts || !tL_businessBotRights3.transfer_stars) {
                                        tk2Var2.h0(-17, true, new mk2(tk2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights3.transfer_stars = false;
                                        tL_businessBotRights3.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights3.change_gift_settings = false;
                                        tL_businessBotRights3.sell_gifts = false;
                                        tL_businessBotRights3.view_gifts = false;
                                        tk2Var2.c.j3.O(true);
                                        tk2Var2.i0(true);
                                        break;
                                    }
                                default:
                                    tk2Var2.N.manage_stories = !r4.manage_stories;
                                    tk2Var2.c.j3.O(true);
                                    tk2Var2.i0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(zaeVar2);
                    kceVar2.U();
                    b = 1;
                } else {
                    kceVar2.V();
                    arrayList4.add(zae.k(tk2Var.e));
                    longSparseArray.clear();
                    int i7 = 0;
                    byte b6 = 0;
                    while (i7 < tk2Var.d.d.size()) {
                        TLObject tLObject = (TLObject) tk2Var.d.d.get(i7);
                        if (tLObject instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) tLObject;
                            if (user.bot) {
                                byte b7 = b4;
                                long j2 = user.id;
                                b3 = b7;
                                String str = tk2Var.H;
                                zae zaeVar3 = new zae(13);
                                zaeVar3.y = j2;
                                zaeVar3.o = str;
                                arrayList4.add(zaeVar3);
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
                    for (int i8 = 0; i8 < tk2Var.d.e.size(); i8++) {
                        TLObject tLObject2 = (TLObject) tk2Var.d.e.get(i8);
                        if (tLObject2 instanceof TLRPC.User) {
                            TLRPC.User user2 = (TLRPC.User) tLObject2;
                            if (user2.bot) {
                                long j3 = user2.id;
                                String str2 = tk2Var.H;
                                zae zaeVar4 = new zae(13);
                                zaeVar4.y = j3;
                                zaeVar4.o = str2;
                                arrayList4.add(zaeVar4);
                                longSparseArray.put(user2.id, user2);
                                b6 = b;
                            }
                        }
                    }
                    if (longSparseArray.size() > 0 || !(!TextUtils.isEmpty(tk2Var.f.getText().toString()) || tk2Var.d.e() || tk2Var.y)) {
                        b2 = b6;
                    } else {
                        arrayList4.add(zae.k(tk2Var.n));
                        b2 = b;
                    }
                    tk2Var.h.setVisibility(b2 != 0 ? 0 : 8);
                    kceVar2.U();
                }
                arrayList4.add(zae.E(oo6.M0(2131752758, null)));
                kceVar2.V();
                zae v = zae.v(oo6.M0(2131752762, null));
                v.g = tk2Var.Q != null ? b : 0;
                arrayList4.add(v);
                zae y3 = zae.y(-1, oo6.M0(2131752724, null));
                y3.N(tk2Var.M);
                y3.g = tk2Var.Q != null ? b : 0;
                arrayList4.add(y3);
                zae y4 = zae.y(-2, oo6.M0(2131752719, null));
                y4.N(!tk2Var.M);
                y4.g = tk2Var.Q != null ? b : 0;
                arrayList4.add(y4);
                kceVar2.U();
                arrayList4.add(zae.E(null));
                tk2Var.w.a(arrayList4, kceVar2, tk2Var.Q != null ? b : 0);
                arrayList4.add(zae.E(oo6.M0(2131752761, null)));
                if (tk2Var.Q != null) {
                    kceVar2.V();
                    arrayList4.add(zae.v(oo6.M0(2131752751, null)));
                    String M03 = oo6.M0(2131752738, null);
                    StringBuilder sb = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights = tk2Var.N;
                    sb.append((tL_businessBotRights.reply ? 1 : 0) + 1 + (tL_businessBotRights.read_messages ? 1 : 0) + (tL_businessBotRights.delete_sent_messages ? 1 : 0) + (tL_businessBotRights.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    zae o = zae.o(-4, M03, sb.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights2 = tk2Var.N;
                    o.N((tL_businessBotRights2.reply && tL_businessBotRights2.read_messages && tL_businessBotRights2.delete_received_messages && tL_businessBotRights2.delete_sent_messages) ? b : 0);
                    o.f = !tk2Var.T;
                    boolean z2 = b;
                    final byte b8 = z2 ? (byte) 1 : (byte) 0;
                    o.E = new View.OnClickListener() { // from class: ok2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b8;
                            tk2 tk2Var2 = tk2Var;
                            switch (b62) {
                                case 0:
                                    tk2Var2.Q = null;
                                    tk2Var2.c.j3.O(true);
                                    tk2Var2.i0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = tk2Var2.N;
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
                                    tk2Var2.c.j3.O(true);
                                    tk2Var2.i0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = tk2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        tk2Var2.h0(-14, true, new mk2(tk2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        tk2Var2.c.j3.O(true);
                                        tk2Var2.i0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = tk2Var2.N;
                                    if (!tL_businessBotRights32.view_gifts || !tL_businessBotRights32.sell_gifts || !tL_businessBotRights32.change_gift_settings || !tL_businessBotRights32.transfer_and_upgrade_gifts || !tL_businessBotRights32.transfer_stars) {
                                        tk2Var2.h0(-17, true, new mk2(tk2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights32.transfer_stars = false;
                                        tL_businessBotRights32.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights32.change_gift_settings = false;
                                        tL_businessBotRights32.sell_gifts = false;
                                        tL_businessBotRights32.view_gifts = false;
                                        tk2Var2.c.j3.O(true);
                                        tk2Var2.i0(true);
                                        break;
                                    }
                                default:
                                    tk2Var2.N.manage_stories = !r4.manage_stories;
                                    tk2Var2.c.j3.O(true);
                                    tk2Var2.i0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o);
                    if (tk2Var.T) {
                        zae A = zae.A(-5, oo6.M0(2131752740, null));
                        A.N(z2);
                        A.g = false;
                        A.i = z2 ? 1 : 0;
                        arrayList4.add(A);
                        zae A2 = zae.A(-6, oo6.M0(2131752739, null));
                        A2.N(tk2Var.N.reply);
                        A2.i = z2 ? 1 : 0;
                        arrayList4.add(A2);
                        zae A3 = zae.A(-7, oo6.M0(2131752741, null));
                        A3.N(tk2Var.N.read_messages);
                        A3.i = z2 ? 1 : 0;
                        arrayList4.add(A3);
                        zae A4 = zae.A(-8, oo6.M0(2131752742, null));
                        A4.N(tk2Var.N.delete_sent_messages);
                        A4.i = z2 ? 1 : 0;
                        arrayList4.add(A4);
                        zae A5 = zae.A(-9, oo6.M0(2131752743, null));
                        A5.N(tk2Var.N.delete_received_messages);
                        A5.i = z2 ? 1 : 0;
                        arrayList4.add(A5);
                    }
                    String M04 = oo6.M0(2131752734, null);
                    StringBuilder sb2 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights3 = tk2Var.N;
                    sb2.append((tL_businessBotRights3.edit_name ? 1 : 0) + (tL_businessBotRights3.edit_bio ? 1 : 0) + (tL_businessBotRights3.edit_profile_photo ? 1 : 0) + (tL_businessBotRights3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    zae o2 = zae.o(-10, M04, sb2.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights4 = tk2Var.N;
                    o2.N(tL_businessBotRights4.edit_name && tL_businessBotRights4.edit_bio && tL_businessBotRights4.edit_profile_photo && tL_businessBotRights4.edit_username);
                    o2.f = !tk2Var.U;
                    final byte b9 = 2;
                    o2.E = new View.OnClickListener() { // from class: ok2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b9;
                            tk2 tk2Var2 = tk2Var;
                            switch (b62) {
                                case 0:
                                    tk2Var2.Q = null;
                                    tk2Var2.c.j3.O(true);
                                    tk2Var2.i0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = tk2Var2.N;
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
                                    tk2Var2.c.j3.O(true);
                                    tk2Var2.i0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = tk2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        tk2Var2.h0(-14, true, new mk2(tk2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        tk2Var2.c.j3.O(true);
                                        tk2Var2.i0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = tk2Var2.N;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        tk2Var2.h0(-17, true, new mk2(tk2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        tk2Var2.c.j3.O(true);
                                        tk2Var2.i0(true);
                                        break;
                                    }
                                default:
                                    tk2Var2.N.manage_stories = !r4.manage_stories;
                                    tk2Var2.c.j3.O(true);
                                    tk2Var2.i0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o2);
                    if (tk2Var.U) {
                        zae A6 = zae.A(-11, oo6.M0(2131752736, null));
                        A6.N(tk2Var.N.edit_name);
                        A6.i = 1;
                        arrayList4.add(A6);
                        zae A7 = zae.A(-12, oo6.M0(2131752737, null));
                        A7.N(tk2Var.N.edit_bio);
                        A7.i = 1;
                        arrayList4.add(A7);
                        zae A8 = zae.A(-13, oo6.M0(2131752735, null));
                        A8.N(tk2Var.N.edit_profile_photo);
                        A8.i = 1;
                        arrayList4.add(A8);
                        zae A9 = zae.A(-14, oo6.M0(2131752733, null));
                        A9.N(tk2Var.N.edit_username);
                        A9.i = 1;
                        arrayList4.add(A9);
                    }
                    String M05 = oo6.M0(2131752750, null);
                    StringBuilder sb3 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights5 = tk2Var.N;
                    sb3.append((tL_businessBotRights5.view_gifts ? 1 : 0) + (tL_businessBotRights5.sell_gifts ? 1 : 0) + (tL_businessBotRights5.change_gift_settings ? 1 : 0) + (tL_businessBotRights5.transfer_and_upgrade_gifts ? 1 : 0) + (tL_businessBotRights5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    zae o3 = zae.o(-15, M05, sb3.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights6 = tk2Var.N;
                    o3.N(tL_businessBotRights6.view_gifts && tL_businessBotRights6.sell_gifts && tL_businessBotRights6.change_gift_settings && tL_businessBotRights6.transfer_and_upgrade_gifts && tL_businessBotRights6.transfer_stars);
                    o3.f = !tk2Var.V;
                    final byte b10 = 3;
                    o3.E = new View.OnClickListener() { // from class: ok2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b10;
                            tk2 tk2Var2 = tk2Var;
                            switch (b62) {
                                case 0:
                                    tk2Var2.Q = null;
                                    tk2Var2.c.j3.O(true);
                                    tk2Var2.i0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = tk2Var2.N;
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
                                    tk2Var2.c.j3.O(true);
                                    tk2Var2.i0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = tk2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        tk2Var2.h0(-14, true, new mk2(tk2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        tk2Var2.c.j3.O(true);
                                        tk2Var2.i0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = tk2Var2.N;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        tk2Var2.h0(-17, true, new mk2(tk2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        tk2Var2.c.j3.O(true);
                                        tk2Var2.i0(true);
                                        break;
                                    }
                                default:
                                    tk2Var2.N.manage_stories = !r4.manage_stories;
                                    tk2Var2.c.j3.O(true);
                                    tk2Var2.i0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o3);
                    if (tk2Var.V) {
                        zae A10 = zae.A(-16, oo6.M0(2131752745, null));
                        A10.N(tk2Var.N.view_gifts);
                        A10.i = 1;
                        arrayList4.add(A10);
                        zae A11 = zae.A(-17, oo6.M0(2131752749, null));
                        A11.N(tk2Var.N.sell_gifts);
                        A11.i = 1;
                        arrayList4.add(A11);
                        zae A12 = zae.A(-18, oo6.M0(2131752748, null));
                        A12.N(tk2Var.N.change_gift_settings);
                        A12.i = 1;
                        arrayList4.add(A12);
                        zae A13 = zae.A(-19, oo6.M0(2131752747, null));
                        A13.N(tk2Var.N.transfer_and_upgrade_gifts);
                        A13.i = 1;
                        arrayList4.add(A13);
                        zae A14 = zae.A(-20, oo6.M0(2131752746, null));
                        A14.N(tk2Var.N.transfer_stars);
                        A14.i = 1;
                        arrayList4.add(A14);
                    }
                    zae o4 = zae.o(-21, oo6.M0(2131752732, null), "");
                    o4.N(tk2Var.N.manage_stories);
                    final byte b11 = 4;
                    o4.E = new View.OnClickListener() { // from class: ok2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b11;
                            tk2 tk2Var2 = tk2Var;
                            switch (b62) {
                                case 0:
                                    tk2Var2.Q = null;
                                    tk2Var2.c.j3.O(true);
                                    tk2Var2.i0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = tk2Var2.N;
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
                                    tk2Var2.c.j3.O(true);
                                    tk2Var2.i0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = tk2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        tk2Var2.h0(-14, true, new mk2(tk2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        tk2Var2.c.j3.O(true);
                                        tk2Var2.i0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = tk2Var2.N;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        tk2Var2.h0(-17, true, new mk2(tk2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        tk2Var2.c.j3.O(true);
                                        tk2Var2.i0(true);
                                        break;
                                    }
                                default:
                                    tk2Var2.N.manage_stories = !r4.manage_stories;
                                    tk2Var2.c.j3.O(true);
                                    tk2Var2.i0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o4);
                    kceVar2.U();
                    arrayList4.add(zae.D(-4, null));
                    arrayList4.add(zae.D(-5, null));
                    arrayList4.add(zae.D(-6, null));
                    arrayList4.add(zae.D(-7, null));
                    break;
                }
                break;
            case 6:
                ((ts4) this.b).Z(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                break;
            case 7:
                tr2 tr2Var = (tr2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                arrayList5.add(zae.G(0, an.M(12.0f)));
                arrayList5.add(zae.j(1, tr2Var.T1));
                arrayList5.add(zae.G(2, an.M(12.0f)));
                arrayList5.add(zae.u(3, oo6.M0(2131751870, null)));
                tr2Var.W1 = arrayList5.size();
                String M06 = oo6.M0(2131751869, null);
                boolean z3 = tr2Var.V1;
                zae z4 = zae.z(q28.g2, M06, oo6.M0(z3 ? 2131751868 : 2131751867, null));
                z4.N(!tr2Var.S1);
                arrayList5.add(z4);
                zae z5 = zae.z(q28.f2, oo6.M0(2131751873, null), oo6.M0(z3 ? 2131751872 : 2131751871, null));
                z5.N(tr2Var.S1);
                arrayList5.add(z5);
                arrayList5.add(zae.D(6, oo6.M0(2131751874, null)));
                break;
            case 8:
                ((ArrayList) obj).add(zae.j(0, ((is2) this.b).R1));
                break;
            case 9:
                ((ts2) this.b).w.c((ArrayList) obj);
                break;
            case 10:
                sy2 sy2Var = (sy2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                TLRPC.User b22 = sy2Var.getMessagesController().b2(Long.valueOf(sy2Var.L));
                arrayList6.add(zae.k(sy2Var.Z));
                arrayList6.add(zae.k(sy2Var.b));
                arrayList6.add(zae.k(sy2Var.c));
                if (TextUtils.isEmpty(sy2Var.j0())) {
                    arrayList6.add(zae.E(an.L2(an.X2(oo6.M0(2131748043, null)), nee.k(b22, true), "%1$s")));
                } else if (sy2Var.O) {
                    arrayList6.add(zae.E(an.X2(oo6.a0("MobileVisibleInfo", null, 2131748042, nee.k(b22, true)))));
                } else {
                    arrayList6.add(zae.E(null));
                }
                if (sy2Var.M && sy2Var.O) {
                    zae i9 = zae.i(2, oo6.M0(2131754440, null));
                    i9.N(sy2Var.b0);
                    arrayList6.add(i9);
                    arrayList6.add(zae.E(oo6.a0(null, null, 2131754439, nee.k(b22, true))));
                }
                arrayList6.add(zae.k(sy2Var.d));
                arrayList6.add(zae.E(oo6.M0(2131754387, null)));
                if (!sy2Var.M) {
                    TLRPC.UserFull c2 = sy2Var.getMessagesController().c2(sy2Var.L);
                    if (c2 != null && c2.birthday == null) {
                        arrayList6.add(zae.k(sy2Var.J));
                    }
                    arrayList6.add(zae.k(sy2Var.y));
                    arrayList6.add(zae.k(sy2Var.H));
                    if (b22 != null && (userProfilePhoto = b22.photo) != null && userProfilePhoto.personal) {
                        arrayList6.add(zae.k(sy2Var.I));
                    }
                    arrayList6.add(zae.E(null));
                    zae e = zae.e(1, oo6.M0(2131751475, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(zae.E(null));
                if (sy2Var.c0) {
                    an.h3(new iy2(sy2Var, b22, b5));
                    sy2Var.c0 = false;
                    an.i3(new gy2(sy2Var, b4), 200L);
                    break;
                }
                break;
            case 11:
                ((g13) this.b).f((Bitmap) obj, (Bitmap) obj2);
                break;
            case 12:
                c13 c13Var = (c13) this.b;
                CharSequence charSequence = (CharSequence) obj;
                ege egeVar = (ege) obj2;
                g13 g13Var = c13Var.a;
                e13 e13Var = g13Var.l;
                if (e13Var != null) {
                    e13Var.q(charSequence, TextUtils.join("", g13Var.o), egeVar != null ? new ow1(c13Var, egeVar, (byte) 14) : null);
                    if (egeVar == null) {
                        g13Var.d();
                        break;
                    }
                }
                break;
            case 13:
                g33 g33Var = (g33) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                ArrayList arrayList8 = g33Var.U1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int M = an.M(13.0f) + ((an.q.y - a.getCurrentActionBarHeight()) - an.M(68.0f));
                    int M2 = an.M(88.0f) + g33Var.f2;
                    arrayList7.add(zae.G(0, M2));
                    int i10 = M - M2;
                    int size = arrayList8.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj3 = arrayList8.get(i11);
                        i11++;
                        for (TLRPC.TL_help_country tL_help_country : (List) g33Var.T1.get((String) obj3)) {
                            if (TextUtils.isEmpty(g33Var.W1) || yja.X0(tL_help_country, an.N3(g33Var.W1).toLowerCase())) {
                                i10 -= an.M(44.0f);
                                boolean containsKey = g33Var.d2.containsKey(tL_help_country.iso2);
                                int i12 = f33.b;
                                zae M3 = zae.M(f33.class);
                                M3.m = tL_help_country.iso2;
                                M3.H = tL_help_country;
                                M3.e = containsKey;
                                arrayList7.add(M3);
                            }
                        }
                    }
                    arrayList7.add(zae.G(1, Math.max(0, i10)));
                    break;
                }
                break;
            case 14:
                a63 a63Var = (a63) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                arrayList9.add(zae.k(a63Var.R1));
                arrayList9.add(zae.E(null));
                ArrayList arrayList10 = a63Var.U1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    arrayList9.add(zae.v(oo6.M0(2131749131, null)));
                    while (b5 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(b5);
                        l.getClass();
                        TLRPC.User b23 = wp7.w1(a63Var.a).b2(l);
                        if (b23 == null) {
                            break;
                        } else {
                            int i13 = ika.b;
                            zae M4 = zae.M(ika.class);
                            M4.H = b23;
                            M4.N(a63Var.V1.contains(l));
                            arrayList9.add(M4);
                            b5++;
                        }
                    }
                    break;
                }
                break;
            case 15:
                p63 p63Var = (p63) this.b;
                ArrayList arrayList11 = (ArrayList) obj;
                t1 t1Var = p63Var.a2;
                t1 t1Var2 = t1Var;
                if (t1Var == null) {
                    Context context = p63Var.getContext();
                    bqd bqdVar = p63Var.K0;
                    t1 t1Var3 = new t1((byte) 6, context, false);
                    t1Var3.setOrientation(1);
                    ti9 ti9Var = new ti9(context);
                    ti9Var.setAutoRepeat(true);
                    ti9Var.f(R.raw.utyan_streaming, q28.w1, q28.w1, null);
                    ti9Var.d();
                    t1Var3.addView(ti9Var, hyg.t(q28.w1, q28.w1, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(an.o());
                    textView.setText(oo6.a0(null, null, 2131743887, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    hrd.X(textView, fqd.A6, bqdVar);
                    t1Var3.addView(textView, hyg.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    hrd.X(textView2, fqd.d5, bqdVar);
                    textView2.setText(oo6.a0(null, null, 2131742681, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    t1Var3.addView(textView2, hyg.t(-2, -2, 1, 28, 0, 28, 17));
                    p63Var.a2 = t1Var3;
                    t1Var2 = t1Var3;
                }
                arrayList11.add(zae.k(t1Var2));
                arrayList11.add(zae.E(null));
                arrayList11.add(zae.v(oo6.M0(2131742876, null)));
                String str3 = p63Var.V1;
                String M07 = oo6.M0(2131742877, null);
                int i14 = o63.b;
                zae M5 = zae.M(o63.class);
                M5.m = str3;
                M5.o = M07;
                M5.j = false;
                M5.g = false;
                arrayList11.add(M5);
                SpannableStringBuilder spannableStringBuilder = p63Var.X1;
                String M08 = oo6.M0(2131742878, null);
                zae M6 = zae.M(o63.class);
                M6.m = spannableStringBuilder;
                M6.o = M08;
                M6.j = true;
                M6.g = false;
                arrayList11.add(M6);
                arrayList11.add(zae.E(p63Var.Z1 ? oo6.M0(p63Var.R1 ? 2131742873 : 2131742874, null) : null));
                break;
            case 16:
                k93 k93Var = (k93) this.b;
                umc umcVar = (umc) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    dd9.r(tL_error2.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    break;
                } else {
                    Utilities.d.b(new j93(k93Var, umcVar, b5));
                    break;
                }
            case 17:
                yp3 yp3Var = (yp3) this.b;
                yp3Var.U1 = (Long) obj;
                yp3Var.y5();
                break;
            case 18:
                ((Runnable) this.b).run();
                break;
            case 19:
                final qq3 qq3Var = (qq3) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                int i15 = qq3Var.T;
                dq3 dq3Var = qq3Var.n0;
                pq3 pq3Var = qq3Var.W;
                ArrayList arrayList13 = qq3Var.Z;
                boolean z6 = qq3Var.V;
                HashSet hashSet = new HashSet();
                if (TextUtils.isEmpty(qq3Var.k0)) {
                    ArrayList arrayList14 = c57.e0(i15).p1;
                    ArrayList arrayList15 = new ArrayList();
                    if (arrayList14 != null) {
                        for (int i16 = 0; i16 < arrayList14.size(); i16++) {
                            TLRPC.User b24 = wp7.w1(i15).b2(Long.valueOf(cm3.n(((l8c) arrayList14.get(i16)).peer)));
                            if (b24 != null && b24.bot) {
                                arrayList15.add(b24);
                            }
                        }
                    }
                    qq3Var.d0 = arrayList12.size();
                    if (!arrayList15.isEmpty() && !z6) {
                        if (arrayList15.size() > 5) {
                            arrayList12.add(zae.t(oo6.M0(2131745382, null), oo6.M0(qq3Var.a0 ? 2131744896 : 2131744895, null), new View.OnClickListener() { // from class: nq3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b12 = b4;
                                    qq3 qq3Var2 = qq3Var;
                                    switch (b12) {
                                        case 0:
                                            qq3Var2.b0 = !qq3Var2.b0;
                                            qq3Var2.O(true);
                                            break;
                                        default:
                                            qq3Var2.a0 = !qq3Var2.a0;
                                            qq3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        } else {
                            arrayList12.add(zae.s(oo6.M0(2131745382, null)));
                        }
                        int i17 = 0;
                        for (int i18 = 5; i17 < arrayList15.size() && (i17 < i18 || qq3Var.a0); i18 = 5) {
                            TLRPC.User user3 = (TLRPC.User) arrayList15.get(i17);
                            if (!hashSet.contains(Long.valueOf(user3.id))) {
                                hashSet.add(Long.valueOf(user3.id));
                                zae x = zae.x(user3);
                                x.r = true;
                                x.u = true;
                                x.I = dq3Var;
                                arrayList12.add(x);
                            }
                            i17++;
                        }
                    }
                    hashSet.clear();
                    qq3Var.e0 = arrayList12.size();
                    ArrayList arrayList16 = pq3Var.h;
                    if (!arrayList16.isEmpty()) {
                        if (!z6) {
                            arrayList12.add(zae.s(oo6.M0(2131745381, null)));
                        }
                        boolean z7 = false;
                        while (i3 < arrayList16.size()) {
                            TLRPC.User user4 = (TLRPC.User) arrayList16.get(i3);
                            if (!hashSet.contains(Long.valueOf(user4.id))) {
                                hashSet.add(Long.valueOf(user4.id));
                                zae x2 = zae.x(user4);
                                x2.r = true;
                                x2.s = true;
                                x2.u = true;
                                x2.I = dq3Var;
                                arrayList12.add(x2);
                                z7 = true;
                            }
                            i3++;
                            z7 = z7;
                        }
                        if (pq3Var.c || !pq3Var.e) {
                            arrayList12.add(zae.p(29));
                            arrayList12.add(zae.p(29));
                            arrayList12.add(zae.p(29));
                        }
                        z = z7 ? 1 : 0;
                    } else if (pq3Var.c || !pq3Var.e) {
                        if (!z6) {
                            arrayList12.add(zae.p(30));
                        }
                        arrayList12.add(zae.p(29));
                        arrayList12.add(zae.p(29));
                        arrayList12.add(zae.p(29));
                        arrayList12.add(zae.p(29));
                    }
                    if (z) {
                        arrayList12.add(zae.E(qq3Var.c0));
                        break;
                    }
                } else {
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.addAll(qq3Var.X);
                    arrayList17.addAll(qq3Var.Y);
                    if (!arrayList17.isEmpty()) {
                        if (arrayList17.size() <= 5 || arrayList13.isEmpty() || z6) {
                            arrayList12.add(zae.s(oo6.M0(2131745384, null)));
                        } else {
                            arrayList12.add(zae.t(oo6.M0(2131745384, null), oo6.M0(qq3Var.b0 ? 2131744896 : 2131744895, null), new View.OnClickListener() { // from class: nq3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b12 = b5;
                                    qq3 qq3Var2 = qq3Var;
                                    switch (b12) {
                                        case 0:
                                            qq3Var2.b0 = !qq3Var2.b0;
                                            qq3Var2.O(true);
                                            break;
                                        default:
                                            qq3Var2.a0 = !qq3Var2.a0;
                                            qq3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        }
                        int size2 = arrayList17.size();
                        if (!qq3Var.b0 && !arrayList13.isEmpty() && !z6) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i19 = 0; i19 < size2; i19++) {
                            zae x3 = zae.x((TLObject) arrayList17.get(i19));
                            x3.u = true;
                            x3.I = dq3Var;
                            arrayList12.add(x3);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z6) {
                        arrayList12.add(zae.s(oo6.M0(2131745318, null)));
                        int size3 = arrayList13.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList13.get(i2);
                            i2++;
                            zae zaeVar5 = new zae(33);
                            zaeVar5.H = (hh7) obj4;
                            arrayList12.add(zaeVar5);
                        }
                        if (qq3Var.h0) {
                            arrayList12.add(zae.p(1));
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
                g34 g34Var = (g34) this.b;
                String str4 = (String) obj;
                x34 x34Var = g34Var.r;
                x34Var.k1 = str4;
                x34Var.l1 = ((Integer) obj2).intValue();
                g34Var.c.G(str4);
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
