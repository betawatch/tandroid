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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ga2 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ga2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void b(Object obj, Object obj2) {
        final g7a g7aVar = (g7a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = g7aVar.V;
        ArrayList arrayList3 = g7aVar.b0;
        int i = g7aVar.T;
        final byte b = 0;
        int i2 = 0;
        final byte b2 = 1;
        if (TextUtils.isEmpty(g7aVar.h0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    arrayList.add(v6f.t(fj6.M0(2131745268, null), fj6.M0(g7aVar.a0 ? 2131744863 : 2131744862, null), new View.OnClickListener() { // from class: tn3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b;
                            g7a g7aVar2 = g7aVar;
                            switch (b3) {
                                case 0:
                                    g7aVar2.a0 = !g7aVar2.a0;
                                    g7aVar2.O(true);
                                    if (g7aVar2.a0) {
                                        nm.x1(g7aVar2.j0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                                default:
                                    g7aVar2.Z = !g7aVar2.Z;
                                    g7aVar2.O(true);
                                    if (g7aVar2.Z) {
                                        nm.x1(g7aVar2.j0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                            }
                        }
                    }));
                } else {
                    arrayList.add(v6f.s(fj6.M0(2131745268, null)));
                }
                int size = arrayList3.size();
                if (!g7aVar.a0) {
                    size = Math.min(5, size);
                }
                for (int i3 = 0; i3 < size; i3++) {
                    v6f x = v6f.x((TLObject) arrayList3.get(i3));
                    x.J = true;
                    arrayList.add(x);
                }
            }
            HashMap hashMap = mk7.w1(i).W4;
            nj7 nj7Var = hashMap == null ? null : (nj7) hashMap.get(0L);
            if (nj7Var == null) {
                arrayList.add(v6f.p(30));
                arrayList.add(v6f.p(29));
                arrayList.add(v6f.p(29));
                arrayList.add(v6f.p(29));
                arrayList.add(v6f.p(29));
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = nj7Var.b;
            int size2 = arrayList5.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj3 = arrayList5.get(i4);
                i4++;
                TLObject tLObject = (TLObject) obj3;
                if (tLObject instanceof bxb) {
                    bxb bxbVar = (bxb) tLObject;
                    bxb O0 = mk7.w1(i).O0(Long.valueOf(bxbVar.id));
                    if (qe2.r0(bxbVar) && (O0 == null || qe2.r0(O0))) {
                        arrayList4.add(bxbVar);
                    }
                }
            }
            if (!arrayList4.isEmpty()) {
                arrayList.add(v6f.s(fj6.M0(2131745240, null)));
            }
            int size3 = arrayList4.size();
            while (i2 < size3) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                arrayList.add(v6f.x((bxb) obj4));
            }
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = g7aVar.W;
        int size4 = arrayList7.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj5 = arrayList7.get(i5);
            i5++;
            bxb bxbVar2 = (bxb) obj5;
            bxb O02 = mk7.w1(i).O0(Long.valueOf(bxbVar2.id));
            if (qe2.r0(bxbVar2) && (O02 == null || qe2.r0(O02))) {
                arrayList6.add(bxbVar2);
            }
        }
        ArrayList arrayList8 = g7aVar.X;
        int size5 = arrayList8.size();
        int i6 = 0;
        while (i6 < size5) {
            Object obj6 = arrayList8.get(i6);
            i6++;
            bxb bxbVar3 = (bxb) obj6;
            bxb O03 = mk7.w1(i).O0(Long.valueOf(bxbVar3.id));
            if (qe2.r0(bxbVar3) && (O03 == null || qe2.r0(O03))) {
                arrayList6.add(bxbVar3);
            }
        }
        ArrayList arrayList9 = g7aVar.Y;
        int size6 = arrayList9.size();
        int i7 = 0;
        while (i7 < size6) {
            Object obj7 = arrayList9.get(i7);
            i7++;
            bxb bxbVar4 = (bxb) obj7;
            bxb O04 = mk7.w1(i).O0(Long.valueOf(bxbVar4.id));
            if (qe2.r0(bxbVar4) && (O04 == null || qe2.r0(O04))) {
                arrayList6.add(bxbVar4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() <= 5 || arrayList2.isEmpty()) {
                arrayList.add(v6f.s(fj6.M0(2131745343, null)));
            } else {
                arrayList.add(v6f.t(fj6.M0(2131745343, null), fj6.M0(g7aVar.Z ? 2131744863 : 2131744862, null), new View.OnClickListener() { // from class: tn3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        g7a g7aVar2 = g7aVar;
                        switch (b3) {
                            case 0:
                                g7aVar2.a0 = !g7aVar2.a0;
                                g7aVar2.O(true);
                                if (g7aVar2.a0) {
                                    nm.x1(g7aVar2.j0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                            default:
                                g7aVar2.Z = !g7aVar2.Z;
                                g7aVar2.O(true);
                                if (g7aVar2.Z) {
                                    nm.x1(g7aVar2.j0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                        }
                    }
                }));
            }
            int size7 = arrayList6.size();
            if (!g7aVar.Z && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i8 = 0; i8 < size7; i8++) {
                arrayList.add(v6f.x((TLObject) arrayList6.get(i8)));
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.add(v6f.s(fj6.M0(2131745285, null)));
        int size8 = arrayList2.size();
        while (b < size8) {
            Object obj8 = arrayList2.get(b);
            v6f v6fVar = new v6f(33);
            v6fVar.H = (dc7) obj8;
            arrayList.add(v6fVar);
            b++;
        }
        if (g7aVar.e0) {
            arrayList.add(v6f.p(1));
        }
    }

    private final void c(Object obj, Object obj2) {
        vrc vrcVar = (vrc) obj2;
        e7a e7aVar = (e7a) ((yo3) this.b);
        an3 an3Var = e7aVar.M0;
        nm.x1(an3Var.getParentActivity().getCurrentFocus());
        h16 L = h16.L(an3Var, (l59) obj);
        if (!TextUtils.isEmpty(vrcVar.sponsor_info) || !TextUtils.isEmpty(vrcVar.additional_info)) {
            h16 M = L.M();
            M.b(R.drawable.ic_ab_back, fj6.M0(2131753710, null), new hp1(L, (byte) 8), false);
            M.k();
            if (!TextUtils.isEmpty(vrcVar.sponsor_info)) {
                M.p(13, -1, vrcVar.sponsor_info);
            }
            if (!TextUtils.isEmpty(vrcVar.additional_info)) {
                if (!TextUtils.isEmpty(vrcVar.sponsor_info)) {
                    M.k();
                }
                M.p(13, -1, vrcVar.additional_info);
            }
            L.b(R.drawable.msg_channel, fj6.M0(2131744668, null), new d30(L, M, (byte) 11), false);
        }
        L.b(R.drawable.msg_info, fj6.M0(2131754939, null), new pz8((Object) e7aVar, (Object) an3Var, (Object) e7aVar.N0, (Object) L, (byte) 14), false);
        L.b(R.drawable.msg_block2, fj6.M0(2131745763, null), new pz8((Object) e7aVar, (Object) an3Var, (Object) vrcVar, (Object) L, (byte) 15), false);
        L.k();
        L.b(R.drawable.msg_cancel, fj6.M0(2131745851, null), new e49(e7aVar, an3Var, L, (byte) 23), false);
        L.Y(fj6.a0 ? 3 : 5);
        L.q0 = true;
        L.t = false;
        L.c0();
    }

    private final void d(Object obj, Object obj2) {
        l04 l04Var = (l04) this.b;
        String str = (String) obj;
        w04 w04Var = l04Var.s;
        w04Var.k1 = str;
        w04Var.l1 = ((Integer) obj2).intValue();
        l04Var.c.D(str);
    }

    private final void e(Object obj, Object obj2) {
        u54 u54Var = (u54) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        e54 e54Var = u54Var.V1;
        if (e54Var == null || !(e54Var.getDrawable() instanceof kt2)) {
            return;
        }
        kt2 kt2Var = (kt2) u54Var.V1.getDrawable();
        int intValue = num.intValue();
        int intValue2 = num2.intValue();
        lt2 lt2Var = kt2Var.c;
        if (lt2Var.a != intValue) {
            lt2 lt2Var2 = kt2Var.g;
            if (lt2Var2 != null) {
                kt2Var.c = lt2Var2;
                lt2Var = lt2Var2;
            }
            if (lt2Var.a != intValue) {
                lt2Var = new lt2(intValue, lt2Var.b ? 1 : 0);
            }
            kt2Var.g = lt2Var;
            sn snVar = kt2Var.e;
            if (snVar != null) {
                snVar.f(true, 0.0f);
            }
        }
        lt2 lt2Var3 = kt2Var.d;
        if (lt2Var3.a != intValue2) {
            lt2 lt2Var4 = kt2Var.h;
            if (lt2Var4 != null) {
                kt2Var.d = lt2Var4;
                lt2Var3 = lt2Var4;
            }
            if (lt2Var3.a != intValue2) {
                lt2Var3 = new lt2(intValue2, lt2Var3.b ? 1 : 0);
            }
            kt2Var.h = lt2Var3;
            sn snVar2 = kt2Var.f;
            if (snVar2 != null) {
                snVar2.f(true, 0.0f);
            }
        }
        kt2Var.invalidateSelf();
        String str = (String) u54Var.V1.getTag();
        if (num.intValue() == -1 && num2.intValue() == -1) {
            oz3.j.remove(str);
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(num.intValue() >= 0 ? (String) mt2.a.get(num.intValue()) : "");
            sb.append("\u200d");
            sb.append(num2.intValue() >= 0 ? (String) mt2.a.get(num2.intValue()) : "");
            oz3.j.put(str, sb.toString());
        }
        oz3.r();
    }

    private final void f(Object obj, Object obj2) {
        v44 v44Var = (v44) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = v44Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            o44 o44Var = (o44) obj3;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = o44Var.b;
            if (tL_messages_stickerSet != null) {
                boolean z = tL_messages_stickerSet.set.id == v44Var.d;
                int i2 = x44.b;
                v6f M = v6f.M(x44.class);
                long j = tL_messages_stickerSet.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = tL_messages_stickerSet;
                M.e = z;
                arrayList.add(M);
            } else {
                juc jucVar = o44Var.a;
                if (jucVar != null) {
                    arrayList.add(x44.i(jucVar, o44Var, jucVar.set.id == v44Var.d));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        p54 p54Var = (p54) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = p54Var.I;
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
                boolean z = tL_messages_stickerSet.set.id == p54Var.d;
                int i2 = x44.b;
                v6f M = v6f.M(x44.class);
                long j = tL_messages_stickerSet.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = tL_messages_stickerSet;
                M.e = z;
                arrayList.add(M);
            }
        }
        ArrayList arrayList3 = p54Var.N;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            o44 o44Var = (o44) obj4;
            TLRPC.StickerSet stickerSet = o44Var.c;
            if (longSparseIntArray.indexOfKey(stickerSet.id) < 0) {
                longSparseIntArray.append(stickerSet.id, 1);
                arrayList.add(x44.i(o44Var.a, o44Var, stickerSet.id == p54Var.d));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        n64 n64Var = (n64) this.b;
        ArrayList arrayList = (ArrayList) obj;
        String M0 = fj6.M0(2131743404, null);
        v6f v6fVar = new v6f(2);
        v6fVar.m = M0;
        v6fVar.k = R.raw.topics_top;
        arrayList.add(v6fVar);
        v6f i = v6f.i(1, fj6.M0(2131743407, null));
        i.N(n64Var.c);
        arrayList.add(i);
        if (n64Var.c) {
            arrayList.add(v6f.E(null));
            arrayList.add(v6f.v(fj6.M0(2131743403, null)));
            fn3 fn3Var = new fn3(n64Var, (byte) 7);
            int i2 = l64.b;
            v6f M = v6f.M(l64.class);
            M.d = 2;
            M.H = fn3Var;
            M.A = n64Var.e ? 2 : n64Var.d ? 0 : 1;
            arrayList.add(M);
            arrayList.add(v6f.E(fj6.M0(2131743402, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        vp2 vp2Var = (vp2) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(v6f.k((LinearLayout) vp2Var.T1));
        arrayList.add(xa4.i(fj6.M0(2131750790, null), fj6.M0(2131750791, null), R.drawable.msg_gift_premium));
        arrayList.add(xa4.i(fj6.M0(2131750788, null), nm.I2(nm.S2(fj6.M0(2131750789, null), -1, 0, new xy3((Object) vp2Var, (byte) 17), null), true), R.drawable.msg_bot));
        arrayList.add(xa4.i(fj6.M0(2131750786, null), fj6.M0(2131750787, null), R.drawable.menu_unlock));
        arrayList.add(xa4.i(fj6.M0(2131750784, null), fj6.M0(2131750785, null), R.drawable.menu_feature_paid));
        arrayList.add(v6f.F(nm.M(68.0f)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nbf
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
                ma2 ma2Var = (ma2) this.b;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = ma2Var.J;
                tie tieVar = ma2Var.e;
                if (tieVar != null && ma2Var.f != null) {
                    arrayList.add(v6f.j(1, tieVar));
                    arrayList.add(v6f.l(2, ma2Var.f));
                    int i5 = ma2Var.c0;
                    if (i5 == 1 || i5 == 0 || ma2Var.a) {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            View view = (View) arrayList2.get(i6);
                            arrayList.add(((Boolean) ma2Var.K.get(i6)).booleanValue() ? v6f.l(i6 + 100, view) : v6f.j(i6 + 100, view));
                        }
                        break;
                    }
                }
                break;
            case 1:
                bb2 bb2Var = (bb2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    v41.b0(bb2Var).g0(tL_error, false);
                }
                nm.F2(bb2Var.o0);
                nm.F2(bb2Var.l0);
                nm.F2(bb2Var.n0);
                break;
            case 2:
                tg2 tg2Var = (tg2) this.b;
                y1d y1dVar = (y1d) obj;
                if (y1dVar != null) {
                    tg2Var.getMessagesController().d4(y1dVar, false);
                    break;
                }
                break;
            case 3:
                nm.i3(new wg2((vh2) this.b, (byte) 1), 1000L);
                break;
            case 4:
                zh2 zh2Var = (zh2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                f8f f8fVar = (f8f) obj2;
                f8fVar.J = true;
                arrayList3.add(v6f.l(-5, zh2Var.U1));
                xzb xzbVar = zh2Var.R1;
                if (xzbVar != null) {
                    if (TLObject.hasFlag(xzbVar.flags, 1) || TLObject.hasFlag(xzbVar.flags, 2) || TLObject.hasFlag(xzbVar.flags, 4)) {
                        arrayList3.add(v6f.v(fj6.M0(2131745082, null)));
                        if (TLObject.hasFlag(xzbVar.flags, 1)) {
                            arrayList3.add(v6f.f(fj6.M0(2131745079, null), xzbVar.device, 1));
                        }
                        if (TLObject.hasFlag(xzbVar.flags, 4)) {
                            i = 2;
                            arrayList3.add(v6f.f(fj6.M0(2131745078, null), xzbVar.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(xzbVar.flags, i)) {
                            arrayList3.add(v6f.f(fj6.M0(2131745080, null), fj6.x(xzbVar.date, false), 3));
                        }
                        arrayList3.add(v6f.E(null));
                    }
                    f8fVar.V();
                    arrayList3.add(v6f.v(fj6.M0(2131752762, null)));
                    v6f y = v6f.y(-1, fj6.M0(2131752724, null));
                    y.N(zh2Var.Z1);
                    arrayList3.add(y);
                    int i7 = zh2.e2;
                    v6f y2 = v6f.y(-2, fj6.M0(2131752719, null));
                    y2.N(!zh2Var.Z1);
                    arrayList3.add(y2);
                    f8fVar.U();
                    arrayList3.add(v6f.E(null));
                    l61 l61Var = zh2Var.T1;
                    if (l61Var != null) {
                        l61Var.a(arrayList3, f8fVar, true);
                    }
                    arrayList3.add(v6f.E(fj6.M0(2131752761, null)));
                    break;
                }
                break;
            case 5:
                final ii2 ii2Var = (ii2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                f8f f8fVar2 = (f8f) obj2;
                LongSparseArray longSparseArray = ii2Var.R;
                String M0 = fj6.M0(2131752726, null);
                String M02 = fj6.M0(2131752725, null);
                v6f v6fVar = new v6f(2);
                v6fVar.m = M0;
                v6fVar.p = M02;
                v6fVar.n = "tg_superplaceholders_android_2";
                v6fVar.o = "🤖🏝️";
                v6fVar.A = ex7.E1;
                arrayList4.add(v6fVar);
                if (ii2Var.Q != null) {
                    f8fVar2.V();
                    long j = ii2Var.Q.id;
                    v6f v6fVar2 = new v6f(13);
                    v6fVar2.y = j;
                    v6fVar2.N(true);
                    v6fVar2.E = new View.OnClickListener() { // from class: di2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b7 = b6;
                            ii2 ii2Var2 = ii2Var;
                            switch (b7) {
                                case 0:
                                    ii2Var2.Q = null;
                                    ii2Var2.c.j3.O(true);
                                    ii2Var2.i0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights = ii2Var2.N;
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
                                    ii2Var2.c.j3.O(true);
                                    ii2Var2.i0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights2 = ii2Var2.N;
                                    if (!tL_businessBotRights2.edit_name || !tL_businessBotRights2.edit_bio || !tL_businessBotRights2.edit_profile_photo || !tL_businessBotRights2.edit_username) {
                                        ii2Var2.h0(-14, true, new bi2(ii2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights2.edit_username = false;
                                        tL_businessBotRights2.edit_profile_photo = false;
                                        tL_businessBotRights2.edit_bio = false;
                                        tL_businessBotRights2.edit_name = false;
                                        ii2Var2.c.j3.O(true);
                                        ii2Var2.i0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = ii2Var2.N;
                                    if (!tL_businessBotRights3.view_gifts || !tL_businessBotRights3.sell_gifts || !tL_businessBotRights3.change_gift_settings || !tL_businessBotRights3.transfer_and_upgrade_gifts || !tL_businessBotRights3.transfer_stars) {
                                        ii2Var2.h0(-17, true, new bi2(ii2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights3.transfer_stars = false;
                                        tL_businessBotRights3.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights3.change_gift_settings = false;
                                        tL_businessBotRights3.sell_gifts = false;
                                        tL_businessBotRights3.view_gifts = false;
                                        ii2Var2.c.j3.O(true);
                                        ii2Var2.i0(true);
                                        break;
                                    }
                                default:
                                    ii2Var2.N.manage_stories = !r4.manage_stories;
                                    ii2Var2.c.j3.O(true);
                                    ii2Var2.i0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(v6fVar2);
                    f8fVar2.U();
                    b = 1;
                } else {
                    f8fVar2.V();
                    arrayList4.add(v6f.k(ii2Var.e));
                    longSparseArray.clear();
                    int i8 = 0;
                    byte b7 = 0;
                    while (i8 < ii2Var.d.d.size()) {
                        TLObject tLObject = (TLObject) ii2Var.d.d.get(i8);
                        if (tLObject instanceof k2d) {
                            k2d k2dVar = (k2d) tLObject;
                            if (k2dVar.bot) {
                                byte b8 = b5;
                                i2 = i8;
                                long j2 = k2dVar.id;
                                String str = ii2Var.H;
                                b3 = b8;
                                v6f v6fVar3 = new v6f(13);
                                v6fVar3.y = j2;
                                v6fVar3.o = str;
                                arrayList4.add(v6fVar3);
                                longSparseArray.put(k2dVar.id, k2dVar);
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
                    for (int i9 = 0; i9 < ii2Var.d.e.size(); i9++) {
                        TLObject tLObject2 = (TLObject) ii2Var.d.e.get(i9);
                        if (tLObject2 instanceof k2d) {
                            k2d k2dVar2 = (k2d) tLObject2;
                            if (k2dVar2.bot) {
                                long j3 = k2dVar2.id;
                                String str2 = ii2Var.H;
                                v6f v6fVar4 = new v6f(13);
                                v6fVar4.y = j3;
                                v6fVar4.o = str2;
                                arrayList4.add(v6fVar4);
                                longSparseArray.put(k2dVar2.id, k2dVar2);
                                b7 = b;
                            }
                        }
                    }
                    if (longSparseArray.size() > 0 || !(!TextUtils.isEmpty(ii2Var.f.getText().toString()) || ii2Var.d.e() || ii2Var.y)) {
                        b2 = b7;
                    } else {
                        arrayList4.add(v6f.k(ii2Var.n));
                        b2 = b;
                    }
                    ii2Var.h.setVisibility(b2 != 0 ? 0 : 8);
                    f8fVar2.U();
                }
                arrayList4.add(v6f.E(fj6.M0(2131752758, null)));
                f8fVar2.V();
                v6f v = v6f.v(fj6.M0(2131752762, null));
                v.g = ii2Var.Q != null ? b : 0;
                arrayList4.add(v);
                v6f y3 = v6f.y(-1, fj6.M0(2131752724, null));
                y3.N(ii2Var.M);
                y3.g = ii2Var.Q != null ? b : 0;
                arrayList4.add(y3);
                v6f y4 = v6f.y(-2, fj6.M0(2131752719, null));
                y4.N(!ii2Var.M);
                y4.g = ii2Var.Q != null ? b : 0;
                arrayList4.add(y4);
                f8fVar2.U();
                arrayList4.add(v6f.E(null));
                ii2Var.w.a(arrayList4, f8fVar2, ii2Var.Q != null ? b : 0);
                arrayList4.add(v6f.E(fj6.M0(2131752761, null)));
                if (ii2Var.Q != null) {
                    f8fVar2.V();
                    arrayList4.add(v6f.v(fj6.M0(2131752751, null)));
                    String M03 = fj6.M0(2131752738, null);
                    StringBuilder sb = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights = ii2Var.N;
                    sb.append((tL_businessBotRights.reply ? 1 : 0) + 1 + (tL_businessBotRights.read_messages ? 1 : 0) + (tL_businessBotRights.delete_sent_messages ? 1 : 0) + (tL_businessBotRights.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    v6f o = v6f.o(-4, M03, sb.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights2 = ii2Var.N;
                    o.N((tL_businessBotRights2.reply && tL_businessBotRights2.read_messages && tL_businessBotRights2.delete_received_messages && tL_businessBotRights2.delete_sent_messages) ? b : 0);
                    o.f = !ii2Var.T;
                    boolean z2 = b;
                    final byte b9 = z2 ? (byte) 1 : (byte) 0;
                    o.E = new View.OnClickListener() { // from class: di2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b9;
                            ii2 ii2Var2 = ii2Var;
                            switch (b72) {
                                case 0:
                                    ii2Var2.Q = null;
                                    ii2Var2.c.j3.O(true);
                                    ii2Var2.i0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = ii2Var2.N;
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
                                    ii2Var2.c.j3.O(true);
                                    ii2Var2.i0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = ii2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        ii2Var2.h0(-14, true, new bi2(ii2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        ii2Var2.c.j3.O(true);
                                        ii2Var2.i0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = ii2Var2.N;
                                    if (!tL_businessBotRights32.view_gifts || !tL_businessBotRights32.sell_gifts || !tL_businessBotRights32.change_gift_settings || !tL_businessBotRights32.transfer_and_upgrade_gifts || !tL_businessBotRights32.transfer_stars) {
                                        ii2Var2.h0(-17, true, new bi2(ii2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights32.transfer_stars = false;
                                        tL_businessBotRights32.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights32.change_gift_settings = false;
                                        tL_businessBotRights32.sell_gifts = false;
                                        tL_businessBotRights32.view_gifts = false;
                                        ii2Var2.c.j3.O(true);
                                        ii2Var2.i0(true);
                                        break;
                                    }
                                default:
                                    ii2Var2.N.manage_stories = !r4.manage_stories;
                                    ii2Var2.c.j3.O(true);
                                    ii2Var2.i0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o);
                    if (ii2Var.T) {
                        v6f A = v6f.A(-5, fj6.M0(2131752740, null));
                        A.N(z2);
                        A.g = false;
                        A.i = z2 ? 1 : 0;
                        arrayList4.add(A);
                        v6f A2 = v6f.A(-6, fj6.M0(2131752739, null));
                        A2.N(ii2Var.N.reply);
                        A2.i = z2 ? 1 : 0;
                        arrayList4.add(A2);
                        v6f A3 = v6f.A(-7, fj6.M0(2131752741, null));
                        A3.N(ii2Var.N.read_messages);
                        A3.i = z2 ? 1 : 0;
                        arrayList4.add(A3);
                        v6f A4 = v6f.A(-8, fj6.M0(2131752742, null));
                        A4.N(ii2Var.N.delete_sent_messages);
                        A4.i = z2 ? 1 : 0;
                        arrayList4.add(A4);
                        v6f A5 = v6f.A(-9, fj6.M0(2131752743, null));
                        A5.N(ii2Var.N.delete_received_messages);
                        A5.i = z2 ? 1 : 0;
                        arrayList4.add(A5);
                    }
                    String M04 = fj6.M0(2131752734, null);
                    StringBuilder sb2 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights3 = ii2Var.N;
                    sb2.append((tL_businessBotRights3.edit_name ? 1 : 0) + (tL_businessBotRights3.edit_bio ? 1 : 0) + (tL_businessBotRights3.edit_profile_photo ? 1 : 0) + (tL_businessBotRights3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    v6f o2 = v6f.o(-10, M04, sb2.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights4 = ii2Var.N;
                    o2.N(tL_businessBotRights4.edit_name && tL_businessBotRights4.edit_bio && tL_businessBotRights4.edit_profile_photo && tL_businessBotRights4.edit_username);
                    o2.f = !ii2Var.U;
                    final byte b10 = 2;
                    o2.E = new View.OnClickListener() { // from class: di2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b10;
                            ii2 ii2Var2 = ii2Var;
                            switch (b72) {
                                case 0:
                                    ii2Var2.Q = null;
                                    ii2Var2.c.j3.O(true);
                                    ii2Var2.i0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = ii2Var2.N;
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
                                    ii2Var2.c.j3.O(true);
                                    ii2Var2.i0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = ii2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        ii2Var2.h0(-14, true, new bi2(ii2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        ii2Var2.c.j3.O(true);
                                        ii2Var2.i0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = ii2Var2.N;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        ii2Var2.h0(-17, true, new bi2(ii2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        ii2Var2.c.j3.O(true);
                                        ii2Var2.i0(true);
                                        break;
                                    }
                                default:
                                    ii2Var2.N.manage_stories = !r4.manage_stories;
                                    ii2Var2.c.j3.O(true);
                                    ii2Var2.i0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o2);
                    if (ii2Var.U) {
                        v6f A6 = v6f.A(-11, fj6.M0(2131752736, null));
                        A6.N(ii2Var.N.edit_name);
                        A6.i = 1;
                        arrayList4.add(A6);
                        v6f A7 = v6f.A(-12, fj6.M0(2131752737, null));
                        A7.N(ii2Var.N.edit_bio);
                        A7.i = 1;
                        arrayList4.add(A7);
                        v6f A8 = v6f.A(-13, fj6.M0(2131752735, null));
                        A8.N(ii2Var.N.edit_profile_photo);
                        A8.i = 1;
                        arrayList4.add(A8);
                        v6f A9 = v6f.A(-14, fj6.M0(2131752733, null));
                        A9.N(ii2Var.N.edit_username);
                        A9.i = 1;
                        arrayList4.add(A9);
                    }
                    String M05 = fj6.M0(2131752750, null);
                    StringBuilder sb3 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights5 = ii2Var.N;
                    sb3.append((tL_businessBotRights5.view_gifts ? 1 : 0) + (tL_businessBotRights5.sell_gifts ? 1 : 0) + (tL_businessBotRights5.change_gift_settings ? 1 : 0) + (tL_businessBotRights5.transfer_and_upgrade_gifts ? 1 : 0) + (tL_businessBotRights5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    v6f o3 = v6f.o(-15, M05, sb3.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights6 = ii2Var.N;
                    o3.N(tL_businessBotRights6.view_gifts && tL_businessBotRights6.sell_gifts && tL_businessBotRights6.change_gift_settings && tL_businessBotRights6.transfer_and_upgrade_gifts && tL_businessBotRights6.transfer_stars);
                    o3.f = !ii2Var.V;
                    final byte b11 = 3;
                    o3.E = new View.OnClickListener() { // from class: di2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b11;
                            ii2 ii2Var2 = ii2Var;
                            switch (b72) {
                                case 0:
                                    ii2Var2.Q = null;
                                    ii2Var2.c.j3.O(true);
                                    ii2Var2.i0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = ii2Var2.N;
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
                                    ii2Var2.c.j3.O(true);
                                    ii2Var2.i0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = ii2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        ii2Var2.h0(-14, true, new bi2(ii2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        ii2Var2.c.j3.O(true);
                                        ii2Var2.i0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = ii2Var2.N;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        ii2Var2.h0(-17, true, new bi2(ii2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        ii2Var2.c.j3.O(true);
                                        ii2Var2.i0(true);
                                        break;
                                    }
                                default:
                                    ii2Var2.N.manage_stories = !r4.manage_stories;
                                    ii2Var2.c.j3.O(true);
                                    ii2Var2.i0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o3);
                    if (ii2Var.V) {
                        v6f A10 = v6f.A(-16, fj6.M0(2131752745, null));
                        A10.N(ii2Var.N.view_gifts);
                        A10.i = 1;
                        arrayList4.add(A10);
                        v6f A11 = v6f.A(-17, fj6.M0(2131752749, null));
                        A11.N(ii2Var.N.sell_gifts);
                        A11.i = 1;
                        arrayList4.add(A11);
                        v6f A12 = v6f.A(-18, fj6.M0(2131752748, null));
                        A12.N(ii2Var.N.change_gift_settings);
                        A12.i = 1;
                        arrayList4.add(A12);
                        v6f A13 = v6f.A(-19, fj6.M0(2131752747, null));
                        A13.N(ii2Var.N.transfer_and_upgrade_gifts);
                        A13.i = 1;
                        arrayList4.add(A13);
                        v6f A14 = v6f.A(-20, fj6.M0(2131752746, null));
                        A14.N(ii2Var.N.transfer_stars);
                        A14.i = 1;
                        arrayList4.add(A14);
                    }
                    v6f o4 = v6f.o(-21, fj6.M0(2131752732, null), "");
                    o4.N(ii2Var.N.manage_stories);
                    final byte b12 = 4;
                    o4.E = new View.OnClickListener() { // from class: di2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b12;
                            ii2 ii2Var2 = ii2Var;
                            switch (b72) {
                                case 0:
                                    ii2Var2.Q = null;
                                    ii2Var2.c.j3.O(true);
                                    ii2Var2.i0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = ii2Var2.N;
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
                                    ii2Var2.c.j3.O(true);
                                    ii2Var2.i0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = ii2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        ii2Var2.h0(-14, true, new bi2(ii2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        ii2Var2.c.j3.O(true);
                                        ii2Var2.i0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = ii2Var2.N;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        ii2Var2.h0(-17, true, new bi2(ii2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        ii2Var2.c.j3.O(true);
                                        ii2Var2.i0(true);
                                        break;
                                    }
                                default:
                                    ii2Var2.N.manage_stories = !r4.manage_stories;
                                    ii2Var2.c.j3.O(true);
                                    ii2Var2.i0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o4);
                    f8fVar2.U();
                    arrayList4.add(v6f.D(-4, null));
                    arrayList4.add(v6f.D(-5, null));
                    arrayList4.add(v6f.D(-6, null));
                    arrayList4.add(v6f.D(-7, null));
                    break;
                }
                break;
            case 6:
                ((ey3) this.b).y(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                break;
            case 7:
                gp2 gp2Var = (gp2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                arrayList5.add(v6f.G(0, nm.M(12.0f)));
                arrayList5.add(v6f.j(1, gp2Var.T1));
                arrayList5.add(v6f.G(2, nm.M(12.0f)));
                arrayList5.add(v6f.u(3, fj6.M0(2131751870, null)));
                gp2Var.W1 = arrayList5.size();
                String M06 = fj6.M0(2131751869, null);
                boolean z3 = gp2Var.V1;
                v6f z4 = v6f.z(ex7.g2, M06, fj6.M0(z3 ? 2131751868 : 2131751867, null));
                z4.N(!gp2Var.S1);
                arrayList5.add(z4);
                v6f z5 = v6f.z(ex7.f2, fj6.M0(2131751873, null), fj6.M0(z3 ? 2131751872 : 2131751871, null));
                z5.N(gp2Var.S1);
                arrayList5.add(z5);
                arrayList5.add(v6f.D(6, fj6.M0(2131751874, null)));
                break;
            case 8:
                ((ArrayList) obj).add(v6f.j(0, (ni2) ((vp2) this.b).S1));
                break;
            case 9:
                ((gq2) this.b).w.c((ArrayList) obj);
                break;
            case 10:
                cw2 cw2Var = (cw2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                k2d b22 = cw2Var.getMessagesController().b2(Long.valueOf(cw2Var.L));
                arrayList6.add(v6f.k(cw2Var.Z));
                arrayList6.add(v6f.k(cw2Var.b));
                arrayList6.add(v6f.k(cw2Var.c));
                if (TextUtils.isEmpty(cw2Var.j0())) {
                    arrayList6.add(v6f.E(nm.L2(nm.X2(fj6.M0(2131748010, null)), faf.k(b22, true), "%1$s")));
                } else if (cw2Var.O) {
                    arrayList6.add(v6f.E(nm.X2(fj6.a0("MobileVisibleInfo", null, 2131748009, faf.k(b22, true)))));
                } else {
                    arrayList6.add(v6f.E(null));
                }
                if (cw2Var.M && cw2Var.O) {
                    v6f i10 = v6f.i(2, fj6.M0(2131754440, null));
                    i10.N(cw2Var.b0);
                    arrayList6.add(i10);
                    arrayList6.add(v6f.E(fj6.a0(null, null, 2131754439, faf.k(b22, true))));
                }
                arrayList6.add(v6f.k(cw2Var.d));
                arrayList6.add(v6f.E(fj6.M0(2131754387, null)));
                if (!cw2Var.M) {
                    l2d c2 = cw2Var.getMessagesController().c2(cw2Var.L);
                    if (c2 != null && c2.birthday == null) {
                        arrayList6.add(v6f.k(cw2Var.J));
                    }
                    arrayList6.add(v6f.k(cw2Var.y));
                    arrayList6.add(v6f.k(cw2Var.H));
                    if (b22 != null && (userProfilePhoto = b22.photo) != null && userProfilePhoto.personal) {
                        arrayList6.add(v6f.k(cw2Var.I));
                    }
                    arrayList6.add(v6f.E(null));
                    v6f e = v6f.e(1, fj6.M0(2131751475, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(v6f.E(null));
                if (cw2Var.c0) {
                    nm.h3(new sv2(cw2Var, b22, b6));
                    cw2Var.c0 = false;
                    nm.i3(new qv2(cw2Var, b5), 200L);
                    break;
                }
                break;
            case 11:
                ((oy2) this.b).f((Bitmap) obj, (Bitmap) obj2);
                break;
            case 12:
                ly2 ly2Var = (ly2) this.b;
                CharSequence charSequence = (CharSequence) obj;
                ubf ubfVar = (ubf) obj2;
                oy2 oy2Var = ly2Var.a;
                my2 my2Var = oy2Var.l;
                if (my2Var != null) {
                    my2Var.H1(charSequence, TextUtils.join("", oy2Var.o), ubfVar != null ? new ox1(ly2Var, ubfVar, b4) : null);
                    if (ubfVar == null) {
                        oy2Var.d();
                        break;
                    }
                }
                break;
            case 13:
                o03 o03Var = (o03) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                ArrayList arrayList8 = o03Var.U1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int M = nm.M(13.0f) + ((nm.q.y - a.getCurrentActionBarHeight()) - nm.M(68.0f));
                    int M2 = nm.M(88.0f) + o03Var.f2;
                    arrayList7.add(v6f.G(0, M2));
                    int i11 = M - M2;
                    int size = arrayList8.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj3 = arrayList8.get(i12);
                        i12++;
                        for (nbd nbdVar : (List) o03Var.T1.get((String) obj3)) {
                            if (TextUtils.isEmpty(o03Var.W1) || qca.X0(nbdVar, nm.N3(o03Var.W1).toLowerCase())) {
                                i11 -= nm.M(44.0f);
                                boolean containsKey = o03Var.d2.containsKey(nbdVar.iso2);
                                int i13 = n03.b;
                                v6f M3 = v6f.M(n03.class);
                                M3.m = nbdVar.iso2;
                                M3.H = nbdVar;
                                M3.e = containsKey;
                                arrayList7.add(M3);
                            }
                        }
                    }
                    arrayList7.add(v6f.G(1, Math.max(0, i11)));
                    break;
                }
                break;
            case 14:
                f33 f33Var = (f33) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                arrayList9.add(v6f.k(f33Var.R1));
                arrayList9.add(v6f.E(null));
                ArrayList arrayList10 = f33Var.U1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    arrayList9.add(v6f.v(fj6.M0(2131749131, null)));
                    while (b6 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(b6);
                        l.getClass();
                        k2d b23 = mk7.w1(f33Var.a).b2(l);
                        if (b23 == null) {
                            break;
                        } else {
                            int i14 = ada.b;
                            v6f M4 = v6f.M(ada.class);
                            M4.H = b23;
                            M4.N(f33Var.V1.contains(l));
                            arrayList9.add(M4);
                            b6++;
                        }
                    }
                    break;
                }
                break;
            case 15:
                u33 u33Var = (u33) this.b;
                ArrayList arrayList11 = (ArrayList) obj;
                t1 t1Var = u33Var.a2;
                t1 t1Var2 = t1Var;
                if (t1Var == null) {
                    Context context = u33Var.getContext();
                    ule uleVar = u33Var.K0;
                    t1 t1Var3 = new t1((byte) 8, context, false);
                    t1Var3.setOrientation(1);
                    lc9 lc9Var = new lc9(context);
                    lc9Var.setAutoRepeat(true);
                    lc9Var.f(R.raw.utyan_streaming, ex7.w1, ex7.w1, null);
                    lc9Var.d();
                    t1Var3.addView(lc9Var, euh.t(ex7.w1, ex7.w1, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(nm.o());
                    textView.setText(fj6.a0(null, null, 2131743853, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    ane.X(textView, yle.A6, uleVar);
                    t1Var3.addView(textView, euh.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    ane.X(textView2, yle.d5, uleVar);
                    textView2.setText(fj6.a0(null, null, 2131742646, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    t1Var3.addView(textView2, euh.t(-2, -2, 1, 28, 0, 28, 17));
                    u33Var.a2 = t1Var3;
                    t1Var2 = t1Var3;
                }
                arrayList11.add(v6f.k(t1Var2));
                arrayList11.add(v6f.E(null));
                arrayList11.add(v6f.v(fj6.M0(2131742841, null)));
                String str3 = u33Var.V1;
                String M07 = fj6.M0(2131742842, null);
                int i15 = t33.b;
                v6f M5 = v6f.M(t33.class);
                M5.m = str3;
                M5.o = M07;
                M5.j = false;
                M5.g = false;
                arrayList11.add(M5);
                SpannableStringBuilder spannableStringBuilder = u33Var.X1;
                String M08 = fj6.M0(2131742843, null);
                v6f M6 = v6f.M(t33.class);
                M6.m = spannableStringBuilder;
                M6.o = M08;
                M6.j = true;
                M6.g = false;
                arrayList11.add(M6);
                arrayList11.add(v6f.E(u33Var.Z1 ? fj6.M0(u33Var.R1 ? 2131742838 : 2131742839, null) : null));
                break;
            case 16:
                q63 q63Var = (q63) this.b;
                ohd ohdVar = (ohd) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    y69.r(tL_error2.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    break;
                } else {
                    Utilities.d.b(new p63(q63Var, ohdVar, b6));
                    break;
                }
            case 17:
                an3 an3Var = (an3) this.b;
                an3Var.U1 = (Long) obj;
                an3Var.y5();
                break;
            case 18:
                ((Runnable) this.b).run();
                break;
            case 19:
                final sn3 sn3Var = (sn3) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                int i16 = sn3Var.T;
                fn3 fn3Var = sn3Var.n0;
                rn3 rn3Var = sn3Var.W;
                ArrayList arrayList13 = sn3Var.Z;
                boolean z6 = sn3Var.V;
                HashSet hashSet = new HashSet();
                if (TextUtils.isEmpty(sn3Var.k0)) {
                    ArrayList arrayList14 = zz6.e0(i16).p1;
                    ArrayList arrayList15 = new ArrayList();
                    if (arrayList14 != null) {
                        for (int i17 = 0; i17 < arrayList14.size(); i17++) {
                            k2d b24 = mk7.w1(i16).b2(Long.valueOf(gj3.n(((mvc) arrayList14.get(i17)).peer)));
                            if (b24 != null && b24.bot) {
                                arrayList15.add(b24);
                            }
                        }
                    }
                    sn3Var.d0 = arrayList12.size();
                    if (!arrayList15.isEmpty() && !z6) {
                        if (arrayList15.size() > 5) {
                            arrayList12.add(v6f.t(fj6.M0(2131745349, null), fj6.M0(sn3Var.a0 ? 2131744863 : 2131744862, null), new View.OnClickListener() { // from class: pn3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b13 = b5;
                                    sn3 sn3Var2 = sn3Var;
                                    switch (b13) {
                                        case 0:
                                            sn3Var2.b0 = !sn3Var2.b0;
                                            sn3Var2.O(true);
                                            break;
                                        default:
                                            sn3Var2.a0 = !sn3Var2.a0;
                                            sn3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        } else {
                            arrayList12.add(v6f.s(fj6.M0(2131745349, null)));
                        }
                        for (int i18 = 0; i18 < arrayList15.size() && (i18 < 5 || sn3Var.a0); i18++) {
                            k2d k2dVar3 = (k2d) arrayList15.get(i18);
                            if (!hashSet.contains(Long.valueOf(k2dVar3.id))) {
                                hashSet.add(Long.valueOf(k2dVar3.id));
                                v6f x = v6f.x(k2dVar3);
                                x.r = true;
                                x.u = true;
                                x.I = fn3Var;
                                arrayList12.add(x);
                            }
                        }
                    }
                    hashSet.clear();
                    sn3Var.e0 = arrayList12.size();
                    ArrayList arrayList16 = rn3Var.h;
                    if (!arrayList16.isEmpty()) {
                        if (!z6) {
                            arrayList12.add(v6f.s(fj6.M0(2131745348, null)));
                        }
                        boolean z7 = false;
                        while (i4 < arrayList16.size()) {
                            k2d k2dVar4 = (k2d) arrayList16.get(i4);
                            if (!hashSet.contains(Long.valueOf(k2dVar4.id))) {
                                hashSet.add(Long.valueOf(k2dVar4.id));
                                v6f x2 = v6f.x(k2dVar4);
                                x2.r = true;
                                x2.s = true;
                                x2.u = true;
                                x2.I = fn3Var;
                                arrayList12.add(x2);
                                z7 = true;
                            }
                            i4++;
                            z7 = z7;
                        }
                        if (rn3Var.c || !rn3Var.e) {
                            arrayList12.add(v6f.p(29));
                            arrayList12.add(v6f.p(29));
                            arrayList12.add(v6f.p(29));
                        }
                        z = z7 ? 1 : 0;
                    } else if (rn3Var.c || !rn3Var.e) {
                        if (!z6) {
                            arrayList12.add(v6f.p(30));
                        }
                        arrayList12.add(v6f.p(29));
                        arrayList12.add(v6f.p(29));
                        arrayList12.add(v6f.p(29));
                        arrayList12.add(v6f.p(29));
                    }
                    if (z) {
                        arrayList12.add(v6f.E(sn3Var.c0));
                        break;
                    }
                } else {
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.addAll(sn3Var.X);
                    arrayList17.addAll(sn3Var.Y);
                    if (!arrayList17.isEmpty()) {
                        if (arrayList17.size() <= 5 || arrayList13.isEmpty() || z6) {
                            arrayList12.add(v6f.s(fj6.M0(2131745351, null)));
                        } else {
                            arrayList12.add(v6f.t(fj6.M0(2131745351, null), fj6.M0(sn3Var.b0 ? 2131744863 : 2131744862, null), new View.OnClickListener() { // from class: pn3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b13 = b6;
                                    sn3 sn3Var2 = sn3Var;
                                    switch (b13) {
                                        case 0:
                                            sn3Var2.b0 = !sn3Var2.b0;
                                            sn3Var2.O(true);
                                            break;
                                        default:
                                            sn3Var2.a0 = !sn3Var2.a0;
                                            sn3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        }
                        int size2 = arrayList17.size();
                        if (!sn3Var.b0 && !arrayList13.isEmpty() && !z6) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i19 = 0; i19 < size2; i19++) {
                            v6f x3 = v6f.x((TLObject) arrayList17.get(i19));
                            x3.u = true;
                            x3.I = fn3Var;
                            arrayList12.add(x3);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z6) {
                        arrayList12.add(v6f.s(fj6.M0(2131745285, null)));
                        int size3 = arrayList13.size();
                        while (i3 < size3) {
                            Object obj4 = arrayList13.get(i3);
                            i3++;
                            v6f v6fVar5 = new v6f(33);
                            v6fVar5.H = (dc7) obj4;
                            arrayList12.add(v6fVar5);
                        }
                        if (sn3Var.h0) {
                            arrayList12.add(v6f.p(1));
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
                f04 f04Var = (f04) this.b;
                String str4 = (String) obj;
                w04 w04Var = f04Var.r;
                w04Var.k1 = str4;
                w04Var.l1 = ((Integer) obj2).intValue();
                f04Var.c.G(str4);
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
                v7 v7Var = fragmentContextView.L;
                float floatValue = ((Float) obj).floatValue();
                v7Var.getClass();
                x4.k0(z8, (floatValue * 2.8f) + 0.2f);
                break;
        }
    }
}
