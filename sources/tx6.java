// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class tx6 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ ux6 a;

    public tx6(ux6 ux6Var) {
        this.a = ux6Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            gy6 gy6Var = (gy6) seekBar.getTag();
            mx6 mx6Var = (mx6) this.a.M.get(gy6Var.c);
            if (mx6Var != null) {
                mx6Var.u(i == 0);
            }
            gy6Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        ux6 ux6Var = this.a;
        if (ux6Var.N != null) {
            ux6Var.I.removeMessages(2);
        }
        ux6Var.N = (gy6) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
