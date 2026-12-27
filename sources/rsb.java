// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class rsb extends xoe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ptb c;

    public /* synthetic */ rsb(ptb ptbVar, Context context, byte b) {
        this.a = b;
        this.c = ptbVar;
        this.b = context;
    }

    @Override // xoe
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((ktb) view).b(i2);
                break;
            default:
                ((ktb) view).b(i2);
                break;
        }
    }

    @Override // xoe
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        ptb ptbVar = this.c;
        switch (b) {
        }
        return new ktb(ptbVar, context);
    }

    @Override // xoe
    public final int e() {
        switch (this.a) {
            case 0:
                return 2;
            default:
                return 1;
        }
    }

    @Override // xoe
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
