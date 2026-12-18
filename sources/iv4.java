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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class iv4 extends FrameLayout implements c6c {
    public final boolean a;
    public final CharSequence b;
    public final hv4 c;
    public final bn d;
    public final bn e;
    public final /* synthetic */ jv4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iv4(jv4 jv4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        this.f = jv4Var;
        this.a = z;
        String M0 = on6.M0(2131750605, null);
        String M02 = on6.M0(2131750604, null);
        CharSequence spannableStringBuilder = charSequence == null ? "" : new SpannableStringBuilder(charSequence);
        hv4 hv4Var = new hv4(context);
        TextPaint textPaint = new TextPaint(1);
        hv4Var.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        hv4Var.b = textPaint2;
        Paint paint = new Paint(1);
        hv4Var.c = paint;
        hv4Var.d = new Path();
        float[] fArr = new float[8];
        hv4Var.e = fArr;
        Paint paint2 = new Paint(1);
        hv4Var.w = paint2;
        Paint paint3 = new Paint(1);
        hv4Var.x = paint3;
        hv4Var.y = new Matrix();
        hv4Var.H = new Matrix();
        int i = j6c.ni;
        textPaint.setColor(j6c.p1(0.8f, j6c.v0(null, i, false)));
        le9.p(textPaint, cm.M(15.33f));
        int i2 = j6c.i6;
        textPaint2.setColor(j6c.v0(null, i2, false));
        le9.p(textPaint2, cm.M(17.0f));
        paint.setColor(j6c.v0(null, j6c.Ci, false));
        jo joVar = new jo(false, true, true);
        hv4Var.I = joVar;
        joVar.n(0.3f, 250L, i83.h);
        joVar.setCallback(hv4Var);
        joVar.w(cm.M(11.66f));
        joVar.u(j6c.v0(null, j6c.X5, false));
        joVar.x(cm.o());
        joVar.b = 1;
        int p1 = j6c.p1(0.8f, j6c.v0(null, i, false));
        int v0 = j6c.v0(null, i2, false);
        y2c y2cVar = new y2c(hv4.a(M0), 15.33f, cm.o());
        y2cVar.q(hv4Var);
        y2cVar.a.setColor(p1);
        hv4Var.f = y2cVar;
        CharSequence a = hv4.a(spannableStringBuilder);
        y2c y2cVar2 = new y2c(a, 15.33f, cm.o());
        y2cVar2.q(hv4Var);
        TextPaint textPaint3 = y2cVar2.a;
        textPaint3.setColor(v0);
        hv4Var.h = y2cVar2;
        y2cVar2.p(ug7.H5(m14.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        y2cVar2.n(z2 ? 26 : 0);
        y2c y2cVar3 = new y2c(hv4.a(M02), 15.33f, cm.o());
        y2cVar3.q(hv4Var);
        y2cVar3.a.setColor(p1);
        hv4Var.n = y2cVar3;
        float M = cm.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = cm.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, cm.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        hv4Var.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, cm.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        hv4Var.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = hv4Var;
        addView(hv4Var, zdf.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        bn bnVar = new bn(context);
        this.d = bnVar;
        int i3 = j6c.A6;
        m7c.X(bnVar, i3, null);
        bnVar.setTextSize(1, 20.0f);
        bnVar.setTypeface(cm.o());
        bnVar.setGravity(17);
        bnVar.setLineSpacing(cm.M(-1.0f), 1.0f);
        CharSequence n = m14.n(new SpannableStringBuilder(charSequence), bnVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = ug7.I5(n, arrayList, bnVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        bnVar.setText(jv4Var.E0());
        bnVar.setCacheType(z2 ? 26 : 0);
        bnVar.setEmojiColor(j6c.u0(j6c.xi, jv4Var.K0));
        addView(bnVar, zdf.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        bn bnVar2 = new bn(context);
        this.e = bnVar2;
        m7c.X(bnVar2, i3, null);
        bnVar2.setTextSize(1, 14.0f);
        bnVar2.setLines(2);
        bnVar2.setGravity(17);
        bnVar2.setLineSpacing(0.0f, 1.15f);
        addView(bnVar2, zdf.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        jv4 jv4Var = this.f;
        ArrayList arrayList = jv4Var.a2;
        boolean z = jv4Var.V1;
        CharSequence charSequence = this.b;
        bn bnVar = this.e;
        if (z) {
            bnVar.setText(cm.U2(on6.V(null, null, 2131750591, charSequence)));
            return;
        }
        if (!this.a) {
            if (arrayList == null || arrayList.isEmpty()) {
                bnVar.setText(cm.U2(on6.V(null, null, 2131750595, charSequence)));
                return;
            } else {
                bnVar.setText(cm.U2(on6.V(null, null, 2131750596, charSequence)));
                return;
            }
        }
        int size = arrayList != null ? arrayList.size() : 0;
        hv4 hv4Var = this.c;
        hv4Var.I.t(size > 0 ? le9.l(size, "+") : "", false, true);
        hv4Var.invalidate();
        if (arrayList == null || arrayList.isEmpty()) {
            bnVar.setText(cm.U2(on6.V(null, null, 2131750595, charSequence)));
        } else {
            bnVar.setText(cm.U2(on6.F("FolderLinkSubtitleChats", arrayList != null ? arrayList.size() : 0, charSequence)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(172.0f), TLObject.FLAG_30));
    }

    @Override // c6c
    public final void updateColors() {
        try {
            bn bnVar = this.d;
            if (bnVar != null) {
                int i = j6c.xi;
                jv4 jv4Var = this.f;
                int i2 = jv4.z2;
                bnVar.setEmojiColor(j6c.u0(i, jv4Var.K0));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
