// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cx1 extends bz1 {
    public final /* synthetic */ byte C0 = 0;
    public final /* synthetic */ ChatActivityEnterView D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cx1(ChatActivityEnterView chatActivityEnterView, Context context, wue wueVar) {
        super(R.drawable.input_done, wueVar, context, true);
        this.D0 = chatActivityEnterView;
    }

    @Override // bz1
    public final boolean b() {
        switch (this.C0) {
            case 0:
                return this.D0.e();
            default:
                return super.b();
        }
    }

    @Override // bz1, android.view.View
    public final void draw(Canvas canvas) {
        switch (this.C0) {
            case 0:
                if (!this.D0.G7) {
                    super.draw(canvas);
                    break;
                }
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // bz1
    public final boolean e() {
        byte b = this.C0;
        ChatActivityEnterView chatActivityEnterView = this.D0;
        switch (b) {
            case 0:
                return !chatActivityEnterView.e() && chatActivityEnterView.K0 == Integer.MAX_VALUE;
            default:
                return !chatActivityEnterView.i4;
        }
    }

    @Override // bz1
    public final boolean f() {
        switch (this.C0) {
            case 0:
                w97 w97Var = this.D0.P0;
                if ((w97Var == null || w97Var.x0) && this.w <= 0) {
                }
                break;
        }
        return true;
    }

    @Override // bz1
    public final boolean j() {
        switch (this.C0) {
            case 0:
                return this.D0.l6;
            default:
                return super.j();
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.C0) {
            case 0:
                super.setAlpha(f);
                float f2 = ChatActivityEnterView.s9;
                this.D0.z2();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cx1(ChatActivityEnterView chatActivityEnterView, Activity activity, int i, wue wueVar) {
        super(i, wueVar, activity, true);
        this.D0 = chatActivityEnterView;
    }
}
