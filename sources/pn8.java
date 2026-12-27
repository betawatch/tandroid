// default package

import android.app.Activity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pn8 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ qhe d;

    public /* synthetic */ pn8(String[] strArr, Activity activity, qhe qheVar, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = activity;
        this.d = qheVar;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        qhe qheVar = this.d;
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
                qheVar.a(Boolean.valueOf(z));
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
                qheVar.a(Boolean.valueOf(z));
                break;
        }
    }
}
