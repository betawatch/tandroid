// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class hz6 implements SeekBar.OnSeekBarChangeListener {
    public final hw3 a = new hw3(this, 29);
    public final /* synthetic */ jz6 b;

    public hz6(jz6 jz6Var) {
        this.b = jz6Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            r07 r07Var = (r07) seekBar.getTag();
            short s = jz6.G0;
            r07Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        jz6 jz6Var = this.b;
        if (jz6Var.d0 != null) {
            jz6Var.b0.removeCallbacks(this.a);
        }
        jz6Var.d0 = (r07) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
