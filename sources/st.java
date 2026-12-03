// default package

import android.text.TextUtils;
import org.telegram.ui.o;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class st implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;
    public final /* synthetic */ String c;

    public /* synthetic */ st(o oVar, String str, byte b) {
        this.a = b;
        this.b = oVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        o oVar = this.b;
        switch (b) {
            case 0:
                wt0 wt0Var = oVar.i0.c0;
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                wt0Var.setText(str);
                wt0 wt0Var2 = oVar.i0.c0;
                wt0Var2.setSelection(wt0Var2.getText().length());
                pl.G3(oVar.i0.c0);
                break;
            default:
                l11.o(oVar.M, str, false, null);
                break;
        }
    }
}
