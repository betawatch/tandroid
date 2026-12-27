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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class tj9 extends FrameLayout implements ypd {
    public static final ni7 L;
    public static final ni7 M;
    public static final ni7 N;
    public static final ni7 O;
    public long H;
    public final qb2 I;
    public float J;
    public ValueAnimator K;
    public boolean a;
    public final int b;
    public final sj9 c;
    public final xh0 d;
    public final j4b e;
    public final vg0 f;
    public final vg0 h;
    public int n;
    public final je0 r;
    public final View s;
    public final lkb w;
    public final bqd x;
    public final boolean y;

    static {
        int i = fqd.s6;
        L = new ni7(R.drawable.msg_mini_checks, i);
        ni7 ni7Var = new ni7(R.drawable.msg_reactions, i);
        ni7Var.g = 16;
        ni7Var.h = 16;
        ni7Var.i = 5.66f;
        M = ni7Var;
        int i2 = fqd.Qk;
        N = new ni7(R.drawable.mini_repost_story, i2);
        O = new ni7(R.drawable.mini_forward_story, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public tj9(int i, int i2, bqd bqdVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        float f2;
        this.r = new je0((bqd) null);
        this.J = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = bqdVar;
        this.I = new qb2(this, bqdVar);
        setLayoutParams(new co9(-1, an.M(50.0f)));
        int i3 = i == 1 ? 48 : 34;
        sj9 sj9Var = new sj9(this, context, i);
        this.c = sj9Var;
        float f3 = i3;
        sj9Var.setRoundRadius(an.M(f3));
        addView(sj9Var, hyg.i(f3, f3, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        xh0 xh0Var = new xh0(context, (byte) 4);
        this.d = xh0Var;
        q28.i(xh0Var);
        xh0Var.setTextSize(16);
        hrd.W(xh0Var, fqd.y8, bqdVar);
        xh0Var.setEllipsizeByGradient(true);
        xh0Var.setImportantForAccessibility(2);
        xh0Var.setRightPadding(an.M(30.0f));
        xh0Var.setTranslationX(oo6.a0 ? an.M(30.0f) : 0.0f);
        xh0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f = 7.66f;
            f2 = 73.0f;
        } else {
            f = 5.33f;
            f2 = 55.0f;
        }
        float f4 = f2;
        addView(xh0Var, hyg.i(-1.0f, -2.0f, 55, f4, f, 12.0f, 0.0f));
        lkb lkbVar = new lkb(this);
        this.w = lkbVar;
        xh0Var.setDrawablePadding(an.M(3.0f));
        xh0Var.i(lkbVar.a);
        j4b j4bVar = new j4b(context);
        this.e = j4bVar;
        j4bVar.setTextSize(13);
        hrd.W(j4bVar, fqd.s6, bqdVar);
        j4bVar.setEllipsizeByGradient(true);
        j4bVar.setImportantForAccessibility(2);
        j4bVar.setTranslationX(oo6.a0 ? an.M(30.0f) : 0.0f);
        addView(j4bVar, hyg.i(-1.0f, -2.0f, 55, f4, i == 1 ? 24.0f : 19.0f, 20.0f, 0.0f));
        if (z2) {
            vg0 vg0Var = new vg0(context);
            this.f = vg0Var;
            addView(vg0Var, hyg.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            vg0 vg0Var2 = new vg0(context);
            this.h = vg0Var2;
            addView(vg0Var2, hyg.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(fqd.L0(false));
            addView(view, hyg.c(-1.0f, -1));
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
        ofFloat.addUpdateListener(new e69(this, (byte) 9));
        this.K.addListener(new v7(this, f, (byte) 6));
        this.K.setInterpolator(c93.h);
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
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, tj9] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r1v47, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r21v0, types: [org.telegram.tgnet.TLRPC$Chat] */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.view.View, j4b] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TLRPC.User user, TLRPC.Chat chat, TLRPC.Reaction reaction, boolean z, long j, TL_stories.StoryItem storyItem, boolean z2, boolean z3, boolean z4) {
        String a0;
        boolean z5;
        boolean z6;
        String str;
        long j2;
        long j3;
        float f;
        float f2;
        TL_stories.StoryFwdHeader storyFwdHeader;
        je0 je0Var;
        TLRPC.User user2 = user == null ? chat : user;
        if (user2 == null) {
            return;
        }
        int i = this.y ? fqd.A6 : fqd.t9;
        bqd bqdVar = this.x;
        this.w.b(user, chat, fqd.u0(i, bqdVar), false);
        je0 je0Var2 = this.r;
        je0Var2.o(user2);
        xh0 xh0Var = this.d;
        if (user == null) {
            this.H = -chat.id;
            xh0Var.k(chat.title);
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            if (chatPhoto != null) {
                ?? r1 = chatPhoto.strippedBitmap;
                je0Var = r1;
            }
            int i2 = this.b;
            this.c.m(mz5.m(i2, 1, user2), "50_50", je0Var2, user2);
            vg0 vg0Var = this.f;
            if (!z) {
            }
            vg0 vg0Var2 = this.h;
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
            xh0Var.setRightPadding(an.M(z5 ? 30.0f : 0.0f));
            xh0Var.setTranslationX((z5 || !oo6.a0) ? 0.0f : an.M(30.0f));
            ((ViewGroup.MarginLayoutParams) r6.getLayoutParams()).rightMargin = an.M((z5 || oo6.a0) ? 12.0f : 36.0f);
            if (z5) {
            }
            r6.setTranslationX(f);
        }
        this.H = user.id;
        xh0Var.k(nee.r(user));
        TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
        if (userProfilePhoto != null) {
            ?? r12 = userProfilePhoto.strippedBitmap;
            je0Var = r12;
        }
        int i22 = this.b;
        this.c.m(mz5.m(i22, 1, user2), "50_50", je0Var2, user2);
        vg0 vg0Var3 = this.f;
        if (!z) {
            if (vg0Var3 != null) {
                vg0Var3.setAnimatedEmojiDrawable(null);
            }
            Drawable mutate = getContext().getDrawable(R.drawable.media_like_active).mutate();
            vg0Var3.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
            vg0Var3.setImageDrawable(mutate);
            a0 = oo6.a0("AccDescrLike", null, 2131754846, new Object[0]);
            z5 = true;
        } else if (reaction != null) {
            kl9 d = kl9.d(reaction);
            if (d.f != null) {
                if (vg0Var3 != null) {
                    vg0Var3.setAnimatedEmojiDrawable(null);
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) c57.e0(i22).r.get(d.f);
                if (vg0Var3 != null) {
                    if (tL_availableReaction != null) {
                        vg0Var3.o(mz5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", aw3.d(tL_availableReaction.static_icon.thumbs, fqd.U6, 1.0f, false), tL_availableReaction);
                        z6 = true;
                    } else {
                        vg0Var3.setImageDrawable(null);
                        z6 = false;
                    }
                    vg0Var3.setColorFilter(null);
                } else {
                    z6 = false;
                }
            } else {
                pn pnVar = new pn(0, i22, d.g);
                pnVar.setColorFilter(fqd.m0(bqdVar));
                if (vg0Var3 != null) {
                    vg0Var3.setAnimatedEmojiDrawable(pnVar);
                }
                z6 = true;
            }
            CharSequence text = xh0Var.getText();
            Object obj = d.f;
            if (obj == null) {
                obj = reaction;
            }
            z5 = z6;
            a0 = oo6.a0("AccDescrReactedWith", null, 2131754786, text, obj);
        } else {
            if (vg0Var3 != null) {
                vg0Var3.setAnimatedEmojiDrawable(null);
                vg0Var3.setImageDrawable(null);
            }
            a0 = oo6.a0("AccDescrPersonHasSeen", null, 2131754807, xh0Var.getText());
            z5 = false;
        }
        vg0 vg0Var22 = this.h;
        if (storyItem == null) {
            this.n = storyItem.id;
            if (vg0Var22 != null) {
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia != null) {
                    TLRPC.Photo photo = messageMedia.photo;
                    if (photo != null) {
                        str = null;
                        j2 = 0;
                        vg0Var22.j(mz5.i(gk4.y(photo.sizes, 35, false, null, true), storyItem.media.photo), "22_35", null, null, -1, storyItem);
                    } else {
                        str = null;
                        j2 = 0;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            vg0Var22.j(mz5.c(gk4.y(document.thumbs, 35, false, null, true), storyItem.media.document), "22_35", null, null, -1, storyItem);
                        }
                    }
                } else {
                    str = null;
                    j2 = 0;
                }
                vg0Var22.setRoundRadius(an.M(3.33f));
            } else {
                str = null;
                j2 = 0;
            }
            if (j <= j2) {
                j3 = storyItem.date;
                if (j3 != j2) {
                    StringBuilder l = w50.l(a0, " ");
                    l.append(oo6.O(j3));
                    a0 = l.toString();
                }
                setContentDescription(a0);
                f = 0.0f;
                ?? r62 = this.e;
                if (j3 != j2) {
                    r62.setVisibility(0);
                    ni7 ni7Var = storyItem != null ? z2 ? O : N : z3 ? L : M;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append(ni7Var.a(getContext(), bqdVar));
                    spannableStringBuilder.append((CharSequence) oo6.O(j3));
                    if (z2 || storyItem == null) {
                        f2 = 9.0f;
                    } else {
                        f2 = 9.0f;
                        if (!TextUtils.isEmpty(storyItem.caption)) {
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            spannableStringBuilder.append((CharSequence) ".");
                            dw3 dw3Var = new dw3();
                            dw3Var.c = 2.33333f;
                            dw3Var.b = an.M(5.0f);
                            spannableStringBuilder.setSpan(dw3Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) oo6.M0(2131743940, str));
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length, spannableStringBuilder.length(), 33);
                            r62.l(spannableStringBuilder, false);
                            r62.setTranslationY(z3 ? an.M(-1.0f) : 0.0f);
                            xh0Var.setTranslationY(0.0f);
                            if (z4) {
                                xh0Var.setTranslationY(an.M(f2));
                                xh0Var.animate().translationY(0.0f);
                                r62.setAlpha(0.0f);
                                r62.animate().alpha(1.0f);
                            }
                        }
                    }
                    if (!z2 && storyItem != null && (storyFwdHeader = storyItem.fwd_from) != null && storyFwdHeader.modified) {
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        spannableStringBuilder.append((CharSequence) ".");
                        dw3 dw3Var2 = new dw3();
                        dw3Var2.c = 2.33333f;
                        dw3Var2.b = an.M(5.0f);
                        spannableStringBuilder.setSpan(dw3Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        int length2 = spannableStringBuilder.length();
                        spannableStringBuilder.append((CharSequence) "edited");
                        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length2, spannableStringBuilder.length(), 33);
                    }
                    r62.l(spannableStringBuilder, false);
                    r62.setTranslationY(z3 ? an.M(-1.0f) : 0.0f);
                    xh0Var.setTranslationY(0.0f);
                    if (z4) {
                    }
                } else {
                    r62.setVisibility(8);
                    xh0Var.setTranslationY(an.M(9.0f));
                }
                xh0Var.setRightPadding(an.M(z5 ? 30.0f : 0.0f));
                xh0Var.setTranslationX((z5 || !oo6.a0) ? 0.0f : an.M(30.0f));
                ((ViewGroup.MarginLayoutParams) r62.getLayoutParams()).rightMargin = an.M((z5 || oo6.a0) ? 12.0f : 36.0f);
                if (z5 && oo6.a0) {
                    f = an.M(30.0f);
                }
                r62.setTranslationX(f);
            }
        } else {
            str = null;
            j2 = 0;
            this.n = -1;
            if (vg0Var22 != null) {
                vg0Var22.setImageDrawable(null);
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
        xh0Var.setRightPadding(an.M(z5 ? 30.0f : 0.0f));
        xh0Var.setTranslationX((z5 || !oo6.a0) ? 0.0f : an.M(30.0f));
        ((ViewGroup.MarginLayoutParams) r622.getLayoutParams()).rightMargin = an.M((z5 || oo6.a0) ? 12.0f : 36.0f);
        if (z5) {
            f = an.M(30.0f);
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
            float M2 = an.M(this.y ? 73.0f : 55.0f);
            boolean z2 = oo6.a0;
            bqd bqdVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M2, getMeasuredHeight() - 1, fqd.V0(bqdVar));
            } else {
                canvas.drawLine(M2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, fqd.V0(bqdVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.J;
    }

    public bqd getResourcesProvider() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(!this.y ? 50 : 58), TLObject.FLAG_30));
    }

    public void setUserReaction(TLRPC.MessagePeerReaction messagePeerReaction) {
        TLRPC.Chat O0;
        TLRPC.User user;
        if (messagePeerReaction == null) {
            return;
        }
        long F1 = hh7.F1(messagePeerReaction.peer_id);
        int i = this.b;
        if (F1 > 0) {
            user = wp7.w1(i).b2(Long.valueOf(F1));
            O0 = null;
        } else {
            O0 = wp7.w1(i).O0(Long.valueOf(-F1));
            user = null;
        }
        c(user, O0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override // ypd
    public final void updateColors() {
        lkb lkbVar = this.w;
        if (lkbVar != null) {
            try {
                nn nnVar = lkbVar.a;
                if (!(nnVar != null) || nnVar.J == null) {
                    return;
                }
                nnVar.k(Integer.valueOf(fqd.u0(this.y ? fqd.A6 : fqd.t9, this.x)));
                xh0 xh0Var = this.d;
                if (xh0Var != null) {
                    xh0Var.invalidate();
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
