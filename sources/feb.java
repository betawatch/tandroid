// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class feb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ leb b;

    public /* synthetic */ feb(leb lebVar, byte b) {
        this.a = b;
        this.b = lebVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        leb lebVar = this.b;
        switch (b) {
            case 0:
                lebVar.U0();
                break;
            default:
                lebVar.X0();
                break;
        }
    }
}
