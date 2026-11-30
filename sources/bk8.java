// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Property;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class bk8 extends FrameLayout implements ohb, b94 {
    public final lz1 E;
    public Integer F;
    public final fm0 a;
    public final fm0 b;
    public final kqb c;
    public final py d;
    public aj8 e;
    public final ImageView f;
    public final ImageView h;
    public qoa n;
    public final xg2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public bk8(Context context, int i, View.OnClickListener onClickListener, kqb kqbVar) {
        super(context);
        float f;
        int i2;
        t43 t43Var = t43.h;
        this.a = new fm0(0, this, t43Var, 380L, false);
        this.b = new fm0(1, this, t43Var, 380L, false);
        this.c = kqbVar;
        py pyVar = new py(this, context, kqbVar, (byte) 2);
        this.d = pyVar;
        final byte b = 1;
        pyVar.setAllowTextEntitiesIntersection(true);
        nrb.X(pyVar, pqb.G6, kqbVar);
        nrb.G(pyVar, pqb.Xc, kqbVar);
        nrb.D(pyVar, pqb.H6, kqbVar);
        pyVar.setTextSize(1, 16.0f);
        pyVar.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        pyVar.setBackground(null);
        pyVar.setImeOptions(pyVar.getImeOptions() | TLObject.FLAG_28);
        pyVar.setInputType(pyVar.getInputType() | TLObject.FLAG_14);
        pyVar.setPadding(gl.M(4.0f), gl.M(10.0f), gl.M(4.0f), gl.M(11.0f));
        final byte b2 = 0;
        if (onClickListener != null) {
            int i3 = i == 1 ? 92 : 58;
            boolean z = sc6.a0;
            addView(pyVar, que.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? i3 : 54.0f, 0.0f, !z ? i3 : 54.0f, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(R.drawable.menu_poll_order_24);
            int i4 = pqb.m6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            nrb.s(imageView, i4, kqbVar, mode);
            addView(imageView, que.d(48, 48.0f, (sc6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i5 = pqb.Mi;
            hf0 f0 = pqb.f0(pqb.v0(i5, kqbVar), 1, -1);
            jrb M = nrb.M(i5);
            imageView2.setBackground(f0);
            nrb.j(imageView2, f0, null, M, kqbVar);
            imageView2.setImageResource(R.drawable.poll_remove);
            imageView2.setOnClickListener(onClickListener);
            nrb.s(imageView2, i4, kqbVar, mode);
            imageView2.setContentDescription(sc6.M0(2131751555, null));
            boolean z2 = sc6.a0;
            addView(imageView2, que.d(48, 50.0f, (z2 ? 3 : 5) | 48, z2 ? 3.0f : 0.0f, 0.0f, z2 ? 0.0f : 3.0f, 0.0f));
            qoa qoaVar = new qoa(context);
            this.n = qoaVar;
            qoaVar.setTextSize(13);
            this.n.setGravity((sc6.a0 ? 3 : 5) | 48);
            View view = this.n;
            boolean z3 = sc6.a0;
            addView(view, que.d(48, 24.0f, (z3 ? 3 : 5) | 48, z3 ? 20.0f : 0.0f, 43.0f, z3 ? 0.0f : 20.0f, 0.0f));
            xg2 xg2Var = new xg2(21, kqbVar, context);
            this.r = xg2Var;
            xg2Var.b(-1, i4, pqb.k7);
            xg2Var.setContentDescription(sc6.M0(2131754791, null));
            xg2Var.setDrawUnchecked(true);
            xg2Var.a(true, false);
            xg2Var.setAlpha(0.0f);
            xg2Var.setDrawBackgroundAsArc(8);
            addView(xg2Var, que.d(48, 48.0f, (sc6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            xg2Var.setOnClickListener(new View.OnClickListener(this) { // from class: ak8
                public final /* synthetic */ bk8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b2;
                    bk8 bk8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (bk8Var.r.getTag() != null) {
                                bk8Var.i(bk8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            bk8Var.k(bk8Var);
                            break;
                    }
                }
            });
        } else {
            int i6 = i == 1 ? 70 : 19;
            boolean z4 = sc6.a0;
            addView(pyVar, que.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i6 : 19.0f, 0.0f, z4 ? 19.0f : i6, 0.0f));
        }
        if (i == 1) {
            lz1 lz1Var = new lz1(context);
            this.E = lz1Var;
            nrb.s(lz1Var, pqb.m6, kqbVar, PorterDuff.Mode.SRC_IN);
            lz1Var.j(jz1.e, false);
            int M2 = gl.M(9.5f);
            lz1Var.setPadding(M2, M2, M2, M2);
            lz1Var.setVisibility(8);
            int i7 = this.f == null ? 3 : 38;
            boolean z5 = sc6.a0;
            if (z5) {
                f = i7;
                i2 = 3;
            } else {
                f = 0.0f;
                i2 = 5;
            }
            addView(lz1Var, que.d(48, 48.0f, i2, f, 0.0f, z5 ? 0.0f : i7, 0.0f));
            int i8 = pqb.Mi;
            hf0 f02 = pqb.f0(pqb.v0(i8, kqbVar), 1, -1);
            jrb M3 = nrb.M(i8);
            lz1Var.setBackground(f02);
            nrb.j(lz1Var, f02, null, M3, kqbVar);
            lz1Var.setOnClickListener(new View.OnClickListener(this) { // from class: ak8
                public final /* synthetic */ bk8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    bk8 bk8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (bk8Var.r.getTag() != null) {
                                bk8Var.i(bk8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            bk8Var.k(bk8Var);
                            break;
                    }
                }
            });
            lz1Var.setContentDescription(sc6.M0(2131751153, null));
        }
    }

    @Override // ohb
    public final boolean a() {
        return false;
    }

    public final aj8 b() {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        aj8 aj8Var = new aj8(getContext(), 38);
        this.e = aj8Var;
        aj8Var.setFocusable(false);
        aj8 aj8Var2 = this.e;
        int i = pqb.Mi;
        kqb kqbVar = this.c;
        nrb.R(aj8Var2, pqb.f0(pqb.v0(i, kqbVar), 1, -1), null, nrb.M(i), kqbVar);
        g1f.a(this.e);
        aj8 aj8Var3 = this.e;
        boolean z = sc6.a0;
        addView(aj8Var3, que.d(48, 50.0f, (z ? 3 : 5) | 48, z ? 4.0f : 0.0f, 0.0f, z ? 0.0f : 4.0f, 0.0f));
        lz1 lz1Var = this.E;
        if (lz1Var != null) {
            boolean z2 = sc6.a0;
            lz1Var.setLayoutParams(que.d(48, 48.0f, (z2 ? 3 : 5) | 48, z2 ? 44.0f : 0.0f, 1.0f, z2 ? 0.0f : 44.0f, 0.0f));
        }
        py pyVar = this.d;
        if (pyVar != null) {
            float f = (sc6.a0 ? ((ViewGroup.MarginLayoutParams) pyVar.getLayoutParams()).rightMargin : ((ViewGroup.MarginLayoutParams) pyVar.getLayoutParams()).leftMargin) / gl.p;
            int i2 = (lz1Var != null ? 70 : 19) + 24;
            boolean z3 = sc6.a0;
            int i3 = (z3 ? 5 : 3) | 16;
            float f2 = z3 ? i2 : f;
            if (!z3) {
                f = i2;
            }
            pyVar.setLayoutParams(que.d(-1, -2.0f, i3, f2, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    public final void c(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    @Override // ohb
    public final void d(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void e() {
        this.y = true;
        qoa qoaVar = new qoa(getContext());
        this.n = qoaVar;
        qoaVar.setTextSize(13);
        this.n.setGravity((sc6.a0 ? 3 : 5) | 48);
        qoa qoaVar2 = this.n;
        boolean z = sc6.a0;
        addView(qoaVar2, que.d(48, 24.0f, (z ? 3 : 5) | 48, z ? 20.0f : 0.0f, 17.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(bk8 bk8Var) {
        return false;
    }

    public xg2 getCheckBox() {
        return this.r;
    }

    @Override // ohb
    public EditTextBoldCursor getEditField() {
        return this.d;
    }

    @Override // ohb
    public float getEditFieldBottomOffset() {
        return 0.0f;
    }

    @Override // ohb
    public Editable getEditText() {
        return this.d.getText();
    }

    public lz1 getEmojiButton() {
        return this.E;
    }

    @Override // ohb
    public CharSequence getFieldText() {
        py pyVar = this.d;
        if (pyVar.length() > 0) {
            return pyVar.getText();
        }
        return null;
    }

    @Override // ohb
    public e getParentFragment() {
        return null;
    }

    public String getText() {
        return this.d.getText().toString();
    }

    public EditTextBoldCursor getTextView() {
        return this.d;
    }

    public qoa getTextView2() {
        return this.n;
    }

    public void i(bk8 bk8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        xg2 xg2Var = this.r;
        if (z == (xg2Var.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        xg2Var.setTag(z ? 1 : null);
        ImageView imageView = this.h;
        if (!z2) {
            xg2Var.setAlpha(z ? 1.0f : 0.0f);
            imageView.setAlpha(z ? 0.0f : 1.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.x = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(xg2Var, (Property<xg2, Float>) property, fArr), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, z ? 0.0f : 1.0f));
        this.x.setDuration(180L);
        this.x.start();
    }

    public final void o(CharSequence charSequence, String str, boolean z) {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setTag(null);
        }
        py pyVar = this.d;
        pyVar.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            pyVar.setSelection(pyVar.length());
        }
        pyVar.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xg2 xg2Var = this.r;
        if (xg2Var != null) {
            n(p(), false);
            xg2Var.a(g(this), false);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.w && f()) {
            boolean z = sc6.a0;
            ImageView imageView = this.h;
            if (z) {
                M = 0.0f;
            } else {
                M = gl.M(imageView != null ? 58.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (sc6.a0) {
                i = gl.M(imageView != null ? 58.0f : 20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, pqb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        lz1 lz1Var;
        ImageView imageView;
        py pyVar;
        int size = View.MeasureSpec.getSize(i);
        int i3 = 0;
        while (true) {
            int childCount = getChildCount();
            lz1Var = this.E;
            imageView = this.f;
            pyVar = this.d;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (childAt != pyVar) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30));
                } else if (childAt == lz1Var) {
                    lz1Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30));
                    } else {
                        qoa qoaVar = this.n;
                        if (childAt == qoaVar) {
                            qoaVar.measure(View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(24.0f), TLObject.FLAG_30));
                        } else {
                            xg2 xg2Var = this.r;
                            if (childAt == xg2Var) {
                                xg2Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30));
                            } else {
                                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                                if (layoutParams != null) {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                                } else {
                                    childAt.measure(i, i2);
                                }
                            }
                        }
                    }
                }
            }
            i3++;
        }
        pyVar.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - gl.M(this.F != null ? r9.intValue() : this.n == null ? 42 : imageView == null ? 70 : lz1Var != null ? ep7.Z1 : ep7.F1), TLObject.FLAG_30), 0);
        int measuredHeight = pyVar.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(gl.M(50.0f), pyVar.getMeasuredHeight()) + (this.w ? 1 : 0));
        qoa qoaVar2 = this.n;
        if (qoaVar2 == null || this.y) {
            return;
        }
        qoaVar2.setAlpha(measuredHeight >= gl.M(52.0f) ? 1.0f : 0.0f);
    }

    public boolean p() {
        return false;
    }

    public void setEmojiButtonVisibility(boolean z) {
        this.b.a(z, true);
    }

    @Override // ohb
    public void setFieldText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setIconsColor(int i) {
        kqb kqbVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            nrb.s(imageView, i, kqbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            nrb.s(imageView2, i, kqbVar, PorterDuff.Mode.MULTIPLY);
        }
        lz1 lz1Var = this.E;
        if (lz1Var != null) {
            nrb.s(lz1Var, i, kqbVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        qoa qoaVar = this.n;
        if (qoaVar == null) {
            return;
        }
        qoaVar.l(str, false);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.F = Integer.valueOf(i);
    }

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
        lz1 lz1Var;
        if (i == 0) {
            xg2 xg2Var = this.r;
            if (xg2Var != null) {
                CheckBoxBase checkBoxBase = xg2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                xg2Var.invalidate();
                return;
            }
            return;
        }
        if (i != 1 || (lz1Var = this.E) == null) {
            return;
        }
        float f4 = this.b.e;
        float f5 = 0.85f * f4;
        lz1Var.setScaleX(f5);
        lz1Var.setScaleY(f5);
        lz1Var.setAlpha(f4);
        lz1Var.setVisibility(f4 > 0.0f ? 0 : 8);
        qoa qoaVar = this.n;
        if (qoaVar != null && this.f == null && qoaVar.getVisibility() == 0) {
            aj8 aj8Var = this.e;
            qoa qoaVar2 = this.n;
            if (aj8Var != null) {
                qoaVar2.setTranslationY(gl.M(36.0f));
            } else {
                qoaVar2.setTranslationY(gl.M(26.0f) * f4);
            }
        }
    }

    public void j(boolean z) {
    }

    public void k(bk8 bk8Var) {
    }

    public void l(py pyVar) {
    }

    public void h(py pyVar, ActionMode actionMode) {
    }

    @Override // b94
    public final void v0(float f, int i) {
    }
}
