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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class b36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b36(Object obj, Object obj2, byte b) {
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
        id6 id6Var;
        byte b = 2;
        String str = null;
        switch (this.a) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.b;
                String str2 = (String) this.c;
                byte b2 = 29;
                if (str2.trim().toLowerCase().length() == 0) {
                    pm.h3(new b85(languageSelectActivity, new ArrayList(), b2));
                    return;
                }
                System.currentTimeMillis();
                ArrayList arrayList = new ArrayList();
                int size = languageSelectActivity.h.size();
                for (int i6 = 0; i6 < size; i6++) {
                    of6 of6Var = (of6) languageSelectActivity.h.get(i6);
                    if (of6Var.a.toLowerCase().startsWith(str2) || of6Var.b.toLowerCase().startsWith(str2)) {
                        arrayList.add(of6Var);
                    }
                }
                int size2 = languageSelectActivity.f.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    of6 of6Var2 = (of6) languageSelectActivity.f.get(i7);
                    if (of6Var2.a.toLowerCase().startsWith(str2) || of6Var2.b.toLowerCase().startsWith(str2)) {
                        arrayList.add(of6Var2);
                    }
                }
                pm.h3(new b85(languageSelectActivity, arrayList, b2));
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                uld uldVar = (uld) this.c;
                String str3 = LaunchActivity.I1;
                gg7.w1(launchActivity.S).o4(uldVar.users, false);
                pr0 b3 = pr0.b(launchActivity.S);
                long j2 = uldVar.bot_id;
                b3.c(j2, j2, uldVar.query_id, false);
                return;
            case 2:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                String str4 = LaunchActivity.I1;
                if (!(tLObject instanceof ved)) {
                    launchActivity2.G0(sk.K(launchActivity2, rf6.M0(2131752659, null), rf6.M0(2131752655, null)));
                    return;
                }
                ved vedVar = (ved) tLObject;
                gg7.w1(launchActivity2.S).o4(vedVar.users, false);
                gg7.w1(launchActivity2.S).h4(vedVar.chats, false);
                wi7.c0(launchActivity2.S).s1(vedVar.users, vedVar.chats, true, true);
                Bundle bundle = new Bundle();
                bnc bncVar = vedVar.peer;
                if (bncVar instanceof wnc) {
                    bundle.putLong("user_id", bncVar.user_id);
                } else if ((bncVar instanceof unc) || (bncVar instanceof snc)) {
                    bundle.putLong("chat_id", bncVar.channel_id);
                }
                wu1 wu1Var = new wu1(bundle);
                wu1Var.Ra = vedVar;
                launchActivity2.v0(wu1Var, false, true);
                return;
            case 3:
                x8 x8Var = (x8) this.b;
                jxb jxbVar = (jxb) this.c;
                String str5 = LaunchActivity.I1;
                sk.r0(x8Var, rf6.M0(2131753848, null), rf6.M0(2131751028, null) + "\n" + jxbVar.text, null);
                return;
            case 4:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                c41 c41Var = (c41) this.c;
                String str6 = LaunchActivity.I1;
                if (launchActivity3.U || !LaunchActivity.M1) {
                    return;
                }
                c41Var.j();
                return;
            case 5:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                led ledVar = (led) this.c;
                String str7 = LaunchActivity.I1;
                launchActivity4.l0(ledVar);
                return;
            case 6:
                LaunchActivity launchActivity5 = (LaunchActivity) this.b;
                qb3 qb3Var = (qb3) this.c;
                String str8 = LaunchActivity.I1;
                launchActivity5.s0.getView().setVisibility(4);
                if (pm.S1()) {
                    ActionBarLayout actionBarLayout = launchActivity5.t0;
                    if (actionBarLayout == null || actionBarLayout.getView() == null || launchActivity5.t0.getView().getVisibility() != 0) {
                        i = 4;
                    } else {
                        i = 4;
                        launchActivity5.t0.getView().setVisibility(4);
                    }
                    ActionBarLayout actionBarLayout2 = launchActivity5.u0;
                    if (actionBarLayout2 != null && actionBarLayout2.getView() != null) {
                        launchActivity5.u0.getView().setVisibility(i);
                    }
                }
                if (qb3Var != null) {
                    qb3Var.run();
                    return;
                }
                return;
            case 7:
                LaunchActivity launchActivity6 = (LaunchActivity) this.b;
                kxe kxeVar = (kxe) this.c;
                String str9 = LaunchActivity.I1;
                launchActivity6.u0(kxeVar);
                return;
            case 8:
                LaunchActivity launchActivity7 = (LaunchActivity) this.b;
                t11 t11Var = (t11) this.c;
                String str10 = LaunchActivity.I1;
                launchActivity7.S0 = null;
                launchActivity7.T0 = null;
                launchActivity7.U0 = null;
                launchActivity7.V0 = null;
                launchActivity7.Y0 = null;
                launchActivity7.W0 = null;
                if (t11Var != null) {
                    t11Var.b();
                    return;
                }
                return;
            case 9:
                t11 t11Var2 = (t11) this.b;
                bf bfVar = (bf) this.c;
                String str11 = LaunchActivity.I1;
                if (t11Var2 != null) {
                    t11Var2.b();
                }
                bfVar.dismiss();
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
                z76 z76Var = (z76) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList2 = z76Var.c2;
                rb9 rb9Var = z76Var.m1;
                if (tLObject2 != null) {
                    arrayList2.clear();
                    arrayList2.addAll(((wld) tLObject2).chats);
                    z76Var.C2 = false;
                    z76Var.D2.b(z76Var.h2 + 4);
                    int i8 = 0;
                    while (true) {
                        if (i8 >= rb9Var.getChildCount()) {
                            i2 = 0;
                        } else if (rb9Var.getChildAt(i8) instanceof x76) {
                            i2 = rb9Var.getChildAt(i8).getTop();
                        } else {
                            i8++;
                        }
                    }
                    z76Var.t1();
                    if (z76Var.f2 >= 0 && i2 != 0) {
                        ((l86) rb9Var.getLayoutManager()).g1(z76Var.f2 + 1, i2);
                    }
                }
                int max = Math.max(arrayList2.size(), z76Var.G2.b);
                z76Var.r2.j(max, false);
                z76Var.r2.setBagePosition(max / z76Var.G2.c);
                w76 w76Var = z76Var.r2;
                w76Var.L = true;
                w76Var.requestLayout();
                return;
            case 12:
                ((z76) this.b).U0((vd6) this.c, true);
                return;
            case 13:
                p96 p96Var = (p96) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                p96Var.c();
                if (tLObject3 != null) {
                    p96Var.a.l0((led) tLObject3);
                    return;
                }
                return;
            case 14:
                p96 p96Var2 = (p96) this.b;
                if (((h85) this.c).j()) {
                    os2.v(null, 2131742336, p96.d(), R.raw.error, 36);
                    return;
                } else {
                    p96Var2.v(new t3g(false), false);
                    return;
                }
            case 15:
                ((FiltersSetupActivity) this.c).j0(((p96) this.b).a.O());
                return;
            case 16:
                v96 v96Var = (v96) this.b;
                if (v96Var.T0 == ((ba6) this.c)) {
                    v96Var.performLongClick();
                    v96Var.T0 = null;
                    v96Var.R0.e(true);
                    return;
                }
                return;
            case 17:
                ((x96) this.b).m((ge6) this.c, false);
                return;
            case 18:
                ec6 ec6Var = (ec6) this.b;
                oh2 oh2Var = (oh2) this.c;
                ec6Var.getClass();
                DictationAsr.n0();
                SparseArray sparseArray = new SparseArray();
                int i9 = 0;
                while (ec6Var.d) {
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
                                        dc6 dc6Var = (dc6) sparseArray.get(i10);
                                        if (dc6Var == null) {
                                            dc6Var = new dc6(ec6Var, i10);
                                            i4 = i11;
                                            long j3 = ec6Var.f;
                                            i3 = i9;
                                            ec6Var.f = j3 + 1;
                                            dc6Var.f = j3;
                                            if (i10 == 0 && ec6Var.c) {
                                                ExecutorService executorService = DictationLid.a;
                                                dc6Var.k = gg7.g1().getString("tinylid_lang", str);
                                            }
                                            sparseArray.put(i10, dc6Var);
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
                                            dc6Var.e = currentTimeMillis;
                                        }
                                        if (dc6Var.d == null) {
                                            i9 = i3;
                                            if (z && i9 < 4) {
                                                String str14 = dc6Var.k;
                                                oh2 A0 = str14 != null ? DictationAsr.A0(str14, oh2Var, false) : null;
                                                if (A0 == null || !DictationAsr.S((io3) A0.b)) {
                                                    A0 = oh2Var;
                                                }
                                                no3 c = no3.c(A0, dc6Var);
                                                dc6Var.d = c;
                                                if (c != null) {
                                                    int i15 = i9 + 1;
                                                    dc6Var.h = 0;
                                                    dc6Var.g = 0;
                                                    dc6Var.e();
                                                    dc6Var.c(0, dc6Var.c, dc6Var.b);
                                                    no3 no3Var = dc6Var.d;
                                                    byte[] bArr = dc6Var.b;
                                                    int i16 = dc6Var.c;
                                                    j = 0;
                                                    long j4 = no3Var.c;
                                                    if (j4 != 0) {
                                                        i5 = i15;
                                                        nativeSessionPush2 = DictationAsr.nativeSessionPush(j4, bArr, 0, i16);
                                                        no3Var.b(nativeSessionPush2);
                                                    } else {
                                                        i5 = i15;
                                                    }
                                                    dc6Var.c = 0;
                                                    i9 = i5;
                                                    if (dc6Var.d == null) {
                                                        dc6Var.d(position, i4, readIncomingAudio);
                                                        str = null;
                                                    }
                                                }
                                            }
                                            j = 0;
                                            if (dc6Var.d == null) {
                                            }
                                        } else {
                                            i9 = i3;
                                            j = 0;
                                        }
                                        dc6Var.c(position, i4, readIncomingAudio);
                                        no3 no3Var2 = dc6Var.d;
                                        long j5 = no3Var2.c;
                                        if (j5 != j) {
                                            nativeSessionPush = DictationAsr.nativeSessionPush(j5, readIncomingAudio, position, i4);
                                            no3Var2.b(nativeSessionPush);
                                        }
                                        dc6Var.a();
                                        str = null;
                                    }
                                }
                            }
                        }
                        while (true) {
                            Runnable runnable = (Runnable) ec6Var.b.poll();
                            if (runnable != null) {
                                runnable.run();
                            } else {
                                for (int i17 = 0; i17 < sparseArray.size(); i17++) {
                                    dc6 dc6Var2 = (dc6) sparseArray.valueAt(i17);
                                    long j6 = currentTimeMillis - dc6Var2.e;
                                    no3 no3Var3 = dc6Var2.d;
                                    if (no3Var3 != null) {
                                        if (j6 > 6000) {
                                            no3Var3.a();
                                            dc6Var2.d = null;
                                            i9--;
                                            dc6Var2.b();
                                            dc6Var2.e();
                                        } else if (j6 > 1600 && dc6Var2.i && !dc6Var2.j.isEmpty()) {
                                            dc6Var2.b();
                                            dc6Var2.g = dc6Var2.h;
                                        }
                                    }
                                }
                                Thread.sleep(60L);
                                str = null;
                            }
                        }
                    } catch (InterruptedException unused) {
                        for (int i18 = 0; i18 < sparseArray.size(); i18++) {
                            dc6 dc6Var3 = (dc6) sparseArray.valueAt(i18);
                            no3 no3Var4 = dc6Var3.d;
                            if (no3Var4 != null) {
                                no3Var4.a();
                                dc6Var3.d = null;
                            }
                            dc6Var3.b();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            qe4.e("Dictation: live captions", th);
                            for (int i19 = 0; i19 < sparseArray.size(); i19++) {
                                dc6 dc6Var4 = (dc6) sparseArray.valueAt(i19);
                                no3 no3Var5 = dc6Var4.d;
                                if (no3Var5 != null) {
                                    no3Var5.a();
                                    dc6Var4.d = null;
                                }
                                dc6Var4.b();
                            }
                            return;
                        } catch (Throwable th2) {
                            for (int i20 = 0; i20 < sparseArray.size(); i20++) {
                                dc6 dc6Var5 = (dc6) sparseArray.valueAt(i20);
                                no3 no3Var6 = dc6Var5.d;
                                if (no3Var6 != null) {
                                    no3Var6.a();
                                    dc6Var5.d = null;
                                }
                                dc6Var5.b();
                            }
                            throw th2;
                        }
                    }
                }
                for (int i21 = 0; i21 < sparseArray.size(); i21++) {
                    dc6 dc6Var6 = (dc6) sparseArray.valueAt(i21);
                    no3 no3Var7 = dc6Var6.d;
                    if (no3Var7 != null) {
                        no3Var7.a();
                        dc6Var6.d = null;
                    }
                    dc6Var6.b();
                }
                return;
            case 19:
                ((efb) this.b).L(ProfileActivity.m3(((yc6) this.c).c));
                return;
            case 20:
                ra8 ra8Var = (ra8) this.b;
                pm.g(((tc6) this.c).w);
                if (pm.H3()) {
                    Toast.makeText(ra8Var.getContext(), rf6.M0(2131743607, null), 0).show();
                    return;
                }
                return;
            case 21:
                ra8 ra8Var2 = (ra8) this.b;
                yc6 yc6Var = (yc6) this.c;
                long j7 = yc6Var.c;
                xb8 xb8Var = ra8Var2.m0;
                if (j7 != zhf.h(xb8Var.g2).e() && ((id6Var = ra8Var2.l0.E0) == null || j7 != nth.n(id6Var.l()))) {
                    if (xb8Var.r3 != null) {
                        for (int i22 = 0; i22 < xb8Var.r3.peers.size(); i22++) {
                            if (j7 != nth.n(xb8Var.r3.peers.get(i22).peer)) {
                            }
                        }
                    }
                    Context context = ra8Var2.getContext();
                    long j8 = yc6Var.c;
                    eq0 eq0Var = new eq0(ra8Var2, yc6Var, (byte) 5);
                    i63 i63Var = new i63(b);
                    sy0 sy0Var = new sy0(1, (wue) i63Var, context, false);
                    sy0Var.D();
                    LinearLayout j9 = dd8.j(context, 1);
                    TextView k = dd8.k(context, 1, 20.0f);
                    bwe.X(k, ave.d5, i63Var);
                    k.setTypeface(pm.o());
                    k.setText(rf6.M0(2131751419, null));
                    j9.addView(k, g2i.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
                    xi5 xi5Var = new xi5(context, i63Var);
                    xi5Var.setText(rf6.M0(2131751516, null));
                    j9.addView(xi5Var, g2i.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                    bh2 bh2Var = new bh2(4, 21, i63Var, context, true);
                    xg2 checkBoxRound = bh2Var.getCheckBoxRound();
                    int i23 = ave.P6;
                    int i24 = ave.a7;
                    int i25 = ave.e7;
                    checkBoxRound.b(i23, i24, i25);
                    bh2Var.e(rf6.M0(2131751425, null), null, false, true, false);
                    bh2Var.setOnClickListener(new dj(bh2Var, b));
                    int i26 = ave.c6;
                    rq9 d0 = ave.d0(ave.u0(i26, i63Var), 2, -1);
                    xve M = bwe.M(i26);
                    bh2Var.setBackground(d0);
                    bwe.j(bh2Var, d0, null, M, i63Var);
                    j9.addView(bh2Var, g2i.o(-1, -2));
                    bh2 bh2Var2 = new bh2(4, 21, i63Var, context, true);
                    bh2Var2.getCheckBoxRound().b(i23, i24, i25);
                    bh2Var2.e(rf6.a0(null, null, 2131751510, nth.k(zhf.w0, j8)), null, false, true, false);
                    bh2Var2.setOnClickListener(new dj(bh2Var2, (byte) 3));
                    rq9 d02 = ave.d0(ave.u0(i26, i63Var), 2, -1);
                    xve M2 = bwe.M(i26);
                    bh2Var2.setBackground(d02);
                    bwe.j(bh2Var2, d02, null, M2, i63Var);
                    j9.addView(bh2Var2, g2i.o(-1, -2));
                    bh2 bh2Var3 = new bh2(4, 21, i63Var, context, true);
                    bh2Var3.getCheckBoxRound().b(i23, i24, i25);
                    bh2Var3.e(rf6.a0(null, null, 2131751491, nth.k(zhf.w0, j8)), null, false, false, false);
                    bh2Var3.setOnClickListener(new dj(bh2Var3, (byte) 4));
                    rq9 d03 = ave.d0(ave.u0(i26, i63Var), 2, -1);
                    xve M3 = bwe.M(i26);
                    bh2Var3.setBackground(d03);
                    bwe.j(bh2Var3, d03, null, M3, i63Var);
                    j9.addView(bh2Var3, g2i.o(-1, -2));
                    hse hseVar = new hse(context, i63Var);
                    hseVar.setBackgroundColor(-16777216);
                    hseVar.setFixedSize(12);
                    j9.addView(hseVar, g2i.o(-1, -2));
                    FrameLayout frameLayout = new FrameLayout(context);
                    k61 k61Var = new k61(i63Var, context, true);
                    k61Var.i(rf6.M0(2131751436, null), false, true);
                    k61Var.setOnClickListener(new bj(bh2Var, bh2Var2, bh2Var3, eq0Var, sy0Var, (byte) 8));
                    frameLayout.addView(k61Var, g2i.d(-1, 48.0f, ws7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
                    j9.addView(frameLayout, g2i.o(-1, -2));
                    sy0Var.Q = j9;
                    sy0Var.show();
                    return;
                }
                pje pjeVar = new pje();
                pjeVar.call = ra8Var2.S;
                pjeVar.messages.add(Integer.valueOf(yc6Var.a));
                ConnectionsManager.getInstance(ra8Var2.R).sendRequest(pjeVar, null);
                ra8Var2.b(yc6Var.a);
                return;
            case 22:
                id6 id6Var2 = (id6) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                int size3 = arrayList3.size();
                int i27 = 0;
                while (i27 < size3) {
                    Object obj = arrayList3.get(i27);
                    i27++;
                    m4d m4dVar = (m4d) obj;
                    ws7.f(id6Var2.e).k(ws7.I2, Long.valueOf(m4dVar.call.id), m4dVar, Boolean.TRUE);
                }
                return;
            case 23:
                ute uteVar = (ute) this.b;
                String str15 = (String) this.c;
                int i28 = LocalTranslate.a;
                uteVar.presentFragment(new hcf(str15));
                return;
            case 24:
                qe6 qe6Var = (qe6) this.b;
                zv5 zv5Var = (zv5) this.c;
                int i29 = LocalTranslate.a;
                qe6Var.n = true;
                if (qe6Var.r) {
                    pm.r(qe6Var);
                }
                qe6Var.r = false;
                zv5Var.run();
                return;
            case 25:
                vg6 vg6Var = (vg6) this.b;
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
                pm.h3(new vv5(vg6Var, createBitmap2, gLSurfaceView, (byte) 22));
                return;
            case 26:
                vg6 vg6Var2 = (vg6) this.b;
                hh6 hh6Var = (hh6) this.c;
                vg6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                vg6Var2.o0(hh6Var.f);
                vg6Var2.y = false;
                return;
            case 27:
                ((EditText) this.b).removeTextChangedListener((m00) this.c);
                return;
            case 28:
                ej6 ej6Var = (ej6) this.b;
                Runnable runnable2 = (Runnable) this.c;
                cj6 cj6Var = ej6Var.a;
                int i30 = 0;
                while (true) {
                    vk2[] vk2VarArr = cj6Var.f;
                    if (i30 >= vk2VarArr.length) {
                        runnable2.run();
                        cj6Var.e = false;
                        return;
                    } else {
                        vk2VarArr[i30].E(0.0f);
                        i30++;
                    }
                }
            default:
                nj6 nj6Var = (nj6) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                tl6 tl6Var = nj6Var.H;
                tl6Var.O1(false, false);
                pm.x1(nj6Var.a);
                tl6Var.S1((fgd) tLObject4, false);
                return;
        }
    }
}
