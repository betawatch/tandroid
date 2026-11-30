// default package

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r5d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s5d b;

    public /* synthetic */ r5d(s5d s5dVar, byte b) {
        this.a = b;
        this.b = s5dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s5d s5dVar = this.b;
        switch (b) {
            case 0:
                if (s5dVar.w != 0) {
                    s5dVar.i(false);
                    break;
                }
                break;
            default:
                int i = s5dVar.H - 1;
                s5dVar.H = i;
                if (i == 0) {
                    View view = s5dVar.F;
                    RectF rectF = g4d.e;
                    WeakHashMap weakHashMap = zjc.a;
                    s5dVar.k(g4d.a(sjc.a(view), view, view.getRootView()), false);
                    break;
                }
                break;
        }
    }
}
