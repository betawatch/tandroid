// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ez8 implements ewb {
    public final /* synthetic */ ProfileActivity a;

    public ez8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // ewb
    public final boolean b() {
        ewb ewbVar = this.a.A0;
        return ewbVar != null ? ewbVar.b() : jwb.I.o();
    }

    @Override // ewb
    public final void c(float f, float f2, int i, int i2) {
        ewb ewbVar = this.a.A0;
        if (ewbVar != null) {
            ewbVar.c(f, f2, i, i2);
        } else {
            jwb.q(f, f2, i, i2);
        }
    }

    @Override // ewb
    public final ColorFilter d() {
        ewb ewbVar = this.a.A0;
        return ewbVar != null ? ewbVar.d() : jwb.v3;
    }

    @Override // ewb
    public final Paint e(String str) {
        ProfileActivity profileActivity = this.a;
        Paint paint = profileActivity.N5;
        if (profileActivity.K5 <= 0.0f || !"paintDivider".equals(str)) {
            ewb ewbVar = profileActivity.A0;
            return ewbVar != null ? ewbVar.e(str) : jwb.U0(str);
        }
        paint.setColor(profileActivity.j2(jwb.d7));
        return paint;
    }

    @Override // ewb
    public final boolean f() {
        return uma.C0;
    }

    @Override // ewb
    public final int g(int i) {
        return j(i);
    }

    @Override // ewb
    public final Drawable getDrawable(String str) {
        ewb ewbVar = this.a.A0;
        if (ewbVar != null) {
            return ewbVar.getDrawable(str);
        }
        return null;
    }

    @Override // ewb
    public final boolean h() {
        ewb ewbVar = this.a.A0;
        return ewbVar != null && ewbVar.h();
    }

    @Override // ewb
    public final ewb i() {
        return this.a.A0;
    }

    @Override // ewb
    public final int j(int i) {
        RectF rectF = ProfileActivity.s7;
        return this.a.j2(i);
    }

    @Override // ewb
    public final int l(int i) {
        return j(i);
    }

    @Override // ewb
    public final void k(int i, int i2) {
    }
}
