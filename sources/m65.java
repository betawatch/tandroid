// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class m65 implements Runnable, nt7 {
    public boolean a;
    public final /* synthetic */ rt7 b;
    public final /* synthetic */ e86 c;
    public final /* synthetic */ c d;

    public m65(rt7 rt7Var, e86 e86Var, c cVar) {
        this.b = rt7Var;
        this.c = e86Var;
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
                if (((u65) obj).d) {
                    return;
                }
            }
            run();
        }
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.e4) {
            a();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        pl.r(this);
        this.b.n(this, rt7.e4);
        this.c.run();
    }
}
