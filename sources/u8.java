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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class u8 extends e {
    public a96 E;
    public final int[] F;
    public int G;
    public boolean H;
    public u69 a;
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
    public d54 y;

    /* JADX WARN: Multi-variable type inference failed */
    public u8(int i) {
        super(null);
        this.n = new TextView[6];
        this.F = new int[2];
        this.w = i;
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
            aub.h(ctb.d6, null, aVar);
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            aub.l(this.actionBar, 1, ctb.v8, null);
            aub.l(this.actionBar, 3, ctb.t8, null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setActionBarMenuOnItemClick(new r8(this, b2));
        }
        s8 s8Var = new s8(this, context, b2);
        this.fragmentView = s8Var;
        aub.h(ctb.d6, null, s8Var);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        viewGroup.setOnTouchListener(new p8((byte) 0));
        a aVar2 = this.actionBar;
        if (aVar2 != null) {
            viewGroup.addView(aVar2);
        }
        u69 u69Var = new u69(context);
        this.a = u69Var;
        viewGroup.addView(u69Var);
        TextView textView = new TextView(context);
        this.e = textView;
        int i2 = ctb.G6;
        aub.X(textView, i2, null);
        this.e.setGravity(1);
        this.e.setPadding(gl.M(32.0f), 0, gl.M(32.0f), 0);
        this.e.setTextSize(1, 24.0f);
        viewGroup.addView(this.e);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        byte b3 = this.w;
        if (b3 == 3) {
            i2 = ctb.Fi;
        }
        aub.X(textView2, i2, null);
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
        aub.X(textView3, ctb.D6, null);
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
            this.h.setGravity(ve6.a0 ? 5 : 3);
            viewGroup.addView(this.h);
            int i5 = 0;
            while (i5 < i) {
                LinearLayout i6 = mm9.i(context, 0);
                this.h.addView(i6, uxe.k(0.0f, 0.0f, 0.0f, i5 != i3 ? 7.0f : 0.0f, -2, -2));
                int i7 = i5 << 1;
                TextView textView4 = new TextView(context);
                TextView[] textViewArr = this.n;
                textViewArr[i7] = textView4;
                int i8 = ctb.G6;
                aub.X(textView4, i8, null);
                textViewArr[i7].setGravity(ve6.a0 ? i4 : 3);
                textViewArr[i7].setTextSize(1, f4);
                int i9 = i5 + 1;
                textViewArr[i7].setText(String.format(ve6.a0 ? ".%d" : "%d.", Integer.valueOf(i9)));
                textViewArr[i7].setTypeface(gl.o());
                int i10 = i7 + 1;
                TextView textView5 = new TextView(context);
                textViewArr[i10] = textView5;
                aub.X(textView5, i8, null);
                textViewArr[i10].setGravity(ve6.a0 ? 5 : 3);
                textViewArr[i10].setTextSize(1, f4);
                if (i5 == 0) {
                    aub.G(textViewArr[i10], ctb.J6, null);
                    aub.C(textViewArr[i10], ctb.K6, null);
                    String M0 = ve6.M0(2131753877, null);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                        textViewArr[i10].setMovementMethod(new cl(b2));
                        spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                        spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new jdc(ve6.M0(2131753878, null), (urb) null), indexOf, lastIndexOf - 1, 33);
                    }
                    textViewArr[i10].setText(spannableStringBuilder);
                } else if (i5 == 1) {
                    textViewArr[i10].setText(ve6.M0(2131753876, null));
                } else {
                    textViewArr[i10].setText(ve6.M0(2131753875, null));
                }
                if (ve6.a0) {
                    i6.setGravity(5);
                    i6.addView(textViewArr[i10], uxe.l(1.0f, 0, -2));
                    i6.addView(textViewArr[i7], uxe.k(4.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                } else {
                    i6.addView(textViewArr[i7], uxe.k(0.0f, 0.0f, 4.0f, 0.0f, -2, -2));
                    i6.addView(textViewArr[i10], uxe.o(-2, -2));
                }
                i5 = i9;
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
        aub.X(textView6, ctb.D6, null);
        this.r.setGravity(1);
        this.r.setLineSpacing(gl.M(f3), 1.0f);
        this.r.setTextSize(1, 13.0f);
        this.r.setVisibility(8);
        this.r.setPadding(gl.M(f), 0, gl.M(f), 0);
        viewGroup.addView(this.r);
        this.b = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        t8 t8Var = new t8(this, context);
        this.c = t8Var;
        f4f.b(t8Var, 0.02f, 1.2f);
        this.c.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        this.c.setGravity(17);
        aub.X(this.c, ctb.Ji, null);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(gl.o());
        t8 t8Var2 = this.c;
        int M = gl.M(f2);
        int i11 = ctb.Hi;
        int w0 = ctb.w0(null, i11, false);
        aub.R(t8Var2, ctb.i0(M, M, M, M, 0, w0, w0), null, aub.M(i11), null);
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
                                u8Var.presentFragment(new ui1(sw6.j(0, "step")), true);
                                break;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u8Var.getParentActivity());
                                alertDialog$Builder.a.S = ve6.M0(2131747006, null);
                                alertDialog$Builder.a.U = ve6.M0(2131747008, null);
                                alertDialog$Builder.j(ve6.M0(2131752525, null), new o8(u8Var, (byte) 1));
                                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                                u8Var.showDialog(alertDialog$Builder.a);
                                break;
                            } else if (b5 == 5) {
                                if (u8Var.getParentActivity() != null) {
                                    if (u8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                        za1.i0(u8Var.getParentActivity(), 1, new red(u8Var));
                                        break;
                                    } else {
                                        u8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                        break;
                                    }
                                }
                            } else if (b5 == 6) {
                                u8Var.presentFragment(new PasscodeActivity(1), true);
                                a96 a96Var = u8Var.E;
                                if (a96Var != null) {
                                    gl.d3(a96Var);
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
            this.a.f(R.raw.channel_create, nr7.d3, nr7.d3, null);
            this.e.setText(ve6.M0(2131752435, null));
            this.f.setText(ve6.M0(2131752436, null));
            this.c.setText(ve6.M0(2131752437, null));
            this.a.d();
            this.x = true;
        } else if (b3 == 3) {
            this.d.setVisibility(0);
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(R.raw.utyan_change_number, nr7.d3, nr7.d3, null);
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
                                    u8Var.presentFragment(new ui1(sw6.j(0, "step")), true);
                                    break;
                                } else if (b5 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u8Var.getParentActivity());
                                    alertDialog$Builder.a.S = ve6.M0(2131747006, null);
                                    alertDialog$Builder.a.U = ve6.M0(2131747008, null);
                                    alertDialog$Builder.j(ve6.M0(2131752525, null), new o8(u8Var, (byte) 1));
                                    alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                                    u8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b5 == 5) {
                                    if (u8Var.getParentActivity() != null) {
                                        if (u8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            za1.i0(u8Var.getParentActivity(), 1, new red(u8Var));
                                            break;
                                        } else {
                                            u8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b5 == 6) {
                                    u8Var.presentFragment(new PasscodeActivity(1), true);
                                    a96 a96Var = u8Var.E;
                                    if (a96Var != null) {
                                        gl.d3(a96Var);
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
            bgc userConfig = getUserConfig();
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(userConfig.n));
            if (X1 == null) {
                X1 = userConfig.f();
            }
            if (X1 != null) {
                this.d.setText(ve6.a0("PhoneNumberKeepButton", null, 2131747003, nsb.l(new StringBuilder("+"), X1.phone, ob8.f())));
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
                                    u8Var.presentFragment(new ui1(sw6.j(0, "step")), true);
                                    break;
                                } else if (b52 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u8Var.getParentActivity());
                                    alertDialog$Builder.a.S = ve6.M0(2131747006, null);
                                    alertDialog$Builder.a.U = ve6.M0(2131747008, null);
                                    alertDialog$Builder.j(ve6.M0(2131752525, null), new o8(u8Var, (byte) 1));
                                    alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                                    u8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b52 == 5) {
                                    if (u8Var.getParentActivity() != null) {
                                        if (u8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            za1.i0(u8Var.getParentActivity(), 1, new red(u8Var));
                                            break;
                                        } else {
                                            u8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b52 == 6) {
                                    u8Var.presentFragment(new PasscodeActivity(1), true);
                                    a96 a96Var = u8Var.E;
                                    if (a96Var != null) {
                                        gl.d3(a96Var);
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
            this.e.setText(ve6.M0(2131747007, null));
            this.f.setText(gl.T2(ve6.M0(2131747004, null)));
            this.c.setText(ve6.M0(2131747007, null));
            this.a.d();
            this.x = true;
        } else if (b3 == 5) {
            int[] iArr = new int[8];
            this.s = iArr;
            this.a.f(R.raw.qr_login, nr7.E5, nr7.E5, iArr);
            this.a.setScaleType(ImageView.ScaleType.CENTER);
            this.e.setText(ve6.M0(2131753879, null));
            this.c.setText(ve6.M0(2131753870, null));
            this.a.d();
        } else if (b3 == 6) {
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(R.raw.utyan_passcode, nr7.d3, nr7.d3, null);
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
                                    u8Var.presentFragment(new ui1(sw6.j(0, "step")), true);
                                    break;
                                } else if (b52 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u8Var.getParentActivity());
                                    alertDialog$Builder.a.S = ve6.M0(2131747006, null);
                                    alertDialog$Builder.a.U = ve6.M0(2131747008, null);
                                    alertDialog$Builder.j(ve6.M0(2131752525, null), new o8(u8Var, (byte) 1));
                                    alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                                    u8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b52 == 5) {
                                    if (u8Var.getParentActivity() != null) {
                                        if (u8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            za1.i0(u8Var.getParentActivity(), 1, new red(u8Var));
                                            break;
                                        } else {
                                            u8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b52 == 6) {
                                    u8Var.presentFragment(new PasscodeActivity(1), true);
                                    a96 a96Var = u8Var.E;
                                    if (a96Var != null) {
                                        gl.d3(a96Var);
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
            this.e.setText(ve6.M0(2131747376, null));
            this.f.setText(ve6.M0(2131752515, null));
            this.c.setText(ve6.M0(2131751112, null));
            this.a.d();
            this.x = true;
        }
        if (this.x) {
            this.c.setPadding(gl.M(34.0f), gl.M(8.0f), gl.M(34.0f), gl.M(8.0f));
            this.c.setTextSize(1, 15.0f);
        }
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        int i = ctb.Fi;
        int themedColor = getThemedColor(i);
        int themedColor2 = getThemedColor(ctb.Gi);
        boolean z = this.H;
        int[] iArr = this.F;
        if (!z || iArr[0] != themedColor || iArr[1] != themedColor2) {
            iArr[0] = themedColor;
            iArr[1] = themedColor2;
            this.H = true;
            this.b.setColors(iArr);
        }
        this.c.setTextColor(ctb.w0(null, ctb.Ji, false));
        int w0 = ctb.w0(null, ctb.Hi, false);
        if (this.c.getBackground() == null) {
            t8 t8Var = this.c;
            int M = gl.M(24.0f);
            t8Var.setBackground(ctb.i0(M, M, M, M, 0, w0, w0));
        } else if (w0 != this.G) {
            ctb.F1(this.c.getBackground(), w0, true);
        }
        this.G = w0;
        int[] iArr2 = this.s;
        if (iArr2 == null || this.a == null) {
            return;
        }
        iArr2[0] = 3355443;
        iArr2[1] = ctb.w0(null, ctb.G6, false);
        int[] iArr3 = this.s;
        iArr3[2] = 16777215;
        int i2 = ctb.d6;
        iArr3[3] = ctb.w0(null, i2, false);
        int[] iArr4 = this.s;
        iArr4[4] = 5285866;
        iArr4[5] = ctb.w0(null, i, false);
        int[] iArr5 = this.s;
        iArr5[6] = 2170912;
        iArr5[7] = ctb.w0(null, i2, false);
        u69 u69Var = this.a;
        int[] iArr6 = this.s;
        r69 r69Var = u69Var.b;
        if (r69Var != null) {
            r69Var.n = iArr6;
            r69Var.B();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        TextView[] textViewArr = this.n;
        TextView textView = textViewArr[0];
        int i = ctb.G6;
        arrayList.add(new cub(textView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(textViewArr[1], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(textViewArr[1], 2, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.J6));
        arrayList.add(new cub(textViewArr[2], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(textViewArr[3], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(textViewArr[4], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(textViewArr[5], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return yn2.h(ctb.w0(null, ctb.d6, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() == null || i != 34) {
            return;
        }
        byte b = 0;
        if (iArr.length > 0 && iArr[0] == 0) {
            za1.i0(getParentActivity(), 1, new red(this));
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.U = gl.T2(ve6.M0(2131746222, null));
        alertDialog$Builder.j(ve6.M0(2131747019, null), new o8(this, b));
        alertDialog$Builder.g(ve6.M0(2131751729, null), null);
        int i2 = ctb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, ctb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        d0();
    }
}
