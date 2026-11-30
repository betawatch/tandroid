// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class nc1 extends ppb {
    public final ArrayList D0;
    public kbb E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public lc1 J0;
    public kc1 K0;
    public ngc L0;
    public ngc M0;
    public final p1 N0;
    public mc1 O0;
    public float P0;

    public nc1(Context context, PointF pointF, int i, fkb fkbVar) {
        super(context, pointF, i, "", fkbVar, 3);
        this.D0 = new ArrayList();
        this.N0 = new p1(this, (byte) 14);
        this.P0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new b7(this, (byte) 4));
    }

    public static void v(wu3 wu3Var, int i) {
        if (i != 3) {
            wu3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        } else {
            float textSize = wu3Var.getTextSize();
            wu3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, TLObject.FLAG_31);
        }
    }

    public float getLineWidth() {
        return (this.I0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<kbb> getSegments() {
        return this.D0;
    }

    @Override // ppb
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

    @Override // ppb
    public final void q() {
        if (!this.G0) {
            this.G0 = true;
            getEditText().setSpokenWords(null);
            ngc ngcVar = this.L0;
            if (ngcVar != null) {
                ngcVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override // ppb
    public final void r() {
        super.r();
        if (this.G0) {
            this.G0 = false;
            ngc ngcVar = this.L0;
            if (ngcVar != null) {
                ngcVar.a(Boolean.FALSE);
            }
            z();
        }
    }

    @Override // ppb
    public final void s() {
        super.s();
        if (getEditText() != null) {
            v(getEditText(), getType());
        }
    }

    @Override // ppb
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

    @Override // ppb
    public void setMaxWidth(int i) {
        this.I0 = i;
        super.setMaxWidth(i);
    }

    public void setOnEditing(ngc ngcVar) {
        this.L0 = ngcVar;
    }

    public void setOnSeek(ngc ngcVar) {
        this.M0 = ngcVar;
    }

    public void setPendingProvider(kc1 kc1Var) {
        this.K0 = kc1Var;
    }

    public void setPositionProvider(lc1 lc1Var) {
        this.J0 = lc1Var;
    }

    public void setRangeProvider(mc1 mc1Var) {
        this.O0 = mc1Var;
    }

    public void setSegments(ArrayList<kbb> arrayList) {
        ArrayList<kbb> arrayList2 = this.D0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        kbb kbbVar = this.E0;
        if (kbbVar != null && !arrayList2.contains(kbbVar) && !this.G0) {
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

    @Override // ppb
    public final void t() {
        wu3 editText = getEditText();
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
        kbb kbbVar = new kbb();
        kbbVar.a = j;
        kbbVar.b = j2;
        kbbVar.c = str;
        kbbVar.d = iArr;
        kbbVar.e = true;
        this.D0.add(kbbVar);
    }

    public final kbb w(int i) {
        int i2;
        kbb kbbVar = this.E0;
        ArrayList arrayList = this.D0;
        int indexOf = kbbVar == null ? -1 : arrayList.indexOf(kbbVar);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        kbb kbbVar2 = (kbb) arrayList.get(i2);
        mc1 mc1Var = this.O0;
        if (mc1Var != null) {
            long E = ((ic1) ((pdd) mc1Var).b).a.E();
            long D = ((ic1) ((pdd) this.O0).b).a.D();
            if (kbbVar2.b <= E) {
                return null;
            }
            if (D > E && kbbVar2.a >= D) {
                return null;
            }
        }
        return kbbVar2;
    }

    public final CharSequence x(int i) {
        kbb w = this.G0 ? w(i) : null;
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
        nc1 nc1Var = this;
        int i3 = i;
        ArrayList arrayList2 = nc1Var.D0;
        if (arrayList2.isEmpty() || i3 <= 0 || i2 <= 0) {
            return;
        }
        wu3 wu3Var = new wu3(nc1Var.getContext());
        wu3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        int i4 = 0;
        wu3Var.setBackgroundColor(0);
        wu3Var.setPadding(hl.M(7.0f), hl.M(7.0f), hl.M(7.0f), hl.M(7.0f));
        Typeface b = nc1Var.getTypeface() != null ? nc1Var.getTypeface().b() : null;
        if (b != null) {
            wu3Var.setTypeface(b);
        }
        wu3Var.setTextSize(0, nc1Var.getTextSize());
        wu3Var.setBreakStrategy(0);
        if (nc1Var.getType() != 3) {
            wu3Var.setFrameColor(-16777216);
        }
        wu3Var.setHorizontallyScrolling(false);
        wu3Var.setMaxLines(3);
        int i5 = nc1Var.I0;
        if (i5 > 0) {
            wu3Var.setMaxWidth(i5);
        }
        float f4 = 2.0f;
        float width = (nc1Var.getWidth() / 2.0f) + nc1Var.getX();
        float height = (nc1Var.getHeight() / 2.0f) + nc1Var.getY();
        float scaleX = nc1Var.getScaleX();
        int i6 = 0;
        while (i6 < arrayList2.size()) {
            kbb kbbVar = (kbb) arrayList2.get(i6);
            CharSequence charSequence = kbbVar.c;
            String charSequence2 = charSequence == null ? "" : charSequence.toString();
            if (charSequence2.trim().isEmpty()) {
                f = width;
            } else {
                f = width;
                if (kbbVar.b > kbbVar.a) {
                    wu3Var.setText(charSequence2);
                    int i7 = nc1Var.I0;
                    wu3Var.measure(i7 > 0 ? View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_31) : i4, i4);
                    int measuredWidth = wu3Var.getMeasuredWidth() + 1;
                    int measuredHeight = wu3Var.getMeasuredHeight();
                    if (measuredWidth > 0 && measuredHeight > 0) {
                        lic licVar = new lic();
                        licVar.a = (byte) 11;
                        f2 = f4;
                        f3 = height;
                        licVar.V = kbbVar.a;
                        licVar.W = kbbVar.b;
                        int[] iArr = kbbVar.d;
                        licVar.X = iArr == null ? null : (int[]) iArr.clone();
                        licVar.j = charSequence2;
                        licVar.b = (byte) nc1Var.getType();
                        licVar.l = nc1Var.getSwatch().a;
                        licVar.m = nc1Var.getTextSize();
                        licVar.n = nc1Var.getTypeface();
                        licVar.p = nc1Var.getAlign();
                        licVar.q = measuredWidth;
                        licVar.r = measuredHeight;
                        float f5 = measuredWidth;
                        float f6 = f5 * scaleX;
                        float f7 = i3;
                        licVar.f = f6 / f7;
                        float f8 = measuredHeight;
                        float f9 = f8 * scaleX;
                        float f10 = i2;
                        licVar.g = f9 / f10;
                        licVar.c = (f - (f6 / f2)) / f7;
                        licVar.d = (f3 - (f9 / f2)) / f10;
                        licVar.e = (float) ((-nc1Var.getRotation()) * 0.017453292519943295d);
                        licVar.y = f / f7;
                        licVar.z = f3 / f10;
                        licVar.w = f5 / f7;
                        licVar.x = f8 / f10;
                        licVar.v = scaleX;
                        arrayList.add(licVar);
                        i6++;
                        nc1Var = this;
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
            nc1Var = this;
            i3 = i;
            f4 = f2;
            width = f;
            height = f3;
            i4 = 0;
        }
    }

    public final void z() {
        lc1 lc1Var;
        kbb kbbVar;
        CharSequence charSequence;
        boolean z;
        if (this.G0 || (lc1Var = this.J0) == null || this.s) {
            return;
        }
        long j = lc1Var.get();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.D0;
            if (i >= arrayList.size()) {
                kbbVar = null;
                break;
            }
            kbbVar = (kbb) arrayList.get(i);
            if (j >= kbbVar.a && j < kbbVar.b) {
                break;
            } else {
                i++;
            }
        }
        kc1 kc1Var = this.K0;
        if (kc1Var != null) {
            if (kbbVar == null) {
                nbb nbbVar = (nbb) ((tg0) kc1Var).b;
                if (nbbVar.o && !nbbVar.h && !nbbVar.e(nbb.a(j))) {
                    nbbVar.f();
                    z = true;
                    setLoading(z);
                }
            }
            z = false;
            setLoading(z);
        }
        if (kbbVar == null || (charSequence = kbbVar.c) == null) {
            charSequence = "";
        }
        if (kbbVar != this.E0 || !TextUtils.equals(charSequence, getText())) {
            this.E0 = kbbVar;
            this.H0 = true;
            setText(charSequence);
            this.H0 = false;
        }
        getEditText().setSpokenWords(kbbVar != null ? kbbVar.d : null);
        getEditText().A(j);
    }
}
