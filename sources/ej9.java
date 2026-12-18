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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class ej9 extends FrameLayout implements c6c {
    public static final zh7 L;
    public static final zh7 M;
    public static final zh7 N;
    public static final zh7 O;
    public long H;
    public final ya2 I;
    public float J;
    public ValueAnimator K;
    public boolean a;
    public final int b;
    public final dj9 c;
    public final zg0 d;
    public final t3b e;
    public final xf0 f;
    public final xf0 h;
    public int n;
    public final ld0 r;
    public final View s;
    public final tjb w;
    public final f6c x;
    public final boolean y;

    static {
        int i = j6c.s6;
        L = new zh7(R.drawable.msg_mini_checks, i);
        zh7 zh7Var = new zh7(R.drawable.msg_reactions, i);
        zh7Var.g = 16;
        zh7Var.h = 16;
        zh7Var.i = 5.66f;
        M = zh7Var;
        int i2 = j6c.Qk;
        N = new zh7(R.drawable.mini_repost_story, i2);
        O = new zh7(R.drawable.mini_forward_story, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ej9(int i, int i2, f6c f6cVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        float f2;
        this.r = new ld0((f6c) null);
        this.J = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = f6cVar;
        this.I = new ya2(this, f6cVar);
        setLayoutParams(new on9(-1, cm.M(50.0f)));
        int i3 = i == 1 ? 48 : 34;
        dj9 dj9Var = new dj9(this, context, i);
        this.c = dj9Var;
        float f3 = i3;
        dj9Var.setRoundRadius(cm.M(f3));
        addView(dj9Var, zdf.i(f3, f3, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        zg0 zg0Var = new zg0(context, (byte) 4);
        this.d = zg0Var;
        v18.i(zg0Var);
        zg0Var.setTextSize(16);
        m7c.W(zg0Var, j6c.y8, f6cVar);
        zg0Var.setEllipsizeByGradient(true);
        zg0Var.setImportantForAccessibility(2);
        zg0Var.setRightPadding(cm.M(30.0f));
        zg0Var.setTranslationX(on6.a0 ? cm.M(30.0f) : 0.0f);
        zg0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f = 7.66f;
            f2 = 73.0f;
        } else {
            f = 5.33f;
            f2 = 55.0f;
        }
        float f4 = f2;
        addView(zg0Var, zdf.i(-1.0f, -2.0f, 55, f4, f, 12.0f, 0.0f));
        tjb tjbVar = new tjb(this);
        this.w = tjbVar;
        zg0Var.setDrawablePadding(cm.M(3.0f));
        zg0Var.i(tjbVar.a);
        t3b t3bVar = new t3b(context);
        this.e = t3bVar;
        t3bVar.setTextSize(13);
        m7c.W(t3bVar, j6c.s6, f6cVar);
        t3bVar.setEllipsizeByGradient(true);
        t3bVar.setImportantForAccessibility(2);
        t3bVar.setTranslationX(on6.a0 ? cm.M(30.0f) : 0.0f);
        addView(t3bVar, zdf.i(-1.0f, -2.0f, 55, f4, i == 1 ? 24.0f : 19.0f, 20.0f, 0.0f));
        if (z2) {
            xf0 xf0Var = new xf0(context);
            this.f = xf0Var;
            addView(xf0Var, zdf.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            xf0 xf0Var2 = new xf0(context);
            this.h = xf0Var2;
            addView(xf0Var2, zdf.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(j6c.K0(false));
            addView(view, zdf.c(-1.0f, -1));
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
        ofFloat.addUpdateListener(new v79(this, (byte) 7));
        this.K.addListener(new v7(this, f, (byte) 6));
        this.K.setInterpolator(i83.h);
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
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, ej9] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r1v47, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r21v0, types: [org.telegram.tgnet.TLRPC$Chat] */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.view.View, t3b] */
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
        ld0 ld0Var;
        TLRPC.User user2 = user == null ? chat : user;
        if (user2 == null) {
            return;
        }
        int i = this.y ? j6c.A6 : j6c.t9;
        f6c f6cVar = this.x;
        this.w.b(user, chat, j6c.u0(i, f6cVar), false);
        ld0 ld0Var2 = this.r;
        ld0Var2.o(user2);
        zg0 zg0Var = this.d;
        if (user == null) {
            this.H = -chat.id;
            zg0Var.k(chat.title);
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            if (chatPhoto != null) {
                ?? r1 = chatPhoto.strippedBitmap;
                ld0Var = r1;
            }
            int i2 = this.b;
            this.c.m(qy5.m(i2, 1, user2), "50_50", ld0Var2, user2);
            xf0 xf0Var = this.f;
            if (!z) {
            }
            xf0 xf0Var2 = this.h;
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
            zg0Var.setRightPadding(cm.M(z5 ? 30.0f : 0.0f));
            zg0Var.setTranslationX((z5 || !on6.a0) ? 0.0f : cm.M(30.0f));
            ((ViewGroup.MarginLayoutParams) r6.getLayoutParams()).rightMargin = cm.M((z5 || on6.a0) ? 12.0f : 36.0f);
            if (z5) {
            }
            r6.setTranslationX(f);
        }
        this.H = user.id;
        zg0Var.k(muc.r(user));
        TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
        if (userProfilePhoto != null) {
            ?? r12 = userProfilePhoto.strippedBitmap;
            ld0Var = r12;
        }
        int i22 = this.b;
        this.c.m(qy5.m(i22, 1, user2), "50_50", ld0Var2, user2);
        xf0 xf0Var3 = this.f;
        if (!z) {
            if (xf0Var3 != null) {
                xf0Var3.setAnimatedEmojiDrawable(null);
            }
            Drawable mutate = getContext().getDrawable(R.drawable.media_like_active).mutate();
            xf0Var3.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
            xf0Var3.setImageDrawable(mutate);
            a0 = on6.a0("AccDescrLike", null, 2131754846, new Object[0]);
            z5 = true;
        } else if (reaction != null) {
            vk9 d = vk9.d(reaction);
            if (d.f != null) {
                if (xf0Var3 != null) {
                    xf0Var3.setAnimatedEmojiDrawable(null);
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) l47.d0(i22).r.get(d.f);
                if (xf0Var3 != null) {
                    if (tL_availableReaction != null) {
                        xf0Var3.o(qy5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", av3.d(tL_availableReaction.static_icon.thumbs, j6c.U6, 1.0f, false), tL_availableReaction);
                        z6 = true;
                    } else {
                        xf0Var3.setImageDrawable(null);
                        z6 = false;
                    }
                    xf0Var3.setColorFilter(null);
                } else {
                    z6 = false;
                }
            } else {
                rm rmVar = new rm(0, i22, d.g);
                rmVar.setColorFilter(j6c.l0(f6cVar));
                if (xf0Var3 != null) {
                    xf0Var3.setAnimatedEmojiDrawable(rmVar);
                }
                z6 = true;
            }
            CharSequence text = zg0Var.getText();
            Object obj = d.f;
            if (obj == null) {
                obj = reaction;
            }
            z5 = z6;
            a0 = on6.a0("AccDescrReactedWith", null, 2131754786, text, obj);
        } else {
            if (xf0Var3 != null) {
                xf0Var3.setAnimatedEmojiDrawable(null);
                xf0Var3.setImageDrawable(null);
            }
            a0 = on6.a0("AccDescrPersonHasSeen", null, 2131754807, zg0Var.getText());
            z5 = false;
        }
        xf0 xf0Var22 = this.h;
        if (storyItem == null) {
            this.n = storyItem.id;
            if (xf0Var22 != null) {
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia != null) {
                    TLRPC.Photo photo = messageMedia.photo;
                    if (photo != null) {
                        str = null;
                        j2 = 0;
                        xf0Var22.j(qy5.i(kj4.x(photo.sizes, 35, false, null, true), storyItem.media.photo), "22_35", null, null, -1, storyItem);
                    } else {
                        str = null;
                        j2 = 0;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            xf0Var22.j(qy5.c(kj4.x(document.thumbs, 35, false, null, true), storyItem.media.document), "22_35", null, null, -1, storyItem);
                        }
                    }
                } else {
                    str = null;
                    j2 = 0;
                }
                xf0Var22.setRoundRadius(cm.M(3.33f));
            } else {
                str = null;
                j2 = 0;
            }
            if (j <= j2) {
                j3 = storyItem.date;
                if (j3 != j2) {
                    StringBuilder l = y40.l(a0, " ");
                    l.append(on6.O(j3));
                    a0 = l.toString();
                }
                setContentDescription(a0);
                f = 0.0f;
                ?? r62 = this.e;
                if (j3 != j2) {
                    r62.setVisibility(0);
                    zh7 zh7Var = storyItem != null ? z2 ? O : N : z3 ? L : M;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append(zh7Var.a(getContext(), f6cVar));
                    spannableStringBuilder.append((CharSequence) on6.O(j3));
                    if (z2 || storyItem == null) {
                        f2 = 9.0f;
                    } else {
                        f2 = 9.0f;
                        if (!TextUtils.isEmpty(storyItem.caption)) {
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            spannableStringBuilder.append((CharSequence) ".");
                            dv3 dv3Var = new dv3();
                            dv3Var.c = 2.33333f;
                            dv3Var.b = cm.M(5.0f);
                            spannableStringBuilder.setSpan(dv3Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) on6.M0(2131744011, str));
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length, spannableStringBuilder.length(), 33);
                            r62.l(spannableStringBuilder, false);
                            r62.setTranslationY(z3 ? cm.M(-1.0f) : 0.0f);
                            zg0Var.setTranslationY(0.0f);
                            if (z4) {
                                zg0Var.setTranslationY(cm.M(f2));
                                zg0Var.animate().translationY(0.0f);
                                r62.setAlpha(0.0f);
                                r62.animate().alpha(1.0f);
                            }
                        }
                    }
                    if (!z2 && storyItem != null && (storyFwdHeader = storyItem.fwd_from) != null && storyFwdHeader.modified) {
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        spannableStringBuilder.append((CharSequence) ".");
                        dv3 dv3Var2 = new dv3();
                        dv3Var2.c = 2.33333f;
                        dv3Var2.b = cm.M(5.0f);
                        spannableStringBuilder.setSpan(dv3Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        int length2 = spannableStringBuilder.length();
                        spannableStringBuilder.append((CharSequence) "edited");
                        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length2, spannableStringBuilder.length(), 33);
                    }
                    r62.l(spannableStringBuilder, false);
                    r62.setTranslationY(z3 ? cm.M(-1.0f) : 0.0f);
                    zg0Var.setTranslationY(0.0f);
                    if (z4) {
                    }
                } else {
                    r62.setVisibility(8);
                    zg0Var.setTranslationY(cm.M(9.0f));
                }
                zg0Var.setRightPadding(cm.M(z5 ? 30.0f : 0.0f));
                zg0Var.setTranslationX((z5 || !on6.a0) ? 0.0f : cm.M(30.0f));
                ((ViewGroup.MarginLayoutParams) r62.getLayoutParams()).rightMargin = cm.M((z5 || on6.a0) ? 12.0f : 36.0f);
                if (z5 && on6.a0) {
                    f = cm.M(30.0f);
                }
                r62.setTranslationX(f);
            }
        } else {
            str = null;
            j2 = 0;
            this.n = -1;
            if (xf0Var22 != null) {
                xf0Var22.setImageDrawable(null);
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
        zg0Var.setRightPadding(cm.M(z5 ? 30.0f : 0.0f));
        zg0Var.setTranslationX((z5 || !on6.a0) ? 0.0f : cm.M(30.0f));
        ((ViewGroup.MarginLayoutParams) r622.getLayoutParams()).rightMargin = cm.M((z5 || on6.a0) ? 12.0f : 36.0f);
        if (z5) {
            f = cm.M(30.0f);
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
            float M2 = cm.M(this.y ? 73.0f : 55.0f);
            boolean z2 = on6.a0;
            f6c f6cVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M2, getMeasuredHeight() - 1, j6c.T0(f6cVar));
            } else {
                canvas.drawLine(M2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, j6c.T0(f6cVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.J;
    }

    public f6c getResourcesProvider() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(!this.y ? 50 : 58), TLObject.FLAG_30));
    }

    public void setUserReaction(TLRPC.MessagePeerReaction messagePeerReaction) {
        TLRPC.Chat M0;
        TLRPC.User user;
        if (messagePeerReaction == null) {
            return;
        }
        long C1 = ug7.C1(messagePeerReaction.peer_id);
        int i = this.b;
        if (C1 > 0) {
            user = ep7.s1(i).X1(Long.valueOf(C1));
            M0 = null;
        } else {
            M0 = ep7.s1(i).M0(Long.valueOf(-C1));
            user = null;
        }
        c(user, M0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override // c6c
    public final void updateColors() {
        tjb tjbVar = this.w;
        if (tjbVar != null) {
            try {
                pm pmVar = tjbVar.a;
                if (!(pmVar != null) || pmVar.J == null) {
                    return;
                }
                pmVar.k(Integer.valueOf(j6c.u0(this.y ? j6c.A6 : j6c.t9, this.x)));
                zg0 zg0Var = this.d;
                if (zg0Var != null) {
                    zg0Var.invalidate();
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
