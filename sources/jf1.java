// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jf1 extends hpd {
    public final ArrayList G0;
    public grb H0;
    public boolean I0;
    public boolean J0;
    public boolean K0;
    public int L0;
    public hf1 M0;
    public gf1 N0;
    public qhe O0;
    public qhe P0;
    public final o1 Q0;
    public if1 R0;
    public float S0;

    public jf1(Context context, PointF pointF, int i, l0c l0cVar) {
        super(context, pointF, i, "", l0cVar, 3);
        this.G0 = new ArrayList();
        this.Q0 = new o1(this, (byte) 15);
        this.S0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new d7(this, (byte) 5));
    }

    public static void v(c14 c14Var, int i) {
        if (i != 3) {
            c14Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        } else {
            float textSize = c14Var.getTextSize();
            c14Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, TLObject.FLAG_31);
        }
    }

    public float getLineWidth() {
        return (this.L0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<grb> getSegments() {
        return this.G0;
    }

    @Override // hpd
    public float getSelectionWidth() {
        float f = this.S0;
        return f >= 0.0f ? f : super.getSelectionWidth();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        o1 o1Var = this.Q0;
        removeCallbacks(o1Var);
        postOnAnimation(o1Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.Q0);
        super.onDetachedFromWindow();
    }

    @Override // hpd
    public final void q() {
        if (!this.J0) {
            this.J0 = true;
            getEditText().setSpokenWords(null);
            qhe qheVar = this.O0;
            if (qheVar != null) {
                qheVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override // hpd
    public final void r() {
        super.r();
        if (this.J0) {
            this.J0 = false;
            qhe qheVar = this.O0;
            if (qheVar != null) {
                qheVar.a(Boolean.FALSE);
            }
            z();
        }
    }

    @Override // hpd
    public final void s() {
        super.s();
        if (getEditText() != null) {
            v(getEditText(), getType());
        }
    }

    @Override // hpd
    public void setBaseFontSize(int i) {
        super.setBaseFontSize(i);
        v(getEditText(), getType());
    }

    public void setLoading(boolean z) {
        if (this.I0 == z) {
            return;
        }
        this.I0 = z;
        t();
    }

    @Override // hpd
    public void setMaxWidth(int i) {
        this.L0 = i;
        super.setMaxWidth(i);
    }

    public void setOnEditing(qhe qheVar) {
        this.O0 = qheVar;
    }

    public void setOnSeek(qhe qheVar) {
        this.P0 = qheVar;
    }

    public void setPendingProvider(gf1 gf1Var) {
        this.N0 = gf1Var;
    }

    public void setPositionProvider(hf1 hf1Var) {
        this.M0 = hf1Var;
    }

    public void setRangeProvider(if1 if1Var) {
        this.R0 = if1Var;
    }

    public void setSegments(ArrayList<grb> arrayList) {
        ArrayList<grb> arrayList2 = this.G0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        grb grbVar = this.H0;
        if (grbVar != null && !arrayList2.contains(grbVar) && !this.J0) {
            this.H0 = null;
        }
        z();
    }

    public void setSelectionWidth(float f) {
        if (this.S0 == f) {
            return;
        }
        this.S0 = f;
        m();
    }

    @Override // hpd
    public final void t() {
        c14 editText = getEditText();
        if (editText == null) {
            return;
        }
        if (!this.I0 || editText.getText().length() > 0) {
            editText.setHint((CharSequence) null);
        } else {
            editText.setHint("…");
            editText.setHintTextColor(-1711276033);
        }
    }

    public final void u(long j, long j2, String str, int[] iArr) {
        grb grbVar = new grb();
        grbVar.a = j;
        grbVar.b = j2;
        grbVar.c = str;
        grbVar.d = iArr;
        grbVar.e = true;
        this.G0.add(grbVar);
    }

    public final grb w(int i) {
        int i2;
        grb grbVar = this.H0;
        ArrayList arrayList = this.G0;
        int indexOf = grbVar == null ? -1 : arrayList.indexOf(grbVar);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        grb grbVar2 = (grb) arrayList.get(i2);
        if1 if1Var = this.R0;
        if (if1Var != null) {
            long v0 = ((ef1) ((mgf) if1Var).b).a.v0();
            long a0 = ((ef1) ((mgf) this.R0).b).a.a0();
            if (grbVar2.b <= v0) {
                return null;
            }
            if (a0 > v0 && grbVar2.a >= a0) {
                return null;
            }
        }
        return grbVar2;
    }

    public final CharSequence x(int i) {
        grb w = this.J0 ? w(i) : null;
        if (w == null) {
            return null;
        }
        CharSequence charSequence = w.c;
        return charSequence == null ? "" : charSequence;
    }

    public final void y(int i, int i2, ArrayList arrayList) {
        float f;
        float f2;
        float f3;
        jf1 jf1Var = this;
        int i3 = i;
        ArrayList arrayList2 = jf1Var.G0;
        if (arrayList2.isEmpty() || i3 <= 0 || i2 <= 0) {
            return;
        }
        c14 c14Var = new c14(jf1Var.getContext());
        c14Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        int i4 = 0;
        c14Var.setBackgroundColor(0);
        c14Var.setPadding(an.M(7.0f), an.M(7.0f), an.M(7.0f), an.M(7.0f));
        Typeface b = jf1Var.getTypeface() != null ? jf1Var.getTypeface().b() : null;
        if (b != null) {
            c14Var.setTypeface(b);
        }
        c14Var.setTextSize(0, jf1Var.getTextSize());
        c14Var.setBreakStrategy(0);
        if (jf1Var.getType() != 3) {
            c14Var.setFrameColor(-16777216);
        }
        c14Var.setHorizontallyScrolling(false);
        c14Var.setMaxLines(3);
        int i5 = jf1Var.L0;
        if (i5 > 0) {
            c14Var.setMaxWidth(i5);
        }
        float f4 = 2.0f;
        float width = (jf1Var.getWidth() / 2.0f) + jf1Var.getX();
        float height = (jf1Var.getHeight() / 2.0f) + jf1Var.getY();
        float scaleX = jf1Var.getScaleX();
        int i6 = 0;
        while (i6 < arrayList2.size()) {
            grb grbVar = (grb) arrayList2.get(i6);
            CharSequence charSequence = grbVar.c;
            String charSequence2 = charSequence == null ? "" : charSequence.toString();
            if (charSequence2.trim().isEmpty()) {
                f = width;
            } else {
                f = width;
                if (grbVar.b > grbVar.a) {
                    c14Var.setText(charSequence2);
                    int i7 = jf1Var.L0;
                    c14Var.measure(i7 > 0 ? View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_31) : i4, i4);
                    int measuredWidth = c14Var.getMeasuredWidth() + 1;
                    int measuredHeight = c14Var.getMeasuredHeight();
                    if (measuredWidth > 0 && measuredHeight > 0) {
                        qje qjeVar = new qje();
                        qjeVar.a = (byte) 11;
                        f2 = f4;
                        f3 = height;
                        qjeVar.V = grbVar.a;
                        qjeVar.W = grbVar.b;
                        int[] iArr = grbVar.d;
                        qjeVar.X = iArr == null ? null : (int[]) iArr.clone();
                        qjeVar.j = charSequence2;
                        qjeVar.b = (byte) jf1Var.getType();
                        qjeVar.l = jf1Var.getSwatch().a;
                        qjeVar.m = jf1Var.getTextSize();
                        qjeVar.n = jf1Var.getTypeface();
                        qjeVar.p = jf1Var.getAlign();
                        qjeVar.q = measuredWidth;
                        qjeVar.r = measuredHeight;
                        float f5 = measuredWidth;
                        float f6 = f5 * scaleX;
                        float f7 = i3;
                        qjeVar.f = f6 / f7;
                        float f8 = measuredHeight;
                        float f9 = f8 * scaleX;
                        float f10 = i2;
                        qjeVar.g = f9 / f10;
                        qjeVar.c = (f - (f6 / f2)) / f7;
                        qjeVar.d = (f3 - (f9 / f2)) / f10;
                        qjeVar.e = (float) ((-jf1Var.getRotation()) * 0.017453292519943295d);
                        qjeVar.y = f / f7;
                        qjeVar.z = f3 / f10;
                        qjeVar.w = f5 / f7;
                        qjeVar.x = f8 / f10;
                        qjeVar.v = scaleX;
                        arrayList.add(qjeVar);
                        i6++;
                        jf1Var = this;
                        i3 = i;
                        f4 = f2;
                        width = f;
                        height = f3;
                        i4 = 0;
                    }
                }
            }
            f2 = f4;
            f3 = height;
            i6++;
            jf1Var = this;
            i3 = i;
            f4 = f2;
            width = f;
            height = f3;
            i4 = 0;
        }
    }

    public final void z() {
        hf1 hf1Var;
        grb grbVar;
        CharSequence charSequence;
        if (this.J0 || (hf1Var = this.M0) == null || this.s) {
            return;
        }
        long j = hf1Var.get();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.G0;
            if (i >= arrayList.size()) {
                grbVar = null;
                break;
            }
            grbVar = (grb) arrayList.get(i);
            if (j >= grbVar.a && j < grbVar.b) {
                break;
            } else {
                i++;
            }
        }
        gf1 gf1Var = this.N0;
        if (gf1Var != null) {
            setLoading(grbVar == null && ((jrb) ((ue1) gf1Var).b).m(j));
        }
        if (grbVar == null || (charSequence = grbVar.c) == null) {
            charSequence = "";
        }
        if (grbVar != this.H0 || !TextUtils.equals(charSequence, getText())) {
            this.H0 = grbVar;
            this.K0 = true;
            setText(charSequence);
            this.K0 = false;
        }
        getEditText().setSpokenWords(grbVar != null ? grbVar.d : null);
        getEditText().B(j);
    }
}
