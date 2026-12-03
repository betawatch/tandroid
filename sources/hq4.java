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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class hq4 extends FrameLayout implements ptb {
    public final boolean a;
    public final CharSequence b;
    public final gq4 c;
    public final nm d;
    public final nm e;
    public final /* synthetic */ iq4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hq4(iq4 iq4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        this.f = iq4Var;
        this.a = z;
        String M0 = pf6.M0(2131750603, null);
        String M02 = pf6.M0(2131750602, null);
        CharSequence spannableStringBuilder = charSequence == null ? "" : new SpannableStringBuilder(charSequence);
        gq4 gq4Var = new gq4(context);
        TextPaint textPaint = new TextPaint(1);
        gq4Var.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        gq4Var.b = textPaint2;
        Paint paint = new Paint(1);
        gq4Var.c = paint;
        gq4Var.d = new Path();
        float[] fArr = new float[8];
        gq4Var.e = fArr;
        Paint paint2 = new Paint(1);
        gq4Var.w = paint2;
        Paint paint3 = new Paint(1);
        gq4Var.x = paint3;
        gq4Var.y = new Matrix();
        gq4Var.E = new Matrix();
        int i = xtb.vi;
        textPaint.setColor(xtb.p1(0.8f, xtb.w0(null, i, false)));
        dn9.p(textPaint, ol.M(15.33f));
        int i2 = xtb.o6;
        textPaint2.setColor(xtb.w0(null, i2, false));
        dn9.p(textPaint2, ol.M(17.0f));
        paint.setColor(xtb.w0(null, xtb.Ki, false));
        tn tnVar = new tn(false, true, true);
        gq4Var.F = tnVar;
        tnVar.n(0.3f, 250L, j63.h);
        tnVar.setCallback(gq4Var);
        tnVar.w(ol.M(11.66f));
        tnVar.u(xtb.w0(null, xtb.d6, false));
        tnVar.x(ol.o());
        tnVar.b = 1;
        int p1 = xtb.p1(0.8f, xtb.w0(null, i, false));
        int w0 = xtb.w0(null, i2, false);
        nqb nqbVar = new nqb(gq4.a(M0), 15.33f, ol.o());
        nqbVar.q(gq4Var);
        nqbVar.a.setColor(p1);
        gq4Var.f = nqbVar;
        CharSequence a = gq4.a(spannableStringBuilder);
        nqb nqbVar2 = new nqb(a, 15.33f, ol.o());
        nqbVar2.q(gq4Var);
        TextPaint textPaint3 = nqbVar2.a;
        textPaint3.setColor(w0);
        gq4Var.h = nqbVar2;
        nqbVar2.p(t87.B5(sx3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        nqbVar2.n(z2 ? 26 : 0);
        nqb nqbVar3 = new nqb(gq4.a(M02), 15.33f, ol.o());
        nqbVar3.q(gq4Var);
        nqbVar3.a.setColor(p1);
        gq4Var.n = nqbVar3;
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
        gq4Var.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, ol.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        gq4Var.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = gq4Var;
        addView(gq4Var, tye.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        nm nmVar = new nm(context);
        this.d = nmVar;
        int i3 = xtb.G6;
        vub.X(nmVar, i3, null);
        nmVar.setTextSize(1, 20.0f);
        nmVar.setTypeface(ol.o());
        nmVar.setGravity(17);
        nmVar.setLineSpacing(ol.M(-1.0f), 1.0f);
        CharSequence n = sx3.n(new SpannableStringBuilder(charSequence), nmVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = t87.C5(n, arrayList, nmVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        nmVar.setText(iq4Var.E0());
        nmVar.setCacheType(z2 ? 26 : 0);
        nmVar.setEmojiColor(xtb.v0(xtb.Fi, iq4Var.H0));
        addView(nmVar, tye.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        nm nmVar2 = new nm(context);
        this.e = nmVar2;
        vub.X(nmVar2, i3, null);
        nmVar2.setTextSize(1, 14.0f);
        nmVar2.setLines(2);
        nmVar2.setGravity(17);
        nmVar2.setLineSpacing(0.0f, 1.15f);
        addView(nmVar2, tye.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        iq4 iq4Var = this.f;
        ArrayList arrayList = iq4Var.X1;
        boolean z = iq4Var.S1;
        CharSequence charSequence = this.b;
        nm nmVar = this.e;
        if (z) {
            nmVar.setText(ol.S2(pf6.V(null, null, 2131750589, charSequence)));
            return;
        }
        if (!this.a) {
            if (arrayList == null || arrayList.isEmpty()) {
                nmVar.setText(ol.S2(pf6.V(null, null, 2131750593, charSequence)));
                return;
            } else {
                nmVar.setText(ol.S2(pf6.V(null, null, 2131750594, charSequence)));
                return;
            }
        }
        int size = arrayList != null ? arrayList.size() : 0;
        gq4 gq4Var = this.c;
        gq4Var.F.t(size > 0 ? dn9.k(size, "+") : "", false, true);
        gq4Var.invalidate();
        if (arrayList == null || arrayList.isEmpty()) {
            nmVar.setText(ol.S2(pf6.V(null, null, 2131750593, charSequence)));
        } else {
            nmVar.setText(ol.S2(pf6.F("FolderLinkSubtitleChats", arrayList != null ? arrayList.size() : 0, charSequence)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(172.0f), TLObject.FLAG_30));
    }

    @Override // ptb
    public final void updateColors() {
        try {
            nm nmVar = this.d;
            if (nmVar != null) {
                int i = xtb.Fi;
                iq4 iq4Var = this.f;
                int i2 = iq4.w2;
                nmVar.setEmojiColor(xtb.v0(i, iq4Var.H0));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
