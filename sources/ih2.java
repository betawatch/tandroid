// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ih2 extends fa2 {
    public x4b E0;

    @Override // fa2, lm1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // fa2, lm1, br5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // fa2, lm1
    public va7 getCurrentPosition() {
        return null;
    }

    @Override // lm1
    public bc2 getItemType() {
        return bc2.H;
    }

    @Override // fa2, lm1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // fa2, lm1, br5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // fa2
    public final q8 j0(db7 db7Var, boolean z) {
        x4b x4bVar = this.E0;
        if (x4bVar == null) {
            x4bVar = new x4b(getCurrentAccount(), getResourcesProvider(), this);
            this.E0 = x4bVar;
        }
        x4bVar.a(db7Var, !z);
        return this.E0;
    }

    @Override // fa2, lm1
    public final void w(db7 db7Var, boolean z, boolean z2) {
        x4b x4bVar;
        if (!z && (x4bVar = this.E0) != null) {
            x4bVar.a(null, false);
        }
        super.w(db7Var, z, z2);
    }
}
