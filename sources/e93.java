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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class e93 extends ka {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public /* synthetic */ e93(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        switch (this.d) {
            case 0:
                b93 b93Var = (b93) ((g93) this.e).k3.get(na9Var.b());
                int i = b93Var.a;
                if (i != 5) {
                    if (i != 2 || b93Var.h == -1) {
                        break;
                    }
                }
                break;
            case 1:
                int i2 = na9Var.f;
                if (i2 != 4 && i2 != 3 && i2 != 5) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // r99
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((g93) obj).k3.size();
            case 1:
                return ((t96) obj).s.size();
            default:
                return ((q69) obj).d.size();
        }
    }

    @Override // r99
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((b93) ((g93) obj).k3.get(i)).a;
            case 1:
                ArrayList arrayList = ((t96) obj).s;
                if (i < 0 || i >= arrayList.size()) {
                    return 2;
                }
                return ((n96) arrayList.get(i)).a;
            default:
                return ((g69) ((q69) obj).d.get(i)).a;
        }
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        float f;
        byte b = this.d;
        Boolean bool = null;
        Object obj = this.e;
        switch (b) {
            case 0:
                g93 g93Var = (g93) obj;
                ArrayList arrayList = g93Var.k3;
                int b2 = na9Var.b();
                View view = na9Var.a;
                b93 b93Var = (b93) arrayList.get(b2);
                int i2 = na9Var.f;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    if (i2 != 5) {
                                        if (i2 == 6) {
                                            ((h93) view).setTop(true);
                                            break;
                                        }
                                    } else {
                                        ((hnb) view).k(b93Var.f.toString(), false);
                                        break;
                                    }
                                } else {
                                    ((kg5) view).setText(b93Var.f);
                                    break;
                                }
                            } else {
                                ((xnb) view).setText(b93Var.f);
                                break;
                            }
                        } else {
                            z83 z83Var = (z83) view;
                            int i3 = b93Var.d;
                            int i4 = b93Var.e;
                            int i5 = b93Var.c;
                            CharSequence charSequence = b93Var.f;
                            String str = b93Var.g;
                            int i6 = i + 1;
                            boolean z = i6 < b() && ((b93) arrayList.get(i6)).a == i2;
                            ImageView imageView = z83Var.a;
                            if (i5 == 0) {
                                imageView.setVisibility(8);
                            } else {
                                imageView.setVisibility(0);
                                boolean o = pqb.I.o();
                                u67 u67Var = new u67((byte) 1);
                                u67Var.b(i3, i4);
                                u67Var.b = o;
                                imageView.setBackground(u67Var);
                                imageView.setImageResource(i5);
                            }
                            z83Var.b.setText(charSequence);
                            z83Var.d.setText(str);
                            z83Var.e = z;
                            z83Var.setWillNotDraw(!z);
                            int i7 = b93Var.h;
                            if (i7 >= 0) {
                                f93[] f93VarArr = g93Var.o3;
                                if (i7 >= f93VarArr.length || f93VarArr[i7].c > 0) {
                                    bool = Boolean.valueOf(g93Var.q3[i7]);
                                }
                            }
                            ImageView imageView2 = z83Var.c;
                            if (bool != null) {
                                imageView2.setVisibility(0);
                                imageView2.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(360L).setInterpolator(t43.h).start();
                                break;
                            } else {
                                imageView2.setVisibility(8);
                                break;
                            }
                        }
                    } else {
                        ((i93) view).a.setText(b93Var.f);
                        break;
                    }
                } else {
                    a61 a61Var = (a61) view;
                    if (g93Var.o3 != null) {
                        a61Var.e(g93Var.r3, g93Var.f3, g93Var.p3);
                    }
                    g93Var.f3 = false;
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = ((t96) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    n96 n96Var = (n96) arrayList2.get(i);
                    int i8 = na9Var.f;
                    View view2 = na9Var.a;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (i8 != 3 && i8 != 4) {
                                    if (i8 == 5) {
                                        hnb hnbVar = (hnb) view2;
                                        if (n96Var.f) {
                                            hnbVar.l(n96Var.c, ce7.e1().getBoolean("view_animations", true), false);
                                            break;
                                        }
                                    }
                                } else {
                                    int i9 = i + 1;
                                    boolean z2 = i9 < arrayList2.size() && ((n96) arrayList2.get(i9)).a != 2;
                                    s96 s96Var = (s96) view2;
                                    Switch r2 = s96Var.f;
                                    ImageView imageView3 = s96Var.e;
                                    hn hnVar = s96Var.d;
                                    ImageView imageView4 = s96Var.a;
                                    wb wbVar = s96Var.c;
                                    int i10 = n96Var.a;
                                    String str2 = n96Var.c;
                                    int i11 = n96Var.e;
                                    xg2 xg2Var = s96Var.h;
                                    if (i10 == 3) {
                                        xg2Var.setVisibility(8);
                                        imageView4.setVisibility(0);
                                        imageView4.setImageResource(n96Var.d);
                                        wbVar.setText(str2);
                                        boolean z3 = Integer.bitCount(i11) > 1;
                                        s96Var.w = z3;
                                        if (z3) {
                                            s96Var.c(n96Var, false);
                                            hnVar.setVisibility(0);
                                            imageView3.setVisibility(0);
                                        } else {
                                            hnVar.setVisibility(8);
                                            imageView3.setVisibility(8);
                                        }
                                        wbVar.setTranslationX(0.0f);
                                        r2.setVisibility(0);
                                        r2.c(l96.e(i11), false);
                                        s96Var.r = Integer.bitCount(i11) > 1;
                                    } else {
                                        xg2Var.setVisibility(0);
                                        xg2Var.a(l96.e(i11), false);
                                        imageView4.setVisibility(8);
                                        r2.setVisibility(8);
                                        hnVar.setVisibility(8);
                                        imageView3.setVisibility(8);
                                        wbVar.setText(str2);
                                        wbVar.setTranslationX(gl.M(41.0f) * (sc6.a0 ? -2.2f : 1.0f));
                                        s96Var.w = false;
                                        s96Var.r = false;
                                    }
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) s96Var.b.getLayoutParams();
                                    if (n96Var.a == 3) {
                                        f = (sc6.a0 ? 64 : 75) + 4;
                                    } else {
                                        f = 8.0f;
                                    }
                                    marginLayoutParams.rightMargin = gl.M(f);
                                    s96Var.n = z2;
                                    s96Var.setWillNotDraw((z2 || s96Var.r) ? false : true);
                                    s96Var.b(l96.f(), false);
                                    break;
                                }
                            } else {
                                xnb xnbVar = (xnb) view2;
                                String str3 = n96Var.c;
                                if (TextUtils.isEmpty(str3)) {
                                    xnbVar.setFixedSize(12);
                                } else {
                                    xnbVar.setFixedSize(0);
                                }
                                xnbVar.setText(str3);
                                xnbVar.setContentDescription(str3);
                                xnbVar.setBackground(null);
                                break;
                            }
                        } else {
                            ((r96) view2).a();
                            break;
                        }
                    } else {
                        ((kg5) view2).setText(n96Var.c);
                        break;
                    }
                }
                break;
            default:
                int i12 = na9Var.f;
                if (i12 == 0 || i12 == 3) {
                    o69 o69Var = (o69) na9Var.a;
                    o69Var.setScaleX(1.0f);
                    o69Var.setScaleY(1.0f);
                    o69Var.d(i, ((g69) ((q69) obj).d.get(i)).c);
                    break;
                }
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.d;
        Object obj = this.e;
        View view3 = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                g93 g93Var = (g93) obj;
                kqb kqbVar = g93Var.o2;
                if (i == 0) {
                    Context context = g93Var.getContext();
                    int[] iArr = j93.s;
                    d93 d93Var = new d93(this, context, iArr.length, iArr, j93.w);
                    g93Var.v3 = d93Var;
                    d93Var.setInterceptTouch(false);
                    View view4 = g93Var.v3;
                    view4.setTag(-33024);
                    view = view4;
                } else if (i == 1) {
                    Context context2 = g93Var.getContext();
                    i93 i93Var = new i93(context2);
                    TextView textView = new TextView(context2);
                    i93Var.a = textView;
                    textView.setGravity(17);
                    textView.setTextSize(1, 13.0f);
                    nrb.X(textView, pqb.y6, null);
                    i93Var.addView(textView, que.d(-1, -2.0f, ep7.D1, 24.0f, 0.0f, 24.0f, 14.0f));
                    i93Var.setTag(-33024);
                    view = i93Var;
                } else if (i == 3) {
                    view = new xnb(g93Var.getContext());
                } else if (i == 4) {
                    View kg5Var = new kg5(g93Var.getContext());
                    nrb.h(pqb.d6, kqbVar, kg5Var);
                    view = kg5Var;
                } else if (i != 5) {
                    byte b4 = 6;
                    if (i == 6) {
                        h93 h93Var = new h93(g93Var.getContext());
                        h93Var.a = new Path();
                        Paint paint = new Paint(1);
                        h93Var.b = paint;
                        h93Var.c = true;
                        paint.setShadowLayer(gl.M(1.0f), 0.0f, gl.M(-0.66f), 251658240);
                        paint.setColor(pqb.w0(null, pqb.d6, false));
                        view = h93Var;
                    } else if (i != 7) {
                        view = new z83(g93Var.w3, g93Var.getContext());
                    } else {
                        View z62Var = new z62(g93Var.getContext(), b4);
                        int i2 = pqb.d6;
                        int i3 = g93.x3;
                        nrb.h(i2, g93Var.o2, z62Var);
                        view = z62Var;
                    }
                } else {
                    hnb hnbVar = new hnb(g93Var.getContext());
                    nrb.W(hnbVar.getTextView(), pqb.p7, kqbVar);
                    nrb.h(pqb.d6, kqbVar, hnbVar);
                    view = hnbVar;
                }
                return new v89(view);
            case 1:
                t96 t96Var = (t96) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view3 = new kg5(context3);
                } else if (i == 1) {
                    view3 = new r96(t96Var, context3);
                } else if (i == 2) {
                    view3 = new m96(context3);
                } else if (i == 3 || i == 4) {
                    view3 = new s96(t96Var, context3);
                } else if (i == 5) {
                    view3 = new hnb(23, null, context3, false, true);
                }
                return new v89(view3);
            default:
                q69 q69Var = (q69) obj;
                if (i == 1) {
                    q69Var.S = new FrameLayout(q69Var.getContext());
                    fn8 fn8Var = new fn8(0, null, q69Var.getContext());
                    q69Var.v0 = fn8Var;
                    int w0 = pqb.w0(null, pqb.F8, false);
                    int i4 = pqb.h5;
                    fn8Var.setColor(en2.f(0.7f, w0, pqb.w0(null, i4, false)));
                    nrb.s(q69Var.v0, i4, null, PorterDuff.Mode.MULTIPLY);
                    q69Var.v0.setScaleX(0.0f);
                    q69Var.v0.setScaleY(0.0f);
                    q69Var.v0.setPadding(gl.M(1.0f), gl.M(1.0f), gl.M(1.0f), gl.M(1.0f));
                    q69Var.S.addView(q69Var.v0, que.e(26, 26, 17));
                    q69Var.v0.setOnClickListener(new View.OnClickListener(this) { // from class: f69
                        public final /* synthetic */ e93 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b5 = b2;
                            e93 e93Var = this.b;
                            switch (b5) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    q69 q69Var2 = (q69) e93Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new an8(q69Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((q69) e93Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = q69Var.S;
                } else if (i != 2) {
                    view2 = new o69(q69Var, q69Var.getContext());
                } else {
                    q69Var.T = new st(q69Var, q69Var.getContext());
                    r53 r53Var = new r53(q69Var, q69Var.getContext());
                    q69Var.w0 = r53Var;
                    r53Var.setImageResource(R.drawable.msg_reactions_expand);
                    q69Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    byte b5 = q69Var.N0;
                    if (b5 == 1 || b5 == 2 || b5 == 4) {
                        q69Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                    } else {
                        nrb.s(q69Var.w0, pqb.h5, null, PorterDuff.Mode.MULTIPLY);
                    }
                    r53 r53Var2 = q69Var.w0;
                    int M = gl.M(28.0f);
                    int i5 = pqb.i6;
                    nrb.R(r53Var2, pqb.h0(M, 0, en2.o(pqb.w0(null, i5, false), 40)), null, nrb.g(i5, 40), null);
                    q69Var.w0.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(2.0f));
                    q69Var.w0.setContentDescription(sc6.M0(2131754879, null));
                    q69Var.T.addView(q69Var.w0, que.e(30, 30, 17));
                    q69Var.w0.setOnClickListener(new View.OnClickListener(this) { // from class: f69
                        public final /* synthetic */ e93 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b52 = b3;
                            e93 e93Var = this.b;
                            switch (b52) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    q69 q69Var2 = (q69) e93Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new an8(q69Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((q69) e93Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = q69Var.T;
                }
                int topOffset = ((q69Var.getLayoutParams().height - ((int) q69Var.getTopOffset())) - q69Var.getPaddingTop()) - q69Var.getPaddingBottom();
                view2.setLayoutParams(new z99(topOffset - gl.M(12.0f), topOffset));
                return new v89(view2);
        }
    }

    @Override // r99
    public final void y(na9 na9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((q69) this.e).d;
                int i = na9Var.f;
                if ((i == 0 || i == 3) && (b = na9Var.b()) >= 0 && b < arrayList.size()) {
                    ((o69) na9Var.a).f(((g69) arrayList.get(b)).c, false);
                    break;
                }
                break;
        }
    }
}
