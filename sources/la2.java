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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class la2 implements jmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ la2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void b(Object obj, Object obj2) {
        final b6a b6aVar = (b6a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = b6aVar.S;
        ArrayList arrayList3 = b6aVar.Y;
        int i = b6aVar.Q;
        final byte b = 0;
        int i2 = 0;
        final byte b2 = 1;
        if (TextUtils.isEmpty(b6aVar.e0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    arrayList.add(zhc.t(fi6.M0(2131745379, null), fi6.M0(b6aVar.X ? 2131744974 : 2131744973, null), new View.OnClickListener() { // from class: gn3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b;
                            b6a b6aVar2 = b6aVar;
                            switch (b3) {
                                case 0:
                                    b6aVar2.X = !b6aVar2.X;
                                    b6aVar2.O(true);
                                    if (b6aVar2.X) {
                                        bm.w1(b6aVar2.g0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                                default:
                                    b6aVar2.W = !b6aVar2.W;
                                    b6aVar2.O(true);
                                    if (b6aVar2.W) {
                                        bm.w1(b6aVar2.g0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                            }
                        }
                    }));
                } else {
                    arrayList.add(zhc.s(fi6.M0(2131745379, null)));
                }
                int size = arrayList3.size();
                if (!b6aVar.X) {
                    size = Math.min(5, size);
                }
                for (int i3 = 0; i3 < size; i3++) {
                    zhc x = zhc.x((TLObject) arrayList3.get(i3));
                    x.J = true;
                    arrayList.add(x);
                }
            }
            HashMap hashMap = ij7.s1(i).S4;
            ii7 ii7Var = hashMap == null ? null : (ii7) hashMap.get(0L);
            if (ii7Var == null) {
                arrayList.add(zhc.p(30));
                arrayList.add(zhc.p(29));
                arrayList.add(zhc.p(29));
                arrayList.add(zhc.p(29));
                arrayList.add(zhc.p(29));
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
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.Chat M0 = ij7.s1(i).M0(Long.valueOf(chat.id));
                    if (bf2.r0(chat) && (M0 == null || bf2.r0(M0))) {
                        arrayList4.add(chat);
                    }
                }
            }
            if (!arrayList4.isEmpty()) {
                arrayList.add(zhc.s(fi6.M0(2131745351, null)));
            }
            int size3 = arrayList4.size();
            while (i2 < size3) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                arrayList.add(zhc.x((TLRPC.Chat) obj4));
            }
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = b6aVar.T;
        int size4 = arrayList7.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj5 = arrayList7.get(i5);
            i5++;
            TLRPC.Chat chat2 = (TLRPC.Chat) obj5;
            TLRPC.Chat M02 = ij7.s1(i).M0(Long.valueOf(chat2.id));
            if (bf2.r0(chat2) && (M02 == null || bf2.r0(M02))) {
                arrayList6.add(chat2);
            }
        }
        ArrayList arrayList8 = b6aVar.U;
        int size5 = arrayList8.size();
        int i6 = 0;
        while (i6 < size5) {
            Object obj6 = arrayList8.get(i6);
            i6++;
            TLRPC.Chat chat3 = (TLRPC.Chat) obj6;
            TLRPC.Chat M03 = ij7.s1(i).M0(Long.valueOf(chat3.id));
            if (bf2.r0(chat3) && (M03 == null || bf2.r0(M03))) {
                arrayList6.add(chat3);
            }
        }
        ArrayList arrayList9 = b6aVar.V;
        int size6 = arrayList9.size();
        int i7 = 0;
        while (i7 < size6) {
            Object obj7 = arrayList9.get(i7);
            i7++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj7;
            TLRPC.Chat M04 = ij7.s1(i).M0(Long.valueOf(chat4.id));
            if (bf2.r0(chat4) && (M04 == null || bf2.r0(M04))) {
                arrayList6.add(chat4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() <= 5 || arrayList2.isEmpty()) {
                arrayList.add(zhc.s(fi6.M0(2131745454, null)));
            } else {
                arrayList.add(zhc.t(fi6.M0(2131745454, null), fi6.M0(b6aVar.W ? 2131744974 : 2131744973, null), new View.OnClickListener() { // from class: gn3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        b6a b6aVar2 = b6aVar;
                        switch (b3) {
                            case 0:
                                b6aVar2.X = !b6aVar2.X;
                                b6aVar2.O(true);
                                if (b6aVar2.X) {
                                    bm.w1(b6aVar2.g0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                            default:
                                b6aVar2.W = !b6aVar2.W;
                                b6aVar2.O(true);
                                if (b6aVar2.W) {
                                    bm.w1(b6aVar2.g0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                        }
                    }
                }));
            }
            int size7 = arrayList6.size();
            if (!b6aVar.W && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i8 = 0; i8 < size7; i8++) {
                arrayList.add(zhc.x((TLObject) arrayList6.get(i8)));
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.add(zhc.s(fi6.M0(2131745396, null)));
        int size8 = arrayList2.size();
        while (b < size8) {
            Object obj8 = arrayList2.get(b);
            zhc zhcVar = new zhc(33);
            zhcVar.H = (xa7) obj8;
            arrayList.add(zhcVar);
            b++;
        }
        if (b6aVar.b0) {
            arrayList.add(zhc.p(1));
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) obj2;
        z5a z5aVar = (z5a) ((lo3) this.b);
        nm3 nm3Var = z5aVar.J0;
        bm.w1(nm3Var.getParentActivity().getCurrentFocus());
        q06 L = q06.L(nm3Var, (d49) obj);
        if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info) || !TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
            q06 M = L.M();
            M.b(R.drawable.ic_ab_back, fi6.M0(2131753742, null), new uo1(L, (byte) 7), false);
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
            L.b(R.drawable.msg_channel, fi6.M0(2131744808, null), new j20(L, M, (byte) 11), false);
        }
        L.b(R.drawable.msg_info, fi6.M0(2131754939, null), new cy8((Object) z5aVar, (Object) nm3Var, (Object) z5aVar.K0, (Object) L, (byte) 15), false);
        L.b(R.drawable.msg_block2, fi6.M0(2131745874, null), new cy8((Object) z5aVar, (Object) nm3Var, (Object) tL_sponsoredPeer, (Object) L, (byte) 16), false);
        L.k();
        L.b(R.drawable.msg_cancel, fi6.M0(2131745962, null), new aq9((Object) z5aVar, (Object) nm3Var, L, (byte) 14), false);
        L.Y(fi6.a0 ? 3 : 5);
        L.q0 = true;
        L.t = false;
        L.c0();
    }

    private final void d(Object obj, Object obj2) {
        nz3 nz3Var = (nz3) this.b;
        String str = (String) obj;
        yz3 yz3Var = nz3Var.s;
        yz3Var.h1 = str;
        yz3Var.i1 = ((Integer) obj2).intValue();
        nz3Var.c.D(str);
    }

    private final void e(Object obj, Object obj2) {
        m54 m54Var = (m54) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        v44 v44Var = m54Var.S1;
        if (v44Var == null || !(v44Var.getDrawable() instanceof xt2)) {
            return;
        }
        xt2 xt2Var = (xt2) m54Var.S1.getDrawable();
        int intValue = num.intValue();
        int intValue2 = num2.intValue();
        yt2 yt2Var = xt2Var.c;
        if (yt2Var.a != intValue) {
            yt2 yt2Var2 = xt2Var.g;
            if (yt2Var2 != null) {
                xt2Var.c = yt2Var2;
                yt2Var = yt2Var2;
            }
            if (yt2Var.a != intValue) {
                yt2Var = new yt2(intValue, yt2Var.b ? 1 : 0);
            }
            xt2Var.g = yt2Var;
            gn gnVar = xt2Var.e;
            if (gnVar != null) {
                gnVar.e(true, 0.0f);
            }
        }
        yt2 yt2Var3 = xt2Var.d;
        if (yt2Var3.a != intValue2) {
            yt2 yt2Var4 = xt2Var.h;
            if (yt2Var4 != null) {
                xt2Var.d = yt2Var4;
                yt2Var3 = yt2Var4;
            }
            if (yt2Var3.a != intValue2) {
                yt2Var3 = new yt2(intValue2, yt2Var3.b ? 1 : 0);
            }
            xt2Var.h = yt2Var3;
            gn gnVar2 = xt2Var.f;
            if (gnVar2 != null) {
                gnVar2.e(true, 0.0f);
            }
        }
        xt2Var.invalidateSelf();
        String str = (String) m54Var.S1.getTag();
        if (num.intValue() == -1 && num2.intValue() == -1) {
            oy3.j.remove(str);
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(num.intValue() >= 0 ? (String) zt2.a.get(num.intValue()) : "");
            sb.append("\u200d");
            sb.append(num2.intValue() >= 0 ? (String) zt2.a.get(num2.intValue()) : "");
            oy3.j.put(str, sb.toString());
        }
        oy3.r();
    }

    private final void f(Object obj, Object obj2) {
        m44 m44Var = (m44) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = m44Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            f44 f44Var = (f44) obj3;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = f44Var.b;
            if (tL_messages_stickerSet != null) {
                boolean z = tL_messages_stickerSet.set.id == m44Var.d;
                int i2 = o44.b;
                zhc M = zhc.M(o44.class);
                long j = tL_messages_stickerSet.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = tL_messages_stickerSet;
                M.e = z;
                arrayList.add(M);
            } else {
                TLRPC.StickerSetCovered stickerSetCovered = f44Var.a;
                if (stickerSetCovered != null) {
                    arrayList.add(o44.i(stickerSetCovered, f44Var, stickerSetCovered.set.id == m44Var.d));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        h54 h54Var = (h54) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = h54Var.F;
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
                boolean z = tL_messages_stickerSet.set.id == h54Var.d;
                int i2 = o44.b;
                zhc M = zhc.M(o44.class);
                long j = tL_messages_stickerSet.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = tL_messages_stickerSet;
                M.e = z;
                arrayList.add(M);
            }
        }
        ArrayList arrayList3 = h54Var.K;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            f44 f44Var = (f44) obj4;
            TLRPC.StickerSet stickerSet = f44Var.c;
            if (longSparseIntArray.indexOfKey(stickerSet.id) < 0) {
                longSparseIntArray.append(stickerSet.id, 1);
                arrayList.add(o44.i(f44Var.a, f44Var, stickerSet.id == h54Var.d));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        f64 f64Var = (f64) this.b;
        ArrayList arrayList = (ArrayList) obj;
        String M0 = fi6.M0(2131743547, null);
        zhc zhcVar = new zhc(2);
        zhcVar.m = M0;
        zhcVar.k = R.raw.topics_top;
        arrayList.add(zhcVar);
        zhc i = zhc.i(1, fi6.M0(2131743550, null));
        i.N(f64Var.c);
        arrayList.add(i);
        if (f64Var.c) {
            arrayList.add(zhc.E(null));
            arrayList.add(zhc.v(fi6.M0(2131743546, null)));
            sm3 sm3Var = new sm3(f64Var, (byte) 7);
            int i2 = d64.b;
            zhc M = zhc.M(d64.class);
            M.d = 2;
            M.H = sm3Var;
            M.A = f64Var.e ? 2 : f64Var.d ? 0 : 1;
            arrayList.add(M);
            arrayList.add(zhc.E(fi6.M0(2131743545, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        ek5 ek5Var = (ek5) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(zhc.k(ek5Var.P1));
        arrayList.add(fa4.i(fi6.M0(2131750826, null), fi6.M0(2131750827, null), R.drawable.msg_gift_premium));
        arrayList.add(fa4.i(fi6.M0(2131750824, null), bm.G2(bm.Q2(fi6.M0(2131750825, null), -1, 0, new ty3((Object) ek5Var, (byte) 13), null), true), R.drawable.msg_bot));
        arrayList.add(fa4.i(fi6.M0(2131750822, null), fi6.M0(2131750823, null), R.drawable.menu_unlock));
        arrayList.add(fa4.i(fi6.M0(2131750820, null), fi6.M0(2131750821, null), R.drawable.menu_feature_paid));
        arrayList.add(zhc.F(bm.M(68.0f)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jmc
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
                ra2 ra2Var = (ra2) this.b;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = ra2Var.G;
                tub tubVar = ra2Var.e;
                if (tubVar != null && ra2Var.f != null) {
                    arrayList.add(zhc.j(1, tubVar));
                    arrayList.add(zhc.l(2, ra2Var.f));
                    int i5 = ra2Var.Z;
                    if (i5 == 1 || i5 == 0 || ra2Var.a) {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            View view = (View) arrayList2.get(i6);
                            arrayList.add(((Boolean) ra2Var.H.get(i6)).booleanValue() ? zhc.l(i6 + 100, view) : zhc.j(i6 + 100, view));
                        }
                        break;
                    }
                }
                break;
            case 1:
                fb2 fb2Var = (fb2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    m41.b0(fb2Var).g0(tL_error, false);
                }
                bm.E2(fb2Var.k0);
                bm.E2(fb2Var.h0);
                bm.E2(fb2Var.j0);
                break;
            case 2:
                hh2 hh2Var = (hh2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    hh2Var.getMessagesController().Z3(updates, false);
                    break;
                }
                break;
            case 3:
                bm.g3(new kh2((ji2) this.b, (byte) 1), 1000L);
                break;
            case 4:
                ni2 ni2Var = (ni2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                kjc kjcVar = (kjc) obj2;
                kjcVar.G = true;
                arrayList3.add(zhc.l(-5, ni2Var.R1));
                TL_account.TL_connectedBot tL_connectedBot = ni2Var.O1;
                if (tL_connectedBot != null) {
                    if (TLObject.hasFlag(tL_connectedBot.flags, 1) || TLObject.hasFlag(tL_connectedBot.flags, 2) || TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                        arrayList3.add(zhc.v(fi6.M0(2131745193, null)));
                        if (TLObject.hasFlag(tL_connectedBot.flags, 1)) {
                            arrayList3.add(zhc.f(fi6.M0(2131745190, null), tL_connectedBot.device, 1));
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                            i = 2;
                            arrayList3.add(zhc.f(fi6.M0(2131745189, null), tL_connectedBot.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, i)) {
                            arrayList3.add(zhc.f(fi6.M0(2131745191, null), fi6.x(tL_connectedBot.date, false), 3));
                        }
                        arrayList3.add(zhc.E(null));
                    }
                    kjcVar.V();
                    arrayList3.add(zhc.v(fi6.M0(2131752794, null)));
                    zhc y = zhc.y(-1, fi6.M0(2131752756, null));
                    y.N(ni2Var.W1);
                    arrayList3.add(y);
                    int i7 = ni2.b2;
                    zhc y2 = zhc.y(-2, fi6.M0(2131752751, null));
                    y2.N(!ni2Var.W1);
                    arrayList3.add(y2);
                    kjcVar.U();
                    arrayList3.add(zhc.E(null));
                    d61 d61Var = ni2Var.Q1;
                    if (d61Var != null) {
                        d61Var.a(arrayList3, kjcVar, true);
                    }
                    arrayList3.add(zhc.E(fi6.M0(2131752793, null)));
                    break;
                }
                break;
            case 5:
                final wi2 wi2Var = (wi2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                kjc kjcVar2 = (kjc) obj2;
                LongSparseArray longSparseArray = wi2Var.O;
                String M0 = fi6.M0(2131752758, null);
                String M02 = fi6.M0(2131752757, null);
                zhc zhcVar = new zhc(2);
                zhcVar.m = M0;
                zhcVar.p = M02;
                zhcVar.n = "tg_superplaceholders_android_2";
                zhcVar.o = "🤖🏝️";
                zhcVar.A = ov7.E1;
                arrayList4.add(zhcVar);
                if (wi2Var.N != null) {
                    kjcVar2.V();
                    long j = wi2Var.N.id;
                    zhc zhcVar2 = new zhc(13);
                    zhcVar2.y = j;
                    zhcVar2.N(true);
                    zhcVar2.E = new View.OnClickListener() { // from class: ri2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b7 = b6;
                            wi2 wi2Var2 = wi2Var;
                            switch (b7) {
                                case 0:
                                    wi2Var2.N = null;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights = wi2Var2.K;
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
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights2 = wi2Var2.K;
                                    if (!tL_businessBotRights2.edit_name || !tL_businessBotRights2.edit_bio || !tL_businessBotRights2.edit_profile_photo || !tL_businessBotRights2.edit_username) {
                                        wi2Var2.a0(-14, true, new pi2(wi2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights2.edit_username = false;
                                        tL_businessBotRights2.edit_profile_photo = false;
                                        tL_businessBotRights2.edit_bio = false;
                                        tL_businessBotRights2.edit_name = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = wi2Var2.K;
                                    if (!tL_businessBotRights3.view_gifts || !tL_businessBotRights3.sell_gifts || !tL_businessBotRights3.change_gift_settings || !tL_businessBotRights3.transfer_and_upgrade_gifts || !tL_businessBotRights3.transfer_stars) {
                                        wi2Var2.a0(-17, true, new pi2(wi2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights3.transfer_stars = false;
                                        tL_businessBotRights3.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights3.change_gift_settings = false;
                                        tL_businessBotRights3.sell_gifts = false;
                                        tL_businessBotRights3.view_gifts = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        break;
                                    }
                                default:
                                    wi2Var2.K.manage_stories = !r4.manage_stories;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(zhcVar2);
                    kjcVar2.U();
                    b = 1;
                } else {
                    kjcVar2.V();
                    arrayList4.add(zhc.k(wi2Var.e));
                    longSparseArray.clear();
                    int i8 = 0;
                    byte b7 = 0;
                    while (i8 < wi2Var.d.d.size()) {
                        TLObject tLObject = (TLObject) wi2Var.d.d.get(i8);
                        if (tLObject instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) tLObject;
                            if (user.bot) {
                                byte b8 = b5;
                                i2 = i8;
                                long j2 = user.id;
                                String str = wi2Var.E;
                                b3 = b8;
                                zhc zhcVar3 = new zhc(13);
                                zhcVar3.y = j2;
                                zhcVar3.o = str;
                                arrayList4.add(zhcVar3);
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
                    for (int i9 = 0; i9 < wi2Var.d.e.size(); i9++) {
                        TLObject tLObject2 = (TLObject) wi2Var.d.e.get(i9);
                        if (tLObject2 instanceof TLRPC.User) {
                            TLRPC.User user2 = (TLRPC.User) tLObject2;
                            if (user2.bot) {
                                long j3 = user2.id;
                                String str2 = wi2Var.E;
                                zhc zhcVar4 = new zhc(13);
                                zhcVar4.y = j3;
                                zhcVar4.o = str2;
                                arrayList4.add(zhcVar4);
                                longSparseArray.put(user2.id, user2);
                                b7 = b;
                            }
                        }
                    }
                    if (longSparseArray.size() > 0 || !(!TextUtils.isEmpty(wi2Var.f.getText().toString()) || wi2Var.d.e() || wi2Var.y)) {
                        b2 = b7;
                    } else {
                        arrayList4.add(zhc.k(wi2Var.n));
                        b2 = b;
                    }
                    wi2Var.h.setVisibility(b2 != 0 ? 0 : 8);
                    kjcVar2.U();
                }
                arrayList4.add(zhc.E(fi6.M0(2131752790, null)));
                kjcVar2.V();
                zhc v = zhc.v(fi6.M0(2131752794, null));
                v.g = wi2Var.N != null ? b : 0;
                arrayList4.add(v);
                zhc y3 = zhc.y(-1, fi6.M0(2131752756, null));
                y3.N(wi2Var.J);
                y3.g = wi2Var.N != null ? b : 0;
                arrayList4.add(y3);
                zhc y4 = zhc.y(-2, fi6.M0(2131752751, null));
                y4.N(!wi2Var.J);
                y4.g = wi2Var.N != null ? b : 0;
                arrayList4.add(y4);
                kjcVar2.U();
                arrayList4.add(zhc.E(null));
                wi2Var.w.a(arrayList4, kjcVar2, wi2Var.N != null ? b : 0);
                arrayList4.add(zhc.E(fi6.M0(2131752793, null)));
                if (wi2Var.N != null) {
                    kjcVar2.V();
                    arrayList4.add(zhc.v(fi6.M0(2131752783, null)));
                    String M03 = fi6.M0(2131752770, null);
                    StringBuilder sb = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights = wi2Var.K;
                    sb.append((tL_businessBotRights.reply ? 1 : 0) + 1 + (tL_businessBotRights.read_messages ? 1 : 0) + (tL_businessBotRights.delete_sent_messages ? 1 : 0) + (tL_businessBotRights.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    zhc o = zhc.o(-4, M03, sb.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights2 = wi2Var.K;
                    o.N((tL_businessBotRights2.reply && tL_businessBotRights2.read_messages && tL_businessBotRights2.delete_received_messages && tL_businessBotRights2.delete_sent_messages) ? b : 0);
                    o.f = !wi2Var.Q;
                    boolean z2 = b;
                    final byte b9 = z2 ? (byte) 1 : (byte) 0;
                    o.E = new View.OnClickListener() { // from class: ri2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b9;
                            wi2 wi2Var2 = wi2Var;
                            switch (b72) {
                                case 0:
                                    wi2Var2.N = null;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = wi2Var2.K;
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
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = wi2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        wi2Var2.a0(-14, true, new pi2(wi2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = wi2Var2.K;
                                    if (!tL_businessBotRights32.view_gifts || !tL_businessBotRights32.sell_gifts || !tL_businessBotRights32.change_gift_settings || !tL_businessBotRights32.transfer_and_upgrade_gifts || !tL_businessBotRights32.transfer_stars) {
                                        wi2Var2.a0(-17, true, new pi2(wi2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights32.transfer_stars = false;
                                        tL_businessBotRights32.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights32.change_gift_settings = false;
                                        tL_businessBotRights32.sell_gifts = false;
                                        tL_businessBotRights32.view_gifts = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        break;
                                    }
                                default:
                                    wi2Var2.K.manage_stories = !r4.manage_stories;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o);
                    if (wi2Var.Q) {
                        zhc A = zhc.A(-5, fi6.M0(2131752772, null));
                        A.N(z2);
                        A.g = false;
                        A.i = z2 ? 1 : 0;
                        arrayList4.add(A);
                        zhc A2 = zhc.A(-6, fi6.M0(2131752771, null));
                        A2.N(wi2Var.K.reply);
                        A2.i = z2 ? 1 : 0;
                        arrayList4.add(A2);
                        zhc A3 = zhc.A(-7, fi6.M0(2131752773, null));
                        A3.N(wi2Var.K.read_messages);
                        A3.i = z2 ? 1 : 0;
                        arrayList4.add(A3);
                        zhc A4 = zhc.A(-8, fi6.M0(2131752774, null));
                        A4.N(wi2Var.K.delete_sent_messages);
                        A4.i = z2 ? 1 : 0;
                        arrayList4.add(A4);
                        zhc A5 = zhc.A(-9, fi6.M0(2131752775, null));
                        A5.N(wi2Var.K.delete_received_messages);
                        A5.i = z2 ? 1 : 0;
                        arrayList4.add(A5);
                    }
                    String M04 = fi6.M0(2131752766, null);
                    StringBuilder sb2 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights3 = wi2Var.K;
                    sb2.append((tL_businessBotRights3.edit_name ? 1 : 0) + (tL_businessBotRights3.edit_bio ? 1 : 0) + (tL_businessBotRights3.edit_profile_photo ? 1 : 0) + (tL_businessBotRights3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    zhc o2 = zhc.o(-10, M04, sb2.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights4 = wi2Var.K;
                    o2.N(tL_businessBotRights4.edit_name && tL_businessBotRights4.edit_bio && tL_businessBotRights4.edit_profile_photo && tL_businessBotRights4.edit_username);
                    o2.f = !wi2Var.R;
                    final byte b10 = 2;
                    o2.E = new View.OnClickListener() { // from class: ri2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b10;
                            wi2 wi2Var2 = wi2Var;
                            switch (b72) {
                                case 0:
                                    wi2Var2.N = null;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = wi2Var2.K;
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
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = wi2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        wi2Var2.a0(-14, true, new pi2(wi2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = wi2Var2.K;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        wi2Var2.a0(-17, true, new pi2(wi2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        break;
                                    }
                                default:
                                    wi2Var2.K.manage_stories = !r4.manage_stories;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o2);
                    if (wi2Var.R) {
                        zhc A6 = zhc.A(-11, fi6.M0(2131752768, null));
                        A6.N(wi2Var.K.edit_name);
                        A6.i = 1;
                        arrayList4.add(A6);
                        zhc A7 = zhc.A(-12, fi6.M0(2131752769, null));
                        A7.N(wi2Var.K.edit_bio);
                        A7.i = 1;
                        arrayList4.add(A7);
                        zhc A8 = zhc.A(-13, fi6.M0(2131752767, null));
                        A8.N(wi2Var.K.edit_profile_photo);
                        A8.i = 1;
                        arrayList4.add(A8);
                        zhc A9 = zhc.A(-14, fi6.M0(2131752765, null));
                        A9.N(wi2Var.K.edit_username);
                        A9.i = 1;
                        arrayList4.add(A9);
                    }
                    String M05 = fi6.M0(2131752782, null);
                    StringBuilder sb3 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights5 = wi2Var.K;
                    sb3.append((tL_businessBotRights5.view_gifts ? 1 : 0) + (tL_businessBotRights5.sell_gifts ? 1 : 0) + (tL_businessBotRights5.change_gift_settings ? 1 : 0) + (tL_businessBotRights5.transfer_and_upgrade_gifts ? 1 : 0) + (tL_businessBotRights5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    zhc o3 = zhc.o(-15, M05, sb3.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights6 = wi2Var.K;
                    o3.N(tL_businessBotRights6.view_gifts && tL_businessBotRights6.sell_gifts && tL_businessBotRights6.change_gift_settings && tL_businessBotRights6.transfer_and_upgrade_gifts && tL_businessBotRights6.transfer_stars);
                    o3.f = !wi2Var.S;
                    final byte b11 = 3;
                    o3.E = new View.OnClickListener() { // from class: ri2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b11;
                            wi2 wi2Var2 = wi2Var;
                            switch (b72) {
                                case 0:
                                    wi2Var2.N = null;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = wi2Var2.K;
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
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = wi2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        wi2Var2.a0(-14, true, new pi2(wi2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = wi2Var2.K;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        wi2Var2.a0(-17, true, new pi2(wi2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        break;
                                    }
                                default:
                                    wi2Var2.K.manage_stories = !r4.manage_stories;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o3);
                    if (wi2Var.S) {
                        zhc A10 = zhc.A(-16, fi6.M0(2131752777, null));
                        A10.N(wi2Var.K.view_gifts);
                        A10.i = 1;
                        arrayList4.add(A10);
                        zhc A11 = zhc.A(-17, fi6.M0(2131752781, null));
                        A11.N(wi2Var.K.sell_gifts);
                        A11.i = 1;
                        arrayList4.add(A11);
                        zhc A12 = zhc.A(-18, fi6.M0(2131752780, null));
                        A12.N(wi2Var.K.change_gift_settings);
                        A12.i = 1;
                        arrayList4.add(A12);
                        zhc A13 = zhc.A(-19, fi6.M0(2131752779, null));
                        A13.N(wi2Var.K.transfer_and_upgrade_gifts);
                        A13.i = 1;
                        arrayList4.add(A13);
                        zhc A14 = zhc.A(-20, fi6.M0(2131752778, null));
                        A14.N(wi2Var.K.transfer_stars);
                        A14.i = 1;
                        arrayList4.add(A14);
                    }
                    zhc o4 = zhc.o(-21, fi6.M0(2131752764, null), "");
                    o4.N(wi2Var.K.manage_stories);
                    final byte b12 = 4;
                    o4.E = new View.OnClickListener() { // from class: ri2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b12;
                            wi2 wi2Var2 = wi2Var;
                            switch (b72) {
                                case 0:
                                    wi2Var2.N = null;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = wi2Var2.K;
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
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = wi2Var2.K;
                                    if (!tL_businessBotRights22.edit_name || !tL_businessBotRights22.edit_bio || !tL_businessBotRights22.edit_profile_photo || !tL_businessBotRights22.edit_username) {
                                        wi2Var2.a0(-14, true, new pi2(wi2Var2, (byte) 2));
                                        break;
                                    } else {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = wi2Var2.K;
                                    if (!tL_businessBotRights322.view_gifts || !tL_businessBotRights322.sell_gifts || !tL_businessBotRights322.change_gift_settings || !tL_businessBotRights322.transfer_and_upgrade_gifts || !tL_businessBotRights322.transfer_stars) {
                                        wi2Var2.a0(-17, true, new pi2(wi2Var2, (byte) 1));
                                        break;
                                    } else {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        break;
                                    }
                                default:
                                    wi2Var2.K.manage_stories = !r4.manage_stories;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o4);
                    kjcVar2.U();
                    arrayList4.add(zhc.D(-4, null));
                    arrayList4.add(zhc.D(-5, null));
                    arrayList4.add(zhc.D(-6, null));
                    arrayList4.add(zhc.D(-7, null));
                    break;
                }
                break;
            case 6:
                ((vt4) this.b).T(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                break;
            case 7:
                vp2 vp2Var = (vp2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                arrayList5.add(zhc.G(0, bm.M(12.0f)));
                arrayList5.add(zhc.j(1, vp2Var.Q1));
                arrayList5.add(zhc.G(2, bm.M(12.0f)));
                arrayList5.add(zhc.u(3, fi6.M0(2131751906, null)));
                vp2Var.T1 = arrayList5.size();
                String M06 = fi6.M0(2131751905, null);
                boolean z3 = vp2Var.S1;
                zhc z4 = zhc.z(ov7.g2, M06, fi6.M0(z3 ? 2131751904 : 2131751903, null));
                z4.N(!vp2Var.P1);
                arrayList5.add(z4);
                zhc z5 = zhc.z(ov7.f2, fi6.M0(2131751909, null), fi6.M0(z3 ? 2131751908 : 2131751907, null));
                z5.N(vp2Var.P1);
                arrayList5.add(z5);
                arrayList5.add(zhc.D(6, fi6.M0(2131751910, null)));
                break;
            case 8:
                ((ArrayList) obj).add(zhc.j(0, ((jq2) this.b).O1));
                break;
            case 9:
                ((tq2) this.b).w.c((ArrayList) obj);
                break;
            case 10:
                tw2 tw2Var = (tw2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                TLRPC.User X1 = tw2Var.getMessagesController().X1(Long.valueOf(tw2Var.I));
                arrayList6.add(zhc.k(tw2Var.W));
                arrayList6.add(zhc.k(tw2Var.b));
                arrayList6.add(zhc.k(tw2Var.c));
                if (TextUtils.isEmpty(tw2Var.c0())) {
                    arrayList6.add(zhc.E(bm.J2(bm.V2(fi6.M0(2131748120, null)), klc.k(X1, true), "%1$s")));
                } else if (tw2Var.L) {
                    arrayList6.add(zhc.E(bm.V2(fi6.a0("MobileVisibleInfo", null, 2131748119, klc.k(X1, true)))));
                } else {
                    arrayList6.add(zhc.E(null));
                }
                if (tw2Var.J && tw2Var.L) {
                    zhc i10 = zhc.i(2, fi6.M0(2131754440, null));
                    i10.N(tw2Var.Y);
                    arrayList6.add(i10);
                    arrayList6.add(zhc.E(fi6.a0(null, null, 2131754439, klc.k(X1, true))));
                }
                arrayList6.add(zhc.k(tw2Var.d));
                arrayList6.add(zhc.E(fi6.M0(2131754387, null)));
                if (!tw2Var.J) {
                    TLRPC.UserFull Y1 = tw2Var.getMessagesController().Y1(tw2Var.I);
                    if (Y1 != null && Y1.birthday == null) {
                        arrayList6.add(zhc.k(tw2Var.G));
                    }
                    arrayList6.add(zhc.k(tw2Var.y));
                    arrayList6.add(zhc.k(tw2Var.E));
                    if (X1 != null && (userProfilePhoto = X1.photo) != null && userProfilePhoto.personal) {
                        arrayList6.add(zhc.k(tw2Var.F));
                    }
                    arrayList6.add(zhc.E(null));
                    zhc e = zhc.e(1, fi6.M0(2131751511, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(zhc.E(null));
                if (tw2Var.Z) {
                    bm.f3(new iw2(tw2Var, X1, b6));
                    tw2Var.Z = false;
                    bm.g3(new gw2(tw2Var, b5), 200L);
                    break;
                }
                break;
            case 11:
                ((iz2) this.b).f((Bitmap) obj, (Bitmap) obj2);
                break;
            case 12:
                ez2 ez2Var = (ez2) this.b;
                CharSequence charSequence = (CharSequence) obj;
                qmc qmcVar = (qmc) obj2;
                iz2 iz2Var = ez2Var.a;
                gz2 gz2Var = iz2Var.l;
                if (gz2Var != null) {
                    gz2Var.w(charSequence, TextUtils.join("", iz2Var.o), qmcVar != null ? new tx1(ez2Var, qmcVar, b4) : null);
                    if (qmcVar == null) {
                        iz2Var.d();
                        break;
                    }
                }
                break;
            case 13:
                i13 i13Var = (i13) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                ArrayList arrayList8 = i13Var.R1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int M = bm.M(13.0f) + ((bm.q.y - a.getCurrentActionBarHeight()) - bm.M(68.0f));
                    int M2 = bm.M(88.0f) + i13Var.c2;
                    arrayList7.add(zhc.G(0, M2));
                    int i11 = M - M2;
                    int size = arrayList8.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj3 = arrayList8.get(i12);
                        i12++;
                        for (TLRPC.TL_help_country tL_help_country : (List) i13Var.Q1.get((String) obj3)) {
                            if (TextUtils.isEmpty(i13Var.T1) || oba.W0(tL_help_country, bm.L3(i13Var.T1).toLowerCase())) {
                                i11 -= bm.M(44.0f);
                                boolean containsKey = i13Var.a2.containsKey(tL_help_country.iso2);
                                int i13 = h13.b;
                                zhc M3 = zhc.M(h13.class);
                                M3.m = tL_help_country.iso2;
                                M3.H = tL_help_country;
                                M3.e = containsKey;
                                arrayList7.add(M3);
                            }
                        }
                    }
                    arrayList7.add(zhc.G(1, Math.max(0, i11)));
                    break;
                }
                break;
            case 14:
                c43 c43Var = (c43) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                arrayList9.add(zhc.k(c43Var.O1));
                arrayList9.add(zhc.E(null));
                ArrayList arrayList10 = c43Var.R1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    arrayList9.add(zhc.v(fi6.M0(2131749210, null)));
                    while (b6 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(b6);
                        l.getClass();
                        TLRPC.User X12 = ij7.s1(c43Var.a).X1(l);
                        if (X12 == null) {
                            break;
                        } else {
                            int i14 = yba.b;
                            zhc M4 = zhc.M(yba.class);
                            M4.H = X12;
                            M4.N(c43Var.S1.contains(l));
                            arrayList9.add(M4);
                            b6++;
                        }
                    }
                    break;
                }
                break;
            case 15:
                r43 r43Var = (r43) this.b;
                ArrayList arrayList11 = (ArrayList) obj;
                u1 u1Var = r43Var.X1;
                u1 u1Var2 = u1Var;
                if (u1Var == null) {
                    Context context = r43Var.getContext();
                    rxb rxbVar = r43Var.H0;
                    u1 u1Var3 = new u1((byte) 6, context, false);
                    u1Var3.setOrientation(1);
                    db9 db9Var = new db9(context);
                    db9Var.setAutoRepeat(true);
                    db9Var.f(R.raw.utyan_streaming, ov7.w1, ov7.w1, null);
                    db9Var.d();
                    u1Var3.addView(db9Var, x2f.t(ov7.w1, ov7.w1, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(bm.o());
                    textView.setText(fi6.a0(null, null, 2131743994, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    xyb.X(textView, vxb.A6, rxbVar);
                    u1Var3.addView(textView, x2f.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    xyb.X(textView2, vxb.d5, rxbVar);
                    textView2.setText(fi6.a0(null, null, 2131742790, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var3.addView(textView2, x2f.t(-2, -2, 1, 28, 0, 28, 17));
                    r43Var.X1 = u1Var3;
                    u1Var2 = u1Var3;
                }
                arrayList11.add(zhc.k(u1Var2));
                arrayList11.add(zhc.E(null));
                arrayList11.add(zhc.v(fi6.M0(2131742985, null)));
                String str3 = r43Var.S1;
                String M07 = fi6.M0(2131742986, null);
                int i15 = q43.b;
                zhc M5 = zhc.M(q43.class);
                M5.m = str3;
                M5.o = M07;
                M5.j = false;
                M5.g = false;
                arrayList11.add(M5);
                SpannableStringBuilder spannableStringBuilder = r43Var.U1;
                String M08 = fi6.M0(2131742987, null);
                zhc M6 = zhc.M(q43.class);
                M6.m = spannableStringBuilder;
                M6.o = M08;
                M6.j = true;
                M6.g = false;
                arrayList11.add(M6);
                arrayList11.add(zhc.E(r43Var.W1 ? fi6.M0(r43Var.O1 ? 2131742982 : 2131742983, null) : null));
                break;
            case 16:
                n73 n73Var = (n73) this.b;
                TL_wallet.currencyRates currencyrates = (TL_wallet.currencyRates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    ms9.r(tL_error2.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    break;
                } else {
                    Utilities.d.b(new m73(n73Var, currencyrates, b6));
                    break;
                }
            case 17:
                nm3 nm3Var = (nm3) this.b;
                nm3Var.R1 = (Long) obj;
                nm3Var.r5();
                break;
            case 18:
                ((Runnable) this.b).run();
                break;
            case 19:
                final fn3 fn3Var = (fn3) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                int i16 = fn3Var.Q;
                sm3 sm3Var = fn3Var.k0;
                en3 en3Var = fn3Var.T;
                ArrayList arrayList13 = fn3Var.W;
                boolean z6 = fn3Var.S;
                HashSet hashSet = new HashSet();
                if (TextUtils.isEmpty(fn3Var.h0)) {
                    ArrayList arrayList14 = my6.d0(i16).m1;
                    ArrayList arrayList15 = new ArrayList();
                    if (arrayList14 != null) {
                        for (int i17 = 0; i17 < arrayList14.size(); i17++) {
                            TLRPC.User X13 = ij7.s1(i16).X1(Long.valueOf(ri3.n(((TLRPC.TL_topPeer) arrayList14.get(i17)).peer)));
                            if (X13 != null && X13.bot) {
                                arrayList15.add(X13);
                            }
                        }
                    }
                    fn3Var.a0 = arrayList12.size();
                    if (!arrayList15.isEmpty() && !z6) {
                        if (arrayList15.size() > 5) {
                            arrayList12.add(zhc.t(fi6.M0(2131745460, null), fi6.M0(fn3Var.X ? 2131744974 : 2131744973, null), new View.OnClickListener() { // from class: cn3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b13 = b5;
                                    fn3 fn3Var2 = fn3Var;
                                    switch (b13) {
                                        case 0:
                                            fn3Var2.Y = !fn3Var2.Y;
                                            fn3Var2.O(true);
                                            break;
                                        default:
                                            fn3Var2.X = !fn3Var2.X;
                                            fn3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        } else {
                            arrayList12.add(zhc.s(fi6.M0(2131745460, null)));
                        }
                        for (int i18 = 0; i18 < arrayList15.size() && (i18 < 5 || fn3Var.X); i18++) {
                            TLRPC.User user3 = (TLRPC.User) arrayList15.get(i18);
                            if (!hashSet.contains(Long.valueOf(user3.id))) {
                                hashSet.add(Long.valueOf(user3.id));
                                zhc x = zhc.x(user3);
                                x.r = true;
                                x.u = true;
                                x.I = sm3Var;
                                arrayList12.add(x);
                            }
                        }
                    }
                    hashSet.clear();
                    fn3Var.b0 = arrayList12.size();
                    ArrayList arrayList16 = en3Var.h;
                    if (!arrayList16.isEmpty()) {
                        if (!z6) {
                            arrayList12.add(zhc.s(fi6.M0(2131745459, null)));
                        }
                        boolean z7 = false;
                        while (i4 < arrayList16.size()) {
                            TLRPC.User user4 = (TLRPC.User) arrayList16.get(i4);
                            if (!hashSet.contains(Long.valueOf(user4.id))) {
                                hashSet.add(Long.valueOf(user4.id));
                                zhc x2 = zhc.x(user4);
                                x2.r = true;
                                x2.s = true;
                                x2.u = true;
                                x2.I = sm3Var;
                                arrayList12.add(x2);
                                z7 = true;
                            }
                            i4++;
                            z7 = z7;
                        }
                        if (en3Var.c || !en3Var.e) {
                            arrayList12.add(zhc.p(29));
                            arrayList12.add(zhc.p(29));
                            arrayList12.add(zhc.p(29));
                        }
                        z = z7 ? 1 : 0;
                    } else if (en3Var.c || !en3Var.e) {
                        if (!z6) {
                            arrayList12.add(zhc.p(30));
                        }
                        arrayList12.add(zhc.p(29));
                        arrayList12.add(zhc.p(29));
                        arrayList12.add(zhc.p(29));
                        arrayList12.add(zhc.p(29));
                    }
                    if (z) {
                        arrayList12.add(zhc.E(fn3Var.Z));
                        break;
                    }
                } else {
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.addAll(fn3Var.U);
                    arrayList17.addAll(fn3Var.V);
                    if (!arrayList17.isEmpty()) {
                        if (arrayList17.size() <= 5 || arrayList13.isEmpty() || z6) {
                            arrayList12.add(zhc.s(fi6.M0(2131745462, null)));
                        } else {
                            arrayList12.add(zhc.t(fi6.M0(2131745462, null), fi6.M0(fn3Var.Y ? 2131744974 : 2131744973, null), new View.OnClickListener() { // from class: cn3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b13 = b6;
                                    fn3 fn3Var2 = fn3Var;
                                    switch (b13) {
                                        case 0:
                                            fn3Var2.Y = !fn3Var2.Y;
                                            fn3Var2.O(true);
                                            break;
                                        default:
                                            fn3Var2.X = !fn3Var2.X;
                                            fn3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        }
                        int size2 = arrayList17.size();
                        if (!fn3Var.Y && !arrayList13.isEmpty() && !z6) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i19 = 0; i19 < size2; i19++) {
                            zhc x3 = zhc.x((TLObject) arrayList17.get(i19));
                            x3.u = true;
                            x3.I = sm3Var;
                            arrayList12.add(x3);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z6) {
                        arrayList12.add(zhc.s(fi6.M0(2131745396, null)));
                        int size3 = arrayList13.size();
                        while (i3 < size3) {
                            Object obj4 = arrayList13.get(i3);
                            i3++;
                            zhc zhcVar5 = new zhc(33);
                            zhcVar5.H = (xa7) obj4;
                            arrayList12.add(zhcVar5);
                        }
                        if (fn3Var.e0) {
                            arrayList12.add(zhc.p(1));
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
                hz3 hz3Var = (hz3) this.b;
                String str4 = (String) obj;
                yz3 yz3Var = hz3Var.r;
                yz3Var.h1 = str4;
                yz3Var.i1 = ((Integer) obj2).intValue();
                hz3Var.c.G(str4);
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
                MediaController y5 = MediaController.y();
                boolean z8 = fragmentContextView.W;
                x7 x7Var = fragmentContextView.I;
                float floatValue = ((Float) obj).floatValue();
                x7Var.getClass();
                y5.k0(z8, (floatValue * 2.8f) + 0.2f);
                break;
        }
    }
}
