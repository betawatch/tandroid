// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t94 implements ja4, zo5 {
    public final /* synthetic */ ea4 a;

    public /* synthetic */ t94(ea4 ea4Var) {
        this.a = ea4Var;
    }

    @Override // zo5
    public final void y0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (!z || z2) {
            return;
        }
        ea4 ea4Var = this.a;
        if (ea4Var.h0 >= 1.0f) {
            ea4Var.post(new s94(ea4Var, (byte) 1));
        }
    }

    @Override // zo5
    public final void b0(ImageReceiver imageReceiver) {
    }

    @Override // zo5
    public final void P0(int i, Drawable drawable) {
    }
}
