// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ hvb c;

    public /* synthetic */ kz(Context context, hvb hvbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = hvbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new i6b(this.b, this.c).show();
                break;
            case 1:
                new i6b(this.b, this.c).show();
                break;
            case 2:
                new i6b(this.b, this.c).show();
                break;
            default:
                new i6b(this.b, this.c).show();
                break;
        }
    }
}
