// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class g00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ wue c;

    public /* synthetic */ g00(Context context, wue wueVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = wueVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new d2b(this.b, this.c).show();
                break;
            case 1:
                new d2b(this.b, this.c).show();
                break;
            case 2:
                new d2b(this.b, this.c).show();
                break;
            default:
                new d2b(this.b, this.c).show();
                break;
        }
    }
}
