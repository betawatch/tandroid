// default package

import android.text.SpannableString;
import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ih9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wl9 b;

    public /* synthetic */ ih9(wl9 wl9Var, byte b) {
        this.a = b;
        this.b = wl9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                break;
            default:
                wl9 wl9Var = this.b;
                wl9Var.K = null;
                em0 em0Var = wl9Var.y;
                if (em0Var != null) {
                    oic oicVar = em0Var.b;
                    if ((oicVar instanceof dkc) && !TextUtils.isEmpty(((dkc) oicVar).language)) {
                        String obj = wl9Var.f.getText().toString();
                        if (!obj.equals(wl9Var.L)) {
                            em0 em0Var2 = wl9Var.y;
                            String str = ((dkc) em0Var2.b).language;
                            int i = wl9Var.M + 1;
                            wl9Var.M = i;
                            lo2 lo2Var = new lo2(wl9Var, i, em0Var2, obj, (byte) 6);
                            cp8 cp8Var = xj2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = cp8.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                xj2.a.e(spannableString.toString(), b, new i72((Object) spannableString, (Object) lo2Var, (byte) 8));
                                break;
                            } else {
                                pm.h3(new x92(lo2Var, spannableString, (byte) 20));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
