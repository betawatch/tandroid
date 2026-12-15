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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qh5 extends g38 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qh5(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // g38
    public final void a(nsc nscVar, Object obj) {
        switch (this.c) {
            case 0:
                nscVar.removeView((View) obj);
                break;
            case 1:
                nscVar.removeView((View) obj);
                break;
            case 2:
                nscVar.removeView((View) obj);
                break;
            case 3:
                nscVar.removeView((View) obj);
                break;
            default:
                nscVar.removeView((View) obj);
                break;
        }
    }

    @Override // g38
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((re5) obj).k1.length;
            case 1:
                return ((iy5) obj).G.length;
            case 2:
                return ((rt8) obj).j1.size();
            case 3:
                return ((uw8) obj).f.length;
            default:
                return ((w0c) obj).b != 0 ? 1 : 2;
        }
    }

    @Override // g38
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
    /* JADX WARN: Type inference failed for: r23v0, types: [android.view.View, android.view.ViewGroup, nsc] */
    @Override // g38
    public final Object e(nsc nscVar, int i) {
        ImageView imageView;
        byte b = this.c;
        byte b2 = 10;
        int i2 = 2;
        Bitmap bitmap = null;
        byte b3 = 1;
        Object obj = this.d;
        switch (b) {
            case 0:
                cl4 cl4Var = new cl4(this, ((re5) obj).getContext(), i, b3);
                cl4Var.setOnClickListener(new w0(this, i, b2));
                cl4Var.setFocusable(true);
                cl4Var.setTag(Integer.valueOf(i));
                cl4Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                cl4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                cl4Var.setLayoutParams(new ViewGroup.LayoutParams(bm.M(200.0f), -1));
                if (i == 0) {
                    cl4Var.setContentDescription(hi6.M0(2131742806, null));
                } else if (i == 1) {
                    cl4Var.setContentDescription(hi6.M0(2131742804, null));
                } else {
                    cl4Var.setContentDescription(hi6.M0(2131742805, null));
                }
                hqb h = iqb.h(bm.y2(null, i == 0 ? R.raw.record_audio : i == 1 ? R.raw.record_video_p : R.raw.record_video_l));
                h.s = false;
                cl4Var.setImageDrawable(h);
                if (cl4Var.getParent() != null) {
                    ((ViewGroup) cl4Var.getParent()).removeView(cl4Var);
                }
                nscVar.addView(cl4Var, 0);
                return cl4Var;
            case 1:
                TextView textView = new TextView(nscVar.getContext());
                iy5 iy5Var = (iy5) obj;
                textView.setTag(iy5Var.a);
                TextView textView2 = new TextView(nscVar.getContext());
                textView2.setTag(iy5Var.b);
                m7a m7aVar = new m7a(nscVar.getContext(), textView, textView2);
                int i3 = cyb.A6;
                zu2.s(textView, i3, null, 1, 26.0f);
                textView.setGravity(17);
                m7aVar.addView(textView, h3f.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                ezb.X(textView2, i3, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(bm.O(2.33f), 1.0f);
                textView2.setGravity(17);
                m7aVar.addView(textView2, h3f.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                nscVar.addView(m7aVar, 0);
                textView.setText(iy5Var.G[i]);
                textView2.setText(bm.V2(iy5Var.H[i]));
                return m7aVar;
            case 2:
                rt8 rt8Var = (rt8) obj;
                qt8 qt8Var = new qt8(rt8Var, rt8Var.getContext(), i);
                nscVar.addView(qt8Var);
                qt8Var.a = i;
                nu8 nu8Var = (nu8) rt8Var.j1.get(i);
                byte b4 = nu8Var.a;
                String str = nu8Var.d;
                String str2 = nu8Var.c;
                TextView textView3 = qt8Var.b;
                fd6 fd6Var = qt8Var.c;
                if (b4 == 0 || b4 == 14 || b4 == 28) {
                    textView3.setText("");
                    fd6Var.setText("");
                    qt8Var.h = true;
                } else if (rt8Var.u1) {
                    byte b5 = rt8Var.t1;
                    if (b5 == 4) {
                        textView3.setText(hi6.M0(2131754346, null));
                        fd6Var.setText(bm.V2(hi6.M0(2131754345, null)));
                    } else if (b5 == 3) {
                        textView3.setText(hi6.M0(2131746636, null));
                        fd6Var.setText(bm.V2(hi6.M0(2131746634, null)));
                    } else if (b5 == 24) {
                        textView3.setText(hi6.M0(2131746616, null));
                        fd6Var.setText(bm.V2(hi6.M0(2131746614, null)));
                    } else if (b5 == 10) {
                        textView3.setText(hi6.M0(2131746664, null));
                        fd6Var.setText(bm.V2(hi6.M0(2131746662, null)));
                    } else if (b5 == 2) {
                        textView3.setText(hi6.M0(2131746656, null));
                        fd6Var.setText(bm.V2(hi6.M0(2131746654, null)));
                    } else if (b5 == 9) {
                        textView3.setText(hi6.M0(2131746669, null));
                        fd6Var.setText(bm.V2(hi6.M0(2131746667, null)));
                    } else if (b5 == 8) {
                        textView3.setText(hi6.M0(2131746606, null));
                        fd6Var.setText(bm.V2(hi6.M0(2131746604, null)));
                    } else if (b5 == 13) {
                        textView3.setText(hi6.M0(2131746610, null));
                        fd6Var.setText(bm.V2(hi6.M0(2131746609, null)));
                    } else if (b5 == 38) {
                        textView3.setText(hi6.M0(2131746653, null));
                        fd6Var.setText(bm.V2(hi6.M0(2131746652, null)));
                    } else if (b5 == 22) {
                        textView3.setText(hi6.M0(2131746603, null));
                        fd6Var.setText(bm.V2(hi6.M0(2131746602, null)));
                    } else if (b5 == 23) {
                        textView3.setText(hi6.M0(2131746629, null));
                        fd6Var.setText(bm.V2(hi6.M0(2131746628, null)));
                    } else if (b5 == 41) {
                        textView3.setText(hi6.M0(2131746622, null));
                        fd6Var.setText(bm.V2(hi6.M0(2131746621, null)));
                    } else {
                        textView3.setText(str2);
                        fd6Var.setText(bm.V2(str));
                    }
                    qt8Var.h = false;
                } else {
                    textView3.setText(str2);
                    fd6Var.setText(bm.V2(str));
                    qt8Var.h = false;
                }
                fd6Var.setMaxWidth(um5.a(fd6Var.getText(), fd6Var.getPaint()));
                qt8Var.requestLayout();
                boolean z = nu8Var.a == 40;
                if (z && qt8Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(qt8Var.getContext());
                    qt8Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = qt8Var.getContext();
                    int i4 = rt8.E1;
                    ec ecVar = new ec(rt8Var.H0, context, true);
                    ecVar.a(R.drawable.menu_feature_unique, hi6.M0(2131749312, null), hi6.M0(2131749313, null));
                    qt8Var.d.addView(r2[0], h3f.o(-1, -2));
                    ec ecVar2 = new ec(rt8Var.H0, qt8Var.getContext(), true);
                    ecVar2.a(R.drawable.menu_feature_tradable, hi6.M0(2131749310, null), hi6.M0(2131749311, null));
                    qt8Var.d.addView(r2[1], h3f.o(-1, -2));
                    ec ecVar3 = new ec(rt8Var.H0, qt8Var.getContext(), true);
                    ec[] ecVarArr = {ecVar, ecVar2, ecVar3};
                    ecVar3.a(R.drawable.menu_wear, hi6.M0(2131749308, null), hi6.M0(2131749309, null));
                    qt8Var.d.addView(ecVarArr[2], h3f.o(-1, -2));
                    qt8Var.addView(qt8Var.d, h3f.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = qt8Var.d;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(z ? 0 : 8);
                }
                ((ViewGroup.MarginLayoutParams) fd6Var.getLayoutParams()).topMargin = bm.M(z ? 6.0f : 10.0f);
                return qt8Var;
            case 3:
                uw8 uw8Var = (uw8) obj;
                boolean z2 = uw8Var.E;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(uw8Var.getContext());
                    frameLayout.setBackground(new xn7(false, -14602694, -13935795, -14395293, -14203560));
                    ImageView imageView2 = new ImageView(uw8Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(R.drawable.screencast_big);
                    frameLayout.addView(imageView2, h3f.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(uw8Var.getContext());
                    textView4.setText(hi6.M0(2131742777, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(bm.M(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(bm.o());
                    frameLayout.addView(textView4, h3f.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(uw8Var.getContext());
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
                nscVar.addView(imageView, 0);
                return imageView;
            default:
                w0c w0cVar = (w0c) obj;
                View view = i == 0 ? w0cVar.v0 : w0cVar.o0;
                nscVar.addView(view);
                return view;
        }
    }

    @Override // g38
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

    @Override // g38
    public final void h(int i) {
        switch (this.c) {
            case 1:
                iy5 iy5Var = (iy5) this.d;
                iy5Var.e.setCurrentPage(i);
                iy5Var.I = i;
                break;
        }
    }

    private final void j(int i) {
    }

    private final void k(int i) {
    }
}
