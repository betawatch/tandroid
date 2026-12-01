// default package

import android.app.Activity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hb8 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ shc d;

    public /* synthetic */ hb8(String[] strArr, Activity activity, shc shcVar, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = activity;
        this.d = shcVar;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        shc shcVar = this.d;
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
                shcVar.a(Boolean.valueOf(z));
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
                shcVar.a(Boolean.valueOf(z));
                break;
        }
    }
}
