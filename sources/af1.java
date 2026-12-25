// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class af1 extends Drawable {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final vi9 h;
    public final kub i;
    public final /* synthetic */ kub j;

    public af1(kub kubVar, kub kubVar2) {
        this.j = kubVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = 1.0f;
        this.i = kubVar2;
        vi9 vi9Var = new vi9(R.raw.chat_audio_record_delete_3, cn.M(28.0f), cn.M(28.0f), false, null);
        this.h = vi9Var;
        vi9Var.q0 = true;
        paint.setColor(-2406842);
        vi9Var.d0 = true;
        vi9Var.M(-2406842, "Cup Red");
        vi9Var.M(-2406842, "Box");
        vi9Var.j();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z = this.g;
        vi9 vi9Var = this.h;
        if (z) {
            vi9Var.setAlpha((int) (this.b * 255.0f * this.c));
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
        vi9Var.setBounds(getBounds());
        if (this.g) {
            vi9Var.draw(canvas);
        }
        if (!this.g || !vi9Var.q()) {
            canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), cn.M(5.0f), paint);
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
