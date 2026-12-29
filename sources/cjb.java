// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class cjb extends ijf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ xjb c;

    public /* synthetic */ cjb(xjb xjbVar, Context context, byte b) {
        this.a = b;
        this.c = xjbVar;
        this.b = context;
    }

    @Override // ijf
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((sjb) view).b(i2);
                break;
            default:
                ((sjb) view).b(i2);
                break;
        }
    }

    @Override // ijf
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        xjb xjbVar = this.c;
        switch (b) {
        }
        return new sjb(xjbVar, context);
    }

    @Override // ijf
    public final int e() {
        switch (this.a) {
            case 0:
                return 2;
            default:
                return 1;
        }
    }

    @Override // ijf
    public final int h(int i) {
        switch (this.a) {
            case 0:
                if (i == 0) {
                    return 0;
                }
                return this.c.F1;
            default:
                return 5;
        }
    }
}
