// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class t4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w4a b;

    public /* synthetic */ t4a(w4a w4aVar, byte b) {
        this.a = b;
        this.b = w4aVar;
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
        nm.h3(r8.w0);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int tabSize;
        int max;
        byte b = this.a;
        w4a w4aVar = this.b;
        int i = 1;
        switch (b) {
            case 0:
                mme mmeVar = w4aVar.e;
                w4aVar.f0 = false;
                w4aVar.c0 = w4aVar.getScrollX() + w4aVar.d0;
                tabSize = w4aVar.getTabSize();
                int ceil = ((int) Math.ceil(r3 / tabSize)) - 1;
                w4aVar.b0 = ceil;
                w4aVar.a0 = ceil;
                if (w4aVar.e(ceil) && ceil >= 0 && ceil < mmeVar.getChildCount()) {
                    try {
                        w4aVar.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    w4aVar.h0 = 0.0f;
                    w4aVar.w = 0.0f;
                    View childAt = mmeVar.getChildAt(ceil);
                    w4aVar.s = childAt;
                    w4aVar.g0 = childAt.getX() - w4aVar.getScrollX();
                    w4aVar.s.invalidate();
                    mmeVar.invalidate();
                    w4aVar.j();
                    w4aVar.invalidate();
                    break;
                }
                break;
            default:
                long currentTimeMillis = System.currentTimeMillis() - w4aVar.v0;
                if (currentTimeMillis >= 3000) {
                    if (currentTimeMillis >= 5000) {
                        max = Math.max(1, nm.M(4.0f));
                        break;
                    } else {
                        max = Math.max(1, nm.M(2.0f));
                        break;
                    }
                } else {
                    max = Math.max(1, nm.M(1.0f));
                    break;
                }
        }
    }
}
