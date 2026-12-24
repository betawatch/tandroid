// default package

import android.app.PendingIntent;
import android.app.PictureInPictureParams;
import android.app.PictureInPictureUiState;
import android.app.RemoteAction;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.provider.Settings;
import android.util.Rational;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class ltb {
    public final xe3 a;
    public LaunchActivity b;
    public otb c;
    public i96 d;
    public zo8 e;
    public zo8 f;
    public ap8 g;
    public View h;
    public boolean i;
    public boolean j;
    public i47 k;
    public String n;
    public boolean o;
    public boolean q;
    public String r;
    public boolean u;
    public final RectF l = new RectF();
    public final int[] m = new int[2];
    public final Rect p = new Rect();
    public final StringBuilder s = new StringBuilder();
    public final ArrayList t = new ArrayList();
    public final uk v = new uk(this, 13);

    public ltb(xe3 xe3Var) {
        this.a = xe3Var;
    }

    public final void a(zo8 zo8Var) {
        PictureInPictureParams b = b(zo8Var);
        String str = this.r;
        if (str == null || !str.equals(this.n)) {
            this.n = this.r;
            bm.u3(this.b, b);
        }
    }

    public final PictureInPictureParams b(zo8 zo8Var) {
        PictureInPictureParams.Builder c = al.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int X = zo8Var.a.X();
        wo8 wo8Var = zo8Var.a;
        int n0 = wo8Var.n0();
        if (X > 0 && n0 > 0) {
            float f = X / n0;
            Rational rational = f < 0.45f ? new Rational(45, 100) : f > 2.35f ? new Rational(xw7.K3, 100) : new Rational(X, n0);
            c.setAspectRatio(rational);
            sb.append(rational);
        }
        byte b = zo8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(zo8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        wo8Var.q0(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            vo8 vo8Var = (vo8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) vo8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, vo8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, vo8Var.b);
            String str = vo8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(vo8Var.d);
            arrayList.add(remoteAction);
        }
        arrayList2.clear();
        if (!arrayList.isEmpty() && !this.u) {
            this.u = true;
            IntentFilter intentFilter = new IntentFilter("org.telegram.utils.pip.ACTION");
            int i2 = Build.VERSION.SDK_INT;
            LaunchActivity launchActivity = this.b;
            uk ukVar = this.v;
            if (i2 >= 33) {
                launchActivity.registerReceiver(ukVar, intentFilter, 4);
            } else {
                launchActivity.registerReceiver(ukVar, intentFilter);
            }
        }
        c.setActions(arrayList);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            RemoteAction remoteAction2 = (RemoteAction) arrayList.get(i3);
            sb.append('|');
            sb.append(remoteAction2.getTitle());
            sb.append(remoteAction2.isEnabled());
        }
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 31) {
            if (i4 >= 31 && zo8Var.c != 2) {
                z = true;
            }
            c.setAutoEnterEnabled(z);
            sb.append('|');
            sb.append(z);
        }
        this.r = sb.toString();
        return c.build();
    }

    public final void c() {
        LaunchActivity launchActivity;
        h();
        if (this.u && (launchActivity = this.b) != null) {
            this.u = false;
            try {
                launchActivity.unregisterReceiver(this.v);
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        otb otbVar = this.c;
        if (otbVar != null) {
            bm.F2(otbVar);
            this.c = null;
        }
        i96 i96Var = this.d;
        if (i96Var != null) {
            i96Var.a();
            this.d = null;
        }
        this.b = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.j = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        Bitmap bitmap;
        i96 i96Var;
        otb otbVar;
        tp4 tp4Var;
        zo8 zo8Var = this.f;
        ap8 ap8Var = this.g;
        View view = this.h;
        xe3.e("system: exit to app");
        if (zo8Var != null && view == null && ap8Var != null && zo8Var.d != 1 && ap8Var.isAvailable()) {
            try {
                bitmap = ap8Var.getBitmap();
            } catch (Throwable th) {
                zf4.g(th, true);
            }
            this.f = null;
            this.g = null;
            this.h = null;
            this.i = false;
            this.o = false;
            i96Var = this.d;
            if (i96Var != null) {
                i96Var.b(false);
            }
            otbVar = this.c;
            if (otbVar != null) {
                otbVar.a(null, null);
            }
            xe3 xe3Var = this.a;
            if (zo8Var != null) {
                wo8 wo8Var = zo8Var.a;
                if (view != null) {
                    zo8Var.c = zo8Var.d;
                    wo8Var.l(view);
                    wo8Var.L(view);
                    xe3Var.d();
                    return;
                }
                if (ap8Var != null) {
                    if (zo8Var.d != 1 || (tp4Var = zo8Var.e) == null) {
                        zo8Var.c = (byte) 0;
                        SurfaceTexture surfaceTexture = ap8Var.a;
                        ap8Var.a = null;
                        if (surfaceTexture == null && Build.VERSION.SDK_INT >= 26) {
                            surfaceTexture = al.d();
                        }
                        if (surfaceTexture != null) {
                            wo8Var.p(surfaceTexture, bitmap);
                        }
                    } else {
                        zo8Var.c = (byte) 1;
                        tp4Var.l = ap8Var;
                        bm.F2(ap8Var);
                        tp4Var.k.addView(ap8Var, 0, o6f.c(-1.0f, -1));
                        tp4Var.a();
                        tp4Var.l();
                    }
                    xe3Var.d();
                    return;
                }
            }
            xe3Var.d();
        }
        bitmap = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = false;
        this.o = false;
        i96Var = this.d;
        if (i96Var != null) {
        }
        otbVar = this.c;
        if (otbVar != null) {
        }
        xe3 xe3Var2 = this.a;
        if (zo8Var != null) {
        }
        xe3Var2.d();
    }

    public final boolean e(zo8 zo8Var, Rect rect) {
        if (this.b != null) {
            if (zo8Var.g()) {
                tp4 tp4Var = zo8Var.e;
                RectF rectF = this.l;
                tp4Var.g(rectF);
                rectF.round(rect);
            } else {
                zo8Var.a.H(rect);
            }
            if (!rect.isEmpty()) {
                View decorView = this.b.getWindow().getDecorView();
                int[] iArr = this.m;
                decorView.getLocationOnScreen(iArr);
                rect.offset(-iArr[0], -iArr[1]);
                float width = rect.width() / rect.height();
                if (rect.intersect(0, 0, decorView.getWidth(), decorView.getHeight()) && Math.abs(((rect.width() / rect.height()) / width) - 1.0f) < 0.02f) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void f(Object obj) {
        zo8 zo8Var;
        if (Build.VERSION.SDK_INT >= 35 && vu8.B(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (zo8Var = this.e) != null) {
            i(zo8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b == null || (i = Build.VERSION.SDK_INT) < 26 || i >= 31 || this.f != null) {
            return;
        }
        j();
        zo8 zo8Var = this.e;
        if (zo8Var != null) {
            PictureInPictureParams b = b(zo8Var);
            i(this.e);
            try {
                if (this.b.enterPictureInPictureMode(b)) {
                    return;
                }
                d();
            } catch (Exception e) {
                zf4.g(e, true);
                d();
            }
        }
    }

    public final void h() {
        i47 i47Var = this.k;
        if (i47Var != null) {
            try {
                synchronized (i47.c) {
                    i47.d.remove(i47Var.a.i);
                }
                i47Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(zo8 zo8Var) {
        tp4 tp4Var;
        if (this.c == null || this.b == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("system: start enter, from state ");
        byte b = zo8Var.c;
        wo8 wo8Var = zo8Var.a;
        sb.append((int) b);
        xe3.e(sb.toString());
        Rect rect = new Rect();
        if (!e(zo8Var, rect)) {
            rect.setEmpty();
        }
        this.f = zo8Var;
        ap8 ap8Var = null;
        this.e = null;
        this.o = true;
        zo8Var.d = zo8Var.c;
        View J = zo8Var.e == null ? wo8Var.J(this.b) : null;
        boolean z = J != null && rect.isEmpty();
        i96 i96Var = this.d;
        if (i96Var != null && !z) {
            i96Var.b(true);
        }
        if (J != null) {
            if (z) {
                J.setVisibility(4);
            }
            this.c.a(J, rect);
            wo8Var.h0(J);
        } else if (zo8Var.c != 1 || (tp4Var = zo8Var.e) == null) {
            ap8Var = new ap8(this.b);
            this.c.a(ap8Var, rect);
            wo8Var.R(ap8Var);
        } else {
            ap8 ap8Var2 = tp4Var.l;
            tp4Var.l = null;
            tp4Var.d();
            tp4Var.m();
            if (ap8Var2 != null) {
                bm.F2(ap8Var2);
            }
            this.c.a(ap8Var2, rect);
            ap8Var = ap8Var2;
        }
        this.c.bringToFront();
        this.g = ap8Var;
        this.h = J;
        zo8Var.c = (byte) 2;
        k(zo8Var);
    }

    public final void j() {
        zo8 zo8Var;
        tp4 tp4Var;
        LaunchActivity launchActivity = this.b;
        if (launchActivity == null || Build.VERSION.SDK_INT < 26) {
            return;
        }
        zo8 zo8Var2 = this.f;
        if (zo8Var2 != null) {
            if (!this.o) {
                a(zo8Var2);
            }
            k(this.f);
            return;
        }
        if (!kaf.a(launchActivity) || Settings.canDrawOverlays(this.b)) {
            zo8Var = null;
        } else {
            ArrayList arrayList = (ArrayList) this.a.c;
            int size = arrayList.size() - 1;
            while (true) {
                if (size >= 0) {
                    zo8Var = (zo8) arrayList.get(size);
                    boolean z = zo8Var.a.S() != 1;
                    wo8 wo8Var = zo8Var.a;
                    if (z && zo8Var.c == 0 && wo8Var.O() == null && wo8Var.P() && wo8Var.a0()) {
                        break;
                    } else {
                        size--;
                    }
                } else {
                    zo8Var = null;
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        zo8 zo8Var3 = (zo8) arrayList.get(size2);
                        boolean z2 = zo8Var3.a.S() != 1;
                        wo8 wo8Var2 = zo8Var3.a;
                        if (z2 && zo8Var3.c == 1 && wo8Var2.a0() && ((tp4Var = zo8Var3.e) == null ? !(!zo8Var3.g || zo8Var3.h) : !(tp4Var.g || tp4Var.m != null)) && (zo8Var == null || wo8Var2.n() > zo8Var.a.n())) {
                            zo8Var = zo8Var3;
                        }
                    }
                    if (zo8Var == null) {
                        for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                            zo8 zo8Var4 = (zo8) arrayList.get(size3);
                            boolean z3 = zo8Var4.a.S() != 1;
                            wo8 wo8Var3 = zo8Var4.a;
                            if (z3 && zo8Var4.c == 0 && wo8Var3.f0() && wo8Var3.a0() && (zo8Var == null || wo8Var3.n() > zo8Var.a.n())) {
                                zo8Var = zo8Var4;
                            }
                        }
                    }
                }
            }
        }
        this.e = zo8Var;
        if (zo8Var != null) {
            this.j = true;
            a(zo8Var);
        } else if (this.j) {
            this.j = false;
            this.n = null;
            bm.b3(this.b);
        }
        h();
    }

    public final void k(zo8 zo8Var) {
        qq8 d0 = zo8Var != null ? zo8Var.a.d0() : null;
        if (d0 == null) {
            h();
            return;
        }
        i47 i47Var = this.k;
        if (i47Var != null) {
            i57 i57Var = i47Var.a;
            i57Var.t();
            if (i57Var.t.a == d0) {
                return;
            }
        }
        h();
        try {
            c47 c47Var = new c47(this.b, d0);
            c47Var.c = "utils-pip-media-session";
            this.k = c47Var.a();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
