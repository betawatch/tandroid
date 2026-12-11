// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class jy1 extends i02 {
    public final /* synthetic */ ChatActivityEnterView A0;
    public final /* synthetic */ byte z0 = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jy1(ChatActivityEnterView chatActivityEnterView, Context context, ewb ewbVar) {
        super(R.drawable.input_done, ewbVar, context, true);
        this.A0 = chatActivityEnterView;
    }

    @Override // i02
    public final boolean b() {
        switch (this.z0) {
            case 0:
                return this.A0.c();
            default:
                return super.b();
        }
    }

    @Override // i02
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

    @Override // i02
    public final boolean f() {
        switch (this.z0) {
            case 0:
                dc7 dc7Var = this.A0.M0;
                if ((dc7Var == null || dc7Var.u0) && this.w <= 0) {
                }
                break;
        }
        return true;
    }

    @Override // i02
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
                int i = ChatActivityEnterView.W7;
                this.A0.p2();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jy1(ChatActivityEnterView chatActivityEnterView, Activity activity, int i, ewb ewbVar) {
        super(i, ewbVar, activity, true);
        this.A0 = chatActivityEnterView;
    }
}
