// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class o6b extends krf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ j7b c;

    public /* synthetic */ o6b(j7b j7bVar, Context context, byte b) {
        this.a = b;
        this.c = j7bVar;
        this.b = context;
    }

    @Override // krf
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((e7b) view).b(i2);
                break;
            default:
                ((e7b) view).b(i2);
                break;
        }
    }

    @Override // krf
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        j7b j7bVar = this.c;
        switch (b) {
        }
        return new e7b(j7bVar, context);
    }

    @Override // krf
    public final int e() {
        switch (this.a) {
            case 0:
                return 2;
            default:
                return 1;
        }
    }

    @Override // krf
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
