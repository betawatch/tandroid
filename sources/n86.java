// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n86(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0722 A[Catch: all -> 0x07c6, InterruptedException -> 0x0808, TryCatch #4 {InterruptedException -> 0x0808, all -> 0x07c6, blocks: (B:129:0x0603, B:131:0x0607, B:133:0x0611, B:134:0x061b, B:136:0x0623, B:138:0x0639, B:140:0x0640, B:143:0x0646, B:146:0x064c, B:148:0x0654, B:150:0x066b, B:152:0x066f, B:153:0x067d, B:154:0x0687, B:161:0x06c1, B:162:0x06c8, B:167:0x06d1, B:169:0x06d5, B:171:0x06de, B:173:0x06e9, B:175:0x06f1, B:177:0x0710, B:178:0x0718, B:179:0x071e, B:181:0x0722, B:186:0x0732, B:188:0x073d, B:189:0x0744, B:198:0x0694, B:200:0x06ad, B:208:0x074d, B:210:0x0757, B:213:0x075c, B:215:0x0762, B:219:0x0776, B:224:0x078b, B:226:0x078f, B:228:0x0797, B:221:0x079e, B:235:0x07a1), top: B:128:0x0603 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        byte[] bArr;
        int i2;
        long j;
        float sqrt;
        long j2;
        long j3;
        byte[] bArr2;
        String nativeSessionPush;
        String nativeSessionPush2;
        VoIPService sharedInstance;
        eh6 eh6Var;
        int i3;
        int i4;
        byte b = 5;
        byte b2 = 3;
        byte b3 = 2;
        String str = null;
        switch (this.a) {
            case 0:
                r11 r11Var = (r11) this.b;
                de deVar = (de) this.c;
                String str2 = LaunchActivity.G1;
                if (r11Var != null) {
                    r11Var.b();
                }
                deVar.dismiss();
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                String str3 = (String) this.c;
                String str4 = LaunchActivity.G1;
                if (launchActivity.p0.getFragmentStack().isEmpty()) {
                    return;
                }
                launchActivity.p0.getFragmentStack().get(0).presentFragment(new PremiumPreviewFragment(0, Uri.parse(str3).getQueryParameter("ref")));
                return;
            case 2:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                String str5 = LaunchActivity.G1;
                if (!(tLObject instanceof TL_account.resolvedBusinessChatLinks)) {
                    launchActivity2.G0(dk.K(launchActivity2, wi6.M0(2131752691, null), wi6.M0(2131752687, null)));
                    return;
                }
                TL_account.resolvedBusinessChatLinks resolvedbusinesschatlinks = (TL_account.resolvedBusinessChatLinks) tLObject;
                pk7.u1(launchActivity2.P).m4(resolvedbusinesschatlinks.users, false);
                pk7.u1(launchActivity2.P).f4(resolvedbusinesschatlinks.chats, false);
                en7.a0(launchActivity2.P).q1(resolvedbusinesschatlinks.users, resolvedbusinesschatlinks.chats, true, true);
                Bundle bundle = new Bundle();
                TLRPC.Peer peer = resolvedbusinesschatlinks.peer;
                if (peer instanceof TLRPC.TL_peerUser) {
                    bundle.putLong("user_id", peer.user_id);
                } else if ((peer instanceof TLRPC.TL_peerChat) || (peer instanceof TLRPC.TL_peerChannel)) {
                    bundle.putLong("chat_id", peer.channel_id);
                }
                zv1 zv1Var = new zv1(bundle);
                zv1Var.Ma = resolvedbusinesschatlinks;
                launchActivity2.v0(zv1Var, false, true);
                return;
            case 3:
                qb6 qb6Var = (qb6) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList = qb6Var.Z1;
                bi9 bi9Var = qb6Var.j1;
                if (tLObject2 != null) {
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_messages_chats) tLObject2).chats);
                    qb6Var.z2 = false;
                    qb6Var.A2.b(qb6Var.e2 + 4);
                    int i5 = 0;
                    while (true) {
                        if (i5 >= bi9Var.getChildCount()) {
                            i = 0;
                        } else if (bi9Var.getChildAt(i5) instanceof ob6) {
                            i = bi9Var.getChildAt(i5).getTop();
                        } else {
                            i5++;
                        }
                    }
                    qb6Var.t1();
                    if (qb6Var.c2 >= 0 && i != 0) {
                        ((cc6) bi9Var.getLayoutManager()).g1(qb6Var.c2 + 1, i);
                    }
                }
                int max = Math.max(arrayList.size(), qb6Var.D2.e);
                qb6Var.o2.j(max, false);
                qb6Var.o2.setBagePosition(max / qb6Var.D2.f);
                nb6 nb6Var = qb6Var.o2;
                nb6Var.I = true;
                nb6Var.requestLayout();
                return;
            case 4:
                ((qb6) this.b).U0((rh6) this.c, true);
                return;
            case 5:
                jd6 jd6Var = (jd6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                jd6Var.c();
                if (tLObject3 != null) {
                    jd6Var.a.l0((TL_account.Password) tLObject3);
                    return;
                }
                return;
            case 6:
                jd6 jd6Var2 = (jd6) this.b;
                if (((u95) this.c).i()) {
                    xu2.u(null, 2131742401, jd6.d(), R.raw.error, 36);
                    return;
                } else {
                    jd6Var2.v(new u8d(false), false);
                    return;
                }
            case 7:
                ((FiltersSetupActivity) this.c).c0(((jd6) this.b).a.O());
                return;
            case 8:
                pd6 pd6Var = (pd6) this.b;
                if (pd6Var.Q0 == ((vd6) this.c)) {
                    pd6Var.performLongClick();
                    pd6Var.Q0 = null;
                    pd6Var.O0.e(true);
                    return;
                }
                return;
            case 9:
                ((rd6) this.b).m((ci6) this.c, false);
                return;
            case 10:
                zf6 zf6Var = (zf6) this.b;
                ue3 ue3Var = (ue3) this.c;
                zf6Var.getClass();
                DictationAsr.n0();
                SparseArray sparseArray = new SparseArray();
                int i6 = 0;
                while (zf6Var.d) {
                    try {
                        byte[] readIncomingAudio = NativeInstance.readIncomingAudio();
                        long currentTimeMillis = System.currentTimeMillis();
                        if (readIncomingAudio != null) {
                            ByteBuffer order = ByteBuffer.wrap(readIncomingAudio).order(ByteOrder.LITTLE_ENDIAN);
                            while (order.remaining() >= 8) {
                                int i7 = order.getInt();
                                int i8 = order.getInt() << 1;
                                int position = order.position();
                                if (i8 <= order.remaining()) {
                                    order.position(position + i8);
                                    if (i7 != 0 || ((sharedInstance = VoIPService.getSharedInstance()) != null && !sharedInstance.isMicMute())) {
                                        yf6 yf6Var = (yf6) sparseArray.get(i7);
                                        if (yf6Var == null) {
                                            yf6Var = new yf6(zf6Var, i7);
                                            bArr = readIncomingAudio;
                                            long j4 = zf6Var.f;
                                            i2 = i8;
                                            zf6Var.f = j4 + 1;
                                            yf6Var.f = j4;
                                            if (i7 == 0 && zf6Var.c) {
                                                ExecutorService executorService = DictationLid.a;
                                                yf6Var.k = pk7.e1().getString("tinylid_lang", str);
                                            }
                                            sparseArray.put(i7, yf6Var);
                                        } else {
                                            bArr = readIncomingAudio;
                                            i2 = i8;
                                        }
                                        int i9 = i2 / 2;
                                        if (i9 == 0) {
                                            j = currentTimeMillis;
                                            sqrt = 0.0f;
                                        } else {
                                            double d = 0.0d;
                                            int i10 = 0;
                                            while (i10 < i9) {
                                                int i11 = (i10 << 1) + position;
                                                double d2 = (short) ((bArr[i11] & 255) | (bArr[i11 + 1] << 8));
                                                d += d2 * d2;
                                                i10++;
                                                currentTimeMillis = currentTimeMillis;
                                            }
                                            j = currentTimeMillis;
                                            sqrt = (float) Math.sqrt(d / i9);
                                        }
                                        boolean z = sqrt >= 400.0f;
                                        if (z) {
                                            j2 = j;
                                            yf6Var.e = j2;
                                        } else {
                                            j2 = j;
                                        }
                                        if (yf6Var.d == null) {
                                            if (z && i6 < 4) {
                                                String str6 = yf6Var.k;
                                                ue3 A0 = str6 != null ? DictationAsr.A0(str6, ue3Var, false) : null;
                                                if (A0 == null || !DictationAsr.S((np3) A0.b)) {
                                                    A0 = ue3Var;
                                                }
                                                sp3 c = sp3.c(A0, yf6Var);
                                                yf6Var.d = c;
                                                if (c != null) {
                                                    i6++;
                                                    yf6Var.h = 0;
                                                    yf6Var.g = 0;
                                                    yf6Var.e();
                                                    yf6Var.c(0, yf6Var.c, yf6Var.b);
                                                    sp3 sp3Var = yf6Var.d;
                                                    byte[] bArr3 = yf6Var.b;
                                                    int i12 = yf6Var.c;
                                                    j3 = 0;
                                                    long j5 = sp3Var.c;
                                                    if (j5 != 0) {
                                                        nativeSessionPush2 = DictationAsr.nativeSessionPush(j5, bArr3, 0, i12);
                                                        sp3Var.b(nativeSessionPush2);
                                                    }
                                                    yf6Var.c = 0;
                                                    if (yf6Var.d == null) {
                                                        bArr2 = bArr;
                                                        yf6Var.d(position, i2, bArr2);
                                                        readIncomingAudio = bArr2;
                                                        currentTimeMillis = j2;
                                                        str = null;
                                                    }
                                                }
                                            }
                                            j3 = 0;
                                            if (yf6Var.d == null) {
                                            }
                                        } else {
                                            j3 = 0;
                                        }
                                        bArr2 = bArr;
                                        int i13 = i2;
                                        yf6Var.c(position, i13, bArr2);
                                        sp3 sp3Var2 = yf6Var.d;
                                        long j6 = sp3Var2.c;
                                        if (j6 != j3) {
                                            nativeSessionPush = DictationAsr.nativeSessionPush(j6, bArr2, position, i13);
                                            sp3Var2.b(nativeSessionPush);
                                        }
                                        yf6Var.a();
                                        readIncomingAudio = bArr2;
                                        currentTimeMillis = j2;
                                        str = null;
                                    }
                                }
                            }
                        }
                        long j7 = currentTimeMillis;
                        while (true) {
                            Runnable runnable = (Runnable) zf6Var.b.poll();
                            if (runnable != null) {
                                runnable.run();
                            } else {
                                for (int i14 = 0; i14 < sparseArray.size(); i14++) {
                                    yf6 yf6Var2 = (yf6) sparseArray.valueAt(i14);
                                    long j8 = j7 - yf6Var2.e;
                                    sp3 sp3Var3 = yf6Var2.d;
                                    if (sp3Var3 != null) {
                                        if (j8 > 6000) {
                                            sp3Var3.a();
                                            yf6Var2.d = null;
                                            i6--;
                                            yf6Var2.b();
                                            yf6Var2.e();
                                        } else if (j8 > 1600 && yf6Var2.i && !yf6Var2.j.isEmpty()) {
                                            yf6Var2.b();
                                            yf6Var2.g = yf6Var2.h;
                                        }
                                    }
                                }
                                Thread.sleep(60L);
                                str = null;
                            }
                        }
                    } catch (InterruptedException unused) {
                        for (int i15 = 0; i15 < sparseArray.size(); i15++) {
                            yf6 yf6Var3 = (yf6) sparseArray.valueAt(i15);
                            sp3 sp3Var4 = yf6Var3.d;
                            if (sp3Var4 != null) {
                                sp3Var4.a();
                                yf6Var3.d = null;
                            }
                            yf6Var3.b();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            zf4.e("Dictation: live captions", th);
                            for (int i16 = 0; i16 < sparseArray.size(); i16++) {
                                yf6 yf6Var4 = (yf6) sparseArray.valueAt(i16);
                                sp3 sp3Var5 = yf6Var4.d;
                                if (sp3Var5 != null) {
                                    sp3Var5.a();
                                    yf6Var4.d = null;
                                }
                                yf6Var4.b();
                            }
                            return;
                        } catch (Throwable th2) {
                            for (int i17 = 0; i17 < sparseArray.size(); i17++) {
                                yf6 yf6Var5 = (yf6) sparseArray.valueAt(i17);
                                sp3 sp3Var6 = yf6Var5.d;
                                if (sp3Var6 != null) {
                                    sp3Var6.a();
                                    yf6Var5.d = null;
                                }
                                yf6Var5.b();
                            }
                            throw th2;
                        }
                    }
                }
                for (int i18 = 0; i18 < sparseArray.size(); i18++) {
                    yf6 yf6Var6 = (yf6) sparseArray.valueAt(i18);
                    sp3 sp3Var7 = yf6Var6.d;
                    if (sp3Var7 != null) {
                        sp3Var7.a();
                        yf6Var6.d = null;
                    }
                    yf6Var6.b();
                }
                return;
            case 11:
                ((qob) this.b).L(ProfileActivity.d3(((ug6) this.c).c));
                return;
            case 12:
                kf8 kf8Var = (kf8) this.b;
                bm.g(((pg6) this.c).w);
                if (bm.G3()) {
                    Toast.makeText(kf8Var.getContext(), wi6.M0(2131743671, null), 0).show();
                    return;
                }
                return;
            case 13:
                kf8 kf8Var2 = (kf8) this.b;
                ug6 ug6Var = (ug6) this.c;
                long j9 = ug6Var.c;
                vg8 vg8Var = kf8Var2.j0;
                if (j9 != znc.h(vg8Var.d2).e() && ((eh6Var = kf8Var2.i0.B0) == null || j9 != qi3.n(eh6Var.l()))) {
                    if (vg8Var.o3 != null) {
                        for (int i19 = 0; i19 < vg8Var.o3.peers.size(); i19++) {
                            if (j9 != qi3.n(vg8Var.o3.peers.get(i19).peer)) {
                            }
                        }
                    }
                    Context context = kf8Var2.getContext();
                    long j10 = ug6Var.c;
                    xp0 xp0Var = new xp0(kf8Var2, ug6Var, b);
                    m83 m83Var = new m83(b3);
                    ry0 ry0Var = new ry0(1, (k0c) m83Var, context, false);
                    ry0Var.F();
                    LinearLayout i20 = nu9.i(context, 1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 20.0f);
                    r1c.X(textView, p0c.d5, m83Var);
                    textView.setTypeface(bm.o());
                    textView.setText(wi6.M0(2131751452, null));
                    i20.addView(textView, o6f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
                    jm5 jm5Var = new jm5(context, m83Var);
                    jm5Var.setText(wi6.M0(2131751549, null));
                    i20.addView(jm5Var, o6f.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                    dj2 dj2Var = new dj2(4, 21, m83Var, context, true);
                    yi2 checkBoxRound = dj2Var.getCheckBoxRound();
                    int i21 = p0c.P6;
                    int i22 = p0c.a7;
                    int i23 = p0c.e7;
                    checkBoxRound.b(i21, i22, i23);
                    dj2Var.e(wi6.M0(2131751458, null), null, false, true, false);
                    dj2Var.setOnClickListener(new le(dj2Var, b3));
                    int i24 = p0c.c6;
                    tx9 d0 = p0c.d0(p0c.u0(i24, m83Var), 2, -1);
                    n1c M = r1c.M(i24);
                    dj2Var.setBackground(d0);
                    r1c.j(dj2Var, d0, null, M, m83Var);
                    i20.addView(dj2Var, o6f.o(-1, -2));
                    dj2 dj2Var2 = new dj2(4, 21, m83Var, context, true);
                    dj2Var2.getCheckBoxRound().b(i21, i22, i23);
                    dj2Var2.e(wi6.a0(null, null, 2131751543, qi3.k(znc.t0, j10)), null, false, true, false);
                    dj2Var2.setOnClickListener(new le(dj2Var2, (byte) 3));
                    tx9 d02 = p0c.d0(p0c.u0(i24, m83Var), 2, -1);
                    n1c M2 = r1c.M(i24);
                    dj2Var2.setBackground(d02);
                    r1c.j(dj2Var2, d02, null, M2, m83Var);
                    i20.addView(dj2Var2, o6f.o(-1, -2));
                    dj2 dj2Var3 = new dj2(4, 21, m83Var, context, true);
                    dj2Var3.getCheckBoxRound().b(i21, i22, i23);
                    dj2Var3.e(wi6.a0(null, null, 2131751524, qi3.k(znc.t0, j10)), null, false, false, false);
                    dj2Var3.setOnClickListener(new le(dj2Var3, (byte) 4));
                    tx9 d03 = p0c.d0(p0c.u0(i24, m83Var), 2, -1);
                    n1c M3 = r1c.M(i24);
                    dj2Var3.setBackground(d03);
                    r1c.j(dj2Var3, d03, null, M3, m83Var);
                    i20.addView(dj2Var3, o6f.o(-1, -2));
                    wxb wxbVar = new wxb(context, m83Var);
                    wxbVar.setBackgroundColor(-16777216);
                    wxbVar.setFixedSize(12);
                    i20.addView(wxbVar, o6f.o(-1, -2));
                    FrameLayout frameLayout = new FrameLayout(context);
                    l61 l61Var = new l61(m83Var, context, true);
                    l61Var.i(wi6.M0(2131751469, null), false, true);
                    l61Var.setOnClickListener(new hi(dj2Var, dj2Var2, dj2Var3, xp0Var, ry0Var, (byte) 8));
                    frameLayout.addView(l61Var, o6f.d(-1, 48.0f, xw7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
                    i20.addView(frameLayout, o6f.o(-1, -2));
                    ry0Var.N = i20;
                    ry0Var.show();
                    return;
                }
                TLMethod_phone_deleteGroupCallMessages tLMethod_phone_deleteGroupCallMessages = new TLMethod_phone_deleteGroupCallMessages();
                tLMethod_phone_deleteGroupCallMessages.call = kf8Var2.P;
                tLMethod_phone_deleteGroupCallMessages.messages.add(Integer.valueOf(ug6Var.a));
                ConnectionsManager.getInstance(kf8Var2.O).sendRequest(tLMethod_phone_deleteGroupCallMessages, null);
                kf8Var2.b(ug6Var.a);
                return;
            case 14:
                eh6 eh6Var2 = (eh6) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                int size = arrayList2.size();
                int i25 = 0;
                while (i25 < size) {
                    Object obj = arrayList2.get(i25);
                    i25++;
                    TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) obj;
                    xw7.f(eh6Var2.e).k(xw7.I2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.TRUE);
                }
                return;
            case 15:
                ck6 ck6Var = (ck6) this.b;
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
                bm.g3(new sz5(ck6Var, createBitmap2, gLSurfaceView, (byte) 20));
                return;
            case 16:
                ck6 ck6Var2 = (ck6) this.b;
                pk6 pk6Var = (pk6) this.c;
                ck6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                ck6Var2.h0(pk6Var.f);
                ck6Var2.y = false;
                return;
            case 17:
                ((EditText) this.b).removeTextChangedListener((c00) this.c);
                return;
            case 18:
                nm6 nm6Var = (nm6) this.b;
                Runnable runnable2 = (Runnable) this.c;
                lm6 lm6Var = nm6Var.a;
                int i26 = 0;
                while (true) {
                    ym2[] ym2VarArr = lm6Var.f;
                    if (i26 >= ym2VarArr.length) {
                        runnable2.run();
                        lm6Var.e = false;
                        return;
                    } else {
                        ym2VarArr[i26].E(0.0f);
                        i26++;
                    }
                }
            case 19:
                vm6 vm6Var = (vm6) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                cp6 cp6Var = vm6Var.E;
                cp6Var.H1(false, false);
                bm.x1(vm6Var.a);
                cp6Var.L1((TLRPC.TL_auth_authorization) tLObject4, false);
                return;
            case 20:
                vm6 vm6Var2 = (vm6) this.b;
                String str7 = (String) this.c;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = vm6Var2.n.current_algo;
                boolean z2 = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow;
                byte[] c2 = z2 ? x2a.c(bm.k1(str7), (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
                tm6 tm6Var = new tm6(vm6Var2, b3);
                if (z2) {
                    TL_account.Password password = vm6Var2.n;
                    TLRPC.TL_inputCheckPasswordSRP d3 = x2a.d(c2, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                    if (d3 == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "PASSWORD_HASH_INVALID";
                        tm6Var.run(null, tL_error);
                        return;
                    } else {
                        TLMethod_auth_checkPassword tLMethod_auth_checkPassword = new TLMethod_auth_checkPassword();
                        tLMethod_auth_checkPassword.password = d3;
                        i3 = ((e) vm6Var2.E).currentAccount;
                        ConnectionsManager.getInstance(i3).sendRequest(tLMethod_auth_checkPassword, tm6Var, 10);
                        return;
                    }
                }
                return;
            case 21:
                nn6 nn6Var = (nn6) this.b;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) this.c;
                nn6Var.R.H1(false, false);
                bm.x1(nn6Var.R.fragmentView.findFocus());
                nn6Var.R.L1((TLRPC.TL_auth_authorization) auth_authorization, true);
                TLRPC.FileLocation fileLocation = nn6Var.Q;
                if (fileLocation != null) {
                    Utilities.f.b(new n86(nn6Var, fileLocation, (byte) 22));
                    return;
                }
                return;
            case 22:
                nn6 nn6Var2 = (nn6) this.b;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) this.c;
                i4 = ((e) nn6Var2.R).currentAccount;
                pk7 u1 = pk7.u1(i4);
                if (fileLocation2 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(uf4.B(4));
                    sb.append("/");
                    sb.append(fileLocation2.volume_id);
                    sb.append("_");
                    u1.I2 = nu9.l(sb, fileLocation2.local_id, ".jpg");
                    u1.getFileLoader().k0(false, 16777216, u1.I2, true);
                    return;
                }
                return;
            case 23:
                on6 on6Var = (on6) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                cp6 cp6Var2 = on6Var.H;
                cp6Var2.H1(false, true);
                if (tL_error2 != null) {
                    if (tL_error2.text.equals("2FA_RECENT_CONFIRM")) {
                        cp6Var2.I1(wi6.M0(2131745660, null), wi6.M0(2131745704, "ResetAccountCancelledAlert"));
                        return;
                    } else {
                        cp6Var2.I1(wi6.M0(2131745660, null), tL_error2.text);
                        return;
                    }
                }
                if (on6Var.r == null || on6Var.s == null || on6Var.w == null) {
                    cp6Var2.T1(0, true, null, true);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("phoneFormated", on6Var.r);
                bundle2.putString("phoneHash", on6Var.s);
                bundle2.putString("code", on6Var.w);
                cp6Var2.T1(5, true, bundle2, false);
                return;
            case 24:
                ((fo6) this.b).v0.L1((TLRPC.TL_auth_authorization) ((TLObject) this.c), false);
                return;
            case 25:
                ((fo6) this.b).h0 = ((TLRPC.TL_error) this.c).text;
                return;
            case 26:
                fo6 fo6Var = (fo6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = wi6.M0(2131752554, null);
                alertDialog$Builder.a.U = wi6.a0("CancelLinkSuccess", null, 2131752555, m0c.k(new StringBuilder("+"), fo6Var.b, mh8.g()));
                alertDialog$Builder.j(wi6.M0(2131751997, null), null);
                alertDialog$Builder.a.setOnDismissListener(new bo6(fo6Var, b2));
                alertDialog$Builder.o();
                return;
            case 27:
                fo6 fo6Var2 = (fo6) this.b;
                Runnable runnable3 = (Runnable) this.c;
                lm2 lm2Var = fo6Var2.f;
                int i27 = 0;
                while (true) {
                    ym2[] ym2VarArr2 = lm2Var.f;
                    if (i27 >= ym2VarArr2.length) {
                        runnable3.run();
                        lm2Var.e = false;
                        return;
                    } else {
                        ym2VarArr2[i27].E(0.0f);
                        i27++;
                    }
                }
            case 28:
                ((zh3) this.b).a((String) this.c);
                return;
            default:
                bp6 bp6Var = (bp6) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                cp6 cp6Var3 = bp6Var.j0;
                SharedPreferences e1 = pk7.e1();
                if (!e1.getBoolean("firstloginshow", true) && !cp6Var3.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    cp6Var3.f0++;
                    try {
                        cp6Var3.getParentActivity().requestPermissions((String[]) arrayList3.toArray(new String[0]), 7);
                        return;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        cp6Var3.O1();
                        return;
                    }
                }
                e1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(cp6Var3.getParentActivity());
                int i28 = p0c.F5;
                alertDialog$Builder2.l(R.raw.incoming_calls, 46, p0c.v0(null, i28, false), null);
                alertDialog$Builder2.m(i28, null);
                alertDialog$Builder2.j(wi6.M0(2131751727, "Continue"), null);
                String M0 = wi6.M0(2131754263, "AllowFillNumber");
                de deVar2 = alertDialog$Builder2.a;
                deVar2.U = M0;
                cp6Var3.n = cp6Var3.showDialog(deVar2, true, null);
                cp6Var3.d0 = true;
                return;
        }
    }
}
