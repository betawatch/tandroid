// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class p49 extends FrameLayout implements xue {
    public static final o67 L;
    public static final o67 M;
    public static final o67 N;
    public static final o67 O;
    public long H;
    public final t72 I;
    public float J;
    public ValueAnimator K;
    public boolean a;
    public final int b;
    public final o49 c;
    public final xg0 d;
    public final nka e;
    public final vf0 f;
    public final vf0 h;
    public int n;
    public final md0 r;
    public final View s;
    public final u38 w;
    public final ave x;
    public final boolean y;

    static {
        int i = eve.s6;
        L = new o67(R.drawable.msg_mini_checks, i);
        o67 o67Var = new o67(R.drawable.msg_reactions, i);
        o67Var.g = 16;
        o67Var.h = 16;
        o67Var.i = 5.66f;
        M = o67Var;
        int i2 = eve.Qk;
        N = new o67(R.drawable.mini_repost_story, i2);
        O = new o67(R.drawable.mini_forward_story, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p49(int i, int i2, ave aveVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        float f2;
        this.r = new md0((ave) null);
        this.J = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = aveVar;
        this.I = new t72(this, aveVar);
        setLayoutParams(new l89(-1, pm.M(50.0f)));
        int i3 = i == 1 ? 48 : 34;
        o49 o49Var = new o49(this, context, i);
        this.c = o49Var;
        float f3 = i3;
        o49Var.setRoundRadius(pm.M(f3));
        addView(o49Var, f2i.i(f3, f3, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        xg0 xg0Var = new xg0(context, (byte) 4);
        this.d = xg0Var;
        jq7.i(xg0Var);
        xg0Var.setTextSize(16);
        fwe.W(xg0Var, eve.y8, aveVar);
        xg0Var.setEllipsizeByGradient(true);
        xg0Var.setImportantForAccessibility(2);
        xg0Var.setRightPadding(pm.M(30.0f));
        xg0Var.setTranslationX(md6.a0 ? pm.M(30.0f) : 0.0f);
        xg0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f = 7.66f;
            f2 = 73.0f;
        } else {
            f = 5.33f;
            f2 = 55.0f;
        }
        float f4 = f2;
        addView(xg0Var, f2i.i(-1.0f, -2.0f, 55, f4, f, 12.0f, 0.0f));
        u38 u38Var = new u38(this);
        this.w = u38Var;
        xg0Var.setDrawablePadding(pm.M(3.0f));
        xg0Var.i((cn) u38Var.b);
        nka nkaVar = new nka(context);
        this.e = nkaVar;
        nkaVar.setTextSize(13);
        fwe.W(nkaVar, eve.s6, aveVar);
        nkaVar.setEllipsizeByGradient(true);
        nkaVar.setImportantForAccessibility(2);
        nkaVar.setTranslationX(md6.a0 ? pm.M(30.0f) : 0.0f);
        addView(nkaVar, f2i.i(-1.0f, -2.0f, 55, f4, i == 1 ? 24.0f : 19.0f, 20.0f, 0.0f));
        if (z2) {
            vf0 vf0Var = new vf0(context);
            this.f = vf0Var;
            addView(vf0Var, f2i.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            vf0 vf0Var2 = new vf0(context);
            this.h = vf0Var2;
            addView(vf0Var2, f2i.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(eve.L0(false));
            addView(view, f2i.c(-1.0f, -1));
        }
    }

    public final void a(boolean z, float f) {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.K = null;
        }
        if (!z) {
            this.J = f;
            invalidate();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.K = ofFloat;
        ofFloat.addUpdateListener(new ds8(this, (byte) 9));
        this.K.addListener(new v7(this, f, (byte) 6));
        this.K.setInterpolator(q33.h);
        this.K.setDuration(420L);
        this.K.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x0053, code lost:
    
        if (r1 != 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0040, code lost:
    
        if (r1 != 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
    
        r4 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02eb  */
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, p49] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r1v40, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r21v0, types: [jlb] */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.view.View, nka] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(w8d w8dVar, jlb jlbVar, zpc zpcVar, boolean z, long j, i0d i0dVar, boolean z2, boolean z3, boolean z4) {
        String a0;
        boolean z5;
        boolean z6;
        String str;
        long j2;
        long j3;
        float f;
        float f2;
        h0d h0dVar;
        md0 md0Var;
        i0d i0dVar2 = i0dVar;
        w8d w8dVar2 = w8dVar == null ? jlbVar : w8dVar;
        if (w8dVar2 == null) {
            return;
        }
        int i = this.y ? eve.A6 : eve.t9;
        ave aveVar = this.x;
        this.w.m0(w8dVar, jlbVar, eve.u0(i, aveVar), false);
        md0 md0Var2 = this.r;
        md0Var2.q(w8dVar2);
        xg0 xg0Var = this.d;
        if (w8dVar == null) {
            this.H = -jlbVar.id;
            xg0Var.k(jlbVar.title);
            cob cobVar = jlbVar.photo;
            if (cobVar != null) {
                ?? r1 = cobVar.strippedBitmap;
                md0Var = r1;
            }
            int i2 = this.b;
            this.c.m(vo5.m(i2, 1, w8dVar2), "50_50", md0Var2, w8dVar2);
            vf0 vf0Var = this.f;
            if (!z) {
            }
            vf0 vf0Var2 = this.h;
            if (i0dVar2 == null) {
            }
            j3 = j;
            if (j3 != j2) {
            }
            setContentDescription(a0);
            f = 0.0f;
            ?? r6 = this.e;
            if (j3 != j2) {
            }
            xg0Var.setRightPadding(pm.M(z5 ? 30.0f : 0.0f));
            xg0Var.setTranslationX((z5 || !md6.a0) ? 0.0f : pm.M(30.0f));
            ((ViewGroup.MarginLayoutParams) r6.getLayoutParams()).rightMargin = pm.M((z5 || md6.a0) ? 12.0f : 36.0f);
            if (z5) {
            }
            r6.setTranslationX(f);
        }
        this.H = w8dVar.id;
        xg0Var.k(hif.r(w8dVar));
        u9d u9dVar = w8dVar.photo;
        if (u9dVar != null) {
            ?? r12 = u9dVar.strippedBitmap;
            md0Var = r12;
        }
        int i22 = this.b;
        this.c.m(vo5.m(i22, 1, w8dVar2), "50_50", md0Var2, w8dVar2);
        vf0 vf0Var3 = this.f;
        if (!z) {
            if (vf0Var3 != null) {
                vf0Var3.setAnimatedEmojiDrawable(null);
            }
            Drawable mutate = getContext().getDrawable(R.drawable.media_like_active).mutate();
            vf0Var3.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
            vf0Var3.setImageDrawable(mutate);
            a0 = md6.a0("AccDescrLike", null, 2131754846, new Object[0]);
            z5 = true;
        } else if (zpcVar != null) {
            a69 e = a69.e(zpcVar);
            if (e.f != null) {
                if (vf0Var3 != null) {
                    vf0Var3.setAnimatedEmojiDrawable(null);
                }
                tfb tfbVar = (tfb) ut6.e0(i22).r.get(e.f);
                if (vf0Var3 != null) {
                    if (tfbVar != null) {
                        vf0Var3.n(vo5.b(tfbVar.center_icon), "40_40_lastreactframe", "webp", iuh.f(tfbVar.static_icon.thumbs, eve.U6, 1.0f, false), tfbVar);
                        z6 = true;
                    } else {
                        vf0Var3.setImageDrawable(null);
                        z6 = false;
                    }
                    vf0Var3.setColorFilter(null);
                } else {
                    z6 = false;
                }
            } else {
                en enVar = new en(0, i22, e.g);
                enVar.setColorFilter(eve.m0(aveVar));
                if (vf0Var3 != null) {
                    vf0Var3.setAnimatedEmojiDrawable(enVar);
                }
                z6 = true;
            }
            String str2 = e.f;
            if (str2 == null) {
                str2 = n57.W(en.e(i22, e.g), md6.M0(2131754886, null), null);
            }
            a0 = md6.a0("AccDescrReactedWith", null, 2131754786, xg0Var.getText(), str2);
            z5 = z6;
        } else {
            if (vf0Var3 != null) {
                vf0Var3.setAnimatedEmojiDrawable(null);
                vf0Var3.setImageDrawable(null);
            }
            a0 = md6.a0("AccDescrPersonHasSeen", null, 2131754807, xg0Var.getText());
            z5 = false;
        }
        vf0 vf0Var22 = this.h;
        if (i0dVar2 == null) {
            this.n = i0dVar2.id;
            if (vf0Var22 != null) {
                if (kdi.a(i0dVar2) == null || kdi.a(i0dVar2).photo == null) {
                    str = null;
                    j2 = 0;
                    if (kdi.a(i0dVar) != null && kdi.a(i0dVar).document != null) {
                        i0dVar2 = i0dVar;
                        vf0Var22.j(vo5.c(sc4.y(kdi.a(i0dVar).document.thumbs, 35, false, null, true), kdi.a(i0dVar).document), "22_35", null, null, -1, i0dVar2);
                        vf0Var22.setRoundRadius(pm.M(3.33f));
                    }
                } else {
                    str = null;
                    j2 = 0;
                    vf0Var22.j(vo5.h(sc4.y(kdi.a(i0dVar2).photo.sizes, 35, false, null, true), kdi.a(i0dVar2).photo), "22_35", null, null, -1, i0dVar2);
                }
                i0dVar2 = i0dVar;
                vf0Var22.setRoundRadius(pm.M(3.33f));
            } else {
                str = null;
                j2 = 0;
            }
            if (j <= j2) {
                j3 = i0dVar2.date;
                if (j3 != j2) {
                    StringBuilder l = b50.l(a0, " ");
                    l.append(md6.O(j3));
                    a0 = l.toString();
                }
                setContentDescription(a0);
                f = 0.0f;
                ?? r62 = this.e;
                if (j3 != j2) {
                    r62.setVisibility(0);
                    o67 o67Var = i0dVar2 != null ? z2 ? O : N : z3 ? L : M;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append(o67Var.a(getContext(), aveVar));
                    spannableStringBuilder.append((CharSequence) md6.O(j3));
                    if (z2 || i0dVar2 == null) {
                        f2 = 9.0f;
                    } else {
                        f2 = 9.0f;
                        if (!TextUtils.isEmpty(i0dVar2.caption)) {
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            spannableStringBuilder.append((CharSequence) ".");
                            dq3 dq3Var = new dq3();
                            dq3Var.c = 2.33333f;
                            dq3Var.b = pm.M(5.0f);
                            spannableStringBuilder.setSpan(dq3Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) md6.M0(2131743851, str));
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length, spannableStringBuilder.length(), 33);
                            r62.l(spannableStringBuilder, false);
                            r62.setTranslationY(z3 ? pm.M(-1.0f) : 0.0f);
                            xg0Var.setTranslationY(0.0f);
                            if (z4) {
                                xg0Var.setTranslationY(pm.M(f2));
                                xg0Var.animate().translationY(0.0f);
                                r62.setAlpha(0.0f);
                                r62.animate().alpha(1.0f);
                            }
                        }
                    }
                    if (!z2 && i0dVar2 != null && (h0dVar = i0dVar2.fwd_from) != null && h0dVar.modified) {
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        spannableStringBuilder.append((CharSequence) ".");
                        dq3 dq3Var2 = new dq3();
                        dq3Var2.c = 2.33333f;
                        dq3Var2.b = pm.M(5.0f);
                        spannableStringBuilder.setSpan(dq3Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        int length2 = spannableStringBuilder.length();
                        spannableStringBuilder.append((CharSequence) "edited");
                        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length2, spannableStringBuilder.length(), 33);
                    }
                    r62.l(spannableStringBuilder, false);
                    r62.setTranslationY(z3 ? pm.M(-1.0f) : 0.0f);
                    xg0Var.setTranslationY(0.0f);
                    if (z4) {
                    }
                } else {
                    r62.setVisibility(8);
                    xg0Var.setTranslationY(pm.M(9.0f));
                }
                xg0Var.setRightPadding(pm.M(z5 ? 30.0f : 0.0f));
                xg0Var.setTranslationX((z5 || !md6.a0) ? 0.0f : pm.M(30.0f));
                ((ViewGroup.MarginLayoutParams) r62.getLayoutParams()).rightMargin = pm.M((z5 || md6.a0) ? 12.0f : 36.0f);
                if (z5 && md6.a0) {
                    f = pm.M(30.0f);
                }
                r62.setTranslationX(f);
            }
        } else {
            str = null;
            j2 = 0;
            this.n = -1;
            if (vf0Var22 != null) {
                vf0Var22.setImageDrawable(null);
            }
        }
        j3 = j;
        if (j3 != j2) {
        }
        setContentDescription(a0);
        f = 0.0f;
        ?? r622 = this.e;
        if (j3 != j2) {
        }
        xg0Var.setRightPadding(pm.M(z5 ? 30.0f : 0.0f));
        xg0Var.setTranslationX((z5 || !md6.a0) ? 0.0f : pm.M(30.0f));
        ((ViewGroup.MarginLayoutParams) r622.getLayoutParams()).rightMargin = pm.M((z5 || md6.a0) ? 12.0f : 36.0f);
        if (z5) {
            f = pm.M(30.0f);
        }
        r622.setTranslationX(f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        if (this.J < 1.0f) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (this.J * 255.0f), 31);
            z = true;
        } else {
            z = false;
        }
        super.dispatchDraw(canvas);
        if (this.a) {
            float M2 = pm.M(this.y ? 73.0f : 55.0f);
            boolean z2 = md6.a0;
            ave aveVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M2, getMeasuredHeight() - 1, eve.V0(aveVar));
            } else {
                canvas.drawLine(M2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, eve.V0(aveVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.J;
    }

    public ave getResourcesProvider() {
        return this.x;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((cn) this.w.b).a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ((cn) this.w.b).b();
        this.I.g();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(!this.y ? 50 : 58), TLObject.FLAG_30));
    }

    public void setUserReaction(lfc lfcVar) {
        jlb O0;
        w8d w8dVar;
        if (lfcVar == null) {
            return;
        }
        long G1 = n57.G1(lfcVar.peer_id);
        int i = this.b;
        if (G1 > 0) {
            w8dVar = rd7.w1(i).b2(Long.valueOf(G1));
            O0 = null;
        } else {
            O0 = rd7.w1(i).O0(Long.valueOf(-G1));
            w8dVar = null;
        }
        c(w8dVar, O0, lfcVar.reaction, false, lfcVar.date, null, false, lfcVar.dateIsSeen, false);
    }

    @Override // xue
    public final void updateColors() {
        u38 u38Var = this.w;
        if (u38Var != null) {
            try {
                cn cnVar = (cn) u38Var.b;
                if (!(cnVar != null) || cnVar.J == null) {
                    return;
                }
                cnVar.k(Integer.valueOf(eve.u0(this.y ? eve.A6 : eve.t9, this.x)));
                xg0 xg0Var = this.d;
                if (xg0Var != null) {
                    xg0Var.invalidate();
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
