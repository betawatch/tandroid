// default package

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qe4 {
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
    public final void a(eg2 eg2Var) {
        TLRPC.Message message;
        String str;
        SpannableStringBuilder e = kqb.e(new Object[0], 2131750797, false);
        fi7 messageObject = eg2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaStory) {
                TLRPC.User a2 = pq7.v1(eg2Var.g6).a2(Long.valueOf(((TLRPC.TL_messageMediaStory) messageMedia).user_id));
                String str2 = a2 == null ? "DELETED" : a2.first_name;
                int S0 = (int) ((cn.S1() ? cn.S0() : eg2Var.getParentWidth()) * 0.4f);
                int ceil = (int) Math.ceil(l8c.R2.measureText(xo6.M0(2131750389, null).concat(" ")));
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = (String) TextUtils.ellipsize(str2.replace('\n', ' '), l8c.S2, S0 - ceil, TextUtils.TruncateAt.END);
                String M0 = xo6.M0(2131750385, null);
                int indexOf = M0.indexOf("%1$s");
                String format = String.format(M0, str3);
                if (indexOf >= 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                    spannableStringBuilder.setSpan(new etc(cn.o()), indexOf, str3.length() + indexOf, 33);
                    str = spannableStringBuilder;
                } else {
                    str = format;
                }
                TextPaint textPaint = l8c.T2;
                int M = cn.M(10.0f) + ((int) (textPaint.measureText(e, 0, e.length()) + 1.0f));
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                this.b = new StaticLayout(e, textPaint, M, alignment, 1.0f, 0.0f, false);
                this.c = new StaticLayout(str, textPaint, cn.M(10.0f) + ((int) (textPaint.measureText((CharSequence) str, 0, str.length()) + 1.0f)), alignment, 1.0f, 0.0f, false);
                this.e = 0;
                this.h = cn.M(4.0f);
                this.i = cn.M(12.0f);
                this.e = (int) ax2.i(this.h, 2.0f, cn.M(4.0f) + this.c.getHeight() + cn.M(2.0f) + this.b.getHeight() + cn.M(4.0f), this.e);
                this.d = eg2Var.getExtraTextX() + cn.M(20.0f) + cn.M(12.0f) + Math.max(this.b.getWidth(), this.c.getWidth());
                return;
            }
        }
        this.h = cn.M(4.0f);
        this.i = cn.M(12.0f);
        this.e = 0;
        this.d = 0;
    }
}
