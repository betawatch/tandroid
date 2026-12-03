// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ey1 extends d02 {
    public final /* synthetic */ ChatActivityEnterView A0;
    public final /* synthetic */ byte z0 = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey1(ChatActivityEnterView chatActivityEnterView, Context context, stb stbVar) {
        super(R.drawable.input_done, stbVar, context, true);
        this.A0 = chatActivityEnterView;
    }

    @Override // d02
    public final boolean b() {
        switch (this.z0) {
            case 0:
                return this.A0.c();
            default:
                return super.b();
        }
    }

    @Override // d02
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

    @Override // d02
    public final boolean d() {
        switch (this.z0) {
            case 0:
                ua7 ua7Var = this.A0.M0;
                if ((ua7Var == null || ua7Var.u0) && this.w <= 0) {
                }
                break;
        }
        return true;
    }

    @Override // d02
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
                this.A0.q2();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey1(ChatActivityEnterView chatActivityEnterView, Activity activity, int i, stb stbVar) {
        super(i, stbVar, activity, true);
        this.A0 = chatActivityEnterView;
    }
}
