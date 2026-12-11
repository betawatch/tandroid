// default package

import android.text.SpannableString;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ro9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xt9 b;

    public /* synthetic */ ro9(xt9 xt9Var, byte b) {
        this.a = b;
        this.b = xt9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                break;
            default:
                xt9 xt9Var = this.b;
                xt9Var.H = null;
                wl0 wl0Var = xt9Var.y;
                if (wl0Var != null) {
                    TL_iv.PageBlock pageBlock = wl0Var.b;
                    if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                        String obj = xt9Var.f.getText().toString();
                        if (!obj.equals(xt9Var.I)) {
                            wl0 wl0Var2 = xt9Var.y;
                            String str = ((TL_iv.pageBlockPreformatted) wl0Var2.b).language;
                            int i = xt9Var.J + 1;
                            xt9Var.J = i;
                            yq2 yq2Var = new yq2(xt9Var, i, wl0Var2, obj, (byte) 6);
                            qu8 qu8Var = lm2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = qu8.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                lm2.a.d(spannableString.toString(), b, new l92((Object) spannableString, (Object) yq2Var, (byte) 8));
                                break;
                            } else {
                                am.f3(new bc2(yq2Var, spannableString, (byte) 20));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
