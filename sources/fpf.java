// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.SystemClock;
import android.os.Trace;
import android.transition.TransitionManager;
import android.view.Surface;
import android.view.View;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPPendingCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.VoIPFeedbackActivity;
import org.telegram.ui.VoIPPermissionActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.WallpapersListActivity;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fpf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fpf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        SharedPreferences sharedPreferences = (SharedPreferences) this.b;
        try {
            File h = a.h();
            String[] list = h.list();
            if (list != null) {
                for (String str : list) {
                    if (h4g.a.matcher(str).matches()) {
                        new File(h, str).delete();
                    }
                }
            }
            File file = new File(h, "rasterized/wallpaper");
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    file2.delete();
                }
            }
            file.delete();
            sharedPreferences.edit().putInt("wallpaperFilesCleanup", 1).apply();
        } catch (Throwable th) {
            xc4.g(th, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x00ff, code lost:
    
        if ((r9 - r1.p) < (r12 ? 16 : 33)) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0318 A[Catch: all -> 0x0331, TRY_LEAVE, TryCatch #0 {all -> 0x0331, blocks: (B:95:0x0311, B:97:0x0318), top: B:94:0x0311 }] */
    /* JADX WARN: Type inference failed for: r7v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v29 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        float f;
        View e;
        boolean z;
        p0g p0gVar;
        EditTextBoldCursor editTextBoldCursor;
        p0g p0gVar2 = null;
        boolean z2 = true;
        r7 = true;
        r7 = true;
        boolean z3 = true;
        ?? r7 = 1;
        z2 = true;
        boolean z4 = true;
        switch (this.a) {
            case 0:
                jpf jpfVar = (jpf) this.b;
                hze hzeVar = jpfVar.O;
                if (jpfVar.r) {
                    int l = jpfVar.l(jpfVar.x);
                    if (l == -1) {
                        return;
                    }
                    float f2 = jpfVar.s;
                    float f3 = jpfVar.H;
                    if (f2 != f3) {
                        jpfVar.s = f3;
                        ipf ipfVar = jpfVar.U;
                        if (ipfVar != null) {
                            ((vz0) ipfVar).m(f3);
                        }
                    }
                    jpfVar.r = false;
                    ipf ipfVar2 = jpfVar.U;
                    if (ipfVar2 != null) {
                        ((vz0) ipfVar2).c(l);
                    }
                    if (l == 0) {
                        jpfVar.h = true;
                        jpfVar.w = jpfVar.y - jpfVar.h(jpfVar.d);
                    } else {
                        jpfVar.n = true;
                        jpfVar.w = jpfVar.y - jpfVar.h(jpfVar.e);
                    }
                }
                if (jpfVar.h) {
                    f = jpfVar.d;
                } else if (!jpfVar.n) {
                    return;
                } else {
                    f = jpfVar.e;
                }
                jpfVar.P.c();
                hzeVar.g(f, Math.round(Utilities.i(jpfVar.a / 2500.0f, 12.0f, 2.0f)));
                hzeVar.f(jpfVar.y, jpf.j(), jpfVar.k());
                hzeVar.d(jpfVar.e(), false);
                jpfVar.m();
                return;
            case 1:
                ((esf) this.b).c();
                return;
            case 2:
                ((VoIPFeedbackActivity) this.b).finish();
                return;
            case 3:
                ((dtf) this.b).a.y();
                return;
            case 4:
                ((etf) this.b).a.y();
                return;
            case 5:
                ktf ktfVar = ((ctf) this.b).b;
                ktfVar.O0.e();
                buf.d().getClass();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().swapSinks();
                }
                ktfVar.c0.setCornerRadius(-1.0f);
                ktfVar.g0.d.e();
                ktfVar.h0.d.e();
                ktfVar.f0.e();
                ktfVar.b();
                ktfVar.x0.d();
                buf.W = false;
                ktfVar.H0 = false;
                ktf.p1 = null;
                cuf.c();
                return;
            case 6:
                cla claVar = (cla) this.b;
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    if (!((ktf) claVar.b).q0 || VoIPService.getSharedInstance() == null) {
                        return;
                    }
                    VoIPService.getSharedInstance().requestVideoCall(false);
                    return;
                }
                return;
            case 7:
                xtf xtfVar = (xtf) this.b;
                xtfVar.e = false;
                HashMap hashMap = xtfVar.a;
                ArrayList arrayList = xtfVar.c;
                ArrayList arrayList2 = xtfVar.b;
                if (arrayList2.isEmpty() && arrayList.isEmpty()) {
                    return;
                }
                if (xtfVar.getParent() != null) {
                    TransitionManager.beginDelayedTransition(xtfVar, xtfVar.d);
                }
                int i = 0;
                while (i < arrayList2.size()) {
                    wtf wtfVar = (wtf) arrayList2.get(i);
                    int i2 = 0;
                    while (true) {
                        if (i2 < arrayList.size()) {
                            if (wtfVar.a.equals(((wtf) arrayList.get(i2)).a)) {
                                arrayList2.remove(i);
                                arrayList.remove(i2);
                                i--;
                            } else {
                                i2++;
                            }
                        }
                    }
                    i++;
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    xtfVar.addView((View) arrayList2.get(i3), f2i.t(-2, -2, 1, 4, 0, 0, 4));
                }
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    xtfVar.removeView((View) arrayList.get(i4));
                }
                hashMap.clear();
                for (int i5 = 0; i5 < xtfVar.getChildCount(); i5++) {
                    wtf wtfVar2 = (wtf) xtfVar.getChildAt(i5);
                    hashMap.put(wtfVar2.a, wtfVar2);
                }
                arrayList2.clear();
                arrayList.clear();
                xtfVar.e = true;
                pm.i3(new fpf(xtfVar, (byte) 7), 700L);
                Runnable runnable = xtfVar.h;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 8:
                ((VoIPPendingCall) this.b).lambda$new$1();
                return;
            case 9:
                ((VoIPPermissionActivity) this.b).finish();
                return;
            case 10:
                jr9 jr9Var = (jr9) this.b;
                jr9Var.a.clear();
                SurfaceTextureHelper surfaceTextureHelper = jr9Var.b;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    jr9Var.b.dispose();
                    jr9Var.b = null;
                }
                Surface surface = jr9Var.c;
                if (surface != null) {
                    surface.release();
                    jr9Var.c = null;
                    return;
                }
                return;
            case 11:
                VoIPService.lambda$updateBluetoothHeadsetState$110((VoipAudioManager) this.b);
                return;
            case 12:
                TextView[] textViewArr = ((cvf) this.b).a;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 13:
                TextView[] textViewArr2 = ((cvf) ((m02) this.b).e).a;
                TextView textView2 = textViewArr2[0];
                textViewArr2[0] = textViewArr2[1];
                textViewArr2[1] = textView2;
                return;
            case 14:
                gvf gvfVar = (gvf) this.b;
                if (gvfVar.getVisibility() == 0) {
                    gvfVar.a();
                    return;
                }
                return;
            case 15:
                pvf pvfVar = (pvf) this.b;
                pvfVar.e = Bitmap.createBitmap(pvfVar.getMeasuredWidth(), pvfVar.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(pvfVar.e).drawText(pvfVar.d, pvfVar.getMeasuredWidth() / 2, (int) ((pvfVar.getMeasuredHeight() / 2) - ((pvfVar.a.ascent() + pvfVar.a.descent()) / 2.0f)), pvfVar.a);
                pvfVar.postInvalidate();
                return;
            case 16:
                wwf wwfVar = (wwf) this.b;
                if (wwfVar.v0) {
                    return;
                }
                wwfVar.setVisibility(8);
                wwfVar.s();
                wwf wwfVar2 = wwfVar.a.h;
                if (wwfVar2 != null) {
                    pm.F2(wwfVar2);
                    xc4.b("VoiceLive: overlay removed");
                    return;
                }
                return;
            case 17:
                ((bzf) this.b).a();
                return;
            case 18:
                nzf nzfVar = (nzf) this.b;
                za zaVar = nzfVar.c;
                if (zaVar == null || zaVar.getScrollState() != 0) {
                    return;
                }
                ogf z0 = nzfVar.j.z0();
                if ((z0 == null || z0.getScrollState() == 0) && (e = nzfVar.e(nzfVar.c.i3)) != null) {
                    h66 h66Var = nzfVar.c.i3;
                    h66Var.getClass();
                    int i6 = new int[]{0, k89.y(e) - h66Var.E()}[1];
                    if (i6 != 0) {
                        nzfVar.c.C0(0, i6, null);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                bd bdVar = (bd) this.b;
                i09 i09Var = (i09) bdVar.b;
                h09 h09Var = (h09) bdVar.c;
                if (h09Var != null) {
                    i09Var.a(h09Var);
                    i09Var.D = 0.0f;
                    bdVar.c = null;
                    bdVar.invalidate();
                    return;
                }
                return;
            case 20:
                o0g o0gVar = (o0g) this.b;
                q0g[] q0gVarArr = o0gVar.f;
                try {
                    try {
                    } catch (RuntimeException e2) {
                        e = e2;
                        z = false;
                        z2 = true;
                    }
                    if (q0gVarArr.length != 0) {
                        if (o0gVar.m == null) {
                            try {
                                o0gVar.a();
                            } catch (RuntimeException e3) {
                                e = e3;
                                z = false;
                                try {
                                    xc4.g(e, z2);
                                    for (q0g q0gVar : q0gVarArr) {
                                        q0gVar.a.post(new fpf(q0gVar, (byte) 21));
                                    }
                                    o0gVar.g.set(false);
                                    if (!z) {
                                        return;
                                    }
                                    Trace.endSection();
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    z4 = z;
                                    o0gVar.g.set(false);
                                    if (z4) {
                                        Trace.endSection();
                                    }
                                    throw th;
                                }
                            }
                        }
                        long uptimeMillis = SystemClock.uptimeMillis();
                        int length = q0gVarArr.length;
                        int i7 = 0;
                        boolean z5 = false;
                        boolean z6 = false;
                        while (i7 < length) {
                            q0g q0gVar2 = q0gVarArr[i7];
                            p0g p0gVar3 = q0gVar2.e;
                            if (q0gVar2.c && p0gVar3 != null) {
                                boolean z7 = p0gVar3.c;
                                z6 |= z7;
                                if (!z7) {
                                    p0gVar2 = p0gVar3;
                                }
                            }
                            i7++;
                            z5 |= (!q0gVar2.c || q0gVar2.d || p0gVar3 == null) ? false : true;
                        }
                        if (!z5) {
                            break;
                        }
                        Trace.beginSection(z6 ? "WalletTextures.dragBatch" : "WalletTextures.idleBatch");
                        try {
                            float min = o0gVar.p == 0 ? 0.0f : Math.min(0.1f, (uptimeMillis - r3) / 1000.0f);
                            o0gVar.p = uptimeMillis;
                            EGLDisplay eGLDisplay = o0gVar.i;
                            EGLSurface eGLSurface = o0gVar.k;
                            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, o0gVar.j);
                            if (p0gVar2 != null) {
                                try {
                                    long j = o0gVar.q;
                                    if (j == 0 || uptimeMillis - j >= 33) {
                                        bm3 bm3Var = o0gVar.m;
                                        int i8 = o0gVar.c;
                                        bm3Var.c(i8, i8, p0gVar2.a, p0gVar2.b, 0.0f, j == 0 ? 0.0f : (uptimeMillis - j) / 1000.0f, 1.0f, 0.0f, true);
                                        o0gVar.q = uptimeMillis;
                                        o0gVar.r++;
                                    }
                                } catch (RuntimeException e4) {
                                    e = e4;
                                    z = true;
                                    xc4.g(e, z2);
                                    while (r3 < r0) {
                                    }
                                    o0gVar.g.set(false);
                                    if (!z) {
                                    }
                                    Trace.endSection();
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    o0gVar.g.set(false);
                                    if (z4) {
                                    }
                                    throw th;
                                }
                            }
                            int length2 = q0gVarArr.length;
                            int i9 = 0;
                            boolean z8 = false;
                            boolean z9 = false;
                            while (i9 < length2) {
                                q0g q0gVar3 = q0gVarArr[i9];
                                if (q0gVar3.c && ((p0gVar = q0gVar3.e) != null || !q0gVar3.i)) {
                                    EGLSurface eGLSurface2 = q0gVar3.h;
                                    if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                        eGLSurface2 = EGL14.eglCreateWindowSurface(o0gVar.i, o0gVar.l, q0gVar3.b, new int[]{12344}, 0);
                                        q0gVar3.h = eGLSurface2;
                                        if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                            if (q0gVar3.c) {
                                                throw new IllegalStateException("Wallet EGL window failed");
                                            }
                                        }
                                    }
                                    if (EGL14.eglMakeCurrent(o0gVar.i, eGLSurface2, eGLSurface2, o0gVar.j)) {
                                        EGL14.eglSwapInterval(o0gVar.i, 0);
                                        if (EGL14.eglQuerySurface(o0gVar.i, q0gVar3.h, 12375, o0gVar.h, 0) && EGL14.eglQuerySurface(o0gVar.i, q0gVar3.h, 12374, o0gVar.h, r7)) {
                                            int i10 = q0gVar3.f;
                                            int[] iArr = o0gVar.h;
                                            int i11 = iArr[0];
                                            boolean z10 = (i10 == i11 && q0gVar3.g == iArr[r7]) ? false : r7;
                                            q0gVar3.f = i11;
                                            q0gVar3.g = iArr[r7];
                                            if (p0gVar == null) {
                                                if (q0gVar3.i) {
                                                    continue;
                                                } else {
                                                    GLES20.glBindFramebuffer(36160, 0);
                                                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                                    GLES20.glClear(TLObject.FLAG_14);
                                                    if (!EGL14.eglSwapBuffers(o0gVar.i, q0gVar3.h) && q0gVar3.c) {
                                                        throw new IllegalStateException("Wallet EGL swap failed");
                                                    }
                                                    q0gVar3.i = r7;
                                                }
                                            } else if (z10 || p0gVar.c || q0gVar3.j || q0gVar3.i || q0gVar3.k != o0gVar.r || q0gVar3.l != 1.0f) {
                                                bm3 bm3Var2 = o0gVar.m;
                                                z8 = z8;
                                                if (p0gVar.c) {
                                                    if (p0gVar.d) {
                                                        bm3 bm3Var3 = o0gVar.n;
                                                        bm3Var3.c(378, 378, p0gVar.a, p0gVar.b, 0.0f, z8 ? 0.0f : min, 1.0f, 0.0f, true);
                                                        z8 = r7;
                                                        bm3Var2 = bm3Var3;
                                                    } else {
                                                        bm3Var2 = o0gVar.o;
                                                        if (bm3Var2 == null) {
                                                            bm3Var2 = new bm3(o0gVar.a, 2);
                                                            bm3Var2.C = o0gVar.d;
                                                            o0gVar.o = bm3Var2;
                                                        }
                                                        int i12 = o0gVar.c;
                                                        bm3Var2.c(i12, i12, p0gVar.a, p0gVar.b, 0.0f, z9 ? 0.0f : min, 1.0f, 0.0f, true);
                                                        z9 = true;
                                                        z8 = z8;
                                                    }
                                                }
                                                bm3Var2.d(1.0f, 0.0f, q0gVar3.f, q0gVar3.g);
                                                if (!EGL14.eglSwapBuffers(o0gVar.i, q0gVar3.h) && q0gVar3.c) {
                                                    throw new IllegalStateException("Wallet EGL swap failed");
                                                }
                                                q0gVar3.i = false;
                                                q0gVar3.k = o0gVar.r;
                                                q0gVar3.l = 1.0f;
                                                q0gVar3.j = p0gVar.c;
                                                q0gVar3.d = true;
                                            }
                                        } else if (q0gVar3.c) {
                                            throw new IllegalStateException("Wallet EGL surface size failed");
                                        }
                                    } else if (q0gVar3.c) {
                                        throw new IllegalStateException("Wallet EGL makeCurrent failed");
                                    }
                                }
                                i9++;
                                r7 = 1;
                                z8 = z8;
                            }
                            o0gVar.g.set(false);
                        } catch (RuntimeException e5) {
                            e = e5;
                            z2 = true;
                            z = true;
                        } catch (Throwable th3) {
                            th = th3;
                            z4 = true;
                        }
                        Trace.endSection();
                        return;
                    }
                    o0gVar.g.set(false);
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    z4 = false;
                }
                break;
            case 21:
                q0g q0gVar4 = (q0g) this.b;
                r0g r0gVar = q0gVar4.a;
                if (r0gVar.e == q0gVar4) {
                    r0gVar.n = false;
                    r0gVar.a();
                    return;
                }
                return;
            case 22:
                ((WalletEngine2) this.b).lambda$close$56();
                return;
            case 23:
                h2g h2gVar = (h2g) this.b;
                boolean z11 = h2gVar.h != -1;
                if (!z11 && !h2gVar.s) {
                    h2gVar.c = h2gVar.c();
                    h2gVar.d = 0.0f;
                }
                if (!z11 && !h2gVar.s && h2gVar.e <= 1.001f) {
                    z3 = false;
                }
                ayf ayfVar = h2gVar.b;
                float f4 = h2gVar.c;
                float f5 = h2gVar.d;
                ayfVar.r = f4;
                ayfVar.s = f5;
                ayfVar.w = z3;
                ayfVar.x = z3;
                return;
            case 24:
                n2g n2gVar = (n2g) this.b;
                n2gVar.removeSelfFromStack();
                Runnable runnable2 = n2gVar.f;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 25:
                ((ek) this.b).requestLayout();
                return;
            case 26:
                q3g q3gVar = (q3g) this.b;
                if (q3gVar.X && (editTextBoldCursor = q3gVar.h) != null && editTextBoldCursor.isAttachedToWindow() && q3gVar.h.hasWindowFocus()) {
                    q3gVar.h.requestFocus();
                    if (pm.J3(q3gVar.h)) {
                        q3gVar.X = false;
                        return;
                    }
                    return;
                }
                return;
            case 27:
                ((u3g) this.b).e0();
                return;
            case 28:
                a();
                return;
            default:
                ((WallpapersListActivity) this.b).M0(false);
                return;
        }
    }
}
