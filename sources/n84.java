// default package

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class n84 {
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
    public final void a(yc2 yc2Var) {
        TLRPC.Message message;
        String str;
        SpannableStringBuilder e = vbb.e(new Object[0], 2131750831, false);
        z77 messageObject = yc2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaStory) {
                TLRPC.User X1 = fg7.s1(yc2Var.a6).X1(Long.valueOf(((TLRPC.TL_messageMediaStory) messageMedia).user_id));
                String str2 = X1 == null ? "DELETED" : X1.first_name;
                int Q0 = (int) ((gl.P1() ? gl.Q0() : yc2Var.getParentWidth()) * 0.4f);
                int ceil = (int) Math.ceil(etb.X2.measureText(ue6.M0(2131750461, null).concat(" ")));
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = (String) TextUtils.ellipsize(str2.replace('\n', ' '), etb.Y2, Q0 - ceil, TextUtils.TruncateAt.END);
                String M0 = ue6.M0(2131750457, null);
                int indexOf = M0.indexOf("%1$s");
                String format = String.format(M0, str3);
                if (indexOf >= 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                    spannableStringBuilder.setSpan(new edc(gl.o()), indexOf, str3.length() + indexOf, 33);
                    str = spannableStringBuilder;
                } else {
                    str = format;
                }
                TextPaint textPaint = etb.Z2;
                int M = gl.M(10.0f) + ((int) (textPaint.measureText(e, 0, e.length()) + 1.0f));
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                this.b = new StaticLayout(e, textPaint, M, alignment, 1.0f, 0.0f, false);
                this.c = new StaticLayout(str, textPaint, gl.M(10.0f) + ((int) (textPaint.measureText((CharSequence) str, 0, str.length()) + 1.0f)), alignment, 1.0f, 0.0f, false);
                this.e = 0;
                this.h = gl.M(4.0f);
                this.i = gl.M(12.0f);
                this.e = (int) et2.i(this.h, 2.0f, gl.M(4.0f) + this.c.getHeight() + gl.M(2.0f) + this.b.getHeight() + gl.M(4.0f), this.e);
                this.d = yc2Var.getExtraTextX() + gl.M(20.0f) + gl.M(12.0f) + Math.max(this.b.getWidth(), this.c.getWidth());
                return;
            }
        }
        this.h = gl.M(4.0f);
        this.i = gl.M(12.0f);
        this.e = 0;
        this.d = 0;
    }
}
