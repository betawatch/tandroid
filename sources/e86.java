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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e86(Object obj, Object obj2, byte b) {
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
        ie6 ie6Var;
        int i2;
        int i3;
        byte b = 5;
        byte b2 = 12;
        byte b3 = 2;
        byte b4 = 0;
        switch (this.a) {
            case 0:
                u86 u86Var = (u86) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = u86Var.Z1;
                td9 td9Var = u86Var.j1;
                if (tLObject != null) {
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_messages_chats) tLObject).chats);
                    u86Var.z2 = false;
                    u86Var.A2.b(u86Var.e2 + 4);
                    int i4 = 0;
                    while (true) {
                        if (i4 >= td9Var.getChildCount()) {
                            i = 0;
                        } else if (td9Var.getChildAt(i4) instanceof s86) {
                            i = td9Var.getChildAt(i4).getTop();
                        } else {
                            i4++;
                        }
                    }
                    u86Var.s1();
                    if (u86Var.c2 >= 0 && i != 0) {
                        ((g96) td9Var.getLayoutManager()).g1(u86Var.c2 + 1, i);
                    }
                }
                int max = Math.max(arrayList.size(), u86Var.D2.e);
                u86Var.o2.j(max, false);
                u86Var.o2.setBagePosition(max / u86Var.D2.f);
                r86 r86Var = u86Var.o2;
                r86Var.I = true;
                r86Var.requestLayout();
                return;
            case 1:
                ((u86) this.b).T0((ve6) this.c, true);
                return;
            case 2:
                na6 na6Var = (na6) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                na6Var.c();
                if (tLObject2 != null) {
                    na6Var.a.k0((TL_account.Password) tLObject2);
                    return;
                }
                return;
            case 3:
                ((FiltersSetupActivity) this.c).c0(((na6) this.b).a.N());
                return;
            case 4:
                ta6 ta6Var = (ta6) this.b;
                if (ta6Var.Q0 == ((za6) this.c)) {
                    ta6Var.performLongClick();
                    ta6Var.Q0 = null;
                    ta6Var.O0.e(true);
                    return;
                }
                return;
            case 5:
                ((va6) this.b).m((gf6) this.c, false);
                return;
            case 6:
                dd6 dd6Var = (dd6) this.b;
                oo3 oo3Var = (oo3) this.c;
                dd6Var.getClass();
                DictationAsr.Z();
                SparseArray sparseArray = new SparseArray();
                int i5 = 0;
                while (dd6Var.d) {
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
                                            cd6 cd6Var = (cd6) sparseArray.get(i6);
                                            if (cd6Var == null) {
                                                cd6Var = new cd6(dd6Var, i6);
                                                long j2 = dd6Var.f;
                                                bArr = readIncomingAudio;
                                                dd6Var.f = j2 + 1;
                                                cd6Var.f = j2;
                                                if (i6 == 0 && dd6Var.c) {
                                                    ExecutorService executorService = DictationLid.a;
                                                    cd6Var.k = kh7.e1().getString("tinylid_lang", null);
                                                }
                                                sparseArray.put(i6, cd6Var);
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
                                                cd6Var.e = currentTimeMillis;
                                            }
                                            if (cd6Var.d == null) {
                                                if (z && i5 < 4) {
                                                    String str = cd6Var.k;
                                                    oo3 k0 = str != null ? DictationAsr.k0(str, oo3Var, false) : null;
                                                    if (k0 == null || !DictationAsr.F((mo3) k0.b)) {
                                                        k0 = oo3Var;
                                                    }
                                                    so3 c2 = so3.c(k0, cd6Var);
                                                    cd6Var.d = c2;
                                                    if (c2 != null) {
                                                        i5++;
                                                        cd6Var.h = 0;
                                                        cd6Var.g = 0;
                                                        cd6Var.e();
                                                        cd6Var.c(0, cd6Var.c, cd6Var.b);
                                                        so3 so3Var = cd6Var.d;
                                                        byte[] bArr3 = cd6Var.b;
                                                        int i11 = cd6Var.c;
                                                        long j3 = so3Var.c;
                                                        if (j3 != 0) {
                                                            j = 0;
                                                            nativeSessionPush2 = DictationAsr.nativeSessionPush(j3, bArr3, 0, i11);
                                                            so3Var.b(nativeSessionPush2);
                                                        } else {
                                                            j = 0;
                                                        }
                                                        cd6Var.c = 0;
                                                        if (cd6Var.d == null) {
                                                            bArr2 = bArr;
                                                            cd6Var.d(position, i7, bArr2);
                                                            readIncomingAudio = bArr2;
                                                        }
                                                    }
                                                }
                                                j = 0;
                                                if (cd6Var.d == null) {
                                                }
                                            } else {
                                                j = 0;
                                            }
                                            bArr2 = bArr;
                                            cd6Var.c(position, i7, bArr2);
                                            so3 so3Var2 = cd6Var.d;
                                            long j4 = so3Var2.c;
                                            if (j4 != j) {
                                                nativeSessionPush = DictationAsr.nativeSessionPush(j4, bArr2, position, i7);
                                                so3Var2.b(nativeSessionPush);
                                            }
                                            cd6Var.a();
                                            readIncomingAudio = bArr2;
                                        }
                                    }
                                }
                            }
                        }
                        while (true) {
                            Runnable runnable = (Runnable) dd6Var.b.poll();
                            if (runnable != null) {
                                runnable.run();
                            } else {
                                for (int i12 = 0; i12 < sparseArray.size(); i12++) {
                                    cd6 cd6Var2 = (cd6) sparseArray.valueAt(i12);
                                    long j5 = currentTimeMillis - cd6Var2.e;
                                    so3 so3Var3 = cd6Var2.d;
                                    if (so3Var3 != null) {
                                        if (j5 > 6000) {
                                            so3Var3.a();
                                            cd6Var2.d = null;
                                            i5--;
                                            cd6Var2.b();
                                            cd6Var2.e();
                                        } else if (j5 > 1600 && cd6Var2.i && !cd6Var2.j.isEmpty()) {
                                            cd6Var2.b();
                                            cd6Var2.g = cd6Var2.h;
                                        }
                                    }
                                }
                                Thread.sleep(60L);
                            }
                        }
                    } catch (InterruptedException unused) {
                        for (int i13 = 0; i13 < sparseArray.size(); i13++) {
                            cd6 cd6Var3 = (cd6) sparseArray.valueAt(i13);
                            so3 so3Var4 = cd6Var3.d;
                            if (so3Var4 != null) {
                                so3Var4.a();
                                cd6Var3.d = null;
                            }
                            cd6Var3.b();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            ef4.e("Dictation: live captions", th);
                            for (int i14 = 0; i14 < sparseArray.size(); i14++) {
                                cd6 cd6Var4 = (cd6) sparseArray.valueAt(i14);
                                so3 so3Var5 = cd6Var4.d;
                                if (so3Var5 != null) {
                                    so3Var5.a();
                                    cd6Var4.d = null;
                                }
                                cd6Var4.b();
                            }
                            return;
                        } catch (Throwable th2) {
                            for (int i15 = 0; i15 < sparseArray.size(); i15++) {
                                cd6 cd6Var5 = (cd6) sparseArray.valueAt(i15);
                                so3 so3Var6 = cd6Var5.d;
                                if (so3Var6 != null) {
                                    so3Var6.a();
                                    cd6Var5.d = null;
                                }
                                cd6Var5.b();
                            }
                            throw th2;
                        }
                    }
                }
                for (int i16 = 0; i16 < sparseArray.size(); i16++) {
                    cd6 cd6Var6 = (cd6) sparseArray.valueAt(i16);
                    so3 so3Var7 = cd6Var6.d;
                    if (so3Var7 != null) {
                        so3Var7.a();
                        cd6Var6.d = null;
                    }
                    cd6Var6.b();
                }
                return;
            case 7:
                ((ujb) this.b).L(ProfileActivity.Q2(((yd6) this.c).c));
                return;
            case 8:
                kb8 kb8Var = (kb8) this.b;
                pl.g(((td6) this.c).w);
                if (pl.E3()) {
                    Toast.makeText(kb8Var.getContext(), ag6.M0(2131743788, null), 0).show();
                    return;
                }
                return;
            case 9:
                kb8 kb8Var2 = (kb8) this.b;
                yd6 yd6Var = (yd6) this.c;
                long j6 = yd6Var.c;
                wc8 wc8Var = kb8Var2.j0;
                if (j6 != nic.h(wc8Var.w2).e() && ((ie6Var = kb8Var2.i0.B0) == null || j6 != uh3.n(ie6Var.l()))) {
                    if (wc8Var.H3 != null) {
                        for (int i17 = 0; i17 < wc8Var.H3.peers.size(); i17++) {
                            if (j6 != uh3.n(wc8Var.H3.peers.get(i17).peer)) {
                            }
                        }
                    }
                    Context context = kb8Var2.getContext();
                    long j7 = yd6Var.c;
                    op0 op0Var = new op0(kb8Var2, yd6Var, b);
                    v73 v73Var = new v73(b3);
                    ly0 ly0Var = new ly0(1, (hvb) v73Var, context, false);
                    ly0Var.F();
                    LinearLayout i18 = io9.i(context, 1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 20.0f);
                    jwb.X(textView, lvb.j5, v73Var);
                    textView.setTypeface(pl.o());
                    textView.setText(ag6.M0(2131751453, null));
                    i18.addView(textView, j0f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
                    pj5 pj5Var = new pj5(context, v73Var);
                    pj5Var.setText(ag6.M0(2131751550, null));
                    i18.addView(pj5Var, j0f.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                    ii2 ii2Var = new ii2(context, 4, 21, true, v73Var);
                    di2 checkBoxRound = ii2Var.getCheckBoxRound();
                    int i19 = lvb.V6;
                    int i20 = lvb.g7;
                    int i21 = lvb.k7;
                    checkBoxRound.b(i19, i20, i21);
                    ii2Var.e(ag6.M0(2131751459, null), null, false, true, false);
                    ii2Var.setOnClickListener(new yd(ii2Var, b3));
                    int i22 = lvb.i6;
                    fg0 f0 = lvb.f0(lvb.v0(i22, v73Var), 2, -1);
                    fwb M = jwb.M(i22);
                    ii2Var.setBackground(f0);
                    jwb.j(ii2Var, f0, null, M, v73Var);
                    i18.addView(ii2Var, j0f.o(-1, -2));
                    ii2 ii2Var2 = new ii2(context, 4, 21, true, v73Var);
                    ii2Var2.getCheckBoxRound().b(i19, i20, i21);
                    ii2Var2.e(ag6.a0(null, null, 2131751544, uh3.k(nic.t0, j7)), null, false, true, false);
                    ii2Var2.setOnClickListener(new yd(ii2Var2, (byte) 3));
                    fg0 f02 = lvb.f0(lvb.v0(i22, v73Var), 2, -1);
                    fwb M2 = jwb.M(i22);
                    ii2Var2.setBackground(f02);
                    jwb.j(ii2Var2, f02, null, M2, v73Var);
                    i18.addView(ii2Var2, j0f.o(-1, -2));
                    ii2 ii2Var3 = new ii2(context, 4, 21, true, v73Var);
                    ii2Var3.getCheckBoxRound().b(i19, i20, i21);
                    ii2Var3.e(ag6.a0(null, null, 2131751525, uh3.k(nic.t0, j7)), null, false, false, false);
                    ii2Var3.setOnClickListener(new yd(ii2Var3, (byte) 4));
                    fg0 f03 = lvb.f0(lvb.v0(i22, v73Var), 2, -1);
                    fwb M3 = jwb.M(i22);
                    ii2Var3.setBackground(f03);
                    jwb.j(ii2Var3, f03, null, M3, v73Var);
                    i18.addView(ii2Var3, j0f.o(-1, -2));
                    tsb tsbVar = new tsb(context, v73Var);
                    tsbVar.setBackgroundColor(-16777216);
                    tsbVar.setFixedSize(12);
                    i18.addView(tsbVar, j0f.o(-1, -2));
                    FrameLayout frameLayout = new FrameLayout(context);
                    b61 b61Var = new b61(v73Var, context, true);
                    b61Var.i(ag6.M0(2131751470, null), false, true);
                    b61Var.setOnClickListener(new vh(ii2Var, ii2Var2, ii2Var3, op0Var, ly0Var, (byte) 8));
                    frameLayout.addView(b61Var, j0f.d(-1, 48.0f, rt7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
                    i18.addView(frameLayout, j0f.o(-1, -2));
                    ly0Var.N = i18;
                    ly0Var.show();
                    return;
                }
                TL_phone.deleteGroupCallMessages deletegroupcallmessages = new TL_phone.deleteGroupCallMessages();
                deletegroupcallmessages.call = kb8Var2.P;
                deletegroupcallmessages.messages.add(Integer.valueOf(yd6Var.a));
                ConnectionsManager.getInstance(kb8Var2.O).sendRequest(deletegroupcallmessages, null);
                kb8Var2.b(yd6Var.a);
                return;
            case 10:
                ie6 ie6Var2 = (ie6) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                int size = arrayList2.size();
                int i23 = 0;
                while (i23 < size) {
                    Object obj = arrayList2.get(i23);
                    i23++;
                    TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) obj;
                    rt7.f(ie6Var2.e).k(rt7.I2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.TRUE);
                }
                return;
            case 11:
                gh6 gh6Var = (gh6) this.b;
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
                pl.e3(new yw5(gh6Var, createBitmap2, gLSurfaceView, (byte) 17));
                return;
            case 12:
                gh6 gh6Var2 = (gh6) this.b;
                th6 th6Var = (th6) this.c;
                gh6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                gh6Var2.h0(th6Var.f);
                gh6Var2.y = false;
                return;
            case 13:
                ((EditText) this.b).removeTextChangedListener((qz) this.c);
                return;
            case 14:
                qj6 qj6Var = (qj6) this.b;
                Runnable runnable2 = (Runnable) this.c;
                oj6 oj6Var = qj6Var.a;
                int i24 = 0;
                while (true) {
                    em2[] em2VarArr = oj6Var.f;
                    if (i24 >= em2VarArr.length) {
                        runnable2.run();
                        oj6Var.e = false;
                        return;
                    } else {
                        em2VarArr[i24].E(0.0f);
                        i24++;
                    }
                }
            case 15:
                yj6 yj6Var = (yj6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                dm6 dm6Var = yj6Var.E;
                dm6Var.y1(false, false);
                pl.v1(yj6Var.a);
                dm6Var.C1((TLRPC.TL_auth_authorization) tLObject3, false);
                return;
            case 16:
                yj6 yj6Var2 = (yj6) this.b;
                String str2 = (String) this.c;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = yj6Var2.n.current_algo;
                boolean z2 = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow;
                byte[] c3 = z2 ? vy9.c(pl.i1(str2), (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
                wj6 wj6Var = new wj6(yj6Var2, b3);
                if (z2) {
                    TL_account.Password password = yj6Var2.n;
                    TLRPC.TL_inputCheckPasswordSRP d3 = vy9.d(c3, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                    if (d3 == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "PASSWORD_HASH_INVALID";
                        wj6Var.run(null, tL_error);
                        return;
                    } else {
                        TLRPC.TL_auth_checkPassword tL_auth_checkPassword = new TLRPC.TL_auth_checkPassword();
                        tL_auth_checkPassword.password = d3;
                        i2 = ((e) yj6Var2.E).currentAccount;
                        ConnectionsManager.getInstance(i2).sendRequest(tL_auth_checkPassword, wj6Var, 10);
                        return;
                    }
                }
                return;
            case 17:
                pk6 pk6Var = (pk6) this.b;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) this.c;
                pk6Var.Q.y1(false, false);
                pl.v1(pk6Var.Q.fragmentView.findFocus());
                pk6Var.Q.C1((TLRPC.TL_auth_authorization) auth_authorization, true);
                TLRPC.FileLocation fileLocation = pk6Var.P;
                if (fileLocation != null) {
                    Utilities.f.b(new e86(pk6Var, fileLocation, (byte) 18));
                    return;
                }
                return;
            case 18:
                pk6 pk6Var2 = (pk6) this.b;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) this.c;
                i3 = ((e) pk6Var2.Q).currentAccount;
                kh7 s1 = kh7.s1(i3);
                if (fileLocation2 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(ze4.A(4));
                    sb.append("/");
                    sb.append(fileLocation2.volume_id);
                    sb.append("_");
                    s1.I2 = io9.k(sb, fileLocation2.local_id, ".jpg");
                    s1.getFileLoader().j0(false, 16777216, s1.I2, true);
                    return;
                }
                return;
            case 19:
                qk6 qk6Var = (qk6) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                dm6 dm6Var2 = qk6Var.H;
                dm6Var2.y1(false, true);
                if (tL_error2 != null) {
                    if (tL_error2.text.equals("2FA_RECENT_CONFIRM")) {
                        dm6Var2.z1(ag6.M0(2131745742, null), ag6.M0(2131745786, "ResetAccountCancelledAlert"));
                        return;
                    } else {
                        dm6Var2.z1(ag6.M0(2131745742, null), tL_error2.text);
                        return;
                    }
                }
                if (qk6Var.r == null || qk6Var.s == null || qk6Var.w == null) {
                    dm6Var2.J1(0, true, null, true);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("phoneFormated", qk6Var.r);
                bundle.putString("phoneHash", qk6Var.s);
                bundle.putString("code", qk6Var.w);
                dm6Var2.J1(5, true, bundle, false);
                return;
            case 20:
                gl6 gl6Var = (gl6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = ag6.M0(2131752552, null);
                alertDialog$Builder.a.U = ag6.a0("CancelLinkSuccess", null, 2131752553, wub.l(new StringBuilder("+"), gl6Var.b, nd8.g()));
                alertDialog$Builder.j(ag6.M0(2131751998, null), null);
                alertDialog$Builder.a.setOnDismissListener(new bl6(gl6Var, b4));
                alertDialog$Builder.o();
                return;
            case 21:
                ((gl6) this.b).h0 = ((TLRPC.TL_error) this.c).text;
                return;
            case 22:
                ((gl6) this.b).v0.C1((TLRPC.TL_auth_authorization) ((TLObject) this.c), false);
                return;
            case 23:
                gl6 gl6Var2 = (gl6) this.b;
                Runnable runnable3 = (Runnable) this.c;
                ql2 ql2Var = gl6Var2.f;
                int i25 = 0;
                while (true) {
                    em2[] em2VarArr2 = ql2Var.f;
                    if (i25 >= em2VarArr2.length) {
                        runnable3.run();
                        ql2Var.e = false;
                        return;
                    } else {
                        em2VarArr2[i25].E(0.0f);
                        i25++;
                    }
                }
            case 24:
                ((wl3) this.b).a((String) this.c);
                return;
            case 25:
                cm6 cm6Var = (cm6) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                dm6 dm6Var3 = cm6Var.h0;
                SharedPreferences e1 = kh7.e1();
                if (!e1.getBoolean("firstloginshow", true) && !dm6Var3.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    dm6Var3.getParentActivity().requestPermissions((String[]) arrayList3.toArray(new String[0]), 7);
                    return;
                }
                e1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dm6Var3.getParentActivity());
                int i26 = lvb.L5;
                alertDialog$Builder2.l(R.raw.incoming_calls, 46, lvb.w0(null, i26, false), null);
                alertDialog$Builder2.m(i26, null);
                alertDialog$Builder2.j(ag6.M0(2131751728, "Continue"), null);
                String M0 = ag6.M0(2131754263, "AllowFillNumber");
                qd qdVar = alertDialog$Builder2.a;
                qdVar.U = M0;
                dm6Var3.n = dm6Var3.showDialog(qdVar, true, null);
                dm6Var3.d0 = true;
                return;
            case 26:
                cm6 cm6Var2 = (cm6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (cm6Var2.o()) {
                    qd qdVar2 = new qd(3, null, cm6Var2.getContext());
                    qdVar2.setOnCancelListener(new bt0(cancellationTokenSource, b2));
                    qdVar2.show();
                    cm6Var2.c0 = qdVar2;
                    return;
                }
                return;
            case 27:
                ((gm6) this.b).a0((qd) this.c);
                return;
            case 28:
                no6 no6Var = (no6) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                no6Var.d0 = false;
                if (tL_error3 == null) {
                    fo6 l0 = no6Var.l0();
                    no6Var.k0.clear();
                    no6Var.n0(l0);
                    return;
                }
                return;
            default:
                eo6 eo6Var = (eo6) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                no6 no6Var2 = eo6Var.a;
                fo6 l02 = no6Var2.l0();
                no6Var2.j0.add(0, (TLRPC.TL_chatInviteExported) tLObject4);
                TLRPC.ChatFull chatFull = no6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    no6Var2.getMessagesStorage().y1(no6Var2.d.invitesCount, no6Var2.n);
                }
                no6Var2.n0(l02);
                return;
        }
    }
}
