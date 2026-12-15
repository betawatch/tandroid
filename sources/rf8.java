// default package

import android.app.Activity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rf8 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ cnc d;

    public /* synthetic */ rf8(String[] strArr, Activity activity, cnc cncVar, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = activity;
        this.d = cncVar;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        cnc cncVar = this.d;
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
                cncVar.a(Boolean.valueOf(z));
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
                cncVar.a(Boolean.valueOf(z));
                break;
        }
    }
}
