// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class o3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r3a b;

    public /* synthetic */ o3a(r3a r3aVar, byte b) {
        this.a = b;
        this.b = r3aVar;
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
        r3a r3aVar = this.b;
        int i = 1;
        switch (b) {
            case 0:
                jyb jybVar = r3aVar.e;
                r3aVar.c0 = false;
                r3aVar.W = r3aVar.getScrollX() + r3aVar.a0;
                tabSize = r3aVar.getTabSize();
                int ceil = ((int) Math.ceil(r3 / tabSize)) - 1;
                r3aVar.V = ceil;
                r3aVar.U = ceil;
                if (r3aVar.e(ceil) && ceil >= 0 && ceil < jybVar.getChildCount()) {
                    try {
                        r3aVar.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    r3aVar.e0 = 0.0f;
                    r3aVar.w = 0.0f;
                    View childAt = jybVar.getChildAt(ceil);
                    r3aVar.s = childAt;
                    r3aVar.d0 = childAt.getX() - r3aVar.getScrollX();
                    r3aVar.s.invalidate();
                    jybVar.invalidate();
                    r3aVar.j();
                    r3aVar.invalidate();
                    break;
                }
                break;
            default:
                long currentTimeMillis = System.currentTimeMillis() - r3aVar.s0;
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
