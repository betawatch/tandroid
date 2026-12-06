// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class g2b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i2b b;

    public /* synthetic */ g2b(i2b i2bVar, byte b) {
        this.a = b;
        this.b = i2bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i2b i2bVar = this.b;
        switch (b) {
            case 0:
                i2bVar.k0 = false;
                break;
            case 1:
                i2bVar.k0 = false;
                break;
            case 2:
                i2bVar.P.setVisibility(4);
                break;
            case 3:
                i2bVar.z0 = i2bVar.y0;
                i2bVar.d(i2bVar.b0);
                break;
            default:
                i2bVar.A0 = 1.0f;
                FrameLayout frameLayout = i2bVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(i2bVar.A0);
                i2bVar.invalidate();
                break;
        }
    }
}
