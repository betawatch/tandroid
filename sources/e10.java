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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class e10 implements h87 {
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

    public e10(Context context, m0 m0Var, y00 y00Var, AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = m0Var;
        this.w = y00Var;
        this.s = audioDeviceInfo;
        Handler handler = new Handler(wkc.z(), null);
        this.d = handler;
        this.e = new c10(this);
        this.f = new uk(this, (byte) 2);
        mh9 mh9Var = b10.e;
        String str = Build.MANUFACTURER;
        Uri uriFor = (str.equals("Amazon") || str.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.h = uriFor != null ? new d10(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    @Override // h87
    public final boolean a() {
        return false;
    }

    @Override // h87
    public final void b(gua guaVar, t7 t7Var) {
        boolean z = guaVar != null;
        this.a = z;
        ((ct1) this.b).setCenterMenuVisible(z);
        ((it1) this.c).u(this.a);
    }

    @Override // h87
    public final boolean c(t7 t7Var, RectF rectF) {
        ((it1) this.c).v(rectF);
        return true;
    }

    public final void d(int i, String str, boolean z, Runnable runnable) {
        int i2;
        int i3;
        c8 c8Var = new c8(0, (iwb) this.r, ((ct1) this.b).getContext(), false, false);
        c8Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        c8Var.setMinimumWidth(bm.M(232.0f));
        c8Var.k(str, i, null);
        if (z) {
            i3 = nwb.p7;
            i2 = i3;
        } else {
            i2 = nwb.E8;
            i3 = nwb.F8;
        }
        c8Var.c(i2, i3);
        c8Var.i(0.12f, z ? nwb.p7 : nwb.E8);
        c8Var.setOnClickListener(new cd1((Object) this, (Object) runnable, (byte) 2));
        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.s).a(c8Var, k1f.o(-1, 48));
    }

    @Override // h87
    public final boolean e() {
        return true;
    }

    @Override // h87
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override // h87
    public final boolean g() {
        return true;
    }

    @Override // h87
    public final int getButtonsGlassBackgroundColor() {
        return ((wr1) this.n).Z1();
    }

    @Override // h87
    public final im0 getButtonsGlassColorProvider() {
        return (wr1) this.n;
    }

    @Override // h87
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // h87
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // h87
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // h87
    public final im0 getMenuGlassColorProvider() {
        return (im0) this.h;
    }

    @Override // h87
    public final View getMenuHostView() {
        return ((it1) this.c).a.U;
    }

    @Override // h87
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // h87
    public final iwb getMenuResourcesProvider() {
        return (iwb) this.r;
    }

    @Override // h87
    public final int getMenuRise() {
        return 0;
    }

    @Override // h87
    public final View getMenuView() {
        return ((ct1) this.b).getContainer();
    }

    @Override // h87
    public final gua getOpenMenuOverlay() {
        if (this.a) {
            return (gua) this.d;
        }
        return null;
    }

    @Override // h87
    public final boolean h() {
        return false;
    }

    @Override // h87
    public final boolean i() {
        return true;
    }

    @Override // h87
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // h87
    public final qm0 k(gua guaVar) {
        qm0 c = ((sm0) this.e).c(guaVar, null, false);
        c.q((im0) this.h);
        js8.r(c, bm.M(22.0f), 6.0f);
        return c;
    }

    @Override // h87
    public final boolean l() {
        return false;
    }

    public final List m() {
        wwa wwaVar;
        if (Build.VERSION.SDK_INT >= 32 && (wwaVar = (wwa) this.n) != null) {
            return wwaVar.b();
        }
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    public final void n(b10 b10Var) {
        if (!this.a || b10Var.equals((b10) this.r)) {
            return;
        }
        this.r = b10Var;
        u50 u50Var = (u50) ((m0) this.c).b;
        u50Var.f();
        b10 b10Var2 = u50Var.g;
        if (b10Var2 == null || b10Var.equals(b10Var2)) {
            return;
        }
        u50Var.g = b10Var;
        xd6 xd6Var = u50Var.e;
        if (xd6Var != null) {
            xd6Var.e(-1, new g10((byte) 6));
        }
    }

    public final void o() {
        List m = m();
        Context context = (Context) this.b;
        y00 y00Var = (y00) this.w;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.s;
        mh9 mh9Var = b10.e;
        n(b10.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), y00Var, audioDeviceInfo, m));
    }

    @Override // h87
    public final void setMenuGlassFrostedProgress(float f) {
        t45 t45Var = (t45) this.f;
        if (t45Var != null) {
            t45Var.j(f);
        }
    }

    public e10(ct1 ct1Var, it1 it1Var, gua guaVar, sm0 sm0Var, t45 t45Var, im0 im0Var, wr1 wr1Var, iwb iwbVar) {
        this.b = ct1Var;
        this.c = it1Var;
        this.d = guaVar;
        this.e = sm0Var;
        this.f = t45Var;
        this.h = im0Var;
        this.n = wr1Var;
        this.r = iwbVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ct1Var.getContext(), iwbVar);
    }
}
