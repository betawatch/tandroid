// default package

import android.app.Activity;
import android.content.Intent;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pg1 implements ac2 {
    public final /* synthetic */ tg1 a;

    public pg1(tg1 tg1Var) {
        this.a = tg1Var;
    }

    @Override // ac2
    public final boolean B0(long j) {
        return false;
    }

    @Override // ac2
    public final boolean F1(pn pnVar) {
        return false;
    }

    @Override // ac2
    public final void G(hc2 hc2Var, int i, float f, float f2, boolean z) {
        z77 z77Var = hc2Var.getMessageObject().C;
        long E0 = z77.E0(z77Var.k);
        vg1 vg1Var = this.a.n;
        if (E0 == (-vg1Var.f.id)) {
            for (int i2 = 0; i2 < vg1Var.t0.size(); i2++) {
                z77 z77Var2 = (z77) vg1Var.t0.get(i2);
                if (z77Var2 != null && z77Var2.U != na2.b && z77Var2.Q1() == z77Var.Q1()) {
                    vg1Var.k1(z77Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", vg1Var.f.id);
        bundle.putInt("message_id", z77Var.Q1());
        vg1Var.presentFragment(new wu1(bundle));
    }

    @Override // ac2
    public final boolean H() {
        return false;
    }

    @Override // ac2
    public final boolean H1(hc2 hc2Var, s8d s8dVar) {
        int i;
        int i2;
        ud0 b;
        vg1 vg1Var = this.a.n;
        if (s8dVar != null) {
            long j = s8dVar.id;
            i = ((e) vg1Var).currentAccount;
            if (j != zhf.h(i).e()) {
                zd0[] zd0VarArr = {zd0.d, zd0.h};
                t8d c2 = vg1Var.getMessagesController().c2(s8dVar.id);
                if (c2 != null) {
                    b = ud0.c(s8dVar, c2, zd0VarArr);
                } else {
                    i2 = ((e) vg1Var).classGuid;
                    b = ud0.b(s8dVar, i2, zd0VarArr);
                }
                if (gk4.j(b)) {
                    gk4.u().X((ViewGroup) vg1Var.fragmentView, vg1Var.getResourceProvider(), b, new o11(this, hc2Var, s8dVar));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ac2
    public final void J(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
        tcd tcdVar;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        vg1 vg1Var = this.a.n;
        if (characterStyle != null) {
            z77 messageObject = hc2Var.getMessageObject();
            if (characterStyle instanceof dff) {
                ((dff) characterStyle).a();
                if (pm.H3()) {
                    Toast.makeText(vg1Var.getParentActivity(), rf6.M0(2131743607, null), 0).show();
                    return;
                }
                return;
            }
            if (characterStyle instanceof hff) {
                Long B = Utilities.B(((hff) characterStyle).getURL());
                long longValue = B.longValue();
                if (longValue > 0) {
                    i4 = ((e) vg1Var).currentAccount;
                    s8d b2 = gg7.w1(i4).b2(B);
                    if (b2 != null) {
                        i5 = ((e) vg1Var).currentAccount;
                        gg7.w1(i5).N3(b2, null, vg1Var, 0);
                        return;
                    }
                    return;
                }
                i2 = ((e) vg1Var).currentAccount;
                iqb O0 = gg7.w1(i2).O0(Long.valueOf(-longValue));
                if (O0 != null) {
                    i3 = ((e) vg1Var).currentAccount;
                    gg7.w1(i3).N3(null, O0, vg1Var, 0);
                    return;
                }
                return;
            }
            if (characterStyle instanceof eff) {
                String url = ((eff) characterStyle).getURL();
                if (url.startsWith("@")) {
                    i = ((e) vg1Var).currentAccount;
                    gg7.w1(i).M3(url.substring(1), vg1Var, 0, null);
                    return;
                } else {
                    if (url.startsWith("#")) {
                        jl3 jl3Var = new jl3(null);
                        jl3Var.s2 = url;
                        vg1Var.presentFragment(jl3Var);
                        return;
                    }
                    return;
                }
            }
            String url2 = ((URLSpan) characterStyle).getURL();
            if (z) {
                sy0 j = qp8.j(vg1Var.getParentActivity(), false, 1, null);
                j.R = url2;
                j.S = false;
                CharSequence[] charSequenceArr = {rf6.M0(2131747349, null), rf6.M0(2131751690, null)};
                cj cjVar = new cj((Object) this, (Object) url2, (byte) 2);
                j.O = charSequenceArr;
                j.N = cjVar;
                vg1Var.showDialog(j);
                return;
            }
            if (characterStyle instanceof gff) {
                String url3 = ((gff) characterStyle).getURL();
                if (j4h.h(url3)) {
                    j4h.q(vg1Var.getParentActivity(), url3, true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vg1Var.getParentActivity());
                String M0 = rf6.M0(2131747311, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.a0(null, null, 2131747314, url3);
                alertDialog$Builder.j(rf6.M0(2131747349, null), new o11((Object) vg1Var, (Object) url3, (byte) 6));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                vg1Var.showDialog(bfVar);
                return;
            }
            mfc mfcVar = messageObject.k.media;
            if ((mfcVar instanceof ogc) && (tcdVar = mfcVar.webpage) != null && tcdVar.cached_page != null) {
                String lowerCase = url2.toLowerCase();
                String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                if ((j4h.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(messageObject) == null) {
                        vg1Var.createArticleViewer(false).L(messageObject, null, null, null);
                        return;
                    }
                    return;
                }
            }
            j4h.q(vg1Var.getParentActivity(), url2, true);
        }
    }

    @Override // ac2
    public final boolean K() {
        return false;
    }

    @Override // ac2
    public final void L0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        z77 messageObject = hc2Var.getMessageObject();
        vg1 vg1Var = this.a.n;
        if (vg1Var.u0.contains(Long.valueOf(messageObject.T))) {
            vg1Var.u0.remove(Long.valueOf(messageObject.T));
        } else {
            vg1Var.u0.add(Long.valueOf(messageObject.T));
        }
        vg1Var.i1(true);
        vg1Var.W0();
        vg1Var.I.f();
    }

    @Override // ac2
    public final mj8 L1() {
        return null;
    }

    @Override // ac2
    public final int M() {
        return 0;
    }

    @Override // ac2
    public final boolean N1(long j) {
        return false;
    }

    @Override // ac2
    public final int O(hc2 hc2Var) {
        return 0;
    }

    @Override // ac2
    public final boolean Q0(hc2 hc2Var, p1d p1dVar) {
        return false;
    }

    @Override // ac2
    public final void Q1(hc2 hc2Var, s8d s8dVar, float f, float f2) {
        int i;
        if (s8dVar != null) {
            long j = s8dVar.id;
            i = ((e) this.a.n).currentAccount;
            if (j != zhf.h(i).e()) {
                a(s8dVar);
            }
        }
    }

    @Override // ac2
    public final fv1 R() {
        return null;
    }

    @Override // ac2
    public final boolean R1(z77 z77Var) {
        return true;
    }

    @Override // ac2
    public final String S0(hc2 hc2Var) {
        return null;
    }

    @Override // ac2
    public final boolean U(hc2 hc2Var, toc tocVar) {
        return false;
    }

    @Override // ac2
    public final boolean U1(hc2 hc2Var) {
        return false;
    }

    @Override // ac2
    public final boolean X() {
        return false;
    }

    @Override // ac2
    public final void X1(hc2 hc2Var, float f, float f2) {
        vg1 vg1Var = this.a.n;
        int i = vg1.U0;
        vg1Var.U0(hc2Var, 0.0f, 0.0f);
    }

    @Override // ac2
    public final CharacterStyle Y(hc2 hc2Var) {
        return null;
    }

    @Override // ac2
    public final void Z0(hc2 hc2Var) {
        tg1 tg1Var = this.a;
        vg1 vg1Var = tg1Var.n;
        if (vg1Var.getParentActivity() == null) {
            return;
        }
        vg1Var.showDialog(bia.B0(tg1Var.c, hc2Var.getMessageObject(), null, gd2.T(vg1Var.f) && !vg1Var.f.megagroup, null));
    }

    public final void a(s8d s8dVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", s8dVar.id);
        vg1 vg1Var = this.a.n;
        long j = s8dVar.id;
        int i = vg1.U0;
        vg1Var.R0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.V3(0);
        vg1Var.presentFragment(profileActivity);
    }

    @Override // ac2
    public final boolean b0() {
        return true;
    }

    @Override // ac2
    public final boolean c() {
        return true;
    }

    @Override // ac2
    public final void c0(hc2 hc2Var, iqb iqbVar, int i, float f, float f2, boolean z) {
        int i2;
        vg1 vg1Var = this.a.n;
        if (iqbVar == null || iqbVar == vg1Var.f) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", iqbVar.id);
        if (i != 0) {
            bundle.putInt("message_id", i);
        }
        i2 = ((e) vg1Var).currentAccount;
        if (gg7.w1(i2).C(bundle, vg1Var, null, null)) {
            vg1Var.presentFragment(new wu1(bundle), true);
        }
    }

    @Override // ac2
    public final boolean d2(int i) {
        return false;
    }

    @Override // ac2
    public final boolean g1(hc2 hc2Var, p1d p1dVar, boolean z) {
        return false;
    }

    @Override // ac2
    public final boolean g2(hc2 hc2Var, z77 z77Var) {
        if (z77.f5(z77Var.k) || z77Var.u4()) {
            boolean Q = MediaController.x().Q(z77Var);
            MediaController.x().q0(null, false);
            return Q;
        }
        if (z77Var.W3()) {
            return MediaController.x().m0(this.a.n.t0, z77Var, 0L, true, null, 0L);
        }
        return false;
    }

    @Override // ac2
    public final boolean h1() {
        return false;
    }

    @Override // ac2, tl1
    public final boolean i() {
        return true;
    }

    @Override // ac2
    public final /* synthetic */ boolean i1(z77 z77Var) {
        return vp1.a(z77Var);
    }

    @Override // ac2
    public final boolean j0(hc2 hc2Var, boolean z) {
        return false;
    }

    @Override // ac2
    public final boolean j1(hc2 hc2Var, int i) {
        return false;
    }

    @Override // ac2
    public final bte j2() {
        return null;
    }

    @Override // ac2
    public final void m() {
        a.t();
        boolean z = n21.a;
        a.q();
        j4h.u(this.a.n.getParentActivity(), n21.g);
    }

    @Override // ac2
    public final boolean q0(hc2 hc2Var, wjc wjcVar) {
        return false;
    }

    @Override // ac2
    public final void q1(hc2 hc2Var, int i) {
        tcd tcdVar;
        int i2;
        vg1 vg1Var = this.a.n;
        z77 messageObject = hc2Var.getMessageObject();
        snb snbVar = messageObject.L1;
        if (snbVar != null && (snbVar.action instanceof qob)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -z77.E0(messageObject.k));
            bundle.putInt("message_id", messageObject.Q1());
            wu1 wu1Var = new wu1(bundle);
            if (gd2.c0(vg1Var.f)) {
                long E0 = z77.E0(messageObject.k);
                i2 = ((e) vg1Var).currentAccount;
                xq4.a(wu1Var, vi7.a(E0, z77.j2(i2, messageObject.k, true, false)));
            }
            vg1Var.presentFragment(wu1Var);
            return;
        }
        if (i == 0) {
            mfc mfcVar = messageObject.k.media;
            if (mfcVar == null || (tcdVar = mfcVar.webpage) == null || tcdVar.cached_page == null) {
                return;
            }
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(messageObject) == null) {
                vg1Var.createArticleViewer(false).L(messageObject, null, null, null);
                return;
            }
            return;
        }
        if (i != 5) {
            mfc mfcVar2 = messageObject.k.media;
            if (mfcVar2 == null || mfcVar2.webpage == null) {
                return;
            }
            j4h.u(vg1Var.getParentActivity(), messageObject.k.media.webpage.url);
            return;
        }
        s8d b2 = vg1Var.getMessagesController().b2(Long.valueOf(messageObject.k.media.user_id));
        mfc mfcVar3 = messageObject.k.media;
        String str = mfcVar3.vcard;
        String str2 = mfcVar3.first_name;
        String str3 = mfcVar3.last_name;
        try {
            File j1 = pm.j1();
            j1.mkdirs();
            File file = new File(j1, "vcard.vcf");
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
            bufferedWriter.write(str);
            bufferedWriter.close();
            vg1Var.showDialog(new vc8(vg1Var, null, b2, null, file, null, str2, str3, null));
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f3, code lost:
    
        if (r13.exists() == false) goto L51;
     */
    @Override // ac2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r0(hc2 hc2Var, float f, float f2, boolean z) {
        int i;
        File file;
        vg1 vg1Var = this.a.n;
        z77 messageObject = hc2Var.getMessageObject();
        if (z77.n1(messageObject.k) != null) {
            vg1Var.showDialog(new l7b(vg1Var.getParentActivity(), vg1Var, z77.n1(messageObject.k), null, null, null));
            return;
        }
        File file2 = null;
        if (z77.Z4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.o5()) || z77.H3(messageObject.k))) {
            PhotoViewer.q0().U1(null, vg1Var, null);
            PhotoViewer.q0().m1(messageObject, null, 0L, 0L, 0L, vg1Var.G0);
            return;
        }
        int i2 = messageObject.D;
        if (i2 == 3) {
            try {
                String str = messageObject.k.attachPath;
                if (str != null && str.length() != 0) {
                    file2 = new File(messageObject.k.attachPath);
                }
                if (file2 == null || !file2.exists()) {
                    le4 fileLoader = vg1Var.getFileLoader();
                    fac facVar = messageObject.k;
                    fileLoader.getClass();
                    file2 = le4.P(facVar, false, true);
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (Build.VERSION.SDK_INT >= 24) {
                    intent.setFlags(1);
                    Activity parentActivity = vg1Var.getParentActivity();
                    a.d();
                    intent.setDataAndType(FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", file2), "video/mp4");
                } else {
                    intent.setDataAndType(Uri.fromFile(file2), "video/mp4");
                }
                vg1Var.getParentActivity().startActivityForResult(intent, 500);
                return;
            } catch (Exception unused) {
                int i3 = vg1.U0;
                vg1Var.S0(messageObject);
                return;
            }
        }
        if (i2 == 4) {
            if (pm.L1(vg1Var)) {
                vg6 vg6Var = new vg6(0);
                vg6Var.O0(messageObject);
                vg1Var.presentFragment(vg6Var);
                return;
            }
            return;
        }
        if (i2 == 9 || i2 == 0) {
            if (messageObject.M0().toLowerCase().endsWith("attheme")) {
                String str2 = messageObject.k.attachPath;
                if (str2 != null && str2.length() != 0) {
                    file = new File(messageObject.k.attachPath);
                }
                file = null;
                if (file == null) {
                    le4 fileLoader2 = vg1Var.getFileLoader();
                    fac facVar2 = messageObject.k;
                    fileLoader2.getClass();
                    File P = le4.P(facVar2, false, true);
                    if (P.exists()) {
                        file = P;
                    }
                }
                nt ntVar = vg1Var.y;
                if (ntVar != null) {
                    if (ntVar.M0() < vg1Var.y.A() - 1) {
                        vg1Var.l0 = vg1Var.y.K0();
                        bb9 bb9Var = (bb9) vg1Var.w.N(vg1Var.l0);
                        if (bb9Var != null) {
                            vg1Var.m0 = bb9Var.a.getTop();
                        } else {
                            vg1Var.l0 = -1;
                        }
                    } else {
                        vg1Var.l0 = -1;
                    }
                }
                zue r = ave.r(file, messageObject.M0(), null, true);
                if (r != null) {
                    vg1Var.presentFragment(new kxe(r));
                    return;
                }
                vg1Var.l0 = -1;
            }
            try {
                pm.v2(messageObject, vg1Var.getParentActivity(), null, false);
            } catch (Exception unused2) {
                int i4 = vg1.U0;
                vg1Var.S0(messageObject);
            }
        }
    }

    @Override // ac2
    public final void s1(hc2 hc2Var, tcd tcdVar, String str, boolean z) {
        j4h.u(hc2Var.getContext(), str);
    }

    @Override // ac2
    public final boolean t1(hc2 hc2Var, iqb iqbVar) {
        return false;
    }

    @Override // ac2
    public final String u(long j) {
        return null;
    }

    @Override // ac2
    public final void u1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
        vg1 vg1Var = this.a.n;
        px3.D0(vg1Var, z77Var, vg1Var.G0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override // ac2
    public final void w(hc2 hc2Var, float f, float f2) {
        vg1 vg1Var = this.a.n;
        int i = vg1.U0;
        vg1Var.U0(hc2Var, 0.0f, 0.0f);
    }

    @Override // ac2
    public final boolean w0(hc2 hc2Var) {
        return false;
    }

    @Override // ac2
    public final int x0() {
        return 0;
    }

    @Override // ac2
    public final boolean y1() {
        return false;
    }

    @Override // ac2
    public final void E1() {
    }

    @Override // ac2
    public final void W0() {
    }

    @Override // ac2
    public final void Z1() {
    }

    @Override // ac2
    public final void i2() {
    }

    @Override // ac2
    public final void s() {
    }

    @Override // ac2
    public final void s0() {
    }

    @Override // ac2
    public final void A(hc2 hc2Var) {
    }

    @Override // ac2
    public final void D(hc2 hc2Var) {
    }

    @Override // ac2
    public final void F0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void J1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void K1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void N(hc2 hc2Var) {
    }

    @Override // ac2
    public final void N0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void P(hc2 hc2Var) {
    }

    @Override // ac2
    public final void P1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void S(z77 z77Var) {
    }

    @Override // ac2
    public final void U0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void W(int i) {
    }

    @Override // ac2
    public final void X0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void Y0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void a2(hc2 hc2Var) {
    }

    @Override // ac2
    public final void d0(z77 z77Var) {
    }

    @Override // ac2
    public final void e0(String str) {
    }

    @Override // ac2
    public final void e1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void i0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void k2(hc2 hc2Var) {
    }

    @Override // ac2
    public final void n1(w77 w77Var) {
    }

    @Override // ac2
    public final void q(hc2 hc2Var) {
    }

    @Override // ac2
    public final void w1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void A1(hc2 hc2Var, wr0 wr0Var) {
    }

    @Override // ac2
    public final void E0(hc2 hc2Var, boolean z) {
    }

    @Override // ac2
    public final void M1(String str, String str2) {
    }

    @Override // ac2
    public final void T1(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // ac2
    public final void f0(hc2 hc2Var, int i) {
    }

    @Override // ac2
    public final void k0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // ac2
    public final void m1(hc2 hc2Var, boolean z) {
    }

    @Override // ac2
    public final void t(hc2 hc2Var, gfc gfcVar) {
    }

    @Override // ac2
    public final void u0(hc2 hc2Var, xw7 xw7Var) {
    }

    @Override // ac2
    public final void v0(hc2 hc2Var, long j) {
    }

    @Override // ac2
    public final void B(hc2 hc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // ac2
    public final void I1(hc2 hc2Var, TLObject tLObject, boolean z) {
    }

    @Override // ac2
    public final void P0(hc2 hc2Var, float f, float f2) {
    }

    @Override // ac2
    public final void c2(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override // ac2
    public final void d1(hc2 hc2Var, float f, float f2) {
    }

    @Override // ac2
    public final void m0(hc2 hc2Var, int i, int i2) {
    }

    @Override // ac2
    public final void r1(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override // ac2
    public final void M0(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
    }

    @Override // ac2
    public final void R0(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
    }

    @Override // ac2
    public final void a1(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // ac2
    public final void o(hc2 hc2Var, rqc rqcVar, boolean z, float f, float f2) {
    }
}
