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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ua3 extends la {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ua3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        switch (this.d) {
            case 0:
                ra3 ra3Var = (ra3) ((wa3) this.e).k3.get(ue9Var.b());
                int i = ra3Var.a;
                if (i != 5) {
                    if (i != 2 || ra3Var.h == -1) {
                        break;
                    }
                }
                break;
            case 1:
                int i2 = ue9Var.f;
                if (i2 != 4 && i2 != 3 && i2 != 5) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // yd9
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((wa3) obj).k3.size();
            case 1:
                return ((zc6) obj).s.size();
            default:
                return ((za9) obj).d.size();
        }
    }

    @Override // yd9
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((ra3) ((wa3) obj).k3.get(i)).a;
            case 1:
                ArrayList arrayList = ((zc6) obj).s;
                if (i < 0 || i >= arrayList.size()) {
                    return 2;
                }
                return ((tc6) arrayList.get(i)).a;
            default:
                return ((qa9) ((za9) obj).d.get(i)).a;
        }
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        float f;
        byte b = this.d;
        Boolean bool = null;
        Object obj = this.e;
        switch (b) {
            case 0:
                wa3 wa3Var = (wa3) obj;
                ArrayList arrayList = wa3Var.k3;
                int b2 = ue9Var.b();
                View view = ue9Var.a;
                ra3 ra3Var = (ra3) arrayList.get(b2);
                int i2 = ue9Var.f;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    if (i2 != 5) {
                                        if (i2 == 6) {
                                            ((xa3) view).setTop(true);
                                            break;
                                        }
                                    } else {
                                        ((dsb) view).k(ra3Var.f.toString(), false);
                                        break;
                                    }
                                } else {
                                    ((pj5) view).setText(ra3Var.f);
                                    break;
                                }
                            } else {
                                ((tsb) view).setText(ra3Var.f);
                                break;
                            }
                        } else {
                            pa3 pa3Var = (pa3) view;
                            int i3 = ra3Var.d;
                            int i4 = ra3Var.e;
                            int i5 = ra3Var.c;
                            CharSequence charSequence = ra3Var.f;
                            String str = ra3Var.g;
                            int i6 = i + 1;
                            boolean z = i6 < b() && ((ra3) arrayList.get(i6)).a == i2;
                            ImageView imageView = pa3Var.a;
                            if (i5 == 0) {
                                imageView.setVisibility(8);
                            } else {
                                imageView.setVisibility(0);
                                boolean o = lvb.I.o();
                                ba7 ba7Var = new ba7((byte) 1);
                                ba7Var.b(i3, i4);
                                ba7Var.b = o;
                                imageView.setBackground(ba7Var);
                                imageView.setImageResource(i5);
                            }
                            pa3Var.b.setText(charSequence);
                            pa3Var.d.setText(str);
                            pa3Var.e = z;
                            pa3Var.setWillNotDraw(!z);
                            int i7 = ra3Var.h;
                            if (i7 >= 0) {
                                va3[] va3VarArr = wa3Var.o3;
                                if (i7 >= va3VarArr.length || va3VarArr[i7].c > 0) {
                                    bool = Boolean.valueOf(wa3Var.q3[i7]);
                                }
                            }
                            ImageView imageView2 = pa3Var.c;
                            if (bool != null) {
                                imageView2.setVisibility(0);
                                imageView2.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(360L).setInterpolator(j63.h).start();
                                break;
                            } else {
                                imageView2.setVisibility(8);
                                break;
                            }
                        }
                    } else {
                        ((ya3) view).a.setText(ra3Var.f);
                        break;
                    }
                } else {
                    y61 y61Var = (y61) view;
                    if (wa3Var.o3 != null) {
                        y61Var.e(wa3Var.r3, wa3Var.f3, wa3Var.p3);
                    }
                    wa3Var.f3 = false;
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = ((zc6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    tc6 tc6Var = (tc6) arrayList2.get(i);
                    int i8 = ue9Var.f;
                    View view2 = ue9Var.a;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (i8 != 3 && i8 != 4) {
                                    if (i8 == 5) {
                                        dsb dsbVar = (dsb) view2;
                                        if (tc6Var.f) {
                                            dsbVar.l(tc6Var.c, kh7.e1().getBoolean("view_animations", true), false);
                                            break;
                                        }
                                    }
                                } else {
                                    int i9 = i + 1;
                                    boolean z2 = i9 < arrayList2.size() && ((tc6) arrayList2.get(i9)).a != 2;
                                    yc6 yc6Var = (yc6) view2;
                                    Switch r2 = yc6Var.f;
                                    ImageView imageView3 = yc6Var.e;
                                    vn vnVar = yc6Var.d;
                                    ImageView imageView4 = yc6Var.a;
                                    xb xbVar = yc6Var.c;
                                    int i10 = tc6Var.a;
                                    String str2 = tc6Var.c;
                                    int i11 = tc6Var.e;
                                    di2 di2Var = yc6Var.h;
                                    if (i10 == 3) {
                                        di2Var.setVisibility(8);
                                        imageView4.setVisibility(0);
                                        imageView4.setImageResource(tc6Var.d);
                                        xbVar.setText(str2);
                                        boolean z3 = Integer.bitCount(i11) > 1;
                                        yc6Var.w = z3;
                                        if (z3) {
                                            yc6Var.c(tc6Var, false);
                                            vnVar.setVisibility(0);
                                            imageView3.setVisibility(0);
                                        } else {
                                            vnVar.setVisibility(8);
                                            imageView3.setVisibility(8);
                                        }
                                        xbVar.setTranslationX(0.0f);
                                        r2.setVisibility(0);
                                        r2.c(rc6.e(i11), false);
                                        yc6Var.r = Integer.bitCount(i11) > 1;
                                    } else {
                                        di2Var.setVisibility(0);
                                        di2Var.a(rc6.e(i11), false);
                                        imageView4.setVisibility(8);
                                        r2.setVisibility(8);
                                        vnVar.setVisibility(8);
                                        imageView3.setVisibility(8);
                                        xbVar.setText(str2);
                                        xbVar.setTranslationX(pl.M(41.0f) * (ag6.a0 ? -2.2f : 1.0f));
                                        yc6Var.w = false;
                                        yc6Var.r = false;
                                    }
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) yc6Var.b.getLayoutParams();
                                    if (tc6Var.a == 3) {
                                        f = (ag6.a0 ? 64 : 75) + 4;
                                    } else {
                                        f = 8.0f;
                                    }
                                    marginLayoutParams.rightMargin = pl.M(f);
                                    yc6Var.n = z2;
                                    yc6Var.setWillNotDraw((z2 || yc6Var.r) ? false : true);
                                    yc6Var.b(rc6.f(), false);
                                    break;
                                }
                            } else {
                                tsb tsbVar = (tsb) view2;
                                String str3 = tc6Var.c;
                                if (TextUtils.isEmpty(str3)) {
                                    tsbVar.setFixedSize(12);
                                } else {
                                    tsbVar.setFixedSize(0);
                                }
                                tsbVar.setText(str3);
                                tsbVar.setContentDescription(str3);
                                tsbVar.setBackground(null);
                                break;
                            }
                        } else {
                            ((xc6) view2).a();
                            break;
                        }
                    } else {
                        ((pj5) view2).setText(tc6Var.c);
                        break;
                    }
                }
                break;
            default:
                int i12 = ue9Var.f;
                if (i12 == 0 || i12 == 3) {
                    xa9 xa9Var = (xa9) ue9Var.a;
                    xa9Var.setScaleX(1.0f);
                    xa9Var.setScaleY(1.0f);
                    xa9Var.d(i, ((qa9) ((za9) obj).d.get(i)).c);
                    break;
                }
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.d;
        Object obj = this.e;
        View view3 = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                wa3 wa3Var = (wa3) obj;
                hvb hvbVar = wa3Var.o2;
                if (i == 0) {
                    Context context = wa3Var.getContext();
                    int[] iArr = za3.s;
                    ta3 ta3Var = new ta3(this, context, iArr.length, iArr, za3.w);
                    wa3Var.v3 = ta3Var;
                    ta3Var.setInterceptTouch(false);
                    View view4 = wa3Var.v3;
                    view4.setTag(-33024);
                    view = view4;
                } else if (i == 1) {
                    Context context2 = wa3Var.getContext();
                    ya3 ya3Var = new ya3(context2);
                    TextView textView = new TextView(context2);
                    ya3Var.a = textView;
                    textView.setGravity(17);
                    textView.setTextSize(1, 13.0f);
                    jwb.X(textView, lvb.y6, null);
                    ya3Var.addView(textView, j0f.d(-1, -2.0f, rt7.D1, 24.0f, 0.0f, 24.0f, 14.0f));
                    ya3Var.setTag(-33024);
                    view = ya3Var;
                } else if (i == 3) {
                    view = new tsb(wa3Var.getContext());
                } else if (i == 4) {
                    View pj5Var = new pj5(wa3Var.getContext());
                    jwb.h(lvb.d6, hvbVar, pj5Var);
                    view = pj5Var;
                } else if (i != 5) {
                    byte b4 = 6;
                    if (i == 6) {
                        xa3 xa3Var = new xa3(wa3Var.getContext());
                        xa3Var.a = new Path();
                        Paint paint = new Paint(1);
                        xa3Var.b = paint;
                        xa3Var.c = true;
                        paint.setShadowLayer(pl.M(1.0f), 0.0f, pl.M(-0.66f), 251658240);
                        paint.setColor(lvb.w0(null, lvb.d6, false));
                        view = xa3Var;
                    } else if (i != 7) {
                        view = new pa3(wa3Var.w3, wa3Var.getContext());
                    } else {
                        View h82Var = new h82(wa3Var.getContext(), b4);
                        int i2 = lvb.d6;
                        int i3 = wa3.x3;
                        jwb.h(i2, wa3Var.o2, h82Var);
                        view = h82Var;
                    }
                } else {
                    dsb dsbVar = new dsb(wa3Var.getContext());
                    jwb.W(dsbVar.getTextView(), lvb.p7, hvbVar);
                    jwb.h(lvb.d6, hvbVar, dsbVar);
                    view = dsbVar;
                }
                return new dd9(view);
            case 1:
                zc6 zc6Var = (zc6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view3 = new pj5(context3);
                } else if (i == 1) {
                    view3 = new xc6(zc6Var, context3);
                } else if (i == 2) {
                    view3 = new sc6(context3);
                } else if (i == 3 || i == 4) {
                    view3 = new yc6(zc6Var, context3);
                } else if (i == 5) {
                    view3 = new dsb(23, null, context3, false, true);
                }
                return new dd9(view3);
            default:
                za9 za9Var = (za9) obj;
                if (i == 1) {
                    za9Var.S = new FrameLayout(za9Var.getContext());
                    rr8 rr8Var = new rr8(0, null, za9Var.getContext());
                    za9Var.v0 = rr8Var;
                    int w0 = lvb.w0(null, lvb.F8, false);
                    int i4 = lvb.h5;
                    rr8Var.setColor(mo2.f(0.7f, w0, lvb.w0(null, i4, false)));
                    jwb.s(za9Var.v0, i4, null, PorterDuff.Mode.MULTIPLY);
                    za9Var.v0.setScaleX(0.0f);
                    za9Var.v0.setScaleY(0.0f);
                    za9Var.v0.setPadding(pl.M(1.0f), pl.M(1.0f), pl.M(1.0f), pl.M(1.0f));
                    za9Var.S.addView(za9Var.v0, j0f.e(26, 26, 17));
                    za9Var.v0.setOnClickListener(new View.OnClickListener(this) { // from class: pa9
                        public final /* synthetic */ ua3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b5 = b2;
                            ua3 ua3Var = this.b;
                            switch (b5) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    za9 za9Var2 = (za9) ua3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new mr8(za9Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((za9) ua3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = za9Var.S;
                } else if (i != 2) {
                    view2 = new xa9(za9Var, za9Var.getContext());
                } else {
                    za9Var.T = new fu(za9Var, za9Var.getContext());
                    h73 h73Var = new h73(za9Var, za9Var.getContext());
                    za9Var.w0 = h73Var;
                    h73Var.setImageResource(R.drawable.msg_reactions_expand);
                    za9Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    byte b5 = za9Var.N0;
                    if (b5 == 1 || b5 == 2 || b5 == 4) {
                        za9Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                    } else {
                        jwb.s(za9Var.w0, lvb.h5, null, PorterDuff.Mode.MULTIPLY);
                    }
                    h73 h73Var2 = za9Var.w0;
                    int M = pl.M(28.0f);
                    int i5 = lvb.i6;
                    jwb.R(h73Var2, lvb.h0(M, 0, mo2.o(lvb.w0(null, i5, false), 40)), null, jwb.g(i5, 40), null);
                    za9Var.w0.setPadding(pl.M(2.0f), pl.M(2.0f), pl.M(2.0f), pl.M(2.0f));
                    za9Var.w0.setContentDescription(ag6.M0(2131754879, null));
                    za9Var.T.addView(za9Var.w0, j0f.e(30, 30, 17));
                    za9Var.w0.setOnClickListener(new View.OnClickListener(this) { // from class: pa9
                        public final /* synthetic */ ua3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b52 = b3;
                            ua3 ua3Var = this.b;
                            switch (b52) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    za9 za9Var2 = (za9) ua3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new mr8(za9Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((za9) ua3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = za9Var.T;
                }
                int topOffset = ((za9Var.getLayoutParams().height - ((int) za9Var.getTopOffset())) - za9Var.getPaddingTop()) - za9Var.getPaddingBottom();
                view2.setLayoutParams(new ge9(topOffset - pl.M(12.0f), topOffset));
                return new dd9(view2);
        }
    }

    @Override // yd9
    public final void y(ue9 ue9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((za9) this.e).d;
                int i = ue9Var.f;
                if ((i == 0 || i == 3) && (b = ue9Var.b()) >= 0 && b < arrayList.size()) {
                    ((xa9) ue9Var.a).f(((qa9) arrayList.get(b)).c, false);
                    break;
                }
                break;
        }
    }
}
