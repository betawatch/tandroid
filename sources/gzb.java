// default package

import android.graphics.Typeface;
import android.text.TextPaint;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class gzb {
    public int a;
    public int b;
    public int c;
    public TLRPC.MessageEntity d;
    public boolean e;

    public gzb(gzb gzbVar) {
        this.a = gzbVar.a;
        this.b = gzbVar.b;
        this.c = gzbVar.c;
        this.d = gzbVar.d;
        this.e = gzbVar.e;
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
            textPaint.bgColor = p0c.v0(null, p0c.L9, false);
        }
        int i2 = this.a;
        if ((i2 & TLObject.FLAG_13) != 0) {
            textPaint.setColor(p0c.v0(null, p0c.k7, false));
        } else if ((i2 & TLObject.FLAG_12) != 0) {
            textPaint.setColor(p0c.v0(null, p0c.xi, false));
        }
    }

    public final Typeface b() {
        boolean z = this.e;
        int i = this.a;
        if (z) {
            return (i & 2) != 0 ? bm.r1("fonts/mw_bolditalic.ttf") : bm.r1("fonts/mw_bold.ttf");
        }
        if ((i & 4) != 0 || (i & 2048) != 0) {
            return Typeface.MONOSPACE;
        }
        int i2 = i & 1;
        int i3 = i & 2;
        if (i2 != 0) {
            return i3 != 0 ? bm.r1("fonts/rmediumitalic.ttf") : bm.o();
        }
        if (i3 != 0) {
            return bm.r1("fonts/ritalic.ttf");
        }
        return null;
    }

    public final void c(gzb gzbVar) {
        TLRPC.MessageEntity messageEntity;
        this.a |= gzbVar.a;
        if (this.d != null || (messageEntity = gzbVar.d) == null) {
            return;
        }
        this.d = messageEntity;
    }
}
