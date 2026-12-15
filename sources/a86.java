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
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a86(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0742 A[Catch: all -> 0x07de, InterruptedException -> 0x0820, TryCatch #4 {InterruptedException -> 0x0820, all -> 0x07de, blocks: (B:134:0x062d, B:136:0x0631, B:138:0x063b, B:139:0x0645, B:141:0x064d, B:143:0x0663, B:145:0x066a, B:148:0x0670, B:151:0x0676, B:153:0x067e, B:155:0x0691, B:157:0x0695, B:158:0x06a4, B:159:0x06aa, B:166:0x06e0, B:167:0x06e2, B:172:0x06eb, B:174:0x06ef, B:176:0x06f8, B:178:0x0703, B:180:0x070b, B:182:0x072a, B:184:0x0739, B:185:0x073e, B:187:0x0742, B:192:0x074e, B:194:0x0759, B:195:0x0760, B:204:0x06b5, B:206:0x06ce, B:214:0x0766, B:216:0x0770, B:219:0x0775, B:221:0x077b, B:225:0x078f, B:230:0x07a4, B:232:0x07a8, B:234:0x07b0, B:227:0x07b7, B:241:0x07ba), top: B:133:0x062d }] */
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
        qg6 qg6Var;
        int i2;
        int i3;
        byte b = 5;
        byte b2 = 12;
        byte b3 = 2;
        byte b4 = 0;
        switch (this.a) {
            case 0:
                u11 u11Var = (u11) this.b;
                de deVar = (de) this.c;
                String str = LaunchActivity.D1;
                if (u11Var != null) {
                    u11Var.b();
                }
                deVar.dismiss();
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                String str2 = (String) this.c;
                String str3 = LaunchActivity.D1;
                if (launchActivity.p0.getFragmentStack().isEmpty()) {
                    return;
                }
                launchActivity.p0.getFragmentStack().get(0).presentFragment(new PremiumPreviewFragment(0, Uri.parse(str2).getQueryParameter("ref")));
                return;
            case 2:
                cb6 cb6Var = (cb6) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = cb6Var.Z1;
                eg9 eg9Var = cb6Var.j1;
                if (tLObject != null) {
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_messages_chats) tLObject).chats);
                    cb6Var.z2 = false;
                    cb6Var.A2.b(cb6Var.e2 + 4);
                    int i4 = 0;
                    while (true) {
                        if (i4 >= eg9Var.getChildCount()) {
                            i = 0;
                        } else if (eg9Var.getChildAt(i4) instanceof ab6) {
                            i = eg9Var.getChildAt(i4).getTop();
                        } else {
                            i4++;
                        }
                    }
                    cb6Var.s1();
                    if (cb6Var.c2 >= 0 && i != 0) {
                        ((ob6) eg9Var.getLayoutManager()).g1(cb6Var.c2 + 1, i);
                    }
                }
                int max = Math.max(arrayList.size(), cb6Var.D2.e);
                cb6Var.o2.j(max, false);
                cb6Var.o2.setBagePosition(max / cb6Var.D2.f);
                za6 za6Var = cb6Var.o2;
                za6Var.I = true;
                za6Var.requestLayout();
                return;
            case 3:
                ((cb6) this.b).T0((dh6) this.c, true);
                return;
            case 4:
                vc6 vc6Var = (vc6) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                vc6Var.c();
                if (tLObject2 != null) {
                    vc6Var.a.k0((TL_account.Password) tLObject2);
                    return;
                }
                return;
            case 5:
                vc6 vc6Var2 = (vc6) this.b;
                if (((m95) this.c).f()) {
                    zu2.u(null, 2131742484, vc6.d(), R.raw.error, 36);
                    return;
                } else {
                    vc6Var2.v(new l5d(false), false);
                    return;
                }
            case 6:
                ((FiltersSetupActivity) this.c).d0(((vc6) this.b).a.N());
                return;
            case 7:
                bd6 bd6Var = (bd6) this.b;
                if (bd6Var.Q0 == ((hd6) this.c)) {
                    bd6Var.performLongClick();
                    bd6Var.Q0 = null;
                    bd6Var.O0.e(true);
                    return;
                }
                return;
            case 8:
                ((dd6) this.b).m((oh6) this.c, false);
                return;
            case 9:
                lf6 lf6Var = (lf6) this.b;
                lp3 lp3Var = (lp3) this.c;
                lf6Var.getClass();
                DictationAsr.d0();
                SparseArray sparseArray = new SparseArray();
                int i5 = 0;
                while (lf6Var.d) {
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
                                            kf6 kf6Var = (kf6) sparseArray.get(i6);
                                            if (kf6Var == null) {
                                                kf6Var = new kf6(lf6Var, i6);
                                                long j2 = lf6Var.f;
                                                bArr = readIncomingAudio;
                                                lf6Var.f = j2 + 1;
                                                kf6Var.f = j2;
                                                if (i6 == 0 && lf6Var.c) {
                                                    ExecutorService executorService = DictationLid.a;
                                                    kf6Var.k = mj7.e1().getString("tinylid_lang", null);
                                                }
                                                sparseArray.put(i6, kf6Var);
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
                                                kf6Var.e = currentTimeMillis;
                                            }
                                            if (kf6Var.d == null) {
                                                if (z && i5 < 4) {
                                                    String str4 = kf6Var.k;
                                                    lp3 p0 = str4 != null ? DictationAsr.p0(str4, lp3Var, false) : null;
                                                    if (p0 == null || !DictationAsr.I((jp3) p0.b)) {
                                                        p0 = lp3Var;
                                                    }
                                                    pp3 c2 = pp3.c(p0, kf6Var);
                                                    kf6Var.d = c2;
                                                    if (c2 != null) {
                                                        i5++;
                                                        kf6Var.h = 0;
                                                        kf6Var.g = 0;
                                                        kf6Var.e();
                                                        kf6Var.c(0, kf6Var.c, kf6Var.b);
                                                        pp3 pp3Var = kf6Var.d;
                                                        byte[] bArr3 = kf6Var.b;
                                                        int i11 = kf6Var.c;
                                                        long j3 = pp3Var.c;
                                                        if (j3 != 0) {
                                                            j = 0;
                                                            nativeSessionPush2 = DictationAsr.nativeSessionPush(j3, bArr3, 0, i11);
                                                            pp3Var.b(nativeSessionPush2);
                                                        } else {
                                                            j = 0;
                                                        }
                                                        kf6Var.c = 0;
                                                        if (kf6Var.d == null) {
                                                            bArr2 = bArr;
                                                            kf6Var.d(position, i7, bArr2);
                                                            readIncomingAudio = bArr2;
                                                        }
                                                    }
                                                }
                                                j = 0;
                                                if (kf6Var.d == null) {
                                                }
                                            } else {
                                                j = 0;
                                            }
                                            bArr2 = bArr;
                                            kf6Var.c(position, i7, bArr2);
                                            pp3 pp3Var2 = kf6Var.d;
                                            long j4 = pp3Var2.c;
                                            if (j4 != j) {
                                                nativeSessionPush = DictationAsr.nativeSessionPush(j4, bArr2, position, i7);
                                                pp3Var2.b(nativeSessionPush);
                                            }
                                            kf6Var.a();
                                            readIncomingAudio = bArr2;
                                        }
                                    }
                                }
                            }
                        }
                        while (true) {
                            Runnable runnable = (Runnable) lf6Var.b.poll();
                            if (runnable != null) {
                                runnable.run();
                            } else {
                                for (int i12 = 0; i12 < sparseArray.size(); i12++) {
                                    kf6 kf6Var2 = (kf6) sparseArray.valueAt(i12);
                                    long j5 = currentTimeMillis - kf6Var2.e;
                                    pp3 pp3Var3 = kf6Var2.d;
                                    if (pp3Var3 != null) {
                                        if (j5 > 6000) {
                                            pp3Var3.a();
                                            kf6Var2.d = null;
                                            i5--;
                                            kf6Var2.b();
                                            kf6Var2.e();
                                        } else if (j5 > 1600 && kf6Var2.i && !kf6Var2.j.isEmpty()) {
                                            kf6Var2.b();
                                            kf6Var2.g = kf6Var2.h;
                                        }
                                    }
                                }
                                Thread.sleep(60L);
                            }
                        }
                    } catch (InterruptedException unused) {
                        for (int i13 = 0; i13 < sparseArray.size(); i13++) {
                            kf6 kf6Var3 = (kf6) sparseArray.valueAt(i13);
                            pp3 pp3Var4 = kf6Var3.d;
                            if (pp3Var4 != null) {
                                pp3Var4.a();
                                kf6Var3.d = null;
                            }
                            kf6Var3.b();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            cg4.e("Dictation: live captions", th);
                            for (int i14 = 0; i14 < sparseArray.size(); i14++) {
                                kf6 kf6Var4 = (kf6) sparseArray.valueAt(i14);
                                pp3 pp3Var5 = kf6Var4.d;
                                if (pp3Var5 != null) {
                                    pp3Var5.a();
                                    kf6Var4.d = null;
                                }
                                kf6Var4.b();
                            }
                            return;
                        } catch (Throwable th2) {
                            for (int i15 = 0; i15 < sparseArray.size(); i15++) {
                                kf6 kf6Var5 = (kf6) sparseArray.valueAt(i15);
                                pp3 pp3Var6 = kf6Var5.d;
                                if (pp3Var6 != null) {
                                    pp3Var6.a();
                                    kf6Var5.d = null;
                                }
                                kf6Var5.b();
                            }
                            throw th2;
                        }
                    }
                }
                for (int i16 = 0; i16 < sparseArray.size(); i16++) {
                    kf6 kf6Var6 = (kf6) sparseArray.valueAt(i16);
                    pp3 pp3Var7 = kf6Var6.d;
                    if (pp3Var7 != null) {
                        pp3Var7.a();
                        kf6Var6.d = null;
                    }
                    kf6Var6.b();
                }
                return;
            case 10:
                ((qmb) this.b).L(ProfileActivity.b3(((gg6) this.c).c));
                return;
            case 11:
                td8 td8Var = (td8) this.b;
                bm.g(((bg6) this.c).w);
                if (bm.F3()) {
                    Toast.makeText(td8Var.getContext(), ii6.M0(2131743750, null), 0).show();
                    return;
                }
                return;
            case 12:
                td8 td8Var2 = (td8) this.b;
                gg6 gg6Var = (gg6) this.c;
                long j6 = gg6Var.c;
                ff8 ff8Var = td8Var2.j0;
                if (j6 != glc.h(ff8Var.d2).e() && ((qg6Var = td8Var2.i0.B0) == null || j6 != si3.n(qg6Var.l()))) {
                    if (ff8Var.o3 != null) {
                        for (int i17 = 0; i17 < ff8Var.o3.peers.size(); i17++) {
                            if (j6 != si3.n(ff8Var.o3.peers.get(i17).peer)) {
                            }
                        }
                    }
                    Context context = td8Var2.getContext();
                    long j7 = gg6Var.c;
                    zp0 zp0Var = new zp0(td8Var2, gg6Var, b);
                    r83 r83Var = new r83(b3);
                    vy0 vy0Var = new vy0(1, (ayb) r83Var, context, false);
                    vy0Var.G();
                    LinearLayout i18 = qs9.i(context, 1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 20.0f);
                    gzb.X(textView, eyb.d5, r83Var);
                    textView.setTypeface(bm.o());
                    textView.setText(ii6.M0(2131751455, null));
                    i18.addView(textView, j3f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
                    wl5 wl5Var = new wl5(context, r83Var);
                    wl5Var.setText(ii6.M0(2131751552, null));
                    i18.addView(wl5Var, j3f.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                    dj2 dj2Var = new dj2(context, 4, 21, true, r83Var);
                    yi2 checkBoxRound = dj2Var.getCheckBoxRound();
                    int i19 = eyb.P6;
                    int i20 = eyb.a7;
                    int i21 = eyb.e7;
                    checkBoxRound.b(i19, i20, i21);
                    dj2Var.e(ii6.M0(2131751461, null), null, false, true, false);
                    dj2Var.setOnClickListener(new le(dj2Var, b3));
                    int i22 = eyb.c6;
                    xv9 c0 = eyb.c0(eyb.u0(i22, r83Var), 2, -1);
                    czb M = gzb.M(i22);
                    dj2Var.setBackground(c0);
                    gzb.j(dj2Var, c0, null, M, r83Var);
                    i18.addView(dj2Var, j3f.o(-1, -2));
                    dj2 dj2Var2 = new dj2(context, 4, 21, true, r83Var);
                    dj2Var2.getCheckBoxRound().b(i19, i20, i21);
                    dj2Var2.e(ii6.a0(null, null, 2131751546, si3.k(glc.t0, j7)), null, false, true, false);
                    dj2Var2.setOnClickListener(new le(dj2Var2, (byte) 3));
                    xv9 c02 = eyb.c0(eyb.u0(i22, r83Var), 2, -1);
                    czb M2 = gzb.M(i22);
                    dj2Var2.setBackground(c02);
                    gzb.j(dj2Var2, c02, null, M2, r83Var);
                    i18.addView(dj2Var2, j3f.o(-1, -2));
                    dj2 dj2Var3 = new dj2(context, 4, 21, true, r83Var);
                    dj2Var3.getCheckBoxRound().b(i19, i20, i21);
                    dj2Var3.e(ii6.a0(null, null, 2131751527, si3.k(glc.t0, j7)), null, false, false, false);
                    dj2Var3.setOnClickListener(new le(dj2Var3, (byte) 4));
                    xv9 c03 = eyb.c0(eyb.u0(i22, r83Var), 2, -1);
                    czb M3 = gzb.M(i22);
                    dj2Var3.setBackground(c03);
                    gzb.j(dj2Var3, c03, null, M3, r83Var);
                    i18.addView(dj2Var3, j3f.o(-1, -2));
                    ovb ovbVar = new ovb(context, r83Var);
                    ovbVar.setBackgroundColor(-16777216);
                    ovbVar.setFixedSize(12);
                    i18.addView(ovbVar, j3f.o(-1, -2));
                    FrameLayout frameLayout = new FrameLayout(context);
                    o61 o61Var = new o61(r83Var, context, true);
                    o61Var.i(ii6.M0(2131751472, null), false, true);
                    o61Var.setOnClickListener(new hi(dj2Var, dj2Var2, dj2Var3, zp0Var, vy0Var, (byte) 9));
                    frameLayout.addView(o61Var, j3f.d(-1, 48.0f, sv7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
                    i18.addView(frameLayout, j3f.o(-1, -2));
                    vy0Var.N = i18;
                    vy0Var.show();
                    return;
                }
                TL_phone.deleteGroupCallMessages deletegroupcallmessages = new TL_phone.deleteGroupCallMessages();
                deletegroupcallmessages.call = td8Var2.P;
                deletegroupcallmessages.messages.add(Integer.valueOf(gg6Var.a));
                ConnectionsManager.getInstance(td8Var2.O).sendRequest(deletegroupcallmessages, null);
                td8Var2.b(gg6Var.a);
                return;
            case 13:
                qg6 qg6Var2 = (qg6) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                int size = arrayList2.size();
                int i23 = 0;
                while (i23 < size) {
                    Object obj = arrayList2.get(i23);
                    i23++;
                    TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) obj;
                    sv7.f(qg6Var2.e).k(sv7.I2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.TRUE);
                }
                return;
            case 14:
                oj6 oj6Var = (oj6) this.b;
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
                bm.f3(new sz5(oj6Var, createBitmap2, gLSurfaceView, (byte) 18));
                return;
            case 15:
                oj6 oj6Var2 = (oj6) this.b;
                bk6 bk6Var = (bk6) this.c;
                oj6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                oj6Var2.i0(bk6Var.f);
                oj6Var2.y = false;
                return;
            case 16:
                ((EditText) this.b).removeTextChangedListener((b00) this.c);
                return;
            case 17:
                yl6 yl6Var = (yl6) this.b;
                Runnable runnable2 = (Runnable) this.c;
                wl6 wl6Var = yl6Var.a;
                int i24 = 0;
                while (true) {
                    zm2[] zm2VarArr = wl6Var.f;
                    if (i24 >= zm2VarArr.length) {
                        runnable2.run();
                        wl6Var.e = false;
                        return;
                    } else {
                        zm2VarArr[i24].E(0.0f);
                        i24++;
                    }
                }
            case 18:
                gm6 gm6Var = (gm6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                lo6 lo6Var = gm6Var.E;
                lo6Var.z1(false, false);
                bm.w1(gm6Var.a);
                lo6Var.D1((TLRPC.TL_auth_authorization) tLObject3, false);
                return;
            case 19:
                gm6 gm6Var2 = (gm6) this.b;
                String str5 = (String) this.c;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = gm6Var2.n.current_algo;
                boolean z2 = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow;
                byte[] c3 = z2 ? c1a.c(bm.j1(str5), (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
                em6 em6Var = new em6(gm6Var2, b3);
                if (z2) {
                    TL_account.Password password = gm6Var2.n;
                    TLRPC.TL_inputCheckPasswordSRP d3 = c1a.d(c3, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                    if (d3 == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "PASSWORD_HASH_INVALID";
                        em6Var.run(null, tL_error);
                        return;
                    } else {
                        TLRPC.TL_auth_checkPassword tL_auth_checkPassword = new TLRPC.TL_auth_checkPassword();
                        tL_auth_checkPassword.password = d3;
                        i2 = ((e) gm6Var2.E).currentAccount;
                        ConnectionsManager.getInstance(i2).sendRequest(tL_auth_checkPassword, em6Var, 10);
                        return;
                    }
                }
                return;
            case 20:
                ym6 ym6Var = (ym6) this.b;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) this.c;
                ym6Var.Q.z1(false, false);
                bm.w1(ym6Var.Q.fragmentView.findFocus());
                ym6Var.Q.D1((TLRPC.TL_auth_authorization) auth_authorization, true);
                TLRPC.FileLocation fileLocation = ym6Var.P;
                if (fileLocation != null) {
                    Utilities.f.b(new a86(ym6Var, fileLocation, (byte) 21));
                    return;
                }
                return;
            case 21:
                ym6 ym6Var2 = (ym6) this.b;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) this.c;
                i3 = ((e) ym6Var2.Q).currentAccount;
                mj7 s1 = mj7.s1(i3);
                if (fileLocation2 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(xf4.A(4));
                    sb.append("/");
                    sb.append(fileLocation2.volume_id);
                    sb.append("_");
                    s1.I2 = qs9.k(sb, fileLocation2.local_id, ".jpg");
                    s1.getFileLoader().j0(false, 16777216, s1.I2, true);
                    return;
                }
                return;
            case 22:
                zm6 zm6Var = (zm6) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                lo6 lo6Var2 = zm6Var.H;
                lo6Var2.z1(false, true);
                if (tL_error2 != null) {
                    if (tL_error2.text.equals("2FA_RECENT_CONFIRM")) {
                        lo6Var2.A1(ii6.M0(2131745710, null), ii6.M0(2131745754, "ResetAccountCancelledAlert"));
                        return;
                    } else {
                        lo6Var2.A1(ii6.M0(2131745710, null), tL_error2.text);
                        return;
                    }
                }
                if (zm6Var.r == null || zm6Var.s == null || zm6Var.w == null) {
                    lo6Var2.L1(0, true, null, true);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("phoneFormated", zm6Var.r);
                bundle.putString("phoneHash", zm6Var.s);
                bundle.putString("code", zm6Var.w);
                lo6Var2.L1(5, true, bundle, false);
                return;
            case 23:
                pn6 pn6Var = (pn6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = ii6.M0(2131752554, null);
                alertDialog$Builder.a.U = ii6.a0("CancelLinkSuccess", null, 2131752555, l4c.k(new StringBuilder("+"), pn6Var.b, wf8.g()));
                alertDialog$Builder.j(ii6.M0(2131752000, null), null);
                alertDialog$Builder.a.setOnDismissListener(new kn6(pn6Var, b4));
                alertDialog$Builder.o();
                return;
            case 24:
                ((pn6) this.b).h0 = ((TLRPC.TL_error) this.c).text;
                return;
            case 25:
                ((pn6) this.b).v0.D1((TLRPC.TL_auth_authorization) ((TLObject) this.c), false);
                return;
            case 26:
                pn6 pn6Var2 = (pn6) this.b;
                Runnable runnable3 = (Runnable) this.c;
                lm2 lm2Var = pn6Var2.f;
                int i25 = 0;
                while (true) {
                    zm2[] zm2VarArr2 = lm2Var.f;
                    if (i25 >= zm2VarArr2.length) {
                        runnable3.run();
                        lm2Var.e = false;
                        return;
                    } else {
                        zm2VarArr2[i25].E(0.0f);
                        i25++;
                    }
                }
            case 27:
                ((bi3) this.b).a((String) this.c);
                return;
            case 28:
                ko6 ko6Var = (ko6) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                lo6 lo6Var3 = ko6Var.h0;
                SharedPreferences e1 = mj7.e1();
                if (!e1.getBoolean("firstloginshow", true) && !lo6Var3.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    lo6Var3.f0++;
                    try {
                        lo6Var3.getParentActivity().requestPermissions((String[]) arrayList3.toArray(new String[0]), 7);
                        return;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        lo6Var3.G1();
                        return;
                    }
                }
                e1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(lo6Var3.getParentActivity());
                int i26 = eyb.F5;
                alertDialog$Builder2.l(R.raw.incoming_calls, 46, eyb.v0(null, i26, false), null);
                alertDialog$Builder2.m(i26, null);
                alertDialog$Builder2.j(ii6.M0(2131751730, "Continue"), null);
                String M0 = ii6.M0(2131754263, "AllowFillNumber");
                de deVar2 = alertDialog$Builder2.a;
                deVar2.U = M0;
                lo6Var3.n = lo6Var3.showDialog(deVar2, true, null);
                lo6Var3.d0 = true;
                return;
            default:
                ko6 ko6Var2 = (ko6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (ko6Var2.o()) {
                    de deVar3 = new de(3, null, ko6Var2.getContext());
                    deVar3.setOnCancelListener(new lt0(cancellationTokenSource, b2));
                    deVar3.show();
                    ko6Var2.c0 = deVar3;
                    return;
                }
                return;
        }
    }
}
