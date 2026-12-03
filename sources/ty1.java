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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ty1 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ty1(c cVar, i65 i65Var, izc izcVar) {
        this.a = (byte) 28;
        this.b = i65Var;
        this.c = izcVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:175:0x03a6, code lost:
    
        if ((r1.intValue() - r2.E) >= 100) goto L162;
     */
    /* JADX WARN: Finally extract failed */
    @Override // pic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        s87 threadMessage;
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
                s87 s87Var = chatActivityEnterView.I3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                ada b3 = ada.b((String) obj2, j, s87Var, threadMessage, null, false, null, null, null, true, 0, 0, null, false);
                bw1 bw1Var = chatActivityEnterView.E3;
                b3.K = bw1Var != null ? bw1Var.X6() : null;
                b3.O = chatActivityEnterView.p7;
                b3.Q = l.longValue();
                b3.R = chatActivityEnterView.getSendMonoForumPeerId();
                b3.T = chatActivityEnterView.getSendMessageSuggestionParams();
                cda.B(chatActivityEnterView.R).q0(b3);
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
                tL_messages_toggleBotInAttachMenu.bot = yg7.s1(i2).o1(l22Var.c.bot_id);
                tL_messages_toggleBotInAttachMenu.enabled = true;
                tL_messages_toggleBotInAttachMenu.write_allowed = true;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_toggleBotInAttachMenu, new xl(w22Var, l22Var, (byte) 18), 66);
                return;
            case 2:
                w22 w22Var2 = (w22) obj3;
                ((bw1) obj2).y5 = (db7) obj;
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
                yg7 yg7Var = (yg7) obj2;
                Long l2 = (Long) obj;
                g32Var.u0 = false;
                TLRPC.User X1 = l2 != null ? yg7Var.X1(l2) : null;
                g32Var.t0 = X1;
                g32Var.v0 = X1 == null;
                if (X1 != null) {
                    g32Var.f0();
                    return;
                }
                return;
            case 5:
                j69 j69Var = (j69) obj2;
                w22 w22Var3 = ((t82) obj3).d;
                k69 f = k69.f(w22Var3.N2);
                long k0 = w22Var3.k0();
                int i3 = f.a;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = new TLRPC.TL_messages_sendQuickReplyMessages();
                tL_messages_sendQuickReplyMessages.peer = yg7.s1(i3).j1(k0);
                tL_messages_sendQuickReplyMessages.shortcut_id = j69Var.a;
                oj7 a0 = oj7.a0(i3);
                a0.a.c(new uu8((Object) f, (Object) a0, (Object) j69Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 8));
                w22Var3.dismiss();
                return;
            case 6:
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str = (String) obj;
                xn9 xn9Var = ((j92) obj3).K;
                if (pageblockmath != null) {
                    pageblockmath.source = str;
                    xn9Var.g3.O(false);
                    return;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str;
                    xn9Var.U1(pageblockmath2);
                    return;
                }
            case 7:
                u92 u92Var = (u92) obj3;
                ml7 ml7Var = u92Var.f;
                ml7Var.u(((TLRPC.WallPaper) obj2).settings.intensity, ((l1d) obj).a);
                ml7Var.v(ml7Var.e());
                View view = u92Var.b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 8:
                gp2 gp2Var = (gp2) obj3;
                gp2Var.getClass();
                gp2Var.a0(((TLRPC.Chat) obj2).id, ((Boolean) obj).booleanValue());
                return;
            case 9:
                gp2 gp2Var2 = (gp2) obj3;
                gp2Var2.getClass();
                gp2Var2.Z((String) obj2, ((Boolean) obj).booleanValue());
                return;
            case 10:
                nq2 nq2Var = (nq2) obj3;
                nq2Var.A0((TLRPC.Chat) obj2, nq2Var.k1, ((Boolean) obj).booleanValue());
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
                ((pic) obj2).a(bool);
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
                rl3Var.showDialog(new nt7(activity, !h2f.a(), new bj3(activity, (byte) 0)));
                return;
            case 14:
                final bq3 bq3Var = (bq3) obj3;
                byte[] bArr = (byte[]) obj2;
                Integer num = (Integer) obj;
                dq3 dq3Var = bq3Var.b;
                if (dq3Var.i || dq3Var.h) {
                    dq3Var.v = false;
                    return;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (num.intValue() > 0 && (dq3Var.F == 0 || num.intValue() - dq3Var.D >= 100)) {
                    dq3Var.F = elapsedRealtime;
                }
                int i4 = dq3Var.z;
                int[] iArr = dq3.M;
                final boolean z2 = i4 >= 0 && i4 < 4 && num.intValue() >= iArr[dq3Var.z];
                final boolean z3 = num.intValue() >= iArr[0] && num.intValue() - dq3Var.D < 100 && num.intValue() - dq3Var.E >= 100;
                if (!dq3Var.u && num.intValue() > 0 && num.intValue() < iArr[0]) {
                    long j2 = dq3Var.F;
                    if (j2 > 0) {
                        if (elapsedRealtime - j2 >= 2000) {
                            break;
                        }
                    }
                }
                z = false;
                dq3Var.D = num.intValue();
                if (z2 || z3 || z) {
                    DictationLid.i(0, new lp3() { // from class: aq3
                        @Override // lp3
                        public final void a(float[] fArr, long j3, int i5) {
                            bq3 bq3Var2 = bq3.this;
                            boolean z4 = z;
                            boolean z5 = z3;
                            boolean z6 = z2;
                            dq3 dq3Var2 = bq3Var2.b;
                            byte b4 = 0;
                            dq3Var2.v = false;
                            if (fArr != null) {
                                dq3Var2.E = i5;
                                dq3Var2.G = fArr;
                                int i6 = 0;
                                while (true) {
                                    int[] iArr2 = dq3.M;
                                    if (i6 >= 4) {
                                        i6 = 4;
                                        break;
                                    } else if (iArr2[i6] > i5) {
                                        break;
                                    } else {
                                        i6++;
                                    }
                                }
                                dq3Var2.z = i6;
                                cn9.s(z4 ? "after a short pause" : (!z5 || z6) ? "at a step" : "after a pause", new StringBuilder("Dictation: tinyasr: tinylid "));
                                dq3 dq3Var3 = bq3Var2.b;
                                if (dq3Var3.i || dq3Var3.h) {
                                    return;
                                }
                                if (DictationAsr.H()) {
                                    dq3Var3.d.d(DictationLid.d, fArr, i5);
                                }
                                float h = DictationLid.h(i5);
                                if (z4) {
                                    h = Math.min(0.6f, h);
                                }
                                mp3 l4 = DictationLid.l(h, fArr);
                                ue4.b("Dictation: tinyasr: tinylid " + i5 + " ms speech in " + j3 + " ms: " + l4 + " (route " + dq3Var3.m + ")");
                                if (l4 == null || !l4.c) {
                                    if (!z4 || dq3Var3.u) {
                                        return;
                                    }
                                    if (l4 == null || !"other".equals(l4.a) || l4.b < 0.6f) {
                                        no3 d0 = l4 != null ? DictationAsr.d0(DictationLid.d, fArr, dq3Var3.m, false) : null;
                                        if (d0 != null && !DictationAsr.B() && ((String) d0.c).indexOf(44) >= 0) {
                                            d0 = new no3((lo3) d0.b, d0.t(), (ArrayList) d0.d, b4);
                                        }
                                        if (d0 == null) {
                                            d0 = dq3Var3.h();
                                        }
                                        if (d0 != null) {
                                            dq3Var3.m(d0.t());
                                            ue4.b("Dictation: tinyasr: starting after short pause with " + d0);
                                            dq3Var3.j(d0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                boolean z7 = dq3Var3.u;
                                if (z7 || z4 || i5 >= 1000) {
                                    String str2 = l4.a;
                                    no3 no3Var = dq3Var3.m;
                                    no3 e0 = z7 ? DictationAsr.e0(str2, no3Var) : DictationAsr.f0(str2, no3Var, false);
                                    if (e0 != null) {
                                        if (dq3Var3.u) {
                                            lo3 lo3Var = (lo3) e0.b;
                                            no3 no3Var2 = dq3Var3.m;
                                            if (lo3Var == ((lo3) no3Var2.b) && ((String) e0.c).equals((String) no3Var2.c)) {
                                                dq3Var3.w = true;
                                                DictationLid.j(l4.a);
                                                dq3Var3.m(l4.a);
                                                return;
                                            }
                                        }
                                        if (!dq3Var3.w || l4.b >= 0.8f) {
                                            dq3Var3.w = true;
                                            DictationLid.j(l4.a);
                                            dq3Var3.m(l4.a);
                                            ue4.b("Dictation: tinyasr: switching to " + e0);
                                            dq3Var3.j(e0);
                                        }
                                    }
                                }
                            }
                        }
                    }, dq3Var.a(), bArr);
                    return;
                } else {
                    dq3Var.v = false;
                    return;
                }
            case 15:
                az3 az3Var = (az3) obj3;
                i3d i3dVar = (i3d) obj;
                xy3 xy3Var = ((xy3[]) obj2)[0];
                StringBuilder sb = new StringBuilder();
                sb.append(i3dVar == null ? "🌤" : i3dVar.c);
                sb.append(" ");
                sb.append(i3dVar == null ? j3d.a() ? "24°C" : "72°F" : i3dVar.a());
                CharSequence m = sx3.m(sb.toString(), az3Var.b.getFontMetricsInt(), false, null, 0);
                TextPaint textPaint = xy3Var.o.b;
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(m, textPaint, ol.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                xy3Var.k = staticLayout;
                xy3Var.l = staticLayout.getLineCount() > 0 ? xy3Var.k.getLineWidth(0) : 0.0f;
                xy3Var.m = xy3Var.k.getLineCount() > 0 ? xy3Var.k.getLineLeft(0) : 0.0f;
                xy3Var.b = ol.O(17.6f) + xy3Var.l;
                xy3Var.c = ol.O(36.0f);
                az3Var.invalidate();
                az3Var.requestLayout();
                return;
            case 16:
                m04 m04Var = (m04) obj3;
                boolean[] zArr = (boolean[]) obj2;
                if (((TLRPC.TL_messages_stickerSet) obj) != null || zArr[0]) {
                    return;
                }
                zArr[0] = true;
                ol.d3(new l04(m04Var, 1 == true ? 1 : 0));
                return;
            case 17:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
                c24 c24Var = (c24) obj2;
                TLRPC.TL_emojiList tL_emojiList = (TLRPC.TL_emojiList) obj;
                if (tL_emojiList != null) {
                    linkedHashSet.addAll(tL_emojiList.document_id);
                }
                c24Var.run();
                return;
            case 18:
                q34 q34Var = (q34) obj3;
                r34 r34Var = q34Var.a;
                r44 r44Var = r34Var.G;
                gw6.d0(r44Var.d1).X(r44Var.X0, r34Var.w, false, new bw2((Object) q34Var, obj2, obj, (byte) 9), lka.D || xgc.h(r44Var.d1).p(), false, true, false, 25);
                return;
            case 19:
                ArrayList arrayList2 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                r34 r34Var2 = ((q34) obj3).a;
                if (ConnectionsManager.getInstance(r34Var2.G.d1).getConnectionState() != 3) {
                    runnable.run();
                    return;
                } else {
                    r34Var2.F(runnable, arrayList2, false);
                    return;
                }
            case 20:
                l44 l44Var = (l44) obj3;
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
                        TLRPC.TL_messages_stickerSet m0 = gw6.d0(l44Var.x.R.d1).m0(gw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = m0 != null ? m0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        l44Var.n.add(new k34(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 21:
                c98 c98Var = (c98) obj2;
                Integer num2 = (Integer) obj;
                gi4 gi4Var = ((di4) obj3).e;
                if (!gi4Var.getUserConfig().p()) {
                    gi4Var.showDialog(new cq8((e) gi4Var, 35, true));
                    return;
                }
                int intValue = num2.intValue();
                gi4Var.F = intValue;
                c98Var.a(intValue, true);
                uh4 uh4Var = gi4Var.J;
                if (uh4Var != null) {
                    uh4Var.d(!gi4Var.getUserConfig().p() ? -1 : gi4Var.F, true);
                }
                gi4Var.l0(true);
                return;
            case 22:
                hq4 hq4Var = (hq4) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                e eVar2 = (e) obj;
                if (hq4Var.R1 != null || (hq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready)) {
                    t31 I = b41.b0(eVar2).I(R.raw.folder_in, ol.T2(of6.a0(null, null, 2131750578, hq4Var.W1)), arrayList4.size() <= 0 ? of6.G(hq4Var.Y1.size(), "FolderLinkUpdatedSubtitle", new Object[0]) : of6.G(arrayList4.size(), "FolderLinkUpdatedJoinedSubtitle", new Object[0]));
                    I.j = 5000;
                    I.j();
                    return;
                } else {
                    t31 I2 = b41.b0(eVar2).I(R.raw.contact_check, ol.T2(of6.a0(null, null, 2131750630, hq4Var.W1)), of6.G(arrayList4.size(), "FolderLinkAddedSubtitle", new Object[0]));
                    I2.j = 5000;
                    I2.j();
                    return;
                }
            case 23:
                g15 g15Var = (g15) obj3;
                pic picVar = (pic) obj2;
                Boolean bool2 = (Boolean) obj;
                if (picVar != null) {
                    picVar.a(bool2);
                }
                if (bool2.booleanValue()) {
                    g15Var.M0 = true;
                }
                g15Var.dismiss();
                return;
            case 24:
                ge7 ge7Var = (ge7) obj2;
                if (((Object[]) obj)[1] == ((s2b) obj3)) {
                    ge7Var.run();
                    return;
                }
                return;
            case 25:
                l65 l65Var = (l65) obj3;
                try {
                    ((pic) obj2).a((String) obj);
                    l65Var.close();
                    return;
                } catch (Throwable th) {
                    l65Var.close();
                    throw th;
                }
            case 26:
                ((l65) obj3).close();
                ((hzc) obj2).a((String) obj);
                return;
            case 27:
                ((c) obj3).q.put((TL_wallet.walletTransaction) obj, (pic) obj2);
                return;
            case 28:
                i65 i65Var = (i65) obj3;
                izc izcVar = (izc) obj2;
                String str2 = (String) obj;
                if (str2 == null) {
                    c.S("prepare disable backup: done!");
                    izcVar.a(i65Var, null);
                    return;
                } else {
                    i65Var.close();
                    c.m("prepare disable backup, failed to save secret phrase to local storage: ".concat(str2));
                    izcVar.a(null, str2);
                    return;
                }
            default:
                c cVar = (c) obj3;
                jzc jzcVar = (jzc) obj2;
                String str3 = (String) obj;
                if (str3 != null) {
                    c.m("disableBackupWithoutUpdatingPhrase: ".concat(str3));
                    jzcVar.a(str3);
                    return;
                } else {
                    c.S("sending disableBackup to server");
                    h68.a(cVar.a, new sb((byte) 6), null, null, null, new np0(cVar, jzcVar, b2), true, true, new f54((ul4) null, (p55) null));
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
