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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class n89 extends FrameLayout implements ptb {
    public static final z97 I;
    public static final z97 J;
    public static final z97 K;
    public static final z97 L;
    public long E;
    public final o92 F;
    public float G;
    public ValueAnimator H;
    public boolean a;
    public final int b;
    public final m89 c;
    public final cg0 d;
    public final ura e;
    public final af0 f;
    public final af0 h;
    public int n;
    public final oc0 r;
    public final View s;
    public final v7b w;
    public final stb x;
    public final boolean y;

    static {
        int i = xtb.y6;
        I = new z97(R.drawable.msg_mini_checks, i);
        z97 z97Var = new z97(R.drawable.msg_reactions, i);
        z97Var.g = 16;
        z97Var.h = 16;
        z97Var.i = 5.66f;
        J = z97Var;
        int i2 = xtb.Yk;
        K = new z97(R.drawable.mini_repost_story, i2);
        L = new z97(R.drawable.mini_forward_story, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n89(int i, int i2, stb stbVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        float f2;
        this.r = new oc0((stb) null);
        this.G = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = stbVar;
        this.F = new o92(this, stbVar);
        setLayoutParams(new bd9(-1, ol.M(50.0f)));
        int i3 = i == 1 ? 48 : 34;
        m89 m89Var = new m89(this, context, i);
        this.c = m89Var;
        float f3 = i3;
        m89Var.setRoundRadius(ol.M(f3));
        addView(m89Var, tye.i(f3, f3, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        cg0 cg0Var = new cg0(context, (byte) 4);
        this.d = cg0Var;
        es7.i(cg0Var);
        cg0Var.setTextSize(16);
        vub.W(cg0Var, xtb.E8, stbVar);
        cg0Var.setEllipsizeByGradient(true);
        cg0Var.setImportantForAccessibility(2);
        cg0Var.setRightPadding(ol.M(30.0f));
        cg0Var.setTranslationX(pf6.a0 ? ol.M(30.0f) : 0.0f);
        cg0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f = 7.66f;
            f2 = 73.0f;
        } else {
            f = 5.33f;
            f2 = 55.0f;
        }
        float f4 = f2;
        addView(cg0Var, tye.i(-1.0f, -2.0f, 55, f4, f, 12.0f, 0.0f));
        v7b v7bVar = new v7b(this);
        this.w = v7bVar;
        cg0Var.setDrawablePadding(ol.M(3.0f));
        cg0Var.i(v7bVar.a);
        ura uraVar = new ura(context);
        this.e = uraVar;
        uraVar.setTextSize(13);
        vub.W(uraVar, xtb.y6, stbVar);
        uraVar.setEllipsizeByGradient(true);
        uraVar.setImportantForAccessibility(2);
        uraVar.setTranslationX(pf6.a0 ? ol.M(30.0f) : 0.0f);
        addView(uraVar, tye.i(-1.0f, -2.0f, 55, f4, i == 1 ? 24.0f : 19.0f, 20.0f, 0.0f));
        if (z2) {
            af0 af0Var = new af0(context);
            this.f = af0Var;
            addView(af0Var, tye.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            af0 af0Var2 = new af0(context);
            this.h = af0Var2;
            addView(af0Var2, tye.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(xtb.L0(false));
            addView(view, tye.c(-1.0f, -1));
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
        ofFloat.addUpdateListener(new mt7(this, (byte) 29));
        this.H.addListener(new t7(this, f, (byte) 6));
        this.H.setInterpolator(j63.h);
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
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, n89] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r1v47, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r21v0, types: [org.telegram.tgnet.TLRPC$Chat] */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.view.View, ura] */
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
        oc0 oc0Var;
        TLRPC.User user2 = user == null ? chat : user;
        if (user2 == null) {
            return;
        }
        int i = this.y ? xtb.G6 : xtb.z9;
        stb stbVar = this.x;
        this.w.b(user, chat, xtb.v0(i, stbVar), false);
        oc0 oc0Var2 = this.r;
        oc0Var2.o(user2);
        cg0 cg0Var = this.d;
        if (user == null) {
            this.E = -chat.id;
            cg0Var.k(chat.title);
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            if (chatPhoto != null) {
                ?? r1 = chatPhoto.strippedBitmap;
                oc0Var = r1;
            }
            int i2 = this.b;
            this.c.n(dr5.m(i2, 1, user2), "50_50", oc0Var2, user2);
            af0 af0Var = this.f;
            if (!z) {
            }
            af0 af0Var2 = this.h;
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
            cg0Var.setRightPadding(ol.M(z5 ? 30.0f : 0.0f));
            cg0Var.setTranslationX((z5 || !pf6.a0) ? 0.0f : ol.M(30.0f));
            ((ViewGroup.MarginLayoutParams) r6.getLayoutParams()).rightMargin = ol.M((z5 || pf6.a0) ? 12.0f : 36.0f);
            if (z5) {
            }
            r6.setTranslationX(f);
        }
        this.E = user.id;
        cg0Var.k(mhc.r(user));
        TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
        if (userProfilePhoto != null) {
            ?? r12 = userProfilePhoto.strippedBitmap;
            oc0Var = r12;
        }
        int i22 = this.b;
        this.c.n(dr5.m(i22, 1, user2), "50_50", oc0Var2, user2);
        af0 af0Var3 = this.f;
        if (!z) {
            if (af0Var3 != null) {
                af0Var3.setAnimatedEmojiDrawable(null);
            }
            Drawable mutate = getContext().getDrawable(R.drawable.media_like_active).mutate();
            af0Var3.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
            af0Var3.setImageDrawable(mutate);
            a0 = pf6.a0("AccDescrLike", null, 2131754846, new Object[0]);
            z5 = true;
        } else if (reaction != null) {
            fa9 d = fa9.d(reaction);
            if (d.f != null) {
                if (af0Var3 != null) {
                    af0Var3.setAnimatedEmojiDrawable(null);
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) hw6.d0(i22).r.get(d.f);
                if (af0Var3 != null) {
                    if (tL_availableReaction != null) {
                        af0Var3.o(dr5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", mr3.d(tL_availableReaction.static_icon.thumbs, xtb.a7, 1.0f, false), tL_availableReaction);
                        z6 = true;
                    } else {
                        af0Var3.setImageDrawable(null);
                        z6 = false;
                    }
                    af0Var3.setColorFilter(null);
                } else {
                    z6 = false;
                }
            } else {
                dm dmVar = new dm(0, i22, d.g);
                dmVar.setColorFilter(xtb.n0(stbVar));
                if (af0Var3 != null) {
                    af0Var3.setAnimatedEmojiDrawable(dmVar);
                }
                z6 = true;
            }
            CharSequence text = cg0Var.getText();
            Object obj = d.f;
            if (obj == null) {
                obj = reaction;
            }
            z5 = z6;
            a0 = pf6.a0("AccDescrReactedWith", null, 2131754786, text, obj);
        } else {
            if (af0Var3 != null) {
                af0Var3.setAnimatedEmojiDrawable(null);
                af0Var3.setImageDrawable(null);
            }
            a0 = pf6.a0("AccDescrPersonHasSeen", null, 2131754807, cg0Var.getText());
            z5 = false;
        }
        af0 af0Var22 = this.h;
        if (storyItem == null) {
            this.n = storyItem.id;
            if (af0Var22 != null) {
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia != null) {
                    TLRPC.Photo photo = messageMedia.photo;
                    if (photo != null) {
                        str = null;
                        j2 = 0;
                        af0Var22.j(dr5.i(qe4.x(photo.sizes, 35, false, null, true), storyItem.media.photo), "22_35", null, null, -1, storyItem);
                    } else {
                        str = null;
                        j2 = 0;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            af0Var22.j(dr5.c(qe4.x(document.thumbs, 35, false, null, true), storyItem.media.document), "22_35", null, null, -1, storyItem);
                        }
                    }
                } else {
                    str = null;
                    j2 = 0;
                }
                af0Var22.setRoundRadius(ol.M(3.33f));
            } else {
                str = null;
                j2 = 0;
            }
            if (j <= j2) {
                j3 = storyItem.date;
                if (j3 != j2) {
                    StringBuilder l = z00.l(a0, " ");
                    l.append(pf6.O(j3));
                    a0 = l.toString();
                }
                setContentDescription(a0);
                f = 0.0f;
                ?? r62 = this.e;
                if (j3 != j2) {
                    r62.setVisibility(0);
                    z97 z97Var = storyItem != null ? z2 ? L : K : z3 ? I : J;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append(z97Var.a(getContext(), stbVar));
                    spannableStringBuilder.append((CharSequence) pf6.O(j3));
                    if (z2 || storyItem == null) {
                        f2 = 9.0f;
                    } else {
                        f2 = 9.0f;
                        if (!TextUtils.isEmpty(storyItem.caption)) {
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            spannableStringBuilder.append((CharSequence) ".");
                            or3 or3Var = new or3();
                            or3Var.c = 2.33333f;
                            or3Var.b = ol.M(5.0f);
                            spannableStringBuilder.setSpan(or3Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) pf6.M0(2131744130, str));
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length, spannableStringBuilder.length(), 33);
                            r62.l(spannableStringBuilder, false);
                            r62.setTranslationY(z3 ? ol.M(-1.0f) : 0.0f);
                            cg0Var.setTranslationY(0.0f);
                            if (z4) {
                                cg0Var.setTranslationY(ol.M(f2));
                                cg0Var.animate().translationY(0.0f);
                                r62.setAlpha(0.0f);
                                r62.animate().alpha(1.0f);
                            }
                        }
                    }
                    if (!z2 && storyItem != null && (storyFwdHeader = storyItem.fwd_from) != null && storyFwdHeader.modified) {
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        spannableStringBuilder.append((CharSequence) ".");
                        or3 or3Var2 = new or3();
                        or3Var2.c = 2.33333f;
                        or3Var2.b = ol.M(5.0f);
                        spannableStringBuilder.setSpan(or3Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        int length2 = spannableStringBuilder.length();
                        spannableStringBuilder.append((CharSequence) "edited");
                        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length2, spannableStringBuilder.length(), 33);
                    }
                    r62.l(spannableStringBuilder, false);
                    r62.setTranslationY(z3 ? ol.M(-1.0f) : 0.0f);
                    cg0Var.setTranslationY(0.0f);
                    if (z4) {
                    }
                } else {
                    r62.setVisibility(8);
                    cg0Var.setTranslationY(ol.M(9.0f));
                }
                cg0Var.setRightPadding(ol.M(z5 ? 30.0f : 0.0f));
                cg0Var.setTranslationX((z5 || !pf6.a0) ? 0.0f : ol.M(30.0f));
                ((ViewGroup.MarginLayoutParams) r62.getLayoutParams()).rightMargin = ol.M((z5 || pf6.a0) ? 12.0f : 36.0f);
                if (z5 && pf6.a0) {
                    f = ol.M(30.0f);
                }
                r62.setTranslationX(f);
            }
        } else {
            str = null;
            j2 = 0;
            this.n = -1;
            if (af0Var22 != null) {
                af0Var22.setImageDrawable(null);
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
        cg0Var.setRightPadding(ol.M(z5 ? 30.0f : 0.0f));
        cg0Var.setTranslationX((z5 || !pf6.a0) ? 0.0f : ol.M(30.0f));
        ((ViewGroup.MarginLayoutParams) r622.getLayoutParams()).rightMargin = ol.M((z5 || pf6.a0) ? 12.0f : 36.0f);
        if (z5) {
            f = ol.M(30.0f);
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
            float M = ol.M(this.y ? 73.0f : 55.0f);
            boolean z2 = pf6.a0;
            stb stbVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, xtb.U0("paintDivider", stbVar));
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, xtb.U0("paintDivider", stbVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.G;
    }

    public stb getResourcesProvider() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(!this.y ? 50 : 58), TLObject.FLAG_30));
    }

    public void setUserReaction(TLRPC.MessagePeerReaction messagePeerReaction) {
        TLRPC.Chat M0;
        TLRPC.User user;
        if (messagePeerReaction == null) {
            return;
        }
        long B1 = t87.B1(messagePeerReaction.peer_id);
        int i = this.b;
        if (B1 > 0) {
            user = zg7.s1(i).X1(Long.valueOf(B1));
            M0 = null;
        } else {
            M0 = zg7.s1(i).M0(Long.valueOf(-B1));
            user = null;
        }
        c(user, M0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override // ptb
    public final void updateColors() {
        v7b v7bVar = this.w;
        if (v7bVar != null) {
            try {
                bm bmVar = v7bVar.a;
                if (!(bmVar != null) || bmVar.G == null) {
                    return;
                }
                bmVar.k(Integer.valueOf(xtb.v0(this.y ? xtb.G6 : xtb.z9, this.x)));
                cg0 cg0Var = this.d;
                if (cg0Var != null) {
                    cg0Var.invalidate();
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
