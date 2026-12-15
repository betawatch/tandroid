// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class ld1 extends Drawable {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final ab9 h;
    public final dlb i;
    public final /* synthetic */ dlb j;

    public ld1(dlb dlbVar, dlb dlbVar2) {
        this.j = dlbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = 1.0f;
        this.i = dlbVar2;
        ab9 ab9Var = new ab9(R.raw.chat_audio_record_delete_3, bm.M(28.0f), bm.M(28.0f), false, null);
        this.h = ab9Var;
        ab9Var.p0 = true;
        paint.setColor(-2406842);
        ab9Var.a0 = true;
        ab9Var.M(-2406842, "Cup Red");
        ab9Var.M(-2406842, "Box");
        ab9Var.j();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z = this.g;
        ab9 ab9Var = this.h;
        if (z) {
            ab9Var.setAlpha((int) (this.b * 255.0f * this.c));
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
        ab9Var.setBounds(getBounds());
        if (this.g) {
            ab9Var.draw(canvas);
        }
        if (!this.g || !ab9Var.q()) {
            canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), bm.M(5.0f), paint);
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
