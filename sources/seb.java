// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class seb extends noc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ rfb c;

    public /* synthetic */ seb(rfb rfbVar, Context context, byte b) {
        this.a = b;
        this.c = rfbVar;
        this.b = context;
    }

    @Override // noc
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((mfb) view).b(i2);
                break;
            default:
                ((mfb) view).b(i2);
                break;
        }
    }

    @Override // noc
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        rfb rfbVar = this.c;
        switch (b) {
        }
        return new mfb(rfbVar, context);
    }

    @Override // noc
    public final int e() {
        switch (this.a) {
            case 0:
                return 2;
            default:
                return 1;
        }
    }

    @Override // noc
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
