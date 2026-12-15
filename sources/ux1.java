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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ux1 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ux1(c cVar, w85 w85Var, v3d v3dVar) {
        this.a = (byte) 29;
        this.b = w85Var;
        this.c = v3dVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:169:0x036b, code lost:
    
        if ((r1.intValue() - r4.E) >= 100) goto L157;
     */
    /* JADX WARN: Finally extract failed */
    @Override // zmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        bb7 threadMessage;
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
                ((zmc) obj2).a((CharSequence) obj);
                az1 az1Var = chatActivityEnterView.F0;
                Editable text = az1Var != null ? az1Var.getText() : null;
                chatActivityEnterView.O6 = text != null ? text.toString() : null;
                return;
            case 1:
                Long l = (Long) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((zy1) obj3).a;
                long j = chatActivityEnterView2.F3;
                bb7 bb7Var = chatActivityEnterView2.I3;
                threadMessage = chatActivityEnterView2.getThreadMessage();
                pga b2 = pga.b((String) obj2, j, bb7Var, threadMessage, null, false, null, null, null, true, 0, 0, null, false);
                gw1 gw1Var = chatActivityEnterView2.E3;
                b2.K = gw1Var != null ? gw1Var.W6() : null;
                b2.Q = chatActivityEnterView2.l7;
                b2.S = l.longValue();
                b2.T = chatActivityEnterView2.getSendMonoForumPeerId();
                b2.V = chatActivityEnterView2.getSendMessageSuggestionParams();
                rga.B(chatActivityEnterView2.R).q0(b2);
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
                tL_messages_toggleBotInAttachMenu.bot = mj7.s1(i3).o1(q22Var.c.bot_id);
                tL_messages_toggleBotInAttachMenu.enabled = true;
                tL_messages_toggleBotInAttachMenu.write_allowed = true;
                ConnectionsManager.getInstance(i3).sendRequest(tL_messages_toggleBotInAttachMenu, new km(b32Var, q22Var, (byte) 18), 66);
                return;
            case 3:
                b32 b32Var2 = (b32) obj3;
                ((gw1) obj2).y5 = (qd7) obj;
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
                mj7 mj7Var = (mj7) obj2;
                Long l2 = (Long) obj;
                l32Var.u0 = false;
                TLRPC.User X1 = l2 != null ? mj7Var.X1(l2) : null;
                l32Var.t0 = X1;
                l32Var.v0 = X1 == null;
                if (X1 != null) {
                    l32Var.g0();
                    return;
                }
                return;
            case 6:
                da9 da9Var = (da9) obj2;
                b32 b32Var3 = ((a92) obj3).d;
                ea9 f = ea9.f(b32Var3.N2);
                long k0 = b32Var3.k0();
                int i4 = f.a;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = new TLRPC.TL_messages_sendQuickReplyMessages();
                tL_messages_sendQuickReplyMessages.peer = mj7.s1(i4).j1(k0);
                tL_messages_sendQuickReplyMessages.shortcut_id = da9Var.a;
                am7 a0 = am7.a0(i4);
                a0.a.b(new gy8((Object) f, (Object) a0, (Object) da9Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 9));
                b32Var3.dismiss();
                return;
            case 7:
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str = (String) obj;
                kr9 kr9Var = ((q92) obj3).K;
                if (pageblockmath != null) {
                    pageblockmath.source = str;
                    kr9Var.h3.O(false);
                    return;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str;
                    kr9Var.U1(pageblockmath2);
                    return;
                }
            case 8:
                ba2 ba2Var = (ba2) obj3;
                yn7 yn7Var = ba2Var.f;
                yn7Var.v(((TLRPC.WallPaper) obj2).settings.intensity, ((z5d) obj).a);
                yn7Var.w(yn7Var.f());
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
                ((zmc) obj2).a(bool);
                if (bool.booleanValue()) {
                    ez2Var.a.d();
                    return;
                }
                return;
            case 14:
                om3 om3Var = (om3) obj3;
                Activity activity = (Activity) obj2;
                if (((Boolean) obj).booleanValue()) {
                    return;
                }
                om3Var.showDialog(new bx7(activity, !z6f.a(), new zj3(activity, (byte) 0)));
                return;
            case 15:
                final ar3 ar3Var = (ar3) obj3;
                byte[] bArr = (byte[]) obj2;
                Integer num = (Integer) obj;
                cr3 cr3Var = ar3Var.b;
                if (cr3Var.i || cr3Var.h) {
                    cr3Var.v = false;
                    return;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (num.intValue() > 0 && (cr3Var.F == 0 || num.intValue() - cr3Var.D >= 100)) {
                    cr3Var.F = elapsedRealtime;
                }
                int i5 = cr3Var.z;
                int[] iArr = cr3.N;
                final boolean z2 = i5 >= 0 && i5 < 4 && num.intValue() >= iArr[cr3Var.z];
                final boolean z3 = num.intValue() >= iArr[0] && num.intValue() - cr3Var.D < 100 && num.intValue() - cr3Var.E >= 100;
                if (!cr3Var.u && num.intValue() > 0 && num.intValue() < iArr[0]) {
                    long j2 = cr3Var.F;
                    if (j2 > 0) {
                        if (elapsedRealtime - j2 >= 2000) {
                            break;
                        }
                    }
                }
                z = false;
                cr3Var.D = num.intValue();
                if (z2 || z3 || z) {
                    DictationLid.j(0, new jq3() { // from class: zq3
                        @Override // jq3
                        public final void a(float[] fArr, long j3, int i6) {
                            ar3 ar3Var2 = ar3.this;
                            boolean z4 = z;
                            boolean z5 = z3;
                            boolean z6 = z2;
                            cr3 cr3Var2 = ar3Var2.b;
                            byte b3 = 0;
                            cr3Var2.v = false;
                            if (fArr != null) {
                                cr3Var2.E = i6;
                                cr3Var2.G = fArr;
                                int i7 = 0;
                                while (true) {
                                    int[] iArr2 = cr3.N;
                                    if (i7 >= 4) {
                                        i7 = 4;
                                        break;
                                    } else if (iArr2[i7] > i6) {
                                        break;
                                    } else {
                                        i7++;
                                    }
                                }
                                cr3Var2.z = i7;
                                qs9.r(z4 ? "after a short pause" : (!z5 || z6) ? "at a step" : "after a pause", new StringBuilder("Dictation: tinyasr: tinylid "));
                                cr3 cr3Var3 = ar3Var2.b;
                                if (cr3Var3.i || cr3Var3.h) {
                                    return;
                                }
                                if (DictationAsr.O()) {
                                    cr3Var3.d.d(DictationLid.d, fArr, i6);
                                }
                                float i8 = DictationLid.i(i6);
                                if (z4) {
                                    i8 = Math.min(0.6f, i8);
                                }
                                kq3 n = DictationLid.n(i8, fArr);
                                cg4.b("Dictation: tinyasr: tinylid " + i6 + " ms speech in " + j3 + " ms: " + n + " (route " + cr3Var3.m + ")");
                                if (n == null || !n.c) {
                                    if (!z4 || cr3Var3.u) {
                                        return;
                                    }
                                    if (n == null || !"other".equals(n.a) || n.b < 0.6f) {
                                        lp3 m0 = n != null ? DictationAsr.m0(cr3Var3.m, fArr, DictationLid.d) : null;
                                        if (m0 != null && !DictationAsr.F() && ((String) m0.c).indexOf(44) >= 0) {
                                            m0 = new lp3((jp3) m0.b, m0.s(), (List) m0.d, b3);
                                        }
                                        if (m0 == null) {
                                            m0 = cr3Var3.h();
                                        }
                                        if (m0 != null) {
                                            cr3Var3.n(m0.s());
                                            cg4.b("Dictation: tinyasr: starting after short pause with " + m0);
                                            cr3Var3.j(m0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                boolean z7 = cr3Var3.u;
                                if (z7 || z4 || i6 >= 1000) {
                                    String str2 = n.a;
                                    lp3 lp3Var = cr3Var3.m;
                                    lp3 o0 = z7 ? DictationAsr.o0(str2, lp3Var) : DictationAsr.p0(str2, lp3Var, false);
                                    if (o0 != null) {
                                        if (cr3Var3.u) {
                                            jp3 jp3Var = (jp3) o0.b;
                                            lp3 lp3Var2 = cr3Var3.m;
                                            if (jp3Var == ((jp3) lp3Var2.b) && ((String) o0.c).equals((String) lp3Var2.c)) {
                                                cr3Var3.w = true;
                                                String str3 = n.a;
                                                cr3Var3.H = str3;
                                                cr3Var3.n(str3);
                                                return;
                                            }
                                        }
                                        if (!cr3Var3.w || n.b >= 0.8f) {
                                            cr3Var3.w = true;
                                            String str4 = n.a;
                                            cr3Var3.H = str4;
                                            cr3Var3.n(str4);
                                            cg4.b("Dictation: tinyasr: switching to " + o0);
                                            cr3Var3.j(o0);
                                        }
                                    }
                                }
                            }
                        }
                    }, cr3Var.a(), bArr);
                    return;
                } else {
                    cr3Var.v = false;
                    return;
                }
            case 16:
                zz3 zz3Var = (zz3) obj3;
                w7d w7dVar = (w7d) obj;
                wz3 wz3Var = ((wz3[]) obj2)[0];
                StringBuilder sb = new StringBuilder();
                sb.append(w7dVar == null ? "🌤" : w7dVar.c);
                sb.append(" ");
                sb.append(w7dVar == null ? x7d.a() ? "24°C" : "72°F" : w7dVar.a());
                CharSequence m = ry3.m(sb.toString(), zz3Var.b.getFontMetricsInt(), false, null, 0);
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
            case 17:
                k14 k14Var = (k14) obj3;
                boolean[] zArr = (boolean[]) obj2;
                if (((TLRPC.TL_messages_stickerSet) obj) != null || zArr[0]) {
                    return;
                }
                zArr[0] = true;
                bm.f3(new j14(k14Var, 1 == true ? 1 : 0));
                return;
            case 18:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
                a34 a34Var = (a34) obj2;
                TLRPC.TL_emojiList tL_emojiList = (TLRPC.TL_emojiList) obj;
                if (tL_emojiList != null) {
                    linkedHashSet.addAll(tL_emojiList.document_id);
                }
                a34Var.run();
                return;
            case 19:
                o44 o44Var = (o44) obj3;
                p44 p44Var = o44Var.a;
                p54 p54Var = p44Var.G;
                qy6.d0(p54Var.d1).X(p54Var.X0, p44Var.w, false, new ww2((Object) o44Var, obj2, obj, (byte) 9), hoa.E || glc.h(p54Var.d1).p(), false, true, false, 25);
                return;
            case 20:
                ArrayList arrayList2 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                p44 p44Var2 = ((o44) obj3).a;
                if (ConnectionsManager.getInstance(p44Var2.G.d1).getConnectionState() != 3) {
                    runnable.run();
                    return;
                } else {
                    p44Var2.F(runnable, arrayList2, false);
                    return;
                }
            case 21:
                j54 j54Var = (j54) obj3;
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
                        TLRPC.TL_messages_stickerSet m0 = qy6.d0(j54Var.x.R.d1).m0(qy6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = m0 != null ? m0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        j54Var.n.add(new i44(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 22:
                uc8 uc8Var = (uc8) obj2;
                Integer num2 = (Integer) obj;
                nj4 nj4Var = ((kj4) obj3).e;
                if (!nj4Var.getUserConfig().p()) {
                    nj4Var.showDialog(new st8((e) nj4Var, 35, true));
                    return;
                }
                int intValue = num2.intValue();
                nj4Var.F = intValue;
                uc8Var.a(intValue, true);
                cj4 cj4Var = nj4Var.J;
                if (cj4Var != null) {
                    cj4Var.d(!nj4Var.getUserConfig().p() ? -1 : nj4Var.F, true);
                }
                nj4Var.m0(true);
                return;
            case 23:
                nr4 nr4Var = (nr4) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                e eVar2 = (e) obj;
                if (nr4Var.R1 != null || (nr4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready)) {
                    e41 I = m41.b0(eVar2).I(R.raw.folder_in, bm.V2(ii6.a0(null, null, 2131750580, nr4Var.W1)), arrayList4.size() <= 0 ? ii6.G(nr4Var.Y1.size(), "FolderLinkUpdatedSubtitle", new Object[0]) : ii6.G(arrayList4.size(), "FolderLinkUpdatedJoinedSubtitle", new Object[0]));
                    I.j = 5000;
                    I.j();
                    return;
                } else {
                    e41 I2 = m41.b0(eVar2).I(R.raw.contact_check, bm.V2(ii6.a0(null, null, 2131750632, nr4Var.W1)), ii6.G(arrayList4.size(), "FolderLinkAddedSubtitle", new Object[0]));
                    I2.j = 5000;
                    I2.j();
                    return;
                }
            case 24:
                q35 q35Var = (q35) obj3;
                zmc zmcVar = (zmc) obj2;
                Boolean bool2 = (Boolean) obj;
                if (zmcVar != null) {
                    zmcVar.a(bool2);
                }
                if (bool2.booleanValue()) {
                    q35Var.M0 = true;
                }
                q35Var.dismiss();
                return;
            case 25:
                ug7 ug7Var = (ug7) obj2;
                if (((Object[]) obj)[1] == ((v6b) obj3)) {
                    ug7Var.run();
                    return;
                }
                return;
            case 26:
                z85 z85Var = (z85) obj3;
                try {
                    ((zmc) obj2).a((String) obj);
                    z85Var.close();
                    return;
                } catch (Throwable th) {
                    z85Var.close();
                    throw th;
                }
            case 27:
                ((z85) obj3).close();
                ((u3d) obj2).a((String) obj);
                return;
            case 28:
                ((c) obj3).q.put((TL_wallet.walletTransaction) obj, (zmc) obj2);
                return;
            default:
                w85 w85Var = (w85) obj3;
                v3d v3dVar = (v3d) obj2;
                String str2 = (String) obj;
                if (str2 == null) {
                    c.S("prepare disable backup: done!");
                    v3dVar.a(w85Var, null);
                    return;
                } else {
                    w85Var.close();
                    c.m("prepare disable backup, failed to save secret phrase to local storage: ".concat(str2));
                    v3dVar.a(null, str2);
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
