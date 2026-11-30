// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class qbb extends elc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ocb c;

    public /* synthetic */ qbb(ocb ocbVar, Context context, byte b) {
        this.a = b;
        this.c = ocbVar;
        this.b = context;
    }

    @Override // elc
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((jcb) view).b(i2);
                break;
            default:
                ((jcb) view).b(i2);
                break;
        }
    }

    @Override // elc
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        ocb ocbVar = this.c;
        switch (b) {
        }
        return new jcb(ocbVar, context);
    }

    @Override // elc
    public final int e() {
        switch (this.a) {
            case 0:
                return 2;
            default:
                return 1;
        }
    }

    @Override // elc
    public final int h(int i) {
        switch (this.a) {
            case 0:
                if (i == 0) {
                    return 0;
                }
                return this.c.G1;
            default:
                return 5;
        }
    }
}
