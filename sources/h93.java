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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class h93 extends la {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public /* synthetic */ h93(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        switch (this.d) {
            case 0:
                e93 e93Var = (e93) ((j93) this.e).k3.get(ub9Var.b());
                int i = e93Var.a;
                if (i != 5) {
                    if (i != 2 || e93Var.h == -1) {
                        break;
                    }
                }
                break;
            case 1:
                int i2 = ub9Var.f;
                if (i2 != 4 && i2 != 3 && i2 != 5) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // xa9
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((j93) obj).k3.size();
            case 1:
                return ((wa6) obj).s.size();
            default:
                return ((w79) obj).d.size();
        }
    }

    @Override // xa9
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((e93) ((j93) obj).k3.get(i)).a;
            case 1:
                ArrayList arrayList = ((wa6) obj).s;
                if (i < 0 || i >= arrayList.size()) {
                    return 2;
                }
                return ((qa6) arrayList.get(i)).a;
            default:
                return ((m79) ((w79) obj).d.get(i)).a;
        }
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        float f;
        byte b = this.d;
        Boolean bool = null;
        Object obj = this.e;
        switch (b) {
            case 0:
                j93 j93Var = (j93) obj;
                ArrayList arrayList = j93Var.k3;
                int b2 = ub9Var.b();
                View view = ub9Var.a;
                e93 e93Var = (e93) arrayList.get(b2);
                int i2 = ub9Var.f;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    if (i2 != 5) {
                                        if (i2 == 6) {
                                            ((k93) view).setTop(true);
                                            break;
                                        }
                                    } else {
                                        ((pob) view).k(e93Var.f.toString(), false);
                                        break;
                                    }
                                } else {
                                    ((oh5) view).setText(e93Var.f);
                                    break;
                                }
                            } else {
                                ((fpb) view).setText(e93Var.f);
                                break;
                            }
                        } else {
                            c93 c93Var = (c93) view;
                            int i3 = e93Var.d;
                            int i4 = e93Var.e;
                            int i5 = e93Var.c;
                            CharSequence charSequence = e93Var.f;
                            String str = e93Var.g;
                            int i6 = i + 1;
                            boolean z = i6 < b() && ((e93) arrayList.get(i6)).a == i2;
                            ImageView imageView = c93Var.a;
                            if (i5 == 0) {
                                imageView.setVisibility(8);
                            } else {
                                imageView.setVisibility(0);
                                boolean o = xrb.I.o();
                                w77 w77Var = new w77((byte) 1);
                                w77Var.b(i3, i4);
                                w77Var.b = o;
                                imageView.setBackground(w77Var);
                                imageView.setImageResource(i5);
                            }
                            c93Var.b.setText(charSequence);
                            c93Var.d.setText(str);
                            c93Var.e = z;
                            c93Var.setWillNotDraw(!z);
                            int i7 = e93Var.h;
                            if (i7 >= 0) {
                                i93[] i93VarArr = j93Var.o3;
                                if (i7 >= i93VarArr.length || i93VarArr[i7].c > 0) {
                                    bool = Boolean.valueOf(j93Var.q3[i7]);
                                }
                            }
                            ImageView imageView2 = c93Var.c;
                            if (bool != null) {
                                imageView2.setVisibility(0);
                                imageView2.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(360L).setInterpolator(v43.h).start();
                                break;
                            } else {
                                imageView2.setVisibility(8);
                                break;
                            }
                        }
                    } else {
                        ((l93) view).a.setText(e93Var.f);
                        break;
                    }
                } else {
                    a61 a61Var = (a61) view;
                    if (j93Var.o3 != null) {
                        a61Var.e(j93Var.r3, j93Var.f3, j93Var.p3);
                    }
                    j93Var.f3 = false;
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = ((wa6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    qa6 qa6Var = (qa6) arrayList2.get(i);
                    int i8 = ub9Var.f;
                    View view2 = ub9Var.a;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (i8 != 3 && i8 != 4) {
                                    if (i8 == 5) {
                                        pob pobVar = (pob) view2;
                                        if (qa6Var.f) {
                                            pobVar.l(qa6Var.c, ef7.e1().getBoolean("view_animations", true), false);
                                            break;
                                        }
                                    }
                                } else {
                                    int i9 = i + 1;
                                    boolean z2 = i9 < arrayList2.size() && ((qa6) arrayList2.get(i9)).a != 2;
                                    va6 va6Var = (va6) view2;
                                    Switch r2 = va6Var.f;
                                    ImageView imageView3 = va6Var.e;
                                    in inVar = va6Var.d;
                                    ImageView imageView4 = va6Var.a;
                                    xb xbVar = va6Var.c;
                                    int i10 = qa6Var.a;
                                    String str2 = qa6Var.c;
                                    int i11 = qa6Var.e;
                                    yg2 yg2Var = va6Var.h;
                                    if (i10 == 3) {
                                        yg2Var.setVisibility(8);
                                        imageView4.setVisibility(0);
                                        imageView4.setImageResource(qa6Var.d);
                                        xbVar.setText(str2);
                                        boolean z3 = Integer.bitCount(i11) > 1;
                                        va6Var.w = z3;
                                        if (z3) {
                                            va6Var.c(qa6Var, false);
                                            inVar.setVisibility(0);
                                            imageView3.setVisibility(0);
                                        } else {
                                            inVar.setVisibility(8);
                                            imageView3.setVisibility(8);
                                        }
                                        xbVar.setTranslationX(0.0f);
                                        r2.setVisibility(0);
                                        r2.c(oa6.e(i11), false);
                                        va6Var.r = Integer.bitCount(i11) > 1;
                                    } else {
                                        yg2Var.setVisibility(0);
                                        yg2Var.a(oa6.e(i11), false);
                                        imageView4.setVisibility(8);
                                        r2.setVisibility(8);
                                        inVar.setVisibility(8);
                                        imageView3.setVisibility(8);
                                        xbVar.setText(str2);
                                        xbVar.setTranslationX(hl.M(41.0f) * (xd6.a0 ? -2.2f : 1.0f));
                                        va6Var.w = false;
                                        va6Var.r = false;
                                    }
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) va6Var.b.getLayoutParams();
                                    if (qa6Var.a == 3) {
                                        f = (xd6.a0 ? 64 : 75) + 4;
                                    } else {
                                        f = 8.0f;
                                    }
                                    marginLayoutParams.rightMargin = hl.M(f);
                                    va6Var.n = z2;
                                    va6Var.setWillNotDraw((z2 || va6Var.r) ? false : true);
                                    va6Var.b(oa6.f(), false);
                                    break;
                                }
                            } else {
                                fpb fpbVar = (fpb) view2;
                                String str3 = qa6Var.c;
                                if (TextUtils.isEmpty(str3)) {
                                    fpbVar.setFixedSize(12);
                                } else {
                                    fpbVar.setFixedSize(0);
                                }
                                fpbVar.setText(str3);
                                fpbVar.setContentDescription(str3);
                                fpbVar.setBackground(null);
                                break;
                            }
                        } else {
                            ((ua6) view2).a();
                            break;
                        }
                    } else {
                        ((oh5) view2).setText(qa6Var.c);
                        break;
                    }
                }
                break;
            default:
                int i12 = ub9Var.f;
                if (i12 == 0 || i12 == 3) {
                    u79 u79Var = (u79) ub9Var.a;
                    u79Var.setScaleX(1.0f);
                    u79Var.setScaleY(1.0f);
                    u79Var.d(i, ((m79) ((w79) obj).d.get(i)).c);
                    break;
                }
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.d;
        Object obj = this.e;
        View view3 = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                j93 j93Var = (j93) obj;
                trb trbVar = j93Var.o2;
                if (i == 0) {
                    Context context = j93Var.getContext();
                    int[] iArr = m93.s;
                    g93 g93Var = new g93(this, context, iArr.length, iArr, m93.w);
                    j93Var.v3 = g93Var;
                    g93Var.setInterceptTouch(false);
                    View view4 = j93Var.v3;
                    view4.setTag(-33024);
                    view = view4;
                } else if (i == 1) {
                    Context context2 = j93Var.getContext();
                    l93 l93Var = new l93(context2);
                    TextView textView = new TextView(context2);
                    l93Var.a = textView;
                    textView.setGravity(17);
                    textView.setTextSize(1, 13.0f);
                    vsb.X(textView, xrb.y6, null);
                    l93Var.addView(textView, rwe.d(-1, -2.0f, lq7.D1, 24.0f, 0.0f, 24.0f, 14.0f));
                    l93Var.setTag(-33024);
                    view = l93Var;
                } else if (i == 3) {
                    view = new fpb(j93Var.getContext());
                } else if (i == 4) {
                    View oh5Var = new oh5(j93Var.getContext());
                    vsb.h(xrb.d6, trbVar, oh5Var);
                    view = oh5Var;
                } else if (i != 5) {
                    byte b4 = 6;
                    if (i == 6) {
                        k93 k93Var = new k93(j93Var.getContext());
                        k93Var.a = new Path();
                        Paint paint = new Paint(1);
                        k93Var.b = paint;
                        k93Var.c = true;
                        paint.setShadowLayer(hl.M(1.0f), 0.0f, hl.M(-0.66f), 251658240);
                        paint.setColor(xrb.w0(null, xrb.d6, false));
                        view = k93Var;
                    } else if (i != 7) {
                        view = new c93(j93Var.w3, j93Var.getContext());
                    } else {
                        View a72Var = new a72(j93Var.getContext(), b4);
                        int i2 = xrb.d6;
                        int i3 = j93.x3;
                        vsb.h(i2, j93Var.o2, a72Var);
                        view = a72Var;
                    }
                } else {
                    pob pobVar = new pob(j93Var.getContext());
                    vsb.W(pobVar.getTextView(), xrb.p7, trbVar);
                    vsb.h(xrb.d6, trbVar, pobVar);
                    view = pobVar;
                }
                return new ba9(view);
            case 1:
                wa6 wa6Var = (wa6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view3 = new oh5(context3);
                } else if (i == 1) {
                    view3 = new ua6(wa6Var, context3);
                } else if (i == 2) {
                    view3 = new pa6(context3);
                } else if (i == 3 || i == 4) {
                    view3 = new va6(wa6Var, context3);
                } else if (i == 5) {
                    view3 = new pob(23, null, context3, false, true);
                }
                return new ba9(view3);
            default:
                w79 w79Var = (w79) obj;
                if (i == 1) {
                    w79Var.S = new FrameLayout(w79Var.getContext());
                    no8 no8Var = new no8(0, null, w79Var.getContext());
                    w79Var.v0 = no8Var;
                    int w0 = xrb.w0(null, xrb.F8, false);
                    int i4 = xrb.h5;
                    no8Var.setColor(fn2.f(0.7f, w0, xrb.w0(null, i4, false)));
                    vsb.s(w79Var.v0, i4, null, PorterDuff.Mode.MULTIPLY);
                    w79Var.v0.setScaleX(0.0f);
                    w79Var.v0.setScaleY(0.0f);
                    w79Var.v0.setPadding(hl.M(1.0f), hl.M(1.0f), hl.M(1.0f), hl.M(1.0f));
                    w79Var.S.addView(w79Var.v0, rwe.e(26, 26, 17));
                    w79Var.v0.setOnClickListener(new View.OnClickListener(this) { // from class: l79
                        public final /* synthetic */ h93 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b5 = b2;
                            h93 h93Var = this.b;
                            switch (b5) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    w79 w79Var2 = (w79) h93Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new io8(w79Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((w79) h93Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = w79Var.S;
                } else if (i != 2) {
                    view2 = new u79(w79Var, w79Var.getContext());
                } else {
                    w79Var.T = new st(w79Var, w79Var.getContext());
                    t53 t53Var = new t53(w79Var, w79Var.getContext());
                    w79Var.w0 = t53Var;
                    t53Var.setImageResource(R.drawable.msg_reactions_expand);
                    w79Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    byte b5 = w79Var.N0;
                    if (b5 == 1 || b5 == 2 || b5 == 4) {
                        w79Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                    } else {
                        vsb.s(w79Var.w0, xrb.h5, null, PorterDuff.Mode.MULTIPLY);
                    }
                    t53 t53Var2 = w79Var.w0;
                    int M = hl.M(28.0f);
                    int i5 = xrb.i6;
                    vsb.R(t53Var2, xrb.h0(M, 0, fn2.o(xrb.w0(null, i5, false), 40)), null, vsb.g(i5, 40), null);
                    w79Var.w0.setPadding(hl.M(2.0f), hl.M(2.0f), hl.M(2.0f), hl.M(2.0f));
                    w79Var.w0.setContentDescription(xd6.M0(2131754879, null));
                    w79Var.T.addView(w79Var.w0, rwe.e(30, 30, 17));
                    w79Var.w0.setOnClickListener(new View.OnClickListener(this) { // from class: l79
                        public final /* synthetic */ h93 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b52 = b3;
                            h93 h93Var = this.b;
                            switch (b52) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    w79 w79Var2 = (w79) h93Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new io8(w79Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((w79) h93Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = w79Var.T;
                }
                int topOffset = ((w79Var.getLayoutParams().height - ((int) w79Var.getTopOffset())) - w79Var.getPaddingTop()) - w79Var.getPaddingBottom();
                view2.setLayoutParams(new gb9(topOffset - hl.M(12.0f), topOffset));
                return new ba9(view2);
        }
    }

    @Override // xa9
    public final void y(ub9 ub9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((w79) this.e).d;
                int i = ub9Var.f;
                if ((i == 0 || i == 3) && (b = ub9Var.b()) >= 0 && b < arrayList.size()) {
                    ((u79) ub9Var.a).f(((m79) arrayList.get(b)).c, false);
                    break;
                }
                break;
        }
    }
}
