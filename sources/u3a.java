// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class u3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x3a b;

    public /* synthetic */ u3a(x3a x3aVar, byte b) {
        this.a = b;
        this.b = x3aVar;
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
        x3a x3aVar = this.b;
        int i = 1;
        switch (b) {
            case 0:
                uyb uybVar = x3aVar.e;
                x3aVar.c0 = false;
                x3aVar.W = x3aVar.getScrollX() + x3aVar.a0;
                tabSize = x3aVar.getTabSize();
                int ceil = ((int) Math.ceil(r3 / tabSize)) - 1;
                x3aVar.V = ceil;
                x3aVar.U = ceil;
                if (x3aVar.e(ceil) && ceil >= 0 && ceil < uybVar.getChildCount()) {
                    try {
                        x3aVar.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    x3aVar.e0 = 0.0f;
                    x3aVar.w = 0.0f;
                    View childAt = uybVar.getChildAt(ceil);
                    x3aVar.s = childAt;
                    x3aVar.d0 = childAt.getX() - x3aVar.getScrollX();
                    x3aVar.s.invalidate();
                    uybVar.invalidate();
                    x3aVar.j();
                    x3aVar.invalidate();
                    break;
                }
                break;
            default:
                long currentTimeMillis = System.currentTimeMillis() - x3aVar.s0;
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
