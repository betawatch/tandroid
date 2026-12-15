// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class s3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v3a b;

    public /* synthetic */ s3a(v3a v3aVar, byte b) {
        this.a = b;
        this.b = v3aVar;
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
        v3a v3aVar = this.b;
        int i = 1;
        switch (b) {
            case 0:
                syb sybVar = v3aVar.e;
                v3aVar.c0 = false;
                v3aVar.W = v3aVar.getScrollX() + v3aVar.a0;
                tabSize = v3aVar.getTabSize();
                int ceil = ((int) Math.ceil(r3 / tabSize)) - 1;
                v3aVar.V = ceil;
                v3aVar.U = ceil;
                if (v3aVar.e(ceil) && ceil >= 0 && ceil < sybVar.getChildCount()) {
                    try {
                        v3aVar.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    v3aVar.e0 = 0.0f;
                    v3aVar.w = 0.0f;
                    View childAt = sybVar.getChildAt(ceil);
                    v3aVar.s = childAt;
                    v3aVar.d0 = childAt.getX() - v3aVar.getScrollX();
                    v3aVar.s.invalidate();
                    sybVar.invalidate();
                    v3aVar.j();
                    v3aVar.invalidate();
                    break;
                }
                break;
            default:
                long currentTimeMillis = System.currentTimeMillis() - v3aVar.s0;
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
