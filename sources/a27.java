// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class a27 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ b27 a;

    public a27(b27 b27Var) {
        this.a = b27Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            o27 o27Var = (o27) seekBar.getTag();
            t17 t17Var = (t17) this.a.P.get(o27Var.c);
            if (t17Var != null) {
                t17Var.u(i == 0);
            }
            o27Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        b27 b27Var = this.a;
        if (b27Var.Q != null) {
            b27Var.L.removeMessages(2);
        }
        b27Var.Q = (o27) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.L.sendEmptyMessageDelayed(2, 500L);
    }
}
