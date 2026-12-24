// default package

import android.text.SpannableString;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sy9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w3a b;

    public /* synthetic */ sy9(w3a w3aVar, byte b) {
        this.a = b;
        this.b = w3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                break;
            default:
                w3a w3aVar = this.b;
                w3aVar.K = null;
                nn0 nn0Var = w3aVar.y;
                if (nn0Var != null) {
                    TL_iv.PageBlock pageBlock = nn0Var.b;
                    if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                        String obj = w3aVar.f.getText().toString();
                        if (!obj.equals(w3aVar.L)) {
                            nn0 nn0Var2 = w3aVar.y;
                            String str = ((TL_iv.pageBlockPreformatted) nn0Var2.b).language;
                            int i = w3aVar.M + 1;
                            w3aVar.M = i;
                            st2 st2Var = new st2(w3aVar, i, nn0Var2, obj, (byte) 6);
                            c49 c49Var = cp2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = c49.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                cp2.a.e(spannableString.toString(), b, new lb2((Object) spannableString, (Object) st2Var, (byte) 8));
                                break;
                            } else {
                                cn.g3(new ke2(st2Var, spannableString, (byte) 20));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
