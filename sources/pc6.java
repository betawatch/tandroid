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
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_auth_checkPassword;
import org.telegram.tlgen.TLMethod_phone_deleteGroupCallMessages;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pc6(Object obj, Object obj2, byte b) {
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
        fn6 fn6Var;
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
                    cn.g3(new ef5(languageSelectActivity, new ArrayList(), b3));
                    return;
                }
                System.currentTimeMillis();
                ArrayList arrayList = new ArrayList();
                int size = languageSelectActivity.h.size();
                for (int i7 = 0; i7 < size; i7++) {
                    uo6 uo6Var = (uo6) languageSelectActivity.h.get(i7);
                    if (uo6Var.a.toLowerCase().startsWith(str2) || uo6Var.b.toLowerCase().startsWith(str2)) {
                        arrayList.add(uo6Var);
                    }
                }
                int size2 = languageSelectActivity.f.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    uo6 uo6Var2 = (uo6) languageSelectActivity.f.get(i8);
                    if (uo6Var2.a.toLowerCase().startsWith(str2) || uo6Var2.b.toLowerCase().startsWith(str2)) {
                        arrayList.add(uo6Var2);
                    }
                }
                cn.g3(new ef5(languageSelectActivity, arrayList, b3));
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.c;
                String str3 = LaunchActivity.J1;
                pq7.v1(launchActivity.S).o4(tL_chatInviteJoinResultWebView.users, false);
                at0 b4 = at0.b(launchActivity.S);
                long j2 = tL_chatInviteJoinResultWebView.bot_id;
                b4.c(j2, j2, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 2:
                x8 x8Var = (x8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                String str4 = LaunchActivity.J1;
                el.r0(x8Var, xo6.M0(2131753848, null), xo6.M0(2131751028, null) + "\n" + tL_error.text, null);
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                w51 w51Var = (w51) this.c;
                String str5 = LaunchActivity.J1;
                if (launchActivity2.U || !LaunchActivity.N1) {
                    return;
                }
                w51Var.j();
                return;
            case 4:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                kg3 kg3Var = (kg3) this.c;
                String str6 = LaunchActivity.J1;
                launchActivity3.s0.getView().setVisibility(4);
                if (cn.S1()) {
                    ActionBarLayout actionBarLayout = launchActivity3.t0;
                    if (actionBarLayout == null || actionBarLayout.getView() == null || launchActivity3.t0.getView().getVisibility() != 0) {
                        i = 4;
                    } else {
                        i = 4;
                        launchActivity3.t0.getView().setVisibility(4);
                    }
                    ActionBarLayout actionBarLayout2 = launchActivity3.u0;
                    if (actionBarLayout2 != null && actionBarLayout2.getView() != null) {
                        launchActivity3.u0.getView().setVisibility(i);
                    }
                }
                if (kg3Var != null) {
                    kg3Var.run();
                    return;
                }
                return;
            case 5:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                TL_account.Password password = (TL_account.Password) this.c;
                String str7 = LaunchActivity.J1;
                launchActivity4.l0(password);
                return;
            case 6:
                LaunchActivity launchActivity5 = (LaunchActivity) this.b;
                hbc hbcVar = (hbc) this.c;
                String str8 = LaunchActivity.J1;
                launchActivity5.u0(hbcVar);
                return;
            case 7:
                LaunchActivity launchActivity6 = (LaunchActivity) this.b;
                l31 l31Var = (l31) this.c;
                String str9 = LaunchActivity.J1;
                launchActivity6.S0 = null;
                launchActivity6.T0 = null;
                launchActivity6.U0 = null;
                launchActivity6.V0 = null;
                launchActivity6.Y0 = null;
                launchActivity6.W0 = null;
                if (l31Var != null) {
                    l31Var.b();
                    return;
                }
                return;
            case 8:
                l31 l31Var2 = (l31) this.b;
                ef efVar = (ef) this.c;
                String str10 = LaunchActivity.J1;
                if (l31Var2 != null) {
                    l31Var2.b();
                }
                efVar.dismiss();
                return;
            case 9:
                LaunchActivity launchActivity7 = (LaunchActivity) this.b;
                String str11 = (String) this.c;
                String str12 = LaunchActivity.J1;
                if (launchActivity7.s0.getFragmentStack().isEmpty()) {
                    return;
                }
                launchActivity7.s0.getFragmentStack().get(0).presentFragment(new PremiumPreviewFragment(0, Uri.parse(str11).getQueryParameter("ref")));
                return;
            case 10:
                LaunchActivity launchActivity8 = (LaunchActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                String str13 = LaunchActivity.J1;
                if (!(tLObject instanceof TL_account.resolvedBusinessChatLinks)) {
                    launchActivity8.G0(el.K(launchActivity8, xo6.M0(2131752659, null), xo6.M0(2131752655, null)));
                    return;
                }
                TL_account.resolvedBusinessChatLinks resolvedbusinesschatlinks = (TL_account.resolvedBusinessChatLinks) tLObject;
                pq7.v1(launchActivity8.S).o4(resolvedbusinesschatlinks.users, false);
                pq7.v1(launchActivity8.S).h4(resolvedbusinesschatlinks.chats, false);
                et7.a0(launchActivity8.S).q1(resolvedbusinesschatlinks.users, resolvedbusinesschatlinks.chats, true, true);
                Bundle bundle = new Bundle();
                TLRPC.Peer peer = resolvedbusinesschatlinks.peer;
                if (peer instanceof TLRPC.TL_peerUser) {
                    bundle.putLong("user_id", peer.user_id);
                } else if ((peer instanceof TLRPC.TL_peerChat) || (peer instanceof TLRPC.TL_peerChannel)) {
                    bundle.putLong("chat_id", peer.channel_id);
                }
                yx1 yx1Var = new yx1(bundle);
                yx1Var.Qa = resolvedbusinesschatlinks;
                launchActivity8.v0(yx1Var, false, true);
                return;
            case 11:
                rh6 rh6Var = (rh6) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList2 = rh6Var.c2;
                uo9 uo9Var = rh6Var.m1;
                if (tLObject2 != null) {
                    arrayList2.clear();
                    arrayList2.addAll(((TLRPC.TL_messages_chats) tLObject2).chats);
                    rh6Var.C2 = false;
                    rh6Var.D2.b(rh6Var.h2 + 4);
                    int i9 = 0;
                    while (true) {
                        if (i9 >= uo9Var.getChildCount()) {
                            i2 = 0;
                        } else if (uo9Var.getChildAt(i9) instanceof ph6) {
                            i2 = uo9Var.getChildAt(i9).getTop();
                        } else {
                            i9++;
                        }
                    }
                    rh6Var.t1();
                    if (rh6Var.f2 >= 0 && i2 != 0) {
                        ((di6) uo9Var.getLayoutManager()).g1(rh6Var.f2 + 1, i2);
                    }
                }
                int max = Math.max(arrayList2.size(), rh6Var.G2.b);
                rh6Var.r2.j(max, false);
                rh6Var.r2.setBagePosition(max / rh6Var.G2.c);
                oh6 oh6Var = rh6Var.r2;
                oh6Var.L = true;
                oh6Var.requestLayout();
                return;
            case 12:
                ((rh6) this.b).U0((sn6) this.c, true);
                return;
            case 13:
                kj6 kj6Var = (kj6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                kj6Var.c();
                if (tLObject3 != null) {
                    kj6Var.a.l0((TL_account.Password) tLObject3);
                    return;
                }
                return;
            case 14:
                kj6 kj6Var2 = (kj6) this.b;
                if (((lf5) this.c).i()) {
                    ax2.v(null, 2131742370, kj6.d(), R.raw.error, 36);
                    return;
                } else {
                    kj6Var2.v(new jid(false), false);
                    return;
                }
            case 15:
                ((FiltersSetupActivity) this.c).j0(((kj6) this.b).a.O());
                return;
            case 16:
                qj6 qj6Var = (qj6) this.b;
                if (qj6Var.T0 == ((wj6) this.c)) {
                    qj6Var.performLongClick();
                    qj6Var.T0 = null;
                    qj6Var.R0.e(true);
                    return;
                }
                return;
            case 17:
                ((sj6) this.b).m((do6) this.c, false);
                return;
            case 18:
                am6 am6Var = (am6) this.b;
                b73 b73Var = (b73) this.c;
                am6Var.getClass();
                DictationAsr.n0();
                SparseArray sparseArray = new SparseArray();
                int i10 = 0;
                while (am6Var.d) {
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
                                        zl6 zl6Var = (zl6) sparseArray.get(i11);
                                        if (zl6Var == null) {
                                            zl6Var = new zl6(am6Var, i11);
                                            i4 = i12;
                                            long j3 = am6Var.f;
                                            i3 = i10;
                                            am6Var.f = j3 + 1;
                                            zl6Var.f = j3;
                                            if (i11 == 0 && am6Var.c) {
                                                ExecutorService executorService = DictationLid.a;
                                                zl6Var.k = pq7.f1().getString("tinylid_lang", str);
                                            }
                                            sparseArray.put(i11, zl6Var);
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
                                            zl6Var.e = currentTimeMillis;
                                        }
                                        if (zl6Var.d == null) {
                                            i10 = i3;
                                            if (z && i10 < 4) {
                                                String str14 = zl6Var.k;
                                                b73 A0 = str14 != null ? DictationAsr.A0(str14, b73Var, false) : null;
                                                if (A0 == null || !DictationAsr.S((ft3) A0.b)) {
                                                    A0 = b73Var;
                                                }
                                                kt3 c = kt3.c(A0, zl6Var);
                                                zl6Var.d = c;
                                                if (c != null) {
                                                    int i16 = i10 + 1;
                                                    zl6Var.h = 0;
                                                    zl6Var.g = 0;
                                                    zl6Var.e();
                                                    zl6Var.c(0, zl6Var.c, zl6Var.b);
                                                    kt3 kt3Var = zl6Var.d;
                                                    byte[] bArr = zl6Var.b;
                                                    int i17 = zl6Var.c;
                                                    j = 0;
                                                    long j4 = kt3Var.c;
                                                    if (j4 != 0) {
                                                        i5 = i16;
                                                        nativeSessionPush2 = DictationAsr.nativeSessionPush(j4, bArr, 0, i17);
                                                        kt3Var.b(nativeSessionPush2);
                                                    } else {
                                                        i5 = i16;
                                                    }
                                                    zl6Var.c = 0;
                                                    i10 = i5;
                                                    if (zl6Var.d == null) {
                                                        zl6Var.d(position, i4, readIncomingAudio);
                                                        str = null;
                                                    }
                                                }
                                            }
                                            j = 0;
                                            if (zl6Var.d == null) {
                                            }
                                        } else {
                                            i10 = i3;
                                            j = 0;
                                        }
                                        zl6Var.c(position, i4, readIncomingAudio);
                                        kt3 kt3Var2 = zl6Var.d;
                                        long j5 = kt3Var2.c;
                                        if (j5 != j) {
                                            nativeSessionPush = DictationAsr.nativeSessionPush(j5, readIncomingAudio, position, i4);
                                            kt3Var2.b(nativeSessionPush);
                                        }
                                        zl6Var.a();
                                        str = null;
                                    }
                                }
                            }
                        }
                        while (true) {
                            Runnable runnable = (Runnable) am6Var.b.poll();
                            if (runnable != null) {
                                runnable.run();
                            } else {
                                for (int i18 = 0; i18 < sparseArray.size(); i18++) {
                                    zl6 zl6Var2 = (zl6) sparseArray.valueAt(i18);
                                    long j6 = currentTimeMillis - zl6Var2.e;
                                    kt3 kt3Var3 = zl6Var2.d;
                                    if (kt3Var3 != null) {
                                        if (j6 > 6000) {
                                            kt3Var3.a();
                                            zl6Var2.d = null;
                                            i10--;
                                            zl6Var2.b();
                                            zl6Var2.e();
                                        } else if (j6 > 1600 && zl6Var2.i && !zl6Var2.j.isEmpty()) {
                                            zl6Var2.b();
                                            zl6Var2.g = zl6Var2.h;
                                        }
                                    }
                                }
                                Thread.sleep(60L);
                                str = null;
                            }
                        }
                    } catch (InterruptedException unused) {
                        for (int i19 = 0; i19 < sparseArray.size(); i19++) {
                            zl6 zl6Var3 = (zl6) sparseArray.valueAt(i19);
                            kt3 kt3Var4 = zl6Var3.d;
                            if (kt3Var4 != null) {
                                kt3Var4.a();
                                zl6Var3.d = null;
                            }
                            zl6Var3.b();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            tk4.e("Dictation: live captions", th);
                            for (int i20 = 0; i20 < sparseArray.size(); i20++) {
                                zl6 zl6Var4 = (zl6) sparseArray.valueAt(i20);
                                kt3 kt3Var5 = zl6Var4.d;
                                if (kt3Var5 != null) {
                                    kt3Var5.a();
                                    zl6Var4.d = null;
                                }
                                zl6Var4.b();
                            }
                            return;
                        } catch (Throwable th2) {
                            for (int i21 = 0; i21 < sparseArray.size(); i21++) {
                                zl6 zl6Var5 = (zl6) sparseArray.valueAt(i21);
                                kt3 kt3Var6 = zl6Var5.d;
                                if (kt3Var6 != null) {
                                    kt3Var6.a();
                                    zl6Var5.d = null;
                                }
                                zl6Var5.b();
                            }
                            throw th2;
                        }
                    }
                }
                for (int i22 = 0; i22 < sparseArray.size(); i22++) {
                    zl6 zl6Var6 = (zl6) sparseArray.valueAt(i22);
                    kt3 kt3Var7 = zl6Var6.d;
                    if (kt3Var7 != null) {
                        kt3Var7.a();
                        zl6Var6.d = null;
                    }
                    zl6Var6.b();
                }
                return;
            case 19:
                ((lwb) this.b).L(ProfileActivity.m3(((vm6) this.c).c));
                return;
            case 20:
                yl8 yl8Var = (yl8) this.b;
                cn.g(((qm6) this.c).w);
                if (cn.G3()) {
                    Toast.makeText(yl8Var.getContext(), xo6.M0(2131743640, null), 0).show();
                    return;
                }
                return;
            case 21:
                yl8 yl8Var2 = (yl8) this.b;
                vm6 vm6Var = (vm6) this.c;
                long j7 = vm6Var.c;
                jn8 jn8Var = yl8Var2.m0;
                if (j7 != hwc.h(jn8Var.g2).e() && ((fn6Var = yl8Var2.l0.E0) == null || j7 != km3.n(fn6Var.l()))) {
                    if (jn8Var.r3 != null) {
                        for (int i23 = 0; i23 < jn8Var.r3.peers.size(); i23++) {
                            if (j7 != km3.n(jn8Var.r3.peers.get(i23).peer)) {
                            }
                        }
                    }
                    Context context = yl8Var2.getContext();
                    long j8 = vm6Var.c;
                    pr0 pr0Var = new pr0(yl8Var2, vm6Var, (byte) 5);
                    bb3 bb3Var = new bb3(b);
                    i01 i01Var = new i01(1, (h8c) bb3Var, context, false);
                    i01Var.E();
                    LinearLayout j9 = dg9.j(context, 1);
                    TextView k = dg9.k(context, 1, 20.0f);
                    n9c.X(k, l8c.d5, bb3Var);
                    k.setTypeface(cn.o());
                    k.setText(xo6.M0(2131751419, null));
                    j9.addView(k, mgf.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
                    xr5 xr5Var = new xr5(context, bb3Var);
                    xr5Var.setText(xo6.M0(2131751516, null));
                    j9.addView(xr5Var, mgf.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                    jl2 jl2Var = new jl2(4, 21, bb3Var, context, true);
                    fl2 checkBoxRound = jl2Var.getCheckBoxRound();
                    int i24 = l8c.P6;
                    int i25 = l8c.a7;
                    int i26 = l8c.e7;
                    checkBoxRound.b(i24, i25, i26);
                    jl2Var.e(xo6.M0(2131751425, null), null, false, true, false);
                    jl2Var.setOnClickListener(new nf(jl2Var, b));
                    int i27 = l8c.c6;
                    l4a d0 = l8c.d0(l8c.u0(i27, bb3Var), 2, -1);
                    j9c M = n9c.M(i27);
                    jl2Var.setBackground(d0);
                    n9c.j(jl2Var, d0, null, M, bb3Var);
                    j9.addView(jl2Var, mgf.o(-1, -2));
                    jl2 jl2Var2 = new jl2(4, 21, bb3Var, context, true);
                    jl2Var2.getCheckBoxRound().b(i24, i25, i26);
                    jl2Var2.e(xo6.a0(null, null, 2131751510, km3.k(hwc.w0, j8)), null, false, true, false);
                    jl2Var2.setOnClickListener(new nf(jl2Var2, (byte) 3));
                    l4a d02 = l8c.d0(l8c.u0(i27, bb3Var), 2, -1);
                    j9c M2 = n9c.M(i27);
                    jl2Var2.setBackground(d02);
                    n9c.j(jl2Var2, d02, null, M2, bb3Var);
                    j9.addView(jl2Var2, mgf.o(-1, -2));
                    jl2 jl2Var3 = new jl2(4, 21, bb3Var, context, true);
                    jl2Var3.getCheckBoxRound().b(i24, i25, i26);
                    jl2Var3.e(xo6.a0(null, null, 2131751491, km3.k(hwc.w0, j8)), null, false, false, false);
                    jl2Var3.setOnClickListener(new nf(jl2Var3, (byte) 4));
                    l4a d03 = l8c.d0(l8c.u0(i27, bb3Var), 2, -1);
                    j9c M3 = n9c.M(i27);
                    jl2Var3.setBackground(d03);
                    n9c.j(jl2Var3, d03, null, M3, bb3Var);
                    j9.addView(jl2Var3, mgf.o(-1, -2));
                    s5c s5cVar = new s5c(context, bb3Var);
                    s5cVar.setBackgroundColor(-16777216);
                    s5cVar.setFixedSize(12);
                    j9.addView(s5cVar, mgf.o(-1, -2));
                    FrameLayout frameLayout = new FrameLayout(context);
                    f81 f81Var = new f81(bb3Var, context, true);
                    f81Var.i(xo6.M0(2131751436, null), false, true);
                    f81Var.setOnClickListener(new ij(jl2Var, jl2Var2, jl2Var3, pr0Var, i01Var, (byte) 8));
                    frameLayout.addView(f81Var, mgf.d(-1, 48.0f, j38.D1, 16.0f, 16.0f, 16.0f, 16.0f));
                    j9.addView(frameLayout, mgf.o(-1, -2));
                    i01Var.Q = j9;
                    i01Var.show();
                    return;
                }
                TLMethod_phone_deleteGroupCallMessages tLMethod_phone_deleteGroupCallMessages = new TLMethod_phone_deleteGroupCallMessages();
                tLMethod_phone_deleteGroupCallMessages.call = yl8Var2.S;
                tLMethod_phone_deleteGroupCallMessages.messages.add(Integer.valueOf(vm6Var.a));
                ConnectionsManager.getInstance(yl8Var2.R).sendRequest(tLMethod_phone_deleteGroupCallMessages, null);
                yl8Var2.b(vm6Var.a);
                return;
            case 22:
                fn6 fn6Var2 = (fn6) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                int size3 = arrayList3.size();
                int i28 = 0;
                while (i28 < size3) {
                    Object obj = arrayList3.get(i28);
                    i28++;
                    TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) obj;
                    j38.f(fn6Var2.e).k(j38.I2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.TRUE);
                }
                return;
            case 23:
                eq6 eq6Var = (eq6) this.b;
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
                cn.g3(new k56((Object) eq6Var, (Object) createBitmap2, (Object) gLSurfaceView, (byte) 21));
                return;
            case 24:
                eq6 eq6Var2 = (eq6) this.b;
                rq6 rq6Var = (rq6) this.c;
                eq6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                eq6Var2.o0(rq6Var.f);
                eq6Var2.y = false;
                return;
            case 25:
                ((EditText) this.b).removeTextChangedListener((h10) this.c);
                return;
            case 26:
                ps6 ps6Var = (ps6) this.b;
                Runnable runnable2 = (Runnable) this.c;
                ms6 ms6Var = ps6Var.a;
                int i29 = 0;
                while (true) {
                    ep2[] ep2VarArr = ms6Var.f;
                    if (i29 >= ep2VarArr.length) {
                        runnable2.run();
                        ms6Var.e = false;
                        return;
                    } else {
                        ep2VarArr[i29].E(0.0f);
                        i29++;
                    }
                }
            case 27:
                ys6 ys6Var = (ys6) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                ev6 ev6Var = ys6Var.H;
                ev6Var.O1(false, false);
                cn.x1(ys6Var.a);
                ev6Var.S1((TLRPC.TL_auth_authorization) tLObject4, false);
                return;
            case 28:
                ys6 ys6Var2 = (ys6) this.b;
                String str15 = (String) this.c;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = ys6Var2.n.current_algo;
                boolean z2 = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow;
                byte[] c2 = z2 ? eaa.c(cn.k1(str15), (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
                vs6 vs6Var = new vs6(ys6Var2, b);
                if (z2) {
                    TL_account.Password password2 = ys6Var2.n;
                    TLRPC.TL_inputCheckPasswordSRP d4 = eaa.d(c2, password2.srp_id, password2.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                    if (d4 == null) {
                        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                        tL_error2.text = "PASSWORD_HASH_INVALID";
                        vs6Var.run(null, tL_error2);
                        return;
                    } else {
                        TLMethod_auth_checkPassword tLMethod_auth_checkPassword = new TLMethod_auth_checkPassword();
                        tLMethod_auth_checkPassword.password = d4;
                        i6 = ((e) ys6Var2.H).currentAccount;
                        ConnectionsManager.getInstance(i6).sendRequest(tLMethod_auth_checkPassword, vs6Var, 10);
                        return;
                    }
                }
                return;
            default:
                qt6 qt6Var = (qt6) this.b;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) this.c;
                qt6Var.U.O1(false, false);
                cn.x1(qt6Var.U.fragmentView.findFocus());
                qt6Var.U.S1((TLRPC.TL_auth_authorization) auth_authorization, true);
                TLRPC.FileLocation fileLocation = qt6Var.T;
                if (fileLocation != null) {
                    Utilities.f.b(new kt6(qt6Var, fileLocation, b2));
                    return;
                }
                return;
        }
    }
}
