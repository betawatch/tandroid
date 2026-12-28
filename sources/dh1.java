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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dh1 implements hd2 {
    public final /* synthetic */ hh1 a;

    public dh1(hh1 hh1Var) {
        this.a = hh1Var;
    }

    @Override // hd2
    public final boolean A1(od2 od2Var, tub tubVar) {
        return false;
    }

    @Override // hd2
    public final void B1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
        jh1 jh1Var = this.a.n;
        gz3.E0(jh1Var, xa7Var, jh1Var.G0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override // hd2
    public final boolean C0(long j) {
        return false;
    }

    @Override // hd2
    public final boolean E1() {
        return false;
    }

    @Override // hd2
    public final void H(od2 od2Var, int i, float f, float f2, boolean z) {
        xa7 xa7Var = od2Var.getMessageObject().C;
        long E0 = xa7.E0(xa7Var.k);
        jh1 jh1Var = this.a.n;
        if (E0 == (-jh1Var.f.id)) {
            for (int i2 = 0; i2 < jh1Var.t0.size(); i2++) {
                xa7 xa7Var2 = (xa7) jh1Var.t0.get(i2);
                if (xa7Var2 != null && xa7Var2.U != ub2.b && xa7Var2.Q1() == xa7Var.Q1()) {
                    jh1Var.k1(xa7Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", jh1Var.f.id);
        bundle.putInt("message_id", xa7Var.Q1());
        jh1Var.presentFragment(new yv1(bundle));
    }

    @Override // hd2
    public final boolean J() {
        return false;
    }

    @Override // hd2
    public final boolean J1(nn nnVar) {
        return false;
    }

    @Override // hd2
    public final void K(od2 od2Var, CharacterStyle characterStyle, boolean z) {
        j2d j2dVar;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        jh1 jh1Var = this.a.n;
        if (characterStyle != null) {
            xa7 messageObject = od2Var.getMessageObject();
            if (characterStyle instanceof g3f) {
                ((g3f) characterStyle).a();
                if (nm.H3()) {
                    Toast.makeText(jh1Var.getParentActivity(), ki6.M0(2131743643, null), 0).show();
                    return;
                }
                return;
            }
            if (characterStyle instanceof k3f) {
                Long B = Utilities.B(((k3f) characterStyle).getURL());
                long longValue = B.longValue();
                if (longValue > 0) {
                    i4 = ((e) jh1Var).currentAccount;
                    qzc b2 = gj7.w1(i4).b2(B);
                    if (b2 != null) {
                        i5 = ((e) jh1Var).currentAccount;
                        gj7.w1(i5).P3(b2, null, jh1Var, 0);
                        return;
                    }
                    return;
                }
                i2 = ((e) jh1Var).currentAccount;
                tub O0 = gj7.w1(i2).O0(Long.valueOf(-longValue));
                if (O0 != null) {
                    i3 = ((e) jh1Var).currentAccount;
                    gj7.w1(i3).P3(null, O0, jh1Var, 0);
                    return;
                }
                return;
            }
            if (characterStyle instanceof h3f) {
                String url = ((h3f) characterStyle).getURL();
                if (url.startsWith("@")) {
                    i = ((e) jh1Var).currentAccount;
                    gj7.w1(i).O3(url.substring(1), jh1Var, 0, null);
                    return;
                } else {
                    if (url.startsWith("#")) {
                        zm3 zm3Var = new zm3(null);
                        zm3Var.s2 = url;
                        jh1Var.presentFragment(zm3Var);
                        return;
                    }
                    return;
                }
            }
            String url2 = ((URLSpan) characterStyle).getURL();
            if (z) {
                dz0 j = vs8.j(jh1Var.getParentActivity(), false, 1, null);
                j.R = url2;
                j.S = false;
                CharSequence[] charSequenceArr = {ki6.M0(2131747382, null), ki6.M0(2131751690, null)};
                zi ziVar = new zi((Object) this, (Object) url2, (byte) 2);
                j.O = charSequenceArr;
                j.N = ziVar;
                jh1Var.showDialog(j);
                return;
            }
            if (characterStyle instanceof j3f) {
                String url3 = ((j3f) characterStyle).getURL();
                if (e21.h(url3)) {
                    e21.q(jh1Var.getParentActivity(), url3, true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jh1Var.getParentActivity());
                String M0 = ki6.M0(2131747344, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.a0(null, null, 2131747347, url3);
                alertDialog$Builder.j(ki6.M0(2131747382, null), new y11((Object) jh1Var, (Object) url3, (byte) 6));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                jh1Var.showDialog(zeVar);
                return;
            }
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (j2dVar = messageMedia.webpage) != null && j2dVar.cached_page != null) {
                String lowerCase = url2.toLowerCase();
                String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                if ((e21.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(messageObject) == null) {
                        jh1Var.createArticleViewer(false).L(messageObject, null, null, null);
                        return;
                    }
                    return;
                }
            }
            e21.q(jh1Var.getParentActivity(), url2, true);
        }
    }

    @Override // hd2
    public final boolean L() {
        return false;
    }

    @Override // hd2
    public final boolean L1(od2 od2Var, qzc qzcVar) {
        int i;
        int i2;
        zd0 b;
        jh1 jh1Var = this.a.n;
        if (qzcVar != null) {
            long j = qzcVar.id;
            i = ((e) jh1Var).currentAccount;
            if (j != b6f.h(i).e()) {
                ee0[] ee0VarArr = {ee0.d, ee0.h};
                rzc c2 = jh1Var.getMessagesController().c2(qzcVar.id);
                if (c2 != null) {
                    b = zd0.c(qzcVar, c2, ee0VarArr);
                } else {
                    i2 = ((e) jh1Var).classGuid;
                    b = zd0.b(qzcVar, i2, ee0VarArr);
                }
                if (sm4.k(b)) {
                    sm4.t().P((ViewGroup) jh1Var.fragmentView, jh1Var.getResourceProvider(), b, new y11(this, od2Var, qzcVar));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // hd2
    public final int N() {
        return 0;
    }

    @Override // hd2
    public final int P(od2 od2Var) {
        return 0;
    }

    @Override // hd2
    public final void P0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        xa7 messageObject = od2Var.getMessageObject();
        jh1 jh1Var = this.a.n;
        if (jh1Var.u0.contains(Long.valueOf(messageObject.T))) {
            jh1Var.u0.remove(Long.valueOf(messageObject.T));
        } else {
            jh1Var.u0.add(Long.valueOf(messageObject.T));
        }
        jh1Var.i1(true);
        jh1Var.W0();
        jh1Var.I.f();
    }

    @Override // hd2
    public final om8 Q1() {
        return null;
    }

    @Override // hd2
    public final hw1 R() {
        return null;
    }

    @Override // hd2
    public final boolean S1(long j) {
        return false;
    }

    @Override // hd2
    public final boolean U0(od2 od2Var, nsc nscVar) {
        return false;
    }

    @Override // hd2
    public final String W0(od2 od2Var) {
        return null;
    }

    @Override // hd2
    public final void W1(od2 od2Var, qzc qzcVar, float f, float f2) {
        int i;
        if (qzcVar != null) {
            long j = qzcVar.id;
            i = ((e) this.a.n).currentAccount;
            if (j != b6f.h(i).e()) {
                a(qzcVar);
            }
        }
    }

    @Override // hd2
    public final boolean X1(xa7 xa7Var) {
        return true;
    }

    @Override // hd2
    public final boolean Y() {
        return false;
    }

    @Override // hd2
    public final CharacterStyle Z(od2 od2Var) {
        return null;
    }

    @Override // hd2
    public final boolean Z1(od2 od2Var) {
        return false;
    }

    public final void a(qzc qzcVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", qzcVar.id);
        jh1 jh1Var = this.a.n;
        long j = qzcVar.id;
        int i = jh1.U0;
        jh1Var.R0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.V3(0);
        jh1Var.presentFragment(profileActivity);
    }

    @Override // hd2
    public final boolean a1(od2 od2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // hd2
    public final boolean b0() {
        return true;
    }

    @Override // hd2
    public final void b2(od2 od2Var, float f, float f2) {
        jh1 jh1Var = this.a.n;
        int i = jh1.U0;
        jh1Var.U0(od2Var, 0.0f, 0.0f);
    }

    @Override // hd2
    public final boolean c() {
        return true;
    }

    @Override // hd2
    public final void c0(od2 od2Var, tub tubVar, int i, float f, float f2, boolean z) {
        int i2;
        jh1 jh1Var = this.a.n;
        if (tubVar == null || tubVar == jh1Var.f) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", tubVar.id);
        if (i != 0) {
            bundle.putInt("message_id", i);
        }
        i2 = ((e) jh1Var).currentAccount;
        if (gj7.w1(i2).C(bundle, jh1Var, null, null)) {
            jh1Var.presentFragment(new yv1(bundle), true);
        }
    }

    @Override // hd2
    public final void f1(od2 od2Var) {
        hh1 hh1Var = this.a;
        jh1 jh1Var = hh1Var.n;
        if (jh1Var.getParentActivity() == null) {
            return;
        }
        jh1Var.showDialog(rma.C0(hh1Var.c, od2Var.getMessageObject(), null, pe2.T(jh1Var.f) && !jh1Var.f.megagroup, null));
    }

    @Override // hd2
    public final boolean g2(int i) {
        return false;
    }

    @Override // hd2
    public final boolean h2(od2 od2Var, xa7 xa7Var) {
        if (xa7.e5(xa7Var.k) || xa7Var.t4()) {
            boolean Q = MediaController.x().Q(xa7Var);
            MediaController.x().q0(null, false);
            return Q;
        }
        if (xa7Var.V3()) {
            return MediaController.x().m0(this.a.n.t0, xa7Var, 0L, true, null, 0L);
        }
        return false;
    }

    @Override // hd2
    public final boolean i0(od2 od2Var, boolean z) {
        return false;
    }

    @Override // hd2
    public final boolean j() {
        return true;
    }

    @Override // hd2
    public final dhe k2() {
        return null;
    }

    @Override // hd2
    public final boolean m1(od2 od2Var, nsc nscVar, boolean z) {
        return false;
    }

    @Override // hd2
    public final void n() {
        a.t();
        boolean z = y21.a;
        a.q();
        e21.u(this.a.n.getParentActivity(), y21.g);
    }

    @Override // hd2
    public final boolean n1() {
        return false;
    }

    @Override // hd2
    public final /* synthetic */ boolean o1(xa7 xa7Var) {
        return mq1.a(xa7Var);
    }

    @Override // hd2
    public final boolean p1(od2 od2Var, int i) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f3, code lost:
    
        if (r13.exists() == false) goto L51;
     */
    @Override // hd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s0(od2 od2Var, float f, float f2, boolean z) {
        int i;
        File file;
        jh1 jh1Var = this.a.n;
        xa7 messageObject = od2Var.getMessageObject();
        if (xa7.o1(messageObject.k) != null) {
            jh1Var.showDialog(new tcb(jh1Var.getParentActivity(), jh1Var, xa7.o1(messageObject.k), null, null, null));
            return;
        }
        File file2 = null;
        if (xa7.Y4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.n5()) || xa7.G3(messageObject.k))) {
            PhotoViewer.s0().U1(null, jh1Var, null);
            PhotoViewer.s0().m1(messageObject, null, 0L, 0L, 0L, jh1Var.G0);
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
                    og4 fileLoader = jh1Var.getFileLoader();
                    TLRPC.Message message = messageObject.k;
                    fileLoader.getClass();
                    file2 = og4.P(message, false, true);
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (Build.VERSION.SDK_INT >= 24) {
                    intent.setFlags(1);
                    Activity parentActivity = jh1Var.getParentActivity();
                    a.d();
                    intent.setDataAndType(FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", file2), "video/mp4");
                } else {
                    intent.setDataAndType(Uri.fromFile(file2), "video/mp4");
                }
                jh1Var.getParentActivity().startActivityForResult(intent, 500);
                return;
            } catch (Exception unused) {
                int i3 = jh1.U0;
                jh1Var.S0(messageObject);
                return;
            }
        }
        if (i2 == 4) {
            if (nm.L1(jh1Var)) {
                qj6 qj6Var = new qj6(0);
                qj6Var.O0(messageObject);
                jh1Var.presentFragment(qj6Var);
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
                    og4 fileLoader2 = jh1Var.getFileLoader();
                    TLRPC.Message message2 = messageObject.k;
                    fileLoader2.getClass();
                    File P = og4.P(message2, false, true);
                    if (P.exists()) {
                        file = P;
                    }
                }
                lt ltVar = jh1Var.y;
                if (ltVar != null) {
                    if (ltVar.M0() < jh1Var.y.A() - 1) {
                        jh1Var.l0 = jh1Var.y.K0();
                        ue9 ue9Var = (ue9) jh1Var.w.N(jh1Var.l0);
                        if (ue9Var != null) {
                            jh1Var.m0 = ue9Var.a.getTop();
                        } else {
                            jh1Var.l0 = -1;
                        }
                    } else {
                        jh1Var.l0 = -1;
                    }
                }
                zie r = aje.r(file, messageObject.M0(), null, true);
                if (r != null) {
                    jh1Var.presentFragment(new ple(r));
                    return;
                }
                jh1Var.l0 = -1;
            }
            try {
                nm.v2(messageObject, jh1Var.getParentActivity(), null, false);
            } catch (Exception unused2) {
                int i4 = jh1.U0;
                jh1Var.S0(messageObject);
            }
        }
    }

    @Override // hd2
    public final boolean v0(od2 od2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // hd2
    public final String w(long j) {
        return null;
    }

    @Override // hd2
    public final boolean x0(od2 od2Var) {
        return false;
    }

    @Override // hd2
    public final void x1(od2 od2Var, int i) {
        j2d j2dVar;
        int i2;
        jh1 jh1Var = this.a.n;
        xa7 messageObject = od2Var.getMessageObject();
        dsb dsbVar = messageObject.L1;
        if (dsbVar != null && (dsbVar.action instanceof btb)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -xa7.E0(messageObject.k));
            bundle.putInt("message_id", messageObject.Q1());
            yv1 yv1Var = new yv1(bundle);
            if (pe2.c0(jh1Var.f)) {
                long E0 = xa7.E0(messageObject.k);
                i2 = ((e) jh1Var).currentAccount;
                kt4.a(yv1Var, wl7.a(E0, xa7.j2(i2, messageObject.k, true, false)));
            }
            jh1Var.presentFragment(yv1Var);
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if (messageMedia == null || (j2dVar = messageMedia.webpage) == null || j2dVar.cached_page == null) {
                return;
            }
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(messageObject) == null) {
                jh1Var.createArticleViewer(false).L(messageObject, null, null, null);
                return;
            }
            return;
        }
        if (i != 5) {
            TLRPC.MessageMedia messageMedia2 = messageObject.k.media;
            if (messageMedia2 == null || messageMedia2.webpage == null) {
                return;
            }
            e21.u(jh1Var.getParentActivity(), messageObject.k.media.webpage.url);
            return;
        }
        qzc b2 = jh1Var.getMessagesController().b2(Long.valueOf(messageObject.k.media.user_id));
        TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
        String str = messageMedia3.vcard;
        String str2 = messageMedia3.first_name;
        String str3 = messageMedia3.last_name;
        try {
            File j1 = nm.j1();
            j1.mkdirs();
            File file = new File(j1, "vcard.vcf");
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
            bufferedWriter.write(str);
            bufferedWriter.close();
            jh1Var.showDialog(new zf8(jh1Var, null, b2, null, file, null, str2, str3, null));
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // hd2
    public final int y0() {
        return 0;
    }

    @Override // hd2
    public final void z(od2 od2Var, float f, float f2) {
        jh1 jh1Var = this.a.n;
        int i = jh1.U0;
        jh1Var.U0(od2Var, 0.0f, 0.0f);
    }

    @Override // hd2
    public final void z1(od2 od2Var, j2d j2dVar, String str, boolean z) {
        e21.u(od2Var.getContext(), str);
    }

    @Override // hd2
    public final void I1() {
    }

    @Override // hd2
    public final void b1() {
    }

    @Override // hd2
    public final void d2() {
    }

    @Override // hd2
    public final void i2() {
    }

    @Override // hd2
    public final void t() {
    }

    @Override // hd2
    public final void t0() {
    }

    @Override // hd2
    public final void A(od2 od2Var) {
    }

    @Override // hd2
    public final void D1(od2 od2Var) {
    }

    @Override // hd2
    public final void F(od2 od2Var) {
    }

    @Override // hd2
    public final void H0(od2 od2Var) {
    }

    @Override // hd2
    public final void O(od2 od2Var) {
    }

    @Override // hd2
    public final void O1(od2 od2Var) {
    }

    @Override // hd2
    public final void P1(od2 od2Var) {
    }

    @Override // hd2
    public final void Q(od2 od2Var) {
    }

    @Override // hd2
    public final void S0(od2 od2Var) {
    }

    @Override // hd2
    public final void T(xa7 xa7Var) {
    }

    @Override // hd2
    public final void V1(od2 od2Var) {
    }

    @Override // hd2
    public final void X(int i) {
    }

    @Override // hd2
    public final void Y0(od2 od2Var) {
    }

    @Override // hd2
    public final void c1(od2 od2Var) {
    }

    @Override // hd2
    public final void d0(xa7 xa7Var) {
    }

    @Override // hd2
    public final void e0(String str) {
    }

    @Override // hd2
    public final void e1(od2 od2Var) {
    }

    @Override // hd2
    public final void e2(od2 od2Var) {
    }

    @Override // hd2
    public final void h0(od2 od2Var) {
    }

    @Override // hd2
    public final void k1(od2 od2Var) {
    }

    @Override // hd2
    public final void l2(od2 od2Var) {
    }

    @Override // hd2
    public final void p(od2 od2Var) {
    }

    @Override // hd2
    public final void t1(ta7 ta7Var) {
    }

    @Override // hd2
    public final void G0(od2 od2Var, boolean z) {
    }

    @Override // hd2
    public final void G1(od2 od2Var, es0 es0Var) {
    }

    @Override // hd2
    public final void R1(String str, String str2) {
    }

    @Override // hd2
    public final void U1(od2 od2Var, dc8 dc8Var) {
    }

    @Override // hd2
    public final void Y1(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // hd2
    public final void f0(od2 od2Var, int i) {
    }

    @Override // hd2
    public final void k0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // hd2
    public final void s1(od2 od2Var, boolean z) {
    }

    @Override // hd2
    public final void u(od2 od2Var, efc efcVar) {
    }

    @Override // hd2
    public final void w0(od2 od2Var, long j) {
    }

    @Override // hd2
    public final void E(od2 od2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // hd2
    public final void N1(od2 od2Var, TLObject tLObject, boolean z) {
    }

    @Override // hd2
    public final void T0(od2 od2Var, float f, float f2) {
    }

    @Override // hd2
    public final void f2(od2 od2Var, boolean z, boolean z2) {
    }

    @Override // hd2
    public final void j1(od2 od2Var, float f, float f2) {
    }

    @Override // hd2
    public final void m0(od2 od2Var, int i, int i2) {
    }

    @Override // hd2
    public final void y1(od2 od2Var, boolean z, boolean z2) {
    }

    @Override // hd2
    public final void V0(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
    }

    @Override // hd2
    public final void r(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // hd2
    public final void d1(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // hd2
    public final void g1(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
    }
}
