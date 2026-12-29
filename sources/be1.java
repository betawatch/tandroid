// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class be1 extends pje {
    public final ArrayList G0;
    public qhb H0;
    public boolean I0;
    public boolean J0;
    public boolean K0;
    public int L0;
    public zd1 M0;
    public yd1 N0;
    public ubf O0;
    public ubf P0;
    public final o1 Q0;
    public ae1 R0;
    public float S0;

    public be1(Context context, PointF pointF, int i, vqb vqbVar) {
        super(context, pointF, i, "", vqbVar, 3);
        this.G0 = new ArrayList();
        this.Q0 = new o1(this, (byte) 16);
        this.S0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new u(this, (byte) 7));
    }

    public static void v(by3 by3Var, int i) {
        if (i != 3) {
            by3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        } else {
            float textSize = by3Var.getTextSize();
            by3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, TLObject.FLAG_31);
        }
    }

    public float getLineWidth() {
        return (this.L0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<qhb> getSegments() {
        return this.G0;
    }

    @Override // pje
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

    @Override // pje
    public final void q() {
        if (!this.J0) {
            this.J0 = true;
            getEditText().setSpokenWords(null);
            ubf ubfVar = this.O0;
            if (ubfVar != null) {
                ubfVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override // pje
    public final void r() {
        super.r();
        if (this.J0) {
            this.J0 = false;
            ubf ubfVar = this.O0;
            if (ubfVar != null) {
                ubfVar.a(Boolean.FALSE);
            }
            z();
        }
    }

    @Override // pje
    public final void s() {
        super.s();
        if (getEditText() != null) {
            v(getEditText(), getType());
        }
    }

    @Override // pje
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

    @Override // pje
    public void setMaxWidth(int i) {
        this.L0 = i;
        super.setMaxWidth(i);
    }

    public void setOnEditing(ubf ubfVar) {
        this.O0 = ubfVar;
    }

    public void setOnSeek(ubf ubfVar) {
        this.P0 = ubfVar;
    }

    public void setPendingProvider(yd1 yd1Var) {
        this.N0 = yd1Var;
    }

    public void setPositionProvider(zd1 zd1Var) {
        this.M0 = zd1Var;
    }

    public void setRangeProvider(ae1 ae1Var) {
        this.R0 = ae1Var;
    }

    public void setSegments(ArrayList<qhb> arrayList) {
        ArrayList<qhb> arrayList2 = this.G0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        qhb qhbVar = this.H0;
        if (qhbVar != null && !arrayList2.contains(qhbVar) && !this.J0) {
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

    @Override // pje
    public final void t() {
        by3 editText = getEditText();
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
        qhb qhbVar = new qhb();
        qhbVar.a = j;
        qhbVar.b = j2;
        qhbVar.c = str;
        qhbVar.d = iArr;
        qhbVar.e = true;
        this.G0.add(qhbVar);
    }

    public final qhb w(int i) {
        int i2;
        qhb qhbVar = this.H0;
        ArrayList arrayList = this.G0;
        int indexOf = qhbVar == null ? -1 : arrayList.indexOf(qhbVar);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        qhb qhbVar2 = (qhb) arrayList.get(i2);
        ae1 ae1Var = this.R0;
        if (ae1Var != null) {
            long F0 = ((wd1) ((j75) ae1Var).b).a.F0();
            long o0 = ((wd1) ((j75) this.R0).b).a.o0();
            if (qhbVar2.b <= F0) {
                return null;
            }
            if (o0 > F0 && qhbVar2.a >= o0) {
                return null;
            }
        }
        return qhbVar2;
    }

    public final CharSequence x(int i) {
        qhb w = this.J0 ? w(i) : null;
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
        be1 be1Var = this;
        int i3 = i;
        ArrayList arrayList2 = be1Var.G0;
        if (arrayList2.isEmpty() || i3 <= 0 || i2 <= 0) {
            return;
        }
        by3 by3Var = new by3(be1Var.getContext());
        by3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        int i4 = 0;
        by3Var.setBackgroundColor(0);
        by3Var.setPadding(nm.M(7.0f), nm.M(7.0f), nm.M(7.0f), nm.M(7.0f));
        Typeface b = be1Var.getTypeface() != null ? be1Var.getTypeface().b() : null;
        if (b != null) {
            by3Var.setTypeface(b);
        }
        by3Var.setTextSize(0, be1Var.getTextSize());
        by3Var.setBreakStrategy(0);
        if (be1Var.getType() != 3) {
            by3Var.setFrameColor(-16777216);
        }
        by3Var.setHorizontallyScrolling(false);
        by3Var.setMaxLines(3);
        int i5 = be1Var.L0;
        if (i5 > 0) {
            by3Var.setMaxWidth(i5);
        }
        float f4 = 2.0f;
        float width = (be1Var.getWidth() / 2.0f) + be1Var.getX();
        float height = (be1Var.getHeight() / 2.0f) + be1Var.getY();
        float scaleX = be1Var.getScaleX();
        int i6 = 0;
        while (i6 < arrayList2.size()) {
            qhb qhbVar = (qhb) arrayList2.get(i6);
            CharSequence charSequence = qhbVar.c;
            String charSequence2 = charSequence == null ? "" : charSequence.toString();
            if (charSequence2.trim().isEmpty()) {
                f = width;
            } else {
                f = width;
                if (qhbVar.b > qhbVar.a) {
                    by3Var.setText(charSequence2);
                    int i7 = be1Var.L0;
                    by3Var.measure(i7 > 0 ? View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_31) : i4, i4);
                    int measuredWidth = by3Var.getMeasuredWidth() + 1;
                    int measuredHeight = by3Var.getMeasuredHeight();
                    if (measuredWidth > 0 && measuredHeight > 0) {
                        wdf wdfVar = new wdf();
                        wdfVar.a = (byte) 11;
                        f2 = f4;
                        f3 = height;
                        wdfVar.V = qhbVar.a;
                        wdfVar.W = qhbVar.b;
                        int[] iArr = qhbVar.d;
                        wdfVar.X = iArr == null ? null : (int[]) iArr.clone();
                        wdfVar.j = charSequence2;
                        wdfVar.b = (byte) be1Var.getType();
                        wdfVar.l = be1Var.getSwatch().a;
                        wdfVar.m = be1Var.getTextSize();
                        wdfVar.n = be1Var.getTypeface();
                        wdfVar.p = be1Var.getAlign();
                        wdfVar.q = measuredWidth;
                        wdfVar.r = measuredHeight;
                        float f5 = measuredWidth;
                        float f6 = f5 * scaleX;
                        float f7 = i3;
                        wdfVar.f = f6 / f7;
                        float f8 = measuredHeight;
                        float f9 = f8 * scaleX;
                        float f10 = i2;
                        wdfVar.g = f9 / f10;
                        wdfVar.c = (f - (f6 / f2)) / f7;
                        wdfVar.d = (f3 - (f9 / f2)) / f10;
                        wdfVar.e = (float) ((-be1Var.getRotation()) * 0.017453292519943295d);
                        wdfVar.y = f / f7;
                        wdfVar.z = f3 / f10;
                        wdfVar.w = f5 / f7;
                        wdfVar.x = f8 / f10;
                        wdfVar.v = scaleX;
                        arrayList.add(wdfVar);
                        i6++;
                        be1Var = this;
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
            be1Var = this;
            i3 = i;
            f4 = f2;
            width = f;
            height = f3;
            i4 = 0;
        }
    }

    public final void z() {
        zd1 zd1Var;
        qhb qhbVar;
        CharSequence charSequence;
        if (this.J0 || (zd1Var = this.M0) == null || this.s) {
            return;
        }
        long j = zd1Var.get();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.G0;
            if (i >= arrayList.size()) {
                qhbVar = null;
                break;
            }
            qhbVar = (qhb) arrayList.get(i);
            if (j >= qhbVar.a && j < qhbVar.b) {
                break;
            } else {
                i++;
            }
        }
        yd1 yd1Var = this.N0;
        if (yd1Var != null) {
            setLoading(qhbVar == null && ((uhb) ((md1) yd1Var).b).o(j));
        }
        if (qhbVar == null || (charSequence = qhbVar.c) == null) {
            charSequence = "";
        }
        if (qhbVar != this.H0 || !TextUtils.equals(charSequence, getText())) {
            this.H0 = qhbVar;
            this.K0 = true;
            setText(charSequence);
            this.K0 = false;
        }
        getEditText().setSpokenWords(qhbVar != null ? qhbVar.d : null);
        getEditText().B(j);
    }
}
