// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class isb extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new isb());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        jsb jsbVar = (jsb) view;
        Object obj = lceVar.H;
        TLRPC.WebPage webPage = obj instanceof TLRPC.WebPage ? (TLRPC.WebPage) obj : null;
        View.OnClickListener onClickListener = lceVar.E;
        ip ipVar = jsbVar.e;
        ImageView imageView = jsbVar.b;
        ImageView imageView2 = jsbVar.c;
        boolean z2 = (webPage == null || (webPage instanceof TLRPC.TL_webPagePending)) ? false : true;
        imageView.setAlpha(z2 ? 1.0f : 0.0f);
        imageView.setScaleX(z2 ? 1.0f : 0.4f);
        imageView.setScaleY(z2 ? 1.0f : 0.4f);
        imageView2.setAlpha(z2 ? 0.0f : 1.0f);
        imageView2.setScaleX(z2 ? 0.4f : 1.0f);
        imageView2.setScaleY(z2 ? 0.4f : 1.0f);
        ip ipVar2 = jsbVar.d;
        if (z2) {
            ipVar2.c(TextUtils.isEmpty(webPage.site_name) ? webPage.title : webPage.site_name, false, true);
            ipVar.c(webPage.description, false, true);
        } else {
            ipVar2.c(jsbVar.h, false, true);
            ipVar.c(jsbVar.n, false, true);
        }
        jsbVar.f.setOnClickListener(onClickListener);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new jsb(context);
    }
}
