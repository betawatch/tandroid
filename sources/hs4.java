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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hs4 extends FrameLayout implements tie {
    public final boolean a;
    public final CharSequence b;
    public final gs4 c;
    public final mn d;
    public final mn e;
    public final /* synthetic */ is4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs4(is4 is4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        this.f = is4Var;
        this.a = z;
        String M0 = ki6.M0(2131750569, null);
        String M02 = ki6.M0(2131750568, null);
        CharSequence spannableStringBuilder = charSequence == null ? "" : new SpannableStringBuilder(charSequence);
        gs4 gs4Var = new gs4(context);
        TextPaint textPaint = new TextPaint(1);
        gs4Var.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        gs4Var.b = textPaint2;
        Paint paint = new Paint(1);
        gs4Var.c = paint;
        gs4Var.d = new Path();
        float[] fArr = new float[8];
        gs4Var.e = fArr;
        Paint paint2 = new Paint(1);
        gs4Var.w = paint2;
        Paint paint3 = new Paint(1);
        gs4Var.x = paint3;
        gs4Var.y = new Matrix();
        gs4Var.H = new Matrix();
        int i = aje.ni;
        textPaint.setColor(aje.q1(0.8f, aje.v0(null, i, false)));
        g59.o(textPaint, nm.M(15.33f));
        int i2 = aje.i6;
        textPaint2.setColor(aje.v0(null, i2, false));
        g59.o(textPaint2, nm.M(17.0f));
        paint.setColor(aje.v0(null, aje.Ci, false));
        uo uoVar = new uo(false, true, true);
        gs4Var.I = uoVar;
        uoVar.n(0.3f, 250L, h63.h);
        uoVar.setCallback(gs4Var);
        uoVar.w(nm.M(11.66f));
        uoVar.u(aje.v0(null, aje.X5, false));
        uoVar.x(nm.o());
        uoVar.b = 1;
        int q1 = aje.q1(0.8f, aje.v0(null, i, false));
        int v0 = aje.v0(null, i2, false);
        qfe qfeVar = new qfe(gs4.a(M0), 15.33f, nm.o());
        qfeVar.q(gs4Var);
        qfeVar.a.setColor(q1);
        gs4Var.f = qfeVar;
        CharSequence a = gs4.a(spannableStringBuilder);
        qfe qfeVar2 = new qfe(a, 15.33f, nm.o());
        qfeVar2.q(gs4Var);
        TextPaint textPaint3 = qfeVar2.a;
        textPaint3.setColor(v0);
        gs4Var.h = qfeVar2;
        qfeVar2.p(xa7.P5(nz3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        qfeVar2.n(z2 ? 26 : 0);
        qfe qfeVar3 = new qfe(gs4.a(M02), 15.33f, nm.o());
        qfeVar3.q(gs4Var);
        qfeVar3.a.setColor(q1);
        gs4Var.n = qfeVar3;
        float M = nm.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = nm.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, nm.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        gs4Var.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, nm.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        gs4Var.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = gs4Var;
        addView(gs4Var, nqh.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        mn mnVar = new mn(context);
        this.d = mnVar;
        int i3 = aje.A6;
        cke.X(mnVar, i3, null);
        mnVar.setTextSize(1, 20.0f);
        mnVar.setTypeface(nm.o());
        mnVar.setGravity(17);
        mnVar.setLineSpacing(nm.M(-1.0f), 1.0f);
        CharSequence n = nz3.n(new SpannableStringBuilder(charSequence), mnVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = xa7.Q5(n, arrayList, mnVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        mnVar.setText(is4Var.F0());
        mnVar.setCacheType(z2 ? 26 : 0);
        mnVar.setEmojiColor(aje.u0(aje.xi, is4Var.K0));
        addView(mnVar, nqh.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        mn mnVar2 = new mn(context);
        this.e = mnVar2;
        cke.X(mnVar2, i3, null);
        mnVar2.setTextSize(1, 14.0f);
        mnVar2.setLines(2);
        mnVar2.setGravity(17);
        mnVar2.setLineSpacing(0.0f, 1.15f);
        addView(mnVar2, nqh.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        is4 is4Var = this.f;
        ArrayList arrayList = is4Var.a2;
        boolean z = is4Var.V1;
        CharSequence charSequence = this.b;
        mn mnVar = this.e;
        if (z) {
            mnVar.setText(nm.W2(ki6.V(null, null, 2131750555, charSequence)));
            return;
        }
        if (!this.a) {
            if (arrayList == null || arrayList.isEmpty()) {
                mnVar.setText(nm.W2(ki6.V(null, null, 2131750559, charSequence)));
                return;
            } else {
                mnVar.setText(nm.W2(ki6.V(null, null, 2131750560, charSequence)));
                return;
            }
        }
        int size = arrayList != null ? arrayList.size() : 0;
        gs4 gs4Var = this.c;
        gs4Var.I.t(size > 0 ? emb.j(size, "+") : "", false, true);
        gs4Var.invalidate();
        if (arrayList == null || arrayList.isEmpty()) {
            mnVar.setText(nm.W2(ki6.V(null, null, 2131750559, charSequence)));
        } else {
            mnVar.setText(nm.W2(ki6.F("FolderLinkSubtitleChats", arrayList != null ? arrayList.size() : 0, charSequence)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(172.0f), TLObject.FLAG_30));
    }

    @Override // tie
    public final void updateColors() {
        try {
            mn mnVar = this.d;
            if (mnVar != null) {
                int i = aje.xi;
                is4 is4Var = this.f;
                int i2 = is4.z2;
                mnVar.setEmojiColor(aje.u0(i, is4Var.K0));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
