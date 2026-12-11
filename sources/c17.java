// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class c17 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ d17 a;

    public c17(d17 d17Var) {
        this.a = d17Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            p17 p17Var = (p17) seekBar.getTag();
            v07 v07Var = (v07) this.a.M.get(p17Var.c);
            if (v07Var != null) {
                v07Var.u(i == 0);
            }
            p17Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        d17 d17Var = this.a;
        if (d17Var.N != null) {
            d17Var.I.removeMessages(2);
        }
        d17Var.N = (p17) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
