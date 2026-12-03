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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class qg1 implements gd2 {
    public final /* synthetic */ vg1 a;

    public qg1(vg1 vg1Var) {
        this.a = vg1Var;
    }

    @Override // gd2
    public final boolean A1(pm pmVar) {
        return false;
    }

    @Override // gd2
    public final boolean E(md2 md2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // gd2
    public final boolean G0(md2 md2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // gd2
    public final void H(md2 md2Var, int i, float f, float f2, boolean z) {
        u87 u87Var = md2Var.getMessageObject().C;
        long B0 = u87.B0(u87Var.k);
        yg1 yg1Var = this.a.n;
        if (B0 == (-yg1Var.f.id)) {
            for (int i2 = 0; i2 < yg1Var.q0.size(); i2++) {
                u87 u87Var2 = (u87) yg1Var.q0.get(i2);
                if (u87Var2 != null && u87Var2.U != 1 && u87Var2.M1() == u87Var.M1()) {
                    yg1Var.c1(u87Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", yg1Var.f.id);
        bundle.putInt("message_id", u87Var.M1());
        yg1Var.presentFragment(new cw1(bundle));
    }

    @Override // gd2
    public final void I0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        u87 messageObject = md2Var.getMessageObject();
        yg1 yg1Var = this.a.n;
        if (yg1Var.r0.contains(Long.valueOf(messageObject.T))) {
            yg1Var.r0.remove(Long.valueOf(messageObject.T));
        } else {
            yg1Var.r0.add(Long.valueOf(messageObject.T));
        }
        yg1Var.a1(true);
        yg1Var.O0();
        yg1Var.F.f();
    }

    @Override // gd2
    public final ij8 J1() {
        return null;
    }

    @Override // gd2
    public final boolean K() {
        return false;
    }

    @Override // gd2
    public final void L(md2 md2Var, CharacterStyle characterStyle, boolean z) {
        TLRPC.WebPage webPage;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        yg1 yg1Var = this.a.n;
        if (characterStyle != null) {
            u87 messageObject = md2Var.getMessageObject();
            if (characterStyle instanceof fec) {
                ((fec) characterStyle).a();
                if (pl.E3()) {
                    Toast.makeText(yg1Var.getParentActivity(), qf6.M0(2131743830, null), 0).show();
                    return;
                }
                return;
            }
            if (characterStyle instanceof jec) {
                Long A = Utilities.A(((jec) characterStyle).getURL());
                long longValue = A.longValue();
                if (longValue > 0) {
                    i4 = ((e) yg1Var).currentAccount;
                    TLRPC.User X1 = ah7.s1(i4).X1(A);
                    if (X1 != null) {
                        i5 = ((e) yg1Var).currentAccount;
                        ah7.s1(i5).J3(X1, null, yg1Var, 0);
                        return;
                    }
                    return;
                }
                i2 = ((e) yg1Var).currentAccount;
                TLRPC.Chat M0 = ah7.s1(i2).M0(Long.valueOf(-longValue));
                if (M0 != null) {
                    i3 = ((e) yg1Var).currentAccount;
                    ah7.s1(i3).J3(null, M0, yg1Var, 0);
                    return;
                }
                return;
            }
            if (characterStyle instanceof gec) {
                String url = ((gec) characterStyle).getURL();
                if (url.startsWith("@")) {
                    i = ((e) yg1Var).currentAccount;
                    ah7.s1(i).I3(url.substring(1), yg1Var, 0, null);
                    return;
                } else {
                    if (url.startsWith("#")) {
                        sl3 sl3Var = new sl3(null);
                        sl3Var.p2 = url;
                        yg1Var.presentFragment(sl3Var);
                        return;
                    }
                    return;
                }
            }
            String url2 = ((URLSpan) characterStyle).getURL();
            if (z) {
                ly0 i6 = op8.i(yg1Var.getParentActivity(), false, 1, null);
                i6.O = url2;
                i6.P = false;
                CharSequence[] charSequenceArr = {qf6.M0(2131747531, null), qf6.M0(2131751724, null)};
                wh whVar = new wh((Object) this, (Object) url2, (byte) 2);
                i6.L = charSequenceArr;
                i6.K = whVar;
                yg1Var.showDialog(i6);
                return;
            }
            if (characterStyle instanceof iec) {
                String url3 = ((iec) characterStyle).getURL();
                if (l11.h(url3)) {
                    l11.q(yg1Var.getParentActivity(), url3, true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yg1Var.getParentActivity());
                String M02 = qf6.M0(2131747493, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M02;
                qdVar.U = qf6.a0(null, null, 2131747496, url3);
                alertDialog$Builder.j(qf6.M0(2131747531, null), new g11((Object) yg1Var, (Object) url3, (byte) 6));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                yg1Var.showDialog(qdVar);
                return;
            }
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                String lowerCase = url2.toLowerCase();
                String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                if ((l11.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(messageObject) == null) {
                        yg1Var.createArticleViewer(false).L(messageObject, null, null, null);
                        return;
                    }
                    return;
                }
            }
            l11.q(yg1Var.getParentActivity(), url2, true);
        }
    }

    @Override // gd2
    public final boolean L1(long j) {
        return false;
    }

    @Override // gd2
    public final boolean M() {
        return false;
    }

    @Override // gd2
    public final String M0(md2 md2Var) {
        return null;
    }

    @Override // gd2
    public final int N() {
        return 0;
    }

    @Override // gd2
    public final int P(md2 md2Var) {
        return 0;
    }

    @Override // gd2
    public final boolean P0(md2 md2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // gd2
    public final boolean R1(u87 u87Var) {
        return true;
    }

    @Override // gd2
    public final lw1 S() {
        return null;
    }

    @Override // gd2
    public final void T1(md2 md2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        int i2;
        yg1 yg1Var = this.a.n;
        if (chat == null || chat == yg1Var.f) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        if (i != 0) {
            bundle.putInt("message_id", i);
        }
        i2 = ((e) yg1Var).currentAccount;
        if (ah7.s1(i2).C(bundle, yg1Var, null, null)) {
            yg1Var.presentFragment(new cw1(bundle), true);
        }
    }

    @Override // gd2
    public final boolean V1(md2 md2Var, TLRPC.User user) {
        int i;
        int i2;
        wc0 b;
        yg1 yg1Var = this.a.n;
        if (user != null) {
            long j = user.id;
            i = ((e) yg1Var).currentAccount;
            if (j != ygc.h(i).e()) {
                cd0[] cd0VarArr = {cd0.d, cd0.h};
                TLRPC.UserFull Y1 = yg1Var.getMessagesController().Y1(user.id);
                if (Y1 != null) {
                    b = wc0.c(user, Y1, cd0VarArr);
                } else {
                    i2 = ((e) yg1Var).classGuid;
                    b = wc0.b(user, i2, cd0VarArr);
                }
                if (qk4.i(b)) {
                    qk4.t().J((ViewGroup) yg1Var.fragmentView, yg1Var.getResourceProvider(), b, new g11(this, md2Var, user));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // gd2
    public final void W(md2 md2Var, TLRPC.User user, float f, float f2) {
        int i;
        if (user != null) {
            long j = user.id;
            i = ((e) this.a.n).currentAccount;
            if (j != ygc.h(i).e()) {
                a(user);
            }
        }
    }

    @Override // gd2
    public final boolean W1(md2 md2Var) {
        return false;
    }

    @Override // gd2
    public final boolean Z() {
        return false;
    }

    @Override // gd2
    public final void Z0(md2 md2Var) {
        vg1 vg1Var = this.a;
        yg1 yg1Var = vg1Var.n;
        if (yg1Var.getParentActivity() == null) {
            return;
        }
        yg1Var.showDialog(zja.B0(vg1Var.c, md2Var.getMessageObject(), null, oe2.T(yg1Var.f) && !yg1Var.f.megagroup, null));
    }

    public final void a(TLRPC.User user) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        yg1 yg1Var = this.a.n;
        long j = user.id;
        int i = yg1.R0;
        yg1Var.J0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.y3(0);
        yg1Var.presentFragment(profileActivity);
    }

    @Override // gd2
    public final CharacterStyle a0(md2 md2Var) {
        return null;
    }

    @Override // gd2
    public final void a2(md2 md2Var, float f, float f2) {
        yg1 yg1Var = this.a.n;
        int i = yg1.R0;
        yg1Var.M0(md2Var, 0.0f, 0.0f);
    }

    @Override // gd2
    public final boolean b() {
        return true;
    }

    @Override // gd2
    public final boolean c0() {
        return true;
    }

    @Override // gd2
    public final boolean g() {
        return true;
    }

    @Override // gd2
    public final void h() {
        a.t();
        boolean z = e21.a;
        a.q();
        l11.u(this.a.n.getParentActivity(), e21.g);
    }

    @Override // gd2
    public final boolean i1() {
        return false;
    }

    @Override // gd2
    public final boolean i2(int i) {
        return false;
    }

    @Override // gd2
    public final /* synthetic */ boolean j1(u87 u87Var) {
        return dq1.a(u87Var);
    }

    @Override // gd2
    public final boolean j2(md2 md2Var, u87 u87Var) {
        if (u87.R4(u87Var.k) || u87Var.h4()) {
            boolean V = MediaController.z().V(u87Var);
            MediaController.z().u0(null, false);
            return V;
        }
        if (u87Var.J3()) {
            return MediaController.z().q0(this.a.n.q0, u87Var, 0L, true, null, 0L);
        }
        return false;
    }

    @Override // gd2
    public final boolean k0(md2 md2Var, boolean z) {
        return false;
    }

    @Override // gd2
    public final boolean k1(md2 md2Var, int i) {
        return false;
    }

    @Override // gd2
    public final asb l2() {
        return null;
    }

    @Override // gd2
    public final boolean o0(md2 md2Var, TLRPC.Chat chat) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f3, code lost:
    
        if (r13.exists() == false) goto L51;
     */
    @Override // gd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q0(md2 md2Var, float f, float f2, boolean z) {
        int i;
        File file;
        yg1 yg1Var = this.a.n;
        u87 messageObject = md2Var.getMessageObject();
        if (u87.k1(messageObject.k) != null) {
            yg1Var.showDialog(new nab(yg1Var.getParentActivity(), yg1Var, u87.k1(messageObject.k), null, null, null));
            return;
        }
        File file2 = null;
        if (u87.L4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.a5()) || u87.u3(messageObject.k))) {
            PhotoViewer.r0().T1(null, yg1Var, null);
            PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, yg1Var.D0);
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
                    qe4 fileLoader = yg1Var.getFileLoader();
                    TLRPC.Message message = messageObject.k;
                    fileLoader.getClass();
                    file2 = qe4.O(message, false, true);
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (Build.VERSION.SDK_INT >= 24) {
                    intent.setFlags(1);
                    Activity parentActivity = yg1Var.getParentActivity();
                    a.d();
                    intent.setDataAndType(FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", file2), "video/mp4");
                } else {
                    intent.setDataAndType(Uri.fromFile(file2), "video/mp4");
                }
                yg1Var.getParentActivity().startActivityForResult(intent, 500);
                return;
            } catch (Exception unused) {
                int i3 = yg1.R0;
                yg1Var.K0(messageObject);
                return;
            }
        }
        if (i2 == 4) {
            if (pl.J1(yg1Var)) {
                wg6 wg6Var = new wg6(0);
                wg6Var.G0(messageObject);
                yg1Var.presentFragment(wg6Var);
                return;
            }
            return;
        }
        if (i2 == 9 || i2 == 0) {
            if (messageObject.J0().toLowerCase().endsWith("attheme")) {
                String str2 = messageObject.k.attachPath;
                if (str2 != null && str2.length() != 0) {
                    file = new File(messageObject.k.attachPath);
                }
                file = null;
                if (file == null) {
                    qe4 fileLoader2 = yg1Var.getFileLoader();
                    TLRPC.Message message2 = messageObject.k;
                    fileLoader2.getClass();
                    File O = qe4.O(message2, false, true);
                    if (O.exists()) {
                        file = O;
                    }
                }
                ms msVar = yg1Var.y;
                if (msVar != null) {
                    if (msVar.M0() < yg1Var.y.A() - 1) {
                        yg1Var.i0 = yg1Var.y.K0();
                        wb9 wb9Var = (wb9) yg1Var.w.L(yg1Var.i0);
                        if (wb9Var != null) {
                            yg1Var.j0 = wb9Var.a.getTop();
                        } else {
                            yg1Var.i0 = -1;
                        }
                    } else {
                        yg1Var.i0 = -1;
                    }
                }
                vtb u = wtb.u(file, messageObject.J0(), null, true);
                if (u != null) {
                    yg1Var.presentFragment(new mwb(u));
                    return;
                }
                yg1Var.i0 = -1;
            }
            try {
                pl.t2(messageObject, yg1Var.getParentActivity(), null, false);
            } catch (Exception unused2) {
                int i4 = yg1.R0;
                yg1Var.K0(messageObject);
            }
        }
    }

    @Override // gd2
    public final void q1(md2 md2Var, int i) {
        TLRPC.WebPage webPage;
        int i2;
        yg1 yg1Var = this.a.n;
        u87 messageObject = md2Var.getMessageObject();
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = messageObject.L1;
        if (tL_channelAdminLogEvent != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionEditMessage)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -u87.B0(messageObject.k));
            bundle.putInt("message_id", messageObject.M1());
            cw1 cw1Var = new cw1(bundle);
            if (oe2.c0(yg1Var.f)) {
                long B0 = u87.B0(messageObject.k);
                i2 = ((e) yg1Var).currentAccount;
                lr4.a(cw1Var, oj7.a(B0, u87.c2(i2, messageObject.k, true, false)));
            }
            yg1Var.presentFragment(cw1Var);
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if (messageMedia == null || (webPage = messageMedia.webpage) == null || webPage.cached_page == null) {
                return;
            }
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(messageObject) == null) {
                yg1Var.createArticleViewer(false).L(messageObject, null, null, null);
                return;
            }
            return;
        }
        if (i != 5) {
            TLRPC.MessageMedia messageMedia2 = messageObject.k.media;
            if (messageMedia2 == null || messageMedia2.webpage == null) {
                return;
            }
            l11.u(yg1Var.getParentActivity(), messageObject.k.media.webpage.url);
            return;
        }
        TLRPC.User X1 = yg1Var.getMessagesController().X1(Long.valueOf(messageObject.k.media.user_id));
        TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
        String str = messageMedia3.vcard;
        String str2 = messageMedia3.first_name;
        String str3 = messageMedia3.last_name;
        try {
            File h1 = pl.h1();
            h1.mkdirs();
            File file = new File(h1, "vcard.vcf");
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
            bufferedWriter.write(str);
            bufferedWriter.close();
            yg1Var.showDialog(new rc8(yg1Var, null, X1, null, file, null, str2, str3, null));
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // gd2
    public final boolean s0(md2 md2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // gd2
    public final void t1(u87 u87Var, String str, String str2, String str3, String str4, int i, int i2) {
        yg1 yg1Var = this.a.n;
        mx3.D0(yg1Var, u87Var, yg1Var.D0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override // gd2
    public final String u(long j) {
        return null;
    }

    @Override // gd2
    public final void u1(md2 md2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l11.u(md2Var.getContext(), str);
    }

    @Override // gd2
    public final void v(md2 md2Var, float f, float f2) {
        yg1 yg1Var = this.a.n;
        int i = yg1.R0;
        yg1Var.M0(md2Var, 0.0f, 0.0f);
    }

    @Override // gd2
    public final boolean w0(md2 md2Var) {
        return false;
    }

    @Override // gd2
    public final boolean w1() {
        return false;
    }

    @Override // gd2
    public final boolean y0(long j) {
        return false;
    }

    @Override // gd2
    public final void A(md2 md2Var) {
    }

    @Override // gd2
    public final void C0(md2 md2Var) {
    }

    @Override // gd2
    public final void G(md2 md2Var) {
    }

    @Override // gd2
    public final void G1(md2 md2Var) {
    }

    @Override // gd2
    public final void I1(md2 md2Var) {
    }

    @Override // gd2
    public final void J0(md2 md2Var) {
    }

    @Override // gd2
    public final void N0(md2 md2Var) {
    }

    @Override // gd2
    public final void N1(md2 md2Var) {
    }

    @Override // gd2
    public final void O(md2 md2Var) {
    }

    @Override // gd2
    public final void Q(md2 md2Var) {
    }

    @Override // gd2
    public final void Q0() {
    }

    @Override // gd2
    public final void T(u87 u87Var) {
    }

    @Override // gd2
    public final void T0(md2 md2Var) {
    }

    @Override // gd2
    public final void X0(md2 md2Var) {
    }

    @Override // gd2
    public final void Y(int i) {
    }

    @Override // gd2
    public final void d() {
    }

    @Override // gd2
    public final void d0(u87 u87Var) {
    }

    @Override // gd2
    public final void d2() {
    }

    @Override // gd2
    public final void e2(md2 md2Var) {
    }

    @Override // gd2
    public final void g0(String str) {
    }

    @Override // gd2
    public final void h1(md2 md2Var) {
    }

    @Override // gd2
    public final void j0(md2 md2Var) {
    }

    @Override // gd2
    public final void k2() {
    }

    @Override // gd2
    public final void l(md2 md2Var) {
    }

    @Override // gd2
    public final void m2(md2 md2Var) {
    }

    @Override // gd2
    public final void n1(r87 r87Var) {
    }

    @Override // gd2
    public final void r() {
    }

    @Override // gd2
    public final void r0() {
    }

    @Override // gd2
    public final void v1(md2 md2Var) {
    }

    @Override // gd2
    public final void z1() {
    }

    @Override // gd2
    public final void A0(md2 md2Var, boolean z) {
    }

    @Override // gd2
    public final void K1(String str, String str2) {
    }

    @Override // gd2
    public final void M1(md2 md2Var, r88 r88Var) {
    }

    @Override // gd2
    public final void U(md2 md2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // gd2
    public final void U1(md2 md2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // gd2
    public final void h0(md2 md2Var, int i) {
    }

    @Override // gd2
    public final void l0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // gd2
    public final void l1(md2 md2Var, boolean z) {
    }

    @Override // gd2
    public final void u0(md2 md2Var, long j) {
    }

    @Override // gd2
    public final void y1(md2 md2Var, gr0 gr0Var) {
    }

    @Override // gd2
    public final void F(md2 md2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // gd2
    public final void F1(md2 md2Var, TLObject tLObject, boolean z) {
    }

    @Override // gd2
    public final void K0(md2 md2Var, float f, float f2) {
    }

    @Override // gd2
    public final void f1(md2 md2Var, float f, float f2) {
    }

    @Override // gd2
    public final void h2(md2 md2Var, boolean z, boolean z2) {
    }

    @Override // gd2
    public final void n0(md2 md2Var, int i, int i2) {
    }

    @Override // gd2
    public final void r1(md2 md2Var, boolean z, boolean z2) {
    }

    @Override // gd2
    public final void p(md2 md2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // gd2
    public final void z(md2 md2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // gd2
    public final void U0(md2 md2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // gd2
    public final void b1(md2 md2Var, ArrayList arrayList, int i, int i2, int i3) {
    }
}
