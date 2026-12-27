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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class sd3 extends oa {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public /* synthetic */ sd3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        switch (this.d) {
            case 0:
                pd3 pd3Var = (pd3) ((ud3) this.e).n3.get(pp9Var.b());
                int i = pd3Var.a;
                if (i != 5) {
                    if (i != 2 || pd3Var.h == -1) {
                        break;
                    }
                }
                break;
            case 1:
                int i2 = pp9Var.f;
                if (i2 != 4 && i2 != 3 && i2 != 5) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // to9
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((ud3) obj).n3.size();
            case 1:
                return ((ql6) obj).s.size();
            default:
                return ((vl9) obj).d.size();
        }
    }

    @Override // to9
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((pd3) ((ud3) obj).n3.get(i)).a;
            case 1:
                ArrayList arrayList = ((ql6) obj).s;
                if (i < 0 || i >= arrayList.size()) {
                    return 2;
                }
                return ((kl6) arrayList.get(i)).a;
            default:
                return ((ml9) ((vl9) obj).d.get(i)).a;
        }
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        float f;
        byte b = this.d;
        Boolean bool = null;
        Object obj = this.e;
        switch (b) {
            case 0:
                ud3 ud3Var = (ud3) obj;
                ArrayList arrayList = ud3Var.n3;
                int b2 = pp9Var.b();
                View view = pp9Var.a;
                pd3 pd3Var = (pd3) arrayList.get(b2);
                int i2 = pp9Var.f;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    if (i2 != 5) {
                                        if (i2 == 6) {
                                            ((vd3) view).setTop(true);
                                            break;
                                        }
                                    } else {
                                        ((hod) view).k(pd3Var.f.toString(), false);
                                        break;
                                    }
                                } else {
                                    ((or5) view).setText(pd3Var.f);
                                    break;
                                }
                            } else {
                                ((xod) view).setText(pd3Var.f);
                                break;
                            }
                        } else {
                            nd3 nd3Var = (nd3) view;
                            int i3 = pd3Var.d;
                            int i4 = pd3Var.e;
                            int i5 = pd3Var.c;
                            CharSequence charSequence = pd3Var.f;
                            String str = pd3Var.g;
                            int i6 = i + 1;
                            boolean z = i6 < b() && ((pd3) arrayList.get(i6)).a == i2;
                            ImageView imageView = nd3Var.a;
                            if (i5 == 0) {
                                imageView.setVisibility(8);
                            } else {
                                imageView.setVisibility(0);
                                boolean o = ord.I.o();
                                si7 si7Var = new si7((byte) 1);
                                si7Var.b(i3, i4);
                                si7Var.b = o;
                                imageView.setBackground(si7Var);
                                imageView.setImageResource(i5);
                            }
                            nd3Var.b.setText(charSequence);
                            nd3Var.d.setText(str);
                            nd3Var.e = z;
                            nd3Var.setWillNotDraw(!z);
                            int i7 = pd3Var.h;
                            if (i7 >= 0) {
                                td3[] td3VarArr = ud3Var.r3;
                                if (i7 >= td3VarArr.length || td3VarArr[i7].c > 0) {
                                    bool = Boolean.valueOf(ud3Var.t3[i7]);
                                }
                            }
                            ImageView imageView2 = nd3Var.c;
                            if (bool != null) {
                                imageView2.setVisibility(0);
                                imageView2.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(360L).setInterpolator(d93.h).start();
                                break;
                            } else {
                                imageView2.setVisibility(8);
                                break;
                            }
                        }
                    } else {
                        ((wd3) view).a.setText(pd3Var.f);
                        break;
                    }
                } else {
                    w81 w81Var = (w81) view;
                    if (ud3Var.r3 != null) {
                        w81Var.e(ud3Var.u3, ud3Var.i3, ud3Var.s3);
                    }
                    ud3Var.i3 = false;
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = ((ql6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    kl6 kl6Var = (kl6) arrayList2.get(i);
                    int i8 = pp9Var.f;
                    View view2 = pp9Var.a;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (i8 != 3 && i8 != 4) {
                                    if (i8 == 5) {
                                        hod hodVar = (hod) view2;
                                        if (kl6Var.f) {
                                            hodVar.l(kl6Var.c, kq7.g1().getBoolean("view_animations", true), false);
                                            break;
                                        }
                                    }
                                } else {
                                    int i9 = i + 1;
                                    boolean z2 = i9 < arrayList2.size() && ((kl6) arrayList2.get(i9)).a != 2;
                                    pl6 pl6Var = (pl6) view2;
                                    Switch r2 = pl6Var.f;
                                    ImageView imageView3 = pl6Var.e;
                                    ip ipVar = pl6Var.d;
                                    ImageView imageView4 = pl6Var.a;
                                    ac acVar = pl6Var.c;
                                    int i10 = kl6Var.a;
                                    String str2 = kl6Var.c;
                                    int i11 = kl6Var.e;
                                    wk2 wk2Var = pl6Var.h;
                                    if (i10 == 3) {
                                        wk2Var.setVisibility(8);
                                        imageView4.setVisibility(0);
                                        imageView4.setImageResource(kl6Var.d);
                                        acVar.setText(str2);
                                        boolean z3 = Integer.bitCount(i11) > 1;
                                        pl6Var.w = z3;
                                        if (z3) {
                                            pl6Var.c(kl6Var, false);
                                            ipVar.setVisibility(0);
                                            imageView3.setVisibility(0);
                                        } else {
                                            ipVar.setVisibility(8);
                                            imageView3.setVisibility(8);
                                        }
                                        acVar.setTranslationX(0.0f);
                                        r2.setVisibility(0);
                                        r2.c(il6.e(i11), false);
                                        pl6Var.r = Integer.bitCount(i11) > 1;
                                    } else {
                                        wk2Var.setVisibility(0);
                                        wk2Var.a(il6.e(i11), false);
                                        imageView4.setVisibility(8);
                                        r2.setVisibility(8);
                                        ipVar.setVisibility(8);
                                        imageView3.setVisibility(8);
                                        acVar.setText(str2);
                                        acVar.setTranslationX(an.M(41.0f) * (qo6.a0 ? -2.2f : 1.0f));
                                        pl6Var.w = false;
                                        pl6Var.r = false;
                                    }
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pl6Var.b.getLayoutParams();
                                    if (kl6Var.a == 3) {
                                        f = (qo6.a0 ? 64 : 75) + 4;
                                    } else {
                                        f = 8.0f;
                                    }
                                    marginLayoutParams.rightMargin = an.M(f);
                                    pl6Var.n = z2;
                                    pl6Var.setWillNotDraw((z2 || pl6Var.r) ? false : true);
                                    pl6Var.b(il6.f(), false);
                                    break;
                                }
                            } else {
                                xod xodVar = (xod) view2;
                                String str3 = kl6Var.c;
                                if (TextUtils.isEmpty(str3)) {
                                    xodVar.setFixedSize(12);
                                } else {
                                    xodVar.setFixedSize(0);
                                }
                                xodVar.setText(str3);
                                xodVar.setContentDescription(str3);
                                xodVar.setBackground(null);
                                break;
                            }
                        } else {
                            ((ol6) view2).a();
                            break;
                        }
                    } else {
                        ((or5) view2).setText(kl6Var.c);
                        break;
                    }
                }
                break;
            default:
                int i12 = pp9Var.f;
                if (i12 == 0 || i12 == 3) {
                    tl9 tl9Var = (tl9) pp9Var.a;
                    tl9Var.setScaleX(1.0f);
                    tl9Var.setScaleY(1.0f);
                    tl9Var.d(i, ((ml9) ((vl9) obj).d.get(i)).c);
                    break;
                }
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.d;
        Object obj = this.e;
        View view3 = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                ud3 ud3Var = (ud3) obj;
                krd krdVar = ud3Var.r2;
                if (i == 0) {
                    Context context = ud3Var.getContext();
                    int[] iArr = xd3.s;
                    rd3 rd3Var = new rd3(this, context, iArr.length, iArr, xd3.w);
                    ud3Var.y3 = rd3Var;
                    rd3Var.setInterceptTouch(false);
                    View view4 = ud3Var.y3;
                    view4.setTag(-33024);
                    view = view4;
                } else if (i == 1) {
                    Context context2 = ud3Var.getContext();
                    wd3 wd3Var = new wd3(context2);
                    TextView textView = new TextView(context2);
                    wd3Var.a = textView;
                    textView.setGravity(17);
                    textView.setTextSize(1, 13.0f);
                    qsd.X(textView, ord.s6, null);
                    wd3Var.addView(textView, tzg.d(-1, -2.0f, e38.D1, 24.0f, 0.0f, 24.0f, 14.0f));
                    wd3Var.setTag(-33024);
                    view = wd3Var;
                } else if (i == 3) {
                    view = new xod(ud3Var.getContext());
                } else if (i == 4) {
                    View or5Var = new or5(ud3Var.getContext());
                    qsd.h(ord.X5, krdVar, or5Var);
                    view = or5Var;
                } else if (i != 5) {
                    byte b4 = 6;
                    if (i == 6) {
                        vd3 vd3Var = new vd3(ud3Var.getContext());
                        vd3Var.a = new Path();
                        Paint paint = new Paint(1);
                        vd3Var.b = paint;
                        vd3Var.c = true;
                        paint.setShadowLayer(an.M(1.0f), 0.0f, an.M(-0.66f), 251658240);
                        paint.setColor(ord.v0(null, ord.X5, false));
                        view = vd3Var;
                    } else if (i != 7) {
                        view = new nd3(ud3Var.z3, ud3Var.getContext());
                    } else {
                        View ga2Var = new ga2(ud3Var.getContext(), b4);
                        int i2 = ord.X5;
                        int i3 = ud3.A3;
                        qsd.h(i2, ud3Var.r2, ga2Var);
                        view = ga2Var;
                    }
                } else {
                    hod hodVar = new hod(ud3Var.getContext());
                    qsd.W(hodVar.getTextView(), ord.j7, krdVar);
                    qsd.h(ord.X5, krdVar, hodVar);
                    view = hodVar;
                }
                return new yn9(view);
            case 1:
                ql6 ql6Var = (ql6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view3 = new or5(context3);
                } else if (i == 1) {
                    view3 = new ol6(ql6Var, context3);
                } else if (i == 2) {
                    view3 = new jl6(context3);
                } else if (i == 3 || i == 4) {
                    view3 = new pl6(ql6Var, context3);
                } else if (i == 5) {
                    view3 = new hod(23, null, context3, false, true);
                }
                return new yn9(view3);
            default:
                vl9 vl9Var = (vl9) obj;
                if (i == 1) {
                    vl9Var.V = new FrameLayout(vl9Var.getContext());
                    b29 b29Var = new b29(0, null, vl9Var.getContext());
                    vl9Var.y0 = b29Var;
                    int v0 = ord.v0(null, ord.z8, false);
                    int i4 = ord.b5;
                    b29Var.setColor(gr2.f(0.7f, v0, ord.v0(null, i4, false)));
                    qsd.s(vl9Var.y0, i4, null, PorterDuff.Mode.MULTIPLY);
                    vl9Var.y0.setScaleX(0.0f);
                    vl9Var.y0.setScaleY(0.0f);
                    vl9Var.y0.setPadding(an.M(1.0f), an.M(1.0f), an.M(1.0f), an.M(1.0f));
                    vl9Var.V.addView(vl9Var.y0, tzg.e(26, 26, 17));
                    vl9Var.y0.setOnClickListener(new View.OnClickListener(this) { // from class: ll9
                        public final /* synthetic */ sd3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b5 = b2;
                            sd3 sd3Var = this.b;
                            switch (b5) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    vl9 vl9Var2 = (vl9) sd3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new w19(vl9Var2.x0, 4, true).show();
                                    break;
                                default:
                                    ((vl9) sd3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = vl9Var.V;
                } else if (i != 2) {
                    view2 = new tl9(vl9Var, vl9Var.getContext());
                } else {
                    vl9Var.W = new pga(vl9Var, vl9Var.getContext());
                    ba3 ba3Var = new ba3(vl9Var, vl9Var.getContext());
                    vl9Var.z0 = ba3Var;
                    ba3Var.setImageResource(R.drawable.msg_reactions_expand);
                    vl9Var.z0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    byte b5 = vl9Var.Q0;
                    if (b5 == 1 || b5 == 2 || b5 == 4) {
                        vl9Var.z0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                    } else {
                        qsd.s(vl9Var.z0, ord.b5, null, PorterDuff.Mode.MULTIPLY);
                    }
                    ba3 ba3Var2 = vl9Var.z0;
                    int M = an.M(28.0f);
                    int i5 = ord.c6;
                    qsd.R(ba3Var2, ord.g0(M, 0, gr2.p(ord.v0(null, i5, false), 40)), null, qsd.g(i5, 40), null);
                    vl9Var.z0.setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(2.0f));
                    vl9Var.z0.setContentDescription(qo6.M0(2131754879, null));
                    vl9Var.W.addView(vl9Var.z0, tzg.e(30, 30, 17));
                    vl9Var.z0.setOnClickListener(new View.OnClickListener(this) { // from class: ll9
                        public final /* synthetic */ sd3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b52 = b3;
                            sd3 sd3Var = this.b;
                            switch (b52) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    vl9 vl9Var2 = (vl9) sd3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new w19(vl9Var2.x0, 4, true).show();
                                    break;
                                default:
                                    ((vl9) sd3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = vl9Var.W;
                }
                int topOffset = ((vl9Var.getLayoutParams().height - ((int) vl9Var.getTopOffset())) - vl9Var.getPaddingTop()) - vl9Var.getPaddingBottom();
                view2.setLayoutParams(new bp9(topOffset - an.M(12.0f), topOffset));
                return new yn9(view2);
        }
    }

    @Override // to9
    public final void y(pp9 pp9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((vl9) this.e).d;
                int i = pp9Var.f;
                if ((i == 0 || i == 3) && (b = pp9Var.b()) >= 0 && b < arrayList.size()) {
                    ((tl9) pp9Var.a).f(((ml9) arrayList.get(b)).c, false);
                    break;
                }
                break;
        }
    }
}
