// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class nz9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qz9 b;

    public /* synthetic */ nz9(qz9 qz9Var, byte b) {
        this.a = b;
        this.b = qz9Var;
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
        qz9 qz9Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                qtb qtbVar = qz9Var.e;
                qz9Var.c0 = false;
                qz9Var.W = qz9Var.getScrollX() + qz9Var.a0;
                tabSize = qz9Var.getTabSize();
                int ceil = ((int) Math.ceil(r3 / tabSize)) - 1;
                qz9Var.V = ceil;
                qz9Var.U = ceil;
                if (qz9Var.e(ceil) && ceil >= 0 && ceil < qtbVar.getChildCount()) {
                    try {
                        qz9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    qz9Var.e0 = 0.0f;
                    qz9Var.w = 0.0f;
                    View childAt = qtbVar.getChildAt(ceil);
                    qz9Var.s = childAt;
                    qz9Var.d0 = childAt.getX() - qz9Var.getScrollX();
                    qz9Var.s.invalidate();
                    qtbVar.invalidate();
                    qz9Var.j();
                    qz9Var.invalidate();
                    break;
                }
                break;
            default:
                long currentTimeMillis = System.currentTimeMillis() - qz9Var.s0;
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
