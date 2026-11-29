// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class sfa extends ufa {
    public final /* synthetic */ byte f;
    public final /* synthetic */ rfa g;
    public final /* synthetic */ vfa h;

    public /* synthetic */ sfa(vfa vfaVar, rfa rfaVar, byte b) {
        this.f = b;
        this.h = vfaVar;
        this.g = rfaVar;
    }

    @Override // ufa
    public final void a() {
        byte b = this.f;
        vfa vfaVar = this.h;
        switch (b) {
            case 0:
                mfa mfaVar = vfaVar.h;
                float f = mfaVar.i;
                float f2 = mfaVar.j;
                this.d = f;
                this.e = f2;
                break;
            default:
                mfa mfaVar2 = vfaVar.h;
                float f3 = mfaVar2.d;
                float f4 = mfaVar2.e;
                this.d = f3;
                this.e = f4;
                break;
        }
    }

    @Override // ufa
    public final void b(float f, float f2) {
        byte b = this.f;
        rfa rfaVar = this.g;
        vfa vfaVar = this.h;
        switch (b) {
            case 0:
                mfa mfaVar = vfaVar.h;
                mfaVar.i = f;
                mfaVar.j = f2;
                this.d = f;
                this.e = f2;
                rfaVar.a();
                break;
            default:
                mfa mfaVar2 = vfaVar.h;
                mfaVar2.d = f;
                mfaVar2.e = f2;
                this.d = f;
                this.e = f2;
                rfaVar.a();
                break;
        }
    }
}
