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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class i20 implements cf7 {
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
        Handler handler = new Handler(ufe.B(), null);
        this.d = handler;
        this.e = new g20(this);
        this.f = new tl(this, (byte) 2);
        up9 up9Var = f20.e;
        String str = Build.MANUFACTURER;
        Uri uriFor = (str.equals("Amazon") || str.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.h = uriFor != null ? new h20(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    @Override // cf7
    public final boolean a() {
        return false;
    }

    @Override // cf7
    public final void b(x3b x3bVar, t7 t7Var) {
        boolean z = x3bVar != null;
        this.a = z;
        ((hu1) this.b).setCenterMenuVisible(z);
        ((mu1) this.c).d0(this.a);
    }

    @Override // cf7
    public final boolean c(t7 t7Var, RectF rectF) {
        ((mu1) this.c).h0(rectF);
        return true;
    }

    @Override // cf7
    public final boolean d() {
        return false;
    }

    public final void e(int i, String str, boolean z, Runnable runnable) {
        int i2;
        int i3;
        c8 c8Var = new c8(0, (bqd) this.r, ((hu1) this.b).getContext(), false, false);
        c8Var.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        c8Var.setMinimumWidth(an.M(232.0f));
        c8Var.k(str, i, null);
        if (z) {
            i3 = fqd.j7;
            i2 = i3;
        } else {
            i2 = fqd.y8;
            i3 = fqd.z8;
        }
        c8Var.c(i2, i3);
        c8Var.i(0.12f, z ? fqd.j7 : fqd.y8);
        c8Var.setOnClickListener(new oe1((Object) this, (Object) runnable, (byte) 2));
        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.s).a(c8Var, hyg.o(-1, 48));
    }

    @Override // cf7
    public final boolean f() {
        return true;
    }

    @Override // cf7
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // cf7
    public final int getButtonsGlassBackgroundColor() {
        return ((dt1) this.n).l();
    }

    @Override // cf7
    public final wn0 getButtonsGlassColorProvider() {
        return (dt1) this.n;
    }

    @Override // cf7
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // cf7
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // cf7
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // cf7
    public final wn0 getMenuGlassColorProvider() {
        return (wn0) this.h;
    }

    @Override // cf7
    public final View getMenuHostView() {
        return ((mu1) this.c).a.Y;
    }

    @Override // cf7
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // cf7
    public final View getMenuLiftedView() {
        return null;
    }

    @Override // cf7
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // cf7
    public final bqd getMenuResourcesProvider() {
        return (bqd) this.r;
    }

    @Override // cf7
    public final int getMenuRise() {
        return 0;
    }

    @Override // cf7
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // cf7
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // cf7
    public final View getMenuView() {
        return ((hu1) this.b).getContainer();
    }

    @Override // cf7
    public final x3b getOpenMenuOverlay() {
        if (this.a) {
            return (x3b) this.d;
        }
        return null;
    }

    @Override // cf7
    public final boolean h() {
        return true;
    }

    @Override // cf7
    public final boolean i() {
        return false;
    }

    @Override // cf7
    public final /* synthetic */ float j(RectF rectF) {
        cz6.a(this, rectF);
        return 0.0f;
    }

    @Override // cf7
    public final boolean k() {
        return true;
    }

    @Override // cf7
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override // cf7
    public final eo0 m(x3b x3bVar) {
        eo0 c = ((go0) this.e).c(x3bVar, null, false);
        c.q((wn0) this.h);
        g09.s(c, an.M(22.0f), 6.0f);
        return c;
    }

    @Override // cf7
    public final boolean n() {
        return false;
    }

    public final List o() {
        r6b r6bVar;
        if (Build.VERSION.SDK_INT >= 32 && (r6bVar = (r6b) this.n) != null) {
            return r6bVar.b();
        }
        uv4 uv4Var = r06.b;
        return up9.e;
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
        cl6 cl6Var = e70Var.e;
        if (cl6Var != null) {
            cl6Var.e(-1, new yz((byte) 8));
        }
    }

    public final void q() {
        List o = o();
        Context context = (Context) this.b;
        c20 c20Var = (c20) this.w;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.s;
        up9 up9Var = f20.e;
        p(f20.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), c20Var, audioDeviceInfo, o));
    }

    @Override // cf7
    public final void setMenuGlassFrostedProgress(float f) {
        bb5 bb5Var = (bb5) this.f;
        if (bb5Var != null) {
            bb5Var.l(f);
        }
    }

    public i20(hu1 hu1Var, mu1 mu1Var, x3b x3bVar, go0 go0Var, bb5 bb5Var, wn0 wn0Var, dt1 dt1Var, bqd bqdVar) {
        this.b = hu1Var;
        this.c = mu1Var;
        this.d = x3bVar;
        this.e = go0Var;
        this.f = bb5Var;
        this.h = wn0Var;
        this.n = dt1Var;
        this.r = bqdVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(hu1Var.getContext(), bqdVar);
    }
}
