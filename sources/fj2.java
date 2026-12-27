// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fj2 extends ac2 {
    public jdb H0;

    @Override // ac2, yn1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // ac2, yn1, pw5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // ac2, yn1
    public zg7 getCurrentPosition() {
        return null;
    }

    @Override // yn1
    public wd2 getItemType() {
        return wd2.K;
    }

    @Override // ac2, yn1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // ac2, yn1, pw5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // ac2
    public final q8 j0(hh7 hh7Var, boolean z) {
        jdb jdbVar = this.H0;
        if (jdbVar == null) {
            jdbVar = new jdb(getCurrentAccount(), getResourcesProvider(), this);
            this.H0 = jdbVar;
        }
        jdbVar.a(hh7Var, !z);
        return this.H0;
    }

    @Override // ac2, yn1
    public final void r(hh7 hh7Var, boolean z, boolean z2) {
        jdb jdbVar;
        if (!z && (jdbVar = this.H0) != null) {
            jdbVar.a(null, false);
        }
        super.r(hh7Var, z, z2);
    }
}
