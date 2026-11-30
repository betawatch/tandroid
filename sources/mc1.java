// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mc1 extends hob {
    public final ArrayList D0;
    public dab E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public kc1 J0;
    public jc1 K0;
    public gfc L0;
    public gfc M0;
    public final p1 N0;
    public lc1 O0;
    public float P0;

    public mc1(Context context, PointF pointF, int i, yib yibVar) {
        super(context, pointF, i, "", yibVar, 3);
        this.D0 = new ArrayList();
        this.N0 = new p1(this, (byte) 14);
        this.P0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new b7(this, (byte) 4));
    }

    public static void v(tu3 tu3Var, int i) {
        if (i != 3) {
            tu3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        } else {
            float textSize = tu3Var.getTextSize();
            tu3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, TLObject.FLAG_31);
        }
    }

    public float getLineWidth() {
        return (this.I0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<dab> getSegments() {
        return this.D0;
    }

    @Override // hob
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

    @Override // hob
    public final void q() {
        if (!this.G0) {
            this.G0 = true;
            getEditText().setSpokenWords(null);
            gfc gfcVar = this.L0;
            if (gfcVar != null) {
                gfcVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override // hob
    public final void r() {
        super.r();
        if (this.G0) {
            this.G0 = false;
            gfc gfcVar = this.L0;
            if (gfcVar != null) {
                gfcVar.a(Boolean.FALSE);
            }
            z();
        }
    }

    @Override // hob
    public final void s() {
        super.s();
        if (getEditText() != null) {
            v(getEditText(), getType());
        }
    }

    @Override // hob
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

    @Override // hob
    public void setMaxWidth(int i) {
        this.I0 = i;
        super.setMaxWidth(i);
    }

    public void setOnEditing(gfc gfcVar) {
        this.L0 = gfcVar;
    }

    public void setOnSeek(gfc gfcVar) {
        this.M0 = gfcVar;
    }

    public void setPendingProvider(jc1 jc1Var) {
        this.K0 = jc1Var;
    }

    public void setPositionProvider(kc1 kc1Var) {
        this.J0 = kc1Var;
    }

    public void setRangeProvider(lc1 lc1Var) {
        this.O0 = lc1Var;
    }

    public void setSegments(ArrayList<dab> arrayList) {
        ArrayList<dab> arrayList2 = this.D0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        dab dabVar = this.E0;
        if (dabVar != null && !arrayList2.contains(dabVar) && !this.G0) {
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

    @Override // hob
    public final void t() {
        tu3 editText = getEditText();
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
        dab dabVar = new dab();
        dabVar.a = j;
        dabVar.b = j2;
        dabVar.c = str;
        dabVar.d = iArr;
        dabVar.e = true;
        this.D0.add(dabVar);
    }

    public final dab w(int i) {
        int i2;
        dab dabVar = this.E0;
        ArrayList arrayList = this.D0;
        int indexOf = dabVar == null ? -1 : arrayList.indexOf(dabVar);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        dab dabVar2 = (dab) arrayList.get(i2);
        lc1 lc1Var = this.O0;
        if (lc1Var != null) {
            long J = ((ic1) ((wbd) lc1Var).b).a.J();
            long G = ((ic1) ((wbd) this.O0).b).a.G();
            if (dabVar2.b <= J) {
                return null;
            }
            if (G > J && dabVar2.a >= G) {
                return null;
            }
        }
        return dabVar2;
    }

    public final CharSequence x(int i) {
        dab w = this.G0 ? w(i) : null;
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
        mc1 mc1Var = this;
        int i3 = i;
        ArrayList arrayList2 = mc1Var.D0;
        if (arrayList2.isEmpty() || i3 <= 0 || i2 <= 0) {
            return;
        }
        tu3 tu3Var = new tu3(mc1Var.getContext());
        tu3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        int i4 = 0;
        tu3Var.setBackgroundColor(0);
        tu3Var.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
        Typeface b = mc1Var.getTypeface() != null ? mc1Var.getTypeface().b() : null;
        if (b != null) {
            tu3Var.setTypeface(b);
        }
        tu3Var.setTextSize(0, mc1Var.getTextSize());
        tu3Var.setBreakStrategy(0);
        if (mc1Var.getType() != 3) {
            tu3Var.setFrameColor(-16777216);
        }
        tu3Var.setHorizontallyScrolling(false);
        tu3Var.setMaxLines(3);
        int i5 = mc1Var.I0;
        if (i5 > 0) {
            tu3Var.setMaxWidth(i5);
        }
        float f4 = 2.0f;
        float width = (mc1Var.getWidth() / 2.0f) + mc1Var.getX();
        float height = (mc1Var.getHeight() / 2.0f) + mc1Var.getY();
        float scaleX = mc1Var.getScaleX();
        int i6 = 0;
        while (i6 < arrayList2.size()) {
            dab dabVar = (dab) arrayList2.get(i6);
            CharSequence charSequence = dabVar.c;
            String charSequence2 = charSequence == null ? "" : charSequence.toString();
            if (charSequence2.trim().isEmpty()) {
                f = width;
            } else {
                f = width;
                if (dabVar.b > dabVar.a) {
                    tu3Var.setText(charSequence2);
                    int i7 = mc1Var.I0;
                    tu3Var.measure(i7 > 0 ? View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_31) : i4, i4);
                    int measuredWidth = tu3Var.getMeasuredWidth() + 1;
                    int measuredHeight = tu3Var.getMeasuredHeight();
                    if (measuredWidth > 0 && measuredHeight > 0) {
                        dhc dhcVar = new dhc();
                        dhcVar.a = (byte) 11;
                        f2 = f4;
                        f3 = height;
                        dhcVar.V = dabVar.a;
                        dhcVar.W = dabVar.b;
                        int[] iArr = dabVar.d;
                        dhcVar.X = iArr == null ? null : (int[]) iArr.clone();
                        dhcVar.j = charSequence2;
                        dhcVar.b = (byte) mc1Var.getType();
                        dhcVar.l = mc1Var.getSwatch().a;
                        dhcVar.m = mc1Var.getTextSize();
                        dhcVar.n = mc1Var.getTypeface();
                        dhcVar.p = mc1Var.getAlign();
                        dhcVar.q = measuredWidth;
                        dhcVar.r = measuredHeight;
                        float f5 = measuredWidth;
                        float f6 = f5 * scaleX;
                        float f7 = i3;
                        dhcVar.f = f6 / f7;
                        float f8 = measuredHeight;
                        float f9 = f8 * scaleX;
                        float f10 = i2;
                        dhcVar.g = f9 / f10;
                        dhcVar.c = (f - (f6 / f2)) / f7;
                        dhcVar.d = (f3 - (f9 / f2)) / f10;
                        dhcVar.e = (float) ((-mc1Var.getRotation()) * 0.017453292519943295d);
                        dhcVar.y = f / f7;
                        dhcVar.z = f3 / f10;
                        dhcVar.w = f5 / f7;
                        dhcVar.x = f8 / f10;
                        dhcVar.v = scaleX;
                        arrayList.add(dhcVar);
                        i6++;
                        mc1Var = this;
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
            mc1Var = this;
            i3 = i;
            f4 = f2;
            width = f;
            height = f3;
            i4 = 0;
        }
    }

    public final void z() {
        kc1 kc1Var;
        dab dabVar;
        CharSequence charSequence;
        boolean z;
        if (this.G0 || (kc1Var = this.J0) == null || this.s) {
            return;
        }
        long j = kc1Var.get();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.D0;
            if (i >= arrayList.size()) {
                dabVar = null;
                break;
            }
            dabVar = (dab) arrayList.get(i);
            if (j >= dabVar.a && j < dabVar.b) {
                break;
            } else {
                i++;
            }
        }
        jc1 jc1Var = this.K0;
        if (jc1Var != null) {
            if (dabVar == null) {
                gab gabVar = (gab) ((tg0) jc1Var).b;
                if (gabVar.o && !gabVar.h && !gabVar.e(gab.a(j))) {
                    gabVar.f();
                    z = true;
                    setLoading(z);
                }
            }
            z = false;
            setLoading(z);
        }
        if (dabVar == null || (charSequence = dabVar.c) == null) {
            charSequence = "";
        }
        if (dabVar != this.E0 || !TextUtils.equals(charSequence, getText())) {
            this.E0 = dabVar;
            this.H0 = true;
            setText(charSequence);
            this.H0 = false;
        }
        getEditText().setSpokenWords(dabVar != null ? dabVar.d : null);
        getEditText().A(j);
    }
}
