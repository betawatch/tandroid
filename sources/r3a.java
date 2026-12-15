// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class r3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u3a b;

    public /* synthetic */ r3a(u3a u3aVar, byte b) {
        this.a = b;
        this.b = u3aVar;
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
        u3a u3aVar = this.b;
        int i = 1;
        switch (b) {
            case 0:
                qyb qybVar = u3aVar.e;
                u3aVar.c0 = false;
                u3aVar.W = u3aVar.getScrollX() + u3aVar.a0;
                tabSize = u3aVar.getTabSize();
                int ceil = ((int) Math.ceil(r3 / tabSize)) - 1;
                u3aVar.V = ceil;
                u3aVar.U = ceil;
                if (u3aVar.e(ceil) && ceil >= 0 && ceil < qybVar.getChildCount()) {
                    try {
                        u3aVar.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    u3aVar.e0 = 0.0f;
                    u3aVar.w = 0.0f;
                    View childAt = qybVar.getChildAt(ceil);
                    u3aVar.s = childAt;
                    u3aVar.d0 = childAt.getX() - u3aVar.getScrollX();
                    u3aVar.s.invalidate();
                    qybVar.invalidate();
                    u3aVar.j();
                    u3aVar.invalidate();
                    break;
                }
                break;
            default:
                long currentTimeMillis = System.currentTimeMillis() - u3aVar.s0;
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
