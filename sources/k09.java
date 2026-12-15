// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class k09 implements yxb {
    public final /* synthetic */ ProfileActivity a;

    public k09(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // yxb
    public final boolean a() {
        yxb yxbVar = this.a.A0;
        return yxbVar != null ? yxbVar.a() : cyb.I.o();
    }

    @Override // yxb
    public final ColorFilter b() {
        yxb yxbVar = this.a.A0;
        return yxbVar != null ? yxbVar.b() : cyb.p3;
    }

    @Override // yxb
    public final Paint c(String str) {
        ProfileActivity profileActivity = this.a;
        Paint paint = profileActivity.N5;
        if (profileActivity.K5 <= 0.0f || !"paintDivider".equals(str)) {
            yxb yxbVar = profileActivity.A0;
            return yxbVar != null ? yxbVar.c(str) : cyb.U0(str);
        }
        paint.setColor(profileActivity.j2(cyb.X6));
        return paint;
    }

    @Override // yxb
    public final vha d() {
        return cyb.L0(this.a.A0);
    }

    @Override // yxb
    public final boolean e() {
        return goa.C0;
    }

    @Override // yxb
    public final int f(int i) {
        return i(i);
    }

    @Override // yxb
    public final boolean g() {
        yxb yxbVar = this.a.A0;
        return yxbVar != null && yxbVar.g();
    }

    @Override // yxb
    public final Drawable getDrawable(String str) {
        yxb yxbVar = this.a.A0;
        if (yxbVar != null) {
            return yxbVar.getDrawable(str);
        }
        return null;
    }

    @Override // yxb
    public final yxb h() {
        return this.a.A0;
    }

    @Override // yxb
    public final int i(int i) {
        RectF rectF = ProfileActivity.s7;
        return this.a.j2(i);
    }

    @Override // yxb
    public final int k(int i) {
        return i(i);
    }

    @Override // yxb
    public final void j(int i, int i2) {
    }
}
