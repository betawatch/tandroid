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
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jg1 implements gb2 {
    public final /* synthetic */ ng1 a;

    public jg1(ng1 ng1Var) {
        this.a = ng1Var;
    }

    @Override // gb2
    public final boolean A0() {
        return true;
    }

    @Override // gb2
    public final void B0(nb2 nb2Var, jlb jlbVar, int i, float f, float f2, boolean z) {
        int i2;
        pg1 pg1Var = this.a.n;
        if (jlbVar == null || jlbVar == pg1Var.f) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", jlbVar.id);
        if (i != 0) {
            bundle.putInt("message_id", i);
        }
        i2 = ((e) pg1Var).currentAccount;
        if (rd7.w1(i2).C(bundle, pg1Var, null, null)) {
            pg1Var.presentFragment(new ku1(bundle), true);
        }
    }

    @Override // gb2
    public final boolean B2(long j) {
        return false;
    }

    @Override // gb2
    public final void C1(nb2 nb2Var) {
        ng1 ng1Var = this.a;
        pg1 pg1Var = ng1Var.n;
        if (pg1Var.getParentActivity() == null) {
            return;
        }
        pg1Var.showDialog(lda.C0(ng1Var.c, nb2Var.getMessageObject(), null, lc2.T(pg1Var.f) && !pg1Var.f.megagroup, null));
    }

    @Override // gb2
    public final String D(long j) {
        return null;
    }

    @Override // gb2
    public final void F2(nb2 nb2Var, w8d w8dVar, float f, float f2) {
        int i;
        if (w8dVar != null) {
            long j = w8dVar.id;
            i = ((e) this.a.n).currentAccount;
            if (j != yhf.h(i).e()) {
                a(w8dVar);
            }
        }
    }

    @Override // gb2
    public final boolean I0(nb2 nb2Var, boolean z) {
        return false;
    }

    @Override // gb2
    public final boolean I2(n57 n57Var) {
        return true;
    }

    @Override // gb2
    public final boolean K2(nb2 nb2Var) {
        return false;
    }

    @Override // gb2
    public final void L(nb2 nb2Var, float f, float f2) {
        pg1 pg1Var = this.a.n;
        int i = pg1.U0;
        pg1Var.U0(nb2Var, 0.0f, 0.0f);
    }

    @Override // gb2
    public final boolean O1(nb2 nb2Var, t1d t1dVar, boolean z) {
        return false;
    }

    @Override // gb2
    public final boolean P1() {
        return false;
    }

    @Override // gb2
    public final /* synthetic */ boolean Q1(n57 n57Var) {
        return op1.a(n57Var);
    }

    @Override // gb2
    public final void Q2(nb2 nb2Var, float f, float f2) {
        pg1 pg1Var = this.a.n;
        int i = pg1.U0;
        pg1Var.U0(nb2Var, 0.0f, 0.0f);
    }

    @Override // gb2
    public final boolean R1(nb2 nb2Var, int i) {
        return false;
    }

    @Override // gb2
    public final boolean S0(nb2 nb2Var, oic oicVar) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f3, code lost:
    
        if (r13.exists() == false) goto L51;
     */
    @Override // gb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T0(nb2 nb2Var, float f, float f2, boolean z) {
        int i;
        File file;
        pg1 pg1Var = this.a.n;
        n57 messageObject = nb2Var.getMessageObject();
        if (n57.o1(messageObject.k) != null) {
            pg1Var.showDialog(new i2b(pg1Var.getParentActivity(), pg1Var, n57.o1(messageObject.k), null, null, null));
            return;
        }
        File file2 = null;
        if (n57.Z4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.o5()) || n57.H3(messageObject.k))) {
            PhotoViewer.s0().U1(null, pg1Var, null);
            PhotoViewer.s0().m1(messageObject, null, 0L, 0L, 0L, pg1Var.G0);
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
                    sc4 fileLoader = pg1Var.getFileLoader();
                    a9c a9cVar = messageObject.k;
                    fileLoader.getClass();
                    file2 = sc4.P(a9cVar, false, true);
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (Build.VERSION.SDK_INT >= 24) {
                    intent.setFlags(1);
                    Activity parentActivity = pg1Var.getParentActivity();
                    a.d();
                    intent.setDataAndType(FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", file2), "video/mp4");
                } else {
                    intent.setDataAndType(Uri.fromFile(file2), "video/mp4");
                }
                pg1Var.getParentActivity().startActivityForResult(intent, 500);
                return;
            } catch (Exception unused) {
                int i3 = pg1.U0;
                pg1Var.S0(messageObject);
                return;
            }
        }
        if (i2 == 4) {
            if (pm.L1(pg1Var)) {
                qe6 qe6Var = new qe6(0);
                qe6Var.O0(messageObject);
                pg1Var.presentFragment(qe6Var);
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
                    sc4 fileLoader2 = pg1Var.getFileLoader();
                    a9c a9cVar2 = messageObject.k;
                    fileLoader2.getClass();
                    File P = sc4.P(a9cVar2, false, true);
                    if (P.exists()) {
                        file = P;
                    }
                }
                nt ntVar = pg1Var.y;
                if (ntVar != null) {
                    if (ntVar.M0() < pg1Var.y.A() - 1) {
                        pg1Var.l0 = pg1Var.y.K0();
                        k79 k79Var = (k79) pg1Var.w.N(pg1Var.l0);
                        if (k79Var != null) {
                            pg1Var.m0 = k79Var.a.getTop();
                        } else {
                            pg1Var.l0 = -1;
                        }
                    } else {
                        pg1Var.l0 = -1;
                    }
                }
                dve r = eve.r(file, messageObject.M0(), null, true);
                if (r != null) {
                    pg1Var.presentFragment(new oxe(r));
                    return;
                }
                pg1Var.l0 = -1;
            }
            try {
                pm.v2(messageObject, pg1Var.getParentActivity(), null, false);
            } catch (Exception unused2) {
                int i4 = pg1.U0;
                pg1Var.S0(messageObject);
            }
        }
    }

    @Override // gb2
    public final boolean W2(int i) {
        return false;
    }

    @Override // gb2
    public final boolean X2(nb2 nb2Var, n57 n57Var) {
        if (n57.f5(n57Var.k) || n57Var.u4()) {
            boolean Q = MediaController.x().Q(n57Var);
            MediaController.x().q0(null, false);
            return Q;
        }
        if (n57Var.W3()) {
            return MediaController.x().m0(this.a.n.t0, n57Var, 0L, true, null, 0L);
        }
        return false;
    }

    @Override // gb2
    public final boolean Y0(nb2 nb2Var) {
        return false;
    }

    @Override // gb2
    public final void Z(nb2 nb2Var, int i, float f, float f2, boolean z) {
        n57 n57Var = nb2Var.getMessageObject().C;
        long E0 = n57.E0(n57Var.k);
        pg1 pg1Var = this.a.n;
        if (E0 == (-pg1Var.f.id)) {
            for (int i2 = 0; i2 < pg1Var.t0.size(); i2++) {
                n57 n57Var2 = (n57) pg1Var.t0.get(i2);
                if (n57Var2 != null && n57Var2.U != s92.b && n57Var2.Q1() == n57Var.Q1()) {
                    pg1Var.k1(n57Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", pg1Var.f.id);
        bundle.putInt("message_id", n57Var.Q1());
        pg1Var.presentFragment(new ku1(bundle));
    }

    @Override // gb2
    public final int Z0() {
        return 0;
    }

    @Override // gb2
    public final jt1 Z2() {
        return null;
    }

    public final void a(w8d w8dVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", w8dVar.id);
        pg1 pg1Var = this.a.n;
        long j = w8dVar.id;
        int i = pg1.U0;
        pg1Var.R0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.V3(0);
        pg1Var.presentFragment(profileActivity);
    }

    @Override // gb2
    public final void a2(nb2 nb2Var, int i) {
        xcd xcdVar;
        int i2;
        pg1 pg1Var = this.a.n;
        n57 messageObject = nb2Var.getMessageObject();
        rib ribVar = messageObject.L1;
        if (ribVar != null && (ribVar.action instanceof pjb)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -n57.E0(messageObject.k));
            bundle.putInt("message_id", messageObject.Q1());
            ku1 ku1Var = new ku1(bundle);
            if (lc2.c0(pg1Var.f)) {
                long E0 = n57.E0(messageObject.k);
                i2 = ((e) pg1Var).currentAccount;
                dp4.a(ku1Var, gg7.a(E0, n57.j2(i2, messageObject.k, true, false)));
            }
            pg1Var.presentFragment(ku1Var);
            return;
        }
        if (i == 0) {
            fec fecVar = messageObject.k.media;
            if (fecVar == null || (xcdVar = fecVar.webpage) == null || xcdVar.cached_page == null) {
                return;
            }
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(messageObject) == null) {
                pg1Var.createArticleViewer(false).L(messageObject, null, null, null);
                return;
            }
            return;
        }
        if (i != 5) {
            fec fecVar2 = messageObject.k.media;
            if (fecVar2 == null || fecVar2.webpage == null) {
                return;
            }
            i4h.u(pg1Var.getParentActivity(), messageObject.k.media.webpage.url);
            return;
        }
        w8d b2 = pg1Var.getMessagesController().b2(Long.valueOf(messageObject.k.media.user_id));
        fec fecVar3 = messageObject.k.media;
        String str = fecVar3.vcard;
        String str2 = fecVar3.first_name;
        String str3 = fecVar3.last_name;
        try {
            File j1 = pm.j1();
            j1.mkdirs();
            File file = new File(j1, "vcard.vcf");
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
            bufferedWriter.write(str);
            bufferedWriter.close();
            pg1Var.showDialog(new ea8(pg1Var, null, b2, null, file, null, str2, str3, null));
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // gb2
    public final boolean c() {
        return true;
    }

    @Override // gb2
    public final boolean c0() {
        return false;
    }

    @Override // gb2
    public final void c2(nb2 nb2Var, xcd xcdVar, String str, boolean z) {
        i4h.u(nb2Var.getContext(), str);
    }

    @Override // gb2
    public final void d0(nb2 nb2Var, CharacterStyle characterStyle, boolean z) {
        xcd xcdVar;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        pg1 pg1Var = this.a.n;
        if (characterStyle != null) {
            n57 messageObject = nb2Var.getMessageObject();
            if (characterStyle instanceof cff) {
                ((cff) characterStyle).a();
                if (pm.H3()) {
                    Toast.makeText(pg1Var.getParentActivity(), md6.M0(2131743545, null), 0).show();
                    return;
                }
                return;
            }
            if (characterStyle instanceof gff) {
                Long B = Utilities.B(((gff) characterStyle).getURL());
                long longValue = B.longValue();
                if (longValue > 0) {
                    i4 = ((e) pg1Var).currentAccount;
                    w8d b2 = rd7.w1(i4).b2(B);
                    if (b2 != null) {
                        i5 = ((e) pg1Var).currentAccount;
                        rd7.w1(i5).N3(b2, null, pg1Var, 0);
                        return;
                    }
                    return;
                }
                i2 = ((e) pg1Var).currentAccount;
                jlb O0 = rd7.w1(i2).O0(Long.valueOf(-longValue));
                if (O0 != null) {
                    i3 = ((e) pg1Var).currentAccount;
                    rd7.w1(i3).N3(null, O0, pg1Var, 0);
                    return;
                }
                return;
            }
            if (characterStyle instanceof dff) {
                String url = ((dff) characterStyle).getURL();
                if (url.startsWith("@")) {
                    i = ((e) pg1Var).currentAccount;
                    rd7.w1(i).M3(url.substring(1), pg1Var, 0, null);
                    return;
                } else {
                    if (url.startsWith("#")) {
                        dk3 dk3Var = new dk3(null);
                        dk3Var.s2 = url;
                        pg1Var.presentFragment(dk3Var);
                        return;
                    }
                    return;
                }
            }
            String url2 = ((URLSpan) characterStyle).getURL();
            if (z) {
                ny0 j = qm8.j(pg1Var.getParentActivity(), false, 1, null);
                j.R = url2;
                j.S = false;
                CharSequence[] charSequenceArr = {md6.M0(2131747349, null), md6.M0(2131751690, null)};
                bj bjVar = new bj((Object) this, (Object) url2, (byte) 2);
                j.O = charSequenceArr;
                j.N = bjVar;
                pg1Var.showDialog(j);
                return;
            }
            if (characterStyle instanceof fff) {
                String url3 = ((fff) characterStyle).getURL();
                if (i4h.h(url3)) {
                    i4h.q(pg1Var.getParentActivity(), url3, true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pg1Var.getParentActivity());
                String M0 = md6.M0(2131747311, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = md6.a0(null, null, 2131747314, url3);
                alertDialog$Builder.j(md6.M0(2131747349, null), new j11((Object) pg1Var, (Object) url3, (byte) 6));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                pg1Var.showDialog(bfVar);
                return;
            }
            fec fecVar = messageObject.k.media;
            if ((fecVar instanceof ifc) && (xcdVar = fecVar.webpage) != null && xcdVar.cached_page != null) {
                String lowerCase = url2.toLowerCase();
                String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                if ((i4h.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(messageObject) == null) {
                        pg1Var.createArticleViewer(false).L(messageObject, null, null, null);
                        return;
                    }
                    return;
                }
            }
            i4h.q(pg1Var.getParentActivity(), url2, true);
        }
    }

    @Override // gb2
    public final boolean d2(nb2 nb2Var, jlb jlbVar) {
        return false;
    }

    @Override // gb2
    public final boolean e0() {
        return false;
    }

    @Override // gb2
    public final void e2(n57 n57Var, String str, String str2, String str3, String str4, int i, int i2) {
        pg1 pg1Var = this.a.n;
        ew3.E0(pg1Var, n57Var, pg1Var.G0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override // gb2
    public final boolean f1(long j) {
        return false;
    }

    @Override // gb2
    public final int g0() {
        return 0;
    }

    @Override // gb2
    public final int i0(nb2 nb2Var) {
        return 0;
    }

    @Override // gb2
    public final boolean i2() {
        return false;
    }

    @Override // gb2
    public final tu1 k0() {
        return null;
    }

    @Override // gb2
    public final boolean l() {
        return true;
    }

    @Override // gb2
    public final void p() {
        a.t();
        boolean z = i21.a;
        a.q();
        i4h.u(this.a.n.getParentActivity(), i21.g);
    }

    @Override // gb2
    public final boolean p0(nb2 nb2Var, boc bocVar) {
        return false;
    }

    @Override // gb2
    public final void p1(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        n57 messageObject = nb2Var.getMessageObject();
        pg1 pg1Var = this.a.n;
        if (pg1Var.u0.contains(Long.valueOf(messageObject.T))) {
            pg1Var.u0.remove(Long.valueOf(messageObject.T));
        } else {
            pg1Var.u0.add(Long.valueOf(messageObject.T));
        }
        pg1Var.i1(true);
        pg1Var.W0();
        pg1Var.I.f();
    }

    @Override // gb2
    public final boolean q2(pn pnVar) {
        return false;
    }

    @Override // gb2
    public final boolean t1(nb2 nb2Var, t1d t1dVar) {
        return false;
    }

    @Override // gb2
    public final boolean t2(nb2 nb2Var, w8d w8dVar) {
        int i;
        int i2;
        td0 b;
        pg1 pg1Var = this.a.n;
        if (w8dVar != null) {
            long j = w8dVar.id;
            i = ((e) pg1Var).currentAccount;
            if (j != yhf.h(i).e()) {
                yd0[] yd0VarArr = {yd0.d, yd0.h};
                x8d c2 = pg1Var.getMessagesController().c2(w8dVar.id);
                if (c2 != null) {
                    b = td0.c(w8dVar, c2, yd0VarArr);
                } else {
                    i2 = ((e) pg1Var).classGuid;
                    b = td0.b(w8dVar, i2, yd0VarArr);
                }
                if (mi4.p(b)) {
                    mi4.G().p0((ViewGroup) pg1Var.fragmentView, pg1Var.getResourceProvider(), b, new j11(this, nb2Var, w8dVar));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // gb2
    public final String u1(nb2 nb2Var) {
        return null;
    }

    @Override // gb2
    public final boolean v0() {
        return false;
    }

    @Override // gb2
    public final CharacterStyle w0(nb2 nb2Var) {
        return null;
    }

    @Override // gb2
    public final sg8 z2() {
        return null;
    }

    @Override // gb2
    public final void T2() {
    }

    @Override // gb2
    public final void U0() {
    }

    @Override // gb2
    public final void Y2() {
    }

    @Override // gb2
    public final void p2() {
    }

    @Override // gb2
    public final void y1() {
    }

    @Override // gb2
    public final void z() {
    }

    @Override // gb2
    public final void A1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void C0(n57 n57Var) {
    }

    @Override // gb2
    public final void D2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void E0(String str) {
    }

    @Override // gb2
    public final void H0(nb2 nb2Var) {
    }

    @Override // gb2
    public final void M1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void P(nb2 nb2Var) {
    }

    @Override // gb2
    public final void U2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void V(nb2 nb2Var) {
    }

    @Override // gb2
    public final void V1(k57 k57Var) {
    }

    @Override // gb2
    public final void a3(nb2 nb2Var) {
    }

    @Override // gb2
    public final void g2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void h0(nb2 nb2Var) {
    }

    @Override // gb2
    public final void j0(nb2 nb2Var) {
    }

    @Override // gb2
    public final void j1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void n0(n57 n57Var) {
    }

    @Override // gb2
    public final void r1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void s(nb2 nb2Var) {
    }

    @Override // gb2
    public final void u0(int i) {
    }

    @Override // gb2
    public final void v1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void w2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void x2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void z1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void A(nb2 nb2Var, zdc zdcVar) {
    }

    @Override // gb2
    public final void A2(String str, String str2) {
    }

    @Override // gb2
    public final void E2(nb2 nb2Var, v7c v7cVar) {
    }

    @Override // gb2
    public final void F0(nb2 nb2Var, int i) {
    }

    @Override // gb2
    public final void K0(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // gb2
    public final void U1(nb2 nb2Var, boolean z) {
    }

    @Override // gb2
    public final void W0(nb2 nb2Var, hu7 hu7Var) {
    }

    @Override // gb2
    public final void X0(nb2 nb2Var, long j) {
    }

    @Override // gb2
    public final void h1(nb2 nb2Var, boolean z) {
    }

    @Override // gb2
    public final void j2(nb2 nb2Var, tr0 tr0Var) {
    }

    @Override // gb2
    public final void I(nb2 nb2Var, dsb dsbVar, RectF rectF) {
    }

    @Override // gb2
    public final void K1(nb2 nb2Var, float f, float f2) {
    }

    @Override // gb2
    public final void L0(nb2 nb2Var, int i, int i2) {
    }

    @Override // gb2
    public final void V2(nb2 nb2Var, boolean z, boolean z2) {
    }

    @Override // gb2
    public final void b2(nb2 nb2Var, boolean z, boolean z2) {
    }

    @Override // gb2
    public final void s1(nb2 nb2Var, float f, float f2) {
    }

    @Override // gb2
    public final void v2(nb2 nb2Var, TLObject tLObject, boolean z) {
    }

    @Override // gb2
    public final void O2(nb2 nb2Var, w8d w8dVar, dsb dsbVar, String str) {
    }

    @Override // gb2
    public final void q1(nb2 nb2Var, boc bocVar, fec fecVar, int i) {
    }

    @Override // gb2
    public final void F1(nb2 nb2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // gb2
    public final void q(nb2 nb2Var, aqc aqcVar, boolean z, float f, float f2) {
    }
}
