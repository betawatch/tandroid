// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ub extends sxa {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ub(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override // sxa
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                rxa rxaVar = this.a;
                rxaVar.q = true;
                rxaVar.J = false;
                rxaVar.K = true;
                rxaVar.H = true;
                rxaVar.c();
                break;
            case 1:
                super.a();
                rxa rxaVar2 = this.a;
                rxaVar2.q = true;
                rxaVar2.J = false;
                rxaVar2.K = true;
                rxaVar2.H = true;
                rxaVar2.c();
                break;
            case 2:
                rxa rxaVar3 = this.a;
                rxaVar3.q = true;
                rxaVar3.J = false;
                rxaVar3.H = true;
                rxaVar3.I = true;
                rxaVar3.k = gl.M(-14.0f);
                rxa rxaVar4 = this.a;
                rxaVar4.x = (short) 2000;
                rxaVar4.y = (short) 3000;
                rxaVar4.r = (byte) 16;
                rxaVar4.G = false;
                rxaVar4.N = 28;
                rxaVar4.P = pqb.Dk;
                rxaVar4.c();
                break;
            case 3:
                h25 h25Var = new h25(50);
                this.a = h25Var;
                h25Var.N = 100;
                h25Var.L = false;
                h25Var.G = false;
                h25Var.J = true;
                h25Var.H = true;
                h25Var.I = false;
                h25Var.r = (byte) 4;
                h25Var.w = 0.98f;
                h25Var.v = 0.98f;
                h25Var.u = 0.98f;
                h25Var.c();
                break;
            case 4:
                rxa rxaVar5 = this.a;
                rxaVar5.q = true;
                rxaVar5.J = false;
                rxaVar5.H = true;
                rxaVar5.I = true;
                rxaVar5.k = gl.M(-14.0f);
                rxa rxaVar6 = this.a;
                rxaVar6.x = (short) 2000;
                rxaVar6.y = (short) 3000;
                rxaVar6.r = (byte) 16;
                rxaVar6.G = false;
                rxaVar6.N = 28;
                rxaVar6.P = pqb.Dk;
                rxaVar6.c();
                break;
            default:
                super.a();
                rxa rxaVar7 = this.a;
                rxaVar7.q = true;
                rxaVar7.J = false;
                rxaVar7.K = true;
                rxaVar7.H = true;
                rxaVar7.c();
                break;
        }
    }

    @Override // sxa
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

    @Override // sxa, android.view.View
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
