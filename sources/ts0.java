// default package

import android.animation.AnimatorSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ts0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ws0 b;
    public final /* synthetic */ AnimatorSet c;

    public /* synthetic */ ts0(ws0 ws0Var, AnimatorSet animatorSet, byte b) {
        this.a = b;
        this.b = ws0Var;
        this.c = animatorSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        AnimatorSet animatorSet = this.c;
        ws0 ws0Var = this.b;
        switch (b) {
            case 0:
                ws0Var.c.postOnAnimation(new ts0(ws0Var, animatorSet, (byte) 1));
                break;
            default:
                if (ws0Var.y == animatorSet) {
                    animatorSet.start();
                    break;
                }
                break;
        }
    }
}
