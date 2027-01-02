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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ao4 extends FrameLayout implements xue {
    public final boolean a;
    public final CharSequence b;
    public final zn4 c;
    public final on d;
    public final on e;
    public final /* synthetic */ bo4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao4(bo4 bo4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        this.f = bo4Var;
        this.a = z;
        String M0 = md6.M0(2131750569, null);
        String M02 = md6.M0(2131750568, null);
        CharSequence spannableStringBuilder = charSequence == null ? "" : new SpannableStringBuilder(charSequence);
        zn4 zn4Var = new zn4(context);
        TextPaint textPaint = new TextPaint(1);
        zn4Var.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        zn4Var.b = textPaint2;
        Paint paint = new Paint(1);
        zn4Var.c = paint;
        zn4Var.d = new Path();
        float[] fArr = new float[8];
        zn4Var.e = fArr;
        Paint paint2 = new Paint(1);
        zn4Var.w = paint2;
        Paint paint3 = new Paint(1);
        zn4Var.x = paint3;
        zn4Var.y = new Matrix();
        zn4Var.H = new Matrix();
        int i = eve.ni;
        textPaint.setColor(eve.q1(0.8f, eve.v0(null, i, false)));
        s98.n(textPaint, pm.M(15.33f));
        int i2 = eve.i6;
        textPaint2.setColor(eve.v0(null, i2, false));
        s98.n(textPaint2, pm.M(17.0f));
        paint.setColor(eve.v0(null, eve.Ci, false));
        wo woVar = new wo(false, true, true);
        zn4Var.I = woVar;
        woVar.n(0.3f, 250L, q33.h);
        woVar.setCallback(zn4Var);
        woVar.w(pm.M(11.66f));
        woVar.u(eve.v0(null, eve.X5, false));
        woVar.x(pm.o());
        woVar.b = 1;
        int q1 = eve.q1(0.8f, eve.v0(null, i, false));
        int v0 = eve.v0(null, i2, false);
        tre treVar = new tre(zn4.a(M0), 15.33f, pm.o());
        treVar.q(zn4Var);
        treVar.a.setColor(q1);
        zn4Var.f = treVar;
        CharSequence a = zn4.a(spannableStringBuilder);
        tre treVar2 = new tre(a, 15.33f, pm.o());
        treVar2.q(zn4Var);
        TextPaint textPaint3 = treVar2.a;
        textPaint3.setColor(v0);
        zn4Var.h = treVar2;
        treVar2.p(n57.Q5(lw3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        treVar2.n(z2 ? 26 : 0);
        tre treVar3 = new tre(zn4.a(M02), 15.33f, pm.o());
        treVar3.q(zn4Var);
        treVar3.a.setColor(q1);
        zn4Var.n = treVar3;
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
        zn4Var.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, pm.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        zn4Var.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = zn4Var;
        addView(zn4Var, f2i.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        on onVar = new on(context);
        this.d = onVar;
        int i3 = eve.A6;
        fwe.X(onVar, i3, null);
        onVar.setTextSize(1, 20.0f);
        onVar.setTypeface(pm.o());
        onVar.setGravity(17);
        onVar.setLineSpacing(pm.M(-1.0f), 1.0f);
        CharSequence n = lw3.n(new SpannableStringBuilder(charSequence), onVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = n57.R5(n, arrayList, onVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        onVar.setText(bo4Var.F0());
        onVar.setCacheType(z2 ? 26 : 0);
        onVar.setEmojiColor(eve.u0(eve.xi, bo4Var.K0));
        addView(onVar, f2i.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        on onVar2 = new on(context);
        this.e = onVar2;
        fwe.X(onVar2, i3, null);
        onVar2.setTextSize(1, 14.0f);
        onVar2.setLines(2);
        onVar2.setGravity(17);
        onVar2.setLineSpacing(0.0f, 1.15f);
        addView(onVar2, f2i.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        bo4 bo4Var = this.f;
        ArrayList arrayList = bo4Var.a2;
        boolean z = bo4Var.V1;
        CharSequence charSequence = this.b;
        on onVar = this.e;
        if (z) {
            onVar.setText(pm.W2(md6.V(null, null, 2131750555, charSequence)));
            return;
        }
        if (!this.a) {
            if (arrayList == null || arrayList.isEmpty()) {
                onVar.setText(pm.W2(md6.V(null, null, 2131750559, charSequence)));
                return;
            } else {
                onVar.setText(pm.W2(md6.V(null, null, 2131750560, charSequence)));
                return;
            }
        }
        int size = arrayList != null ? arrayList.size() : 0;
        zn4 zn4Var = this.c;
        zn4Var.I.t(size > 0 ? dja.j(size, "+") : "", false, true);
        zn4Var.invalidate();
        if (arrayList == null || arrayList.isEmpty()) {
            onVar.setText(pm.W2(md6.V(null, null, 2131750559, charSequence)));
        } else {
            onVar.setText(pm.W2(md6.F("FolderLinkSubtitleChats", arrayList != null ? arrayList.size() : 0, charSequence)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(172.0f), TLObject.FLAG_30));
    }

    @Override // xue
    public final void updateColors() {
        try {
            on onVar = this.d;
            if (onVar != null) {
                int i = eve.xi;
                bo4 bo4Var = this.f;
                int i2 = bo4.z2;
                onVar.setEmojiColor(eve.u0(i, bo4Var.K0));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
