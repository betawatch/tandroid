// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class o77 implements SeekBar.OnSeekBarChangeListener {
    public final t04 a = new t04(this, 28);
    public final /* synthetic */ q77 b;

    public o77(q77 q77Var) {
        this.b = q77Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            x87 x87Var = (x87) seekBar.getTag();
            short s = q77.J0;
            x87Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        q77 q77Var = this.b;
        if (q77Var.g0 != null) {
            q77Var.e0.removeCallbacks(this.a);
        }
        q77Var.g0 = (x87) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.e0.postDelayed(this.a, 500L);
    }
}
