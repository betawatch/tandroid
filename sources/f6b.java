// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class f6b extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new f6b());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        g6b g6bVar = (g6b) view;
        Object obj = zefVar.H;
        xcd xcdVar = obj instanceof xcd ? (xcd) obj : null;
        View.OnClickListener onClickListener = zefVar.E;
        xo xoVar = g6bVar.e;
        ImageView imageView = g6bVar.b;
        ImageView imageView2 = g6bVar.c;
        boolean z2 = (xcdVar == null || (xcdVar instanceof mdd)) ? false : true;
        imageView.setAlpha(z2 ? 1.0f : 0.0f);
        imageView.setScaleX(z2 ? 1.0f : 0.4f);
        imageView.setScaleY(z2 ? 1.0f : 0.4f);
        imageView2.setAlpha(z2 ? 0.0f : 1.0f);
        imageView2.setScaleX(z2 ? 0.4f : 1.0f);
        imageView2.setScaleY(z2 ? 0.4f : 1.0f);
        xo xoVar2 = g6bVar.d;
        if (z2) {
            xoVar2.c(TextUtils.isEmpty(xcdVar.site_name) ? xcdVar.title : xcdVar.site_name, false, true);
            xoVar.c(xcdVar.description, false, true);
        } else {
            xoVar2.c(g6bVar.h, false, true);
            xoVar.c(g6bVar.n, false, true);
        }
        g6bVar.f.setOnClickListener(onClickListener);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new g6b(context);
    }
}
