// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class dw6 implements SeekBar.OnSeekBarChangeListener {
    public final i04 a = new i04(this, 27);
    public final /* synthetic */ fw6 b;

    public dw6(fw6 fw6Var) {
        this.b = fw6Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            nx6 nx6Var = (nx6) seekBar.getTag();
            short s = fw6.G0;
            nx6Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        fw6 fw6Var = this.b;
        if (fw6Var.d0 != null) {
            fw6Var.b0.removeCallbacks(this.a);
        }
        fw6Var.d0 = (nx6) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
