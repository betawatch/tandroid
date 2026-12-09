// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class s07 implements SeekBar.OnSeekBarChangeListener {
    public final qw3 a = new qw3(this, 29);
    public final /* synthetic */ u07 b;

    public s07(u07 u07Var) {
        this.b = u07Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            b27 b27Var = (b27) seekBar.getTag();
            short s = u07.G0;
            b27Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        u07 u07Var = this.b;
        if (u07Var.d0 != null) {
            u07Var.b0.removeCallbacks(this.a);
        }
        u07Var.d0 = (b27) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
