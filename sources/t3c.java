// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
            int i3 = zg7.d1().getInt("kbd_height", ol.M(200.0f));
            this.f = i3;
            setPadding(0, 0, 0, i3);
        }
        super.onMeasure(i, i2);
    }
}
