// default package

import android.app.NotificationManager;
import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jra implements Runnable {
    public final /* synthetic */ byte a;
    public final Object b;

    public jra(lfd lfdVar) {
        this.a = (byte) 23;
        Objects.requireNonNull(lfdVar);
        this.b = lfdVar;
    }

    private final void a() {
        and andVar = (and) this.b;
        synchronized (and.i) {
            if (andVar.d()) {
                andVar.f(15);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [u62] */
    @Override // java.lang.Runnable
    public final void run() {
        d9 d9Var;
        b48 b48Var;
        oj8 oj8Var;
        int i;
        gfb gfbVar = null;
        char c = 1;
        final byte b = 0;
        switch (this.a) {
            case 0:
                kra kraVar = (kra) this.b;
                RectF rectF = kraVar.s;
                kraVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                ul.f3(kraVar.G, 1000L);
                return;
            case 1:
                ShutterButton shutterButton = (ShutterButton) this.b;
                asa asaVar = shutterButton.e;
                if (asaVar != null) {
                    final v62 v62Var = (v62) asaVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v62Var.e;
                    b32 b32Var = chatAttachAlertPhotoLayout.d;
                    f72 f72Var = chatAttachAlertPhotoLayout.g0;
                    byte b2 = b32Var.Z1;
                    e eVar = b32Var.k1;
                    if ((b2 == 2 || (eVar instanceof gw1)) && !chatAttachAlertPhotoLayout.E0 && !b32Var.W0 && chatAttachAlertPhotoLayout.e0 != null && !b32Var.H0) {
                        if (eVar == null) {
                            eVar = LaunchActivity.Q();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.I0) {
                                pvb.x(null, 2131749302, new h41(chatAttachAlertPhotoLayout.e0, v62Var.c), null);
                            } else {
                                if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
                                    for (int i2 = 0; i2 < 2; i2++) {
                                        chatAttachAlertPhotoLayout.h0[i2].animate().alpha(0.0f).translationX(ul.M(30.0f)).setDuration(150L).setInterpolator(n63.f).start();
                                    }
                                    ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.D0.animate().alpha(0.0f).translationX(-ul.M(30.0f)).setDuration(150L);
                                    n63 n63Var = n63.f;
                                    duration.setInterpolator(n63Var).start();
                                    chatAttachAlertPhotoLayout.C0.animate().alpha(0.0f).setDuration(150L).setInterpolator(n63Var).start();
                                    e eVar2 = b32Var.k1;
                                    v62Var.a = ul.t0((eVar2 instanceof gw1) && ((gw1) eVar2).z());
                                    ul.T3(f72Var, true);
                                    f72Var.setText(ul.h0(0, true, false));
                                    chatAttachAlertPhotoLayout.s0 = 0;
                                    chatAttachAlertPhotoLayout.t0 = new Runnable() { // from class: u62
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = b;
                                            v62 v62Var2 = v62Var;
                                            switch (b3) {
                                                case 0:
                                                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = v62Var2.e;
                                                    if (chatAttachAlertPhotoLayout2.t0 != null) {
                                                        int i3 = chatAttachAlertPhotoLayout2.s0 + 1;
                                                        chatAttachAlertPhotoLayout2.s0 = i3;
                                                        chatAttachAlertPhotoLayout2.g0.setText(ul.h0(i3, true, false));
                                                        ul.f3(chatAttachAlertPhotoLayout2.t0, 1000L);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    ul.f3(v62Var2.e.t0, 1000L);
                                                    break;
                                            }
                                        }
                                    };
                                    ul.f2(eVar.getParentActivity());
                                    CameraController cameraController = CameraController.getInstance();
                                    Object cameraSessionObject = chatAttachAlertPhotoLayout.e0.getCameraSessionObject();
                                    File file = v62Var.a;
                                    boolean z = b32Var.Z1 != 0;
                                    gf1 gf1Var = new gf1((Object) v62Var, (byte) 16);
                                    final char c2 = c == true ? 1 : 0;
                                    cameraController.recordVideo(cameraSessionObject, file, z, gf1Var, new Runnable() { // from class: u62
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = c2;
                                            v62 v62Var2 = v62Var;
                                            switch (b3) {
                                                case 0:
                                                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = v62Var2.e;
                                                    if (chatAttachAlertPhotoLayout2.t0 != null) {
                                                        int i3 = chatAttachAlertPhotoLayout2.s0 + 1;
                                                        chatAttachAlertPhotoLayout2.s0 = i3;
                                                        chatAttachAlertPhotoLayout2.g0.setText(ul.h0(i3, true, false));
                                                        ul.f3(chatAttachAlertPhotoLayout2.t0, 1000L);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    ul.f3(v62Var2.e.t0, 1000L);
                                                    break;
                                            }
                                        }
                                    }, chatAttachAlertPhotoLayout.e0);
                                    chatAttachAlertPhotoLayout.w0.a(bsa.b);
                                    chatAttachAlertPhotoLayout.e0.runHaptic();
                                    return;
                                }
                                chatAttachAlertPhotoLayout.c1 = true;
                                eVar.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 21);
                            }
                        }
                    }
                    shutterButton.w = false;
                    return;
                }
                return;
            case 2:
                t2b t2bVar = (t2b) this.b;
                try {
                    s2b s2bVar = t2bVar.a;
                    if (s2bVar != null) {
                        s2bVar.g();
                        t2bVar.invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 3:
                ((l9b) this.b).b0.animate().alpha(1.0f).setDuration(230L);
                return;
            case 4:
                long currentTimeMillis = System.currentTimeMillis();
                p9b p9bVar = (p9b) this.b;
                int[][] iArr = p9bVar.f;
                int[][] iArr2 = p9bVar.e;
                long[][] jArr = p9bVar.d;
                long[][] jArr2 = p9bVar.c;
                RandomAccessFile randomAccessFile = p9bVar.r;
                ps5 ps5Var = p9bVar.s;
                if (Math.abs(currentTimeMillis - p9bVar.b) < 2000) {
                    return;
                }
                p9bVar.b = currentTimeMillis;
                try {
                    ps5Var.b();
                    int i3 = 0;
                    while (true) {
                        int i4 = 7;
                        if (i3 >= 3) {
                            int[][] iArr3 = iArr;
                            for (int i5 = 0; i5 < 3; i5++) {
                                ps5Var.write(p9bVar.k(jArr2[i5][7]), 0, 8);
                                ps5Var.write(p9bVar.k(jArr[i5][7]), 0, 8);
                                ps5Var.write(p9bVar.j(iArr2[i5][7]), 0, 4);
                                ps5Var.write(p9bVar.j(iArr3[i5][7]), 0, 4);
                            }
                            randomAccessFile.seek(0L);
                            randomAccessFile.write(ps5Var.a, 0, ps5Var.b);
                            randomAccessFile.getFD().sync();
                            return;
                        }
                        int i6 = 0;
                        while (i6 < i4) {
                            int[][] iArr4 = iArr;
                            ps5Var.write(p9bVar.k(jArr2[i3][i6]), 0, 8);
                            ps5Var.write(p9bVar.k(jArr[i3][i6]), 0, 8);
                            ps5Var.write(p9bVar.j(iArr2[i3][i6]), 0, 4);
                            ps5Var.write(p9bVar.j(iArr4[i3][i6]), 0, 4);
                            i6++;
                            i4 = i4;
                            iArr = iArr4;
                        }
                        ps5Var.write(p9bVar.j(p9bVar.n[i3]), 0, 4);
                        ps5Var.write(p9bVar.k(p9bVar.h[i3]), 0, 8);
                        i3++;
                        iArr = iArr;
                    }
                } catch (Exception unused) {
                    return;
                }
            case 5:
                pab pabVar = (pab) this.b;
                View view = pabVar.s;
                if (view == null) {
                    pabVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                    return;
                }
                if (view.getVisibility() != 0) {
                    view.setVisibility(0);
                    view.setAlpha(0.0f);
                }
                view.animate().setListener(null).cancel();
                view.animate().alpha(1.0f).setDuration(150L).start();
                return;
            case 6:
                ((tjb) this.b).M0 = false;
                return;
            case 7:
                reb rebVar = (reb) this.b;
                rebVar.b = false;
                rebVar.invalidate();
                return;
            case 8:
                ((ThemeEditorView) this.b).a = false;
                try {
                    svb.k();
                    svb.n();
                    svb.p();
                    svb.j(false, false);
                    qwb.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity != null) {
                        launchActivity.b0();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
            case 9:
                v4c v4cVar = (v4c) this.b;
                v4cVar.G.setVisibility(0);
                v4cVar.G.setAlpha(0.0f);
                v4cVar.G.animate().alpha(1.0f).start();
                return;
            case 10:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView == null || (d9Var = actionMenuView.K) == null) {
                    return;
                }
                d9Var.l();
                return;
            case 11:
                pjc pjcVar = (pjc) this.b;
                String str = pjcVar.e2;
                if (str != null) {
                    if (pjcVar.m2 >= 0) {
                        ConnectionsManager.getInstance(pjcVar.a).cancelRequest(pjcVar.m2, true);
                        pjcVar.m2 = -1;
                    }
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    pjcVar.m2 = ConnectionsManager.getInstance(pjcVar.a).sendRequest(tL_contacts_search, new yt9(pjcVar, (byte) 23));
                    return;
                }
                return;
            case 12:
                jnc jncVar = (jnc) this.b;
                if (jncVar.d && (b48Var = jncVar.f) != null && b48Var.isAttachedToWindow()) {
                    PhotoViewer photoViewer = jncVar.a.a;
                    inc incVar = photoViewer.G2;
                    long S = incVar != null ? incVar.S() : 0L;
                    jfb jfbVar = jncVar.b;
                    if (jfbVar != null && jfbVar.o && !jfbVar.h && !jfbVar.e(jfb.a(S))) {
                        jfbVar.f();
                    }
                    if (jncVar.g != null) {
                        int i7 = 0;
                        while (true) {
                            if (i7 < jncVar.g.size()) {
                                gfb gfbVar2 = (gfb) jncVar.g.get(i7);
                                if (S < gfbVar2.a || S >= gfbVar2.b) {
                                    i7++;
                                } else {
                                    gfbVar = gfbVar2;
                                }
                            }
                        }
                    }
                    boolean z2 = (gfbVar == null || TextUtils.isEmpty(gfbVar.c)) ? false : true;
                    if (z2) {
                        if (gfbVar != jncVar.h || !TextUtils.equals(gfbVar.c, jncVar.f.getText())) {
                            jncVar.h = gfbVar;
                            jncVar.f.setText(gfbVar.c);
                        }
                        jncVar.f.setSpokenWords(gfbVar.d);
                        jncVar.f.B(S);
                    }
                    if (z2 != jncVar.i) {
                        jncVar.i = z2;
                        jncVar.f.animate().cancel();
                        jncVar.f.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(z2 ? 120L : 180L).start();
                    }
                    float height = (photoViewer.f0.getHeight() - photoViewer.t2.bottom) - ul.M(8.0f);
                    ck8 ck8Var = photoViewer.i3;
                    if (ck8Var != null && ck8Var.getVisibility() == 0) {
                        height = ul.T1(height, Math.min(height, photoViewer.i3.getY()), Utilities.i(photoViewer.i3.getAlpha(), 1.0f, 0.0f));
                    }
                    aj8 aj8Var = photoViewer.U1;
                    if (aj8Var != null && photoViewer.a2 != null && aj8Var.getVisibility() == 0 && (oj8Var = photoViewer.R1) != null && oj8Var.getVisibility() == 0) {
                        height = ul.T1(height, Math.min(height, photoViewer.R1.getTranslationY() + ((photoViewer.U1.getY() + photoViewer.a2.getTop()) - photoViewer.U1.getScrollY())), Utilities.i(photoViewer.U1.getAlpha(), 1.0f, 0.0f));
                    }
                    float M = (height - ul.M(8.0f)) - jncVar.f.getHeight();
                    if (jncVar.f.getTranslationY() != M) {
                        jncVar.f.setTranslationY(M);
                    }
                    jncVar.f.postOnAnimation(this);
                    return;
                }
                return;
            case 13:
                cqc cqcVar = (cqc) this.b;
                cqcVar.setScrollState(0);
                cqcVar.s();
                return;
            case 14:
                sqc sqcVar = (sqc) this.b;
                if (sqcVar.K) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f = (elapsedRealtime / 200.0f) + sqcVar.g0;
                    sqcVar.g0 = f;
                    sqcVar.setAnimationIdicatorProgress(sqcVar.b0.getInterpolation(f));
                    float f2 = sqcVar.g0;
                    if (f2 > 1.0f) {
                        sqcVar.g0 = 1.0f;
                        f2 = 1.0f;
                    }
                    if (f2 < 1.0f) {
                        ul.e3(sqcVar.j0);
                        return;
                    }
                    sqcVar.K = false;
                    sqcVar.setEnabled(true);
                    rqc rqcVar = sqcVar.E;
                    if (rqcVar != null) {
                        rqcVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                etc etcVar = (etc) this.b;
                wa1 wa1Var = etcVar.b;
                if (wa1Var != null) {
                    wa1Var.b();
                }
                long c3 = qa1.c();
                boolean a = wa1.a(VoIPService.getSharedInstance());
                if (c3 != etcVar.c || a != etcVar.d) {
                    etcVar.c = c3;
                    etcVar.d = a;
                    gl8 gl8Var = etcVar.a;
                    if (gl8Var != null) {
                        gl8Var.e();
                    }
                }
                ul.f3(this, 500L);
                return;
            case 16:
                wyc wycVar = (wyc) this.b;
                if (wycVar.a == null || wycVar.e == null) {
                    return;
                }
                wycVar.e1();
                if (wycVar.s) {
                    wycVar.a.postOnAnimation(this);
                    return;
                }
                return;
            case 17:
                dzc dzcVar = (dzc) this.b;
                mzc mzcVar = dzcVar.H;
                if (dzcVar.b0) {
                    long nanoTime = System.nanoTime();
                    if (mzcVar.a) {
                        if (mzcVar.j == 0) {
                            mzcVar.j = nanoTime;
                        } else {
                            float min = Math.min(0.1f, Math.max(0.0f, (nanoTime - r10) * 1.0E-9f));
                            mzcVar.j = nanoTime;
                            if (mzcVar.i - mzcVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min) / 1.0f));
                                float f3 = mzcVar.d;
                                mzcVar.d = xg4.A(mzcVar.b, f3, exp, f3);
                                float f4 = mzcVar.e;
                                mzcVar.e = xg4.A(mzcVar.c, f4, exp, f4);
                            }
                        }
                    }
                    dzcVar.L = mzcVar.a ? Math.max(-15.0f, Math.min(15.0f, mzcVar.b - mzcVar.d)) : 0.0f;
                    float c4 = dzc.c((mzcVar.a ? Math.max(-15.0f, Math.min(15.0f, mzcVar.c - mzcVar.e)) : 0.0f) * 1.5f, -15.0f, 15.0f);
                    float f5 = dzcVar.M;
                    float A = xg4.A(dzcVar.L, f5, 1.0f, f5);
                    dzcVar.M = A;
                    float f6 = dzcVar.N;
                    float A2 = xg4.A(c4, f6, 1.0f, f6);
                    dzcVar.N = A2;
                    float f7 = dzcVar.f0;
                    dzcVar.b((A * f7) + dzcVar.O + dzcVar.e0, (A2 * f7) + dzcVar.P);
                    dzcVar.postOnAnimation(this);
                    return;
                }
                return;
            case 18:
                w7d w7dVar = (w7d) this.b;
                k97 k97Var = w7dVar.n;
                if (k97Var == null || w7dVar.getParentActivity() == null || w7dVar.s == null) {
                    return;
                }
                i = ((e) w7dVar).currentAccount;
                qh7.s1(i).Q4(6, 0, k97.B0(k97Var.k), 0L, null);
                ul.f3(w7dVar.s, 25000L);
                return;
            case 19:
                if (z8d.h.remove(this)) {
                    ul.r(this);
                    ((nn1) this.b).run();
                    return;
                }
                return;
            case 20:
                med medVar = (med) this.b;
                i45 i45Var = medVar.d;
                Context context = medVar.c;
                i45Var.getClass();
                if (b55.a.getAndSet(true)) {
                    return;
                }
                try {
                    NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                    if (notificationManager != null) {
                        notificationManager.cancel(10436);
                        return;
                    }
                    return;
                } catch (SecurityException e3) {
                    Log.d("GooglePlayServicesUtil", "Suppressing Security Exception %s in cancelAvailabilityErrorNotifications.", e3);
                    return;
                }
            case 21:
                ((xed) this.b).a();
                return;
            case 22:
                c45 c45Var = ((xed) ((cp8) this.b).b).b;
                c45Var.d(c45Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 23:
                ((lfd) this.b).k.b(new wu2(4, null, null));
                return;
            case 24:
                return;
            case 25:
                ngd ngdVar = (ngd) this.b;
                ReentrantLock reentrantLock = ngdVar.o;
                reentrantLock.lock();
                try {
                    ngdVar.j();
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 26:
                pwc pwcVar = (pwc) this.b;
                synchronized (pwcVar.a) {
                    if (pwcVar.b()) {
                        Log.e("WakeLock", String.valueOf(pwcVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                        pwcVar.d();
                        if (pwcVar.b()) {
                            pwcVar.c = 1;
                            pwcVar.e();
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 27:
                if (((TaskCompletionSource) this.b).trySetException(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
            case 28:
                a();
                return;
            default:
                aqd aqdVar = (aqd) this.b;
                yi0 yi0Var = aqdVar.e;
                yi0Var.k(0);
                kj0 kj0Var = uwd.i;
                yi0Var.j(24, aqdVar.d, kj0Var);
                aqdVar.c(kj0Var);
                return;
        }
    }

    public /* synthetic */ jra(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public jra(igd igdVar, rd rdVar) {
        this.a = (byte) 24;
        this.b = rdVar;
    }
}
