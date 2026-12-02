// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class fub extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ThemeEditorView b;

    public /* synthetic */ fub(ThemeEditorView themeEditorView, byte b) {
        this.a = b;
        this.b = themeEditorView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ThemeEditorView themeEditorView = this.b;
        switch (b) {
            case 0:
                s sVar = themeEditorView.c;
                if (sVar != null) {
                    sVar.setBackground(null);
                    themeEditorView.j.removeView(themeEditorView.c);
                    break;
                }
                break;
            default:
                etb.v1(themeEditorView.o, true, false, false);
                themeEditorView.a();
                break;
        }
    }
}
