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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class og1 implements vc2 {
    public final /* synthetic */ tg1 a;

    public og1(tg1 tg1Var) {
        this.a = tg1Var;
    }

    @Override // vc2
    public final boolean A1(hn hnVar) {
        return false;
    }

    @Override // vc2
    public final boolean E(bd2 bd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // vc2
    public final boolean G0(bd2 bd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // vc2
    public final void H(bd2 bd2Var, int i, float f, float f2, boolean z) {
        s67 s67Var = bd2Var.getMessageObject().C;
        long B0 = s67.B0(s67Var.k);
        wg1 wg1Var = this.a.n;
        if (B0 == (-wg1Var.f.id)) {
            for (int i2 = 0; i2 < wg1Var.q0.size(); i2++) {
                s67 s67Var2 = (s67) wg1Var.q0.get(i2);
                if (s67Var2 != null && s67Var2.U != 1 && s67Var2.L1() == s67Var.L1()) {
                    wg1Var.c1(s67Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", wg1Var.f.id);
        bundle.putInt("message_id", s67Var.L1());
        wg1Var.presentFragment(new zv1(bundle));
    }

    @Override // vc2
    public final void I0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        s67 messageObject = bd2Var.getMessageObject();
        wg1 wg1Var = this.a.n;
        if (wg1Var.r0.contains(Long.valueOf(messageObject.T))) {
            wg1Var.r0.remove(Long.valueOf(messageObject.T));
        } else {
            wg1Var.r0.add(Long.valueOf(messageObject.T));
        }
        wg1Var.a1(true);
        wg1Var.O0();
        wg1Var.F.f();
    }

    @Override // vc2
    public final og8 J1() {
        return null;
    }

    @Override // vc2
    public final boolean K() {
        return false;
    }

    @Override // vc2
    public final void L(bd2 bd2Var, CharacterStyle characterStyle, boolean z) {
        TLRPC.WebPage webPage;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        wg1 wg1Var = this.a.n;
        if (characterStyle != null) {
            s67 messageObject = bd2Var.getMessageObject();
            if (characterStyle instanceof hbc) {
                hbc hbcVar = (hbc) characterStyle;
                hm.g(hbcVar.a.subSequence(hbcVar.b, hbcVar.c).toString());
                if (hm.C3()) {
                    Toast.makeText(wg1Var.getParentActivity(), nd6.M0(2131743815, null), 0).show();
                    return;
                }
                return;
            }
            if (characterStyle instanceof lbc) {
                Long A = Utilities.A(((lbc) characterStyle).getURL());
                long longValue = A.longValue();
                if (longValue > 0) {
                    i4 = ((e) wg1Var).currentAccount;
                    TLRPC.User Y1 = ye7.t1(i4).Y1(A);
                    if (Y1 != null) {
                        i5 = ((e) wg1Var).currentAccount;
                        ye7.t1(i5).J3(Y1, null, wg1Var, 0);
                        return;
                    }
                    return;
                }
                i2 = ((e) wg1Var).currentAccount;
                TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-longValue));
                if (N0 != null) {
                    i3 = ((e) wg1Var).currentAccount;
                    ye7.t1(i3).J3(null, N0, wg1Var, 0);
                    return;
                }
                return;
            }
            if (characterStyle instanceof ibc) {
                String url = ((ibc) characterStyle).getURL();
                if (url.startsWith("@")) {
                    i = ((e) wg1Var).currentAccount;
                    ye7.t1(i).I3(url.substring(1), wg1Var, 0, null);
                    return;
                } else {
                    if (url.startsWith("#")) {
                        bl3 bl3Var = new bl3(null);
                        bl3Var.p2 = url;
                        wg1Var.presentFragment(bl3Var);
                        return;
                    }
                    return;
                }
            }
            String url2 = ((URLSpan) characterStyle).getURL();
            if (z) {
                my0 i6 = um8.i(wg1Var.getParentActivity(), false, 1, null);
                i6.P = url2;
                i6.Q = false;
                CharSequence[] charSequenceArr = {nd6.M0(2131747512, null), nd6.M0(2131751700, null)};
                oi oiVar = new oi((Object) this, (Object) url2, (byte) 2);
                i6.M = charSequenceArr;
                i6.L = oiVar;
                wg1Var.showDialog(i6);
                return;
            }
            if (characterStyle instanceof kbc) {
                String url3 = ((kbc) characterStyle).getURL();
                if (m11.h(url3)) {
                    m11.q(wg1Var.getParentActivity(), url3, true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wg1Var.getParentActivity());
                String M0 = nd6.M0(2131747474, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.a0(null, null, 2131747477, url3);
                alertDialog$Builder.j(nd6.M0(2131747512, null), new h11((Object) wg1Var, (Object) url3, (byte) 6));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                wg1Var.showDialog(ieVar);
                return;
            }
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                String lowerCase = url2.toLowerCase();
                String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                if ((m11.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(messageObject) == null) {
                        wg1Var.createArticleViewer(false).L(messageObject, null, null, null);
                        return;
                    }
                    return;
                }
            }
            m11.q(wg1Var.getParentActivity(), url2, true);
        }
    }

    @Override // vc2
    public final boolean L1(long j) {
        return false;
    }

    @Override // vc2
    public final boolean M() {
        return false;
    }

    @Override // vc2
    public final String M0(bd2 bd2Var) {
        return null;
    }

    @Override // vc2
    public final int N() {
        return 0;
    }

    @Override // vc2
    public final int P(bd2 bd2Var) {
        return 0;
    }

    @Override // vc2
    public final boolean P0(bd2 bd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // vc2
    public final boolean R1(s67 s67Var) {
        return true;
    }

    @Override // vc2
    public final iw1 S() {
        return null;
    }

    @Override // vc2
    public final void T1(bd2 bd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        int i2;
        wg1 wg1Var = this.a.n;
        if (chat == null || chat == wg1Var.f) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        if (i != 0) {
            bundle.putInt("message_id", i);
        }
        i2 = ((e) wg1Var).currentAccount;
        if (ye7.t1(i2).C(bundle, wg1Var, null, null)) {
            wg1Var.presentFragment(new zv1(bundle), true);
        }
    }

    @Override // vc2
    public final boolean V1(bd2 bd2Var, TLRPC.User user) {
        int i;
        int i2;
        yc0 b;
        wg1 wg1Var = this.a.n;
        if (user != null) {
            long j = user.id;
            i = ((e) wg1Var).currentAccount;
            if (j != aec.h(i).e()) {
                ed0[] ed0VarArr = {ed0.d, ed0.h};
                TLRPC.UserFull Z1 = wg1Var.getMessagesController().Z1(user.id);
                if (Z1 != null) {
                    b = yc0.c(user, Z1, ed0VarArr);
                } else {
                    i2 = ((e) wg1Var).classGuid;
                    b = yc0.b(user, i2, ed0VarArr);
                }
                if (bj4.h(b)) {
                    bj4.t().J((ViewGroup) wg1Var.fragmentView, wg1Var.getResourceProvider(), b, new h11(this, bd2Var, user));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // vc2
    public final void W(bd2 bd2Var, TLRPC.User user, float f, float f2) {
        int i;
        if (user != null) {
            long j = user.id;
            i = ((e) this.a.n).currentAccount;
            if (j != aec.h(i).e()) {
                a(user);
            }
        }
    }

    @Override // vc2
    public final boolean W1(bd2 bd2Var) {
        return false;
    }

    @Override // vc2
    public final boolean Z() {
        return false;
    }

    @Override // vc2
    public final void Z0(bd2 bd2Var) {
        tg1 tg1Var = this.a;
        wg1 wg1Var = tg1Var.n;
        if (wg1Var.getParentActivity() == null) {
            return;
        }
        wg1Var.showDialog(dha.H0(tg1Var.c, bd2Var.getMessageObject(), null, de2.T(wg1Var.f) && !wg1Var.f.megagroup, null));
    }

    public final void a(TLRPC.User user) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        wg1 wg1Var = this.a.n;
        long j = user.id;
        int i = wg1.R0;
        wg1Var.J0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.B3(0);
        wg1Var.presentFragment(profileActivity);
    }

    @Override // vc2
    public final CharacterStyle a0(bd2 bd2Var) {
        return null;
    }

    @Override // vc2
    public final void a2(bd2 bd2Var, float f, float f2) {
        wg1 wg1Var = this.a.n;
        int i = wg1.R0;
        wg1Var.M0(bd2Var, 0.0f, 0.0f);
    }

    @Override // vc2
    public final boolean b() {
        return true;
    }

    @Override // vc2
    public final boolean c0() {
        return true;
    }

    @Override // vc2
    public final boolean h() {
        return true;
    }

    @Override // vc2
    public final void i() {
        a.t();
        boolean z = f21.a;
        a.q();
        m11.u(this.a.n.getParentActivity(), f21.g);
    }

    @Override // vc2
    public final boolean i1() {
        return false;
    }

    @Override // vc2
    public final boolean i2(int i) {
        return false;
    }

    @Override // vc2
    public final /* synthetic */ boolean j1(s67 s67Var) {
        return bq1.a(s67Var);
    }

    @Override // vc2
    public final boolean j2(bd2 bd2Var, s67 s67Var) {
        if (s67.Q4(s67Var.k) || s67Var.g4()) {
            boolean V = MediaController.z().V(s67Var);
            MediaController.z().u0(null, false);
            return V;
        }
        if (s67Var.I3()) {
            return MediaController.z().q0(this.a.n.q0, s67Var, 0L, true, null, 0L);
        }
        return false;
    }

    @Override // vc2
    public final boolean k0(bd2 bd2Var, boolean z) {
        return false;
    }

    @Override // vc2
    public final boolean k1(bd2 bd2Var, int i) {
        return false;
    }

    @Override // vc2
    public final dpb l2() {
        return null;
    }

    @Override // vc2
    public final boolean o0(bd2 bd2Var, TLRPC.Chat chat) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f3, code lost:
    
        if (r13.exists() == false) goto L51;
     */
    @Override // vc2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q0(bd2 bd2Var, float f, float f2, boolean z) {
        int i;
        File file;
        wg1 wg1Var = this.a.n;
        s67 messageObject = bd2Var.getMessageObject();
        if (s67.j1(messageObject.k) != null) {
            wg1Var.showDialog(new p7b(wg1Var.getParentActivity(), wg1Var, s67.j1(messageObject.k), null, null, null));
            return;
        }
        File file2 = null;
        if (s67.K4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.Z4()) || s67.t3(messageObject.k))) {
            PhotoViewer.r0().T1(null, wg1Var, null);
            PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, wg1Var.D0);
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
                    ad4 fileLoader = wg1Var.getFileLoader();
                    TLRPC.Message message = messageObject.k;
                    fileLoader.getClass();
                    file2 = ad4.M(message, false, true);
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (Build.VERSION.SDK_INT >= 24) {
                    intent.setFlags(1);
                    Activity parentActivity = wg1Var.getParentActivity();
                    a.d();
                    intent.setDataAndType(FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", file2), "video/mp4");
                } else {
                    intent.setDataAndType(Uri.fromFile(file2), "video/mp4");
                }
                wg1Var.getParentActivity().startActivityForResult(intent, 500);
                return;
            } catch (Exception unused) {
                int i3 = wg1.R0;
                wg1Var.K0(messageObject);
                return;
            }
        }
        if (i2 == 4) {
            if (hm.H1(wg1Var)) {
                te6 te6Var = new te6(0);
                te6Var.G0(messageObject);
                wg1Var.presentFragment(te6Var);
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
                    ad4 fileLoader2 = wg1Var.getFileLoader();
                    TLRPC.Message message2 = messageObject.k;
                    fileLoader2.getClass();
                    File M = ad4.M(message2, false, true);
                    if (M.exists()) {
                        file = M;
                    }
                }
                zs zsVar = wg1Var.y;
                if (zsVar != null) {
                    if (zsVar.M0() < wg1Var.y.A() - 1) {
                        wg1Var.i0 = wg1Var.y.K0();
                        e99 e99Var = (e99) wg1Var.w.L(wg1Var.i0);
                        if (e99Var != null) {
                            wg1Var.j0 = e99Var.a.getTop();
                        } else {
                            wg1Var.i0 = -1;
                        }
                    } else {
                        wg1Var.i0 = -1;
                    }
                }
                arb u = brb.u(file, messageObject.I0(), null, true);
                if (u != null) {
                    wg1Var.presentFragment(new stb(u));
                    return;
                }
                wg1Var.i0 = -1;
            }
            try {
                hm.r2(messageObject, wg1Var.getParentActivity(), null, false);
            } catch (Exception unused2) {
                int i4 = wg1.R0;
                wg1Var.K0(messageObject);
            }
        }
    }

    @Override // vc2
    public final void q1(bd2 bd2Var, int i) {
        TLRPC.WebPage webPage;
        int i2;
        wg1 wg1Var = this.a.n;
        s67 messageObject = bd2Var.getMessageObject();
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = messageObject.L1;
        if (tL_channelAdminLogEvent != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionEditMessage)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -s67.B0(messageObject.k));
            bundle.putInt("message_id", messageObject.L1());
            zv1 zv1Var = new zv1(bundle);
            if (de2.c0(wg1Var.f)) {
                long B0 = s67.B0(messageObject.k);
                i2 = ((e) wg1Var).currentAccount;
                up4.a(zv1Var, mh7.a(B0, s67.b2(i2, messageObject.k, true, false)));
            }
            wg1Var.presentFragment(zv1Var);
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if (messageMedia == null || (webPage = messageMedia.webpage) == null || webPage.cached_page == null) {
                return;
            }
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(messageObject) == null) {
                wg1Var.createArticleViewer(false).L(messageObject, null, null, null);
                return;
            }
            return;
        }
        if (i != 5) {
            TLRPC.MessageMedia messageMedia2 = messageObject.k.media;
            if (messageMedia2 == null || messageMedia2.webpage == null) {
                return;
            }
            m11.u(wg1Var.getParentActivity(), messageObject.k.media.webpage.url);
            return;
        }
        TLRPC.User Y1 = wg1Var.getMessagesController().Y1(Long.valueOf(messageObject.k.media.user_id));
        TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
        String str = messageMedia3.vcard;
        String str2 = messageMedia3.first_name;
        String str3 = messageMedia3.last_name;
        try {
            File f1 = hm.f1();
            f1.mkdirs();
            File file = new File(f1, "vcard.vcf");
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
            bufferedWriter.write(str);
            bufferedWriter.close();
            wg1Var.showDialog(new aa8(wg1Var, null, Y1, null, file, null, str2, str3, null));
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // vc2
    public final boolean s0(bd2 bd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // vc2
    public final String t(long j) {
        return null;
    }

    @Override // vc2
    public final void t1(s67 s67Var, String str, String str2, String str3, String str4, int i, int i2) {
        wg1 wg1Var = this.a.n;
        nw3.J0(wg1Var, s67Var, wg1Var.D0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override // vc2
    public final void u(bd2 bd2Var, float f, float f2) {
        wg1 wg1Var = this.a.n;
        int i = wg1.R0;
        wg1Var.M0(bd2Var, 0.0f, 0.0f);
    }

    @Override // vc2
    public final void u1(bd2 bd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        m11.u(bd2Var.getContext(), str);
    }

    @Override // vc2
    public final boolean w0(bd2 bd2Var) {
        return false;
    }

    @Override // vc2
    public final boolean w1() {
        return false;
    }

    @Override // vc2
    public final boolean y0(long j) {
        return false;
    }

    @Override // vc2
    public final void Q0() {
    }

    @Override // vc2
    public final void d() {
    }

    @Override // vc2
    public final void d2() {
    }

    @Override // vc2
    public final void k2() {
    }

    @Override // vc2
    public final void q() {
    }

    @Override // vc2
    public final void r0() {
    }

    @Override // vc2
    public final void z1() {
    }

    @Override // vc2
    public final void A(bd2 bd2Var) {
    }

    @Override // vc2
    public final void C0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void G(bd2 bd2Var) {
    }

    @Override // vc2
    public final void G1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void I1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void J0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void N0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void N1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void O(bd2 bd2Var) {
    }

    @Override // vc2
    public final void Q(bd2 bd2Var) {
    }

    @Override // vc2
    public final void T(s67 s67Var) {
    }

    @Override // vc2
    public final void T0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void X0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void Y(int i) {
    }

    @Override // vc2
    public final void d0(s67 s67Var) {
    }

    @Override // vc2
    public final void e2(bd2 bd2Var) {
    }

    @Override // vc2
    public final void g0(String str) {
    }

    @Override // vc2
    public final void h1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void j0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void k(bd2 bd2Var) {
    }

    @Override // vc2
    public final void m2(bd2 bd2Var) {
    }

    @Override // vc2
    public final void n1(p67 p67Var) {
    }

    @Override // vc2
    public final void v1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void A0(bd2 bd2Var, boolean z) {
    }

    @Override // vc2
    public final void K1(String str, String str2) {
    }

    @Override // vc2
    public final void M1(bd2 bd2Var, z58 z58Var) {
    }

    @Override // vc2
    public final void U(bd2 bd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // vc2
    public final void U1(bd2 bd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // vc2
    public final void h0(bd2 bd2Var, int i) {
    }

    @Override // vc2
    public final void l0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // vc2
    public final void l1(bd2 bd2Var, boolean z) {
    }

    @Override // vc2
    public final void u0(bd2 bd2Var, long j) {
    }

    @Override // vc2
    public final void y1(bd2 bd2Var, ir0 ir0Var) {
    }

    @Override // vc2
    public final void F(bd2 bd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // vc2
    public final void F1(bd2 bd2Var, TLObject tLObject, boolean z) {
    }

    @Override // vc2
    public final void K0(bd2 bd2Var, float f, float f2) {
    }

    @Override // vc2
    public final void f1(bd2 bd2Var, float f, float f2) {
    }

    @Override // vc2
    public final void h2(bd2 bd2Var, boolean z, boolean z2) {
    }

    @Override // vc2
    public final void n0(bd2 bd2Var, int i, int i2) {
    }

    @Override // vc2
    public final void r1(bd2 bd2Var, boolean z, boolean z2) {
    }

    @Override // vc2
    public final void m(bd2 bd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // vc2
    public final void z(bd2 bd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // vc2
    public final void U0(bd2 bd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // vc2
    public final void b1(bd2 bd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }
}
