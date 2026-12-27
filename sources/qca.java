// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qca implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tca b;

    public /* synthetic */ qca(tca tcaVar, byte b) {
        this.a = b;
        this.b = tcaVar;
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
        an.h3(r8.w0);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int tabSize;
        int max;
        byte b = this.a;
        tca tcaVar = this.b;
        int i = 1;
        switch (b) {
            case 0:
                csd csdVar = tcaVar.e;
                tcaVar.f0 = false;
                tcaVar.c0 = tcaVar.getScrollX() + tcaVar.d0;
                tabSize = tcaVar.getTabSize();
                int ceil = ((int) Math.ceil(r3 / tabSize)) - 1;
                tcaVar.b0 = ceil;
                tcaVar.a0 = ceil;
                if (tcaVar.e(ceil) && ceil >= 0 && ceil < csdVar.getChildCount()) {
                    try {
                        tcaVar.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    tcaVar.h0 = 0.0f;
                    tcaVar.w = 0.0f;
                    View childAt = csdVar.getChildAt(ceil);
                    tcaVar.s = childAt;
                    tcaVar.g0 = childAt.getX() - tcaVar.getScrollX();
                    tcaVar.s.invalidate();
                    csdVar.invalidate();
                    tcaVar.j();
                    tcaVar.invalidate();
                    break;
                }
                break;
            default:
                long currentTimeMillis = System.currentTimeMillis() - tcaVar.v0;
                if (currentTimeMillis >= 3000) {
                    if (currentTimeMillis >= 5000) {
                        max = Math.max(1, an.M(4.0f));
                        break;
                    } else {
                        max = Math.max(1, an.M(2.0f));
                        break;
                    }
                } else {
                    max = Math.max(1, an.M(1.0f));
                    break;
                }
        }
    }
}
