// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class qx1 extends pz1 {
    public final /* synthetic */ ChatActivityEnterView A0;
    public final /* synthetic */ byte z0 = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx1(ChatActivityEnterView chatActivityEnterView, Context context, ysb ysbVar) {
        super(R.drawable.input_done, ysbVar, context, true);
        this.A0 = chatActivityEnterView;
    }

    @Override // pz1
    public final boolean b() {
        switch (this.z0) {
            case 0:
                return this.A0.c();
            default:
                return super.b();
        }
    }

    @Override // pz1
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

    @Override // pz1
    public final boolean d() {
        switch (this.z0) {
            case 0:
                aa7 aa7Var = this.A0.M0;
                if ((aa7Var == null || aa7Var.u0) && this.w <= 0) {
                }
                break;
        }
        return true;
    }

    @Override // pz1
    public final boolean j() {
        switch (this.z0) {
            case 0:
                return this.A0.i6;
            default:
                return super.j();
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.z0) {
            case 0:
                super.setAlpha(f);
                int i = ChatActivityEnterView.X7;
                this.A0.r2();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx1(ChatActivityEnterView chatActivityEnterView, Activity activity, int i, ysb ysbVar) {
        super(i, ysbVar, activity, true);
        this.A0 = chatActivityEnterView;
    }
}
