// default package

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m94 {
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
    public final void a(qd2 qd2Var) {
        TLRPC.Message message;
        String str;
        SpannableStringBuilder e = meb.e(new Object[0], 2131750832, false);
        k97 messageObject = qd2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaStory) {
                TLRPC.User X1 = qh7.s1(qd2Var.c6).X1(Long.valueOf(((TLRPC.TL_messageMediaStory) messageMedia).user_id));
                String str2 = X1 == null ? "DELETED" : X1.first_name;
                int Q0 = (int) ((ul.Q1() ? ul.Q0() : qd2Var.getParentWidth()) * 0.4f);
                int ceil = (int) Math.ceil(svb.X2.measureText(fg6.M0(2131750462, null).concat(" ")));
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = (String) TextUtils.ellipsize(str2.replace('\n', ' '), svb.Y2, Q0 - ceil, TextUtils.TruncateAt.END);
                String M0 = fg6.M0(2131750458, null);
                int indexOf = M0.indexOf("%1$s");
                String format = String.format(M0, str3);
                if (indexOf >= 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                    spannableStringBuilder.setSpan(new vfc(ul.o()), indexOf, str3.length() + indexOf, 33);
                    str = spannableStringBuilder;
                } else {
                    str = format;
                }
                TextPaint textPaint = svb.Z2;
                int M = ul.M(10.0f) + ((int) (textPaint.measureText(e, 0, e.length()) + 1.0f));
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                this.b = new StaticLayout(e, textPaint, M, alignment, 1.0f, 0.0f, false);
                this.c = new StaticLayout(str, textPaint, ul.M(10.0f) + ((int) (textPaint.measureText((CharSequence) str, 0, str.length()) + 1.0f)), alignment, 1.0f, 0.0f, false);
                this.e = 0;
                this.h = ul.M(4.0f);
                this.i = ul.M(12.0f);
                this.e = (int) gu2.g(this.h, 2.0f, ul.M(4.0f) + this.c.getHeight() + ul.M(2.0f) + this.b.getHeight() + ul.M(4.0f), this.e);
                this.d = qd2Var.getExtraTextX() + ul.M(20.0f) + ul.M(12.0f) + Math.max(this.b.getWidth(), this.c.getWidth());
                return;
            }
        }
        this.h = ul.M(4.0f);
        this.i = ul.M(12.0f);
        this.e = 0;
        this.d = 0;
    }
}
