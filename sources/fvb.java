// default package

import android.graphics.Typeface;
import android.text.TextPaint;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fvb {
    public int a;
    public int b;
    public int c;
    public TLRPC.MessageEntity d;
    public boolean e;

    public fvb(fvb fvbVar) {
        this.a = fvbVar.a;
        this.b = fvbVar.b;
        this.c = fvbVar.c;
        this.d = fvbVar.d;
        this.e = fvbVar.e;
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
            textPaint.bgColor = nwb.x0(null, nwb.R9, false);
        }
        int i2 = this.a;
        if ((i2 & TLObject.FLAG_13) != 0) {
            textPaint.setColor(nwb.x0(null, nwb.q7, false));
        } else if ((i2 & TLObject.FLAG_12) != 0) {
            textPaint.setColor(nwb.x0(null, nwb.Di, false));
        }
    }

    public final Typeface b() {
        boolean z = this.e;
        int i = this.a;
        if (z) {
            return (i & 2) != 0 ? bm.q1("fonts/mw_bolditalic.ttf") : bm.q1("fonts/mw_bold.ttf");
        }
        if ((i & 4) != 0 || (i & 2048) != 0) {
            return Typeface.MONOSPACE;
        }
        int i2 = i & 1;
        int i3 = i & 2;
        if (i2 != 0) {
            return i3 != 0 ? bm.q1("fonts/rmediumitalic.ttf") : bm.o();
        }
        if (i3 != 0) {
            return bm.q1("fonts/ritalic.ttf");
        }
        return null;
    }

    public final void c(fvb fvbVar) {
        TLRPC.MessageEntity messageEntity;
        this.a |= fvbVar.a;
        if (this.d != null || (messageEntity = fvbVar.d) == null) {
            return;
        }
        this.d = messageEntity;
    }
}
