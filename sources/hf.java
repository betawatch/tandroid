// default package

import android.view.animation.Animation;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hf implements Animation.AnimationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((kf) obj).r1.setAlpha(0.0f);
                break;
            case 1:
                ((yu4) obj).f.post(new ap4(this, (byte) 9));
                break;
            default:
                l87 l87Var = ((j87) obj).x;
                l87Var.S = false;
                l87Var.o();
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
                yu4 yu4Var = (yu4) obj;
                yu4Var.i.setEnabled(false);
                yu4Var.g.setVisibility(0);
                yu4Var.h.setVisibility(0);
                break;
            default:
                ((j87) obj).x.S = true;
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
