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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class sqb {
    public final bf3 a;
    public LaunchActivity b;
    public vqb c;
    public r86 d;
    public dn8 e;
    public dn8 f;
    public en8 g;
    public View h;
    public boolean i;
    public boolean j;
    public z27 k;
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

    public sqb(bf3 bf3Var) {
        this.a = bf3Var;
    }

    public final void a(dn8 dn8Var) {
        PictureInPictureParams b = b(dn8Var);
        String str = this.r;
        if (str == null || !str.equals(this.n)) {
            this.n = this.r;
            bm.t3(this.b, b);
        }
    }

    public final PictureInPictureParams b(dn8 dn8Var) {
        PictureInPictureParams.Builder c = al.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int U0 = dn8Var.a.U0();
        an8 an8Var = dn8Var.a;
        int R1 = an8Var.R1();
        if (U0 > 0 && R1 > 0) {
            float f = U0 / R1;
            Rational rational = f < 0.45f ? new Rational(45, 100) : f > 2.35f ? new Rational(ov7.K3, 100) : new Rational(U0, R1);
            c.setAspectRatio(rational);
            sb.append(rational);
        }
        byte b = dn8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(dn8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        an8Var.m2(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            zm8 zm8Var = (zm8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) zm8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, zm8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, zm8Var.b);
            String str = zm8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(zm8Var.d);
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
            if (i4 >= 31 && dn8Var.c != 2) {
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
        vqb vqbVar = this.c;
        if (vqbVar != null) {
            bm.E2(vqbVar);
            this.c = null;
        }
        r86 r86Var = this.d;
        if (r86Var != null) {
            r86Var.a();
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
        r86 r86Var;
        vqb vqbVar;
        rp4 rp4Var;
        dn8 dn8Var = this.f;
        en8 en8Var = this.g;
        View view = this.h;
        bf3.h("system: exit to app");
        if (dn8Var != null && view == null && en8Var != null && dn8Var.d != 1 && en8Var.isAvailable()) {
            try {
                bitmap = en8Var.getBitmap();
            } catch (Throwable th) {
                zf4.g(th, true);
            }
            this.f = null;
            this.g = null;
            this.h = null;
            this.i = false;
            this.o = false;
            r86Var = this.d;
            if (r86Var != null) {
                r86Var.b(false);
            }
            vqbVar = this.c;
            if (vqbVar != null) {
                vqbVar.a(null, null);
            }
            bf3 bf3Var = this.a;
            if (dn8Var != null) {
                an8 an8Var = dn8Var.a;
                if (view != null) {
                    dn8Var.c = dn8Var.d;
                    an8Var.o(view);
                    an8Var.s0(view);
                    bf3Var.d();
                    return;
                }
                if (en8Var != null) {
                    if (dn8Var.d != 1 || (rp4Var = dn8Var.e) == null) {
                        dn8Var.c = (byte) 0;
                        SurfaceTexture surfaceTexture = en8Var.a;
                        en8Var.a = null;
                        if (surfaceTexture == null && Build.VERSION.SDK_INT >= 26) {
                            surfaceTexture = al.d();
                        }
                        if (surfaceTexture != null) {
                            an8Var.y(surfaceTexture, bitmap);
                        }
                    } else {
                        dn8Var.c = (byte) 1;
                        rp4Var.l = en8Var;
                        bm.E2(en8Var);
                        rp4Var.k.addView(en8Var, 0, x2f.c(-1.0f, -1));
                        rp4Var.a();
                        rp4Var.l();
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
        r86Var = this.d;
        if (r86Var != null) {
        }
        vqbVar = this.c;
        if (vqbVar != null) {
        }
        bf3 bf3Var2 = this.a;
        if (dn8Var != null) {
        }
        bf3Var2.d();
    }

    public final boolean e(dn8 dn8Var, Rect rect) {
        if (this.b != null) {
            if (dn8Var.g()) {
                rp4 rp4Var = dn8Var.e;
                RectF rectF = this.l;
                rp4Var.g(rectF);
                rectF.round(rect);
            } else {
                dn8Var.a.p0(rect);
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
        dn8 dn8Var;
        if (Build.VERSION.SDK_INT >= 35 && zs8.B(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (dn8Var = this.e) != null) {
            i(dn8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b == null || (i = Build.VERSION.SDK_INT) < 26 || i >= 31 || this.f != null) {
            return;
        }
        j();
        dn8 dn8Var = this.e;
        if (dn8Var != null) {
            PictureInPictureParams b = b(dn8Var);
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
        z27 z27Var = this.k;
        if (z27Var != null) {
            try {
                synchronized (z27.c) {
                    z27.d.remove(z27Var.a.i);
                }
                z27Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(dn8 dn8Var) {
        rp4 rp4Var;
        if (this.c == null || this.b == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("system: start enter, from state ");
        byte b = dn8Var.c;
        an8 an8Var = dn8Var.a;
        sb.append((int) b);
        bf3.h(sb.toString());
        Rect rect = new Rect();
        if (!e(dn8Var, rect)) {
            rect.setEmpty();
        }
        this.f = dn8Var;
        en8 en8Var = null;
        this.e = null;
        this.o = true;
        dn8Var.d = dn8Var.c;
        View r0 = dn8Var.e == null ? an8Var.r0(this.b) : null;
        boolean z = r0 != null && rect.isEmpty();
        r86 r86Var = this.d;
        if (r86Var != null && !z) {
            r86Var.b(true);
        }
        if (r0 != null) {
            if (z) {
                r0.setVisibility(4);
            }
            this.c.a(r0, rect);
            an8Var.K1(r0);
        } else if (dn8Var.c != 1 || (rp4Var = dn8Var.e) == null) {
            en8Var = new en8(this.b);
            this.c.a(en8Var, rect);
            an8Var.K0(en8Var);
        } else {
            en8 en8Var2 = rp4Var.l;
            rp4Var.l = null;
            rp4Var.d();
            rp4Var.m();
            if (en8Var2 != null) {
                bm.E2(en8Var2);
            }
            this.c.a(en8Var2, rect);
            en8Var = en8Var2;
        }
        this.c.bringToFront();
        this.g = en8Var;
        this.h = r0;
        dn8Var.c = (byte) 2;
        k(dn8Var);
    }

    public final void j() {
        dn8 dn8Var;
        rp4 rp4Var;
        LaunchActivity launchActivity = this.b;
        if (launchActivity == null || Build.VERSION.SDK_INT < 26) {
            return;
        }
        dn8 dn8Var2 = this.f;
        if (dn8Var2 != null) {
            if (!this.o) {
                a(dn8Var2);
            }
            k(this.f);
            return;
        }
        if (!t6f.a(launchActivity) || Settings.canDrawOverlays(this.b)) {
            dn8Var = null;
        } else {
            ArrayList arrayList = (ArrayList) this.a.c;
            int size = arrayList.size() - 1;
            while (true) {
                if (size >= 0) {
                    dn8Var = (dn8) arrayList.get(size);
                    boolean z = dn8Var.a.L0() != 1;
                    an8 an8Var = dn8Var.a;
                    if (z && dn8Var.c == 0 && an8Var.E0() == null && an8Var.J0() && an8Var.d1()) {
                        break;
                    } else {
                        size--;
                    }
                } else {
                    dn8Var = null;
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        dn8 dn8Var3 = (dn8) arrayList.get(size2);
                        boolean z2 = dn8Var3.a.L0() != 1;
                        an8 an8Var2 = dn8Var3.a;
                        if (z2 && dn8Var3.c == 1 && an8Var2.d1() && ((rp4Var = dn8Var3.e) == null ? !(!dn8Var3.g || dn8Var3.h) : !(rp4Var.g || rp4Var.m != null)) && (dn8Var == null || an8Var2.v() > dn8Var.a.v())) {
                            dn8Var = dn8Var3;
                        }
                    }
                    if (dn8Var == null) {
                        for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                            dn8 dn8Var4 = (dn8) arrayList.get(size3);
                            boolean z3 = dn8Var4.a.L0() != 1;
                            an8 an8Var3 = dn8Var4.a;
                            if (z3 && dn8Var4.c == 0 && an8Var3.r1() && an8Var3.d1() && (dn8Var == null || an8Var3.v() > dn8Var.a.v())) {
                                dn8Var = dn8Var4;
                            }
                        }
                    }
                }
            }
        }
        this.e = dn8Var;
        if (dn8Var != null) {
            this.j = true;
            a(dn8Var);
        } else if (this.j) {
            this.j = false;
            this.n = null;
            bm.a3(this.b);
        }
        h();
    }

    public final void k(dn8 dn8Var) {
        uo8 m1 = dn8Var != null ? dn8Var.a.m1() : null;
        if (m1 == null) {
            h();
            return;
        }
        z27 z27Var = this.k;
        if (z27Var != null) {
            a47 a47Var = z27Var.a;
            a47Var.t();
            if (a47Var.t.a == m1) {
                return;
            }
        }
        h();
        try {
            t27 t27Var = new t27(this.b, m1);
            t27Var.c = "utils-pip-media-session";
            this.k = t27Var.a();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
