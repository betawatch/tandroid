// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bi4 extends yae {
    static {
        yae.h(new bi4());
    }

    public static zae i(ci4 ci4Var) {
        zae M = zae.M(bi4.class);
        M.H = ci4Var;
        StringBuilder sb = new StringBuilder(ci4Var.b);
        sb.append('|');
        sb.append(ci4Var.d);
        sb.append('|');
        sb.append((CharSequence) ci4Var.c);
        sb.append("|null|");
        sb.append(ci4Var.g);
        sb.append('|');
        sb.append(ci4Var.h != null);
        ArrayList arrayList = ci4Var.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ai4 ai4Var = (ai4) obj;
            sb.append('|');
            sb.append(ai4Var.a);
            sb.append(ci4Var.j.contains(ai4Var.a) ? '+' : '-');
        }
        ArrayList arrayList2 = ci4Var.l;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            sb.append('|');
            sb.append((CharSequence) ((yh4) obj2).a);
            sb.append(true);
        }
        sb.append('|');
        sb.append(ci4Var.m != null);
        M.I = sb.toString();
        return M;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x01d6 A[LOOP:1: B:83:0x01d0->B:85:0x01d6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01f8  */
    @Override // yae
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        ArrayList arrayList;
        int i;
        int i2;
        Boolean bool;
        ei4 ei4Var = (ei4) view;
        ci4 ci4Var = (ci4) zaeVar.H;
        View view2 = ei4.S;
        ci4 ci4Var2 = ei4Var.O;
        byte b = 0;
        boolean z2 = ci4Var2 != null && ci4Var2.a.equals(ci4Var.a);
        boolean z3 = z2 && !TextUtils.equals(ei4Var.P, ci4Var.b);
        if (!z2 || (ci4Var.m == null && (ei4Var.J < 1.0f || ei4Var.M != null))) {
            ValueAnimator valueAnimator = ei4Var.M;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ei4Var.M.cancel();
                ei4Var.M = null;
            }
            if (ei4Var.J < 1.0f) {
                ei4Var.J = 1.0f;
                for (int i3 = 0; i3 < ei4Var.getChildCount(); i3++) {
                    ei4Var.getChildAt(i3).setAlpha(1.0f);
                }
                ei4Var.requestLayout();
            }
            ValueAnimator valueAnimator2 = ei4Var.N;
            if (valueAnimator2 != null) {
                valueAnimator2.end();
            }
            for (int i4 = 0; i4 < ei4Var.getChildCount(); i4++) {
                ei4Var.getChildAt(i4).setAlpha(1.0f);
                ei4Var.getChildAt(i4).setTranslationY(0.0f);
            }
        }
        ei4Var.O = ci4Var;
        byte b2 = 18;
        byte b3 = 2;
        if (z3) {
            ei4Var.P = ci4Var.b;
            f24 f24Var = new f24(ei4Var, b2);
            if (!ei4Var.isAttachedToWindow() || ei4Var.getHeight() == 0) {
                ValueAnimator valueAnimator3 = ei4Var.N;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                f24Var.run();
            } else {
                ValueAnimator valueAnimator4 = ei4Var.N;
                if (valueAnimator4 != null) {
                    valueAnimator4.removeAllListeners();
                    ei4Var.N.cancel();
                }
                int height = ei4Var.getHeight();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ei4Var.N = ofFloat;
                ofFloat.addUpdateListener(new fh4(ei4Var, b3));
                ofFloat.addListener(new xh4(ei4Var, height, f24Var, b));
                ofFloat.setDuration(130L);
                ofFloat.setInterpolator(c93.g);
                ofFloat.start();
            }
        } else if (!z2 || ei4Var.P == null) {
            ei4Var.P = ci4Var.b;
            ei4Var.a(ci4Var);
        } else {
            TextView textView = ei4Var.c;
            ArrayList arrayList2 = ei4Var.e;
            ArrayList arrayList3 = ci4Var.i;
            ArrayList arrayList4 = ci4Var.l;
            int size = arrayList3.size();
            ArrayList arrayList5 = ei4Var.d;
            boolean z4 = size == arrayList5.size() && arrayList4.size() == arrayList2.size();
            int i5 = 0;
            while (true) {
                if (!z4) {
                    HashSet hashSet = new HashSet();
                    int size2 = arrayList5.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj = arrayList5.get(i6);
                        i6++;
                        zh4 zh4Var = (zh4) obj;
                        if (zh4Var.getTag() instanceof String) {
                            hashSet.add((String) zh4Var.getTag());
                        }
                    }
                    int height2 = ei4Var.getHeight();
                    ei4Var.a(ci4Var);
                    if (ei4Var.isAttachedToWindow() && height2 > 0 && ei4Var.M == null) {
                        int size3 = arrayList5.size();
                        int i7 = 0;
                        while (i7 < size3) {
                            Object obj2 = arrayList5.get(i7);
                            i7++;
                            zh4 zh4Var2 = (zh4) obj2;
                            if (!hashSet.contains(zh4Var2.getTag())) {
                                zh4Var2.setAlpha(0.0f);
                            }
                        }
                        ValueAnimator valueAnimator5 = ei4Var.N;
                        if (valueAnimator5 != null) {
                            valueAnimator5.cancel();
                        }
                        ei4Var.K = height2;
                        ei4Var.L = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ei4Var.N = ofFloat2;
                        ofFloat2.addUpdateListener(new em(ei4Var, hashSet, (byte) 16));
                        ofFloat2.addListener(new pi2((Object) ei4Var, (byte) 28));
                        ofFloat2.setDuration(320L);
                        ofFloat2.setInterpolator(c93.h);
                        ofFloat2.start();
                    }
                } else if (i5 < arrayList5.size()) {
                    z4 = TextUtils.equals((String) ((zh4) arrayList5.get(i5)).getTag(), ((ai4) arrayList3.get(i5)).a) && TextUtils.equals(((zh4) arrayList5.get(i5)).getText().toString(), ((ai4) arrayList3.get(i5)).b.toString());
                    i5++;
                } else {
                    if (!TextUtils.equals(textView.getText(), ci4Var.c)) {
                        String str = ci4Var.c;
                        textView.animate().cancel();
                        textView.animate().alpha(0.0f).setDuration(125L).withEndAction(new d34(ei4Var, str, (byte) 17)).start();
                    }
                    View view3 = ei4Var.h;
                    if ((view3 instanceof qh4) && (bool = ci4Var.f) != null) {
                        qh4 qh4Var = (qh4) view3;
                        boolean booleanValue = bool.booleanValue();
                        if (booleanValue != qh4Var.a) {
                            long uptimeMillis = SystemClock.uptimeMillis();
                            if (qh4Var.isAttachedToWindow()) {
                                qh4Var.b = qh4Var.a;
                                arrayList = arrayList2;
                                qh4Var.c = qh4Var.s;
                                qh4Var.d = uptimeMillis;
                            } else {
                                arrayList = arrayList2;
                                qh4Var.d = -1L;
                            }
                            qh4Var.a = booleanValue;
                            qh4Var.s = uptimeMillis;
                            qh4Var.invalidate();
                            ei4Var.setSubtitle(null);
                            ei4Var.setClose(ci4Var.h);
                            for (i = 0; i < arrayList5.size(); i++) {
                                ((zh4) arrayList5.get(i)).a(ci4Var.j.contains(((ai4) arrayList3.get(i)).a), true);
                            }
                            for (i2 = 0; i2 < arrayList.size(); i2++) {
                                di4 di4Var = (di4) arrayList.get(i2);
                                yh4 yh4Var = (yh4) arrayList4.get(i2);
                                if (!TextUtils.equals(di4Var.getText(), yh4Var.a)) {
                                    di4Var.setText(yh4Var.a);
                                }
                                di4Var.setEnabled(true);
                            }
                        }
                    }
                    arrayList = arrayList2;
                    ei4Var.setSubtitle(null);
                    ei4Var.setClose(ci4Var.h);
                    while (i < arrayList5.size()) {
                    }
                    while (i2 < arrayList.size()) {
                    }
                }
            }
        }
        Runnable runnable = ci4Var.m;
        if (runnable == null || ei4Var.M != null) {
            return;
        }
        if (!ei4Var.isAttachedToWindow() || ei4Var.getHeight() == 0) {
            runnable.run();
            return;
        }
        d34 d34Var = new d34(new boolean[1], runnable, (byte) 18);
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ei4Var.M = ofFloat3;
        ofFloat3.addUpdateListener(new em(ei4Var, d34Var, (byte) 17));
        ei4Var.M.addListener(new pi2((Object) d34Var, (byte) 26));
        ei4Var.M.setDuration(380L);
        ei4Var.M.setInterpolator(c93.h);
        ei4Var.M.start();
    }

    @Override // yae
    public final boolean c(zae zaeVar, zae zaeVar2) {
        return TextUtils.equals((String) zaeVar.I, (String) zaeVar2.I);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new ei4(i, bqdVar, context);
    }

    @Override // yae
    public final boolean e(zae zaeVar, zae zaeVar2) {
        return ((ci4) zaeVar.H).a.equals(((ci4) zaeVar2.H).a);
    }

    @Override // yae
    public final boolean f() {
        return false;
    }
}
