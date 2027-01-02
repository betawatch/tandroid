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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class aw1 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ aw1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:163:0x034e, code lost:
    
        if ((r1.intValue() - r4.F) >= 100) goto L152;
     */
    /* JADX WARN: Finally extract failed */
    @Override // xjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        n57 threadMessage;
        ArrayList<dsb> arrayList;
        byte b = this.a;
        int i = 0;
        final boolean z = true;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                float f = ChatActivityEnterView.s9;
                ((xjf) obj2).a((CharSequence) obj);
                hx1 hx1Var = chatActivityEnterView.I0;
                Editable text = hx1Var != null ? hx1Var.getText() : null;
                chatActivityEnterView.R6 = text != null ? text.toString() : null;
                return;
            case 1:
                Long l = (Long) obj;
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) ((kf1) obj3).b;
                long j = chatActivityEnterView2.I3;
                n57 n57Var = chatActivityEnterView2.L3;
                threadMessage = chatActivityEnterView2.getThreadMessage();
                s6a f2 = s6a.f((String) obj2, j, n57Var, threadMessage, null, false, null, null, null, true, 0, 0, null, false);
                ku1 ku1Var = chatActivityEnterView2.H3;
                f2.K = ku1Var != null ? ku1Var.h7() : null;
                f2.Q = chatActivityEnterView2.G8;
                f2.S = l.longValue();
                f2.T = chatActivityEnterView2.getSendMonoForumPeerId();
                f2.V = chatActivityEnterView2.getSendMessageSuggestionParams();
                u6a.B(chatActivityEnterView2.U).q0(f2);
                chatActivityEnterView2.setFieldText("");
                chatActivityEnterView2.q0.c();
                qw1 qw1Var = chatActivityEnterView2.N0;
                chatActivityEnterView2.G8 = 0L;
                qw1Var.setEffect(0L);
                return;
            case 2:
                f12 f12Var = (f12) obj3;
                u02 u02Var = (u02) obj2;
                xfe xfeVar = new xfe();
                int i2 = f12Var.Q2;
                xfeVar.bot = rd7.w1(i2).s1(u02Var.c.bot_id);
                xfeVar.enabled = true;
                xfeVar.write_allowed = true;
                ConnectionsManager.getInstance(i2).sendRequest(xfeVar, new ym(f12Var, u02Var, (byte) 18), 66);
                return;
            case 3:
                f12 f12Var2 = (f12) obj3;
                ((ku1) obj2).D5 = (s77) obj;
                boolean R0 = f12Var2.R0(true, 0, 0, f12Var2.Z1, f12Var2.w0());
                fx1 fx1Var = f12Var2.p1;
                if (fx1Var != null) {
                    fx1Var.f(!R0);
                    f12Var2.p1 = null;
                    return;
                }
                return;
            case 4:
                ((z12) obj3).getWebViewContainer().D((String) obj2, (String) obj, false);
                return;
            case 5:
                p12 p12Var = (p12) obj3;
                rd7 rd7Var = (rd7) obj2;
                Long l2 = (Long) obj;
                p12Var.x0 = false;
                w8d b2 = l2 != null ? rd7Var.b2(l2) : null;
                p12Var.w0 = b2;
                p12Var.y0 = b2 == null;
                if (b2 != null) {
                    p12Var.g0();
                    return;
                }
                return;
            case 6:
                o29 o29Var = (o29) obj2;
                f12 f12Var3 = ((x62) obj3).d;
                p29 f3 = p29.f(f12Var3.Q2);
                long k0 = f12Var3.k0();
                int i3 = f3.a;
                gfe gfeVar = new gfe();
                gfeVar.peer = rd7.w1(i3).n1(k0);
                gfeVar.shortcut_id = o29Var.a;
                hg7 c0 = hg7.c0(i3);
                c0.a.b(new mr8((Object) f3, (Object) c0, (Object) o29Var, (Object) gfeVar, (byte) 9));
                f12Var3.dismiss();
                return;
            case 7:
                xjc xjcVar = (xjc) obj2;
                String str = (String) obj;
                ni9 ni9Var = ((k72) obj3).N;
                if (xjcVar != null) {
                    xjcVar.source = str;
                    ni9Var.j3.O(false);
                    return;
                } else {
                    xjc xjcVar2 = new xjc();
                    xjcVar2.source = str;
                    ni9Var.W1(xjcVar2);
                    return;
                }
            case 8:
                y72 y72Var = (y72) obj3;
                gi7 gi7Var = y72Var.f;
                gi7Var.v(((mbd) obj2).settings.intensity, ((b4g) obj).a);
                gi7Var.w(gi7Var.f());
                View view = y72Var.b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 9:
                dn2 dn2Var = (dn2) obj3;
                dn2Var.getClass();
                dn2Var.g0(((jlb) obj2).id, ((Boolean) obj).booleanValue());
                return;
            case 10:
                dn2 dn2Var2 = (dn2) obj3;
                dn2Var2.getClass();
                dn2Var2.e0((String) obj2, ((Boolean) obj).booleanValue());
                return;
            case 11:
                jo2 jo2Var = (jo2) obj3;
                jo2Var.B0((jlb) obj2, jo2Var.n1, ((Boolean) obj).booleanValue());
                return;
            case 12:
                aw2 aw2Var = (aw2) obj3;
                e eVar = (e) obj2;
                Long l3 = (Long) obj;
                Bundle bundle = new Bundle();
                if (l3.longValue() >= 0) {
                    bundle.putLong("user_id", l3.longValue());
                } else {
                    bundle.putLong("chat_id", -l3.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle, null));
                aw2Var.d();
                return;
            case 13:
                o1 o1Var = (o1) obj3;
                Boolean bool = (Boolean) obj;
                ((xjf) obj2).a(bool);
                if (bool.booleanValue()) {
                    ((aw2) o1Var.b).d();
                    return;
                }
                return;
            case 14:
                r83 r83Var = (r83) obj3;
                String str2 = (String) obj2;
                Boolean bool2 = (Boolean) obj;
                View view2 = r83Var.fragmentView;
                if (view2 == null || !view2.isAttachedToWindow() || r83Var.isRemovingFromStack()) {
                    return;
                }
                d41.b0(r83Var).Q(bool2.booleanValue() ? R.raw.done : R.raw.error, 36, str2.concat(bool2.booleanValue() ? " SIM report sent" : " SIM report failed")).j();
                return;
            case 15:
                dk3 dk3Var = (dk3) obj3;
                Activity activity = (Activity) obj2;
                if (((Boolean) obj).booleanValue()) {
                    return;
                }
                dk3Var.showDialog(new tr7(activity, !s6i.a(), new vh3(activity, (byte) 0)));
                return;
            case 16:
                final qo3 qo3Var = (qo3) obj3;
                byte[] bArr = (byte[]) obj2;
                Integer num = (Integer) obj;
                so3 so3Var = qo3Var.b;
                if (so3Var.i || so3Var.h) {
                    so3Var.v = false;
                    return;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (num.intValue() > 0 && (so3Var.G == 0 || num.intValue() - so3Var.E >= 100)) {
                    so3Var.G = elapsedRealtime;
                }
                int i4 = so3Var.z;
                int[] iArr = so3.O;
                final boolean z2 = i4 >= 0 && i4 < 4 && num.intValue() >= iArr[so3Var.z];
                final boolean z3 = num.intValue() >= iArr[0] && num.intValue() - so3Var.E < 100 && num.intValue() - so3Var.F >= 100;
                if (!so3Var.u && num.intValue() > 0 && num.intValue() < iArr[0]) {
                    long j2 = so3Var.G;
                    if (j2 > 0) {
                        if (elapsedRealtime - j2 >= 2000) {
                            break;
                        }
                    }
                }
                z = false;
                so3Var.E = num.intValue();
                if (z2 || z3 || z) {
                    DictationLid.j(0, new zn3() { // from class: po3
                        @Override // zn3
                        public final void e(int i5, long j3, float[] fArr) {
                            qo3 qo3Var2 = qo3.this;
                            boolean z4 = z;
                            boolean z5 = z3;
                            boolean z6 = z2;
                            so3 so3Var2 = qo3Var2.b;
                            so3Var2.v = false;
                            if (fArr != null) {
                                so3Var2.F = i5;
                                so3Var2.H = fArr;
                                int i6 = 0;
                                while (true) {
                                    int[] iArr2 = so3.O;
                                    if (i6 >= 4) {
                                        i6 = 4;
                                        break;
                                    } else if (iArr2[i6] > i5) {
                                        break;
                                    } else {
                                        i6++;
                                    }
                                }
                                so3Var2.z = i6;
                                s98.q(z4 ? "after a short pause" : (!z5 || z6) ? "at a step" : "after a pause", new StringBuilder("Dictation: tinyasr: tinylid "));
                                so3 so3Var3 = qo3Var2.b;
                                if (so3Var3.i || so3Var3.h) {
                                    return;
                                }
                                if (DictationAsr.X()) {
                                    so3Var3.d.g(DictationLid.d, fArr, i5);
                                }
                                float i7 = DictationLid.i(i5);
                                if (z4) {
                                    i7 = Math.min(0.6f, i7);
                                }
                                ao3 n = DictationLid.n(i7, fArr);
                                xc4.b("Dictation: tinyasr: tinylid " + i5 + " ms speech in " + j3 + " ms: " + n + " (route " + so3Var3.m + ")");
                                if (n == null || !n.c) {
                                    if (!z4 || so3Var3.u) {
                                        return;
                                    }
                                    if (n == null || !"other".equals(n.a) || n.b < 0.6f) {
                                        qg2 x0 = n != null ? DictationAsr.x0(DictationLid.d, fArr, so3Var3.m, false, 0.4f) : null;
                                        if (x0 == null) {
                                            x0 = so3Var3.h();
                                        }
                                        if (x0 != null) {
                                            so3Var3.n((String) x0.c);
                                            xc4.b("Dictation: tinyasr: starting after short pause with " + x0);
                                            so3Var3.j(x0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                boolean z7 = so3Var3.u;
                                if (z7 || z4 || i5 >= 1000) {
                                    String str3 = n.a;
                                    qg2 qg2Var = so3Var3.m;
                                    qg2 y0 = z7 ? DictationAsr.y0(str3, qg2Var) : DictationAsr.z0(str3, qg2Var, false);
                                    if (y0 != null) {
                                        if (so3Var3.u && y0.K(so3Var3.m)) {
                                            so3Var3.w = true;
                                            String str4 = n.a;
                                            so3Var3.I = str4;
                                            so3Var3.n(str4);
                                            return;
                                        }
                                        if (!so3Var3.w || n.b >= 0.8f) {
                                            so3Var3.w = true;
                                            String str5 = n.a;
                                            so3Var3.I = str5;
                                            so3Var3.n(str5);
                                            xc4.b("Dictation: tinyasr: switching to " + y0);
                                            so3Var3.j(y0);
                                        }
                                    }
                                }
                            }
                        }
                    }, so3Var.a(), bArr);
                    return;
                } else {
                    so3Var.v = false;
                    return;
                }
            case 17:
                qx3 qx3Var = (qx3) obj3;
                w5g w5gVar = (w5g) obj;
                nx3 nx3Var = ((nx3[]) obj2)[0];
                StringBuilder sb = new StringBuilder();
                sb.append(w5gVar == null ? "🌤" : w5gVar.c);
                sb.append(" ");
                sb.append(w5gVar == null ? ofi.a() ? "24°C" : "72°F" : w5gVar.a());
                CharSequence m = lw3.m(sb.toString(), qx3Var.b.getFontMetricsInt(), false, null, 0);
                TextPaint textPaint = nx3Var.o.b;
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(m, textPaint, pm.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                nx3Var.k = staticLayout;
                nx3Var.l = staticLayout.getLineCount() > 0 ? nx3Var.k.getLineWidth(0) : 0.0f;
                nx3Var.m = nx3Var.k.getLineCount() > 0 ? nx3Var.k.getLineLeft(0) : 0.0f;
                nx3Var.b = pm.O(17.6f) + nx3Var.l;
                nx3Var.c = pm.O(36.0f);
                qx3Var.invalidate();
                qx3Var.requestLayout();
                return;
            case 18:
                uy3 uy3Var = (uy3) obj3;
                boolean[] zArr = (boolean[]) obj2;
                if (((jpd) obj) != null || zArr[0]) {
                    return;
                }
                zArr[0] = true;
                pm.h3(new ty3(uy3Var, 1 == true ? 1 : 0));
                return;
            case 19:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
                yw3 yw3Var = (yw3) obj2;
                vtb vtbVar = (vtb) obj;
                if (vtbVar != null) {
                    linkedHashSet.addAll(vtbVar.document_id);
                }
                yw3Var.run();
                return;
            case 20:
                zq3 zq3Var = (zq3) obj3;
                h14 h14Var = (h14) zq3Var.b;
                d24 d24Var = h14Var.J;
                ut6.e0(d24Var.g1).Y(d24Var.a1, h14Var.w, false, new st2((Object) zq3Var, obj2, obj, (byte) 9), yda.D || yhf.h(d24Var.g1).p(), false, true, false, 25);
                return;
            case 21:
                ArrayList arrayList2 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                h14 h14Var2 = (h14) ((zq3) obj3).b;
                if (ConnectionsManager.getInstance(h14Var2.J.g1).getConnectionState() != 3) {
                    runnable.run();
                    return;
                } else {
                    h14Var2.F(runnable, arrayList2, false);
                    return;
                }
            case 22:
                y14 y14Var = (y14) obj3;
                Runnable runnable2 = (Runnable) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                int size = arrayList3.size();
                while (i < size) {
                    Object obj4 = arrayList3.get(i);
                    i++;
                    vzc vzcVar = (vzc) obj4;
                    if (vzcVar instanceof xzc) {
                        arrayList = ((xzc) vzcVar).documents;
                    } else if (vzcVar instanceof a0d) {
                        jpd n0 = ut6.e0(y14Var.x.U.g1).n0(ut6.c0(vzcVar.set), Integer.valueOf(vzcVar.set.hash), true, false, null);
                        arrayList = n0 != null ? n0.documents : null;
                    } else {
                        arrayList = vzcVar.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        y14Var.n.add(new c14(vzcVar, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 23:
                y68 y68Var = (y68) obj2;
                Integer num2 = (Integer) obj;
                fg4 fg4Var = (fg4) ((z71) obj3).f;
                if (!fg4Var.getUserConfig().p()) {
                    fg4Var.showDialog(new gn8((e) fg4Var, 35, true));
                    return;
                }
                int intValue = num2.intValue();
                fg4Var.I = intValue;
                y68Var.a(intValue, true);
                yf4 yf4Var = fg4Var.M;
                if (yf4Var != null) {
                    yf4Var.d(!fg4Var.getUserConfig().p() ? -1 : fg4Var.I, true);
                }
                fg4Var.t0(true);
                return;
            case 24:
                bo4 bo4Var = (bo4) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                e eVar2 = (e) obj;
                if (bo4Var.U1 != null || (bo4Var.T1 instanceof vhd)) {
                    w31 I = d41.b0(eVar2).I(R.raw.folder_in, pm.X2(md6.a0(null, null, 2131750544, bo4Var.Z1)), arrayList4.size() <= 0 ? md6.G(bo4Var.b2.size(), "FolderLinkUpdatedSubtitle", new Object[0]) : md6.G(arrayList4.size(), "FolderLinkUpdatedJoinedSubtitle", new Object[0]));
                    I.j = 5000;
                    I.j();
                    return;
                } else {
                    w31 I2 = d41.b0(eVar2).I(R.raw.contact_check, pm.X2(md6.a0(null, null, 2131750596, bo4Var.Z1)), md6.G(arrayList4.size(), "FolderLinkAddedSubtitle", new Object[0]));
                    I2.j = 5000;
                    I2.j();
                    return;
                }
            case 25:
                h05 h05Var = (h05) obj3;
                xjf xjfVar = (xjf) obj2;
                Boolean bool3 = (Boolean) obj;
                if (xjfVar != null) {
                    xjfVar.a(bool3);
                }
                if (bool3.booleanValue()) {
                    h05Var.P0 = true;
                }
                h05Var.dismiss();
                return;
            case 26:
                sa7 sa7Var = (sa7) obj2;
                if (((Object[]) obj)[1] == ((eva) obj3)) {
                    sa7Var.run();
                    return;
                }
                return;
            case 27:
                z55 z55Var = (z55) obj3;
                try {
                    ((xjf) obj2).a((String) obj);
                    z55Var.close();
                    return;
                } catch (Throwable th) {
                    z55Var.close();
                    throw th;
                }
            case 28:
                ((z55) obj3).close();
                ((z1g) obj2).a((String) obj);
                return;
            default:
                ((c) obj3).q.put((TL_wallet.walletTransaction) obj, (xjf) obj2);
                return;
        }
    }
}
