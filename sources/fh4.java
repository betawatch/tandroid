// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fh4 extends yqc {
    static {
        yqc.h(new fh4());
    }

    public static zqc i(gh4 gh4Var) {
        zqc M = zqc.M(fh4.class);
        M.H = gh4Var;
        StringBuilder sb = new StringBuilder(gh4Var.b);
        sb.append('|');
        sb.append(gh4Var.d);
        sb.append('|');
        sb.append((CharSequence) gh4Var.c);
        sb.append("|null|");
        sb.append(gh4Var.g);
        sb.append('|');
        sb.append(gh4Var.h != null);
        ArrayList arrayList = gh4Var.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            eh4 eh4Var = (eh4) obj;
            sb.append('|');
            sb.append(eh4Var.a);
            sb.append(gh4Var.j.contains(eh4Var.a) ? '+' : '-');
        }
        ArrayList arrayList2 = gh4Var.l;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            sb.append('|');
            sb.append((CharSequence) ((ch4) obj2).a);
            sb.append(true);
        }
        sb.append('|');
        sb.append(gh4Var.m != null);
        M.I = sb.toString();
        return M;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x01d5 A[LOOP:1: B:84:0x01cf->B:86:0x01d5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01f7  */
    @Override // yqc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ArrayList arrayList;
        int i;
        int i2;
        Boolean bool;
        ih4 ih4Var = (ih4) view;
        gh4 gh4Var = (gh4) zqcVar.H;
        View view2 = ih4.S;
        gh4 gh4Var2 = ih4Var.O;
        byte b = 0;
        byte b2 = 1;
        boolean z2 = gh4Var2 != null && gh4Var2.a.equals(gh4Var.a);
        boolean z3 = z2 && !TextUtils.equals(ih4Var.P, gh4Var.b);
        if (!z2 || (gh4Var.m == null && (ih4Var.J < 1.0f || ih4Var.M != null))) {
            ValueAnimator valueAnimator = ih4Var.M;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ih4Var.M.cancel();
                ih4Var.M = null;
            }
            if (ih4Var.J < 1.0f) {
                ih4Var.J = 1.0f;
                for (int i3 = 0; i3 < ih4Var.getChildCount(); i3++) {
                    ih4Var.getChildAt(i3).setAlpha(1.0f);
                }
                ih4Var.requestLayout();
            }
            ValueAnimator valueAnimator2 = ih4Var.N;
            if (valueAnimator2 != null) {
                valueAnimator2.end();
            }
            for (int i4 = 0; i4 < ih4Var.getChildCount(); i4++) {
                ih4Var.getChildAt(i4).setAlpha(1.0f);
                ih4Var.getChildAt(i4).setTranslationY(0.0f);
            }
        }
        ih4Var.O = gh4Var;
        if (z3) {
            ih4Var.P = gh4Var.b;
            b24 b24Var = new b24(ih4Var, (byte) 15);
            if (!ih4Var.isAttachedToWindow() || ih4Var.getHeight() == 0) {
                ValueAnimator valueAnimator3 = ih4Var.N;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                b24Var.run();
            } else {
                ValueAnimator valueAnimator4 = ih4Var.N;
                if (valueAnimator4 != null) {
                    valueAnimator4.removeAllListeners();
                    ih4Var.N.cancel();
                }
                int height = ih4Var.getHeight();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ih4Var.N = ofFloat;
                ofFloat.addUpdateListener(new kg4(ih4Var, b2));
                ofFloat.addListener(new bh4(ih4Var, height, b24Var, b));
                ofFloat.setDuration(130L);
                ofFloat.setInterpolator(i83.g);
                ofFloat.start();
            }
        } else if (!z2 || ih4Var.P == null) {
            ih4Var.P = gh4Var.b;
            ih4Var.a(gh4Var);
        } else {
            TextView textView = ih4Var.c;
            ArrayList arrayList2 = ih4Var.e;
            ArrayList arrayList3 = gh4Var.i;
            ArrayList arrayList4 = gh4Var.l;
            int size = arrayList3.size();
            ArrayList arrayList5 = ih4Var.d;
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
                        dh4 dh4Var = (dh4) obj;
                        if (dh4Var.getTag() instanceof String) {
                            hashSet.add((String) dh4Var.getTag());
                        }
                    }
                    int height2 = ih4Var.getHeight();
                    ih4Var.a(gh4Var);
                    if (ih4Var.isAttachedToWindow() && height2 > 0 && ih4Var.M == null) {
                        int size3 = arrayList5.size();
                        int i7 = 0;
                        while (i7 < size3) {
                            Object obj2 = arrayList5.get(i7);
                            i7++;
                            dh4 dh4Var2 = (dh4) obj2;
                            if (!hashSet.contains(dh4Var2.getTag())) {
                                dh4Var2.setAlpha(0.0f);
                            }
                        }
                        ValueAnimator valueAnimator5 = ih4Var.N;
                        if (valueAnimator5 != null) {
                            valueAnimator5.cancel();
                        }
                        ih4Var.K = height2;
                        ih4Var.L = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ih4Var.N = ofFloat2;
                        ofFloat2.addUpdateListener(new gl(ih4Var, hashSet, (byte) 16));
                        ofFloat2.addListener(new bk2(ih4Var, (byte) 26));
                        ofFloat2.setDuration(320L);
                        ofFloat2.setInterpolator(i83.h);
                        ofFloat2.start();
                    }
                } else if (i5 < arrayList5.size()) {
                    z4 = TextUtils.equals((String) ((dh4) arrayList5.get(i5)).getTag(), ((eh4) arrayList3.get(i5)).a) && TextUtils.equals(((dh4) arrayList5.get(i5)).getText().toString(), ((eh4) arrayList3.get(i5)).b.toString());
                    i5++;
                } else {
                    if (!TextUtils.equals(textView.getText(), gh4Var.c)) {
                        String str = gh4Var.c;
                        textView.animate().cancel();
                        textView.animate().alpha(0.0f).setDuration(125L).withEndAction(new s34(ih4Var, str, (byte) 16)).start();
                    }
                    View view3 = ih4Var.h;
                    if ((view3 instanceof ug4) && (bool = gh4Var.f) != null) {
                        ug4 ug4Var = (ug4) view3;
                        boolean booleanValue = bool.booleanValue();
                        if (booleanValue != ug4Var.a) {
                            long uptimeMillis = SystemClock.uptimeMillis();
                            if (ug4Var.isAttachedToWindow()) {
                                ug4Var.b = ug4Var.a;
                                arrayList = arrayList3;
                                ug4Var.c = ug4Var.s;
                                ug4Var.d = uptimeMillis;
                            } else {
                                arrayList = arrayList3;
                                ug4Var.d = -1L;
                            }
                            ug4Var.a = booleanValue;
                            ug4Var.s = uptimeMillis;
                            ug4Var.invalidate();
                            ih4Var.setSubtitle(null);
                            ih4Var.setClose(gh4Var.h);
                            for (i = 0; i < arrayList5.size(); i++) {
                                ((dh4) arrayList5.get(i)).a(gh4Var.j.contains(((eh4) arrayList.get(i)).a), true);
                            }
                            for (i2 = 0; i2 < arrayList2.size(); i2++) {
                                hh4 hh4Var = (hh4) arrayList2.get(i2);
                                ch4 ch4Var = (ch4) arrayList4.get(i2);
                                if (!TextUtils.equals(hh4Var.getText(), ch4Var.a)) {
                                    hh4Var.setText(ch4Var.a);
                                }
                                hh4Var.setEnabled(true);
                            }
                        }
                    }
                    arrayList = arrayList3;
                    ih4Var.setSubtitle(null);
                    ih4Var.setClose(gh4Var.h);
                    while (i < arrayList5.size()) {
                    }
                    while (i2 < arrayList2.size()) {
                    }
                }
            }
        }
        Runnable runnable = gh4Var.m;
        if (runnable == null || ih4Var.M != null) {
            return;
        }
        if (!ih4Var.isAttachedToWindow() || ih4Var.getHeight() == 0) {
            runnable.run();
            return;
        }
        s34 s34Var = new s34(new boolean[1], runnable, (byte) 17);
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ih4Var.M = ofFloat3;
        ofFloat3.addUpdateListener(new gl(ih4Var, s34Var, (byte) 17));
        ih4Var.M.addListener(new bk2(s34Var, (byte) 24));
        ih4Var.M.setDuration(380L);
        ih4Var.M.setInterpolator(i83.h);
        ih4Var.M.start();
    }

    @Override // yqc
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        return TextUtils.equals((String) zqcVar.I, (String) zqcVar2.I);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new ih4(i, f6cVar, context);
    }

    @Override // yqc
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        return ((gh4) zqcVar.H).a.equals(((gh4) zqcVar2.H).a);
    }

    @Override // yqc
    public final boolean f() {
        return false;
    }
}
