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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class o28 extends s71 {
    public final RadialProgress2 g0;
    public TextPaint h0;
    public StaticLayout i0;
    public float j0;
    public StaticLayout k0;
    public Drawable l0;
    private Path m0;

    public o28(hg2 hg2Var, int i, krd krdVar) {
        super(hg2Var, i, krdVar);
        this.g0 = new RadialProgress2(hg2Var, null);
    }

    @Override // s71
    public final boolean A() {
        return X(37);
    }

    @Override // s71
    public final boolean B() {
        return Y();
    }

    @Override // s71
    public final boolean E(float f, float f2) {
        if (this.g0.i.q == 4) {
            return (X(21) || X(22)) && this.s.contains(f, f2);
        }
        return false;
    }

    @Override // s71
    public final boolean F(vh7 vh7Var) {
        return true;
    }

    @Override // s71
    public final boolean G() {
        return X(22);
    }

    @Override // s71
    public final void I(vh7 vh7Var, wn1 wn1Var) {
        kk7 kk7Var;
        hl hlVar;
        if (wn1Var != null) {
            int i = vh7Var.D;
            ac2 ac2Var = this.a;
            if (i == 37) {
                ac2Var.playSoundEffect(0);
                e T = LaunchActivity.T();
                if (T != null) {
                    new it2(T, ((TLRPC.TL_messageActionChangeCommunity) vh7Var.k.action).community_id, null, null).show();
                    return;
                }
                return;
            }
            boolean Y = Y();
            int i2 = this.c;
            if (!Y || !((TLRPC.TL_messageActionSuggestedPostApproval) vh7Var.k.action).balance_too_low) {
                if (kq7.w1(i2).t4.get(vh7Var.k.local_id) == null) {
                    if (this.O) {
                        wn1Var.p(ac2Var);
                        return;
                    } else {
                        wn1Var.h0(ac2Var);
                        return;
                    }
                }
                return;
            }
            ac2Var.playSoundEffect(0);
            TLRPC.Message message = this.i.k;
            if (message != null) {
                TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                if (suggestedPost != null) {
                    kk7Var = kk7.b(suggestedPost);
                } else {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                        kk7Var = new kk7(hl.m(((TLRPC.TL_messageActionSuggestedPostApproval) messageAction).price), r1.schedule_date);
                    }
                }
                hlVar = kk7Var.a;
                if (hlVar == null && hlVar.a == il.a) {
                    new lib(ac2Var.getContext(), this.d, kk7Var.a.a(), 13, jx4.h(i2, vh7.E0(this.i.k)), null, vh7.E0(this.i.k)).show();
                    return;
                }
            }
            kk7Var = null;
            hlVar = kk7Var.a;
            if (hlVar == null) {
            }
        }
    }

    @Override // s71
    public final boolean L() {
        return !Y();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bc  */
    @Override // s71
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(vh7 vh7Var, boolean z) {
        TLRPC.PhotoSize photoSize;
        RadialProgress2 radialProgress2;
        boolean z2;
        float f;
        TLRPC.WallPaper wallPaper;
        TLRPC.MessageAction messageAction;
        vh7 vh7Var2 = vh7Var;
        ac2 ac2Var = this.a;
        je0 je0Var = ac2Var.K0;
        if (vh7Var2.D != 22) {
            this.l0 = null;
        }
        boolean K4 = vh7Var2.K4();
        int i = this.c;
        ImageReceiver imageReceiver = this.e;
        if (K4) {
            TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(vh7Var2.k.media.user_id));
            je0Var.q(b2);
            TL_stories.StoryItem storyItem = vh7Var2.k.media.storyItem;
            if (storyItem == null || !storyItem.noforwards) {
                dqb.x(imageReceiver, storyItem);
            } else {
                this.e.U(b2, je0Var, null, true, 0, true);
            }
            imageReceiver.p0((int) (this.o / 2.0f));
            return;
        }
        int i2 = vh7Var2.D;
        RadialProgress2 radialProgress22 = this.g0;
        if (i2 != 22) {
            if (i2 != 21) {
                if (i2 != 37) {
                    imageReceiver.y0 = true;
                    imageReceiver.k1 = null;
                    imageReceiver.f0(null);
                    return;
                }
                TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(((TLRPC.TL_messageActionChangeCommunity) vh7Var2.k.action).community_id));
                imageReceiver.y0 = true;
                imageReceiver.k1 = null;
                imageReceiver.p0(an.M(14.0f));
                imageReceiver.M(1);
                je0Var.p(O0);
                imageReceiver.T(O0, new ch1(ac2Var.getContext(), an.M(14.0f)), O0);
                return;
            }
            imageReceiver.p0((int) (this.o / 2.0f));
            imageReceiver.y0 = true;
            imageReceiver.k1 = null;
            TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = (TLRPC.TL_messageActionSuggestProfilePhoto) vh7Var2.k.action;
            TLRPC.VideoSize z3 = hk4.z(1000, tL_messageActionSuggestProfilePhoto.photo.video_sizes);
            ArrayList<TLRPC.VideoSize> arrayList = tL_messageActionSuggestProfilePhoto.photo.video_sizes;
            oz5 j = (arrayList == null || arrayList.isEmpty()) ? null : oz5.j(z3, tL_messageActionSuggestProfilePhoto.photo);
            TLRPC.Photo photo = vh7Var2.k.action.photo;
            if (vh7Var2.I1 == null) {
                int size = vh7Var2.p0.size();
                for (int i3 = 0; i3 < size; i3++) {
                    photoSize = (TLRPC.PhotoSize) vh7Var2.p0.get(i3);
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                        break;
                    }
                }
            }
            photoSize = null;
            TLRPC.PhotoSize y = hk4.y(vh7Var2.p0, 1000, false, null, false);
            if (y != null) {
                ImageReceiver imageReceiver2 = this.e;
                if (z3 != null) {
                    z2 = false;
                    radialProgress2 = radialProgress22;
                    f = 1.0f;
                    imageReceiver2.X(j, "g", oz5.i(y, photo), "150_150", oz5.f(photoSize, vh7Var2.n0), "50_50_b", vh7Var2.I1, 0L, null, vh7Var, 0);
                    vh7Var2 = vh7Var;
                } else {
                    radialProgress2 = radialProgress22;
                    z2 = false;
                    f = 1.0f;
                    imageReceiver2.Y(oz5.i(y, photo), "150_150", oz5.f(photoSize, vh7Var2.n0), "50_50_b", vh7Var2.I1, 0L, null, vh7Var2, 0);
                }
            } else {
                radialProgress2 = radialProgress22;
                z2 = false;
                f = 1.0f;
            }
            imageReceiver.y0 = z2;
            e06 e06Var = (e06) kq7.w1(i).t4.get(vh7Var2.k.local_id);
            if (e06Var != null && e06Var.a0 != f) {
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
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = vh7Var2.L1;
        if (tL_channelAdminLogEvent != null) {
            TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
            if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeWallpaper) {
                wallPaper = ((TLRPC.TL_channelAdminLogEventActionChangeWallpaper) channelAdminLogEventAction).new_value;
                if (TextUtils.isEmpty(fj2.h(wallPaper))) {
                    krd krdVar = this.d;
                    boolean a = krdVar != null ? krdVar.a() : ord.I.o();
                    imageReceiver.f();
                    String h = fj2.h(wallPaper);
                    int i4 = n39.F0;
                    b64 g = fj2.e(i).g(vsd.d(h));
                    Drawable q0 = g == null ? ord.q0() : n39.f(i, g, a);
                    this.l0 = q0;
                    if (q0 != null) {
                        q0.setCallback(ac2Var);
                    }
                } else if (wallPaper != null) {
                    String str = wallPaper.uploadingImage;
                    if (str != null) {
                        this.e.Y(oz5.g(str), "150_150_wallpaper" + wallPaper.id + xb2.e(wallPaper.settings), null, null, xb2.b(wallPaper), 0L, null, wallPaper, 1);
                        this.l0 = null;
                    } else {
                        TLObject tLObject = vh7Var2.n0;
                        this.e.Y(oz5.b(tLObject instanceof TLRPC.Document ? (TLRPC.Document) tLObject : wallPaper.document), "150_150_wallpaper" + wallPaper.id + xb2.e(wallPaper.settings), null, null, xb2.b(wallPaper), 0L, null, wallPaper, 1);
                        this.l0 = null;
                    }
                } else {
                    this.l0 = null;
                }
                imageReceiver.p0((int) (this.o / 2.0f));
                if (W(vh7Var) == 1.0f) {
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
        TLRPC.Message message = vh7Var2.k;
        wallPaper = (message == null || (messageAction = message.action) == null) ? null : messageAction.wallpaper;
        if (TextUtils.isEmpty(fj2.h(wallPaper))) {
        }
        imageReceiver.p0((int) (this.o / 2.0f));
        if (W(vh7Var) == 1.0f) {
        }
    }

    @Override // s71
    public final boolean S() {
        return this.g0.i.q == 3;
    }

    @Override // s71
    public final void T(vh7 vh7Var) {
        if (vh7Var.D == 37) {
            this.o = an.M(52.0f);
        }
    }

    @Override // s71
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
        r71 r71Var = this.H;
        AtomicReference atomicReference = r71Var.g;
        StaticLayout staticLayout = r71Var.d;
        ArrayList arrayList = r71Var.f;
        ac2 ac2Var = this.a;
        r8b.g(ac2Var, false, color, 0, atomicReference, 1, staticLayout, arrayList, canvas, false);
        r71 r71Var2 = this.H;
        ao.drawAnimatedEmojis(canvas, r71Var2.d, r71Var2.h, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, ac2Var.J(textPaint.getColor()));
        canvas.restore();
    }

    public final float W(vh7 vh7Var) {
        kq7 w1;
        String str;
        if (vh7Var == null) {
            return 1.0f;
        }
        try {
            if (vh7Var.D == 22 && (str = (w1 = kq7.w1(this.c)).O2) != null && TextUtils.equals(vh7Var.k.action.wallpaper.uploadingImage, str)) {
                return w1.P2.r;
            }
            return 1.0f;
        } catch (Exception e) {
            mk4.g(e, true);
            return 1.0f;
        }
    }

    public final boolean X(int i) {
        vh7 vh7Var = this.i;
        return vh7Var != null && vh7Var.D == i;
    }

    public final boolean Y() {
        TLRPC.Message message;
        vh7 vh7Var = this.i;
        return (vh7Var == null || (message = vh7Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) ? false : true;
    }

    @Override // s71
    public final int a(int i, CharSequence charSequence) {
        int a;
        vh7 vh7Var = this.i;
        return (charSequence == null || vh7Var == null || vh7Var.D != 22 || vh7.E0(vh7Var.k) < 0 || (a = ns5.a(charSequence, this.g)) >= i || ((float) a) <= ((float) i) / 5.0f) ? i : a;
    }

    @Override // s71
    public final void l(CharSequence charSequence) {
        CharSequence charSequence2;
        CharSequence charSequence3;
        boolean z;
        CharSequence a0;
        ArrayList<TLRPC.VideoSize> arrayList;
        TLRPC.Photo photo;
        ArrayList<TLRPC.VideoSize> arrayList2;
        vh7 vh7Var = this.i;
        boolean Y = Y();
        int i = this.c;
        CharSequence charSequence4 = null;
        if (Y) {
            TLRPC.Message message = vh7Var.k;
            if (((TLRPC.TL_messageActionSuggestedPostApproval) message.action).balance_too_low && !yg2.z(i, 24, vh7.E0(message))) {
                charSequence4 = qo6.M0(2131744604, null);
            }
            n(null, null, charSequence instanceof Spannable ? bh2.j0(charSequence, (TextPaint) this.a.Q("paintChatActionText3")) : charSequence, false, charSequence4, 11, null, this.n, false);
            return;
        }
        int i2 = vh7Var.D;
        if (i2 == 37) {
            TLRPC.Message message2 = vh7Var.k;
            TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message2.action;
            long n = dm3.n(message2.peer_id);
            boolean U = yg2.U(i, -n);
            boolean z2 = n > 0;
            String r = dm3.r(i, dm3.n(vh7Var.k.from_id));
            String r2 = dm3.r(i, -tL_messageActionChangeCommunity.community_id);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) rt2.a(vh7Var, r2, r, U, z2));
            n(null, null, spannableStringBuilder, false, qo6.M0(2131749270, null), 11, null, this.n, true);
            return;
        }
        if (i2 == 21) {
            TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = (TLRPC.TL_messageActionSuggestProfilePhoto) vh7Var.k.action;
            TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(vh7Var.a4() ? 0L : vh7.E0(vh7Var.k)));
            boolean z3 = tL_messageActionSuggestProfilePhoto.video || !((photo = tL_messageActionSuggestProfilePhoto.photo) == null || (arrayList2 = photo.video_sizes) == null || arrayList2.isEmpty());
            if (b2.id == mfe.h(i).n) {
                TLRPC.User b22 = kq7.w1(i).b2(Long.valueOf(vh7.E0(vh7Var.k)));
                a0 = z3 ? qo6.a0(null, null, 2131754537, b22.first_name) : qo6.a0(null, null, 2131754541, b22.first_name);
            } else {
                String str = b2.first_name;
                a0 = z3 ? qo6.a0(null, null, 2131754535, str) : qo6.a0(null, null, 2131754539, str);
            }
            n(null, null, a0, false, (tL_messageActionSuggestProfilePhoto.video || !((arrayList = tL_messageActionSuggestProfilePhoto.photo.video_sizes) == null || arrayList.isEmpty())) ? qo6.M0(2131742985, null) : qo6.M0(2131742993, null), 11, null, this.n, true);
            return;
        }
        if (i2 != 22) {
            if (vh7Var.K4()) {
                TLRPC.User b23 = kq7.w1(i).b2(Long.valueOf(vh7Var.k.media.user_id));
                n(null, null, b23.self ? an.X2(qo6.a0(null, null, 2131743888, kq7.w1(i).b2(Long.valueOf(vh7.E0(vh7Var.k))).first_name)) : an.X2(qo6.a0(null, null, 2131744064, b23.first_name)), false, qo6.M0(2131744065, null), 11, null, this.n, true);
                return;
            }
            return;
        }
        TLRPC.User b24 = kq7.w1(i).b2(Long.valueOf(vh7Var.a4() ? 0L : vh7.E0(vh7Var.k)));
        if (vh7.E0(vh7Var.k) < 0) {
            charSequence2 = vh7Var.v;
        } else {
            if (!vh7Var.a4() && vh7Var.k5() && vh7Var.e3()) {
                CharSequence charSequence5 = vh7Var.v;
                charSequence4 = qo6.M0(2131745850, null);
                charSequence3 = charSequence5;
                z = false;
                n(null, null, charSequence3, false, charSequence4, 11, null, this.n, z);
            }
            if (b24 == null || b24.id != mfe.h(i).n) {
                charSequence2 = vh7Var.v;
                charSequence4 = qo6.M0(2131742984, null);
            } else {
                charSequence2 = vh7Var.v;
            }
        }
        charSequence3 = charSequence2;
        z = true;
        n(null, null, charSequence3, false, charSequence4, 11, null, this.n, z);
    }

    @Override // s71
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
    @Override // s71
    public final boolean p(Canvas canvas, vh7 vh7Var, float f, float f2) {
        float f3;
        boolean z;
        int i;
        RadialProgress2 radialProgress2 = this.g0;
        sz6 sz6Var = radialProgress2.j;
        sz6 sz6Var2 = radialProgress2.i;
        if (vh7Var.D != 22) {
            return false;
        }
        if ((radialProgress2.c ? sz6Var.b() : sz6Var2.b()) == 1.0f && sz6Var2.q == 4) {
            if (this.H != null) {
                V(canvas, f, f2);
            }
            return true;
        }
        if (this.i0 == null) {
            TextPaint textPaint = new TextPaint();
            this.h0 = textPaint;
            textPaint.setTextSize(an.M(13.0f));
            ?? spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131754551, null));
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
                efe efeVar = new efe();
                efeVar.r = true;
                z = true;
                efeVar.a = this.a;
                efeVar.n = false;
                spannableString.setSpan(efeVar, 0, spannableString.length(), 33);
                spannableStringBuilder.replace(indexOf, i + indexOf, spannableString);
            } else {
                z = true;
            }
            TextPaint textPaint2 = this.h0;
            r71 r71Var = this.H;
            this.i0 = new StaticLayout(spannableStringBuilder, textPaint2, r71Var == null ? z : r71Var.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            f3 = 1.0f;
            z = true;
        }
        float W = W(vh7Var);
        StaticLayout staticLayout = this.k0;
        TextPaint textPaint3 = this.g;
        if (staticLayout == null || this.j0 != W) {
            this.j0 = W;
            String j = ayb.j(new StringBuilder(), (int) (W * 100.0f), "%");
            r71 r71Var2 = this.H;
            this.k0 = new StaticLayout(j, textPaint3, r71Var2 == null ? z : r71Var2.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        }
        this.h0.setColor(textPaint3.getColor());
        if (sz6Var2.q != 4) {
            canvas.save();
            canvas.translate((this.n - this.i0.getWidth()) / 2.0f, 0.0f);
            this.i0.draw(canvas);
            canvas.restore();
            canvas.save();
            canvas.translate((this.n - this.k0.getWidth()) / 2.0f, an.M(4.0f) + this.i0.getHeight());
            this.k0.draw(canvas);
            canvas.restore();
            return z;
        }
        float b = radialProgress2.c ? sz6Var.b() : sz6Var2.b();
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
        canvas.translate(0.0f, an.M(4.0f) + this.i0.getHeight());
        canvas.scale(f6, f6, this.n / 2.0f, this.k0.getHeight() / 2.0f);
        canvas.translate((this.n - this.k0.getWidth()) / 2.0f, 0.0f);
        this.k0.draw(canvas);
        canvas.restore();
        textPaint3.setColor(color);
        textPaint3.linkColor = color;
        return z;
    }

    @Override // s71
    public final void q(Canvas canvas, vh7 vh7Var) {
        if (this.l0 == null) {
            if (!vh7Var.K4()) {
                super.q(canvas, vh7Var);
                return;
            }
            canvas.save();
            canvas.translate(-this.k, -this.l);
            aqb aqbVar = this.a.L0;
            TLRPC.MessageMedia messageMedia = vh7Var.k.media;
            aqbVar.d = messageMedia.storyItem;
            aqbVar.c = messageMedia.id;
            dqb.h(messageMedia.user_id, canvas, this.e, aqbVar);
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

    @Override // s71
    public final void r(Canvas canvas, vh7 vh7Var) {
        if (vh7Var.D == 37) {
            sx3.a(canvas, ord.P0, this.u + an.M(26.0f), this.v + an.M(26.0f), an.M(52.0f));
        }
        float f = this.u;
        float f2 = this.v;
        float f3 = this.w + f;
        float f4 = this.x + f2;
        RadialProgress2 radialProgress2 = this.g0;
        radialProgress2.a.set(f, f2, f3, f4);
        int i = vh7Var.D;
        if (i == 21) {
            e06 e06Var = (e06) kq7.w1(this.c).t4.get(vh7Var.k.local_id);
            if (e06Var != null) {
                radialProgress2.n(true, e06Var.a0);
                radialProgress2.setCircleRadius(((int) (this.w * 0.5f)) + 1);
                radialProgress2.G = an.M(24.0f);
                radialProgress2.f(ord.We, ord.Xe, ord.Ye, ord.Ze);
                if (e06Var.a0 == 1.0f) {
                    radialProgress2.setIcon(4, true, true);
                } else {
                    radialProgress2.setIcon(3, true, true);
                }
            }
            radialProgress2.draw(canvas);
            return;
        }
        if (i == 22) {
            float W = W(vh7Var);
            radialProgress2.n(true, W);
            radialProgress2.setCircleRadius(an.M(26.0f));
            radialProgress2.G = an.M(24.0f);
            radialProgress2.f(ord.We, ord.Xe, ord.Ye, ord.Ze);
            if (W == 1.0f) {
                radialProgress2.setIcon(4, true, true);
            } else {
                radialProgress2.setIcon(3, true, true);
            }
            radialProgress2.draw(canvas);
        }
    }

    @Override // s71
    public final int t(vh7 vh7Var) {
        if (Y()) {
            return 0;
        }
        return an.M(vh7Var.D == 37 ? 52.0f : 78.0f);
    }

    @Override // s71
    public final int u() {
        return X(37) ? an.M(14.0f) : super.u();
    }

    @Override // s71
    public final float v() {
        if (X(37)) {
            return an.M(2.0f);
        }
        return 0.0f;
    }

    @Override // s71
    public final float w(vh7 vh7Var) {
        return (an.S1() || !Y()) ? 1.0f : 1.2f;
    }
}
