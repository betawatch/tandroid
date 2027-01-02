// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ira extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hu7 b;
    public final /* synthetic */ bta c;

    /* JADX WARN: Multi-variable type inference failed */
    public ira(bta btaVar, int i, hu7 hu7Var) {
        this.c = btaVar;
        this.a = i;
        this.b = hu7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        bta btaVar = this.c;
        btaVar.P1();
        nra nraVar = btaVar.a2;
        byte b = this.a;
        nraVar.setVisibility(b == 0 ? 0 : 8);
        btaVar.p2.setVisibility(b == 1 ? 0 : 8);
        btaVar.y2.setVisibility(b == 2 ? 0 : 8);
        btaVar.A2.setVisibility(b == 3 ? 0 : 8);
        btaVar.G2();
        btaVar.d3 = null;
        hu7 hu7Var = this.b;
        if (hu7Var != null) {
            hu7Var.run();
        }
    }
}
