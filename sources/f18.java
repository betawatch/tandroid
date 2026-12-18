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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class f18 extends y61 {
    public final RadialProgress2 g0;
    public TextPaint h0;
    public StaticLayout i0;
    public float j0;
    public StaticLayout k0;
    public Drawable l0;
    private Path m0;

    public f18(mf2 mf2Var, int i, f6c f6cVar) {
        super(mf2Var, i, f6cVar);
        this.g0 = new RadialProgress2(mf2Var, null);
    }

    @Override // y61
    public final boolean A() {
        return X(37);
    }

    @Override // y61
    public final boolean B() {
        return Y();
    }

    @Override // y61
    public final boolean E(float f, float f2) {
        if (this.g0.i.q == 4) {
            return (X(21) || X(22)) && this.s.contains(f, f2);
        }
        return false;
    }

    @Override // y61
    public final boolean F(ug7 ug7Var) {
        return true;
    }

    @Override // y61
    public final boolean G() {
        return X(22);
    }

    @Override // y61
    public final void I(ug7 ug7Var, en1 en1Var) {
        ij7 ij7Var;
        jk jkVar;
        if (en1Var != null) {
            int i = ug7Var.D;
            hb2 hb2Var = this.a;
            if (i == 37) {
                hb2Var.playSoundEffect(0);
                e S = LaunchActivity.S();
                if (S != null) {
                    new ns2(S, ((TLRPC.TL_messageActionChangeCommunity) ug7Var.k.action).community_id, null, null).show();
                    return;
                }
                return;
            }
            boolean Y = Y();
            int i2 = this.c;
            if (!Y || !((TLRPC.TL_messageActionSuggestedPostApproval) ug7Var.k.action).balance_too_low) {
                if (ep7.s1(i2).s4.get(ug7Var.k.local_id) == null) {
                    if (this.O) {
                        en1Var.q(hb2Var);
                        return;
                    } else {
                        en1Var.w0(hb2Var);
                        return;
                    }
                }
                return;
            }
            hb2Var.playSoundEffect(0);
            TLRPC.Message message = this.i.k;
            if (message != null) {
                TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                if (suggestedPost != null) {
                    ij7Var = ij7.b(suggestedPost);
                } else {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                        ij7Var = new ij7(jk.m(((TLRPC.TL_messageActionSuggestedPostApproval) messageAction).price), r1.schedule_date);
                    }
                }
                jkVar = ij7Var.a;
                if (jkVar == null && jkVar.a == kk.a) {
                    new ugb(hb2Var.getContext(), this.d, ij7Var.a.a(), 13, lw4.h(i2, ug7.B0(this.i.k)), null, ug7.B0(this.i.k)).show();
                    return;
                }
            }
            ij7Var = null;
            jkVar = ij7Var.a;
            if (jkVar == null) {
            }
        }
    }

    @Override // y61
    public final boolean L() {
        return !Y();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bc  */
    @Override // y61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(ug7 ug7Var, boolean z) {
        TLRPC.PhotoSize photoSize;
        RadialProgress2 radialProgress2;
        boolean z2;
        float f;
        TLRPC.WallPaper wallPaper;
        TLRPC.MessageAction messageAction;
        ug7 ug7Var2 = ug7Var;
        hb2 hb2Var = this.a;
        ld0 ld0Var = hb2Var.K0;
        if (ug7Var2.D != 22) {
            this.l0 = null;
        }
        boolean D4 = ug7Var2.D4();
        int i = this.c;
        ImageReceiver imageReceiver = this.e;
        if (D4) {
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(ug7Var2.k.media.user_id));
            ld0Var.q(X1);
            TL_stories.StoryItem storyItem = ug7Var2.k.media.storyItem;
            if (storyItem == null || !storyItem.noforwards) {
                mob.x(imageReceiver, storyItem);
            } else {
                this.e.U(X1, ld0Var, null, true, 0, true);
            }
            imageReceiver.p0((int) (this.o / 2.0f));
            return;
        }
        int i2 = ug7Var2.D;
        RadialProgress2 radialProgress22 = this.g0;
        if (i2 != 22) {
            if (i2 != 21) {
                if (i2 != 37) {
                    imageReceiver.y0 = true;
                    imageReceiver.k1 = null;
                    imageReceiver.f0(null);
                    return;
                }
                TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(((TLRPC.TL_messageActionChangeCommunity) ug7Var2.k.action).community_id));
                imageReceiver.y0 = true;
                imageReceiver.k1 = null;
                imageReceiver.p0(cm.M(14.0f));
                imageReceiver.M(1);
                ld0Var.p(M0);
                imageReceiver.T(M0, new kg1(hb2Var.getContext(), cm.M(14.0f)), M0);
                return;
            }
            imageReceiver.p0((int) (this.o / 2.0f));
            imageReceiver.y0 = true;
            imageReceiver.k1 = null;
            TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = (TLRPC.TL_messageActionSuggestProfilePhoto) ug7Var2.k.action;
            TLRPC.VideoSize y = kj4.y(1000, tL_messageActionSuggestProfilePhoto.photo.video_sizes);
            ArrayList<TLRPC.VideoSize> arrayList = tL_messageActionSuggestProfilePhoto.photo.video_sizes;
            qy5 j = (arrayList == null || arrayList.isEmpty()) ? null : qy5.j(y, tL_messageActionSuggestProfilePhoto.photo);
            TLRPC.Photo photo = ug7Var2.k.action.photo;
            if (ug7Var2.I1 == null) {
                int size = ug7Var2.p0.size();
                for (int i3 = 0; i3 < size; i3++) {
                    photoSize = (TLRPC.PhotoSize) ug7Var2.p0.get(i3);
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                        break;
                    }
                }
            }
            photoSize = null;
            TLRPC.PhotoSize x = kj4.x(ug7Var2.p0, 1000, false, null, false);
            if (x != null) {
                ImageReceiver imageReceiver2 = this.e;
                if (y != null) {
                    z2 = false;
                    radialProgress2 = radialProgress22;
                    f = 1.0f;
                    imageReceiver2.X(j, "g", qy5.i(x, photo), "150_150", qy5.f(photoSize, ug7Var2.n0), "50_50_b", ug7Var2.I1, 0L, null, ug7Var, 0);
                    ug7Var2 = ug7Var;
                } else {
                    radialProgress2 = radialProgress22;
                    z2 = false;
                    f = 1.0f;
                    imageReceiver2.Y(qy5.i(x, photo), "150_150", qy5.f(photoSize, ug7Var2.n0), "50_50_b", ug7Var2.I1, 0L, null, ug7Var2, 0);
                }
            } else {
                radialProgress2 = radialProgress22;
                z2 = false;
                f = 1.0f;
            }
            imageReceiver.y0 = z2;
            fz5 fz5Var = (fz5) ep7.s1(i).s4.get(ug7Var2.k.local_id);
            if (fz5Var != null && fz5Var.a0 != f) {
                boolean z3 = !z;
                radialProgress2.setIcon(3, z3, z3);
                return;
            } else {
                RadialProgress2 radialProgress23 = radialProgress2;
                boolean z4 = !z;
                radialProgress23.n(z4, f);
                radialProgress23.setIcon(4, z4, z4);
                return;
            }
        }
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = ug7Var2.L1;
        if (tL_channelAdminLogEvent != null) {
            TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
            if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeWallpaper) {
                wallPaper = ((TLRPC.TL_channelAdminLogEventActionChangeWallpaper) channelAdminLogEventAction).new_value;
                if (TextUtils.isEmpty(ki2.h(wallPaper))) {
                    f6c f6cVar = this.d;
                    boolean a = f6cVar != null ? f6cVar.a() : j6c.I.o();
                    imageReceiver.f();
                    String h = ki2.h(wallPaper);
                    int i4 = f29.F0;
                    a54 g = ki2.e(i).g(r7c.d(h));
                    Drawable p0 = g == null ? j6c.p0() : f29.f(i, g, a);
                    this.l0 = p0;
                    if (p0 != null) {
                        p0.setCallback(hb2Var);
                    }
                } else if (wallPaper != null) {
                    String str = wallPaper.uploadingImage;
                    if (str != null) {
                        this.e.Y(qy5.g(str), "150_150_wallpaper" + wallPaper.id + eb2.e(wallPaper.settings), null, null, eb2.b(wallPaper), 0L, null, wallPaper, 1);
                        this.l0 = null;
                    } else {
                        TLObject tLObject = ug7Var2.n0;
                        this.e.Y(qy5.b(tLObject instanceof TLRPC.Document ? (TLRPC.Document) tLObject : wallPaper.document), "150_150_wallpaper" + wallPaper.id + eb2.e(wallPaper.settings), null, null, eb2.b(wallPaper), 0L, null, wallPaper, 1);
                        this.l0 = null;
                    }
                } else {
                    this.l0 = null;
                }
                imageReceiver.p0((int) (this.o / 2.0f));
                if (W(ug7Var) == 1.0f) {
                    boolean z5 = !z;
                    radialProgress22.setIcon(3, z5, z5);
                    return;
                } else {
                    boolean z6 = !z;
                    radialProgress22.n(z6, 1.0f);
                    radialProgress22.setIcon(4, z6, z6);
                    return;
                }
            }
        }
        TLRPC.Message message = ug7Var2.k;
        wallPaper = (message == null || (messageAction = message.action) == null) ? null : messageAction.wallpaper;
        if (TextUtils.isEmpty(ki2.h(wallPaper))) {
        }
        imageReceiver.p0((int) (this.o / 2.0f));
        if (W(ug7Var) == 1.0f) {
        }
    }

    @Override // y61
    public final boolean S() {
        return this.g0.i.q == 3;
    }

    @Override // y61
    public final void T(ug7 ug7Var) {
        if (ug7Var.D == 37) {
            this.o = cm.M(52.0f);
        }
    }

    @Override // y61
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
        x61 x61Var = this.H;
        AtomicReference atomicReference = x61Var.g;
        StaticLayout staticLayout = x61Var.d;
        ArrayList arrayList = x61Var.f;
        hb2 hb2Var = this.a;
        b7b.g(hb2Var, false, color, 0, atomicReference, 1, staticLayout, arrayList, canvas, false);
        x61 x61Var2 = this.H;
        cn.drawAnimatedEmojis(canvas, x61Var2.d, x61Var2.h, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, hb2Var.N(textPaint.getColor()));
        canvas.restore();
    }

    public final float W(ug7 ug7Var) {
        ep7 s1;
        String str;
        if (ug7Var == null) {
            return 1.0f;
        }
        try {
            if (ug7Var.D == 22 && (str = (s1 = ep7.s1(this.c)).O2) != null && TextUtils.equals(ug7Var.k.action.wallpaper.uploadingImage, str)) {
                return s1.P2.r;
            }
            return 1.0f;
        } catch (Exception e) {
            pj4.g(e, true);
            return 1.0f;
        }
    }

    public final boolean X(int i) {
        ug7 ug7Var = this.i;
        return ug7Var != null && ug7Var.D == i;
    }

    public final boolean Y() {
        TLRPC.Message message;
        ug7 ug7Var = this.i;
        return (ug7Var == null || (message = ug7Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) ? false : true;
    }

    @Override // y61
    public final int a(int i, CharSequence charSequence) {
        int a;
        ug7 ug7Var = this.i;
        return (charSequence == null || ug7Var == null || ug7Var.D != 22 || ug7.B0(ug7Var.k) < 0 || (a = pr5.a(charSequence, this.g)) >= i || ((float) a) <= ((float) i) / 5.0f) ? i : a;
    }

    @Override // y61
    public final void l(CharSequence charSequence) {
        CharSequence charSequence2;
        CharSequence charSequence3;
        boolean z;
        CharSequence a0;
        ArrayList<TLRPC.VideoSize> arrayList;
        TLRPC.Photo photo;
        ArrayList<TLRPC.VideoSize> arrayList2;
        ug7 ug7Var = this.i;
        boolean Y = Y();
        int i = this.c;
        CharSequence charSequence4 = null;
        if (Y) {
            TLRPC.Message message = ug7Var.k;
            if (((TLRPC.TL_messageActionSuggestedPostApproval) message.action).balance_too_low && !dg2.z(i, 24, ug7.B0(message))) {
                charSequence4 = on6.M0(2131744675, null);
            }
            n(null, null, charSequence instanceof Spannable ? gg2.j0(charSequence, (TextPaint) this.a.T("paintChatActionText3")) : charSequence, false, charSequence4, 11, null, this.n, false);
            return;
        }
        int i2 = ug7Var.D;
        if (i2 == 37) {
            TLRPC.Message message2 = ug7Var.k;
            TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message2.action;
            long n = gl3.n(message2.peer_id);
            boolean U = dg2.U(i, -n);
            boolean z2 = n > 0;
            String r = gl3.r(i, gl3.n(ug7Var.k.from_id));
            String r2 = gl3.r(i, -tL_messageActionChangeCommunity.community_id);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) ws2.a(ug7Var, r2, r, U, z2));
            n(null, null, spannableStringBuilder, false, on6.M0(2131749313, null), 11, null, this.n, true);
            return;
        }
        if (i2 == 21) {
            TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = (TLRPC.TL_messageActionSuggestProfilePhoto) ug7Var.k.action;
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(ug7Var.T3() ? 0L : ug7.B0(ug7Var.k)));
            boolean z3 = tL_messageActionSuggestProfilePhoto.video || !((photo = tL_messageActionSuggestProfilePhoto.photo) == null || (arrayList2 = photo.video_sizes) == null || arrayList2.isEmpty());
            if (X1.id == ztc.h(i).n) {
                TLRPC.User X12 = ep7.s1(i).X1(Long.valueOf(ug7.B0(ug7Var.k)));
                a0 = z3 ? on6.a0(null, null, 2131754537, X12.first_name) : on6.a0(null, null, 2131754541, X12.first_name);
            } else {
                String str = X1.first_name;
                a0 = z3 ? on6.a0(null, null, 2131754535, str) : on6.a0(null, null, 2131754539, str);
            }
            n(null, null, a0, false, (tL_messageActionSuggestProfilePhoto.video || !((arrayList = tL_messageActionSuggestProfilePhoto.photo.video_sizes) == null || arrayList.isEmpty())) ? on6.M0(2131743058, null) : on6.M0(2131743066, null), 11, null, this.n, true);
            return;
        }
        if (i2 != 22) {
            if (ug7Var.D4()) {
                TLRPC.User X13 = ep7.s1(i).X1(Long.valueOf(ug7Var.k.media.user_id));
                n(null, null, X13.self ? cm.V2(on6.a0(null, null, 2131743959, ep7.s1(i).X1(Long.valueOf(ug7.B0(ug7Var.k))).first_name)) : cm.V2(on6.a0(null, null, 2131744135, X13.first_name)), false, on6.M0(2131744136, null), 11, null, this.n, true);
                return;
            }
            return;
        }
        TLRPC.User X14 = ep7.s1(i).X1(Long.valueOf(ug7Var.T3() ? 0L : ug7.B0(ug7Var.k)));
        if (ug7.B0(ug7Var.k) < 0) {
            charSequence2 = ug7Var.v;
        } else {
            if (!ug7Var.T3() && ug7Var.d5() && ug7Var.X2()) {
                CharSequence charSequence5 = ug7Var.v;
                charSequence4 = on6.M0(2131745892, null);
                charSequence3 = charSequence5;
                z = false;
                n(null, null, charSequence3, false, charSequence4, 11, null, this.n, z);
            }
            if (X14 == null || X14.id != ztc.h(i).n) {
                charSequence2 = ug7Var.v;
                charSequence4 = on6.M0(2131743057, null);
            } else {
                charSequence2 = ug7Var.v;
            }
        }
        charSequence3 = charSequence2;
        z = true;
        n(null, null, charSequence3, false, charSequence4, 11, null, this.n, z);
    }

    @Override // y61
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
    @Override // y61
    public final boolean p(Canvas canvas, ug7 ug7Var, float f, float f2) {
        float f3;
        boolean z;
        int i;
        RadialProgress2 radialProgress2 = this.g0;
        py6 py6Var = radialProgress2.j;
        py6 py6Var2 = radialProgress2.i;
        if (ug7Var.D != 22) {
            return false;
        }
        if ((radialProgress2.c ? py6Var.b() : py6Var2.b()) == 1.0f && py6Var2.q == 4) {
            if (this.H != null) {
                V(canvas, f, f2);
            }
            return true;
        }
        if (this.i0 == null) {
            TextPaint textPaint = new TextPaint();
            this.h0 = textPaint;
            textPaint.setTextSize(cm.M(13.0f));
            ?? spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131754551, null));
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
                rtc rtcVar = new rtc();
                rtcVar.r = true;
                z = true;
                rtcVar.a = this.a;
                rtcVar.n = false;
                spannableString.setSpan(rtcVar, 0, spannableString.length(), 33);
                spannableStringBuilder.replace(indexOf, i + indexOf, spannableString);
            } else {
                z = true;
            }
            TextPaint textPaint2 = this.h0;
            x61 x61Var = this.H;
            this.i0 = new StaticLayout(spannableStringBuilder, textPaint2, x61Var == null ? z : x61Var.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            f3 = 1.0f;
            z = true;
        }
        float W = W(ug7Var);
        StaticLayout staticLayout = this.k0;
        TextPaint textPaint3 = this.g;
        if (staticLayout == null || this.j0 != W) {
            this.j0 = W;
            String h = cyb.h(new StringBuilder(), (int) (W * 100.0f), "%");
            x61 x61Var2 = this.H;
            this.k0 = new StaticLayout(h, textPaint3, x61Var2 == null ? z : x61Var2.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        }
        this.h0.setColor(textPaint3.getColor());
        if (py6Var2.q != 4) {
            canvas.save();
            canvas.translate((this.n - this.i0.getWidth()) / 2.0f, 0.0f);
            this.i0.draw(canvas);
            canvas.restore();
            canvas.save();
            canvas.translate((this.n - this.k0.getWidth()) / 2.0f, cm.M(4.0f) + this.i0.getHeight());
            this.k0.draw(canvas);
            canvas.restore();
            return z;
        }
        float b = radialProgress2.c ? py6Var.b() : py6Var2.b();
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
        canvas.translate(0.0f, cm.M(4.0f) + this.i0.getHeight());
        canvas.scale(f6, f6, this.n / 2.0f, this.k0.getHeight() / 2.0f);
        canvas.translate((this.n - this.k0.getWidth()) / 2.0f, 0.0f);
        this.k0.draw(canvas);
        canvas.restore();
        textPaint3.setColor(color);
        textPaint3.linkColor = color;
        return z;
    }

    @Override // y61
    public final void q(Canvas canvas, ug7 ug7Var) {
        if (this.l0 == null) {
            if (!ug7Var.D4()) {
                super.q(canvas, ug7Var);
                return;
            }
            canvas.save();
            canvas.translate(-this.k, -this.l);
            job jobVar = this.a.L0;
            TLRPC.MessageMedia messageMedia = ug7Var.k.media;
            jobVar.d = messageMedia.storyItem;
            jobVar.c = messageMedia.id;
            mob.h(messageMedia.user_id, canvas, this.e, jobVar);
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

    @Override // y61
    public final void r(Canvas canvas, ug7 ug7Var) {
        if (ug7Var.D == 37) {
            rw3.a(canvas, j6c.P0, this.u + cm.M(26.0f), this.v + cm.M(26.0f), cm.M(52.0f));
        }
        float f = this.u;
        float f2 = this.v;
        float f3 = this.w + f;
        float f4 = this.x + f2;
        RadialProgress2 radialProgress2 = this.g0;
        radialProgress2.a.set(f, f2, f3, f4);
        int i = ug7Var.D;
        if (i == 21) {
            fz5 fz5Var = (fz5) ep7.s1(this.c).s4.get(ug7Var.k.local_id);
            if (fz5Var != null) {
                radialProgress2.n(true, fz5Var.a0);
                radialProgress2.setCircleRadius(((int) (this.w * 0.5f)) + 1);
                radialProgress2.G = cm.M(24.0f);
                radialProgress2.f(j6c.We, j6c.Xe, j6c.Ye, j6c.Ze);
                if (fz5Var.a0 == 1.0f) {
                    radialProgress2.setIcon(4, true, true);
                } else {
                    radialProgress2.setIcon(3, true, true);
                }
            }
            radialProgress2.draw(canvas);
            return;
        }
        if (i == 22) {
            float W = W(ug7Var);
            radialProgress2.n(true, W);
            radialProgress2.setCircleRadius(cm.M(26.0f));
            radialProgress2.G = cm.M(24.0f);
            radialProgress2.f(j6c.We, j6c.Xe, j6c.Ye, j6c.Ze);
            if (W == 1.0f) {
                radialProgress2.setIcon(4, true, true);
            } else {
                radialProgress2.setIcon(3, true, true);
            }
            radialProgress2.draw(canvas);
        }
    }

    @Override // y61
    public final int t(ug7 ug7Var) {
        if (Y()) {
            return 0;
        }
        return cm.M(ug7Var.D == 37 ? 52.0f : 78.0f);
    }

    @Override // y61
    public final int u() {
        return X(37) ? cm.M(14.0f) : super.u();
    }

    @Override // y61
    public final float v() {
        if (X(37)) {
            return cm.M(2.0f);
        }
        return 0.0f;
    }

    @Override // y61
    public final float w(ug7 ug7Var) {
        return (cm.R1() || !Y()) ? 1.0f : 1.2f;
    }
}
