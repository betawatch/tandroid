// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.util.SparseArray;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fc6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0541 A[Catch: all -> 0x05da, InterruptedException -> 0x061c, TryCatch #3 {InterruptedException -> 0x061c, all -> 0x05da, blocks: (B:77:0x0421, B:79:0x0425, B:81:0x042f, B:82:0x0439, B:84:0x0441, B:86:0x0457, B:88:0x045e, B:91:0x0464, B:94:0x046a, B:96:0x0472, B:98:0x0488, B:100:0x048c, B:101:0x049a, B:102:0x04a3, B:109:0x04db, B:110:0x04dd, B:116:0x04e8, B:118:0x04ec, B:120:0x04f5, B:122:0x0500, B:124:0x0508, B:126:0x0527, B:128:0x0536, B:129:0x053d, B:131:0x0541, B:135:0x0549, B:137:0x0554, B:138:0x055b, B:147:0x04ae, B:149:0x04c6, B:157:0x0561, B:159:0x056b, B:162:0x0570, B:164:0x0576, B:168:0x058a, B:173:0x059f, B:175:0x05a3, B:177:0x05ab, B:170:0x05b2, B:184:0x05b5), top: B:76:0x0421 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        float sqrt;
        long j;
        String nativeSessionPush;
        int i5;
        String nativeSessionPush2;
        VoIPService sharedInstance;
        wm6 wm6Var;
        int i6;
        byte b = 2;
        String str = null;
        byte b2 = 0;
        switch (this.a) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.b;
                String str2 = (String) this.c;
                byte b3 = 29;
                if (str2.trim().toLowerCase().length() == 0) {
                    an.h3(new xe5(languageSelectActivity, new ArrayList(), b3));
                    return;
                }
                System.currentTimeMillis();
                ArrayList arrayList = new ArrayList();
                int size = languageSelectActivity.h.size();
                for (int i7 = 0; i7 < size; i7++) {
                    lo6 lo6Var = (lo6) languageSelectActivity.h.get(i7);
                    if (lo6Var.a.toLowerCase().startsWith(str2) || lo6Var.b.toLowerCase().startsWith(str2)) {
                        arrayList.add(lo6Var);
                    }
                }
                int size2 = languageSelectActivity.f.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    lo6 lo6Var2 = (lo6) languageSelectActivity.f.get(i8);
                    if (lo6Var2.a.toLowerCase().startsWith(str2) || lo6Var2.b.toLowerCase().startsWith(str2)) {
                        arrayList.add(lo6Var2);
                    }
                }
                an.h3(new xe5(languageSelectActivity, arrayList, b3));
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                String str3 = LaunchActivity.I1;
                if (!(tLObject instanceof TL_account.resolvedBusinessChatLinks)) {
                    launchActivity.G0(dl.K(launchActivity, oo6.M0(2131752659, null), oo6.M0(2131752655, null)));
                    return;
                }
                TL_account.resolvedBusinessChatLinks resolvedbusinesschatlinks = (TL_account.resolvedBusinessChatLinks) tLObject;
                wp7.w1(launchActivity.S).q4(resolvedbusinesschatlinks.users, false);
                wp7.w1(launchActivity.S).j4(resolvedbusinesschatlinks.chats, false);
                ms7.b0(launchActivity.S).r1(resolvedbusinesschatlinks.users, resolvedbusinesschatlinks.chats, true, true);
                Bundle bundle = new Bundle();
                TLRPC.Peer peer = resolvedbusinesschatlinks.peer;
                if (peer instanceof TLRPC.TL_peerUser) {
                    bundle.putLong("user_id", peer.user_id);
                } else if ((peer instanceof TLRPC.TL_peerChat) || (peer instanceof TLRPC.TL_peerChannel)) {
                    bundle.putLong("chat_id", peer.channel_id);
                }
                qx1 qx1Var = new qx1(bundle);
                qx1Var.Ra = resolvedbusinesschatlinks;
                launchActivity.v0(qx1Var, false, true);
                return;
            case 2:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                xjc xjcVar = (xjc) this.c;
                String str4 = LaunchActivity.I1;
                wp7.w1(launchActivity2.S).q4(xjcVar.users, false);
                vs0 b4 = vs0.b(launchActivity2.S);
                long j2 = xjcVar.bot_id;
                b4.c(j2, j2, xjcVar.query_id, false);
                return;
            case 3:
                x8 x8Var = (x8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                String str5 = LaunchActivity.I1;
                dl.r0(x8Var, oo6.M0(2131753848, null), oo6.M0(2131751028, null) + "\n" + tL_error.text, null);
                return;
            case 4:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                p51 p51Var = (p51) this.c;
                String str6 = LaunchActivity.I1;
                if (launchActivity3.U || !LaunchActivity.M1) {
                    return;
                }
                p51Var.j();
                return;
            case 5:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                ag3 ag3Var = (ag3) this.c;
                String str7 = LaunchActivity.I1;
                launchActivity4.s0.getView().setVisibility(4);
                if (an.S1()) {
                    ActionBarLayout actionBarLayout = launchActivity4.t0;
                    if (actionBarLayout == null || actionBarLayout.getView() == null || launchActivity4.t0.getView().getVisibility() != 0) {
                        i = 4;
                    } else {
                        i = 4;
                        launchActivity4.t0.getView().setVisibility(4);
                    }
                    ActionBarLayout actionBarLayout2 = launchActivity4.u0;
                    if (actionBarLayout2 != null && actionBarLayout2.getView() != null) {
                        launchActivity4.u0.getView().setVisibility(i);
                    }
                }
                if (ag3Var != null) {
                    ag3Var.run();
                    return;
                }
                return;
            case 6:
                LaunchActivity launchActivity5 = (LaunchActivity) this.b;
                TL_account.Password password = (TL_account.Password) this.c;
                String str8 = LaunchActivity.I1;
                launchActivity5.l0(password);
                return;
            case 7:
                LaunchActivity launchActivity6 = (LaunchActivity) this.b;
                atd atdVar = (atd) this.c;
                String str9 = LaunchActivity.I1;
                launchActivity6.u0(atdVar);
                return;
            case 8:
                LaunchActivity launchActivity7 = (LaunchActivity) this.b;
                e31 e31Var = (e31) this.c;
                String str10 = LaunchActivity.I1;
                launchActivity7.S0 = null;
                launchActivity7.T0 = null;
                launchActivity7.U0 = null;
                launchActivity7.V0 = null;
                launchActivity7.Y0 = null;
                launchActivity7.W0 = null;
                if (e31Var != null) {
                    e31Var.b();
                    return;
                }
                return;
            case 9:
                e31 e31Var2 = (e31) this.b;
                df dfVar = (df) this.c;
                String str11 = LaunchActivity.I1;
                if (e31Var2 != null) {
                    e31Var2.b();
                }
                dfVar.dismiss();
                return;
            case 10:
                LaunchActivity launchActivity8 = (LaunchActivity) this.b;
                String str12 = (String) this.c;
                String str13 = LaunchActivity.I1;
                if (launchActivity8.s0.getFragmentStack().isEmpty()) {
                    return;
                }
                launchActivity8.s0.getFragmentStack().get(0).presentFragment(new PremiumPreviewFragment(0, Uri.parse(str12).getQueryParameter("ref")));
                return;
            case 11:
                ih6 ih6Var = (ih6) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList2 = ih6Var.c2;
                pn9 pn9Var = ih6Var.m1;
                if (tLObject2 != null) {
                    arrayList2.clear();
                    arrayList2.addAll(((zjc) tLObject2).chats);
                    ih6Var.C2 = false;
                    ih6Var.D2.b(ih6Var.h2 + 4);
                    int i9 = 0;
                    while (true) {
                        if (i9 >= pn9Var.getChildCount()) {
                            i2 = 0;
                        } else if (pn9Var.getChildAt(i9) instanceof gh6) {
                            i2 = pn9Var.getChildAt(i9).getTop();
                        } else {
                            i9++;
                        }
                    }
                    ih6Var.t1();
                    if (ih6Var.f2 >= 0 && i2 != 0) {
                        ((vh6) pn9Var.getLayoutManager()).g1(ih6Var.f2 + 1, i2);
                    }
                }
                int max = Math.max(arrayList2.size(), ih6Var.G2.b);
                ih6Var.r2.j(max, false);
                ih6Var.r2.setBagePosition(max / ih6Var.G2.c);
                fh6 fh6Var = ih6Var.r2;
                fh6Var.L = true;
                fh6Var.requestLayout();
                return;
            case 12:
                ((ih6) this.b).U0((jn6) this.c, true);
                return;
            case 13:
                cj6 cj6Var = (cj6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                cj6Var.c();
                if (tLObject3 != null) {
                    cj6Var.a.l0((TL_account.Password) tLObject3);
                    return;
                }
                return;
            case 14:
                cj6 cj6Var2 = (cj6) this.b;
                if (((bf5) this.c).j()) {
                    rw2.v(null, 2131742373, cj6.d(), R.raw.error, 36);
                    return;
                } else {
                    cj6Var2.v(new c0f(false), false);
                    return;
                }
            case 15:
                ((FiltersSetupActivity) this.c).k0(((cj6) this.b).a.O());
                return;
            case 16:
                ij6 ij6Var = (ij6) this.b;
                if (ij6Var.T0 == ((oj6) this.c)) {
                    ij6Var.performLongClick();
                    ij6Var.T0 = null;
                    ij6Var.R0.e(true);
                    return;
                }
                return;
            case 17:
                ((kj6) this.b).m((un6) this.c, false);
                return;
            case 18:
                sl6 sl6Var = (sl6) this.b;
                s63 s63Var = (s63) this.c;
                sl6Var.getClass();
                DictationAsr.n0();
                SparseArray sparseArray = new SparseArray();
                int i10 = 0;
                while (sl6Var.d) {
                    try {
                        byte[] readIncomingAudio = NativeInstance.readIncomingAudio();
                        long currentTimeMillis = System.currentTimeMillis();
                        if (readIncomingAudio != null) {
                            ByteBuffer order = ByteBuffer.wrap(readIncomingAudio).order(ByteOrder.LITTLE_ENDIAN);
                            while (order.remaining() >= 8) {
                                int i11 = order.getInt();
                                int i12 = order.getInt() << 1;
                                int position = order.position();
                                if (i12 <= order.remaining()) {
                                    order.position(position + i12);
                                    if (i11 != 0 || ((sharedInstance = VoIPService.getSharedInstance()) != null && !sharedInstance.isMicMute())) {
                                        rl6 rl6Var = (rl6) sparseArray.get(i11);
                                        if (rl6Var == null) {
                                            rl6Var = new rl6(sl6Var, i11);
                                            i4 = i12;
                                            long j3 = sl6Var.f;
                                            i3 = i10;
                                            sl6Var.f = j3 + 1;
                                            rl6Var.f = j3;
                                            if (i11 == 0 && sl6Var.c) {
                                                ExecutorService executorService = DictationLid.a;
                                                rl6Var.k = wp7.g1().getString("tinylid_lang", str);
                                            }
                                            sparseArray.put(i11, rl6Var);
                                        } else {
                                            i3 = i10;
                                            i4 = i12;
                                        }
                                        int i13 = i4 / 2;
                                        if (i13 == 0) {
                                            sqrt = 0.0f;
                                        } else {
                                            double d = 0.0d;
                                            for (int i14 = 0; i14 < i13; i14++) {
                                                int i15 = (i14 << 1) + position;
                                                double d2 = d;
                                                double d3 = (short) ((readIncomingAudio[i15] & 255) | (readIncomingAudio[i15 + 1] << 8));
                                                d = (d3 * d3) + d2;
                                            }
                                            sqrt = (float) Math.sqrt(d / i13);
                                        }
                                        boolean z = sqrt >= 400.0f;
                                        if (z) {
                                            rl6Var.e = currentTimeMillis;
                                        }
                                        if (rl6Var.d == null) {
                                            i10 = i3;
                                            if (z && i10 < 4) {
                                                String str14 = rl6Var.k;
                                                s63 A0 = str14 != null ? DictationAsr.A0(str14, s63Var, false) : null;
                                                if (A0 == null || !DictationAsr.S((xs3) A0.b)) {
                                                    A0 = s63Var;
                                                }
                                                ct3 c = ct3.c(A0, rl6Var);
                                                rl6Var.d = c;
                                                if (c != null) {
                                                    int i16 = i10 + 1;
                                                    rl6Var.h = 0;
                                                    rl6Var.g = 0;
                                                    rl6Var.e();
                                                    rl6Var.c(0, rl6Var.c, rl6Var.b);
                                                    ct3 ct3Var = rl6Var.d;
                                                    byte[] bArr = rl6Var.b;
                                                    int i17 = rl6Var.c;
                                                    j = 0;
                                                    long j4 = ct3Var.c;
                                                    if (j4 != 0) {
                                                        i5 = i16;
                                                        nativeSessionPush2 = DictationAsr.nativeSessionPush(j4, bArr, 0, i17);
                                                        ct3Var.b(nativeSessionPush2);
                                                    } else {
                                                        i5 = i16;
                                                    }
                                                    rl6Var.c = 0;
                                                    i10 = i5;
                                                    if (rl6Var.d == null) {
                                                        rl6Var.d(position, i4, readIncomingAudio);
                                                        str = null;
                                                    }
                                                }
                                            }
                                            j = 0;
                                            if (rl6Var.d == null) {
                                            }
                                        } else {
                                            i10 = i3;
                                            j = 0;
                                        }
                                        rl6Var.c(position, i4, readIncomingAudio);
                                        ct3 ct3Var2 = rl6Var.d;
                                        long j5 = ct3Var2.c;
                                        if (j5 != j) {
                                            nativeSessionPush = DictationAsr.nativeSessionPush(j5, readIncomingAudio, position, i4);
                                            ct3Var2.b(nativeSessionPush);
                                        }
                                        rl6Var.a();
                                        str = null;
                                    }
                                }
                            }
                        }
                        while (true) {
                            Runnable runnable = (Runnable) sl6Var.b.poll();
                            if (runnable != null) {
                                runnable.run();
                            } else {
                                for (int i18 = 0; i18 < sparseArray.size(); i18++) {
                                    rl6 rl6Var2 = (rl6) sparseArray.valueAt(i18);
                                    long j6 = currentTimeMillis - rl6Var2.e;
                                    ct3 ct3Var3 = rl6Var2.d;
                                    if (ct3Var3 != null) {
                                        if (j6 > 6000) {
                                            ct3Var3.a();
                                            rl6Var2.d = null;
                                            i10--;
                                            rl6Var2.b();
                                            rl6Var2.e();
                                        } else if (j6 > 1600 && rl6Var2.i && !rl6Var2.j.isEmpty()) {
                                            rl6Var2.b();
                                            rl6Var2.g = rl6Var2.h;
                                        }
                                    }
                                }
                                Thread.sleep(60L);
                                str = null;
                            }
                        }
                    } catch (InterruptedException unused) {
                        for (int i19 = 0; i19 < sparseArray.size(); i19++) {
                            rl6 rl6Var3 = (rl6) sparseArray.valueAt(i19);
                            ct3 ct3Var4 = rl6Var3.d;
                            if (ct3Var4 != null) {
                                ct3Var4.a();
                                rl6Var3.d = null;
                            }
                            rl6Var3.b();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            lk4.e("Dictation: live captions", th);
                            for (int i20 = 0; i20 < sparseArray.size(); i20++) {
                                rl6 rl6Var4 = (rl6) sparseArray.valueAt(i20);
                                ct3 ct3Var5 = rl6Var4.d;
                                if (ct3Var5 != null) {
                                    ct3Var5.a();
                                    rl6Var4.d = null;
                                }
                                rl6Var4.b();
                            }
                            return;
                        } catch (Throwable th2) {
                            for (int i21 = 0; i21 < sparseArray.size(); i21++) {
                                rl6 rl6Var5 = (rl6) sparseArray.valueAt(i21);
                                ct3 ct3Var6 = rl6Var5.d;
                                if (ct3Var6 != null) {
                                    ct3Var6.a();
                                    rl6Var5.d = null;
                                }
                                rl6Var5.b();
                            }
                            throw th2;
                        }
                    }
                }
                for (int i22 = 0; i22 < sparseArray.size(); i22++) {
                    rl6 rl6Var6 = (rl6) sparseArray.valueAt(i22);
                    ct3 ct3Var7 = rl6Var6.d;
                    if (ct3Var7 != null) {
                        ct3Var7.a();
                        rl6Var6.d = null;
                    }
                    rl6Var6.b();
                }
                return;
            case 19:
                ((gvb) this.b).L(ProfileActivity.m3(((mm6) this.c).c));
                return;
            case 20:
                tk8 tk8Var = (tk8) this.b;
                an.g(((hm6) this.c).w);
                if (an.H3()) {
                    Toast.makeText(tk8Var.getContext(), oo6.M0(2131743643, null), 0).show();
                    return;
                }
                return;
            case 21:
                tk8 tk8Var2 = (tk8) this.b;
                mm6 mm6Var = (mm6) this.c;
                long j7 = mm6Var.c;
                fm8 fm8Var = tk8Var2.m0;
                if (j7 != aee.h(fm8Var.g2).e() && ((wm6Var = tk8Var2.l0.E0) == null || j7 != cm3.n(wm6Var.l()))) {
                    if (fm8Var.r3 != null) {
                        for (int i23 = 0; i23 < fm8Var.r3.peers.size(); i23++) {
                            if (j7 != cm3.n(fm8Var.r3.peers.get(i23).peer)) {
                            }
                        }
                    }
                    Context context = tk8Var2.getContext();
                    long j8 = mm6Var.c;
                    kr0 kr0Var = new kr0(tk8Var2, mm6Var, (byte) 5);
                    sa3 sa3Var = new sa3(b);
                    d01 d01Var = new d01(1, (bqd) sa3Var, context, false);
                    d01Var.D();
                    LinearLayout j9 = dd9.j(context, 1);
                    TextView k = dd9.k(context, 1, 20.0f);
                    hrd.X(k, fqd.d5, sa3Var);
                    k.setTypeface(an.o());
                    k.setText(oo6.M0(2131751419, null));
                    j9.addView(k, hyg.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
                    mr5 mr5Var = new mr5(context, sa3Var);
                    mr5Var.setText(oo6.M0(2131751516, null));
                    j9.addView(mr5Var, hyg.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                    zk2 zk2Var = new zk2(4, 21, sa3Var, context, true);
                    vk2 checkBoxRound = zk2Var.getCheckBoxRound();
                    int i24 = fqd.P6;
                    int i25 = fqd.a7;
                    int i26 = fqd.e7;
                    checkBoxRound.b(i24, i25, i26);
                    zk2Var.e(oo6.M0(2131751425, null), null, false, true, false);
                    zk2Var.setOnClickListener(new mf(zk2Var, b));
                    int i27 = fqd.c6;
                    f3a d0 = fqd.d0(fqd.u0(i27, sa3Var), 2, -1);
                    drd M = hrd.M(i27);
                    zk2Var.setBackground(d0);
                    hrd.j(zk2Var, d0, null, M, sa3Var);
                    j9.addView(zk2Var, hyg.o(-1, -2));
                    zk2 zk2Var2 = new zk2(4, 21, sa3Var, context, true);
                    zk2Var2.getCheckBoxRound().b(i24, i25, i26);
                    zk2Var2.e(oo6.a0(null, null, 2131751510, cm3.k(aee.w0, j8)), null, false, true, false);
                    zk2Var2.setOnClickListener(new mf(zk2Var2, (byte) 3));
                    f3a d02 = fqd.d0(fqd.u0(i27, sa3Var), 2, -1);
                    drd M2 = hrd.M(i27);
                    zk2Var2.setBackground(d02);
                    hrd.j(zk2Var2, d02, null, M2, sa3Var);
                    j9.addView(zk2Var2, hyg.o(-1, -2));
                    zk2 zk2Var3 = new zk2(4, 21, sa3Var, context, true);
                    zk2Var3.getCheckBoxRound().b(i24, i25, i26);
                    zk2Var3.e(oo6.a0(null, null, 2131751491, cm3.k(aee.w0, j8)), null, false, false, false);
                    zk2Var3.setOnClickListener(new mf(zk2Var3, (byte) 4));
                    f3a d03 = fqd.d0(fqd.u0(i27, sa3Var), 2, -1);
                    drd M3 = hrd.M(i27);
                    zk2Var3.setBackground(d03);
                    hrd.j(zk2Var3, d03, null, M3, sa3Var);
                    j9.addView(zk2Var3, hyg.o(-1, -2));
                    ond ondVar = new ond(context, sa3Var);
                    ondVar.setBackgroundColor(-16777216);
                    ondVar.setFixedSize(12);
                    j9.addView(ondVar, hyg.o(-1, -2));
                    FrameLayout frameLayout = new FrameLayout(context);
                    y71 y71Var = new y71(sa3Var, context, true);
                    y71Var.i(oo6.M0(2131751436, null), false, true);
                    y71Var.setOnClickListener(new hj(zk2Var, zk2Var2, zk2Var3, kr0Var, d01Var, (byte) 8));
                    frameLayout.addView(y71Var, hyg.d(-1, 48.0f, q28.D1, 16.0f, 16.0f, 16.0f, 16.0f));
                    j9.addView(frameLayout, hyg.o(-1, -2));
                    d01Var.Q = j9;
                    d01Var.show();
                    return;
                }
                jed jedVar = new jed();
                jedVar.call = tk8Var2.S;
                jedVar.messages.add(Integer.valueOf(mm6Var.a));
                ConnectionsManager.getInstance(tk8Var2.R).sendRequest(jedVar, null);
                tk8Var2.b(mm6Var.a);
                return;
            case 22:
                wm6 wm6Var2 = (wm6) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                int size3 = arrayList3.size();
                int i28 = 0;
                while (i28 < size3) {
                    Object obj = arrayList3.get(i28);
                    i28++;
                    bbc bbcVar = (bbc) obj;
                    q28.f(wm6Var2.e).k(q28.I2, Long.valueOf(bbcVar.call.id), bbcVar, Boolean.TRUE);
                }
                return;
            case 23:
                vp6 vp6Var = (vp6) this.b;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.c;
                if (gLSurfaceView.getWidth() == 0 || gLSurfaceView.getHeight() == 0) {
                    return;
                }
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect((gLSurfaceView.getHeight() * gLSurfaceView.getWidth()) << 2);
                GLES20.glReadPixels(0, 0, gLSurfaceView.getWidth(), gLSurfaceView.getHeight(), 6408, 5121, allocateDirect);
                Bitmap createBitmap = Bitmap.createBitmap(gLSurfaceView.getWidth(), gLSurfaceView.getHeight(), Bitmap.Config.ARGB_8888);
                createBitmap.copyPixelsFromBuffer(allocateDirect);
                Matrix matrix = new Matrix();
                matrix.preScale(1.0f, -1.0f);
                Bitmap createBitmap2 = Bitmap.createBitmap(createBitmap, 0, 0, createBitmap.getWidth(), createBitmap.getHeight(), matrix, false);
                createBitmap.recycle();
                an.h3(new a56((Object) vp6Var, (Object) createBitmap2, (Object) gLSurfaceView, (byte) 21));
                return;
            case 24:
                vp6 vp6Var2 = (vp6) this.b;
                iq6 iq6Var = (iq6) this.c;
                vp6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                vp6Var2.p0(iq6Var.f);
                vp6Var2.y = false;
                return;
            case 25:
                ((EditText) this.b).removeTextChangedListener((f10) this.c);
                return;
            case 26:
                hs6 hs6Var = (hs6) this.b;
                Runnable runnable2 = (Runnable) this.c;
                es6 es6Var = hs6Var.a;
                int i29 = 0;
                while (true) {
                    vo2[] vo2VarArr = es6Var.f;
                    if (i29 >= vo2VarArr.length) {
                        runnable2.run();
                        es6Var.e = false;
                        return;
                    } else {
                        vo2VarArr[i29].E(0.0f);
                        i29++;
                    }
                }
            case 27:
                ps6 ps6Var = (ps6) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                vu6 vu6Var = ps6Var.H;
                vu6Var.O1(false, false);
                an.x1(ps6Var.a);
                vu6Var.S1((TLRPC.TL_auth_authorization) tLObject4, false);
                return;
            case 28:
                ps6 ps6Var2 = (ps6) this.b;
                String str15 = (String) this.c;
                f5c f5cVar = ps6Var2.n.current_algo;
                boolean z2 = f5cVar instanceof g5c;
                byte[] c2 = z2 ? o4h.c(an.k1(str15), (g5c) f5cVar) : null;
                ns6 ns6Var = new ns6(ps6Var2, b);
                if (z2) {
                    TL_account.Password password2 = ps6Var2.n;
                    w2c d4 = o4h.d(c2, password2.srp_id, password2.srp_B, (g5c) f5cVar);
                    if (d4 == null) {
                        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                        tL_error2.text = "PASSWORD_HASH_INVALID";
                        ns6Var.run(null, tL_error2);
                        return;
                    } else {
                        avc avcVar = new avc();
                        avcVar.password = d4;
                        i6 = ((e) ps6Var2.H).currentAccount;
                        ConnectionsManager.getInstance(i6).sendRequest(avcVar, ns6Var, 10);
                        return;
                    }
                }
                return;
            default:
                ht6 ht6Var = (ht6) this.b;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) this.c;
                ht6Var.U.O1(false, false);
                an.x1(ht6Var.U.fragmentView.findFocus());
                ht6Var.U.S1((TLRPC.TL_auth_authorization) auth_authorization, true);
                TLRPC.FileLocation fileLocation = ht6Var.T;
                if (fileLocation != null) {
                    Utilities.f.b(new bt6(ht6Var, fileLocation, b2));
                    return;
                }
                return;
        }
    }
}
