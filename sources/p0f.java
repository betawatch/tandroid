// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p0f implements ViewTreeObserver.OnWindowFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yde b;

    public /* synthetic */ p0f(yde ydeVar, byte b) {
        this.a = b;
        this.b = ydeVar;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        EditTextBoldCursor editTextBoldCursor;
        EditTextBoldCursor editTextBoldCursor2;
        byte b = this.a;
        yde ydeVar = this.b;
        switch (b) {
            case 0:
                c1f c1fVar = (c1f) ydeVar;
                Runnable runnable = c1fVar.N;
                if (z && c1fVar.M && (editTextBoldCursor = c1fVar.L) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    c1fVar.L.post(runnable);
                    break;
                }
                break;
            default:
                r1f r1fVar = (r1f) ydeVar;
                if (z) {
                    mre mreVar = r1fVar.Y;
                    if (r1fVar.X && (editTextBoldCursor2 = r1fVar.h) != null) {
                        editTextBoldCursor2.removeCallbacks(mreVar);
                        r1fVar.h.post(mreVar);
                        break;
                    }
                }
                break;
        }
    }
}
