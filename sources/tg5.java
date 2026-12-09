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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class tg5 extends m28 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tg5(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // m28
    public final void a(wqc wqcVar, Object obj) {
        switch (this.c) {
            case 0:
                wqcVar.removeView((View) obj);
                break;
            case 1:
                wqcVar.removeView((View) obj);
                break;
            case 2:
                wqcVar.removeView((View) obj);
                break;
            case 3:
                wqcVar.removeView((View) obj);
                break;
            default:
                wqcVar.removeView((View) obj);
                break;
        }
    }

    @Override // m28
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((ud5) obj).k1.length;
            case 1:
                return ((mx5) obj).G.length;
            case 2:
                return ((ys8) obj).j1.size();
            case 3:
                return ((bw8) obj).f.length;
            default:
                return ((dzb) obj).b != 0 ? 1 : 2;
        }
    }

    @Override // m28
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
    /* JADX WARN: Type inference failed for: r23v0, types: [android.view.View, android.view.ViewGroup, wqc] */
    @Override // m28
    public final Object e(wqc wqcVar, int i) {
        ImageView imageView;
        byte b = this.c;
        byte b2 = 10;
        int i2 = 2;
        Bitmap bitmap = null;
        byte b3 = 1;
        Object obj = this.d;
        switch (b) {
            case 0:
                pk4 pk4Var = new pk4(this, ((ud5) obj).getContext(), i, b3);
                pk4Var.setOnClickListener(new w0(this, i, b2));
                pk4Var.setFocusable(true);
                pk4Var.setTag(Integer.valueOf(i));
                pk4Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                pk4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                pk4Var.setLayoutParams(new ViewGroup.LayoutParams(bm.M(200.0f), -1));
                if (i == 0) {
                    pk4Var.setContentDescription(kh6.M0(2131742837, null));
                } else if (i == 1) {
                    pk4Var.setContentDescription(kh6.M0(2131742835, null));
                } else {
                    pk4Var.setContentDescription(kh6.M0(2131742836, null));
                }
                tob h = uob.h(bm.y2(null, i == 0 ? R.raw.record_audio : i == 1 ? R.raw.record_video_p : R.raw.record_video_l));
                h.s = false;
                pk4Var.setImageDrawable(h);
                if (pk4Var.getParent() != null) {
                    ((ViewGroup) pk4Var.getParent()).removeView(pk4Var);
                }
                wqcVar.addView(pk4Var, 0);
                return pk4Var;
            case 1:
                TextView textView = new TextView(wqcVar.getContext());
                mx5 mx5Var = (mx5) obj;
                textView.setTag(mx5Var.a);
                TextView textView2 = new TextView(wqcVar.getContext());
                textView2.setTag(mx5Var.b);
                pu puVar = new pu(wqcVar.getContext(), textView, textView2);
                int i3 = nwb.G6;
                bh4.w(textView, i3, null, 1, 26.0f);
                textView.setGravity(17);
                puVar.addView(textView, k1f.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                lxb.X(textView2, i3, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(bm.O(2.33f), 1.0f);
                textView2.setGravity(17);
                puVar.addView(textView2, k1f.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                wqcVar.addView(puVar, 0);
                textView.setText(mx5Var.G[i]);
                textView2.setText(bm.V2(mx5Var.H[i]));
                return puVar;
            case 2:
                ys8 ys8Var = (ys8) obj;
                xs8 xs8Var = new xs8(ys8Var, ys8Var.getContext(), i);
                wqcVar.addView(xs8Var);
                xs8Var.a = i;
                ut8 ut8Var = (ut8) ys8Var.j1.get(i);
                byte b4 = ut8Var.a;
                String str = ut8Var.d;
                String str2 = ut8Var.c;
                TextView textView3 = xs8Var.b;
                ic6 ic6Var = xs8Var.c;
                if (b4 == 0 || b4 == 14 || b4 == 28) {
                    textView3.setText("");
                    ic6Var.setText("");
                    xs8Var.h = true;
                } else if (ys8Var.u1) {
                    byte b5 = ys8Var.t1;
                    if (b5 == 4) {
                        textView3.setText(kh6.M0(2131754346, null));
                        ic6Var.setText(bm.V2(kh6.M0(2131754345, null)));
                    } else if (b5 == 3) {
                        textView3.setText(kh6.M0(2131746660, null));
                        ic6Var.setText(bm.V2(kh6.M0(2131746658, null)));
                    } else if (b5 == 24) {
                        textView3.setText(kh6.M0(2131746640, null));
                        ic6Var.setText(bm.V2(kh6.M0(2131746638, null)));
                    } else if (b5 == 10) {
                        textView3.setText(kh6.M0(2131746688, null));
                        ic6Var.setText(bm.V2(kh6.M0(2131746686, null)));
                    } else if (b5 == 2) {
                        textView3.setText(kh6.M0(2131746680, null));
                        ic6Var.setText(bm.V2(kh6.M0(2131746678, null)));
                    } else if (b5 == 9) {
                        textView3.setText(kh6.M0(2131746693, null));
                        ic6Var.setText(bm.V2(kh6.M0(2131746691, null)));
                    } else if (b5 == 8) {
                        textView3.setText(kh6.M0(2131746630, null));
                        ic6Var.setText(bm.V2(kh6.M0(2131746628, null)));
                    } else if (b5 == 13) {
                        textView3.setText(kh6.M0(2131746634, null));
                        ic6Var.setText(bm.V2(kh6.M0(2131746633, null)));
                    } else if (b5 == 38) {
                        textView3.setText(kh6.M0(2131746677, null));
                        ic6Var.setText(bm.V2(kh6.M0(2131746676, null)));
                    } else if (b5 == 22) {
                        textView3.setText(kh6.M0(2131746627, null));
                        ic6Var.setText(bm.V2(kh6.M0(2131746626, null)));
                    } else if (b5 == 23) {
                        textView3.setText(kh6.M0(2131746653, null));
                        ic6Var.setText(bm.V2(kh6.M0(2131746652, null)));
                    } else if (b5 == 41) {
                        textView3.setText(kh6.M0(2131746646, null));
                        ic6Var.setText(bm.V2(kh6.M0(2131746645, null)));
                    } else {
                        textView3.setText(str2);
                        ic6Var.setText(bm.V2(str));
                    }
                    xs8Var.h = false;
                } else {
                    textView3.setText(str2);
                    ic6Var.setText(bm.V2(str));
                    xs8Var.h = false;
                }
                ic6Var.setMaxWidth(yl5.a(ic6Var.getText(), ic6Var.getPaint()));
                xs8Var.requestLayout();
                boolean z = ut8Var.a == 40;
                if (z && xs8Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(xs8Var.getContext());
                    xs8Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = xs8Var.getContext();
                    int i4 = ys8.E1;
                    ec ecVar = new ec(ys8Var.H0, context, true);
                    ecVar.a(R.drawable.menu_feature_unique, kh6.M0(2131749329, null), kh6.M0(2131749330, null));
                    xs8Var.d.addView(r2[0], k1f.o(-1, -2));
                    ec ecVar2 = new ec(ys8Var.H0, xs8Var.getContext(), true);
                    ecVar2.a(R.drawable.menu_feature_tradable, kh6.M0(2131749327, null), kh6.M0(2131749328, null));
                    xs8Var.d.addView(r2[1], k1f.o(-1, -2));
                    ec ecVar3 = new ec(ys8Var.H0, xs8Var.getContext(), true);
                    ec[] ecVarArr = {ecVar, ecVar2, ecVar3};
                    ecVar3.a(R.drawable.menu_wear, kh6.M0(2131749325, null), kh6.M0(2131749326, null));
                    xs8Var.d.addView(ecVarArr[2], k1f.o(-1, -2));
                    xs8Var.addView(xs8Var.d, k1f.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = xs8Var.d;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(z ? 0 : 8);
                }
                ((ViewGroup.MarginLayoutParams) ic6Var.getLayoutParams()).topMargin = bm.M(z ? 6.0f : 10.0f);
                return xs8Var;
            case 3:
                bw8 bw8Var = (bw8) obj;
                boolean z2 = bw8Var.E;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(bw8Var.getContext());
                    frameLayout.setBackground(new kn7(false, -14602694, -13935795, -14395293, -14203560));
                    ImageView imageView2 = new ImageView(bw8Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(R.drawable.screencast_big);
                    frameLayout.addView(imageView2, k1f.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(bw8Var.getContext());
                    textView4.setText(kh6.M0(2131742808, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(bm.M(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(bm.o());
                    frameLayout.addView(textView4, k1f.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(bw8Var.getContext());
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
                wqcVar.addView(imageView, 0);
                return imageView;
            default:
                dzb dzbVar = (dzb) obj;
                View view = i == 0 ? dzbVar.v0 : dzbVar.o0;
                wqcVar.addView(view);
                return view;
        }
    }

    @Override // m28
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

    @Override // m28
    public final void h(int i) {
        switch (this.c) {
            case 1:
                mx5 mx5Var = (mx5) this.d;
                mx5Var.e.setCurrentPage(i);
                mx5Var.I = i;
                break;
        }
    }

    private final void j(int i) {
    }

    private final void k(int i) {
    }
}
