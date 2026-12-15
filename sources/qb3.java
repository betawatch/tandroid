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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qb3 extends oa {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qb3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        switch (this.d) {
            case 0:
                nb3 nb3Var = (nb3) ((sb3) this.e).l3.get(fh9Var.b());
                int i = nb3Var.a;
                if (i != 5) {
                    if (i != 2 || nb3Var.h == -1) {
                        break;
                    }
                }
                break;
            case 1:
                int i2 = fh9Var.f;
                if (i2 != 4 && i2 != 3 && i2 != 5) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // jg9
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((sb3) obj).l3.size();
            case 1:
                return ((hf6) obj).s.size();
            default:
                return ((kd9) obj).d.size();
        }
    }

    @Override // jg9
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((nb3) ((sb3) obj).l3.get(i)).a;
            case 1:
                ArrayList arrayList = ((hf6) obj).s;
                if (i < 0 || i >= arrayList.size()) {
                    return 2;
                }
                return ((bf6) arrayList.get(i)).a;
            default:
                return ((bd9) ((kd9) obj).d.get(i)).a;
        }
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        float f;
        byte b = this.d;
        Boolean bool = null;
        Object obj = this.e;
        switch (b) {
            case 0:
                sb3 sb3Var = (sb3) obj;
                ArrayList arrayList = sb3Var.l3;
                int b2 = fh9Var.b();
                View view = fh9Var.a;
                nb3 nb3Var = (nb3) arrayList.get(b2);
                int i2 = fh9Var.f;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    if (i2 != 5) {
                                        if (i2 == 6) {
                                            ((tb3) view).setTop(true);
                                            break;
                                        }
                                    } else {
                                        ((yub) view).k(nb3Var.f.toString(), false);
                                        break;
                                    }
                                } else {
                                    ((wl5) view).setText(nb3Var.f);
                                    break;
                                }
                            } else {
                                ((ovb) view).setText(nb3Var.f);
                                break;
                            }
                        } else {
                            lb3 lb3Var = (lb3) view;
                            int i3 = nb3Var.d;
                            int i4 = nb3Var.e;
                            int i5 = nb3Var.c;
                            CharSequence charSequence = nb3Var.f;
                            String str = nb3Var.g;
                            int i6 = i + 1;
                            boolean z = i6 < b() && ((nb3) arrayList.get(i6)).a == i2;
                            ImageView imageView = lb3Var.a;
                            if (i5 == 0) {
                                imageView.setVisibility(8);
                            } else {
                                imageView.setVisibility(0);
                                boolean o = eyb.I.o();
                                yb7 yb7Var = new yb7((byte) 1);
                                yb7Var.b(i3, i4);
                                yb7Var.b = o;
                                imageView.setBackground(yb7Var);
                                imageView.setImageResource(i5);
                            }
                            lb3Var.b.setText(charSequence);
                            lb3Var.d.setText(str);
                            lb3Var.e = z;
                            lb3Var.setWillNotDraw(!z);
                            int i7 = nb3Var.h;
                            if (i7 >= 0) {
                                rb3[] rb3VarArr = sb3Var.p3;
                                if (i7 >= rb3VarArr.length || rb3VarArr[i7].c > 0) {
                                    bool = Boolean.valueOf(sb3Var.r3[i7]);
                                }
                            }
                            ImageView imageView2 = lb3Var.c;
                            if (bool != null) {
                                imageView2.setVisibility(0);
                                imageView2.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(360L).setInterpolator(f73.h).start();
                                break;
                            } else {
                                imageView2.setVisibility(8);
                                break;
                            }
                        }
                    } else {
                        ((ub3) view).a.setText(nb3Var.f);
                        break;
                    }
                } else {
                    l71 l71Var = (l71) view;
                    if (sb3Var.p3 != null) {
                        l71Var.e(sb3Var.s3, sb3Var.g3, sb3Var.q3);
                    }
                    sb3Var.g3 = false;
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = ((hf6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    bf6 bf6Var = (bf6) arrayList2.get(i);
                    int i8 = fh9Var.f;
                    View view2 = fh9Var.a;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (i8 != 3 && i8 != 4) {
                                    if (i8 == 5) {
                                        yub yubVar = (yub) view2;
                                        if (bf6Var.f) {
                                            yubVar.l(bf6Var.c, mj7.e1().getBoolean("view_animations", true), false);
                                            break;
                                        }
                                    }
                                } else {
                                    int i9 = i + 1;
                                    boolean z2 = i9 < arrayList2.size() && ((bf6) arrayList2.get(i9)).a != 2;
                                    gf6 gf6Var = (gf6) view2;
                                    Switch r2 = gf6Var.f;
                                    ImageView imageView3 = gf6Var.e;
                                    jo joVar = gf6Var.d;
                                    ImageView imageView4 = gf6Var.a;
                                    ac acVar = gf6Var.c;
                                    int i10 = bf6Var.a;
                                    String str2 = bf6Var.c;
                                    int i11 = bf6Var.e;
                                    yi2 yi2Var = gf6Var.h;
                                    if (i10 == 3) {
                                        yi2Var.setVisibility(8);
                                        imageView4.setVisibility(0);
                                        imageView4.setImageResource(bf6Var.d);
                                        acVar.setText(str2);
                                        boolean z3 = Integer.bitCount(i11) > 1;
                                        gf6Var.w = z3;
                                        if (z3) {
                                            gf6Var.c(bf6Var, false);
                                            joVar.setVisibility(0);
                                            imageView3.setVisibility(0);
                                        } else {
                                            joVar.setVisibility(8);
                                            imageView3.setVisibility(8);
                                        }
                                        acVar.setTranslationX(0.0f);
                                        r2.setVisibility(0);
                                        r2.c(ze6.e(i11), false);
                                        gf6Var.r = Integer.bitCount(i11) > 1;
                                    } else {
                                        yi2Var.setVisibility(0);
                                        yi2Var.a(ze6.e(i11), false);
                                        imageView4.setVisibility(8);
                                        r2.setVisibility(8);
                                        joVar.setVisibility(8);
                                        imageView3.setVisibility(8);
                                        acVar.setText(str2);
                                        acVar.setTranslationX(bm.M(41.0f) * (ii6.a0 ? -2.2f : 1.0f));
                                        gf6Var.w = false;
                                        gf6Var.r = false;
                                    }
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) gf6Var.b.getLayoutParams();
                                    if (bf6Var.a == 3) {
                                        f = (ii6.a0 ? 64 : 75) + 4;
                                    } else {
                                        f = 8.0f;
                                    }
                                    marginLayoutParams.rightMargin = bm.M(f);
                                    gf6Var.n = z2;
                                    gf6Var.setWillNotDraw((z2 || gf6Var.r) ? false : true);
                                    gf6Var.b(ze6.f(), false);
                                    break;
                                }
                            } else {
                                ovb ovbVar = (ovb) view2;
                                String str3 = bf6Var.c;
                                if (TextUtils.isEmpty(str3)) {
                                    ovbVar.setFixedSize(12);
                                } else {
                                    ovbVar.setFixedSize(0);
                                }
                                ovbVar.setText(str3);
                                ovbVar.setContentDescription(str3);
                                ovbVar.setBackground(null);
                                break;
                            }
                        } else {
                            ((ff6) view2).a();
                            break;
                        }
                    } else {
                        ((wl5) view2).setText(bf6Var.c);
                        break;
                    }
                }
                break;
            default:
                int i12 = fh9Var.f;
                if (i12 == 0 || i12 == 3) {
                    id9 id9Var = (id9) fh9Var.a;
                    id9Var.setScaleX(1.0f);
                    id9Var.setScaleY(1.0f);
                    id9Var.d(i, ((bd9) ((kd9) obj).d.get(i)).c);
                    break;
                }
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.d;
        Object obj = this.e;
        View view3 = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                sb3 sb3Var = (sb3) obj;
                ayb aybVar = sb3Var.o2;
                if (i == 0) {
                    Context context = sb3Var.getContext();
                    int[] iArr = vb3.s;
                    pb3 pb3Var = new pb3(this, context, iArr.length, iArr, vb3.w);
                    sb3Var.w3 = pb3Var;
                    pb3Var.setInterceptTouch(false);
                    View view4 = sb3Var.w3;
                    view4.setTag(-33024);
                    view = view4;
                } else if (i == 1) {
                    Context context2 = sb3Var.getContext();
                    ub3 ub3Var = new ub3(context2);
                    TextView textView = new TextView(context2);
                    ub3Var.a = textView;
                    textView.setGravity(17);
                    textView.setTextSize(1, 13.0f);
                    gzb.X(textView, eyb.s6, null);
                    ub3Var.addView(textView, j3f.d(-1, -2.0f, sv7.D1, 24.0f, 0.0f, 24.0f, 14.0f));
                    ub3Var.setTag(-33024);
                    view = ub3Var;
                } else if (i == 3) {
                    view = new ovb(sb3Var.getContext());
                } else if (i == 4) {
                    View wl5Var = new wl5(sb3Var.getContext());
                    gzb.h(eyb.X5, aybVar, wl5Var);
                    view = wl5Var;
                } else if (i != 5) {
                    byte b4 = 6;
                    if (i == 6) {
                        tb3 tb3Var = new tb3(sb3Var.getContext());
                        tb3Var.a = new Path();
                        Paint paint = new Paint(1);
                        tb3Var.b = paint;
                        tb3Var.c = true;
                        paint.setShadowLayer(bm.M(1.0f), 0.0f, bm.M(-0.66f), 251658240);
                        paint.setColor(eyb.v0(null, eyb.X5, false));
                        view = tb3Var;
                    } else if (i != 7) {
                        view = new lb3(sb3Var.x3, sb3Var.getContext());
                    } else {
                        View n82Var = new n82(sb3Var.getContext(), b4);
                        int i2 = eyb.X5;
                        int i3 = sb3.y3;
                        gzb.h(i2, sb3Var.o2, n82Var);
                        view = n82Var;
                    }
                } else {
                    yub yubVar = new yub(sb3Var.getContext());
                    gzb.W(yubVar.getTextView(), eyb.j7, aybVar);
                    gzb.h(eyb.X5, aybVar, yubVar);
                    view = yubVar;
                }
                return new of9(view);
            case 1:
                hf6 hf6Var = (hf6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view3 = new wl5(context3);
                } else if (i == 1) {
                    view3 = new ff6(hf6Var, context3);
                } else if (i == 2) {
                    view3 = new af6(context3);
                } else if (i == 3 || i == 4) {
                    view3 = new gf6(hf6Var, context3);
                } else if (i == 5) {
                    view3 = new yub(23, null, context3, false, true);
                }
                return new of9(view3);
            default:
                kd9 kd9Var = (kd9) obj;
                if (i == 1) {
                    kd9Var.S = new FrameLayout(kd9Var.getContext());
                    xt8 xt8Var = new xt8(0, null, kd9Var.getContext());
                    kd9Var.v0 = xt8Var;
                    int v0 = eyb.v0(null, eyb.z8, false);
                    int i4 = eyb.b5;
                    xt8Var.setColor(hp2.f(0.7f, v0, eyb.v0(null, i4, false)));
                    gzb.s(kd9Var.v0, i4, null, PorterDuff.Mode.MULTIPLY);
                    kd9Var.v0.setScaleX(0.0f);
                    kd9Var.v0.setScaleY(0.0f);
                    kd9Var.v0.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
                    kd9Var.S.addView(kd9Var.v0, j3f.e(26, 26, 17));
                    kd9Var.v0.setOnClickListener(new View.OnClickListener(this) { // from class: ad9
                        public final /* synthetic */ qb3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b5 = b2;
                            qb3 qb3Var = this.b;
                            switch (b5) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    kd9 kd9Var2 = (kd9) qb3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new st8(kd9Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((kd9) qb3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = kd9Var.S;
                } else if (i != 2) {
                    view2 = new id9(kd9Var, kd9Var.getContext());
                } else {
                    kd9Var.T = new n7a(kd9Var, kd9Var.getContext());
                    d83 d83Var = new d83(kd9Var, kd9Var.getContext());
                    kd9Var.w0 = d83Var;
                    d83Var.setImageResource(R.drawable.msg_reactions_expand);
                    kd9Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    byte b5 = kd9Var.N0;
                    if (b5 == 1 || b5 == 2 || b5 == 4) {
                        kd9Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                    } else {
                        gzb.s(kd9Var.w0, eyb.b5, null, PorterDuff.Mode.MULTIPLY);
                    }
                    d83 d83Var2 = kd9Var.w0;
                    int M = bm.M(28.0f);
                    int i5 = eyb.c6;
                    gzb.R(d83Var2, eyb.f0(M, 0, hp2.o(eyb.v0(null, i5, false), 40)), null, gzb.g(i5, 40), null);
                    kd9Var.w0.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
                    kd9Var.w0.setContentDescription(ii6.M0(2131754879, null));
                    kd9Var.T.addView(kd9Var.w0, j3f.e(30, 30, 17));
                    kd9Var.w0.setOnClickListener(new View.OnClickListener(this) { // from class: ad9
                        public final /* synthetic */ qb3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b52 = b3;
                            qb3 qb3Var = this.b;
                            switch (b52) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    kd9 kd9Var2 = (kd9) qb3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new st8(kd9Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((kd9) qb3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = kd9Var.T;
                }
                int topOffset = ((kd9Var.getLayoutParams().height - ((int) kd9Var.getTopOffset())) - kd9Var.getPaddingTop()) - kd9Var.getPaddingBottom();
                view2.setLayoutParams(new rg9(topOffset - bm.M(12.0f), topOffset));
                return new of9(view2);
        }
    }

    @Override // jg9
    public final void y(fh9 fh9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((kd9) this.e).d;
                int i = fh9Var.f;
                if ((i == 0 || i == 3) && (b = fh9Var.b()) >= 0 && b < arrayList.size()) {
                    ((id9) fh9Var.a).f(((bd9) arrayList.get(b)).c, false);
                    break;
                }
                break;
        }
    }
}
