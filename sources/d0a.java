// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class d0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g0a b;

    public /* synthetic */ d0a(g0a g0aVar, byte b) {
        this.a = b;
        this.b = g0aVar;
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
        ol.d3(r8.t0);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int tabSize;
        int max;
        byte b = this.a;
        g0a g0aVar = this.b;
        int i = 1;
        switch (b) {
            case 0:
                kub kubVar = g0aVar.e;
                g0aVar.c0 = false;
                g0aVar.W = g0aVar.getScrollX() + g0aVar.a0;
                tabSize = g0aVar.getTabSize();
                int ceil = ((int) Math.ceil(r3 / tabSize)) - 1;
                g0aVar.V = ceil;
                g0aVar.U = ceil;
                if (g0aVar.e(ceil) && ceil >= 0 && ceil < kubVar.getChildCount()) {
                    try {
                        g0aVar.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    g0aVar.e0 = 0.0f;
                    g0aVar.w = 0.0f;
                    View childAt = kubVar.getChildAt(ceil);
                    g0aVar.s = childAt;
                    g0aVar.d0 = childAt.getX() - g0aVar.getScrollX();
                    g0aVar.s.invalidate();
                    kubVar.invalidate();
                    g0aVar.j();
                    g0aVar.invalidate();
                    break;
                }
                break;
            default:
                long currentTimeMillis = System.currentTimeMillis() - g0aVar.s0;
                if (currentTimeMillis >= 3000) {
                    if (currentTimeMillis >= 5000) {
                        max = Math.max(1, ol.M(4.0f));
                        break;
                    } else {
                        max = Math.max(1, ol.M(2.0f));
                        break;
                    }
                } else {
                    max = Math.max(1, ol.M(1.0f));
                    break;
                }
        }
    }
}
