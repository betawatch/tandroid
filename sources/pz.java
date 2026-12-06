// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class pz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ nvb c;

    public /* synthetic */ pz(Context context, nvb nvbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = nvbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new r6b(this.b, this.c).show();
                break;
            case 1:
                new r6b(this.b, this.c).show();
                break;
            case 2:
                new r6b(this.b, this.c).show();
                break;
            default:
                new r6b(this.b, this.c).show();
                break;
        }
    }
}
