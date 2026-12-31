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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class uw extends y08 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ uw(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // y08
    public final void a(erf erfVar, Object obj) {
        switch (this.c) {
            case 0:
                erfVar.removeView(((tw) obj).b);
                break;
            case 1:
                erfVar.removeView((View) obj);
                break;
            case 2:
                erfVar.removeView((View) obj);
                break;
            case 3:
                erfVar.removeView((View) obj);
                break;
            case 4:
                erfVar.removeView((View) obj);
                break;
            default:
                erfVar.removeView((View) obj);
                break;
        }
    }

    @Override // y08
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                olc olcVar = ((vw) obj).e;
                if (olcVar == null) {
                    return 0;
                }
                return olcVar.items.size();
            case 1:
                return ((uc5) obj).n1.length;
            case 2:
                return ((pv5) obj).J.length;
            case 3:
                return ((gq8) obj).m1.size();
            case 4:
                return ((ct8) obj).f.length;
            default:
                return ((kxe) obj).b != 0 ? 1 : 2;
        }
    }

    @Override // y08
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
    /* JADX WARN: Type inference failed for: r23v0, types: [android.view.View, android.view.ViewGroup, erf] */
    /* JADX WARN: Type inference failed for: r4v6, types: [kw] */
    @Override // y08
    public final Object e(erf erfVar, int i) {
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
                iy iyVar = vwVar.y;
                l lVar = vwVar.H;
                wjc wjcVar = vwVar.e.items.get(i);
                if (wjcVar instanceof jlc) {
                    ?? kwVar = new kw(vwVar.getContext(), lVar, iyVar, 1);
                    kwVar.a((jlc) wjcVar, iyVar.I.cached_page, false, true);
                    cxVar = kwVar;
                } else {
                    cx cxVar2 = new cx(vwVar.getContext(), lVar, iyVar, 1);
                    wlc wlcVar = (wlc) wjcVar;
                    cxVar2.b(wlcVar, (dx) lVar.H.f(wlcVar.video_id), false, true);
                    cxVar = cxVar2;
                }
                erfVar.addView(cxVar);
                tw twVar = new tw();
                twVar.b = cxVar;
                twVar.a = wjcVar;
                return twVar;
            case 1:
                mj4 mj4Var = new mj4(this, ((uc5) obj).getContext(), i, b3);
                mj4Var.setOnClickListener(new v0(this, i, b2));
                mj4Var.setFocusable(true);
                mj4Var.setTag(Integer.valueOf(i));
                mj4Var.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
                mj4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                mj4Var.setLayoutParams(new ViewGroup.LayoutParams(pm.M(200.0f), -1));
                if (i == 0) {
                    mj4Var.setContentDescription(rf6.M0(2131742660, null));
                } else if (i == 1) {
                    mj4Var.setContentDescription(rf6.M0(2131742658, null));
                } else {
                    mj4Var.setContentDescription(rf6.M0(2131742659, null));
                }
                ijb h = jjb.h(pm.z2(null, i == 0 ? R.raw.record_audio : i == 1 ? R.raw.record_video_p : R.raw.record_video_l));
                h.r = false;
                mj4Var.setImageDrawable(h);
                if (mj4Var.getParent() != null) {
                    ((ViewGroup) mj4Var.getParent()).removeView(mj4Var);
                }
                erfVar.addView(mj4Var, 0);
                return mj4Var;
            case 2:
                TextView textView = new TextView(erfVar.getContext());
                pv5 pv5Var = (pv5) obj;
                textView.setTag(pv5Var.a);
                TextView textView2 = new TextView(erfVar.getContext());
                textView2.setTag(pv5Var.b);
                o2a o2aVar = new o2a(erfVar.getContext(), textView, textView2);
                int i3 = ave.A6;
                of4.x(textView, i3, null, 1, 26.0f);
                textView.setGravity(17);
                o2aVar.addView(textView, g2i.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                bwe.X(textView2, i3, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(pm.O(2.33f), 1.0f);
                textView2.setGravity(17);
                o2aVar.addView(textView2, g2i.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                erfVar.addView(o2aVar, 0);
                textView.setText(pv5Var.J[i]);
                textView2.setText(pm.X2(pv5Var.K[i]));
                return o2aVar;
            case 3:
                gq8 gq8Var = (gq8) obj;
                fq8 fq8Var = new fq8(gq8Var, gq8Var.getContext(), i);
                erfVar.addView(fq8Var);
                fq8Var.a = i;
                ar8 ar8Var = (ar8) gq8Var.m1.get(i);
                byte b4 = ar8Var.a;
                String str = ar8Var.d;
                String str2 = ar8Var.c;
                TextView textView3 = fq8Var.b;
                aa6 aa6Var = fq8Var.c;
                if (b4 == 0 || b4 == 14 || b4 == 28) {
                    textView3.setText("");
                    aa6Var.setText("");
                    fq8Var.h = true;
                } else if (gq8Var.x1) {
                    byte b5 = gq8Var.w1;
                    if (b5 == 4) {
                        textView3.setText(rf6.M0(2131754346, null));
                        aa6Var.setText(pm.X2(rf6.M0(2131754345, null)));
                    } else if (b5 == 3) {
                        textView3.setText(rf6.M0(2131746525, null));
                        aa6Var.setText(pm.X2(rf6.M0(2131746523, null)));
                    } else if (b5 == 24) {
                        textView3.setText(rf6.M0(2131746505, null));
                        aa6Var.setText(pm.X2(rf6.M0(2131746503, null)));
                    } else if (b5 == 10) {
                        textView3.setText(rf6.M0(2131746553, null));
                        aa6Var.setText(pm.X2(rf6.M0(2131746551, null)));
                    } else if (b5 == 2) {
                        textView3.setText(rf6.M0(2131746545, null));
                        aa6Var.setText(pm.X2(rf6.M0(2131746543, null)));
                    } else if (b5 == 9) {
                        textView3.setText(rf6.M0(2131746558, null));
                        aa6Var.setText(pm.X2(rf6.M0(2131746556, null)));
                    } else if (b5 == 8) {
                        textView3.setText(rf6.M0(2131746495, null));
                        aa6Var.setText(pm.X2(rf6.M0(2131746493, null)));
                    } else if (b5 == 13) {
                        textView3.setText(rf6.M0(2131746499, null));
                        aa6Var.setText(pm.X2(rf6.M0(2131746498, null)));
                    } else if (b5 == 38) {
                        textView3.setText(rf6.M0(2131746542, null));
                        aa6Var.setText(pm.X2(rf6.M0(2131746541, null)));
                    } else if (b5 == 22) {
                        textView3.setText(rf6.M0(2131746492, null));
                        aa6Var.setText(pm.X2(rf6.M0(2131746491, null)));
                    } else if (b5 == 23) {
                        textView3.setText(rf6.M0(2131746518, null));
                        aa6Var.setText(pm.X2(rf6.M0(2131746517, null)));
                    } else if (b5 == 41) {
                        textView3.setText(rf6.M0(2131746511, null));
                        aa6Var.setText(pm.X2(rf6.M0(2131746510, null)));
                    } else {
                        textView3.setText(str2);
                        aa6Var.setText(pm.X2(str));
                    }
                    fq8Var.h = false;
                } else {
                    textView3.setText(str2);
                    aa6Var.setText(pm.X2(str));
                    fq8Var.h = false;
                }
                aa6Var.setMaxWidth(wj5.a(aa6Var.getText(), aa6Var.getPaint()));
                fq8Var.requestLayout();
                boolean z = ar8Var.a == 40;
                if (z && fq8Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(fq8Var.getContext());
                    fq8Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = fq8Var.getContext();
                    int i4 = gq8.H1;
                    ec ecVar = new ec(gq8Var.K0, context, true);
                    ecVar.a(R.drawable.menu_feature_unique, rf6.M0(2131749233, null), rf6.M0(2131749234, null));
                    fq8Var.d.addView(r2[0], g2i.o(-1, -2));
                    ec ecVar2 = new ec(gq8Var.K0, fq8Var.getContext(), true);
                    ecVar2.a(R.drawable.menu_feature_tradable, rf6.M0(2131749231, null), rf6.M0(2131749232, null));
                    fq8Var.d.addView(r2[1], g2i.o(-1, -2));
                    ec ecVar3 = new ec(gq8Var.K0, fq8Var.getContext(), true);
                    ec[] ecVarArr = {ecVar, ecVar2, ecVar3};
                    ecVar3.a(R.drawable.menu_wear, rf6.M0(2131749229, null), rf6.M0(2131749230, null));
                    fq8Var.d.addView(ecVarArr[2], g2i.o(-1, -2));
                    fq8Var.addView(fq8Var.d, g2i.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = fq8Var.d;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(z ? 0 : 8);
                }
                ((ViewGroup.MarginLayoutParams) aa6Var.getLayoutParams()).topMargin = pm.M(z ? 6.0f : 10.0f);
                return fq8Var;
            case 4:
                ct8 ct8Var = (ct8) obj;
                boolean z2 = ct8Var.H;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(ct8Var.getContext());
                    frameLayout.setBackground(new vk7(false, -14602694, -13935795, -14395293, -14203560));
                    ImageView imageView2 = new ImageView(ct8Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(R.drawable.screencast_big);
                    frameLayout.addView(imageView2, g2i.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(ct8Var.getContext());
                    textView4.setText(rf6.M0(2131742631, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(pm.M(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(pm.o());
                    frameLayout.addView(textView4, g2i.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(ct8Var.getContext());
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
                erfVar.addView(imageView, 0);
                return imageView;
            default:
                kxe kxeVar = (kxe) obj;
                View view = i == 0 ? kxeVar.y0 : kxeVar.r0;
                erfVar.addView(view);
                return view;
        }
    }

    @Override // y08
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

    @Override // y08
    public final void h(int i) {
        switch (this.c) {
            case 2:
                pv5 pv5Var = (pv5) this.d;
                pv5Var.e.setCurrentPage(i);
                pv5Var.L = i;
                break;
        }
    }

    private final void j(int i) {
    }

    private final void k(int i) {
    }
}
