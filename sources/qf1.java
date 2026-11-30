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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qf1 implements zb2 {
    public final /* synthetic */ vf1 a;

    public qf1(vf1 vf1Var) {
        this.a = vf1Var;
    }

    @Override // zb2
    public final boolean A1(hm hmVar) {
        return false;
    }

    @Override // zb2
    public final boolean E(fc2 fc2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // zb2
    public final boolean G0(fc2 fc2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // zb2
    public final void H(fc2 fc2Var, int i, float f, float f2, boolean z) {
        a77 a77Var = fc2Var.getMessageObject().C;
        long B0 = a77.B0(a77Var.k);
        yf1 yf1Var = this.a.n;
        if (B0 == (-yf1Var.f.id)) {
            for (int i2 = 0; i2 < yf1Var.q0.size(); i2++) {
                a77 a77Var2 = (a77) yf1Var.q0.get(i2);
                if (a77Var2 != null && a77Var2.U != 1 && a77Var2.L1() == a77Var.L1()) {
                    yf1Var.b1(a77Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", yf1Var.f.id);
        bundle.putInt("message_id", a77Var.L1());
        yf1Var.presentFragment(new cv1(bundle));
    }

    @Override // zb2
    public final void I0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        a77 messageObject = fc2Var.getMessageObject();
        yf1 yf1Var = this.a.n;
        if (yf1Var.r0.contains(Long.valueOf(messageObject.T))) {
            yf1Var.r0.remove(Long.valueOf(messageObject.T));
        } else {
            yf1Var.r0.add(Long.valueOf(messageObject.T));
        }
        yf1Var.Z0(true);
        yf1Var.N0();
        yf1Var.F.f();
    }

    @Override // zb2
    public final nh8 J1() {
        return null;
    }

    @Override // zb2
    public final boolean K() {
        return false;
    }

    @Override // zb2
    public final void L(fc2 fc2Var, CharacterStyle characterStyle, boolean z) {
        TLRPC.WebPage webPage;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        yf1 yf1Var = this.a.n;
        if (characterStyle != null) {
            a77 messageObject = fc2Var.getMessageObject();
            if (characterStyle instanceof dcc) {
                ((dcc) characterStyle).a();
                if (hl.D3()) {
                    Toast.makeText(yf1Var.getParentActivity(), xd6.M0(2131743839, null), 0).show();
                    return;
                }
                return;
            }
            if (characterStyle instanceof hcc) {
                Long A = Utilities.A(((hcc) characterStyle).getURL());
                long longValue = A.longValue();
                if (longValue > 0) {
                    i4 = ((e) yf1Var).currentAccount;
                    TLRPC.User X1 = ef7.s1(i4).X1(A);
                    if (X1 != null) {
                        i5 = ((e) yf1Var).currentAccount;
                        ef7.s1(i5).I3(X1, null, yf1Var, 0);
                        return;
                    }
                    return;
                }
                i2 = ((e) yf1Var).currentAccount;
                TLRPC.Chat M0 = ef7.s1(i2).M0(Long.valueOf(-longValue));
                if (M0 != null) {
                    i3 = ((e) yf1Var).currentAccount;
                    ef7.s1(i3).I3(null, M0, yf1Var, 0);
                    return;
                }
                return;
            }
            if (characterStyle instanceof ecc) {
                String url = ((ecc) characterStyle).getURL();
                if (url.startsWith("@")) {
                    i = ((e) yf1Var).currentAccount;
                    ef7.s1(i).H3(url.substring(1), yf1Var, 0, null);
                    return;
                } else {
                    if (url.startsWith("#")) {
                        gk3 gk3Var = new gk3(null);
                        gk3Var.p2 = url;
                        yf1Var.presentFragment(gk3Var);
                        return;
                    }
                    return;
                }
            }
            String url2 = ((URLSpan) characterStyle).getURL();
            if (z) {
                nx0 i6 = tn8.i(yf1Var.getParentActivity(), false, 1, null);
                i6.P = url2;
                i6.Q = false;
                CharSequence[] charSequenceArr = {xd6.M0(2131747536, null), xd6.M0(2131751724, null)};
                oh ohVar = new oh((Object) this, (Object) url2, (byte) 2);
                i6.M = charSequenceArr;
                i6.L = ohVar;
                yf1Var.showDialog(i6);
                return;
            }
            if (characterStyle instanceof gcc) {
                String url3 = ((gcc) characterStyle).getURL();
                if (n01.h(url3)) {
                    n01.q(yf1Var.getParentActivity(), url3, true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yf1Var.getParentActivity());
                String M02 = xd6.M0(2131747498, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M02;
                idVar.U = xd6.a0(null, null, 2131747501, url3);
                alertDialog$Builder.j(xd6.M0(2131747536, null), new i01((Object) yf1Var, (Object) url3, (byte) 6));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                yf1Var.showDialog(idVar);
                return;
            }
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                String lowerCase = url2.toLowerCase();
                String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                if ((n01.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(messageObject) == null) {
                        yf1Var.createArticleViewer(false).L(messageObject, null, null, null);
                        return;
                    }
                    return;
                }
            }
            n01.q(yf1Var.getParentActivity(), url2, true);
        }
    }

    @Override // zb2
    public final boolean L1(long j) {
        return false;
    }

    @Override // zb2
    public final boolean M() {
        return false;
    }

    @Override // zb2
    public final String M0(fc2 fc2Var) {
        return null;
    }

    @Override // zb2
    public final int N() {
        return 0;
    }

    @Override // zb2
    public final int P(fc2 fc2Var) {
        return 0;
    }

    @Override // zb2
    public final boolean P0(fc2 fc2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // zb2
    public final boolean R1(a77 a77Var) {
        return true;
    }

    @Override // zb2
    public final lv1 S() {
        return null;
    }

    @Override // zb2
    public final void T1(fc2 fc2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        int i2;
        yf1 yf1Var = this.a.n;
        if (chat == null || chat == yf1Var.f) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        if (i != 0) {
            bundle.putInt("message_id", i);
        }
        i2 = ((e) yf1Var).currentAccount;
        if (ef7.s1(i2).C(bundle, yf1Var, null, null)) {
            yf1Var.presentFragment(new cv1(bundle), true);
        }
    }

    @Override // zb2
    public final boolean V1(fc2 fc2Var, TLRPC.User user) {
        int i;
        int i2;
        yb0 b;
        yf1 yf1Var = this.a.n;
        if (user != null) {
            long j = user.id;
            i = ((e) yf1Var).currentAccount;
            if (j != wec.h(i).e()) {
                ec0[] ec0VarArr = {ec0.d, ec0.h};
                TLRPC.UserFull Y1 = yf1Var.getMessagesController().Y1(user.id);
                if (Y1 != null) {
                    b = yb0.c(user, Y1, ec0VarArr);
                } else {
                    i2 = ((e) yf1Var).classGuid;
                    b = yb0.b(user, i2, ec0VarArr);
                }
                if (zi4.h(b)) {
                    zi4.t().J((ViewGroup) yf1Var.fragmentView, yf1Var.getResourceProvider(), b, new i01(this, fc2Var, user));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // zb2
    public final void W(fc2 fc2Var, TLRPC.User user, float f, float f2) {
        int i;
        if (user != null) {
            long j = user.id;
            i = ((e) this.a.n).currentAccount;
            if (j != wec.h(i).e()) {
                a(user);
            }
        }
    }

    @Override // zb2
    public final boolean W1(fc2 fc2Var) {
        return false;
    }

    @Override // zb2
    public final boolean Z() {
        return false;
    }

    public final void a(TLRPC.User user) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        yf1 yf1Var = this.a.n;
        long j = user.id;
        int i = yf1.R0;
        yf1Var.I0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.x3(0);
        yf1Var.presentFragment(profileActivity);
    }

    @Override // zb2
    public final CharacterStyle a0(fc2 fc2Var) {
        return null;
    }

    @Override // zb2
    public final void a1(fc2 fc2Var) {
        vf1 vf1Var = this.a;
        yf1 yf1Var = vf1Var.n;
        if (yf1Var.getParentActivity() == null) {
            return;
        }
        yf1Var.showDialog(dia.H0(vf1Var.c, fc2Var.getMessageObject(), null, gd2.T(yf1Var.f) && !yf1Var.f.megagroup, null));
    }

    @Override // zb2
    public final void a2(fc2 fc2Var, float f, float f2) {
        yf1 yf1Var = this.a.n;
        int i = yf1.R0;
        yf1Var.L0(fc2Var, 0.0f, 0.0f);
    }

    @Override // zb2
    public final boolean b() {
        return true;
    }

    @Override // zb2
    public final boolean c0() {
        return true;
    }

    @Override // zb2
    public final boolean h() {
        return true;
    }

    @Override // zb2
    public final void i() {
        a.t();
        boolean z = g11.a;
        a.q();
        n01.u(this.a.n.getParentActivity(), g11.g);
    }

    @Override // zb2
    public final boolean i1() {
        return false;
    }

    @Override // zb2
    public final boolean i2(int i) {
        return false;
    }

    @Override // zb2
    public final /* synthetic */ boolean j1(a77 a77Var) {
        return dp1.a(a77Var);
    }

    @Override // zb2
    public final boolean j2(fc2 fc2Var, a77 a77Var) {
        if (a77.Q4(a77Var.k) || a77Var.g4()) {
            boolean V = MediaController.z().V(a77Var);
            MediaController.z().u0(null, false);
            return V;
        }
        if (a77Var.I3()) {
            return MediaController.z().q0(this.a.n.q0, a77Var, 0L, true, null, 0L);
        }
        return false;
    }

    @Override // zb2
    public final boolean k0(fc2 fc2Var, boolean z) {
        return false;
    }

    @Override // zb2
    public final boolean k1(fc2 fc2Var, int i) {
        return false;
    }

    @Override // zb2
    public final zpb l2() {
        return null;
    }

    @Override // zb2
    public final boolean o0(fc2 fc2Var, TLRPC.Chat chat) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f3, code lost:
    
        if (r13.exists() == false) goto L51;
     */
    @Override // zb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q0(fc2 fc2Var, float f, float f2, boolean z) {
        int i;
        File file;
        yf1 yf1Var = this.a.n;
        a77 messageObject = fc2Var.getMessageObject();
        if (a77.j1(messageObject.k) != null) {
            yf1Var.showDialog(new p8b(yf1Var.getParentActivity(), yf1Var, a77.j1(messageObject.k), null, null, null));
            return;
        }
        File file2 = null;
        if (a77.K4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.Z4()) || a77.t3(messageObject.k))) {
            PhotoViewer.r0().T1(null, yf1Var, null);
            PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, yf1Var.D0);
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
                    zc4 fileLoader = yf1Var.getFileLoader();
                    TLRPC.Message message = messageObject.k;
                    fileLoader.getClass();
                    file2 = zc4.N(message, false, true);
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (Build.VERSION.SDK_INT >= 24) {
                    intent.setFlags(1);
                    Activity parentActivity = yf1Var.getParentActivity();
                    a.d();
                    intent.setDataAndType(FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", file2), "video/mp4");
                } else {
                    intent.setDataAndType(Uri.fromFile(file2), "video/mp4");
                }
                yf1Var.getParentActivity().startActivityForResult(intent, 500);
                return;
            } catch (Exception unused) {
                int i3 = yf1.R0;
                yf1Var.J0(messageObject);
                return;
            }
        }
        if (i2 == 4) {
            if (hl.I1(yf1Var)) {
                df6 df6Var = new df6(0);
                df6Var.F0(messageObject);
                yf1Var.presentFragment(df6Var);
                return;
            }
            return;
        }
        if (i2 == 9 || i2 == 0) {
            if (messageObject.I0().toLowerCase().endsWith("attheme")) {
                String str2 = messageObject.k.attachPath;
                if (str2 != null && str2.length() != 0) {
                    file = new File(messageObject.k.attachPath);
                }
                file = null;
                if (file == null) {
                    zc4 fileLoader2 = yf1Var.getFileLoader();
                    TLRPC.Message message2 = messageObject.k;
                    fileLoader2.getClass();
                    File N = zc4.N(message2, false, true);
                    if (N.exists()) {
                        file = N;
                    }
                }
                zr zrVar = yf1Var.y;
                if (zrVar != null) {
                    if (zrVar.M0() < yf1Var.y.A() - 1) {
                        yf1Var.i0 = yf1Var.y.K0();
                        ba9 ba9Var = (ba9) yf1Var.w.L(yf1Var.i0);
                        if (ba9Var != null) {
                            yf1Var.j0 = ba9Var.a.getTop();
                        } else {
                            yf1Var.i0 = -1;
                        }
                    } else {
                        yf1Var.i0 = -1;
                    }
                }
                wrb u = xrb.u(file, messageObject.I0(), null, true);
                if (u != null) {
                    yf1Var.presentFragment(new nub(u));
                    return;
                }
                yf1Var.i0 = -1;
            }
            try {
                hl.s2(messageObject, yf1Var.getParentActivity(), null, false);
            } catch (Exception unused2) {
                int i4 = yf1.R0;
                yf1Var.J0(messageObject);
            }
        }
    }

    @Override // zb2
    public final void q1(fc2 fc2Var, int i) {
        TLRPC.WebPage webPage;
        int i2;
        yf1 yf1Var = this.a.n;
        a77 messageObject = fc2Var.getMessageObject();
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = messageObject.L1;
        if (tL_channelAdminLogEvent != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionEditMessage)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -a77.B0(messageObject.k));
            bundle.putInt("message_id", messageObject.L1());
            cv1 cv1Var = new cv1(bundle);
            if (gd2.c0(yf1Var.f)) {
                long B0 = a77.B0(messageObject.k);
                i2 = ((e) yf1Var).currentAccount;
                up4.a(cv1Var, th7.a(B0, a77.b2(i2, messageObject.k, true, false)));
            }
            yf1Var.presentFragment(cv1Var);
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if (messageMedia == null || (webPage = messageMedia.webpage) == null || webPage.cached_page == null) {
                return;
            }
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(messageObject) == null) {
                yf1Var.createArticleViewer(false).L(messageObject, null, null, null);
                return;
            }
            return;
        }
        if (i != 5) {
            TLRPC.MessageMedia messageMedia2 = messageObject.k.media;
            if (messageMedia2 == null || messageMedia2.webpage == null) {
                return;
            }
            n01.u(yf1Var.getParentActivity(), messageObject.k.media.webpage.url);
            return;
        }
        TLRPC.User X1 = yf1Var.getMessagesController().X1(Long.valueOf(messageObject.k.media.user_id));
        TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
        String str = messageMedia3.vcard;
        String str2 = messageMedia3.first_name;
        String str3 = messageMedia3.last_name;
        try {
            File g1 = hl.g1();
            g1.mkdirs();
            File file = new File(g1, "vcard.vcf");
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
            bufferedWriter.write(str);
            bufferedWriter.close();
            yf1Var.showDialog(new wa8(yf1Var, null, X1, null, file, null, str2, str3, null));
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // zb2
    public final boolean s0(fc2 fc2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // zb2
    public final String t(long j) {
        return null;
    }

    @Override // zb2
    public final void t1(a77 a77Var, String str, String str2, String str3, String str4, int i, int i2) {
        yf1 yf1Var = this.a.n;
        uv3.J0(yf1Var, a77Var, yf1Var.D0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override // zb2
    public final void u(fc2 fc2Var, float f, float f2) {
        yf1 yf1Var = this.a.n;
        int i = yf1.R0;
        yf1Var.L0(fc2Var, 0.0f, 0.0f);
    }

    @Override // zb2
    public final void u1(fc2 fc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        n01.u(fc2Var.getContext(), str);
    }

    @Override // zb2
    public final boolean w0(fc2 fc2Var) {
        return false;
    }

    @Override // zb2
    public final boolean w1() {
        return false;
    }

    @Override // zb2
    public final boolean y0(long j) {
        return false;
    }

    @Override // zb2
    public final void A(fc2 fc2Var) {
    }

    @Override // zb2
    public final void C0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void G(fc2 fc2Var) {
    }

    @Override // zb2
    public final void G1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void I1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void J0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void N0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void N1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void O(fc2 fc2Var) {
    }

    @Override // zb2
    public final void Q(fc2 fc2Var) {
    }

    @Override // zb2
    public final void Q0() {
    }

    @Override // zb2
    public final void T(a77 a77Var) {
    }

    @Override // zb2
    public final void U0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void Y(int i) {
    }

    @Override // zb2
    public final void Y0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void d() {
    }

    @Override // zb2
    public final void d0(a77 a77Var) {
    }

    @Override // zb2
    public final void d2() {
    }

    @Override // zb2
    public final void e2(fc2 fc2Var) {
    }

    @Override // zb2
    public final void g0(String str) {
    }

    @Override // zb2
    public final void h1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void j0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void k(fc2 fc2Var) {
    }

    @Override // zb2
    public final void k2() {
    }

    @Override // zb2
    public final void m2(fc2 fc2Var) {
    }

    @Override // zb2
    public final void n1(x67 x67Var) {
    }

    @Override // zb2
    public final void q() {
    }

    @Override // zb2
    public final void r0() {
    }

    @Override // zb2
    public final void v1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void z1() {
    }

    @Override // zb2
    public final void A0(fc2 fc2Var, boolean z) {
    }

    @Override // zb2
    public final void K1(String str, String str2) {
    }

    @Override // zb2
    public final void M1(fc2 fc2Var, x68 x68Var) {
    }

    @Override // zb2
    public final void U(fc2 fc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // zb2
    public final void U1(fc2 fc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // zb2
    public final void h0(fc2 fc2Var, int i) {
    }

    @Override // zb2
    public final void l0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // zb2
    public final void l1(fc2 fc2Var, boolean z) {
    }

    @Override // zb2
    public final void u0(fc2 fc2Var, long j) {
    }

    @Override // zb2
    public final void y1(fc2 fc2Var, iq0 iq0Var) {
    }

    @Override // zb2
    public final void F(fc2 fc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // zb2
    public final void F1(fc2 fc2Var, TLObject tLObject, boolean z) {
    }

    @Override // zb2
    public final void K0(fc2 fc2Var, float f, float f2) {
    }

    @Override // zb2
    public final void f1(fc2 fc2Var, float f, float f2) {
    }

    @Override // zb2
    public final void h2(fc2 fc2Var, boolean z, boolean z2) {
    }

    @Override // zb2
    public final void n0(fc2 fc2Var, int i, int i2) {
    }

    @Override // zb2
    public final void r1(fc2 fc2Var, boolean z, boolean z2) {
    }

    @Override // zb2
    public final void m(fc2 fc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // zb2
    public final void z(fc2 fc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // zb2
    public final void V0(fc2 fc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // zb2
    public final void c1(fc2 fc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }
}
