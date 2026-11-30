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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c76(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:213:0x07e3 A[Catch: all -> 0x0887, InterruptedException -> 0x08cb, TryCatch #4 {InterruptedException -> 0x08cb, all -> 0x0887, blocks: (B:161:0x06ce, B:163:0x06d2, B:165:0x06dc, B:166:0x06e6, B:168:0x06ee, B:170:0x0704, B:172:0x070b, B:175:0x0711, B:178:0x0717, B:180:0x071f, B:182:0x0734, B:184:0x0738, B:185:0x0747, B:186:0x074f, B:193:0x0785, B:194:0x0787, B:199:0x0792, B:201:0x0796, B:203:0x079f, B:205:0x07aa, B:207:0x07b2, B:209:0x07d1, B:210:0x07d9, B:211:0x07df, B:213:0x07e3, B:218:0x07ef, B:220:0x07fa, B:221:0x0801, B:229:0x075b, B:231:0x0772, B:239:0x080c, B:241:0x0816, B:244:0x081c, B:246:0x0822, B:250:0x0836, B:255:0x084b, B:257:0x084f, B:259:0x0857, B:252:0x085e, B:266:0x0861), top: B:160:0x06ce }] */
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
        ab6 ab6Var;
        int i2;
        int i3;
        hb7 hb7Var;
        byte b = 5;
        byte b2 = 10;
        float f = 0.0f;
        byte b3 = 2;
        byte b4 = 0;
        switch (this.a) {
            case 0:
                h76 h76Var = (h76) this.b;
                TLObject tLObject = (TLObject) this.c;
                h76Var.c();
                if (tLObject != null) {
                    h76Var.a.k0((TL_account.Password) tLObject);
                    return;
                }
                return;
            case 1:
                ((FiltersSetupActivity) this.c).a0(((h76) this.b).a.N());
                return;
            case 2:
                n76 n76Var = (n76) this.b;
                if (n76Var.P0 == ((t76) this.c)) {
                    n76Var.performLongClick();
                    n76Var.P0 = null;
                    n76Var.N0.e(true);
                    return;
                }
                return;
            case 3:
                ((p76) this.b).m((zb6) this.c, false);
                return;
            case 4:
                x96 x96Var = (x96) this.b;
                zm3 zm3Var = (zm3) this.c;
                x96Var.getClass();
                DictationAsr.Q();
                SparseArray sparseArray = new SparseArray();
                int i4 = 0;
                while (x96Var.d) {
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
                                        w96 w96Var = (w96) sparseArray.get(i5);
                                        if (w96Var == null) {
                                            w96Var = new w96(x96Var, i5);
                                            long j2 = x96Var.f;
                                            i = i6;
                                            x96Var.f = j2 + 1;
                                            w96Var.f = j2;
                                            if (i5 == 0 && x96Var.c) {
                                                ExecutorService executorService = DictationLid.a;
                                                w96Var.k = ce7.e1().getString("tinylid_lang", null);
                                            }
                                            sparseArray.put(i5, w96Var);
                                        } else {
                                            i = i6;
                                        }
                                        int i7 = i / 2;
                                        if (i7 == 0) {
                                            byteBuffer = order;
                                            sqrt = f;
                                        } else {
                                            double d = 0.0d;
                                            int i8 = 0;
                                            while (i8 < i7) {
                                                int i9 = (i8 << 1) + position;
                                                short s = (short) ((readIncomingAudio[i9] & 255) | (readIncomingAudio[i9 + 1] << 8));
                                                ByteBuffer byteBuffer2 = order;
                                                double d2 = s;
                                                d += d2 * d2;
                                                i8++;
                                                order = byteBuffer2;
                                            }
                                            byteBuffer = order;
                                            sqrt = (float) Math.sqrt(d / i7);
                                        }
                                        boolean z = sqrt >= 400.0f;
                                        if (z) {
                                            w96Var.e = currentTimeMillis;
                                        }
                                        if (w96Var.d == null) {
                                            if (z && i4 < 4) {
                                                String str = w96Var.k;
                                                zm3 Z = str != null ? DictationAsr.Z(str, zm3Var, false) : null;
                                                if (Z == null || !DictationAsr.B((xm3) Z.b)) {
                                                    Z = zm3Var;
                                                }
                                                bn3 c = bn3.c(Z, w96Var);
                                                w96Var.d = c;
                                                if (c != null) {
                                                    i4++;
                                                    w96Var.h = 0;
                                                    w96Var.g = 0;
                                                    w96Var.e();
                                                    w96Var.c(0, w96Var.c, w96Var.b);
                                                    bn3 bn3Var = w96Var.d;
                                                    byte[] bArr = w96Var.b;
                                                    int i10 = w96Var.c;
                                                    j = currentTimeMillis;
                                                    long j3 = bn3Var.c;
                                                    if (j3 != 0) {
                                                        nativeSessionPush2 = DictationAsr.nativeSessionPush(j3, bArr, 0, i10);
                                                        bn3Var.b(nativeSessionPush2);
                                                    }
                                                    w96Var.c = 0;
                                                    if (w96Var.d == null) {
                                                        w96Var.d(position, i, readIncomingAudio);
                                                        order = byteBuffer;
                                                        currentTimeMillis = j;
                                                        f = 0.0f;
                                                    }
                                                }
                                            }
                                            j = currentTimeMillis;
                                            if (w96Var.d == null) {
                                            }
                                        } else {
                                            j = currentTimeMillis;
                                        }
                                        int i11 = i;
                                        w96Var.c(position, i11, readIncomingAudio);
                                        bn3 bn3Var2 = w96Var.d;
                                        long j4 = bn3Var2.c;
                                        if (j4 != 0) {
                                            nativeSessionPush = DictationAsr.nativeSessionPush(j4, readIncomingAudio, position, i11);
                                            bn3Var2.b(nativeSessionPush);
                                        }
                                        w96Var.a();
                                        order = byteBuffer;
                                        currentTimeMillis = j;
                                        f = 0.0f;
                                    }
                                }
                            }
                        }
                        long j5 = currentTimeMillis;
                        while (true) {
                            Runnable runnable = (Runnable) x96Var.b.poll();
                            if (runnable != null) {
                                runnable.run();
                            } else {
                                int i12 = i4;
                                for (int i13 = 0; i13 < sparseArray.size(); i13++) {
                                    w96 w96Var2 = (w96) sparseArray.valueAt(i13);
                                    long j6 = j5 - w96Var2.e;
                                    bn3 bn3Var3 = w96Var2.d;
                                    if (bn3Var3 != null) {
                                        if (j6 > 6000) {
                                            bn3Var3.a();
                                            w96Var2.d = null;
                                            i12--;
                                            w96Var2.b();
                                            w96Var2.e();
                                        } else if (j6 > 1600 && w96Var2.i && !w96Var2.j.isEmpty()) {
                                            w96Var2.b();
                                            w96Var2.g = w96Var2.h;
                                        }
                                    }
                                }
                                Thread.sleep(60L);
                                i4 = i12;
                                f = 0.0f;
                            }
                        }
                    } catch (InterruptedException unused) {
                        for (int i14 = 0; i14 < sparseArray.size(); i14++) {
                            w96 w96Var3 = (w96) sparseArray.valueAt(i14);
                            bn3 bn3Var4 = w96Var3.d;
                            if (bn3Var4 != null) {
                                bn3Var4.a();
                                w96Var3.d = null;
                            }
                            w96Var3.b();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            Log.e("Dictation", "live captions", th);
                            for (int i15 = 0; i15 < sparseArray.size(); i15++) {
                                w96 w96Var4 = (w96) sparseArray.valueAt(i15);
                                bn3 bn3Var5 = w96Var4.d;
                                if (bn3Var5 != null) {
                                    bn3Var5.a();
                                    w96Var4.d = null;
                                }
                                w96Var4.b();
                            }
                            return;
                        } catch (Throwable th2) {
                            for (int i16 = 0; i16 < sparseArray.size(); i16++) {
                                w96 w96Var5 = (w96) sparseArray.valueAt(i16);
                                bn3 bn3Var6 = w96Var5.d;
                                if (bn3Var6 != null) {
                                    bn3Var6.a();
                                    w96Var5.d = null;
                                }
                                w96Var5.b();
                            }
                            throw th2;
                        }
                    }
                }
                for (int i17 = 0; i17 < sparseArray.size(); i17++) {
                    w96 w96Var6 = (w96) sparseArray.valueAt(i17);
                    bn3 bn3Var7 = w96Var6.d;
                    if (bn3Var7 != null) {
                        bn3Var7.a();
                        w96Var6.d = null;
                    }
                    w96Var6.b();
                }
                return;
            case 5:
                ((cfb) this.b).L(ProfileActivity.P2(((qa6) this.c).c));
                return;
            case 6:
                a78 a78Var = (a78) this.b;
                gl.g(((la6) this.c).w);
                if (gl.D3()) {
                    Toast.makeText(a78Var.getContext(), sc6.M0(2131743839, null), 0).show();
                    return;
                }
                return;
            case 7:
                a78 a78Var2 = (a78) this.b;
                qa6 qa6Var = (qa6) this.c;
                long j7 = qa6Var.c;
                m88 m88Var = a78Var2.j0;
                if (j7 != pdc.h(m88Var.m2).e() && ((ab6Var = a78Var2.i0.B0) == null || j7 != fg3.n(ab6Var.l()))) {
                    if (m88Var.x3 != null) {
                        for (int i18 = 0; i18 < m88Var.x3.peers.size(); i18++) {
                            if (j7 != fg3.n(m88Var.x3.peers.get(i18).peer)) {
                            }
                        }
                    }
                    Context context = a78Var2.getContext();
                    long j8 = qa6Var.c;
                    qo0 qo0Var = new qo0(a78Var2, qa6Var, b);
                    f63 f63Var = new f63(b3);
                    nx0 nx0Var = new nx0(1, (kqb) f63Var, context, false);
                    nx0Var.J();
                    LinearLayout j9 = ck9.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 20.0f);
                    nrb.X(textView, pqb.j5, f63Var);
                    textView.setTypeface(gl.o());
                    textView.setText(sc6.M0(2131751453, null));
                    j9.addView(textView, que.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
                    kg5 kg5Var = new kg5(context, f63Var);
                    kg5Var.setText(sc6.M0(2131751550, null));
                    j9.addView(kg5Var, que.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                    bh2 bh2Var = new bh2(context, 4, 21, true, f63Var);
                    xg2 checkBoxRound = bh2Var.getCheckBoxRound();
                    int i19 = pqb.V6;
                    int i20 = pqb.g7;
                    int i21 = pqb.k7;
                    checkBoxRound.b(i19, i20, i21);
                    bh2Var.e(sc6.M0(2131751459, null), null, false, true, false);
                    bh2Var.setOnClickListener(new pd(bh2Var, b3));
                    int i22 = pqb.i6;
                    hf0 f0 = pqb.f0(pqb.v0(i22, f63Var), 2, -1);
                    jrb M = nrb.M(i22);
                    bh2Var.setBackground(f0);
                    nrb.j(bh2Var, f0, null, M, f63Var);
                    j9.addView(bh2Var, que.o(-1, -2));
                    bh2 bh2Var2 = new bh2(context, 4, 21, true, f63Var);
                    bh2Var2.getCheckBoxRound().b(i19, i20, i21);
                    bh2Var2.e(sc6.a0(null, null, 2131751544, fg3.k(pdc.t0, j8)), null, false, true, false);
                    bh2Var2.setOnClickListener(new pd(bh2Var2, (byte) 3));
                    hf0 f02 = pqb.f0(pqb.v0(i22, f63Var), 2, -1);
                    jrb M2 = nrb.M(i22);
                    bh2Var2.setBackground(f02);
                    nrb.j(bh2Var2, f02, null, M2, f63Var);
                    j9.addView(bh2Var2, que.o(-1, -2));
                    bh2 bh2Var3 = new bh2(context, 4, 21, true, f63Var);
                    bh2Var3.getCheckBoxRound().b(i19, i20, i21);
                    bh2Var3.e(sc6.a0(null, null, 2131751525, fg3.k(pdc.t0, j8)), null, false, false, false);
                    bh2Var3.setOnClickListener(new pd(bh2Var3, (byte) 4));
                    hf0 f03 = pqb.f0(pqb.v0(i22, f63Var), 2, -1);
                    jrb M3 = nrb.M(i22);
                    bh2Var3.setBackground(f03);
                    nrb.j(bh2Var3, f03, null, M3, f63Var);
                    j9.addView(bh2Var3, que.o(-1, -2));
                    xnb xnbVar = new xnb(context, f63Var);
                    xnbVar.setBackgroundColor(-16777216);
                    xnbVar.setFixedSize(12);
                    j9.addView(xnbVar, que.o(-1, -2));
                    FrameLayout frameLayout = new FrameLayout(context);
                    d51 d51Var = new d51(f63Var, context, true);
                    d51Var.i(sc6.M0(2131751470, null), false, true);
                    d51Var.setOnClickListener(new mh(bh2Var, bh2Var2, bh2Var3, qo0Var, nx0Var, (byte) 8));
                    frameLayout.addView(d51Var, que.d(-1, 48.0f, ep7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
                    j9.addView(frameLayout, que.o(-1, -2));
                    nx0Var.O = j9;
                    nx0Var.show();
                    return;
                }
                TL_phone.deleteGroupCallMessages deletegroupcallmessages = new TL_phone.deleteGroupCallMessages();
                deletegroupcallmessages.call = a78Var2.P;
                deletegroupcallmessages.messages.add(Integer.valueOf(qa6Var.a));
                ConnectionsManager.getInstance(a78Var2.O).sendRequest(deletegroupcallmessages, null);
                a78Var2.b(qa6Var.a);
                return;
            case 8:
                ab6 ab6Var2 = (ab6) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                int i23 = 0;
                while (i23 < size) {
                    Object obj = arrayList.get(i23);
                    i23++;
                    TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) obj;
                    ep7.f(ab6Var2.e).k(ep7.H2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.TRUE);
                }
                return;
            case 9:
                yd6 yd6Var = (yd6) this.b;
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
                gl.d3(new lt5((Object) yd6Var, (Object) createBitmap2, (Object) gLSurfaceView, (byte) 17));
                return;
            case 10:
                yd6 yd6Var2 = (yd6) this.b;
                le6 le6Var = (le6) this.c;
                yd6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                yd6Var2.f0(le6Var.f);
                yd6Var2.y = false;
                return;
            case 11:
                ((EditText) this.b).removeTextChangedListener((qy) this.c);
                return;
            case 12:
                ig6 ig6Var = (ig6) this.b;
                Runnable runnable2 = (Runnable) this.c;
                gg6 gg6Var = ig6Var.a;
                int i24 = 0;
                while (true) {
                    xk2[] xk2VarArr = gg6Var.f;
                    if (i24 >= xk2VarArr.length) {
                        runnable2.run();
                        gg6Var.e = false;
                        return;
                    } else {
                        xk2VarArr[i24].D(0.0f);
                        i24++;
                    }
                }
            case 13:
                qg6 qg6Var = (qg6) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                vi6 vi6Var = qg6Var.E;
                vi6Var.x1(false, false);
                gl.u1(qg6Var.a);
                vi6Var.B1((TLRPC.TL_auth_authorization) tLObject2, false);
                return;
            case 14:
                qg6 qg6Var2 = (qg6) this.b;
                String str2 = (String) this.c;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = qg6Var2.n.current_algo;
                boolean z2 = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow;
                byte[] c2 = z2 ? nu9.c(gl.h1(str2), (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
                og6 og6Var = new og6(qg6Var2, b3);
                if (z2) {
                    TL_account.Password password = qg6Var2.n;
                    TLRPC.TL_inputCheckPasswordSRP d3 = nu9.d(c2, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                    if (d3 == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "PASSWORD_HASH_INVALID";
                        og6Var.run(null, tL_error);
                        return;
                    } else {
                        TLRPC.TL_auth_checkPassword tL_auth_checkPassword = new TLRPC.TL_auth_checkPassword();
                        tL_auth_checkPassword.password = d3;
                        i2 = ((e) qg6Var2.E).currentAccount;
                        ConnectionsManager.getInstance(i2).sendRequest(tL_auth_checkPassword, og6Var, 10);
                        return;
                    }
                }
                return;
            case 15:
                hh6 hh6Var = (hh6) this.b;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) this.c;
                hh6Var.Q.x1(false, false);
                gl.u1(hh6Var.Q.fragmentView.findFocus());
                hh6Var.Q.B1((TLRPC.TL_auth_authorization) auth_authorization, true);
                TLRPC.FileLocation fileLocation = hh6Var.P;
                if (fileLocation != null) {
                    Utilities.f.c(new c76(hh6Var, fileLocation, (byte) 16));
                    return;
                }
                return;
            case 16:
                hh6 hh6Var2 = (hh6) this.b;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) this.c;
                i3 = ((e) hh6Var2.Q).currentAccount;
                ce7 s1 = ce7.s1(i3);
                if (fileLocation2 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(tc4.A(4));
                    sb.append("/");
                    sb.append(fileLocation2.volume_id);
                    sb.append("_");
                    s1.G2 = ck9.l(sb, fileLocation2.local_id, ".jpg");
                    s1.getFileLoader().i0(false, 16777216, s1.G2, true);
                    return;
                }
                return;
            case 17:
                ih6 ih6Var = (ih6) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                vi6 vi6Var2 = ih6Var.H;
                vi6Var2.x1(false, true);
                if (tL_error2 != null) {
                    if (tL_error2.text.equals("2FA_RECENT_CONFIRM")) {
                        vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131745834, "ResetAccountCancelledAlert"));
                        return;
                    } else {
                        vi6Var2.y1(sc6.M0(2131745790, null), tL_error2.text);
                        return;
                    }
                }
                if (ih6Var.r == null || ih6Var.s == null || ih6Var.w == null) {
                    vi6Var2.I1(0, true, null, true);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("phoneFormated", ih6Var.r);
                bundle.putString("phoneHash", ih6Var.s);
                bundle.putString("code", ih6Var.w);
                vi6Var2.I1(5, true, bundle, false);
                return;
            case 18:
                yh6 yh6Var = (yh6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = sc6.M0(2131752552, null);
                alertDialog$Builder.a.U = sc6.a0("CancelLinkSuccess", null, 2131752553, mqb.k(new StringBuilder("+"), yh6Var.b, d98.f()));
                alertDialog$Builder.j(sc6.M0(2131751998, null), null);
                alertDialog$Builder.a.setOnDismissListener(new th6(yh6Var, b4));
                alertDialog$Builder.o();
                return;
            case 19:
                ((yh6) this.b).h0 = ((TLRPC.TL_error) this.c).text;
                return;
            case 20:
                ((yh6) this.b).v0.B1((TLRPC.TL_auth_authorization) ((TLObject) this.c), false);
                return;
            case 21:
                yh6 yh6Var2 = (yh6) this.b;
                Runnable runnable3 = (Runnable) this.c;
                jk2 jk2Var = yh6Var2.f;
                int i25 = 0;
                while (true) {
                    xk2[] xk2VarArr2 = jk2Var.f;
                    if (i25 >= xk2VarArr2.length) {
                        runnable3.run();
                        jk2Var.e = false;
                        return;
                    } else {
                        xk2VarArr2[i25].D(0.0f);
                        i25++;
                    }
                }
            case 22:
                ((ik3) this.b).a((String) this.c);
                return;
            case 23:
                ui6 ui6Var = (ui6) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                vi6 vi6Var3 = ui6Var.h0;
                SharedPreferences e1 = ce7.e1();
                if (!e1.getBoolean("firstloginshow", true) && !vi6Var3.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    vi6Var3.getParentActivity().requestPermissions((String[]) arrayList2.toArray(new String[0]), 7);
                    return;
                }
                e1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(vi6Var3.getParentActivity());
                int i26 = pqb.L5;
                alertDialog$Builder2.l(R.raw.incoming_calls, 46, pqb.w0(null, i26, false), null);
                alertDialog$Builder2.m(i26, null);
                alertDialog$Builder2.j(sc6.M0(2131751728, "Continue"), null);
                String M0 = sc6.M0(2131754263, "AllowFillNumber");
                hd hdVar = alertDialog$Builder2.a;
                hdVar.U = M0;
                vi6Var3.n = vi6Var3.showDialog(hdVar, true, null);
                vi6Var3.d0 = true;
                return;
            case 24:
                ui6 ui6Var2 = (ui6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (ui6Var2.o()) {
                    hd hdVar2 = new hd(3, null, ui6Var2.getContext());
                    hdVar2.setOnCancelListener(new cs0(cancellationTokenSource, (byte) 11));
                    hdVar2.show();
                    ui6Var2.c0 = hdVar2;
                    return;
                }
                return;
            case 25:
                ((yi6) this.b).Y((hd) this.c);
                return;
            case 26:
                hl6 hl6Var = (hl6) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                hl6Var.d0 = false;
                if (tL_error3 == null) {
                    zk6 j0 = hl6Var.j0();
                    hl6Var.k0.clear();
                    hl6Var.l0(j0);
                    return;
                }
                return;
            case 27:
                yk6 yk6Var = (yk6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                hl6 hl6Var2 = yk6Var.a;
                zk6 j02 = hl6Var2.j0();
                hl6Var2.j0.add(0, (TLRPC.TL_chatInviteExported) tLObject3);
                TLRPC.ChatFull chatFull = hl6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    hl6Var2.getMessagesStorage().x1(hl6Var2.d.invitesCount, hl6Var2.n);
                }
                hl6Var2.l0(j02);
                return;
            case 28:
                jn6 jn6Var = (jn6) this.b;
                if (!((boolean[]) this.c)[0] && (hb7Var = jn6Var.R) != null) {
                    hb7Var.run();
                }
                jn6Var.R = null;
                return;
            default:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                String[] strArr = MediaController.W1;
                try {
                    int i27 = mediaController.l0 + 1;
                    mediaController.l0 = i27;
                    bic bicVar = mediaController.k0;
                    if (bicVar != null) {
                        bicVar.l0();
                    }
                    bic bicVar2 = new bic(false, false);
                    mediaController.k0 = bicVar2;
                    bicVar2.K = new dd(mediaController, i27, b2);
                    bicVar2.i0(Uri.fromFile(file), "other");
                    mediaController.k0.w0(3);
                    mediaController.k0.g0();
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    bic bicVar3 = mediaController.k0;
                    if (bicVar3 != null) {
                        bicVar3.l0();
                        mediaController.k0 = null;
                        return;
                    }
                    return;
                }
        }
    }
}
