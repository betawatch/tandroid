// default package

import android.app.Activity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class nd8 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ mkc d;

    public /* synthetic */ nd8(String[] strArr, Activity activity, mkc mkcVar, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = activity;
        this.d = mkcVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        mkc mkcVar = this.d;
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
                mkcVar.a(Boolean.valueOf(z));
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
                mkcVar.a(Boolean.valueOf(z));
                break;
        }
    }
}
