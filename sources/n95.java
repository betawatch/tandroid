// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class n95 implements p69 {
    private final Path a = new Path();
    public final Paint b;
    public final /* synthetic */ ha5 c;

    public n95(ha5 ha5Var) {
        this.c = ha5Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-14603467);
    }

    @Override // p69
    public final void a(View view, e79 e79Var, boolean z, boolean z2) {
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        String str = e79Var.f;
        if (str == null) {
            str = "👍";
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        long j = e79Var.g;
        if (j != 0) {
            tL_messageEntityCustomEmoji.document_id = j;
            tL_messageEntityCustomEmoji.offset = 0;
            tL_messageEntityCustomEmoji.length = str.length();
            tL_textWithEntities.entities.add(tL_messageEntityCustomEmoji);
        }
        ha5 ha5Var = this.c;
        ha5Var.u1(tL_textWithEntities);
        n85 n85Var = ha5Var.A1;
        if (n85Var.m()) {
            n85Var.j();
        } else {
            n85Var.d();
        }
        n53 reactionsWindow = ha5Var.D1.getReactionsWindow();
        if (reactionsWindow == null || reactionsWindow.r) {
            return;
        }
        ha5Var.D1.getReactionsWindow().e();
        ha5Var.D1.k();
    }

    @Override // p69
    public final boolean b() {
        return false;
    }

    @Override // p69
    public final boolean c() {
        return false;
    }

    @Override // p69
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint = this.b;
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, paint);
        }
        if (Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
            return;
        }
        ha5 ha5Var = this.c;
        if (ha5Var.G4 != null) {
            canvas.save();
            if (f > 0.0f) {
                this.a.rewind();
                this.a.addRoundRect(rectF, f, f, Path.Direction.CW);
                this.a.close();
                canvas.clipPath(this.a);
            } else {
                canvas.clipRect(rectF);
            }
            canvas.translate(-ha5Var.D1.getX(), -ha5Var.D1.getY());
            float f4 = ha5Var.H4;
            canvas.scale(f4, f4);
            canvas.drawRenderNode(ha5Var.G4);
            canvas.restore();
        }
    }

    @Override // p69
    public final boolean n() {
        return true;
    }

    @Override // p69
    public final void k() {
    }
}
