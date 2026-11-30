// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.SpannableString;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fmc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fmc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float[] fArr;
        PowerManager.WakeLock wakeLock;
        byte b = 2;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                jmc jmcVar = (jmc) this.b;
                Looper looper = (Looper) this.c;
                jmcVar.c("Quitting render thread.");
                looper.quit();
                return;
            case 1:
                jmc jmcVar2 = (jmc) this.b;
                b15 b15Var = (b15) this.c;
                gpc gpcVar = jmcVar2.s;
                fnc fncVar = jmcVar2.w;
                if (!km8.A(fncVar) || fncVar.g == null || (fArr = fncVar.k) == null) {
                    return;
                }
                double asin = Math.asin(fArr[2]);
                if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                    float[] fArr2 = fncVar.k;
                    float f = fArr2[1];
                    float f2 = fArr2[0];
                }
                float f3 = fncVar.i[0];
                float f4 = fncVar.l;
                int i = (int) (f3 / f4);
                int i2 = (int) (fncVar.j[0] / f4);
                GLES20.glBindFramebuffer(36160, fncVar.g[0]);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, fncVar.f[0], 0);
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i * i2) << 2);
                GLES20.glReadPixels(0, 0, i, i2, 6408, 5121, allocateDirect);
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                createBitmap.copyPixelsFromBuffer(allocateDirect);
                GLES20.glBindFramebuffer(36160, 0);
                hb5 hb5Var = (hb5) b15Var.b;
                if (createBitmap == null || createBitmap.getPixel(0, 0) == 0) {
                    return;
                }
                Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(createBitmap.getWidth(), createBitmap.getHeight()) / ep7.J2));
                gl.d3(new pf4(hb5Var, createBitmap, (byte) 23));
                return;
            case 2:
                enc encVar = (enc) this.b;
                encVar.V.a(new nmc(encVar, (VoIPService) this.c, b2), true);
                return;
            case 3:
                enc encVar2 = (enc) this.b;
                ValueAnimator valueAnimator = (ValueAnimator) this.c;
                wnc.T = false;
                wnc.b();
                ViewPropertyAnimator duration = encVar2.L.animate().setDuration(150L);
                t43 t43Var = t43.f;
                duration.setInterpolator(t43Var).start();
                encVar2.I.animate().alpha(1.0f).setDuration(150L).setInterpolator(t43Var).start();
                encVar2.J.animate().alpha(1.0f).setDuration(150L).setInterpolator(t43Var).start();
                encVar2.O.animate().alpha(1.0f).setDuration(150L).setInterpolator(t43Var).start();
                encVar2.Y.animate().alpha(1.0f).setDuration(150L).setInterpolator(t43Var).start();
                encVar2.j0.animate().alpha(1.0f).setDuration(150L).setInterpolator(t43Var).start();
                encVar2.h0.animate().alpha(1.0f).setDuration(350L).setInterpolator(t43Var).start();
                encVar2.i0.animate().alpha(1.0f).setDuration(350L).setInterpolator(t43Var).start();
                encVar2.M0.animate().alpha(1.0f).setDuration(350L).setInterpolator(t43Var).start();
                valueAnimator.addListener(new umc(encVar2, b));
                valueAnimator.setDuration(350L);
                valueAnimator.setInterpolator(t43Var);
                valueAnimator.start();
                return;
            case 4:
                ((VoIPService) this.b).lambda$startScreenCapture$61((TLRPC.Updates) this.c);
                return;
            case 5:
                ((VoIPService) this.b).lambda$startGroupCall$24((TL_update.TL_updateGroupCall) this.c);
                return;
            case 6:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$59((rs1) this.c);
                return;
            case 7:
                mqc mqcVar = (mqc) this.b;
                eqc eqcVar = (eqc) this.c;
                if (mqcVar.c == 0 && mqcVar.L == eqcVar && eqcVar.R) {
                    eqcVar.R = false;
                    eqcVar.f0 = -1;
                    eqcVar.invalidate();
                    return;
                }
                return;
            case 8:
                mqc mqcVar2 = (mqc) this.b;
                l7 l7Var = (l7) this.c;
                if (mqcVar2.Y == l7Var) {
                    gl.F3(l7Var);
                    return;
                }
                return;
            case 9:
                mqc mqcVar3 = (mqc) this.b;
                String str = (String) this.c;
                mqcVar3.k0 = false;
                if (mqcVar3.c == 0) {
                    eqc eqcVar2 = mqcVar3.L;
                    if (eqcVar2 != null) {
                        eqcVar2.setBusy(false);
                        return;
                    }
                    return;
                }
                if (str == null || str.trim().isEmpty()) {
                    Log.d("VoiceLive", "field: style failed");
                    eqc eqcVar3 = mqcVar3.L;
                    if (eqcVar3 != null) {
                        eqcVar3.setBusy(false);
                        return;
                    }
                    return;
                }
                mqcVar3.g0 = str.trim();
                mqcVar3.h0 = mqcVar3.b().size();
                eqc eqcVar4 = mqcVar3.L;
                if (eqcVar4 != null) {
                    eqcVar4.setRevertShown(true);
                    mqcVar3.L.setRebuildNext(true);
                }
                mqcVar3.q();
                eqc eqcVar5 = mqcVar3.L;
                if (eqcVar5 != null) {
                    eqcVar5.setRebuildNext(false);
                    mqcVar3.L.setBusy(false);
                    return;
                }
                return;
            case 10:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 11:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((zec) this.c);
                return;
            case 12:
                krc krcVar = (krc) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                qkc qkcVar = (qkc) krcVar.c;
                if (atomicBoolean.get()) {
                    new Thread(new fmc(qkcVar, atomicBoolean, (byte) 13), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 13:
                qkc qkcVar2 = (qkc) this.b;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                synchronized (qkcVar2) {
                    if (atomicBoolean2.get() && (wakeLock = (PowerManager.WakeLock) qkcVar2.c) != null) {
                        wakeLock.release();
                    }
                }
                return;
            case 14:
                zec zecVar = (zec) this.b;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                zecVar.a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 15:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(sc6.M0(2131748525, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new cc6(gl.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 16:
                ((ah5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 17:
                um7[] um7VarArr = (um7[]) this.b;
                um7VarArr[0].setOnDismissListener(new gn8((TLRPC.User) this.c, (byte) 16));
                um7VarArr[0].dismiss();
                return;
            case 18:
                ((fx0) this.b).a((Canvas) this.c);
                return;
            case 19:
                ((xtc) this.b).e((Canvas) this.c);
                return;
            case 20:
                ((xtc) this.b).f((Canvas) this.c);
                return;
            case 21:
                ((ViewGroup) this.c).removeView(((iuc) this.b).h);
                return;
            case 22:
                kuc kucVar = (kuc) this.b;
                muc mucVar = (muc) this.c;
                kucVar.getClass();
                try {
                    EGLDisplay eGLDisplay = kucVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = kucVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, kucVar.j);
                        EGLSurface eGLSurface2 = mucVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(kucVar.i, eGLSurface2);
                        }
                        mucVar.h = EGL14.EGL_NO_SURFACE;
                        if (kucVar.f.length == 0) {
                            kucVar.b();
                        }
                    }
                    return;
                } finally {
                    mucVar.b.release();
                }
            case 23:
                ((gfc) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 24:
                tvc tvcVar = (tvc) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (tvcVar.b1 || userFull == null) {
                    return;
                }
                tvcVar.D1 = SystemClock.elapsedRealtime();
                TL_wallet.card cardVar = userFull.wallet_card;
                if (cardVar == null) {
                    cardVar = new TL_wallet.card();
                }
                tvcVar.d(cardVar);
                return;
            case 25:
                wvc wvcVar = (wvc) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof otc) {
                    wvcVar.getClass();
                    if (e31.a(eVar)) {
                        e31.b0(eVar).I(R.raw.contact_check, sc6.M0(2131742731, null), sc6.M0(2131742730, null)).j();
                    }
                }
                wvcVar.finishFragment();
                return;
            case 26:
                cwc cwcVar = (cwc) this.b;
                h45 h45Var = (h45) this.c;
                cwcVar.getClass();
                h45Var.C();
                cwcVar.a.g3.O(true);
                return;
            case 27:
                cwc cwcVar2 = (cwc) this.b;
                c cVar = (c) this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cwcVar2.getResourceProvider(), cwcVar2.getParentActivity());
                alertDialog$Builder.a.S = sc6.M0(2131742774, null);
                alertDialog$Builder.a.U = sc6.M0(2131742776, null);
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                alertDialog$Builder.j(sc6.M0(2131742779, null), new kz9(cwcVar2, cVar, (byte) 26));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 28:
                hd[] hdVarArr = (hd[]) this.b;
                Runnable runnable = (Runnable) this.c;
                hdVarArr[0].dismiss();
                runnable.run();
                return;
            default:
                ((ViewGroup) this.c).removeView(((lxc) this.b).h);
                return;
        }
    }
}
