// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ac1 extends Drawable {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final j49 h;
    public final zdb i;
    public final /* synthetic */ zdb j;

    public ac1(zdb zdbVar, zdb zdbVar2) {
        this.j = zdbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = 1.0f;
        this.i = zdbVar2;
        j49 j49Var = new j49(R.raw.chat_audio_record_delete_3, gl.M(28.0f), gl.M(28.0f), false, null);
        this.h = j49Var;
        j49Var.p0 = true;
        paint.setColor(-2406842);
        j49Var.a0 = true;
        j49Var.L(-2406842, "Cup Red");
        j49Var.L(-2406842, "Box");
        j49Var.j();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z = this.g;
        j49 j49Var = this.h;
        if (z) {
            j49Var.setAlpha((int) (this.b * 255.0f * this.c));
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
        j49Var.setBounds(getBounds());
        if (this.g) {
            j49Var.draw(canvas);
        }
        if (!this.g || !j49Var.p()) {
            canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), gl.M(5.0f), paint);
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
