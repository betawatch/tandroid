// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.TextPaint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m73 extends View implements kvb {
    public final TextPaint a;
    public final TextPaint b;
    public final String c;
    public final String d;
    public final Rect e;

    public m73(Context context, String str, String str2) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.b = textPaint2;
        this.e = new Rect();
        this.c = str;
        this.d = str2;
        textPaint.setTextSize(ul.M(24.0f));
        textPaint2.setTextSize(ul.M(14.0f));
        textPaint.setColor(svb.x0(null, svb.G6, false));
        textPaint2.setColor(svb.x0(null, svb.H6, false));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        TextPaint textPaint = this.b;
        String str = this.d;
        float measureText = textPaint.measureText(str);
        TextPaint textPaint2 = this.a;
        String str2 = this.c;
        float measureText2 = textPaint2.measureText(str2);
        int length = str2.length();
        Rect rect = this.e;
        textPaint2.getTextBounds(str2, 0, length, rect);
        textPaint.getTextBounds(str, 0, str.length(), rect);
        canvas.drawText(str2, (getWidth() * 0.25f) - (measureText2 / 2.0f), (getHeight() / 2.0f) + (rect.height() / 2.0f), textPaint2);
        canvas.drawText(str, (getWidth() * 0.7f) - (measureText / 2.0f), (getHeight() / 2.0f) + (rect.height() / 2.0f), textPaint);
    }

    @Override // kvb
    public final void updateColors() {
        this.a.setColor(svb.x0(null, svb.G6, false));
        this.b.setColor(svb.x0(null, svb.H6, false));
        invalidate();
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
