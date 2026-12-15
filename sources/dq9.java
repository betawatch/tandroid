// default package

import android.text.SpannableString;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jv9 b;

    public /* synthetic */ dq9(jv9 jv9Var, byte b) {
        this.a = b;
        this.b = jv9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                break;
            default:
                jv9 jv9Var = this.b;
                jv9Var.H = null;
                wl0 wl0Var = jv9Var.y;
                if (wl0Var != null) {
                    TL_iv.PageBlock pageBlock = wl0Var.b;
                    if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                        String obj = jv9Var.f.getText().toString();
                        if (!obj.equals(jv9Var.I)) {
                            wl0 wl0Var2 = jv9Var.y;
                            String str = ((TL_iv.pageBlockPreformatted) wl0Var2.b).language;
                            int i = jv9Var.J + 1;
                            jv9Var.J = i;
                            kr2 kr2Var = new kr2(jv9Var, i, wl0Var2, obj, (byte) 6);
                            wv8 wv8Var = xm2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = wv8.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                xm2.a.d(spannableString.toString(), b, new l92((Object) spannableString, (Object) kr2Var, (byte) 8));
                                break;
                            } else {
                                bm.f3(new kc2(kr2Var, spannableString, (byte) 18));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
