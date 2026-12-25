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
import org.telegram.tlgen.TLMethod_messages_sendQuickReplyMessages;
import org.telegram.tlgen.TLMethod_messages_toggleBotInAttachMenu;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class uw1 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uw1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:161:0x033a, code lost:
    
        if ((r1.intValue() - r4.E) >= 100) goto L150;
     */
    /* JADX WARN: Finally extract failed */
    @Override // cxc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        qh7 threadMessage;
        ArrayList<TLRPC.Document> arrayList;
        byte b = this.a;
        int i = 0;
        final boolean z = true;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                TLRPC.Message message = (TLRPC.Message) obj2;
                ((gx1) obj3).a.getMessagesController().t(message.id, -1, im3.n(message.peer_id), (String) obj, true);
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                float f = ChatActivityEnterView.s9;
                ((cxc) obj2).a((CharSequence) obj);
                u02 u02Var = chatActivityEnterView.I0;
                Editable text = u02Var != null ? u02Var.getText() : null;
                chatActivityEnterView.R6 = text != null ? text.toString() : null;
                return;
            case 2:
                Long l = (Long) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((t02) obj3).a;
                long j = chatActivityEnterView2.I3;
                qh7 qh7Var = chatActivityEnterView2.L3;
                threadMessage = chatActivityEnterView2.getThreadMessage();
                cpa b2 = cpa.b((String) obj2, j, qh7Var, threadMessage, null, false, null, null, null, true, 0, 0, null, false);
                wx1 wx1Var = chatActivityEnterView2.H3;
                b2.K = wx1Var != null ? wx1Var.e7() : null;
                b2.Q = chatActivityEnterView2.G8;
                b2.S = l.longValue();
                b2.T = chatActivityEnterView2.getSendMonoForumPeerId();
                b2.V = chatActivityEnterView2.getSendMessageSuggestionParams();
                epa.B(chatActivityEnterView2.U).q0(b2);
                chatActivityEnterView2.setFieldText("");
                chatActivityEnterView2.q0.c();
                c02 c02Var = chatActivityEnterView2.N0;
                chatActivityEnterView2.G8 = 0L;
                c02Var.setEffect(0L);
                return;
            case 3:
                y42 y42Var = (y42) obj3;
                n42 n42Var = (n42) obj2;
                TLMethod_messages_toggleBotInAttachMenu tLMethod_messages_toggleBotInAttachMenu = new TLMethod_messages_toggleBotInAttachMenu();
                int i2 = y42Var.Q2;
                tLMethod_messages_toggleBotInAttachMenu.bot = cq7.w1(i2).s1(n42Var.c.bot_id);
                tLMethod_messages_toggleBotInAttachMenu.enabled = true;
                tLMethod_messages_toggleBotInAttachMenu.write_allowed = true;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_toggleBotInAttachMenu, new ln(y42Var, n42Var, (byte) 18), 66);
                return;
            case 4:
                y42 y42Var2 = (y42) obj3;
                ((wx1) obj2).C5 = (fk7) obj;
                boolean R0 = y42Var2.R0(true, 0, 0, y42Var2.Z1, y42Var2.w0());
                r02 r02Var = y42Var2.p1;
                if (r02Var != null) {
                    r02Var.f(!R0);
                    y42Var2.p1 = null;
                    return;
                }
                return;
            case 5:
                ((s52) obj3).getWebViewContainer().D((String) obj2, (String) obj, false);
                return;
            case 6:
                i52 i52Var = (i52) obj3;
                cq7 cq7Var = (cq7) obj2;
                Long l2 = (Long) obj;
                i52Var.x0 = false;
                TLRPC.User b22 = l2 != null ? cq7Var.b2(l2) : null;
                i52Var.w0 = b22;
                i52Var.y0 = b22 == null;
                if (b22 != null) {
                    i52Var.f0();
                    return;
                }
                return;
            case 7:
                uh9 uh9Var = (uh9) obj2;
                y42 y42Var3 = ((ya2) obj3).d;
                vh9 f2 = vh9.f(y42Var3.Q2);
                long j0 = y42Var3.j0();
                int i3 = f2.a;
                TLMethod_messages_sendQuickReplyMessages tLMethod_messages_sendQuickReplyMessages = new TLMethod_messages_sendQuickReplyMessages();
                tLMethod_messages_sendQuickReplyMessages.peer = cq7.w1(i3).n1(j0);
                tLMethod_messages_sendQuickReplyMessages.shortcut_id = uh9Var.a;
                qs7 a0 = qs7.a0(i3);
                a0.a.b(new r59((Object) f2, (Object) a0, (Object) uh9Var, (Object) tLMethod_messages_sendQuickReplyMessages, (byte) 8));
                y42Var3.dismiss();
                return;
            case 8:
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str = (String) obj;
                az9 az9Var = ((ob2) obj3).N;
                if (pageblockmath != null) {
                    pageblockmath.source = str;
                    az9Var.j3.O(false);
                    return;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str;
                    az9Var.W1(pageblockmath2);
                    return;
                }
            case 9:
                dc2 dc2Var = (dc2) obj3;
                pu7 pu7Var = dc2Var.f;
                pu7Var.v(((TLRPC.WallPaper) obj2).settings.intensity, ((ohd) obj).a);
                pu7Var.w(pu7Var.f());
                View view = dc2Var.b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 10:
                hs2 hs2Var = (hs2) obj3;
                hs2Var.getClass();
                hs2Var.h0(((TLRPC.Chat) obj2).id, ((Boolean) obj).booleanValue());
                return;
            case 11:
                hs2 hs2Var2 = (hs2) obj3;
                hs2Var2.getClass();
                hs2Var2.g0((String) obj2, ((Boolean) obj).booleanValue());
                return;
            case 12:
                ot2 ot2Var = (ot2) obj3;
                ot2Var.B0((TLRPC.Chat) obj2, ot2Var.n1, ((Boolean) obj).booleanValue());
                return;
            case 13:
                n13 n13Var = (n13) obj3;
                e eVar = (e) obj2;
                Long l3 = (Long) obj;
                Bundle bundle = new Bundle();
                if (l3.longValue() >= 0) {
                    bundle.putLong("user_id", l3.longValue());
                } else {
                    bundle.putLong("chat_id", -l3.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle, null));
                n13Var.d();
                return;
            case 14:
                j13 j13Var = (j13) obj3;
                Boolean bool = (Boolean) obj;
                ((cxc) obj2).a(bool);
                if (bool.booleanValue()) {
                    j13Var.a.d();
                    return;
                }
                return;
            case 15:
                ne3 ne3Var = (ne3) obj3;
                String str2 = (String) obj2;
                Boolean bool2 = (Boolean) obj;
                View view2 = ne3Var.fragmentView;
                if (view2 == null || !view2.isAttachedToWindow() || ne3Var.isRemovingFromStack()) {
                    return;
                }
                b61.b0(ne3Var).Q(bool2.booleanValue() ? R.raw.done : R.raw.error, 36, str2.concat(bool2.booleanValue() ? " SIM report sent" : " SIM report failed")).j();
                return;
            case 16:
                eq3 eq3Var = (eq3) obj3;
                Activity activity = (Activity) obj2;
                if (((Boolean) obj).booleanValue()) {
                    return;
                }
                eq3Var.showDialog(new e48(activity, !zif.a(), new qn3(activity, (byte) 0)));
                return;
            case 17:
                final tu3 tu3Var = (tu3) obj3;
                byte[] bArr = (byte[]) obj2;
                Integer num = (Integer) obj;
                vu3 vu3Var = tu3Var.b;
                if (vu3Var.i || vu3Var.h) {
                    vu3Var.v = false;
                    return;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (num.intValue() > 0 && (vu3Var.F == 0 || num.intValue() - vu3Var.D >= 100)) {
                    vu3Var.F = elapsedRealtime;
                }
                int i4 = vu3Var.z;
                int[] iArr = vu3.N;
                final boolean z2 = i4 >= 0 && i4 < 4 && num.intValue() >= iArr[vu3Var.z];
                final boolean z3 = num.intValue() >= iArr[0] && num.intValue() - vu3Var.D < 100 && num.intValue() - vu3Var.E >= 100;
                if (!vu3Var.u && num.intValue() > 0 && num.intValue() < iArr[0]) {
                    long j2 = vu3Var.F;
                    if (j2 > 0) {
                        if (elapsedRealtime - j2 >= 2000) {
                            break;
                        }
                    }
                }
                z = false;
                vu3Var.D = num.intValue();
                if (z2 || z3 || z) {
                    DictationLid.j(0, new cu3() { // from class: su3
                        @Override // cu3
                        public final void d(int i5, long j3, float[] fArr) {
                            tu3 tu3Var2 = tu3.this;
                            boolean z4 = z;
                            boolean z5 = z3;
                            boolean z6 = z2;
                            vu3 vu3Var2 = tu3Var2.b;
                            vu3Var2.v = false;
                            if (fArr != null) {
                                vu3Var2.E = i5;
                                vu3Var2.G = fArr;
                                int i6 = 0;
                                while (true) {
                                    int[] iArr2 = vu3.N;
                                    if (i6 >= 4) {
                                        i6 = 4;
                                        break;
                                    } else if (iArr2[i6] > i5) {
                                        break;
                                    } else {
                                        i6++;
                                    }
                                }
                                vu3Var2.z = i6;
                                hd9.r(z4 ? "after a short pause" : (!z5 || z6) ? "at a step" : "after a pause", new StringBuilder("Dictation: tinyasr: tinylid "));
                                vu3 vu3Var3 = tu3Var2.b;
                                if (vu3Var3.i || vu3Var3.h) {
                                    return;
                                }
                                if (DictationAsr.Y()) {
                                    vu3Var3.d.f(DictationLid.d, fArr, i5);
                                }
                                float i7 = DictationLid.i(i5);
                                if (z4) {
                                    i7 = Math.min(0.6f, i7);
                                }
                                du3 n = DictationLid.n(i7, fArr);
                                rk4.b("Dictation: tinyasr: tinylid " + i5 + " ms speech in " + j3 + " ms: " + n + " (route " + vu3Var3.m + ")");
                                if (n == null || !n.c) {
                                    if (!z4 || vu3Var3.u) {
                                        return;
                                    }
                                    if (n == null || !"other".equals(n.a) || n.b < 0.6f) {
                                        z63 x0 = n != null ? DictationAsr.x0(vu3Var3.m, fArr, DictationLid.d) : null;
                                        if (x0 != null && !DictationAsr.P() && ((String) x0.c).indexOf(44) >= 0) {
                                            x0 = new z63(x0.b, (Object) x0.o(), x0.d, (byte) 5);
                                        }
                                        if (x0 == null) {
                                            x0 = vu3Var3.h();
                                        }
                                        if (x0 != null) {
                                            vu3Var3.n(x0.o());
                                            rk4.b("Dictation: tinyasr: starting after short pause with " + x0);
                                            vu3Var3.j(x0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                boolean z7 = vu3Var3.u;
                                if (z7 || z4 || i5 >= 1000) {
                                    String str3 = n.a;
                                    z63 z63Var = vu3Var3.m;
                                    z63 z0 = z7 ? DictationAsr.z0(str3, z63Var) : DictationAsr.A0(str3, z63Var, false);
                                    if (z0 != null) {
                                        if (vu3Var3.u) {
                                            dt3 dt3Var = (dt3) z0.b;
                                            z63 z63Var2 = vu3Var3.m;
                                            if (dt3Var == ((dt3) z63Var2.b) && ((String) z0.c).equals((String) z63Var2.c)) {
                                                vu3Var3.w = true;
                                                String str4 = n.a;
                                                vu3Var3.H = str4;
                                                vu3Var3.n(str4);
                                                return;
                                            }
                                        }
                                        if (!vu3Var3.w || n.b >= 0.8f) {
                                            vu3Var3.w = true;
                                            String str5 = n.a;
                                            vu3Var3.H = str5;
                                            vu3Var3.n(str5);
                                            rk4.b("Dictation: tinyasr: switching to " + z0);
                                            vu3Var3.j(z0);
                                        }
                                    }
                                }
                            }
                        }
                    }, vu3Var.a(), bArr);
                    return;
                } else {
                    vu3Var.v = false;
                    return;
                }
            case 18:
                z34 z34Var = (z34) obj3;
                kjd kjdVar = (kjd) obj;
                w34 w34Var = ((w34[]) obj2)[0];
                StringBuilder sb = new StringBuilder();
                sb.append(kjdVar == null ? "🌤" : kjdVar.c);
                sb.append(" ");
                sb.append(kjdVar == null ? ljd.a() ? "24°C" : "72°F" : kjdVar.a());
                CharSequence m = s24.m(sb.toString(), z34Var.b.getFontMetricsInt(), false, null, 0);
                TextPaint textPaint = w34Var.o.b;
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(m, textPaint, cn.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                w34Var.k = staticLayout;
                w34Var.l = staticLayout.getLineCount() > 0 ? w34Var.k.getLineWidth(0) : 0.0f;
                w34Var.m = w34Var.k.getLineCount() > 0 ? w34Var.k.getLineLeft(0) : 0.0f;
                w34Var.b = cn.O(17.6f) + w34Var.l;
                w34Var.c = cn.O(36.0f);
                z34Var.invalidate();
                z34Var.requestLayout();
                return;
            case 19:
                k54 k54Var = (k54) obj3;
                boolean[] zArr = (boolean[]) obj2;
                if (((TLRPC.TL_messages_stickerSet) obj) != null || zArr[0]) {
                    return;
                }
                zArr[0] = true;
                cn.g3(new j54(k54Var, 1 == true ? 1 : 0));
                return;
            case 20:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
                h34 h34Var = (h34) obj2;
                TLRPC.TL_emojiList tL_emojiList = (TLRPC.TL_emojiList) obj;
                if (tL_emojiList != null) {
                    linkedHashSet.addAll(tL_emojiList.document_id);
                }
                h34Var.run();
                return;
            case 21:
                m84 m84Var = (m84) obj3;
                n84 n84Var = m84Var.a;
                n94 n94Var = n84Var.J;
                i57.e0(n94Var.g1).Y(n94Var.a1, n84Var.w, false, new cz2((Object) m84Var, obj2, obj, (byte) 9), xwa.D || yuc.h(n94Var.g1).p(), false, true, false, 25);
                return;
            case 22:
                ArrayList arrayList2 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                n84 n84Var2 = ((m84) obj3).a;
                if (ConnectionsManager.getInstance(n84Var2.J.g1).getConnectionState() != 3) {
                    runnable.run();
                    return;
                } else {
                    n84Var2.F(runnable, arrayList2, false);
                    return;
                }
            case 23:
                h94 h94Var = (h94) obj3;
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
                        TLRPC.TL_messages_stickerSet n0 = i57.e0(h94Var.x.U.g1).n0(i57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = n0 != null ? n0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        h94Var.n.add(new g84(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 24:
                yj8 yj8Var = (yj8) obj2;
                Integer num2 = (Integer) obj;
                eo4 eo4Var = ((bo4) obj3).e;
                if (!eo4Var.getUserConfig().p()) {
                    eo4Var.showDialog(new a19((e) eo4Var, 35, true));
                    return;
                }
                int intValue = num2.intValue();
                eo4Var.I = intValue;
                yj8Var.a(intValue, true);
                un4 un4Var = eo4Var.M;
                if (un4Var != null) {
                    un4Var.d(!eo4Var.getUserConfig().p() ? -1 : eo4Var.I, true);
                }
                eo4Var.s0(true);
                return;
            case 25:
                lw4 lw4Var = (lw4) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                e eVar2 = (e) obj;
                if (lw4Var.U1 != null || (lw4Var.T1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready)) {
                    u51 I = b61.b0(eVar2).I(R.raw.folder_in, cn.W2(uo6.a0(null, null, 2131750544, lw4Var.Z1)), arrayList4.size() <= 0 ? uo6.G(lw4Var.b2.size(), "FolderLinkUpdatedSubtitle", new Object[0]) : uo6.G(arrayList4.size(), "FolderLinkUpdatedJoinedSubtitle", new Object[0]));
                    I.j = 5000;
                    I.j();
                    return;
                } else {
                    u51 I2 = b61.b0(eVar2).I(R.raw.contact_check, cn.W2(uo6.a0(null, null, 2131750596, lw4Var.Z1)), uo6.G(arrayList4.size(), "FolderLinkAddedSubtitle", new Object[0]));
                    I2.j = 5000;
                    I2.j();
                    return;
                }
            case 26:
                b95 b95Var = (b95) obj3;
                cxc cxcVar = (cxc) obj2;
                Boolean bool3 = (Boolean) obj;
                if (cxcVar != null) {
                    cxcVar.a(bool3);
                }
                if (bool3.booleanValue()) {
                    b95Var.P0 = true;
                }
                b95Var.dismiss();
                return;
            case 27:
                dn7 dn7Var = (dn7) obj2;
                if (((Object[]) obj)[1] == ((qfb) obj3)) {
                    dn7Var.run();
                    return;
                }
                return;
            case 28:
                ue5 ue5Var = (ue5) obj3;
                try {
                    ((cxc) obj2).a((String) obj);
                    ue5Var.close();
                    return;
                } catch (Throwable th) {
                    ue5Var.close();
                    throw th;
                }
            default:
                ((ue5) obj3).close();
                ((ifd) obj2).a((String) obj);
                return;
        }
    }
}
