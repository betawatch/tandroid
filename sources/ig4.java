// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ig4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r9g r9gVar;
        w9g w9gVar;
        switch (this.a) {
            case 0:
                jg4 jg4Var = (jg4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    ng4 ng4Var = jg4Var.N;
                    ng4Var.a = true;
                    ng4Var.b = true;
                }
                if (z2) {
                    jg4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(jg4Var.e0 - currentTimeMillis) > 30) {
                    jg4Var.e0 = currentTimeMillis;
                    jg4Var.h0.run();
                    break;
                }
                break;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (r9gVar = zVar.R) != null && (w9gVar = r9gVar.g) != null && w9gVar.w && !w9gVar.x) {
                    w9gVar.l(z4, z5, z6);
                    break;
                }
                break;
        }
    }
}
