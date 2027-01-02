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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tp7 extends x51 {
    public final RadialProgress2 g0;
    public TextPaint h0;
    public StaticLayout i0;
    public float j0;
    public StaticLayout k0;
    public Drawable l0;
    private Path m0;

    public tp7(wb2 wb2Var, int i, ave aveVar) {
        super(wb2Var, i, aveVar);
        this.g0 = new RadialProgress2(wb2Var, null);
    }

    @Override // x51
    public final boolean A() {
        return X(37);
    }

    @Override // x51
    public final boolean B() {
        return Y();
    }

    @Override // x51
    public final boolean E(float f, float f2) {
        if (this.g0.i.q == 4) {
            return (X(21) || X(22)) && this.s.contains(f, f2);
        }
        return false;
    }

    @Override // x51
    public final boolean F(n57 n57Var) {
        return true;
    }

    @Override // x51
    public final boolean G() {
        return X(22);
    }

    @Override // x51
    public final void I(n57 n57Var, ml1 ml1Var) {
        s77 s77Var;
        wk wkVar;
        if (ml1Var != null) {
            int i = n57Var.D;
            b82 b82Var = this.a;
            if (i == 37) {
                b82Var.playSoundEffect(0);
                e T = LaunchActivity.T();
                if (T != null) {
                    new jo2(T, ((h9c) n57Var.k.action).community_id, null, null).show();
                    return;
                }
                return;
            }
            boolean Y = Y();
            int i2 = this.c;
            if (!Y || !((lcc) n57Var.k.action).balance_too_low) {
                if (rd7.w1(i2).t4.get(n57Var.k.local_id) == null) {
                    if (this.O) {
                        ml1Var.u(b82Var);
                        return;
                    } else {
                        ml1Var.R(b82Var);
                        return;
                    }
                }
                return;
            }
            b82Var.playSoundEffect(0);
            a9c a9cVar = this.i.k;
            if (a9cVar != null) {
                g1d g1dVar = a9cVar.suggested_post;
                if (g1dVar != null) {
                    s77Var = s77.b(g1dVar);
                } else {
                    b9c b9cVar = a9cVar.action;
                    if (b9cVar instanceof lcc) {
                        s77Var = new s77(wk.m(((lcc) b9cVar).price), r1.schedule_date);
                    }
                }
                wkVar = s77Var.a;
                if (wkVar == null && wkVar.a == xk.a) {
                    new dxa(b82Var.getContext(), this.d, s77Var.a.a(), 13, dp4.h(i2, n57.E0(this.i.k)), null, n57.E0(this.i.k)).show();
                    return;
                }
            }
            s77Var = null;
            wkVar = s77Var.a;
            if (wkVar == null) {
            }
        }
    }

    @Override // x51
    public final boolean L() {
        return !Y();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bc  */
    @Override // x51
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(n57 n57Var, boolean z) {
        qnc qncVar;
        RadialProgress2 radialProgress2;
        boolean z2;
        float f;
        mbd mbdVar;
        b9c b9cVar;
        n57 n57Var2 = n57Var;
        b82 b82Var = this.a;
        md0 md0Var = b82Var.K0;
        if (n57Var2.D != 22) {
            this.l0 = null;
        }
        boolean M4 = n57Var2.M4();
        int i = this.c;
        ImageReceiver imageReceiver = this.e;
        if (M4) {
            w8d b2 = rd7.w1(i).b2(Long.valueOf(n57Var2.k.media.user_id));
            md0Var.p(b2);
            i0d i0dVar = n57Var2.k.media.storyItem;
            if (i0dVar == null || !i0dVar.noforwards) {
                c4b.x(imageReceiver, i0dVar);
            } else {
                this.e.T(b2, md0Var, null, true, 0, true);
            }
            imageReceiver.o0((int) (this.o / 2.0f));
            return;
        }
        int i2 = n57Var2.D;
        RadialProgress2 radialProgress22 = this.g0;
        if (i2 != 22) {
            if (i2 != 21) {
                if (i2 != 37) {
                    imageReceiver.y0 = true;
                    imageReceiver.k1 = null;
                    imageReceiver.e0(null);
                    return;
                }
                jlb O0 = rd7.w1(i).O0(Long.valueOf(((h9c) n57Var2.k.action).community_id));
                imageReceiver.y0 = true;
                imageReceiver.k1 = null;
                imageReceiver.o0(pm.M(14.0f));
                imageReceiver.M(1);
                md0Var.o(O0);
                imageReceiver.S(O0, new ze1(b82Var.getContext(), pm.M(14.0f)), O0);
                return;
            }
            imageReceiver.o0((int) (this.o / 2.0f));
            imageReceiver.y0 = true;
            imageReceiver.k1 = null;
            kcc kccVar = (kcc) n57Var2.k.action;
            hbd z3 = sc4.z(1000, kccVar.photo.video_sizes);
            ArrayList<hbd> arrayList = kccVar.photo.video_sizes;
            vo5 i3 = (arrayList == null || arrayList.isEmpty()) ? null : vo5.i(z3, kccVar.photo);
            TLRPC.Photo photo = n57Var2.k.action.photo;
            if (n57Var2.I1 == null) {
                int size = n57Var2.p0.size();
                for (int i4 = 0; i4 < size; i4++) {
                    qncVar = (qnc) n57Var2.p0.get(i4);
                    if (qncVar instanceof znc) {
                        break;
                    }
                }
            }
            qncVar = null;
            qnc y = sc4.y(n57Var2.p0, 1000, false, null, false);
            if (y != null) {
                ImageReceiver imageReceiver2 = this.e;
                if (z3 != null) {
                    z2 = false;
                    radialProgress2 = radialProgress22;
                    f = 1.0f;
                    imageReceiver2.W(i3, "g", vo5.h(y, photo), "150_150", vo5.f(qncVar, n57Var2.n0), "50_50_b", n57Var2.I1, 0L, null, n57Var, 0);
                    n57Var2 = n57Var;
                } else {
                    radialProgress2 = radialProgress22;
                    z2 = false;
                    f = 1.0f;
                    imageReceiver2.X(vo5.h(y, photo), "150_150", vo5.f(qncVar, n57Var2.n0), "50_50_b", n57Var2.I1, 0L, null, n57Var2, 0);
                }
            } else {
                radialProgress2 = radialProgress22;
                z2 = false;
                f = 1.0f;
            }
            imageReceiver.y0 = z2;
            jp5 jp5Var = (jp5) rd7.w1(i).t4.get(n57Var2.k.local_id);
            if (jp5Var != null && jp5Var.a0 != f) {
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
        rib ribVar = n57Var2.L1;
        if (ribVar != null) {
            sib sibVar = ribVar.action;
            if (sibVar instanceof jjb) {
                mbdVar = ((jjb) sibVar).new_value;
                if (TextUtils.isEmpty(le2.h(mbdVar))) {
                    ave aveVar = this.d;
                    boolean a = aveVar != null ? aveVar.a() : eve.I.o();
                    imageReceiver.f();
                    String h = le2.h(mbdVar);
                    int i5 = ro8.F0;
                    oz3 g = le2.e(i).g(kwe.d(h));
                    Drawable q0 = g == null ? eve.q0() : ro8.f(i, g, a);
                    this.l0 = q0;
                    if (q0 != null) {
                        q0.setCallback(b82Var);
                    }
                } else if (mbdVar != null) {
                    String str = mbdVar.uploadingImage;
                    if (str != null) {
                        this.e.X(vo5.g(str), "150_150_wallpaper" + mbdVar.id + y72.e(mbdVar.settings), null, null, y72.b(mbdVar), 0L, null, mbdVar, 1);
                        this.l0 = null;
                    } else {
                        TLObject tLObject = n57Var2.n0;
                        this.e.X(vo5.b(tLObject instanceof dsb ? (dsb) tLObject : mbdVar.document), "150_150_wallpaper" + mbdVar.id + y72.e(mbdVar.settings), null, null, y72.b(mbdVar), 0L, null, mbdVar, 1);
                        this.l0 = null;
                    }
                } else {
                    this.l0 = null;
                }
                imageReceiver.o0((int) (this.o / 2.0f));
                if (W(n57Var) == 1.0f) {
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
        a9c a9cVar = n57Var2.k;
        mbdVar = (a9cVar == null || (b9cVar = a9cVar.action) == null) ? null : b9cVar.wallpaper;
        if (TextUtils.isEmpty(le2.h(mbdVar))) {
        }
        imageReceiver.o0((int) (this.o / 2.0f));
        if (W(n57Var) == 1.0f) {
        }
    }

    @Override // x51
    public final boolean S() {
        return this.g0.i.q == 3;
    }

    @Override // x51
    public final void T(n57 n57Var) {
        if (n57Var.D == 37) {
            this.o = pm.M(52.0f);
        }
    }

    @Override // x51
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
        w51 w51Var = this.H;
        AtomicReference atomicReference = w51Var.g;
        StaticLayout staticLayout = w51Var.d;
        ArrayList arrayList = w51Var.f;
        b82 b82Var = this.a;
        wna.g(b82Var, false, color, 0, atomicReference, 1, staticLayout, arrayList, canvas, false);
        w51 w51Var2 = this.H;
        pn.drawAnimatedEmojis(canvas, w51Var2.d, w51Var2.h, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, b82Var.J(textPaint.getColor()));
        canvas.restore();
    }

    public final float W(n57 n57Var) {
        rd7 w1;
        String str;
        if (n57Var == null) {
            return 1.0f;
        }
        try {
            if (n57Var.D == 22 && (str = (w1 = rd7.w1(this.c)).O2) != null && TextUtils.equals(n57Var.k.action.wallpaper.uploadingImage, str)) {
                return w1.P2.r;
            }
            return 1.0f;
        } catch (Exception e) {
            xc4.g(e, true);
            return 1.0f;
        }
    }

    public final boolean X(int i) {
        n57 n57Var = this.i;
        return n57Var != null && n57Var.D == i;
    }

    public final boolean Y() {
        a9c a9cVar;
        n57 n57Var = this.i;
        return (n57Var == null || (a9cVar = n57Var.k) == null || !(a9cVar.action instanceof lcc)) ? false : true;
    }

    @Override // x51
    public final int a(int i, CharSequence charSequence) {
        int a;
        n57 n57Var = this.i;
        return (charSequence == null || n57Var == null || n57Var.D != 22 || n57.E0(n57Var.k) < 0 || (a = yh5.a(charSequence, this.g)) >= i || ((float) a) <= ((float) i) / 5.0f) ? i : a;
    }

    @Override // x51
    public final void l(CharSequence charSequence) {
        CharSequence charSequence2;
        CharSequence charSequence3;
        boolean z;
        CharSequence a0;
        ArrayList<hbd> arrayList;
        TLRPC.Photo photo;
        ArrayList<hbd> arrayList2;
        n57 n57Var = this.i;
        boolean Y = Y();
        int i = this.c;
        CharSequence charSequence4 = null;
        if (Y) {
            a9c a9cVar = n57Var.k;
            if (((lcc) a9cVar.action).balance_too_low && !lc2.z(i, 24, n57.E0(a9cVar))) {
                charSequence4 = md6.M0(2131744568, null);
            }
            n(null, null, charSequence instanceof Spannable ? oc2.i0(charSequence, (TextPaint) this.a.P("paintChatActionText3")) : charSequence, false, charSequence4, 11, null, this.n, false);
            return;
        }
        int i2 = n57Var.D;
        if (i2 == 37) {
            a9c a9cVar2 = n57Var.k;
            h9c h9cVar = (h9c) a9cVar2.action;
            long n = pth.n(a9cVar2.peer_id);
            boolean U = lc2.U(i, -n);
            boolean z2 = n > 0;
            String r = pth.r(i, pth.n(n57Var.k.from_id));
            String r2 = pth.r(i, -h9cVar.community_id);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) noh.a(n57Var, r2, r, U, z2));
            n(null, null, spannableStringBuilder, false, md6.M0(2131749270, null), 11, null, this.n, true);
            return;
        }
        if (i2 == 21) {
            kcc kccVar = (kcc) n57Var.k.action;
            w8d b2 = rd7.w1(i).b2(Long.valueOf(n57Var.c4() ? 0L : n57.E0(n57Var.k)));
            boolean z3 = kccVar.video || !((photo = kccVar.photo) == null || (arrayList2 = photo.video_sizes) == null || arrayList2.isEmpty());
            if (b2.id == yhf.h(i).n) {
                w8d b22 = rd7.w1(i).b2(Long.valueOf(n57.E0(n57Var.k)));
                a0 = z3 ? md6.a0(null, null, 2131754537, b22.first_name) : md6.a0(null, null, 2131754541, b22.first_name);
            } else {
                String str = b2.first_name;
                a0 = z3 ? md6.a0(null, null, 2131754535, str) : md6.a0(null, null, 2131754539, str);
            }
            n(null, null, a0, false, (kccVar.video || !((arrayList = kccVar.photo.video_sizes) == null || arrayList.isEmpty())) ? md6.M0(2131742886, null) : md6.M0(2131742894, null), 11, null, this.n, true);
            return;
        }
        if (i2 != 22) {
            if (n57Var.M4()) {
                w8d b23 = rd7.w1(i).b2(Long.valueOf(n57Var.k.media.user_id));
                n(null, null, b23.self ? pm.X2(md6.a0(null, null, 2131743790, rd7.w1(i).b2(Long.valueOf(n57.E0(n57Var.k))).first_name)) : pm.X2(md6.a0(null, null, 2131743993, b23.first_name)), false, md6.M0(2131743994, null), 11, null, this.n, true);
                return;
            }
            return;
        }
        w8d b24 = rd7.w1(i).b2(Long.valueOf(n57Var.c4() ? 0L : n57.E0(n57Var.k)));
        if (n57.E0(n57Var.k) < 0) {
            charSequence2 = n57Var.v;
        } else {
            if (!n57Var.c4() && n57Var.m5() && n57Var.g3()) {
                CharSequence charSequence5 = n57Var.v;
                charSequence4 = md6.M0(2131745817, null);
                charSequence3 = charSequence5;
                z = false;
                n(null, null, charSequence3, false, charSequence4, 11, null, this.n, z);
            }
            if (b24 == null || b24.id != yhf.h(i).n) {
                charSequence2 = n57Var.v;
                charSequence4 = md6.M0(2131742885, null);
            } else {
                charSequence2 = n57Var.v;
            }
        }
        charSequence3 = charSequence2;
        z = true;
        n(null, null, charSequence3, false, charSequence4, 11, null, this.n, z);
    }

    @Override // x51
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
    @Override // x51
    public final boolean p(Canvas canvas, n57 n57Var, float f, float f2) {
        float f3;
        boolean z;
        int i;
        RadialProgress2 radialProgress2 = this.g0;
        zn6 zn6Var = radialProgress2.j;
        zn6 zn6Var2 = radialProgress2.i;
        if (n57Var.D != 22) {
            return false;
        }
        if ((radialProgress2.c ? zn6Var.b() : zn6Var2.b()) == 1.0f && zn6Var2.q == 4) {
            if (this.H != null) {
                V(canvas, f, f2);
            }
            return true;
        }
        if (this.i0 == null) {
            TextPaint textPaint = new TextPaint();
            this.h0 = textPaint;
            textPaint.setTextSize(pm.M(13.0f));
            ?? spannableStringBuilder = new SpannableStringBuilder(md6.M0(2131754551, null));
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
                phf phfVar = new phf();
                phfVar.r = true;
                z = true;
                phfVar.a = this.a;
                phfVar.n = false;
                spannableString.setSpan(phfVar, 0, spannableString.length(), 33);
                spannableStringBuilder.replace(indexOf, i + indexOf, spannableString);
            } else {
                z = true;
            }
            TextPaint textPaint2 = this.h0;
            w51 w51Var = this.H;
            this.i0 = new StaticLayout(spannableStringBuilder, textPaint2, w51Var == null ? z : w51Var.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            f3 = 1.0f;
            z = true;
        }
        float W = W(n57Var);
        StaticLayout staticLayout = this.k0;
        TextPaint textPaint3 = this.g;
        if (staticLayout == null || this.j0 != W) {
            this.j0 = W;
            String k = dja.k(new StringBuilder(), (int) (W * 100.0f), "%");
            w51 w51Var2 = this.H;
            this.k0 = new StaticLayout(k, textPaint3, w51Var2 == null ? z : w51Var2.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        }
        this.h0.setColor(textPaint3.getColor());
        if (zn6Var2.q != 4) {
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
        float b = radialProgress2.c ? zn6Var.b() : zn6Var2.b();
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

    @Override // x51
    public final void q(Canvas canvas, n57 n57Var) {
        if (this.l0 == null) {
            if (!n57Var.M4()) {
                super.q(canvas, n57Var);
                return;
            }
            canvas.save();
            canvas.translate(-this.k, -this.l);
            a4b a4bVar = this.a.L0;
            fec fecVar = n57Var.k.media;
            a4bVar.d = fecVar.storyItem;
            a4bVar.c = fecVar.id;
            c4b.h(fecVar.user_id, canvas, this.e, a4bVar);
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

    @Override // x51
    public final void r(Canvas canvas, n57 n57Var) {
        if (n57Var.D == 37) {
            sr3.a(canvas, eve.P0, this.u + pm.M(26.0f), this.v + pm.M(26.0f), pm.M(52.0f));
        }
        float f = this.u;
        float f2 = this.v;
        float f3 = this.w + f;
        float f4 = this.x + f2;
        RadialProgress2 radialProgress2 = this.g0;
        radialProgress2.a.set(f, f2, f3, f4);
        int i = n57Var.D;
        if (i == 21) {
            jp5 jp5Var = (jp5) rd7.w1(this.c).t4.get(n57Var.k.local_id);
            if (jp5Var != null) {
                radialProgress2.n(true, jp5Var.a0);
                radialProgress2.setCircleRadius(((int) (this.w * 0.5f)) + 1);
                radialProgress2.G = pm.M(24.0f);
                radialProgress2.f(eve.We, eve.Xe, eve.Ye, eve.Ze);
                if (jp5Var.a0 == 1.0f) {
                    radialProgress2.setIcon(4, true, true);
                } else {
                    radialProgress2.setIcon(3, true, true);
                }
            }
            radialProgress2.draw(canvas);
            return;
        }
        if (i == 22) {
            float W = W(n57Var);
            radialProgress2.n(true, W);
            radialProgress2.setCircleRadius(pm.M(26.0f));
            radialProgress2.G = pm.M(24.0f);
            radialProgress2.f(eve.We, eve.Xe, eve.Ye, eve.Ze);
            if (W == 1.0f) {
                radialProgress2.setIcon(4, true, true);
            } else {
                radialProgress2.setIcon(3, true, true);
            }
            radialProgress2.draw(canvas);
        }
    }

    @Override // x51
    public final int t(n57 n57Var) {
        if (Y()) {
            return 0;
        }
        return pm.M(n57Var.D == 37 ? 52.0f : 78.0f);
    }

    @Override // x51
    public final int u() {
        return X(37) ? pm.M(14.0f) : super.u();
    }

    @Override // x51
    public final float v() {
        if (X(37)) {
            return pm.M(2.0f);
        }
        return 0.0f;
    }

    @Override // x51
    public final float w(n57 n57Var) {
        return (pm.S1() || !Y()) ? 1.0f : 1.2f;
    }
}
