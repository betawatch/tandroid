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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class q3b extends FrameLayout {
    public final g3b[] E;
    public final an F;
    public final h3b G;
    public final LinearLayout H;
    public final jo I;
    public final jo J;
    public final gb9 K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final LinearLayout O;
    public j35[] P;
    public final FrameLayout Q;
    public final FrameLayout R;
    public final FrameLayout S;
    public final FrameLayout T;
    public um5 U;
    public final int[] V;
    public final int[] W;
    public final yxb a;
    public int a0;
    public final p3b b;
    public long b0;
    public final ImageView c;
    public TLRPC.Document c0;
    public final m7a[] d;
    public String d0;
    public final m7a e;
    public ArrayList e0;
    public final m3b f;
    public smc f0;
    public qmc g0;
    public final k3b h;
    public Runnable h0;
    public Runnable i0;
    public boolean j0;
    public boolean k0;
    public boolean l0;
    public Runnable m0;
    public final o3b[] n;
    public gb9 n0;
    public SpannableStringBuilder o0;
    public final kza r;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final g3b[] y;

    public q3b(Context context, final yxb yxbVar) {
        super(context);
        m7a[] m7aVarArr;
        int i = 6;
        this.V = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.W = new int[]{cyb.p1(0.08f, -1), cyb.p1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = yxbVar;
        p3b p3bVar = new p3b();
        this.b = p3bVar;
        Drawable e = o40.e(context, R.drawable.filled_forge);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        p3bVar.g = e;
        setBackground(p3bVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        addView(frameLayout, h3f.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.outline_question_mark);
        imageView.setBackground(new e4b(bm.M(24.0f), cyb.p1(0.08f, -1)));
        frameLayout.addView(imageView, h3f.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        final byte b = 0;
        imageView.setOnClickListener(new e3b(this, b));
        r9f.a(imageView);
        ImageView k = io4.k(context, R.drawable.msg_close);
        k.setBackground(new e4b(bm.M(24.0f), cyb.p1(0.08f, -1)));
        frameLayout.addView(k, h3f.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        byte b2 = 1;
        k.setOnClickListener(new e3b(this, b2));
        r9f.a(k);
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(hi6.M0(2131749692, null));
        addView(textView, h3f.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        addView(frameLayout2, h3f.e(-1, -1, rv7.D1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.S = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, h3f.e(-1, -1, rv7.D1));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.T = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, h3f.e(-1, -1, rv7.D1));
        kza kzaVar = new kza(context);
        this.r = kzaVar;
        kzaVar.setGravity(17);
        kzaVar.setTextSize(1, 13.0f);
        kzaVar.setTextColor(-1);
        frameLayout2.addView(kzaVar, h3f.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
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
        f73 f73Var = f73.h;
        layoutTransition.setInterpolator(2, f73Var);
        layoutTransition.setInterpolator(3, f73Var);
        layoutTransition.setInterpolator(0, f73Var);
        layoutTransition.setInterpolator(1, f73Var);
        layoutTransition.setInterpolator(4, f73Var);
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
        layoutTransition2.setInterpolator(2, f73Var);
        layoutTransition2.setInterpolator(3, f73Var);
        layoutTransition2.setInterpolator(0, f73Var);
        layoutTransition2.setInterpolator(1, f73Var);
        layoutTransition2.setInterpolator(4, f73Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new g3b[4];
        this.E = new g3b[4];
        for (int i2 = 0; i2 < 4; i2++) {
            LinearLayout linearLayout3 = this.w;
            g3b[] g3bVarArr = this.y;
            g3b g3bVar = new g3b(context);
            g3bVarArr[i2] = g3bVar;
            linearLayout3.addView(g3bVar, h3f.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i2].setOnClickListener(new e3b(this, b3));
        }
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout4 = this.w;
            g3b[] g3bVarArr2 = this.E;
            g3b g3bVar2 = new g3b(context);
            g3bVarArr2[i3] = g3bVar2;
            linearLayout4.addView(g3bVar2, h3f.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.E[i3].setOnClickListener(new e3b(this, b4));
        }
        this.n = new o3b[4];
        this.d = new m7a[6];
        int i4 = 0;
        while (true) {
            m7aVarArr = this.d;
            if (i4 >= i) {
                break;
            }
            byte b5 = i4 == 5 ? b2 : (byte) 0;
            m7a m7aVar = new m7a(context, (byte) 29);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new e4b(bm.M(24.0f), cyb.p1(0.08f, -1)));
            m7aVar.addView(frameLayout5, h3f.d(-1, -1.0f, rv7.D1, 2.0f, 2.0f, 2.0f, 2.0f));
            mf0 mf0Var = new mf0(context);
            mf0Var.setImageResource(R.drawable.large_forge);
            mf0Var.setAlpha(b5 != 0 ? 1.0f : 0.45f);
            int i5 = b5 != 0 ? 42 : 64;
            frameLayout5.addView(mf0Var, h3f.e(i5, i5, 17));
            if (b5 != 0) {
                mf0Var.setTranslationX(bm.M(-4.0f));
                l3b l3bVar = new l3b(context);
                m7aVar.c = l3bVar;
                l3bVar.e = bm.M(37.0f);
                l3bVar.a.setStrokeWidth(bm.O(4.66f));
                frameLayout5.addView(l3bVar, h3f.e(90, 90, 17));
                jo joVar = new jo(context, false, false, false);
                m7aVar.b = joVar;
                joVar.getDrawable().r(false, true);
                joVar.setTypeface(bm.o());
                joVar.setTextColor(-1);
                joVar.setTextSize(bm.M(14.0f));
                joVar.setGravity(17);
                joVar.setText("0%");
                frameLayout5.addView(joVar, h3f.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            m7aVarArr[i4] = m7aVar;
            i4++;
            i = 6;
            b2 = 1;
        }
        this.e = m7aVarArr[5];
        m3b m3bVar = new m3b(context);
        this.f = m3bVar;
        m3bVar.setVisibility(8);
        m3bVar.setAlpha(0.0f);
        addView(m3bVar, h3f.d(rv7.W4, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        k3b k3bVar = new k3b(context, this.d);
        this.h = k3bVar;
        addView(k3bVar, h3f.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        an anVar = new an(context);
        this.F = anVar;
        anVar.setTextSize(1, 12.0f);
        anVar.setTypeface(bm.o());
        anVar.setText(bm.H2(hi6.M0(2131749688, null), false, bm.M(1.0f), bm.M(1.0f)));
        anVar.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        anVar.setGravity(17);
        anVar.setTextColor(-1);
        anVar.setAlpha(this.e0 != null ? 1.0f : 0.25f);
        anVar.setBackground(new e4b(bm.M(14.0f), cyb.p1(0.08f, -1)));
        r9f.b(anVar, 0.02f, 1.2f);
        this.R.addView(anVar, h3f.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        anVar.setOnClickListener(new View.OnClickListener(this) { // from class: f3b
            public final /* synthetic */ q3b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b) {
                    case 0:
                        q3b q3bVar = this.b;
                        if (q3bVar.F.getAlpha() >= 1.0f && !q3bVar.j0 && !q3bVar.l0 && q3bVar.e0 != null) {
                            new x0b(q3bVar.getContext(), yxbVar, q3bVar.a0, q3bVar.d0, q3bVar.e0, true).show();
                            break;
                        }
                        break;
                    default:
                        q3b q3bVar2 = this.b;
                        LinearLayout linearLayout5 = q3bVar2.H;
                        o3b[] o3bVarArr = q3bVar2.n;
                        if (q3bVar2.getAlpha() >= 1.0f && !q3bVar2.j0) {
                            if (q3bVar2.l0) {
                                q3bVar2.b(q3bVar2.a0, q3bVar2.b0, q3bVar2.c0, q3bVar2.d0);
                                break;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                int i6 = 0;
                                while (true) {
                                    if (i6 < o3bVarArr.length) {
                                        o3b o3bVar = o3bVarArr[i6];
                                        if (o3bVar != null) {
                                            TL_stars.StarGift starGift = o3bVar.r;
                                            if ((starGift != null ? starGift : null) != null) {
                                                arrayList.add(starGift != null ? starGift : null);
                                            }
                                        }
                                        i6++;
                                    } else if (!arrayList.isEmpty() && q3bVar2.f0 != null) {
                                        for (o3b o3bVar2 : o3bVarArr) {
                                            if (o3bVar2 != null && o3bVar2.n) {
                                                e41 I = new m41(q3bVar2, yxbVar).I(R.raw.timer_toast, hi6.M0(2131749710, null), hi6.M0(2131749709, null));
                                                i31 i31Var = I.e;
                                                if (i31Var instanceof b41) {
                                                    b41 b41Var = (b41) i31Var;
                                                    fd6 fd6Var = b41Var.b;
                                                    fd6 fd6Var2 = b41Var.c;
                                                    fd6Var.setTextSize(1, 15.0f);
                                                    fd6Var2.setTextSize(1, 15.0f);
                                                    fd6Var.setPadding(bm.M(4.0f), 0, bm.M(16.0f), 0);
                                                    fd6Var2.setPadding(bm.M(4.0f), 0, bm.M(16.0f), 0);
                                                }
                                                q3b.a(I);
                                                I.j();
                                                break;
                                            }
                                        }
                                        TextView textView2 = q3bVar2.L;
                                        q3bVar2.j0 = true;
                                        q3bVar2.l0 = false;
                                        um5 um5Var = q3bVar2.U;
                                        if (um5Var != null) {
                                            um5Var.f(true);
                                            q3bVar2.U = null;
                                        }
                                        textView2.setText("");
                                        q3bVar2.M.setText(hi6.a0(null, null, 2131749713, fc.K0(q3bVar2.getGiftsSuccessChance())));
                                        for (int i7 = 0; i7 < o3bVarArr.length; i7++) {
                                            o3b o3bVar3 = o3bVarArr[i7];
                                            if (o3bVar3 != null) {
                                                o3bVar3.setClickable(false);
                                                o3b o3bVar4 = o3bVarArr[i7];
                                                TL_stars.StarGift starGift2 = o3bVar4.r;
                                                if (starGift2 == null) {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 == null) {
                                                    o3bVar4.animate().alpha(0.0f).start();
                                                }
                                            }
                                        }
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 < o3bVarArr.length) {
                                                o3b o3bVar5 = o3bVarArr[i8];
                                                if (o3bVar5 != null) {
                                                    TL_stars.StarGift starGift3 = o3bVar5.r;
                                                    if ((starGift3 != null ? starGift3 : null) != null) {
                                                        if (starGift3 == null) {
                                                            starGift3 = null;
                                                        }
                                                        textView2.setText(starGift3.title + " #" + hi6.E(starGift3.num, ','));
                                                    }
                                                }
                                                i8++;
                                            }
                                        }
                                        q3bVar2.R.animate().alpha(0.0f).start();
                                        linearLayout5.animate().alpha(0.0f).start();
                                        q3bVar2.S.animate().alpha(1.0f).start();
                                        q3bVar2.Q.animate().alpha(0.25f).start();
                                        q3bVar2.K.d();
                                        ArrayList arrayList2 = new ArrayList();
                                        for (o3b o3bVar6 : o3bVarArr) {
                                            TL_stars.StarGift starGift4 = o3bVar6.r;
                                            if ((starGift4 != null ? starGift4 : null) != null) {
                                                if (starGift4 == null) {
                                                    starGift4 = null;
                                                }
                                                arrayList2.add(starGift4);
                                            }
                                        }
                                        q3bVar2.f0.a(arrayList2, new bh7(q3bVar2, arrayList2, (byte) 12), new zea(q3bVar2, (byte) 21));
                                        break;
                                    } else {
                                        bm.E3(linearLayout5);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        this.R.addView(this.w, h3f.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.R.addView(this.x, h3f.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.H = linearLayout5;
        linearLayout5.setOrientation(1);
        h3b h3bVar = new h3b();
        this.G = h3bVar;
        linearLayout5.setBackground(h3bVar);
        h3bVar.a(cyb.p1(0.08f, -1), cyb.p1(0.08f, -1));
        r9f.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, h3f.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        final byte b6 = 1;
        linearLayout5.setOnClickListener(new View.OnClickListener(this) { // from class: f3b
            public final /* synthetic */ q3b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b6) {
                    case 0:
                        q3b q3bVar = this.b;
                        if (q3bVar.F.getAlpha() >= 1.0f && !q3bVar.j0 && !q3bVar.l0 && q3bVar.e0 != null) {
                            new x0b(q3bVar.getContext(), yxbVar, q3bVar.a0, q3bVar.d0, q3bVar.e0, true).show();
                            break;
                        }
                        break;
                    default:
                        q3b q3bVar2 = this.b;
                        LinearLayout linearLayout52 = q3bVar2.H;
                        o3b[] o3bVarArr = q3bVar2.n;
                        if (q3bVar2.getAlpha() >= 1.0f && !q3bVar2.j0) {
                            if (q3bVar2.l0) {
                                q3bVar2.b(q3bVar2.a0, q3bVar2.b0, q3bVar2.c0, q3bVar2.d0);
                                break;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                int i6 = 0;
                                while (true) {
                                    if (i6 < o3bVarArr.length) {
                                        o3b o3bVar = o3bVarArr[i6];
                                        if (o3bVar != null) {
                                            TL_stars.StarGift starGift = o3bVar.r;
                                            if ((starGift != null ? starGift : null) != null) {
                                                arrayList.add(starGift != null ? starGift : null);
                                            }
                                        }
                                        i6++;
                                    } else if (!arrayList.isEmpty() && q3bVar2.f0 != null) {
                                        for (o3b o3bVar2 : o3bVarArr) {
                                            if (o3bVar2 != null && o3bVar2.n) {
                                                e41 I = new m41(q3bVar2, yxbVar).I(R.raw.timer_toast, hi6.M0(2131749710, null), hi6.M0(2131749709, null));
                                                i31 i31Var = I.e;
                                                if (i31Var instanceof b41) {
                                                    b41 b41Var = (b41) i31Var;
                                                    fd6 fd6Var = b41Var.b;
                                                    fd6 fd6Var2 = b41Var.c;
                                                    fd6Var.setTextSize(1, 15.0f);
                                                    fd6Var2.setTextSize(1, 15.0f);
                                                    fd6Var.setPadding(bm.M(4.0f), 0, bm.M(16.0f), 0);
                                                    fd6Var2.setPadding(bm.M(4.0f), 0, bm.M(16.0f), 0);
                                                }
                                                q3b.a(I);
                                                I.j();
                                                break;
                                            }
                                        }
                                        TextView textView2 = q3bVar2.L;
                                        q3bVar2.j0 = true;
                                        q3bVar2.l0 = false;
                                        um5 um5Var = q3bVar2.U;
                                        if (um5Var != null) {
                                            um5Var.f(true);
                                            q3bVar2.U = null;
                                        }
                                        textView2.setText("");
                                        q3bVar2.M.setText(hi6.a0(null, null, 2131749713, fc.K0(q3bVar2.getGiftsSuccessChance())));
                                        for (int i7 = 0; i7 < o3bVarArr.length; i7++) {
                                            o3b o3bVar3 = o3bVarArr[i7];
                                            if (o3bVar3 != null) {
                                                o3bVar3.setClickable(false);
                                                o3b o3bVar4 = o3bVarArr[i7];
                                                TL_stars.StarGift starGift2 = o3bVar4.r;
                                                if (starGift2 == null) {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 == null) {
                                                    o3bVar4.animate().alpha(0.0f).start();
                                                }
                                            }
                                        }
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 < o3bVarArr.length) {
                                                o3b o3bVar5 = o3bVarArr[i8];
                                                if (o3bVar5 != null) {
                                                    TL_stars.StarGift starGift3 = o3bVar5.r;
                                                    if ((starGift3 != null ? starGift3 : null) != null) {
                                                        if (starGift3 == null) {
                                                            starGift3 = null;
                                                        }
                                                        textView2.setText(starGift3.title + " #" + hi6.E(starGift3.num, ','));
                                                    }
                                                }
                                                i8++;
                                            }
                                        }
                                        q3bVar2.R.animate().alpha(0.0f).start();
                                        linearLayout52.animate().alpha(0.0f).start();
                                        q3bVar2.S.animate().alpha(1.0f).start();
                                        q3bVar2.Q.animate().alpha(0.25f).start();
                                        q3bVar2.K.d();
                                        ArrayList arrayList2 = new ArrayList();
                                        for (o3b o3bVar6 : o3bVarArr) {
                                            TL_stars.StarGift starGift4 = o3bVar6.r;
                                            if ((starGift4 != null ? starGift4 : null) != null) {
                                                if (starGift4 == null) {
                                                    starGift4 = null;
                                                }
                                                arrayList2.add(starGift4);
                                            }
                                        }
                                        q3bVar2.f0.a(arrayList2, new bh7(q3bVar2, arrayList2, (byte) 12), new zea(q3bVar2, (byte) 21));
                                        break;
                                    } else {
                                        bm.E3(linearLayout52);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        jo joVar2 = new jo(context, false, false, false);
        this.I = joVar2;
        joVar2.setTypeface(bm.o());
        joVar2.setGravity(17);
        joVar2.setTextColor(cyb.p1(0.75f, -1));
        joVar2.setText(hi6.M0(2131749734, null));
        joVar2.setTextSize(bm.M(14.0f));
        linearLayout5.addView(joVar2, h3f.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        jo joVar3 = new jo(context, false, false, false);
        this.J = joVar3;
        joVar3.getDrawable().r(true, false);
        joVar3.setGravity(17);
        joVar3.setTextColor(cyb.p1(0.75f, -1));
        joVar3.setText(bm.V2(hi6.a0(null, null, 2131749700, "0%")));
        joVar3.setTextSize(bm.M(12.0f));
        linearLayout5.addView(joVar3, h3f.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        gb9 gb9Var = new gb9(context);
        this.K = gb9Var;
        gb9Var.setAutoRepeat(true);
        gb9Var.f(R.raw.gift_crafting, 30, 30, null);
        linearLayout6.addView(gb9Var, h3f.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(bm.o());
        textView2.setGravity(17);
        textView2.setText(hi6.M0(2131749711, null));
        linearLayout6.addView(textView2, h3f.t(-2, -2, 17, 0, 0, 0, 0));
        this.S.addView(linearLayout6, h3f.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.L = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(cyb.p1(0.5f, -1));
        textView3.setTypeface(bm.o());
        textView3.setGravity(17);
        TextView l = ct8.l(this.S, textView3, h3f.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setTypeface(bm.o());
        l.setGravity(17);
        l.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        l.setBackground(new e4b(bm.M(14.0f), cyb.p1(0.08f, -1)));
        TextView l2 = ct8.l(this.S, l, h3f.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        l2.setTextSize(1, 13.0f);
        l2.setTextColor(cyb.p1(0.5f, -1));
        ps9.p(l2, 17, null, 2131749712);
        TextView l3 = ct8.l(this.S, l2, h3f.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        l3.setText(hi6.M0(2131749725, null));
        l3.setTextColor(-505270);
        l3.setTextSize(1, 20.0f);
        l3.setTypeface(bm.o());
        l3.setGravity(17);
        TextView l4 = ct8.l(this.T, l3, h3f.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.N = l4;
        l4.setTextColor(-17253);
        l4.setTextSize(1, 13.0f);
        l4.setGravity(17);
        this.T.addView(l4, h3f.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.O = linearLayout7;
        linearLayout7.setOrientation(0);
        this.T.addView(linearLayout7, h3f.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.P = null;
        e(true);
    }

    public static void a(e41 e41Var) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-11841184);
        gradientDrawable.setCornerRadius(bm.M(100.0f));
        i31 i31Var = e41Var.e;
        i31Var.setCustomBackground(gradientDrawable);
        e41Var.l = true;
        i31Var.pillStyle = true;
        i31Var.f();
    }

    public final void b(int i, long j, TLRPC.Document document, String str) {
        o3b[] o3bVarArr;
        this.a0 = i;
        this.b0 = j;
        this.c0 = document;
        this.d0 = str;
        this.j0 = false;
        this.l0 = false;
        int i2 = 0;
        while (true) {
            o3bVarArr = this.n;
            if (i2 >= o3bVarArr.length) {
                break;
            }
            o3b o3bVar = o3bVarArr[i2];
            if (o3bVar != null) {
                bm.E2(o3bVar);
            }
            i2++;
        }
        k3b k3bVar = this.h;
        View[] viewArr = k3bVar.a;
        j3b j3bVar = k3bVar.I;
        if (j3bVar != null) {
            j3bVar.e = true;
            j3bVar.l = false;
            j3bVar.a.I = null;
            k3bVar.I = null;
        }
        ValueAnimator valueAnimator = k3bVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            k3bVar.H = null;
        }
        k3bVar.G = -1;
        k3bVar.F = 0.0f;
        k3bVar.w.clear();
        k3bVar.x.clear();
        k3bVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            k3bVar.E[i3] = 0.0f;
        }
        k3bVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            k3bVar.addView(viewArr[i4], h3f.e(rv7.s1, rv7.s1, 17));
        }
        Matrix.setIdentityM(k3bVar.c, 0);
        k3bVar.e = 0.0f;
        k3bVar.d = 0.0f;
        k3bVar.f = true;
        o3b o3bVar2 = new o3b(getContext());
        o3bVarArr[0] = o3bVar2;
        addView(o3bVar2, h3f.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        o3b o3bVar3 = new o3b(getContext());
        o3bVarArr[1] = o3bVar3;
        addView(o3bVar3, h3f.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        o3b o3bVar4 = new o3b(getContext());
        o3bVarArr[2] = o3bVar4;
        addView(o3bVar4, h3f.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        o3b o3bVar5 = new o3b(getContext());
        o3bVarArr[3] = o3bVar5;
        addView(o3bVar5, h3f.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < o3bVarArr.length; i5++) {
            r9f.a(o3bVarArr[i5]);
            o3bVarArr[i5].setClickable(true);
            o3bVarArr[i5].setOnClickListener(new e3b(this, (byte) 4));
        }
        e(false);
        this.j0 = false;
        FrameLayout frameLayout = this.R;
        frameLayout.animate().cancel();
        frameLayout.setAlpha(1.0f);
        LinearLayout linearLayout = this.H;
        linearLayout.animate().cancel();
        linearLayout.setAlpha(1.0f);
        FrameLayout frameLayout2 = this.S;
        frameLayout2.animate().cancel();
        frameLayout2.setAlpha(0.0f);
        FrameLayout frameLayout3 = this.T;
        frameLayout3.animate().cancel();
        frameLayout3.setAlpha(0.0f);
        FrameLayout frameLayout4 = this.Q;
        frameLayout4.animate().cancel();
        frameLayout4.setAlpha(1.0f);
        this.F.setAlpha(this.s ? 0.0f : this.e0 != null ? 1.0f : 0.25f);
        m3b m3bVar = this.f;
        m3bVar.setVisibility(8);
        m3bVar.setAlpha(0.0f);
        String M0 = hi6.M0(2131749734, null);
        jo joVar = this.I;
        joVar.setText(M0);
        joVar.setTranslationY(0.0f);
        this.J.setAlpha(1.0f);
        e05.c(i).j(j, new no1(this, j, j, (byte) 2));
    }

    public final void c(g3b g3bVar) {
        if (g3bVar.d != null) {
            d(g3bVar, bm.V2(hi6.G(Math.round(g3bVar.f * 100.0f), "GiftCraftBackdropChance", g3bVar.d.name)));
        } else if (g3bVar.e != null) {
            d(g3bVar, bm.V2(hi6.G(Math.round(g3bVar.f * 100.0f), "GiftCraftSymbolChance", g3bVar.e.name)));
        }
    }

    public final void d(g3b g3bVar, SpannableStringBuilder spannableStringBuilder) {
        um5 um5Var = this.U;
        if (um5Var != null) {
            um5Var.f(true);
            this.U = null;
        }
        if (this.j0 || this.l0) {
            return;
        }
        View view = g3bVar.getParent() instanceof View ? (View) g3bVar.getParent() : null;
        float x = g3bVar.getX() + (view != null ? view.getX() : 0.0f);
        float y = g3bVar.getY() + (view != null ? view.getY() : 0.0f);
        um5 um5Var2 = new um5(getContext(), 3);
        this.U = um5Var2;
        um5Var2.q(true);
        this.U.u(spannableStringBuilder);
        um5 um5Var3 = this.U;
        um5Var3.h = um5.a(um5Var3.getText(), this.U.getTextPaint());
        um5 um5Var4 = this.U;
        um5Var4.L = Layout.Alignment.ALIGN_CENTER;
        um5Var4.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        addView(this.U, h3f.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.U.setTranslationY(y - bm.M(100.0f));
        this.U.p(0.0f, ((g3bVar.getWidth() / 2.0f) + x) - bm.M(2.0f));
        this.U.w();
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x04aa, code lost:
    
        if (r3 != null) goto L179;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(boolean z) {
        int i;
        o3b[] o3bVarArr;
        HashMap hashMap;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop;
        int i2;
        HashMap hashMap2;
        boolean z2;
        g3b[] g3bVarArr;
        TL_stars.starGiftAttributePattern stargiftattributepattern;
        LinearLayout linearLayout;
        boolean z3;
        TL_stars.StarGift starGift;
        int i3;
        int giftsSelectedCount = getGiftsSelectedCount();
        float giftsSuccessChance = getGiftsSuccessChance() / 10.0f;
        m7a m7aVar = this.e;
        jo joVar = (jo) m7aVar.b;
        boolean z4 = true;
        if (joVar != null) {
            joVar.c(Math.round(giftsSuccessChance) + "%", z, true);
            l3b l3bVar = (l3b) m7aVar.c;
            float f = giftsSuccessChance / 100.0f;
            l3bVar.d = f;
            if (!z) {
                l3bVar.b.e(true, f);
            }
            l3bVar.invalidate();
        }
        jo joVar2 = this.J;
        int i4 = 0;
        if (giftsSelectedCount <= 0) {
            if (this.o0 == null) {
                this.o0 = new SpannableStringBuilder("+");
                ip2 ip2Var = new ip2(R.drawable.filled_add_album, 0);
                ip2Var.I = 0.65f;
                ip2Var.J = 0.65f;
                SpannableStringBuilder spannableStringBuilder = this.o0;
                spannableStringBuilder.setSpan(ip2Var, 0, spannableStringBuilder.length(), 33);
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(hi6.M0(2131749733, null));
            bm.L2(spannableStringBuilder2, this.o0, "+");
            joVar2.setText(spannableStringBuilder2);
        } else {
            joVar2.setText(bm.V2(hi6.a0(null, null, 2131749700, fc.K0(getGiftsSuccessChance()))));
        }
        int i5 = (giftsSelectedCount == 0 ? 0 : giftsSelectedCount < 4 ? 1 : 2) << 1;
        int[] iArr = this.W;
        int i6 = i5 + 1;
        this.G.a(iArr[i5], iArr[i6]);
        int[] iArr2 = this.V;
        this.b.a(iArr2[i5], iArr2[i6]);
        this.f.a(iArr[i6], iArr[i5]);
        if (this.c0 != null) {
            TL_stars.StarGift firstGift = getFirstGift();
            kza kzaVar = this.r;
            if (firstGift != null) {
                SpannableString spannableString = new SpannableString("x");
                i = 3;
                spannableString.setSpan(new bn(this.c0, kzaVar.getPaint().getFontMetricsInt()), 0, spannableString.length(), 33);
                kzaVar.setText(TextUtils.concat(bm.V2(hi6.M0(2131749696, null)), "\n", spannableString, " ", bm.V2(hi6.a0(null, null, 2131749695, this.d0, hi6.E(firstGift.num, ',')))));
            } else {
                i = 3;
                SpannableString spannableString2 = new SpannableString("x");
                spannableString2.setSpan(new bn(this.c0, kzaVar.getPaint().getFontMetricsInt()), 0, spannableString2.length(), 33);
                kzaVar.setText(TextUtils.concat(bm.V2(hi6.M0(2131749694, null)), "\n", spannableString2, " ", bm.V2(hi6.a0(null, null, 2131749693, this.d0))));
            }
        } else {
            i = 3;
        }
        int[][] iArr3 = lj7.s1(this.a0).Y3;
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            o3bVarArr = this.n;
            if (i7 >= o3bVarArr.length) {
                break;
            }
            o3b o3bVar = o3bVarArr[i7];
            if (o3bVar != null) {
                TL_stars.StarGift starGift2 = o3bVar.r;
                if ((starGift2 != null ? starGift2 : null) != null) {
                    i8++;
                    if (starGift2 == null) {
                        starGift2 = null;
                    }
                    TL_stars.starGiftAttributePattern stargiftattributepattern2 = (TL_stars.starGiftAttributePattern) d7b.i(starGift2.attributes, TL_stars.starGiftAttributePattern.class);
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = (TL_stars.starGiftAttributeBackdrop) d7b.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    hashMap3.put(Integer.valueOf(stargiftattributebackdrop2.backdrop_id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap3, Integer.valueOf(stargiftattributebackdrop2.backdrop_id), 0)).intValue() + 1));
                    hashMap4.put(Long.valueOf(stargiftattributepattern2.document.id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap4, Long.valueOf(stargiftattributepattern2.document.id), 0)).intValue() + 1));
                }
            }
            i7++;
        }
        boolean isEmpty = hashMap3.isEmpty();
        g3b[] g3bVarArr2 = this.y;
        if (isEmpty) {
            g3b g3bVar = g3bVarArr2[0];
            g3bVar.a(null);
            g3bVar.c(true, 0.0f);
            arrayList.add(g3bVar);
            for (int i9 = 1; i9 < 4; i9++) {
                g3bVarArr2[i9].setVisibility(8);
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
                    if (i12 >= o3bVarArr.length) {
                        stargiftattributebackdrop = null;
                        break;
                    }
                    o3b o3bVar2 = o3bVarArr[i12];
                    if (o3bVar2 != null) {
                        TL_stars.StarGift starGift3 = o3bVar2.r;
                        if ((starGift3 != null ? starGift3 : null) != null) {
                            if (starGift3 == null) {
                                starGift3 = null;
                            }
                            stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) d7b.i(starGift3.attributes, TL_stars.starGiftAttributeBackdrop.class);
                            if (stargiftattributebackdrop.backdrop_id == intValue) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                    i12++;
                }
                if (stargiftattributebackdrop != null) {
                    g3b g3bVar2 = g3bVarArr2[i11];
                    g3bVar2.a(stargiftattributebackdrop);
                    i2 = size;
                    int[] iArr4 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    int i13 = intValue2 - 1;
                    hashMap2 = hashMap4;
                    g3bVar2.c(z5, iArr4[Utilities.j(i13, iArr4.length - 1, 0)] / 1000.0f);
                    arrayList.add(g3bVar2);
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
                g3bVarArr2[i14].setVisibility(8);
            }
        }
        boolean isEmpty2 = hashMap.isEmpty();
        g3b[] g3bVarArr3 = this.E;
        if (isEmpty2) {
            g3b g3bVar3 = g3bVarArr3[0];
            g3bVar3.b(null);
            g3bVar3.c(true, 0.0f);
            arrayList.add(g3bVar3);
            for (int i15 = 1; i15 < 4; i15++) {
                g3bVarArr3[i15].setVisibility(8);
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
                    if (i18 >= o3bVarArr.length) {
                        g3bVarArr = g3bVarArr3;
                        stargiftattributepattern = null;
                        break;
                    }
                    o3b o3bVar3 = o3bVarArr[i18];
                    if (o3bVar3 != null) {
                        TL_stars.StarGift starGift4 = o3bVar3.r;
                        if ((starGift4 != null ? starGift4 : null) != null) {
                            if (starGift4 == null) {
                                starGift4 = null;
                            }
                            TL_stars.starGiftAttributePattern stargiftattributepattern3 = (TL_stars.starGiftAttributePattern) d7b.i(starGift4.attributes, TL_stars.starGiftAttributePattern.class);
                            if (stargiftattributepattern3 != null) {
                                g3bVarArr = g3bVarArr3;
                                if (stargiftattributepattern3.document.id == longValue) {
                                    stargiftattributepattern = stargiftattributepattern3;
                                    break;
                                } else {
                                    i18++;
                                    g3bVarArr3 = g3bVarArr;
                                }
                            }
                        }
                    }
                    g3bVarArr = g3bVarArr3;
                    i18++;
                    g3bVarArr3 = g3bVarArr;
                }
                if (stargiftattributepattern != null) {
                    int i19 = i16 + 1;
                    g3b g3bVar4 = g3bVarArr[i16];
                    g3bVar4.b(stargiftattributepattern);
                    int[] iArr5 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    g3bVar4.c(true, iArr5[Utilities.j(intValue3 - 1, iArr5.length - 1, 0)] / 1000.0f);
                    arrayList.add(g3bVar4);
                    i16 = i19;
                }
                g3bVarArr3 = g3bVarArr;
            }
            g3b[] g3bVarArr4 = g3bVarArr3;
            z2 = true;
            while (i16 < 4) {
                g3bVarArr4[i16].setVisibility(8);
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
            g3b g3bVar5 = (g3b) arrayList.get(i20);
            if (!this.s || i20 < arrayList.size() / 2.0f) {
                linearLayout = this.w;
            }
            if (g3bVar5.getParent() != linearLayout) {
                ViewParent parent = g3bVar5.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                    boolean z6 = layoutTransition != null ? z2 : false;
                    i3 = i;
                    if (z6) {
                        layoutTransition.disableTransitionType(i3);
                    }
                    viewGroup.removeView(g3bVar5);
                    if (z6) {
                        layoutTransition.enableTransitionType(i3);
                    }
                    g3bVar5.animate().cancel();
                    g3bVar5.clearAnimation();
                    g3bVar5.setTranslationX(0.0f);
                    g3bVar5.setTranslationY(0.0f);
                    g3bVar5.setTranslationZ(0.0f);
                    g3bVar5.setAlpha(0.0f);
                    g3bVar5.setScaleX(1.0f);
                    g3bVar5.setScaleY(1.0f);
                    g3bVar5.setRotation(0.0f);
                    g3bVar5.setRotationX(0.0f);
                    g3bVar5.setRotationY(0.0f);
                } else {
                    i3 = i;
                }
                linearLayout.addView(g3bVar5, h3f.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            } else {
                i3 = i;
            }
            g3bVar5.setVisibility(0);
            i20++;
            i = i3;
        }
        linearLayout.animate().alpha(this.s ? 1.0f : 0.0f);
        this.F.animate().alpha(this.s ? 0.0f : this.e0 != null ? 1.0f : 0.25f);
        boolean z7 = z2;
        for (int i21 = 0; i21 < o3bVarArr.length; i21++) {
            o3b o3bVar4 = o3bVarArr[i21];
            if (o3bVar4 != null) {
                TL_stars.StarGift starGift5 = o3bVar4.r;
                if (starGift5 == null) {
                    starGift5 = null;
                }
                if (starGift5 != null) {
                    int i22 = R.drawable.msg_close;
                    if (z7) {
                        int i23 = i21 + 1;
                        while (true) {
                            if (i23 >= o3bVarArr.length) {
                                break;
                            }
                            o3b o3bVar5 = o3bVarArr[i23];
                            if (o3bVar5 != null) {
                                starGift = o3bVar5.r;
                                if ((starGift != null ? starGift : null) != null) {
                                }
                            }
                            i23++;
                        }
                        starGift = null;
                        o3b o3bVar6 = o3bVarArr[i21];
                        boolean z8 = (starGift == null || TextUtils.isEmpty(starGift.gift_address)) ? false : z2;
                        ImageView imageView = o3bVar6.f;
                        imageView.setScaleX(0.8f);
                        imageView.setScaleY(0.8f);
                        o3bVar6.s = z8;
                        if (z8) {
                            i22 = R.drawable.mini_replace2;
                        }
                        imageView.setImageResource(i22);
                        z3 = false;
                    } else {
                        ImageView imageView2 = o3bVar4.f;
                        imageView2.setScaleX(0.8f);
                        imageView2.setScaleY(0.8f);
                        z3 = false;
                        o3bVar4.s = false;
                        imageView2.setImageResource(R.drawable.msg_close);
                    }
                    z7 = z3;
                }
            }
        }
    }

    public TL_stars.StarGift getFirstGift() {
        int i = 0;
        while (true) {
            o3b[] o3bVarArr = this.n;
            if (i >= o3bVarArr.length) {
                return null;
            }
            o3b o3bVar = o3bVarArr[i];
            if (o3bVar != null) {
                TL_stars.StarGift starGift = o3bVar.r;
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
            o3b[] o3bVarArr = this.n;
            if (i >= o3bVarArr.length) {
                return i2;
            }
            o3b o3bVar = o3bVarArr[i];
            if (o3bVar != null) {
                TL_stars.StarGift starGift = o3bVar.r;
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
            o3b[] o3bVarArr = this.n;
            if (i >= o3bVarArr.length) {
                return i2;
            }
            o3b o3bVar = o3bVarArr[i];
            if (o3bVar != null) {
                TL_stars.StarGift starGift = o3bVar.r;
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
        setTag(R.id.bulletin_delegate_tag, new dz(this, (byte) 20));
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

    public void setOnAddGift(qmc qmcVar) {
        this.g0 = qmcVar;
    }

    public void setOnClose(Runnable runnable) {
        this.h0 = runnable;
    }

    public void setOnCraft(smc smcVar) {
        this.f0 = smcVar;
    }

    public void setOnPendingTap(Runnable runnable) {
        this.i0 = runnable;
    }
}
