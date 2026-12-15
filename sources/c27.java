// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class c27 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ d27 a;

    public c27(d27 d27Var) {
        this.a = d27Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            p27 p27Var = (p27) seekBar.getTag();
            v17 v17Var = (v17) this.a.M.get(p27Var.c);
            if (v17Var != null) {
                v17Var.u(i == 0);
            }
            p27Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        d27 d27Var = this.a;
        if (d27Var.N != null) {
            d27Var.I.removeMessages(2);
        }
        d27Var.N = (p27) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
