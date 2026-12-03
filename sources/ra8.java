// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
