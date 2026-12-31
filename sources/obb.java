// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class obb extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new obb());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        pbb pbbVar = (pbb) view;
        Object obj = affVar.H;
        tcd tcdVar = obj instanceof tcd ? (tcd) obj : null;
        View.OnClickListener onClickListener = affVar.E;
        xo xoVar = pbbVar.e;
        ImageView imageView = pbbVar.b;
        ImageView imageView2 = pbbVar.c;
        boolean z2 = (tcdVar == null || (tcdVar instanceof jdd)) ? false : true;
        imageView.setAlpha(z2 ? 1.0f : 0.0f);
        imageView.setScaleX(z2 ? 1.0f : 0.4f);
        imageView.setScaleY(z2 ? 1.0f : 0.4f);
        imageView2.setAlpha(z2 ? 0.0f : 1.0f);
        imageView2.setScaleX(z2 ? 0.4f : 1.0f);
        imageView2.setScaleY(z2 ? 0.4f : 1.0f);
        xo xoVar2 = pbbVar.d;
        if (z2) {
            xoVar2.c(TextUtils.isEmpty(tcdVar.site_name) ? tcdVar.title : tcdVar.site_name, false, true);
            xoVar.c(tcdVar.description, false, true);
        } else {
            xoVar2.c(pbbVar.h, false, true);
            xoVar.c(pbbVar.n, false, true);
        }
        pbbVar.f.setOnClickListener(onClickListener);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new pbb(context);
    }
}
