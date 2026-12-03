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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class iq4 extends FrameLayout implements ptb {
    public final boolean a;
    public final CharSequence b;
    public final hq4 c;
    public final om d;
    public final om e;
    public final /* synthetic */ jq4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iq4(jq4 jq4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        this.f = jq4Var;
        this.a = z;
        String M0 = qf6.M0(2131750603, null);
        String M02 = qf6.M0(2131750602, null);
        CharSequence spannableStringBuilder = charSequence == null ? "" : new SpannableStringBuilder(charSequence);
        hq4 hq4Var = new hq4(context);
        TextPaint textPaint = new TextPaint(1);
        hq4Var.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        hq4Var.b = textPaint2;
        Paint paint = new Paint(1);
        hq4Var.c = paint;
        hq4Var.d = new Path();
        float[] fArr = new float[8];
        hq4Var.e = fArr;
        Paint paint2 = new Paint(1);
        hq4Var.w = paint2;
        Paint paint3 = new Paint(1);
        hq4Var.x = paint3;
        hq4Var.y = new Matrix();
        hq4Var.E = new Matrix();
        int i = wtb.vi;
        textPaint.setColor(wtb.p1(0.8f, wtb.w0(null, i, false)));
        ep9.o(textPaint, pl.M(15.33f));
        int i2 = wtb.o6;
        textPaint2.setColor(wtb.w0(null, i2, false));
        ep9.o(textPaint2, pl.M(17.0f));
        paint.setColor(wtb.w0(null, wtb.Ki, false));
        un unVar = new un(false, true, true);
        hq4Var.F = unVar;
        unVar.n(0.3f, 250L, k63.h);
        unVar.setCallback(hq4Var);
        unVar.w(pl.M(11.66f));
        unVar.u(wtb.w0(null, wtb.d6, false));
        unVar.x(pl.o());
        unVar.b = 1;
        int p1 = wtb.p1(0.8f, wtb.w0(null, i, false));
        int w0 = wtb.w0(null, i2, false);
        nqb nqbVar = new nqb(hq4.a(M0), 15.33f, pl.o());
        nqbVar.q(hq4Var);
        nqbVar.a.setColor(p1);
        hq4Var.f = nqbVar;
        CharSequence a = hq4.a(spannableStringBuilder);
        nqb nqbVar2 = new nqb(a, 15.33f, pl.o());
        nqbVar2.q(hq4Var);
        TextPaint textPaint3 = nqbVar2.a;
        textPaint3.setColor(w0);
        hq4Var.h = nqbVar2;
        nqbVar2.p(u87.C5(tx3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        nqbVar2.n(z2 ? 26 : 0);
        nqb nqbVar3 = new nqb(hq4.a(M02), 15.33f, pl.o());
        nqbVar3.q(hq4Var);
        nqbVar3.a.setColor(p1);
        hq4Var.n = nqbVar3;
        float M = pl.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = pl.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, pl.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        hq4Var.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, pl.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        hq4Var.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = hq4Var;
        addView(hq4Var, sye.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        om omVar = new om(context);
        this.d = omVar;
        int i3 = wtb.G6;
        uub.X(omVar, i3, null);
        omVar.setTextSize(1, 20.0f);
        omVar.setTypeface(pl.o());
        omVar.setGravity(17);
        omVar.setLineSpacing(pl.M(-1.0f), 1.0f);
        CharSequence n = tx3.n(new SpannableStringBuilder(charSequence), omVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = u87.D5(n, arrayList, omVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        omVar.setText(jq4Var.E0());
        omVar.setCacheType(z2 ? 26 : 0);
        omVar.setEmojiColor(wtb.v0(wtb.Fi, jq4Var.H0));
        addView(omVar, sye.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        om omVar2 = new om(context);
        this.e = omVar2;
        uub.X(omVar2, i3, null);
        omVar2.setTextSize(1, 14.0f);
        omVar2.setLines(2);
        omVar2.setGravity(17);
        omVar2.setLineSpacing(0.0f, 1.15f);
        addView(omVar2, sye.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        jq4 jq4Var = this.f;
        ArrayList arrayList = jq4Var.X1;
        boolean z = jq4Var.S1;
        CharSequence charSequence = this.b;
        om omVar = this.e;
        if (z) {
            omVar.setText(pl.T2(qf6.V(null, null, 2131750589, charSequence)));
            return;
        }
        if (!this.a) {
            if (arrayList == null || arrayList.isEmpty()) {
                omVar.setText(pl.T2(qf6.V(null, null, 2131750593, charSequence)));
                return;
            } else {
                omVar.setText(pl.T2(qf6.V(null, null, 2131750594, charSequence)));
                return;
            }
        }
        int size = arrayList != null ? arrayList.size() : 0;
        hq4 hq4Var = this.c;
        hq4Var.F.t(size > 0 ? ep9.j(size, "+") : "", false, true);
        hq4Var.invalidate();
        if (arrayList == null || arrayList.isEmpty()) {
            omVar.setText(pl.T2(qf6.V(null, null, 2131750593, charSequence)));
        } else {
            omVar.setText(pl.T2(qf6.F("FolderLinkSubtitleChats", arrayList != null ? arrayList.size() : 0, charSequence)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(172.0f), TLObject.FLAG_30));
    }

    @Override // ptb
    public final void updateColors() {
        try {
            om omVar = this.d;
            if (omVar != null) {
                int i = wtb.Fi;
                jq4 jq4Var = this.f;
                int i2 = jq4.w2;
                omVar.setEmojiColor(wtb.v0(i, jq4Var.H0));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
