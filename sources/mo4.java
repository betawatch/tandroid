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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mo4 extends FrameLayout implements hqb {
    public final boolean a;
    public final CharSequence b;
    public final lo4 c;
    public final fm d;
    public final fm e;
    public final /* synthetic */ no4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo4(no4 no4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        this.f = no4Var;
        this.a = z;
        String M0 = sc6.M0(2131750603, null);
        String M02 = sc6.M0(2131750602, null);
        CharSequence spannableStringBuilder = charSequence == null ? "" : new SpannableStringBuilder(charSequence);
        lo4 lo4Var = new lo4(context);
        TextPaint textPaint = new TextPaint(1);
        lo4Var.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        lo4Var.b = textPaint2;
        Paint paint = new Paint(1);
        lo4Var.c = paint;
        lo4Var.d = new Path();
        float[] fArr = new float[8];
        lo4Var.e = fArr;
        Paint paint2 = new Paint(1);
        lo4Var.w = paint2;
        Paint paint3 = new Paint(1);
        lo4Var.x = paint3;
        lo4Var.y = new Matrix();
        lo4Var.E = new Matrix();
        int i = pqb.vi;
        textPaint.setColor(pqb.p1(0.8f, pqb.w0(null, i, false)));
        ck9.p(textPaint, gl.M(15.33f));
        int i2 = pqb.o6;
        textPaint2.setColor(pqb.w0(null, i2, false));
        ck9.p(textPaint2, gl.M(17.0f));
        paint.setColor(pqb.w0(null, pqb.Ki, false));
        gn gnVar = new gn(false, true, true);
        lo4Var.F = gnVar;
        gnVar.n(0.3f, 250L, t43.h);
        gnVar.setCallback(lo4Var);
        gnVar.w(gl.M(11.66f));
        gnVar.u(pqb.w0(null, pqb.d6, false));
        gnVar.x(gl.o());
        gnVar.b = 1;
        int p1 = pqb.p1(0.8f, pqb.w0(null, i, false));
        int w0 = pqb.w0(null, i2, false);
        enb enbVar = new enb(lo4.a(M0), 15.33f, gl.o());
        enbVar.q(lo4Var);
        enbVar.a.setColor(p1);
        lo4Var.f = enbVar;
        CharSequence a = lo4.a(spannableStringBuilder);
        enb enbVar2 = new enb(a, 15.33f, gl.o());
        enbVar2.q(lo4Var);
        TextPaint textPaint3 = enbVar2.a;
        textPaint3.setColor(w0);
        lo4Var.h = enbVar2;
        enbVar2.p(y57.A5(yv3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        enbVar2.n(z2 ? 26 : 0);
        enb enbVar3 = new enb(lo4.a(M02), 15.33f, gl.o());
        enbVar3.q(lo4Var);
        enbVar3.a.setColor(p1);
        lo4Var.n = enbVar3;
        float M = gl.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = gl.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, gl.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        lo4Var.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, gl.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        lo4Var.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = lo4Var;
        addView(lo4Var, que.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        fm fmVar = new fm(context);
        this.d = fmVar;
        int i3 = pqb.G6;
        nrb.X(fmVar, i3, null);
        fmVar.setTextSize(1, 20.0f);
        fmVar.setTypeface(gl.o());
        fmVar.setGravity(17);
        fmVar.setLineSpacing(gl.M(-1.0f), 1.0f);
        CharSequence n = yv3.n(new SpannableStringBuilder(charSequence), fmVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = y57.B5(n, arrayList, fmVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        fmVar.setText(no4Var.K0());
        fmVar.setCacheType(z2 ? 26 : 0);
        fmVar.setEmojiColor(pqb.v0(pqb.Fi, no4Var.J0));
        addView(fmVar, que.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        fm fmVar2 = new fm(context);
        this.e = fmVar2;
        nrb.X(fmVar2, i3, null);
        fmVar2.setTextSize(1, 14.0f);
        fmVar2.setLines(2);
        fmVar2.setGravity(17);
        fmVar2.setLineSpacing(0.0f, 1.15f);
        addView(fmVar2, que.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        no4 no4Var = this.f;
        ArrayList arrayList = no4Var.b2;
        boolean z = no4Var.W1;
        CharSequence charSequence = this.b;
        fm fmVar = this.e;
        if (z) {
            fmVar.setText(gl.S2(sc6.V(null, null, 2131750589, charSequence)));
            return;
        }
        if (!this.a) {
            if (arrayList == null || arrayList.isEmpty()) {
                fmVar.setText(gl.S2(sc6.V(null, null, 2131750593, charSequence)));
                return;
            } else {
                fmVar.setText(gl.S2(sc6.V(null, null, 2131750594, charSequence)));
                return;
            }
        }
        int size = arrayList != null ? arrayList.size() : 0;
        lo4 lo4Var = this.c;
        lo4Var.F.t(size > 0 ? ck9.k(size, "+") : "", false, true);
        lo4Var.invalidate();
        if (arrayList == null || arrayList.isEmpty()) {
            fmVar.setText(gl.S2(sc6.V(null, null, 2131750593, charSequence)));
        } else {
            fmVar.setText(gl.S2(sc6.F("FolderLinkSubtitleChats", arrayList != null ? arrayList.size() : 0, charSequence)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(172.0f), TLObject.FLAG_30));
    }

    @Override // hqb
    public final void updateColors() {
        try {
            fm fmVar = this.d;
            if (fmVar != null) {
                int i = pqb.Fi;
                no4 no4Var = this.f;
                int i2 = no4.A2;
                fmVar.setEmojiColor(pqb.v0(i, no4Var.J0));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
