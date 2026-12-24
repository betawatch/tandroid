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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mw4 extends FrameLayout implements e8c {
    public final boolean a;
    public final CharSequence b;
    public final lw4 c;
    public final bo d;
    public final bo e;
    public final /* synthetic */ nw4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mw4(nw4 nw4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        this.f = nw4Var;
        this.a = z;
        String M0 = xo6.M0(2131750569, null);
        String M02 = xo6.M0(2131750568, null);
        CharSequence spannableStringBuilder = charSequence == null ? "" : new SpannableStringBuilder(charSequence);
        lw4 lw4Var = new lw4(context);
        TextPaint textPaint = new TextPaint(1);
        lw4Var.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        lw4Var.b = textPaint2;
        Paint paint = new Paint(1);
        lw4Var.c = paint;
        lw4Var.d = new Path();
        float[] fArr = new float[8];
        lw4Var.e = fArr;
        Paint paint2 = new Paint(1);
        lw4Var.w = paint2;
        Paint paint3 = new Paint(1);
        lw4Var.x = paint3;
        lw4Var.y = new Matrix();
        lw4Var.H = new Matrix();
        int i = l8c.ni;
        textPaint.setColor(l8c.q1(0.8f, l8c.v0(null, i, false)));
        dg9.p(textPaint, cn.M(15.33f));
        int i2 = l8c.i6;
        textPaint2.setColor(l8c.v0(null, i2, false));
        dg9.p(textPaint2, cn.M(17.0f));
        paint.setColor(l8c.v0(null, l8c.Ci, false));
        jp jpVar = new jp(false, true, true);
        lw4Var.I = jpVar;
        jpVar.n(0.3f, 250L, m93.h);
        jpVar.setCallback(lw4Var);
        jpVar.w(cn.M(11.66f));
        jpVar.u(l8c.v0(null, l8c.X5, false));
        jpVar.x(cn.o());
        jpVar.b = 1;
        int q1 = l8c.q1(0.8f, l8c.v0(null, i, false));
        int v0 = l8c.v0(null, i2, false);
        z4c z4cVar = new z4c(lw4.a(M0), 15.33f, cn.o());
        z4cVar.q(lw4Var);
        z4cVar.a.setColor(q1);
        lw4Var.f = z4cVar;
        CharSequence a = lw4.a(spannableStringBuilder);
        z4c z4cVar2 = new z4c(a, 15.33f, cn.o());
        z4cVar2.q(lw4Var);
        TextPaint textPaint3 = z4cVar2.a;
        textPaint3.setColor(v0);
        lw4Var.h = z4cVar2;
        z4cVar2.p(fi7.O5(u24.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        z4cVar2.n(z2 ? 26 : 0);
        z4c z4cVar3 = new z4c(lw4.a(M02), 15.33f, cn.o());
        z4cVar3.q(lw4Var);
        z4cVar3.a.setColor(q1);
        lw4Var.n = z4cVar3;
        float M = cn.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = cn.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, cn.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        lw4Var.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, cn.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        lw4Var.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = lw4Var;
        addView(lw4Var, mgf.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        bo boVar = new bo(context);
        this.d = boVar;
        int i3 = l8c.A6;
        n9c.X(boVar, i3, null);
        boVar.setTextSize(1, 20.0f);
        boVar.setTypeface(cn.o());
        boVar.setGravity(17);
        boVar.setLineSpacing(cn.M(-1.0f), 1.0f);
        CharSequence n = u24.n(new SpannableStringBuilder(charSequence), boVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = fi7.P5(n, arrayList, boVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        boVar.setText(nw4Var.F0());
        boVar.setCacheType(z2 ? 26 : 0);
        boVar.setEmojiColor(l8c.u0(l8c.xi, nw4Var.K0));
        addView(boVar, mgf.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        bo boVar2 = new bo(context);
        this.e = boVar2;
        n9c.X(boVar2, i3, null);
        boVar2.setTextSize(1, 14.0f);
        boVar2.setLines(2);
        boVar2.setGravity(17);
        boVar2.setLineSpacing(0.0f, 1.15f);
        addView(boVar2, mgf.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        nw4 nw4Var = this.f;
        ArrayList arrayList = nw4Var.a2;
        boolean z = nw4Var.V1;
        CharSequence charSequence = this.b;
        bo boVar = this.e;
        if (z) {
            boVar.setText(cn.V2(xo6.V(null, null, 2131750555, charSequence)));
            return;
        }
        if (!this.a) {
            if (arrayList == null || arrayList.isEmpty()) {
                boVar.setText(cn.V2(xo6.V(null, null, 2131750559, charSequence)));
                return;
            } else {
                boVar.setText(cn.V2(xo6.V(null, null, 2131750560, charSequence)));
                return;
            }
        }
        int size = arrayList != null ? arrayList.size() : 0;
        lw4 lw4Var = this.c;
        lw4Var.I.t(size > 0 ? dg9.m(size, "+") : "", false, true);
        lw4Var.invalidate();
        if (arrayList == null || arrayList.isEmpty()) {
            boVar.setText(cn.V2(xo6.V(null, null, 2131750559, charSequence)));
        } else {
            boVar.setText(cn.V2(xo6.F("FolderLinkSubtitleChats", arrayList != null ? arrayList.size() : 0, charSequence)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(172.0f), TLObject.FLAG_30));
    }

    @Override // e8c
    public final void updateColors() {
        try {
            bo boVar = this.d;
            if (boVar != null) {
                int i = l8c.xi;
                nw4 nw4Var = this.f;
                int i2 = nw4.z2;
                boVar.setEmojiColor(l8c.u0(i, nw4Var.K0));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
