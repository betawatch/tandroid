// default package

import android.app.Activity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ib8 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ vhc d;

    public /* synthetic */ ib8(String[] strArr, Activity activity, vhc vhcVar, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = activity;
        this.d = vhcVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        vhc vhcVar = this.d;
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
                vhcVar.a(Boolean.valueOf(z));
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
                vhcVar.a(Boolean.valueOf(z));
                break;
        }
    }
}
