// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class af5 implements id9 {
    private final Path a = new Path();
    public final Paint b;
    public final /* synthetic */ uf5 c;

    public af5(uf5 uf5Var) {
        this.c = uf5Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-14603467);
    }

    @Override // id9
    public final void m(View view, xd9 xd9Var, boolean z, boolean z2) {
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        String str = xd9Var.f;
        if (str == null) {
            str = "👍";
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        long j = xd9Var.g;
        if (j != 0) {
            tL_messageEntityCustomEmoji.document_id = j;
            tL_messageEntityCustomEmoji.offset = 0;
            tL_messageEntityCustomEmoji.length = str.length();
            tL_textWithEntities.entities.add(tL_messageEntityCustomEmoji);
        }
        uf5 uf5Var = this.c;
        uf5Var.o1(tL_textWithEntities);
        ae5 ae5Var = uf5Var.w1;
        if (ae5Var.o()) {
            ae5Var.k();
        } else {
            ae5Var.l();
        }
        z73 reactionsWindow = uf5Var.z1.getReactionsWindow();
        if (reactionsWindow == null || reactionsWindow.r) {
            return;
        }
        uf5Var.z1.getReactionsWindow().e();
        uf5Var.z1.k();
    }

    @Override // id9
    public final boolean n() {
        return false;
    }

    @Override // id9
    public final boolean o() {
        return false;
    }

    @Override // id9
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint = this.b;
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, paint);
        }
        if (Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
            return;
        }
        uf5 uf5Var = this.c;
        if (uf5Var.C4 != null) {
            canvas.save();
            if (f > 0.0f) {
                this.a.rewind();
                this.a.addRoundRect(rectF, f, f, Path.Direction.CW);
                this.a.close();
                canvas.clipPath(this.a);
            } else {
                canvas.clipRect(rectF);
            }
            canvas.translate(-uf5Var.z1.getX(), -uf5Var.z1.getY());
            float f4 = uf5Var.D4;
            canvas.scale(f4, f4);
            canvas.drawRenderNode(uf5Var.C4);
            canvas.restore();
        }
    }

    @Override // id9
    public final boolean y() {
        return true;
    }

    @Override // id9
    public final void u() {
    }
}
