// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class mx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ px9 b;

    public /* synthetic */ mx9(px9 px9Var, byte b) {
        this.a = b;
        this.b = px9Var;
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
        hm.c3(r8.t0);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int tabSize;
        int max;
        byte b = this.a;
        px9 px9Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                qrb qrbVar = px9Var.e;
                px9Var.c0 = false;
                px9Var.W = px9Var.getScrollX() + px9Var.a0;
                tabSize = px9Var.getTabSize();
                int ceil = ((int) Math.ceil(r3 / tabSize)) - 1;
                px9Var.V = ceil;
                px9Var.U = ceil;
                if (px9Var.e(ceil) && ceil >= 0 && ceil < qrbVar.getChildCount()) {
                    try {
                        px9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    px9Var.e0 = 0.0f;
                    px9Var.w = 0.0f;
                    View childAt = qrbVar.getChildAt(ceil);
                    px9Var.s = childAt;
                    px9Var.d0 = childAt.getX() - px9Var.getScrollX();
                    px9Var.s.invalidate();
                    qrbVar.invalidate();
                    px9Var.j();
                    px9Var.invalidate();
                    break;
                }
                break;
            default:
                long currentTimeMillis = System.currentTimeMillis() - px9Var.s0;
                if (currentTimeMillis >= 3000) {
                    if (currentTimeMillis >= 5000) {
                        max = Math.max(1, hm.L(4.0f));
                        break;
                    } else {
                        max = Math.max(1, hm.L(2.0f));
                        break;
                    }
                } else {
                    max = Math.max(1, hm.L(1.0f));
                    break;
                }
        }
    }
}
