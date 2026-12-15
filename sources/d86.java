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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d86(Object obj, Object obj2, byte b) {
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
        sg6 sg6Var;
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
                eb6 eb6Var = (eb6) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = eb6Var.Z1;
                gg9 gg9Var = eb6Var.j1;
                if (tLObject != null) {
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_messages_chats) tLObject).chats);
                    eb6Var.z2 = false;
                    eb6Var.A2.b(eb6Var.e2 + 4);
                    int i4 = 0;
                    while (true) {
                        if (i4 >= gg9Var.getChildCount()) {
                            i = 0;
                        } else if (gg9Var.getChildAt(i4) instanceof cb6) {
                            i = gg9Var.getChildAt(i4).getTop();
                        } else {
                            i4++;
                        }
                    }
                    eb6Var.s1();
                    if (eb6Var.c2 >= 0 && i != 0) {
                        ((qb6) gg9Var.getLayoutManager()).g1(eb6Var.c2 + 1, i);
                    }
                }
                int max = Math.max(arrayList.size(), eb6Var.D2.e);
                eb6Var.o2.j(max, false);
                eb6Var.o2.setBagePosition(max / eb6Var.D2.f);
                bb6 bb6Var = eb6Var.o2;
                bb6Var.I = true;
                bb6Var.requestLayout();
                return;
            case 3:
                ((eb6) this.b).T0((fh6) this.c, true);
                return;
            case 4:
                xc6 xc6Var = (xc6) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                xc6Var.c();
                if (tLObject2 != null) {
                    xc6Var.a.k0((TL_account.Password) tLObject2);
                    return;
                }
                return;
            case 5:
                xc6 xc6Var2 = (xc6) this.b;
                if (((o95) this.c).f()) {
                    zu2.u(null, 2131742484, xc6.d(), R.raw.error, 36);
                    return;
                } else {
                    xc6Var2.v(new n5d(false), false);
                    return;
                }
            case 6:
                ((FiltersSetupActivity) this.c).d0(((xc6) this.b).a.N());
                return;
            case 7:
                dd6 dd6Var = (dd6) this.b;
                if (dd6Var.Q0 == ((jd6) this.c)) {
                    dd6Var.performLongClick();
                    dd6Var.Q0 = null;
                    dd6Var.O0.e(true);
                    return;
                }
                return;
            case 8:
                ((fd6) this.b).m((qh6) this.c, false);
                return;
            case 9:
                nf6 nf6Var = (nf6) this.b;
                lp3 lp3Var = (lp3) this.c;
                nf6Var.getClass();
                DictationAsr.d0();
                SparseArray sparseArray = new SparseArray();
                int i5 = 0;
                while (nf6Var.d) {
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
                                            mf6 mf6Var = (mf6) sparseArray.get(i6);
                                            if (mf6Var == null) {
                                                mf6Var = new mf6(nf6Var, i6);
                                                long j2 = nf6Var.f;
                                                bArr = readIncomingAudio;
                                                nf6Var.f = j2 + 1;
                                                mf6Var.f = j2;
                                                if (i6 == 0 && nf6Var.c) {
                                                    ExecutorService executorService = DictationLid.a;
                                                    mf6Var.k = oj7.e1().getString("tinylid_lang", null);
                                                }
                                                sparseArray.put(i6, mf6Var);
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
                                                mf6Var.e = currentTimeMillis;
                                            }
                                            if (mf6Var.d == null) {
                                                if (z && i5 < 4) {
                                                    String str4 = mf6Var.k;
                                                    lp3 p0 = str4 != null ? DictationAsr.p0(str4, lp3Var, false) : null;
                                                    if (p0 == null || !DictationAsr.I((jp3) p0.b)) {
                                                        p0 = lp3Var;
                                                    }
                                                    pp3 c2 = pp3.c(p0, mf6Var);
                                                    mf6Var.d = c2;
                                                    if (c2 != null) {
                                                        i5++;
                                                        mf6Var.h = 0;
                                                        mf6Var.g = 0;
                                                        mf6Var.e();
                                                        mf6Var.c(0, mf6Var.c, mf6Var.b);
                                                        pp3 pp3Var = mf6Var.d;
                                                        byte[] bArr3 = mf6Var.b;
                                                        int i11 = mf6Var.c;
                                                        long j3 = pp3Var.c;
                                                        if (j3 != 0) {
                                                            j = 0;
                                                            nativeSessionPush2 = DictationAsr.nativeSessionPush(j3, bArr3, 0, i11);
                                                            pp3Var.b(nativeSessionPush2);
                                                        } else {
                                                            j = 0;
                                                        }
                                                        mf6Var.c = 0;
                                                        if (mf6Var.d == null) {
                                                            bArr2 = bArr;
                                                            mf6Var.d(position, i7, bArr2);
                                                            readIncomingAudio = bArr2;
                                                        }
                                                    }
                                                }
                                                j = 0;
                                                if (mf6Var.d == null) {
                                                }
                                            } else {
                                                j = 0;
                                            }
                                            bArr2 = bArr;
                                            mf6Var.c(position, i7, bArr2);
                                            pp3 pp3Var2 = mf6Var.d;
                                            long j4 = pp3Var2.c;
                                            if (j4 != j) {
                                                nativeSessionPush = DictationAsr.nativeSessionPush(j4, bArr2, position, i7);
                                                pp3Var2.b(nativeSessionPush);
                                            }
                                            mf6Var.a();
                                            readIncomingAudio = bArr2;
                                        }
                                    }
                                }
                            }
                        }
                        while (true) {
                            Runnable runnable = (Runnable) nf6Var.b.poll();
                            if (runnable != null) {
                                runnable.run();
                            } else {
                                for (int i12 = 0; i12 < sparseArray.size(); i12++) {
                                    mf6 mf6Var2 = (mf6) sparseArray.valueAt(i12);
                                    long j5 = currentTimeMillis - mf6Var2.e;
                                    pp3 pp3Var3 = mf6Var2.d;
                                    if (pp3Var3 != null) {
                                        if (j5 > 6000) {
                                            pp3Var3.a();
                                            mf6Var2.d = null;
                                            i5--;
                                            mf6Var2.b();
                                            mf6Var2.e();
                                        } else if (j5 > 1600 && mf6Var2.i && !mf6Var2.j.isEmpty()) {
                                            mf6Var2.b();
                                            mf6Var2.g = mf6Var2.h;
                                        }
                                    }
                                }
                                Thread.sleep(60L);
                            }
                        }
                    } catch (InterruptedException unused) {
                        for (int i13 = 0; i13 < sparseArray.size(); i13++) {
                            mf6 mf6Var3 = (mf6) sparseArray.valueAt(i13);
                            pp3 pp3Var4 = mf6Var3.d;
                            if (pp3Var4 != null) {
                                pp3Var4.a();
                                mf6Var3.d = null;
                            }
                            mf6Var3.b();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            cg4.e("Dictation: live captions", th);
                            for (int i14 = 0; i14 < sparseArray.size(); i14++) {
                                mf6 mf6Var4 = (mf6) sparseArray.valueAt(i14);
                                pp3 pp3Var5 = mf6Var4.d;
                                if (pp3Var5 != null) {
                                    pp3Var5.a();
                                    mf6Var4.d = null;
                                }
                                mf6Var4.b();
                            }
                            return;
                        } catch (Throwable th2) {
                            for (int i15 = 0; i15 < sparseArray.size(); i15++) {
                                mf6 mf6Var5 = (mf6) sparseArray.valueAt(i15);
                                pp3 pp3Var6 = mf6Var5.d;
                                if (pp3Var6 != null) {
                                    pp3Var6.a();
                                    mf6Var5.d = null;
                                }
                                mf6Var5.b();
                            }
                            throw th2;
                        }
                    }
                }
                for (int i16 = 0; i16 < sparseArray.size(); i16++) {
                    mf6 mf6Var6 = (mf6) sparseArray.valueAt(i16);
                    pp3 pp3Var7 = mf6Var6.d;
                    if (pp3Var7 != null) {
                        pp3Var7.a();
                        mf6Var6.d = null;
                    }
                    mf6Var6.b();
                }
                return;
            case 10:
                ((smb) this.b).L(ProfileActivity.b3(((ig6) this.c).c));
                return;
            case 11:
                vd8 vd8Var = (vd8) this.b;
                bm.g(((dg6) this.c).w);
                if (bm.F3()) {
                    Toast.makeText(vd8Var.getContext(), ki6.M0(2131743750, null), 0).show();
                    return;
                }
                return;
            case 12:
                vd8 vd8Var2 = (vd8) this.b;
                ig6 ig6Var = (ig6) this.c;
                long j6 = ig6Var.c;
                hf8 hf8Var = vd8Var2.j0;
                if (j6 != ilc.h(hf8Var.d2).e() && ((sg6Var = vd8Var2.i0.B0) == null || j6 != si3.n(sg6Var.l()))) {
                    if (hf8Var.o3 != null) {
                        for (int i17 = 0; i17 < hf8Var.o3.peers.size(); i17++) {
                            if (j6 != si3.n(hf8Var.o3.peers.get(i17).peer)) {
                            }
                        }
                    }
                    Context context = vd8Var2.getContext();
                    long j7 = ig6Var.c;
                    zp0 zp0Var = new zp0(vd8Var2, ig6Var, b);
                    r83 r83Var = new r83(b3);
                    vy0 vy0Var = new vy0(1, (cyb) r83Var, context, false);
                    vy0Var.G();
                    LinearLayout i18 = ss9.i(context, 1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 20.0f);
                    izb.X(textView, gyb.d5, r83Var);
                    textView.setTypeface(bm.o());
                    textView.setText(ki6.M0(2131751455, null));
                    i18.addView(textView, l3f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
                    yl5 yl5Var = new yl5(context, r83Var);
                    yl5Var.setText(ki6.M0(2131751552, null));
                    i18.addView(yl5Var, l3f.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                    dj2 dj2Var = new dj2(context, 4, 21, true, r83Var);
                    yi2 checkBoxRound = dj2Var.getCheckBoxRound();
                    int i19 = gyb.P6;
                    int i20 = gyb.a7;
                    int i21 = gyb.e7;
                    checkBoxRound.b(i19, i20, i21);
                    dj2Var.e(ki6.M0(2131751461, null), null, false, true, false);
                    dj2Var.setOnClickListener(new le(dj2Var, b3));
                    int i22 = gyb.c6;
                    zv9 c0 = gyb.c0(gyb.u0(i22, r83Var), 2, -1);
                    ezb M = izb.M(i22);
                    dj2Var.setBackground(c0);
                    izb.j(dj2Var, c0, null, M, r83Var);
                    i18.addView(dj2Var, l3f.o(-1, -2));
                    dj2 dj2Var2 = new dj2(context, 4, 21, true, r83Var);
                    dj2Var2.getCheckBoxRound().b(i19, i20, i21);
                    dj2Var2.e(ki6.a0(null, null, 2131751546, si3.k(ilc.t0, j7)), null, false, true, false);
                    dj2Var2.setOnClickListener(new le(dj2Var2, (byte) 3));
                    zv9 c02 = gyb.c0(gyb.u0(i22, r83Var), 2, -1);
                    ezb M2 = izb.M(i22);
                    dj2Var2.setBackground(c02);
                    izb.j(dj2Var2, c02, null, M2, r83Var);
                    i18.addView(dj2Var2, l3f.o(-1, -2));
                    dj2 dj2Var3 = new dj2(context, 4, 21, true, r83Var);
                    dj2Var3.getCheckBoxRound().b(i19, i20, i21);
                    dj2Var3.e(ki6.a0(null, null, 2131751527, si3.k(ilc.t0, j7)), null, false, false, false);
                    dj2Var3.setOnClickListener(new le(dj2Var3, (byte) 4));
                    zv9 c03 = gyb.c0(gyb.u0(i22, r83Var), 2, -1);
                    ezb M3 = izb.M(i22);
                    dj2Var3.setBackground(c03);
                    izb.j(dj2Var3, c03, null, M3, r83Var);
                    i18.addView(dj2Var3, l3f.o(-1, -2));
                    qvb qvbVar = new qvb(context, r83Var);
                    qvbVar.setBackgroundColor(-16777216);
                    qvbVar.setFixedSize(12);
                    i18.addView(qvbVar, l3f.o(-1, -2));
                    FrameLayout frameLayout = new FrameLayout(context);
                    o61 o61Var = new o61(r83Var, context, true);
                    o61Var.i(ki6.M0(2131751472, null), false, true);
                    o61Var.setOnClickListener(new hi(dj2Var, dj2Var2, dj2Var3, zp0Var, vy0Var, (byte) 9));
                    frameLayout.addView(o61Var, l3f.d(-1, 48.0f, uv7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
                    i18.addView(frameLayout, l3f.o(-1, -2));
                    vy0Var.N = i18;
                    vy0Var.show();
                    return;
                }
                TL_phone.deleteGroupCallMessages deletegroupcallmessages = new TL_phone.deleteGroupCallMessages();
                deletegroupcallmessages.call = vd8Var2.P;
                deletegroupcallmessages.messages.add(Integer.valueOf(ig6Var.a));
                ConnectionsManager.getInstance(vd8Var2.O).sendRequest(deletegroupcallmessages, null);
                vd8Var2.b(ig6Var.a);
                return;
            case 13:
                sg6 sg6Var2 = (sg6) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                int size = arrayList2.size();
                int i23 = 0;
                while (i23 < size) {
                    Object obj = arrayList2.get(i23);
                    i23++;
                    TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) obj;
                    uv7.f(sg6Var2.e).k(uv7.I2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.TRUE);
                }
                return;
            case 14:
                qj6 qj6Var = (qj6) this.b;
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
                bm.f3(new uz5(qj6Var, createBitmap2, gLSurfaceView, (byte) 18));
                return;
            case 15:
                qj6 qj6Var2 = (qj6) this.b;
                dk6 dk6Var = (dk6) this.c;
                qj6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                qj6Var2.i0(dk6Var.f);
                qj6Var2.y = false;
                return;
            case 16:
                ((EditText) this.b).removeTextChangedListener((b00) this.c);
                return;
            case 17:
                am6 am6Var = (am6) this.b;
                Runnable runnable2 = (Runnable) this.c;
                yl6 yl6Var = am6Var.a;
                int i24 = 0;
                while (true) {
                    zm2[] zm2VarArr = yl6Var.f;
                    if (i24 >= zm2VarArr.length) {
                        runnable2.run();
                        yl6Var.e = false;
                        return;
                    } else {
                        zm2VarArr[i24].E(0.0f);
                        i24++;
                    }
                }
            case 18:
                im6 im6Var = (im6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                no6 no6Var = im6Var.E;
                no6Var.z1(false, false);
                bm.w1(im6Var.a);
                no6Var.D1((TLRPC.TL_auth_authorization) tLObject3, false);
                return;
            case 19:
                im6 im6Var2 = (im6) this.b;
                String str5 = (String) this.c;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = im6Var2.n.current_algo;
                boolean z2 = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow;
                byte[] c3 = z2 ? e1a.c(bm.j1(str5), (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
                gm6 gm6Var = new gm6(im6Var2, b3);
                if (z2) {
                    TL_account.Password password = im6Var2.n;
                    TLRPC.TL_inputCheckPasswordSRP d3 = e1a.d(c3, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                    if (d3 == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "PASSWORD_HASH_INVALID";
                        gm6Var.run(null, tL_error);
                        return;
                    } else {
                        TLRPC.TL_auth_checkPassword tL_auth_checkPassword = new TLRPC.TL_auth_checkPassword();
                        tL_auth_checkPassword.password = d3;
                        i2 = ((e) im6Var2.E).currentAccount;
                        ConnectionsManager.getInstance(i2).sendRequest(tL_auth_checkPassword, gm6Var, 10);
                        return;
                    }
                }
                return;
            case 20:
                an6 an6Var = (an6) this.b;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) this.c;
                an6Var.Q.z1(false, false);
                bm.w1(an6Var.Q.fragmentView.findFocus());
                an6Var.Q.D1((TLRPC.TL_auth_authorization) auth_authorization, true);
                TLRPC.FileLocation fileLocation = an6Var.P;
                if (fileLocation != null) {
                    Utilities.f.b(new d86(an6Var, fileLocation, (byte) 21));
                    return;
                }
                return;
            case 21:
                an6 an6Var2 = (an6) this.b;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) this.c;
                i3 = ((e) an6Var2.Q).currentAccount;
                oj7 s1 = oj7.s1(i3);
                if (fileLocation2 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(xf4.A(4));
                    sb.append("/");
                    sb.append(fileLocation2.volume_id);
                    sb.append("_");
                    s1.I2 = ss9.k(sb, fileLocation2.local_id, ".jpg");
                    s1.getFileLoader().j0(false, 16777216, s1.I2, true);
                    return;
                }
                return;
            case 22:
                bn6 bn6Var = (bn6) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                no6 no6Var2 = bn6Var.H;
                no6Var2.z1(false, true);
                if (tL_error2 != null) {
                    if (tL_error2.text.equals("2FA_RECENT_CONFIRM")) {
                        no6Var2.A1(ki6.M0(2131745710, null), ki6.M0(2131745754, "ResetAccountCancelledAlert"));
                        return;
                    } else {
                        no6Var2.A1(ki6.M0(2131745710, null), tL_error2.text);
                        return;
                    }
                }
                if (bn6Var.r == null || bn6Var.s == null || bn6Var.w == null) {
                    no6Var2.L1(0, true, null, true);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("phoneFormated", bn6Var.r);
                bundle.putString("phoneHash", bn6Var.s);
                bundle.putString("code", bn6Var.w);
                no6Var2.L1(5, true, bundle, false);
                return;
            case 23:
                rn6 rn6Var = (rn6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = ki6.M0(2131752554, null);
                alertDialog$Builder.a.U = ki6.a0("CancelLinkSuccess", null, 2131752555, n4c.k(new StringBuilder("+"), rn6Var.b, yf8.g()));
                alertDialog$Builder.j(ki6.M0(2131752000, null), null);
                alertDialog$Builder.a.setOnDismissListener(new mn6(rn6Var, b4));
                alertDialog$Builder.o();
                return;
            case 24:
                ((rn6) this.b).h0 = ((TLRPC.TL_error) this.c).text;
                return;
            case 25:
                ((rn6) this.b).v0.D1((TLRPC.TL_auth_authorization) ((TLObject) this.c), false);
                return;
            case 26:
                rn6 rn6Var2 = (rn6) this.b;
                Runnable runnable3 = (Runnable) this.c;
                lm2 lm2Var = rn6Var2.f;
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
                mo6 mo6Var = (mo6) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                no6 no6Var3 = mo6Var.h0;
                SharedPreferences e1 = oj7.e1();
                if (!e1.getBoolean("firstloginshow", true) && !no6Var3.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    no6Var3.f0++;
                    try {
                        no6Var3.getParentActivity().requestPermissions((String[]) arrayList3.toArray(new String[0]), 7);
                        return;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        no6Var3.G1();
                        return;
                    }
                }
                e1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(no6Var3.getParentActivity());
                int i26 = gyb.F5;
                alertDialog$Builder2.l(R.raw.incoming_calls, 46, gyb.v0(null, i26, false), null);
                alertDialog$Builder2.m(i26, null);
                alertDialog$Builder2.j(ki6.M0(2131751730, "Continue"), null);
                String M0 = ki6.M0(2131754263, "AllowFillNumber");
                de deVar2 = alertDialog$Builder2.a;
                deVar2.U = M0;
                no6Var3.n = no6Var3.showDialog(deVar2, true, null);
                no6Var3.d0 = true;
                return;
            default:
                mo6 mo6Var2 = (mo6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (mo6Var2.o()) {
                    de deVar3 = new de(3, null, mo6Var2.getContext());
                    deVar3.setOnCancelListener(new lt0(cancellationTokenSource, b2));
                    deVar3.show();
                    mo6Var2.c0 = deVar3;
                    return;
                }
                return;
        }
    }
}
