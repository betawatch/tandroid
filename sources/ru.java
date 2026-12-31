// default package

import android.text.TextUtils;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ru implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ String c;

    public /* synthetic */ ru(l lVar, String str, byte b) {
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
                yc ycVar = lVar.l0.f0;
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                ycVar.setText(str);
                yc ycVar2 = lVar.l0.f0;
                ycVar2.setSelection(ycVar2.getText().length());
                pm.J3(lVar.l0.f0);
                break;
            default:
                j4h.o(lVar.P, str, false, null);
                break;
        }
    }
}
