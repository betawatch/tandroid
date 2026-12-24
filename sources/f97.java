// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class f97 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ g97 a;

    public f97(g97 g97Var) {
        this.a = g97Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            t97 t97Var = (t97) seekBar.getTag();
            y87 y87Var = (y87) this.a.P.get(t97Var.c);
            if (y87Var != null) {
                y87Var.u(i == 0);
            }
            t97Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        g97 g97Var = this.a;
        if (g97Var.Q != null) {
            g97Var.L.removeMessages(2);
        }
        g97Var.Q = (t97) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.L.sendEmptyMessageDelayed(2, 500L);
    }
}
