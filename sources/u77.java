// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class u77 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ v77 a;

    public u77(v77 v77Var) {
        this.a = v77Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            h87 h87Var = (h87) seekBar.getTag();
            n77 n77Var = (n77) this.a.P.get(h87Var.c);
            if (n77Var != null) {
                n77Var.u(i == 0);
            }
            h87Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        v77 v77Var = this.a;
        if (v77Var.Q != null) {
            v77Var.L.removeMessages(2);
        }
        v77Var.Q = (h87) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.L.sendEmptyMessageDelayed(2, 500L);
    }
}
