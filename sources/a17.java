// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class a17 implements SeekBar.OnSeekBarChangeListener {
    public final bx3 a = new bx3(this, 28);
    public final /* synthetic */ c17 b;

    public a17(c17 c17Var) {
        this.b = c17Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            j27 j27Var = (j27) seekBar.getTag();
            short s = c17.G0;
            j27Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        c17 c17Var = this.b;
        if (c17Var.d0 != null) {
            c17Var.b0.removeCallbacks(this.a);
        }
        c17Var.d0 = (j27) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
