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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ro4 extends FrameLayout implements qrb {
    public final boolean a;
    public final CharSequence b;
    public final qo4 c;
    public final gm d;
    public final gm e;
    public final /* synthetic */ so4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ro4(so4 so4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        this.f = so4Var;
        this.a = z;
        String M0 = xd6.M0(2131750603, null);
        String M02 = xd6.M0(2131750602, null);
        CharSequence spannableStringBuilder = charSequence == null ? "" : new SpannableStringBuilder(charSequence);
        qo4 qo4Var = new qo4(context);
        TextPaint textPaint = new TextPaint(1);
        qo4Var.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        qo4Var.b = textPaint2;
        Paint paint = new Paint(1);
        qo4Var.c = paint;
        qo4Var.d = new Path();
        float[] fArr = new float[8];
        qo4Var.e = fArr;
        Paint paint2 = new Paint(1);
        qo4Var.w = paint2;
        Paint paint3 = new Paint(1);
        qo4Var.x = paint3;
        qo4Var.y = new Matrix();
        qo4Var.E = new Matrix();
        int i = xrb.vi;
        textPaint.setColor(xrb.p1(0.8f, xrb.w0(null, i, false)));
        jl9.o(textPaint, hl.M(15.33f));
        int i2 = xrb.o6;
        textPaint2.setColor(xrb.w0(null, i2, false));
        jl9.o(textPaint2, hl.M(17.0f));
        paint.setColor(xrb.w0(null, xrb.Ki, false));
        hn hnVar = new hn(false, true, true);
        qo4Var.F = hnVar;
        hnVar.n(0.3f, 250L, v43.h);
        hnVar.setCallback(qo4Var);
        hnVar.w(hl.M(11.66f));
        hnVar.u(xrb.w0(null, xrb.d6, false));
        hnVar.x(hl.o());
        hnVar.b = 1;
        int p1 = xrb.p1(0.8f, xrb.w0(null, i, false));
        int w0 = xrb.w0(null, i2, false);
        mob mobVar = new mob(qo4.a(M0), 15.33f, hl.o());
        mobVar.q(qo4Var);
        mobVar.a.setColor(p1);
        qo4Var.f = mobVar;
        CharSequence a = qo4.a(spannableStringBuilder);
        mob mobVar2 = new mob(a, 15.33f, hl.o());
        mobVar2.q(qo4Var);
        TextPaint textPaint3 = mobVar2.a;
        textPaint3.setColor(w0);
        qo4Var.h = mobVar2;
        mobVar2.p(a77.A5(bw3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        mobVar2.n(z2 ? 26 : 0);
        mob mobVar3 = new mob(qo4.a(M02), 15.33f, hl.o());
        mobVar3.q(qo4Var);
        mobVar3.a.setColor(p1);
        qo4Var.n = mobVar3;
        float M = hl.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = hl.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, hl.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        qo4Var.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, hl.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        qo4Var.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = qo4Var;
        addView(qo4Var, rwe.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        gm gmVar = new gm(context);
        this.d = gmVar;
        int i3 = xrb.G6;
        vsb.X(gmVar, i3, null);
        gmVar.setTextSize(1, 20.0f);
        gmVar.setTypeface(hl.o());
        gmVar.setGravity(17);
        gmVar.setLineSpacing(hl.M(-1.0f), 1.0f);
        CharSequence n = bw3.n(new SpannableStringBuilder(charSequence), gmVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = a77.B5(n, arrayList, gmVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        gmVar.setText(so4Var.K0());
        gmVar.setCacheType(z2 ? 26 : 0);
        gmVar.setEmojiColor(xrb.v0(xrb.Fi, so4Var.J0));
        addView(gmVar, rwe.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        gm gmVar2 = new gm(context);
        this.e = gmVar2;
        vsb.X(gmVar2, i3, null);
        gmVar2.setTextSize(1, 14.0f);
        gmVar2.setLines(2);
        gmVar2.setGravity(17);
        gmVar2.setLineSpacing(0.0f, 1.15f);
        addView(gmVar2, rwe.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        so4 so4Var = this.f;
        ArrayList arrayList = so4Var.b2;
        boolean z = so4Var.W1;
        CharSequence charSequence = this.b;
        gm gmVar = this.e;
        if (z) {
            gmVar.setText(hl.S2(xd6.V(null, null, 2131750589, charSequence)));
            return;
        }
        if (!this.a) {
            if (arrayList == null || arrayList.isEmpty()) {
                gmVar.setText(hl.S2(xd6.V(null, null, 2131750593, charSequence)));
                return;
            } else {
                gmVar.setText(hl.S2(xd6.V(null, null, 2131750594, charSequence)));
                return;
            }
        }
        int size = arrayList != null ? arrayList.size() : 0;
        qo4 qo4Var = this.c;
        qo4Var.F.t(size > 0 ? jl9.j(size, "+") : "", false, true);
        qo4Var.invalidate();
        if (arrayList == null || arrayList.isEmpty()) {
            gmVar.setText(hl.S2(xd6.V(null, null, 2131750593, charSequence)));
        } else {
            gmVar.setText(hl.S2(xd6.F("FolderLinkSubtitleChats", arrayList != null ? arrayList.size() : 0, charSequence)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(172.0f), TLObject.FLAG_30));
    }

    @Override // qrb
    public final void updateColors() {
        try {
            gm gmVar = this.d;
            if (gmVar != null) {
                int i = xrb.Fi;
                so4 so4Var = this.f;
                int i2 = so4.A2;
                gmVar.setEmojiColor(xrb.v0(i, so4Var.J0));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
