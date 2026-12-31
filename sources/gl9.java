// default package

import android.text.SpannableString;
import android.text.TextUtils;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class gl9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq9 b;

    public /* synthetic */ gl9(cq9 cq9Var, byte b) {
        this.a = b;
        this.b = cq9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                break;
            default:
                cq9 cq9Var = this.b;
                cq9Var.K = null;
                hm0 hm0Var = cq9Var.y;
                if (hm0Var != null) {
                    wjc wjcVar = hm0Var.b;
                    if ((wjcVar instanceof llc) && !TextUtils.isEmpty(((llc) wjcVar).language)) {
                        String obj = cq9Var.f.getText().toString();
                        if (!obj.equals(cq9Var.L)) {
                            hm0 hm0Var2 = cq9Var.y;
                            String str = ((llc) hm0Var2.b).language;
                            int i = cq9Var.M + 1;
                            cq9Var.M = i;
                            hp2 hp2Var = new hp2(cq9Var, i, hm0Var2, obj, (byte) 6);
                            fs8 fs8Var = tk2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = fs8.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                tk2.a.e(spannableString.toString(), b, new y72((Object) spannableString, (Object) hp2Var, (byte) 8));
                                break;
                            } else {
                                pm.h3(new sa2(hp2Var, spannableString, (byte) 20));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
