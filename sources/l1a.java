// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class l1a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o1a b;

    public /* synthetic */ l1a(o1a o1aVar, byte b) {
        this.a = b;
        this.b = o1aVar;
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
        o1a o1aVar = this.b;
        int i = 1;
        switch (b) {
            case 0:
                zvb zvbVar = o1aVar.e;
                o1aVar.c0 = false;
                o1aVar.W = o1aVar.getScrollX() + o1aVar.a0;
                tabSize = o1aVar.getTabSize();
                int ceil = ((int) Math.ceil(r3 / tabSize)) - 1;
                o1aVar.V = ceil;
                o1aVar.U = ceil;
                if (o1aVar.e(ceil) && ceil >= 0 && ceil < zvbVar.getChildCount()) {
                    try {
                        o1aVar.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    o1aVar.e0 = 0.0f;
                    o1aVar.w = 0.0f;
                    View childAt = zvbVar.getChildAt(ceil);
                    o1aVar.s = childAt;
                    o1aVar.d0 = childAt.getX() - o1aVar.getScrollX();
                    o1aVar.s.invalidate();
                    zvbVar.invalidate();
                    o1aVar.j();
                    o1aVar.invalidate();
                    break;
                }
                break;
            default:
                long currentTimeMillis = System.currentTimeMillis() - o1aVar.s0;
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
