// default package

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class da4 {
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
    public final void a(yd2 yd2Var) {
        TLRPC.Message message;
        String str;
        SpannableStringBuilder e = ogb.e(new Object[0], 2131750833, false);
        xa7 messageObject = yd2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaStory) {
                TLRPC.User X1 = ij7.s1(yd2Var.d6).X1(Long.valueOf(((TLRPC.TL_messageMediaStory) messageMedia).user_id));
                String str2 = X1 == null ? "DELETED" : X1.first_name;
                int R0 = (int) ((bm.R1() ? bm.R0() : yd2Var.getParentWidth()) * 0.4f);
                int ceil = (int) Math.ceil(vxb.R2.measureText(fi6.M0(2131750459, null).concat(" ")));
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = (String) TextUtils.ellipsize(str2.replace('\n', ' '), vxb.S2, R0 - ceil, TextUtils.TruncateAt.END);
                String M0 = fi6.M0(2131750455, null);
                int indexOf = M0.indexOf("%1$s");
                String format = String.format(M0, str3);
                if (indexOf >= 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                    spannableStringBuilder.setSpan(new whc(bm.o()), indexOf, str3.length() + indexOf, 33);
                    str = spannableStringBuilder;
                } else {
                    str = format;
                }
                TextPaint textPaint = vxb.T2;
                int M = bm.M(10.0f) + ((int) (textPaint.measureText(e, 0, e.length()) + 1.0f));
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                this.b = new StaticLayout(e, textPaint, M, alignment, 1.0f, 0.0f, false);
                this.c = new StaticLayout(str, textPaint, bm.M(10.0f) + ((int) (textPaint.measureText((CharSequence) str, 0, str.length()) + 1.0f)), alignment, 1.0f, 0.0f, false);
                this.e = 0;
                this.h = bm.M(4.0f);
                this.i = bm.M(12.0f);
                this.e = (int) zu2.f(this.h, 2.0f, bm.M(4.0f) + this.c.getHeight() + bm.M(2.0f) + this.b.getHeight() + bm.M(4.0f), this.e);
                this.d = yd2Var.getExtraTextX() + bm.M(20.0f) + bm.M(12.0f) + Math.max(this.b.getWidth(), this.c.getWidth());
                return;
            }
        }
        this.h = bm.M(4.0f);
        this.i = bm.M(12.0f);
        this.e = 0;
        this.d = 0;
    }
}
