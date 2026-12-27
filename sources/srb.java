// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class srb extends ine {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ qsb c;

    public /* synthetic */ srb(qsb qsbVar, Context context, byte b) {
        this.a = b;
        this.c = qsbVar;
        this.b = context;
    }

    @Override // ine
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((lsb) view).b(i2);
                break;
            default:
                ((lsb) view).b(i2);
                break;
        }
    }

    @Override // ine
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        qsb qsbVar = this.c;
        switch (b) {
        }
        return new lsb(qsbVar, context);
    }

    @Override // ine
    public final int e() {
        switch (this.a) {
            case 0:
                return 2;
            default:
                return 1;
        }
    }

    @Override // ine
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
