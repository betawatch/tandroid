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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class f08 extends yy0 {
    public static final /* synthetic */ int u2 = 0;
    public final c R1;
    public final TextView S1;
    public final ic6 T1;
    public final urb U1;
    public final ic6 V1;
    public final TextView W1;
    public final l61 X1;
    public final l61 Y1;
    public f85 Z1;
    public Runnable a2;
    public long b2;
    public boolean c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;
    public boolean g2;
    public final b08 h2;
    public int i2;
    public lm6 j2;
    public final b08 k2;
    public int l2;
    public Runnable m2;
    public glc n2;
    public yb5 o2;
    public glc p2;
    public final ImageView q2;
    public final FrameLayout r2;
    public v08 s2;
    public boolean t2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [iwb, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v3 */
    public f08(Context context, int i, TL_stars.StarGift starGift, iwb iwbVar) {
        super(context, iwbVar);
        int i2;
        final ?? r12;
        ?? r13;
        Object obj;
        boolean z;
        final byte b = 0;
        this.h2 = new b08(this, (byte) 0);
        this.k2 = new b08(this, (byte) 2);
        this.l2 = 2131749560;
        this.a = i;
        this.R1 = c.D(i);
        G();
        this.O1.setLayoutParams(new uf9(-1, -2));
        this.q1 = 0.1f;
        float f = this.s0 / bm.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1.addView(frameLayout, k1f.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.q2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_close);
        lxb.s(imageView, nwb.m6, iwbVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(nwb.f0(nwb.w0(nwb.i6, iwbVar), 1, -1));
        imageView.setContentDescription(kh6.M0(2131751999, null));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: d08
            public final /* synthetic */ f08 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                f08 f08Var = this.b;
                switch (b2) {
                    case 0:
                        f08Var.dismiss();
                        break;
                    case 1:
                        if (!f08Var.c2) {
                            f08Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!f08Var.c2 && !f08Var.g2 && f08Var.Z1 != null) {
                            if (f08Var.a2 == null) {
                                f08Var.V0();
                                break;
                            } else {
                                f08Var.g2 = true;
                                f08Var.Y1.setLoading(true);
                                bm.g3(f08Var.h2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, k1f.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            e08 e08Var = new e08(i, iwbVar, context);
            if (s5b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            e08Var.h(starGift, false, false, false, z, false);
            e08Var.setImageSize(bm.M(90.0f));
            e08Var.K.setVisibility(8);
            frameLayout.addView(e08Var, k1f.d(dv7.E1, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i3 = nwb.G6;
        TextView b2 = n9f.b(context, 20.0f, i3, r12, r13);
        this.S1 = b2;
        b2.setGravity(17);
        this.O1.addView(b2, k1f.t(-1, -2, 17, 32, starGift == null ? 20 : 0, 32, 0));
        ic6 ic6Var = new ic6(context, iwbVar);
        this.T1 = ic6Var;
        ic6Var.setTextSize(r12, 15.0f);
        ic6Var.setGravity(17);
        lxb.X(ic6Var, i3, iwbVar);
        lxb.G(ic6Var, nwb.J6, iwbVar);
        this.O1.addView(ic6Var, k1f.t(-1, -2, 17, 32, 8, 32, 0));
        urb urbVar = new urb(context, iwbVar);
        this.U1 = urbVar;
        float f2 = f + 14.0f;
        this.O1.addView(urbVar, k1f.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        ic6 ic6Var2 = new ic6(context, iwbVar);
        this.V1 = ic6Var2;
        ic6Var2.setTextSize(r12, 15.0f);
        ic6Var2.setGravity(17);
        lxb.X(ic6Var2, i3, iwbVar);
        ic6Var2.setVisibility(i2);
        this.O1.addView(ic6Var2, k1f.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b3 = n9f.b(context, 14.0f, nwb.y6, false, r13);
        this.W1 = b3;
        b3.setGravity(17);
        this.O1.addView(b3, k1f.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        lxb.h(nwb.h5, iwbVar, frameLayout2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        l61 l61Var = new l61(iwbVar, context, false);
        this.X1 = l61Var;
        l61Var.f();
        l61Var.setBackground(nwb.b0(bm.M(24.0f), nwb.r1(0.07f, nwb.w0(i3, iwbVar))));
        l61Var.setTextColorKey(i3);
        l61Var.i(kh6.M0(2131752563, r13), false, r12);
        l61Var.setOnClickListener(new View.OnClickListener(this) { // from class: d08
            public final /* synthetic */ f08 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = r12;
                f08 f08Var = this.b;
                switch (b22) {
                    case 0:
                        f08Var.dismiss();
                        break;
                    case 1:
                        if (!f08Var.c2) {
                            f08Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!f08Var.c2 && !f08Var.g2 && f08Var.Z1 != null) {
                            if (f08Var.a2 == null) {
                                f08Var.V0();
                                break;
                            } else {
                                f08Var.g2 = true;
                                f08Var.Y1.setLoading(true);
                                bm.g3(f08Var.h2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(l61Var, k1f.m(1.0f, 0, 48, 0, 6, 0));
        l61 l61Var2 = new l61(iwbVar, context, r12);
        this.Y1 = l61Var2;
        l61Var2.f();
        l61Var2.i(kh6.M0(2131751775, r13), false, r12);
        final byte b4 = 2;
        l61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: d08
            public final /* synthetic */ f08 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b4;
                f08 f08Var = this.b;
                switch (b22) {
                    case 0:
                        f08Var.dismiss();
                        break;
                    case 1:
                        if (!f08Var.c2) {
                            f08Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!f08Var.c2 && !f08Var.g2 && f08Var.Z1 != null) {
                            if (f08Var.a2 == null) {
                                f08Var.V0();
                                break;
                            } else {
                                f08Var.g2 = true;
                                f08Var.Y1.setLoading(true);
                                bm.g3(f08Var.h2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(l61Var2, k1f.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout, k1f.d(-1, 48.0f, dv7.D1, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, k1f.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.r2 = frameLayout3;
        frameLayout3.setPadding(bm.M(6.0f) + this.s0, 0, bm.M(6.0f) + this.s0, 0);
        this.b.addView(frameLayout3, k1f.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        hf9 hf9Var = this.j1;
        hf9Var.setPadding(hf9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), bm.M(72.0f) + this.j1.getPaddingBottom());
    }

    public static boolean T0(Context context, int i, iwb iwbVar, long j, int i2) {
        if (c.D(i).A() >= j) {
            return true;
        }
        String a0 = kh6.a0(null, null, i2, c.r(j, false));
        HashMap hashMap = b18.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
        String M0 = kh6.M0(2131742649, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = a0;
        alertDialog$Builder.g(kh6.M0(2131742647, null), null);
        alertDialog$Builder.j(kh6.M0(2131742495, null), new wf(context, i, iwbVar, (byte) 11));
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
        lm6 lm6Var = this.j2;
        if (lm6Var != null) {
            lm6Var.run();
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
        v08 v08Var = this.s2;
        l61 l61Var = this.Y1;
        final byte b = 1;
        if (v08Var != null && !this.t2) {
            this.c2 = true;
            l61Var.setLoading(true);
            final byte b2 = 2;
            this.s2.a(new glc(this) { // from class: c08
                public final /* synthetic */ f08 b;

                {
                    this.b = this;
                }

                @Override // glc
                public final void a(Object obj) {
                    byte b3 = b2;
                    f08 f08Var = this.b;
                    switch (b3) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                f08Var.d2 = true;
                                break;
                            } else {
                                f08Var.c2 = false;
                                f08Var.Y1.setLoading(false);
                                if (f08Var.p2 != null && !c.N(str)) {
                                    f08Var.p2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (f08Var.d2) {
                                if (!bool.booleanValue()) {
                                    f08Var.d2 = false;
                                    f08Var.c2 = false;
                                    f08Var.Y1.setLoading(false);
                                    if (!f08Var.Z1.m) {
                                        glc glcVar = f08Var.p2;
                                        if (glcVar != null) {
                                            glcVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        f08Var.e2 = true;
                                        f08Var.dismiss();
                                        glc glcVar2 = f08Var.p2;
                                        if (glcVar2 != null) {
                                            glcVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!f08Var.e2) {
                                        f08Var.e2 = true;
                                        f08Var.d2 = false;
                                        f08Var.c2 = false;
                                        f08Var.dismiss();
                                        Runnable runnable = f08Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!f08Var.f2) {
                                        f08Var.f2 = true;
                                        yb5 yb5Var = f08Var.o2;
                                        if (yb5Var != null) {
                                            yb5Var.run();
                                        }
                                    }
                                }
                            }
                            glc glcVar3 = f08Var.n2;
                            if (glcVar3 != null) {
                                glcVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            f85 f85Var = (f85) obj;
                            f08Var.c2 = false;
                            f08Var.Y1.setLoading(false);
                            if (f85Var != null && !f08Var.e2 && !f08Var.I) {
                                f08Var.Z1 = f85Var;
                                f08Var.t2 = true;
                                f08Var.V0();
                                f08Var.t2 = false;
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        f85 f85Var = this.Z1.f;
        c cVar = this.R1;
        long j = (f85Var == null || !cVar.O()) ? this.Z1.b + this.b2 : this.Z1.f.b;
        final byte b3 = 0;
        if (cVar.A() >= j) {
            this.c2 = true;
            l61Var.setLoading(true);
            cVar.s0(this.Z1, new glc(this) { // from class: c08
                public final /* synthetic */ f08 b;

                {
                    this.b = this;
                }

                @Override // glc
                public final void a(Object obj) {
                    byte b32 = b3;
                    f08 f08Var = this.b;
                    switch (b32) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                f08Var.d2 = true;
                                break;
                            } else {
                                f08Var.c2 = false;
                                f08Var.Y1.setLoading(false);
                                if (f08Var.p2 != null && !c.N(str)) {
                                    f08Var.p2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (f08Var.d2) {
                                if (!bool.booleanValue()) {
                                    f08Var.d2 = false;
                                    f08Var.c2 = false;
                                    f08Var.Y1.setLoading(false);
                                    if (!f08Var.Z1.m) {
                                        glc glcVar = f08Var.p2;
                                        if (glcVar != null) {
                                            glcVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        f08Var.e2 = true;
                                        f08Var.dismiss();
                                        glc glcVar2 = f08Var.p2;
                                        if (glcVar2 != null) {
                                            glcVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!f08Var.e2) {
                                        f08Var.e2 = true;
                                        f08Var.d2 = false;
                                        f08Var.c2 = false;
                                        f08Var.dismiss();
                                        Runnable runnable = f08Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!f08Var.f2) {
                                        f08Var.f2 = true;
                                        yb5 yb5Var = f08Var.o2;
                                        if (yb5Var != null) {
                                            yb5Var.run();
                                        }
                                    }
                                }
                            }
                            glc glcVar3 = f08Var.n2;
                            if (glcVar3 != null) {
                                glcVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            f85 f85Var2 = (f85) obj;
                            f08Var.c2 = false;
                            f08Var.Y1.setLoading(false);
                            if (f85Var2 != null && !f08Var.e2 && !f08Var.I) {
                                f08Var.Z1 = f85Var2;
                                f08Var.t2 = true;
                                f08Var.V0();
                                f08Var.t2 = false;
                                break;
                            }
                            break;
                    }
                }
            }, new glc(this) { // from class: c08
                public final /* synthetic */ f08 b;

                {
                    this.b = this;
                }

                @Override // glc
                public final void a(Object obj) {
                    byte b32 = b;
                    f08 f08Var = this.b;
                    switch (b32) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                f08Var.d2 = true;
                                break;
                            } else {
                                f08Var.c2 = false;
                                f08Var.Y1.setLoading(false);
                                if (f08Var.p2 != null && !c.N(str)) {
                                    f08Var.p2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (f08Var.d2) {
                                if (!bool.booleanValue()) {
                                    f08Var.d2 = false;
                                    f08Var.c2 = false;
                                    f08Var.Y1.setLoading(false);
                                    if (!f08Var.Z1.m) {
                                        glc glcVar = f08Var.p2;
                                        if (glcVar != null) {
                                            glcVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        f08Var.e2 = true;
                                        f08Var.dismiss();
                                        glc glcVar2 = f08Var.p2;
                                        if (glcVar2 != null) {
                                            glcVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!f08Var.e2) {
                                        f08Var.e2 = true;
                                        f08Var.d2 = false;
                                        f08Var.c2 = false;
                                        f08Var.dismiss();
                                        Runnable runnable = f08Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!f08Var.f2) {
                                        f08Var.f2 = true;
                                        yb5 yb5Var = f08Var.o2;
                                        if (yb5Var != null) {
                                            yb5Var.run();
                                        }
                                    }
                                }
                            }
                            glc glcVar3 = f08Var.n2;
                            if (glcVar3 != null) {
                                glcVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            f85 f85Var2 = (f85) obj;
                            f08Var.c2 = false;
                            f08Var.Y1.setLoading(false);
                            if (f85Var2 != null && !f08Var.e2 && !f08Var.I) {
                                f08Var.Z1 = f85Var2;
                                f08Var.t2 = true;
                                f08Var.V0();
                                f08Var.t2 = false;
                                break;
                            }
                            break;
                    }
                }
            }, new b08(this, (byte) 1));
            return;
        }
        Context context = getContext();
        int i = this.a;
        iwb iwbVar = this.H0;
        String a0 = kh6.a0(null, null, this.l2, c.r(j, false));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
        String M0 = kh6.M0(2131742649, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = a0;
        alertDialog$Builder.g(kh6.M0(2131742647, null), null);
        alertDialog$Builder.j(kh6.M0(2131742495, null), new wf(context, i, iwbVar, (byte) 11));
        alertDialog$Builder.o();
    }

    public final void W0() {
        b08 b08Var = this.k2;
        bm.r(b08Var);
        int i = this.i2;
        if (i <= 0) {
            return;
        }
        bm.g3(b08Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void X0(Runnable runnable, glc glcVar, glc glcVar2) {
        this.m2 = runnable;
        this.n2 = glcVar;
        this.p2 = glcVar2;
    }

    public final void Y0(String str) {
        this.Y1.i(str, false, true);
    }

    public final void Z0(f85 f85Var) {
        this.Z1 = f85Var;
        Runnable runnable = this.a2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = bm.M(140.0f);
        TextView textView = this.W1;
        spannableStringBuilder.setSpan(new tg6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.b2 = 0L;
        this.a2 = this.R1.k(f85Var, new sx4((Object) this, (byte) 24));
    }

    public final void a1(CharSequence charSequence) {
        ic6 ic6Var = this.V1;
        ic6Var.setText(charSequence);
        ic6Var.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public final void b1(CharSequence charSequence, String str) {
        this.S1.setText(str);
        setTitle(str);
        ic6 ic6Var = this.T1;
        ic6Var.setText(charSequence);
        ic6Var.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, ih0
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

    @Override // vy0, ih0
    public final m41 j() {
        return new m41(this.r2, this.H0);
    }
}
