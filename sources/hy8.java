// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hy8 implements nvb {
    public final /* synthetic */ ProfileActivity a;

    public hy8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // nvb
    public final boolean b() {
        nvb nvbVar = this.a.A0;
        return nvbVar != null ? nvbVar.b() : svb.I.o();
    }

    @Override // nvb
    public final void c(float f, float f2, int i, int i2) {
        nvb nvbVar = this.a.A0;
        if (nvbVar != null) {
            nvbVar.c(f, f2, i, i2);
        } else {
            svb.q(f, f2, i, i2);
        }
    }

    @Override // nvb
    public final ColorFilter d() {
        nvb nvbVar = this.a.A0;
        return nvbVar != null ? nvbVar.d() : svb.v3;
    }

    @Override // nvb
    public final Paint e(String str) {
        ProfileActivity profileActivity = this.a;
        Paint paint = profileActivity.N5;
        if (profileActivity.K5 <= 0.0f || !"paintDivider".equals(str)) {
            nvb nvbVar = profileActivity.A0;
            return nvbVar != null ? nvbVar.e(str) : svb.U0(str);
        }
        paint.setColor(profileActivity.i2(svb.d7));
        return paint;
    }

    @Override // nvb
    public final boolean f() {
        return fma.C0;
    }

    @Override // nvb
    public final int g(int i) {
        return j(i);
    }

    @Override // nvb
    public final Drawable getDrawable(String str) {
        nvb nvbVar = this.a.A0;
        if (nvbVar != null) {
            return nvbVar.getDrawable(str);
        }
        return null;
    }

    @Override // nvb
    public final boolean h() {
        nvb nvbVar = this.a.A0;
        return nvbVar != null && nvbVar.h();
    }

    @Override // nvb
    public final nvb i() {
        return this.a.A0;
    }

    @Override // nvb
    public final int j(int i) {
        RectF rectF = ProfileActivity.s7;
        return this.a.i2(i);
    }

    @Override // nvb
    public final int l(int i) {
        return j(i);
    }

    @Override // nvb
    public final void k(int i, int i2) {
    }
}
