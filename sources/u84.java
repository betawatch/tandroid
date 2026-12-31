// default package

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class u84 {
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
    public final void a(hc2 hc2Var) {
        fac facVar;
        String str;
        SpannableStringBuilder e = h9b.e(new Object[0], 2131750797, false);
        z77 messageObject = hc2Var.getMessageObject();
        if (messageObject != null && (facVar = messageObject.k) != null) {
            mfc mfcVar = facVar.media;
            if (mfcVar instanceof jgc) {
                s8d b2 = gg7.w1(hc2Var.g6).b2(Long.valueOf(((jgc) mfcVar).user_id));
                String str2 = b2 == null ? "DELETED" : b2.first_name;
                int S0 = (int) ((pm.S1() ? pm.S0() : hc2Var.getParentWidth()) * 0.4f);
                int ceil = (int) Math.ceil(ave.R2.measureText(rf6.M0(2131750388, null).concat(" ")));
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = (String) TextUtils.ellipsize(str2.replace('\n', ' '), ave.S2, S0 - ceil, TextUtils.TruncateAt.END);
                String M0 = rf6.M0(2131750384, null);
                int indexOf = M0.indexOf("%1$s");
                String format = String.format(M0, str3);
                if (indexOf >= 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                    spannableStringBuilder.setSpan(new xef(pm.o()), indexOf, str3.length() + indexOf, 33);
                    str = spannableStringBuilder;
                } else {
                    str = format;
                }
                TextPaint textPaint = ave.T2;
                int M = pm.M(10.0f) + ((int) (textPaint.measureText(e, 0, e.length()) + 1.0f));
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                this.b = new StaticLayout(e, textPaint, M, alignment, 1.0f, 0.0f, false);
                this.c = new StaticLayout(str, textPaint, pm.M(10.0f) + ((int) (textPaint.measureText((CharSequence) str, 0, str.length()) + 1.0f)), alignment, 1.0f, 0.0f, false);
                this.e = 0;
                this.h = pm.M(4.0f);
                this.i = pm.M(12.0f);
                this.e = (int) os2.i(this.h, 2.0f, pm.M(4.0f) + this.c.getHeight() + pm.M(2.0f) + this.b.getHeight() + pm.M(4.0f), this.e);
                this.d = hc2Var.getExtraTextX() + pm.M(20.0f) + pm.M(12.0f) + Math.max(this.b.getWidth(), this.c.getWidth());
                return;
            }
        }
        this.h = pm.M(4.0f);
        this.i = pm.M(12.0f);
        this.e = 0;
        this.d = 0;
    }
}
