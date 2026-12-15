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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fv7 extends h61 {
    public final RadialProgress2 g0;
    public TextPaint h0;
    public StaticLayout i0;
    public float j0;
    public StaticLayout k0;
    public Drawable l0;
    private Path m0;

    public fv7(je2 je2Var, int i, cyb cybVar) {
        super(je2Var, i, cybVar);
        this.g0 = new RadialProgress2(je2Var, null);
    }

    @Override // h61
    public final boolean A() {
        return X(37);
    }

    @Override // h61
    public final boolean B() {
        return Y();
    }

    @Override // h61
    public final boolean E(float f, float f2) {
        if (this.g0.i.q == 4) {
            return (X(21) || X(22)) && this.s.contains(f, f2);
        }
        return false;
    }

    @Override // h61
    public final boolean F(db7 db7Var) {
        return true;
    }

    @Override // h61
    public final boolean G() {
        return X(22);
    }

    @Override // h61
    public final void I(db7 db7Var, im1 im1Var) {
        sd7 sd7Var;
        ik ikVar;
        if (im1Var != null) {
            int i = db7Var.D;
            ea2 ea2Var = this.a;
            if (i == 37) {
                ea2Var.playSoundEffect(0);
                e S = LaunchActivity.S();
                if (S != null) {
                    new ir2(S, ((TLRPC.TL_messageActionChangeCommunity) db7Var.k.action).community_id, null, null).show();
                    return;
                }
                return;
            }
            boolean Y = Y();
            int i2 = this.c;
            if (!Y || !((TLRPC.TL_messageActionSuggestedPostApproval) db7Var.k.action).balance_too_low) {
                if (oj7.s1(i2).p4.get(db7Var.k.local_id) == null) {
                    if (this.O) {
                        im1Var.s(ea2Var);
                        return;
                    } else {
                        im1Var.F(ea2Var);
                        return;
                    }
                }
                return;
            }
            ea2Var.playSoundEffect(0);
            TLRPC.Message message = this.i.k;
            if (message != null) {
                TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                if (suggestedPost != null) {
                    sd7Var = sd7.b(suggestedPost);
                } else {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                        sd7Var = new sd7(ik.m(((TLRPC.TL_messageActionSuggestedPostApproval) messageAction).price), r1.schedule_date);
                    }
                }
                ikVar = sd7Var.a;
                if (ikVar == null && ikVar.a == jk.a) {
                    new b9b(ea2Var.getContext(), this.d, sd7Var.a.a(), 13, ps4.h(i2, db7.B0(this.i.k)), null, db7.B0(this.i.k)).show();
                    return;
                }
            }
            sd7Var = null;
            ikVar = sd7Var.a;
            if (ikVar == null) {
            }
        }
    }

    @Override // h61
    public final boolean L() {
        return !Y();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bc  */
    @Override // h61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(db7 db7Var, boolean z) {
        TLRPC.PhotoSize photoSize;
        RadialProgress2 radialProgress2;
        boolean z2;
        float f;
        TLRPC.WallPaper wallPaper;
        TLRPC.MessageAction messageAction;
        db7 db7Var2 = db7Var;
        ea2 ea2Var = this.a;
        ad0 ad0Var = ea2Var.H0;
        if (db7Var2.D != 22) {
            this.l0 = null;
        }
        boolean A4 = db7Var2.A4();
        int i = this.c;
        ImageReceiver imageReceiver = this.e;
        if (A4) {
            TLRPC.User X1 = oj7.s1(i).X1(Long.valueOf(db7Var2.k.media.user_id));
            ad0Var.q(X1);
            TL_stories.StoryItem storyItem = db7Var2.k.media.storyItem;
            if (storyItem == null || !storyItem.noforwards) {
                ugb.x(imageReceiver, storyItem);
            } else {
                this.e.V(X1, ad0Var, null, true, 0, true);
            }
            imageReceiver.q0((int) (this.o / 2.0f));
            return;
        }
        int i2 = db7Var2.D;
        RadialProgress2 radialProgress22 = this.g0;
        if (i2 != 22) {
            if (i2 != 21) {
                if (i2 != 37) {
                    imageReceiver.v0 = true;
                    imageReceiver.h1 = null;
                    imageReceiver.g0(null);
                    return;
                }
                TLRPC.Chat M0 = oj7.s1(i).M0(Long.valueOf(((TLRPC.TL_messageActionChangeCommunity) db7Var2.k.action).community_id));
                imageReceiver.v0 = true;
                imageReceiver.h1 = null;
                imageReceiver.q0(bm.M(14.0f));
                imageReceiver.N(1);
                ad0Var.p(M0);
                imageReceiver.U(M0, new sf1(ea2Var.getContext(), bm.M(14.0f)), M0);
                return;
            }
            imageReceiver.q0((int) (this.o / 2.0f));
            imageReceiver.v0 = true;
            imageReceiver.h1 = null;
            TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = (TLRPC.TL_messageActionSuggestProfilePhoto) db7Var2.k.action;
            TLRPC.VideoSize y = xf4.y(1000, tL_messageActionSuggestProfilePhoto.photo.video_sizes);
            ArrayList<TLRPC.VideoSize> arrayList = tL_messageActionSuggestProfilePhoto.photo.video_sizes;
            vt5 j = (arrayList == null || arrayList.isEmpty()) ? null : vt5.j(y, tL_messageActionSuggestProfilePhoto.photo);
            TLRPC.Photo photo = db7Var2.k.action.photo;
            if (db7Var2.I1 == null) {
                int size = db7Var2.p0.size();
                for (int i3 = 0; i3 < size; i3++) {
                    photoSize = (TLRPC.PhotoSize) db7Var2.p0.get(i3);
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                        break;
                    }
                }
            }
            photoSize = null;
            TLRPC.PhotoSize x = xf4.x(db7Var2.p0, 1000, false, null, false);
            if (x != null) {
                ImageReceiver imageReceiver2 = this.e;
                if (y != null) {
                    z2 = false;
                    radialProgress2 = radialProgress22;
                    f = 1.0f;
                    imageReceiver2.Y(j, "g", vt5.i(x, photo), "150_150", vt5.f(photoSize, db7Var2.n0), "50_50_b", db7Var2.I1, 0L, null, db7Var, 0);
                    db7Var2 = db7Var;
                } else {
                    radialProgress2 = radialProgress22;
                    z2 = false;
                    f = 1.0f;
                    imageReceiver2.Z(vt5.i(x, photo), "150_150", vt5.f(photoSize, db7Var2.n0), "50_50_b", db7Var2.I1, 0L, null, db7Var2, 0);
                }
            } else {
                radialProgress2 = radialProgress22;
                z2 = false;
                f = 1.0f;
            }
            imageReceiver.v0 = z2;
            lu5 lu5Var = (lu5) oj7.s1(i).p4.get(db7Var2.k.local_id);
            if (lu5Var != null && lu5Var.X != f) {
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
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = db7Var2.L1;
        if (tL_channelAdminLogEvent != null) {
            TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
            if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeWallpaper) {
                wallPaper = ((TLRPC.TL_channelAdminLogEventActionChangeWallpaper) channelAdminLogEventAction).new_value;
                if (TextUtils.isEmpty(hh2.h(wallPaper))) {
                    cyb cybVar = this.d;
                    boolean a = cybVar != null ? cybVar.a() : gyb.I.o();
                    imageReceiver.f();
                    String h = hh2.h(wallPaper);
                    int i4 = mv8.C0;
                    f24 g = hh2.e(i).g(nzb.d(h));
                    Drawable p0 = g == null ? gyb.p0() : mv8.f(i, g, a);
                    this.l0 = p0;
                    if (p0 != null) {
                        p0.setCallback(ea2Var);
                    }
                } else if (wallPaper != null) {
                    String str = wallPaper.uploadingImage;
                    if (str != null) {
                        this.e.Z(vt5.g(str), "150_150_wallpaper" + wallPaper.id + ba2.e(wallPaper.settings), null, null, ba2.b(wallPaper), 0L, null, wallPaper, 1);
                        this.l0 = null;
                    } else {
                        TLObject tLObject = db7Var2.n0;
                        this.e.Z(vt5.b(tLObject instanceof TLRPC.Document ? (TLRPC.Document) tLObject : wallPaper.document), "150_150_wallpaper" + wallPaper.id + ba2.e(wallPaper.settings), null, null, ba2.b(wallPaper), 0L, null, wallPaper, 1);
                        this.l0 = null;
                    }
                } else {
                    this.l0 = null;
                }
                imageReceiver.q0((int) (this.o / 2.0f));
                if (W(db7Var) == 1.0f) {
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
        TLRPC.Message message = db7Var2.k;
        wallPaper = (message == null || (messageAction = message.action) == null) ? null : messageAction.wallpaper;
        if (TextUtils.isEmpty(hh2.h(wallPaper))) {
        }
        imageReceiver.q0((int) (this.o / 2.0f));
        if (W(db7Var) == 1.0f) {
        }
    }

    @Override // h61
    public final boolean S() {
        return this.g0.i.q == 3;
    }

    @Override // h61
    public final void T(db7 db7Var) {
        if (db7Var.D == 37) {
            this.o = bm.M(52.0f);
        }
    }

    @Override // h61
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
        g61 g61Var = this.H;
        AtomicReference atomicReference = g61Var.g;
        StaticLayout staticLayout = g61Var.d;
        ArrayList arrayList = g61Var.f;
        ea2 ea2Var = this.a;
        fza.g(ea2Var, false, color, 0, atomicReference, 1, staticLayout, arrayList, canvas, false);
        g61 g61Var2 = this.H;
        bn.drawAnimatedEmojis(canvas, g61Var2.d, g61Var2.h, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, ea2Var.P(textPaint.getColor()));
        canvas.restore();
    }

    public final float W(db7 db7Var) {
        oj7 s1;
        String str;
        if (db7Var == null) {
            return 1.0f;
        }
        try {
            if (db7Var.D == 22 && (str = (s1 = oj7.s1(this.c)).L2) != null && TextUtils.equals(db7Var.k.action.wallpaper.uploadingImage, str)) {
                return s1.M2.r;
            }
            return 1.0f;
        } catch (Exception e) {
            cg4.g(e, true);
            return 1.0f;
        }
    }

    public final boolean X(int i) {
        db7 db7Var = this.i;
        return db7Var != null && db7Var.D == i;
    }

    public final boolean Y() {
        TLRPC.Message message;
        db7 db7Var = this.i;
        return (db7Var == null || (message = db7Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) ? false : true;
    }

    @Override // h61
    public final int a(int i, CharSequence charSequence) {
        int a;
        db7 db7Var = this.i;
        return (charSequence == null || db7Var == null || db7Var.D != 22 || db7.B0(db7Var.k) < 0 || (a = xm5.a(charSequence, this.g)) >= i || ((float) a) <= ((float) i) / 5.0f) ? i : a;
    }

    @Override // h61
    public final void l(CharSequence charSequence) {
        CharSequence charSequence2;
        CharSequence charSequence3;
        boolean z;
        CharSequence a0;
        ArrayList<TLRPC.VideoSize> arrayList;
        TLRPC.Photo photo;
        ArrayList<TLRPC.VideoSize> arrayList2;
        db7 db7Var = this.i;
        boolean Y = Y();
        int i = this.c;
        CharSequence charSequence4 = null;
        if (Y) {
            TLRPC.Message message = db7Var.k;
            if (((TLRPC.TL_messageActionSuggestedPostApproval) message.action).balance_too_low && !bf2.z(i, 24, db7.B0(message))) {
                charSequence4 = ki6.M0(2131744711, null);
            }
            n(null, null, charSequence instanceof Spannable ? ef2.j0(charSequence, (TextPaint) this.a.U("paintChatActionText3")) : charSequence, false, charSequence4, 11, null, this.n, false);
            return;
        }
        int i2 = db7Var.D;
        if (i2 == 37) {
            TLRPC.Message message2 = db7Var.k;
            TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message2.action;
            long n = si3.n(message2.peer_id);
            boolean U = bf2.U(i, -n);
            boolean z2 = n > 0;
            String r = si3.r(i, si3.n(db7Var.k.from_id));
            String r2 = si3.r(i, -tL_messageActionChangeCommunity.community_id);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) rr2.a(db7Var, r2, r, U, z2));
            n(null, null, spannableStringBuilder, false, ki6.M0(2131749337, null), 11, null, this.n, true);
            return;
        }
        if (i2 == 21) {
            TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = (TLRPC.TL_messageActionSuggestProfilePhoto) db7Var.k.action;
            TLRPC.User X1 = oj7.s1(i).X1(Long.valueOf(db7Var.Q3() ? 0L : db7.B0(db7Var.k)));
            boolean z3 = tL_messageActionSuggestProfilePhoto.video || !((photo = tL_messageActionSuggestProfilePhoto.photo) == null || (arrayList2 = photo.video_sizes) == null || arrayList2.isEmpty());
            if (X1.id == ilc.h(i).n) {
                TLRPC.User X12 = oj7.s1(i).X1(Long.valueOf(db7.B0(db7Var.k)));
                a0 = z3 ? ki6.a0(null, null, 2131754537, X12.first_name) : ki6.a0(null, null, 2131754541, X12.first_name);
            } else {
                String str = X1.first_name;
                a0 = z3 ? ki6.a0(null, null, 2131754535, str) : ki6.a0(null, null, 2131754539, str);
            }
            n(null, null, a0, false, (tL_messageActionSuggestProfilePhoto.video || !((arrayList = tL_messageActionSuggestProfilePhoto.photo.video_sizes) == null || arrayList.isEmpty())) ? ki6.M0(2131743094, null) : ki6.M0(2131743102, null), 11, null, this.n, true);
            return;
        }
        if (i2 != 22) {
            if (db7Var.A4()) {
                TLRPC.User X13 = oj7.s1(i).X1(Long.valueOf(db7Var.k.media.user_id));
                n(null, null, X13.self ? bm.V2(ki6.a0(null, null, 2131743995, oj7.s1(i).X1(Long.valueOf(db7.B0(db7Var.k))).first_name)) : bm.V2(ki6.a0(null, null, 2131744171, X13.first_name)), false, ki6.M0(2131744172, null), 11, null, this.n, true);
                return;
            }
            return;
        }
        TLRPC.User X14 = oj7.s1(i).X1(Long.valueOf(db7Var.Q3() ? 0L : db7.B0(db7Var.k)));
        if (db7.B0(db7Var.k) < 0) {
            charSequence2 = db7Var.v;
        } else {
            if (!db7Var.Q3() && db7Var.a5() && db7Var.U2()) {
                CharSequence charSequence5 = db7Var.v;
                charSequence4 = ki6.M0(2131745928, null);
                charSequence3 = charSequence5;
                z = false;
                n(null, null, charSequence3, false, charSequence4, 11, null, this.n, z);
            }
            if (X14 == null || X14.id != ilc.h(i).n) {
                charSequence2 = db7Var.v;
                charSequence4 = ki6.M0(2131743093, null);
            } else {
                charSequence2 = db7Var.v;
            }
        }
        charSequence3 = charSequence2;
        z = true;
        n(null, null, charSequence3, false, charSequence4, 11, null, this.n, z);
    }

    @Override // h61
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
    @Override // h61
    public final boolean p(Canvas canvas, db7 db7Var, float f, float f2) {
        float f3;
        boolean z;
        int i;
        RadialProgress2 radialProgress2 = this.g0;
        ts6 ts6Var = radialProgress2.j;
        ts6 ts6Var2 = radialProgress2.i;
        if (db7Var.D != 22) {
            return false;
        }
        if ((radialProgress2.c ? ts6Var.b() : ts6Var2.b()) == 1.0f && ts6Var2.q == 4) {
            if (this.H != null) {
                V(canvas, f, f2);
            }
            return true;
        }
        if (this.i0 == null) {
            TextPaint textPaint = new TextPaint();
            this.h0 = textPaint;
            textPaint.setTextSize(bm.M(13.0f));
            ?? spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131754551, null));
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
                zkc zkcVar = new zkc();
                zkcVar.r = true;
                z = true;
                zkcVar.a = this.a;
                zkcVar.n = false;
                spannableString.setSpan(zkcVar, 0, spannableString.length(), 33);
                spannableStringBuilder.replace(indexOf, i + indexOf, spannableString);
            } else {
                z = true;
            }
            TextPaint textPaint2 = this.h0;
            g61 g61Var = this.H;
            this.i0 = new StaticLayout(spannableStringBuilder, textPaint2, g61Var == null ? z : g61Var.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            f3 = 1.0f;
            z = true;
        }
        float W = W(db7Var);
        StaticLayout staticLayout = this.k0;
        TextPaint textPaint3 = this.g;
        if (staticLayout == null || this.j0 != W) {
            this.j0 = W;
            String k = ss9.k(new StringBuilder(), (int) (W * 100.0f), "%");
            g61 g61Var2 = this.H;
            this.k0 = new StaticLayout(k, textPaint3, g61Var2 == null ? z : g61Var2.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        }
        this.h0.setColor(textPaint3.getColor());
        if (ts6Var2.q != 4) {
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
        float b = radialProgress2.c ? ts6Var.b() : ts6Var2.b();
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

    @Override // h61
    public final void q(Canvas canvas, db7 db7Var) {
        if (this.l0 == null) {
            if (!db7Var.A4()) {
                super.q(canvas, db7Var);
                return;
            }
            canvas.save();
            canvas.translate(-this.k, -this.l);
            rgb rgbVar = this.a.I0;
            TLRPC.MessageMedia messageMedia = db7Var.k.media;
            rgbVar.d = messageMedia.storyItem;
            rgbVar.c = messageMedia.id;
            ugb.h(messageMedia.user_id, canvas, this.e, rgbVar);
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

    @Override // h61
    public final void r(Canvas canvas, db7 db7Var) {
        if (db7Var.D == 37) {
            bu3.a(canvas, gyb.P0, this.u + bm.M(26.0f), this.v + bm.M(26.0f), bm.M(52.0f));
        }
        float f = this.u;
        float f2 = this.v;
        float f3 = this.w + f;
        float f4 = this.x + f2;
        RadialProgress2 radialProgress2 = this.g0;
        radialProgress2.a.set(f, f2, f3, f4);
        int i = db7Var.D;
        if (i == 21) {
            lu5 lu5Var = (lu5) oj7.s1(this.c).p4.get(db7Var.k.local_id);
            if (lu5Var != null) {
                radialProgress2.n(true, lu5Var.X);
                radialProgress2.setCircleRadius(((int) (this.w * 0.5f)) + 1);
                radialProgress2.G = bm.M(24.0f);
                radialProgress2.f(gyb.We, gyb.Xe, gyb.Ye, gyb.Ze);
                if (lu5Var.X == 1.0f) {
                    radialProgress2.setIcon(4, true, true);
                } else {
                    radialProgress2.setIcon(3, true, true);
                }
            }
            radialProgress2.draw(canvas);
            return;
        }
        if (i == 22) {
            float W = W(db7Var);
            radialProgress2.n(true, W);
            radialProgress2.setCircleRadius(bm.M(26.0f));
            radialProgress2.G = bm.M(24.0f);
            radialProgress2.f(gyb.We, gyb.Xe, gyb.Ye, gyb.Ze);
            if (W == 1.0f) {
                radialProgress2.setIcon(4, true, true);
            } else {
                radialProgress2.setIcon(3, true, true);
            }
            radialProgress2.draw(canvas);
        }
    }

    @Override // h61
    public final int t(db7 db7Var) {
        if (Y()) {
            return 0;
        }
        return bm.M(db7Var.D == 37 ? 52.0f : 78.0f);
    }

    @Override // h61
    public final int u() {
        return X(37) ? bm.M(14.0f) : super.u();
    }

    @Override // h61
    public final float v() {
        if (X(37)) {
            return bm.M(2.0f);
        }
        return 0.0f;
    }

    @Override // h61
    public final float w(db7 db7Var) {
        return (bm.R1() || !Y()) ? 1.0f : 1.2f;
    }
}
