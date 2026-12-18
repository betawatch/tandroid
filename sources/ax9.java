// default package

import android.text.SpannableString;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ax9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g2a b;

    public /* synthetic */ ax9(g2a g2aVar, byte b) {
        this.a = b;
        this.b = g2aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                break;
            default:
                g2a g2aVar = this.b;
                g2aVar.K = null;
                mm0 mm0Var = g2aVar.y;
                if (mm0Var != null) {
                    TL_iv.PageBlock pageBlock = mm0Var.b;
                    if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                        String obj = g2aVar.f.getText().toString();
                        if (!obj.equals(g2aVar.L)) {
                            mm0 mm0Var2 = g2aVar.y;
                            String str = ((TL_iv.pageBlockPreformatted) mm0Var2.b).language;
                            int i = g2aVar.M + 1;
                            g2aVar.M = i;
                            ps2 ps2Var = new ps2(g2aVar, i, mm0Var2, obj, (byte) 6);
                            p29 p29Var = ao2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = p29.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                ao2.a.d(spannableString.toString(), b, new oa2((Object) spannableString, (Object) ps2Var, (byte) 8));
                                break;
                            } else {
                                cm.f3(new nd2(ps2Var, spannableString, (byte) 19));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
