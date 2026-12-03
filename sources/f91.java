// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.SparseArray;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class f91 extends AnimatorListenerAdapter {
    public final /* synthetic */ i91 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ int e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ g91 h;

    public f91(g91 g91Var, i91 i91Var, float f, float f2, float f3, int i, boolean z) {
        this.h = g91Var;
        this.a = i91Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = i;
        this.f = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        float f = this.b;
        i91 i91Var = this.a;
        i91Var.a = f;
        i91Var.b = this.c;
        i91Var.c = this.d;
        this.h.invalidate();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        g91 g91Var = this.h;
        SparseArray sparseArray = g91Var.w;
        int i = this.e;
        sparseArray.remove(i);
        if (this.f) {
            return;
        }
        g91Var.x.remove(i);
    }
}
