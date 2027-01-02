// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class a8f extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new a8f());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        b8f b8fVar = (b8f) view;
        boolean z2 = false;
        if (zefVar.s) {
            b8fVar.e();
        } else {
            Object obj = zefVar.H;
            if (obj == null) {
                if (zefVar.C == -2) {
                    b8fVar.b(zefVar.r, zefVar.e);
                } else {
                    b8fVar.c((zefVar.z & 1) != 0, zefVar.r, zefVar.e);
                }
            } else if (obj instanceof xvb) {
                if (zefVar.J) {
                    b8fVar.a(zefVar.y, (xvb) obj, zefVar.e);
                } else {
                    b8fVar.f((xvb) obj, zefVar.e);
                }
            }
        }
        if (ogfVar != null && ogfVar.n3 && b8fVar.I) {
            z2 = true;
        }
        b8fVar.setReorder(z2);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new b8f(i, aveVar, context);
    }
}
