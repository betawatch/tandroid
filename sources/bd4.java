// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bd4 extends fgc {
    static {
        fgc.h(new bd4());
    }

    public static ggc i(cd4 cd4Var) {
        ggc L = ggc.L(bd4.class);
        L.H = cd4Var;
        StringBuilder sb = new StringBuilder(cd4Var.b);
        sb.append('|');
        sb.append(cd4Var.d);
        sb.append('|');
        sb.append((CharSequence) cd4Var.c);
        sb.append("|null|");
        sb.append(cd4Var.g);
        sb.append('|');
        sb.append(cd4Var.h != null);
        ArrayList arrayList = cd4Var.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ad4 ad4Var = (ad4) obj;
            sb.append('|');
            sb.append(ad4Var.a);
            sb.append(cd4Var.j.contains(ad4Var.a) ? '+' : '-');
        }
        ArrayList arrayList2 = cd4Var.l;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            sb.append('|');
            sb.append((CharSequence) ((yc4) obj2).a);
            sb.append(true);
        }
        sb.append('|');
        sb.append(cd4Var.m != null);
        L.I = sb.toString();
        return L;
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        ArrayList arrayList;
        Boolean bool;
        ed4 ed4Var = (ed4) view;
        cd4 cd4Var = (cd4) ggcVar.H;
        View view2 = ed4.P;
        cd4 cd4Var2 = ed4Var.L;
        byte b = 0;
        boolean z2 = cd4Var2 != null && cd4Var2.a.equals(cd4Var.a);
        boolean z3 = z2 && !TextUtils.equals(ed4Var.M, cd4Var.b);
        if (!z2 || (cd4Var.m == null && (ed4Var.G < 1.0f || ed4Var.J != null))) {
            ValueAnimator valueAnimator = ed4Var.J;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ed4Var.J.cancel();
                ed4Var.J = null;
            }
            if (ed4Var.G < 1.0f) {
                ed4Var.G = 1.0f;
                for (int i = 0; i < ed4Var.getChildCount(); i++) {
                    ed4Var.getChildAt(i).setAlpha(1.0f);
                }
                ed4Var.requestLayout();
            }
            ValueAnimator valueAnimator2 = ed4Var.K;
            if (valueAnimator2 != null) {
                valueAnimator2.end();
            }
            for (int i2 = 0; i2 < ed4Var.getChildCount(); i2++) {
                ed4Var.getChildAt(i2).setAlpha(1.0f);
                ed4Var.getChildAt(i2).setTranslationY(0.0f);
            }
        }
        ed4Var.L = cd4Var;
        if (z3) {
            ed4Var.M = cd4Var.b;
            fy3 fy3Var = new fy3(ed4Var, (byte) 15);
            if (!ed4Var.isAttachedToWindow() || ed4Var.getHeight() == 0) {
                ValueAnimator valueAnimator3 = ed4Var.K;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                fy3Var.run();
            } else {
                ValueAnimator valueAnimator4 = ed4Var.K;
                if (valueAnimator4 != null) {
                    valueAnimator4.removeAllListeners();
                    ed4Var.K.cancel();
                }
                int height = ed4Var.getHeight();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ed4Var.K = ofFloat;
                ofFloat.addUpdateListener(new wc4(ed4Var, b));
                ofFloat.addListener(new xc4(ed4Var, height, fy3Var, b));
                ofFloat.setDuration(130L);
                ofFloat.setInterpolator(r63.g);
                ofFloat.start();
            }
        } else if (!z2 || ed4Var.M == null) {
            ed4Var.M = cd4Var.b;
            ed4Var.a(cd4Var);
        } else {
            TextView textView = ed4Var.c;
            ArrayList arrayList2 = ed4Var.e;
            ArrayList arrayList3 = cd4Var.i;
            ArrayList arrayList4 = cd4Var.l;
            int size = arrayList3.size();
            ArrayList arrayList5 = ed4Var.d;
            boolean z4 = size == arrayList5.size() && arrayList4.size() == arrayList2.size();
            int i3 = 0;
            while (true) {
                if (!z4) {
                    HashSet hashSet = new HashSet();
                    int size2 = arrayList5.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj = arrayList5.get(i4);
                        i4++;
                        zc4 zc4Var = (zc4) obj;
                        if (zc4Var.getTag() instanceof String) {
                            hashSet.add((String) zc4Var.getTag());
                        }
                    }
                    int height2 = ed4Var.getHeight();
                    ed4Var.a(cd4Var);
                    if (ed4Var.isAttachedToWindow() && height2 > 0 && ed4Var.J == null) {
                        int size3 = arrayList5.size();
                        int i5 = 0;
                        while (i5 < size3) {
                            Object obj2 = arrayList5.get(i5);
                            i5++;
                            zc4 zc4Var2 = (zc4) obj2;
                            if (!hashSet.contains(zc4Var2.getTag())) {
                                zc4Var2.setAlpha(0.0f);
                            }
                        }
                        ValueAnimator valueAnimator5 = ed4Var.K;
                        if (valueAnimator5 != null) {
                            valueAnimator5.cancel();
                        }
                        ed4Var.H = height2;
                        ed4Var.I = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ed4Var.K = ofFloat2;
                        ofFloat2.addUpdateListener(new el(ed4Var, hashSet, (byte) 16));
                        ofFloat2.addListener(new ni2(ed4Var, (byte) 25));
                        ofFloat2.setDuration(320L);
                        ofFloat2.setInterpolator(r63.h);
                        ofFloat2.start();
                    }
                } else if (i3 < arrayList5.size()) {
                    z4 = TextUtils.equals((String) ((zc4) arrayList5.get(i3)).getTag(), ((ad4) arrayList3.get(i3)).a) && TextUtils.equals(((zc4) arrayList5.get(i3)).getText().toString(), ((ad4) arrayList3.get(i3)).b.toString());
                    i3++;
                } else {
                    if (TextUtils.equals(textView.getText(), cd4Var.c)) {
                        arrayList = arrayList2;
                    } else {
                        String str = cd4Var.c;
                        textView.animate().cancel();
                        arrayList = arrayList2;
                        textView.animate().alpha(0.0f).setDuration(125L).withEndAction(new g04(ed4Var, str, (byte) 15)).start();
                    }
                    View view3 = ed4Var.h;
                    if ((view3 instanceof pc4) && (bool = cd4Var.f) != null) {
                        pc4 pc4Var = (pc4) view3;
                        boolean booleanValue = bool.booleanValue();
                        if (booleanValue != pc4Var.a) {
                            long uptimeMillis = SystemClock.uptimeMillis();
                            if (pc4Var.isAttachedToWindow()) {
                                pc4Var.b = pc4Var.a;
                                pc4Var.c = pc4Var.s;
                                pc4Var.d = uptimeMillis;
                            } else {
                                pc4Var.d = -1L;
                            }
                            pc4Var.a = booleanValue;
                            pc4Var.s = uptimeMillis;
                            pc4Var.invalidate();
                        }
                    }
                    ed4Var.setSubtitle(null);
                    ed4Var.setClose(cd4Var.h);
                    for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                        ((zc4) arrayList5.get(i6)).a(cd4Var.j.contains(((ad4) arrayList3.get(i6)).a), true);
                    }
                    for (int i7 = 0; i7 < arrayList.size(); i7++) {
                        dd4 dd4Var = (dd4) arrayList.get(i7);
                        yc4 yc4Var = (yc4) arrayList4.get(i7);
                        if (!TextUtils.equals(dd4Var.getText(), yc4Var.a)) {
                            dd4Var.setText(yc4Var.a);
                        }
                        dd4Var.setEnabled(true);
                    }
                }
            }
        }
        Runnable runnable = cd4Var.m;
        if (runnable == null || ed4Var.J != null) {
            return;
        }
        if (!ed4Var.isAttachedToWindow() || ed4Var.getHeight() == 0) {
            runnable.run();
            return;
        }
        g04 g04Var = new g04(new boolean[1], runnable, (byte) 16);
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ed4Var.J = ofFloat3;
        ofFloat3.addUpdateListener(new el(ed4Var, g04Var, (byte) 17));
        ed4Var.J.addListener(new ni2(g04Var, (byte) 23));
        ed4Var.J.setDuration(380L);
        ed4Var.J.setInterpolator(r63.h);
        ed4Var.J.start();
    }

    @Override // fgc
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        return TextUtils.equals((String) ggcVar.I, (String) ggcVar2.I);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new ed4(i, ewbVar, context);
    }

    @Override // fgc
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        return ((cd4) ggcVar.H).a.equals(((cd4) ggcVar2.H).a);
    }

    @Override // fgc
    public final boolean f() {
        return false;
    }
}
