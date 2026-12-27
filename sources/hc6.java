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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hc6(Object obj, Object obj2, byte b) {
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
        ym6 ym6Var;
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
                    no6 no6Var = (no6) languageSelectActivity.h.get(i7);
                    if (no6Var.a.toLowerCase().startsWith(str2) || no6Var.b.toLowerCase().startsWith(str2)) {
                        arrayList.add(no6Var);
                    }
                }
                int size2 = languageSelectActivity.f.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    no6 no6Var2 = (no6) languageSelectActivity.f.get(i8);
                    if (no6Var2.a.toLowerCase().startsWith(str2) || no6Var2.b.toLowerCase().startsWith(str2)) {
                        arrayList.add(no6Var2);
                    }
                }
                an.h3(new xe5(languageSelectActivity, arrayList, b3));
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                String str3 = LaunchActivity.I1;
                if (!(tLObject instanceof TL_account.resolvedBusinessChatLinks)) {
                    launchActivity.G0(dl.K(launchActivity, qo6.M0(2131752659, null), qo6.M0(2131752655, null)));
                    return;
                }
                TL_account.resolvedBusinessChatLinks resolvedbusinesschatlinks = (TL_account.resolvedBusinessChatLinks) tLObject;
                kq7.w1(launchActivity.S).q4(resolvedbusinesschatlinks.users, false);
                kq7.w1(launchActivity.S).j4(resolvedbusinesschatlinks.chats, false);
                at7.b0(launchActivity.S).r1(resolvedbusinesschatlinks.users, resolvedbusinesschatlinks.chats, true, true);
                Bundle bundle = new Bundle();
                TLRPC.Peer peer = resolvedbusinesschatlinks.peer;
                if (peer instanceof TLRPC.TL_peerUser) {
                    bundle.putLong("user_id", peer.user_id);
                } else if ((peer instanceof TLRPC.TL_peerChat) || (peer instanceof TLRPC.TL_peerChannel)) {
                    bundle.putLong("chat_id", peer.channel_id);
                }
                rx1 rx1Var = new rx1(bundle);
                rx1Var.Ra = resolvedbusinesschatlinks;
                launchActivity.v0(rx1Var, false, true);
                return;
            case 2:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                flc flcVar = (flc) this.c;
                String str4 = LaunchActivity.I1;
                kq7.w1(launchActivity2.S).q4(flcVar.users, false);
                vs0 b4 = vs0.b(launchActivity2.S);
                long j2 = flcVar.bot_id;
                b4.c(j2, j2, flcVar.query_id, false);
                return;
            case 3:
                x8 x8Var = (x8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                String str5 = LaunchActivity.I1;
                dl.r0(x8Var, qo6.M0(2131753848, null), qo6.M0(2131751028, null) + "\n" + tL_error.text, null);
                return;
            case 4:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                q51 q51Var = (q51) this.c;
                String str6 = LaunchActivity.I1;
                if (launchActivity3.U || !LaunchActivity.M1) {
                    return;
                }
                q51Var.j();
                return;
            case 5:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                bg3 bg3Var = (bg3) this.c;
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
                if (bg3Var != null) {
                    bg3Var.run();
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
                jud judVar = (jud) this.c;
                String str9 = LaunchActivity.I1;
                launchActivity6.u0(judVar);
                return;
            case 8:
                LaunchActivity launchActivity7 = (LaunchActivity) this.b;
                f31 f31Var = (f31) this.c;
                String str10 = LaunchActivity.I1;
                launchActivity7.S0 = null;
                launchActivity7.T0 = null;
                launchActivity7.U0 = null;
                launchActivity7.V0 = null;
                launchActivity7.Y0 = null;
                launchActivity7.W0 = null;
                if (f31Var != null) {
                    f31Var.b();
                    return;
                }
                return;
            case 9:
                f31 f31Var2 = (f31) this.b;
                df dfVar = (df) this.c;
                String str11 = LaunchActivity.I1;
                if (f31Var2 != null) {
                    f31Var2.b();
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
                kh6 kh6Var = (kh6) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList2 = kh6Var.c2;
                oo9 oo9Var = kh6Var.m1;
                if (tLObject2 != null) {
                    arrayList2.clear();
                    arrayList2.addAll(((hlc) tLObject2).chats);
                    kh6Var.C2 = false;
                    kh6Var.D2.b(kh6Var.h2 + 4);
                    int i9 = 0;
                    while (true) {
                        if (i9 >= oo9Var.getChildCount()) {
                            i2 = 0;
                        } else if (oo9Var.getChildAt(i9) instanceof ih6) {
                            i2 = oo9Var.getChildAt(i9).getTop();
                        } else {
                            i9++;
                        }
                    }
                    kh6Var.t1();
                    if (kh6Var.f2 >= 0 && i2 != 0) {
                        ((xh6) oo9Var.getLayoutManager()).g1(kh6Var.f2 + 1, i2);
                    }
                }
                int max = Math.max(arrayList2.size(), kh6Var.G2.b);
                kh6Var.r2.j(max, false);
                kh6Var.r2.setBagePosition(max / kh6Var.G2.c);
                hh6 hh6Var = kh6Var.r2;
                hh6Var.L = true;
                hh6Var.requestLayout();
                return;
            case 12:
                ((kh6) this.b).U0((ln6) this.c, true);
                return;
            case 13:
                ej6 ej6Var = (ej6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ej6Var.c();
                if (tLObject3 != null) {
                    ej6Var.a.l0((TL_account.Password) tLObject3);
                    return;
                }
                return;
            case 14:
                ej6 ej6Var2 = (ej6) this.b;
                if (((df5) this.c).j()) {
                    sw2.v(null, 2131742373, ej6.d(), R.raw.error, 36);
                    return;
                } else {
                    ej6Var2.v(new r1f(false), false);
                    return;
                }
            case 15:
                ((FiltersSetupActivity) this.c).k0(((ej6) this.b).a.O());
                return;
            case 16:
                kj6 kj6Var = (kj6) this.b;
                if (kj6Var.T0 == ((qj6) this.c)) {
                    kj6Var.performLongClick();
                    kj6Var.T0 = null;
                    kj6Var.R0.e(true);
                    return;
                }
                return;
            case 17:
                ((mj6) this.b).m((wn6) this.c, false);
                return;
            case 18:
                ul6 ul6Var = (ul6) this.b;
                t63 t63Var = (t63) this.c;
                ul6Var.getClass();
                DictationAsr.n0();
                SparseArray sparseArray = new SparseArray();
                int i10 = 0;
                while (ul6Var.d) {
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
                                        tl6 tl6Var = (tl6) sparseArray.get(i11);
                                        if (tl6Var == null) {
                                            tl6Var = new tl6(ul6Var, i11);
                                            i4 = i12;
                                            long j3 = ul6Var.f;
                                            i3 = i10;
                                            ul6Var.f = j3 + 1;
                                            tl6Var.f = j3;
                                            if (i11 == 0 && ul6Var.c) {
                                                ExecutorService executorService = DictationLid.a;
                                                tl6Var.k = kq7.g1().getString("tinylid_lang", str);
                                            }
                                            sparseArray.put(i11, tl6Var);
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
                                            tl6Var.e = currentTimeMillis;
                                        }
                                        if (tl6Var.d == null) {
                                            i10 = i3;
                                            if (z && i10 < 4) {
                                                String str14 = tl6Var.k;
                                                t63 A0 = str14 != null ? DictationAsr.A0(str14, t63Var, false) : null;
                                                if (A0 == null || !DictationAsr.S((ys3) A0.b)) {
                                                    A0 = t63Var;
                                                }
                                                dt3 c = dt3.c(A0, tl6Var);
                                                tl6Var.d = c;
                                                if (c != null) {
                                                    int i16 = i10 + 1;
                                                    tl6Var.h = 0;
                                                    tl6Var.g = 0;
                                                    tl6Var.e();
                                                    tl6Var.c(0, tl6Var.c, tl6Var.b);
                                                    dt3 dt3Var = tl6Var.d;
                                                    byte[] bArr = tl6Var.b;
                                                    int i17 = tl6Var.c;
                                                    j = 0;
                                                    long j4 = dt3Var.c;
                                                    if (j4 != 0) {
                                                        i5 = i16;
                                                        nativeSessionPush2 = DictationAsr.nativeSessionPush(j4, bArr, 0, i17);
                                                        dt3Var.b(nativeSessionPush2);
                                                    } else {
                                                        i5 = i16;
                                                    }
                                                    tl6Var.c = 0;
                                                    i10 = i5;
                                                    if (tl6Var.d == null) {
                                                        tl6Var.d(position, i4, readIncomingAudio);
                                                        str = null;
                                                    }
                                                }
                                            }
                                            j = 0;
                                            if (tl6Var.d == null) {
                                            }
                                        } else {
                                            i10 = i3;
                                            j = 0;
                                        }
                                        tl6Var.c(position, i4, readIncomingAudio);
                                        dt3 dt3Var2 = tl6Var.d;
                                        long j5 = dt3Var2.c;
                                        if (j5 != j) {
                                            nativeSessionPush = DictationAsr.nativeSessionPush(j5, readIncomingAudio, position, i4);
                                            dt3Var2.b(nativeSessionPush);
                                        }
                                        tl6Var.a();
                                        str = null;
                                    }
                                }
                            }
                        }
                        while (true) {
                            Runnable runnable = (Runnable) ul6Var.b.poll();
                            if (runnable != null) {
                                runnable.run();
                            } else {
                                for (int i18 = 0; i18 < sparseArray.size(); i18++) {
                                    tl6 tl6Var2 = (tl6) sparseArray.valueAt(i18);
                                    long j6 = currentTimeMillis - tl6Var2.e;
                                    dt3 dt3Var3 = tl6Var2.d;
                                    if (dt3Var3 != null) {
                                        if (j6 > 6000) {
                                            dt3Var3.a();
                                            tl6Var2.d = null;
                                            i10--;
                                            tl6Var2.b();
                                            tl6Var2.e();
                                        } else if (j6 > 1600 && tl6Var2.i && !tl6Var2.j.isEmpty()) {
                                            tl6Var2.b();
                                            tl6Var2.g = tl6Var2.h;
                                        }
                                    }
                                }
                                Thread.sleep(60L);
                                str = null;
                            }
                        }
                    } catch (InterruptedException unused) {
                        for (int i19 = 0; i19 < sparseArray.size(); i19++) {
                            tl6 tl6Var3 = (tl6) sparseArray.valueAt(i19);
                            dt3 dt3Var4 = tl6Var3.d;
                            if (dt3Var4 != null) {
                                dt3Var4.a();
                                tl6Var3.d = null;
                            }
                            tl6Var3.b();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            mk4.e("Dictation: live captions", th);
                            for (int i20 = 0; i20 < sparseArray.size(); i20++) {
                                tl6 tl6Var4 = (tl6) sparseArray.valueAt(i20);
                                dt3 dt3Var5 = tl6Var4.d;
                                if (dt3Var5 != null) {
                                    dt3Var5.a();
                                    tl6Var4.d = null;
                                }
                                tl6Var4.b();
                            }
                            return;
                        } catch (Throwable th2) {
                            for (int i21 = 0; i21 < sparseArray.size(); i21++) {
                                tl6 tl6Var5 = (tl6) sparseArray.valueAt(i21);
                                dt3 dt3Var6 = tl6Var5.d;
                                if (dt3Var6 != null) {
                                    dt3Var6.a();
                                    tl6Var5.d = null;
                                }
                                tl6Var5.b();
                            }
                            throw th2;
                        }
                    }
                }
                for (int i22 = 0; i22 < sparseArray.size(); i22++) {
                    tl6 tl6Var6 = (tl6) sparseArray.valueAt(i22);
                    dt3 dt3Var7 = tl6Var6.d;
                    if (dt3Var7 != null) {
                        dt3Var7.a();
                        tl6Var6.d = null;
                    }
                    tl6Var6.b();
                }
                return;
            case 19:
                ((ewb) this.b).L(ProfileActivity.m3(((om6) this.c).c));
                return;
            case 20:
                tl8 tl8Var = (tl8) this.b;
                an.g(((jm6) this.c).w);
                if (an.H3()) {
                    Toast.makeText(tl8Var.getContext(), qo6.M0(2131743643, null), 0).show();
                    return;
                }
                return;
            case 21:
                tl8 tl8Var2 = (tl8) this.b;
                om6 om6Var = (om6) this.c;
                long j7 = om6Var.c;
                fn8 fn8Var = tl8Var2.m0;
                if (j7 != mfe.h(fn8Var.g2).e() && ((ym6Var = tl8Var2.l0.E0) == null || j7 != dm3.n(ym6Var.l()))) {
                    if (fn8Var.r3 != null) {
                        for (int i23 = 0; i23 < fn8Var.r3.peers.size(); i23++) {
                            if (j7 != dm3.n(fn8Var.r3.peers.get(i23).peer)) {
                            }
                        }
                    }
                    Context context = tl8Var2.getContext();
                    long j8 = om6Var.c;
                    kr0 kr0Var = new kr0(tl8Var2, om6Var, (byte) 5);
                    ta3 ta3Var = new ta3(b);
                    d01 d01Var = new d01(1, (krd) ta3Var, context, false);
                    d01Var.D();
                    LinearLayout j9 = de9.j(context, 1);
                    TextView k = de9.k(context, 1, 20.0f);
                    qsd.X(k, ord.d5, ta3Var);
                    k.setTypeface(an.o());
                    k.setText(qo6.M0(2131751419, null));
                    j9.addView(k, tzg.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
                    or5 or5Var = new or5(context, ta3Var);
                    or5Var.setText(qo6.M0(2131751516, null));
                    j9.addView(or5Var, tzg.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                    al2 al2Var = new al2(4, 21, ta3Var, context, true);
                    wk2 checkBoxRound = al2Var.getCheckBoxRound();
                    int i24 = ord.P6;
                    int i25 = ord.a7;
                    int i26 = ord.e7;
                    checkBoxRound.b(i24, i25, i26);
                    al2Var.e(qo6.M0(2131751425, null), null, false, true, false);
                    al2Var.setOnClickListener(new mf(al2Var, b));
                    int i27 = ord.c6;
                    e4a d0 = ord.d0(ord.u0(i27, ta3Var), 2, -1);
                    msd M = qsd.M(i27);
                    al2Var.setBackground(d0);
                    qsd.j(al2Var, d0, null, M, ta3Var);
                    j9.addView(al2Var, tzg.o(-1, -2));
                    al2 al2Var2 = new al2(4, 21, ta3Var, context, true);
                    al2Var2.getCheckBoxRound().b(i24, i25, i26);
                    al2Var2.e(qo6.a0(null, null, 2131751510, dm3.k(mfe.w0, j8)), null, false, true, false);
                    al2Var2.setOnClickListener(new mf(al2Var2, (byte) 3));
                    e4a d02 = ord.d0(ord.u0(i27, ta3Var), 2, -1);
                    msd M2 = qsd.M(i27);
                    al2Var2.setBackground(d02);
                    qsd.j(al2Var2, d02, null, M2, ta3Var);
                    j9.addView(al2Var2, tzg.o(-1, -2));
                    al2 al2Var3 = new al2(4, 21, ta3Var, context, true);
                    al2Var3.getCheckBoxRound().b(i24, i25, i26);
                    al2Var3.e(qo6.a0(null, null, 2131751491, dm3.k(mfe.w0, j8)), null, false, false, false);
                    al2Var3.setOnClickListener(new mf(al2Var3, (byte) 4));
                    e4a d03 = ord.d0(ord.u0(i27, ta3Var), 2, -1);
                    msd M3 = qsd.M(i27);
                    al2Var3.setBackground(d03);
                    qsd.j(al2Var3, d03, null, M3, ta3Var);
                    j9.addView(al2Var3, tzg.o(-1, -2));
                    xod xodVar = new xod(context, ta3Var);
                    xodVar.setBackgroundColor(-16777216);
                    xodVar.setFixedSize(12);
                    j9.addView(xodVar, tzg.o(-1, -2));
                    FrameLayout frameLayout = new FrameLayout(context);
                    z71 z71Var = new z71(ta3Var, context, true);
                    z71Var.i(qo6.M0(2131751436, null), false, true);
                    z71Var.setOnClickListener(new hj(al2Var, al2Var2, al2Var3, kr0Var, d01Var, (byte) 8));
                    frameLayout.addView(z71Var, tzg.d(-1, 48.0f, e38.D1, 16.0f, 16.0f, 16.0f, 16.0f));
                    j9.addView(frameLayout, tzg.o(-1, -2));
                    d01Var.Q = j9;
                    d01Var.show();
                    return;
                }
                tfd tfdVar = new tfd();
                tfdVar.call = tl8Var2.S;
                tfdVar.messages.add(Integer.valueOf(om6Var.a));
                ConnectionsManager.getInstance(tl8Var2.R).sendRequest(tfdVar, null);
                tl8Var2.b(om6Var.a);
                return;
            case 22:
                ym6 ym6Var2 = (ym6) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                int size3 = arrayList3.size();
                int i28 = 0;
                while (i28 < size3) {
                    Object obj = arrayList3.get(i28);
                    i28++;
                    jcc jccVar = (jcc) obj;
                    e38.f(ym6Var2.e).k(e38.I2, Long.valueOf(jccVar.call.id), jccVar, Boolean.TRUE);
                }
                return;
            case 23:
                xp6 xp6Var = (xp6) this.b;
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
                an.h3(new c56((Object) xp6Var, (Object) createBitmap2, (Object) gLSurfaceView, (byte) 21));
                return;
            case 24:
                xp6 xp6Var2 = (xp6) this.b;
                kq6 kq6Var = (kq6) this.c;
                xp6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                xp6Var2.p0(kq6Var.f);
                xp6Var2.y = false;
                return;
            case 25:
                ((EditText) this.b).removeTextChangedListener((f10) this.c);
                return;
            case 26:
                js6 js6Var = (js6) this.b;
                Runnable runnable2 = (Runnable) this.c;
                gs6 gs6Var = js6Var.a;
                int i29 = 0;
                while (true) {
                    wo2[] wo2VarArr = gs6Var.f;
                    if (i29 >= wo2VarArr.length) {
                        runnable2.run();
                        gs6Var.e = false;
                        return;
                    } else {
                        wo2VarArr[i29].E(0.0f);
                        i29++;
                    }
                }
            case 27:
                rs6 rs6Var = (rs6) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                xu6 xu6Var = rs6Var.H;
                xu6Var.O1(false, false);
                an.x1(rs6Var.a);
                xu6Var.S1((TLRPC.TL_auth_authorization) tLObject4, false);
                return;
            case 28:
                rs6 rs6Var2 = (rs6) this.b;
                String str15 = (String) this.c;
                n6c n6cVar = rs6Var2.n.current_algo;
                boolean z2 = n6cVar instanceof o6c;
                byte[] c2 = z2 ? c6h.c(an.k1(str15), (o6c) n6cVar) : null;
                ps6 ps6Var = new ps6(rs6Var2, b);
                if (z2) {
                    TL_account.Password password2 = rs6Var2.n;
                    d4c d4 = c6h.d(c2, password2.srp_id, password2.srp_B, (o6c) n6cVar);
                    if (d4 == null) {
                        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                        tL_error2.text = "PASSWORD_HASH_INVALID";
                        ps6Var.run(null, tL_error2);
                        return;
                    } else {
                        iwc iwcVar = new iwc();
                        iwcVar.password = d4;
                        i6 = ((e) rs6Var2.H).currentAccount;
                        ConnectionsManager.getInstance(i6).sendRequest(iwcVar, ps6Var, 10);
                        return;
                    }
                }
                return;
            default:
                jt6 jt6Var = (jt6) this.b;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) this.c;
                jt6Var.U.O1(false, false);
                an.x1(jt6Var.U.fragmentView.findFocus());
                jt6Var.U.S1((TLRPC.TL_auth_authorization) auth_authorization, true);
                TLRPC.FileLocation fileLocation = jt6Var.T;
                if (fileLocation != null) {
                    Utilities.f.b(new dt6(jt6Var, fileLocation, b2));
                    return;
                }
                return;
        }
    }
}
