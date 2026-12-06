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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class sq4 extends FrameLayout implements kvb {
    public final boolean a;
    public final CharSequence b;
    public final rq4 c;
    public final tm d;
    public final tm e;
    public final /* synthetic */ tq4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sq4(tq4 tq4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        this.f = tq4Var;
        this.a = z;
        String M0 = fg6.M0(2131750604, null);
        String M02 = fg6.M0(2131750603, null);
        CharSequence spannableStringBuilder = charSequence == null ? "" : new SpannableStringBuilder(charSequence);
        rq4 rq4Var = new rq4(context);
        TextPaint textPaint = new TextPaint(1);
        rq4Var.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        rq4Var.b = textPaint2;
        Paint paint = new Paint(1);
        rq4Var.c = paint;
        rq4Var.d = new Path();
        float[] fArr = new float[8];
        rq4Var.e = fArr;
        Paint paint2 = new Paint(1);
        rq4Var.w = paint2;
        Paint paint3 = new Paint(1);
        rq4Var.x = paint3;
        rq4Var.y = new Matrix();
        rq4Var.E = new Matrix();
        int i = svb.ti;
        textPaint.setColor(svb.r1(0.8f, svb.x0(null, i, false)));
        to9.p(textPaint, ul.M(15.33f));
        int i2 = svb.o6;
        textPaint2.setColor(svb.x0(null, i2, false));
        to9.p(textPaint2, ul.M(17.0f));
        paint.setColor(svb.x0(null, svb.Ii, false));
        zn znVar = new zn(false, true, true);
        rq4Var.F = znVar;
        znVar.n(0.3f, 250L, n63.h);
        znVar.setCallback(rq4Var);
        znVar.w(ul.M(11.66f));
        znVar.u(svb.x0(null, svb.d6, false));
        znVar.x(ul.o());
        znVar.b = 1;
        int r1 = svb.r1(0.8f, svb.x0(null, i, false));
        int x0 = svb.x0(null, i2, false);
        hsb hsbVar = new hsb(rq4.a(M0), 15.33f, ul.o());
        hsbVar.q(rq4Var);
        hsbVar.a.setColor(r1);
        rq4Var.f = hsbVar;
        CharSequence a = rq4.a(spannableStringBuilder);
        hsb hsbVar2 = new hsb(a, 15.33f, ul.o());
        hsbVar2.q(rq4Var);
        TextPaint textPaint3 = hsbVar2.a;
        textPaint3.setColor(x0);
        rq4Var.h = hsbVar2;
        hsbVar2.p(k97.C5(yx3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        hsbVar2.n(z2 ? 26 : 0);
        hsb hsbVar3 = new hsb(rq4.a(M02), 15.33f, ul.o());
        hsbVar3.q(rq4Var);
        hsbVar3.a.setColor(r1);
        rq4Var.n = hsbVar3;
        float M = ul.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = ul.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, ul.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        rq4Var.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, ul.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        rq4Var.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = rq4Var;
        addView(rq4Var, n0f.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        tm tmVar = new tm(context);
        this.d = tmVar;
        int i3 = svb.G6;
        qwb.X(tmVar, i3, null);
        tmVar.setTextSize(1, 20.0f);
        tmVar.setTypeface(ul.o());
        tmVar.setGravity(17);
        tmVar.setLineSpacing(ul.M(-1.0f), 1.0f);
        CharSequence n = yx3.n(new SpannableStringBuilder(charSequence), tmVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = k97.D5(n, arrayList, tmVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        tmVar.setText(tq4Var.E0());
        tmVar.setCacheType(z2 ? 26 : 0);
        tmVar.setEmojiColor(svb.w0(svb.Di, tq4Var.H0));
        addView(tmVar, n0f.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        tm tmVar2 = new tm(context);
        this.e = tmVar2;
        qwb.X(tmVar2, i3, null);
        tmVar2.setTextSize(1, 14.0f);
        tmVar2.setLines(2);
        tmVar2.setGravity(17);
        tmVar2.setLineSpacing(0.0f, 1.15f);
        addView(tmVar2, n0f.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        tq4 tq4Var = this.f;
        ArrayList arrayList = tq4Var.X1;
        boolean z = tq4Var.S1;
        CharSequence charSequence = this.b;
        tm tmVar = this.e;
        if (z) {
            tmVar.setText(ul.T2(fg6.V(null, null, 2131750590, charSequence)));
            return;
        }
        if (!this.a) {
            if (arrayList == null || arrayList.isEmpty()) {
                tmVar.setText(ul.T2(fg6.V(null, null, 2131750594, charSequence)));
                return;
            } else {
                tmVar.setText(ul.T2(fg6.V(null, null, 2131750595, charSequence)));
                return;
            }
        }
        int size = arrayList != null ? arrayList.size() : 0;
        rq4 rq4Var = this.c;
        rq4Var.F.t(size > 0 ? to9.k(size, "+") : "", false, true);
        rq4Var.invalidate();
        if (arrayList == null || arrayList.isEmpty()) {
            tmVar.setText(ul.T2(fg6.V(null, null, 2131750594, charSequence)));
        } else {
            tmVar.setText(ul.T2(fg6.F("FolderLinkSubtitleChats", arrayList != null ? arrayList.size() : 0, charSequence)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(172.0f), TLObject.FLAG_30));
    }

    @Override // kvb
    public final void updateColors() {
        try {
            tm tmVar = this.d;
            if (tmVar != null) {
                int i = svb.Di;
                tq4 tq4Var = this.f;
                int i2 = tq4.w2;
                tmVar.setEmojiColor(svb.w0(i, tq4Var.H0));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
