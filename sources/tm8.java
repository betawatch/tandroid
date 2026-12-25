// default package

import android.app.Activity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class tm8 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ cxc d;

    public /* synthetic */ tm8(String[] strArr, Activity activity, cxc cxcVar, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = activity;
        this.d = cxcVar;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        cxc cxcVar = this.d;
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
                cxcVar.a(Boolean.valueOf(z));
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
                cxcVar.a(Boolean.valueOf(z));
                break;
        }
    }
}
