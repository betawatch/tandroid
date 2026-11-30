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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class m59 extends FrameLayout implements hqb {
    public static final d77 I;
    public static final d77 J;
    public static final d77 K;
    public static final d77 L;
    public long E;
    public final g82 F;
    public float G;
    public ValueAnimator H;
    public boolean a;
    public final int b;
    public final l59 c;
    public final ff0 d;
    public final qoa e;
    public final de0 f;
    public final de0 h;
    public int n;
    public final rb0 r;
    public final View s;
    public final q4b w;
    public final kqb x;
    public final boolean y;

    static {
        int i = pqb.y6;
        I = new d77(R.drawable.msg_mini_checks, i);
        d77 d77Var = new d77(R.drawable.msg_reactions, i);
        d77Var.g = 16;
        d77Var.h = 16;
        d77Var.i = 5.66f;
        J = d77Var;
        int i2 = pqb.Yk;
        K = new d77(R.drawable.mini_repost_story, i2);
        L = new d77(R.drawable.mini_forward_story, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m59(int i, int i2, kqb kqbVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        float f2;
        this.r = new rb0((kqb) null);
        this.G = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = kqbVar;
        this.F = new g82(this, kqbVar);
        setLayoutParams(new z99(-1, gl.M(50.0f)));
        int i3 = i == 1 ? 48 : 34;
        l59 l59Var = new l59(this, context, i);
        this.c = l59Var;
        float f3 = i3;
        l59Var.setRoundRadius(gl.M(f3));
        addView(l59Var, que.i(f3, f3, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        ff0 ff0Var = new ff0(context, (byte) 4);
        this.d = ff0Var;
        ep7.i(ff0Var);
        ff0Var.setTextSize(16);
        nrb.W(ff0Var, pqb.E8, kqbVar);
        ff0Var.setEllipsizeByGradient(true);
        ff0Var.setImportantForAccessibility(2);
        ff0Var.setRightPadding(gl.M(30.0f));
        ff0Var.setTranslationX(sc6.a0 ? gl.M(30.0f) : 0.0f);
        ff0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f = 7.66f;
            f2 = 73.0f;
        } else {
            f = 5.33f;
            f2 = 55.0f;
        }
        float f4 = f2;
        addView(ff0Var, que.i(-1.0f, -2.0f, 55, f4, f, 12.0f, 0.0f));
        q4b q4bVar = new q4b(this);
        this.w = q4bVar;
        ff0Var.setDrawablePadding(gl.M(3.0f));
        ff0Var.i(q4bVar.a);
        qoa qoaVar = new qoa(context);
        this.e = qoaVar;
        qoaVar.setTextSize(13);
        nrb.W(qoaVar, pqb.y6, kqbVar);
        qoaVar.setEllipsizeByGradient(true);
        qoaVar.setImportantForAccessibility(2);
        qoaVar.setTranslationX(sc6.a0 ? gl.M(30.0f) : 0.0f);
        addView(qoaVar, que.i(-1.0f, -2.0f, 55, f4, i == 1 ? 24.0f : 19.0f, 20.0f, 0.0f));
        if (z2) {
            de0 de0Var = new de0(context);
            this.f = de0Var;
            addView(de0Var, que.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            de0 de0Var2 = new de0(context);
            this.h = de0Var2;
            addView(de0Var2, que.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(pqb.L0(false));
            addView(view, que.c(-1.0f, -1));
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
        ofFloat.addUpdateListener(new i08(this, (byte) 25));
        this.H.addListener(new t7(this, f, (byte) 6));
        this.H.setInterpolator(t43.h);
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
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, m59] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r1v47, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r21v0, types: [org.telegram.tgnet.TLRPC$Chat] */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.view.View, qoa] */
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
        rb0 rb0Var;
        TLRPC.User user2 = user == null ? chat : user;
        if (user2 == null) {
            return;
        }
        int i = this.y ? pqb.G6 : pqb.z9;
        kqb kqbVar = this.x;
        this.w.b(user, chat, pqb.v0(i, kqbVar), false);
        rb0 rb0Var2 = this.r;
        rb0Var2.o(user2);
        ff0 ff0Var = this.d;
        if (user == null) {
            this.E = -chat.id;
            ff0Var.k(chat.title);
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            if (chatPhoto != null) {
                ?? r1 = chatPhoto.strippedBitmap;
                rb0Var = r1;
            }
            int i2 = this.b;
            this.c.n(io5.m(i2, 1, user2), "50_50", rb0Var2, user2);
            de0 de0Var = this.f;
            if (!z) {
            }
            de0 de0Var2 = this.h;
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
            ff0Var.setRightPadding(gl.M(z5 ? 30.0f : 0.0f));
            ff0Var.setTranslationX((z5 || !sc6.a0) ? 0.0f : gl.M(30.0f));
            ((ViewGroup.MarginLayoutParams) r6.getLayoutParams()).rightMargin = gl.M((z5 || sc6.a0) ? 12.0f : 36.0f);
            if (z5) {
            }
            r6.setTranslationX(f);
        }
        this.E = user.id;
        ff0Var.k(cec.r(user));
        TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
        if (userProfilePhoto != null) {
            ?? r12 = userProfilePhoto.strippedBitmap;
            rb0Var = r12;
        }
        int i22 = this.b;
        this.c.n(io5.m(i22, 1, user2), "50_50", rb0Var2, user2);
        de0 de0Var3 = this.f;
        if (!z) {
            if (de0Var3 != null) {
                de0Var3.setAnimatedEmojiDrawable(null);
            }
            Drawable mutate = getContext().getDrawable(R.drawable.media_like_active).mutate();
            de0Var3.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
            de0Var3.setImageDrawable(mutate);
            a0 = sc6.a0("AccDescrLike", null, 2131754846, new Object[0]);
            z5 = true;
        } else if (reaction != null) {
            e79 d = e79.d(reaction);
            if (d.f != null) {
                if (de0Var3 != null) {
                    de0Var3.setAnimatedEmojiDrawable(null);
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ot6.d0(i22).r.get(d.f);
                if (de0Var3 != null) {
                    if (tL_availableReaction != null) {
                        de0Var3.o(io5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", vp3.d(tL_availableReaction.static_icon.thumbs, pqb.a7, 1.0f, false), tL_availableReaction);
                        z6 = true;
                    } else {
                        de0Var3.setImageDrawable(null);
                        z6 = false;
                    }
                    de0Var3.setColorFilter(null);
                } else {
                    z6 = false;
                }
            } else {
                vl vlVar = new vl(0, i22, d.g);
                vlVar.setColorFilter(pqb.n0(kqbVar));
                if (de0Var3 != null) {
                    de0Var3.setAnimatedEmojiDrawable(vlVar);
                }
                z6 = true;
            }
            CharSequence text = ff0Var.getText();
            Object obj = d.f;
            if (obj == null) {
                obj = reaction;
            }
            z5 = z6;
            a0 = sc6.a0("AccDescrReactedWith", null, 2131754786, text, obj);
        } else {
            if (de0Var3 != null) {
                de0Var3.setAnimatedEmojiDrawable(null);
                de0Var3.setImageDrawable(null);
            }
            a0 = sc6.a0("AccDescrPersonHasSeen", null, 2131754807, ff0Var.getText());
            z5 = false;
        }
        de0 de0Var22 = this.h;
        if (storyItem == null) {
            this.n = storyItem.id;
            if (de0Var22 != null) {
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia != null) {
                    TLRPC.Photo photo = messageMedia.photo;
                    if (photo != null) {
                        str = null;
                        j2 = 0;
                        de0Var22.j(io5.i(tc4.x(photo.sizes, 35, false, null, true), storyItem.media.photo), "22_35", null, null, -1, storyItem);
                    } else {
                        str = null;
                        j2 = 0;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            de0Var22.j(io5.c(tc4.x(document.thumbs, 35, false, null, true), storyItem.media.document), "22_35", null, null, -1, storyItem);
                        }
                    }
                } else {
                    str = null;
                    j2 = 0;
                }
                de0Var22.setRoundRadius(gl.M(3.33f));
            } else {
                str = null;
                j2 = 0;
            }
            if (j <= j2) {
                j3 = storyItem.date;
                if (j3 != j2) {
                    StringBuilder l = b00.l(a0, " ");
                    l.append(sc6.O(j3));
                    a0 = l.toString();
                }
                setContentDescription(a0);
                f = 0.0f;
                ?? r62 = this.e;
                if (j3 != j2) {
                    r62.setVisibility(0);
                    d77 d77Var = storyItem != null ? z2 ? L : K : z3 ? I : J;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append(d77Var.a(getContext(), kqbVar));
                    spannableStringBuilder.append((CharSequence) sc6.O(j3));
                    if (z2 || storyItem == null) {
                        f2 = 9.0f;
                    } else {
                        f2 = 9.0f;
                        if (!TextUtils.isEmpty(storyItem.caption)) {
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            spannableStringBuilder.append((CharSequence) ".");
                            xp3 xp3Var = new xp3();
                            xp3Var.c = 2.33333f;
                            xp3Var.b = gl.M(5.0f);
                            spannableStringBuilder.setSpan(xp3Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) sc6.M0(2131744136, str));
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length, spannableStringBuilder.length(), 33);
                            r62.l(spannableStringBuilder, false);
                            r62.setTranslationY(z3 ? gl.M(-1.0f) : 0.0f);
                            ff0Var.setTranslationY(0.0f);
                            if (z4) {
                                ff0Var.setTranslationY(gl.M(f2));
                                ff0Var.animate().translationY(0.0f);
                                r62.setAlpha(0.0f);
                                r62.animate().alpha(1.0f);
                            }
                        }
                    }
                    if (!z2 && storyItem != null && (storyFwdHeader = storyItem.fwd_from) != null && storyFwdHeader.modified) {
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        spannableStringBuilder.append((CharSequence) ".");
                        xp3 xp3Var2 = new xp3();
                        xp3Var2.c = 2.33333f;
                        xp3Var2.b = gl.M(5.0f);
                        spannableStringBuilder.setSpan(xp3Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        int length2 = spannableStringBuilder.length();
                        spannableStringBuilder.append((CharSequence) "edited");
                        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length2, spannableStringBuilder.length(), 33);
                    }
                    r62.l(spannableStringBuilder, false);
                    r62.setTranslationY(z3 ? gl.M(-1.0f) : 0.0f);
                    ff0Var.setTranslationY(0.0f);
                    if (z4) {
                    }
                } else {
                    r62.setVisibility(8);
                    ff0Var.setTranslationY(gl.M(9.0f));
                }
                ff0Var.setRightPadding(gl.M(z5 ? 30.0f : 0.0f));
                ff0Var.setTranslationX((z5 || !sc6.a0) ? 0.0f : gl.M(30.0f));
                ((ViewGroup.MarginLayoutParams) r62.getLayoutParams()).rightMargin = gl.M((z5 || sc6.a0) ? 12.0f : 36.0f);
                if (z5 && sc6.a0) {
                    f = gl.M(30.0f);
                }
                r62.setTranslationX(f);
            }
        } else {
            str = null;
            j2 = 0;
            this.n = -1;
            if (de0Var22 != null) {
                de0Var22.setImageDrawable(null);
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
        ff0Var.setRightPadding(gl.M(z5 ? 30.0f : 0.0f));
        ff0Var.setTranslationX((z5 || !sc6.a0) ? 0.0f : gl.M(30.0f));
        ((ViewGroup.MarginLayoutParams) r622.getLayoutParams()).rightMargin = gl.M((z5 || sc6.a0) ? 12.0f : 36.0f);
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
            boolean z2 = sc6.a0;
            kqb kqbVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, pqb.U0("paintDivider", kqbVar));
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, pqb.U0("paintDivider", kqbVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.G;
    }

    public kqb getResourcesProvider() {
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
        long B1 = y57.B1(messagePeerReaction.peer_id);
        int i = this.b;
        if (B1 > 0) {
            user = ce7.s1(i).X1(Long.valueOf(B1));
            M0 = null;
        } else {
            M0 = ce7.s1(i).M0(Long.valueOf(-B1));
            user = null;
        }
        c(user, M0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override // hqb
    public final void updateColors() {
        q4b q4bVar = this.w;
        if (q4bVar != null) {
            try {
                tl tlVar = q4bVar.a;
                if (!(tlVar != null) || tlVar.G == null) {
                    return;
                }
                tlVar.k(Integer.valueOf(pqb.v0(this.y ? pqb.G6 : pqb.z9, this.x)));
                ff0 ff0Var = this.d;
                if (ff0Var != null) {
                    ff0Var.invalidate();
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
