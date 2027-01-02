// default package

import android.graphics.Point;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class exe extends i2h {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fq7 b;

    public /* synthetic */ exe(fq7 fq7Var, byte b) {
        this.a = b;
        this.b = fq7Var;
    }

    @Override // i2h
    public final void a() {
        switch (this.a) {
            case 1:
                ((ktf) this.b).w.invalidate();
                break;
        }
    }

    @Override // i2h
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                Point point = pm.q;
                if ((point.x <= point.y) == (i <= i2)) {
                    ((oxe) this.b).C0.invalidate();
                    break;
                }
                break;
        }
    }
}
