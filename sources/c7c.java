// default package

import android.graphics.Typeface;
import android.text.TextPaint;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class c7c {
    public int a;
    public int b;
    public int c;
    public TLRPC.MessageEntity d;
    public boolean e;

    public c7c(c7c c7cVar) {
        this.a = c7cVar.a;
        this.b = c7cVar.b;
        this.c = c7cVar.c;
        this.d = c7cVar.d;
        this.e = c7cVar.e;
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
            textPaint.bgColor = l8c.v0(null, l8c.L9, false);
        }
        int i2 = this.a;
        if ((i2 & TLObject.FLAG_13) != 0) {
            textPaint.setColor(l8c.v0(null, l8c.k7, false));
        } else if ((i2 & TLObject.FLAG_12) != 0) {
            textPaint.setColor(l8c.v0(null, l8c.xi, false));
        }
    }

    public final Typeface b() {
        boolean z = this.e;
        int i = this.a;
        if (z) {
            return (i & 2) != 0 ? cn.r1("fonts/mw_bolditalic.ttf") : cn.r1("fonts/mw_bold.ttf");
        }
        if ((i & 4) != 0 || (i & 2048) != 0) {
            return Typeface.MONOSPACE;
        }
        int i2 = i & 1;
        int i3 = i & 2;
        if (i2 != 0) {
            return i3 != 0 ? cn.r1("fonts/rmediumitalic.ttf") : cn.o();
        }
        if (i3 != 0) {
            return cn.r1("fonts/ritalic.ttf");
        }
        return null;
    }

    public final void c(c7c c7cVar) {
        TLRPC.MessageEntity messageEntity;
        this.a |= c7cVar.a;
        if (this.d != null || (messageEntity = c7cVar.d) == null) {
            return;
        }
        this.d = messageEntity;
    }
}
