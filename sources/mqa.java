// default package

import android.app.NotificationManager;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class mqa implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public mqa(obd obdVar) {
        this.a = (byte) 22;
        Objects.requireNonNull(obdVar);
        this.b = obdVar;
    }

    private final void a() {
        cjd cjdVar = (cjd) this.b;
        synchronized (cjd.i) {
            if (cjdVar.d()) {
                cjdVar.f(15);
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        b9 b9Var;
        s08 s08Var;
        eg8 eg8Var;
        int i;
        ewd ewdVar;
        rsd rsdVar;
        kbb kbbVar = null;
        switch (this.a) {
            case 0:
                System.currentTimeMillis();
                throw null;
            case 1:
                zya zyaVar = (zya) this.b;
                try {
                    yya yyaVar = zyaVar.a;
                    if (yyaVar != null) {
                        yyaVar.g();
                        zyaVar.invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 2:
                ((q5b) this.b).b0.animate().alpha(1.0f).setDuration(230L);
                return;
            case 3:
                long currentTimeMillis = System.currentTimeMillis();
                u5b u5bVar = (u5b) this.b;
                int[][] iArr = u5bVar.f;
                int[][] iArr2 = u5bVar.e;
                long[][] jArr = u5bVar.d;
                long[][] jArr2 = u5bVar.c;
                RandomAccessFile randomAccessFile = u5bVar.r;
                jq5 jq5Var = u5bVar.s;
                if (Math.abs(currentTimeMillis - u5bVar.b) < 2000) {
                    return;
                }
                u5bVar.b = currentTimeMillis;
                try {
                    jq5Var.b();
                    int i2 = 0;
                    while (true) {
                        int i3 = 7;
                        if (i2 >= 3) {
                            int[][] iArr3 = iArr2;
                            for (int i4 = 0; i4 < 3; i4++) {
                                jq5Var.write(u5bVar.k(jArr2[i4][7]), 0, 8);
                                jq5Var.write(u5bVar.k(jArr[i4][7]), 0, 8);
                                jq5Var.write(u5bVar.j(iArr3[i4][7]), 0, 4);
                                jq5Var.write(u5bVar.j(iArr[i4][7]), 0, 4);
                            }
                            randomAccessFile.seek(0L);
                            randomAccessFile.write(jq5Var.a, 0, jq5Var.b);
                            randomAccessFile.getFD().sync();
                            return;
                        }
                        int i5 = 0;
                        while (i5 < i3) {
                            int[][] iArr4 = iArr2;
                            jq5Var.write(u5bVar.k(jArr2[i2][i5]), 0, 8);
                            jq5Var.write(u5bVar.k(jArr[i2][i5]), 0, 8);
                            jq5Var.write(u5bVar.j(iArr4[i2][i5]), 0, 4);
                            jq5Var.write(u5bVar.j(iArr[i2][i5]), 0, 4);
                            i5++;
                            i3 = i3;
                            iArr2 = iArr4;
                        }
                        jq5Var.write(u5bVar.j(u5bVar.n[i2]), 0, 4);
                        jq5Var.write(u5bVar.k(u5bVar.h[i2]), 0, 8);
                        i2++;
                        iArr2 = iArr2;
                    }
                } catch (Exception unused) {
                    return;
                }
            case 4:
                u6b u6bVar = (u6b) this.b;
                View view = u6bVar.s;
                if (view == null) {
                    u6bVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                    return;
                }
                if (view.getVisibility() != 0) {
                    view.setVisibility(0);
                    view.setAlpha(0.0f);
                }
                view.animate().setListener(null).cancel();
                view.animate().alpha(1.0f).setDuration(150L).start();
                return;
            case 5:
                ((zfb) this.b).M0 = false;
                return;
            case 6:
                uab uabVar = (uab) this.b;
                uabVar.b = false;
                uabVar.invalidate();
                return;
            case 7:
                ((ThemeEditorView) this.b).a = false;
                try {
                    xrb.k();
                    xrb.n();
                    xrb.p();
                    xrb.j(false, false);
                    vsb.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity != null) {
                        launchActivity.b0();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
            case 8:
                y0c y0cVar = (y0c) this.b;
                y0cVar.G.setVisibility(0);
                y0cVar.G.setAlpha(0.0f);
                y0cVar.G.animate().alpha(1.0f).start();
                return;
            case 9:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView == null || (b9Var = actionMenuView.K) == null) {
                    return;
                }
                b9Var.l();
                return;
            case 10:
                qfc qfcVar = (qfc) this.b;
                String str = qfcVar.i2;
                if (str != null) {
                    if (qfcVar.q2 >= 0) {
                        ConnectionsManager.getInstance(qfcVar.a).cancelRequest(qfcVar.q2, true);
                        qfcVar.q2 = -1;
                    }
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    qfcVar.q2 = ConnectionsManager.getInstance(qfcVar.a).sendRequest(tL_contacts_search, new pt9(qfcVar, (byte) 22));
                    return;
                }
                return;
            case 11:
                kjc kjcVar = (kjc) this.b;
                if (kjcVar.d && (s08Var = kjcVar.f) != null && s08Var.isAttachedToWindow()) {
                    PhotoViewer photoViewer = kjcVar.a.a;
                    jjc jjcVar = photoViewer.G2;
                    long S = jjcVar != null ? jjcVar.S() : 0L;
                    nbb nbbVar = kjcVar.b;
                    if (nbbVar != null && nbbVar.o && !nbbVar.h && !nbbVar.e(nbb.a(S))) {
                        nbbVar.f();
                    }
                    if (kjcVar.g != null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 < kjcVar.g.size()) {
                                kbb kbbVar2 = (kbb) kjcVar.g.get(i6);
                                if (S < kbbVar2.a || S >= kbbVar2.b) {
                                    i6++;
                                } else {
                                    kbbVar = kbbVar2;
                                }
                            }
                        }
                    }
                    r8 = (kbbVar == null || TextUtils.isEmpty(kbbVar.c)) ? false : true;
                    if (r8) {
                        if (kbbVar != kjcVar.h || !TextUtils.equals(kbbVar.c, kjcVar.f.getText())) {
                            kjcVar.h = kbbVar;
                            kjcVar.f.setText(kbbVar.c);
                        }
                        kjcVar.f.setSpokenWords(kbbVar.d);
                        kjcVar.f.A(S);
                    }
                    if (r8 != kjcVar.i) {
                        kjcVar.i = r8;
                        kjcVar.f.animate().cancel();
                        kjcVar.f.animate().alpha(r8 ? 1.0f : 0.0f).setDuration(r8 ? 120L : 180L).start();
                    }
                    float height = (photoViewer.f0.getHeight() - photoViewer.t2.bottom) - hl.M(8.0f);
                    sg8 sg8Var = photoViewer.i3;
                    if (sg8Var != null && sg8Var.getVisibility() == 0) {
                        height = hl.S1(height, Math.min(height, photoViewer.i3.getY()), Utilities.i(photoViewer.i3.getAlpha(), 1.0f, 0.0f));
                    }
                    qf8 qf8Var = photoViewer.U1;
                    if (qf8Var != null && photoViewer.a2 != null && qf8Var.getVisibility() == 0 && (eg8Var = photoViewer.R1) != null && eg8Var.getVisibility() == 0) {
                        height = hl.S1(height, Math.min(height, photoViewer.R1.getTranslationY() + ((photoViewer.U1.getY() + photoViewer.a2.getTop()) - photoViewer.U1.getScrollY())), Utilities.i(photoViewer.U1.getAlpha(), 1.0f, 0.0f));
                    }
                    float M = (height - hl.M(8.0f)) - kjcVar.f.getHeight();
                    if (kjcVar.f.getTranslationY() != M) {
                        kjcVar.f.setTranslationY(M);
                    }
                    kjcVar.f.postOnAnimation(this);
                    return;
                }
                return;
            case 12:
                emc emcVar = (emc) this.b;
                emcVar.setScrollState(0);
                emcVar.s();
                return;
            case 13:
                tmc tmcVar = (tmc) this.b;
                if (tmcVar.K) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f = (elapsedRealtime / 200.0f) + tmcVar.g0;
                    tmcVar.g0 = f;
                    tmcVar.setAnimationIdicatorProgress(tmcVar.b0.getInterpolation(f));
                    float f2 = tmcVar.g0;
                    if (f2 > 1.0f) {
                        tmcVar.g0 = 1.0f;
                        f2 = 1.0f;
                    }
                    if (f2 < 1.0f) {
                        hl.d3(tmcVar.j0);
                        return;
                    }
                    tmcVar.K = false;
                    tmcVar.setEnabled(true);
                    smc smcVar = tmcVar.E;
                    if (smcVar != null) {
                        smcVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                gpc gpcVar = (gpc) this.b;
                s91 s91Var = gpcVar.b;
                if (s91Var != null) {
                    s91Var.b();
                }
                long c = m91.c();
                boolean a = s91.a(VoIPService.getSharedInstance());
                if (c != gpcVar.c || a != gpcVar.d) {
                    gpcVar.c = c;
                    gpcVar.d = a;
                    wh8 wh8Var = gpcVar.a;
                    if (wh8Var != null) {
                        wh8Var.e();
                    }
                }
                hl.e3(this, 500L);
                return;
            case 15:
                zuc zucVar = (zuc) this.b;
                if (zucVar.a == null || zucVar.e == null) {
                    return;
                }
                zucVar.d1();
                if (zucVar.s) {
                    zucVar.a.postOnAnimation(this);
                    return;
                }
                return;
            case 16:
                fvc fvcVar = (fvc) this.b;
                ovc ovcVar = fvcVar.H;
                if (fvcVar.b0) {
                    long nanoTime = System.nanoTime();
                    if (ovcVar.a) {
                        if (ovcVar.j == 0) {
                            ovcVar.j = nanoTime;
                        } else {
                            float min = Math.min(0.1f, Math.max(0.0f, (nanoTime - r9) * 1.0E-9f));
                            ovcVar.j = nanoTime;
                            if (ovcVar.i - ovcVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min) / 1.0f));
                                float f3 = ovcVar.d;
                                ovcVar.d = se4.A(ovcVar.b, f3, exp, f3);
                                float f4 = ovcVar.e;
                                ovcVar.e = se4.A(ovcVar.c, f4, exp, f4);
                            }
                        }
                    }
                    fvcVar.L = ovcVar.a ? Math.max(-15.0f, Math.min(15.0f, ovcVar.b - ovcVar.d)) : 0.0f;
                    float c2 = fvc.c((ovcVar.a ? Math.max(-15.0f, Math.min(15.0f, ovcVar.c - ovcVar.e)) : 0.0f) * 1.5f, -15.0f, 15.0f);
                    float f5 = fvcVar.M;
                    float A = se4.A(fvcVar.L, f5, 1.0f, f5);
                    fvcVar.M = A;
                    float f6 = fvcVar.N;
                    float A2 = se4.A(c2, f6, 1.0f, f6);
                    fvcVar.N = A2;
                    float f7 = fvcVar.f0;
                    fvcVar.b((A * f7) + fvcVar.O + fvcVar.e0, (A2 * f7) + fvcVar.P);
                    fvcVar.postOnAnimation(this);
                    return;
                }
                return;
            case 17:
                x3d x3dVar = (x3d) this.b;
                a77 a77Var = x3dVar.n;
                if (a77Var == null || x3dVar.getParentActivity() == null || x3dVar.s == null) {
                    return;
                }
                i = ((e) x3dVar).currentAccount;
                ef7.s1(i).P4(6, 0, a77.B0(a77Var.k), 0L, null);
                hl.e3(x3dVar.s, 25000L);
                return;
            case 18:
                if (z4d.h.remove(this)) {
                    hl.r(this);
                    ((jm1) this.b).run();
                    return;
                }
                return;
            case 19:
                pad padVar = (pad) this.b;
                a25 a25Var = padVar.d;
                Context context = padVar.c;
                a25Var.getClass();
                if (u25.a.getAndSet(true)) {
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
            case 20:
                ((abd) this.b).a();
                return;
            case 21:
                v15 v15Var = ((abd) ((es8) this.b).b).b;
                v15Var.d(v15Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 22:
                ((obd) this.b).k.b(new gt2(4, null, null));
                return;
            case 23:
                return;
            case 24:
                qcd qcdVar = (qcd) this.b;
                ReentrantLock reentrantLock = qcdVar.o;
                reentrantLock.lock();
                try {
                    qcdVar.j();
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 25:
                tsc tscVar = (tsc) this.b;
                synchronized (tscVar.a) {
                    if (tscVar.b()) {
                        Log.e("WakeLock", String.valueOf(tscVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                        tscVar.d();
                        if (tscVar.b()) {
                            tscVar.c = 1;
                            tscVar.e();
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 26:
                if (((TaskCompletionSource) this.b).trySetException(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
            case 27:
                a();
                return;
            case 28:
                cmd cmdVar = (cmd) this.b;
                vh0 vh0Var = cmdVar.d;
                vh0Var.k(0);
                gi0 gi0Var = wsd.i;
                vh0Var.j(24, gi0Var);
                cmdVar.c(gi0Var);
                return;
            default:
                zxd zxdVar = (zxd) this.b;
                if (zxdVar == null || (ewdVar = zxdVar.n) == null) {
                    return;
                }
                this.b = null;
                if (ewdVar.isDone()) {
                    Object obj = zxdVar.a;
                    if (obj == null) {
                        if (ewdVar.isDone()) {
                            if (gtd.h.f(zxdVar, null, zxd.h(ewdVar))) {
                                zxd.j(zxdVar);
                                return;
                            }
                            return;
                        }
                        psd psdVar = new psd(zxdVar, ewdVar);
                        if (gtd.h.f(zxdVar, null, psdVar)) {
                            try {
                                ewdVar.c(psdVar, gud.a);
                                return;
                            } catch (Throwable th) {
                                try {
                                    rsdVar = new rsd(th);
                                } catch (Error | Exception unused2) {
                                    rsdVar = rsd.b;
                                }
                                gtd.h.f(zxdVar, psdVar, rsdVar);
                                return;
                            }
                        }
                        obj = zxdVar.a;
                    }
                    if (obj instanceof osd) {
                        ewdVar.cancel(((osd) obj).a);
                        return;
                    }
                    return;
                }
                try {
                    ScheduledFuture scheduledFuture = zxdVar.r;
                    zxdVar.r = null;
                    String str2 = "Timed out";
                    if (scheduledFuture != null) {
                        try {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str2 = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        } catch (Throwable th2) {
                            if (gtd.h.f(zxdVar, null, new rsd(new nxd(str2)))) {
                                zxd.j(zxdVar);
                            }
                            throw th2;
                        }
                    }
                    if (gtd.h.f(zxdVar, null, new rsd(new nxd(str2 + ": " + ewdVar.toString())))) {
                        zxd.j(zxdVar);
                    }
                    return;
                } finally {
                    ewdVar.cancel(true);
                }
        }
    }

    public /* synthetic */ mqa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ mqa() {
        this.a = (byte) 29;
    }

    public mqa(lcd lcdVar, ed edVar) {
        this.a = (byte) 23;
        this.b = edVar;
    }
}
