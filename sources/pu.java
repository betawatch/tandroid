// default package

import android.text.TextUtils;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ String c;

    public /* synthetic */ pu(l lVar, String str, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                wc wcVar = lVar.l0.f0;
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                wcVar.setText(str);
                wc wcVar2 = lVar.l0.f0;
                wcVar2.setSelection(wcVar2.getText().length());
                nm.J3(lVar.l0.f0);
                break;
            default:
                e21.o(lVar.P, str, false, null);
                break;
        }
    }
}
