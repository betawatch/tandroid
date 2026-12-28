// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class crf implements ViewTreeObserver.OnWindowFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q4f b;

    public /* synthetic */ crf(q4f q4fVar, byte b) {
        this.a = b;
        this.b = q4fVar;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        EditTextBoldCursor editTextBoldCursor;
        EditTextBoldCursor editTextBoldCursor2;
        byte b = this.a;
        q4f q4fVar = this.b;
        switch (b) {
            case 0:
                nrf nrfVar = (nrf) q4fVar;
                Runnable runnable = nrfVar.N;
                if (z && nrfVar.M && (editTextBoldCursor = nrfVar.L) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    nrfVar.L.post(runnable);
                    break;
                }
                break;
            default:
                dsf dsfVar = (dsf) q4fVar;
                if (z) {
                    ehf ehfVar = dsfVar.Y;
                    if (dsfVar.X && (editTextBoldCursor2 = dsfVar.h) != null) {
                        editTextBoldCursor2.removeCallbacks(ehfVar);
                        dsfVar.h.post(ehfVar);
                        break;
                    }
                }
                break;
        }
    }
}
