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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ri1 implements wf2 {
    public final /* synthetic */ vi1 a;

    public ri1(vi1 vi1Var) {
        this.a = vi1Var;
    }

    @Override // wf2
    public final boolean A(dg2 dg2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // wf2
    public final void F(dg2 dg2Var, int i, float f, float f2, boolean z) {
        qh7 qh7Var = dg2Var.getMessageObject().C;
        long E0 = qh7.E0(qh7Var.k);
        yi1 yi1Var = this.a.n;
        if (E0 == (-yi1Var.f.id)) {
            for (int i2 = 0; i2 < yi1Var.t0.size(); i2++) {
                qh7 qh7Var2 = (qh7) yi1Var.t0.get(i2);
                if (qh7Var2 != null && qh7Var2.U != ee2.b && qh7Var2.P1() == qh7Var.P1()) {
                    yi1Var.k1(qh7Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", yi1Var.f.id);
        bundle.putInt("message_id", qh7Var.P1());
        yi1Var.presentFragment(new wx1(bundle));
    }

    @Override // wf2
    public final boolean F0(dg2 dg2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // wf2
    public final boolean G() {
        return false;
    }

    @Override // wf2
    public final cu8 G1() {
        return null;
    }

    @Override // wf2
    public final void H(dg2 dg2Var, CharacterStyle characterStyle, boolean z) {
        TLRPC.WebPage webPage;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        yi1 yi1Var = this.a.n;
        if (characterStyle != null) {
            qh7 messageObject = dg2Var.getMessageObject();
            if (characterStyle instanceof bsc) {
                ((bsc) characterStyle).a();
                if (cn.G3()) {
                    Toast.makeText(yi1Var.getParentActivity(), uo6.M0(2131743643, null), 0).show();
                    return;
                }
                return;
            }
            if (characterStyle instanceof fsc) {
                Long A = Utilities.A(((fsc) characterStyle).getURL());
                long longValue = A.longValue();
                if (longValue > 0) {
                    i4 = ((e) yi1Var).currentAccount;
                    TLRPC.User b2 = cq7.w1(i4).b2(A);
                    if (b2 != null) {
                        i5 = ((e) yi1Var).currentAccount;
                        cq7.w1(i5).O3(b2, null, yi1Var, 0);
                        return;
                    }
                    return;
                }
                i2 = ((e) yi1Var).currentAccount;
                TLRPC.Chat O0 = cq7.w1(i2).O0(Long.valueOf(-longValue));
                if (O0 != null) {
                    i3 = ((e) yi1Var).currentAccount;
                    cq7.w1(i3).O3(null, O0, yi1Var, 0);
                    return;
                }
                return;
            }
            if (characterStyle instanceof csc) {
                String url = ((csc) characterStyle).getURL();
                if (url.startsWith("@")) {
                    i = ((e) yi1Var).currentAccount;
                    cq7.w1(i).N3(url.substring(1), yi1Var, 0, null);
                    return;
                } else {
                    if (url.startsWith("#")) {
                        eq3 eq3Var = new eq3(null);
                        eq3Var.s2 = url;
                        yi1Var.presentFragment(eq3Var);
                        return;
                    }
                    return;
                }
            }
            String url2 = ((URLSpan) characterStyle).getURL();
            if (z) {
                h01 j = k09.j(yi1Var.getParentActivity(), false, 1, null);
                j.R = url2;
                j.S = false;
                CharSequence[] charSequenceArr = {uo6.M0(2131747382, null), uo6.M0(2131751690, null)};
                jj jjVar = new jj((Object) this, (Object) url2, (byte) 2);
                j.O = charSequenceArr;
                j.N = jjVar;
                yi1Var.showDialog(j);
                return;
            }
            if (characterStyle instanceof esc) {
                String url3 = ((esc) characterStyle).getURL();
                if (k31.h(url3)) {
                    k31.q(yi1Var.getParentActivity(), url3, true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yi1Var.getParentActivity());
                String M0 = uo6.M0(2131747344, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.a0(null, null, 2131747347, url3);
                alertDialog$Builder.j(uo6.M0(2131747382, null), new e31((Object) yi1Var, (Object) url3, (byte) 6));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                yi1Var.showDialog(efVar);
                return;
            }
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                String lowerCase = url2.toLowerCase();
                String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                if ((k31.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(messageObject) == null) {
                        yi1Var.createArticleViewer(false).L(messageObject, null, null, null);
                        return;
                    }
                    return;
                }
            }
            k31.q(yi1Var.getParentActivity(), url2, true);
        }
    }

    @Override // wf2
    public final void H0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        qh7 messageObject = dg2Var.getMessageObject();
        yi1 yi1Var = this.a.n;
        if (yi1Var.u0.contains(Long.valueOf(messageObject.T))) {
            yi1Var.u0.remove(Long.valueOf(messageObject.T));
        } else {
            yi1Var.u0.add(Long.valueOf(messageObject.T));
        }
        yi1Var.i1(true);
        yi1Var.W0();
        yi1Var.I.f();
    }

    @Override // wf2
    public final boolean I() {
        return false;
    }

    @Override // wf2
    public final boolean I1(long j) {
        return false;
    }

    @Override // wf2
    public final int N() {
        return 0;
    }

    @Override // wf2
    public final String N0(dg2 dg2Var) {
        return null;
    }

    @Override // wf2
    public final int P(dg2 dg2Var) {
        return 0;
    }

    @Override // wf2
    public final boolean P0(dg2 dg2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // wf2
    public final boolean Q1(qh7 qh7Var) {
        return true;
    }

    @Override // wf2
    public final gy1 R() {
        return null;
    }

    @Override // wf2
    public final void R1(dg2 dg2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        int i2;
        yi1 yi1Var = this.a.n;
        if (chat == null || chat == yi1Var.f) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        if (i != 0) {
            bundle.putInt("message_id", i);
        }
        i2 = ((e) yi1Var).currentAccount;
        if (cq7.w1(i2).C(bundle, yi1Var, null, null)) {
            yi1Var.presentFragment(new wx1(bundle), true);
        }
    }

    @Override // wf2
    public final boolean T1(dg2 dg2Var, TLRPC.User user) {
        int i;
        int i2;
        se0 b;
        yi1 yi1Var = this.a.n;
        if (user != null) {
            long j = user.id;
            i = ((e) yi1Var).currentAccount;
            if (j != yuc.h(i).e()) {
                ye0[] ye0VarArr = {ye0.d, ye0.h};
                TLRPC.UserFull c2 = yi1Var.getMessagesController().c2(user.id);
                if (c2 != null) {
                    b = se0.c(user, c2, ye0VarArr);
                } else {
                    i2 = ((e) yi1Var).classGuid;
                    b = se0.b(user, i2, ye0VarArr);
                }
                if (tq4.h(b)) {
                    tq4.q().G((ViewGroup) yi1Var.fragmentView, yi1Var.getResourceProvider(), b, new e31(this, dg2Var, user));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // wf2
    public final void U(dg2 dg2Var, TLRPC.User user, float f, float f2) {
        int i;
        if (user != null) {
            long j = user.id;
            i = ((e) this.a.n).currentAccount;
            if (j != yuc.h(i).e()) {
                a(user);
            }
        }
    }

    @Override // wf2
    public final boolean V1(dg2 dg2Var) {
        return false;
    }

    @Override // wf2
    public final boolean W() {
        return false;
    }

    @Override // wf2
    public final void W0(dg2 dg2Var) {
        vi1 vi1Var = this.a;
        yi1 yi1Var = vi1Var.n;
        if (yi1Var.getParentActivity() == null) {
            return;
        }
        yi1Var.showDialog(jwa.C0(vi1Var.c, dg2Var.getMessageObject(), null, fh2.T(yi1Var.f) && !yi1Var.f.megagroup, null));
    }

    @Override // wf2
    public final CharacterStyle X(dg2 dg2Var) {
        return null;
    }

    @Override // wf2
    public final void Z1(dg2 dg2Var, float f, float f2) {
        yi1 yi1Var = this.a.n;
        int i = yi1.U0;
        yi1Var.U0(dg2Var, 0.0f, 0.0f);
    }

    public final void a(TLRPC.User user) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        yi1 yi1Var = this.a.n;
        long j = user.id;
        int i = yi1.U0;
        yi1Var.R0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.V3(0);
        yi1Var.presentFragment(profileActivity);
    }

    @Override // wf2
    public final boolean a0() {
        return true;
    }

    @Override // wf2
    public final boolean b() {
        return true;
    }

    @Override // wf2
    public final boolean d1() {
        return false;
    }

    @Override // wf2
    public final /* synthetic */ boolean e1(qh7 qh7Var) {
        return bs1.a(qh7Var);
    }

    @Override // wf2
    public final boolean e2(int i) {
        return false;
    }

    @Override // wf2
    public final boolean f() {
        return true;
    }

    @Override // wf2
    public final boolean f1(dg2 dg2Var, int i) {
        return false;
    }

    @Override // wf2
    public final boolean f2(dg2 dg2Var, qh7 qh7Var) {
        if (qh7.d5(qh7Var.k) || qh7Var.s4()) {
            boolean Q = MediaController.x().Q(qh7Var);
            MediaController.x().q0(null, false);
            return Q;
        }
        if (qh7Var.U3()) {
            return MediaController.x().m0(this.a.n.t0, qh7Var, 0L, true, null, 0L);
        }
        return false;
    }

    @Override // wf2
    public final boolean h0(dg2 dg2Var, boolean z) {
        return false;
    }

    @Override // wf2
    public final g5c h2() {
        return null;
    }

    @Override // wf2
    public final void j() {
        a.t();
        boolean z = e41.a;
        a.q();
        k31.u(this.a.n.getParentActivity(), e41.g);
    }

    @Override // wf2
    public final boolean l0(dg2 dg2Var, TLRPC.Chat chat) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f3, code lost:
    
        if (r13.exists() == false) goto L51;
     */
    @Override // wf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m0(dg2 dg2Var, float f, float f2, boolean z) {
        int i;
        File file;
        yi1 yi1Var = this.a.n;
        qh7 messageObject = dg2Var.getMessageObject();
        if (qh7.n1(messageObject.k) != null) {
            yi1Var.showDialog(new jnb(yi1Var.getParentActivity(), yi1Var, qh7.n1(messageObject.k), null, null, null));
            return;
        }
        File file2 = null;
        if (qh7.X4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.m5()) || qh7.F3(messageObject.k))) {
            PhotoViewer.r0().U1(null, yi1Var, null);
            PhotoViewer.r0().m1(messageObject, null, 0L, 0L, 0L, yi1Var.G0);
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
                    mk4 fileLoader = yi1Var.getFileLoader();
                    TLRPC.Message message = messageObject.k;
                    fileLoader.getClass();
                    file2 = mk4.P(message, false, true);
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (Build.VERSION.SDK_INT >= 24) {
                    intent.setFlags(1);
                    Activity parentActivity = yi1Var.getParentActivity();
                    a.d();
                    intent.setDataAndType(FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", file2), "video/mp4");
                } else {
                    intent.setDataAndType(Uri.fromFile(file2), "video/mp4");
                }
                yi1Var.getParentActivity().startActivityForResult(intent, 500);
                return;
            } catch (Exception unused) {
                int i3 = yi1.U0;
                yi1Var.S0(messageObject);
                return;
            }
        }
        if (i2 == 4) {
            if (cn.L1(yi1Var)) {
                bq6 bq6Var = new bq6(0);
                bq6Var.O0(messageObject);
                yi1Var.presentFragment(bq6Var);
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
                    mk4 fileLoader2 = yi1Var.getFileLoader();
                    TLRPC.Message message2 = messageObject.k;
                    fileLoader2.getClass();
                    File P = mk4.P(message2, false, true);
                    if (P.exists()) {
                        file = P;
                    }
                }
                au auVar = yi1Var.y;
                if (auVar != null) {
                    if (auVar.M0() < yi1Var.y.A() - 1) {
                        yi1Var.l0 = yi1Var.y.K0();
                        en9 en9Var = (en9) yi1Var.w.N(yi1Var.l0);
                        if (en9Var != null) {
                            yi1Var.m0 = en9Var.a.getTop();
                        } else {
                            yi1Var.l0 = -1;
                        }
                    } else {
                        yi1Var.l0 = -1;
                    }
                }
                c7c r = d7c.r(file, messageObject.M0(), null, true);
                if (r != null) {
                    yi1Var.presentFragment(new y9c(r));
                    return;
                }
                yi1Var.l0 = -1;
            }
            try {
                cn.v2(messageObject, yi1Var.getParentActivity(), null, false);
            } catch (Exception unused2) {
                int i4 = yi1.U0;
                yi1Var.S0(messageObject);
            }
        }
    }

    @Override // wf2
    public final void n1(dg2 dg2Var, int i) {
        TLRPC.WebPage webPage;
        int i2;
        yi1 yi1Var = this.a.n;
        qh7 messageObject = dg2Var.getMessageObject();
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = messageObject.L1;
        if (tL_channelAdminLogEvent != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionEditMessage)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -qh7.E0(messageObject.k));
            bundle.putInt("message_id", messageObject.P1());
            wx1 wx1Var = new wx1(bundle);
            if (fh2.c0(yi1Var.f)) {
                long E0 = qh7.E0(messageObject.k);
                i2 = ((e) yi1Var).currentAccount;
                nx4.a(wx1Var, ps7.a(E0, qh7.i2(i2, messageObject.k, true, false)));
            }
            yi1Var.presentFragment(wx1Var);
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if (messageMedia == null || (webPage = messageMedia.webpage) == null || webPage.cached_page == null) {
                return;
            }
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(messageObject) == null) {
                yi1Var.createArticleViewer(false).L(messageObject, null, null, null);
                return;
            }
            return;
        }
        if (i != 5) {
            TLRPC.MessageMedia messageMedia2 = messageObject.k.media;
            if (messageMedia2 == null || messageMedia2.webpage == null) {
                return;
            }
            k31.u(yi1Var.getParentActivity(), messageObject.k.media.webpage.url);
            return;
        }
        TLRPC.User b2 = yi1Var.getMessagesController().b2(Long.valueOf(messageObject.k.media.user_id));
        TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
        String str = messageMedia3.vcard;
        String str2 = messageMedia3.first_name;
        String str3 = messageMedia3.last_name;
        try {
            File j1 = cn.j1();
            j1.mkdirs();
            File file = new File(j1, "vcard.vcf");
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
            bufferedWriter.write(str);
            bufferedWriter.close();
            yi1Var.showDialog(new mn8(yi1Var, null, b2, null, file, null, str2, str3, null));
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // wf2
    public final boolean o0(dg2 dg2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // wf2
    public final void p1(qh7 qh7Var, String str, String str2, String str3, String str4, int i, int i2) {
        yi1 yi1Var = this.a.n;
        l24.E0(yi1Var, qh7Var, yi1Var.G0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override // wf2
    public final void q1(dg2 dg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        k31.u(dg2Var.getContext(), str);
    }

    @Override // wf2
    public final boolean r0(dg2 dg2Var) {
        return false;
    }

    @Override // wf2
    public final String s(long j) {
        return null;
    }

    @Override // wf2
    public final int s0() {
        return 0;
    }

    @Override // wf2
    public final boolean s1() {
        return false;
    }

    @Override // wf2
    public final void v(dg2 dg2Var, float f, float f2) {
        yi1 yi1Var = this.a.n;
        int i = yi1.U0;
        yi1Var.U0(dg2Var, 0.0f, 0.0f);
    }

    @Override // wf2
    public final boolean w0(long j) {
        return false;
    }

    @Override // wf2
    public final boolean x1(co coVar) {
        return false;
    }

    @Override // wf2
    public final void Q0() {
    }

    @Override // wf2
    public final void a2() {
    }

    @Override // wf2
    public final void g2() {
    }

    @Override // wf2
    public final void n0() {
    }

    @Override // wf2
    public final void q() {
    }

    @Override // wf2
    public final void w1() {
    }

    @Override // wf2
    public final void B0(dg2 dg2Var) {
    }

    @Override // wf2
    public final void D1(dg2 dg2Var) {
    }

    @Override // wf2
    public final void E(dg2 dg2Var) {
    }

    @Override // wf2
    public final void F1(dg2 dg2Var) {
    }

    @Override // wf2
    public final void K0(dg2 dg2Var) {
    }

    @Override // wf2
    public final void M1(dg2 dg2Var) {
    }

    @Override // wf2
    public final void O(dg2 dg2Var) {
    }

    @Override // wf2
    public final void O0(dg2 dg2Var) {
    }

    @Override // wf2
    public final void Q(dg2 dg2Var) {
    }

    @Override // wf2
    public final void R0(dg2 dg2Var) {
    }

    @Override // wf2
    public final void S(qh7 qh7Var) {
    }

    @Override // wf2
    public final void U0(dg2 dg2Var) {
    }

    @Override // wf2
    public final void V(int i) {
    }

    @Override // wf2
    public final void b0(qh7 qh7Var) {
    }

    @Override // wf2
    public final void b2(dg2 dg2Var) {
    }

    @Override // wf2
    public final void c0(String str) {
    }

    @Override // wf2
    public final void c1(dg2 dg2Var) {
    }

    @Override // wf2
    public final void f0(dg2 dg2Var) {
    }

    @Override // wf2
    public final void i1(nh7 nh7Var) {
    }

    @Override // wf2
    public final void i2(dg2 dg2Var) {
    }

    @Override // wf2
    public final void k(dg2 dg2Var) {
    }

    @Override // wf2
    public final void r1(dg2 dg2Var) {
    }

    @Override // wf2
    public final void z(dg2 dg2Var) {
    }

    @Override // wf2
    public final void H1(String str, String str2) {
    }

    @Override // wf2
    public final void K1(dg2 dg2Var, mj8 mj8Var) {
    }

    @Override // wf2
    public final void S1(dg2 dg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // wf2
    public final void T(dg2 dg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // wf2
    public final void d0(dg2 dg2Var, int i) {
    }

    @Override // wf2
    public final void g1(dg2 dg2Var, boolean z) {
    }

    @Override // wf2
    public final void i0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // wf2
    public final void q0(dg2 dg2Var, long j) {
    }

    @Override // wf2
    public final void t1(dg2 dg2Var, gt0 gt0Var) {
    }

    @Override // wf2
    public final void z0(dg2 dg2Var, boolean z) {
    }

    @Override // wf2
    public final void B1(dg2 dg2Var, TLObject tLObject, boolean z) {
    }

    @Override // wf2
    public final void D(dg2 dg2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // wf2
    public final void L0(dg2 dg2Var, float f, float f2) {
    }

    @Override // wf2
    public final void b1(dg2 dg2Var, float f, float f2) {
    }

    @Override // wf2
    public final void d2(dg2 dg2Var, boolean z, boolean z2) {
    }

    @Override // wf2
    public final void k0(dg2 dg2Var, int i, int i2) {
    }

    @Override // wf2
    public final void o1(dg2 dg2Var, boolean z, boolean z2) {
    }

    @Override // wf2
    public final void o(dg2 dg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // wf2
    public final void y(dg2 dg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // wf2
    public final void S0(dg2 dg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // wf2
    public final void Y0(dg2 dg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }
}
