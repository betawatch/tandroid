// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class li2 extends ib2 {
    public rcb H0;

    @Override // ib2, hn1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // ib2, hn1, tv5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // ib2, hn1
    public mg7 getCurrentPosition() {
        return null;
    }

    @Override // hn1
    public ed2 getItemType() {
        return ed2.K;
    }

    @Override // ib2, hn1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // ib2, hn1, tv5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // ib2
    public final q8 j0(ug7 ug7Var, boolean z) {
        rcb rcbVar = this.H0;
        if (rcbVar == null) {
            rcbVar = new rcb(getCurrentAccount(), getResourcesProvider(), this);
            this.H0 = rcbVar;
        }
        rcbVar.a(ug7Var, !z);
        return this.H0;
    }

    @Override // ib2, hn1
    public final void v(ug7 ug7Var, boolean z, boolean z2) {
        rcb rcbVar;
        if (!z && (rcbVar = this.H0) != null) {
            rcbVar.a(null, false);
        }
        super.v(ug7Var, z, z2);
    }
}
