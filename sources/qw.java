// default package

import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import org.telegram.ui.j;
import org.telegram.ui.o;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qw extends WebChromeClient {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ qw(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                super.onHideCustomView();
                o oVar = ((j) callback).y;
                if (oVar.S != null) {
                    oVar.T.setVisibility(4);
                    oVar.T.removeView(oVar.S);
                    WebChromeClient.CustomViewCallback customViewCallback = oVar.W;
                    if (customViewCallback != null && !customViewCallback.getClass().getName().contains(".chromium.")) {
                        oVar.W.onCustomViewHidden();
                    }
                    oVar.S = null;
                    break;
                }
                break;
            default:
                super.onHideCustomView();
                l24 l24Var = (l24) callback;
                FrameLayout frameLayout = l24Var.n1;
                if (l24Var.m1 != null) {
                    l24Var.b.setVisibility(0);
                    frameLayout.setVisibility(4);
                    frameLayout.removeView(l24Var.m1);
                    WebChromeClient.CustomViewCallback customViewCallback2 = l24Var.o1;
                    if (customViewCallback2 != null && !customViewCallback2.getClass().getName().contains(".chromium.")) {
                        l24Var.o1.onCustomViewHidden();
                    }
                    l24Var.m1 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                o oVar = ((j) callback).y;
                if (oVar.S == null) {
                    oVar.S = view;
                    oVar.W = customViewCallback;
                    cn.h3(new b1(this, (byte) 24), 100L);
                    break;
                } else {
                    customViewCallback.onCustomViewHidden();
                    break;
                }
            default:
                l24 l24Var = (l24) callback;
                FrameLayout frameLayout = l24Var.n1;
                if (l24Var.m1 == null && !l24Var.D0()) {
                    l24Var.B0();
                    l24Var.m1 = view;
                    l24Var.b.setVisibility(4);
                    frameLayout.setVisibility(0);
                    frameLayout.addView(view, eff.c(-1.0f, -1));
                    l24Var.o1 = customViewCallback;
                    break;
                } else {
                    customViewCallback.onCustomViewHidden();
                    break;
                }
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        switch (this.a) {
            case 0:
                onShowCustomView(view, customViewCallback);
                break;
            default:
                onShowCustomView(view, customViewCallback);
                break;
        }
    }
}
