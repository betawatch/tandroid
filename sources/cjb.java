// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class cjb extends xsc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ bkb c;

    public /* synthetic */ cjb(bkb bkbVar, Context context, byte b) {
        this.a = b;
        this.c = bkbVar;
        this.b = context;
    }

    @Override // xsc
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((vjb) view).b(i2);
                break;
            default:
                ((vjb) view).b(i2);
                break;
        }
    }

    @Override // xsc
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        bkb bkbVar = this.c;
        switch (b) {
        }
        return new vjb(bkbVar, context);
    }

    @Override // xsc
    public final int e() {
        switch (this.a) {
            case 0:
                return 2;
            default:
                return 1;
        }
    }

    @Override // xsc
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
