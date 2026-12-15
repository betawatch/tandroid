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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qb3 extends oa {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qb3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        switch (this.d) {
            case 0:
                nb3 nb3Var = (nb3) ((sb3) this.e).l3.get(bh9Var.b());
                int i = nb3Var.a;
                if (i != 5) {
                    if (i != 2 || nb3Var.h == -1) {
                        break;
                    }
                }
                break;
            case 1:
                int i2 = bh9Var.f;
                if (i2 != 4 && i2 != 3 && i2 != 5) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // fg9
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((sb3) obj).l3.size();
            case 1:
                return ((ef6) obj).s.size();
            default:
                return ((gd9) obj).d.size();
        }
    }

    @Override // fg9
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((nb3) ((sb3) obj).l3.get(i)).a;
            case 1:
                ArrayList arrayList = ((ef6) obj).s;
                if (i < 0 || i >= arrayList.size()) {
                    return 2;
                }
                return ((ye6) arrayList.get(i)).a;
            default:
                return ((xc9) ((gd9) obj).d.get(i)).a;
        }
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        float f;
        byte b = this.d;
        Boolean bool = null;
        Object obj = this.e;
        switch (b) {
            case 0:
                sb3 sb3Var = (sb3) obj;
                ArrayList arrayList = sb3Var.l3;
                int b2 = bh9Var.b();
                View view = bh9Var.a;
                nb3 nb3Var = (nb3) arrayList.get(b2);
                int i2 = bh9Var.f;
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
                                        ((pub) view).k(nb3Var.f.toString(), false);
                                        break;
                                    }
                                } else {
                                    ((tl5) view).setText(nb3Var.f);
                                    break;
                                }
                            } else {
                                ((fvb) view).setText(nb3Var.f);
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
                                boolean o = vxb.I.o();
                                tb7 tb7Var = new tb7((byte) 1);
                                tb7Var.b(i3, i4);
                                tb7Var.b = o;
                                imageView.setBackground(tb7Var);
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
                ArrayList arrayList2 = ((ef6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    ye6 ye6Var = (ye6) arrayList2.get(i);
                    int i8 = bh9Var.f;
                    View view2 = bh9Var.a;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (i8 != 3 && i8 != 4) {
                                    if (i8 == 5) {
                                        pub pubVar = (pub) view2;
                                        if (ye6Var.f) {
                                            pubVar.l(ye6Var.c, ij7.e1().getBoolean("view_animations", true), false);
                                            break;
                                        }
                                    }
                                } else {
                                    int i9 = i + 1;
                                    boolean z2 = i9 < arrayList2.size() && ((ye6) arrayList2.get(i9)).a != 2;
                                    df6 df6Var = (df6) view2;
                                    Switch r2 = df6Var.f;
                                    ImageView imageView3 = df6Var.e;
                                    jo joVar = df6Var.d;
                                    ImageView imageView4 = df6Var.a;
                                    ac acVar = df6Var.c;
                                    int i10 = ye6Var.a;
                                    String str2 = ye6Var.c;
                                    int i11 = ye6Var.e;
                                    yi2 yi2Var = df6Var.h;
                                    if (i10 == 3) {
                                        yi2Var.setVisibility(8);
                                        imageView4.setVisibility(0);
                                        imageView4.setImageResource(ye6Var.d);
                                        acVar.setText(str2);
                                        boolean z3 = Integer.bitCount(i11) > 1;
                                        df6Var.w = z3;
                                        if (z3) {
                                            df6Var.c(ye6Var, false);
                                            joVar.setVisibility(0);
                                            imageView3.setVisibility(0);
                                        } else {
                                            joVar.setVisibility(8);
                                            imageView3.setVisibility(8);
                                        }
                                        acVar.setTranslationX(0.0f);
                                        r2.setVisibility(0);
                                        r2.c(we6.e(i11), false);
                                        df6Var.r = Integer.bitCount(i11) > 1;
                                    } else {
                                        yi2Var.setVisibility(0);
                                        yi2Var.a(we6.e(i11), false);
                                        imageView4.setVisibility(8);
                                        r2.setVisibility(8);
                                        joVar.setVisibility(8);
                                        imageView3.setVisibility(8);
                                        acVar.setText(str2);
                                        acVar.setTranslationX(bm.M(41.0f) * (fi6.a0 ? -2.2f : 1.0f));
                                        df6Var.w = false;
                                        df6Var.r = false;
                                    }
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) df6Var.b.getLayoutParams();
                                    if (ye6Var.a == 3) {
                                        f = (fi6.a0 ? 64 : 75) + 4;
                                    } else {
                                        f = 8.0f;
                                    }
                                    marginLayoutParams.rightMargin = bm.M(f);
                                    df6Var.n = z2;
                                    df6Var.setWillNotDraw((z2 || df6Var.r) ? false : true);
                                    df6Var.b(we6.f(), false);
                                    break;
                                }
                            } else {
                                fvb fvbVar = (fvb) view2;
                                String str3 = ye6Var.c;
                                if (TextUtils.isEmpty(str3)) {
                                    fvbVar.setFixedSize(12);
                                } else {
                                    fvbVar.setFixedSize(0);
                                }
                                fvbVar.setText(str3);
                                fvbVar.setContentDescription(str3);
                                fvbVar.setBackground(null);
                                break;
                            }
                        } else {
                            ((cf6) view2).a();
                            break;
                        }
                    } else {
                        ((tl5) view2).setText(ye6Var.c);
                        break;
                    }
                }
                break;
            default:
                int i12 = bh9Var.f;
                if (i12 == 0 || i12 == 3) {
                    ed9 ed9Var = (ed9) bh9Var.a;
                    ed9Var.setScaleX(1.0f);
                    ed9Var.setScaleY(1.0f);
                    ed9Var.d(i, ((xc9) ((gd9) obj).d.get(i)).c);
                    break;
                }
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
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
                rxb rxbVar = sb3Var.o2;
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
                    xyb.X(textView, vxb.s6, null);
                    ub3Var.addView(textView, x2f.d(-1, -2.0f, ov7.D1, 24.0f, 0.0f, 24.0f, 14.0f));
                    ub3Var.setTag(-33024);
                    view = ub3Var;
                } else if (i == 3) {
                    view = new fvb(sb3Var.getContext());
                } else if (i == 4) {
                    View tl5Var = new tl5(sb3Var.getContext());
                    xyb.h(vxb.X5, rxbVar, tl5Var);
                    view = tl5Var;
                } else if (i != 5) {
                    byte b4 = 6;
                    if (i == 6) {
                        tb3 tb3Var = new tb3(sb3Var.getContext());
                        tb3Var.a = new Path();
                        Paint paint = new Paint(1);
                        tb3Var.b = paint;
                        tb3Var.c = true;
                        paint.setShadowLayer(bm.M(1.0f), 0.0f, bm.M(-0.66f), 251658240);
                        paint.setColor(vxb.v0(null, vxb.X5, false));
                        view = tb3Var;
                    } else if (i != 7) {
                        view = new lb3(sb3Var.x3, sb3Var.getContext());
                    } else {
                        View n82Var = new n82(sb3Var.getContext(), b4);
                        int i2 = vxb.X5;
                        int i3 = sb3.y3;
                        xyb.h(i2, sb3Var.o2, n82Var);
                        view = n82Var;
                    }
                } else {
                    pub pubVar = new pub(sb3Var.getContext());
                    xyb.W(pubVar.getTextView(), vxb.j7, rxbVar);
                    xyb.h(vxb.X5, rxbVar, pubVar);
                    view = pubVar;
                }
                return new kf9(view);
            case 1:
                ef6 ef6Var = (ef6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view3 = new tl5(context3);
                } else if (i == 1) {
                    view3 = new cf6(ef6Var, context3);
                } else if (i == 2) {
                    view3 = new xe6(context3);
                } else if (i == 3 || i == 4) {
                    view3 = new df6(ef6Var, context3);
                } else if (i == 5) {
                    view3 = new pub(23, null, context3, false, true);
                }
                return new kf9(view3);
            default:
                gd9 gd9Var = (gd9) obj;
                if (i == 1) {
                    gd9Var.S = new FrameLayout(gd9Var.getContext());
                    tt8 tt8Var = new tt8(0, null, gd9Var.getContext());
                    gd9Var.v0 = tt8Var;
                    int v0 = vxb.v0(null, vxb.z8, false);
                    int i4 = vxb.b5;
                    tt8Var.setColor(hp2.f(0.7f, v0, vxb.v0(null, i4, false)));
                    xyb.s(gd9Var.v0, i4, null, PorterDuff.Mode.MULTIPLY);
                    gd9Var.v0.setScaleX(0.0f);
                    gd9Var.v0.setScaleY(0.0f);
                    gd9Var.v0.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
                    gd9Var.S.addView(gd9Var.v0, x2f.e(26, 26, 17));
                    gd9Var.v0.setOnClickListener(new View.OnClickListener(this) { // from class: wc9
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
                                    gd9 gd9Var2 = (gd9) qb3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new ot8(gd9Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((gd9) qb3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = gd9Var.S;
                } else if (i != 2) {
                    view2 = new ed9(gd9Var, gd9Var.getContext());
                } else {
                    gd9Var.T = new j7a(gd9Var, gd9Var.getContext());
                    d83 d83Var = new d83(gd9Var, gd9Var.getContext());
                    gd9Var.w0 = d83Var;
                    d83Var.setImageResource(R.drawable.msg_reactions_expand);
                    gd9Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    byte b5 = gd9Var.N0;
                    if (b5 == 1 || b5 == 2 || b5 == 4) {
                        gd9Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                    } else {
                        xyb.s(gd9Var.w0, vxb.b5, null, PorterDuff.Mode.MULTIPLY);
                    }
                    d83 d83Var2 = gd9Var.w0;
                    int M = bm.M(28.0f);
                    int i5 = vxb.c6;
                    xyb.R(d83Var2, vxb.f0(M, 0, hp2.o(vxb.v0(null, i5, false), 40)), null, xyb.g(i5, 40), null);
                    gd9Var.w0.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
                    gd9Var.w0.setContentDescription(fi6.M0(2131754879, null));
                    gd9Var.T.addView(gd9Var.w0, x2f.e(30, 30, 17));
                    gd9Var.w0.setOnClickListener(new View.OnClickListener(this) { // from class: wc9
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
                                    gd9 gd9Var2 = (gd9) qb3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new ot8(gd9Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((gd9) qb3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = gd9Var.T;
                }
                int topOffset = ((gd9Var.getLayoutParams().height - ((int) gd9Var.getTopOffset())) - gd9Var.getPaddingTop()) - gd9Var.getPaddingBottom();
                view2.setLayoutParams(new ng9(topOffset - bm.M(12.0f), topOffset));
                return new kf9(view2);
        }
    }

    @Override // fg9
    public final void y(bh9 bh9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((gd9) this.e).d;
                int i = bh9Var.f;
                if ((i == 0 || i == 3) && (b = bh9Var.b()) >= 0 && b < arrayList.size()) {
                    ((ed9) bh9Var.a).f(((xc9) arrayList.get(b)).c, false);
                    break;
                }
                break;
        }
    }
}
