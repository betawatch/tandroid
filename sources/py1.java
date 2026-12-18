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
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class py1 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ py1(c cVar, md5 md5Var, eed eedVar) {
        this.a = (byte) 29;
        this.b = md5Var;
        this.c = eedVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:169:0x036b, code lost:
    
        if ((r1.intValue() - r4.E) >= 100) goto L157;
     */
    /* JADX WARN: Finally extract failed */
    @Override // yvc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        ug7 threadMessage;
        ArrayList<TLRPC.Document> arrayList;
        byte b = this.a;
        int i = 0;
        final boolean z = true;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                float f = ChatActivityEnterView.j9;
                ((yvc) obj2).a((CharSequence) obj);
                yz1 yz1Var = chatActivityEnterView.I0;
                Editable text = yz1Var != null ? yz1Var.getText() : null;
                chatActivityEnterView.R6 = text != null ? text.toString() : null;
                return;
            case 1:
                Long l = (Long) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((xz1) obj3).a;
                long j = chatActivityEnterView2.I3;
                ug7 ug7Var = chatActivityEnterView2.L3;
                threadMessage = chatActivityEnterView2.getThreadMessage();
                loa b2 = loa.b((String) obj2, j, ug7Var, threadMessage, null, false, null, null, null, true, 0, 0, null, false);
                zw1 zw1Var = chatActivityEnterView2.H3;
                b2.K = zw1Var != null ? zw1Var.d7() : null;
                b2.Q = chatActivityEnterView2.y8;
                b2.S = l.longValue();
                b2.T = chatActivityEnterView2.getSendMonoForumPeerId();
                b2.V = chatActivityEnterView2.getSendMessageSuggestionParams();
                noa.B(chatActivityEnterView2.U).q0(b2);
                chatActivityEnterView2.setFieldText("");
                chatActivityEnterView2.q0.c();
                gz1 gz1Var = chatActivityEnterView2.N0;
                chatActivityEnterView2.y8 = 0L;
                gz1Var.setEffect(0L);
                return;
            case 2:
                d42 d42Var = (d42) obj3;
                s32 s32Var = (s32) obj2;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                int i2 = d42Var.Q2;
                tL_messages_toggleBotInAttachMenu.bot = ep7.s1(i2).o1(s32Var.c.bot_id);
                tL_messages_toggleBotInAttachMenu.enabled = true;
                tL_messages_toggleBotInAttachMenu.write_allowed = true;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_toggleBotInAttachMenu, new lm(d42Var, s32Var, (byte) 18), 66);
                return;
            case 3:
                d42 d42Var2 = (d42) obj3;
                ((zw1) obj2).B5 = (ij7) obj;
                boolean R0 = d42Var2.R0(true, 0, 0, d42Var2.Z1, d42Var2.v0());
                vz1 vz1Var = d42Var2.p1;
                if (vz1Var != null) {
                    vz1Var.f(!R0);
                    d42Var2.p1 = null;
                    return;
                }
                return;
            case 4:
                ((x42) obj3).getWebViewContainer().D((String) obj2, (String) obj, false);
                return;
            case 5:
                n42 n42Var = (n42) obj3;
                ep7 ep7Var = (ep7) obj2;
                Long l2 = (Long) obj;
                n42Var.x0 = false;
                TLRPC.User X1 = l2 != null ? ep7Var.X1(l2) : null;
                n42Var.w0 = X1;
                n42Var.y0 = X1 == null;
                if (X1 != null) {
                    n42Var.f0();
                    return;
                }
                return;
            case 6:
                ah9 ah9Var = (ah9) obj2;
                d42 d42Var3 = ((da2) obj3).d;
                bh9 f2 = bh9.f(d42Var3.Q2);
                long j0 = d42Var3.j0();
                int i3 = f2.a;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = new TLRPC.TL_messages_sendQuickReplyMessages();
                tL_messages_sendQuickReplyMessages.peer = ep7.s1(i3).j1(j0);
                tL_messages_sendQuickReplyMessages.shortcut_id = ah9Var.a;
                sr7 a0 = sr7.a0(i3);
                a0.a.b(new y49((Object) f2, (Object) a0, (Object) ah9Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 10));
                d42Var3.dismiss();
                return;
            case 7:
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str = (String) obj;
                ky9 ky9Var = ((ta2) obj3).N;
                if (pageblockmath != null) {
                    pageblockmath.source = str;
                    ky9Var.k3.O(false);
                    return;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str;
                    ky9Var.U1(pageblockmath2);
                    return;
                }
            case 8:
                eb2 eb2Var = (eb2) obj3;
                rt7 rt7Var = eb2Var.f;
                rt7Var.v(((TLRPC.WallPaper) obj2).settings.intensity, ((jgd) obj).a);
                rt7Var.w(rt7Var.f());
                View view = eb2Var.b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 9:
                gr2 gr2Var = (gr2) obj3;
                gr2Var.getClass();
                gr2Var.h0(((TLRPC.Chat) obj2).id, ((Boolean) obj).booleanValue());
                return;
            case 10:
                gr2 gr2Var2 = (gr2) obj3;
                gr2Var2.getClass();
                gr2Var2.g0((String) obj2, ((Boolean) obj).booleanValue());
                return;
            case 11:
                ns2 ns2Var = (ns2) obj3;
                ns2Var.A0((TLRPC.Chat) obj2, ns2Var.n1, ((Boolean) obj).booleanValue());
                return;
            case 12:
                n03 n03Var = (n03) obj3;
                e eVar = (e) obj2;
                Long l3 = (Long) obj;
                Bundle bundle = new Bundle();
                if (l3.longValue() >= 0) {
                    bundle.putLong("user_id", l3.longValue());
                } else {
                    bundle.putLong("chat_id", -l3.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle, null));
                n03Var.d();
                return;
            case 13:
                j03 j03Var = (j03) obj3;
                Boolean bool = (Boolean) obj;
                ((yvc) obj2).a(bool);
                if (bool.booleanValue()) {
                    j03Var.a.d();
                    return;
                }
                return;
            case 14:
                bp3 bp3Var = (bp3) obj3;
                Activity activity = (Activity) obj2;
                if (((Boolean) obj).booleanValue()) {
                    return;
                }
                bp3Var.showDialog(new e38(activity, !uhf.a(), new mm3(activity, (byte) 0)));
                return;
            case 15:
                final ot3 ot3Var = (ot3) obj3;
                byte[] bArr = (byte[]) obj2;
                Integer num = (Integer) obj;
                qt3 qt3Var = ot3Var.b;
                if (qt3Var.i || qt3Var.h) {
                    qt3Var.v = false;
                    return;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (num.intValue() > 0 && (qt3Var.F == 0 || num.intValue() - qt3Var.D >= 100)) {
                    qt3Var.F = elapsedRealtime;
                }
                int i4 = qt3Var.z;
                int[] iArr = qt3.N;
                final boolean z2 = i4 >= 0 && i4 < 4 && num.intValue() >= iArr[qt3Var.z];
                final boolean z3 = num.intValue() >= iArr[0] && num.intValue() - qt3Var.D < 100 && num.intValue() - qt3Var.E >= 100;
                if (!qt3Var.u && num.intValue() > 0 && num.intValue() < iArr[0]) {
                    long j2 = qt3Var.F;
                    if (j2 > 0) {
                        if (elapsedRealtime - j2 >= 2000) {
                            break;
                        }
                    }
                }
                z = false;
                qt3Var.D = num.intValue();
                if (z2 || z3 || z) {
                    DictationLid.j(0, new xs3() { // from class: nt3
                        @Override // xs3
                        public final void d(int i5, long j3, float[] fArr) {
                            byte b3;
                            ot3 ot3Var2 = ot3.this;
                            boolean z4 = z;
                            boolean z5 = z3;
                            boolean z6 = z2;
                            qt3 qt3Var2 = ot3Var2.b;
                            qt3Var2.v = false;
                            if (fArr != null) {
                                qt3Var2.E = i5;
                                qt3Var2.G = fArr;
                                int i6 = 0;
                                while (true) {
                                    int[] iArr2 = qt3.N;
                                    b3 = 4;
                                    if (i6 >= 4) {
                                        i6 = 4;
                                        break;
                                    } else if (iArr2[i6] > i5) {
                                        break;
                                    } else {
                                        i6++;
                                    }
                                }
                                qt3Var2.z = i6;
                                le9.s(z4 ? "after a short pause" : (!z5 || z6) ? "at a step" : "after a pause", new StringBuilder("Dictation: tinyasr: tinylid "));
                                qt3 qt3Var3 = ot3Var2.b;
                                if (qt3Var3.i || qt3Var3.h) {
                                    return;
                                }
                                if (DictationAsr.O()) {
                                    qt3Var3.d.f(DictationLid.d, fArr, i5);
                                }
                                float i7 = DictationLid.i(i5);
                                if (z4) {
                                    i7 = Math.min(0.6f, i7);
                                }
                                ys3 n = DictationLid.n(i7, fArr);
                                pj4.b("Dictation: tinyasr: tinylid " + i5 + " ms speech in " + j3 + " ms: " + n + " (route " + qt3Var3.m + ")");
                                if (n == null || !n.c) {
                                    if (!z4 || qt3Var3.u) {
                                        return;
                                    }
                                    if (n == null || !"other".equals(n.a) || n.b < 0.6f) {
                                        re3 m0 = n != null ? DictationAsr.m0(qt3Var3.m, fArr, DictationLid.d) : null;
                                        if (m0 != null && !DictationAsr.F() && ((String) m0.c).indexOf(44) >= 0) {
                                            m0 = new re3((yr3) m0.b, m0.q(), (List) m0.d, b3);
                                        }
                                        if (m0 == null) {
                                            m0 = qt3Var3.h();
                                        }
                                        if (m0 != null) {
                                            qt3Var3.n(m0.q());
                                            pj4.b("Dictation: tinyasr: starting after short pause with " + m0);
                                            qt3Var3.j(m0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                boolean z7 = qt3Var3.u;
                                if (z7 || z4 || i5 >= 1000) {
                                    String str2 = n.a;
                                    re3 re3Var = qt3Var3.m;
                                    re3 o0 = z7 ? DictationAsr.o0(str2, re3Var) : DictationAsr.p0(str2, re3Var, false);
                                    if (o0 != null) {
                                        if (qt3Var3.u) {
                                            yr3 yr3Var = (yr3) o0.b;
                                            re3 re3Var2 = qt3Var3.m;
                                            if (yr3Var == ((yr3) re3Var2.b) && ((String) o0.c).equals((String) re3Var2.c)) {
                                                qt3Var3.w = true;
                                                String str3 = n.a;
                                                qt3Var3.H = str3;
                                                qt3Var3.n(str3);
                                                return;
                                            }
                                        }
                                        if (!qt3Var3.w || n.b >= 0.8f) {
                                            qt3Var3.w = true;
                                            String str4 = n.a;
                                            qt3Var3.H = str4;
                                            qt3Var3.n(str4);
                                            pj4.b("Dictation: tinyasr: switching to " + o0);
                                            qt3Var3.j(o0);
                                        }
                                    }
                                }
                            }
                        }
                    }, qt3Var.a(), bArr);
                    return;
                } else {
                    qt3Var.v = false;
                    return;
                }
            case 16:
                t24 t24Var = (t24) obj3;
                fid fidVar = (fid) obj;
                q24 q24Var = ((q24[]) obj2)[0];
                StringBuilder sb = new StringBuilder();
                sb.append(fidVar == null ? "🌤" : fidVar.c);
                sb.append(" ");
                sb.append(fidVar == null ? gid.a() ? "24°C" : "72°F" : fidVar.a());
                CharSequence m = m14.m(sb.toString(), t24Var.b.getFontMetricsInt(), false, null, 0);
                TextPaint textPaint = q24Var.o.b;
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(m, textPaint, cm.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                q24Var.k = staticLayout;
                q24Var.l = staticLayout.getLineCount() > 0 ? q24Var.k.getLineWidth(0) : 0.0f;
                q24Var.m = q24Var.k.getLineCount() > 0 ? q24Var.k.getLineLeft(0) : 0.0f;
                q24Var.b = cm.O(17.6f) + q24Var.l;
                q24Var.c = cm.O(36.0f);
                t24Var.invalidate();
                t24Var.requestLayout();
                return;
            case 17:
                f44 f44Var = (f44) obj3;
                boolean[] zArr = (boolean[]) obj2;
                if (((TLRPC.TL_messages_stickerSet) obj) != null || zArr[0]) {
                    return;
                }
                zArr[0] = true;
                cm.f3(new e44(f44Var, 1 == true ? 1 : 0));
                return;
            case 18:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
                s34 s34Var = (s34) obj2;
                TLRPC.TL_emojiList tL_emojiList = (TLRPC.TL_emojiList) obj;
                if (tL_emojiList != null) {
                    linkedHashSet.addAll(tL_emojiList.document_id);
                }
                s34Var.run();
                return;
            case 19:
                h74 h74Var = (h74) obj3;
                i74 i74Var = h74Var.a;
                i84 i84Var = i74Var.J;
                l47.d0(i84Var.g1).X(i84Var.a1, i74Var.w, false, new by2((Object) h74Var, obj2, obj, (byte) 9), hwa.E || ztc.h(i84Var.g1).p(), false, true, false, 25);
                return;
            case 20:
                ArrayList arrayList2 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                i74 i74Var2 = ((h74) obj3).a;
                if (ConnectionsManager.getInstance(i74Var2.J.g1).getConnectionState() != 3) {
                    runnable.run();
                    return;
                } else {
                    i74Var2.F(runnable, arrayList2, false);
                    return;
                }
            case 21:
                c84 c84Var = (c84) obj3;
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
                        TLRPC.TL_messages_stickerSet m0 = l47.d0(c84Var.x.U.g1).m0(l47.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = m0 != null ? m0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        c84Var.n.add(new b74(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 22:
                mj8 mj8Var = (mj8) obj2;
                Integer num2 = (Integer) obj;
                bn4 bn4Var = ((ym4) obj3).e;
                if (!bn4Var.getUserConfig().p()) {
                    bn4Var.showDialog(new m09((e) bn4Var, 35, true));
                    return;
                }
                int intValue = num2.intValue();
                bn4Var.I = intValue;
                mj8Var.a(intValue, true);
                rm4 rm4Var = bn4Var.M;
                if (rm4Var != null) {
                    rm4Var.d(!bn4Var.getUserConfig().p() ? -1 : bn4Var.I, true);
                }
                bn4Var.s0(true);
                return;
            case 23:
                jv4 jv4Var = (jv4) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                e eVar2 = (e) obj;
                if (jv4Var.U1 != null || (jv4Var.T1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready)) {
                    w41 I = d51.b0(eVar2).I(R.raw.folder_in, cm.V2(on6.a0(null, null, 2131750580, jv4Var.Z1)), arrayList4.size() <= 0 ? on6.G(jv4Var.b2.size(), "FolderLinkUpdatedSubtitle", new Object[0]) : on6.G(arrayList4.size(), "FolderLinkUpdatedJoinedSubtitle", new Object[0]));
                    I.j = 5000;
                    I.j();
                    return;
                } else {
                    w41 I2 = d51.b0(eVar2).I(R.raw.contact_check, cm.V2(on6.a0(null, null, 2131750632, jv4Var.Z1)), on6.G(arrayList4.size(), "FolderLinkAddedSubtitle", new Object[0]));
                    I2.j = 5000;
                    I2.j();
                    return;
                }
            case 24:
                u75 u75Var = (u75) obj3;
                yvc yvcVar = (yvc) obj2;
                Boolean bool2 = (Boolean) obj;
                if (yvcVar != null) {
                    yvcVar.a(bool2);
                }
                if (bool2.booleanValue()) {
                    u75Var.P0 = true;
                }
                u75Var.dismiss();
                return;
            case 25:
                lm7 lm7Var = (lm7) obj2;
                if (((Object[]) obj)[1] == ((reb) obj3)) {
                    lm7Var.run();
                    return;
                }
                return;
            case 26:
                pd5 pd5Var = (pd5) obj3;
                try {
                    ((yvc) obj2).a((String) obj);
                    pd5Var.close();
                    return;
                } catch (Throwable th) {
                    pd5Var.close();
                    throw th;
                }
            case 27:
                ((pd5) obj3).close();
                ((ded) obj2).a((String) obj);
                return;
            case 28:
                ((c) obj3).q.put((TL_wallet.walletTransaction) obj, (yvc) obj2);
                return;
            default:
                md5 md5Var = (md5) obj3;
                eed eedVar = (eed) obj2;
                String str2 = (String) obj;
                if (str2 == null) {
                    c.S("prepare disable backup: done!");
                    eedVar.a(md5Var, null);
                    return;
                } else {
                    md5Var.close();
                    c.m("prepare disable backup, failed to save secret phrase to local storage: ".concat(str2));
                    eedVar.a(null, str2);
                    return;
                }
        }
    }

    public /* synthetic */ py1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
