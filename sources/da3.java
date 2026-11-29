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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class da3 extends la {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public /* synthetic */ da3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        switch (this.d) {
            case 0:
                aa3 aa3Var = (aa3) ((fa3) this.e).k3.get(xa9Var.b());
                int i = aa3Var.a;
                if (i != 5) {
                    if (i != 2 || aa3Var.h == -1) {
                        break;
                    }
                }
                break;
            case 1:
                int i2 = xa9Var.f;
                if (i2 != 4 && i2 != 3 && i2 != 5) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // aa9
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((fa3) obj).k3.size();
            case 1:
                return ((oa6) obj).s.size();
            default:
                return ((x69) obj).d.size();
        }
    }

    @Override // aa9
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((aa3) ((fa3) obj).k3.get(i)).a;
            case 1:
                ArrayList arrayList = ((oa6) obj).s;
                if (i < 0 || i >= arrayList.size()) {
                    return 2;
                }
                return ((ia6) arrayList.get(i)).a;
            default:
                return ((n69) ((x69) obj).d.get(i)).a;
        }
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        float f;
        byte b = this.d;
        Boolean bool = null;
        Object obj = this.e;
        switch (b) {
            case 0:
                fa3 fa3Var = (fa3) obj;
                ArrayList arrayList = fa3Var.k3;
                int b2 = xa9Var.b();
                View view = xa9Var.a;
                aa3 aa3Var = (aa3) arrayList.get(b2);
                int i2 = xa9Var.f;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    if (i2 != 5) {
                                        if (i2 == 6) {
                                            ((ga3) view).setTop(true);
                                            break;
                                        }
                                    } else {
                                        ((tnb) view).k(aa3Var.f.toString(), false);
                                        break;
                                    }
                                } else {
                                    ((fh5) view).setText(aa3Var.f);
                                    break;
                                }
                            } else {
                                ((job) view).setText(aa3Var.f);
                                break;
                            }
                        } else {
                            y93 y93Var = (y93) view;
                            int i3 = aa3Var.d;
                            int i4 = aa3Var.e;
                            int i5 = aa3Var.c;
                            CharSequence charSequence = aa3Var.f;
                            String str = aa3Var.g;
                            int i6 = i + 1;
                            boolean z = i6 < b() && ((aa3) arrayList.get(i6)).a == i2;
                            ImageView imageView = y93Var.a;
                            if (i5 == 0) {
                                imageView.setVisibility(8);
                            } else {
                                imageView.setVisibility(0);
                                boolean o = brb.I.o();
                                o77 o77Var = new o77((byte) 1);
                                o77Var.b(i3, i4);
                                o77Var.b = o;
                                imageView.setBackground(o77Var);
                                imageView.setImageResource(i5);
                            }
                            y93Var.b.setText(charSequence);
                            y93Var.d.setText(str);
                            y93Var.e = z;
                            y93Var.setWillNotDraw(!z);
                            int i7 = aa3Var.h;
                            if (i7 >= 0) {
                                ea3[] ea3VarArr = fa3Var.o3;
                                if (i7 >= ea3VarArr.length || ea3VarArr[i7].c > 0) {
                                    bool = Boolean.valueOf(fa3Var.q3[i7]);
                                }
                            }
                            ImageView imageView2 = y93Var.c;
                            if (bool != null) {
                                imageView2.setVisibility(0);
                                imageView2.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(360L).setInterpolator(r53.h).start();
                                break;
                            } else {
                                imageView2.setVisibility(8);
                                break;
                            }
                        }
                    } else {
                        ((ha3) view).a.setText(aa3Var.f);
                        break;
                    }
                } else {
                    z61 z61Var = (z61) view;
                    if (fa3Var.o3 != null) {
                        z61Var.e(fa3Var.r3, fa3Var.f3, fa3Var.p3);
                    }
                    fa3Var.f3 = false;
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = ((oa6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    ia6 ia6Var = (ia6) arrayList2.get(i);
                    int i8 = xa9Var.f;
                    View view2 = xa9Var.a;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (i8 != 3 && i8 != 4) {
                                    if (i8 == 5) {
                                        tnb tnbVar = (tnb) view2;
                                        if (ia6Var.f) {
                                            tnbVar.l(ia6Var.c, ye7.f1().getBoolean("view_animations", true), false);
                                            break;
                                        }
                                    }
                                } else {
                                    int i9 = i + 1;
                                    boolean z2 = i9 < arrayList2.size() && ((ia6) arrayList2.get(i9)).a != 2;
                                    na6 na6Var = (na6) view2;
                                    Switch r2 = na6Var.f;
                                    ImageView imageView3 = na6Var.e;
                                    jo joVar = na6Var.d;
                                    ImageView imageView4 = na6Var.a;
                                    xb xbVar = na6Var.c;
                                    int i10 = ia6Var.a;
                                    String str2 = ia6Var.c;
                                    int i11 = ia6Var.e;
                                    vh2 vh2Var = na6Var.h;
                                    if (i10 == 3) {
                                        vh2Var.setVisibility(8);
                                        imageView4.setVisibility(0);
                                        imageView4.setImageResource(ia6Var.d);
                                        xbVar.setText(str2);
                                        boolean z3 = Integer.bitCount(i11) > 1;
                                        na6Var.w = z3;
                                        if (z3) {
                                            na6Var.c(ia6Var, false);
                                            joVar.setVisibility(0);
                                            imageView3.setVisibility(0);
                                        } else {
                                            joVar.setVisibility(8);
                                            imageView3.setVisibility(8);
                                        }
                                        xbVar.setTranslationX(0.0f);
                                        r2.setVisibility(0);
                                        r2.c(ga6.e(i11), false);
                                        na6Var.r = Integer.bitCount(i11) > 1;
                                    } else {
                                        vh2Var.setVisibility(0);
                                        vh2Var.a(ga6.e(i11), false);
                                        imageView4.setVisibility(8);
                                        r2.setVisibility(8);
                                        joVar.setVisibility(8);
                                        imageView3.setVisibility(8);
                                        xbVar.setText(str2);
                                        xbVar.setTranslationX(hm.L(41.0f) * (nd6.a0 ? -2.2f : 1.0f));
                                        na6Var.w = false;
                                        na6Var.r = false;
                                    }
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) na6Var.b.getLayoutParams();
                                    if (ia6Var.a == 3) {
                                        f = (nd6.a0 ? 64 : 75) + 4;
                                    } else {
                                        f = 8.0f;
                                    }
                                    marginLayoutParams.rightMargin = hm.L(f);
                                    na6Var.n = z2;
                                    na6Var.setWillNotDraw((z2 || na6Var.r) ? false : true);
                                    na6Var.b(ga6.f(), false);
                                    break;
                                }
                            } else {
                                job jobVar = (job) view2;
                                String str3 = ia6Var.c;
                                if (TextUtils.isEmpty(str3)) {
                                    jobVar.setFixedSize(12);
                                } else {
                                    jobVar.setFixedSize(0);
                                }
                                jobVar.setText(str3);
                                jobVar.setContentDescription(str3);
                                jobVar.setBackground(null);
                                break;
                            }
                        } else {
                            ((ma6) view2).a();
                            break;
                        }
                    } else {
                        ((fh5) view2).setText(ia6Var.c);
                        break;
                    }
                }
                break;
            default:
                int i12 = xa9Var.f;
                if (i12 == 0 || i12 == 3) {
                    v69 v69Var = (v69) xa9Var.a;
                    v69Var.setScaleX(1.0f);
                    v69Var.setScaleY(1.0f);
                    v69Var.d(i, ((n69) ((x69) obj).d.get(i)).c);
                    break;
                }
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.d;
        Object obj = this.e;
        View view3 = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                fa3 fa3Var = (fa3) obj;
                wqb wqbVar = fa3Var.o2;
                if (i == 0) {
                    Context context = fa3Var.getContext();
                    int[] iArr = ia3.s;
                    ca3 ca3Var = new ca3(this, context, iArr.length, iArr, ia3.w);
                    fa3Var.v3 = ca3Var;
                    ca3Var.setInterceptTouch(false);
                    View view4 = fa3Var.v3;
                    view4.setTag(-33024);
                    view = view4;
                } else if (i == 1) {
                    Context context2 = fa3Var.getContext();
                    ha3 ha3Var = new ha3(context2);
                    TextView textView = new TextView(context2);
                    ha3Var.a = textView;
                    textView.setGravity(17);
                    textView.setTextSize(1, 13.0f);
                    asb.X(textView, brb.y6, null);
                    ha3Var.addView(textView, dve.d(-1, -2.0f, op7.D1, 24.0f, 0.0f, 24.0f, 14.0f));
                    ha3Var.setTag(-33024);
                    view = ha3Var;
                } else if (i == 3) {
                    view = new job(fa3Var.getContext());
                } else if (i == 4) {
                    View fh5Var = new fh5(fa3Var.getContext());
                    asb.h(brb.d6, wqbVar, fh5Var);
                    view = fh5Var;
                } else if (i != 5) {
                    byte b4 = 6;
                    if (i == 6) {
                        ga3 ga3Var = new ga3(fa3Var.getContext());
                        ga3Var.a = new Path();
                        Paint paint = new Paint(1);
                        ga3Var.b = paint;
                        ga3Var.c = true;
                        paint.setShadowLayer(hm.L(1.0f), 0.0f, hm.L(-0.66f), 251658240);
                        paint.setColor(brb.w0(null, brb.d6, false));
                        view = ga3Var;
                    } else if (i != 7) {
                        view = new y93(fa3Var.w3, fa3Var.getContext());
                    } else {
                        View w72Var = new w72(fa3Var.getContext(), b4);
                        int i2 = brb.d6;
                        int i3 = fa3.x3;
                        asb.h(i2, fa3Var.o2, w72Var);
                        view = w72Var;
                    }
                } else {
                    tnb tnbVar = new tnb(fa3Var.getContext());
                    asb.W(tnbVar.getTextView(), brb.p7, wqbVar);
                    asb.h(brb.d6, wqbVar, tnbVar);
                    view = tnbVar;
                }
                return new e99(view);
            case 1:
                oa6 oa6Var = (oa6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view3 = new fh5(context3);
                } else if (i == 1) {
                    view3 = new ma6(oa6Var, context3);
                } else if (i == 2) {
                    view3 = new ha6(context3);
                } else if (i == 3 || i == 4) {
                    view3 = new na6(oa6Var, context3);
                } else if (i == 5) {
                    view3 = new tnb(23, null, context3, false, true);
                }
                return new e99(view3);
            default:
                x69 x69Var = (x69) obj;
                if (i == 1) {
                    x69Var.S = new FrameLayout(x69Var.getContext());
                    on8 on8Var = new on8(0, null, x69Var.getContext());
                    x69Var.v0 = on8Var;
                    int w0 = brb.w0(null, brb.F8, false);
                    int i4 = brb.h5;
                    on8Var.setColor(co2.f(0.7f, w0, brb.w0(null, i4, false)));
                    asb.s(x69Var.v0, i4, null, PorterDuff.Mode.MULTIPLY);
                    x69Var.v0.setScaleX(0.0f);
                    x69Var.v0.setScaleY(0.0f);
                    x69Var.v0.setPadding(hm.L(1.0f), hm.L(1.0f), hm.L(1.0f), hm.L(1.0f));
                    x69Var.S.addView(x69Var.v0, dve.e(26, 26, 17));
                    x69Var.v0.setOnClickListener(new View.OnClickListener(this) { // from class: m69
                        public final /* synthetic */ da3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b5 = b2;
                            da3 da3Var = this.b;
                            switch (b5) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    x69 x69Var2 = (x69) da3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new jn8(x69Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((x69) da3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = x69Var.S;
                } else if (i != 2) {
                    view2 = new v69(x69Var, x69Var.getContext());
                } else {
                    x69Var.T = new su(x69Var, x69Var.getContext());
                    p63 p63Var = new p63(x69Var, x69Var.getContext());
                    x69Var.w0 = p63Var;
                    p63Var.setImageResource(R.drawable.msg_reactions_expand);
                    x69Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    byte b5 = x69Var.N0;
                    if (b5 == 1 || b5 == 2 || b5 == 4) {
                        x69Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                    } else {
                        asb.s(x69Var.w0, brb.h5, null, PorterDuff.Mode.MULTIPLY);
                    }
                    p63 p63Var2 = x69Var.w0;
                    int L = hm.L(28.0f);
                    int i5 = brb.i6;
                    asb.R(p63Var2, brb.h0(L, 0, co2.p(brb.w0(null, i5, false), 40)), null, asb.g(i5, 40), null);
                    x69Var.w0.setPadding(hm.L(2.0f), hm.L(2.0f), hm.L(2.0f), hm.L(2.0f));
                    x69Var.w0.setContentDescription(nd6.M0(2131754879, null));
                    x69Var.T.addView(x69Var.w0, dve.e(30, 30, 17));
                    x69Var.w0.setOnClickListener(new View.OnClickListener(this) { // from class: m69
                        public final /* synthetic */ da3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b52 = b3;
                            da3 da3Var = this.b;
                            switch (b52) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    x69 x69Var2 = (x69) da3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new jn8(x69Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((x69) da3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = x69Var.T;
                }
                int topOffset = ((x69Var.getLayoutParams().height - ((int) x69Var.getTopOffset())) - x69Var.getPaddingTop()) - x69Var.getPaddingBottom();
                view2.setLayoutParams(new ja9(topOffset - hm.L(12.0f), topOffset));
                return new e99(view2);
        }
    }

    @Override // aa9
    public final void y(xa9 xa9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((x69) this.e).d;
                int i = xa9Var.f;
                if ((i == 0 || i == 3) && (b = xa9Var.b()) >= 0 && b < arrayList.size()) {
                    ((v69) xa9Var.a).f(((n69) arrayList.get(b)).c, false);
                    break;
                }
                break;
        }
    }
}
