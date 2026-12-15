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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ux1 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ux1(c cVar, v85 v85Var, t3d t3dVar) {
        this.a = (byte) 29;
        this.b = v85Var;
        this.c = t3dVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:169:0x036b, code lost:
    
        if ((r1.intValue() - r4.E) >= 100) goto L157;
     */
    /* JADX WARN: Finally extract failed */
    @Override // xmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        ab7 threadMessage;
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
                ((xmc) obj2).a((CharSequence) obj);
                az1 az1Var = chatActivityEnterView.F0;
                Editable text = az1Var != null ? az1Var.getText() : null;
                chatActivityEnterView.O6 = text != null ? text.toString() : null;
                return;
            case 1:
                Long l = (Long) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((zy1) obj3).a;
                long j = chatActivityEnterView2.F3;
                ab7 ab7Var = chatActivityEnterView2.I3;
                threadMessage = chatActivityEnterView2.getThreadMessage();
                oga b2 = oga.b((String) obj2, j, ab7Var, threadMessage, null, false, null, null, null, true, 0, 0, null, false);
                gw1 gw1Var = chatActivityEnterView2.E3;
                b2.K = gw1Var != null ? gw1Var.W6() : null;
                b2.Q = chatActivityEnterView2.l7;
                b2.S = l.longValue();
                b2.T = chatActivityEnterView2.getSendMonoForumPeerId();
                b2.V = chatActivityEnterView2.getSendMessageSuggestionParams();
                qga.B(chatActivityEnterView2.R).q0(b2);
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
                tL_messages_toggleBotInAttachMenu.bot = lj7.s1(i3).o1(q22Var.c.bot_id);
                tL_messages_toggleBotInAttachMenu.enabled = true;
                tL_messages_toggleBotInAttachMenu.write_allowed = true;
                ConnectionsManager.getInstance(i3).sendRequest(tL_messages_toggleBotInAttachMenu, new km(b32Var, q22Var, (byte) 18), 66);
                return;
            case 3:
                b32 b32Var2 = (b32) obj3;
                ((gw1) obj2).y5 = (pd7) obj;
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
                lj7 lj7Var = (lj7) obj2;
                Long l2 = (Long) obj;
                l32Var.u0 = false;
                TLRPC.User X1 = l2 != null ? lj7Var.X1(l2) : null;
                l32Var.t0 = X1;
                l32Var.v0 = X1 == null;
                if (X1 != null) {
                    l32Var.g0();
                    return;
                }
                return;
            case 6:
                ca9 ca9Var = (ca9) obj2;
                b32 b32Var3 = ((a92) obj3).d;
                da9 f = da9.f(b32Var3.N2);
                long k0 = b32Var3.k0();
                int i4 = f.a;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = new TLRPC.TL_messages_sendQuickReplyMessages();
                tL_messages_sendQuickReplyMessages.peer = lj7.s1(i4).j1(k0);
                tL_messages_sendQuickReplyMessages.shortcut_id = ca9Var.a;
                zl7 a0 = zl7.a0(i4);
                a0.a.b(new fy8((Object) f, (Object) a0, (Object) ca9Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 9));
                b32Var3.dismiss();
                return;
            case 7:
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str = (String) obj;
                jr9 jr9Var = ((q92) obj3).K;
                if (pageblockmath != null) {
                    pageblockmath.source = str;
                    jr9Var.h3.O(false);
                    return;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str;
                    jr9Var.U1(pageblockmath2);
                    return;
                }
            case 8:
                ba2 ba2Var = (ba2) obj3;
                xn7 xn7Var = ba2Var.f;
                xn7Var.v(((TLRPC.WallPaper) obj2).settings.intensity, ((x5d) obj).a);
                xn7Var.w(xn7Var.f());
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
                ((xmc) obj2).a(bool);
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
                om3Var.showDialog(new ax7(activity, !x6f.a(), new zj3(activity, (byte) 0)));
                return;
            case 15:
                final zq3 zq3Var = (zq3) obj3;
                byte[] bArr = (byte[]) obj2;
                Integer num = (Integer) obj;
                br3 br3Var = zq3Var.b;
                if (br3Var.i || br3Var.h) {
                    br3Var.v = false;
                    return;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (num.intValue() > 0 && (br3Var.F == 0 || num.intValue() - br3Var.D >= 100)) {
                    br3Var.F = elapsedRealtime;
                }
                int i5 = br3Var.z;
                int[] iArr = br3.N;
                final boolean z2 = i5 >= 0 && i5 < 4 && num.intValue() >= iArr[br3Var.z];
                final boolean z3 = num.intValue() >= iArr[0] && num.intValue() - br3Var.D < 100 && num.intValue() - br3Var.E >= 100;
                if (!br3Var.u && num.intValue() > 0 && num.intValue() < iArr[0]) {
                    long j2 = br3Var.F;
                    if (j2 > 0) {
                        if (elapsedRealtime - j2 >= 2000) {
                            break;
                        }
                    }
                }
                z = false;
                br3Var.D = num.intValue();
                if (z2 || z3 || z) {
                    DictationLid.i(0, new iq3() { // from class: yq3
                        @Override // iq3
                        public final void a(float[] fArr, long j3, int i6) {
                            zq3 zq3Var2 = zq3.this;
                            boolean z4 = z;
                            boolean z5 = z3;
                            boolean z6 = z2;
                            br3 br3Var2 = zq3Var2.b;
                            byte b3 = 0;
                            br3Var2.v = false;
                            if (fArr != null) {
                                br3Var2.E = i6;
                                br3Var2.G = fArr;
                                int i7 = 0;
                                while (true) {
                                    int[] iArr2 = br3.N;
                                    if (i7 >= 4) {
                                        i7 = 4;
                                        break;
                                    } else if (iArr2[i7] > i6) {
                                        break;
                                    } else {
                                        i7++;
                                    }
                                }
                                br3Var2.z = i7;
                                ps9.r(z4 ? "after a short pause" : (!z5 || z6) ? "at a step" : "after a pause", new StringBuilder("Dictation: tinyasr: tinylid "));
                                br3 br3Var3 = zq3Var2.b;
                                if (br3Var3.i || br3Var3.h) {
                                    return;
                                }
                                if (DictationAsr.N()) {
                                    br3Var3.d.d(DictationLid.d, fArr, i6);
                                }
                                float h = DictationLid.h(i6);
                                if (z4) {
                                    h = Math.min(0.6f, h);
                                }
                                jq3 l4 = DictationLid.l(h, fArr);
                                bg4.b("Dictation: tinyasr: tinylid " + i6 + " ms speech in " + j3 + " ms: " + l4 + " (route " + br3Var3.m + ")");
                                if (l4 == null || !l4.c) {
                                    if (!z4 || br3Var3.u) {
                                        return;
                                    }
                                    if (l4 == null || !"other".equals(l4.a) || l4.b < 0.6f) {
                                        lp3 l0 = l4 != null ? DictationAsr.l0(br3Var3.m, fArr, DictationLid.d) : null;
                                        if (l0 != null && !DictationAsr.E() && ((String) l0.c).indexOf(44) >= 0) {
                                            l0 = new lp3((jp3) l0.b, l0.s(), (List) l0.d, b3);
                                        }
                                        if (l0 == null) {
                                            l0 = br3Var3.h();
                                        }
                                        if (l0 != null) {
                                            br3Var3.n(l0.s());
                                            bg4.b("Dictation: tinyasr: starting after short pause with " + l0);
                                            br3Var3.j(l0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                boolean z7 = br3Var3.u;
                                if (z7 || z4 || i6 >= 1000) {
                                    String str2 = l4.a;
                                    lp3 lp3Var = br3Var3.m;
                                    lp3 n0 = z7 ? DictationAsr.n0(str2, lp3Var) : DictationAsr.o0(str2, lp3Var, false);
                                    if (n0 != null) {
                                        if (br3Var3.u) {
                                            jp3 jp3Var = (jp3) n0.b;
                                            lp3 lp3Var2 = br3Var3.m;
                                            if (jp3Var == ((jp3) lp3Var2.b) && ((String) n0.c).equals((String) lp3Var2.c)) {
                                                br3Var3.w = true;
                                                String str3 = l4.a;
                                                br3Var3.H = str3;
                                                br3Var3.n(str3);
                                                return;
                                            }
                                        }
                                        if (!br3Var3.w || l4.b >= 0.8f) {
                                            br3Var3.w = true;
                                            String str4 = l4.a;
                                            br3Var3.H = str4;
                                            br3Var3.n(str4);
                                            bg4.b("Dictation: tinyasr: switching to " + n0);
                                            br3Var3.j(n0);
                                        }
                                    }
                                }
                            }
                        }
                    }, br3Var.a(), bArr);
                    return;
                } else {
                    br3Var.v = false;
                    return;
                }
            case 16:
                yz3 yz3Var = (yz3) obj3;
                u7d u7dVar = (u7d) obj;
                vz3 vz3Var = ((vz3[]) obj2)[0];
                StringBuilder sb = new StringBuilder();
                sb.append(u7dVar == null ? "🌤" : u7dVar.c);
                sb.append(" ");
                sb.append(u7dVar == null ? v7d.a() ? "24°C" : "72°F" : u7dVar.a());
                CharSequence m = qy3.m(sb.toString(), yz3Var.b.getFontMetricsInt(), false, null, 0);
                TextPaint textPaint = vz3Var.o.b;
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(m, textPaint, bm.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                vz3Var.k = staticLayout;
                vz3Var.l = staticLayout.getLineCount() > 0 ? vz3Var.k.getLineWidth(0) : 0.0f;
                vz3Var.m = vz3Var.k.getLineCount() > 0 ? vz3Var.k.getLineLeft(0) : 0.0f;
                vz3Var.b = bm.O(17.6f) + vz3Var.l;
                vz3Var.c = bm.O(36.0f);
                yz3Var.invalidate();
                yz3Var.requestLayout();
                return;
            case 17:
                j14 j14Var = (j14) obj3;
                boolean[] zArr = (boolean[]) obj2;
                if (((TLRPC.TL_messages_stickerSet) obj) != null || zArr[0]) {
                    return;
                }
                zArr[0] = true;
                bm.f3(new i14(j14Var, 1 == true ? 1 : 0));
                return;
            case 18:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
                z24 z24Var = (z24) obj2;
                TLRPC.TL_emojiList tL_emojiList = (TLRPC.TL_emojiList) obj;
                if (tL_emojiList != null) {
                    linkedHashSet.addAll(tL_emojiList.document_id);
                }
                z24Var.run();
                return;
            case 19:
                n44 n44Var = (n44) obj3;
                o44 o44Var = n44Var.a;
                o54 o54Var = o44Var.G;
                py6.d0(o54Var.d1).X(o54Var.X0, o44Var.w, false, new ww2((Object) n44Var, obj2, obj, (byte) 9), goa.E || dlc.h(o54Var.d1).p(), false, true, false, 25);
                return;
            case 20:
                ArrayList arrayList2 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                o44 o44Var2 = ((n44) obj3).a;
                if (ConnectionsManager.getInstance(o44Var2.G.d1).getConnectionState() != 3) {
                    runnable.run();
                    return;
                } else {
                    o44Var2.F(runnable, arrayList2, false);
                    return;
                }
            case 21:
                i54 i54Var = (i54) obj3;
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
                        TLRPC.TL_messages_stickerSet m0 = py6.d0(i54Var.x.R.d1).m0(py6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = m0 != null ? m0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        i54Var.n.add(new h44(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 22:
                tc8 tc8Var = (tc8) obj2;
                Integer num2 = (Integer) obj;
                mj4 mj4Var = ((jj4) obj3).e;
                if (!mj4Var.getUserConfig().p()) {
                    mj4Var.showDialog(new rt8((e) mj4Var, 35, true));
                    return;
                }
                int intValue = num2.intValue();
                mj4Var.F = intValue;
                tc8Var.a(intValue, true);
                bj4 bj4Var = mj4Var.J;
                if (bj4Var != null) {
                    bj4Var.d(!mj4Var.getUserConfig().p() ? -1 : mj4Var.F, true);
                }
                mj4Var.m0(true);
                return;
            case 23:
                mr4 mr4Var = (mr4) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                e eVar2 = (e) obj;
                if (mr4Var.R1 != null || (mr4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready)) {
                    e41 I = m41.b0(eVar2).I(R.raw.folder_in, bm.V2(hi6.a0(null, null, 2131750580, mr4Var.W1)), arrayList4.size() <= 0 ? hi6.G(mr4Var.Y1.size(), "FolderLinkUpdatedSubtitle", new Object[0]) : hi6.G(arrayList4.size(), "FolderLinkUpdatedJoinedSubtitle", new Object[0]));
                    I.j = 5000;
                    I.j();
                    return;
                } else {
                    e41 I2 = m41.b0(eVar2).I(R.raw.contact_check, bm.V2(hi6.a0(null, null, 2131750632, mr4Var.W1)), hi6.G(arrayList4.size(), "FolderLinkAddedSubtitle", new Object[0]));
                    I2.j = 5000;
                    I2.j();
                    return;
                }
            case 24:
                p35 p35Var = (p35) obj3;
                xmc xmcVar = (xmc) obj2;
                Boolean bool2 = (Boolean) obj;
                if (xmcVar != null) {
                    xmcVar.a(bool2);
                }
                if (bool2.booleanValue()) {
                    p35Var.M0 = true;
                }
                p35Var.dismiss();
                return;
            case 25:
                tg7 tg7Var = (tg7) obj2;
                if (((Object[]) obj)[1] == ((u6b) obj3)) {
                    tg7Var.run();
                    return;
                }
                return;
            case 26:
                y85 y85Var = (y85) obj3;
                try {
                    ((xmc) obj2).a((String) obj);
                    y85Var.close();
                    return;
                } catch (Throwable th) {
                    y85Var.close();
                    throw th;
                }
            case 27:
                ((y85) obj3).close();
                ((s3d) obj2).a((String) obj);
                return;
            case 28:
                ((c) obj3).q.put((TL_wallet.walletTransaction) obj, (xmc) obj2);
                return;
            default:
                v85 v85Var = (v85) obj3;
                t3d t3dVar = (t3d) obj2;
                String str2 = (String) obj;
                if (str2 == null) {
                    c.S("prepare disable backup: done!");
                    t3dVar.a(v85Var, null);
                    return;
                } else {
                    v85Var.close();
                    c.m("prepare disable backup, failed to save secret phrase to local storage: ".concat(str2));
                    t3dVar.a(null, str2);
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
