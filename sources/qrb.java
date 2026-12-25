// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class qrb extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new qrb());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        rrb rrbVar = (rrb) view;
        Object obj = yrcVar.H;
        TLRPC.WebPage webPage = obj instanceof TLRPC.WebPage ? (TLRPC.WebPage) obj : null;
        View.OnClickListener onClickListener = yrcVar.E;
        kp kpVar = rrbVar.e;
        ImageView imageView = rrbVar.b;
        ImageView imageView2 = rrbVar.c;
        boolean z2 = (webPage == null || (webPage instanceof TLRPC.TL_webPagePending)) ? false : true;
        imageView.setAlpha(z2 ? 1.0f : 0.0f);
        imageView.setScaleX(z2 ? 1.0f : 0.4f);
        imageView.setScaleY(z2 ? 1.0f : 0.4f);
        imageView2.setAlpha(z2 ? 0.0f : 1.0f);
        imageView2.setScaleX(z2 ? 0.4f : 1.0f);
        imageView2.setScaleY(z2 ? 0.4f : 1.0f);
        kp kpVar2 = rrbVar.d;
        if (z2) {
            kpVar2.c(TextUtils.isEmpty(webPage.site_name) ? webPage.title : webPage.site_name, false, true);
            kpVar.c(webPage.description, false, true);
        } else {
            kpVar2.c(rrbVar.h, false, true);
            kpVar.c(rrbVar.n, false, true);
        }
        rrbVar.f.setOnClickListener(onClickListener);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new rrb(context);
    }
}
