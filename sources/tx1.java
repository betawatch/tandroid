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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tx1 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tx1(c cVar, t85 t85Var, j3d j3dVar) {
        this.a = (byte) 29;
        this.b = t85Var;
        this.c = j3dVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:169:0x036b, code lost:
    
        if ((r1.intValue() - r4.E) >= 100) goto L157;
     */
    /* JADX WARN: Finally extract failed */
    @Override // qmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        xa7 threadMessage;
        ArrayList<TLRPC.Document> arrayList;
        byte b = this.a;
        int i = 0;
        final boolean z = true;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                int i2 = ChatActivityEnterView.U7;
                ((qmc) obj2).a((CharSequence) obj);
                az1 az1Var = chatActivityEnterView.F0;
                Editable text = az1Var != null ? az1Var.getText() : null;
                chatActivityEnterView.O6 = text != null ? text.toString() : null;
                return;
            case 1:
                Long l = (Long) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((zy1) obj3).a;
                long j = chatActivityEnterView2.F3;
                xa7 xa7Var = chatActivityEnterView2.I3;
                threadMessage = chatActivityEnterView2.getThreadMessage();
                lga b2 = lga.b((String) obj2, j, xa7Var, threadMessage, null, false, null, null, null, true, 0, 0, null, false);
                gw1 gw1Var = chatActivityEnterView2.E3;
                b2.K = gw1Var != null ? gw1Var.W6() : null;
                b2.Q = chatActivityEnterView2.l7;
                b2.S = l.longValue();
                b2.T = chatActivityEnterView2.getSendMonoForumPeerId();
                b2.V = chatActivityEnterView2.getSendMessageSuggestionParams();
                nga.B(chatActivityEnterView2.R).q0(b2);
                chatActivityEnterView2.setFieldText("");
                chatActivityEnterView2.n0.c();
                jy1 jy1Var = chatActivityEnterView2.K0;
                chatActivityEnterView2.l7 = 0L;
                jy1Var.setEffect(0L);
                return;
            case 2:
                b32 b32Var = (b32) obj3;
                q22 q22Var = (q22) obj2;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                int i3 = b32Var.N2;
                tL_messages_toggleBotInAttachMenu.bot = ij7.s1(i3).o1(q22Var.c.bot_id);
                tL_messages_toggleBotInAttachMenu.enabled = true;
                tL_messages_toggleBotInAttachMenu.write_allowed = true;
                ConnectionsManager.getInstance(i3).sendRequest(tL_messages_toggleBotInAttachMenu, new km(b32Var, q22Var, (byte) 18), 66);
                return;
            case 3:
                b32 b32Var2 = (b32) obj3;
                ((gw1) obj2).y5 = (md7) obj;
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
                ij7 ij7Var = (ij7) obj2;
                Long l2 = (Long) obj;
                l32Var.u0 = false;
                TLRPC.User X1 = l2 != null ? ij7Var.X1(l2) : null;
                l32Var.t0 = X1;
                l32Var.v0 = X1 == null;
                if (X1 != null) {
                    l32Var.g0();
                    return;
                }
                return;
            case 6:
                z99 z99Var = (z99) obj2;
                b32 b32Var3 = ((a92) obj3).d;
                aa9 f = aa9.f(b32Var3.N2);
                long k0 = b32Var3.k0();
                int i4 = f.a;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = new TLRPC.TL_messages_sendQuickReplyMessages();
                tL_messages_sendQuickReplyMessages.peer = ij7.s1(i4).j1(k0);
                tL_messages_sendQuickReplyMessages.shortcut_id = z99Var.a;
                wl7 a0 = wl7.a0(i4);
                a0.a.b(new cy8((Object) f, (Object) a0, (Object) z99Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 9));
                b32Var3.dismiss();
                return;
            case 7:
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str = (String) obj;
                gr9 gr9Var = ((q92) obj3).K;
                if (pageblockmath != null) {
                    pageblockmath.source = str;
                    gr9Var.h3.O(false);
                    return;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str;
                    gr9Var.U1(pageblockmath2);
                    return;
                }
            case 8:
                ba2 ba2Var = (ba2) obj3;
                un7 un7Var = ba2Var.f;
                un7Var.v(((TLRPC.WallPaper) obj2).settings.intensity, ((n5d) obj).a);
                un7Var.w(un7Var.f());
                View view = ba2Var.b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 9:
                bq2 bq2Var = (bq2) obj3;
                bq2Var.getClass();
                bq2Var.b0(((TLRPC.Chat) obj2).id, ((Boolean) obj).booleanValue());
                return;
            case 10:
                bq2 bq2Var2 = (bq2) obj3;
                bq2Var2.getClass();
                bq2Var2.a0((String) obj2, ((Boolean) obj).booleanValue());
                return;
            case 11:
                ir2 ir2Var = (ir2) obj3;
                ir2Var.A0((TLRPC.Chat) obj2, ir2Var.k1, ((Boolean) obj).booleanValue());
                return;
            case 12:
                iz2 iz2Var = (iz2) obj3;
                e eVar = (e) obj2;
                Long l3 = (Long) obj;
                Bundle bundle = new Bundle();
                if (l3.longValue() >= 0) {
                    bundle.putLong("user_id", l3.longValue());
                } else {
                    bundle.putLong("chat_id", -l3.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle, null));
                iz2Var.d();
                return;
            case 13:
                ez2 ez2Var = (ez2) obj3;
                Boolean bool = (Boolean) obj;
                ((qmc) obj2).a(bool);
                if (bool.booleanValue()) {
                    ez2Var.a.d();
                    return;
                }
                return;
            case 14:
                nm3 nm3Var = (nm3) obj3;
                Activity activity = (Activity) obj2;
                if (((Boolean) obj).booleanValue()) {
                    return;
                }
                nm3Var.showDialog(new xw7(activity, !n6f.a(), new yj3(activity, (byte) 0)));
                return;
            case 15:
                final xq3 xq3Var = (xq3) obj3;
                byte[] bArr = (byte[]) obj2;
                Integer num = (Integer) obj;
                zq3 zq3Var = xq3Var.b;
                if (zq3Var.i || zq3Var.h) {
                    zq3Var.v = false;
                    return;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (num.intValue() > 0 && (zq3Var.F == 0 || num.intValue() - zq3Var.D >= 100)) {
                    zq3Var.F = elapsedRealtime;
                }
                int i5 = zq3Var.z;
                int[] iArr = zq3.N;
                final boolean z2 = i5 >= 0 && i5 < 4 && num.intValue() >= iArr[zq3Var.z];
                final boolean z3 = num.intValue() >= iArr[0] && num.intValue() - zq3Var.D < 100 && num.intValue() - zq3Var.E >= 100;
                if (!zq3Var.u && num.intValue() > 0 && num.intValue() < iArr[0]) {
                    long j2 = zq3Var.F;
                    if (j2 > 0) {
                        if (elapsedRealtime - j2 >= 2000) {
                            break;
                        }
                    }
                }
                z = false;
                zq3Var.D = num.intValue();
                if (z2 || z3 || z) {
                    DictationLid.i(0, new gq3() { // from class: wq3
                        @Override // gq3
                        public final void a(float[] fArr, long j3, int i6) {
                            xq3 xq3Var2 = xq3.this;
                            boolean z4 = z;
                            boolean z5 = z3;
                            boolean z6 = z2;
                            zq3 zq3Var2 = xq3Var2.b;
                            byte b3 = 0;
                            zq3Var2.v = false;
                            if (fArr != null) {
                                zq3Var2.E = i6;
                                zq3Var2.G = fArr;
                                int i7 = 0;
                                while (true) {
                                    int[] iArr2 = zq3.N;
                                    if (i7 >= 4) {
                                        i7 = 4;
                                        break;
                                    } else if (iArr2[i7] > i6) {
                                        break;
                                    } else {
                                        i7++;
                                    }
                                }
                                zq3Var2.z = i7;
                                ms9.r(z4 ? "after a short pause" : (!z5 || z6) ? "at a step" : "after a pause", new StringBuilder("Dictation: tinyasr: tinylid "));
                                zq3 zq3Var3 = xq3Var2.b;
                                if (zq3Var3.i || zq3Var3.h) {
                                    return;
                                }
                                if (DictationAsr.M()) {
                                    zq3Var3.d.d(DictationLid.d, fArr, i6);
                                }
                                float h = DictationLid.h(i6);
                                if (z4) {
                                    h = Math.min(0.6f, h);
                                }
                                hq3 l4 = DictationLid.l(h, fArr);
                                zf4.b("Dictation: tinyasr: tinylid " + i6 + " ms speech in " + j3 + " ms: " + l4 + " (route " + zq3Var3.m + ")");
                                if (l4 == null || !l4.c) {
                                    if (!z4 || zq3Var3.u) {
                                        return;
                                    }
                                    if (l4 == null || !"other".equals(l4.a) || l4.b < 0.6f) {
                                        jp3 j0 = l4 != null ? DictationAsr.j0(DictationLid.d, fArr, zq3Var3.m) : null;
                                        if (j0 != null && !DictationAsr.D() && ((String) j0.c).indexOf(44) >= 0) {
                                            j0 = new jp3((hp3) j0.b, j0.s(), (ArrayList) j0.d, b3);
                                        }
                                        if (j0 == null) {
                                            j0 = zq3Var3.h();
                                        }
                                        if (j0 != null) {
                                            zq3Var3.n(j0.s());
                                            zf4.b("Dictation: tinyasr: starting after short pause with " + j0);
                                            zq3Var3.j(j0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                boolean z7 = zq3Var3.u;
                                if (z7 || z4 || i6 >= 1000) {
                                    String str2 = l4.a;
                                    jp3 jp3Var = zq3Var3.m;
                                    jp3 l0 = z7 ? DictationAsr.l0(str2, jp3Var) : DictationAsr.m0(str2, jp3Var, false);
                                    if (l0 != null) {
                                        if (zq3Var3.u) {
                                            hp3 hp3Var = (hp3) l0.b;
                                            jp3 jp3Var2 = zq3Var3.m;
                                            if (hp3Var == ((hp3) jp3Var2.b) && ((String) l0.c).equals((String) jp3Var2.c)) {
                                                zq3Var3.w = true;
                                                String str3 = l4.a;
                                                zq3Var3.H = str3;
                                                zq3Var3.n(str3);
                                                return;
                                            }
                                        }
                                        if (!zq3Var3.w || l4.b >= 0.8f) {
                                            zq3Var3.w = true;
                                            String str4 = l4.a;
                                            zq3Var3.H = str4;
                                            zq3Var3.n(str4);
                                            zf4.b("Dictation: tinyasr: switching to " + l0);
                                            zq3Var3.j(l0);
                                        }
                                    }
                                }
                            }
                        }
                    }, zq3Var.a(), bArr);
                    return;
                } else {
                    zq3Var.v = false;
                    return;
                }
            case 16:
                wz3 wz3Var = (wz3) obj3;
                k7d k7dVar = (k7d) obj;
                tz3 tz3Var = ((tz3[]) obj2)[0];
                StringBuilder sb = new StringBuilder();
                sb.append(k7dVar == null ? "🌤" : k7dVar.c);
                sb.append(" ");
                sb.append(k7dVar == null ? l7d.a() ? "24°C" : "72°F" : k7dVar.a());
                CharSequence m = oy3.m(sb.toString(), wz3Var.b.getFontMetricsInt(), false, null, 0);
                TextPaint textPaint = tz3Var.o.b;
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(m, textPaint, bm.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                tz3Var.k = staticLayout;
                tz3Var.l = staticLayout.getLineCount() > 0 ? tz3Var.k.getLineWidth(0) : 0.0f;
                tz3Var.m = tz3Var.k.getLineCount() > 0 ? tz3Var.k.getLineLeft(0) : 0.0f;
                tz3Var.b = bm.O(17.6f) + tz3Var.l;
                tz3Var.c = bm.O(36.0f);
                wz3Var.invalidate();
                wz3Var.requestLayout();
                return;
            case 17:
                h14 h14Var = (h14) obj3;
                boolean[] zArr = (boolean[]) obj2;
                if (((TLRPC.TL_messages_stickerSet) obj) != null || zArr[0]) {
                    return;
                }
                zArr[0] = true;
                bm.f3(new g14(h14Var, 1 == true ? 1 : 0));
                return;
            case 18:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
                x24 x24Var = (x24) obj2;
                TLRPC.TL_emojiList tL_emojiList = (TLRPC.TL_emojiList) obj;
                if (tL_emojiList != null) {
                    linkedHashSet.addAll(tL_emojiList.document_id);
                }
                x24Var.run();
                return;
            case 19:
                l44 l44Var = (l44) obj3;
                m44 m44Var = l44Var.a;
                m54 m54Var = m44Var.G;
                my6.d0(m54Var.d1).X(m54Var.X0, m44Var.w, false, new ww2((Object) l44Var, obj2, obj, (byte) 9), doa.E || wkc.h(m54Var.d1).p(), false, true, false, 25);
                return;
            case 20:
                ArrayList arrayList2 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                m44 m44Var2 = ((l44) obj3).a;
                if (ConnectionsManager.getInstance(m44Var2.G.d1).getConnectionState() != 3) {
                    runnable.run();
                    return;
                } else {
                    m44Var2.F(runnable, arrayList2, false);
                    return;
                }
            case 21:
                g54 g54Var = (g54) obj3;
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
                        TLRPC.TL_messages_stickerSet m0 = my6.d0(g54Var.x.R.d1).m0(my6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = m0 != null ? m0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        g54Var.n.add(new f44(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 22:
                qc8 qc8Var = (qc8) obj2;
                Integer num2 = (Integer) obj;
                kj4 kj4Var = ((hj4) obj3).e;
                if (!kj4Var.getUserConfig().p()) {
                    kj4Var.showDialog(new ot8((e) kj4Var, 35, true));
                    return;
                }
                int intValue = num2.intValue();
                kj4Var.F = intValue;
                qc8Var.a(intValue, true);
                zi4 zi4Var = kj4Var.J;
                if (zi4Var != null) {
                    zi4Var.d(!kj4Var.getUserConfig().p() ? -1 : kj4Var.F, true);
                }
                kj4Var.m0(true);
                return;
            case 23:
                kr4 kr4Var = (kr4) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                e eVar2 = (e) obj;
                if (kr4Var.R1 != null || (kr4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready)) {
                    e41 I = m41.b0(eVar2).I(R.raw.folder_in, bm.V2(fi6.a0(null, null, 2131750580, kr4Var.W1)), arrayList4.size() <= 0 ? fi6.G(kr4Var.Y1.size(), "FolderLinkUpdatedSubtitle", new Object[0]) : fi6.G(arrayList4.size(), "FolderLinkUpdatedJoinedSubtitle", new Object[0]));
                    I.j = 5000;
                    I.j();
                    return;
                } else {
                    e41 I2 = m41.b0(eVar2).I(R.raw.contact_check, bm.V2(fi6.a0(null, null, 2131750632, kr4Var.W1)), fi6.G(arrayList4.size(), "FolderLinkAddedSubtitle", new Object[0]));
                    I2.j = 5000;
                    I2.j();
                    return;
                }
            case 24:
                n35 n35Var = (n35) obj3;
                qmc qmcVar = (qmc) obj2;
                Boolean bool2 = (Boolean) obj;
                if (qmcVar != null) {
                    qmcVar.a(bool2);
                }
                if (bool2.booleanValue()) {
                    n35Var.M0 = true;
                }
                n35Var.dismiss();
                return;
            case 25:
                qg7 qg7Var = (qg7) obj2;
                if (((Object[]) obj)[1] == ((r6b) obj3)) {
                    qg7Var.run();
                    return;
                }
                return;
            case 26:
                w85 w85Var = (w85) obj3;
                try {
                    ((qmc) obj2).a((String) obj);
                    w85Var.close();
                    return;
                } catch (Throwable th) {
                    w85Var.close();
                    throw th;
                }
            case 27:
                ((w85) obj3).close();
                ((i3d) obj2).a((String) obj);
                return;
            case 28:
                ((c) obj3).q.put((TL_wallet.walletTransaction) obj, (qmc) obj2);
                return;
            default:
                t85 t85Var = (t85) obj3;
                j3d j3dVar = (j3d) obj2;
                String str2 = (String) obj;
                if (str2 == null) {
                    c.S("prepare disable backup: done!");
                    j3dVar.a(t85Var, null);
                    return;
                } else {
                    t85Var.close();
                    c.m("prepare disable backup, failed to save secret phrase to local storage: ".concat(str2));
                    j3dVar.a(null, str2);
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
