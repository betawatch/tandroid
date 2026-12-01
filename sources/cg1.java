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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class cg1 implements sc2 {
    public final /* synthetic */ hg1 a;

    public cg1(hg1 hg1Var) {
        this.a = hg1Var;
    }

    @Override // sc2
    public final boolean A0(long j) {
        return false;
    }

    @Override // sc2
    public final boolean D1(gm gmVar) {
        return false;
    }

    @Override // sc2
    public final boolean E(yc2 yc2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // sc2
    public final void H(yc2 yc2Var, int i, float f, float f2, boolean z) {
        a87 a87Var = yc2Var.getMessageObject().C;
        long B0 = a87.B0(a87Var.k);
        kg1 kg1Var = this.a.n;
        if (B0 == (-kg1Var.f.id)) {
            for (int i2 = 0; i2 < kg1Var.q0.size(); i2++) {
                a87 a87Var2 = (a87) kg1Var.q0.get(i2);
                if (a87Var2 != null && a87Var2.U != 1 && a87Var2.L1() == a87Var.L1()) {
                    kg1Var.b1(a87Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", kg1Var.f.id);
        bundle.putInt("message_id", a87Var.L1());
        kg1Var.presentFragment(new ov1(bundle));
    }

    @Override // sc2
    public final boolean J0(yc2 yc2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // sc2
    public final boolean K() {
        return false;
    }

    @Override // sc2
    public final void L0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        a87 messageObject = yc2Var.getMessageObject();
        kg1 kg1Var = this.a.n;
        if (kg1Var.r0.contains(Long.valueOf(messageObject.T))) {
            kg1Var.r0.remove(Long.valueOf(messageObject.T));
        } else {
            kg1Var.r0.add(Long.valueOf(messageObject.T));
        }
        kg1Var.Z0(true);
        kg1Var.N0();
        kg1Var.F.f();
    }

    @Override // sc2
    public final void M(yc2 yc2Var, CharacterStyle characterStyle, boolean z) {
        TLRPC.WebPage webPage;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        kg1 kg1Var = this.a.n;
        if (characterStyle != null) {
            a87 messageObject = yc2Var.getMessageObject();
            if (characterStyle instanceof idc) {
                ((idc) characterStyle).a();
                if (gl.D3()) {
                    Toast.makeText(kg1Var.getParentActivity(), ve6.M0(2131743839, null), 0).show();
                    return;
                }
                return;
            }
            if (characterStyle instanceof mdc) {
                Long A = Utilities.A(((mdc) characterStyle).getURL());
                long longValue = A.longValue();
                if (longValue > 0) {
                    i4 = ((e) kg1Var).currentAccount;
                    TLRPC.User X1 = fg7.s1(i4).X1(A);
                    if (X1 != null) {
                        i5 = ((e) kg1Var).currentAccount;
                        fg7.s1(i5).I3(X1, null, kg1Var, 0);
                        return;
                    }
                    return;
                }
                i2 = ((e) kg1Var).currentAccount;
                TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-longValue));
                if (M0 != null) {
                    i3 = ((e) kg1Var).currentAccount;
                    fg7.s1(i3).I3(null, M0, kg1Var, 0);
                    return;
                }
                return;
            }
            if (characterStyle instanceof jdc) {
                String url = ((jdc) characterStyle).getURL();
                if (url.startsWith("@")) {
                    i = ((e) kg1Var).currentAccount;
                    fg7.s1(i).H3(url.substring(1), kg1Var, 0, null);
                    return;
                } else {
                    if (url.startsWith("#")) {
                        yk3 yk3Var = new yk3(null);
                        yk3Var.p2 = url;
                        kg1Var.presentFragment(yk3Var);
                        return;
                    }
                    return;
                }
            }
            String url2 = ((URLSpan) characterStyle).getURL();
            if (z) {
                yx0 i6 = yo8.i(kg1Var.getParentActivity(), false, 1, null);
                i6.O = url2;
                i6.P = false;
                CharSequence[] charSequenceArr = {ve6.M0(2131747536, null), ve6.M0(2131751724, null)};
                nh nhVar = new nh((Object) this, (Object) url2, (byte) 2);
                i6.L = charSequenceArr;
                i6.K = nhVar;
                kg1Var.showDialog(i6);
                return;
            }
            if (characterStyle instanceof ldc) {
                String url3 = ((ldc) characterStyle).getURL();
                if (y01.h(url3)) {
                    y01.q(kg1Var.getParentActivity(), url3, true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kg1Var.getParentActivity());
                String M02 = ve6.M0(2131747498, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M02;
                hdVar.U = ve6.a0(null, null, 2131747501, url3);
                alertDialog$Builder.j(ve6.M0(2131747536, null), new t01((Object) kg1Var, (Object) url3, (byte) 6));
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                kg1Var.showDialog(hdVar);
                return;
            }
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                String lowerCase = url2.toLowerCase();
                String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                if ((y01.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(messageObject) == null) {
                        kg1Var.createArticleViewer(false).L(messageObject, null, null, null);
                        return;
                    }
                    return;
                }
            }
            y01.q(kg1Var.getParentActivity(), url2, true);
        }
    }

    @Override // sc2
    public final ri8 M1() {
        return null;
    }

    @Override // sc2
    public final boolean N() {
        return false;
    }

    @Override // sc2
    public final int O() {
        return 0;
    }

    @Override // sc2
    public final boolean O1(long j) {
        return false;
    }

    @Override // sc2
    public final String P0(yc2 yc2Var) {
        return null;
    }

    @Override // sc2
    public final int Q(yc2 yc2Var) {
        return 0;
    }

    @Override // sc2
    public final xv1 S() {
        return null;
    }

    @Override // sc2
    public final boolean S0(yc2 yc2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // sc2
    public final boolean U1(a87 a87Var) {
        return true;
    }

    @Override // sc2
    public final void W(yc2 yc2Var, TLRPC.User user, float f, float f2) {
        int i;
        if (user != null) {
            long j = user.id;
            i = ((e) this.a.n).currentAccount;
            if (j != bgc.h(i).e()) {
                a(user);
            }
        }
    }

    @Override // sc2
    public final void W1(yc2 yc2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        int i2;
        kg1 kg1Var = this.a.n;
        if (chat == null || chat == kg1Var.f) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        if (i != 0) {
            bundle.putInt("message_id", i);
        }
        i2 = ((e) kg1Var).currentAccount;
        if (fg7.s1(i2).C(bundle, kg1Var, null, null)) {
            kg1Var.presentFragment(new ov1(bundle), true);
        }
    }

    @Override // sc2
    public final boolean Y1(yc2 yc2Var, TLRPC.User user) {
        int i;
        int i2;
        ic0 b;
        kg1 kg1Var = this.a.n;
        if (user != null) {
            long j = user.id;
            i = ((e) kg1Var).currentAccount;
            if (j != bgc.h(i).e()) {
                oc0[] oc0VarArr = {oc0.d, oc0.h};
                TLRPC.UserFull Y1 = kg1Var.getMessagesController().Y1(user.id);
                if (Y1 != null) {
                    b = ic0.c(user, Y1, oc0VarArr);
                } else {
                    i2 = ((e) kg1Var).classGuid;
                    b = ic0.b(user, i2, oc0VarArr);
                }
                if (wj4.j(b)) {
                    wj4.t().J((ViewGroup) kg1Var.fragmentView, kg1Var.getResourceProvider(), b, new t01(this, yc2Var, user));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // sc2
    public final boolean Z() {
        return false;
    }

    @Override // sc2
    public final void Z0(yc2 yc2Var) {
        hg1 hg1Var = this.a;
        kg1 kg1Var = hg1Var.n;
        if (kg1Var.getParentActivity() == null) {
            return;
        }
        kg1Var.showDialog(ija.B0(hg1Var.c, yc2Var.getMessageObject(), null, ae2.T(kg1Var.f) && !kg1Var.f.megagroup, null));
    }

    @Override // sc2
    public final boolean Z1(yc2 yc2Var) {
        return false;
    }

    public final void a(TLRPC.User user) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        kg1 kg1Var = this.a.n;
        long j = user.id;
        int i = kg1.R0;
        kg1Var.I0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.x3(0);
        kg1Var.presentFragment(profileActivity);
    }

    @Override // sc2
    public final CharacterStyle a0(yc2 yc2Var) {
        return null;
    }

    @Override // sc2
    public final boolean b() {
        return true;
    }

    @Override // sc2
    public final boolean d0() {
        return true;
    }

    @Override // sc2
    public final void d2(yc2 yc2Var, float f, float f2) {
        kg1 kg1Var = this.a.n;
        int i = kg1.R0;
        kg1Var.L0(yc2Var, 0.0f, 0.0f);
    }

    @Override // sc2
    public final boolean g() {
        return true;
    }

    @Override // sc2
    public final void h() {
        a.t();
        boolean z = r11.a;
        a.q();
        y01.u(this.a.n.getParentActivity(), r11.g);
    }

    @Override // sc2
    public final boolean l0(yc2 yc2Var, boolean z) {
        return false;
    }

    @Override // sc2
    public final boolean l1() {
        return false;
    }

    @Override // sc2
    public final /* synthetic */ boolean m1(a87 a87Var) {
        return pp1.a(a87Var);
    }

    @Override // sc2
    public final boolean m2(int i) {
        return false;
    }

    @Override // sc2
    public final boolean n1(yc2 yc2Var, int i) {
        return false;
    }

    @Override // sc2
    public final boolean n2(yc2 yc2Var, a87 a87Var) {
        if (a87.Q4(a87Var.k) || a87Var.g4()) {
            boolean V = MediaController.z().V(a87Var);
            MediaController.z().u0(null, false);
            return V;
        }
        if (a87Var.I3()) {
            return MediaController.z().q0(this.a.n.q0, a87Var, 0L, true, null, 0L);
        }
        return false;
    }

    @Override // sc2
    public final boolean p0(yc2 yc2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // sc2
    public final frb p2() {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f3, code lost:
    
        if (r13.exists() == false) goto L51;
     */
    @Override // sc2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r0(yc2 yc2Var, float f, float f2, boolean z) {
        int i;
        File file;
        kg1 kg1Var = this.a.n;
        a87 messageObject = yc2Var.getMessageObject();
        if (a87.j1(messageObject.k) != null) {
            kg1Var.showDialog(new t9b(kg1Var.getParentActivity(), kg1Var, a87.j1(messageObject.k), null, null, null));
            return;
        }
        File file2 = null;
        if (a87.K4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.Z4()) || a87.t3(messageObject.k))) {
            PhotoViewer.r0().T1(null, kg1Var, null);
            PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, kg1Var.D0);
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
                    vd4 fileLoader = kg1Var.getFileLoader();
                    TLRPC.Message message = messageObject.k;
                    fileLoader.getClass();
                    file2 = vd4.O(message, false, true);
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (Build.VERSION.SDK_INT >= 24) {
                    intent.setFlags(1);
                    Activity parentActivity = kg1Var.getParentActivity();
                    a.d();
                    intent.setDataAndType(FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", file2), "video/mp4");
                } else {
                    intent.setDataAndType(Uri.fromFile(file2), "video/mp4");
                }
                kg1Var.getParentActivity().startActivityForResult(intent, 500);
                return;
            } catch (Exception unused) {
                int i3 = kg1.R0;
                kg1Var.J0(messageObject);
                return;
            }
        }
        if (i2 == 4) {
            if (gl.I1(kg1Var)) {
                bg6 bg6Var = new bg6(0);
                bg6Var.F0(messageObject);
                kg1Var.presentFragment(bg6Var);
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
                    vd4 fileLoader2 = kg1Var.getFileLoader();
                    TLRPC.Message message2 = messageObject.k;
                    fileLoader2.getClass();
                    File O = vd4.O(message2, false, true);
                    if (O.exists()) {
                        file = O;
                    }
                }
                yr yrVar = kg1Var.y;
                if (yrVar != null) {
                    if (yrVar.M0() < kg1Var.y.A() - 1) {
                        kg1Var.i0 = kg1Var.y.K0();
                        db9 db9Var = (db9) kg1Var.w.L(kg1Var.i0);
                        if (db9Var != null) {
                            kg1Var.j0 = db9Var.a.getTop();
                        } else {
                            kg1Var.i0 = -1;
                        }
                    } else {
                        kg1Var.i0 = -1;
                    }
                }
                btb u = ctb.u(file, messageObject.I0(), null, true);
                if (u != null) {
                    kg1Var.presentFragment(new svb(u));
                    return;
                }
                kg1Var.i0 = -1;
            }
            try {
                gl.s2(messageObject, kg1Var.getParentActivity(), null, false);
            } catch (Exception unused2) {
                int i4 = kg1.R0;
                kg1Var.J0(messageObject);
            }
        }
    }

    @Override // sc2
    public final String t(long j) {
        return null;
    }

    @Override // sc2
    public final boolean t0(yc2 yc2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // sc2
    public final void t1(yc2 yc2Var, int i) {
        TLRPC.WebPage webPage;
        int i2;
        kg1 kg1Var = this.a.n;
        a87 messageObject = yc2Var.getMessageObject();
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = messageObject.L1;
        if (tL_channelAdminLogEvent != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionEditMessage)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -a87.B0(messageObject.k));
            bundle.putInt("message_id", messageObject.L1());
            ov1 ov1Var = new ov1(bundle);
            if (ae2.c0(kg1Var.f)) {
                long B0 = a87.B0(messageObject.k);
                i2 = ((e) kg1Var).currentAccount;
                rq4.a(ov1Var, ui7.a(B0, a87.b2(i2, messageObject.k, true, false)));
            }
            kg1Var.presentFragment(ov1Var);
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if (messageMedia == null || (webPage = messageMedia.webpage) == null || webPage.cached_page == null) {
                return;
            }
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(messageObject) == null) {
                kg1Var.createArticleViewer(false).L(messageObject, null, null, null);
                return;
            }
            return;
        }
        if (i != 5) {
            TLRPC.MessageMedia messageMedia2 = messageObject.k.media;
            if (messageMedia2 == null || messageMedia2.webpage == null) {
                return;
            }
            y01.u(kg1Var.getParentActivity(), messageObject.k.media.webpage.url);
            return;
        }
        TLRPC.User X1 = kg1Var.getMessagesController().X1(Long.valueOf(messageObject.k.media.user_id));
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
            kg1Var.showDialog(new ac8(kg1Var, null, X1, null, file, null, str2, str3, null));
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // sc2
    public final void u(yc2 yc2Var, float f, float f2) {
        kg1 kg1Var = this.a.n;
        int i = kg1.R0;
        kg1Var.L0(yc2Var, 0.0f, 0.0f);
    }

    @Override // sc2
    public final void w1(a87 a87Var, String str, String str2, String str3, String str4, int i, int i2) {
        kg1 kg1Var = this.a.n;
        sw3.D0(kg1Var, a87Var, kg1Var.D0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override // sc2
    public final boolean x0(yc2 yc2Var) {
        return false;
    }

    @Override // sc2
    public final void x1(yc2 yc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        y01.u(yc2Var.getContext(), str);
    }

    @Override // sc2
    public final boolean z1() {
        return false;
    }

    @Override // sc2
    public final void A(yc2 yc2Var) {
    }

    @Override // sc2
    public final void C1() {
    }

    @Override // sc2
    public final void F0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void G(yc2 yc2Var) {
    }

    @Override // sc2
    public final void J1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void L1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void M0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void P(yc2 yc2Var) {
    }

    @Override // sc2
    public final void Q0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void Q1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void R(yc2 yc2Var) {
    }

    @Override // sc2
    public final void T(a87 a87Var) {
    }

    @Override // sc2
    public final void T0() {
    }

    @Override // sc2
    public final void U0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void X0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void Y(int i) {
    }

    @Override // sc2
    public final void d() {
    }

    @Override // sc2
    public final void e0(a87 a87Var) {
    }

    @Override // sc2
    public final void g2() {
    }

    @Override // sc2
    public final void h0(String str) {
    }

    @Override // sc2
    public final void i2(yc2 yc2Var) {
    }

    @Override // sc2
    public final void k0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void k1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void l(yc2 yc2Var) {
    }

    @Override // sc2
    public final void o2() {
    }

    @Override // sc2
    public final void q() {
    }

    @Override // sc2
    public final void q1(x77 x77Var) {
    }

    @Override // sc2
    public final void q2(yc2 yc2Var) {
    }

    @Override // sc2
    public final void s0() {
    }

    @Override // sc2
    public final void y1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void B1(yc2 yc2Var, tq0 tq0Var) {
    }

    @Override // sc2
    public final void D0(yc2 yc2Var, boolean z) {
    }

    @Override // sc2
    public final void N1(String str, String str2) {
    }

    @Override // sc2
    public final void P1(yc2 yc2Var, a88 a88Var) {
    }

    @Override // sc2
    public final void U(yc2 yc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // sc2
    public final void X1(yc2 yc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // sc2
    public final void i0(yc2 yc2Var, int i) {
    }

    @Override // sc2
    public final void m0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // sc2
    public final void o1(yc2 yc2Var, boolean z) {
    }

    @Override // sc2
    public final void v0(yc2 yc2Var, long j) {
    }

    @Override // sc2
    public final void F(yc2 yc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // sc2
    public final void I1(yc2 yc2Var, TLObject tLObject, boolean z) {
    }

    @Override // sc2
    public final void N0(yc2 yc2Var, float f, float f2) {
    }

    @Override // sc2
    public final void i1(yc2 yc2Var, float f, float f2) {
    }

    @Override // sc2
    public final void l2(yc2 yc2Var, boolean z, boolean z2) {
    }

    @Override // sc2
    public final void o0(yc2 yc2Var, int i, int i2) {
    }

    @Override // sc2
    public final void u1(yc2 yc2Var, boolean z, boolean z2) {
    }

    @Override // sc2
    public final void m(yc2 yc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // sc2
    public final void z(yc2 yc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // sc2
    public final void V0(yc2 yc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // sc2
    public final void b1(yc2 yc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }
}
