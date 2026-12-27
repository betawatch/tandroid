// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ci4 extends kce {
    static {
        kce.h(new ci4());
    }

    public static lce i(di4 di4Var) {
        lce M = lce.M(ci4.class);
        M.H = di4Var;
        StringBuilder sb = new StringBuilder(di4Var.b);
        sb.append('|');
        sb.append(di4Var.d);
        sb.append('|');
        sb.append((CharSequence) di4Var.c);
        sb.append("|null|");
        sb.append(di4Var.g);
        sb.append('|');
        sb.append(di4Var.h != null);
        ArrayList arrayList = di4Var.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            bi4 bi4Var = (bi4) obj;
            sb.append('|');
            sb.append(bi4Var.a);
            sb.append(di4Var.j.contains(bi4Var.a) ? '+' : '-');
        }
        ArrayList arrayList2 = di4Var.l;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            sb.append('|');
            sb.append((CharSequence) ((zh4) obj2).a);
            sb.append(true);
        }
        sb.append('|');
        sb.append(di4Var.m != null);
        M.I = sb.toString();
        return M;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x01d6 A[LOOP:1: B:83:0x01d0->B:85:0x01d6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01f8  */
    @Override // kce
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ArrayList arrayList;
        int i;
        int i2;
        Boolean bool;
        fi4 fi4Var = (fi4) view;
        di4 di4Var = (di4) lceVar.H;
        View view2 = fi4.S;
        di4 di4Var2 = fi4Var.O;
        byte b = 0;
        boolean z2 = di4Var2 != null && di4Var2.a.equals(di4Var.a);
        boolean z3 = z2 && !TextUtils.equals(fi4Var.P, di4Var.b);
        if (!z2 || (di4Var.m == null && (fi4Var.J < 1.0f || fi4Var.M != null))) {
            ValueAnimator valueAnimator = fi4Var.M;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                fi4Var.M.cancel();
                fi4Var.M = null;
            }
            if (fi4Var.J < 1.0f) {
                fi4Var.J = 1.0f;
                for (int i3 = 0; i3 < fi4Var.getChildCount(); i3++) {
                    fi4Var.getChildAt(i3).setAlpha(1.0f);
                }
                fi4Var.requestLayout();
            }
            ValueAnimator valueAnimator2 = fi4Var.N;
            if (valueAnimator2 != null) {
                valueAnimator2.end();
            }
            for (int i4 = 0; i4 < fi4Var.getChildCount(); i4++) {
                fi4Var.getChildAt(i4).setAlpha(1.0f);
                fi4Var.getChildAt(i4).setTranslationY(0.0f);
            }
        }
        fi4Var.O = di4Var;
        byte b2 = 18;
        byte b3 = 2;
        if (z3) {
            fi4Var.P = di4Var.b;
            g24 g24Var = new g24(fi4Var, b2);
            if (!fi4Var.isAttachedToWindow() || fi4Var.getHeight() == 0) {
                ValueAnimator valueAnimator3 = fi4Var.N;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                g24Var.run();
            } else {
                ValueAnimator valueAnimator4 = fi4Var.N;
                if (valueAnimator4 != null) {
                    valueAnimator4.removeAllListeners();
                    fi4Var.N.cancel();
                }
                int height = fi4Var.getHeight();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                fi4Var.N = ofFloat;
                ofFloat.addUpdateListener(new gh4(fi4Var, b3));
                ofFloat.addListener(new yh4(fi4Var, height, g24Var, b));
                ofFloat.setDuration(130L);
                ofFloat.setInterpolator(d93.g);
                ofFloat.start();
            }
        } else if (!z2 || fi4Var.P == null) {
            fi4Var.P = di4Var.b;
            fi4Var.a(di4Var);
        } else {
            TextView textView = fi4Var.c;
            ArrayList arrayList2 = fi4Var.e;
            ArrayList arrayList3 = di4Var.i;
            ArrayList arrayList4 = di4Var.l;
            int size = arrayList3.size();
            ArrayList arrayList5 = fi4Var.d;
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
                        ai4 ai4Var = (ai4) obj;
                        if (ai4Var.getTag() instanceof String) {
                            hashSet.add((String) ai4Var.getTag());
                        }
                    }
                    int height2 = fi4Var.getHeight();
                    fi4Var.a(di4Var);
                    if (fi4Var.isAttachedToWindow() && height2 > 0 && fi4Var.M == null) {
                        int size3 = arrayList5.size();
                        int i7 = 0;
                        while (i7 < size3) {
                            Object obj2 = arrayList5.get(i7);
                            i7++;
                            ai4 ai4Var2 = (ai4) obj2;
                            if (!hashSet.contains(ai4Var2.getTag())) {
                                ai4Var2.setAlpha(0.0f);
                            }
                        }
                        ValueAnimator valueAnimator5 = fi4Var.N;
                        if (valueAnimator5 != null) {
                            valueAnimator5.cancel();
                        }
                        fi4Var.K = height2;
                        fi4Var.L = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        fi4Var.N = ofFloat2;
                        ofFloat2.addUpdateListener(new em(fi4Var, hashSet, (byte) 16));
                        ofFloat2.addListener(new qi2((Object) fi4Var, (byte) 28));
                        ofFloat2.setDuration(320L);
                        ofFloat2.setInterpolator(d93.h);
                        ofFloat2.start();
                    }
                } else if (i5 < arrayList5.size()) {
                    z4 = TextUtils.equals((String) ((ai4) arrayList5.get(i5)).getTag(), ((bi4) arrayList3.get(i5)).a) && TextUtils.equals(((ai4) arrayList5.get(i5)).getText().toString(), ((bi4) arrayList3.get(i5)).b.toString());
                    i5++;
                } else {
                    if (!TextUtils.equals(textView.getText(), di4Var.c)) {
                        String str = di4Var.c;
                        textView.animate().cancel();
                        textView.animate().alpha(0.0f).setDuration(125L).withEndAction(new e34(fi4Var, str, (byte) 17)).start();
                    }
                    View view3 = fi4Var.h;
                    if ((view3 instanceof rh4) && (bool = di4Var.f) != null) {
                        rh4 rh4Var = (rh4) view3;
                        boolean booleanValue = bool.booleanValue();
                        if (booleanValue != rh4Var.a) {
                            long uptimeMillis = SystemClock.uptimeMillis();
                            if (rh4Var.isAttachedToWindow()) {
                                rh4Var.b = rh4Var.a;
                                arrayList = arrayList2;
                                rh4Var.c = rh4Var.s;
                                rh4Var.d = uptimeMillis;
                            } else {
                                arrayList = arrayList2;
                                rh4Var.d = -1L;
                            }
                            rh4Var.a = booleanValue;
                            rh4Var.s = uptimeMillis;
                            rh4Var.invalidate();
                            fi4Var.setSubtitle(null);
                            fi4Var.setClose(di4Var.h);
                            for (i = 0; i < arrayList5.size(); i++) {
                                ((ai4) arrayList5.get(i)).a(di4Var.j.contains(((bi4) arrayList3.get(i)).a), true);
                            }
                            for (i2 = 0; i2 < arrayList.size(); i2++) {
                                ei4 ei4Var = (ei4) arrayList.get(i2);
                                zh4 zh4Var = (zh4) arrayList4.get(i2);
                                if (!TextUtils.equals(ei4Var.getText(), zh4Var.a)) {
                                    ei4Var.setText(zh4Var.a);
                                }
                                ei4Var.setEnabled(true);
                            }
                        }
                    }
                    arrayList = arrayList2;
                    fi4Var.setSubtitle(null);
                    fi4Var.setClose(di4Var.h);
                    while (i < arrayList5.size()) {
                    }
                    while (i2 < arrayList.size()) {
                    }
                }
            }
        }
        Runnable runnable = di4Var.m;
        if (runnable == null || fi4Var.M != null) {
            return;
        }
        if (!fi4Var.isAttachedToWindow() || fi4Var.getHeight() == 0) {
            runnable.run();
            return;
        }
        e34 e34Var = new e34(new boolean[1], runnable, (byte) 18);
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        fi4Var.M = ofFloat3;
        ofFloat3.addUpdateListener(new em(fi4Var, e34Var, (byte) 17));
        fi4Var.M.addListener(new qi2((Object) e34Var, (byte) 26));
        fi4Var.M.setDuration(380L);
        fi4Var.M.setInterpolator(d93.h);
        fi4Var.M.start();
    }

    @Override // kce
    public final boolean c(lce lceVar, lce lceVar2) {
        return TextUtils.equals((String) lceVar.I, (String) lceVar2.I);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new fi4(i, krdVar, context);
    }

    @Override // kce
    public final boolean e(lce lceVar, lce lceVar2) {
        return ((di4) lceVar.H).a.equals(((di4) lceVar2.H).a);
    }

    @Override // kce
    public final boolean f() {
        return false;
    }
}
