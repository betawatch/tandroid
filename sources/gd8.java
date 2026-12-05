// default package

import android.app.Activity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gd8 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ fkc d;

    public /* synthetic */ gd8(String[] strArr, Activity activity, fkc fkcVar, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = activity;
        this.d = fkcVar;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        fkc fkcVar = this.d;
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
                fkcVar.a(Boolean.valueOf(z));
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
                fkcVar.a(Boolean.valueOf(z));
                break;
        }
    }
}
