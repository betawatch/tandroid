// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cd4 extends rgc {
    static {
        rgc.h(new cd4());
    }

    public static sgc i(dd4 dd4Var) {
        sgc L = sgc.L(cd4.class);
        L.H = dd4Var;
        StringBuilder sb = new StringBuilder(dd4Var.b);
        sb.append('|');
        sb.append(dd4Var.d);
        sb.append('|');
        sb.append((CharSequence) dd4Var.c);
        sb.append("|null|");
        sb.append(dd4Var.g);
        sb.append('|');
        sb.append(dd4Var.h != null);
        ArrayList arrayList = dd4Var.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            bd4 bd4Var = (bd4) obj;
            sb.append('|');
            sb.append(bd4Var.a);
            sb.append(dd4Var.j.contains(bd4Var.a) ? '+' : '-');
        }
        ArrayList arrayList2 = dd4Var.l;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            sb.append('|');
            sb.append((CharSequence) ((zc4) obj2).a);
            sb.append(true);
        }
        sb.append('|');
        sb.append(dd4Var.m != null);
        L.I = sb.toString();
        return L;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x01d6 A[LOOP:1: B:83:0x01d0->B:85:0x01d6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01f8  */
    @Override // rgc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        ArrayList arrayList;
        int i;
        int i2;
        Boolean bool;
        fd4 fd4Var = (fd4) view;
        dd4 dd4Var = (dd4) sgcVar.H;
        View view2 = fd4.P;
        dd4 dd4Var2 = fd4Var.L;
        byte b = 0;
        boolean z2 = dd4Var2 != null && dd4Var2.a.equals(dd4Var.a);
        boolean z3 = z2 && !TextUtils.equals(fd4Var.M, dd4Var.b);
        if (!z2 || (dd4Var.m == null && (fd4Var.G < 1.0f || fd4Var.J != null))) {
            ValueAnimator valueAnimator = fd4Var.J;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                fd4Var.J.cancel();
                fd4Var.J = null;
            }
            if (fd4Var.G < 1.0f) {
                fd4Var.G = 1.0f;
                for (int i3 = 0; i3 < fd4Var.getChildCount(); i3++) {
                    fd4Var.getChildAt(i3).setAlpha(1.0f);
                }
                fd4Var.requestLayout();
            }
            ValueAnimator valueAnimator2 = fd4Var.K;
            if (valueAnimator2 != null) {
                valueAnimator2.end();
            }
            for (int i4 = 0; i4 < fd4Var.getChildCount(); i4++) {
                fd4Var.getChildAt(i4).setAlpha(1.0f);
                fd4Var.getChildAt(i4).setTranslationY(0.0f);
            }
        }
        fd4Var.L = dd4Var;
        byte b2 = 2;
        if (z3) {
            fd4Var.M = dd4Var.b;
            ux3 ux3Var = new ux3(fd4Var, (byte) 17);
            if (!fd4Var.isAttachedToWindow() || fd4Var.getHeight() == 0) {
                ValueAnimator valueAnimator3 = fd4Var.K;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                ux3Var.run();
            } else {
                ValueAnimator valueAnimator4 = fd4Var.K;
                if (valueAnimator4 != null) {
                    valueAnimator4.removeAllListeners();
                    fd4Var.K.cancel();
                }
                int height = fd4Var.getHeight();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                fd4Var.K = ofFloat;
                ofFloat.addUpdateListener(new gc4(fd4Var, b2));
                ofFloat.addListener(new yc4(fd4Var, height, ux3Var, b));
                ofFloat.setDuration(130L);
                ofFloat.setInterpolator(t63.g);
                ofFloat.start();
            }
        } else if (!z2 || fd4Var.M == null) {
            fd4Var.M = dd4Var.b;
            fd4Var.a(dd4Var);
        } else {
            TextView textView = fd4Var.c;
            ArrayList arrayList2 = fd4Var.e;
            ArrayList arrayList3 = dd4Var.i;
            ArrayList arrayList4 = dd4Var.l;
            int size = arrayList3.size();
            ArrayList arrayList5 = fd4Var.d;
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
                        ad4 ad4Var = (ad4) obj;
                        if (ad4Var.getTag() instanceof String) {
                            hashSet.add((String) ad4Var.getTag());
                        }
                    }
                    int height2 = fd4Var.getHeight();
                    fd4Var.a(dd4Var);
                    if (fd4Var.isAttachedToWindow() && height2 > 0 && fd4Var.J == null) {
                        int size3 = arrayList5.size();
                        int i7 = 0;
                        while (i7 < size3) {
                            Object obj2 = arrayList5.get(i7);
                            i7++;
                            ad4 ad4Var2 = (ad4) obj2;
                            if (!hashSet.contains(ad4Var2.getTag())) {
                                ad4Var2.setAlpha(0.0f);
                            }
                        }
                        ValueAnimator valueAnimator5 = fd4Var.K;
                        if (valueAnimator5 != null) {
                            valueAnimator5.cancel();
                        }
                        fd4Var.H = height2;
                        fd4Var.I = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        fd4Var.K = ofFloat2;
                        ofFloat2.addUpdateListener(new fl(fd4Var, hashSet, (byte) 16));
                        ofFloat2.addListener(new ni2(fd4Var, (byte) 25));
                        ofFloat2.setDuration(320L);
                        ofFloat2.setInterpolator(t63.h);
                        ofFloat2.start();
                    }
                } else if (i5 < arrayList5.size()) {
                    z4 = TextUtils.equals((String) ((ad4) arrayList5.get(i5)).getTag(), ((bd4) arrayList3.get(i5)).a) && TextUtils.equals(((ad4) arrayList5.get(i5)).getText().toString(), ((bd4) arrayList3.get(i5)).b.toString());
                    i5++;
                } else {
                    if (!TextUtils.equals(textView.getText(), dd4Var.c)) {
                        String str = dd4Var.c;
                        textView.animate().cancel();
                        textView.animate().alpha(0.0f).setDuration(125L).withEndAction(new i04(fd4Var, str, (byte) 15)).start();
                    }
                    View view3 = fd4Var.h;
                    if ((view3 instanceof rc4) && (bool = dd4Var.f) != null) {
                        rc4 rc4Var = (rc4) view3;
                        boolean booleanValue = bool.booleanValue();
                        if (booleanValue != rc4Var.a) {
                            long uptimeMillis = SystemClock.uptimeMillis();
                            if (rc4Var.isAttachedToWindow()) {
                                rc4Var.b = rc4Var.a;
                                arrayList = arrayList2;
                                rc4Var.c = rc4Var.s;
                                rc4Var.d = uptimeMillis;
                            } else {
                                arrayList = arrayList2;
                                rc4Var.d = -1L;
                            }
                            rc4Var.a = booleanValue;
                            rc4Var.s = uptimeMillis;
                            rc4Var.invalidate();
                            fd4Var.setSubtitle(null);
                            fd4Var.setClose(dd4Var.h);
                            for (i = 0; i < arrayList5.size(); i++) {
                                ((ad4) arrayList5.get(i)).a(dd4Var.j.contains(((bd4) arrayList3.get(i)).a), true);
                            }
                            for (i2 = 0; i2 < arrayList.size(); i2++) {
                                ed4 ed4Var = (ed4) arrayList.get(i2);
                                zc4 zc4Var = (zc4) arrayList4.get(i2);
                                if (!TextUtils.equals(ed4Var.getText(), zc4Var.a)) {
                                    ed4Var.setText(zc4Var.a);
                                }
                                ed4Var.setEnabled(true);
                            }
                        }
                    }
                    arrayList = arrayList2;
                    fd4Var.setSubtitle(null);
                    fd4Var.setClose(dd4Var.h);
                    while (i < arrayList5.size()) {
                    }
                    while (i2 < arrayList.size()) {
                    }
                }
            }
        }
        Runnable runnable = dd4Var.m;
        if (runnable == null || fd4Var.J != null) {
            return;
        }
        if (!fd4Var.isAttachedToWindow() || fd4Var.getHeight() == 0) {
            runnable.run();
            return;
        }
        i04 i04Var = new i04(new boolean[1], runnable, (byte) 16);
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        fd4Var.J = ofFloat3;
        ofFloat3.addUpdateListener(new fl(fd4Var, i04Var, (byte) 17));
        fd4Var.J.addListener(new ni2(i04Var, (byte) 23));
        fd4Var.J.setDuration(380L);
        fd4Var.J.setInterpolator(t63.h);
        fd4Var.J.start();
    }

    @Override // rgc
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        return TextUtils.equals((String) sgcVar.I, (String) sgcVar2.I);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new fd4(i, iwbVar, context);
    }

    @Override // rgc
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        return ((dd4) sgcVar.H).a.equals(((dd4) sgcVar2.H).a);
    }

    @Override // rgc
    public final boolean f() {
        return false;
    }
}
