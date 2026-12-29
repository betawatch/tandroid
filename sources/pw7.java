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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pw7 extends p61 {
    public final RadialProgress2 g0;
    public TextPaint h0;
    public StaticLayout i0;
    public float j0;
    public StaticLayout k0;
    public Drawable l0;
    private Path m0;

    public pw7(ae2 ae2Var, int i, ule uleVar) {
        super(ae2Var, i, uleVar);
        this.g0 = new RadialProgress2(ae2Var, null);
    }

    @Override // p61
    public final boolean A() {
        return X(37);
    }

    @Override // p61
    public final boolean B() {
        return Y();
    }

    @Override // p61
    public final boolean E(float f, float f2) {
        if (this.g0.i.q == 4) {
            return (X(21) || X(22)) && this.s.contains(f, f2);
        }
        return false;
    }

    @Override // p61
    public final boolean F(dc7 dc7Var) {
        return true;
    }

    @Override // p61
    public final boolean G() {
        return X(22);
    }

    @Override // p61
    public final void I(dc7 dc7Var, mm1 mm1Var) {
        ne7 ne7Var;
        uk ukVar;
        if (mm1Var != null) {
            int i = dc7Var.D;
            z92 z92Var = this.a;
            if (i == 37) {
                z92Var.playSoundEffect(0);
                e T = LaunchActivity.T();
                if (T != null) {
                    new uq2(T, ((eec) dc7Var.k.action).community_id, null, null).show();
                    return;
                }
                return;
            }
            boolean Y = Y();
            int i2 = this.c;
            if (!Y || !((lhc) dc7Var.k.action).balance_too_low) {
                if (mk7.w1(i2).t4.get(dc7Var.k.local_id) == null) {
                    if (this.O) {
                        mm1Var.q(z92Var);
                        return;
                    } else {
                        mm1Var.i0(z92Var);
                        return;
                    }
                }
                return;
            }
            z92Var.playSoundEffect(0);
            TLRPC.Message message = this.i.k;
            if (message != null) {
                zuc zucVar = message.suggested_post;
                if (zucVar != null) {
                    ne7Var = ne7.b(zucVar);
                } else {
                    aec aecVar = message.action;
                    if (aecVar instanceof lhc) {
                        ne7Var = new ne7(uk.m(((lhc) aecVar).price), r1.schedule_date);
                    }
                }
                ukVar = ne7Var.a;
                if (ukVar == null && ukVar.a == vk.a) {
                    new a9b(z92Var.getContext(), this.d, ne7Var.a.a(), 13, lt4.h(i2, dc7.E0(this.i.k)), null, dc7.E0(this.i.k)).show();
                    return;
                }
            }
            ne7Var = null;
            ukVar = ne7Var.a;
            if (ukVar == null) {
            }
        }
    }

    @Override // p61
    public final boolean L() {
        return !Y();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bc  */
    @Override // p61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(dc7 dc7Var, boolean z) {
        TLRPC.PhotoSize photoSize;
        RadialProgress2 radialProgress2;
        boolean z2;
        float f;
        m4d m4dVar;
        aec aecVar;
        dc7 dc7Var2 = dc7Var;
        z92 z92Var = this.a;
        sd0 sd0Var = z92Var.K0;
        if (dc7Var2.D != 22) {
            this.l0 = null;
        }
        boolean M4 = dc7Var2.M4();
        int i = this.c;
        ImageReceiver imageReceiver = this.e;
        if (M4) {
            k2d b2 = mk7.w1(i).b2(Long.valueOf(dc7Var2.k.media.user_id));
            sd0Var.p(b2);
            TL_stories.StoryItem storyItem = dc7Var2.k.media.storyItem;
            if (storyItem == null || !storyItem.noforwards) {
                mgb.x(imageReceiver, storyItem);
            } else {
                this.e.T(b2, sd0Var, null, true, 0, true);
            }
            imageReceiver.o0((int) (this.o / 2.0f));
            return;
        }
        int i2 = dc7Var2.D;
        RadialProgress2 radialProgress22 = this.g0;
        if (i2 != 22) {
            if (i2 != 21) {
                if (i2 != 37) {
                    imageReceiver.y0 = true;
                    imageReceiver.k1 = null;
                    imageReceiver.e0(null);
                    return;
                }
                bxb O0 = mk7.w1(i).O0(Long.valueOf(((eec) dc7Var2.k.action).community_id));
                imageReceiver.y0 = true;
                imageReceiver.k1 = null;
                imageReceiver.o0(nm.M(14.0f));
                imageReceiver.M(1);
                sd0Var.o(O0);
                imageReceiver.S(O0, new uf1(z92Var.getContext(), nm.M(14.0f)), O0);
                return;
            }
            imageReceiver.o0((int) (this.o / 2.0f));
            imageReceiver.y0 = true;
            imageReceiver.k1 = null;
            khc khcVar = (khc) dc7Var2.k.action;
            TLRPC.VideoSize z3 = pg4.z(1000, khcVar.photo.video_sizes);
            ArrayList<TLRPC.VideoSize> arrayList = khcVar.photo.video_sizes;
            au5 j = (arrayList == null || arrayList.isEmpty()) ? null : au5.j(z3, khcVar.photo);
            TLRPC.Photo photo = dc7Var2.k.action.photo;
            if (dc7Var2.I1 == null) {
                int size = dc7Var2.p0.size();
                for (int i3 = 0; i3 < size; i3++) {
                    photoSize = (TLRPC.PhotoSize) dc7Var2.p0.get(i3);
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                        break;
                    }
                }
            }
            photoSize = null;
            TLRPC.PhotoSize y = pg4.y(dc7Var2.p0, 1000, false, null, false);
            if (y != null) {
                ImageReceiver imageReceiver2 = this.e;
                if (z3 != null) {
                    z2 = false;
                    radialProgress2 = radialProgress22;
                    f = 1.0f;
                    imageReceiver2.W(j, "g", au5.i(y, photo), "150_150", au5.f(photoSize, dc7Var2.n0), "50_50_b", dc7Var2.I1, 0L, null, dc7Var, 0);
                    dc7Var2 = dc7Var;
                } else {
                    radialProgress2 = radialProgress22;
                    z2 = false;
                    f = 1.0f;
                    imageReceiver2.X(au5.i(y, photo), "150_150", au5.f(photoSize, dc7Var2.n0), "50_50_b", dc7Var2.I1, 0L, null, dc7Var2, 0);
                }
            } else {
                radialProgress2 = radialProgress22;
                z2 = false;
                f = 1.0f;
            }
            imageReceiver.y0 = z2;
            qu5 qu5Var = (qu5) mk7.w1(i).t4.get(dc7Var2.k.local_id);
            if (qu5Var != null && qu5Var.a0 != f) {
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
        lub lubVar = dc7Var2.L1;
        if (lubVar != null) {
            mub mubVar = lubVar.action;
            if (mubVar instanceof dvb) {
                m4dVar = ((dvb) mubVar).new_value;
                if (TextUtils.isEmpty(tg2.h(m4dVar))) {
                    ule uleVar = this.d;
                    boolean a = uleVar != null ? uleVar.a() : yle.I.o();
                    imageReceiver.f();
                    String h = tg2.h(m4dVar);
                    int i4 = tw8.F0;
                    y24 g = tg2.e(i).g(fne.d(h));
                    Drawable q0 = g == null ? yle.q0() : tw8.f(i, g, a);
                    this.l0 = q0;
                    if (q0 != null) {
                        q0.setCallback(z92Var);
                    }
                } else if (m4dVar != null) {
                    String str = m4dVar.uploadingImage;
                    if (str != null) {
                        this.e.X(au5.g(str), "150_150_wallpaper" + m4dVar.id + w92.e(m4dVar.settings), null, null, w92.b(m4dVar), 0L, null, m4dVar, 1);
                        this.l0 = null;
                    } else {
                        TLObject tLObject = dc7Var2.n0;
                        this.e.X(au5.b(tLObject instanceof TLRPC.Document ? (TLRPC.Document) tLObject : m4dVar.document), "150_150_wallpaper" + m4dVar.id + w92.e(m4dVar.settings), null, null, w92.b(m4dVar), 0L, null, m4dVar, 1);
                        this.l0 = null;
                    }
                } else {
                    this.l0 = null;
                }
                imageReceiver.o0((int) (this.o / 2.0f));
                if (W(dc7Var) == 1.0f) {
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
        TLRPC.Message message = dc7Var2.k;
        m4dVar = (message == null || (aecVar = message.action) == null) ? null : aecVar.wallpaper;
        if (TextUtils.isEmpty(tg2.h(m4dVar))) {
        }
        imageReceiver.o0((int) (this.o / 2.0f));
        if (W(dc7Var) == 1.0f) {
        }
    }

    @Override // p61
    public final boolean S() {
        return this.g0.i.q == 3;
    }

    @Override // p61
    public final void T(dc7 dc7Var) {
        if (dc7Var.D == 37) {
            this.o = nm.M(52.0f);
        }
    }

    @Override // p61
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
        o61 o61Var = this.H;
        AtomicReference atomicReference = o61Var.g;
        StaticLayout staticLayout = o61Var.d;
        ArrayList arrayList = o61Var.f;
        z92 z92Var = this.a;
        kza.g(z92Var, false, color, 0, atomicReference, 1, staticLayout, arrayList, canvas, false);
        o61 o61Var2 = this.H;
        nn.drawAnimatedEmojis(canvas, o61Var2.d, o61Var2.h, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, z92Var.N(textPaint.getColor()));
        canvas.restore();
    }

    public final float W(dc7 dc7Var) {
        mk7 w1;
        String str;
        if (dc7Var == null) {
            return 1.0f;
        }
        try {
            if (dc7Var.D == 22 && (str = (w1 = mk7.w1(this.c)).O2) != null && TextUtils.equals(dc7Var.k.action.wallpaper.uploadingImage, str)) {
                return w1.P2.r;
            }
            return 1.0f;
        } catch (Exception e) {
            ug4.g(e, true);
            return 1.0f;
        }
    }

    public final boolean X(int i) {
        dc7 dc7Var = this.i;
        return dc7Var != null && dc7Var.D == i;
    }

    public final boolean Y() {
        TLRPC.Message message;
        dc7 dc7Var = this.i;
        return (dc7Var == null || (message = dc7Var.k) == null || !(message.action instanceof lhc)) ? false : true;
    }

    @Override // p61
    public final int a(int i, CharSequence charSequence) {
        int a;
        dc7 dc7Var = this.i;
        return (charSequence == null || dc7Var == null || dc7Var.D != 22 || dc7.E0(dc7Var.k) < 0 || (a = an5.a(charSequence, this.g)) >= i || ((float) a) <= ((float) i) / 5.0f) ? i : a;
    }

    @Override // p61
    public final void l(CharSequence charSequence) {
        CharSequence charSequence2;
        CharSequence charSequence3;
        boolean z;
        CharSequence a0;
        ArrayList<TLRPC.VideoSize> arrayList;
        TLRPC.Photo photo;
        ArrayList<TLRPC.VideoSize> arrayList2;
        dc7 dc7Var = this.i;
        boolean Y = Y();
        int i = this.c;
        CharSequence charSequence4 = null;
        if (Y) {
            TLRPC.Message message = dc7Var.k;
            if (((lhc) message.action).balance_too_low && !qe2.z(i, 24, dc7.E0(message))) {
                charSequence4 = fj6.M0(2131744571, null);
            }
            n(null, null, charSequence instanceof Spannable ? te2.k0(charSequence, (TextPaint) this.a.S("paintChatActionText3")) : charSequence, false, charSequence4, 11, null, this.n, false);
            return;
        }
        int i2 = dc7Var.D;
        if (i2 == 37) {
            TLRPC.Message message2 = dc7Var.k;
            eec eecVar = (eec) message2.action;
            long n = gj3.n(message2.peer_id);
            boolean U = qe2.U(i, -n);
            boolean z2 = n > 0;
            String r = gj3.r(i, gj3.n(dc7Var.k.from_id));
            String r2 = gj3.r(i, -eecVar.community_id);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) dr2.a(dc7Var, r2, r, U, z2));
            n(null, null, spannableStringBuilder, false, fj6.M0(2131749270, null), 11, null, this.n, true);
            return;
        }
        if (i2 == 21) {
            khc khcVar = (khc) dc7Var.k.action;
            k2d b2 = mk7.w1(i).b2(Long.valueOf(dc7Var.c4() ? 0L : dc7.E0(dc7Var.k)));
            boolean z3 = khcVar.video || !((photo = khcVar.photo) == null || (arrayList2 = photo.video_sizes) == null || arrayList2.isEmpty());
            if (b2.id == t9f.h(i).n) {
                k2d b22 = mk7.w1(i).b2(Long.valueOf(dc7.E0(dc7Var.k)));
                a0 = z3 ? fj6.a0(null, null, 2131754537, b22.first_name) : fj6.a0(null, null, 2131754541, b22.first_name);
            } else {
                String str = b2.first_name;
                a0 = z3 ? fj6.a0(null, null, 2131754535, str) : fj6.a0(null, null, 2131754539, str);
            }
            n(null, null, a0, false, (khcVar.video || !((arrayList = khcVar.photo.video_sizes) == null || arrayList.isEmpty())) ? fj6.M0(2131742950, null) : fj6.M0(2131742958, null), 11, null, this.n, true);
            return;
        }
        if (i2 != 22) {
            if (dc7Var.M4()) {
                k2d b23 = mk7.w1(i).b2(Long.valueOf(dc7Var.k.media.user_id));
                n(null, null, b23.self ? nm.X2(fj6.a0(null, null, 2131743854, mk7.w1(i).b2(Long.valueOf(dc7.E0(dc7Var.k))).first_name)) : nm.X2(fj6.a0(null, null, 2131744030, b23.first_name)), false, fj6.M0(2131744031, null), 11, null, this.n, true);
                return;
            }
            return;
        }
        k2d b24 = mk7.w1(i).b2(Long.valueOf(dc7Var.c4() ? 0L : dc7.E0(dc7Var.k)));
        if (dc7.E0(dc7Var.k) < 0) {
            charSequence2 = dc7Var.v;
        } else {
            if (!dc7Var.c4() && dc7Var.m5() && dc7Var.g3()) {
                CharSequence charSequence5 = dc7Var.v;
                charSequence4 = fj6.M0(2131745817, null);
                charSequence3 = charSequence5;
                z = false;
                n(null, null, charSequence3, false, charSequence4, 11, null, this.n, z);
            }
            if (b24 == null || b24.id != t9f.h(i).n) {
                charSequence2 = dc7Var.v;
                charSequence4 = fj6.M0(2131742949, null);
            } else {
                charSequence2 = dc7Var.v;
            }
        }
        charSequence3 = charSequence2;
        z = true;
        n(null, null, charSequence3, false, charSequence4, 11, null, this.n, z);
    }

    @Override // p61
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
    @Override // p61
    public final boolean p(Canvas canvas, dc7 dc7Var, float f, float f2) {
        float f3;
        boolean z;
        int i;
        RadialProgress2 radialProgress2 = this.g0;
        bu6 bu6Var = radialProgress2.j;
        bu6 bu6Var2 = radialProgress2.i;
        if (dc7Var.D != 22) {
            return false;
        }
        if ((radialProgress2.c ? bu6Var.b() : bu6Var2.b()) == 1.0f && bu6Var2.q == 4) {
            if (this.H != null) {
                V(canvas, f, f2);
            }
            return true;
        }
        if (this.i0 == null) {
            TextPaint textPaint = new TextPaint();
            this.h0 = textPaint;
            textPaint.setTextSize(nm.M(13.0f));
            ?? spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131754551, null));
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
                m9f m9fVar = new m9f();
                m9fVar.r = true;
                z = true;
                m9fVar.a = this.a;
                m9fVar.n = false;
                spannableString.setSpan(m9fVar, 0, spannableString.length(), 33);
                spannableStringBuilder.replace(indexOf, i + indexOf, spannableString);
            } else {
                z = true;
            }
            TextPaint textPaint2 = this.h0;
            o61 o61Var = this.H;
            this.i0 = new StaticLayout(spannableStringBuilder, textPaint2, o61Var == null ? z : o61Var.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            f3 = 1.0f;
            z = true;
        }
        float W = W(dc7Var);
        StaticLayout staticLayout = this.k0;
        TextPaint textPaint3 = this.g;
        if (staticLayout == null || this.j0 != W) {
            this.j0 = W;
            String k = mob.k(new StringBuilder(), (int) (W * 100.0f), "%");
            o61 o61Var2 = this.H;
            this.k0 = new StaticLayout(k, textPaint3, o61Var2 == null ? z : o61Var2.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        }
        this.h0.setColor(textPaint3.getColor());
        if (bu6Var2.q != 4) {
            canvas.save();
            canvas.translate((this.n - this.i0.getWidth()) / 2.0f, 0.0f);
            this.i0.draw(canvas);
            canvas.restore();
            canvas.save();
            canvas.translate((this.n - this.k0.getWidth()) / 2.0f, nm.M(4.0f) + this.i0.getHeight());
            this.k0.draw(canvas);
            canvas.restore();
            return z;
        }
        float b = radialProgress2.c ? bu6Var.b() : bu6Var2.b();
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
        canvas.translate(0.0f, nm.M(4.0f) + this.i0.getHeight());
        canvas.scale(f6, f6, this.n / 2.0f, this.k0.getHeight() / 2.0f);
        canvas.translate((this.n - this.k0.getWidth()) / 2.0f, 0.0f);
        this.k0.draw(canvas);
        canvas.restore();
        textPaint3.setColor(color);
        textPaint3.linkColor = color;
        return z;
    }

    @Override // p61
    public final void q(Canvas canvas, dc7 dc7Var) {
        if (this.l0 == null) {
            if (!dc7Var.M4()) {
                super.q(canvas, dc7Var);
                return;
            }
            canvas.save();
            canvas.translate(-this.k, -this.l);
            jgb jgbVar = this.a.L0;
            TLRPC.MessageMedia messageMedia = dc7Var.k.media;
            jgbVar.d = messageMedia.storyItem;
            jgbVar.c = messageMedia.id;
            mgb.h(messageMedia.user_id, canvas, this.e, jgbVar);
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

    @Override // p61
    public final void r(Canvas canvas, dc7 dc7Var) {
        if (dc7Var.D == 37) {
            su3.a(canvas, yle.P0, this.u + nm.M(26.0f), this.v + nm.M(26.0f), nm.M(52.0f));
        }
        float f = this.u;
        float f2 = this.v;
        float f3 = this.w + f;
        float f4 = this.x + f2;
        RadialProgress2 radialProgress2 = this.g0;
        radialProgress2.a.set(f, f2, f3, f4);
        int i = dc7Var.D;
        if (i == 21) {
            qu5 qu5Var = (qu5) mk7.w1(this.c).t4.get(dc7Var.k.local_id);
            if (qu5Var != null) {
                radialProgress2.n(true, qu5Var.a0);
                radialProgress2.setCircleRadius(((int) (this.w * 0.5f)) + 1);
                radialProgress2.G = nm.M(24.0f);
                radialProgress2.f(yle.We, yle.Xe, yle.Ye, yle.Ze);
                if (qu5Var.a0 == 1.0f) {
                    radialProgress2.setIcon(4, true, true);
                } else {
                    radialProgress2.setIcon(3, true, true);
                }
            }
            radialProgress2.draw(canvas);
            return;
        }
        if (i == 22) {
            float W = W(dc7Var);
            radialProgress2.n(true, W);
            radialProgress2.setCircleRadius(nm.M(26.0f));
            radialProgress2.G = nm.M(24.0f);
            radialProgress2.f(yle.We, yle.Xe, yle.Ye, yle.Ze);
            if (W == 1.0f) {
                radialProgress2.setIcon(4, true, true);
            } else {
                radialProgress2.setIcon(3, true, true);
            }
            radialProgress2.draw(canvas);
        }
    }

    @Override // p61
    public final int t(dc7 dc7Var) {
        if (Y()) {
            return 0;
        }
        return nm.M(dc7Var.D == 37 ? 52.0f : 78.0f);
    }

    @Override // p61
    public final int u() {
        return X(37) ? nm.M(14.0f) : super.u();
    }

    @Override // p61
    public final float v() {
        if (X(37)) {
            return nm.M(2.0f);
        }
        return 0.0f;
    }

    @Override // p61
    public final float w(dc7 dc7Var) {
        return (nm.S1() || !Y()) ? 1.0f : 1.2f;
    }
}
