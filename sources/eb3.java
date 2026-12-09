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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class eb3 extends oa {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public /* synthetic */ eb3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        switch (this.d) {
            case 0:
                bb3 bb3Var = (bb3) ((gb3) this.e).l3.get(ig9Var.b());
                int i = bb3Var.a;
                if (i != 5) {
                    if (i != 2 || bb3Var.h == -1) {
                        break;
                    }
                }
                break;
            case 1:
                int i2 = ig9Var.f;
                if (i2 != 4 && i2 != 3 && i2 != 5) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // mf9
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((gb3) obj).l3.size();
            case 1:
                return ((je6) obj).s.size();
            default:
                return ((nc9) obj).d.size();
        }
    }

    @Override // mf9
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((bb3) ((gb3) obj).l3.get(i)).a;
            case 1:
                ArrayList arrayList = ((je6) obj).s;
                if (i < 0 || i >= arrayList.size()) {
                    return 2;
                }
                return ((de6) arrayList.get(i)).a;
            default:
                return ((ec9) ((nc9) obj).d.get(i)).a;
        }
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        float f;
        byte b = this.d;
        Boolean bool = null;
        Object obj = this.e;
        switch (b) {
            case 0:
                gb3 gb3Var = (gb3) obj;
                ArrayList arrayList = gb3Var.l3;
                int b2 = ig9Var.b();
                View view = ig9Var.a;
                bb3 bb3Var = (bb3) arrayList.get(b2);
                int i2 = ig9Var.f;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    if (i2 != 5) {
                                        if (i2 == 6) {
                                            ((hb3) view).setTop(true);
                                            break;
                                        }
                                    } else {
                                        ((gtb) view).k(bb3Var.f.toString(), false);
                                        break;
                                    }
                                } else {
                                    ((zk5) view).setText(bb3Var.f);
                                    break;
                                }
                            } else {
                                ((wtb) view).setText(bb3Var.f);
                                break;
                            }
                        } else {
                            za3 za3Var = (za3) view;
                            int i3 = bb3Var.d;
                            int i4 = bb3Var.e;
                            int i5 = bb3Var.c;
                            CharSequence charSequence = bb3Var.f;
                            String str = bb3Var.g;
                            int i6 = i + 1;
                            boolean z = i6 < b() && ((bb3) arrayList.get(i6)).a == i2;
                            ImageView imageView = za3Var.a;
                            if (i5 == 0) {
                                imageView.setVisibility(8);
                            } else {
                                imageView.setVisibility(0);
                                boolean o = nwb.I.o();
                                mb7 mb7Var = new mb7((byte) 1);
                                mb7Var.b(i3, i4);
                                mb7Var.b = o;
                                imageView.setBackground(mb7Var);
                                imageView.setImageResource(i5);
                            }
                            za3Var.b.setText(charSequence);
                            za3Var.d.setText(str);
                            za3Var.e = z;
                            za3Var.setWillNotDraw(!z);
                            int i7 = bb3Var.h;
                            if (i7 >= 0) {
                                fb3[] fb3VarArr = gb3Var.p3;
                                if (i7 >= fb3VarArr.length || fb3VarArr[i7].c > 0) {
                                    bool = Boolean.valueOf(gb3Var.r3[i7]);
                                }
                            }
                            ImageView imageView2 = za3Var.c;
                            if (bool != null) {
                                imageView2.setVisibility(0);
                                imageView2.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(360L).setInterpolator(t63.h).start();
                                break;
                            } else {
                                imageView2.setVisibility(8);
                                break;
                            }
                        }
                    } else {
                        ((ib3) view).a.setText(bb3Var.f);
                        break;
                    }
                } else {
                    i71 i71Var = (i71) view;
                    if (gb3Var.p3 != null) {
                        i71Var.e(gb3Var.s3, gb3Var.g3, gb3Var.q3);
                    }
                    gb3Var.g3 = false;
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = ((je6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    de6 de6Var = (de6) arrayList2.get(i);
                    int i8 = ig9Var.f;
                    View view2 = ig9Var.a;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (i8 != 3 && i8 != 4) {
                                    if (i8 == 5) {
                                        gtb gtbVar = (gtb) view2;
                                        if (de6Var.f) {
                                            gtbVar.l(de6Var.c, xi7.e1().getBoolean("view_animations", true), false);
                                            break;
                                        }
                                    }
                                } else {
                                    int i9 = i + 1;
                                    boolean z2 = i9 < arrayList2.size() && ((de6) arrayList2.get(i9)).a != 2;
                                    ie6 ie6Var = (ie6) view2;
                                    Switch r2 = ie6Var.f;
                                    ImageView imageView3 = ie6Var.e;
                                    io ioVar = ie6Var.d;
                                    ImageView imageView4 = ie6Var.a;
                                    ac acVar = ie6Var.c;
                                    int i10 = de6Var.a;
                                    String str2 = de6Var.c;
                                    int i11 = de6Var.e;
                                    mi2 mi2Var = ie6Var.h;
                                    if (i10 == 3) {
                                        mi2Var.setVisibility(8);
                                        imageView4.setVisibility(0);
                                        imageView4.setImageResource(de6Var.d);
                                        acVar.setText(str2);
                                        boolean z3 = Integer.bitCount(i11) > 1;
                                        ie6Var.w = z3;
                                        if (z3) {
                                            ie6Var.c(de6Var, false);
                                            ioVar.setVisibility(0);
                                            imageView3.setVisibility(0);
                                        } else {
                                            ioVar.setVisibility(8);
                                            imageView3.setVisibility(8);
                                        }
                                        acVar.setTranslationX(0.0f);
                                        r2.setVisibility(0);
                                        r2.c(be6.e(i11), false);
                                        ie6Var.r = Integer.bitCount(i11) > 1;
                                    } else {
                                        mi2Var.setVisibility(0);
                                        mi2Var.a(be6.e(i11), false);
                                        imageView4.setVisibility(8);
                                        r2.setVisibility(8);
                                        ioVar.setVisibility(8);
                                        imageView3.setVisibility(8);
                                        acVar.setText(str2);
                                        acVar.setTranslationX(bm.M(41.0f) * (kh6.a0 ? -2.2f : 1.0f));
                                        ie6Var.w = false;
                                        ie6Var.r = false;
                                    }
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ie6Var.b.getLayoutParams();
                                    if (de6Var.a == 3) {
                                        f = (kh6.a0 ? 64 : 75) + 4;
                                    } else {
                                        f = 8.0f;
                                    }
                                    marginLayoutParams.rightMargin = bm.M(f);
                                    ie6Var.n = z2;
                                    ie6Var.setWillNotDraw((z2 || ie6Var.r) ? false : true);
                                    ie6Var.b(be6.f(), false);
                                    break;
                                }
                            } else {
                                wtb wtbVar = (wtb) view2;
                                String str3 = de6Var.c;
                                if (TextUtils.isEmpty(str3)) {
                                    wtbVar.setFixedSize(12);
                                } else {
                                    wtbVar.setFixedSize(0);
                                }
                                wtbVar.setText(str3);
                                wtbVar.setContentDescription(str3);
                                wtbVar.setBackground(null);
                                break;
                            }
                        } else {
                            ((he6) view2).a();
                            break;
                        }
                    } else {
                        ((zk5) view2).setText(de6Var.c);
                        break;
                    }
                }
                break;
            default:
                int i12 = ig9Var.f;
                if (i12 == 0 || i12 == 3) {
                    lc9 lc9Var = (lc9) ig9Var.a;
                    lc9Var.setScaleX(1.0f);
                    lc9Var.setScaleY(1.0f);
                    lc9Var.d(i, ((ec9) ((nc9) obj).d.get(i)).c);
                    break;
                }
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.d;
        Object obj = this.e;
        View view3 = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                gb3 gb3Var = (gb3) obj;
                iwb iwbVar = gb3Var.o2;
                if (i == 0) {
                    Context context = gb3Var.getContext();
                    int[] iArr = jb3.s;
                    db3 db3Var = new db3(this, context, iArr.length, iArr, jb3.w);
                    gb3Var.w3 = db3Var;
                    db3Var.setInterceptTouch(false);
                    View view4 = gb3Var.w3;
                    view4.setTag(-33024);
                    view = view4;
                } else if (i == 1) {
                    Context context2 = gb3Var.getContext();
                    ib3 ib3Var = new ib3(context2);
                    TextView textView = new TextView(context2);
                    ib3Var.a = textView;
                    textView.setGravity(17);
                    textView.setTextSize(1, 13.0f);
                    lxb.X(textView, nwb.y6, null);
                    ib3Var.addView(textView, k1f.d(-1, -2.0f, dv7.D1, 24.0f, 0.0f, 24.0f, 14.0f));
                    ib3Var.setTag(-33024);
                    view = ib3Var;
                } else if (i == 3) {
                    view = new wtb(gb3Var.getContext());
                } else if (i == 4) {
                    View zk5Var = new zk5(gb3Var.getContext());
                    lxb.h(nwb.d6, iwbVar, zk5Var);
                    view = zk5Var;
                } else if (i != 5) {
                    byte b4 = 6;
                    if (i == 6) {
                        hb3 hb3Var = new hb3(gb3Var.getContext());
                        hb3Var.a = new Path();
                        Paint paint = new Paint(1);
                        hb3Var.b = paint;
                        hb3Var.c = true;
                        paint.setShadowLayer(bm.M(1.0f), 0.0f, bm.M(-0.66f), 251658240);
                        paint.setColor(nwb.x0(null, nwb.d6, false));
                        view = hb3Var;
                    } else if (i != 7) {
                        view = new za3(gb3Var.x3, gb3Var.getContext());
                    } else {
                        View q82Var = new q82(gb3Var.getContext(), b4);
                        int i2 = nwb.d6;
                        int i3 = gb3.y3;
                        lxb.h(i2, gb3Var.o2, q82Var);
                        view = q82Var;
                    }
                } else {
                    gtb gtbVar = new gtb(gb3Var.getContext());
                    lxb.W(gtbVar.getTextView(), nwb.p7, iwbVar);
                    lxb.h(nwb.d6, iwbVar, gtbVar);
                    view = gtbVar;
                }
                return new re9(view);
            case 1:
                je6 je6Var = (je6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view3 = new zk5(context3);
                } else if (i == 1) {
                    view3 = new he6(je6Var, context3);
                } else if (i == 2) {
                    view3 = new ce6(context3);
                } else if (i == 3 || i == 4) {
                    view3 = new ie6(je6Var, context3);
                } else if (i == 5) {
                    view3 = new gtb(23, null, context3, false, true);
                }
                return new re9(view3);
            default:
                nc9 nc9Var = (nc9) obj;
                if (i == 1) {
                    nc9Var.S = new FrameLayout(nc9Var.getContext());
                    dt8 dt8Var = new dt8(0, null, nc9Var.getContext());
                    nc9Var.v0 = dt8Var;
                    int x0 = nwb.x0(null, nwb.F8, false);
                    int i4 = nwb.h5;
                    dt8Var.setColor(vo2.f(0.7f, x0, nwb.x0(null, i4, false)));
                    lxb.s(nc9Var.v0, i4, null, PorterDuff.Mode.MULTIPLY);
                    nc9Var.v0.setScaleX(0.0f);
                    nc9Var.v0.setScaleY(0.0f);
                    nc9Var.v0.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
                    nc9Var.S.addView(nc9Var.v0, k1f.e(26, 26, 17));
                    nc9Var.v0.setOnClickListener(new View.OnClickListener(this) { // from class: dc9
                        public final /* synthetic */ eb3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b5 = b2;
                            eb3 eb3Var = this.b;
                            switch (b5) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    nc9 nc9Var2 = (nc9) eb3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new ys8(nc9Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((nc9) eb3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = nc9Var.S;
                } else if (i != 2) {
                    view2 = new lc9(nc9Var, nc9Var.getContext());
                } else {
                    nc9Var.T = new pu(nc9Var, nc9Var.getContext());
                    r73 r73Var = new r73(nc9Var, nc9Var.getContext());
                    nc9Var.w0 = r73Var;
                    r73Var.setImageResource(R.drawable.msg_reactions_expand);
                    nc9Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    byte b5 = nc9Var.N0;
                    if (b5 == 1 || b5 == 2 || b5 == 4) {
                        nc9Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                    } else {
                        lxb.s(nc9Var.w0, nwb.h5, null, PorterDuff.Mode.MULTIPLY);
                    }
                    r73 r73Var2 = nc9Var.w0;
                    int M = bm.M(28.0f);
                    int i5 = nwb.i6;
                    lxb.R(r73Var2, nwb.h0(M, 0, vo2.o(nwb.x0(null, i5, false), 40)), null, lxb.g(i5, 40), null);
                    nc9Var.w0.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
                    nc9Var.w0.setContentDescription(kh6.M0(2131754879, null));
                    nc9Var.T.addView(nc9Var.w0, k1f.e(30, 30, 17));
                    nc9Var.w0.setOnClickListener(new View.OnClickListener(this) { // from class: dc9
                        public final /* synthetic */ eb3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b52 = b3;
                            eb3 eb3Var = this.b;
                            switch (b52) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    nc9 nc9Var2 = (nc9) eb3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new ys8(nc9Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((nc9) eb3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = nc9Var.T;
                }
                int topOffset = ((nc9Var.getLayoutParams().height - ((int) nc9Var.getTopOffset())) - nc9Var.getPaddingTop()) - nc9Var.getPaddingBottom();
                view2.setLayoutParams(new uf9(topOffset - bm.M(12.0f), topOffset));
                return new re9(view2);
        }
    }

    @Override // mf9
    public final void y(ig9 ig9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((nc9) this.e).d;
                int i = ig9Var.f;
                if ((i == 0 || i == 3) && (b = ig9Var.b()) >= 0 && b < arrayList.size()) {
                    ((lc9) ig9Var.a).f(((ec9) arrayList.get(b)).c, false);
                    break;
                }
                break;
        }
    }
}
