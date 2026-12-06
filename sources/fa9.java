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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class fa9 extends FrameLayout implements kvb {
    public static final qa7 I;
    public static final qa7 J;
    public static final qa7 K;
    public static final qa7 L;
    public long E;
    public final t92 F;
    public float G;
    public ValueAnimator H;
    public boolean a;
    public final int b;
    public final ea9 c;
    public final ig0 d;
    public final tta e;
    public final gf0 f;
    public final gf0 h;
    public int n;
    public final uc0 r;
    public final View s;
    public final r9b w;
    public final nvb x;
    public final boolean y;

    static {
        int i = svb.y6;
        I = new qa7(R.drawable.msg_mini_checks, i);
        qa7 qa7Var = new qa7(R.drawable.msg_reactions, i);
        qa7Var.g = 16;
        qa7Var.h = 16;
        qa7Var.i = 5.66f;
        J = qa7Var;
        int i2 = svb.Wk;
        K = new qa7(R.drawable.mini_repost_story, i2);
        L = new qa7(R.drawable.mini_forward_story, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public fa9(int i, int i2, nvb nvbVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        float f2;
        this.r = new uc0((nvb) null);
        this.G = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = nvbVar;
        this.F = new t92(this, nvbVar);
        setLayoutParams(new qe9(-1, ul.M(50.0f)));
        int i3 = i == 1 ? 48 : 34;
        ea9 ea9Var = new ea9(this, context, i);
        this.c = ea9Var;
        float f3 = i3;
        ea9Var.setRoundRadius(ul.M(f3));
        addView(ea9Var, n0f.i(f3, f3, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        ig0 ig0Var = new ig0(context, (byte) 4);
        this.d = ig0Var;
        yt7.i(ig0Var);
        ig0Var.setTextSize(16);
        qwb.W(ig0Var, svb.E8, nvbVar);
        ig0Var.setEllipsizeByGradient(true);
        ig0Var.setImportantForAccessibility(2);
        ig0Var.setRightPadding(ul.M(30.0f));
        ig0Var.setTranslationX(fg6.a0 ? ul.M(30.0f) : 0.0f);
        ig0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f = 7.66f;
            f2 = 73.0f;
        } else {
            f = 5.33f;
            f2 = 55.0f;
        }
        float f4 = f2;
        addView(ig0Var, n0f.i(-1.0f, -2.0f, 55, f4, f, 12.0f, 0.0f));
        r9b r9bVar = new r9b(this);
        this.w = r9bVar;
        ig0Var.setDrawablePadding(ul.M(3.0f));
        ig0Var.i(r9bVar.a);
        tta ttaVar = new tta(context);
        this.e = ttaVar;
        ttaVar.setTextSize(13);
        qwb.W(ttaVar, svb.y6, nvbVar);
        ttaVar.setEllipsizeByGradient(true);
        ttaVar.setImportantForAccessibility(2);
        ttaVar.setTranslationX(fg6.a0 ? ul.M(30.0f) : 0.0f);
        addView(ttaVar, n0f.i(-1.0f, -2.0f, 55, f4, i == 1 ? 24.0f : 19.0f, 20.0f, 0.0f));
        if (z2) {
            gf0 gf0Var = new gf0(context);
            this.f = gf0Var;
            addView(gf0Var, n0f.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            gf0 gf0Var2 = new gf0(context);
            this.h = gf0Var2;
            addView(gf0Var2, n0f.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(svb.M0(false));
            addView(view, n0f.c(-1.0f, -1));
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
        ofFloat.addUpdateListener(new n49(this, (byte) 3));
        this.H.addListener(new v7(this, f, (byte) 6));
        this.H.setInterpolator(n63.h);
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
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, fa9] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r1v47, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r21v0, types: [org.telegram.tgnet.TLRPC$Chat] */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.view.View, tta] */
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
        uc0 uc0Var;
        TLRPC.User user2 = user == null ? chat : user;
        if (user2 == null) {
            return;
        }
        int i = this.y ? svb.G6 : svb.z9;
        nvb nvbVar = this.x;
        this.w.b(user, chat, svb.w0(i, nvbVar), false);
        uc0 uc0Var2 = this.r;
        uc0Var2.o(user2);
        ig0 ig0Var = this.d;
        if (user == null) {
            this.E = -chat.id;
            ig0Var.k(chat.title);
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            if (chatPhoto != null) {
                ?? r1 = chatPhoto.strippedBitmap;
                uc0Var = r1;
            }
            int i2 = this.b;
            this.c.n(sr5.m(i2, 1, user2), "50_50", uc0Var2, user2);
            gf0 gf0Var = this.f;
            if (!z) {
            }
            gf0 gf0Var2 = this.h;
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
            ig0Var.setRightPadding(ul.M(z5 ? 30.0f : 0.0f));
            ig0Var.setTranslationX((z5 || !fg6.a0) ? 0.0f : ul.M(30.0f));
            ((ViewGroup.MarginLayoutParams) r6.getLayoutParams()).rightMargin = ul.M((z5 || fg6.a0) ? 12.0f : 36.0f);
            if (z5) {
            }
            r6.setTranslationX(f);
        }
        this.E = user.id;
        ig0Var.k(ijc.r(user));
        TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
        if (userProfilePhoto != null) {
            ?? r12 = userProfilePhoto.strippedBitmap;
            uc0Var = r12;
        }
        int i22 = this.b;
        this.c.n(sr5.m(i22, 1, user2), "50_50", uc0Var2, user2);
        gf0 gf0Var3 = this.f;
        if (!z) {
            if (gf0Var3 != null) {
                gf0Var3.setAnimatedEmojiDrawable(null);
            }
            Drawable mutate = getContext().getDrawable(R.drawable.media_like_active).mutate();
            gf0Var3.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
            gf0Var3.setImageDrawable(mutate);
            a0 = fg6.a0("AccDescrLike", null, 2131754846, new Object[0]);
            z5 = true;
        } else if (reaction != null) {
            wb9 d = wb9.d(reaction);
            if (d.f != null) {
                if (gf0Var3 != null) {
                    gf0Var3.setAnimatedEmojiDrawable(null);
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) yw6.d0(i22).r.get(d.f);
                if (gf0Var3 != null) {
                    if (tL_availableReaction != null) {
                        gf0Var3.o(sr5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", sr3.d(tL_availableReaction.static_icon.thumbs, svb.a7, 1.0f, false), tL_availableReaction);
                        z6 = true;
                    } else {
                        gf0Var3.setImageDrawable(null);
                        z6 = false;
                    }
                    gf0Var3.setColorFilter(null);
                } else {
                    z6 = false;
                }
            } else {
                jm jmVar = new jm(0, i22, d.g);
                jmVar.setColorFilter(svb.n0(nvbVar));
                if (gf0Var3 != null) {
                    gf0Var3.setAnimatedEmojiDrawable(jmVar);
                }
                z6 = true;
            }
            CharSequence text = ig0Var.getText();
            Object obj = d.f;
            if (obj == null) {
                obj = reaction;
            }
            z5 = z6;
            a0 = fg6.a0("AccDescrReactedWith", null, 2131754786, text, obj);
        } else {
            if (gf0Var3 != null) {
                gf0Var3.setAnimatedEmojiDrawable(null);
                gf0Var3.setImageDrawable(null);
            }
            a0 = fg6.a0("AccDescrPersonHasSeen", null, 2131754807, ig0Var.getText());
            z5 = false;
        }
        gf0 gf0Var22 = this.h;
        if (storyItem == null) {
            this.n = storyItem.id;
            if (gf0Var22 != null) {
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia != null) {
                    TLRPC.Photo photo = messageMedia.photo;
                    if (photo != null) {
                        str = null;
                        j2 = 0;
                        gf0Var22.j(sr5.i(df4.x(photo.sizes, 35, false, null, true), storyItem.media.photo), "22_35", null, null, -1, storyItem);
                    } else {
                        str = null;
                        j2 = 0;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            gf0Var22.j(sr5.c(df4.x(document.thumbs, 35, false, null, true), storyItem.media.document), "22_35", null, null, -1, storyItem);
                        }
                    }
                } else {
                    str = null;
                    j2 = 0;
                }
                gf0Var22.setRoundRadius(ul.M(3.33f));
            } else {
                str = null;
                j2 = 0;
            }
            if (j <= j2) {
                j3 = storyItem.date;
                if (j3 != j2) {
                    StringBuilder l = f10.l(a0, " ");
                    l.append(fg6.O(j3));
                    a0 = l.toString();
                }
                setContentDescription(a0);
                f = 0.0f;
                ?? r62 = this.e;
                if (j3 != j2) {
                    r62.setVisibility(0);
                    qa7 qa7Var = storyItem != null ? z2 ? L : K : z3 ? I : J;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append(qa7Var.a(getContext(), nvbVar));
                    spannableStringBuilder.append((CharSequence) fg6.O(j3));
                    if (z2 || storyItem == null) {
                        f2 = 9.0f;
                    } else {
                        f2 = 9.0f;
                        if (!TextUtils.isEmpty(storyItem.caption)) {
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            spannableStringBuilder.append((CharSequence) ".");
                            ur3 ur3Var = new ur3();
                            ur3Var.c = 2.33333f;
                            ur3Var.b = ul.M(5.0f);
                            spannableStringBuilder.setSpan(ur3Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) fg6.M0(2131744086, str));
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length, spannableStringBuilder.length(), 33);
                            r62.l(spannableStringBuilder, false);
                            r62.setTranslationY(z3 ? ul.M(-1.0f) : 0.0f);
                            ig0Var.setTranslationY(0.0f);
                            if (z4) {
                                ig0Var.setTranslationY(ul.M(f2));
                                ig0Var.animate().translationY(0.0f);
                                r62.setAlpha(0.0f);
                                r62.animate().alpha(1.0f);
                            }
                        }
                    }
                    if (!z2 && storyItem != null && (storyFwdHeader = storyItem.fwd_from) != null && storyFwdHeader.modified) {
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        spannableStringBuilder.append((CharSequence) ".");
                        ur3 ur3Var2 = new ur3();
                        ur3Var2.c = 2.33333f;
                        ur3Var2.b = ul.M(5.0f);
                        spannableStringBuilder.setSpan(ur3Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        int length2 = spannableStringBuilder.length();
                        spannableStringBuilder.append((CharSequence) "edited");
                        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length2, spannableStringBuilder.length(), 33);
                    }
                    r62.l(spannableStringBuilder, false);
                    r62.setTranslationY(z3 ? ul.M(-1.0f) : 0.0f);
                    ig0Var.setTranslationY(0.0f);
                    if (z4) {
                    }
                } else {
                    r62.setVisibility(8);
                    ig0Var.setTranslationY(ul.M(9.0f));
                }
                ig0Var.setRightPadding(ul.M(z5 ? 30.0f : 0.0f));
                ig0Var.setTranslationX((z5 || !fg6.a0) ? 0.0f : ul.M(30.0f));
                ((ViewGroup.MarginLayoutParams) r62.getLayoutParams()).rightMargin = ul.M((z5 || fg6.a0) ? 12.0f : 36.0f);
                if (z5 && fg6.a0) {
                    f = ul.M(30.0f);
                }
                r62.setTranslationX(f);
            }
        } else {
            str = null;
            j2 = 0;
            this.n = -1;
            if (gf0Var22 != null) {
                gf0Var22.setImageDrawable(null);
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
        ig0Var.setRightPadding(ul.M(z5 ? 30.0f : 0.0f));
        ig0Var.setTranslationX((z5 || !fg6.a0) ? 0.0f : ul.M(30.0f));
        ((ViewGroup.MarginLayoutParams) r622.getLayoutParams()).rightMargin = ul.M((z5 || fg6.a0) ? 12.0f : 36.0f);
        if (z5) {
            f = ul.M(30.0f);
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
            float M = ul.M(this.y ? 73.0f : 55.0f);
            boolean z2 = fg6.a0;
            nvb nvbVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, svb.V0("paintDivider", nvbVar));
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, svb.V0("paintDivider", nvbVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.G;
    }

    public nvb getResourcesProvider() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(!this.y ? 50 : 58), TLObject.FLAG_30));
    }

    public void setUserReaction(TLRPC.MessagePeerReaction messagePeerReaction) {
        TLRPC.Chat M0;
        TLRPC.User user;
        if (messagePeerReaction == null) {
            return;
        }
        long C1 = k97.C1(messagePeerReaction.peer_id);
        int i = this.b;
        if (C1 > 0) {
            user = qh7.s1(i).X1(Long.valueOf(C1));
            M0 = null;
        } else {
            M0 = qh7.s1(i).M0(Long.valueOf(-C1));
            user = null;
        }
        c(user, M0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override // kvb
    public final void updateColors() {
        r9b r9bVar = this.w;
        if (r9bVar != null) {
            try {
                hm hmVar = r9bVar.a;
                if (!(hmVar != null) || hmVar.G == null) {
                    return;
                }
                hmVar.k(Integer.valueOf(svb.w0(this.y ? svb.G6 : svb.z9, this.x)));
                ig0 ig0Var = this.d;
                if (ig0Var != null) {
                    ig0Var.invalidate();
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
