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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class qp8 extends FrameLayout implements hnb, za4 {
    public final p02 E;
    public Integer F;
    public final on0 a;
    public final on0 b;
    public final ewb c;
    public final zz d;
    public po8 e;
    public final ImageView f;
    public final ImageView h;
    public kua n;
    public final mi2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public qp8(Context context, int i, View.OnClickListener onClickListener, ewb ewbVar) {
        super(context);
        float f;
        int i2;
        r63 r63Var = r63.h;
        this.a = new on0(0, this, r63Var, 380L, false);
        this.b = new on0(1, this, r63Var, 380L, false);
        this.c = ewbVar;
        zz zzVar = new zz(this, context, ewbVar, (byte) 2);
        this.d = zzVar;
        final byte b = 1;
        zzVar.setAllowTextEntitiesIntersection(true);
        hxb.X(zzVar, jwb.G6, ewbVar);
        hxb.G(zzVar, jwb.Xc, ewbVar);
        hxb.D(zzVar, jwb.H6, ewbVar);
        zzVar.setTextSize(1, 16.0f);
        zzVar.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        zzVar.setBackground(null);
        zzVar.setImeOptions(zzVar.getImeOptions() | TLObject.FLAG_28);
        zzVar.setInputType(zzVar.getInputType() | TLObject.FLAG_14);
        zzVar.setPadding(am.M(4.0f), am.M(10.0f), am.M(4.0f), am.M(11.0f));
        final byte b2 = 0;
        if (onClickListener != null) {
            int i3 = i == 1 ? 92 : 58;
            boolean z = jh6.a0;
            addView(zzVar, b1f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? i3 : 54.0f, 0.0f, !z ? i3 : 54.0f, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(R.drawable.menu_poll_order_24);
            int i4 = jwb.m6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            hxb.s(imageView, i4, ewbVar, mode);
            addView(imageView, b1f.d(48, 48.0f, (jh6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i5 = jwb.Ki;
            pg0 f0 = jwb.f0(jwb.w0(i5, ewbVar), 1, -1);
            dxb M = hxb.M(i5);
            imageView2.setBackground(f0);
            hxb.j(imageView2, f0, null, M, ewbVar);
            imageView2.setImageResource(R.drawable.poll_remove);
            imageView2.setOnClickListener(onClickListener);
            hxb.s(imageView2, i4, ewbVar, mode);
            imageView2.setContentDescription(jh6.M0(2131751557, null));
            boolean z2 = jh6.a0;
            addView(imageView2, b1f.d(48, 50.0f, (z2 ? 3 : 5) | 48, z2 ? 3.0f : 0.0f, 0.0f, z2 ? 0.0f : 3.0f, 0.0f));
            kua kuaVar = new kua(context);
            this.n = kuaVar;
            kuaVar.setTextSize(13);
            this.n.setGravity((jh6.a0 ? 3 : 5) | 48);
            View view = this.n;
            boolean z3 = jh6.a0;
            addView(view, b1f.d(48, 24.0f, (z3 ? 3 : 5) | 48, z3 ? 20.0f : 0.0f, 43.0f, z3 ? 0.0f : 20.0f, 0.0f));
            mi2 mi2Var = new mi2(21, ewbVar, context);
            this.r = mi2Var;
            mi2Var.b(-1, i4, jwb.k7);
            mi2Var.setContentDescription(jh6.M0(2131754791, null));
            mi2Var.setDrawUnchecked(true);
            mi2Var.a(true, false);
            mi2Var.setAlpha(0.0f);
            mi2Var.setDrawBackgroundAsArc(8);
            addView(mi2Var, b1f.d(48, 48.0f, (jh6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            mi2Var.setOnClickListener(new View.OnClickListener(this) { // from class: pp8
                public final /* synthetic */ qp8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b2;
                    qp8 qp8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (qp8Var.r.getTag() != null) {
                                qp8Var.i(qp8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            qp8Var.k(qp8Var);
                            break;
                    }
                }
            });
        } else {
            int i6 = i == 1 ? 70 : 19;
            boolean z4 = jh6.a0;
            addView(zzVar, b1f.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i6 : 19.0f, 0.0f, z4 ? 19.0f : i6, 0.0f));
        }
        if (i == 1) {
            p02 p02Var = new p02(context);
            this.E = p02Var;
            hxb.s(p02Var, jwb.m6, ewbVar, PorterDuff.Mode.SRC_IN);
            p02Var.j(n02.e, false);
            int M2 = am.M(9.5f);
            p02Var.setPadding(M2, M2, M2, M2);
            p02Var.setVisibility(8);
            int i7 = this.f == null ? 3 : 38;
            boolean z5 = jh6.a0;
            if (z5) {
                f = i7;
                i2 = 3;
            } else {
                f = 0.0f;
                i2 = 5;
            }
            addView(p02Var, b1f.d(48, 48.0f, i2, f, 0.0f, z5 ? 0.0f : i7, 0.0f));
            int i8 = jwb.Ki;
            pg0 f02 = jwb.f0(jwb.w0(i8, ewbVar), 1, -1);
            dxb M3 = hxb.M(i8);
            p02Var.setBackground(f02);
            hxb.j(p02Var, f02, null, M3, ewbVar);
            p02Var.setOnClickListener(new View.OnClickListener(this) { // from class: pp8
                public final /* synthetic */ qp8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    qp8 qp8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (qp8Var.r.getTag() != null) {
                                qp8Var.i(qp8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            qp8Var.k(qp8Var);
                            break;
                    }
                }
            });
            p02Var.setContentDescription(jh6.M0(2131751155, null));
        }
    }

    @Override // hnb
    public final boolean a() {
        return false;
    }

    public final po8 b() {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        po8 po8Var = new po8(getContext(), 38);
        this.e = po8Var;
        po8Var.setFocusable(false);
        po8 po8Var2 = this.e;
        int i = jwb.Ki;
        ewb ewbVar = this.c;
        hxb.R(po8Var2, jwb.f0(jwb.w0(i, ewbVar), 1, -1), null, hxb.M(i), ewbVar);
        n7f.a(this.e);
        po8 po8Var3 = this.e;
        boolean z = jh6.a0;
        addView(po8Var3, b1f.d(48, 50.0f, (z ? 3 : 5) | 48, z ? 4.0f : 0.0f, 0.0f, z ? 0.0f : 4.0f, 0.0f));
        p02 p02Var = this.E;
        if (p02Var != null) {
            boolean z2 = jh6.a0;
            p02Var.setLayoutParams(b1f.d(48, 48.0f, (z2 ? 3 : 5) | 48, z2 ? 44.0f : 0.0f, 1.0f, z2 ? 0.0f : 44.0f, 0.0f));
        }
        zz zzVar = this.d;
        if (zzVar != null) {
            float f = (jh6.a0 ? ((ViewGroup.MarginLayoutParams) zzVar.getLayoutParams()).rightMargin : ((ViewGroup.MarginLayoutParams) zzVar.getLayoutParams()).leftMargin) / am.p;
            int i2 = (p02Var != null ? 70 : 19) + 24;
            boolean z3 = jh6.a0;
            int i3 = (z3 ? 5 : 3) | 16;
            float f2 = z3 ? i2 : f;
            if (!z3) {
                f = i2;
            }
            zzVar.setLayoutParams(b1f.d(-1, -2.0f, i3, f2, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    public final void c(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    @Override // hnb
    public final void d(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void e() {
        this.y = true;
        kua kuaVar = new kua(getContext());
        this.n = kuaVar;
        kuaVar.setTextSize(13);
        this.n.setGravity((jh6.a0 ? 3 : 5) | 48);
        kua kuaVar2 = this.n;
        boolean z = jh6.a0;
        addView(kuaVar2, b1f.d(48, 24.0f, (z ? 3 : 5) | 48, z ? 20.0f : 0.0f, 17.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(qp8 qp8Var) {
        return false;
    }

    public mi2 getCheckBox() {
        return this.r;
    }

    @Override // hnb
    public EditTextBoldCursor getEditField() {
        return this.d;
    }

    @Override // hnb
    public float getEditFieldBottomOffset() {
        return 0.0f;
    }

    @Override // hnb
    public Editable getEditText() {
        return this.d.getText();
    }

    public p02 getEmojiButton() {
        return this.E;
    }

    @Override // hnb
    public CharSequence getFieldText() {
        zz zzVar = this.d;
        if (zzVar.length() > 0) {
            return zzVar.getText();
        }
        return null;
    }

    @Override // hnb
    public e getParentFragment() {
        return null;
    }

    public String getText() {
        return this.d.getText().toString();
    }

    public EditTextBoldCursor getTextView() {
        return this.d;
    }

    public kua getTextView2() {
        return this.n;
    }

    public void i(qp8 qp8Var, boolean z) {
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
        zz zzVar = this.d;
        zzVar.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            zzVar.setSelection(zzVar.length());
        }
        zzVar.setHint(str);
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
            boolean z = jh6.a0;
            ImageView imageView = this.h;
            if (z) {
                M = 0.0f;
            } else {
                M = am.M(imageView != null ? 58.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (jh6.a0) {
                i = am.M(imageView != null ? 58.0f : 20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, jwb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        p02 p02Var;
        ImageView imageView;
        zz zzVar;
        int size = View.MeasureSpec.getSize(i);
        int i3 = 0;
        while (true) {
            int childCount = getChildCount();
            p02Var = this.E;
            imageView = this.f;
            zzVar = this.d;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (childAt != zzVar) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(am.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(48.0f), TLObject.FLAG_30));
                } else if (childAt == p02Var) {
                    p02Var.measure(View.MeasureSpec.makeMeasureSpec(am.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(48.0f), TLObject.FLAG_30));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(am.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(48.0f), TLObject.FLAG_30));
                    } else {
                        kua kuaVar = this.n;
                        if (childAt == kuaVar) {
                            kuaVar.measure(View.MeasureSpec.makeMeasureSpec(am.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(24.0f), TLObject.FLAG_30));
                        } else {
                            mi2 mi2Var = this.r;
                            if (childAt == mi2Var) {
                                mi2Var.measure(View.MeasureSpec.makeMeasureSpec(am.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(48.0f), TLObject.FLAG_30));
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
        zzVar.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - am.M(this.F != null ? r9.intValue() : this.n == null ? 42 : imageView == null ? 70 : p02Var != null ? ru7.Z1 : ru7.G1), TLObject.FLAG_30), 0);
        int measuredHeight = zzVar.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(am.M(50.0f), zzVar.getMeasuredHeight()) + (this.w ? 1 : 0));
        kua kuaVar2 = this.n;
        if (kuaVar2 == null || this.y) {
            return;
        }
        kuaVar2.setAlpha(measuredHeight >= am.M(52.0f) ? 1.0f : 0.0f);
    }

    public boolean p() {
        return false;
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        p02 p02Var;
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
        if (i != 1 || (p02Var = this.E) == null) {
            return;
        }
        float f4 = this.b.e;
        float f5 = 0.85f * f4;
        p02Var.setScaleX(f5);
        p02Var.setScaleY(f5);
        p02Var.setAlpha(f4);
        p02Var.setVisibility(f4 > 0.0f ? 0 : 8);
        kua kuaVar = this.n;
        if (kuaVar != null && this.f == null && kuaVar.getVisibility() == 0) {
            po8 po8Var = this.e;
            kua kuaVar2 = this.n;
            if (po8Var != null) {
                kuaVar2.setTranslationY(am.M(36.0f));
            } else {
                kuaVar2.setTranslationY(am.M(26.0f) * f4);
            }
        }
    }

    public void setEmojiButtonVisibility(boolean z) {
        this.b.a(z, true);
    }

    @Override // hnb
    public void setFieldText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setIconsColor(int i) {
        ewb ewbVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            hxb.s(imageView, i, ewbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            hxb.s(imageView2, i, ewbVar, PorterDuff.Mode.MULTIPLY);
        }
        p02 p02Var = this.E;
        if (p02Var != null) {
            hxb.s(p02Var, i, ewbVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        kua kuaVar = this.n;
        if (kuaVar == null) {
            return;
        }
        kuaVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.F = Integer.valueOf(i);
    }

    public void j(boolean z) {
    }

    public void k(qp8 qp8Var) {
    }

    public void l(zz zzVar) {
    }

    @Override // za4
    public final void I(float f, int i) {
    }

    public void h(zz zzVar, ActionMode actionMode) {
    }
}
