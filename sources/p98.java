// default package

import android.app.Activity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class p98 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ xjf d;

    public /* synthetic */ p98(String[] strArr, Activity activity, xjf xjfVar, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = activity;
        this.d = xjfVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        xjf xjfVar = this.d;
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
                xjfVar.a(Boolean.valueOf(z));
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
                xjfVar.a(Boolean.valueOf(z));
                break;
        }
    }
}
