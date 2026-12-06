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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pf5 extends h18 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pf5(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // h18
    public final void a(cqc cqcVar, Object obj) {
        switch (this.c) {
            case 0:
                cqcVar.removeView((View) obj);
                break;
            case 1:
                cqcVar.removeView((View) obj);
                break;
            case 2:
                cqcVar.removeView((View) obj);
                break;
            case 3:
                cqcVar.removeView((View) obj);
                break;
            default:
                cqcVar.removeView((View) obj);
                break;
        }
    }

    @Override // h18
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((pc5) obj).k1.length;
            case 1:
                return ((hw5) obj).G.length;
            case 2:
                return ((tr8) obj).j1.size();
            case 3:
                return ((wu8) obj).f.length;
            default:
                return ((jyb) obj).b != 0 ? 1 : 2;
        }
    }

    @Override // h18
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
    /* JADX WARN: Type inference failed for: r23v0, types: [android.view.View, android.view.ViewGroup, cqc] */
    @Override // h18
    public final Object e(cqc cqcVar, int i) {
        ImageView imageView;
        byte b = this.c;
        byte b2 = 10;
        int i2 = 2;
        Bitmap bitmap = null;
        byte b3 = 1;
        Object obj = this.d;
        switch (b) {
            case 0:
                kk4 kk4Var = new kk4(this, ((pc5) obj).getContext(), i, b3);
                kk4Var.setOnClickListener(new w0(this, i, b2));
                kk4Var.setFocusable(true);
                kk4Var.setTag(Integer.valueOf(i));
                kk4Var.setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
                kk4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                kk4Var.setLayoutParams(new ViewGroup.LayoutParams(ul.M(200.0f), -1));
                if (i == 0) {
                    kk4Var.setContentDescription(fg6.M0(2131742846, null));
                } else if (i == 1) {
                    kk4Var.setContentDescription(fg6.M0(2131742844, null));
                } else {
                    kk4Var.setContentDescription(fg6.M0(2131742845, null));
                }
                xnb h = ynb.h(ul.x2(null, i == 0 ? R.raw.record_audio : i == 1 ? R.raw.record_video_p : R.raw.record_video_l));
                h.s = false;
                kk4Var.setImageDrawable(h);
                if (kk4Var.getParent() != null) {
                    ((ViewGroup) kk4Var.getParent()).removeView(kk4Var);
                }
                cqcVar.addView(kk4Var, 0);
                return kk4Var;
            case 1:
                TextView textView = new TextView(cqcVar.getContext());
                hw5 hw5Var = (hw5) obj;
                textView.setTag(hw5Var.a);
                TextView textView2 = new TextView(cqcVar.getContext());
                textView2.setTag(hw5Var.b);
                ku kuVar = new ku(cqcVar.getContext(), textView, textView2);
                int i3 = svb.G6;
                xg4.w(textView, i3, null, 1, 26.0f);
                textView.setGravity(17);
                kuVar.addView(textView, n0f.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                qwb.X(textView2, i3, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(ul.O(2.33f), 1.0f);
                textView2.setGravity(17);
                kuVar.addView(textView2, n0f.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                cqcVar.addView(kuVar, 0);
                textView.setText(hw5Var.G[i]);
                textView2.setText(ul.U2(hw5Var.H[i]));
                return kuVar;
            case 2:
                tr8 tr8Var = (tr8) obj;
                sr8 sr8Var = new sr8(tr8Var, tr8Var.getContext(), i);
                cqcVar.addView(sr8Var);
                sr8Var.a = i;
                ps8 ps8Var = (ps8) tr8Var.j1.get(i);
                byte b4 = ps8Var.a;
                String str = ps8Var.d;
                String str2 = ps8Var.c;
                TextView textView3 = sr8Var.b;
                db6 db6Var = sr8Var.c;
                if (b4 == 0 || b4 == 14 || b4 == 28) {
                    textView3.setText("");
                    db6Var.setText("");
                    sr8Var.h = true;
                } else if (tr8Var.u1) {
                    byte b5 = tr8Var.t1;
                    if (b5 == 4) {
                        textView3.setText(fg6.M0(2131754346, null));
                        db6Var.setText(ul.U2(fg6.M0(2131754345, null)));
                    } else if (b5 == 3) {
                        textView3.setText(fg6.M0(2131746669, null));
                        db6Var.setText(ul.U2(fg6.M0(2131746667, null)));
                    } else if (b5 == 24) {
                        textView3.setText(fg6.M0(2131746649, null));
                        db6Var.setText(ul.U2(fg6.M0(2131746647, null)));
                    } else if (b5 == 10) {
                        textView3.setText(fg6.M0(2131746697, null));
                        db6Var.setText(ul.U2(fg6.M0(2131746695, null)));
                    } else if (b5 == 2) {
                        textView3.setText(fg6.M0(2131746689, null));
                        db6Var.setText(ul.U2(fg6.M0(2131746687, null)));
                    } else if (b5 == 9) {
                        textView3.setText(fg6.M0(2131746702, null));
                        db6Var.setText(ul.U2(fg6.M0(2131746700, null)));
                    } else if (b5 == 8) {
                        textView3.setText(fg6.M0(2131746639, null));
                        db6Var.setText(ul.U2(fg6.M0(2131746637, null)));
                    } else if (b5 == 13) {
                        textView3.setText(fg6.M0(2131746643, null));
                        db6Var.setText(ul.U2(fg6.M0(2131746642, null)));
                    } else if (b5 == 38) {
                        textView3.setText(fg6.M0(2131746686, null));
                        db6Var.setText(ul.U2(fg6.M0(2131746685, null)));
                    } else if (b5 == 22) {
                        textView3.setText(fg6.M0(2131746636, null));
                        db6Var.setText(ul.U2(fg6.M0(2131746635, null)));
                    } else if (b5 == 23) {
                        textView3.setText(fg6.M0(2131746662, null));
                        db6Var.setText(ul.U2(fg6.M0(2131746661, null)));
                    } else if (b5 == 41) {
                        textView3.setText(fg6.M0(2131746655, null));
                        db6Var.setText(ul.U2(fg6.M0(2131746654, null)));
                    } else {
                        textView3.setText(str2);
                        db6Var.setText(ul.U2(str));
                    }
                    sr8Var.h = false;
                } else {
                    textView3.setText(str2);
                    db6Var.setText(ul.U2(str));
                    sr8Var.h = false;
                }
                db6Var.setMaxWidth(uk5.a(db6Var.getText(), db6Var.getPaint()));
                sr8Var.requestLayout();
                boolean z = ps8Var.a == 40;
                if (z && sr8Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(sr8Var.getContext());
                    sr8Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = sr8Var.getContext();
                    int i4 = tr8.E1;
                    dc dcVar = new dc(tr8Var.H0, context, true);
                    dcVar.a(R.drawable.menu_feature_unique, fg6.M0(2131749338, null), fg6.M0(2131749339, null));
                    sr8Var.d.addView(r2[0], n0f.o(-1, -2));
                    dc dcVar2 = new dc(tr8Var.H0, sr8Var.getContext(), true);
                    dcVar2.a(R.drawable.menu_feature_tradable, fg6.M0(2131749336, null), fg6.M0(2131749337, null));
                    sr8Var.d.addView(r2[1], n0f.o(-1, -2));
                    dc dcVar3 = new dc(tr8Var.H0, sr8Var.getContext(), true);
                    dc[] dcVarArr = {dcVar, dcVar2, dcVar3};
                    dcVar3.a(R.drawable.menu_wear, fg6.M0(2131749334, null), fg6.M0(2131749335, null));
                    sr8Var.d.addView(dcVarArr[2], n0f.o(-1, -2));
                    sr8Var.addView(sr8Var.d, n0f.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = sr8Var.d;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(z ? 0 : 8);
                }
                ((ViewGroup.MarginLayoutParams) db6Var.getLayoutParams()).topMargin = ul.M(z ? 6.0f : 10.0f);
                return sr8Var;
            case 3:
                wu8 wu8Var = (wu8) obj;
                boolean z2 = wu8Var.E;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(wu8Var.getContext());
                    frameLayout.setBackground(new em7(false, -14602694, -13935795, -14395293, -14203560));
                    ImageView imageView2 = new ImageView(wu8Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(R.drawable.screencast_big);
                    frameLayout.addView(imageView2, n0f.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(wu8Var.getContext());
                    textView4.setText(fg6.M0(2131742817, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(ul.M(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(ul.o());
                    frameLayout.addView(textView4, n0f.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(wu8Var.getContext());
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
                cqcVar.addView(imageView, 0);
                return imageView;
            default:
                jyb jybVar = (jyb) obj;
                View view = i == 0 ? jybVar.v0 : jybVar.o0;
                cqcVar.addView(view);
                return view;
        }
    }

    @Override // h18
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

    @Override // h18
    public final void h(int i) {
        switch (this.c) {
            case 1:
                hw5 hw5Var = (hw5) this.d;
                hw5Var.e.setCurrentPage(i);
                hw5Var.I = i;
                break;
        }
    }

    private final void j(int i) {
    }

    private final void k(int i) {
    }
}
