// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class cf1 extends Drawable {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final vj9 h;
    public final jvb i;
    public final /* synthetic */ jvb j;

    public cf1(jvb jvbVar, jvb jvbVar2) {
        this.j = jvbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = 1.0f;
        this.i = jvbVar2;
        vj9 vj9Var = new vj9(R.raw.chat_audio_record_delete_3, cn.M(28.0f), cn.M(28.0f), false, null);
        this.h = vj9Var;
        vj9Var.q0 = true;
        paint.setColor(-2406842);
        vj9Var.d0 = true;
        vj9Var.M(-2406842, "Cup Red");
        vj9Var.M(-2406842, "Box");
        vj9Var.j();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z = this.g;
        vj9 vj9Var = this.h;
        if (z) {
            vj9Var.setAlpha((int) (this.b * 255.0f * this.c));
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
        vj9Var.setBounds(getBounds());
        if (this.g) {
            vj9Var.draw(canvas);
        }
        if (!this.g || !vj9Var.q()) {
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
