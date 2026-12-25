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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class a88 extends k01 {
    public static final /* synthetic */ int y2 = 0;
    public final c U1;
    public final TextView V1;
    public final tj6 W1;
    public final l2c X1;
    public final tj6 Y1;
    public final TextView Z1;
    public final d81 a2;
    public final d81 b2;
    public se5 c2;
    public Runnable d2;
    public long e2;
    public boolean f2;
    public boolean g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final w78 k2;
    public int l2;
    public sy6 m2;
    public final w78 n2;
    public int o2;
    public vcc p2;
    public Runnable q2;
    public cxc r2;
    public Runnable s2;
    public cxc t2;
    public final ImageView u2;
    public final FrameLayout v2;
    public cxc w2;
    public boolean x2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.String, z6c] */
    /* JADX WARN: Type inference failed for: r13v3 */
    public a88(Context context, int i, TL_stars.StarGift starGift, z6c z6cVar) {
        super(context, z6cVar);
        int i2;
        final ?? r12;
        ?? r13;
        Object obj;
        boolean z;
        final byte b = 0;
        this.k2 = new w78(this, (byte) 0);
        this.n2 = new w78(this, (byte) 2);
        this.o2 = 2131749476;
        this.a = i;
        this.U1 = c.F(i);
        E();
        this.R1.setLayoutParams(new ho9(-1, -2));
        this.t1 = 0.1f;
        float f = this.v0 / cn.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1.addView(frameLayout, eff.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.u2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_close);
        f8c.s(imageView, d7c.g6, z6cVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(d7c.d0(d7c.u0(d7c.c6, z6cVar), 1, -1));
        imageView.setContentDescription(uo6.M0(2131751964, null));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: y78
            public final /* synthetic */ a88 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                a88 a88Var = this.b;
                switch (b2) {
                    case 0:
                        a88Var.dismiss();
                        break;
                    case 1:
                        if (!a88Var.f2) {
                            a88Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!a88Var.f2 && !a88Var.j2 && a88Var.c2 != null) {
                            if (a88Var.d2 == null) {
                                a88Var.W0();
                                break;
                            } else {
                                a88Var.j2 = true;
                                a88Var.b2.setLoading(true);
                                cn.h3(a88Var.k2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, eff.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            z78 z78Var = new z78(i, z6cVar, context);
            if (zfb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            z78Var.h(starGift, false, false, false, z, false);
            z78Var.setImageSize(cn.M(90.0f));
            z78Var.N.setVisibility(8);
            frameLayout.addView(z78Var, eff.d(v28.E1, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i3 = d7c.A6;
        TextView b2 = eof.b(context, 20.0f, i3, r12, r13);
        this.V1 = b2;
        b2.setGravity(17);
        this.R1.addView(b2, eff.t(-1, -2, 17, 32, starGift == null ? 20 : 0, 32, 0));
        tj6 tj6Var = new tj6(context, z6cVar);
        this.W1 = tj6Var;
        tj6Var.setTextSize(r12, 15.0f);
        tj6Var.setGravity(17);
        f8c.X(tj6Var, i3, z6cVar);
        f8c.G(tj6Var, d7c.D6, z6cVar);
        this.R1.addView(tj6Var, eff.t(-1, -2, 17, 32, 8, 32, 0));
        l2c l2cVar = new l2c(context, z6cVar);
        this.X1 = l2cVar;
        l2cVar.n = 0.4f;
        l2cVar.requestLayout();
        float f2 = f + 14.0f;
        this.R1.addView(l2cVar, eff.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        tj6 tj6Var2 = new tj6(context, z6cVar);
        this.Y1 = tj6Var2;
        tj6Var2.setTextSize(r12, 15.0f);
        tj6Var2.setGravity(17);
        f8c.X(tj6Var2, i3, z6cVar);
        tj6Var2.setVisibility(i2);
        this.R1.addView(tj6Var2, eff.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b3 = eof.b(context, 14.0f, d7c.s6, false, r13);
        this.Z1 = b3;
        b3.setGravity(17);
        this.R1.addView(b3, eff.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        f8c.h(d7c.b5, z6cVar, frameLayout2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        d81 d81Var = new d81(z6cVar, context, false);
        this.a2 = d81Var;
        d81Var.f();
        d81Var.setBackground(d7c.Z(cn.M(24.0f), d7c.q1(0.07f, d7c.u0(i3, z6cVar))));
        d81Var.setTextColorKey(i3);
        d81Var.i(uo6.M0(2131752532, r13), false, r12);
        d81Var.setOnClickListener(new View.OnClickListener(this) { // from class: y78
            public final /* synthetic */ a88 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = r12;
                a88 a88Var = this.b;
                switch (b22) {
                    case 0:
                        a88Var.dismiss();
                        break;
                    case 1:
                        if (!a88Var.f2) {
                            a88Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!a88Var.f2 && !a88Var.j2 && a88Var.c2 != null) {
                            if (a88Var.d2 == null) {
                                a88Var.W0();
                                break;
                            } else {
                                a88Var.j2 = true;
                                a88Var.b2.setLoading(true);
                                cn.h3(a88Var.k2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(d81Var, eff.m(1.0f, 0, 48, 0, 6, 0));
        d81 d81Var2 = new d81(z6cVar, context, r12);
        this.b2 = d81Var2;
        d81Var2.f();
        d81Var2.i(uo6.M0(2131751740, r13), false, r12);
        final byte b4 = 2;
        d81Var2.setOnClickListener(new View.OnClickListener(this) { // from class: y78
            public final /* synthetic */ a88 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b4;
                a88 a88Var = this.b;
                switch (b22) {
                    case 0:
                        a88Var.dismiss();
                        break;
                    case 1:
                        if (!a88Var.f2) {
                            a88Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!a88Var.f2 && !a88Var.j2 && a88Var.c2 != null) {
                            if (a88Var.d2 == null) {
                                a88Var.W0();
                                break;
                            } else {
                                a88Var.j2 = true;
                                a88Var.b2.setLoading(true);
                                cn.h3(a88Var.k2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(d81Var2, eff.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout, eff.d(-1, 48.0f, v28.D1, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, eff.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.v2 = frameLayout3;
        frameLayout3.setPadding(cn.M(6.0f) + this.v0, 0, cn.M(6.0f) + this.v0, 0);
        this.b.addView(frameLayout3, eff.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        un9 un9Var = this.m1;
        un9Var.setPadding(un9Var.getPaddingLeft(), this.m1.getPaddingTop(), this.m1.getPaddingRight(), cn.M(72.0f) + this.m1.getPaddingBottom());
    }

    public static boolean U0(Context context, int i, z6c z6cVar, long j, int i2) {
        if (c.F(i).C() >= j) {
            return true;
        }
        String a0 = uo6.a0(null, null, i2, c.t(j, false));
        HashMap hashMap = b98.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        String M0 = uo6.M0(2131742508, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = a0;
        alertDialog$Builder.g(uo6.M0(2131742506, null), null);
        alertDialog$Builder.j(uo6.M0(2131742350, null), new xg((Object) context, i, (Object) z6cVar, (byte) 11));
        alertDialog$Builder.o();
        return false;
    }

    public final void V0() {
        if (this.f2 || this.h2) {
            return;
        }
        if (this.l2 <= 0 || ConnectionsManager.getInstance(this.a).getCurrentTime() < this.l2) {
            X0();
            return;
        }
        dismiss();
        sy6 sy6Var = this.m2;
        if (sy6Var != null) {
            sy6Var.run();
        }
    }

    public final void W0() {
        if (this.f2 || this.c2 == null) {
            return;
        }
        if (this.l2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.l2) {
            V0();
            return;
        }
        cxc cxcVar = this.w2;
        d81 d81Var = this.b2;
        final byte b = 1;
        if (cxcVar != null && !this.x2) {
            this.f2 = true;
            d81Var.setLoading(true);
            final byte b2 = 2;
            this.w2.a(new cxc(this) { // from class: x78
                public final /* synthetic */ a88 b;

                {
                    this.b = this;
                }

                @Override // cxc
                public final void a(Object obj) {
                    byte b3 = b2;
                    a88 a88Var = this.b;
                    switch (b3) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                a88Var.g2 = true;
                                vcc vccVar = a88Var.p2;
                                if (vccVar != null) {
                                    vccVar.run();
                                    break;
                                }
                            } else {
                                a88Var.f2 = false;
                                a88Var.b2.setLoading(false);
                                if (a88Var.t2 != null && !c.P(str)) {
                                    a88Var.t2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (a88Var.g2) {
                                if (!bool.booleanValue()) {
                                    a88Var.g2 = false;
                                    a88Var.f2 = false;
                                    a88Var.b2.setLoading(false);
                                    if (!a88Var.c2.m) {
                                        cxc cxcVar2 = a88Var.t2;
                                        if (cxcVar2 != null) {
                                            cxcVar2.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        a88Var.h2 = true;
                                        a88Var.dismiss();
                                        cxc cxcVar3 = a88Var.t2;
                                        if (cxcVar3 != null) {
                                            cxcVar3.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!a88Var.h2) {
                                        a88Var.h2 = true;
                                        a88Var.g2 = false;
                                        a88Var.f2 = false;
                                        a88Var.dismiss();
                                        Runnable runnable = a88Var.q2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!a88Var.i2) {
                                        a88Var.i2 = true;
                                        Runnable runnable2 = a88Var.s2;
                                        if (runnable2 != null) {
                                            runnable2.run();
                                        }
                                    }
                                }
                            }
                            cxc cxcVar4 = a88Var.r2;
                            if (cxcVar4 != null) {
                                cxcVar4.a(bool);
                                break;
                            }
                            break;
                        default:
                            se5 se5Var = (se5) obj;
                            a88Var.f2 = false;
                            a88Var.b2.setLoading(false);
                            if (se5Var != null && !a88Var.h2 && !a88Var.L) {
                                a88Var.c2 = se5Var;
                                a88Var.x2 = true;
                                a88Var.W0();
                                a88Var.x2 = false;
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        se5 se5Var = this.c2.f;
        c cVar = this.U1;
        long j = (se5Var == null || !cVar.Q()) ? this.c2.b + this.e2 : this.c2.f.b;
        final byte b3 = 0;
        if (cVar.C() >= j) {
            this.f2 = true;
            d81Var.setLoading(true);
            cVar.w0(this.c2, new cxc(this) { // from class: x78
                public final /* synthetic */ a88 b;

                {
                    this.b = this;
                }

                @Override // cxc
                public final void a(Object obj) {
                    byte b32 = b3;
                    a88 a88Var = this.b;
                    switch (b32) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                a88Var.g2 = true;
                                vcc vccVar = a88Var.p2;
                                if (vccVar != null) {
                                    vccVar.run();
                                    break;
                                }
                            } else {
                                a88Var.f2 = false;
                                a88Var.b2.setLoading(false);
                                if (a88Var.t2 != null && !c.P(str)) {
                                    a88Var.t2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (a88Var.g2) {
                                if (!bool.booleanValue()) {
                                    a88Var.g2 = false;
                                    a88Var.f2 = false;
                                    a88Var.b2.setLoading(false);
                                    if (!a88Var.c2.m) {
                                        cxc cxcVar2 = a88Var.t2;
                                        if (cxcVar2 != null) {
                                            cxcVar2.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        a88Var.h2 = true;
                                        a88Var.dismiss();
                                        cxc cxcVar3 = a88Var.t2;
                                        if (cxcVar3 != null) {
                                            cxcVar3.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!a88Var.h2) {
                                        a88Var.h2 = true;
                                        a88Var.g2 = false;
                                        a88Var.f2 = false;
                                        a88Var.dismiss();
                                        Runnable runnable = a88Var.q2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!a88Var.i2) {
                                        a88Var.i2 = true;
                                        Runnable runnable2 = a88Var.s2;
                                        if (runnable2 != null) {
                                            runnable2.run();
                                        }
                                    }
                                }
                            }
                            cxc cxcVar4 = a88Var.r2;
                            if (cxcVar4 != null) {
                                cxcVar4.a(bool);
                                break;
                            }
                            break;
                        default:
                            se5 se5Var2 = (se5) obj;
                            a88Var.f2 = false;
                            a88Var.b2.setLoading(false);
                            if (se5Var2 != null && !a88Var.h2 && !a88Var.L) {
                                a88Var.c2 = se5Var2;
                                a88Var.x2 = true;
                                a88Var.W0();
                                a88Var.x2 = false;
                                break;
                            }
                            break;
                    }
                }
            }, new cxc(this) { // from class: x78
                public final /* synthetic */ a88 b;

                {
                    this.b = this;
                }

                @Override // cxc
                public final void a(Object obj) {
                    byte b32 = b;
                    a88 a88Var = this.b;
                    switch (b32) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                a88Var.g2 = true;
                                vcc vccVar = a88Var.p2;
                                if (vccVar != null) {
                                    vccVar.run();
                                    break;
                                }
                            } else {
                                a88Var.f2 = false;
                                a88Var.b2.setLoading(false);
                                if (a88Var.t2 != null && !c.P(str)) {
                                    a88Var.t2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (a88Var.g2) {
                                if (!bool.booleanValue()) {
                                    a88Var.g2 = false;
                                    a88Var.f2 = false;
                                    a88Var.b2.setLoading(false);
                                    if (!a88Var.c2.m) {
                                        cxc cxcVar2 = a88Var.t2;
                                        if (cxcVar2 != null) {
                                            cxcVar2.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        a88Var.h2 = true;
                                        a88Var.dismiss();
                                        cxc cxcVar3 = a88Var.t2;
                                        if (cxcVar3 != null) {
                                            cxcVar3.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!a88Var.h2) {
                                        a88Var.h2 = true;
                                        a88Var.g2 = false;
                                        a88Var.f2 = false;
                                        a88Var.dismiss();
                                        Runnable runnable = a88Var.q2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!a88Var.i2) {
                                        a88Var.i2 = true;
                                        Runnable runnable2 = a88Var.s2;
                                        if (runnable2 != null) {
                                            runnable2.run();
                                        }
                                    }
                                }
                            }
                            cxc cxcVar4 = a88Var.r2;
                            if (cxcVar4 != null) {
                                cxcVar4.a(bool);
                                break;
                            }
                            break;
                        default:
                            se5 se5Var2 = (se5) obj;
                            a88Var.f2 = false;
                            a88Var.b2.setLoading(false);
                            if (se5Var2 != null && !a88Var.h2 && !a88Var.L) {
                                a88Var.c2 = se5Var2;
                                a88Var.x2 = true;
                                a88Var.W0();
                                a88Var.x2 = false;
                                break;
                            }
                            break;
                    }
                }
            }, new w78(this, (byte) 1));
            return;
        }
        Context context = getContext();
        int i = this.a;
        z6c z6cVar = this.K0;
        String a0 = uo6.a0(null, null, this.o2, c.t(j, false));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        String M0 = uo6.M0(2131742508, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = a0;
        alertDialog$Builder.g(uo6.M0(2131742506, null), null);
        alertDialog$Builder.j(uo6.M0(2131742350, null), new xg((Object) context, i, (Object) z6cVar, (byte) 11));
        alertDialog$Builder.o();
    }

    public final void X0() {
        w78 w78Var = this.n2;
        cn.r(w78Var);
        int i = this.l2;
        if (i <= 0) {
            return;
        }
        cn.h3(w78Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void Y0(Runnable runnable, cxc cxcVar, cxc cxcVar2) {
        this.q2 = runnable;
        this.r2 = cxcVar;
        this.t2 = cxcVar2;
    }

    public final void Z0(String str) {
        this.b2.i(str, false, true);
    }

    public final void a1(se5 se5Var) {
        this.c2 = se5Var;
        Runnable runnable = this.d2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = cn.M(140.0f);
        TextView textView = this.Z1;
        spannableStringBuilder.setSpan(new do6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.e2 = 0L;
        this.d2 = this.U1.m(se5Var, new m35((Object) this, (byte) 24));
    }

    public final void b1(CharSequence charSequence) {
        tj6 tj6Var = this.Y1;
        tj6Var.setText(charSequence);
        tj6Var.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public final void c1(CharSequence charSequence, String str) {
        this.V1.setText(str);
        setTitle(str);
        tj6 tj6Var = this.W1;
        tj6Var.setText(charSequence);
        tj6Var.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    @Override // h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        if (this.g2 && !this.h2) {
            this.h2 = true;
            this.g2 = false;
            Runnable runnable = this.q2;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.j2 = false;
        cn.r(this.k2);
        cn.r(this.n2);
        Runnable runnable2 = this.d2;
        if (runnable2 != null) {
            runnable2.run();
            this.d2 = null;
        }
        super.dismiss();
    }

    @Override // h01, vi0
    public final b61 j() {
        return new b61(this.v2, this.K0);
    }
}
