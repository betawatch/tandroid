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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class d89 extends FrameLayout implements tue {
    public static final c97 L;
    public static final c97 M;
    public static final c97 N;
    public static final c97 O;
    public long H;
    public final k82 I;
    public float J;
    public ValueAnimator K;
    public boolean a;
    public final int b;
    public final c89 c;
    public final yg0 d;
    public final kpa e;
    public final wf0 f;
    public final wf0 h;
    public int n;
    public final nd0 r;
    public final View s;
    public final k49 w;
    public final wue x;
    public final boolean y;

    static {
        int i = ave.s6;
        L = new c97(R.drawable.msg_mini_checks, i);
        c97 c97Var = new c97(R.drawable.msg_reactions, i);
        c97Var.g = 16;
        c97Var.h = 16;
        c97Var.i = 5.66f;
        M = c97Var;
        int i2 = ave.Qk;
        N = new c97(R.drawable.mini_repost_story, i2);
        O = new c97(R.drawable.mini_forward_story, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d89(int i, int i2, wue wueVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        float f2;
        this.r = new nd0((wue) null);
        this.J = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = wueVar;
        this.I = new k82(this, wueVar);
        setLayoutParams(new dc9(-1, pm.M(50.0f)));
        int i3 = i == 1 ? 48 : 34;
        c89 c89Var = new c89(this, context, i);
        this.c = c89Var;
        float f3 = i3;
        c89Var.setRoundRadius(pm.M(f3));
        addView(c89Var, g2i.i(f3, f3, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        yg0 yg0Var = new yg0(context, (byte) 4);
        this.d = yg0Var;
        ws7.i(yg0Var);
        yg0Var.setTextSize(16);
        bwe.W(yg0Var, ave.y8, wueVar);
        yg0Var.setEllipsizeByGradient(true);
        yg0Var.setImportantForAccessibility(2);
        yg0Var.setRightPadding(pm.M(30.0f));
        yg0Var.setTranslationX(rf6.a0 ? pm.M(30.0f) : 0.0f);
        yg0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f = 7.66f;
            f2 = 73.0f;
        } else {
            f = 5.33f;
            f2 = 55.0f;
        }
        float f4 = f2;
        addView(yg0Var, g2i.i(-1.0f, -2.0f, 55, f4, f, 12.0f, 0.0f));
        k49 k49Var = new k49(this);
        this.w = k49Var;
        yg0Var.setDrawablePadding(pm.M(3.0f));
        yg0Var.i((cn) k49Var.b);
        kpa kpaVar = new kpa(context);
        this.e = kpaVar;
        kpaVar.setTextSize(13);
        bwe.W(kpaVar, ave.s6, wueVar);
        kpaVar.setEllipsizeByGradient(true);
        kpaVar.setImportantForAccessibility(2);
        kpaVar.setTranslationX(rf6.a0 ? pm.M(30.0f) : 0.0f);
        addView(kpaVar, g2i.i(-1.0f, -2.0f, 55, f4, i == 1 ? 24.0f : 19.0f, 20.0f, 0.0f));
        if (z2) {
            wf0 wf0Var = new wf0(context);
            this.f = wf0Var;
            addView(wf0Var, g2i.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            wf0 wf0Var2 = new wf0(context);
            this.h = wf0Var2;
            addView(wf0Var2, g2i.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(ave.L0(false));
            addView(view, g2i.c(-1.0f, -1));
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
        ofFloat.addUpdateListener(new gv8(this, (byte) 9));
        this.K.addListener(new v7(this, f, (byte) 6));
        this.K.setInterpolator(t43.h);
        this.K.setDuration(420L);
        this.K.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:128:0x0053, code lost:
    
        if (r1 != 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0040, code lost:
    
        if (r1 != 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
    
        r4 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0199  */
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, d89] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r1v47, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r21v0, types: [iqb] */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.view.View, kpa] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(s8d s8dVar, iqb iqbVar, qqc qqcVar, boolean z, long j, e0d e0dVar, boolean z2, boolean z3, boolean z4) {
        String a0;
        boolean z5;
        boolean z6;
        String str;
        long j2;
        long j3;
        float f;
        float f2;
        d0d d0dVar;
        nd0 nd0Var;
        s8d s8dVar2 = s8dVar == null ? iqbVar : s8dVar;
        if (s8dVar2 == null) {
            return;
        }
        int i = this.y ? ave.A6 : ave.t9;
        wue wueVar = this.x;
        this.w.t0(s8dVar, iqbVar, ave.u0(i, wueVar), false);
        nd0 nd0Var2 = this.r;
        nd0Var2.q(s8dVar2);
        yg0 yg0Var = this.d;
        if (s8dVar == null) {
            this.H = -iqbVar.id;
            yg0Var.k(iqbVar.title);
            wsb wsbVar = iqbVar.photo;
            if (wsbVar != null) {
                ?? r1 = wsbVar.strippedBitmap;
                nd0Var = r1;
            }
            int i2 = this.b;
            this.c.n(tq5.m(i2, 1, s8dVar2), "50_50", nd0Var2, s8dVar2);
            wf0 wf0Var = this.f;
            if (!z) {
            }
            wf0 wf0Var2 = this.h;
            if (e0dVar == null) {
            }
            j3 = j;
            if (j3 != j2) {
            }
            setContentDescription(a0);
            f = 0.0f;
            ?? r6 = this.e;
            if (j3 != j2) {
            }
            yg0Var.setRightPadding(pm.M(z5 ? 30.0f : 0.0f));
            yg0Var.setTranslationX((z5 || !rf6.a0) ? 0.0f : pm.M(30.0f));
            ((ViewGroup.MarginLayoutParams) r6.getLayoutParams()).rightMargin = pm.M((z5 || rf6.a0) ? 12.0f : 36.0f);
            if (z5) {
            }
            r6.setTranslationX(f);
        }
        this.H = s8dVar.id;
        yg0Var.k(iif.r(s8dVar));
        q9d q9dVar = s8dVar.photo;
        if (q9dVar != null) {
            ?? r12 = q9dVar.strippedBitmap;
            nd0Var = r12;
        }
        int i22 = this.b;
        this.c.n(tq5.m(i22, 1, s8dVar2), "50_50", nd0Var2, s8dVar2);
        wf0 wf0Var3 = this.f;
        if (!z) {
            if (wf0Var3 != null) {
                wf0Var3.setAnimatedEmojiDrawable(null);
            }
            Drawable mutate = getContext().getDrawable(R.drawable.media_like_active).mutate();
            wf0Var3.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
            wf0Var3.setImageDrawable(mutate);
            a0 = rf6.a0("AccDescrLike", null, 2131754846, new Object[0]);
            z5 = true;
        } else if (qqcVar != null) {
            p99 e = p99.e(qqcVar);
            if (e.f != null) {
                if (wf0Var3 != null) {
                    wf0Var3.setAnimatedEmojiDrawable(null);
                }
                blb blbVar = (blb) cw6.e0(i22).r.get(e.f);
                if (wf0Var3 != null) {
                    if (blbVar != null) {
                        wf0Var3.o(tq5.c(blbVar.center_icon), "40_40_lastreactframe", "webp", lr3.d(blbVar.static_icon.thumbs, ave.U6, 1.0f, false), blbVar);
                        z6 = true;
                    } else {
                        wf0Var3.setImageDrawable(null);
                        z6 = false;
                    }
                    wf0Var3.setColorFilter(null);
                } else {
                    z6 = false;
                }
            } else {
                en enVar = new en(0, i22, e.g);
                enVar.setColorFilter(ave.m0(wueVar));
                if (wf0Var3 != null) {
                    wf0Var3.setAnimatedEmojiDrawable(enVar);
                }
                z6 = true;
            }
            CharSequence text = yg0Var.getText();
            Object obj = e.f;
            if (obj == null) {
                obj = qqcVar;
            }
            z5 = z6;
            a0 = rf6.a0("AccDescrReactedWith", null, 2131754786, text, obj);
        } else {
            if (wf0Var3 != null) {
                wf0Var3.setAnimatedEmojiDrawable(null);
                wf0Var3.setImageDrawable(null);
            }
            a0 = rf6.a0("AccDescrPersonHasSeen", null, 2131754807, yg0Var.getText());
            z5 = false;
        }
        wf0 wf0Var22 = this.h;
        if (e0dVar == null) {
            this.n = e0dVar.id;
            if (wf0Var22 != null) {
                mfc mfcVar = e0dVar.media;
                if (mfcVar != null) {
                    TLRPC.Photo photo = mfcVar.photo;
                    if (photo != null) {
                        str = null;
                        j2 = 0;
                        wf0Var22.j(tq5.j(le4.y(photo.sizes, 35, false, null, true), e0dVar.media.photo), "22_35", null, null, -1, e0dVar);
                    } else {
                        str = null;
                        j2 = 0;
                        TLRPC.Document document = mfcVar.document;
                        if (document != null) {
                            wf0Var22.j(tq5.d(le4.y(document.thumbs, 35, false, null, true), e0dVar.media.document), "22_35", null, null, -1, e0dVar);
                        }
                    }
                } else {
                    str = null;
                    j2 = 0;
                }
                wf0Var22.setRoundRadius(pm.M(3.33f));
            } else {
                str = null;
                j2 = 0;
            }
            if (j <= j2) {
                j3 = e0dVar.date;
                if (j3 != j2) {
                    StringBuilder l = c50.l(a0, " ");
                    l.append(rf6.O(j3));
                    a0 = l.toString();
                }
                setContentDescription(a0);
                f = 0.0f;
                ?? r62 = this.e;
                if (j3 != j2) {
                    r62.setVisibility(0);
                    c97 c97Var = e0dVar != null ? z2 ? O : N : z3 ? L : M;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append(c97Var.a(getContext(), wueVar));
                    spannableStringBuilder.append((CharSequence) rf6.O(j3));
                    if (z2 || e0dVar == null) {
                        f2 = 9.0f;
                    } else {
                        f2 = 9.0f;
                        if (!TextUtils.isEmpty(e0dVar.caption)) {
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            spannableStringBuilder.append((CharSequence) ".");
                            nr3 nr3Var = new nr3();
                            nr3Var.c = 2.33333f;
                            nr3Var.b = pm.M(5.0f);
                            spannableStringBuilder.setSpan(nr3Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) rf6.M0(2131743904, str));
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length, spannableStringBuilder.length(), 33);
                            r62.l(spannableStringBuilder, false);
                            r62.setTranslationY(z3 ? pm.M(-1.0f) : 0.0f);
                            yg0Var.setTranslationY(0.0f);
                            if (z4) {
                                yg0Var.setTranslationY(pm.M(f2));
                                yg0Var.animate().translationY(0.0f);
                                r62.setAlpha(0.0f);
                                r62.animate().alpha(1.0f);
                            }
                        }
                    }
                    if (!z2 && e0dVar != null && (d0dVar = e0dVar.fwd_from) != null && d0dVar.modified) {
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        spannableStringBuilder.append((CharSequence) ".");
                        nr3 nr3Var2 = new nr3();
                        nr3Var2.c = 2.33333f;
                        nr3Var2.b = pm.M(5.0f);
                        spannableStringBuilder.setSpan(nr3Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        int length2 = spannableStringBuilder.length();
                        spannableStringBuilder.append((CharSequence) "edited");
                        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length2, spannableStringBuilder.length(), 33);
                    }
                    r62.l(spannableStringBuilder, false);
                    r62.setTranslationY(z3 ? pm.M(-1.0f) : 0.0f);
                    yg0Var.setTranslationY(0.0f);
                    if (z4) {
                    }
                } else {
                    r62.setVisibility(8);
                    yg0Var.setTranslationY(pm.M(9.0f));
                }
                yg0Var.setRightPadding(pm.M(z5 ? 30.0f : 0.0f));
                yg0Var.setTranslationX((z5 || !rf6.a0) ? 0.0f : pm.M(30.0f));
                ((ViewGroup.MarginLayoutParams) r62.getLayoutParams()).rightMargin = pm.M((z5 || rf6.a0) ? 12.0f : 36.0f);
                if (z5 && rf6.a0) {
                    f = pm.M(30.0f);
                }
                r62.setTranslationX(f);
            }
        } else {
            str = null;
            j2 = 0;
            this.n = -1;
            if (wf0Var22 != null) {
                wf0Var22.setImageDrawable(null);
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
        yg0Var.setRightPadding(pm.M(z5 ? 30.0f : 0.0f));
        yg0Var.setTranslationX((z5 || !rf6.a0) ? 0.0f : pm.M(30.0f));
        ((ViewGroup.MarginLayoutParams) r622.getLayoutParams()).rightMargin = pm.M((z5 || rf6.a0) ? 12.0f : 36.0f);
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
            boolean z2 = rf6.a0;
            wue wueVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M2, getMeasuredHeight() - 1, ave.V0(wueVar));
            } else {
                canvas.drawLine(M2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, ave.V0(wueVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.J;
    }

    public wue getResourcesProvider() {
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

    public void setUserReaction(rgc rgcVar) {
        iqb O0;
        s8d s8dVar;
        if (rgcVar == null) {
            return;
        }
        long G1 = z77.G1(rgcVar.peer_id);
        int i = this.b;
        if (G1 > 0) {
            s8dVar = gg7.w1(i).b2(Long.valueOf(G1));
            O0 = null;
        } else {
            O0 = gg7.w1(i).O0(Long.valueOf(-G1));
            s8dVar = null;
        }
        c(s8dVar, O0, rgcVar.reaction, false, rgcVar.date, null, false, rgcVar.dateIsSeen, false);
    }

    @Override // tue
    public final void updateColors() {
        k49 k49Var = this.w;
        if (k49Var != null) {
            try {
                cn cnVar = (cn) k49Var.b;
                if (!(cnVar != null) || cnVar.J == null) {
                    return;
                }
                cnVar.k(Integer.valueOf(ave.u0(this.y ? ave.A6 : ave.t9, this.x)));
                yg0 yg0Var = this.d;
                if (yg0Var != null) {
                    yg0Var.invalidate();
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
