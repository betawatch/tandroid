// default package

import android.text.SpannableString;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ly9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p3a b;

    public /* synthetic */ ly9(p3a p3aVar, byte b) {
        this.a = b;
        this.b = p3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                break;
            default:
                p3a p3aVar = this.b;
                p3aVar.K = null;
                jn0 jn0Var = p3aVar.y;
                if (jn0Var != null) {
                    TL_iv.PageBlock pageBlock = jn0Var.b;
                    if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                        String obj = p3aVar.f.getText().toString();
                        if (!obj.equals(p3aVar.L)) {
                            jn0 jn0Var2 = p3aVar.y;
                            String str = ((TL_iv.pageBlockPreformatted) jn0Var2.b).language;
                            int i = p3aVar.M + 1;
                            p3aVar.M = i;
                            kt2 kt2Var = new kt2(p3aVar, i, jn0Var2, obj, (byte) 6);
                            x39 x39Var = uo2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = x39.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                uo2.a.e(spannableString.toString(), b, new eb2((Object) spannableString, (Object) kt2Var, (byte) 8));
                                break;
                            } else {
                                an.h3(new ce2(kt2Var, spannableString, (byte) 20));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
