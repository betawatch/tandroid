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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ru7 extends py0 {
    public static final /* synthetic */ int y2 = 0;
    public final c V1;
    public final TextView W1;
    public final n86 X1;
    public final hmb Y1;
    public final n86 Z1;
    public final TextView a2;
    public final c61 b2;
    public final c61 c2;
    public t45 d2;
    public Runnable e2;
    public long f2;
    public boolean g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public boolean k2;
    public final nu7 l2;
    public int m2;
    public qi6 n2;
    public final nu7 o2;
    public int p2;
    public Runnable q2;
    public rfc r2;
    public d85 s2;
    public rfc t2;
    public final ImageView u2;
    public final FrameLayout v2;
    public hv7 w2;
    public boolean x2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.String, wqb] */
    /* JADX WARN: Type inference failed for: r13v3 */
    public ru7(Context context, int i, TL_stars.StarGift starGift, wqb wqbVar) {
        super(context, wqbVar);
        int i2;
        final ?? r12;
        ?? r13;
        Object obj;
        boolean z;
        final byte b = 0;
        this.l2 = new nu7(this, (byte) 0);
        this.o2 = new nu7(this, (byte) 2);
        this.p2 = 2131749544;
        this.a = i;
        this.V1 = c.C(i);
        J();
        this.S1.setLayoutParams(new ja9(-1, -2));
        this.u1 = 0.1f;
        float f = this.u0 / hm.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1.addView(frameLayout, dve.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.u2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_close);
        asb.s(imageView, brb.m6, wqbVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(brb.f0(brb.v0(brb.i6, wqbVar), 1, -1));
        imageView.setContentDescription(nd6.M0(2131751974, null));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: pu7
            public final /* synthetic */ ru7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                ru7 ru7Var = this.b;
                switch (b2) {
                    case 0:
                        ru7Var.dismiss();
                        break;
                    case 1:
                        if (!ru7Var.g2) {
                            ru7Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!ru7Var.g2 && !ru7Var.k2 && ru7Var.d2 != null) {
                            if (ru7Var.e2 == null) {
                                ru7Var.b1();
                                break;
                            } else {
                                ru7Var.k2 = true;
                                ru7Var.c2.setLoading(true);
                                hm.d3(ru7Var.l2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, dve.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            qu7 qu7Var = new qu7(i, wqbVar, context);
            if (e0b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            qu7Var.h(starGift, false, false, false, z, false);
            qu7Var.setImageSize(hm.L(90.0f));
            qu7Var.K.setVisibility(8);
            frameLayout.addView(qu7Var, dve.d(op7.E1, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i3 = brb.G6;
        TextView b2 = k3f.b(context, 20.0f, i3, r12, r13);
        this.W1 = b2;
        b2.setGravity(17);
        this.S1.addView(b2, dve.t(-1, -2, 17, 32, starGift == null ? 20 : 0, 32, 0));
        n86 n86Var = new n86(context, wqbVar);
        this.X1 = n86Var;
        n86Var.setTextSize(r12, 15.0f);
        n86Var.setGravity(17);
        asb.X(n86Var, i3, wqbVar);
        asb.G(n86Var, brb.J6, wqbVar);
        this.S1.addView(n86Var, dve.t(-1, -2, 17, 32, 8, 32, 0));
        hmb hmbVar = new hmb(context, wqbVar);
        this.Y1 = hmbVar;
        float f2 = f + 14.0f;
        this.S1.addView(hmbVar, dve.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        n86 n86Var2 = new n86(context, wqbVar);
        this.Z1 = n86Var2;
        n86Var2.setTextSize(r12, 15.0f);
        n86Var2.setGravity(17);
        asb.X(n86Var2, i3, wqbVar);
        n86Var2.setVisibility(i2);
        this.S1.addView(n86Var2, dve.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b3 = k3f.b(context, 14.0f, brb.y6, false, r13);
        this.a2 = b3;
        b3.setGravity(17);
        this.S1.addView(b3, dve.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        asb.h(brb.h5, wqbVar, frameLayout2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        c61 c61Var = new c61(wqbVar, context, false);
        this.b2 = c61Var;
        c61Var.f();
        c61Var.setBackground(brb.b0(hm.L(24.0f), brb.p1(0.07f, brb.v0(i3, wqbVar))));
        c61Var.setTextColorKey(i3);
        c61Var.i(nd6.M0(2131752538, r13), false, r12);
        c61Var.setOnClickListener(new View.OnClickListener(this) { // from class: pu7
            public final /* synthetic */ ru7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = r12;
                ru7 ru7Var = this.b;
                switch (b22) {
                    case 0:
                        ru7Var.dismiss();
                        break;
                    case 1:
                        if (!ru7Var.g2) {
                            ru7Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!ru7Var.g2 && !ru7Var.k2 && ru7Var.d2 != null) {
                            if (ru7Var.e2 == null) {
                                ru7Var.b1();
                                break;
                            } else {
                                ru7Var.k2 = true;
                                ru7Var.c2.setLoading(true);
                                hm.d3(ru7Var.l2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(c61Var, dve.m(1.0f, 0, 48, 0, 6, 0));
        c61 c61Var2 = new c61(wqbVar, context, r12);
        this.c2 = c61Var2;
        c61Var2.f();
        c61Var2.i(nd6.M0(2131751750, r13), false, r12);
        final byte b4 = 2;
        c61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: pu7
            public final /* synthetic */ ru7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b4;
                ru7 ru7Var = this.b;
                switch (b22) {
                    case 0:
                        ru7Var.dismiss();
                        break;
                    case 1:
                        if (!ru7Var.g2) {
                            ru7Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!ru7Var.g2 && !ru7Var.k2 && ru7Var.d2 != null) {
                            if (ru7Var.e2 == null) {
                                ru7Var.b1();
                                break;
                            } else {
                                ru7Var.k2 = true;
                                ru7Var.c2.setLoading(true);
                                hm.d3(ru7Var.l2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(c61Var2, dve.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout, dve.d(-1, 48.0f, op7.D1, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, dve.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.v2 = frameLayout3;
        frameLayout3.setPadding(hm.L(6.0f) + this.u0, 0, hm.L(6.0f) + this.u0, 0);
        this.b.addView(frameLayout3, dve.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        u99 u99Var = this.n1;
        u99Var.setPadding(u99Var.getPaddingLeft(), this.n1.getPaddingTop(), this.n1.getPaddingRight(), hm.L(72.0f) + this.n1.getPaddingBottom());
    }

    public static boolean Z0(Context context, int i, wqb wqbVar, long j, int i2) {
        if (c.C(i).z() >= j) {
            return true;
        }
        String a0 = nd6.a0(null, null, i2, c.r(j, false));
        HashMap hashMap = nv7.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        String M0 = nd6.M0(2131742684, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = a0;
        alertDialog$Builder.g(nd6.M0(2131742682, null), null);
        alertDialog$Builder.j(nd6.M0(2131742589, null), new cg(context, i, wqbVar, (byte) 11));
        alertDialog$Builder.o();
        return false;
    }

    public final void a1() {
        if (this.g2 || this.i2) {
            return;
        }
        if (this.m2 <= 0 || ConnectionsManager.getInstance(this.a).getCurrentTime() < this.m2) {
            c1();
            return;
        }
        dismiss();
        qi6 qi6Var = this.n2;
        if (qi6Var != null) {
            qi6Var.run();
        }
    }

    public final void b1() {
        if (this.g2 || this.d2 == null) {
            return;
        }
        if (this.m2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.m2) {
            a1();
            return;
        }
        hv7 hv7Var = this.w2;
        c61 c61Var = this.c2;
        final byte b = 1;
        if (hv7Var != null && !this.x2) {
            this.g2 = true;
            c61Var.setLoading(true);
            final byte b2 = 2;
            this.w2.a(new rfc(this) { // from class: ou7
                public final /* synthetic */ ru7 b;

                {
                    this.b = this;
                }

                @Override // rfc
                public final void a(Object obj) {
                    byte b3 = b2;
                    ru7 ru7Var = this.b;
                    switch (b3) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                ru7Var.h2 = true;
                                break;
                            } else {
                                ru7Var.g2 = false;
                                ru7Var.c2.setLoading(false);
                                if (ru7Var.t2 != null && !c.K(str)) {
                                    ru7Var.t2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (ru7Var.h2) {
                                if (!bool.booleanValue()) {
                                    ru7Var.h2 = false;
                                    ru7Var.g2 = false;
                                    ru7Var.c2.setLoading(false);
                                    if (!ru7Var.d2.k) {
                                        rfc rfcVar = ru7Var.t2;
                                        if (rfcVar != null) {
                                            rfcVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        ru7Var.i2 = true;
                                        ru7Var.dismiss();
                                        rfc rfcVar2 = ru7Var.t2;
                                        if (rfcVar2 != null) {
                                            rfcVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!ru7Var.i2) {
                                        ru7Var.i2 = true;
                                        ru7Var.h2 = false;
                                        ru7Var.g2 = false;
                                        ru7Var.dismiss();
                                        Runnable runnable = ru7Var.q2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!ru7Var.j2) {
                                        ru7Var.j2 = true;
                                        d85 d85Var = ru7Var.s2;
                                        if (d85Var != null) {
                                            d85Var.run();
                                        }
                                    }
                                }
                            }
                            rfc rfcVar3 = ru7Var.r2;
                            if (rfcVar3 != null) {
                                rfcVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            t45 t45Var = (t45) obj;
                            ru7Var.g2 = false;
                            ru7Var.c2.setLoading(false);
                            if (t45Var != null && !ru7Var.i2 && !ru7Var.J) {
                                ru7Var.d2 = t45Var;
                                ru7Var.x2 = true;
                                ru7Var.b1();
                                ru7Var.x2 = false;
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        t45 t45Var = this.d2.f;
        c cVar = this.V1;
        long j = (t45Var == null || !cVar.L()) ? this.d2.b + this.f2 : this.d2.f.b;
        final byte b3 = 0;
        if (cVar.z() >= j) {
            this.g2 = true;
            c61Var.setLoading(true);
            cVar.p0(this.d2, new rfc(this) { // from class: ou7
                public final /* synthetic */ ru7 b;

                {
                    this.b = this;
                }

                @Override // rfc
                public final void a(Object obj) {
                    byte b32 = b3;
                    ru7 ru7Var = this.b;
                    switch (b32) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                ru7Var.h2 = true;
                                break;
                            } else {
                                ru7Var.g2 = false;
                                ru7Var.c2.setLoading(false);
                                if (ru7Var.t2 != null && !c.K(str)) {
                                    ru7Var.t2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (ru7Var.h2) {
                                if (!bool.booleanValue()) {
                                    ru7Var.h2 = false;
                                    ru7Var.g2 = false;
                                    ru7Var.c2.setLoading(false);
                                    if (!ru7Var.d2.k) {
                                        rfc rfcVar = ru7Var.t2;
                                        if (rfcVar != null) {
                                            rfcVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        ru7Var.i2 = true;
                                        ru7Var.dismiss();
                                        rfc rfcVar2 = ru7Var.t2;
                                        if (rfcVar2 != null) {
                                            rfcVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!ru7Var.i2) {
                                        ru7Var.i2 = true;
                                        ru7Var.h2 = false;
                                        ru7Var.g2 = false;
                                        ru7Var.dismiss();
                                        Runnable runnable = ru7Var.q2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!ru7Var.j2) {
                                        ru7Var.j2 = true;
                                        d85 d85Var = ru7Var.s2;
                                        if (d85Var != null) {
                                            d85Var.run();
                                        }
                                    }
                                }
                            }
                            rfc rfcVar3 = ru7Var.r2;
                            if (rfcVar3 != null) {
                                rfcVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            t45 t45Var2 = (t45) obj;
                            ru7Var.g2 = false;
                            ru7Var.c2.setLoading(false);
                            if (t45Var2 != null && !ru7Var.i2 && !ru7Var.J) {
                                ru7Var.d2 = t45Var2;
                                ru7Var.x2 = true;
                                ru7Var.b1();
                                ru7Var.x2 = false;
                                break;
                            }
                            break;
                    }
                }
            }, new rfc(this) { // from class: ou7
                public final /* synthetic */ ru7 b;

                {
                    this.b = this;
                }

                @Override // rfc
                public final void a(Object obj) {
                    byte b32 = b;
                    ru7 ru7Var = this.b;
                    switch (b32) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                ru7Var.h2 = true;
                                break;
                            } else {
                                ru7Var.g2 = false;
                                ru7Var.c2.setLoading(false);
                                if (ru7Var.t2 != null && !c.K(str)) {
                                    ru7Var.t2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (ru7Var.h2) {
                                if (!bool.booleanValue()) {
                                    ru7Var.h2 = false;
                                    ru7Var.g2 = false;
                                    ru7Var.c2.setLoading(false);
                                    if (!ru7Var.d2.k) {
                                        rfc rfcVar = ru7Var.t2;
                                        if (rfcVar != null) {
                                            rfcVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        ru7Var.i2 = true;
                                        ru7Var.dismiss();
                                        rfc rfcVar2 = ru7Var.t2;
                                        if (rfcVar2 != null) {
                                            rfcVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!ru7Var.i2) {
                                        ru7Var.i2 = true;
                                        ru7Var.h2 = false;
                                        ru7Var.g2 = false;
                                        ru7Var.dismiss();
                                        Runnable runnable = ru7Var.q2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!ru7Var.j2) {
                                        ru7Var.j2 = true;
                                        d85 d85Var = ru7Var.s2;
                                        if (d85Var != null) {
                                            d85Var.run();
                                        }
                                    }
                                }
                            }
                            rfc rfcVar3 = ru7Var.r2;
                            if (rfcVar3 != null) {
                                rfcVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            t45 t45Var2 = (t45) obj;
                            ru7Var.g2 = false;
                            ru7Var.c2.setLoading(false);
                            if (t45Var2 != null && !ru7Var.i2 && !ru7Var.J) {
                                ru7Var.d2 = t45Var2;
                                ru7Var.x2 = true;
                                ru7Var.b1();
                                ru7Var.x2 = false;
                                break;
                            }
                            break;
                    }
                }
            }, new nu7(this, (byte) 1));
            return;
        }
        Context context = getContext();
        int i = this.a;
        wqb wqbVar = this.J0;
        String a0 = nd6.a0(null, null, this.p2, c.r(j, false));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        String M0 = nd6.M0(2131742684, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = a0;
        alertDialog$Builder.g(nd6.M0(2131742682, null), null);
        alertDialog$Builder.j(nd6.M0(2131742589, null), new cg(context, i, wqbVar, (byte) 11));
        alertDialog$Builder.o();
    }

    public final void c1() {
        nu7 nu7Var = this.o2;
        hm.r(nu7Var);
        int i = this.m2;
        if (i <= 0) {
            return;
        }
        hm.d3(nu7Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void d1(Runnable runnable, rfc rfcVar, rfc rfcVar2) {
        this.q2 = runnable;
        this.r2 = rfcVar;
        this.t2 = rfcVar2;
    }

    @Override // my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        if (this.h2 && !this.i2) {
            this.i2 = true;
            this.h2 = false;
            Runnable runnable = this.q2;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.k2 = false;
        hm.r(this.l2);
        hm.r(this.o2);
        Runnable runnable2 = this.e2;
        if (runnable2 != null) {
            runnable2.run();
            this.e2 = null;
        }
        super.dismiss();
    }

    public final void e1(String str) {
        this.c2.i(str, false, true);
    }

    public final void f1(t45 t45Var) {
        this.d2 = t45Var;
        Runnable runnable = this.e2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int L = hm.L(140.0f);
        TextView textView = this.a2;
        spannableStringBuilder.setSpan(new xc6(L, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.f2 = 0L;
        this.e2 = this.V1.k(t45Var, new iv4((Object) this, (byte) 22));
    }

    public final void g1(CharSequence charSequence) {
        n86 n86Var = this.Z1;
        n86Var.setText(charSequence);
        n86Var.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public final void h1(CharSequence charSequence, String str) {
        this.W1.setText(str);
        setTitle(str);
        n86 n86Var = this.X1;
        n86Var.setText(charSequence);
        n86Var.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    @Override // my0, bh0
    public final d41 j() {
        return new d41(this.v2, this.J0);
    }
}
