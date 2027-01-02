// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class tc1 extends Drawable {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final n39 h;
    public final v8b i;
    public final /* synthetic */ v8b j;

    public tc1(v8b v8bVar, v8b v8bVar2) {
        this.j = v8bVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = 1.0f;
        this.i = v8bVar2;
        n39 n39Var = new n39(R.raw.chat_audio_record_delete_3, pm.M(28.0f), pm.M(28.0f), false, null);
        this.h = n39Var;
        n39Var.q0 = true;
        paint.setColor(-2406842);
        n39Var.d0 = true;
        n39Var.M(-2406842, "Cup Red");
        n39Var.M(-2406842, "Box");
        n39Var.j();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z = this.g;
        n39 n39Var = this.h;
        if (z) {
            n39Var.setAlpha((int) (this.b * 255.0f * this.c));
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
        n39Var.setBounds(getBounds());
        if (this.g) {
            n39Var.draw(canvas);
        }
        if (!this.g || !n39Var.q()) {
            canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), pm.M(5.0f), paint);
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
