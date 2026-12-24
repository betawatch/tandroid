// default package

import android.app.Activity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fh8 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ cqc d;

    public /* synthetic */ fh8(String[] strArr, Activity activity, cqc cqcVar, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = activity;
        this.d = cqcVar;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        cqc cqcVar = this.d;
        Activity activity = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                int length = strArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        if (activity.checkSelfPermission(strArr[i]) == 0) {
                            z = true;
                        } else {
                            i++;
                        }
                    }
                }
                cqcVar.a(Boolean.valueOf(z));
                break;
            default:
                int length2 = strArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        z = true;
                    } else if (activity.checkSelfPermission(strArr[i2]) == 0) {
                        i2++;
                    }
                }
                cqcVar.a(Boolean.valueOf(z));
                break;
        }
    }
}
