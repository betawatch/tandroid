// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ wie c;

    public /* synthetic */ k00(Context context, wie wieVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = wieVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new i7b(this.b, this.c).show();
                break;
            case 1:
                new i7b(this.b, this.c).show();
                break;
            case 2:
                new i7b(this.b, this.c).show();
                break;
            default:
                new i7b(this.b, this.c).show();
                break;
        }
    }
}
