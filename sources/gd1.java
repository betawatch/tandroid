// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gd1 extends wse {
    public final ArrayList G0;
    public f5b H0;
    public boolean I0;
    public boolean J0;
    public boolean K0;
    public int L0;
    public ed1 M0;
    public dd1 N0;
    public xjf O0;
    public xjf P0;
    public final o1 Q0;
    public fd1 R0;
    public float S0;

    public gd1(Context context, PointF pointF, int i, ceb cebVar) {
        super(context, pointF, i, "", cebVar, 3);
        this.G0 = new ArrayList();
        this.Q0 = new o1(this, (byte) 16);
        this.S0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new u(this, (byte) 7));
    }

    public static void v(av3 av3Var, int i) {
        if (i != 3) {
            av3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        } else {
            float textSize = av3Var.getTextSize();
            av3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, TLObject.FLAG_31);
        }
    }

    public float getLineWidth() {
        return (this.L0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<f5b> getSegments() {
        return this.G0;
    }

    @Override // wse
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

    @Override // wse
    public final void q() {
        if (!this.J0) {
            this.J0 = true;
            getEditText().setSpokenWords(null);
            xjf xjfVar = this.O0;
            if (xjfVar != null) {
                xjfVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override // wse
    public final void r() {
        super.r();
        if (this.J0) {
            this.J0 = false;
            xjf xjfVar = this.O0;
            if (xjfVar != null) {
                xjfVar.a(Boolean.FALSE);
            }
            z();
        }
    }

    @Override // wse
    public final void s() {
        super.s();
        if (getEditText() != null) {
            v(getEditText(), getType());
        }
    }

    @Override // wse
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

    @Override // wse
    public void setMaxWidth(int i) {
        this.L0 = i;
        super.setMaxWidth(i);
    }

    public void setOnEditing(xjf xjfVar) {
        this.O0 = xjfVar;
    }

    public void setOnSeek(xjf xjfVar) {
        this.P0 = xjfVar;
    }

    public void setPendingProvider(dd1 dd1Var) {
        this.N0 = dd1Var;
    }

    public void setPositionProvider(ed1 ed1Var) {
        this.M0 = ed1Var;
    }

    public void setRangeProvider(fd1 fd1Var) {
        this.R0 = fd1Var;
    }

    public void setSegments(ArrayList<f5b> arrayList) {
        ArrayList<f5b> arrayList2 = this.G0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        f5b f5bVar = this.H0;
        if (f5bVar != null && !arrayList2.contains(f5bVar) && !this.J0) {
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

    @Override // wse
    public final void t() {
        av3 editText = getEditText();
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
        f5b f5bVar = new f5b();
        f5bVar.a = j;
        f5bVar.b = j2;
        f5bVar.c = str;
        f5bVar.d = iArr;
        f5bVar.e = true;
        this.G0.add(f5bVar);
    }

    public final f5b w(int i) {
        int i2;
        f5b f5bVar = this.H0;
        ArrayList arrayList = this.G0;
        int indexOf = f5bVar == null ? -1 : arrayList.indexOf(f5bVar);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        f5b f5bVar2 = (f5b) arrayList.get(i2);
        fd1 fd1Var = this.R0;
        if (fd1Var != null) {
            long D = ((bd1) ((pk6) fd1Var).b).a.D();
            long A = ((bd1) ((pk6) this.R0).b).a.A();
            if (f5bVar2.b <= D) {
                return null;
            }
            if (A > D && f5bVar2.a >= A) {
                return null;
            }
        }
        return f5bVar2;
    }

    public final CharSequence x(int i) {
        f5b w = this.J0 ? w(i) : null;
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
        gd1 gd1Var = this;
        int i3 = i;
        ArrayList arrayList2 = gd1Var.G0;
        if (arrayList2.isEmpty() || i3 <= 0 || i2 <= 0) {
            return;
        }
        av3 av3Var = new av3(gd1Var.getContext());
        av3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        int i4 = 0;
        av3Var.setBackgroundColor(0);
        av3Var.setPadding(pm.M(7.0f), pm.M(7.0f), pm.M(7.0f), pm.M(7.0f));
        Typeface b = gd1Var.getTypeface() != null ? gd1Var.getTypeface().b() : null;
        if (b != null) {
            av3Var.setTypeface(b);
        }
        av3Var.setTextSize(0, gd1Var.getTextSize());
        av3Var.setBreakStrategy(0);
        if (gd1Var.getType() != 3) {
            av3Var.setFrameColor(-16777216);
        }
        av3Var.setHorizontallyScrolling(false);
        av3Var.setMaxLines(3);
        int i5 = gd1Var.L0;
        if (i5 > 0) {
            av3Var.setMaxWidth(i5);
        }
        float f4 = 2.0f;
        float width = (gd1Var.getWidth() / 2.0f) + gd1Var.getX();
        float height = (gd1Var.getHeight() / 2.0f) + gd1Var.getY();
        float scaleX = gd1Var.getScaleX();
        int i6 = 0;
        while (i6 < arrayList2.size()) {
            f5b f5bVar = (f5b) arrayList2.get(i6);
            CharSequence charSequence = f5bVar.c;
            String charSequence2 = charSequence == null ? "" : charSequence.toString();
            if (charSequence2.trim().isEmpty()) {
                f = width;
            } else {
                f = width;
                if (f5bVar.b > f5bVar.a) {
                    av3Var.setText(charSequence2);
                    int i7 = gd1Var.L0;
                    av3Var.measure(i7 > 0 ? View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_31) : i4, i4);
                    int measuredWidth = av3Var.getMeasuredWidth() + 1;
                    int measuredHeight = av3Var.getMeasuredHeight();
                    if (measuredWidth > 0 && measuredHeight > 0) {
                        zlf zlfVar = new zlf();
                        zlfVar.a = (byte) 11;
                        f2 = f4;
                        f3 = height;
                        zlfVar.V = f5bVar.a;
                        zlfVar.W = f5bVar.b;
                        int[] iArr = f5bVar.d;
                        zlfVar.X = iArr == null ? null : (int[]) iArr.clone();
                        zlfVar.j = charSequence2;
                        zlfVar.b = (byte) gd1Var.getType();
                        zlfVar.l = gd1Var.getSwatch().a;
                        zlfVar.m = gd1Var.getTextSize();
                        zlfVar.n = gd1Var.getTypeface();
                        zlfVar.p = gd1Var.getAlign();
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
                        zlfVar.e = (float) ((-gd1Var.getRotation()) * 0.017453292519943295d);
                        zlfVar.y = f / f7;
                        zlfVar.z = f3 / f10;
                        zlfVar.w = f5 / f7;
                        zlfVar.x = f8 / f10;
                        zlfVar.v = scaleX;
                        arrayList.add(zlfVar);
                        i6++;
                        gd1Var = this;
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
            gd1Var = this;
            i3 = i;
            f4 = f2;
            width = f;
            height = f3;
            i4 = 0;
        }
    }

    public final void z() {
        ed1 ed1Var;
        f5b f5bVar;
        CharSequence charSequence;
        if (this.J0 || (ed1Var = this.M0) == null || this.s) {
            return;
        }
        long j = ed1Var.get();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.G0;
            if (i >= arrayList.size()) {
                f5bVar = null;
                break;
            }
            f5bVar = (f5b) arrayList.get(i);
            if (j >= f5bVar.a && j < f5bVar.b) {
                break;
            } else {
                i++;
            }
        }
        dd1 dd1Var = this.N0;
        if (dd1Var != null) {
            setLoading(f5bVar == null && ((j5b) ((rc1) dd1Var).b).o(j));
        }
        if (f5bVar == null || (charSequence = f5bVar.c) == null) {
            charSequence = "";
        }
        if (f5bVar != this.H0 || !TextUtils.equals(charSequence, getText())) {
            this.H0 = f5bVar;
            this.K0 = true;
            setText(charSequence);
            this.K0 = false;
        }
        getEditText().setSpokenWords(f5bVar != null ? f5bVar.d : null);
        getEditText().B(j);
    }
}
