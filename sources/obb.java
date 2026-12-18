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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class obb extends FrameLayout {
    public final dbb[] H;
    public final bn I;
    public final ebb J;
    public final LinearLayout K;
    public final ko L;
    public final ko M;
    public final ei9 N;
    public final TextView O;
    public final TextView P;
    public final TextView Q;
    public final LinearLayout R;
    public o75[] S;
    public final FrameLayout T;
    public final FrameLayout U;
    public final FrameLayout V;
    public final FrameLayout W;
    public final f6c a;
    public pr5 a0;
    public final nbb b;
    public final int[] b0;
    public final ImageView c;
    public final int[] c0;
    public final gfa[] d;
    public int d0;
    public final gfa e;
    public long e0;
    public final kbb f;
    public TLRPC.Document f0;
    public String g0;
    public final hbb h;
    public ArrayList h0;
    public tvc i0;
    public rvc j0;
    public Runnable k0;
    public Runnable l0;
    public boolean m0;
    public final mbb[] n;
    public boolean n0;
    public boolean o0;
    public Runnable p0;
    public ei9 q0;
    public final h7b r;
    public SpannableStringBuilder r0;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final dbb[] y;

    public obb(Context context, final f6c f6cVar) {
        super(context);
        gfa[] gfaVarArr;
        int i = 6;
        this.b0 = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.c0 = new int[]{j6c.p1(0.08f, -1), j6c.p1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = f6cVar;
        nbb nbbVar = new nbb();
        this.b = nbbVar;
        Drawable e = y40.e(context, R.drawable.filled_forge);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        nbbVar.g = e;
        setBackground(nbbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        addView(frameLayout, zdf.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.outline_question_mark);
        imageView.setBackground(new ccb(cm.M(24.0f), j6c.p1(0.08f, -1)));
        frameLayout.addView(imageView, zdf.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        final byte b = 0;
        imageView.setOnClickListener(new bbb(this, b));
        nkf.a(imageView);
        ImageView l = nk4.l(context, R.drawable.msg_close);
        l.setBackground(new ccb(cm.M(24.0f), j6c.p1(0.08f, -1)));
        frameLayout.addView(l, zdf.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        byte b2 = 1;
        l.setOnClickListener(new bbb(this, b2));
        nkf.a(l);
        TextView textView = new TextView(context);
        textView.setTypeface(cm.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(on6.M0(2131749668, null));
        addView(textView, zdf.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.U = frameLayout2;
        addView(frameLayout2, zdf.e(-1, -1, v18.D1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.V = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, zdf.e(-1, -1, v18.D1));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.W = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, zdf.e(-1, -1, v18.D1));
        h7b h7bVar = new h7b(context);
        this.r = h7bVar;
        h7bVar.setGravity(17);
        h7bVar.setTextSize(1, 13.0f);
        h7bVar.setTextColor(-1);
        frameLayout2.addView(h7bVar, zdf.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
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
        i83 i83Var = i83.h;
        layoutTransition.setInterpolator(2, i83Var);
        layoutTransition.setInterpolator(3, i83Var);
        layoutTransition.setInterpolator(0, i83Var);
        layoutTransition.setInterpolator(1, i83Var);
        layoutTransition.setInterpolator(4, i83Var);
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
        layoutTransition2.setInterpolator(2, i83Var);
        layoutTransition2.setInterpolator(3, i83Var);
        layoutTransition2.setInterpolator(0, i83Var);
        layoutTransition2.setInterpolator(1, i83Var);
        layoutTransition2.setInterpolator(4, i83Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new dbb[4];
        this.H = new dbb[4];
        for (int i2 = 0; i2 < 4; i2++) {
            LinearLayout linearLayout3 = this.w;
            dbb[] dbbVarArr = this.y;
            dbb dbbVar = new dbb(context);
            dbbVarArr[i2] = dbbVar;
            linearLayout3.addView(dbbVar, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i2].setOnClickListener(new bbb(this, b3));
        }
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout4 = this.w;
            dbb[] dbbVarArr2 = this.H;
            dbb dbbVar2 = new dbb(context);
            dbbVarArr2[i3] = dbbVar2;
            linearLayout4.addView(dbbVar2, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.H[i3].setOnClickListener(new bbb(this, b4));
        }
        this.n = new mbb[4];
        this.d = new gfa[6];
        int i4 = 0;
        while (true) {
            gfaVarArr = this.d;
            if (i4 >= i) {
                break;
            }
            byte b5 = i4 == 5 ? b2 : (byte) 0;
            gfa gfaVar = new gfa(context, (byte) 29);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new ccb(cm.M(24.0f), j6c.p1(0.08f, -1)));
            gfaVar.addView(frameLayout5, zdf.d(-1, -1.0f, v18.D1, 2.0f, 2.0f, 2.0f, 2.0f));
            xf0 xf0Var = new xf0(context);
            xf0Var.setImageResource(R.drawable.large_forge);
            xf0Var.setAlpha(b5 != 0 ? 1.0f : 0.45f);
            int i5 = b5 != 0 ? 42 : 64;
            frameLayout5.addView(xf0Var, zdf.e(i5, i5, 17));
            if (b5 != 0) {
                xf0Var.setTranslationX(cm.M(-4.0f));
                jbb jbbVar = new jbb(context);
                gfaVar.c = jbbVar;
                jbbVar.e = cm.M(37.0f);
                jbbVar.a.setStrokeWidth(cm.O(4.66f));
                frameLayout5.addView(jbbVar, zdf.e(90, 90, 17));
                ko koVar = new ko(context, false, false, false);
                gfaVar.b = koVar;
                koVar.getDrawable().r(false, true);
                koVar.setTypeface(cm.o());
                koVar.setTextColor(-1);
                koVar.setTextSize(cm.M(14.0f));
                koVar.setGravity(17);
                koVar.setText("0%");
                frameLayout5.addView(koVar, zdf.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            gfaVarArr[i4] = gfaVar;
            i4++;
            i = 6;
            b2 = 1;
        }
        this.e = gfaVarArr[5];
        kbb kbbVar = new kbb(context);
        this.f = kbbVar;
        kbbVar.setVisibility(8);
        kbbVar.setAlpha(0.0f);
        addView(kbbVar, zdf.d(v18.W4, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        hbb hbbVar = new hbb(context, this.d);
        this.h = hbbVar;
        addView(hbbVar, zdf.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        bn bnVar = new bn(context);
        this.I = bnVar;
        bnVar.setTextSize(1, 12.0f);
        bnVar.setTypeface(cm.o());
        bnVar.setText(cm.H2(on6.M0(2131749664, null), false, cm.M(1.0f), cm.M(1.0f)));
        bnVar.setPadding(cm.M(9.0f), 0, cm.M(9.0f), 0);
        bnVar.setGravity(17);
        bnVar.setTextColor(-1);
        bnVar.setAlpha(this.h0 != null ? 1.0f : 0.25f);
        bnVar.setBackground(new ccb(cm.M(14.0f), j6c.p1(0.08f, -1)));
        nkf.b(bnVar, 0.02f, 1.2f);
        this.U.addView(bnVar, zdf.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        bnVar.setOnClickListener(new View.OnClickListener(this) { // from class: cbb
            public final /* synthetic */ obb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b) {
                    case 0:
                        obb obbVar = this.b;
                        if (obbVar.I.getAlpha() >= 1.0f && !obbVar.m0 && !obbVar.o0 && obbVar.h0 != null) {
                            new t8b(obbVar.getContext(), f6cVar, obbVar.d0, obbVar.g0, obbVar.h0, true).show();
                            break;
                        }
                        break;
                    default:
                        obb obbVar2 = this.b;
                        LinearLayout linearLayout5 = obbVar2.K;
                        mbb[] mbbVarArr = obbVar2.n;
                        if (obbVar2.getAlpha() >= 1.0f && !obbVar2.m0) {
                            if (obbVar2.o0) {
                                obbVar2.b(obbVar2.d0, obbVar2.e0, obbVar2.f0, obbVar2.g0);
                                break;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                int i6 = 0;
                                while (true) {
                                    if (i6 < mbbVarArr.length) {
                                        mbb mbbVar = mbbVarArr[i6];
                                        if (mbbVar != null) {
                                            TL_stars.StarGift starGift = mbbVar.r;
                                            if ((starGift != null ? starGift : null) != null) {
                                                arrayList.add(starGift != null ? starGift : null);
                                            }
                                        }
                                        i6++;
                                    } else if (!arrayList.isEmpty() && obbVar2.i0 != null) {
                                        for (mbb mbbVar2 : mbbVarArr) {
                                            if (mbbVar2 != null && mbbVar2.n) {
                                                w41 I = new d51(obbVar2, f6cVar).I(R.raw.timer_toast, on6.M0(2131749686, null), on6.M0(2131749685, null));
                                                a41 a41Var = I.e;
                                                if (a41Var instanceof t41) {
                                                    t41 t41Var = (t41) a41Var;
                                                    mi6 mi6Var = t41Var.b;
                                                    mi6 mi6Var2 = t41Var.c;
                                                    mi6Var.setTextSize(1, 15.0f);
                                                    mi6Var2.setTextSize(1, 15.0f);
                                                    mi6Var.setPadding(cm.M(4.0f), 0, cm.M(16.0f), 0);
                                                    mi6Var2.setPadding(cm.M(4.0f), 0, cm.M(16.0f), 0);
                                                }
                                                obb.a(I);
                                                I.j();
                                                break;
                                            }
                                        }
                                        TextView textView2 = obbVar2.O;
                                        obbVar2.m0 = true;
                                        obbVar2.o0 = false;
                                        pr5 pr5Var = obbVar2.a0;
                                        if (pr5Var != null) {
                                            pr5Var.f(true);
                                            obbVar2.a0 = null;
                                        }
                                        textView2.setText("");
                                        obbVar2.P.setText(on6.a0(null, null, 2131749689, fc.R0(obbVar2.getGiftsSuccessChance())));
                                        for (int i7 = 0; i7 < mbbVarArr.length; i7++) {
                                            mbb mbbVar3 = mbbVarArr[i7];
                                            if (mbbVar3 != null) {
                                                mbbVar3.setClickable(false);
                                                mbb mbbVar4 = mbbVarArr[i7];
                                                TL_stars.StarGift starGift2 = mbbVar4.r;
                                                if (starGift2 == null) {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 == null) {
                                                    mbbVar4.animate().alpha(0.0f).start();
                                                }
                                            }
                                        }
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 < mbbVarArr.length) {
                                                mbb mbbVar5 = mbbVarArr[i8];
                                                if (mbbVar5 != null) {
                                                    TL_stars.StarGift starGift3 = mbbVar5.r;
                                                    if ((starGift3 != null ? starGift3 : null) != null) {
                                                        if (starGift3 == null) {
                                                            starGift3 = null;
                                                        }
                                                        textView2.setText(starGift3.title + " #" + on6.E(starGift3.num, ','));
                                                    }
                                                }
                                                i8++;
                                            }
                                        }
                                        obbVar2.U.animate().alpha(0.0f).start();
                                        linearLayout5.animate().alpha(0.0f).start();
                                        obbVar2.V.animate().alpha(1.0f).start();
                                        obbVar2.T.animate().alpha(0.25f).start();
                                        obbVar2.N.d();
                                        ArrayList arrayList2 = new ArrayList();
                                        for (mbb mbbVar6 : mbbVarArr) {
                                            TL_stars.StarGift starGift4 = mbbVar6.r;
                                            if ((starGift4 != null ? starGift4 : null) != null) {
                                                if (starGift4 == null) {
                                                    starGift4 = null;
                                                }
                                                arrayList2.add(starGift4);
                                            }
                                        }
                                        obbVar2.i0.a(arrayList2, new tm7(obbVar2, arrayList2, (byte) 12), new cla(obbVar2, (byte) 27));
                                        break;
                                    } else {
                                        cm.E3(linearLayout5);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        this.U.addView(this.w, zdf.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.U.addView(this.x, zdf.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.K = linearLayout5;
        linearLayout5.setOrientation(1);
        ebb ebbVar = new ebb();
        this.J = ebbVar;
        linearLayout5.setBackground(ebbVar);
        ebbVar.a(j6c.p1(0.08f, -1), j6c.p1(0.08f, -1));
        nkf.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, zdf.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        final byte b6 = 1;
        linearLayout5.setOnClickListener(new View.OnClickListener(this) { // from class: cbb
            public final /* synthetic */ obb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b6) {
                    case 0:
                        obb obbVar = this.b;
                        if (obbVar.I.getAlpha() >= 1.0f && !obbVar.m0 && !obbVar.o0 && obbVar.h0 != null) {
                            new t8b(obbVar.getContext(), f6cVar, obbVar.d0, obbVar.g0, obbVar.h0, true).show();
                            break;
                        }
                        break;
                    default:
                        obb obbVar2 = this.b;
                        LinearLayout linearLayout52 = obbVar2.K;
                        mbb[] mbbVarArr = obbVar2.n;
                        if (obbVar2.getAlpha() >= 1.0f && !obbVar2.m0) {
                            if (obbVar2.o0) {
                                obbVar2.b(obbVar2.d0, obbVar2.e0, obbVar2.f0, obbVar2.g0);
                                break;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                int i6 = 0;
                                while (true) {
                                    if (i6 < mbbVarArr.length) {
                                        mbb mbbVar = mbbVarArr[i6];
                                        if (mbbVar != null) {
                                            TL_stars.StarGift starGift = mbbVar.r;
                                            if ((starGift != null ? starGift : null) != null) {
                                                arrayList.add(starGift != null ? starGift : null);
                                            }
                                        }
                                        i6++;
                                    } else if (!arrayList.isEmpty() && obbVar2.i0 != null) {
                                        for (mbb mbbVar2 : mbbVarArr) {
                                            if (mbbVar2 != null && mbbVar2.n) {
                                                w41 I = new d51(obbVar2, f6cVar).I(R.raw.timer_toast, on6.M0(2131749686, null), on6.M0(2131749685, null));
                                                a41 a41Var = I.e;
                                                if (a41Var instanceof t41) {
                                                    t41 t41Var = (t41) a41Var;
                                                    mi6 mi6Var = t41Var.b;
                                                    mi6 mi6Var2 = t41Var.c;
                                                    mi6Var.setTextSize(1, 15.0f);
                                                    mi6Var2.setTextSize(1, 15.0f);
                                                    mi6Var.setPadding(cm.M(4.0f), 0, cm.M(16.0f), 0);
                                                    mi6Var2.setPadding(cm.M(4.0f), 0, cm.M(16.0f), 0);
                                                }
                                                obb.a(I);
                                                I.j();
                                                break;
                                            }
                                        }
                                        TextView textView2 = obbVar2.O;
                                        obbVar2.m0 = true;
                                        obbVar2.o0 = false;
                                        pr5 pr5Var = obbVar2.a0;
                                        if (pr5Var != null) {
                                            pr5Var.f(true);
                                            obbVar2.a0 = null;
                                        }
                                        textView2.setText("");
                                        obbVar2.P.setText(on6.a0(null, null, 2131749689, fc.R0(obbVar2.getGiftsSuccessChance())));
                                        for (int i7 = 0; i7 < mbbVarArr.length; i7++) {
                                            mbb mbbVar3 = mbbVarArr[i7];
                                            if (mbbVar3 != null) {
                                                mbbVar3.setClickable(false);
                                                mbb mbbVar4 = mbbVarArr[i7];
                                                TL_stars.StarGift starGift2 = mbbVar4.r;
                                                if (starGift2 == null) {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 == null) {
                                                    mbbVar4.animate().alpha(0.0f).start();
                                                }
                                            }
                                        }
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 < mbbVarArr.length) {
                                                mbb mbbVar5 = mbbVarArr[i8];
                                                if (mbbVar5 != null) {
                                                    TL_stars.StarGift starGift3 = mbbVar5.r;
                                                    if ((starGift3 != null ? starGift3 : null) != null) {
                                                        if (starGift3 == null) {
                                                            starGift3 = null;
                                                        }
                                                        textView2.setText(starGift3.title + " #" + on6.E(starGift3.num, ','));
                                                    }
                                                }
                                                i8++;
                                            }
                                        }
                                        obbVar2.U.animate().alpha(0.0f).start();
                                        linearLayout52.animate().alpha(0.0f).start();
                                        obbVar2.V.animate().alpha(1.0f).start();
                                        obbVar2.T.animate().alpha(0.25f).start();
                                        obbVar2.N.d();
                                        ArrayList arrayList2 = new ArrayList();
                                        for (mbb mbbVar6 : mbbVarArr) {
                                            TL_stars.StarGift starGift4 = mbbVar6.r;
                                            if ((starGift4 != null ? starGift4 : null) != null) {
                                                if (starGift4 == null) {
                                                    starGift4 = null;
                                                }
                                                arrayList2.add(starGift4);
                                            }
                                        }
                                        obbVar2.i0.a(arrayList2, new tm7(obbVar2, arrayList2, (byte) 12), new cla(obbVar2, (byte) 27));
                                        break;
                                    } else {
                                        cm.E3(linearLayout52);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        ko koVar2 = new ko(context, false, false, false);
        this.L = koVar2;
        koVar2.setTypeface(cm.o());
        koVar2.setGravity(17);
        koVar2.setTextColor(j6c.p1(0.75f, -1));
        koVar2.setText(on6.M0(2131749710, null));
        koVar2.setTextSize(cm.M(14.0f));
        linearLayout5.addView(koVar2, zdf.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        ko koVar3 = new ko(context, false, false, false);
        this.M = koVar3;
        koVar3.getDrawable().r(true, false);
        koVar3.setGravity(17);
        koVar3.setTextColor(j6c.p1(0.75f, -1));
        koVar3.setText(cm.V2(on6.a0(null, null, 2131749676, "0%")));
        koVar3.setTextSize(cm.M(12.0f));
        linearLayout5.addView(koVar3, zdf.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        ei9 ei9Var = new ei9(context);
        this.N = ei9Var;
        ei9Var.setAutoRepeat(true);
        ei9Var.f(R.raw.gift_crafting, 30, 30, null);
        linearLayout6.addView(ei9Var, zdf.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(cm.o());
        textView2.setGravity(17);
        textView2.setText(on6.M0(2131749687, null));
        linearLayout6.addView(textView2, zdf.t(-2, -2, 17, 0, 0, 0, 0));
        this.V.addView(linearLayout6, zdf.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.O = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(j6c.p1(0.5f, -1));
        textView3.setTypeface(cm.o());
        textView3.setGravity(17);
        TextView l2 = wz8.l(this.V, textView3, zdf.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.P = l2;
        l2.setTextSize(1, 13.0f);
        l2.setTextColor(-1);
        l2.setTypeface(cm.o());
        l2.setGravity(17);
        l2.setPadding(cm.M(9.0f), 0, cm.M(9.0f), 0);
        l2.setBackground(new ccb(cm.M(14.0f), j6c.p1(0.08f, -1)));
        TextView l3 = wz8.l(this.V, l2, zdf.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        l3.setTextSize(1, 13.0f);
        l3.setTextColor(j6c.p1(0.5f, -1));
        le9.q(l3, 17, null, 2131749688);
        TextView l4 = wz8.l(this.V, l3, zdf.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        l4.setText(on6.M0(2131749701, null));
        l4.setTextColor(-505270);
        l4.setTextSize(1, 20.0f);
        l4.setTypeface(cm.o());
        l4.setGravity(17);
        TextView l5 = wz8.l(this.W, l4, zdf.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.Q = l5;
        l5.setTextColor(-17253);
        l5.setTextSize(1, 13.0f);
        l5.setGravity(17);
        this.W.addView(l5, zdf.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.R = linearLayout7;
        linearLayout7.setOrientation(0);
        this.W.addView(linearLayout7, zdf.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.S = null;
        e(true);
    }

    public static void a(w41 w41Var) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-11841184);
        gradientDrawable.setCornerRadius(cm.M(100.0f));
        a41 a41Var = w41Var.e;
        a41Var.setCustomBackground(gradientDrawable);
        w41Var.l = true;
        a41Var.pillStyle = true;
        a41Var.f();
    }

    public final void b(int i, long j, TLRPC.Document document, String str) {
        mbb[] mbbVarArr;
        this.d0 = i;
        this.e0 = j;
        this.f0 = document;
        this.g0 = str;
        this.m0 = false;
        this.o0 = false;
        int i2 = 0;
        while (true) {
            mbbVarArr = this.n;
            if (i2 >= mbbVarArr.length) {
                break;
            }
            mbb mbbVar = mbbVarArr[i2];
            if (mbbVar != null) {
                cm.E2(mbbVar);
            }
            i2++;
        }
        hbb hbbVar = this.h;
        View[] viewArr = hbbVar.a;
        gbb gbbVar = hbbVar.L;
        if (gbbVar != null) {
            gbbVar.e = true;
            gbbVar.l = false;
            gbbVar.a.L = null;
            hbbVar.L = null;
        }
        ValueAnimator valueAnimator = hbbVar.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            hbbVar.K = null;
        }
        hbbVar.J = -1;
        hbbVar.I = 0.0f;
        hbbVar.w.clear();
        hbbVar.x.clear();
        hbbVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            hbbVar.H[i3] = 0.0f;
        }
        hbbVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            hbbVar.addView(viewArr[i4], zdf.e(v18.s1, v18.s1, 17));
        }
        Matrix.setIdentityM(hbbVar.c, 0);
        hbbVar.e = 0.0f;
        hbbVar.d = 0.0f;
        hbbVar.f = true;
        mbb mbbVar2 = new mbb(getContext());
        mbbVarArr[0] = mbbVar2;
        addView(mbbVar2, zdf.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        mbb mbbVar3 = new mbb(getContext());
        mbbVarArr[1] = mbbVar3;
        addView(mbbVar3, zdf.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        mbb mbbVar4 = new mbb(getContext());
        mbbVarArr[2] = mbbVar4;
        addView(mbbVar4, zdf.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        mbb mbbVar5 = new mbb(getContext());
        mbbVarArr[3] = mbbVar5;
        addView(mbbVar5, zdf.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < mbbVarArr.length; i5++) {
            nkf.a(mbbVarArr[i5]);
            mbbVarArr[i5].setClickable(true);
            mbbVarArr[i5].setOnClickListener(new bbb(this, (byte) 4));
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
        kbb kbbVar = this.f;
        kbbVar.setVisibility(8);
        kbbVar.setAlpha(0.0f);
        String M0 = on6.M0(2131749710, null);
        ko koVar = this.L;
        koVar.setText(M0);
        koVar.setTranslationY(0.0f);
        this.M.setAlpha(1.0f);
        i45.c(i).j(j, new ip1(this, j, j, (byte) 2));
    }

    public final void c(dbb dbbVar) {
        if (dbbVar.d != null) {
            d(dbbVar, cm.V2(on6.G(Math.round(dbbVar.f * 100.0f), "GiftCraftBackdropChance", dbbVar.d.name)));
        } else if (dbbVar.e != null) {
            d(dbbVar, cm.V2(on6.G(Math.round(dbbVar.f * 100.0f), "GiftCraftSymbolChance", dbbVar.e.name)));
        }
    }

    public final void d(dbb dbbVar, SpannableStringBuilder spannableStringBuilder) {
        pr5 pr5Var = this.a0;
        if (pr5Var != null) {
            pr5Var.f(true);
            this.a0 = null;
        }
        if (this.m0 || this.o0) {
            return;
        }
        View view = dbbVar.getParent() instanceof View ? (View) dbbVar.getParent() : null;
        float x = dbbVar.getX() + (view != null ? view.getX() : 0.0f);
        float y = dbbVar.getY() + (view != null ? view.getY() : 0.0f);
        pr5 pr5Var2 = new pr5(getContext(), 3);
        this.a0 = pr5Var2;
        pr5Var2.r(true);
        this.a0.v(spannableStringBuilder);
        pr5 pr5Var3 = this.a0;
        pr5Var3.h = pr5.a(pr5Var3.getText(), this.a0.getTextPaint());
        pr5 pr5Var4 = this.a0;
        pr5Var4.O = Layout.Alignment.ALIGN_CENTER;
        pr5Var4.setPadding(cm.M(2.0f), 0, cm.M(2.0f), 0);
        addView(this.a0, zdf.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a0.setTranslationY(y - cm.M(100.0f));
        this.a0.q(0.0f, ((dbbVar.getWidth() / 2.0f) + x) - cm.M(2.0f));
        this.a0.x();
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x04aa, code lost:
    
        if (r3 != null) goto L179;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(boolean z) {
        int i;
        mbb[] mbbVarArr;
        HashMap hashMap;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop;
        int i2;
        HashMap hashMap2;
        boolean z2;
        dbb[] dbbVarArr;
        TL_stars.starGiftAttributePattern stargiftattributepattern;
        LinearLayout linearLayout;
        boolean z3;
        TL_stars.StarGift starGift;
        int i3;
        int giftsSelectedCount = getGiftsSelectedCount();
        float giftsSuccessChance = getGiftsSuccessChance() / 10.0f;
        gfa gfaVar = this.e;
        ko koVar = (ko) gfaVar.b;
        boolean z4 = true;
        if (koVar != null) {
            koVar.c(Math.round(giftsSuccessChance) + "%", z, true);
            jbb jbbVar = (jbb) gfaVar.c;
            float f = giftsSuccessChance / 100.0f;
            jbbVar.d = f;
            if (!z) {
                jbbVar.b.e(true, f);
            }
            jbbVar.invalidate();
        }
        ko koVar2 = this.M;
        int i4 = 0;
        if (giftsSelectedCount <= 0) {
            if (this.r0 == null) {
                this.r0 = new SpannableStringBuilder("+");
                mq2 mq2Var = new mq2(R.drawable.filled_add_album, 0);
                mq2Var.L = 0.65f;
                mq2Var.M = 0.65f;
                SpannableStringBuilder spannableStringBuilder = this.r0;
                spannableStringBuilder.setSpan(mq2Var, 0, spannableStringBuilder.length(), 33);
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(on6.M0(2131749709, null));
            cm.L2(spannableStringBuilder2, this.r0, "+");
            koVar2.setText(spannableStringBuilder2);
        } else {
            koVar2.setText(cm.V2(on6.a0(null, null, 2131749676, fc.R0(getGiftsSuccessChance()))));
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
            h7b h7bVar = this.r;
            if (firstGift != null) {
                SpannableString spannableString = new SpannableString("x");
                i = 3;
                spannableString.setSpan(new cn(this.f0, h7bVar.getPaint().getFontMetricsInt()), 0, spannableString.length(), 33);
                h7bVar.setText(TextUtils.concat(cm.V2(on6.M0(2131749672, null)), "\n", spannableString, " ", cm.V2(on6.a0(null, null, 2131749671, this.g0, on6.E(firstGift.num, ',')))));
            } else {
                i = 3;
                SpannableString spannableString2 = new SpannableString("x");
                spannableString2.setSpan(new cn(this.f0, h7bVar.getPaint().getFontMetricsInt()), 0, spannableString2.length(), 33);
                h7bVar.setText(TextUtils.concat(cm.V2(on6.M0(2131749670, null)), "\n", spannableString2, " ", cm.V2(on6.a0(null, null, 2131749669, this.g0))));
            }
        } else {
            i = 3;
        }
        int[][] iArr3 = ep7.s1(this.d0).b4;
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            mbbVarArr = this.n;
            if (i7 >= mbbVarArr.length) {
                break;
            }
            mbb mbbVar = mbbVarArr[i7];
            if (mbbVar != null) {
                TL_stars.StarGift starGift2 = mbbVar.r;
                if ((starGift2 != null ? starGift2 : null) != null) {
                    i8++;
                    if (starGift2 == null) {
                        starGift2 = null;
                    }
                    TL_stars.starGiftAttributePattern stargiftattributepattern2 = (TL_stars.starGiftAttributePattern) afb.i(starGift2.attributes, TL_stars.starGiftAttributePattern.class);
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = (TL_stars.starGiftAttributeBackdrop) afb.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    hashMap3.put(Integer.valueOf(stargiftattributebackdrop2.backdrop_id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap3, Integer.valueOf(stargiftattributebackdrop2.backdrop_id), 0)).intValue() + 1));
                    hashMap4.put(Long.valueOf(stargiftattributepattern2.document.id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap4, Long.valueOf(stargiftattributepattern2.document.id), 0)).intValue() + 1));
                }
            }
            i7++;
        }
        boolean isEmpty = hashMap3.isEmpty();
        dbb[] dbbVarArr2 = this.y;
        if (isEmpty) {
            dbb dbbVar = dbbVarArr2[0];
            dbbVar.a(null);
            dbbVar.c(true, 0.0f);
            arrayList.add(dbbVar);
            for (int i9 = 1; i9 < 4; i9++) {
                dbbVarArr2[i9].setVisibility(8);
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
                    if (i12 >= mbbVarArr.length) {
                        stargiftattributebackdrop = null;
                        break;
                    }
                    mbb mbbVar2 = mbbVarArr[i12];
                    if (mbbVar2 != null) {
                        TL_stars.StarGift starGift3 = mbbVar2.r;
                        if ((starGift3 != null ? starGift3 : null) != null) {
                            if (starGift3 == null) {
                                starGift3 = null;
                            }
                            stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) afb.i(starGift3.attributes, TL_stars.starGiftAttributeBackdrop.class);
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
                    dbb dbbVar2 = dbbVarArr2[i11];
                    dbbVar2.a(stargiftattributebackdrop);
                    i2 = size;
                    int[] iArr4 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    int i13 = intValue2 - 1;
                    hashMap2 = hashMap4;
                    dbbVar2.c(z5, iArr4[Utilities.j(i13, iArr4.length - 1, 0)] / 1000.0f);
                    arrayList.add(dbbVar2);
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
                dbbVarArr2[i14].setVisibility(8);
            }
        }
        boolean isEmpty2 = hashMap.isEmpty();
        dbb[] dbbVarArr3 = this.H;
        if (isEmpty2) {
            dbb dbbVar3 = dbbVarArr3[0];
            dbbVar3.b(null);
            dbbVar3.c(true, 0.0f);
            arrayList.add(dbbVar3);
            for (int i15 = 1; i15 < 4; i15++) {
                dbbVarArr3[i15].setVisibility(8);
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
                    if (i18 >= mbbVarArr.length) {
                        dbbVarArr = dbbVarArr3;
                        stargiftattributepattern = null;
                        break;
                    }
                    mbb mbbVar3 = mbbVarArr[i18];
                    if (mbbVar3 != null) {
                        TL_stars.StarGift starGift4 = mbbVar3.r;
                        if ((starGift4 != null ? starGift4 : null) != null) {
                            if (starGift4 == null) {
                                starGift4 = null;
                            }
                            TL_stars.starGiftAttributePattern stargiftattributepattern3 = (TL_stars.starGiftAttributePattern) afb.i(starGift4.attributes, TL_stars.starGiftAttributePattern.class);
                            if (stargiftattributepattern3 != null) {
                                dbbVarArr = dbbVarArr3;
                                if (stargiftattributepattern3.document.id == longValue) {
                                    stargiftattributepattern = stargiftattributepattern3;
                                    break;
                                } else {
                                    i18++;
                                    dbbVarArr3 = dbbVarArr;
                                }
                            }
                        }
                    }
                    dbbVarArr = dbbVarArr3;
                    i18++;
                    dbbVarArr3 = dbbVarArr;
                }
                if (stargiftattributepattern != null) {
                    int i19 = i16 + 1;
                    dbb dbbVar4 = dbbVarArr[i16];
                    dbbVar4.b(stargiftattributepattern);
                    int[] iArr5 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    dbbVar4.c(true, iArr5[Utilities.j(intValue3 - 1, iArr5.length - 1, 0)] / 1000.0f);
                    arrayList.add(dbbVar4);
                    i16 = i19;
                }
                dbbVarArr3 = dbbVarArr;
            }
            dbb[] dbbVarArr4 = dbbVarArr3;
            z2 = true;
            while (i16 < 4) {
                dbbVarArr4[i16].setVisibility(8);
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
            dbb dbbVar5 = (dbb) arrayList.get(i20);
            if (!this.s || i20 < arrayList.size() / 2.0f) {
                linearLayout = this.w;
            }
            if (dbbVar5.getParent() != linearLayout) {
                ViewParent parent = dbbVar5.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                    boolean z6 = layoutTransition != null ? z2 : false;
                    i3 = i;
                    if (z6) {
                        layoutTransition.disableTransitionType(i3);
                    }
                    viewGroup.removeView(dbbVar5);
                    if (z6) {
                        layoutTransition.enableTransitionType(i3);
                    }
                    dbbVar5.animate().cancel();
                    dbbVar5.clearAnimation();
                    dbbVar5.setTranslationX(0.0f);
                    dbbVar5.setTranslationY(0.0f);
                    dbbVar5.setTranslationZ(0.0f);
                    dbbVar5.setAlpha(0.0f);
                    dbbVar5.setScaleX(1.0f);
                    dbbVar5.setScaleY(1.0f);
                    dbbVar5.setRotation(0.0f);
                    dbbVar5.setRotationX(0.0f);
                    dbbVar5.setRotationY(0.0f);
                } else {
                    i3 = i;
                }
                linearLayout.addView(dbbVar5, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            } else {
                i3 = i;
            }
            dbbVar5.setVisibility(0);
            i20++;
            i = i3;
        }
        linearLayout.animate().alpha(this.s ? 1.0f : 0.0f);
        this.I.animate().alpha(this.s ? 0.0f : this.h0 != null ? 1.0f : 0.25f);
        boolean z7 = z2;
        for (int i21 = 0; i21 < mbbVarArr.length; i21++) {
            mbb mbbVar4 = mbbVarArr[i21];
            if (mbbVar4 != null) {
                TL_stars.StarGift starGift5 = mbbVar4.r;
                if (starGift5 == null) {
                    starGift5 = null;
                }
                if (starGift5 != null) {
                    int i22 = R.drawable.msg_close;
                    if (z7) {
                        int i23 = i21 + 1;
                        while (true) {
                            if (i23 >= mbbVarArr.length) {
                                break;
                            }
                            mbb mbbVar5 = mbbVarArr[i23];
                            if (mbbVar5 != null) {
                                starGift = mbbVar5.r;
                                if ((starGift != null ? starGift : null) != null) {
                                }
                            }
                            i23++;
                        }
                        starGift = null;
                        mbb mbbVar6 = mbbVarArr[i21];
                        boolean z8 = (starGift == null || TextUtils.isEmpty(starGift.gift_address)) ? false : z2;
                        ImageView imageView = mbbVar6.f;
                        imageView.setScaleX(0.8f);
                        imageView.setScaleY(0.8f);
                        mbbVar6.s = z8;
                        if (z8) {
                            i22 = R.drawable.mini_replace2;
                        }
                        imageView.setImageResource(i22);
                        z3 = false;
                    } else {
                        ImageView imageView2 = mbbVar4.f;
                        imageView2.setScaleX(0.8f);
                        imageView2.setScaleY(0.8f);
                        z3 = false;
                        mbbVar4.s = false;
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
            mbb[] mbbVarArr = this.n;
            if (i >= mbbVarArr.length) {
                return null;
            }
            mbb mbbVar = mbbVarArr[i];
            if (mbbVar != null) {
                TL_stars.StarGift starGift = mbbVar.r;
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
            mbb[] mbbVarArr = this.n;
            if (i >= mbbVarArr.length) {
                return i2;
            }
            mbb mbbVar = mbbVarArr[i];
            if (mbbVar != null) {
                TL_stars.StarGift starGift = mbbVar.r;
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
            mbb[] mbbVarArr = this.n;
            if (i >= mbbVarArr.length) {
                return i2;
            }
            mbb mbbVar = mbbVarArr[i];
            if (mbbVar != null) {
                TL_stars.StarGift starGift = mbbVar.r;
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
        setTag(R.id.bulletin_delegate_tag, new iz(this, (byte) 20));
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

    public void setOnAddGift(rvc rvcVar) {
        this.j0 = rvcVar;
    }

    public void setOnClose(Runnable runnable) {
        this.k0 = runnable;
    }

    public void setOnCraft(tvc tvcVar) {
        this.i0 = tvcVar;
    }

    public void setOnPendingTap(Runnable runnable) {
        this.l0 = runnable;
    }
}
