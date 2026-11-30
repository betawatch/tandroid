// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class fbb extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new fbb());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        gbb gbbVar = (gbb) view;
        Object obj = tacVar.H;
        TLRPC.WebPage webPage = obj instanceof TLRPC.WebPage ? (TLRPC.WebPage) obj : null;
        View.OnClickListener onClickListener = tacVar.E;
        hn hnVar = gbbVar.e;
        ImageView imageView = gbbVar.b;
        ImageView imageView2 = gbbVar.c;
        boolean z2 = (webPage == null || (webPage instanceof TLRPC.TL_webPagePending)) ? false : true;
        imageView.setAlpha(z2 ? 1.0f : 0.0f);
        imageView.setScaleX(z2 ? 1.0f : 0.4f);
        imageView.setScaleY(z2 ? 1.0f : 0.4f);
        imageView2.setAlpha(z2 ? 0.0f : 1.0f);
        imageView2.setScaleX(z2 ? 0.4f : 1.0f);
        imageView2.setScaleY(z2 ? 0.4f : 1.0f);
        hn hnVar2 = gbbVar.d;
        if (z2) {
            hnVar2.c(TextUtils.isEmpty(webPage.site_name) ? webPage.title : webPage.site_name, false, true);
            hnVar.c(webPage.description, false, true);
        } else {
            hnVar2.c(gbbVar.h, false, true);
            hnVar.c(gbbVar.n, false, true);
        }
        gbbVar.f.setOnClickListener(onClickListener);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new gbb(context);
    }
}
