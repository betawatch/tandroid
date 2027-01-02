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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class n10 implements o37 {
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

    public n10(Context context, l0 l0Var, h10 h10Var, AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = l0Var;
        this.w = h10Var;
        this.s = audioDeviceInfo;
        Handler handler = new Handler(ojf.B(), null);
        this.d = handler;
        this.e = new l10(this);
        this.f = new il(this, (byte) 2);
        da9 da9Var = k10.e;
        String str = Build.MANUFACTURER;
        Uri uriFor = (str.equals("Amazon") || str.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.h = uriFor != null ? new m10(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    @Override // o37
    public final boolean a() {
        return false;
    }

    @Override // o37
    public final void b(bka bkaVar, t7 t7Var) {
        boolean z = bkaVar != null;
        this.a = z;
        ((sr1) this.b).setCenterMenuVisible(z);
        ((eq1) this.c).p(this.a);
    }

    @Override // o37
    public final boolean c(t7 t7Var, RectF rectF) {
        ((eq1) this.c).s(rectF);
        return true;
    }

    @Override // o37
    public final boolean d() {
        return false;
    }

    public final void e(int i, String str, boolean z, Runnable runnable) {
        int i2;
        int i3;
        c8 c8Var = new c8(0, (ave) this.r, ((sr1) this.b).getContext(), false, false);
        c8Var.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        c8Var.setMinimumWidth(pm.M(232.0f));
        c8Var.k(str, i, null);
        if (z) {
            i3 = eve.j7;
            i2 = i3;
        } else {
            i2 = eve.y8;
            i3 = eve.z8;
        }
        c8Var.c(i2, i3);
        c8Var.i(0.12f, z ? eve.j7 : eve.y8);
        c8Var.setOnClickListener(new mc1((Object) this, (Object) runnable, (byte) 2));
        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.s).a(c8Var, f2i.o(-1, 48));
    }

    @Override // o37
    public final boolean f() {
        return true;
    }

    @Override // o37
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // o37
    public final int getButtonsGlassBackgroundColor() {
        return ((tq1) this.n).m();
    }

    @Override // o37
    public final rm0 getButtonsGlassColorProvider() {
        return (tq1) this.n;
    }

    @Override // o37
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // o37
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // o37
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // o37
    public final rm0 getMenuGlassColorProvider() {
        return (rm0) this.h;
    }

    @Override // o37
    public final View getMenuHostView() {
        return ((eq1) this.c).a.Y;
    }

    @Override // o37
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // o37
    public final View getMenuLiftedView() {
        return null;
    }

    @Override // o37
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // o37
    public final ave getMenuResourcesProvider() {
        return (ave) this.r;
    }

    @Override // o37
    public final int getMenuRise() {
        return 0;
    }

    @Override // o37
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // o37
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // o37
    public final View getMenuView() {
        return ((sr1) this.b).getContainer();
    }

    @Override // o37
    public final bka getOpenMenuOverlay() {
        if (this.a) {
            return (bka) this.d;
        }
        return null;
    }

    @Override // o37
    public final boolean h() {
        return true;
    }

    @Override // o37
    public final boolean i() {
        return false;
    }

    @Override // o37
    public final /* synthetic */ float j(RectF rectF) {
        tm6.b(this, rectF);
        return 0.0f;
    }

    @Override // o37
    public final boolean k() {
        return true;
    }

    @Override // o37
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override // o37
    public final zm0 m(bka bkaVar) {
        zm0 c = ((bn0) this.e).c(bkaVar, null, false);
        c.q((rm0) this.h);
        qm8.s(c, pm.M(22.0f), 6.0f);
        return c;
    }

    @Override // o37
    public final boolean n() {
        return false;
    }

    public final List o() {
        vma vmaVar;
        if (Build.VERSION.SDK_INT >= 32 && (vmaVar = (vma) this.n) != null) {
            return vmaVar.b();
        }
        sn4 sn4Var = xp5.b;
        return da9.e;
    }

    public final void p(k10 k10Var) {
        if (!this.a || k10Var.equals((k10) this.r)) {
            return;
        }
        this.r = k10Var;
        j60 j60Var = (j60) ((l0) this.c).b;
        j60Var.f();
        k10 k10Var2 = j60Var.g;
        if (k10Var2 == null || k10Var.equals(k10Var2)) {
            return;
        }
        j60Var.g = k10Var;
        m96 m96Var = j60Var.e;
        if (m96Var != null) {
            m96Var.e(-1, new ez((byte) 8));
        }
    }

    public final void q() {
        List o = o();
        Context context = (Context) this.b;
        h10 h10Var = (h10) this.w;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.s;
        da9 da9Var = k10.e;
        p(k10.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), h10Var, audioDeviceInfo, o));
    }

    @Override // o37
    public final void setMenuGlassFrostedProgress(float f) {
        l25 l25Var = (l25) this.f;
        if (l25Var != null) {
            l25Var.l(f);
        }
    }

    public n10(sr1 sr1Var, eq1 eq1Var, bka bkaVar, bn0 bn0Var, l25 l25Var, rm0 rm0Var, tq1 tq1Var, ave aveVar) {
        this.b = sr1Var;
        this.c = eq1Var;
        this.d = bkaVar;
        this.e = bn0Var;
        this.f = l25Var;
        this.h = rm0Var;
        this.n = tq1Var;
        this.r = aveVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(sr1Var.getContext(), aveVar);
    }
}
