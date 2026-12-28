// default package

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class av1 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ av1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:161:0x033a, code lost:
    
        if ((r1.intValue() - r4.E) >= 100) goto L150;
     */
    /* JADX WARN: Finally extract failed */
    @Override // d8f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        xa7 threadMessage;
        ArrayList<TLRPC.Document> arrayList;
        byte b = this.a;
        int i = 0;
        final boolean z = true;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                TLRPC.Message message = (TLRPC.Message) obj2;
                ((kv1) obj3).a.getMessagesController().t(message.id, -1, fj3.n(message.peer_id), (String) obj, true);
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                float f = ChatActivityEnterView.s9;
                ((d8f) obj2).a((CharSequence) obj);
                uy1 uy1Var = chatActivityEnterView.I0;
                Editable text = uy1Var != null ? uy1Var.getText() : null;
                chatActivityEnterView.R6 = text != null ? text.toString() : null;
                return;
            case 2:
                Long l = (Long) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((ty1) obj3).a;
                long j = chatActivityEnterView2.I3;
                xa7 xa7Var = chatActivityEnterView2.L3;
                threadMessage = chatActivityEnterView2.getThreadMessage();
                tfa c = tfa.c((String) obj2, j, xa7Var, threadMessage, null, false, null, null, null, true, 0, 0, null, false);
                yv1 yv1Var = chatActivityEnterView2.H3;
                c.K = yv1Var != null ? yv1Var.h7() : null;
                c.Q = chatActivityEnterView2.G8;
                c.S = l.longValue();
                c.T = chatActivityEnterView2.getSendMonoForumPeerId();
                c.V = chatActivityEnterView2.getSendMessageSuggestionParams();
                vfa.B(chatActivityEnterView2.U).q0(c);
                chatActivityEnterView2.setFieldText("");
                chatActivityEnterView2.q0.c();
                cy1 cy1Var = chatActivityEnterView2.N0;
                chatActivityEnterView2.G8 = 0L;
                cy1Var.setEffect(0L);
                return;
            case 3:
                v22 v22Var = (v22) obj3;
                k22 k22Var = (k22) obj2;
                r3e r3eVar = new r3e();
                int i2 = v22Var.Q2;
                r3eVar.bot = gj7.w1(i2).s1(k22Var.c.bot_id);
                r3eVar.enabled = true;
                r3eVar.write_allowed = true;
                ConnectionsManager.getInstance(i2).sendRequest(r3eVar, new wm(v22Var, k22Var, (byte) 18), 66);
                return;
            case 4:
                v22 v22Var2 = (v22) obj3;
                ((yv1) obj2).D5 = (hd7) obj;
                boolean R0 = v22Var2.R0(true, 0, 0, v22Var2.Z1, v22Var2.w0());
                ry1 ry1Var = v22Var2.p1;
                if (ry1Var != null) {
                    ry1Var.f(!R0);
                    v22Var2.p1 = null;
                    return;
                }
                return;
            case 5:
                ((p32) obj3).getWebViewContainer().D((String) obj2, (String) obj, false);
                return;
            case 6:
                f32 f32Var = (f32) obj3;
                gj7 gj7Var = (gj7) obj2;
                Long l2 = (Long) obj;
                f32Var.x0 = false;
                qzc b2 = l2 != null ? gj7Var.b2(l2) : null;
                f32Var.w0 = b2;
                f32Var.y0 = b2 == null;
                if (b2 != null) {
                    f32Var.g0();
                    return;
                }
                return;
            case 7:
                p99 p99Var = (p99) obj2;
                v22 v22Var3 = ((t82) obj3).d;
                q99 f2 = q99.f(v22Var3.Q2);
                long k0 = v22Var3.k0();
                int i3 = f2.a;
                a3e a3eVar = new a3e();
                a3eVar.peer = gj7.w1(i3).n1(k0);
                a3eVar.shortcut_id = p99Var.a;
                xl7 b0 = xl7.b0(i3);
                b0.a.b(new xx8((Object) f2, (Object) b0, (Object) p99Var, (Object) a3eVar, (byte) 8));
                v22Var3.dismiss();
                return;
            case 8:
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str = (String) obj;
                mq9 mq9Var = ((h92) obj3).N;
                if (pageblockmath != null) {
                    pageblockmath.source = str;
                    mq9Var.j3.O(false);
                    return;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str;
                    mq9Var.W1(pageblockmath2);
                    return;
                }
            case 9:
                v92 v92Var = (v92) obj3;
                wn7 wn7Var = v92Var.f;
                wn7Var.v(((s1d) obj2).settings.intensity, ((qsf) obj).a);
                wn7Var.w(wn7Var.f());
                View view = v92Var.b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 10:
                mp2 mp2Var = (mp2) obj3;
                mp2Var.getClass();
                mp2Var.i0(((tub) obj2).id, ((Boolean) obj).booleanValue());
                return;
            case 11:
                mp2 mp2Var2 = (mp2) obj3;
                mp2Var2.getClass();
                mp2Var2.h0((String) obj2, ((Boolean) obj).booleanValue());
                return;
            case 12:
                tq2 tq2Var = (tq2) obj3;
                tq2Var.B0((tub) obj2, tq2Var.n1, ((Boolean) obj).booleanValue());
                return;
            case 13:
                my2 my2Var = (my2) obj3;
                e eVar = (e) obj2;
                Long l3 = (Long) obj;
                Bundle bundle = new Bundle();
                if (l3.longValue() >= 0) {
                    bundle.putLong("user_id", l3.longValue());
                } else {
                    bundle.putLong("chat_id", -l3.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle, null));
                my2Var.d();
                return;
            case 14:
                jy2 jy2Var = (jy2) obj3;
                Boolean bool = (Boolean) obj;
                ((d8f) obj2).a(bool);
                if (bool.booleanValue()) {
                    jy2Var.a.d();
                    return;
                }
                return;
            case 15:
                kb3 kb3Var = (kb3) obj3;
                String str2 = (String) obj2;
                Boolean bool2 = (Boolean) obj;
                View view2 = kb3Var.fragmentView;
                if (view2 == null || !view2.isAttachedToWindow() || kb3Var.isRemovingFromStack()) {
                    return;
                }
                u41.b0(kb3Var).Q(bool2.booleanValue() ? R.raw.done : R.raw.error, 36, str2.concat(bool2.booleanValue() ? " SIM report sent" : " SIM report failed")).j();
                return;
            case 16:
                zm3 zm3Var = (zm3) obj3;
                Activity activity = (Activity) obj2;
                if (((Boolean) obj).booleanValue()) {
                    return;
                }
                zm3Var.showDialog(new ix7(activity, !nuh.a(), new ok3(activity, (byte) 0)));
                return;
            case 17:
                final or3 or3Var = (or3) obj3;
                byte[] bArr = (byte[]) obj2;
                Integer num = (Integer) obj;
                qr3 qr3Var = or3Var.b;
                if (qr3Var.i || qr3Var.h) {
                    qr3Var.v = false;
                    return;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (num.intValue() > 0 && (qr3Var.F == 0 || num.intValue() - qr3Var.D >= 100)) {
                    qr3Var.F = elapsedRealtime;
                }
                int i4 = qr3Var.z;
                int[] iArr = qr3.N;
                final boolean z2 = i4 >= 0 && i4 < 4 && num.intValue() >= iArr[qr3Var.z];
                final boolean z3 = num.intValue() >= iArr[0] && num.intValue() - qr3Var.D < 100 && num.intValue() - qr3Var.E >= 100;
                if (!qr3Var.u && num.intValue() > 0 && num.intValue() < iArr[0]) {
                    long j2 = qr3Var.F;
                    if (j2 > 0) {
                        if (elapsedRealtime - j2 >= 2000) {
                            break;
                        }
                    }
                }
                z = false;
                qr3Var.D = num.intValue();
                if (z2 || z3 || z) {
                    DictationLid.j(0, new xq3() { // from class: nr3
                        @Override // xq3
                        public final void d(int i5, long j3, float[] fArr) {
                            or3 or3Var2 = or3.this;
                            boolean z4 = z;
                            boolean z5 = z3;
                            boolean z6 = z2;
                            qr3 qr3Var2 = or3Var2.b;
                            qr3Var2.v = false;
                            if (fArr != null) {
                                qr3Var2.E = i5;
                                qr3Var2.G = fArr;
                                int i6 = 0;
                                while (true) {
                                    int[] iArr2 = qr3.N;
                                    if (i6 >= 4) {
                                        i6 = 4;
                                        break;
                                    } else if (iArr2[i6] > i5) {
                                        break;
                                    } else {
                                        i6++;
                                    }
                                }
                                qr3Var2.z = i6;
                                g59.r(z4 ? "after a short pause" : (!z5 || z6) ? "at a step" : "after a pause", new StringBuilder("Dictation: tinyasr: tinylid "));
                                qr3 qr3Var3 = or3Var2.b;
                                if (qr3Var3.i || qr3Var3.h) {
                                    return;
                                }
                                if (DictationAsr.Y()) {
                                    qr3Var3.d.i(DictationLid.d, fArr, i5);
                                }
                                float i7 = DictationLid.i(i5);
                                if (z4) {
                                    i7 = Math.min(0.6f, i7);
                                }
                                yq3 n = DictationLid.n(i7, fArr);
                                tg4.b("Dictation: tinyasr: tinylid " + i5 + " ms speech in " + j3 + " ms: " + n + " (route " + qr3Var3.m + ")");
                                if (n == null || !n.c) {
                                    if (!z4 || qr3Var3.u) {
                                        return;
                                    }
                                    if (n == null || !"other".equals(n.a) || n.b < 0.6f) {
                                        bl2 x0 = n != null ? DictationAsr.x0(qr3Var3.m, fArr, DictationLid.d) : null;
                                        if (x0 != null && !DictationAsr.P() && ((String) x0.c).indexOf(44) >= 0) {
                                            x0 = new bl2((xp3) x0.b, x0.o(), (List) x0.d, (byte) 8);
                                        }
                                        if (x0 == null) {
                                            x0 = qr3Var3.h();
                                        }
                                        if (x0 != null) {
                                            qr3Var3.n(x0.o());
                                            tg4.b("Dictation: tinyasr: starting after short pause with " + x0);
                                            qr3Var3.j(x0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                boolean z7 = qr3Var3.u;
                                if (z7 || z4 || i5 >= 1000) {
                                    String str3 = n.a;
                                    bl2 bl2Var = qr3Var3.m;
                                    bl2 z0 = z7 ? DictationAsr.z0(str3, bl2Var) : DictationAsr.A0(str3, bl2Var, false);
                                    if (z0 != null) {
                                        if (qr3Var3.u) {
                                            xp3 xp3Var = (xp3) z0.b;
                                            bl2 bl2Var2 = qr3Var3.m;
                                            if (xp3Var == ((xp3) bl2Var2.b) && ((String) z0.c).equals((String) bl2Var2.c)) {
                                                qr3Var3.w = true;
                                                String str4 = n.a;
                                                qr3Var3.H = str4;
                                                qr3Var3.n(str4);
                                                return;
                                            }
                                        }
                                        if (!qr3Var3.w || n.b >= 0.8f) {
                                            qr3Var3.w = true;
                                            String str5 = n.a;
                                            qr3Var3.H = str5;
                                            qr3Var3.n(str5);
                                            tg4.b("Dictation: tinyasr: switching to " + z0);
                                            qr3Var3.j(z0);
                                        }
                                    }
                                }
                            }
                        }
                    }, qr3Var.a(), bArr);
                    return;
                } else {
                    qr3Var.v = false;
                    return;
                }
            case 18:
                t04 t04Var = (t04) obj3;
                kuf kufVar = (kuf) obj;
                q04 q04Var = ((q04[]) obj2)[0];
                StringBuilder sb = new StringBuilder();
                sb.append(kufVar == null ? "🌤" : kufVar.c);
                sb.append(" ");
                sb.append(kufVar == null ? luf.a() ? "24°C" : "72°F" : kufVar.a());
                CharSequence m = nz3.m(sb.toString(), t04Var.b.getFontMetricsInt(), false, null, 0);
                TextPaint textPaint = q04Var.o.b;
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(m, textPaint, nm.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                q04Var.k = staticLayout;
                q04Var.l = staticLayout.getLineCount() > 0 ? q04Var.k.getLineWidth(0) : 0.0f;
                q04Var.m = q04Var.k.getLineCount() > 0 ? q04Var.k.getLineLeft(0) : 0.0f;
                q04Var.b = nm.O(17.6f) + q04Var.l;
                q04Var.c = nm.O(36.0f);
                t04Var.invalidate();
                t04Var.requestLayout();
                return;
            case 19:
                c24 c24Var = (c24) obj3;
                boolean[] zArr = (boolean[]) obj2;
                if (((TLRPC.TL_messages_stickerSet) obj) != null || zArr[0]) {
                    return;
                }
                zArr[0] = true;
                nm.h3(new b24(c24Var, 1 == true ? 1 : 0));
                return;
            case 20:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
                b04 b04Var = (b04) obj2;
                jzb jzbVar = (jzb) obj;
                if (jzbVar != null) {
                    linkedHashSet.addAll(jzbVar.document_id);
                }
                b04Var.run();
                return;
            case 21:
                t44 t44Var = (t44) obj3;
                u44 u44Var = t44Var.a;
                t54 t54Var = u44Var.J;
                sy6.e0(t54Var.g1).Y(t54Var.a1, u44Var.w, false, new ew2((Object) t44Var, obj2, obj, (byte) 9), fna.D || b6f.h(t54Var.g1).p(), false, true, false, 25);
                return;
            case 22:
                ArrayList arrayList2 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                u44 u44Var2 = ((t44) obj3).a;
                if (ConnectionsManager.getInstance(u44Var2.J.g1).getConnectionState() != 3) {
                    runnable.run();
                    return;
                } else {
                    u44Var2.F(runnable, arrayList2, false);
                    return;
                }
            case 23:
                n54 n54Var = (n54) obj3;
                Runnable runnable2 = (Runnable) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                int size = arrayList3.size();
                while (i < size) {
                    Object obj4 = arrayList3.get(i);
                    i++;
                    rrc rrcVar = (rrc) obj4;
                    if (rrcVar instanceof trc) {
                        arrayList = ((trc) rrcVar).documents;
                    } else if (rrcVar instanceof vrc) {
                        TLRPC.TL_messages_stickerSet n0 = sy6.e0(n54Var.x.U.g1).n0(sy6.c0(rrcVar.set), Integer.valueOf(rrcVar.set.hash), true, false, null);
                        arrayList = n0 != null ? n0.documents : null;
                    } else {
                        arrayList = rrcVar.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        n54Var.n.add(new n44(rrcVar, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 24:
                pc8 pc8Var = (pc8) obj2;
                Integer num2 = (Integer) obj;
                hk4 hk4Var = ((ek4) obj3).e;
                if (!hk4Var.getUserConfig().p()) {
                    hk4Var.showDialog(new lt8((e) hk4Var, 35, true));
                    return;
                }
                int intValue = num2.intValue();
                hk4Var.I = intValue;
                pc8Var.a(intValue, true);
                xj4 xj4Var = hk4Var.M;
                if (xj4Var != null) {
                    xj4Var.d(!hk4Var.getUserConfig().p() ? -1 : hk4Var.I, true);
                }
                hk4Var.t0(true);
                return;
            case 25:
                is4 is4Var = (is4) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                e eVar2 = (e) obj;
                if (is4Var.U1 != null || (is4Var.T1 instanceof v6d)) {
                    n41 I = u41.b0(eVar2).I(R.raw.folder_in, nm.X2(ki6.a0(null, null, 2131750544, is4Var.Z1)), arrayList4.size() <= 0 ? ki6.G(is4Var.b2.size(), "FolderLinkUpdatedSubtitle", new Object[0]) : ki6.G(arrayList4.size(), "FolderLinkUpdatedJoinedSubtitle", new Object[0]));
                    I.j = 5000;
                    I.j();
                    return;
                } else {
                    n41 I2 = u41.b0(eVar2).I(R.raw.contact_check, nm.X2(ki6.a0(null, null, 2131750596, is4Var.Z1)), ki6.G(arrayList4.size(), "FolderLinkAddedSubtitle", new Object[0]));
                    I2.j = 5000;
                    I2.j();
                    return;
                }
            case 26:
                w45 w45Var = (w45) obj3;
                d8f d8fVar = (d8f) obj2;
                Boolean bool3 = (Boolean) obj;
                if (d8fVar != null) {
                    d8fVar.a(bool3);
                }
                if (bool3.booleanValue()) {
                    w45Var.P0 = true;
                }
                w45Var.dismiss();
                return;
            case 27:
                mg7 mg7Var = (mg7) obj2;
                if (((Object[]) obj)[1] == ((f5b) obj3)) {
                    mg7Var.run();
                    return;
                }
                return;
            case 28:
                oa5 oa5Var = (oa5) obj3;
                try {
                    ((d8f) obj2).a((String) obj);
                    oa5Var.close();
                    return;
                } catch (Throwable th) {
                    oa5Var.close();
                    throw th;
                }
            default:
                ((oa5) obj3).close();
                ((mqf) obj2).a((String) obj);
                return;
        }
    }
}
