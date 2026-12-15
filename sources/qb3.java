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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qb3 extends oa {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qb3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        switch (this.d) {
            case 0:
                nb3 nb3Var = (nb3) ((sb3) this.e).l3.get(hh9Var.b());
                int i = nb3Var.a;
                if (i != 5) {
                    if (i != 2 || nb3Var.h == -1) {
                        break;
                    }
                }
                break;
            case 1:
                int i2 = hh9Var.f;
                if (i2 != 4 && i2 != 3 && i2 != 5) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // lg9
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((sb3) obj).l3.size();
            case 1:
                return ((jf6) obj).s.size();
            default:
                return ((md9) obj).d.size();
        }
    }

    @Override // lg9
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((nb3) ((sb3) obj).l3.get(i)).a;
            case 1:
                ArrayList arrayList = ((jf6) obj).s;
                if (i < 0 || i >= arrayList.size()) {
                    return 2;
                }
                return ((df6) arrayList.get(i)).a;
            default:
                return ((dd9) ((md9) obj).d.get(i)).a;
        }
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        float f;
        byte b = this.d;
        Boolean bool = null;
        Object obj = this.e;
        switch (b) {
            case 0:
                sb3 sb3Var = (sb3) obj;
                ArrayList arrayList = sb3Var.l3;
                int b2 = hh9Var.b();
                View view = hh9Var.a;
                nb3 nb3Var = (nb3) arrayList.get(b2);
                int i2 = hh9Var.f;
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
                                        ((avb) view).k(nb3Var.f.toString(), false);
                                        break;
                                    }
                                } else {
                                    ((yl5) view).setText(nb3Var.f);
                                    break;
                                }
                            } else {
                                ((qvb) view).setText(nb3Var.f);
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
                                boolean o = gyb.I.o();
                                ac7 ac7Var = new ac7((byte) 1);
                                ac7Var.b(i3, i4);
                                ac7Var.b = o;
                                imageView.setBackground(ac7Var);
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
                ArrayList arrayList2 = ((jf6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    df6 df6Var = (df6) arrayList2.get(i);
                    int i8 = hh9Var.f;
                    View view2 = hh9Var.a;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (i8 != 3 && i8 != 4) {
                                    if (i8 == 5) {
                                        avb avbVar = (avb) view2;
                                        if (df6Var.f) {
                                            avbVar.l(df6Var.c, oj7.e1().getBoolean("view_animations", true), false);
                                            break;
                                        }
                                    }
                                } else {
                                    int i9 = i + 1;
                                    boolean z2 = i9 < arrayList2.size() && ((df6) arrayList2.get(i9)).a != 2;
                                    if6 if6Var = (if6) view2;
                                    Switch r2 = if6Var.f;
                                    ImageView imageView3 = if6Var.e;
                                    jo joVar = if6Var.d;
                                    ImageView imageView4 = if6Var.a;
                                    ac acVar = if6Var.c;
                                    int i10 = df6Var.a;
                                    String str2 = df6Var.c;
                                    int i11 = df6Var.e;
                                    yi2 yi2Var = if6Var.h;
                                    if (i10 == 3) {
                                        yi2Var.setVisibility(8);
                                        imageView4.setVisibility(0);
                                        imageView4.setImageResource(df6Var.d);
                                        acVar.setText(str2);
                                        boolean z3 = Integer.bitCount(i11) > 1;
                                        if6Var.w = z3;
                                        if (z3) {
                                            if6Var.c(df6Var, false);
                                            joVar.setVisibility(0);
                                            imageView3.setVisibility(0);
                                        } else {
                                            joVar.setVisibility(8);
                                            imageView3.setVisibility(8);
                                        }
                                        acVar.setTranslationX(0.0f);
                                        r2.setVisibility(0);
                                        r2.c(bf6.e(i11), false);
                                        if6Var.r = Integer.bitCount(i11) > 1;
                                    } else {
                                        yi2Var.setVisibility(0);
                                        yi2Var.a(bf6.e(i11), false);
                                        imageView4.setVisibility(8);
                                        r2.setVisibility(8);
                                        joVar.setVisibility(8);
                                        imageView3.setVisibility(8);
                                        acVar.setText(str2);
                                        acVar.setTranslationX(bm.M(41.0f) * (ki6.a0 ? -2.2f : 1.0f));
                                        if6Var.w = false;
                                        if6Var.r = false;
                                    }
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) if6Var.b.getLayoutParams();
                                    if (df6Var.a == 3) {
                                        f = (ki6.a0 ? 64 : 75) + 4;
                                    } else {
                                        f = 8.0f;
                                    }
                                    marginLayoutParams.rightMargin = bm.M(f);
                                    if6Var.n = z2;
                                    if6Var.setWillNotDraw((z2 || if6Var.r) ? false : true);
                                    if6Var.b(bf6.f(), false);
                                    break;
                                }
                            } else {
                                qvb qvbVar = (qvb) view2;
                                String str3 = df6Var.c;
                                if (TextUtils.isEmpty(str3)) {
                                    qvbVar.setFixedSize(12);
                                } else {
                                    qvbVar.setFixedSize(0);
                                }
                                qvbVar.setText(str3);
                                qvbVar.setContentDescription(str3);
                                qvbVar.setBackground(null);
                                break;
                            }
                        } else {
                            ((hf6) view2).a();
                            break;
                        }
                    } else {
                        ((yl5) view2).setText(df6Var.c);
                        break;
                    }
                }
                break;
            default:
                int i12 = hh9Var.f;
                if (i12 == 0 || i12 == 3) {
                    kd9 kd9Var = (kd9) hh9Var.a;
                    kd9Var.setScaleX(1.0f);
                    kd9Var.setScaleY(1.0f);
                    kd9Var.d(i, ((dd9) ((md9) obj).d.get(i)).c);
                    break;
                }
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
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
                cyb cybVar = sb3Var.o2;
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
                    izb.X(textView, gyb.s6, null);
                    ub3Var.addView(textView, l3f.d(-1, -2.0f, uv7.D1, 24.0f, 0.0f, 24.0f, 14.0f));
                    ub3Var.setTag(-33024);
                    view = ub3Var;
                } else if (i == 3) {
                    view = new qvb(sb3Var.getContext());
                } else if (i == 4) {
                    View yl5Var = new yl5(sb3Var.getContext());
                    izb.h(gyb.X5, cybVar, yl5Var);
                    view = yl5Var;
                } else if (i != 5) {
                    byte b4 = 6;
                    if (i == 6) {
                        tb3 tb3Var = new tb3(sb3Var.getContext());
                        tb3Var.a = new Path();
                        Paint paint = new Paint(1);
                        tb3Var.b = paint;
                        tb3Var.c = true;
                        paint.setShadowLayer(bm.M(1.0f), 0.0f, bm.M(-0.66f), 251658240);
                        paint.setColor(gyb.v0(null, gyb.X5, false));
                        view = tb3Var;
                    } else if (i != 7) {
                        view = new lb3(sb3Var.x3, sb3Var.getContext());
                    } else {
                        View n82Var = new n82(sb3Var.getContext(), b4);
                        int i2 = gyb.X5;
                        int i3 = sb3.y3;
                        izb.h(i2, sb3Var.o2, n82Var);
                        view = n82Var;
                    }
                } else {
                    avb avbVar = new avb(sb3Var.getContext());
                    izb.W(avbVar.getTextView(), gyb.j7, cybVar);
                    izb.h(gyb.X5, cybVar, avbVar);
                    view = avbVar;
                }
                return new qf9(view);
            case 1:
                jf6 jf6Var = (jf6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view3 = new yl5(context3);
                } else if (i == 1) {
                    view3 = new hf6(jf6Var, context3);
                } else if (i == 2) {
                    view3 = new cf6(context3);
                } else if (i == 3 || i == 4) {
                    view3 = new if6(jf6Var, context3);
                } else if (i == 5) {
                    view3 = new avb(23, null, context3, false, true);
                }
                return new qf9(view3);
            default:
                md9 md9Var = (md9) obj;
                if (i == 1) {
                    md9Var.S = new FrameLayout(md9Var.getContext());
                    zt8 zt8Var = new zt8(0, null, md9Var.getContext());
                    md9Var.v0 = zt8Var;
                    int v0 = gyb.v0(null, gyb.z8, false);
                    int i4 = gyb.b5;
                    zt8Var.setColor(hp2.f(0.7f, v0, gyb.v0(null, i4, false)));
                    izb.s(md9Var.v0, i4, null, PorterDuff.Mode.MULTIPLY);
                    md9Var.v0.setScaleX(0.0f);
                    md9Var.v0.setScaleY(0.0f);
                    md9Var.v0.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
                    md9Var.S.addView(md9Var.v0, l3f.e(26, 26, 17));
                    md9Var.v0.setOnClickListener(new View.OnClickListener(this) { // from class: cd9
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
                                    md9 md9Var2 = (md9) qb3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new ut8(md9Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((md9) qb3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = md9Var.S;
                } else if (i != 2) {
                    view2 = new kd9(md9Var, md9Var.getContext());
                } else {
                    md9Var.T = new p7a(md9Var, md9Var.getContext());
                    d83 d83Var = new d83(md9Var, md9Var.getContext());
                    md9Var.w0 = d83Var;
                    d83Var.setImageResource(R.drawable.msg_reactions_expand);
                    md9Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    byte b5 = md9Var.N0;
                    if (b5 == 1 || b5 == 2 || b5 == 4) {
                        md9Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                    } else {
                        izb.s(md9Var.w0, gyb.b5, null, PorterDuff.Mode.MULTIPLY);
                    }
                    d83 d83Var2 = md9Var.w0;
                    int M = bm.M(28.0f);
                    int i5 = gyb.c6;
                    izb.R(d83Var2, gyb.f0(M, 0, hp2.o(gyb.v0(null, i5, false), 40)), null, izb.g(i5, 40), null);
                    md9Var.w0.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
                    md9Var.w0.setContentDescription(ki6.M0(2131754879, null));
                    md9Var.T.addView(md9Var.w0, l3f.e(30, 30, 17));
                    md9Var.w0.setOnClickListener(new View.OnClickListener(this) { // from class: cd9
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
                                    md9 md9Var2 = (md9) qb3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new ut8(md9Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((md9) qb3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = md9Var.T;
                }
                int topOffset = ((md9Var.getLayoutParams().height - ((int) md9Var.getTopOffset())) - md9Var.getPaddingTop()) - md9Var.getPaddingBottom();
                view2.setLayoutParams(new tg9(topOffset - bm.M(12.0f), topOffset));
                return new qf9(view2);
        }
    }

    @Override // lg9
    public final void y(hh9 hh9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((md9) this.e).d;
                int i = hh9Var.f;
                if ((i == 0 || i == 3) && (b = hh9Var.b()) >= 0 && b < arrayList.size()) {
                    ((kd9) hh9Var.a).f(((dd9) arrayList.get(b)).c, false);
                    break;
                }
                break;
        }
    }
}
