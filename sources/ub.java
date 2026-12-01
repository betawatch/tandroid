// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ub extends d0b {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ub(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override // d0b
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                c0b c0bVar = this.a;
                c0bVar.q = true;
                c0bVar.J = false;
                c0bVar.K = true;
                c0bVar.H = true;
                c0bVar.c();
                break;
            case 1:
                super.a();
                c0b c0bVar2 = this.a;
                c0bVar2.q = true;
                c0bVar2.J = false;
                c0bVar2.K = true;
                c0bVar2.H = true;
                c0bVar2.c();
                break;
            case 2:
                c0b c0bVar3 = this.a;
                c0bVar3.q = true;
                c0bVar3.J = false;
                c0bVar3.H = true;
                c0bVar3.I = true;
                c0bVar3.k = gl.M(-14.0f);
                c0b c0bVar4 = this.a;
                c0bVar4.x = (short) 2000;
                c0bVar4.y = (short) 3000;
                c0bVar4.r = (byte) 16;
                c0bVar4.G = false;
                c0bVar4.N = 28;
                c0bVar4.P = ctb.Dk;
                c0bVar4.c();
                break;
            case 3:
                a45 a45Var = new a45(50);
                this.a = a45Var;
                a45Var.N = 100;
                a45Var.L = false;
                a45Var.G = false;
                a45Var.J = true;
                a45Var.H = true;
                a45Var.I = false;
                a45Var.r = (byte) 4;
                a45Var.w = 0.98f;
                a45Var.v = 0.98f;
                a45Var.u = 0.98f;
                a45Var.c();
                break;
            case 4:
                c0b c0bVar5 = this.a;
                c0bVar5.q = true;
                c0bVar5.J = false;
                c0bVar5.H = true;
                c0bVar5.I = true;
                c0bVar5.k = gl.M(-14.0f);
                c0b c0bVar6 = this.a;
                c0bVar6.x = (short) 2000;
                c0bVar6.y = (short) 3000;
                c0bVar6.r = (byte) 16;
                c0bVar6.G = false;
                c0bVar6.N = 28;
                c0bVar6.P = ctb.Dk;
                c0bVar6.c();
                break;
            default:
                super.a();
                c0b c0bVar7 = this.a;
                c0bVar7.q = true;
                c0bVar7.J = false;
                c0bVar7.K = true;
                c0bVar7.H = true;
                c0bVar7.c();
                break;
        }
    }

    @Override // d0b
    public final int getStarsRectWidth() {
        switch (this.r) {
            case 0:
                return getMeasuredWidth();
            case 1:
                return getMeasuredWidth();
            case 2:
            default:
                return super.getStarsRectWidth();
            case 3:
                return getMeasuredWidth();
        }
    }

    @Override // d0b, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.r) {
            case 2:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - gl.M(52.0f));
                break;
            case 3:
            default:
                super.onMeasure(i, i2);
                break;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - gl.M(52.0f));
                break;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - gl.M(52.0f));
                break;
        }
    }
}
