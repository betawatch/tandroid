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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class af5 extends sz7 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ af5(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // sz7
    public final void a(foc focVar, Object obj) {
        switch (this.c) {
            case 0:
                focVar.removeView((View) obj);
                break;
            case 1:
                focVar.removeView((View) obj);
                break;
            case 2:
                focVar.removeView((View) obj);
                break;
            case 3:
                focVar.removeView((View) obj);
                break;
            default:
                focVar.removeView((View) obj);
                break;
        }
    }

    @Override // sz7
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((zb5) obj).k1.length;
            case 1:
                return ((sv5) obj).G.length;
            case 2:
                return ((cq8) obj).j1.size();
            case 3:
                return ((gt8) obj).f.length;
            default:
                return ((mwb) obj).b != 0 ? 1 : 2;
        }
    }

    @Override // sz7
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
    /* JADX WARN: Type inference failed for: r23v0, types: [android.view.View, android.view.ViewGroup, foc] */
    @Override // sz7
    public final Object e(foc focVar, int i) {
        ImageView imageView;
        byte b = this.c;
        byte b2 = 9;
        int i2 = 2;
        Bitmap bitmap = null;
        byte b3 = 1;
        Object obj = this.d;
        switch (b) {
            case 0:
                xj4 xj4Var = new xj4(this, ((zb5) obj).getContext(), i, b3);
                xj4Var.setOnClickListener(new w0(this, i, b2));
                xj4Var.setFocusable(true);
                xj4Var.setTag(Integer.valueOf(i));
                xj4Var.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
                xj4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                xj4Var.setLayoutParams(new ViewGroup.LayoutParams(ol.M(200.0f), -1));
                if (i == 0) {
                    xj4Var.setContentDescription(of6.M0(2131742890, null));
                } else if (i == 1) {
                    xj4Var.setContentDescription(of6.M0(2131742888, null));
                } else {
                    xj4Var.setContentDescription(of6.M0(2131742889, null));
                }
                bmb h = cmb.h(ol.w2(null, i == 0 ? R.raw.record_audio : i == 1 ? R.raw.record_video_p : R.raw.record_video_l));
                h.s = false;
                xj4Var.setImageDrawable(h);
                if (xj4Var.getParent() != null) {
                    ((ViewGroup) xj4Var.getParent()).removeView(xj4Var);
                }
                focVar.addView(xj4Var, 0);
                return xj4Var;
            case 1:
                TextView textView = new TextView(focVar.getContext());
                sv5 sv5Var = (sv5) obj;
                textView.setTag(sv5Var.a);
                TextView textView2 = new TextView(focVar.getContext());
                textView2.setTag(sv5Var.b);
                eu euVar = new eu(focVar.getContext(), textView, textView2);
                int i3 = wtb.G6;
                ig4.w(textView, i3, null, 1, 26.0f);
                textView.setGravity(17);
                euVar.addView(textView, sye.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                uub.X(textView2, i3, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(ol.O(2.33f), 1.0f);
                textView2.setGravity(17);
                euVar.addView(textView2, sye.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                focVar.addView(euVar, 0);
                textView.setText(sv5Var.G[i]);
                textView2.setText(ol.T2(sv5Var.H[i]));
                return euVar;
            case 2:
                cq8 cq8Var = (cq8) obj;
                bq8 bq8Var = new bq8(cq8Var, cq8Var.getContext(), i);
                focVar.addView(bq8Var);
                bq8Var.a = i;
                yq8 yq8Var = (yq8) cq8Var.j1.get(i);
                byte b4 = yq8Var.a;
                String str = yq8Var.d;
                String str2 = yq8Var.c;
                TextView textView3 = bq8Var.b;
                ma6 ma6Var = bq8Var.c;
                if (b4 == 0 || b4 == 14 || b4 == 28) {
                    textView3.setText("");
                    ma6Var.setText("");
                    bq8Var.h = true;
                } else if (cq8Var.u1) {
                    byte b5 = cq8Var.t1;
                    if (b5 == 4) {
                        textView3.setText(of6.M0(2131754346, null));
                        ma6Var.setText(ol.T2(of6.M0(2131754345, null)));
                    } else if (b5 == 3) {
                        textView3.setText(of6.M0(2131746708, null));
                        ma6Var.setText(ol.T2(of6.M0(2131746706, null)));
                    } else if (b5 == 24) {
                        textView3.setText(of6.M0(2131746688, null));
                        ma6Var.setText(ol.T2(of6.M0(2131746686, null)));
                    } else if (b5 == 10) {
                        textView3.setText(of6.M0(2131746736, null));
                        ma6Var.setText(ol.T2(of6.M0(2131746734, null)));
                    } else if (b5 == 2) {
                        textView3.setText(of6.M0(2131746728, null));
                        ma6Var.setText(ol.T2(of6.M0(2131746726, null)));
                    } else if (b5 == 9) {
                        textView3.setText(of6.M0(2131746741, null));
                        ma6Var.setText(ol.T2(of6.M0(2131746739, null)));
                    } else if (b5 == 8) {
                        textView3.setText(of6.M0(2131746678, null));
                        ma6Var.setText(ol.T2(of6.M0(2131746676, null)));
                    } else if (b5 == 13) {
                        textView3.setText(of6.M0(2131746682, null));
                        ma6Var.setText(ol.T2(of6.M0(2131746681, null)));
                    } else if (b5 == 38) {
                        textView3.setText(of6.M0(2131746725, null));
                        ma6Var.setText(ol.T2(of6.M0(2131746724, null)));
                    } else if (b5 == 22) {
                        textView3.setText(of6.M0(2131746675, null));
                        ma6Var.setText(ol.T2(of6.M0(2131746674, null)));
                    } else if (b5 == 23) {
                        textView3.setText(of6.M0(2131746701, null));
                        ma6Var.setText(ol.T2(of6.M0(2131746700, null)));
                    } else if (b5 == 41) {
                        textView3.setText(of6.M0(2131746694, null));
                        ma6Var.setText(ol.T2(of6.M0(2131746693, null)));
                    } else {
                        textView3.setText(str2);
                        ma6Var.setText(ol.T2(str));
                    }
                    bq8Var.h = false;
                } else {
                    textView3.setText(str2);
                    ma6Var.setText(ol.T2(str));
                    bq8Var.h = false;
                }
                ma6Var.setMaxWidth(ek5.a(ma6Var.getText(), ma6Var.getPaint()));
                bq8Var.requestLayout();
                boolean z = yq8Var.a == 40;
                if (z && bq8Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(bq8Var.getContext());
                    bq8Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = bq8Var.getContext();
                    int i4 = cq8.E1;
                    bc bcVar = new bc(cq8Var.H0, context, true);
                    bcVar.a(R.drawable.menu_feature_unique, of6.M0(2131749337, null), of6.M0(2131749338, null));
                    bq8Var.d.addView(r2[0], sye.o(-1, -2));
                    bc bcVar2 = new bc(cq8Var.H0, bq8Var.getContext(), true);
                    bcVar2.a(R.drawable.menu_feature_tradable, of6.M0(2131749335, null), of6.M0(2131749336, null));
                    bq8Var.d.addView(r2[1], sye.o(-1, -2));
                    bc bcVar3 = new bc(cq8Var.H0, bq8Var.getContext(), true);
                    bc[] bcVarArr = {bcVar, bcVar2, bcVar3};
                    bcVar3.a(R.drawable.menu_wear, of6.M0(2131749333, null), of6.M0(2131749334, null));
                    bq8Var.d.addView(bcVarArr[2], sye.o(-1, -2));
                    bq8Var.addView(bq8Var.d, sye.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = bq8Var.d;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(z ? 0 : 8);
                }
                ((ViewGroup.MarginLayoutParams) ma6Var.getLayoutParams()).topMargin = ol.M(z ? 6.0f : 10.0f);
                return bq8Var;
            case 3:
                gt8 gt8Var = (gt8) obj;
                boolean z2 = gt8Var.E;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(gt8Var.getContext());
                    frameLayout.setBackground(new ml7(false, -14602694, -13935795, -14395293, -14203560));
                    ImageView imageView2 = new ImageView(gt8Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(R.drawable.screencast_big);
                    frameLayout.addView(imageView2, sye.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(gt8Var.getContext());
                    textView4.setText(of6.M0(2131742861, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(ol.M(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(ol.o());
                    frameLayout.addView(textView4, sye.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(gt8Var.getContext());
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
                focVar.addView(imageView, 0);
                return imageView;
            default:
                mwb mwbVar = (mwb) obj;
                View view = i == 0 ? mwbVar.v0 : mwbVar.o0;
                focVar.addView(view);
                return view;
        }
    }

    @Override // sz7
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

    @Override // sz7
    public final void h(int i) {
        switch (this.c) {
            case 1:
                sv5 sv5Var = (sv5) this.d;
                sv5Var.e.setCurrentPage(i);
                sv5Var.I = i;
                break;
        }
    }

    private final void j(int i) {
    }

    private final void k(int i) {
    }
}
