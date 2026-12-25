// default package

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class oe4 {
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
    public final void a(dg2 dg2Var) {
        TLRPC.Message message;
        String str;
        SpannableStringBuilder e = lpb.e(new Object[0], 2131750797, false);
        qh7 messageObject = dg2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaStory) {
                TLRPC.User b2 = cq7.w1(dg2Var.g6).b2(Long.valueOf(((TLRPC.TL_messageMediaStory) messageMedia).user_id));
                String str2 = b2 == null ? "DELETED" : b2.first_name;
                int S0 = (int) ((cn.S1() ? cn.S0() : dg2Var.getParentWidth()) * 0.4f);
                int ceil = (int) Math.ceil(d7c.R2.measureText(uo6.M0(2131750388, null).concat(" ")));
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = (String) TextUtils.ellipsize(str2.replace('\n', ' '), d7c.S2, S0 - ceil, TextUtils.TruncateAt.END);
                String M0 = uo6.M0(2131750384, null);
                int indexOf = M0.indexOf("%1$s");
                String format = String.format(M0, str3);
                if (indexOf >= 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                    spannableStringBuilder.setSpan(new vrc(cn.o()), indexOf, str3.length() + indexOf, 33);
                    str = spannableStringBuilder;
                } else {
                    str = format;
                }
                TextPaint textPaint = d7c.T2;
                int M = cn.M(10.0f) + ((int) (textPaint.measureText(e, 0, e.length()) + 1.0f));
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                this.b = new StaticLayout(e, textPaint, M, alignment, 1.0f, 0.0f, false);
                this.c = new StaticLayout(str, textPaint, cn.M(10.0f) + ((int) (textPaint.measureText((CharSequence) str, 0, str.length()) + 1.0f)), alignment, 1.0f, 0.0f, false);
                this.e = 0;
                this.h = cn.M(4.0f);
                this.i = cn.M(12.0f);
                this.e = (int) yw2.i(this.h, 2.0f, cn.M(4.0f) + this.c.getHeight() + cn.M(2.0f) + this.b.getHeight() + cn.M(4.0f), this.e);
                this.d = dg2Var.getExtraTextX() + cn.M(20.0f) + cn.M(12.0f) + Math.max(this.b.getWidth(), this.c.getWidth());
                return;
            }
        }
        this.h = cn.M(4.0f);
        this.i = cn.M(12.0f);
        this.e = 0;
        this.d = 0;
    }
}
