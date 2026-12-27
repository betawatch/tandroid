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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class i20 implements qf7 {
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

    public i20(Context context, l0 l0Var, c20 c20Var, AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = l0Var;
        this.w = c20Var;
        this.s = audioDeviceInfo;
        Handler handler = new Handler(ghe.B(), null);
        this.d = handler;
        this.e = new g20(this);
        this.f = new tl(this, (byte) 2);
        tq9 tq9Var = f20.e;
        String str = Build.MANUFACTURER;
        Uri uriFor = (str.equals("Amazon") || str.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.h = uriFor != null ? new h20(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    @Override // qf7
    public final boolean a() {
        return false;
    }

    @Override // qf7
    public final void b(w4b w4bVar, t7 t7Var) {
        boolean z = w4bVar != null;
        this.a = z;
        ((iu1) this.b).setCenterMenuVisible(z);
        ((nu1) this.c).d0(this.a);
    }

    @Override // qf7
    public final boolean c(t7 t7Var, RectF rectF) {
        ((nu1) this.c).g0(rectF);
        return true;
    }

    @Override // qf7
    public final boolean d() {
        return false;
    }

    public final void e(int i, String str, boolean z, Runnable runnable) {
        int i2;
        int i3;
        c8 c8Var = new c8(0, (krd) this.r, ((iu1) this.b).getContext(), false, false);
        c8Var.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        c8Var.setMinimumWidth(an.M(232.0f));
        c8Var.k(str, i, null);
        if (z) {
            i3 = ord.j7;
            i2 = i3;
        } else {
            i2 = ord.y8;
            i3 = ord.z8;
        }
        c8Var.c(i2, i3);
        c8Var.i(0.12f, z ? ord.j7 : ord.y8);
        c8Var.setOnClickListener(new pe1((Object) this, (Object) runnable, (byte) 2));
        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.s).a(c8Var, tzg.o(-1, 48));
    }

    @Override // qf7
    public final boolean f() {
        return true;
    }

    @Override // qf7
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // qf7
    public final int getButtonsGlassBackgroundColor() {
        return ((et1) this.n).l();
    }

    @Override // qf7
    public final wn0 getButtonsGlassColorProvider() {
        return (et1) this.n;
    }

    @Override // qf7
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // qf7
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // qf7
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // qf7
    public final wn0 getMenuGlassColorProvider() {
        return (wn0) this.h;
    }

    @Override // qf7
    public final View getMenuHostView() {
        return ((nu1) this.c).a.Y;
    }

    @Override // qf7
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // qf7
    public final View getMenuLiftedView() {
        return null;
    }

    @Override // qf7
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // qf7
    public final krd getMenuResourcesProvider() {
        return (krd) this.r;
    }

    @Override // qf7
    public final int getMenuRise() {
        return 0;
    }

    @Override // qf7
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // qf7
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // qf7
    public final View getMenuView() {
        return ((iu1) this.b).getContainer();
    }

    @Override // qf7
    public final w4b getOpenMenuOverlay() {
        if (this.a) {
            return (w4b) this.d;
        }
        return null;
    }

    @Override // qf7
    public final boolean h() {
        return true;
    }

    @Override // qf7
    public final boolean i() {
        return false;
    }

    @Override // qf7
    public final /* synthetic */ float j(RectF rectF) {
        qz6.a(this, rectF);
        return 0.0f;
    }

    @Override // qf7
    public final boolean k() {
        return true;
    }

    @Override // qf7
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override // qf7
    public final eo0 m(w4b w4bVar) {
        eo0 c = ((go0) this.e).c(w4bVar, null, false);
        c.q((wn0) this.h);
        g19.s(c, an.M(22.0f), 6.0f);
        return c;
    }

    @Override // qf7
    public final boolean n() {
        return false;
    }

    public final List o() {
        q7b q7bVar;
        if (Build.VERSION.SDK_INT >= 32 && (q7bVar = (q7b) this.n) != null) {
            return q7bVar.b();
        }
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    public final void p(f20 f20Var) {
        if (!this.a || f20Var.equals((f20) this.r)) {
            return;
        }
        this.r = f20Var;
        e70 e70Var = (e70) ((l0) this.c).b;
        e70Var.f();
        f20 f20Var2 = e70Var.g;
        if (f20Var2 == null || f20Var.equals(f20Var2)) {
            return;
        }
        e70Var.g = f20Var;
        el6 el6Var = e70Var.e;
        if (el6Var != null) {
            el6Var.e(-1, new yz((byte) 8));
        }
    }

    public final void q() {
        List o = o();
        Context context = (Context) this.b;
        c20 c20Var = (c20) this.w;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.s;
        tq9 tq9Var = f20.e;
        p(f20.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), c20Var, audioDeviceInfo, o));
    }

    @Override // qf7
    public final void setMenuGlassFrostedProgress(float f) {
        cb5 cb5Var = (cb5) this.f;
        if (cb5Var != null) {
            cb5Var.l(f);
        }
    }

    public i20(iu1 iu1Var, nu1 nu1Var, w4b w4bVar, go0 go0Var, cb5 cb5Var, wn0 wn0Var, et1 et1Var, krd krdVar) {
        this.b = iu1Var;
        this.c = nu1Var;
        this.d = w4bVar;
        this.e = go0Var;
        this.f = cb5Var;
        this.h = wn0Var;
        this.n = et1Var;
        this.r = krdVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(iu1Var.getContext(), krdVar);
    }
}
