// default package

import android.app.Activity;
import android.os.Bundle;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ux1 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ux1(c cVar, w35 w35Var, yvc yvcVar) {
        this.a = (byte) 28;
        this.b = w35Var;
        this.c = yvcVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // gfc
    public final void a(Object obj) {
        y57 threadMessage;
        ArrayList<TLRPC.Document> arrayList;
        byte b = this.a;
        byte b2 = 3;
        int i = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                ChatActivityEnterView chatActivityEnterView = ((vx1) obj3).a;
                long j = chatActivityEnterView.F3;
                y57 y57Var = chatActivityEnterView.I3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                caa b3 = caa.b((String) obj2, j, y57Var, threadMessage, null, false, null, null, null, true, 0, 0, null, false);
                cv1 cv1Var = chatActivityEnterView.E3;
                b3.K = cv1Var != null ? cv1Var.W6() : null;
                b3.O = chatActivityEnterView.o7;
                b3.Q = l.longValue();
                b3.R = chatActivityEnterView.getSendMonoForumPeerId();
                b3.T = chatActivityEnterView.getSendMessageSuggestionParams();
                eaa.B(chatActivityEnterView.R).q0(b3);
                chatActivityEnterView.setFieldText("");
                chatActivityEnterView.n0.c();
                ex1 ex1Var = chatActivityEnterView.K0;
                chatActivityEnterView.o7 = 0L;
                ex1Var.setEffect(0L);
                return;
            case 1:
                s12 s12Var = (s12) obj3;
                l12 l12Var = (l12) obj2;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                int i2 = s12Var.G3;
                tL_messages_toggleBotInAttachMenu.bot = ce7.s1(i2).o1(l12Var.c.bot_id);
                tL_messages_toggleBotInAttachMenu.enabled = true;
                tL_messages_toggleBotInAttachMenu.write_allowed = true;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_toggleBotInAttachMenu, new pl(s12Var, l12Var, (byte) 18), 66);
                return;
            case 2:
                s12 s12Var2 = (s12) obj3;
                ((cv1) obj2).y5 = (i87) obj;
                boolean q1 = s12Var2.q1(true, 0, 0, s12Var2.K2, s12Var2.b1());
                rx1 rx1Var = s12Var2.b2;
                if (rx1Var != null) {
                    rx1Var.f(!q1);
                    s12Var2.b2 = null;
                    return;
                }
                return;
            case 3:
                ((o22) obj3).getWebViewContainer().D((String) obj2, (String) obj, false);
                return;
            case 4:
                c22 c22Var = (c22) obj3;
                ce7 ce7Var = (ce7) obj2;
                Long l2 = (Long) obj;
                c22Var.j0 = false;
                TLRPC.User X1 = l2 != null ? ce7Var.X1(l2) : null;
                c22Var.i0 = X1;
                c22Var.k0 = X1 == null;
                if (X1 != null) {
                    c22Var.R();
                    return;
                }
                return;
            case 5:
                i39 i39Var = (i39) obj2;
                j39 f = j39.f(pdc.t0);
                s12 s12Var3 = ((l72) obj3).b;
                long W0 = s12Var3.W0();
                int i3 = f.a;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = new TLRPC.TL_messages_sendQuickReplyMessages();
                tL_messages_sendQuickReplyMessages.peer = ce7.s1(i3).j1(W0);
                tL_messages_sendQuickReplyMessages.shortcut_id = i39Var.a;
                rg7 a0 = rg7.a0(i3);
                a0.a.c(new rr8((Object) f, (Object) a0, (Object) i39Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 8));
                s12Var3.dismiss();
                return;
            case 6:
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str = (String) obj;
                xk9 xk9Var = ((b82) obj3).r;
                if (pageblockmath != null) {
                    pageblockmath.source = str;
                    xk9Var.g3.O(false);
                    return;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str;
                    xk9Var.Q1(pageblockmath2);
                    return;
                }
            case 7:
                m82 m82Var = (m82) obj3;
                pi7 pi7Var = m82Var.f;
                pi7Var.r(((TLRPC.WallPaper) obj2).settings.intensity, ((vxc) obj).a);
                pi7Var.s(pi7Var.f());
                View view = m82Var.b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 8:
                zn2 zn2Var = (zn2) obj3;
                zn2Var.getClass();
                zn2Var.Y(((TLRPC.Chat) obj2).id, ((Boolean) obj).booleanValue());
                return;
            case 9:
                zn2 zn2Var2 = (zn2) obj3;
                zn2Var2.getClass();
                zn2Var2.X((String) obj2, ((Boolean) obj).booleanValue());
                return;
            case 10:
                gp2 gp2Var = (gp2) obj3;
                gp2Var.G0((TLRPC.Chat) obj2, gp2Var.o1, ((Boolean) obj).booleanValue());
                return;
            case 11:
                ax2 ax2Var = (ax2) obj3;
                e eVar = (e) obj2;
                Long l3 = (Long) obj;
                Bundle bundle = new Bundle();
                if (l3.longValue() >= 0) {
                    bundle.putLong("user_id", l3.longValue());
                } else {
                    bundle.putLong("chat_id", -l3.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle, null));
                ax2Var.d();
                return;
            case 12:
                ww2 ww2Var = (ww2) obj3;
                Boolean bool = (Boolean) obj;
                ((gfc) obj2).a(bool);
                if (bool.booleanValue()) {
                    ww2Var.a.d();
                    return;
                }
                return;
            case 13:
                dk3 dk3Var = (dk3) obj3;
                Activity activity = (Activity) obj2;
                if (((Boolean) obj).booleanValue()) {
                    return;
                }
                dk3Var.showDialog(new nq7(activity, !kye.a(), new mh3(activity, (byte) 0)));
                return;
            case 14:
                final ko3 ko3Var = (ko3) obj3;
                byte[] bArr = (byte[]) obj2;
                Integer num = (Integer) obj;
                mo3 mo3Var = ko3Var.b;
                if (mo3Var.h || mo3Var.g) {
                    mo3Var.r = false;
                    return;
                }
                int i4 = mo3Var.v;
                int[] iArr = mo3.F;
                final boolean z = i4 >= 0 && i4 < 4 && num.intValue() >= iArr[mo3Var.v];
                final boolean z2 = num.intValue() >= iArr[0] && num.intValue() - mo3Var.y < 100 && num.intValue() - mo3Var.z >= 100;
                mo3Var.y = num.intValue();
                if (z || z2) {
                    DictationLid.i(0, new vn3() { // from class: jo3
                        @Override // vn3
                        public final void a(float[] fArr, long j2, int i5) {
                            ko3 ko3Var2 = ko3.this;
                            boolean z3 = z2;
                            boolean z4 = z;
                            mo3 mo3Var2 = ko3Var2.b;
                            byte b4 = 0;
                            mo3Var2.r = false;
                            if (fArr != null) {
                                mo3Var2.z = i5;
                                int i6 = 0;
                                while (true) {
                                    int[] iArr2 = mo3.F;
                                    if (i6 >= 4) {
                                        i6 = 4;
                                        break;
                                    } else if (iArr2[i6] > i5) {
                                        break;
                                    } else {
                                        i6++;
                                    }
                                }
                                mo3Var2.v = i6;
                                ks2.x(new StringBuilder("tinyasr: tinylid "), (!z3 || z4) ? "at a step" : "after a pause", "Dictation");
                                if (mo3Var2.h || mo3Var2.g) {
                                    return;
                                }
                                if (DictationAsr.E()) {
                                    mo3Var2.c.d(DictationLid.d, fArr, i5);
                                }
                                wn3 l4 = DictationLid.l(DictationLid.h(i5), fArr);
                                Log.d("Dictation", "tinyasr: tinylid " + i5 + " ms speech in " + j2 + " ms: " + l4 + " (route " + mo3Var2.l + ")");
                                if (l4 != null) {
                                    String str2 = l4.a;
                                    if (l4.c) {
                                        zm3 zm3Var = mo3Var2.l;
                                        xm3 M = DictationAsr.M(str2, zm3Var, false, false);
                                        zm3 zm3Var2 = M == null ? null : new zm3(M, str2, (ArrayList) zm3Var.d, b4);
                                        if (zm3Var2 != null) {
                                            xm3 xm3Var = (xm3) zm3Var2.b;
                                            zm3 zm3Var3 = mo3Var2.l;
                                            if (xm3Var == ((xm3) zm3Var3.b) && ((String) zm3Var2.c).equals((String) zm3Var3.c)) {
                                                mo3Var2.s = true;
                                                DictationLid.j(str2);
                                                mo3Var2.k(str2);
                                            } else if (!mo3Var2.s || l4.b >= 0.8f) {
                                                mo3Var2.s = true;
                                                DictationLid.j(str2);
                                                mo3Var2.k(str2);
                                                Log.d("Dictation", "tinyasr: switching to " + zm3Var2);
                                                mo3Var2.i(zm3Var2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }, mo3Var.a(), bArr);
                    return;
                } else {
                    mo3Var.r = false;
                    return;
                }
            case 15:
                gx3 gx3Var = (gx3) obj3;
                qzc qzcVar = (qzc) obj;
                dx3 dx3Var = ((dx3[]) obj2)[0];
                StringBuilder sb = new StringBuilder();
                sb.append(qzcVar == null ? "🌤" : qzcVar.c);
                sb.append(" ");
                sb.append(qzcVar == null ? rzc.a() ? "24°C" : "72°F" : qzcVar.a());
                CharSequence m = yv3.m(sb.toString(), gx3Var.b.getFontMetricsInt(), false, null, 0);
                TextPaint textPaint = dx3Var.o.b;
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(m, textPaint, gl.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                dx3Var.k = staticLayout;
                dx3Var.l = staticLayout.getLineCount() > 0 ? dx3Var.k.getLineWidth(0) : 0.0f;
                dx3Var.m = dx3Var.k.getLineCount() > 0 ? dx3Var.k.getLineLeft(0) : 0.0f;
                dx3Var.b = gl.O(17.6f) + dx3Var.l;
                dx3Var.c = gl.O(36.0f);
                gx3Var.invalidate();
                gx3Var.requestLayout();
                return;
            case 16:
                sy3 sy3Var = (sy3) obj3;
                boolean[] zArr = (boolean[]) obj2;
                if (((TLRPC.TL_messages_stickerSet) obj) != null || zArr[0]) {
                    return;
                }
                zArr[0] = true;
                gl.d3(new ry3(sy3Var, 1 == true ? 1 : 0));
                return;
            case 17:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
                ey3 ey3Var = (ey3) obj2;
                TLRPC.TL_emojiList tL_emojiList = (TLRPC.TL_emojiList) obj;
                if (tL_emojiList != null) {
                    linkedHashSet.addAll(tL_emojiList.document_id);
                }
                ey3Var.run();
                return;
            case 18:
                w14 w14Var = (w14) obj3;
                x14 x14Var = w14Var.a;
                x24 x24Var = x14Var.G;
                ot6.d0(x24Var.d1).X(x24Var.X0, x14Var.w, false, new ou2((Object) w14Var, obj2, obj, (byte) 9), kha.E || pdc.h(x24Var.d1).p(), false, true, false, 25);
                return;
            case 19:
                ArrayList arrayList2 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                x14 x14Var2 = ((w14) obj3).a;
                if (ConnectionsManager.getInstance(x14Var2.G.d1).getConnectionState() != 3) {
                    runnable.run();
                    return;
                } else {
                    x14Var2.F(runnable, arrayList2, false);
                    return;
                }
            case 20:
                r24 r24Var = (r24) obj3;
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
                        TLRPC.TL_messages_stickerSet m0 = ot6.d0(r24Var.x.R.d1).m0(ot6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = m0 != null ? m0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        r24Var.n.add(new q14(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 21:
                c68 c68Var = (c68) obj2;
                Integer num2 = (Integer) obj;
                kg4 kg4Var = ((hg4) obj3).e;
                if (!kg4Var.getUserConfig().p()) {
                    kg4Var.showDialog(new an8((e) kg4Var, 35, true));
                    return;
                }
                int intValue = num2.intValue();
                kg4Var.F = intValue;
                c68Var.a(intValue, true);
                zf4 zf4Var = kg4Var.J;
                if (zf4Var != null) {
                    zf4Var.d(!kg4Var.getUserConfig().p() ? -1 : kg4Var.F, true);
                }
                kg4Var.j0(true);
                return;
            case 22:
                no4 no4Var = (no4) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                e eVar2 = (e) obj;
                if (no4Var.V1 != null || (no4Var.U1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready)) {
                    w21 I = e31.b0(eVar2).I(R.raw.folder_in, gl.T2(sc6.a0(null, null, 2131750578, no4Var.a2)), arrayList4.size() <= 0 ? sc6.G(no4Var.c2.size(), "FolderLinkUpdatedSubtitle", new Object[0]) : sc6.G(arrayList4.size(), "FolderLinkUpdatedJoinedSubtitle", new Object[0]));
                    I.j = 5000;
                    I.j();
                    return;
                } else {
                    w21 I2 = e31.b0(eVar2).I(R.raw.contact_check, gl.T2(sc6.a0(null, null, 2131750630, no4Var.a2)), sc6.G(arrayList4.size(), "FolderLinkAddedSubtitle", new Object[0]));
                    I2.j = 5000;
                    I2.j();
                    return;
                }
            case 23:
                vy4 vy4Var = (vy4) obj3;
                gfc gfcVar = (gfc) obj2;
                Boolean bool2 = (Boolean) obj;
                if (gfcVar != null) {
                    gfcVar.a(bool2);
                }
                if (bool2.booleanValue()) {
                    vy4Var.O0 = true;
                }
                vy4Var.dismiss();
                return;
            case 24:
                lb7 lb7Var = (lb7) obj2;
                if (((Object[]) obj)[1] == ((nza) obj3)) {
                    lb7Var.run();
                    return;
                }
                return;
            case 25:
                z35 z35Var = (z35) obj3;
                try {
                    ((gfc) obj2).a((String) obj);
                    z35Var.close();
                    return;
                } catch (Throwable th) {
                    z35Var.close();
                    throw th;
                }
            case 26:
                ((z35) obj3).close();
                ((xvc) obj2).a((String) obj);
                return;
            case 27:
                ((c) obj3).q.put((TL_wallet.walletTransaction) obj, (gfc) obj2);
                return;
            case 28:
                w35 w35Var = (w35) obj3;
                yvc yvcVar = (yvc) obj2;
                String str2 = (String) obj;
                if (str2 == null) {
                    c.P("prepare disable backup: done!");
                    yvcVar.a(w35Var, null);
                    return;
                } else {
                    w35Var.close();
                    c.m("prepare disable backup, failed to save secret phrase to local storage: ".concat(str2));
                    yvcVar.a(null, str2);
                    return;
                }
            default:
                c cVar = (c) obj3;
                zvc zvcVar = (zvc) obj2;
                String str3 = (String) obj;
                if (str3 != null) {
                    c.m("disableBackupWithoutUpdatingPhrase: ".concat(str3));
                    zvcVar.a(str3);
                    return;
                } else {
                    c.P("sending disableBackup to server");
                    g38.a(cVar.a, new rb((byte) 6), null, null, null, new qo0(cVar, zvcVar, b2), true, true, new l34((lm4) null, (d35) null));
                    return;
                }
        }
    }

    public /* synthetic */ ux1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
