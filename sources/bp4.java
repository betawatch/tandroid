// default package

import android.os.Bundle;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bp4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n6f b;

    public /* synthetic */ bp4(n6f n6fVar, byte b) {
        this.a = b;
        this.b = n6fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n6f n6fVar = this.b;
        switch (b) {
            case 0:
                if (n6fVar.getParentLayout() != null) {
                    n6fVar.L = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", n6fVar.a);
                    ku1 ku1Var = new ku1(bundle);
                    ku1Var.Sa = true;
                    n6fVar.presentFragment(ku1Var);
                    break;
                }
                break;
            case 1:
                n6fVar.G0();
                n6fVar.K0();
                break;
            case 2:
                n6fVar.G0();
                break;
            case 3:
                n6fVar.a1(true);
                break;
            case 4:
                n6fVar.E0 = null;
                n6fVar.h1(true, false);
                break;
            case 5:
                n6fVar.finishPreviewFragment();
                break;
            default:
                n6fVar.R.postOnAnimation(new bp4(n6fVar, (byte) 2));
                break;
        }
    }
}
