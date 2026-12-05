// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class d07 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ e07 a;

    public d07(e07 e07Var) {
        this.a = e07Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            r07 r07Var = (r07) seekBar.getTag();
            wz6 wz6Var = (wz6) this.a.M.get(r07Var.c);
            if (wz6Var != null) {
                wz6Var.u(i == 0);
            }
            r07Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        e07 e07Var = this.a;
        if (e07Var.N != null) {
            e07Var.I.removeMessages(2);
        }
        e07Var.N = (r07) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
