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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class kb9 extends FrameLayout implements fwb {
    public static final vb7 I;
    public static final vb7 J;
    public static final vb7 K;
    public static final vb7 L;
    public long E;
    public final x92 F;
    public float G;
    public ValueAnimator H;
    public boolean a;
    public final int b;
    public final jb9 c;
    public final ng0 d;
    public final qua e;
    public final lf0 f;
    public final lf0 h;
    public int n;
    public final zc0 r;
    public final View s;
    public final nab w;
    public final iwb x;
    public final boolean y;

    static {
        int i = nwb.y6;
        I = new vb7(R.drawable.msg_mini_checks, i);
        vb7 vb7Var = new vb7(R.drawable.msg_reactions, i);
        vb7Var.g = 16;
        vb7Var.h = 16;
        vb7Var.i = 5.66f;
        J = vb7Var;
        int i2 = nwb.Wk;
        K = new vb7(R.drawable.mini_repost_story, i2);
        L = new vb7(R.drawable.mini_forward_story, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public kb9(int i, int i2, iwb iwbVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        float f2;
        this.r = new zc0((iwb) null);
        this.G = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = iwbVar;
        this.F = new x92(this, iwbVar);
        setLayoutParams(new uf9(-1, bm.M(50.0f)));
        int i3 = i == 1 ? 48 : 34;
        jb9 jb9Var = new jb9(this, context, i);
        this.c = jb9Var;
        float f3 = i3;
        jb9Var.setRoundRadius(bm.M(f3));
        addView(jb9Var, k1f.i(f3, f3, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        ng0 ng0Var = new ng0(context, (byte) 4);
        this.d = ng0Var;
        dv7.i(ng0Var);
        ng0Var.setTextSize(16);
        lxb.W(ng0Var, nwb.E8, iwbVar);
        ng0Var.setEllipsizeByGradient(true);
        ng0Var.setImportantForAccessibility(2);
        ng0Var.setRightPadding(bm.M(30.0f));
        ng0Var.setTranslationX(kh6.a0 ? bm.M(30.0f) : 0.0f);
        ng0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f = 7.66f;
            f2 = 73.0f;
        } else {
            f = 5.33f;
            f2 = 55.0f;
        }
        float f4 = f2;
        addView(ng0Var, k1f.i(-1.0f, -2.0f, 55, f4, f, 12.0f, 0.0f));
        nab nabVar = new nab(this);
        this.w = nabVar;
        ng0Var.setDrawablePadding(bm.M(3.0f));
        ng0Var.i(nabVar.a);
        qua quaVar = new qua(context);
        this.e = quaVar;
        quaVar.setTextSize(13);
        lxb.W(quaVar, nwb.y6, iwbVar);
        quaVar.setEllipsizeByGradient(true);
        quaVar.setImportantForAccessibility(2);
        quaVar.setTranslationX(kh6.a0 ? bm.M(30.0f) : 0.0f);
        addView(quaVar, k1f.i(-1.0f, -2.0f, 55, f4, i == 1 ? 24.0f : 19.0f, 20.0f, 0.0f));
        if (z2) {
            lf0 lf0Var = new lf0(context);
            this.f = lf0Var;
            addView(lf0Var, k1f.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            lf0 lf0Var2 = new lf0(context);
            this.h = lf0Var2;
            addView(lf0Var2, k1f.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(nwb.M0(false));
            addView(view, k1f.c(-1.0f, -1));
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
        ofFloat.addUpdateListener(new f09(this, (byte) 7));
        this.H.addListener(new v7(this, f, (byte) 6));
        this.H.setInterpolator(t63.h);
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
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, kb9] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r1v47, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r21v0, types: [org.telegram.tgnet.TLRPC$Chat] */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.view.View, qua] */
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
        zc0 zc0Var;
        TLRPC.User user2 = user == null ? chat : user;
        if (user2 == null) {
            return;
        }
        int i = this.y ? nwb.G6 : nwb.z9;
        iwb iwbVar = this.x;
        this.w.b(user, chat, nwb.w0(i, iwbVar), false);
        zc0 zc0Var2 = this.r;
        zc0Var2.o(user2);
        ng0 ng0Var = this.d;
        if (user == null) {
            this.E = -chat.id;
            ng0Var.k(chat.title);
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            if (chatPhoto != null) {
                ?? r1 = chatPhoto.strippedBitmap;
                zc0Var = r1;
            }
            int i2 = this.b;
            this.c.n(ws5.m(i2, 1, user2), "50_50", zc0Var2, user2);
            lf0 lf0Var = this.f;
            if (!z) {
            }
            lf0 lf0Var2 = this.h;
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
            ng0Var.setRightPadding(bm.M(z5 ? 30.0f : 0.0f));
            ng0Var.setTranslationX((z5 || !kh6.a0) ? 0.0f : bm.M(30.0f));
            ((ViewGroup.MarginLayoutParams) r6.getLayoutParams()).rightMargin = bm.M((z5 || kh6.a0) ? 12.0f : 36.0f);
            if (z5) {
            }
            r6.setTranslationX(f);
        }
        this.E = user.id;
        ng0Var.k(bkc.r(user));
        TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
        if (userProfilePhoto != null) {
            ?? r12 = userProfilePhoto.strippedBitmap;
            zc0Var = r12;
        }
        int i22 = this.b;
        this.c.n(ws5.m(i22, 1, user2), "50_50", zc0Var2, user2);
        lf0 lf0Var3 = this.f;
        if (!z) {
            if (lf0Var3 != null) {
                lf0Var3.setAnimatedEmojiDrawable(null);
            }
            Drawable mutate = getContext().getDrawable(R.drawable.media_like_active).mutate();
            lf0Var3.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
            lf0Var3.setImageDrawable(mutate);
            a0 = kh6.a0("AccDescrLike", null, 2131754846, new Object[0]);
            z5 = true;
        } else if (reaction != null) {
            bd9 d = bd9.d(reaction);
            if (d.f != null) {
                if (lf0Var3 != null) {
                    lf0Var3.setAnimatedEmojiDrawable(null);
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) dy6.d0(i22).r.get(d.f);
                if (lf0Var3 != null) {
                    if (tL_availableReaction != null) {
                        lf0Var3.o(ws5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", vr3.d(tL_availableReaction.static_icon.thumbs, nwb.a7, 1.0f, false), tL_availableReaction);
                        z6 = true;
                    } else {
                        lf0Var3.setImageDrawable(null);
                        z6 = false;
                    }
                    lf0Var3.setColorFilter(null);
                } else {
                    z6 = false;
                }
            } else {
                qm qmVar = new qm(0, i22, d.g);
                qmVar.setColorFilter(nwb.n0(iwbVar));
                if (lf0Var3 != null) {
                    lf0Var3.setAnimatedEmojiDrawable(qmVar);
                }
                z6 = true;
            }
            CharSequence text = ng0Var.getText();
            Object obj = d.f;
            if (obj == null) {
                obj = reaction;
            }
            z5 = z6;
            a0 = kh6.a0("AccDescrReactedWith", null, 2131754786, text, obj);
        } else {
            if (lf0Var3 != null) {
                lf0Var3.setAnimatedEmojiDrawable(null);
                lf0Var3.setImageDrawable(null);
            }
            a0 = kh6.a0("AccDescrPersonHasSeen", null, 2131754807, ng0Var.getText());
            z5 = false;
        }
        lf0 lf0Var22 = this.h;
        if (storyItem == null) {
            this.n = storyItem.id;
            if (lf0Var22 != null) {
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia != null) {
                    TLRPC.Photo photo = messageMedia.photo;
                    if (photo != null) {
                        str = null;
                        j2 = 0;
                        lf0Var22.j(ws5.i(hf4.x(photo.sizes, 35, false, null, true), storyItem.media.photo), "22_35", null, null, -1, storyItem);
                    } else {
                        str = null;
                        j2 = 0;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            lf0Var22.j(ws5.c(hf4.x(document.thumbs, 35, false, null, true), storyItem.media.document), "22_35", null, null, -1, storyItem);
                        }
                    }
                } else {
                    str = null;
                    j2 = 0;
                }
                lf0Var22.setRoundRadius(bm.M(3.33f));
            } else {
                str = null;
                j2 = 0;
            }
            if (j <= j2) {
                j3 = storyItem.date;
                if (j3 != j2) {
                    StringBuilder l = k10.l(a0, " ");
                    l.append(kh6.O(j3));
                    a0 = l.toString();
                }
                setContentDescription(a0);
                f = 0.0f;
                ?? r62 = this.e;
                if (j3 != j2) {
                    r62.setVisibility(0);
                    vb7 vb7Var = storyItem != null ? z2 ? L : K : z3 ? I : J;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append(vb7Var.a(getContext(), iwbVar));
                    spannableStringBuilder.append((CharSequence) kh6.O(j3));
                    if (z2 || storyItem == null) {
                        f2 = 9.0f;
                    } else {
                        f2 = 9.0f;
                        if (!TextUtils.isEmpty(storyItem.caption)) {
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            spannableStringBuilder.append((CharSequence) ".");
                            yr3 yr3Var = new yr3();
                            yr3Var.c = 2.33333f;
                            yr3Var.b = bm.M(5.0f);
                            spannableStringBuilder.setSpan(yr3Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) kh6.M0(2131744077, str));
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length, spannableStringBuilder.length(), 33);
                            r62.l(spannableStringBuilder, false);
                            r62.setTranslationY(z3 ? bm.M(-1.0f) : 0.0f);
                            ng0Var.setTranslationY(0.0f);
                            if (z4) {
                                ng0Var.setTranslationY(bm.M(f2));
                                ng0Var.animate().translationY(0.0f);
                                r62.setAlpha(0.0f);
                                r62.animate().alpha(1.0f);
                            }
                        }
                    }
                    if (!z2 && storyItem != null && (storyFwdHeader = storyItem.fwd_from) != null && storyFwdHeader.modified) {
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        spannableStringBuilder.append((CharSequence) ".");
                        yr3 yr3Var2 = new yr3();
                        yr3Var2.c = 2.33333f;
                        yr3Var2.b = bm.M(5.0f);
                        spannableStringBuilder.setSpan(yr3Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        int length2 = spannableStringBuilder.length();
                        spannableStringBuilder.append((CharSequence) "edited");
                        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length2, spannableStringBuilder.length(), 33);
                    }
                    r62.l(spannableStringBuilder, false);
                    r62.setTranslationY(z3 ? bm.M(-1.0f) : 0.0f);
                    ng0Var.setTranslationY(0.0f);
                    if (z4) {
                    }
                } else {
                    r62.setVisibility(8);
                    ng0Var.setTranslationY(bm.M(9.0f));
                }
                ng0Var.setRightPadding(bm.M(z5 ? 30.0f : 0.0f));
                ng0Var.setTranslationX((z5 || !kh6.a0) ? 0.0f : bm.M(30.0f));
                ((ViewGroup.MarginLayoutParams) r62.getLayoutParams()).rightMargin = bm.M((z5 || kh6.a0) ? 12.0f : 36.0f);
                if (z5 && kh6.a0) {
                    f = bm.M(30.0f);
                }
                r62.setTranslationX(f);
            }
        } else {
            str = null;
            j2 = 0;
            this.n = -1;
            if (lf0Var22 != null) {
                lf0Var22.setImageDrawable(null);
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
        ng0Var.setRightPadding(bm.M(z5 ? 30.0f : 0.0f));
        ng0Var.setTranslationX((z5 || !kh6.a0) ? 0.0f : bm.M(30.0f));
        ((ViewGroup.MarginLayoutParams) r622.getLayoutParams()).rightMargin = bm.M((z5 || kh6.a0) ? 12.0f : 36.0f);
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
            boolean z2 = kh6.a0;
            iwb iwbVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, nwb.V0("paintDivider", iwbVar));
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, nwb.V0("paintDivider", iwbVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.G;
    }

    public iwb getResourcesProvider() {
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
        long C1 = pa7.C1(messagePeerReaction.peer_id);
        int i = this.b;
        if (C1 > 0) {
            user = xi7.s1(i).X1(Long.valueOf(C1));
            M0 = null;
        } else {
            M0 = xi7.s1(i).M0(Long.valueOf(-C1));
            user = null;
        }
        c(user, M0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override // fwb
    public final void updateColors() {
        nab nabVar = this.w;
        if (nabVar != null) {
            try {
                om omVar = nabVar.a;
                if (!(omVar != null) || omVar.G == null) {
                    return;
                }
                omVar.k(Integer.valueOf(nwb.w0(this.y ? nwb.G6 : nwb.z9, this.x)));
                ng0 ng0Var = this.d;
                if (ng0Var != null) {
                    ng0Var.invalidate();
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
