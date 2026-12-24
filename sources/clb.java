// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class clb extends gwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ bmb c;

    public /* synthetic */ clb(bmb bmbVar, Context context, byte b) {
        this.a = b;
        this.c = bmbVar;
        this.b = context;
    }

    @Override // gwc
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((vlb) view).b(i2);
                break;
            default:
                ((vlb) view).b(i2);
                break;
        }
    }

    @Override // gwc
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        bmb bmbVar = this.c;
        switch (b) {
        }
        return new vlb(bmbVar, context);
    }

    @Override // gwc
    public final int e() {
        switch (this.a) {
            case 0:
                return 2;
            default:
                return 1;
        }
    }

    @Override // gwc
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
