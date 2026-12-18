// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class e79 implements f6c {
    public final /* synthetic */ ProfileActivity a;

    public e79(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // f6c
    public final boolean a() {
        f6c f6cVar = this.a.D0;
        return f6cVar != null ? f6cVar.a() : j6c.I.o();
    }

    @Override // f6c
    public final ColorFilter b() {
        f6c f6cVar = this.a.D0;
        return f6cVar != null ? f6cVar.b() : j6c.p3;
    }

    @Override // f6c
    public final Paint c(String str) {
        ProfileActivity profileActivity = this.a;
        Paint paint = profileActivity.Q5;
        if (profileActivity.N5 <= 0.0f || !"paintDivider".equals(str)) {
            f6c f6cVar = profileActivity.D0;
            return f6cVar != null ? f6cVar.c(str) : j6c.U0(str);
        }
        paint.setColor(profileActivity.q2(j6c.X6));
        return paint;
    }

    @Override // f6c
    public final vpa d() {
        return j6c.L0(this.a.D0);
    }

    @Override // f6c
    public final boolean e() {
        return hwa.C0;
    }

    @Override // f6c
    public final int f(int i) {
        return i(i);
    }

    @Override // f6c
    public final boolean g() {
        f6c f6cVar = this.a.D0;
        return f6cVar != null && f6cVar.g();
    }

    @Override // f6c
    public final Drawable getDrawable(String str) {
        f6c f6cVar = this.a.D0;
        if (f6cVar != null) {
            return f6cVar.getDrawable(str);
        }
        return null;
    }

    @Override // f6c
    public final f6c h() {
        return this.a.D0;
    }

    @Override // f6c
    public final int i(int i) {
        RectF rectF = ProfileActivity.v7;
        return this.a.q2(i);
    }

    @Override // f6c
    public final int k(int i) {
        return i(i);
    }

    @Override // f6c
    public final void j(int i, int i2) {
    }
}
