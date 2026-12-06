// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class j86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j86(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0789 A[Catch: all -> 0x0825, InterruptedException -> 0x0867, TryCatch #3 {InterruptedException -> 0x0867, all -> 0x0825, blocks: (B:140:0x0674, B:142:0x0678, B:144:0x0682, B:145:0x068c, B:147:0x0694, B:149:0x06aa, B:151:0x06b1, B:154:0x06b7, B:157:0x06bd, B:159:0x06c5, B:161:0x06d8, B:163:0x06dc, B:164:0x06eb, B:165:0x06f1, B:172:0x0727, B:173:0x0729, B:178:0x0732, B:180:0x0736, B:182:0x073f, B:184:0x074a, B:186:0x0752, B:188:0x0771, B:190:0x0780, B:191:0x0785, B:193:0x0789, B:198:0x0795, B:200:0x07a0, B:201:0x07a7, B:210:0x06fc, B:212:0x0715, B:220:0x07ad, B:222:0x07b7, B:225:0x07bc, B:227:0x07c2, B:231:0x07d6, B:236:0x07eb, B:238:0x07ef, B:240:0x07f7, B:233:0x07fe, B:247:0x0801), top: B:139:0x0674 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        byte[] bArr;
        float sqrt;
        long j;
        byte[] bArr2;
        String nativeSessionPush;
        String nativeSessionPush2;
        VoIPService sharedInstance;
        ne6 ne6Var;
        int i2;
        int i3;
        byte b = 5;
        byte b2 = 12;
        byte b3 = 2;
        byte b4 = 0;
        switch (this.a) {
            case 0:
                z86 z86Var = (z86) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = z86Var.Z1;
                ce9 ce9Var = z86Var.j1;
                if (tLObject != null) {
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_messages_chats) tLObject).chats);
                    z86Var.z2 = false;
                    z86Var.A2.b(z86Var.e2 + 4);
                    int i4 = 0;
                    while (true) {
                        if (i4 >= ce9Var.getChildCount()) {
                            i = 0;
                        } else if (ce9Var.getChildAt(i4) instanceof x86) {
                            i = ce9Var.getChildAt(i4).getTop();
                        } else {
                            i4++;
                        }
                    }
                    z86Var.s1();
                    if (z86Var.c2 >= 0 && i != 0) {
                        ((l96) ce9Var.getLayoutManager()).g1(z86Var.c2 + 1, i);
                    }
                }
                int max = Math.max(arrayList.size(), z86Var.D2.e);
                z86Var.o2.j(max, false);
                z86Var.o2.setBagePosition(max / z86Var.D2.f);
                w86 w86Var = z86Var.o2;
                w86Var.I = true;
                w86Var.requestLayout();
                return;
            case 1:
                ((z86) this.b).T0((af6) this.c, true);
                return;
            case 2:
                sa6 sa6Var = (sa6) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                sa6Var.c();
                if (tLObject2 != null) {
                    sa6Var.a.k0((TL_account.Password) tLObject2);
                    return;
                }
                return;
            case 3:
                ((FiltersSetupActivity) this.c).c0(((sa6) this.b).a.N());
                return;
            case 4:
                ya6 ya6Var = (ya6) this.b;
                if (ya6Var.Q0 == ((eb6) this.c)) {
                    ya6Var.performLongClick();
                    ya6Var.Q0 = null;
                    ya6Var.O0.e(true);
                    return;
                }
                return;
            case 5:
                ((ab6) this.b).m((lf6) this.c, false);
                return;
            case 6:
                id6 id6Var = (id6) this.b;
                uo3 uo3Var = (uo3) this.c;
                id6Var.getClass();
                DictationAsr.Z();
                SparseArray sparseArray = new SparseArray();
                int i5 = 0;
                while (id6Var.d) {
                    try {
                        byte[] readIncomingAudio = NativeInstance.readIncomingAudio();
                        long currentTimeMillis = System.currentTimeMillis();
                        if (readIncomingAudio != null) {
                            ByteBuffer order = ByteBuffer.wrap(readIncomingAudio).order(ByteOrder.LITTLE_ENDIAN);
                            while (true) {
                                char c = '\b';
                                if (order.remaining() >= 8) {
                                    int i6 = order.getInt();
                                    int i7 = order.getInt() << 1;
                                    int position = order.position();
                                    if (i7 <= order.remaining()) {
                                        order.position(position + i7);
                                        if (i6 != 0 || ((sharedInstance = VoIPService.getSharedInstance()) != null && !sharedInstance.isMicMute())) {
                                            hd6 hd6Var = (hd6) sparseArray.get(i6);
                                            if (hd6Var == null) {
                                                hd6Var = new hd6(id6Var, i6);
                                                long j2 = id6Var.f;
                                                bArr = readIncomingAudio;
                                                id6Var.f = j2 + 1;
                                                hd6Var.f = j2;
                                                if (i6 == 0 && id6Var.c) {
                                                    ExecutorService executorService = DictationLid.a;
                                                    hd6Var.k = qh7.e1().getString("tinylid_lang", null);
                                                }
                                                sparseArray.put(i6, hd6Var);
                                            } else {
                                                bArr = readIncomingAudio;
                                            }
                                            int i8 = i7 / 2;
                                            if (i8 == 0) {
                                                sqrt = 0.0f;
                                            } else {
                                                double d = 0.0d;
                                                int i9 = 0;
                                                while (i9 < i8) {
                                                    int i10 = (i9 << 1) + position;
                                                    double d2 = (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
                                                    d += d2 * d2;
                                                    i9++;
                                                    c = c;
                                                }
                                                sqrt = (float) Math.sqrt(d / i8);
                                            }
                                            boolean z = sqrt >= 400.0f;
                                            if (z) {
                                                hd6Var.e = currentTimeMillis;
                                            }
                                            if (hd6Var.d == null) {
                                                if (z && i5 < 4) {
                                                    String str = hd6Var.k;
                                                    uo3 k0 = str != null ? DictationAsr.k0(str, uo3Var, false) : null;
                                                    if (k0 == null || !DictationAsr.F((so3) k0.b)) {
                                                        k0 = uo3Var;
                                                    }
                                                    yo3 c2 = yo3.c(k0, hd6Var);
                                                    hd6Var.d = c2;
                                                    if (c2 != null) {
                                                        i5++;
                                                        hd6Var.h = 0;
                                                        hd6Var.g = 0;
                                                        hd6Var.e();
                                                        hd6Var.c(0, hd6Var.c, hd6Var.b);
                                                        yo3 yo3Var = hd6Var.d;
                                                        byte[] bArr3 = hd6Var.b;
                                                        int i11 = hd6Var.c;
                                                        long j3 = yo3Var.c;
                                                        if (j3 != 0) {
                                                            j = 0;
                                                            nativeSessionPush2 = DictationAsr.nativeSessionPush(j3, bArr3, 0, i11);
                                                            yo3Var.b(nativeSessionPush2);
                                                        } else {
                                                            j = 0;
                                                        }
                                                        hd6Var.c = 0;
                                                        if (hd6Var.d == null) {
                                                            bArr2 = bArr;
                                                            hd6Var.d(position, i7, bArr2);
                                                            readIncomingAudio = bArr2;
                                                        }
                                                    }
                                                }
                                                j = 0;
                                                if (hd6Var.d == null) {
                                                }
                                            } else {
                                                j = 0;
                                            }
                                            bArr2 = bArr;
                                            hd6Var.c(position, i7, bArr2);
                                            yo3 yo3Var2 = hd6Var.d;
                                            long j4 = yo3Var2.c;
                                            if (j4 != j) {
                                                nativeSessionPush = DictationAsr.nativeSessionPush(j4, bArr2, position, i7);
                                                yo3Var2.b(nativeSessionPush);
                                            }
                                            hd6Var.a();
                                            readIncomingAudio = bArr2;
                                        }
                                    }
                                }
                            }
                        }
                        while (true) {
                            Runnable runnable = (Runnable) id6Var.b.poll();
                            if (runnable != null) {
                                runnable.run();
                            } else {
                                for (int i12 = 0; i12 < sparseArray.size(); i12++) {
                                    hd6 hd6Var2 = (hd6) sparseArray.valueAt(i12);
                                    long j5 = currentTimeMillis - hd6Var2.e;
                                    yo3 yo3Var3 = hd6Var2.d;
                                    if (yo3Var3 != null) {
                                        if (j5 > 6000) {
                                            yo3Var3.a();
                                            hd6Var2.d = null;
                                            i5--;
                                            hd6Var2.b();
                                            hd6Var2.e();
                                        } else if (j5 > 1600 && hd6Var2.i && !hd6Var2.j.isEmpty()) {
                                            hd6Var2.b();
                                            hd6Var2.g = hd6Var2.h;
                                        }
                                    }
                                }
                                Thread.sleep(60L);
                            }
                        }
                    } catch (InterruptedException unused) {
                        for (int i13 = 0; i13 < sparseArray.size(); i13++) {
                            hd6 hd6Var3 = (hd6) sparseArray.valueAt(i13);
                            yo3 yo3Var4 = hd6Var3.d;
                            if (yo3Var4 != null) {
                                yo3Var4.a();
                                hd6Var3.d = null;
                            }
                            hd6Var3.b();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            if4.e("Dictation: live captions", th);
                            for (int i14 = 0; i14 < sparseArray.size(); i14++) {
                                hd6 hd6Var4 = (hd6) sparseArray.valueAt(i14);
                                yo3 yo3Var5 = hd6Var4.d;
                                if (yo3Var5 != null) {
                                    yo3Var5.a();
                                    hd6Var4.d = null;
                                }
                                hd6Var4.b();
                            }
                            return;
                        } catch (Throwable th2) {
                            for (int i15 = 0; i15 < sparseArray.size(); i15++) {
                                hd6 hd6Var5 = (hd6) sparseArray.valueAt(i15);
                                yo3 yo3Var6 = hd6Var5.d;
                                if (yo3Var6 != null) {
                                    yo3Var6.a();
                                    hd6Var5.d = null;
                                }
                                hd6Var5.b();
                            }
                            throw th2;
                        }
                    }
                }
                for (int i16 = 0; i16 < sparseArray.size(); i16++) {
                    hd6 hd6Var6 = (hd6) sparseArray.valueAt(i16);
                    yo3 yo3Var7 = hd6Var6.d;
                    if (yo3Var7 != null) {
                        yo3Var7.a();
                        hd6Var6.d = null;
                    }
                    hd6Var6.b();
                }
                return;
            case 7:
                ((dkb) this.b).L(ProfileActivity.a3(((de6) this.c).c));
                return;
            case 8:
                rb8 rb8Var = (rb8) this.b;
                ul.g(((yd6) this.c).w);
                if (ul.E3()) {
                    Toast.makeText(rb8Var.getContext(), fg6.M0(2131743789, null), 0).show();
                    return;
                }
                return;
            case 9:
                rb8 rb8Var2 = (rb8) this.b;
                de6 de6Var = (de6) this.c;
                long j6 = de6Var.c;
                dd8 dd8Var = rb8Var2.j0;
                if (j6 != uic.h(dd8Var.c2).e() && ((ne6Var = rb8Var2.i0.B0) == null || j6 != ai3.n(ne6Var.l()))) {
                    if (dd8Var.n3 != null) {
                        for (int i17 = 0; i17 < dd8Var.n3.peers.size(); i17++) {
                            if (j6 != ai3.n(dd8Var.n3.peers.get(i17).peer)) {
                            }
                        }
                    }
                    Context context = rb8Var2.getContext();
                    long j7 = de6Var.c;
                    tp0 tp0Var = new tp0(rb8Var2, de6Var, b);
                    a83 a83Var = new a83(b3);
                    qy0 qy0Var = new qy0(1, (nvb) a83Var, context, false);
                    qy0Var.F();
                    LinearLayout j8 = to9.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 20.0f);
                    qwb.X(textView, svb.j5, a83Var);
                    textView.setTypeface(ul.o());
                    textView.setText(fg6.M0(2131751454, null));
                    j8.addView(textView, n0f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
                    vj5 vj5Var = new vj5(context, a83Var);
                    vj5Var.setText(fg6.M0(2131751551, null));
                    j8.addView(vj5Var, n0f.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                    ni2 ni2Var = new ni2(context, 4, 21, true, a83Var);
                    ii2 checkBoxRound = ni2Var.getCheckBoxRound();
                    int i18 = svb.V6;
                    int i19 = svb.g7;
                    int i20 = svb.k7;
                    checkBoxRound.b(i18, i19, i20);
                    ni2Var.e(fg6.M0(2131751460, null), null, false, true, false);
                    ni2Var.setOnClickListener(new ee(ni2Var, b3));
                    int i21 = svb.i6;
                    kg0 f0 = svb.f0(svb.w0(i21, a83Var), 2, -1);
                    mwb M = qwb.M(i21);
                    ni2Var.setBackground(f0);
                    qwb.j(ni2Var, f0, null, M, a83Var);
                    j8.addView(ni2Var, n0f.o(-1, -2));
                    ni2 ni2Var2 = new ni2(context, 4, 21, true, a83Var);
                    ni2Var2.getCheckBoxRound().b(i18, i19, i20);
                    ni2Var2.e(fg6.a0(null, null, 2131751545, ai3.k(uic.t0, j7)), null, false, true, false);
                    ni2Var2.setOnClickListener(new ee(ni2Var2, (byte) 3));
                    kg0 f02 = svb.f0(svb.w0(i21, a83Var), 2, -1);
                    mwb M2 = qwb.M(i21);
                    ni2Var2.setBackground(f02);
                    qwb.j(ni2Var2, f02, null, M2, a83Var);
                    j8.addView(ni2Var2, n0f.o(-1, -2));
                    ni2 ni2Var3 = new ni2(context, 4, 21, true, a83Var);
                    ni2Var3.getCheckBoxRound().b(i18, i19, i20);
                    ni2Var3.e(fg6.a0(null, null, 2131751526, ai3.k(uic.t0, j7)), null, false, false, false);
                    ni2Var3.setOnClickListener(new ee(ni2Var3, (byte) 4));
                    kg0 f03 = svb.f0(svb.w0(i21, a83Var), 2, -1);
                    mwb M3 = qwb.M(i21);
                    ni2Var3.setBackground(f03);
                    qwb.j(ni2Var3, f03, null, M3, a83Var);
                    j8.addView(ni2Var3, n0f.o(-1, -2));
                    atb atbVar = new atb(context, a83Var);
                    atbVar.setBackgroundColor(-16777216);
                    atbVar.setFixedSize(12);
                    j8.addView(atbVar, n0f.o(-1, -2));
                    FrameLayout frameLayout = new FrameLayout(context);
                    g61 g61Var = new g61(a83Var, context, true);
                    g61Var.i(fg6.M0(2131751471, null), false, true);
                    g61Var.setOnClickListener(new bi(ni2Var, ni2Var2, ni2Var3, tp0Var, qy0Var, (byte) 8));
                    frameLayout.addView(g61Var, n0f.d(-1, 48.0f, yt7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
                    j8.addView(frameLayout, n0f.o(-1, -2));
                    qy0Var.N = j8;
                    qy0Var.show();
                    return;
                }
                TL_phone.deleteGroupCallMessages deletegroupcallmessages = new TL_phone.deleteGroupCallMessages();
                deletegroupcallmessages.call = rb8Var2.P;
                deletegroupcallmessages.messages.add(Integer.valueOf(de6Var.a));
                ConnectionsManager.getInstance(rb8Var2.O).sendRequest(deletegroupcallmessages, null);
                rb8Var2.b(de6Var.a);
                return;
            case 10:
                ne6 ne6Var2 = (ne6) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                int size = arrayList2.size();
                int i22 = 0;
                while (i22 < size) {
                    Object obj = arrayList2.get(i22);
                    i22++;
                    TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) obj;
                    yt7.f(ne6Var2.e).k(yt7.I2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.TRUE);
                }
                return;
            case 11:
                lh6 lh6Var = (lh6) this.b;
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
                ul.e3(new dx5(lh6Var, createBitmap2, gLSurfaceView, (byte) 17));
                return;
            case 12:
                lh6 lh6Var2 = (lh6) this.b;
                yh6 yh6Var = (yh6) this.c;
                lh6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                lh6Var2.h0(yh6Var.f);
                lh6Var2.y = false;
                return;
            case 13:
                ((EditText) this.b).removeTextChangedListener((vz) this.c);
                return;
            case 14:
                vj6 vj6Var = (vj6) this.b;
                Runnable runnable2 = (Runnable) this.c;
                tj6 tj6Var = vj6Var.a;
                int i23 = 0;
                while (true) {
                    jm2[] jm2VarArr = tj6Var.f;
                    if (i23 >= jm2VarArr.length) {
                        runnable2.run();
                        tj6Var.e = false;
                        return;
                    } else {
                        jm2VarArr[i23].E(0.0f);
                        i23++;
                    }
                }
            case 15:
                dk6 dk6Var = (dk6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                im6 im6Var = dk6Var.E;
                im6Var.y1(false, false);
                ul.v1(dk6Var.a);
                im6Var.C1((TLRPC.TL_auth_authorization) tLObject3, false);
                return;
            case 16:
                dk6 dk6Var2 = (dk6) this.b;
                String str2 = (String) this.c;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = dk6Var2.n.current_algo;
                boolean z2 = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow;
                byte[] c3 = z2 ? gz9.c(ul.i1(str2), (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
                bk6 bk6Var = new bk6(dk6Var2, b3);
                if (z2) {
                    TL_account.Password password = dk6Var2.n;
                    TLRPC.TL_inputCheckPasswordSRP d3 = gz9.d(c3, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                    if (d3 == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "PASSWORD_HASH_INVALID";
                        bk6Var.run(null, tL_error);
                        return;
                    } else {
                        TLRPC.TL_auth_checkPassword tL_auth_checkPassword = new TLRPC.TL_auth_checkPassword();
                        tL_auth_checkPassword.password = d3;
                        i2 = ((e) dk6Var2.E).currentAccount;
                        ConnectionsManager.getInstance(i2).sendRequest(tL_auth_checkPassword, bk6Var, 10);
                        return;
                    }
                }
                return;
            case 17:
                uk6 uk6Var = (uk6) this.b;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) this.c;
                uk6Var.Q.y1(false, false);
                ul.v1(uk6Var.Q.fragmentView.findFocus());
                uk6Var.Q.C1((TLRPC.TL_auth_authorization) auth_authorization, true);
                TLRPC.FileLocation fileLocation = uk6Var.P;
                if (fileLocation != null) {
                    Utilities.f.b(new j86(uk6Var, fileLocation, (byte) 18));
                    return;
                }
                return;
            case 18:
                uk6 uk6Var2 = (uk6) this.b;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) this.c;
                i3 = ((e) uk6Var2.Q).currentAccount;
                qh7 s1 = qh7.s1(i3);
                if (fileLocation2 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(df4.A(4));
                    sb.append("/");
                    sb.append(fileLocation2.volume_id);
                    sb.append("_");
                    s1.I2 = to9.l(sb, fileLocation2.local_id, ".jpg");
                    s1.getFileLoader().j0(false, 16777216, s1.I2, true);
                    return;
                }
                return;
            case 19:
                vk6 vk6Var = (vk6) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                im6 im6Var2 = vk6Var.H;
                im6Var2.y1(false, true);
                if (tL_error2 != null) {
                    if (tL_error2.text.equals("2FA_RECENT_CONFIRM")) {
                        im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131745787, "ResetAccountCancelledAlert"));
                        return;
                    } else {
                        im6Var2.z1(fg6.M0(2131745743, null), tL_error2.text);
                        return;
                    }
                }
                if (vk6Var.r == null || vk6Var.s == null || vk6Var.w == null) {
                    im6Var2.J1(0, true, null, true);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("phoneFormated", vk6Var.r);
                bundle.putString("phoneHash", vk6Var.s);
                bundle.putString("code", vk6Var.w);
                im6Var2.J1(5, true, bundle, false);
                return;
            case 20:
                ll6 ll6Var = (ll6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = fg6.M0(2131752553, null);
                alertDialog$Builder.a.U = fg6.a0("CancelLinkSuccess", null, 2131752554, pvb.k(new StringBuilder("+"), ll6Var.b, ud8.g()));
                alertDialog$Builder.j(fg6.M0(2131751999, null), null);
                alertDialog$Builder.a.setOnDismissListener(new gl6(ll6Var, b4));
                alertDialog$Builder.o();
                return;
            case 21:
                ((ll6) this.b).h0 = ((TLRPC.TL_error) this.c).text;
                return;
            case 22:
                ((ll6) this.b).v0.C1((TLRPC.TL_auth_authorization) ((TLObject) this.c), false);
                return;
            case 23:
                ll6 ll6Var2 = (ll6) this.b;
                Runnable runnable3 = (Runnable) this.c;
                vl2 vl2Var = ll6Var2.f;
                int i24 = 0;
                while (true) {
                    jm2[] jm2VarArr2 = vl2Var.f;
                    if (i24 >= jm2VarArr2.length) {
                        runnable3.run();
                        vl2Var.e = false;
                        return;
                    } else {
                        jm2VarArr2[i24].E(0.0f);
                        i24++;
                    }
                }
            case 24:
                ((cm3) this.b).a((String) this.c);
                return;
            case 25:
                hm6 hm6Var = (hm6) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                im6 im6Var3 = hm6Var.h0;
                SharedPreferences e1 = qh7.e1();
                if (!e1.getBoolean("firstloginshow", true) && !im6Var3.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    im6Var3.getParentActivity().requestPermissions((String[]) arrayList3.toArray(new String[0]), 7);
                    return;
                }
                e1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(im6Var3.getParentActivity());
                int i25 = svb.L5;
                alertDialog$Builder2.l(R.raw.incoming_calls, 46, svb.x0(null, i25, false), null);
                alertDialog$Builder2.m(i25, null);
                alertDialog$Builder2.j(fg6.M0(2131751729, "Continue"), null);
                String M0 = fg6.M0(2131754263, "AllowFillNumber");
                wd wdVar = alertDialog$Builder2.a;
                wdVar.U = M0;
                im6Var3.n = im6Var3.showDialog(wdVar, true, null);
                im6Var3.d0 = true;
                return;
            case 26:
                hm6 hm6Var2 = (hm6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (hm6Var2.o()) {
                    wd wdVar2 = new wd(3, null, hm6Var2.getContext());
                    wdVar2.setOnCancelListener(new gt0(cancellationTokenSource, b2));
                    wdVar2.show();
                    hm6Var2.c0 = wdVar2;
                    return;
                }
                return;
            case 27:
                ((lm6) this.b).a0((wd) this.c);
                return;
            case 28:
                to6 to6Var = (to6) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                to6Var.d0 = false;
                if (tL_error3 == null) {
                    lo6 l0 = to6Var.l0();
                    to6Var.k0.clear();
                    to6Var.n0(l0);
                    return;
                }
                return;
            default:
                ko6 ko6Var = (ko6) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                to6 to6Var2 = ko6Var.a;
                lo6 l02 = to6Var2.l0();
                to6Var2.j0.add(0, (TLRPC.TL_chatInviteExported) tLObject4);
                TLRPC.ChatFull chatFull = to6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    to6Var2.getMessagesStorage().y1(to6Var2.d.invitesCount, to6Var2.n);
                }
                to6Var2.n0(l02);
                return;
        }
    }
}
