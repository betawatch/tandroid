// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gw6 implements SeekBar.OnSeekBarChangeListener {
    public final ci6 a = new ci6(this, (byte) 5);
    public final /* synthetic */ iw6 b;

    public gw6(iw6 iw6Var) {
        this.b = iw6Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            qx6 qx6Var = (qx6) seekBar.getTag();
            short s = iw6.J0;
            qx6Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        iw6 iw6Var = this.b;
        if (iw6Var.g0 != null) {
            iw6Var.e0.removeCallbacks(this.a);
        }
        iw6Var.g0 = (qx6) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.e0.postDelayed(this.a, 500L);
    }
}
