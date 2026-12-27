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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mi1 implements of2 {
    public final /* synthetic */ qi1 a;

    public mi1(qi1 qi1Var) {
        this.a = qi1Var;
    }

    @Override // of2
    public final boolean A1(ao aoVar) {
        return false;
    }

    @Override // of2
    public final void H(vf2 vf2Var, int i, float f, float f2, boolean z) {
        hh7 hh7Var = vf2Var.getMessageObject().C;
        long E0 = hh7.E0(hh7Var.k);
        ti1 ti1Var = this.a.n;
        if (E0 == (-ti1Var.f.id)) {
            for (int i2 = 0; i2 < ti1Var.t0.size(); i2++) {
                hh7 hh7Var2 = (hh7) ti1Var.t0.get(i2);
                if (hh7Var2 != null && hh7Var2.U != wd2.b && hh7Var2.P1() == hh7Var.P1()) {
                    ti1Var.k1(hh7Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", ti1Var.f.id);
        bundle.putInt("message_id", hh7Var.P1());
        ti1Var.presentFragment(new qx1(bundle));
    }

    @Override // of2
    public final void H0(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        hh7 messageObject = vf2Var.getMessageObject();
        ti1 ti1Var = this.a.n;
        if (ti1Var.u0.contains(Long.valueOf(messageObject.T))) {
            ti1Var.u0.remove(Long.valueOf(messageObject.T));
        } else {
            ti1Var.u0.add(Long.valueOf(messageObject.T));
        }
        ti1Var.i1(true);
        ti1Var.W0();
        ti1Var.I.f();
    }

    @Override // of2
    public final boolean J() {
        return false;
    }

    @Override // of2
    public final yt8 J1() {
        return null;
    }

    @Override // of2
    public final void K(vf2 vf2Var, CharacterStyle characterStyle, boolean z) {
        TLRPC.WebPage webPage;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ti1 ti1Var = this.a.n;
        if (characterStyle != null) {
            hh7 messageObject = vf2Var.getMessageObject();
            if (characterStyle instanceof cbe) {
                ((cbe) characterStyle).a();
                if (an.H3()) {
                    Toast.makeText(ti1Var.getParentActivity(), oo6.M0(2131743643, null), 0).show();
                    return;
                }
                return;
            }
            if (characterStyle instanceof gbe) {
                Long A = Utilities.A(((gbe) characterStyle).getURL());
                long longValue = A.longValue();
                if (longValue > 0) {
                    i4 = ((e) ti1Var).currentAccount;
                    TLRPC.User b2 = wp7.w1(i4).b2(A);
                    if (b2 != null) {
                        i5 = ((e) ti1Var).currentAccount;
                        wp7.w1(i5).P3(b2, null, ti1Var, 0);
                        return;
                    }
                    return;
                }
                i2 = ((e) ti1Var).currentAccount;
                TLRPC.Chat O0 = wp7.w1(i2).O0(Long.valueOf(-longValue));
                if (O0 != null) {
                    i3 = ((e) ti1Var).currentAccount;
                    wp7.w1(i3).P3(null, O0, ti1Var, 0);
                    return;
                }
                return;
            }
            if (characterStyle instanceof dbe) {
                String url = ((dbe) characterStyle).getURL();
                if (url.startsWith("@")) {
                    i = ((e) ti1Var).currentAccount;
                    wp7.w1(i).O3(url.substring(1), ti1Var, 0, null);
                    return;
                } else {
                    if (url.startsWith("#")) {
                        yp3 yp3Var = new yp3(null);
                        yp3Var.s2 = url;
                        ti1Var.presentFragment(yp3Var);
                        return;
                    }
                    return;
                }
            }
            String url2 = ((URLSpan) characterStyle).getURL();
            if (z) {
                d01 j = g09.j(ti1Var.getParentActivity(), false, 1, null);
                j.R = url2;
                j.S = false;
                CharSequence[] charSequenceArr = {oo6.M0(2131747382, null), oo6.M0(2131751690, null)};
                ij ijVar = new ij((Object) this, (Object) url2, (byte) 2);
                j.O = charSequenceArr;
                j.N = ijVar;
                ti1Var.showDialog(j);
                return;
            }
            if (characterStyle instanceof fbe) {
                String url3 = ((fbe) characterStyle).getURL();
                if (f31.h(url3)) {
                    f31.q(ti1Var.getParentActivity(), url3, true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ti1Var.getParentActivity());
                String M0 = oo6.M0(2131747344, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = oo6.a0(null, null, 2131747347, url3);
                alertDialog$Builder.j(oo6.M0(2131747382, null), new z21((Object) ti1Var, (Object) url3, (byte) 6));
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                ti1Var.showDialog(dfVar);
                return;
            }
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                String lowerCase = url2.toLowerCase();
                String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                if ((f31.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(messageObject) == null) {
                        ti1Var.createArticleViewer(false).L(messageObject, null, null, null);
                        return;
                    }
                    return;
                }
            }
            f31.q(ti1Var.getParentActivity(), url2, true);
        }
    }

    @Override // of2
    public final boolean L() {
        return false;
    }

    @Override // of2
    public final boolean L1(long j) {
        return false;
    }

    @Override // of2
    public final boolean N0(vf2 vf2Var, i8c i8cVar) {
        return false;
    }

    @Override // of2
    public final int O() {
        return 0;
    }

    @Override // of2
    public final String O0(vf2 vf2Var) {
        return null;
    }

    @Override // of2
    public final int Q(vf2 vf2Var) {
        return 0;
    }

    @Override // of2
    public final boolean Q0(vf2 vf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // of2
    public final boolean S1(hh7 hh7Var) {
        return true;
    }

    @Override // of2
    public final ay1 T() {
        return null;
    }

    @Override // of2
    public final void U1(vf2 vf2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        int i2;
        ti1 ti1Var = this.a.n;
        if (chat == null || chat == ti1Var.f) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        if (i != 0) {
            bundle.putInt("message_id", i);
        }
        i2 = ((e) ti1Var).currentAccount;
        if (wp7.w1(i2).C(bundle, ti1Var, null, null)) {
            ti1Var.presentFragment(new qx1(bundle), true);
        }
    }

    @Override // of2
    public final void W(vf2 vf2Var, TLRPC.User user, float f, float f2) {
        int i;
        if (user != null) {
            long j = user.id;
            i = ((e) this.a.n).currentAccount;
            if (j != aee.h(i).e()) {
                a(user);
            }
        }
    }

    @Override // of2
    public final boolean W1(vf2 vf2Var, TLRPC.User user) {
        int i;
        int i2;
        qe0 b;
        ti1 ti1Var = this.a.n;
        if (user != null) {
            long j = user.id;
            i = ((e) ti1Var).currentAccount;
            if (j != aee.h(i).e()) {
                we0[] we0VarArr = {we0.d, we0.h};
                TLRPC.UserFull c2 = ti1Var.getMessagesController().c2(user.id);
                if (c2 != null) {
                    b = qe0.c(user, c2, we0VarArr);
                } else {
                    i2 = ((e) ti1Var).classGuid;
                    b = qe0.b(user, i2, we0VarArr);
                }
                if (lq4.h(b)) {
                    lq4.p().H((ViewGroup) ti1Var.fragmentView, ti1Var.getResourceProvider(), b, new z21(this, vf2Var, user));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // of2
    public final void Y0(vf2 vf2Var) {
        qi1 qi1Var = this.a;
        ti1 ti1Var = qi1Var.n;
        if (ti1Var.getParentActivity() == null) {
            return;
        }
        ti1Var.showDialog(bwa.C0(qi1Var.c, vf2Var.getMessageObject(), null, xg2.T(ti1Var.f) && !ti1Var.f.megagroup, null));
    }

    @Override // of2
    public final boolean Y1(vf2 vf2Var) {
        return false;
    }

    @Override // of2
    public final boolean Z() {
        return false;
    }

    public final void a(TLRPC.User user) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        ti1 ti1Var = this.a.n;
        long j = user.id;
        int i = ti1.U0;
        ti1Var.R0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.V3(0);
        ti1Var.presentFragment(profileActivity);
    }

    @Override // of2
    public final CharacterStyle a0(vf2 vf2Var) {
        return null;
    }

    @Override // of2
    public final boolean b() {
        return true;
    }

    @Override // of2
    public final boolean c0() {
        return true;
    }

    @Override // of2
    public final void c2(vf2 vf2Var, float f, float f2) {
        ti1 ti1Var = this.a.n;
        int i = ti1.U0;
        ti1Var.U0(vf2Var, 0.0f, 0.0f);
    }

    @Override // of2
    public final boolean g1(vf2 vf2Var, i8c i8cVar, boolean z) {
        return false;
    }

    @Override // of2
    public final boolean h1() {
        return false;
    }

    @Override // of2
    public final boolean i() {
        return true;
    }

    @Override // of2
    public final /* synthetic */ boolean i1(hh7 hh7Var) {
        return wr1.a(hh7Var);
    }

    @Override // of2
    public final boolean i2(int i) {
        return false;
    }

    @Override // of2
    public final void j() {
        a.t();
        boolean z = z31.a;
        a.q();
        f31.u(this.a.n.getParentActivity(), z31.g);
    }

    @Override // of2
    public final boolean j0(vf2 vf2Var, boolean z) {
        return false;
    }

    @Override // of2
    public final boolean j1(vf2 vf2Var, int i) {
        return false;
    }

    @Override // of2
    public final boolean j2(vf2 vf2Var, hh7 hh7Var) {
        if (hh7.d5(hh7Var.k) || hh7Var.s4()) {
            boolean Q = MediaController.x().Q(hh7Var);
            MediaController.x().q0(null, false);
            return Q;
        }
        if (hh7Var.U3()) {
            return MediaController.x().m0(this.a.n.t0, hh7Var, 0L, true, null, 0L);
        }
        return false;
    }

    @Override // of2
    public final iod l2() {
        return null;
    }

    @Override // of2
    public final boolean n0(vf2 vf2Var, TLRPC.Chat chat) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f3, code lost:
    
        if (r13.exists() == false) goto L51;
     */
    @Override // of2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o0(vf2 vf2Var, float f, float f2, boolean z) {
        int i;
        File file;
        ti1 ti1Var = this.a.n;
        hh7 messageObject = vf2Var.getMessageObject();
        if (hh7.n1(messageObject.k) != null) {
            ti1Var.showDialog(new cnb(ti1Var.getParentActivity(), ti1Var, hh7.n1(messageObject.k), null, null, null));
            return;
        }
        File file2 = null;
        if (hh7.X4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.m5()) || hh7.F3(messageObject.k))) {
            PhotoViewer.s0().U1(null, ti1Var, null);
            PhotoViewer.s0().m1(messageObject, null, 0L, 0L, 0L, ti1Var.G0);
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
                    gk4 fileLoader = ti1Var.getFileLoader();
                    TLRPC.Message message = messageObject.k;
                    fileLoader.getClass();
                    file2 = gk4.P(message, false, true);
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (Build.VERSION.SDK_INT >= 24) {
                    intent.setFlags(1);
                    Activity parentActivity = ti1Var.getParentActivity();
                    a.d();
                    intent.setDataAndType(FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", file2), "video/mp4");
                } else {
                    intent.setDataAndType(Uri.fromFile(file2), "video/mp4");
                }
                ti1Var.getParentActivity().startActivityForResult(intent, 500);
                return;
            } catch (Exception unused) {
                int i3 = ti1.U0;
                ti1Var.S0(messageObject);
                return;
            }
        }
        if (i2 == 4) {
            if (an.L1(ti1Var)) {
                vp6 vp6Var = new vp6(0);
                vp6Var.O0(messageObject);
                ti1Var.presentFragment(vp6Var);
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
                    gk4 fileLoader2 = ti1Var.getFileLoader();
                    TLRPC.Message message2 = messageObject.k;
                    fileLoader2.getClass();
                    File P = gk4.P(message2, false, true);
                    if (P.exists()) {
                        file = P;
                    }
                }
                yt ytVar = ti1Var.y;
                if (ytVar != null) {
                    if (ytVar.M0() < ti1Var.y.A() - 1) {
                        ti1Var.l0 = ti1Var.y.K0();
                        zm9 zm9Var = (zm9) ti1Var.w.N(ti1Var.l0);
                        if (zm9Var != null) {
                            ti1Var.m0 = zm9Var.a.getTop();
                        } else {
                            ti1Var.l0 = -1;
                        }
                    } else {
                        ti1Var.l0 = -1;
                    }
                }
                eqd r = fqd.r(file, messageObject.M0(), null, true);
                if (r != null) {
                    ti1Var.presentFragment(new atd(r));
                    return;
                }
                ti1Var.l0 = -1;
            }
            try {
                an.v2(messageObject, ti1Var.getParentActivity(), null, false);
            } catch (Exception unused2) {
                int i4 = ti1.U0;
                ti1Var.S0(messageObject);
            }
        }
    }

    @Override // of2
    public final boolean q0(vf2 vf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // of2
    public final void q1(vf2 vf2Var, int i) {
        TLRPC.WebPage webPage;
        int i2;
        ti1 ti1Var = this.a.n;
        hh7 messageObject = vf2Var.getMessageObject();
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = messageObject.L1;
        if (tL_channelAdminLogEvent != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionEditMessage)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -hh7.E0(messageObject.k));
            bundle.putInt("message_id", messageObject.P1());
            qx1 qx1Var = new qx1(bundle);
            if (xg2.c0(ti1Var.f)) {
                long E0 = hh7.E0(messageObject.k);
                i2 = ((e) ti1Var).currentAccount;
                ix4.a(qx1Var, ls7.a(E0, hh7.i2(i2, messageObject.k, true, false)));
            }
            ti1Var.presentFragment(qx1Var);
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if (messageMedia == null || (webPage = messageMedia.webpage) == null || webPage.cached_page == null) {
                return;
            }
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(messageObject) == null) {
                ti1Var.createArticleViewer(false).L(messageObject, null, null, null);
                return;
            }
            return;
        }
        if (i != 5) {
            TLRPC.MessageMedia messageMedia2 = messageObject.k.media;
            if (messageMedia2 == null || messageMedia2.webpage == null) {
                return;
            }
            f31.u(ti1Var.getParentActivity(), messageObject.k.media.webpage.url);
            return;
        }
        TLRPC.User b2 = ti1Var.getMessagesController().b2(Long.valueOf(messageObject.k.media.user_id));
        TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
        String str = messageMedia3.vcard;
        String str2 = messageMedia3.first_name;
        String str3 = messageMedia3.last_name;
        try {
            File j1 = an.j1();
            j1.mkdirs();
            File file = new File(j1, "vcard.vcf");
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
            bufferedWriter.write(str);
            bufferedWriter.close();
            ti1Var.showDialog(new in8(ti1Var, null, b2, null, file, null, str2, str3, null));
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // of2
    public final boolean t0(vf2 vf2Var) {
        return false;
    }

    @Override // of2
    public final void t1(hh7 hh7Var, String str, String str2, String str3, String str4, int i, int i2) {
        ti1 ti1Var = this.a.n;
        h24.E0(ti1Var, hh7Var, ti1Var.G0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override // of2
    public final String u(long j) {
        return null;
    }

    @Override // of2
    public final int u0() {
        return 0;
    }

    @Override // of2
    public final void u1(vf2 vf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        f31.u(vf2Var.getContext(), str);
    }

    @Override // of2
    public final void w(vf2 vf2Var, float f, float f2) {
        ti1 ti1Var = this.a.n;
        int i = ti1.U0;
        ti1Var.U0(vf2Var, 0.0f, 0.0f);
    }

    @Override // of2
    public final boolean w1() {
        return false;
    }

    @Override // of2
    public final boolean x0(long j) {
        return false;
    }

    @Override // of2
    public final void R0() {
    }

    @Override // of2
    public final void d2() {
    }

    @Override // of2
    public final void k2() {
    }

    @Override // of2
    public final void p0() {
    }

    @Override // of2
    public final void r() {
    }

    @Override // of2
    public final void z1() {
    }

    @Override // of2
    public final void B(vf2 vf2Var) {
    }

    @Override // of2
    public final void C0(vf2 vf2Var) {
    }

    @Override // of2
    public final void F(vf2 vf2Var) {
    }

    @Override // of2
    public final void G1(vf2 vf2Var) {
    }

    @Override // of2
    public final void I1(vf2 vf2Var) {
    }

    @Override // of2
    public final void K0(vf2 vf2Var) {
    }

    @Override // of2
    public final void P(vf2 vf2Var) {
    }

    @Override // of2
    public final void P0(vf2 vf2Var) {
    }

    @Override // of2
    public final void P1(vf2 vf2Var) {
    }

    @Override // of2
    public final void R(vf2 vf2Var) {
    }

    @Override // of2
    public final void S0(vf2 vf2Var) {
    }

    @Override // of2
    public final void U(hh7 hh7Var) {
    }

    @Override // of2
    public final void V0(vf2 vf2Var) {
    }

    @Override // of2
    public final void Y(int i) {
    }

    @Override // of2
    public final void d0(hh7 hh7Var) {
    }

    @Override // of2
    public final void e0(String str) {
    }

    @Override // of2
    public final void e2(vf2 vf2Var) {
    }

    @Override // of2
    public final void f1(vf2 vf2Var) {
    }

    @Override // of2
    public final void h0(vf2 vf2Var) {
    }

    @Override // of2
    public final void l1(eh7 eh7Var) {
    }

    @Override // of2
    public final void m2(vf2 vf2Var) {
    }

    @Override // of2
    public final void n(vf2 vf2Var) {
    }

    @Override // of2
    public final void v1(vf2 vf2Var) {
    }

    @Override // of2
    public final void A0(vf2 vf2Var, boolean z) {
    }

    @Override // of2
    public final void K1(String str, String str2) {
    }

    @Override // of2
    public final void N1(vf2 vf2Var, hj8 hj8Var) {
    }

    @Override // of2
    public final void V(vf2 vf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // of2
    public final void V1(vf2 vf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // of2
    public final void f0(vf2 vf2Var, int i) {
    }

    @Override // of2
    public final void k0(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // of2
    public final void k1(vf2 vf2Var, boolean z) {
    }

    @Override // of2
    public final void s0(vf2 vf2Var, long j) {
    }

    @Override // of2
    public final void x1(vf2 vf2Var, ct0 ct0Var) {
    }

    @Override // of2
    public final void E(vf2 vf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // of2
    public final void E1(vf2 vf2Var, TLObject tLObject, boolean z) {
    }

    @Override // of2
    public final void L0(vf2 vf2Var, float f, float f2) {
    }

    @Override // of2
    public final void e1(vf2 vf2Var, float f, float f2) {
    }

    @Override // of2
    public final void h2(vf2 vf2Var, boolean z, boolean z2) {
    }

    @Override // of2
    public final void m0(vf2 vf2Var, int i, int i2) {
    }

    @Override // of2
    public final void r1(vf2 vf2Var, boolean z, boolean z2) {
    }

    @Override // of2
    public final void A(vf2 vf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // of2
    public final void q(vf2 vf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // of2
    public final void T0(vf2 vf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // of2
    public final void a1(vf2 vf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }
}
