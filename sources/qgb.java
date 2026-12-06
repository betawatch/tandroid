// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class qgb extends kqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ohb c;

    public /* synthetic */ qgb(ohb ohbVar, Context context, byte b) {
        this.a = b;
        this.c = ohbVar;
        this.b = context;
    }

    @Override // kqc
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((jhb) view).b(i2);
                break;
            default:
                ((jhb) view).b(i2);
                break;
        }
    }

    @Override // kqc
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        ohb ohbVar = this.c;
        switch (b) {
        }
        return new jhb(ohbVar, context);
    }

    @Override // kqc
    public final int e() {
        switch (this.a) {
            case 0:
                return 2;
            default:
                return 1;
        }
    }

    @Override // kqc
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
