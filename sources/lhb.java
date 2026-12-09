// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class lhb extends erc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ kib c;

    public /* synthetic */ lhb(kib kibVar, Context context, byte b) {
        this.a = b;
        this.c = kibVar;
        this.b = context;
    }

    @Override // erc
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((fib) view).b(i2);
                break;
            default:
                ((fib) view).b(i2);
                break;
        }
    }

    @Override // erc
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        kib kibVar = this.c;
        switch (b) {
        }
        return new fib(kibVar, context);
    }

    @Override // erc
    public final int e() {
        switch (this.a) {
            case 0:
                return 2;
            default:
                return 1;
        }
    }

    @Override // erc
    public final int h(int i) {
        switch (this.a) {
            case 0:
                if (i == 0) {
                    return 0;
                }
                return this.c.C1;
            default:
                return 5;
        }
    }
}
