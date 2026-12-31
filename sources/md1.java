// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class md1 extends rse {
    public final ArrayList G0;
    public mab H0;
    public boolean I0;
    public boolean J0;
    public boolean K0;
    public int L0;
    public kd1 M0;
    public jd1 N0;
    public yjf O0;
    public yjf P0;
    public final o1 Q0;
    public ld1 R0;
    public float S0;

    public md1(Context context, PointF pointF, int i, kjb kjbVar) {
        super(context, pointF, i, "", kjbVar, 3);
        this.G0 = new ArrayList();
        this.Q0 = new o1(this, (byte) 16);
        this.S0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new u(this, (byte) 7));
    }

    public static void v(kw3 kw3Var, int i) {
        if (i != 3) {
            kw3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        } else {
            float textSize = kw3Var.getTextSize();
            kw3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, TLObject.FLAG_31);
        }
    }

    public float getLineWidth() {
        return (this.L0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<mab> getSegments() {
        return this.G0;
    }

    @Override // rse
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

    @Override // rse
    public final void q() {
        if (!this.J0) {
            this.J0 = true;
            getEditText().setSpokenWords(null);
            yjf yjfVar = this.O0;
            if (yjfVar != null) {
                yjfVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override // rse
    public final void r() {
        super.r();
        if (this.J0) {
            this.J0 = false;
            yjf yjfVar = this.O0;
            if (yjfVar != null) {
                yjfVar.a(Boolean.FALSE);
            }
            z();
        }
    }

    @Override // rse
    public final void s() {
        super.s();
        if (getEditText() != null) {
            v(getEditText(), getType());
        }
    }

    @Override // rse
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

    @Override // rse
    public void setMaxWidth(int i) {
        this.L0 = i;
        super.setMaxWidth(i);
    }

    public void setOnEditing(yjf yjfVar) {
        this.O0 = yjfVar;
    }

    public void setOnSeek(yjf yjfVar) {
        this.P0 = yjfVar;
    }

    public void setPendingProvider(jd1 jd1Var) {
        this.N0 = jd1Var;
    }

    public void setPositionProvider(kd1 kd1Var) {
        this.M0 = kd1Var;
    }

    public void setRangeProvider(ld1 ld1Var) {
        this.R0 = ld1Var;
    }

    public void setSegments(ArrayList<mab> arrayList) {
        ArrayList<mab> arrayList2 = this.G0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        mab mabVar = this.H0;
        if (mabVar != null && !arrayList2.contains(mabVar) && !this.J0) {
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

    @Override // rse
    public final void t() {
        kw3 editText = getEditText();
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
        mab mabVar = new mab();
        mabVar.a = j;
        mabVar.b = j2;
        mabVar.c = str;
        mabVar.d = iArr;
        mabVar.e = true;
        this.G0.add(mabVar);
    }

    public final mab w(int i) {
        int i2;
        mab mabVar = this.H0;
        ArrayList arrayList = this.G0;
        int indexOf = mabVar == null ? -1 : arrayList.indexOf(mabVar);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        mab mabVar2 = (mab) arrayList.get(i2);
        ld1 ld1Var = this.R0;
        if (ld1Var != null) {
            long j0 = ((hd1) ((jt2) ld1Var).b).a.j0();
            long W = ((hd1) ((jt2) this.R0).b).a.W();
            if (mabVar2.b <= j0) {
                return null;
            }
            if (W > j0 && mabVar2.a >= W) {
                return null;
            }
        }
        return mabVar2;
    }

    public final CharSequence x(int i) {
        mab w = this.J0 ? w(i) : null;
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
        md1 md1Var = this;
        int i3 = i;
        ArrayList arrayList2 = md1Var.G0;
        if (arrayList2.isEmpty() || i3 <= 0 || i2 <= 0) {
            return;
        }
        kw3 kw3Var = new kw3(md1Var.getContext());
        kw3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        int i4 = 0;
        kw3Var.setBackgroundColor(0);
        kw3Var.setPadding(pm.M(7.0f), pm.M(7.0f), pm.M(7.0f), pm.M(7.0f));
        Typeface b = md1Var.getTypeface() != null ? md1Var.getTypeface().b() : null;
        if (b != null) {
            kw3Var.setTypeface(b);
        }
        kw3Var.setTextSize(0, md1Var.getTextSize());
        kw3Var.setBreakStrategy(0);
        if (md1Var.getType() != 3) {
            kw3Var.setFrameColor(-16777216);
        }
        kw3Var.setHorizontallyScrolling(false);
        kw3Var.setMaxLines(3);
        int i5 = md1Var.L0;
        if (i5 > 0) {
            kw3Var.setMaxWidth(i5);
        }
        float f4 = 2.0f;
        float width = (md1Var.getWidth() / 2.0f) + md1Var.getX();
        float height = (md1Var.getHeight() / 2.0f) + md1Var.getY();
        float scaleX = md1Var.getScaleX();
        int i6 = 0;
        while (i6 < arrayList2.size()) {
            mab mabVar = (mab) arrayList2.get(i6);
            CharSequence charSequence = mabVar.c;
            String charSequence2 = charSequence == null ? "" : charSequence.toString();
            if (charSequence2.trim().isEmpty()) {
                f = width;
            } else {
                f = width;
                if (mabVar.b > mabVar.a) {
                    kw3Var.setText(charSequence2);
                    int i7 = md1Var.L0;
                    kw3Var.measure(i7 > 0 ? View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_31) : i4, i4);
                    int measuredWidth = kw3Var.getMeasuredWidth() + 1;
                    int measuredHeight = kw3Var.getMeasuredHeight();
                    if (measuredWidth > 0 && measuredHeight > 0) {
                        zlf zlfVar = new zlf();
                        zlfVar.a = (byte) 11;
                        f2 = f4;
                        f3 = height;
                        zlfVar.V = mabVar.a;
                        zlfVar.W = mabVar.b;
                        int[] iArr = mabVar.d;
                        zlfVar.X = iArr == null ? null : (int[]) iArr.clone();
                        zlfVar.j = charSequence2;
                        zlfVar.b = (byte) md1Var.getType();
                        zlfVar.l = md1Var.getSwatch().a;
                        zlfVar.m = md1Var.getTextSize();
                        zlfVar.n = md1Var.getTypeface();
                        zlfVar.p = md1Var.getAlign();
                        zlfVar.q = measuredWidth;
                        zlfVar.r = measuredHeight;
                        float f5 = measuredWidth;
                        float f6 = f5 * scaleX;
                        float f7 = i3;
                        zlfVar.f = f6 / f7;
                        float f8 = measuredHeight;
                        float f9 = f8 * scaleX;
                        float f10 = i2;
                        zlfVar.g = f9 / f10;
                        zlfVar.c = (f - (f6 / f2)) / f7;
                        zlfVar.d = (f3 - (f9 / f2)) / f10;
                        zlfVar.e = (float) ((-md1Var.getRotation()) * 0.017453292519943295d);
                        zlfVar.y = f / f7;
                        zlfVar.z = f3 / f10;
                        zlfVar.w = f5 / f7;
                        zlfVar.x = f8 / f10;
                        zlfVar.v = scaleX;
                        arrayList.add(zlfVar);
                        i6++;
                        md1Var = this;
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
            md1Var = this;
            i3 = i;
            f4 = f2;
            width = f;
            height = f3;
            i4 = 0;
        }
    }

    public final void z() {
        kd1 kd1Var;
        mab mabVar;
        CharSequence charSequence;
        if (this.J0 || (kd1Var = this.M0) == null || this.s) {
            return;
        }
        long j = kd1Var.get();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.G0;
            if (i >= arrayList.size()) {
                mabVar = null;
                break;
            }
            mabVar = (mab) arrayList.get(i);
            if (j >= mabVar.a && j < mabVar.b) {
                break;
            } else {
                i++;
            }
        }
        jd1 jd1Var = this.N0;
        if (jd1Var != null) {
            setLoading(mabVar == null && ((qab) ((xc1) jd1Var).b).o(j));
        }
        if (mabVar == null || (charSequence = mabVar.c) == null) {
            charSequence = "";
        }
        if (mabVar != this.H0 || !TextUtils.equals(charSequence, getText())) {
            this.H0 = mabVar;
            this.K0 = true;
            setText(charSequence);
            this.K0 = false;
        }
        getEditText().setSpokenWords(mabVar != null ? mabVar.d : null);
        getEditText().B(j);
    }
}
