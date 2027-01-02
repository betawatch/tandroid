// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sj3 extends yg4 {
    public final /* synthetic */ dk3 L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj3(dk3 dk3Var, Context context, ave aveVar) {
        super(context, aveVar);
        this.L0 = dk3Var;
    }

    @Override // yg4
    public final void g() {
        dk3 dk3Var = this.L0;
        if (dk3Var.getMessagesController().R3()) {
            return;
        }
        try {
            performHapticFeedback(3, 1);
        } catch (Exception unused) {
        }
        w31 J = d41.b0(dk3Var).J(R.raw.filter_reorder, pm.X2(md6.a0(null, null, 2131748580, md6.M0(2131750730, null))), md6.M0(2131746566, null), 5000, false, new la3(this, (byte) 13));
        J.k(true);
        dk3Var.t3 = J;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.L0.s3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}
