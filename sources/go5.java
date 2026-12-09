// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public abstract class go5 extends lfb {
    @Override // android.view.View
    public final void invalidate() {
        if (fo5.c) {
            fo5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (fo5.c) {
            fo5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
