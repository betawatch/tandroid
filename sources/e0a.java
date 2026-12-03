// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class e0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h0a b;

    public /* synthetic */ e0a(h0a h0aVar, byte b) {
        this.a = b;
        this.b = h0aVar;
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
        pl.e3(r8.t0);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int tabSize;
        int max;
        byte b = this.a;
        h0a h0aVar = this.b;
        int i = 1;
        switch (b) {
            case 0:
                kub kubVar = h0aVar.e;
                h0aVar.c0 = false;
                h0aVar.W = h0aVar.getScrollX() + h0aVar.a0;
                tabSize = h0aVar.getTabSize();
                int ceil = ((int) Math.ceil(r3 / tabSize)) - 1;
                h0aVar.V = ceil;
                h0aVar.U = ceil;
                if (h0aVar.e(ceil) && ceil >= 0 && ceil < kubVar.getChildCount()) {
                    try {
                        h0aVar.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    h0aVar.e0 = 0.0f;
                    h0aVar.w = 0.0f;
                    View childAt = kubVar.getChildAt(ceil);
                    h0aVar.s = childAt;
                    h0aVar.d0 = childAt.getX() - h0aVar.getScrollX();
                    h0aVar.s.invalidate();
                    kubVar.invalidate();
                    h0aVar.j();
                    h0aVar.invalidate();
                    break;
                }
                break;
            default:
                long currentTimeMillis = System.currentTimeMillis() - h0aVar.s0;
                if (currentTimeMillis >= 3000) {
                    if (currentTimeMillis >= 5000) {
                        max = Math.max(1, pl.M(4.0f));
                        break;
                    } else {
                        max = Math.max(1, pl.M(2.0f));
                        break;
                    }
                } else {
                    max = Math.max(1, pl.M(1.0f));
                    break;
                }
        }
    }
}
