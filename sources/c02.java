// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class c02 extends e22 {
    public final /* synthetic */ byte C0 = 0;
    public final /* synthetic */ ChatActivityEnterView D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c02(ChatActivityEnterView chatActivityEnterView, Context context, z6c z6cVar) {
        super(R.drawable.input_done, z6cVar, context, true);
        this.D0 = chatActivityEnterView;
    }

    @Override // e22
    public final boolean b() {
        switch (this.C0) {
            case 0:
                return this.D0.d();
            default:
                return super.b();
        }
    }

    @Override // e22
    public final boolean c() {
        byte b = this.C0;
        ChatActivityEnterView chatActivityEnterView = this.D0;
        switch (b) {
            case 0:
                return !chatActivityEnterView.d() && chatActivityEnterView.K0 == Integer.MAX_VALUE;
            default:
                return !chatActivityEnterView.i4;
        }
    }

    @Override // e22, android.view.View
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

    @Override // e22
    public final boolean f() {
        switch (this.C0) {
            case 0:
                qj7 qj7Var = this.D0.P0;
                if ((qj7Var == null || qj7Var.x0) && this.w <= 0) {
                }
                break;
        }
        return true;
    }

    @Override // e22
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
    public c02(ChatActivityEnterView chatActivityEnterView, Activity activity, int i, z6c z6cVar) {
        super(i, z6cVar, activity, true);
        this.D0 = chatActivityEnterView;
    }
}
