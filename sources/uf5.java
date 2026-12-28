// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class uf5 implements uc9 {
    private final Path a = new Path();
    public final Paint b;
    public final /* synthetic */ mg5 c;

    public uf5(mg5 mg5Var) {
        this.c = mg5Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-14603467);
    }

    @Override // uc9
    public final void B(View view, id9 id9Var, boolean z, boolean z2) {
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        String str = id9Var.f;
        if (str == null) {
            str = "👍";
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        long j = id9Var.g;
        if (j != 0) {
            tL_messageEntityCustomEmoji.document_id = j;
            tL_messageEntityCustomEmoji.offset = 0;
            tL_messageEntityCustomEmoji.length = str.length();
            tL_textWithEntities.entities.add(tL_messageEntityCustomEmoji);
        }
        mg5 mg5Var = this.c;
        mg5Var.p1(tL_textWithEntities);
        cf5 cf5Var = mg5Var.z1;
        if (cf5Var.o()) {
            cf5Var.k();
        } else {
            cf5Var.l();
        }
        b73 reactionsWindow = mg5Var.C1.getReactionsWindow();
        if (reactionsWindow == null || reactionsWindow.r) {
            return;
        }
        mg5Var.C1.getReactionsWindow().e();
        mg5Var.C1.k();
    }

    @Override // uc9
    public final boolean J() {
        return false;
    }

    @Override // uc9
    public final boolean L() {
        return false;
    }

    @Override // uc9
    public final void Z(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint = this.b;
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, paint);
        }
        if (Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
            return;
        }
        mg5 mg5Var = this.c;
        if (mg5Var.F4 != null) {
            canvas.save();
            if (f > 0.0f) {
                this.a.rewind();
                this.a.addRoundRect(rectF, f, f, Path.Direction.CW);
                this.a.close();
                canvas.clipPath(this.a);
            } else {
                canvas.clipRect(rectF);
            }
            canvas.translate(-mg5Var.C1.getX(), -mg5Var.C1.getY());
            float f4 = mg5Var.G4;
            canvas.scale(f4, f4);
            canvas.drawRenderNode(mg5Var.F4);
            canvas.restore();
        }
    }

    @Override // uc9
    public final boolean n0() {
        return true;
    }

    @Override // uc9
    public final void b0() {
    }
}
