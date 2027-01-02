// default package

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class igf extends ColorDrawable {
    public final int a;
    public final ave b;

    public igf(int i, ave aveVar) {
        super(eve.u0(i, aveVar));
        this.a = i;
        this.b = aveVar;
    }

    @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int u0 = eve.u0(this.a, this.b);
        if (getColor() != u0) {
            setColor(u0);
        }
        super.draw(canvas);
    }
}
