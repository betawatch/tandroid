// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bi4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w9g w9gVar;
        bag bagVar;
        switch (this.a) {
            case 0:
                ci4 ci4Var = (ci4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    fi4 fi4Var = ci4Var.N;
                    fi4Var.a = true;
                    fi4Var.b = true;
                }
                if (z2) {
                    ci4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(ci4Var.e0 - currentTimeMillis) > 30) {
                    ci4Var.e0 = currentTimeMillis;
                    ci4Var.h0.run();
                    break;
                }
                break;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (w9gVar = zVar.R) != null && (bagVar = w9gVar.g) != null && bagVar.w && !bagVar.x) {
                    bagVar.l(z4, z5, z6);
                    break;
                }
                break;
        }
    }
}
