// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qd1 extends ktb {
    public final ArrayList D0;
    public gfb E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public od1 J0;
    public nd1 K0;
    public mkc L0;
    public mkc M0;
    public final p1 N0;
    public pd1 O0;
    public float P0;

    public qd1(Context context, PointF pointF, int i, znb znbVar) {
        super(context, pointF, i, "", znbVar, 3);
        this.D0 = new ArrayList();
        this.N0 = new p1(this, (byte) 15);
        this.P0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new d7(this, (byte) 4));
    }

    public static void v(uw3 uw3Var, int i) {
        if (i != 3) {
            uw3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        } else {
            float textSize = uw3Var.getTextSize();
            uw3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, TLObject.FLAG_31);
        }
    }

    public float getLineWidth() {
        return (this.I0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<gfb> getSegments() {
        return this.D0;
    }

    @Override // ktb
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

    @Override // ktb
    public final void q() {
        if (!this.G0) {
            this.G0 = true;
            getEditText().setSpokenWords(null);
            mkc mkcVar = this.L0;
            if (mkcVar != null) {
                mkcVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override // ktb
    public final void r() {
        super.r();
        if (this.G0) {
            this.G0 = false;
            mkc mkcVar = this.L0;
            if (mkcVar != null) {
                mkcVar.a(Boolean.FALSE);
            }
            z();
        }
    }

    @Override // ktb
    public final void s() {
        super.s();
        if (getEditText() != null) {
            v(getEditText(), getType());
        }
    }

    @Override // ktb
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

    @Override // ktb
    public void setMaxWidth(int i) {
        this.I0 = i;
        super.setMaxWidth(i);
    }

    public void setOnEditing(mkc mkcVar) {
        this.L0 = mkcVar;
    }

    public void setOnSeek(mkc mkcVar) {
        this.M0 = mkcVar;
    }

    public void setPendingProvider(nd1 nd1Var) {
        this.K0 = nd1Var;
    }

    public void setPositionProvider(od1 od1Var) {
        this.J0 = od1Var;
    }

    public void setRangeProvider(pd1 pd1Var) {
        this.O0 = pd1Var;
    }

    public void setSegments(ArrayList<gfb> arrayList) {
        ArrayList<gfb> arrayList2 = this.D0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        gfb gfbVar = this.E0;
        if (gfbVar != null && !arrayList2.contains(gfbVar) && !this.G0) {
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

    @Override // ktb
    public final void t() {
        uw3 editText = getEditText();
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
        gfb gfbVar = new gfb();
        gfbVar.a = j;
        gfbVar.b = j2;
        gfbVar.c = str;
        gfbVar.d = iArr;
        gfbVar.e = true;
        this.D0.add(gfbVar);
    }

    public final gfb w(int i) {
        int i2;
        gfb gfbVar = this.E0;
        ArrayList arrayList = this.D0;
        int indexOf = gfbVar == null ? -1 : arrayList.indexOf(gfbVar);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        gfb gfbVar2 = (gfb) arrayList.get(i2);
        pd1 pd1Var = this.O0;
        if (pd1Var != null) {
            long M = ((ld1) ((in6) pd1Var).a).a.M();
            long G = ((ld1) ((in6) this.O0).a).a.G();
            if (gfbVar2.b <= M) {
                return null;
            }
            if (G > M && gfbVar2.a >= G) {
                return null;
            }
        }
        return gfbVar2;
    }

    public final CharSequence x(int i) {
        gfb w = this.G0 ? w(i) : null;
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
        qd1 qd1Var = this;
        int i3 = i;
        ArrayList arrayList2 = qd1Var.D0;
        if (arrayList2.isEmpty() || i3 <= 0 || i2 <= 0) {
            return;
        }
        uw3 uw3Var = new uw3(qd1Var.getContext());
        uw3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        int i4 = 0;
        uw3Var.setBackgroundColor(0);
        uw3Var.setPadding(ul.M(7.0f), ul.M(7.0f), ul.M(7.0f), ul.M(7.0f));
        Typeface b = qd1Var.getTypeface() != null ? qd1Var.getTypeface().b() : null;
        if (b != null) {
            uw3Var.setTypeface(b);
        }
        uw3Var.setTextSize(0, qd1Var.getTextSize());
        uw3Var.setBreakStrategy(0);
        if (qd1Var.getType() != 3) {
            uw3Var.setFrameColor(-16777216);
        }
        uw3Var.setHorizontallyScrolling(false);
        uw3Var.setMaxLines(3);
        int i5 = qd1Var.I0;
        if (i5 > 0) {
            uw3Var.setMaxWidth(i5);
        }
        float f4 = 2.0f;
        float width = (qd1Var.getWidth() / 2.0f) + qd1Var.getX();
        float height = (qd1Var.getHeight() / 2.0f) + qd1Var.getY();
        float scaleX = qd1Var.getScaleX();
        int i6 = 0;
        while (i6 < arrayList2.size()) {
            gfb gfbVar = (gfb) arrayList2.get(i6);
            CharSequence charSequence = gfbVar.c;
            String charSequence2 = charSequence == null ? "" : charSequence.toString();
            if (charSequence2.trim().isEmpty()) {
                f = width;
            } else {
                f = width;
                if (gfbVar.b > gfbVar.a) {
                    uw3Var.setText(charSequence2);
                    int i7 = qd1Var.I0;
                    uw3Var.measure(i7 > 0 ? View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_31) : i4, i4);
                    int measuredWidth = uw3Var.getMeasuredWidth() + 1;
                    int measuredHeight = uw3Var.getMeasuredHeight();
                    if (measuredWidth > 0 && measuredHeight > 0) {
                        jmc jmcVar = new jmc();
                        jmcVar.a = (byte) 11;
                        f2 = f4;
                        f3 = height;
                        jmcVar.V = gfbVar.a;
                        jmcVar.W = gfbVar.b;
                        int[] iArr = gfbVar.d;
                        jmcVar.X = iArr == null ? null : (int[]) iArr.clone();
                        jmcVar.j = charSequence2;
                        jmcVar.b = (byte) qd1Var.getType();
                        jmcVar.l = qd1Var.getSwatch().a;
                        jmcVar.m = qd1Var.getTextSize();
                        jmcVar.n = qd1Var.getTypeface();
                        jmcVar.p = qd1Var.getAlign();
                        jmcVar.q = measuredWidth;
                        jmcVar.r = measuredHeight;
                        float f5 = measuredWidth;
                        float f6 = f5 * scaleX;
                        float f7 = i3;
                        jmcVar.f = f6 / f7;
                        float f8 = measuredHeight;
                        float f9 = f8 * scaleX;
                        float f10 = i2;
                        jmcVar.g = f9 / f10;
                        jmcVar.c = (f - (f6 / f2)) / f7;
                        jmcVar.d = (f3 - (f9 / f2)) / f10;
                        jmcVar.e = (float) ((-qd1Var.getRotation()) * 0.017453292519943295d);
                        jmcVar.y = f / f7;
                        jmcVar.z = f3 / f10;
                        jmcVar.w = f5 / f7;
                        jmcVar.x = f8 / f10;
                        jmcVar.v = scaleX;
                        arrayList.add(jmcVar);
                        i6++;
                        qd1Var = this;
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
            qd1Var = this;
            i3 = i;
            f4 = f2;
            width = f;
            height = f3;
            i4 = 0;
        }
    }

    public final void z() {
        od1 od1Var;
        gfb gfbVar;
        CharSequence charSequence;
        boolean z;
        if (this.G0 || (od1Var = this.J0) == null || this.s) {
            return;
        }
        long j = od1Var.get();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.D0;
            if (i >= arrayList.size()) {
                gfbVar = null;
                break;
            }
            gfbVar = (gfb) arrayList.get(i);
            if (j >= gfbVar.a && j < gfbVar.b) {
                break;
            } else {
                i++;
            }
        }
        nd1 nd1Var = this.K0;
        if (nd1Var != null) {
            if (gfbVar == null) {
                jfb jfbVar = (jfb) ((wh0) nd1Var).b;
                if (jfbVar.o && !jfbVar.h && !jfbVar.e(jfb.a(j))) {
                    jfbVar.f();
                    z = true;
                    setLoading(z);
                }
            }
            z = false;
            setLoading(z);
        }
        if (gfbVar == null || (charSequence = gfbVar.c) == null) {
            charSequence = "";
        }
        if (gfbVar != this.E0 || !TextUtils.equals(charSequence, getText())) {
            this.E0 = gfbVar;
            this.H0 = true;
            setText(charSequence);
            this.H0 = false;
        }
        getEditText().setSpokenWords(gfbVar != null ? gfbVar.d : null);
        getEditText().B(j);
    }
}
