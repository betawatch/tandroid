// default package

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class i94 {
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
    public final void a(ld2 ld2Var) {
        TLRPC.Message message;
        String str;
        SpannableStringBuilder e = mcb.e(new Object[0], 2131750831, false);
        s87 messageObject = ld2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaStory) {
                TLRPC.User X1 = yg7.s1(ld2Var.d6).X1(Long.valueOf(((TLRPC.TL_messageMediaStory) messageMedia).user_id));
                String str2 = X1 == null ? "DELETED" : X1.first_name;
                int Q0 = (int) ((ol.P1() ? ol.Q0() : ld2Var.getParentWidth()) * 0.4f);
                int ceil = (int) Math.ceil(wtb.X2.measureText(of6.M0(2131750461, null).concat(" ")));
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = (String) TextUtils.ellipsize(str2.replace('\n', ' '), wtb.Y2, Q0 - ceil, TextUtils.TruncateAt.END);
                String M0 = of6.M0(2131750457, null);
                int indexOf = M0.indexOf("%1$s");
                String format = String.format(M0, str3);
                if (indexOf >= 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                    spannableStringBuilder.setSpan(new ydc(ol.o()), indexOf, str3.length() + indexOf, 33);
                    str = spannableStringBuilder;
                } else {
                    str = format;
                }
                TextPaint textPaint = wtb.Z2;
                int M = ol.M(10.0f) + ((int) (textPaint.measureText(e, 0, e.length()) + 1.0f));
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                this.b = new StaticLayout(e, textPaint, M, alignment, 1.0f, 0.0f, false);
                this.c = new StaticLayout(str, textPaint, ol.M(10.0f) + ((int) (textPaint.measureText((CharSequence) str, 0, str.length()) + 1.0f)), alignment, 1.0f, 0.0f, false);
                this.e = 0;
                this.h = ol.M(4.0f);
                this.i = ol.M(12.0f);
                this.e = (int) wt2.i(this.h, 2.0f, ol.M(4.0f) + this.c.getHeight() + ol.M(2.0f) + this.b.getHeight() + ol.M(4.0f), this.e);
                this.d = ld2Var.getExtraTextX() + ol.M(20.0f) + ol.M(12.0f) + Math.max(this.b.getWidth(), this.c.getWidth());
                return;
            }
        }
        this.h = ol.M(4.0f);
        this.i = ol.M(12.0f);
        this.e = 0;
        this.d = 0;
    }
}
