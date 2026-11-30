// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bfa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mfa b;

    public /* synthetic */ bfa(mfa mfaVar, byte b) {
        this.a = b;
        this.b = mfaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mfa mfaVar = this.b;
        switch (b) {
            case 0:
                mfaVar.b0();
                break;
            case 1:
                n01.u(mfaVar.getParentActivity(), xd6.M0(2131752111, null));
                break;
            default:
                mfaVar.c.g3.O(true);
                break;
        }
    }
}
