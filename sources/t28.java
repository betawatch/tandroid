// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class t28 extends y71 {
    public final RadialProgress2 g0;
    public TextPaint h0;
    public StaticLayout i0;
    public float j0;
    public StaticLayout k0;
    public Drawable l0;
    private Path m0;

    public t28(qg2 qg2Var, int i, h8c h8cVar) {
        super(qg2Var, i, h8cVar);
        this.g0 = new RadialProgress2(qg2Var, null);
    }

    @Override // y71
    public final boolean A() {
        return X(37);
    }

    @Override // y71
    public final boolean B() {
        return Y();
    }

    @Override // y71
    public final boolean E(float f, float f2) {
        if (this.g0.i.q == 4) {
            return (X(21) || X(22)) && this.s.contains(f, f2);
        }
        return false;
    }

    @Override // y71
    public final boolean F(fi7 fi7Var) {
        return true;
    }

    @Override // y71
    public final boolean G() {
        return X(22);
    }

    @Override // y71
    public final void I(fi7 fi7Var, co1 co1Var) {
        uk7 uk7Var;
        jl jlVar;
        if (co1Var != null) {
            int i = fi7Var.D;
            ic2 ic2Var = this.a;
            if (i == 37) {
                ic2Var.playSoundEffect(0);
                e T = LaunchActivity.T();
                if (T != null) {
                    new qt2(T, ((TLRPC.TL_messageActionChangeCommunity) fi7Var.k.action).community_id, null, null).show();
                    return;
                }
                return;
            }
            boolean Y = Y();
            int i2 = this.c;
            if (!Y || !((TLRPC.TL_messageActionSuggestedPostApproval) fi7Var.k.action).balance_too_low) {
                if (pq7.v1(i2).t4.get(fi7Var.k.local_id) == null) {
                    if (this.O) {
                        co1Var.r(ic2Var);
                        return;
                    } else {
                        co1Var.u0(ic2Var);
                        return;
                    }
                }
                return;
            }
            ic2Var.playSoundEffect(0);
            TLRPC.Message message = this.i.k;
            if (message != null) {
                TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                if (suggestedPost != null) {
                    uk7Var = uk7.b(suggestedPost);
                } else {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                        uk7Var = new uk7(jl.m(((TLRPC.TL_messageActionSuggestedPostApproval) messageAction).price), r1.schedule_date);
                    }
                }
                jlVar = uk7Var.a;
                if (jlVar == null && jlVar.a == kl.a) {
                    new sib(ic2Var.getContext(), this.d, uk7Var.a.a(), 13, px4.h(i2, fi7.E0(this.i.k)), null, fi7.E0(this.i.k)).show();
                    return;
                }
            }
            uk7Var = null;
            jlVar = uk7Var.a;
            if (jlVar == null) {
            }
        }
    }

    @Override // y71
    public final boolean L() {
        return !Y();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bc  */
    @Override // y71
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(fi7 fi7Var, boolean z) {
        TLRPC.PhotoSize photoSize;
        RadialProgress2 radialProgress2;
        boolean z2;
        float f;
        TLRPC.WallPaper wallPaper;
        TLRPC.MessageAction messageAction;
        fi7 fi7Var2 = fi7Var;
        ic2 ic2Var = this.a;
        le0 le0Var = ic2Var.K0;
        if (fi7Var2.D != 22) {
            this.l0 = null;
        }
        boolean K4 = fi7Var2.K4();
        int i = this.c;
        ImageReceiver imageReceiver = this.e;
        if (K4) {
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(fi7Var2.k.media.user_id));
            le0Var.q(a2);
            TL_stories.StoryItem storyItem = fi7Var2.k.media.storyItem;
            if (storyItem == null || !storyItem.noforwards) {
                kqb.x(imageReceiver, storyItem);
            } else {
                this.e.U(a2, le0Var, null, true, 0, true);
            }
            imageReceiver.p0((int) (this.o / 2.0f));
            return;
        }
        int i2 = fi7Var2.D;
        RadialProgress2 radialProgress22 = this.g0;
        if (i2 != 22) {
            if (i2 != 21) {
                if (i2 != 37) {
                    imageReceiver.y0 = true;
                    imageReceiver.k1 = null;
                    imageReceiver.f0(null);
                    return;
                }
                TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(((TLRPC.TL_messageActionChangeCommunity) fi7Var2.k.action).community_id));
                imageReceiver.y0 = true;
                imageReceiver.k1 = null;
                imageReceiver.p0(cn.M(14.0f));
                imageReceiver.M(1);
                le0Var.p(N0);
                imageReceiver.T(N0, new ih1(ic2Var.getContext(), cn.M(14.0f)), N0);
                return;
            }
            imageReceiver.p0((int) (this.o / 2.0f));
            imageReceiver.y0 = true;
            imageReceiver.k1 = null;
            TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = (TLRPC.TL_messageActionSuggestProfilePhoto) fi7Var2.k.action;
            TLRPC.VideoSize z3 = ok4.z(1000, tL_messageActionSuggestProfilePhoto.photo.video_sizes);
            ArrayList<TLRPC.VideoSize> arrayList = tL_messageActionSuggestProfilePhoto.photo.video_sizes;
            xz5 j = (arrayList == null || arrayList.isEmpty()) ? null : xz5.j(z3, tL_messageActionSuggestProfilePhoto.photo);
            TLRPC.Photo photo = fi7Var2.k.action.photo;
            if (fi7Var2.I1 == null) {
                int size = fi7Var2.p0.size();
                for (int i3 = 0; i3 < size; i3++) {
                    photoSize = (TLRPC.PhotoSize) fi7Var2.p0.get(i3);
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                        break;
                    }
                }
            }
            photoSize = null;
            TLRPC.PhotoSize y = ok4.y(fi7Var2.p0, 1000, false, null, false);
            if (y != null) {
                ImageReceiver imageReceiver2 = this.e;
                if (z3 != null) {
                    z2 = false;
                    radialProgress2 = radialProgress22;
                    f = 1.0f;
                    imageReceiver2.X(j, "g", xz5.i(y, photo), "150_150", xz5.f(photoSize, fi7Var2.n0), "50_50_b", fi7Var2.I1, 0L, null, fi7Var, 0);
                    fi7Var2 = fi7Var;
                } else {
                    radialProgress2 = radialProgress22;
                    z2 = false;
                    f = 1.0f;
                    imageReceiver2.Y(xz5.i(y, photo), "150_150", xz5.f(photoSize, fi7Var2.n0), "50_50_b", fi7Var2.I1, 0L, null, fi7Var2, 0);
                }
            } else {
                radialProgress2 = radialProgress22;
                z2 = false;
                f = 1.0f;
            }
            imageReceiver.y0 = z2;
            m06 m06Var = (m06) pq7.v1(i).t4.get(fi7Var2.k.local_id);
            if (m06Var != null && m06Var.a0 != f) {
                boolean z4 = !z;
                radialProgress2.setIcon(3, z4, z4);
                return;
            } else {
                RadialProgress2 radialProgress23 = radialProgress2;
                boolean z5 = !z;
                radialProgress23.n(z5, f);
                radialProgress23.setIcon(4, z5, z5);
                return;
            }
        }
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = fi7Var2.L1;
        if (tL_channelAdminLogEvent != null) {
            TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
            if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeWallpaper) {
                wallPaper = ((TLRPC.TL_channelAdminLogEventActionChangeWallpaper) channelAdminLogEventAction).new_value;
                if (TextUtils.isEmpty(oj2.h(wallPaper))) {
                    h8c h8cVar = this.d;
                    boolean a = h8cVar != null ? h8cVar.a() : l8c.I.o();
                    imageReceiver.f();
                    String h = oj2.h(wallPaper);
                    int i4 = s39.F0;
                    h64 g = oj2.e(i).g(s9c.d(h));
                    Drawable q0 = g == null ? l8c.q0() : s39.f(i, g, a);
                    this.l0 = q0;
                    if (q0 != null) {
                        q0.setCallback(ic2Var);
                    }
                } else if (wallPaper != null) {
                    String str = wallPaper.uploadingImage;
                    if (str != null) {
                        this.e.Y(xz5.g(str), "150_150_wallpaper" + wallPaper.id + fc2.e(wallPaper.settings), null, null, fc2.b(wallPaper), 0L, null, wallPaper, 1);
                        this.l0 = null;
                    } else {
                        TLObject tLObject = fi7Var2.n0;
                        this.e.Y(xz5.b(tLObject instanceof TLRPC.Document ? (TLRPC.Document) tLObject : wallPaper.document), "150_150_wallpaper" + wallPaper.id + fc2.e(wallPaper.settings), null, null, fc2.b(wallPaper), 0L, null, wallPaper, 1);
                        this.l0 = null;
                    }
                } else {
                    this.l0 = null;
                }
                imageReceiver.p0((int) (this.o / 2.0f));
                if (W(fi7Var) == 1.0f) {
                    boolean z6 = !z;
                    radialProgress22.setIcon(3, z6, z6);
                    return;
                } else {
                    boolean z7 = !z;
                    radialProgress22.n(z7, 1.0f);
                    radialProgress22.setIcon(4, z7, z7);
                    return;
                }
            }
        }
        TLRPC.Message message = fi7Var2.k;
        wallPaper = (message == null || (messageAction = message.action) == null) ? null : messageAction.wallpaper;
        if (TextUtils.isEmpty(oj2.h(wallPaper))) {
        }
        imageReceiver.p0((int) (this.o / 2.0f));
        if (W(fi7Var) == 1.0f) {
        }
    }

    @Override // y71
    public final boolean S() {
        return this.g0.i.q == 3;
    }

    @Override // y71
    public final void T(fi7 fi7Var) {
        if (fi7Var.D == 37) {
            this.o = cn.M(52.0f);
        }
    }

    @Override // y71
    public final boolean U(Drawable drawable) {
        return drawable == this.l0 || super.U(drawable);
    }

    public final void V(Canvas canvas, float f, float f2) {
        canvas.save();
        canvas.translate((this.n - this.H.d.getWidth()) / 2.0f, 0.0f);
        this.H.a = ((this.n - r1.d.getWidth()) / 2.0f) + f;
        this.H.b = f2;
        TextPaint textPaint = this.g;
        int color = textPaint.getColor();
        x71 x71Var = this.H;
        AtomicReference atomicReference = x71Var.g;
        StaticLayout staticLayout = x71Var.d;
        ArrayList arrayList = x71Var.f;
        ic2 ic2Var = this.a;
        y8b.g(ic2Var, false, color, 0, atomicReference, 1, staticLayout, arrayList, canvas, false);
        x71 x71Var2 = this.H;
        co.drawAnimatedEmojis(canvas, x71Var2.d, x71Var2.h, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, ic2Var.L(textPaint.getColor()));
        canvas.restore();
    }

    public final float W(fi7 fi7Var) {
        pq7 v1;
        String str;
        if (fi7Var == null) {
            return 1.0f;
        }
        try {
            if (fi7Var.D == 22 && (str = (v1 = pq7.v1(this.c)).O2) != null && TextUtils.equals(fi7Var.k.action.wallpaper.uploadingImage, str)) {
                return v1.P2.r;
            }
            return 1.0f;
        } catch (Exception e) {
            tk4.g(e, true);
            return 1.0f;
        }
    }

    public final boolean X(int i) {
        fi7 fi7Var = this.i;
        return fi7Var != null && fi7Var.D == i;
    }

    public final boolean Y() {
        TLRPC.Message message;
        fi7 fi7Var = this.i;
        return (fi7Var == null || (message = fi7Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) ? false : true;
    }

    @Override // y71
    public final int a(int i, CharSequence charSequence) {
        int a;
        fi7 fi7Var = this.i;
        return (charSequence == null || fi7Var == null || fi7Var.D != 22 || fi7.E0(fi7Var.k) < 0 || (a = ws5.a(charSequence, this.g)) >= i || ((float) a) <= ((float) i) / 5.0f) ? i : a;
    }

    @Override // y71
    public final void l(CharSequence charSequence) {
        CharSequence charSequence2;
        CharSequence charSequence3;
        boolean z;
        CharSequence a0;
        ArrayList<TLRPC.VideoSize> arrayList;
        TLRPC.Photo photo;
        ArrayList<TLRPC.VideoSize> arrayList2;
        fi7 fi7Var = this.i;
        boolean Y = Y();
        int i = this.c;
        CharSequence charSequence4 = null;
        if (Y) {
            TLRPC.Message message = fi7Var.k;
            if (((TLRPC.TL_messageActionSuggestedPostApproval) message.action).balance_too_low && !hh2.z(i, 24, fi7.E0(message))) {
                charSequence4 = xo6.M0(2131744601, null);
            }
            n(null, null, charSequence instanceof Spannable ? kh2.i0(charSequence, (TextPaint) this.a.Q("paintChatActionText3")) : charSequence, false, charSequence4, 11, null, this.n, false);
            return;
        }
        int i2 = fi7Var.D;
        if (i2 == 37) {
            TLRPC.Message message2 = fi7Var.k;
            TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message2.action;
            long n = km3.n(message2.peer_id);
            boolean U = hh2.U(i, -n);
            boolean z2 = n > 0;
            String r = km3.r(i, km3.n(fi7Var.k.from_id));
            String r2 = km3.r(i, -tL_messageActionChangeCommunity.community_id);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) zt2.a(fi7Var, r2, r, U, z2));
            n(null, null, spannableStringBuilder, false, xo6.M0(2131749267, null), 11, null, this.n, true);
            return;
        }
        if (i2 == 21) {
            TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = (TLRPC.TL_messageActionSuggestProfilePhoto) fi7Var.k.action;
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(fi7Var.a4() ? 0L : fi7.E0(fi7Var.k)));
            boolean z3 = tL_messageActionSuggestProfilePhoto.video || !((photo = tL_messageActionSuggestProfilePhoto.photo) == null || (arrayList2 = photo.video_sizes) == null || arrayList2.isEmpty());
            if (a2.id == hwc.h(i).n) {
                TLRPC.User a22 = pq7.v1(i).a2(Long.valueOf(fi7.E0(fi7Var.k)));
                a0 = z3 ? xo6.a0(null, null, 2131754537, a22.first_name) : xo6.a0(null, null, 2131754541, a22.first_name);
            } else {
                String str = a2.first_name;
                a0 = z3 ? xo6.a0(null, null, 2131754535, str) : xo6.a0(null, null, 2131754539, str);
            }
            n(null, null, a0, false, (tL_messageActionSuggestProfilePhoto.video || !((arrayList = tL_messageActionSuggestProfilePhoto.photo.video_sizes) == null || arrayList.isEmpty())) ? xo6.M0(2131742982, null) : xo6.M0(2131742990, null), 11, null, this.n, true);
            return;
        }
        if (i2 != 22) {
            if (fi7Var.K4()) {
                TLRPC.User a23 = pq7.v1(i).a2(Long.valueOf(fi7Var.k.media.user_id));
                n(null, null, a23.self ? cn.W2(xo6.a0(null, null, 2131743885, pq7.v1(i).a2(Long.valueOf(fi7.E0(fi7Var.k))).first_name)) : cn.W2(xo6.a0(null, null, 2131744061, a23.first_name)), false, xo6.M0(2131744062, null), 11, null, this.n, true);
                return;
            }
            return;
        }
        TLRPC.User a24 = pq7.v1(i).a2(Long.valueOf(fi7Var.a4() ? 0L : fi7.E0(fi7Var.k)));
        if (fi7.E0(fi7Var.k) < 0) {
            charSequence2 = fi7Var.v;
        } else {
            if (!fi7Var.a4() && fi7Var.k5() && fi7Var.e3()) {
                CharSequence charSequence5 = fi7Var.v;
                charSequence4 = xo6.M0(2131745847, null);
                charSequence3 = charSequence5;
                z = false;
                n(null, null, charSequence3, false, charSequence4, 11, null, this.n, z);
            }
            if (a24 == null || a24.id != hwc.h(i).n) {
                charSequence2 = fi7Var.v;
                charSequence4 = xo6.M0(2131742981, null);
            } else {
                charSequence2 = fi7Var.v;
            }
        }
        charSequence3 = charSequence2;
        z = true;
        n(null, null, charSequence3, false, charSequence4, 11, null, this.n, z);
    }

    @Override // y71
    public final boolean m() {
        return Y();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r15v1, types: [android.text.SpannableStringBuilder, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [int] */
    /* JADX WARN: Type inference failed for: r17v2 */
    @Override // y71
    public final boolean p(Canvas canvas, fi7 fi7Var, float f, float f2) {
        float f3;
        boolean z;
        int i;
        RadialProgress2 radialProgress2 = this.g0;
        a07 a07Var = radialProgress2.j;
        a07 a07Var2 = radialProgress2.i;
        if (fi7Var.D != 22) {
            return false;
        }
        if ((radialProgress2.c ? a07Var.b() : a07Var2.b()) == 1.0f && a07Var2.q == 4) {
            if (this.H != null) {
                V(canvas, f, f2);
            }
            return true;
        }
        if (this.i0 == null) {
            TextPaint textPaint = new TextPaint();
            this.h0 = textPaint;
            textPaint.setTextSize(cn.M(13.0f));
            ?? spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131754551, null));
            int indexOf = spannableStringBuilder.toString().indexOf("...");
            if (indexOf < 0) {
                indexOf = spannableStringBuilder.toString().indexOf("…");
                i = 1;
            } else {
                i = 3;
            }
            f3 = 1.0f;
            if (indexOf >= 0) {
                SpannableString spannableString = new SpannableString("…");
                zvc zvcVar = new zvc();
                zvcVar.r = true;
                z = true;
                zvcVar.a = this.a;
                zvcVar.n = false;
                spannableString.setSpan(zvcVar, 0, spannableString.length(), 33);
                spannableStringBuilder.replace(indexOf, i + indexOf, spannableString);
            } else {
                z = true;
            }
            TextPaint textPaint2 = this.h0;
            x71 x71Var = this.H;
            this.i0 = new StaticLayout(spannableStringBuilder, textPaint2, x71Var == null ? z : x71Var.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            f3 = 1.0f;
            z = true;
        }
        float W = W(fi7Var);
        StaticLayout staticLayout = this.k0;
        TextPaint textPaint3 = this.g;
        if (staticLayout == null || this.j0 != W) {
            this.j0 = W;
            String i2 = xyb.i(new StringBuilder(), (int) (W * 100.0f), "%");
            x71 x71Var2 = this.H;
            this.k0 = new StaticLayout(i2, textPaint3, x71Var2 == null ? z : x71Var2.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        }
        this.h0.setColor(textPaint3.getColor());
        if (a07Var2.q != 4) {
            canvas.save();
            canvas.translate((this.n - this.i0.getWidth()) / 2.0f, 0.0f);
            this.i0.draw(canvas);
            canvas.restore();
            canvas.save();
            canvas.translate((this.n - this.k0.getWidth()) / 2.0f, cn.M(4.0f) + this.i0.getHeight());
            this.k0.draw(canvas);
            canvas.restore();
            return z;
        }
        float b = radialProgress2.c ? a07Var.b() : a07Var2.b();
        int color = textPaint3.getColor();
        float f4 = f3 - b;
        this.h0.setAlpha((int) (Color.alpha(color) * f4));
        textPaint3.setAlpha((int) (Color.alpha(color) * b));
        textPaint3.linkColor = textPaint3.getColor();
        if (this.H != null) {
            float f5 = (b * 0.2f) + 0.8f;
            canvas.save();
            canvas.scale(f5, f5, this.n / 2.0f, this.H.d.getHeight() / 2.0f);
            V(canvas, f, f2);
            canvas.restore();
        }
        textPaint3.setAlpha((int) (Color.alpha(color) * f4));
        textPaint3.linkColor = textPaint3.getColor();
        float f6 = (f4 * 0.2f) + 0.8f;
        canvas.save();
        canvas.scale(f6, f6, this.n / 2.0f, this.i0.getHeight() / 2.0f);
        canvas.translate((this.n - this.i0.getWidth()) / 2.0f, 0.0f);
        this.i0.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(0.0f, cn.M(4.0f) + this.i0.getHeight());
        canvas.scale(f6, f6, this.n / 2.0f, this.k0.getHeight() / 2.0f);
        canvas.translate((this.n - this.k0.getWidth()) / 2.0f, 0.0f);
        this.k0.draw(canvas);
        canvas.restore();
        textPaint3.setColor(color);
        textPaint3.linkColor = color;
        return z;
    }

    @Override // y71
    public final void q(Canvas canvas, fi7 fi7Var) {
        if (this.l0 == null) {
            if (!fi7Var.K4()) {
                super.q(canvas, fi7Var);
                return;
            }
            canvas.save();
            canvas.translate(-this.k, -this.l);
            hqb hqbVar = this.a.L0;
            TLRPC.MessageMedia messageMedia = fi7Var.k.media;
            hqbVar.d = messageMedia.storyItem;
            hqbVar.c = messageMedia.id;
            kqb.h(messageMedia.user_id, canvas, this.e, hqbVar);
            canvas.restore();
            return;
        }
        canvas.save();
        canvas.translate(this.u, this.v);
        Path path = this.m0;
        if (path == null) {
            this.m0 = new Path();
        } else {
            path.rewind();
        }
        Path path2 = this.m0;
        float f = this.w / 2.0f;
        path2.addCircle(f, this.x / 2.0f, f, Path.Direction.CW);
        canvas.clipPath(this.m0);
        this.l0.setBounds(0, 0, (int) this.w, (int) this.x);
        this.l0.draw(canvas);
        canvas.restore();
    }

    @Override // y71
    public final void r(Canvas canvas, fi7 fi7Var) {
        if (fi7Var.D == 37) {
            yx3.a(canvas, l8c.P0, this.u + cn.M(26.0f), this.v + cn.M(26.0f), cn.M(52.0f));
        }
        float f = this.u;
        float f2 = this.v;
        float f3 = this.w + f;
        float f4 = this.x + f2;
        RadialProgress2 radialProgress2 = this.g0;
        radialProgress2.a.set(f, f2, f3, f4);
        int i = fi7Var.D;
        if (i == 21) {
            m06 m06Var = (m06) pq7.v1(this.c).t4.get(fi7Var.k.local_id);
            if (m06Var != null) {
                radialProgress2.n(true, m06Var.a0);
                radialProgress2.setCircleRadius(((int) (this.w * 0.5f)) + 1);
                radialProgress2.G = cn.M(24.0f);
                radialProgress2.f(l8c.We, l8c.Xe, l8c.Ye, l8c.Ze);
                if (m06Var.a0 == 1.0f) {
                    radialProgress2.setIcon(4, true, true);
                } else {
                    radialProgress2.setIcon(3, true, true);
                }
            }
            radialProgress2.draw(canvas);
            return;
        }
        if (i == 22) {
            float W = W(fi7Var);
            radialProgress2.n(true, W);
            radialProgress2.setCircleRadius(cn.M(26.0f));
            radialProgress2.G = cn.M(24.0f);
            radialProgress2.f(l8c.We, l8c.Xe, l8c.Ye, l8c.Ze);
            if (W == 1.0f) {
                radialProgress2.setIcon(4, true, true);
            } else {
                radialProgress2.setIcon(3, true, true);
            }
            radialProgress2.draw(canvas);
        }
    }

    @Override // y71
    public final int t(fi7 fi7Var) {
        if (Y()) {
            return 0;
        }
        return cn.M(fi7Var.D == 37 ? 52.0f : 78.0f);
    }

    @Override // y71
    public final int u() {
        return X(37) ? cn.M(14.0f) : super.u();
    }

    @Override // y71
    public final float v() {
        if (X(37)) {
            return cn.M(2.0f);
        }
        return 0.0f;
    }

    @Override // y71
    public final float w(fi7 fi7Var) {
        return (cn.S1() || !Y()) ? 1.0f : 1.2f;
    }
}
