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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class pob {
    public final ke3 a;
    public LaunchActivity b;
    public sob c;
    public q66 d;
    public gl8 e;
    public gl8 f;
    public hl8 g;
    public View h;
    public boolean i;
    public boolean j;
    public n17 k;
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
    public final ok v = new ok(this, 13);

    public pob(ke3 ke3Var) {
        this.a = ke3Var;
    }

    public final void a(gl8 gl8Var) {
        PictureInPictureParams b = b(gl8Var);
        String str = this.r;
        if (str == null || !str.equals(this.n)) {
            this.n = this.r;
            ul.s3(this.b, b);
        }
    }

    public final PictureInPictureParams b(gl8 gl8Var) {
        PictureInPictureParams.Builder c = uk.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int Z = gl8Var.a.Z();
        dl8 dl8Var = gl8Var.a;
        int x0 = dl8Var.x0();
        if (Z > 0 && x0 > 0) {
            float f = Z / x0;
            Rational rational = f < 0.45f ? new Rational(45, 100) : f > 2.35f ? new Rational(yt7.K3, 100) : new Rational(Z, x0);
            c.setAspectRatio(rational);
            sb.append(rational);
        }
        byte b = gl8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(gl8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        dl8Var.A0(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            cl8 cl8Var = (cl8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) cl8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, cl8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, cl8Var.b);
            String str = cl8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(cl8Var.d);
            arrayList.add(remoteAction);
        }
        arrayList2.clear();
        if (!arrayList.isEmpty() && !this.u) {
            this.u = true;
            IntentFilter intentFilter = new IntentFilter("org.telegram.utils.pip.ACTION");
            int i2 = Build.VERSION.SDK_INT;
            LaunchActivity launchActivity = this.b;
            ok okVar = this.v;
            if (i2 >= 33) {
                launchActivity.registerReceiver(okVar, intentFilter, 4);
            } else {
                launchActivity.registerReceiver(okVar, intentFilter);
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
            if (i4 >= 31 && gl8Var.c != 2) {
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
                if4.g(e, true);
            }
        }
        sob sobVar = this.c;
        if (sobVar != null) {
            ul.D2(sobVar);
            this.c = null;
        }
        q66 q66Var = this.d;
        if (q66Var != null) {
            q66Var.a();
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
        q66 q66Var;
        sob sobVar;
        ap4 ap4Var;
        gl8 gl8Var = this.f;
        hl8 hl8Var = this.g;
        View view = this.h;
        ke3.e("system: exit to app");
        if (gl8Var != null && view == null && hl8Var != null && gl8Var.d != 1 && hl8Var.isAvailable()) {
            try {
                bitmap = hl8Var.getBitmap();
            } catch (Throwable th) {
                if4.g(th, true);
            }
            this.f = null;
            this.g = null;
            this.h = null;
            this.i = false;
            this.o = false;
            q66Var = this.d;
            if (q66Var != null) {
                q66Var.b(false);
            }
            sobVar = this.c;
            if (sobVar != null) {
                sobVar.a(null, null);
            }
            ke3 ke3Var = this.a;
            if (gl8Var != null) {
                dl8 dl8Var = gl8Var.a;
                if (view != null) {
                    gl8Var.c = gl8Var.d;
                    dl8Var.l(view);
                    dl8Var.P(view);
                    ke3Var.d();
                    return;
                }
                if (hl8Var != null) {
                    if (gl8Var.d != 1 || (ap4Var = gl8Var.e) == null) {
                        gl8Var.c = (byte) 0;
                        SurfaceTexture surfaceTexture = hl8Var.a;
                        hl8Var.a = null;
                        if (surfaceTexture == null && Build.VERSION.SDK_INT >= 26) {
                            surfaceTexture = uk.d();
                        }
                        if (surfaceTexture != null) {
                            dl8Var.t(surfaceTexture, bitmap);
                        }
                    } else {
                        gl8Var.c = (byte) 1;
                        ap4Var.l = hl8Var;
                        ul.D2(hl8Var);
                        ap4Var.k.addView(hl8Var, 0, n0f.c(-1.0f, -1));
                        ap4Var.a();
                        ap4Var.l();
                    }
                    ke3Var.d();
                    return;
                }
            }
            ke3Var.d();
        }
        bitmap = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = false;
        this.o = false;
        q66Var = this.d;
        if (q66Var != null) {
        }
        sobVar = this.c;
        if (sobVar != null) {
        }
        ke3 ke3Var2 = this.a;
        if (gl8Var != null) {
        }
        ke3Var2.d();
    }

    public final boolean e(gl8 gl8Var, Rect rect) {
        if (this.b != null) {
            if (gl8Var.g()) {
                ap4 ap4Var = gl8Var.e;
                RectF rectF = this.l;
                ap4Var.g(rectF);
                rectF.round(rect);
            } else {
                gl8Var.a.N(rect);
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
        gl8 gl8Var;
        if (Build.VERSION.SDK_INT >= 35 && er8.A(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (gl8Var = this.e) != null) {
            i(gl8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b == null || (i = Build.VERSION.SDK_INT) < 26 || i >= 31 || this.f != null) {
            return;
        }
        j();
        gl8 gl8Var = this.e;
        if (gl8Var != null) {
            PictureInPictureParams b = b(gl8Var);
            i(this.e);
            try {
                if (this.b.enterPictureInPictureMode(b)) {
                    return;
                }
                d();
            } catch (Exception e) {
                if4.g(e, true);
                d();
            }
        }
    }

    public final void h() {
        n17 n17Var = this.k;
        if (n17Var != null) {
            try {
                synchronized (n17.c) {
                    n17.d.remove(n17Var.a.i);
                }
                n17Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(gl8 gl8Var) {
        ap4 ap4Var;
        if (this.c == null || this.b == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("system: start enter, from state ");
        byte b = gl8Var.c;
        dl8 dl8Var = gl8Var.a;
        sb.append((int) b);
        ke3.e(sb.toString());
        Rect rect = new Rect();
        if (!e(gl8Var, rect)) {
            rect.setEmpty();
        }
        this.f = gl8Var;
        hl8 hl8Var = null;
        this.e = null;
        this.o = true;
        gl8Var.d = gl8Var.c;
        View O = gl8Var.e == null ? dl8Var.O(this.b) : null;
        boolean z = O != null && rect.isEmpty();
        q66 q66Var = this.d;
        if (q66Var != null && !z) {
            q66Var.b(true);
        }
        if (O != null) {
            if (z) {
                O.setVisibility(4);
            }
            this.c.a(O, rect);
            dl8Var.t0(O);
        } else if (gl8Var.c != 1 || (ap4Var = gl8Var.e) == null) {
            hl8Var = new hl8(this.b);
            this.c.a(hl8Var, rect);
            dl8Var.V(hl8Var);
        } else {
            hl8 hl8Var2 = ap4Var.l;
            ap4Var.l = null;
            ap4Var.d();
            ap4Var.m();
            if (hl8Var2 != null) {
                ul.D2(hl8Var2);
            }
            this.c.a(hl8Var2, rect);
            hl8Var = hl8Var2;
        }
        this.c.bringToFront();
        this.g = hl8Var;
        this.h = O;
        gl8Var.c = (byte) 2;
        k(gl8Var);
    }

    public final void j() {
        gl8 gl8Var;
        ap4 ap4Var;
        LaunchActivity launchActivity = this.b;
        if (launchActivity == null || Build.VERSION.SDK_INT < 26) {
            return;
        }
        gl8 gl8Var2 = this.f;
        if (gl8Var2 != null) {
            if (!this.o) {
                a(gl8Var2);
            }
            k(this.f);
            return;
        }
        if (!j4f.a(launchActivity) || Settings.canDrawOverlays(this.b)) {
            gl8Var = null;
        } else {
            ArrayList arrayList = (ArrayList) this.a.c;
            int size = arrayList.size() - 1;
            while (true) {
                if (size >= 0) {
                    gl8Var = (gl8) arrayList.get(size);
                    boolean z = gl8Var.a.W() != 1;
                    dl8 dl8Var = gl8Var.a;
                    if (z && gl8Var.c == 0 && dl8Var.T() == null && dl8Var.U() && dl8Var.d0()) {
                        break;
                    } else {
                        size--;
                    }
                } else {
                    gl8Var = null;
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        gl8 gl8Var3 = (gl8) arrayList.get(size2);
                        boolean z2 = gl8Var3.a.W() != 1;
                        dl8 dl8Var2 = gl8Var3.a;
                        if (z2 && gl8Var3.c == 1 && dl8Var2.d0() && ((ap4Var = gl8Var3.e) == null ? !(!gl8Var3.g || gl8Var3.h) : !(ap4Var.g || ap4Var.m != null)) && (gl8Var == null || dl8Var2.q() > gl8Var.a.q())) {
                            gl8Var = gl8Var3;
                        }
                    }
                    if (gl8Var == null) {
                        for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                            gl8 gl8Var4 = (gl8) arrayList.get(size3);
                            boolean z3 = gl8Var4.a.W() != 1;
                            dl8 dl8Var3 = gl8Var4.a;
                            if (z3 && gl8Var4.c == 0 && dl8Var3.k0() && dl8Var3.d0() && (gl8Var == null || dl8Var3.q() > gl8Var.a.q())) {
                                gl8Var = gl8Var4;
                            }
                        }
                    }
                }
            }
        }
        this.e = gl8Var;
        if (gl8Var != null) {
            this.j = true;
            a(gl8Var);
        } else if (this.j) {
            this.j = false;
            this.n = null;
            ul.Z2(this.b);
        }
        h();
    }

    public final void k(gl8 gl8Var) {
        xm8 i0 = gl8Var != null ? gl8Var.a.i0() : null;
        if (i0 == null) {
            h();
            return;
        }
        n17 n17Var = this.k;
        if (n17Var != null) {
            m27 m27Var = n17Var.a;
            m27Var.t();
            if (m27Var.t.a == i0) {
                return;
            }
        }
        h();
        try {
            h17 h17Var = new h17(this.b, i0);
            h17Var.c = "utils-pip-media-session";
            this.k = h17Var.a();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
