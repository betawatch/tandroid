// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hhd implements ViewTreeObserver.OnWindowFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uuc b;

    public /* synthetic */ hhd(uuc uucVar, byte b) {
        this.a = b;
        this.b = uucVar;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        EditTextBoldCursor editTextBoldCursor;
        EditTextBoldCursor editTextBoldCursor2;
        byte b = this.a;
        uuc uucVar = this.b;
        switch (b) {
            case 0:
                thd thdVar = (thd) uucVar;
                Runnable runnable = thdVar.N;
                if (z && thdVar.M && (editTextBoldCursor = thdVar.L) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    thdVar.L.post(runnable);
                    break;
                }
                break;
            default:
                jid jidVar = (jid) uucVar;
                if (z) {
                    g8d g8dVar = jidVar.Y;
                    if (jidVar.X && (editTextBoldCursor2 = jidVar.h) != null) {
                        editTextBoldCursor2.removeCallbacks(g8dVar);
                        jidVar.h.post(g8dVar);
                        break;
                    }
                }
                break;
        }
    }
}
