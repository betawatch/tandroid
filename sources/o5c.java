// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class o5c extends kua {
    public boolean T;

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        J();
        if (getKeyboardHeight() != 0 || this.T) {
            this.T = true;
            setPadding(0, 0, 0, 0);
        } else {
            int i3 = qh7.d1().getInt("kbd_height", ul.M(200.0f));
            this.f = i3;
            setPadding(0, 0, 0, i3);
        }
        super.onMeasure(i, i2);
    }
}
