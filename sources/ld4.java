// default package

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ld4 {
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
    public final void a(bf2 bf2Var) {
        TLRPC.Message message;
        String str;
        SpannableStringBuilder e = mob.e(new Object[0], 2131750833, false);
        ug7 messageObject = bf2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaStory) {
                TLRPC.User X1 = ep7.s1(bf2Var.g6).X1(Long.valueOf(((TLRPC.TL_messageMediaStory) messageMedia).user_id));
                String str2 = X1 == null ? "DELETED" : X1.first_name;
                int R0 = (int) ((cm.R1() ? cm.R0() : bf2Var.getParentWidth()) * 0.4f);
                int ceil = (int) Math.ceil(j6c.R2.measureText(on6.M0(2131750435, null).concat(" ")));
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = (String) TextUtils.ellipsize(str2.replace('\n', ' '), j6c.S2, R0 - ceil, TextUtils.TruncateAt.END);
                String M0 = on6.M0(2131750431, null);
                int indexOf = M0.indexOf("%1$s");
                String format = String.format(M0, str3);
                if (indexOf >= 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                    spannableStringBuilder.setSpan(new wqc(cm.o()), indexOf, str3.length() + indexOf, 33);
                    str = spannableStringBuilder;
                } else {
                    str = format;
                }
                TextPaint textPaint = j6c.T2;
                int M = cm.M(10.0f) + ((int) (textPaint.measureText(e, 0, e.length()) + 1.0f));
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                this.b = new StaticLayout(e, textPaint, M, alignment, 1.0f, 0.0f, false);
                this.c = new StaticLayout(str, textPaint, cm.M(10.0f) + ((int) (textPaint.measureText((CharSequence) str, 0, str.length()) + 1.0f)), alignment, 1.0f, 0.0f, false);
                this.e = 0;
                this.h = cm.M(4.0f);
                this.i = cm.M(12.0f);
                this.e = (int) xv2.i(this.h, 2.0f, cm.M(4.0f) + this.c.getHeight() + cm.M(2.0f) + this.b.getHeight() + cm.M(4.0f), this.e);
                this.d = bf2Var.getExtraTextX() + cm.M(20.0f) + cm.M(12.0f) + Math.max(this.b.getWidth(), this.c.getWidth());
                return;
            }
        }
        this.h = cm.M(4.0f);
        this.i = cm.M(12.0f);
        this.e = 0;
        this.d = 0;
    }
}
