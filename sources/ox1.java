// default package

import android.app.Activity;
import android.os.Bundle;
import android.text.Editable;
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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ox1 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ox1(c cVar, s45 s45Var, iwc iwcVar) {
        this.a = (byte) 29;
        this.b = s45Var;
        this.c = iwcVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // rfc
    public final void a(Object obj) {
        s67 threadMessage;
        ArrayList<TLRPC.Document> arrayList;
        byte b = this.a;
        int i = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                int i2 = ChatActivityEnterView.f8;
                ((rfc) obj2).a((CharSequence) obj);
                ty1 ty1Var = chatActivityEnterView.F0;
                Editable text = ty1Var != null ? ty1Var.getText() : null;
                chatActivityEnterView.P6 = text != null ? text.toString() : null;
                return;
            case 1:
                Long l = (Long) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((sy1) obj3).a;
                long j = chatActivityEnterView2.F3;
                s67 s67Var = chatActivityEnterView2.I3;
                threadMessage = chatActivityEnterView2.getThreadMessage();
                haa b2 = haa.b((String) obj2, j, s67Var, threadMessage, null, false, null, null, null, true, 0, 0, null, false);
                zv1 zv1Var = chatActivityEnterView2.E3;
                b2.K = zv1Var != null ? zv1Var.X6() : null;
                b2.O = chatActivityEnterView2.w7;
                b2.Q = l.longValue();
                b2.R = chatActivityEnterView2.getSendMonoForumPeerId();
                b2.T = chatActivityEnterView2.getSendMessageSuggestionParams();
                jaa.B(chatActivityEnterView2.R).q0(b2);
                chatActivityEnterView2.setFieldText("");
                chatActivityEnterView2.n0.c();
                cy1 cy1Var = chatActivityEnterView2.K0;
                chatActivityEnterView2.w7 = 0L;
                cy1Var.setEffect(0L);
                return;
            case 2:
                o22 o22Var = (o22) obj3;
                h22 h22Var = (h22) obj2;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                int i3 = o22Var.G3;
                tL_messages_toggleBotInAttachMenu.bot = ye7.t1(i3).p1(h22Var.c.bot_id);
                tL_messages_toggleBotInAttachMenu.enabled = true;
                tL_messages_toggleBotInAttachMenu.write_allowed = true;
                ConnectionsManager.getInstance(i3).sendRequest(tL_messages_toggleBotInAttachMenu, new qm(o22Var, h22Var, (byte) 18), 66);
                return;
            case 3:
                o22 o22Var2 = (o22) obj3;
                ((zv1) obj2).y5 = (e97) obj;
                boolean q1 = o22Var2.q1(true, 0, 0, o22Var2.K2, o22Var2.b1());
                py1 py1Var = o22Var2.b2;
                if (py1Var != null) {
                    py1Var.f(!q1);
                    o22Var2.b2 = null;
                    return;
                }
                return;
            case 4:
                ((k32) obj3).getWebViewContainer().D((String) obj2, (String) obj, false);
                return;
            case 5:
                y22 y22Var = (y22) obj3;
                ye7 ye7Var = (ye7) obj2;
                Long l2 = (Long) obj;
                y22Var.j0 = false;
                TLRPC.User Y1 = l2 != null ? ye7Var.Y1(l2) : null;
                y22Var.i0 = Y1;
                y22Var.k0 = Y1 == null;
                if (Y1 != null) {
                    y22Var.R();
                    return;
                }
                return;
            case 6:
                p39 p39Var = (p39) obj2;
                q39 f = q39.f(aec.t0);
                o22 o22Var3 = ((i82) obj3).b;
                long W0 = o22Var3.W0();
                int i4 = f.a;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = new TLRPC.TL_messages_sendQuickReplyMessages();
                tL_messages_sendQuickReplyMessages.peer = ye7.t1(i4).k1(W0);
                tL_messages_sendQuickReplyMessages.shortcut_id = p39Var.a;
                nh7 a0 = nh7.a0(i4);
                a0.a.c(new as8((Object) f, (Object) a0, (Object) p39Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 7));
                o22Var3.dismiss();
                return;
            case 7:
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str = (String) obj;
                hl9 hl9Var = ((y82) obj3).r;
                if (pageblockmath != null) {
                    pageblockmath.source = str;
                    hl9Var.g3.O(false);
                    return;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str;
                    hl9Var.P1(pageblockmath2);
                    return;
                }
            case 8:
                j92 j92Var = (j92) obj3;
                lj7 lj7Var = j92Var.f;
                lj7Var.r(((TLRPC.WallPaper) obj2).settings.intensity, ((fyc) obj).a);
                lj7Var.s(lj7Var.f());
                View view = j92Var.b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 9:
                wo2 wo2Var = (wo2) obj3;
                wo2Var.getClass();
                wo2Var.a0(((TLRPC.Chat) obj2).id, ((Boolean) obj).booleanValue());
                return;
            case 10:
                wo2 wo2Var2 = (wo2) obj3;
                wo2Var2.getClass();
                wo2Var2.Z((String) obj2, ((Boolean) obj).booleanValue());
                return;
            case 11:
                dq2 dq2Var = (dq2) obj3;
                dq2Var.G0((TLRPC.Chat) obj2, dq2Var.o1, ((Boolean) obj).booleanValue());
                return;
            case 12:
                xx2 xx2Var = (xx2) obj3;
                e eVar = (e) obj2;
                Long l3 = (Long) obj;
                Bundle bundle = new Bundle();
                if (l3.longValue() >= 0) {
                    bundle.putLong("user_id", l3.longValue());
                } else {
                    bundle.putLong("chat_id", -l3.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle, null));
                xx2Var.d();
                return;
            case 13:
                tx2 tx2Var = (tx2) obj3;
                Boolean bool = (Boolean) obj;
                ((rfc) obj2).a(bool);
                if (bool.booleanValue()) {
                    tx2Var.a.d();
                    return;
                }
                return;
            case 14:
                bl3 bl3Var = (bl3) obj3;
                Activity activity = (Activity) obj2;
                if (((Boolean) obj).booleanValue()) {
                    return;
                }
                bl3Var.showDialog(new xq7(activity, !wye.a(), new li3(activity, (byte) 0)));
                return;
            case 15:
                final hp3 hp3Var = (hp3) obj3;
                byte[] bArr = (byte[]) obj2;
                Integer num = (Integer) obj;
                jp3 jp3Var = hp3Var.b;
                if (jp3Var.h || jp3Var.g) {
                    jp3Var.r = false;
                    return;
                }
                int i5 = jp3Var.v;
                int[] iArr = jp3.F;
                final boolean z = i5 >= 0 && i5 < 4 && num.intValue() >= iArr[jp3Var.v];
                final boolean z2 = num.intValue() >= iArr[0] && num.intValue() - jp3Var.y < 100 && num.intValue() - jp3Var.z >= 100;
                jp3Var.y = num.intValue();
                if (z || z2) {
                    DictationLid.i(0, new so3() { // from class: gp3
                        @Override // so3
                        public final void a(float[] fArr, long j2, int i6) {
                            hp3 hp3Var2 = hp3.this;
                            boolean z3 = z2;
                            boolean z4 = z;
                            jp3 jp3Var2 = hp3Var2.b;
                            byte b3 = 0;
                            jp3Var2.r = false;
                            if (fArr != null) {
                                jp3Var2.z = i6;
                                int i7 = 0;
                                while (true) {
                                    int[] iArr2 = jp3.F;
                                    if (i7 >= 4) {
                                        i7 = 4;
                                        break;
                                    } else if (iArr2[i7] > i6) {
                                        break;
                                    } else {
                                        i7++;
                                    }
                                }
                                jp3Var2.v = i7;
                                ht2.x(new StringBuilder("tinyasr: tinylid "), (!z3 || z4) ? "at a step" : "after a pause", "Dictation");
                                if (jp3Var2.h || jp3Var2.g) {
                                    return;
                                }
                                if (DictationAsr.E()) {
                                    jp3Var2.c.d(DictationLid.d, fArr, i6);
                                }
                                to3 l4 = DictationLid.l(DictationLid.h(i6), fArr);
                                Log.d("Dictation", "tinyasr: tinylid " + i6 + " ms speech in " + j2 + " ms: " + l4 + " (route " + jp3Var2.l + ")");
                                if (l4 != null) {
                                    String str2 = l4.a;
                                    if (l4.c) {
                                        wn3 wn3Var = jp3Var2.l;
                                        un3 M = DictationAsr.M(str2, wn3Var, false, false);
                                        wn3 wn3Var2 = M == null ? null : new wn3(M, str2, (ArrayList) wn3Var.d, b3);
                                        if (wn3Var2 != null) {
                                            un3 un3Var = (un3) wn3Var2.b;
                                            wn3 wn3Var3 = jp3Var2.l;
                                            if (un3Var == ((un3) wn3Var3.b) && ((String) wn3Var2.c).equals((String) wn3Var3.c)) {
                                                jp3Var2.s = true;
                                                DictationLid.j(str2);
                                                jp3Var2.k(str2);
                                            } else if (!jp3Var2.s || l4.b >= 0.8f) {
                                                jp3Var2.s = true;
                                                DictationLid.j(str2);
                                                jp3Var2.k(str2);
                                                Log.d("Dictation", "tinyasr: switching to " + wn3Var2);
                                                jp3Var2.i(wn3Var2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }, jp3Var.a(), bArr);
                    return;
                } else {
                    jp3Var.r = false;
                    return;
                }
            case 16:
                dy3 dy3Var = (dy3) obj3;
                a0d a0dVar = (a0d) obj;
                ay3 ay3Var = ((ay3[]) obj2)[0];
                StringBuilder sb = new StringBuilder();
                sb.append(a0dVar == null ? "🌤" : a0dVar.c);
                sb.append(" ");
                sb.append(a0dVar == null ? b0d.a() ? "24°C" : "72°F" : a0dVar.a());
                CharSequence m = uw3.m(sb.toString(), dy3Var.b.getFontMetricsInt(), false, null, 0);
                TextPaint textPaint = ay3Var.o.b;
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(m, textPaint, hm.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                ay3Var.k = staticLayout;
                ay3Var.l = staticLayout.getLineCount() > 0 ? ay3Var.k.getLineWidth(0) : 0.0f;
                ay3Var.m = ay3Var.k.getLineCount() > 0 ? ay3Var.k.getLineLeft(0) : 0.0f;
                ay3Var.b = hm.N(17.6f) + ay3Var.l;
                ay3Var.c = hm.N(36.0f);
                dy3Var.invalidate();
                dy3Var.requestLayout();
                return;
            case 17:
                oz3 oz3Var = (oz3) obj3;
                boolean[] zArr = (boolean[]) obj2;
                if (((TLRPC.TL_messages_stickerSet) obj) != null || zArr[0]) {
                    return;
                }
                zArr[0] = true;
                hm.c3(new nz3(oz3Var, 1 == true ? 1 : 0));
                return;
            case 18:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
                lx3 lx3Var = (lx3) obj2;
                TLRPC.TL_emojiList tL_emojiList = (TLRPC.TL_emojiList) obj;
                if (tL_emojiList != null) {
                    linkedHashSet.addAll(tL_emojiList.document_id);
                }
                lx3Var.run();
                return;
            case 19:
                s24 s24Var = (s24) obj3;
                t24 t24Var = s24Var.a;
                t34 t34Var = t24Var.G;
                iu6.d0(t34Var.d1).X(t34Var.X0, t24Var.w, false, new kv2((Object) s24Var, obj2, obj, (byte) 9), rha.E || aec.h(t34Var.d1).p(), false, true, false, 25);
                return;
            case 20:
                ArrayList arrayList2 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                t24 t24Var2 = ((s24) obj3).a;
                if (ConnectionsManager.getInstance(t24Var2.G.d1).getConnectionState() != 3) {
                    runnable.run();
                    return;
                } else {
                    t24Var2.F(runnable, arrayList2, false);
                    return;
                }
            case 21:
                n34 n34Var = (n34) obj3;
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
                        TLRPC.TL_messages_stickerSet m0 = iu6.d0(n34Var.x.R.d1).m0(iu6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = m0 != null ? m0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        n34Var.n.add(new m24(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 22:
                l68 l68Var = (l68) obj2;
                Integer num2 = (Integer) obj;
                rg4 rg4Var = ((og4) obj3).e;
                if (!rg4Var.getUserConfig().p()) {
                    rg4Var.showDialog(new jn8((e) rg4Var, 35, true));
                    return;
                }
                int intValue = num2.intValue();
                rg4Var.F = intValue;
                l68Var.a(intValue, true);
                gg4 gg4Var = rg4Var.J;
                if (gg4Var != null) {
                    gg4Var.d(!rg4Var.getUserConfig().p() ? -1 : rg4Var.F, true);
                }
                rg4Var.l0(true);
                return;
            case 23:
                so4 so4Var = (so4) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                e eVar2 = (e) obj;
                if (so4Var.V1 != null || (so4Var.U1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready)) {
                    v31 I = d41.b0(eVar2).I(R.raw.folder_in, hm.S2(nd6.a0(null, null, 2131750554, so4Var.a2)), arrayList4.size() <= 0 ? nd6.G(so4Var.c2.size(), "FolderLinkUpdatedSubtitle", new Object[0]) : nd6.G(arrayList4.size(), "FolderLinkUpdatedJoinedSubtitle", new Object[0]));
                    I.j = 5000;
                    I.j();
                    return;
                } else {
                    v31 I2 = d41.b0(eVar2).I(R.raw.contact_check, hm.S2(nd6.a0(null, null, 2131750606, so4Var.a2)), nd6.G(arrayList4.size(), "FolderLinkAddedSubtitle", new Object[0]));
                    I2.j = 5000;
                    I2.j();
                    return;
                }
            case 24:
                rz4 rz4Var = (rz4) obj3;
                rfc rfcVar = (rfc) obj2;
                Boolean bool2 = (Boolean) obj;
                if (rfcVar != null) {
                    rfcVar.a(bool2);
                }
                if (bool2.booleanValue()) {
                    rz4Var.O0 = true;
                }
                rz4Var.dismiss();
                return;
            case 25:
                ic7 ic7Var = (ic7) obj2;
                if (((Object[]) obj)[1] == ((vza) obj3)) {
                    ic7Var.run();
                    return;
                }
                return;
            case 26:
                v45 v45Var = (v45) obj3;
                try {
                    ((rfc) obj2).a((String) obj);
                    v45Var.close();
                    return;
                } catch (Throwable th) {
                    v45Var.close();
                    throw th;
                }
            case 27:
                ((v45) obj3).close();
                ((hwc) obj2).a((String) obj);
                return;
            case 28:
                ((c) obj3).q.put((TL_wallet.walletTransaction) obj, (rfc) obj2);
                return;
            default:
                s45 s45Var = (s45) obj3;
                iwc iwcVar = (iwc) obj2;
                String str2 = (String) obj;
                if (str2 == null) {
                    c.P("prepare disable backup: done!");
                    iwcVar.a(s45Var, null);
                    return;
                } else {
                    s45Var.close();
                    c.m("prepare disable backup, failed to save secret phrase to local storage: ".concat(str2));
                    iwcVar.a(null, str2);
                    return;
                }
        }
    }

    public /* synthetic */ ox1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
