// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class e99 extends FrameLayout {
    public final tl a;
    public final /* synthetic */ f99 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e99(f99 f99Var, Context context) {
        super(context);
        this.b = f99Var;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        cub.X(textView, etb.G6, f99Var.getResourceProvider());
        textView.setText(ue6.M0(2131751307, null));
        addView(textView, vxe.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new tl(gl.M(24.0f), this);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        f99 f99Var = this.b;
        i = ((e) f99Var).currentAccount;
        String S = nv6.d0(i).S();
        tl tlVar = this.a;
        if (S != null && S.startsWith("animated_")) {
            try {
                tlVar.j(Long.parseLong(S.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        i2 = ((e) f99Var).currentAccount;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) nv6.d0(i2).r.get(S);
        if (tL_availableReaction != null) {
            tlVar.i(tL_availableReaction.static_icon, z);
        }
    }

    public final void b() {
        int width = getWidth();
        tl tlVar = this.a;
        tlVar.setBounds((width - tlVar.s) - gl.M(21.0f), (getHeight() - tlVar.s) / 2, getWidth() - gl.M(21.0f), (getHeight() + tlVar.s) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        b();
        this.a.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_30));
    }
}
