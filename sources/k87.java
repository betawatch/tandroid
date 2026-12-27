// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class k87 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ l87 a;

    public k87(l87 l87Var) {
        this.a = l87Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            x87 x87Var = (x87) seekBar.getTag();
            d87 d87Var = (d87) this.a.P.get(x87Var.c);
            if (d87Var != null) {
                d87Var.u(i == 0);
            }
            x87Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        l87 l87Var = this.a;
        if (l87Var.Q != null) {
            l87Var.L.removeMessages(2);
        }
        l87Var.Q = (x87) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.L.sendEmptyMessageDelayed(2, 500L);
    }
}
