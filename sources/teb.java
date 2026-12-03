// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
