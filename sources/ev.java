// default package

import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import org.telegram.ui.j;
import org.telegram.ui.o;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ev extends WebChromeClient {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ ev(KeyEvent.Callback callback, byte b) {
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
                if (oVar.P != null) {
                    oVar.Q.setVisibility(4);
                    oVar.Q.removeView(oVar.P);
                    WebChromeClient.CustomViewCallback customViewCallback = oVar.T;
                    if (customViewCallback != null && !customViewCallback.getClass().getName().contains(".chromium.")) {
                        oVar.T.onCustomViewHidden();
                    }
                    oVar.P = null;
                    break;
                }
                break;
            default:
                super.onHideCustomView();
                nx3 nx3Var = (nx3) callback;
                FrameLayout frameLayout = nx3Var.k1;
                if (nx3Var.j1 != null) {
                    nx3Var.b.setVisibility(0);
                    frameLayout.setVisibility(4);
                    frameLayout.removeView(nx3Var.j1);
                    WebChromeClient.CustomViewCallback customViewCallback2 = nx3Var.l1;
                    if (customViewCallback2 != null && !customViewCallback2.getClass().getName().contains(".chromium.")) {
                        nx3Var.l1.onCustomViewHidden();
                    }
                    nx3Var.j1 = null;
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
                if (oVar.P == null) {
                    oVar.P = view;
                    oVar.T = customViewCallback;
                    pl.f3(new c1(this, (byte) 21), 100L);
                    break;
                } else {
                    customViewCallback.onCustomViewHidden();
                    break;
                }
            default:
                nx3 nx3Var = (nx3) callback;
                FrameLayout frameLayout = nx3Var.k1;
                if (nx3Var.j1 == null && !nx3Var.C0()) {
                    nx3Var.A0();
                    nx3Var.j1 = view;
                    nx3Var.b.setVisibility(4);
                    frameLayout.setVisibility(0);
                    frameLayout.addView(view, j0f.c(-1.0f, -1));
                    nx3Var.l1 = customViewCallback;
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
