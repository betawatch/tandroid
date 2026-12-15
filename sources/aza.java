// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cza b;

    public /* synthetic */ aza(cza czaVar, byte b) {
        this.a = b;
        this.b = czaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cza czaVar = this.b;
        switch (b) {
            case 0:
                if (czaVar.j.isEmpty()) {
                    czaVar.i = true;
                    cza.n = null;
                    bza bzaVar = czaVar.f;
                    if (bzaVar != null) {
                        bzaVar.a = false;
                        czaVar.f = null;
                    }
                    czaVar.d.removeView(czaVar.e);
                    if (czaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) czaVar.d.getParent()).removeView(czaVar.d);
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList = czaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                break;
        }
    }
}
