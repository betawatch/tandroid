// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class d17 implements SeekBar.OnSeekBarChangeListener {
    public final dx3 a = new dx3(this, 28);
    public final /* synthetic */ f17 b;

    public d17(f17 f17Var) {
        this.b = f17Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            m27 m27Var = (m27) seekBar.getTag();
            short s = f17.G0;
            m27Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        f17 f17Var = this.b;
        if (f17Var.d0 != null) {
            f17Var.b0.removeCallbacks(this.a);
        }
        f17Var.d0 = (m27) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
