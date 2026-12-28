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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jv7 extends o61 {
    public final RadialProgress2 g0;
    public TextPaint h0;
    public StaticLayout i0;
    public float j0;
    public StaticLayout k0;
    public Drawable l0;
    private Path m0;

    public jv7(zd2 zd2Var, int i, wie wieVar) {
        super(zd2Var, i, wieVar);
        this.g0 = new RadialProgress2(zd2Var, null);
    }

    @Override // o61
    public final boolean A() {
        return X(37);
    }

    @Override // o61
    public final boolean B() {
        return Y();
    }

    @Override // o61
    public final boolean E(float f, float f2) {
        if (this.g0.i.q == 4) {
            return (X(21) || X(22)) && this.s.contains(f, f2);
        }
        return false;
    }

    @Override // o61
    public final boolean F(xa7 xa7Var) {
        return true;
    }

    @Override // o61
    public final boolean G() {
        return X(22);
    }

    @Override // o61
    public final void I(xa7 xa7Var, lm1 lm1Var) {
        hd7 hd7Var;
        uk ukVar;
        if (lm1Var != null) {
            int i = xa7Var.D;
            y92 y92Var = this.a;
            if (i == 37) {
                y92Var.playSoundEffect(0);
                e T = LaunchActivity.T();
                if (T != null) {
                    new tq2(T, ((mbc) xa7Var.k.action).community_id, null, null).show();
                    return;
                }
                return;
            }
            boolean Y = Y();
            int i2 = this.c;
            if (!Y || !((tec) xa7Var.k.action).balance_too_low) {
                if (gj7.w1(i2).t4.get(xa7Var.k.local_id) == null) {
                    if (this.O) {
                        lm1Var.q(y92Var);
                        return;
                    } else {
                        lm1Var.g0(y92Var);
                        return;
                    }
                }
                return;
            }
            y92Var.playSoundEffect(0);
            TLRPC.Message message = this.i.k;
            if (message != null) {
                gsc gscVar = message.suggested_post;
                if (gscVar != null) {
                    hd7Var = hd7.b(gscVar);
                } else {
                    ibc ibcVar = message.action;
                    if (ibcVar instanceof tec) {
                        hd7Var = new hd7(uk.m(((tec) ibcVar).price), r1.schedule_date);
                    }
                }
                ukVar = hd7Var.a;
                if (ukVar == null && ukVar.a == vk.a) {
                    new h7b(y92Var.getContext(), this.d, hd7Var.a.a(), 13, kt4.h(i2, xa7.E0(this.i.k)), null, xa7.E0(this.i.k)).show();
                    return;
                }
            }
            hd7Var = null;
            ukVar = hd7Var.a;
            if (ukVar == null) {
            }
        }
    }

    @Override // o61
    public final boolean L() {
        return !Y();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bc  */
    @Override // o61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(xa7 xa7Var, boolean z) {
        TLRPC.PhotoSize photoSize;
        RadialProgress2 radialProgress2;
        boolean z2;
        float f;
        s1d s1dVar;
        ibc ibcVar;
        xa7 xa7Var2 = xa7Var;
        y92 y92Var = this.a;
        sd0 sd0Var = y92Var.K0;
        if (xa7Var2.D != 22) {
            this.l0 = null;
        }
        boolean L4 = xa7Var2.L4();
        int i = this.c;
        ImageReceiver imageReceiver = this.e;
        if (L4) {
            qzc b2 = gj7.w1(i).b2(Long.valueOf(xa7Var2.k.media.user_id));
            sd0Var.p(b2);
            TL_stories.StoryItem storyItem = xa7Var2.k.media.storyItem;
            if (storyItem == null || !storyItem.noforwards) {
                teb.x(imageReceiver, storyItem);
            } else {
                this.e.T(b2, sd0Var, null, true, 0, true);
            }
            imageReceiver.o0((int) (this.o / 2.0f));
            return;
        }
        int i2 = xa7Var2.D;
        RadialProgress2 radialProgress22 = this.g0;
        if (i2 != 22) {
            if (i2 != 21) {
                if (i2 != 37) {
                    imageReceiver.y0 = true;
                    imageReceiver.k1 = null;
                    imageReceiver.e0(null);
                    return;
                }
                tub O0 = gj7.w1(i).O0(Long.valueOf(((mbc) xa7Var2.k.action).community_id));
                imageReceiver.y0 = true;
                imageReceiver.k1 = null;
                imageReceiver.o0(nm.M(14.0f));
                imageReceiver.M(1);
                sd0Var.o(O0);
                imageReceiver.S(O0, new tf1(y92Var.getContext(), nm.M(14.0f)), O0);
                return;
            }
            imageReceiver.o0((int) (this.o / 2.0f));
            imageReceiver.y0 = true;
            imageReceiver.k1 = null;
            sec secVar = (sec) xa7Var2.k.action;
            TLRPC.VideoSize z3 = og4.z(1000, secVar.photo.video_sizes);
            ArrayList<TLRPC.VideoSize> arrayList = secVar.photo.video_sizes;
            yt5 j = (arrayList == null || arrayList.isEmpty()) ? null : yt5.j(z3, secVar.photo);
            TLRPC.Photo photo = xa7Var2.k.action.photo;
            if (xa7Var2.I1 == null) {
                int size = xa7Var2.p0.size();
                for (int i3 = 0; i3 < size; i3++) {
                    photoSize = (TLRPC.PhotoSize) xa7Var2.p0.get(i3);
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                        break;
                    }
                }
            }
            photoSize = null;
            TLRPC.PhotoSize y = og4.y(xa7Var2.p0, 1000, false, null, false);
            if (y != null) {
                ImageReceiver imageReceiver2 = this.e;
                if (z3 != null) {
                    z2 = false;
                    radialProgress2 = radialProgress22;
                    f = 1.0f;
                    imageReceiver2.W(j, "g", yt5.i(y, photo), "150_150", yt5.f(photoSize, xa7Var2.n0), "50_50_b", xa7Var2.I1, 0L, null, xa7Var, 0);
                    xa7Var2 = xa7Var;
                } else {
                    radialProgress2 = radialProgress22;
                    z2 = false;
                    f = 1.0f;
                    imageReceiver2.X(yt5.i(y, photo), "150_150", yt5.f(photoSize, xa7Var2.n0), "50_50_b", xa7Var2.I1, 0L, null, xa7Var2, 0);
                }
            } else {
                radialProgress2 = radialProgress22;
                z2 = false;
                f = 1.0f;
            }
            imageReceiver.y0 = z2;
            ou5 ou5Var = (ou5) gj7.w1(i).t4.get(xa7Var2.k.local_id);
            if (ou5Var != null && ou5Var.a0 != f) {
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
        dsb dsbVar = xa7Var2.L1;
        if (dsbVar != null) {
            esb esbVar = dsbVar.action;
            if (esbVar instanceof vsb) {
                s1dVar = ((vsb) esbVar).new_value;
                if (TextUtils.isEmpty(sg2.h(s1dVar))) {
                    wie wieVar = this.d;
                    boolean a = wieVar != null ? wieVar.a() : aje.I.o();
                    imageReceiver.f();
                    String h = sg2.h(s1dVar);
                    int i4 = av8.F0;
                    x24 g = sg2.e(i).g(hke.d(h));
                    Drawable q0 = g == null ? aje.q0() : av8.f(i, g, a);
                    this.l0 = q0;
                    if (q0 != null) {
                        q0.setCallback(y92Var);
                    }
                } else if (s1dVar != null) {
                    String str = s1dVar.uploadingImage;
                    if (str != null) {
                        this.e.X(yt5.g(str), "150_150_wallpaper" + s1dVar.id + v92.e(s1dVar.settings), null, null, v92.b(s1dVar), 0L, null, s1dVar, 1);
                        this.l0 = null;
                    } else {
                        TLObject tLObject = xa7Var2.n0;
                        this.e.X(yt5.b(tLObject instanceof TLRPC.Document ? (TLRPC.Document) tLObject : s1dVar.document), "150_150_wallpaper" + s1dVar.id + v92.e(s1dVar.settings), null, null, v92.b(s1dVar), 0L, null, s1dVar, 1);
                        this.l0 = null;
                    }
                } else {
                    this.l0 = null;
                }
                imageReceiver.o0((int) (this.o / 2.0f));
                if (W(xa7Var) == 1.0f) {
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
        TLRPC.Message message = xa7Var2.k;
        s1dVar = (message == null || (ibcVar = message.action) == null) ? null : ibcVar.wallpaper;
        if (TextUtils.isEmpty(sg2.h(s1dVar))) {
        }
        imageReceiver.o0((int) (this.o / 2.0f));
        if (W(xa7Var) == 1.0f) {
        }
    }

    @Override // o61
    public final boolean S() {
        return this.g0.i.q == 3;
    }

    @Override // o61
    public final void T(xa7 xa7Var) {
        if (xa7Var.D == 37) {
            this.o = nm.M(52.0f);
        }
    }

    @Override // o61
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
        n61 n61Var = this.H;
        AtomicReference atomicReference = n61Var.g;
        StaticLayout staticLayout = n61Var.d;
        ArrayList arrayList = n61Var.f;
        y92 y92Var = this.a;
        pxa.g(y92Var, false, color, 0, atomicReference, 1, staticLayout, arrayList, canvas, false);
        n61 n61Var2 = this.H;
        nn.drawAnimatedEmojis(canvas, n61Var2.d, n61Var2.h, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, y92Var.N(textPaint.getColor()));
        canvas.restore();
    }

    public final float W(xa7 xa7Var) {
        gj7 w1;
        String str;
        if (xa7Var == null) {
            return 1.0f;
        }
        try {
            if (xa7Var.D == 22 && (str = (w1 = gj7.w1(this.c)).O2) != null && TextUtils.equals(xa7Var.k.action.wallpaper.uploadingImage, str)) {
                return w1.P2.r;
            }
            return 1.0f;
        } catch (Exception e) {
            tg4.g(e, true);
            return 1.0f;
        }
    }

    public final boolean X(int i) {
        xa7 xa7Var = this.i;
        return xa7Var != null && xa7Var.D == i;
    }

    public final boolean Y() {
        TLRPC.Message message;
        xa7 xa7Var = this.i;
        return (xa7Var == null || (message = xa7Var.k) == null || !(message.action instanceof tec)) ? false : true;
    }

    @Override // o61
    public final int a(int i, CharSequence charSequence) {
        int a;
        xa7 xa7Var = this.i;
        return (charSequence == null || xa7Var == null || xa7Var.D != 22 || xa7.E0(xa7Var.k) < 0 || (a = ym5.a(charSequence, this.g)) >= i || ((float) a) <= ((float) i) / 5.0f) ? i : a;
    }

    @Override // o61
    public final void l(CharSequence charSequence) {
        CharSequence charSequence2;
        CharSequence charSequence3;
        boolean z;
        CharSequence a0;
        ArrayList<TLRPC.VideoSize> arrayList;
        TLRPC.Photo photo;
        ArrayList<TLRPC.VideoSize> arrayList2;
        xa7 xa7Var = this.i;
        boolean Y = Y();
        int i = this.c;
        CharSequence charSequence4 = null;
        if (Y) {
            TLRPC.Message message = xa7Var.k;
            if (((tec) message.action).balance_too_low && !pe2.z(i, 24, xa7.E0(message))) {
                charSequence4 = ki6.M0(2131744604, null);
            }
            n(null, null, charSequence instanceof Spannable ? se2.k0(charSequence, (TextPaint) this.a.S("paintChatActionText3")) : charSequence, false, charSequence4, 11, null, this.n, false);
            return;
        }
        int i2 = xa7Var.D;
        if (i2 == 37) {
            TLRPC.Message message2 = xa7Var.k;
            mbc mbcVar = (mbc) message2.action;
            long n = fj3.n(message2.peer_id);
            boolean U = pe2.U(i, -n);
            boolean z2 = n > 0;
            String r = fj3.r(i, fj3.n(xa7Var.k.from_id));
            String r2 = fj3.r(i, -mbcVar.community_id);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) cr2.a(xa7Var, r2, r, U, z2));
            n(null, null, spannableStringBuilder, false, ki6.M0(2131749270, null), 11, null, this.n, true);
            return;
        }
        if (i2 == 21) {
            sec secVar = (sec) xa7Var.k.action;
            qzc b2 = gj7.w1(i).b2(Long.valueOf(xa7Var.b4() ? 0L : xa7.E0(xa7Var.k)));
            boolean z3 = secVar.video || !((photo = secVar.photo) == null || (arrayList2 = photo.video_sizes) == null || arrayList2.isEmpty());
            if (b2.id == b6f.h(i).n) {
                qzc b22 = gj7.w1(i).b2(Long.valueOf(xa7.E0(xa7Var.k)));
                a0 = z3 ? ki6.a0(null, null, 2131754537, b22.first_name) : ki6.a0(null, null, 2131754541, b22.first_name);
            } else {
                String str = b2.first_name;
                a0 = z3 ? ki6.a0(null, null, 2131754535, str) : ki6.a0(null, null, 2131754539, str);
            }
            n(null, null, a0, false, (secVar.video || !((arrayList = secVar.photo.video_sizes) == null || arrayList.isEmpty())) ? ki6.M0(2131742985, null) : ki6.M0(2131742993, null), 11, null, this.n, true);
            return;
        }
        if (i2 != 22) {
            if (xa7Var.L4()) {
                qzc b23 = gj7.w1(i).b2(Long.valueOf(xa7Var.k.media.user_id));
                n(null, null, b23.self ? nm.X2(ki6.a0(null, null, 2131743888, gj7.w1(i).b2(Long.valueOf(xa7.E0(xa7Var.k))).first_name)) : nm.X2(ki6.a0(null, null, 2131744064, b23.first_name)), false, ki6.M0(2131744065, null), 11, null, this.n, true);
                return;
            }
            return;
        }
        qzc b24 = gj7.w1(i).b2(Long.valueOf(xa7Var.b4() ? 0L : xa7.E0(xa7Var.k)));
        if (xa7.E0(xa7Var.k) < 0) {
            charSequence2 = xa7Var.v;
        } else {
            if (!xa7Var.b4() && xa7Var.l5() && xa7Var.f3()) {
                CharSequence charSequence5 = xa7Var.v;
                charSequence4 = ki6.M0(2131745850, null);
                charSequence3 = charSequence5;
                z = false;
                n(null, null, charSequence3, false, charSequence4, 11, null, this.n, z);
            }
            if (b24 == null || b24.id != b6f.h(i).n) {
                charSequence2 = xa7Var.v;
                charSequence4 = ki6.M0(2131742984, null);
            } else {
                charSequence2 = xa7Var.v;
            }
        }
        charSequence3 = charSequence2;
        z = true;
        n(null, null, charSequence3, false, charSequence4, 11, null, this.n, z);
    }

    @Override // o61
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
    @Override // o61
    public final boolean p(Canvas canvas, xa7 xa7Var, float f, float f2) {
        float f3;
        boolean z;
        int i;
        RadialProgress2 radialProgress2 = this.g0;
        us6 us6Var = radialProgress2.j;
        us6 us6Var2 = radialProgress2.i;
        if (xa7Var.D != 22) {
            return false;
        }
        if ((radialProgress2.c ? us6Var.b() : us6Var2.b()) == 1.0f && us6Var2.q == 4) {
            if (this.H != null) {
                V(canvas, f, f2);
            }
            return true;
        }
        if (this.i0 == null) {
            TextPaint textPaint = new TextPaint();
            this.h0 = textPaint;
            textPaint.setTextSize(nm.M(13.0f));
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
                u5f u5fVar = new u5f();
                u5fVar.r = true;
                z = true;
                u5fVar.a = this.a;
                u5fVar.n = false;
                spannableString.setSpan(u5fVar, 0, spannableString.length(), 33);
                spannableStringBuilder.replace(indexOf, i + indexOf, spannableString);
            } else {
                z = true;
            }
            TextPaint textPaint2 = this.h0;
            n61 n61Var = this.H;
            this.i0 = new StaticLayout(spannableStringBuilder, textPaint2, n61Var == null ? z : n61Var.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            f3 = 1.0f;
            z = true;
        }
        float W = W(xa7Var);
        StaticLayout staticLayout = this.k0;
        TextPaint textPaint3 = this.g;
        if (staticLayout == null || this.j0 != W) {
            this.j0 = W;
            String k = emb.k(new StringBuilder(), (int) (W * 100.0f), "%");
            n61 n61Var2 = this.H;
            this.k0 = new StaticLayout(k, textPaint3, n61Var2 == null ? z : n61Var2.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        }
        this.h0.setColor(textPaint3.getColor());
        if (us6Var2.q != 4) {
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
        float b = radialProgress2.c ? us6Var.b() : us6Var2.b();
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

    @Override // o61
    public final void q(Canvas canvas, xa7 xa7Var) {
        if (this.l0 == null) {
            if (!xa7Var.L4()) {
                super.q(canvas, xa7Var);
                return;
            }
            canvas.save();
            canvas.translate(-this.k, -this.l);
            qeb qebVar = this.a.L0;
            TLRPC.MessageMedia messageMedia = xa7Var.k.media;
            qebVar.d = messageMedia.storyItem;
            qebVar.c = messageMedia.id;
            teb.h(messageMedia.user_id, canvas, this.e, qebVar);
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

    @Override // o61
    public final void r(Canvas canvas, xa7 xa7Var) {
        if (xa7Var.D == 37) {
            ru3.a(canvas, aje.P0, this.u + nm.M(26.0f), this.v + nm.M(26.0f), nm.M(52.0f));
        }
        float f = this.u;
        float f2 = this.v;
        float f3 = this.w + f;
        float f4 = this.x + f2;
        RadialProgress2 radialProgress2 = this.g0;
        radialProgress2.a.set(f, f2, f3, f4);
        int i = xa7Var.D;
        if (i == 21) {
            ou5 ou5Var = (ou5) gj7.w1(this.c).t4.get(xa7Var.k.local_id);
            if (ou5Var != null) {
                radialProgress2.n(true, ou5Var.a0);
                radialProgress2.setCircleRadius(((int) (this.w * 0.5f)) + 1);
                radialProgress2.G = nm.M(24.0f);
                radialProgress2.f(aje.We, aje.Xe, aje.Ye, aje.Ze);
                if (ou5Var.a0 == 1.0f) {
                    radialProgress2.setIcon(4, true, true);
                } else {
                    radialProgress2.setIcon(3, true, true);
                }
            }
            radialProgress2.draw(canvas);
            return;
        }
        if (i == 22) {
            float W = W(xa7Var);
            radialProgress2.n(true, W);
            radialProgress2.setCircleRadius(nm.M(26.0f));
            radialProgress2.G = nm.M(24.0f);
            radialProgress2.f(aje.We, aje.Xe, aje.Ye, aje.Ze);
            if (W == 1.0f) {
                radialProgress2.setIcon(4, true, true);
            } else {
                radialProgress2.setIcon(3, true, true);
            }
            radialProgress2.draw(canvas);
        }
    }

    @Override // o61
    public final int t(xa7 xa7Var) {
        if (Y()) {
            return 0;
        }
        return nm.M(xa7Var.D == 37 ? 52.0f : 78.0f);
    }

    @Override // o61
    public final int u() {
        return X(37) ? nm.M(14.0f) : super.u();
    }

    @Override // o61
    public final float v() {
        if (X(37)) {
            return nm.M(2.0f);
        }
        return 0.0f;
    }

    @Override // o61
    public final float w(xa7 xa7Var) {
        return (nm.S1() || !Y()) ? 1.0f : 1.2f;
    }
}
