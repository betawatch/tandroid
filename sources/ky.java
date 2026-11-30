// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ky implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ kqb c;

    public /* synthetic */ ky(Context context, kqb kqbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = kqbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new s1b(this.b, this.c).show();
                break;
            case 1:
                new s1b(this.b, this.c).show();
                break;
            case 2:
                new s1b(this.b, this.c).show();
                break;
            default:
                new s1b(this.b, this.c).show();
                break;
        }
    }
}
