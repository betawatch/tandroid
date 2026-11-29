// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class brc extends AnimatorListenerAdapter {
    public final /* synthetic */ bd2 a;
    public final /* synthetic */ n22 b;
    public final /* synthetic */ crc c;

    public brc(crc crcVar, bd2 bd2Var, n22 n22Var) {
        this.c = crcVar;
        this.a = bd2Var;
        this.b = n22Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        n22 n22Var = this.b;
        ArrayList arrayList = (ArrayList) n22Var.c;
        crc crcVar = this.c;
        arrayList.remove(crcVar);
        n22Var.a();
        ((ViewGroup) n22Var.d).invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = crcVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
