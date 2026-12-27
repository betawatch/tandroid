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
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pw1 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pw1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:161:0x033a, code lost:
    
        if ((r1.intValue() - r4.E) >= 100) goto L150;
     */
    /* JADX WARN: Finally extract failed */
    @Override // qhe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        vh7 threadMessage;
        ArrayList<TLRPC.Document> arrayList;
        byte b = this.a;
        int i = 0;
        final boolean z = true;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                TLRPC.Message message = (TLRPC.Message) obj2;
                ((bx1) obj3).a.getMessagesController().t(message.id, -1, dm3.n(message.peer_id), (String) obj, true);
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                float f = ChatActivityEnterView.s9;
                ((qhe) obj2).a((CharSequence) obj);
                p02 p02Var = chatActivityEnterView.I0;
                Editable text = p02Var != null ? p02Var.getText() : null;
                chatActivityEnterView.R6 = text != null ? text.toString() : null;
                return;
            case 2:
                Long l = (Long) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((o02) obj3).a;
                long j = chatActivityEnterView2.I3;
                vh7 vh7Var = chatActivityEnterView2.L3;
                threadMessage = chatActivityEnterView2.getThreadMessage();
                upa b2 = upa.b((String) obj2, j, vh7Var, threadMessage, null, false, null, null, null, true, 0, 0, null, false);
                rx1 rx1Var = chatActivityEnterView2.H3;
                b2.K = rx1Var != null ? rx1Var.h7() : null;
                b2.Q = chatActivityEnterView2.G8;
                b2.S = l.longValue();
                b2.T = chatActivityEnterView2.getSendMonoForumPeerId();
                b2.V = chatActivityEnterView2.getSendMessageSuggestionParams();
                wpa.B(chatActivityEnterView2.U).q0(b2);
                chatActivityEnterView2.setFieldText("");
                chatActivityEnterView2.q0.c();
                xz1 xz1Var = chatActivityEnterView2.N0;
                chatActivityEnterView2.G8 = 0L;
                xz1Var.setEffect(0L);
                return;
            case 3:
                t42 t42Var = (t42) obj3;
                i42 i42Var = (i42) obj2;
                tbd tbdVar = new tbd();
                int i2 = t42Var.Q2;
                tbdVar.bot = kq7.w1(i2).s1(i42Var.c.bot_id);
                tbdVar.enabled = true;
                tbdVar.write_allowed = true;
                ConnectionsManager.getInstance(i2).sendRequest(tbdVar, new jn(t42Var, i42Var, (byte) 18), 66);
                return;
            case 4:
                t42 t42Var2 = (t42) obj3;
                ((rx1) obj2).D5 = (kk7) obj;
                boolean R0 = t42Var2.R0(true, 0, 0, t42Var2.Z1, t42Var2.w0());
                m02 m02Var = t42Var2.p1;
                if (m02Var != null) {
                    m02Var.f(!R0);
                    t42Var2.p1 = null;
                    return;
                }
                return;
            case 5:
                ((n52) obj3).getWebViewContainer().D((String) obj2, (String) obj, false);
                return;
            case 6:
                d52 d52Var = (d52) obj3;
                kq7 kq7Var = (kq7) obj2;
                Long l2 = (Long) obj;
                d52Var.x0 = false;
                TLRPC.User b22 = l2 != null ? kq7Var.b2(l2) : null;
                d52Var.w0 = b22;
                d52Var.y0 = b22 == null;
                if (b22 != null) {
                    d52Var.g0();
                    return;
                }
                return;
            case 7:
                oi9 oi9Var = (oi9) obj2;
                t42 t42Var3 = ((ta2) obj3).d;
                pi9 f2 = pi9.f(t42Var3.Q2);
                long k0 = t42Var3.k0();
                int i3 = f2.a;
                cbd cbdVar = new cbd();
                cbdVar.peer = kq7.w1(i3).n1(k0);
                cbdVar.shortcut_id = oi9Var.a;
                at7 b0 = at7.b0(i3);
                b0.a.b(new l69((Object) f2, (Object) b0, (Object) oi9Var, (Object) cbdVar, (byte) 8));
                t42Var3.dismiss();
                return;
            case 8:
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str = (String) obj;
                uz9 uz9Var = ((ib2) obj3).N;
                if (pageblockmath != null) {
                    pageblockmath.source = str;
                    uz9Var.j3.O(false);
                    return;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str;
                    uz9Var.W1(pageblockmath2);
                    return;
                }
            case 9:
                xb2 xb2Var = (xb2) obj3;
                zu7 zu7Var = xb2Var.f;
                zu7Var.v(((TLRPC.WallPaper) obj2).settings.intensity, ((f2f) obj).a);
                zu7Var.w(zu7Var.f());
                View view = xb2Var.b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 10:
                bs2 bs2Var = (bs2) obj3;
                bs2Var.getClass();
                bs2Var.i0(((TLRPC.Chat) obj2).id, ((Boolean) obj).booleanValue());
                return;
            case 11:
                bs2 bs2Var2 = (bs2) obj3;
                bs2Var2.getClass();
                bs2Var2.h0((String) obj2, ((Boolean) obj).booleanValue());
                return;
            case 12:
                it2 it2Var = (it2) obj3;
                it2Var.B0((TLRPC.Chat) obj2, it2Var.n1, ((Boolean) obj).booleanValue());
                return;
            case 13:
                h13 h13Var = (h13) obj3;
                e eVar = (e) obj2;
                Long l3 = (Long) obj;
                Bundle bundle = new Bundle();
                if (l3.longValue() >= 0) {
                    bundle.putLong("user_id", l3.longValue());
                } else {
                    bundle.putLong("chat_id", -l3.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle, null));
                h13Var.d();
                return;
            case 14:
                d13 d13Var = (d13) obj3;
                Boolean bool = (Boolean) obj;
                ((qhe) obj2).a(bool);
                if (bool.booleanValue()) {
                    d13Var.a.d();
                    return;
                }
                return;
            case 15:
                he3 he3Var = (he3) obj3;
                String str2 = (String) obj2;
                Boolean bool2 = (Boolean) obj;
                View view2 = he3Var.fragmentView;
                if (view2 == null || !view2.isAttachedToWindow() || he3Var.isRemovingFromStack()) {
                    return;
                }
                x51.b0(he3Var).Q(bool2.booleanValue() ? R.raw.done : R.raw.error, 36, str2.concat(bool2.booleanValue() ? " SIM report sent" : " SIM report failed")).j();
                return;
            case 16:
                zp3 zp3Var = (zp3) obj3;
                Activity activity = (Activity) obj2;
                if (((Boolean) obj).booleanValue()) {
                    return;
                }
                zp3Var.showDialog(new n48(activity, !o3h.a(), new ln3(activity, (byte) 0)));
                return;
            case 17:
                final pu3 pu3Var = (pu3) obj3;
                byte[] bArr = (byte[]) obj2;
                Integer num = (Integer) obj;
                ru3 ru3Var = pu3Var.b;
                if (ru3Var.i || ru3Var.h) {
                    ru3Var.v = false;
                    return;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (num.intValue() > 0 && (ru3Var.F == 0 || num.intValue() - ru3Var.D >= 100)) {
                    ru3Var.F = elapsedRealtime;
                }
                int i4 = ru3Var.z;
                int[] iArr = ru3.N;
                final boolean z2 = i4 >= 0 && i4 < 4 && num.intValue() >= iArr[ru3Var.z];
                final boolean z3 = num.intValue() >= iArr[0] && num.intValue() - ru3Var.D < 100 && num.intValue() - ru3Var.E >= 100;
                if (!ru3Var.u && num.intValue() > 0 && num.intValue() < iArr[0]) {
                    long j2 = ru3Var.F;
                    if (j2 > 0) {
                        if (elapsedRealtime - j2 >= 2000) {
                            break;
                        }
                    }
                }
                z = false;
                ru3Var.D = num.intValue();
                if (z2 || z3 || z) {
                    DictationLid.j(0, new yt3() { // from class: ou3
                        @Override // yt3
                        public final void f(int i5, long j3, float[] fArr) {
                            pu3 pu3Var2 = pu3.this;
                            boolean z4 = z;
                            boolean z5 = z3;
                            boolean z6 = z2;
                            ru3 ru3Var2 = pu3Var2.b;
                            ru3Var2.v = false;
                            if (fArr != null) {
                                ru3Var2.E = i5;
                                ru3Var2.G = fArr;
                                int i6 = 0;
                                while (true) {
                                    int[] iArr2 = ru3.N;
                                    if (i6 >= 4) {
                                        i6 = 4;
                                        break;
                                    } else if (iArr2[i6] > i5) {
                                        break;
                                    } else {
                                        i6++;
                                    }
                                }
                                ru3Var2.z = i6;
                                de9.r(z4 ? "after a short pause" : (!z5 || z6) ? "at a step" : "after a pause", new StringBuilder("Dictation: tinyasr: tinylid "));
                                ru3 ru3Var3 = pu3Var2.b;
                                if (ru3Var3.i || ru3Var3.h) {
                                    return;
                                }
                                if (DictationAsr.Y()) {
                                    ru3Var3.d.f(DictationLid.d, fArr, i5);
                                }
                                float i7 = DictationLid.i(i5);
                                if (z4) {
                                    i7 = Math.min(0.6f, i7);
                                }
                                zt3 n = DictationLid.n(i7, fArr);
                                mk4.b("Dictation: tinyasr: tinylid " + i5 + " ms speech in " + j3 + " ms: " + n + " (route " + ru3Var3.m + ")");
                                if (n == null || !n.c) {
                                    if (!z4 || ru3Var3.u) {
                                        return;
                                    }
                                    if (n == null || !"other".equals(n.a) || n.b < 0.6f) {
                                        t63 x0 = n != null ? DictationAsr.x0(ru3Var3.m, fArr, DictationLid.d) : null;
                                        if (x0 != null && !DictationAsr.P() && ((String) x0.c).indexOf(44) >= 0) {
                                            x0 = new t63(x0.b, (Object) x0.o(), x0.d, (byte) 5);
                                        }
                                        if (x0 == null) {
                                            x0 = ru3Var3.h();
                                        }
                                        if (x0 != null) {
                                            ru3Var3.n(x0.o());
                                            mk4.b("Dictation: tinyasr: starting after short pause with " + x0);
                                            ru3Var3.j(x0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                boolean z7 = ru3Var3.u;
                                if (z7 || z4 || i5 >= 1000) {
                                    String str3 = n.a;
                                    t63 t63Var = ru3Var3.m;
                                    t63 z0 = z7 ? DictationAsr.z0(str3, t63Var) : DictationAsr.A0(str3, t63Var, false);
                                    if (z0 != null) {
                                        if (ru3Var3.u) {
                                            ys3 ys3Var = (ys3) z0.b;
                                            t63 t63Var2 = ru3Var3.m;
                                            if (ys3Var == ((ys3) t63Var2.b) && ((String) z0.c).equals((String) t63Var2.c)) {
                                                ru3Var3.w = true;
                                                String str4 = n.a;
                                                ru3Var3.H = str4;
                                                ru3Var3.n(str4);
                                                return;
                                            }
                                        }
                                        if (!ru3Var3.w || n.b >= 0.8f) {
                                            ru3Var3.w = true;
                                            String str5 = n.a;
                                            ru3Var3.H = str5;
                                            ru3Var3.n(str5);
                                            mk4.b("Dictation: tinyasr: switching to " + z0);
                                            ru3Var3.j(z0);
                                        }
                                    }
                                }
                            }
                        }
                    }, ru3Var.a(), bArr);
                    return;
                } else {
                    ru3Var.v = false;
                    return;
                }
            case 18:
                w34 w34Var = (w34) obj3;
                a4f a4fVar = (a4f) obj;
                t34 t34Var = ((t34[]) obj2)[0];
                StringBuilder sb = new StringBuilder();
                sb.append(a4fVar == null ? "🌤" : a4fVar.c);
                sb.append(" ");
                sb.append(a4fVar == null ? b4f.a() ? "24°C" : "72°F" : a4fVar.a());
                CharSequence m = p24.m(sb.toString(), w34Var.b.getFontMetricsInt(), false, null, 0);
                TextPaint textPaint = t34Var.o.b;
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(m, textPaint, an.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                t34Var.k = staticLayout;
                t34Var.l = staticLayout.getLineCount() > 0 ? t34Var.k.getLineWidth(0) : 0.0f;
                t34Var.m = t34Var.k.getLineCount() > 0 ? t34Var.k.getLineLeft(0) : 0.0f;
                t34Var.b = an.O(17.6f) + t34Var.l;
                t34Var.c = an.O(36.0f);
                w34Var.invalidate();
                w34Var.requestLayout();
                return;
            case 19:
                g54 g54Var = (g54) obj3;
                boolean[] zArr = (boolean[]) obj2;
                if (((TLRPC.TL_messages_stickerSet) obj) != null || zArr[0]) {
                    return;
                }
                zArr[0] = true;
                an.h3(new f54(g54Var, 1 == true ? 1 : 0));
                return;
            case 20:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
                e34 e34Var = (e34) obj2;
                TLRPC.TL_emojiList tL_emojiList = (TLRPC.TL_emojiList) obj;
                if (tL_emojiList != null) {
                    linkedHashSet.addAll(tL_emojiList.document_id);
                }
                e34Var.run();
                return;
            case 21:
                i84 i84Var = (i84) obj3;
                j84 j84Var = i84Var.a;
                j94 j94Var = j84Var.J;
                q57.e0(j94Var.g1).Y(j94Var.a1, j84Var.w, false, new wy2((Object) i84Var, obj2, obj, (byte) 9), pxa.D || mfe.h(j94Var.g1).p(), false, true, false, 25);
                return;
            case 22:
                ArrayList arrayList2 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                j84 j84Var2 = ((i84) obj3).a;
                if (ConnectionsManager.getInstance(j84Var2.J.g1).getConnectionState() != 3) {
                    runnable.run();
                    return;
                } else {
                    j84Var2.F(runnable, arrayList2, false);
                    return;
                }
            case 23:
                d94 d94Var = (d94) obj3;
                Runnable runnable2 = (Runnable) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                int size = arrayList3.size();
                while (i < size) {
                    Object obj4 = arrayList3.get(i);
                    i++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj4;
                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                        arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                        TLRPC.TL_messages_stickerSet n0 = q57.e0(d94Var.x.U.g1).n0(q57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = n0 != null ? n0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        d94Var.n.add(new c84(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 24:
                uk8 uk8Var = (uk8) obj2;
                Integer num2 = (Integer) obj;
                zn4 zn4Var = ((wn4) obj3).e;
                if (!zn4Var.getUserConfig().p()) {
                    zn4Var.showDialog(new w19((e) zn4Var, 35, true));
                    return;
                }
                int intValue = num2.intValue();
                zn4Var.I = intValue;
                uk8Var.a(intValue, true);
                pn4 pn4Var = zn4Var.M;
                if (pn4Var != null) {
                    pn4Var.d(!zn4Var.getUserConfig().p() ? -1 : zn4Var.I, true);
                }
                zn4Var.t0(true);
                return;
            case 25:
                hw4 hw4Var = (hw4) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                e eVar2 = (e) obj;
                if (hw4Var.U1 != null || (hw4Var.T1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready)) {
                    q51 I = x51.b0(eVar2).I(R.raw.folder_in, an.X2(qo6.a0(null, null, 2131750544, hw4Var.Z1)), arrayList4.size() <= 0 ? qo6.G(hw4Var.b2.size(), "FolderLinkUpdatedSubtitle", new Object[0]) : qo6.G(arrayList4.size(), "FolderLinkUpdatedJoinedSubtitle", new Object[0]));
                    I.j = 5000;
                    I.j();
                    return;
                } else {
                    q51 I2 = x51.b0(eVar2).I(R.raw.contact_check, an.X2(qo6.a0(null, null, 2131750596, hw4Var.Z1)), qo6.G(arrayList4.size(), "FolderLinkAddedSubtitle", new Object[0]));
                    I2.j = 5000;
                    I2.j();
                    return;
                }
            case 26:
                x85 x85Var = (x85) obj3;
                qhe qheVar = (qhe) obj2;
                Boolean bool3 = (Boolean) obj;
                if (qheVar != null) {
                    qheVar.a(bool3);
                }
                if (bool3.booleanValue()) {
                    x85Var.P0 = true;
                }
                x85Var.dismiss();
                return;
            case 27:
                un7 un7Var = (un7) obj2;
                if (((Object[]) obj)[1] == ((jgb) obj3)) {
                    un7Var.run();
                    return;
                }
                return;
            case 28:
                re5 re5Var = (re5) obj3;
                try {
                    ((qhe) obj2).a((String) obj);
                    re5Var.close();
                    return;
                } catch (Throwable th) {
                    re5Var.close();
                    throw th;
                }
            default:
                ((re5) obj3).close();
                ((zze) obj2).a((String) obj);
                return;
        }
    }
}
