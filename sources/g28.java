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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class g28 extends w71 {
    public final RadialProgress2 g0;
    public TextPaint h0;
    public StaticLayout i0;
    public float j0;
    public StaticLayout k0;
    public Drawable l0;
    private Path m0;

    public g28(og2 og2Var, int i, z6c z6cVar) {
        super(og2Var, i, z6cVar);
        this.g0 = new RadialProgress2(og2Var, null);
    }

    @Override // w71
    public final boolean A() {
        return X(37);
    }

    @Override // w71
    public final boolean B() {
        return Y();
    }

    @Override // w71
    public final boolean E(float f, float f2) {
        if (this.g0.i.q == 4) {
            return (X(21) || X(22)) && this.s.contains(f, f2);
        }
        return false;
    }

    @Override // w71
    public final boolean F(qh7 qh7Var) {
        return true;
    }

    @Override // w71
    public final boolean G() {
        return X(22);
    }

    @Override // w71
    public final void I(qh7 qh7Var, ao1 ao1Var) {
        fk7 fk7Var;
        jl jlVar;
        if (ao1Var != null) {
            int i = qh7Var.D;
            gc2 gc2Var = this.a;
            if (i == 37) {
                gc2Var.playSoundEffect(0);
                e T = LaunchActivity.T();
                if (T != null) {
                    new ot2(T, ((TLRPC.TL_messageActionChangeCommunity) qh7Var.k.action).community_id, null, null).show();
                    return;
                }
                return;
            }
            boolean Y = Y();
            int i2 = this.c;
            if (!Y || !((TLRPC.TL_messageActionSuggestedPostApproval) qh7Var.k.action).balance_too_low) {
                if (cq7.w1(i2).t4.get(qh7Var.k.local_id) == null) {
                    if (this.O) {
                        ao1Var.r(gc2Var);
                        return;
                    } else {
                        ao1Var.t0(gc2Var);
                        return;
                    }
                }
                return;
            }
            gc2Var.playSoundEffect(0);
            TLRPC.Message message = this.i.k;
            if (message != null) {
                TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                if (suggestedPost != null) {
                    fk7Var = fk7.b(suggestedPost);
                } else {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                        fk7Var = new fk7(jl.m(((TLRPC.TL_messageActionSuggestedPostApproval) messageAction).price), r1.schedule_date);
                    }
                }
                jlVar = fk7Var.a;
                if (jlVar == null && jlVar.a == kl.a) {
                    new thb(gc2Var.getContext(), this.d, fk7Var.a.a(), 13, nx4.h(i2, qh7.E0(this.i.k)), null, qh7.E0(this.i.k)).show();
                    return;
                }
            }
            fk7Var = null;
            jlVar = fk7Var.a;
            if (jlVar == null) {
            }
        }
    }

    @Override // w71
    public final boolean L() {
        return !Y();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bc  */
    @Override // w71
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(qh7 qh7Var, boolean z) {
        TLRPC.PhotoSize photoSize;
        RadialProgress2 radialProgress2;
        boolean z2;
        float f;
        TLRPC.WallPaper wallPaper;
        TLRPC.MessageAction messageAction;
        qh7 qh7Var2 = qh7Var;
        gc2 gc2Var = this.a;
        le0 le0Var = gc2Var.K0;
        if (qh7Var2.D != 22) {
            this.l0 = null;
        }
        boolean K4 = qh7Var2.K4();
        int i = this.c;
        ImageReceiver imageReceiver = this.e;
        if (K4) {
            TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(qh7Var2.k.media.user_id));
            le0Var.q(b2);
            TL_stories.StoryItem storyItem = qh7Var2.k.media.storyItem;
            if (storyItem == null || !storyItem.noforwards) {
                lpb.x(imageReceiver, storyItem);
            } else {
                this.e.U(b2, le0Var, null, true, 0, true);
            }
            imageReceiver.p0((int) (this.o / 2.0f));
            return;
        }
        int i2 = qh7Var2.D;
        RadialProgress2 radialProgress22 = this.g0;
        if (i2 != 22) {
            if (i2 != 21) {
                if (i2 != 37) {
                    imageReceiver.y0 = true;
                    imageReceiver.k1 = null;
                    imageReceiver.f0(null);
                    return;
                }
                TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(((TLRPC.TL_messageActionChangeCommunity) qh7Var2.k.action).community_id));
                imageReceiver.y0 = true;
                imageReceiver.k1 = null;
                imageReceiver.p0(cn.M(14.0f));
                imageReceiver.M(1);
                le0Var.p(O0);
                imageReceiver.T(O0, new gh1(gc2Var.getContext(), cn.M(14.0f)), O0);
                return;
            }
            imageReceiver.p0((int) (this.o / 2.0f));
            imageReceiver.y0 = true;
            imageReceiver.k1 = null;
            TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = (TLRPC.TL_messageActionSuggestProfilePhoto) qh7Var2.k.action;
            TLRPC.VideoSize z3 = mk4.z(1000, tL_messageActionSuggestProfilePhoto.photo.video_sizes);
            ArrayList<TLRPC.VideoSize> arrayList = tL_messageActionSuggestProfilePhoto.photo.video_sizes;
            tz5 j = (arrayList == null || arrayList.isEmpty()) ? null : tz5.j(z3, tL_messageActionSuggestProfilePhoto.photo);
            TLRPC.Photo photo = qh7Var2.k.action.photo;
            if (qh7Var2.I1 == null) {
                int size = qh7Var2.p0.size();
                for (int i3 = 0; i3 < size; i3++) {
                    photoSize = (TLRPC.PhotoSize) qh7Var2.p0.get(i3);
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                        break;
                    }
                }
            }
            photoSize = null;
            TLRPC.PhotoSize y = mk4.y(qh7Var2.p0, 1000, false, null, false);
            if (y != null) {
                ImageReceiver imageReceiver2 = this.e;
                if (z3 != null) {
                    z2 = false;
                    radialProgress2 = radialProgress22;
                    f = 1.0f;
                    imageReceiver2.X(j, "g", tz5.i(y, photo), "150_150", tz5.f(photoSize, qh7Var2.n0), "50_50_b", qh7Var2.I1, 0L, null, qh7Var, 0);
                    qh7Var2 = qh7Var;
                } else {
                    radialProgress2 = radialProgress22;
                    z2 = false;
                    f = 1.0f;
                    imageReceiver2.Y(tz5.i(y, photo), "150_150", tz5.f(photoSize, qh7Var2.n0), "50_50_b", qh7Var2.I1, 0L, null, qh7Var2, 0);
                }
            } else {
                radialProgress2 = radialProgress22;
                z2 = false;
                f = 1.0f;
            }
            imageReceiver.y0 = z2;
            i06 i06Var = (i06) cq7.w1(i).t4.get(qh7Var2.k.local_id);
            if (i06Var != null && i06Var.a0 != f) {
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
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = qh7Var2.L1;
        if (tL_channelAdminLogEvent != null) {
            TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
            if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeWallpaper) {
                wallPaper = ((TLRPC.TL_channelAdminLogEventActionChangeWallpaper) channelAdminLogEventAction).new_value;
                if (TextUtils.isEmpty(mj2.h(wallPaper))) {
                    z6c z6cVar = this.d;
                    boolean a = z6cVar != null ? z6cVar.a() : d7c.I.o();
                    imageReceiver.f();
                    String h = mj2.h(wallPaper);
                    int i4 = s29.F0;
                    f64 g = mj2.e(i).g(k8c.d(h));
                    Drawable q0 = g == null ? d7c.q0() : s29.f(i, g, a);
                    this.l0 = q0;
                    if (q0 != null) {
                        q0.setCallback(gc2Var);
                    }
                } else if (wallPaper != null) {
                    String str = wallPaper.uploadingImage;
                    if (str != null) {
                        this.e.Y(tz5.g(str), "150_150_wallpaper" + wallPaper.id + dc2.e(wallPaper.settings), null, null, dc2.b(wallPaper), 0L, null, wallPaper, 1);
                        this.l0 = null;
                    } else {
                        TLObject tLObject = qh7Var2.n0;
                        this.e.Y(tz5.b(tLObject instanceof TLRPC.Document ? (TLRPC.Document) tLObject : wallPaper.document), "150_150_wallpaper" + wallPaper.id + dc2.e(wallPaper.settings), null, null, dc2.b(wallPaper), 0L, null, wallPaper, 1);
                        this.l0 = null;
                    }
                } else {
                    this.l0 = null;
                }
                imageReceiver.p0((int) (this.o / 2.0f));
                if (W(qh7Var) == 1.0f) {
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
        TLRPC.Message message = qh7Var2.k;
        wallPaper = (message == null || (messageAction = message.action) == null) ? null : messageAction.wallpaper;
        if (TextUtils.isEmpty(mj2.h(wallPaper))) {
        }
        imageReceiver.p0((int) (this.o / 2.0f));
        if (W(qh7Var) == 1.0f) {
        }
    }

    @Override // w71
    public final boolean S() {
        return this.g0.i.q == 3;
    }

    @Override // w71
    public final void T(qh7 qh7Var) {
        if (qh7Var.D == 37) {
            this.o = cn.M(52.0f);
        }
    }

    @Override // w71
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
        v71 v71Var = this.H;
        AtomicReference atomicReference = v71Var.g;
        StaticLayout staticLayout = v71Var.d;
        ArrayList arrayList = v71Var.f;
        gc2 gc2Var = this.a;
        z7b.g(gc2Var, false, color, 0, atomicReference, 1, staticLayout, arrayList, canvas, false);
        v71 v71Var2 = this.H;
        co.drawAnimatedEmojis(canvas, v71Var2.d, v71Var2.h, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, gc2Var.L(textPaint.getColor()));
        canvas.restore();
    }

    public final float W(qh7 qh7Var) {
        cq7 w1;
        String str;
        if (qh7Var == null) {
            return 1.0f;
        }
        try {
            if (qh7Var.D == 22 && (str = (w1 = cq7.w1(this.c)).O2) != null && TextUtils.equals(qh7Var.k.action.wallpaper.uploadingImage, str)) {
                return w1.P2.r;
            }
            return 1.0f;
        } catch (Exception e) {
            rk4.g(e, true);
            return 1.0f;
        }
    }

    public final boolean X(int i) {
        qh7 qh7Var = this.i;
        return qh7Var != null && qh7Var.D == i;
    }

    public final boolean Y() {
        TLRPC.Message message;
        qh7 qh7Var = this.i;
        return (qh7Var == null || (message = qh7Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) ? false : true;
    }

    @Override // w71
    public final int a(int i, CharSequence charSequence) {
        int a;
        qh7 qh7Var = this.i;
        return (charSequence == null || qh7Var == null || qh7Var.D != 22 || qh7.E0(qh7Var.k) < 0 || (a = ss5.a(charSequence, this.g)) >= i || ((float) a) <= ((float) i) / 5.0f) ? i : a;
    }

    @Override // w71
    public final void l(CharSequence charSequence) {
        CharSequence charSequence2;
        CharSequence charSequence3;
        boolean z;
        CharSequence a0;
        ArrayList<TLRPC.VideoSize> arrayList;
        TLRPC.Photo photo;
        ArrayList<TLRPC.VideoSize> arrayList2;
        qh7 qh7Var = this.i;
        boolean Y = Y();
        int i = this.c;
        CharSequence charSequence4 = null;
        if (Y) {
            TLRPC.Message message = qh7Var.k;
            if (((TLRPC.TL_messageActionSuggestedPostApproval) message.action).balance_too_low && !fh2.z(i, 24, qh7.E0(message))) {
                charSequence4 = uo6.M0(2131744604, null);
            }
            n(null, null, charSequence instanceof Spannable ? ih2.i0(charSequence, (TextPaint) this.a.Q("paintChatActionText3")) : charSequence, false, charSequence4, 11, null, this.n, false);
            return;
        }
        int i2 = qh7Var.D;
        if (i2 == 37) {
            TLRPC.Message message2 = qh7Var.k;
            TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message2.action;
            long n = im3.n(message2.peer_id);
            boolean U = fh2.U(i, -n);
            boolean z2 = n > 0;
            String r = im3.r(i, im3.n(qh7Var.k.from_id));
            String r2 = im3.r(i, -tL_messageActionChangeCommunity.community_id);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) xt2.a(qh7Var, r2, r, U, z2));
            n(null, null, spannableStringBuilder, false, uo6.M0(2131749270, null), 11, null, this.n, true);
            return;
        }
        if (i2 == 21) {
            TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = (TLRPC.TL_messageActionSuggestProfilePhoto) qh7Var.k.action;
            TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(qh7Var.a4() ? 0L : qh7.E0(qh7Var.k)));
            boolean z3 = tL_messageActionSuggestProfilePhoto.video || !((photo = tL_messageActionSuggestProfilePhoto.photo) == null || (arrayList2 = photo.video_sizes) == null || arrayList2.isEmpty());
            if (b2.id == yuc.h(i).n) {
                TLRPC.User b22 = cq7.w1(i).b2(Long.valueOf(qh7.E0(qh7Var.k)));
                a0 = z3 ? uo6.a0(null, null, 2131754537, b22.first_name) : uo6.a0(null, null, 2131754541, b22.first_name);
            } else {
                String str = b2.first_name;
                a0 = z3 ? uo6.a0(null, null, 2131754535, str) : uo6.a0(null, null, 2131754539, str);
            }
            n(null, null, a0, false, (tL_messageActionSuggestProfilePhoto.video || !((arrayList = tL_messageActionSuggestProfilePhoto.photo.video_sizes) == null || arrayList.isEmpty())) ? uo6.M0(2131742985, null) : uo6.M0(2131742993, null), 11, null, this.n, true);
            return;
        }
        if (i2 != 22) {
            if (qh7Var.K4()) {
                TLRPC.User b23 = cq7.w1(i).b2(Long.valueOf(qh7Var.k.media.user_id));
                n(null, null, b23.self ? cn.W2(uo6.a0(null, null, 2131743888, cq7.w1(i).b2(Long.valueOf(qh7.E0(qh7Var.k))).first_name)) : cn.W2(uo6.a0(null, null, 2131744064, b23.first_name)), false, uo6.M0(2131744065, null), 11, null, this.n, true);
                return;
            }
            return;
        }
        TLRPC.User b24 = cq7.w1(i).b2(Long.valueOf(qh7Var.a4() ? 0L : qh7.E0(qh7Var.k)));
        if (qh7.E0(qh7Var.k) < 0) {
            charSequence2 = qh7Var.v;
        } else {
            if (!qh7Var.a4() && qh7Var.k5() && qh7Var.e3()) {
                CharSequence charSequence5 = qh7Var.v;
                charSequence4 = uo6.M0(2131745850, null);
                charSequence3 = charSequence5;
                z = false;
                n(null, null, charSequence3, false, charSequence4, 11, null, this.n, z);
            }
            if (b24 == null || b24.id != yuc.h(i).n) {
                charSequence2 = qh7Var.v;
                charSequence4 = uo6.M0(2131742984, null);
            } else {
                charSequence2 = qh7Var.v;
            }
        }
        charSequence3 = charSequence2;
        z = true;
        n(null, null, charSequence3, false, charSequence4, 11, null, this.n, z);
    }

    @Override // w71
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
    @Override // w71
    public final boolean p(Canvas canvas, qh7 qh7Var, float f, float f2) {
        float f3;
        boolean z;
        int i;
        RadialProgress2 radialProgress2 = this.g0;
        lz6 lz6Var = radialProgress2.j;
        lz6 lz6Var2 = radialProgress2.i;
        if (qh7Var.D != 22) {
            return false;
        }
        if ((radialProgress2.c ? lz6Var.b() : lz6Var2.b()) == 1.0f && lz6Var2.q == 4) {
            if (this.H != null) {
                V(canvas, f, f2);
            }
            return true;
        }
        if (this.i0 == null) {
            TextPaint textPaint = new TextPaint();
            this.h0 = textPaint;
            textPaint.setTextSize(cn.M(13.0f));
            ?? spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131754551, null));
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
                quc qucVar = new quc();
                qucVar.r = true;
                z = true;
                qucVar.a = this.a;
                qucVar.n = false;
                spannableString.setSpan(qucVar, 0, spannableString.length(), 33);
                spannableStringBuilder.replace(indexOf, i + indexOf, spannableString);
            } else {
                z = true;
            }
            TextPaint textPaint2 = this.h0;
            v71 v71Var = this.H;
            this.i0 = new StaticLayout(spannableStringBuilder, textPaint2, v71Var == null ? z : v71Var.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            f3 = 1.0f;
            z = true;
        }
        float W = W(qh7Var);
        StaticLayout staticLayout = this.k0;
        TextPaint textPaint3 = this.g;
        if (staticLayout == null || this.j0 != W) {
            this.j0 = W;
            String j = bxb.j(new StringBuilder(), (int) (W * 100.0f), "%");
            v71 v71Var2 = this.H;
            this.k0 = new StaticLayout(j, textPaint3, v71Var2 == null ? z : v71Var2.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        }
        this.h0.setColor(textPaint3.getColor());
        if (lz6Var2.q != 4) {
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
        float b = radialProgress2.c ? lz6Var.b() : lz6Var2.b();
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

    @Override // w71
    public final void q(Canvas canvas, qh7 qh7Var) {
        if (this.l0 == null) {
            if (!qh7Var.K4()) {
                super.q(canvas, qh7Var);
                return;
            }
            canvas.save();
            canvas.translate(-this.k, -this.l);
            ipb ipbVar = this.a.L0;
            TLRPC.MessageMedia messageMedia = qh7Var.k.media;
            ipbVar.d = messageMedia.storyItem;
            ipbVar.c = messageMedia.id;
            lpb.h(messageMedia.user_id, canvas, this.e, ipbVar);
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

    @Override // w71
    public final void r(Canvas canvas, qh7 qh7Var) {
        if (qh7Var.D == 37) {
            wx3.a(canvas, d7c.P0, this.u + cn.M(26.0f), this.v + cn.M(26.0f), cn.M(52.0f));
        }
        float f = this.u;
        float f2 = this.v;
        float f3 = this.w + f;
        float f4 = this.x + f2;
        RadialProgress2 radialProgress2 = this.g0;
        radialProgress2.a.set(f, f2, f3, f4);
        int i = qh7Var.D;
        if (i == 21) {
            i06 i06Var = (i06) cq7.w1(this.c).t4.get(qh7Var.k.local_id);
            if (i06Var != null) {
                radialProgress2.n(true, i06Var.a0);
                radialProgress2.setCircleRadius(((int) (this.w * 0.5f)) + 1);
                radialProgress2.G = cn.M(24.0f);
                radialProgress2.f(d7c.We, d7c.Xe, d7c.Ye, d7c.Ze);
                if (i06Var.a0 == 1.0f) {
                    radialProgress2.setIcon(4, true, true);
                } else {
                    radialProgress2.setIcon(3, true, true);
                }
            }
            radialProgress2.draw(canvas);
            return;
        }
        if (i == 22) {
            float W = W(qh7Var);
            radialProgress2.n(true, W);
            radialProgress2.setCircleRadius(cn.M(26.0f));
            radialProgress2.G = cn.M(24.0f);
            radialProgress2.f(d7c.We, d7c.Xe, d7c.Ye, d7c.Ze);
            if (W == 1.0f) {
                radialProgress2.setIcon(4, true, true);
            } else {
                radialProgress2.setIcon(3, true, true);
            }
            radialProgress2.draw(canvas);
        }
    }

    @Override // w71
    public final int t(qh7 qh7Var) {
        if (Y()) {
            return 0;
        }
        return cn.M(qh7Var.D == 37 ? 52.0f : 78.0f);
    }

    @Override // w71
    public final int u() {
        return X(37) ? cn.M(14.0f) : super.u();
    }

    @Override // w71
    public final float v() {
        if (X(37)) {
            return cn.M(2.0f);
        }
        return 0.0f;
    }

    @Override // w71
    public final float w(qh7 qh7Var) {
        return (cn.S1() || !Y()) ? 1.0f : 1.2f;
    }
}
