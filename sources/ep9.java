// default package

import android.text.SpannableString;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ep9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hu9 b;

    public /* synthetic */ ep9(hu9 hu9Var, byte b) {
        this.a = b;
        this.b = hu9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                break;
            default:
                hu9 hu9Var = this.b;
                hu9Var.K = null;
                nm0 nm0Var = hu9Var.y;
                if (nm0Var != null) {
                    TL_iv.PageBlock pageBlock = nm0Var.b;
                    if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                        String obj = hu9Var.f.getText().toString();
                        if (!obj.equals(hu9Var.L)) {
                            nm0 nm0Var2 = hu9Var.y;
                            String str = ((TL_iv.pageBlockPreformatted) nm0Var2.b).language;
                            int i = hu9Var.M + 1;
                            hu9Var.M = i;
                            vq2 vq2Var = new vq2(hu9Var, i, nm0Var2, obj, (byte) 6);
                            kv8 kv8Var = fm2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = kv8.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                fm2.a.e(spannableString.toString(), b, new e92((Object) spannableString, (Object) vq2Var, (byte) 8));
                                break;
                            } else {
                                nm.h3(new zb2(vq2Var, spannableString, (byte) 20));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
