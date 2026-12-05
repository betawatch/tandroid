// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class h5c extends bua {
    public boolean q0;

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        R();
        if (getKeyboardHeight() != 0 || this.q0) {
            this.q0 = true;
            setPadding(0, 0, 0, 0);
        } else {
            int i3 = kh7.d1().getInt("kbd_height", pl.M(200.0f));
            this.f = i3;
            setPadding(0, 0, 0, i3);
        }
        super.onMeasure(i, i2);
    }
}
