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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uy1 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uy1(c cVar, k65 k65Var, jzc jzcVar) {
        this.a = (byte) 28;
        this.b = k65Var;
        this.c = jzcVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:175:0x03a6, code lost:
    
        if ((r1.intValue() - r2.E) >= 100) goto L162;
     */
    /* JADX WARN: Finally extract failed */
    @Override // qic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        u87 threadMessage;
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
                ChatActivityEnterView chatActivityEnterView = ((vy1) obj3).a;
                long j = chatActivityEnterView.F3;
                u87 u87Var = chatActivityEnterView.I3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                bda b3 = bda.b((String) obj2, j, u87Var, threadMessage, null, false, null, null, null, true, 0, 0, null, false);
                cw1 cw1Var = chatActivityEnterView.E3;
                b3.K = cw1Var != null ? cw1Var.X6() : null;
                b3.O = chatActivityEnterView.p7;
                b3.Q = l.longValue();
                b3.R = chatActivityEnterView.getSendMonoForumPeerId();
                b3.T = chatActivityEnterView.getSendMessageSuggestionParams();
                dda.B(chatActivityEnterView.R).q0(b3);
                chatActivityEnterView.setFieldText("");
                chatActivityEnterView.n0.c();
                ey1 ey1Var = chatActivityEnterView.K0;
                chatActivityEnterView.p7 = 0L;
                ey1Var.setEffect(0L);
                return;
            case 1:
                x22 x22Var = (x22) obj3;
                m22 m22Var = (m22) obj2;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                int i2 = x22Var.N2;
                tL_messages_toggleBotInAttachMenu.bot = ah7.s1(i2).o1(m22Var.c.bot_id);
                tL_messages_toggleBotInAttachMenu.enabled = true;
                tL_messages_toggleBotInAttachMenu.write_allowed = true;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_toggleBotInAttachMenu, new yl(x22Var, m22Var, (byte) 18), 66);
                return;
            case 2:
                x22 x22Var2 = (x22) obj3;
                ((cw1) obj2).y5 = (fb7) obj;
                boolean R0 = x22Var2.R0(true, 0, 0, x22Var2.W1, x22Var2.w0());
                ry1 ry1Var = x22Var2.m1;
                if (ry1Var != null) {
                    ry1Var.f(!R0);
                    x22Var2.m1 = null;
                    return;
                }
                return;
            case 3:
                ((s32) obj3).getWebViewContainer().D((String) obj2, (String) obj, false);
                return;
            case 4:
                h32 h32Var = (h32) obj3;
                ah7 ah7Var = (ah7) obj2;
                Long l2 = (Long) obj;
                h32Var.u0 = false;
                TLRPC.User X1 = l2 != null ? ah7Var.X1(l2) : null;
                h32Var.t0 = X1;
                h32Var.v0 = X1 == null;
                if (X1 != null) {
                    h32Var.f0();
                    return;
                }
                return;
            case 5:
                k69 k69Var = (k69) obj2;
                x22 x22Var3 = ((u82) obj3).d;
                l69 f = l69.f(x22Var3.N2);
                long k0 = x22Var3.k0();
                int i3 = f.a;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = new TLRPC.TL_messages_sendQuickReplyMessages();
                tL_messages_sendQuickReplyMessages.peer = ah7.s1(i3).j1(k0);
                tL_messages_sendQuickReplyMessages.shortcut_id = k69Var.a;
                pj7 a0 = pj7.a0(i3);
                a0.a.b(new uu8((Object) f, (Object) a0, (Object) k69Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 8));
                x22Var3.dismiss();
                return;
            case 6:
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str = (String) obj;
                xn9 xn9Var = ((k92) obj3).K;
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
                v92 v92Var = (v92) obj3;
                nl7 nl7Var = v92Var.f;
                nl7Var.u(((TLRPC.WallPaper) obj2).settings.intensity, ((m1d) obj).a);
                nl7Var.v(nl7Var.e());
                View view = v92Var.b;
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
                py2 py2Var = (py2) obj3;
                e eVar = (e) obj2;
                Long l3 = (Long) obj;
                Bundle bundle = new Bundle();
                if (l3.longValue() >= 0) {
                    bundle.putLong("user_id", l3.longValue());
                } else {
                    bundle.putLong("chat_id", -l3.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle, null));
                py2Var.d();
                return;
            case 12:
                ly2 ly2Var = (ly2) obj3;
                Boolean bool = (Boolean) obj;
                ((qic) obj2).a(bool);
                if (bool.booleanValue()) {
                    ly2Var.a.d();
                    return;
                }
                return;
            case 13:
                sl3 sl3Var = (sl3) obj3;
                Activity activity = (Activity) obj2;
                if (((Boolean) obj).booleanValue()) {
                    return;
                }
                sl3Var.showDialog(new ot7(activity, !h2f.a(), new cj3(activity, (byte) 0)));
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
                                ep9.r(z4 ? "after a short pause" : (!z5 || z6) ? "at a step" : "after a pause", new StringBuilder("Dictation: tinyasr: tinylid "));
                                eq3 eq3Var3 = cq3Var2.b;
                                if (eq3Var3.i || eq3Var3.h) {
                                    return;
                                }
                                if (DictationAsr.I()) {
                                    eq3Var3.d.d(DictationLid.d, fArr, i5);
                                }
                                float h = DictationLid.h(i5);
                                if (z4) {
                                    h = Math.min(0.6f, h);
                                }
                                np3 l4 = DictationLid.l(h, fArr);
                                ve4.b("Dictation: tinyasr: tinylid " + i5 + " ms speech in " + j3 + " ms: " + l4 + " (route " + eq3Var3.m + ")");
                                if (l4 == null || !l4.c) {
                                    if (!z4 || eq3Var3.u) {
                                        return;
                                    }
                                    if (l4 == null || !"other".equals(l4.a) || l4.b < 0.6f) {
                                        oo3 e0 = l4 != null ? DictationAsr.e0(DictationLid.d, fArr, eq3Var3.m, false) : null;
                                        if (e0 != null && !DictationAsr.B() && ((String) e0.c).indexOf(44) >= 0) {
                                            e0 = new oo3((mo3) e0.b, e0.t(), (ArrayList) e0.d, b4);
                                        }
                                        if (e0 == null) {
                                            e0 = eq3Var3.h();
                                        }
                                        if (e0 != null) {
                                            eq3Var3.m(e0.t());
                                            ve4.b("Dictation: tinyasr: starting after short pause with " + e0);
                                            eq3Var3.j(e0);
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
                                    oo3 f0 = z7 ? DictationAsr.f0(str2, oo3Var) : DictationAsr.g0(str2, oo3Var, false);
                                    if (f0 != null) {
                                        if (eq3Var3.u) {
                                            mo3 mo3Var = (mo3) f0.b;
                                            oo3 oo3Var2 = eq3Var3.m;
                                            if (mo3Var == ((mo3) oo3Var2.b) && ((String) f0.c).equals((String) oo3Var2.c)) {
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
                                            ve4.b("Dictation: tinyasr: switching to " + f0);
                                            eq3Var3.j(f0);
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
                bz3 bz3Var = (bz3) obj3;
                j3d j3dVar = (j3d) obj;
                yy3 yy3Var = ((yy3[]) obj2)[0];
                StringBuilder sb = new StringBuilder();
                sb.append(j3dVar == null ? "🌤" : j3dVar.c);
                sb.append(" ");
                sb.append(j3dVar == null ? k3d.a() ? "24°C" : "72°F" : j3dVar.a());
                CharSequence m = tx3.m(sb.toString(), bz3Var.b.getFontMetricsInt(), false, null, 0);
                TextPaint textPaint = yy3Var.o.b;
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(m, textPaint, pl.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                yy3Var.k = staticLayout;
                yy3Var.l = staticLayout.getLineCount() > 0 ? yy3Var.k.getLineWidth(0) : 0.0f;
                yy3Var.m = yy3Var.k.getLineCount() > 0 ? yy3Var.k.getLineLeft(0) : 0.0f;
                yy3Var.b = pl.O(17.6f) + yy3Var.l;
                yy3Var.c = pl.O(36.0f);
                bz3Var.invalidate();
                bz3Var.requestLayout();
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
                iw6.d0(s44Var.d1).X(s44Var.X0, s34Var.w, false, new cw2((Object) r34Var, obj2, obj, (byte) 9), mka.D || ygc.h(s44Var.d1).p(), false, true, false, 25);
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
                        TLRPC.TL_messages_stickerSet m0 = iw6.d0(m44Var.x.R.d1).m0(iw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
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
                d98 d98Var = (d98) obj2;
                Integer num2 = (Integer) obj;
                hi4 hi4Var = ((ei4) obj3).e;
                if (!hi4Var.getUserConfig().p()) {
                    hi4Var.showDialog(new dq8((e) hi4Var, 35, true));
                    return;
                }
                int intValue = num2.intValue();
                hi4Var.F = intValue;
                d98Var.a(intValue, true);
                vh4 vh4Var = hi4Var.J;
                if (vh4Var != null) {
                    vh4Var.d(!hi4Var.getUserConfig().p() ? -1 : hi4Var.F, true);
                }
                hi4Var.l0(true);
                return;
            case 22:
                jq4 jq4Var = (jq4) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                e eVar2 = (e) obj;
                if (jq4Var.R1 != null || (jq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready)) {
                    u31 I = c41.b0(eVar2).I(R.raw.folder_in, pl.U2(qf6.a0(null, null, 2131750578, jq4Var.W1)), arrayList4.size() <= 0 ? qf6.G(jq4Var.Y1.size(), "FolderLinkUpdatedSubtitle", new Object[0]) : qf6.G(arrayList4.size(), "FolderLinkUpdatedJoinedSubtitle", new Object[0]));
                    I.j = 5000;
                    I.j();
                    return;
                } else {
                    u31 I2 = c41.b0(eVar2).I(R.raw.contact_check, pl.U2(qf6.a0(null, null, 2131750630, jq4Var.W1)), qf6.G(arrayList4.size(), "FolderLinkAddedSubtitle", new Object[0]));
                    I2.j = 5000;
                    I2.j();
                    return;
                }
            case 23:
                i15 i15Var = (i15) obj3;
                qic qicVar = (qic) obj2;
                Boolean bool2 = (Boolean) obj;
                if (qicVar != null) {
                    qicVar.a(bool2);
                }
                if (bool2.booleanValue()) {
                    i15Var.M0 = true;
                }
                i15Var.dismiss();
                return;
            case 24:
                ce7 ce7Var = (ce7) obj2;
                if (((Object[]) obj)[1] == ((t2b) obj3)) {
                    ce7Var.run();
                    return;
                }
                return;
            case 25:
                n65 n65Var = (n65) obj3;
                try {
                    ((qic) obj2).a((String) obj);
                    n65Var.close();
                    return;
                } catch (Throwable th) {
                    n65Var.close();
                    throw th;
                }
            case 26:
                ((n65) obj3).close();
                ((izc) obj2).a((String) obj);
                return;
            case 27:
                ((c) obj3).q.put((TL_wallet.walletTransaction) obj, (qic) obj2);
                return;
            case 28:
                k65 k65Var = (k65) obj3;
                jzc jzcVar = (jzc) obj2;
                String str2 = (String) obj;
                if (str2 == null) {
                    c.S("prepare disable backup: done!");
                    jzcVar.a(k65Var, null);
                    return;
                } else {
                    k65Var.close();
                    c.m("prepare disable backup, failed to save secret phrase to local storage: ".concat(str2));
                    jzcVar.a(null, str2);
                    return;
                }
            default:
                c cVar = (c) obj3;
                kzc kzcVar = (kzc) obj2;
                String str3 = (String) obj;
                if (str3 != null) {
                    c.m("disableBackupWithoutUpdatingPhrase: ".concat(str3));
                    kzcVar.a(str3);
                    return;
                } else {
                    c.S("sending disableBackup to server");
                    i68.a(cVar.a, new sb((byte) 6), null, null, null, new op0(cVar, kzcVar, b2), true, true, new g54((vl4) null, (r55) null));
                    return;
                }
        }
    }

    public /* synthetic */ uy1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
