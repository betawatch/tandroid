// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dxe extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ oxe e;

    /* JADX WARN: Multi-variable type inference failed */
    public dxe(oxe oxeVar, boolean z, int i, int i2, boolean z2) {
        this.e = oxeVar;
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = z2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        oxe oxeVar = this.e;
        oxeVar.w1 = null;
        FrameLayout[] frameLayoutArr = oxeVar.Q0;
        int i = this.c;
        boolean z = this.b;
        if (!this.a) {
            frameLayoutArr[i].setVisibility(4);
        } else if (frameLayoutArr[z ? 1 : 0].getVisibility() == 0) {
            frameLayoutArr[z ? 1 : 0].setAlpha(1.0f);
            frameLayoutArr[z ? 1 : 0].setVisibility(4);
        }
        byte b = oxeVar.b;
        if (b == 1 || b == 2) {
            oxeVar.O0[this.d ? (char) 0 : (char) 2].setVisibility(4);
        } else if (i == 1) {
            frameLayoutArr[z ? 1 : 0].setAlpha(0.0f);
        }
    }
}
