// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
