// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class s3c extends osa {
    public boolean q0;

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        R();
        if (getKeyboardHeight() != 0 || this.q0) {
            this.q0 = true;
            setPadding(0, 0, 0, 0);
        } else {
            int i3 = yg7.d1().getInt("kbd_height", ol.M(200.0f));
            this.f = i3;
            setPadding(0, 0, 0, i3);
        }
        super.onMeasure(i, i2);
    }
}
