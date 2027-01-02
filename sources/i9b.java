// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class i9b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k9b b;

    public /* synthetic */ i9b(k9b k9bVar, byte b) {
        this.a = b;
        this.b = k9bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k9b k9bVar = this.b;
        switch (b) {
            case 0:
                v9b v9bVar = k9bVar.m0;
                v9bVar.b0 = 0.0f;
                v9bVar.V();
                break;
            default:
                v9b v9bVar2 = k9bVar.m0;
                v9bVar2.a0 = 0.0f;
                v9bVar2.d0 = 0.0f;
                v9bVar2.V();
                break;
        }
    }
}
