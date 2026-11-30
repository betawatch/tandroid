// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class u8 extends e {
    public z66 E;
    public final int[] F;
    public int G;
    public boolean H;
    public m49 a;
    public GradientDrawable b;
    public t8 c;
    public TextView d;
    public TextView e;
    public TextView f;
    public LinearLayout h;
    public final TextView[] n;
    public TextView r;
    public int[] s;
    public final byte w;
    public boolean x;
    public d44 y;

    /* JADX WARN: Multi-variable type inference failed */
    public u8(int i) {
        super(null);
        this.n = new TextView[6];
        this.F = new int[2];
        this.w = i;
    }

    public final void c0() {
        int i = pqb.Fi;
        int themedColor = getThemedColor(i);
        int themedColor2 = getThemedColor(pqb.Gi);
        boolean z = this.H;
        int[] iArr = this.F;
        if (!z || iArr[0] != themedColor || iArr[1] != themedColor2) {
            iArr[0] = themedColor;
            iArr[1] = themedColor2;
            this.H = true;
            this.b.setColors(iArr);
        }
        this.c.setTextColor(pqb.w0(null, pqb.Ji, false));
        int w0 = pqb.w0(null, pqb.Hi, false);
        if (this.c.getBackground() == null) {
            t8 t8Var = this.c;
            int M = gl.M(24.0f);
            t8Var.setBackground(pqb.i0(M, M, M, M, 0, w0, w0));
        } else if (w0 != this.G) {
            pqb.F1(this.c.getBackground(), w0, true);
        }
        this.G = w0;
        int[] iArr2 = this.s;
        if (iArr2 == null || this.a == null) {
            return;
        }
        iArr2[0] = 3355443;
        iArr2[1] = pqb.w0(null, pqb.G6, false);
        int[] iArr3 = this.s;
        iArr3[2] = 16777215;
        int i2 = pqb.d6;
        iArr3[3] = pqb.w0(null, i2, false);
        int[] iArr4 = this.s;
        iArr4[4] = 5285866;
        iArr4[5] = pqb.w0(null, i, false);
        int[] iArr5 = this.s;
        iArr5[6] = 2170912;
        iArr5[7] = pqb.w0(null, i2, false);
        m49 m49Var = this.a;
        int[] iArr6 = this.s;
        j49 j49Var = m49Var.b;
        if (j49Var != null) {
            j49Var.n = iArr6;
            j49Var.B();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        float f;
        float f2;
        float f3;
        a aVar = this.actionBar;
        int i = 3;
        final byte b = 1;
        final byte b2 = 0;
        if (aVar != null) {
            nrb.h(pqb.d6, null, aVar);
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            nrb.l(this.actionBar, 1, pqb.v8, null);
            nrb.l(this.actionBar, 3, pqb.t8, null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setActionBarMenuOnItemClick(new r8(this, b2));
        }
        s8 s8Var = new s8(this, context, b2);
        this.fragmentView = s8Var;
        nrb.h(pqb.d6, null, s8Var);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        viewGroup.setOnTouchListener(new p8((byte) 0));
        a aVar2 = this.actionBar;
        if (aVar2 != null) {
            viewGroup.addView(aVar2);
        }
        m49 m49Var = new m49(context);
        this.a = m49Var;
        viewGroup.addView(m49Var);
        TextView textView = new TextView(context);
        this.e = textView;
        int i2 = pqb.G6;
        nrb.X(textView, i2, null);
        this.e.setGravity(1);
        this.e.setPadding(gl.M(32.0f), 0, gl.M(32.0f), 0);
        this.e.setTextSize(1, 24.0f);
        viewGroup.addView(this.e);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        byte b3 = this.w;
        if (b3 == 3) {
            i2 = pqb.Fi;
        }
        nrb.X(textView2, i2, null);
        this.d.setGravity(1);
        float f4 = 15.0f;
        this.d.setTextSize(1, 15.0f);
        this.d.setSingleLine(true);
        this.d.setEllipsize(TextUtils.TruncateAt.END);
        this.d.setPadding(gl.M(32.0f), 0, gl.M(32.0f), 0);
        this.d.setVisibility(8);
        viewGroup.addView(this.d);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        nrb.X(textView3, pqb.D6, null);
        this.f.setGravity(1);
        this.f.setLineSpacing(gl.M(2.0f), 1.0f);
        this.f.setTextSize(1, 15.0f);
        if (b3 == 6 || b3 == 3) {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(gl.M(48.0f), 0, gl.M(48.0f), 0);
        } else {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(gl.M(32.0f), 0, gl.M(32.0f), 0);
        }
        viewGroup.addView(this.f);
        int i3 = 2;
        int i4 = 5;
        if (b3 == 5) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.h = linearLayout;
            linearLayout.setOrientation(1);
            f3 = 2.0f;
            this.h.setPadding(gl.M(f2), 0, gl.M(f2), 0);
            this.h.setGravity(sc6.a0 ? 5 : 3);
            viewGroup.addView(this.h);
            int i5 = 0;
            while (i5 < i) {
                LinearLayout j = ck9.j(context, 0);
                this.h.addView(j, que.k(0.0f, 0.0f, 0.0f, i5 != i3 ? 7.0f : 0.0f, -2, -2));
                int i6 = i5 << 1;
                TextView textView4 = new TextView(context);
                TextView[] textViewArr = this.n;
                textViewArr[i6] = textView4;
                int i7 = pqb.G6;
                nrb.X(textView4, i7, null);
                textViewArr[i6].setGravity(sc6.a0 ? i4 : 3);
                textViewArr[i6].setTextSize(1, f4);
                int i8 = i5 + 1;
                textViewArr[i6].setText(String.format(sc6.a0 ? ".%d" : "%d.", Integer.valueOf(i8)));
                textViewArr[i6].setTypeface(gl.o());
                int i9 = i6 + 1;
                TextView textView5 = new TextView(context);
                textViewArr[i9] = textView5;
                nrb.X(textView5, i7, null);
                textViewArr[i9].setGravity(sc6.a0 ? 5 : 3);
                textViewArr[i9].setTextSize(1, f4);
                if (i5 == 0) {
                    nrb.G(textViewArr[i9], pqb.J6, null);
                    nrb.C(textViewArr[i9], pqb.K6, null);
                    String M0 = sc6.M0(2131753877, null);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                        textViewArr[i9].setMovementMethod(new cl(b2));
                        spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                        spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new xac(sc6.M0(2131753878, null), (hpb) null), indexOf, lastIndexOf - 1, 33);
                    }
                    textViewArr[i9].setText(spannableStringBuilder);
                } else if (i5 == 1) {
                    textViewArr[i9].setText(sc6.M0(2131753876, null));
                } else {
                    textViewArr[i9].setText(sc6.M0(2131753875, null));
                }
                if (sc6.a0) {
                    j.setGravity(5);
                    j.addView(textViewArr[i9], que.l(1.0f, 0, -2));
                    j.addView(textViewArr[i6], que.k(4.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                } else {
                    j.addView(textViewArr[i6], que.k(0.0f, 0.0f, 4.0f, 0.0f, -2, -2));
                    j.addView(textViewArr[i9], que.o(-2, -2));
                }
                i5 = i8;
                i = 3;
                f4 = 15.0f;
                i3 = 2;
                i4 = 5;
            }
            this.f.setVisibility(8);
        } else {
            f3 = 2.0f;
        }
        TextView textView6 = new TextView(context);
        this.r = textView6;
        nrb.X(textView6, pqb.D6, null);
        this.r.setGravity(1);
        this.r.setLineSpacing(gl.M(f3), 1.0f);
        this.r.setTextSize(1, 13.0f);
        this.r.setVisibility(8);
        this.r.setPadding(gl.M(f), 0, gl.M(f), 0);
        viewGroup.addView(this.r);
        this.b = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        t8 t8Var = new t8(this, context);
        this.c = t8Var;
        g1f.b(t8Var, 0.02f, 1.2f);
        this.c.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        this.c.setGravity(17);
        nrb.X(this.c, pqb.Ji, null);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(gl.o());
        t8 t8Var2 = this.c;
        int M = gl.M(f2);
        int i10 = pqb.Hi;
        int w0 = pqb.w0(null, i10, false);
        nrb.R(t8Var2, pqb.i0(M, M, M, M, 0, w0, w0), null, nrb.M(i10), null);
        viewGroup.addView(this.c);
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: q8
            public final /* synthetic */ u8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                u8 u8Var = this.b;
                switch (b4) {
                    case 0:
                        if (u8Var.getParentActivity() != null) {
                            byte b5 = u8Var.w;
                            if (b5 == 0) {
                                u8Var.presentFragment(new ii1(uv6.j(0, "step")), true);
                                break;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u8Var.getParentActivity());
                                alertDialog$Builder.a.S = sc6.M0(2131747006, null);
                                alertDialog$Builder.a.U = sc6.M0(2131747008, null);
                                alertDialog$Builder.j(sc6.M0(2131752525, null), new o8(u8Var, (byte) 1));
                                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                u8Var.showDialog(alertDialog$Builder.a);
                                break;
                            } else if (b5 == 5) {
                                if (u8Var.getParentActivity() != null) {
                                    if (u8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                        na1.h0(u8Var.getParentActivity(), 1, new wbd(u8Var, (byte) 3));
                                        break;
                                    } else {
                                        u8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                        break;
                                    }
                                }
                            } else if (b5 == 6) {
                                u8Var.presentFragment(new PasscodeActivity(1), true);
                                z66 z66Var = u8Var.E;
                                if (z66Var != null) {
                                    gl.d3(z66Var);
                                    u8Var.E = null;
                                    break;
                                }
                            }
                        }
                        break;
                    case 1:
                        if (!u8Var.a.getAnimatedDrawable().l0) {
                            u8Var.a.getAnimatedDrawable().I(0, false, false);
                            u8Var.a.d();
                            break;
                        }
                        break;
                    case 2:
                        if (!u8Var.a.getAnimatedDrawable().l0) {
                            u8Var.a.getAnimatedDrawable().I(0, false, false);
                            u8Var.a.d();
                            break;
                        }
                        break;
                    default:
                        ((ActionBarLayout) u8Var.getParentLayout()).j(true, false);
                        break;
                }
            }
        });
        if (b3 == 0) {
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(R.raw.channel_create, ep7.d3, ep7.d3, null);
            this.e.setText(sc6.M0(2131752435, null));
            this.f.setText(sc6.M0(2131752436, null));
            this.c.setText(sc6.M0(2131752437, null));
            this.a.d();
            this.x = true;
        } else if (b3 == 3) {
            this.d.setVisibility(0);
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(R.raw.utyan_change_number, ep7.d3, ep7.d3, null);
            final byte b4 = 2;
            this.a.setOnClickListener(new View.OnClickListener(this) { // from class: q8
                public final /* synthetic */ u8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b4;
                    u8 u8Var = this.b;
                    switch (b42) {
                        case 0:
                            if (u8Var.getParentActivity() != null) {
                                byte b5 = u8Var.w;
                                if (b5 == 0) {
                                    u8Var.presentFragment(new ii1(uv6.j(0, "step")), true);
                                    break;
                                } else if (b5 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u8Var.getParentActivity());
                                    alertDialog$Builder.a.S = sc6.M0(2131747006, null);
                                    alertDialog$Builder.a.U = sc6.M0(2131747008, null);
                                    alertDialog$Builder.j(sc6.M0(2131752525, null), new o8(u8Var, (byte) 1));
                                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                    u8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b5 == 5) {
                                    if (u8Var.getParentActivity() != null) {
                                        if (u8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            na1.h0(u8Var.getParentActivity(), 1, new wbd(u8Var, (byte) 3));
                                            break;
                                        } else {
                                            u8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b5 == 6) {
                                    u8Var.presentFragment(new PasscodeActivity(1), true);
                                    z66 z66Var = u8Var.E;
                                    if (z66Var != null) {
                                        gl.d3(z66Var);
                                        u8Var.E = null;
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1:
                            if (!u8Var.a.getAnimatedDrawable().l0) {
                                u8Var.a.getAnimatedDrawable().I(0, false, false);
                                u8Var.a.d();
                                break;
                            }
                            break;
                        case 2:
                            if (!u8Var.a.getAnimatedDrawable().l0) {
                                u8Var.a.getAnimatedDrawable().I(0, false, false);
                                u8Var.a.d();
                                break;
                            }
                            break;
                        default:
                            ((ActionBarLayout) u8Var.getParentLayout()).j(true, false);
                            break;
                    }
                }
            });
            pdc userConfig = getUserConfig();
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(userConfig.n));
            if (X1 == null) {
                X1 = userConfig.f();
            }
            if (X1 != null) {
                this.d.setText(sc6.a0("PhoneNumberKeepButton", null, 2131747003, mqb.k(new StringBuilder("+"), X1.phone, d98.f())));
            }
            final byte b5 = 3;
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: q8
                public final /* synthetic */ u8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b5;
                    u8 u8Var = this.b;
                    switch (b42) {
                        case 0:
                            if (u8Var.getParentActivity() != null) {
                                byte b52 = u8Var.w;
                                if (b52 == 0) {
                                    u8Var.presentFragment(new ii1(uv6.j(0, "step")), true);
                                    break;
                                } else if (b52 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u8Var.getParentActivity());
                                    alertDialog$Builder.a.S = sc6.M0(2131747006, null);
                                    alertDialog$Builder.a.U = sc6.M0(2131747008, null);
                                    alertDialog$Builder.j(sc6.M0(2131752525, null), new o8(u8Var, (byte) 1));
                                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                    u8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b52 == 5) {
                                    if (u8Var.getParentActivity() != null) {
                                        if (u8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            na1.h0(u8Var.getParentActivity(), 1, new wbd(u8Var, (byte) 3));
                                            break;
                                        } else {
                                            u8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b52 == 6) {
                                    u8Var.presentFragment(new PasscodeActivity(1), true);
                                    z66 z66Var = u8Var.E;
                                    if (z66Var != null) {
                                        gl.d3(z66Var);
                                        u8Var.E = null;
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1:
                            if (!u8Var.a.getAnimatedDrawable().l0) {
                                u8Var.a.getAnimatedDrawable().I(0, false, false);
                                u8Var.a.d();
                                break;
                            }
                            break;
                        case 2:
                            if (!u8Var.a.getAnimatedDrawable().l0) {
                                u8Var.a.getAnimatedDrawable().I(0, false, false);
                                u8Var.a.d();
                                break;
                            }
                            break;
                        default:
                            ((ActionBarLayout) u8Var.getParentLayout()).j(true, false);
                            break;
                    }
                }
            });
            this.e.setText(sc6.M0(2131747007, null));
            this.f.setText(gl.T2(sc6.M0(2131747004, null)));
            this.c.setText(sc6.M0(2131747007, null));
            this.a.d();
            this.x = true;
        } else if (b3 == 5) {
            int[] iArr = new int[8];
            this.s = iArr;
            this.a.f(R.raw.qr_login, ep7.E5, ep7.E5, iArr);
            this.a.setScaleType(ImageView.ScaleType.CENTER);
            this.e.setText(sc6.M0(2131753879, null));
            this.c.setText(sc6.M0(2131753870, null));
            this.a.d();
        } else if (b3 == 6) {
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(R.raw.utyan_passcode, ep7.d3, ep7.d3, null);
            this.a.setFocusable(false);
            this.a.setOnClickListener(new View.OnClickListener(this) { // from class: q8
                public final /* synthetic */ u8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b;
                    u8 u8Var = this.b;
                    switch (b42) {
                        case 0:
                            if (u8Var.getParentActivity() != null) {
                                byte b52 = u8Var.w;
                                if (b52 == 0) {
                                    u8Var.presentFragment(new ii1(uv6.j(0, "step")), true);
                                    break;
                                } else if (b52 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u8Var.getParentActivity());
                                    alertDialog$Builder.a.S = sc6.M0(2131747006, null);
                                    alertDialog$Builder.a.U = sc6.M0(2131747008, null);
                                    alertDialog$Builder.j(sc6.M0(2131752525, null), new o8(u8Var, (byte) 1));
                                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                    u8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b52 == 5) {
                                    if (u8Var.getParentActivity() != null) {
                                        if (u8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            na1.h0(u8Var.getParentActivity(), 1, new wbd(u8Var, (byte) 3));
                                            break;
                                        } else {
                                            u8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b52 == 6) {
                                    u8Var.presentFragment(new PasscodeActivity(1), true);
                                    z66 z66Var = u8Var.E;
                                    if (z66Var != null) {
                                        gl.d3(z66Var);
                                        u8Var.E = null;
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1:
                            if (!u8Var.a.getAnimatedDrawable().l0) {
                                u8Var.a.getAnimatedDrawable().I(0, false, false);
                                u8Var.a.d();
                                break;
                            }
                            break;
                        case 2:
                            if (!u8Var.a.getAnimatedDrawable().l0) {
                                u8Var.a.getAnimatedDrawable().I(0, false, false);
                                u8Var.a.d();
                                break;
                            }
                            break;
                        default:
                            ((ActionBarLayout) u8Var.getParentLayout()).j(true, false);
                            break;
                    }
                }
            });
            this.e.setText(sc6.M0(2131747376, null));
            this.f.setText(sc6.M0(2131752515, null));
            this.c.setText(sc6.M0(2131751112, null));
            this.a.d();
            this.x = true;
        }
        if (this.x) {
            this.c.setPadding(gl.M(34.0f), gl.M(8.0f), gl.M(34.0f), gl.M(8.0f));
            this.c.setTextSize(1, 15.0f);
        }
        c0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        TextView[] textViewArr = this.n;
        TextView textView = textViewArr[0];
        int i = pqb.G6;
        arrayList.add(new prb(textView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(textViewArr[1], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(textViewArr[1], 2, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.J6));
        arrayList.add(new prb(textViewArr[2], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(textViewArr[3], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(textViewArr[4], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(textViewArr[5], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return en2.h(pqb.w0(null, pqb.d6, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() == null || i != 34) {
            return;
        }
        byte b = 0;
        if (iArr.length > 0 && iArr[0] == 0) {
            na1.h0(getParentActivity(), 1, new wbd((Object) this, (byte) 3));
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.U = gl.T2(sc6.M0(2131746222, null));
        alertDialog$Builder.j(sc6.M0(2131747019, null), new o8(this, b));
        alertDialog$Builder.g(sc6.M0(2131751729, null), null);
        int i2 = pqb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, pqb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        c0();
    }
}
