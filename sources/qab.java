// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qab extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lb8 b;
    public final /* synthetic */ pcb c;

    /* JADX WARN: Multi-variable type inference failed */
    public qab(pcb pcbVar, int i, lb8 lb8Var) {
        this.c = pcbVar;
        this.a = i;
        this.b = lb8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        pcb pcbVar = this.c;
        pcbVar.M1();
        xab xabVar = pcbVar.a2;
        byte b = this.a;
        xabVar.setVisibility(b == 0 ? 0 : 8);
        pcbVar.p2.setVisibility(b == 1 ? 0 : 8);
        pcbVar.y2.setVisibility(b == 2 ? 0 : 8);
        pcbVar.A2.setVisibility(b == 3 ? 0 : 8);
        pcbVar.B2();
        pcbVar.b3 = null;
        lb8 lb8Var = this.b;
        if (lb8Var != null) {
            lb8Var.run();
        }
    }
}
