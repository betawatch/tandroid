// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class tn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ do4 b;

    public /* synthetic */ tn4(do4 do4Var, byte b) {
        this.a = b;
        this.b = do4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        do4 do4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = do4Var.o;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    do4Var.o.setImageDrawable(null);
                    break;
                }
                break;
            case 1:
                ImageView imageView2 = do4Var.o;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    do4Var.o.setImageDrawable(null);
                    break;
                }
                break;
            case 2:
                if (do4Var.b() && do4Var.c()) {
                    float f = do4Var.T[0];
                    if (do4Var.b.B(f >= ((float) do4Var.B) * 0.5f, f, do4Var.K) && !do4Var.y) {
                        do4Var.y = true;
                        do4Var.q(true);
                        if (!do4Var.A) {
                            do4Var.A = true;
                            pm.i3(do4Var.W, 1500L);
                            break;
                        }
                    }
                }
                break;
            case 3:
                pm.h3(new tn4(do4Var, objArr == true ? 1 : 0));
                break;
            default:
                do4Var.getClass();
                pm.h3(new tn4(do4Var, b2));
                break;
        }
    }
}
