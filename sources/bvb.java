// default package

import android.graphics.Typeface;
import android.text.TextPaint;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bvb {
    public int a;
    public int b;
    public int c;
    public TLRPC.MessageEntity d;
    public boolean e;

    public bvb(bvb bvbVar) {
        this.a = bvbVar.a;
        this.b = bvbVar.b;
        this.c = bvbVar.c;
        this.d = bvbVar.d;
        this.e = bvbVar.e;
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
            textPaint.bgColor = jwb.x0(null, jwb.R9, false);
        }
        int i2 = this.a;
        if ((i2 & TLObject.FLAG_13) != 0) {
            textPaint.setColor(jwb.x0(null, jwb.q7, false));
        } else if ((i2 & TLObject.FLAG_12) != 0) {
            textPaint.setColor(jwb.x0(null, jwb.Di, false));
        }
    }

    public final Typeface b() {
        boolean z = this.e;
        int i = this.a;
        if (z) {
            return (i & 2) != 0 ? am.q1("fonts/mw_bolditalic.ttf") : am.q1("fonts/mw_bold.ttf");
        }
        if ((i & 4) != 0 || (i & 2048) != 0) {
            return Typeface.MONOSPACE;
        }
        int i2 = i & 1;
        int i3 = i & 2;
        if (i2 != 0) {
            return i3 != 0 ? am.q1("fonts/rmediumitalic.ttf") : am.o();
        }
        if (i3 != 0) {
            return am.q1("fonts/ritalic.ttf");
        }
        return null;
    }

    public final void c(bvb bvbVar) {
        TLRPC.MessageEntity messageEntity;
        this.a |= bvbVar.a;
        if (this.d != null || (messageEntity = bvbVar.d) == null) {
            return;
        }
        this.d = messageEntity;
    }
}
