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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class n5b extends FrameLayout {
    public final d5b[] E;
    public final an F;
    public final e5b G;
    public final LinearLayout H;
    public final jo I;
    public final jo J;
    public final fd9 K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final LinearLayout O;
    public u35[] P;
    public final FrameLayout Q;
    public final FrameLayout R;
    public final FrameLayout S;
    public final FrameLayout T;
    public in5 U;
    public final int[] V;
    public final int[] W;
    public final k0c a;
    public int a0;
    public final m5b b;
    public long b0;
    public final ImageView c;
    public TLRPC.Document c0;
    public final k9a[] d;
    public String d0;
    public final k9a e;
    public ArrayList e0;
    public final j5b f;
    public xpc f0;
    public vpc g0;
    public final h5b h;
    public Runnable h0;
    public Runnable i0;
    public boolean j0;
    public boolean k0;
    public boolean l0;
    public Runnable m0;
    public final l5b[] n;
    public fd9 n0;
    public SpannableStringBuilder o0;
    public final j1b r;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final d5b[] y;

    public n5b(Context context, final k0c k0cVar) {
        super(context);
        k9a[] k9aVarArr;
        int i = 6;
        this.V = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.W = new int[]{p0c.p1(0.08f, -1), p0c.p1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = k0cVar;
        m5b m5bVar = new m5b();
        this.b = m5bVar;
        Drawable e = o40.e(context, R.drawable.filled_forge);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        m5bVar.g = e;
        setBackground(m5bVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        addView(frameLayout, o6f.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.outline_question_mark);
        imageView.setBackground(new b6b(bm.M(24.0f), p0c.p1(0.08f, -1)));
        frameLayout.addView(imageView, o6f.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        final byte b = 0;
        imageView.setOnClickListener(new b5b(this, b));
        cdf.a(imageView);
        ImageView k = ho4.k(context, R.drawable.msg_close);
        k.setBackground(new b6b(bm.M(24.0f), p0c.p1(0.08f, -1)));
        frameLayout.addView(k, o6f.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        byte b2 = 1;
        k.setOnClickListener(new b5b(this, b2));
        cdf.a(k);
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(wi6.M0(2131749655, null));
        addView(textView, o6f.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        addView(frameLayout2, o6f.e(-1, -1, xw7.D1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.S = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, o6f.e(-1, -1, xw7.D1));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.T = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, o6f.e(-1, -1, xw7.D1));
        j1b j1bVar = new j1b(context);
        this.r = j1bVar;
        j1bVar.setGravity(17);
        j1bVar.setTextSize(1, 13.0f);
        j1bVar.setTextColor(-1);
        frameLayout2.addView(j1bVar, o6f.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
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
        a73 a73Var = a73.h;
        layoutTransition.setInterpolator(2, a73Var);
        layoutTransition.setInterpolator(3, a73Var);
        layoutTransition.setInterpolator(0, a73Var);
        layoutTransition.setInterpolator(1, a73Var);
        layoutTransition.setInterpolator(4, a73Var);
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
        layoutTransition2.setInterpolator(2, a73Var);
        layoutTransition2.setInterpolator(3, a73Var);
        layoutTransition2.setInterpolator(0, a73Var);
        layoutTransition2.setInterpolator(1, a73Var);
        layoutTransition2.setInterpolator(4, a73Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new d5b[4];
        this.E = new d5b[4];
        for (int i2 = 0; i2 < 4; i2++) {
            LinearLayout linearLayout3 = this.w;
            d5b[] d5bVarArr = this.y;
            d5b d5bVar = new d5b(context);
            d5bVarArr[i2] = d5bVar;
            linearLayout3.addView(d5bVar, o6f.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i2].setOnClickListener(new b5b(this, b3));
        }
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout4 = this.w;
            d5b[] d5bVarArr2 = this.E;
            d5b d5bVar2 = new d5b(context);
            d5bVarArr2[i3] = d5bVar2;
            linearLayout4.addView(d5bVar2, o6f.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.E[i3].setOnClickListener(new b5b(this, b4));
        }
        this.n = new l5b[4];
        this.d = new k9a[6];
        int i4 = 0;
        while (true) {
            k9aVarArr = this.d;
            if (i4 >= i) {
                break;
            }
            byte b5 = i4 == 5 ? b2 : (byte) 0;
            k9a k9aVar = new k9a(context, (byte) 29);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new b6b(bm.M(24.0f), p0c.p1(0.08f, -1)));
            k9aVar.addView(frameLayout5, o6f.d(-1, -1.0f, xw7.D1, 2.0f, 2.0f, 2.0f, 2.0f));
            mf0 mf0Var = new mf0(context);
            mf0Var.setImageResource(R.drawable.large_forge);
            mf0Var.setAlpha(b5 != 0 ? 1.0f : 0.45f);
            int i5 = b5 != 0 ? 42 : 64;
            frameLayout5.addView(mf0Var, o6f.e(i5, i5, 17));
            if (b5 != 0) {
                mf0Var.setTranslationX(bm.M(-4.0f));
                i5b i5bVar = new i5b(context);
                k9aVar.c = i5bVar;
                i5bVar.e = bm.M(37.0f);
                i5bVar.a.setStrokeWidth(bm.O(4.66f));
                frameLayout5.addView(i5bVar, o6f.e(90, 90, 17));
                jo joVar = new jo(context, false, false, false);
                k9aVar.b = joVar;
                joVar.getDrawable().r(false, true);
                joVar.setTypeface(bm.o());
                joVar.setTextColor(-1);
                joVar.setTextSize(bm.M(14.0f));
                joVar.setGravity(17);
                joVar.setText("0%");
                frameLayout5.addView(joVar, o6f.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            k9aVarArr[i4] = k9aVar;
            i4++;
            i = 6;
            b2 = 1;
        }
        this.e = k9aVarArr[5];
        j5b j5bVar = new j5b(context);
        this.f = j5bVar;
        j5bVar.setVisibility(8);
        j5bVar.setAlpha(0.0f);
        addView(j5bVar, o6f.d(xw7.W4, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        h5b h5bVar = new h5b(context, this.d);
        this.h = h5bVar;
        addView(h5bVar, o6f.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        an anVar = new an(context);
        this.F = anVar;
        anVar.setTextSize(1, 12.0f);
        anVar.setTypeface(bm.o());
        anVar.setText(bm.I2(wi6.M0(2131749651, null), false, bm.M(1.0f), bm.M(1.0f)));
        anVar.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        anVar.setGravity(17);
        anVar.setTextColor(-1);
        anVar.setAlpha(this.e0 != null ? 1.0f : 0.25f);
        anVar.setBackground(new b6b(bm.M(14.0f), p0c.p1(0.08f, -1)));
        cdf.b(anVar, 0.02f, 1.2f);
        this.R.addView(anVar, o6f.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        anVar.setOnClickListener(new View.OnClickListener(this) { // from class: c5b
            public final /* synthetic */ n5b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b) {
                    case 0:
                        n5b n5bVar = this.b;
                        if (n5bVar.F.getAlpha() >= 1.0f && !n5bVar.j0 && !n5bVar.l0 && n5bVar.e0 != null) {
                            new u2b(n5bVar.getContext(), k0cVar, n5bVar.a0, n5bVar.d0, n5bVar.e0, true).show();
                            break;
                        }
                        break;
                    default:
                        n5b n5bVar2 = this.b;
                        LinearLayout linearLayout5 = n5bVar2.H;
                        l5b[] l5bVarArr = n5bVar2.n;
                        if (n5bVar2.getAlpha() >= 1.0f && !n5bVar2.j0) {
                            if (n5bVar2.l0) {
                                n5bVar2.b(n5bVar2.a0, n5bVar2.b0, n5bVar2.c0, n5bVar2.d0);
                                break;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                int i6 = 0;
                                while (true) {
                                    if (i6 < l5bVarArr.length) {
                                        l5b l5bVar = l5bVarArr[i6];
                                        if (l5bVar != null) {
                                            TL_stars.StarGift starGift = l5bVar.r;
                                            if ((starGift != null ? starGift : null) != null) {
                                                arrayList.add(starGift != null ? starGift : null);
                                            }
                                        }
                                        i6++;
                                    } else if (!arrayList.isEmpty() && n5bVar2.f0 != null) {
                                        for (l5b l5bVar2 : l5bVarArr) {
                                            if (l5bVar2 != null && l5bVar2.n) {
                                                b41 I = new j41(n5bVar2, k0cVar).I(R.raw.timer_toast, wi6.M0(2131749673, null), wi6.M0(2131749672, null));
                                                f31 f31Var = I.e;
                                                if (f31Var instanceof y31) {
                                                    y31 y31Var = (y31) f31Var;
                                                    ud6 ud6Var = y31Var.b;
                                                    ud6 ud6Var2 = y31Var.c;
                                                    ud6Var.setTextSize(1, 15.0f);
                                                    ud6Var2.setTextSize(1, 15.0f);
                                                    ud6Var.setPadding(bm.M(4.0f), 0, bm.M(16.0f), 0);
                                                    ud6Var2.setPadding(bm.M(4.0f), 0, bm.M(16.0f), 0);
                                                }
                                                n5b.a(I);
                                                I.j();
                                                break;
                                            }
                                        }
                                        TextView textView2 = n5bVar2.L;
                                        n5bVar2.j0 = true;
                                        n5bVar2.l0 = false;
                                        in5 in5Var = n5bVar2.U;
                                        if (in5Var != null) {
                                            in5Var.f(true);
                                            n5bVar2.U = null;
                                        }
                                        textView2.setText("");
                                        n5bVar2.M.setText(wi6.a0(null, null, 2131749676, fc.K0(n5bVar2.getGiftsSuccessChance())));
                                        for (int i7 = 0; i7 < l5bVarArr.length; i7++) {
                                            l5b l5bVar3 = l5bVarArr[i7];
                                            if (l5bVar3 != null) {
                                                l5bVar3.setClickable(false);
                                                l5b l5bVar4 = l5bVarArr[i7];
                                                TL_stars.StarGift starGift2 = l5bVar4.r;
                                                if (starGift2 == null) {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 == null) {
                                                    l5bVar4.animate().alpha(0.0f).start();
                                                }
                                            }
                                        }
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 < l5bVarArr.length) {
                                                l5b l5bVar5 = l5bVarArr[i8];
                                                if (l5bVar5 != null) {
                                                    TL_stars.StarGift starGift3 = l5bVar5.r;
                                                    if ((starGift3 != null ? starGift3 : null) != null) {
                                                        if (starGift3 == null) {
                                                            starGift3 = null;
                                                        }
                                                        textView2.setText(starGift3.title + " #" + wi6.E(starGift3.num, ','));
                                                    }
                                                }
                                                i8++;
                                            }
                                        }
                                        n5bVar2.R.animate().alpha(0.0f).start();
                                        linearLayout5.animate().alpha(0.0f).start();
                                        n5bVar2.S.animate().alpha(1.0f).start();
                                        n5bVar2.Q.animate().alpha(0.25f).start();
                                        n5bVar2.K.d();
                                        ArrayList arrayList2 = new ArrayList();
                                        for (l5b l5bVar6 : l5bVarArr) {
                                            TL_stars.StarGift starGift4 = l5bVar6.r;
                                            if ((starGift4 != null ? starGift4 : null) != null) {
                                                if (starGift4 == null) {
                                                    starGift4 = null;
                                                }
                                                arrayList2.add(starGift4);
                                            }
                                        }
                                        n5bVar2.f0.a(arrayList2, new ji7(n5bVar2, arrayList2, (byte) 12), new jha(n5bVar2, (byte) 19));
                                        break;
                                    } else {
                                        bm.F3(linearLayout5);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        this.R.addView(this.w, o6f.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.R.addView(this.x, o6f.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.H = linearLayout5;
        linearLayout5.setOrientation(1);
        e5b e5bVar = new e5b();
        this.G = e5bVar;
        linearLayout5.setBackground(e5bVar);
        e5bVar.a(p0c.p1(0.08f, -1), p0c.p1(0.08f, -1));
        cdf.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, o6f.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        final byte b6 = 1;
        linearLayout5.setOnClickListener(new View.OnClickListener(this) { // from class: c5b
            public final /* synthetic */ n5b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b6) {
                    case 0:
                        n5b n5bVar = this.b;
                        if (n5bVar.F.getAlpha() >= 1.0f && !n5bVar.j0 && !n5bVar.l0 && n5bVar.e0 != null) {
                            new u2b(n5bVar.getContext(), k0cVar, n5bVar.a0, n5bVar.d0, n5bVar.e0, true).show();
                            break;
                        }
                        break;
                    default:
                        n5b n5bVar2 = this.b;
                        LinearLayout linearLayout52 = n5bVar2.H;
                        l5b[] l5bVarArr = n5bVar2.n;
                        if (n5bVar2.getAlpha() >= 1.0f && !n5bVar2.j0) {
                            if (n5bVar2.l0) {
                                n5bVar2.b(n5bVar2.a0, n5bVar2.b0, n5bVar2.c0, n5bVar2.d0);
                                break;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                int i6 = 0;
                                while (true) {
                                    if (i6 < l5bVarArr.length) {
                                        l5b l5bVar = l5bVarArr[i6];
                                        if (l5bVar != null) {
                                            TL_stars.StarGift starGift = l5bVar.r;
                                            if ((starGift != null ? starGift : null) != null) {
                                                arrayList.add(starGift != null ? starGift : null);
                                            }
                                        }
                                        i6++;
                                    } else if (!arrayList.isEmpty() && n5bVar2.f0 != null) {
                                        for (l5b l5bVar2 : l5bVarArr) {
                                            if (l5bVar2 != null && l5bVar2.n) {
                                                b41 I = new j41(n5bVar2, k0cVar).I(R.raw.timer_toast, wi6.M0(2131749673, null), wi6.M0(2131749672, null));
                                                f31 f31Var = I.e;
                                                if (f31Var instanceof y31) {
                                                    y31 y31Var = (y31) f31Var;
                                                    ud6 ud6Var = y31Var.b;
                                                    ud6 ud6Var2 = y31Var.c;
                                                    ud6Var.setTextSize(1, 15.0f);
                                                    ud6Var2.setTextSize(1, 15.0f);
                                                    ud6Var.setPadding(bm.M(4.0f), 0, bm.M(16.0f), 0);
                                                    ud6Var2.setPadding(bm.M(4.0f), 0, bm.M(16.0f), 0);
                                                }
                                                n5b.a(I);
                                                I.j();
                                                break;
                                            }
                                        }
                                        TextView textView2 = n5bVar2.L;
                                        n5bVar2.j0 = true;
                                        n5bVar2.l0 = false;
                                        in5 in5Var = n5bVar2.U;
                                        if (in5Var != null) {
                                            in5Var.f(true);
                                            n5bVar2.U = null;
                                        }
                                        textView2.setText("");
                                        n5bVar2.M.setText(wi6.a0(null, null, 2131749676, fc.K0(n5bVar2.getGiftsSuccessChance())));
                                        for (int i7 = 0; i7 < l5bVarArr.length; i7++) {
                                            l5b l5bVar3 = l5bVarArr[i7];
                                            if (l5bVar3 != null) {
                                                l5bVar3.setClickable(false);
                                                l5b l5bVar4 = l5bVarArr[i7];
                                                TL_stars.StarGift starGift2 = l5bVar4.r;
                                                if (starGift2 == null) {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 == null) {
                                                    l5bVar4.animate().alpha(0.0f).start();
                                                }
                                            }
                                        }
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 < l5bVarArr.length) {
                                                l5b l5bVar5 = l5bVarArr[i8];
                                                if (l5bVar5 != null) {
                                                    TL_stars.StarGift starGift3 = l5bVar5.r;
                                                    if ((starGift3 != null ? starGift3 : null) != null) {
                                                        if (starGift3 == null) {
                                                            starGift3 = null;
                                                        }
                                                        textView2.setText(starGift3.title + " #" + wi6.E(starGift3.num, ','));
                                                    }
                                                }
                                                i8++;
                                            }
                                        }
                                        n5bVar2.R.animate().alpha(0.0f).start();
                                        linearLayout52.animate().alpha(0.0f).start();
                                        n5bVar2.S.animate().alpha(1.0f).start();
                                        n5bVar2.Q.animate().alpha(0.25f).start();
                                        n5bVar2.K.d();
                                        ArrayList arrayList2 = new ArrayList();
                                        for (l5b l5bVar6 : l5bVarArr) {
                                            TL_stars.StarGift starGift4 = l5bVar6.r;
                                            if ((starGift4 != null ? starGift4 : null) != null) {
                                                if (starGift4 == null) {
                                                    starGift4 = null;
                                                }
                                                arrayList2.add(starGift4);
                                            }
                                        }
                                        n5bVar2.f0.a(arrayList2, new ji7(n5bVar2, arrayList2, (byte) 12), new jha(n5bVar2, (byte) 19));
                                        break;
                                    } else {
                                        bm.F3(linearLayout52);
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
        joVar2.setTextColor(p0c.p1(0.75f, -1));
        joVar2.setText(wi6.M0(2131749697, null));
        joVar2.setTextSize(bm.M(14.0f));
        linearLayout5.addView(joVar2, o6f.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        jo joVar3 = new jo(context, false, false, false);
        this.J = joVar3;
        joVar3.getDrawable().r(true, false);
        joVar3.setGravity(17);
        joVar3.setTextColor(p0c.p1(0.75f, -1));
        joVar3.setText(bm.W2(wi6.a0(null, null, 2131749663, "0%")));
        joVar3.setTextSize(bm.M(12.0f));
        linearLayout5.addView(joVar3, o6f.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        fd9 fd9Var = new fd9(context);
        this.K = fd9Var;
        fd9Var.setAutoRepeat(true);
        fd9Var.f(R.raw.gift_crafting, 30, 30, null);
        linearLayout6.addView(fd9Var, o6f.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(bm.o());
        textView2.setGravity(17);
        textView2.setText(wi6.M0(2131749674, null));
        linearLayout6.addView(textView2, o6f.t(-2, -2, 17, 0, 0, 0, 0));
        this.S.addView(linearLayout6, o6f.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.L = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(p0c.p1(0.5f, -1));
        textView3.setTypeface(bm.o());
        textView3.setGravity(17);
        TextView m = vu8.m(this.S, textView3, o6f.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.M = m;
        m.setTextSize(1, 13.0f);
        m.setTextColor(-1);
        m.setTypeface(bm.o());
        m.setGravity(17);
        m.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        m.setBackground(new b6b(bm.M(14.0f), p0c.p1(0.08f, -1)));
        TextView m2 = vu8.m(this.S, m, o6f.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        m2.setTextSize(1, 13.0f);
        m2.setTextColor(p0c.p1(0.5f, -1));
        nu9.q(m2, 17, null, 2131749675);
        TextView m3 = vu8.m(this.S, m2, o6f.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        m3.setText(wi6.M0(2131749688, null));
        m3.setTextColor(-505270);
        m3.setTextSize(1, 20.0f);
        m3.setTypeface(bm.o());
        m3.setGravity(17);
        TextView m4 = vu8.m(this.T, m3, o6f.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.N = m4;
        m4.setTextColor(-17253);
        m4.setTextSize(1, 13.0f);
        m4.setGravity(17);
        this.T.addView(m4, o6f.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.O = linearLayout7;
        linearLayout7.setOrientation(0);
        this.T.addView(linearLayout7, o6f.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.P = null;
        e(true);
    }

    public static void a(b41 b41Var) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-11841184);
        gradientDrawable.setCornerRadius(bm.M(100.0f));
        f31 f31Var = b41Var.e;
        f31Var.setCustomBackground(gradientDrawable);
        b41Var.l = true;
        f31Var.pillStyle = true;
        f31Var.f();
    }

    public final void b(int i, long j, TLRPC.Document document, String str) {
        l5b[] l5bVarArr;
        this.a0 = i;
        this.b0 = j;
        this.c0 = document;
        this.d0 = str;
        this.j0 = false;
        this.l0 = false;
        int i2 = 0;
        while (true) {
            l5bVarArr = this.n;
            if (i2 >= l5bVarArr.length) {
                break;
            }
            l5b l5bVar = l5bVarArr[i2];
            if (l5bVar != null) {
                bm.F2(l5bVar);
            }
            i2++;
        }
        h5b h5bVar = this.h;
        View[] viewArr = h5bVar.a;
        g5b g5bVar = h5bVar.I;
        if (g5bVar != null) {
            g5bVar.e = true;
            g5bVar.l = false;
            g5bVar.a.I = null;
            h5bVar.I = null;
        }
        ValueAnimator valueAnimator = h5bVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            h5bVar.H = null;
        }
        h5bVar.G = -1;
        h5bVar.F = 0.0f;
        h5bVar.w.clear();
        h5bVar.x.clear();
        h5bVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            h5bVar.E[i3] = 0.0f;
        }
        h5bVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            h5bVar.addView(viewArr[i4], o6f.e(xw7.s1, xw7.s1, 17));
        }
        Matrix.setIdentityM(h5bVar.c, 0);
        h5bVar.e = 0.0f;
        h5bVar.d = 0.0f;
        h5bVar.f = true;
        l5b l5bVar2 = new l5b(getContext());
        l5bVarArr[0] = l5bVar2;
        addView(l5bVar2, o6f.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        l5b l5bVar3 = new l5b(getContext());
        l5bVarArr[1] = l5bVar3;
        addView(l5bVar3, o6f.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        l5b l5bVar4 = new l5b(getContext());
        l5bVarArr[2] = l5bVar4;
        addView(l5bVar4, o6f.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        l5b l5bVar5 = new l5b(getContext());
        l5bVarArr[3] = l5bVar5;
        addView(l5bVar5, o6f.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < l5bVarArr.length; i5++) {
            cdf.a(l5bVarArr[i5]);
            l5bVarArr[i5].setClickable(true);
            l5bVarArr[i5].setOnClickListener(new b5b(this, (byte) 4));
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
        j5b j5bVar = this.f;
        j5bVar.setVisibility(8);
        j5bVar.setAlpha(0.0f);
        String M0 = wi6.M0(2131749697, null);
        jo joVar = this.I;
        joVar.setText(M0);
        joVar.setTranslationY(0.0f);
        this.J.setAlpha(1.0f);
        l05.c(i).j(j, new jo1(this, j, j, (byte) 2));
    }

    public final void c(d5b d5bVar) {
        if (d5bVar.d != null) {
            d(d5bVar, bm.W2(wi6.G(Math.round(d5bVar.f * 100.0f), "GiftCraftBackdropChance", d5bVar.d.name)));
        } else if (d5bVar.e != null) {
            d(d5bVar, bm.W2(wi6.G(Math.round(d5bVar.f * 100.0f), "GiftCraftSymbolChance", d5bVar.e.name)));
        }
    }

    public final void d(d5b d5bVar, SpannableStringBuilder spannableStringBuilder) {
        in5 in5Var = this.U;
        if (in5Var != null) {
            in5Var.f(true);
            this.U = null;
        }
        if (this.j0 || this.l0) {
            return;
        }
        View view = d5bVar.getParent() instanceof View ? (View) d5bVar.getParent() : null;
        float x = d5bVar.getX() + (view != null ? view.getX() : 0.0f);
        float y = d5bVar.getY() + (view != null ? view.getY() : 0.0f);
        in5 in5Var2 = new in5(getContext(), 3);
        this.U = in5Var2;
        in5Var2.q(true);
        this.U.u(spannableStringBuilder);
        in5 in5Var3 = this.U;
        in5Var3.h = in5.a(in5Var3.getText(), this.U.getTextPaint());
        in5 in5Var4 = this.U;
        in5Var4.L = Layout.Alignment.ALIGN_CENTER;
        in5Var4.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        addView(this.U, o6f.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.U.setTranslationY(y - bm.M(100.0f));
        this.U.p(0.0f, ((d5bVar.getWidth() / 2.0f) + x) - bm.M(2.0f));
        this.U.x();
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x04a4, code lost:
    
        if (r3 != null) goto L178;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(boolean z) {
        int i;
        l5b[] l5bVarArr;
        HashMap hashMap;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop;
        int i2;
        HashMap hashMap2;
        boolean z2;
        d5b[] d5bVarArr;
        TL_stars.starGiftAttributePattern stargiftattributepattern;
        LinearLayout linearLayout;
        boolean z3;
        TL_stars.StarGift starGift;
        int i3;
        int giftsSelectedCount = getGiftsSelectedCount();
        float giftsSuccessChance = getGiftsSuccessChance() / 10.0f;
        k9a k9aVar = this.e;
        jo joVar = (jo) k9aVar.b;
        boolean z4 = true;
        if (joVar != null) {
            joVar.c(Math.round(giftsSuccessChance) + "%", z, true);
            i5b i5bVar = (i5b) k9aVar.c;
            float f = giftsSuccessChance / 100.0f;
            i5bVar.d = f;
            if (!z) {
                i5bVar.b.f(true, f);
            }
            i5bVar.invalidate();
        }
        jo joVar2 = this.J;
        int i4 = 0;
        if (giftsSelectedCount <= 0) {
            if (this.o0 == null) {
                this.o0 = new SpannableStringBuilder("+");
                gp2 gp2Var = new gp2(R.drawable.filled_add_album, 0);
                gp2Var.I = 0.65f;
                gp2Var.J = 0.65f;
                SpannableStringBuilder spannableStringBuilder = this.o0;
                spannableStringBuilder.setSpan(gp2Var, 0, spannableStringBuilder.length(), 33);
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wi6.M0(2131749696, null));
            bm.M2(spannableStringBuilder2, this.o0, "+");
            joVar2.setText(spannableStringBuilder2);
        } else {
            joVar2.setText(bm.W2(wi6.a0(null, null, 2131749663, fc.K0(getGiftsSuccessChance()))));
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
            j1b j1bVar = this.r;
            if (firstGift != null) {
                SpannableString spannableString = new SpannableString("x");
                i = 3;
                spannableString.setSpan(new bn(this.c0, j1bVar.getPaint().getFontMetricsInt()), 0, spannableString.length(), 33);
                j1bVar.setText(TextUtils.concat(bm.W2(wi6.M0(2131749659, null)), "\n", spannableString, " ", bm.W2(wi6.a0(null, null, 2131749658, this.d0, wi6.E(firstGift.num, ',')))));
            } else {
                i = 3;
                SpannableString spannableString2 = new SpannableString("x");
                spannableString2.setSpan(new bn(this.c0, j1bVar.getPaint().getFontMetricsInt()), 0, spannableString2.length(), 33);
                j1bVar.setText(TextUtils.concat(bm.W2(wi6.M0(2131749657, null)), "\n", spannableString2, " ", bm.W2(wi6.a0(null, null, 2131749656, this.d0))));
            }
        } else {
            i = 3;
        }
        int[][] iArr3 = pk7.u1(this.a0).Y3;
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            l5bVarArr = this.n;
            if (i7 >= l5bVarArr.length) {
                break;
            }
            l5b l5bVar = l5bVarArr[i7];
            if (l5bVar != null) {
                TL_stars.StarGift starGift2 = l5bVar.r;
                if ((starGift2 != null ? starGift2 : null) != null) {
                    i8++;
                    if (starGift2 == null) {
                        starGift2 = null;
                    }
                    TL_stars.starGiftAttributePattern stargiftattributepattern2 = (TL_stars.starGiftAttributePattern) a9b.i(starGift2.attributes, TL_stars.starGiftAttributePattern.class);
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = (TL_stars.starGiftAttributeBackdrop) a9b.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    hashMap3.put(Integer.valueOf(stargiftattributebackdrop2.backdrop_id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap3, Integer.valueOf(stargiftattributebackdrop2.backdrop_id), 0)).intValue() + 1));
                    hashMap4.put(Long.valueOf(stargiftattributepattern2.document.id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap4, Long.valueOf(stargiftattributepattern2.document.id), 0)).intValue() + 1));
                }
            }
            i7++;
        }
        boolean isEmpty = hashMap3.isEmpty();
        d5b[] d5bVarArr2 = this.y;
        if (isEmpty) {
            d5b d5bVar = d5bVarArr2[0];
            d5bVar.a(null);
            d5bVar.c(true, 0.0f);
            arrayList.add(d5bVar);
            for (int i9 = 1; i9 < 4; i9++) {
                d5bVarArr2[i9].setVisibility(8);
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
                    if (i12 >= l5bVarArr.length) {
                        stargiftattributebackdrop = null;
                        break;
                    }
                    l5b l5bVar2 = l5bVarArr[i12];
                    if (l5bVar2 != null) {
                        TL_stars.StarGift starGift3 = l5bVar2.r;
                        if ((starGift3 != null ? starGift3 : null) != null) {
                            if (starGift3 == null) {
                                starGift3 = null;
                            }
                            stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) a9b.i(starGift3.attributes, TL_stars.starGiftAttributeBackdrop.class);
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
                    d5b d5bVar2 = d5bVarArr2[i11];
                    d5bVar2.a(stargiftattributebackdrop);
                    i2 = size;
                    int[] iArr4 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    int i13 = intValue2 - 1;
                    hashMap2 = hashMap4;
                    d5bVar2.c(z5, iArr4[Utilities.j(i13, iArr4.length - 1, 0)] / 1000.0f);
                    arrayList.add(d5bVar2);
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
                d5bVarArr2[i14].setVisibility(8);
            }
        }
        boolean isEmpty2 = hashMap.isEmpty();
        d5b[] d5bVarArr3 = this.E;
        if (isEmpty2) {
            d5b d5bVar3 = d5bVarArr3[0];
            d5bVar3.b(null);
            d5bVar3.c(true, 0.0f);
            arrayList.add(d5bVar3);
            for (int i15 = 1; i15 < 4; i15++) {
                d5bVarArr3[i15].setVisibility(8);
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
                    if (i18 >= l5bVarArr.length) {
                        d5bVarArr = d5bVarArr3;
                        stargiftattributepattern = null;
                        break;
                    }
                    l5b l5bVar3 = l5bVarArr[i18];
                    if (l5bVar3 != null) {
                        TL_stars.StarGift starGift4 = l5bVar3.r;
                        if ((starGift4 != null ? starGift4 : null) != null) {
                            if (starGift4 == null) {
                                starGift4 = null;
                            }
                            TL_stars.starGiftAttributePattern stargiftattributepattern3 = (TL_stars.starGiftAttributePattern) a9b.i(starGift4.attributes, TL_stars.starGiftAttributePattern.class);
                            if (stargiftattributepattern3 != null) {
                                d5bVarArr = d5bVarArr3;
                                if (stargiftattributepattern3.document.id == longValue) {
                                    stargiftattributepattern = stargiftattributepattern3;
                                    break;
                                } else {
                                    i18++;
                                    d5bVarArr3 = d5bVarArr;
                                }
                            }
                        }
                    }
                    d5bVarArr = d5bVarArr3;
                    i18++;
                    d5bVarArr3 = d5bVarArr;
                }
                if (stargiftattributepattern != null) {
                    int i19 = i16 + 1;
                    d5b d5bVar4 = d5bVarArr[i16];
                    d5bVar4.b(stargiftattributepattern);
                    int[] iArr5 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    d5bVar4.c(true, iArr5[Utilities.j(intValue3 - 1, iArr5.length - 1, 0)] / 1000.0f);
                    arrayList.add(d5bVar4);
                    i16 = i19;
                }
                d5bVarArr3 = d5bVarArr;
            }
            d5b[] d5bVarArr4 = d5bVarArr3;
            z2 = true;
            while (i16 < 4) {
                d5bVarArr4[i16].setVisibility(8);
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
            d5b d5bVar5 = (d5b) arrayList.get(i20);
            if (!this.s || i20 < arrayList.size() / 2.0f) {
                linearLayout = this.w;
            }
            if (d5bVar5.getParent() != linearLayout) {
                ViewParent parent = d5bVar5.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                    boolean z6 = layoutTransition != null ? z2 : false;
                    i3 = i;
                    if (z6) {
                        layoutTransition.disableTransitionType(i3);
                    }
                    viewGroup.removeView(d5bVar5);
                    if (z6) {
                        layoutTransition.enableTransitionType(i3);
                    }
                    d5bVar5.animate().cancel();
                    d5bVar5.clearAnimation();
                    d5bVar5.setTranslationX(0.0f);
                    d5bVar5.setTranslationY(0.0f);
                    d5bVar5.setTranslationZ(0.0f);
                    d5bVar5.setAlpha(0.0f);
                    d5bVar5.setScaleX(1.0f);
                    d5bVar5.setScaleY(1.0f);
                    d5bVar5.setRotation(0.0f);
                    d5bVar5.setRotationX(0.0f);
                    d5bVar5.setRotationY(0.0f);
                } else {
                    i3 = i;
                }
                linearLayout.addView(d5bVar5, o6f.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            } else {
                i3 = i;
            }
            d5bVar5.setVisibility(0);
            i20++;
            i = i3;
        }
        linearLayout.animate().alpha(this.s ? 1.0f : 0.0f);
        this.F.animate().alpha(this.s ? 0.0f : this.e0 != null ? 1.0f : 0.25f);
        boolean z7 = z2;
        for (int i21 = 0; i21 < l5bVarArr.length; i21++) {
            l5b l5bVar4 = l5bVarArr[i21];
            if (l5bVar4 != null) {
                TL_stars.StarGift starGift5 = l5bVar4.r;
                if (starGift5 == null) {
                    starGift5 = null;
                }
                if (starGift5 != null) {
                    if (z7) {
                        int i22 = i21 + 1;
                        while (true) {
                            if (i22 >= l5bVarArr.length) {
                                break;
                            }
                            l5b l5bVar5 = l5bVarArr[i22];
                            if (l5bVar5 != null) {
                                starGift = l5bVar5.r;
                                if ((starGift != null ? starGift : null) != null) {
                                }
                            }
                            i22++;
                        }
                        starGift = null;
                        l5bVarArr[i21].d((starGift == null || TextUtils.isEmpty(starGift.gift_address)) ? false : z2);
                        z3 = false;
                    } else {
                        z3 = false;
                        l5bVar4.d(false);
                    }
                    z7 = z3;
                }
            }
        }
    }

    public TL_stars.StarGift getFirstGift() {
        int i = 0;
        while (true) {
            l5b[] l5bVarArr = this.n;
            if (i >= l5bVarArr.length) {
                return null;
            }
            l5b l5bVar = l5bVarArr[i];
            if (l5bVar != null) {
                TL_stars.StarGift starGift = l5bVar.r;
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
            l5b[] l5bVarArr = this.n;
            if (i >= l5bVarArr.length) {
                return i2;
            }
            l5b l5bVar = l5bVarArr[i];
            if (l5bVar != null) {
                TL_stars.StarGift starGift = l5bVar.r;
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
            l5b[] l5bVarArr = this.n;
            if (i >= l5bVarArr.length) {
                return i2;
            }
            l5b l5bVar = l5bVarArr[i];
            if (l5bVar != null) {
                TL_stars.StarGift starGift = l5bVar.r;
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
        setTag(R.id.bulletin_delegate_tag, new dz(this, (byte) 21));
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

    public void setOnAddGift(vpc vpcVar) {
        this.g0 = vpcVar;
    }

    public void setOnClose(Runnable runnable) {
        this.h0 = runnable;
    }

    public void setOnCraft(xpc xpcVar) {
        this.f0 = xpcVar;
    }

    public void setOnPendingTap(Runnable runnable) {
        this.i0 = runnable;
    }
}
