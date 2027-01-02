// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cx6 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ dx6 a;

    public cx6(dx6 dx6Var) {
        this.a = dx6Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            qx6 qx6Var = (qx6) seekBar.getTag();
            vw6 vw6Var = (vw6) this.a.P.get(qx6Var.c);
            if (vw6Var != null) {
                vw6Var.u(i == 0);
            }
            qx6Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        dx6 dx6Var = this.a;
        if (dx6Var.Q != null) {
            dx6Var.L.removeMessages(2);
        }
        dx6Var.Q = (qx6) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.L.sendEmptyMessageDelayed(2, 500L);
    }
}
