// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ex1 extends ez1 {
    public final /* synthetic */ ChatActivityEnterView A0;
    public final /* synthetic */ byte z0 = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ex1(ChatActivityEnterView chatActivityEnterView, Context context, trb trbVar) {
        super(R.drawable.input_done, trbVar, context, true);
        this.A0 = chatActivityEnterView;
    }

    @Override // ez1
    public final boolean b() {
        switch (this.z0) {
            case 0:
                return this.A0.c();
            default:
                return super.b();
        }
    }

    @Override // ez1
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

    @Override // ez1
    public final boolean d() {
        switch (this.z0) {
            case 0:
                z87 z87Var = this.A0.M0;
                if ((z87Var == null || z87Var.u0) && this.w <= 0) {
                }
                break;
        }
        return true;
    }

    @Override // ez1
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
    public ex1(ChatActivityEnterView chatActivityEnterView, Activity activity, int i, trb trbVar) {
        super(i, trbVar, activity, true);
        this.A0 = chatActivityEnterView;
    }
}
