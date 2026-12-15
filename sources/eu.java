// default package

import android.text.TextUtils;
import org.telegram.ui.o;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                gu0 gu0Var = oVar.i0.c0;
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                gu0Var.setText(str);
                gu0 gu0Var2 = oVar.i0.c0;
                gu0Var2.setSelection(gu0Var2.getText().length());
                bm.H3(oVar.i0.c0);
                break;
            default:
                v11.o(oVar.M, str, false, null);
                break;
        }
    }
}
