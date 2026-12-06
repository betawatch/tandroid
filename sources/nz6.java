// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class nz6 implements SeekBar.OnSeekBarChangeListener {
    public final lw3 a = new lw3(this, 29);
    public final /* synthetic */ pz6 b;

    public nz6(pz6 pz6Var) {
        this.b = pz6Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            x07 x07Var = (x07) seekBar.getTag();
            short s = pz6.G0;
            x07Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        pz6 pz6Var = this.b;
        if (pz6Var.d0 != null) {
            pz6Var.b0.removeCallbacks(this.a);
        }
        pz6Var.d0 = (x07) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
