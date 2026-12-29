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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class t10 implements y97 {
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

    public t10(Context context, l0 l0Var, n10 n10Var, AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = l0Var;
        this.w = n10Var;
        this.s = audioDeviceInfo;
        Handler handler = new Handler(lbf.B(), null);
        this.d = handler;
        this.e = new r10(this);
        this.f = new gl(this, (byte) 2);
        gj9 gj9Var = q10.e;
        String str = Build.MANUFACTURER;
        Uri uriFor = (str.equals("Amazon") || str.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.h = uriFor != null ? new s10(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    @Override // y97
    public final boolean a() {
        return false;
    }

    @Override // y97
    public final void b(pva pvaVar, r7 r7Var) {
        boolean z = pvaVar != null;
        this.a = z;
        ((xs1) this.b).setCenterMenuVisible(z);
        ((wq1) this.c).D0(this.a);
    }

    @Override // y97
    public final boolean c(r7 r7Var, RectF rectF) {
        ((wq1) this.c).L0(rectF);
        return true;
    }

    @Override // y97
    public final boolean d() {
        return false;
    }

    public final void e(int i, String str, boolean z, Runnable runnable) {
        int i2;
        int i3;
        a8 a8Var = new a8(0, (ule) this.r, ((xs1) this.b).getContext(), false, false);
        a8Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        a8Var.setMinimumWidth(nm.M(232.0f));
        a8Var.k(str, i, null);
        if (z) {
            i3 = yle.j7;
            i2 = i3;
        } else {
            i2 = yle.y8;
            i3 = yle.z8;
        }
        a8Var.c(i2, i3);
        a8Var.i(0.12f, z ? yle.j7 : yle.y8);
        a8Var.setOnClickListener(new hd1((Object) this, (Object) runnable, (byte) 2));
        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.s).a(a8Var, euh.o(-1, 48));
    }

    @Override // y97
    public final boolean f() {
        return true;
    }

    @Override // y97
    public final boolean g(r7 r7Var) {
        return false;
    }

    @Override // y97
    public final int getButtonsGlassBackgroundColor() {
        return ((ur1) this.n).l();
    }

    @Override // y97
    public final an0 getButtonsGlassColorProvider() {
        return (ur1) this.n;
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
    public final an0 getMenuGlassColorProvider() {
        return (an0) this.h;
    }

    @Override // y97
    public final View getMenuHostView() {
        return ((wq1) this.c).a.Y;
    }

    @Override // y97
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // y97
    public final View getMenuLiftedView() {
        return null;
    }

    @Override // y97
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // y97
    public final ule getMenuResourcesProvider() {
        return (ule) this.r;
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
        return ((xs1) this.b).getContainer();
    }

    @Override // y97
    public final pva getOpenMenuOverlay() {
        if (this.a) {
            return (pva) this.d;
        }
        return null;
    }

    @Override // y97
    public final boolean h() {
        return true;
    }

    @Override // y97
    public final boolean i() {
        return false;
    }

    @Override // y97
    public final /* synthetic */ float j(RectF rectF) {
        zt6.a(this, rectF);
        return 0.0f;
    }

    @Override // y97
    public final boolean k() {
        return true;
    }

    @Override // y97
    public final boolean l(r7 r7Var) {
        return true;
    }

    @Override // y97
    public final in0 m(pva pvaVar) {
        in0 c = ((kn0) this.e).c(pvaVar, null, false);
        c.q((an0) this.h);
        nu8.s(c, nm.M(22.0f), 6.0f);
        return c;
    }

    @Override // y97
    public final boolean n() {
        return false;
    }

    public final List o() {
        jya jyaVar;
        if (Build.VERSION.SDK_INT >= 32 && (jyaVar = (jya) this.n) != null) {
            return jyaVar.b();
        }
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    public final void p(q10 q10Var) {
        if (!this.a || q10Var.equals((q10) this.r)) {
            return;
        }
        this.r = q10Var;
        p60 p60Var = (p60) ((l0) this.c).b;
        p60Var.f();
        q10 q10Var2 = p60Var.g;
        if (q10Var2 == null || q10Var.equals(q10Var2)) {
            return;
        }
        p60Var.g = q10Var;
        df6 df6Var = p60Var.e;
        if (df6Var != null) {
            df6Var.e(-1, new jz((byte) 8));
        }
    }

    public final void q() {
        List o = o();
        Context context = (Context) this.b;
        n10 n10Var = (n10) this.w;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.s;
        gj9 gj9Var = q10.e;
        p(q10.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), n10Var, audioDeviceInfo, o));
    }

    @Override // y97
    public final void setMenuGlassFrostedProgress(float f) {
        b75 b75Var = (b75) this.f;
        if (b75Var != null) {
            b75Var.k(f);
        }
    }

    public t10(xs1 xs1Var, wq1 wq1Var, pva pvaVar, kn0 kn0Var, b75 b75Var, an0 an0Var, ur1 ur1Var, ule uleVar) {
        this.b = xs1Var;
        this.c = wq1Var;
        this.d = pvaVar;
        this.e = kn0Var;
        this.f = b75Var;
        this.h = an0Var;
        this.n = ur1Var;
        this.r = uleVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(xs1Var.getContext(), uleVar);
    }
}
