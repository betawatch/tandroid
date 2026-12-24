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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ae3 extends oa {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ae3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        switch (this.d) {
            case 0:
                xd3 xd3Var = (xd3) ((ce3) this.e).n3.get(vp9Var.b());
                int i = xd3Var.a;
                if (i != 5) {
                    if (i != 2 || xd3Var.h == -1) {
                        break;
                    }
                }
                break;
            case 1:
                int i2 = vp9Var.f;
                if (i2 != 4 && i2 != 3 && i2 != 5) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // zo9
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((ce3) obj).n3.size();
            case 1:
                return ((wl6) obj).s.size();
            default:
                return ((bm9) obj).d.size();
        }
    }

    @Override // zo9
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((xd3) ((ce3) obj).n3.get(i)).a;
            case 1:
                ArrayList arrayList = ((wl6) obj).s;
                if (i < 0 || i >= arrayList.size()) {
                    return 2;
                }
                return ((ql6) arrayList.get(i)).a;
            default:
                return ((sl9) ((bm9) obj).d.get(i)).a;
        }
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        float f;
        byte b = this.d;
        Boolean bool = null;
        Object obj = this.e;
        switch (b) {
            case 0:
                ce3 ce3Var = (ce3) obj;
                ArrayList arrayList = ce3Var.n3;
                int b2 = vp9Var.b();
                View view = vp9Var.a;
                xd3 xd3Var = (xd3) arrayList.get(b2);
                int i2 = vp9Var.f;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    if (i2 != 5) {
                                        if (i2 == 6) {
                                            ((de3) view).setTop(true);
                                            break;
                                        }
                                    } else {
                                        ((c5c) view).k(xd3Var.f.toString(), false);
                                        break;
                                    }
                                } else {
                                    ((xr5) view).setText(xd3Var.f);
                                    break;
                                }
                            } else {
                                ((s5c) view).setText(xd3Var.f);
                                break;
                            }
                        } else {
                            vd3 vd3Var = (vd3) view;
                            int i3 = xd3Var.d;
                            int i4 = xd3Var.e;
                            int i5 = xd3Var.c;
                            CharSequence charSequence = xd3Var.f;
                            String str = xd3Var.g;
                            int i6 = i + 1;
                            boolean z = i6 < b() && ((xd3) arrayList.get(i6)).a == i2;
                            ImageView imageView = vd3Var.a;
                            if (i5 == 0) {
                                imageView.setVisibility(8);
                            } else {
                                imageView.setVisibility(0);
                                boolean o = l8c.I.o();
                                bj7 bj7Var = new bj7((byte) 1);
                                bj7Var.b(i3, i4);
                                bj7Var.b = o;
                                imageView.setBackground(bj7Var);
                                imageView.setImageResource(i5);
                            }
                            vd3Var.b.setText(charSequence);
                            vd3Var.d.setText(str);
                            vd3Var.e = z;
                            vd3Var.setWillNotDraw(!z);
                            int i7 = xd3Var.h;
                            if (i7 >= 0) {
                                be3[] be3VarArr = ce3Var.r3;
                                if (i7 >= be3VarArr.length || be3VarArr[i7].c > 0) {
                                    bool = Boolean.valueOf(ce3Var.t3[i7]);
                                }
                            }
                            ImageView imageView2 = vd3Var.c;
                            if (bool != null) {
                                imageView2.setVisibility(0);
                                imageView2.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(360L).setInterpolator(m93.h).start();
                                break;
                            } else {
                                imageView2.setVisibility(8);
                                break;
                            }
                        }
                    } else {
                        ((ee3) view).a.setText(xd3Var.f);
                        break;
                    }
                } else {
                    c91 c91Var = (c91) view;
                    if (ce3Var.r3 != null) {
                        c91Var.e(ce3Var.u3, ce3Var.i3, ce3Var.s3);
                    }
                    ce3Var.i3 = false;
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = ((wl6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    ql6 ql6Var = (ql6) arrayList2.get(i);
                    int i8 = vp9Var.f;
                    View view2 = vp9Var.a;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (i8 != 3 && i8 != 4) {
                                    if (i8 == 5) {
                                        c5c c5cVar = (c5c) view2;
                                        if (ql6Var.f) {
                                            c5cVar.l(ql6Var.c, pq7.f1().getBoolean("view_animations", true), false);
                                            break;
                                        }
                                    }
                                } else {
                                    int i9 = i + 1;
                                    boolean z2 = i9 < arrayList2.size() && ((ql6) arrayList2.get(i9)).a != 2;
                                    vl6 vl6Var = (vl6) view2;
                                    Switch r2 = vl6Var.f;
                                    ImageView imageView3 = vl6Var.e;
                                    kp kpVar = vl6Var.d;
                                    ImageView imageView4 = vl6Var.a;
                                    ac acVar = vl6Var.c;
                                    int i10 = ql6Var.a;
                                    String str2 = ql6Var.c;
                                    int i11 = ql6Var.e;
                                    fl2 fl2Var = vl6Var.h;
                                    if (i10 == 3) {
                                        fl2Var.setVisibility(8);
                                        imageView4.setVisibility(0);
                                        imageView4.setImageResource(ql6Var.d);
                                        acVar.setText(str2);
                                        boolean z3 = Integer.bitCount(i11) > 1;
                                        vl6Var.w = z3;
                                        if (z3) {
                                            vl6Var.c(ql6Var, false);
                                            kpVar.setVisibility(0);
                                            imageView3.setVisibility(0);
                                        } else {
                                            kpVar.setVisibility(8);
                                            imageView3.setVisibility(8);
                                        }
                                        acVar.setTranslationX(0.0f);
                                        r2.setVisibility(0);
                                        r2.c(ol6.e(i11), false);
                                        vl6Var.r = Integer.bitCount(i11) > 1;
                                    } else {
                                        fl2Var.setVisibility(0);
                                        fl2Var.a(ol6.e(i11), false);
                                        imageView4.setVisibility(8);
                                        r2.setVisibility(8);
                                        kpVar.setVisibility(8);
                                        imageView3.setVisibility(8);
                                        acVar.setText(str2);
                                        acVar.setTranslationX(cn.M(41.0f) * (xo6.a0 ? -2.2f : 1.0f));
                                        vl6Var.w = false;
                                        vl6Var.r = false;
                                    }
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vl6Var.b.getLayoutParams();
                                    if (ql6Var.a == 3) {
                                        f = (xo6.a0 ? 64 : 75) + 4;
                                    } else {
                                        f = 8.0f;
                                    }
                                    marginLayoutParams.rightMargin = cn.M(f);
                                    vl6Var.n = z2;
                                    vl6Var.setWillNotDraw((z2 || vl6Var.r) ? false : true);
                                    vl6Var.b(ol6.f(), false);
                                    break;
                                }
                            } else {
                                s5c s5cVar = (s5c) view2;
                                String str3 = ql6Var.c;
                                if (TextUtils.isEmpty(str3)) {
                                    s5cVar.setFixedSize(12);
                                } else {
                                    s5cVar.setFixedSize(0);
                                }
                                s5cVar.setText(str3);
                                s5cVar.setContentDescription(str3);
                                s5cVar.setBackground(null);
                                break;
                            }
                        } else {
                            ((ul6) view2).a();
                            break;
                        }
                    } else {
                        ((xr5) view2).setText(ql6Var.c);
                        break;
                    }
                }
                break;
            default:
                int i12 = vp9Var.f;
                if (i12 == 0 || i12 == 3) {
                    zl9 zl9Var = (zl9) vp9Var.a;
                    zl9Var.setScaleX(1.0f);
                    zl9Var.setScaleY(1.0f);
                    zl9Var.d(i, ((sl9) ((bm9) obj).d.get(i)).c);
                    break;
                }
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.d;
        Object obj = this.e;
        View view3 = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                ce3 ce3Var = (ce3) obj;
                h8c h8cVar = ce3Var.r2;
                if (i == 0) {
                    Context context = ce3Var.getContext();
                    int[] iArr = fe3.s;
                    zd3 zd3Var = new zd3(this, context, iArr.length, iArr, fe3.w);
                    ce3Var.y3 = zd3Var;
                    zd3Var.setInterceptTouch(false);
                    View view4 = ce3Var.y3;
                    view4.setTag(-33024);
                    view = view4;
                } else if (i == 1) {
                    Context context2 = ce3Var.getContext();
                    ee3 ee3Var = new ee3(context2);
                    TextView textView = new TextView(context2);
                    ee3Var.a = textView;
                    textView.setGravity(17);
                    textView.setTextSize(1, 13.0f);
                    n9c.X(textView, l8c.s6, null);
                    ee3Var.addView(textView, mgf.d(-1, -2.0f, j38.D1, 24.0f, 0.0f, 24.0f, 14.0f));
                    ee3Var.setTag(-33024);
                    view = ee3Var;
                } else if (i == 3) {
                    view = new s5c(ce3Var.getContext());
                } else if (i == 4) {
                    View xr5Var = new xr5(ce3Var.getContext());
                    n9c.h(l8c.X5, h8cVar, xr5Var);
                    view = xr5Var;
                } else if (i != 5) {
                    byte b4 = 6;
                    if (i == 6) {
                        de3 de3Var = new de3(ce3Var.getContext());
                        de3Var.a = new Path();
                        Paint paint = new Paint(1);
                        de3Var.b = paint;
                        de3Var.c = true;
                        paint.setShadowLayer(cn.M(1.0f), 0.0f, cn.M(-0.66f), 251658240);
                        paint.setColor(l8c.v0(null, l8c.X5, false));
                        view = de3Var;
                    } else if (i != 7) {
                        view = new vd3(ce3Var.z3, ce3Var.getContext());
                    } else {
                        View na2Var = new na2(ce3Var.getContext(), b4);
                        int i2 = l8c.X5;
                        int i3 = ce3.A3;
                        n9c.h(i2, ce3Var.r2, na2Var);
                        view = na2Var;
                    }
                } else {
                    c5c c5cVar = new c5c(ce3Var.getContext());
                    n9c.W(c5cVar.getTextView(), l8c.j7, h8cVar);
                    n9c.h(l8c.X5, h8cVar, c5cVar);
                    view = c5cVar;
                }
                return new eo9(view);
            case 1:
                wl6 wl6Var = (wl6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view3 = new xr5(context3);
                } else if (i == 1) {
                    view3 = new ul6(wl6Var, context3);
                } else if (i == 2) {
                    view3 = new pl6(context3);
                } else if (i == 3 || i == 4) {
                    view3 = new vl6(wl6Var, context3);
                } else if (i == 5) {
                    view3 = new c5c(23, null, context3, false, true);
                }
                return new eo9(view3);
            default:
                bm9 bm9Var = (bm9) obj;
                if (i == 1) {
                    bm9Var.V = new FrameLayout(bm9Var.getContext());
                    e29 e29Var = new e29(0, null, bm9Var.getContext());
                    bm9Var.y0 = e29Var;
                    int v0 = l8c.v0(null, l8c.z8, false);
                    int i4 = l8c.b5;
                    e29Var.setColor(or2.f(0.7f, v0, l8c.v0(null, i4, false)));
                    n9c.s(bm9Var.y0, i4, null, PorterDuff.Mode.MULTIPLY);
                    bm9Var.y0.setScaleX(0.0f);
                    bm9Var.y0.setScaleY(0.0f);
                    bm9Var.y0.setPadding(cn.M(1.0f), cn.M(1.0f), cn.M(1.0f), cn.M(1.0f));
                    bm9Var.V.addView(bm9Var.y0, mgf.e(26, 26, 17));
                    bm9Var.y0.setOnClickListener(new View.OnClickListener(this) { // from class: rl9
                        public final /* synthetic */ ae3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b5 = b2;
                            ae3 ae3Var = this.b;
                            switch (b5) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    bm9 bm9Var2 = (bm9) ae3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new z19(bm9Var2.x0, 4, true).show();
                                    break;
                                default:
                                    ((bm9) ae3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = bm9Var.V;
                } else if (i != 2) {
                    view2 = new zl9(bm9Var, bm9Var.getContext());
                } else {
                    bm9Var.W = new wga(bm9Var, bm9Var.getContext());
                    ka3 ka3Var = new ka3(bm9Var, bm9Var.getContext());
                    bm9Var.z0 = ka3Var;
                    ka3Var.setImageResource(R.drawable.msg_reactions_expand);
                    bm9Var.z0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    byte b5 = bm9Var.Q0;
                    if (b5 == 1 || b5 == 2 || b5 == 4) {
                        bm9Var.z0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                    } else {
                        n9c.s(bm9Var.z0, l8c.b5, null, PorterDuff.Mode.MULTIPLY);
                    }
                    ka3 ka3Var2 = bm9Var.z0;
                    int M = cn.M(28.0f);
                    int i5 = l8c.c6;
                    n9c.R(ka3Var2, l8c.g0(M, 0, or2.p(l8c.v0(null, i5, false), 40)), null, n9c.g(i5, 40), null);
                    bm9Var.z0.setPadding(cn.M(2.0f), cn.M(2.0f), cn.M(2.0f), cn.M(2.0f));
                    bm9Var.z0.setContentDescription(xo6.M0(2131754879, null));
                    bm9Var.W.addView(bm9Var.z0, mgf.e(30, 30, 17));
                    bm9Var.z0.setOnClickListener(new View.OnClickListener(this) { // from class: rl9
                        public final /* synthetic */ ae3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b52 = b3;
                            ae3 ae3Var = this.b;
                            switch (b52) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    bm9 bm9Var2 = (bm9) ae3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new z19(bm9Var2.x0, 4, true).show();
                                    break;
                                default:
                                    ((bm9) ae3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = bm9Var.W;
                }
                int topOffset = ((bm9Var.getLayoutParams().height - ((int) bm9Var.getTopOffset())) - bm9Var.getPaddingTop()) - bm9Var.getPaddingBottom();
                view2.setLayoutParams(new hp9(topOffset - cn.M(12.0f), topOffset));
                return new eo9(view2);
        }
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((bm9) this.e).d;
                int i = vp9Var.f;
                if ((i == 0 || i == 3) && (b = vp9Var.b()) >= 0 && b < arrayList.size()) {
                    ((zl9) vp9Var.a).f(((sl9) arrayList.get(b)).c, false);
                    break;
                }
                break;
        }
    }
}
