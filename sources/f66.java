// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Matrix;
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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f66(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:199:0x079b A[Catch: all -> 0x083f, InterruptedException -> 0x0883, TryCatch #3 {InterruptedException -> 0x0883, all -> 0x083f, blocks: (B:147:0x0686, B:149:0x068a, B:151:0x0694, B:152:0x069e, B:154:0x06a6, B:156:0x06bc, B:158:0x06c3, B:161:0x06c9, B:164:0x06cf, B:166:0x06d7, B:168:0x06ec, B:170:0x06f0, B:171:0x06ff, B:172:0x0707, B:179:0x073d, B:180:0x073f, B:185:0x074a, B:187:0x074e, B:189:0x0757, B:191:0x0762, B:193:0x076a, B:195:0x0789, B:196:0x0791, B:197:0x0797, B:199:0x079b, B:204:0x07a7, B:206:0x07b2, B:207:0x07b9, B:215:0x0713, B:217:0x072a, B:225:0x07c4, B:227:0x07ce, B:230:0x07d4, B:232:0x07da, B:236:0x07ee, B:241:0x0803, B:243:0x0807, B:245:0x080f, B:238:0x0816, B:252:0x0819), top: B:146:0x0686 }] */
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
        fc6 fc6Var;
        int i2;
        int i3;
        jc7 jc7Var;
        byte b = 17;
        byte b2 = 5;
        float f = 0.0f;
        byte b3 = 2;
        byte b4 = 0;
        switch (this.a) {
            case 0:
                ((s66) this.b).Z0((sc6) this.c, true);
                return;
            case 1:
                k86 k86Var = (k86) this.b;
                TLObject tLObject = (TLObject) this.c;
                k86Var.c();
                if (tLObject != null) {
                    k86Var.a.k0((TL_account.Password) tLObject);
                    return;
                }
                return;
            case 2:
                ((FiltersSetupActivity) this.c).b0(((k86) this.b).a.N());
                return;
            case 3:
                q86 q86Var = (q86) this.b;
                if (q86Var.P0 == ((w86) this.c)) {
                    q86Var.performLongClick();
                    q86Var.P0 = null;
                    q86Var.N0.e(true);
                    return;
                }
                return;
            case 4:
                ((s86) this.b).m((dd6) this.c, false);
                return;
            case 5:
                ab6 ab6Var = (ab6) this.b;
                cn3 cn3Var = (cn3) this.c;
                ab6Var.getClass();
                DictationAsr.R();
                SparseArray sparseArray = new SparseArray();
                int i4 = 0;
                while (ab6Var.d) {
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
                                        za6 za6Var = (za6) sparseArray.get(i5);
                                        if (za6Var == null) {
                                            za6Var = new za6(ab6Var, i5);
                                            long j2 = ab6Var.f;
                                            i = i6;
                                            ab6Var.f = j2 + 1;
                                            za6Var.f = j2;
                                            if (i5 == 0 && ab6Var.c) {
                                                ExecutorService executorService = DictationLid.a;
                                                za6Var.k = ef7.e1().getString("tinylid_lang", null);
                                            }
                                            sparseArray.put(i5, za6Var);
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
                                            za6Var.e = currentTimeMillis;
                                        }
                                        if (za6Var.d == null) {
                                            if (z && i4 < 4) {
                                                String str = za6Var.k;
                                                cn3 a0 = str != null ? DictationAsr.a0(str, cn3Var, false) : null;
                                                if (a0 == null || !DictationAsr.B((an3) a0.b)) {
                                                    a0 = cn3Var;
                                                }
                                                en3 c = en3.c(a0, za6Var);
                                                za6Var.d = c;
                                                if (c != null) {
                                                    i4++;
                                                    za6Var.h = 0;
                                                    za6Var.g = 0;
                                                    za6Var.e();
                                                    za6Var.c(0, za6Var.c, za6Var.b);
                                                    en3 en3Var = za6Var.d;
                                                    byte[] bArr = za6Var.b;
                                                    int i10 = za6Var.c;
                                                    j = currentTimeMillis;
                                                    long j3 = en3Var.c;
                                                    if (j3 != 0) {
                                                        nativeSessionPush2 = DictationAsr.nativeSessionPush(j3, bArr, 0, i10);
                                                        en3Var.b(nativeSessionPush2);
                                                    }
                                                    za6Var.c = 0;
                                                    if (za6Var.d == null) {
                                                        za6Var.d(position, i, readIncomingAudio);
                                                        order = byteBuffer;
                                                        currentTimeMillis = j;
                                                        f = 0.0f;
                                                    }
                                                }
                                            }
                                            j = currentTimeMillis;
                                            if (za6Var.d == null) {
                                            }
                                        } else {
                                            j = currentTimeMillis;
                                        }
                                        int i11 = i;
                                        za6Var.c(position, i11, readIncomingAudio);
                                        en3 en3Var2 = za6Var.d;
                                        long j4 = en3Var2.c;
                                        if (j4 != 0) {
                                            nativeSessionPush = DictationAsr.nativeSessionPush(j4, readIncomingAudio, position, i11);
                                            en3Var2.b(nativeSessionPush);
                                        }
                                        za6Var.a();
                                        order = byteBuffer;
                                        currentTimeMillis = j;
                                        f = 0.0f;
                                    }
                                }
                            }
                        }
                        long j5 = currentTimeMillis;
                        while (true) {
                            Runnable runnable = (Runnable) ab6Var.b.poll();
                            if (runnable != null) {
                                runnable.run();
                            } else {
                                int i12 = i4;
                                for (int i13 = 0; i13 < sparseArray.size(); i13++) {
                                    za6 za6Var2 = (za6) sparseArray.valueAt(i13);
                                    long j6 = j5 - za6Var2.e;
                                    en3 en3Var3 = za6Var2.d;
                                    if (en3Var3 != null) {
                                        if (j6 > 6000) {
                                            en3Var3.a();
                                            za6Var2.d = null;
                                            i12--;
                                            za6Var2.b();
                                            za6Var2.e();
                                        } else if (j6 > 1600 && za6Var2.i && !za6Var2.j.isEmpty()) {
                                            za6Var2.b();
                                            za6Var2.g = za6Var2.h;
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
                            za6 za6Var3 = (za6) sparseArray.valueAt(i14);
                            en3 en3Var4 = za6Var3.d;
                            if (en3Var4 != null) {
                                en3Var4.a();
                                za6Var3.d = null;
                            }
                            za6Var3.b();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            Log.e("Dictation", "live captions", th);
                            for (int i15 = 0; i15 < sparseArray.size(); i15++) {
                                za6 za6Var4 = (za6) sparseArray.valueAt(i15);
                                en3 en3Var5 = za6Var4.d;
                                if (en3Var5 != null) {
                                    en3Var5.a();
                                    za6Var4.d = null;
                                }
                                za6Var4.b();
                            }
                            return;
                        } catch (Throwable th2) {
                            for (int i16 = 0; i16 < sparseArray.size(); i16++) {
                                za6 za6Var5 = (za6) sparseArray.valueAt(i16);
                                en3 en3Var6 = za6Var5.d;
                                if (en3Var6 != null) {
                                    en3Var6.a();
                                    za6Var5.d = null;
                                }
                                za6Var5.b();
                            }
                            throw th2;
                        }
                    }
                }
                for (int i17 = 0; i17 < sparseArray.size(); i17++) {
                    za6 za6Var6 = (za6) sparseArray.valueAt(i17);
                    en3 en3Var7 = za6Var6.d;
                    if (en3Var7 != null) {
                        en3Var7.a();
                        za6Var6.d = null;
                    }
                    za6Var6.b();
                }
                return;
            case 6:
                ((jgb) this.b).L(ProfileActivity.P2(((vb6) this.c).c));
                return;
            case 7:
                h88 h88Var = (h88) this.b;
                hl.g(((qb6) this.c).w);
                if (hl.D3()) {
                    Toast.makeText(h88Var.getContext(), xd6.M0(2131743839, null), 0).show();
                    return;
                }
                return;
            case 8:
                h88 h88Var2 = (h88) this.b;
                vb6 vb6Var = (vb6) this.c;
                long j7 = vb6Var.c;
                t98 t98Var = h88Var2.j0;
                if (j7 != wec.h(t98Var.s2).e() && ((fc6Var = h88Var2.i0.B0) == null || j7 != ig3.n(fc6Var.l()))) {
                    if (t98Var.D3 != null) {
                        for (int i18 = 0; i18 < t98Var.D3.peers.size(); i18++) {
                            if (j7 != ig3.n(t98Var.D3.peers.get(i18).peer)) {
                            }
                        }
                    }
                    Context context = h88Var2.getContext();
                    long j8 = vb6Var.c;
                    qo0 qo0Var = new qo0(h88Var2, vb6Var, b2);
                    i63 i63Var = new i63(b3);
                    nx0 nx0Var = new nx0(1, (trb) i63Var, context, false);
                    nx0Var.J();
                    LinearLayout i19 = jl9.i(context, 1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 20.0f);
                    vsb.X(textView, xrb.j5, i63Var);
                    textView.setTypeface(hl.o());
                    textView.setText(xd6.M0(2131751453, null));
                    i19.addView(textView, rwe.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
                    oh5 oh5Var = new oh5(context, i63Var);
                    oh5Var.setText(xd6.M0(2131751550, null));
                    i19.addView(oh5Var, rwe.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                    ch2 ch2Var = new ch2(context, 4, 21, true, i63Var);
                    yg2 checkBoxRound = ch2Var.getCheckBoxRound();
                    int i20 = xrb.V6;
                    int i21 = xrb.g7;
                    int i22 = xrb.k7;
                    checkBoxRound.b(i20, i21, i22);
                    ch2Var.e(xd6.M0(2131751459, null), null, false, true, false);
                    ch2Var.setOnClickListener(new qd(ch2Var, b3));
                    int i23 = xrb.i6;
                    hf0 f0 = xrb.f0(xrb.v0(i23, i63Var), 2, -1);
                    rsb M = vsb.M(i23);
                    ch2Var.setBackground(f0);
                    vsb.j(ch2Var, f0, null, M, i63Var);
                    i19.addView(ch2Var, rwe.o(-1, -2));
                    ch2 ch2Var2 = new ch2(context, 4, 21, true, i63Var);
                    ch2Var2.getCheckBoxRound().b(i20, i21, i22);
                    ch2Var2.e(xd6.a0(null, null, 2131751544, ig3.k(wec.t0, j8)), null, false, true, false);
                    ch2Var2.setOnClickListener(new qd(ch2Var2, (byte) 3));
                    hf0 f02 = xrb.f0(xrb.v0(i23, i63Var), 2, -1);
                    rsb M2 = vsb.M(i23);
                    ch2Var2.setBackground(f02);
                    vsb.j(ch2Var2, f02, null, M2, i63Var);
                    i19.addView(ch2Var2, rwe.o(-1, -2));
                    ch2 ch2Var3 = new ch2(context, 4, 21, true, i63Var);
                    ch2Var3.getCheckBoxRound().b(i20, i21, i22);
                    ch2Var3.e(xd6.a0(null, null, 2131751525, ig3.k(wec.t0, j8)), null, false, false, false);
                    ch2Var3.setOnClickListener(new qd(ch2Var3, (byte) 4));
                    hf0 f03 = xrb.f0(xrb.v0(i23, i63Var), 2, -1);
                    rsb M3 = vsb.M(i23);
                    ch2Var3.setBackground(f03);
                    vsb.j(ch2Var3, f03, null, M3, i63Var);
                    i19.addView(ch2Var3, rwe.o(-1, -2));
                    fpb fpbVar = new fpb(context, i63Var);
                    fpbVar.setBackgroundColor(-16777216);
                    fpbVar.setFixedSize(12);
                    i19.addView(fpbVar, rwe.o(-1, -2));
                    FrameLayout frameLayout = new FrameLayout(context);
                    d51 d51Var = new d51(i63Var, context, true);
                    d51Var.i(xd6.M0(2131751470, null), false, true);
                    d51Var.setOnClickListener(new nh(ch2Var, ch2Var2, ch2Var3, qo0Var, nx0Var, (byte) 8));
                    frameLayout.addView(d51Var, rwe.d(-1, 48.0f, lq7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
                    i19.addView(frameLayout, rwe.o(-1, -2));
                    nx0Var.O = i19;
                    nx0Var.show();
                    return;
                }
                TL_phone.deleteGroupCallMessages deletegroupcallmessages = new TL_phone.deleteGroupCallMessages();
                deletegroupcallmessages.call = h88Var2.P;
                deletegroupcallmessages.messages.add(Integer.valueOf(vb6Var.a));
                ConnectionsManager.getInstance(h88Var2.O).sendRequest(deletegroupcallmessages, null);
                h88Var2.b(vb6Var.a);
                return;
            case 9:
                fc6 fc6Var2 = (fc6) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                int i24 = 0;
                while (i24 < size) {
                    Object obj = arrayList.get(i24);
                    i24++;
                    TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) obj;
                    lq7.f(fc6Var2.e).k(lq7.G2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.TRUE);
                }
                return;
            case 10:
                df6 df6Var = (df6) this.b;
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
                hl.d3(new ou5(df6Var, createBitmap2, gLSurfaceView, b));
                return;
            case 11:
                df6 df6Var2 = (df6) this.b;
                qf6 qf6Var = (qf6) this.c;
                df6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                df6Var2.g0(qf6Var.f);
                df6Var2.y = false;
                return;
            case 12:
                ((EditText) this.b).removeTextChangedListener((qy) this.c);
                return;
            case 13:
                nh6 nh6Var = (nh6) this.b;
                Runnable runnable2 = (Runnable) this.c;
                lh6 lh6Var = nh6Var.a;
                int i25 = 0;
                while (true) {
                    yk2[] yk2VarArr = lh6Var.f;
                    if (i25 >= yk2VarArr.length) {
                        runnable2.run();
                        lh6Var.e = false;
                        return;
                    } else {
                        yk2VarArr[i25].D(0.0f);
                        i25++;
                    }
                }
            case 14:
                vh6 vh6Var = (vh6) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ak6 ak6Var = vh6Var.E;
                ak6Var.x1(false, false);
                hl.u1(vh6Var.a);
                ak6Var.B1((TLRPC.TL_auth_authorization) tLObject2, false);
                return;
            case 15:
                vh6 vh6Var2 = (vh6) this.b;
                String str2 = (String) this.c;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = vh6Var2.n.current_algo;
                boolean z2 = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow;
                byte[] c2 = z2 ? vv9.c(hl.h1(str2), (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
                th6 th6Var = new th6(vh6Var2, b3);
                if (z2) {
                    TL_account.Password password = vh6Var2.n;
                    TLRPC.TL_inputCheckPasswordSRP d3 = vv9.d(c2, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                    if (d3 == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "PASSWORD_HASH_INVALID";
                        th6Var.run(null, tL_error);
                        return;
                    } else {
                        TLRPC.TL_auth_checkPassword tL_auth_checkPassword = new TLRPC.TL_auth_checkPassword();
                        tL_auth_checkPassword.password = d3;
                        i2 = ((e) vh6Var2.E).currentAccount;
                        ConnectionsManager.getInstance(i2).sendRequest(tL_auth_checkPassword, th6Var, 10);
                        return;
                    }
                }
                return;
            case 16:
                mi6 mi6Var = (mi6) this.b;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) this.c;
                mi6Var.Q.x1(false, false);
                hl.u1(mi6Var.Q.fragmentView.findFocus());
                mi6Var.Q.B1((TLRPC.TL_auth_authorization) auth_authorization, true);
                TLRPC.FileLocation fileLocation = mi6Var.P;
                if (fileLocation != null) {
                    Utilities.f.c(new f66(mi6Var, fileLocation, b));
                    return;
                }
                return;
            case 17:
                mi6 mi6Var2 = (mi6) this.b;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) this.c;
                i3 = ((e) mi6Var2.Q).currentAccount;
                ef7 s1 = ef7.s1(i3);
                if (fileLocation2 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(zc4.A(4));
                    sb.append("/");
                    sb.append(fileLocation2.volume_id);
                    sb.append("_");
                    s1.G2 = jl9.k(sb, fileLocation2.local_id, ".jpg");
                    s1.getFileLoader().i0(false, 16777216, s1.G2, true);
                    return;
                }
                return;
            case 18:
                ni6 ni6Var = (ni6) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                ak6 ak6Var2 = ni6Var.H;
                ak6Var2.x1(false, true);
                if (tL_error2 != null) {
                    if (tL_error2.text.equals("2FA_RECENT_CONFIRM")) {
                        ak6Var2.y1(xd6.M0(2131745790, null), xd6.M0(2131745834, "ResetAccountCancelledAlert"));
                        return;
                    } else {
                        ak6Var2.y1(xd6.M0(2131745790, null), tL_error2.text);
                        return;
                    }
                }
                if (ni6Var.r == null || ni6Var.s == null || ni6Var.w == null) {
                    ak6Var2.I1(0, true, null, true);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("phoneFormated", ni6Var.r);
                bundle.putString("phoneHash", ni6Var.s);
                bundle.putString("code", ni6Var.w);
                ak6Var2.I1(5, true, bundle, false);
                return;
            case 19:
                dj6 dj6Var = (dj6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = xd6.M0(2131752552, null);
                alertDialog$Builder.a.U = xd6.a0("CancelLinkSuccess", null, 2131752553, irb.l(new StringBuilder("+"), dj6Var.b, ka8.f()));
                alertDialog$Builder.j(xd6.M0(2131751998, null), null);
                alertDialog$Builder.a.setOnDismissListener(new yi6(dj6Var, b4));
                alertDialog$Builder.o();
                return;
            case 20:
                ((dj6) this.b).h0 = ((TLRPC.TL_error) this.c).text;
                return;
            case 21:
                ((dj6) this.b).v0.B1((TLRPC.TL_auth_authorization) ((TLObject) this.c), false);
                return;
            case 22:
                dj6 dj6Var2 = (dj6) this.b;
                Runnable runnable3 = (Runnable) this.c;
                kk2 kk2Var = dj6Var2.f;
                int i26 = 0;
                while (true) {
                    yk2[] yk2VarArr2 = kk2Var.f;
                    if (i26 >= yk2VarArr2.length) {
                        runnable3.run();
                        kk2Var.e = false;
                        return;
                    } else {
                        yk2VarArr2[i26].D(0.0f);
                        i26++;
                    }
                }
            case 23:
                ((lk3) this.b).a((String) this.c);
                return;
            case 24:
                zj6 zj6Var = (zj6) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ak6 ak6Var3 = zj6Var.h0;
                SharedPreferences e1 = ef7.e1();
                if (!e1.getBoolean("firstloginshow", true) && !ak6Var3.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    ak6Var3.getParentActivity().requestPermissions((String[]) arrayList2.toArray(new String[0]), 7);
                    return;
                }
                e1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ak6Var3.getParentActivity());
                int i27 = xrb.L5;
                alertDialog$Builder2.l(R.raw.incoming_calls, 46, xrb.w0(null, i27, false), null);
                alertDialog$Builder2.m(i27, null);
                alertDialog$Builder2.j(xd6.M0(2131751728, "Continue"), null);
                String M0 = xd6.M0(2131754263, "AllowFillNumber");
                id idVar = alertDialog$Builder2.a;
                idVar.U = M0;
                ak6Var3.n = ak6Var3.showDialog(idVar, true, null);
                ak6Var3.d0 = true;
                return;
            case 25:
                zj6 zj6Var2 = (zj6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (zj6Var2.o()) {
                    id idVar2 = new id(3, null, zj6Var2.getContext());
                    idVar2.setOnCancelListener(new cs0(cancellationTokenSource, (byte) 11));
                    idVar2.show();
                    zj6Var2.c0 = idVar2;
                    return;
                }
                return;
            case 26:
                ((dk6) this.b).Z((id) this.c);
                return;
            case 27:
                lm6 lm6Var = (lm6) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                lm6Var.d0 = false;
                if (tL_error3 == null) {
                    dm6 k0 = lm6Var.k0();
                    lm6Var.k0.clear();
                    lm6Var.m0(k0);
                    return;
                }
                return;
            case 28:
                cm6 cm6Var = (cm6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                lm6 lm6Var2 = cm6Var.a;
                dm6 k02 = lm6Var2.k0();
                lm6Var2.j0.add(0, (TLRPC.TL_chatInviteExported) tLObject3);
                TLRPC.ChatFull chatFull = lm6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    lm6Var2.getMessagesStorage().x1(lm6Var2.d.invitesCount, lm6Var2.n);
                }
                lm6Var2.m0(k02);
                return;
            default:
                lo6 lo6Var = (lo6) this.b;
                if (!((boolean[]) this.c)[0] && (jc7Var = lo6Var.R) != null) {
                    jc7Var.run();
                }
                lo6Var.R = null;
                return;
        }
    }
}
