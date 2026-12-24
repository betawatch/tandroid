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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class az8 extends FrameLayout implements gzb, hg4 {
    public final o22 H;
    public Integer I;
    public final fp0 a;
    public final fp0 b;
    public final h8c c;
    public final g10 d;
    public zx8 e;
    public final ImageView f;
    public final ImageView h;
    public p5b n;
    public final fl2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public az8(Context context, int i, View.OnClickListener onClickListener, h8c h8cVar) {
        super(context);
        float f;
        int i2;
        m93 m93Var = m93.h;
        this.a = new fp0(0, this, m93Var, 380L, false);
        this.b = new fp0(1, this, m93Var, 380L, false);
        this.c = h8cVar;
        g10 g10Var = new g10(this, context, h8cVar, (byte) 2);
        this.d = g10Var;
        final byte b = 1;
        g10Var.setAllowTextEntitiesIntersection(true);
        n9c.X(g10Var, l8c.A6, h8cVar);
        n9c.G(g10Var, l8c.Rc, h8cVar);
        n9c.D(g10Var, l8c.B6, h8cVar);
        g10Var.setTextSize(1, 16.0f);
        g10Var.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        g10Var.setBackground(null);
        g10Var.setImeOptions(g10Var.getImeOptions() | TLObject.FLAG_28);
        g10Var.setInputType(g10Var.getInputType() | TLObject.FLAG_14);
        g10Var.setPadding(cn.M(4.0f), cn.M(10.0f), cn.M(4.0f), cn.M(11.0f));
        final byte b2 = 0;
        if (onClickListener != null) {
            int i3 = i == 1 ? 92 : 58;
            boolean z = xo6.a0;
            addView(g10Var, mgf.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? i3 : 54.0f, 0.0f, !z ? i3 : 54.0f, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(R.drawable.menu_poll_order_24);
            int i4 = l8c.g6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            n9c.s(imageView, i4, h8cVar, mode);
            addView(imageView, mgf.d(48, 48.0f, (xo6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i5 = l8c.Ei;
            l4a d0 = l8c.d0(l8c.u0(i5, h8cVar), 1, -1);
            j9c M = n9c.M(i5);
            imageView2.setBackground(d0);
            n9c.j(imageView2, d0, null, M, h8cVar);
            imageView2.setImageResource(R.drawable.poll_remove);
            imageView2.setOnClickListener(onClickListener);
            n9c.s(imageView2, i4, h8cVar, mode);
            imageView2.setContentDescription(xo6.M0(2131751521, null));
            boolean z2 = xo6.a0;
            addView(imageView2, mgf.d(48, 50.0f, (z2 ? 3 : 5) | 48, z2 ? 3.0f : 0.0f, 0.0f, z2 ? 0.0f : 3.0f, 0.0f));
            p5b p5bVar = new p5b(context);
            this.n = p5bVar;
            p5bVar.setTextSize(13);
            this.n.setGravity((xo6.a0 ? 3 : 5) | 48);
            View view = this.n;
            boolean z3 = xo6.a0;
            addView(view, mgf.d(48, 24.0f, (z3 ? 3 : 5) | 48, z3 ? 20.0f : 0.0f, 43.0f, z3 ? 0.0f : 20.0f, 0.0f));
            fl2 fl2Var = new fl2(21, h8cVar, context);
            this.r = fl2Var;
            fl2Var.b(-1, i4, l8c.e7);
            fl2Var.setContentDescription(xo6.M0(2131754791, null));
            fl2Var.setDrawUnchecked(true);
            fl2Var.a(true, false);
            fl2Var.setAlpha(0.0f);
            fl2Var.setDrawBackgroundAsArc(8);
            addView(fl2Var, mgf.d(48, 48.0f, (xo6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            fl2Var.setOnClickListener(new View.OnClickListener(this) { // from class: zy8
                public final /* synthetic */ az8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b2;
                    az8 az8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (az8Var.r.getTag() != null) {
                                az8Var.i(az8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            az8Var.k(az8Var);
                            break;
                    }
                }
            });
        } else {
            int i6 = i == 1 ? 70 : 19;
            boolean z4 = xo6.a0;
            addView(g10Var, mgf.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i6 : 19.0f, 0.0f, z4 ? 19.0f : i6, 0.0f));
        }
        if (i == 1) {
            o22 o22Var = new o22(context);
            this.H = o22Var;
            n9c.s(o22Var, l8c.g6, h8cVar, PorterDuff.Mode.SRC_IN);
            o22Var.j(m22.e, false);
            int M2 = cn.M(9.5f);
            o22Var.setPadding(M2, M2, M2, M2);
            o22Var.setVisibility(8);
            int i7 = this.f == null ? 3 : 38;
            boolean z5 = xo6.a0;
            if (z5) {
                f = i7;
                i2 = 3;
            } else {
                f = 0.0f;
                i2 = 5;
            }
            addView(o22Var, mgf.d(48, 48.0f, i2, f, 0.0f, z5 ? 0.0f : i7, 0.0f));
            int i8 = l8c.Ei;
            l4a d02 = l8c.d0(l8c.u0(i8, h8cVar), 1, -1);
            j9c M3 = n9c.M(i8);
            o22Var.setBackground(d02);
            n9c.j(o22Var, d02, null, M3, h8cVar);
            o22Var.setOnClickListener(new View.OnClickListener(this) { // from class: zy8
                public final /* synthetic */ az8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    az8 az8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (az8Var.r.getTag() != null) {
                                az8Var.i(az8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            az8Var.k(az8Var);
                            break;
                    }
                }
            });
            o22Var.setContentDescription(xo6.M0(2131751119, null));
        }
    }

    @Override // gzb
    public final boolean a() {
        return false;
    }

    public final zx8 b() {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        zx8 zx8Var = new zx8(getContext(), 38);
        this.e = zx8Var;
        zx8Var.setFocusable(false);
        zx8 zx8Var2 = this.e;
        int i = l8c.Ei;
        h8c h8cVar = this.c;
        n9c.R(zx8Var2, l8c.d0(l8c.u0(i, h8cVar), 1, -1), null, n9c.M(i), h8cVar);
        anf.a(this.e);
        zx8 zx8Var3 = this.e;
        boolean z = xo6.a0;
        addView(zx8Var3, mgf.d(48, 50.0f, (z ? 3 : 5) | 48, z ? 4.0f : 0.0f, 0.0f, z ? 0.0f : 4.0f, 0.0f));
        o22 o22Var = this.H;
        if (o22Var != null) {
            boolean z2 = xo6.a0;
            o22Var.setLayoutParams(mgf.d(48, 48.0f, (z2 ? 3 : 5) | 48, z2 ? 44.0f : 0.0f, 1.0f, z2 ? 0.0f : 44.0f, 0.0f));
        }
        g10 g10Var = this.d;
        if (g10Var != null) {
            float f = (xo6.a0 ? ((ViewGroup.MarginLayoutParams) g10Var.getLayoutParams()).rightMargin : ((ViewGroup.MarginLayoutParams) g10Var.getLayoutParams()).leftMargin) / cn.p;
            int i2 = (o22Var != null ? 70 : 19) + 24;
            boolean z3 = xo6.a0;
            int i3 = (z3 ? 5 : 3) | 16;
            float f2 = z3 ? i2 : f;
            if (!z3) {
                f = i2;
            }
            g10Var.setLayoutParams(mgf.d(-1, -2.0f, i3, f2, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    @Override // gzb
    public final void c(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void d(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void e() {
        this.y = true;
        p5b p5bVar = new p5b(getContext());
        this.n = p5bVar;
        p5bVar.setTextSize(13);
        this.n.setGravity((xo6.a0 ? 3 : 5) | 48);
        p5b p5bVar2 = this.n;
        boolean z = xo6.a0;
        addView(p5bVar2, mgf.d(48, 24.0f, (z ? 3 : 5) | 48, z ? 20.0f : 0.0f, 17.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(az8 az8Var) {
        return false;
    }

    public fl2 getCheckBox() {
        return this.r;
    }

    @Override // gzb
    public EditTextBoldCursor getEditField() {
        return this.d;
    }

    @Override // gzb
    public float getEditFieldBottomOffset() {
        return 0.0f;
    }

    @Override // gzb
    public Editable getEditText() {
        return this.d.getText();
    }

    public o22 getEmojiButton() {
        return this.H;
    }

    @Override // gzb
    public CharSequence getFieldText() {
        g10 g10Var = this.d;
        if (g10Var.length() > 0) {
            return g10Var.getText();
        }
        return null;
    }

    @Override // gzb
    public e getParentFragment() {
        return null;
    }

    public String getText() {
        return this.d.getText().toString();
    }

    public EditTextBoldCursor getTextView() {
        return this.d;
    }

    public p5b getTextView2() {
        return this.n;
    }

    public void i(az8 az8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        fl2 fl2Var = this.r;
        if (z == (fl2Var.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        fl2Var.setTag(z ? 1 : null);
        ImageView imageView = this.h;
        if (!z2) {
            fl2Var.setAlpha(z ? 1.0f : 0.0f);
            imageView.setAlpha(z ? 0.0f : 1.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.x = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(fl2Var, (Property<fl2, Float>) property, fArr), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, z ? 0.0f : 1.0f));
        this.x.setDuration(180L);
        this.x.start();
    }

    public final void o(CharSequence charSequence, String str, boolean z) {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setTag(null);
        }
        g10 g10Var = this.d;
        g10Var.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            g10Var.setSelection(g10Var.length());
        }
        g10Var.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        fl2 fl2Var = this.r;
        if (fl2Var != null) {
            n(p(), false);
            fl2Var.a(g(this), false);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.w && f()) {
            boolean z = xo6.a0;
            ImageView imageView = this.h;
            if (z) {
                M = 0.0f;
            } else {
                M = cn.M(imageView != null ? 58.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xo6.a0) {
                i = cn.M(imageView != null ? 58.0f : 20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, l8c.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        o22 o22Var;
        ImageView imageView;
        g10 g10Var;
        int size = View.MeasureSpec.getSize(i);
        int i3 = 0;
        while (true) {
            int childCount = getChildCount();
            o22Var = this.H;
            imageView = this.f;
            g10Var = this.d;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (childAt != g10Var) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30));
                } else if (childAt == o22Var) {
                    o22Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30));
                    } else {
                        p5b p5bVar = this.n;
                        if (childAt == p5bVar) {
                            p5bVar.measure(View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), TLObject.FLAG_30));
                        } else {
                            fl2 fl2Var = this.r;
                            if (childAt == fl2Var) {
                                fl2Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30));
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
        g10Var.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - cn.M(this.I != null ? r9.intValue() : this.n == null ? 42 : imageView == null ? 70 : o22Var != null ? j38.Z1 : j38.G1), TLObject.FLAG_30), 0);
        int measuredHeight = g10Var.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(cn.M(50.0f), g10Var.getMeasuredHeight()) + (this.w ? 1 : 0));
        p5b p5bVar2 = this.n;
        if (p5bVar2 == null || this.y) {
            return;
        }
        p5bVar2.setAlpha(measuredHeight >= cn.M(52.0f) ? 1.0f : 0.0f);
    }

    public boolean p() {
        return false;
    }

    public void setEmojiButtonVisibility(boolean z) {
        this.b.a(z, true);
    }

    @Override // gzb
    public void setFieldText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setIconsColor(int i) {
        h8c h8cVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            n9c.s(imageView, i, h8cVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            n9c.s(imageView2, i, h8cVar, PorterDuff.Mode.MULTIPLY);
        }
        o22 o22Var = this.H;
        if (o22Var != null) {
            n9c.s(o22Var, i, h8cVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        p5b p5bVar = this.n;
        if (p5bVar == null) {
            return;
        }
        p5bVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.I = Integer.valueOf(i);
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        o22 o22Var;
        if (i == 0) {
            fl2 fl2Var = this.r;
            if (fl2Var != null) {
                CheckBoxBase checkBoxBase = fl2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                fl2Var.invalidate();
                return;
            }
            return;
        }
        if (i != 1 || (o22Var = this.H) == null) {
            return;
        }
        float f4 = this.b.e;
        float f5 = 0.85f * f4;
        o22Var.setScaleX(f5);
        o22Var.setScaleY(f5);
        o22Var.setAlpha(f4);
        o22Var.setVisibility(f4 > 0.0f ? 0 : 8);
        p5b p5bVar = this.n;
        if (p5bVar != null && this.f == null && p5bVar.getVisibility() == 0) {
            zx8 zx8Var = this.e;
            p5b p5bVar2 = this.n;
            if (zx8Var != null) {
                p5bVar2.setTranslationY(cn.M(36.0f));
            } else {
                p5bVar2.setTranslationY(cn.M(26.0f) * f4);
            }
        }
    }

    public void j(boolean z) {
    }

    public void k(az8 az8Var) {
    }

    public void l(g10 g10Var) {
    }

    public void h(g10 g10Var, ActionMode actionMode) {
    }

    @Override // hg4
    public final void v0(float f, int i) {
    }
}
