// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class t3c extends psa {
    public boolean q0;

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        R();
        if (getKeyboardHeight() != 0 || this.q0) {
            this.q0 = true;
            setPadding(0, 0, 0, 0);
        } else {
            int i3 = ah7.d1().getInt("kbd_height", pl.M(200.0f));
            this.f = i3;
            setPadding(0, 0, 0, i3);
        }
        super.onMeasure(i, i2);
    }
}
