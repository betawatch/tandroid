// default package

import android.view.animation.Animation;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jf implements Animation.AnimationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((lf) obj).r1.setAlpha(0.0f);
                break;
            case 1:
                ((dv4) obj).f.post(new yo4(this, (byte) 11));
                break;
            default:
                r87 r87Var = ((p87) obj).x;
                r87Var.S = false;
                r87Var.o();
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        byte b = this.a;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                break;
            case 1:
                dv4 dv4Var = (dv4) obj;
                dv4Var.i.setEnabled(false);
                dv4Var.g.setVisibility(0);
                dv4Var.h.setVisibility(0);
                break;
            default:
                ((p87) obj).x.S = true;
                break;
        }
    }

    private final void a(Animation animation) {
    }

    private final void b(Animation animation) {
    }

    private final void c(Animation animation) {
    }

    private final void d(Animation animation) {
    }
}
