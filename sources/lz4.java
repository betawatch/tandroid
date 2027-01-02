// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lz4 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new lz4());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        p2a p2aVar = (p2a) view;
        p2aVar.setUser((w8d) zefVar.H);
        CharSequence charSequence = zefVar.n;
        if (charSequence != null) {
            p2aVar.setSubtitle(charSequence);
            p2aVar.setSubtitleColorKey(eve.l5);
        }
        p2aVar.setOptions(zefVar.E);
        p2aVar.setDivider(z);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        p2a p2aVar = new p2a(context, false, false, aveVar, false);
        p2aVar.setCellBackgroundVisible(false);
        return p2aVar;
    }
}
