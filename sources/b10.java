// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class b10 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ z6c c;

    public /* synthetic */ b10(Context context, z6c z6cVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = z6cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new uhb(this.b, this.c).show();
                break;
            case 1:
                new uhb(this.b, this.c).show();
                break;
            case 2:
                new uhb(this.b, this.c).show();
                break;
            default:
                new uhb(this.b, this.c).show();
                break;
        }
    }
}
