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
import android.util.Log;
import android.util.SparseArray;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.gms.tasks.CancellationTokenSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c96(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:213:0x07e6 A[Catch: all -> 0x0881, InterruptedException -> 0x08c5, TryCatch #4 {InterruptedException -> 0x08c5, all -> 0x0881, blocks: (B:161:0x06c6, B:163:0x06ca, B:165:0x06d4, B:166:0x06de, B:168:0x06e6, B:170:0x06fc, B:172:0x0703, B:175:0x0709, B:178:0x070f, B:180:0x0717, B:182:0x072d, B:184:0x0731, B:185:0x073f, B:186:0x0748, B:193:0x078a, B:194:0x078c, B:199:0x0795, B:201:0x0799, B:203:0x07a2, B:205:0x07ad, B:207:0x07b5, B:209:0x07d4, B:210:0x07dc, B:211:0x07e2, B:213:0x07e6, B:217:0x07ec, B:219:0x07f7, B:220:0x07fe, B:228:0x0755, B:230:0x0773, B:238:0x0806, B:240:0x0810, B:243:0x0816, B:245:0x081c, B:249:0x0830, B:254:0x0845, B:256:0x0849, B:258:0x0851, B:251:0x0858, B:265:0x085b), top: B:160:0x06c6 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ByteBuffer byteBuffer;
        float sqrt;
        long j;
        String nativeSessionPush;
        String nativeSessionPush2;
        VoIPService sharedInstance;
        cd6 cd6Var;
        int i2;
        int i3;
        kd7 kd7Var;
        byte b = 16;
        byte b2 = 5;
        byte b3 = 12;
        byte b4 = 10;
        byte b5 = 2;
        String str = null;
        byte b6 = 0;
        switch (this.a) {
            case 0:
                i96 i96Var = (i96) this.b;
                TLObject tLObject = (TLObject) this.c;
                i96Var.c();
                if (tLObject != null) {
                    i96Var.a.k0((TL_account.Password) tLObject);
                    return;
                }
                return;
            case 1:
                ((FiltersSetupActivity) this.c).c0(((i96) this.b).a.N());
                return;
            case 2:
                o96 o96Var = (o96) this.b;
                if (o96Var.P0 == ((u96) this.c)) {
                    o96Var.performLongClick();
                    o96Var.P0 = null;
                    o96Var.N0.e(true);
                    return;
                }
                return;
            case 3:
                ((q96) this.b).m((ae6) this.c, false);
                return;
            case 4:
                yb6 yb6Var = (yb6) this.b;
                un3 un3Var = (un3) this.c;
                yb6Var.getClass();
                DictationAsr.R();
                SparseArray sparseArray = new SparseArray();
                int i4 = 0;
                while (yb6Var.d) {
                    try {
                        byte[] readIncomingAudio = NativeInstance.readIncomingAudio();
                        long currentTimeMillis = System.currentTimeMillis();
                        if (readIncomingAudio != null) {
                            ByteBuffer order = ByteBuffer.wrap(readIncomingAudio).order(ByteOrder.LITTLE_ENDIAN);
                            while (order.remaining() >= 8) {
                                int i5 = order.getInt();
                                int i6 = order.getInt() << 1;
                                int position = order.position();
                                if (i6 <= order.remaining()) {
                                    order.position(position + i6);
                                    if (i5 != 0 || ((sharedInstance = VoIPService.getSharedInstance()) != null && !sharedInstance.isMicMute())) {
                                        xb6 xb6Var = (xb6) sparseArray.get(i5);
                                        if (xb6Var == null) {
                                            xb6Var = new xb6(yb6Var, i5);
                                            i = i6;
                                            long j2 = yb6Var.f;
                                            yb6Var.f = j2 + 1;
                                            xb6Var.f = j2;
                                            if (i5 == 0 && yb6Var.c) {
                                                ExecutorService executorService = DictationLid.a;
                                                xb6Var.k = fg7.e1().getString("tinylid_lang", str);
                                            }
                                            sparseArray.put(i5, xb6Var);
                                        } else {
                                            i = i6;
                                        }
                                        int i7 = i / 2;
                                        if (i7 == 0) {
                                            byteBuffer = order;
                                            sqrt = 0.0f;
                                        } else {
                                            double d = 0.0d;
                                            int i8 = 0;
                                            while (i8 < i7) {
                                                int i9 = position + (i8 << 1);
                                                short s = (short) ((readIncomingAudio[i9] & 255) | (readIncomingAudio[i9 + 1] << 8));
                                                ByteBuffer byteBuffer2 = order;
                                                double d2 = s;
                                                d = (d2 * d2) + d;
                                                i8++;
                                                order = byteBuffer2;
                                            }
                                            byteBuffer = order;
                                            sqrt = (float) Math.sqrt(d / i7);
                                        }
                                        boolean z = sqrt >= 400.0f;
                                        if (z) {
                                            xb6Var.e = currentTimeMillis;
                                        }
                                        if (xb6Var.d == null) {
                                            if (z && i4 < 4) {
                                                String str2 = xb6Var.k;
                                                un3 a0 = str2 != null ? DictationAsr.a0(str2, un3Var, false) : null;
                                                if (a0 == null || !DictationAsr.B((sn3) a0.b)) {
                                                    a0 = un3Var;
                                                }
                                                wn3 c = wn3.c(a0, xb6Var);
                                                xb6Var.d = c;
                                                if (c != null) {
                                                    i4++;
                                                    xb6Var.h = 0;
                                                    xb6Var.g = 0;
                                                    xb6Var.e();
                                                    xb6Var.c(0, xb6Var.c, xb6Var.b);
                                                    wn3 wn3Var = xb6Var.d;
                                                    byte[] bArr = xb6Var.b;
                                                    int i10 = xb6Var.c;
                                                    j = 0;
                                                    long j3 = wn3Var.c;
                                                    if (j3 != 0) {
                                                        nativeSessionPush2 = DictationAsr.nativeSessionPush(j3, bArr, 0, i10);
                                                        wn3Var.b(nativeSessionPush2);
                                                    }
                                                    xb6Var.c = 0;
                                                    if (xb6Var.d == null) {
                                                        xb6Var.d(position, i, readIncomingAudio);
                                                        order = byteBuffer;
                                                        str = null;
                                                    }
                                                }
                                            }
                                            j = 0;
                                            if (xb6Var.d == null) {
                                            }
                                        } else {
                                            j = 0;
                                        }
                                        xb6Var.c(position, i, readIncomingAudio);
                                        wn3 wn3Var2 = xb6Var.d;
                                        long j4 = wn3Var2.c;
                                        if (j4 != j) {
                                            nativeSessionPush = DictationAsr.nativeSessionPush(j4, readIncomingAudio, position, i);
                                            wn3Var2.b(nativeSessionPush);
                                        }
                                        xb6Var.a();
                                        order = byteBuffer;
                                        str = null;
                                    }
                                }
                            }
                        }
                        while (true) {
                            Runnable runnable = (Runnable) yb6Var.b.poll();
                            if (runnable != null) {
                                runnable.run();
                            } else {
                                int i11 = i4;
                                for (int i12 = 0; i12 < sparseArray.size(); i12++) {
                                    xb6 xb6Var2 = (xb6) sparseArray.valueAt(i12);
                                    long j5 = currentTimeMillis - xb6Var2.e;
                                    wn3 wn3Var3 = xb6Var2.d;
                                    if (wn3Var3 != null) {
                                        if (j5 > 6000) {
                                            wn3Var3.a();
                                            xb6Var2.d = null;
                                            i11--;
                                            xb6Var2.b();
                                            xb6Var2.e();
                                        } else if (j5 > 1600 && xb6Var2.i && !xb6Var2.j.isEmpty()) {
                                            xb6Var2.b();
                                            xb6Var2.g = xb6Var2.h;
                                        }
                                    }
                                }
                                Thread.sleep(60L);
                                i4 = i11;
                                str = null;
                            }
                        }
                    } catch (InterruptedException unused) {
                        for (int i13 = 0; i13 < sparseArray.size(); i13++) {
                            xb6 xb6Var3 = (xb6) sparseArray.valueAt(i13);
                            wn3 wn3Var4 = xb6Var3.d;
                            if (wn3Var4 != null) {
                                wn3Var4.a();
                                xb6Var3.d = null;
                            }
                            xb6Var3.b();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            Log.e("Dictation", "live captions", th);
                            for (int i14 = 0; i14 < sparseArray.size(); i14++) {
                                xb6 xb6Var4 = (xb6) sparseArray.valueAt(i14);
                                wn3 wn3Var5 = xb6Var4.d;
                                if (wn3Var5 != null) {
                                    wn3Var5.a();
                                    xb6Var4.d = null;
                                }
                                xb6Var4.b();
                            }
                            return;
                        } catch (Throwable th2) {
                            for (int i15 = 0; i15 < sparseArray.size(); i15++) {
                                xb6 xb6Var5 = (xb6) sparseArray.valueAt(i15);
                                wn3 wn3Var6 = xb6Var5.d;
                                if (wn3Var6 != null) {
                                    wn3Var6.a();
                                    xb6Var5.d = null;
                                }
                                xb6Var5.b();
                            }
                            throw th2;
                        }
                    }
                }
                for (int i16 = 0; i16 < sparseArray.size(); i16++) {
                    xb6 xb6Var6 = (xb6) sparseArray.valueAt(i16);
                    wn3 wn3Var7 = xb6Var6.d;
                    if (wn3Var7 != null) {
                        wn3Var7.a();
                        xb6Var6.d = null;
                    }
                    xb6Var6.b();
                }
                return;
            case 5:
                ((ohb) this.b).L(ProfileActivity.Q2(((sc6) this.c).c));
                return;
            case 6:
                l98 l98Var = (l98) this.b;
                gl.g(((nc6) this.c).w);
                if (gl.D3()) {
                    Toast.makeText(l98Var.getContext(), ue6.M0(2131743837, null), 0).show();
                    return;
                }
                return;
            case 7:
                l98 l98Var2 = (l98) this.b;
                sc6 sc6Var = (sc6) this.c;
                long j6 = sc6Var.c;
                ya8 ya8Var = l98Var2.j0;
                if (j6 != dgc.h(ya8Var.s2).e() && ((cd6Var = l98Var2.i0.B0) == null || j6 != bh3.n(cd6Var.l()))) {
                    if (ya8Var.D3 != null) {
                        for (int i17 = 0; i17 < ya8Var.D3.peers.size(); i17++) {
                            if (j6 != bh3.n(ya8Var.D3.peers.get(i17).peer)) {
                            }
                        }
                    }
                    Context context = l98Var2.getContext();
                    long j7 = sc6Var.c;
                    bp0 bp0Var = new bp0(l98Var2, sc6Var, b2);
                    c73 c73Var = new c73(b5);
                    yx0 yx0Var = new yx0(1, (atb) c73Var, context, false);
                    yx0Var.G();
                    LinearLayout i18 = nm9.i(context, 1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 20.0f);
                    cub.X(textView, etb.j5, c73Var);
                    textView.setTypeface(gl.o());
                    textView.setText(ue6.M0(2131751453, null));
                    i18.addView(textView, vxe.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
                    li5 li5Var = new li5(context, c73Var);
                    li5Var.setText(ue6.M0(2131751550, null));
                    i18.addView(li5Var, vxe.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                    vh2 vh2Var = new vh2(context, 4, 21, true, c73Var);
                    qh2 checkBoxRound = vh2Var.getCheckBoxRound();
                    int i19 = etb.V6;
                    int i20 = etb.g7;
                    int i21 = etb.k7;
                    checkBoxRound.b(i19, i20, i21);
                    vh2Var.e(ue6.M0(2131751459, null), null, false, true, false);
                    vh2Var.setOnClickListener(new pd(vh2Var, b5));
                    int i22 = etb.i6;
                    rf0 f0 = etb.f0(etb.v0(i22, c73Var), 2, -1);
                    ytb M = cub.M(i22);
                    vh2Var.setBackground(f0);
                    cub.j(vh2Var, f0, null, M, c73Var);
                    i18.addView(vh2Var, vxe.o(-1, -2));
                    vh2 vh2Var2 = new vh2(context, 4, 21, true, c73Var);
                    vh2Var2.getCheckBoxRound().b(i19, i20, i21);
                    vh2Var2.e(ue6.a0(null, null, 2131751544, bh3.k(dgc.t0, j7)), null, false, true, false);
                    vh2Var2.setOnClickListener(new pd(vh2Var2, (byte) 3));
                    rf0 f02 = etb.f0(etb.v0(i22, c73Var), 2, -1);
                    ytb M2 = cub.M(i22);
                    vh2Var2.setBackground(f02);
                    cub.j(vh2Var2, f02, null, M2, c73Var);
                    i18.addView(vh2Var2, vxe.o(-1, -2));
                    vh2 vh2Var3 = new vh2(context, 4, 21, true, c73Var);
                    vh2Var3.getCheckBoxRound().b(i19, i20, i21);
                    vh2Var3.e(ue6.a0(null, null, 2131751525, bh3.k(dgc.t0, j7)), null, false, false, false);
                    vh2Var3.setOnClickListener(new pd(vh2Var3, (byte) 4));
                    rf0 f03 = etb.f0(etb.v0(i22, c73Var), 2, -1);
                    ytb M3 = cub.M(i22);
                    vh2Var3.setBackground(f03);
                    cub.j(vh2Var3, f03, null, M3, c73Var);
                    i18.addView(vh2Var3, vxe.o(-1, -2));
                    nqb nqbVar = new nqb(context, c73Var);
                    nqbVar.setBackgroundColor(-16777216);
                    nqbVar.setFixedSize(12);
                    i18.addView(nqbVar, vxe.o(-1, -2));
                    FrameLayout frameLayout = new FrameLayout(context);
                    o51 o51Var = new o51(c73Var, context, true);
                    o51Var.i(ue6.M0(2131751470, null), false, true);
                    o51Var.setOnClickListener(new mh(vh2Var, vh2Var2, vh2Var3, bp0Var, yx0Var, (byte) 8));
                    frameLayout.addView(o51Var, vxe.d(-1, 48.0f, or7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
                    i18.addView(frameLayout, vxe.o(-1, -2));
                    yx0Var.N = i18;
                    yx0Var.show();
                    return;
                }
                TL_phone.deleteGroupCallMessages deletegroupcallmessages = new TL_phone.deleteGroupCallMessages();
                deletegroupcallmessages.call = l98Var2.P;
                deletegroupcallmessages.messages.add(Integer.valueOf(sc6Var.a));
                ConnectionsManager.getInstance(l98Var2.O).sendRequest(deletegroupcallmessages, null);
                l98Var2.b(sc6Var.a);
                return;
            case 8:
                cd6 cd6Var2 = (cd6) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                int i23 = 0;
                while (i23 < size) {
                    Object obj = arrayList.get(i23);
                    i23++;
                    TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) obj;
                    or7.f(cd6Var2.e).k(or7.G2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.TRUE);
                }
                return;
            case 9:
                ag6 ag6Var = (ag6) this.b;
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
                gl.d3(new uv5(ag6Var, createBitmap2, gLSurfaceView, b));
                return;
            case 10:
                ag6 ag6Var2 = (ag6) this.b;
                ng6 ng6Var = (ng6) this.c;
                ag6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                ag6Var2.h0(ng6Var.f);
                ag6Var2.y = false;
                return;
            case 11:
                ((EditText) this.b).removeTextChangedListener((cz) this.c);
                return;
            case 12:
                ki6 ki6Var = (ki6) this.b;
                Runnable runnable2 = (Runnable) this.c;
                ii6 ii6Var = ki6Var.a;
                int i24 = 0;
                while (true) {
                    rl2[] rl2VarArr = ii6Var.f;
                    if (i24 >= rl2VarArr.length) {
                        runnable2.run();
                        ii6Var.e = false;
                        return;
                    } else {
                        rl2VarArr[i24].D(0.0f);
                        i24++;
                    }
                }
            case 13:
                si6 si6Var = (si6) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                xk6 xk6Var = si6Var.E;
                xk6Var.y1(false, false);
                gl.u1(si6Var.a);
                xk6Var.C1((TLRPC.TL_auth_authorization) tLObject2, false);
                return;
            case 14:
                si6 si6Var2 = (si6) this.b;
                String str3 = (String) this.c;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = si6Var2.n.current_algo;
                boolean z2 = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow;
                byte[] c2 = z2 ? yw9.c(gl.h1(str3), (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
                qi6 qi6Var = new qi6(si6Var2, b5);
                if (z2) {
                    TL_account.Password password = si6Var2.n;
                    TLRPC.TL_inputCheckPasswordSRP d3 = yw9.d(c2, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                    if (d3 == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "PASSWORD_HASH_INVALID";
                        qi6Var.run(null, tL_error);
                        return;
                    } else {
                        TLRPC.TL_auth_checkPassword tL_auth_checkPassword = new TLRPC.TL_auth_checkPassword();
                        tL_auth_checkPassword.password = d3;
                        i2 = ((e) si6Var2.E).currentAccount;
                        ConnectionsManager.getInstance(i2).sendRequest(tL_auth_checkPassword, qi6Var, 10);
                        return;
                    }
                }
                return;
            case 15:
                jj6 jj6Var = (jj6) this.b;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) this.c;
                jj6Var.Q.y1(false, false);
                gl.u1(jj6Var.Q.fragmentView.findFocus());
                jj6Var.Q.C1((TLRPC.TL_auth_authorization) auth_authorization, true);
                TLRPC.FileLocation fileLocation = jj6Var.P;
                if (fileLocation != null) {
                    Utilities.f.c(new c96(jj6Var, fileLocation, b));
                    return;
                }
                return;
            case 16:
                jj6 jj6Var2 = (jj6) this.b;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) this.c;
                i3 = ((e) jj6Var2.Q).currentAccount;
                fg7 s1 = fg7.s1(i3);
                if (fileLocation2 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(ud4.A(4));
                    sb.append("/");
                    sb.append(fileLocation2.volume_id);
                    sb.append("_");
                    s1.G2 = nm9.k(sb, fileLocation2.local_id, ".jpg");
                    s1.getFileLoader().j0(false, 16777216, s1.G2, true);
                    return;
                }
                return;
            case 17:
                kj6 kj6Var = (kj6) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                xk6 xk6Var2 = kj6Var.H;
                xk6Var2.y1(false, true);
                if (tL_error2 != null) {
                    if (tL_error2.text.equals("2FA_RECENT_CONFIRM")) {
                        xk6Var2.z1(ue6.M0(2131745788, null), ue6.M0(2131745832, "ResetAccountCancelledAlert"));
                        return;
                    } else {
                        xk6Var2.z1(ue6.M0(2131745788, null), tL_error2.text);
                        return;
                    }
                }
                if (kj6Var.r == null || kj6Var.s == null || kj6Var.w == null) {
                    xk6Var2.J1(0, true, null, true);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("phoneFormated", kj6Var.r);
                bundle.putString("phoneHash", kj6Var.s);
                bundle.putString("code", kj6Var.w);
                xk6Var2.J1(5, true, bundle, false);
                return;
            case 18:
                ak6 ak6Var = (ak6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = ue6.M0(2131752552, null);
                alertDialog$Builder.a.U = ue6.a0("CancelLinkSuccess", null, 2131752553, psb.l(new StringBuilder("+"), ak6Var.b, pb8.f()));
                alertDialog$Builder.j(ue6.M0(2131751998, null), null);
                alertDialog$Builder.a.setOnDismissListener(new vj6(ak6Var, b6));
                alertDialog$Builder.o();
                return;
            case 19:
                ((ak6) this.b).h0 = ((TLRPC.TL_error) this.c).text;
                return;
            case 20:
                ((ak6) this.b).v0.C1((TLRPC.TL_auth_authorization) ((TLObject) this.c), false);
                return;
            case 21:
                ak6 ak6Var2 = (ak6) this.b;
                Runnable runnable3 = (Runnable) this.c;
                dl2 dl2Var = ak6Var2.f;
                int i25 = 0;
                while (true) {
                    rl2[] rl2VarArr2 = dl2Var.f;
                    if (i25 >= rl2VarArr2.length) {
                        runnable3.run();
                        dl2Var.e = false;
                        return;
                    } else {
                        rl2VarArr2[i25].D(0.0f);
                        i25++;
                    }
                }
            case 22:
                ((dl3) this.b).a((String) this.c);
                return;
            case 23:
                wk6 wk6Var = (wk6) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                xk6 xk6Var3 = wk6Var.h0;
                SharedPreferences e1 = fg7.e1();
                if (!e1.getBoolean("firstloginshow", true) && !xk6Var3.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    xk6Var3.getParentActivity().requestPermissions((String[]) arrayList2.toArray(new String[0]), 7);
                    return;
                }
                e1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(xk6Var3.getParentActivity());
                int i26 = etb.L5;
                alertDialog$Builder2.l(R.raw.incoming_calls, 46, etb.w0(null, i26, false), null);
                alertDialog$Builder2.m(i26, null);
                alertDialog$Builder2.j(ue6.M0(2131751728, "Continue"), null);
                String M0 = ue6.M0(2131754263, "AllowFillNumber");
                hd hdVar = alertDialog$Builder2.a;
                hdVar.U = M0;
                xk6Var3.n = xk6Var3.showDialog(hdVar, true, null);
                xk6Var3.d0 = true;
                return;
            case 24:
                wk6 wk6Var2 = (wk6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (wk6Var2.o()) {
                    hd hdVar2 = new hd(3, null, wk6Var2.getContext());
                    hdVar2.setOnCancelListener(new os0(cancellationTokenSource, b3));
                    hdVar2.show();
                    wk6Var2.c0 = hdVar2;
                    return;
                }
                return;
            case 25:
                ((al6) this.b).a0((hd) this.c);
                return;
            case 26:
                in6 in6Var = (in6) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                in6Var.d0 = false;
                if (tL_error3 == null) {
                    an6 l0 = in6Var.l0();
                    in6Var.k0.clear();
                    in6Var.n0(l0);
                    return;
                }
                return;
            case 27:
                zm6 zm6Var = (zm6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                in6 in6Var2 = zm6Var.a;
                an6 l02 = in6Var2.l0();
                in6Var2.j0.add(0, (TLRPC.TL_chatInviteExported) tLObject3);
                TLRPC.ChatFull chatFull = in6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    in6Var2.getMessagesStorage().x1(in6Var2.d.invitesCount, in6Var2.n);
                }
                in6Var2.n0(l02);
                return;
            case 28:
                jp6 jp6Var = (jp6) this.b;
                if (!((boolean[]) this.c)[0] && (kd7Var = jp6Var.R) != null) {
                    kd7Var.run();
                }
                jp6Var.R = null;
                return;
            default:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    int i27 = mediaController.l0 + 1;
                    mediaController.l0 = i27;
                    rkc rkcVar = mediaController.k0;
                    if (rkcVar != null) {
                        rkcVar.l0();
                    }
                    rkc rkcVar2 = new rkc(false, false);
                    mediaController.k0 = rkcVar2;
                    rkcVar2.K = new dd(mediaController, i27, b4);
                    rkcVar2.i0(Uri.fromFile(file), "other");
                    mediaController.k0.w0(3);
                    mediaController.k0.g0();
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    rkc rkcVar3 = mediaController.k0;
                    if (rkcVar3 != null) {
                        rkcVar3.l0();
                        mediaController.k0 = null;
                        return;
                    }
                    return;
                }
        }
    }
}
