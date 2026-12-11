// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class i2a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l2a b;

    public /* synthetic */ i2a(l2a l2aVar, byte b) {
        this.a = b;
        this.b = l2aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if (r8.r0 != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
    
        if (r8.r0 == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0023, code lost:
    
        if (r8.r0 != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0049, code lost:
    
        r2 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x004a, code lost:
    
        r8.scrollBy(r0 * r2, 0);
        am.f3(r8.t0);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int tabSize;
        int max;
        byte b = this.a;
        l2a l2aVar = this.b;
        int i = 1;
        switch (b) {
            case 0:
                xwb xwbVar = l2aVar.e;
                l2aVar.c0 = false;
                l2aVar.W = l2aVar.getScrollX() + l2aVar.a0;
                tabSize = l2aVar.getTabSize();
                int ceil = ((int) Math.ceil(r3 / tabSize)) - 1;
                l2aVar.V = ceil;
                l2aVar.U = ceil;
                if (l2aVar.e(ceil) && ceil >= 0 && ceil < xwbVar.getChildCount()) {
                    try {
                        l2aVar.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    l2aVar.e0 = 0.0f;
                    l2aVar.w = 0.0f;
                    View childAt = xwbVar.getChildAt(ceil);
                    l2aVar.s = childAt;
                    l2aVar.d0 = childAt.getX() - l2aVar.getScrollX();
                    l2aVar.s.invalidate();
                    xwbVar.invalidate();
                    l2aVar.j();
                    l2aVar.invalidate();
                    break;
                }
                break;
            default:
                long currentTimeMillis = System.currentTimeMillis() - l2aVar.s0;
                if (currentTimeMillis >= 3000) {
                    if (currentTimeMillis >= 5000) {
                        max = Math.max(1, am.M(4.0f));
                        break;
                    } else {
                        max = Math.max(1, am.M(2.0f));
                        break;
                    }
                } else {
                    max = Math.max(1, am.M(1.0f));
                    break;
                }
        }
    }
}
