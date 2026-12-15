// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class e17 implements SeekBar.OnSeekBarChangeListener {
    public final ex3 a = new ex3(this, 28);
    public final /* synthetic */ g17 b;

    public e17(g17 g17Var) {
        this.b = g17Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            n27 n27Var = (n27) seekBar.getTag();
            short s = g17.G0;
            n27Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        g17 g17Var = this.b;
        if (g17Var.d0 != null) {
            g17Var.b0.removeCallbacks(this.a);
        }
        g17Var.d0 = (n27) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
