// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class if1 extends ynd {
    public final ArrayList G0;
    public hqb H0;
    public boolean I0;
    public boolean J0;
    public boolean K0;
    public int L0;
    public gf1 M0;
    public ff1 N0;
    public ege O0;
    public ege P0;
    public final o1 Q0;
    public hf1 R0;
    public float S0;

    public if1(Context context, PointF pointF, int i, ezb ezbVar) {
        super(context, pointF, i, "", ezbVar, 3);
        this.G0 = new ArrayList();
        this.Q0 = new o1(this, (byte) 15);
        this.S0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new d7(this, (byte) 5));
    }

    public static void v(b14 b14Var, int i) {
        if (i != 3) {
            b14Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        } else {
            float textSize = b14Var.getTextSize();
            b14Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, TLObject.FLAG_31);
        }
    }

    public float getLineWidth() {
        return (this.L0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<hqb> getSegments() {
        return this.G0;
    }

    @Override // ynd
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

    @Override // ynd
    public final void q() {
        if (!this.J0) {
            this.J0 = true;
            getEditText().setSpokenWords(null);
            ege egeVar = this.O0;
            if (egeVar != null) {
                egeVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override // ynd
    public final void r() {
        super.r();
        if (this.J0) {
            this.J0 = false;
            ege egeVar = this.O0;
            if (egeVar != null) {
                egeVar.a(Boolean.FALSE);
            }
            z();
        }
    }

    @Override // ynd
    public final void s() {
        super.s();
        if (getEditText() != null) {
            v(getEditText(), getType());
        }
    }

    @Override // ynd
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

    @Override // ynd
    public void setMaxWidth(int i) {
        this.L0 = i;
        super.setMaxWidth(i);
    }

    public void setOnEditing(ege egeVar) {
        this.O0 = egeVar;
    }

    public void setOnSeek(ege egeVar) {
        this.P0 = egeVar;
    }

    public void setPendingProvider(ff1 ff1Var) {
        this.N0 = ff1Var;
    }

    public void setPositionProvider(gf1 gf1Var) {
        this.M0 = gf1Var;
    }

    public void setRangeProvider(hf1 hf1Var) {
        this.R0 = hf1Var;
    }

    public void setSegments(ArrayList<hqb> arrayList) {
        ArrayList<hqb> arrayList2 = this.G0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        hqb hqbVar = this.H0;
        if (hqbVar != null && !arrayList2.contains(hqbVar) && !this.J0) {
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

    @Override // ynd
    public final void t() {
        b14 editText = getEditText();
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
        hqb hqbVar = new hqb();
        hqbVar.a = j;
        hqbVar.b = j2;
        hqbVar.c = str;
        hqbVar.d = iArr;
        hqbVar.e = true;
        this.G0.add(hqbVar);
    }

    public final hqb w(int i) {
        int i2;
        hqb hqbVar = this.H0;
        ArrayList arrayList = this.G0;
        int indexOf = hqbVar == null ? -1 : arrayList.indexOf(hqbVar);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        hqb hqbVar2 = (hqb) arrayList.get(i2);
        hf1 hf1Var = this.R0;
        if (hf1Var != null) {
            long x0 = ((df1) ((xef) hf1Var).b).a.x0();
            long a0 = ((df1) ((xef) this.R0).b).a.a0();
            if (hqbVar2.b <= x0) {
                return null;
            }
            if (a0 > x0 && hqbVar2.a >= a0) {
                return null;
            }
        }
        return hqbVar2;
    }

    public final CharSequence x(int i) {
        hqb w = this.J0 ? w(i) : null;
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
        if1 if1Var = this;
        int i3 = i;
        ArrayList arrayList2 = if1Var.G0;
        if (arrayList2.isEmpty() || i3 <= 0 || i2 <= 0) {
            return;
        }
        b14 b14Var = new b14(if1Var.getContext());
        b14Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        int i4 = 0;
        b14Var.setBackgroundColor(0);
        b14Var.setPadding(an.M(7.0f), an.M(7.0f), an.M(7.0f), an.M(7.0f));
        Typeface b = if1Var.getTypeface() != null ? if1Var.getTypeface().b() : null;
        if (b != null) {
            b14Var.setTypeface(b);
        }
        b14Var.setTextSize(0, if1Var.getTextSize());
        b14Var.setBreakStrategy(0);
        if (if1Var.getType() != 3) {
            b14Var.setFrameColor(-16777216);
        }
        b14Var.setHorizontallyScrolling(false);
        b14Var.setMaxLines(3);
        int i5 = if1Var.L0;
        if (i5 > 0) {
            b14Var.setMaxWidth(i5);
        }
        float f4 = 2.0f;
        float width = (if1Var.getWidth() / 2.0f) + if1Var.getX();
        float height = (if1Var.getHeight() / 2.0f) + if1Var.getY();
        float scaleX = if1Var.getScaleX();
        int i6 = 0;
        while (i6 < arrayList2.size()) {
            hqb hqbVar = (hqb) arrayList2.get(i6);
            CharSequence charSequence = hqbVar.c;
            String charSequence2 = charSequence == null ? "" : charSequence.toString();
            if (charSequence2.trim().isEmpty()) {
                f = width;
            } else {
                f = width;
                if (hqbVar.b > hqbVar.a) {
                    b14Var.setText(charSequence2);
                    int i7 = if1Var.L0;
                    b14Var.measure(i7 > 0 ? View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_31) : i4, i4);
                    int measuredWidth = b14Var.getMeasuredWidth() + 1;
                    int measuredHeight = b14Var.getMeasuredHeight();
                    if (measuredWidth > 0 && measuredHeight > 0) {
                        bie bieVar = new bie();
                        bieVar.a = (byte) 11;
                        f2 = f4;
                        f3 = height;
                        bieVar.V = hqbVar.a;
                        bieVar.W = hqbVar.b;
                        int[] iArr = hqbVar.d;
                        bieVar.X = iArr == null ? null : (int[]) iArr.clone();
                        bieVar.j = charSequence2;
                        bieVar.b = (byte) if1Var.getType();
                        bieVar.l = if1Var.getSwatch().a;
                        bieVar.m = if1Var.getTextSize();
                        bieVar.n = if1Var.getTypeface();
                        bieVar.p = if1Var.getAlign();
                        bieVar.q = measuredWidth;
                        bieVar.r = measuredHeight;
                        float f5 = measuredWidth;
                        float f6 = f5 * scaleX;
                        float f7 = i3;
                        bieVar.f = f6 / f7;
                        float f8 = measuredHeight;
                        float f9 = f8 * scaleX;
                        float f10 = i2;
                        bieVar.g = f9 / f10;
                        bieVar.c = (f - (f6 / f2)) / f7;
                        bieVar.d = (f3 - (f9 / f2)) / f10;
                        bieVar.e = (float) ((-if1Var.getRotation()) * 0.017453292519943295d);
                        bieVar.y = f / f7;
                        bieVar.z = f3 / f10;
                        bieVar.w = f5 / f7;
                        bieVar.x = f8 / f10;
                        bieVar.v = scaleX;
                        arrayList.add(bieVar);
                        i6++;
                        if1Var = this;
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
            if1Var = this;
            i3 = i;
            f4 = f2;
            width = f;
            height = f3;
            i4 = 0;
        }
    }

    public final void z() {
        gf1 gf1Var;
        hqb hqbVar;
        CharSequence charSequence;
        if (this.J0 || (gf1Var = this.M0) == null || this.s) {
            return;
        }
        long j = gf1Var.get();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.G0;
            if (i >= arrayList.size()) {
                hqbVar = null;
                break;
            }
            hqbVar = (hqb) arrayList.get(i);
            if (j >= hqbVar.a && j < hqbVar.b) {
                break;
            } else {
                i++;
            }
        }
        ff1 ff1Var = this.N0;
        if (ff1Var != null) {
            setLoading(hqbVar == null && ((kqb) ((te1) ff1Var).b).m(j));
        }
        if (hqbVar == null || (charSequence = hqbVar.c) == null) {
            charSequence = "";
        }
        if (hqbVar != this.H0 || !TextUtils.equals(charSequence, getText())) {
            this.H0 = hqbVar;
            this.K0 = true;
            setText(charSequence);
            this.K0 = false;
        }
        getEditText().setSpokenWords(hqbVar != null ? hqbVar.d : null);
        getEditText().B(j);
    }
}
