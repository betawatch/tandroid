// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
