// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ wqb c;

    public /* synthetic */ kz(Context context, wqb wqbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = wqbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new y1b(this.b, this.c).show();
                break;
            case 1:
                new y1b(this.b, this.c).show();
                break;
            case 2:
                new y1b(this.b, this.c).show();
                break;
            default:
                new y1b(this.b, this.c).show();
                break;
        }
    }
}
