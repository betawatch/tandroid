// default package

import android.text.TextUtils;
import org.telegram.ui.o;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;
    public final /* synthetic */ String c;

    public /* synthetic */ eu(o oVar, String str, byte b) {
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
                cu0 cu0Var = oVar.i0.c0;
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                cu0Var.setText(str);
                cu0 cu0Var2 = oVar.i0.c0;
                cu0Var2.setSelection(cu0Var2.getText().length());
                bm.I3(oVar.i0.c0);
                break;
            default:
                s11.o(oVar.M, str, false, null);
                break;
        }
    }
}
