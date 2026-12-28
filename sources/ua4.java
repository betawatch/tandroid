// default package

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ua4 {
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
    public final void a(od2 od2Var) {
        TLRPC.Message message;
        String str;
        SpannableStringBuilder e = teb.e(new Object[0], 2131750797, false);
        xa7 messageObject = od2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaStory) {
                qzc b2 = gj7.w1(od2Var.g6).b2(Long.valueOf(((TLRPC.TL_messageMediaStory) messageMedia).user_id));
                String str2 = b2 == null ? "DELETED" : b2.first_name;
                int S0 = (int) ((nm.S1() ? nm.S0() : od2Var.getParentWidth()) * 0.4f);
                int ceil = (int) Math.ceil(aje.R2.measureText(ki6.M0(2131750388, null).concat(" ")));
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = (String) TextUtils.ellipsize(str2.replace('\n', ' '), aje.S2, S0 - ceil, TextUtils.TruncateAt.END);
                String M0 = ki6.M0(2131750384, null);
                int indexOf = M0.indexOf("%1$s");
                String format = String.format(M0, str3);
                if (indexOf >= 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                    spannableStringBuilder.setSpan(new a3f(nm.o()), indexOf, str3.length() + indexOf, 33);
                    str = spannableStringBuilder;
                } else {
                    str = format;
                }
                TextPaint textPaint = aje.T2;
                int M = nm.M(10.0f) + ((int) (textPaint.measureText(e, 0, e.length()) + 1.0f));
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                this.b = new StaticLayout(e, textPaint, M, alignment, 1.0f, 0.0f, false);
                this.c = new StaticLayout(str, textPaint, nm.M(10.0f) + ((int) (textPaint.measureText((CharSequence) str, 0, str.length()) + 1.0f)), alignment, 1.0f, 0.0f, false);
                this.e = 0;
                this.h = nm.M(4.0f);
                this.i = nm.M(12.0f);
                this.e = (int) du2.i(this.h, 2.0f, nm.M(4.0f) + this.c.getHeight() + nm.M(2.0f) + this.b.getHeight() + nm.M(4.0f), this.e);
                this.d = od2Var.getExtraTextX() + nm.M(20.0f) + nm.M(12.0f) + Math.max(this.b.getWidth(), this.c.getWidth());
                return;
            }
        }
        this.h = nm.M(4.0f);
        this.i = nm.M(12.0f);
        this.e = 0;
        this.d = 0;
    }
}
