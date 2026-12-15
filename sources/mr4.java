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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class mr4 extends FrameLayout implements zxb {
    public final boolean a;
    public final CharSequence b;
    public final lr4 c;
    public final an d;
    public final an e;
    public final /* synthetic */ nr4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mr4(nr4 nr4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        this.f = nr4Var;
        this.a = z;
        String M0 = ki6.M0(2131750605, null);
        String M02 = ki6.M0(2131750604, null);
        CharSequence spannableStringBuilder = charSequence == null ? "" : new SpannableStringBuilder(charSequence);
        lr4 lr4Var = new lr4(context);
        TextPaint textPaint = new TextPaint(1);
        lr4Var.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        lr4Var.b = textPaint2;
        Paint paint = new Paint(1);
        lr4Var.c = paint;
        lr4Var.d = new Path();
        float[] fArr = new float[8];
        lr4Var.e = fArr;
        Paint paint2 = new Paint(1);
        lr4Var.w = paint2;
        Paint paint3 = new Paint(1);
        lr4Var.x = paint3;
        lr4Var.y = new Matrix();
        lr4Var.E = new Matrix();
        int i = gyb.ni;
        textPaint.setColor(gyb.p1(0.8f, gyb.v0(null, i, false)));
        ss9.o(textPaint, bm.M(15.33f));
        int i2 = gyb.i6;
        textPaint2.setColor(gyb.v0(null, i2, false));
        ss9.o(textPaint2, bm.M(17.0f));
        paint.setColor(gyb.v0(null, gyb.Ci, false));
        io ioVar = new io(false, true, true);
        lr4Var.F = ioVar;
        ioVar.n(0.3f, 250L, f73.h);
        ioVar.setCallback(lr4Var);
        ioVar.w(bm.M(11.66f));
        ioVar.u(gyb.v0(null, gyb.X5, false));
        ioVar.x(bm.o());
        ioVar.b = 1;
        int p1 = gyb.p1(0.8f, gyb.v0(null, i, false));
        int v0 = gyb.v0(null, i2, false);
        xub xubVar = new xub(lr4.a(M0), 15.33f, bm.o());
        xubVar.q(lr4Var);
        xubVar.a.setColor(p1);
        lr4Var.f = xubVar;
        CharSequence a = lr4.a(spannableStringBuilder);
        xub xubVar2 = new xub(a, 15.33f, bm.o());
        xubVar2.q(lr4Var);
        TextPaint textPaint3 = xubVar2.a;
        textPaint3.setColor(v0);
        lr4Var.h = xubVar2;
        xubVar2.p(db7.E5(ry3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        xubVar2.n(z2 ? 26 : 0);
        xub xubVar3 = new xub(lr4.a(M02), 15.33f, bm.o());
        xubVar3.q(lr4Var);
        xubVar3.a.setColor(p1);
        lr4Var.n = xubVar3;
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
        lr4Var.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, bm.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        lr4Var.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = lr4Var;
        addView(lr4Var, l3f.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        an anVar = new an(context);
        this.d = anVar;
        int i3 = gyb.A6;
        izb.X(anVar, i3, null);
        anVar.setTextSize(1, 20.0f);
        anVar.setTypeface(bm.o());
        anVar.setGravity(17);
        anVar.setLineSpacing(bm.M(-1.0f), 1.0f);
        CharSequence n = ry3.n(new SpannableStringBuilder(charSequence), anVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = db7.F5(n, arrayList, anVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        anVar.setText(nr4Var.E0());
        anVar.setCacheType(z2 ? 26 : 0);
        anVar.setEmojiColor(gyb.u0(gyb.xi, nr4Var.H0));
        addView(anVar, l3f.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        an anVar2 = new an(context);
        this.e = anVar2;
        izb.X(anVar2, i3, null);
        anVar2.setTextSize(1, 14.0f);
        anVar2.setLines(2);
        anVar2.setGravity(17);
        anVar2.setLineSpacing(0.0f, 1.15f);
        addView(anVar2, l3f.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        nr4 nr4Var = this.f;
        ArrayList arrayList = nr4Var.X1;
        boolean z = nr4Var.S1;
        CharSequence charSequence = this.b;
        an anVar = this.e;
        if (z) {
            anVar.setText(bm.U2(ki6.V(null, null, 2131750591, charSequence)));
            return;
        }
        if (!this.a) {
            if (arrayList == null || arrayList.isEmpty()) {
                anVar.setText(bm.U2(ki6.V(null, null, 2131750595, charSequence)));
                return;
            } else {
                anVar.setText(bm.U2(ki6.V(null, null, 2131750596, charSequence)));
                return;
            }
        }
        int size = arrayList != null ? arrayList.size() : 0;
        lr4 lr4Var = this.c;
        lr4Var.F.t(size > 0 ? ss9.j(size, "+") : "", false, true);
        lr4Var.invalidate();
        if (arrayList == null || arrayList.isEmpty()) {
            anVar.setText(bm.U2(ki6.V(null, null, 2131750595, charSequence)));
        } else {
            anVar.setText(bm.U2(ki6.F("FolderLinkSubtitleChats", arrayList != null ? arrayList.size() : 0, charSequence)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(172.0f), TLObject.FLAG_30));
    }

    @Override // zxb
    public final void updateColors() {
        try {
            an anVar = this.d;
            if (anVar != null) {
                int i = gyb.xi;
                nr4 nr4Var = this.f;
                int i2 = nr4.w2;
                anVar.setEmojiColor(gyb.u0(i, nr4Var.H0));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
