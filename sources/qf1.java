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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qf1 implements yb2 {
    public final /* synthetic */ vf1 a;

    public qf1(vf1 vf1Var) {
        this.a = vf1Var;
    }

    @Override // yb2
    public final boolean A1(gm gmVar) {
        return false;
    }

    @Override // yb2
    public final boolean E(ec2 ec2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // yb2
    public final boolean G0(ec2 ec2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // yb2
    public final void H(ec2 ec2Var, int i, float f, float f2, boolean z) {
        y57 y57Var = ec2Var.getMessageObject().C;
        long B0 = y57.B0(y57Var.k);
        yf1 yf1Var = this.a.n;
        if (B0 == (-yf1Var.f.id)) {
            for (int i2 = 0; i2 < yf1Var.q0.size(); i2++) {
                y57 y57Var2 = (y57) yf1Var.q0.get(i2);
                if (y57Var2 != null && y57Var2.U != 1 && y57Var2.L1() == y57Var.L1()) {
                    yf1Var.b1(y57Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", yf1Var.f.id);
        bundle.putInt("message_id", y57Var.L1());
        yf1Var.presentFragment(new cv1(bundle));
    }

    @Override // yb2
    public final void I0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        y57 messageObject = ec2Var.getMessageObject();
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

    @Override // yb2
    public final fg8 J1() {
        return null;
    }

    @Override // yb2
    public final boolean K() {
        return false;
    }

    @Override // yb2
    public final void L(ec2 ec2Var, CharacterStyle characterStyle, boolean z) {
        TLRPC.WebPage webPage;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        yf1 yf1Var = this.a.n;
        if (characterStyle != null) {
            y57 messageObject = ec2Var.getMessageObject();
            if (characterStyle instanceof wac) {
                ((wac) characterStyle).a();
                if (gl.D3()) {
                    Toast.makeText(yf1Var.getParentActivity(), sc6.M0(2131743839, null), 0).show();
                    return;
                }
                return;
            }
            if (characterStyle instanceof abc) {
                Long A = Utilities.A(((abc) characterStyle).getURL());
                long longValue = A.longValue();
                if (longValue > 0) {
                    i4 = ((e) yf1Var).currentAccount;
                    TLRPC.User X1 = ce7.s1(i4).X1(A);
                    if (X1 != null) {
                        i5 = ((e) yf1Var).currentAccount;
                        ce7.s1(i5).I3(X1, null, yf1Var, 0);
                        return;
                    }
                    return;
                }
                i2 = ((e) yf1Var).currentAccount;
                TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(-longValue));
                if (M0 != null) {
                    i3 = ((e) yf1Var).currentAccount;
                    ce7.s1(i3).I3(null, M0, yf1Var, 0);
                    return;
                }
                return;
            }
            if (characterStyle instanceof xac) {
                String url = ((xac) characterStyle).getURL();
                if (url.startsWith("@")) {
                    i = ((e) yf1Var).currentAccount;
                    ce7.s1(i).H3(url.substring(1), yf1Var, 0, null);
                    return;
                } else {
                    if (url.startsWith("#")) {
                        dk3 dk3Var = new dk3(null);
                        dk3Var.p2 = url;
                        yf1Var.presentFragment(dk3Var);
                        return;
                    }
                    return;
                }
            }
            String url2 = ((URLSpan) characterStyle).getURL();
            if (z) {
                nx0 i6 = km8.i(yf1Var.getParentActivity(), false, 1, null);
                i6.P = url2;
                i6.Q = false;
                CharSequence[] charSequenceArr = {sc6.M0(2131747536, null), sc6.M0(2131751724, null)};
                nh nhVar = new nh((Object) this, (Object) url2, (byte) 2);
                i6.M = charSequenceArr;
                i6.L = nhVar;
                yf1Var.showDialog(i6);
                return;
            }
            if (characterStyle instanceof zac) {
                String url3 = ((zac) characterStyle).getURL();
                if (n01.h(url3)) {
                    n01.q(yf1Var.getParentActivity(), url3, true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yf1Var.getParentActivity());
                String M02 = sc6.M0(2131747498, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M02;
                hdVar.U = sc6.a0(null, null, 2131747501, url3);
                alertDialog$Builder.j(sc6.M0(2131747536, null), new i01((Object) yf1Var, (Object) url3, (byte) 6));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                yf1Var.showDialog(hdVar);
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

    @Override // yb2
    public final boolean L1(long j) {
        return false;
    }

    @Override // yb2
    public final boolean M() {
        return false;
    }

    @Override // yb2
    public final String M0(ec2 ec2Var) {
        return null;
    }

    @Override // yb2
    public final int N() {
        return 0;
    }

    @Override // yb2
    public final int P(ec2 ec2Var) {
        return 0;
    }

    @Override // yb2
    public final boolean P0(ec2 ec2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // yb2
    public final boolean R1(y57 y57Var) {
        return true;
    }

    @Override // yb2
    public final lv1 S() {
        return null;
    }

    @Override // yb2
    public final void T1(ec2 ec2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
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
        if (ce7.s1(i2).C(bundle, yf1Var, null, null)) {
            yf1Var.presentFragment(new cv1(bundle), true);
        }
    }

    @Override // yb2
    public final boolean V1(ec2 ec2Var, TLRPC.User user) {
        int i;
        int i2;
        yb0 b;
        yf1 yf1Var = this.a.n;
        if (user != null) {
            long j = user.id;
            i = ((e) yf1Var).currentAccount;
            if (j != pdc.h(i).e()) {
                ec0[] ec0VarArr = {ec0.d, ec0.h};
                TLRPC.UserFull Y1 = yf1Var.getMessagesController().Y1(user.id);
                if (Y1 != null) {
                    b = yb0.c(user, Y1, ec0VarArr);
                } else {
                    i2 = ((e) yf1Var).classGuid;
                    b = yb0.b(user, i2, ec0VarArr);
                }
                if (si4.i(b)) {
                    si4.r().J((ViewGroup) yf1Var.fragmentView, yf1Var.getResourceProvider(), b, new i01(this, ec2Var, user));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // yb2
    public final void W(ec2 ec2Var, TLRPC.User user, float f, float f2) {
        int i;
        if (user != null) {
            long j = user.id;
            i = ((e) this.a.n).currentAccount;
            if (j != pdc.h(i).e()) {
                a(user);
            }
        }
    }

    @Override // yb2
    public final boolean W1(ec2 ec2Var) {
        return false;
    }

    @Override // yb2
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

    @Override // yb2
    public final CharacterStyle a0(ec2 ec2Var) {
        return null;
    }

    @Override // yb2
    public final void a1(ec2 ec2Var) {
        vf1 vf1Var = this.a;
        yf1 yf1Var = vf1Var.n;
        if (yf1Var.getParentActivity() == null) {
            return;
        }
        yf1Var.showDialog(xga.H0(vf1Var.c, ec2Var.getMessageObject(), null, fd2.T(yf1Var.f) && !yf1Var.f.megagroup, null));
    }

    @Override // yb2
    public final void a2(ec2 ec2Var, float f, float f2) {
        yf1 yf1Var = this.a.n;
        int i = yf1.R0;
        yf1Var.L0(ec2Var, 0.0f, 0.0f);
    }

    @Override // yb2
    public final boolean b() {
        return true;
    }

    @Override // yb2
    public final boolean c0() {
        return true;
    }

    @Override // yb2
    public final boolean h() {
        return true;
    }

    @Override // yb2
    public final void i() {
        a.t();
        boolean z = g11.a;
        a.q();
        n01.u(this.a.n.getParentActivity(), g11.g);
    }

    @Override // yb2
    public final boolean i1() {
        return false;
    }

    @Override // yb2
    public final boolean i2(int i) {
        return false;
    }

    @Override // yb2
    public final /* synthetic */ boolean j1(y57 y57Var) {
        return dp1.a(y57Var);
    }

    @Override // yb2
    public final boolean j2(ec2 ec2Var, y57 y57Var) {
        if (y57.Q4(y57Var.k) || y57Var.g4()) {
            boolean W = MediaController.z().W(y57Var);
            MediaController.z().v0(null, false);
            return W;
        }
        if (y57Var.I3()) {
            return MediaController.z().r0(this.a.n.q0, y57Var, 0L, true, null, 0L);
        }
        return false;
    }

    @Override // yb2
    public final boolean k0(ec2 ec2Var, boolean z) {
        return false;
    }

    @Override // yb2
    public final boolean k1(ec2 ec2Var, int i) {
        return false;
    }

    @Override // yb2
    public final rob l2() {
        return null;
    }

    @Override // yb2
    public final boolean o0(ec2 ec2Var, TLRPC.Chat chat) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f3, code lost:
    
        if (r13.exists() == false) goto L51;
     */
    @Override // yb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q0(ec2 ec2Var, float f, float f2, boolean z) {
        int i;
        File file;
        yf1 yf1Var = this.a.n;
        y57 messageObject = ec2Var.getMessageObject();
        if (y57.j1(messageObject.k) != null) {
            yf1Var.showDialog(new i7b(yf1Var.getParentActivity(), yf1Var, y57.j1(messageObject.k), null, null, null));
            return;
        }
        File file2 = null;
        if (y57.K4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.Z4()) || y57.t3(messageObject.k))) {
            PhotoViewer.q0().T1(null, yf1Var, null);
            PhotoViewer.q0().l1(messageObject, null, 0L, 0L, 0L, yf1Var.D0);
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
                    tc4 fileLoader = yf1Var.getFileLoader();
                    TLRPC.Message message = messageObject.k;
                    fileLoader.getClass();
                    file2 = tc4.N(message, false, true);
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
            if (gl.I1(yf1Var)) {
                yd6 yd6Var = new yd6(0);
                yd6Var.F0(messageObject);
                yf1Var.presentFragment(yd6Var);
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
                    tc4 fileLoader2 = yf1Var.getFileLoader();
                    TLRPC.Message message2 = messageObject.k;
                    fileLoader2.getClass();
                    File N = tc4.N(message2, false, true);
                    if (N.exists()) {
                        file = N;
                    }
                }
                zr zrVar = yf1Var.y;
                if (zrVar != null) {
                    if (zrVar.M0() < yf1Var.y.A() - 1) {
                        yf1Var.i0 = yf1Var.y.K0();
                        v89 v89Var = (v89) yf1Var.w.L(yf1Var.i0);
                        if (v89Var != null) {
                            yf1Var.j0 = v89Var.a.getTop();
                        } else {
                            yf1Var.i0 = -1;
                        }
                    } else {
                        yf1Var.i0 = -1;
                    }
                }
                oqb u = pqb.u(file, messageObject.I0(), null, true);
                if (u != null) {
                    yf1Var.presentFragment(new ftb(u));
                    return;
                }
                yf1Var.i0 = -1;
            }
            try {
                gl.s2(messageObject, yf1Var.getParentActivity(), null, false);
            } catch (Exception unused2) {
                int i4 = yf1.R0;
                yf1Var.J0(messageObject);
            }
        }
    }

    @Override // yb2
    public final void q1(ec2 ec2Var, int i) {
        TLRPC.WebPage webPage;
        int i2;
        yf1 yf1Var = this.a.n;
        y57 messageObject = ec2Var.getMessageObject();
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = messageObject.L1;
        if (tL_channelAdminLogEvent != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionEditMessage)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -y57.B0(messageObject.k));
            bundle.putInt("message_id", messageObject.L1());
            cv1 cv1Var = new cv1(bundle);
            if (fd2.c0(yf1Var.f)) {
                long B0 = y57.B0(messageObject.k);
                i2 = ((e) yf1Var).currentAccount;
                pp4.a(cv1Var, qg7.a(B0, y57.b2(i2, messageObject.k, true, false)));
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
            File g1 = gl.g1();
            g1.mkdirs();
            File file = new File(g1, "vcard.vcf");
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
            bufferedWriter.write(str);
            bufferedWriter.close();
            yf1Var.showDialog(new p98(yf1Var, null, X1, null, file, null, str2, str3, null));
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // yb2
    public final boolean s0(ec2 ec2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // yb2
    public final void t1(y57 y57Var, String str, String str2, String str3, String str4, int i, int i2) {
        yf1 yf1Var = this.a.n;
        rv3.J0(yf1Var, y57Var, yf1Var.D0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override // yb2
    public final String u(long j) {
        return null;
    }

    @Override // yb2
    public final void u1(ec2 ec2Var, TLRPC.WebPage webPage, String str, boolean z) {
        n01.u(ec2Var.getContext(), str);
    }

    @Override // yb2
    public final void v(ec2 ec2Var, float f, float f2) {
        yf1 yf1Var = this.a.n;
        int i = yf1.R0;
        yf1Var.L0(ec2Var, 0.0f, 0.0f);
    }

    @Override // yb2
    public final boolean w0(ec2 ec2Var) {
        return false;
    }

    @Override // yb2
    public final boolean w1() {
        return false;
    }

    @Override // yb2
    public final boolean y0(long j) {
        return false;
    }

    @Override // yb2
    public final void Q0() {
    }

    @Override // yb2
    public final void d() {
    }

    @Override // yb2
    public final void d2() {
    }

    @Override // yb2
    public final void k2() {
    }

    @Override // yb2
    public final void r() {
    }

    @Override // yb2
    public final void r0() {
    }

    @Override // yb2
    public final void z1() {
    }

    @Override // yb2
    public final void A(ec2 ec2Var) {
    }

    @Override // yb2
    public final void C0(ec2 ec2Var) {
    }

    @Override // yb2
    public final void G(ec2 ec2Var) {
    }

    @Override // yb2
    public final void G1(ec2 ec2Var) {
    }

    @Override // yb2
    public final void I1(ec2 ec2Var) {
    }

    @Override // yb2
    public final void J0(ec2 ec2Var) {
    }

    @Override // yb2
    public final void N0(ec2 ec2Var) {
    }

    @Override // yb2
    public final void N1(ec2 ec2Var) {
    }

    @Override // yb2
    public final void O(ec2 ec2Var) {
    }

    @Override // yb2
    public final void Q(ec2 ec2Var) {
    }

    @Override // yb2
    public final void T(y57 y57Var) {
    }

    @Override // yb2
    public final void U0(ec2 ec2Var) {
    }

    @Override // yb2
    public final void Y(int i) {
    }

    @Override // yb2
    public final void Y0(ec2 ec2Var) {
    }

    @Override // yb2
    public final void d0(y57 y57Var) {
    }

    @Override // yb2
    public final void e2(ec2 ec2Var) {
    }

    @Override // yb2
    public final void g0(String str) {
    }

    @Override // yb2
    public final void h1(ec2 ec2Var) {
    }

    @Override // yb2
    public final void j0(ec2 ec2Var) {
    }

    @Override // yb2
    public final void l(ec2 ec2Var) {
    }

    @Override // yb2
    public final void m2(ec2 ec2Var) {
    }

    @Override // yb2
    public final void n1(v57 v57Var) {
    }

    @Override // yb2
    public final void v1(ec2 ec2Var) {
    }

    @Override // yb2
    public final void A0(ec2 ec2Var, boolean z) {
    }

    @Override // yb2
    public final void K1(String str, String str2) {
    }

    @Override // yb2
    public final void M1(ec2 ec2Var, q58 q58Var) {
    }

    @Override // yb2
    public final void U(ec2 ec2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // yb2
    public final void U1(ec2 ec2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // yb2
    public final void h0(ec2 ec2Var, int i) {
    }

    @Override // yb2
    public final void l0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // yb2
    public final void l1(ec2 ec2Var, boolean z) {
    }

    @Override // yb2
    public final void u0(ec2 ec2Var, long j) {
    }

    @Override // yb2
    public final void y1(ec2 ec2Var, iq0 iq0Var) {
    }

    @Override // yb2
    public final void F(ec2 ec2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // yb2
    public final void F1(ec2 ec2Var, TLObject tLObject, boolean z) {
    }

    @Override // yb2
    public final void K0(ec2 ec2Var, float f, float f2) {
    }

    @Override // yb2
    public final void f1(ec2 ec2Var, float f, float f2) {
    }

    @Override // yb2
    public final void h2(ec2 ec2Var, boolean z, boolean z2) {
    }

    @Override // yb2
    public final void n0(ec2 ec2Var, int i, int i2) {
    }

    @Override // yb2
    public final void r1(ec2 ec2Var, boolean z, boolean z2) {
    }

    @Override // yb2
    public final void m(ec2 ec2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // yb2
    public final void z(ec2 ec2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // yb2
    public final void V0(ec2 ec2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // yb2
    public final void c1(ec2 ec2Var, ArrayList arrayList, int i, int i2, int i3) {
    }
}
