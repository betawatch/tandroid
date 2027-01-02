// default package

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c74 {
    public boolean a;
    public StaticLayout b;
    public StaticLayout c;
    public int d;
    public int e;
    public float f;
    public float g;
    public float h;
    public float i;

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(nb2 nb2Var) {
        a9c a9cVar;
        String str;
        SpannableStringBuilder e = c4b.e(new Object[0], 2131750797, false);
        n57 messageObject = nb2Var.getMessageObject();
        if (messageObject != null && (a9cVar = messageObject.k) != null) {
            fec fecVar = a9cVar.media;
            if (fecVar instanceof dfc) {
                w8d b2 = rd7.w1(nb2Var.g6).b2(Long.valueOf(((dfc) fecVar).user_id));
                String str2 = b2 == null ? "DELETED" : b2.first_name;
                int S0 = (int) ((pm.S1() ? pm.S0() : nb2Var.getParentWidth()) * 0.4f);
                int ceil = (int) Math.ceil(eve.R2.measureText(md6.M0(2131750388, null).concat(" ")));
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = (String) TextUtils.ellipsize(str2.replace('\n', ' '), eve.S2, S0 - ceil, TextUtils.TruncateAt.END);
                String M0 = md6.M0(2131750384, null);
                int indexOf = M0.indexOf("%1$s");
                String format = String.format(M0, str3);
                if (indexOf >= 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                    spannableStringBuilder.setSpan(new wef(pm.o()), indexOf, str3.length() + indexOf, 33);
                    str = spannableStringBuilder;
                } else {
                    str = format;
                }
                TextPaint textPaint = eve.T2;
                int M = pm.M(10.0f) + ((int) (textPaint.measureText(e, 0, e.length()) + 1.0f));
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                this.b = new StaticLayout(e, textPaint, M, alignment, 1.0f, 0.0f, false);
                this.c = new StaticLayout(str, textPaint, pm.M(10.0f) + ((int) (textPaint.measureText((CharSequence) str, 0, str.length()) + 1.0f)), alignment, 1.0f, 0.0f, false);
                this.e = 0;
                this.h = pm.M(4.0f);
                this.i = pm.M(12.0f);
                this.e = (int) sr2.i(this.h, 2.0f, pm.M(4.0f) + this.c.getHeight() + pm.M(2.0f) + this.b.getHeight() + pm.M(4.0f), this.e);
                this.d = nb2Var.getExtraTextX() + pm.M(20.0f) + pm.M(12.0f) + Math.max(this.b.getWidth(), this.c.getWidth());
                return;
            }
        }
        this.h = pm.M(4.0f);
        this.i = pm.M(12.0f);
        this.e = 0;
        this.d = 0;
    }
}
