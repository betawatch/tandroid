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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class i78 extends mz0 {
    public static final /* synthetic */ int x2 = 0;
    public final c U1;
    public final TextView V1;
    public final mi6 W1;
    public final q1c X1;
    public final mi6 Y1;
    public final TextView Z1;
    public final f71 a2;
    public final f71 b2;
    public nd5 c2;
    public Runnable d2;
    public long e2;
    public boolean f2;
    public boolean g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final e78 k2;
    public int l2;
    public us6 m2;
    public final e78 n2;
    public int o2;
    public Runnable p2;
    public yvc q2;
    public rh5 r2;
    public yvc s2;
    public final ImageView t2;
    public final FrameLayout u2;
    public d88 v2;
    public boolean w2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [f6c, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v3 */
    public i78(Context context, int i, TL_stars.StarGift starGift, f6c f6cVar) {
        super(context, f6cVar);
        int i2;
        final ?? r12;
        ?? r13;
        Object obj;
        boolean z;
        final byte b = 0;
        this.k2 = new e78(this, (byte) 0);
        this.n2 = new e78(this, (byte) 2);
        this.o2 = 2131749519;
        this.a = i;
        this.U1 = c.D(i);
        D();
        this.R1.setLayoutParams(new on9(-1, -2));
        this.t1 = 0.1f;
        float f = this.v0 / cm.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1.addView(frameLayout, zdf.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.t2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_close);
        m7c.s(imageView, j6c.g6, f6cVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(j6c.c0(j6c.u0(j6c.c6, f6cVar), 1, -1));
        imageView.setContentDescription(on6.M0(2131752000, null));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: g78
            public final /* synthetic */ i78 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                i78 i78Var = this.b;
                switch (b2) {
                    case 0:
                        i78Var.dismiss();
                        break;
                    case 1:
                        if (!i78Var.f2) {
                            i78Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!i78Var.f2 && !i78Var.j2 && i78Var.c2 != null) {
                            if (i78Var.d2 == null) {
                                i78Var.V0();
                                break;
                            } else {
                                i78Var.j2 = true;
                                i78Var.b2.setLoading(true);
                                cm.g3(i78Var.k2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, zdf.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            h78 h78Var = new h78(i, f6cVar, context);
            if (afb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            h78Var.h(starGift, false, false, false, z, false);
            h78Var.setImageSize(cm.M(90.0f));
            h78Var.N.setVisibility(8);
            frameLayout.addView(h78Var, zdf.d(v18.E1, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i3 = j6c.A6;
        TextView b2 = ymf.b(context, 20.0f, i3, r12, r13);
        this.V1 = b2;
        b2.setGravity(17);
        this.R1.addView(b2, zdf.t(-1, -2, 17, 32, starGift == null ? 20 : 0, 32, 0));
        mi6 mi6Var = new mi6(context, f6cVar);
        this.W1 = mi6Var;
        mi6Var.setTextSize(r12, 15.0f);
        mi6Var.setGravity(17);
        m7c.X(mi6Var, i3, f6cVar);
        m7c.G(mi6Var, j6c.D6, f6cVar);
        this.R1.addView(mi6Var, zdf.t(-1, -2, 17, 32, 8, 32, 0));
        q1c q1cVar = new q1c(context, f6cVar);
        this.X1 = q1cVar;
        float f2 = f + 14.0f;
        this.R1.addView(q1cVar, zdf.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        mi6 mi6Var2 = new mi6(context, f6cVar);
        this.Y1 = mi6Var2;
        mi6Var2.setTextSize(r12, 15.0f);
        mi6Var2.setGravity(17);
        m7c.X(mi6Var2, i3, f6cVar);
        mi6Var2.setVisibility(i2);
        this.R1.addView(mi6Var2, zdf.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b3 = ymf.b(context, 14.0f, j6c.s6, false, r13);
        this.Z1 = b3;
        b3.setGravity(17);
        this.R1.addView(b3, zdf.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        m7c.h(j6c.b5, f6cVar, frameLayout2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        f71 f71Var = new f71(f6cVar, context, false);
        this.a2 = f71Var;
        f71Var.f();
        f71Var.setBackground(j6c.Y(cm.M(24.0f), j6c.p1(0.07f, j6c.u0(i3, f6cVar))));
        f71Var.setTextColorKey(i3);
        f71Var.i(on6.M0(2131752564, r13), false, r12);
        f71Var.setOnClickListener(new View.OnClickListener(this) { // from class: g78
            public final /* synthetic */ i78 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = r12;
                i78 i78Var = this.b;
                switch (b22) {
                    case 0:
                        i78Var.dismiss();
                        break;
                    case 1:
                        if (!i78Var.f2) {
                            i78Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!i78Var.f2 && !i78Var.j2 && i78Var.c2 != null) {
                            if (i78Var.d2 == null) {
                                i78Var.V0();
                                break;
                            } else {
                                i78Var.j2 = true;
                                i78Var.b2.setLoading(true);
                                cm.g3(i78Var.k2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(f71Var, zdf.m(1.0f, 0, 48, 0, 6, 0));
        f71 f71Var2 = new f71(f6cVar, context, r12);
        this.b2 = f71Var2;
        f71Var2.f();
        f71Var2.i(on6.M0(2131751776, r13), false, r12);
        final byte b4 = 2;
        f71Var2.setOnClickListener(new View.OnClickListener(this) { // from class: g78
            public final /* synthetic */ i78 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b4;
                i78 i78Var = this.b;
                switch (b22) {
                    case 0:
                        i78Var.dismiss();
                        break;
                    case 1:
                        if (!i78Var.f2) {
                            i78Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!i78Var.f2 && !i78Var.j2 && i78Var.c2 != null) {
                            if (i78Var.d2 == null) {
                                i78Var.V0();
                                break;
                            } else {
                                i78Var.j2 = true;
                                i78Var.b2.setLoading(true);
                                cm.g3(i78Var.k2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(f71Var2, zdf.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout, zdf.d(-1, 48.0f, v18.D1, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, zdf.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.u2 = frameLayout3;
        frameLayout3.setPadding(cm.M(6.0f) + this.v0, 0, cm.M(6.0f) + this.v0, 0);
        this.b.addView(frameLayout3, zdf.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        bn9 bn9Var = this.m1;
        bn9Var.setPadding(bn9Var.getPaddingLeft(), this.m1.getPaddingTop(), this.m1.getPaddingRight(), cm.M(72.0f) + this.m1.getPaddingBottom());
    }

    public static boolean T0(Context context, int i, f6c f6cVar, long j, int i2) {
        if (c.D(i).A() >= j) {
            return true;
        }
        String a0 = on6.a0(null, null, i2, c.r(j, false));
        HashMap hashMap = j88.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        String M0 = on6.M0(2131742581, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = a0;
        alertDialog$Builder.g(on6.M0(2131742579, null), null);
        alertDialog$Builder.j(on6.M0(2131742423, null), new xf(context, i, f6cVar, (byte) 11));
        alertDialog$Builder.o();
        return false;
    }

    public final void U0() {
        if (this.f2 || this.h2) {
            return;
        }
        if (this.l2 <= 0 || ConnectionsManager.getInstance(this.a).getCurrentTime() < this.l2) {
            W0();
            return;
        }
        dismiss();
        us6 us6Var = this.m2;
        if (us6Var != null) {
            us6Var.run();
        }
    }

    public final void V0() {
        if (this.f2 || this.c2 == null) {
            return;
        }
        if (this.l2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.l2) {
            U0();
            return;
        }
        d88 d88Var = this.v2;
        f71 f71Var = this.b2;
        final byte b = 1;
        if (d88Var != null && !this.w2) {
            this.f2 = true;
            f71Var.setLoading(true);
            final byte b2 = 2;
            this.v2.a(new yvc(this) { // from class: f78
                public final /* synthetic */ i78 b;

                {
                    this.b = this;
                }

                @Override // yvc
                public final void a(Object obj) {
                    byte b3 = b2;
                    i78 i78Var = this.b;
                    switch (b3) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                i78Var.g2 = true;
                                break;
                            } else {
                                i78Var.f2 = false;
                                i78Var.b2.setLoading(false);
                                if (i78Var.s2 != null && !c.N(str)) {
                                    i78Var.s2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (i78Var.g2) {
                                if (!bool.booleanValue()) {
                                    i78Var.g2 = false;
                                    i78Var.f2 = false;
                                    i78Var.b2.setLoading(false);
                                    if (!i78Var.c2.m) {
                                        yvc yvcVar = i78Var.s2;
                                        if (yvcVar != null) {
                                            yvcVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        i78Var.h2 = true;
                                        i78Var.dismiss();
                                        yvc yvcVar2 = i78Var.s2;
                                        if (yvcVar2 != null) {
                                            yvcVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!i78Var.h2) {
                                        i78Var.h2 = true;
                                        i78Var.g2 = false;
                                        i78Var.f2 = false;
                                        i78Var.dismiss();
                                        Runnable runnable = i78Var.p2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!i78Var.i2) {
                                        i78Var.i2 = true;
                                        rh5 rh5Var = i78Var.r2;
                                        if (rh5Var != null) {
                                            rh5Var.run();
                                        }
                                    }
                                }
                            }
                            yvc yvcVar3 = i78Var.q2;
                            if (yvcVar3 != null) {
                                yvcVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            nd5 nd5Var = (nd5) obj;
                            i78Var.f2 = false;
                            i78Var.b2.setLoading(false);
                            if (nd5Var != null && !i78Var.h2 && !i78Var.L) {
                                i78Var.c2 = nd5Var;
                                i78Var.w2 = true;
                                i78Var.V0();
                                i78Var.w2 = false;
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        nd5 nd5Var = this.c2.f;
        c cVar = this.U1;
        long j = (nd5Var == null || !cVar.O()) ? this.c2.b + this.e2 : this.c2.f.b;
        final byte b3 = 0;
        if (cVar.A() >= j) {
            this.f2 = true;
            f71Var.setLoading(true);
            cVar.t0(this.c2, new yvc(this) { // from class: f78
                public final /* synthetic */ i78 b;

                {
                    this.b = this;
                }

                @Override // yvc
                public final void a(Object obj) {
                    byte b32 = b3;
                    i78 i78Var = this.b;
                    switch (b32) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                i78Var.g2 = true;
                                break;
                            } else {
                                i78Var.f2 = false;
                                i78Var.b2.setLoading(false);
                                if (i78Var.s2 != null && !c.N(str)) {
                                    i78Var.s2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (i78Var.g2) {
                                if (!bool.booleanValue()) {
                                    i78Var.g2 = false;
                                    i78Var.f2 = false;
                                    i78Var.b2.setLoading(false);
                                    if (!i78Var.c2.m) {
                                        yvc yvcVar = i78Var.s2;
                                        if (yvcVar != null) {
                                            yvcVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        i78Var.h2 = true;
                                        i78Var.dismiss();
                                        yvc yvcVar2 = i78Var.s2;
                                        if (yvcVar2 != null) {
                                            yvcVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!i78Var.h2) {
                                        i78Var.h2 = true;
                                        i78Var.g2 = false;
                                        i78Var.f2 = false;
                                        i78Var.dismiss();
                                        Runnable runnable = i78Var.p2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!i78Var.i2) {
                                        i78Var.i2 = true;
                                        rh5 rh5Var = i78Var.r2;
                                        if (rh5Var != null) {
                                            rh5Var.run();
                                        }
                                    }
                                }
                            }
                            yvc yvcVar3 = i78Var.q2;
                            if (yvcVar3 != null) {
                                yvcVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            nd5 nd5Var2 = (nd5) obj;
                            i78Var.f2 = false;
                            i78Var.b2.setLoading(false);
                            if (nd5Var2 != null && !i78Var.h2 && !i78Var.L) {
                                i78Var.c2 = nd5Var2;
                                i78Var.w2 = true;
                                i78Var.V0();
                                i78Var.w2 = false;
                                break;
                            }
                            break;
                    }
                }
            }, new yvc(this) { // from class: f78
                public final /* synthetic */ i78 b;

                {
                    this.b = this;
                }

                @Override // yvc
                public final void a(Object obj) {
                    byte b32 = b;
                    i78 i78Var = this.b;
                    switch (b32) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                i78Var.g2 = true;
                                break;
                            } else {
                                i78Var.f2 = false;
                                i78Var.b2.setLoading(false);
                                if (i78Var.s2 != null && !c.N(str)) {
                                    i78Var.s2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (i78Var.g2) {
                                if (!bool.booleanValue()) {
                                    i78Var.g2 = false;
                                    i78Var.f2 = false;
                                    i78Var.b2.setLoading(false);
                                    if (!i78Var.c2.m) {
                                        yvc yvcVar = i78Var.s2;
                                        if (yvcVar != null) {
                                            yvcVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        i78Var.h2 = true;
                                        i78Var.dismiss();
                                        yvc yvcVar2 = i78Var.s2;
                                        if (yvcVar2 != null) {
                                            yvcVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!i78Var.h2) {
                                        i78Var.h2 = true;
                                        i78Var.g2 = false;
                                        i78Var.f2 = false;
                                        i78Var.dismiss();
                                        Runnable runnable = i78Var.p2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!i78Var.i2) {
                                        i78Var.i2 = true;
                                        rh5 rh5Var = i78Var.r2;
                                        if (rh5Var != null) {
                                            rh5Var.run();
                                        }
                                    }
                                }
                            }
                            yvc yvcVar3 = i78Var.q2;
                            if (yvcVar3 != null) {
                                yvcVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            nd5 nd5Var2 = (nd5) obj;
                            i78Var.f2 = false;
                            i78Var.b2.setLoading(false);
                            if (nd5Var2 != null && !i78Var.h2 && !i78Var.L) {
                                i78Var.c2 = nd5Var2;
                                i78Var.w2 = true;
                                i78Var.V0();
                                i78Var.w2 = false;
                                break;
                            }
                            break;
                    }
                }
            }, new e78(this, (byte) 1));
            return;
        }
        Context context = getContext();
        int i = this.a;
        f6c f6cVar = this.K0;
        String a0 = on6.a0(null, null, this.o2, c.r(j, false));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        String M0 = on6.M0(2131742581, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = a0;
        alertDialog$Builder.g(on6.M0(2131742579, null), null);
        alertDialog$Builder.j(on6.M0(2131742423, null), new xf(context, i, f6cVar, (byte) 11));
        alertDialog$Builder.o();
    }

    public final void W0() {
        e78 e78Var = this.n2;
        cm.r(e78Var);
        int i = this.l2;
        if (i <= 0) {
            return;
        }
        cm.g3(e78Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void X0(Runnable runnable, yvc yvcVar, yvc yvcVar2) {
        this.p2 = runnable;
        this.q2 = yvcVar;
        this.s2 = yvcVar2;
    }

    public final void Y0(String str) {
        this.b2.i(str, false, true);
    }

    public final void Z0(nd5 nd5Var) {
        this.c2 = nd5Var;
        Runnable runnable = this.d2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = cm.M(140.0f);
        TextView textView = this.Z1;
        spannableStringBuilder.setSpan(new xm6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.e2 = 0L;
        this.d2 = this.U1.k(nd5Var, new k25((Object) this, (byte) 24));
    }

    public final void a1(CharSequence charSequence) {
        mi6 mi6Var = this.Y1;
        mi6Var.setText(charSequence);
        mi6Var.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public final void b1(CharSequence charSequence, String str) {
        this.V1.setText(str);
        setTitle(str);
        mi6 mi6Var = this.W1;
        mi6Var.setText(charSequence);
        mi6Var.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    @Override // jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        if (this.g2 && !this.h2) {
            this.h2 = true;
            this.g2 = false;
            Runnable runnable = this.p2;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.j2 = false;
        cm.r(this.k2);
        cm.r(this.n2);
        Runnable runnable2 = this.d2;
        if (runnable2 != null) {
            runnable2.run();
            this.d2 = null;
        }
        super.dismiss();
    }

    @Override // jz0, uh0
    public final d51 j() {
        return new d51(this.u2, this.K0);
    }
}
