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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class jr4 extends FrameLayout implements oxb {
    public final boolean a;
    public final CharSequence b;
    public final ir4 c;
    public final an d;
    public final an e;
    public final /* synthetic */ kr4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr4(kr4 kr4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        this.f = kr4Var;
        this.a = z;
        String M0 = fi6.M0(2131750605, null);
        String M02 = fi6.M0(2131750604, null);
        CharSequence spannableStringBuilder = charSequence == null ? "" : new SpannableStringBuilder(charSequence);
        ir4 ir4Var = new ir4(context);
        TextPaint textPaint = new TextPaint(1);
        ir4Var.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        ir4Var.b = textPaint2;
        Paint paint = new Paint(1);
        ir4Var.c = paint;
        ir4Var.d = new Path();
        float[] fArr = new float[8];
        ir4Var.e = fArr;
        Paint paint2 = new Paint(1);
        ir4Var.w = paint2;
        Paint paint3 = new Paint(1);
        ir4Var.x = paint3;
        ir4Var.y = new Matrix();
        ir4Var.E = new Matrix();
        int i = vxb.ni;
        textPaint.setColor(vxb.p1(0.8f, vxb.v0(null, i, false)));
        ms9.o(textPaint, bm.M(15.33f));
        int i2 = vxb.i6;
        textPaint2.setColor(vxb.v0(null, i2, false));
        ms9.o(textPaint2, bm.M(17.0f));
        paint.setColor(vxb.v0(null, vxb.Ci, false));
        io ioVar = new io(false, true, true);
        ir4Var.F = ioVar;
        ioVar.n(0.3f, 250L, f73.h);
        ioVar.setCallback(ir4Var);
        ioVar.w(bm.M(11.66f));
        ioVar.u(vxb.v0(null, vxb.X5, false));
        ioVar.x(bm.o());
        ioVar.b = 1;
        int p1 = vxb.p1(0.8f, vxb.v0(null, i, false));
        int v0 = vxb.v0(null, i2, false);
        mub mubVar = new mub(ir4.a(M0), 15.33f, bm.o());
        mubVar.q(ir4Var);
        mubVar.a.setColor(p1);
        ir4Var.f = mubVar;
        CharSequence a = ir4.a(spannableStringBuilder);
        mub mubVar2 = new mub(a, 15.33f, bm.o());
        mubVar2.q(ir4Var);
        TextPaint textPaint3 = mubVar2.a;
        textPaint3.setColor(v0);
        ir4Var.h = mubVar2;
        mubVar2.p(xa7.E5(oy3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        mubVar2.n(z2 ? 26 : 0);
        mub mubVar3 = new mub(ir4.a(M02), 15.33f, bm.o());
        mubVar3.q(ir4Var);
        mubVar3.a.setColor(p1);
        ir4Var.n = mubVar3;
        float M = bm.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = bm.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, bm.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        ir4Var.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, bm.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        ir4Var.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = ir4Var;
        addView(ir4Var, x2f.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        an anVar = new an(context);
        this.d = anVar;
        int i3 = vxb.A6;
        xyb.X(anVar, i3, null);
        anVar.setTextSize(1, 20.0f);
        anVar.setTypeface(bm.o());
        anVar.setGravity(17);
        anVar.setLineSpacing(bm.M(-1.0f), 1.0f);
        CharSequence n = oy3.n(new SpannableStringBuilder(charSequence), anVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = xa7.F5(n, arrayList, anVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        anVar.setText(kr4Var.E0());
        anVar.setCacheType(z2 ? 26 : 0);
        anVar.setEmojiColor(vxb.u0(vxb.xi, kr4Var.H0));
        addView(anVar, x2f.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        an anVar2 = new an(context);
        this.e = anVar2;
        xyb.X(anVar2, i3, null);
        anVar2.setTextSize(1, 14.0f);
        anVar2.setLines(2);
        anVar2.setGravity(17);
        anVar2.setLineSpacing(0.0f, 1.15f);
        addView(anVar2, x2f.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        kr4 kr4Var = this.f;
        ArrayList arrayList = kr4Var.X1;
        boolean z = kr4Var.S1;
        CharSequence charSequence = this.b;
        an anVar = this.e;
        if (z) {
            anVar.setText(bm.U2(fi6.V(null, null, 2131750591, charSequence)));
            return;
        }
        if (!this.a) {
            if (arrayList == null || arrayList.isEmpty()) {
                anVar.setText(bm.U2(fi6.V(null, null, 2131750595, charSequence)));
                return;
            } else {
                anVar.setText(bm.U2(fi6.V(null, null, 2131750596, charSequence)));
                return;
            }
        }
        int size = arrayList != null ? arrayList.size() : 0;
        ir4 ir4Var = this.c;
        ir4Var.F.t(size > 0 ? ms9.j(size, "+") : "", false, true);
        ir4Var.invalidate();
        if (arrayList == null || arrayList.isEmpty()) {
            anVar.setText(bm.U2(fi6.V(null, null, 2131750595, charSequence)));
        } else {
            anVar.setText(bm.U2(fi6.F("FolderLinkSubtitleChats", arrayList != null ? arrayList.size() : 0, charSequence)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(172.0f), TLObject.FLAG_30));
    }

    @Override // oxb
    public final void updateColors() {
        try {
            an anVar = this.d;
            if (anVar != null) {
                int i = vxb.xi;
                kr4 kr4Var = this.f;
                int i2 = kr4.w2;
                anVar.setEmojiColor(vxb.u0(i, kr4Var.H0));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
