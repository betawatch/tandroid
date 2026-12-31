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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class up4 extends FrameLayout implements tue {
    public final boolean a;
    public final CharSequence b;
    public final tp4 c;
    public final on d;
    public final on e;
    public final /* synthetic */ vp4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public up4(vp4 vp4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        this.f = vp4Var;
        this.a = z;
        String M0 = rf6.M0(2131750569, null);
        String M02 = rf6.M0(2131750568, null);
        CharSequence spannableStringBuilder = charSequence == null ? "" : new SpannableStringBuilder(charSequence);
        tp4 tp4Var = new tp4(context);
        TextPaint textPaint = new TextPaint(1);
        tp4Var.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        tp4Var.b = textPaint2;
        Paint paint = new Paint(1);
        tp4Var.c = paint;
        tp4Var.d = new Path();
        float[] fArr = new float[8];
        tp4Var.e = fArr;
        Paint paint2 = new Paint(1);
        tp4Var.w = paint2;
        Paint paint3 = new Paint(1);
        tp4Var.x = paint3;
        tp4Var.y = new Matrix();
        tp4Var.H = new Matrix();
        int i = ave.ni;
        textPaint.setColor(ave.q1(0.8f, ave.v0(null, i, false)));
        dd8.n(textPaint, pm.M(15.33f));
        int i2 = ave.i6;
        textPaint2.setColor(ave.v0(null, i2, false));
        dd8.n(textPaint2, pm.M(17.0f));
        paint.setColor(ave.v0(null, ave.Ci, false));
        wo woVar = new wo(false, true, true);
        tp4Var.I = woVar;
        woVar.n(0.3f, 250L, t43.h);
        woVar.setCallback(tp4Var);
        woVar.w(pm.M(11.66f));
        woVar.u(ave.v0(null, ave.X5, false));
        woVar.x(pm.o());
        woVar.b = 1;
        int q1 = ave.q1(0.8f, ave.v0(null, i, false));
        int v0 = ave.v0(null, i2, false);
        ore oreVar = new ore(tp4.a(M0), 15.33f, pm.o());
        oreVar.q(tp4Var);
        oreVar.a.setColor(q1);
        tp4Var.f = oreVar;
        CharSequence a = tp4.a(spannableStringBuilder);
        ore oreVar2 = new ore(a, 15.33f, pm.o());
        oreVar2.q(tp4Var);
        TextPaint textPaint3 = oreVar2.a;
        textPaint3.setColor(v0);
        tp4Var.h = oreVar2;
        oreVar2.p(z77.Q5(wx3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        oreVar2.n(z2 ? 26 : 0);
        ore oreVar3 = new ore(tp4.a(M02), 15.33f, pm.o());
        oreVar3.q(tp4Var);
        oreVar3.a.setColor(q1);
        tp4Var.n = oreVar3;
        float M = pm.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = pm.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, pm.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        tp4Var.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, pm.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        tp4Var.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = tp4Var;
        addView(tp4Var, g2i.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        on onVar = new on(context);
        this.d = onVar;
        int i3 = ave.A6;
        bwe.X(onVar, i3, null);
        onVar.setTextSize(1, 20.0f);
        onVar.setTypeface(pm.o());
        onVar.setGravity(17);
        onVar.setLineSpacing(pm.M(-1.0f), 1.0f);
        CharSequence n = wx3.n(new SpannableStringBuilder(charSequence), onVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = z77.R5(n, arrayList, onVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        onVar.setText(vp4Var.E0());
        onVar.setCacheType(z2 ? 26 : 0);
        onVar.setEmojiColor(ave.u0(ave.xi, vp4Var.K0));
        addView(onVar, g2i.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        on onVar2 = new on(context);
        this.e = onVar2;
        bwe.X(onVar2, i3, null);
        onVar2.setTextSize(1, 14.0f);
        onVar2.setLines(2);
        onVar2.setGravity(17);
        onVar2.setLineSpacing(0.0f, 1.15f);
        addView(onVar2, g2i.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        vp4 vp4Var = this.f;
        ArrayList arrayList = vp4Var.a2;
        boolean z = vp4Var.V1;
        CharSequence charSequence = this.b;
        on onVar = this.e;
        if (z) {
            onVar.setText(pm.W2(rf6.V(null, null, 2131750555, charSequence)));
            return;
        }
        if (!this.a) {
            if (arrayList == null || arrayList.isEmpty()) {
                onVar.setText(pm.W2(rf6.V(null, null, 2131750559, charSequence)));
                return;
            } else {
                onVar.setText(pm.W2(rf6.V(null, null, 2131750560, charSequence)));
                return;
            }
        }
        int size = arrayList != null ? arrayList.size() : 0;
        tp4 tp4Var = this.c;
        tp4Var.I.t(size > 0 ? loa.k(size, "+") : "", false, true);
        tp4Var.invalidate();
        if (arrayList == null || arrayList.isEmpty()) {
            onVar.setText(pm.W2(rf6.V(null, null, 2131750559, charSequence)));
        } else {
            onVar.setText(pm.W2(rf6.F("FolderLinkSubtitleChats", arrayList != null ? arrayList.size() : 0, charSequence)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(172.0f), TLObject.FLAG_30));
    }

    @Override // tue
    public final void updateColors() {
        try {
            on onVar = this.d;
            if (onVar != null) {
                int i = ave.xi;
                vp4 vp4Var = this.f;
                int i2 = vp4.z2;
                onVar.setEmojiColor(ave.u0(i, vp4Var.K0));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
