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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class frb {
    public final bf3 a;
    public LaunchActivity b;
    public irb c;
    public w86 d;
    public jn8 e;
    public jn8 f;
    public kn8 g;
    public View h;
    public boolean i;
    public boolean j;
    public f37 k;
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

    public frb(bf3 bf3Var) {
        this.a = bf3Var;
    }

    public final void a(jn8 jn8Var) {
        PictureInPictureParams b = b(jn8Var);
        String str = this.r;
        if (str == null || !str.equals(this.n)) {
            this.n = this.r;
            bm.t3(this.b, b);
        }
    }

    public final PictureInPictureParams b(jn8 jn8Var) {
        PictureInPictureParams.Builder c = al.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int U0 = jn8Var.a.U0();
        gn8 gn8Var = jn8Var.a;
        int R1 = gn8Var.R1();
        if (U0 > 0 && R1 > 0) {
            float f = U0 / R1;
            Rational rational = f < 0.45f ? new Rational(45, 100) : f > 2.35f ? new Rational(uv7.K3, 100) : new Rational(U0, R1);
            c.setAspectRatio(rational);
            sb.append(rational);
        }
        byte b = jn8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(jn8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        gn8Var.m2(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            fn8 fn8Var = (fn8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) fn8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, fn8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, fn8Var.b);
            String str = fn8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(fn8Var.d);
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
            if (i4 >= 31 && jn8Var.c != 2) {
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
                cg4.g(e, true);
            }
        }
        irb irbVar = this.c;
        if (irbVar != null) {
            bm.E2(irbVar);
            this.c = null;
        }
        w86 w86Var = this.d;
        if (w86Var != null) {
            w86Var.a();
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
        w86 w86Var;
        irb irbVar;
        up4 up4Var;
        jn8 jn8Var = this.f;
        kn8 kn8Var = this.g;
        View view = this.h;
        bf3.h("system: exit to app");
        if (jn8Var != null && view == null && kn8Var != null && jn8Var.d != 1 && kn8Var.isAvailable()) {
            try {
                bitmap = kn8Var.getBitmap();
            } catch (Throwable th) {
                cg4.g(th, true);
            }
            this.f = null;
            this.g = null;
            this.h = null;
            this.i = false;
            this.o = false;
            w86Var = this.d;
            if (w86Var != null) {
                w86Var.b(false);
            }
            irbVar = this.c;
            if (irbVar != null) {
                irbVar.a(null, null);
            }
            bf3 bf3Var = this.a;
            if (jn8Var != null) {
                gn8 gn8Var = jn8Var.a;
                if (view != null) {
                    jn8Var.c = jn8Var.d;
                    gn8Var.o(view);
                    gn8Var.s0(view);
                    bf3Var.d();
                    return;
                }
                if (kn8Var != null) {
                    if (jn8Var.d != 1 || (up4Var = jn8Var.e) == null) {
                        jn8Var.c = (byte) 0;
                        SurfaceTexture surfaceTexture = kn8Var.a;
                        kn8Var.a = null;
                        if (surfaceTexture == null && Build.VERSION.SDK_INT >= 26) {
                            surfaceTexture = al.d();
                        }
                        if (surfaceTexture != null) {
                            gn8Var.y(surfaceTexture, bitmap);
                        }
                    } else {
                        jn8Var.c = (byte) 1;
                        up4Var.l = kn8Var;
                        bm.E2(kn8Var);
                        up4Var.k.addView(kn8Var, 0, l3f.c(-1.0f, -1));
                        up4Var.a();
                        up4Var.l();
                    }
                    bf3Var.d();
                    return;
                }
            }
            bf3Var.d();
        }
        bitmap = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = false;
        this.o = false;
        w86Var = this.d;
        if (w86Var != null) {
        }
        irbVar = this.c;
        if (irbVar != null) {
        }
        bf3 bf3Var2 = this.a;
        if (jn8Var != null) {
        }
        bf3Var2.d();
    }

    public final boolean e(jn8 jn8Var, Rect rect) {
        if (this.b != null) {
            if (jn8Var.g()) {
                up4 up4Var = jn8Var.e;
                RectF rectF = this.l;
                up4Var.g(rectF);
                rectF.round(rect);
            } else {
                jn8Var.a.p0(rect);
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
        jn8 jn8Var;
        if (Build.VERSION.SDK_INT >= 35 && ft8.B(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (jn8Var = this.e) != null) {
            i(jn8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b == null || (i = Build.VERSION.SDK_INT) < 26 || i >= 31 || this.f != null) {
            return;
        }
        j();
        jn8 jn8Var = this.e;
        if (jn8Var != null) {
            PictureInPictureParams b = b(jn8Var);
            i(this.e);
            try {
                if (this.b.enterPictureInPictureMode(b)) {
                    return;
                }
                d();
            } catch (Exception e) {
                cg4.g(e, true);
                d();
            }
        }
    }

    public final void h() {
        f37 f37Var = this.k;
        if (f37Var != null) {
            try {
                synchronized (f37.c) {
                    f37.d.remove(f37Var.a.i);
                }
                f37Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(jn8 jn8Var) {
        up4 up4Var;
        if (this.c == null || this.b == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("system: start enter, from state ");
        byte b = jn8Var.c;
        gn8 gn8Var = jn8Var.a;
        sb.append((int) b);
        bf3.h(sb.toString());
        Rect rect = new Rect();
        if (!e(jn8Var, rect)) {
            rect.setEmpty();
        }
        this.f = jn8Var;
        kn8 kn8Var = null;
        this.e = null;
        this.o = true;
        jn8Var.d = jn8Var.c;
        View r0 = jn8Var.e == null ? gn8Var.r0(this.b) : null;
        boolean z = r0 != null && rect.isEmpty();
        w86 w86Var = this.d;
        if (w86Var != null && !z) {
            w86Var.b(true);
        }
        if (r0 != null) {
            if (z) {
                r0.setVisibility(4);
            }
            this.c.a(r0, rect);
            gn8Var.K1(r0);
        } else if (jn8Var.c != 1 || (up4Var = jn8Var.e) == null) {
            kn8Var = new kn8(this.b);
            this.c.a(kn8Var, rect);
            gn8Var.K0(kn8Var);
        } else {
            kn8 kn8Var2 = up4Var.l;
            up4Var.l = null;
            up4Var.d();
            up4Var.m();
            if (kn8Var2 != null) {
                bm.E2(kn8Var2);
            }
            this.c.a(kn8Var2, rect);
            kn8Var = kn8Var2;
        }
        this.c.bringToFront();
        this.g = kn8Var;
        this.h = r0;
        jn8Var.c = (byte) 2;
        k(jn8Var);
    }

    public final void j() {
        jn8 jn8Var;
        up4 up4Var;
        LaunchActivity launchActivity = this.b;
        if (launchActivity == null || Build.VERSION.SDK_INT < 26) {
            return;
        }
        jn8 jn8Var2 = this.f;
        if (jn8Var2 != null) {
            if (!this.o) {
                a(jn8Var2);
            }
            k(this.f);
            return;
        }
        if (!h7f.a(launchActivity) || Settings.canDrawOverlays(this.b)) {
            jn8Var = null;
        } else {
            ArrayList arrayList = (ArrayList) this.a.c;
            int size = arrayList.size() - 1;
            while (true) {
                if (size >= 0) {
                    jn8Var = (jn8) arrayList.get(size);
                    boolean z = jn8Var.a.L0() != 1;
                    gn8 gn8Var = jn8Var.a;
                    if (z && jn8Var.c == 0 && gn8Var.E0() == null && gn8Var.J0() && gn8Var.d1()) {
                        break;
                    } else {
                        size--;
                    }
                } else {
                    jn8Var = null;
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        jn8 jn8Var3 = (jn8) arrayList.get(size2);
                        boolean z2 = jn8Var3.a.L0() != 1;
                        gn8 gn8Var2 = jn8Var3.a;
                        if (z2 && jn8Var3.c == 1 && gn8Var2.d1() && ((up4Var = jn8Var3.e) == null ? !(!jn8Var3.g || jn8Var3.h) : !(up4Var.g || up4Var.m != null)) && (jn8Var == null || gn8Var2.v() > jn8Var.a.v())) {
                            jn8Var = jn8Var3;
                        }
                    }
                    if (jn8Var == null) {
                        for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                            jn8 jn8Var4 = (jn8) arrayList.get(size3);
                            boolean z3 = jn8Var4.a.L0() != 1;
                            gn8 gn8Var3 = jn8Var4.a;
                            if (z3 && jn8Var4.c == 0 && gn8Var3.r1() && gn8Var3.d1() && (jn8Var == null || gn8Var3.v() > jn8Var.a.v())) {
                                jn8Var = jn8Var4;
                            }
                        }
                    }
                }
            }
        }
        this.e = jn8Var;
        if (jn8Var != null) {
            this.j = true;
            a(jn8Var);
        } else if (this.j) {
            this.j = false;
            this.n = null;
            bm.a3(this.b);
        }
        h();
    }

    public final void k(jn8 jn8Var) {
        ap8 m1 = jn8Var != null ? jn8Var.a.m1() : null;
        if (m1 == null) {
            h();
            return;
        }
        f37 f37Var = this.k;
        if (f37Var != null) {
            g47 g47Var = f37Var.a;
            g47Var.t();
            if (g47Var.t.a == m1) {
                return;
            }
        }
        h();
        try {
            z27 z27Var = new z27(this.b, m1);
            z27Var.c = "utils-pip-media-session";
            this.k = z27Var.a();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
