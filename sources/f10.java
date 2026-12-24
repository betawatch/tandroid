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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class f10 implements y97 {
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

    public f10(Context context, m0 m0Var, z00 z00Var, AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = m0Var;
        this.w = z00Var;
        this.s = audioDeviceInfo;
        Handler handler = new Handler(spc.z(), null);
        this.d = handler;
        this.e = new d10(this);
        this.f = new uk(this, (byte) 2);
        gk9 gk9Var = c10.e;
        String str = Build.MANUFACTURER;
        Uri uriFor = (str.equals("Amazon") || str.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.h = uriFor != null ? new e10(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    @Override // y97
    public final boolean a() {
        return false;
    }

    @Override // y97
    public final void b(mxa mxaVar, t7 t7Var) {
        boolean z = mxaVar != null;
        this.a = z;
        ((ts1) this.b).setCenterMenuVisible(z);
        ((ys1) this.c).G(this.a);
    }

    @Override // y97
    public final boolean c(t7 t7Var, RectF rectF) {
        ((ys1) this.c).M(rectF);
        return true;
    }

    public final void d(int i, String str, boolean z, Runnable runnable) {
        int i2;
        int i3;
        c8 c8Var = new c8(0, (k0c) this.r, ((ts1) this.b).getContext(), false, false);
        c8Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        c8Var.setMinimumWidth(bm.M(232.0f));
        c8Var.k(str, i, null);
        if (z) {
            i3 = p0c.j7;
            i2 = i3;
        } else {
            i2 = p0c.y8;
            i3 = p0c.z8;
        }
        c8Var.c(i2, i3);
        c8Var.i(0.12f, z ? p0c.j7 : p0c.y8);
        c8Var.setOnClickListener(new cd1((Object) this, (Object) runnable, (byte) 2));
        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.s).a(c8Var, o6f.o(-1, 48));
    }

    @Override // y97
    public final boolean e() {
        return true;
    }

    @Override // y97
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override // y97
    public final boolean g() {
        return true;
    }

    @Override // y97
    public final int getButtonsGlassBackgroundColor() {
        return ((mr1) this.n).j();
    }

    @Override // y97
    public final im0 getButtonsGlassColorProvider() {
        return (mr1) this.n;
    }

    @Override // y97
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // y97
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // y97
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // y97
    public final im0 getMenuGlassColorProvider() {
        return (im0) this.h;
    }

    @Override // y97
    public final View getMenuHostView() {
        return ((ys1) this.c).a.V;
    }

    @Override // y97
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // y97
    public final k0c getMenuResourcesProvider() {
        return (k0c) this.r;
    }

    @Override // y97
    public final int getMenuRise() {
        return 0;
    }

    @Override // y97
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // y97
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // y97
    public final View getMenuView() {
        return ((ts1) this.b).getContainer();
    }

    @Override // y97
    public final mxa getOpenMenuOverlay() {
        if (this.a) {
            return (mxa) this.d;
        }
        return null;
    }

    @Override // y97
    public final boolean h() {
        return false;
    }

    @Override // y97
    public final boolean i() {
        return true;
    }

    @Override // y97
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // y97
    public final qm0 k(mxa mxaVar) {
        qm0 c = ((sm0) this.e).c(mxaVar, null, false);
        c.q((im0) this.h);
        vu8.s(c, bm.M(22.0f), 6.0f);
        return c;
    }

    @Override // y97
    public final boolean l() {
        return false;
    }

    public final List m() {
        d0b d0bVar;
        if (Build.VERSION.SDK_INT >= 32 && (d0bVar = (d0b) this.n) != null) {
            return d0bVar.b();
        }
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    public final void n(c10 c10Var) {
        if (!this.a || c10Var.equals((c10) this.r)) {
            return;
        }
        this.r = c10Var;
        v50 v50Var = (v50) ((m0) this.c).b;
        v50Var.f();
        c10 c10Var2 = v50Var.g;
        if (c10Var2 == null || c10Var.equals(c10Var2)) {
            return;
        }
        v50Var.g = c10Var;
        jf6 jf6Var = v50Var.e;
        if (jf6Var != null) {
            jf6Var.e(-1, new sz((byte) 7));
        }
    }

    public final void o() {
        List m = m();
        Context context = (Context) this.b;
        z00 z00Var = (z00) this.w;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.s;
        gk9 gk9Var = c10.e;
        n(c10.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), z00Var, audioDeviceInfo, m));
    }

    @Override // y97
    public final void setMenuGlassFrostedProgress(float f) {
        v55 v55Var = (v55) this.f;
        if (v55Var != null) {
            v55Var.l(f);
        }
    }

    public f10(ts1 ts1Var, ys1 ys1Var, mxa mxaVar, sm0 sm0Var, v55 v55Var, im0 im0Var, mr1 mr1Var, k0c k0cVar) {
        this.b = ts1Var;
        this.c = ys1Var;
        this.d = mxaVar;
        this.e = sm0Var;
        this.f = v55Var;
        this.h = im0Var;
        this.n = mr1Var;
        this.r = k0cVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ts1Var.getContext(), k0cVar);
    }
}
