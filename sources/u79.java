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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class u79 extends FrameLayout implements vsb {
    public static final g97 I;
    public static final g97 J;
    public static final g97 K;
    public static final g97 L;
    public long E;
    public final b92 F;
    public float G;
    public ValueAnimator H;
    public boolean a;
    public final int b;
    public final t79 c;
    public final pf0 d;
    public final dra e;
    public final ne0 f;
    public final ne0 h;
    public int n;
    public final bc0 r;
    public final View s;
    public final b7b w;
    public final ysb x;
    public final boolean y;

    static {
        int i = ctb.y6;
        I = new g97(R.drawable.msg_mini_checks, i);
        g97 g97Var = new g97(R.drawable.msg_reactions, i);
        g97Var.g = 16;
        g97Var.h = 16;
        g97Var.i = 5.66f;
        J = g97Var;
        int i2 = ctb.Yk;
        K = new g97(R.drawable.mini_repost_story, i2);
        L = new g97(R.drawable.mini_forward_story, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public u79(int i, int i2, ysb ysbVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        float f2;
        this.r = new bc0((ysb) null);
        this.G = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = ysbVar;
        this.F = new b92(this, ysbVar);
        setLayoutParams(new kc9(-1, gl.M(50.0f)));
        int i3 = i == 1 ? 48 : 34;
        t79 t79Var = new t79(this, context, i);
        this.c = t79Var;
        float f3 = i3;
        t79Var.setRoundRadius(gl.M(f3));
        addView(t79Var, uxe.i(f3, f3, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        pf0 pf0Var = new pf0(context, (byte) 4);
        this.d = pf0Var;
        nr7.i(pf0Var);
        pf0Var.setTextSize(16);
        aub.W(pf0Var, ctb.E8, ysbVar);
        pf0Var.setEllipsizeByGradient(true);
        pf0Var.setImportantForAccessibility(2);
        pf0Var.setRightPadding(gl.M(30.0f));
        pf0Var.setTranslationX(ve6.a0 ? gl.M(30.0f) : 0.0f);
        pf0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f = 7.66f;
            f2 = 73.0f;
        } else {
            f = 5.33f;
            f2 = 55.0f;
        }
        float f4 = f2;
        addView(pf0Var, uxe.i(-1.0f, -2.0f, 55, f4, f, 12.0f, 0.0f));
        b7b b7bVar = new b7b(this);
        this.w = b7bVar;
        pf0Var.setDrawablePadding(gl.M(3.0f));
        pf0Var.i(b7bVar.a);
        dra draVar = new dra(context);
        this.e = draVar;
        draVar.setTextSize(13);
        aub.W(draVar, ctb.y6, ysbVar);
        draVar.setEllipsizeByGradient(true);
        draVar.setImportantForAccessibility(2);
        draVar.setTranslationX(ve6.a0 ? gl.M(30.0f) : 0.0f);
        addView(draVar, uxe.i(-1.0f, -2.0f, 55, f4, i == 1 ? 24.0f : 19.0f, 20.0f, 0.0f));
        if (z2) {
            ne0 ne0Var = new ne0(context);
            this.f = ne0Var;
            addView(ne0Var, uxe.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            ne0 ne0Var2 = new ne0(context);
            this.h = ne0Var2;
            addView(ne0Var2, uxe.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(ctb.L0(false));
            addView(view, uxe.c(-1.0f, -1));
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
        ofFloat.addUpdateListener(new vs7(this, (byte) 29));
        this.H.addListener(new t7(this, f, (byte) 6));
        this.H.setInterpolator(q53.h);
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
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, u79] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r1v47, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r21v0, types: [org.telegram.tgnet.TLRPC$Chat] */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.view.View, dra] */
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
        bc0 bc0Var;
        TLRPC.User user2 = user == null ? chat : user;
        if (user2 == null) {
            return;
        }
        int i = this.y ? ctb.G6 : ctb.z9;
        ysb ysbVar = this.x;
        this.w.b(user, chat, ctb.v0(i, ysbVar), false);
        bc0 bc0Var2 = this.r;
        bc0Var2.o(user2);
        pf0 pf0Var = this.d;
        if (user == null) {
            this.E = -chat.id;
            pf0Var.k(chat.title);
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            if (chatPhoto != null) {
                ?? r1 = chatPhoto.strippedBitmap;
                bc0Var = r1;
            }
            int i2 = this.b;
            this.c.n(jq5.m(i2, 1, user2), "50_50", bc0Var2, user2);
            ne0 ne0Var = this.f;
            if (!z) {
            }
            ne0 ne0Var2 = this.h;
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
            pf0Var.setRightPadding(gl.M(z5 ? 30.0f : 0.0f));
            pf0Var.setTranslationX((z5 || !ve6.a0) ? 0.0f : gl.M(30.0f));
            ((ViewGroup.MarginLayoutParams) r6.getLayoutParams()).rightMargin = gl.M((z5 || ve6.a0) ? 12.0f : 36.0f);
            if (z5) {
            }
            r6.setTranslationX(f);
        }
        this.E = user.id;
        pf0Var.k(ogc.r(user));
        TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
        if (userProfilePhoto != null) {
            ?? r12 = userProfilePhoto.strippedBitmap;
            bc0Var = r12;
        }
        int i22 = this.b;
        this.c.n(jq5.m(i22, 1, user2), "50_50", bc0Var2, user2);
        ne0 ne0Var3 = this.f;
        if (!z) {
            if (ne0Var3 != null) {
                ne0Var3.setAnimatedEmojiDrawable(null);
            }
            Drawable mutate = getContext().getDrawable(R.drawable.media_like_active).mutate();
            ne0Var3.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
            ne0Var3.setImageDrawable(mutate);
            a0 = ve6.a0("AccDescrLike", null, 2131754846, new Object[0]);
            z5 = true;
        } else if (reaction != null) {
            m99 d = m99.d(reaction);
            if (d.f != null) {
                if (ne0Var3 != null) {
                    ne0Var3.setAnimatedEmojiDrawable(null);
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ov6.d0(i22).r.get(d.f);
                if (ne0Var3 != null) {
                    if (tL_availableReaction != null) {
                        ne0Var3.o(jq5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", sq3.d(tL_availableReaction.static_icon.thumbs, ctb.a7, 1.0f, false), tL_availableReaction);
                        z6 = true;
                    } else {
                        ne0Var3.setImageDrawable(null);
                        z6 = false;
                    }
                    ne0Var3.setColorFilter(null);
                } else {
                    z6 = false;
                }
            } else {
                vl vlVar = new vl(0, i22, d.g);
                vlVar.setColorFilter(ctb.n0(ysbVar));
                if (ne0Var3 != null) {
                    ne0Var3.setAnimatedEmojiDrawable(vlVar);
                }
                z6 = true;
            }
            CharSequence text = pf0Var.getText();
            Object obj = d.f;
            if (obj == null) {
                obj = reaction;
            }
            z5 = z6;
            a0 = ve6.a0("AccDescrReactedWith", null, 2131754786, text, obj);
        } else {
            if (ne0Var3 != null) {
                ne0Var3.setAnimatedEmojiDrawable(null);
                ne0Var3.setImageDrawable(null);
            }
            a0 = ve6.a0("AccDescrPersonHasSeen", null, 2131754807, pf0Var.getText());
            z5 = false;
        }
        ne0 ne0Var22 = this.h;
        if (storyItem == null) {
            this.n = storyItem.id;
            if (ne0Var22 != null) {
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia != null) {
                    TLRPC.Photo photo = messageMedia.photo;
                    if (photo != null) {
                        str = null;
                        j2 = 0;
                        ne0Var22.j(jq5.i(vd4.x(photo.sizes, 35, false, null, true), storyItem.media.photo), "22_35", null, null, -1, storyItem);
                    } else {
                        str = null;
                        j2 = 0;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            ne0Var22.j(jq5.c(vd4.x(document.thumbs, 35, false, null, true), storyItem.media.document), "22_35", null, null, -1, storyItem);
                        }
                    }
                } else {
                    str = null;
                    j2 = 0;
                }
                ne0Var22.setRoundRadius(gl.M(3.33f));
            } else {
                str = null;
                j2 = 0;
            }
            if (j <= j2) {
                j3 = storyItem.date;
                if (j3 != j2) {
                    StringBuilder l = m00.l(a0, " ");
                    l.append(ve6.O(j3));
                    a0 = l.toString();
                }
                setContentDescription(a0);
                f = 0.0f;
                ?? r62 = this.e;
                if (j3 != j2) {
                    r62.setVisibility(0);
                    g97 g97Var = storyItem != null ? z2 ? L : K : z3 ? I : J;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append(g97Var.a(getContext(), ysbVar));
                    spannableStringBuilder.append((CharSequence) ve6.O(j3));
                    if (z2 || storyItem == null) {
                        f2 = 9.0f;
                    } else {
                        f2 = 9.0f;
                        if (!TextUtils.isEmpty(storyItem.caption)) {
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            spannableStringBuilder.append((CharSequence) ".");
                            vq3 vq3Var = new vq3();
                            vq3Var.c = 2.33333f;
                            vq3Var.b = gl.M(5.0f);
                            spannableStringBuilder.setSpan(vq3Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) ve6.M0(2131744136, str));
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length, spannableStringBuilder.length(), 33);
                            r62.l(spannableStringBuilder, false);
                            r62.setTranslationY(z3 ? gl.M(-1.0f) : 0.0f);
                            pf0Var.setTranslationY(0.0f);
                            if (z4) {
                                pf0Var.setTranslationY(gl.M(f2));
                                pf0Var.animate().translationY(0.0f);
                                r62.setAlpha(0.0f);
                                r62.animate().alpha(1.0f);
                            }
                        }
                    }
                    if (!z2 && storyItem != null && (storyFwdHeader = storyItem.fwd_from) != null && storyFwdHeader.modified) {
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        spannableStringBuilder.append((CharSequence) ".");
                        vq3 vq3Var2 = new vq3();
                        vq3Var2.c = 2.33333f;
                        vq3Var2.b = gl.M(5.0f);
                        spannableStringBuilder.setSpan(vq3Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        int length2 = spannableStringBuilder.length();
                        spannableStringBuilder.append((CharSequence) "edited");
                        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length2, spannableStringBuilder.length(), 33);
                    }
                    r62.l(spannableStringBuilder, false);
                    r62.setTranslationY(z3 ? gl.M(-1.0f) : 0.0f);
                    pf0Var.setTranslationY(0.0f);
                    if (z4) {
                    }
                } else {
                    r62.setVisibility(8);
                    pf0Var.setTranslationY(gl.M(9.0f));
                }
                pf0Var.setRightPadding(gl.M(z5 ? 30.0f : 0.0f));
                pf0Var.setTranslationX((z5 || !ve6.a0) ? 0.0f : gl.M(30.0f));
                ((ViewGroup.MarginLayoutParams) r62.getLayoutParams()).rightMargin = gl.M((z5 || ve6.a0) ? 12.0f : 36.0f);
                if (z5 && ve6.a0) {
                    f = gl.M(30.0f);
                }
                r62.setTranslationX(f);
            }
        } else {
            str = null;
            j2 = 0;
            this.n = -1;
            if (ne0Var22 != null) {
                ne0Var22.setImageDrawable(null);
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
        pf0Var.setRightPadding(gl.M(z5 ? 30.0f : 0.0f));
        pf0Var.setTranslationX((z5 || !ve6.a0) ? 0.0f : gl.M(30.0f));
        ((ViewGroup.MarginLayoutParams) r622.getLayoutParams()).rightMargin = gl.M((z5 || ve6.a0) ? 12.0f : 36.0f);
        if (z5) {
            f = gl.M(30.0f);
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
            float M = gl.M(this.y ? 73.0f : 55.0f);
            boolean z2 = ve6.a0;
            ysb ysbVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, ctb.U0("paintDivider", ysbVar));
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, ctb.U0("paintDivider", ysbVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.G;
    }

    public ysb getResourcesProvider() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(!this.y ? 50 : 58), TLObject.FLAG_30));
    }

    public void setUserReaction(TLRPC.MessagePeerReaction messagePeerReaction) {
        TLRPC.Chat M0;
        TLRPC.User user;
        if (messagePeerReaction == null) {
            return;
        }
        long B1 = a87.B1(messagePeerReaction.peer_id);
        int i = this.b;
        if (B1 > 0) {
            user = fg7.s1(i).X1(Long.valueOf(B1));
            M0 = null;
        } else {
            M0 = fg7.s1(i).M0(Long.valueOf(-B1));
            user = null;
        }
        c(user, M0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override // vsb
    public final void updateColors() {
        b7b b7bVar = this.w;
        if (b7bVar != null) {
            try {
                tl tlVar = b7bVar.a;
                if (!(tlVar != null) || tlVar.G == null) {
                    return;
                }
                tlVar.k(Integer.valueOf(ctb.v0(this.y ? ctb.G6 : ctb.z9, this.x)));
                pf0 pf0Var = this.d;
                if (pf0Var != null) {
                    pf0Var.invalidate();
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
