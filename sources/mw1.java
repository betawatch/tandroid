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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class mw1 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mw1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:163:0x034a, code lost:
    
        if ((r1.intValue() - r4.E) >= 100) goto L152;
     */
    /* JADX WARN: Finally extract failed */
    @Override // yjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        z77 threadMessage;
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
                ((yjf) obj2).a((CharSequence) obj);
                ux1 ux1Var = chatActivityEnterView.I0;
                Editable text = ux1Var != null ? ux1Var.getText() : null;
                chatActivityEnterView.R6 = text != null ? text.toString() : null;
                return;
            case 1:
                Long l = (Long) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((tx1) obj3).a;
                long j = chatActivityEnterView2.I3;
                z77 z77Var = chatActivityEnterView2.L3;
                threadMessage = chatActivityEnterView2.getThreadMessage();
                fba d = fba.d((String) obj2, j, z77Var, threadMessage, null, false, null, null, null, true, 0, 0, null, false);
                wu1 wu1Var = chatActivityEnterView2.H3;
                d.K = wu1Var != null ? wu1Var.h7() : null;
                d.Q = chatActivityEnterView2.G8;
                d.S = l.longValue();
                d.T = chatActivityEnterView2.getSendMonoForumPeerId();
                d.V = chatActivityEnterView2.getSendMessageSuggestionParams();
                hba.B(chatActivityEnterView2.U).q0(d);
                chatActivityEnterView2.setFieldText("");
                chatActivityEnterView2.q0.c();
                cx1 cx1Var = chatActivityEnterView2.N0;
                chatActivityEnterView2.G8 = 0L;
                cx1Var.setEffect(0L);
                return;
            case 2:
                s12 s12Var = (s12) obj3;
                h12 h12Var = (h12) obj2;
                pfe pfeVar = new pfe();
                int i2 = s12Var.Q2;
                pfeVar.bot = gg7.w1(i2).s1(h12Var.c.bot_id);
                pfeVar.enabled = true;
                pfeVar.write_allowed = true;
                ConnectionsManager.getInstance(i2).sendRequest(pfeVar, new ym(s12Var, h12Var, (byte) 18), 66);
                return;
            case 3:
                s12 s12Var2 = (s12) obj3;
                ((wu1) obj2).D5 = (ha7) obj;
                boolean R0 = s12Var2.R0(true, 0, 0, s12Var2.Z1, s12Var2.v0());
                rx1 rx1Var = s12Var2.p1;
                if (rx1Var != null) {
                    rx1Var.f(!R0);
                    s12Var2.p1 = null;
                    return;
                }
                return;
            case 4:
                ((m22) obj3).getWebViewContainer().D((String) obj2, (String) obj, false);
                return;
            case 5:
                c22 c22Var = (c22) obj3;
                gg7 gg7Var = (gg7) obj2;
                Long l2 = (Long) obj;
                c22Var.x0 = false;
                s8d b2 = l2 != null ? gg7Var.b2(l2) : null;
                c22Var.w0 = b2;
                c22Var.y0 = b2 == null;
                if (b2 != null) {
                    c22Var.f0();
                    return;
                }
                return;
            case 6:
                b69 b69Var = (b69) obj2;
                s12 s12Var3 = ((n72) obj3).d;
                c69 f2 = c69.f(s12Var3.Q2);
                long j0 = s12Var3.j0();
                int i3 = f2.a;
                yee yeeVar = new yee();
                yeeVar.peer = gg7.w1(i3).n1(j0);
                yeeVar.shortcut_id = b69Var.a;
                wi7 c0 = wi7.c0(i3);
                c0.a.b(new pu8((Object) f2, (Object) c0, (Object) b69Var, (Object) yeeVar, (byte) 9));
                s12Var3.dismiss();
                return;
            case 7:
                flc flcVar = (flc) obj2;
                String str = (String) obj;
                om9 om9Var = ((b82) obj3).N;
                if (flcVar != null) {
                    flcVar.source = str;
                    om9Var.j3.O(false);
                    return;
                } else {
                    flc flcVar2 = new flc();
                    flcVar2.source = str;
                    om9Var.W1(flcVar2);
                    return;
                }
            case 8:
                p82 p82Var = (p82) obj3;
                vk7 vk7Var = p82Var.f;
                vk7Var.v(((ibd) obj2).settings.intensity, ((e4g) obj).a);
                vk7Var.w(vk7Var.f());
                View view = p82Var.b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 9:
                zn2 zn2Var = (zn2) obj3;
                zn2Var.getClass();
                zn2Var.f0(((iqb) obj2).id, ((Boolean) obj).booleanValue());
                return;
            case 10:
                zn2 zn2Var2 = (zn2) obj3;
                zn2Var2.getClass();
                zn2Var2.e0((String) obj2, ((Boolean) obj).booleanValue());
                return;
            case 11:
                fp2 fp2Var = (fp2) obj3;
                fp2Var.A0((iqb) obj2, fp2Var.n1, ((Boolean) obj).booleanValue());
                return;
            case 12:
                zw2 zw2Var = (zw2) obj3;
                e eVar = (e) obj2;
                Long l3 = (Long) obj;
                Bundle bundle = new Bundle();
                if (l3.longValue() >= 0) {
                    bundle.putLong("user_id", l3.longValue());
                } else {
                    bundle.putLong("chat_id", -l3.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle, null));
                zw2Var.d();
                return;
            case 13:
                ww2 ww2Var = (ww2) obj3;
                Boolean bool = (Boolean) obj;
                ((yjf) obj2).a(bool);
                if (bool.booleanValue()) {
                    ww2Var.a.d();
                    return;
                }
                return;
            case 14:
                w93 w93Var = (w93) obj3;
                String str2 = (String) obj2;
                Boolean bool2 = (Boolean) obj;
                View view2 = w93Var.fragmentView;
                if (view2 == null || !view2.isAttachedToWindow() || w93Var.isRemovingFromStack()) {
                    return;
                }
                j41.b0(w93Var).Q(bool2.booleanValue() ? R.raw.done : R.raw.error, 36, str2.concat(bool2.booleanValue() ? " SIM report sent" : " SIM report failed")).j();
                return;
            case 15:
                jl3 jl3Var = (jl3) obj3;
                Activity activity = (Activity) obj2;
                if (((Boolean) obj).booleanValue()) {
                    return;
                }
                jl3Var.showDialog(new gu7(activity, !l6i.a(), new yi3(activity, (byte) 0)));
                return;
            case 16:
                final zp3 zp3Var = (zp3) obj3;
                byte[] bArr = (byte[]) obj2;
                Integer num = (Integer) obj;
                bq3 bq3Var = zp3Var.b;
                if (bq3Var.i || bq3Var.h) {
                    bq3Var.v = false;
                    return;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (num.intValue() > 0 && (bq3Var.F == 0 || num.intValue() - bq3Var.D >= 100)) {
                    bq3Var.F = elapsedRealtime;
                }
                int i4 = bq3Var.z;
                int[] iArr = bq3.N;
                final boolean z2 = i4 >= 0 && i4 < 4 && num.intValue() >= iArr[bq3Var.z];
                final boolean z3 = num.intValue() >= iArr[0] && num.intValue() - bq3Var.D < 100 && num.intValue() - bq3Var.E >= 100;
                if (!bq3Var.u && num.intValue() > 0 && num.intValue() < iArr[0]) {
                    long j2 = bq3Var.F;
                    if (j2 > 0) {
                        if (elapsedRealtime - j2 >= 2000) {
                            break;
                        }
                    }
                }
                z = false;
                bq3Var.D = num.intValue();
                if (z2 || z3 || z) {
                    DictationLid.j(0, new ip3() { // from class: yp3
                        @Override // ip3
                        public final void d(int i5, long j3, float[] fArr) {
                            zp3 zp3Var2 = zp3.this;
                            boolean z4 = z;
                            boolean z5 = z3;
                            boolean z6 = z2;
                            bq3 bq3Var2 = zp3Var2.b;
                            bq3Var2.v = false;
                            if (fArr != null) {
                                bq3Var2.E = i5;
                                bq3Var2.G = fArr;
                                int i6 = 0;
                                while (true) {
                                    int[] iArr2 = bq3.N;
                                    if (i6 >= 4) {
                                        i6 = 4;
                                        break;
                                    } else if (iArr2[i6] > i5) {
                                        break;
                                    } else {
                                        i6++;
                                    }
                                }
                                bq3Var2.z = i6;
                                dd8.q(z4 ? "after a short pause" : (!z5 || z6) ? "at a step" : "after a pause", new StringBuilder("Dictation: tinyasr: tinylid "));
                                bq3 bq3Var3 = zp3Var2.b;
                                if (bq3Var3.i || bq3Var3.h) {
                                    return;
                                }
                                if (DictationAsr.Y()) {
                                    bq3Var3.d.g(DictationLid.d, fArr, i5);
                                }
                                float i7 = DictationLid.i(i5);
                                if (z4) {
                                    i7 = Math.min(0.6f, i7);
                                }
                                jp3 n = DictationLid.n(i7, fArr);
                                qe4.b("Dictation: tinyasr: tinylid " + i5 + " ms speech in " + j3 + " ms: " + n + " (route " + bq3Var3.m + ")");
                                if (n == null || !n.c) {
                                    if (!z4 || bq3Var3.u) {
                                        return;
                                    }
                                    if (n == null || !"other".equals(n.a) || n.b < 0.6f) {
                                        oh2 x0 = n != null ? DictationAsr.x0(bq3Var3.m, fArr, DictationLid.d) : null;
                                        if (x0 != null && !DictationAsr.P() && ((String) x0.c).indexOf(44) >= 0) {
                                            x0 = new oh2((io3) x0.b, x0.o(), (List) x0.d, (byte) 10);
                                        }
                                        if (x0 == null) {
                                            x0 = bq3Var3.h();
                                        }
                                        if (x0 != null) {
                                            bq3Var3.n(x0.o());
                                            qe4.b("Dictation: tinyasr: starting after short pause with " + x0);
                                            bq3Var3.j(x0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                boolean z7 = bq3Var3.u;
                                if (z7 || z4 || i5 >= 1000) {
                                    String str3 = n.a;
                                    oh2 oh2Var = bq3Var3.m;
                                    oh2 z0 = z7 ? DictationAsr.z0(str3, oh2Var) : DictationAsr.A0(str3, oh2Var, false);
                                    if (z0 != null) {
                                        if (bq3Var3.u) {
                                            io3 io3Var = (io3) z0.b;
                                            oh2 oh2Var2 = bq3Var3.m;
                                            if (io3Var == ((io3) oh2Var2.b) && ((String) z0.c).equals((String) oh2Var2.c)) {
                                                bq3Var3.w = true;
                                                String str4 = n.a;
                                                bq3Var3.H = str4;
                                                bq3Var3.n(str4);
                                                return;
                                            }
                                        }
                                        if (!bq3Var3.w || n.b >= 0.8f) {
                                            bq3Var3.w = true;
                                            String str5 = n.a;
                                            bq3Var3.H = str5;
                                            bq3Var3.n(str5);
                                            qe4.b("Dictation: tinyasr: switching to " + z0);
                                            bq3Var3.j(z0);
                                        }
                                    }
                                }
                            }
                        }
                    }, bq3Var.a(), bArr);
                    return;
                } else {
                    bq3Var.v = false;
                    return;
                }
            case 17:
                dz3 dz3Var = (dz3) obj3;
                a6g a6gVar = (a6g) obj;
                az3 az3Var = ((az3[]) obj2)[0];
                StringBuilder sb = new StringBuilder();
                sb.append(a6gVar == null ? "🌤" : a6gVar.c);
                sb.append(" ");
                sb.append(a6gVar == null ? xei.a() ? "24°C" : "72°F" : a6gVar.a());
                CharSequence m = wx3.m(sb.toString(), dz3Var.b.getFontMetricsInt(), false, null, 0);
                TextPaint textPaint = az3Var.o.b;
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(m, textPaint, pm.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                az3Var.k = staticLayout;
                az3Var.l = staticLayout.getLineCount() > 0 ? az3Var.k.getLineWidth(0) : 0.0f;
                az3Var.m = az3Var.k.getLineCount() > 0 ? az3Var.k.getLineLeft(0) : 0.0f;
                az3Var.b = pm.O(17.6f) + az3Var.l;
                az3Var.c = pm.O(36.0f);
                dz3Var.invalidate();
                dz3Var.requestLayout();
                return;
            case 18:
                j04 j04Var = (j04) obj3;
                boolean[] zArr = (boolean[]) obj2;
                if (((dpd) obj) != null || zArr[0]) {
                    return;
                }
                zArr[0] = true;
                pm.h3(new i04(j04Var, 1 == true ? 1 : 0));
                return;
            case 19:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
                ly3 ly3Var = (ly3) obj2;
                pwb pwbVar = (pwb) obj;
                if (pwbVar != null) {
                    linkedHashSet.addAll(pwbVar.document_id);
                }
                ly3Var.run();
                return;
            case 20:
                y24 y24Var = (y24) obj3;
                z24 z24Var = y24Var.a;
                w34 w34Var = z24Var.J;
                cw6.e0(w34Var.g1).Y(w34Var.a1, z24Var.w, false, new qu2((Object) y24Var, obj2, obj, (byte) 9), oia.D || zhf.h(w34Var.g1).p(), false, true, false, 25);
                return;
            case 21:
                ArrayList arrayList2 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                z24 z24Var2 = ((y24) obj3).a;
                if (ConnectionsManager.getInstance(z24Var2.J.g1).getConnectionState() != 3) {
                    runnable.run();
                    return;
                } else {
                    z24Var2.F(runnable, arrayList2, false);
                    return;
                }
            case 22:
                r34 r34Var = (r34) obj3;
                Runnable runnable2 = (Runnable) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                int size = arrayList3.size();
                while (i < size) {
                    Object obj4 = arrayList3.get(i);
                    i++;
                    szc szcVar = (szc) obj4;
                    if (szcVar instanceof uzc) {
                        arrayList = ((uzc) szcVar).documents;
                    } else if (szcVar instanceof xzc) {
                        dpd n0 = cw6.e0(r34Var.x.U.g1).n0(cw6.c0(szcVar.set), Integer.valueOf(szcVar.set.hash), true, false, null);
                        arrayList = n0 != null ? n0.documents : null;
                    } else {
                        arrayList = szcVar.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        r34Var.n.add(new t24(szcVar, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 23:
                r98 r98Var = (r98) obj2;
                Integer num2 = (Integer) obj;
                yh4 yh4Var = (yh4) ((f81) obj3).f;
                if (!yh4Var.getUserConfig().p()) {
                    yh4Var.showDialog(new gq8((e) yh4Var, 35, true));
                    return;
                }
                int intValue = num2.intValue();
                yh4Var.I = intValue;
                r98Var.a(intValue, true);
                rh4 rh4Var = yh4Var.M;
                if (rh4Var != null) {
                    rh4Var.d(!yh4Var.getUserConfig().p() ? -1 : yh4Var.I, true);
                }
                yh4Var.s0(true);
                return;
            case 24:
                vp4 vp4Var = (vp4) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                e eVar2 = (e) obj;
                if (vp4Var.U1 != null || (vp4Var.T1 instanceof rhd)) {
                    c41 I = j41.b0(eVar2).I(R.raw.folder_in, pm.X2(rf6.a0(null, null, 2131750544, vp4Var.Z1)), arrayList4.size() <= 0 ? rf6.G(vp4Var.b2.size(), "FolderLinkUpdatedSubtitle", new Object[0]) : rf6.G(arrayList4.size(), "FolderLinkUpdatedJoinedSubtitle", new Object[0]));
                    I.j = 5000;
                    I.j();
                    return;
                } else {
                    c41 I2 = j41.b0(eVar2).I(R.raw.contact_check, pm.X2(rf6.a0(null, null, 2131750596, vp4Var.Z1)), rf6.G(arrayList4.size(), "FolderLinkAddedSubtitle", new Object[0]));
                    I2.j = 5000;
                    I2.j();
                    return;
                }
            case 25:
                d25 d25Var = (d25) obj3;
                yjf yjfVar = (yjf) obj2;
                Boolean bool3 = (Boolean) obj;
                if (yjfVar != null) {
                    yjfVar.a(bool3);
                }
                if (bool3.booleanValue()) {
                    d25Var.P0 = true;
                }
                d25Var.dismiss();
                return;
            case 26:
                fd7 fd7Var = (fd7) obj2;
                if (((Object[]) obj)[1] == ((c0b) obj3)) {
                    fd7Var.run();
                    return;
                }
                return;
            case 27:
                v75 v75Var = (v75) obj3;
                try {
                    ((yjf) obj2).a((String) obj);
                    v75Var.close();
                    return;
                } catch (Throwable th) {
                    v75Var.close();
                    throw th;
                }
            case 28:
                ((v75) obj3).close();
                ((d2g) obj2).a((String) obj);
                return;
            default:
                ((c) obj3).q.put((TL_wallet.walletTransaction) obj, (yjf) obj2);
                return;
        }
    }
}
