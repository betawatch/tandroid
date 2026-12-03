// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
