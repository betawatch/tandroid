// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ob5 implements z89 {
    private final Path a = new Path();
    public final Paint b;
    public final /* synthetic */ jc5 c;

    public ob5(jc5 jc5Var) {
        this.c = jc5Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-14603467);
    }

    @Override // z89
    public final void j(View view, o99 o99Var, boolean z, boolean z2) {
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        String str = o99Var.f;
        if (str == null) {
            str = "👍";
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        long j = o99Var.g;
        if (j != 0) {
            tL_messageEntityCustomEmoji.document_id = j;
            tL_messageEntityCustomEmoji.offset = 0;
            tL_messageEntityCustomEmoji.length = str.length();
            tL_textWithEntities.entities.add(tL_messageEntityCustomEmoji);
        }
        jc5 jc5Var = this.c;
        jc5Var.o1(tL_textWithEntities);
        oa5 oa5Var = jc5Var.w1;
        if (oa5Var.o()) {
            oa5Var.k();
        } else {
            oa5Var.l();
        }
        k63 reactionsWindow = jc5Var.z1.getReactionsWindow();
        if (reactionsWindow == null || reactionsWindow.r) {
            return;
        }
        jc5Var.z1.getReactionsWindow().e();
        jc5Var.z1.k();
    }

    @Override // z89
    public final boolean k() {
        return false;
    }

    @Override // z89
    public final boolean l() {
        return false;
    }

    @Override // z89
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
        jc5 jc5Var = this.c;
        if (jc5Var.C4 != null) {
            canvas.save();
            if (f > 0.0f) {
                this.a.rewind();
                this.a.addRoundRect(rectF, f, f, Path.Direction.CW);
                this.a.close();
                canvas.clipPath(this.a);
            } else {
                canvas.clipRect(rectF);
            }
            canvas.translate(-jc5Var.z1.getX(), -jc5Var.z1.getY());
            float f4 = jc5Var.D4;
            canvas.scale(f4, f4);
            canvas.drawRenderNode(jc5Var.C4);
            canvas.restore();
        }
    }

    @Override // z89
    public final boolean t() {
        return true;
    }

    @Override // z89
    public final void r() {
    }
}
