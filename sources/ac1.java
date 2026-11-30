// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class ac1 extends Drawable {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final p59 h;
    public final gfb i;
    public final /* synthetic */ gfb j;

    public ac1(gfb gfbVar, gfb gfbVar2) {
        this.j = gfbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = 1.0f;
        this.i = gfbVar2;
        p59 p59Var = new p59(R.raw.chat_audio_record_delete_3, hl.M(28.0f), hl.M(28.0f), false, null);
        this.h = p59Var;
        p59Var.p0 = true;
        paint.setColor(-2406842);
        p59Var.a0 = true;
        p59Var.L(-2406842, "Cup Red");
        p59Var.L(-2406842, "Box");
        p59Var.j();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z = this.g;
        p59 p59Var = this.h;
        if (z) {
            p59Var.setAlpha((int) (this.b * 255.0f * this.c));
        }
        int i = (int) (this.b * 255.0f * this.c);
        Paint paint = this.a;
        paint.setAlpha(i);
        long currentTimeMillis = System.currentTimeMillis() - this.d;
        if (this.e || this.g) {
            float f = (currentTimeMillis / 600.0f) + this.b;
            this.b = f;
            if (f >= 1.0f) {
                this.b = 1.0f;
                this.e = false;
            }
        } else {
            float f2 = this.b - (currentTimeMillis / 600.0f);
            this.b = f2;
            if (f2 <= 0.0f) {
                this.b = 0.0f;
                this.e = true;
            }
        }
        this.d = System.currentTimeMillis();
        p59Var.setBounds(getBounds());
        if (this.g) {
            p59Var.draw(canvas);
        }
        if (!this.g || !p59Var.p()) {
            canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), hl.M(5.0f), paint);
        }
        this.j.invalidate();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.c = i / 255.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
