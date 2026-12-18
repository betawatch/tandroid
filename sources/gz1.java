// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gz1 extends j12 {
    public final /* synthetic */ byte C0 = 0;
    public final /* synthetic */ ChatActivityEnterView D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz1(ChatActivityEnterView chatActivityEnterView, Context context, f6c f6cVar) {
        super(R.drawable.input_done, f6cVar, context, true);
        this.D0 = chatActivityEnterView;
    }

    @Override // j12
    public final boolean b() {
        switch (this.C0) {
            case 0:
                return this.D0.d();
            default:
                return super.b();
        }
    }

    @Override // j12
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

    @Override // j12, android.view.View
    public final void draw(Canvas canvas) {
        switch (this.C0) {
            case 0:
                if (!this.D0.y7) {
                    super.draw(canvas);
                    break;
                }
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // j12
    public final boolean e() {
        switch (this.C0) {
            case 0:
                ui7 ui7Var = this.D0.P0;
                if ((ui7Var == null || ui7Var.x0) && this.w <= 0) {
                }
                break;
        }
        return true;
    }

    @Override // j12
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
                float f2 = ChatActivityEnterView.j9;
                this.D0.s2();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz1(ChatActivityEnterView chatActivityEnterView, Activity activity, int i, f6c f6cVar) {
        super(i, f6cVar, activity, true);
        this.D0 = chatActivityEnterView;
    }
}
