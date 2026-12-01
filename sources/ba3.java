// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ba3 extends ka {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ba3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        switch (this.d) {
            case 0:
                y93 y93Var = (y93) ((da3) this.e).k3.get(zc9Var.b());
                int i = y93Var.a;
                if (i != 5) {
                    if (i != 2 || y93Var.h == -1) {
                        break;
                    }
                }
                break;
            case 1:
                int i2 = zc9Var.f;
                if (i2 != 4 && i2 != 3 && i2 != 5) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // cc9
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((da3) obj).k3.size();
            case 1:
                return ((ub6) obj).s.size();
            default:
                return ((a99) obj).d.size();
        }
    }

    @Override // cc9
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((y93) ((da3) obj).k3.get(i)).a;
            case 1:
                ArrayList arrayList = ((ub6) obj).s;
                if (i < 0 || i >= arrayList.size()) {
                    return 2;
                }
                return ((ob6) arrayList.get(i)).a;
            default:
                return ((q89) ((a99) obj).d.get(i)).a;
        }
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        float f;
        byte b = this.d;
        Boolean bool = null;
        Object obj = this.e;
        switch (b) {
            case 0:
                da3 da3Var = (da3) obj;
                ArrayList arrayList = da3Var.k3;
                int b2 = zc9Var.b();
                View view = zc9Var.a;
                y93 y93Var = (y93) arrayList.get(b2);
                int i2 = zc9Var.f;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    if (i2 != 5) {
                                        if (i2 == 6) {
                                            ((ea3) view).setTop(true);
                                            break;
                                        }
                                    } else {
                                        ((xpb) view).k(y93Var.f.toString(), false);
                                        break;
                                    }
                                } else {
                                    ((li5) view).setText(y93Var.f);
                                    break;
                                }
                            } else {
                                ((nqb) view).setText(y93Var.f);
                                break;
                            }
                        } else {
                            w93 w93Var = (w93) view;
                            int i3 = y93Var.d;
                            int i4 = y93Var.e;
                            int i5 = y93Var.c;
                            CharSequence charSequence = y93Var.f;
                            String str = y93Var.g;
                            int i6 = i + 1;
                            boolean z = i6 < b() && ((y93) arrayList.get(i6)).a == i2;
                            ImageView imageView = w93Var.a;
                            if (i5 == 0) {
                                imageView.setVisibility(8);
                            } else {
                                imageView.setVisibility(0);
                                boolean o = etb.I.o();
                                w87 w87Var = new w87((byte) 1);
                                w87Var.b(i3, i4);
                                w87Var.b = o;
                                imageView.setBackground(w87Var);
                                imageView.setImageResource(i5);
                            }
                            w93Var.b.setText(charSequence);
                            w93Var.d.setText(str);
                            w93Var.e = z;
                            w93Var.setWillNotDraw(!z);
                            int i7 = y93Var.h;
                            if (i7 >= 0) {
                                ca3[] ca3VarArr = da3Var.o3;
                                if (i7 >= ca3VarArr.length || ca3VarArr[i7].c > 0) {
                                    bool = Boolean.valueOf(da3Var.q3[i7]);
                                }
                            }
                            ImageView imageView2 = w93Var.c;
                            if (bool != null) {
                                imageView2.setVisibility(0);
                                imageView2.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(360L).setInterpolator(q53.h).start();
                                break;
                            } else {
                                imageView2.setVisibility(8);
                                break;
                            }
                        }
                    } else {
                        ((fa3) view).a.setText(y93Var.f);
                        break;
                    }
                } else {
                    l61 l61Var = (l61) view;
                    if (da3Var.o3 != null) {
                        l61Var.e(da3Var.r3, da3Var.f3, da3Var.p3);
                    }
                    da3Var.f3 = false;
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = ((ub6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    ob6 ob6Var = (ob6) arrayList2.get(i);
                    int i8 = zc9Var.f;
                    View view2 = zc9Var.a;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (i8 != 3 && i8 != 4) {
                                    if (i8 == 5) {
                                        xpb xpbVar = (xpb) view2;
                                        if (ob6Var.f) {
                                            xpbVar.l(ob6Var.c, fg7.e1().getBoolean("view_animations", true), false);
                                            break;
                                        }
                                    }
                                } else {
                                    int i9 = i + 1;
                                    boolean z2 = i9 < arrayList2.size() && ((ob6) arrayList2.get(i9)).a != 2;
                                    tb6 tb6Var = (tb6) view2;
                                    Switch r2 = tb6Var.f;
                                    ImageView imageView3 = tb6Var.e;
                                    hn hnVar = tb6Var.d;
                                    ImageView imageView4 = tb6Var.a;
                                    wb wbVar = tb6Var.c;
                                    int i10 = ob6Var.a;
                                    String str2 = ob6Var.c;
                                    int i11 = ob6Var.e;
                                    qh2 qh2Var = tb6Var.h;
                                    if (i10 == 3) {
                                        qh2Var.setVisibility(8);
                                        imageView4.setVisibility(0);
                                        imageView4.setImageResource(ob6Var.d);
                                        wbVar.setText(str2);
                                        boolean z3 = Integer.bitCount(i11) > 1;
                                        tb6Var.w = z3;
                                        if (z3) {
                                            tb6Var.c(ob6Var, false);
                                            hnVar.setVisibility(0);
                                            imageView3.setVisibility(0);
                                        } else {
                                            hnVar.setVisibility(8);
                                            imageView3.setVisibility(8);
                                        }
                                        wbVar.setTranslationX(0.0f);
                                        r2.setVisibility(0);
                                        r2.c(mb6.e(i11), false);
                                        tb6Var.r = Integer.bitCount(i11) > 1;
                                    } else {
                                        qh2Var.setVisibility(0);
                                        qh2Var.a(mb6.e(i11), false);
                                        imageView4.setVisibility(8);
                                        r2.setVisibility(8);
                                        hnVar.setVisibility(8);
                                        imageView3.setVisibility(8);
                                        wbVar.setText(str2);
                                        wbVar.setTranslationX(gl.M(41.0f) * (ue6.a0 ? -2.2f : 1.0f));
                                        tb6Var.w = false;
                                        tb6Var.r = false;
                                    }
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tb6Var.b.getLayoutParams();
                                    if (ob6Var.a == 3) {
                                        f = (ue6.a0 ? 64 : 75) + 4;
                                    } else {
                                        f = 8.0f;
                                    }
                                    marginLayoutParams.rightMargin = gl.M(f);
                                    tb6Var.n = z2;
                                    tb6Var.setWillNotDraw((z2 || tb6Var.r) ? false : true);
                                    tb6Var.b(mb6.f(), false);
                                    break;
                                }
                            } else {
                                nqb nqbVar = (nqb) view2;
                                String str3 = ob6Var.c;
                                if (TextUtils.isEmpty(str3)) {
                                    nqbVar.setFixedSize(12);
                                } else {
                                    nqbVar.setFixedSize(0);
                                }
                                nqbVar.setText(str3);
                                nqbVar.setContentDescription(str3);
                                nqbVar.setBackground(null);
                                break;
                            }
                        } else {
                            ((sb6) view2).a();
                            break;
                        }
                    } else {
                        ((li5) view2).setText(ob6Var.c);
                        break;
                    }
                }
                break;
            default:
                int i12 = zc9Var.f;
                if (i12 == 0 || i12 == 3) {
                    y89 y89Var = (y89) zc9Var.a;
                    y89Var.setScaleX(1.0f);
                    y89Var.setScaleY(1.0f);
                    y89Var.d(i, ((q89) ((a99) obj).d.get(i)).c);
                    break;
                }
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.d;
        Object obj = this.e;
        View view3 = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                da3 da3Var = (da3) obj;
                atb atbVar = da3Var.o2;
                if (i == 0) {
                    Context context = da3Var.getContext();
                    int[] iArr = ga3.s;
                    aa3 aa3Var = new aa3(this, context, iArr.length, iArr, ga3.w);
                    da3Var.v3 = aa3Var;
                    aa3Var.setInterceptTouch(false);
                    View view4 = da3Var.v3;
                    view4.setTag(-33024);
                    view = view4;
                } else if (i == 1) {
                    Context context2 = da3Var.getContext();
                    fa3 fa3Var = new fa3(context2);
                    TextView textView = new TextView(context2);
                    fa3Var.a = textView;
                    textView.setGravity(17);
                    textView.setTextSize(1, 13.0f);
                    cub.X(textView, etb.y6, null);
                    fa3Var.addView(textView, vxe.d(-1, -2.0f, or7.D1, 24.0f, 0.0f, 24.0f, 14.0f));
                    fa3Var.setTag(-33024);
                    view = fa3Var;
                } else if (i == 3) {
                    view = new nqb(da3Var.getContext());
                } else if (i == 4) {
                    View li5Var = new li5(da3Var.getContext());
                    cub.h(etb.d6, atbVar, li5Var);
                    view = li5Var;
                } else if (i != 5) {
                    byte b4 = 6;
                    if (i == 6) {
                        ea3 ea3Var = new ea3(da3Var.getContext());
                        ea3Var.a = new Path();
                        Paint paint = new Paint(1);
                        ea3Var.b = paint;
                        ea3Var.c = true;
                        paint.setShadowLayer(gl.M(1.0f), 0.0f, gl.M(-0.66f), 251658240);
                        paint.setColor(etb.w0(null, etb.d6, false));
                        view = ea3Var;
                    } else if (i != 7) {
                        view = new w93(da3Var.w3, da3Var.getContext());
                    } else {
                        View u72Var = new u72(da3Var.getContext(), b4);
                        int i2 = etb.d6;
                        int i3 = da3.x3;
                        cub.h(i2, da3Var.o2, u72Var);
                        view = u72Var;
                    }
                } else {
                    xpb xpbVar = new xpb(da3Var.getContext());
                    cub.W(xpbVar.getTextView(), etb.p7, atbVar);
                    cub.h(etb.d6, atbVar, xpbVar);
                    view = xpbVar;
                }
                return new eb9(view);
            case 1:
                ub6 ub6Var = (ub6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view3 = new li5(context3);
                } else if (i == 1) {
                    view3 = new sb6(ub6Var, context3);
                } else if (i == 2) {
                    view3 = new nb6(context3);
                } else if (i == 3 || i == 4) {
                    view3 = new tb6(ub6Var, context3);
                } else if (i == 5) {
                    view3 = new xpb(23, null, context3, false, true);
                }
                return new eb9(view3);
            default:
                a99 a99Var = (a99) obj;
                if (i == 1) {
                    a99Var.S = new FrameLayout(a99Var.getContext());
                    tp8 tp8Var = new tp8(0, null, a99Var.getContext());
                    a99Var.v0 = tp8Var;
                    int w0 = etb.w0(null, etb.F8, false);
                    int i4 = etb.h5;
                    tp8Var.setColor(yn2.f(0.7f, w0, etb.w0(null, i4, false)));
                    cub.s(a99Var.v0, i4, null, PorterDuff.Mode.MULTIPLY);
                    a99Var.v0.setScaleX(0.0f);
                    a99Var.v0.setScaleY(0.0f);
                    a99Var.v0.setPadding(gl.M(1.0f), gl.M(1.0f), gl.M(1.0f), gl.M(1.0f));
                    a99Var.S.addView(a99Var.v0, vxe.e(26, 26, 17));
                    a99Var.v0.setOnClickListener(new View.OnClickListener(this) { // from class: p89
                        public final /* synthetic */ ba3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b5 = b2;
                            ba3 ba3Var = this.b;
                            switch (b5) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    a99 a99Var2 = (a99) ba3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new op8(a99Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((a99) ba3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = a99Var.S;
                } else if (i != 2) {
                    view2 = new y89(a99Var, a99Var.getContext());
                } else {
                    a99Var.T = new rt(a99Var, a99Var.getContext());
                    o63 o63Var = new o63(a99Var, a99Var.getContext());
                    a99Var.w0 = o63Var;
                    o63Var.setImageResource(R.drawable.msg_reactions_expand);
                    a99Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    byte b5 = a99Var.N0;
                    if (b5 == 1 || b5 == 2 || b5 == 4) {
                        a99Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                    } else {
                        cub.s(a99Var.w0, etb.h5, null, PorterDuff.Mode.MULTIPLY);
                    }
                    o63 o63Var2 = a99Var.w0;
                    int M = gl.M(28.0f);
                    int i5 = etb.i6;
                    cub.R(o63Var2, etb.h0(M, 0, yn2.o(etb.w0(null, i5, false), 40)), null, cub.g(i5, 40), null);
                    a99Var.w0.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(2.0f));
                    a99Var.w0.setContentDescription(ue6.M0(2131754879, null));
                    a99Var.T.addView(a99Var.w0, vxe.e(30, 30, 17));
                    a99Var.w0.setOnClickListener(new View.OnClickListener(this) { // from class: p89
                        public final /* synthetic */ ba3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b52 = b3;
                            ba3 ba3Var = this.b;
                            switch (b52) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    a99 a99Var2 = (a99) ba3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new op8(a99Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((a99) ba3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = a99Var.T;
                }
                int topOffset = ((a99Var.getLayoutParams().height - ((int) a99Var.getTopOffset())) - a99Var.getPaddingTop()) - a99Var.getPaddingBottom();
                view2.setLayoutParams(new lc9(topOffset - gl.M(12.0f), topOffset));
                return new eb9(view2);
        }
    }

    @Override // cc9
    public final void y(zc9 zc9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((a99) this.e).d;
                int i = zc9Var.f;
                if ((i == 0 || i == 3) && (b = zc9Var.b()) >= 0 && b < arrayList.size()) {
                    ((y89) zc9Var.a).f(((q89) arrayList.get(b)).c, false);
                    break;
                }
                break;
        }
    }
}
