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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fw4 extends FrameLayout implements ypd {
    public final boolean a;
    public final CharSequence b;
    public final ew4 c;
    public final zn d;
    public final zn e;
    public final /* synthetic */ gw4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw4(gw4 gw4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        this.f = gw4Var;
        this.a = z;
        String M0 = oo6.M0(2131750569, null);
        String M02 = oo6.M0(2131750568, null);
        CharSequence spannableStringBuilder = charSequence == null ? "" : new SpannableStringBuilder(charSequence);
        ew4 ew4Var = new ew4(context);
        TextPaint textPaint = new TextPaint(1);
        ew4Var.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        ew4Var.b = textPaint2;
        Paint paint = new Paint(1);
        ew4Var.c = paint;
        ew4Var.d = new Path();
        float[] fArr = new float[8];
        ew4Var.e = fArr;
        Paint paint2 = new Paint(1);
        ew4Var.w = paint2;
        Paint paint3 = new Paint(1);
        ew4Var.x = paint3;
        ew4Var.y = new Matrix();
        ew4Var.H = new Matrix();
        int i = fqd.ni;
        textPaint.setColor(fqd.q1(0.8f, fqd.v0(null, i, false)));
        dd9.o(textPaint, an.M(15.33f));
        int i2 = fqd.i6;
        textPaint2.setColor(fqd.v0(null, i2, false));
        dd9.o(textPaint2, an.M(17.0f));
        paint.setColor(fqd.v0(null, fqd.Ci, false));
        hp hpVar = new hp(false, true, true);
        ew4Var.I = hpVar;
        hpVar.n(0.3f, 250L, c93.h);
        hpVar.setCallback(ew4Var);
        hpVar.w(an.M(11.66f));
        hpVar.u(fqd.v0(null, fqd.X5, false));
        hpVar.x(an.o());
        hpVar.b = 1;
        int q1 = fqd.q1(0.8f, fqd.v0(null, i, false));
        int v0 = fqd.v0(null, i2, false);
        vmd vmdVar = new vmd(ew4.a(M0), 15.33f, an.o());
        vmdVar.q(ew4Var);
        vmdVar.a.setColor(q1);
        ew4Var.f = vmdVar;
        CharSequence a = ew4.a(spannableStringBuilder);
        vmd vmdVar2 = new vmd(a, 15.33f, an.o());
        vmdVar2.q(ew4Var);
        TextPaint textPaint3 = vmdVar2.a;
        textPaint3.setColor(v0);
        ew4Var.h = vmdVar2;
        vmdVar2.p(hh7.O5(o24.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        vmdVar2.n(z2 ? 26 : 0);
        vmd vmdVar3 = new vmd(ew4.a(M02), 15.33f, an.o());
        vmdVar3.q(ew4Var);
        vmdVar3.a.setColor(q1);
        ew4Var.n = vmdVar3;
        float M = an.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = an.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, an.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        ew4Var.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, an.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        ew4Var.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = ew4Var;
        addView(ew4Var, hyg.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        zn znVar = new zn(context);
        this.d = znVar;
        int i3 = fqd.A6;
        hrd.X(znVar, i3, null);
        znVar.setTextSize(1, 20.0f);
        znVar.setTypeface(an.o());
        znVar.setGravity(17);
        znVar.setLineSpacing(an.M(-1.0f), 1.0f);
        CharSequence n = o24.n(new SpannableStringBuilder(charSequence), znVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = hh7.P5(n, arrayList, znVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        znVar.setText(gw4Var.F0());
        znVar.setCacheType(z2 ? 26 : 0);
        znVar.setEmojiColor(fqd.u0(fqd.xi, gw4Var.K0));
        addView(znVar, hyg.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        zn znVar2 = new zn(context);
        this.e = znVar2;
        hrd.X(znVar2, i3, null);
        znVar2.setTextSize(1, 14.0f);
        znVar2.setLines(2);
        znVar2.setGravity(17);
        znVar2.setLineSpacing(0.0f, 1.15f);
        addView(znVar2, hyg.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        gw4 gw4Var = this.f;
        ArrayList arrayList = gw4Var.a2;
        boolean z = gw4Var.V1;
        CharSequence charSequence = this.b;
        zn znVar = this.e;
        if (z) {
            znVar.setText(an.W2(oo6.V(null, null, 2131750555, charSequence)));
            return;
        }
        if (!this.a) {
            if (arrayList == null || arrayList.isEmpty()) {
                znVar.setText(an.W2(oo6.V(null, null, 2131750559, charSequence)));
                return;
            } else {
                znVar.setText(an.W2(oo6.V(null, null, 2131750560, charSequence)));
                return;
            }
        }
        int size = arrayList != null ? arrayList.size() : 0;
        ew4 ew4Var = this.c;
        ew4Var.I.t(size > 0 ? uwb.i(size, "+") : "", false, true);
        ew4Var.invalidate();
        if (arrayList == null || arrayList.isEmpty()) {
            znVar.setText(an.W2(oo6.V(null, null, 2131750559, charSequence)));
        } else {
            znVar.setText(an.W2(oo6.F("FolderLinkSubtitleChats", arrayList != null ? arrayList.size() : 0, charSequence)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(172.0f), TLObject.FLAG_30));
    }

    @Override // ypd
    public final void updateColors() {
        try {
            zn znVar = this.d;
            if (znVar != null) {
                int i = fqd.xi;
                gw4 gw4Var = this.f;
                int i2 = gw4.z2;
                znVar.setEmojiColor(fqd.u0(i, gw4Var.K0));
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
