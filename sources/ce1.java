// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ce1 extends Drawable {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final bi9 h;
    public final htb i;
    public final /* synthetic */ htb j;

    public ce1(htb htbVar, htb htbVar2) {
        this.j = htbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = 1.0f;
        this.i = htbVar2;
        bi9 bi9Var = new bi9(R.raw.chat_audio_record_delete_3, cm.M(28.0f), cm.M(28.0f), false, null);
        this.h = bi9Var;
        bi9Var.q0 = true;
        paint.setColor(-2406842);
        bi9Var.d0 = true;
        bi9Var.M(-2406842, "Cup Red");
        bi9Var.M(-2406842, "Box");
        bi9Var.j();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z = this.g;
        bi9 bi9Var = this.h;
        if (z) {
            bi9Var.setAlpha((int) (this.b * 255.0f * this.c));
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
        bi9Var.setBounds(getBounds());
        if (this.g) {
            bi9Var.draw(canvas);
        }
        if (!this.g || !bi9Var.q()) {
            canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), cm.M(5.0f), paint);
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
