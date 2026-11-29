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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ro4 extends FrameLayout implements tqb {
    public final boolean a;
    public final CharSequence b;
    public final qo4 c;
    public final gn d;
    public final gn e;
    public final /* synthetic */ so4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ro4(so4 so4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        this.f = so4Var;
        this.a = z;
        String M0 = nd6.M0(2131750579, null);
        String M02 = nd6.M0(2131750578, null);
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
        int i = brb.vi;
        textPaint.setColor(brb.p1(0.8f, brb.w0(null, i, false)));
        mk9.p(textPaint, hm.L(15.33f));
        int i2 = brb.o6;
        textPaint2.setColor(brb.w0(null, i2, false));
        mk9.p(textPaint2, hm.L(17.0f));
        paint.setColor(brb.w0(null, brb.Ki, false));
        io ioVar = new io(false, true, true);
        qo4Var.F = ioVar;
        ioVar.n(0.3f, 250L, r53.h);
        ioVar.setCallback(qo4Var);
        ioVar.w(hm.L(11.66f));
        ioVar.u(brb.w0(null, brb.d6, false));
        ioVar.x(hm.o());
        ioVar.b = 1;
        int p1 = brb.p1(0.8f, brb.w0(null, i, false));
        int w0 = brb.w0(null, i2, false);
        qnb qnbVar = new qnb(qo4.a(M0), 15.33f, hm.o());
        qnbVar.q(qo4Var);
        qnbVar.a.setColor(p1);
        qo4Var.f = qnbVar;
        CharSequence a = qo4.a(spannableStringBuilder);
        qnb qnbVar2 = new qnb(a, 15.33f, hm.o());
        qnbVar2.q(qo4Var);
        TextPaint textPaint3 = qnbVar2.a;
        textPaint3.setColor(w0);
        qo4Var.h = qnbVar2;
        qnbVar2.p(s67.A5(uw3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        qnbVar2.n(z2 ? 26 : 0);
        qnb qnbVar3 = new qnb(qo4.a(M02), 15.33f, hm.o());
        qnbVar3.q(qo4Var);
        qnbVar3.a.setColor(p1);
        qo4Var.n = qnbVar3;
        float L = hm.L(3.0f);
        fArr[3] = L;
        fArr[2] = L;
        fArr[1] = L;
        fArr[0] = L;
        float L2 = hm.L(1.0f);
        fArr[7] = L2;
        fArr[6] = L2;
        fArr[5] = L2;
        fArr[4] = L2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, hm.L(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        qo4Var.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, hm.L(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        qo4Var.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = qo4Var;
        addView(qo4Var, dve.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        gn gnVar = new gn(context);
        this.d = gnVar;
        int i3 = brb.G6;
        asb.X(gnVar, i3, null);
        gnVar.setTextSize(1, 20.0f);
        gnVar.setTypeface(hm.o());
        gnVar.setGravity(17);
        gnVar.setLineSpacing(hm.L(-1.0f), 1.0f);
        CharSequence n = uw3.n(new SpannableStringBuilder(charSequence), gnVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = s67.B5(n, arrayList, gnVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        gnVar.setText(so4Var.K0());
        gnVar.setCacheType(z2 ? 26 : 0);
        gnVar.setEmojiColor(brb.v0(brb.Fi, so4Var.J0));
        addView(gnVar, dve.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        gn gnVar2 = new gn(context);
        this.e = gnVar2;
        asb.X(gnVar2, i3, null);
        gnVar2.setTextSize(1, 14.0f);
        gnVar2.setLines(2);
        gnVar2.setGravity(17);
        gnVar2.setLineSpacing(0.0f, 1.15f);
        addView(gnVar2, dve.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        so4 so4Var = this.f;
        ArrayList arrayList = so4Var.b2;
        boolean z = so4Var.W1;
        CharSequence charSequence = this.b;
        gn gnVar = this.e;
        if (z) {
            gnVar.setText(hm.R2(nd6.V(null, null, 2131750565, charSequence)));
            return;
        }
        if (!this.a) {
            if (arrayList == null || arrayList.isEmpty()) {
                gnVar.setText(hm.R2(nd6.V(null, null, 2131750569, charSequence)));
                return;
            } else {
                gnVar.setText(hm.R2(nd6.V(null, null, 2131750570, charSequence)));
                return;
            }
        }
        int size = arrayList != null ? arrayList.size() : 0;
        qo4 qo4Var = this.c;
        qo4Var.F.t(size > 0 ? mk9.k(size, "+") : "", false, true);
        qo4Var.invalidate();
        if (arrayList == null || arrayList.isEmpty()) {
            gnVar.setText(hm.R2(nd6.V(null, null, 2131750569, charSequence)));
        } else {
            gnVar.setText(hm.R2(nd6.F("FolderLinkSubtitleChats", arrayList != null ? arrayList.size() : 0, charSequence)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(172.0f), TLObject.FLAG_30));
    }

    @Override // tqb
    public final void updateColors() {
        try {
            gn gnVar = this.d;
            if (gnVar != null) {
                int i = brb.Fi;
                so4 so4Var = this.f;
                int i2 = so4.A2;
                gnVar.setEmojiColor(brb.v0(i, so4Var.J0));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
