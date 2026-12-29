// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class fq4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq4 b;

    public /* synthetic */ fq4(pq4 pq4Var, byte b) {
        this.a = b;
        this.b = pq4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        pq4 pq4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = pq4Var.o;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    pq4Var.o.setImageDrawable(null);
                    break;
                }
                break;
            case 1:
                ImageView imageView2 = pq4Var.o;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    pq4Var.o.setImageDrawable(null);
                    break;
                }
                break;
            case 2:
                if (pq4Var.b() && pq4Var.c()) {
                    float f = pq4Var.T[0];
                    if (pq4Var.b.x(f >= ((float) pq4Var.B) * 0.5f, f, pq4Var.K) && !pq4Var.y) {
                        pq4Var.y = true;
                        pq4Var.q(true);
                        if (!pq4Var.A) {
                            pq4Var.A = true;
                            nm.i3(pq4Var.W, 1500L);
                            break;
                        }
                    }
                }
                break;
            case 3:
                nm.h3(new fq4(pq4Var, objArr == true ? 1 : 0));
                break;
            default:
                pq4Var.getClass();
                nm.h3(new fq4(pq4Var, b2));
                break;
        }
    }
}
