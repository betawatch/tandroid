// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class aeb extends tnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ zeb c;

    public /* synthetic */ aeb(zeb zebVar, Context context, byte b) {
        this.a = b;
        this.c = zebVar;
        this.b = context;
    }

    @Override // tnc
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((ueb) view).b(i2);
                break;
            default:
                ((ueb) view).b(i2);
                break;
        }
    }

    @Override // tnc
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        zeb zebVar = this.c;
        switch (b) {
        }
        return new ueb(zebVar, context);
    }

    @Override // tnc
    public final int e() {
        switch (this.a) {
            case 0:
                return 2;
            default:
                return 1;
        }
    }

    @Override // tnc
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
