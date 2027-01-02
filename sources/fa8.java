// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fa8 implements wu4, m8, qk {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ja8 b;

    public /* synthetic */ fa8(ja8 ja8Var, byte b) {
        this.a = b;
        this.b = ja8Var;
    }

    @Override // wu4
    public final boolean d(vp6 vp6Var) {
        byte b = this.a;
        ja8 ja8Var = this.b;
        switch (b) {
        }
        return ja8Var.b.containsValue(vp6Var);
    }

    @Override // m8
    public final void p(KeyEvent keyEvent) {
        ja8 ja8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (ja8Var = this.b).O) != null && o8Var.isShowing()) {
            ja8Var.O.d(true);
        }
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        ja8 ja8Var = this.b;
        switch (b) {
            case 3:
                ja8Var.g0(ja8Var.b, ja8Var.c, z, i);
                ja8Var.finishFragment();
                break;
            default:
                ja8Var.g0(ja8Var.b, ja8Var.c, z, i);
                ja8Var.finishFragment();
                break;
        }
    }
}
