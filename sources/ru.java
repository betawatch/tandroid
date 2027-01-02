// default package

import android.text.TextUtils;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                i4h.o(lVar.P, str, false, null);
                break;
        }
    }
}
