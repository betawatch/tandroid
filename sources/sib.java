// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class sib extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new sib());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        tib tibVar = (tib) view;
        Object obj = v6fVar.H;
        d5d d5dVar = obj instanceof d5d ? (d5d) obj : null;
        View.OnClickListener onClickListener = v6fVar.E;
        vo voVar = tibVar.e;
        ImageView imageView = tibVar.b;
        ImageView imageView2 = tibVar.c;
        boolean z2 = (d5dVar == null || (d5dVar instanceof j5d)) ? false : true;
        imageView.setAlpha(z2 ? 1.0f : 0.0f);
        imageView.setScaleX(z2 ? 1.0f : 0.4f);
        imageView.setScaleY(z2 ? 1.0f : 0.4f);
        imageView2.setAlpha(z2 ? 0.0f : 1.0f);
        imageView2.setScaleX(z2 ? 0.4f : 1.0f);
        imageView2.setScaleY(z2 ? 0.4f : 1.0f);
        vo voVar2 = tibVar.d;
        if (z2) {
            voVar2.c(TextUtils.isEmpty(d5dVar.site_name) ? d5dVar.title : d5dVar.site_name, false, true);
            voVar.c(d5dVar.description, false, true);
        } else {
            voVar2.c(tibVar.h, false, true);
            voVar.c(tibVar.n, false, true);
        }
        tibVar.f.setOnClickListener(onClickListener);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new tib(context);
    }
}
