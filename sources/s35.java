// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u35 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ s35(u35 u35Var, boolean z, byte b) {
        this.a = b;
        this.b = u35Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        u35 u35Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    u35Var.H.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    u35Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
