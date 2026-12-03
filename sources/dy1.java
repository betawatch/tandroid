// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class dy1 extends c02 {
    public final /* synthetic */ ChatActivityEnterView A0;
    public final /* synthetic */ byte z0 = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy1(ChatActivityEnterView chatActivityEnterView, Context context, rtb rtbVar) {
        super(R.drawable.input_done, rtbVar, context, true);
        this.A0 = chatActivityEnterView;
    }

    @Override // c02
    public final boolean b() {
        switch (this.z0) {
            case 0:
                return this.A0.c();
            default:
                return super.b();
        }
    }

    @Override // c02
    public final boolean c() {
        byte b = this.z0;
        ChatActivityEnterView chatActivityEnterView = this.A0;
        switch (b) {
            case 0:
                return !chatActivityEnterView.c() && chatActivityEnterView.H0 == Integer.MAX_VALUE;
            default:
                return !chatActivityEnterView.f4;
        }
    }

    @Override // c02
    public final boolean d() {
        switch (this.z0) {
            case 0:
                sa7 sa7Var = this.A0.M0;
                if ((sa7Var == null || sa7Var.u0) && this.w <= 0) {
                }
                break;
        }
        return true;
    }

    @Override // c02
    public final boolean j() {
        switch (this.z0) {
            case 0:
                return this.A0.j6;
            default:
                return super.j();
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.z0) {
            case 0:
                super.setAlpha(f);
                int i = ChatActivityEnterView.Y7;
                this.A0.r2();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy1(ChatActivityEnterView chatActivityEnterView, Activity activity, int i, rtb rtbVar) {
        super(i, rtbVar, activity, true);
        this.A0 = chatActivityEnterView;
    }
}
