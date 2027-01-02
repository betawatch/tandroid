// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class l08 extends jb9 {
    public final /* synthetic */ j8b I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l08(j8b j8bVar, Context context, a18 a18Var, Bitmap bitmap, Bitmap bitmap2, kn0 kn0Var) {
        super(context, a18Var, bitmap, bitmap2, kn0Var);
        this.I = j8bVar;
    }

    @Override // jb9
    public final void g(x11 x11Var) {
        int indexOf = x11.a.indexOf(x11Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        j8b j8bVar = this.I;
        j8bVar.O0.b(indexOf);
        j8bVar.s(x11Var);
    }
}
