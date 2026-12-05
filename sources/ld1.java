// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ld1 extends dtb {
    public final ArrayList D0;
    public xeb E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public jd1 J0;
    public id1 K0;
    public fkc L0;
    public fkc M0;
    public final p1 N0;
    public kd1 O0;
    public float P0;

    public ld1(Context context, PointF pointF, int i, rnb rnbVar) {
        super(context, pointF, i, "", rnbVar, 3);
        this.D0 = new ArrayList();
        this.N0 = new p1(this, (byte) 15);
        this.P0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new c7(this, (byte) 4));
    }

    public static void v(qw3 qw3Var, int i) {
        if (i != 3) {
            qw3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        } else {
            float textSize = qw3Var.getTextSize();
            qw3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, TLObject.FLAG_31);
        }
    }

    public float getLineWidth() {
        return (this.I0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<xeb> getSegments() {
        return this.D0;
    }

    @Override // dtb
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

    @Override // dtb
    public final void q() {
        if (!this.G0) {
            this.G0 = true;
            getEditText().setSpokenWords(null);
            fkc fkcVar = this.L0;
            if (fkcVar != null) {
                fkcVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override // dtb
    public final void r() {
        super.r();
        if (this.G0) {
            this.G0 = false;
            fkc fkcVar = this.L0;
            if (fkcVar != null) {
                fkcVar.a(Boolean.FALSE);
            }
            z();
        }
    }

    @Override // dtb
    public final void s() {
        super.s();
        if (getEditText() != null) {
            v(getEditText(), getType());
        }
    }

    @Override // dtb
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

    @Override // dtb
    public void setMaxWidth(int i) {
        this.I0 = i;
        super.setMaxWidth(i);
    }

    public void setOnEditing(fkc fkcVar) {
        this.L0 = fkcVar;
    }

    public void setOnSeek(fkc fkcVar) {
        this.M0 = fkcVar;
    }

    public void setPendingProvider(id1 id1Var) {
        this.K0 = id1Var;
    }

    public void setPositionProvider(jd1 jd1Var) {
        this.J0 = jd1Var;
    }

    public void setRangeProvider(kd1 kd1Var) {
        this.O0 = kd1Var;
    }

    public void setSegments(ArrayList<xeb> arrayList) {
        ArrayList<xeb> arrayList2 = this.D0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        xeb xebVar = this.E0;
        if (xebVar != null && !arrayList2.contains(xebVar) && !this.G0) {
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

    @Override // dtb
    public final void t() {
        qw3 editText = getEditText();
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
        xeb xebVar = new xeb();
        xebVar.a = j;
        xebVar.b = j2;
        xebVar.c = str;
        xebVar.d = iArr;
        xebVar.e = true;
        this.D0.add(xebVar);
    }

    public final xeb w(int i) {
        int i2;
        xeb xebVar = this.E0;
        ArrayList arrayList = this.D0;
        int indexOf = xebVar == null ? -1 : arrayList.indexOf(xebVar);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        xeb xebVar2 = (xeb) arrayList.get(i2);
        kd1 kd1Var = this.O0;
        if (kd1Var != null) {
            long H = ((gd1) ((ghd) kd1Var).a).a.H();
            long G = ((gd1) ((ghd) this.O0).a).a.G();
            if (xebVar2.b <= H) {
                return null;
            }
            if (G > H && xebVar2.a >= G) {
                return null;
            }
        }
        return xebVar2;
    }

    public final CharSequence x(int i) {
        xeb w = this.G0 ? w(i) : null;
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
        ld1 ld1Var = this;
        int i3 = i;
        ArrayList arrayList2 = ld1Var.D0;
        if (arrayList2.isEmpty() || i3 <= 0 || i2 <= 0) {
            return;
        }
        qw3 qw3Var = new qw3(ld1Var.getContext());
        qw3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        int i4 = 0;
        qw3Var.setBackgroundColor(0);
        qw3Var.setPadding(pl.M(7.0f), pl.M(7.0f), pl.M(7.0f), pl.M(7.0f));
        Typeface b = ld1Var.getTypeface() != null ? ld1Var.getTypeface().b() : null;
        if (b != null) {
            qw3Var.setTypeface(b);
        }
        qw3Var.setTextSize(0, ld1Var.getTextSize());
        qw3Var.setBreakStrategy(0);
        if (ld1Var.getType() != 3) {
            qw3Var.setFrameColor(-16777216);
        }
        qw3Var.setHorizontallyScrolling(false);
        qw3Var.setMaxLines(3);
        int i5 = ld1Var.I0;
        if (i5 > 0) {
            qw3Var.setMaxWidth(i5);
        }
        float f4 = 2.0f;
        float width = (ld1Var.getWidth() / 2.0f) + ld1Var.getX();
        float height = (ld1Var.getHeight() / 2.0f) + ld1Var.getY();
        float scaleX = ld1Var.getScaleX();
        int i6 = 0;
        while (i6 < arrayList2.size()) {
            xeb xebVar = (xeb) arrayList2.get(i6);
            CharSequence charSequence = xebVar.c;
            String charSequence2 = charSequence == null ? "" : charSequence.toString();
            if (charSequence2.trim().isEmpty()) {
                f = width;
            } else {
                f = width;
                if (xebVar.b > xebVar.a) {
                    qw3Var.setText(charSequence2);
                    int i7 = ld1Var.I0;
                    qw3Var.measure(i7 > 0 ? View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_31) : i4, i4);
                    int measuredWidth = qw3Var.getMeasuredWidth() + 1;
                    int measuredHeight = qw3Var.getMeasuredHeight();
                    if (measuredWidth > 0 && measuredHeight > 0) {
                        cmc cmcVar = new cmc();
                        cmcVar.a = (byte) 11;
                        f2 = f4;
                        f3 = height;
                        cmcVar.V = xebVar.a;
                        cmcVar.W = xebVar.b;
                        int[] iArr = xebVar.d;
                        cmcVar.X = iArr == null ? null : (int[]) iArr.clone();
                        cmcVar.j = charSequence2;
                        cmcVar.b = (byte) ld1Var.getType();
                        cmcVar.l = ld1Var.getSwatch().a;
                        cmcVar.m = ld1Var.getTextSize();
                        cmcVar.n = ld1Var.getTypeface();
                        cmcVar.p = ld1Var.getAlign();
                        cmcVar.q = measuredWidth;
                        cmcVar.r = measuredHeight;
                        float f5 = measuredWidth;
                        float f6 = f5 * scaleX;
                        float f7 = i3;
                        cmcVar.f = f6 / f7;
                        float f8 = measuredHeight;
                        float f9 = f8 * scaleX;
                        float f10 = i2;
                        cmcVar.g = f9 / f10;
                        cmcVar.c = (f - (f6 / f2)) / f7;
                        cmcVar.d = (f3 - (f9 / f2)) / f10;
                        cmcVar.e = (float) ((-ld1Var.getRotation()) * 0.017453292519943295d);
                        cmcVar.y = f / f7;
                        cmcVar.z = f3 / f10;
                        cmcVar.w = f5 / f7;
                        cmcVar.x = f8 / f10;
                        cmcVar.v = scaleX;
                        arrayList.add(cmcVar);
                        i6++;
                        ld1Var = this;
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
            ld1Var = this;
            i3 = i;
            f4 = f2;
            width = f;
            height = f3;
            i4 = 0;
        }
    }

    public final void z() {
        jd1 jd1Var;
        xeb xebVar;
        CharSequence charSequence;
        boolean z;
        if (this.G0 || (jd1Var = this.J0) == null || this.s) {
            return;
        }
        long j = jd1Var.get();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.D0;
            if (i >= arrayList.size()) {
                xebVar = null;
                break;
            }
            xebVar = (xeb) arrayList.get(i);
            if (j >= xebVar.a && j < xebVar.b) {
                break;
            } else {
                i++;
            }
        }
        id1 id1Var = this.K0;
        if (id1Var != null) {
            if (xebVar == null) {
                afb afbVar = (afb) ((bh0) id1Var).b;
                if (afbVar.o && !afbVar.h && !afbVar.e(afb.a(j))) {
                    afbVar.f();
                    z = true;
                    setLoading(z);
                }
            }
            z = false;
            setLoading(z);
        }
        if (xebVar == null || (charSequence = xebVar.c) == null) {
            charSequence = "";
        }
        if (xebVar != this.E0 || !TextUtils.equals(charSequence, getText())) {
            this.E0 = xebVar;
            this.H0 = true;
            setText(charSequence);
            this.H0 = false;
        }
        getEditText().setSpokenWords(xebVar != null ? xebVar.d : null);
        getEditText().B(j);
    }
}
