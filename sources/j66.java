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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j66(Object obj, Object obj2, byte b) {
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
        sg6 sg6Var;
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
                    nm.h3(new va5(languageSelectActivity, new ArrayList(), b3));
                    return;
                }
                System.currentTimeMillis();
                ArrayList arrayList = new ArrayList();
                int size = languageSelectActivity.h.size();
                for (int i7 = 0; i7 < size; i7++) {
                    hi6 hi6Var = (hi6) languageSelectActivity.h.get(i7);
                    if (hi6Var.a.toLowerCase().startsWith(str2) || hi6Var.b.toLowerCase().startsWith(str2)) {
                        arrayList.add(hi6Var);
                    }
                }
                int size2 = languageSelectActivity.f.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    hi6 hi6Var2 = (hi6) languageSelectActivity.f.get(i8);
                    if (hi6Var2.a.toLowerCase().startsWith(str2) || hi6Var2.b.toLowerCase().startsWith(str2)) {
                        arrayList.add(hi6Var2);
                    }
                }
                nm.h3(new va5(languageSelectActivity, arrayList, b3));
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                String str3 = LaunchActivity.I1;
                if (!(tLObject instanceof z3d)) {
                    launchActivity.G0(qk.K(launchActivity, ki6.M0(2131752659, null), ki6.M0(2131752655, null)));
                    return;
                }
                z3d z3dVar = (z3d) tLObject;
                gj7.w1(launchActivity.S).q4(z3dVar.users, false);
                gj7.w1(launchActivity.S).j4(z3dVar.chats, false);
                xl7.b0(launchActivity.S).r1(z3dVar.users, z3dVar.chats, true, true);
                Bundle bundle = new Bundle();
                cic cicVar = z3dVar.peer;
                if (cicVar instanceof tic) {
                    bundle.putLong("user_id", cicVar.user_id);
                } else if ((cicVar instanceof ric) || (cicVar instanceof pic)) {
                    bundle.putLong("chat_id", cicVar.channel_id);
                }
                yv1 yv1Var = new yv1(bundle);
                yv1Var.Ra = z3dVar;
                launchActivity.v0(yv1Var, false, true);
                return;
            case 2:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                tad tadVar = (tad) this.c;
                String str4 = LaunchActivity.I1;
                gj7.w1(launchActivity2.S).q4(tadVar.users, false);
                xr0 b4 = xr0.b(launchActivity2.S);
                long j2 = tadVar.bot_id;
                b4.c(j2, j2, tadVar.query_id, false);
                return;
            case 3:
                v8 v8Var = (v8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                String str5 = LaunchActivity.I1;
                qk.r0(v8Var, ki6.M0(2131753848, null), ki6.M0(2131751028, null) + "\n" + tL_error.text, null);
                return;
            case 4:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                n41 n41Var = (n41) this.c;
                String str6 = LaunchActivity.I1;
                if (launchActivity3.U || !LaunchActivity.M1) {
                    return;
                }
                n41Var.j();
                return;
            case 5:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                ed3 ed3Var = (ed3) this.c;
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
                if (ed3Var != null) {
                    ed3Var.run();
                    return;
                }
                return;
            case 6:
                LaunchActivity launchActivity5 = (LaunchActivity) this.b;
                p3d p3dVar = (p3d) this.c;
                String str8 = LaunchActivity.I1;
                launchActivity5.l0(p3dVar);
                return;
            case 7:
                LaunchActivity launchActivity6 = (LaunchActivity) this.b;
                ple pleVar = (ple) this.c;
                String str9 = LaunchActivity.I1;
                launchActivity6.u0(pleVar);
                return;
            case 8:
                LaunchActivity launchActivity7 = (LaunchActivity) this.b;
                d21 d21Var = (d21) this.c;
                String str10 = LaunchActivity.I1;
                launchActivity7.S0 = null;
                launchActivity7.T0 = null;
                launchActivity7.U0 = null;
                launchActivity7.V0 = null;
                launchActivity7.Y0 = null;
                launchActivity7.W0 = null;
                if (d21Var != null) {
                    d21Var.b();
                    return;
                }
                return;
            case 9:
                d21 d21Var2 = (d21) this.b;
                ze zeVar = (ze) this.c;
                String str11 = LaunchActivity.I1;
                if (d21Var2 != null) {
                    d21Var2.b();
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
                gb6 gb6Var = (gb6) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList2 = gb6Var.c2;
                kf9 kf9Var = gb6Var.m1;
                if (tLObject2 != null) {
                    arrayList2.clear();
                    arrayList2.addAll(((vad) tLObject2).chats);
                    gb6Var.C2 = false;
                    gb6Var.D2.b(gb6Var.h2 + 4);
                    int i9 = 0;
                    while (true) {
                        if (i9 >= kf9Var.getChildCount()) {
                            i2 = 0;
                        } else if (kf9Var.getChildAt(i9) instanceof eb6) {
                            i2 = kf9Var.getChildAt(i9).getTop();
                        } else {
                            i9++;
                        }
                    }
                    gb6Var.t1();
                    if (gb6Var.f2 >= 0 && i2 != 0) {
                        ((tb6) kf9Var.getLayoutManager()).g1(gb6Var.f2 + 1, i2);
                    }
                }
                int max = Math.max(arrayList2.size(), gb6Var.G2.b);
                gb6Var.r2.j(max, false);
                gb6Var.r2.setBagePosition(max / gb6Var.G2.c);
                db6 db6Var = gb6Var.r2;
                db6Var.L = true;
                db6Var.requestLayout();
                return;
            case 12:
                ((gb6) this.b).U0((fh6) this.c, true);
                return;
            case 13:
                zc6 zc6Var = (zc6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                zc6Var.c();
                if (tLObject3 != null) {
                    zc6Var.a.l0((p3d) tLObject3);
                    return;
                }
                return;
            case 14:
                zc6 zc6Var2 = (zc6) this.b;
                if (((za5) this.c).j()) {
                    du2.v(null, 2131742373, zc6.d(), R.raw.error, 36);
                    return;
                } else {
                    zc6Var2.v(new dsf(false), false);
                    return;
                }
            case 15:
                ((FiltersSetupActivity) this.c).k0(((zc6) this.b).a.O());
                return;
            case 16:
                fd6 fd6Var = (fd6) this.b;
                if (fd6Var.T0 == ((ld6) this.c)) {
                    fd6Var.performLongClick();
                    fd6Var.T0 = null;
                    fd6Var.R0.e(true);
                    return;
                }
                return;
            case 17:
                ((hd6) this.b).m((qh6) this.c, false);
                return;
            case 18:
                of6 of6Var = (of6) this.b;
                bl2 bl2Var = (bl2) this.c;
                of6Var.getClass();
                DictationAsr.n0();
                SparseArray sparseArray = new SparseArray();
                int i10 = 0;
                while (of6Var.d) {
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
                                        nf6 nf6Var = (nf6) sparseArray.get(i11);
                                        if (nf6Var == null) {
                                            nf6Var = new nf6(of6Var, i11);
                                            i4 = i12;
                                            long j3 = of6Var.f;
                                            i3 = i10;
                                            of6Var.f = j3 + 1;
                                            nf6Var.f = j3;
                                            if (i11 == 0 && of6Var.c) {
                                                ExecutorService executorService = DictationLid.a;
                                                nf6Var.k = gj7.g1().getString("tinylid_lang", str);
                                            }
                                            sparseArray.put(i11, nf6Var);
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
                                            nf6Var.e = currentTimeMillis;
                                        }
                                        if (nf6Var.d == null) {
                                            i10 = i3;
                                            if (z && i10 < 4) {
                                                String str14 = nf6Var.k;
                                                bl2 A0 = str14 != null ? DictationAsr.A0(str14, bl2Var, false) : null;
                                                if (A0 == null || !DictationAsr.S((xp3) A0.b)) {
                                                    A0 = bl2Var;
                                                }
                                                cq3 c = cq3.c(A0, nf6Var);
                                                nf6Var.d = c;
                                                if (c != null) {
                                                    int i16 = i10 + 1;
                                                    nf6Var.h = 0;
                                                    nf6Var.g = 0;
                                                    nf6Var.e();
                                                    nf6Var.c(0, nf6Var.c, nf6Var.b);
                                                    cq3 cq3Var = nf6Var.d;
                                                    byte[] bArr = nf6Var.b;
                                                    int i17 = nf6Var.c;
                                                    j = 0;
                                                    long j4 = cq3Var.c;
                                                    if (j4 != 0) {
                                                        i5 = i16;
                                                        nativeSessionPush2 = DictationAsr.nativeSessionPush(j4, bArr, 0, i17);
                                                        cq3Var.b(nativeSessionPush2);
                                                    } else {
                                                        i5 = i16;
                                                    }
                                                    nf6Var.c = 0;
                                                    i10 = i5;
                                                    if (nf6Var.d == null) {
                                                        nf6Var.d(position, i4, readIncomingAudio);
                                                        str = null;
                                                    }
                                                }
                                            }
                                            j = 0;
                                            if (nf6Var.d == null) {
                                            }
                                        } else {
                                            i10 = i3;
                                            j = 0;
                                        }
                                        nf6Var.c(position, i4, readIncomingAudio);
                                        cq3 cq3Var2 = nf6Var.d;
                                        long j5 = cq3Var2.c;
                                        if (j5 != j) {
                                            nativeSessionPush = DictationAsr.nativeSessionPush(j5, readIncomingAudio, position, i4);
                                            cq3Var2.b(nativeSessionPush);
                                        }
                                        nf6Var.a();
                                        str = null;
                                    }
                                }
                            }
                        }
                        while (true) {
                            Runnable runnable = (Runnable) of6Var.b.poll();
                            if (runnable != null) {
                                runnable.run();
                            } else {
                                for (int i18 = 0; i18 < sparseArray.size(); i18++) {
                                    nf6 nf6Var2 = (nf6) sparseArray.valueAt(i18);
                                    long j6 = currentTimeMillis - nf6Var2.e;
                                    cq3 cq3Var3 = nf6Var2.d;
                                    if (cq3Var3 != null) {
                                        if (j6 > 6000) {
                                            cq3Var3.a();
                                            nf6Var2.d = null;
                                            i10--;
                                            nf6Var2.b();
                                            nf6Var2.e();
                                        } else if (j6 > 1600 && nf6Var2.i && !nf6Var2.j.isEmpty()) {
                                            nf6Var2.b();
                                            nf6Var2.g = nf6Var2.h;
                                        }
                                    }
                                }
                                Thread.sleep(60L);
                                str = null;
                            }
                        }
                    } catch (InterruptedException unused) {
                        for (int i19 = 0; i19 < sparseArray.size(); i19++) {
                            nf6 nf6Var3 = (nf6) sparseArray.valueAt(i19);
                            cq3 cq3Var4 = nf6Var3.d;
                            if (cq3Var4 != null) {
                                cq3Var4.a();
                                nf6Var3.d = null;
                            }
                            nf6Var3.b();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            tg4.e("Dictation: live captions", th);
                            for (int i20 = 0; i20 < sparseArray.size(); i20++) {
                                nf6 nf6Var4 = (nf6) sparseArray.valueAt(i20);
                                cq3 cq3Var5 = nf6Var4.d;
                                if (cq3Var5 != null) {
                                    cq3Var5.a();
                                    nf6Var4.d = null;
                                }
                                nf6Var4.b();
                            }
                            return;
                        } catch (Throwable th2) {
                            for (int i21 = 0; i21 < sparseArray.size(); i21++) {
                                nf6 nf6Var5 = (nf6) sparseArray.valueAt(i21);
                                cq3 cq3Var6 = nf6Var5.d;
                                if (cq3Var6 != null) {
                                    cq3Var6.a();
                                    nf6Var5.d = null;
                                }
                                nf6Var5.b();
                            }
                            throw th2;
                        }
                    }
                }
                for (int i22 = 0; i22 < sparseArray.size(); i22++) {
                    nf6 nf6Var6 = (nf6) sparseArray.valueAt(i22);
                    cq3 cq3Var7 = nf6Var6.d;
                    if (cq3Var7 != null) {
                        cq3Var7.a();
                        nf6Var6.d = null;
                    }
                    nf6Var6.b();
                }
                return;
            case 19:
                ((qkb) this.b).L(ProfileActivity.m3(((ig6) this.c).c));
                return;
            case 20:
                qd8 qd8Var = (qd8) this.b;
                nm.g(((dg6) this.c).w);
                if (nm.H3()) {
                    Toast.makeText(qd8Var.getContext(), ki6.M0(2131743643, null), 0).show();
                    return;
                }
                return;
            case 21:
                qd8 qd8Var2 = (qd8) this.b;
                ig6 ig6Var = (ig6) this.c;
                long j7 = ig6Var.c;
                bf8 bf8Var = qd8Var2.m0;
                if (j7 != b6f.h(bf8Var.g2).e() && ((sg6Var = qd8Var2.l0.E0) == null || j7 != fj3.n(sg6Var.l()))) {
                    if (bf8Var.r3 != null) {
                        for (int i23 = 0; i23 < bf8Var.r3.peers.size(); i23++) {
                            if (j7 != fj3.n(bf8Var.r3.peers.get(i23).peer)) {
                            }
                        }
                    }
                    Context context = qd8Var2.getContext();
                    long j8 = ig6Var.c;
                    mq0 mq0Var = new mq0(qd8Var2, ig6Var, (byte) 5);
                    w73 w73Var = new w73(b);
                    dz0 dz0Var = new dz0(1, (wie) w73Var, context, false);
                    dz0Var.D();
                    LinearLayout j9 = g59.j(context, 1);
                    TextView k = g59.k(context, 1, 20.0f);
                    cke.X(k, aje.d5, w73Var);
                    k.setTypeface(nm.o());
                    k.setText(ki6.M0(2131751419, null));
                    j9.addView(k, nqh.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
                    zl5 zl5Var = new zl5(context, w73Var);
                    zl5Var.setText(ki6.M0(2131751516, null));
                    j9.addView(zl5Var, nqh.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                    ni2 ni2Var = new ni2(4, 21, w73Var, context, true);
                    ji2 checkBoxRound = ni2Var.getCheckBoxRound();
                    int i24 = aje.P6;
                    int i25 = aje.a7;
                    int i26 = aje.e7;
                    checkBoxRound.b(i24, i25, i26);
                    ni2Var.e(ki6.M0(2131751425, null), null, false, true, false);
                    ni2Var.setOnClickListener(new aj(ni2Var, b));
                    int i27 = aje.c6;
                    wu9 d0 = aje.d0(aje.u0(i27, w73Var), 2, -1);
                    yje M = cke.M(i27);
                    ni2Var.setBackground(d0);
                    cke.j(ni2Var, d0, null, M, w73Var);
                    j9.addView(ni2Var, nqh.o(-1, -2));
                    ni2 ni2Var2 = new ni2(4, 21, w73Var, context, true);
                    ni2Var2.getCheckBoxRound().b(i24, i25, i26);
                    ni2Var2.e(ki6.a0(null, null, 2131751510, fj3.k(b6f.w0, j8)), null, false, true, false);
                    ni2Var2.setOnClickListener(new aj(ni2Var2, (byte) 3));
                    wu9 d02 = aje.d0(aje.u0(i27, w73Var), 2, -1);
                    yje M2 = cke.M(i27);
                    ni2Var2.setBackground(d02);
                    cke.j(ni2Var2, d02, null, M2, w73Var);
                    j9.addView(ni2Var2, nqh.o(-1, -2));
                    ni2 ni2Var3 = new ni2(4, 21, w73Var, context, true);
                    ni2Var3.getCheckBoxRound().b(i24, i25, i26);
                    ni2Var3.e(ki6.a0(null, null, 2131751491, fj3.k(b6f.w0, j8)), null, false, false, false);
                    ni2Var3.setOnClickListener(new aj(ni2Var3, (byte) 4));
                    wu9 d03 = aje.d0(aje.u0(i27, w73Var), 2, -1);
                    yje M3 = cke.M(i27);
                    ni2Var3.setBackground(d03);
                    cke.j(ni2Var3, d03, null, M3, w73Var);
                    j9.addView(ni2Var3, nqh.o(-1, -2));
                    jge jgeVar = new jge(context, w73Var);
                    jgeVar.setBackgroundColor(-16777216);
                    jgeVar.setFixedSize(12);
                    j9.addView(jgeVar, nqh.o(-1, -2));
                    FrameLayout frameLayout = new FrameLayout(context);
                    v61 v61Var = new v61(w73Var, context, true);
                    v61Var.i(ki6.M0(2131751436, null), false, true);
                    v61Var.setOnClickListener(new yi(ni2Var, ni2Var2, ni2Var3, mq0Var, dz0Var, (byte) 8));
                    frameLayout.addView(v61Var, nqh.d(-1, 48.0f, yv7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
                    j9.addView(frameLayout, nqh.o(-1, -2));
                    dz0Var.Q = j9;
                    dz0Var.show();
                    return;
                }
                r7e r7eVar = new r7e();
                r7eVar.call = qd8Var2.S;
                r7eVar.messages.add(Integer.valueOf(ig6Var.a));
                ConnectionsManager.getInstance(qd8Var2.R).sendRequest(r7eVar, null);
                qd8Var2.b(ig6Var.a);
                return;
            case 22:
                sg6 sg6Var2 = (sg6) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                int size3 = arrayList3.size();
                int i28 = 0;
                while (i28 < size3) {
                    Object obj = arrayList3.get(i28);
                    i28++;
                    lvc lvcVar = (lvc) obj;
                    yv7.f(sg6Var2.e).k(yv7.I2, Long.valueOf(lvcVar.call.id), lvcVar, Boolean.TRUE);
                }
                return;
            case 23:
                qj6 qj6Var = (qj6) this.b;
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
                nm.h3(new oz5((Object) qj6Var, (Object) createBitmap2, (Object) gLSurfaceView, (byte) 21));
                return;
            case 24:
                qj6 qj6Var2 = (qj6) this.b;
                dk6 dk6Var = (dk6) this.c;
                qj6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                qj6Var2.p0(dk6Var.f);
                qj6Var2.y = false;
                return;
            case 25:
                ((EditText) this.b).removeTextChangedListener((q00) this.c);
                return;
            case 26:
                bm6 bm6Var = (bm6) this.b;
                Runnable runnable2 = (Runnable) this.c;
                zl6 zl6Var = bm6Var.a;
                int i29 = 0;
                while (true) {
                    hm2[] hm2VarArr = zl6Var.f;
                    if (i29 >= hm2VarArr.length) {
                        runnable2.run();
                        zl6Var.e = false;
                        return;
                    } else {
                        hm2VarArr[i29].E(0.0f);
                        i29++;
                    }
                }
            case 27:
                jm6 jm6Var = (jm6) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                po6 po6Var = jm6Var.H;
                po6Var.O1(false, false);
                nm.x1(jm6Var.a);
                po6Var.S1((j5d) tLObject4, false);
                return;
            case 28:
                jm6 jm6Var2 = (jm6) this.b;
                String str15 = (String) this.c;
                vhc vhcVar = jm6Var2.n.current_algo;
                boolean z2 = vhcVar instanceof whc;
                byte[] c2 = z2 ? qwh.c(nm.k1(str15), (whc) vhcVar) : null;
                hm6 hm6Var = new hm6(jm6Var2, b);
                if (z2) {
                    p3d p3dVar2 = jm6Var2.n;
                    y2c d4 = qwh.d(c2, p3dVar2.srp_id, p3dVar2.srp_B, (whc) vhcVar);
                    if (d4 == null) {
                        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                        tL_error2.text = "PASSWORD_HASH_INVALID";
                        hm6Var.run(null, tL_error2);
                        return;
                    } else {
                        mod modVar = new mod();
                        modVar.password = d4;
                        i6 = ((e) jm6Var2.H).currentAccount;
                        ConnectionsManager.getInstance(i6).sendRequest(modVar, hm6Var, 10);
                        return;
                    }
                }
                return;
            default:
                bn6 bn6Var = (bn6) this.b;
                i5d i5dVar = (i5d) this.c;
                bn6Var.U.O1(false, false);
                nm.x1(bn6Var.U.fragmentView.findFocus());
                bn6Var.U.S1((j5d) i5dVar, true);
                TLRPC.FileLocation fileLocation = bn6Var.T;
                if (fileLocation != null) {
                    Utilities.f.b(new vm6(bn6Var, fileLocation, b2));
                    return;
                }
                return;
        }
    }
}
