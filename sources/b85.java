// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b85 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l85 b;

    public /* synthetic */ b85(l85 l85Var, byte b) {
        this.a = b;
        this.b = l85Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        l85 l85Var = this.b;
        switch (b) {
            case 0:
                if (!l85Var.a() && !l85Var.d) {
                    l85Var.d = false;
                    if (!l85Var.f) {
                        l85Var.f = true;
                        l85Var.b.c();
                    }
                    if (!l85Var.e) {
                        l85Var.a.dismiss();
                        break;
                    }
                }
                break;
            default:
                if (!l85Var.a() && !l85Var.d) {
                    l85Var.d = false;
                    if (!l85Var.f) {
                        l85Var.f = true;
                        l85Var.b.c();
                    }
                    if (!l85Var.e) {
                        l85Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
