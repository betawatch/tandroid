// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rfa extends ufa {
    public final /* synthetic */ byte f;
    public final /* synthetic */ vfa g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rfa(vfa vfaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = vfaVar;
    }

    @Override // ufa
    public final void a() {
        byte b = this.f;
        vfa vfaVar = this.g;
        switch (b) {
            case 0:
                mfa mfaVar = vfaVar.h;
                double atan2 = Math.atan2(mfaVar.c - mfaVar.j, mfaVar.b - mfaVar.i) + 3.141592653589793d;
                mfa mfaVar2 = vfaVar.h;
                double d = mfaVar2.k / 5.5f;
                float cos = mfaVar2.b + ((float) (Math.cos(atan2) * d));
                float sin = vfaVar.h.c + ((float) (Math.sin(atan2) * d));
                this.d = cos;
                this.e = sin;
                break;
            case 1:
                mfa mfaVar3 = vfaVar.h;
                float f = mfaVar3.b + mfaVar3.d;
                float f2 = mfaVar3.c;
                this.d = f;
                this.e = f2;
                break;
            case 2:
                mfa mfaVar4 = vfaVar.h;
                float min = Math.min(mfaVar4.d, mfaVar4.e);
                mfa mfaVar5 = vfaVar.h;
                float f3 = (0.95105654f * min) + mfaVar5.b;
                float f4 = ((-0.309017f) * min) + mfaVar5.c;
                this.d = f3;
                this.e = f4;
                break;
            case 3:
                mfa mfaVar6 = vfaVar.h;
                float f5 = mfaVar6.b;
                float abs = mfaVar6.c - Math.abs(mfaVar6.e);
                this.d = f5;
                this.e = abs;
                break;
            case 4:
                mfa mfaVar7 = vfaVar.h;
                float f6 = mfaVar7.i;
                float f7 = mfaVar7.j;
                mfaVar7.i = f6;
                mfaVar7.j = f7;
                this.d = f6;
                this.e = f7;
                break;
            default:
                mfa mfaVar8 = vfaVar.h;
                this.d = mfaVar8.b;
                this.e = mfaVar8.c;
                break;
        }
    }

    @Override // ufa
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        vfa vfaVar = this.g;
        switch (b) {
            case 0:
                mfa mfaVar = vfaVar.h;
                double atan2 = Math.atan2(mfaVar.c - mfaVar.j, mfaVar.b - mfaVar.i) + 1.5707963267948966d;
                mfa mfaVar2 = vfaVar.h;
                float a = (nwe.a(mfaVar2.b, mfaVar2.c, mfaVar2.i, mfaVar2.j) * 5.5f) / 2.0f;
                mfa mfaVar3 = vfaVar.h;
                float f3 = mfaVar3.b;
                float f4 = mfaVar3.c;
                vfaVar.getClass();
                mfaVar3.k = Math.min(a, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                mfa mfaVar4 = vfaVar.h;
                float a2 = nwe.a(mfaVar4.b, mfaVar4.c, f, f2);
                mfaVar4.e = a2;
                mfaVar4.d = a2;
                return;
            case 2:
                mfa mfaVar5 = vfaVar.h;
                float a3 = nwe.a(mfaVar5.b, mfaVar5.c, f, f2);
                mfaVar5.e = a3;
                mfaVar5.d = a3;
                vfaVar.h.h = (float) ((((float) Math.atan2(r0.c - f2, f - r0.b)) - 0.3141592653589793d) + r0.h);
                a();
                return;
            case 3:
                vfaVar.h.h = (float) ((((float) Math.atan2(r12.c - f2, f - r12.b)) - 1.5707963267948966d) + r12.h);
                while (i < vfaVar.m.size()) {
                    ufa ufaVar = (ufa) vfaVar.m.get(i);
                    if (ufaVar instanceof tfa) {
                        ufaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                mfa mfaVar6 = vfaVar.h;
                mfaVar6.i = f;
                mfaVar6.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = mfaVar6.c;
                float f6 = mfaVar6.e;
                float f7 = f5 - f6;
                if (f2 > f7 && f2 < f5 + f6) {
                    float f8 = mfaVar6.b;
                    if (f <= f8) {
                        float f9 = f8 - mfaVar6.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + mfaVar6.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = mfaVar6.b;
                float f12 = mfaVar6.d;
                if (f > f11 - f12 && f < f11 + f12) {
                    if (f2 <= f5 && f2 > f7) {
                        this.e = f7;
                        f2 = f7;
                    } else if (f2 > f5) {
                        float f13 = f5 + f6;
                        if (f2 < f13) {
                            this.e = f13;
                            f2 = f13;
                        }
                    }
                }
                mfaVar6.i = f;
                mfaVar6.j = f2;
                return;
        }
        while (i < vfaVar.m.size()) {
            ufa ufaVar2 = (ufa) vfaVar.m.get(i);
            if (ufaVar2 != this) {
                ufaVar2.a();
            }
            i++;
        }
        mfa mfaVar7 = vfaVar.h;
        mfaVar7.b = f;
        mfaVar7.c = f2;
        this.d = f;
        this.e = f2;
    }

    public /* synthetic */ rfa(vfa vfaVar, byte b) {
        this.f = b;
        this.g = vfaVar;
    }
}
