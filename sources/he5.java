// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class he5 implements Runnable, m28 {
    public boolean a;
    public boolean b;
    public boolean c;
    public final /* synthetic */ q28 d;
    public final /* synthetic */ bt6 e;
    public final /* synthetic */ c f;
    public final /* synthetic */ int h;

    public he5(q28 q28Var, bt6 bt6Var, c cVar, int i) {
        this.d = q28Var;
        this.e = bt6Var;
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
                bf5 e = bf5.e(this.h);
                kb5 kb5Var = new kb5(this, (byte) 4);
                e.k(false);
                if (e.e < 0) {
                    kb5Var.run();
                } else {
                    e.v.add(kb5Var);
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
                if (((pe5) obj).d) {
                    return;
                }
            }
            run();
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.i4) {
            a();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        an.r(this);
        this.d.n(this, q28.i4);
        this.e.run();
    }
}
