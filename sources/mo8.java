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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class mo8 extends FrameLayout implements hmb, sa4 {
    public final j02 E;
    public Integer F;
    public final dn0 a;
    public final dn0 b;
    public final hvb c;
    public final pz d;
    public ln8 e;
    public final ImageView f;
    public final ImageView h;
    public gta n;
    public final di2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public mo8(Context context, int i, View.OnClickListener onClickListener, hvb hvbVar) {
        super(context);
        float f;
        int i2;
        j63 j63Var = j63.h;
        this.a = new dn0(0, this, j63Var, 380L, false);
        this.b = new dn0(1, this, j63Var, 380L, false);
        this.c = hvbVar;
        pz pzVar = new pz(this, context, hvbVar, (byte) 2);
        this.d = pzVar;
        final byte b = 1;
        pzVar.setAllowTextEntitiesIntersection(true);
        jwb.X(pzVar, lvb.G6, hvbVar);
        jwb.G(pzVar, lvb.Xc, hvbVar);
        jwb.D(pzVar, lvb.H6, hvbVar);
        pzVar.setTextSize(1, 16.0f);
        pzVar.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        pzVar.setBackground(null);
        pzVar.setImeOptions(pzVar.getImeOptions() | TLObject.FLAG_28);
        pzVar.setInputType(pzVar.getInputType() | TLObject.FLAG_14);
        pzVar.setPadding(pl.M(4.0f), pl.M(10.0f), pl.M(4.0f), pl.M(11.0f));
        final byte b2 = 0;
        if (onClickListener != null) {
            int i3 = i == 1 ? 92 : 58;
            boolean z = ag6.a0;
            addView(pzVar, j0f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? i3 : 54.0f, 0.0f, !z ? i3 : 54.0f, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(R.drawable.menu_poll_order_24);
            int i4 = lvb.m6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            jwb.s(imageView, i4, hvbVar, mode);
            addView(imageView, j0f.d(48, 48.0f, (ag6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i5 = lvb.Mi;
            fg0 f0 = lvb.f0(lvb.v0(i5, hvbVar), 1, -1);
            fwb M = jwb.M(i5);
            imageView2.setBackground(f0);
            jwb.j(imageView2, f0, null, M, hvbVar);
            imageView2.setImageResource(R.drawable.poll_remove);
            imageView2.setOnClickListener(onClickListener);
            jwb.s(imageView2, i4, hvbVar, mode);
            imageView2.setContentDescription(ag6.M0(2131751555, null));
            boolean z2 = ag6.a0;
            addView(imageView2, j0f.d(48, 50.0f, (z2 ? 3 : 5) | 48, z2 ? 3.0f : 0.0f, 0.0f, z2 ? 0.0f : 3.0f, 0.0f));
            gta gtaVar = new gta(context);
            this.n = gtaVar;
            gtaVar.setTextSize(13);
            this.n.setGravity((ag6.a0 ? 3 : 5) | 48);
            View view = this.n;
            boolean z3 = ag6.a0;
            addView(view, j0f.d(48, 24.0f, (z3 ? 3 : 5) | 48, z3 ? 20.0f : 0.0f, 43.0f, z3 ? 0.0f : 20.0f, 0.0f));
            di2 di2Var = new di2(21, hvbVar, context);
            this.r = di2Var;
            di2Var.b(-1, i4, lvb.k7);
            di2Var.setContentDescription(ag6.M0(2131754791, null));
            di2Var.setDrawUnchecked(true);
            di2Var.a(true, false);
            di2Var.setAlpha(0.0f);
            di2Var.setDrawBackgroundAsArc(8);
            addView(di2Var, j0f.d(48, 48.0f, (ag6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            di2Var.setOnClickListener(new View.OnClickListener(this) { // from class: lo8
                public final /* synthetic */ mo8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b2;
                    mo8 mo8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (mo8Var.r.getTag() != null) {
                                mo8Var.i(mo8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            mo8Var.k(mo8Var);
                            break;
                    }
                }
            });
        } else {
            int i6 = i == 1 ? 70 : 19;
            boolean z4 = ag6.a0;
            addView(pzVar, j0f.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i6 : 19.0f, 0.0f, z4 ? 19.0f : i6, 0.0f));
        }
        if (i == 1) {
            j02 j02Var = new j02(context);
            this.E = j02Var;
            jwb.s(j02Var, lvb.m6, hvbVar, PorterDuff.Mode.SRC_IN);
            j02Var.j(h02.e, false);
            int M2 = pl.M(9.5f);
            j02Var.setPadding(M2, M2, M2, M2);
            j02Var.setVisibility(8);
            int i7 = this.f == null ? 3 : 38;
            boolean z5 = ag6.a0;
            if (z5) {
                f = i7;
                i2 = 3;
            } else {
                f = 0.0f;
                i2 = 5;
            }
            addView(j02Var, j0f.d(48, 48.0f, i2, f, 0.0f, z5 ? 0.0f : i7, 0.0f));
            int i8 = lvb.Mi;
            fg0 f02 = lvb.f0(lvb.v0(i8, hvbVar), 1, -1);
            fwb M3 = jwb.M(i8);
            j02Var.setBackground(f02);
            jwb.j(j02Var, f02, null, M3, hvbVar);
            j02Var.setOnClickListener(new View.OnClickListener(this) { // from class: lo8
                public final /* synthetic */ mo8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    mo8 mo8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (mo8Var.r.getTag() != null) {
                                mo8Var.i(mo8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            mo8Var.k(mo8Var);
                            break;
                    }
                }
            });
            j02Var.setContentDescription(ag6.M0(2131751153, null));
        }
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        j02 j02Var;
        if (i == 0) {
            di2 di2Var = this.r;
            if (di2Var != null) {
                CheckBoxBase checkBoxBase = di2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                di2Var.invalidate();
                return;
            }
            return;
        }
        if (i != 1 || (j02Var = this.E) == null) {
            return;
        }
        float f4 = this.b.e;
        float f5 = 0.85f * f4;
        j02Var.setScaleX(f5);
        j02Var.setScaleY(f5);
        j02Var.setAlpha(f4);
        j02Var.setVisibility(f4 > 0.0f ? 0 : 8);
        gta gtaVar = this.n;
        if (gtaVar != null && this.f == null && gtaVar.getVisibility() == 0) {
            ln8 ln8Var = this.e;
            gta gtaVar2 = this.n;
            if (ln8Var != null) {
                gtaVar2.setTranslationY(pl.M(36.0f));
            } else {
                gtaVar2.setTranslationY(pl.M(26.0f) * f4);
            }
        }
    }

    @Override // hmb
    public final boolean a() {
        return false;
    }

    public final ln8 b() {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ln8 ln8Var = new ln8(getContext(), 38);
        this.e = ln8Var;
        ln8Var.setFocusable(false);
        ln8 ln8Var2 = this.e;
        int i = lvb.Mi;
        hvb hvbVar = this.c;
        jwb.R(ln8Var2, lvb.f0(lvb.v0(i, hvbVar), 1, -1), null, jwb.M(i), hvbVar);
        x6f.a(this.e);
        ln8 ln8Var3 = this.e;
        boolean z = ag6.a0;
        addView(ln8Var3, j0f.d(48, 50.0f, (z ? 3 : 5) | 48, z ? 4.0f : 0.0f, 0.0f, z ? 0.0f : 4.0f, 0.0f));
        j02 j02Var = this.E;
        if (j02Var != null) {
            boolean z2 = ag6.a0;
            j02Var.setLayoutParams(j0f.d(48, 48.0f, (z2 ? 3 : 5) | 48, z2 ? 44.0f : 0.0f, 1.0f, z2 ? 0.0f : 44.0f, 0.0f));
        }
        pz pzVar = this.d;
        if (pzVar != null) {
            float f = (ag6.a0 ? ((ViewGroup.MarginLayoutParams) pzVar.getLayoutParams()).rightMargin : ((ViewGroup.MarginLayoutParams) pzVar.getLayoutParams()).leftMargin) / pl.p;
            int i2 = (j02Var != null ? 70 : 19) + 24;
            boolean z3 = ag6.a0;
            int i3 = (z3 ? 5 : 3) | 16;
            float f2 = z3 ? i2 : f;
            if (!z3) {
                f = i2;
            }
            pzVar.setLayoutParams(j0f.d(-1, -2.0f, i3, f2, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    public final void c(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    @Override // hmb
    public final void d(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void e() {
        this.y = true;
        gta gtaVar = new gta(getContext());
        this.n = gtaVar;
        gtaVar.setTextSize(13);
        this.n.setGravity((ag6.a0 ? 3 : 5) | 48);
        gta gtaVar2 = this.n;
        boolean z = ag6.a0;
        addView(gtaVar2, j0f.d(48, 24.0f, (z ? 3 : 5) | 48, z ? 20.0f : 0.0f, 17.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(mo8 mo8Var) {
        return false;
    }

    public di2 getCheckBox() {
        return this.r;
    }

    @Override // hmb
    public EditTextBoldCursor getEditField() {
        return this.d;
    }

    @Override // hmb
    public float getEditFieldBottomOffset() {
        return 0.0f;
    }

    @Override // hmb
    public Editable getEditText() {
        return this.d.getText();
    }

    public j02 getEmojiButton() {
        return this.E;
    }

    @Override // hmb
    public CharSequence getFieldText() {
        pz pzVar = this.d;
        if (pzVar.length() > 0) {
            return pzVar.getText();
        }
        return null;
    }

    @Override // hmb
    public e getParentFragment() {
        return null;
    }

    public String getText() {
        return this.d.getText().toString();
    }

    public EditTextBoldCursor getTextView() {
        return this.d;
    }

    public gta getTextView2() {
        return this.n;
    }

    public void i(mo8 mo8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        di2 di2Var = this.r;
        if (z == (di2Var.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        di2Var.setTag(z ? 1 : null);
        ImageView imageView = this.h;
        if (!z2) {
            di2Var.setAlpha(z ? 1.0f : 0.0f);
            imageView.setAlpha(z ? 0.0f : 1.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.x = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(di2Var, (Property<di2, Float>) property, fArr), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, z ? 0.0f : 1.0f));
        this.x.setDuration(180L);
        this.x.start();
    }

    public final void o(CharSequence charSequence, String str, boolean z) {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setTag(null);
        }
        pz pzVar = this.d;
        pzVar.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            pzVar.setSelection(pzVar.length());
        }
        pzVar.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        di2 di2Var = this.r;
        if (di2Var != null) {
            n(p(), false);
            di2Var.a(g(this), false);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.w && f()) {
            boolean z = ag6.a0;
            ImageView imageView = this.h;
            if (z) {
                M = 0.0f;
            } else {
                M = pl.M(imageView != null ? 58.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ag6.a0) {
                i = pl.M(imageView != null ? 58.0f : 20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, lvb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        j02 j02Var;
        ImageView imageView;
        pz pzVar;
        int size = View.MeasureSpec.getSize(i);
        int i3 = 0;
        while (true) {
            int childCount = getChildCount();
            j02Var = this.E;
            imageView = this.f;
            pzVar = this.d;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (childAt != pzVar) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30));
                } else if (childAt == j02Var) {
                    j02Var.measure(View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30));
                    } else {
                        gta gtaVar = this.n;
                        if (childAt == gtaVar) {
                            gtaVar.measure(View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(24.0f), TLObject.FLAG_30));
                        } else {
                            di2 di2Var = this.r;
                            if (childAt == di2Var) {
                                di2Var.measure(View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30));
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
        pzVar.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - pl.M(this.F != null ? r9.intValue() : this.n == null ? 42 : imageView == null ? 70 : j02Var != null ? rt7.Z1 : rt7.G1), TLObject.FLAG_30), 0);
        int measuredHeight = pzVar.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(pl.M(50.0f), pzVar.getMeasuredHeight()) + (this.w ? 1 : 0));
        gta gtaVar2 = this.n;
        if (gtaVar2 == null || this.y) {
            return;
        }
        gtaVar2.setAlpha(measuredHeight >= pl.M(52.0f) ? 1.0f : 0.0f);
    }

    public boolean p() {
        return false;
    }

    public void setEmojiButtonVisibility(boolean z) {
        this.b.a(z, true);
    }

    @Override // hmb
    public void setFieldText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setIconsColor(int i) {
        hvb hvbVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            jwb.s(imageView, i, hvbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            jwb.s(imageView2, i, hvbVar, PorterDuff.Mode.MULTIPLY);
        }
        j02 j02Var = this.E;
        if (j02Var != null) {
            jwb.s(j02Var, i, hvbVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        gta gtaVar = this.n;
        if (gtaVar == null) {
            return;
        }
        gtaVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.F = Integer.valueOf(i);
    }

    public void j(boolean z) {
    }

    public void k(mo8 mo8Var) {
    }

    public void l(pz pzVar) {
    }

    @Override // sa4
    public final void J(float f, int i) {
    }

    public void h(pz pzVar, ActionMode actionMode) {
    }
}
