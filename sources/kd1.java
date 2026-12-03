// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class kd1 extends qrb {
    public final ArrayList D0;
    public idb E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public id1 J0;
    public hd1 K0;
    public qic L0;
    public qic M0;
    public final p1 N0;
    public jd1 O0;
    public float P0;

    public kd1(Context context, PointF pointF, int i, emb embVar) {
        super(context, pointF, i, "", embVar, 3);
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

    public ArrayList<idb> getSegments() {
        return this.D0;
    }

    @Override // qrb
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

    @Override // qrb
    public final void q() {
        if (!this.G0) {
            this.G0 = true;
            getEditText().setSpokenWords(null);
            qic qicVar = this.L0;
            if (qicVar != null) {
                qicVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override // qrb
    public final void r() {
        super.r();
        if (this.G0) {
            this.G0 = false;
            qic qicVar = this.L0;
            if (qicVar != null) {
                qicVar.a(Boolean.FALSE);
            }
            z();
        }
    }

    @Override // qrb
    public final void s() {
        super.s();
        if (getEditText() != null) {
            v(getEditText(), getType());
        }
    }

    @Override // qrb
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

    @Override // qrb
    public void setMaxWidth(int i) {
        this.I0 = i;
        super.setMaxWidth(i);
    }

    public void setOnEditing(qic qicVar) {
        this.L0 = qicVar;
    }

    public void setOnSeek(qic qicVar) {
        this.M0 = qicVar;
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

    public void setSegments(ArrayList<idb> arrayList) {
        ArrayList<idb> arrayList2 = this.D0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        idb idbVar = this.E0;
        if (idbVar != null && !arrayList2.contains(idbVar) && !this.G0) {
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

    @Override // qrb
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
        idb idbVar = new idb();
        idbVar.a = j;
        idbVar.b = j2;
        idbVar.c = str;
        idbVar.d = iArr;
        idbVar.e = true;
        this.D0.add(idbVar);
    }

    public final idb w(int i) {
        int i2;
        idb idbVar = this.E0;
        ArrayList arrayList = this.D0;
        int indexOf = idbVar == null ? -1 : arrayList.indexOf(idbVar);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        idb idbVar2 = (idb) arrayList.get(i2);
        jd1 jd1Var = this.O0;
        if (jd1Var != null) {
            long G = ((fd1) ((sfd) jd1Var).a).a.G();
            long z = ((fd1) ((sfd) this.O0).a).a.z();
            if (idbVar2.b <= G) {
                return null;
            }
            if (z > G && idbVar2.a >= z) {
                return null;
            }
        }
        return idbVar2;
    }

    public final CharSequence x(int i) {
        idb w = this.G0 ? w(i) : null;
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
            idb idbVar = (idb) arrayList2.get(i6);
            CharSequence charSequence = idbVar.c;
            String charSequence2 = charSequence == null ? "" : charSequence.toString();
            if (charSequence2.trim().isEmpty()) {
                f = width;
            } else {
                f = width;
                if (idbVar.b > idbVar.a) {
                    ow3Var.setText(charSequence2);
                    int i7 = kd1Var.I0;
                    ow3Var.measure(i7 > 0 ? View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_31) : i4, i4);
                    int measuredWidth = ow3Var.getMeasuredWidth() + 1;
                    int measuredHeight = ow3Var.getMeasuredHeight();
                    if (measuredWidth > 0 && measuredHeight > 0) {
                        nkc nkcVar = new nkc();
                        nkcVar.a = (byte) 11;
                        f2 = f4;
                        f3 = height;
                        nkcVar.V = idbVar.a;
                        nkcVar.W = idbVar.b;
                        int[] iArr = idbVar.d;
                        nkcVar.X = iArr == null ? null : (int[]) iArr.clone();
                        nkcVar.j = charSequence2;
                        nkcVar.b = (byte) kd1Var.getType();
                        nkcVar.l = kd1Var.getSwatch().a;
                        nkcVar.m = kd1Var.getTextSize();
                        nkcVar.n = kd1Var.getTypeface();
                        nkcVar.p = kd1Var.getAlign();
                        nkcVar.q = measuredWidth;
                        nkcVar.r = measuredHeight;
                        float f5 = measuredWidth;
                        float f6 = f5 * scaleX;
                        float f7 = i3;
                        nkcVar.f = f6 / f7;
                        float f8 = measuredHeight;
                        float f9 = f8 * scaleX;
                        float f10 = i2;
                        nkcVar.g = f9 / f10;
                        nkcVar.c = (f - (f6 / f2)) / f7;
                        nkcVar.d = (f3 - (f9 / f2)) / f10;
                        nkcVar.e = (float) ((-kd1Var.getRotation()) * 0.017453292519943295d);
                        nkcVar.y = f / f7;
                        nkcVar.z = f3 / f10;
                        nkcVar.w = f5 / f7;
                        nkcVar.x = f8 / f10;
                        nkcVar.v = scaleX;
                        arrayList.add(nkcVar);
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
        idb idbVar;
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
                idbVar = null;
                break;
            }
            idbVar = (idb) arrayList.get(i);
            if (j >= idbVar.a && j < idbVar.b) {
                break;
            } else {
                i++;
            }
        }
        hd1 hd1Var = this.K0;
        if (hd1Var != null) {
            if (idbVar == null) {
                ldb ldbVar = (ldb) ((ah0) hd1Var).b;
                if (ldbVar.o && !ldbVar.h && !ldbVar.e(ldb.a(j))) {
                    ldbVar.f();
                    z = true;
                    setLoading(z);
                }
            }
            z = false;
            setLoading(z);
        }
        if (idbVar == null || (charSequence = idbVar.c) == null) {
            charSequence = "";
        }
        if (idbVar != this.E0 || !TextUtils.equals(charSequence, getText())) {
            this.E0 = idbVar;
            this.H0 = true;
            setText(charSequence);
            this.H0 = false;
        }
        getEditText().setSpokenWords(idbVar != null ? idbVar.d : null);
        getEditText().B(j);
    }
}
