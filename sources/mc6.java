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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class mc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mc6(Object obj, Object obj2, byte b) {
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
        cn6 cn6Var;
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
                    cn.g3(new af5(languageSelectActivity, new ArrayList(), b3));
                    return;
                }
                System.currentTimeMillis();
                ArrayList arrayList = new ArrayList();
                int size = languageSelectActivity.h.size();
                for (int i7 = 0; i7 < size; i7++) {
                    ro6 ro6Var = (ro6) languageSelectActivity.h.get(i7);
                    if (ro6Var.a.toLowerCase().startsWith(str2) || ro6Var.b.toLowerCase().startsWith(str2)) {
                        arrayList.add(ro6Var);
                    }
                }
                int size2 = languageSelectActivity.f.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    ro6 ro6Var2 = (ro6) languageSelectActivity.f.get(i8);
                    if (ro6Var2.a.toLowerCase().startsWith(str2) || ro6Var2.b.toLowerCase().startsWith(str2)) {
                        arrayList.add(ro6Var2);
                    }
                }
                cn.g3(new af5(languageSelectActivity, arrayList, b3));
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                String str3 = LaunchActivity.I1;
                if (!(tLObject instanceof TL_account.resolvedBusinessChatLinks)) {
                    launchActivity.G0(el.K(launchActivity, uo6.M0(2131752659, null), uo6.M0(2131752655, null)));
                    return;
                }
                TL_account.resolvedBusinessChatLinks resolvedbusinesschatlinks = (TL_account.resolvedBusinessChatLinks) tLObject;
                cq7.w1(launchActivity.S).p4(resolvedbusinesschatlinks.users, false);
                cq7.w1(launchActivity.S).i4(resolvedbusinesschatlinks.chats, false);
                qs7.a0(launchActivity.S).q1(resolvedbusinesschatlinks.users, resolvedbusinesschatlinks.chats, true, true);
                Bundle bundle = new Bundle();
                TLRPC.Peer peer = resolvedbusinesschatlinks.peer;
                if (peer instanceof TLRPC.TL_peerUser) {
                    bundle.putLong("user_id", peer.user_id);
                } else if ((peer instanceof TLRPC.TL_peerChat) || (peer instanceof TLRPC.TL_peerChannel)) {
                    bundle.putLong("chat_id", peer.channel_id);
                }
                wx1 wx1Var = new wx1(bundle);
                wx1Var.Qa = resolvedbusinesschatlinks;
                launchActivity.v0(wx1Var, false, true);
                return;
            case 2:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.c;
                String str4 = LaunchActivity.I1;
                cq7.w1(launchActivity2.S).p4(tL_chatInviteJoinResultWebView.users, false);
                zs0 b4 = zs0.b(launchActivity2.S);
                long j2 = tL_chatInviteJoinResultWebView.bot_id;
                b4.c(j2, j2, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 3:
                x8 x8Var = (x8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                String str5 = LaunchActivity.I1;
                el.r0(x8Var, uo6.M0(2131753848, null), uo6.M0(2131751028, null) + "\n" + tL_error.text, null);
                return;
            case 4:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                u51 u51Var = (u51) this.c;
                String str6 = LaunchActivity.I1;
                if (launchActivity3.U || !LaunchActivity.M1) {
                    return;
                }
                u51Var.j();
                return;
            case 5:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                hg3 hg3Var = (hg3) this.c;
                String str7 = LaunchActivity.I1;
                launchActivity4.s0.getView().setVisibility(4);
                if (cn.S1()) {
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
                if (hg3Var != null) {
                    hg3Var.run();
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
                y9c y9cVar = (y9c) this.c;
                String str9 = LaunchActivity.I1;
                launchActivity6.u0(y9cVar);
                return;
            case 8:
                LaunchActivity launchActivity7 = (LaunchActivity) this.b;
                j31 j31Var = (j31) this.c;
                String str10 = LaunchActivity.I1;
                launchActivity7.S0 = null;
                launchActivity7.T0 = null;
                launchActivity7.U0 = null;
                launchActivity7.V0 = null;
                launchActivity7.Y0 = null;
                launchActivity7.W0 = null;
                if (j31Var != null) {
                    j31Var.b();
                    return;
                }
                return;
            case 9:
                j31 j31Var2 = (j31) this.b;
                ef efVar = (ef) this.c;
                String str11 = LaunchActivity.I1;
                if (j31Var2 != null) {
                    j31Var2.b();
                }
                efVar.dismiss();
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
                ph6 ph6Var = (ph6) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList2 = ph6Var.c2;
                un9 un9Var = ph6Var.m1;
                if (tLObject2 != null) {
                    arrayList2.clear();
                    arrayList2.addAll(((TLRPC.TL_messages_chats) tLObject2).chats);
                    ph6Var.C2 = false;
                    ph6Var.D2.b(ph6Var.h2 + 4);
                    int i9 = 0;
                    while (true) {
                        if (i9 >= un9Var.getChildCount()) {
                            i2 = 0;
                        } else if (un9Var.getChildAt(i9) instanceof nh6) {
                            i2 = un9Var.getChildAt(i9).getTop();
                        } else {
                            i9++;
                        }
                    }
                    ph6Var.t1();
                    if (ph6Var.f2 >= 0 && i2 != 0) {
                        ((bi6) un9Var.getLayoutManager()).g1(ph6Var.f2 + 1, i2);
                    }
                }
                int max = Math.max(arrayList2.size(), ph6Var.G2.b);
                ph6Var.r2.j(max, false);
                ph6Var.r2.setBagePosition(max / ph6Var.G2.c);
                mh6 mh6Var = ph6Var.r2;
                mh6Var.L = true;
                mh6Var.requestLayout();
                return;
            case 12:
                ((ph6) this.b).U0((pn6) this.c, true);
                return;
            case 13:
                ij6 ij6Var = (ij6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ij6Var.c();
                if (tLObject3 != null) {
                    ij6Var.a.l0((TL_account.Password) tLObject3);
                    return;
                }
                return;
            case 14:
                ij6 ij6Var2 = (ij6) this.b;
                if (((hf5) this.c).i()) {
                    yw2.v(null, 2131742373, ij6.d(), R.raw.error, 36);
                    return;
                } else {
                    ij6Var2.v(new ahd(false), false);
                    return;
                }
            case 15:
                ((FiltersSetupActivity) this.c).j0(((ij6) this.b).a.O());
                return;
            case 16:
                oj6 oj6Var = (oj6) this.b;
                if (oj6Var.T0 == ((uj6) this.c)) {
                    oj6Var.performLongClick();
                    oj6Var.T0 = null;
                    oj6Var.R0.e(true);
                    return;
                }
                return;
            case 17:
                ((qj6) this.b).m((ao6) this.c, false);
                return;
            case 18:
                yl6 yl6Var = (yl6) this.b;
                z63 z63Var = (z63) this.c;
                yl6Var.getClass();
                DictationAsr.n0();
                SparseArray sparseArray = new SparseArray();
                int i10 = 0;
                while (yl6Var.d) {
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
                                        xl6 xl6Var = (xl6) sparseArray.get(i11);
                                        if (xl6Var == null) {
                                            xl6Var = new xl6(yl6Var, i11);
                                            i4 = i12;
                                            long j3 = yl6Var.f;
                                            i3 = i10;
                                            yl6Var.f = j3 + 1;
                                            xl6Var.f = j3;
                                            if (i11 == 0 && yl6Var.c) {
                                                ExecutorService executorService = DictationLid.a;
                                                xl6Var.k = cq7.g1().getString("tinylid_lang", str);
                                            }
                                            sparseArray.put(i11, xl6Var);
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
                                            xl6Var.e = currentTimeMillis;
                                        }
                                        if (xl6Var.d == null) {
                                            i10 = i3;
                                            if (z && i10 < 4) {
                                                String str14 = xl6Var.k;
                                                z63 A0 = str14 != null ? DictationAsr.A0(str14, z63Var, false) : null;
                                                if (A0 == null || !DictationAsr.S((dt3) A0.b)) {
                                                    A0 = z63Var;
                                                }
                                                it3 c = it3.c(A0, xl6Var);
                                                xl6Var.d = c;
                                                if (c != null) {
                                                    int i16 = i10 + 1;
                                                    xl6Var.h = 0;
                                                    xl6Var.g = 0;
                                                    xl6Var.e();
                                                    xl6Var.c(0, xl6Var.c, xl6Var.b);
                                                    it3 it3Var = xl6Var.d;
                                                    byte[] bArr = xl6Var.b;
                                                    int i17 = xl6Var.c;
                                                    j = 0;
                                                    long j4 = it3Var.c;
                                                    if (j4 != 0) {
                                                        i5 = i16;
                                                        nativeSessionPush2 = DictationAsr.nativeSessionPush(j4, bArr, 0, i17);
                                                        it3Var.b(nativeSessionPush2);
                                                    } else {
                                                        i5 = i16;
                                                    }
                                                    xl6Var.c = 0;
                                                    i10 = i5;
                                                    if (xl6Var.d == null) {
                                                        xl6Var.d(position, i4, readIncomingAudio);
                                                        str = null;
                                                    }
                                                }
                                            }
                                            j = 0;
                                            if (xl6Var.d == null) {
                                            }
                                        } else {
                                            i10 = i3;
                                            j = 0;
                                        }
                                        xl6Var.c(position, i4, readIncomingAudio);
                                        it3 it3Var2 = xl6Var.d;
                                        long j5 = it3Var2.c;
                                        if (j5 != j) {
                                            nativeSessionPush = DictationAsr.nativeSessionPush(j5, readIncomingAudio, position, i4);
                                            it3Var2.b(nativeSessionPush);
                                        }
                                        xl6Var.a();
                                        str = null;
                                    }
                                }
                            }
                        }
                        while (true) {
                            Runnable runnable = (Runnable) yl6Var.b.poll();
                            if (runnable != null) {
                                runnable.run();
                            } else {
                                for (int i18 = 0; i18 < sparseArray.size(); i18++) {
                                    xl6 xl6Var2 = (xl6) sparseArray.valueAt(i18);
                                    long j6 = currentTimeMillis - xl6Var2.e;
                                    it3 it3Var3 = xl6Var2.d;
                                    if (it3Var3 != null) {
                                        if (j6 > 6000) {
                                            it3Var3.a();
                                            xl6Var2.d = null;
                                            i10--;
                                            xl6Var2.b();
                                            xl6Var2.e();
                                        } else if (j6 > 1600 && xl6Var2.i && !xl6Var2.j.isEmpty()) {
                                            xl6Var2.b();
                                            xl6Var2.g = xl6Var2.h;
                                        }
                                    }
                                }
                                Thread.sleep(60L);
                                str = null;
                            }
                        }
                    } catch (InterruptedException unused) {
                        for (int i19 = 0; i19 < sparseArray.size(); i19++) {
                            xl6 xl6Var3 = (xl6) sparseArray.valueAt(i19);
                            it3 it3Var4 = xl6Var3.d;
                            if (it3Var4 != null) {
                                it3Var4.a();
                                xl6Var3.d = null;
                            }
                            xl6Var3.b();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            rk4.e("Dictation: live captions", th);
                            for (int i20 = 0; i20 < sparseArray.size(); i20++) {
                                xl6 xl6Var4 = (xl6) sparseArray.valueAt(i20);
                                it3 it3Var5 = xl6Var4.d;
                                if (it3Var5 != null) {
                                    it3Var5.a();
                                    xl6Var4.d = null;
                                }
                                xl6Var4.b();
                            }
                            return;
                        } catch (Throwable th2) {
                            for (int i21 = 0; i21 < sparseArray.size(); i21++) {
                                xl6 xl6Var5 = (xl6) sparseArray.valueAt(i21);
                                it3 it3Var6 = xl6Var5.d;
                                if (it3Var6 != null) {
                                    it3Var6.a();
                                    xl6Var5.d = null;
                                }
                                xl6Var5.b();
                            }
                            throw th2;
                        }
                    }
                }
                for (int i22 = 0; i22 < sparseArray.size(); i22++) {
                    xl6 xl6Var6 = (xl6) sparseArray.valueAt(i22);
                    it3 it3Var7 = xl6Var6.d;
                    if (it3Var7 != null) {
                        it3Var7.a();
                        xl6Var6.d = null;
                    }
                    xl6Var6.b();
                }
                return;
            case 19:
                ((nvb) this.b).L(ProfileActivity.m3(((sm6) this.c).c));
                return;
            case 20:
                yk8 yk8Var = (yk8) this.b;
                cn.g(((nm6) this.c).w);
                if (cn.G3()) {
                    Toast.makeText(yk8Var.getContext(), uo6.M0(2131743643, null), 0).show();
                    return;
                }
                return;
            case 21:
                yk8 yk8Var2 = (yk8) this.b;
                sm6 sm6Var = (sm6) this.c;
                long j7 = sm6Var.c;
                jm8 jm8Var = yk8Var2.m0;
                if (j7 != yuc.h(jm8Var.g2).e() && ((cn6Var = yk8Var2.l0.E0) == null || j7 != im3.n(cn6Var.l()))) {
                    if (jm8Var.r3 != null) {
                        for (int i23 = 0; i23 < jm8Var.r3.peers.size(); i23++) {
                            if (j7 != im3.n(jm8Var.r3.peers.get(i23).peer)) {
                            }
                        }
                    }
                    Context context = yk8Var2.getContext();
                    long j8 = sm6Var.c;
                    or0 or0Var = new or0(yk8Var2, sm6Var, (byte) 5);
                    za3 za3Var = new za3(b);
                    h01 h01Var = new h01(1, (z6c) za3Var, context, false);
                    h01Var.E();
                    LinearLayout j9 = hd9.j(context, 1);
                    TextView k = hd9.k(context, 1, 20.0f);
                    f8c.X(k, d7c.d5, za3Var);
                    k.setTypeface(cn.o());
                    k.setText(uo6.M0(2131751419, null));
                    j9.addView(k, eff.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
                    tr5 tr5Var = new tr5(context, za3Var);
                    tr5Var.setText(uo6.M0(2131751516, null));
                    j9.addView(tr5Var, eff.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                    hl2 hl2Var = new hl2(4, 21, za3Var, context, true);
                    dl2 checkBoxRound = hl2Var.getCheckBoxRound();
                    int i24 = d7c.P6;
                    int i25 = d7c.a7;
                    int i26 = d7c.e7;
                    checkBoxRound.b(i24, i25, i26);
                    hl2Var.e(uo6.M0(2131751425, null), null, false, true, false);
                    hl2Var.setOnClickListener(new nf(hl2Var, b));
                    int i27 = d7c.c6;
                    k3a d0 = d7c.d0(d7c.u0(i27, za3Var), 2, -1);
                    b8c M = f8c.M(i27);
                    hl2Var.setBackground(d0);
                    f8c.j(hl2Var, d0, null, M, za3Var);
                    j9.addView(hl2Var, eff.o(-1, -2));
                    hl2 hl2Var2 = new hl2(4, 21, za3Var, context, true);
                    hl2Var2.getCheckBoxRound().b(i24, i25, i26);
                    hl2Var2.e(uo6.a0(null, null, 2131751510, im3.k(yuc.w0, j8)), null, false, true, false);
                    hl2Var2.setOnClickListener(new nf(hl2Var2, (byte) 3));
                    k3a d02 = d7c.d0(d7c.u0(i27, za3Var), 2, -1);
                    b8c M2 = f8c.M(i27);
                    hl2Var2.setBackground(d02);
                    f8c.j(hl2Var2, d02, null, M2, za3Var);
                    j9.addView(hl2Var2, eff.o(-1, -2));
                    hl2 hl2Var3 = new hl2(4, 21, za3Var, context, true);
                    hl2Var3.getCheckBoxRound().b(i24, i25, i26);
                    hl2Var3.e(uo6.a0(null, null, 2131751491, im3.k(yuc.w0, j8)), null, false, false, false);
                    hl2Var3.setOnClickListener(new nf(hl2Var3, (byte) 4));
                    k3a d03 = d7c.d0(d7c.u0(i27, za3Var), 2, -1);
                    b8c M3 = f8c.M(i27);
                    hl2Var3.setBackground(d03);
                    f8c.j(hl2Var3, d03, null, M3, za3Var);
                    j9.addView(hl2Var3, eff.o(-1, -2));
                    m4c m4cVar = new m4c(context, za3Var);
                    m4cVar.setBackgroundColor(-16777216);
                    m4cVar.setFixedSize(12);
                    j9.addView(m4cVar, eff.o(-1, -2));
                    FrameLayout frameLayout = new FrameLayout(context);
                    d81 d81Var = new d81(za3Var, context, true);
                    d81Var.i(uo6.M0(2131751436, null), false, true);
                    d81Var.setOnClickListener(new ij(hl2Var, hl2Var2, hl2Var3, or0Var, h01Var, (byte) 8));
                    frameLayout.addView(d81Var, eff.d(-1, 48.0f, v28.D1, 16.0f, 16.0f, 16.0f, 16.0f));
                    j9.addView(frameLayout, eff.o(-1, -2));
                    h01Var.Q = j9;
                    h01Var.show();
                    return;
                }
                TLMethod_phone_deleteGroupCallMessages tLMethod_phone_deleteGroupCallMessages = new TLMethod_phone_deleteGroupCallMessages();
                tLMethod_phone_deleteGroupCallMessages.call = yk8Var2.S;
                tLMethod_phone_deleteGroupCallMessages.messages.add(Integer.valueOf(sm6Var.a));
                ConnectionsManager.getInstance(yk8Var2.R).sendRequest(tLMethod_phone_deleteGroupCallMessages, null);
                yk8Var2.b(sm6Var.a);
                return;
            case 22:
                cn6 cn6Var2 = (cn6) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                int size3 = arrayList3.size();
                int i28 = 0;
                while (i28 < size3) {
                    Object obj = arrayList3.get(i28);
                    i28++;
                    TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) obj;
                    v28.f(cn6Var2.e).k(v28.I2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.TRUE);
                }
                return;
            case 23:
                bq6 bq6Var = (bq6) this.b;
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
                cn.g3(new h56((Object) bq6Var, (Object) createBitmap2, (Object) gLSurfaceView, (byte) 21));
                return;
            case 24:
                bq6 bq6Var2 = (bq6) this.b;
                oq6 oq6Var = (oq6) this.c;
                bq6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                bq6Var2.o0(oq6Var.f);
                bq6Var2.y = false;
                return;
            case 25:
                ((EditText) this.b).removeTextChangedListener((h10) this.c);
                return;
            case 26:
                ns6 ns6Var = (ns6) this.b;
                Runnable runnable2 = (Runnable) this.c;
                ks6 ks6Var = ns6Var.a;
                int i29 = 0;
                while (true) {
                    cp2[] cp2VarArr = ks6Var.f;
                    if (i29 >= cp2VarArr.length) {
                        runnable2.run();
                        ks6Var.e = false;
                        return;
                    } else {
                        cp2VarArr[i29].E(0.0f);
                        i29++;
                    }
                }
            case 27:
                vs6 vs6Var = (vs6) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                bv6 bv6Var = vs6Var.H;
                bv6Var.O1(false, false);
                cn.x1(vs6Var.a);
                bv6Var.S1((TLRPC.TL_auth_authorization) tLObject4, false);
                return;
            case 28:
                vs6 vs6Var2 = (vs6) this.b;
                String str15 = (String) this.c;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = vs6Var2.n.current_algo;
                boolean z2 = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow;
                byte[] c2 = z2 ? e9a.c(cn.k1(str15), (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
                ts6 ts6Var = new ts6(vs6Var2, b);
                if (z2) {
                    TL_account.Password password2 = vs6Var2.n;
                    TLRPC.TL_inputCheckPasswordSRP d4 = e9a.d(c2, password2.srp_id, password2.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                    if (d4 == null) {
                        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                        tL_error2.text = "PASSWORD_HASH_INVALID";
                        ts6Var.run(null, tL_error2);
                        return;
                    } else {
                        TLMethod_auth_checkPassword tLMethod_auth_checkPassword = new TLMethod_auth_checkPassword();
                        tLMethod_auth_checkPassword.password = d4;
                        i6 = ((e) vs6Var2.H).currentAccount;
                        ConnectionsManager.getInstance(i6).sendRequest(tLMethod_auth_checkPassword, ts6Var, 10);
                        return;
                    }
                }
                return;
            default:
                nt6 nt6Var = (nt6) this.b;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) this.c;
                nt6Var.U.O1(false, false);
                cn.x1(nt6Var.U.fragmentView.findFocus());
                nt6Var.U.S1((TLRPC.TL_auth_authorization) auth_authorization, true);
                TLRPC.FileLocation fileLocation = nt6Var.T;
                if (fileLocation != null) {
                    Utilities.f.b(new ht6(nt6Var, fileLocation, b2));
                    return;
                }
                return;
        }
    }
}
