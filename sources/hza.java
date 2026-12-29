// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class hza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jza b;

    public /* synthetic */ hza(jza jzaVar, byte b) {
        this.a = b;
        this.b = jzaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jza jzaVar = this.b;
        switch (b) {
            case 0:
                if (jzaVar.j.isEmpty()) {
                    jzaVar.i = true;
                    jza.n = null;
                    iza izaVar = jzaVar.f;
                    if (izaVar != null) {
                        izaVar.a = false;
                        jzaVar.f = null;
                    }
                    jzaVar.d.removeView(jzaVar.e);
                    if (jzaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) jzaVar.d.getParent()).removeView(jzaVar.d);
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList = jzaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                break;
        }
    }
}
