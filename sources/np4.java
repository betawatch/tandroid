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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class np4 extends FrameLayout implements xsb {
    public final boolean a;
    public final CharSequence b;
    public final mp4 c;
    public final fm d;
    public final fm e;
    public final /* synthetic */ op4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public np4(op4 op4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        this.f = op4Var;
        this.a = z;
        String M0 = ue6.M0(2131750603, null);
        String M02 = ue6.M0(2131750602, null);
        CharSequence spannableStringBuilder = charSequence == null ? "" : new SpannableStringBuilder(charSequence);
        mp4 mp4Var = new mp4(context);
        TextPaint textPaint = new TextPaint(1);
        mp4Var.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        mp4Var.b = textPaint2;
        Paint paint = new Paint(1);
        mp4Var.c = paint;
        mp4Var.d = new Path();
        float[] fArr = new float[8];
        mp4Var.e = fArr;
        Paint paint2 = new Paint(1);
        mp4Var.w = paint2;
        Paint paint3 = new Paint(1);
        mp4Var.x = paint3;
        mp4Var.y = new Matrix();
        mp4Var.E = new Matrix();
        int i = etb.vi;
        textPaint.setColor(etb.p1(0.8f, etb.w0(null, i, false)));
        nm9.o(textPaint, gl.M(15.33f));
        int i2 = etb.o6;
        textPaint2.setColor(etb.w0(null, i2, false));
        nm9.o(textPaint2, gl.M(17.0f));
        paint.setColor(etb.w0(null, etb.Ki, false));
        gn gnVar = new gn(false, true, true);
        mp4Var.F = gnVar;
        gnVar.n(0.3f, 250L, q53.h);
        gnVar.setCallback(mp4Var);
        gnVar.w(gl.M(11.66f));
        gnVar.u(etb.w0(null, etb.d6, false));
        gnVar.x(gl.o());
        gnVar.b = 1;
        int p1 = etb.p1(0.8f, etb.w0(null, i, false));
        int w0 = etb.w0(null, i2, false);
        upb upbVar = new upb(mp4.a(M0), 15.33f, gl.o());
        upbVar.q(mp4Var);
        upbVar.a.setColor(p1);
        mp4Var.f = upbVar;
        CharSequence a = mp4.a(spannableStringBuilder);
        upb upbVar2 = new upb(a, 15.33f, gl.o());
        upbVar2.q(mp4Var);
        TextPaint textPaint3 = upbVar2.a;
        textPaint3.setColor(w0);
        mp4Var.h = upbVar2;
        upbVar2.p(z77.A5(yw3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        upbVar2.n(z2 ? 26 : 0);
        upb upbVar3 = new upb(mp4.a(M02), 15.33f, gl.o());
        upbVar3.q(mp4Var);
        upbVar3.a.setColor(p1);
        mp4Var.n = upbVar3;
        float M = gl.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = gl.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, gl.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        mp4Var.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, gl.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        mp4Var.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = mp4Var;
        addView(mp4Var, vxe.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        fm fmVar = new fm(context);
        this.d = fmVar;
        int i3 = etb.G6;
        cub.X(fmVar, i3, null);
        fmVar.setTextSize(1, 20.0f);
        fmVar.setTypeface(gl.o());
        fmVar.setGravity(17);
        fmVar.setLineSpacing(gl.M(-1.0f), 1.0f);
        CharSequence n = yw3.n(new SpannableStringBuilder(charSequence), fmVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = z77.B5(n, arrayList, fmVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        fmVar.setText(op4Var.E0());
        fmVar.setCacheType(z2 ? 26 : 0);
        fmVar.setEmojiColor(etb.v0(etb.Fi, op4Var.H0));
        addView(fmVar, vxe.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        fm fmVar2 = new fm(context);
        this.e = fmVar2;
        cub.X(fmVar2, i3, null);
        fmVar2.setTextSize(1, 14.0f);
        fmVar2.setLines(2);
        fmVar2.setGravity(17);
        fmVar2.setLineSpacing(0.0f, 1.15f);
        addView(fmVar2, vxe.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        op4 op4Var = this.f;
        ArrayList arrayList = op4Var.X1;
        boolean z = op4Var.S1;
        CharSequence charSequence = this.b;
        fm fmVar = this.e;
        if (z) {
            fmVar.setText(gl.S2(ue6.V(null, null, 2131750589, charSequence)));
            return;
        }
        if (!this.a) {
            if (arrayList == null || arrayList.isEmpty()) {
                fmVar.setText(gl.S2(ue6.V(null, null, 2131750593, charSequence)));
                return;
            } else {
                fmVar.setText(gl.S2(ue6.V(null, null, 2131750594, charSequence)));
                return;
            }
        }
        int size = arrayList != null ? arrayList.size() : 0;
        mp4 mp4Var = this.c;
        mp4Var.F.t(size > 0 ? nm9.j(size, "+") : "", false, true);
        mp4Var.invalidate();
        if (arrayList == null || arrayList.isEmpty()) {
            fmVar.setText(gl.S2(ue6.V(null, null, 2131750593, charSequence)));
        } else {
            fmVar.setText(gl.S2(ue6.F("FolderLinkSubtitleChats", arrayList != null ? arrayList.size() : 0, charSequence)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(172.0f), TLObject.FLAG_30));
    }

    @Override // xsb
    public final void updateColors() {
        try {
            fm fmVar = this.d;
            if (fmVar != null) {
                int i = etb.Fi;
                op4 op4Var = this.f;
                int i2 = op4.w2;
                fmVar.setEmojiColor(etb.v0(i, op4Var.H0));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
