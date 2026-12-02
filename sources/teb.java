// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class teb extends ooc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ sfb c;

    public /* synthetic */ teb(sfb sfbVar, Context context, byte b) {
        this.a = b;
        this.c = sfbVar;
        this.b = context;
    }

    @Override // ooc
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((nfb) view).b(i2);
                break;
            default:
                ((nfb) view).b(i2);
                break;
        }
    }

    @Override // ooc
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        sfb sfbVar = this.c;
        switch (b) {
        }
        return new nfb(sfbVar, context);
    }

    @Override // ooc
    public final int e() {
        switch (this.a) {
            case 0:
                return 2;
            default:
                return 1;
        }
    }

    @Override // ooc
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
