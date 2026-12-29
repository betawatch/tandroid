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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class u3b extends FrameLayout {
    public final k3b[] H;
    public final mn I;
    public final l3b J;
    public final LinearLayout K;
    public final vo L;
    public final vo M;
    public final lc9 N;
    public final TextView O;
    public final TextView P;
    public final TextView Q;
    public final LinearLayout R;
    public q45[] S;
    public final FrameLayout T;
    public final FrameLayout U;
    public final FrameLayout V;
    public final FrameLayout W;
    public final ule a;
    public an5 a0;
    public final t3b b;
    public final int[] b0;
    public final ImageView c;
    public final int[] c0;
    public final daa[] d;
    public int d0;
    public final daa e;
    public long e0;
    public final q3b f;
    public TLRPC.Document f0;
    public String g0;
    public final o3b h;
    public ArrayList h0;
    public pbf i0;
    public nbf j0;
    public Runnable k0;
    public Runnable l0;
    public boolean m0;
    public final s3b[] n;
    public boolean n0;
    public boolean o0;
    public Runnable p0;
    public lc9 q0;
    public final qza r;
    public SpannableStringBuilder r0;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final k3b[] y;

    public u3b(Context context, final ule uleVar) {
        super(context);
        daa[] daaVarArr;
        int i = 6;
        this.b0 = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.c0 = new int[]{yle.q1(0.08f, -1), yle.q1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = uleVar;
        t3b t3bVar = new t3b();
        this.b = t3bVar;
        Drawable e = h50.e(context, R.drawable.filled_forge);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        t3bVar.g = e;
        setBackground(t3bVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        addView(frameLayout, euh.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.outline_question_mark);
        imageView.setBackground(new i4b(nm.M(24.0f), yle.q1(0.08f, -1)));
        frameLayout.addView(imageView, euh.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        final byte b = 0;
        imageView.setOnClickListener(new i3b(this, b));
        u0i.a(imageView);
        ImageView l = sh4.l(context, R.drawable.msg_close);
        l.setBackground(new i4b(nm.M(24.0f), yle.q1(0.08f, -1)));
        frameLayout.addView(l, euh.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        byte b2 = 1;
        l.setOnClickListener(new i3b(this, b2));
        u0i.a(l);
        TextView textView = new TextView(context);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(fj6.M0(2131749621, null));
        addView(textView, euh.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.U = frameLayout2;
        addView(frameLayout2, euh.e(-1, -1, ex7.D1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.V = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, euh.e(-1, -1, ex7.D1));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.W = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, euh.e(-1, -1, ex7.D1));
        qza qzaVar = new qza(context);
        this.r = qzaVar;
        qzaVar.setGravity(17);
        qzaVar.setTextSize(1, 13.0f);
        qzaVar.setTextColor(-1);
        frameLayout2.addView(qzaVar, euh.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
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
        i63 i63Var = i63.h;
        layoutTransition.setInterpolator(2, i63Var);
        layoutTransition.setInterpolator(3, i63Var);
        layoutTransition.setInterpolator(0, i63Var);
        layoutTransition.setInterpolator(1, i63Var);
        layoutTransition.setInterpolator(4, i63Var);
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
        layoutTransition2.setInterpolator(2, i63Var);
        layoutTransition2.setInterpolator(3, i63Var);
        layoutTransition2.setInterpolator(0, i63Var);
        layoutTransition2.setInterpolator(1, i63Var);
        layoutTransition2.setInterpolator(4, i63Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new k3b[4];
        this.H = new k3b[4];
        for (int i2 = 0; i2 < 4; i2++) {
            LinearLayout linearLayout3 = this.w;
            k3b[] k3bVarArr = this.y;
            k3b k3bVar = new k3b(context);
            k3bVarArr[i2] = k3bVar;
            linearLayout3.addView(k3bVar, euh.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i2].setOnClickListener(new i3b(this, b3));
        }
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout4 = this.w;
            k3b[] k3bVarArr2 = this.H;
            k3b k3bVar2 = new k3b(context);
            k3bVarArr2[i3] = k3bVar2;
            linearLayout4.addView(k3bVar2, euh.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.H[i3].setOnClickListener(new i3b(this, b4));
        }
        this.n = new s3b[4];
        this.d = new daa[6];
        int i4 = 0;
        while (true) {
            daaVarArr = this.d;
            if (i4 >= i) {
                break;
            }
            byte b5 = i4 == 5 ? b2 : (byte) 0;
            daa daaVar = new daa(context);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new i4b(nm.M(24.0f), yle.q1(0.08f, -1)));
            daaVar.addView(frameLayout5, euh.d(-1, -1.0f, ex7.D1, 2.0f, 2.0f, 2.0f, 2.0f));
            cg0 cg0Var = new cg0(context);
            cg0Var.setImageResource(R.drawable.large_forge);
            cg0Var.setAlpha(b5 != 0 ? 1.0f : 0.45f);
            int i5 = b5 != 0 ? 42 : 64;
            frameLayout5.addView(cg0Var, euh.e(i5, i5, 17));
            if (b5 != 0) {
                cg0Var.setTranslationX(nm.M(-4.0f));
                p3b p3bVar = new p3b(context);
                daaVar.c = p3bVar;
                p3bVar.e = nm.M(37.0f);
                p3bVar.a.setStrokeWidth(nm.O(4.66f));
                frameLayout5.addView(p3bVar, euh.e(90, 90, 17));
                vo voVar = new vo(context, false, false, false);
                daaVar.b = voVar;
                voVar.getDrawable().r(false, true);
                voVar.setTypeface(nm.o());
                voVar.setTextColor(-1);
                voVar.setTextSize(nm.M(14.0f));
                voVar.setGravity(17);
                voVar.setText("0%");
                frameLayout5.addView(voVar, euh.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            daaVarArr[i4] = daaVar;
            i4++;
            i = 6;
            b2 = 1;
        }
        this.e = daaVarArr[5];
        q3b q3bVar = new q3b(context);
        this.f = q3bVar;
        q3bVar.setVisibility(8);
        q3bVar.setAlpha(0.0f);
        addView(q3bVar, euh.d(ex7.W4, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        o3b o3bVar = new o3b(context, this.d);
        this.h = o3bVar;
        addView(o3bVar, euh.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        mn mnVar = new mn(context);
        this.I = mnVar;
        mnVar.setTextSize(1, 12.0f);
        mnVar.setTypeface(nm.o());
        mnVar.setText(nm.J2(fj6.M0(2131749617, null), false, nm.M(1.0f), nm.M(1.0f)));
        mnVar.setPadding(nm.M(9.0f), 0, nm.M(9.0f), 0);
        mnVar.setGravity(17);
        mnVar.setTextColor(-1);
        mnVar.setAlpha(this.h0 != null ? 1.0f : 0.25f);
        mnVar.setBackground(new i4b(nm.M(14.0f), yle.q1(0.08f, -1)));
        u0i.b(mnVar, 0.02f, 1.2f);
        this.U.addView(mnVar, euh.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        mnVar.setOnClickListener(new View.OnClickListener(this) { // from class: j3b
            public final /* synthetic */ u3b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b) {
                    case 0:
                        u3b u3bVar = this.b;
                        if (u3bVar.I.getAlpha() >= 1.0f && !u3bVar.m0 && !u3bVar.o0 && u3bVar.h0 != null) {
                            new a1b(u3bVar.getContext(), uleVar, u3bVar.d0, u3bVar.g0, u3bVar.h0, true).show();
                            break;
                        }
                        break;
                    default:
                        u3b u3bVar2 = this.b;
                        LinearLayout linearLayout5 = u3bVar2.K;
                        s3b[] s3bVarArr = u3bVar2.n;
                        if (u3bVar2.getAlpha() >= 1.0f && !u3bVar2.m0) {
                            if (u3bVar2.o0) {
                                u3bVar2.b(u3bVar2.d0, u3bVar2.e0, u3bVar2.f0, u3bVar2.g0);
                                break;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                int i6 = 0;
                                while (true) {
                                    if (i6 < s3bVarArr.length) {
                                        s3b s3bVar = s3bVarArr[i6];
                                        if (s3bVar != null) {
                                            TL_stars.StarGift starGift = s3bVar.r;
                                            if ((starGift != null ? starGift : null) != null) {
                                                arrayList.add(starGift != null ? starGift : null);
                                            }
                                        }
                                        i6++;
                                    } else if (!arrayList.isEmpty() && u3bVar2.i0 != null) {
                                        for (s3b s3bVar2 : s3bVarArr) {
                                            if (s3bVar2 != null && s3bVar2.n) {
                                                o41 I = new v41(u3bVar2, uleVar).I(R.raw.timer_toast, fj6.M0(2131749639, null), fj6.M0(2131749638, null));
                                                t31 t31Var = I.e;
                                                if (t31Var instanceof l41) {
                                                    l41 l41Var = (l41) t31Var;
                                                    od6 od6Var = l41Var.b;
                                                    od6 od6Var2 = l41Var.c;
                                                    od6Var.setTextSize(1, 15.0f);
                                                    od6Var2.setTextSize(1, 15.0f);
                                                    od6Var.setPadding(nm.M(4.0f), 0, nm.M(16.0f), 0);
                                                    od6Var2.setPadding(nm.M(4.0f), 0, nm.M(16.0f), 0);
                                                }
                                                u3b.a(I);
                                                I.j();
                                                break;
                                            }
                                        }
                                        TextView textView2 = u3bVar2.O;
                                        u3bVar2.m0 = true;
                                        u3bVar2.o0 = false;
                                        an5 an5Var = u3bVar2.a0;
                                        if (an5Var != null) {
                                            an5Var.f(true);
                                            u3bVar2.a0 = null;
                                        }
                                        textView2.setText("");
                                        u3bVar2.P.setText(fj6.a0(null, null, 2131749642, dc.R0(u3bVar2.getGiftsSuccessChance())));
                                        for (int i7 = 0; i7 < s3bVarArr.length; i7++) {
                                            s3b s3bVar3 = s3bVarArr[i7];
                                            if (s3bVar3 != null) {
                                                s3bVar3.setClickable(false);
                                                s3b s3bVar4 = s3bVarArr[i7];
                                                TL_stars.StarGift starGift2 = s3bVar4.r;
                                                if (starGift2 == null) {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 == null) {
                                                    s3bVar4.animate().alpha(0.0f).start();
                                                }
                                            }
                                        }
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 < s3bVarArr.length) {
                                                s3b s3bVar5 = s3bVarArr[i8];
                                                if (s3bVar5 != null) {
                                                    TL_stars.StarGift starGift3 = s3bVar5.r;
                                                    if ((starGift3 != null ? starGift3 : null) != null) {
                                                        if (starGift3 == null) {
                                                            starGift3 = null;
                                                        }
                                                        textView2.setText(starGift3.title + " #" + fj6.E(starGift3.num, ','));
                                                    }
                                                }
                                                i8++;
                                            }
                                        }
                                        u3bVar2.U.animate().alpha(0.0f).start();
                                        linearLayout5.animate().alpha(0.0f).start();
                                        u3bVar2.V.animate().alpha(1.0f).start();
                                        u3bVar2.T.animate().alpha(0.25f).start();
                                        u3bVar2.N.d();
                                        ArrayList arrayList2 = new ArrayList();
                                        for (s3b s3bVar6 : s3bVarArr) {
                                            TL_stars.StarGift starGift4 = s3bVar6.r;
                                            if ((starGift4 != null ? starGift4 : null) != null) {
                                                if (starGift4 == null) {
                                                    starGift4 = null;
                                                }
                                                arrayList2.add(starGift4);
                                            }
                                        }
                                        u3bVar2.i0.a(arrayList2, new fh7(u3bVar2, arrayList2, (byte) 14), new qwa(u3bVar2, (byte) 5));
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
        this.U.addView(this.w, euh.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.U.addView(this.x, euh.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.K = linearLayout5;
        linearLayout5.setOrientation(1);
        l3b l3bVar = new l3b();
        this.J = l3bVar;
        linearLayout5.setBackground(l3bVar);
        l3bVar.a(yle.q1(0.08f, -1), yle.q1(0.08f, -1));
        u0i.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, euh.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        final byte b6 = 1;
        linearLayout5.setOnClickListener(new View.OnClickListener(this) { // from class: j3b
            public final /* synthetic */ u3b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b6) {
                    case 0:
                        u3b u3bVar = this.b;
                        if (u3bVar.I.getAlpha() >= 1.0f && !u3bVar.m0 && !u3bVar.o0 && u3bVar.h0 != null) {
                            new a1b(u3bVar.getContext(), uleVar, u3bVar.d0, u3bVar.g0, u3bVar.h0, true).show();
                            break;
                        }
                        break;
                    default:
                        u3b u3bVar2 = this.b;
                        LinearLayout linearLayout52 = u3bVar2.K;
                        s3b[] s3bVarArr = u3bVar2.n;
                        if (u3bVar2.getAlpha() >= 1.0f && !u3bVar2.m0) {
                            if (u3bVar2.o0) {
                                u3bVar2.b(u3bVar2.d0, u3bVar2.e0, u3bVar2.f0, u3bVar2.g0);
                                break;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                int i6 = 0;
                                while (true) {
                                    if (i6 < s3bVarArr.length) {
                                        s3b s3bVar = s3bVarArr[i6];
                                        if (s3bVar != null) {
                                            TL_stars.StarGift starGift = s3bVar.r;
                                            if ((starGift != null ? starGift : null) != null) {
                                                arrayList.add(starGift != null ? starGift : null);
                                            }
                                        }
                                        i6++;
                                    } else if (!arrayList.isEmpty() && u3bVar2.i0 != null) {
                                        for (s3b s3bVar2 : s3bVarArr) {
                                            if (s3bVar2 != null && s3bVar2.n) {
                                                o41 I = new v41(u3bVar2, uleVar).I(R.raw.timer_toast, fj6.M0(2131749639, null), fj6.M0(2131749638, null));
                                                t31 t31Var = I.e;
                                                if (t31Var instanceof l41) {
                                                    l41 l41Var = (l41) t31Var;
                                                    od6 od6Var = l41Var.b;
                                                    od6 od6Var2 = l41Var.c;
                                                    od6Var.setTextSize(1, 15.0f);
                                                    od6Var2.setTextSize(1, 15.0f);
                                                    od6Var.setPadding(nm.M(4.0f), 0, nm.M(16.0f), 0);
                                                    od6Var2.setPadding(nm.M(4.0f), 0, nm.M(16.0f), 0);
                                                }
                                                u3b.a(I);
                                                I.j();
                                                break;
                                            }
                                        }
                                        TextView textView2 = u3bVar2.O;
                                        u3bVar2.m0 = true;
                                        u3bVar2.o0 = false;
                                        an5 an5Var = u3bVar2.a0;
                                        if (an5Var != null) {
                                            an5Var.f(true);
                                            u3bVar2.a0 = null;
                                        }
                                        textView2.setText("");
                                        u3bVar2.P.setText(fj6.a0(null, null, 2131749642, dc.R0(u3bVar2.getGiftsSuccessChance())));
                                        for (int i7 = 0; i7 < s3bVarArr.length; i7++) {
                                            s3b s3bVar3 = s3bVarArr[i7];
                                            if (s3bVar3 != null) {
                                                s3bVar3.setClickable(false);
                                                s3b s3bVar4 = s3bVarArr[i7];
                                                TL_stars.StarGift starGift2 = s3bVar4.r;
                                                if (starGift2 == null) {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 == null) {
                                                    s3bVar4.animate().alpha(0.0f).start();
                                                }
                                            }
                                        }
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 < s3bVarArr.length) {
                                                s3b s3bVar5 = s3bVarArr[i8];
                                                if (s3bVar5 != null) {
                                                    TL_stars.StarGift starGift3 = s3bVar5.r;
                                                    if ((starGift3 != null ? starGift3 : null) != null) {
                                                        if (starGift3 == null) {
                                                            starGift3 = null;
                                                        }
                                                        textView2.setText(starGift3.title + " #" + fj6.E(starGift3.num, ','));
                                                    }
                                                }
                                                i8++;
                                            }
                                        }
                                        u3bVar2.U.animate().alpha(0.0f).start();
                                        linearLayout52.animate().alpha(0.0f).start();
                                        u3bVar2.V.animate().alpha(1.0f).start();
                                        u3bVar2.T.animate().alpha(0.25f).start();
                                        u3bVar2.N.d();
                                        ArrayList arrayList2 = new ArrayList();
                                        for (s3b s3bVar6 : s3bVarArr) {
                                            TL_stars.StarGift starGift4 = s3bVar6.r;
                                            if ((starGift4 != null ? starGift4 : null) != null) {
                                                if (starGift4 == null) {
                                                    starGift4 = null;
                                                }
                                                arrayList2.add(starGift4);
                                            }
                                        }
                                        u3bVar2.i0.a(arrayList2, new fh7(u3bVar2, arrayList2, (byte) 14), new qwa(u3bVar2, (byte) 5));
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
        voVar2.setTextColor(yle.q1(0.75f, -1));
        voVar2.setText(fj6.M0(2131749663, null));
        voVar2.setTextSize(nm.M(14.0f));
        linearLayout5.addView(voVar2, euh.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        vo voVar3 = new vo(context, false, false, false);
        this.M = voVar3;
        voVar3.getDrawable().r(true, false);
        voVar3.setGravity(17);
        voVar3.setTextColor(yle.q1(0.75f, -1));
        voVar3.setText(nm.X2(fj6.a0(null, null, 2131749629, "0%")));
        voVar3.setTextSize(nm.M(12.0f));
        linearLayout5.addView(voVar3, euh.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        lc9 lc9Var = new lc9(context);
        this.N = lc9Var;
        lc9Var.setAutoRepeat(true);
        lc9Var.f(R.raw.gift_crafting, 30, 30, null);
        linearLayout6.addView(lc9Var, euh.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(nm.o());
        textView2.setGravity(17);
        textView2.setText(fj6.M0(2131749640, null));
        linearLayout6.addView(textView2, euh.t(-2, -2, 17, 0, 0, 0, 0));
        this.V.addView(linearLayout6, euh.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.O = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(yle.q1(0.5f, -1));
        textView3.setTypeface(nm.o());
        textView3.setGravity(17);
        TextView m = nu8.m(this.V, textView3, euh.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.P = m;
        m.setTextSize(1, 13.0f);
        m.setTextColor(-1);
        m.setTypeface(nm.o());
        m.setGravity(17);
        m.setPadding(nm.M(9.0f), 0, nm.M(9.0f), 0);
        m.setBackground(new i4b(nm.M(14.0f), yle.q1(0.08f, -1)));
        TextView m2 = nu8.m(this.V, m, euh.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        m2.setTextSize(1, 13.0f);
        m2.setTextColor(yle.q1(0.5f, -1));
        y69.p(m2, 17, null, 2131749641);
        TextView m3 = nu8.m(this.V, m2, euh.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        m3.setText(fj6.M0(2131749654, null));
        m3.setTextColor(-505270);
        m3.setTextSize(1, 20.0f);
        m3.setTypeface(nm.o());
        m3.setGravity(17);
        TextView m4 = nu8.m(this.W, m3, euh.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.Q = m4;
        m4.setTextColor(-17253);
        m4.setTextSize(1, 13.0f);
        m4.setGravity(17);
        this.W.addView(m4, euh.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.R = linearLayout7;
        linearLayout7.setOrientation(0);
        this.W.addView(linearLayout7, euh.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.S = null;
        e(true);
    }

    public static void a(o41 o41Var) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-11841184);
        gradientDrawable.setCornerRadius(nm.M(100.0f));
        t31 t31Var = o41Var.e;
        t31Var.setCustomBackground(gradientDrawable);
        o41Var.l = true;
        t31Var.pillStyle = true;
        t31Var.f();
    }

    public final void b(int i, long j, TLRPC.Document document, String str) {
        s3b[] s3bVarArr;
        this.d0 = i;
        this.e0 = j;
        this.f0 = document;
        this.g0 = str;
        this.m0 = false;
        this.o0 = false;
        int i2 = 0;
        while (true) {
            s3bVarArr = this.n;
            if (i2 >= s3bVarArr.length) {
                break;
            }
            s3b s3bVar = s3bVarArr[i2];
            if (s3bVar != null) {
                nm.F2(s3bVar);
            }
            i2++;
        }
        o3b o3bVar = this.h;
        View[] viewArr = o3bVar.a;
        n3b n3bVar = o3bVar.L;
        if (n3bVar != null) {
            n3bVar.e = true;
            n3bVar.l = false;
            n3bVar.a.L = null;
            o3bVar.L = null;
        }
        ValueAnimator valueAnimator = o3bVar.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            o3bVar.K = null;
        }
        o3bVar.J = -1;
        o3bVar.I = 0.0f;
        o3bVar.w.clear();
        o3bVar.x.clear();
        o3bVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            o3bVar.H[i3] = 0.0f;
        }
        o3bVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            o3bVar.addView(viewArr[i4], euh.e(ex7.s1, ex7.s1, 17));
        }
        Matrix.setIdentityM(o3bVar.c, 0);
        o3bVar.e = 0.0f;
        o3bVar.d = 0.0f;
        o3bVar.f = true;
        s3b s3bVar2 = new s3b(getContext());
        s3bVarArr[0] = s3bVar2;
        addView(s3bVar2, euh.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        s3b s3bVar3 = new s3b(getContext());
        s3bVarArr[1] = s3bVar3;
        addView(s3bVar3, euh.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        s3b s3bVar4 = new s3b(getContext());
        s3bVarArr[2] = s3bVar4;
        addView(s3bVar4, euh.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        s3b s3bVar5 = new s3b(getContext());
        s3bVarArr[3] = s3bVar5;
        addView(s3bVar5, euh.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < s3bVarArr.length; i5++) {
            u0i.a(s3bVarArr[i5]);
            s3bVarArr[i5].setClickable(true);
            s3bVarArr[i5].setOnClickListener(new i3b(this, (byte) 4));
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
        q3b q3bVar = this.f;
        q3bVar.setVisibility(8);
        q3bVar.setAlpha(0.0f);
        String M0 = fj6.M0(2131749663, null);
        vo voVar = this.L;
        voVar.setText(M0);
        voVar.setTranslationY(0.0f);
        this.M.setAlpha(1.0f);
        h15.c(i).j(j, new ro1(this, j, j, (byte) 2));
    }

    public final void c(k3b k3bVar) {
        if (k3bVar.d != null) {
            d(k3bVar, nm.X2(fj6.G(Math.round(k3bVar.f * 100.0f), "GiftCraftBackdropChance", k3bVar.d.name)));
        } else if (k3bVar.e != null) {
            d(k3bVar, nm.X2(fj6.G(Math.round(k3bVar.f * 100.0f), "GiftCraftSymbolChance", k3bVar.e.name)));
        }
    }

    public final void d(k3b k3bVar, SpannableStringBuilder spannableStringBuilder) {
        an5 an5Var = this.a0;
        if (an5Var != null) {
            an5Var.f(true);
            this.a0 = null;
        }
        if (this.m0 || this.o0) {
            return;
        }
        View view = k3bVar.getParent() instanceof View ? (View) k3bVar.getParent() : null;
        float x = k3bVar.getX() + (view != null ? view.getX() : 0.0f);
        float y = k3bVar.getY() + (view != null ? view.getY() : 0.0f);
        an5 an5Var2 = new an5(getContext(), 3);
        this.a0 = an5Var2;
        an5Var2.r(true);
        this.a0.v(spannableStringBuilder);
        an5 an5Var3 = this.a0;
        an5Var3.h = an5.a(an5Var3.getText(), this.a0.getTextPaint());
        an5 an5Var4 = this.a0;
        an5Var4.O = Layout.Alignment.ALIGN_CENTER;
        an5Var4.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        addView(this.a0, euh.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a0.setTranslationY(y - nm.M(100.0f));
        this.a0.q(0.0f, ((k3bVar.getWidth() / 2.0f) + x) - nm.M(2.0f));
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
        s3b[] s3bVarArr;
        HashMap hashMap;
        jsc jscVar;
        int i2;
        HashMap hashMap2;
        boolean z2;
        k3b[] k3bVarArr;
        psc pscVar;
        LinearLayout linearLayout;
        boolean z3;
        TL_stars.StarGift starGift;
        int i3;
        int giftsSelectedCount = getGiftsSelectedCount();
        float giftsSuccessChance = getGiftsSuccessChance() / 10.0f;
        daa daaVar = this.e;
        vo voVar = (vo) daaVar.b;
        boolean z4 = true;
        if (voVar != null) {
            voVar.c(Math.round(giftsSuccessChance) + "%", z, true);
            p3b p3bVar = (p3b) daaVar.c;
            float f = giftsSuccessChance / 100.0f;
            p3bVar.d = f;
            if (!z) {
                p3bVar.b.f(true, f);
            }
            p3bVar.invalidate();
        }
        vo voVar2 = this.M;
        int i4 = 0;
        if (giftsSelectedCount <= 0) {
            if (this.r0 == null) {
                this.r0 = new SpannableStringBuilder("+");
                to2 to2Var = new to2(R.drawable.filled_add_album, 0);
                to2Var.L = 0.65f;
                to2Var.M = 0.65f;
                SpannableStringBuilder spannableStringBuilder = this.r0;
                spannableStringBuilder.setSpan(to2Var, 0, spannableStringBuilder.length(), 33);
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fj6.M0(2131749662, null));
            nm.N2(spannableStringBuilder2, this.r0, "+");
            voVar2.setText(spannableStringBuilder2);
        } else {
            voVar2.setText(nm.X2(fj6.a0(null, null, 2131749629, dc.R0(getGiftsSuccessChance()))));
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
            qza qzaVar = this.r;
            if (firstGift != null) {
                SpannableString spannableString = new SpannableString("x");
                i = 3;
                spannableString.setSpan(new nn(this.f0, qzaVar.getPaint().getFontMetricsInt()), 0, spannableString.length(), 33);
                qzaVar.setText(TextUtils.concat(nm.X2(fj6.M0(2131749625, null)), "\n", spannableString, " ", nm.X2(fj6.a0(null, null, 2131749624, this.g0, fj6.E(firstGift.num, ',')))));
            } else {
                i = 3;
                SpannableString spannableString2 = new SpannableString("x");
                spannableString2.setSpan(new nn(this.f0, qzaVar.getPaint().getFontMetricsInt()), 0, spannableString2.length(), 33);
                qzaVar.setText(TextUtils.concat(nm.X2(fj6.M0(2131749623, null)), "\n", spannableString2, " ", nm.X2(fj6.a0(null, null, 2131749622, this.g0))));
            }
        } else {
            i = 3;
        }
        int[][] iArr3 = mk7.w1(this.d0).b4;
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            s3bVarArr = this.n;
            if (i7 >= s3bVarArr.length) {
                break;
            }
            s3b s3bVar = s3bVarArr[i7];
            if (s3bVar != null) {
                TL_stars.StarGift starGift2 = s3bVar.r;
                if ((starGift2 != null ? starGift2 : null) != null) {
                    i8++;
                    if (starGift2 == null) {
                        starGift2 = null;
                    }
                    psc pscVar2 = (psc) h7b.i(starGift2.attributes, psc.class);
                    jsc jscVar2 = (jsc) h7b.i(starGift2.attributes, jsc.class);
                    hashMap3.put(Integer.valueOf(jscVar2.backdrop_id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap3, Integer.valueOf(jscVar2.backdrop_id), 0)).intValue() + 1));
                    hashMap4.put(Long.valueOf(pscVar2.document.id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap4, Long.valueOf(pscVar2.document.id), 0)).intValue() + 1));
                }
            }
            i7++;
        }
        boolean isEmpty = hashMap3.isEmpty();
        k3b[] k3bVarArr2 = this.y;
        if (isEmpty) {
            k3b k3bVar = k3bVarArr2[0];
            k3bVar.a(null);
            k3bVar.c(true, 0.0f);
            arrayList.add(k3bVar);
            for (int i9 = 1; i9 < 4; i9++) {
                k3bVarArr2[i9].setVisibility(8);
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
                    if (i12 >= s3bVarArr.length) {
                        jscVar = null;
                        break;
                    }
                    s3b s3bVar2 = s3bVarArr[i12];
                    if (s3bVar2 != null) {
                        TL_stars.StarGift starGift3 = s3bVar2.r;
                        if ((starGift3 != null ? starGift3 : null) != null) {
                            if (starGift3 == null) {
                                starGift3 = null;
                            }
                            jscVar = (jsc) h7b.i(starGift3.attributes, jsc.class);
                            if (jscVar.backdrop_id == intValue) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                    i12++;
                }
                if (jscVar != null) {
                    k3b k3bVar2 = k3bVarArr2[i11];
                    k3bVar2.a(jscVar);
                    i2 = size;
                    int[] iArr4 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    int i13 = intValue2 - 1;
                    hashMap2 = hashMap4;
                    k3bVar2.c(z5, iArr4[Utilities.j(i13, iArr4.length - 1, 0)] / 1000.0f);
                    arrayList.add(k3bVar2);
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
                k3bVarArr2[i14].setVisibility(8);
            }
        }
        boolean isEmpty2 = hashMap.isEmpty();
        k3b[] k3bVarArr3 = this.H;
        if (isEmpty2) {
            k3b k3bVar3 = k3bVarArr3[0];
            k3bVar3.b(null);
            k3bVar3.c(true, 0.0f);
            arrayList.add(k3bVar3);
            for (int i15 = 1; i15 < 4; i15++) {
                k3bVarArr3[i15].setVisibility(8);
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
                    if (i18 >= s3bVarArr.length) {
                        k3bVarArr = k3bVarArr3;
                        pscVar = null;
                        break;
                    }
                    s3b s3bVar3 = s3bVarArr[i18];
                    if (s3bVar3 != null) {
                        TL_stars.StarGift starGift4 = s3bVar3.r;
                        if ((starGift4 != null ? starGift4 : null) != null) {
                            if (starGift4 == null) {
                                starGift4 = null;
                            }
                            psc pscVar3 = (psc) h7b.i(starGift4.attributes, psc.class);
                            if (pscVar3 != null) {
                                k3bVarArr = k3bVarArr3;
                                if (pscVar3.document.id == longValue) {
                                    pscVar = pscVar3;
                                    break;
                                } else {
                                    i18++;
                                    k3bVarArr3 = k3bVarArr;
                                }
                            }
                        }
                    }
                    k3bVarArr = k3bVarArr3;
                    i18++;
                    k3bVarArr3 = k3bVarArr;
                }
                if (pscVar != null) {
                    int i19 = i16 + 1;
                    k3b k3bVar4 = k3bVarArr[i16];
                    k3bVar4.b(pscVar);
                    int[] iArr5 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    k3bVar4.c(true, iArr5[Utilities.j(intValue3 - 1, iArr5.length - 1, 0)] / 1000.0f);
                    arrayList.add(k3bVar4);
                    i16 = i19;
                }
                k3bVarArr3 = k3bVarArr;
            }
            k3b[] k3bVarArr4 = k3bVarArr3;
            z2 = true;
            while (i16 < 4) {
                k3bVarArr4[i16].setVisibility(8);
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
            k3b k3bVar5 = (k3b) arrayList.get(i20);
            if (!this.s || i20 < arrayList.size() / 2.0f) {
                linearLayout = this.w;
            }
            if (k3bVar5.getParent() != linearLayout) {
                ViewParent parent = k3bVar5.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                    boolean z6 = layoutTransition != null ? z2 : false;
                    i3 = i;
                    if (z6) {
                        layoutTransition.disableTransitionType(i3);
                    }
                    viewGroup.removeView(k3bVar5);
                    if (z6) {
                        layoutTransition.enableTransitionType(i3);
                    }
                    k3bVar5.animate().cancel();
                    k3bVar5.clearAnimation();
                    k3bVar5.setTranslationX(0.0f);
                    k3bVar5.setTranslationY(0.0f);
                    k3bVar5.setTranslationZ(0.0f);
                    k3bVar5.setAlpha(0.0f);
                    k3bVar5.setScaleX(1.0f);
                    k3bVar5.setScaleY(1.0f);
                    k3bVar5.setRotation(0.0f);
                    k3bVar5.setRotationX(0.0f);
                    k3bVar5.setRotationY(0.0f);
                } else {
                    i3 = i;
                }
                linearLayout.addView(k3bVar5, euh.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            } else {
                i3 = i;
            }
            k3bVar5.setVisibility(0);
            i20++;
            i = i3;
        }
        linearLayout.animate().alpha(this.s ? 1.0f : 0.0f);
        this.I.animate().alpha(this.s ? 0.0f : this.h0 != null ? 1.0f : 0.25f);
        boolean z7 = z2;
        for (int i21 = 0; i21 < s3bVarArr.length; i21++) {
            s3b s3bVar4 = s3bVarArr[i21];
            if (s3bVar4 != null) {
                TL_stars.StarGift starGift5 = s3bVar4.r;
                if (starGift5 == null) {
                    starGift5 = null;
                }
                if (starGift5 != null) {
                    if (z7) {
                        int i22 = i21 + 1;
                        while (true) {
                            if (i22 >= s3bVarArr.length) {
                                break;
                            }
                            s3b s3bVar5 = s3bVarArr[i22];
                            if (s3bVar5 != null) {
                                starGift = s3bVar5.r;
                                if ((starGift != null ? starGift : null) != null) {
                                }
                            }
                            i22++;
                        }
                        starGift = null;
                        s3bVarArr[i21].d((starGift == null || TextUtils.isEmpty(starGift.gift_address)) ? false : z2);
                        z3 = false;
                    } else {
                        z3 = false;
                        s3bVar4.d(false);
                    }
                    z7 = z3;
                }
            }
        }
    }

    public TL_stars.StarGift getFirstGift() {
        int i = 0;
        while (true) {
            s3b[] s3bVarArr = this.n;
            if (i >= s3bVarArr.length) {
                return null;
            }
            s3b s3bVar = s3bVarArr[i];
            if (s3bVar != null) {
                TL_stars.StarGift starGift = s3bVar.r;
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
            s3b[] s3bVarArr = this.n;
            if (i >= s3bVarArr.length) {
                return i2;
            }
            s3b s3bVar = s3bVarArr[i];
            if (s3bVar != null) {
                TL_stars.StarGift starGift = s3bVar.r;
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
            s3b[] s3bVarArr = this.n;
            if (i >= s3bVarArr.length) {
                return i2;
            }
            s3b s3bVar = s3bVarArr[i];
            if (s3bVar != null) {
                TL_stars.StarGift starGift = s3bVar.r;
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

    public void setOnAddGift(nbf nbfVar) {
        this.j0 = nbfVar;
    }

    public void setOnClose(Runnable runnable) {
        this.k0 = runnable;
    }

    public void setOnCraft(pbf pbfVar) {
        this.i0 = pbfVar;
    }

    public void setOnPendingTap(Runnable runnable) {
        this.l0 = runnable;
    }
}
