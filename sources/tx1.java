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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tx1 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tx1(c cVar, d85 d85Var, p1d p1dVar) {
        this.a = (byte) 29;
        this.b = d85Var;
        this.c = p1dVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:169:0x036b, code lost:
    
        if ((r1.intValue() - r4.E) >= 100) goto L157;
     */
    /* JADX WARN: Finally extract failed */
    @Override // xkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        ca7 threadMessage;
        ArrayList<TLRPC.Document> arrayList;
        byte b = this.a;
        int i = 0;
        final boolean z = true;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                int i2 = ChatActivityEnterView.W7;
                ((xkc) obj2).a((CharSequence) obj);
                az1 az1Var = chatActivityEnterView.F0;
                Editable text = az1Var != null ? az1Var.getText() : null;
                chatActivityEnterView.O6 = text != null ? text.toString() : null;
                return;
            case 1:
                Long l = (Long) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((zy1) obj3).a;
                long j = chatActivityEnterView2.F3;
                ca7 ca7Var = chatActivityEnterView2.I3;
                threadMessage = chatActivityEnterView2.getThreadMessage();
                gfa b2 = gfa.b((String) obj2, j, ca7Var, threadMessage, null, false, null, null, null, true, 0, 0, null, false);
                hw1 hw1Var = chatActivityEnterView2.E3;
                b2.K = hw1Var != null ? hw1Var.Y6() : null;
                b2.O = chatActivityEnterView2.n7;
                b2.Q = l.longValue();
                b2.R = chatActivityEnterView2.getSendMonoForumPeerId();
                b2.T = chatActivityEnterView2.getSendMessageSuggestionParams();
                ifa.B(chatActivityEnterView2.R).q0(b2);
                chatActivityEnterView2.setFieldText("");
                chatActivityEnterView2.n0.c();
                jy1 jy1Var = chatActivityEnterView2.K0;
                chatActivityEnterView2.n7 = 0L;
                jy1Var.setEffect(0L);
                return;
            case 2:
                b32 b32Var = (b32) obj3;
                q22 q22Var = (q22) obj2;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                int i3 = b32Var.N2;
                tL_messages_toggleBotInAttachMenu.bot = li7.s1(i3).o1(q22Var.c.bot_id);
                tL_messages_toggleBotInAttachMenu.enabled = true;
                tL_messages_toggleBotInAttachMenu.write_allowed = true;
                ConnectionsManager.getInstance(i3).sendRequest(tL_messages_toggleBotInAttachMenu, new jm(b32Var, q22Var, (byte) 18), 66);
                return;
            case 3:
                b32 b32Var2 = (b32) obj3;
                ((hw1) obj2).y5 = (pc7) obj;
                boolean R0 = b32Var2.R0(true, 0, 0, b32Var2.W1, b32Var2.w0());
                wy1 wy1Var = b32Var2.m1;
                if (wy1Var != null) {
                    wy1Var.f(!R0);
                    b32Var2.m1 = null;
                    return;
                }
                return;
            case 4:
                ((w32) obj3).getWebViewContainer().D((String) obj2, (String) obj, false);
                return;
            case 5:
                l32 l32Var = (l32) obj3;
                li7 li7Var = (li7) obj2;
                Long l2 = (Long) obj;
                l32Var.u0 = false;
                TLRPC.User X1 = l2 != null ? li7Var.X1(l2) : null;
                l32Var.t0 = X1;
                l32Var.v0 = X1 == null;
                if (X1 != null) {
                    l32Var.f0();
                    return;
                }
                return;
            case 6:
                y89 y89Var = (y89) obj2;
                b32 b32Var3 = ((a92) obj3).d;
                z89 f = z89.f(b32Var3.N2);
                long k0 = b32Var3.k0();
                int i4 = f.a;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = new TLRPC.TL_messages_sendQuickReplyMessages();
                tL_messages_sendQuickReplyMessages.peer = li7.s1(i4).j1(k0);
                tL_messages_sendQuickReplyMessages.shortcut_id = y89Var.a;
                zk7 a0 = zk7.a0(i4);
                a0.a.b(new ex8((Object) f, (Object) a0, (Object) y89Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 8));
                b32Var3.dismiss();
                return;
            case 7:
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str = (String) obj;
                cq9 cq9Var = ((q92) obj3).K;
                if (pageblockmath != null) {
                    pageblockmath.source = str;
                    cq9Var.h3.O(false);
                    return;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str;
                    cq9Var.U1(pageblockmath2);
                    return;
                }
            case 8:
                ba2 ba2Var = (ba2) obj3;
                xm7 xm7Var = ba2Var.f;
                xm7Var.u(((TLRPC.WallPaper) obj2).settings.intensity, ((u3d) obj).a);
                xm7Var.v(xm7Var.e());
                View view = ba2Var.b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 9:
                pp2 pp2Var = (pp2) obj3;
                pp2Var.getClass();
                pp2Var.b0(((TLRPC.Chat) obj2).id, ((Boolean) obj).booleanValue());
                return;
            case 10:
                pp2 pp2Var2 = (pp2) obj3;
                pp2Var2.getClass();
                pp2Var2.a0((String) obj2, ((Boolean) obj).booleanValue());
                return;
            case 11:
                wq2 wq2Var = (wq2) obj3;
                wq2Var.A0((TLRPC.Chat) obj2, wq2Var.k1, ((Boolean) obj).booleanValue());
                return;
            case 12:
                vy2 vy2Var = (vy2) obj3;
                e eVar = (e) obj2;
                Long l3 = (Long) obj;
                Bundle bundle = new Bundle();
                if (l3.longValue() >= 0) {
                    bundle.putLong("user_id", l3.longValue());
                } else {
                    bundle.putLong("chat_id", -l3.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle, null));
                vy2Var.d();
                return;
            case 13:
                ry2 ry2Var = (ry2) obj3;
                Boolean bool = (Boolean) obj;
                ((xkc) obj2).a(bool);
                if (bool.booleanValue()) {
                    ry2Var.a.d();
                    return;
                }
                return;
            case 14:
                am3 am3Var = (am3) obj3;
                Activity activity = (Activity) obj2;
                if (((Boolean) obj).booleanValue()) {
                    return;
                }
                am3Var.showDialog(new aw7(activity, !t4f.a(), new lj3(activity, (byte) 0)));
                return;
            case 15:
                final jq3 jq3Var = (jq3) obj3;
                byte[] bArr = (byte[]) obj2;
                Integer num = (Integer) obj;
                lq3 lq3Var = jq3Var.b;
                if (lq3Var.i || lq3Var.h) {
                    lq3Var.v = false;
                    return;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (num.intValue() > 0 && (lq3Var.F == 0 || num.intValue() - lq3Var.D >= 100)) {
                    lq3Var.F = elapsedRealtime;
                }
                int i5 = lq3Var.z;
                int[] iArr = lq3.M;
                final boolean z2 = i5 >= 0 && i5 < 4 && num.intValue() >= iArr[lq3Var.z];
                final boolean z3 = num.intValue() >= iArr[0] && num.intValue() - lq3Var.D < 100 && num.intValue() - lq3Var.E >= 100;
                if (!lq3Var.u && num.intValue() > 0 && num.intValue() < iArr[0]) {
                    long j2 = lq3Var.F;
                    if (j2 > 0) {
                        if (elapsedRealtime - j2 >= 2000) {
                            break;
                        }
                    }
                }
                z = false;
                lq3Var.D = num.intValue();
                if (z2 || z3 || z) {
                    DictationLid.i(0, new tp3() { // from class: iq3
                        @Override // tp3
                        public final void a(float[] fArr, long j3, int i6) {
                            jq3 jq3Var2 = jq3.this;
                            boolean z4 = z;
                            boolean z5 = z3;
                            boolean z6 = z2;
                            lq3 lq3Var2 = jq3Var2.b;
                            byte b3 = 0;
                            lq3Var2.v = false;
                            if (fArr != null) {
                                lq3Var2.E = i6;
                                lq3Var2.G = fArr;
                                int i7 = 0;
                                while (true) {
                                    int[] iArr2 = lq3.M;
                                    if (i7 >= 4) {
                                        i7 = 4;
                                        break;
                                    } else if (iArr2[i7] > i6) {
                                        break;
                                    } else {
                                        i7++;
                                    }
                                }
                                lq3Var2.z = i7;
                                gp9.s(z4 ? "after a short pause" : (!z5 || z6) ? "at a step" : "after a pause", new StringBuilder("Dictation: tinyasr: tinylid "));
                                lq3 lq3Var3 = jq3Var2.b;
                                if (lq3Var3.i || lq3Var3.h) {
                                    return;
                                }
                                if (DictationAsr.L()) {
                                    lq3Var3.d.d(DictationLid.d, fArr, i6);
                                }
                                float h = DictationLid.h(i6);
                                if (z4) {
                                    h = Math.min(0.6f, h);
                                }
                                up3 l4 = DictationLid.l(h, fArr);
                                lf4.b("Dictation: tinyasr: tinylid " + i6 + " ms speech in " + j3 + " ms: " + l4 + " (route " + lq3Var3.m + ")");
                                if (l4 == null || !l4.c) {
                                    if (!z4 || lq3Var3.u) {
                                        return;
                                    }
                                    if (l4 == null || !"other".equals(l4.a) || l4.b < 0.6f) {
                                        wo3 i0 = l4 != null ? DictationAsr.i0(DictationLid.d, fArr, lq3Var3.m, false) : null;
                                        if (i0 != null && !DictationAsr.D() && ((String) i0.c).indexOf(44) >= 0) {
                                            i0 = new wo3((uo3) i0.b, i0.t(), (ArrayList) i0.d, b3);
                                        }
                                        if (i0 == null) {
                                            i0 = lq3Var3.h();
                                        }
                                        if (i0 != null) {
                                            lq3Var3.m(i0.t());
                                            lf4.b("Dictation: tinyasr: starting after short pause with " + i0);
                                            lq3Var3.j(i0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                boolean z7 = lq3Var3.u;
                                if (z7 || z4 || i6 >= 1000) {
                                    String str2 = l4.a;
                                    wo3 wo3Var = lq3Var3.m;
                                    wo3 j0 = z7 ? DictationAsr.j0(str2, wo3Var) : DictationAsr.k0(str2, wo3Var, false);
                                    if (j0 != null) {
                                        if (lq3Var3.u) {
                                            uo3 uo3Var = (uo3) j0.b;
                                            wo3 wo3Var2 = lq3Var3.m;
                                            if (uo3Var == ((uo3) wo3Var2.b) && ((String) j0.c).equals((String) wo3Var2.c)) {
                                                lq3Var3.w = true;
                                                DictationLid.j(l4.a);
                                                lq3Var3.m(l4.a);
                                                return;
                                            }
                                        }
                                        if (!lq3Var3.w || l4.b >= 0.8f) {
                                            lq3Var3.w = true;
                                            DictationLid.j(l4.a);
                                            lq3Var3.m(l4.a);
                                            lf4.b("Dictation: tinyasr: switching to " + j0);
                                            lq3Var3.j(j0);
                                        }
                                    }
                                }
                            }
                        }
                    }, lq3Var.a(), bArr);
                    return;
                } else {
                    lq3Var.v = false;
                    return;
                }
            case 16:
                iz3 iz3Var = (iz3) obj3;
                q5d q5dVar = (q5d) obj;
                fz3 fz3Var = ((fz3[]) obj2)[0];
                StringBuilder sb = new StringBuilder();
                sb.append(q5dVar == null ? "🌤" : q5dVar.c);
                sb.append(" ");
                sb.append(q5dVar == null ? r5d.a() ? "24°C" : "72°F" : q5dVar.a());
                CharSequence m = ay3.m(sb.toString(), iz3Var.b.getFontMetricsInt(), false, null, 0);
                TextPaint textPaint = fz3Var.o.b;
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(m, textPaint, am.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                fz3Var.k = staticLayout;
                fz3Var.l = staticLayout.getLineCount() > 0 ? fz3Var.k.getLineWidth(0) : 0.0f;
                fz3Var.m = fz3Var.k.getLineCount() > 0 ? fz3Var.k.getLineLeft(0) : 0.0f;
                fz3Var.b = am.O(17.6f) + fz3Var.l;
                fz3Var.c = am.O(36.0f);
                iz3Var.invalidate();
                iz3Var.requestLayout();
                return;
            case 17:
                u04 u04Var = (u04) obj3;
                boolean[] zArr = (boolean[]) obj2;
                if (((TLRPC.TL_messages_stickerSet) obj) != null || zArr[0]) {
                    return;
                }
                zArr[0] = true;
                am.f3(new t04(u04Var, 1 == true ? 1 : 0));
                return;
            case 18:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
                g04 g04Var = (g04) obj2;
                TLRPC.TL_emojiList tL_emojiList = (TLRPC.TL_emojiList) obj;
                if (tL_emojiList != null) {
                    linkedHashSet.addAll(tL_emojiList.document_id);
                }
                g04Var.run();
                return;
            case 19:
                x34 x34Var = (x34) obj3;
                y34 y34Var = x34Var.a;
                y44 y44Var = y34Var.G;
                rx6.d0(y44Var.d1).X(y44Var.X0, y34Var.w, false, new jw2((Object) x34Var, obj2, obj, (byte) 9), uma.E || djc.h(y44Var.d1).p(), false, true, false, 25);
                return;
            case 20:
                ArrayList arrayList2 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                y34 y34Var2 = ((x34) obj3).a;
                if (ConnectionsManager.getInstance(y34Var2.G.d1).getConnectionState() != 3) {
                    runnable.run();
                    return;
                } else {
                    y34Var2.F(runnable, arrayList2, false);
                    return;
                }
            case 21:
                s44 s44Var = (s44) obj3;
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
                        TLRPC.TL_messages_stickerSet m0 = rx6.d0(s44Var.x.R.d1).m0(rx6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = m0 != null ? m0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        s44Var.n.add(new r34(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 22:
                ob8 ob8Var = (ob8) obj2;
                Integer num2 = (Integer) obj;
                yi4 yi4Var = ((vi4) obj3).e;
                if (!yi4Var.getUserConfig().p()) {
                    yi4Var.showDialog(new os8((e) yi4Var, 35, true));
                    return;
                }
                int intValue = num2.intValue();
                yi4Var.F = intValue;
                ob8Var.a(intValue, true);
                mi4 mi4Var = yi4Var.J;
                if (mi4Var != null) {
                    mi4Var.d(!yi4Var.getUserConfig().p() ? -1 : yi4Var.F, true);
                }
                yi4Var.m0(true);
                return;
            case 23:
                xq4 xq4Var = (xq4) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                e eVar2 = (e) obj;
                if (xq4Var.R1 != null || (xq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready)) {
                    e41 I = m41.b0(eVar2).I(R.raw.folder_in, am.V2(jh6.a0(null, null, 2131750580, xq4Var.W1)), arrayList4.size() <= 0 ? jh6.G(xq4Var.Y1.size(), "FolderLinkUpdatedSubtitle", new Object[0]) : jh6.G(arrayList4.size(), "FolderLinkUpdatedJoinedSubtitle", new Object[0]));
                    I.j = 5000;
                    I.j();
                    return;
                } else {
                    e41 I2 = m41.b0(eVar2).I(R.raw.contact_check, am.V2(jh6.a0(null, null, 2131750632, xq4Var.W1)), jh6.G(arrayList4.size(), "FolderLinkAddedSubtitle", new Object[0]));
                    I2.j = 5000;
                    I2.j();
                    return;
                }
            case 24:
                a35 a35Var = (a35) obj3;
                xkc xkcVar = (xkc) obj2;
                Boolean bool2 = (Boolean) obj;
                if (xkcVar != null) {
                    xkcVar.a(bool2);
                }
                if (bool2.booleanValue()) {
                    a35Var.M0 = true;
                }
                a35Var.dismiss();
                return;
            case 25:
                tf7 tf7Var = (tf7) obj2;
                if (((Object[]) obj)[1] == ((f5b) obj3)) {
                    tf7Var.run();
                    return;
                }
                return;
            case 26:
                g85 g85Var = (g85) obj3;
                try {
                    ((xkc) obj2).a((String) obj);
                    g85Var.close();
                    return;
                } catch (Throwable th) {
                    g85Var.close();
                    throw th;
                }
            case 27:
                ((g85) obj3).close();
                ((o1d) obj2).a((String) obj);
                return;
            case 28:
                ((c) obj3).q.put((TL_wallet.walletTransaction) obj, (xkc) obj2);
                return;
            default:
                d85 d85Var = (d85) obj3;
                p1d p1dVar = (p1d) obj2;
                String str2 = (String) obj;
                if (str2 == null) {
                    c.S("prepare disable backup: done!");
                    p1dVar.a(d85Var, null);
                    return;
                } else {
                    d85Var.close();
                    c.m("prepare disable backup, failed to save secret phrase to local storage: ".concat(str2));
                    p1dVar.a(null, str2);
                    return;
                }
        }
    }

    public /* synthetic */ tx1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
