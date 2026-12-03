// default package

import android.text.SpannableString;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tr9 b;

    public /* synthetic */ nm9(tr9 tr9Var, byte b) {
        this.a = b;
        this.b = tr9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                break;
            default:
                tr9 tr9Var = this.b;
                tr9Var.H = null;
                jl0 jl0Var = tr9Var.y;
                if (jl0Var != null) {
                    TL_iv.PageBlock pageBlock = jl0Var.b;
                    if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                        String obj = tr9Var.f.getText().toString();
                        if (!obj.equals(tr9Var.I)) {
                            jl0 jl0Var2 = tr9Var.y;
                            String str = ((TL_iv.pageBlockPreformatted) jl0Var2.b).language;
                            int i = tr9Var.J + 1;
                            tr9Var.J = i;
                            pq2 pq2Var = new pq2(tr9Var, i, jl0Var2, obj, (byte) 6);
                            cs8 cs8Var = cm2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = cs8.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                cm2.a.d(spannableString.toString(), b, new e92((Object) spannableString, (Object) pq2Var, (byte) 8));
                                break;
                            } else {
                                ol.d3(new xb2(pq2Var, spannableString, (byte) 19));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
