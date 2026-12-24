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
import org.telegram.tlgen.TLMethod_messages_sendQuickReplyMessages;
import org.telegram.tlgen.TLMethod_messages_toggleBotInAttachMenu;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx1 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nx1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:163:0x0348, code lost:
    
        if ((r1.intValue() - r4.E) >= 100) goto L152;
     */
    /* JADX WARN: Finally extract failed */
    @Override // cqc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        fc7 threadMessage;
        ArrayList<TLRPC.Document> arrayList;
        byte b = this.a;
        int i = 0;
        final boolean z = true;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                int i2 = ChatActivityEnterView.V7;
                ((cqc) obj2).a((CharSequence) obj);
                ty1 ty1Var = chatActivityEnterView.F0;
                Editable text = ty1Var != null ? ty1Var.getText() : null;
                chatActivityEnterView.O6 = text != null ? text.toString() : null;
                return;
            case 1:
                Long l = (Long) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((sy1) obj3).a;
                long j = chatActivityEnterView2.F3;
                fc7 fc7Var = chatActivityEnterView2.I3;
                threadMessage = chatActivityEnterView2.getThreadMessage();
                nia b2 = nia.b((String) obj2, j, fc7Var, threadMessage, null, false, null, null, null, true, 0, 0, null, false);
                zv1 zv1Var = chatActivityEnterView2.E3;
                b2.K = zv1Var != null ? zv1Var.W6() : null;
                b2.Q = chatActivityEnterView2.l7;
                b2.S = l.longValue();
                b2.T = chatActivityEnterView2.getSendMonoForumPeerId();
                b2.V = chatActivityEnterView2.getSendMessageSuggestionParams();
                pia.B(chatActivityEnterView2.R).q0(b2);
                chatActivityEnterView2.setFieldText("");
                chatActivityEnterView2.n0.c();
                cy1 cy1Var = chatActivityEnterView2.K0;
                chatActivityEnterView2.l7 = 0L;
                cy1Var.setEffect(0L);
                return;
            case 2:
                u22 u22Var = (u22) obj3;
                j22 j22Var = (j22) obj2;
                TLMethod_messages_toggleBotInAttachMenu tLMethod_messages_toggleBotInAttachMenu = new TLMethod_messages_toggleBotInAttachMenu();
                int i3 = u22Var.N2;
                tLMethod_messages_toggleBotInAttachMenu.bot = pk7.u1(i3).q1(j22Var.c.bot_id);
                tLMethod_messages_toggleBotInAttachMenu.enabled = true;
                tLMethod_messages_toggleBotInAttachMenu.write_allowed = true;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod_messages_toggleBotInAttachMenu, new km(u22Var, j22Var, (byte) 18), 66);
                return;
            case 3:
                u22 u22Var2 = (u22) obj3;
                ((zv1) obj2).z5 = (te7) obj;
                boolean R0 = u22Var2.R0(true, 0, 0, u22Var2.W1, u22Var2.w0());
                py1 py1Var = u22Var2.m1;
                if (py1Var != null) {
                    py1Var.f(!R0);
                    u22Var2.m1 = null;
                    return;
                }
                return;
            case 4:
                ((p32) obj3).getWebViewContainer().D((String) obj2, (String) obj, false);
                return;
            case 5:
                e32 e32Var = (e32) obj3;
                pk7 pk7Var = (pk7) obj2;
                Long l2 = (Long) obj;
                e32Var.u0 = false;
                TLRPC.User Z1 = l2 != null ? pk7Var.Z1(l2) : null;
                e32Var.t0 = Z1;
                e32Var.v0 = Z1 == null;
                if (Z1 != null) {
                    e32Var.f0();
                    return;
                }
                return;
            case 6:
                ac9 ac9Var = (ac9) obj2;
                u22 u22Var3 = ((v82) obj3).d;
                bc9 f = bc9.f(u22Var3.N2);
                long j0 = u22Var3.j0();
                int i4 = f.a;
                TLMethod_messages_sendQuickReplyMessages tLMethod_messages_sendQuickReplyMessages = new TLMethod_messages_sendQuickReplyMessages();
                tLMethod_messages_sendQuickReplyMessages.peer = pk7.u1(i4).l1(j0);
                tLMethod_messages_sendQuickReplyMessages.shortcut_id = ac9Var.a;
                en7 a0 = en7.a0(i4);
                a0.a.b(new zz8((Object) f, (Object) a0, (Object) ac9Var, (Object) tLMethod_messages_sendQuickReplyMessages, (byte) 7));
                u22Var3.dismiss();
                return;
            case 7:
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str = (String) obj;
                ht9 ht9Var = ((l92) obj3).K;
                if (pageblockmath != null) {
                    pageblockmath.source = str;
                    ht9Var.g3.O(false);
                    return;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str;
                    ht9Var.V1(pageblockmath2);
                    return;
                }
            case 8:
                aa2 aa2Var = (aa2) obj3;
                cp7 cp7Var = aa2Var.f;
                cp7Var.v(((TLRPC.WallPaper) obj2).settings.intensity, ((i9d) obj).a);
                cp7Var.w(cp7Var.f());
                View view = aa2Var.b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 9:
                zp2 zp2Var = (zp2) obj3;
                zp2Var.getClass();
                zp2Var.a0(((TLRPC.Chat) obj2).id, ((Boolean) obj).booleanValue());
                return;
            case 10:
                zp2 zp2Var2 = (zp2) obj3;
                zp2Var2.getClass();
                zp2Var2.Z((String) obj2, ((Boolean) obj).booleanValue());
                return;
            case 11:
                gr2 gr2Var = (gr2) obj3;
                gr2Var.B0((TLRPC.Chat) obj2, gr2Var.k1, ((Boolean) obj).booleanValue());
                return;
            case 12:
                fz2 fz2Var = (fz2) obj3;
                e eVar = (e) obj2;
                Long l3 = (Long) obj;
                Bundle bundle = new Bundle();
                if (l3.longValue() >= 0) {
                    bundle.putLong("user_id", l3.longValue());
                } else {
                    bundle.putLong("chat_id", -l3.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle, null));
                fz2Var.d();
                return;
            case 13:
                bz2 bz2Var = (bz2) obj3;
                Boolean bool = (Boolean) obj;
                ((cqc) obj2).a(bool);
                if (bool.booleanValue()) {
                    bz2Var.a.d();
                    return;
                }
                return;
            case 14:
                ac3 ac3Var = (ac3) obj3;
                String str2 = (String) obj2;
                Boolean bool2 = (Boolean) obj;
                View view2 = ac3Var.fragmentView;
                if (view2 == null || !view2.isAttachedToWindow() || ac3Var.isRemovingFromStack()) {
                    return;
                }
                j41.b0(ac3Var).Q(bool2.booleanValue() ? R.raw.done : R.raw.error, 36, str2.concat(bool2.booleanValue() ? " SIM report sent" : " SIM report failed")).j();
                return;
            case 15:
                om3 om3Var = (om3) obj3;
                Activity activity = (Activity) obj2;
                if (((Boolean) obj).booleanValue()) {
                    return;
                }
                om3Var.showDialog(new gy7(activity, !haf.a(), new zj3(activity, (byte) 0)));
                return;
            case 16:
                final dr3 dr3Var = (dr3) obj3;
                byte[] bArr = (byte[]) obj2;
                Integer num = (Integer) obj;
                fr3 fr3Var = dr3Var.b;
                if (fr3Var.i || fr3Var.h) {
                    fr3Var.v = false;
                    return;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (num.intValue() > 0 && (fr3Var.F == 0 || num.intValue() - fr3Var.D >= 100)) {
                    fr3Var.F = elapsedRealtime;
                }
                int i5 = fr3Var.z;
                int[] iArr = fr3.N;
                final boolean z2 = i5 >= 0 && i5 < 4 && num.intValue() >= iArr[fr3Var.z];
                final boolean z3 = num.intValue() >= iArr[0] && num.intValue() - fr3Var.D < 100 && num.intValue() - fr3Var.E >= 100;
                if (!fr3Var.u && num.intValue() > 0 && num.intValue() < iArr[0]) {
                    long j2 = fr3Var.F;
                    if (j2 > 0) {
                        if (elapsedRealtime - j2 >= 2000) {
                            break;
                        }
                    }
                }
                z = false;
                fr3Var.D = num.intValue();
                if (z2 || z3 || z) {
                    DictationLid.j(0, new mq3() { // from class: cr3
                        @Override // mq3
                        public final void a(float[] fArr, long j3, int i6) {
                            dr3 dr3Var2 = dr3.this;
                            boolean z4 = z;
                            boolean z5 = z3;
                            boolean z6 = z2;
                            fr3 fr3Var2 = dr3Var2.b;
                            fr3Var2.v = false;
                            if (fArr != null) {
                                fr3Var2.E = i6;
                                fr3Var2.G = fArr;
                                int i7 = 0;
                                while (true) {
                                    int[] iArr2 = fr3.N;
                                    if (i7 >= 4) {
                                        i7 = 4;
                                        break;
                                    } else if (iArr2[i7] > i6) {
                                        break;
                                    } else {
                                        i7++;
                                    }
                                }
                                fr3Var2.z = i7;
                                nu9.s(z4 ? "after a short pause" : (!z5 || z6) ? "at a step" : "after a pause", new StringBuilder("Dictation: tinyasr: tinylid "));
                                fr3 fr3Var3 = dr3Var2.b;
                                if (fr3Var3.i || fr3Var3.h) {
                                    return;
                                }
                                if (DictationAsr.Y()) {
                                    fr3Var3.d.d(DictationLid.d, fArr, i6);
                                }
                                float i8 = DictationLid.i(i6);
                                if (z4) {
                                    i8 = Math.min(0.6f, i8);
                                }
                                nq3 n = DictationLid.n(i8, fArr);
                                zf4.b("Dictation: tinyasr: tinylid " + i6 + " ms speech in " + j3 + " ms: " + n + " (route " + fr3Var3.m + ")");
                                byte b3 = 1;
                                if (n == null || !n.c) {
                                    if (!z4 || fr3Var3.u) {
                                        return;
                                    }
                                    if (n == null || !"other".equals(n.a) || n.b < 0.6f) {
                                        ue3 x0 = n != null ? DictationAsr.x0(fr3Var3.m, fArr, DictationLid.d) : null;
                                        if (x0 != null && !DictationAsr.P() && ((String) x0.c).indexOf(44) >= 0) {
                                            x0 = new ue3((np3) x0.b, x0.s(), (List) x0.d, b3);
                                        }
                                        if (x0 == null) {
                                            x0 = fr3Var3.h();
                                        }
                                        if (x0 != null) {
                                            fr3Var3.n(x0.s());
                                            zf4.b("Dictation: tinyasr: starting after short pause with " + x0);
                                            fr3Var3.j(x0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                boolean z7 = fr3Var3.u;
                                if (z7 || z4 || i6 >= 1000) {
                                    String str3 = n.a;
                                    ue3 ue3Var = fr3Var3.m;
                                    ue3 z0 = z7 ? DictationAsr.z0(str3, ue3Var) : DictationAsr.A0(str3, ue3Var, false);
                                    if (z0 != null) {
                                        if (fr3Var3.u) {
                                            np3 np3Var = (np3) z0.b;
                                            ue3 ue3Var2 = fr3Var3.m;
                                            if (np3Var == ((np3) ue3Var2.b) && ((String) z0.c).equals((String) ue3Var2.c)) {
                                                fr3Var3.w = true;
                                                String str4 = n.a;
                                                fr3Var3.H = str4;
                                                fr3Var3.n(str4);
                                                return;
                                            }
                                        }
                                        if (!fr3Var3.w || n.b >= 0.8f) {
                                            fr3Var3.w = true;
                                            String str5 = n.a;
                                            fr3Var3.H = str5;
                                            fr3Var3.n(str5);
                                            zf4.b("Dictation: tinyasr: switching to " + z0);
                                            fr3Var3.j(z0);
                                        }
                                    }
                                }
                            }
                        }
                    }, fr3Var.a(), bArr);
                    return;
                } else {
                    fr3Var.v = false;
                    return;
                }
            case 17:
                zz3 zz3Var = (zz3) obj3;
                fbd fbdVar = (fbd) obj;
                wz3 wz3Var = ((wz3[]) obj2)[0];
                StringBuilder sb = new StringBuilder();
                sb.append(fbdVar == null ? "🌤" : fbdVar.c);
                sb.append(" ");
                sb.append(fbdVar == null ? gbd.a() ? "24°C" : "72°F" : fbdVar.a());
                CharSequence m = sy3.m(sb.toString(), zz3Var.b.getFontMetricsInt(), false, null, 0);
                TextPaint textPaint = wz3Var.o.b;
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(m, textPaint, bm.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                wz3Var.k = staticLayout;
                wz3Var.l = staticLayout.getLineCount() > 0 ? wz3Var.k.getLineWidth(0) : 0.0f;
                wz3Var.m = wz3Var.k.getLineCount() > 0 ? wz3Var.k.getLineLeft(0) : 0.0f;
                wz3Var.b = bm.O(17.6f) + wz3Var.l;
                wz3Var.c = bm.O(36.0f);
                zz3Var.invalidate();
                zz3Var.requestLayout();
                return;
            case 18:
                j14 j14Var = (j14) obj3;
                boolean[] zArr = (boolean[]) obj2;
                if (((TLRPC.TL_messages_stickerSet) obj) != null || zArr[0]) {
                    return;
                }
                zArr[0] = true;
                bm.g3(new i14(j14Var, 1 == true ? 1 : 0));
                return;
            case 19:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
                z24 z24Var = (z24) obj2;
                TLRPC.TL_emojiList tL_emojiList = (TLRPC.TL_emojiList) obj;
                if (tL_emojiList != null) {
                    linkedHashSet.addAll(tL_emojiList.document_id);
                }
                z24Var.run();
                return;
            case 20:
                m44 m44Var = (m44) obj3;
                n44 n44Var = m44Var.a;
                n54 n54Var = n44Var.G;
                uz6.e0(n54Var.d1).Y(n54Var.X0, n44Var.w, false, new tw2((Object) m44Var, obj2, obj, (byte) 9), hqa.D || znc.h(n54Var.d1).p(), false, true, false, 25);
                return;
            case 21:
                ArrayList arrayList2 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                n44 n44Var2 = ((m44) obj3).a;
                if (ConnectionsManager.getInstance(n44Var2.G.d1).getConnectionState() != 3) {
                    runnable.run();
                    return;
                } else {
                    n44Var2.F(runnable, arrayList2, false);
                    return;
                }
            case 22:
                h54 h54Var = (h54) obj3;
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
                        TLRPC.TL_messages_stickerSet n0 = uz6.e0(h54Var.x.R.d1).n0(uz6.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = n0 != null ? n0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        h54Var.n.add(new g44(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 23:
                ke8 ke8Var = (ke8) obj2;
                Integer num2 = (Integer) obj;
                kj4 kj4Var = ((hj4) obj3).e;
                if (!kj4Var.getUserConfig().p()) {
                    kj4Var.showDialog(new lv8((e) kj4Var, 35, true));
                    return;
                }
                int intValue = num2.intValue();
                kj4Var.F = intValue;
                ke8Var.a(intValue, true);
                aj4 aj4Var = kj4Var.J;
                if (aj4Var != null) {
                    aj4Var.d(!kj4Var.getUserConfig().p() ? -1 : kj4Var.F, true);
                }
                kj4Var.l0(true);
                return;
            case 24:
                mr4 mr4Var = (mr4) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                e eVar2 = (e) obj;
                if (mr4Var.R1 != null || (mr4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready)) {
                    b41 I = j41.b0(eVar2).I(R.raw.folder_in, bm.W2(wi6.a0(null, null, 2131750577, mr4Var.W1)), arrayList4.size() <= 0 ? wi6.G(mr4Var.Y1.size(), "FolderLinkUpdatedSubtitle", new Object[0]) : wi6.G(arrayList4.size(), "FolderLinkUpdatedJoinedSubtitle", new Object[0]));
                    I.j = 5000;
                    I.j();
                    return;
                } else {
                    b41 I2 = j41.b0(eVar2).I(R.raw.contact_check, bm.W2(wi6.a0(null, null, 2131750629, mr4Var.W1)), wi6.G(arrayList4.size(), "FolderLinkAddedSubtitle", new Object[0]));
                    I2.j = 5000;
                    I2.j();
                    return;
                }
            case 25:
                a45 a45Var = (a45) obj3;
                cqc cqcVar = (cqc) obj2;
                Boolean bool3 = (Boolean) obj;
                if (cqcVar != null) {
                    cqcVar.a(bool3);
                }
                if (bool3.booleanValue()) {
                    a45Var.M0 = true;
                }
                a45Var.dismiss();
                return;
            case 26:
                rh7 rh7Var = (rh7) obj2;
                if (((Object[]) obj)[1] == ((r8b) obj3)) {
                    rh7Var.run();
                    return;
                }
                return;
            case 27:
                j95 j95Var = (j95) obj3;
                try {
                    ((cqc) obj2).a((String) obj);
                    j95Var.close();
                    return;
                } catch (Throwable th) {
                    j95Var.close();
                    throw th;
                }
            case 28:
                ((j95) obj3).close();
                ((c7d) obj2).a((String) obj);
                return;
            default:
                ((c) obj3).q.put((TL_wallet.walletTransaction) obj, (cqc) obj2);
                return;
        }
    }
}
