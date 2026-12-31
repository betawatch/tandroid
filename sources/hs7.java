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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hs7 extends d61 {
    public final RadialProgress2 g0;
    public TextPaint h0;
    public StaticLayout i0;
    public float j0;
    public StaticLayout k0;
    public Drawable l0;
    private Path m0;

    public hs7(qc2 qc2Var, int i, wue wueVar) {
        super(qc2Var, i, wueVar);
        this.g0 = new RadialProgress2(qc2Var, null);
    }

    @Override // d61
    public final boolean A() {
        return X(37);
    }

    @Override // d61
    public final boolean B() {
        return Y();
    }

    @Override // d61
    public final boolean E(float f, float f2) {
        if (this.g0.i.q == 4) {
            return (X(21) || X(22)) && this.s.contains(f, f2);
        }
        return false;
    }

    @Override // d61
    public final boolean F(z77 z77Var) {
        return true;
    }

    @Override // d61
    public final boolean G() {
        return X(22);
    }

    @Override // d61
    public final void I(z77 z77Var, tl1 tl1Var) {
        ha7 ha7Var;
        wk wkVar;
        if (tl1Var != null) {
            int i = z77Var.D;
            s82 s82Var = this.a;
            if (i == 37) {
                s82Var.playSoundEffect(0);
                e T = LaunchActivity.T();
                if (T != null) {
                    new fp2(T, ((mac) z77Var.k.action).community_id, null, null).show();
                    return;
                }
                return;
            }
            boolean Y = Y();
            int i2 = this.c;
            if (!Y || !((udc) z77Var.k.action).balance_too_low) {
                if (gg7.w1(i2).t4.get(z77Var.k.local_id) == null) {
                    if (this.O) {
                        tl1Var.p(s82Var);
                        return;
                    } else {
                        tl1Var.o0(s82Var);
                        return;
                    }
                }
                return;
            }
            s82Var.playSoundEffect(0);
            fac facVar = this.i.k;
            if (facVar != null) {
                b1d b1dVar = facVar.suggested_post;
                if (b1dVar != null) {
                    ha7Var = ha7.b(b1dVar);
                } else {
                    gac gacVar = facVar.action;
                    if (gacVar instanceof udc) {
                        ha7Var = new ha7(wk.m(((udc) gacVar).price), r1.schedule_date);
                    }
                }
                wkVar = ha7Var.a;
                if (wkVar == null && wkVar.a == xk.a) {
                    new c2b(s82Var.getContext(), this.d, ha7Var.a.a(), 13, xq4.h(i2, z77.E0(this.i.k)), null, z77.E0(this.i.k)).show();
                    return;
                }
            }
            ha7Var = null;
            wkVar = ha7Var.a;
            if (wkVar == null) {
            }
        }
    }

    @Override // d61
    public final boolean L() {
        return !Y();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bc  */
    @Override // d61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(z77 z77Var, boolean z) {
        TLRPC.PhotoSize photoSize;
        RadialProgress2 radialProgress2;
        boolean z2;
        float f;
        ibd ibdVar;
        gac gacVar;
        z77 z77Var2 = z77Var;
        s82 s82Var = this.a;
        nd0 nd0Var = s82Var.K0;
        if (z77Var2.D != 22) {
            this.l0 = null;
        }
        boolean M4 = z77Var2.M4();
        int i = this.c;
        ImageReceiver imageReceiver = this.e;
        if (M4) {
            s8d b2 = gg7.w1(i).b2(Long.valueOf(z77Var2.k.media.user_id));
            nd0Var.p(b2);
            e0d e0dVar = z77Var2.k.media.storyItem;
            if (e0dVar == null || !e0dVar.noforwards) {
                h9b.x(imageReceiver, e0dVar);
            } else {
                this.e.T(b2, nd0Var, null, true, 0, true);
            }
            imageReceiver.o0((int) (this.o / 2.0f));
            return;
        }
        int i2 = z77Var2.D;
        RadialProgress2 radialProgress22 = this.g0;
        if (i2 != 22) {
            if (i2 != 21) {
                if (i2 != 37) {
                    imageReceiver.y0 = true;
                    imageReceiver.k1 = null;
                    imageReceiver.e0(null);
                    return;
                }
                iqb O0 = gg7.w1(i).O0(Long.valueOf(((mac) z77Var2.k.action).community_id));
                imageReceiver.y0 = true;
                imageReceiver.k1 = null;
                imageReceiver.o0(pm.M(14.0f));
                imageReceiver.M(1);
                nd0Var.o(O0);
                imageReceiver.S(O0, new ff1(s82Var.getContext(), pm.M(14.0f)), O0);
                return;
            }
            imageReceiver.o0((int) (this.o / 2.0f));
            imageReceiver.y0 = true;
            imageReceiver.k1 = null;
            tdc tdcVar = (tdc) z77Var2.k.action;
            dbd z3 = le4.z(1000, tdcVar.photo.video_sizes);
            ArrayList<dbd> arrayList = tdcVar.photo.video_sizes;
            tq5 h = (arrayList == null || arrayList.isEmpty()) ? null : tq5.h(z3, tdcVar.photo);
            TLRPC.Photo photo = z77Var2.k.action.photo;
            if (z77Var2.I1 == null) {
                int size = z77Var2.p0.size();
                for (int i3 = 0; i3 < size; i3++) {
                    photoSize = (TLRPC.PhotoSize) z77Var2.p0.get(i3);
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                        break;
                    }
                }
            }
            photoSize = null;
            TLRPC.PhotoSize y = le4.y(z77Var2.p0, 1000, false, null, false);
            if (y != null) {
                ImageReceiver imageReceiver2 = this.e;
                if (z3 != null) {
                    z2 = false;
                    radialProgress2 = radialProgress22;
                    f = 1.0f;
                    imageReceiver2.W(h, "g", tq5.j(y, photo), "150_150", tq5.f(photoSize, z77Var2.n0), "50_50_b", z77Var2.I1, 0L, null, z77Var, 0);
                    z77Var2 = z77Var;
                } else {
                    radialProgress2 = radialProgress22;
                    z2 = false;
                    f = 1.0f;
                    imageReceiver2.X(tq5.j(y, photo), "150_150", tq5.f(photoSize, z77Var2.n0), "50_50_b", z77Var2.I1, 0L, null, z77Var2, 0);
                }
            } else {
                radialProgress2 = radialProgress22;
                z2 = false;
                f = 1.0f;
            }
            imageReceiver.y0 = z2;
            hr5 hr5Var = (hr5) gg7.w1(i).t4.get(z77Var2.k.local_id);
            if (hr5Var != null && hr5Var.a0 != f) {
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
        snb snbVar = z77Var2.L1;
        if (snbVar != null) {
            tnb tnbVar = snbVar.action;
            if (tnbVar instanceof kob) {
                ibdVar = ((kob) tnbVar).new_value;
                if (TextUtils.isEmpty(gf2.h(ibdVar))) {
                    wue wueVar = this.d;
                    boolean a = wueVar != null ? wueVar.a() : ave.I.o();
                    imageReceiver.f();
                    String h2 = gf2.h(ibdVar);
                    int i4 = ur8.F0;
                    e14 g = gf2.e(i).g(gwe.d(h2));
                    Drawable q0 = g == null ? ave.q0() : ur8.f(i, g, a);
                    this.l0 = q0;
                    if (q0 != null) {
                        q0.setCallback(s82Var);
                    }
                } else if (ibdVar != null) {
                    String str = ibdVar.uploadingImage;
                    if (str != null) {
                        this.e.X(tq5.g(str), "150_150_wallpaper" + ibdVar.id + p82.e(ibdVar.settings), null, null, p82.b(ibdVar), 0L, null, ibdVar, 1);
                        this.l0 = null;
                    } else {
                        TLObject tLObject = z77Var2.n0;
                        this.e.X(tq5.c(tLObject instanceof TLRPC.Document ? (TLRPC.Document) tLObject : ibdVar.document), "150_150_wallpaper" + ibdVar.id + p82.e(ibdVar.settings), null, null, p82.b(ibdVar), 0L, null, ibdVar, 1);
                        this.l0 = null;
                    }
                } else {
                    this.l0 = null;
                }
                imageReceiver.o0((int) (this.o / 2.0f));
                if (W(z77Var) == 1.0f) {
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
        fac facVar = z77Var2.k;
        ibdVar = (facVar == null || (gacVar = facVar.action) == null) ? null : gacVar.wallpaper;
        if (TextUtils.isEmpty(gf2.h(ibdVar))) {
        }
        imageReceiver.o0((int) (this.o / 2.0f));
        if (W(z77Var) == 1.0f) {
        }
    }

    @Override // d61
    public final boolean S() {
        return this.g0.i.q == 3;
    }

    @Override // d61
    public final void T(z77 z77Var) {
        if (z77Var.D == 37) {
            this.o = pm.M(52.0f);
        }
    }

    @Override // d61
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
        c61 c61Var = this.H;
        AtomicReference atomicReference = c61Var.g;
        StaticLayout staticLayout = c61Var.d;
        ArrayList arrayList = c61Var.f;
        s82 s82Var = this.a;
        ssa.g(s82Var, false, color, 0, atomicReference, 1, staticLayout, arrayList, canvas, false);
        c61 c61Var2 = this.H;
        pn.drawAnimatedEmojis(canvas, c61Var2.d, c61Var2.h, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, s82Var.K(textPaint.getColor()));
        canvas.restore();
    }

    public final float W(z77 z77Var) {
        gg7 w1;
        String str;
        if (z77Var == null) {
            return 1.0f;
        }
        try {
            if (z77Var.D == 22 && (str = (w1 = gg7.w1(this.c)).O2) != null && TextUtils.equals(z77Var.k.action.wallpaper.uploadingImage, str)) {
                return w1.P2.r;
            }
            return 1.0f;
        } catch (Exception e) {
            qe4.g(e, true);
            return 1.0f;
        }
    }

    public final boolean X(int i) {
        z77 z77Var = this.i;
        return z77Var != null && z77Var.D == i;
    }

    public final boolean Y() {
        fac facVar;
        z77 z77Var = this.i;
        return (z77Var == null || (facVar = z77Var.k) == null || !(facVar.action instanceof udc)) ? false : true;
    }

    @Override // d61
    public final int a(int i, CharSequence charSequence) {
        int a;
        z77 z77Var = this.i;
        return (charSequence == null || z77Var == null || z77Var.D != 22 || z77.E0(z77Var.k) < 0 || (a = wj5.a(charSequence, this.g)) >= i || ((float) a) <= ((float) i) / 5.0f) ? i : a;
    }

    @Override // d61
    public final void l(CharSequence charSequence) {
        CharSequence charSequence2;
        CharSequence charSequence3;
        boolean z;
        CharSequence a0;
        ArrayList<dbd> arrayList;
        TLRPC.Photo photo;
        ArrayList<dbd> arrayList2;
        z77 z77Var = this.i;
        boolean Y = Y();
        int i = this.c;
        CharSequence charSequence4 = null;
        if (Y) {
            fac facVar = z77Var.k;
            if (((udc) facVar.action).balance_too_low && !gd2.z(i, 24, z77.E0(facVar))) {
                charSequence4 = rf6.M0(2131744569, null);
            }
            n(null, null, charSequence instanceof Spannable ? jd2.i0(charSequence, (TextPaint) this.a.P("paintChatActionText3")) : charSequence, false, charSequence4, 11, null, this.n, false);
            return;
        }
        int i2 = z77Var.D;
        if (i2 == 37) {
            fac facVar2 = z77Var.k;
            mac macVar = (mac) facVar2.action;
            long n = nth.n(facVar2.peer_id);
            boolean U = gd2.U(i, -n);
            boolean z2 = n > 0;
            String r = nth.r(i, nth.n(z77Var.k.from_id));
            String r2 = nth.r(i, -macVar.community_id);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) qoh.a(z77Var, r2, r, U, z2));
            n(null, null, spannableStringBuilder, false, rf6.M0(2131749270, null), 11, null, this.n, true);
            return;
        }
        if (i2 == 21) {
            tdc tdcVar = (tdc) z77Var.k.action;
            s8d b2 = gg7.w1(i).b2(Long.valueOf(z77Var.c4() ? 0L : z77.E0(z77Var.k)));
            boolean z3 = tdcVar.video || !((photo = tdcVar.photo) == null || (arrayList2 = photo.video_sizes) == null || arrayList2.isEmpty());
            if (b2.id == zhf.h(i).n) {
                s8d b22 = gg7.w1(i).b2(Long.valueOf(z77.E0(z77Var.k)));
                a0 = z3 ? rf6.a0(null, null, 2131754537, b22.first_name) : rf6.a0(null, null, 2131754541, b22.first_name);
            } else {
                String str = b2.first_name;
                a0 = z3 ? rf6.a0(null, null, 2131754535, str) : rf6.a0(null, null, 2131754539, str);
            }
            n(null, null, a0, false, (tdcVar.video || !((arrayList = tdcVar.photo.video_sizes) == null || arrayList.isEmpty())) ? rf6.M0(2131742948, null) : rf6.M0(2131742956, null), 11, null, this.n, true);
            return;
        }
        if (i2 != 22) {
            if (z77Var.M4()) {
                s8d b23 = gg7.w1(i).b2(Long.valueOf(z77Var.k.media.user_id));
                n(null, null, b23.self ? pm.X2(rf6.a0(null, null, 2131743852, gg7.w1(i).b2(Long.valueOf(z77.E0(z77Var.k))).first_name)) : pm.X2(rf6.a0(null, null, 2131744028, b23.first_name)), false, rf6.M0(2131744029, null), 11, null, this.n, true);
                return;
            }
            return;
        }
        s8d b24 = gg7.w1(i).b2(Long.valueOf(z77Var.c4() ? 0L : z77.E0(z77Var.k)));
        if (z77.E0(z77Var.k) < 0) {
            charSequence2 = z77Var.v;
        } else {
            if (!z77Var.c4() && z77Var.m5() && z77Var.g3()) {
                CharSequence charSequence5 = z77Var.v;
                charSequence4 = rf6.M0(2131745817, null);
                charSequence3 = charSequence5;
                z = false;
                n(null, null, charSequence3, false, charSequence4, 11, null, this.n, z);
            }
            if (b24 == null || b24.id != zhf.h(i).n) {
                charSequence2 = z77Var.v;
                charSequence4 = rf6.M0(2131742947, null);
            } else {
                charSequence2 = z77Var.v;
            }
        }
        charSequence3 = charSequence2;
        z = true;
        n(null, null, charSequence3, false, charSequence4, 11, null, this.n, z);
    }

    @Override // d61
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
    @Override // d61
    public final boolean p(Canvas canvas, z77 z77Var, float f, float f2) {
        float f3;
        boolean z;
        int i;
        RadialProgress2 radialProgress2 = this.g0;
        fq6 fq6Var = radialProgress2.j;
        fq6 fq6Var2 = radialProgress2.i;
        if (z77Var.D != 22) {
            return false;
        }
        if ((radialProgress2.c ? fq6Var.b() : fq6Var2.b()) == 1.0f && fq6Var2.q == 4) {
            if (this.H != null) {
                V(canvas, f, f2);
            }
            return true;
        }
        if (this.i0 == null) {
            TextPaint textPaint = new TextPaint();
            this.h0 = textPaint;
            textPaint.setTextSize(pm.M(13.0f));
            ?? spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131754551, null));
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
                qhf qhfVar = new qhf();
                qhfVar.r = true;
                z = true;
                qhfVar.a = this.a;
                qhfVar.n = false;
                spannableString.setSpan(qhfVar, 0, spannableString.length(), 33);
                spannableStringBuilder.replace(indexOf, i + indexOf, spannableString);
            } else {
                z = true;
            }
            TextPaint textPaint2 = this.h0;
            c61 c61Var = this.H;
            this.i0 = new StaticLayout(spannableStringBuilder, textPaint2, c61Var == null ? z : c61Var.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            f3 = 1.0f;
            z = true;
        }
        float W = W(z77Var);
        StaticLayout staticLayout = this.k0;
        TextPaint textPaint3 = this.g;
        if (staticLayout == null || this.j0 != W) {
            this.j0 = W;
            String l = loa.l(new StringBuilder(), (int) (W * 100.0f), "%");
            c61 c61Var2 = this.H;
            this.k0 = new StaticLayout(l, textPaint3, c61Var2 == null ? z : c61Var2.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        }
        this.h0.setColor(textPaint3.getColor());
        if (fq6Var2.q != 4) {
            canvas.save();
            canvas.translate((this.n - this.i0.getWidth()) / 2.0f, 0.0f);
            this.i0.draw(canvas);
            canvas.restore();
            canvas.save();
            canvas.translate((this.n - this.k0.getWidth()) / 2.0f, pm.M(4.0f) + this.i0.getHeight());
            this.k0.draw(canvas);
            canvas.restore();
            return z;
        }
        float b = radialProgress2.c ? fq6Var.b() : fq6Var2.b();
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
        canvas.translate(0.0f, pm.M(4.0f) + this.i0.getHeight());
        canvas.scale(f6, f6, this.n / 2.0f, this.k0.getHeight() / 2.0f);
        canvas.translate((this.n - this.k0.getWidth()) / 2.0f, 0.0f);
        this.k0.draw(canvas);
        canvas.restore();
        textPaint3.setColor(color);
        textPaint3.linkColor = color;
        return z;
    }

    @Override // d61
    public final void q(Canvas canvas, z77 z77Var) {
        if (this.l0 == null) {
            if (!z77Var.M4()) {
                super.q(canvas, z77Var);
                return;
            }
            canvas.save();
            canvas.translate(-this.k, -this.l);
            f9b f9bVar = this.a.L0;
            mfc mfcVar = z77Var.k.media;
            f9bVar.d = mfcVar.storyItem;
            f9bVar.c = mfcVar.id;
            h9b.h(mfcVar.user_id, canvas, this.e, f9bVar);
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

    @Override // d61
    public final void r(Canvas canvas, z77 z77Var) {
        if (z77Var.D == 37) {
            ct3.a(canvas, ave.P0, this.u + pm.M(26.0f), this.v + pm.M(26.0f), pm.M(52.0f));
        }
        float f = this.u;
        float f2 = this.v;
        float f3 = this.w + f;
        float f4 = this.x + f2;
        RadialProgress2 radialProgress2 = this.g0;
        radialProgress2.a.set(f, f2, f3, f4);
        int i = z77Var.D;
        if (i == 21) {
            hr5 hr5Var = (hr5) gg7.w1(this.c).t4.get(z77Var.k.local_id);
            if (hr5Var != null) {
                radialProgress2.n(true, hr5Var.a0);
                radialProgress2.setCircleRadius(((int) (this.w * 0.5f)) + 1);
                radialProgress2.G = pm.M(24.0f);
                radialProgress2.f(ave.We, ave.Xe, ave.Ye, ave.Ze);
                if (hr5Var.a0 == 1.0f) {
                    radialProgress2.setIcon(4, true, true);
                } else {
                    radialProgress2.setIcon(3, true, true);
                }
            }
            radialProgress2.draw(canvas);
            return;
        }
        if (i == 22) {
            float W = W(z77Var);
            radialProgress2.n(true, W);
            radialProgress2.setCircleRadius(pm.M(26.0f));
            radialProgress2.G = pm.M(24.0f);
            radialProgress2.f(ave.We, ave.Xe, ave.Ye, ave.Ze);
            if (W == 1.0f) {
                radialProgress2.setIcon(4, true, true);
            } else {
                radialProgress2.setIcon(3, true, true);
            }
            radialProgress2.draw(canvas);
        }
    }

    @Override // d61
    public final int t(z77 z77Var) {
        if (Y()) {
            return 0;
        }
        return pm.M(z77Var.D == 37 ? 52.0f : 78.0f);
    }

    @Override // d61
    public final int u() {
        return X(37) ? pm.M(14.0f) : super.u();
    }

    @Override // d61
    public final float v() {
        if (X(37)) {
            return pm.M(2.0f);
        }
        return 0.0f;
    }

    @Override // d61
    public final float w(z77 z77Var) {
        return (pm.S1() || !Y()) ? 1.0f : 1.2f;
    }
}
