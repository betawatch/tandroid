// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class sib extends nsc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ rjb c;

    public /* synthetic */ sib(rjb rjbVar, Context context, byte b) {
        this.a = b;
        this.c = rjbVar;
        this.b = context;
    }

    @Override // nsc
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((ljb) view).b(i2);
                break;
            default:
                ((ljb) view).b(i2);
                break;
        }
    }

    @Override // nsc
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        rjb rjbVar = this.c;
        switch (b) {
        }
        return new ljb(rjbVar, context);
    }

    @Override // nsc
    public final int e() {
        switch (this.a) {
            case 0:
                return 2;
            default:
                return 1;
        }
    }

    @Override // nsc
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
