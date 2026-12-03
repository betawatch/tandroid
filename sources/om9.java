// default package

import android.text.SpannableString;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class om9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ur9 b;

    public /* synthetic */ om9(ur9 ur9Var, byte b) {
        this.a = b;
        this.b = ur9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                break;
            default:
                ur9 ur9Var = this.b;
                ur9Var.H = null;
                kl0 kl0Var = ur9Var.y;
                if (kl0Var != null) {
                    TL_iv.PageBlock pageBlock = kl0Var.b;
                    if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                        String obj = ur9Var.f.getText().toString();
                        if (!obj.equals(ur9Var.I)) {
                            kl0 kl0Var2 = ur9Var.y;
                            String str = ((TL_iv.pageBlockPreformatted) kl0Var2.b).language;
                            int i = ur9Var.J + 1;
                            ur9Var.J = i;
                            qq2 qq2Var = new qq2(ur9Var, i, kl0Var2, obj, (byte) 6);
                            ds8 ds8Var = dm2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = ds8.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                dm2.a.d(spannableString.toString(), b, new f92((Object) spannableString, (Object) qq2Var, (byte) 8));
                                break;
                            } else {
                                pl.e3(new yb2(qq2Var, spannableString, (byte) 19));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
