// default package

import android.text.TextUtils;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ev implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;
    public final /* synthetic */ String c;

    public /* synthetic */ ev(o oVar, String str, byte b) {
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
                ad adVar = oVar.l0.f0;
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                adVar.setText(str);
                ad adVar2 = oVar.l0.f0;
                adVar2.setSelection(adVar2.getText().length());
                an.J3(oVar.l0.f0);
                break;
            default:
                g31.o(oVar.P, str, false, null);
                break;
        }
    }
}
