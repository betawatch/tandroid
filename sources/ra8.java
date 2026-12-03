// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class ra8 extends peb {
    public final /* synthetic */ hib I;
    public final /* synthetic */ ob8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra8(ob8 ob8Var, Context context, ta8 ta8Var, x73 x73Var, hib hibVar) {
        super(context, ta8Var, x73Var);
        this.J = ob8Var;
        this.I = hibVar;
    }

    @Override // peb
    public final void b(boolean z) {
        jb8 jb8Var = this.J.K1;
        if (jb8Var != null) {
            hib hibVar = ((yhb) jb8Var).d;
            hibVar.i1 = z;
            hibVar.U();
        }
    }

    @Override // peb
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
