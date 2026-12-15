// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class l09 implements ayb {
    public final /* synthetic */ ProfileActivity a;

    public l09(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // ayb
    public final boolean a() {
        ayb aybVar = this.a.A0;
        return aybVar != null ? aybVar.a() : eyb.I.o();
    }

    @Override // ayb
    public final ColorFilter b() {
        ayb aybVar = this.a.A0;
        return aybVar != null ? aybVar.b() : eyb.p3;
    }

    @Override // ayb
    public final Paint c(String str) {
        ProfileActivity profileActivity = this.a;
        Paint paint = profileActivity.N5;
        if (profileActivity.K5 <= 0.0f || !"paintDivider".equals(str)) {
            ayb aybVar = profileActivity.A0;
            return aybVar != null ? aybVar.c(str) : eyb.U0(str);
        }
        paint.setColor(profileActivity.j2(eyb.X6));
        return paint;
    }

    @Override // ayb
    public final wha d() {
        return eyb.L0(this.a.A0);
    }

    @Override // ayb
    public final boolean e() {
        return hoa.C0;
    }

    @Override // ayb
    public final int f(int i) {
        return i(i);
    }

    @Override // ayb
    public final boolean g() {
        ayb aybVar = this.a.A0;
        return aybVar != null && aybVar.g();
    }

    @Override // ayb
    public final Drawable getDrawable(String str) {
        ayb aybVar = this.a.A0;
        if (aybVar != null) {
            return aybVar.getDrawable(str);
        }
        return null;
    }

    @Override // ayb
    public final ayb h() {
        return this.a.A0;
    }

    @Override // ayb
    public final int i(int i) {
        RectF rectF = ProfileActivity.s7;
        return this.a.j2(i);
    }

    @Override // ayb
    public final int k(int i) {
        return i(i);
    }

    @Override // ayb
    public final void j(int i, int i2) {
    }
}
