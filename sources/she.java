// default package

import android.graphics.Typeface;
import android.text.TextPaint;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class she {
    public int a;
    public int b;
    public int c;
    public TLRPC.MessageEntity d;
    public boolean e;

    public she(she sheVar) {
        this.a = sheVar.a;
        this.b = sheVar.b;
        this.c = sheVar.c;
        this.d = sheVar.d;
        this.e = sheVar.e;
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
            textPaint.bgColor = aje.v0(null, aje.L9, false);
        }
        int i2 = this.a;
        if ((i2 & TLObject.FLAG_13) != 0) {
            textPaint.setColor(aje.v0(null, aje.k7, false));
        } else if ((i2 & TLObject.FLAG_12) != 0) {
            textPaint.setColor(aje.v0(null, aje.xi, false));
        }
    }

    public final Typeface b() {
        boolean z = this.e;
        int i = this.a;
        if (z) {
            return (i & 2) != 0 ? nm.r1("fonts/mw_bolditalic.ttf") : nm.r1("fonts/mw_bold.ttf");
        }
        if ((i & 4) != 0 || (i & 2048) != 0) {
            return Typeface.MONOSPACE;
        }
        int i2 = i & 1;
        int i3 = i & 2;
        if (i2 != 0) {
            return i3 != 0 ? nm.r1("fonts/rmediumitalic.ttf") : nm.o();
        }
        if (i3 != 0) {
            return nm.r1("fonts/ritalic.ttf");
        }
        return null;
    }

    public final void c(she sheVar) {
        TLRPC.MessageEntity messageEntity;
        this.a |= sheVar.a;
        if (this.d != null || (messageEntity = sheVar.d) == null) {
            return;
        }
        this.d = messageEntity;
    }
}
