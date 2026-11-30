// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class by6 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ cy6 a;

    public by6(cy6 cy6Var) {
        this.a = cy6Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            oy6 oy6Var = (oy6) seekBar.getTag();
            ux6 ux6Var = (ux6) this.a.M.get(oy6Var.c);
            if (ux6Var != null) {
                ux6Var.u(i == 0);
            }
            oy6Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        cy6 cy6Var = this.a;
        if (cy6Var.N != null) {
            cy6Var.I.removeMessages(2);
        }
        cy6Var.N = (oy6) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
