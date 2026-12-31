// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class kz6 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ lz6 a;

    public kz6(lz6 lz6Var) {
        this.a = lz6Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            xz6 xz6Var = (xz6) seekBar.getTag();
            dz6 dz6Var = (dz6) this.a.P.get(xz6Var.c);
            if (dz6Var != null) {
                dz6Var.u(i == 0);
            }
            xz6Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        lz6 lz6Var = this.a;
        if (lz6Var.Q != null) {
            lz6Var.L.removeMessages(2);
        }
        lz6Var.Q = (xz6) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.L.sendEmptyMessageDelayed(2, 500L);
    }
}
