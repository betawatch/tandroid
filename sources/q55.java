// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class q55 implements Runnable, fq7 {
    public boolean a;
    public boolean b;
    public boolean c;
    public final /* synthetic */ jq7 d;
    public final /* synthetic */ hh6 e;
    public final /* synthetic */ c f;
    public final /* synthetic */ int h;

    public q55(jq7 jq7Var, hh6 hh6Var, c cVar, int i) {
        this.d = jq7Var;
        this.e = hh6Var;
        this.f = cVar;
        this.h = i;
    }

    public final void a() {
        if (this.a) {
            return;
        }
        c cVar = this.f;
        if (cVar.e != null) {
            int i = 0;
            if (!this.b) {
                this.b = true;
                l65 e = l65.e(this.h);
                c55 c55Var = new c55(this, (byte) 2);
                e.k(false);
                if (e.e < 0) {
                    c55Var.run();
                } else {
                    e.v.add(c55Var);
                }
            }
            if (this.a || !this.c) {
                return;
            }
            ArrayList arrayList = cVar.K;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((y55) obj).d) {
                    return;
                }
            }
            run();
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.i4) {
            a();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        pm.r(this);
        this.d.n(this, jq7.i4);
        this.e.run();
    }
}
