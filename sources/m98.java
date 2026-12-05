// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m98 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pa8 b;

    public /* synthetic */ m98(pa8 pa8Var, byte b) {
        this.a = b;
        this.b = pa8Var;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        pa8 pa8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                is1 is1Var = pa8Var.J;
                if (is1Var != null) {
                    is1Var.D(num.intValue());
                    break;
                }
                break;
            default:
                pa8Var.r = false;
                pa8Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    pa8Var.A0();
                    pa8Var.finishFragment();
                    pa8Var.I0();
                    break;
                }
                break;
        }
    }
}
