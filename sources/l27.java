// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class l27 implements SeekBar.OnSeekBarChangeListener {
    public final hw6 a = new hw6(this, (byte) 2);
    public final /* synthetic */ n27 b;

    public l27(n27 n27Var) {
        this.b = n27Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            v37 v37Var = (v37) seekBar.getTag();
            short s = n27.J0;
            v37Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        n27 n27Var = this.b;
        if (n27Var.g0 != null) {
            n27Var.e0.removeCallbacks(this.a);
        }
        n27Var.g0 = (v37) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.e0.postDelayed(this.a, 500L);
    }
}
