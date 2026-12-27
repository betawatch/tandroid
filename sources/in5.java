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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class in5 extends ia8 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ in5(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // ia8
    public final void a(ane aneVar, Object obj) {
        switch (this.c) {
            case 0:
                aneVar.removeView((View) obj);
                break;
            case 1:
                aneVar.removeView((View) obj);
                break;
            case 2:
                aneVar.removeView((View) obj);
                break;
            case 3:
                aneVar.removeView((View) obj);
                break;
            default:
                aneVar.removeView((View) obj);
                break;
        }
    }

    @Override // ia8
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((kk5) obj).n1.length;
            case 1:
                return ((m46) obj).J.length;
            case 2:
                return ((w09) obj).m1.size();
            case 3:
                return ((z39) obj).f.length;
            default:
                return ((atd) obj).b != 0 ? 1 : 2;
        }
    }

    @Override // ia8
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
    /* JADX WARN: Type inference failed for: r23v0, types: [android.view.View, android.view.ViewGroup, ane] */
    @Override // ia8
    public final Object e(ane aneVar, int i) {
        ImageView imageView;
        byte b = this.c;
        byte b2 = 10;
        int i2 = 2;
        Bitmap bitmap = null;
        byte b3 = 1;
        Object obj = this.d;
        switch (b) {
            case 0:
                rp4 rp4Var = new rp4(this, ((kk5) obj).getContext(), i, b3);
                rp4Var.setOnClickListener(new v0(this, i, b2));
                rp4Var.setFocusable(true);
                rp4Var.setTag(Integer.valueOf(i));
                rp4Var.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
                rp4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                rp4Var.setLayoutParams(new ViewGroup.LayoutParams(an.M(200.0f), -1));
                if (i == 0) {
                    rp4Var.setContentDescription(oo6.M0(2131742697, null));
                } else if (i == 1) {
                    rp4Var.setContentDescription(oo6.M0(2131742695, null));
                } else {
                    rp4Var.setContentDescription(oo6.M0(2131742696, null));
                }
                czb h = dzb.h(an.z2(null, i == 0 ? R.raw.record_audio : i == 1 ? R.raw.record_video_p : R.raw.record_video_l));
                h.r = false;
                rp4Var.setImageDrawable(h);
                if (rp4Var.getParent() != null) {
                    ((ViewGroup) rp4Var.getParent()).removeView(rp4Var);
                }
                aneVar.addView(rp4Var, 0);
                return rp4Var;
            case 1:
                TextView textView = new TextView(aneVar.getContext());
                m46 m46Var = (m46) obj;
                textView.setTag(m46Var.a);
                TextView textView2 = new TextView(aneVar.getContext());
                textView2.setTag(m46Var.b);
                qfa qfaVar = new qfa(aneVar.getContext(), textView, textView2);
                int i3 = fqd.A6;
                jl4.w(textView, i3, null, 1, 26.0f);
                textView.setGravity(17);
                qfaVar.addView(textView, hyg.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                hrd.X(textView2, i3, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(an.O(2.33f), 1.0f);
                textView2.setGravity(17);
                qfaVar.addView(textView2, hyg.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                aneVar.addView(qfaVar, 0);
                textView.setText(m46Var.J[i]);
                textView2.setText(an.X2(m46Var.K[i]));
                return qfaVar;
            case 2:
                w09 w09Var = (w09) obj;
                v09 v09Var = new v09(w09Var, w09Var.getContext(), i);
                aneVar.addView(v09Var);
                v09Var.a = i;
                s19 s19Var = (s19) w09Var.m1.get(i);
                byte b4 = s19Var.a;
                String str = s19Var.d;
                String str2 = s19Var.c;
                TextView textView3 = v09Var.b;
                nj6 nj6Var = v09Var.c;
                if (b4 == 0 || b4 == 14 || b4 == 28) {
                    textView3.setText("");
                    nj6Var.setText("");
                    v09Var.h = true;
                } else if (w09Var.x1) {
                    byte b5 = w09Var.w1;
                    if (b5 == 4) {
                        textView3.setText(oo6.M0(2131754346, null));
                        nj6Var.setText(an.X2(oo6.M0(2131754345, null)));
                    } else if (b5 == 3) {
                        textView3.setText(oo6.M0(2131746558, null));
                        nj6Var.setText(an.X2(oo6.M0(2131746556, null)));
                    } else if (b5 == 24) {
                        textView3.setText(oo6.M0(2131746538, null));
                        nj6Var.setText(an.X2(oo6.M0(2131746536, null)));
                    } else if (b5 == 10) {
                        textView3.setText(oo6.M0(2131746586, null));
                        nj6Var.setText(an.X2(oo6.M0(2131746584, null)));
                    } else if (b5 == 2) {
                        textView3.setText(oo6.M0(2131746578, null));
                        nj6Var.setText(an.X2(oo6.M0(2131746576, null)));
                    } else if (b5 == 9) {
                        textView3.setText(oo6.M0(2131746591, null));
                        nj6Var.setText(an.X2(oo6.M0(2131746589, null)));
                    } else if (b5 == 8) {
                        textView3.setText(oo6.M0(2131746528, null));
                        nj6Var.setText(an.X2(oo6.M0(2131746526, null)));
                    } else if (b5 == 13) {
                        textView3.setText(oo6.M0(2131746532, null));
                        nj6Var.setText(an.X2(oo6.M0(2131746531, null)));
                    } else if (b5 == 38) {
                        textView3.setText(oo6.M0(2131746575, null));
                        nj6Var.setText(an.X2(oo6.M0(2131746574, null)));
                    } else if (b5 == 22) {
                        textView3.setText(oo6.M0(2131746525, null));
                        nj6Var.setText(an.X2(oo6.M0(2131746524, null)));
                    } else if (b5 == 23) {
                        textView3.setText(oo6.M0(2131746551, null));
                        nj6Var.setText(an.X2(oo6.M0(2131746550, null)));
                    } else if (b5 == 41) {
                        textView3.setText(oo6.M0(2131746544, null));
                        nj6Var.setText(an.X2(oo6.M0(2131746543, null)));
                    } else {
                        textView3.setText(str2);
                        nj6Var.setText(an.X2(str));
                    }
                    v09Var.h = false;
                } else {
                    textView3.setText(str2);
                    nj6Var.setText(an.X2(str));
                    v09Var.h = false;
                }
                nj6Var.setMaxWidth(ls5.a(nj6Var.getText(), nj6Var.getPaint()));
                v09Var.requestLayout();
                boolean z = s19Var.a == 40;
                if (z && v09Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(v09Var.getContext());
                    v09Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = v09Var.getContext();
                    int i4 = w09.H1;
                    ec ecVar = new ec(w09Var.K0, context, true);
                    ecVar.a(R.drawable.menu_feature_unique, oo6.M0(2131749233, null), oo6.M0(2131749234, null));
                    v09Var.d.addView(r2[0], hyg.o(-1, -2));
                    ec ecVar2 = new ec(w09Var.K0, v09Var.getContext(), true);
                    ecVar2.a(R.drawable.menu_feature_tradable, oo6.M0(2131749231, null), oo6.M0(2131749232, null));
                    v09Var.d.addView(r2[1], hyg.o(-1, -2));
                    ec ecVar3 = new ec(w09Var.K0, v09Var.getContext(), true);
                    ec[] ecVarArr = {ecVar, ecVar2, ecVar3};
                    ecVar3.a(R.drawable.menu_wear, oo6.M0(2131749229, null), oo6.M0(2131749230, null));
                    v09Var.d.addView(ecVarArr[2], hyg.o(-1, -2));
                    v09Var.addView(v09Var.d, hyg.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = v09Var.d;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(z ? 0 : 8);
                }
                ((ViewGroup.MarginLayoutParams) nj6Var.getLayoutParams()).topMargin = an.M(z ? 6.0f : 10.0f);
                return v09Var;
            case 3:
                z39 z39Var = (z39) obj;
                boolean z2 = z39Var.H;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(z39Var.getContext());
                    frameLayout.setBackground(new lu7(false, -14602694, -13935795, -14395293, -14203560));
                    ImageView imageView2 = new ImageView(z39Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(R.drawable.screencast_big);
                    frameLayout.addView(imageView2, hyg.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(z39Var.getContext());
                    textView4.setText(oo6.M0(2131742668, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(an.M(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(an.o());
                    frameLayout.addView(textView4, hyg.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(z39Var.getContext());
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
                aneVar.addView(imageView, 0);
                return imageView;
            default:
                atd atdVar = (atd) obj;
                View view = i == 0 ? atdVar.y0 : atdVar.r0;
                aneVar.addView(view);
                return view;
        }
    }

    @Override // ia8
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

    @Override // ia8
    public final void h(int i) {
        switch (this.c) {
            case 1:
                m46 m46Var = (m46) this.d;
                m46Var.e.setCurrentPage(i);
                m46Var.L = i;
                break;
        }
    }

    private final void j(int i) {
    }

    private final void k(int i) {
    }
}
