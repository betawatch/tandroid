// default package

import android.app.Activity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hm8 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ yvc d;

    public /* synthetic */ hm8(String[] strArr, Activity activity, yvc yvcVar, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = activity;
        this.d = yvcVar;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        yvc yvcVar = this.d;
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
                yvcVar.a(Boolean.valueOf(z));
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
                yvcVar.a(Boolean.valueOf(z));
                break;
        }
    }
}
