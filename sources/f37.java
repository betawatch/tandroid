// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class f37 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ g37 a;

    public f37(g37 g37Var) {
        this.a = g37Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            s37 s37Var = (s37) seekBar.getTag();
            y27 y27Var = (y27) this.a.M.get(s37Var.c);
            if (y27Var != null) {
                y27Var.u(i == 0);
            }
            s37Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        g37 g37Var = this.a;
        if (g37Var.N != null) {
            g37Var.I.removeMessages(2);
        }
        g37Var.N = (s37) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
