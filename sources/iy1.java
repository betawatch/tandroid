// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class iy1 extends h02 {
    public final /* synthetic */ ChatActivityEnterView A0;
    public final /* synthetic */ byte z0 = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iy1(ChatActivityEnterView chatActivityEnterView, Context context, nvb nvbVar) {
        super(R.drawable.input_done, nvbVar, context, true);
        this.A0 = chatActivityEnterView;
    }

    @Override // h02
    public final boolean b() {
        switch (this.z0) {
            case 0:
                return this.A0.c();
            default:
                return super.b();
        }
    }

    @Override // h02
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

    @Override // h02
    public final boolean f() {
        switch (this.z0) {
            case 0:
                kb7 kb7Var = this.A0.M0;
                if ((kb7Var == null || kb7Var.u0) && this.w <= 0) {
                }
                break;
        }
        return true;
    }

    @Override // h02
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
    public iy1(ChatActivityEnterView chatActivityEnterView, Activity activity, int i, nvb nvbVar) {
        super(i, nvbVar, activity, true);
        this.A0 = chatActivityEnterView;
    }
}
