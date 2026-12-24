// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class of5 implements gf9 {
    private final Path a = new Path();
    public final Paint b;
    public final /* synthetic */ jg5 c;

    public of5(jg5 jg5Var) {
        this.c = jg5Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-14603467);
    }

    @Override // gf9
    public final boolean B() {
        return true;
    }

    @Override // gf9
    public final void b(View view, vf9 vf9Var, boolean z, boolean z2) {
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        String str = vf9Var.f;
        if (str == null) {
            str = "👍";
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        long j = vf9Var.g;
        if (j != 0) {
            tL_messageEntityCustomEmoji.document_id = j;
            tL_messageEntityCustomEmoji.offset = 0;
            tL_messageEntityCustomEmoji.length = str.length();
            tL_textWithEntities.entities.add(tL_messageEntityCustomEmoji);
        }
        jg5 jg5Var = this.c;
        jg5Var.p1(tL_textWithEntities);
        ne5 ne5Var = jg5Var.w1;
        if (ne5Var.o()) {
            ne5Var.k();
        } else {
            ne5Var.l();
        }
        u73 reactionsWindow = jg5Var.z1.getReactionsWindow();
        if (reactionsWindow == null || reactionsWindow.r) {
            return;
        }
        jg5Var.z1.getReactionsWindow().e();
        jg5Var.z1.k();
    }

    @Override // gf9
    public final boolean c() {
        return false;
    }

    @Override // gf9
    public final boolean p() {
        return false;
    }

    @Override // gf9
    public final void w(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint = this.b;
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, paint);
        }
        if (Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
            return;
        }
        jg5 jg5Var = this.c;
        if (jg5Var.C4 != null) {
            canvas.save();
            if (f > 0.0f) {
                this.a.rewind();
                this.a.addRoundRect(rectF, f, f, Path.Direction.CW);
                this.a.close();
                canvas.clipPath(this.a);
            } else {
                canvas.clipRect(rectF);
            }
            canvas.translate(-jg5Var.z1.getX(), -jg5Var.z1.getY());
            float f4 = jg5Var.D4;
            canvas.scale(f4, f4);
            canvas.drawRenderNode(jg5Var.C4);
            canvas.restore();
        }
    }

    @Override // gf9
    public final void y() {
    }
}
