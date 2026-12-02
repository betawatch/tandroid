// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public abstract class om5 extends scb {
    @Override // android.view.View
    public final void invalidate() {
        if (nm5.c) {
            nm5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (nm5.c) {
            nm5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
