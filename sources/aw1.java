// default package

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class aw1 extends ura {
    public boolean N0;
    public final /* synthetic */ bw1 O0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aw1(bw1 bw1Var, Activity activity) {
        super(activity);
        this.O0 = bw1Var;
        this.N0 = true;
    }

    @Override // ura
    public final void d(int i) {
        super.d(i);
        if (this.N0 && getVisibility() == 0) {
            int M = ol.M(4.0f) + getTextWidth();
            bw1 bw1Var = this.O0;
            bw1Var.V2 = M;
            NumberTextView numberTextView = bw1Var.U2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
