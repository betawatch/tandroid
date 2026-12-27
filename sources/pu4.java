// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pu4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zu4 b;

    public /* synthetic */ pu4(zu4 zu4Var, byte b) {
        this.a = b;
        this.b = zu4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        zu4 zu4Var = this.b;
        switch (b) {
            case 0:
                zu4Var.f();
                break;
            case 1:
                zu4Var.f();
                break;
            default:
                zu4Var.f();
                break;
        }
    }
}
