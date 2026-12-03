// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class rz6 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ sz6 a;

    public rz6(sz6 sz6Var) {
        this.a = sz6Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            f07 f07Var = (f07) seekBar.getTag();
            kz6 kz6Var = (kz6) this.a.M.get(f07Var.c);
            if (kz6Var != null) {
                kz6Var.u(i == 0);
            }
            f07Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        sz6 sz6Var = this.a;
        if (sz6Var.N != null) {
            sz6Var.I.removeMessages(2);
        }
        sz6Var.N = (f07) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
