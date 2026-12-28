// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class np9 implements rt9, bo9 {
    public final /* synthetic */ mq9 a;

    public /* synthetic */ np9(mq9 mq9Var) {
        this.a = mq9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(do9 do9Var, ar9 ar9Var, boolean z) {
        int spanEnd;
        int i;
        char c;
        Editable text;
        mq9 mq9Var = this.a;
        kq9 kq9Var = mq9Var.s3;
        Editable text2 = do9Var.getText();
        if (text2 == null) {
            i = -1;
            spanEnd = -1;
        } else {
            int spanStart = text2.getSpanStart(ar9Var);
            spanEnd = text2.getSpanEnd(ar9Var);
            i = spanStart;
        }
        if (i < 0 || spanEnd <= i) {
            return;
        }
        if (z) {
            mq9Var.t3(false);
            kq9Var.U(new lq9(mq9Var, do9Var, i, spanEnd, ar9Var), do9Var);
            return;
        }
        TL_iv.textButton textbutton = ar9Var.a;
        if (textbutton != null) {
            bp9 bp9Var = mq9Var.U3;
            if (bp9Var != null) {
                bp9Var.d();
            }
            xlc xlcVar = textbutton.style;
            if (xlcVar != null) {
                if (xlcVar.bg_primary) {
                    c = 2;
                } else if (xlcVar.bg_danger) {
                    c = 3;
                } else if (xlcVar.bg_success) {
                    c = 0;
                }
                if (xlcVar == null) {
                    xlcVar = new xlc();
                }
                xlcVar.flags = 0;
                xlcVar.bg_primary = c != 1;
                xlcVar.bg_danger = c != 2;
                xlcVar.bg_success = c != 3;
                xlcVar.link = false;
                textbutton.style = xlcVar;
                text = do9Var.getText();
                if (text != null || text.getSpanStart(ar9Var) < 0) {
                }
                es9 es9Var = ar9Var.b;
                if (es9Var != null && ar9Var.c == do9Var) {
                    es9Var.h = null;
                    es9Var.a.a.h(do9Var);
                    ar9Var.c = null;
                }
                text.removeSpan(ar9Var);
                ar9 ar9Var2 = new ar9(textbutton);
                ar9Var2.a(mq9Var.q3, mq9Var.r3, do9Var);
                text.setSpan(ar9Var2, i, spanEnd, 33);
                lx3 lx3Var = do9Var.X1;
                if (lx3Var != null) {
                    lx3Var.l();
                }
                do9Var.z2 = true;
                do9Var.invalidate();
                do9Var.requestLayout();
                do9Var.f();
                kq9Var.onContentChanged();
                return;
            }
            c = 1;
            if (xlcVar == null) {
            }
            xlcVar.flags = 0;
            xlcVar.bg_primary = c != 1;
            xlcVar.bg_danger = c != 2;
            xlcVar.bg_success = c != 3;
            xlcVar.link = false;
            textbutton.style = xlcVar;
            text = do9Var.getText();
            if (text != null) {
            }
        }
    }
}
