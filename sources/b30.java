// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class b30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d40 b;
    public final /* synthetic */ bvb c;

    public /* synthetic */ b30(d40 d40Var, bvb bvbVar, byte b) {
        this.a = b;
        this.b = d40Var;
        this.c = bvbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        ave aveVar;
        byte b = this.a;
        bvb bvbVar = this.c;
        d40 d40Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) d40Var.b;
                aveVar = d40Var.K0;
                break;
            case 1:
                frameLayout = (FrameLayout) d40Var.b;
                aveVar = d40Var.K0;
                break;
            case 2:
                frameLayout = (FrameLayout) d40Var.b;
                aveVar = d40Var.K0;
                break;
            default:
                frameLayout = (FrameLayout) d40Var.b;
                aveVar = d40Var.K0;
                break;
        }
        qm8.v(frameLayout, aveVar, bvbVar, false);
    }
}
