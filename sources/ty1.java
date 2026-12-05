// default package

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ty1 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ty1(c cVar, s65 s65Var, y0d y0dVar) {
        this.a = (byte) 28;
        this.b = s65Var;
        this.c = y0dVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:175:0x03a6, code lost:
    
        if ((r1.intValue() - r2.E) >= 100) goto L162;
     */
    /* JADX WARN: Finally extract failed */
    @Override // fkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        e97 threadMessage;
        ArrayList<TLRPC.Document> arrayList;
        byte b = this.a;
        byte b2 = 3;
        int i = 0;
        final boolean z = true;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                ChatActivityEnterView chatActivityEnterView = ((uy1) obj3).a;
                long j = chatActivityEnterView.F3;
                e97 e97Var = chatActivityEnterView.I3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                iea b3 = iea.b((String) obj2, j, e97Var, threadMessage, null, false, null, null, null, true, 0, 0, null, false);
                bw1 bw1Var = chatActivityEnterView.E3;
                b3.K = bw1Var != null ? bw1Var.X6() : null;
                b3.O = chatActivityEnterView.p7;
                b3.Q = l.longValue();
                b3.R = chatActivityEnterView.getSendMonoForumPeerId();
                b3.T = chatActivityEnterView.getSendMessageSuggestionParams();
                kea.B(chatActivityEnterView.R).q0(b3);
                chatActivityEnterView.setFieldText("");
                chatActivityEnterView.n0.c();
                dy1 dy1Var = chatActivityEnterView.K0;
                chatActivityEnterView.p7 = 0L;
                dy1Var.setEffect(0L);
                return;
            case 1:
                w22 w22Var = (w22) obj3;
                l22 l22Var = (l22) obj2;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                int i2 = w22Var.N2;
                tL_messages_toggleBotInAttachMenu.bot = kh7.s1(i2).o1(l22Var.c.bot_id);
                tL_messages_toggleBotInAttachMenu.enabled = true;
                tL_messages_toggleBotInAttachMenu.write_allowed = true;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_toggleBotInAttachMenu, new yl(w22Var, l22Var, (byte) 18), 66);
                return;
            case 2:
                w22 w22Var2 = (w22) obj3;
                ((bw1) obj2).y5 = (qb7) obj;
                boolean R0 = w22Var2.R0(true, 0, 0, w22Var2.W1, w22Var2.w0());
                qy1 qy1Var = w22Var2.m1;
                if (qy1Var != null) {
                    qy1Var.f(!R0);
                    w22Var2.m1 = null;
                    return;
                }
                return;
            case 3:
                ((r32) obj3).getWebViewContainer().D((String) obj2, (String) obj, false);
                return;
            case 4:
                g32 g32Var = (g32) obj3;
                kh7 kh7Var = (kh7) obj2;
                Long l2 = (Long) obj;
                g32Var.u0 = false;
                TLRPC.User X1 = l2 != null ? kh7Var.X1(l2) : null;
                g32Var.t0 = X1;
                g32Var.v0 = X1 == null;
                if (X1 != null) {
                    g32Var.f0();
                    return;
                }
                return;
            case 5:
                t79 t79Var = (t79) obj2;
                w22 w22Var3 = ((t82) obj3).d;
                u79 f = u79.f(w22Var3.N2);
                long k0 = w22Var3.k0();
                int i3 = f.a;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = new TLRPC.TL_messages_sendQuickReplyMessages();
                tL_messages_sendQuickReplyMessages.peer = kh7.s1(i3).j1(k0);
                tL_messages_sendQuickReplyMessages.shortcut_id = t79Var.a;
                ak7 a0 = ak7.a0(i3);
                a0.a.b(new bw8((Object) f, (Object) a0, (Object) t79Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 8));
                w22Var3.dismiss();
                return;
            case 6:
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str = (String) obj;
                dp9 dp9Var = ((j92) obj3).K;
                if (pageblockmath != null) {
                    pageblockmath.source = str;
                    dp9Var.g3.O(false);
                    return;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str;
                    dp9Var.T1(pageblockmath2);
                    return;
                }
            case 7:
                u92 u92Var = (u92) obj3;
                yl7 yl7Var = u92Var.f;
                yl7Var.u(((TLRPC.WallPaper) obj2).settings.intensity, ((c3d) obj).a);
                yl7Var.v(yl7Var.e());
                View view = u92Var.b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 8:
                hp2 hp2Var = (hp2) obj3;
                hp2Var.getClass();
                hp2Var.a0(((TLRPC.Chat) obj2).id, ((Boolean) obj).booleanValue());
                return;
            case 9:
                hp2 hp2Var2 = (hp2) obj3;
                hp2Var2.getClass();
                hp2Var2.Z((String) obj2, ((Boolean) obj).booleanValue());
                return;
            case 10:
                oq2 oq2Var = (oq2) obj3;
                oq2Var.A0((TLRPC.Chat) obj2, oq2Var.k1, ((Boolean) obj).booleanValue());
                return;
            case 11:
                oy2 oy2Var = (oy2) obj3;
                e eVar = (e) obj2;
                Long l3 = (Long) obj;
                Bundle bundle = new Bundle();
                if (l3.longValue() >= 0) {
                    bundle.putLong("user_id", l3.longValue());
                } else {
                    bundle.putLong("chat_id", -l3.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle, null));
                oy2Var.d();
                return;
            case 12:
                ky2 ky2Var = (ky2) obj3;
                Boolean bool = (Boolean) obj;
                ((fkc) obj2).a(bool);
                if (bool.booleanValue()) {
                    ky2Var.a.d();
                    return;
                }
                return;
            case 13:
                rl3 rl3Var = (rl3) obj3;
                Activity activity = (Activity) obj2;
                if (((Boolean) obj).booleanValue()) {
                    return;
                }
                rl3Var.showDialog(new av7(activity, !d4f.a(), new bj3(activity, (byte) 0)));
                return;
            case 14:
                final cq3 cq3Var = (cq3) obj3;
                byte[] bArr = (byte[]) obj2;
                Integer num = (Integer) obj;
                eq3 eq3Var = cq3Var.b;
                if (eq3Var.i || eq3Var.h) {
                    eq3Var.v = false;
                    return;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (num.intValue() > 0 && (eq3Var.F == 0 || num.intValue() - eq3Var.D >= 100)) {
                    eq3Var.F = elapsedRealtime;
                }
                int i4 = eq3Var.z;
                int[] iArr = eq3.M;
                final boolean z2 = i4 >= 0 && i4 < 4 && num.intValue() >= iArr[eq3Var.z];
                final boolean z3 = num.intValue() >= iArr[0] && num.intValue() - eq3Var.D < 100 && num.intValue() - eq3Var.E >= 100;
                if (!eq3Var.u && num.intValue() > 0 && num.intValue() < iArr[0]) {
                    long j2 = eq3Var.F;
                    if (j2 > 0) {
                        if (elapsedRealtime - j2 >= 2000) {
                            break;
                        }
                    }
                }
                z = false;
                eq3Var.D = num.intValue();
                if (z2 || z3 || z) {
                    DictationLid.i(0, new mp3() { // from class: bq3
                        @Override // mp3
                        public final void a(float[] fArr, long j3, int i5) {
                            cq3 cq3Var2 = cq3.this;
                            boolean z4 = z;
                            boolean z5 = z3;
                            boolean z6 = z2;
                            eq3 eq3Var2 = cq3Var2.b;
                            byte b4 = 0;
                            eq3Var2.v = false;
                            if (fArr != null) {
                                eq3Var2.E = i5;
                                eq3Var2.G = fArr;
                                int i6 = 0;
                                while (true) {
                                    int[] iArr2 = eq3.M;
                                    if (i6 >= 4) {
                                        i6 = 4;
                                        break;
                                    } else if (iArr2[i6] > i5) {
                                        break;
                                    } else {
                                        i6++;
                                    }
                                }
                                eq3Var2.z = i6;
                                io9.r(z4 ? "after a short pause" : (!z5 || z6) ? "at a step" : "after a pause", new StringBuilder("Dictation: tinyasr: tinylid "));
                                eq3 eq3Var3 = cq3Var2.b;
                                if (eq3Var3.i || eq3Var3.h) {
                                    return;
                                }
                                if (DictationAsr.L()) {
                                    eq3Var3.d.d(DictationLid.d, fArr, i5);
                                }
                                float h = DictationLid.h(i5);
                                if (z4) {
                                    h = Math.min(0.6f, h);
                                }
                                np3 l4 = DictationLid.l(h, fArr);
                                ef4.b("Dictation: tinyasr: tinylid " + i5 + " ms speech in " + j3 + " ms: " + l4 + " (route " + eq3Var3.m + ")");
                                if (l4 == null || !l4.c) {
                                    if (!z4 || eq3Var3.u) {
                                        return;
                                    }
                                    if (l4 == null || !"other".equals(l4.a) || l4.b < 0.6f) {
                                        oo3 i0 = l4 != null ? DictationAsr.i0(DictationLid.d, fArr, eq3Var3.m, false) : null;
                                        if (i0 != null && !DictationAsr.D() && ((String) i0.c).indexOf(44) >= 0) {
                                            i0 = new oo3((mo3) i0.b, i0.t(), (ArrayList) i0.d, b4);
                                        }
                                        if (i0 == null) {
                                            i0 = eq3Var3.h();
                                        }
                                        if (i0 != null) {
                                            eq3Var3.m(i0.t());
                                            ef4.b("Dictation: tinyasr: starting after short pause with " + i0);
                                            eq3Var3.j(i0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                boolean z7 = eq3Var3.u;
                                if (z7 || z4 || i5 >= 1000) {
                                    String str2 = l4.a;
                                    oo3 oo3Var = eq3Var3.m;
                                    oo3 j0 = z7 ? DictationAsr.j0(str2, oo3Var) : DictationAsr.k0(str2, oo3Var, false);
                                    if (j0 != null) {
                                        if (eq3Var3.u) {
                                            mo3 mo3Var = (mo3) j0.b;
                                            oo3 oo3Var2 = eq3Var3.m;
                                            if (mo3Var == ((mo3) oo3Var2.b) && ((String) j0.c).equals((String) oo3Var2.c)) {
                                                eq3Var3.w = true;
                                                DictationLid.j(l4.a);
                                                eq3Var3.m(l4.a);
                                                return;
                                            }
                                        }
                                        if (!eq3Var3.w || l4.b >= 0.8f) {
                                            eq3Var3.w = true;
                                            DictationLid.j(l4.a);
                                            eq3Var3.m(l4.a);
                                            ef4.b("Dictation: tinyasr: switching to " + j0);
                                            eq3Var3.j(j0);
                                        }
                                    }
                                }
                            }
                        }
                    }, eq3Var.a(), bArr);
                    return;
                } else {
                    eq3Var.v = false;
                    return;
                }
            case 15:
                cz3 cz3Var = (cz3) obj3;
                y4d y4dVar = (y4d) obj;
                zy3 zy3Var = ((zy3[]) obj2)[0];
                StringBuilder sb = new StringBuilder();
                sb.append(y4dVar == null ? "🌤" : y4dVar.c);
                sb.append(" ");
                sb.append(y4dVar == null ? z4d.a() ? "24°C" : "72°F" : y4dVar.a());
                CharSequence m = ux3.m(sb.toString(), cz3Var.b.getFontMetricsInt(), false, null, 0);
                TextPaint textPaint = zy3Var.o.b;
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(m, textPaint, pl.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                zy3Var.k = staticLayout;
                zy3Var.l = staticLayout.getLineCount() > 0 ? zy3Var.k.getLineWidth(0) : 0.0f;
                zy3Var.m = zy3Var.k.getLineCount() > 0 ? zy3Var.k.getLineLeft(0) : 0.0f;
                zy3Var.b = pl.O(17.6f) + zy3Var.l;
                zy3Var.c = pl.O(36.0f);
                cz3Var.invalidate();
                cz3Var.requestLayout();
                return;
            case 16:
                n04 n04Var = (n04) obj3;
                boolean[] zArr = (boolean[]) obj2;
                if (((TLRPC.TL_messages_stickerSet) obj) != null || zArr[0]) {
                    return;
                }
                zArr[0] = true;
                pl.e3(new m04(n04Var, 1 == true ? 1 : 0));
                return;
            case 17:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
                d24 d24Var = (d24) obj2;
                TLRPC.TL_emojiList tL_emojiList = (TLRPC.TL_emojiList) obj;
                if (tL_emojiList != null) {
                    linkedHashSet.addAll(tL_emojiList.document_id);
                }
                d24Var.run();
                return;
            case 18:
                r34 r34Var = (r34) obj3;
                s34 s34Var = r34Var.a;
                s44 s44Var = s34Var.G;
                sw6.d0(s44Var.d1).X(s44Var.X0, s34Var.w, false, new bw2((Object) r34Var, obj2, obj, (byte) 9), tla.D || nic.h(s44Var.d1).p(), false, true, false, 25);
                return;
            case 19:
                ArrayList arrayList2 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                s34 s34Var2 = ((r34) obj3).a;
                if (ConnectionsManager.getInstance(s34Var2.G.d1).getConnectionState() != 3) {
                    runnable.run();
                    return;
                } else {
                    s34Var2.F(runnable, arrayList2, false);
                    return;
                }
            case 20:
                m44 m44Var = (m44) obj3;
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
                        TLRPC.TL_messages_stickerSet m0 = sw6.d0(m44Var.x.R.d1).m0(sw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = m0 != null ? m0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        m44Var.n.add(new l34(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 21:
                la8 la8Var = (la8) obj2;
                Integer num2 = (Integer) obj;
                ri4 ri4Var = ((oi4) obj3).e;
                if (!ri4Var.getUserConfig().p()) {
                    ri4Var.showDialog(new mr8((e) ri4Var, 35, true));
                    return;
                }
                int intValue = num2.intValue();
                ri4Var.F = intValue;
                la8Var.a(intValue, true);
                gi4 gi4Var = ri4Var.J;
                if (gi4Var != null) {
                    gi4Var.d(!ri4Var.getUserConfig().p() ? -1 : ri4Var.F, true);
                }
                ri4Var.l0(true);
                return;
            case 22:
                rq4 rq4Var = (rq4) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                e eVar2 = (e) obj;
                if (rq4Var.R1 != null || (rq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready)) {
                    u31 I = c41.b0(eVar2).I(R.raw.folder_in, pl.U2(ag6.a0(null, null, 2131750578, rq4Var.W1)), arrayList4.size() <= 0 ? ag6.G(rq4Var.Y1.size(), "FolderLinkUpdatedSubtitle", new Object[0]) : ag6.G(arrayList4.size(), "FolderLinkUpdatedJoinedSubtitle", new Object[0]));
                    I.j = 5000;
                    I.j();
                    return;
                } else {
                    u31 I2 = c41.b0(eVar2).I(R.raw.contact_check, pl.U2(ag6.a0(null, null, 2131750630, rq4Var.W1)), ag6.G(arrayList4.size(), "FolderLinkAddedSubtitle", new Object[0]));
                    I2.j = 5000;
                    I2.j();
                    return;
                }
            case 23:
                q15 q15Var = (q15) obj3;
                fkc fkcVar = (fkc) obj2;
                Boolean bool2 = (Boolean) obj;
                if (fkcVar != null) {
                    fkcVar.a(bool2);
                }
                if (bool2.booleanValue()) {
                    q15Var.M0 = true;
                }
                q15Var.dismiss();
                return;
            case 24:
                me7 me7Var = (me7) obj2;
                if (((Object[]) obj)[1] == ((f4b) obj3)) {
                    me7Var.run();
                    return;
                }
                return;
            case 25:
                v65 v65Var = (v65) obj3;
                try {
                    ((fkc) obj2).a((String) obj);
                    v65Var.close();
                    return;
                } catch (Throwable th) {
                    v65Var.close();
                    throw th;
                }
            case 26:
                ((v65) obj3).close();
                ((x0d) obj2).a((String) obj);
                return;
            case 27:
                ((c) obj3).q.put((TL_wallet.walletTransaction) obj, (fkc) obj2);
                return;
            case 28:
                s65 s65Var = (s65) obj3;
                y0d y0dVar = (y0d) obj2;
                String str2 = (String) obj;
                if (str2 == null) {
                    c.S("prepare disable backup: done!");
                    y0dVar.a(s65Var, null);
                    return;
                } else {
                    s65Var.close();
                    c.m("prepare disable backup, failed to save secret phrase to local storage: ".concat(str2));
                    y0dVar.a(null, str2);
                    return;
                }
            default:
                c cVar = (c) obj3;
                z0d z0dVar = (z0d) obj2;
                String str3 = (String) obj;
                if (str3 != null) {
                    c.m("disableBackupWithoutUpdatingPhrase: ".concat(str3));
                    z0dVar.a(str3);
                    return;
                } else {
                    c.S("sending disableBackup to server");
                    r78.a(cVar.a, new sb((byte) 6), null, null, null, new op0(cVar, z0dVar, b2), true, true, new g54((qk4) null, (z55) null));
                    return;
                }
        }
    }

    public /* synthetic */ ty1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
