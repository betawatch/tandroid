// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nu9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qu9 b;

    public /* synthetic */ nu9(qu9 qu9Var, byte b) {
        this.a = b;
        this.b = qu9Var;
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
        pm.h3(r8.w0);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int tabSize;
        int max;
        byte b = this.a;
        qu9 qu9Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                rve rveVar = qu9Var.e;
                qu9Var.f0 = false;
                qu9Var.c0 = qu9Var.getScrollX() + qu9Var.d0;
                tabSize = qu9Var.getTabSize();
                int ceil = ((int) Math.ceil(r3 / tabSize)) - 1;
                qu9Var.b0 = ceil;
                qu9Var.a0 = ceil;
                if (qu9Var.e(ceil) && ceil >= 0 && ceil < rveVar.getChildCount()) {
                    try {
                        qu9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    qu9Var.h0 = 0.0f;
                    qu9Var.w = 0.0f;
                    View childAt = rveVar.getChildAt(ceil);
                    qu9Var.s = childAt;
                    qu9Var.g0 = childAt.getX() - qu9Var.getScrollX();
                    qu9Var.s.invalidate();
                    rveVar.invalidate();
                    qu9Var.j();
                    qu9Var.invalidate();
                    break;
                }
                break;
            default:
                long currentTimeMillis = System.currentTimeMillis() - qu9Var.v0;
                if (currentTimeMillis >= 3000) {
                    if (currentTimeMillis >= 5000) {
                        max = Math.max(1, pm.M(4.0f));
                        break;
                    } else {
                        max = Math.max(1, pm.M(2.0f));
                        break;
                    }
                } else {
                    max = Math.max(1, pm.M(1.0f));
                    break;
                }
        }
    }
}
