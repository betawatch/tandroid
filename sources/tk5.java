// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tk5 implements vk9 {
    private final Path a = new Path();
    public final Paint b;
    public final /* synthetic */ nl5 c;

    public tk5(nl5 nl5Var) {
        this.c = nl5Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-14603467);
    }

    @Override // vk9
    public final boolean E0() {
        return true;
    }

    @Override // vk9
    public final boolean S() {
        return false;
    }

    @Override // vk9
    public final void o(View view, kl9 kl9Var, boolean z, boolean z2) {
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        String str = kl9Var.f;
        if (str == null) {
            str = "👍";
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        long j = kl9Var.g;
        if (j != 0) {
            tL_messageEntityCustomEmoji.document_id = j;
            tL_messageEntityCustomEmoji.offset = 0;
            tL_messageEntityCustomEmoji.length = str.length();
            tL_textWithEntities.entities.add(tL_messageEntityCustomEmoji);
        }
        nl5 nl5Var = this.c;
        nl5Var.p1(tL_textWithEntities);
        sj5 sj5Var = nl5Var.z1;
        if (sj5Var.o()) {
            sj5Var.k();
        } else {
            sj5Var.l();
        }
        w93 reactionsWindow = nl5Var.C1.getReactionsWindow();
        if (reactionsWindow == null || reactionsWindow.r) {
            return;
        }
        nl5Var.C1.getReactionsWindow().e();
        nl5Var.C1.k();
    }

    @Override // vk9
    public final void r0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint = this.b;
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, paint);
        }
        if (Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
            return;
        }
        nl5 nl5Var = this.c;
        if (nl5Var.F4 != null) {
            canvas.save();
            if (f > 0.0f) {
                this.a.rewind();
                this.a.addRoundRect(rectF, f, f, Path.Direction.CW);
                this.a.close();
                canvas.clipPath(this.a);
            } else {
                canvas.clipRect(rectF);
            }
            canvas.translate(-nl5Var.C1.getX(), -nl5Var.C1.getY());
            float f4 = nl5Var.G4;
            canvas.scale(f4, f4);
            canvas.drawRenderNode(nl5Var.F4);
            canvas.restore();
        }
    }

    @Override // vk9
    public final boolean v() {
        return false;
    }

    @Override // vk9
    public final void w0() {
    }
}
