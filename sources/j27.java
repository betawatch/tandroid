// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class j27 implements SeekBar.OnSeekBarChangeListener {
    public final gx3 a = new gx3(this, 28);
    public final /* synthetic */ l27 b;

    public j27(l27 l27Var) {
        this.b = l27Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            s37 s37Var = (s37) seekBar.getTag();
            short s = l27.G0;
            s37Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        l27 l27Var = this.b;
        if (l27Var.d0 != null) {
            l27Var.b0.removeCallbacks(this.a);
        }
        l27Var.d0 = (s37) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
