// default package

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class lr4 extends FrameLayout implements h0c {
    public final boolean a;
    public final CharSequence b;
    public final kr4 c;
    public final an d;
    public final an e;
    public final /* synthetic */ mr4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lr4(mr4 mr4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        this.f = mr4Var;
        this.a = z;
        String M0 = wi6.M0(2131750602, null);
        String M02 = wi6.M0(2131750601, null);
        CharSequence spannableStringBuilder = charSequence == null ? "" : new SpannableStringBuilder(charSequence);
        kr4 kr4Var = new kr4(context);
        TextPaint textPaint = new TextPaint(1);
        kr4Var.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        kr4Var.b = textPaint2;
        Paint paint = new Paint(1);
        kr4Var.c = paint;
        kr4Var.d = new Path();
        float[] fArr = new float[8];
        kr4Var.e = fArr;
        Paint paint2 = new Paint(1);
        kr4Var.w = paint2;
        Paint paint3 = new Paint(1);
        kr4Var.x = paint3;
        kr4Var.y = new Matrix();
        kr4Var.E = new Matrix();
        int i = p0c.ni;
        textPaint.setColor(p0c.p1(0.8f, p0c.v0(null, i, false)));
        nu9.p(textPaint, bm.M(15.33f));
        int i2 = p0c.i6;
        textPaint2.setColor(p0c.v0(null, i2, false));
        nu9.p(textPaint2, bm.M(17.0f));
        paint.setColor(p0c.v0(null, p0c.Ci, false));
        io ioVar = new io(false, true, true);
        kr4Var.F = ioVar;
        ioVar.n(0.3f, 250L, a73.h);
        ioVar.setCallback(kr4Var);
        ioVar.w(bm.M(11.66f));
        ioVar.u(p0c.v0(null, p0c.X5, false));
        ioVar.x(bm.o());
        ioVar.b = 1;
        int p1 = p0c.p1(0.8f, p0c.v0(null, i, false));
        int v0 = p0c.v0(null, i2, false);
        dxb dxbVar = new dxb(kr4.a(M0), 15.33f, bm.o());
        dxbVar.q(kr4Var);
        dxbVar.a.setColor(p1);
        kr4Var.f = dxbVar;
        CharSequence a = kr4.a(spannableStringBuilder);
        dxb dxbVar2 = new dxb(a, 15.33f, bm.o());
        dxbVar2.q(kr4Var);
        TextPaint textPaint3 = dxbVar2.a;
        textPaint3.setColor(v0);
        kr4Var.h = dxbVar2;
        dxbVar2.p(fc7.M5(sy3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        dxbVar2.n(z2 ? 26 : 0);
        dxb dxbVar3 = new dxb(kr4.a(M02), 15.33f, bm.o());
        dxbVar3.q(kr4Var);
        dxbVar3.a.setColor(p1);
        kr4Var.n = dxbVar3;
        float M = bm.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = bm.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, bm.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        kr4Var.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, bm.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        kr4Var.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = kr4Var;
        addView(kr4Var, o6f.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        an anVar = new an(context);
        this.d = anVar;
        int i3 = p0c.A6;
        r1c.X(anVar, i3, null);
        anVar.setTextSize(1, 20.0f);
        anVar.setTypeface(bm.o());
        anVar.setGravity(17);
        anVar.setLineSpacing(bm.M(-1.0f), 1.0f);
        CharSequence n = sy3.n(new SpannableStringBuilder(charSequence), anVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = fc7.N5(n, arrayList, anVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        anVar.setText(mr4Var.F0());
        anVar.setCacheType(z2 ? 26 : 0);
        anVar.setEmojiColor(p0c.u0(p0c.xi, mr4Var.H0));
        addView(anVar, o6f.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        an anVar2 = new an(context);
        this.e = anVar2;
        r1c.X(anVar2, i3, null);
        anVar2.setTextSize(1, 14.0f);
        anVar2.setLines(2);
        anVar2.setGravity(17);
        anVar2.setLineSpacing(0.0f, 1.15f);
        addView(anVar2, o6f.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        mr4 mr4Var = this.f;
        ArrayList arrayList = mr4Var.X1;
        boolean z = mr4Var.S1;
        CharSequence charSequence = this.b;
        an anVar = this.e;
        if (z) {
            anVar.setText(bm.V2(wi6.V(null, null, 2131750588, charSequence)));
            return;
        }
        if (!this.a) {
            if (arrayList == null || arrayList.isEmpty()) {
                anVar.setText(bm.V2(wi6.V(null, null, 2131750592, charSequence)));
                return;
            } else {
                anVar.setText(bm.V2(wi6.V(null, null, 2131750593, charSequence)));
                return;
            }
        }
        int size = arrayList != null ? arrayList.size() : 0;
        kr4 kr4Var = this.c;
        kr4Var.F.t(size > 0 ? nu9.k(size, "+") : "", false, true);
        kr4Var.invalidate();
        if (arrayList == null || arrayList.isEmpty()) {
            anVar.setText(bm.V2(wi6.V(null, null, 2131750592, charSequence)));
        } else {
            anVar.setText(bm.V2(wi6.F("FolderLinkSubtitleChats", arrayList != null ? arrayList.size() : 0, charSequence)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(172.0f), TLObject.FLAG_30));
    }

    @Override // h0c
    public final void updateColors() {
        try {
            an anVar = this.d;
            if (anVar != null) {
                int i = p0c.xi;
                mr4 mr4Var = this.f;
                int i2 = mr4.w2;
                anVar.setEmojiColor(p0c.u0(i, mr4Var.H0));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
