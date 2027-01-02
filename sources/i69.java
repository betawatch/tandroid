// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class i69 extends LinearLayout {
    public final ArrayList a;
    public final h69 b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final x76 e;

    public i69(Context context) {
        super(context);
        this.a = new ArrayList();
        setOrientation(1);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        this.d = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout.addView(frameLayout2, f2i.d(-1, 70.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        eg8 eg8Var = new eg8(context, (byte) 7);
        ImageView imageView = new ImageView(eg8Var.getContext());
        imageView.setImageResource(R.drawable.msg_arrow_avatar);
        fwe.s(imageView, eve.y6, null, PorterDuff.Mode.SRC_ATOP);
        eg8Var.addView(imageView);
        frameLayout.addView(eg8Var, f2i.e(24, 24, 17));
        h69 h69Var = new h69(context);
        this.b = h69Var;
        h69Var.setLayerType(2, null);
        frameLayout.addView(h69Var, f2i.e(70, 70, 17));
        addView(frameLayout, f2i.k(0.0f, 15.0f, 0.0f, 0.0f, -1, 70));
        TextView textView = new TextView(context);
        textView.setTypeface(pm.o());
        textView.setText(md6.M0(2131753276, null));
        textView.setTextSize(1, 20.0f);
        fwe.X(textView, eve.A6, null);
        addView(textView, f2i.t(-2, -2, 1, 0, 15, 0, 7));
        x76 x76Var = new x76(getContext(), null);
        this.e = x76Var;
        x76Var.setTextSize(1, 14.0f);
        x76Var.setGravity(1);
        fwe.X(x76Var, eve.d5, null);
        x76Var.setLineSpacing(x76Var.getLineSpacingExtra(), x76Var.getLineSpacingMultiplier() * 1.1f);
        addView(x76Var, f2i.t(-2, -2, 1, 28, 0, 28, 18));
    }

    public final void a(jlb jlbVar, ArrayList arrayList) {
        ArrayList arrayList2;
        FrameLayout frameLayout;
        h69 h69Var;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList3.add(rd7.w1(yhf.w0).O0(Long.valueOf(-pth.n(((vhc) obj).peer))));
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        q33 q33Var = q33.f;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (true) {
            arrayList2 = this.a;
            if (i3 >= size2) {
                break;
            }
            Object obj2 = arrayList3.get(i3);
            i3++;
            jlb jlbVar2 = (jlb) obj2;
            if (!arrayList2.contains(jlbVar2)) {
                arrayList5.add(jlbVar2);
            }
        }
        int size3 = arrayList2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            jlb jlbVar3 = (jlb) obj3;
            if (!arrayList3.contains(jlbVar3)) {
                arrayList4.add(jlbVar3);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        int i5 = 0;
        while (true) {
            frameLayout = this.d;
            if (i5 >= frameLayout.getChildCount()) {
                break;
            }
            h69 h69Var2 = (h69) frameLayout.getChildAt(i5);
            if (h69Var2.getTag() == null) {
                arrayList6.add(h69Var2);
            }
            i5++;
        }
        int size4 = arrayList5.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj4 = arrayList5.get(i6);
            i6++;
            jlb jlbVar4 = (jlb) obj4;
            h69 h69Var3 = new h69(getContext());
            h69Var3.setLayerType(2, null);
            h69Var3.d = jlbVar4;
            md0 md0Var = h69Var3.e;
            md0Var.o(jlbVar4);
            h69Var3.a.h(jlbVar4, md0Var);
            int size5 = arrayList6.size();
            frameLayout.addView(h69Var3, i, f2i.e(70, 70, 17));
            h69Var3.setTranslationX(pm.M(23.0f) * (-size5));
            h69Var3.setAlpha(0.0f);
            h69Var3.setScaleX(0.1f);
            h69Var3.setScaleY(0.1f);
            ArrayList arrayList7 = arrayList5;
            h69Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setInterpolator(q33Var).setDuration(200L).start();
            if (size5 == 0) {
                rw rwVar = h69Var3.b;
                rwVar.setScaleY(1.0f);
                rwVar.setScaleX(1.0f);
                rwVar.setAlpha(1.0f);
            }
            arrayList5 = arrayList7;
            i = 0;
        }
        ArrayList arrayList8 = arrayList5;
        int size6 = arrayList4.size();
        int i7 = 0;
        while (true) {
            int i8 = 1;
            if (i7 >= size6) {
                break;
            }
            Object obj5 = arrayList4.get(i7);
            i7++;
            jlb jlbVar5 = (jlb) obj5;
            int size7 = arrayList6.size();
            int i9 = 0;
            while (true) {
                if (i9 >= size7) {
                    h69Var = null;
                    break;
                }
                Object obj6 = arrayList6.get(i9);
                i9++;
                h69Var = (h69) obj6;
                if (h69Var.d == jlbVar5) {
                    break;
                }
            }
            if (h69Var != null) {
                h69Var.setTag("REMOVED");
                h69Var.animate().alpha(0.0f).translationXBy(pm.M(23.0f)).scaleX(0.1f).scaleY(0.1f).setInterpolator(q33Var).setDuration(200L).setListener(new t38((Object) this, (Object) h69Var, (byte) 8)).start();
                int size8 = arrayList6.size();
                int i10 = 0;
                int i11 = 0;
                while (i11 < size8) {
                    Object obj7 = arrayList6.get(i11);
                    i11++;
                    h69 h69Var4 = (h69) obj7;
                    int size9 = arrayList6.size() - 1;
                    if (h69Var4 != h69Var) {
                        i10++;
                        ViewPropertyAnimator interpolator = h69Var4.animate().translationX((-(size9 - i10)) * pm.M(23.0f)).setInterpolator(q33Var);
                        frameLayout3 = frameLayout;
                        interpolator.setDuration(200L).start();
                    } else {
                        frameLayout3 = frameLayout;
                    }
                    frameLayout = frameLayout3;
                    i8 = 1;
                }
                frameLayout2 = frameLayout;
                if (b50.g(i8, arrayList6) == h69Var && arrayList6.size() > i8) {
                    ((h69) b50.g(2, arrayList6)).b.setScaleY(0.1f);
                    ((h69) arrayList6.get(arrayList6.size() - 2)).b.setScaleX(0.1f);
                    ((h69) arrayList6.get(arrayList6.size() - 2)).b.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(200L).setInterpolator(q33Var).start();
                }
            } else {
                frameLayout2 = frameLayout;
            }
            frameLayout = frameLayout2;
        }
        FrameLayout frameLayout4 = frameLayout;
        h69 h69Var5 = this.b;
        if (h69Var5.d == null) {
            h69Var5.d = jlbVar;
            md0 md0Var2 = h69Var5.e;
            md0Var2.o(jlbVar);
            h69Var5.a.h(jlbVar, md0Var2);
        }
        arrayList2.removeAll(arrayList4);
        arrayList2.addAll(arrayList8);
        FrameLayout frameLayout5 = this.c;
        frameLayout5.animate().cancel();
        if (arrayList2.isEmpty() || arrayList2.size() == 1) {
            frameLayout5.animate().setInterpolator(q33Var).translationX(0.0f).setDuration(200L).start();
        } else {
            frameLayout5.animate().setInterpolator(q33Var).translationX(pm.M(11.5f) * (arrayList2.size() - 1)).setDuration(200L).start();
        }
        h69Var5.animate().cancel();
        frameLayout4.animate().cancel();
        if (arrayList2.isEmpty()) {
            frameLayout4.animate().setInterpolator(q33Var).translationX(0.0f).setDuration(200L).start();
            h69Var5.animate().setInterpolator(q33Var).translationX(0.0f).setDuration(200L).start();
        } else {
            frameLayout4.animate().setInterpolator(q33Var).translationX(-pm.M(48.0f)).setDuration(200L).start();
            h69Var5.animate().setInterpolator(q33Var).translationX(pm.M(48.0f)).setDuration(200L).start();
        }
    }
}
