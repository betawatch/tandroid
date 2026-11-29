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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class t59 extends FrameLayout implements tqb {
    public static final x77 I;
    public static final x77 J;
    public static final x77 K;
    public static final x77 L;
    public long E;
    public final d92 F;
    public float G;
    public ValueAnimator H;
    public boolean a;
    public final int b;
    public final s59 c;
    public final fg0 d;
    public final yoa e;
    public final df0 f;
    public final df0 h;
    public int n;
    public final rc0 r;
    public final View s;
    public final w4b w;
    public final wqb x;
    public final boolean y;

    static {
        int i = brb.y6;
        I = new x77(R.drawable.msg_mini_checks, i);
        x77 x77Var = new x77(R.drawable.msg_reactions, i);
        x77Var.g = 16;
        x77Var.h = 16;
        x77Var.i = 5.66f;
        J = x77Var;
        int i2 = brb.Yk;
        K = new x77(R.drawable.mini_repost_story, i2);
        L = new x77(R.drawable.mini_forward_story, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t59(int i, int i2, wqb wqbVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        float f2;
        this.r = new rc0((wqb) null);
        this.G = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = wqbVar;
        this.F = new d92(this, wqbVar);
        setLayoutParams(new ja9(-1, hm.L(50.0f)));
        int i3 = i == 1 ? 48 : 34;
        s59 s59Var = new s59(this, context, i);
        this.c = s59Var;
        float f3 = i3;
        s59Var.setRoundRadius(hm.L(f3));
        addView(s59Var, dve.i(f3, f3, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        fg0 fg0Var = new fg0(context, (byte) 4);
        this.d = fg0Var;
        op7.i(fg0Var);
        fg0Var.setTextSize(16);
        asb.W(fg0Var, brb.E8, wqbVar);
        fg0Var.setEllipsizeByGradient(true);
        fg0Var.setImportantForAccessibility(2);
        fg0Var.setRightPadding(hm.L(30.0f));
        fg0Var.setTranslationX(nd6.a0 ? hm.L(30.0f) : 0.0f);
        fg0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f = 7.66f;
            f2 = 73.0f;
        } else {
            f = 5.33f;
            f2 = 55.0f;
        }
        float f4 = f2;
        addView(fg0Var, dve.i(-1.0f, -2.0f, 55, f4, f, 12.0f, 0.0f));
        w4b w4bVar = new w4b(this);
        this.w = w4bVar;
        fg0Var.setDrawablePadding(hm.L(3.0f));
        fg0Var.i(w4bVar.a);
        yoa yoaVar = new yoa(context);
        this.e = yoaVar;
        yoaVar.setTextSize(13);
        asb.W(yoaVar, brb.y6, wqbVar);
        yoaVar.setEllipsizeByGradient(true);
        yoaVar.setImportantForAccessibility(2);
        yoaVar.setTranslationX(nd6.a0 ? hm.L(30.0f) : 0.0f);
        addView(yoaVar, dve.i(-1.0f, -2.0f, 55, f4, i == 1 ? 24.0f : 19.0f, 20.0f, 0.0f));
        if (z2) {
            df0 df0Var = new df0(context);
            this.f = df0Var;
            addView(df0Var, dve.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            df0 df0Var2 = new df0(context);
            this.h = df0Var2;
            addView(df0Var2, dve.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(brb.L0(false));
            addView(view, dve.c(-1.0f, -1));
        }
    }

    public final void a(boolean z, float f) {
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.H = null;
        }
        if (!z) {
            this.G = f;
            invalidate();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G, f);
        this.H = ofFloat;
        ofFloat.addUpdateListener(new fx7(this, (byte) 27));
        this.H.addListener(new t7(this, f, (byte) 6));
        this.H.setInterpolator(r53.h);
        this.H.setDuration(420L);
        this.H.start();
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
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, t59] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r1v47, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r21v0, types: [org.telegram.tgnet.TLRPC$Chat] */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.view.View, yoa] */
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
        rc0 rc0Var;
        TLRPC.User user2 = user == null ? chat : user;
        if (user2 == null) {
            return;
        }
        int i = this.y ? brb.G6 : brb.z9;
        wqb wqbVar = this.x;
        this.w.b(user, chat, brb.v0(i, wqbVar), false);
        rc0 rc0Var2 = this.r;
        rc0Var2.o(user2);
        fg0 fg0Var = this.d;
        if (user == null) {
            this.E = -chat.id;
            fg0Var.k(chat.title);
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            if (chatPhoto != null) {
                ?? r1 = chatPhoto.strippedBitmap;
                rc0Var = r1;
            }
            int i2 = this.b;
            this.c.n(ep5.m(i2, 1, user2), "50_50", rc0Var2, user2);
            df0 df0Var = this.f;
            if (!z) {
            }
            df0 df0Var2 = this.h;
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
            fg0Var.setRightPadding(hm.L(z5 ? 30.0f : 0.0f));
            fg0Var.setTranslationX((z5 || !nd6.a0) ? 0.0f : hm.L(30.0f));
            ((ViewGroup.MarginLayoutParams) r6.getLayoutParams()).rightMargin = hm.L((z5 || nd6.a0) ? 12.0f : 36.0f);
            if (z5) {
            }
            r6.setTranslationX(f);
        }
        this.E = user.id;
        fg0Var.k(nec.r(user));
        TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
        if (userProfilePhoto != null) {
            ?? r12 = userProfilePhoto.strippedBitmap;
            rc0Var = r12;
        }
        int i22 = this.b;
        this.c.n(ep5.m(i22, 1, user2), "50_50", rc0Var2, user2);
        df0 df0Var3 = this.f;
        if (!z) {
            if (df0Var3 != null) {
                df0Var3.setAnimatedEmojiDrawable(null);
            }
            Drawable mutate = getContext().getDrawable(R.drawable.media_like_active).mutate();
            df0Var3.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
            df0Var3.setImageDrawable(mutate);
            a0 = nd6.a0("AccDescrLike", null, 2131754846, new Object[0]);
            z5 = true;
        } else if (reaction != null) {
            l79 d = l79.d(reaction);
            if (d.f != null) {
                if (df0Var3 != null) {
                    df0Var3.setAnimatedEmojiDrawable(null);
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iu6.d0(i22).r.get(d.f);
                if (df0Var3 != null) {
                    if (tL_availableReaction != null) {
                        df0Var3.o(ep5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", sq3.d(tL_availableReaction.static_icon.thumbs, brb.a7, 1.0f, false), tL_availableReaction);
                        z6 = true;
                    } else {
                        df0Var3.setImageDrawable(null);
                        z6 = false;
                    }
                    df0Var3.setColorFilter(null);
                } else {
                    z6 = false;
                }
            } else {
                wm wmVar = new wm(0, i22, d.g);
                wmVar.setColorFilter(brb.n0(wqbVar));
                if (df0Var3 != null) {
                    df0Var3.setAnimatedEmojiDrawable(wmVar);
                }
                z6 = true;
            }
            CharSequence text = fg0Var.getText();
            Object obj = d.f;
            if (obj == null) {
                obj = reaction;
            }
            z5 = z6;
            a0 = nd6.a0("AccDescrReactedWith", null, 2131754786, text, obj);
        } else {
            if (df0Var3 != null) {
                df0Var3.setAnimatedEmojiDrawable(null);
                df0Var3.setImageDrawable(null);
            }
            a0 = nd6.a0("AccDescrPersonHasSeen", null, 2131754807, fg0Var.getText());
            z5 = false;
        }
        df0 df0Var22 = this.h;
        if (storyItem == null) {
            this.n = storyItem.id;
            if (df0Var22 != null) {
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia != null) {
                    TLRPC.Photo photo = messageMedia.photo;
                    if (photo != null) {
                        str = null;
                        j2 = 0;
                        df0Var22.j(ep5.i(ad4.w(photo.sizes, 35, false, null, true), storyItem.media.photo), "22_35", null, null, -1, storyItem);
                    } else {
                        str = null;
                        j2 = 0;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            df0Var22.j(ep5.c(ad4.w(document.thumbs, 35, false, null, true), storyItem.media.document), "22_35", null, null, -1, storyItem);
                        }
                    }
                } else {
                    str = null;
                    j2 = 0;
                }
                df0Var22.setRoundRadius(hm.L(3.33f));
            } else {
                str = null;
                j2 = 0;
            }
            if (j <= j2) {
                j3 = storyItem.date;
                if (j3 != j2) {
                    StringBuilder l = b10.l(a0, " ");
                    l.append(nd6.O(j3));
                    a0 = l.toString();
                }
                setContentDescription(a0);
                f = 0.0f;
                ?? r62 = this.e;
                if (j3 != j2) {
                    r62.setVisibility(0);
                    x77 x77Var = storyItem != null ? z2 ? L : K : z3 ? I : J;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append(x77Var.a(getContext(), wqbVar));
                    spannableStringBuilder.append((CharSequence) nd6.O(j3));
                    if (z2 || storyItem == null) {
                        f2 = 9.0f;
                    } else {
                        f2 = 9.0f;
                        if (!TextUtils.isEmpty(storyItem.caption)) {
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            spannableStringBuilder.append((CharSequence) ".");
                            uq3 uq3Var = new uq3();
                            uq3Var.c = 2.33333f;
                            uq3Var.b = hm.L(5.0f);
                            spannableStringBuilder.setSpan(uq3Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) nd6.M0(2131744112, str));
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length, spannableStringBuilder.length(), 33);
                            r62.l(spannableStringBuilder, false);
                            r62.setTranslationY(z3 ? hm.L(-1.0f) : 0.0f);
                            fg0Var.setTranslationY(0.0f);
                            if (z4) {
                                fg0Var.setTranslationY(hm.L(f2));
                                fg0Var.animate().translationY(0.0f);
                                r62.setAlpha(0.0f);
                                r62.animate().alpha(1.0f);
                            }
                        }
                    }
                    if (!z2 && storyItem != null && (storyFwdHeader = storyItem.fwd_from) != null && storyFwdHeader.modified) {
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        spannableStringBuilder.append((CharSequence) ".");
                        uq3 uq3Var2 = new uq3();
                        uq3Var2.c = 2.33333f;
                        uq3Var2.b = hm.L(5.0f);
                        spannableStringBuilder.setSpan(uq3Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        int length2 = spannableStringBuilder.length();
                        spannableStringBuilder.append((CharSequence) "edited");
                        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length2, spannableStringBuilder.length(), 33);
                    }
                    r62.l(spannableStringBuilder, false);
                    r62.setTranslationY(z3 ? hm.L(-1.0f) : 0.0f);
                    fg0Var.setTranslationY(0.0f);
                    if (z4) {
                    }
                } else {
                    r62.setVisibility(8);
                    fg0Var.setTranslationY(hm.L(9.0f));
                }
                fg0Var.setRightPadding(hm.L(z5 ? 30.0f : 0.0f));
                fg0Var.setTranslationX((z5 || !nd6.a0) ? 0.0f : hm.L(30.0f));
                ((ViewGroup.MarginLayoutParams) r62.getLayoutParams()).rightMargin = hm.L((z5 || nd6.a0) ? 12.0f : 36.0f);
                if (z5 && nd6.a0) {
                    f = hm.L(30.0f);
                }
                r62.setTranslationX(f);
            }
        } else {
            str = null;
            j2 = 0;
            this.n = -1;
            if (df0Var22 != null) {
                df0Var22.setImageDrawable(null);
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
        fg0Var.setRightPadding(hm.L(z5 ? 30.0f : 0.0f));
        fg0Var.setTranslationX((z5 || !nd6.a0) ? 0.0f : hm.L(30.0f));
        ((ViewGroup.MarginLayoutParams) r622.getLayoutParams()).rightMargin = hm.L((z5 || nd6.a0) ? 12.0f : 36.0f);
        if (z5) {
            f = hm.L(30.0f);
        }
        r622.setTranslationX(f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        if (this.G < 1.0f) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (this.G * 255.0f), 31);
            z = true;
        } else {
            z = false;
        }
        super.dispatchDraw(canvas);
        if (this.a) {
            float L2 = hm.L(this.y ? 73.0f : 55.0f);
            boolean z2 = nd6.a0;
            wqb wqbVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - L2, getMeasuredHeight() - 1, brb.U0("paintDivider", wqbVar));
            } else {
                canvas.drawLine(L2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, brb.U0("paintDivider", wqbVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.G;
    }

    public wqb getResourcesProvider() {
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
        this.F.g();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(!this.y ? 50 : 58), TLObject.FLAG_30));
    }

    public void setUserReaction(TLRPC.MessagePeerReaction messagePeerReaction) {
        TLRPC.Chat N0;
        TLRPC.User user;
        if (messagePeerReaction == null) {
            return;
        }
        long B1 = s67.B1(messagePeerReaction.peer_id);
        int i = this.b;
        if (B1 > 0) {
            user = ye7.t1(i).Y1(Long.valueOf(B1));
            N0 = null;
        } else {
            N0 = ye7.t1(i).N0(Long.valueOf(-B1));
            user = null;
        }
        c(user, N0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override // tqb
    public final void updateColors() {
        w4b w4bVar = this.w;
        if (w4bVar != null) {
            try {
                um umVar = w4bVar.a;
                if (!(umVar != null) || umVar.G == null) {
                    return;
                }
                umVar.k(Integer.valueOf(brb.v0(this.y ? brb.G6 : brb.z9, this.x)));
                fg0 fg0Var = this.d;
                if (fg0Var != null) {
                    fg0Var.invalidate();
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
