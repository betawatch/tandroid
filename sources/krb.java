// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class krb extends lj6 {
    public final /* synthetic */ mrb x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public krb(mrb mrbVar, Context context, float f) {
        super(context, f);
        this.x0 = mrbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.x0.d.invalidate();
        super.invalidate();
    }
}
