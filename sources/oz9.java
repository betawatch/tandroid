// default package

import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class oz9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rz9 b;

    public /* synthetic */ oz9(rz9 rz9Var, byte b) {
        this.a = b;
        this.b = rz9Var;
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
        rz9 rz9Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                stb stbVar = rz9Var.e;
                rz9Var.c0 = false;
                rz9Var.W = rz9Var.getScrollX() + rz9Var.a0;
                tabSize = rz9Var.getTabSize();
                int ceil = ((int) Math.ceil(r3 / tabSize)) - 1;
                rz9Var.V = ceil;
                rz9Var.U = ceil;
                if (rz9Var.e(ceil) && ceil >= 0 && ceil < stbVar.getChildCount()) {
                    try {
                        rz9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    rz9Var.e0 = 0.0f;
                    rz9Var.w = 0.0f;
                    View childAt = stbVar.getChildAt(ceil);
                    rz9Var.s = childAt;
                    rz9Var.d0 = childAt.getX() - rz9Var.getScrollX();
                    rz9Var.s.invalidate();
                    stbVar.invalidate();
                    rz9Var.j();
                    rz9Var.invalidate();
                    break;
                }
                break;
            default:
                long currentTimeMillis = System.currentTimeMillis() - rz9Var.s0;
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
