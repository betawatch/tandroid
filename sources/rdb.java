// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class rdb extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new rdb());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        sdb sdbVar = (sdb) view;
        Object obj = hdcVar.H;
        TLRPC.WebPage webPage = obj instanceof TLRPC.WebPage ? (TLRPC.WebPage) obj : null;
        View.OnClickListener onClickListener = hdcVar.E;
        hn hnVar = sdbVar.e;
        ImageView imageView = sdbVar.b;
        ImageView imageView2 = sdbVar.c;
        boolean z2 = (webPage == null || (webPage instanceof TLRPC.TL_webPagePending)) ? false : true;
        imageView.setAlpha(z2 ? 1.0f : 0.0f);
        imageView.setScaleX(z2 ? 1.0f : 0.4f);
        imageView.setScaleY(z2 ? 1.0f : 0.4f);
        imageView2.setAlpha(z2 ? 0.0f : 1.0f);
        imageView2.setScaleX(z2 ? 0.4f : 1.0f);
        imageView2.setScaleY(z2 ? 0.4f : 1.0f);
        hn hnVar2 = sdbVar.d;
        if (z2) {
            hnVar2.c(TextUtils.isEmpty(webPage.site_name) ? webPage.title : webPage.site_name, false, true);
            hnVar.c(webPage.description, false, true);
        } else {
            hnVar2.c(sdbVar.h, false, true);
            hnVar.c(sdbVar.n, false, true);
        }
        sdbVar.f.setOnClickListener(onClickListener);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new sdb(context);
    }
}
