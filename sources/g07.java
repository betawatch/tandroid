// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class g07 implements SeekBar.OnSeekBarChangeListener {
    public final ow3 a = new ow3(this, 28);
    public final /* synthetic */ i07 b;

    public g07(i07 i07Var) {
        this.b = i07Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            p17 p17Var = (p17) seekBar.getTag();
            short s = i07.G0;
            p17Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        i07 i07Var = this.b;
        if (i07Var.d0 != null) {
            i07Var.b0.removeCallbacks(this.a);
        }
        i07Var.d0 = (p17) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
