// default package

import android.app.Activity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class se8 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ glc d;

    public /* synthetic */ se8(String[] strArr, Activity activity, glc glcVar, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = activity;
        this.d = glcVar;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        glc glcVar = this.d;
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
                glcVar.a(Boolean.valueOf(z));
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
                glcVar.a(Boolean.valueOf(z));
                break;
        }
    }
}
