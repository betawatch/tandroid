// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ae1 extends tge {
    public final ArrayList G0;
    public wfb H0;
    public boolean I0;
    public boolean J0;
    public boolean K0;
    public int L0;
    public yd1 M0;
    public xd1 N0;
    public d8f O0;
    public d8f P0;
    public final o1 Q0;
    public zd1 R0;
    public float S0;

    public ae1(Context context, PointF pointF, int i, nob nobVar) {
        super(context, pointF, i, "", nobVar, 3);
        this.G0 = new ArrayList();
        this.Q0 = new o1(this, (byte) 16);
        this.S0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new u(this, (byte) 7));
    }

    public static void v(ay3 ay3Var, int i) {
        if (i != 3) {
            ay3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        } else {
            float textSize = ay3Var.getTextSize();
            ay3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, TLObject.FLAG_31);
        }
    }

    public float getLineWidth() {
        return (this.L0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<wfb> getSegments() {
        return this.G0;
    }

    @Override // tge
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

    @Override // tge
    public final void q() {
        if (!this.J0) {
            this.J0 = true;
            getEditText().setSpokenWords(null);
            d8f d8fVar = this.O0;
            if (d8fVar != null) {
                d8fVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override // tge
    public final void r() {
        super.r();
        if (this.J0) {
            this.J0 = false;
            d8f d8fVar = this.O0;
            if (d8fVar != null) {
                d8fVar.a(Boolean.FALSE);
            }
            z();
        }
    }

    @Override // tge
    public final void s() {
        super.s();
        if (getEditText() != null) {
            v(getEditText(), getType());
        }
    }

    @Override // tge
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

    @Override // tge
    public void setMaxWidth(int i) {
        this.L0 = i;
        super.setMaxWidth(i);
    }

    public void setOnEditing(d8f d8fVar) {
        this.O0 = d8fVar;
    }

    public void setOnSeek(d8f d8fVar) {
        this.P0 = d8fVar;
    }

    public void setPendingProvider(xd1 xd1Var) {
        this.N0 = xd1Var;
    }

    public void setPositionProvider(yd1 yd1Var) {
        this.M0 = yd1Var;
    }

    public void setRangeProvider(zd1 zd1Var) {
        this.R0 = zd1Var;
    }

    public void setSegments(ArrayList<wfb> arrayList) {
        ArrayList<wfb> arrayList2 = this.G0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        wfb wfbVar = this.H0;
        if (wfbVar != null && !arrayList2.contains(wfbVar) && !this.J0) {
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

    @Override // tge
    public final void t() {
        ay3 editText = getEditText();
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
        wfb wfbVar = new wfb();
        wfbVar.a = j;
        wfbVar.b = j2;
        wfbVar.c = str;
        wfbVar.d = iArr;
        wfbVar.e = true;
        this.G0.add(wfbVar);
    }

    public final wfb w(int i) {
        int i2;
        wfb wfbVar = this.H0;
        ArrayList arrayList = this.G0;
        int indexOf = wfbVar == null ? -1 : arrayList.indexOf(wfbVar);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        wfb wfbVar2 = (wfb) arrayList.get(i2);
        zd1 zd1Var = this.R0;
        if (zd1Var != null) {
            long E0 = ((vd1) ((i75) zd1Var).b).a.E0();
            long g0 = ((vd1) ((i75) this.R0).b).a.g0();
            if (wfbVar2.b <= E0) {
                return null;
            }
            if (g0 > E0 && wfbVar2.a >= g0) {
                return null;
            }
        }
        return wfbVar2;
    }

    public final CharSequence x(int i) {
        wfb w = this.J0 ? w(i) : null;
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
        ae1 ae1Var = this;
        int i3 = i;
        ArrayList arrayList2 = ae1Var.G0;
        if (arrayList2.isEmpty() || i3 <= 0 || i2 <= 0) {
            return;
        }
        ay3 ay3Var = new ay3(ae1Var.getContext());
        ay3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        int i4 = 0;
        ay3Var.setBackgroundColor(0);
        ay3Var.setPadding(nm.M(7.0f), nm.M(7.0f), nm.M(7.0f), nm.M(7.0f));
        Typeface b = ae1Var.getTypeface() != null ? ae1Var.getTypeface().b() : null;
        if (b != null) {
            ay3Var.setTypeface(b);
        }
        ay3Var.setTextSize(0, ae1Var.getTextSize());
        ay3Var.setBreakStrategy(0);
        if (ae1Var.getType() != 3) {
            ay3Var.setFrameColor(-16777216);
        }
        ay3Var.setHorizontallyScrolling(false);
        ay3Var.setMaxLines(3);
        int i5 = ae1Var.L0;
        if (i5 > 0) {
            ay3Var.setMaxWidth(i5);
        }
        float f4 = 2.0f;
        float width = (ae1Var.getWidth() / 2.0f) + ae1Var.getX();
        float height = (ae1Var.getHeight() / 2.0f) + ae1Var.getY();
        float scaleX = ae1Var.getScaleX();
        int i6 = 0;
        while (i6 < arrayList2.size()) {
            wfb wfbVar = (wfb) arrayList2.get(i6);
            CharSequence charSequence = wfbVar.c;
            String charSequence2 = charSequence == null ? "" : charSequence.toString();
            if (charSequence2.trim().isEmpty()) {
                f = width;
            } else {
                f = width;
                if (wfbVar.b > wfbVar.a) {
                    ay3Var.setText(charSequence2);
                    int i7 = ae1Var.L0;
                    ay3Var.measure(i7 > 0 ? View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_31) : i4, i4);
                    int measuredWidth = ay3Var.getMeasuredWidth() + 1;
                    int measuredHeight = ay3Var.getMeasuredHeight();
                    if (measuredWidth > 0 && measuredHeight > 0) {
                        baf bafVar = new baf();
                        bafVar.a = (byte) 11;
                        f2 = f4;
                        f3 = height;
                        bafVar.V = wfbVar.a;
                        bafVar.W = wfbVar.b;
                        int[] iArr = wfbVar.d;
                        bafVar.X = iArr == null ? null : (int[]) iArr.clone();
                        bafVar.j = charSequence2;
                        bafVar.b = (byte) ae1Var.getType();
                        bafVar.l = ae1Var.getSwatch().a;
                        bafVar.m = ae1Var.getTextSize();
                        bafVar.n = ae1Var.getTypeface();
                        bafVar.p = ae1Var.getAlign();
                        bafVar.q = measuredWidth;
                        bafVar.r = measuredHeight;
                        float f5 = measuredWidth;
                        float f6 = f5 * scaleX;
                        float f7 = i3;
                        bafVar.f = f6 / f7;
                        float f8 = measuredHeight;
                        float f9 = f8 * scaleX;
                        float f10 = i2;
                        bafVar.g = f9 / f10;
                        bafVar.c = (f - (f6 / f2)) / f7;
                        bafVar.d = (f3 - (f9 / f2)) / f10;
                        bafVar.e = (float) ((-ae1Var.getRotation()) * 0.017453292519943295d);
                        bafVar.y = f / f7;
                        bafVar.z = f3 / f10;
                        bafVar.w = f5 / f7;
                        bafVar.x = f8 / f10;
                        bafVar.v = scaleX;
                        arrayList.add(bafVar);
                        i6++;
                        ae1Var = this;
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
            ae1Var = this;
            i3 = i;
            f4 = f2;
            width = f;
            height = f3;
            i4 = 0;
        }
    }

    public final void z() {
        yd1 yd1Var;
        wfb wfbVar;
        CharSequence charSequence;
        if (this.J0 || (yd1Var = this.M0) == null || this.s) {
            return;
        }
        long j = yd1Var.get();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.G0;
            if (i >= arrayList.size()) {
                wfbVar = null;
                break;
            }
            wfbVar = (wfb) arrayList.get(i);
            if (j >= wfbVar.a && j < wfbVar.b) {
                break;
            } else {
                i++;
            }
        }
        xd1 xd1Var = this.N0;
        if (xd1Var != null) {
            setLoading(wfbVar == null && ((zfb) ((ld1) xd1Var).b).m(j));
        }
        if (wfbVar == null || (charSequence = wfbVar.c) == null) {
            charSequence = "";
        }
        if (wfbVar != this.H0 || !TextUtils.equals(charSequence, getText())) {
            this.H0 = wfbVar;
            this.K0 = true;
            setText(charSequence);
            this.K0 = false;
        }
        getEditText().setSpokenWords(wfbVar != null ? wfbVar.d : null);
        getEditText().B(j);
    }
}
