// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class cn8 extends na9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jn8 b;

    public /* synthetic */ cn8(jn8 jn8Var, byte b) {
        this.a = b;
        this.b = jn8Var;
    }

    @Override // na9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        jn8 jn8Var = this.b;
        switch (b) {
            case 0:
                jn8Var.b.invalidate();
                jn8Var.E0();
                break;
            default:
                jn8Var.b.invalidate();
                jn8Var.E0();
                break;
        }
    }
}
