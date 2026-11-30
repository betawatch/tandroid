// default package

import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class eq1 extends m01 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ec2 f;
    public final /* synthetic */ cv1 g;
    public final /* synthetic */ Object h;

    public /* synthetic */ eq1(cv1 cv1Var, int i, Object obj, ec2 ec2Var, byte b) {
        this.d = b;
        this.g = cv1Var;
        this.e = i;
        this.h = obj;
        this.f = ec2Var;
    }

    @Override // m01
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    gl.e3(new yd((Object) this, this.e, (byte) 14), 240L);
                    break;
                }
                break;
            default:
                if (!z) {
                    gl.e3(new yd((Object) this, this.e, (byte) 17), 240L);
                    break;
                }
                break;
        }
    }

    @Override // m01
    public final void d() {
        byte b = this.d;
        ec2 ec2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        cv1 cv1Var = this.g;
        switch (b) {
            case 0:
                cv1Var.mc = i;
                cv1Var.nc = 1;
                cv1Var.oc = (CharacterStyle) obj;
                ec2Var.invalidate();
                break;
            default:
                cv1Var.mc = i;
                cv1Var.nc = 3;
                cv1Var.pc = (String) obj;
                ec2Var.invalidate();
                break;
        }
    }
}
