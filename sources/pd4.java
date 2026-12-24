// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class pd4 extends xkc {
    static {
        xkc.h(new pd4());
    }

    public static ykc i(qd4 qd4Var) {
        ykc M = ykc.M(pd4.class);
        M.H = qd4Var;
        StringBuilder sb = new StringBuilder(qd4Var.b);
        sb.append('|');
        sb.append(qd4Var.d);
        sb.append('|');
        sb.append((CharSequence) qd4Var.c);
        sb.append("|null|");
        sb.append(qd4Var.g);
        sb.append('|');
        sb.append(qd4Var.h != null);
        ArrayList arrayList = qd4Var.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            od4 od4Var = (od4) obj;
            sb.append('|');
            sb.append(od4Var.a);
            sb.append(qd4Var.j.contains(od4Var.a) ? '+' : '-');
        }
        ArrayList arrayList2 = qd4Var.l;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            sb.append('|');
            sb.append((CharSequence) ((md4) obj2).a);
            sb.append(true);
        }
        sb.append('|');
        sb.append(qd4Var.m != null);
        M.I = sb.toString();
        return M;
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        Boolean bool;
        sd4 sd4Var = (sd4) view;
        qd4 qd4Var = (qd4) ykcVar.H;
        View view2 = sd4.P;
        qd4 qd4Var2 = sd4Var.L;
        byte b = 0;
        boolean z2 = qd4Var2 != null && qd4Var2.a.equals(qd4Var.a);
        boolean z3 = z2 && !TextUtils.equals(sd4Var.M, qd4Var.b);
        if (!z2 || (qd4Var.m == null && (sd4Var.G < 1.0f || sd4Var.J != null))) {
            ValueAnimator valueAnimator = sd4Var.J;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                sd4Var.J.cancel();
                sd4Var.J = null;
            }
            if (sd4Var.G < 1.0f) {
                sd4Var.G = 1.0f;
                for (int i = 0; i < sd4Var.getChildCount(); i++) {
                    sd4Var.getChildAt(i).setAlpha(1.0f);
                }
                sd4Var.requestLayout();
            }
            ValueAnimator valueAnimator2 = sd4Var.K;
            if (valueAnimator2 != null) {
                valueAnimator2.end();
            }
            for (int i2 = 0; i2 < sd4Var.getChildCount(); i2++) {
                sd4Var.getChildAt(i2).setAlpha(1.0f);
                sd4Var.getChildAt(i2).setTranslationY(0.0f);
            }
        }
        sd4Var.L = qd4Var;
        byte b2 = 13;
        if (z3) {
            sd4Var.M = qd4Var.b;
            nz3 nz3Var = new nz3(sd4Var, b2);
            if (!sd4Var.isAttachedToWindow() || sd4Var.getHeight() == 0) {
                ValueAnimator valueAnimator3 = sd4Var.K;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                nz3Var.run();
            } else {
                ValueAnimator valueAnimator4 = sd4Var.K;
                if (valueAnimator4 != null) {
                    valueAnimator4.removeAllListeners();
                    sd4Var.K.cancel();
                }
                int height = sd4Var.getHeight();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                sd4Var.K = ofFloat;
                ofFloat.addUpdateListener(new kd4(sd4Var, b));
                ofFloat.addListener(new ld4(sd4Var, height, nz3Var, b));
                ofFloat.setDuration(130L);
                ofFloat.setInterpolator(a73.g);
                ofFloat.start();
            }
        } else if (!z2 || sd4Var.M == null) {
            sd4Var.M = qd4Var.b;
            sd4Var.a(qd4Var);
        } else {
            TextView textView = sd4Var.c;
            ArrayList arrayList = sd4Var.e;
            ArrayList arrayList2 = qd4Var.i;
            ArrayList arrayList3 = qd4Var.l;
            int size = arrayList2.size();
            ArrayList arrayList4 = sd4Var.d;
            boolean z4 = size == arrayList4.size() && arrayList3.size() == arrayList.size();
            int i3 = 0;
            while (true) {
                if (!z4) {
                    HashSet hashSet = new HashSet();
                    int size2 = arrayList4.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj = arrayList4.get(i4);
                        i4++;
                        nd4 nd4Var = (nd4) obj;
                        if (nd4Var.getTag() instanceof String) {
                            hashSet.add((String) nd4Var.getTag());
                        }
                    }
                    int height2 = sd4Var.getHeight();
                    sd4Var.a(qd4Var);
                    if (sd4Var.isAttachedToWindow() && height2 > 0 && sd4Var.J == null) {
                        int size3 = arrayList4.size();
                        int i5 = 0;
                        while (i5 < size3) {
                            Object obj2 = arrayList4.get(i5);
                            i5++;
                            nd4 nd4Var2 = (nd4) obj2;
                            if (!hashSet.contains(nd4Var2.getTag())) {
                                nd4Var2.setAlpha(0.0f);
                            }
                        }
                        ValueAnimator valueAnimator5 = sd4Var.K;
                        if (valueAnimator5 != null) {
                            valueAnimator5.cancel();
                        }
                        sd4Var.H = height2;
                        sd4Var.I = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        sd4Var.K = ofFloat2;
                        ofFloat2.addUpdateListener(new fl(sd4Var, hashSet, (byte) 16));
                        ofFloat2.addListener(new zi2(sd4Var, (byte) 25));
                        ofFloat2.setDuration(320L);
                        ofFloat2.setInterpolator(a73.h);
                        ofFloat2.start();
                    }
                } else if (i3 < arrayList4.size()) {
                    z4 = TextUtils.equals((String) ((nd4) arrayList4.get(i3)).getTag(), ((od4) arrayList2.get(i3)).a) && TextUtils.equals(((nd4) arrayList4.get(i3)).getText().toString(), ((od4) arrayList2.get(i3)).b.toString());
                    i3++;
                } else {
                    if (!TextUtils.equals(textView.getText(), qd4Var.c)) {
                        String str = qd4Var.c;
                        textView.animate().cancel();
                        textView.animate().alpha(0.0f).setDuration(125L).withEndAction(new z24(sd4Var, str, (byte) 13)).start();
                    }
                    View view3 = sd4Var.h;
                    if ((view3 instanceof dd4) && (bool = qd4Var.f) != null) {
                        dd4 dd4Var = (dd4) view3;
                        boolean booleanValue = bool.booleanValue();
                        if (booleanValue != dd4Var.a) {
                            long uptimeMillis = SystemClock.uptimeMillis();
                            if (dd4Var.isAttachedToWindow()) {
                                dd4Var.b = dd4Var.a;
                                dd4Var.c = dd4Var.s;
                                dd4Var.d = uptimeMillis;
                            } else {
                                dd4Var.d = -1L;
                            }
                            dd4Var.a = booleanValue;
                            dd4Var.s = uptimeMillis;
                            dd4Var.invalidate();
                        }
                    }
                    sd4Var.setSubtitle(null);
                    sd4Var.setClose(qd4Var.h);
                    for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                        ((nd4) arrayList4.get(i6)).a(qd4Var.j.contains(((od4) arrayList2.get(i6)).a), true);
                    }
                    for (int i7 = 0; i7 < arrayList.size(); i7++) {
                        rd4 rd4Var = (rd4) arrayList.get(i7);
                        md4 md4Var = (md4) arrayList3.get(i7);
                        if (!TextUtils.equals(rd4Var.getText(), md4Var.a)) {
                            rd4Var.setText(md4Var.a);
                        }
                        rd4Var.setEnabled(true);
                    }
                }
            }
        }
        Runnable runnable = qd4Var.m;
        if (runnable == null || sd4Var.J != null) {
            return;
        }
        if (!sd4Var.isAttachedToWindow() || sd4Var.getHeight() == 0) {
            runnable.run();
            return;
        }
        z24 z24Var = new z24(new boolean[1], runnable, (byte) 14);
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        sd4Var.J = ofFloat3;
        ofFloat3.addUpdateListener(new fl(sd4Var, z24Var, (byte) 17));
        sd4Var.J.addListener(new zi2(z24Var, (byte) 23));
        sd4Var.J.setDuration(380L);
        sd4Var.J.setInterpolator(a73.h);
        sd4Var.J.start();
    }

    @Override // xkc
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        return TextUtils.equals((String) ykcVar.I, (String) ykcVar2.I);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new sd4(i, k0cVar, context);
    }

    @Override // xkc
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        return ((qd4) ykcVar.H).a.equals(((qd4) ykcVar2.H).a);
    }

    @Override // xkc
    public final boolean f() {
        return false;
    }
}
