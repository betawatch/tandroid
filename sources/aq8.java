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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class aq8 extends FrameLayout implements lnb, ab4 {
    public final s02 E;
    public Integer F;
    public final nn0 a;
    public final nn0 b;
    public final iwb c;
    public final a00 d;
    public zo8 e;
    public final ImageView f;
    public final ImageView h;
    public qua n;
    public final mi2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public aq8(Context context, int i, View.OnClickListener onClickListener, iwb iwbVar) {
        super(context);
        float f;
        int i2;
        t63 t63Var = t63.h;
        this.a = new nn0(0, this, t63Var, 380L, false);
        this.b = new nn0(1, this, t63Var, 380L, false);
        this.c = iwbVar;
        a00 a00Var = new a00(this, context, iwbVar, (byte) 2);
        this.d = a00Var;
        final byte b = 1;
        a00Var.setAllowTextEntitiesIntersection(true);
        lxb.X(a00Var, nwb.G6, iwbVar);
        lxb.G(a00Var, nwb.Xc, iwbVar);
        lxb.D(a00Var, nwb.H6, iwbVar);
        a00Var.setTextSize(1, 16.0f);
        a00Var.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        a00Var.setBackground(null);
        a00Var.setImeOptions(a00Var.getImeOptions() | TLObject.FLAG_28);
        a00Var.setInputType(a00Var.getInputType() | TLObject.FLAG_14);
        a00Var.setPadding(bm.M(4.0f), bm.M(10.0f), bm.M(4.0f), bm.M(11.0f));
        final byte b2 = 0;
        if (onClickListener != null) {
            int i3 = i == 1 ? 92 : 58;
            boolean z = kh6.a0;
            addView(a00Var, k1f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? i3 : 54.0f, 0.0f, !z ? i3 : 54.0f, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(R.drawable.menu_poll_order_24);
            int i4 = nwb.m6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            lxb.s(imageView, i4, iwbVar, mode);
            addView(imageView, k1f.d(48, 48.0f, (kh6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i5 = nwb.Ki;
            pg0 f0 = nwb.f0(nwb.w0(i5, iwbVar), 1, -1);
            hxb M = lxb.M(i5);
            imageView2.setBackground(f0);
            lxb.j(imageView2, f0, null, M, iwbVar);
            imageView2.setImageResource(R.drawable.poll_remove);
            imageView2.setOnClickListener(onClickListener);
            lxb.s(imageView2, i4, iwbVar, mode);
            imageView2.setContentDescription(kh6.M0(2131751556, null));
            boolean z2 = kh6.a0;
            addView(imageView2, k1f.d(48, 50.0f, (z2 ? 3 : 5) | 48, z2 ? 3.0f : 0.0f, 0.0f, z2 ? 0.0f : 3.0f, 0.0f));
            qua quaVar = new qua(context);
            this.n = quaVar;
            quaVar.setTextSize(13);
            this.n.setGravity((kh6.a0 ? 3 : 5) | 48);
            View view = this.n;
            boolean z3 = kh6.a0;
            addView(view, k1f.d(48, 24.0f, (z3 ? 3 : 5) | 48, z3 ? 20.0f : 0.0f, 43.0f, z3 ? 0.0f : 20.0f, 0.0f));
            mi2 mi2Var = new mi2(21, iwbVar, context);
            this.r = mi2Var;
            mi2Var.b(-1, i4, nwb.k7);
            mi2Var.setContentDescription(kh6.M0(2131754791, null));
            mi2Var.setDrawUnchecked(true);
            mi2Var.a(true, false);
            mi2Var.setAlpha(0.0f);
            mi2Var.setDrawBackgroundAsArc(8);
            addView(mi2Var, k1f.d(48, 48.0f, (kh6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            mi2Var.setOnClickListener(new View.OnClickListener(this) { // from class: zp8
                public final /* synthetic */ aq8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b2;
                    aq8 aq8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (aq8Var.r.getTag() != null) {
                                aq8Var.i(aq8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            aq8Var.k(aq8Var);
                            break;
                    }
                }
            });
        } else {
            int i6 = i == 1 ? 70 : 19;
            boolean z4 = kh6.a0;
            addView(a00Var, k1f.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i6 : 19.0f, 0.0f, z4 ? 19.0f : i6, 0.0f));
        }
        if (i == 1) {
            s02 s02Var = new s02(context);
            this.E = s02Var;
            lxb.s(s02Var, nwb.m6, iwbVar, PorterDuff.Mode.SRC_IN);
            s02Var.j(q02.e, false);
            int M2 = bm.M(9.5f);
            s02Var.setPadding(M2, M2, M2, M2);
            s02Var.setVisibility(8);
            int i7 = this.f == null ? 3 : 38;
            boolean z5 = kh6.a0;
            if (z5) {
                f = i7;
                i2 = 3;
            } else {
                f = 0.0f;
                i2 = 5;
            }
            addView(s02Var, k1f.d(48, 48.0f, i2, f, 0.0f, z5 ? 0.0f : i7, 0.0f));
            int i8 = nwb.Ki;
            pg0 f02 = nwb.f0(nwb.w0(i8, iwbVar), 1, -1);
            hxb M3 = lxb.M(i8);
            s02Var.setBackground(f02);
            lxb.j(s02Var, f02, null, M3, iwbVar);
            s02Var.setOnClickListener(new View.OnClickListener(this) { // from class: zp8
                public final /* synthetic */ aq8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    aq8 aq8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (aq8Var.r.getTag() != null) {
                                aq8Var.i(aq8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            aq8Var.k(aq8Var);
                            break;
                    }
                }
            });
            s02Var.setContentDescription(kh6.M0(2131751154, null));
        }
    }

    @Override // lnb
    public final boolean a() {
        return false;
    }

    public final zo8 b() {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        zo8 zo8Var = new zo8(getContext(), 38);
        this.e = zo8Var;
        zo8Var.setFocusable(false);
        zo8 zo8Var2 = this.e;
        int i = nwb.Ki;
        iwb iwbVar = this.c;
        lxb.R(zo8Var2, nwb.f0(nwb.w0(i, iwbVar), 1, -1), null, lxb.M(i), iwbVar);
        w7f.a(this.e);
        zo8 zo8Var3 = this.e;
        boolean z = kh6.a0;
        addView(zo8Var3, k1f.d(48, 50.0f, (z ? 3 : 5) | 48, z ? 4.0f : 0.0f, 0.0f, z ? 0.0f : 4.0f, 0.0f));
        s02 s02Var = this.E;
        if (s02Var != null) {
            boolean z2 = kh6.a0;
            s02Var.setLayoutParams(k1f.d(48, 48.0f, (z2 ? 3 : 5) | 48, z2 ? 44.0f : 0.0f, 1.0f, z2 ? 0.0f : 44.0f, 0.0f));
        }
        a00 a00Var = this.d;
        if (a00Var != null) {
            float f = (kh6.a0 ? ((ViewGroup.MarginLayoutParams) a00Var.getLayoutParams()).rightMargin : ((ViewGroup.MarginLayoutParams) a00Var.getLayoutParams()).leftMargin) / bm.p;
            int i2 = (s02Var != null ? 70 : 19) + 24;
            boolean z3 = kh6.a0;
            int i3 = (z3 ? 5 : 3) | 16;
            float f2 = z3 ? i2 : f;
            if (!z3) {
                f = i2;
            }
            a00Var.setLayoutParams(k1f.d(-1, -2.0f, i3, f2, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    public final void c(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    @Override // lnb
    public final void d(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void e() {
        this.y = true;
        qua quaVar = new qua(getContext());
        this.n = quaVar;
        quaVar.setTextSize(13);
        this.n.setGravity((kh6.a0 ? 3 : 5) | 48);
        qua quaVar2 = this.n;
        boolean z = kh6.a0;
        addView(quaVar2, k1f.d(48, 24.0f, (z ? 3 : 5) | 48, z ? 20.0f : 0.0f, 17.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(aq8 aq8Var) {
        return false;
    }

    public mi2 getCheckBox() {
        return this.r;
    }

    @Override // lnb
    public EditTextBoldCursor getEditField() {
        return this.d;
    }

    @Override // lnb
    public float getEditFieldBottomOffset() {
        return 0.0f;
    }

    @Override // lnb
    public Editable getEditText() {
        return this.d.getText();
    }

    public s02 getEmojiButton() {
        return this.E;
    }

    @Override // lnb
    public CharSequence getFieldText() {
        a00 a00Var = this.d;
        if (a00Var.length() > 0) {
            return a00Var.getText();
        }
        return null;
    }

    @Override // lnb
    public e getParentFragment() {
        return null;
    }

    public String getText() {
        return this.d.getText().toString();
    }

    public EditTextBoldCursor getTextView() {
        return this.d;
    }

    public qua getTextView2() {
        return this.n;
    }

    public void i(aq8 aq8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        mi2 mi2Var = this.r;
        if (z == (mi2Var.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        mi2Var.setTag(z ? 1 : null);
        ImageView imageView = this.h;
        if (!z2) {
            mi2Var.setAlpha(z ? 1.0f : 0.0f);
            imageView.setAlpha(z ? 0.0f : 1.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.x = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(mi2Var, (Property<mi2, Float>) property, fArr), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, z ? 0.0f : 1.0f));
        this.x.setDuration(180L);
        this.x.start();
    }

    public final void o(CharSequence charSequence, String str, boolean z) {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setTag(null);
        }
        a00 a00Var = this.d;
        a00Var.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            a00Var.setSelection(a00Var.length());
        }
        a00Var.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        mi2 mi2Var = this.r;
        if (mi2Var != null) {
            n(p(), false);
            mi2Var.a(g(this), false);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.w && f()) {
            boolean z = kh6.a0;
            ImageView imageView = this.h;
            if (z) {
                M = 0.0f;
            } else {
                M = bm.M(imageView != null ? 58.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (kh6.a0) {
                i = bm.M(imageView != null ? 58.0f : 20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, nwb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        s02 s02Var;
        ImageView imageView;
        a00 a00Var;
        int size = View.MeasureSpec.getSize(i);
        int i3 = 0;
        while (true) {
            int childCount = getChildCount();
            s02Var = this.E;
            imageView = this.f;
            a00Var = this.d;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (childAt != a00Var) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                } else if (childAt == s02Var) {
                    s02Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                    } else {
                        qua quaVar = this.n;
                        if (childAt == quaVar) {
                            quaVar.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_30));
                        } else {
                            mi2 mi2Var = this.r;
                            if (childAt == mi2Var) {
                                mi2Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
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
        a00Var.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - bm.M(this.F != null ? r9.intValue() : this.n == null ? 42 : imageView == null ? 70 : s02Var != null ? dv7.Z1 : dv7.G1), TLObject.FLAG_30), 0);
        int measuredHeight = a00Var.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(bm.M(50.0f), a00Var.getMeasuredHeight()) + (this.w ? 1 : 0));
        qua quaVar2 = this.n;
        if (quaVar2 == null || this.y) {
            return;
        }
        quaVar2.setAlpha(measuredHeight >= bm.M(52.0f) ? 1.0f : 0.0f);
    }

    public boolean p() {
        return false;
    }

    public void setEmojiButtonVisibility(boolean z) {
        this.b.a(z, true);
    }

    @Override // lnb
    public void setFieldText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setIconsColor(int i) {
        iwb iwbVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            lxb.s(imageView, i, iwbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            lxb.s(imageView2, i, iwbVar, PorterDuff.Mode.MULTIPLY);
        }
        s02 s02Var = this.E;
        if (s02Var != null) {
            lxb.s(s02Var, i, iwbVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        qua quaVar = this.n;
        if (quaVar == null) {
            return;
        }
        quaVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.F = Integer.valueOf(i);
    }

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        s02 s02Var;
        if (i == 0) {
            mi2 mi2Var = this.r;
            if (mi2Var != null) {
                CheckBoxBase checkBoxBase = mi2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                mi2Var.invalidate();
                return;
            }
            return;
        }
        if (i != 1 || (s02Var = this.E) == null) {
            return;
        }
        float f4 = this.b.e;
        float f5 = 0.85f * f4;
        s02Var.setScaleX(f5);
        s02Var.setScaleY(f5);
        s02Var.setAlpha(f4);
        s02Var.setVisibility(f4 > 0.0f ? 0 : 8);
        qua quaVar = this.n;
        if (quaVar != null && this.f == null && quaVar.getVisibility() == 0) {
            zo8 zo8Var = this.e;
            qua quaVar2 = this.n;
            if (zo8Var != null) {
                quaVar2.setTranslationY(bm.M(36.0f));
            } else {
                quaVar2.setTranslationY(bm.M(26.0f) * f4);
            }
        }
    }

    public void j(boolean z) {
    }

    public void k(aq8 aq8Var) {
    }

    public void l(a00 a00Var) {
    }

    @Override // ab4
    public final void D(float f, int i) {
    }

    public void h(a00 a00Var, ActionMode actionMode) {
    }
}
