// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uba b;

    public /* synthetic */ rba(uba ubaVar, byte b) {
        this.a = b;
        this.b = ubaVar;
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
        uba ubaVar = this.b;
        int i = 1;
        switch (b) {
            case 0:
                tqd tqdVar = ubaVar.e;
                ubaVar.f0 = false;
                ubaVar.c0 = ubaVar.getScrollX() + ubaVar.d0;
                tabSize = ubaVar.getTabSize();
                int ceil = ((int) Math.ceil(r3 / tabSize)) - 1;
                ubaVar.b0 = ceil;
                ubaVar.a0 = ceil;
                if (ubaVar.e(ceil) && ceil >= 0 && ceil < tqdVar.getChildCount()) {
                    try {
                        ubaVar.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ubaVar.h0 = 0.0f;
                    ubaVar.w = 0.0f;
                    View childAt = tqdVar.getChildAt(ceil);
                    ubaVar.s = childAt;
                    ubaVar.g0 = childAt.getX() - ubaVar.getScrollX();
                    ubaVar.s.invalidate();
                    tqdVar.invalidate();
                    ubaVar.j();
                    ubaVar.invalidate();
                    break;
                }
                break;
            default:
                long currentTimeMillis = System.currentTimeMillis() - ubaVar.v0;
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
