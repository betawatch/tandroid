// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pf1 extends d6c {
    public final ArrayList G0;
    public nrb H0;
    public boolean I0;
    public boolean J0;
    public boolean K0;
    public int L0;
    public nf1 M0;
    public mf1 N0;
    public kyc O0;
    public kyc P0;
    public final o1 Q0;
    public of1 R0;
    public float S0;

    public pf1(Context context, PointF pointF, int i, s0c s0cVar) {
        super(context, pointF, i, "", s0cVar, 3);
        this.G0 = new ArrayList();
        this.Q0 = new o1(this, (byte) 15);
        this.S0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new d7(this, (byte) 5));
    }

    public static void v(h14 h14Var, int i) {
        if (i != 3) {
            h14Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        } else {
            float textSize = h14Var.getTextSize();
            h14Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, TLObject.FLAG_31);
        }
    }

    public float getLineWidth() {
        return (this.L0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<nrb> getSegments() {
        return this.G0;
    }

    @Override // d6c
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

    @Override // d6c
    public final void q() {
        if (!this.J0) {
            this.J0 = true;
            getEditText().setSpokenWords(null);
            kyc kycVar = this.O0;
            if (kycVar != null) {
                kycVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override // d6c
    public final void r() {
        super.r();
        if (this.J0) {
            this.J0 = false;
            kyc kycVar = this.O0;
            if (kycVar != null) {
                kycVar.a(Boolean.FALSE);
            }
            z();
        }
    }

    @Override // d6c
    public final void s() {
        super.s();
        if (getEditText() != null) {
            v(getEditText(), getType());
        }
    }

    @Override // d6c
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

    @Override // d6c
    public void setMaxWidth(int i) {
        this.L0 = i;
        super.setMaxWidth(i);
    }

    public void setOnEditing(kyc kycVar) {
        this.O0 = kycVar;
    }

    public void setOnSeek(kyc kycVar) {
        this.P0 = kycVar;
    }

    public void setPendingProvider(mf1 mf1Var) {
        this.N0 = mf1Var;
    }

    public void setPositionProvider(nf1 nf1Var) {
        this.M0 = nf1Var;
    }

    public void setRangeProvider(of1 of1Var) {
        this.R0 = of1Var;
    }

    public void setSegments(ArrayList<nrb> arrayList) {
        ArrayList<nrb> arrayList2 = this.G0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        nrb nrbVar = this.H0;
        if (nrbVar != null && !arrayList2.contains(nrbVar) && !this.J0) {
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

    @Override // d6c
    public final void t() {
        h14 editText = getEditText();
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
        nrb nrbVar = new nrb();
        nrbVar.a = j;
        nrbVar.b = j2;
        nrbVar.c = str;
        nrbVar.d = iArr;
        nrbVar.e = true;
        this.G0.add(nrbVar);
    }

    public final nrb w(int i) {
        int i2;
        nrb nrbVar = this.H0;
        ArrayList arrayList = this.G0;
        int indexOf = nrbVar == null ? -1 : arrayList.indexOf(nrbVar);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        nrb nrbVar2 = (nrb) arrayList.get(i2);
        of1 of1Var = this.R0;
        if (of1Var != null) {
            long k0 = ((kf1) ((fxd) of1Var).b).a.k0();
            long X = ((kf1) ((fxd) this.R0).b).a.X();
            if (nrbVar2.b <= k0) {
                return null;
            }
            if (X > k0 && nrbVar2.a >= X) {
                return null;
            }
        }
        return nrbVar2;
    }

    public final CharSequence x(int i) {
        nrb w = this.J0 ? w(i) : null;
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
        pf1 pf1Var = this;
        int i3 = i;
        ArrayList arrayList2 = pf1Var.G0;
        if (arrayList2.isEmpty() || i3 <= 0 || i2 <= 0) {
            return;
        }
        h14 h14Var = new h14(pf1Var.getContext());
        h14Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        int i4 = 0;
        h14Var.setBackgroundColor(0);
        h14Var.setPadding(cn.M(7.0f), cn.M(7.0f), cn.M(7.0f), cn.M(7.0f));
        Typeface b = pf1Var.getTypeface() != null ? pf1Var.getTypeface().b() : null;
        if (b != null) {
            h14Var.setTypeface(b);
        }
        h14Var.setTextSize(0, pf1Var.getTextSize());
        h14Var.setBreakStrategy(0);
        if (pf1Var.getType() != 3) {
            h14Var.setFrameColor(-16777216);
        }
        h14Var.setHorizontallyScrolling(false);
        h14Var.setMaxLines(3);
        int i5 = pf1Var.L0;
        if (i5 > 0) {
            h14Var.setMaxWidth(i5);
        }
        float f4 = 2.0f;
        float width = (pf1Var.getWidth() / 2.0f) + pf1Var.getX();
        float height = (pf1Var.getHeight() / 2.0f) + pf1Var.getY();
        float scaleX = pf1Var.getScaleX();
        int i6 = 0;
        while (i6 < arrayList2.size()) {
            nrb nrbVar = (nrb) arrayList2.get(i6);
            CharSequence charSequence = nrbVar.c;
            String charSequence2 = charSequence == null ? "" : charSequence.toString();
            if (charSequence2.trim().isEmpty()) {
                f = width;
            } else {
                f = width;
                if (nrbVar.b > nrbVar.a) {
                    h14Var.setText(charSequence2);
                    int i7 = pf1Var.L0;
                    h14Var.measure(i7 > 0 ? View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_31) : i4, i4);
                    int measuredWidth = h14Var.getMeasuredWidth() + 1;
                    int measuredHeight = h14Var.getMeasuredHeight();
                    if (measuredWidth > 0 && measuredHeight > 0) {
                        l0d l0dVar = new l0d();
                        l0dVar.a = (byte) 11;
                        f2 = f4;
                        f3 = height;
                        l0dVar.V = nrbVar.a;
                        l0dVar.W = nrbVar.b;
                        int[] iArr = nrbVar.d;
                        l0dVar.X = iArr == null ? null : (int[]) iArr.clone();
                        l0dVar.j = charSequence2;
                        l0dVar.b = (byte) pf1Var.getType();
                        l0dVar.l = pf1Var.getSwatch().a;
                        l0dVar.m = pf1Var.getTextSize();
                        l0dVar.n = pf1Var.getTypeface();
                        l0dVar.p = pf1Var.getAlign();
                        l0dVar.q = measuredWidth;
                        l0dVar.r = measuredHeight;
                        float f5 = measuredWidth;
                        float f6 = f5 * scaleX;
                        float f7 = i3;
                        l0dVar.f = f6 / f7;
                        float f8 = measuredHeight;
                        float f9 = f8 * scaleX;
                        float f10 = i2;
                        l0dVar.g = f9 / f10;
                        l0dVar.c = (f - (f6 / f2)) / f7;
                        l0dVar.d = (f3 - (f9 / f2)) / f10;
                        l0dVar.e = (float) ((-pf1Var.getRotation()) * 0.017453292519943295d);
                        l0dVar.y = f / f7;
                        l0dVar.z = f3 / f10;
                        l0dVar.w = f5 / f7;
                        l0dVar.x = f8 / f10;
                        l0dVar.v = scaleX;
                        arrayList.add(l0dVar);
                        i6++;
                        pf1Var = this;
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
            pf1Var = this;
            i3 = i;
            f4 = f2;
            width = f;
            height = f3;
            i4 = 0;
        }
    }

    public final void z() {
        nf1 nf1Var;
        nrb nrbVar;
        CharSequence charSequence;
        if (this.J0 || (nf1Var = this.M0) == null || this.s) {
            return;
        }
        long j = nf1Var.get();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.G0;
            if (i >= arrayList.size()) {
                nrbVar = null;
                break;
            }
            nrbVar = (nrb) arrayList.get(i);
            if (j >= nrbVar.a && j < nrbVar.b) {
                break;
            } else {
                i++;
            }
        }
        mf1 mf1Var = this.N0;
        if (mf1Var != null) {
            setLoading(nrbVar == null && ((qrb) ((af1) mf1Var).b).m(j));
        }
        if (nrbVar == null || (charSequence = nrbVar.c) == null) {
            charSequence = "";
        }
        if (nrbVar != this.H0 || !TextUtils.equals(charSequence, getText())) {
            this.H0 = nrbVar;
            this.K0 = true;
            setText(charSequence);
            this.K0 = false;
        }
        getEditText().setSpokenWords(nrbVar != null ? nrbVar.d : null);
        getEditText().B(j);
    }
}
