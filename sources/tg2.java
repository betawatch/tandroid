// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tg2 extends z92 {
    public e3b H0;

    @Override // z92, om1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // z92, om1, cr5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // z92, om1
    public oa7 getCurrentPosition() {
        return null;
    }

    @Override // om1
    public ub2 getItemType() {
        return ub2.K;
    }

    @Override // z92, om1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // z92, om1, cr5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // z92
    public final o8 k0(xa7 xa7Var, boolean z) {
        e3b e3bVar = this.H0;
        if (e3bVar == null) {
            e3bVar = new e3b(getCurrentAccount(), getResourcesProvider(), this);
            this.H0 = e3bVar;
        }
        e3bVar.a(xa7Var, !z);
        return this.H0;
    }

    @Override // z92, om1
    public final void u(xa7 xa7Var, boolean z, boolean z2) {
        e3b e3bVar;
        if (!z && (e3bVar = this.H0) != null) {
            e3bVar.a(null, false);
        }
        super.u(xa7Var, z, z2);
    }
}
