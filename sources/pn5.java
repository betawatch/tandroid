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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pn5 extends na8 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pn5(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // na8
    public final void a(y3d y3dVar, Object obj) {
        switch (this.c) {
            case 0:
                y3dVar.removeView((View) obj);
                break;
            case 1:
                y3dVar.removeView((View) obj);
                break;
            case 2:
                y3dVar.removeView((View) obj);
                break;
            case 3:
                y3dVar.removeView((View) obj);
                break;
            default:
                y3dVar.removeView((View) obj);
                break;
        }
    }

    @Override // na8
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((rk5) obj).n1.length;
            case 1:
                return ((t46) obj).J.length;
            case 2:
                return ((a19) obj).m1.size();
            case 3:
                return ((e49) obj).f.length;
            default:
                return ((y9c) obj).b != 0 ? 1 : 2;
        }
    }

    @Override // na8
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
    /* JADX WARN: Type inference failed for: r23v0, types: [android.view.View, android.view.ViewGroup, y3d] */
    @Override // na8
    public final Object e(y3d y3dVar, int i) {
        ImageView imageView;
        byte b = this.c;
        byte b2 = 10;
        int i2 = 2;
        Bitmap bitmap = null;
        byte b3 = 1;
        Object obj = this.d;
        switch (b) {
            case 0:
                zp4 zp4Var = new zp4(this, ((rk5) obj).getContext(), i, b3);
                zp4Var.setOnClickListener(new v0(this, i, b2));
                zp4Var.setFocusable(true);
                zp4Var.setTag(Integer.valueOf(i));
                zp4Var.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
                zp4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                zp4Var.setLayoutParams(new ViewGroup.LayoutParams(cn.M(200.0f), -1));
                if (i == 0) {
                    zp4Var.setContentDescription(uo6.M0(2131742697, null));
                } else if (i == 1) {
                    zp4Var.setContentDescription(uo6.M0(2131742695, null));
                } else {
                    zp4Var.setContentDescription(uo6.M0(2131742696, null));
                }
                jzb h = kzb.h(cn.z2(null, i == 0 ? R.raw.record_audio : i == 1 ? R.raw.record_video_p : R.raw.record_video_l));
                h.r = false;
                zp4Var.setImageDrawable(h);
                if (zp4Var.getParent() != null) {
                    ((ViewGroup) zp4Var.getParent()).removeView(zp4Var);
                }
                y3dVar.addView(zp4Var, 0);
                return zp4Var;
            case 1:
                TextView textView = new TextView(y3dVar.getContext());
                t46 t46Var = (t46) obj;
                textView.setTag(t46Var.a);
                TextView textView2 = new TextView(y3dVar.getContext());
                textView2.setTag(t46Var.b);
                xfa xfaVar = new xfa(y3dVar.getContext(), textView, textView2);
                int i3 = d7c.A6;
                pl4.w(textView, i3, null, 1, 26.0f);
                textView.setGravity(17);
                xfaVar.addView(textView, eff.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                f8c.X(textView2, i3, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(cn.O(2.33f), 1.0f);
                textView2.setGravity(17);
                xfaVar.addView(textView2, eff.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                y3dVar.addView(xfaVar, 0);
                textView.setText(t46Var.J[i]);
                textView2.setText(cn.W2(t46Var.K[i]));
                return xfaVar;
            case 2:
                a19 a19Var = (a19) obj;
                z09 z09Var = new z09(a19Var, a19Var.getContext(), i);
                y3dVar.addView(z09Var);
                z09Var.a = i;
                w19 w19Var = (w19) a19Var.m1.get(i);
                byte b4 = w19Var.a;
                String str = w19Var.d;
                String str2 = w19Var.c;
                TextView textView3 = z09Var.b;
                tj6 tj6Var = z09Var.c;
                if (b4 == 0 || b4 == 14 || b4 == 28) {
                    textView3.setText("");
                    tj6Var.setText("");
                    z09Var.h = true;
                } else if (a19Var.x1) {
                    byte b5 = a19Var.w1;
                    if (b5 == 4) {
                        textView3.setText(uo6.M0(2131754346, null));
                        tj6Var.setText(cn.W2(uo6.M0(2131754345, null)));
                    } else if (b5 == 3) {
                        textView3.setText(uo6.M0(2131746558, null));
                        tj6Var.setText(cn.W2(uo6.M0(2131746556, null)));
                    } else if (b5 == 24) {
                        textView3.setText(uo6.M0(2131746538, null));
                        tj6Var.setText(cn.W2(uo6.M0(2131746536, null)));
                    } else if (b5 == 10) {
                        textView3.setText(uo6.M0(2131746586, null));
                        tj6Var.setText(cn.W2(uo6.M0(2131746584, null)));
                    } else if (b5 == 2) {
                        textView3.setText(uo6.M0(2131746578, null));
                        tj6Var.setText(cn.W2(uo6.M0(2131746576, null)));
                    } else if (b5 == 9) {
                        textView3.setText(uo6.M0(2131746591, null));
                        tj6Var.setText(cn.W2(uo6.M0(2131746589, null)));
                    } else if (b5 == 8) {
                        textView3.setText(uo6.M0(2131746528, null));
                        tj6Var.setText(cn.W2(uo6.M0(2131746526, null)));
                    } else if (b5 == 13) {
                        textView3.setText(uo6.M0(2131746532, null));
                        tj6Var.setText(cn.W2(uo6.M0(2131746531, null)));
                    } else if (b5 == 38) {
                        textView3.setText(uo6.M0(2131746575, null));
                        tj6Var.setText(cn.W2(uo6.M0(2131746574, null)));
                    } else if (b5 == 22) {
                        textView3.setText(uo6.M0(2131746525, null));
                        tj6Var.setText(cn.W2(uo6.M0(2131746524, null)));
                    } else if (b5 == 23) {
                        textView3.setText(uo6.M0(2131746551, null));
                        tj6Var.setText(cn.W2(uo6.M0(2131746550, null)));
                    } else if (b5 == 41) {
                        textView3.setText(uo6.M0(2131746544, null));
                        tj6Var.setText(cn.W2(uo6.M0(2131746543, null)));
                    } else {
                        textView3.setText(str2);
                        tj6Var.setText(cn.W2(str));
                    }
                    z09Var.h = false;
                } else {
                    textView3.setText(str2);
                    tj6Var.setText(cn.W2(str));
                    z09Var.h = false;
                }
                tj6Var.setMaxWidth(ss5.a(tj6Var.getText(), tj6Var.getPaint()));
                z09Var.requestLayout();
                boolean z = w19Var.a == 40;
                if (z && z09Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(z09Var.getContext());
                    z09Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = z09Var.getContext();
                    int i4 = a19.H1;
                    ec ecVar = new ec(a19Var.K0, context, true);
                    ecVar.a(R.drawable.menu_feature_unique, uo6.M0(2131749233, null), uo6.M0(2131749234, null));
                    z09Var.d.addView(r2[0], eff.o(-1, -2));
                    ec ecVar2 = new ec(a19Var.K0, z09Var.getContext(), true);
                    ecVar2.a(R.drawable.menu_feature_tradable, uo6.M0(2131749231, null), uo6.M0(2131749232, null));
                    z09Var.d.addView(r2[1], eff.o(-1, -2));
                    ec ecVar3 = new ec(a19Var.K0, z09Var.getContext(), true);
                    ec[] ecVarArr = {ecVar, ecVar2, ecVar3};
                    ecVar3.a(R.drawable.menu_wear, uo6.M0(2131749229, null), uo6.M0(2131749230, null));
                    z09Var.d.addView(ecVarArr[2], eff.o(-1, -2));
                    z09Var.addView(z09Var.d, eff.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = z09Var.d;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(z ? 0 : 8);
                }
                ((ViewGroup.MarginLayoutParams) tj6Var.getLayoutParams()).topMargin = cn.M(z ? 6.0f : 10.0f);
                return z09Var;
            case 3:
                e49 e49Var = (e49) obj;
                boolean z2 = e49Var.H;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(e49Var.getContext());
                    frameLayout.setBackground(new pu7(false, -14602694, -13935795, -14395293, -14203560));
                    ImageView imageView2 = new ImageView(e49Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(R.drawable.screencast_big);
                    frameLayout.addView(imageView2, eff.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(e49Var.getContext());
                    textView4.setText(uo6.M0(2131742668, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(cn.M(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(cn.o());
                    frameLayout.addView(textView4, eff.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(e49Var.getContext());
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
                y3dVar.addView(imageView, 0);
                return imageView;
            default:
                y9c y9cVar = (y9c) obj;
                View view = i == 0 ? y9cVar.y0 : y9cVar.r0;
                y3dVar.addView(view);
                return view;
        }
    }

    @Override // na8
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

    @Override // na8
    public final void h(int i) {
        switch (this.c) {
            case 1:
                t46 t46Var = (t46) this.d;
                t46Var.e.setCurrentPage(i);
                t46Var.L = i;
                break;
        }
    }

    private final void j(int i) {
    }

    private final void k(int i) {
    }
}
