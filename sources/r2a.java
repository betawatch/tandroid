// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class r2a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u2a b;

    public /* synthetic */ r2a(u2a u2aVar, byte b) {
        this.a = b;
        this.b = u2aVar;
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
        bm.f3(r8.t0);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int tabSize;
        int max;
        byte b = this.a;
        u2a u2aVar = this.b;
        int i = 1;
        switch (b) {
            case 0:
                bxb bxbVar = u2aVar.e;
                u2aVar.c0 = false;
                u2aVar.W = u2aVar.getScrollX() + u2aVar.a0;
                tabSize = u2aVar.getTabSize();
                int ceil = ((int) Math.ceil(r3 / tabSize)) - 1;
                u2aVar.V = ceil;
                u2aVar.U = ceil;
                if (u2aVar.e(ceil) && ceil >= 0 && ceil < bxbVar.getChildCount()) {
                    try {
                        u2aVar.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    u2aVar.e0 = 0.0f;
                    u2aVar.w = 0.0f;
                    View childAt = bxbVar.getChildAt(ceil);
                    u2aVar.s = childAt;
                    u2aVar.d0 = childAt.getX() - u2aVar.getScrollX();
                    u2aVar.s.invalidate();
                    bxbVar.invalidate();
                    u2aVar.j();
                    u2aVar.invalidate();
                    break;
                }
                break;
            default:
                long currentTimeMillis = System.currentTimeMillis() - u2aVar.s0;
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
