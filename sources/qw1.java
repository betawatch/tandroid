// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qw1 extends oy1 {
    public final /* synthetic */ byte C0 = 0;
    public final /* synthetic */ ChatActivityEnterView D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qw1(ChatActivityEnterView chatActivityEnterView, Context context, ave aveVar) {
        super(R.drawable.input_done, aveVar, context, true);
        this.D0 = chatActivityEnterView;
    }

    @Override // oy1
    public final boolean b() {
        switch (this.C0) {
            case 0:
                return this.D0.f();
            default:
                return super.b();
        }
    }

    @Override // oy1, android.view.View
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

    @Override // oy1
    public final boolean e() {
        byte b = this.C0;
        ChatActivityEnterView chatActivityEnterView = this.D0;
        switch (b) {
            case 0:
                return !chatActivityEnterView.f() && chatActivityEnterView.K0 == Integer.MAX_VALUE;
            default:
                return !chatActivityEnterView.i4;
        }
    }

    @Override // oy1
    public final boolean f() {
        switch (this.C0) {
            case 0:
                h77 h77Var = this.D0.P0;
                if ((h77Var == null || h77Var.x0) && this.w <= 0) {
                }
                break;
        }
        return true;
    }

    @Override // oy1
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
    public qw1(ChatActivityEnterView chatActivityEnterView, Activity activity, int i, ave aveVar) {
        super(i, aveVar, activity, true);
        this.D0 = chatActivityEnterView;
    }
}
