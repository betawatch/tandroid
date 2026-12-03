// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ rtb c;

    public /* synthetic */ jz(Context context, rtb rtbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = rtbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new v4b(this.b, this.c).show();
                break;
            case 1:
                new v4b(this.b, this.c).show();
                break;
            case 2:
                new v4b(this.b, this.c).show();
                break;
            default:
                new v4b(this.b, this.c).show();
                break;
        }
    }
}
