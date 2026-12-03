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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ua3 extends la {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ua3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        switch (this.d) {
            case 0:
                ra3 ra3Var = (ra3) ((wa3) this.e).k3.get(od9Var.b());
                int i = ra3Var.a;
                if (i != 5) {
                    if (i != 2 || ra3Var.h == -1) {
                        break;
                    }
                }
                break;
            case 1:
                int i2 = od9Var.f;
                if (i2 != 4 && i2 != 3 && i2 != 5) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // rc9
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((wa3) obj).k3.size();
            case 1:
                return ((nc6) obj).s.size();
            default:
                return ((q99) obj).d.size();
        }
    }

    @Override // rc9
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((ra3) ((wa3) obj).k3.get(i)).a;
            case 1:
                ArrayList arrayList = ((nc6) obj).s;
                if (i < 0 || i >= arrayList.size()) {
                    return 2;
                }
                return ((hc6) arrayList.get(i)).a;
            default:
                return ((h99) ((q99) obj).d.get(i)).a;
        }
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        float f;
        byte b = this.d;
        Boolean bool = null;
        Object obj = this.e;
        switch (b) {
            case 0:
                wa3 wa3Var = (wa3) obj;
                ArrayList arrayList = wa3Var.k3;
                int b2 = od9Var.b();
                View view = od9Var.a;
                ra3 ra3Var = (ra3) arrayList.get(b2);
                int i2 = od9Var.f;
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
                                        ((pqb) view).k(ra3Var.f.toString(), false);
                                        break;
                                    }
                                } else {
                                    ((fj5) view).setText(ra3Var.f);
                                    break;
                                }
                            } else {
                                ((frb) view).setText(ra3Var.f);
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
                                boolean o = wtb.I.o();
                                p97 p97Var = new p97((byte) 1);
                                p97Var.b(i3, i4);
                                p97Var.b = o;
                                imageView.setBackground(p97Var);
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
                    x61 x61Var = (x61) view;
                    if (wa3Var.o3 != null) {
                        x61Var.e(wa3Var.r3, wa3Var.f3, wa3Var.p3);
                    }
                    wa3Var.f3 = false;
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = ((nc6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    hc6 hc6Var = (hc6) arrayList2.get(i);
                    int i8 = od9Var.f;
                    View view2 = od9Var.a;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (i8 != 3 && i8 != 4) {
                                    if (i8 == 5) {
                                        pqb pqbVar = (pqb) view2;
                                        if (hc6Var.f) {
                                            pqbVar.l(hc6Var.c, yg7.e1().getBoolean("view_animations", true), false);
                                            break;
                                        }
                                    }
                                } else {
                                    int i9 = i + 1;
                                    boolean z2 = i9 < arrayList2.size() && ((hc6) arrayList2.get(i9)).a != 2;
                                    mc6 mc6Var = (mc6) view2;
                                    Switch r2 = mc6Var.f;
                                    ImageView imageView3 = mc6Var.e;
                                    un unVar = mc6Var.d;
                                    ImageView imageView4 = mc6Var.a;
                                    xb xbVar = mc6Var.c;
                                    int i10 = hc6Var.a;
                                    String str2 = hc6Var.c;
                                    int i11 = hc6Var.e;
                                    di2 di2Var = mc6Var.h;
                                    if (i10 == 3) {
                                        di2Var.setVisibility(8);
                                        imageView4.setVisibility(0);
                                        imageView4.setImageResource(hc6Var.d);
                                        xbVar.setText(str2);
                                        boolean z3 = Integer.bitCount(i11) > 1;
                                        mc6Var.w = z3;
                                        if (z3) {
                                            mc6Var.c(hc6Var, false);
                                            unVar.setVisibility(0);
                                            imageView3.setVisibility(0);
                                        } else {
                                            unVar.setVisibility(8);
                                            imageView3.setVisibility(8);
                                        }
                                        xbVar.setTranslationX(0.0f);
                                        r2.setVisibility(0);
                                        r2.c(fc6.e(i11), false);
                                        mc6Var.r = Integer.bitCount(i11) > 1;
                                    } else {
                                        di2Var.setVisibility(0);
                                        di2Var.a(fc6.e(i11), false);
                                        imageView4.setVisibility(8);
                                        r2.setVisibility(8);
                                        unVar.setVisibility(8);
                                        imageView3.setVisibility(8);
                                        xbVar.setText(str2);
                                        xbVar.setTranslationX(ol.M(41.0f) * (of6.a0 ? -2.2f : 1.0f));
                                        mc6Var.w = false;
                                        mc6Var.r = false;
                                    }
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mc6Var.b.getLayoutParams();
                                    if (hc6Var.a == 3) {
                                        f = (of6.a0 ? 64 : 75) + 4;
                                    } else {
                                        f = 8.0f;
                                    }
                                    marginLayoutParams.rightMargin = ol.M(f);
                                    mc6Var.n = z2;
                                    mc6Var.setWillNotDraw((z2 || mc6Var.r) ? false : true);
                                    mc6Var.b(fc6.f(), false);
                                    break;
                                }
                            } else {
                                frb frbVar = (frb) view2;
                                String str3 = hc6Var.c;
                                if (TextUtils.isEmpty(str3)) {
                                    frbVar.setFixedSize(12);
                                } else {
                                    frbVar.setFixedSize(0);
                                }
                                frbVar.setText(str3);
                                frbVar.setContentDescription(str3);
                                frbVar.setBackground(null);
                                break;
                            }
                        } else {
                            ((lc6) view2).a();
                            break;
                        }
                    } else {
                        ((fj5) view2).setText(hc6Var.c);
                        break;
                    }
                }
                break;
            default:
                int i12 = od9Var.f;
                if (i12 == 0 || i12 == 3) {
                    o99 o99Var = (o99) od9Var.a;
                    o99Var.setScaleX(1.0f);
                    o99Var.setScaleY(1.0f);
                    o99Var.d(i, ((h99) ((q99) obj).d.get(i)).c);
                    break;
                }
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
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
                rtb rtbVar = wa3Var.o2;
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
                    uub.X(textView, wtb.y6, null);
                    ya3Var.addView(textView, sye.d(-1, -2.0f, ds7.D1, 24.0f, 0.0f, 24.0f, 14.0f));
                    ya3Var.setTag(-33024);
                    view = ya3Var;
                } else if (i == 3) {
                    view = new frb(wa3Var.getContext());
                } else if (i == 4) {
                    View fj5Var = new fj5(wa3Var.getContext());
                    uub.h(wtb.d6, rtbVar, fj5Var);
                    view = fj5Var;
                } else if (i != 5) {
                    byte b4 = 6;
                    if (i == 6) {
                        xa3 xa3Var = new xa3(wa3Var.getContext());
                        xa3Var.a = new Path();
                        Paint paint = new Paint(1);
                        xa3Var.b = paint;
                        xa3Var.c = true;
                        paint.setShadowLayer(ol.M(1.0f), 0.0f, ol.M(-0.66f), 251658240);
                        paint.setColor(wtb.w0(null, wtb.d6, false));
                        view = xa3Var;
                    } else if (i != 7) {
                        view = new pa3(wa3Var.w3, wa3Var.getContext());
                    } else {
                        View h82Var = new h82(wa3Var.getContext(), b4);
                        int i2 = wtb.d6;
                        int i3 = wa3.x3;
                        uub.h(i2, wa3Var.o2, h82Var);
                        view = h82Var;
                    }
                } else {
                    pqb pqbVar = new pqb(wa3Var.getContext());
                    uub.W(pqbVar.getTextView(), wtb.p7, rtbVar);
                    uub.h(wtb.d6, rtbVar, pqbVar);
                    view = pqbVar;
                }
                return new vb9(view);
            case 1:
                nc6 nc6Var = (nc6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view3 = new fj5(context3);
                } else if (i == 1) {
                    view3 = new lc6(nc6Var, context3);
                } else if (i == 2) {
                    view3 = new gc6(context3);
                } else if (i == 3 || i == 4) {
                    view3 = new mc6(nc6Var, context3);
                } else if (i == 5) {
                    view3 = new pqb(23, null, context3, false, true);
                }
                return new vb9(view3);
            default:
                q99 q99Var = (q99) obj;
                if (i == 1) {
                    q99Var.S = new FrameLayout(q99Var.getContext());
                    hq8 hq8Var = new hq8(0, null, q99Var.getContext());
                    q99Var.v0 = hq8Var;
                    int w0 = wtb.w0(null, wtb.F8, false);
                    int i4 = wtb.h5;
                    hq8Var.setColor(lo2.f(0.7f, w0, wtb.w0(null, i4, false)));
                    uub.s(q99Var.v0, i4, null, PorterDuff.Mode.MULTIPLY);
                    q99Var.v0.setScaleX(0.0f);
                    q99Var.v0.setScaleY(0.0f);
                    q99Var.v0.setPadding(ol.M(1.0f), ol.M(1.0f), ol.M(1.0f), ol.M(1.0f));
                    q99Var.S.addView(q99Var.v0, sye.e(26, 26, 17));
                    q99Var.v0.setOnClickListener(new View.OnClickListener(this) { // from class: g99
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
                                    q99 q99Var2 = (q99) ua3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new cq8(q99Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((q99) ua3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = q99Var.S;
                } else if (i != 2) {
                    view2 = new o99(q99Var, q99Var.getContext());
                } else {
                    q99Var.T = new eu(q99Var, q99Var.getContext());
                    h73 h73Var = new h73(q99Var, q99Var.getContext());
                    q99Var.w0 = h73Var;
                    h73Var.setImageResource(R.drawable.msg_reactions_expand);
                    q99Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    byte b5 = q99Var.N0;
                    if (b5 == 1 || b5 == 2 || b5 == 4) {
                        q99Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                    } else {
                        uub.s(q99Var.w0, wtb.h5, null, PorterDuff.Mode.MULTIPLY);
                    }
                    h73 h73Var2 = q99Var.w0;
                    int M = ol.M(28.0f);
                    int i5 = wtb.i6;
                    uub.R(h73Var2, wtb.h0(M, 0, lo2.o(wtb.w0(null, i5, false), 40)), null, uub.g(i5, 40), null);
                    q99Var.w0.setPadding(ol.M(2.0f), ol.M(2.0f), ol.M(2.0f), ol.M(2.0f));
                    q99Var.w0.setContentDescription(of6.M0(2131754879, null));
                    q99Var.T.addView(q99Var.w0, sye.e(30, 30, 17));
                    q99Var.w0.setOnClickListener(new View.OnClickListener(this) { // from class: g99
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
                                    q99 q99Var2 = (q99) ua3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new cq8(q99Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((q99) ua3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = q99Var.T;
                }
                int topOffset = ((q99Var.getLayoutParams().height - ((int) q99Var.getTopOffset())) - q99Var.getPaddingTop()) - q99Var.getPaddingBottom();
                view2.setLayoutParams(new ad9(topOffset - ol.M(12.0f), topOffset));
                return new vb9(view2);
        }
    }

    @Override // rc9
    public final void y(od9 od9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((q99) this.e).d;
                int i = od9Var.f;
                if ((i == 0 || i == 3) && (b = od9Var.b()) >= 0 && b < arrayList.size()) {
                    ((o99) od9Var.a).f(((h99) arrayList.get(b)).c, false);
                    break;
                }
                break;
        }
    }
}
