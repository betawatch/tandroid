// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qm8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zm8 b;

    public /* synthetic */ qm8(zm8 zm8Var, boolean z) {
        this.a = (byte) 0;
        this.b = zm8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zm8 zm8Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new qm8(zm8Var, (byte) 3));
                yc2 yc2Var = zm8Var.M;
                if (yc2Var != null) {
                    yc2Var.setVisibility(0);
                    yc2 yc2Var2 = zm8Var.M;
                    yc2Var2.d6 = null;
                    yc2Var2.invalidate();
                }
                hu1 hu1Var = zm8Var.f0;
                if (hu1Var != null) {
                    gl.d3(hu1Var);
                    zm8Var.f0 = null;
                    break;
                }
                break;
            case 1:
                zm8Var.b(false);
                break;
            case 2:
                zm8Var.b(false);
                break;
            default:
                zm8Var.c();
                break;
        }
    }

    public /* synthetic */ qm8(zm8 zm8Var, byte b) {
        this.a = b;
        this.b = zm8Var;
    }
}
