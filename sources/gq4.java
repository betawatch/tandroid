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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class gq4 extends FrameLayout implements otb {
    public final boolean a;
    public final CharSequence b;
    public final fq4 c;
    public final nm d;
    public final nm e;
    public final /* synthetic */ hq4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gq4(hq4 hq4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        this.f = hq4Var;
        this.a = z;
        String M0 = of6.M0(2131750603, null);
        String M02 = of6.M0(2131750602, null);
        CharSequence spannableStringBuilder = charSequence == null ? "" : new SpannableStringBuilder(charSequence);
        fq4 fq4Var = new fq4(context);
        TextPaint textPaint = new TextPaint(1);
        fq4Var.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        fq4Var.b = textPaint2;
        Paint paint = new Paint(1);
        fq4Var.c = paint;
        fq4Var.d = new Path();
        float[] fArr = new float[8];
        fq4Var.e = fArr;
        Paint paint2 = new Paint(1);
        fq4Var.w = paint2;
        Paint paint3 = new Paint(1);
        fq4Var.x = paint3;
        fq4Var.y = new Matrix();
        fq4Var.E = new Matrix();
        int i = wtb.vi;
        textPaint.setColor(wtb.p1(0.8f, wtb.w0(null, i, false)));
        cn9.p(textPaint, ol.M(15.33f));
        int i2 = wtb.o6;
        textPaint2.setColor(wtb.w0(null, i2, false));
        cn9.p(textPaint2, ol.M(17.0f));
        paint.setColor(wtb.w0(null, wtb.Ki, false));
        tn tnVar = new tn(false, true, true);
        fq4Var.F = tnVar;
        tnVar.n(0.3f, 250L, j63.h);
        tnVar.setCallback(fq4Var);
        tnVar.w(ol.M(11.66f));
        tnVar.u(wtb.w0(null, wtb.d6, false));
        tnVar.x(ol.o());
        tnVar.b = 1;
        int p1 = wtb.p1(0.8f, wtb.w0(null, i, false));
        int w0 = wtb.w0(null, i2, false);
        mqb mqbVar = new mqb(fq4.a(M0), 15.33f, ol.o());
        mqbVar.q(fq4Var);
        mqbVar.a.setColor(p1);
        fq4Var.f = mqbVar;
        CharSequence a = fq4.a(spannableStringBuilder);
        mqb mqbVar2 = new mqb(a, 15.33f, ol.o());
        mqbVar2.q(fq4Var);
        TextPaint textPaint3 = mqbVar2.a;
        textPaint3.setColor(w0);
        fq4Var.h = mqbVar2;
        mqbVar2.p(s87.B5(sx3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        mqbVar2.n(z2 ? 26 : 0);
        mqb mqbVar3 = new mqb(fq4.a(M02), 15.33f, ol.o());
        mqbVar3.q(fq4Var);
        mqbVar3.a.setColor(p1);
        fq4Var.n = mqbVar3;
        float M = ol.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = ol.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, ol.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        fq4Var.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, ol.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        fq4Var.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = fq4Var;
        addView(fq4Var, sye.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        nm nmVar = new nm(context);
        this.d = nmVar;
        int i3 = wtb.G6;
        uub.X(nmVar, i3, null);
        nmVar.setTextSize(1, 20.0f);
        nmVar.setTypeface(ol.o());
        nmVar.setGravity(17);
        nmVar.setLineSpacing(ol.M(-1.0f), 1.0f);
        CharSequence n = sx3.n(new SpannableStringBuilder(charSequence), nmVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = s87.C5(n, arrayList, nmVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        nmVar.setText(hq4Var.E0());
        nmVar.setCacheType(z2 ? 26 : 0);
        nmVar.setEmojiColor(wtb.v0(wtb.Fi, hq4Var.H0));
        addView(nmVar, sye.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        nm nmVar2 = new nm(context);
        this.e = nmVar2;
        uub.X(nmVar2, i3, null);
        nmVar2.setTextSize(1, 14.0f);
        nmVar2.setLines(2);
        nmVar2.setGravity(17);
        nmVar2.setLineSpacing(0.0f, 1.15f);
        addView(nmVar2, sye.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        hq4 hq4Var = this.f;
        ArrayList arrayList = hq4Var.X1;
        boolean z = hq4Var.S1;
        CharSequence charSequence = this.b;
        nm nmVar = this.e;
        if (z) {
            nmVar.setText(ol.S2(of6.V(null, null, 2131750589, charSequence)));
            return;
        }
        if (!this.a) {
            if (arrayList == null || arrayList.isEmpty()) {
                nmVar.setText(ol.S2(of6.V(null, null, 2131750593, charSequence)));
                return;
            } else {
                nmVar.setText(ol.S2(of6.V(null, null, 2131750594, charSequence)));
                return;
            }
        }
        int size = arrayList != null ? arrayList.size() : 0;
        fq4 fq4Var = this.c;
        fq4Var.F.t(size > 0 ? cn9.k(size, "+") : "", false, true);
        fq4Var.invalidate();
        if (arrayList == null || arrayList.isEmpty()) {
            nmVar.setText(ol.S2(of6.V(null, null, 2131750593, charSequence)));
        } else {
            nmVar.setText(ol.S2(of6.F("FolderLinkSubtitleChats", arrayList != null ? arrayList.size() : 0, charSequence)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(172.0f), TLObject.FLAG_30));
    }

    @Override // otb
    public final void updateColors() {
        try {
            nm nmVar = this.d;
            if (nmVar != null) {
                int i = wtb.Fi;
                hq4 hq4Var = this.f;
                int i2 = hq4.w2;
                nmVar.setEmojiColor(wtb.v0(i, hq4Var.H0));
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
