// default package

import android.text.SpannableString;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q2a b;

    public /* synthetic */ mx9(q2a q2aVar, byte b) {
        this.a = b;
        this.b = q2aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                break;
            default:
                q2a q2aVar = this.b;
                q2aVar.K = null;
                jn0 jn0Var = q2aVar.y;
                if (jn0Var != null) {
                    TL_iv.PageBlock pageBlock = jn0Var.b;
                    if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                        String obj = q2aVar.f.getText().toString();
                        if (!obj.equals(q2aVar.L)) {
                            jn0 jn0Var2 = q2aVar.y;
                            String str = ((TL_iv.pageBlockPreformatted) jn0Var2.b).language;
                            int i = q2aVar.M + 1;
                            q2aVar.M = i;
                            jt2 jt2Var = new jt2(q2aVar, i, jn0Var2, obj, (byte) 6);
                            x29 x29Var = to2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = x29.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                to2.a.e(spannableString.toString(), b, new db2((Object) spannableString, (Object) jt2Var, (byte) 8));
                                break;
                            } else {
                                an.h3(new be2(jt2Var, spannableString, (byte) 20));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
