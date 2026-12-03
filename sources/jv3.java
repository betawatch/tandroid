// default package

import android.graphics.Canvas;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class jv3 extends EdgeEffect {
    public final byte a;
    public final iv3 b;
    public final RecyclerView c;
    public final bf3 d;
    public boolean e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public jv3(RecyclerView recyclerView, int i, iv3 iv3Var) {
        super(recyclerView.getContext());
        this.d = new bf3(this, (byte) 19);
        this.c = recyclerView;
        this.a = i;
        this.b = iv3Var;
    }

    public final void a() {
        boolean b;
        if (this.f || this.e == (b = b())) {
            return;
        }
        this.e = b;
        iv3 iv3Var = this.b;
        if (iv3Var != null) {
            iv3Var.a(this.a, b);
        }
    }

    public final boolean b() {
        if (isFinished()) {
            return false;
        }
        return Build.VERSION.SDK_INT < 31 || getDistance() != 0.0f;
    }

    @Override // android.widget.EdgeEffect
    public final boolean draw(Canvas canvas) {
        boolean draw = super.draw(canvas);
        this.c.postOnAnimation(this.d);
        return draw;
    }

    @Override // android.widget.EdgeEffect
    public final void finish() {
        super.finish();
        a();
    }

    @Override // android.widget.EdgeEffect
    public final void onAbsorb(int i) {
        super.onAbsorb(i);
        a();
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f) {
        super.onPull(f);
        a();
    }

    @Override // android.widget.EdgeEffect
    public final float onPullDistance(float f, float f2) {
        float onPullDistance = super.onPullDistance(f, f2);
        a();
        return onPullDistance;
    }

    @Override // android.widget.EdgeEffect
    public final void onRelease() {
        super.onRelease();
        a();
    }

    @Override // android.widget.EdgeEffect
    public final void setSize(int i, int i2) {
        super.setSize(i, i2);
        a();
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f, float f2) {
        super.onPull(f, f2);
        a();
    }
}
