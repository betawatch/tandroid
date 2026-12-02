// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class cy6 implements SeekBar.OnSeekBarChangeListener {
    public final lv3 a = new lv3(this, 29);
    public final /* synthetic */ ey6 b;

    public cy6(ey6 ey6Var) {
        this.b = ey6Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            mz6 mz6Var = (mz6) seekBar.getTag();
            short s = ey6.G0;
            mz6Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        ey6 ey6Var = this.b;
        if (ey6Var.d0 != null) {
            ey6Var.b0.removeCallbacks(this.a);
        }
        ey6Var.d0 = (mz6) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
