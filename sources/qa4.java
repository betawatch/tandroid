// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qa4 extends yef {
    static {
        yef.h(new qa4());
    }

    public static zef i(ra4 ra4Var) {
        zef M = zef.M(qa4.class);
        M.H = ra4Var;
        StringBuilder sb = new StringBuilder(ra4Var.b);
        sb.append('|');
        sb.append(ra4Var.d);
        sb.append('|');
        sb.append((CharSequence) ra4Var.c);
        sb.append("|null|");
        sb.append(ra4Var.g);
        sb.append('|');
        sb.append(ra4Var.h != null);
        ArrayList arrayList = ra4Var.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pa4 pa4Var = (pa4) obj;
            sb.append('|');
            sb.append(pa4Var.a);
            sb.append(ra4Var.j.contains(pa4Var.a) ? '+' : '-');
        }
        ArrayList arrayList2 = ra4Var.l;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            sb.append('|');
            sb.append((CharSequence) ((na4) obj2).a);
            sb.append(true);
        }
        sb.append('|');
        sb.append(ra4Var.m != null);
        M.I = sb.toString();
        return M;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v5, types: [int] */
    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        Boolean bool;
        ta4 ta4Var = (ta4) view;
        ra4 ra4Var = (ra4) zefVar.H;
        View view2 = ta4.S;
        ra4 ra4Var2 = ta4Var.O;
        ?? r3 = 0;
        boolean z2 = ra4Var2 != null && ra4Var2.a.equals(ra4Var.a);
        boolean z3 = z2 && !TextUtils.equals(ta4Var.P, ra4Var.b);
        if (!z2 || (ra4Var.m == null && (ta4Var.J < 1.0f || ta4Var.M != null))) {
            ValueAnimator valueAnimator = ta4Var.M;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ta4Var.M.cancel();
                ta4Var.M = null;
            }
            if (ta4Var.J < 1.0f) {
                ta4Var.J = 1.0f;
                for (int i = 0; i < ta4Var.getChildCount(); i++) {
                    ta4Var.getChildAt(i).setAlpha(1.0f);
                }
                ta4Var.requestLayout();
            }
            ValueAnimator valueAnimator2 = ta4Var.N;
            if (valueAnimator2 != null) {
                valueAnimator2.end();
            }
            for (int i2 = 0; i2 < ta4Var.getChildCount(); i2++) {
                ta4Var.getChildAt(i2).setAlpha(1.0f);
                ta4Var.getChildAt(i2).setTranslationY(0.0f);
            }
        }
        ta4Var.O = ra4Var;
        byte b = 17;
        byte b2 = 2;
        if (z3) {
            ta4Var.P = ra4Var.b;
            mw3 mw3Var = new mw3(ta4Var, b);
            if (!ta4Var.isAttachedToWindow() || ta4Var.getHeight() == 0) {
                ValueAnimator valueAnimator3 = ta4Var.N;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                mw3Var.run();
            } else {
                ValueAnimator valueAnimator4 = ta4Var.N;
                if (valueAnimator4 != null) {
                    valueAnimator4.removeAllListeners();
                    ta4Var.N.cancel();
                }
                int height = ta4Var.getHeight();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ta4Var.N = ofFloat;
                ofFloat.addUpdateListener(new v94(ta4Var, b2));
                ofFloat.addListener(new ma4(ta4Var, height, mw3Var, r3));
                ofFloat.setDuration(130L);
                ofFloat.setInterpolator(q33.g);
                ofFloat.start();
            }
        } else if (!z2 || ta4Var.P == null) {
            ta4Var.P = ra4Var.b;
            ta4Var.a(ra4Var);
        } else {
            TextView textView = ta4Var.c;
            ArrayList arrayList = ta4Var.e;
            ArrayList arrayList2 = ra4Var.i;
            ArrayList arrayList3 = ra4Var.l;
            int size = arrayList2.size();
            ?? r13 = ta4Var.d;
            int i3 = 0;
            boolean z4 = size == r13.size() && arrayList3.size() == arrayList.size();
            while (true) {
                if (!z4) {
                    HashSet hashSet = new HashSet();
                    int size2 = r13.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj = r13.get(i4);
                        i4++;
                        oa4 oa4Var = (oa4) obj;
                        if (oa4Var.getTag() instanceof String) {
                            hashSet.add((String) oa4Var.getTag());
                        }
                    }
                    int height2 = ta4Var.getHeight();
                    ta4Var.a(ra4Var);
                    if (ta4Var.isAttachedToWindow() && height2 > 0 && ta4Var.M == null) {
                        int size3 = r13.size();
                        while (r3 < size3) {
                            Object obj2 = r13.get(r3);
                            r3++;
                            oa4 oa4Var2 = (oa4) obj2;
                            if (!hashSet.contains(oa4Var2.getTag())) {
                                oa4Var2.setAlpha(0.0f);
                            }
                        }
                        ValueAnimator valueAnimator5 = ta4Var.N;
                        if (valueAnimator5 != null) {
                            valueAnimator5.cancel();
                        }
                        ta4Var.K = height2;
                        ta4Var.L = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ta4Var.N = ofFloat2;
                        ofFloat2.addUpdateListener(new tl(ta4Var, hashSet, (byte) 16));
                        ofFloat2.addListener(new ve2((Object) ta4Var, (byte) 29));
                        ofFloat2.setDuration(320L);
                        ofFloat2.setInterpolator(q33.h);
                        ofFloat2.start();
                    }
                } else if (i3 < r13.size()) {
                    boolean z5 = TextUtils.equals((String) ((oa4) r13.get(i3)).getTag(), ((pa4) arrayList2.get(i3)).a) && TextUtils.equals(((oa4) r13.get(i3)).getText().toString(), ((pa4) arrayList2.get(i3)).b.toString());
                    i3++;
                    z4 = z5;
                } else {
                    if (!TextUtils.equals(textView.getText(), ra4Var.c)) {
                        String str = ra4Var.c;
                        textView.animate().cancel();
                        textView.animate().alpha(0.0f).setDuration(125L).withEndAction(new yw3(ta4Var, str, (byte) 17)).start();
                    }
                    View view3 = ta4Var.h;
                    if ((view3 instanceof fa4) && (bool = ra4Var.f) != null) {
                        fa4 fa4Var = (fa4) view3;
                        boolean booleanValue = bool.booleanValue();
                        if (booleanValue != fa4Var.a) {
                            long uptimeMillis = SystemClock.uptimeMillis();
                            if (fa4Var.isAttachedToWindow()) {
                                fa4Var.b = fa4Var.a;
                                fa4Var.c = fa4Var.s;
                                fa4Var.d = uptimeMillis;
                            } else {
                                fa4Var.d = -1L;
                            }
                            fa4Var.a = booleanValue;
                            fa4Var.s = uptimeMillis;
                            fa4Var.invalidate();
                        }
                    }
                    ta4Var.setSubtitle(null);
                    ta4Var.setClose(ra4Var.h);
                    for (int i5 = 0; i5 < r13.size(); i5++) {
                        ((oa4) r13.get(i5)).a(ra4Var.j.contains(((pa4) arrayList2.get(i5)).a), true);
                    }
                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                        sa4 sa4Var = (sa4) arrayList.get(i6);
                        na4 na4Var = (na4) arrayList3.get(i6);
                        if (!TextUtils.equals(sa4Var.getText(), na4Var.a)) {
                            sa4Var.setText(na4Var.a);
                        }
                        sa4Var.setEnabled(true);
                    }
                }
            }
        }
        Runnable runnable = ra4Var.m;
        if (runnable == null || ta4Var.M != null) {
            return;
        }
        if (!ta4Var.isAttachedToWindow() || ta4Var.getHeight() == 0) {
            runnable.run();
            return;
        }
        yw3 yw3Var = new yw3(new boolean[1], runnable, (byte) 18);
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ta4Var.M = ofFloat3;
        ofFloat3.addUpdateListener(new tl(ta4Var, yw3Var, (byte) 17));
        ta4Var.M.addListener(new ve2((Object) yw3Var, (byte) 27));
        ta4Var.M.setDuration(380L);
        ta4Var.M.setInterpolator(q33.h);
        ta4Var.M.start();
    }

    @Override // yef
    public final boolean c(zef zefVar, zef zefVar2) {
        return TextUtils.equals((String) zefVar.I, (String) zefVar2.I);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new ta4(i, aveVar, context);
    }

    @Override // yef
    public final boolean e(zef zefVar, zef zefVar2) {
        return ((ra4) zefVar.H).a.equals(((ra4) zefVar2.H).a);
    }

    @Override // yef
    public final boolean f() {
        return false;
    }
}
