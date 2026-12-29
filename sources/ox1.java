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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ox1 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ox1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:163:0x0348, code lost:
    
        if ((r1.intValue() - r4.E) >= 100) goto L152;
     */
    /* JADX WARN: Finally extract failed */
    @Override // ubf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        dc7 threadMessage;
        ArrayList<TLRPC.Document> arrayList;
        byte b = this.a;
        int i = 0;
        final boolean z = true;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                float f = ChatActivityEnterView.s9;
                ((ubf) obj2).a((CharSequence) obj);
                vy1 vy1Var = chatActivityEnterView.I0;
                Editable text = vy1Var != null ? vy1Var.getText() : null;
                chatActivityEnterView.R6 = text != null ? text.toString() : null;
                return;
            case 1:
                Long l = (Long) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((uy1) obj3).a;
                long j = chatActivityEnterView2.I3;
                dc7 dc7Var = chatActivityEnterView2.L3;
                threadMessage = chatActivityEnterView2.getThreadMessage();
                mha c = mha.c((String) obj2, j, dc7Var, threadMessage, null, false, null, null, null, true, 0, 0, null, false);
                yv1 yv1Var = chatActivityEnterView2.H3;
                c.K = yv1Var != null ? yv1Var.h7() : null;
                c.Q = chatActivityEnterView2.G8;
                c.S = l.longValue();
                c.T = chatActivityEnterView2.getSendMonoForumPeerId();
                c.V = chatActivityEnterView2.getSendMessageSuggestionParams();
                oha.B(chatActivityEnterView2.U).q0(c);
                chatActivityEnterView2.setFieldText("");
                chatActivityEnterView2.q0.c();
                dy1 dy1Var = chatActivityEnterView2.N0;
                chatActivityEnterView2.G8 = 0L;
                dy1Var.setEffect(0L);
                return;
            case 2:
                w22 w22Var = (w22) obj3;
                l22 l22Var = (l22) obj2;
                o6e o6eVar = new o6e();
                int i2 = w22Var.Q2;
                o6eVar.bot = mk7.w1(i2).s1(l22Var.c.bot_id);
                o6eVar.enabled = true;
                o6eVar.write_allowed = true;
                ConnectionsManager.getInstance(i2).sendRequest(o6eVar, new wm(w22Var, l22Var, (byte) 18), 66);
                return;
            case 3:
                w22 w22Var2 = (w22) obj3;
                ((yv1) obj2).D5 = (ne7) obj;
                boolean R0 = w22Var2.R0(true, 0, 0, w22Var2.Z1, w22Var2.w0());
                sy1 sy1Var = w22Var2.p1;
                if (sy1Var != null) {
                    sy1Var.f(!R0);
                    w22Var2.p1 = null;
                    return;
                }
                return;
            case 4:
                ((q32) obj3).getWebViewContainer().D((String) obj2, (String) obj, false);
                return;
            case 5:
                g32 g32Var = (g32) obj3;
                mk7 mk7Var = (mk7) obj2;
                Long l2 = (Long) obj;
                g32Var.x0 = false;
                k2d b2 = l2 != null ? mk7Var.b2(l2) : null;
                g32Var.w0 = b2;
                g32Var.y0 = b2 == null;
                if (b2 != null) {
                    g32Var.g0();
                    return;
                }
                return;
            case 6:
                ib9 ib9Var = (ib9) obj2;
                w22 w22Var3 = ((u82) obj3).d;
                jb9 f2 = jb9.f(w22Var3.Q2);
                long k0 = w22Var3.k0();
                int i3 = f2.a;
                x5e x5eVar = new x5e();
                x5eVar.peer = mk7.w1(i3).n1(k0);
                x5eVar.shortcut_id = ib9Var.a;
                cn7 c0 = cn7.c0(i3);
                c0.a.b(new pz8((Object) f2, (Object) c0, (Object) ib9Var, (Object) x5eVar, (byte) 9));
                w22Var3.dismiss();
                return;
            case 7:
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str = (String) obj;
                fs9 fs9Var = ((i92) obj3).N;
                if (pageblockmath != null) {
                    pageblockmath.source = str;
                    fs9Var.j3.O(false);
                    return;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str;
                    fs9Var.W1(pageblockmath2);
                    return;
                }
            case 8:
                w92 w92Var = (w92) obj3;
                bp7 bp7Var = w92Var.f;
                bp7Var.v(((m4d) obj2).settings.intensity, ((kwf) obj).a);
                bp7Var.w(bp7Var.f());
                View view = w92Var.b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 9:
                np2 np2Var = (np2) obj3;
                np2Var.getClass();
                np2Var.i0(((bxb) obj2).id, ((Boolean) obj).booleanValue());
                return;
            case 10:
                np2 np2Var2 = (np2) obj3;
                np2Var2.getClass();
                np2Var2.h0((String) obj2, ((Boolean) obj).booleanValue());
                return;
            case 11:
                uq2 uq2Var = (uq2) obj3;
                uq2Var.B0((bxb) obj2, uq2Var.n1, ((Boolean) obj).booleanValue());
                return;
            case 12:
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
            case 13:
                ly2 ly2Var = (ly2) obj3;
                Boolean bool = (Boolean) obj;
                ((ubf) obj2).a(bool);
                if (bool.booleanValue()) {
                    ly2Var.a.d();
                    return;
                }
                return;
            case 14:
                lb3 lb3Var = (lb3) obj3;
                String str2 = (String) obj2;
                Boolean bool2 = (Boolean) obj;
                View view2 = lb3Var.fragmentView;
                if (view2 == null || !view2.isAttachedToWindow() || lb3Var.isRemovingFromStack()) {
                    return;
                }
                v41.b0(lb3Var).Q(bool2.booleanValue() ? R.raw.done : R.raw.error, 36, str2.concat(bool2.booleanValue() ? " SIM report sent" : " SIM report failed")).j();
                return;
            case 15:
                an3 an3Var = (an3) obj3;
                Activity activity = (Activity) obj2;
                if (((Boolean) obj).booleanValue()) {
                    return;
                }
                an3Var.showDialog(new oy7(activity, !gyh.a(), new pk3(activity, (byte) 0)));
                return;
            case 16:
                final pr3 pr3Var = (pr3) obj3;
                byte[] bArr = (byte[]) obj2;
                Integer num = (Integer) obj;
                rr3 rr3Var = pr3Var.b;
                if (rr3Var.i || rr3Var.h) {
                    rr3Var.v = false;
                    return;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (num.intValue() > 0 && (rr3Var.F == 0 || num.intValue() - rr3Var.D >= 100)) {
                    rr3Var.F = elapsedRealtime;
                }
                int i4 = rr3Var.z;
                int[] iArr = rr3.N;
                final boolean z2 = i4 >= 0 && i4 < 4 && num.intValue() >= iArr[rr3Var.z];
                final boolean z3 = num.intValue() >= iArr[0] && num.intValue() - rr3Var.D < 100 && num.intValue() - rr3Var.E >= 100;
                if (!rr3Var.u && num.intValue() > 0 && num.intValue() < iArr[0]) {
                    long j2 = rr3Var.F;
                    if (j2 > 0) {
                        if (elapsedRealtime - j2 >= 2000) {
                            break;
                        }
                    }
                }
                z = false;
                rr3Var.D = num.intValue();
                if (z2 || z3 || z) {
                    DictationLid.j(0, new yq3() { // from class: or3
                        @Override // yq3
                        public final void d(int i5, long j3, float[] fArr) {
                            pr3 pr3Var2 = pr3.this;
                            boolean z4 = z;
                            boolean z5 = z3;
                            boolean z6 = z2;
                            rr3 rr3Var2 = pr3Var2.b;
                            rr3Var2.v = false;
                            if (fArr != null) {
                                rr3Var2.E = i5;
                                rr3Var2.G = fArr;
                                int i6 = 0;
                                while (true) {
                                    int[] iArr2 = rr3.N;
                                    if (i6 >= 4) {
                                        i6 = 4;
                                        break;
                                    } else if (iArr2[i6] > i5) {
                                        break;
                                    } else {
                                        i6++;
                                    }
                                }
                                rr3Var2.z = i6;
                                y69.r(z4 ? "after a short pause" : (!z5 || z6) ? "at a step" : "after a pause", new StringBuilder("Dictation: tinyasr: tinylid "));
                                rr3 rr3Var3 = pr3Var2.b;
                                if (rr3Var3.i || rr3Var3.h) {
                                    return;
                                }
                                if (DictationAsr.Y()) {
                                    rr3Var3.d.i(DictationLid.d, fArr, i5);
                                }
                                float i7 = DictationLid.i(i5);
                                if (z4) {
                                    i7 = Math.min(0.6f, i7);
                                }
                                zq3 n = DictationLid.n(i7, fArr);
                                ug4.b("Dictation: tinyasr: tinylid " + i5 + " ms speech in " + j3 + " ms: " + n + " (route " + rr3Var3.m + ")");
                                if (n == null || !n.c) {
                                    if (!z4 || rr3Var3.u) {
                                        return;
                                    }
                                    if (n == null || !"other".equals(n.a) || n.b < 0.6f) {
                                        cl2 x0 = n != null ? DictationAsr.x0(rr3Var3.m, fArr, DictationLid.d) : null;
                                        if (x0 != null && !DictationAsr.P() && ((String) x0.c).indexOf(44) >= 0) {
                                            x0 = new cl2((yp3) x0.b, x0.o(), (List) x0.d, (byte) 8);
                                        }
                                        if (x0 == null) {
                                            x0 = rr3Var3.h();
                                        }
                                        if (x0 != null) {
                                            rr3Var3.n(x0.o());
                                            ug4.b("Dictation: tinyasr: starting after short pause with " + x0);
                                            rr3Var3.j(x0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                boolean z7 = rr3Var3.u;
                                if (z7 || z4 || i5 >= 1000) {
                                    String str3 = n.a;
                                    cl2 cl2Var = rr3Var3.m;
                                    cl2 z0 = z7 ? DictationAsr.z0(str3, cl2Var) : DictationAsr.A0(str3, cl2Var, false);
                                    if (z0 != null) {
                                        if (rr3Var3.u) {
                                            yp3 yp3Var = (yp3) z0.b;
                                            cl2 cl2Var2 = rr3Var3.m;
                                            if (yp3Var == ((yp3) cl2Var2.b) && ((String) z0.c).equals((String) cl2Var2.c)) {
                                                rr3Var3.w = true;
                                                String str4 = n.a;
                                                rr3Var3.H = str4;
                                                rr3Var3.n(str4);
                                                return;
                                            }
                                        }
                                        if (!rr3Var3.w || n.b >= 0.8f) {
                                            rr3Var3.w = true;
                                            String str5 = n.a;
                                            rr3Var3.H = str5;
                                            rr3Var3.n(str5);
                                            ug4.b("Dictation: tinyasr: switching to " + z0);
                                            rr3Var3.j(z0);
                                        }
                                    }
                                }
                            }
                        }
                    }, rr3Var.a(), bArr);
                    return;
                } else {
                    rr3Var.v = false;
                    return;
                }
            case 17:
                u04 u04Var = (u04) obj3;
                hyf hyfVar = (hyf) obj;
                r04 r04Var = ((r04[]) obj2)[0];
                StringBuilder sb = new StringBuilder();
                sb.append(hyfVar == null ? "🌤" : hyfVar.c);
                sb.append(" ");
                sb.append(hyfVar == null ? iyf.a() ? "24°C" : "72°F" : hyfVar.a());
                CharSequence m = oz3.m(sb.toString(), u04Var.b.getFontMetricsInt(), false, null, 0);
                TextPaint textPaint = r04Var.o.b;
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(m, textPaint, nm.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                r04Var.k = staticLayout;
                r04Var.l = staticLayout.getLineCount() > 0 ? r04Var.k.getLineWidth(0) : 0.0f;
                r04Var.m = r04Var.k.getLineCount() > 0 ? r04Var.k.getLineLeft(0) : 0.0f;
                r04Var.b = nm.O(17.6f) + r04Var.l;
                r04Var.c = nm.O(36.0f);
                u04Var.invalidate();
                u04Var.requestLayout();
                return;
            case 18:
                d24 d24Var = (d24) obj3;
                boolean[] zArr = (boolean[]) obj2;
                if (((TLRPC.TL_messages_stickerSet) obj) != null || zArr[0]) {
                    return;
                }
                zArr[0] = true;
                nm.h3(new c24(d24Var, 1 == true ? 1 : 0));
                return;
            case 19:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
                c04 c04Var = (c04) obj2;
                a2c a2cVar = (a2c) obj;
                if (a2cVar != null) {
                    linkedHashSet.addAll(a2cVar.document_id);
                }
                c04Var.run();
                return;
            case 20:
                u44 u44Var = (u44) obj3;
                v44 v44Var = u44Var.a;
                u54 u54Var = v44Var.J;
                zz6.e0(u54Var.g1).Y(u54Var.a1, v44Var.w, false, new fw2((Object) u44Var, obj2, obj, (byte) 9), apa.D || t9f.h(u54Var.g1).p(), false, true, false, 25);
                return;
            case 21:
                ArrayList arrayList2 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                v44 v44Var2 = ((u44) obj3).a;
                if (ConnectionsManager.getInstance(v44Var2.J.g1).getConnectionState() != 3) {
                    runnable.run();
                    return;
                } else {
                    v44Var2.F(runnable, arrayList2, false);
                    return;
                }
            case 22:
                o54 o54Var = (o54) obj3;
                Runnable runnable2 = (Runnable) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                int size = arrayList3.size();
                while (i < size) {
                    Object obj4 = arrayList3.get(i);
                    i++;
                    juc jucVar = (juc) obj4;
                    if (jucVar instanceof luc) {
                        arrayList = ((luc) jucVar).documents;
                    } else if (jucVar instanceof nuc) {
                        TLRPC.TL_messages_stickerSet n0 = zz6.e0(o54Var.x.U.g1).n0(zz6.c0(jucVar.set), Integer.valueOf(jucVar.set.hash), true, false, null);
                        arrayList = n0 != null ? n0.documents : null;
                    } else {
                        arrayList = jucVar.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        o54Var.n.add(new o44(jucVar, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 23:
                ie8 ie8Var = (ie8) obj2;
                Integer num2 = (Integer) obj;
                ik4 ik4Var = ((fk4) obj3).e;
                if (!ik4Var.getUserConfig().p()) {
                    ik4Var.showDialog(new dv8((e) ik4Var, 35, true));
                    return;
                }
                int intValue = num2.intValue();
                ik4Var.I = intValue;
                ie8Var.a(intValue, true);
                yj4 yj4Var = ik4Var.M;
                if (yj4Var != null) {
                    yj4Var.d(!ik4Var.getUserConfig().p() ? -1 : ik4Var.I, true);
                }
                ik4Var.t0(true);
                return;
            case 24:
                js4 js4Var = (js4) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                e eVar2 = (e) obj;
                if (js4Var.U1 != null || (js4Var.T1 instanceof p9d)) {
                    o41 I = v41.b0(eVar2).I(R.raw.folder_in, nm.X2(fj6.a0(null, null, 2131750544, js4Var.Z1)), arrayList4.size() <= 0 ? fj6.G(js4Var.b2.size(), "FolderLinkUpdatedSubtitle", new Object[0]) : fj6.G(arrayList4.size(), "FolderLinkUpdatedJoinedSubtitle", new Object[0]));
                    I.j = 5000;
                    I.j();
                    return;
                } else {
                    o41 I2 = v41.b0(eVar2).I(R.raw.contact_check, nm.X2(fj6.a0(null, null, 2131750596, js4Var.Z1)), fj6.G(arrayList4.size(), "FolderLinkAddedSubtitle", new Object[0]));
                    I2.j = 5000;
                    I2.j();
                    return;
                }
            case 25:
                x45 x45Var = (x45) obj3;
                ubf ubfVar = (ubf) obj2;
                Boolean bool3 = (Boolean) obj;
                if (ubfVar != null) {
                    ubfVar.a(bool3);
                }
                if (bool3.booleanValue()) {
                    x45Var.P0 = true;
                }
                x45Var.dismiss();
                return;
            case 26:
                sh7 sh7Var = (sh7) obj2;
                if (((Object[]) obj)[1] == ((y6b) obj3)) {
                    sh7Var.run();
                    return;
                }
                return;
            case 27:
                pa5 pa5Var = (pa5) obj3;
                try {
                    ((ubf) obj2).a((String) obj);
                    pa5Var.close();
                    return;
                } catch (Throwable th) {
                    pa5Var.close();
                    throw th;
                }
            case 28:
                ((pa5) obj3).close();
                ((fuf) obj2).a((String) obj);
                return;
            default:
                ((c) obj3).q.put((TL_wallet.walletTransaction) obj, (ubf) obj2);
                return;
        }
    }
}
