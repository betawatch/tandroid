// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class al5 implements al9 {
    private final Path a = new Path();
    public final Paint b;
    public final /* synthetic */ ul5 c;

    public al5(ul5 ul5Var) {
        this.c = ul5Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-14603467);
    }

    @Override // al9
    public final boolean A() {
        return false;
    }

    @Override // al9
    public final void H(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint = this.b;
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, paint);
        }
        if (Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
            return;
        }
        ul5 ul5Var = this.c;
        if (ul5Var.F4 != null) {
            canvas.save();
            if (f > 0.0f) {
                this.a.rewind();
                this.a.addRoundRect(rectF, f, f, Path.Direction.CW);
                this.a.close();
                canvas.clipPath(this.a);
            } else {
                canvas.clipRect(rectF);
            }
            canvas.translate(-ul5Var.C1.getX(), -ul5Var.C1.getY());
            float f4 = ul5Var.G4;
            canvas.scale(f4, f4);
            canvas.drawRenderNode(ul5Var.F4);
            canvas.restore();
        }
    }

    @Override // al9
    public final boolean Q() {
        return true;
    }

    @Override // al9
    public final void y(View view, pl9 pl9Var, boolean z, boolean z2) {
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        String str = pl9Var.f;
        if (str == null) {
            str = "👍";
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        long j = pl9Var.g;
        if (j != 0) {
            tL_messageEntityCustomEmoji.document_id = j;
            tL_messageEntityCustomEmoji.offset = 0;
            tL_messageEntityCustomEmoji.length = str.length();
            tL_textWithEntities.entities.add(tL_messageEntityCustomEmoji);
        }
        ul5 ul5Var = this.c;
        ul5Var.p1(tL_textWithEntities);
        zj5 zj5Var = ul5Var.z1;
        if (zj5Var.o()) {
            zj5Var.k();
        } else {
            zj5Var.l();
        }
        ea3 reactionsWindow = ul5Var.C1.getReactionsWindow();
        if (reactionsWindow == null || reactionsWindow.r) {
            return;
        }
        ul5Var.C1.getReactionsWindow().e();
        ul5Var.C1.k();
    }

    @Override // al9
    public final boolean z() {
        return false;
    }

    @Override // al9
    public final void M() {
    }
}
