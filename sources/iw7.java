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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class iw7 extends e61 {
    public final RadialProgress2 g0;
    public TextPaint h0;
    public StaticLayout i0;
    public float j0;
    public StaticLayout k0;
    public Drawable l0;
    private Path m0;

    public iw7(je2 je2Var, int i, k0c k0cVar) {
        super(je2Var, i, k0cVar);
        this.g0 = new RadialProgress2(je2Var, null);
    }

    @Override // e61
    public final boolean A() {
        return X(37);
    }

    @Override // e61
    public final boolean B() {
        return Y();
    }

    @Override // e61
    public final boolean E(float f, float f2) {
        if (this.g0.i.q == 4) {
            return (X(21) || X(22)) && this.s.contains(f, f2);
        }
        return false;
    }

    @Override // e61
    public final boolean F(fc7 fc7Var) {
        return true;
    }

    @Override // e61
    public final boolean G() {
        return X(22);
    }

    @Override // e61
    public final void I(fc7 fc7Var, fm1 fm1Var) {
        te7 te7Var;
        ik ikVar;
        if (fm1Var != null) {
            int i = fc7Var.D;
            da2 da2Var = this.a;
            if (i == 37) {
                da2Var.playSoundEffect(0);
                e T = LaunchActivity.T();
                if (T != null) {
                    new gr2(T, ((TLRPC.TL_messageActionChangeCommunity) fc7Var.k.action).community_id, null, null).show();
                    return;
                }
                return;
            }
            boolean Y = Y();
            int i2 = this.c;
            if (!Y || !((TLRPC.TL_messageActionSuggestedPostApproval) fc7Var.k.action).balance_too_low) {
                if (pk7.u1(i2).p4.get(fc7Var.k.local_id) == null) {
                    if (this.O) {
                        fm1Var.n(da2Var);
                        return;
                    } else {
                        fm1Var.A(da2Var);
                        return;
                    }
                }
                return;
            }
            da2Var.playSoundEffect(0);
            TLRPC.Message message = this.i.k;
            if (message != null) {
                TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                if (suggestedPost != null) {
                    te7Var = te7.b(suggestedPost);
                } else {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                        te7Var = new te7(ik.m(((TLRPC.TL_messageActionSuggestedPostApproval) messageAction).price), r1.schedule_date);
                    }
                }
                ikVar = te7Var.a;
                if (ikVar == null && ikVar.a == jk.a) {
                    new uab(da2Var.getContext(), this.d, te7Var.a.a(), 13, ps4.h(i2, fc7.E0(this.i.k)), null, fc7.E0(this.i.k)).show();
                    return;
                }
            }
            te7Var = null;
            ikVar = te7Var.a;
            if (ikVar == null) {
            }
        }
    }

    @Override // e61
    public final boolean L() {
        return !Y();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bc  */
    @Override // e61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(fc7 fc7Var, boolean z) {
        TLRPC.PhotoSize photoSize;
        RadialProgress2 radialProgress2;
        boolean z2;
        float f;
        TLRPC.WallPaper wallPaper;
        TLRPC.MessageAction messageAction;
        fc7 fc7Var2 = fc7Var;
        da2 da2Var = this.a;
        ad0 ad0Var = da2Var.H0;
        if (fc7Var2.D != 22) {
            this.l0 = null;
        }
        boolean I4 = fc7Var2.I4();
        int i = this.c;
        ImageReceiver imageReceiver = this.e;
        if (I4) {
            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(fc7Var2.k.media.user_id));
            ad0Var.q(Z1);
            TL_stories.StoryItem storyItem = fc7Var2.k.media.storyItem;
            if (storyItem == null || !storyItem.noforwards) {
                oib.x(imageReceiver, storyItem);
            } else {
                this.e.T(Z1, ad0Var, null, true, 0, true);
            }
            imageReceiver.o0((int) (this.o / 2.0f));
            return;
        }
        int i2 = fc7Var2.D;
        RadialProgress2 radialProgress22 = this.g0;
        if (i2 != 22) {
            if (i2 != 21) {
                if (i2 != 37) {
                    imageReceiver.v0 = true;
                    imageReceiver.h1 = null;
                    imageReceiver.e0(null);
                    return;
                }
                TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(((TLRPC.TL_messageActionChangeCommunity) fc7Var2.k.action).community_id));
                imageReceiver.v0 = true;
                imageReceiver.h1 = null;
                imageReceiver.o0(bm.M(14.0f));
                imageReceiver.M(1);
                ad0Var.p(M0);
                imageReceiver.S(M0, new pf1(da2Var.getContext(), bm.M(14.0f)), M0);
                return;
            }
            imageReceiver.o0((int) (this.o / 2.0f));
            imageReceiver.v0 = true;
            imageReceiver.h1 = null;
            TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = (TLRPC.TL_messageActionSuggestProfilePhoto) fc7Var2.k.action;
            TLRPC.VideoSize z3 = uf4.z(1000, tL_messageActionSuggestProfilePhoto.photo.video_sizes);
            ArrayList<TLRPC.VideoSize> arrayList = tL_messageActionSuggestProfilePhoto.photo.video_sizes;
            gu5 j = (arrayList == null || arrayList.isEmpty()) ? null : gu5.j(z3, tL_messageActionSuggestProfilePhoto.photo);
            TLRPC.Photo photo = fc7Var2.k.action.photo;
            if (fc7Var2.I1 == null) {
                int size = fc7Var2.p0.size();
                for (int i3 = 0; i3 < size; i3++) {
                    photoSize = (TLRPC.PhotoSize) fc7Var2.p0.get(i3);
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                        break;
                    }
                }
            }
            photoSize = null;
            TLRPC.PhotoSize y = uf4.y(fc7Var2.p0, 1000, false, null, false);
            if (y != null) {
                ImageReceiver imageReceiver2 = this.e;
                if (z3 != null) {
                    z2 = false;
                    radialProgress2 = radialProgress22;
                    f = 1.0f;
                    imageReceiver2.W(j, "g", gu5.i(y, photo), "150_150", gu5.f(photoSize, fc7Var2.n0), "50_50_b", fc7Var2.I1, 0L, null, fc7Var, 0);
                    fc7Var2 = fc7Var;
                } else {
                    radialProgress2 = radialProgress22;
                    z2 = false;
                    f = 1.0f;
                    imageReceiver2.X(gu5.i(y, photo), "150_150", gu5.f(photoSize, fc7Var2.n0), "50_50_b", fc7Var2.I1, 0L, null, fc7Var2, 0);
                }
            } else {
                radialProgress2 = radialProgress22;
                z2 = false;
                f = 1.0f;
            }
            imageReceiver.v0 = z2;
            vu5 vu5Var = (vu5) pk7.u1(i).p4.get(fc7Var2.k.local_id);
            if (vu5Var != null && vu5Var.X != f) {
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
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = fc7Var2.L1;
        if (tL_channelAdminLogEvent != null) {
            TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
            if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeWallpaper) {
                wallPaper = ((TLRPC.TL_channelAdminLogEventActionChangeWallpaper) channelAdminLogEventAction).new_value;
                if (TextUtils.isEmpty(hh2.h(wallPaper))) {
                    k0c k0cVar = this.d;
                    boolean a = k0cVar != null ? k0cVar.a() : p0c.I.o();
                    imageReceiver.f();
                    String h = hh2.h(wallPaper);
                    int i4 = cx8.C0;
                    e24 g = hh2.e(i).g(w1c.d(h));
                    Drawable q0 = g == null ? p0c.q0() : cx8.f(i, g, a);
                    this.l0 = q0;
                    if (q0 != null) {
                        q0.setCallback(da2Var);
                    }
                } else if (wallPaper != null) {
                    String str = wallPaper.uploadingImage;
                    if (str != null) {
                        this.e.X(gu5.g(str), "150_150_wallpaper" + wallPaper.id + aa2.e(wallPaper.settings), null, null, aa2.b(wallPaper), 0L, null, wallPaper, 1);
                        this.l0 = null;
                    } else {
                        TLObject tLObject = fc7Var2.n0;
                        this.e.X(gu5.b(tLObject instanceof TLRPC.Document ? (TLRPC.Document) tLObject : wallPaper.document), "150_150_wallpaper" + wallPaper.id + aa2.e(wallPaper.settings), null, null, aa2.b(wallPaper), 0L, null, wallPaper, 1);
                        this.l0 = null;
                    }
                } else {
                    this.l0 = null;
                }
                imageReceiver.o0((int) (this.o / 2.0f));
                if (W(fc7Var) == 1.0f) {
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
        TLRPC.Message message = fc7Var2.k;
        wallPaper = (message == null || (messageAction = message.action) == null) ? null : messageAction.wallpaper;
        if (TextUtils.isEmpty(hh2.h(wallPaper))) {
        }
        imageReceiver.o0((int) (this.o / 2.0f));
        if (W(fc7Var) == 1.0f) {
        }
    }

    @Override // e61
    public final boolean S() {
        return this.g0.i.q == 3;
    }

    @Override // e61
    public final void T(fc7 fc7Var) {
        if (fc7Var.D == 37) {
            this.o = bm.M(52.0f);
        }
    }

    @Override // e61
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
        d61 d61Var = this.H;
        AtomicReference atomicReference = d61Var.g;
        StaticLayout staticLayout = d61Var.d;
        ArrayList arrayList = d61Var.f;
        da2 da2Var = this.a;
        d1b.g(da2Var, false, color, 0, atomicReference, 1, staticLayout, arrayList, canvas, false);
        d61 d61Var2 = this.H;
        bn.drawAnimatedEmojis(canvas, d61Var2.d, d61Var2.h, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, da2Var.O(textPaint.getColor()));
        canvas.restore();
    }

    public final float W(fc7 fc7Var) {
        pk7 u1;
        String str;
        if (fc7Var == null) {
            return 1.0f;
        }
        try {
            if (fc7Var.D == 22 && (str = (u1 = pk7.u1(this.c)).L2) != null && TextUtils.equals(fc7Var.k.action.wallpaper.uploadingImage, str)) {
                return u1.M2.r;
            }
            return 1.0f;
        } catch (Exception e) {
            zf4.g(e, true);
            return 1.0f;
        }
    }

    public final boolean X(int i) {
        fc7 fc7Var = this.i;
        return fc7Var != null && fc7Var.D == i;
    }

    public final boolean Y() {
        TLRPC.Message message;
        fc7 fc7Var = this.i;
        return (fc7Var == null || (message = fc7Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) ? false : true;
    }

    @Override // e61
    public final int a(int i, CharSequence charSequence) {
        int a;
        fc7 fc7Var = this.i;
        return (charSequence == null || fc7Var == null || fc7Var.D != 22 || fc7.E0(fc7Var.k) < 0 || (a = in5.a(charSequence, this.g)) >= i || ((float) a) <= ((float) i) / 5.0f) ? i : a;
    }

    @Override // e61
    public final void l(CharSequence charSequence) {
        CharSequence charSequence2;
        CharSequence charSequence3;
        boolean z;
        CharSequence a0;
        ArrayList<TLRPC.VideoSize> arrayList;
        TLRPC.Photo photo;
        ArrayList<TLRPC.VideoSize> arrayList2;
        fc7 fc7Var = this.i;
        boolean Y = Y();
        int i = this.c;
        CharSequence charSequence4 = null;
        if (Y) {
            TLRPC.Message message = fc7Var.k;
            if (((TLRPC.TL_messageActionSuggestedPostApproval) message.action).balance_too_low && !bf2.z(i, 24, fc7.E0(message))) {
                charSequence4 = wi6.M0(2131744632, null);
            }
            n(null, null, charSequence instanceof Spannable ? ef2.j0(charSequence, (TextPaint) this.a.T("paintChatActionText3")) : charSequence, false, charSequence4, 11, null, this.n, false);
            return;
        }
        int i2 = fc7Var.D;
        if (i2 == 37) {
            TLRPC.Message message2 = fc7Var.k;
            TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message2.action;
            long n = qi3.n(message2.peer_id);
            boolean U = bf2.U(i, -n);
            boolean z2 = n > 0;
            String r = qi3.r(i, qi3.n(fc7Var.k.from_id));
            String r2 = qi3.r(i, -tL_messageActionChangeCommunity.community_id);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) pr2.a(fc7Var, r2, r, U, z2));
            n(null, null, spannableStringBuilder, false, wi6.M0(2131749300, null), 11, null, this.n, true);
            return;
        }
        if (i2 == 21) {
            TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = (TLRPC.TL_messageActionSuggestProfilePhoto) fc7Var.k.action;
            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(fc7Var.Y3() ? 0L : fc7.E0(fc7Var.k)));
            boolean z3 = tL_messageActionSuggestProfilePhoto.video || !((photo = tL_messageActionSuggestProfilePhoto.photo) == null || (arrayList2 = photo.video_sizes) == null || arrayList2.isEmpty());
            if (Z1.id == znc.h(i).n) {
                TLRPC.User Z12 = pk7.u1(i).Z1(Long.valueOf(fc7.E0(fc7Var.k)));
                a0 = z3 ? wi6.a0(null, null, 2131754537, Z12.first_name) : wi6.a0(null, null, 2131754541, Z12.first_name);
            } else {
                String str = Z1.first_name;
                a0 = z3 ? wi6.a0(null, null, 2131754535, str) : wi6.a0(null, null, 2131754539, str);
            }
            n(null, null, a0, false, (tL_messageActionSuggestProfilePhoto.video || !((arrayList = tL_messageActionSuggestProfilePhoto.photo.video_sizes) == null || arrayList.isEmpty())) ? wi6.M0(2131743013, null) : wi6.M0(2131743021, null), 11, null, this.n, true);
            return;
        }
        if (i2 != 22) {
            if (fc7Var.I4()) {
                TLRPC.User Z13 = pk7.u1(i).Z1(Long.valueOf(fc7Var.k.media.user_id));
                n(null, null, Z13.self ? bm.W2(wi6.a0(null, null, 2131743916, pk7.u1(i).Z1(Long.valueOf(fc7.E0(fc7Var.k))).first_name)) : bm.W2(wi6.a0(null, null, 2131744092, Z13.first_name)), false, wi6.M0(2131744093, null), 11, null, this.n, true);
                return;
            }
            return;
        }
        TLRPC.User Z14 = pk7.u1(i).Z1(Long.valueOf(fc7Var.Y3() ? 0L : fc7.E0(fc7Var.k)));
        if (fc7.E0(fc7Var.k) < 0) {
            charSequence2 = fc7Var.v;
        } else {
            if (!fc7Var.Y3() && fc7Var.i5() && fc7Var.c3()) {
                CharSequence charSequence5 = fc7Var.v;
                charSequence4 = wi6.M0(2131745878, null);
                charSequence3 = charSequence5;
                z = false;
                n(null, null, charSequence3, false, charSequence4, 11, null, this.n, z);
            }
            if (Z14 == null || Z14.id != znc.h(i).n) {
                charSequence2 = fc7Var.v;
                charSequence4 = wi6.M0(2131743012, null);
            } else {
                charSequence2 = fc7Var.v;
            }
        }
        charSequence3 = charSequence2;
        z = true;
        n(null, null, charSequence3, false, charSequence4, 11, null, this.n, z);
    }

    @Override // e61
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
    @Override // e61
    public final boolean p(Canvas canvas, fc7 fc7Var, float f, float f2) {
        float f3;
        boolean z;
        int i;
        RadialProgress2 radialProgress2 = this.g0;
        wt6 wt6Var = radialProgress2.j;
        wt6 wt6Var2 = radialProgress2.i;
        if (fc7Var.D != 22) {
            return false;
        }
        if ((radialProgress2.c ? wt6Var.b() : wt6Var2.b()) == 1.0f && wt6Var2.q == 4) {
            if (this.H != null) {
                V(canvas, f, f2);
            }
            return true;
        }
        if (this.i0 == null) {
            TextPaint textPaint = new TextPaint();
            this.h0 = textPaint;
            textPaint.setTextSize(bm.M(13.0f));
            ?? spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131754551, null));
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
                rnc rncVar = new rnc();
                rncVar.r = true;
                z = true;
                rncVar.a = this.a;
                rncVar.n = false;
                spannableString.setSpan(rncVar, 0, spannableString.length(), 33);
                spannableStringBuilder.replace(indexOf, i + indexOf, spannableString);
            } else {
                z = true;
            }
            TextPaint textPaint2 = this.h0;
            d61 d61Var = this.H;
            this.i0 = new StaticLayout(spannableStringBuilder, textPaint2, d61Var == null ? z : d61Var.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            f3 = 1.0f;
            z = true;
        }
        float W = W(fc7Var);
        StaticLayout staticLayout = this.k0;
        TextPaint textPaint3 = this.g;
        if (staticLayout == null || this.j0 != W) {
            this.j0 = W;
            String l = nu9.l(new StringBuilder(), (int) (W * 100.0f), "%");
            d61 d61Var2 = this.H;
            this.k0 = new StaticLayout(l, textPaint3, d61Var2 == null ? z : d61Var2.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        }
        this.h0.setColor(textPaint3.getColor());
        if (wt6Var2.q != 4) {
            canvas.save();
            canvas.translate((this.n - this.i0.getWidth()) / 2.0f, 0.0f);
            this.i0.draw(canvas);
            canvas.restore();
            canvas.save();
            canvas.translate((this.n - this.k0.getWidth()) / 2.0f, bm.M(4.0f) + this.i0.getHeight());
            this.k0.draw(canvas);
            canvas.restore();
            return z;
        }
        float b = radialProgress2.c ? wt6Var.b() : wt6Var2.b();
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
        canvas.translate(0.0f, bm.M(4.0f) + this.i0.getHeight());
        canvas.scale(f6, f6, this.n / 2.0f, this.k0.getHeight() / 2.0f);
        canvas.translate((this.n - this.k0.getWidth()) / 2.0f, 0.0f);
        this.k0.draw(canvas);
        canvas.restore();
        textPaint3.setColor(color);
        textPaint3.linkColor = color;
        return z;
    }

    @Override // e61
    public final void q(Canvas canvas, fc7 fc7Var) {
        if (this.l0 == null) {
            if (!fc7Var.I4()) {
                super.q(canvas, fc7Var);
                return;
            }
            canvas.save();
            canvas.translate(-this.k, -this.l);
            lib libVar = this.a.I0;
            TLRPC.MessageMedia messageMedia = fc7Var.k.media;
            libVar.d = messageMedia.storyItem;
            libVar.c = messageMedia.id;
            oib.h(messageMedia.user_id, canvas, this.e, libVar);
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

    @Override // e61
    public final void r(Canvas canvas, fc7 fc7Var) {
        if (fc7Var.D == 37) {
            eu3.a(canvas, p0c.P0, this.u + bm.M(26.0f), this.v + bm.M(26.0f), bm.M(52.0f));
        }
        float f = this.u;
        float f2 = this.v;
        float f3 = this.w + f;
        float f4 = this.x + f2;
        RadialProgress2 radialProgress2 = this.g0;
        radialProgress2.a.set(f, f2, f3, f4);
        int i = fc7Var.D;
        if (i == 21) {
            vu5 vu5Var = (vu5) pk7.u1(this.c).p4.get(fc7Var.k.local_id);
            if (vu5Var != null) {
                radialProgress2.n(true, vu5Var.X);
                radialProgress2.setCircleRadius(((int) (this.w * 0.5f)) + 1);
                radialProgress2.G = bm.M(24.0f);
                radialProgress2.f(p0c.We, p0c.Xe, p0c.Ye, p0c.Ze);
                if (vu5Var.X == 1.0f) {
                    radialProgress2.setIcon(4, true, true);
                } else {
                    radialProgress2.setIcon(3, true, true);
                }
            }
            radialProgress2.draw(canvas);
            return;
        }
        if (i == 22) {
            float W = W(fc7Var);
            radialProgress2.n(true, W);
            radialProgress2.setCircleRadius(bm.M(26.0f));
            radialProgress2.G = bm.M(24.0f);
            radialProgress2.f(p0c.We, p0c.Xe, p0c.Ye, p0c.Ze);
            if (W == 1.0f) {
                radialProgress2.setIcon(4, true, true);
            } else {
                radialProgress2.setIcon(3, true, true);
            }
            radialProgress2.draw(canvas);
        }
    }

    @Override // e61
    public final int t(fc7 fc7Var) {
        if (Y()) {
            return 0;
        }
        return bm.M(fc7Var.D == 37 ? 52.0f : 78.0f);
    }

    @Override // e61
    public final int u() {
        return X(37) ? bm.M(14.0f) : super.u();
    }

    @Override // e61
    public final float v() {
        if (X(37)) {
            return bm.M(2.0f);
        }
        return 0.0f;
    }

    @Override // e61
    public final float w(fc7 fc7Var) {
        return (bm.S1() || !Y()) ? 1.0f : 1.2f;
    }
}
