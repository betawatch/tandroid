// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class c30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e40 b;
    public final /* synthetic */ jxb c;

    public /* synthetic */ c30(e40 e40Var, jxb jxbVar, byte b) {
        this.a = b;
        this.b = e40Var;
        this.c = jxbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        wue wueVar;
        byte b = this.a;
        jxb jxbVar = this.c;
        e40 e40Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) e40Var.b;
                wueVar = e40Var.K0;
                break;
            case 1:
                frameLayout = (FrameLayout) e40Var.b;
                wueVar = e40Var.K0;
                break;
            case 2:
                frameLayout = (FrameLayout) e40Var.b;
                wueVar = e40Var.K0;
                break;
            default:
                frameLayout = (FrameLayout) e40Var.b;
                wueVar = e40Var.K0;
                break;
        }
        qp8.v(frameLayout, wueVar, jxbVar, false);
    }
}
