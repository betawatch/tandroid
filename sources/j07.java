// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class j07 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ k07 a;

    public j07(k07 k07Var) {
        this.a = k07Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            x07 x07Var = (x07) seekBar.getTag();
            c07 c07Var = (c07) this.a.M.get(x07Var.c);
            if (c07Var != null) {
                c07Var.u(i == 0);
            }
            x07Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        k07 k07Var = this.a;
        if (k07Var.N != null) {
            k07Var.I.removeMessages(2);
        }
        k07Var.N = (x07) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
