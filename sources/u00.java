// default package

import android.content.Context;
import android.content.IntentFilter;
import android.graphics.RectF;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.provider.Settings;
import android.view.View;
import java.util.List;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class u00 implements n67 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public Object n;
    public Object r;
    public Object s;
    public Object w;

    public u00(Context context, m0 m0Var, o00 o00Var, AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = m0Var;
        this.w = o00Var;
        this.s = audioDeviceInfo;
        Handler handler = new Handler(hic.z(), null);
        this.d = handler;
        this.e = new s00(this);
        this.f = new ik(this, (byte) 2);
        te9 te9Var = r00.e;
        String str = Build.MANUFACTURER;
        Uri uriFor = (str.equals("Amazon") || str.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.h = uriFor != null ? new t00(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    @Override // n67
    public final boolean a() {
        return false;
    }

    @Override // n67
    public final void b(kra kraVar, r7 r7Var) {
        boolean z = kraVar != null;
        this.a = z;
        ((ss1) this.b).setCenterMenuVisible(z);
        ((ys1) this.c).v(this.a);
    }

    @Override // n67
    public final boolean c(r7 r7Var, RectF rectF) {
        ((ys1) this.c).z(rectF);
        return true;
    }

    @Override // n67
    public final boolean d() {
        return true;
    }

    @Override // n67
    public final boolean e(r7 r7Var) {
        return false;
    }

    public final void f(int i, String str, boolean z, Runnable runnable) {
        int i2;
        int i3;
        a8 a8Var = new a8(0, (stb) this.r, ((ss1) this.b).getContext(), false, false);
        a8Var.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
        a8Var.setMinimumWidth(pl.M(232.0f));
        a8Var.j(str, i, null);
        if (z) {
            i3 = wtb.p7;
            i2 = i3;
        } else {
            i2 = wtb.E8;
            i3 = wtb.F8;
        }
        a8Var.c(i2, i3);
        a8Var.h(0.12f, z ? wtb.p7 : wtb.E8);
        a8Var.setOnClickListener(new sc1((Object) this, (Object) runnable, (byte) 2));
        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.s).a(a8Var, sye.o(-1, 48));
    }

    @Override // n67
    public final boolean g() {
        return true;
    }

    @Override // n67
    public final int getButtonsGlassBackgroundColor() {
        return ((mr1) this.n).Q1();
    }

    @Override // n67
    public final zl0 getButtonsGlassColorProvider() {
        return (mr1) this.n;
    }

    @Override // n67
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // n67
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // n67
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // n67
    public final zl0 getMenuGlassColorProvider() {
        return (zl0) this.h;
    }

    @Override // n67
    public final View getMenuHostView() {
        return ((ys1) this.c).a.U;
    }

    @Override // n67
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // n67
    public final stb getMenuResourcesProvider() {
        return (stb) this.r;
    }

    @Override // n67
    public final int getMenuRise() {
        return 0;
    }

    @Override // n67
    public final View getMenuView() {
        return ((ss1) this.b).getContainer();
    }

    @Override // n67
    public final kra getOpenMenuOverlay() {
        if (this.a) {
            return (kra) this.d;
        }
        return null;
    }

    @Override // n67
    public final boolean h() {
        return false;
    }

    @Override // n67
    public final boolean i() {
        return true;
    }

    @Override // n67
    public final boolean j(r7 r7Var) {
        return true;
    }

    @Override // n67
    public final hm0 k(kra kraVar) {
        hm0 c = ((jm0) this.e).c(kraVar, null, false);
        c.q((zl0) this.h);
        op8.r(c, pl.M(22.0f), 6.0f);
        return c;
    }

    @Override // n67
    public final boolean l() {
        return false;
    }

    public final List m() {
        fua fuaVar;
        if (Build.VERSION.SDK_INT >= 32 && (fuaVar = (fua) this.n) != null) {
            return fuaVar.b();
        }
        is5 is5Var = ks5.b;
        return te9.e;
    }

    public final void n(r00 r00Var) {
        if (!this.a || r00Var.equals((r00) this.r)) {
            return;
        }
        this.r = r00Var;
        k50 k50Var = (k50) ((m0) this.c).b;
        k50Var.f();
        r00 r00Var2 = k50Var.g;
        if (r00Var2 == null || r00Var.equals(r00Var2)) {
            return;
        }
        k50Var.g = r00Var;
        dc6 dc6Var = k50Var.e;
        if (dc6Var != null) {
            dc6Var.e(-1, new w00((byte) 6));
        }
    }

    public final void o() {
        List m = m();
        Context context = (Context) this.b;
        o00 o00Var = (o00) this.w;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.s;
        te9 te9Var = r00.e;
        n(r00.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), o00Var, audioDeviceInfo, m));
    }

    @Override // n67
    public final void setMenuGlassFrostedProgress(float f) {
        a35 a35Var = (a35) this.f;
        if (a35Var != null) {
            a35Var.k(f);
        }
    }

    public u00(ss1 ss1Var, ys1 ys1Var, kra kraVar, jm0 jm0Var, a35 a35Var, zl0 zl0Var, mr1 mr1Var, stb stbVar) {
        this.b = ss1Var;
        this.c = ys1Var;
        this.d = kraVar;
        this.e = jm0Var;
        this.f = a35Var;
        this.h = zl0Var;
        this.n = mr1Var;
        this.r = stbVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ss1Var.getContext(), stbVar);
    }
}
