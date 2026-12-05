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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qq4 extends FrameLayout implements evb {
    public final boolean a;
    public final CharSequence b;
    public final pq4 c;
    public final om d;
    public final om e;
    public final /* synthetic */ rq4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qq4(rq4 rq4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        this.f = rq4Var;
        this.a = z;
        String M0 = ag6.M0(2131750603, null);
        String M02 = ag6.M0(2131750602, null);
        CharSequence spannableStringBuilder = charSequence == null ? "" : new SpannableStringBuilder(charSequence);
        pq4 pq4Var = new pq4(context);
        TextPaint textPaint = new TextPaint(1);
        pq4Var.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        pq4Var.b = textPaint2;
        Paint paint = new Paint(1);
        pq4Var.c = paint;
        pq4Var.d = new Path();
        float[] fArr = new float[8];
        pq4Var.e = fArr;
        Paint paint2 = new Paint(1);
        pq4Var.w = paint2;
        Paint paint3 = new Paint(1);
        pq4Var.x = paint3;
        pq4Var.y = new Matrix();
        pq4Var.E = new Matrix();
        int i = lvb.vi;
        textPaint.setColor(lvb.p1(0.8f, lvb.w0(null, i, false)));
        io9.o(textPaint, pl.M(15.33f));
        int i2 = lvb.o6;
        textPaint2.setColor(lvb.w0(null, i2, false));
        io9.o(textPaint2, pl.M(17.0f));
        paint.setColor(lvb.w0(null, lvb.Ki, false));
        un unVar = new un(false, true, true);
        pq4Var.F = unVar;
        unVar.n(0.3f, 250L, j63.h);
        unVar.setCallback(pq4Var);
        unVar.w(pl.M(11.66f));
        unVar.u(lvb.w0(null, lvb.d6, false));
        unVar.x(pl.o());
        unVar.b = 1;
        int p1 = lvb.p1(0.8f, lvb.w0(null, i, false));
        int w0 = lvb.w0(null, i2, false);
        asb asbVar = new asb(pq4.a(M0), 15.33f, pl.o());
        asbVar.q(pq4Var);
        asbVar.a.setColor(p1);
        pq4Var.f = asbVar;
        CharSequence a = pq4.a(spannableStringBuilder);
        asb asbVar2 = new asb(a, 15.33f, pl.o());
        asbVar2.q(pq4Var);
        TextPaint textPaint3 = asbVar2.a;
        textPaint3.setColor(w0);
        pq4Var.h = asbVar2;
        asbVar2.p(e97.C5(ux3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        asbVar2.n(z2 ? 26 : 0);
        asb asbVar3 = new asb(pq4.a(M02), 15.33f, pl.o());
        asbVar3.q(pq4Var);
        asbVar3.a.setColor(p1);
        pq4Var.n = asbVar3;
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
        pq4Var.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, pl.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        pq4Var.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = pq4Var;
        addView(pq4Var, j0f.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        om omVar = new om(context);
        this.d = omVar;
        int i3 = lvb.G6;
        jwb.X(omVar, i3, null);
        omVar.setTextSize(1, 20.0f);
        omVar.setTypeface(pl.o());
        omVar.setGravity(17);
        omVar.setLineSpacing(pl.M(-1.0f), 1.0f);
        CharSequence n = ux3.n(new SpannableStringBuilder(charSequence), omVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = e97.D5(n, arrayList, omVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        omVar.setText(rq4Var.E0());
        omVar.setCacheType(z2 ? 26 : 0);
        omVar.setEmojiColor(lvb.v0(lvb.Fi, rq4Var.H0));
        addView(omVar, j0f.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        om omVar2 = new om(context);
        this.e = omVar2;
        jwb.X(omVar2, i3, null);
        omVar2.setTextSize(1, 14.0f);
        omVar2.setLines(2);
        omVar2.setGravity(17);
        omVar2.setLineSpacing(0.0f, 1.15f);
        addView(omVar2, j0f.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        rq4 rq4Var = this.f;
        ArrayList arrayList = rq4Var.X1;
        boolean z = rq4Var.S1;
        CharSequence charSequence = this.b;
        om omVar = this.e;
        if (z) {
            omVar.setText(pl.T2(ag6.V(null, null, 2131750589, charSequence)));
            return;
        }
        if (!this.a) {
            if (arrayList == null || arrayList.isEmpty()) {
                omVar.setText(pl.T2(ag6.V(null, null, 2131750593, charSequence)));
                return;
            } else {
                omVar.setText(pl.T2(ag6.V(null, null, 2131750594, charSequence)));
                return;
            }
        }
        int size = arrayList != null ? arrayList.size() : 0;
        pq4 pq4Var = this.c;
        pq4Var.F.t(size > 0 ? io9.j(size, "+") : "", false, true);
        pq4Var.invalidate();
        if (arrayList == null || arrayList.isEmpty()) {
            omVar.setText(pl.T2(ag6.V(null, null, 2131750593, charSequence)));
        } else {
            omVar.setText(pl.T2(ag6.F("FolderLinkSubtitleChats", arrayList != null ? arrayList.size() : 0, charSequence)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(172.0f), TLObject.FLAG_30));
    }

    @Override // evb
    public final void updateColors() {
        try {
            om omVar = this.d;
            if (omVar != null) {
                int i = lvb.Fi;
                rq4 rq4Var = this.f;
                int i2 = rq4.w2;
                omVar.setEmojiColor(lvb.v0(i, rq4Var.H0));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
