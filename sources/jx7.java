// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jx7 extends ny0 {
    public static final /* synthetic */ int u2 = 0;
    public final c R1;
    public final TextView S1;
    public final ma6 T1;
    public final dpb U1;
    public final ma6 V1;
    public final TextView W1;
    public final a61 X1;
    public final a61 Y1;
    public j65 Z1;
    public Runnable a2;
    public long b2;
    public boolean c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;
    public boolean g2;
    public final fx7 h2;
    public int i2;
    public qk6 j2;
    public final fx7 k2;
    public int l2;
    public Runnable m2;
    public pic n2;
    public da5 o2;
    public pic p2;
    public final ImageView q2;
    public final FrameLayout r2;
    public zx7 s2;
    public boolean t2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.String, rtb] */
    /* JADX WARN: Type inference failed for: r13v3 */
    public jx7(Context context, int i, TL_stars.StarGift starGift, rtb rtbVar) {
        super(context, rtbVar);
        int i2;
        final ?? r12;
        ?? r13;
        Object obj;
        boolean z;
        final byte b = 0;
        this.h2 = new fx7(this, (byte) 0);
        this.k2 = new fx7(this, (byte) 2);
        this.l2 = 2131749568;
        this.a = i;
        this.R1 = c.D(i);
        F();
        this.O1.setLayoutParams(new ad9(-1, -2));
        this.q1 = 0.1f;
        float f = this.s0 / ol.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1.addView(frameLayout, sye.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.q2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_close);
        uub.s(imageView, wtb.m6, rtbVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(wtb.f0(wtb.v0(wtb.i6, rtbVar), 1, -1));
        imageView.setContentDescription(of6.M0(2131751998, null));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: hx7
            public final /* synthetic */ jx7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                jx7 jx7Var = this.b;
                switch (b2) {
                    case 0:
                        jx7Var.dismiss();
                        break;
                    case 1:
                        if (!jx7Var.c2) {
                            jx7Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!jx7Var.c2 && !jx7Var.g2 && jx7Var.Z1 != null) {
                            if (jx7Var.a2 == null) {
                                jx7Var.V0();
                                break;
                            } else {
                                jx7Var.g2 = true;
                                jx7Var.Y1.setLoading(true);
                                ol.e3(jx7Var.h2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, sye.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            ix7 ix7Var = new ix7(i, rtbVar, context);
            if (b3b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            ix7Var.h(starGift, false, false, false, z, false);
            ix7Var.setImageSize(ol.M(90.0f));
            ix7Var.K.setVisibility(8);
            frameLayout.addView(ix7Var, sye.d(ds7.E1, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i3 = wtb.G6;
        TextView b2 = t6f.b(context, 20.0f, i3, r12, r13);
        this.S1 = b2;
        b2.setGravity(17);
        this.O1.addView(b2, sye.t(-1, -2, 17, 32, starGift == null ? 20 : 0, 32, 0));
        ma6 ma6Var = new ma6(context, rtbVar);
        this.T1 = ma6Var;
        ma6Var.setTextSize(r12, 15.0f);
        ma6Var.setGravity(17);
        uub.X(ma6Var, i3, rtbVar);
        uub.G(ma6Var, wtb.J6, rtbVar);
        this.O1.addView(ma6Var, sye.t(-1, -2, 17, 32, 8, 32, 0));
        dpb dpbVar = new dpb(context, rtbVar);
        this.U1 = dpbVar;
        float f2 = f + 14.0f;
        this.O1.addView(dpbVar, sye.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        ma6 ma6Var2 = new ma6(context, rtbVar);
        this.V1 = ma6Var2;
        ma6Var2.setTextSize(r12, 15.0f);
        ma6Var2.setGravity(17);
        uub.X(ma6Var2, i3, rtbVar);
        ma6Var2.setVisibility(i2);
        this.O1.addView(ma6Var2, sye.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b3 = t6f.b(context, 14.0f, wtb.y6, false, r13);
        this.W1 = b3;
        b3.setGravity(17);
        this.O1.addView(b3, sye.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        uub.h(wtb.h5, rtbVar, frameLayout2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        a61 a61Var = new a61(rtbVar, context, false);
        this.X1 = a61Var;
        a61Var.f();
        a61Var.setBackground(wtb.b0(ol.M(24.0f), wtb.p1(0.07f, wtb.v0(i3, rtbVar))));
        a61Var.setTextColorKey(i3);
        a61Var.i(of6.M0(2131752562, r13), false, r12);
        a61Var.setOnClickListener(new View.OnClickListener(this) { // from class: hx7
            public final /* synthetic */ jx7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = r12;
                jx7 jx7Var = this.b;
                switch (b22) {
                    case 0:
                        jx7Var.dismiss();
                        break;
                    case 1:
                        if (!jx7Var.c2) {
                            jx7Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!jx7Var.c2 && !jx7Var.g2 && jx7Var.Z1 != null) {
                            if (jx7Var.a2 == null) {
                                jx7Var.V0();
                                break;
                            } else {
                                jx7Var.g2 = true;
                                jx7Var.Y1.setLoading(true);
                                ol.e3(jx7Var.h2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(a61Var, sye.m(1.0f, 0, 48, 0, 6, 0));
        a61 a61Var2 = new a61(rtbVar, context, r12);
        this.Y1 = a61Var2;
        a61Var2.f();
        a61Var2.i(of6.M0(2131751774, r13), false, r12);
        final byte b4 = 2;
        a61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: hx7
            public final /* synthetic */ jx7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b4;
                jx7 jx7Var = this.b;
                switch (b22) {
                    case 0:
                        jx7Var.dismiss();
                        break;
                    case 1:
                        if (!jx7Var.c2) {
                            jx7Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!jx7Var.c2 && !jx7Var.g2 && jx7Var.Z1 != null) {
                            if (jx7Var.a2 == null) {
                                jx7Var.V0();
                                break;
                            } else {
                                jx7Var.g2 = true;
                                jx7Var.Y1.setLoading(true);
                                ol.e3(jx7Var.h2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(a61Var2, sye.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout, sye.d(-1, 48.0f, ds7.D1, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, sye.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.r2 = frameLayout3;
        frameLayout3.setPadding(ol.M(6.0f) + this.s0, 0, ol.M(6.0f) + this.s0, 0);
        this.b.addView(frameLayout3, sye.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        lc9 lc9Var = this.j1;
        lc9Var.setPadding(lc9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), ol.M(72.0f) + this.j1.getPaddingBottom());
    }

    public static boolean T0(Context context, int i, rtb rtbVar, long j, int i2) {
        if (c.D(i).A() >= j) {
            return true;
        }
        String a0 = of6.a0(null, null, i2, c.r(j, false));
        HashMap hashMap = fy7.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
        String M0 = of6.M0(2131742702, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = a0;
        alertDialog$Builder.g(of6.M0(2131742700, null), null);
        alertDialog$Builder.j(of6.M0(2131742548, null), new jf(context, i, rtbVar, (byte) 11));
        alertDialog$Builder.o();
        return false;
    }

    public final void U0() {
        if (this.c2 || this.e2) {
            return;
        }
        if (this.i2 <= 0 || ConnectionsManager.getInstance(this.a).getCurrentTime() < this.i2) {
            W0();
            return;
        }
        dismiss();
        qk6 qk6Var = this.j2;
        if (qk6Var != null) {
            qk6Var.run();
        }
    }

    public final void V0() {
        if (this.c2 || this.Z1 == null) {
            return;
        }
        if (this.i2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.i2) {
            U0();
            return;
        }
        zx7 zx7Var = this.s2;
        a61 a61Var = this.Y1;
        final byte b = 1;
        if (zx7Var != null && !this.t2) {
            this.c2 = true;
            a61Var.setLoading(true);
            final byte b2 = 2;
            this.s2.a(new pic(this) { // from class: gx7
                public final /* synthetic */ jx7 b;

                {
                    this.b = this;
                }

                @Override // pic
                public final void a(Object obj) {
                    byte b3 = b2;
                    jx7 jx7Var = this.b;
                    switch (b3) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                jx7Var.d2 = true;
                                break;
                            } else {
                                jx7Var.c2 = false;
                                jx7Var.Y1.setLoading(false);
                                if (jx7Var.p2 != null && !c.N(str)) {
                                    jx7Var.p2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (jx7Var.d2) {
                                if (!bool.booleanValue()) {
                                    jx7Var.d2 = false;
                                    jx7Var.c2 = false;
                                    jx7Var.Y1.setLoading(false);
                                    if (!jx7Var.Z1.m) {
                                        pic picVar = jx7Var.p2;
                                        if (picVar != null) {
                                            picVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        jx7Var.e2 = true;
                                        jx7Var.dismiss();
                                        pic picVar2 = jx7Var.p2;
                                        if (picVar2 != null) {
                                            picVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!jx7Var.e2) {
                                        jx7Var.e2 = true;
                                        jx7Var.d2 = false;
                                        jx7Var.c2 = false;
                                        jx7Var.dismiss();
                                        Runnable runnable = jx7Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!jx7Var.f2) {
                                        jx7Var.f2 = true;
                                        da5 da5Var = jx7Var.o2;
                                        if (da5Var != null) {
                                            da5Var.run();
                                        }
                                    }
                                }
                            }
                            pic picVar3 = jx7Var.n2;
                            if (picVar3 != null) {
                                picVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            j65 j65Var = (j65) obj;
                            jx7Var.c2 = false;
                            jx7Var.Y1.setLoading(false);
                            if (j65Var != null && !jx7Var.e2 && !jx7Var.I) {
                                jx7Var.Z1 = j65Var;
                                jx7Var.t2 = true;
                                jx7Var.V0();
                                jx7Var.t2 = false;
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        j65 j65Var = this.Z1.f;
        c cVar = this.R1;
        long j = (j65Var == null || !cVar.O()) ? this.Z1.b + this.b2 : this.Z1.f.b;
        final byte b3 = 0;
        if (cVar.A() >= j) {
            this.c2 = true;
            a61Var.setLoading(true);
            cVar.s0(this.Z1, new pic(this) { // from class: gx7
                public final /* synthetic */ jx7 b;

                {
                    this.b = this;
                }

                @Override // pic
                public final void a(Object obj) {
                    byte b32 = b3;
                    jx7 jx7Var = this.b;
                    switch (b32) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                jx7Var.d2 = true;
                                break;
                            } else {
                                jx7Var.c2 = false;
                                jx7Var.Y1.setLoading(false);
                                if (jx7Var.p2 != null && !c.N(str)) {
                                    jx7Var.p2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (jx7Var.d2) {
                                if (!bool.booleanValue()) {
                                    jx7Var.d2 = false;
                                    jx7Var.c2 = false;
                                    jx7Var.Y1.setLoading(false);
                                    if (!jx7Var.Z1.m) {
                                        pic picVar = jx7Var.p2;
                                        if (picVar != null) {
                                            picVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        jx7Var.e2 = true;
                                        jx7Var.dismiss();
                                        pic picVar2 = jx7Var.p2;
                                        if (picVar2 != null) {
                                            picVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!jx7Var.e2) {
                                        jx7Var.e2 = true;
                                        jx7Var.d2 = false;
                                        jx7Var.c2 = false;
                                        jx7Var.dismiss();
                                        Runnable runnable = jx7Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!jx7Var.f2) {
                                        jx7Var.f2 = true;
                                        da5 da5Var = jx7Var.o2;
                                        if (da5Var != null) {
                                            da5Var.run();
                                        }
                                    }
                                }
                            }
                            pic picVar3 = jx7Var.n2;
                            if (picVar3 != null) {
                                picVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            j65 j65Var2 = (j65) obj;
                            jx7Var.c2 = false;
                            jx7Var.Y1.setLoading(false);
                            if (j65Var2 != null && !jx7Var.e2 && !jx7Var.I) {
                                jx7Var.Z1 = j65Var2;
                                jx7Var.t2 = true;
                                jx7Var.V0();
                                jx7Var.t2 = false;
                                break;
                            }
                            break;
                    }
                }
            }, new pic(this) { // from class: gx7
                public final /* synthetic */ jx7 b;

                {
                    this.b = this;
                }

                @Override // pic
                public final void a(Object obj) {
                    byte b32 = b;
                    jx7 jx7Var = this.b;
                    switch (b32) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                jx7Var.d2 = true;
                                break;
                            } else {
                                jx7Var.c2 = false;
                                jx7Var.Y1.setLoading(false);
                                if (jx7Var.p2 != null && !c.N(str)) {
                                    jx7Var.p2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (jx7Var.d2) {
                                if (!bool.booleanValue()) {
                                    jx7Var.d2 = false;
                                    jx7Var.c2 = false;
                                    jx7Var.Y1.setLoading(false);
                                    if (!jx7Var.Z1.m) {
                                        pic picVar = jx7Var.p2;
                                        if (picVar != null) {
                                            picVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        jx7Var.e2 = true;
                                        jx7Var.dismiss();
                                        pic picVar2 = jx7Var.p2;
                                        if (picVar2 != null) {
                                            picVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!jx7Var.e2) {
                                        jx7Var.e2 = true;
                                        jx7Var.d2 = false;
                                        jx7Var.c2 = false;
                                        jx7Var.dismiss();
                                        Runnable runnable = jx7Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!jx7Var.f2) {
                                        jx7Var.f2 = true;
                                        da5 da5Var = jx7Var.o2;
                                        if (da5Var != null) {
                                            da5Var.run();
                                        }
                                    }
                                }
                            }
                            pic picVar3 = jx7Var.n2;
                            if (picVar3 != null) {
                                picVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            j65 j65Var2 = (j65) obj;
                            jx7Var.c2 = false;
                            jx7Var.Y1.setLoading(false);
                            if (j65Var2 != null && !jx7Var.e2 && !jx7Var.I) {
                                jx7Var.Z1 = j65Var2;
                                jx7Var.t2 = true;
                                jx7Var.V0();
                                jx7Var.t2 = false;
                                break;
                            }
                            break;
                    }
                }
            }, new fx7(this, (byte) 1));
            return;
        }
        Context context = getContext();
        int i = this.a;
        rtb rtbVar = this.H0;
        String a0 = of6.a0(null, null, this.l2, c.r(j, false));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
        String M0 = of6.M0(2131742702, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = a0;
        alertDialog$Builder.g(of6.M0(2131742700, null), null);
        alertDialog$Builder.j(of6.M0(2131742548, null), new jf(context, i, rtbVar, (byte) 11));
        alertDialog$Builder.o();
    }

    public final void W0() {
        fx7 fx7Var = this.k2;
        ol.r(fx7Var);
        int i = this.i2;
        if (i <= 0) {
            return;
        }
        ol.e3(fx7Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void X0(Runnable runnable, pic picVar, pic picVar2) {
        this.m2 = runnable;
        this.n2 = picVar;
        this.p2 = picVar2;
    }

    public final void Y0(String str) {
        this.Y1.i(str, false, true);
    }

    public final void Z0(j65 j65Var) {
        this.Z1 = j65Var;
        Runnable runnable = this.a2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = ol.M(140.0f);
        TextView textView = this.W1;
        spannableStringBuilder.setSpan(new xe6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.b2 = 0L;
        this.a2 = this.R1.k(j65Var, new yw4((Object) this, (byte) 23));
    }

    public final void a1(CharSequence charSequence) {
        ma6 ma6Var = this.V1;
        ma6Var.setText(charSequence);
        ma6Var.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public final void b1(CharSequence charSequence, String str) {
        this.S1.setText(str);
        setTitle(str);
        ma6 ma6Var = this.T1;
        ma6Var.setText(charSequence);
        ma6Var.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        if (this.d2 && !this.e2) {
            this.e2 = true;
            this.d2 = false;
            Runnable runnable = this.m2;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.g2 = false;
        ol.r(this.h2);
        ol.r(this.k2);
        Runnable runnable2 = this.a2;
        if (runnable2 != null) {
            runnable2.run();
            this.a2 = null;
        }
        super.dismiss();
    }

    @Override // ky0, xg0
    public final b41 j() {
        return new b41(this.r2, this.H0);
    }
}
