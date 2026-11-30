// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ky implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ trb c;

    public /* synthetic */ ky(Context context, trb trbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = trbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new y2b(this.b, this.c).show();
                break;
            case 1:
                new y2b(this.b, this.c).show();
                break;
            case 2:
                new y2b(this.b, this.c).show();
                break;
            default:
                new y2b(this.b, this.c).show();
                break;
        }
    }
}
