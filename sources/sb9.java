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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class sb9 extends FrameLayout implements tie {
    public static final ac7 L;
    public static final ac7 M;
    public static final ac7 N;
    public static final ac7 O;
    public long H;
    public final q92 I;
    public float J;
    public ValueAnimator K;
    public boolean a;
    public final int b;
    public final rb9 c;
    public final eh0 d;
    public final hua e;
    public final cg0 f;
    public final cg0 h;
    public int n;
    public final sd0 r;
    public final View s;
    public final dab w;
    public final wie x;
    public final boolean y;

    static {
        int i = aje.s6;
        L = new ac7(R.drawable.msg_mini_checks, i);
        ac7 ac7Var = new ac7(R.drawable.msg_reactions, i);
        ac7Var.g = 16;
        ac7Var.h = 16;
        ac7Var.i = 5.66f;
        M = ac7Var;
        int i2 = aje.Qk;
        N = new ac7(R.drawable.mini_repost_story, i2);
        O = new ac7(R.drawable.mini_forward_story, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public sb9(int i, int i2, wie wieVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        float f2;
        this.r = new sd0((wie) null);
        this.J = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = wieVar;
        this.I = new q92(this, wieVar);
        setLayoutParams(new wf9(-1, nm.M(50.0f)));
        int i3 = i == 1 ? 48 : 34;
        rb9 rb9Var = new rb9(this, context, i);
        this.c = rb9Var;
        float f3 = i3;
        rb9Var.setRoundRadius(nm.M(f3));
        addView(rb9Var, nqh.i(f3, f3, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        eh0 eh0Var = new eh0(context, (byte) 4);
        this.d = eh0Var;
        yv7.i(eh0Var);
        eh0Var.setTextSize(16);
        cke.W(eh0Var, aje.y8, wieVar);
        eh0Var.setEllipsizeByGradient(true);
        eh0Var.setImportantForAccessibility(2);
        eh0Var.setRightPadding(nm.M(30.0f));
        eh0Var.setTranslationX(ki6.a0 ? nm.M(30.0f) : 0.0f);
        eh0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f = 7.66f;
            f2 = 73.0f;
        } else {
            f = 5.33f;
            f2 = 55.0f;
        }
        float f4 = f2;
        addView(eh0Var, nqh.i(-1.0f, -2.0f, 55, f4, f, 12.0f, 0.0f));
        dab dabVar = new dab(this);
        this.w = dabVar;
        eh0Var.setDrawablePadding(nm.M(3.0f));
        eh0Var.i(dabVar.a);
        hua huaVar = new hua(context);
        this.e = huaVar;
        huaVar.setTextSize(13);
        cke.W(huaVar, aje.s6, wieVar);
        huaVar.setEllipsizeByGradient(true);
        huaVar.setImportantForAccessibility(2);
        huaVar.setTranslationX(ki6.a0 ? nm.M(30.0f) : 0.0f);
        addView(huaVar, nqh.i(-1.0f, -2.0f, 55, f4, i == 1 ? 24.0f : 19.0f, 20.0f, 0.0f));
        if (z2) {
            cg0 cg0Var = new cg0(context);
            this.f = cg0Var;
            addView(cg0Var, nqh.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            cg0 cg0Var2 = new cg0(context);
            this.h = cg0Var2;
            addView(cg0Var2, nqh.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(aje.L0(false));
            addView(view, nqh.c(-1.0f, -1));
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
        ofFloat.addUpdateListener(new py8(this, (byte) 9));
        this.K.addListener(new t7(this, f, (byte) 6));
        this.K.setInterpolator(h63.h);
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
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, sb9] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r1v47, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r21v0, types: [tub] */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.view.View, hua] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(qzc qzcVar, tub tubVar, TLRPC.Reaction reaction, boolean z, long j, TL_stories.StoryItem storyItem, boolean z2, boolean z3, boolean z4) {
        String a0;
        boolean z5;
        boolean z6;
        String str;
        long j2;
        long j3;
        float f;
        float f2;
        yrc yrcVar;
        sd0 sd0Var;
        qzc qzcVar2 = qzcVar == null ? tubVar : qzcVar;
        if (qzcVar2 == null) {
            return;
        }
        int i = this.y ? aje.A6 : aje.t9;
        wie wieVar = this.x;
        this.w.a(qzcVar, tubVar, aje.u0(i, wieVar), false);
        sd0 sd0Var2 = this.r;
        sd0Var2.q(qzcVar2);
        eh0 eh0Var = this.d;
        if (qzcVar == null) {
            this.H = -tubVar.id;
            eh0Var.k(tubVar.title);
            TLRPC.ChatPhoto chatPhoto = tubVar.photo;
            if (chatPhoto != null) {
                ?? r1 = chatPhoto.strippedBitmap;
                sd0Var = r1;
            }
            int i2 = this.b;
            this.c.m(yt5.m(i2, 1, qzcVar2), "50_50", sd0Var2, qzcVar2);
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
            eh0Var.setTranslationX((z5 || !ki6.a0) ? 0.0f : nm.M(30.0f));
            ((ViewGroup.MarginLayoutParams) r6.getLayoutParams()).rightMargin = nm.M((z5 || ki6.a0) ? 12.0f : 36.0f);
            if (z5) {
            }
            r6.setTranslationX(f);
        }
        this.H = qzcVar.id;
        eh0Var.k(n6f.r(qzcVar));
        TLRPC.UserProfilePhoto userProfilePhoto = qzcVar.photo;
        if (userProfilePhoto != null) {
            ?? r12 = userProfilePhoto.strippedBitmap;
            sd0Var = r12;
        }
        int i22 = this.b;
        this.c.m(yt5.m(i22, 1, qzcVar2), "50_50", sd0Var2, qzcVar2);
        cg0 cg0Var3 = this.f;
        if (!z) {
            if (cg0Var3 != null) {
                cg0Var3.setAnimatedEmojiDrawable(null);
            }
            Drawable mutate = getContext().getDrawable(R.drawable.media_like_active).mutate();
            cg0Var3.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
            cg0Var3.setImageDrawable(mutate);
            a0 = ki6.a0("AccDescrLike", null, 2131754846, new Object[0]);
            z5 = true;
        } else if (reaction != null) {
            id9 e = id9.e(reaction);
            if (e.f != null) {
                if (cg0Var3 != null) {
                    cg0Var3.setAnimatedEmojiDrawable(null);
                }
                dqb dqbVar = (dqb) sy6.e0(i22).r.get(e.f);
                if (cg0Var3 != null) {
                    if (dqbVar != null) {
                        cg0Var3.o(yt5.b(dqbVar.center_icon), "40_40_lastreactframe", "webp", at3.d(dqbVar.static_icon.thumbs, aje.U6, 1.0f, false), dqbVar);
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
                cnVar.setColorFilter(aje.m0(wieVar));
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
            a0 = ki6.a0("AccDescrReactedWith", null, 2131754786, text, obj);
        } else {
            if (cg0Var3 != null) {
                cg0Var3.setAnimatedEmojiDrawable(null);
                cg0Var3.setImageDrawable(null);
            }
            a0 = ki6.a0("AccDescrPersonHasSeen", null, 2131754807, eh0Var.getText());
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
                        cg0Var22.i(yt5.i(og4.y(photo.sizes, 35, false, null, true), storyItem.media.photo), "22_35", null, null, -1, storyItem);
                    } else {
                        str = null;
                        j2 = 0;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            cg0Var22.i(yt5.c(og4.y(document.thumbs, 35, false, null, true), storyItem.media.document), "22_35", null, null, -1, storyItem);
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
                    l.append(ki6.O(j3));
                    a0 = l.toString();
                }
                setContentDescription(a0);
                f = 0.0f;
                ?? r62 = this.e;
                if (j3 != j2) {
                    r62.setVisibility(0);
                    ac7 ac7Var = storyItem != null ? z2 ? O : N : z3 ? L : M;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append(ac7Var.a(getContext(), wieVar));
                    spannableStringBuilder.append((CharSequence) ki6.O(j3));
                    if (z2 || storyItem == null) {
                        f2 = 9.0f;
                    } else {
                        f2 = 9.0f;
                        if (!TextUtils.isEmpty(storyItem.caption)) {
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            spannableStringBuilder.append((CharSequence) ".");
                            ct3 ct3Var = new ct3();
                            ct3Var.c = 2.33333f;
                            ct3Var.b = nm.M(5.0f);
                            spannableStringBuilder.setSpan(ct3Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) ki6.M0(2131743940, str));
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
                    if (!z2 && storyItem != null && (yrcVar = storyItem.fwd_from) != null && yrcVar.modified) {
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        spannableStringBuilder.append((CharSequence) ".");
                        ct3 ct3Var2 = new ct3();
                        ct3Var2.c = 2.33333f;
                        ct3Var2.b = nm.M(5.0f);
                        spannableStringBuilder.setSpan(ct3Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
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
                eh0Var.setTranslationX((z5 || !ki6.a0) ? 0.0f : nm.M(30.0f));
                ((ViewGroup.MarginLayoutParams) r62.getLayoutParams()).rightMargin = nm.M((z5 || ki6.a0) ? 12.0f : 36.0f);
                if (z5 && ki6.a0) {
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
        eh0Var.setTranslationX((z5 || !ki6.a0) ? 0.0f : nm.M(30.0f));
        ((ViewGroup.MarginLayoutParams) r622.getLayoutParams()).rightMargin = nm.M((z5 || ki6.a0) ? 12.0f : 36.0f);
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
            boolean z2 = ki6.a0;
            wie wieVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M2, getMeasuredHeight() - 1, aje.V0(wieVar));
            } else {
                canvas.drawLine(M2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, aje.V0(wieVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.J;
    }

    public wie getResourcesProvider() {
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

    public void setUserReaction(kfc kfcVar) {
        tub O0;
        qzc qzcVar;
        if (kfcVar == null) {
            return;
        }
        long G1 = xa7.G1(kfcVar.peer_id);
        int i = this.b;
        if (G1 > 0) {
            qzcVar = gj7.w1(i).b2(Long.valueOf(G1));
            O0 = null;
        } else {
            O0 = gj7.w1(i).O0(Long.valueOf(-G1));
            qzcVar = null;
        }
        c(qzcVar, O0, kfcVar.reaction, false, kfcVar.date, null, false, kfcVar.dateIsSeen, false);
    }

    @Override // tie
    public final void updateColors() {
        dab dabVar = this.w;
        if (dabVar != null) {
            try {
                an anVar = dabVar.a;
                if (!(anVar != null) || anVar.J == null) {
                    return;
                }
                anVar.k(Integer.valueOf(aje.u0(this.y ? aje.A6 : aje.t9, this.x)));
                eh0 eh0Var = this.d;
                if (eh0Var != null) {
                    eh0Var.invalidate();
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
