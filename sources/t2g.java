// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class t2g implements ViewTreeObserver.OnWindowFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mgf b;

    public /* synthetic */ t2g(mgf mgfVar, byte b) {
        this.a = b;
        this.b = mgfVar;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        EditTextBoldCursor editTextBoldCursor;
        EditTextBoldCursor editTextBoldCursor2;
        byte b = this.a;
        mgf mgfVar = this.b;
        switch (b) {
            case 0:
                e3g e3gVar = (e3g) mgfVar;
                Runnable runnable = e3gVar.N;
                if (z && e3gVar.M && (editTextBoldCursor = e3gVar.L) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    e3gVar.L.post(runnable);
                    break;
                }
                break;
            default:
                t3g t3gVar = (t3g) mgfVar;
                if (z) {
                    tof tofVar = t3gVar.Y;
                    if (t3gVar.X && (editTextBoldCursor2 = t3gVar.h) != null) {
                        editTextBoldCursor2.removeCallbacks(tofVar);
                        t3gVar.h.post(tofVar);
                        break;
                    }
                }
                break;
        }
    }
}
