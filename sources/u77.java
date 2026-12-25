// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class u77 implements SeekBar.OnSeekBarChangeListener {
    public final x04 a = new x04(this, 28);
    public final /* synthetic */ w77 b;

    public u77(w77 w77Var) {
        this.b = w77Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            e97 e97Var = (e97) seekBar.getTag();
            short s = w77.J0;
            e97Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        w77 w77Var = this.b;
        if (w77Var.g0 != null) {
            w77Var.e0.removeCallbacks(this.a);
        }
        w77Var.g0 = (e97) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.e0.postDelayed(this.a, 500L);
    }
}
