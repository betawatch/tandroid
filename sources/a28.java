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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a28 extends r71 {
    public final RadialProgress2 g0;
    public TextPaint h0;
    public StaticLayout i0;
    public float j0;
    public StaticLayout k0;
    public Drawable l0;
    private Path m0;

    public a28(gg2 gg2Var, int i, bqd bqdVar) {
        super(gg2Var, i, bqdVar);
        this.g0 = new RadialProgress2(gg2Var, null);
    }

    @Override // r71
    public final boolean A() {
        return X(37);
    }

    @Override // r71
    public final boolean B() {
        return Y();
    }

    @Override // r71
    public final boolean E(float f, float f2) {
        if (this.g0.i.q == 4) {
            return (X(21) || X(22)) && this.s.contains(f, f2);
        }
        return false;
    }

    @Override // r71
    public final boolean F(hh7 hh7Var) {
        return true;
    }

    @Override // r71
    public final boolean G() {
        return X(22);
    }

    @Override // r71
    public final void I(hh7 hh7Var, vn1 vn1Var) {
        wj7 wj7Var;
        hl hlVar;
        if (vn1Var != null) {
            int i = hh7Var.D;
            zb2 zb2Var = this.a;
            if (i == 37) {
                zb2Var.playSoundEffect(0);
                e T = LaunchActivity.T();
                if (T != null) {
                    new ht2(T, ((TLRPC.TL_messageActionChangeCommunity) hh7Var.k.action).community_id, null, null).show();
                    return;
                }
                return;
            }
            boolean Y = Y();
            int i2 = this.c;
            if (!Y || !((TLRPC.TL_messageActionSuggestedPostApproval) hh7Var.k.action).balance_too_low) {
                if (wp7.w1(i2).t4.get(hh7Var.k.local_id) == null) {
                    if (this.O) {
                        vn1Var.p(zb2Var);
                        return;
                    } else {
                        vn1Var.g0(zb2Var);
                        return;
                    }
                }
                return;
            }
            zb2Var.playSoundEffect(0);
            TLRPC.Message message = this.i.k;
            if (message != null) {
                TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                if (suggestedPost != null) {
                    wj7Var = wj7.b(suggestedPost);
                } else {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                        wj7Var = new wj7(hl.m(((TLRPC.TL_messageActionSuggestedPostApproval) messageAction).price), r1.schedule_date);
                    }
                }
                hlVar = wj7Var.a;
                if (hlVar == null && hlVar.a == il.a) {
                    new mhb(zb2Var.getContext(), this.d, wj7Var.a.a(), 13, ix4.h(i2, hh7.E0(this.i.k)), null, hh7.E0(this.i.k)).show();
                    return;
                }
            }
            wj7Var = null;
            hlVar = wj7Var.a;
            if (hlVar == null) {
            }
        }
    }

    @Override // r71
    public final boolean L() {
        return !Y();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bc  */
    @Override // r71
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(hh7 hh7Var, boolean z) {
        TLRPC.PhotoSize photoSize;
        RadialProgress2 radialProgress2;
        boolean z2;
        float f;
        TLRPC.WallPaper wallPaper;
        TLRPC.MessageAction messageAction;
        hh7 hh7Var2 = hh7Var;
        zb2 zb2Var = this.a;
        je0 je0Var = zb2Var.K0;
        if (hh7Var2.D != 22) {
            this.l0 = null;
        }
        boolean K4 = hh7Var2.K4();
        int i = this.c;
        ImageReceiver imageReceiver = this.e;
        if (K4) {
            TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(hh7Var2.k.media.user_id));
            je0Var.q(b2);
            TL_stories.StoryItem storyItem = hh7Var2.k.media.storyItem;
            if (storyItem == null || !storyItem.noforwards) {
                epb.x(imageReceiver, storyItem);
            } else {
                this.e.U(b2, je0Var, null, true, 0, true);
            }
            imageReceiver.p0((int) (this.o / 2.0f));
            return;
        }
        int i2 = hh7Var2.D;
        RadialProgress2 radialProgress22 = this.g0;
        if (i2 != 22) {
            if (i2 != 21) {
                if (i2 != 37) {
                    imageReceiver.y0 = true;
                    imageReceiver.k1 = null;
                    imageReceiver.f0(null);
                    return;
                }
                TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(((TLRPC.TL_messageActionChangeCommunity) hh7Var2.k.action).community_id));
                imageReceiver.y0 = true;
                imageReceiver.k1 = null;
                imageReceiver.p0(an.M(14.0f));
                imageReceiver.M(1);
                je0Var.p(O0);
                imageReceiver.T(O0, new bh1(zb2Var.getContext(), an.M(14.0f)), O0);
                return;
            }
            imageReceiver.p0((int) (this.o / 2.0f));
            imageReceiver.y0 = true;
            imageReceiver.k1 = null;
            TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = (TLRPC.TL_messageActionSuggestProfilePhoto) hh7Var2.k.action;
            TLRPC.VideoSize z3 = gk4.z(1000, tL_messageActionSuggestProfilePhoto.photo.video_sizes);
            ArrayList<TLRPC.VideoSize> arrayList = tL_messageActionSuggestProfilePhoto.photo.video_sizes;
            mz5 j = (arrayList == null || arrayList.isEmpty()) ? null : mz5.j(z3, tL_messageActionSuggestProfilePhoto.photo);
            TLRPC.Photo photo = hh7Var2.k.action.photo;
            if (hh7Var2.I1 == null) {
                int size = hh7Var2.p0.size();
                for (int i3 = 0; i3 < size; i3++) {
                    photoSize = (TLRPC.PhotoSize) hh7Var2.p0.get(i3);
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                        break;
                    }
                }
            }
            photoSize = null;
            TLRPC.PhotoSize y = gk4.y(hh7Var2.p0, 1000, false, null, false);
            if (y != null) {
                ImageReceiver imageReceiver2 = this.e;
                if (z3 != null) {
                    z2 = false;
                    radialProgress2 = radialProgress22;
                    f = 1.0f;
                    imageReceiver2.X(j, "g", mz5.i(y, photo), "150_150", mz5.f(photoSize, hh7Var2.n0), "50_50_b", hh7Var2.I1, 0L, null, hh7Var, 0);
                    hh7Var2 = hh7Var;
                } else {
                    radialProgress2 = radialProgress22;
                    z2 = false;
                    f = 1.0f;
                    imageReceiver2.Y(mz5.i(y, photo), "150_150", mz5.f(photoSize, hh7Var2.n0), "50_50_b", hh7Var2.I1, 0L, null, hh7Var2, 0);
                }
            } else {
                radialProgress2 = radialProgress22;
                z2 = false;
                f = 1.0f;
            }
            imageReceiver.y0 = z2;
            c06 c06Var = (c06) wp7.w1(i).t4.get(hh7Var2.k.local_id);
            if (c06Var != null && c06Var.a0 != f) {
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
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = hh7Var2.L1;
        if (tL_channelAdminLogEvent != null) {
            TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
            if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeWallpaper) {
                wallPaper = ((TLRPC.TL_channelAdminLogEventActionChangeWallpaper) channelAdminLogEventAction).new_value;
                if (TextUtils.isEmpty(ej2.h(wallPaper))) {
                    bqd bqdVar = this.d;
                    boolean a = bqdVar != null ? bqdVar.a() : fqd.I.o();
                    imageReceiver.f();
                    String h = ej2.h(wallPaper);
                    int i4 = n29.F0;
                    a64 g = ej2.e(i).g(mrd.d(h));
                    Drawable q0 = g == null ? fqd.q0() : n29.f(i, g, a);
                    this.l0 = q0;
                    if (q0 != null) {
                        q0.setCallback(zb2Var);
                    }
                } else if (wallPaper != null) {
                    String str = wallPaper.uploadingImage;
                    if (str != null) {
                        this.e.Y(mz5.g(str), "150_150_wallpaper" + wallPaper.id + wb2.e(wallPaper.settings), null, null, wb2.b(wallPaper), 0L, null, wallPaper, 1);
                        this.l0 = null;
                    } else {
                        TLObject tLObject = hh7Var2.n0;
                        this.e.Y(mz5.b(tLObject instanceof TLRPC.Document ? (TLRPC.Document) tLObject : wallPaper.document), "150_150_wallpaper" + wallPaper.id + wb2.e(wallPaper.settings), null, null, wb2.b(wallPaper), 0L, null, wallPaper, 1);
                        this.l0 = null;
                    }
                } else {
                    this.l0 = null;
                }
                imageReceiver.p0((int) (this.o / 2.0f));
                if (W(hh7Var) == 1.0f) {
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
        TLRPC.Message message = hh7Var2.k;
        wallPaper = (message == null || (messageAction = message.action) == null) ? null : messageAction.wallpaper;
        if (TextUtils.isEmpty(ej2.h(wallPaper))) {
        }
        imageReceiver.p0((int) (this.o / 2.0f));
        if (W(hh7Var) == 1.0f) {
        }
    }

    @Override // r71
    public final boolean S() {
        return this.g0.i.q == 3;
    }

    @Override // r71
    public final void T(hh7 hh7Var) {
        if (hh7Var.D == 37) {
            this.o = an.M(52.0f);
        }
    }

    @Override // r71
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
        q71 q71Var = this.H;
        AtomicReference atomicReference = q71Var.g;
        StaticLayout staticLayout = q71Var.d;
        ArrayList arrayList = q71Var.f;
        zb2 zb2Var = this.a;
        s7b.g(zb2Var, false, color, 0, atomicReference, 1, staticLayout, arrayList, canvas, false);
        q71 q71Var2 = this.H;
        ao.drawAnimatedEmojis(canvas, q71Var2.d, q71Var2.h, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, zb2Var.J(textPaint.getColor()));
        canvas.restore();
    }

    public final float W(hh7 hh7Var) {
        wp7 w1;
        String str;
        if (hh7Var == null) {
            return 1.0f;
        }
        try {
            if (hh7Var.D == 22 && (str = (w1 = wp7.w1(this.c)).O2) != null && TextUtils.equals(hh7Var.k.action.wallpaper.uploadingImage, str)) {
                return w1.P2.r;
            }
            return 1.0f;
        } catch (Exception e) {
            lk4.g(e, true);
            return 1.0f;
        }
    }

    public final boolean X(int i) {
        hh7 hh7Var = this.i;
        return hh7Var != null && hh7Var.D == i;
    }

    public final boolean Y() {
        TLRPC.Message message;
        hh7 hh7Var = this.i;
        return (hh7Var == null || (message = hh7Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) ? false : true;
    }

    @Override // r71
    public final int a(int i, CharSequence charSequence) {
        int a;
        hh7 hh7Var = this.i;
        return (charSequence == null || hh7Var == null || hh7Var.D != 22 || hh7.E0(hh7Var.k) < 0 || (a = ls5.a(charSequence, this.g)) >= i || ((float) a) <= ((float) i) / 5.0f) ? i : a;
    }

    @Override // r71
    public final void l(CharSequence charSequence) {
        CharSequence charSequence2;
        CharSequence charSequence3;
        boolean z;
        CharSequence a0;
        ArrayList<TLRPC.VideoSize> arrayList;
        TLRPC.Photo photo;
        ArrayList<TLRPC.VideoSize> arrayList2;
        hh7 hh7Var = this.i;
        boolean Y = Y();
        int i = this.c;
        CharSequence charSequence4 = null;
        if (Y) {
            TLRPC.Message message = hh7Var.k;
            if (((TLRPC.TL_messageActionSuggestedPostApproval) message.action).balance_too_low && !xg2.z(i, 24, hh7.E0(message))) {
                charSequence4 = oo6.M0(2131744604, null);
            }
            n(null, null, charSequence instanceof Spannable ? ah2.j0(charSequence, (TextPaint) this.a.Q("paintChatActionText3")) : charSequence, false, charSequence4, 11, null, this.n, false);
            return;
        }
        int i2 = hh7Var.D;
        if (i2 == 37) {
            TLRPC.Message message2 = hh7Var.k;
            TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message2.action;
            long n = cm3.n(message2.peer_id);
            boolean U = xg2.U(i, -n);
            boolean z2 = n > 0;
            String r = cm3.r(i, cm3.n(hh7Var.k.from_id));
            String r2 = cm3.r(i, -tL_messageActionChangeCommunity.community_id);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) qt2.a(hh7Var, r2, r, U, z2));
            n(null, null, spannableStringBuilder, false, oo6.M0(2131749270, null), 11, null, this.n, true);
            return;
        }
        if (i2 == 21) {
            TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = (TLRPC.TL_messageActionSuggestProfilePhoto) hh7Var.k.action;
            TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(hh7Var.a4() ? 0L : hh7.E0(hh7Var.k)));
            boolean z3 = tL_messageActionSuggestProfilePhoto.video || !((photo = tL_messageActionSuggestProfilePhoto.photo) == null || (arrayList2 = photo.video_sizes) == null || arrayList2.isEmpty());
            if (b2.id == aee.h(i).n) {
                TLRPC.User b22 = wp7.w1(i).b2(Long.valueOf(hh7.E0(hh7Var.k)));
                a0 = z3 ? oo6.a0(null, null, 2131754537, b22.first_name) : oo6.a0(null, null, 2131754541, b22.first_name);
            } else {
                String str = b2.first_name;
                a0 = z3 ? oo6.a0(null, null, 2131754535, str) : oo6.a0(null, null, 2131754539, str);
            }
            n(null, null, a0, false, (tL_messageActionSuggestProfilePhoto.video || !((arrayList = tL_messageActionSuggestProfilePhoto.photo.video_sizes) == null || arrayList.isEmpty())) ? oo6.M0(2131742985, null) : oo6.M0(2131742993, null), 11, null, this.n, true);
            return;
        }
        if (i2 != 22) {
            if (hh7Var.K4()) {
                TLRPC.User b23 = wp7.w1(i).b2(Long.valueOf(hh7Var.k.media.user_id));
                n(null, null, b23.self ? an.X2(oo6.a0(null, null, 2131743888, wp7.w1(i).b2(Long.valueOf(hh7.E0(hh7Var.k))).first_name)) : an.X2(oo6.a0(null, null, 2131744064, b23.first_name)), false, oo6.M0(2131744065, null), 11, null, this.n, true);
                return;
            }
            return;
        }
        TLRPC.User b24 = wp7.w1(i).b2(Long.valueOf(hh7Var.a4() ? 0L : hh7.E0(hh7Var.k)));
        if (hh7.E0(hh7Var.k) < 0) {
            charSequence2 = hh7Var.v;
        } else {
            if (!hh7Var.a4() && hh7Var.k5() && hh7Var.e3()) {
                CharSequence charSequence5 = hh7Var.v;
                charSequence4 = oo6.M0(2131745850, null);
                charSequence3 = charSequence5;
                z = false;
                n(null, null, charSequence3, false, charSequence4, 11, null, this.n, z);
            }
            if (b24 == null || b24.id != aee.h(i).n) {
                charSequence2 = hh7Var.v;
                charSequence4 = oo6.M0(2131742984, null);
            } else {
                charSequence2 = hh7Var.v;
            }
        }
        charSequence3 = charSequence2;
        z = true;
        n(null, null, charSequence3, false, charSequence4, 11, null, this.n, z);
    }

    @Override // r71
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
    @Override // r71
    public final boolean p(Canvas canvas, hh7 hh7Var, float f, float f2) {
        float f3;
        boolean z;
        int i;
        RadialProgress2 radialProgress2 = this.g0;
        ez6 ez6Var = radialProgress2.j;
        ez6 ez6Var2 = radialProgress2.i;
        if (hh7Var.D != 22) {
            return false;
        }
        if ((radialProgress2.c ? ez6Var.b() : ez6Var2.b()) == 1.0f && ez6Var2.q == 4) {
            if (this.H != null) {
                V(canvas, f, f2);
            }
            return true;
        }
        if (this.i0 == null) {
            TextPaint textPaint = new TextPaint();
            this.h0 = textPaint;
            textPaint.setTextSize(an.M(13.0f));
            ?? spannableStringBuilder = new SpannableStringBuilder(oo6.M0(2131754551, null));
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
                sde sdeVar = new sde();
                sdeVar.r = true;
                z = true;
                sdeVar.a = this.a;
                sdeVar.n = false;
                spannableString.setSpan(sdeVar, 0, spannableString.length(), 33);
                spannableStringBuilder.replace(indexOf, i + indexOf, spannableString);
            } else {
                z = true;
            }
            TextPaint textPaint2 = this.h0;
            q71 q71Var = this.H;
            this.i0 = new StaticLayout(spannableStringBuilder, textPaint2, q71Var == null ? z : q71Var.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            f3 = 1.0f;
            z = true;
        }
        float W = W(hh7Var);
        StaticLayout staticLayout = this.k0;
        TextPaint textPaint3 = this.g;
        if (staticLayout == null || this.j0 != W) {
            this.j0 = W;
            String j = uwb.j(new StringBuilder(), (int) (W * 100.0f), "%");
            q71 q71Var2 = this.H;
            this.k0 = new StaticLayout(j, textPaint3, q71Var2 == null ? z : q71Var2.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        }
        this.h0.setColor(textPaint3.getColor());
        if (ez6Var2.q != 4) {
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
        float b = radialProgress2.c ? ez6Var.b() : ez6Var2.b();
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

    @Override // r71
    public final void q(Canvas canvas, hh7 hh7Var) {
        if (this.l0 == null) {
            if (!hh7Var.K4()) {
                super.q(canvas, hh7Var);
                return;
            }
            canvas.save();
            canvas.translate(-this.k, -this.l);
            bpb bpbVar = this.a.L0;
            TLRPC.MessageMedia messageMedia = hh7Var.k.media;
            bpbVar.d = messageMedia.storyItem;
            bpbVar.c = messageMedia.id;
            epb.h(messageMedia.user_id, canvas, this.e, bpbVar);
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

    @Override // r71
    public final void r(Canvas canvas, hh7 hh7Var) {
        if (hh7Var.D == 37) {
            rx3.a(canvas, fqd.P0, this.u + an.M(26.0f), this.v + an.M(26.0f), an.M(52.0f));
        }
        float f = this.u;
        float f2 = this.v;
        float f3 = this.w + f;
        float f4 = this.x + f2;
        RadialProgress2 radialProgress2 = this.g0;
        radialProgress2.a.set(f, f2, f3, f4);
        int i = hh7Var.D;
        if (i == 21) {
            c06 c06Var = (c06) wp7.w1(this.c).t4.get(hh7Var.k.local_id);
            if (c06Var != null) {
                radialProgress2.n(true, c06Var.a0);
                radialProgress2.setCircleRadius(((int) (this.w * 0.5f)) + 1);
                radialProgress2.G = an.M(24.0f);
                radialProgress2.f(fqd.We, fqd.Xe, fqd.Ye, fqd.Ze);
                if (c06Var.a0 == 1.0f) {
                    radialProgress2.setIcon(4, true, true);
                } else {
                    radialProgress2.setIcon(3, true, true);
                }
            }
            radialProgress2.draw(canvas);
            return;
        }
        if (i == 22) {
            float W = W(hh7Var);
            radialProgress2.n(true, W);
            radialProgress2.setCircleRadius(an.M(26.0f));
            radialProgress2.G = an.M(24.0f);
            radialProgress2.f(fqd.We, fqd.Xe, fqd.Ye, fqd.Ze);
            if (W == 1.0f) {
                radialProgress2.setIcon(4, true, true);
            } else {
                radialProgress2.setIcon(3, true, true);
            }
            radialProgress2.draw(canvas);
        }
    }

    @Override // r71
    public final int t(hh7 hh7Var) {
        if (Y()) {
            return 0;
        }
        return an.M(hh7Var.D == 37 ? 52.0f : 78.0f);
    }

    @Override // r71
    public final int u() {
        return X(37) ? an.M(14.0f) : super.u();
    }

    @Override // r71
    public final float v() {
        if (X(37)) {
            return an.M(2.0f);
        }
        return 0.0f;
    }

    @Override // r71
    public final float w(hh7 hh7Var) {
        return (an.S1() || !Y()) ? 1.0f : 1.2f;
    }
}
