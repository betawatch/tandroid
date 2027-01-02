// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class q2g implements ViewTreeObserver.OnWindowFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lgf b;

    public /* synthetic */ q2g(lgf lgfVar, byte b) {
        this.a = b;
        this.b = lgfVar;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        EditTextBoldCursor editTextBoldCursor;
        EditTextBoldCursor editTextBoldCursor2;
        byte b = this.a;
        lgf lgfVar = this.b;
        switch (b) {
            case 0:
                b3g b3gVar = (b3g) lgfVar;
                Runnable runnable = b3gVar.N;
                if (z && b3gVar.M && (editTextBoldCursor = b3gVar.L) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    b3gVar.L.post(runnable);
                    break;
                }
                break;
            default:
                q3g q3gVar = (q3g) lgfVar;
                if (z) {
                    fpf fpfVar = q3gVar.Y;
                    if (q3gVar.X && (editTextBoldCursor2 = q3gVar.h) != null) {
                        editTextBoldCursor2.removeCallbacks(fpfVar);
                        q3gVar.h.post(fpfVar);
                        break;
                    }
                }
                break;
        }
    }
}
