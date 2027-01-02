// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cz3 extends vf0 {
    public final /* synthetic */ byte K;
    public final /* synthetic */ ez3 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cz3(ez3 ez3Var, Context context, byte b) {
        super(context);
        this.K = b;
        this.L = ez3Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b = this.K;
        ez3 ez3Var = this.L;
        switch (b) {
            case 0:
                if (!ek5.b(this)) {
                    super.invalidate();
                    ez3Var.f();
                    break;
                }
                break;
            default:
                if (!ek5.b(this)) {
                    super.invalidate();
                    ez3Var.f();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        switch (this.K) {
            case 0:
                if (!ek5.b(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            default:
                if (!ek5.b(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
        }
    }
}
