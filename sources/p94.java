// default package

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class p94 {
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
    public final void a(td2 td2Var) {
        TLRPC.Message message;
        String str;
        SpannableStringBuilder e = cfb.e(new Object[0], 2131750833, false);
        ca7 messageObject = td2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaStory) {
                TLRPC.User X1 = li7.s1(td2Var.c6).X1(Long.valueOf(((TLRPC.TL_messageMediaStory) messageMedia).user_id));
                String str2 = X1 == null ? "DELETED" : X1.first_name;
                int R0 = (int) ((am.R1() ? am.R0() : td2Var.getParentWidth()) * 0.4f);
                int ceil = (int) Math.ceil(jwb.X2.measureText(jh6.M0(2131750463, null).concat(" ")));
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = (String) TextUtils.ellipsize(str2.replace('\n', ' '), jwb.Y2, R0 - ceil, TextUtils.TruncateAt.END);
                String M0 = jh6.M0(2131750459, null);
                int indexOf = M0.indexOf("%1$s");
                String format = String.format(M0, str3);
                if (indexOf >= 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                    spannableStringBuilder.setSpan(new dgc(am.o()), indexOf, str3.length() + indexOf, 33);
                    str = spannableStringBuilder;
                } else {
                    str = format;
                }
                TextPaint textPaint = jwb.Z2;
                int M = am.M(10.0f) + ((int) (textPaint.measureText(e, 0, e.length()) + 1.0f));
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                this.b = new StaticLayout(e, textPaint, M, alignment, 1.0f, 0.0f, false);
                this.c = new StaticLayout(str, textPaint, am.M(10.0f) + ((int) (textPaint.measureText((CharSequence) str, 0, str.length()) + 1.0f)), alignment, 1.0f, 0.0f, false);
                this.e = 0;
                this.h = am.M(4.0f);
                this.i = am.M(12.0f);
                this.e = (int) ku2.g(this.h, 2.0f, am.M(4.0f) + this.c.getHeight() + am.M(2.0f) + this.b.getHeight() + am.M(4.0f), this.e);
                this.d = td2Var.getExtraTextX() + am.M(20.0f) + am.M(12.0f) + Math.max(this.b.getWidth(), this.c.getWidth());
                return;
            }
        }
        this.h = am.M(4.0f);
        this.i = am.M(12.0f);
        this.e = 0;
        this.d = 0;
    }
}
