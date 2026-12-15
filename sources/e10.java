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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class e10 implements q87 {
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
        Handler handler = new Handler(gmc.z(), null);
        this.d = handler;
        this.e = new c10(this);
        this.f = new uk(this, (byte) 2);
        fi9 fi9Var = b10.e;
        String str = Build.MANUFACTURER;
        Uri uriFor = (str.equals("Amazon") || str.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.h = uriFor != null ? new d10(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    @Override // q87
    public final boolean a() {
        return false;
    }

    @Override // q87
    public final void b(hva hvaVar, t7 t7Var) {
        boolean z = hvaVar != null;
        this.a = z;
        ((at1) this.b).setCenterMenuVisible(z);
        ((ft1) this.c).s(this.a);
    }

    @Override // q87
    public final boolean c(t7 t7Var, RectF rectF) {
        ((ft1) this.c).w(rectF);
        return true;
    }

    public final void d(int i, String str, boolean z, Runnable runnable) {
        int i2;
        int i3;
        c8 c8Var = new c8(0, (rxb) this.r, ((at1) this.b).getContext(), false, false);
        c8Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        c8Var.setMinimumWidth(bm.M(232.0f));
        c8Var.k(str, i, null);
        if (z) {
            i3 = vxb.j7;
            i2 = i3;
        } else {
            i2 = vxb.y8;
            i3 = vxb.z8;
        }
        c8Var.c(i2, i3);
        c8Var.i(0.12f, z ? vxb.j7 : vxb.y8);
        c8Var.setOnClickListener(new fd1((Object) this, (Object) runnable, (byte) 2));
        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.s).a(c8Var, x2f.o(-1, 48));
    }

    @Override // q87
    public final boolean e() {
        return true;
    }

    @Override // q87
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override // q87
    public final boolean g() {
        return true;
    }

    @Override // q87
    public final int getButtonsGlassBackgroundColor() {
        return ((sr1) this.n).K1();
    }

    @Override // q87
    public final jm0 getButtonsGlassColorProvider() {
        return (sr1) this.n;
    }

    @Override // q87
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // q87
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // q87
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // q87
    public final jm0 getMenuGlassColorProvider() {
        return (jm0) this.h;
    }

    @Override // q87
    public final View getMenuHostView() {
        return ((ft1) this.c).a.U;
    }

    @Override // q87
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // q87
    public final rxb getMenuResourcesProvider() {
        return (rxb) this.r;
    }

    @Override // q87
    public final int getMenuRise() {
        return 0;
    }

    @Override // q87
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // q87
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // q87
    public final View getMenuView() {
        return ((at1) this.b).getContainer();
    }

    @Override // q87
    public final hva getOpenMenuOverlay() {
        if (this.a) {
            return (hva) this.d;
        }
        return null;
    }

    @Override // q87
    public final boolean h() {
        return false;
    }

    @Override // q87
    public final boolean i() {
        return true;
    }

    @Override // q87
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // q87
    public final rm0 k(hva hvaVar) {
        rm0 c = ((tm0) this.e).c(hvaVar, null, false);
        c.q((jm0) this.h);
        zs8.s(c, bm.M(22.0f), 6.0f);
        return c;
    }

    @Override // q87
    public final boolean l() {
        return false;
    }

    public final List m() {
        zxa zxaVar;
        if (Build.VERSION.SDK_INT >= 32 && (zxaVar = (zxa) this.n) != null) {
            return zxaVar.b();
        }
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    public final void n(b10 b10Var) {
        if (!this.a || b10Var.equals((b10) this.r)) {
            return;
        }
        this.r = b10Var;
        v50 v50Var = (v50) ((m0) this.c).b;
        v50Var.f();
        b10 b10Var2 = v50Var.g;
        if (b10Var2 == null || b10Var.equals(b10Var2)) {
            return;
        }
        v50Var.g = b10Var;
        se6 se6Var = v50Var.e;
        if (se6Var != null) {
            se6Var.e(-1, new g10((byte) 6));
        }
    }

    public final void o() {
        List m = m();
        Context context = (Context) this.b;
        y00 y00Var = (y00) this.w;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.s;
        fi9 fi9Var = b10.e;
        n(b10.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), y00Var, audioDeviceInfo, m));
    }

    @Override // q87
    public final void setMenuGlassFrostedProgress(float f) {
        h55 h55Var = (h55) this.f;
        if (h55Var != null) {
            h55Var.j(f);
        }
    }

    public e10(at1 at1Var, ft1 ft1Var, hva hvaVar, tm0 tm0Var, h55 h55Var, jm0 jm0Var, sr1 sr1Var, rxb rxbVar) {
        this.b = at1Var;
        this.c = ft1Var;
        this.d = hvaVar;
        this.e = tm0Var;
        this.f = h55Var;
        this.h = jm0Var;
        this.n = sr1Var;
        this.r = rxbVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(at1Var.getContext(), rxbVar);
    }
}
