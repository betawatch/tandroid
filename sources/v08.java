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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class v08 extends yy0 {
    public static final /* synthetic */ int u2 = 0;
    public final c R1;
    public final TextView S1;
    public final gd6 T1;
    public final mtb U1;
    public final gd6 V1;
    public final TextView W1;
    public final o61 X1;
    public final o61 Y1;
    public x85 Z1;
    public Runnable a2;
    public long b2;
    public boolean c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;
    public boolean g2;
    public final r08 h2;
    public int i2;
    public ln6 j2;
    public final r08 k2;
    public int l2;
    public Runnable m2;
    public zmc n2;
    public wc5 o2;
    public zmc p2;
    public final ImageView q2;
    public final FrameLayout r2;
    public q18 s2;
    public boolean t2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [ayb, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v3 */
    public v08(Context context, int i, TL_stars.StarGift starGift, ayb aybVar) {
        super(context, aybVar);
        int i2;
        final ?? r12;
        ?? r13;
        Object obj;
        boolean z;
        final byte b = 0;
        this.h2 = new r08(this, (byte) 0);
        this.k2 = new r08(this, (byte) 2);
        this.l2 = 2131749543;
        this.a = i;
        this.R1 = c.D(i);
        G();
        this.O1.setLayoutParams(new rg9(-1, -2));
        this.q1 = 0.1f;
        float f = this.s0 / bm.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1.addView(frameLayout, j3f.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.q2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_close);
        gzb.s(imageView, eyb.g6, aybVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(eyb.c0(eyb.u0(eyb.c6, aybVar), 1, -1));
        imageView.setContentDescription(ii6.M0(2131752000, null));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: t08
            public final /* synthetic */ v08 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                v08 v08Var = this.b;
                switch (b2) {
                    case 0:
                        v08Var.dismiss();
                        break;
                    case 1:
                        if (!v08Var.c2) {
                            v08Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!v08Var.c2 && !v08Var.g2 && v08Var.Z1 != null) {
                            if (v08Var.a2 == null) {
                                v08Var.V0();
                                break;
                            } else {
                                v08Var.g2 = true;
                                v08Var.Y1.setLoading(true);
                                bm.g3(v08Var.h2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, j3f.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            u08 u08Var = new u08(i, aybVar, context);
            if (e7b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            u08Var.h(starGift, false, false, false, z, false);
            u08Var.setImageSize(bm.M(90.0f));
            u08Var.K.setVisibility(8);
            frameLayout.addView(u08Var, j3f.d(sv7.E1, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i3 = eyb.A6;
        TextView b2 = mbf.b(context, 20.0f, i3, r12, r13);
        this.S1 = b2;
        b2.setGravity(17);
        this.O1.addView(b2, j3f.t(-1, -2, 17, 32, starGift == null ? 20 : 0, 32, 0));
        gd6 gd6Var = new gd6(context, aybVar);
        this.T1 = gd6Var;
        gd6Var.setTextSize(r12, 15.0f);
        gd6Var.setGravity(17);
        gzb.X(gd6Var, i3, aybVar);
        gzb.G(gd6Var, eyb.D6, aybVar);
        this.O1.addView(gd6Var, j3f.t(-1, -2, 17, 32, 8, 32, 0));
        mtb mtbVar = new mtb(context, aybVar);
        this.U1 = mtbVar;
        float f2 = f + 14.0f;
        this.O1.addView(mtbVar, j3f.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        gd6 gd6Var2 = new gd6(context, aybVar);
        this.V1 = gd6Var2;
        gd6Var2.setTextSize(r12, 15.0f);
        gd6Var2.setGravity(17);
        gzb.X(gd6Var2, i3, aybVar);
        gd6Var2.setVisibility(i2);
        this.O1.addView(gd6Var2, j3f.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b3 = mbf.b(context, 14.0f, eyb.s6, false, r13);
        this.W1 = b3;
        b3.setGravity(17);
        this.O1.addView(b3, j3f.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        gzb.h(eyb.b5, aybVar, frameLayout2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        o61 o61Var = new o61(aybVar, context, false);
        this.X1 = o61Var;
        o61Var.f();
        o61Var.setBackground(eyb.Y(bm.M(24.0f), eyb.p1(0.07f, eyb.u0(i3, aybVar))));
        o61Var.setTextColorKey(i3);
        o61Var.i(ii6.M0(2131752564, r13), false, r12);
        o61Var.setOnClickListener(new View.OnClickListener(this) { // from class: t08
            public final /* synthetic */ v08 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = r12;
                v08 v08Var = this.b;
                switch (b22) {
                    case 0:
                        v08Var.dismiss();
                        break;
                    case 1:
                        if (!v08Var.c2) {
                            v08Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!v08Var.c2 && !v08Var.g2 && v08Var.Z1 != null) {
                            if (v08Var.a2 == null) {
                                v08Var.V0();
                                break;
                            } else {
                                v08Var.g2 = true;
                                v08Var.Y1.setLoading(true);
                                bm.g3(v08Var.h2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(o61Var, j3f.m(1.0f, 0, 48, 0, 6, 0));
        o61 o61Var2 = new o61(aybVar, context, r12);
        this.Y1 = o61Var2;
        o61Var2.f();
        o61Var2.i(ii6.M0(2131751776, r13), false, r12);
        final byte b4 = 2;
        o61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: t08
            public final /* synthetic */ v08 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b4;
                v08 v08Var = this.b;
                switch (b22) {
                    case 0:
                        v08Var.dismiss();
                        break;
                    case 1:
                        if (!v08Var.c2) {
                            v08Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!v08Var.c2 && !v08Var.g2 && v08Var.Z1 != null) {
                            if (v08Var.a2 == null) {
                                v08Var.V0();
                                break;
                            } else {
                                v08Var.g2 = true;
                                v08Var.Y1.setLoading(true);
                                bm.g3(v08Var.h2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(o61Var2, j3f.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout, j3f.d(-1, 48.0f, sv7.D1, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, j3f.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.r2 = frameLayout3;
        frameLayout3.setPadding(bm.M(6.0f) + this.s0, 0, bm.M(6.0f) + this.s0, 0);
        this.b.addView(frameLayout3, j3f.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        eg9 eg9Var = this.j1;
        eg9Var.setPadding(eg9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), bm.M(72.0f) + this.j1.getPaddingBottom());
    }

    public static boolean T0(Context context, int i, ayb aybVar, long j, int i2) {
        if (c.D(i).A() >= j) {
            return true;
        }
        String a0 = ii6.a0(null, null, i2, c.r(j, false));
        HashMap hashMap = w18.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
        String M0 = ii6.M0(2131742618, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = a0;
        alertDialog$Builder.g(ii6.M0(2131742616, null), null);
        alertDialog$Builder.j(ii6.M0(2131742461, null), new wf(context, i, aybVar, (byte) 11));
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
        ln6 ln6Var = this.j2;
        if (ln6Var != null) {
            ln6Var.run();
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
        q18 q18Var = this.s2;
        o61 o61Var = this.Y1;
        final byte b = 1;
        if (q18Var != null && !this.t2) {
            this.c2 = true;
            o61Var.setLoading(true);
            final byte b2 = 2;
            this.s2.a(new zmc(this) { // from class: s08
                public final /* synthetic */ v08 b;

                {
                    this.b = this;
                }

                @Override // zmc
                public final void a(Object obj) {
                    byte b3 = b2;
                    v08 v08Var = this.b;
                    switch (b3) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                v08Var.d2 = true;
                                break;
                            } else {
                                v08Var.c2 = false;
                                v08Var.Y1.setLoading(false);
                                if (v08Var.p2 != null && !c.N(str)) {
                                    v08Var.p2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (v08Var.d2) {
                                if (!bool.booleanValue()) {
                                    v08Var.d2 = false;
                                    v08Var.c2 = false;
                                    v08Var.Y1.setLoading(false);
                                    if (!v08Var.Z1.m) {
                                        zmc zmcVar = v08Var.p2;
                                        if (zmcVar != null) {
                                            zmcVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        v08Var.e2 = true;
                                        v08Var.dismiss();
                                        zmc zmcVar2 = v08Var.p2;
                                        if (zmcVar2 != null) {
                                            zmcVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!v08Var.e2) {
                                        v08Var.e2 = true;
                                        v08Var.d2 = false;
                                        v08Var.c2 = false;
                                        v08Var.dismiss();
                                        Runnable runnable = v08Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!v08Var.f2) {
                                        v08Var.f2 = true;
                                        wc5 wc5Var = v08Var.o2;
                                        if (wc5Var != null) {
                                            wc5Var.run();
                                        }
                                    }
                                }
                            }
                            zmc zmcVar3 = v08Var.n2;
                            if (zmcVar3 != null) {
                                zmcVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            x85 x85Var = (x85) obj;
                            v08Var.c2 = false;
                            v08Var.Y1.setLoading(false);
                            if (x85Var != null && !v08Var.e2 && !v08Var.I) {
                                v08Var.Z1 = x85Var;
                                v08Var.t2 = true;
                                v08Var.V0();
                                v08Var.t2 = false;
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        x85 x85Var = this.Z1.f;
        c cVar = this.R1;
        long j = (x85Var == null || !cVar.O()) ? this.Z1.b + this.b2 : this.Z1.f.b;
        final byte b3 = 0;
        if (cVar.A() >= j) {
            this.c2 = true;
            o61Var.setLoading(true);
            cVar.t0(this.Z1, new zmc(this) { // from class: s08
                public final /* synthetic */ v08 b;

                {
                    this.b = this;
                }

                @Override // zmc
                public final void a(Object obj) {
                    byte b32 = b3;
                    v08 v08Var = this.b;
                    switch (b32) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                v08Var.d2 = true;
                                break;
                            } else {
                                v08Var.c2 = false;
                                v08Var.Y1.setLoading(false);
                                if (v08Var.p2 != null && !c.N(str)) {
                                    v08Var.p2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (v08Var.d2) {
                                if (!bool.booleanValue()) {
                                    v08Var.d2 = false;
                                    v08Var.c2 = false;
                                    v08Var.Y1.setLoading(false);
                                    if (!v08Var.Z1.m) {
                                        zmc zmcVar = v08Var.p2;
                                        if (zmcVar != null) {
                                            zmcVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        v08Var.e2 = true;
                                        v08Var.dismiss();
                                        zmc zmcVar2 = v08Var.p2;
                                        if (zmcVar2 != null) {
                                            zmcVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!v08Var.e2) {
                                        v08Var.e2 = true;
                                        v08Var.d2 = false;
                                        v08Var.c2 = false;
                                        v08Var.dismiss();
                                        Runnable runnable = v08Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!v08Var.f2) {
                                        v08Var.f2 = true;
                                        wc5 wc5Var = v08Var.o2;
                                        if (wc5Var != null) {
                                            wc5Var.run();
                                        }
                                    }
                                }
                            }
                            zmc zmcVar3 = v08Var.n2;
                            if (zmcVar3 != null) {
                                zmcVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            x85 x85Var2 = (x85) obj;
                            v08Var.c2 = false;
                            v08Var.Y1.setLoading(false);
                            if (x85Var2 != null && !v08Var.e2 && !v08Var.I) {
                                v08Var.Z1 = x85Var2;
                                v08Var.t2 = true;
                                v08Var.V0();
                                v08Var.t2 = false;
                                break;
                            }
                            break;
                    }
                }
            }, new zmc(this) { // from class: s08
                public final /* synthetic */ v08 b;

                {
                    this.b = this;
                }

                @Override // zmc
                public final void a(Object obj) {
                    byte b32 = b;
                    v08 v08Var = this.b;
                    switch (b32) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                v08Var.d2 = true;
                                break;
                            } else {
                                v08Var.c2 = false;
                                v08Var.Y1.setLoading(false);
                                if (v08Var.p2 != null && !c.N(str)) {
                                    v08Var.p2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (v08Var.d2) {
                                if (!bool.booleanValue()) {
                                    v08Var.d2 = false;
                                    v08Var.c2 = false;
                                    v08Var.Y1.setLoading(false);
                                    if (!v08Var.Z1.m) {
                                        zmc zmcVar = v08Var.p2;
                                        if (zmcVar != null) {
                                            zmcVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        v08Var.e2 = true;
                                        v08Var.dismiss();
                                        zmc zmcVar2 = v08Var.p2;
                                        if (zmcVar2 != null) {
                                            zmcVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!v08Var.e2) {
                                        v08Var.e2 = true;
                                        v08Var.d2 = false;
                                        v08Var.c2 = false;
                                        v08Var.dismiss();
                                        Runnable runnable = v08Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!v08Var.f2) {
                                        v08Var.f2 = true;
                                        wc5 wc5Var = v08Var.o2;
                                        if (wc5Var != null) {
                                            wc5Var.run();
                                        }
                                    }
                                }
                            }
                            zmc zmcVar3 = v08Var.n2;
                            if (zmcVar3 != null) {
                                zmcVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            x85 x85Var2 = (x85) obj;
                            v08Var.c2 = false;
                            v08Var.Y1.setLoading(false);
                            if (x85Var2 != null && !v08Var.e2 && !v08Var.I) {
                                v08Var.Z1 = x85Var2;
                                v08Var.t2 = true;
                                v08Var.V0();
                                v08Var.t2 = false;
                                break;
                            }
                            break;
                    }
                }
            }, new r08(this, (byte) 1));
            return;
        }
        Context context = getContext();
        int i = this.a;
        ayb aybVar = this.H0;
        String a0 = ii6.a0(null, null, this.l2, c.r(j, false));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
        String M0 = ii6.M0(2131742618, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = a0;
        alertDialog$Builder.g(ii6.M0(2131742616, null), null);
        alertDialog$Builder.j(ii6.M0(2131742461, null), new wf(context, i, aybVar, (byte) 11));
        alertDialog$Builder.o();
    }

    public final void W0() {
        r08 r08Var = this.k2;
        bm.r(r08Var);
        int i = this.i2;
        if (i <= 0) {
            return;
        }
        bm.g3(r08Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void X0(Runnable runnable, zmc zmcVar, zmc zmcVar2) {
        this.m2 = runnable;
        this.n2 = zmcVar;
        this.p2 = zmcVar2;
    }

    public final void Y0(String str) {
        this.Y1.i(str, false, true);
    }

    public final void Z0(x85 x85Var) {
        this.Z1 = x85Var;
        Runnable runnable = this.a2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = bm.M(140.0f);
        TextView textView = this.W1;
        spannableStringBuilder.setSpan(new rh6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.b2 = 0L;
        this.a2 = this.R1.k(x85Var, new hy4((Object) this, (byte) 24));
    }

    public final void a1(CharSequence charSequence) {
        gd6 gd6Var = this.V1;
        gd6Var.setText(charSequence);
        gd6Var.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public final void b1(CharSequence charSequence, String str) {
        this.S1.setText(str);
        setTitle(str);
        gd6 gd6Var = this.T1;
        gd6Var.setText(charSequence);
        gd6Var.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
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
        bm.r(this.h2);
        bm.r(this.k2);
        Runnable runnable2 = this.a2;
        if (runnable2 != null) {
            runnable2.run();
            this.a2 = null;
        }
        super.dismiss();
    }

    @Override // vy0, jh0
    public final m41 j() {
        return new m41(this.r2, this.H0);
    }
}
