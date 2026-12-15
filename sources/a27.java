// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class a27 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ b27 a;

    public a27(b27 b27Var) {
        this.a = b27Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            n27 n27Var = (n27) seekBar.getTag();
            t17 t17Var = (t17) this.a.M.get(n27Var.c);
            if (t17Var != null) {
                t17Var.u(i == 0);
            }
            n27Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        b27 b27Var = this.a;
        if (b27Var.N != null) {
            b27Var.I.removeMessages(2);
        }
        b27Var.N = (n27) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
