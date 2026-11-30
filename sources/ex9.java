// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ex9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hx9 b;

    public /* synthetic */ ex9(hx9 hx9Var, byte b) {
        this.a = b;
        this.b = hx9Var;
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
        gl.d3(r8.t0);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int tabSize;
        int max;
        byte b = this.a;
        hx9 hx9Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                drb drbVar = hx9Var.e;
                hx9Var.c0 = false;
                hx9Var.W = hx9Var.getScrollX() + hx9Var.a0;
                tabSize = hx9Var.getTabSize();
                int ceil = ((int) Math.ceil(r3 / tabSize)) - 1;
                hx9Var.V = ceil;
                hx9Var.U = ceil;
                if (hx9Var.e(ceil) && ceil >= 0 && ceil < drbVar.getChildCount()) {
                    try {
                        hx9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    hx9Var.e0 = 0.0f;
                    hx9Var.w = 0.0f;
                    View childAt = drbVar.getChildAt(ceil);
                    hx9Var.s = childAt;
                    hx9Var.d0 = childAt.getX() - hx9Var.getScrollX();
                    hx9Var.s.invalidate();
                    drbVar.invalidate();
                    hx9Var.j();
                    hx9Var.invalidate();
                    break;
                }
                break;
            default:
                long currentTimeMillis = System.currentTimeMillis() - hx9Var.s0;
                if (currentTimeMillis >= 3000) {
                    if (currentTimeMillis >= 5000) {
                        max = Math.max(1, gl.M(4.0f));
                        break;
                    } else {
                        max = Math.max(1, gl.M(2.0f));
                        break;
                    }
                } else {
                    max = Math.max(1, gl.M(1.0f));
                    break;
                }
        }
    }
}
