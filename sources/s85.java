// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class s85 implements Runnable, qv7 {
    public boolean a;
    public final /* synthetic */ uv7 b;
    public final /* synthetic */ qo6 c;
    public final /* synthetic */ c d;

    public s85(uv7 uv7Var, qo6 qo6Var, c cVar) {
        this.b = uv7Var;
        this.c = qo6Var;
        this.d = cVar;
    }

    public final void a() {
        if (this.a) {
            return;
        }
        c cVar = this.d;
        if (cVar.e != null) {
            ArrayList arrayList = cVar.K;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((a95) obj).d) {
                    return;
                }
            }
            run();
        }
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.e4) {
            a();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        bm.r(this);
        this.b.n(this, uv7.e4);
        this.c.run();
    }
}
