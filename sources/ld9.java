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
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class ld9 extends FrameLayout implements rle {
    public static final gd7 L;
    public static final gd7 M;
    public static final gd7 N;
    public static final gd7 O;
    public long H;
    public final r92 I;
    public float J;
    public ValueAnimator K;
    public boolean a;
    public final int b;
    public final kd9 c;
    public final eh0 d;
    public final bwa e;
    public final cg0 f;
    public final cg0 h;
    public int n;
    public final sd0 r;
    public final View s;
    public final wbb w;
    public final ule x;
    public final boolean y;

    static {
        int i = yle.s6;
        L = new gd7(R.drawable.msg_mini_checks, i);
        gd7 gd7Var = new gd7(R.drawable.msg_reactions, i);
        gd7Var.g = 16;
        gd7Var.h = 16;
        gd7Var.i = 5.66f;
        M = gd7Var;
        int i2 = yle.Qk;
        N = new gd7(R.drawable.mini_repost_story, i2);
        O = new gd7(R.drawable.mini_forward_story, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ld9(int i, int i2, ule uleVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        float f2;
        this.r = new sd0((ule) null);
        this.J = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = uleVar;
        this.I = new r92(this, uleVar);
        setLayoutParams(new oh9(-1, nm.M(50.0f)));
        int i3 = i == 1 ? 48 : 34;
        kd9 kd9Var = new kd9(this, context, i);
        this.c = kd9Var;
        float f3 = i3;
        kd9Var.setRoundRadius(nm.M(f3));
        addView(kd9Var, euh.i(f3, f3, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        eh0 eh0Var = new eh0(context, (byte) 4);
        this.d = eh0Var;
        ex7.i(eh0Var);
        eh0Var.setTextSize(16);
        ane.W(eh0Var, yle.y8, uleVar);
        eh0Var.setEllipsizeByGradient(true);
        eh0Var.setImportantForAccessibility(2);
        eh0Var.setRightPadding(nm.M(30.0f));
        eh0Var.setTranslationX(fj6.a0 ? nm.M(30.0f) : 0.0f);
        eh0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f = 7.66f;
            f2 = 73.0f;
        } else {
            f = 5.33f;
            f2 = 55.0f;
        }
        float f4 = f2;
        addView(eh0Var, euh.i(-1.0f, -2.0f, 55, f4, f, 12.0f, 0.0f));
        wbb wbbVar = new wbb(this);
        this.w = wbbVar;
        eh0Var.setDrawablePadding(nm.M(3.0f));
        eh0Var.i(wbbVar.a);
        bwa bwaVar = new bwa(context);
        this.e = bwaVar;
        bwaVar.setTextSize(13);
        ane.W(bwaVar, yle.s6, uleVar);
        bwaVar.setEllipsizeByGradient(true);
        bwaVar.setImportantForAccessibility(2);
        bwaVar.setTranslationX(fj6.a0 ? nm.M(30.0f) : 0.0f);
        addView(bwaVar, euh.i(-1.0f, -2.0f, 55, f4, i == 1 ? 24.0f : 19.0f, 20.0f, 0.0f));
        if (z2) {
            cg0 cg0Var = new cg0(context);
            this.f = cg0Var;
            addView(cg0Var, euh.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            cg0 cg0Var2 = new cg0(context);
            this.h = cg0Var2;
            addView(cg0Var2, euh.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(yle.L0(false));
            addView(view, euh.c(-1.0f, -1));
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
        ofFloat.addUpdateListener(new h09(this, (byte) 9));
        this.K.addListener(new t7(this, f, (byte) 6));
        this.K.setInterpolator(i63.h);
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
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, ld9] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r1v47, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r21v0, types: [bxb] */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.view.View, bwa] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(k2d k2dVar, bxb bxbVar, TLRPC.Reaction reaction, boolean z, long j, TL_stories.StoryItem storyItem, boolean z2, boolean z3, boolean z4) {
        String a0;
        boolean z5;
        boolean z6;
        String str;
        long j2;
        long j3;
        float f;
        float f2;
        quc qucVar;
        sd0 sd0Var;
        k2d k2dVar2 = k2dVar == null ? bxbVar : k2dVar;
        if (k2dVar2 == null) {
            return;
        }
        int i = this.y ? yle.A6 : yle.t9;
        ule uleVar = this.x;
        this.w.a(k2dVar, bxbVar, yle.u0(i, uleVar), false);
        sd0 sd0Var2 = this.r;
        sd0Var2.q(k2dVar2);
        eh0 eh0Var = this.d;
        if (k2dVar == null) {
            this.H = -bxbVar.id;
            eh0Var.k(bxbVar.title);
            TLRPC.ChatPhoto chatPhoto = bxbVar.photo;
            if (chatPhoto != null) {
                ?? r1 = chatPhoto.strippedBitmap;
                sd0Var = r1;
            }
            int i2 = this.b;
            this.c.m(au5.m(i2, 1, k2dVar2), "50_50", sd0Var2, k2dVar2);
            cg0 cg0Var = this.f;
            if (!z) {
            }
            cg0 cg0Var2 = this.h;
            if (storyItem == null) {
            }
            j3 = j;
            if (j3 != j2) {
            }
            setContentDescription(a0);
            f = 0.0f;
            ?? r6 = this.e;
            if (j3 != j2) {
            }
            eh0Var.setRightPadding(nm.M(z5 ? 30.0f : 0.0f));
            eh0Var.setTranslationX((z5 || !fj6.a0) ? 0.0f : nm.M(30.0f));
            ((ViewGroup.MarginLayoutParams) r6.getLayoutParams()).rightMargin = nm.M((z5 || fj6.a0) ? 12.0f : 36.0f);
            if (z5) {
            }
            r6.setTranslationX(f);
        }
        this.H = k2dVar.id;
        eh0Var.k(faf.r(k2dVar));
        TLRPC.UserProfilePhoto userProfilePhoto = k2dVar.photo;
        if (userProfilePhoto != null) {
            ?? r12 = userProfilePhoto.strippedBitmap;
            sd0Var = r12;
        }
        int i22 = this.b;
        this.c.m(au5.m(i22, 1, k2dVar2), "50_50", sd0Var2, k2dVar2);
        cg0 cg0Var3 = this.f;
        if (!z) {
            if (cg0Var3 != null) {
                cg0Var3.setAnimatedEmojiDrawable(null);
            }
            Drawable mutate = getContext().getDrawable(R.drawable.media_like_active).mutate();
            cg0Var3.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
            cg0Var3.setImageDrawable(mutate);
            a0 = fj6.a0("AccDescrLike", null, 2131754846, new Object[0]);
            z5 = true;
        } else if (reaction != null) {
            af9 e = af9.e(reaction);
            if (e.f != null) {
                if (cg0Var3 != null) {
                    cg0Var3.setAnimatedEmojiDrawable(null);
                }
                lsb lsbVar = (lsb) zz6.e0(i22).r.get(e.f);
                if (cg0Var3 != null) {
                    if (lsbVar != null) {
                        cg0Var3.o(au5.b(lsbVar.center_icon), "40_40_lastreactframe", "webp", bt3.d(lsbVar.static_icon.thumbs, yle.U6, 1.0f, false), lsbVar);
                        z6 = true;
                    } else {
                        cg0Var3.setImageDrawable(null);
                        z6 = false;
                    }
                    cg0Var3.setColorFilter(null);
                } else {
                    z6 = false;
                }
            } else {
                cn cnVar = new cn(0, i22, e.g);
                cnVar.setColorFilter(yle.m0(uleVar));
                if (cg0Var3 != null) {
                    cg0Var3.setAnimatedEmojiDrawable(cnVar);
                }
                z6 = true;
            }
            CharSequence text = eh0Var.getText();
            Object obj = e.f;
            if (obj == null) {
                obj = reaction;
            }
            z5 = z6;
            a0 = fj6.a0("AccDescrReactedWith", null, 2131754786, text, obj);
        } else {
            if (cg0Var3 != null) {
                cg0Var3.setAnimatedEmojiDrawable(null);
                cg0Var3.setImageDrawable(null);
            }
            a0 = fj6.a0("AccDescrPersonHasSeen", null, 2131754807, eh0Var.getText());
            z5 = false;
        }
        cg0 cg0Var22 = this.h;
        if (storyItem == null) {
            this.n = storyItem.id;
            if (cg0Var22 != null) {
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia != null) {
                    TLRPC.Photo photo = messageMedia.photo;
                    if (photo != null) {
                        str = null;
                        j2 = 0;
                        cg0Var22.i(au5.i(pg4.y(photo.sizes, 35, false, null, true), storyItem.media.photo), "22_35", null, null, -1, storyItem);
                    } else {
                        str = null;
                        j2 = 0;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            cg0Var22.i(au5.c(pg4.y(document.thumbs, 35, false, null, true), storyItem.media.document), "22_35", null, null, -1, storyItem);
                        }
                    }
                } else {
                    str = null;
                    j2 = 0;
                }
                cg0Var22.setRoundRadius(nm.M(3.33f));
            } else {
                str = null;
                j2 = 0;
            }
            if (j <= j2) {
                j3 = storyItem.date;
                if (j3 != j2) {
                    StringBuilder l = h50.l(a0, " ");
                    l.append(fj6.O(j3));
                    a0 = l.toString();
                }
                setContentDescription(a0);
                f = 0.0f;
                ?? r62 = this.e;
                if (j3 != j2) {
                    r62.setVisibility(0);
                    gd7 gd7Var = storyItem != null ? z2 ? O : N : z3 ? L : M;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append(gd7Var.a(getContext(), uleVar));
                    spannableStringBuilder.append((CharSequence) fj6.O(j3));
                    if (z2 || storyItem == null) {
                        f2 = 9.0f;
                    } else {
                        f2 = 9.0f;
                        if (!TextUtils.isEmpty(storyItem.caption)) {
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            spannableStringBuilder.append((CharSequence) ".");
                            dt3 dt3Var = new dt3();
                            dt3Var.c = 2.33333f;
                            dt3Var.b = nm.M(5.0f);
                            spannableStringBuilder.setSpan(dt3Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) fj6.M0(2131743906, str));
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length, spannableStringBuilder.length(), 33);
                            r62.l(spannableStringBuilder, false);
                            r62.setTranslationY(z3 ? nm.M(-1.0f) : 0.0f);
                            eh0Var.setTranslationY(0.0f);
                            if (z4) {
                                eh0Var.setTranslationY(nm.M(f2));
                                eh0Var.animate().translationY(0.0f);
                                r62.setAlpha(0.0f);
                                r62.animate().alpha(1.0f);
                            }
                        }
                    }
                    if (!z2 && storyItem != null && (qucVar = storyItem.fwd_from) != null && qucVar.modified) {
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        spannableStringBuilder.append((CharSequence) ".");
                        dt3 dt3Var2 = new dt3();
                        dt3Var2.c = 2.33333f;
                        dt3Var2.b = nm.M(5.0f);
                        spannableStringBuilder.setSpan(dt3Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        int length2 = spannableStringBuilder.length();
                        spannableStringBuilder.append((CharSequence) "edited");
                        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length2, spannableStringBuilder.length(), 33);
                    }
                    r62.l(spannableStringBuilder, false);
                    r62.setTranslationY(z3 ? nm.M(-1.0f) : 0.0f);
                    eh0Var.setTranslationY(0.0f);
                    if (z4) {
                    }
                } else {
                    r62.setVisibility(8);
                    eh0Var.setTranslationY(nm.M(9.0f));
                }
                eh0Var.setRightPadding(nm.M(z5 ? 30.0f : 0.0f));
                eh0Var.setTranslationX((z5 || !fj6.a0) ? 0.0f : nm.M(30.0f));
                ((ViewGroup.MarginLayoutParams) r62.getLayoutParams()).rightMargin = nm.M((z5 || fj6.a0) ? 12.0f : 36.0f);
                if (z5 && fj6.a0) {
                    f = nm.M(30.0f);
                }
                r62.setTranslationX(f);
            }
        } else {
            str = null;
            j2 = 0;
            this.n = -1;
            if (cg0Var22 != null) {
                cg0Var22.setImageDrawable(null);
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
        eh0Var.setRightPadding(nm.M(z5 ? 30.0f : 0.0f));
        eh0Var.setTranslationX((z5 || !fj6.a0) ? 0.0f : nm.M(30.0f));
        ((ViewGroup.MarginLayoutParams) r622.getLayoutParams()).rightMargin = nm.M((z5 || fj6.a0) ? 12.0f : 36.0f);
        if (z5) {
            f = nm.M(30.0f);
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
            float M2 = nm.M(this.y ? 73.0f : 55.0f);
            boolean z2 = fj6.a0;
            ule uleVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M2, getMeasuredHeight() - 1, yle.V0(uleVar));
            } else {
                canvas.drawLine(M2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, yle.V0(uleVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.J;
    }

    public ule getResourcesProvider() {
        return this.x;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.w.a.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.w.a.b();
        this.I.g();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(!this.y ? 50 : 58), TLObject.FLAG_30));
    }

    public void setUserReaction(cic cicVar) {
        bxb O0;
        k2d k2dVar;
        if (cicVar == null) {
            return;
        }
        long G1 = dc7.G1(cicVar.peer_id);
        int i = this.b;
        if (G1 > 0) {
            k2dVar = mk7.w1(i).b2(Long.valueOf(G1));
            O0 = null;
        } else {
            O0 = mk7.w1(i).O0(Long.valueOf(-G1));
            k2dVar = null;
        }
        c(k2dVar, O0, cicVar.reaction, false, cicVar.date, null, false, cicVar.dateIsSeen, false);
    }

    @Override // rle
    public final void updateColors() {
        wbb wbbVar = this.w;
        if (wbbVar != null) {
            try {
                an anVar = wbbVar.a;
                if (!(anVar != null) || anVar.J == null) {
                    return;
                }
                anVar.k(Integer.valueOf(yle.u0(this.y ? yle.A6 : yle.t9, this.x)));
                eh0 eh0Var = this.d;
                if (eh0Var != null) {
                    eh0Var.invalidate();
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
