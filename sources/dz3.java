// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dz3 extends ln8 {
    public final /* synthetic */ byte Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dz3(Context context, int i, ave aveVar, byte b) {
        super(i, aveVar, context);
        this.Q = b;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.Q) {
            case 0:
                if (!ek5.b(this)) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                if (!ek5.b(this)) {
                    super.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        switch (this.Q) {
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
