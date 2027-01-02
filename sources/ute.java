// default package

import android.graphics.Typeface;
import android.text.TextPaint;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ute {
    public int a;
    public int b;
    public int c;
    public wcc d;
    public boolean e;

    public ute(ute uteVar) {
        this.a = uteVar.a;
        this.b = uteVar.b;
        this.c = uteVar.c;
        this.d = uteVar.d;
        this.e = uteVar.e;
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
            textPaint.bgColor = eve.v0(null, eve.L9, false);
        }
        int i2 = this.a;
        if ((i2 & TLObject.FLAG_13) != 0) {
            textPaint.setColor(eve.v0(null, eve.k7, false));
        } else if ((i2 & TLObject.FLAG_12) != 0) {
            textPaint.setColor(eve.v0(null, eve.xi, false));
        }
    }

    public final Typeface b() {
        boolean z = this.e;
        int i = this.a;
        if (z) {
            return (i & 2) != 0 ? pm.r1("fonts/mw_bolditalic.ttf") : pm.r1("fonts/mw_bold.ttf");
        }
        if ((i & 4) != 0 || (i & 2048) != 0) {
            return Typeface.MONOSPACE;
        }
        int i2 = i & 1;
        int i3 = i & 2;
        if (i2 != 0) {
            return i3 != 0 ? pm.r1("fonts/rmediumitalic.ttf") : pm.o();
        }
        if (i3 != 0) {
            return pm.r1("fonts/ritalic.ttf");
        }
        return null;
    }

    public final void c(ute uteVar) {
        wcc wccVar;
        this.a |= uteVar.a;
        if (this.d != null || (wccVar = uteVar.d) == null) {
            return;
        }
        this.d = wccVar;
    }
}
