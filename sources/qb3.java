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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qb3 extends oa {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qb3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        switch (this.d) {
            case 0:
                nb3 nb3Var = (nb3) ((sb3) this.e).l3.get(eh9Var.b());
                int i = nb3Var.a;
                if (i != 5) {
                    if (i != 2 || nb3Var.h == -1) {
                        break;
                    }
                }
                break;
            case 1:
                int i2 = eh9Var.f;
                if (i2 != 4 && i2 != 3 && i2 != 5) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // ig9
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((sb3) obj).l3.size();
            case 1:
                return ((gf6) obj).s.size();
            default:
                return ((jd9) obj).d.size();
        }
    }

    @Override // ig9
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((nb3) ((sb3) obj).l3.get(i)).a;
            case 1:
                ArrayList arrayList = ((gf6) obj).s;
                if (i < 0 || i >= arrayList.size()) {
                    return 2;
                }
                return ((af6) arrayList.get(i)).a;
            default:
                return ((ad9) ((jd9) obj).d.get(i)).a;
        }
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        float f;
        byte b = this.d;
        Boolean bool = null;
        Object obj = this.e;
        switch (b) {
            case 0:
                sb3 sb3Var = (sb3) obj;
                ArrayList arrayList = sb3Var.l3;
                int b2 = eh9Var.b();
                View view = eh9Var.a;
                nb3 nb3Var = (nb3) arrayList.get(b2);
                int i2 = eh9Var.f;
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
                                        ((wub) view).k(nb3Var.f.toString(), false);
                                        break;
                                    }
                                } else {
                                    ((vl5) view).setText(nb3Var.f);
                                    break;
                                }
                            } else {
                                ((mvb) view).setText(nb3Var.f);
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
                                boolean o = cyb.I.o();
                                xb7 xb7Var = new xb7((byte) 1);
                                xb7Var.b(i3, i4);
                                xb7Var.b = o;
                                imageView.setBackground(xb7Var);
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
                ArrayList arrayList2 = ((gf6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    af6 af6Var = (af6) arrayList2.get(i);
                    int i8 = eh9Var.f;
                    View view2 = eh9Var.a;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (i8 != 3 && i8 != 4) {
                                    if (i8 == 5) {
                                        wub wubVar = (wub) view2;
                                        if (af6Var.f) {
                                            wubVar.l(af6Var.c, lj7.e1().getBoolean("view_animations", true), false);
                                            break;
                                        }
                                    }
                                } else {
                                    int i9 = i + 1;
                                    boolean z2 = i9 < arrayList2.size() && ((af6) arrayList2.get(i9)).a != 2;
                                    ff6 ff6Var = (ff6) view2;
                                    Switch r2 = ff6Var.f;
                                    ImageView imageView3 = ff6Var.e;
                                    jo joVar = ff6Var.d;
                                    ImageView imageView4 = ff6Var.a;
                                    ac acVar = ff6Var.c;
                                    int i10 = af6Var.a;
                                    String str2 = af6Var.c;
                                    int i11 = af6Var.e;
                                    yi2 yi2Var = ff6Var.h;
                                    if (i10 == 3) {
                                        yi2Var.setVisibility(8);
                                        imageView4.setVisibility(0);
                                        imageView4.setImageResource(af6Var.d);
                                        acVar.setText(str2);
                                        boolean z3 = Integer.bitCount(i11) > 1;
                                        ff6Var.w = z3;
                                        if (z3) {
                                            ff6Var.c(af6Var, false);
                                            joVar.setVisibility(0);
                                            imageView3.setVisibility(0);
                                        } else {
                                            joVar.setVisibility(8);
                                            imageView3.setVisibility(8);
                                        }
                                        acVar.setTranslationX(0.0f);
                                        r2.setVisibility(0);
                                        r2.c(ye6.e(i11), false);
                                        ff6Var.r = Integer.bitCount(i11) > 1;
                                    } else {
                                        yi2Var.setVisibility(0);
                                        yi2Var.a(ye6.e(i11), false);
                                        imageView4.setVisibility(8);
                                        r2.setVisibility(8);
                                        joVar.setVisibility(8);
                                        imageView3.setVisibility(8);
                                        acVar.setText(str2);
                                        acVar.setTranslationX(bm.M(41.0f) * (hi6.a0 ? -2.2f : 1.0f));
                                        ff6Var.w = false;
                                        ff6Var.r = false;
                                    }
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ff6Var.b.getLayoutParams();
                                    if (af6Var.a == 3) {
                                        f = (hi6.a0 ? 64 : 75) + 4;
                                    } else {
                                        f = 8.0f;
                                    }
                                    marginLayoutParams.rightMargin = bm.M(f);
                                    ff6Var.n = z2;
                                    ff6Var.setWillNotDraw((z2 || ff6Var.r) ? false : true);
                                    ff6Var.b(ye6.f(), false);
                                    break;
                                }
                            } else {
                                mvb mvbVar = (mvb) view2;
                                String str3 = af6Var.c;
                                if (TextUtils.isEmpty(str3)) {
                                    mvbVar.setFixedSize(12);
                                } else {
                                    mvbVar.setFixedSize(0);
                                }
                                mvbVar.setText(str3);
                                mvbVar.setContentDescription(str3);
                                mvbVar.setBackground(null);
                                break;
                            }
                        } else {
                            ((ef6) view2).a();
                            break;
                        }
                    } else {
                        ((vl5) view2).setText(af6Var.c);
                        break;
                    }
                }
                break;
            default:
                int i12 = eh9Var.f;
                if (i12 == 0 || i12 == 3) {
                    hd9 hd9Var = (hd9) eh9Var.a;
                    hd9Var.setScaleX(1.0f);
                    hd9Var.setScaleY(1.0f);
                    hd9Var.d(i, ((ad9) ((jd9) obj).d.get(i)).c);
                    break;
                }
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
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
                yxb yxbVar = sb3Var.o2;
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
                    ezb.X(textView, cyb.s6, null);
                    ub3Var.addView(textView, h3f.d(-1, -2.0f, rv7.D1, 24.0f, 0.0f, 24.0f, 14.0f));
                    ub3Var.setTag(-33024);
                    view = ub3Var;
                } else if (i == 3) {
                    view = new mvb(sb3Var.getContext());
                } else if (i == 4) {
                    View vl5Var = new vl5(sb3Var.getContext());
                    ezb.h(cyb.X5, yxbVar, vl5Var);
                    view = vl5Var;
                } else if (i != 5) {
                    byte b4 = 6;
                    if (i == 6) {
                        tb3 tb3Var = new tb3(sb3Var.getContext());
                        tb3Var.a = new Path();
                        Paint paint = new Paint(1);
                        tb3Var.b = paint;
                        tb3Var.c = true;
                        paint.setShadowLayer(bm.M(1.0f), 0.0f, bm.M(-0.66f), 251658240);
                        paint.setColor(cyb.v0(null, cyb.X5, false));
                        view = tb3Var;
                    } else if (i != 7) {
                        view = new lb3(sb3Var.x3, sb3Var.getContext());
                    } else {
                        View n82Var = new n82(sb3Var.getContext(), b4);
                        int i2 = cyb.X5;
                        int i3 = sb3.y3;
                        ezb.h(i2, sb3Var.o2, n82Var);
                        view = n82Var;
                    }
                } else {
                    wub wubVar = new wub(sb3Var.getContext());
                    ezb.W(wubVar.getTextView(), cyb.j7, yxbVar);
                    ezb.h(cyb.X5, yxbVar, wubVar);
                    view = wubVar;
                }
                return new nf9(view);
            case 1:
                gf6 gf6Var = (gf6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view3 = new vl5(context3);
                } else if (i == 1) {
                    view3 = new ef6(gf6Var, context3);
                } else if (i == 2) {
                    view3 = new ze6(context3);
                } else if (i == 3 || i == 4) {
                    view3 = new ff6(gf6Var, context3);
                } else if (i == 5) {
                    view3 = new wub(23, null, context3, false, true);
                }
                return new nf9(view3);
            default:
                jd9 jd9Var = (jd9) obj;
                if (i == 1) {
                    jd9Var.S = new FrameLayout(jd9Var.getContext());
                    wt8 wt8Var = new wt8(0, null, jd9Var.getContext());
                    jd9Var.v0 = wt8Var;
                    int v0 = cyb.v0(null, cyb.z8, false);
                    int i4 = cyb.b5;
                    wt8Var.setColor(hp2.f(0.7f, v0, cyb.v0(null, i4, false)));
                    ezb.s(jd9Var.v0, i4, null, PorterDuff.Mode.MULTIPLY);
                    jd9Var.v0.setScaleX(0.0f);
                    jd9Var.v0.setScaleY(0.0f);
                    jd9Var.v0.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
                    jd9Var.S.addView(jd9Var.v0, h3f.e(26, 26, 17));
                    jd9Var.v0.setOnClickListener(new View.OnClickListener(this) { // from class: zc9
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
                                    jd9 jd9Var2 = (jd9) qb3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new rt8(jd9Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((jd9) qb3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = jd9Var.S;
                } else if (i != 2) {
                    view2 = new hd9(jd9Var, jd9Var.getContext());
                } else {
                    jd9Var.T = new m7a(jd9Var, jd9Var.getContext());
                    d83 d83Var = new d83(jd9Var, jd9Var.getContext());
                    jd9Var.w0 = d83Var;
                    d83Var.setImageResource(R.drawable.msg_reactions_expand);
                    jd9Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    byte b5 = jd9Var.N0;
                    if (b5 == 1 || b5 == 2 || b5 == 4) {
                        jd9Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                    } else {
                        ezb.s(jd9Var.w0, cyb.b5, null, PorterDuff.Mode.MULTIPLY);
                    }
                    d83 d83Var2 = jd9Var.w0;
                    int M = bm.M(28.0f);
                    int i5 = cyb.c6;
                    ezb.R(d83Var2, cyb.f0(M, 0, hp2.o(cyb.v0(null, i5, false), 40)), null, ezb.g(i5, 40), null);
                    jd9Var.w0.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
                    jd9Var.w0.setContentDescription(hi6.M0(2131754879, null));
                    jd9Var.T.addView(jd9Var.w0, h3f.e(30, 30, 17));
                    jd9Var.w0.setOnClickListener(new View.OnClickListener(this) { // from class: zc9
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
                                    jd9 jd9Var2 = (jd9) qb3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new rt8(jd9Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((jd9) qb3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = jd9Var.T;
                }
                int topOffset = ((jd9Var.getLayoutParams().height - ((int) jd9Var.getTopOffset())) - jd9Var.getPaddingTop()) - jd9Var.getPaddingBottom();
                view2.setLayoutParams(new qg9(topOffset - bm.M(12.0f), topOffset));
                return new nf9(view2);
        }
    }

    @Override // ig9
    public final void y(eh9 eh9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((jd9) this.e).d;
                int i = eh9Var.f;
                if ((i == 0 || i == 3) && (b = eh9Var.b()) >= 0 && b < arrayList.size()) {
                    ((hd9) eh9Var.a).f(((ad9) arrayList.get(b)).c, false);
                    break;
                }
                break;
        }
    }
}
