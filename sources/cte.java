// default package

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cte implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qte b;

    public /* synthetic */ cte(qte qteVar, byte b) {
        this.a = b;
        this.b = qteVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int l;
        int i;
        int o;
        byte b = this.a;
        qte qteVar = this.b;
        switch (b) {
            case 0:
                if (qteVar.N && qteVar.E != null) {
                    if (qteVar.Z && qteVar.W == null) {
                        l = pm.M(8.0f);
                    } else if (qteVar.W != null) {
                        l = qteVar.l() >> 1;
                    }
                    if (!qteVar.Z && !qteVar.j0) {
                        boolean z = qteVar.O;
                        lte lteVar = qteVar.W;
                        if (z) {
                            if (lteVar.getBottom() - l < qteVar.F.getMeasuredHeight() - qteVar.n()) {
                                i = qteVar.W.getBottom() - qteVar.F.getMeasuredHeight();
                                o = qteVar.n();
                                l = i + o;
                            }
                        } else if (lteVar.getTop() + l > qteVar.o()) {
                            i = -qteVar.W.getTop();
                            o = qteVar.o();
                            l = i + o;
                        }
                    }
                    a89 a89Var = qteVar.E;
                    if (a89Var != null) {
                        if (!qteVar.O) {
                            l = -l;
                        }
                        a89Var.scrollBy(0, l);
                    }
                    pm.h3(this);
                    break;
                }
                break;
            case 1:
                qte qteVar2 = this.b;
                x7b x7bVar = qteVar2.m0;
                Rect rect = qteVar2.B;
                oi2 oi2Var = qteVar2.a0;
                lte lteVar2 = qteVar2.X;
                if (lteVar2 != null && qteVar2.C != null) {
                    lte lteVar3 = qteVar2.W;
                    CharSequence r = qteVar2.r(lteVar2, true);
                    a89 a89Var2 = qteVar2.E;
                    if (a89Var2 != null) {
                        a89Var2.P0(false);
                    }
                    int i2 = qteVar2.s;
                    int i3 = qteVar2.t;
                    if (!rect.isEmpty()) {
                        int i4 = rect.right;
                        if (i2 > i4) {
                            i2 = i4 - 1;
                        }
                        int i5 = rect.left;
                        if (i2 < i5) {
                            i2 = i5 + 1;
                        }
                        int i6 = rect.top;
                        if (i3 < i6) {
                            i3 = i6 + 1;
                        }
                        int i7 = rect.bottom;
                        if (i3 > i7) {
                            i3 = i7 - 1;
                        }
                    }
                    int j = qteVar2.j(i2, i3, qteVar2.c, qteVar2.d, lteVar2, true);
                    if (j >= r.length()) {
                        qteVar2.h(j, oi2Var, true);
                        Layout layout = (Layout) oi2Var.d;
                        if (layout == null) {
                            qteVar2.v = -1;
                            qteVar2.u = -1;
                            break;
                        } else {
                            int lineCount = layout.getLineCount() - 1;
                            float f = i2 - qteVar2.c;
                            if (f < ((Layout) oi2Var.d).getLineRight(lineCount) + pm.M(4.0f) && f > ((Layout) oi2Var.d).getLineLeft(lineCount)) {
                                j = r.length() - 1;
                            }
                        }
                    }
                    if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                        int i8 = qteVar2.c;
                        int i9 = qteVar2.d;
                        qteVar2.e(false);
                        qteVar2.C.setVisibility(0);
                        qteVar2.K(lteVar2, lteVar3);
                        qteVar2.u = j;
                        qteVar2.v = j;
                        if (r instanceof Spanned) {
                            Spanned spanned = (Spanned) r;
                            iw3[] iw3VarArr = (iw3[]) spanned.getSpans(0, r.length(), iw3.class);
                            int length = iw3VarArr.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    iw3 iw3Var = iw3VarArr[i10];
                                    int spanStart = spanned.getSpanStart(iw3Var);
                                    int spanEnd = spanned.getSpanEnd(iw3Var);
                                    if (j < spanStart || j > spanEnd) {
                                        i10++;
                                    } else {
                                        qteVar2.u = spanStart;
                                        qteVar2.v = spanEnd;
                                    }
                                } else {
                                    pn[] pnVarArr = (pn[]) spanned.getSpans(0, r.length(), pn.class);
                                    int length2 = pnVarArr.length;
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < length2) {
                                            pn pnVar = pnVarArr[i11];
                                            int spanStart2 = spanned.getSpanStart(pnVar);
                                            int spanEnd2 = spanned.getSpanEnd(pnVar);
                                            if (j < spanStart2 || j > spanEnd2) {
                                                i11++;
                                            } else {
                                                qteVar2.u = spanStart2;
                                                qteVar2.v = spanEnd2;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (qteVar2.u == qteVar2.v) {
                            while (true) {
                                int i12 = qteVar2.u;
                                if (i12 > 0 && qte.x(r.charAt(i12 - 1))) {
                                    qteVar2.u--;
                                }
                            }
                            while (qteVar2.v < r.length() && qte.x(r.charAt(qteVar2.v))) {
                                qteVar2.v++;
                            }
                        }
                        qteVar2.a = i8;
                        qteVar2.b = i9;
                        qteVar2.W = lteVar2;
                        try {
                            qteVar2.C.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                        pm.r(x7bVar);
                        pm.h3(x7bVar);
                        qteVar2.S();
                        qteVar2.v();
                        if (lteVar3 != null) {
                            lteVar3.invalidate();
                        }
                        xdi xdiVar = qteVar2.D;
                        if (xdiVar != null) {
                            xdiVar.a(true);
                        }
                        qteVar2.i = true;
                        qteVar2.R = true;
                        qteVar2.k = true;
                        qteVar2.g = 0.0f;
                        qteVar2.f = 0.0f;
                        qteVar2.E();
                    }
                    qteVar2.z = false;
                    qteVar2.e = false;
                    break;
                }
                break;
            default:
                ol4 ol4Var = qteVar.Y;
                if (ol4Var != null && !qteVar.P) {
                    ol4Var.hide(Long.MAX_VALUE);
                    pm.i3(qteVar.n0, 1000L);
                    break;
                }
                break;
        }
    }
}
