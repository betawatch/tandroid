// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class f09 implements rxb {
    public final /* synthetic */ ProfileActivity a;

    public f09(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // rxb
    public final boolean a() {
        rxb rxbVar = this.a.A0;
        return rxbVar != null ? rxbVar.a() : vxb.I.o();
    }

    @Override // rxb
    public final ColorFilter b() {
        rxb rxbVar = this.a.A0;
        return rxbVar != null ? rxbVar.b() : vxb.p3;
    }

    @Override // rxb
    public final Paint c(String str) {
        ProfileActivity profileActivity = this.a;
        Paint paint = profileActivity.N5;
        if (profileActivity.K5 <= 0.0f || !"paintDivider".equals(str)) {
            rxb rxbVar = profileActivity.A0;
            return rxbVar != null ? rxbVar.c(str) : vxb.U0(str);
        }
        paint.setColor(profileActivity.j2(vxb.X6));
        return paint;
    }

    @Override // rxb
    public final sha d() {
        return vxb.L0(this.a.A0);
    }

    @Override // rxb
    public final boolean e() {
        return doa.C0;
    }

    @Override // rxb
    public final int f(int i) {
        return i(i);
    }

    @Override // rxb
    public final boolean g() {
        rxb rxbVar = this.a.A0;
        return rxbVar != null && rxbVar.g();
    }

    @Override // rxb
    public final Drawable getDrawable(String str) {
        rxb rxbVar = this.a.A0;
        if (rxbVar != null) {
            return rxbVar.getDrawable(str);
        }
        return null;
    }

    @Override // rxb
    public final rxb h() {
        return this.a.A0;
    }

    @Override // rxb
    public final int i(int i) {
        RectF rectF = ProfileActivity.s7;
        return this.a.j2(i);
    }

    @Override // rxb
    public final int k(int i) {
        return i(i);
    }

    @Override // rxb
    public final void j(int i, int i2) {
    }
}
