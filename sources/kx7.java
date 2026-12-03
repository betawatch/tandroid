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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class kx7 extends oy0 {
    public static final /* synthetic */ int u2 = 0;
    public final c R1;
    public final TextView S1;
    public final oa6 T1;
    public final epb U1;
    public final oa6 V1;
    public final TextView W1;
    public final b61 X1;
    public final b61 Y1;
    public l65 Z1;
    public Runnable a2;
    public long b2;
    public boolean c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;
    public boolean g2;
    public final gx7 h2;
    public int i2;
    public sk6 j2;
    public final gx7 k2;
    public int l2;
    public Runnable m2;
    public qic n2;
    public fa5 o2;
    public qic p2;
    public final ImageView q2;
    public final FrameLayout r2;
    public ay7 s2;
    public boolean t2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.String, stb] */
    /* JADX WARN: Type inference failed for: r13v3 */
    public kx7(Context context, int i, TL_stars.StarGift starGift, stb stbVar) {
        super(context, stbVar);
        int i2;
        final ?? r12;
        ?? r13;
        Object obj;
        boolean z;
        final byte b = 0;
        this.h2 = new gx7(this, (byte) 0);
        this.k2 = new gx7(this, (byte) 2);
        this.l2 = 2131749568;
        this.a = i;
        this.R1 = c.D(i);
        F();
        this.O1.setLayoutParams(new bd9(-1, -2));
        this.q1 = 0.1f;
        float f = this.s0 / pl.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1.addView(frameLayout, sye.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.q2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_close);
        uub.s(imageView, wtb.m6, stbVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(wtb.f0(wtb.v0(wtb.i6, stbVar), 1, -1));
        imageView.setContentDescription(qf6.M0(2131751998, null));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: ix7
            public final /* synthetic */ kx7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                kx7 kx7Var = this.b;
                switch (b2) {
                    case 0:
                        kx7Var.dismiss();
                        break;
                    case 1:
                        if (!kx7Var.c2) {
                            kx7Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!kx7Var.c2 && !kx7Var.g2 && kx7Var.Z1 != null) {
                            if (kx7Var.a2 == null) {
                                kx7Var.V0();
                                break;
                            } else {
                                kx7Var.g2 = true;
                                kx7Var.Y1.setLoading(true);
                                pl.f3(kx7Var.h2, 5000L);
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
            jx7 jx7Var = new jx7(i, stbVar, context);
            if (c3b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            jx7Var.h(starGift, false, false, false, z, false);
            jx7Var.setImageSize(pl.M(90.0f));
            jx7Var.K.setVisibility(8);
            frameLayout.addView(jx7Var, sye.d(es7.E1, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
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
        oa6 oa6Var = new oa6(context, stbVar);
        this.T1 = oa6Var;
        oa6Var.setTextSize(r12, 15.0f);
        oa6Var.setGravity(17);
        uub.X(oa6Var, i3, stbVar);
        uub.G(oa6Var, wtb.J6, stbVar);
        this.O1.addView(oa6Var, sye.t(-1, -2, 17, 32, 8, 32, 0));
        epb epbVar = new epb(context, stbVar);
        this.U1 = epbVar;
        float f2 = f + 14.0f;
        this.O1.addView(epbVar, sye.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        oa6 oa6Var2 = new oa6(context, stbVar);
        this.V1 = oa6Var2;
        oa6Var2.setTextSize(r12, 15.0f);
        oa6Var2.setGravity(17);
        uub.X(oa6Var2, i3, stbVar);
        oa6Var2.setVisibility(i2);
        this.O1.addView(oa6Var2, sye.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b3 = t6f.b(context, 14.0f, wtb.y6, false, r13);
        this.W1 = b3;
        b3.setGravity(17);
        this.O1.addView(b3, sye.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        uub.h(wtb.h5, stbVar, frameLayout2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        b61 b61Var = new b61(stbVar, context, false);
        this.X1 = b61Var;
        b61Var.f();
        b61Var.setBackground(wtb.b0(pl.M(24.0f), wtb.p1(0.07f, wtb.v0(i3, stbVar))));
        b61Var.setTextColorKey(i3);
        b61Var.i(qf6.M0(2131752562, r13), false, r12);
        b61Var.setOnClickListener(new View.OnClickListener(this) { // from class: ix7
            public final /* synthetic */ kx7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = r12;
                kx7 kx7Var = this.b;
                switch (b22) {
                    case 0:
                        kx7Var.dismiss();
                        break;
                    case 1:
                        if (!kx7Var.c2) {
                            kx7Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!kx7Var.c2 && !kx7Var.g2 && kx7Var.Z1 != null) {
                            if (kx7Var.a2 == null) {
                                kx7Var.V0();
                                break;
                            } else {
                                kx7Var.g2 = true;
                                kx7Var.Y1.setLoading(true);
                                pl.f3(kx7Var.h2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(b61Var, sye.m(1.0f, 0, 48, 0, 6, 0));
        b61 b61Var2 = new b61(stbVar, context, r12);
        this.Y1 = b61Var2;
        b61Var2.f();
        b61Var2.i(qf6.M0(2131751774, r13), false, r12);
        final byte b4 = 2;
        b61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ix7
            public final /* synthetic */ kx7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b4;
                kx7 kx7Var = this.b;
                switch (b22) {
                    case 0:
                        kx7Var.dismiss();
                        break;
                    case 1:
                        if (!kx7Var.c2) {
                            kx7Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!kx7Var.c2 && !kx7Var.g2 && kx7Var.Z1 != null) {
                            if (kx7Var.a2 == null) {
                                kx7Var.V0();
                                break;
                            } else {
                                kx7Var.g2 = true;
                                kx7Var.Y1.setLoading(true);
                                pl.f3(kx7Var.h2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(b61Var2, sye.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout, sye.d(-1, 48.0f, es7.D1, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, sye.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.r2 = frameLayout3;
        frameLayout3.setPadding(pl.M(6.0f) + this.s0, 0, pl.M(6.0f) + this.s0, 0);
        this.b.addView(frameLayout3, sye.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        mc9 mc9Var = this.j1;
        mc9Var.setPadding(mc9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), pl.M(72.0f) + this.j1.getPaddingBottom());
    }

    public static boolean T0(Context context, int i, stb stbVar, long j, int i2) {
        if (c.D(i).A() >= j) {
            return true;
        }
        String a0 = qf6.a0(null, null, i2, c.r(j, false));
        HashMap hashMap = gy7.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        String M0 = qf6.M0(2131742699, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = a0;
        alertDialog$Builder.g(qf6.M0(2131742697, null), null);
        alertDialog$Builder.j(qf6.M0(2131742545, null), new kf(context, i, stbVar, (byte) 11));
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
        sk6 sk6Var = this.j2;
        if (sk6Var != null) {
            sk6Var.run();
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
        ay7 ay7Var = this.s2;
        b61 b61Var = this.Y1;
        final byte b = 1;
        if (ay7Var != null && !this.t2) {
            this.c2 = true;
            b61Var.setLoading(true);
            final byte b2 = 2;
            this.s2.a(new qic(this) { // from class: hx7
                public final /* synthetic */ kx7 b;

                {
                    this.b = this;
                }

                @Override // qic
                public final void a(Object obj) {
                    byte b3 = b2;
                    kx7 kx7Var = this.b;
                    switch (b3) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                kx7Var.d2 = true;
                                break;
                            } else {
                                kx7Var.c2 = false;
                                kx7Var.Y1.setLoading(false);
                                if (kx7Var.p2 != null && !c.N(str)) {
                                    kx7Var.p2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (kx7Var.d2) {
                                if (!bool.booleanValue()) {
                                    kx7Var.d2 = false;
                                    kx7Var.c2 = false;
                                    kx7Var.Y1.setLoading(false);
                                    if (!kx7Var.Z1.m) {
                                        qic qicVar = kx7Var.p2;
                                        if (qicVar != null) {
                                            qicVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        kx7Var.e2 = true;
                                        kx7Var.dismiss();
                                        qic qicVar2 = kx7Var.p2;
                                        if (qicVar2 != null) {
                                            qicVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!kx7Var.e2) {
                                        kx7Var.e2 = true;
                                        kx7Var.d2 = false;
                                        kx7Var.c2 = false;
                                        kx7Var.dismiss();
                                        Runnable runnable = kx7Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!kx7Var.f2) {
                                        kx7Var.f2 = true;
                                        fa5 fa5Var = kx7Var.o2;
                                        if (fa5Var != null) {
                                            fa5Var.run();
                                        }
                                    }
                                }
                            }
                            qic qicVar3 = kx7Var.n2;
                            if (qicVar3 != null) {
                                qicVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            l65 l65Var = (l65) obj;
                            kx7Var.c2 = false;
                            kx7Var.Y1.setLoading(false);
                            if (l65Var != null && !kx7Var.e2 && !kx7Var.I) {
                                kx7Var.Z1 = l65Var;
                                kx7Var.t2 = true;
                                kx7Var.V0();
                                kx7Var.t2 = false;
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        l65 l65Var = this.Z1.f;
        c cVar = this.R1;
        long j = (l65Var == null || !cVar.O()) ? this.Z1.b + this.b2 : this.Z1.f.b;
        final byte b3 = 0;
        if (cVar.A() >= j) {
            this.c2 = true;
            b61Var.setLoading(true);
            cVar.s0(this.Z1, new qic(this) { // from class: hx7
                public final /* synthetic */ kx7 b;

                {
                    this.b = this;
                }

                @Override // qic
                public final void a(Object obj) {
                    byte b32 = b3;
                    kx7 kx7Var = this.b;
                    switch (b32) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                kx7Var.d2 = true;
                                break;
                            } else {
                                kx7Var.c2 = false;
                                kx7Var.Y1.setLoading(false);
                                if (kx7Var.p2 != null && !c.N(str)) {
                                    kx7Var.p2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (kx7Var.d2) {
                                if (!bool.booleanValue()) {
                                    kx7Var.d2 = false;
                                    kx7Var.c2 = false;
                                    kx7Var.Y1.setLoading(false);
                                    if (!kx7Var.Z1.m) {
                                        qic qicVar = kx7Var.p2;
                                        if (qicVar != null) {
                                            qicVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        kx7Var.e2 = true;
                                        kx7Var.dismiss();
                                        qic qicVar2 = kx7Var.p2;
                                        if (qicVar2 != null) {
                                            qicVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!kx7Var.e2) {
                                        kx7Var.e2 = true;
                                        kx7Var.d2 = false;
                                        kx7Var.c2 = false;
                                        kx7Var.dismiss();
                                        Runnable runnable = kx7Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!kx7Var.f2) {
                                        kx7Var.f2 = true;
                                        fa5 fa5Var = kx7Var.o2;
                                        if (fa5Var != null) {
                                            fa5Var.run();
                                        }
                                    }
                                }
                            }
                            qic qicVar3 = kx7Var.n2;
                            if (qicVar3 != null) {
                                qicVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            l65 l65Var2 = (l65) obj;
                            kx7Var.c2 = false;
                            kx7Var.Y1.setLoading(false);
                            if (l65Var2 != null && !kx7Var.e2 && !kx7Var.I) {
                                kx7Var.Z1 = l65Var2;
                                kx7Var.t2 = true;
                                kx7Var.V0();
                                kx7Var.t2 = false;
                                break;
                            }
                            break;
                    }
                }
            }, new qic(this) { // from class: hx7
                public final /* synthetic */ kx7 b;

                {
                    this.b = this;
                }

                @Override // qic
                public final void a(Object obj) {
                    byte b32 = b;
                    kx7 kx7Var = this.b;
                    switch (b32) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                kx7Var.d2 = true;
                                break;
                            } else {
                                kx7Var.c2 = false;
                                kx7Var.Y1.setLoading(false);
                                if (kx7Var.p2 != null && !c.N(str)) {
                                    kx7Var.p2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (kx7Var.d2) {
                                if (!bool.booleanValue()) {
                                    kx7Var.d2 = false;
                                    kx7Var.c2 = false;
                                    kx7Var.Y1.setLoading(false);
                                    if (!kx7Var.Z1.m) {
                                        qic qicVar = kx7Var.p2;
                                        if (qicVar != null) {
                                            qicVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        kx7Var.e2 = true;
                                        kx7Var.dismiss();
                                        qic qicVar2 = kx7Var.p2;
                                        if (qicVar2 != null) {
                                            qicVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!kx7Var.e2) {
                                        kx7Var.e2 = true;
                                        kx7Var.d2 = false;
                                        kx7Var.c2 = false;
                                        kx7Var.dismiss();
                                        Runnable runnable = kx7Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!kx7Var.f2) {
                                        kx7Var.f2 = true;
                                        fa5 fa5Var = kx7Var.o2;
                                        if (fa5Var != null) {
                                            fa5Var.run();
                                        }
                                    }
                                }
                            }
                            qic qicVar3 = kx7Var.n2;
                            if (qicVar3 != null) {
                                qicVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            l65 l65Var2 = (l65) obj;
                            kx7Var.c2 = false;
                            kx7Var.Y1.setLoading(false);
                            if (l65Var2 != null && !kx7Var.e2 && !kx7Var.I) {
                                kx7Var.Z1 = l65Var2;
                                kx7Var.t2 = true;
                                kx7Var.V0();
                                kx7Var.t2 = false;
                                break;
                            }
                            break;
                    }
                }
            }, new gx7(this, (byte) 1));
            return;
        }
        Context context = getContext();
        int i = this.a;
        stb stbVar = this.H0;
        String a0 = qf6.a0(null, null, this.l2, c.r(j, false));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        String M0 = qf6.M0(2131742699, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = a0;
        alertDialog$Builder.g(qf6.M0(2131742697, null), null);
        alertDialog$Builder.j(qf6.M0(2131742545, null), new kf(context, i, stbVar, (byte) 11));
        alertDialog$Builder.o();
    }

    public final void W0() {
        gx7 gx7Var = this.k2;
        pl.r(gx7Var);
        int i = this.i2;
        if (i <= 0) {
            return;
        }
        pl.f3(gx7Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void X0(Runnable runnable, qic qicVar, qic qicVar2) {
        this.m2 = runnable;
        this.n2 = qicVar;
        this.p2 = qicVar2;
    }

    public final void Y0(String str) {
        this.Y1.i(str, false, true);
    }

    public final void Z0(l65 l65Var) {
        this.Z1 = l65Var;
        Runnable runnable = this.a2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = pl.M(140.0f);
        TextView textView = this.W1;
        spannableStringBuilder.setSpan(new ze6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.b2 = 0L;
        this.a2 = this.R1.k(l65Var, new ax4((Object) this, (byte) 23));
    }

    public final void a1(CharSequence charSequence) {
        oa6 oa6Var = this.V1;
        oa6Var.setText(charSequence);
        oa6Var.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public final void b1(CharSequence charSequence, String str) {
        this.S1.setText(str);
        setTitle(str);
        oa6 oa6Var = this.T1;
        oa6Var.setText(charSequence);
        oa6Var.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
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
        pl.r(this.h2);
        pl.r(this.k2);
        Runnable runnable2 = this.a2;
        if (runnable2 != null) {
            runnable2.run();
            this.a2 = null;
        }
        super.dismiss();
    }

    @Override // ly0, yg0
    public final c41 j() {
        return new c41(this.r2, this.H0);
    }
}
