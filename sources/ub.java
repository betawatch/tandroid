// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ub extends e0b {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ub(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override // e0b
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                d0b d0bVar = this.a;
                d0bVar.q = true;
                d0bVar.J = false;
                d0bVar.K = true;
                d0bVar.H = true;
                d0bVar.c();
                break;
            case 1:
                super.a();
                d0b d0bVar2 = this.a;
                d0bVar2.q = true;
                d0bVar2.J = false;
                d0bVar2.K = true;
                d0bVar2.H = true;
                d0bVar2.c();
                break;
            case 2:
                d0b d0bVar3 = this.a;
                d0bVar3.q = true;
                d0bVar3.J = false;
                d0bVar3.H = true;
                d0bVar3.I = true;
                d0bVar3.k = gl.M(-14.0f);
                d0b d0bVar4 = this.a;
                d0bVar4.x = (short) 2000;
                d0bVar4.y = (short) 3000;
                d0bVar4.r = (byte) 16;
                d0bVar4.G = false;
                d0bVar4.N = 28;
                d0bVar4.P = etb.Dk;
                d0bVar4.c();
                break;
            case 3:
                z35 z35Var = new z35(50);
                this.a = z35Var;
                z35Var.N = 100;
                z35Var.L = false;
                z35Var.G = false;
                z35Var.J = true;
                z35Var.H = true;
                z35Var.I = false;
                z35Var.r = (byte) 4;
                z35Var.w = 0.98f;
                z35Var.v = 0.98f;
                z35Var.u = 0.98f;
                z35Var.c();
                break;
            case 4:
                d0b d0bVar5 = this.a;
                d0bVar5.q = true;
                d0bVar5.J = false;
                d0bVar5.H = true;
                d0bVar5.I = true;
                d0bVar5.k = gl.M(-14.0f);
                d0b d0bVar6 = this.a;
                d0bVar6.x = (short) 2000;
                d0bVar6.y = (short) 3000;
                d0bVar6.r = (byte) 16;
                d0bVar6.G = false;
                d0bVar6.N = 28;
                d0bVar6.P = etb.Dk;
                d0bVar6.c();
                break;
            default:
                super.a();
                d0b d0bVar7 = this.a;
                d0bVar7.q = true;
                d0bVar7.J = false;
                d0bVar7.K = true;
                d0bVar7.H = true;
                d0bVar7.c();
                break;
        }
    }

    @Override // e0b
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

    @Override // e0b, android.view.View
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
