// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class o5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r5a b;

    public /* synthetic */ o5a(r5a r5aVar, byte b) {
        this.a = b;
        this.b = r5aVar;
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
        bm.g3(r8.t0);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int tabSize;
        int max;
        byte b = this.a;
        r5a r5aVar = this.b;
        int i = 1;
        switch (b) {
            case 0:
                d1c d1cVar = r5aVar.e;
                r5aVar.c0 = false;
                r5aVar.W = r5aVar.getScrollX() + r5aVar.a0;
                tabSize = r5aVar.getTabSize();
                int ceil = ((int) Math.ceil(r3 / tabSize)) - 1;
                r5aVar.V = ceil;
                r5aVar.U = ceil;
                if (r5aVar.e(ceil) && ceil >= 0 && ceil < d1cVar.getChildCount()) {
                    try {
                        r5aVar.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    r5aVar.e0 = 0.0f;
                    r5aVar.w = 0.0f;
                    View childAt = d1cVar.getChildAt(ceil);
                    r5aVar.s = childAt;
                    r5aVar.d0 = childAt.getX() - r5aVar.getScrollX();
                    r5aVar.s.invalidate();
                    d1cVar.invalidate();
                    r5aVar.j();
                    r5aVar.invalidate();
                    break;
                }
                break;
            default:
                long currentTimeMillis = System.currentTimeMillis() - r5aVar.s0;
                if (currentTimeMillis >= 3000) {
                    if (currentTimeMillis >= 5000) {
                        max = Math.max(1, bm.M(4.0f));
                        break;
                    } else {
                        max = Math.max(1, bm.M(2.0f));
                        break;
                    }
                } else {
                    max = Math.max(1, bm.M(1.0f));
                    break;
                }
        }
    }
}
