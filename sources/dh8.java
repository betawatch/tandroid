// default package

import android.app.Activity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class dh8 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ ubf d;

    public /* synthetic */ dh8(String[] strArr, Activity activity, ubf ubfVar, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = activity;
        this.d = ubfVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        ubf ubfVar = this.d;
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
                ubfVar.a(Boolean.valueOf(z));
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
                ubfVar.a(Boolean.valueOf(z));
                break;
        }
    }
}
