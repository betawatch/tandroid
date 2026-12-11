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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class b76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b76(u11 u11Var, ce ceVar) {
        this.a = (byte) 1;
        this.b = u11Var;
        this.c = ceVar;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0719 A[Catch: all -> 0x07b5, InterruptedException -> 0x07f7, TryCatch #4 {InterruptedException -> 0x07f7, all -> 0x07b5, blocks: (B:129:0x0604, B:131:0x0608, B:133:0x0612, B:134:0x061c, B:136:0x0624, B:138:0x063a, B:140:0x0641, B:143:0x0647, B:146:0x064d, B:148:0x0655, B:150:0x0668, B:152:0x066c, B:153:0x067b, B:154:0x0681, B:161:0x06b7, B:162:0x06b9, B:167:0x06c2, B:169:0x06c6, B:171:0x06cf, B:173:0x06da, B:175:0x06e2, B:177:0x0701, B:179:0x0710, B:180:0x0715, B:182:0x0719, B:187:0x0725, B:189:0x0730, B:190:0x0737, B:199:0x068c, B:201:0x06a5, B:209:0x073d, B:211:0x0747, B:214:0x074c, B:216:0x0752, B:220:0x0766, B:225:0x077b, B:227:0x077f, B:229:0x0787, B:222:0x078e, B:236:0x0791), top: B:128:0x0604 }] */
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
        rf6 rf6Var;
        int i2;
        int i3;
        byte b = 5;
        byte b2 = 2;
        byte b3 = 0;
        switch (this.a) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                u11 u11Var = (u11) this.b;
                String str = LaunchActivity.D1;
                launchActivity.P0 = null;
                launchActivity.Q0 = null;
                launchActivity.R0 = null;
                launchActivity.S0 = null;
                launchActivity.V0 = null;
                launchActivity.T0 = null;
                if (u11Var != null) {
                    u11Var.b();
                    return;
                }
                return;
            case 1:
                u11 u11Var2 = (u11) this.b;
                ce ceVar = (ce) this.c;
                String str2 = LaunchActivity.D1;
                if (u11Var2 != null) {
                    u11Var2.b();
                }
                ceVar.dismiss();
                return;
            case 2:
                LaunchActivity launchActivity2 = (LaunchActivity) this.c;
                String str3 = (String) this.b;
                String str4 = LaunchActivity.D1;
                if (launchActivity2.p0.getFragmentStack().isEmpty()) {
                    return;
                }
                launchActivity2.p0.getFragmentStack().get(0).presentFragment(new PremiumPreviewFragment(0, Uri.parse(str3).getQueryParameter("ref")));
                return;
            case 3:
                da6 da6Var = (da6) this.c;
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList = da6Var.Z1;
                ye9 ye9Var = da6Var.j1;
                if (tLObject != null) {
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_messages_chats) tLObject).chats);
                    da6Var.z2 = false;
                    da6Var.A2.b(da6Var.e2 + 4);
                    int i4 = 0;
                    while (true) {
                        if (i4 >= ye9Var.getChildCount()) {
                            i = 0;
                        } else if (ye9Var.getChildAt(i4) instanceof ba6) {
                            i = ye9Var.getChildAt(i4).getTop();
                        } else {
                            i4++;
                        }
                    }
                    da6Var.s1();
                    if (da6Var.c2 >= 0 && i != 0) {
                        ((pa6) ye9Var.getLayoutManager()).g1(da6Var.c2 + 1, i);
                    }
                }
                int max = Math.max(arrayList.size(), da6Var.D2.e);
                da6Var.o2.j(max, false);
                da6Var.o2.setBagePosition(max / da6Var.D2.f);
                aa6 aa6Var = da6Var.o2;
                aa6Var.I = true;
                aa6Var.requestLayout();
                return;
            case 4:
                ((da6) this.c).T0((eg6) this.b, true);
                return;
            case 5:
                wb6 wb6Var = (wb6) this.c;
                TLObject tLObject2 = (TLObject) this.b;
                wb6Var.c();
                if (tLObject2 != null) {
                    wb6Var.a.k0((TL_account.Password) tLObject2);
                    return;
                }
                return;
            case 6:
                wb6 wb6Var2 = (wb6) this.c;
                if (((s85) this.b).f()) {
                    ku2.u(null, 2131742504, wb6.d(), R.raw.error, 36);
                    return;
                } else {
                    wb6Var2.v(new g3d(false), false);
                    return;
                }
            case 7:
                ((FiltersSetupActivity) this.b).d0(((wb6) this.c).a.N());
                return;
            case 8:
                cc6 cc6Var = (cc6) this.c;
                if (cc6Var.Q0 == ((ic6) this.b)) {
                    cc6Var.performLongClick();
                    cc6Var.Q0 = null;
                    cc6Var.O0.e(true);
                    return;
                }
                return;
            case 9:
                ((ec6) this.c).m((pg6) this.b, false);
                return;
            case 10:
                me6 me6Var = (me6) this.c;
                wo3 wo3Var = (wo3) this.b;
                me6Var.getClass();
                DictationAsr.Z();
                SparseArray sparseArray = new SparseArray();
                int i5 = 0;
                while (me6Var.d) {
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
                                            le6 le6Var = (le6) sparseArray.get(i6);
                                            if (le6Var == null) {
                                                le6Var = new le6(me6Var, i6);
                                                long j2 = me6Var.f;
                                                bArr = readIncomingAudio;
                                                me6Var.f = j2 + 1;
                                                le6Var.f = j2;
                                                if (i6 == 0 && me6Var.c) {
                                                    ExecutorService executorService = DictationLid.a;
                                                    le6Var.k = li7.e1().getString("tinylid_lang", null);
                                                }
                                                sparseArray.put(i6, le6Var);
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
                                                le6Var.e = currentTimeMillis;
                                            }
                                            if (le6Var.d == null) {
                                                if (z && i5 < 4) {
                                                    String str5 = le6Var.k;
                                                    wo3 k0 = str5 != null ? DictationAsr.k0(str5, wo3Var, false) : null;
                                                    if (k0 == null || !DictationAsr.F((uo3) k0.b)) {
                                                        k0 = wo3Var;
                                                    }
                                                    ap3 c2 = ap3.c(k0, le6Var);
                                                    le6Var.d = c2;
                                                    if (c2 != null) {
                                                        i5++;
                                                        le6Var.h = 0;
                                                        le6Var.g = 0;
                                                        le6Var.e();
                                                        le6Var.c(0, le6Var.c, le6Var.b);
                                                        ap3 ap3Var = le6Var.d;
                                                        byte[] bArr3 = le6Var.b;
                                                        int i11 = le6Var.c;
                                                        long j3 = ap3Var.c;
                                                        if (j3 != 0) {
                                                            j = 0;
                                                            nativeSessionPush2 = DictationAsr.nativeSessionPush(j3, bArr3, 0, i11);
                                                            ap3Var.b(nativeSessionPush2);
                                                        } else {
                                                            j = 0;
                                                        }
                                                        le6Var.c = 0;
                                                        if (le6Var.d == null) {
                                                            bArr2 = bArr;
                                                            le6Var.d(position, i7, bArr2);
                                                            readIncomingAudio = bArr2;
                                                        }
                                                    }
                                                }
                                                j = 0;
                                                if (le6Var.d == null) {
                                                }
                                            } else {
                                                j = 0;
                                            }
                                            bArr2 = bArr;
                                            le6Var.c(position, i7, bArr2);
                                            ap3 ap3Var2 = le6Var.d;
                                            long j4 = ap3Var2.c;
                                            if (j4 != j) {
                                                nativeSessionPush = DictationAsr.nativeSessionPush(j4, bArr2, position, i7);
                                                ap3Var2.b(nativeSessionPush);
                                            }
                                            le6Var.a();
                                            readIncomingAudio = bArr2;
                                        }
                                    }
                                }
                            }
                        }
                        while (true) {
                            Runnable runnable = (Runnable) me6Var.b.poll();
                            if (runnable != null) {
                                runnable.run();
                            } else {
                                for (int i12 = 0; i12 < sparseArray.size(); i12++) {
                                    le6 le6Var2 = (le6) sparseArray.valueAt(i12);
                                    long j5 = currentTimeMillis - le6Var2.e;
                                    ap3 ap3Var3 = le6Var2.d;
                                    if (ap3Var3 != null) {
                                        if (j5 > 6000) {
                                            ap3Var3.a();
                                            le6Var2.d = null;
                                            i5--;
                                            le6Var2.b();
                                            le6Var2.e();
                                        } else if (j5 > 1600 && le6Var2.i && !le6Var2.j.isEmpty()) {
                                            le6Var2.b();
                                            le6Var2.g = le6Var2.h;
                                        }
                                    }
                                }
                                Thread.sleep(60L);
                            }
                        }
                    } catch (InterruptedException unused) {
                        for (int i13 = 0; i13 < sparseArray.size(); i13++) {
                            le6 le6Var3 = (le6) sparseArray.valueAt(i13);
                            ap3 ap3Var4 = le6Var3.d;
                            if (ap3Var4 != null) {
                                ap3Var4.a();
                                le6Var3.d = null;
                            }
                            le6Var3.b();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            lf4.e("Dictation: live captions", th);
                            for (int i14 = 0; i14 < sparseArray.size(); i14++) {
                                le6 le6Var4 = (le6) sparseArray.valueAt(i14);
                                ap3 ap3Var5 = le6Var4.d;
                                if (ap3Var5 != null) {
                                    ap3Var5.a();
                                    le6Var4.d = null;
                                }
                                le6Var4.b();
                            }
                            return;
                        } catch (Throwable th2) {
                            for (int i15 = 0; i15 < sparseArray.size(); i15++) {
                                le6 le6Var5 = (le6) sparseArray.valueAt(i15);
                                ap3 ap3Var6 = le6Var5.d;
                                if (ap3Var6 != null) {
                                    ap3Var6.a();
                                    le6Var5.d = null;
                                }
                                le6Var5.b();
                            }
                            throw th2;
                        }
                    }
                }
                for (int i16 = 0; i16 < sparseArray.size(); i16++) {
                    le6 le6Var6 = (le6) sparseArray.valueAt(i16);
                    ap3 ap3Var7 = le6Var6.d;
                    if (ap3Var7 != null) {
                        ap3Var7.a();
                        le6Var6.d = null;
                    }
                    le6Var6.b();
                }
                return;
            case 11:
                ((ukb) this.c).L(ProfileActivity.b3(((hf6) this.b).c));
                return;
            case 12:
                nc8 nc8Var = (nc8) this.c;
                am.g(((cf6) this.b).w);
                if (am.F3()) {
                    Toast.makeText(nc8Var.getContext(), jh6.M0(2131743766, null), 0).show();
                    return;
                }
                return;
            case 13:
                nc8 nc8Var2 = (nc8) this.c;
                hf6 hf6Var = (hf6) this.b;
                long j6 = hf6Var.c;
                zd8 zd8Var = nc8Var2.j0;
                if (j6 != djc.h(zd8Var.c2).e() && ((rf6Var = nc8Var2.i0.B0) == null || j6 != fi3.n(rf6Var.l()))) {
                    if (zd8Var.n3 != null) {
                        for (int i17 = 0; i17 < zd8Var.n3.peers.size(); i17++) {
                            if (j6 != fi3.n(zd8Var.n3.peers.get(i17).peer)) {
                            }
                        }
                    }
                    Context context = nc8Var2.getContext();
                    long j7 = hf6Var.c;
                    zp0 zp0Var = new zp0(nc8Var2, hf6Var, b);
                    d83 d83Var = new d83(b2);
                    vy0 vy0Var = new vy0(1, (ewb) d83Var, context, false);
                    vy0Var.F();
                    LinearLayout j8 = gp9.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 20.0f);
                    hxb.X(textView, jwb.j5, d83Var);
                    textView.setTypeface(am.o());
                    textView.setText(jh6.M0(2131751455, null));
                    j8.addView(textView, b1f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
                    yk5 yk5Var = new yk5(context, d83Var);
                    yk5Var.setText(jh6.M0(2131751552, null));
                    j8.addView(yk5Var, b1f.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                    ri2 ri2Var = new ri2(context, 4, 21, true, d83Var);
                    mi2 checkBoxRound = ri2Var.getCheckBoxRound();
                    int i18 = jwb.V6;
                    int i19 = jwb.g7;
                    int i20 = jwb.k7;
                    checkBoxRound.b(i18, i19, i20);
                    ri2Var.e(jh6.M0(2131751461, null), null, false, true, false);
                    ri2Var.setOnClickListener(new ke(ri2Var, b2));
                    int i21 = jwb.i6;
                    pg0 f0 = jwb.f0(jwb.w0(i21, d83Var), 2, -1);
                    dxb M = hxb.M(i21);
                    ri2Var.setBackground(f0);
                    hxb.j(ri2Var, f0, null, M, d83Var);
                    j8.addView(ri2Var, b1f.o(-1, -2));
                    ri2 ri2Var2 = new ri2(context, 4, 21, true, d83Var);
                    ri2Var2.getCheckBoxRound().b(i18, i19, i20);
                    ri2Var2.e(jh6.a0(null, null, 2131751546, fi3.k(djc.t0, j7)), null, false, true, false);
                    ri2Var2.setOnClickListener(new ke(ri2Var2, (byte) 3));
                    pg0 f02 = jwb.f0(jwb.w0(i21, d83Var), 2, -1);
                    dxb M2 = hxb.M(i21);
                    ri2Var2.setBackground(f02);
                    hxb.j(ri2Var2, f02, null, M2, d83Var);
                    j8.addView(ri2Var2, b1f.o(-1, -2));
                    ri2 ri2Var3 = new ri2(context, 4, 21, true, d83Var);
                    ri2Var3.getCheckBoxRound().b(i18, i19, i20);
                    ri2Var3.e(jh6.a0(null, null, 2131751527, fi3.k(djc.t0, j7)), null, false, false, false);
                    ri2Var3.setOnClickListener(new ke(ri2Var3, (byte) 4));
                    pg0 f03 = jwb.f0(jwb.w0(i21, d83Var), 2, -1);
                    dxb M3 = hxb.M(i21);
                    ri2Var3.setBackground(f03);
                    hxb.j(ri2Var3, f03, null, M3, d83Var);
                    j8.addView(ri2Var3, b1f.o(-1, -2));
                    rtb rtbVar = new rtb(context, d83Var);
                    rtbVar.setBackgroundColor(-16777216);
                    rtbVar.setFixedSize(12);
                    j8.addView(rtbVar, b1f.o(-1, -2));
                    FrameLayout frameLayout = new FrameLayout(context);
                    l61 l61Var = new l61(d83Var, context, true);
                    l61Var.i(jh6.M0(2131751472, null), false, true);
                    l61Var.setOnClickListener(new gi(ri2Var, ri2Var2, ri2Var3, zp0Var, vy0Var, (byte) 8));
                    frameLayout.addView(l61Var, b1f.d(-1, 48.0f, ru7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
                    j8.addView(frameLayout, b1f.o(-1, -2));
                    vy0Var.N = j8;
                    vy0Var.show();
                    return;
                }
                TL_phone.deleteGroupCallMessages deletegroupcallmessages = new TL_phone.deleteGroupCallMessages();
                deletegroupcallmessages.call = nc8Var2.P;
                deletegroupcallmessages.messages.add(Integer.valueOf(hf6Var.a));
                ConnectionsManager.getInstance(nc8Var2.O).sendRequest(deletegroupcallmessages, null);
                nc8Var2.b(hf6Var.a);
                return;
            case 14:
                rf6 rf6Var2 = (rf6) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                int size = arrayList2.size();
                int i22 = 0;
                while (i22 < size) {
                    Object obj = arrayList2.get(i22);
                    i22++;
                    TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) obj;
                    ru7.f(rf6Var2.e).k(ru7.I2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.TRUE);
                }
                return;
            case 15:
                pi6 pi6Var = (pi6) this.c;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.b;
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
                am.f3(new ty5(pi6Var, createBitmap2, gLSurfaceView, (byte) 18));
                return;
            case 16:
                pi6 pi6Var2 = (pi6) this.c;
                cj6 cj6Var = (cj6) this.b;
                pi6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                pi6Var2.i0(cj6Var.f);
                pi6Var2.y = false;
                return;
            case 17:
                ((EditText) this.c).removeTextChangedListener((a00) this.b);
                return;
            case 18:
                zk6 zk6Var = (zk6) this.c;
                Runnable runnable2 = (Runnable) this.b;
                xk6 xk6Var = zk6Var.a;
                int i23 = 0;
                while (true) {
                    nm2[] nm2VarArr = xk6Var.f;
                    if (i23 >= nm2VarArr.length) {
                        runnable2.run();
                        xk6Var.e = false;
                        return;
                    } else {
                        nm2VarArr[i23].E(0.0f);
                        i23++;
                    }
                }
            case 19:
                hl6 hl6Var = (hl6) this.c;
                TLObject tLObject3 = (TLObject) this.b;
                nn6 nn6Var = hl6Var.E;
                nn6Var.z1(false, false);
                am.w1(hl6Var.a);
                nn6Var.D1((TLRPC.TL_auth_authorization) tLObject3, false);
                return;
            case 20:
                hl6 hl6Var2 = (hl6) this.c;
                String str6 = (String) this.b;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = hl6Var2.n.current_algo;
                boolean z2 = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow;
                byte[] c3 = z2 ? sz9.c(am.j1(str6), (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
                fl6 fl6Var = new fl6(hl6Var2, b2);
                if (z2) {
                    TL_account.Password password = hl6Var2.n;
                    TLRPC.TL_inputCheckPasswordSRP d3 = sz9.d(c3, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                    if (d3 == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "PASSWORD_HASH_INVALID";
                        fl6Var.run(null, tL_error);
                        return;
                    } else {
                        TLRPC.TL_auth_checkPassword tL_auth_checkPassword = new TLRPC.TL_auth_checkPassword();
                        tL_auth_checkPassword.password = d3;
                        i2 = ((e) hl6Var2.E).currentAccount;
                        ConnectionsManager.getInstance(i2).sendRequest(tL_auth_checkPassword, fl6Var, 10);
                        return;
                    }
                }
                return;
            case 21:
                zl6 zl6Var = (zl6) this.c;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) this.b;
                zl6Var.Q.z1(false, false);
                am.w1(zl6Var.Q.fragmentView.findFocus());
                zl6Var.Q.D1((TLRPC.TL_auth_authorization) auth_authorization, true);
                TLRPC.FileLocation fileLocation = zl6Var.P;
                if (fileLocation != null) {
                    Utilities.f.b(new b76(zl6Var, fileLocation, (byte) 22));
                    return;
                }
                return;
            case 22:
                zl6 zl6Var2 = (zl6) this.c;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) this.b;
                i3 = ((e) zl6Var2.Q).currentAccount;
                li7 s1 = li7.s1(i3);
                if (fileLocation2 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(gf4.A(4));
                    sb.append("/");
                    sb.append(fileLocation2.volume_id);
                    sb.append("_");
                    s1.I2 = gp9.l(sb, fileLocation2.local_id, ".jpg");
                    s1.getFileLoader().j0(false, 16777216, s1.I2, true);
                    return;
                }
                return;
            case 23:
                am6 am6Var = (am6) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                nn6 nn6Var2 = am6Var.H;
                nn6Var2.z1(false, true);
                if (tL_error2 != null) {
                    if (tL_error2.text.equals("2FA_RECENT_CONFIRM")) {
                        nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131745770, "ResetAccountCancelledAlert"));
                        return;
                    } else {
                        nn6Var2.A1(jh6.M0(2131745726, null), tL_error2.text);
                        return;
                    }
                }
                if (am6Var.r == null || am6Var.s == null || am6Var.w == null) {
                    nn6Var2.L1(0, true, null, true);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("phoneFormated", am6Var.r);
                bundle.putString("phoneHash", am6Var.s);
                bundle.putString("code", am6Var.w);
                nn6Var2.L1(5, true, bundle, false);
                return;
            case 24:
                qm6 qm6Var = (qm6) this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.b);
                alertDialog$Builder.a.S = jh6.M0(2131752554, null);
                alertDialog$Builder.a.U = jh6.a0("CancelLinkSuccess", null, 2131752555, gwb.k(new StringBuilder("+"), qm6Var.b, qe8.g()));
                alertDialog$Builder.j(jh6.M0(2131752000, null), null);
                alertDialog$Builder.a.setOnDismissListener(new mm6(qm6Var, b3));
                alertDialog$Builder.o();
                return;
            case 25:
                ((qm6) this.c).h0 = ((TLRPC.TL_error) this.b).text;
                return;
            case 26:
                ((qm6) this.c).v0.D1((TLRPC.TL_auth_authorization) ((TLObject) this.b), false);
                return;
            case 27:
                qm6 qm6Var2 = (qm6) this.c;
                Runnable runnable3 = (Runnable) this.b;
                zl2 zl2Var = qm6Var2.f;
                int i24 = 0;
                while (true) {
                    nm2[] nm2VarArr2 = zl2Var.f;
                    if (i24 >= nm2VarArr2.length) {
                        runnable3.run();
                        zl2Var.e = false;
                        return;
                    } else {
                        nm2VarArr2[i24].E(0.0f);
                        i24++;
                    }
                }
            case 28:
                ((fm3) this.c).a((String) this.b);
                return;
            default:
                mn6 mn6Var = (mn6) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                nn6 nn6Var3 = mn6Var.h0;
                SharedPreferences e1 = li7.e1();
                if (!e1.getBoolean("firstloginshow", true) && !nn6Var3.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    nn6Var3.f0++;
                    try {
                        nn6Var3.getParentActivity().requestPermissions((String[]) arrayList3.toArray(new String[0]), 7);
                        return;
                    } catch (Exception e) {
                        lf4.g(e, true);
                        nn6Var3.G1();
                        return;
                    }
                }
                e1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nn6Var3.getParentActivity());
                int i25 = jwb.L5;
                alertDialog$Builder2.l(R.raw.incoming_calls, 46, jwb.x0(null, i25, false), null);
                alertDialog$Builder2.m(i25, null);
                alertDialog$Builder2.j(jh6.M0(2131751730, "Continue"), null);
                String M0 = jh6.M0(2131754263, "AllowFillNumber");
                ce ceVar2 = alertDialog$Builder2.a;
                ceVar2.U = M0;
                nn6Var3.n = nn6Var3.showDialog(ceVar2, true, null);
                nn6Var3.d0 = true;
                return;
        }
    }

    public /* synthetic */ b76(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
