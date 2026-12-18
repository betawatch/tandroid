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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mm5 extends x98 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ mm5(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // x98
    public final void a(z2d z2dVar, Object obj) {
        switch (this.c) {
            case 0:
                z2dVar.removeView((View) obj);
                break;
            case 1:
                z2dVar.removeView((View) obj);
                break;
            case 2:
                z2dVar.removeView((View) obj);
                break;
            case 3:
                z2dVar.removeView((View) obj);
                break;
            default:
                z2dVar.removeView((View) obj);
                break;
        }
    }

    @Override // x98
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((nj5) obj).n1.length;
            case 1:
                return ((o36) obj).J.length;
            case 2:
                return ((m09) obj).m1.size();
            case 3:
                return ((q39) obj).f.length;
            default:
                return ((f9c) obj).b != 0 ? 1 : 2;
        }
    }

    @Override // x98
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
    /* JADX WARN: Type inference failed for: r23v0, types: [android.view.View, android.view.ViewGroup, z2d] */
    @Override // x98
    public final Object e(z2d z2dVar, int i) {
        ImageView imageView;
        byte b = this.c;
        byte b2 = 10;
        int i2 = 2;
        Bitmap bitmap = null;
        byte b3 = 1;
        Object obj = this.d;
        switch (b) {
            case 0:
                uo4 uo4Var = new uo4(this, ((nj5) obj).getContext(), i, b3);
                uo4Var.setOnClickListener(new v0(this, i, b2));
                uo4Var.setFocusable(true);
                uo4Var.setTag(Integer.valueOf(i));
                uo4Var.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
                uo4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                uo4Var.setLayoutParams(new ViewGroup.LayoutParams(cm.M(200.0f), -1));
                if (i == 0) {
                    uo4Var.setContentDescription(on6.M0(2131742770, null));
                } else if (i == 1) {
                    uo4Var.setContentDescription(on6.M0(2131742768, null));
                } else {
                    uo4Var.setContentDescription(on6.M0(2131742769, null));
                }
                oyb h = pyb.h(cm.y2(null, i == 0 ? R.raw.record_audio : i == 1 ? R.raw.record_video_p : R.raw.record_video_l));
                h.r = false;
                uo4Var.setImageDrawable(h);
                if (uo4Var.getParent() != null) {
                    ((ViewGroup) uo4Var.getParent()).removeView(uo4Var);
                }
                z2dVar.addView(uo4Var, 0);
                return uo4Var;
            case 1:
                TextView textView = new TextView(z2dVar.getContext());
                o36 o36Var = (o36) obj;
                textView.setTag(o36Var.a);
                TextView textView2 = new TextView(z2dVar.getContext());
                textView2.setTag(o36Var.b);
                gfa gfaVar = new gfa(z2dVar.getContext(), textView, textView2);
                int i3 = j6c.A6;
                nk4.w(textView, i3, null, 1, 26.0f);
                textView.setGravity(17);
                gfaVar.addView(textView, zdf.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                m7c.X(textView2, i3, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(cm.O(2.33f), 1.0f);
                textView2.setGravity(17);
                gfaVar.addView(textView2, zdf.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                z2dVar.addView(gfaVar, 0);
                textView.setText(o36Var.J[i]);
                textView2.setText(cm.V2(o36Var.K[i]));
                return gfaVar;
            case 2:
                m09 m09Var = (m09) obj;
                l09 l09Var = new l09(m09Var, m09Var.getContext(), i);
                z2dVar.addView(l09Var);
                l09Var.a = i;
                j19 j19Var = (j19) m09Var.m1.get(i);
                byte b4 = j19Var.a;
                String str = j19Var.d;
                String str2 = j19Var.c;
                TextView textView3 = l09Var.b;
                mi6 mi6Var = l09Var.c;
                if (b4 == 0 || b4 == 14 || b4 == 28) {
                    textView3.setText("");
                    mi6Var.setText("");
                    l09Var.h = true;
                } else if (m09Var.x1) {
                    byte b5 = m09Var.w1;
                    if (b5 == 4) {
                        textView3.setText(on6.M0(2131754346, null));
                        mi6Var.setText(cm.V2(on6.M0(2131754345, null)));
                    } else if (b5 == 3) {
                        textView3.setText(on6.M0(2131746600, null));
                        mi6Var.setText(cm.V2(on6.M0(2131746598, null)));
                    } else if (b5 == 24) {
                        textView3.setText(on6.M0(2131746580, null));
                        mi6Var.setText(cm.V2(on6.M0(2131746578, null)));
                    } else if (b5 == 10) {
                        textView3.setText(on6.M0(2131746628, null));
                        mi6Var.setText(cm.V2(on6.M0(2131746626, null)));
                    } else if (b5 == 2) {
                        textView3.setText(on6.M0(2131746620, null));
                        mi6Var.setText(cm.V2(on6.M0(2131746618, null)));
                    } else if (b5 == 9) {
                        textView3.setText(on6.M0(2131746633, null));
                        mi6Var.setText(cm.V2(on6.M0(2131746631, null)));
                    } else if (b5 == 8) {
                        textView3.setText(on6.M0(2131746570, null));
                        mi6Var.setText(cm.V2(on6.M0(2131746568, null)));
                    } else if (b5 == 13) {
                        textView3.setText(on6.M0(2131746574, null));
                        mi6Var.setText(cm.V2(on6.M0(2131746573, null)));
                    } else if (b5 == 38) {
                        textView3.setText(on6.M0(2131746617, null));
                        mi6Var.setText(cm.V2(on6.M0(2131746616, null)));
                    } else if (b5 == 22) {
                        textView3.setText(on6.M0(2131746567, null));
                        mi6Var.setText(cm.V2(on6.M0(2131746566, null)));
                    } else if (b5 == 23) {
                        textView3.setText(on6.M0(2131746593, null));
                        mi6Var.setText(cm.V2(on6.M0(2131746592, null)));
                    } else if (b5 == 41) {
                        textView3.setText(on6.M0(2131746586, null));
                        mi6Var.setText(cm.V2(on6.M0(2131746585, null)));
                    } else {
                        textView3.setText(str2);
                        mi6Var.setText(cm.V2(str));
                    }
                    l09Var.h = false;
                } else {
                    textView3.setText(str2);
                    mi6Var.setText(cm.V2(str));
                    l09Var.h = false;
                }
                mi6Var.setMaxWidth(pr5.a(mi6Var.getText(), mi6Var.getPaint()));
                l09Var.requestLayout();
                boolean z = j19Var.a == 40;
                if (z && l09Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(l09Var.getContext());
                    l09Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = l09Var.getContext();
                    int i4 = m09.H1;
                    ec ecVar = new ec(m09Var.K0, context, true);
                    ecVar.a(R.drawable.menu_feature_unique, on6.M0(2131749276, null), on6.M0(2131749277, null));
                    l09Var.d.addView(r2[0], zdf.o(-1, -2));
                    ec ecVar2 = new ec(m09Var.K0, l09Var.getContext(), true);
                    ecVar2.a(R.drawable.menu_feature_tradable, on6.M0(2131749274, null), on6.M0(2131749275, null));
                    l09Var.d.addView(r2[1], zdf.o(-1, -2));
                    ec ecVar3 = new ec(m09Var.K0, l09Var.getContext(), true);
                    ec[] ecVarArr = {ecVar, ecVar2, ecVar3};
                    ecVar3.a(R.drawable.menu_wear, on6.M0(2131749272, null), on6.M0(2131749273, null));
                    l09Var.d.addView(ecVarArr[2], zdf.o(-1, -2));
                    l09Var.addView(l09Var.d, zdf.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = l09Var.d;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(z ? 0 : 8);
                }
                ((ViewGroup.MarginLayoutParams) mi6Var.getLayoutParams()).topMargin = cm.M(z ? 6.0f : 10.0f);
                return l09Var;
            case 3:
                q39 q39Var = (q39) obj;
                boolean z2 = q39Var.H;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(q39Var.getContext());
                    frameLayout.setBackground(new rt7(false, -14602694, -13935795, -14395293, -14203560));
                    ImageView imageView2 = new ImageView(q39Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(R.drawable.screencast_big);
                    frameLayout.addView(imageView2, zdf.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(q39Var.getContext());
                    textView4.setText(on6.M0(2131742741, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(cm.M(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(cm.o());
                    frameLayout.addView(textView4, zdf.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(q39Var.getContext());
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
                z2dVar.addView(imageView, 0);
                return imageView;
            default:
                f9c f9cVar = (f9c) obj;
                View view = i == 0 ? f9cVar.y0 : f9cVar.r0;
                z2dVar.addView(view);
                return view;
        }
    }

    @Override // x98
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

    @Override // x98
    public final void h(int i) {
        switch (this.c) {
            case 1:
                o36 o36Var = (o36) this.d;
                o36Var.e.setCurrentPage(i);
                o36Var.L = i;
                break;
        }
    }

    private final void j(int i) {
    }

    private final void k(int i) {
    }
}
