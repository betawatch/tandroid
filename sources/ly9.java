// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ly9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oy9 b;

    public /* synthetic */ ly9(oy9 oy9Var, byte b) {
        this.a = b;
        this.b = oy9Var;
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
        hl.d3(r8.t0);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int tabSize;
        int max;
        byte b = this.a;
        oy9 oy9Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                lsb lsbVar = oy9Var.e;
                oy9Var.c0 = false;
                oy9Var.W = oy9Var.getScrollX() + oy9Var.a0;
                tabSize = oy9Var.getTabSize();
                int ceil = ((int) Math.ceil(r3 / tabSize)) - 1;
                oy9Var.V = ceil;
                oy9Var.U = ceil;
                if (oy9Var.e(ceil) && ceil >= 0 && ceil < lsbVar.getChildCount()) {
                    try {
                        oy9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    oy9Var.e0 = 0.0f;
                    oy9Var.w = 0.0f;
                    View childAt = lsbVar.getChildAt(ceil);
                    oy9Var.s = childAt;
                    oy9Var.d0 = childAt.getX() - oy9Var.getScrollX();
                    oy9Var.s.invalidate();
                    lsbVar.invalidate();
                    oy9Var.j();
                    oy9Var.invalidate();
                    break;
                }
                break;
            default:
                long currentTimeMillis = System.currentTimeMillis() - oy9Var.s0;
                if (currentTimeMillis >= 3000) {
                    if (currentTimeMillis >= 5000) {
                        max = Math.max(1, hl.M(4.0f));
                        break;
                    } else {
                        max = Math.max(1, hl.M(2.0f));
                        break;
                    }
                } else {
                    max = Math.max(1, hl.M(1.0f));
                    break;
                }
        }
    }
}
