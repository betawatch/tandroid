// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ic5 implements p99 {
    private final Path a = new Path();
    public final Paint b;
    public final /* synthetic */ dd5 c;

    public ic5(dd5 dd5Var) {
        this.c = dd5Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-14603467);
    }

    @Override // p99
    public final void k(View view, ea9 ea9Var, boolean z, boolean z2) {
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        String str = ea9Var.f;
        if (str == null) {
            str = "👍";
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        long j = ea9Var.g;
        if (j != 0) {
            tL_messageEntityCustomEmoji.document_id = j;
            tL_messageEntityCustomEmoji.offset = 0;
            tL_messageEntityCustomEmoji.length = str.length();
            tL_textWithEntities.entities.add(tL_messageEntityCustomEmoji);
        }
        dd5 dd5Var = this.c;
        dd5Var.o1(tL_textWithEntities);
        ib5 ib5Var = dd5Var.w1;
        if (ib5Var.o()) {
            ib5Var.k();
        } else {
            ib5Var.l();
        }
        d73 reactionsWindow = dd5Var.z1.getReactionsWindow();
        if (reactionsWindow == null || reactionsWindow.r) {
            return;
        }
        dd5Var.z1.getReactionsWindow().e();
        dd5Var.z1.k();
    }

    @Override // p99
    public final boolean l() {
        return false;
    }

    @Override // p99
    public final boolean m() {
        return false;
    }

    @Override // p99
    public final void p(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint = this.b;
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, paint);
        }
        if (Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
            return;
        }
        dd5 dd5Var = this.c;
        if (dd5Var.C4 != null) {
            canvas.save();
            if (f > 0.0f) {
                this.a.rewind();
                this.a.addRoundRect(rectF, f, f, Path.Direction.CW);
                this.a.close();
                canvas.clipPath(this.a);
            } else {
                canvas.clipRect(rectF);
            }
            canvas.translate(-dd5Var.z1.getX(), -dd5Var.z1.getY());
            float f4 = dd5Var.D4;
            canvas.scale(f4, f4);
            canvas.drawRenderNode(dd5Var.C4);
            canvas.restore();
        }
    }

    @Override // p99
    public final boolean u() {
        return true;
    }

    @Override // p99
    public final void r() {
    }
}
