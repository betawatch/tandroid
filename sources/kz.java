// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ stb c;

    public /* synthetic */ kz(Context context, stb stbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = stbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new w4b(this.b, this.c).show();
                break;
            case 1:
                new w4b(this.b, this.c).show();
                break;
            case 2:
                new w4b(this.b, this.c).show();
                break;
            default:
                new w4b(this.b, this.c).show();
                break;
        }
    }
}
