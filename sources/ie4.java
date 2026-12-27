// default package

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ie4 {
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
    public final void a(vf2 vf2Var) {
        TLRPC.Message message;
        String str;
        SpannableStringBuilder e = epb.e(new Object[0], 2131750797, false);
        hh7 messageObject = vf2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaStory) {
                TLRPC.User b2 = wp7.w1(vf2Var.g6).b2(Long.valueOf(((TLRPC.TL_messageMediaStory) messageMedia).user_id));
                String str2 = b2 == null ? "DELETED" : b2.first_name;
                int S0 = (int) ((an.S1() ? an.S0() : vf2Var.getParentWidth()) * 0.4f);
                int ceil = (int) Math.ceil(fqd.R2.measureText(oo6.M0(2131750388, null).concat(" ")));
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = (String) TextUtils.ellipsize(str2.replace('\n', ' '), fqd.S2, S0 - ceil, TextUtils.TruncateAt.END);
                String M0 = oo6.M0(2131750384, null);
                int indexOf = M0.indexOf("%1$s");
                String format = String.format(M0, str3);
                if (indexOf >= 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                    spannableStringBuilder.setSpan(new wae(an.o()), indexOf, str3.length() + indexOf, 33);
                    str = spannableStringBuilder;
                } else {
                    str = format;
                }
                TextPaint textPaint = fqd.T2;
                int M = an.M(10.0f) + ((int) (textPaint.measureText(e, 0, e.length()) + 1.0f));
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                this.b = new StaticLayout(e, textPaint, M, alignment, 1.0f, 0.0f, false);
                this.c = new StaticLayout(str, textPaint, an.M(10.0f) + ((int) (textPaint.measureText((CharSequence) str, 0, str.length()) + 1.0f)), alignment, 1.0f, 0.0f, false);
                this.e = 0;
                this.h = an.M(4.0f);
                this.i = an.M(12.0f);
                this.e = (int) rw2.i(this.h, 2.0f, an.M(4.0f) + this.c.getHeight() + an.M(2.0f) + this.b.getHeight() + an.M(4.0f), this.e);
                this.d = vf2Var.getExtraTextX() + an.M(20.0f) + an.M(12.0f) + Math.max(this.b.getWidth(), this.c.getWidth());
                return;
            }
        }
        this.h = an.M(4.0f);
        this.i = an.M(12.0f);
        this.e = 0;
        this.d = 0;
    }
}
