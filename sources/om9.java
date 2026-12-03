// default package

import android.text.SpannableString;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                jl0 jl0Var = ur9Var.y;
                if (jl0Var != null) {
                    TL_iv.PageBlock pageBlock = jl0Var.b;
                    if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                        String obj = ur9Var.f.getText().toString();
                        if (!obj.equals(ur9Var.I)) {
                            jl0 jl0Var2 = ur9Var.y;
                            String str = ((TL_iv.pageBlockPreformatted) jl0Var2.b).language;
                            int i = ur9Var.J + 1;
                            ur9Var.J = i;
                            pq2 pq2Var = new pq2(ur9Var, i, jl0Var2, obj, (byte) 6);
                            ds8 ds8Var = cm2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = ds8.b(str);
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
