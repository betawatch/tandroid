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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class lb3 extends oa {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public /* synthetic */ lb3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        switch (this.d) {
            case 0:
                ib3 ib3Var = (ib3) ((nb3) this.e).k3.get(cj9Var.b());
                int i = ib3Var.a;
                if (i != 5) {
                    if (i != 2 || ib3Var.h == -1) {
                        break;
                    }
                }
                break;
            case 1:
                int i2 = cj9Var.f;
                if (i2 != 4 && i2 != 3 && i2 != 5) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // gi9
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((nb3) obj).k3.size();
            case 1:
                return ((vf6) obj).s.size();
            default:
                return ((hf9) obj).d.size();
        }
    }

    @Override // gi9
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((ib3) ((nb3) obj).k3.get(i)).a;
            case 1:
                ArrayList arrayList = ((vf6) obj).s;
                if (i < 0 || i >= arrayList.size()) {
                    return 2;
                }
                return ((pf6) arrayList.get(i)).a;
            default:
                return ((ye9) ((hf9) obj).d.get(i)).a;
        }
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        float f;
        byte b = this.d;
        Boolean bool = null;
        Object obj = this.e;
        switch (b) {
            case 0:
                nb3 nb3Var = (nb3) obj;
                ArrayList arrayList = nb3Var.k3;
                int b2 = cj9Var.b();
                View view = cj9Var.a;
                ib3 ib3Var = (ib3) arrayList.get(b2);
                int i2 = cj9Var.f;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    if (i2 != 5) {
                                        if (i2 == 6) {
                                            ((ob3) view).setTop(true);
                                            break;
                                        }
                                    } else {
                                        ((gxb) view).k(ib3Var.f.toString(), false);
                                        break;
                                    }
                                } else {
                                    ((jm5) view).setText(ib3Var.f);
                                    break;
                                }
                            } else {
                                ((wxb) view).setText(ib3Var.f);
                                break;
                            }
                        } else {
                            gb3 gb3Var = (gb3) view;
                            int i3 = ib3Var.d;
                            int i4 = ib3Var.e;
                            int i5 = ib3Var.c;
                            CharSequence charSequence = ib3Var.f;
                            String str = ib3Var.g;
                            int i6 = i + 1;
                            boolean z = i6 < b() && ((ib3) arrayList.get(i6)).a == i2;
                            ImageView imageView = gb3Var.a;
                            if (i5 == 0) {
                                imageView.setVisibility(8);
                            } else {
                                imageView.setVisibility(0);
                                boolean o = p0c.I.o();
                                cd7 cd7Var = new cd7((byte) 1);
                                cd7Var.b(i3, i4);
                                cd7Var.b = o;
                                imageView.setBackground(cd7Var);
                                imageView.setImageResource(i5);
                            }
                            gb3Var.b.setText(charSequence);
                            gb3Var.d.setText(str);
                            gb3Var.e = z;
                            gb3Var.setWillNotDraw(!z);
                            int i7 = ib3Var.h;
                            if (i7 >= 0) {
                                mb3[] mb3VarArr = nb3Var.o3;
                                if (i7 >= mb3VarArr.length || mb3VarArr[i7].c > 0) {
                                    bool = Boolean.valueOf(nb3Var.q3[i7]);
                                }
                            }
                            ImageView imageView2 = gb3Var.c;
                            if (bool != null) {
                                imageView2.setVisibility(0);
                                imageView2.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(360L).setInterpolator(a73.h).start();
                                break;
                            } else {
                                imageView2.setVisibility(8);
                                break;
                            }
                        }
                    } else {
                        ((pb3) view).a.setText(ib3Var.f);
                        break;
                    }
                } else {
                    i71 i71Var = (i71) view;
                    if (nb3Var.o3 != null) {
                        i71Var.e(nb3Var.r3, nb3Var.f3, nb3Var.p3);
                    }
                    nb3Var.f3 = false;
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = ((vf6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    pf6 pf6Var = (pf6) arrayList2.get(i);
                    int i8 = cj9Var.f;
                    View view2 = cj9Var.a;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (i8 != 3 && i8 != 4) {
                                    if (i8 == 5) {
                                        gxb gxbVar = (gxb) view2;
                                        if (pf6Var.f) {
                                            gxbVar.l(pf6Var.c, pk7.e1().getBoolean("view_animations", true), false);
                                            break;
                                        }
                                    }
                                } else {
                                    int i9 = i + 1;
                                    boolean z2 = i9 < arrayList2.size() && ((pf6) arrayList2.get(i9)).a != 2;
                                    uf6 uf6Var = (uf6) view2;
                                    Switch r2 = uf6Var.f;
                                    ImageView imageView3 = uf6Var.e;
                                    jo joVar = uf6Var.d;
                                    ImageView imageView4 = uf6Var.a;
                                    ac acVar = uf6Var.c;
                                    int i10 = pf6Var.a;
                                    String str2 = pf6Var.c;
                                    int i11 = pf6Var.e;
                                    yi2 yi2Var = uf6Var.h;
                                    if (i10 == 3) {
                                        yi2Var.setVisibility(8);
                                        imageView4.setVisibility(0);
                                        imageView4.setImageResource(pf6Var.d);
                                        acVar.setText(str2);
                                        boolean z3 = Integer.bitCount(i11) > 1;
                                        uf6Var.w = z3;
                                        if (z3) {
                                            uf6Var.c(pf6Var, false);
                                            joVar.setVisibility(0);
                                            imageView3.setVisibility(0);
                                        } else {
                                            joVar.setVisibility(8);
                                            imageView3.setVisibility(8);
                                        }
                                        acVar.setTranslationX(0.0f);
                                        r2.setVisibility(0);
                                        r2.c(nf6.e(i11), false);
                                        uf6Var.r = Integer.bitCount(i11) > 1;
                                    } else {
                                        yi2Var.setVisibility(0);
                                        yi2Var.a(nf6.e(i11), false);
                                        imageView4.setVisibility(8);
                                        r2.setVisibility(8);
                                        joVar.setVisibility(8);
                                        imageView3.setVisibility(8);
                                        acVar.setText(str2);
                                        acVar.setTranslationX(bm.M(41.0f) * (wi6.a0 ? -2.2f : 1.0f));
                                        uf6Var.w = false;
                                        uf6Var.r = false;
                                    }
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) uf6Var.b.getLayoutParams();
                                    if (pf6Var.a == 3) {
                                        f = (wi6.a0 ? 64 : 75) + 4;
                                    } else {
                                        f = 8.0f;
                                    }
                                    marginLayoutParams.rightMargin = bm.M(f);
                                    uf6Var.n = z2;
                                    uf6Var.setWillNotDraw((z2 || uf6Var.r) ? false : true);
                                    uf6Var.b(nf6.f(), false);
                                    break;
                                }
                            } else {
                                wxb wxbVar = (wxb) view2;
                                String str3 = pf6Var.c;
                                if (TextUtils.isEmpty(str3)) {
                                    wxbVar.setFixedSize(12);
                                } else {
                                    wxbVar.setFixedSize(0);
                                }
                                wxbVar.setText(str3);
                                wxbVar.setContentDescription(str3);
                                wxbVar.setBackground(null);
                                break;
                            }
                        } else {
                            ((tf6) view2).a();
                            break;
                        }
                    } else {
                        ((jm5) view2).setText(pf6Var.c);
                        break;
                    }
                }
                break;
            default:
                int i12 = cj9Var.f;
                if (i12 == 0 || i12 == 3) {
                    ff9 ff9Var = (ff9) cj9Var.a;
                    ff9Var.setScaleX(1.0f);
                    ff9Var.setScaleY(1.0f);
                    ff9Var.d(i, ((ye9) ((hf9) obj).d.get(i)).c);
                    break;
                }
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.d;
        Object obj = this.e;
        View view3 = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                nb3 nb3Var = (nb3) obj;
                k0c k0cVar = nb3Var.o2;
                if (i == 0) {
                    Context context = nb3Var.getContext();
                    int[] iArr = qb3.s;
                    kb3 kb3Var = new kb3(this, context, iArr.length, iArr, qb3.w);
                    nb3Var.v3 = kb3Var;
                    kb3Var.setInterceptTouch(false);
                    View view4 = nb3Var.v3;
                    view4.setTag(-33024);
                    view = view4;
                } else if (i == 1) {
                    Context context2 = nb3Var.getContext();
                    pb3 pb3Var = new pb3(context2);
                    TextView textView = new TextView(context2);
                    pb3Var.a = textView;
                    textView.setGravity(17);
                    textView.setTextSize(1, 13.0f);
                    r1c.X(textView, p0c.s6, null);
                    pb3Var.addView(textView, n6f.d(-1, -2.0f, xw7.D1, 24.0f, 0.0f, 24.0f, 14.0f));
                    pb3Var.setTag(-33024);
                    view = pb3Var;
                } else if (i == 3) {
                    view = new wxb(nb3Var.getContext());
                } else if (i == 4) {
                    View jm5Var = new jm5(nb3Var.getContext());
                    r1c.h(p0c.X5, k0cVar, jm5Var);
                    view = jm5Var;
                } else if (i != 5) {
                    byte b4 = 6;
                    if (i == 6) {
                        ob3 ob3Var = new ob3(nb3Var.getContext());
                        ob3Var.a = new Path();
                        Paint paint = new Paint(1);
                        ob3Var.b = paint;
                        ob3Var.c = true;
                        paint.setShadowLayer(bm.M(1.0f), 0.0f, bm.M(-0.66f), 251658240);
                        paint.setColor(p0c.v0(null, p0c.X5, false));
                        view = ob3Var;
                    } else if (i != 7) {
                        view = new gb3(nb3Var.w3, nb3Var.getContext());
                    } else {
                        View i82Var = new i82(nb3Var.getContext(), b4);
                        int i2 = p0c.X5;
                        int i3 = nb3.x3;
                        r1c.h(i2, nb3Var.o2, i82Var);
                        view = i82Var;
                    }
                } else {
                    gxb gxbVar = new gxb(nb3Var.getContext());
                    r1c.W(gxbVar.getTextView(), p0c.j7, k0cVar);
                    r1c.h(p0c.X5, k0cVar, gxbVar);
                    view = gxbVar;
                }
                return new lh9(view);
            case 1:
                vf6 vf6Var = (vf6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view3 = new jm5(context3);
                } else if (i == 1) {
                    view3 = new tf6(vf6Var, context3);
                } else if (i == 2) {
                    view3 = new of6(context3);
                } else if (i == 3 || i == 4) {
                    view3 = new uf6(vf6Var, context3);
                } else if (i == 5) {
                    view3 = new gxb(23, null, context3, false, true);
                }
                return new lh9(view3);
            default:
                hf9 hf9Var = (hf9) obj;
                if (i == 1) {
                    hf9Var.S = new FrameLayout(hf9Var.getContext());
                    qv8 qv8Var = new qv8(0, null, hf9Var.getContext());
                    hf9Var.v0 = qv8Var;
                    int v0 = p0c.v0(null, p0c.z8, false);
                    int i4 = p0c.b5;
                    qv8Var.setColor(fp2.f(0.7f, v0, p0c.v0(null, i4, false)));
                    r1c.s(hf9Var.v0, i4, null, PorterDuff.Mode.MULTIPLY);
                    hf9Var.v0.setScaleX(0.0f);
                    hf9Var.v0.setScaleY(0.0f);
                    hf9Var.v0.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
                    hf9Var.S.addView(hf9Var.v0, n6f.e(26, 26, 17));
                    hf9Var.v0.setOnClickListener(new View.OnClickListener(this) { // from class: xe9
                        public final /* synthetic */ lb3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b5 = b2;
                            lb3 lb3Var = this.b;
                            switch (b5) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    hf9 hf9Var2 = (hf9) lb3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new lv8(hf9Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((hf9) lb3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = hf9Var.S;
                } else if (i != 2) {
                    view2 = new ff9(hf9Var, hf9Var.getContext());
                } else {
                    hf9Var.T = new k9a(hf9Var, hf9Var.getContext());
                    y73 y73Var = new y73(hf9Var, hf9Var.getContext());
                    hf9Var.w0 = y73Var;
                    y73Var.setImageResource(R.drawable.msg_reactions_expand);
                    hf9Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    byte b5 = hf9Var.N0;
                    if (b5 == 1 || b5 == 2 || b5 == 4) {
                        hf9Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                    } else {
                        r1c.s(hf9Var.w0, p0c.b5, null, PorterDuff.Mode.MULTIPLY);
                    }
                    y73 y73Var2 = hf9Var.w0;
                    int M = bm.M(28.0f);
                    int i5 = p0c.c6;
                    r1c.R(y73Var2, p0c.g0(M, 0, fp2.p(p0c.v0(null, i5, false), 40)), null, r1c.g(i5, 40), null);
                    hf9Var.w0.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
                    hf9Var.w0.setContentDescription(wi6.M0(2131754879, null));
                    hf9Var.T.addView(hf9Var.w0, n6f.e(30, 30, 17));
                    hf9Var.w0.setOnClickListener(new View.OnClickListener(this) { // from class: xe9
                        public final /* synthetic */ lb3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b52 = b3;
                            lb3 lb3Var = this.b;
                            switch (b52) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    hf9 hf9Var2 = (hf9) lb3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new lv8(hf9Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((hf9) lb3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = hf9Var.T;
                }
                int topOffset = ((hf9Var.getLayoutParams().height - ((int) hf9Var.getTopOffset())) - hf9Var.getPaddingTop()) - hf9Var.getPaddingBottom();
                view2.setLayoutParams(new oi9(topOffset - bm.M(12.0f), topOffset));
                return new lh9(view2);
        }
    }

    @Override // gi9
    public final void y(cj9 cj9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((hf9) this.e).d;
                int i = cj9Var.f;
                if ((i == 0 || i == 3) && (b = cj9Var.b()) >= 0 && b < arrayList.size()) {
                    ((ff9) cj9Var.a).f(((ye9) arrayList.get(b)).c, false);
                    break;
                }
                break;
        }
    }
}
