// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ad5 extends bx7 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ad5(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // bx7
    public final void a(hlc hlcVar, Object obj) {
        switch (this.c) {
            case 0:
                hlcVar.removeView((View) obj);
                break;
            case 1:
                hlcVar.removeView((View) obj);
                break;
            case 2:
                hlcVar.removeView((View) obj);
                break;
            case 3:
                hlcVar.removeView((View) obj);
                break;
            default:
                hlcVar.removeView((View) obj);
                break;
        }
    }

    @Override // bx7
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((z95) obj).o1.length;
            case 1:
                return ((tt5) obj).G.length;
            case 2:
                return ((jn8) obj).n1.size();
            case 3:
                return ((mq8) obj).f.length;
            default:
                return ((stb) obj).b != 0 ? 1 : 2;
        }
    }

    @Override // bx7
    public final int c(Object obj) {
        switch (this.c) {
            case 4:
                return -1;
            default:
                return super.c(obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v34, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r23v0, types: [android.view.View, android.view.ViewGroup, hlc] */
    @Override // bx7
    public final Object e(hlc hlcVar, int i) {
        ImageView imageView;
        byte b = this.c;
        byte b2 = 9;
        int i2 = 2;
        Bitmap bitmap = null;
        byte b3 = 1;
        Object obj = this.d;
        switch (b) {
            case 0:
                ii4 ii4Var = new ii4(this, ((z95) obj).getContext(), i, b3);
                ii4Var.setOnClickListener(new w0(this, i, b2));
                ii4Var.setFocusable(true);
                ii4Var.setTag(Integer.valueOf(i));
                ii4Var.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
                ii4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                ii4Var.setLayoutParams(new ViewGroup.LayoutParams(hm.L(200.0f), -1));
                if (i == 0) {
                    ii4Var.setContentDescription(nd6.M0(2131742872, null));
                } else if (i == 1) {
                    ii4Var.setContentDescription(nd6.M0(2131742870, null));
                } else {
                    ii4Var.setContentDescription(nd6.M0(2131742871, null));
                }
                gjb h = hjb.h(hm.v2(null, i == 0 ? R.raw.record_audio : i == 1 ? R.raw.record_video_p : R.raw.record_video_l));
                h.s = false;
                ii4Var.setImageDrawable(h);
                if (ii4Var.getParent() != null) {
                    ((ViewGroup) ii4Var.getParent()).removeView(ii4Var);
                }
                hlcVar.addView(ii4Var, 0);
                return ii4Var;
            case 1:
                TextView textView = new TextView(hlcVar.getContext());
                tt5 tt5Var = (tt5) obj;
                textView.setTag(tt5Var.a);
                TextView textView2 = new TextView(hlcVar.getContext());
                textView2.setTag(tt5Var.b);
                su suVar = new su(hlcVar.getContext(), textView, textView2);
                int i3 = brb.G6;
                te4.w(textView, i3, null, 1, 26.0f);
                textView.setGravity(17);
                suVar.addView(textView, dve.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                asb.X(textView2, i3, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(hm.N(2.33f), 1.0f);
                textView2.setGravity(17);
                suVar.addView(textView2, dve.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                hlcVar.addView(suVar, 0);
                textView.setText(tt5Var.G[i]);
                textView2.setText(hm.S2(tt5Var.H[i]));
                return suVar;
            case 2:
                jn8 jn8Var = (jn8) obj;
                in8 in8Var = new in8(jn8Var, jn8Var.getContext(), i);
                hlcVar.addView(in8Var);
                in8Var.a = i;
                fo8 fo8Var = (fo8) jn8Var.n1.get(i);
                byte b4 = fo8Var.a;
                String str = fo8Var.d;
                String str2 = fo8Var.c;
                TextView textView3 = in8Var.b;
                n86 n86Var = in8Var.c;
                if (b4 == 0 || b4 == 14 || b4 == 28) {
                    textView3.setText("");
                    n86Var.setText("");
                    in8Var.h = true;
                } else if (jn8Var.y1) {
                    byte b5 = jn8Var.x1;
                    if (b5 == 4) {
                        textView3.setText(nd6.M0(2131754346, null));
                        n86Var.setText(hm.S2(nd6.M0(2131754345, null)));
                    } else if (b5 == 3) {
                        textView3.setText(nd6.M0(2131746689, null));
                        n86Var.setText(hm.S2(nd6.M0(2131746687, null)));
                    } else if (b5 == 24) {
                        textView3.setText(nd6.M0(2131746669, null));
                        n86Var.setText(hm.S2(nd6.M0(2131746667, null)));
                    } else if (b5 == 10) {
                        textView3.setText(nd6.M0(2131746717, null));
                        n86Var.setText(hm.S2(nd6.M0(2131746715, null)));
                    } else if (b5 == 2) {
                        textView3.setText(nd6.M0(2131746709, null));
                        n86Var.setText(hm.S2(nd6.M0(2131746707, null)));
                    } else if (b5 == 9) {
                        textView3.setText(nd6.M0(2131746722, null));
                        n86Var.setText(hm.S2(nd6.M0(2131746720, null)));
                    } else if (b5 == 8) {
                        textView3.setText(nd6.M0(2131746659, null));
                        n86Var.setText(hm.S2(nd6.M0(2131746657, null)));
                    } else if (b5 == 13) {
                        textView3.setText(nd6.M0(2131746663, null));
                        n86Var.setText(hm.S2(nd6.M0(2131746662, null)));
                    } else if (b5 == 38) {
                        textView3.setText(nd6.M0(2131746706, null));
                        n86Var.setText(hm.S2(nd6.M0(2131746705, null)));
                    } else if (b5 == 22) {
                        textView3.setText(nd6.M0(2131746656, null));
                        n86Var.setText(hm.S2(nd6.M0(2131746655, null)));
                    } else if (b5 == 23) {
                        textView3.setText(nd6.M0(2131746682, null));
                        n86Var.setText(hm.S2(nd6.M0(2131746681, null)));
                    } else if (b5 == 41) {
                        textView3.setText(nd6.M0(2131746675, null));
                        n86Var.setText(hm.S2(nd6.M0(2131746674, null)));
                    } else {
                        textView3.setText(str2);
                        n86Var.setText(hm.S2(str));
                    }
                    in8Var.h = false;
                } else {
                    textView3.setText(str2);
                    n86Var.setText(hm.S2(str));
                    in8Var.h = false;
                }
                n86Var.setMaxWidth(ei5.a(n86Var.getText(), n86Var.getPaint()));
                in8Var.requestLayout();
                boolean z = fo8Var.a == 40;
                if (z && in8Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(in8Var.getContext());
                    in8Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = in8Var.getContext();
                    int i4 = jn8.I1;
                    bc bcVar = new bc(jn8Var.J0, context, true);
                    bcVar.a(R.drawable.menu_feature_unique, nd6.M0(2131749313, null), nd6.M0(2131749314, null));
                    in8Var.d.addView(r2[0], dve.o(-1, -2));
                    bc bcVar2 = new bc(jn8Var.J0, in8Var.getContext(), true);
                    bcVar2.a(R.drawable.menu_feature_tradable, nd6.M0(2131749311, null), nd6.M0(2131749312, null));
                    in8Var.d.addView(r2[1], dve.o(-1, -2));
                    bc bcVar3 = new bc(jn8Var.J0, in8Var.getContext(), true);
                    bc[] bcVarArr = {bcVar, bcVar2, bcVar3};
                    bcVar3.a(R.drawable.menu_wear, nd6.M0(2131749309, null), nd6.M0(2131749310, null));
                    in8Var.d.addView(bcVarArr[2], dve.o(-1, -2));
                    in8Var.addView(in8Var.d, dve.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = in8Var.d;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(z ? 0 : 8);
                }
                ((ViewGroup.MarginLayoutParams) n86Var.getLayoutParams()).topMargin = hm.L(z ? 6.0f : 10.0f);
                return in8Var;
            case 3:
                mq8 mq8Var = (mq8) obj;
                boolean z2 = mq8Var.E;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(mq8Var.getContext());
                    frameLayout.setBackground(new lj7(-14602694, -13935795, -14395293, -14203560, true, false));
                    ImageView imageView2 = new ImageView(mq8Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(R.drawable.screencast_big);
                    frameLayout.addView(imageView2, dve.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(mq8Var.getContext());
                    textView4.setText(nd6.M0(2131742843, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(hm.L(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(hm.o());
                    frameLayout.addView(textView4, dve.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(mq8Var.getContext());
                    imageView3.setTag(Integer.valueOf(i));
                    try {
                        File h2 = a.h();
                        StringBuilder sb = new StringBuilder("cthumb");
                        if (i == 0 || (i == 1 && z2)) {
                            i2 = 1;
                        }
                        sb.append(i2);
                        sb.append(".jpg");
                        bitmap = BitmapFactory.decodeFile(new File(h2, sb.toString()).getAbsolutePath());
                    } catch (Throwable unused) {
                    }
                    if (bitmap != null) {
                        imageView3.setImageBitmap(bitmap);
                    } else {
                        imageView3.setImageResource(R.drawable.icplaceholder);
                    }
                    imageView3.setScaleType(ImageView.ScaleType.FIT_XY);
                    imageView = imageView3;
                }
                if (imageView.getParent() != null) {
                    ((ViewGroup) imageView.getParent()).removeView(imageView);
                }
                hlcVar.addView(imageView, 0);
                return imageView;
            default:
                stb stbVar = (stb) obj;
                View view = i == 0 ? stbVar.v0 : stbVar.o0;
                hlcVar.addView(view);
                return view;
        }
    }

    @Override // bx7
    public final boolean f(View view, Object obj) {
        switch (this.c) {
            case 0:
                return view.equals(obj);
            case 1:
                return view.equals(obj);
            case 2:
                return view == obj;
            case 3:
                return view.equals(obj);
            default:
                return obj == view;
        }
    }

    @Override // bx7
    public final void h(int i) {
        switch (this.c) {
            case 1:
                tt5 tt5Var = (tt5) this.d;
                tt5Var.e.setCurrentPage(i);
                tt5Var.I = i;
                break;
        }
    }

    private final void j(int i) {
    }

    private final void k(int i) {
    }
}
