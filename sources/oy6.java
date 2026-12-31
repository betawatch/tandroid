// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class oy6 implements SeekBar.OnSeekBarChangeListener {
    public final js6 a = new js6(this, (byte) 2);
    public final /* synthetic */ qy6 b;

    public oy6(qy6 qy6Var) {
        this.b = qy6Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            xz6 xz6Var = (xz6) seekBar.getTag();
            short s = qy6.J0;
            xz6Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        qy6 qy6Var = this.b;
        if (qy6Var.g0 != null) {
            qy6Var.e0.removeCallbacks(this.a);
        }
        qy6Var.g0 = (xz6) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.e0.postDelayed(this.a, 500L);
    }
}
