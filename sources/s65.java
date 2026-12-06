// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class s65 implements Runnable, ut7 {
    public boolean a;
    public final /* synthetic */ yt7 b;
    public final /* synthetic */ j86 c;
    public final /* synthetic */ c d;

    public s65(yt7 yt7Var, j86 j86Var, c cVar) {
        this.b = yt7Var;
        this.c = j86Var;
        this.d = cVar;
    }

    public final void a() {
        if (this.a) {
            return;
        }
        c cVar = this.d;
        if (cVar.e != null) {
            ArrayList arrayList = cVar.J;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((a75) obj).d) {
                    return;
                }
            }
            run();
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.e4) {
            a();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        ul.r(this);
        this.b.n(this, yt7.e4);
        this.c.run();
    }
}
