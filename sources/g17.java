// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class g17 implements SeekBar.OnSeekBarChangeListener {
    public final ex3 a = new ex3(this, 28);
    public final /* synthetic */ i17 b;

    public g17(i17 i17Var) {
        this.b = i17Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            p27 p27Var = (p27) seekBar.getTag();
            short s = i17.G0;
            p27Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        i17 i17Var = this.b;
        if (i17Var.d0 != null) {
            i17Var.b0.removeCallbacks(this.a);
        }
        i17Var.d0 = (p27) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
