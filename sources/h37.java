// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class h37 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ i37 a;

    public h37(i37 i37Var) {
        this.a = i37Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            v37 v37Var = (v37) seekBar.getTag();
            a37 a37Var = (a37) this.a.P.get(v37Var.c);
            if (a37Var != null) {
                a37Var.u(i == 0);
            }
            v37Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        i37 i37Var = this.a;
        if (i37Var.Q != null) {
            i37Var.L.removeMessages(2);
        }
        i37Var.Q = (v37) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.L.sendEmptyMessageDelayed(2, 500L);
    }
}
