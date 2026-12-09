// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class o17 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ p17 a;

    public o17(p17 p17Var) {
        this.a = p17Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            b27 b27Var = (b27) seekBar.getTag();
            h17 h17Var = (h17) this.a.M.get(b27Var.c);
            if (h17Var != null) {
                h17Var.u(i == 0);
            }
            b27Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        p17 p17Var = this.a;
        if (p17Var.N != null) {
            p17Var.I.removeMessages(2);
        }
        p17Var.N = (b27) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
