// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class sz6 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ tz6 a;

    public sz6(tz6 tz6Var) {
        this.a = tz6Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            g07 g07Var = (g07) seekBar.getTag();
            lz6 lz6Var = (lz6) this.a.M.get(g07Var.c);
            if (lz6Var != null) {
                lz6Var.u(i == 0);
            }
            g07Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        tz6 tz6Var = this.a;
        if (tz6Var.N != null) {
            tz6Var.I.removeMessages(2);
        }
        tz6Var.N = (g07) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
