// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class pe1 extends b4c {
    public final ArrayList G0;
    public mpb H0;
    public boolean I0;
    public boolean J0;
    public boolean K0;
    public int L0;
    public ne1 M0;
    public me1 N0;
    public yvc O0;
    public yvc P0;
    public final o1 Q0;
    public oe1 R0;
    public float S0;

    public pe1(Context context, PointF pointF, int i, qyb qybVar) {
        super(context, pointF, i, "", qybVar, 3);
        this.G0 = new ArrayList();
        this.Q0 = new o1(this, (byte) 15);
        this.S0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new d7(this, (byte) 4));
    }

    public static void v(zz3 zz3Var, int i) {
        if (i != 3) {
            zz3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        } else {
            float textSize = zz3Var.getTextSize();
            zz3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, TLObject.FLAG_31);
        }
    }

    public float getLineWidth() {
        return (this.L0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<mpb> getSegments() {
        return this.G0;
    }

    @Override // b4c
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

    @Override // b4c
    public final void q() {
        if (!this.J0) {
            this.J0 = true;
            getEditText().setSpokenWords(null);
            yvc yvcVar = this.O0;
            if (yvcVar != null) {
                yvcVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override // b4c
    public final void r() {
        super.r();
        if (this.J0) {
            this.J0 = false;
            yvc yvcVar = this.O0;
            if (yvcVar != null) {
                yvcVar.a(Boolean.FALSE);
            }
            z();
        }
    }

    @Override // b4c
    public final void s() {
        super.s();
        if (getEditText() != null) {
            v(getEditText(), getType());
        }
    }

    @Override // b4c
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

    @Override // b4c
    public void setMaxWidth(int i) {
        this.L0 = i;
        super.setMaxWidth(i);
    }

    public void setOnEditing(yvc yvcVar) {
        this.O0 = yvcVar;
    }

    public void setOnSeek(yvc yvcVar) {
        this.P0 = yvcVar;
    }

    public void setPendingProvider(me1 me1Var) {
        this.N0 = me1Var;
    }

    public void setPositionProvider(ne1 ne1Var) {
        this.M0 = ne1Var;
    }

    public void setRangeProvider(oe1 oe1Var) {
        this.R0 = oe1Var;
    }

    public void setSegments(ArrayList<mpb> arrayList) {
        ArrayList<mpb> arrayList2 = this.G0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        mpb mpbVar = this.H0;
        if (mpbVar != null && !arrayList2.contains(mpbVar) && !this.J0) {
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

    @Override // b4c
    public final void t() {
        zz3 editText = getEditText();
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
        mpb mpbVar = new mpb();
        mpbVar.a = j;
        mpbVar.b = j2;
        mpbVar.c = str;
        mpbVar.d = iArr;
        mpbVar.e = true;
        this.G0.add(mpbVar);
    }

    public final mpb w(int i) {
        int i2;
        mpb mpbVar = this.H0;
        ArrayList arrayList = this.G0;
        int indexOf = mpbVar == null ? -1 : arrayList.indexOf(mpbVar);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        mpb mpbVar2 = (mpb) arrayList.get(i2);
        oe1 oe1Var = this.R0;
        if (oe1Var != null) {
            long m0 = ((ke1) ((sud) oe1Var).b).a.m0();
            long U = ((ke1) ((sud) this.R0).b).a.U();
            if (mpbVar2.b <= m0) {
                return null;
            }
            if (U > m0 && mpbVar2.a >= U) {
                return null;
            }
        }
        return mpbVar2;
    }

    public final CharSequence x(int i) {
        mpb w = this.J0 ? w(i) : null;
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
        pe1 pe1Var = this;
        int i3 = i;
        ArrayList arrayList2 = pe1Var.G0;
        if (arrayList2.isEmpty() || i3 <= 0 || i2 <= 0) {
            return;
        }
        zz3 zz3Var = new zz3(pe1Var.getContext());
        zz3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        int i4 = 0;
        zz3Var.setBackgroundColor(0);
        zz3Var.setPadding(cm.M(7.0f), cm.M(7.0f), cm.M(7.0f), cm.M(7.0f));
        Typeface b = pe1Var.getTypeface() != null ? pe1Var.getTypeface().b() : null;
        if (b != null) {
            zz3Var.setTypeface(b);
        }
        zz3Var.setTextSize(0, pe1Var.getTextSize());
        zz3Var.setBreakStrategy(0);
        if (pe1Var.getType() != 3) {
            zz3Var.setFrameColor(-16777216);
        }
        zz3Var.setHorizontallyScrolling(false);
        zz3Var.setMaxLines(3);
        int i5 = pe1Var.L0;
        if (i5 > 0) {
            zz3Var.setMaxWidth(i5);
        }
        float f4 = 2.0f;
        float width = (pe1Var.getWidth() / 2.0f) + pe1Var.getX();
        float height = (pe1Var.getHeight() / 2.0f) + pe1Var.getY();
        float scaleX = pe1Var.getScaleX();
        int i6 = 0;
        while (i6 < arrayList2.size()) {
            mpb mpbVar = (mpb) arrayList2.get(i6);
            CharSequence charSequence = mpbVar.c;
            String charSequence2 = charSequence == null ? "" : charSequence.toString();
            if (charSequence2.trim().isEmpty()) {
                f = width;
            } else {
                f = width;
                if (mpbVar.b > mpbVar.a) {
                    zz3Var.setText(charSequence2);
                    int i7 = pe1Var.L0;
                    zz3Var.measure(i7 > 0 ? View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_31) : i4, i4);
                    int measuredWidth = zz3Var.getMeasuredWidth() + 1;
                    int measuredHeight = zz3Var.getMeasuredHeight();
                    if (measuredWidth > 0 && measuredHeight > 0) {
                        zxc zxcVar = new zxc();
                        zxcVar.a = (byte) 11;
                        f2 = f4;
                        f3 = height;
                        zxcVar.V = mpbVar.a;
                        zxcVar.W = mpbVar.b;
                        int[] iArr = mpbVar.d;
                        zxcVar.X = iArr == null ? null : (int[]) iArr.clone();
                        zxcVar.j = charSequence2;
                        zxcVar.b = (byte) pe1Var.getType();
                        zxcVar.l = pe1Var.getSwatch().a;
                        zxcVar.m = pe1Var.getTextSize();
                        zxcVar.n = pe1Var.getTypeface();
                        zxcVar.p = pe1Var.getAlign();
                        zxcVar.q = measuredWidth;
                        zxcVar.r = measuredHeight;
                        float f5 = measuredWidth;
                        float f6 = f5 * scaleX;
                        float f7 = i3;
                        zxcVar.f = f6 / f7;
                        float f8 = measuredHeight;
                        float f9 = f8 * scaleX;
                        float f10 = i2;
                        zxcVar.g = f9 / f10;
                        zxcVar.c = (f - (f6 / f2)) / f7;
                        zxcVar.d = (f3 - (f9 / f2)) / f10;
                        zxcVar.e = (float) ((-pe1Var.getRotation()) * 0.017453292519943295d);
                        zxcVar.y = f / f7;
                        zxcVar.z = f3 / f10;
                        zxcVar.w = f5 / f7;
                        zxcVar.x = f8 / f10;
                        zxcVar.v = scaleX;
                        arrayList.add(zxcVar);
                        i6++;
                        pe1Var = this;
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
            pe1Var = this;
            i3 = i;
            f4 = f2;
            width = f;
            height = f3;
            i4 = 0;
        }
    }

    public final void z() {
        ne1 ne1Var;
        mpb mpbVar;
        CharSequence charSequence;
        boolean z;
        if (this.J0 || (ne1Var = this.M0) == null || this.s) {
            return;
        }
        long j = ne1Var.get();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.G0;
            if (i >= arrayList.size()) {
                mpbVar = null;
                break;
            }
            mpbVar = (mpb) arrayList.get(i);
            if (j >= mpbVar.a && j < mpbVar.b) {
                break;
            } else {
                i++;
            }
        }
        me1 me1Var = this.N0;
        if (me1Var != null) {
            if (mpbVar == null) {
                ppb ppbVar = (ppb) ((xh0) me1Var).b;
                if (ppbVar.y && !ppbVar.h && !ppbVar.k(ppb.b(j))) {
                    ppbVar.m();
                    z = true;
                    setLoading(z);
                }
            }
            z = false;
            setLoading(z);
        }
        if (mpbVar == null || (charSequence = mpbVar.c) == null) {
            charSequence = "";
        }
        if (mpbVar != this.H0 || !TextUtils.equals(charSequence, getText())) {
            this.H0 = mpbVar;
            this.K0 = true;
            setText(charSequence);
            this.K0 = false;
        }
        getEditText().setSpokenWords(mpbVar != null ? mpbVar.d : null);
        getEditText().B(j);
    }
}
