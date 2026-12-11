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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cb3 extends na {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cb3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        switch (this.d) {
            case 0:
                za3 za3Var = (za3) ((eb3) this.e).l3.get(zf9Var.b());
                int i = za3Var.a;
                if (i != 5) {
                    if (i != 2 || za3Var.h == -1) {
                        break;
                    }
                }
                break;
            case 1:
                int i2 = zf9Var.f;
                if (i2 != 4 && i2 != 3 && i2 != 5) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // df9
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((eb3) obj).l3.size();
            case 1:
                return ((ie6) obj).s.size();
            default:
                return ((ec9) obj).d.size();
        }
    }

    @Override // df9
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((za3) ((eb3) obj).l3.get(i)).a;
            case 1:
                ArrayList arrayList = ((ie6) obj).s;
                if (i < 0 || i >= arrayList.size()) {
                    return 2;
                }
                return ((ce6) arrayList.get(i)).a;
            default:
                return ((vb9) ((ec9) obj).d.get(i)).a;
        }
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        float f;
        byte b = this.d;
        Boolean bool = null;
        Object obj = this.e;
        switch (b) {
            case 0:
                eb3 eb3Var = (eb3) obj;
                ArrayList arrayList = eb3Var.l3;
                int b2 = zf9Var.b();
                View view = zf9Var.a;
                za3 za3Var = (za3) arrayList.get(b2);
                int i2 = zf9Var.f;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    if (i2 != 5) {
                                        if (i2 == 6) {
                                            ((fb3) view).setTop(true);
                                            break;
                                        }
                                    } else {
                                        ((btb) view).k(za3Var.f.toString(), false);
                                        break;
                                    }
                                } else {
                                    ((yk5) view).setText(za3Var.f);
                                    break;
                                }
                            } else {
                                ((rtb) view).setText(za3Var.f);
                                break;
                            }
                        } else {
                            xa3 xa3Var = (xa3) view;
                            int i3 = za3Var.d;
                            int i4 = za3Var.e;
                            int i5 = za3Var.c;
                            CharSequence charSequence = za3Var.f;
                            String str = za3Var.g;
                            int i6 = i + 1;
                            boolean z = i6 < b() && ((za3) arrayList.get(i6)).a == i2;
                            ImageView imageView = xa3Var.a;
                            if (i5 == 0) {
                                imageView.setVisibility(8);
                            } else {
                                imageView.setVisibility(0);
                                boolean o = jwb.I.o();
                                za7 za7Var = new za7((byte) 1);
                                za7Var.b(i3, i4);
                                za7Var.b = o;
                                imageView.setBackground(za7Var);
                                imageView.setImageResource(i5);
                            }
                            xa3Var.b.setText(charSequence);
                            xa3Var.d.setText(str);
                            xa3Var.e = z;
                            xa3Var.setWillNotDraw(!z);
                            int i7 = za3Var.h;
                            if (i7 >= 0) {
                                db3[] db3VarArr = eb3Var.p3;
                                if (i7 >= db3VarArr.length || db3VarArr[i7].c > 0) {
                                    bool = Boolean.valueOf(eb3Var.r3[i7]);
                                }
                            }
                            ImageView imageView2 = xa3Var.c;
                            if (bool != null) {
                                imageView2.setVisibility(0);
                                imageView2.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(360L).setInterpolator(r63.h).start();
                                break;
                            } else {
                                imageView2.setVisibility(8);
                                break;
                            }
                        }
                    } else {
                        ((gb3) view).a.setText(za3Var.f);
                        break;
                    }
                } else {
                    i71 i71Var = (i71) view;
                    if (eb3Var.p3 != null) {
                        i71Var.e(eb3Var.s3, eb3Var.g3, eb3Var.q3);
                    }
                    eb3Var.g3 = false;
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = ((ie6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    ce6 ce6Var = (ce6) arrayList2.get(i);
                    int i8 = zf9Var.f;
                    View view2 = zf9Var.a;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (i8 != 3 && i8 != 4) {
                                    if (i8 == 5) {
                                        btb btbVar = (btb) view2;
                                        if (ce6Var.f) {
                                            btbVar.l(ce6Var.c, li7.e1().getBoolean("view_animations", true), false);
                                            break;
                                        }
                                    }
                                } else {
                                    int i9 = i + 1;
                                    boolean z2 = i9 < arrayList2.size() && ((ce6) arrayList2.get(i9)).a != 2;
                                    he6 he6Var = (he6) view2;
                                    Switch r2 = he6Var.f;
                                    ImageView imageView3 = he6Var.e;
                                    io ioVar = he6Var.d;
                                    ImageView imageView4 = he6Var.a;
                                    zb zbVar = he6Var.c;
                                    int i10 = ce6Var.a;
                                    String str2 = ce6Var.c;
                                    int i11 = ce6Var.e;
                                    mi2 mi2Var = he6Var.h;
                                    if (i10 == 3) {
                                        mi2Var.setVisibility(8);
                                        imageView4.setVisibility(0);
                                        imageView4.setImageResource(ce6Var.d);
                                        zbVar.setText(str2);
                                        boolean z3 = Integer.bitCount(i11) > 1;
                                        he6Var.w = z3;
                                        if (z3) {
                                            he6Var.c(ce6Var, false);
                                            ioVar.setVisibility(0);
                                            imageView3.setVisibility(0);
                                        } else {
                                            ioVar.setVisibility(8);
                                            imageView3.setVisibility(8);
                                        }
                                        zbVar.setTranslationX(0.0f);
                                        r2.setVisibility(0);
                                        r2.c(ae6.e(i11), false);
                                        he6Var.r = Integer.bitCount(i11) > 1;
                                    } else {
                                        mi2Var.setVisibility(0);
                                        mi2Var.a(ae6.e(i11), false);
                                        imageView4.setVisibility(8);
                                        r2.setVisibility(8);
                                        ioVar.setVisibility(8);
                                        imageView3.setVisibility(8);
                                        zbVar.setText(str2);
                                        zbVar.setTranslationX(am.M(41.0f) * (jh6.a0 ? -2.2f : 1.0f));
                                        he6Var.w = false;
                                        he6Var.r = false;
                                    }
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) he6Var.b.getLayoutParams();
                                    if (ce6Var.a == 3) {
                                        f = (jh6.a0 ? 64 : 75) + 4;
                                    } else {
                                        f = 8.0f;
                                    }
                                    marginLayoutParams.rightMargin = am.M(f);
                                    he6Var.n = z2;
                                    he6Var.setWillNotDraw((z2 || he6Var.r) ? false : true);
                                    he6Var.b(ae6.f(), false);
                                    break;
                                }
                            } else {
                                rtb rtbVar = (rtb) view2;
                                String str3 = ce6Var.c;
                                if (TextUtils.isEmpty(str3)) {
                                    rtbVar.setFixedSize(12);
                                } else {
                                    rtbVar.setFixedSize(0);
                                }
                                rtbVar.setText(str3);
                                rtbVar.setContentDescription(str3);
                                rtbVar.setBackground(null);
                                break;
                            }
                        } else {
                            ((ge6) view2).a();
                            break;
                        }
                    } else {
                        ((yk5) view2).setText(ce6Var.c);
                        break;
                    }
                }
                break;
            default:
                int i12 = zf9Var.f;
                if (i12 == 0 || i12 == 3) {
                    cc9 cc9Var = (cc9) zf9Var.a;
                    cc9Var.setScaleX(1.0f);
                    cc9Var.setScaleY(1.0f);
                    cc9Var.d(i, ((vb9) ((ec9) obj).d.get(i)).c);
                    break;
                }
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.d;
        Object obj = this.e;
        View view3 = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                eb3 eb3Var = (eb3) obj;
                ewb ewbVar = eb3Var.o2;
                if (i == 0) {
                    Context context = eb3Var.getContext();
                    int[] iArr = hb3.s;
                    bb3 bb3Var = new bb3(this, context, iArr.length, iArr, hb3.w);
                    eb3Var.w3 = bb3Var;
                    bb3Var.setInterceptTouch(false);
                    View view4 = eb3Var.w3;
                    view4.setTag(-33024);
                    view = view4;
                } else if (i == 1) {
                    Context context2 = eb3Var.getContext();
                    gb3 gb3Var = new gb3(context2);
                    TextView textView = new TextView(context2);
                    gb3Var.a = textView;
                    textView.setGravity(17);
                    textView.setTextSize(1, 13.0f);
                    hxb.X(textView, jwb.y6, null);
                    gb3Var.addView(textView, b1f.d(-1, -2.0f, ru7.D1, 24.0f, 0.0f, 24.0f, 14.0f));
                    gb3Var.setTag(-33024);
                    view = gb3Var;
                } else if (i == 3) {
                    view = new rtb(eb3Var.getContext());
                } else if (i == 4) {
                    View yk5Var = new yk5(eb3Var.getContext());
                    hxb.h(jwb.d6, ewbVar, yk5Var);
                    view = yk5Var;
                } else if (i != 5) {
                    byte b4 = 6;
                    if (i == 6) {
                        fb3 fb3Var = new fb3(eb3Var.getContext());
                        fb3Var.a = new Path();
                        Paint paint = new Paint(1);
                        fb3Var.b = paint;
                        fb3Var.c = true;
                        paint.setShadowLayer(am.M(1.0f), 0.0f, am.M(-0.66f), 251658240);
                        paint.setColor(jwb.x0(null, jwb.d6, false));
                        view = fb3Var;
                    } else if (i != 7) {
                        view = new xa3(eb3Var.x3, eb3Var.getContext());
                    } else {
                        View n82Var = new n82(eb3Var.getContext(), b4);
                        int i2 = jwb.d6;
                        int i3 = eb3.y3;
                        hxb.h(i2, eb3Var.o2, n82Var);
                        view = n82Var;
                    }
                } else {
                    btb btbVar = new btb(eb3Var.getContext());
                    hxb.W(btbVar.getTextView(), jwb.p7, ewbVar);
                    hxb.h(jwb.d6, ewbVar, btbVar);
                    view = btbVar;
                }
                return new ie9(view);
            case 1:
                ie6 ie6Var = (ie6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view3 = new yk5(context3);
                } else if (i == 1) {
                    view3 = new ge6(ie6Var, context3);
                } else if (i == 2) {
                    view3 = new be6(context3);
                } else if (i == 3 || i == 4) {
                    view3 = new he6(ie6Var, context3);
                } else if (i == 5) {
                    view3 = new btb(23, null, context3, false, true);
                }
                return new ie9(view3);
            default:
                ec9 ec9Var = (ec9) obj;
                if (i == 1) {
                    ec9Var.S = new FrameLayout(ec9Var.getContext());
                    ts8 ts8Var = new ts8(0, null, ec9Var.getContext());
                    ec9Var.v0 = ts8Var;
                    int x0 = jwb.x0(null, jwb.F8, false);
                    int i4 = jwb.h5;
                    ts8Var.setColor(vo2.f(0.7f, x0, jwb.x0(null, i4, false)));
                    hxb.s(ec9Var.v0, i4, null, PorterDuff.Mode.MULTIPLY);
                    ec9Var.v0.setScaleX(0.0f);
                    ec9Var.v0.setScaleY(0.0f);
                    ec9Var.v0.setPadding(am.M(1.0f), am.M(1.0f), am.M(1.0f), am.M(1.0f));
                    ec9Var.S.addView(ec9Var.v0, b1f.e(26, 26, 17));
                    ec9Var.v0.setOnClickListener(new View.OnClickListener(this) { // from class: ub9
                        public final /* synthetic */ cb3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b5 = b2;
                            cb3 cb3Var = this.b;
                            switch (b5) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    ec9 ec9Var2 = (ec9) cb3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new os8(ec9Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((ec9) cb3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = ec9Var.S;
                } else if (i != 2) {
                    view2 = new cc9(ec9Var, ec9Var.getContext());
                } else {
                    ec9Var.T = new f6a(ec9Var, ec9Var.getContext());
                    p73 p73Var = new p73(ec9Var, ec9Var.getContext());
                    ec9Var.w0 = p73Var;
                    p73Var.setImageResource(R.drawable.msg_reactions_expand);
                    ec9Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    byte b5 = ec9Var.N0;
                    if (b5 == 1 || b5 == 2 || b5 == 4) {
                        ec9Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                    } else {
                        hxb.s(ec9Var.w0, jwb.h5, null, PorterDuff.Mode.MULTIPLY);
                    }
                    p73 p73Var2 = ec9Var.w0;
                    int M = am.M(28.0f);
                    int i5 = jwb.i6;
                    hxb.R(p73Var2, jwb.h0(M, 0, vo2.o(jwb.x0(null, i5, false), 40)), null, hxb.g(i5, 40), null);
                    ec9Var.w0.setPadding(am.M(2.0f), am.M(2.0f), am.M(2.0f), am.M(2.0f));
                    ec9Var.w0.setContentDescription(jh6.M0(2131754879, null));
                    ec9Var.T.addView(ec9Var.w0, b1f.e(30, 30, 17));
                    ec9Var.w0.setOnClickListener(new View.OnClickListener(this) { // from class: ub9
                        public final /* synthetic */ cb3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b52 = b3;
                            cb3 cb3Var = this.b;
                            switch (b52) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    ec9 ec9Var2 = (ec9) cb3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new os8(ec9Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((ec9) cb3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = ec9Var.T;
                }
                int topOffset = ((ec9Var.getLayoutParams().height - ((int) ec9Var.getTopOffset())) - ec9Var.getPaddingTop()) - ec9Var.getPaddingBottom();
                view2.setLayoutParams(new lf9(topOffset - am.M(12.0f), topOffset));
                return new ie9(view2);
        }
    }

    @Override // df9
    public final void y(zf9 zf9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((ec9) this.e).d;
                int i = zf9Var.f;
                if ((i == 0 || i == 3) && (b = zf9Var.b()) >= 0 && b < arrayList.size()) {
                    ((cc9) zf9Var.a).f(((vb9) arrayList.get(b)).c, false);
                    break;
                }
                break;
        }
    }
}
