// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dy1 extends f02 {
    public final /* synthetic */ byte C0 = 0;
    public final /* synthetic */ ChatActivityEnterView D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy1(ChatActivityEnterView chatActivityEnterView, Context context, ule uleVar) {
        super(R.drawable.input_done, uleVar, context, true);
        this.D0 = chatActivityEnterView;
    }

    @Override // f02
    public final boolean b() {
        switch (this.C0) {
            case 0:
                return this.D0.e();
            default:
                return super.b();
        }
    }

    @Override // f02
    public final boolean c() {
        byte b = this.C0;
        ChatActivityEnterView chatActivityEnterView = this.D0;
        switch (b) {
            case 0:
                return !chatActivityEnterView.e() && chatActivityEnterView.K0 == Integer.MAX_VALUE;
            default:
                return !chatActivityEnterView.i4;
        }
    }

    @Override // f02, android.view.View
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

    @Override // f02
    public final boolean f() {
        switch (this.C0) {
            case 0:
                be7 be7Var = this.D0.P0;
                if ((be7Var == null || be7Var.x0) && this.w <= 0) {
                }
                break;
        }
        return true;
    }

    @Override // f02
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
                this.D0.y2();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy1(ChatActivityEnterView chatActivityEnterView, Activity activity, int i, ule uleVar) {
        super(i, uleVar, activity, true);
        this.D0 = chatActivityEnterView;
    }
}
