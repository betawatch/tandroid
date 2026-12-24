// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class e02 extends g22 {
    public final /* synthetic */ byte C0 = 0;
    public final /* synthetic */ ChatActivityEnterView D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e02(ChatActivityEnterView chatActivityEnterView, Context context, h8c h8cVar) {
        super(R.drawable.input_done, h8cVar, context, true);
        this.D0 = chatActivityEnterView;
    }

    @Override // g22
    public final boolean b() {
        switch (this.C0) {
            case 0:
                return this.D0.d();
            default:
                return super.b();
        }
    }

    @Override // g22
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

    @Override // g22, android.view.View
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

    @Override // g22
    public final boolean f() {
        switch (this.C0) {
            case 0:
                fk7 fk7Var = this.D0.P0;
                if ((fk7Var == null || fk7Var.x0) && this.w <= 0) {
                }
                break;
        }
        return true;
    }

    @Override // g22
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
    public e02(ChatActivityEnterView chatActivityEnterView, Activity activity, int i, h8c h8cVar) {
        super(i, h8cVar, activity, true);
        this.D0 = chatActivityEnterView;
    }
}
