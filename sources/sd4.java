// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class sd4 extends hic {
    static {
        hic.h(new sd4());
    }

    public static iic i(td4 td4Var) {
        iic M = iic.M(sd4.class);
        M.H = td4Var;
        StringBuilder sb = new StringBuilder(td4Var.b);
        sb.append('|');
        sb.append(td4Var.d);
        sb.append('|');
        sb.append((CharSequence) td4Var.c);
        sb.append("|null|");
        sb.append(td4Var.g);
        sb.append('|');
        sb.append(td4Var.h != null);
        ArrayList arrayList = td4Var.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            rd4 rd4Var = (rd4) obj;
            sb.append('|');
            sb.append(rd4Var.a);
            sb.append(td4Var.j.contains(rd4Var.a) ? '+' : '-');
        }
        ArrayList arrayList2 = td4Var.l;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            sb.append('|');
            sb.append((CharSequence) ((pd4) obj2).a);
            sb.append(true);
        }
        sb.append('|');
        sb.append(td4Var.m != null);
        M.I = sb.toString();
        return M;
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        Boolean bool;
        vd4 vd4Var = (vd4) view;
        td4 td4Var = (td4) iicVar.H;
        View view2 = vd4.P;
        td4 td4Var2 = vd4Var.L;
        byte b = 0;
        boolean z2 = td4Var2 != null && td4Var2.a.equals(td4Var.a);
        boolean z3 = z2 && !TextUtils.equals(vd4Var.M, td4Var.b);
        if (!z2 || (td4Var.m == null && (vd4Var.G < 1.0f || vd4Var.J != null))) {
            ValueAnimator valueAnimator = vd4Var.J;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                vd4Var.J.cancel();
                vd4Var.J = null;
            }
            if (vd4Var.G < 1.0f) {
                vd4Var.G = 1.0f;
                for (int i = 0; i < vd4Var.getChildCount(); i++) {
                    vd4Var.getChildAt(i).setAlpha(1.0f);
                }
                vd4Var.requestLayout();
            }
            ValueAnimator valueAnimator2 = vd4Var.K;
            if (valueAnimator2 != null) {
                valueAnimator2.end();
            }
            for (int i2 = 0; i2 < vd4Var.getChildCount(); i2++) {
                vd4Var.getChildAt(i2).setAlpha(1.0f);
                vd4Var.getChildAt(i2).setTranslationY(0.0f);
            }
        }
        vd4Var.L = td4Var;
        if (z3) {
            vd4Var.M = td4Var.b;
            wy3 wy3Var = new wy3(vd4Var, (byte) 15);
            if (!vd4Var.isAttachedToWindow() || vd4Var.getHeight() == 0) {
                ValueAnimator valueAnimator3 = vd4Var.K;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                wy3Var.run();
            } else {
                ValueAnimator valueAnimator4 = vd4Var.K;
                if (valueAnimator4 != null) {
                    valueAnimator4.removeAllListeners();
                    vd4Var.K.cancel();
                }
                int height = vd4Var.getHeight();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                vd4Var.K = ofFloat;
                ofFloat.addUpdateListener(new nd4(vd4Var, b));
                ofFloat.addListener(new od4(vd4Var, height, wy3Var, b));
                ofFloat.setDuration(130L);
                ofFloat.setInterpolator(f73.g);
                ofFloat.start();
            }
        } else if (!z2 || vd4Var.M == null) {
            vd4Var.M = td4Var.b;
            vd4Var.a(td4Var);
        } else {
            TextView textView = vd4Var.c;
            ArrayList arrayList = vd4Var.e;
            ArrayList arrayList2 = td4Var.i;
            ArrayList arrayList3 = td4Var.l;
            int size = arrayList2.size();
            ArrayList arrayList4 = vd4Var.d;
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
                        qd4 qd4Var = (qd4) obj;
                        if (qd4Var.getTag() instanceof String) {
                            hashSet.add((String) qd4Var.getTag());
                        }
                    }
                    int height2 = vd4Var.getHeight();
                    vd4Var.a(td4Var);
                    if (vd4Var.isAttachedToWindow() && height2 > 0 && vd4Var.J == null) {
                        int size3 = arrayList4.size();
                        int i5 = 0;
                        while (i5 < size3) {
                            Object obj2 = arrayList4.get(i5);
                            i5++;
                            qd4 qd4Var2 = (qd4) obj2;
                            if (!hashSet.contains(qd4Var2.getTag())) {
                                qd4Var2.setAlpha(0.0f);
                            }
                        }
                        ValueAnimator valueAnimator5 = vd4Var.K;
                        if (valueAnimator5 != null) {
                            valueAnimator5.cancel();
                        }
                        vd4Var.H = height2;
                        vd4Var.I = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        vd4Var.K = ofFloat2;
                        ofFloat2.addUpdateListener(new fl(vd4Var, hashSet, (byte) 16));
                        ofFloat2.addListener(new zi2(vd4Var, (byte) 25));
                        ofFloat2.setDuration(320L);
                        ofFloat2.setInterpolator(f73.h);
                        ofFloat2.start();
                    }
                } else if (i3 < arrayList4.size()) {
                    z4 = TextUtils.equals((String) ((qd4) arrayList4.get(i3)).getTag(), ((rd4) arrayList2.get(i3)).a) && TextUtils.equals(((qd4) arrayList4.get(i3)).getText().toString(), ((rd4) arrayList2.get(i3)).b.toString());
                    i3++;
                } else {
                    if (!TextUtils.equals(textView.getText(), td4Var.c)) {
                        String str = td4Var.c;
                        textView.animate().cancel();
                        textView.animate().alpha(0.0f).setDuration(125L).withEndAction(new a34(vd4Var, str, (byte) 13)).start();
                    }
                    View view3 = vd4Var.h;
                    if ((view3 instanceof gd4) && (bool = td4Var.f) != null) {
                        gd4 gd4Var = (gd4) view3;
                        boolean booleanValue = bool.booleanValue();
                        if (booleanValue != gd4Var.a) {
                            long uptimeMillis = SystemClock.uptimeMillis();
                            if (gd4Var.isAttachedToWindow()) {
                                gd4Var.b = gd4Var.a;
                                gd4Var.c = gd4Var.s;
                                gd4Var.d = uptimeMillis;
                            } else {
                                gd4Var.d = -1L;
                            }
                            gd4Var.a = booleanValue;
                            gd4Var.s = uptimeMillis;
                            gd4Var.invalidate();
                        }
                    }
                    vd4Var.setSubtitle(null);
                    vd4Var.setClose(td4Var.h);
                    for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                        ((qd4) arrayList4.get(i6)).a(td4Var.j.contains(((rd4) arrayList2.get(i6)).a), true);
                    }
                    for (int i7 = 0; i7 < arrayList.size(); i7++) {
                        ud4 ud4Var = (ud4) arrayList.get(i7);
                        pd4 pd4Var = (pd4) arrayList3.get(i7);
                        if (!TextUtils.equals(ud4Var.getText(), pd4Var.a)) {
                            ud4Var.setText(pd4Var.a);
                        }
                        ud4Var.setEnabled(true);
                    }
                }
            }
        }
        Runnable runnable = td4Var.m;
        if (runnable == null || vd4Var.J != null) {
            return;
        }
        if (!vd4Var.isAttachedToWindow() || vd4Var.getHeight() == 0) {
            runnable.run();
            return;
        }
        a34 a34Var = new a34(new boolean[1], runnable, (byte) 14);
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        vd4Var.J = ofFloat3;
        ofFloat3.addUpdateListener(new fl(vd4Var, a34Var, (byte) 17));
        vd4Var.J.addListener(new zi2(a34Var, (byte) 23));
        vd4Var.J.setDuration(380L);
        vd4Var.J.setInterpolator(f73.h);
        vd4Var.J.start();
    }

    @Override // hic
    public final boolean c(iic iicVar, iic iicVar2) {
        return TextUtils.equals((String) iicVar.I, (String) iicVar2.I);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new vd4(i, aybVar, context);
    }

    @Override // hic
    public final boolean e(iic iicVar, iic iicVar2) {
        return ((td4) iicVar.H).a.equals(((td4) iicVar2.H).a);
    }

    @Override // hic
    public final boolean f() {
        return false;
    }
}
