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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sz7 extends yy0 {
    public static final /* synthetic */ int u2 = 0;
    public final c R1;
    public final TextView S1;
    public final hc6 T1;
    public final qrb U1;
    public final hc6 V1;
    public final TextView W1;
    public final l61 X1;
    public final l61 Y1;
    public e85 Z1;
    public Runnable a2;
    public long b2;
    public boolean c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;
    public boolean g2;
    public final oz7 h2;
    public int i2;
    public km6 j2;
    public final oz7 k2;
    public int l2;
    public Runnable m2;
    public xkc n2;
    public yb5 o2;
    public xkc p2;
    public final ImageView q2;
    public final FrameLayout r2;
    public l08 s2;
    public boolean t2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [ewb, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v3 */
    public sz7(Context context, int i, TL_stars.StarGift starGift, ewb ewbVar) {
        super(context, ewbVar);
        int i2;
        final ?? r12;
        ?? r13;
        Object obj;
        boolean z;
        final byte b = 0;
        this.h2 = new oz7(this, (byte) 0);
        this.k2 = new oz7(this, (byte) 2);
        this.l2 = 2131749552;
        this.a = i;
        this.R1 = c.D(i);
        F();
        this.O1.setLayoutParams(new lf9(-1, -2));
        this.q1 = 0.1f;
        float f = this.s0 / am.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1.addView(frameLayout, b1f.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.q2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_close);
        hxb.s(imageView, jwb.m6, ewbVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(jwb.f0(jwb.w0(jwb.i6, ewbVar), 1, -1));
        imageView.setContentDescription(jh6.M0(2131752000, null));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: qz7
            public final /* synthetic */ sz7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                sz7 sz7Var = this.b;
                switch (b2) {
                    case 0:
                        sz7Var.dismiss();
                        break;
                    case 1:
                        if (!sz7Var.c2) {
                            sz7Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!sz7Var.c2 && !sz7Var.g2 && sz7Var.Z1 != null) {
                            if (sz7Var.a2 == null) {
                                sz7Var.V0();
                                break;
                            } else {
                                sz7Var.g2 = true;
                                sz7Var.Y1.setLoading(true);
                                am.g3(sz7Var.h2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, b1f.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            rz7 rz7Var = new rz7(i, ewbVar, context);
            if (o5b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            rz7Var.h(starGift, false, false, false, z, false);
            rz7Var.setImageSize(am.M(90.0f));
            rz7Var.K.setVisibility(8);
            frameLayout.addView(rz7Var, b1f.d(ru7.E1, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i3 = jwb.G6;
        TextView b2 = e9f.b(context, 20.0f, i3, r12, r13);
        this.S1 = b2;
        b2.setGravity(17);
        this.O1.addView(b2, b1f.t(-1, -2, 17, 32, starGift == null ? 20 : 0, 32, 0));
        hc6 hc6Var = new hc6(context, ewbVar);
        this.T1 = hc6Var;
        hc6Var.setTextSize(r12, 15.0f);
        hc6Var.setGravity(17);
        hxb.X(hc6Var, i3, ewbVar);
        hxb.G(hc6Var, jwb.J6, ewbVar);
        this.O1.addView(hc6Var, b1f.t(-1, -2, 17, 32, 8, 32, 0));
        qrb qrbVar = new qrb(context, ewbVar);
        this.U1 = qrbVar;
        float f2 = f + 14.0f;
        this.O1.addView(qrbVar, b1f.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        hc6 hc6Var2 = new hc6(context, ewbVar);
        this.V1 = hc6Var2;
        hc6Var2.setTextSize(r12, 15.0f);
        hc6Var2.setGravity(17);
        hxb.X(hc6Var2, i3, ewbVar);
        hc6Var2.setVisibility(i2);
        this.O1.addView(hc6Var2, b1f.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b3 = e9f.b(context, 14.0f, jwb.y6, false, r13);
        this.W1 = b3;
        b3.setGravity(17);
        this.O1.addView(b3, b1f.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        hxb.h(jwb.h5, ewbVar, frameLayout2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        l61 l61Var = new l61(ewbVar, context, false);
        this.X1 = l61Var;
        l61Var.f();
        l61Var.setBackground(jwb.b0(am.M(24.0f), jwb.r1(0.07f, jwb.w0(i3, ewbVar))));
        l61Var.setTextColorKey(i3);
        l61Var.i(jh6.M0(2131752564, r13), false, r12);
        l61Var.setOnClickListener(new View.OnClickListener(this) { // from class: qz7
            public final /* synthetic */ sz7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = r12;
                sz7 sz7Var = this.b;
                switch (b22) {
                    case 0:
                        sz7Var.dismiss();
                        break;
                    case 1:
                        if (!sz7Var.c2) {
                            sz7Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!sz7Var.c2 && !sz7Var.g2 && sz7Var.Z1 != null) {
                            if (sz7Var.a2 == null) {
                                sz7Var.V0();
                                break;
                            } else {
                                sz7Var.g2 = true;
                                sz7Var.Y1.setLoading(true);
                                am.g3(sz7Var.h2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(l61Var, b1f.m(1.0f, 0, 48, 0, 6, 0));
        l61 l61Var2 = new l61(ewbVar, context, r12);
        this.Y1 = l61Var2;
        l61Var2.f();
        l61Var2.i(jh6.M0(2131751776, r13), false, r12);
        final byte b4 = 2;
        l61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: qz7
            public final /* synthetic */ sz7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b4;
                sz7 sz7Var = this.b;
                switch (b22) {
                    case 0:
                        sz7Var.dismiss();
                        break;
                    case 1:
                        if (!sz7Var.c2) {
                            sz7Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!sz7Var.c2 && !sz7Var.g2 && sz7Var.Z1 != null) {
                            if (sz7Var.a2 == null) {
                                sz7Var.V0();
                                break;
                            } else {
                                sz7Var.g2 = true;
                                sz7Var.Y1.setLoading(true);
                                am.g3(sz7Var.h2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(l61Var2, b1f.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout, b1f.d(-1, 48.0f, ru7.D1, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, b1f.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.r2 = frameLayout3;
        frameLayout3.setPadding(am.M(6.0f) + this.s0, 0, am.M(6.0f) + this.s0, 0);
        this.b.addView(frameLayout3, b1f.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        ye9 ye9Var = this.j1;
        ye9Var.setPadding(ye9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), am.M(72.0f) + this.j1.getPaddingBottom());
    }

    public static boolean T0(Context context, int i, ewb ewbVar, long j, int i2) {
        if (c.D(i).A() >= j) {
            return true;
        }
        String a0 = jh6.a0(null, null, i2, c.r(j, false));
        HashMap hashMap = q08.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
        String M0 = jh6.M0(2131742635, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = a0;
        alertDialog$Builder.g(jh6.M0(2131742633, null), null);
        alertDialog$Builder.j(jh6.M0(2131742481, null), new vf(context, i, ewbVar, (byte) 11));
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
        km6 km6Var = this.j2;
        if (km6Var != null) {
            km6Var.run();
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
        l08 l08Var = this.s2;
        l61 l61Var = this.Y1;
        final byte b = 1;
        if (l08Var != null && !this.t2) {
            this.c2 = true;
            l61Var.setLoading(true);
            final byte b2 = 2;
            this.s2.a(new xkc(this) { // from class: pz7
                public final /* synthetic */ sz7 b;

                {
                    this.b = this;
                }

                @Override // xkc
                public final void a(Object obj) {
                    byte b3 = b2;
                    sz7 sz7Var = this.b;
                    switch (b3) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                sz7Var.d2 = true;
                                break;
                            } else {
                                sz7Var.c2 = false;
                                sz7Var.Y1.setLoading(false);
                                if (sz7Var.p2 != null && !c.N(str)) {
                                    sz7Var.p2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (sz7Var.d2) {
                                if (!bool.booleanValue()) {
                                    sz7Var.d2 = false;
                                    sz7Var.c2 = false;
                                    sz7Var.Y1.setLoading(false);
                                    if (!sz7Var.Z1.m) {
                                        xkc xkcVar = sz7Var.p2;
                                        if (xkcVar != null) {
                                            xkcVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        sz7Var.e2 = true;
                                        sz7Var.dismiss();
                                        xkc xkcVar2 = sz7Var.p2;
                                        if (xkcVar2 != null) {
                                            xkcVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!sz7Var.e2) {
                                        sz7Var.e2 = true;
                                        sz7Var.d2 = false;
                                        sz7Var.c2 = false;
                                        sz7Var.dismiss();
                                        Runnable runnable = sz7Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!sz7Var.f2) {
                                        sz7Var.f2 = true;
                                        yb5 yb5Var = sz7Var.o2;
                                        if (yb5Var != null) {
                                            yb5Var.run();
                                        }
                                    }
                                }
                            }
                            xkc xkcVar3 = sz7Var.n2;
                            if (xkcVar3 != null) {
                                xkcVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            e85 e85Var = (e85) obj;
                            sz7Var.c2 = false;
                            sz7Var.Y1.setLoading(false);
                            if (e85Var != null && !sz7Var.e2 && !sz7Var.I) {
                                sz7Var.Z1 = e85Var;
                                sz7Var.t2 = true;
                                sz7Var.V0();
                                sz7Var.t2 = false;
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        e85 e85Var = this.Z1.f;
        c cVar = this.R1;
        long j = (e85Var == null || !cVar.O()) ? this.Z1.b + this.b2 : this.Z1.f.b;
        final byte b3 = 0;
        if (cVar.A() >= j) {
            this.c2 = true;
            l61Var.setLoading(true);
            cVar.s0(this.Z1, new xkc(this) { // from class: pz7
                public final /* synthetic */ sz7 b;

                {
                    this.b = this;
                }

                @Override // xkc
                public final void a(Object obj) {
                    byte b32 = b3;
                    sz7 sz7Var = this.b;
                    switch (b32) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                sz7Var.d2 = true;
                                break;
                            } else {
                                sz7Var.c2 = false;
                                sz7Var.Y1.setLoading(false);
                                if (sz7Var.p2 != null && !c.N(str)) {
                                    sz7Var.p2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (sz7Var.d2) {
                                if (!bool.booleanValue()) {
                                    sz7Var.d2 = false;
                                    sz7Var.c2 = false;
                                    sz7Var.Y1.setLoading(false);
                                    if (!sz7Var.Z1.m) {
                                        xkc xkcVar = sz7Var.p2;
                                        if (xkcVar != null) {
                                            xkcVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        sz7Var.e2 = true;
                                        sz7Var.dismiss();
                                        xkc xkcVar2 = sz7Var.p2;
                                        if (xkcVar2 != null) {
                                            xkcVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!sz7Var.e2) {
                                        sz7Var.e2 = true;
                                        sz7Var.d2 = false;
                                        sz7Var.c2 = false;
                                        sz7Var.dismiss();
                                        Runnable runnable = sz7Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!sz7Var.f2) {
                                        sz7Var.f2 = true;
                                        yb5 yb5Var = sz7Var.o2;
                                        if (yb5Var != null) {
                                            yb5Var.run();
                                        }
                                    }
                                }
                            }
                            xkc xkcVar3 = sz7Var.n2;
                            if (xkcVar3 != null) {
                                xkcVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            e85 e85Var2 = (e85) obj;
                            sz7Var.c2 = false;
                            sz7Var.Y1.setLoading(false);
                            if (e85Var2 != null && !sz7Var.e2 && !sz7Var.I) {
                                sz7Var.Z1 = e85Var2;
                                sz7Var.t2 = true;
                                sz7Var.V0();
                                sz7Var.t2 = false;
                                break;
                            }
                            break;
                    }
                }
            }, new xkc(this) { // from class: pz7
                public final /* synthetic */ sz7 b;

                {
                    this.b = this;
                }

                @Override // xkc
                public final void a(Object obj) {
                    byte b32 = b;
                    sz7 sz7Var = this.b;
                    switch (b32) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                sz7Var.d2 = true;
                                break;
                            } else {
                                sz7Var.c2 = false;
                                sz7Var.Y1.setLoading(false);
                                if (sz7Var.p2 != null && !c.N(str)) {
                                    sz7Var.p2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (sz7Var.d2) {
                                if (!bool.booleanValue()) {
                                    sz7Var.d2 = false;
                                    sz7Var.c2 = false;
                                    sz7Var.Y1.setLoading(false);
                                    if (!sz7Var.Z1.m) {
                                        xkc xkcVar = sz7Var.p2;
                                        if (xkcVar != null) {
                                            xkcVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        sz7Var.e2 = true;
                                        sz7Var.dismiss();
                                        xkc xkcVar2 = sz7Var.p2;
                                        if (xkcVar2 != null) {
                                            xkcVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!sz7Var.e2) {
                                        sz7Var.e2 = true;
                                        sz7Var.d2 = false;
                                        sz7Var.c2 = false;
                                        sz7Var.dismiss();
                                        Runnable runnable = sz7Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!sz7Var.f2) {
                                        sz7Var.f2 = true;
                                        yb5 yb5Var = sz7Var.o2;
                                        if (yb5Var != null) {
                                            yb5Var.run();
                                        }
                                    }
                                }
                            }
                            xkc xkcVar3 = sz7Var.n2;
                            if (xkcVar3 != null) {
                                xkcVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            e85 e85Var2 = (e85) obj;
                            sz7Var.c2 = false;
                            sz7Var.Y1.setLoading(false);
                            if (e85Var2 != null && !sz7Var.e2 && !sz7Var.I) {
                                sz7Var.Z1 = e85Var2;
                                sz7Var.t2 = true;
                                sz7Var.V0();
                                sz7Var.t2 = false;
                                break;
                            }
                            break;
                    }
                }
            }, new oz7(this, (byte) 1));
            return;
        }
        Context context = getContext();
        int i = this.a;
        ewb ewbVar = this.H0;
        String a0 = jh6.a0(null, null, this.l2, c.r(j, false));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
        String M0 = jh6.M0(2131742635, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = a0;
        alertDialog$Builder.g(jh6.M0(2131742633, null), null);
        alertDialog$Builder.j(jh6.M0(2131742481, null), new vf(context, i, ewbVar, (byte) 11));
        alertDialog$Builder.o();
    }

    public final void W0() {
        oz7 oz7Var = this.k2;
        am.r(oz7Var);
        int i = this.i2;
        if (i <= 0) {
            return;
        }
        am.g3(oz7Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void X0(Runnable runnable, xkc xkcVar, xkc xkcVar2) {
        this.m2 = runnable;
        this.n2 = xkcVar;
        this.p2 = xkcVar2;
    }

    public final void Y0(String str) {
        this.Y1.i(str, false, true);
    }

    public final void Z0(e85 e85Var) {
        this.Z1 = e85Var;
        Runnable runnable = this.a2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = am.M(140.0f);
        TextView textView = this.W1;
        spannableStringBuilder.setSpan(new sg6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.b2 = 0L;
        this.a2 = this.R1.k(e85Var, new qx4((Object) this, (byte) 24));
    }

    public final void a1(CharSequence charSequence) {
        hc6 hc6Var = this.V1;
        hc6Var.setText(charSequence);
        hc6Var.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public final void b1(CharSequence charSequence, String str) {
        this.S1.setText(str);
        setTitle(str);
        hc6 hc6Var = this.T1;
        hc6Var.setText(charSequence);
        hc6Var.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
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
        am.r(this.h2);
        am.r(this.k2);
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
