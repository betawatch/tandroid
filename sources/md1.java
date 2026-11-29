// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class md1 extends tob {
    public final ArrayList D0;
    public lab E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public kd1 J0;
    public jd1 K0;
    public rfc L0;
    public rfc M0;
    public final p1 N0;
    public ld1 O0;
    public float P0;

    public md1(Context context, PointF pointF, int i, ijb ijbVar) {
        super(context, pointF, i, "", ijbVar, 3);
        this.D0 = new ArrayList();
        this.N0 = new p1(this, (byte) 14);
        this.P0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new b7(this, (byte) 5));
    }

    public static void v(rv3 rv3Var, int i) {
        if (i != 3) {
            rv3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        } else {
            float textSize = rv3Var.getTextSize();
            rv3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, TLObject.FLAG_31);
        }
    }

    public float getLineWidth() {
        return (this.I0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<lab> getSegments() {
        return this.D0;
    }

    @Override // tob
    public float getSelectionWidth() {
        float f = this.P0;
        return f >= 0.0f ? f : super.getSelectionWidth();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p1 p1Var = this.N0;
        removeCallbacks(p1Var);
        postOnAnimation(p1Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.N0);
        super.onDetachedFromWindow();
    }

    @Override // tob
    public final void q() {
        if (!this.G0) {
            this.G0 = true;
            getEditText().setSpokenWords(null);
            rfc rfcVar = this.L0;
            if (rfcVar != null) {
                rfcVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override // tob
    public final void r() {
        super.r();
        if (this.G0) {
            this.G0 = false;
            rfc rfcVar = this.L0;
            if (rfcVar != null) {
                rfcVar.a(Boolean.FALSE);
            }
            z();
        }
    }

    @Override // tob
    public final void s() {
        super.s();
        if (getEditText() != null) {
            v(getEditText(), getType());
        }
    }

    @Override // tob
    public void setBaseFontSize(int i) {
        super.setBaseFontSize(i);
        v(getEditText(), getType());
    }

    public void setLoading(boolean z) {
        if (this.F0 == z) {
            return;
        }
        this.F0 = z;
        t();
    }

    @Override // tob
    public void setMaxWidth(int i) {
        this.I0 = i;
        super.setMaxWidth(i);
    }

    public void setOnEditing(rfc rfcVar) {
        this.L0 = rfcVar;
    }

    public void setOnSeek(rfc rfcVar) {
        this.M0 = rfcVar;
    }

    public void setPendingProvider(jd1 jd1Var) {
        this.K0 = jd1Var;
    }

    public void setPositionProvider(kd1 kd1Var) {
        this.J0 = kd1Var;
    }

    public void setRangeProvider(ld1 ld1Var) {
        this.O0 = ld1Var;
    }

    public void setSegments(ArrayList<lab> arrayList) {
        ArrayList<lab> arrayList2 = this.D0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        lab labVar = this.E0;
        if (labVar != null && !arrayList2.contains(labVar) && !this.G0) {
            this.E0 = null;
        }
        z();
    }

    public void setSelectionWidth(float f) {
        if (this.P0 == f) {
            return;
        }
        this.P0 = f;
        m();
    }

    @Override // tob
    public final void t() {
        rv3 editText = getEditText();
        if (editText == null) {
            return;
        }
        if (!this.F0 || editText.getText().length() > 0) {
            editText.setHint((CharSequence) null);
        } else {
            editText.setHint("…");
            editText.setHintTextColor(-1711276033);
        }
    }

    public final void u(long j, long j2, String str, int[] iArr) {
        lab labVar = new lab();
        labVar.a = j;
        labVar.b = j2;
        labVar.c = str;
        labVar.d = iArr;
        labVar.e = true;
        this.D0.add(labVar);
    }

    public final lab w(int i) {
        int i2;
        lab labVar = this.E0;
        ArrayList arrayList = this.D0;
        int indexOf = labVar == null ? -1 : arrayList.indexOf(labVar);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        lab labVar2 = (lab) arrayList.get(i2);
        ld1 ld1Var = this.O0;
        if (ld1Var != null) {
            long E = ((id1) ((jcd) ld1Var).b).a.E();
            long A = ((id1) ((jcd) this.O0).b).a.A();
            if (labVar2.b <= E) {
                return null;
            }
            if (A > E && labVar2.a >= A) {
                return null;
            }
        }
        return labVar2;
    }

    public final CharSequence x(int i) {
        lab w = this.G0 ? w(i) : null;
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
        ArrayList arrayList2 = md1Var.D0;
        if (arrayList2.isEmpty() || i3 <= 0 || i2 <= 0) {
            return;
        }
        rv3 rv3Var = new rv3(md1Var.getContext());
        rv3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        int i4 = 0;
        rv3Var.setBackgroundColor(0);
        rv3Var.setPadding(hm.L(7.0f), hm.L(7.0f), hm.L(7.0f), hm.L(7.0f));
        Typeface b = md1Var.getTypeface() != null ? md1Var.getTypeface().b() : null;
        if (b != null) {
            rv3Var.setTypeface(b);
        }
        rv3Var.setTextSize(0, md1Var.getTextSize());
        rv3Var.setBreakStrategy(0);
        if (md1Var.getType() != 3) {
            rv3Var.setFrameColor(-16777216);
        }
        rv3Var.setHorizontallyScrolling(false);
        rv3Var.setMaxLines(3);
        int i5 = md1Var.I0;
        if (i5 > 0) {
            rv3Var.setMaxWidth(i5);
        }
        float f4 = 2.0f;
        float width = (md1Var.getWidth() / 2.0f) + md1Var.getX();
        float height = (md1Var.getHeight() / 2.0f) + md1Var.getY();
        float scaleX = md1Var.getScaleX();
        int i6 = 0;
        while (i6 < arrayList2.size()) {
            lab labVar = (lab) arrayList2.get(i6);
            CharSequence charSequence = labVar.c;
            String charSequence2 = charSequence == null ? "" : charSequence.toString();
            if (charSequence2.trim().isEmpty()) {
                f = width;
            } else {
                f = width;
                if (labVar.b > labVar.a) {
                    rv3Var.setText(charSequence2);
                    int i7 = md1Var.I0;
                    rv3Var.measure(i7 > 0 ? View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_31) : i4, i4);
                    int measuredWidth = rv3Var.getMeasuredWidth() + 1;
                    int measuredHeight = rv3Var.getMeasuredHeight();
                    if (measuredWidth > 0 && measuredHeight > 0) {
                        ohc ohcVar = new ohc();
                        ohcVar.a = (byte) 11;
                        f2 = f4;
                        f3 = height;
                        ohcVar.V = labVar.a;
                        ohcVar.W = labVar.b;
                        int[] iArr = labVar.d;
                        ohcVar.X = iArr == null ? null : (int[]) iArr.clone();
                        ohcVar.j = charSequence2;
                        ohcVar.b = (byte) md1Var.getType();
                        ohcVar.l = md1Var.getSwatch().a;
                        ohcVar.m = md1Var.getTextSize();
                        ohcVar.n = md1Var.getTypeface();
                        ohcVar.p = md1Var.getAlign();
                        ohcVar.q = measuredWidth;
                        ohcVar.r = measuredHeight;
                        float f5 = measuredWidth;
                        float f6 = f5 * scaleX;
                        float f7 = i3;
                        ohcVar.f = f6 / f7;
                        float f8 = measuredHeight;
                        float f9 = f8 * scaleX;
                        float f10 = i2;
                        ohcVar.g = f9 / f10;
                        ohcVar.c = (f - (f6 / f2)) / f7;
                        ohcVar.d = (f3 - (f9 / f2)) / f10;
                        ohcVar.e = (float) ((-md1Var.getRotation()) * 0.017453292519943295d);
                        ohcVar.y = f / f7;
                        ohcVar.z = f3 / f10;
                        ohcVar.w = f5 / f7;
                        ohcVar.x = f8 / f10;
                        ohcVar.v = scaleX;
                        arrayList.add(ohcVar);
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
        lab labVar;
        CharSequence charSequence;
        boolean z;
        if (this.G0 || (kd1Var = this.J0) == null || this.s) {
            return;
        }
        long j = kd1Var.get();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.D0;
            if (i >= arrayList.size()) {
                labVar = null;
                break;
            }
            labVar = (lab) arrayList.get(i);
            if (j >= labVar.a && j < labVar.b) {
                break;
            } else {
                i++;
            }
        }
        jd1 jd1Var = this.K0;
        if (jd1Var != null) {
            if (labVar == null) {
                oab oabVar = (oab) ((yc1) jd1Var).b;
                if (oabVar.o && !oabVar.h && !oabVar.e(oab.a(j))) {
                    oabVar.f();
                    z = true;
                    setLoading(z);
                }
            }
            z = false;
            setLoading(z);
        }
        if (labVar == null || (charSequence = labVar.c) == null) {
            charSequence = "";
        }
        if (labVar != this.E0 || !TextUtils.equals(charSequence, getText())) {
            this.E0 = labVar;
            this.H0 = true;
            setText(charSequence);
            this.H0 = false;
        }
        getEditText().setSpokenWords(labVar != null ? labVar.d : null);
        getEditText().A(j);
    }
}
