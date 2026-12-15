// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class ejb extends zsc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ dkb c;

    public /* synthetic */ ejb(dkb dkbVar, Context context, byte b) {
        this.a = b;
        this.c = dkbVar;
        this.b = context;
    }

    @Override // zsc
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((xjb) view).b(i2);
                break;
            default:
                ((xjb) view).b(i2);
                break;
        }
    }

    @Override // zsc
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        dkb dkbVar = this.c;
        switch (b) {
        }
        return new xjb(dkbVar, context);
    }

    @Override // zsc
    public final int e() {
        switch (this.a) {
            case 0:
                return 2;
            default:
                return 1;
        }
    }

    @Override // zsc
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
