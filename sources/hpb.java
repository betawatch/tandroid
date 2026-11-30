// default package

import android.graphics.Typeface;
import android.text.TextPaint;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class hpb {
    public int a;
    public int b;
    public int c;
    public TLRPC.MessageEntity d;
    public boolean e;

    public hpb(hpb hpbVar) {
        this.a = hpbVar.a;
        this.b = hpbVar.b;
        this.c = hpbVar.c;
        this.d = hpbVar.d;
        this.e = hpbVar.e;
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
            textPaint.bgColor = pqb.w0(null, pqb.R9, false);
        }
        int i2 = this.a;
        if ((i2 & TLObject.FLAG_13) != 0) {
            textPaint.setColor(pqb.w0(null, pqb.q7, false));
        } else if ((i2 & TLObject.FLAG_12) != 0) {
            textPaint.setColor(pqb.w0(null, pqb.Fi, false));
        }
    }

    public final Typeface b() {
        boolean z = this.e;
        int i = this.a;
        if (z) {
            return (i & 2) != 0 ? gl.o1("fonts/mw_bolditalic.ttf") : gl.o1("fonts/mw_bold.ttf");
        }
        if ((i & 4) != 0 || (i & 2048) != 0) {
            return Typeface.MONOSPACE;
        }
        int i2 = i & 1;
        int i3 = i & 2;
        if (i2 != 0) {
            return i3 != 0 ? gl.o1("fonts/rmediumitalic.ttf") : gl.o();
        }
        if (i3 != 0) {
            return gl.o1("fonts/ritalic.ttf");
        }
        return null;
    }

    public final void c(hpb hpbVar) {
        TLRPC.MessageEntity messageEntity;
        this.a |= hpbVar.a;
        if (this.d != null || (messageEntity = hpbVar.d) == null) {
            return;
        }
        this.d = messageEntity;
    }
}
