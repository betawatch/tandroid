// default package

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Arrays;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class rz4 extends ly0 {
    public qz4 A1;
    public boolean B1;
    public final t0b h1;
    public final n1d i1;
    public final d35 j1;
    public final jm0 k1;
    public final pb2 l1;
    public final n9d m1;
    public final nz4 n1;
    public final FrameLayout o1;
    public final ei2 p1;
    public final TextView q1;
    public final vn r1;
    public final ImageView s1;
    public final Drawable t1;
    public final int u1;
    public int v1;
    public boolean w1;
    public final pz4 x1;
    public final TL_stars.TL_starGiftUnique y1;
    public final long z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rz4(Context context, stb stbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super((stb) null, context, true, true);
        cw1 cw1Var;
        final byte b = 1;
        this.i1 = new n1d();
        final byte b2 = 0;
        n9d n9dVar = new n9d(new kz4(this, b2));
        this.m1 = n9dVar;
        pl.T(getWindow());
        this.y1 = tL_starGiftUnique;
        this.z1 = j;
        this.u1 = ah7.s1(this.a).n4.O1.f();
        d35 d35Var = new d35();
        this.j1 = d35Var;
        jm0 jm0Var = new jm0(d35Var, d35Var, d35Var);
        this.k1 = jm0Var;
        mz4 mz4Var = new mz4(this, context);
        this.b = mz4Var;
        int i = this.s0;
        mz4Var.setPadding(i, 0, i, 0);
        zoc zocVar = new zoc(this.b);
        ViewGroup viewGroup = this.b;
        jm0Var.h = zocVar;
        jm0Var.i = viewGroup;
        b8d b8dVar = new b8d(this.c);
        ViewGroup viewGroup2 = this.b;
        n9dVar.E = b8dVar;
        n9dVar.F = viewGroup2;
        b8dVar.d.add(n9dVar);
        Drawable d = tr8.d(null, this.a, j, wtb.I.o());
        this.t1 = d;
        mz4Var.W(d);
        t0b t0bVar = new t0b(this.a, stbVar, context);
        this.h1 = t0bVar;
        t0bVar.a(tL_starGiftUnique, ygc.h(this.a).e(), null, qf6.M0(2131749682, null), false);
        t0bVar.setPadding(0, pl.M(4.0f), 0, pl.M(4.0f));
        t0bVar.setLayoutBackground(new uz9(t0bVar, this.b, pl.M(18.0f), z0("paintChatActionBackground")));
        mz4Var.addView(t0bVar, sye.e(-2, -2, 48));
        pb2 pb2Var = new pb2(context);
        this.l1 = pb2Var;
        pb2Var.setClipChildren(false);
        pb2Var.setWindowInsetsProvider(n9dVar);
        pb2Var.setInputIslandBubbleDrawable(jm0Var.c(pb2Var, h0e.b(stbVar), false));
        pb2Var.setUnderKeyboardBackgroundDrawable(jm0Var.c(pb2Var, h0e.b(stbVar), false));
        FrameLayout inputIslandBubbleContainer = pb2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = pb2Var.getInAppKeyboardBubbleContainer();
        nz4 nz4Var = new nz4(this, pl.v0(), mz4Var);
        this.n1 = nz4Var;
        nz4Var.setInAppInsetsController(n9dVar);
        nz4Var.setOverrideHint(qf6.M0(2131749687, null));
        nz4Var.j6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        nz4Var.i6 = false;
        nz4Var.X2 = !pl.E && ((cw1Var = nz4Var.E3) == null || !cw1Var.isInBubbleMode());
        nz4Var.F1(false, false, false);
        nz4Var.Q1(true, false);
        nz4Var.o2.setPadding(0, pl.M(1.0f), pl.M(20.0f), 0);
        nz4Var.getSendButton().setAlpha(0.0f);
        nz4Var.getEditField().setMaxLines(3);
        nz4Var.setCustomWindowView(this.c);
        nz4Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(nz4Var, sye.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(pb2Var.getFadeView(), sye.c(-1.0f, -1));
        this.b.addView(pb2Var, sye.c(-1.0f, -1));
        nz4Var.setDelegate(new oz4(this, tL_starGiftUnique));
        wy1 wy1Var = nz4Var.F0;
        cx1 cx1Var = new cx1(b2);
        InputFilter[] filters = wy1Var.getFilters();
        if (filters == null) {
            wy1Var.setFilters(new InputFilter[]{cx1Var});
        } else {
            InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
            inputFilterArr[filters.length] = cx1Var;
            wy1Var.setFilters(inputFilterArr);
        }
        vn vnVar = new vn(context, false, false, false);
        this.r1 = vnVar;
        vnVar.setAllowCancel(true);
        vnVar.setScaleProperty(0.6f);
        vnVar.setVisibility(8);
        vnVar.setTextSize(pl.M(15.0f));
        uub.U(vnVar, wtb.y6, stbVar);
        vnVar.setTypeface(pl.o());
        vnVar.setGravity(17);
        this.b.addView(vnVar, sye.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        pz4 pz4Var = new pz4(R.drawable.send_plane_24, stbVar, context, false);
        this.x1 = pz4Var;
        int M = pl.M(38.0f);
        int M2 = pl.M(38.0f);
        pz4Var.L = M;
        pz4Var.M = M2;
        float M3 = pl.M(6.0f);
        float M4 = pl.M(8.0f);
        pz4Var.P = M3;
        pz4Var.Q = M4;
        pz4Var.t0 = true;
        this.b.addView(pz4Var, sye.e(es7.u1, 50, 85));
        pz4Var.setScrimViewBackgroundColor(wtb.v0(wtb.d6, this.H0));
        pz4Var.setOnClickListener(new View.OnClickListener(this) { // from class: lz4
            public final /* synthetic */ rz4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                rz4 rz4Var = this.b;
                switch (b3) {
                    case 0:
                        if (rz4Var.u1 - rz4Var.v1 >= 0) {
                            qz4 qz4Var = rz4Var.A1;
                            if (qz4Var != null) {
                                qz4Var.b(rz4Var.n1.getTextWithEntities(), rz4Var.w1);
                                break;
                            }
                        } else {
                            pl.B3(rz4Var.r1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = rz4Var.w1;
                        rz4Var.w1 = !z;
                        rz4Var.p1.a(z, true);
                        break;
                    default:
                        rz4Var.dismiss();
                        break;
                }
            }
        });
        TextView textView = new TextView(context);
        this.q1 = textView;
        int i2 = wtb.Zc;
        zt2.t(textView, i2, stbVar, 1, 14.0f);
        textView.setText(qf6.M0(2131749683, null));
        textView.setGravity(17);
        textView.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
        final byte b3 = 2;
        textView.setBackground(new uz9(textView, this.b, pl.M(23.0f) / 2, z0("paintChatActionBackground")));
        this.b.addView(textView, sye.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.o1 = frameLayout;
        TextView textView2 = new TextView(context);
        uub.X(textView2, i2, stbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pl.o());
        textView2.setText(qf6.M0(2131749684, null));
        frameLayout.addView(textView2, sye.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        ei2 ei2Var = new ei2(18, stbVar, context);
        this.p1 = ei2Var;
        ei2Var.getCheckBoxBase().j(true);
        ei2Var.getCheckBoxBase().e = 0.9f;
        ei2Var.b(i2, i2, wtb.k7);
        ei2Var.setDrawUnchecked(true);
        ei2Var.a(!this.w1, false);
        t0bVar.getLayout().V = new kz4(this, b);
        t0bVar.getLayout().U = new kz4(this, b3);
        ei2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(ei2Var, sye.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(new uz9(frameLayout, this.b, pl.M(16.0f), z0("paintChatActionBackground")));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: lz4
            public final /* synthetic */ rz4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b;
                rz4 rz4Var = this.b;
                switch (b32) {
                    case 0:
                        if (rz4Var.u1 - rz4Var.v1 >= 0) {
                            qz4 qz4Var = rz4Var.A1;
                            if (qz4Var != null) {
                                qz4Var.b(rz4Var.n1.getTextWithEntities(), rz4Var.w1);
                                break;
                            }
                        } else {
                            pl.B3(rz4Var.r1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = rz4Var.w1;
                        rz4Var.w1 = !z;
                        rz4Var.p1.a(z, true);
                        break;
                    default:
                        rz4Var.dismiss();
                        break;
                }
            }
        });
        this.b.addView(frameLayout, sye.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.s1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        uz9 uz9Var = new uz9(imageView, this.b, pl.M(16.0f), z0("paintChatActionBackground"));
        int M5 = pl.M(32.0f);
        int M6 = pl.M(32.0f);
        Matrix matrix = sl0.a;
        imageView.setBackground(new rl0(M5, M6, uz9Var));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: lz4
            public final /* synthetic */ rz4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                rz4 rz4Var = this.b;
                switch (b32) {
                    case 0:
                        if (rz4Var.u1 - rz4Var.v1 >= 0) {
                            qz4 qz4Var = rz4Var.A1;
                            if (qz4Var != null) {
                                qz4Var.b(rz4Var.n1.getTextWithEntities(), rz4Var.w1);
                                break;
                            }
                        } else {
                            pl.B3(rz4Var.r1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = rz4Var.w1;
                        rz4Var.w1 = !z;
                        rz4Var.p1.a(z, true);
                        break;
                    default:
                        rz4Var.dismiss();
                        break;
                }
            }
        });
        this.b.addView(imageView, sye.e(56, 56, 53));
        d5f.b(frameLayout, 0.05f, 1.2f);
        d5f.a(imageView);
        ViewGroup viewGroup3 = this.b;
        jw3 jw3Var = new jw3(this, (byte) 27);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(viewGroup3, jw3Var);
    }

    public final void A0(boolean z) {
        if (this.B1 != z) {
            this.B1 = z;
            this.x1.h(z);
        }
    }

    @Override // ly0
    public final void E() {
        super.E();
        this.n1.f1();
    }

    @Override // ly0
    public final void i0() {
        n0(false);
        ty tyVar = new ty(this, (byte) 10);
        cy0 cy0Var = this.c;
        u31.a(cy0Var, tyVar);
        ik5 ik5Var = ik5.s;
        if (ik5Var.c()) {
            ik5Var.b();
            TLObject b2 = ah7.s1(this.a).b2(this.z1);
            StringBuilder sb = new StringBuilder();
            sb.append(this.y1.title);
            sb.append(" #");
            new c41(cy0Var, this.H0).V(Arrays.asList(b2), qf6.M0(2131749686, null), pl.U2(qf6.a0(null, null, 2131749688, vh3.t(b2), x07.m(r4.num, ',', sb))), null).k(true);
        }
    }

    @Override // ly0
    public final void l0() {
        super.l0();
        try {
            pz4 pz4Var = this.x1;
            if (pz4Var != null) {
                pz4Var.setScrimViewBackgroundColor(wtb.v0(wtb.d6, this.H0));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ly0, android.app.Dialog
    public final void onBackPressed() {
        nz4 nz4Var = this.n1;
        if (nz4Var == null || !nz4Var.T0()) {
            super.onBackPressed();
        } else {
            nz4Var.M0(true);
        }
    }

    public final void y0() {
        n9d n9dVar = this.m1;
        int i = n9dVar.f(647).b;
        float M = pl.M(36.0f) + i;
        float inputBubbleHeight = this.l1.getInputBubbleHeight() + n9dVar.d() + pl.M(9.0f);
        int height = this.b.getHeight();
        t0b t0bVar = this.h1;
        FrameLayout frameLayout = this.o1;
        t0bVar.setTranslationY(Math.min(((M - (pl.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - t0bVar.getHeight()) / 2.0f), ((((this.b.getHeight() - inputBubbleHeight) - pl.M(14.0f)) - frameLayout.getHeight()) - pl.M(10.0f)) - t0bVar.getHeight()));
        t0bVar.invalidate();
        float y = t0bVar.getY() - pl.M(33.0f);
        TextView textView = this.q1;
        textView.setTranslationY(y);
        textView.invalidate();
        frameLayout.setTranslationY(-(inputBubbleHeight + pl.M(14.0f)));
        frameLayout.invalidate();
        ImageView imageView = this.s1;
        imageView.setTranslationY(i);
        imageView.invalidate();
    }

    @Override // ly0
    public final boolean z() {
        return false;
    }

    public final Paint z0(String str) {
        stb stbVar = this.H0;
        Paint e = stbVar != null ? stbVar.e("paintChatActionBackground") : null;
        return e != null ? e : wtb.T0("paintChatActionBackground");
    }
}
