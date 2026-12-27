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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ow1 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ow1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:161:0x033a, code lost:
    
        if ((r1.intValue() - r4.E) >= 100) goto L150;
     */
    /* JADX WARN: Finally extract failed */
    @Override // ege
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        hh7 threadMessage;
        ArrayList<TLRPC.Document> arrayList;
        byte b = this.a;
        int i = 0;
        final boolean z = true;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                TLRPC.Message message = (TLRPC.Message) obj2;
                ((ax1) obj3).a.getMessagesController().t(message.id, -1, cm3.n(message.peer_id), (String) obj, true);
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                float f = ChatActivityEnterView.s9;
                ((ege) obj2).a((CharSequence) obj);
                o02 o02Var = chatActivityEnterView.I0;
                Editable text = o02Var != null ? o02Var.getText() : null;
                chatActivityEnterView.R6 = text != null ? text.toString() : null;
                return;
            case 2:
                Long l = (Long) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((n02) obj3).a;
                long j = chatActivityEnterView2.I3;
                hh7 hh7Var = chatActivityEnterView2.L3;
                threadMessage = chatActivityEnterView2.getThreadMessage();
                voa b2 = voa.b((String) obj2, j, hh7Var, threadMessage, null, false, null, null, null, true, 0, 0, null, false);
                qx1 qx1Var = chatActivityEnterView2.H3;
                b2.K = qx1Var != null ? qx1Var.h7() : null;
                b2.Q = chatActivityEnterView2.G8;
                b2.S = l.longValue();
                b2.T = chatActivityEnterView2.getSendMonoForumPeerId();
                b2.V = chatActivityEnterView2.getSendMessageSuggestionParams();
                xoa.B(chatActivityEnterView2.U).q0(b2);
                chatActivityEnterView2.setFieldText("");
                chatActivityEnterView2.q0.c();
                wz1 wz1Var = chatActivityEnterView2.N0;
                chatActivityEnterView2.G8 = 0L;
                wz1Var.setEffect(0L);
                return;
            case 3:
                s42 s42Var = (s42) obj3;
                h42 h42Var = (h42) obj2;
                jad jadVar = new jad();
                int i2 = s42Var.Q2;
                jadVar.bot = wp7.w1(i2).s1(h42Var.c.bot_id);
                jadVar.enabled = true;
                jadVar.write_allowed = true;
                ConnectionsManager.getInstance(i2).sendRequest(jadVar, new jn(s42Var, h42Var, (byte) 18), 66);
                return;
            case 4:
                s42 s42Var2 = (s42) obj3;
                ((qx1) obj2).D5 = (wj7) obj;
                boolean R0 = s42Var2.R0(true, 0, 0, s42Var2.Z1, s42Var2.w0());
                l02 l02Var = s42Var2.p1;
                if (l02Var != null) {
                    l02Var.f(!R0);
                    s42Var2.p1 = null;
                    return;
                }
                return;
            case 5:
                ((m52) obj3).getWebViewContainer().D((String) obj2, (String) obj, false);
                return;
            case 6:
                c52 c52Var = (c52) obj3;
                wp7 wp7Var = (wp7) obj2;
                Long l2 = (Long) obj;
                c52Var.x0 = false;
                TLRPC.User b22 = l2 != null ? wp7Var.b2(l2) : null;
                c52Var.w0 = b22;
                c52Var.y0 = b22 == null;
                if (b22 != null) {
                    c52Var.g0();
                    return;
                }
                return;
            case 7:
                ph9 ph9Var = (ph9) obj2;
                s42 s42Var3 = ((sa2) obj3).d;
                qh9 f2 = qh9.f(s42Var3.Q2);
                long k0 = s42Var3.k0();
                int i3 = f2.a;
                s9d s9dVar = new s9d();
                s9dVar.peer = wp7.w1(i3).n1(k0);
                s9dVar.shortcut_id = ph9Var.a;
                ms7 b0 = ms7.b0(i3);
                b0.a.b(new m59((Object) f2, (Object) b0, (Object) ph9Var, (Object) s9dVar, (byte) 8));
                s42Var3.dismiss();
                return;
            case 8:
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str = (String) obj;
                uy9 uy9Var = ((hb2) obj3).N;
                if (pageblockmath != null) {
                    pageblockmath.source = str;
                    uy9Var.j3.O(false);
                    return;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str;
                    uy9Var.W1(pageblockmath2);
                    return;
                }
            case 9:
                wb2 wb2Var = (wb2) obj3;
                lu7 lu7Var = wb2Var.f;
                lu7Var.v(((TLRPC.WallPaper) obj2).settings.intensity, ((q0f) obj).a);
                lu7Var.w(lu7Var.f());
                View view = wb2Var.b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 10:
                as2 as2Var = (as2) obj3;
                as2Var.getClass();
                as2Var.i0(((TLRPC.Chat) obj2).id, ((Boolean) obj).booleanValue());
                return;
            case 11:
                as2 as2Var2 = (as2) obj3;
                as2Var2.getClass();
                as2Var2.h0((String) obj2, ((Boolean) obj).booleanValue());
                return;
            case 12:
                ht2 ht2Var = (ht2) obj3;
                ht2Var.B0((TLRPC.Chat) obj2, ht2Var.n1, ((Boolean) obj).booleanValue());
                return;
            case 13:
                g13 g13Var = (g13) obj3;
                e eVar = (e) obj2;
                Long l3 = (Long) obj;
                Bundle bundle = new Bundle();
                if (l3.longValue() >= 0) {
                    bundle.putLong("user_id", l3.longValue());
                } else {
                    bundle.putLong("chat_id", -l3.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle, null));
                g13Var.d();
                return;
            case 14:
                c13 c13Var = (c13) obj3;
                Boolean bool = (Boolean) obj;
                ((ege) obj2).a(bool);
                if (bool.booleanValue()) {
                    c13Var.a.d();
                    return;
                }
                return;
            case 15:
                ge3 ge3Var = (ge3) obj3;
                String str2 = (String) obj2;
                Boolean bool2 = (Boolean) obj;
                View view2 = ge3Var.fragmentView;
                if (view2 == null || !view2.isAttachedToWindow() || ge3Var.isRemovingFromStack()) {
                    return;
                }
                w51.b0(ge3Var).Q(bool2.booleanValue() ? R.raw.done : R.raw.error, 36, str2.concat(bool2.booleanValue() ? " SIM report sent" : " SIM report failed")).j();
                return;
            case 16:
                yp3 yp3Var = (yp3) obj3;
                Activity activity = (Activity) obj2;
                if (((Boolean) obj).booleanValue()) {
                    return;
                }
                yp3Var.showDialog(new z38(activity, !a2h.a(), new kn3(activity, (byte) 0)));
                return;
            case 17:
                final ou3 ou3Var = (ou3) obj3;
                byte[] bArr = (byte[]) obj2;
                Integer num = (Integer) obj;
                qu3 qu3Var = ou3Var.b;
                if (qu3Var.i || qu3Var.h) {
                    qu3Var.v = false;
                    return;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (num.intValue() > 0 && (qu3Var.F == 0 || num.intValue() - qu3Var.D >= 100)) {
                    qu3Var.F = elapsedRealtime;
                }
                int i4 = qu3Var.z;
                int[] iArr = qu3.N;
                final boolean z2 = i4 >= 0 && i4 < 4 && num.intValue() >= iArr[qu3Var.z];
                final boolean z3 = num.intValue() >= iArr[0] && num.intValue() - qu3Var.D < 100 && num.intValue() - qu3Var.E >= 100;
                if (!qu3Var.u && num.intValue() > 0 && num.intValue() < iArr[0]) {
                    long j2 = qu3Var.F;
                    if (j2 > 0) {
                        if (elapsedRealtime - j2 >= 2000) {
                            break;
                        }
                    }
                }
                z = false;
                qu3Var.D = num.intValue();
                if (z2 || z3 || z) {
                    DictationLid.j(0, new xt3() { // from class: nu3
                        @Override // xt3
                        public final void f(int i5, long j3, float[] fArr) {
                            ou3 ou3Var2 = ou3.this;
                            boolean z4 = z;
                            boolean z5 = z3;
                            boolean z6 = z2;
                            qu3 qu3Var2 = ou3Var2.b;
                            qu3Var2.v = false;
                            if (fArr != null) {
                                qu3Var2.E = i5;
                                qu3Var2.G = fArr;
                                int i6 = 0;
                                while (true) {
                                    int[] iArr2 = qu3.N;
                                    if (i6 >= 4) {
                                        i6 = 4;
                                        break;
                                    } else if (iArr2[i6] > i5) {
                                        break;
                                    } else {
                                        i6++;
                                    }
                                }
                                qu3Var2.z = i6;
                                dd9.r(z4 ? "after a short pause" : (!z5 || z6) ? "at a step" : "after a pause", new StringBuilder("Dictation: tinyasr: tinylid "));
                                qu3 qu3Var3 = ou3Var2.b;
                                if (qu3Var3.i || qu3Var3.h) {
                                    return;
                                }
                                if (DictationAsr.Y()) {
                                    qu3Var3.d.f(DictationLid.d, fArr, i5);
                                }
                                float i7 = DictationLid.i(i5);
                                if (z4) {
                                    i7 = Math.min(0.6f, i7);
                                }
                                yt3 n = DictationLid.n(i7, fArr);
                                lk4.b("Dictation: tinyasr: tinylid " + i5 + " ms speech in " + j3 + " ms: " + n + " (route " + qu3Var3.m + ")");
                                if (n == null || !n.c) {
                                    if (!z4 || qu3Var3.u) {
                                        return;
                                    }
                                    if (n == null || !"other".equals(n.a) || n.b < 0.6f) {
                                        s63 x0 = n != null ? DictationAsr.x0(qu3Var3.m, fArr, DictationLid.d) : null;
                                        if (x0 != null && !DictationAsr.P() && ((String) x0.c).indexOf(44) >= 0) {
                                            x0 = new s63(x0.b, (Object) x0.o(), x0.d, (byte) 5);
                                        }
                                        if (x0 == null) {
                                            x0 = qu3Var3.h();
                                        }
                                        if (x0 != null) {
                                            qu3Var3.n(x0.o());
                                            lk4.b("Dictation: tinyasr: starting after short pause with " + x0);
                                            qu3Var3.j(x0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                boolean z7 = qu3Var3.u;
                                if (z7 || z4 || i5 >= 1000) {
                                    String str3 = n.a;
                                    s63 s63Var = qu3Var3.m;
                                    s63 z0 = z7 ? DictationAsr.z0(str3, s63Var) : DictationAsr.A0(str3, s63Var, false);
                                    if (z0 != null) {
                                        if (qu3Var3.u) {
                                            xs3 xs3Var = (xs3) z0.b;
                                            s63 s63Var2 = qu3Var3.m;
                                            if (xs3Var == ((xs3) s63Var2.b) && ((String) z0.c).equals((String) s63Var2.c)) {
                                                qu3Var3.w = true;
                                                String str4 = n.a;
                                                qu3Var3.H = str4;
                                                qu3Var3.n(str4);
                                                return;
                                            }
                                        }
                                        if (!qu3Var3.w || n.b >= 0.8f) {
                                            qu3Var3.w = true;
                                            String str5 = n.a;
                                            qu3Var3.H = str5;
                                            qu3Var3.n(str5);
                                            lk4.b("Dictation: tinyasr: switching to " + z0);
                                            qu3Var3.j(z0);
                                        }
                                    }
                                }
                            }
                        }
                    }, qu3Var.a(), bArr);
                    return;
                } else {
                    qu3Var.v = false;
                    return;
                }
            case 18:
                v34 v34Var = (v34) obj3;
                l2f l2fVar = (l2f) obj;
                s34 s34Var = ((s34[]) obj2)[0];
                StringBuilder sb = new StringBuilder();
                sb.append(l2fVar == null ? "🌤" : l2fVar.c);
                sb.append(" ");
                sb.append(l2fVar == null ? m2f.a() ? "24°C" : "72°F" : l2fVar.a());
                CharSequence m = o24.m(sb.toString(), v34Var.b.getFontMetricsInt(), false, null, 0);
                TextPaint textPaint = s34Var.o.b;
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(m, textPaint, an.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                s34Var.k = staticLayout;
                s34Var.l = staticLayout.getLineCount() > 0 ? s34Var.k.getLineWidth(0) : 0.0f;
                s34Var.m = s34Var.k.getLineCount() > 0 ? s34Var.k.getLineLeft(0) : 0.0f;
                s34Var.b = an.O(17.6f) + s34Var.l;
                s34Var.c = an.O(36.0f);
                v34Var.invalidate();
                v34Var.requestLayout();
                return;
            case 19:
                f54 f54Var = (f54) obj3;
                boolean[] zArr = (boolean[]) obj2;
                if (((TLRPC.TL_messages_stickerSet) obj) != null || zArr[0]) {
                    return;
                }
                zArr[0] = true;
                an.h3(new e54(f54Var, 1 == true ? 1 : 0));
                return;
            case 20:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
                d34 d34Var = (d34) obj2;
                TLRPC.TL_emojiList tL_emojiList = (TLRPC.TL_emojiList) obj;
                if (tL_emojiList != null) {
                    linkedHashSet.addAll(tL_emojiList.document_id);
                }
                d34Var.run();
                return;
            case 21:
                h84 h84Var = (h84) obj3;
                i84 i84Var = h84Var.a;
                i94 i94Var = i84Var.J;
                c57.e0(i94Var.g1).Y(i94Var.a1, i84Var.w, false, new vy2((Object) h84Var, obj2, obj, (byte) 9), pwa.D || aee.h(i94Var.g1).p(), false, true, false, 25);
                return;
            case 22:
                ArrayList arrayList2 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                i84 i84Var2 = ((h84) obj3).a;
                if (ConnectionsManager.getInstance(i84Var2.J.g1).getConnectionState() != 3) {
                    runnable.run();
                    return;
                } else {
                    i84Var2.F(runnable, arrayList2, false);
                    return;
                }
            case 23:
                c94 c94Var = (c94) obj3;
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
                        TLRPC.TL_messages_stickerSet n0 = c57.e0(c94Var.x.U.g1).n0(c57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = n0 != null ? n0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        c94Var.n.add(new b84(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 24:
                tj8 tj8Var = (tj8) obj2;
                Integer num2 = (Integer) obj;
                yn4 yn4Var = ((vn4) obj3).e;
                if (!yn4Var.getUserConfig().p()) {
                    yn4Var.showDialog(new w09((e) yn4Var, 35, true));
                    return;
                }
                int intValue = num2.intValue();
                yn4Var.I = intValue;
                tj8Var.a(intValue, true);
                on4 on4Var = yn4Var.M;
                if (on4Var != null) {
                    on4Var.d(!yn4Var.getUserConfig().p() ? -1 : yn4Var.I, true);
                }
                yn4Var.t0(true);
                return;
            case 25:
                gw4 gw4Var = (gw4) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                e eVar2 = (e) obj;
                if (gw4Var.U1 != null || (gw4Var.T1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready)) {
                    p51 I = w51.b0(eVar2).I(R.raw.folder_in, an.X2(oo6.a0(null, null, 2131750544, gw4Var.Z1)), arrayList4.size() <= 0 ? oo6.G(gw4Var.b2.size(), "FolderLinkUpdatedSubtitle", new Object[0]) : oo6.G(arrayList4.size(), "FolderLinkUpdatedJoinedSubtitle", new Object[0]));
                    I.j = 5000;
                    I.j();
                    return;
                } else {
                    p51 I2 = w51.b0(eVar2).I(R.raw.contact_check, an.X2(oo6.a0(null, null, 2131750596, gw4Var.Z1)), oo6.G(arrayList4.size(), "FolderLinkAddedSubtitle", new Object[0]));
                    I2.j = 5000;
                    I2.j();
                    return;
                }
            case 26:
                w85 w85Var = (w85) obj3;
                ege egeVar = (ege) obj2;
                Boolean bool3 = (Boolean) obj;
                if (egeVar != null) {
                    egeVar.a(bool3);
                }
                if (bool3.booleanValue()) {
                    w85Var.P0 = true;
                }
                w85Var.dismiss();
                return;
            case 27:
                fn7 fn7Var = (fn7) obj2;
                if (((Object[]) obj)[1] == ((kfb) obj3)) {
                    fn7Var.run();
                    return;
                }
                return;
            case 28:
                qe5 qe5Var = (qe5) obj3;
                try {
                    ((ege) obj2).a((String) obj);
                    qe5Var.close();
                    return;
                } catch (Throwable th) {
                    qe5Var.close();
                    throw th;
                }
            default:
                ((qe5) obj3).close();
                ((lye) obj2).a((String) obj);
                return;
        }
    }
}
