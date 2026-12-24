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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class ee9 extends FrameLayout implements h0c {
    public static final ld7 I;
    public static final ld7 J;
    public static final ld7 K;
    public static final ld7 L;
    public long E;
    public final u92 F;
    public float G;
    public ValueAnimator H;
    public boolean a;
    public final int b;
    public final de9 c;
    public final og0 d;
    public final xxa e;
    public final mf0 f;
    public final mf0 h;
    public int n;
    public final ad0 r;
    public final View s;
    public final vdb w;
    public final k0c x;
    public final boolean y;

    static {
        int i = p0c.s6;
        I = new ld7(R.drawable.msg_mini_checks, i);
        ld7 ld7Var = new ld7(R.drawable.msg_reactions, i);
        ld7Var.g = 16;
        ld7Var.h = 16;
        ld7Var.i = 5.66f;
        J = ld7Var;
        int i2 = p0c.Qk;
        K = new ld7(R.drawable.mini_repost_story, i2);
        L = new ld7(R.drawable.mini_forward_story, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ee9(int i, int i2, k0c k0cVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        float f2;
        this.r = new ad0((k0c) null);
        this.G = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = k0cVar;
        this.F = new u92(this, k0cVar);
        setLayoutParams(new oi9(-1, bm.M(50.0f)));
        int i3 = i == 1 ? 48 : 34;
        de9 de9Var = new de9(this, context, i);
        this.c = de9Var;
        float f3 = i3;
        de9Var.setRoundRadius(bm.M(f3));
        addView(de9Var, n6f.i(f3, f3, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        og0 og0Var = new og0(context, (byte) 4);
        this.d = og0Var;
        xw7.i(og0Var);
        og0Var.setTextSize(16);
        r1c.W(og0Var, p0c.y8, k0cVar);
        og0Var.setEllipsizeByGradient(true);
        og0Var.setImportantForAccessibility(2);
        og0Var.setRightPadding(bm.M(30.0f));
        og0Var.setTranslationX(wi6.a0 ? bm.M(30.0f) : 0.0f);
        og0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f = 7.66f;
            f2 = 73.0f;
        } else {
            f = 5.33f;
            f2 = 55.0f;
        }
        float f4 = f2;
        addView(og0Var, n6f.i(-1.0f, -2.0f, 55, f4, f, 12.0f, 0.0f));
        vdb vdbVar = new vdb(this);
        this.w = vdbVar;
        og0Var.setDrawablePadding(bm.M(3.0f));
        og0Var.i(vdbVar.a);
        xxa xxaVar = new xxa(context);
        this.e = xxaVar;
        xxaVar.setTextSize(13);
        r1c.W(xxaVar, p0c.s6, k0cVar);
        xxaVar.setEllipsizeByGradient(true);
        xxaVar.setImportantForAccessibility(2);
        xxaVar.setTranslationX(wi6.a0 ? bm.M(30.0f) : 0.0f);
        addView(xxaVar, n6f.i(-1.0f, -2.0f, 55, f4, i == 1 ? 24.0f : 19.0f, 20.0f, 0.0f));
        if (z2) {
            mf0 mf0Var = new mf0(context);
            this.f = mf0Var;
            addView(mf0Var, n6f.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            mf0 mf0Var2 = new mf0(context);
            this.h = mf0Var2;
            addView(mf0Var2, n6f.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(p0c.L0(false));
            addView(view, n6f.c(-1.0f, -1));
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
        ofFloat.addUpdateListener(new s39(this, (byte) 6));
        this.H.addListener(new v7(this, f, (byte) 6));
        this.H.setInterpolator(a73.h);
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
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, ee9] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r1v47, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r21v0, types: [org.telegram.tgnet.TLRPC$Chat] */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.view.View, xxa] */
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
        ad0 ad0Var;
        TLRPC.User user2 = user == null ? chat : user;
        if (user2 == null) {
            return;
        }
        int i = this.y ? p0c.A6 : p0c.t9;
        k0c k0cVar = this.x;
        this.w.b(user, chat, p0c.u0(i, k0cVar), false);
        ad0 ad0Var2 = this.r;
        ad0Var2.o(user2);
        og0 og0Var = this.d;
        if (user == null) {
            this.E = -chat.id;
            og0Var.k(chat.title);
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            if (chatPhoto != null) {
                ?? r1 = chatPhoto.strippedBitmap;
                ad0Var = r1;
            }
            int i2 = this.b;
            this.c.n(gu5.m(i2, 1, user2), "50_50", ad0Var2, user2);
            mf0 mf0Var = this.f;
            if (!z) {
            }
            mf0 mf0Var2 = this.h;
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
            og0Var.setRightPadding(bm.M(z5 ? 30.0f : 0.0f));
            og0Var.setTranslationX((z5 || !wi6.a0) ? 0.0f : bm.M(30.0f));
            ((ViewGroup.MarginLayoutParams) r6.getLayoutParams()).rightMargin = bm.M((z5 || wi6.a0) ? 12.0f : 36.0f);
            if (z5) {
            }
            r6.setTranslationX(f);
        }
        this.E = user.id;
        og0Var.k(moc.r(user));
        TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
        if (userProfilePhoto != null) {
            ?? r12 = userProfilePhoto.strippedBitmap;
            ad0Var = r12;
        }
        int i22 = this.b;
        this.c.n(gu5.m(i22, 1, user2), "50_50", ad0Var2, user2);
        mf0 mf0Var3 = this.f;
        if (!z) {
            if (mf0Var3 != null) {
                mf0Var3.setAnimatedEmojiDrawable(null);
            }
            Drawable mutate = getContext().getDrawable(R.drawable.media_like_active).mutate();
            mf0Var3.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
            mf0Var3.setImageDrawable(mutate);
            a0 = wi6.a0("AccDescrLike", null, 2131754846, new Object[0]);
            z5 = true;
        } else if (reaction != null) {
            vf9 d = vf9.d(reaction);
            if (d.f != null) {
                if (mf0Var3 != null) {
                    mf0Var3.setAnimatedEmojiDrawable(null);
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(i22).r.get(d.f);
                if (mf0Var3 != null) {
                    if (tL_availableReaction != null) {
                        mf0Var3.o(gu5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", os3.d(tL_availableReaction.static_icon.thumbs, p0c.U6, 1.0f, false), tL_availableReaction);
                        z6 = true;
                    } else {
                        mf0Var3.setImageDrawable(null);
                        z6 = false;
                    }
                    mf0Var3.setColorFilter(null);
                } else {
                    z6 = false;
                }
            } else {
                qm qmVar = new qm(0, i22, d.g);
                qmVar.setColorFilter(p0c.m0(k0cVar));
                if (mf0Var3 != null) {
                    mf0Var3.setAnimatedEmojiDrawable(qmVar);
                }
                z6 = true;
            }
            CharSequence text = og0Var.getText();
            Object obj = d.f;
            if (obj == null) {
                obj = reaction;
            }
            z5 = z6;
            a0 = wi6.a0("AccDescrReactedWith", null, 2131754786, text, obj);
        } else {
            if (mf0Var3 != null) {
                mf0Var3.setAnimatedEmojiDrawable(null);
                mf0Var3.setImageDrawable(null);
            }
            a0 = wi6.a0("AccDescrPersonHasSeen", null, 2131754807, og0Var.getText());
            z5 = false;
        }
        mf0 mf0Var22 = this.h;
        if (storyItem == null) {
            this.n = storyItem.id;
            if (mf0Var22 != null) {
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia != null) {
                    TLRPC.Photo photo = messageMedia.photo;
                    if (photo != null) {
                        str = null;
                        j2 = 0;
                        mf0Var22.j(gu5.i(uf4.y(photo.sizes, 35, false, null, true), storyItem.media.photo), "22_35", null, null, -1, storyItem);
                    } else {
                        str = null;
                        j2 = 0;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            mf0Var22.j(gu5.c(uf4.y(document.thumbs, 35, false, null, true), storyItem.media.document), "22_35", null, null, -1, storyItem);
                        }
                    }
                } else {
                    str = null;
                    j2 = 0;
                }
                mf0Var22.setRoundRadius(bm.M(3.33f));
            } else {
                str = null;
                j2 = 0;
            }
            if (j <= j2) {
                j3 = storyItem.date;
                if (j3 != j2) {
                    StringBuilder m = o40.m(a0, " ");
                    m.append(wi6.O(j3));
                    a0 = m.toString();
                }
                setContentDescription(a0);
                f = 0.0f;
                ?? r62 = this.e;
                if (j3 != j2) {
                    r62.setVisibility(0);
                    ld7 ld7Var = storyItem != null ? z2 ? L : K : z3 ? I : J;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append(ld7Var.a(getContext(), k0cVar));
                    spannableStringBuilder.append((CharSequence) wi6.O(j3));
                    if (z2 || storyItem == null) {
                        f2 = 9.0f;
                    } else {
                        f2 = 9.0f;
                        if (!TextUtils.isEmpty(storyItem.caption)) {
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            spannableStringBuilder.append((CharSequence) ".");
                            qs3 qs3Var = new qs3();
                            qs3Var.c = 2.33333f;
                            qs3Var.b = bm.M(5.0f);
                            spannableStringBuilder.setSpan(qs3Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) wi6.M0(2131743968, str));
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length, spannableStringBuilder.length(), 33);
                            r62.l(spannableStringBuilder, false);
                            r62.setTranslationY(z3 ? bm.M(-1.0f) : 0.0f);
                            og0Var.setTranslationY(0.0f);
                            if (z4) {
                                og0Var.setTranslationY(bm.M(f2));
                                og0Var.animate().translationY(0.0f);
                                r62.setAlpha(0.0f);
                                r62.animate().alpha(1.0f);
                            }
                        }
                    }
                    if (!z2 && storyItem != null && (storyFwdHeader = storyItem.fwd_from) != null && storyFwdHeader.modified) {
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        spannableStringBuilder.append((CharSequence) ".");
                        qs3 qs3Var2 = new qs3();
                        qs3Var2.c = 2.33333f;
                        qs3Var2.b = bm.M(5.0f);
                        spannableStringBuilder.setSpan(qs3Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        int length2 = spannableStringBuilder.length();
                        spannableStringBuilder.append((CharSequence) "edited");
                        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length2, spannableStringBuilder.length(), 33);
                    }
                    r62.l(spannableStringBuilder, false);
                    r62.setTranslationY(z3 ? bm.M(-1.0f) : 0.0f);
                    og0Var.setTranslationY(0.0f);
                    if (z4) {
                    }
                } else {
                    r62.setVisibility(8);
                    og0Var.setTranslationY(bm.M(9.0f));
                }
                og0Var.setRightPadding(bm.M(z5 ? 30.0f : 0.0f));
                og0Var.setTranslationX((z5 || !wi6.a0) ? 0.0f : bm.M(30.0f));
                ((ViewGroup.MarginLayoutParams) r62.getLayoutParams()).rightMargin = bm.M((z5 || wi6.a0) ? 12.0f : 36.0f);
                if (z5 && wi6.a0) {
                    f = bm.M(30.0f);
                }
                r62.setTranslationX(f);
            }
        } else {
            str = null;
            j2 = 0;
            this.n = -1;
            if (mf0Var22 != null) {
                mf0Var22.setImageDrawable(null);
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
        og0Var.setRightPadding(bm.M(z5 ? 30.0f : 0.0f));
        og0Var.setTranslationX((z5 || !wi6.a0) ? 0.0f : bm.M(30.0f));
        ((ViewGroup.MarginLayoutParams) r622.getLayoutParams()).rightMargin = bm.M((z5 || wi6.a0) ? 12.0f : 36.0f);
        if (z5) {
            f = bm.M(30.0f);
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
            float M = bm.M(this.y ? 73.0f : 55.0f);
            boolean z2 = wi6.a0;
            k0c k0cVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, p0c.U0(k0cVar));
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, p0c.U0(k0cVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.G;
    }

    public k0c getResourcesProvider() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(!this.y ? 50 : 58), TLObject.FLAG_30));
    }

    public void setUserReaction(TLRPC.MessagePeerReaction messagePeerReaction) {
        TLRPC.Chat M0;
        TLRPC.User user;
        if (messagePeerReaction == null) {
            return;
        }
        long F1 = fc7.F1(messagePeerReaction.peer_id);
        int i = this.b;
        if (F1 > 0) {
            user = pk7.u1(i).Z1(Long.valueOf(F1));
            M0 = null;
        } else {
            M0 = pk7.u1(i).M0(Long.valueOf(-F1));
            user = null;
        }
        c(user, M0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override // h0c
    public final void updateColors() {
        vdb vdbVar = this.w;
        if (vdbVar != null) {
            try {
                om omVar = vdbVar.a;
                if (!(omVar != null) || omVar.G == null) {
                    return;
                }
                omVar.k(Integer.valueOf(p0c.u0(this.y ? p0c.A6 : p0c.t9, this.x)));
                og0 og0Var = this.d;
                if (og0Var != null) {
                    og0Var.invalidate();
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
