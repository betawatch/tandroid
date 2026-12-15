// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class jib extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new jib());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        kib kibVar = (kib) view;
        Object obj = zhcVar.H;
        TLRPC.WebPage webPage = obj instanceof TLRPC.WebPage ? (TLRPC.WebPage) obj : null;
        View.OnClickListener onClickListener = zhcVar.E;
        jo joVar = kibVar.e;
        ImageView imageView = kibVar.b;
        ImageView imageView2 = kibVar.c;
        boolean z2 = (webPage == null || (webPage instanceof TLRPC.TL_webPagePending)) ? false : true;
        imageView.setAlpha(z2 ? 1.0f : 0.0f);
        imageView.setScaleX(z2 ? 1.0f : 0.4f);
        imageView.setScaleY(z2 ? 1.0f : 0.4f);
        imageView2.setAlpha(z2 ? 0.0f : 1.0f);
        imageView2.setScaleX(z2 ? 0.4f : 1.0f);
        imageView2.setScaleY(z2 ? 0.4f : 1.0f);
        jo joVar2 = kibVar.d;
        if (z2) {
            joVar2.c(TextUtils.isEmpty(webPage.site_name) ? webPage.title : webPage.site_name, false, true);
            joVar.c(webPage.description, false, true);
        } else {
            joVar2.c(kibVar.h, false, true);
            joVar.c(kibVar.n, false, true);
        }
        kibVar.f.setOnClickListener(onClickListener);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new kib(context);
    }
}
