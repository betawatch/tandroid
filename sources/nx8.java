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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class nx8 extends FrameLayout implements exb, df4 {
    public final r12 H;
    public Integer I;
    public final fo0 a;
    public final fo0 b;
    public final f6c c;
    public final g00 d;
    public mw8 e;
    public final ImageView f;
    public final ImageView h;
    public t3b n;
    public final ck2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public nx8(Context context, int i, View.OnClickListener onClickListener, f6c f6cVar) {
        super(context);
        float f;
        int i2;
        i83 i83Var = i83.h;
        this.a = new fo0(0, this, i83Var, 380L, false);
        this.b = new fo0(1, this, i83Var, 380L, false);
        this.c = f6cVar;
        g00 g00Var = new g00(this, context, f6cVar, (byte) 2);
        this.d = g00Var;
        final byte b = 1;
        g00Var.setAllowTextEntitiesIntersection(true);
        m7c.X(g00Var, j6c.A6, f6cVar);
        m7c.G(g00Var, j6c.Rc, f6cVar);
        m7c.D(g00Var, j6c.B6, f6cVar);
        g00Var.setTextSize(1, 16.0f);
        g00Var.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        g00Var.setBackground(null);
        g00Var.setImeOptions(g00Var.getImeOptions() | TLObject.FLAG_28);
        g00Var.setInputType(g00Var.getInputType() | TLObject.FLAG_14);
        g00Var.setPadding(cm.M(4.0f), cm.M(10.0f), cm.M(4.0f), cm.M(11.0f));
        final byte b2 = 0;
        if (onClickListener != null) {
            int i3 = i == 1 ? 92 : 58;
            boolean z = on6.a0;
            addView(g00Var, zdf.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? i3 : 54.0f, 0.0f, !z ? i3 : 54.0f, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(R.drawable.menu_poll_order_24);
            int i4 = j6c.g6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            m7c.s(imageView, i4, f6cVar, mode);
            addView(imageView, zdf.d(48, 48.0f, (on6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i5 = j6c.Ei;
            w2a c0 = j6c.c0(j6c.u0(i5, f6cVar), 1, -1);
            i7c M = m7c.M(i5);
            imageView2.setBackground(c0);
            m7c.j(imageView2, c0, null, M, f6cVar);
            imageView2.setImageResource(R.drawable.poll_remove);
            imageView2.setOnClickListener(onClickListener);
            m7c.s(imageView2, i4, f6cVar, mode);
            imageView2.setContentDescription(on6.M0(2131751557, null));
            boolean z2 = on6.a0;
            addView(imageView2, zdf.d(48, 50.0f, (z2 ? 3 : 5) | 48, z2 ? 3.0f : 0.0f, 0.0f, z2 ? 0.0f : 3.0f, 0.0f));
            t3b t3bVar = new t3b(context);
            this.n = t3bVar;
            t3bVar.setTextSize(13);
            this.n.setGravity((on6.a0 ? 3 : 5) | 48);
            View view = this.n;
            boolean z3 = on6.a0;
            addView(view, zdf.d(48, 24.0f, (z3 ? 3 : 5) | 48, z3 ? 20.0f : 0.0f, 43.0f, z3 ? 0.0f : 20.0f, 0.0f));
            ck2 ck2Var = new ck2(21, f6cVar, context);
            this.r = ck2Var;
            ck2Var.b(-1, i4, j6c.e7);
            ck2Var.setContentDescription(on6.M0(2131754791, null));
            ck2Var.setDrawUnchecked(true);
            ck2Var.a(true, false);
            ck2Var.setAlpha(0.0f);
            ck2Var.setDrawBackgroundAsArc(8);
            addView(ck2Var, zdf.d(48, 48.0f, (on6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ck2Var.setOnClickListener(new View.OnClickListener(this) { // from class: mx8
                public final /* synthetic */ nx8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b2;
                    nx8 nx8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (nx8Var.r.getTag() != null) {
                                nx8Var.i(nx8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            nx8Var.k(nx8Var);
                            break;
                    }
                }
            });
        } else {
            int i6 = i == 1 ? 70 : 19;
            boolean z4 = on6.a0;
            addView(g00Var, zdf.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i6 : 19.0f, 0.0f, z4 ? 19.0f : i6, 0.0f));
        }
        if (i == 1) {
            r12 r12Var = new r12(context);
            this.H = r12Var;
            m7c.s(r12Var, j6c.g6, f6cVar, PorterDuff.Mode.SRC_IN);
            r12Var.j(p12.e, false);
            int M2 = cm.M(9.5f);
            r12Var.setPadding(M2, M2, M2, M2);
            r12Var.setVisibility(8);
            int i7 = this.f == null ? 3 : 38;
            boolean z5 = on6.a0;
            if (z5) {
                f = i7;
                i2 = 3;
            } else {
                f = 0.0f;
                i2 = 5;
            }
            addView(r12Var, zdf.d(48, 48.0f, i2, f, 0.0f, z5 ? 0.0f : i7, 0.0f));
            int i8 = j6c.Ei;
            w2a c02 = j6c.c0(j6c.u0(i8, f6cVar), 1, -1);
            i7c M3 = m7c.M(i8);
            r12Var.setBackground(c02);
            m7c.j(r12Var, c02, null, M3, f6cVar);
            r12Var.setOnClickListener(new View.OnClickListener(this) { // from class: mx8
                public final /* synthetic */ nx8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    nx8 nx8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (nx8Var.r.getTag() != null) {
                                nx8Var.i(nx8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            nx8Var.k(nx8Var);
                            break;
                    }
                }
            });
            r12Var.setContentDescription(on6.M0(2131751155, null));
        }
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        r12 r12Var;
        if (i == 0) {
            ck2 ck2Var = this.r;
            if (ck2Var != null) {
                CheckBoxBase checkBoxBase = ck2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                ck2Var.invalidate();
                return;
            }
            return;
        }
        if (i != 1 || (r12Var = this.H) == null) {
            return;
        }
        float f4 = this.b.e;
        float f5 = 0.85f * f4;
        r12Var.setScaleX(f5);
        r12Var.setScaleY(f5);
        r12Var.setAlpha(f4);
        r12Var.setVisibility(f4 > 0.0f ? 0 : 8);
        t3b t3bVar = this.n;
        if (t3bVar != null && this.f == null && t3bVar.getVisibility() == 0) {
            mw8 mw8Var = this.e;
            t3b t3bVar2 = this.n;
            if (mw8Var != null) {
                t3bVar2.setTranslationY(cm.M(36.0f));
            } else {
                t3bVar2.setTranslationY(cm.M(26.0f) * f4);
            }
        }
    }

    @Override // exb
    public final boolean a() {
        return false;
    }

    public final mw8 b() {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        mw8 mw8Var = new mw8(getContext(), 38);
        this.e = mw8Var;
        mw8Var.setFocusable(false);
        mw8 mw8Var2 = this.e;
        int i = j6c.Ei;
        f6c f6cVar = this.c;
        m7c.R(mw8Var2, j6c.c0(j6c.u0(i, f6cVar), 1, -1), null, m7c.M(i), f6cVar);
        nkf.a(this.e);
        mw8 mw8Var3 = this.e;
        boolean z = on6.a0;
        addView(mw8Var3, zdf.d(48, 50.0f, (z ? 3 : 5) | 48, z ? 4.0f : 0.0f, 0.0f, z ? 0.0f : 4.0f, 0.0f));
        r12 r12Var = this.H;
        if (r12Var != null) {
            boolean z2 = on6.a0;
            r12Var.setLayoutParams(zdf.d(48, 48.0f, (z2 ? 3 : 5) | 48, z2 ? 44.0f : 0.0f, 1.0f, z2 ? 0.0f : 44.0f, 0.0f));
        }
        g00 g00Var = this.d;
        if (g00Var != null) {
            float f = (on6.a0 ? ((ViewGroup.MarginLayoutParams) g00Var.getLayoutParams()).rightMargin : ((ViewGroup.MarginLayoutParams) g00Var.getLayoutParams()).leftMargin) / cm.p;
            int i2 = (r12Var != null ? 70 : 19) + 24;
            boolean z3 = on6.a0;
            int i3 = (z3 ? 5 : 3) | 16;
            float f2 = z3 ? i2 : f;
            if (!z3) {
                f = i2;
            }
            g00Var.setLayoutParams(zdf.d(-1, -2.0f, i3, f2, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    @Override // exb
    public final void c(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void d(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void e() {
        this.y = true;
        t3b t3bVar = new t3b(getContext());
        this.n = t3bVar;
        t3bVar.setTextSize(13);
        this.n.setGravity((on6.a0 ? 3 : 5) | 48);
        t3b t3bVar2 = this.n;
        boolean z = on6.a0;
        addView(t3bVar2, zdf.d(48, 24.0f, (z ? 3 : 5) | 48, z ? 20.0f : 0.0f, 17.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(nx8 nx8Var) {
        return false;
    }

    public ck2 getCheckBox() {
        return this.r;
    }

    @Override // exb
    public EditTextBoldCursor getEditField() {
        return this.d;
    }

    @Override // exb
    public float getEditFieldBottomOffset() {
        return 0.0f;
    }

    @Override // exb
    public Editable getEditText() {
        return this.d.getText();
    }

    public r12 getEmojiButton() {
        return this.H;
    }

    @Override // exb
    public CharSequence getFieldText() {
        g00 g00Var = this.d;
        if (g00Var.length() > 0) {
            return g00Var.getText();
        }
        return null;
    }

    @Override // exb
    public e getParentFragment() {
        return null;
    }

    public String getText() {
        return this.d.getText().toString();
    }

    public EditTextBoldCursor getTextView() {
        return this.d;
    }

    public t3b getTextView2() {
        return this.n;
    }

    public void i(nx8 nx8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        ck2 ck2Var = this.r;
        if (z == (ck2Var.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        ck2Var.setTag(z ? 1 : null);
        ImageView imageView = this.h;
        if (!z2) {
            ck2Var.setAlpha(z ? 1.0f : 0.0f);
            imageView.setAlpha(z ? 0.0f : 1.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.x = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(ck2Var, (Property<ck2, Float>) property, fArr), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, z ? 0.0f : 1.0f));
        this.x.setDuration(180L);
        this.x.start();
    }

    public final void o(CharSequence charSequence, String str, boolean z) {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setTag(null);
        }
        g00 g00Var = this.d;
        g00Var.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            g00Var.setSelection(g00Var.length());
        }
        g00Var.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ck2 ck2Var = this.r;
        if (ck2Var != null) {
            n(p(), false);
            ck2Var.a(g(this), false);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.w && f()) {
            boolean z = on6.a0;
            ImageView imageView = this.h;
            if (z) {
                M = 0.0f;
            } else {
                M = cm.M(imageView != null ? 58.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (on6.a0) {
                i = cm.M(imageView != null ? 58.0f : 20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, j6c.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        r12 r12Var;
        ImageView imageView;
        g00 g00Var;
        int size = View.MeasureSpec.getSize(i);
        int i3 = 0;
        while (true) {
            int childCount = getChildCount();
            r12Var = this.H;
            imageView = this.f;
            g00Var = this.d;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (childAt != g00Var) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), TLObject.FLAG_30));
                } else if (childAt == r12Var) {
                    r12Var.measure(View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), TLObject.FLAG_30));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), TLObject.FLAG_30));
                    } else {
                        t3b t3bVar = this.n;
                        if (childAt == t3bVar) {
                            t3bVar.measure(View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(24.0f), TLObject.FLAG_30));
                        } else {
                            ck2 ck2Var = this.r;
                            if (childAt == ck2Var) {
                                ck2Var.measure(View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), TLObject.FLAG_30));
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
        g00Var.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - cm.M(this.I != null ? r9.intValue() : this.n == null ? 42 : imageView == null ? 70 : r12Var != null ? v18.Z1 : v18.G1), TLObject.FLAG_30), 0);
        int measuredHeight = g00Var.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(cm.M(50.0f), g00Var.getMeasuredHeight()) + (this.w ? 1 : 0));
        t3b t3bVar2 = this.n;
        if (t3bVar2 == null || this.y) {
            return;
        }
        t3bVar2.setAlpha(measuredHeight >= cm.M(52.0f) ? 1.0f : 0.0f);
    }

    public boolean p() {
        return false;
    }

    public void setEmojiButtonVisibility(boolean z) {
        this.b.a(z, true);
    }

    @Override // exb
    public void setFieldText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setIconsColor(int i) {
        f6c f6cVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            m7c.s(imageView, i, f6cVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            m7c.s(imageView2, i, f6cVar, PorterDuff.Mode.MULTIPLY);
        }
        r12 r12Var = this.H;
        if (r12Var != null) {
            m7c.s(r12Var, i, f6cVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        t3b t3bVar = this.n;
        if (t3bVar == null) {
            return;
        }
        t3bVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.I = Integer.valueOf(i);
    }

    public void j(boolean z) {
    }

    public void k(nx8 nx8Var) {
    }

    public void l(g00 g00Var) {
    }

    public void h(g00 g00Var, ActionMode actionMode) {
    }

    @Override // df4
    public final void z0(float f, int i) {
    }
}
