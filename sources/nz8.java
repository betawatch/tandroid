// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nz8 implements iwb {
    public final /* synthetic */ ProfileActivity a;

    public nz8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // iwb
    public final boolean b() {
        iwb iwbVar = this.a.A0;
        return iwbVar != null ? iwbVar.b() : nwb.I.o();
    }

    @Override // iwb
    public final void c(float f, float f2, int i, int i2) {
        iwb iwbVar = this.a.A0;
        if (iwbVar != null) {
            iwbVar.c(f, f2, i, i2);
        } else {
            nwb.q(f, f2, i, i2);
        }
    }

    @Override // iwb
    public final ColorFilter d() {
        iwb iwbVar = this.a.A0;
        return iwbVar != null ? iwbVar.d() : nwb.v3;
    }

    @Override // iwb
    public final Paint e(String str) {
        ProfileActivity profileActivity = this.a;
        Paint paint = profileActivity.N5;
        if (profileActivity.K5 <= 0.0f || !"paintDivider".equals(str)) {
            iwb iwbVar = profileActivity.A0;
            return iwbVar != null ? iwbVar.e(str) : nwb.U0(str);
        }
        paint.setColor(profileActivity.i2(nwb.d7));
        return paint;
    }

    @Override // iwb
    public final boolean f() {
        return bna.C0;
    }

    @Override // iwb
    public final int g(int i) {
        return j(i);
    }

    @Override // iwb
    public final Drawable getDrawable(String str) {
        iwb iwbVar = this.a.A0;
        if (iwbVar != null) {
            return iwbVar.getDrawable(str);
        }
        return null;
    }

    @Override // iwb
    public final boolean h() {
        iwb iwbVar = this.a.A0;
        return iwbVar != null && iwbVar.h();
    }

    @Override // iwb
    public final iwb i() {
        return this.a.A0;
    }

    @Override // iwb
    public final int j(int i) {
        RectF rectF = ProfileActivity.s7;
        return this.a.i2(i);
    }

    @Override // iwb
    public final int l(int i) {
        return j(i);
    }

    @Override // iwb
    public final void k(int i, int i2) {
    }
}
