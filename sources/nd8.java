// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class nd8 extends zr9 {
    public final /* synthetic */ qub I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nd8(qub qubVar, Context context, ce8 ce8Var, Bitmap bitmap, Bitmap bitmap2, po0 po0Var) {
        super(context, ce8Var, bitmap, bitmap2, po0Var);
        this.I = qubVar;
    }

    @Override // zr9
    public final void g(p31 p31Var) {
        int indexOf = p31.a.indexOf(p31Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        qub qubVar = this.I;
        qubVar.O0.b(indexOf);
        qubVar.s(p31Var);
    }
}
