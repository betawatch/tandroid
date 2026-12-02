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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ua3 extends la {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ua3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        switch (this.d) {
            case 0:
                ra3 ra3Var = (ra3) ((wa3) this.e).k3.get(pd9Var.b());
                int i = ra3Var.a;
                if (i != 5) {
                    if (i != 2 || ra3Var.h == -1) {
                        break;
                    }
                }
                break;
            case 1:
                int i2 = pd9Var.f;
                if (i2 != 4 && i2 != 3 && i2 != 5) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // sc9
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((wa3) obj).k3.size();
            case 1:
                return ((oc6) obj).s.size();
            default:
                return ((r99) obj).d.size();
        }
    }

    @Override // sc9
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((ra3) ((wa3) obj).k3.get(i)).a;
            case 1:
                ArrayList arrayList = ((oc6) obj).s;
                if (i < 0 || i >= arrayList.size()) {
                    return 2;
                }
                return ((ic6) arrayList.get(i)).a;
            default:
                return ((i99) ((r99) obj).d.get(i)).a;
        }
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        float f;
        byte b = this.d;
        Boolean bool = null;
        Object obj = this.e;
        switch (b) {
            case 0:
                wa3 wa3Var = (wa3) obj;
                ArrayList arrayList = wa3Var.k3;
                int b2 = pd9Var.b();
                View view = pd9Var.a;
                ra3 ra3Var = (ra3) arrayList.get(b2);
                int i2 = pd9Var.f;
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
                                        ((qqb) view).k(ra3Var.f.toString(), false);
                                        break;
                                    }
                                } else {
                                    ((gj5) view).setText(ra3Var.f);
                                    break;
                                }
                            } else {
                                ((grb) view).setText(ra3Var.f);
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
                                boolean o = xtb.I.o();
                                q97 q97Var = new q97((byte) 1);
                                q97Var.b(i3, i4);
                                q97Var.b = o;
                                imageView.setBackground(q97Var);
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
                ArrayList arrayList2 = ((oc6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    ic6 ic6Var = (ic6) arrayList2.get(i);
                    int i8 = pd9Var.f;
                    View view2 = pd9Var.a;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (i8 != 3 && i8 != 4) {
                                    if (i8 == 5) {
                                        qqb qqbVar = (qqb) view2;
                                        if (ic6Var.f) {
                                            qqbVar.l(ic6Var.c, zg7.e1().getBoolean("view_animations", true), false);
                                            break;
                                        }
                                    }
                                } else {
                                    int i9 = i + 1;
                                    boolean z2 = i9 < arrayList2.size() && ((ic6) arrayList2.get(i9)).a != 2;
                                    nc6 nc6Var = (nc6) view2;
                                    Switch r2 = nc6Var.f;
                                    ImageView imageView3 = nc6Var.e;
                                    un unVar = nc6Var.d;
                                    ImageView imageView4 = nc6Var.a;
                                    xb xbVar = nc6Var.c;
                                    int i10 = ic6Var.a;
                                    String str2 = ic6Var.c;
                                    int i11 = ic6Var.e;
                                    di2 di2Var = nc6Var.h;
                                    if (i10 == 3) {
                                        di2Var.setVisibility(8);
                                        imageView4.setVisibility(0);
                                        imageView4.setImageResource(ic6Var.d);
                                        xbVar.setText(str2);
                                        boolean z3 = Integer.bitCount(i11) > 1;
                                        nc6Var.w = z3;
                                        if (z3) {
                                            nc6Var.c(ic6Var, false);
                                            unVar.setVisibility(0);
                                            imageView3.setVisibility(0);
                                        } else {
                                            unVar.setVisibility(8);
                                            imageView3.setVisibility(8);
                                        }
                                        xbVar.setTranslationX(0.0f);
                                        r2.setVisibility(0);
                                        r2.c(gc6.e(i11), false);
                                        nc6Var.r = Integer.bitCount(i11) > 1;
                                    } else {
                                        di2Var.setVisibility(0);
                                        di2Var.a(gc6.e(i11), false);
                                        imageView4.setVisibility(8);
                                        r2.setVisibility(8);
                                        unVar.setVisibility(8);
                                        imageView3.setVisibility(8);
                                        xbVar.setText(str2);
                                        xbVar.setTranslationX(ol.M(41.0f) * (pf6.a0 ? -2.2f : 1.0f));
                                        nc6Var.w = false;
                                        nc6Var.r = false;
                                    }
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nc6Var.b.getLayoutParams();
                                    if (ic6Var.a == 3) {
                                        f = (pf6.a0 ? 64 : 75) + 4;
                                    } else {
                                        f = 8.0f;
                                    }
                                    marginLayoutParams.rightMargin = ol.M(f);
                                    nc6Var.n = z2;
                                    nc6Var.setWillNotDraw((z2 || nc6Var.r) ? false : true);
                                    nc6Var.b(gc6.f(), false);
                                    break;
                                }
                            } else {
                                grb grbVar = (grb) view2;
                                String str3 = ic6Var.c;
                                if (TextUtils.isEmpty(str3)) {
                                    grbVar.setFixedSize(12);
                                } else {
                                    grbVar.setFixedSize(0);
                                }
                                grbVar.setText(str3);
                                grbVar.setContentDescription(str3);
                                grbVar.setBackground(null);
                                break;
                            }
                        } else {
                            ((mc6) view2).a();
                            break;
                        }
                    } else {
                        ((gj5) view2).setText(ic6Var.c);
                        break;
                    }
                }
                break;
            default:
                int i12 = pd9Var.f;
                if (i12 == 0 || i12 == 3) {
                    p99 p99Var = (p99) pd9Var.a;
                    p99Var.setScaleX(1.0f);
                    p99Var.setScaleY(1.0f);
                    p99Var.d(i, ((i99) ((r99) obj).d.get(i)).c);
                    break;
                }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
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
                stb stbVar = wa3Var.o2;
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
                    vub.X(textView, xtb.y6, null);
                    ya3Var.addView(textView, tye.d(-1, -2.0f, es7.D1, 24.0f, 0.0f, 24.0f, 14.0f));
                    ya3Var.setTag(-33024);
                    view = ya3Var;
                } else if (i == 3) {
                    view = new grb(wa3Var.getContext());
                } else if (i == 4) {
                    View gj5Var = new gj5(wa3Var.getContext());
                    vub.h(xtb.d6, stbVar, gj5Var);
                    view = gj5Var;
                } else if (i != 5) {
                    byte b4 = 6;
                    if (i == 6) {
                        xa3 xa3Var = new xa3(wa3Var.getContext());
                        xa3Var.a = new Path();
                        Paint paint = new Paint(1);
                        xa3Var.b = paint;
                        xa3Var.c = true;
                        paint.setShadowLayer(ol.M(1.0f), 0.0f, ol.M(-0.66f), 251658240);
                        paint.setColor(xtb.w0(null, xtb.d6, false));
                        view = xa3Var;
                    } else if (i != 7) {
                        view = new pa3(wa3Var.w3, wa3Var.getContext());
                    } else {
                        View h82Var = new h82(wa3Var.getContext(), b4);
                        int i2 = xtb.d6;
                        int i3 = wa3.x3;
                        vub.h(i2, wa3Var.o2, h82Var);
                        view = h82Var;
                    }
                } else {
                    qqb qqbVar = new qqb(wa3Var.getContext());
                    vub.W(qqbVar.getTextView(), xtb.p7, stbVar);
                    vub.h(xtb.d6, stbVar, qqbVar);
                    view = qqbVar;
                }
                return new wb9(view);
            case 1:
                oc6 oc6Var = (oc6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view3 = new gj5(context3);
                } else if (i == 1) {
                    view3 = new mc6(oc6Var, context3);
                } else if (i == 2) {
                    view3 = new hc6(context3);
                } else if (i == 3 || i == 4) {
                    view3 = new nc6(oc6Var, context3);
                } else if (i == 5) {
                    view3 = new qqb(23, null, context3, false, true);
                }
                return new wb9(view3);
            default:
                r99 r99Var = (r99) obj;
                if (i == 1) {
                    r99Var.S = new FrameLayout(r99Var.getContext());
                    iq8 iq8Var = new iq8(0, null, r99Var.getContext());
                    r99Var.v0 = iq8Var;
                    int w0 = xtb.w0(null, xtb.F8, false);
                    int i4 = xtb.h5;
                    iq8Var.setColor(lo2.f(0.7f, w0, xtb.w0(null, i4, false)));
                    vub.s(r99Var.v0, i4, null, PorterDuff.Mode.MULTIPLY);
                    r99Var.v0.setScaleX(0.0f);
                    r99Var.v0.setScaleY(0.0f);
                    r99Var.v0.setPadding(ol.M(1.0f), ol.M(1.0f), ol.M(1.0f), ol.M(1.0f));
                    r99Var.S.addView(r99Var.v0, tye.e(26, 26, 17));
                    r99Var.v0.setOnClickListener(new View.OnClickListener(this) { // from class: h99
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
                                    r99 r99Var2 = (r99) ua3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new dq8(r99Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((r99) ua3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = r99Var.S;
                } else if (i != 2) {
                    view2 = new p99(r99Var, r99Var.getContext());
                } else {
                    r99Var.T = new eu(r99Var, r99Var.getContext());
                    h73 h73Var = new h73(r99Var, r99Var.getContext());
                    r99Var.w0 = h73Var;
                    h73Var.setImageResource(R.drawable.msg_reactions_expand);
                    r99Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    byte b5 = r99Var.N0;
                    if (b5 == 1 || b5 == 2 || b5 == 4) {
                        r99Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                    } else {
                        vub.s(r99Var.w0, xtb.h5, null, PorterDuff.Mode.MULTIPLY);
                    }
                    h73 h73Var2 = r99Var.w0;
                    int M = ol.M(28.0f);
                    int i5 = xtb.i6;
                    vub.R(h73Var2, xtb.h0(M, 0, lo2.o(xtb.w0(null, i5, false), 40)), null, vub.g(i5, 40), null);
                    r99Var.w0.setPadding(ol.M(2.0f), ol.M(2.0f), ol.M(2.0f), ol.M(2.0f));
                    r99Var.w0.setContentDescription(pf6.M0(2131754879, null));
                    r99Var.T.addView(r99Var.w0, tye.e(30, 30, 17));
                    r99Var.w0.setOnClickListener(new View.OnClickListener(this) { // from class: h99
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
                                    r99 r99Var2 = (r99) ua3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new dq8(r99Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((r99) ua3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = r99Var.T;
                }
                int topOffset = ((r99Var.getLayoutParams().height - ((int) r99Var.getTopOffset())) - r99Var.getPaddingTop()) - r99Var.getPaddingBottom();
                view2.setLayoutParams(new bd9(topOffset - ol.M(12.0f), topOffset));
                return new wb9(view2);
        }
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((r99) this.e).d;
                int i = pd9Var.f;
                if ((i == 0 || i == 3) && (b = pd9Var.b()) >= 0 && b < arrayList.size()) {
                    ((p99) pd9Var.a).f(((i99) arrayList.get(b)).c, false);
                    break;
                }
                break;
        }
    }
}
