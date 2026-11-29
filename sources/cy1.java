// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class cy1 extends a02 {
    public final /* synthetic */ ChatActivityEnterView A0;
    public final /* synthetic */ byte z0 = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cy1(ChatActivityEnterView chatActivityEnterView, Context context, wqb wqbVar) {
        super(R.drawable.input_done, wqbVar, context, true);
        this.A0 = chatActivityEnterView;
    }

    @Override // a02
    public final boolean b() {
        switch (this.z0) {
            case 0:
                return this.A0.c();
            default:
                return super.b();
        }
    }

    @Override // a02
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

    @Override // a02
    public final boolean d() {
        switch (this.z0) {
            case 0:
                r87 r87Var = this.A0.M0;
                if ((r87Var == null || r87Var.u0) && this.w <= 0) {
                }
                break;
        }
        return true;
    }

    @Override // a02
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
                int i = ChatActivityEnterView.f8;
                this.A0.v2();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cy1(ChatActivityEnterView chatActivityEnterView, Activity activity, int i, wqb wqbVar) {
        super(i, wqbVar, activity, true);
        this.A0 = chatActivityEnterView;
    }
}
