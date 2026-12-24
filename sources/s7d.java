// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s7d implements ViewTreeObserver.OnWindowFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lmc b;

    public /* synthetic */ s7d(lmc lmcVar, byte b) {
        this.a = b;
        this.b = lmcVar;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        EditTextBoldCursor editTextBoldCursor;
        EditTextBoldCursor editTextBoldCursor2;
        byte b = this.a;
        lmc lmcVar = this.b;
        switch (b) {
            case 0:
                e8d e8dVar = (e8d) lmcVar;
                Runnable runnable = e8dVar.K;
                if (z && e8dVar.J && (editTextBoldCursor = e8dVar.I) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    e8dVar.I.post(runnable);
                    break;
                }
                break;
            default:
                u8d u8dVar = (u8d) lmcVar;
                if (z) {
                    j6d j6dVar = u8dVar.V;
                    if (u8dVar.U && (editTextBoldCursor2 = u8dVar.h) != null) {
                        editTextBoldCursor2.removeCallbacks(j6dVar);
                        u8dVar.h.post(j6dVar);
                        break;
                    }
                }
                break;
        }
    }
}
