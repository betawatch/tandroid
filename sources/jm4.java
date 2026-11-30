// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jm4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ um4 b;

    public /* synthetic */ jm4(um4 um4Var, byte b) {
        this.a = b;
        this.b = um4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        um4 um4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = um4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    um4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 1:
                ImageView imageView2 = um4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    um4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 2:
                if (um4Var.b() && um4Var.c()) {
                    float f = um4Var.S[0];
                    if (um4Var.b.G(f >= ((float) um4Var.A) * 0.5f, f, um4Var.J) && !um4Var.x) {
                        um4Var.x = true;
                        um4Var.q(true);
                        if (!um4Var.z) {
                            um4Var.z = true;
                            gl.e3(um4Var.V, 1500L);
                            break;
                        }
                    }
                }
                break;
            case 3:
                gl.d3(new jm4(um4Var, objArr == true ? 1 : 0));
                break;
            default:
                um4Var.getClass();
                gl.d3(new jm4(um4Var, b2));
                break;
        }
    }
}
