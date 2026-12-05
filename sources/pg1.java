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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pg1 implements fd2 {
    public final /* synthetic */ ug1 a;

    public pg1(ug1 ug1Var) {
        this.a = ug1Var;
    }

    @Override // fd2
    public final boolean B1(pm pmVar) {
        return false;
    }

    @Override // fd2
    public final boolean E(ld2 ld2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // fd2
    public final void H(ld2 ld2Var, int i, float f, float f2, boolean z) {
        e97 e97Var = ld2Var.getMessageObject().C;
        long B0 = e97.B0(e97Var.k);
        xg1 xg1Var = this.a.n;
        if (B0 == (-xg1Var.f.id)) {
            for (int i2 = 0; i2 < xg1Var.q0.size(); i2++) {
                e97 e97Var2 = (e97) xg1Var.q0.get(i2);
                if (e97Var2 != null && e97Var2.U != 1 && e97Var2.M1() == e97Var.M1()) {
                    xg1Var.c1(e97Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", xg1Var.f.id);
        bundle.putInt("message_id", e97Var.M1());
        xg1Var.presentFragment(new bw1(bundle));
    }

    @Override // fd2
    public final boolean H0(ld2 ld2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // fd2
    public final void J0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        e97 messageObject = ld2Var.getMessageObject();
        xg1 xg1Var = this.a.n;
        if (xg1Var.r0.contains(Long.valueOf(messageObject.T))) {
            xg1Var.r0.remove(Long.valueOf(messageObject.T));
        } else {
            xg1Var.r0.add(Long.valueOf(messageObject.T));
        }
        xg1Var.a1(true);
        xg1Var.O0();
        xg1Var.F.f();
    }

    @Override // fd2
    public final boolean K() {
        return false;
    }

    @Override // fd2
    public final qk8 K1() {
        return null;
    }

    @Override // fd2
    public final void M(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
        TLRPC.WebPage webPage;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        xg1 xg1Var = this.a.n;
        if (characterStyle != null) {
            e97 messageObject = ld2Var.getMessageObject();
            if (characterStyle instanceof ufc) {
                ((ufc) characterStyle).a();
                if (pl.E3()) {
                    Toast.makeText(xg1Var.getParentActivity(), ag6.M0(2131743788, null), 0).show();
                    return;
                }
                return;
            }
            if (characterStyle instanceof yfc) {
                Long A = Utilities.A(((yfc) characterStyle).getURL());
                long longValue = A.longValue();
                if (longValue > 0) {
                    i4 = ((e) xg1Var).currentAccount;
                    TLRPC.User X1 = kh7.s1(i4).X1(A);
                    if (X1 != null) {
                        i5 = ((e) xg1Var).currentAccount;
                        kh7.s1(i5).J3(X1, null, xg1Var, 0);
                        return;
                    }
                    return;
                }
                i2 = ((e) xg1Var).currentAccount;
                TLRPC.Chat M0 = kh7.s1(i2).M0(Long.valueOf(-longValue));
                if (M0 != null) {
                    i3 = ((e) xg1Var).currentAccount;
                    kh7.s1(i3).J3(null, M0, xg1Var, 0);
                    return;
                }
                return;
            }
            if (characterStyle instanceof vfc) {
                String url = ((vfc) characterStyle).getURL();
                if (url.startsWith("@")) {
                    i = ((e) xg1Var).currentAccount;
                    kh7.s1(i).I3(url.substring(1), xg1Var, 0, null);
                    return;
                } else {
                    if (url.startsWith("#")) {
                        rl3 rl3Var = new rl3(null);
                        rl3Var.p2 = url;
                        xg1Var.presentFragment(rl3Var);
                        return;
                    }
                    return;
                }
            }
            String url2 = ((URLSpan) characterStyle).getURL();
            if (z) {
                ly0 i6 = xq8.i(xg1Var.getParentActivity(), false, 1, null);
                i6.O = url2;
                i6.P = false;
                CharSequence[] charSequenceArr = {ag6.M0(2131747491, null), ag6.M0(2131751724, null)};
                wh whVar = new wh((Object) this, (Object) url2, (byte) 2);
                i6.L = charSequenceArr;
                i6.K = whVar;
                xg1Var.showDialog(i6);
                return;
            }
            if (characterStyle instanceof xfc) {
                String url3 = ((xfc) characterStyle).getURL();
                if (l11.h(url3)) {
                    l11.q(xg1Var.getParentActivity(), url3, true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xg1Var.getParentActivity());
                String M02 = ag6.M0(2131747453, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M02;
                qdVar.U = ag6.a0(null, null, 2131747456, url3);
                alertDialog$Builder.j(ag6.M0(2131747491, null), new g11((Object) xg1Var, (Object) url3, (byte) 6));
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                xg1Var.showDialog(qdVar);
                return;
            }
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                String lowerCase = url2.toLowerCase();
                String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                if ((l11.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(messageObject) == null) {
                        xg1Var.createArticleViewer(false).L(messageObject, null, null, null);
                        return;
                    }
                    return;
                }
            }
            l11.q(xg1Var.getParentActivity(), url2, true);
        }
    }

    @Override // fd2
    public final boolean M1(long j) {
        return false;
    }

    @Override // fd2
    public final boolean N() {
        return false;
    }

    @Override // fd2
    public final String N0(ld2 ld2Var) {
        return null;
    }

    @Override // fd2
    public final int O() {
        return 0;
    }

    @Override // fd2
    public final int Q(ld2 ld2Var) {
        return 0;
    }

    @Override // fd2
    public final boolean Q0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // fd2
    public final kw1 S() {
        return null;
    }

    @Override // fd2
    public final boolean S1(e97 e97Var) {
        return true;
    }

    @Override // fd2
    public final void U1(ld2 ld2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        int i2;
        xg1 xg1Var = this.a.n;
        if (chat == null || chat == xg1Var.f) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        if (i != 0) {
            bundle.putInt("message_id", i);
        }
        i2 = ((e) xg1Var).currentAccount;
        if (kh7.s1(i2).C(bundle, xg1Var, null, null)) {
            xg1Var.presentFragment(new bw1(bundle), true);
        }
    }

    @Override // fd2
    public final void W(ld2 ld2Var, TLRPC.User user, float f, float f2) {
        int i;
        if (user != null) {
            long j = user.id;
            i = ((e) this.a.n).currentAccount;
            if (j != nic.h(i).e()) {
                a(user);
            }
        }
    }

    @Override // fd2
    public final boolean W1(ld2 ld2Var, TLRPC.User user) {
        int i;
        int i2;
        wc0 b;
        xg1 xg1Var = this.a.n;
        if (user != null) {
            long j = user.id;
            i = ((e) xg1Var).currentAccount;
            if (j != nic.h(i).e()) {
                cd0[] cd0VarArr = {cd0.d, cd0.h};
                TLRPC.UserFull Y1 = xg1Var.getMessagesController().Y1(user.id);
                if (Y1 != null) {
                    b = wc0.c(user, Y1, cd0VarArr);
                } else {
                    i2 = ((e) xg1Var).classGuid;
                    b = wc0.b(user, i2, cd0VarArr);
                }
                if (bl4.i(b)) {
                    bl4.t().J((ViewGroup) xg1Var.fragmentView, xg1Var.getResourceProvider(), b, new g11(this, ld2Var, user));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // fd2
    public final boolean X1(ld2 ld2Var) {
        return false;
    }

    @Override // fd2
    public final boolean Z() {
        return false;
    }

    @Override // fd2
    public final void Z0(ld2 ld2Var) {
        ug1 ug1Var = this.a;
        xg1 xg1Var = ug1Var.n;
        if (xg1Var.getParentActivity() == null) {
            return;
        }
        xg1Var.showDialog(fla.B0(ug1Var.c, ld2Var.getMessageObject(), null, ne2.T(xg1Var.f) && !xg1Var.f.megagroup, null));
    }

    public final void a(TLRPC.User user) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        xg1 xg1Var = this.a.n;
        long j = user.id;
        int i = xg1.R0;
        xg1Var.J0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.y3(0);
        xg1Var.presentFragment(profileActivity);
    }

    @Override // fd2
    public final CharacterStyle a0(ld2 ld2Var) {
        return null;
    }

    @Override // fd2
    public final boolean b() {
        return true;
    }

    @Override // fd2
    public final void b2(ld2 ld2Var, float f, float f2) {
        xg1 xg1Var = this.a.n;
        int i = xg1.R0;
        xg1Var.M0(ld2Var, 0.0f, 0.0f);
    }

    @Override // fd2
    public final boolean c0() {
        return true;
    }

    @Override // fd2
    public final boolean g() {
        return true;
    }

    @Override // fd2
    public final void h() {
        a.t();
        boolean z = e21.a;
        a.q();
        l11.u(this.a.n.getParentActivity(), e21.g);
    }

    @Override // fd2
    public final boolean j1() {
        return false;
    }

    @Override // fd2
    public final boolean k0(ld2 ld2Var, boolean z) {
        return false;
    }

    @Override // fd2
    public final /* synthetic */ boolean k1(e97 e97Var) {
        return cq1.a(e97Var);
    }

    @Override // fd2
    public final boolean k2(int i) {
        return false;
    }

    @Override // fd2
    public final boolean l1(ld2 ld2Var, int i) {
        return false;
    }

    @Override // fd2
    public final boolean l2(ld2 ld2Var, e97 e97Var) {
        if (e97.R4(e97Var.k) || e97Var.h4()) {
            boolean V = MediaController.z().V(e97Var);
            MediaController.z().u0(null, false);
            return V;
        }
        if (e97Var.J3()) {
            return MediaController.z().q0(this.a.n.q0, e97Var, 0L, true, null, 0L);
        }
        return false;
    }

    @Override // fd2
    public final ntb n2() {
        return null;
    }

    @Override // fd2
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f3, code lost:
    
        if (r13.exists() == false) goto L51;
     */
    @Override // fd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q0(ld2 ld2Var, float f, float f2, boolean z) {
        int i;
        File file;
        xg1 xg1Var = this.a.n;
        e97 messageObject = ld2Var.getMessageObject();
        if (e97.k1(messageObject.k) != null) {
            xg1Var.showDialog(new zbb(xg1Var.getParentActivity(), xg1Var, e97.k1(messageObject.k), null, null, null));
            return;
        }
        File file2 = null;
        if (e97.L4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.a5()) || e97.u3(messageObject.k))) {
            PhotoViewer.r0().T1(null, xg1Var, null);
            PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, xg1Var.D0);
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
                    ze4 fileLoader = xg1Var.getFileLoader();
                    TLRPC.Message message = messageObject.k;
                    fileLoader.getClass();
                    file2 = ze4.O(message, false, true);
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (Build.VERSION.SDK_INT >= 24) {
                    intent.setFlags(1);
                    Activity parentActivity = xg1Var.getParentActivity();
                    a.d();
                    intent.setDataAndType(FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", file2), "video/mp4");
                } else {
                    intent.setDataAndType(Uri.fromFile(file2), "video/mp4");
                }
                xg1Var.getParentActivity().startActivityForResult(intent, 500);
                return;
            } catch (Exception unused) {
                int i3 = xg1.R0;
                xg1Var.K0(messageObject);
                return;
            }
        }
        if (i2 == 4) {
            if (pl.J1(xg1Var)) {
                gh6 gh6Var = new gh6(0);
                gh6Var.G0(messageObject);
                xg1Var.presentFragment(gh6Var);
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
                    ze4 fileLoader2 = xg1Var.getFileLoader();
                    TLRPC.Message message2 = messageObject.k;
                    fileLoader2.getClass();
                    File O = ze4.O(message2, false, true);
                    if (O.exists()) {
                        file = O;
                    }
                }
                ms msVar = xg1Var.y;
                if (msVar != null) {
                    if (msVar.M0() < xg1Var.y.A() - 1) {
                        xg1Var.i0 = xg1Var.y.K0();
                        dd9 dd9Var = (dd9) xg1Var.w.L(xg1Var.i0);
                        if (dd9Var != null) {
                            xg1Var.j0 = dd9Var.a.getTop();
                        } else {
                            xg1Var.i0 = -1;
                        }
                    } else {
                        xg1Var.i0 = -1;
                    }
                }
                kvb u = lvb.u(file, messageObject.J0(), null, true);
                if (u != null) {
                    xg1Var.presentFragment(new cyb(u));
                    return;
                }
                xg1Var.i0 = -1;
            }
            try {
                pl.t2(messageObject, xg1Var.getParentActivity(), null, false);
            } catch (Exception unused2) {
                int i4 = xg1.R0;
                xg1Var.K0(messageObject);
            }
        }
    }

    @Override // fd2
    public final void r1(ld2 ld2Var, int i) {
        TLRPC.WebPage webPage;
        int i2;
        xg1 xg1Var = this.a.n;
        e97 messageObject = ld2Var.getMessageObject();
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = messageObject.L1;
        if (tL_channelAdminLogEvent != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionEditMessage)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -e97.B0(messageObject.k));
            bundle.putInt("message_id", messageObject.M1());
            bw1 bw1Var = new bw1(bundle);
            if (ne2.c0(xg1Var.f)) {
                long B0 = e97.B0(messageObject.k);
                i2 = ((e) xg1Var).currentAccount;
                tr4.a(bw1Var, zj7.a(B0, e97.c2(i2, messageObject.k, true, false)));
            }
            xg1Var.presentFragment(bw1Var);
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if (messageMedia == null || (webPage = messageMedia.webpage) == null || webPage.cached_page == null) {
                return;
            }
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(messageObject) == null) {
                xg1Var.createArticleViewer(false).L(messageObject, null, null, null);
                return;
            }
            return;
        }
        if (i != 5) {
            TLRPC.MessageMedia messageMedia2 = messageObject.k.media;
            if (messageMedia2 == null || messageMedia2.webpage == null) {
                return;
            }
            l11.u(xg1Var.getParentActivity(), messageObject.k.media.webpage.url);
            return;
        }
        TLRPC.User X1 = xg1Var.getMessagesController().X1(Long.valueOf(messageObject.k.media.user_id));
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
            xg1Var.showDialog(new zd8(xg1Var, null, X1, null, file, null, str2, str3, null));
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // fd2
    public final boolean s0(ld2 ld2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // fd2
    public final String t(long j) {
        return null;
    }

    @Override // fd2
    public final void u(ld2 ld2Var, float f, float f2) {
        xg1 xg1Var = this.a.n;
        int i = xg1.R0;
        xg1Var.M0(ld2Var, 0.0f, 0.0f);
    }

    @Override // fd2
    public final void u1(e97 e97Var, String str, String str2, String str3, String str4, int i, int i2) {
        xg1 xg1Var = this.a.n;
        nx3.D0(xg1Var, e97Var, xg1Var.D0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override // fd2
    public final boolean v0(ld2 ld2Var) {
        return false;
    }

    @Override // fd2
    public final void v1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l11.u(ld2Var.getContext(), str);
    }

    @Override // fd2
    public final boolean x1() {
        return false;
    }

    @Override // fd2
    public final boolean y0(long j) {
        return false;
    }

    @Override // fd2
    public final void A(ld2 ld2Var) {
    }

    @Override // fd2
    public final void A1() {
    }

    @Override // fd2
    public final void D0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void G(ld2 ld2Var) {
    }

    @Override // fd2
    public final void H1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void J1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void K0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void O0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void O1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void P(ld2 ld2Var) {
    }

    @Override // fd2
    public final void R(ld2 ld2Var) {
    }

    @Override // fd2
    public final void R0() {
    }

    @Override // fd2
    public final void T(e97 e97Var) {
    }

    @Override // fd2
    public final void T0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void X0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void Y(int i) {
    }

    @Override // fd2
    public final void d() {
    }

    @Override // fd2
    public final void d0(e97 e97Var) {
    }

    @Override // fd2
    public final void e2() {
    }

    @Override // fd2
    public final void g0(String str) {
    }

    @Override // fd2
    public final void g2(ld2 ld2Var) {
    }

    @Override // fd2
    public final void i1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void j0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void l(ld2 ld2Var) {
    }

    @Override // fd2
    public final void m2() {
    }

    @Override // fd2
    public final void o1(b97 b97Var) {
    }

    @Override // fd2
    public final void o2(ld2 ld2Var) {
    }

    @Override // fd2
    public final void r() {
    }

    @Override // fd2
    public final void r0() {
    }

    @Override // fd2
    public final void w1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void B0(ld2 ld2Var, boolean z) {
    }

    @Override // fd2
    public final void L1(String str, String str2) {
    }

    @Override // fd2
    public final void N1(ld2 ld2Var, z98 z98Var) {
    }

    @Override // fd2
    public final void U(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // fd2
    public final void V1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // fd2
    public final void h0(ld2 ld2Var, int i) {
    }

    @Override // fd2
    public final void l0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // fd2
    public final void m1(ld2 ld2Var, boolean z) {
    }

    @Override // fd2
    public final void t0(ld2 ld2Var, long j) {
    }

    @Override // fd2
    public final void z1(ld2 ld2Var, gr0 gr0Var) {
    }

    @Override // fd2
    public final void F(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // fd2
    public final void G1(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    @Override // fd2
    public final void L0(ld2 ld2Var, float f, float f2) {
    }

    @Override // fd2
    public final void g1(ld2 ld2Var, float f, float f2) {
    }

    @Override // fd2
    public final void j2(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override // fd2
    public final void n0(ld2 ld2Var, int i, int i2) {
    }

    @Override // fd2
    public final void s1(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override // fd2
    public final void p(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // fd2
    public final void z(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // fd2
    public final void U0(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // fd2
    public final void b1(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
    }
}
