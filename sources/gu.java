// default package

import android.text.TextUtils;
import org.telegram.ui.o;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;
    public final /* synthetic */ String c;

    public /* synthetic */ gu(o oVar, String str, byte b) {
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
                uu0 uu0Var = oVar.l0.f0;
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                uu0Var.setText(str);
                uu0 uu0Var2 = oVar.l0.f0;
                uu0Var2.setSelection(uu0Var2.getText().length());
                cm.H3(oVar.l0.f0);
                break;
            default:
                l21.o(oVar.P, str, false, null);
                break;
        }
    }
}
