// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class n09 implements cyb {
    public final /* synthetic */ ProfileActivity a;

    public n09(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // cyb
    public final boolean a() {
        cyb cybVar = this.a.A0;
        return cybVar != null ? cybVar.a() : gyb.I.o();
    }

    @Override // cyb
    public final ColorFilter b() {
        cyb cybVar = this.a.A0;
        return cybVar != null ? cybVar.b() : gyb.p3;
    }

    @Override // cyb
    public final Paint c(String str) {
        ProfileActivity profileActivity = this.a;
        Paint paint = profileActivity.N5;
        if (profileActivity.K5 <= 0.0f || !"paintDivider".equals(str)) {
            cyb cybVar = profileActivity.A0;
            return cybVar != null ? cybVar.c(str) : gyb.U0(str);
        }
        paint.setColor(profileActivity.j2(gyb.X6));
        return paint;
    }

    @Override // cyb
    public final yha d() {
        return gyb.L0(this.a.A0);
    }

    @Override // cyb
    public final boolean e() {
        return joa.C0;
    }

    @Override // cyb
    public final int f(int i) {
        return i(i);
    }

    @Override // cyb
    public final boolean g() {
        cyb cybVar = this.a.A0;
        return cybVar != null && cybVar.g();
    }

    @Override // cyb
    public final Drawable getDrawable(String str) {
        cyb cybVar = this.a.A0;
        if (cybVar != null) {
            return cybVar.getDrawable(str);
        }
        return null;
    }

    @Override // cyb
    public final cyb h() {
        return this.a.A0;
    }

    @Override // cyb
    public final int i(int i) {
        RectF rectF = ProfileActivity.s7;
        return this.a.j2(i);
    }

    @Override // cyb
    public final int k(int i) {
        return i(i);
    }

    @Override // cyb
    public final void j(int i, int i2) {
    }
}
