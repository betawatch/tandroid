// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fx6 implements SeekBar.OnSeekBarChangeListener {
    public final l04 a = new l04(this, 27);
    public final /* synthetic */ hx6 b;

    public fx6(hx6 hx6Var) {
        this.b = hx6Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            oy6 oy6Var = (oy6) seekBar.getTag();
            short s = hx6.G0;
            oy6Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        hx6 hx6Var = this.b;
        if (hx6Var.d0 != null) {
            hx6Var.b0.removeCallbacks(this.a);
        }
        hx6Var.d0 = (oy6) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
