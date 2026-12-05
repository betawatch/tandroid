// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class sc5 implements ya9 {
    private final Path a = new Path();
    public final Paint b;
    public final /* synthetic */ nd5 c;

    public sc5(nd5 nd5Var) {
        this.c = nd5Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-14603467);
    }

    @Override // ya9
    public final void j(View view, nb9 nb9Var, boolean z, boolean z2) {
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        String str = nb9Var.f;
        if (str == null) {
            str = "👍";
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        long j = nb9Var.g;
        if (j != 0) {
            tL_messageEntityCustomEmoji.document_id = j;
            tL_messageEntityCustomEmoji.offset = 0;
            tL_messageEntityCustomEmoji.length = str.length();
            tL_textWithEntities.entities.add(tL_messageEntityCustomEmoji);
        }
        nd5 nd5Var = this.c;
        nd5Var.o1(tL_textWithEntities);
        sb5 sb5Var = nd5Var.w1;
        if (sb5Var.o()) {
            sb5Var.k();
        } else {
            sb5Var.l();
        }
        d73 reactionsWindow = nd5Var.z1.getReactionsWindow();
        if (reactionsWindow == null || reactionsWindow.r) {
            return;
        }
        nd5Var.z1.getReactionsWindow().e();
        nd5Var.z1.k();
    }

    @Override // ya9
    public final boolean k() {
        return false;
    }

    @Override // ya9
    public final boolean m() {
        return false;
    }

    @Override // ya9
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint = this.b;
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, paint);
        }
        if (Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
            return;
        }
        nd5 nd5Var = this.c;
        if (nd5Var.C4 != null) {
            canvas.save();
            if (f > 0.0f) {
                this.a.rewind();
                this.a.addRoundRect(rectF, f, f, Path.Direction.CW);
                this.a.close();
                canvas.clipPath(this.a);
            } else {
                canvas.clipRect(rectF);
            }
            canvas.translate(-nd5Var.z1.getX(), -nd5Var.z1.getY());
            float f4 = nd5Var.D4;
            canvas.scale(f4, f4);
            canvas.drawRenderNode(nd5Var.C4);
            canvas.restore();
        }
    }

    @Override // ya9
    public final boolean u() {
        return true;
    }

    @Override // ya9
    public final void s() {
    }
}
