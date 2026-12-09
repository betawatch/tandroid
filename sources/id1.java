// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class id1 extends Drawable {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final ia9 h;
    public final wjb i;
    public final /* synthetic */ wjb j;

    public id1(wjb wjbVar, wjb wjbVar2) {
        this.j = wjbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = 1.0f;
        this.i = wjbVar2;
        ia9 ia9Var = new ia9(R.raw.chat_audio_record_delete_3, bm.M(28.0f), bm.M(28.0f), false, null);
        this.h = ia9Var;
        ia9Var.p0 = true;
        paint.setColor(-2406842);
        ia9Var.a0 = true;
        ia9Var.M(-2406842, "Cup Red");
        ia9Var.M(-2406842, "Box");
        ia9Var.j();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z = this.g;
        ia9 ia9Var = this.h;
        if (z) {
            ia9Var.setAlpha((int) (this.b * 255.0f * this.c));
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
        ia9Var.setBounds(getBounds());
        if (this.g) {
            ia9Var.draw(canvas);
        }
        if (!this.g || !ia9Var.q()) {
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
