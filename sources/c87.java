// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class c87 implements SeekBar.OnSeekBarChangeListener {
    public final u04 a = new u04(this, 28);
    public final /* synthetic */ e87 b;

    public c87(e87 e87Var) {
        this.b = e87Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            l97 l97Var = (l97) seekBar.getTag();
            short s = e87.J0;
            l97Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        e87 e87Var = this.b;
        if (e87Var.g0 != null) {
            e87Var.e0.removeCallbacks(this.a);
        }
        e87Var.g0 = (l97) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.e0.postDelayed(this.a, 500L);
    }
}
