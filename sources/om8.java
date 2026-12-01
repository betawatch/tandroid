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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class om8 extends FrameLayout implements akb, z94 {
    public final wz1 E;
    public Integer F;
    public final qm0 a;
    public final qm0 b;
    public final ysb c;
    public final bz d;
    public nl8 e;
    public final ImageView f;
    public final ImageView h;
    public dra n;
    public final qh2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public om8(Context context, int i, View.OnClickListener onClickListener, ysb ysbVar) {
        super(context);
        float f;
        int i2;
        q53 q53Var = q53.h;
        this.a = new qm0(0, this, q53Var, 380L, false);
        this.b = new qm0(1, this, q53Var, 380L, false);
        this.c = ysbVar;
        bz bzVar = new bz(this, context, ysbVar, (byte) 2);
        this.d = bzVar;
        final byte b = 1;
        bzVar.setAllowTextEntitiesIntersection(true);
        aub.X(bzVar, ctb.G6, ysbVar);
        aub.G(bzVar, ctb.Xc, ysbVar);
        aub.D(bzVar, ctb.H6, ysbVar);
        bzVar.setTextSize(1, 16.0f);
        bzVar.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        bzVar.setBackground(null);
        bzVar.setImeOptions(bzVar.getImeOptions() | TLObject.FLAG_28);
        bzVar.setInputType(bzVar.getInputType() | TLObject.FLAG_14);
        bzVar.setPadding(gl.M(4.0f), gl.M(10.0f), gl.M(4.0f), gl.M(11.0f));
        final byte b2 = 0;
        if (onClickListener != null) {
            int i3 = i == 1 ? 92 : 58;
            boolean z = ve6.a0;
            addView(bzVar, uxe.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? i3 : 54.0f, 0.0f, !z ? i3 : 54.0f, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(R.drawable.menu_poll_order_24);
            int i4 = ctb.m6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            aub.s(imageView, i4, ysbVar, mode);
            addView(imageView, uxe.d(48, 48.0f, (ve6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i5 = ctb.Mi;
            rf0 f0 = ctb.f0(ctb.v0(i5, ysbVar), 1, -1);
            wtb M = aub.M(i5);
            imageView2.setBackground(f0);
            aub.j(imageView2, f0, null, M, ysbVar);
            imageView2.setImageResource(R.drawable.poll_remove);
            imageView2.setOnClickListener(onClickListener);
            aub.s(imageView2, i4, ysbVar, mode);
            imageView2.setContentDescription(ve6.M0(2131751555, null));
            boolean z2 = ve6.a0;
            addView(imageView2, uxe.d(48, 50.0f, (z2 ? 3 : 5) | 48, z2 ? 3.0f : 0.0f, 0.0f, z2 ? 0.0f : 3.0f, 0.0f));
            dra draVar = new dra(context);
            this.n = draVar;
            draVar.setTextSize(13);
            this.n.setGravity((ve6.a0 ? 3 : 5) | 48);
            View view = this.n;
            boolean z3 = ve6.a0;
            addView(view, uxe.d(48, 24.0f, (z3 ? 3 : 5) | 48, z3 ? 20.0f : 0.0f, 43.0f, z3 ? 0.0f : 20.0f, 0.0f));
            qh2 qh2Var = new qh2(21, ysbVar, context);
            this.r = qh2Var;
            qh2Var.b(-1, i4, ctb.k7);
            qh2Var.setContentDescription(ve6.M0(2131754791, null));
            qh2Var.setDrawUnchecked(true);
            qh2Var.a(true, false);
            qh2Var.setAlpha(0.0f);
            qh2Var.setDrawBackgroundAsArc(8);
            addView(qh2Var, uxe.d(48, 48.0f, (ve6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            qh2Var.setOnClickListener(new View.OnClickListener(this) { // from class: nm8
                public final /* synthetic */ om8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b2;
                    om8 om8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (om8Var.r.getTag() != null) {
                                om8Var.i(om8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            om8Var.k(om8Var);
                            break;
                    }
                }
            });
        } else {
            int i6 = i == 1 ? 70 : 19;
            boolean z4 = ve6.a0;
            addView(bzVar, uxe.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i6 : 19.0f, 0.0f, z4 ? 19.0f : i6, 0.0f));
        }
        if (i == 1) {
            wz1 wz1Var = new wz1(context);
            this.E = wz1Var;
            aub.s(wz1Var, ctb.m6, ysbVar, PorterDuff.Mode.SRC_IN);
            wz1Var.j(uz1.e, false);
            int M2 = gl.M(9.5f);
            wz1Var.setPadding(M2, M2, M2, M2);
            wz1Var.setVisibility(8);
            int i7 = this.f == null ? 3 : 38;
            boolean z5 = ve6.a0;
            if (z5) {
                f = i7;
                i2 = 3;
            } else {
                f = 0.0f;
                i2 = 5;
            }
            addView(wz1Var, uxe.d(48, 48.0f, i2, f, 0.0f, z5 ? 0.0f : i7, 0.0f));
            int i8 = ctb.Mi;
            rf0 f02 = ctb.f0(ctb.v0(i8, ysbVar), 1, -1);
            wtb M3 = aub.M(i8);
            wz1Var.setBackground(f02);
            aub.j(wz1Var, f02, null, M3, ysbVar);
            wz1Var.setOnClickListener(new View.OnClickListener(this) { // from class: nm8
                public final /* synthetic */ om8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    om8 om8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (om8Var.r.getTag() != null) {
                                om8Var.i(om8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            om8Var.k(om8Var);
                            break;
                    }
                }
            });
            wz1Var.setContentDescription(ve6.M0(2131751153, null));
        }
    }

    @Override // akb
    public final boolean a() {
        return false;
    }

    public final nl8 b() {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        nl8 nl8Var = new nl8(getContext(), 38);
        this.e = nl8Var;
        nl8Var.setFocusable(false);
        nl8 nl8Var2 = this.e;
        int i = ctb.Mi;
        ysb ysbVar = this.c;
        aub.R(nl8Var2, ctb.f0(ctb.v0(i, ysbVar), 1, -1), null, aub.M(i), ysbVar);
        f4f.a(this.e);
        nl8 nl8Var3 = this.e;
        boolean z = ve6.a0;
        addView(nl8Var3, uxe.d(48, 50.0f, (z ? 3 : 5) | 48, z ? 4.0f : 0.0f, 0.0f, z ? 0.0f : 4.0f, 0.0f));
        wz1 wz1Var = this.E;
        if (wz1Var != null) {
            boolean z2 = ve6.a0;
            wz1Var.setLayoutParams(uxe.d(48, 48.0f, (z2 ? 3 : 5) | 48, z2 ? 44.0f : 0.0f, 1.0f, z2 ? 0.0f : 44.0f, 0.0f));
        }
        bz bzVar = this.d;
        if (bzVar != null) {
            float f = (ve6.a0 ? ((ViewGroup.MarginLayoutParams) bzVar.getLayoutParams()).rightMargin : ((ViewGroup.MarginLayoutParams) bzVar.getLayoutParams()).leftMargin) / gl.p;
            int i2 = (wz1Var != null ? 70 : 19) + 24;
            boolean z3 = ve6.a0;
            int i3 = (z3 ? 5 : 3) | 16;
            float f2 = z3 ? i2 : f;
            if (!z3) {
                f = i2;
            }
            bzVar.setLayoutParams(uxe.d(-1, -2.0f, i3, f2, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    public final void c(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    @Override // akb
    public final void d(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void e() {
        this.y = true;
        dra draVar = new dra(getContext());
        this.n = draVar;
        draVar.setTextSize(13);
        this.n.setGravity((ve6.a0 ? 3 : 5) | 48);
        dra draVar2 = this.n;
        boolean z = ve6.a0;
        addView(draVar2, uxe.d(48, 24.0f, (z ? 3 : 5) | 48, z ? 20.0f : 0.0f, 17.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(om8 om8Var) {
        return false;
    }

    public qh2 getCheckBox() {
        return this.r;
    }

    @Override // akb
    public EditTextBoldCursor getEditField() {
        return this.d;
    }

    @Override // akb
    public float getEditFieldBottomOffset() {
        return 0.0f;
    }

    @Override // akb
    public Editable getEditText() {
        return this.d.getText();
    }

    public wz1 getEmojiButton() {
        return this.E;
    }

    @Override // akb
    public CharSequence getFieldText() {
        bz bzVar = this.d;
        if (bzVar.length() > 0) {
            return bzVar.getText();
        }
        return null;
    }

    @Override // akb
    public e getParentFragment() {
        return null;
    }

    public String getText() {
        return this.d.getText().toString();
    }

    public EditTextBoldCursor getTextView() {
        return this.d;
    }

    public dra getTextView2() {
        return this.n;
    }

    public void i(om8 om8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        qh2 qh2Var = this.r;
        if (z == (qh2Var.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        qh2Var.setTag(z ? 1 : null);
        ImageView imageView = this.h;
        if (!z2) {
            qh2Var.setAlpha(z ? 1.0f : 0.0f);
            imageView.setAlpha(z ? 0.0f : 1.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.x = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(qh2Var, (Property<qh2, Float>) property, fArr), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, z ? 0.0f : 1.0f));
        this.x.setDuration(180L);
        this.x.start();
    }

    public final void o(CharSequence charSequence, String str, boolean z) {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setTag(null);
        }
        bz bzVar = this.d;
        bzVar.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            bzVar.setSelection(bzVar.length());
        }
        bzVar.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qh2 qh2Var = this.r;
        if (qh2Var != null) {
            n(p(), false);
            qh2Var.a(g(this), false);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.w && f()) {
            boolean z = ve6.a0;
            ImageView imageView = this.h;
            if (z) {
                M = 0.0f;
            } else {
                M = gl.M(imageView != null ? 58.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ve6.a0) {
                i = gl.M(imageView != null ? 58.0f : 20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ctb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        wz1 wz1Var;
        ImageView imageView;
        bz bzVar;
        int size = View.MeasureSpec.getSize(i);
        int i3 = 0;
        while (true) {
            int childCount = getChildCount();
            wz1Var = this.E;
            imageView = this.f;
            bzVar = this.d;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (childAt != bzVar) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30));
                } else if (childAt == wz1Var) {
                    wz1Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30));
                    } else {
                        dra draVar = this.n;
                        if (childAt == draVar) {
                            draVar.measure(View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(24.0f), TLObject.FLAG_30));
                        } else {
                            qh2 qh2Var = this.r;
                            if (childAt == qh2Var) {
                                qh2Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30));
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
        bzVar.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - gl.M(this.F != null ? r9.intValue() : this.n == null ? 42 : imageView == null ? 70 : wz1Var != null ? nr7.Z1 : nr7.F1), TLObject.FLAG_30), 0);
        int measuredHeight = bzVar.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(gl.M(50.0f), bzVar.getMeasuredHeight()) + (this.w ? 1 : 0));
        dra draVar2 = this.n;
        if (draVar2 == null || this.y) {
            return;
        }
        draVar2.setAlpha(measuredHeight >= gl.M(52.0f) ? 1.0f : 0.0f);
    }

    public boolean p() {
        return false;
    }

    public void setEmojiButtonVisibility(boolean z) {
        this.b.a(z, true);
    }

    @Override // akb
    public void setFieldText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setIconsColor(int i) {
        ysb ysbVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            aub.s(imageView, i, ysbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            aub.s(imageView2, i, ysbVar, PorterDuff.Mode.MULTIPLY);
        }
        wz1 wz1Var = this.E;
        if (wz1Var != null) {
            aub.s(wz1Var, i, ysbVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        dra draVar = this.n;
        if (draVar == null) {
            return;
        }
        draVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.F = Integer.valueOf(i);
    }

    @Override // z94
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        wz1 wz1Var;
        if (i == 0) {
            qh2 qh2Var = this.r;
            if (qh2Var != null) {
                CheckBoxBase checkBoxBase = qh2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                qh2Var.invalidate();
                return;
            }
            return;
        }
        if (i != 1 || (wz1Var = this.E) == null) {
            return;
        }
        float f4 = this.b.e;
        float f5 = 0.85f * f4;
        wz1Var.setScaleX(f5);
        wz1Var.setScaleY(f5);
        wz1Var.setAlpha(f4);
        wz1Var.setVisibility(f4 > 0.0f ? 0 : 8);
        dra draVar = this.n;
        if (draVar != null && this.f == null && draVar.getVisibility() == 0) {
            nl8 nl8Var = this.e;
            dra draVar2 = this.n;
            if (nl8Var != null) {
                draVar2.setTranslationY(gl.M(36.0f));
            } else {
                draVar2.setTranslationY(gl.M(26.0f) * f4);
            }
        }
    }

    public void j(boolean z) {
    }

    public void k(om8 om8Var) {
    }

    public void l(bz bzVar) {
    }

    @Override // z94
    public final void D(float f, int i) {
    }

    public void h(bz bzVar, ActionMode actionMode) {
    }
}
