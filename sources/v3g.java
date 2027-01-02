// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class v3g extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new v3g());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        w3g w3gVar = (w3g) view;
        y1d y1dVar = (y1d) zefVar.H;
        w3gVar.getClass();
        v1d v1dVar = y1dVar.manifest;
        if (v1dVar != null) {
            scd scdVar = v1dVar.icon;
            if (scdVar != null) {
                w3gVar.b.q(vo5.p(k6g.c(scdVar)), "28_28", null, y1dVar.manifest);
            }
            w3gVar.c.setText(y1dVar.manifest.name);
            w3gVar.d.setText(pm.L0(y1dVar.manifest.url, false));
        }
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new w3g(context, aveVar);
    }
}
