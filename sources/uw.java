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
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uw extends iy7 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ uw(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // iy7
    public final void a(drf drfVar, Object obj) {
        switch (this.c) {
            case 0:
                drfVar.removeView(((tw) obj).b);
                break;
            case 1:
                drfVar.removeView((View) obj);
                break;
            case 2:
                drfVar.removeView((View) obj);
                break;
            case 3:
                drfVar.removeView((View) obj);
                break;
            case 4:
                drfVar.removeView((View) obj);
                break;
            default:
                drfVar.removeView((View) obj);
                break;
        }
    }

    @Override // iy7
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                gkc gkcVar = ((vw) obj).e;
                if (gkcVar == null) {
                    return 0;
                }
                return gkcVar.items.size();
            case 1:
                return ((ya5) obj).n1.length;
            case 2:
                return ((qt5) obj).J.length;
            case 3:
                return ((gn8) obj).m1.size();
            case 4:
                return ((zp8) obj).f.length;
            default:
                return ((oxe) obj).b != 0 ? 1 : 2;
        }
    }

    @Override // iy7
    public final int c(Object obj) {
        switch (this.c) {
            case 0:
                return !((vw) this.d).e.items.contains(((tw) obj).a) ? -2 : -1;
            case 5:
                return -1;
            default:
                return super.c(obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r23v0, types: [android.view.View, android.view.ViewGroup, drf] */
    /* JADX WARN: Type inference failed for: r4v6, types: [kw] */
    @Override // iy7
    public final Object e(drf drfVar, int i) {
        cx cxVar;
        ImageView imageView;
        byte b = this.c;
        byte b2 = 10;
        int i2 = 2;
        Bitmap bitmap = null;
        byte b3 = 1;
        Object obj = this.d;
        switch (b) {
            case 0:
                vw vwVar = (vw) obj;
                hy hyVar = vwVar.y;
                l lVar = vwVar.H;
                oic oicVar = vwVar.e.items.get(i);
                if (oicVar instanceof bkc) {
                    ?? kwVar = new kw(vwVar.getContext(), lVar, hyVar, 1);
                    kwVar.a((bkc) oicVar, hyVar.I.cached_page, false, true);
                    cxVar = kwVar;
                } else {
                    cx cxVar2 = new cx(vwVar.getContext(), lVar, hyVar, 1);
                    okc okcVar = (okc) oicVar;
                    cxVar2.b(okcVar, (dx) lVar.H.f(okcVar.video_id), false, true);
                    cxVar = cxVar2;
                }
                drfVar.addView(cxVar);
                tw twVar = new tw();
                twVar.b = cxVar;
                twVar.a = oicVar;
                return twVar;
            case 1:
                th4 th4Var = new th4(this, ((ya5) obj).getContext(), i, b3);
                th4Var.setOnClickListener(new v0(this, i, b2));
                th4Var.setFocusable(true);
                th4Var.setTag(Integer.valueOf(i));
                th4Var.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
                th4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                th4Var.setLayoutParams(new ViewGroup.LayoutParams(pm.M(200.0f), -1));
                if (i == 0) {
                    th4Var.setContentDescription(md6.M0(2131742598, null));
                } else if (i == 1) {
                    th4Var.setContentDescription(md6.M0(2131742596, null));
                } else {
                    th4Var.setContentDescription(md6.M0(2131742597, null));
                }
                aeb h = beb.h(pm.z2(null, i == 0 ? R.raw.record_audio : i == 1 ? R.raw.record_video_p : R.raw.record_video_l));
                h.r = false;
                th4Var.setImageDrawable(h);
                if (th4Var.getParent() != null) {
                    ((ViewGroup) th4Var.getParent()).removeView(th4Var);
                }
                drfVar.addView(th4Var, 0);
                return th4Var;
            case 2:
                TextView textView = new TextView(drfVar.getContext());
                qt5 qt5Var = (qt5) obj;
                textView.setTag(qt5Var.a);
                TextView textView2 = new TextView(drfVar.getContext());
                textView2.setTag(qt5Var.b);
                ey9 ey9Var = new ey9(drfVar.getContext(), textView, textView2);
                int i3 = eve.A6;
                vd4.x(textView, i3, null, 1, 26.0f);
                textView.setGravity(17);
                ey9Var.addView(textView, f2i.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                fwe.X(textView2, i3, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(pm.O(2.33f), 1.0f);
                textView2.setGravity(17);
                ey9Var.addView(textView2, f2i.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                drfVar.addView(ey9Var, 0);
                textView.setText(qt5Var.J[i]);
                textView2.setText(pm.X2(qt5Var.K[i]));
                return ey9Var;
            case 3:
                gn8 gn8Var = (gn8) obj;
                fn8 fn8Var = new fn8(gn8Var, gn8Var.getContext(), i);
                drfVar.addView(fn8Var);
                fn8Var.a = i;
                zn8 zn8Var = (zn8) gn8Var.m1.get(i);
                byte b4 = zn8Var.a;
                String str = zn8Var.d;
                String str2 = zn8Var.c;
                TextView textView3 = fn8Var.b;
                x76 x76Var = fn8Var.c;
                if (b4 == 0 || b4 == 14 || b4 == 28) {
                    textView3.setText("");
                    x76Var.setText("");
                    fn8Var.h = true;
                } else if (gn8Var.x1) {
                    byte b5 = gn8Var.w1;
                    if (b5 == 4) {
                        textView3.setText(md6.M0(2131754346, null));
                        x76Var.setText(pm.X2(md6.M0(2131754345, null)));
                    } else if (b5 == 3) {
                        textView3.setText(md6.M0(2131746525, null));
                        x76Var.setText(pm.X2(md6.M0(2131746523, null)));
                    } else if (b5 == 24) {
                        textView3.setText(md6.M0(2131746505, null));
                        x76Var.setText(pm.X2(md6.M0(2131746503, null)));
                    } else if (b5 == 10) {
                        textView3.setText(md6.M0(2131746553, null));
                        x76Var.setText(pm.X2(md6.M0(2131746551, null)));
                    } else if (b5 == 2) {
                        textView3.setText(md6.M0(2131746545, null));
                        x76Var.setText(pm.X2(md6.M0(2131746543, null)));
                    } else if (b5 == 9) {
                        textView3.setText(md6.M0(2131746558, null));
                        x76Var.setText(pm.X2(md6.M0(2131746556, null)));
                    } else if (b5 == 8) {
                        textView3.setText(md6.M0(2131746495, null));
                        x76Var.setText(pm.X2(md6.M0(2131746493, null)));
                    } else if (b5 == 13) {
                        textView3.setText(md6.M0(2131746499, null));
                        x76Var.setText(pm.X2(md6.M0(2131746498, null)));
                    } else if (b5 == 38) {
                        textView3.setText(md6.M0(2131746542, null));
                        x76Var.setText(pm.X2(md6.M0(2131746541, null)));
                    } else if (b5 == 22) {
                        textView3.setText(md6.M0(2131746492, null));
                        x76Var.setText(pm.X2(md6.M0(2131746491, null)));
                    } else if (b5 == 23) {
                        textView3.setText(md6.M0(2131746518, null));
                        x76Var.setText(pm.X2(md6.M0(2131746517, null)));
                    } else if (b5 == 41) {
                        textView3.setText(md6.M0(2131746511, null));
                        x76Var.setText(pm.X2(md6.M0(2131746510, null)));
                    } else {
                        textView3.setText(str2);
                        x76Var.setText(pm.X2(str));
                    }
                    fn8Var.h = false;
                } else {
                    textView3.setText(str2);
                    x76Var.setText(pm.X2(str));
                    fn8Var.h = false;
                }
                x76Var.setMaxWidth(yh5.a(x76Var.getText(), x76Var.getPaint()));
                fn8Var.requestLayout();
                boolean z = zn8Var.a == 40;
                if (z && fn8Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(fn8Var.getContext());
                    fn8Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = fn8Var.getContext();
                    int i4 = gn8.H1;
                    ec ecVar = new ec(gn8Var.K0, context, true);
                    ecVar.a(R.drawable.menu_feature_unique, md6.M0(2131749233, null), md6.M0(2131749234, null));
                    fn8Var.d.addView(r2[0], f2i.o(-1, -2));
                    ec ecVar2 = new ec(gn8Var.K0, fn8Var.getContext(), true);
                    ecVar2.a(R.drawable.menu_feature_tradable, md6.M0(2131749231, null), md6.M0(2131749232, null));
                    fn8Var.d.addView(r2[1], f2i.o(-1, -2));
                    ec ecVar3 = new ec(gn8Var.K0, fn8Var.getContext(), true);
                    ec[] ecVarArr = {ecVar, ecVar2, ecVar3};
                    ecVar3.a(R.drawable.menu_wear, md6.M0(2131749229, null), md6.M0(2131749230, null));
                    fn8Var.d.addView(ecVarArr[2], f2i.o(-1, -2));
                    fn8Var.addView(fn8Var.d, f2i.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = fn8Var.d;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(z ? 0 : 8);
                }
                ((ViewGroup.MarginLayoutParams) x76Var.getLayoutParams()).topMargin = pm.M(z ? 6.0f : 10.0f);
                return fn8Var;
            case 4:
                zp8 zp8Var = (zp8) obj;
                boolean z2 = zp8Var.H;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(zp8Var.getContext());
                    frameLayout.setBackground(new gi7(false, -14602694, -13935795, -14395293, -14203560));
                    ImageView imageView2 = new ImageView(zp8Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(R.drawable.screencast_big);
                    frameLayout.addView(imageView2, f2i.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(zp8Var.getContext());
                    textView4.setText(md6.M0(2131742569, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(pm.M(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(pm.o());
                    frameLayout.addView(textView4, f2i.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(zp8Var.getContext());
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
                drfVar.addView(imageView, 0);
                return imageView;
            default:
                oxe oxeVar = (oxe) obj;
                View view = i == 0 ? oxeVar.y0 : oxeVar.r0;
                drfVar.addView(view);
                return view;
        }
    }

    @Override // iy7
    public final boolean f(View view, Object obj) {
        switch (this.c) {
            case 0:
                return ((tw) obj).b == view;
            case 1:
                return view.equals(obj);
            case 2:
                return view.equals(obj);
            case 3:
                return view == obj;
            case 4:
                return view.equals(obj);
            default:
                return obj == view;
        }
    }

    @Override // iy7
    public final void h(int i) {
        switch (this.c) {
            case 2:
                qt5 qt5Var = (qt5) this.d;
                qt5Var.e.setCurrentPage(i);
                qt5Var.L = i;
                break;
        }
    }

    private final void j(int i) {
    }

    private final void k(int i) {
    }
}
