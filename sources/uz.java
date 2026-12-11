// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class uz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ewb c;

    public /* synthetic */ uz(Context context, ewb ewbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = ewbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new j7b(this.b, this.c).show();
                break;
            case 1:
                new j7b(this.b, this.c).show();
                break;
            case 2:
                new j7b(this.b, this.c).show();
                break;
            default:
                new j7b(this.b, this.c).show();
                break;
        }
    }
}
