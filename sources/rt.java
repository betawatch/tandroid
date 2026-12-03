// default package

import android.text.TextUtils;
import org.telegram.ui.o;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rt implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;
    public final /* synthetic */ String c;

    public /* synthetic */ rt(o oVar, String str, byte b) {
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
                vt0 vt0Var = oVar.i0.c0;
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                vt0Var.setText(str);
                vt0 vt0Var2 = oVar.i0.c0;
                vt0Var2.setSelection(vt0Var2.getText().length());
                ol.F3(oVar.i0.c0);
                break;
            default:
                k11.o(oVar.M, str, false, null);
                break;
        }
    }
}
