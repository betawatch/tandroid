// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class jz6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tz6 b;

    public /* synthetic */ jz6(tz6 tz6Var, byte b) {
        this.a = b;
        this.b = tz6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        tz6 tz6Var = this.b;
        switch (b) {
            case 0:
                tz6Var.dismiss();
                break;
            default:
                if (tz6Var.r.g()) {
                    tz6Var.f.getClass();
                    i07.j(2);
                }
                tz6Var.dismiss();
                break;
        }
    }
}
