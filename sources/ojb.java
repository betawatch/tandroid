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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ojb {
    public final oc3 a;
    public LaunchActivity b;
    public rjb c;
    public g36 d;
    public og8 e;
    public og8 f;
    public pg8 g;
    public View h;
    public boolean i;
    public boolean j;
    public dy6 k;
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
    public final zj v = new zj(this, 13);

    public ojb(oc3 oc3Var) {
        this.a = oc3Var;
    }

    public final void a(og8 og8Var) {
        PictureInPictureParams b = b(og8Var);
        String str = this.r;
        if (str == null || !str.equals(this.n)) {
            this.n = this.r;
            gl.r3(this.b, b);
        }
    }

    public final PictureInPictureParams b(og8 og8Var) {
        PictureInPictureParams.Builder c = fk.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int U = og8Var.a.U();
        lg8 lg8Var = og8Var.a;
        int q0 = lg8Var.q0();
        if (U > 0 && q0 > 0) {
            float f = U / q0;
            Rational rational = f < 0.45f ? new Rational(45, 100) : f > 2.35f ? new Rational(235, 100) : new Rational(U, q0);
            c.setAspectRatio(rational);
            sb.append(rational);
        }
        byte b = og8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(og8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        lg8Var.u0(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            kg8 kg8Var = (kg8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) kg8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, kg8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, kg8Var.b);
            String str = kg8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(kg8Var.d);
            arrayList.add(remoteAction);
        }
        arrayList2.clear();
        if (!arrayList.isEmpty() && !this.u) {
            this.u = true;
            IntentFilter intentFilter = new IntentFilter("org.telegram.utils.pip.ACTION");
            int i2 = Build.VERSION.SDK_INT;
            LaunchActivity launchActivity = this.b;
            zj zjVar = this.v;
            if (i2 >= 33) {
                launchActivity.registerReceiver(zjVar, intentFilter, 4);
            } else {
                launchActivity.registerReceiver(zjVar, intentFilter);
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
            if (i4 >= 31 && og8Var.c != 2) {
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
                yc4.g(e, true);
            }
        }
        rjb rjbVar = this.c;
        if (rjbVar != null) {
            gl.C2(rjbVar);
            this.c = null;
        }
        g36 g36Var = this.d;
        if (g36Var != null) {
            g36Var.a();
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
        g36 g36Var;
        rjb rjbVar;
        um4 um4Var;
        og8 og8Var = this.f;
        pg8 pg8Var = this.g;
        View view = this.h;
        oc3.e("system: exit to app");
        if (og8Var != null && view == null && pg8Var != null && og8Var.d != 1 && pg8Var.isAvailable()) {
            try {
                bitmap = pg8Var.getBitmap();
            } catch (Throwable th) {
                yc4.g(th, true);
            }
            this.f = null;
            this.g = null;
            this.h = null;
            this.i = false;
            this.o = false;
            g36Var = this.d;
            if (g36Var != null) {
                g36Var.b(false);
            }
            rjbVar = this.c;
            if (rjbVar != null) {
                rjbVar.a(null, null);
            }
            oc3 oc3Var = this.a;
            if (og8Var != null) {
                lg8 lg8Var = og8Var.a;
                if (view != null) {
                    og8Var.c = og8Var.d;
                    lg8Var.l(view);
                    lg8Var.L(view);
                    oc3Var.d();
                    return;
                }
                if (pg8Var != null) {
                    if (og8Var.d != 1 || (um4Var = og8Var.e) == null) {
                        og8Var.c = (byte) 0;
                        SurfaceTexture surfaceTexture = pg8Var.a;
                        pg8Var.a = null;
                        if (surfaceTexture == null && Build.VERSION.SDK_INT >= 26) {
                            surfaceTexture = fk.d();
                        }
                        if (surfaceTexture != null) {
                            lg8Var.s(surfaceTexture, bitmap);
                        }
                    } else {
                        og8Var.c = (byte) 1;
                        um4Var.l = pg8Var;
                        gl.C2(pg8Var);
                        um4Var.k.addView(pg8Var, 0, que.c(-1.0f, -1));
                        um4Var.a();
                        um4Var.l();
                    }
                    oc3Var.d();
                    return;
                }
            }
            oc3Var.d();
        }
        bitmap = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = false;
        this.o = false;
        g36Var = this.d;
        if (g36Var != null) {
        }
        rjbVar = this.c;
        if (rjbVar != null) {
        }
        oc3 oc3Var2 = this.a;
        if (og8Var != null) {
        }
        oc3Var2.d();
    }

    public final boolean e(og8 og8Var, Rect rect) {
        if (this.b != null) {
            if (og8Var.g()) {
                um4 um4Var = og8Var.e;
                RectF rectF = this.l;
                um4Var.g(rectF);
                rectF.round(rect);
            } else {
                og8Var.a.J(rect);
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
        og8 og8Var;
        if (Build.VERSION.SDK_INT >= 35 && km8.A(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (og8Var = this.e) != null) {
            i(og8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b == null || (i = Build.VERSION.SDK_INT) < 26 || i >= 31 || this.f != null) {
            return;
        }
        j();
        og8 og8Var = this.e;
        if (og8Var != null) {
            PictureInPictureParams b = b(og8Var);
            i(this.e);
            try {
                if (this.b.enterPictureInPictureMode(b)) {
                    return;
                }
                d();
            } catch (Exception e) {
                yc4.g(e, true);
                d();
            }
        }
    }

    public final void h() {
        dy6 dy6Var = this.k;
        if (dy6Var != null) {
            try {
                synchronized (dy6.c) {
                    dy6.d.remove(dy6Var.a.i);
                }
                dy6Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(og8 og8Var) {
        um4 um4Var;
        if (this.c == null || this.b == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("system: start enter, from state ");
        byte b = og8Var.c;
        lg8 lg8Var = og8Var.a;
        sb.append((int) b);
        oc3.e(sb.toString());
        Rect rect = new Rect();
        if (!e(og8Var, rect)) {
            rect.setEmpty();
        }
        this.f = og8Var;
        pg8 pg8Var = null;
        this.e = null;
        this.o = true;
        og8Var.d = og8Var.c;
        View K = og8Var.e == null ? lg8Var.K(this.b) : null;
        boolean z = K != null && rect.isEmpty();
        g36 g36Var = this.d;
        if (g36Var != null && !z) {
            g36Var.b(true);
        }
        if (K != null) {
            if (z) {
                K.setVisibility(4);
            }
            this.c.a(K, rect);
            lg8Var.o0(K);
        } else if (og8Var.c != 1 || (um4Var = og8Var.e) == null) {
            pg8Var = new pg8(this.b);
            this.c.a(pg8Var, rect);
            lg8Var.R(pg8Var);
        } else {
            pg8 pg8Var2 = um4Var.l;
            um4Var.l = null;
            um4Var.d();
            um4Var.m();
            if (pg8Var2 != null) {
                gl.C2(pg8Var2);
            }
            this.c.a(pg8Var2, rect);
            pg8Var = pg8Var2;
        }
        this.c.bringToFront();
        this.g = pg8Var;
        this.h = K;
        og8Var.c = (byte) 2;
        k(og8Var);
    }

    public final void j() {
        og8 og8Var;
        um4 um4Var;
        LaunchActivity launchActivity = this.b;
        if (launchActivity == null || Build.VERSION.SDK_INT < 26) {
            return;
        }
        og8 og8Var2 = this.f;
        if (og8Var2 != null) {
            if (!this.o) {
                a(og8Var2);
            }
            k(this.f);
            return;
        }
        if (!oye.a(launchActivity) || Settings.canDrawOverlays(this.b)) {
            og8Var = null;
        } else {
            ArrayList arrayList = (ArrayList) this.a.c;
            int size = arrayList.size() - 1;
            while (true) {
                if (size >= 0) {
                    og8Var = (og8) arrayList.get(size);
                    boolean z = og8Var.a.S() != 1;
                    lg8 lg8Var = og8Var.a;
                    if (z && og8Var.c == 0 && lg8Var.P() == null && lg8Var.Q() && lg8Var.X()) {
                        break;
                    } else {
                        size--;
                    }
                } else {
                    og8Var = null;
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        og8 og8Var3 = (og8) arrayList.get(size2);
                        boolean z2 = og8Var3.a.S() != 1;
                        lg8 lg8Var2 = og8Var3.a;
                        if (z2 && og8Var3.c == 1 && lg8Var2.X() && ((um4Var = og8Var3.e) == null ? !(!og8Var3.g || og8Var3.h) : !(um4Var.g || um4Var.m != null)) && (og8Var == null || lg8Var2.q() > og8Var.a.q())) {
                            og8Var = og8Var3;
                        }
                    }
                    if (og8Var == null) {
                        for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                            og8 og8Var4 = (og8) arrayList.get(size3);
                            boolean z3 = og8Var4.a.S() != 1;
                            lg8 lg8Var3 = og8Var4.a;
                            if (z3 && og8Var4.c == 0 && lg8Var3.d0() && lg8Var3.X() && (og8Var == null || lg8Var3.q() > og8Var.a.q())) {
                                og8Var = og8Var4;
                            }
                        }
                    }
                }
            }
        }
        this.e = og8Var;
        if (og8Var != null) {
            this.j = true;
            a(og8Var);
        } else if (this.j) {
            this.j = false;
            this.n = null;
            gl.Y2(this.b);
        }
        h();
    }

    public final void k(og8 og8Var) {
        fi8 a0 = og8Var != null ? og8Var.a.a0() : null;
        if (a0 == null) {
            h();
            return;
        }
        dy6 dy6Var = this.k;
        if (dy6Var != null) {
            cz6 cz6Var = dy6Var.a;
            cz6Var.t();
            if (cz6Var.t.a == a0) {
                return;
            }
        }
        h();
        try {
            xx6 xx6Var = new xx6(this.b, a0);
            xx6Var.c = "utils-pip-media-session";
            this.k = xx6Var.a();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
