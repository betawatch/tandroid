// default package

import android.text.TextUtils;
import org.telegram.ui.o;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class et implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;
    public final /* synthetic */ String c;

    public /* synthetic */ et(o oVar, String str, byte b) {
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
                xs0 xs0Var = oVar.i0.c0;
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                xs0Var.setText(str);
                xs0 xs0Var2 = oVar.i0.c0;
                xs0Var2.setSelection(xs0Var2.getText().length());
                hl.F3(oVar.i0.c0);
                break;
            default:
                n01.o(oVar.M, str, false, null);
                break;
        }
    }
}
