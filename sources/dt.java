// default package

import android.text.TextUtils;
import org.telegram.ui.o;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dt implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;
    public final /* synthetic */ String c;

    public /* synthetic */ dt(o oVar, String str, byte b) {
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
                jt0 jt0Var = oVar.i0.c0;
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                jt0Var.setText(str);
                jt0 jt0Var2 = oVar.i0.c0;
                jt0Var2.setSelection(jt0Var2.getText().length());
                gl.F3(oVar.i0.c0);
                break;
            default:
                y01.o(oVar.M, str, false, null);
                break;
        }
    }
}
