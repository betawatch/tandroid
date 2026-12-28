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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fa2 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fa2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void b(Object obj, Object obj2) {
        final k5a k5aVar = (k5a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = k5aVar.V;
        ArrayList arrayList3 = k5aVar.b0;
        int i = k5aVar.T;
        final byte b = 0;
        int i2 = 0;
        final byte b2 = 1;
        if (TextUtils.isEmpty(k5aVar.h0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    arrayList.add(d3f.t(ki6.M0(2131745301, null), ki6.M0(k5aVar.a0 ? 2131744896 : 2131744895, null), new View.OnClickListener() { // from class: sn3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b;
                            k5a k5aVar2 = k5aVar;
                            switch (b3) {
                                case 0:
                                    k5aVar2.a0 = !k5aVar2.a0;
                                    k5aVar2.O(true);
                                    if (k5aVar2.a0) {
                                        nm.x1(k5aVar2.j0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                                default:
                                    k5aVar2.Z = !k5aVar2.Z;
                                    k5aVar2.O(true);
                                    if (k5aVar2.Z) {
                                        nm.x1(k5aVar2.j0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                            }
                        }
                    }));
                } else {
                    arrayList.add(d3f.s(ki6.M0(2131745301, null)));
                }
                int size = arrayList3.size();
                if (!k5aVar.a0) {
                    size = Math.min(5, size);
                }
                for (int i3 = 0; i3 < size; i3++) {
                    d3f x = d3f.x((TLObject) arrayList3.get(i3));
                    x.J = true;
                    arrayList.add(x);
                }
            }
            HashMap hashMap = gj7.w1(i).W4;
            ii7 ii7Var = hashMap == null ? null : (ii7) hashMap.get(0L);
            if (ii7Var == null) {
                arrayList.add(d3f.p(30));
                arrayList.add(d3f.p(29));
                arrayList.add(d3f.p(29));
                arrayList.add(d3f.p(29));
                arrayList.add(d3f.p(29));
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = ii7Var.b;
            int size2 = arrayList5.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj3 = arrayList5.get(i4);
                i4++;
                TLObject tLObject = (TLObject) obj3;
                if (tLObject instanceof tub) {
                    tub tubVar = (tub) tLObject;
                    tub O0 = gj7.w1(i).O0(Long.valueOf(tubVar.id));
                    if (pe2.r0(tubVar) && (O0 == null || pe2.r0(O0))) {
                        arrayList4.add(tubVar);
                    }
                }
            }
            if (!arrayList4.isEmpty()) {
                arrayList.add(d3f.s(ki6.M0(2131745273, null)));
            }
            int size3 = arrayList4.size();
            while (i2 < size3) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                arrayList.add(d3f.x((tub) obj4));
            }
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = k5aVar.W;
        int size4 = arrayList7.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj5 = arrayList7.get(i5);
            i5++;
            tub tubVar2 = (tub) obj5;
            tub O02 = gj7.w1(i).O0(Long.valueOf(tubVar2.id));
            if (pe2.r0(tubVar2) && (O02 == null || pe2.r0(O02))) {
                arrayList6.add(tubVar2);
            }
        }
        ArrayList arrayList8 = k5aVar.X;
        int size5 = arrayList8.size();
        int i6 = 0;
        while (i6 < size5) {
            Object obj6 = arrayList8.get(i6);
            i6++;
            tub tubVar3 = (tub) obj6;
            tub O03 = gj7.w1(i).O0(Long.valueOf(tubVar3.id));
            if (pe2.r0(tubVar3) && (O03 == null || pe2.r0(O03))) {
                arrayList6.add(tubVar3);
            }
        }
        ArrayList arrayList9 = k5aVar.Y;
        int size6 = arrayList9.size();
        int i7 = 0;
        while (i7 < size6) {
            Object obj7 = arrayList9.get(i7);
            i7++;
            tub tubVar4 = (tub) obj7;
            tub O04 = gj7.w1(i).O0(Long.valueOf(tubVar4.id));
            if (pe2.r0(tubVar4) && (O04 == null || pe2.r0(O04))) {
                arrayList6.add(tubVar4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() <= 5 || arrayList2.isEmpty()) {
                arrayList.add(d3f.s(ki6.M0(2131745376, null)));
            } else {
                arrayList.add(d3f.t(ki6.M0(2131745376, null), ki6.M0(k5aVar.Z ? 2131744896 : 2131744895, null), new View.OnClickListener() { // from class: sn3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        k5a k5aVar2 = k5aVar;
                        switch (b3) {
                            case 0:
                                k5aVar2.a0 = !k5aVar2.a0;
                                k5aVar2.O(true);
                                if (k5aVar2.a0) {
                                    nm.x1(k5aVar2.j0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                            default:
                                k5aVar2.Z = !k5aVar2.Z;
                                k5aVar2.O(true);
                                if (k5aVar2.Z) {
                                    nm.x1(k5aVar2.j0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                        }
                    }
                }));
            }
            int size7 = arrayList6.size();
            if (!k5aVar.Z && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i8 = 0; i8 < size7; i8++) {
                arrayList.add(d3f.x((TLObject) arrayList6.get(i8)));
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.add(d3f.s(ki6.M0(2131745318, null)));
        int size8 = arrayList2.size();
        while (b < size8) {
            Object obj8 = arrayList2.get(b);
            d3f d3fVar = new d3f(33);
            d3fVar.H = (xa7) obj8;
            arrayList.add(d3fVar);
            b++;
        }
        if (k5aVar.e0) {
            arrayList.add(d3f.p(1));
        }
    }

    private final void c(Object obj, Object obj2) {
        dpc dpcVar = (dpc) obj2;
        i5a i5aVar = (i5a) ((xo3) this.b);
        zm3 zm3Var = i5aVar.M0;
        nm.x1(zm3Var.getParentActivity().getCurrentFocus());
        g16 L = g16.L(zm3Var, (t39) obj);
        if (!TextUtils.isEmpty(dpcVar.sponsor_info) || !TextUtils.isEmpty(dpcVar.additional_info)) {
            g16 M = L.M();
            M.b(R.drawable.ic_ab_back, ki6.M0(2131753710, null), new dp1(L, (byte) 8), false);
            M.k();
            if (!TextUtils.isEmpty(dpcVar.sponsor_info)) {
                M.p(13, -1, dpcVar.sponsor_info);
            }
            if (!TextUtils.isEmpty(dpcVar.additional_info)) {
                if (!TextUtils.isEmpty(dpcVar.sponsor_info)) {
                    M.k();
                }
                M.p(13, -1, dpcVar.additional_info);
            }
            L.b(R.drawable.msg_channel, ki6.M0(2131744701, null), new d30(L, M, (byte) 11), false);
        }
        L.b(R.drawable.msg_info, ki6.M0(2131754939, null), new xx8((Object) i5aVar, (Object) zm3Var, (Object) i5aVar.N0, (Object) L, (byte) 13), false);
        L.b(R.drawable.msg_block2, ki6.M0(2131745796, null), new xx8((Object) i5aVar, (Object) zm3Var, (Object) dpcVar, (Object) L, (byte) 14), false);
        L.k();
        L.b(R.drawable.msg_cancel, ki6.M0(2131745884, null), new d89((Object) i5aVar, (Object) zm3Var, (Object) L, (byte) 21), false);
        L.Y(ki6.a0 ? 3 : 5);
        L.q0 = true;
        L.t = false;
        L.c0();
    }

    private final void d(Object obj, Object obj2) {
        k04 k04Var = (k04) this.b;
        String str = (String) obj;
        v04 v04Var = k04Var.s;
        v04Var.k1 = str;
        v04Var.l1 = ((Integer) obj2).intValue();
        k04Var.c.D(str);
    }

    private final void e(Object obj, Object obj2) {
        t54 t54Var = (t54) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        d54 d54Var = t54Var.V1;
        if (d54Var == null || !(d54Var.getDrawable() instanceof jt2)) {
            return;
        }
        jt2 jt2Var = (jt2) t54Var.V1.getDrawable();
        int intValue = num.intValue();
        int intValue2 = num2.intValue();
        kt2 kt2Var = jt2Var.c;
        if (kt2Var.a != intValue) {
            kt2 kt2Var2 = jt2Var.g;
            if (kt2Var2 != null) {
                jt2Var.c = kt2Var2;
                kt2Var = kt2Var2;
            }
            if (kt2Var.a != intValue) {
                kt2Var = new kt2(intValue, kt2Var.b ? 1 : 0);
            }
            jt2Var.g = kt2Var;
            sn snVar = jt2Var.e;
            if (snVar != null) {
                snVar.f(true, 0.0f);
            }
        }
        kt2 kt2Var3 = jt2Var.d;
        if (kt2Var3.a != intValue2) {
            kt2 kt2Var4 = jt2Var.h;
            if (kt2Var4 != null) {
                jt2Var.d = kt2Var4;
                kt2Var3 = kt2Var4;
            }
            if (kt2Var3.a != intValue2) {
                kt2Var3 = new kt2(intValue2, kt2Var3.b ? 1 : 0);
            }
            jt2Var.h = kt2Var3;
            sn snVar2 = jt2Var.f;
            if (snVar2 != null) {
                snVar2.f(true, 0.0f);
            }
        }
        jt2Var.invalidateSelf();
        String str = (String) t54Var.V1.getTag();
        if (num.intValue() == -1 && num2.intValue() == -1) {
            nz3.j.remove(str);
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(num.intValue() >= 0 ? (String) lt2.a.get(num.intValue()) : "");
            sb.append("\u200d");
            sb.append(num2.intValue() >= 0 ? (String) lt2.a.get(num2.intValue()) : "");
            nz3.j.put(str, sb.toString());
        }
        nz3.r();
    }

    private final void f(Object obj, Object obj2) {
        u44 u44Var = (u44) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = u44Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            n44 n44Var = (n44) obj3;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = n44Var.b;
            if (tL_messages_stickerSet != null) {
                boolean z = tL_messages_stickerSet.set.id == u44Var.d;
                int i2 = w44.b;
                d3f M = d3f.M(w44.class);
                long j = tL_messages_stickerSet.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = tL_messages_stickerSet;
                M.e = z;
                arrayList.add(M);
            } else {
                rrc rrcVar = n44Var.a;
                if (rrcVar != null) {
                    arrayList.add(w44.i(rrcVar, n44Var, rrcVar.set.id == u44Var.d));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        o54 o54Var = (o54) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = o54Var.I;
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
                boolean z = tL_messages_stickerSet.set.id == o54Var.d;
                int i2 = w44.b;
                d3f M = d3f.M(w44.class);
                long j = tL_messages_stickerSet.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = tL_messages_stickerSet;
                M.e = z;
                arrayList.add(M);
            }
        }
        ArrayList arrayList3 = o54Var.N;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            n44 n44Var = (n44) obj4;
            TLRPC.StickerSet stickerSet = n44Var.c;
            if (longSparseIntArray.indexOfKey(stickerSet.id) < 0) {
                longSparseIntArray.append(stickerSet.id, 1);
                arrayList.add(w44.i(n44Var.a, n44Var, stickerSet.id == o54Var.d));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        m64 m64Var = (m64) this.b;
        ArrayList arrayList = (ArrayList) obj;
        String M0 = ki6.M0(2131743438, null);
        d3f d3fVar = new d3f(2);
        d3fVar.m = M0;
        d3fVar.k = R.raw.topics_top;
        arrayList.add(d3fVar);
        d3f i = d3f.i(1, ki6.M0(2131743441, null));
        i.N(m64Var.c);
        arrayList.add(i);
        if (m64Var.c) {
            arrayList.add(d3f.E(null));
            arrayList.add(d3f.v(ki6.M0(2131743437, null)));
            en3 en3Var = new en3(m64Var, (byte) 7);
            int i2 = k64.b;
            d3f M = d3f.M(k64.class);
            M.d = 2;
            M.H = en3Var;
            M.A = m64Var.e ? 2 : m64Var.d ? 0 : 1;
            arrayList.add(M);
            arrayList.add(d3f.E(ki6.M0(2131743436, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        up2 up2Var = (up2) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(d3f.k((LinearLayout) up2Var.T1));
        arrayList.add(wa4.i(ki6.M0(2131750790, null), ki6.M0(2131750791, null), R.drawable.msg_gift_premium));
        arrayList.add(wa4.i(ki6.M0(2131750788, null), nm.I2(nm.S2(ki6.M0(2131750789, null), -1, 0, new wy3((Object) up2Var, (byte) 17), null), true), R.drawable.msg_bot));
        arrayList.add(wa4.i(ki6.M0(2131750786, null), ki6.M0(2131750787, null), R.drawable.menu_unlock));
        arrayList.add(wa4.i(ki6.M0(2131750784, null), ki6.M0(2131750785, null), R.drawable.menu_feature_paid));
        arrayList.add(d3f.F(nm.M(68.0f)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7f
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
                la2 la2Var = (la2) this.b;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = la2Var.J;
                xfe xfeVar = la2Var.e;
                if (xfeVar != null && la2Var.f != null) {
                    arrayList.add(d3f.j(1, xfeVar));
                    arrayList.add(d3f.l(2, la2Var.f));
                    int i4 = la2Var.c0;
                    if (i4 == 1 || i4 == 0 || la2Var.a) {
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            View view = (View) arrayList2.get(i5);
                            arrayList.add(((Boolean) la2Var.K.get(i5)).booleanValue() ? d3f.l(i5 + 100, view) : d3f.j(i5 + 100, view));
                        }
                        break;
                    }
                }
                break;
            case 1:
                ab2 ab2Var = (ab2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    u41.b0(ab2Var).g0(tL_error, false);
                }
                nm.F2(ab2Var.o0);
                nm.F2(ab2Var.l0);
                nm.F2(ab2Var.n0);
                break;
            case 2:
                sg2 sg2Var = (sg2) this.b;
                ezc ezcVar = (ezc) obj;
                if (ezcVar != null) {
                    sg2Var.getMessagesController().f4(ezcVar, false);
                    break;
                }
                break;
            case 3:
                nm.i3(new vg2((uh2) this.b, (byte) 1), 1000L);
                break;
            case 4:
                yh2 yh2Var = (yh2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                o4f o4fVar = (o4f) obj2;
                o4fVar.J = true;
                arrayList3.add(d3f.l(-5, yh2Var.U1));
                pxb pxbVar = yh2Var.R1;
                if (pxbVar != null) {
                    if (TLObject.hasFlag(pxbVar.flags, 1) || TLObject.hasFlag(pxbVar.flags, 2) || TLObject.hasFlag(pxbVar.flags, 4)) {
                        arrayList3.add(d3f.v(ki6.M0(2131745115, null)));
                        if (TLObject.hasFlag(pxbVar.flags, 1)) {
                            arrayList3.add(d3f.f(ki6.M0(2131745112, null), pxbVar.device, 1));
                        }
                        if (TLObject.hasFlag(pxbVar.flags, 4)) {
                            i = 2;
                            arrayList3.add(d3f.f(ki6.M0(2131745111, null), pxbVar.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(pxbVar.flags, i)) {
                            arrayList3.add(d3f.f(ki6.M0(2131745113, null), ki6.x(pxbVar.date, false), 3));
                        }
                        arrayList3.add(d3f.E(null));
                    }
                    o4fVar.V();
                    arrayList3.add(d3f.v(ki6.M0(2131752762, null)));
                    d3f y = d3f.y(-1, ki6.M0(2131752724, null));
                    y.N(yh2Var.Z1);
                    arrayList3.add(y);
                    int i6 = yh2.e2;
                    d3f y2 = d3f.y(-2, ki6.M0(2131752719, null));
                    y2.N(!yh2Var.Z1);
                    arrayList3.add(y2);
                    o4fVar.U();
                    arrayList3.add(d3f.E(null));
                    k61 k61Var = yh2Var.T1;
                    if (k61Var != null) {
                        k61Var.a(arrayList3, o4fVar, true);
                    }
                    arrayList3.add(d3f.E(ki6.M0(2131752761, null)));
                    break;
                }
                break;
            case 5:
                final hi2 hi2Var = (hi2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                o4f o4fVar2 = (o4f) obj2;
                LongSparseArray longSparseArray = hi2Var.R;
                String M0 = ki6.M0(2131752726, null);
                String M02 = ki6.M0(2131752725, null);
                d3f d3fVar = new d3f(2);
                d3fVar.m = M0;
                d3fVar.p = M02;
                d3fVar.n = "tg_superplaceholders_android_2";
                d3fVar.o = "🤖🏝️";
                d3fVar.A = yv7.E1;
                arrayList4.add(d3fVar);
                if (hi2Var.Q != null) {
                    o4fVar2.V();
                    long j = hi2Var.Q.id;
                    d3f d3fVar2 = new d3f(13);
                    d3fVar2.y = j;
                    d3fVar2.N(true);
                    d3fVar2.E = new View.OnClickListener() { // from class: ci2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b6 = b5;
                            hi2 hi2Var2 = hi2Var;
                            switch (b6) {
                                case 0:
                                    hi2Var2.Q = null;
                                    hi2Var2.c.j3.O(true);
                                    hi2Var2.i0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights = hi2Var2.N;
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
                                    hi2Var2.c.j3.O(true);
                                    hi2Var2.i0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights2 = hi2Var2.N;
                                    if (!tL_businessBotRights2.edit_name || !tL_businessBotRights2.edit_bio || !tL_businessBotRights2.edit_profile_photo || !tL_businessBotRights2.edit_username) {
                                        hi2Var2.h0(-14, true, new ai2(hi2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights2.edit_username = false;
                                        tL_businessBotRights2.edit_profile_photo = false;
                                        tL_businessBotRights2.edit_bio = false;
                                        tL_businessBotRights2.edit_name = false;
                                        hi2Var2.c.j3.O(true);
                                        hi2Var2.i0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = hi2Var2.N;
                                    if (!tL_businessBotRights3.view_gifts || !tL_businessBotRights3.sell_gifts || !tL_businessBotRights3.change_gift_settings || !tL_businessBotRights3.transfer_and_upgrade_gifts || !tL_businessBotRights3.transfer_stars) {
                                        hi2Var2.h0(-17, true, new ai2(hi2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights3.transfer_stars = false;
                                        tL_businessBotRights3.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights3.change_gift_settings = false;
                                        tL_businessBotRights3.sell_gifts = false;
                                        tL_businessBotRights3.view_gifts = false;
                                        hi2Var2.c.j3.O(true);
                                        hi2Var2.i0(true);
                                        break;
                                    }
                                default:
                                    hi2Var2.N.manage_stories = !r4.manage_stories;
                                    hi2Var2.c.j3.O(true);
                                    hi2Var2.i0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(d3fVar2);
                    o4fVar2.U();
                    b = 1;
                } else {
                    o4fVar2.V();
                    arrayList4.add(d3f.k(hi2Var.e));
                    longSparseArray.clear();
                    int i7 = 0;
                    byte b6 = 0;
                    while (i7 < hi2Var.d.d.size()) {
                        TLObject tLObject = (TLObject) hi2Var.d.d.get(i7);
                        if (tLObject instanceof qzc) {
                            qzc qzcVar = (qzc) tLObject;
                            if (qzcVar.bot) {
                                byte b7 = b4;
                                long j2 = qzcVar.id;
                                b3 = b7;
                                String str = hi2Var.H;
                                d3f d3fVar3 = new d3f(13);
                                d3fVar3.y = j2;
                                d3fVar3.o = str;
                                arrayList4.add(d3fVar3);
                                longSparseArray.put(qzcVar.id, qzcVar);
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
                    for (int i8 = 0; i8 < hi2Var.d.e.size(); i8++) {
                        TLObject tLObject2 = (TLObject) hi2Var.d.e.get(i8);
                        if (tLObject2 instanceof qzc) {
                            qzc qzcVar2 = (qzc) tLObject2;
                            if (qzcVar2.bot) {
                                long j3 = qzcVar2.id;
                                String str2 = hi2Var.H;
                                d3f d3fVar4 = new d3f(13);
                                d3fVar4.y = j3;
                                d3fVar4.o = str2;
                                arrayList4.add(d3fVar4);
                                longSparseArray.put(qzcVar2.id, qzcVar2);
                                b6 = b;
                            }
                        }
                    }
                    if (longSparseArray.size() > 0 || !(!TextUtils.isEmpty(hi2Var.f.getText().toString()) || hi2Var.d.e() || hi2Var.y)) {
                        b2 = b6;
                    } else {
                        arrayList4.add(d3f.k(hi2Var.n));
                        b2 = b;
                    }
                    hi2Var.h.setVisibility(b2 != 0 ? 0 : 8);
                    o4fVar2.U();
                }
                arrayList4.add(d3f.E(ki6.M0(2131752758, null)));
                o4fVar2.V();
                d3f v = d3f.v(ki6.M0(2131752762, null));
                v.g = hi2Var.Q != null ? b : 0;
                arrayList4.add(v);
                d3f y3 = d3f.y(-1, ki6.M0(2131752724, null));
                y3.N(hi2Var.M);
                y3.g = hi2Var.Q != null ? b : 0;
                arrayList4.add(y3);
                d3f y4 = d3f.y(-2, ki6.M0(2131752719, null));
                y4.N(!hi2Var.M);
                y4.g = hi2Var.Q != null ? b : 0;
                arrayList4.add(y4);
                o4fVar2.U();
                arrayList4.add(d3f.E(null));
                hi2Var.w.a(arrayList4, o4fVar2, hi2Var.Q != null ? b : 0);
                arrayList4.add(d3f.E(ki6.M0(2131752761, null)));
                if (hi2Var.Q != null) {
                    o4fVar2.V();
                    arrayList4.add(d3f.v(ki6.M0(2131752751, null)));
                    String M03 = ki6.M0(2131752738, null);
                    StringBuilder sb = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights = hi2Var.N;
                    sb.append((tL_businessBotRights.reply ? 1 : 0) + 1 + (tL_businessBotRights.read_messages ? 1 : 0) + (tL_businessBotRights.delete_sent_messages ? 1 : 0) + (tL_businessBotRights.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    d3f o = d3f.o(-4, M03, sb.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights2 = hi2Var.N;
                    o.N((tL_businessBotRights2.reply && tL_businessBotRights2.read_messages && tL_businessBotRights2.delete_received_messages && tL_businessBotRights2.delete_sent_messages) ? b : 0);
                    o.f = !hi2Var.T;
                    boolean z2 = b;
                    final byte b8 = z2 ? (byte) 1 : (byte) 0;
                    o.E = new View.OnClickListener() { // from class: ci2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b8;
                            hi2 hi2Var2 = hi2Var;
                            switch (b62) {
                                case 0:
                                    hi2Var2.Q = null;
                                    hi2Var2.c.j3.O(true);
                                    hi2Var2.i0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = hi2Var2.N;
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
                                    hi2Var2.c.j3.O(true);
                                    hi2Var2.i0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = hi2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        hi2Var2.h0(-14, true, new ai2(hi2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        hi2Var2.c.j3.O(true);
                                        hi2Var2.i0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = hi2Var2.N;
                                    if (!tL_businessBotRights32.view_gifts || !tL_businessBotRights32.sell_gifts || !tL_businessBotRights32.change_gift_settings || !tL_businessBotRights32.transfer_and_upgrade_gifts || !tL_businessBotRights32.transfer_stars) {
                                        hi2Var2.h0(-17, true, new ai2(hi2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights32.transfer_stars = false;
                                        tL_businessBotRights32.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights32.change_gift_settings = false;
                                        tL_businessBotRights32.sell_gifts = false;
                                        tL_businessBotRights32.view_gifts = false;
                                        hi2Var2.c.j3.O(true);
                                        hi2Var2.i0(true);
                                        break;
                                    }
                                default:
                                    hi2Var2.N.manage_stories = !r4.manage_stories;
                                    hi2Var2.c.j3.O(true);
                                    hi2Var2.i0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o);
                    if (hi2Var.T) {
                        d3f A = d3f.A(-5, ki6.M0(2131752740, null));
                        A.N(z2);
                        A.g = false;
                        A.i = z2 ? 1 : 0;
                        arrayList4.add(A);
                        d3f A2 = d3f.A(-6, ki6.M0(2131752739, null));
                        A2.N(hi2Var.N.reply);
                        A2.i = z2 ? 1 : 0;
                        arrayList4.add(A2);
                        d3f A3 = d3f.A(-7, ki6.M0(2131752741, null));
                        A3.N(hi2Var.N.read_messages);
                        A3.i = z2 ? 1 : 0;
                        arrayList4.add(A3);
                        d3f A4 = d3f.A(-8, ki6.M0(2131752742, null));
                        A4.N(hi2Var.N.delete_sent_messages);
                        A4.i = z2 ? 1 : 0;
                        arrayList4.add(A4);
                        d3f A5 = d3f.A(-9, ki6.M0(2131752743, null));
                        A5.N(hi2Var.N.delete_received_messages);
                        A5.i = z2 ? 1 : 0;
                        arrayList4.add(A5);
                    }
                    String M04 = ki6.M0(2131752734, null);
                    StringBuilder sb2 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights3 = hi2Var.N;
                    sb2.append((tL_businessBotRights3.edit_name ? 1 : 0) + (tL_businessBotRights3.edit_bio ? 1 : 0) + (tL_businessBotRights3.edit_profile_photo ? 1 : 0) + (tL_businessBotRights3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    d3f o2 = d3f.o(-10, M04, sb2.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights4 = hi2Var.N;
                    o2.N(tL_businessBotRights4.edit_name && tL_businessBotRights4.edit_bio && tL_businessBotRights4.edit_profile_photo && tL_businessBotRights4.edit_username);
                    o2.f = !hi2Var.U;
                    final byte b9 = 2;
                    o2.E = new View.OnClickListener() { // from class: ci2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b9;
                            hi2 hi2Var2 = hi2Var;
                            switch (b62) {
                                case 0:
                                    hi2Var2.Q = null;
                                    hi2Var2.c.j3.O(true);
                                    hi2Var2.i0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = hi2Var2.N;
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
                                    hi2Var2.c.j3.O(true);
                                    hi2Var2.i0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = hi2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        hi2Var2.h0(-14, true, new ai2(hi2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        hi2Var2.c.j3.O(true);
                                        hi2Var2.i0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = hi2Var2.N;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        hi2Var2.h0(-17, true, new ai2(hi2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        hi2Var2.c.j3.O(true);
                                        hi2Var2.i0(true);
                                        break;
                                    }
                                default:
                                    hi2Var2.N.manage_stories = !r4.manage_stories;
                                    hi2Var2.c.j3.O(true);
                                    hi2Var2.i0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o2);
                    if (hi2Var.U) {
                        d3f A6 = d3f.A(-11, ki6.M0(2131752736, null));
                        A6.N(hi2Var.N.edit_name);
                        A6.i = 1;
                        arrayList4.add(A6);
                        d3f A7 = d3f.A(-12, ki6.M0(2131752737, null));
                        A7.N(hi2Var.N.edit_bio);
                        A7.i = 1;
                        arrayList4.add(A7);
                        d3f A8 = d3f.A(-13, ki6.M0(2131752735, null));
                        A8.N(hi2Var.N.edit_profile_photo);
                        A8.i = 1;
                        arrayList4.add(A8);
                        d3f A9 = d3f.A(-14, ki6.M0(2131752733, null));
                        A9.N(hi2Var.N.edit_username);
                        A9.i = 1;
                        arrayList4.add(A9);
                    }
                    String M05 = ki6.M0(2131752750, null);
                    StringBuilder sb3 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights5 = hi2Var.N;
                    sb3.append((tL_businessBotRights5.view_gifts ? 1 : 0) + (tL_businessBotRights5.sell_gifts ? 1 : 0) + (tL_businessBotRights5.change_gift_settings ? 1 : 0) + (tL_businessBotRights5.transfer_and_upgrade_gifts ? 1 : 0) + (tL_businessBotRights5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    d3f o3 = d3f.o(-15, M05, sb3.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights6 = hi2Var.N;
                    o3.N(tL_businessBotRights6.view_gifts && tL_businessBotRights6.sell_gifts && tL_businessBotRights6.change_gift_settings && tL_businessBotRights6.transfer_and_upgrade_gifts && tL_businessBotRights6.transfer_stars);
                    o3.f = !hi2Var.V;
                    final byte b10 = 3;
                    o3.E = new View.OnClickListener() { // from class: ci2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b10;
                            hi2 hi2Var2 = hi2Var;
                            switch (b62) {
                                case 0:
                                    hi2Var2.Q = null;
                                    hi2Var2.c.j3.O(true);
                                    hi2Var2.i0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = hi2Var2.N;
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
                                    hi2Var2.c.j3.O(true);
                                    hi2Var2.i0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = hi2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        hi2Var2.h0(-14, true, new ai2(hi2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        hi2Var2.c.j3.O(true);
                                        hi2Var2.i0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = hi2Var2.N;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        hi2Var2.h0(-17, true, new ai2(hi2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        hi2Var2.c.j3.O(true);
                                        hi2Var2.i0(true);
                                        break;
                                    }
                                default:
                                    hi2Var2.N.manage_stories = !r4.manage_stories;
                                    hi2Var2.c.j3.O(true);
                                    hi2Var2.i0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o3);
                    if (hi2Var.V) {
                        d3f A10 = d3f.A(-16, ki6.M0(2131752745, null));
                        A10.N(hi2Var.N.view_gifts);
                        A10.i = 1;
                        arrayList4.add(A10);
                        d3f A11 = d3f.A(-17, ki6.M0(2131752749, null));
                        A11.N(hi2Var.N.sell_gifts);
                        A11.i = 1;
                        arrayList4.add(A11);
                        d3f A12 = d3f.A(-18, ki6.M0(2131752748, null));
                        A12.N(hi2Var.N.change_gift_settings);
                        A12.i = 1;
                        arrayList4.add(A12);
                        d3f A13 = d3f.A(-19, ki6.M0(2131752747, null));
                        A13.N(hi2Var.N.transfer_and_upgrade_gifts);
                        A13.i = 1;
                        arrayList4.add(A13);
                        d3f A14 = d3f.A(-20, ki6.M0(2131752746, null));
                        A14.N(hi2Var.N.transfer_stars);
                        A14.i = 1;
                        arrayList4.add(A14);
                    }
                    d3f o4 = d3f.o(-21, ki6.M0(2131752732, null), "");
                    o4.N(hi2Var.N.manage_stories);
                    final byte b11 = 4;
                    o4.E = new View.OnClickListener() { // from class: ci2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b11;
                            hi2 hi2Var2 = hi2Var;
                            switch (b62) {
                                case 0:
                                    hi2Var2.Q = null;
                                    hi2Var2.c.j3.O(true);
                                    hi2Var2.i0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = hi2Var2.N;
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
                                    hi2Var2.c.j3.O(true);
                                    hi2Var2.i0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = hi2Var2.N;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        hi2Var2.h0(-14, true, new ai2(hi2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        hi2Var2.c.j3.O(true);
                                        hi2Var2.i0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = hi2Var2.N;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        hi2Var2.h0(-17, true, new ai2(hi2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        hi2Var2.c.j3.O(true);
                                        hi2Var2.i0(true);
                                        break;
                                    }
                                default:
                                    hi2Var2.N.manage_stories = !r4.manage_stories;
                                    hi2Var2.c.j3.O(true);
                                    hi2Var2.i0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o4);
                    o4fVar2.U();
                    arrayList4.add(d3f.D(-4, null));
                    arrayList4.add(d3f.D(-5, null));
                    arrayList4.add(d3f.D(-6, null));
                    arrayList4.add(d3f.D(-7, null));
                    break;
                }
                break;
            case 6:
                ((dy3) this.b).y(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                break;
            case 7:
                fp2 fp2Var = (fp2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                arrayList5.add(d3f.G(0, nm.M(12.0f)));
                arrayList5.add(d3f.j(1, fp2Var.T1));
                arrayList5.add(d3f.G(2, nm.M(12.0f)));
                arrayList5.add(d3f.u(3, ki6.M0(2131751870, null)));
                fp2Var.W1 = arrayList5.size();
                String M06 = ki6.M0(2131751869, null);
                boolean z3 = fp2Var.V1;
                d3f z4 = d3f.z(yv7.g2, M06, ki6.M0(z3 ? 2131751868 : 2131751867, null));
                z4.N(!fp2Var.S1);
                arrayList5.add(z4);
                d3f z5 = d3f.z(yv7.f2, ki6.M0(2131751873, null), ki6.M0(z3 ? 2131751872 : 2131751871, null));
                z5.N(fp2Var.S1);
                arrayList5.add(z5);
                arrayList5.add(d3f.D(6, ki6.M0(2131751874, null)));
                break;
            case 8:
                ((ArrayList) obj).add(d3f.j(0, (mi2) ((up2) this.b).S1));
                break;
            case 9:
                ((fq2) this.b).w.c((ArrayList) obj);
                break;
            case 10:
                bw2 bw2Var = (bw2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                qzc b22 = bw2Var.getMessagesController().b2(Long.valueOf(bw2Var.L));
                arrayList6.add(d3f.k(bw2Var.Z));
                arrayList6.add(d3f.k(bw2Var.b));
                arrayList6.add(d3f.k(bw2Var.c));
                if (TextUtils.isEmpty(bw2Var.j0())) {
                    arrayList6.add(d3f.E(nm.L2(nm.X2(ki6.M0(2131748043, null)), n6f.k(b22, true), "%1$s")));
                } else if (bw2Var.O) {
                    arrayList6.add(d3f.E(nm.X2(ki6.a0("MobileVisibleInfo", null, 2131748042, n6f.k(b22, true)))));
                } else {
                    arrayList6.add(d3f.E(null));
                }
                if (bw2Var.M && bw2Var.O) {
                    d3f i9 = d3f.i(2, ki6.M0(2131754440, null));
                    i9.N(bw2Var.b0);
                    arrayList6.add(i9);
                    arrayList6.add(d3f.E(ki6.a0(null, null, 2131754439, n6f.k(b22, true))));
                }
                arrayList6.add(d3f.k(bw2Var.d));
                arrayList6.add(d3f.E(ki6.M0(2131754387, null)));
                if (!bw2Var.M) {
                    rzc c2 = bw2Var.getMessagesController().c2(bw2Var.L);
                    if (c2 != null && c2.birthday == null) {
                        arrayList6.add(d3f.k(bw2Var.J));
                    }
                    arrayList6.add(d3f.k(bw2Var.y));
                    arrayList6.add(d3f.k(bw2Var.H));
                    if (b22 != null && (userProfilePhoto = b22.photo) != null && userProfilePhoto.personal) {
                        arrayList6.add(d3f.k(bw2Var.I));
                    }
                    arrayList6.add(d3f.E(null));
                    d3f e = d3f.e(1, ki6.M0(2131751475, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(d3f.E(null));
                if (bw2Var.c0) {
                    nm.h3(new rv2(bw2Var, b22, b5));
                    bw2Var.c0 = false;
                    nm.i3(new pv2(bw2Var, b4), 200L);
                    break;
                }
                break;
            case 11:
                ((my2) this.b).f((Bitmap) obj, (Bitmap) obj2);
                break;
            case 12:
                jy2 jy2Var = (jy2) this.b;
                CharSequence charSequence = (CharSequence) obj;
                d8f d8fVar = (d8f) obj2;
                my2 my2Var = jy2Var.a;
                ky2 ky2Var = my2Var.l;
                if (ky2Var != null) {
                    ky2Var.C(charSequence, TextUtils.join("", my2Var.o), d8fVar != null ? new av1(jy2Var, d8fVar, (byte) 14) : null);
                    if (d8fVar == null) {
                        my2Var.d();
                        break;
                    }
                }
                break;
            case 13:
                m03 m03Var = (m03) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                ArrayList arrayList8 = m03Var.U1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int M = nm.M(13.0f) + ((nm.q.y - a.getCurrentActionBarHeight()) - nm.M(68.0f));
                    int M2 = nm.M(88.0f) + m03Var.f2;
                    arrayList7.add(d3f.G(0, M2));
                    int i10 = M - M2;
                    int size = arrayList8.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj3 = arrayList8.get(i11);
                        i11++;
                        for (t8d t8dVar : (List) m03Var.T1.get((String) obj3)) {
                            if (TextUtils.isEmpty(m03Var.W1) || waa.X0(t8dVar, nm.N3(m03Var.W1).toLowerCase())) {
                                i10 -= nm.M(44.0f);
                                boolean containsKey = m03Var.d2.containsKey(t8dVar.iso2);
                                int i12 = l03.b;
                                d3f M3 = d3f.M(l03.class);
                                M3.m = t8dVar.iso2;
                                M3.H = t8dVar;
                                M3.e = containsKey;
                                arrayList7.add(M3);
                            }
                        }
                    }
                    arrayList7.add(d3f.G(1, Math.max(0, i10)));
                    break;
                }
                break;
            case 14:
                e33 e33Var = (e33) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                arrayList9.add(d3f.k(e33Var.R1));
                arrayList9.add(d3f.E(null));
                ArrayList arrayList10 = e33Var.U1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    arrayList9.add(d3f.v(ki6.M0(2131749131, null)));
                    while (b5 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(b5);
                        l.getClass();
                        qzc b23 = gj7.w1(e33Var.a).b2(l);
                        if (b23 == null) {
                            break;
                        } else {
                            int i13 = gba.b;
                            d3f M4 = d3f.M(gba.class);
                            M4.H = b23;
                            M4.N(e33Var.V1.contains(l));
                            arrayList9.add(M4);
                            b5++;
                        }
                    }
                    break;
                }
                break;
            case 15:
                t33 t33Var = (t33) this.b;
                ArrayList arrayList11 = (ArrayList) obj;
                t1 t1Var = t33Var.a2;
                t1 t1Var2 = t1Var;
                if (t1Var == null) {
                    Context context = t33Var.getContext();
                    wie wieVar = t33Var.K0;
                    t1 t1Var3 = new t1((byte) 8, context, false);
                    t1Var3.setOrientation(1);
                    sa9 sa9Var = new sa9(context);
                    sa9Var.setAutoRepeat(true);
                    sa9Var.f(R.raw.utyan_streaming, yv7.w1, yv7.w1, null);
                    sa9Var.d();
                    t1Var3.addView(sa9Var, nqh.t(yv7.w1, yv7.w1, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(nm.o());
                    textView.setText(ki6.a0(null, null, 2131743887, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    cke.X(textView, aje.A6, wieVar);
                    t1Var3.addView(textView, nqh.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    cke.X(textView2, aje.d5, wieVar);
                    textView2.setText(ki6.a0(null, null, 2131742681, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    t1Var3.addView(textView2, nqh.t(-2, -2, 1, 28, 0, 28, 17));
                    t33Var.a2 = t1Var3;
                    t1Var2 = t1Var3;
                }
                arrayList11.add(d3f.k(t1Var2));
                arrayList11.add(d3f.E(null));
                arrayList11.add(d3f.v(ki6.M0(2131742876, null)));
                String str3 = t33Var.V1;
                String M07 = ki6.M0(2131742877, null);
                int i14 = s33.b;
                d3f M5 = d3f.M(s33.class);
                M5.m = str3;
                M5.o = M07;
                M5.j = false;
                M5.g = false;
                arrayList11.add(M5);
                SpannableStringBuilder spannableStringBuilder = t33Var.X1;
                String M08 = ki6.M0(2131742878, null);
                d3f M6 = d3f.M(s33.class);
                M6.m = spannableStringBuilder;
                M6.o = M08;
                M6.j = true;
                M6.g = false;
                arrayList11.add(M6);
                arrayList11.add(d3f.E(t33Var.Z1 ? ki6.M0(t33Var.R1 ? 2131742873 : 2131742874, null) : null));
                break;
            case 16:
                p63 p63Var = (p63) this.b;
                ued uedVar = (ued) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    g59.r(tL_error2.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    break;
                } else {
                    Utilities.d.b(new o63(p63Var, uedVar, b5));
                    break;
                }
            case 17:
                zm3 zm3Var = (zm3) this.b;
                zm3Var.U1 = (Long) obj;
                zm3Var.y5();
                break;
            case 18:
                ((Runnable) this.b).run();
                break;
            case 19:
                final rn3 rn3Var = (rn3) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                int i15 = rn3Var.T;
                en3 en3Var = rn3Var.n0;
                qn3 qn3Var = rn3Var.W;
                ArrayList arrayList13 = rn3Var.Z;
                boolean z6 = rn3Var.V;
                HashSet hashSet = new HashSet();
                if (TextUtils.isEmpty(rn3Var.k0)) {
                    ArrayList arrayList14 = sy6.e0(i15).p1;
                    ArrayList arrayList15 = new ArrayList();
                    if (arrayList14 != null) {
                        for (int i16 = 0; i16 < arrayList14.size(); i16++) {
                            qzc b24 = gj7.w1(i15).b2(Long.valueOf(fj3.n(((tsc) arrayList14.get(i16)).peer)));
                            if (b24 != null && b24.bot) {
                                arrayList15.add(b24);
                            }
                        }
                    }
                    rn3Var.d0 = arrayList12.size();
                    if (!arrayList15.isEmpty() && !z6) {
                        if (arrayList15.size() > 5) {
                            arrayList12.add(d3f.t(ki6.M0(2131745382, null), ki6.M0(rn3Var.a0 ? 2131744896 : 2131744895, null), new View.OnClickListener() { // from class: on3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b12 = b4;
                                    rn3 rn3Var2 = rn3Var;
                                    switch (b12) {
                                        case 0:
                                            rn3Var2.b0 = !rn3Var2.b0;
                                            rn3Var2.O(true);
                                            break;
                                        default:
                                            rn3Var2.a0 = !rn3Var2.a0;
                                            rn3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        } else {
                            arrayList12.add(d3f.s(ki6.M0(2131745382, null)));
                        }
                        int i17 = 0;
                        for (int i18 = 5; i17 < arrayList15.size() && (i17 < i18 || rn3Var.a0); i18 = 5) {
                            qzc qzcVar3 = (qzc) arrayList15.get(i17);
                            if (!hashSet.contains(Long.valueOf(qzcVar3.id))) {
                                hashSet.add(Long.valueOf(qzcVar3.id));
                                d3f x = d3f.x(qzcVar3);
                                x.r = true;
                                x.u = true;
                                x.I = en3Var;
                                arrayList12.add(x);
                            }
                            i17++;
                        }
                    }
                    hashSet.clear();
                    rn3Var.e0 = arrayList12.size();
                    ArrayList arrayList16 = qn3Var.h;
                    if (!arrayList16.isEmpty()) {
                        if (!z6) {
                            arrayList12.add(d3f.s(ki6.M0(2131745381, null)));
                        }
                        boolean z7 = false;
                        while (i3 < arrayList16.size()) {
                            qzc qzcVar4 = (qzc) arrayList16.get(i3);
                            if (!hashSet.contains(Long.valueOf(qzcVar4.id))) {
                                hashSet.add(Long.valueOf(qzcVar4.id));
                                d3f x2 = d3f.x(qzcVar4);
                                x2.r = true;
                                x2.s = true;
                                x2.u = true;
                                x2.I = en3Var;
                                arrayList12.add(x2);
                                z7 = true;
                            }
                            i3++;
                            z7 = z7;
                        }
                        if (qn3Var.c || !qn3Var.e) {
                            arrayList12.add(d3f.p(29));
                            arrayList12.add(d3f.p(29));
                            arrayList12.add(d3f.p(29));
                        }
                        z = z7 ? 1 : 0;
                    } else if (qn3Var.c || !qn3Var.e) {
                        if (!z6) {
                            arrayList12.add(d3f.p(30));
                        }
                        arrayList12.add(d3f.p(29));
                        arrayList12.add(d3f.p(29));
                        arrayList12.add(d3f.p(29));
                        arrayList12.add(d3f.p(29));
                    }
                    if (z) {
                        arrayList12.add(d3f.E(rn3Var.c0));
                        break;
                    }
                } else {
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.addAll(rn3Var.X);
                    arrayList17.addAll(rn3Var.Y);
                    if (!arrayList17.isEmpty()) {
                        if (arrayList17.size() <= 5 || arrayList13.isEmpty() || z6) {
                            arrayList12.add(d3f.s(ki6.M0(2131745384, null)));
                        } else {
                            arrayList12.add(d3f.t(ki6.M0(2131745384, null), ki6.M0(rn3Var.b0 ? 2131744896 : 2131744895, null), new View.OnClickListener() { // from class: on3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b12 = b5;
                                    rn3 rn3Var2 = rn3Var;
                                    switch (b12) {
                                        case 0:
                                            rn3Var2.b0 = !rn3Var2.b0;
                                            rn3Var2.O(true);
                                            break;
                                        default:
                                            rn3Var2.a0 = !rn3Var2.a0;
                                            rn3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        }
                        int size2 = arrayList17.size();
                        if (!rn3Var.b0 && !arrayList13.isEmpty() && !z6) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i19 = 0; i19 < size2; i19++) {
                            d3f x3 = d3f.x((TLObject) arrayList17.get(i19));
                            x3.u = true;
                            x3.I = en3Var;
                            arrayList12.add(x3);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z6) {
                        arrayList12.add(d3f.s(ki6.M0(2131745318, null)));
                        int size3 = arrayList13.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList13.get(i2);
                            i2++;
                            d3f d3fVar5 = new d3f(33);
                            d3fVar5.H = (xa7) obj4;
                            arrayList12.add(d3fVar5);
                        }
                        if (rn3Var.h0) {
                            arrayList12.add(d3f.p(1));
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
                e04 e04Var = (e04) this.b;
                String str4 = (String) obj;
                v04 v04Var = e04Var.r;
                v04Var.k1 = str4;
                v04Var.l1 = ((Integer) obj2).intValue();
                e04Var.c.G(str4);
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
