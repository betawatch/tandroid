// default package

import android.graphics.Typeface;
import android.text.TextPaint;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class psb {
    public int a;
    public int b;
    public int c;
    public TLRPC.MessageEntity d;
    public boolean e;

    public psb(psb psbVar) {
        this.a = psbVar.a;
        this.b = psbVar.b;
        this.c = psbVar.c;
        this.d = psbVar.d;
        this.e = psbVar.e;
    }

    public final void a(TextPaint textPaint) {
        Typeface b = b();
        if (b != null) {
            textPaint.setTypeface(b);
        }
        if ((this.a & 16) != 0) {
            textPaint.setFlags(textPaint.getFlags() | 8);
        } else {
            textPaint.setFlags(textPaint.getFlags() & (-9));
        }
        int i = this.a;
        if ((i & 8) == 0 && (i & TLObject.FLAG_13) == 0) {
            textPaint.setFlags(textPaint.getFlags() & (-17));
        } else {
            textPaint.setFlags(textPaint.getFlags() | 16);
        }
        if ((this.a & 512) != 0) {
            textPaint.bgColor = wtb.w0(null, wtb.R9, false);
        }
        int i2 = this.a;
        if ((i2 & TLObject.FLAG_13) != 0) {
            textPaint.setColor(wtb.w0(null, wtb.q7, false));
        } else if ((i2 & TLObject.FLAG_12) != 0) {
            textPaint.setColor(wtb.w0(null, wtb.Fi, false));
        }
    }

    public final Typeface b() {
        boolean z = this.e;
        int i = this.a;
        if (z) {
            return (i & 2) != 0 ? pl.p1("fonts/mw_bolditalic.ttf") : pl.p1("fonts/mw_bold.ttf");
        }
        if ((i & 4) != 0 || (i & 2048) != 0) {
            return Typeface.MONOSPACE;
        }
        int i2 = i & 1;
        int i3 = i & 2;
        if (i2 != 0) {
            return i3 != 0 ? pl.p1("fonts/rmediumitalic.ttf") : pl.o();
        }
        if (i3 != 0) {
            return pl.p1("fonts/ritalic.ttf");
        }
        return null;
    }

    public final void c(psb psbVar) {
        TLRPC.MessageEntity messageEntity;
        this.a |= psbVar.a;
        if (this.d != null || (messageEntity = psbVar.d) == null) {
            return;
        }
        this.d = messageEntity;
    }
}
