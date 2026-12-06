// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fa8 extends ce9 {
    public final /* synthetic */ boolean g3;
    public final /* synthetic */ pa8 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public fa8(pa8 pa8Var, Context context, nvb nvbVar, int i) {
        super(context, nvbVar);
        this.h3 = pa8Var;
        this.g3 = i;
    }

    @Override // ce9
    public final Integer b1(int i) {
        pa8 pa8Var = this.h3;
        if ((i < pa8Var.c0 || i >= pa8Var.d0) && (i < pa8Var.e0 || i >= pa8Var.f0)) {
            return super.b1(i);
        }
        return 0;
    }

    @Override // ce9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        pa8 pa8Var = this.h3;
        va8 va8Var = pa8Var.F;
        if (!pa8Var.H || va8Var == null || pa8Var.G == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(va8Var.getLeft() + pa8Var.G.getLeft(), pa8Var.G.getTop());
        va8Var.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        pa8 pa8Var = this.h3;
        pa8Var.h();
        if (pa8Var.L != null) {
            if (pa8Var.K == null || !pa8Var.b()) {
                return;
            }
            pa8Var.K.o(false);
            return;
        }
        wa8 wa8Var = pa8Var.q0;
        o4b o4bVar = this.g3 ? wa8Var.c : wa8Var.b;
        if (o4bVar == null || !pa8Var.b()) {
            return;
        }
        o4bVar.a();
    }
}
