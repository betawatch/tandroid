// default package

import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.opengl.Matrix;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Map;
import j$.util.Map$Entry$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class b2b extends FrameLayout {
    public final r1b[] H;
    public final mn I;
    public final s1b J;
    public final LinearLayout K;
    public final vo L;
    public final vo M;
    public final sa9 N;
    public final TextView O;
    public final TextView P;
    public final TextView Q;
    public final LinearLayout R;
    public p45[] S;
    public final FrameLayout T;
    public final FrameLayout U;
    public final FrameLayout V;
    public final FrameLayout W;
    public final wie a;
    public ym5 a0;
    public final a2b b;
    public final int[] b0;
    public final ImageView c;
    public final int[] c0;
    public final i8a[] d;
    public int d0;
    public final i8a e;
    public long e0;
    public final x1b f;
    public TLRPC.Document f0;
    public String g0;
    public final v1b h;
    public ArrayList h0;
    public y7f i0;
    public w7f j0;
    public Runnable k0;
    public Runnable l0;
    public boolean m0;
    public final z1b[] n;
    public boolean n0;
    public boolean o0;
    public Runnable p0;
    public sa9 q0;
    public final vxa r;
    public SpannableStringBuilder r0;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final r1b[] y;

    public b2b(Context context, final wie wieVar) {
        super(context);
        i8a[] i8aVarArr;
        int i = 6;
        this.b0 = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.c0 = new int[]{aje.q1(0.08f, -1), aje.q1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = wieVar;
        a2b a2bVar = new a2b();
        this.b = a2bVar;
        Drawable e = h50.e(context, R.drawable.filled_forge);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        a2bVar.g = e;
        setBackground(a2bVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        addView(frameLayout, nqh.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.outline_question_mark);
        imageView.setBackground(new p2b(nm.M(24.0f), aje.q1(0.08f, -1)));
        frameLayout.addView(imageView, nqh.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        final byte b = 0;
        imageView.setOnClickListener(new p1b(this, b));
        cxh.a(imageView);
        ImageView l = rh4.l(context, R.drawable.msg_close);
        l.setBackground(new p2b(nm.M(24.0f), aje.q1(0.08f, -1)));
        frameLayout.addView(l, nqh.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        byte b2 = 1;
        l.setOnClickListener(new p1b(this, b2));
        cxh.a(l);
        TextView textView = new TextView(context);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(ki6.M0(2131749621, null));
        addView(textView, nqh.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.U = frameLayout2;
        addView(frameLayout2, nqh.e(-1, -1, yv7.D1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.V = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, nqh.e(-1, -1, yv7.D1));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.W = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, nqh.e(-1, -1, yv7.D1));
        vxa vxaVar = new vxa(context);
        this.r = vxaVar;
        vxaVar.setGravity(17);
        vxaVar.setTextSize(1, 13.0f);
        vxaVar.setTextColor(-1);
        frameLayout2.addView(vxaVar, nqh.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        byte b3 = 2;
        layoutTransition.setDuration(2, 320L);
        byte b4 = 3;
        layoutTransition.setDuration(3, 320L);
        layoutTransition.setDuration(0, 320L);
        layoutTransition.setDuration(1, 320L);
        layoutTransition.setDuration(4, 320L);
        h63 h63Var = h63.h;
        layoutTransition.setInterpolator(2, h63Var);
        layoutTransition.setInterpolator(3, h63Var);
        layoutTransition.setInterpolator(0, h63Var);
        layoutTransition.setInterpolator(1, h63Var);
        layoutTransition.setInterpolator(4, h63Var);
        linearLayout.setLayoutTransition(layoutTransition);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        LayoutTransition layoutTransition2 = new LayoutTransition();
        layoutTransition2.setDuration(2, 320L);
        layoutTransition2.setDuration(3, 320L);
        layoutTransition2.setDuration(0, 320L);
        layoutTransition2.setDuration(1, 320L);
        layoutTransition2.setDuration(4, 320L);
        layoutTransition2.setInterpolator(2, h63Var);
        layoutTransition2.setInterpolator(3, h63Var);
        layoutTransition2.setInterpolator(0, h63Var);
        layoutTransition2.setInterpolator(1, h63Var);
        layoutTransition2.setInterpolator(4, h63Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new r1b[4];
        this.H = new r1b[4];
        for (int i2 = 0; i2 < 4; i2++) {
            LinearLayout linearLayout3 = this.w;
            r1b[] r1bVarArr = this.y;
            r1b r1bVar = new r1b(context);
            r1bVarArr[i2] = r1bVar;
            linearLayout3.addView(r1bVar, nqh.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i2].setOnClickListener(new p1b(this, b3));
        }
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout4 = this.w;
            r1b[] r1bVarArr2 = this.H;
            r1b r1bVar2 = new r1b(context);
            r1bVarArr2[i3] = r1bVar2;
            linearLayout4.addView(r1bVar2, nqh.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.H[i3].setOnClickListener(new p1b(this, b4));
        }
        this.n = new z1b[4];
        this.d = new i8a[6];
        int i4 = 0;
        while (true) {
            i8aVarArr = this.d;
            if (i4 >= i) {
                break;
            }
            byte b5 = i4 == 5 ? b2 : (byte) 0;
            i8a i8aVar = new i8a(context);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new p2b(nm.M(24.0f), aje.q1(0.08f, -1)));
            i8aVar.addView(frameLayout5, nqh.d(-1, -1.0f, yv7.D1, 2.0f, 2.0f, 2.0f, 2.0f));
            cg0 cg0Var = new cg0(context);
            cg0Var.setImageResource(R.drawable.large_forge);
            cg0Var.setAlpha(b5 != 0 ? 1.0f : 0.45f);
            int i5 = b5 != 0 ? 42 : 64;
            frameLayout5.addView(cg0Var, nqh.e(i5, i5, 17));
            if (b5 != 0) {
                cg0Var.setTranslationX(nm.M(-4.0f));
                w1b w1bVar = new w1b(context);
                i8aVar.c = w1bVar;
                w1bVar.e = nm.M(37.0f);
                w1bVar.a.setStrokeWidth(nm.O(4.66f));
                frameLayout5.addView(w1bVar, nqh.e(90, 90, 17));
                vo voVar = new vo(context, false, false, false);
                i8aVar.b = voVar;
                voVar.getDrawable().r(false, true);
                voVar.setTypeface(nm.o());
                voVar.setTextColor(-1);
                voVar.setTextSize(nm.M(14.0f));
                voVar.setGravity(17);
                voVar.setText("0%");
                frameLayout5.addView(voVar, nqh.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            i8aVarArr[i4] = i8aVar;
            i4++;
            i = 6;
            b2 = 1;
        }
        this.e = i8aVarArr[5];
        x1b x1bVar = new x1b(context);
        this.f = x1bVar;
        x1bVar.setVisibility(8);
        x1bVar.setAlpha(0.0f);
        addView(x1bVar, nqh.d(yv7.W4, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        v1b v1bVar = new v1b(context, this.d);
        this.h = v1bVar;
        addView(v1bVar, nqh.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        mn mnVar = new mn(context);
        this.I = mnVar;
        mnVar.setTextSize(1, 12.0f);
        mnVar.setTypeface(nm.o());
        mnVar.setText(nm.J2(ki6.M0(2131749617, null), false, nm.M(1.0f), nm.M(1.0f)));
        mnVar.setPadding(nm.M(9.0f), 0, nm.M(9.0f), 0);
        mnVar.setGravity(17);
        mnVar.setTextColor(-1);
        mnVar.setAlpha(this.h0 != null ? 1.0f : 0.25f);
        mnVar.setBackground(new p2b(nm.M(14.0f), aje.q1(0.08f, -1)));
        cxh.b(mnVar, 0.02f, 1.2f);
        this.U.addView(mnVar, nqh.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        mnVar.setOnClickListener(new View.OnClickListener(this) { // from class: q1b
            public final /* synthetic */ b2b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b) {
                    case 0:
                        b2b b2bVar = this.b;
                        if (b2bVar.I.getAlpha() >= 1.0f && !b2bVar.m0 && !b2bVar.o0 && b2bVar.h0 != null) {
                            new gza(b2bVar.getContext(), wieVar, b2bVar.d0, b2bVar.g0, b2bVar.h0, true).show();
                            break;
                        }
                        break;
                    default:
                        b2b b2bVar2 = this.b;
                        LinearLayout linearLayout5 = b2bVar2.K;
                        z1b[] z1bVarArr = b2bVar2.n;
                        if (b2bVar2.getAlpha() >= 1.0f && !b2bVar2.m0) {
                            if (b2bVar2.o0) {
                                b2bVar2.b(b2bVar2.d0, b2bVar2.e0, b2bVar2.f0, b2bVar2.g0);
                                break;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                int i6 = 0;
                                while (true) {
                                    if (i6 < z1bVarArr.length) {
                                        z1b z1bVar = z1bVarArr[i6];
                                        if (z1bVar != null) {
                                            TL_stars.StarGift starGift = z1bVar.r;
                                            if ((starGift != null ? starGift : null) != null) {
                                                arrayList.add(starGift != null ? starGift : null);
                                            }
                                        }
                                        i6++;
                                    } else if (!arrayList.isEmpty() && b2bVar2.i0 != null) {
                                        for (z1b z1bVar2 : z1bVarArr) {
                                            if (z1bVar2 != null && z1bVar2.n) {
                                                n41 I = new u41(b2bVar2, wieVar).I(R.raw.timer_toast, ki6.M0(2131749639, null), ki6.M0(2131749638, null));
                                                s31 s31Var = I.e;
                                                if (s31Var instanceof k41) {
                                                    k41 k41Var = (k41) s31Var;
                                                    kd6 kd6Var = k41Var.b;
                                                    kd6 kd6Var2 = k41Var.c;
                                                    kd6Var.setTextSize(1, 15.0f);
                                                    kd6Var2.setTextSize(1, 15.0f);
                                                    kd6Var.setPadding(nm.M(4.0f), 0, nm.M(16.0f), 0);
                                                    kd6Var2.setPadding(nm.M(4.0f), 0, nm.M(16.0f), 0);
                                                }
                                                b2b.a(I);
                                                I.j();
                                                break;
                                            }
                                        }
                                        TextView textView2 = b2bVar2.O;
                                        b2bVar2.m0 = true;
                                        b2bVar2.o0 = false;
                                        ym5 ym5Var = b2bVar2.a0;
                                        if (ym5Var != null) {
                                            ym5Var.f(true);
                                            b2bVar2.a0 = null;
                                        }
                                        textView2.setText("");
                                        b2bVar2.P.setText(ki6.a0(null, null, 2131749642, dc.R0(b2bVar2.getGiftsSuccessChance())));
                                        for (int i7 = 0; i7 < z1bVarArr.length; i7++) {
                                            z1b z1bVar3 = z1bVarArr[i7];
                                            if (z1bVar3 != null) {
                                                z1bVar3.setClickable(false);
                                                z1b z1bVar4 = z1bVarArr[i7];
                                                TL_stars.StarGift starGift2 = z1bVar4.r;
                                                if (starGift2 == null) {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 == null) {
                                                    z1bVar4.animate().alpha(0.0f).start();
                                                }
                                            }
                                        }
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 < z1bVarArr.length) {
                                                z1b z1bVar5 = z1bVarArr[i8];
                                                if (z1bVar5 != null) {
                                                    TL_stars.StarGift starGift3 = z1bVar5.r;
                                                    if ((starGift3 != null ? starGift3 : null) != null) {
                                                        if (starGift3 == null) {
                                                            starGift3 = null;
                                                        }
                                                        textView2.setText(starGift3.title + " #" + ki6.E(starGift3.num, ','));
                                                    }
                                                }
                                                i8++;
                                            }
                                        }
                                        b2bVar2.U.animate().alpha(0.0f).start();
                                        linearLayout5.animate().alpha(0.0f).start();
                                        b2bVar2.V.animate().alpha(1.0f).start();
                                        b2bVar2.T.animate().alpha(0.25f).start();
                                        b2bVar2.N.d();
                                        ArrayList arrayList2 = new ArrayList();
                                        for (z1b z1bVar6 : z1bVarArr) {
                                            TL_stars.StarGift starGift4 = z1bVar6.r;
                                            if ((starGift4 != null ? starGift4 : null) != null) {
                                                if (starGift4 == null) {
                                                    starGift4 = null;
                                                }
                                                arrayList2.add(starGift4);
                                            }
                                        }
                                        b2bVar2.i0.a(arrayList2, new yf7(b2bVar2, arrayList2, (byte) 14), new zya(b2bVar2, (byte) 3));
                                        break;
                                    } else {
                                        nm.G3(linearLayout5);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        this.U.addView(this.w, nqh.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.U.addView(this.x, nqh.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.K = linearLayout5;
        linearLayout5.setOrientation(1);
        s1b s1bVar = new s1b();
        this.J = s1bVar;
        linearLayout5.setBackground(s1bVar);
        s1bVar.a(aje.q1(0.08f, -1), aje.q1(0.08f, -1));
        cxh.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, nqh.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        final byte b6 = 1;
        linearLayout5.setOnClickListener(new View.OnClickListener(this) { // from class: q1b
            public final /* synthetic */ b2b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b6) {
                    case 0:
                        b2b b2bVar = this.b;
                        if (b2bVar.I.getAlpha() >= 1.0f && !b2bVar.m0 && !b2bVar.o0 && b2bVar.h0 != null) {
                            new gza(b2bVar.getContext(), wieVar, b2bVar.d0, b2bVar.g0, b2bVar.h0, true).show();
                            break;
                        }
                        break;
                    default:
                        b2b b2bVar2 = this.b;
                        LinearLayout linearLayout52 = b2bVar2.K;
                        z1b[] z1bVarArr = b2bVar2.n;
                        if (b2bVar2.getAlpha() >= 1.0f && !b2bVar2.m0) {
                            if (b2bVar2.o0) {
                                b2bVar2.b(b2bVar2.d0, b2bVar2.e0, b2bVar2.f0, b2bVar2.g0);
                                break;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                int i6 = 0;
                                while (true) {
                                    if (i6 < z1bVarArr.length) {
                                        z1b z1bVar = z1bVarArr[i6];
                                        if (z1bVar != null) {
                                            TL_stars.StarGift starGift = z1bVar.r;
                                            if ((starGift != null ? starGift : null) != null) {
                                                arrayList.add(starGift != null ? starGift : null);
                                            }
                                        }
                                        i6++;
                                    } else if (!arrayList.isEmpty() && b2bVar2.i0 != null) {
                                        for (z1b z1bVar2 : z1bVarArr) {
                                            if (z1bVar2 != null && z1bVar2.n) {
                                                n41 I = new u41(b2bVar2, wieVar).I(R.raw.timer_toast, ki6.M0(2131749639, null), ki6.M0(2131749638, null));
                                                s31 s31Var = I.e;
                                                if (s31Var instanceof k41) {
                                                    k41 k41Var = (k41) s31Var;
                                                    kd6 kd6Var = k41Var.b;
                                                    kd6 kd6Var2 = k41Var.c;
                                                    kd6Var.setTextSize(1, 15.0f);
                                                    kd6Var2.setTextSize(1, 15.0f);
                                                    kd6Var.setPadding(nm.M(4.0f), 0, nm.M(16.0f), 0);
                                                    kd6Var2.setPadding(nm.M(4.0f), 0, nm.M(16.0f), 0);
                                                }
                                                b2b.a(I);
                                                I.j();
                                                break;
                                            }
                                        }
                                        TextView textView2 = b2bVar2.O;
                                        b2bVar2.m0 = true;
                                        b2bVar2.o0 = false;
                                        ym5 ym5Var = b2bVar2.a0;
                                        if (ym5Var != null) {
                                            ym5Var.f(true);
                                            b2bVar2.a0 = null;
                                        }
                                        textView2.setText("");
                                        b2bVar2.P.setText(ki6.a0(null, null, 2131749642, dc.R0(b2bVar2.getGiftsSuccessChance())));
                                        for (int i7 = 0; i7 < z1bVarArr.length; i7++) {
                                            z1b z1bVar3 = z1bVarArr[i7];
                                            if (z1bVar3 != null) {
                                                z1bVar3.setClickable(false);
                                                z1b z1bVar4 = z1bVarArr[i7];
                                                TL_stars.StarGift starGift2 = z1bVar4.r;
                                                if (starGift2 == null) {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 == null) {
                                                    z1bVar4.animate().alpha(0.0f).start();
                                                }
                                            }
                                        }
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 < z1bVarArr.length) {
                                                z1b z1bVar5 = z1bVarArr[i8];
                                                if (z1bVar5 != null) {
                                                    TL_stars.StarGift starGift3 = z1bVar5.r;
                                                    if ((starGift3 != null ? starGift3 : null) != null) {
                                                        if (starGift3 == null) {
                                                            starGift3 = null;
                                                        }
                                                        textView2.setText(starGift3.title + " #" + ki6.E(starGift3.num, ','));
                                                    }
                                                }
                                                i8++;
                                            }
                                        }
                                        b2bVar2.U.animate().alpha(0.0f).start();
                                        linearLayout52.animate().alpha(0.0f).start();
                                        b2bVar2.V.animate().alpha(1.0f).start();
                                        b2bVar2.T.animate().alpha(0.25f).start();
                                        b2bVar2.N.d();
                                        ArrayList arrayList2 = new ArrayList();
                                        for (z1b z1bVar6 : z1bVarArr) {
                                            TL_stars.StarGift starGift4 = z1bVar6.r;
                                            if ((starGift4 != null ? starGift4 : null) != null) {
                                                if (starGift4 == null) {
                                                    starGift4 = null;
                                                }
                                                arrayList2.add(starGift4);
                                            }
                                        }
                                        b2bVar2.i0.a(arrayList2, new yf7(b2bVar2, arrayList2, (byte) 14), new zya(b2bVar2, (byte) 3));
                                        break;
                                    } else {
                                        nm.G3(linearLayout52);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        vo voVar2 = new vo(context, false, false, false);
        this.L = voVar2;
        voVar2.setTypeface(nm.o());
        voVar2.setGravity(17);
        voVar2.setTextColor(aje.q1(0.75f, -1));
        voVar2.setText(ki6.M0(2131749663, null));
        voVar2.setTextSize(nm.M(14.0f));
        linearLayout5.addView(voVar2, nqh.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        vo voVar3 = new vo(context, false, false, false);
        this.M = voVar3;
        voVar3.getDrawable().r(true, false);
        voVar3.setGravity(17);
        voVar3.setTextColor(aje.q1(0.75f, -1));
        voVar3.setText(nm.X2(ki6.a0(null, null, 2131749629, "0%")));
        voVar3.setTextSize(nm.M(12.0f));
        linearLayout5.addView(voVar3, nqh.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        sa9 sa9Var = new sa9(context);
        this.N = sa9Var;
        sa9Var.setAutoRepeat(true);
        sa9Var.f(R.raw.gift_crafting, 30, 30, null);
        linearLayout6.addView(sa9Var, nqh.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(nm.o());
        textView2.setGravity(17);
        textView2.setText(ki6.M0(2131749640, null));
        linearLayout6.addView(textView2, nqh.t(-2, -2, 17, 0, 0, 0, 0));
        this.V.addView(linearLayout6, nqh.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.O = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(aje.q1(0.5f, -1));
        textView3.setTypeface(nm.o());
        textView3.setGravity(17);
        TextView m = vs8.m(this.V, textView3, nqh.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.P = m;
        m.setTextSize(1, 13.0f);
        m.setTextColor(-1);
        m.setTypeface(nm.o());
        m.setGravity(17);
        m.setPadding(nm.M(9.0f), 0, nm.M(9.0f), 0);
        m.setBackground(new p2b(nm.M(14.0f), aje.q1(0.08f, -1)));
        TextView m2 = vs8.m(this.V, m, nqh.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        m2.setTextSize(1, 13.0f);
        m2.setTextColor(aje.q1(0.5f, -1));
        g59.p(m2, 17, null, 2131749641);
        TextView m3 = vs8.m(this.V, m2, nqh.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        m3.setText(ki6.M0(2131749654, null));
        m3.setTextColor(-505270);
        m3.setTextSize(1, 20.0f);
        m3.setTypeface(nm.o());
        m3.setGravity(17);
        TextView m4 = vs8.m(this.W, m3, nqh.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.Q = m4;
        m4.setTextColor(-17253);
        m4.setTextSize(1, 13.0f);
        m4.setGravity(17);
        this.W.addView(m4, nqh.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.R = linearLayout7;
        linearLayout7.setOrientation(0);
        this.W.addView(linearLayout7, nqh.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.S = null;
        e(true);
    }

    public static void a(n41 n41Var) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-11841184);
        gradientDrawable.setCornerRadius(nm.M(100.0f));
        s31 s31Var = n41Var.e;
        s31Var.setCustomBackground(gradientDrawable);
        n41Var.l = true;
        s31Var.pillStyle = true;
        s31Var.f();
    }

    public final void b(int i, long j, TLRPC.Document document, String str) {
        z1b[] z1bVarArr;
        this.d0 = i;
        this.e0 = j;
        this.f0 = document;
        this.g0 = str;
        this.m0 = false;
        this.o0 = false;
        int i2 = 0;
        while (true) {
            z1bVarArr = this.n;
            if (i2 >= z1bVarArr.length) {
                break;
            }
            z1b z1bVar = z1bVarArr[i2];
            if (z1bVar != null) {
                nm.F2(z1bVar);
            }
            i2++;
        }
        v1b v1bVar = this.h;
        View[] viewArr = v1bVar.a;
        u1b u1bVar = v1bVar.L;
        if (u1bVar != null) {
            u1bVar.e = true;
            u1bVar.l = false;
            u1bVar.a.L = null;
            v1bVar.L = null;
        }
        ValueAnimator valueAnimator = v1bVar.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            v1bVar.K = null;
        }
        v1bVar.J = -1;
        v1bVar.I = 0.0f;
        v1bVar.w.clear();
        v1bVar.x.clear();
        v1bVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            v1bVar.H[i3] = 0.0f;
        }
        v1bVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            v1bVar.addView(viewArr[i4], nqh.e(yv7.s1, yv7.s1, 17));
        }
        Matrix.setIdentityM(v1bVar.c, 0);
        v1bVar.e = 0.0f;
        v1bVar.d = 0.0f;
        v1bVar.f = true;
        z1b z1bVar2 = new z1b(getContext());
        z1bVarArr[0] = z1bVar2;
        addView(z1bVar2, nqh.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        z1b z1bVar3 = new z1b(getContext());
        z1bVarArr[1] = z1bVar3;
        addView(z1bVar3, nqh.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        z1b z1bVar4 = new z1b(getContext());
        z1bVarArr[2] = z1bVar4;
        addView(z1bVar4, nqh.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        z1b z1bVar5 = new z1b(getContext());
        z1bVarArr[3] = z1bVar5;
        addView(z1bVar5, nqh.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < z1bVarArr.length; i5++) {
            cxh.a(z1bVarArr[i5]);
            z1bVarArr[i5].setClickable(true);
            z1bVarArr[i5].setOnClickListener(new p1b(this, (byte) 4));
        }
        e(false);
        this.m0 = false;
        FrameLayout frameLayout = this.U;
        frameLayout.animate().cancel();
        frameLayout.setAlpha(1.0f);
        LinearLayout linearLayout = this.K;
        linearLayout.animate().cancel();
        linearLayout.setAlpha(1.0f);
        FrameLayout frameLayout2 = this.V;
        frameLayout2.animate().cancel();
        frameLayout2.setAlpha(0.0f);
        FrameLayout frameLayout3 = this.W;
        frameLayout3.animate().cancel();
        frameLayout3.setAlpha(0.0f);
        FrameLayout frameLayout4 = this.T;
        frameLayout4.animate().cancel();
        frameLayout4.setAlpha(1.0f);
        this.I.setAlpha(this.s ? 0.0f : this.h0 != null ? 1.0f : 0.25f);
        x1b x1bVar = this.f;
        x1bVar.setVisibility(8);
        x1bVar.setAlpha(0.0f);
        String M0 = ki6.M0(2131749663, null);
        vo voVar = this.L;
        voVar.setText(M0);
        voVar.setTranslationY(0.0f);
        this.M.setAlpha(1.0f);
        g15.c(i).j(j, new po1(this, j, j, (byte) 2));
    }

    public final void c(r1b r1bVar) {
        if (r1bVar.d != null) {
            d(r1bVar, nm.X2(ki6.G(Math.round(r1bVar.f * 100.0f), "GiftCraftBackdropChance", r1bVar.d.name)));
        } else if (r1bVar.e != null) {
            d(r1bVar, nm.X2(ki6.G(Math.round(r1bVar.f * 100.0f), "GiftCraftSymbolChance", r1bVar.e.name)));
        }
    }

    public final void d(r1b r1bVar, SpannableStringBuilder spannableStringBuilder) {
        ym5 ym5Var = this.a0;
        if (ym5Var != null) {
            ym5Var.f(true);
            this.a0 = null;
        }
        if (this.m0 || this.o0) {
            return;
        }
        View view = r1bVar.getParent() instanceof View ? (View) r1bVar.getParent() : null;
        float x = r1bVar.getX() + (view != null ? view.getX() : 0.0f);
        float y = r1bVar.getY() + (view != null ? view.getY() : 0.0f);
        ym5 ym5Var2 = new ym5(getContext(), 3);
        this.a0 = ym5Var2;
        ym5Var2.r(true);
        this.a0.v(spannableStringBuilder);
        ym5 ym5Var3 = this.a0;
        ym5Var3.h = ym5.a(ym5Var3.getText(), this.a0.getTextPaint());
        ym5 ym5Var4 = this.a0;
        ym5Var4.O = Layout.Alignment.ALIGN_CENTER;
        ym5Var4.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        addView(this.a0, nqh.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a0.setTranslationY(y - nm.M(100.0f));
        this.a0.q(0.0f, ((r1bVar.getWidth() / 2.0f) + x) - nm.M(2.0f));
        this.a0.y();
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x04a4, code lost:
    
        if (r3 != null) goto L178;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(boolean z) {
        int i;
        z1b[] z1bVarArr;
        HashMap hashMap;
        rpc rpcVar;
        int i2;
        HashMap hashMap2;
        boolean z2;
        r1b[] r1bVarArr;
        xpc xpcVar;
        LinearLayout linearLayout;
        boolean z3;
        TL_stars.StarGift starGift;
        int i3;
        int giftsSelectedCount = getGiftsSelectedCount();
        float giftsSuccessChance = getGiftsSuccessChance() / 10.0f;
        i8a i8aVar = this.e;
        vo voVar = (vo) i8aVar.b;
        boolean z4 = true;
        if (voVar != null) {
            voVar.c(Math.round(giftsSuccessChance) + "%", z, true);
            w1b w1bVar = (w1b) i8aVar.c;
            float f = giftsSuccessChance / 100.0f;
            w1bVar.d = f;
            if (!z) {
                w1bVar.b.f(true, f);
            }
            w1bVar.invalidate();
        }
        vo voVar2 = this.M;
        int i4 = 0;
        if (giftsSelectedCount <= 0) {
            if (this.r0 == null) {
                this.r0 = new SpannableStringBuilder("+");
                so2 so2Var = new so2(R.drawable.filled_add_album, 0);
                so2Var.L = 0.65f;
                so2Var.M = 0.65f;
                SpannableStringBuilder spannableStringBuilder = this.r0;
                spannableStringBuilder.setSpan(so2Var, 0, spannableStringBuilder.length(), 33);
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ki6.M0(2131749662, null));
            nm.N2(spannableStringBuilder2, this.r0, "+");
            voVar2.setText(spannableStringBuilder2);
        } else {
            voVar2.setText(nm.X2(ki6.a0(null, null, 2131749629, dc.R0(getGiftsSuccessChance()))));
        }
        int i5 = (giftsSelectedCount == 0 ? 0 : giftsSelectedCount < 4 ? 1 : 2) << 1;
        int[] iArr = this.c0;
        int i6 = i5 + 1;
        this.J.a(iArr[i5], iArr[i6]);
        int[] iArr2 = this.b0;
        this.b.a(iArr2[i5], iArr2[i6]);
        this.f.a(iArr[i6], iArr[i5]);
        if (this.f0 != null) {
            TL_stars.StarGift firstGift = getFirstGift();
            vxa vxaVar = this.r;
            if (firstGift != null) {
                SpannableString spannableString = new SpannableString("x");
                i = 3;
                spannableString.setSpan(new nn(this.f0, vxaVar.getPaint().getFontMetricsInt()), 0, spannableString.length(), 33);
                vxaVar.setText(TextUtils.concat(nm.X2(ki6.M0(2131749625, null)), "\n", spannableString, " ", nm.X2(ki6.a0(null, null, 2131749624, this.g0, ki6.E(firstGift.num, ',')))));
            } else {
                i = 3;
                SpannableString spannableString2 = new SpannableString("x");
                spannableString2.setSpan(new nn(this.f0, vxaVar.getPaint().getFontMetricsInt()), 0, spannableString2.length(), 33);
                vxaVar.setText(TextUtils.concat(nm.X2(ki6.M0(2131749623, null)), "\n", spannableString2, " ", nm.X2(ki6.a0(null, null, 2131749622, this.g0))));
            }
        } else {
            i = 3;
        }
        int[][] iArr3 = gj7.w1(this.d0).b4;
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            z1bVarArr = this.n;
            if (i7 >= z1bVarArr.length) {
                break;
            }
            z1b z1bVar = z1bVarArr[i7];
            if (z1bVar != null) {
                TL_stars.StarGift starGift2 = z1bVar.r;
                if ((starGift2 != null ? starGift2 : null) != null) {
                    i8++;
                    if (starGift2 == null) {
                        starGift2 = null;
                    }
                    xpc xpcVar2 = (xpc) o5b.i(starGift2.attributes, xpc.class);
                    rpc rpcVar2 = (rpc) o5b.i(starGift2.attributes, rpc.class);
                    hashMap3.put(Integer.valueOf(rpcVar2.backdrop_id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap3, Integer.valueOf(rpcVar2.backdrop_id), 0)).intValue() + 1));
                    hashMap4.put(Long.valueOf(xpcVar2.document.id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap4, Long.valueOf(xpcVar2.document.id), 0)).intValue() + 1));
                }
            }
            i7++;
        }
        boolean isEmpty = hashMap3.isEmpty();
        r1b[] r1bVarArr2 = this.y;
        if (isEmpty) {
            r1b r1bVar = r1bVarArr2[0];
            r1bVar.a(null);
            r1bVar.c(true, 0.0f);
            arrayList.add(r1bVar);
            for (int i9 = 1; i9 < 4; i9++) {
                r1bVarArr2[i9].setVisibility(8);
            }
            hashMap = hashMap4;
        } else {
            ArrayList arrayList2 = new ArrayList(hashMap3.entrySet());
            Collections.sort(arrayList2, Map$Entry$-CC.comparingByValue());
            int size = arrayList2.size();
            int i10 = 0;
            int i11 = 0;
            while (i10 < size) {
                Object obj = arrayList2.get(i10);
                i10++;
                Map.Entry entry = (Map.Entry) obj;
                int intValue = ((Integer) entry.getKey()).intValue();
                int intValue2 = ((Integer) entry.getValue()).intValue();
                int i12 = i4;
                boolean z5 = z4;
                while (true) {
                    if (i12 >= z1bVarArr.length) {
                        rpcVar = null;
                        break;
                    }
                    z1b z1bVar2 = z1bVarArr[i12];
                    if (z1bVar2 != null) {
                        TL_stars.StarGift starGift3 = z1bVar2.r;
                        if ((starGift3 != null ? starGift3 : null) != null) {
                            if (starGift3 == null) {
                                starGift3 = null;
                            }
                            rpcVar = (rpc) o5b.i(starGift3.attributes, rpc.class);
                            if (rpcVar.backdrop_id == intValue) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                    i12++;
                }
                if (rpcVar != null) {
                    r1b r1bVar2 = r1bVarArr2[i11];
                    r1bVar2.a(rpcVar);
                    i2 = size;
                    int[] iArr4 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    int i13 = intValue2 - 1;
                    hashMap2 = hashMap4;
                    r1bVar2.c(z5, iArr4[Utilities.j(i13, iArr4.length - 1, 0)] / 1000.0f);
                    arrayList.add(r1bVar2);
                    i11++;
                } else {
                    i2 = size;
                    hashMap2 = hashMap4;
                }
                hashMap4 = hashMap2;
                size = i2;
                i4 = 0;
                z4 = true;
            }
            hashMap = hashMap4;
            for (int i14 = i11; i14 < 4; i14++) {
                r1bVarArr2[i14].setVisibility(8);
            }
        }
        boolean isEmpty2 = hashMap.isEmpty();
        r1b[] r1bVarArr3 = this.H;
        if (isEmpty2) {
            r1b r1bVar3 = r1bVarArr3[0];
            r1bVar3.b(null);
            r1bVar3.c(true, 0.0f);
            arrayList.add(r1bVar3);
            for (int i15 = 1; i15 < 4; i15++) {
                r1bVarArr3[i15].setVisibility(8);
            }
            z2 = true;
        } else {
            ArrayList arrayList3 = new ArrayList(hashMap.entrySet());
            Collections.sort(arrayList3, Map$Entry$-CC.comparingByValue());
            int size2 = arrayList3.size();
            int i16 = 0;
            int i17 = 0;
            while (i17 < size2) {
                Object obj2 = arrayList3.get(i17);
                i17++;
                Map.Entry entry2 = (Map.Entry) obj2;
                long longValue = ((Long) entry2.getKey()).longValue();
                int intValue3 = ((Integer) entry2.getValue()).intValue();
                int i18 = 0;
                while (true) {
                    if (i18 >= z1bVarArr.length) {
                        r1bVarArr = r1bVarArr3;
                        xpcVar = null;
                        break;
                    }
                    z1b z1bVar3 = z1bVarArr[i18];
                    if (z1bVar3 != null) {
                        TL_stars.StarGift starGift4 = z1bVar3.r;
                        if ((starGift4 != null ? starGift4 : null) != null) {
                            if (starGift4 == null) {
                                starGift4 = null;
                            }
                            xpc xpcVar3 = (xpc) o5b.i(starGift4.attributes, xpc.class);
                            if (xpcVar3 != null) {
                                r1bVarArr = r1bVarArr3;
                                if (xpcVar3.document.id == longValue) {
                                    xpcVar = xpcVar3;
                                    break;
                                } else {
                                    i18++;
                                    r1bVarArr3 = r1bVarArr;
                                }
                            }
                        }
                    }
                    r1bVarArr = r1bVarArr3;
                    i18++;
                    r1bVarArr3 = r1bVarArr;
                }
                if (xpcVar != null) {
                    int i19 = i16 + 1;
                    r1b r1bVar4 = r1bVarArr[i16];
                    r1bVar4.b(xpcVar);
                    int[] iArr5 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    r1bVar4.c(true, iArr5[Utilities.j(intValue3 - 1, iArr5.length - 1, 0)] / 1000.0f);
                    arrayList.add(r1bVar4);
                    i16 = i19;
                }
                r1bVarArr3 = r1bVarArr;
            }
            r1b[] r1bVarArr4 = r1bVarArr3;
            z2 = true;
            while (i16 < 4) {
                r1bVarArr4[i16].setVisibility(8);
                i16++;
            }
        }
        this.s = arrayList.size() > 5 ? z2 : false;
        int i20 = 0;
        while (true) {
            int size3 = arrayList.size();
            linearLayout = this.x;
            if (i20 >= size3) {
                break;
            }
            r1b r1bVar5 = (r1b) arrayList.get(i20);
            if (!this.s || i20 < arrayList.size() / 2.0f) {
                linearLayout = this.w;
            }
            if (r1bVar5.getParent() != linearLayout) {
                ViewParent parent = r1bVar5.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                    boolean z6 = layoutTransition != null ? z2 : false;
                    i3 = i;
                    if (z6) {
                        layoutTransition.disableTransitionType(i3);
                    }
                    viewGroup.removeView(r1bVar5);
                    if (z6) {
                        layoutTransition.enableTransitionType(i3);
                    }
                    r1bVar5.animate().cancel();
                    r1bVar5.clearAnimation();
                    r1bVar5.setTranslationX(0.0f);
                    r1bVar5.setTranslationY(0.0f);
                    r1bVar5.setTranslationZ(0.0f);
                    r1bVar5.setAlpha(0.0f);
                    r1bVar5.setScaleX(1.0f);
                    r1bVar5.setScaleY(1.0f);
                    r1bVar5.setRotation(0.0f);
                    r1bVar5.setRotationX(0.0f);
                    r1bVar5.setRotationY(0.0f);
                } else {
                    i3 = i;
                }
                linearLayout.addView(r1bVar5, nqh.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            } else {
                i3 = i;
            }
            r1bVar5.setVisibility(0);
            i20++;
            i = i3;
        }
        linearLayout.animate().alpha(this.s ? 1.0f : 0.0f);
        this.I.animate().alpha(this.s ? 0.0f : this.h0 != null ? 1.0f : 0.25f);
        boolean z7 = z2;
        for (int i21 = 0; i21 < z1bVarArr.length; i21++) {
            z1b z1bVar4 = z1bVarArr[i21];
            if (z1bVar4 != null) {
                TL_stars.StarGift starGift5 = z1bVar4.r;
                if (starGift5 == null) {
                    starGift5 = null;
                }
                if (starGift5 != null) {
                    if (z7) {
                        int i22 = i21 + 1;
                        while (true) {
                            if (i22 >= z1bVarArr.length) {
                                break;
                            }
                            z1b z1bVar5 = z1bVarArr[i22];
                            if (z1bVar5 != null) {
                                starGift = z1bVar5.r;
                                if ((starGift != null ? starGift : null) != null) {
                                }
                            }
                            i22++;
                        }
                        starGift = null;
                        z1bVarArr[i21].d((starGift == null || TextUtils.isEmpty(starGift.gift_address)) ? false : z2);
                        z3 = false;
                    } else {
                        z3 = false;
                        z1bVar4.d(false);
                    }
                    z7 = z3;
                }
            }
        }
    }

    public TL_stars.StarGift getFirstGift() {
        int i = 0;
        while (true) {
            z1b[] z1bVarArr = this.n;
            if (i >= z1bVarArr.length) {
                return null;
            }
            z1b z1bVar = z1bVarArr[i];
            if (z1bVar != null) {
                TL_stars.StarGift starGift = z1bVar.r;
                if ((starGift != null ? starGift : null) != null) {
                    if (starGift != null) {
                        return starGift;
                    }
                    return null;
                }
            }
            i++;
        }
    }

    public int getGiftsSelectedCount() {
        int i = 0;
        int i2 = 0;
        while (true) {
            z1b[] z1bVarArr = this.n;
            if (i >= z1bVarArr.length) {
                return i2;
            }
            z1b z1bVar = z1bVarArr[i];
            if (z1bVar != null) {
                TL_stars.StarGift starGift = z1bVar.r;
                if (starGift == null) {
                    starGift = null;
                }
                if (starGift != null) {
                    i2++;
                }
            }
            i++;
        }
    }

    public int getGiftsSuccessChance() {
        int i = 0;
        int i2 = 0;
        while (true) {
            z1b[] z1bVarArr = this.n;
            if (i >= z1bVarArr.length) {
                return i2;
            }
            z1b z1bVar = z1bVarArr[i];
            if (z1bVar != null) {
                TL_stars.StarGift starGift = z1bVar.r;
                if ((starGift != null ? starGift : null) != null) {
                    if (starGift == null) {
                        starGift = null;
                    }
                    i2 += starGift.craft_chance_permille;
                }
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new tz(this, (byte) 21));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setOnAddGift(w7f w7fVar) {
        this.j0 = w7fVar;
    }

    public void setOnClose(Runnable runnable) {
        this.k0 = runnable;
    }

    public void setOnCraft(y7f y7fVar) {
        this.i0 = y7fVar;
    }

    public void setOnPendingTap(Runnable runnable) {
        this.l0 = runnable;
    }
}
