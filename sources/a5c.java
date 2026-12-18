// default package

import android.graphics.Typeface;
import android.text.TextPaint;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class a5c {
    public int a;
    public int b;
    public int c;
    public TLRPC.MessageEntity d;
    public boolean e;

    public a5c(a5c a5cVar) {
        this.a = a5cVar.a;
        this.b = a5cVar.b;
        this.c = a5cVar.c;
        this.d = a5cVar.d;
        this.e = a5cVar.e;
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
            textPaint.bgColor = j6c.v0(null, j6c.L9, false);
        }
        int i2 = this.a;
        if ((i2 & TLObject.FLAG_13) != 0) {
            textPaint.setColor(j6c.v0(null, j6c.k7, false));
        } else if ((i2 & TLObject.FLAG_12) != 0) {
            textPaint.setColor(j6c.v0(null, j6c.xi, false));
        }
    }

    public final Typeface b() {
        boolean z = this.e;
        int i = this.a;
        if (z) {
            return (i & 2) != 0 ? cm.q1("fonts/mw_bolditalic.ttf") : cm.q1("fonts/mw_bold.ttf");
        }
        if ((i & 4) != 0 || (i & 2048) != 0) {
            return Typeface.MONOSPACE;
        }
        int i2 = i & 1;
        int i3 = i & 2;
        if (i2 != 0) {
            return i3 != 0 ? cm.q1("fonts/rmediumitalic.ttf") : cm.o();
        }
        if (i3 != 0) {
            return cm.q1("fonts/ritalic.ttf");
        }
        return null;
    }

    public final void c(a5c a5cVar) {
        TLRPC.MessageEntity messageEntity;
        this.a |= a5cVar.a;
        if (this.d != null || (messageEntity = a5cVar.d) == null) {
            return;
        }
        this.d = messageEntity;
    }
}
