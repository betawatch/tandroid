// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bze implements ViewTreeObserver.OnWindowFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mce b;

    public /* synthetic */ bze(mce mceVar, byte b) {
        this.a = b;
        this.b = mceVar;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        EditTextBoldCursor editTextBoldCursor;
        EditTextBoldCursor editTextBoldCursor2;
        byte b = this.a;
        mce mceVar = this.b;
        switch (b) {
            case 0:
                nze nzeVar = (nze) mceVar;
                Runnable runnable = nzeVar.N;
                if (z && nzeVar.M && (editTextBoldCursor = nzeVar.L) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    nzeVar.L.post(runnable);
                    break;
                }
                break;
            default:
                c0f c0fVar = (c0f) mceVar;
                if (z) {
                    xpe xpeVar = c0fVar.Y;
                    if (c0fVar.X && (editTextBoldCursor2 = c0fVar.h) != null) {
                        editTextBoldCursor2.removeCallbacks(xpeVar);
                        c0fVar.h.post(xpeVar);
                        break;
                    }
                }
                break;
        }
    }
}
