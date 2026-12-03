// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hz4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jz4 b;

    public /* synthetic */ hz4(jz4 jz4Var, byte b) {
        this.a = b;
        this.b = jz4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        jz4 jz4Var = this.b;
        switch (b) {
            case 0:
                jz4Var.c(null);
                break;
            default:
                jz4Var.d();
                break;
        }
    }
}
