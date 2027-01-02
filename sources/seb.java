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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class seb {
    public final cc3 a;
    public LaunchActivity b;
    public veb c;
    public n36 d;
    public bh8 e;
    public bh8 f;
    public ch8 g;
    public View h;
    public boolean i;
    public boolean j;
    public gy6 k;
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
    public final il v = new il(this, 13);

    public seb(cc3 cc3Var) {
        this.a = cc3Var;
    }

    public final void a(bh8 bh8Var) {
        PictureInPictureParams b = b(bh8Var);
        String str = this.r;
        if (str == null || !str.equals(this.n)) {
            this.n = this.r;
            pm.v3(this.b, b);
        }
    }

    public final PictureInPictureParams b(bh8 bh8Var) {
        PictureInPictureParams.Builder c = ol.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int Q = bh8Var.a.Q();
        yg8 yg8Var = bh8Var.a;
        int f0 = yg8Var.f0();
        if (Q > 0 && f0 > 0) {
            float f = Q / f0;
            Rational rational = f < 0.45f ? new Rational(45, 100) : f > 2.35f ? new Rational(jq7.K3, 100) : new Rational(Q, f0);
            c.setAspectRatio(rational);
            sb.append(rational);
        }
        byte b = bh8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(bh8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        yg8Var.j0(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            xg8 xg8Var = (xg8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) xg8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, xg8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, xg8Var.b);
            String str = xg8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(xg8Var.d);
            arrayList.add(remoteAction);
        }
        arrayList2.clear();
        if (!arrayList.isEmpty() && !this.u) {
            this.u = true;
            IntentFilter intentFilter = new IntentFilter("org.telegram.utils.pip.ACTION");
            int i2 = Build.VERSION.SDK_INT;
            LaunchActivity launchActivity = this.b;
            il ilVar = this.v;
            if (i2 >= 33) {
                launchActivity.registerReceiver(ilVar, intentFilter, 4);
            } else {
                launchActivity.registerReceiver(ilVar, intentFilter);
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
            if (i4 >= 31 && bh8Var.c != 2) {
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
                xc4.g(e, true);
            }
        }
        veb vebVar = this.c;
        if (vebVar != null) {
            pm.F2(vebVar);
            this.c = null;
        }
        n36 n36Var = this.d;
        if (n36Var != null) {
            n36Var.a();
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
        n36 n36Var;
        veb vebVar;
        jm4 jm4Var;
        bh8 bh8Var = this.f;
        ch8 ch8Var = this.g;
        View view = this.h;
        cc3.d("system: exit to app");
        if (bh8Var != null && view == null && ch8Var != null && bh8Var.d != 1 && ch8Var.isAvailable()) {
            try {
                bitmap = ch8Var.getBitmap();
            } catch (Throwable th) {
                xc4.g(th, true);
            }
            this.f = null;
            this.g = null;
            this.h = null;
            this.i = false;
            this.o = false;
            n36Var = this.d;
            if (n36Var != null) {
                n36Var.b(false);
            }
            vebVar = this.c;
            if (vebVar != null) {
                vebVar.a(null, null);
            }
            cc3 cc3Var = this.a;
            if (bh8Var != null) {
                yg8 yg8Var = bh8Var.a;
                if (view != null) {
                    bh8Var.c = bh8Var.d;
                    yg8Var.p(view);
                    yg8Var.E(view);
                    cc3Var.c();
                    return;
                }
                if (ch8Var != null) {
                    if (bh8Var.d != 1 || (jm4Var = bh8Var.e) == null) {
                        bh8Var.c = (byte) 0;
                        SurfaceTexture surfaceTexture = ch8Var.a;
                        ch8Var.a = null;
                        if (surfaceTexture == null && Build.VERSION.SDK_INT >= 26) {
                            surfaceTexture = ol.d();
                        }
                        if (surfaceTexture != null) {
                            yg8Var.s(surfaceTexture, bitmap);
                        }
                    } else {
                        bh8Var.c = (byte) 1;
                        jm4Var.m = ch8Var;
                        pm.F2(ch8Var);
                        jm4Var.l.addView(ch8Var, 0, f2i.c(-1.0f, -1));
                        jm4Var.a();
                        jm4Var.l();
                    }
                    cc3Var.c();
                    return;
                }
            }
            cc3Var.c();
        }
        bitmap = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = false;
        this.o = false;
        n36Var = this.d;
        if (n36Var != null) {
        }
        vebVar = this.c;
        if (vebVar != null) {
        }
        cc3 cc3Var2 = this.a;
        if (bh8Var != null) {
        }
        cc3Var2.c();
    }

    public final boolean e(bh8 bh8Var, Rect rect) {
        if (this.b != null) {
            if (bh8Var.g()) {
                jm4 jm4Var = bh8Var.e;
                RectF rectF = this.l;
                jm4Var.g(rectF);
                rectF.round(rect);
            } else {
                bh8Var.a.C(rect);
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
        bh8 bh8Var;
        if (Build.VERSION.SDK_INT >= 35 && qm8.B(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (bh8Var = this.e) != null) {
            i(bh8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b == null || (i = Build.VERSION.SDK_INT) < 26 || i >= 31 || this.f != null) {
            return;
        }
        j();
        bh8 bh8Var = this.e;
        if (bh8Var != null) {
            PictureInPictureParams b = b(bh8Var);
            i(this.e);
            try {
                if (this.b.enterPictureInPictureMode(b)) {
                    return;
                }
                d();
            } catch (Exception e) {
                xc4.g(e, true);
                d();
            }
        }
    }

    public final void h() {
        gy6 gy6Var = this.k;
        if (gy6Var != null) {
            try {
                synchronized (gy6.c) {
                    gy6.d.remove(gy6Var.a.i);
                }
                gy6Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(bh8 bh8Var) {
        jm4 jm4Var;
        if (this.c == null || this.b == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("system: start enter, from state ");
        byte b = bh8Var.c;
        yg8 yg8Var = bh8Var.a;
        sb.append((int) b);
        cc3.d(sb.toString());
        Rect rect = new Rect();
        if (!e(bh8Var, rect)) {
            rect.setEmpty();
        }
        this.f = bh8Var;
        ch8 ch8Var = null;
        this.e = null;
        this.o = true;
        bh8Var.d = bh8Var.c;
        View D = bh8Var.e == null ? yg8Var.D(this.b) : null;
        boolean z = D != null && rect.isEmpty();
        n36 n36Var = this.d;
        if (n36Var != null && !z) {
            n36Var.b(true);
        }
        if (D != null) {
            if (z) {
                D.setVisibility(4);
            }
            this.c.a(D, rect);
            yg8Var.a0(D);
        } else if (bh8Var.c != 1 || (jm4Var = bh8Var.e) == null) {
            ch8Var = new ch8(this.b);
            this.c.a(ch8Var, rect);
            yg8Var.L(ch8Var);
        } else {
            ch8 ch8Var2 = jm4Var.m;
            jm4Var.m = null;
            jm4Var.d();
            jm4Var.m();
            if (ch8Var2 != null) {
                pm.F2(ch8Var2);
            }
            this.c.a(ch8Var2, rect);
            ch8Var = ch8Var2;
        }
        this.c.bringToFront();
        this.g = ch8Var;
        this.h = D;
        bh8Var.c = (byte) 2;
        k(bh8Var);
    }

    public final void j() {
        bh8 bh8Var;
        jm4 jm4Var;
        LaunchActivity launchActivity = this.b;
        if (launchActivity == null || Build.VERSION.SDK_INT < 26) {
            return;
        }
        bh8 bh8Var2 = this.f;
        if (bh8Var2 != null) {
            if (!this.o) {
                a(bh8Var2);
            }
            k(this.f);
            return;
        }
        if (!w6i.a(launchActivity) || Settings.canDrawOverlays(this.b)) {
            bh8Var = null;
        } else {
            ArrayList arrayList = (ArrayList) this.a.c;
            int size = arrayList.size() - 1;
            while (true) {
                if (size >= 0) {
                    bh8Var = (bh8) arrayList.get(size);
                    boolean z = bh8Var.a.M() != 1;
                    yg8 yg8Var = bh8Var.a;
                    if (z && bh8Var.c == 0 && yg8Var.H() == null && yg8Var.K() && yg8Var.S()) {
                        break;
                    } else {
                        size--;
                    }
                } else {
                    bh8Var = null;
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        bh8 bh8Var3 = (bh8) arrayList.get(size2);
                        boolean z2 = bh8Var3.a.M() != 1;
                        yg8 yg8Var2 = bh8Var3.a;
                        if (z2 && bh8Var3.c == 1 && yg8Var2.S() && ((jm4Var = bh8Var3.e) == null ? !(!bh8Var3.g || bh8Var3.h) : !(jm4Var.h || jm4Var.n != null)) && (bh8Var == null || yg8Var2.r() > bh8Var.a.r())) {
                            bh8Var = bh8Var3;
                        }
                    }
                    if (bh8Var == null) {
                        for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                            bh8 bh8Var4 = (bh8) arrayList.get(size3);
                            boolean z3 = bh8Var4.a.M() != 1;
                            yg8 yg8Var3 = bh8Var4.a;
                            if (z3 && bh8Var4.c == 0 && yg8Var3.W() && yg8Var3.S() && (bh8Var == null || yg8Var3.r() > bh8Var.a.r())) {
                                bh8Var = bh8Var4;
                            }
                        }
                    }
                }
            }
        }
        this.e = bh8Var;
        if (bh8Var != null) {
            this.j = true;
            a(bh8Var);
        } else if (this.j) {
            this.j = false;
            this.n = null;
            pm.c3(this.b);
        }
        h();
    }

    public final void k(bh8 bh8Var) {
        ti8 V = bh8Var != null ? bh8Var.a.V() : null;
        if (V == null) {
            h();
            return;
        }
        gy6 gy6Var = this.k;
        if (gy6Var != null) {
            gz6 gz6Var = gy6Var.a;
            gz6Var.t();
            if (gz6Var.t.a == V) {
                return;
            }
        }
        h();
        try {
            ay6 ay6Var = new ay6(this.b, V);
            ay6Var.c = "utils-pip-media-session";
            this.k = ay6Var.a();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
