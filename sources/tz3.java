// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class tz3 extends neb {
    public final /* synthetic */ boolean H3;
    public final /* synthetic */ uz3 I3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz3(uz3 uz3Var, Context context, int i, k0c k0cVar, boolean z) {
        super(i, k0cVar, context);
        this.I3 = uz3Var;
        this.H3 = z;
    }

    @Override // neb
    public final keb[] M1(keb[] kebVarArr) {
        if (kebVarArr != null && this.H3) {
            int i = 0;
            while (true) {
                if (i >= kebVarArr.length) {
                    i = -1;
                    break;
                }
                keb kebVar = kebVarArr[i];
                if (kebVar != null && kebVar.b) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                int length = kebVarArr.length;
                keb[] kebVarArr2 = new keb[length];
                kebVarArr2[0] = kebVarArr[i];
                int i2 = 1;
                while (i2 < length) {
                    kebVarArr2[i2] = kebVarArr[i2 <= i ? i2 - 1 : i2];
                    i2++;
                }
                return kebVarArr2;
            }
        }
        return kebVarArr;
    }

    @Override // neb
    public final void P1(int i) {
        super.P1(i);
        this.I3.d(false);
    }
}
