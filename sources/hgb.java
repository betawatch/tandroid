// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class hgb extends dqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ fhb c;

    public /* synthetic */ hgb(fhb fhbVar, Context context, byte b) {
        this.a = b;
        this.c = fhbVar;
        this.b = context;
    }

    @Override // dqc
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((ahb) view).b(i2);
                break;
            default:
                ((ahb) view).b(i2);
                break;
        }
    }

    @Override // dqc
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        fhb fhbVar = this.c;
        switch (b) {
        }
        return new ahb(fhbVar, context);
    }

    @Override // dqc
    public final int e() {
        switch (this.a) {
            case 0:
                return 2;
            default:
                return 1;
        }
    }

    @Override // dqc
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
