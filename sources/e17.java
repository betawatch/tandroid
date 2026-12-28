// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class e17 implements SeekBar.OnSeekBarChangeListener {
    public final bv6 a = new bv6(this, (byte) 2);
    public final /* synthetic */ g17 b;

    public e17(g17 g17Var) {
        this.b = g17Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            o27 o27Var = (o27) seekBar.getTag();
            short s = g17.J0;
            o27Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        g17 g17Var = this.b;
        if (g17Var.g0 != null) {
            g17Var.e0.removeCallbacks(this.a);
        }
        g17Var.g0 = (o27) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.e0.postDelayed(this.a, 500L);
    }
}
