// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class j87 implements SeekBar.OnSeekBarChangeListener {
    public final z04 a = new z04(this, 28);
    public final /* synthetic */ l87 b;

    public j87(l87 l87Var) {
        this.b = l87Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            t97 t97Var = (t97) seekBar.getTag();
            short s = l87.J0;
            t97Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        l87 l87Var = this.b;
        if (l87Var.g0 != null) {
            l87Var.e0.removeCallbacks(this.a);
        }
        l87Var.g0 = (t97) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.e0.postDelayed(this.a, 500L);
    }
}
