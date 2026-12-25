// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class q87 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ r87 a;

    public q87(r87 r87Var) {
        this.a = r87Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            e97 e97Var = (e97) seekBar.getTag();
            j87 j87Var = (j87) this.a.P.get(e97Var.c);
            if (j87Var != null) {
                j87Var.u(i == 0);
            }
            e97Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        r87 r87Var = this.a;
        if (r87Var.Q != null) {
            r87Var.L.removeMessages(2);
        }
        r87Var.Q = (e97) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.L.sendEmptyMessageDelayed(2, 500L);
    }
}
