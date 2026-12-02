// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class ra8 extends peb {
    public final /* synthetic */ hib I;
    public final /* synthetic */ ob8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra8(ob8 ob8Var, Context context, ta8 ta8Var, w73 w73Var, hib hibVar) {
        super(context, ta8Var, w73Var);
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
