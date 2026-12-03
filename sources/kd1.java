// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class kd1 extends prb {
    public final ArrayList D0;
    public hdb E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public id1 J0;
    public hd1 K0;
    public pic L0;
    public pic M0;
    public final p1 N0;
    public jd1 O0;
    public float P0;

    public kd1(Context context, PointF pointF, int i, dmb dmbVar) {
        super(context, pointF, i, "", dmbVar, 3);
        this.D0 = new ArrayList();
        this.N0 = new p1(this, (byte) 15);
        this.P0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new b7(this, (byte) 4));
    }

    public static void v(ow3 ow3Var, int i) {
        if (i != 3) {
            ow3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        } else {
            float textSize = ow3Var.getTextSize();
            ow3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, TLObject.FLAG_31);
        }
    }

    public float getLineWidth() {
        return (this.I0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<hdb> getSegments() {
        return this.D0;
    }

    @Override // prb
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

    @Override // prb
    public final void q() {
        if (!this.G0) {
            this.G0 = true;
            getEditText().setSpokenWords(null);
            pic picVar = this.L0;
            if (picVar != null) {
                picVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override // prb
    public final void r() {
        super.r();
        if (this.G0) {
            this.G0 = false;
            pic picVar = this.L0;
            if (picVar != null) {
                picVar.a(Boolean.FALSE);
            }
            z();
        }
    }

    @Override // prb
    public final void s() {
        super.s();
        if (getEditText() != null) {
            v(getEditText(), getType());
        }
    }

    @Override // prb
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

    @Override // prb
    public void setMaxWidth(int i) {
        this.I0 = i;
        super.setMaxWidth(i);
    }

    public void setOnEditing(pic picVar) {
        this.L0 = picVar;
    }

    public void setOnSeek(pic picVar) {
        this.M0 = picVar;
    }

    public void setPendingProvider(hd1 hd1Var) {
        this.K0 = hd1Var;
    }

    public void setPositionProvider(id1 id1Var) {
        this.J0 = id1Var;
    }

    public void setRangeProvider(jd1 jd1Var) {
        this.O0 = jd1Var;
    }

    public void setSegments(ArrayList<hdb> arrayList) {
        ArrayList<hdb> arrayList2 = this.D0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        hdb hdbVar = this.E0;
        if (hdbVar != null && !arrayList2.contains(hdbVar) && !this.G0) {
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

    @Override // prb
    public final void t() {
        ow3 editText = getEditText();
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
        hdb hdbVar = new hdb();
        hdbVar.a = j;
        hdbVar.b = j2;
        hdbVar.c = str;
        hdbVar.d = iArr;
        hdbVar.e = true;
        this.D0.add(hdbVar);
    }

    public final hdb w(int i) {
        int i2;
        hdb hdbVar = this.E0;
        ArrayList arrayList = this.D0;
        int indexOf = hdbVar == null ? -1 : arrayList.indexOf(hdbVar);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        hdb hdbVar2 = (hdb) arrayList.get(i2);
        jd1 jd1Var = this.O0;
        if (jd1Var != null) {
            long G = ((fd1) ((rfd) jd1Var).a).a.G();
            long z = ((fd1) ((rfd) this.O0).a).a.z();
            if (hdbVar2.b <= G) {
                return null;
            }
            if (z > G && hdbVar2.a >= z) {
                return null;
            }
        }
        return hdbVar2;
    }

    public final CharSequence x(int i) {
        hdb w = this.G0 ? w(i) : null;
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
        kd1 kd1Var = this;
        int i3 = i;
        ArrayList arrayList2 = kd1Var.D0;
        if (arrayList2.isEmpty() || i3 <= 0 || i2 <= 0) {
            return;
        }
        ow3 ow3Var = new ow3(kd1Var.getContext());
        ow3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        int i4 = 0;
        ow3Var.setBackgroundColor(0);
        ow3Var.setPadding(ol.M(7.0f), ol.M(7.0f), ol.M(7.0f), ol.M(7.0f));
        Typeface b = kd1Var.getTypeface() != null ? kd1Var.getTypeface().b() : null;
        if (b != null) {
            ow3Var.setTypeface(b);
        }
        ow3Var.setTextSize(0, kd1Var.getTextSize());
        ow3Var.setBreakStrategy(0);
        if (kd1Var.getType() != 3) {
            ow3Var.setFrameColor(-16777216);
        }
        ow3Var.setHorizontallyScrolling(false);
        ow3Var.setMaxLines(3);
        int i5 = kd1Var.I0;
        if (i5 > 0) {
            ow3Var.setMaxWidth(i5);
        }
        float f4 = 2.0f;
        float width = (kd1Var.getWidth() / 2.0f) + kd1Var.getX();
        float height = (kd1Var.getHeight() / 2.0f) + kd1Var.getY();
        float scaleX = kd1Var.getScaleX();
        int i6 = 0;
        while (i6 < arrayList2.size()) {
            hdb hdbVar = (hdb) arrayList2.get(i6);
            CharSequence charSequence = hdbVar.c;
            String charSequence2 = charSequence == null ? "" : charSequence.toString();
            if (charSequence2.trim().isEmpty()) {
                f = width;
            } else {
                f = width;
                if (hdbVar.b > hdbVar.a) {
                    ow3Var.setText(charSequence2);
                    int i7 = kd1Var.I0;
                    ow3Var.measure(i7 > 0 ? View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_31) : i4, i4);
                    int measuredWidth = ow3Var.getMeasuredWidth() + 1;
                    int measuredHeight = ow3Var.getMeasuredHeight();
                    if (measuredWidth > 0 && measuredHeight > 0) {
                        mkc mkcVar = new mkc();
                        mkcVar.a = (byte) 11;
                        f2 = f4;
                        f3 = height;
                        mkcVar.V = hdbVar.a;
                        mkcVar.W = hdbVar.b;
                        int[] iArr = hdbVar.d;
                        mkcVar.X = iArr == null ? null : (int[]) iArr.clone();
                        mkcVar.j = charSequence2;
                        mkcVar.b = (byte) kd1Var.getType();
                        mkcVar.l = kd1Var.getSwatch().a;
                        mkcVar.m = kd1Var.getTextSize();
                        mkcVar.n = kd1Var.getTypeface();
                        mkcVar.p = kd1Var.getAlign();
                        mkcVar.q = measuredWidth;
                        mkcVar.r = measuredHeight;
                        float f5 = measuredWidth;
                        float f6 = f5 * scaleX;
                        float f7 = i3;
                        mkcVar.f = f6 / f7;
                        float f8 = measuredHeight;
                        float f9 = f8 * scaleX;
                        float f10 = i2;
                        mkcVar.g = f9 / f10;
                        mkcVar.c = (f - (f6 / f2)) / f7;
                        mkcVar.d = (f3 - (f9 / f2)) / f10;
                        mkcVar.e = (float) ((-kd1Var.getRotation()) * 0.017453292519943295d);
                        mkcVar.y = f / f7;
                        mkcVar.z = f3 / f10;
                        mkcVar.w = f5 / f7;
                        mkcVar.x = f8 / f10;
                        mkcVar.v = scaleX;
                        arrayList.add(mkcVar);
                        i6++;
                        kd1Var = this;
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
            kd1Var = this;
            i3 = i;
            f4 = f2;
            width = f;
            height = f3;
            i4 = 0;
        }
    }

    public final void z() {
        id1 id1Var;
        hdb hdbVar;
        CharSequence charSequence;
        boolean z;
        if (this.G0 || (id1Var = this.J0) == null || this.s) {
            return;
        }
        long j = id1Var.get();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.D0;
            if (i >= arrayList.size()) {
                hdbVar = null;
                break;
            }
            hdbVar = (hdb) arrayList.get(i);
            if (j >= hdbVar.a && j < hdbVar.b) {
                break;
            } else {
                i++;
            }
        }
        hd1 hd1Var = this.K0;
        if (hd1Var != null) {
            if (hdbVar == null) {
                kdb kdbVar = (kdb) ((ah0) hd1Var).b;
                if (kdbVar.o && !kdbVar.h && !kdbVar.e(kdb.a(j))) {
                    kdbVar.f();
                    z = true;
                    setLoading(z);
                }
            }
            z = false;
            setLoading(z);
        }
        if (hdbVar == null || (charSequence = hdbVar.c) == null) {
            charSequence = "";
        }
        if (hdbVar != this.E0 || !TextUtils.equals(charSequence, getText())) {
            this.E0 = hdbVar;
            this.H0 = true;
            setText(charSequence);
            this.H0 = false;
        }
        getEditText().setSpokenWords(hdbVar != null ? hdbVar.d : null);
        getEditText().B(j);
    }
}
