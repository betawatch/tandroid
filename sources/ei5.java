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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ei5 extends y48 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ei5(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // y48
    public final void a(yvc yvcVar, Object obj) {
        switch (this.c) {
            case 0:
                yvcVar.removeView((View) obj);
                break;
            case 1:
                yvcVar.removeView((View) obj);
                break;
            case 2:
                yvcVar.removeView((View) obj);
                break;
            case 3:
                yvcVar.removeView((View) obj);
                break;
            default:
                yvcVar.removeView((View) obj);
                break;
        }
    }

    @Override // y48
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((ff5) obj).k1.length;
            case 1:
                return ((wy5) obj).G.length;
            case 2:
                return ((lv8) obj).j1.size();
            case 3:
                return ((my8) obj).f.length;
            default:
                return ((k3c) obj).b != 0 ? 1 : 2;
        }
    }

    @Override // y48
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
    /* JADX WARN: Type inference failed for: r23v0, types: [android.view.View, android.view.ViewGroup, yvc] */
    @Override // y48
    public final Object e(yvc yvcVar, int i) {
        ImageView imageView;
        byte b = this.c;
        byte b2 = 10;
        int i2 = 2;
        Bitmap bitmap = null;
        byte b3 = 1;
        Object obj = this.d;
        switch (b) {
            case 0:
                al4 al4Var = new al4(this, ((ff5) obj).getContext(), i, b3);
                al4Var.setOnClickListener(new w0(this, i, b2));
                al4Var.setFocusable(true);
                al4Var.setTag(Integer.valueOf(i));
                al4Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                al4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                al4Var.setLayoutParams(new ViewGroup.LayoutParams(bm.M(200.0f), -1));
                if (i == 0) {
                    al4Var.setContentDescription(wi6.M0(2131742725, null));
                } else if (i == 1) {
                    al4Var.setContentDescription(wi6.M0(2131742723, null));
                } else {
                    al4Var.setContentDescription(wi6.M0(2131742724, null));
                }
                tsb h = usb.h(bm.z2(null, i == 0 ? R.raw.record_audio : i == 1 ? R.raw.record_video_p : R.raw.record_video_l));
                h.r = false;
                al4Var.setImageDrawable(h);
                if (al4Var.getParent() != null) {
                    ((ViewGroup) al4Var.getParent()).removeView(al4Var);
                }
                yvcVar.addView(al4Var, 0);
                return al4Var;
            case 1:
                TextView textView = new TextView(yvcVar.getContext());
                wy5 wy5Var = (wy5) obj;
                textView.setTag(wy5Var.a);
                TextView textView2 = new TextView(yvcVar.getContext());
                textView2.setTag(wy5Var.b);
                k9a k9aVar = new k9a(yvcVar.getContext(), textView, textView2);
                int i3 = p0c.A6;
                xu2.s(textView, i3, null, 1, 26.0f);
                textView.setGravity(17);
                k9aVar.addView(textView, o6f.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                r1c.X(textView2, i3, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(bm.O(2.33f), 1.0f);
                textView2.setGravity(17);
                k9aVar.addView(textView2, o6f.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                yvcVar.addView(k9aVar, 0);
                textView.setText(wy5Var.G[i]);
                textView2.setText(bm.W2(wy5Var.H[i]));
                return k9aVar;
            case 2:
                lv8 lv8Var = (lv8) obj;
                kv8 kv8Var = new kv8(lv8Var, lv8Var.getContext(), i);
                yvcVar.addView(kv8Var);
                kv8Var.a = i;
                iw8 iw8Var = (iw8) lv8Var.j1.get(i);
                byte b4 = iw8Var.a;
                String str = iw8Var.d;
                String str2 = iw8Var.c;
                TextView textView3 = kv8Var.b;
                ud6 ud6Var = kv8Var.c;
                if (b4 == 0 || b4 == 14 || b4 == 28) {
                    textView3.setText("");
                    ud6Var.setText("");
                    kv8Var.h = true;
                } else if (lv8Var.u1) {
                    byte b5 = lv8Var.t1;
                    if (b5 == 4) {
                        textView3.setText(wi6.M0(2131754346, null));
                        ud6Var.setText(bm.W2(wi6.M0(2131754345, null)));
                    } else if (b5 == 3) {
                        textView3.setText(wi6.M0(2131746586, null));
                        ud6Var.setText(bm.W2(wi6.M0(2131746584, null)));
                    } else if (b5 == 24) {
                        textView3.setText(wi6.M0(2131746566, null));
                        ud6Var.setText(bm.W2(wi6.M0(2131746564, null)));
                    } else if (b5 == 10) {
                        textView3.setText(wi6.M0(2131746614, null));
                        ud6Var.setText(bm.W2(wi6.M0(2131746612, null)));
                    } else if (b5 == 2) {
                        textView3.setText(wi6.M0(2131746606, null));
                        ud6Var.setText(bm.W2(wi6.M0(2131746604, null)));
                    } else if (b5 == 9) {
                        textView3.setText(wi6.M0(2131746619, null));
                        ud6Var.setText(bm.W2(wi6.M0(2131746617, null)));
                    } else if (b5 == 8) {
                        textView3.setText(wi6.M0(2131746556, null));
                        ud6Var.setText(bm.W2(wi6.M0(2131746554, null)));
                    } else if (b5 == 13) {
                        textView3.setText(wi6.M0(2131746560, null));
                        ud6Var.setText(bm.W2(wi6.M0(2131746559, null)));
                    } else if (b5 == 38) {
                        textView3.setText(wi6.M0(2131746603, null));
                        ud6Var.setText(bm.W2(wi6.M0(2131746602, null)));
                    } else if (b5 == 22) {
                        textView3.setText(wi6.M0(2131746553, null));
                        ud6Var.setText(bm.W2(wi6.M0(2131746552, null)));
                    } else if (b5 == 23) {
                        textView3.setText(wi6.M0(2131746579, null));
                        ud6Var.setText(bm.W2(wi6.M0(2131746578, null)));
                    } else if (b5 == 41) {
                        textView3.setText(wi6.M0(2131746572, null));
                        ud6Var.setText(bm.W2(wi6.M0(2131746571, null)));
                    } else {
                        textView3.setText(str2);
                        ud6Var.setText(bm.W2(str));
                    }
                    kv8Var.h = false;
                } else {
                    textView3.setText(str2);
                    ud6Var.setText(bm.W2(str));
                    kv8Var.h = false;
                }
                ud6Var.setMaxWidth(in5.a(ud6Var.getText(), ud6Var.getPaint()));
                kv8Var.requestLayout();
                boolean z = iw8Var.a == 40;
                if (z && kv8Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(kv8Var.getContext());
                    kv8Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = kv8Var.getContext();
                    int i4 = lv8.E1;
                    ec ecVar = new ec(lv8Var.H0, context, true);
                    ecVar.a(R.drawable.menu_feature_unique, wi6.M0(2131749263, null), wi6.M0(2131749264, null));
                    kv8Var.d.addView(r2[0], o6f.o(-1, -2));
                    ec ecVar2 = new ec(lv8Var.H0, kv8Var.getContext(), true);
                    ecVar2.a(R.drawable.menu_feature_tradable, wi6.M0(2131749261, null), wi6.M0(2131749262, null));
                    kv8Var.d.addView(r2[1], o6f.o(-1, -2));
                    ec ecVar3 = new ec(lv8Var.H0, kv8Var.getContext(), true);
                    ec[] ecVarArr = {ecVar, ecVar2, ecVar3};
                    ecVar3.a(R.drawable.menu_wear, wi6.M0(2131749259, null), wi6.M0(2131749260, null));
                    kv8Var.d.addView(ecVarArr[2], o6f.o(-1, -2));
                    kv8Var.addView(kv8Var.d, o6f.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = kv8Var.d;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(z ? 0 : 8);
                }
                ((ViewGroup.MarginLayoutParams) ud6Var.getLayoutParams()).topMargin = bm.M(z ? 6.0f : 10.0f);
                return kv8Var;
            case 3:
                my8 my8Var = (my8) obj;
                boolean z2 = my8Var.E;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(my8Var.getContext());
                    frameLayout.setBackground(new cp7(false, -14602694, -13935795, -14395293, -14203560));
                    ImageView imageView2 = new ImageView(my8Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(R.drawable.screencast_big);
                    frameLayout.addView(imageView2, o6f.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(my8Var.getContext());
                    textView4.setText(wi6.M0(2131742696, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(bm.M(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(bm.o());
                    frameLayout.addView(textView4, o6f.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(my8Var.getContext());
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
                yvcVar.addView(imageView, 0);
                return imageView;
            default:
                k3c k3cVar = (k3c) obj;
                View view = i == 0 ? k3cVar.v0 : k3cVar.o0;
                yvcVar.addView(view);
                return view;
        }
    }

    @Override // y48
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

    @Override // y48
    public final void h(int i) {
        switch (this.c) {
            case 1:
                wy5 wy5Var = (wy5) this.d;
                wy5Var.e.setCurrentPage(i);
                wy5Var.I = i;
                break;
        }
    }

    private final void j(int i) {
    }

    private final void k(int i) {
    }
}
