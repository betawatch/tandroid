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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rd3 extends oa {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rd3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        switch (this.d) {
            case 0:
                od3 od3Var = (od3) ((td3) this.e).n3.get(qo9Var.b());
                int i = od3Var.a;
                if (i != 5) {
                    if (i != 2 || od3Var.h == -1) {
                        break;
                    }
                }
                break;
            case 1:
                int i2 = qo9Var.f;
                if (i2 != 4 && i2 != 3 && i2 != 5) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // un9
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((td3) obj).n3.size();
            case 1:
                return ((ol6) obj).s.size();
            default:
                return ((wk9) obj).d.size();
        }
    }

    @Override // un9
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((od3) ((td3) obj).n3.get(i)).a;
            case 1:
                ArrayList arrayList = ((ol6) obj).s;
                if (i < 0 || i >= arrayList.size()) {
                    return 2;
                }
                return ((il6) arrayList.get(i)).a;
            default:
                return ((nk9) ((wk9) obj).d.get(i)).a;
        }
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        float f;
        byte b = this.d;
        Boolean bool = null;
        Object obj = this.e;
        switch (b) {
            case 0:
                td3 td3Var = (td3) obj;
                ArrayList arrayList = td3Var.n3;
                int b2 = qo9Var.b();
                View view = qo9Var.a;
                od3 od3Var = (od3) arrayList.get(b2);
                int i2 = qo9Var.f;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    if (i2 != 5) {
                                        if (i2 == 6) {
                                            ((ud3) view).setTop(true);
                                            break;
                                        }
                                    } else {
                                        ((ymd) view).k(od3Var.f.toString(), false);
                                        break;
                                    }
                                } else {
                                    ((mr5) view).setText(od3Var.f);
                                    break;
                                }
                            } else {
                                ((ond) view).setText(od3Var.f);
                                break;
                            }
                        } else {
                            md3 md3Var = (md3) view;
                            int i3 = od3Var.d;
                            int i4 = od3Var.e;
                            int i5 = od3Var.c;
                            CharSequence charSequence = od3Var.f;
                            String str = od3Var.g;
                            int i6 = i + 1;
                            boolean z = i6 < b() && ((od3) arrayList.get(i6)).a == i2;
                            ImageView imageView = md3Var.a;
                            if (i5 == 0) {
                                imageView.setVisibility(8);
                            } else {
                                imageView.setVisibility(0);
                                boolean o = fqd.I.o();
                                ei7 ei7Var = new ei7((byte) 1);
                                ei7Var.b(i3, i4);
                                ei7Var.b = o;
                                imageView.setBackground(ei7Var);
                                imageView.setImageResource(i5);
                            }
                            md3Var.b.setText(charSequence);
                            md3Var.d.setText(str);
                            md3Var.e = z;
                            md3Var.setWillNotDraw(!z);
                            int i7 = od3Var.h;
                            if (i7 >= 0) {
                                sd3[] sd3VarArr = td3Var.r3;
                                if (i7 >= sd3VarArr.length || sd3VarArr[i7].c > 0) {
                                    bool = Boolean.valueOf(td3Var.t3[i7]);
                                }
                            }
                            ImageView imageView2 = md3Var.c;
                            if (bool != null) {
                                imageView2.setVisibility(0);
                                imageView2.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(360L).setInterpolator(c93.h).start();
                                break;
                            } else {
                                imageView2.setVisibility(8);
                                break;
                            }
                        }
                    } else {
                        ((vd3) view).a.setText(od3Var.f);
                        break;
                    }
                } else {
                    v81 v81Var = (v81) view;
                    if (td3Var.r3 != null) {
                        v81Var.e(td3Var.u3, td3Var.i3, td3Var.s3);
                    }
                    td3Var.i3 = false;
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = ((ol6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    il6 il6Var = (il6) arrayList2.get(i);
                    int i8 = qo9Var.f;
                    View view2 = qo9Var.a;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (i8 != 3 && i8 != 4) {
                                    if (i8 == 5) {
                                        ymd ymdVar = (ymd) view2;
                                        if (il6Var.f) {
                                            ymdVar.l(il6Var.c, wp7.g1().getBoolean("view_animations", true), false);
                                            break;
                                        }
                                    }
                                } else {
                                    int i9 = i + 1;
                                    boolean z2 = i9 < arrayList2.size() && ((il6) arrayList2.get(i9)).a != 2;
                                    nl6 nl6Var = (nl6) view2;
                                    Switch r2 = nl6Var.f;
                                    ImageView imageView3 = nl6Var.e;
                                    ip ipVar = nl6Var.d;
                                    ImageView imageView4 = nl6Var.a;
                                    ac acVar = nl6Var.c;
                                    int i10 = il6Var.a;
                                    String str2 = il6Var.c;
                                    int i11 = il6Var.e;
                                    vk2 vk2Var = nl6Var.h;
                                    if (i10 == 3) {
                                        vk2Var.setVisibility(8);
                                        imageView4.setVisibility(0);
                                        imageView4.setImageResource(il6Var.d);
                                        acVar.setText(str2);
                                        boolean z3 = Integer.bitCount(i11) > 1;
                                        nl6Var.w = z3;
                                        if (z3) {
                                            nl6Var.c(il6Var, false);
                                            ipVar.setVisibility(0);
                                            imageView3.setVisibility(0);
                                        } else {
                                            ipVar.setVisibility(8);
                                            imageView3.setVisibility(8);
                                        }
                                        acVar.setTranslationX(0.0f);
                                        r2.setVisibility(0);
                                        r2.c(gl6.e(i11), false);
                                        nl6Var.r = Integer.bitCount(i11) > 1;
                                    } else {
                                        vk2Var.setVisibility(0);
                                        vk2Var.a(gl6.e(i11), false);
                                        imageView4.setVisibility(8);
                                        r2.setVisibility(8);
                                        ipVar.setVisibility(8);
                                        imageView3.setVisibility(8);
                                        acVar.setText(str2);
                                        acVar.setTranslationX(an.M(41.0f) * (oo6.a0 ? -2.2f : 1.0f));
                                        nl6Var.w = false;
                                        nl6Var.r = false;
                                    }
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nl6Var.b.getLayoutParams();
                                    if (il6Var.a == 3) {
                                        f = (oo6.a0 ? 64 : 75) + 4;
                                    } else {
                                        f = 8.0f;
                                    }
                                    marginLayoutParams.rightMargin = an.M(f);
                                    nl6Var.n = z2;
                                    nl6Var.setWillNotDraw((z2 || nl6Var.r) ? false : true);
                                    nl6Var.b(gl6.f(), false);
                                    break;
                                }
                            } else {
                                ond ondVar = (ond) view2;
                                String str3 = il6Var.c;
                                if (TextUtils.isEmpty(str3)) {
                                    ondVar.setFixedSize(12);
                                } else {
                                    ondVar.setFixedSize(0);
                                }
                                ondVar.setText(str3);
                                ondVar.setContentDescription(str3);
                                ondVar.setBackground(null);
                                break;
                            }
                        } else {
                            ((ml6) view2).a();
                            break;
                        }
                    } else {
                        ((mr5) view2).setText(il6Var.c);
                        break;
                    }
                }
                break;
            default:
                int i12 = qo9Var.f;
                if (i12 == 0 || i12 == 3) {
                    uk9 uk9Var = (uk9) qo9Var.a;
                    uk9Var.setScaleX(1.0f);
                    uk9Var.setScaleY(1.0f);
                    uk9Var.d(i, ((nk9) ((wk9) obj).d.get(i)).c);
                    break;
                }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.d;
        Object obj = this.e;
        View view3 = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                td3 td3Var = (td3) obj;
                bqd bqdVar = td3Var.r2;
                if (i == 0) {
                    Context context = td3Var.getContext();
                    int[] iArr = wd3.s;
                    qd3 qd3Var = new qd3(this, context, iArr.length, iArr, wd3.w);
                    td3Var.y3 = qd3Var;
                    qd3Var.setInterceptTouch(false);
                    View view4 = td3Var.y3;
                    view4.setTag(-33024);
                    view = view4;
                } else if (i == 1) {
                    Context context2 = td3Var.getContext();
                    vd3 vd3Var = new vd3(context2);
                    TextView textView = new TextView(context2);
                    vd3Var.a = textView;
                    textView.setGravity(17);
                    textView.setTextSize(1, 13.0f);
                    hrd.X(textView, fqd.s6, null);
                    vd3Var.addView(textView, hyg.d(-1, -2.0f, q28.D1, 24.0f, 0.0f, 24.0f, 14.0f));
                    vd3Var.setTag(-33024);
                    view = vd3Var;
                } else if (i == 3) {
                    view = new ond(td3Var.getContext());
                } else if (i == 4) {
                    View mr5Var = new mr5(td3Var.getContext());
                    hrd.h(fqd.X5, bqdVar, mr5Var);
                    view = mr5Var;
                } else if (i != 5) {
                    byte b4 = 6;
                    if (i == 6) {
                        ud3 ud3Var = new ud3(td3Var.getContext());
                        ud3Var.a = new Path();
                        Paint paint = new Paint(1);
                        ud3Var.b = paint;
                        ud3Var.c = true;
                        paint.setShadowLayer(an.M(1.0f), 0.0f, an.M(-0.66f), 251658240);
                        paint.setColor(fqd.v0(null, fqd.X5, false));
                        view = ud3Var;
                    } else if (i != 7) {
                        view = new md3(td3Var.z3, td3Var.getContext());
                    } else {
                        View fa2Var = new fa2(td3Var.getContext(), b4);
                        int i2 = fqd.X5;
                        int i3 = td3.A3;
                        hrd.h(i2, td3Var.r2, fa2Var);
                        view = fa2Var;
                    }
                } else {
                    ymd ymdVar = new ymd(td3Var.getContext());
                    hrd.W(ymdVar.getTextView(), fqd.j7, bqdVar);
                    hrd.h(fqd.X5, bqdVar, ymdVar);
                    view = ymdVar;
                }
                return new zm9(view);
            case 1:
                ol6 ol6Var = (ol6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view3 = new mr5(context3);
                } else if (i == 1) {
                    view3 = new ml6(ol6Var, context3);
                } else if (i == 2) {
                    view3 = new hl6(context3);
                } else if (i == 3 || i == 4) {
                    view3 = new nl6(ol6Var, context3);
                } else if (i == 5) {
                    view3 = new ymd(23, null, context3, false, true);
                }
                return new zm9(view3);
            default:
                wk9 wk9Var = (wk9) obj;
                if (i == 1) {
                    wk9Var.V = new FrameLayout(wk9Var.getContext());
                    b19 b19Var = new b19(0, null, wk9Var.getContext());
                    wk9Var.y0 = b19Var;
                    int v0 = fqd.v0(null, fqd.z8, false);
                    int i4 = fqd.b5;
                    b19Var.setColor(fr2.f(0.7f, v0, fqd.v0(null, i4, false)));
                    hrd.s(wk9Var.y0, i4, null, PorterDuff.Mode.MULTIPLY);
                    wk9Var.y0.setScaleX(0.0f);
                    wk9Var.y0.setScaleY(0.0f);
                    wk9Var.y0.setPadding(an.M(1.0f), an.M(1.0f), an.M(1.0f), an.M(1.0f));
                    wk9Var.V.addView(wk9Var.y0, hyg.e(26, 26, 17));
                    wk9Var.y0.setOnClickListener(new View.OnClickListener(this) { // from class: mk9
                        public final /* synthetic */ rd3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b5 = b2;
                            rd3 rd3Var = this.b;
                            switch (b5) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    wk9 wk9Var2 = (wk9) rd3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new w09(wk9Var2.x0, 4, true).show();
                                    break;
                                default:
                                    ((wk9) rd3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = wk9Var.V;
                } else if (i != 2) {
                    view2 = new uk9(wk9Var, wk9Var.getContext());
                } else {
                    wk9Var.W = new qfa(wk9Var, wk9Var.getContext());
                    aa3 aa3Var = new aa3(wk9Var, wk9Var.getContext());
                    wk9Var.z0 = aa3Var;
                    aa3Var.setImageResource(R.drawable.msg_reactions_expand);
                    wk9Var.z0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    byte b5 = wk9Var.Q0;
                    if (b5 == 1 || b5 == 2 || b5 == 4) {
                        wk9Var.z0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                    } else {
                        hrd.s(wk9Var.z0, fqd.b5, null, PorterDuff.Mode.MULTIPLY);
                    }
                    aa3 aa3Var2 = wk9Var.z0;
                    int M = an.M(28.0f);
                    int i5 = fqd.c6;
                    hrd.R(aa3Var2, fqd.g0(M, 0, fr2.p(fqd.v0(null, i5, false), 40)), null, hrd.g(i5, 40), null);
                    wk9Var.z0.setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(2.0f));
                    wk9Var.z0.setContentDescription(oo6.M0(2131754879, null));
                    wk9Var.W.addView(wk9Var.z0, hyg.e(30, 30, 17));
                    wk9Var.z0.setOnClickListener(new View.OnClickListener(this) { // from class: mk9
                        public final /* synthetic */ rd3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b52 = b3;
                            rd3 rd3Var = this.b;
                            switch (b52) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    wk9 wk9Var2 = (wk9) rd3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new w09(wk9Var2.x0, 4, true).show();
                                    break;
                                default:
                                    ((wk9) rd3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = wk9Var.W;
                }
                int topOffset = ((wk9Var.getLayoutParams().height - ((int) wk9Var.getTopOffset())) - wk9Var.getPaddingTop()) - wk9Var.getPaddingBottom();
                view2.setLayoutParams(new co9(topOffset - an.M(12.0f), topOffset));
                return new zm9(view2);
        }
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((wk9) this.e).d;
                int i = qo9Var.f;
                if ((i == 0 || i == 3) && (b = qo9Var.b()) >= 0 && b < arrayList.size()) {
                    ((uk9) qo9Var.a).f(((nk9) arrayList.get(b)).c, false);
                    break;
                }
                break;
        }
    }
}
