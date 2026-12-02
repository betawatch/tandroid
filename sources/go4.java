// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class go4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qo4 b;

    public /* synthetic */ go4(qo4 qo4Var, byte b) {
        this.a = b;
        this.b = qo4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        qo4 qo4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = qo4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    qo4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 1:
                ImageView imageView2 = qo4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    qo4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 2:
                if (qo4Var.b() && qo4Var.c()) {
                    float f = qo4Var.S[0];
                    if (qo4Var.b.C(f >= ((float) qo4Var.A) * 0.5f, f, qo4Var.J) && !qo4Var.x) {
                        qo4Var.x = true;
                        qo4Var.q(true);
                        if (!qo4Var.z) {
                            qo4Var.z = true;
                            ol.e3(qo4Var.V, 1500L);
                            break;
                        }
                    }
                }
                break;
            case 3:
                ol.d3(new go4(qo4Var, objArr == true ? 1 : 0));
                break;
            default:
                qo4Var.getClass();
                ol.d3(new go4(qo4Var, b2));
                break;
        }
    }
}
