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
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class m66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ m66(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x04e9 A[Catch: all -> 0x0582, InterruptedException -> 0x05c4, TryCatch #3 {InterruptedException -> 0x05c4, all -> 0x0582, blocks: (B:66:0x03c9, B:68:0x03cd, B:70:0x03d7, B:71:0x03e1, B:73:0x03e9, B:75:0x03ff, B:77:0x0406, B:80:0x040c, B:83:0x0412, B:85:0x041a, B:87:0x0430, B:89:0x0434, B:90:0x0442, B:91:0x044b, B:98:0x0483, B:99:0x0485, B:105:0x0490, B:107:0x0494, B:109:0x049d, B:111:0x04a8, B:113:0x04b0, B:115:0x04cf, B:117:0x04de, B:118:0x04e5, B:120:0x04e9, B:124:0x04f1, B:126:0x04fc, B:127:0x0503, B:136:0x0456, B:138:0x046e, B:146:0x0509, B:148:0x0513, B:151:0x0518, B:153:0x051e, B:157:0x0532, B:162:0x0547, B:164:0x054b, B:166:0x0553, B:159:0x055a, B:173:0x055d), top: B:65:0x03c9 }] */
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
        wg6 wg6Var;
        byte b = 2;
        String str = null;
        switch (this.a) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.b;
                String str2 = (String) this.c;
                byte b2 = 29;
                if (str2.trim().toLowerCase().length() == 0) {
                    nm.h3(new va5(languageSelectActivity, new ArrayList(), b2));
                    return;
                }
                System.currentTimeMillis();
                ArrayList arrayList = new ArrayList();
                int size = languageSelectActivity.h.size();
                for (int i6 = 0; i6 < size; i6++) {
                    cj6 cj6Var = (cj6) languageSelectActivity.h.get(i6);
                    if (cj6Var.a.toLowerCase().startsWith(str2) || cj6Var.b.toLowerCase().startsWith(str2)) {
                        arrayList.add(cj6Var);
                    }
                }
                int size2 = languageSelectActivity.f.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    cj6 cj6Var2 = (cj6) languageSelectActivity.f.get(i7);
                    if (cj6Var2.a.toLowerCase().startsWith(str2) || cj6Var2.b.toLowerCase().startsWith(str2)) {
                        arrayList.add(cj6Var2);
                    }
                }
                nm.h3(new va5(languageSelectActivity, arrayList, b2));
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                String str3 = LaunchActivity.I1;
                if (!(tLObject instanceof t6d)) {
                    launchActivity.G0(qk.K(launchActivity, fj6.M0(2131752659, null), fj6.M0(2131752655, null)));
                    return;
                }
                t6d t6dVar = (t6d) tLObject;
                mk7.w1(launchActivity.S).o4(t6dVar.users, false);
                mk7.w1(launchActivity.S).h4(t6dVar.chats, false);
                cn7.c0(launchActivity.S).s1(t6dVar.users, t6dVar.chats, true, true);
                Bundle bundle = new Bundle();
                ukc ukcVar = t6dVar.peer;
                if (ukcVar instanceof llc) {
                    bundle.putLong("user_id", ukcVar.user_id);
                } else if ((ukcVar instanceof jlc) || (ukcVar instanceof hlc)) {
                    bundle.putLong("chat_id", ukcVar.channel_id);
                }
                yv1 yv1Var = new yv1(bundle);
                yv1Var.Ra = t6dVar;
                launchActivity.v0(yv1Var, false, true);
                return;
            case 2:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                ndd nddVar = (ndd) this.c;
                String str4 = LaunchActivity.I1;
                mk7.w1(launchActivity2.S).o4(nddVar.users, false);
                xr0 b3 = xr0.b(launchActivity2.S);
                long j2 = nddVar.bot_id;
                b3.c(j2, j2, nddVar.query_id, false);
                return;
            case 3:
                v8 v8Var = (v8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                String str5 = LaunchActivity.I1;
                qk.r0(v8Var, fj6.M0(2131753848, null), fj6.M0(2131751028, null) + "\n" + tL_error.text, null);
                return;
            case 4:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                o41 o41Var = (o41) this.c;
                String str6 = LaunchActivity.I1;
                if (launchActivity3.U || !LaunchActivity.M1) {
                    return;
                }
                o41Var.j();
                return;
            case 5:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                fd3 fd3Var = (fd3) this.c;
                String str7 = LaunchActivity.I1;
                launchActivity4.s0.getView().setVisibility(4);
                if (nm.S1()) {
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
                if (fd3Var != null) {
                    fd3Var.run();
                    return;
                }
                return;
            case 6:
                LaunchActivity launchActivity5 = (LaunchActivity) this.b;
                j6d j6dVar = (j6d) this.c;
                String str8 = LaunchActivity.I1;
                launchActivity5.l0(j6dVar);
                return;
            case 7:
                LaunchActivity launchActivity6 = (LaunchActivity) this.b;
                ooe ooeVar = (ooe) this.c;
                String str9 = LaunchActivity.I1;
                launchActivity6.u0(ooeVar);
                return;
            case 8:
                LaunchActivity launchActivity7 = (LaunchActivity) this.b;
                e21 e21Var = (e21) this.c;
                String str10 = LaunchActivity.I1;
                launchActivity7.S0 = null;
                launchActivity7.T0 = null;
                launchActivity7.U0 = null;
                launchActivity7.V0 = null;
                launchActivity7.Y0 = null;
                launchActivity7.W0 = null;
                if (e21Var != null) {
                    e21Var.b();
                    return;
                }
                return;
            case 9:
                e21 e21Var2 = (e21) this.b;
                ze zeVar = (ze) this.c;
                String str11 = LaunchActivity.I1;
                if (e21Var2 != null) {
                    e21Var2.b();
                }
                zeVar.dismiss();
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
                kb6 kb6Var = (kb6) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList2 = kb6Var.c2;
                ch9 ch9Var = kb6Var.m1;
                if (tLObject2 != null) {
                    arrayList2.clear();
                    arrayList2.addAll(((pdd) tLObject2).chats);
                    kb6Var.C2 = false;
                    kb6Var.D2.b(kb6Var.h2 + 4);
                    int i8 = 0;
                    while (true) {
                        if (i8 >= ch9Var.getChildCount()) {
                            i2 = 0;
                        } else if (ch9Var.getChildAt(i8) instanceof ib6) {
                            i2 = ch9Var.getChildAt(i8).getTop();
                        } else {
                            i8++;
                        }
                    }
                    kb6Var.t1();
                    if (kb6Var.f2 >= 0 && i2 != 0) {
                        ((xb6) ch9Var.getLayoutManager()).g1(kb6Var.f2 + 1, i2);
                    }
                }
                int max = Math.max(arrayList2.size(), kb6Var.G2.b);
                kb6Var.r2.j(max, false);
                kb6Var.r2.setBagePosition(max / kb6Var.G2.c);
                hb6 hb6Var = kb6Var.r2;
                hb6Var.L = true;
                hb6Var.requestLayout();
                return;
            case 12:
                ((kb6) this.b).U0((jh6) this.c, true);
                return;
            case 13:
                dd6 dd6Var = (dd6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                dd6Var.c();
                if (tLObject3 != null) {
                    dd6Var.a.l0((j6d) tLObject3);
                    return;
                }
                return;
            case 14:
                dd6 dd6Var2 = (dd6) this.b;
                if (((bb5) this.c).j()) {
                    eu2.v(null, 2131742338, dd6.d(), R.raw.error, 36);
                    return;
                } else {
                    dd6Var2.v(new xvf(false), false);
                    return;
                }
            case 15:
                ((FiltersSetupActivity) this.c).k0(((dd6) this.b).a.O());
                return;
            case 16:
                jd6 jd6Var = (jd6) this.b;
                if (jd6Var.T0 == ((pd6) this.c)) {
                    jd6Var.performLongClick();
                    jd6Var.T0 = null;
                    jd6Var.R0.e(true);
                    return;
                }
                return;
            case 17:
                ((ld6) this.b).m((uh6) this.c, false);
                return;
            case 18:
                sf6 sf6Var = (sf6) this.b;
                cl2 cl2Var = (cl2) this.c;
                sf6Var.getClass();
                DictationAsr.n0();
                SparseArray sparseArray = new SparseArray();
                int i9 = 0;
                while (sf6Var.d) {
                    try {
                        byte[] readIncomingAudio = NativeInstance.readIncomingAudio();
                        long currentTimeMillis = System.currentTimeMillis();
                        if (readIncomingAudio != null) {
                            ByteBuffer order = ByteBuffer.wrap(readIncomingAudio).order(ByteOrder.LITTLE_ENDIAN);
                            while (order.remaining() >= 8) {
                                int i10 = order.getInt();
                                int i11 = order.getInt() << 1;
                                int position = order.position();
                                if (i11 <= order.remaining()) {
                                    order.position(position + i11);
                                    if (i10 != 0 || ((sharedInstance = VoIPService.getSharedInstance()) != null && !sharedInstance.isMicMute())) {
                                        rf6 rf6Var = (rf6) sparseArray.get(i10);
                                        if (rf6Var == null) {
                                            rf6Var = new rf6(sf6Var, i10);
                                            i4 = i11;
                                            long j3 = sf6Var.f;
                                            i3 = i9;
                                            sf6Var.f = j3 + 1;
                                            rf6Var.f = j3;
                                            if (i10 == 0 && sf6Var.c) {
                                                ExecutorService executorService = DictationLid.a;
                                                rf6Var.k = mk7.g1().getString("tinylid_lang", str);
                                            }
                                            sparseArray.put(i10, rf6Var);
                                        } else {
                                            i3 = i9;
                                            i4 = i11;
                                        }
                                        int i12 = i4 / 2;
                                        if (i12 == 0) {
                                            sqrt = 0.0f;
                                        } else {
                                            double d = 0.0d;
                                            for (int i13 = 0; i13 < i12; i13++) {
                                                int i14 = (i13 << 1) + position;
                                                double d2 = d;
                                                double d3 = (short) ((readIncomingAudio[i14] & 255) | (readIncomingAudio[i14 + 1] << 8));
                                                d = (d3 * d3) + d2;
                                            }
                                            sqrt = (float) Math.sqrt(d / i12);
                                        }
                                        boolean z = sqrt >= 400.0f;
                                        if (z) {
                                            rf6Var.e = currentTimeMillis;
                                        }
                                        if (rf6Var.d == null) {
                                            i9 = i3;
                                            if (z && i9 < 4) {
                                                String str14 = rf6Var.k;
                                                cl2 A0 = str14 != null ? DictationAsr.A0(str14, cl2Var, false) : null;
                                                if (A0 == null || !DictationAsr.S((yp3) A0.b)) {
                                                    A0 = cl2Var;
                                                }
                                                dq3 c = dq3.c(A0, rf6Var);
                                                rf6Var.d = c;
                                                if (c != null) {
                                                    int i15 = i9 + 1;
                                                    rf6Var.h = 0;
                                                    rf6Var.g = 0;
                                                    rf6Var.e();
                                                    rf6Var.c(0, rf6Var.c, rf6Var.b);
                                                    dq3 dq3Var = rf6Var.d;
                                                    byte[] bArr = rf6Var.b;
                                                    int i16 = rf6Var.c;
                                                    j = 0;
                                                    long j4 = dq3Var.c;
                                                    if (j4 != 0) {
                                                        i5 = i15;
                                                        nativeSessionPush2 = DictationAsr.nativeSessionPush(j4, bArr, 0, i16);
                                                        dq3Var.b(nativeSessionPush2);
                                                    } else {
                                                        i5 = i15;
                                                    }
                                                    rf6Var.c = 0;
                                                    i9 = i5;
                                                    if (rf6Var.d == null) {
                                                        rf6Var.d(position, i4, readIncomingAudio);
                                                        str = null;
                                                    }
                                                }
                                            }
                                            j = 0;
                                            if (rf6Var.d == null) {
                                            }
                                        } else {
                                            i9 = i3;
                                            j = 0;
                                        }
                                        rf6Var.c(position, i4, readIncomingAudio);
                                        dq3 dq3Var2 = rf6Var.d;
                                        long j5 = dq3Var2.c;
                                        if (j5 != j) {
                                            nativeSessionPush = DictationAsr.nativeSessionPush(j5, readIncomingAudio, position, i4);
                                            dq3Var2.b(nativeSessionPush);
                                        }
                                        rf6Var.a();
                                        str = null;
                                    }
                                }
                            }
                        }
                        while (true) {
                            Runnable runnable = (Runnable) sf6Var.b.poll();
                            if (runnable != null) {
                                runnable.run();
                            } else {
                                for (int i17 = 0; i17 < sparseArray.size(); i17++) {
                                    rf6 rf6Var2 = (rf6) sparseArray.valueAt(i17);
                                    long j6 = currentTimeMillis - rf6Var2.e;
                                    dq3 dq3Var3 = rf6Var2.d;
                                    if (dq3Var3 != null) {
                                        if (j6 > 6000) {
                                            dq3Var3.a();
                                            rf6Var2.d = null;
                                            i9--;
                                            rf6Var2.b();
                                            rf6Var2.e();
                                        } else if (j6 > 1600 && rf6Var2.i && !rf6Var2.j.isEmpty()) {
                                            rf6Var2.b();
                                            rf6Var2.g = rf6Var2.h;
                                        }
                                    }
                                }
                                Thread.sleep(60L);
                                str = null;
                            }
                        }
                    } catch (InterruptedException unused) {
                        for (int i18 = 0; i18 < sparseArray.size(); i18++) {
                            rf6 rf6Var3 = (rf6) sparseArray.valueAt(i18);
                            dq3 dq3Var4 = rf6Var3.d;
                            if (dq3Var4 != null) {
                                dq3Var4.a();
                                rf6Var3.d = null;
                            }
                            rf6Var3.b();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            ug4.e("Dictation: live captions", th);
                            for (int i19 = 0; i19 < sparseArray.size(); i19++) {
                                rf6 rf6Var4 = (rf6) sparseArray.valueAt(i19);
                                dq3 dq3Var5 = rf6Var4.d;
                                if (dq3Var5 != null) {
                                    dq3Var5.a();
                                    rf6Var4.d = null;
                                }
                                rf6Var4.b();
                            }
                            return;
                        } catch (Throwable th2) {
                            for (int i20 = 0; i20 < sparseArray.size(); i20++) {
                                rf6 rf6Var5 = (rf6) sparseArray.valueAt(i20);
                                dq3 dq3Var6 = rf6Var5.d;
                                if (dq3Var6 != null) {
                                    dq3Var6.a();
                                    rf6Var5.d = null;
                                }
                                rf6Var5.b();
                            }
                            throw th2;
                        }
                    }
                }
                for (int i21 = 0; i21 < sparseArray.size(); i21++) {
                    rf6 rf6Var6 = (rf6) sparseArray.valueAt(i21);
                    dq3 dq3Var7 = rf6Var6.d;
                    if (dq3Var7 != null) {
                        dq3Var7.a();
                        rf6Var6.d = null;
                    }
                    rf6Var6.b();
                }
                return;
            case 19:
                ((lmb) this.b).L(ProfileActivity.m3(((mg6) this.c).c));
                return;
            case 20:
                if8 if8Var = (if8) this.b;
                nm.g(((hg6) this.c).w);
                if (nm.H3()) {
                    Toast.makeText(if8Var.getContext(), fj6.M0(2131743609, null), 0).show();
                    return;
                }
                return;
            case 21:
                if8 if8Var2 = (if8) this.b;
                mg6 mg6Var = (mg6) this.c;
                long j7 = mg6Var.c;
                tg8 tg8Var = if8Var2.m0;
                if (j7 != t9f.h(tg8Var.g2).e() && ((wg6Var = if8Var2.l0.E0) == null || j7 != gj3.n(wg6Var.l()))) {
                    if (tg8Var.r3 != null) {
                        for (int i22 = 0; i22 < tg8Var.r3.peers.size(); i22++) {
                            if (j7 != gj3.n(tg8Var.r3.peers.get(i22).peer)) {
                            }
                        }
                    }
                    Context context = if8Var2.getContext();
                    long j8 = mg6Var.c;
                    mq0 mq0Var = new mq0(if8Var2, mg6Var, (byte) 5);
                    x73 x73Var = new x73(b);
                    dz0 dz0Var = new dz0(1, (ule) x73Var, context, false);
                    dz0Var.D();
                    LinearLayout j9 = y69.j(context, 1);
                    TextView k = y69.k(context, 1, 20.0f);
                    ane.X(k, yle.d5, x73Var);
                    k.setTypeface(nm.o());
                    k.setText(fj6.M0(2131751419, null));
                    j9.addView(k, euh.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
                    bm5 bm5Var = new bm5(context, x73Var);
                    bm5Var.setText(fj6.M0(2131751516, null));
                    j9.addView(bm5Var, euh.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                    oi2 oi2Var = new oi2(4, 21, x73Var, context, true);
                    ki2 checkBoxRound = oi2Var.getCheckBoxRound();
                    int i23 = yle.P6;
                    int i24 = yle.a7;
                    int i25 = yle.e7;
                    checkBoxRound.b(i23, i24, i25);
                    oi2Var.e(fj6.M0(2131751425, null), null, false, true, false);
                    oi2Var.setOnClickListener(new aj(oi2Var, b));
                    int i26 = yle.c6;
                    qw9 d0 = yle.d0(yle.u0(i26, x73Var), 2, -1);
                    wme M = ane.M(i26);
                    oi2Var.setBackground(d0);
                    ane.j(oi2Var, d0, null, M, x73Var);
                    j9.addView(oi2Var, euh.o(-1, -2));
                    oi2 oi2Var2 = new oi2(4, 21, x73Var, context, true);
                    oi2Var2.getCheckBoxRound().b(i23, i24, i25);
                    oi2Var2.e(fj6.a0(null, null, 2131751510, gj3.k(t9f.w0, j8)), null, false, true, false);
                    oi2Var2.setOnClickListener(new aj(oi2Var2, (byte) 3));
                    qw9 d02 = yle.d0(yle.u0(i26, x73Var), 2, -1);
                    wme M2 = ane.M(i26);
                    oi2Var2.setBackground(d02);
                    ane.j(oi2Var2, d02, null, M2, x73Var);
                    j9.addView(oi2Var2, euh.o(-1, -2));
                    oi2 oi2Var3 = new oi2(4, 21, x73Var, context, true);
                    oi2Var3.getCheckBoxRound().b(i23, i24, i25);
                    oi2Var3.e(fj6.a0(null, null, 2131751491, gj3.k(t9f.w0, j8)), null, false, false, false);
                    oi2Var3.setOnClickListener(new aj(oi2Var3, (byte) 4));
                    qw9 d03 = yle.d0(yle.u0(i26, x73Var), 2, -1);
                    wme M3 = ane.M(i26);
                    oi2Var3.setBackground(d03);
                    ane.j(oi2Var3, d03, null, M3, x73Var);
                    j9.addView(oi2Var3, euh.o(-1, -2));
                    fje fjeVar = new fje(context, x73Var);
                    fjeVar.setBackgroundColor(-16777216);
                    fjeVar.setFixedSize(12);
                    j9.addView(fjeVar, euh.o(-1, -2));
                    FrameLayout frameLayout = new FrameLayout(context);
                    w61 w61Var = new w61(x73Var, context, true);
                    w61Var.i(fj6.M0(2131751436, null), false, true);
                    w61Var.setOnClickListener(new yi(oi2Var, oi2Var2, oi2Var3, mq0Var, dz0Var, (byte) 8));
                    frameLayout.addView(w61Var, euh.d(-1, 48.0f, ex7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
                    j9.addView(frameLayout, euh.o(-1, -2));
                    dz0Var.Q = j9;
                    dz0Var.show();
                    return;
                }
                oae oaeVar = new oae();
                oaeVar.call = if8Var2.S;
                oaeVar.messages.add(Integer.valueOf(mg6Var.a));
                ConnectionsManager.getInstance(if8Var2.R).sendRequest(oaeVar, null);
                if8Var2.b(mg6Var.a);
                return;
            case 22:
                wg6 wg6Var2 = (wg6) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                int size3 = arrayList3.size();
                int i27 = 0;
                while (i27 < size3) {
                    Object obj = arrayList3.get(i27);
                    i27++;
                    eyc eycVar = (eyc) obj;
                    ex7.f(wg6Var2.e).k(ex7.I2, Long.valueOf(eycVar.call.id), eycVar, Boolean.TRUE);
                }
                return;
            case 23:
                ske skeVar = (ske) this.b;
                String str15 = (String) this.c;
                int i28 = LocalTranslate.a;
                skeVar.presentFragment(new a4f(str15));
                return;
            case 24:
                ei6 ei6Var = (ei6) this.b;
                yy5 yy5Var = (yy5) this.c;
                int i29 = LocalTranslate.a;
                ei6Var.n = true;
                if (ei6Var.r) {
                    nm.r(ei6Var);
                }
                ei6Var.r = false;
                yy5Var.run();
                return;
            case 25:
                lk6 lk6Var = (lk6) this.b;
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
                nm.h3(new hz5(lk6Var, createBitmap2, gLSurfaceView, (byte) 22));
                return;
            case 26:
                lk6 lk6Var2 = (lk6) this.b;
                yk6 yk6Var = (yk6) this.c;
                lk6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                lk6Var2.p0(yk6Var.f);
                lk6Var2.y = false;
                return;
            case 27:
                ((EditText) this.b).removeTextChangedListener((q00) this.c);
                return;
            case 28:
                vm6 vm6Var = (vm6) this.b;
                Runnable runnable2 = (Runnable) this.c;
                tm6 tm6Var = vm6Var.a;
                int i30 = 0;
                while (true) {
                    im2[] im2VarArr = tm6Var.f;
                    if (i30 >= im2VarArr.length) {
                        runnable2.run();
                        tm6Var.e = false;
                        return;
                    } else {
                        im2VarArr[i30].E(0.0f);
                        i30++;
                    }
                }
            default:
                en6 en6Var = (en6) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                kp6 kp6Var = en6Var.H;
                kp6Var.O1(false, false);
                nm.x1(en6Var.a);
                kp6Var.S1((d8d) tLObject4, false);
                return;
        }
    }
}
