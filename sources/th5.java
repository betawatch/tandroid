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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class th5 extends k38 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ th5(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // k38
    public final void a(rsc rscVar, Object obj) {
        switch (this.c) {
            case 0:
                rscVar.removeView((View) obj);
                break;
            case 1:
                rscVar.removeView((View) obj);
                break;
            case 2:
                rscVar.removeView((View) obj);
                break;
            case 3:
                rscVar.removeView((View) obj);
                break;
            default:
                rscVar.removeView((View) obj);
                break;
        }
    }

    @Override // k38
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((ue5) obj).k1.length;
            case 1:
                return ((ly5) obj).G.length;
            case 2:
                return ((ut8) obj).j1.size();
            case 3:
                return ((xw8) obj).f.length;
            default:
                return ((a1c) obj).b != 0 ? 1 : 2;
        }
    }

    @Override // k38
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
    /* JADX WARN: Type inference failed for: r23v0, types: [android.view.View, android.view.ViewGroup, rsc] */
    @Override // k38
    public final Object e(rsc rscVar, int i) {
        ImageView imageView;
        byte b = this.c;
        byte b2 = 10;
        int i2 = 2;
        Bitmap bitmap = null;
        byte b3 = 1;
        Object obj = this.d;
        switch (b) {
            case 0:
                dl4 dl4Var = new dl4(this, ((ue5) obj).getContext(), i, b3);
                dl4Var.setOnClickListener(new w0(this, i, b2));
                dl4Var.setFocusable(true);
                dl4Var.setTag(Integer.valueOf(i));
                dl4Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                dl4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                dl4Var.setLayoutParams(new ViewGroup.LayoutParams(bm.M(200.0f), -1));
                if (i == 0) {
                    dl4Var.setContentDescription(ki6.M0(2131742806, null));
                } else if (i == 1) {
                    dl4Var.setContentDescription(ki6.M0(2131742804, null));
                } else {
                    dl4Var.setContentDescription(ki6.M0(2131742805, null));
                }
                nqb h = oqb.h(bm.y2(null, i == 0 ? R.raw.record_audio : i == 1 ? R.raw.record_video_p : R.raw.record_video_l));
                h.s = false;
                dl4Var.setImageDrawable(h);
                if (dl4Var.getParent() != null) {
                    ((ViewGroup) dl4Var.getParent()).removeView(dl4Var);
                }
                rscVar.addView(dl4Var, 0);
                return dl4Var;
            case 1:
                TextView textView = new TextView(rscVar.getContext());
                ly5 ly5Var = (ly5) obj;
                textView.setTag(ly5Var.a);
                TextView textView2 = new TextView(rscVar.getContext());
                textView2.setTag(ly5Var.b);
                p7a p7aVar = new p7a(rscVar.getContext(), textView, textView2);
                int i3 = gyb.A6;
                zu2.s(textView, i3, null, 1, 26.0f);
                textView.setGravity(17);
                p7aVar.addView(textView, l3f.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                izb.X(textView2, i3, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(bm.O(2.33f), 1.0f);
                textView2.setGravity(17);
                p7aVar.addView(textView2, l3f.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                rscVar.addView(p7aVar, 0);
                textView.setText(ly5Var.G[i]);
                textView2.setText(bm.V2(ly5Var.H[i]));
                return p7aVar;
            case 2:
                ut8 ut8Var = (ut8) obj;
                tt8 tt8Var = new tt8(ut8Var, ut8Var.getContext(), i);
                rscVar.addView(tt8Var);
                tt8Var.a = i;
                qu8 qu8Var = (qu8) ut8Var.j1.get(i);
                byte b4 = qu8Var.a;
                String str = qu8Var.d;
                String str2 = qu8Var.c;
                TextView textView3 = tt8Var.b;
                id6 id6Var = tt8Var.c;
                if (b4 == 0 || b4 == 14 || b4 == 28) {
                    textView3.setText("");
                    id6Var.setText("");
                    tt8Var.h = true;
                } else if (ut8Var.u1) {
                    byte b5 = ut8Var.t1;
                    if (b5 == 4) {
                        textView3.setText(ki6.M0(2131754346, null));
                        id6Var.setText(bm.V2(ki6.M0(2131754345, null)));
                    } else if (b5 == 3) {
                        textView3.setText(ki6.M0(2131746636, null));
                        id6Var.setText(bm.V2(ki6.M0(2131746634, null)));
                    } else if (b5 == 24) {
                        textView3.setText(ki6.M0(2131746616, null));
                        id6Var.setText(bm.V2(ki6.M0(2131746614, null)));
                    } else if (b5 == 10) {
                        textView3.setText(ki6.M0(2131746664, null));
                        id6Var.setText(bm.V2(ki6.M0(2131746662, null)));
                    } else if (b5 == 2) {
                        textView3.setText(ki6.M0(2131746656, null));
                        id6Var.setText(bm.V2(ki6.M0(2131746654, null)));
                    } else if (b5 == 9) {
                        textView3.setText(ki6.M0(2131746669, null));
                        id6Var.setText(bm.V2(ki6.M0(2131746667, null)));
                    } else if (b5 == 8) {
                        textView3.setText(ki6.M0(2131746606, null));
                        id6Var.setText(bm.V2(ki6.M0(2131746604, null)));
                    } else if (b5 == 13) {
                        textView3.setText(ki6.M0(2131746610, null));
                        id6Var.setText(bm.V2(ki6.M0(2131746609, null)));
                    } else if (b5 == 38) {
                        textView3.setText(ki6.M0(2131746653, null));
                        id6Var.setText(bm.V2(ki6.M0(2131746652, null)));
                    } else if (b5 == 22) {
                        textView3.setText(ki6.M0(2131746603, null));
                        id6Var.setText(bm.V2(ki6.M0(2131746602, null)));
                    } else if (b5 == 23) {
                        textView3.setText(ki6.M0(2131746629, null));
                        id6Var.setText(bm.V2(ki6.M0(2131746628, null)));
                    } else if (b5 == 41) {
                        textView3.setText(ki6.M0(2131746622, null));
                        id6Var.setText(bm.V2(ki6.M0(2131746621, null)));
                    } else {
                        textView3.setText(str2);
                        id6Var.setText(bm.V2(str));
                    }
                    tt8Var.h = false;
                } else {
                    textView3.setText(str2);
                    id6Var.setText(bm.V2(str));
                    tt8Var.h = false;
                }
                id6Var.setMaxWidth(xm5.a(id6Var.getText(), id6Var.getPaint()));
                tt8Var.requestLayout();
                boolean z = qu8Var.a == 40;
                if (z && tt8Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(tt8Var.getContext());
                    tt8Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = tt8Var.getContext();
                    int i4 = ut8.E1;
                    ec ecVar = new ec(ut8Var.H0, context, true);
                    ecVar.a(R.drawable.menu_feature_unique, ki6.M0(2131749312, null), ki6.M0(2131749313, null));
                    tt8Var.d.addView(r2[0], l3f.o(-1, -2));
                    ec ecVar2 = new ec(ut8Var.H0, tt8Var.getContext(), true);
                    ecVar2.a(R.drawable.menu_feature_tradable, ki6.M0(2131749310, null), ki6.M0(2131749311, null));
                    tt8Var.d.addView(r2[1], l3f.o(-1, -2));
                    ec ecVar3 = new ec(ut8Var.H0, tt8Var.getContext(), true);
                    ec[] ecVarArr = {ecVar, ecVar2, ecVar3};
                    ecVar3.a(R.drawable.menu_wear, ki6.M0(2131749308, null), ki6.M0(2131749309, null));
                    tt8Var.d.addView(ecVarArr[2], l3f.o(-1, -2));
                    tt8Var.addView(tt8Var.d, l3f.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = tt8Var.d;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(z ? 0 : 8);
                }
                ((ViewGroup.MarginLayoutParams) id6Var.getLayoutParams()).topMargin = bm.M(z ? 6.0f : 10.0f);
                return tt8Var;
            case 3:
                xw8 xw8Var = (xw8) obj;
                boolean z2 = xw8Var.E;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(xw8Var.getContext());
                    frameLayout.setBackground(new ao7(false, -14602694, -13935795, -14395293, -14203560));
                    ImageView imageView2 = new ImageView(xw8Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(R.drawable.screencast_big);
                    frameLayout.addView(imageView2, l3f.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(xw8Var.getContext());
                    textView4.setText(ki6.M0(2131742777, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(bm.M(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(bm.o());
                    frameLayout.addView(textView4, l3f.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(xw8Var.getContext());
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
                rscVar.addView(imageView, 0);
                return imageView;
            default:
                a1c a1cVar = (a1c) obj;
                View view = i == 0 ? a1cVar.v0 : a1cVar.o0;
                rscVar.addView(view);
                return view;
        }
    }

    @Override // k38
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

    @Override // k38
    public final void h(int i) {
        switch (this.c) {
            case 1:
                ly5 ly5Var = (ly5) this.d;
                ly5Var.e.setCurrentPage(i);
                ly5Var.I = i;
                break;
        }
    }

    private final void j(int i) {
    }

    private final void k(int i) {
    }
}
