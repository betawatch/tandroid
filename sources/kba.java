// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class kba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nba b;

    public /* synthetic */ kba(nba nbaVar, byte b) {
        this.a = b;
        this.b = nbaVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if (r8.u0 != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
    
        if (r8.u0 == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0023, code lost:
    
        if (r8.u0 != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0049, code lost:
    
        r2 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x004a, code lost:
    
        r8.scrollBy(r0 * r2, 0);
        cm.f3(r8.w0);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int tabSize;
        int max;
        byte b = this.a;
        nba nbaVar = this.b;
        int i = 1;
        switch (b) {
            case 0:
                y6c y6cVar = nbaVar.e;
                nbaVar.f0 = false;
                nbaVar.c0 = nbaVar.getScrollX() + nbaVar.d0;
                tabSize = nbaVar.getTabSize();
                int ceil = ((int) Math.ceil(r3 / tabSize)) - 1;
                nbaVar.b0 = ceil;
                nbaVar.a0 = ceil;
                if (nbaVar.e(ceil) && ceil >= 0 && ceil < y6cVar.getChildCount()) {
                    try {
                        nbaVar.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    nbaVar.h0 = 0.0f;
                    nbaVar.w = 0.0f;
                    View childAt = y6cVar.getChildAt(ceil);
                    nbaVar.s = childAt;
                    nbaVar.g0 = childAt.getX() - nbaVar.getScrollX();
                    nbaVar.s.invalidate();
                    y6cVar.invalidate();
                    nbaVar.j();
                    nbaVar.invalidate();
                    break;
                }
                break;
            default:
                long currentTimeMillis = System.currentTimeMillis() - nbaVar.v0;
                if (currentTimeMillis >= 3000) {
                    if (currentTimeMillis >= 5000) {
                        max = Math.max(1, cm.M(4.0f));
                        break;
                    } else {
                        max = Math.max(1, cm.M(2.0f));
                        break;
                    }
                } else {
                    max = Math.max(1, cm.M(1.0f));
                    break;
                }
        }
    }
}
